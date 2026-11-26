// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.button (21 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentInteraction
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

public final class ButtonComponentInteraction {
    public static final int $stable;
    private final String url;
    private final String value;

    public ButtonComponentInteraction(String p0, String p1) {
        p0.getClass();
        new Object();
        value = p0;
        url = p1;
        return;
    }

    public ButtonComponentInteraction(String p0, String p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new ButtonComponentInteraction(p0, 0);
        return;
    }

    public static ButtonComponentInteraction copy$default(ButtonComponentInteraction p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(value, url);
        return ButtonComponentInteraction.copy(..);
    }

    public final String component1() {
        return value;
    }

    public final String component2() {
        return url;
    }

    public final ButtonComponentInteraction copy(String p0, String p1) {
        p0.getClass();
        new ButtonComponentInteraction(p0, p1);
        return new ButtonComponentInteraction(..);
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
        Intrinsics.c(url, url);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getUrl() {
        return url;
    }

    public final String getValue() {
        return value;
    }

    public int hashCode() {
        String.hashCode();
        if (if-nez(url)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ButtonComponentInteraction(value=");
        new StringBuilder(..).append(value);
        new StringBuilder(..).append(", url=");
        sx2.r(new StringBuilder(..), url, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentInteractionKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

public final class ButtonComponentInteractionKt {
    private static final ButtonComponentInteraction componentInteraction(ButtonComponentStyle$Action$NavigateTo$Destination p0, String p1) {
        if (if-eqz(v0)) goto L_e;
        new ButtonComponentInteraction("navigate_to_customer_center", 0, 2, 0);
        return new ButtonComponentInteraction(..);
      L_e:
        if (if-eqz(v0)) goto L_1e;
        new ButtonComponentInteraction(..).getComponentInteractionValue();
        new ButtonComponentInteraction(ButtonComponentStyle$Action$NavigateTo$Destination$Url.getComponentInteractionValue(..), "navigate_to_customer_center");
        return new ButtonComponentInteraction(..);
      L_1e:
        if (if-eqz(ButtonComponentStyle$Action$NavigateTo$Destination$Url.getComponentInteractionValue(..))) goto L_2a;
        new ButtonComponentInteraction("navigate_to_sheet", 0, 2, 0);
        return new ButtonComponentInteraction(..);
      L_2a:
        ra0.d();
        return 0;
    }

    public static final ButtonComponentInteraction componentInteraction(ButtonComponentStyle$Action p0, String p1) {
        p0.getClass();
        if (if-eqz(v0)) goto L_11;
        new ButtonComponentInteraction("restore_purchases", 0, 2, 0);
        return new ButtonComponentInteraction(..);
      L_11:
        if (if-eqz(v0)) goto L_1d;
        new ButtonComponentInteraction("navigate_back", 0, 2, 0);
        return new ButtonComponentInteraction(..);
      L_1d:
        if (if-eqz(v0)) goto L_29;
        new ButtonComponentInteraction("close_workflow", 0, 2, 0);
        return new ButtonComponentInteraction(..);
      L_29:
        if (if-eqz(v0)) goto L_38;
        new ButtonComponentInteraction(..).getDestination();
        ButtonComponentInteractionKt.componentInteraction(ButtonComponentStyle$Action$NavigateTo.getDestination(..), "close_workflow");
        return ButtonComponentInteractionKt.componentInteraction(..);
      L_38:
        if (if-eqz("close_workflow")) goto L_3f;
      L_3f:
      L_41:
        if (if-eqz(1)) goto L_45;
      L_45:
      L_47:
        if (if-eqz(1)) goto L_4b;
      L_4b:
      L_4d:
        if (if-eqz(1)) goto L_51;
      L_51:
      L_53:
        if (if-eqz(1)) goto L_56;
      L_56:
      L_58:
        if (if-eqz(1)) goto L_5b;
        return 0;
      L_5b:
        ra0.d();
        return 0;
    }

    public static final boolean isPurchaseRelated(ButtonComponentStyle$Action p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(1)) goto L_10;
      L_10:
      L_12:
        if (if-eqz(1)) goto L_16;
      L_16:
      L_18:
        if (if-eqz(1)) goto L_1b;
        return 1;
      L_1b:
        if (if-eqz(1)) goto L_21;
      L_21:
      L_23:
        if (if-eqz(1)) goto L_27;
      L_27:
      L_29:
        if (if-eqz(1)) goto L_2d;
      L_2d:
      L_2f:
        if (if-eqz(1)) goto L_33;
      L_33:
      L_35:
        if (if-eqz(1)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(1)) goto L_3e;
        return 0;
      L_3e:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

public final class ButtonComponentState {
    public static final int $stable;
    private final zt5 action$delegate;
    private final Function0 localeProvider;
    private final ButtonComponentStyle style;

    public ButtonComponentState(ButtonComponentStyle p0, Function0 p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        style = p0;
        localeProvider = p1;
        new ButtonComponentState$action$2(new Object(..));
        h.e(new ButtonComponentState$action$2(..));
        action$delegate = h.e(..);
        return;
    }

    public static final Function0 access$getLocaleProvider$p(ButtonComponentState p0) {
        return localeProvider;
    }

    public static final ButtonComponentStyle access$getStyle$p(ButtonComponentState p0) {
        return style;
    }

    public static final PaywallAction access$toPaywallAction-uY6zL4k(ButtonComponentState p0, ButtonComponentStyle$Action p1, String p2, String p3) {
        p0.toPaywallAction-uY6zL4k(p1, p2, p3);
        return ButtonComponentState.toPaywallAction-uY6zL4k(..);
    }

    private final PaywallAction toPaywallAction-64pKzr8(ButtonComponentStyle$Action$NavigateTo p0, String p1) {
        p0.getDestination();
        if (if-eqz(v0)) goto L_10;
        new PaywallAction$External$NavigateTo(PaywallAction$External$NavigateTo$Destination$CustomerCenter.INSTANCE);
        return new PaywallAction$External$NavigateTo(..);
      L_10:
        if (if-eqz(v0)) goto L_45;
        ButtonComponentStyle$Action$NavigateTo.getDestination();
        ButtonComponentStyle$Action$NavigateTo$Destination$Url.getUrls();
        LocaleId.box-impl(p1);
        NonEmptyMap.getEntry();
        NonEmptyMap.getEntry(..).getValue();
        Map.getOrDefault(LocaleId.box-impl(..), Map$Entry.getValue(..));
        ButtonComponentStyle$Action$NavigateTo.getDestination();
        ButtonComponentStyle$Action$NavigateTo$Destination$Url.getMethod();
        new PaywallAction$External$NavigateTo$Destination$Url(Map.getOrDefault(..), ButtonComponentStyle$Action$NavigateTo$Destination$Url.getMethod(..));
        new PaywallAction$External$NavigateTo(new PaywallAction$External$NavigateTo$Destination$Url(..));
        return new PaywallAction$External$NavigateTo(..);
      L_45:
        if (if-eqz(new PaywallAction$External$NavigateTo(..))) goto L_5a;
        ButtonComponentStyle$Action$NavigateTo.getDestination();
        new PaywallAction$Internal$NavigateTo$Destination$Sheet(ButtonComponentStyle$Action$NavigateTo.getDestination(..));
        new PaywallAction$Internal$NavigateTo(new PaywallAction$Internal$NavigateTo$Destination$Sheet(..));
        return new PaywallAction$Internal$NavigateTo(..);
      L_5a:
        ra0.d();
        return 0;
    }

    private final PaywallAction toPaywallAction-uY6zL4k(ButtonComponentStyle$Action p0, String p1, String p2) {
        if (if-eqz(v0)) goto L_7;
        return PaywallAction$External$NavigateBack.INSTANCE;
      L_7:
        if (if-eqz(v0)) goto L_e;
        return PaywallAction$External$CloseWorkflow.INSTANCE;
      L_e:
        if (if-eqz(v0)) goto L_19;
        ButtonComponentState.toPaywallAction-64pKzr8(p0, p1);
        return ButtonComponentState.toPaywallAction-64pKzr8(..);
      L_19:
        if (if-eqz(ButtonComponentState.toPaywallAction-64pKzr8(..))) goto L_1f;
        return 0;
      L_1f:
        if (if-eqz(ButtonComponentState.toPaywallAction-64pKzr8(..))) goto L_33;
        p0.getRcPackage();
        p0.getResolvedOffer();
        new PaywallAction$External$PurchasePackage(ButtonComponentStyle$Action$PurchasePackage.getRcPackage(..), ButtonComponentStyle$Action$PurchasePackage.getResolvedOffer(..));
        return new PaywallAction$External$PurchasePackage(..);
      L_33:
        if (if-eqz(new PaywallAction$External$PurchasePackage(..))) goto L_3a;
        return PaywallAction$External$RestorePurchases.INSTANCE;
      L_3a:
        if (if-eqz(PaywallAction$External$RestorePurchases.INSTANCE)) goto L_61;
        ButtonComponentStyle$Action$WebCheckout.getOpenMethod();
        ButtonComponentStyle$Action$WebCheckout.getAutoDismiss();
        ButtonComponentStyle$Action$WebCheckout.getRcPackage();
        new PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append(ButtonComponentStyle$Action$WebCheckout.getRcPackage(..), 0, 0, 0, 12, 0);
        new PaywallAction$External$LaunchWebCheckout(0, ButtonComponentStyle$Action$WebCheckout.getOpenMethod(..), ButtonComponentStyle$Action$WebCheckout.getAutoDismiss(..), new PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append(..), 0, 16, 0);
        return new PaywallAction$External$LaunchWebCheckout(..);
      L_61:
        if (if-eqz(PaywallAction$External$RestorePurchases.INSTANCE)) goto L_7c;
        ButtonComponentStyle$Action$WebProductSelection.getOpenMethod();
        ButtonComponentStyle$Action$WebProductSelection.getAutoDismiss();
        new PaywallAction$External$LaunchWebCheckout(0, ButtonComponentStyle$Action$WebProductSelection.getOpenMethod(..), ButtonComponentStyle$Action$WebProductSelection.getAutoDismiss(..), PaywallAction$External$LaunchWebCheckout$ParamBehavior$DoNotAppend.INSTANCE, 0, 16, 0);
        return new PaywallAction$External$LaunchWebCheckout(..);
      L_7c:
        if (if-eqz(PaywallAction$External$RestorePurchases.INSTANCE)) goto L_c0;
        ButtonComponentStyle$Action$CustomWebCheckout.getUrls();
        LocaleId.box-impl(ButtonComponentStyle$Action$PurchasePackage.getRcPackage(..));
        NonEmptyMap.getEntry();
        NonEmptyMap.getEntry(..).getValue();
        Map.getOrDefault(LocaleId.box-impl(..), Map$Entry.getValue(..));
        ButtonComponentStyle$Action$CustomWebCheckout.getOpenMethod();
        ButtonComponentStyle$Action$CustomWebCheckout.getAutoDismiss();
        ButtonComponentStyle$Action$CustomWebCheckout.getRcPackage();
        ButtonComponentStyle$Action$CustomWebCheckout.getPackageParam();
        ButtonComponentStyle$Action$CustomWebCheckout.getAppUserIdParam();
        ButtonComponentStyle$Action$CustomWebCheckout.getEnvParam();
        new PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append(ButtonComponentStyle$Action$CustomWebCheckout.getRcPackage(..), ButtonComponentStyle$Action$CustomWebCheckout.getPackageParam(..), ButtonComponentStyle$Action$CustomWebCheckout.getAppUserIdParam(..), ButtonComponentStyle$Action$CustomWebCheckout.getEnvParam(..));
        new PaywallAction$External$LaunchWebCheckout(Map.getOrDefault(..), ButtonComponentStyle$Action$CustomWebCheckout.getOpenMethod(..), ButtonComponentStyle$Action$CustomWebCheckout.getAutoDismiss(..), new PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append(..), 0, 16, 0);
        return new PaywallAction$External$LaunchWebCheckout(..);
      L_c0:
        if (if-eqz(ButtonComponentStyle$Action$CustomWebCheckout.getRcPackage(..))) goto L_cf;
        if (if-eqz(ButtonComponentStyle$Action$CustomWebCheckout.getAppUserIdParam(..))) goto L_ce;
        new PaywallAction$External$WorkflowTrigger(ButtonComponentStyle$Action$CustomWebCheckout.getAppUserIdParam(..), WorkflowTriggerType.ON_PRESS);
        return new PaywallAction$External$WorkflowTrigger(..);
      L_ce:
        return new PaywallAction$External$LaunchWebCheckout(..);
      L_cf:
        ra0.d();
        return new PaywallAction$External$LaunchWebCheckout(..);
    }

    public final PaywallAction getAction() {
        action$delegate.getValue();
        return zt5.getValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

public final class ButtonComponentStateKt {
    public static final ButtonComponentState rememberButtonComponentState(ButtonComponentStyle p0, PaywallState$Loaded$Components p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.e0(1389420952);
        p2.e0(1826062199);
        if (if-le(1826062199, 32)) goto L_23;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_27;
      L_23:
        if (if-ne(gp0.f(..), 32)) goto L_29;
      L_27:
      L_29:
      L_2a:
        p2.Q();
        if (if-nez(0)) goto L_34;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3c;
      L_34:
        new ButtonComponentStateKt$rememberButtonComponentState$1$1(p1);
        p2.o0(new ButtonComponentStateKt$rememberButtonComponentState$1$1(..));
      L_3c:
        p2.q(0);
        ButtonComponentStateKt.rememberButtonComponentState(p0, new ButtonComponentStateKt$rememberButtonComponentState$1$1(..), p2, p1);
        p2.q(0);
        return ButtonComponentStateKt.rememberButtonComponentState(..);
    }

    public static final ButtonComponentState rememberButtonComponentState(ButtonComponentStyle p0, Function0 p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.e0(-1664983180);
        p2.e0(1826068755);
        if (if-le(1826068755, 4)) goto L_22;
        p2.f(p0);
        if (if-nez(gp0.f(..))) goto L_26;
      L_22:
        if (if-ne(p3, 4)) goto L_28;
      L_26:
      L_28:
      L_29:
        p2.Q();
        if (if-nez(0)) goto L_33;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3b;
      L_33:
        new ButtonComponentState(p0, p1);
        p2.o0(new ButtonComponentState(..));
      L_3b:
        p2.q(0);
        p2.q(0);
        return new ButtonComponentState(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

public final class ButtonComponentViewKt {
    private static final float ALPHA_DISABLED = 0.6f;
    private static final float BRIGHTNESS_CUTOFF = 0.6f;
    private static final float COEFFICIENT_LUMINANCE_BLUE = 0.114f;
    private static final float COEFFICIENT_LUMINANCE_GREEN = 0.587f;
    private static final float COEFFICIENT_LUMINANCE_RED = 0.299f;

    public static final void ButtonComponentView(ButtonComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, yo0 p5, int p6, int p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p5.g0(-743701222);
        if (if-eqz(-743701222)) goto L_1c;
      L_1c:
        if (if-nez(-743701222)) goto L_2b;
        p5.f(p0);
        if (if-eqz(gp0.f(..))) goto L_28;
      L_28:
      L_29:
      L_2b:
      L_2c:
        if (if-eqz(v3)) goto L_33;
      L_33:
        if (if-nez(v3)) goto L_43;
        p5.f(p1);
        if (if-eqz(gp0.f(..))) goto L_40;
      L_40:
      L_42:
      L_43:
        if (if-eqz(16)) goto L_4a;
      L_4a:
        if (if-nez(16)) goto L_5a;
        p5.h(p2);
        if (if-eqz(gp0.h(..))) goto L_57;
      L_57:
      L_59:
      L_5a:
        if (if-eqz(128)) goto L_61;
      L_61:
        if (if-nez(v4)) goto L_71;
        p5.f(p3);
        if (if-eqz(gp0.f(..))) goto L_6e;
      L_6e:
      L_70:
      L_71:
        if (if-eqz(1024)) goto L_78;
      L_78:
        if (if-nez(v5)) goto L_93;
        if (if-nez(32768)) goto L_87;
        p5.f(p4);
      L_87:
        p5.h(p4);
      L_8b:
        if (if-eqz(gp0.h(..))) goto L_90;
      L_90:
      L_92:
      L_93:
        if (if-ne(8192, 9362)) goto L_a6;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_a0;
      L_a0:
        p5.Y();
      L_a6:
        if (if-eqz(128)) goto L_aa;
      L_aa:
        if (if-eqz(p3)) goto L_b5;
        new p70(0);
      L_b5:
      L_b6:
        p0.getStackComponentStyle();
        StackComponentStateKt.rememberUpdatedStackComponentState(ButtonComponentStyle.getStackComponentStyle(..), p1, p5, 0);
        StackComponentState.getVisible();
        if (if-nez(StackComponentState.getVisible(..))) goto L_db;
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_109;
        new ButtonComponentViewKt$ButtonComponentView$2(p0, p1, p2, xu3.d, p4, p6, p7);
        d = new ButtonComponentViewKt$ButtonComponentView$2(..);
        return;
      L_db:
        p0.getTransition();
        new ButtonComponentViewKt$ButtonComponentView$3(p0, p1, xu3.d, p4, p2);
        i13.E(-2001426318, new ButtonComponentViewKt$ButtonComponentView$3(..), p0);
        TransitionViewKt.TransitionView(ButtonComponentStyle.getTransition(..), i13.E(..), p0, 48);
      L_f5:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_109;
        new ButtonComponentViewKt$ButtonComponentView$4(p0, p1, p2, xu3.d, p4, p6, p7);
        d = new ButtonComponentViewKt$ButtonComponentView$4(..);
      L_109:
        return;
    }

    private static final void ButtonComponentView$lambda$0(PaywallComponentInteractionData p0) {
        p0.getClass();
        return;
    }

    private static final void ButtonComponentView_Preview_Default(yo0 p0, int p1) {
        p0.g0(-291258808);
        if (if-nez(p1)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_12:
        p0.Y();
      L_16:
        ButtonComponentViewKt.previewButtonComponentStyle(0, 0, p0, 0, 3);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new ButtonComponentViewKt$ButtonComponentView_Preview_Default$1(0);
        ButtonComponentViewKt.ButtonComponentView(ButtonComponentViewKt.previewButtonComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new ButtonComponentViewKt$ButtonComponentView_Preview_Default$1(..), 0, 0, p0, 384, 24);
      L_31:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3e;
        new ButtonComponentViewKt$ButtonComponentView_Preview_Default$2(p1);
        d = new ButtonComponentViewKt$ButtonComponentView_Preview_Default$2(..);
      L_3e:
        return;
    }

    private static final void ButtonComponentView_Preview_Narrow(yo0 p0, int p1) {
        p0.g0(1236087174);
        if (if-nez(p1)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_19:
        ColorStyle$Solid.constructor-impl(wk0.j, v2);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v2);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        PreviewHelpersKt.previewTextComponentStyle$default("Restore purchases", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, 0, 0, 0, 0, 0, 0, 0);
        a.c(PreviewHelpersKt.previewTextComponentStyle$default(..));
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(a.c(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32766);
        ButtonComponentViewKt.previewButtonComponentStyle(PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..), 0, p0, 0, 2);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1(0);
        ButtonComponentViewKt.ButtonComponentView(ButtonComponentViewKt.previewButtonComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1(..), 0, 0, p0, 384, 24);
      L_73:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_80;
        new ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$2(p1);
        d = new ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$2(..);
      L_80:
        return;
    }

    public static void a(PaywallComponentInteractionData p0) {
        ButtonComponentViewKt.ButtonComponentView$lambda$0(p0);
        return;
    }

    public static final void access$ButtonComponentView_Preview_Default(yo0 p0, int p1) {
        ButtonComponentViewKt.ButtonComponentView_Preview_Default(p0, p1);
        return;
    }

    public static final void access$ButtonComponentView_Preview_Narrow(yo0 p0, int p1) {
        ButtonComponentViewKt.ButtonComponentView_Preview_Narrow(p0, p1);
        return;
    }

    public static final String access$navigationUrlForComponentInteraction(PaywallAction p0) {
        ButtonComponentViewKt.navigationUrlForComponentInteraction(p0);
        return ButtonComponentViewKt.navigationUrlForComponentInteraction(..);
    }

    public static final Package access$packageForPurchaseButtonInteraction(ButtonComponentStyle$Action p0, PaywallState$Loaded$Components p1) {
        ButtonComponentViewKt.packageForPurchaseButtonInteraction(p0, p1);
        return ButtonComponentViewKt.packageForPurchaseButtonInteraction(..);
    }

    public static final long access$progressColorFor(BackgroundStyles p0, yo0 p1, int p2) {
        ButtonComponentViewKt.progressColorFor(p0, p1, p2);
        return ButtonComponentViewKt.progressColorFor(..);
    }

    public static final int access$progressSize(c81 p0, int p1, int p2, float p3, float p4, float p5, float p6) {
        ButtonComponentViewKt.progressSize(p0, p1, p2, p3, p4, p5, p6);
        return ButtonComponentViewKt.progressSize(..);
    }

    private static final float getBrightness-8_81llA(long p0) {
        wk0.i(p0, v4);
        wk0.h(p0, v4);
        wk0.f(p0, v4);
        return wk0.f(..);
    }

    private static final String navigationUrlForComponentInteraction(PaywallAction p0) {
        if (if-eqz(v0)) goto L_16;
        p0.getDestination();
        if (if-eqz(v0)) goto L_16;
        PaywallAction$External$NavigateTo$Destination$Url.getUrl();
        return PaywallAction$External$NavigateTo$Destination$Url.getUrl(..);
      L_16:
        return 0;
    }

    private static final Package packageForPurchaseButtonInteraction(ButtonComponentStyle$Action p0, PaywallState$Loaded$Components p1) {
        if (if-eqz(v0)) goto L_c;
        p0.getRcPackage();
      L_c:
        if (if-eqz(v0)) goto L_17;
        ButtonComponentStyle$Action$WebCheckout.getRcPackage();
      L_17:
        if (if-eqz(v0)) goto L_22;
        ButtonComponentStyle$Action$CustomWebCheckout.getRcPackage();
      L_22:
      L_23:
        if (if-nez(0)) goto L_31;
        p1.getSelectedPackageInfo();
        if (if-eqz(PaywallState$Loaded$Components.getSelectedPackageInfo(..))) goto L_30;
        PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage();
        return PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..);
      L_30:
        return 0;
      L_31:
        return PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..);
    }

    private static final ButtonComponentStyle previewButtonComponentStyle(StackComponentStyle p0, ButtonComponentStyle$Action p1, yo0 p2, int p3, int p4) {
        p2.e0(-1733277159);
        if (if-eqz(-1733277159)) goto L_11b;
        ColorStyle$Solid.constructor-impl(wk0.j, v5);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v5);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new Padding(Color(0x40200000), v16, Color(0x40200000), v18, Color(0x40200000), v20, Color(0x40200000), v22);
        new Padding(0L, Color(0x40200000), Color(0x40380000), Color(0x40200000), 0L, Color(0x40200000), Color(0x40380000), v23);
        PreviewHelpersKt.previewTextComponentStyle$default("Restore purchases", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), new Padding(..), new Padding(..), 0, 0, 0, 0);
        a.c(PreviewHelpersKt.previewTextComponentStyle$default(..));
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.START);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new CornerRadiuses$Dp(Color(0x40340000), new Padding(..));
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.i, new Padding(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), new Padding(..));
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new BorderStyles(2.0f, new ColorStyles(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.b, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new ShadowStyles(new ColorStyles(..), 10.0f, 0, 3.0f, 0);
        new StackComponentStyle(a.c(..), new Dimension$Vertical(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), new BorderStyles(..), new ShadowStyles(..), 0, 0, 0, 0);
      L_11b:
      L_11e:
        if (if-eqz(0)) goto L_126;
      L_126:
      L_128:
        new ButtonComponentStyle(p0, p1, 0, 0, 0, 28, 0);
        p2.q(0);
        return new ButtonComponentStyle(..);
    }

    private static final long progressColorFor(BackgroundStyles p0, yo0 p1, int p2) {
        p1.e0(-1216934903);
        p1.e0(-1002992644);
        if (if-nez(p0)) goto L_23;
        ls2.z(p1);
        if (if-eqz(ls2.z(..))) goto L_1a;
      L_1a:
      L_1c:
        p1.q(0);
        p1.q(0);
        return wk0.b;
      L_23:
        p1.q(0);
        if (if-eqz(wk0.b)) goto L_39;
        ls2.z(..).unbox-impl();
        ColorStyleKt.getForCurrentTheme(BackgroundStyles$Color.unbox-impl(..), p1, 0);
        ButtonComponentViewKt.progressColorFor(ColorStyleKt.getForCurrentTheme(..));
      L_39:
        if (if-eqz(ButtonComponentViewKt.progressColorFor(..))) goto L_40;
      L_40:
        if (if-eqz(ColorStyleKt.getForCurrentTheme(..))) goto L_4a;
      L_46:
        p1.q(0);
        return wk0.f;
      L_4a:
        ra0.d();
        return 0L;
    }

    private static final long progressColorFor(ColorStyle p0) {
        if (if-eqz(v0)) goto L_1b;
        p0.unbox-impl();
        ButtonComponentViewKt.getBrightness-8_81llA(ColorStyle$Solid.unbox-impl(..), v1);
        if (if-lez(ButtonComponentViewKt.getBrightness-8_81llA(..))) goto L_18;
        return wk0.b;
      L_18:
        return wk0.f;
      L_1b:
        if (if-eqz(wk0.f)) goto L_65;
        ColorStyle$Gradient.unbox-impl();
        ColorStyle$Gradient.unbox-impl(..).getColors$revenuecatui_defaultsRelease();
        ok0.p(GradientBrush.getColors$revenuecatui_defaultsRelease(..), 10);
        new ArrayList(ok0.p(..));
        Iterable.iterator();
      L_38:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_52;
        Iterable.iterator(..).next();
        ButtonComponentViewKt.getBrightness-8_81llA(a, v2);
        Float.valueOf(ButtonComponentViewKt.getBrightness-8_81llA(..));
        new ArrayList(..).add(Float.valueOf(..));
      L_52:
        CollectionsKt.G(new ArrayList(..));
        if (if-lez(Iterable.iterator(..))) goto L_62;
        return wk0.b;
      L_62:
        return wk0.f;
      L_65:
        ra0.d();
        return 0L;
    }

    private static final int progressSize(c81 p0, int p1, int p2, float p3, float p4, float p5, float p6) {
        Math.min(p1, p2);
        p0.c0(Math.min(..));
        bf1.c(c81.c0(..), 32.0f);
        if (if-ltz(bf1.c(..))) goto L_1a;
      L_1a:
        bf1.c(c81.c0(..), 24.0f);
        if (if-ltz(bf1.c(..))) goto L_25;
      L_22:
      L_25:
        bf1.c(c81.c0(..), 16.0f);
        if (if-ltz(bf1.c(..))) goto L_2e;
      L_2e:
        bf1.c(c81.c0(..), 8.0f);
        if (if-ltz(bf1.c(..))) goto L_35;
      L_35:
      L_36:
        ny4.e(c81.c0(..), 0, 38.0f);
        p0.G(ny4.e(..));
        return c81.G(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentState$action$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentState$action$2 extends Lambda {
    final ButtonComponentState this$0;

    public ButtonComponentState$action$2(ButtonComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final PaywallAction invoke() {
        ButtonComponentState.access$getStyle$p(this$0);
        ButtonComponentStyle.getAction();
        ButtonComponentState.access$getLocaleProvider$p(this$0);
        Function0.invoke();
        LocalizationKt.toLocaleId(Function0.invoke(..));
        ButtonComponentState.access$getStyle$p(this$0);
        ButtonComponentStyle.getComponentId();
        ButtonComponentState.access$toPaywallAction-uY6zL4k(this$0, ButtonComponentStyle.getAction(..), LocalizationKt.toLocaleId(..), ButtonComponentStyle.getComponentId(..));
        return ButtonComponentState.access$toPaywallAction-uY6zL4k(..);
    }

    public Object invoke() {
        ButtonComponentState$action$2.invoke();
        return ButtonComponentState$action$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentStateKt$rememberButtonComponentState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentStateKt$rememberButtonComponentState$1$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public ButtonComponentStateKt$rememberButtonComponentState$1$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ButtonComponentStateKt$rememberButtonComponentState$1$1.invoke();
        return ButtonComponentStateKt$rememberButtonComponentState$1$1.invoke(..);
    }

    public final vh3 invoke() {
        $paywallState.getLocale();
        return PaywallState$Loaded$Components.getLocale(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final av3 $modifier;
    final Function2 $onClick;
    final PaywallState$Loaded$Components $state;
    final ButtonComponentStyle $style;

    public ButtonComponentViewKt$ButtonComponentView$2(ButtonComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, int p5, int p6) {
        $style = p0;
        $state = p1;
        $onClick = p2;
        $modifier = p3;
        $componentInteractionTracker = p4;
        $$changed = p5;
        $$default = p6;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ButtonComponentViewKt$ButtonComponentView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ButtonComponentViewKt.ButtonComponentView($style, $state, $onClick, $modifier, $componentInteractionTracker, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView$3 extends Lambda {
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final av3 $modifier;
    final Function2 $onClick;
    final PaywallState$Loaded$Components $state;
    final ButtonComponentStyle $style;

    public ButtonComponentViewKt$ButtonComponentView$3(ButtonComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, PaywallComponentInteractionTracker p3, Function2 p4) {
        $style = p0;
        $state = p1;
        $modifier = p2;
        $componentInteractionTracker = p3;
        $onClick = p4;
        new Lambda(2);
        return;
    }

    public static final boolean access$invoke$lambda$0(PaywallState$Loaded$Components p0) {
        ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$0(p0);
        return ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$0(..);
    }

    public static final boolean access$invoke$lambda$2(uy3 p0) {
        ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$2(p0);
        return ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$2(..);
    }

    public static final void access$invoke$lambda$3(uy3 p0, boolean p1) {
        ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$3(p0, p1);
        return;
    }

    private static final boolean invoke$lambda$0(PaywallState$Loaded$Components p0) {
        p0.getActionInProgress();
        return PaywallState$Loaded$Components.getActionInProgress(..);
    }

    private static final boolean invoke$lambda$2(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private static final void invoke$lambda$3(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

    private static final float invoke$lambda$5(zt5 p0) {
        p0.getValue();
        zt5.getValue(..).floatValue();
        return Number.floatValue(..);
    }

    private static final float invoke$lambda$7(zt5 p0) {
        p0.getValue();
        zt5.getValue(..).floatValue();
        return Number.floatValue(..);
    }

    private static final float invoke$lambda$8(zt5 p0) {
        p0.getValue();
        zt5.getValue(..).floatValue();
        return Number.floatValue(..);
    }

    private static final float invoke$lambda$9(zt5 p0) {
        p0.getValue();
        zt5.getValue(..).floatValue();
        return Number.floatValue(..);
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ButtonComponentViewKt$ButtonComponentView$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v2, 2)) goto L_17;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_13;
      L_13:
        p0.Y();
        return;
      L_17:
        ButtonComponentStateKt.rememberButtonComponentState($style, $state, p0, 0);
        p0.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3a;
        tj1.i(EmptyCoroutineContext.d, p0);
        new a(tj1.i(..));
        p0.o0(new a(..));
      L_3a:
        p0.e0(-1790156860);
        p0.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_55;
        h.g(Boolean.FALSE);
        p0.o0(h.g(..));
      L_55:
        sx2.g(-1790154747, p0, 0);
        if (if-ne(sx2.g(..), xo0.a)) goto L_6c;
        new ButtonComponentViewKt$ButtonComponentView$3$contentAlpha$2$1(h.g(..), $state);
        h.e(new ButtonComponentViewKt$ButtonComponentView$3$contentAlpha$2$1(..));
        p0.o0(h.e(..));
      L_6c:
        sx2.g(-1790149660, p0, 0);
        if (if-ne(sx2.g(..), xo0.a)) goto L_83;
        new ButtonComponentViewKt$ButtonComponentView$3$progressAlpha$2$1(h.g(..));
        h.e(new ButtonComponentViewKt$ButtonComponentView$3$progressAlpha$2$1(..));
        p0.o0(h.e(..));
      L_83:
        p0.q(0);
        ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$5(h.e(..));
        b.b(ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$5(..), 0, 0, p0, 0, 30);
        ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$7(h.e(..));
        b.b(ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$7(..), 0, 0, p0, 0, 30);
        p0.j(m.n);
        $style.getStackComponentStyle();
        StackComponentStyle.getMargin();
        p0.e0(-1790139333);
        p0.f(StackComponentStyle.getMargin(..));
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_c5;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_d8;
      L_c5:
        $style.getStackComponentStyle();
        StackComponentStyle.getMargin();
        StackComponentStyle.getMargin(..).d();
        bf1.b(cd4.d(..));
        p0.o0(bf1.b(..));
      L_d8:
        p0.q(0);
        $style.getStackComponentStyle();
        StackComponentStyle.getMargin();
        p0.e0(-1790134562);
        p0.f(StackComponentStyle.getMargin(..));
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_fd;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_110;
      L_fd:
        $style.getStackComponentStyle();
        StackComponentStyle.getMargin();
        StackComponentStyle.getMargin(..).a();
        bf1.b(cd4.a(..));
        p0.o0(bf1.b(..));
      L_110:
        p0.q(0);
        $style.getStackComponentStyle();
        StackComponentStyle.getMargin();
        p0.e0(-1790129699);
        p0.f(StackComponentStyle.getMargin(..));
        p0.f(gp0.j(..));
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_13a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_14d;
      L_13a:
        $style.getStackComponentStyle();
        StackComponentStyle.getMargin();
        qa7.l(StackComponentStyle.getMargin(..), gp0.j(..));
        bf1.b(qa7.l(..));
        p0.o0(bf1.b(..));
      L_14d:
        p0.q(0);
        $style.getStackComponentStyle();
        StackComponentStyle.getMargin();
        p0.e0(-1790123941);
        p0.f(StackComponentStyle.getMargin(..));
        p0.f(gp0.j(..));
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_177;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_18a;
      L_177:
        $style.getStackComponentStyle();
        StackComponentStyle.getMargin();
        qa7.k(StackComponentStyle.getMargin(..), gp0.j(..));
        bf1.b(qa7.k(..));
        p0.o0(bf1.b(..));
      L_18a:
        p0.q(0);
        p0.e0(-1789967946);
        p0.c(d);
        p0.c(d);
        p0.c(d);
        p0.c(d);
        p0.Q();
        if (if-nez(gp0.c(..))) goto L_1c3;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1cb;
      L_1c3:
        new ButtonComponentViewKt$ButtonComponentView$3$2$1(d, d, d, d);
        p0.o0(new ButtonComponentViewKt$ButtonComponentView$3$2$1(..));
      L_1cb:
        p0.q(0);
        np3.F(p0);
        p0.l();
        b.d(p0, $modifier);
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_1ef;
        p0.k(d.b);
      L_1ef:
        p0.r0();
      L_1f2:
        ha4.z(p0, new ButtonComponentViewKt$ButtonComponentView$3$2$1(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_210;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_213;
      L_210:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_213:
        ha4.z(p0, b.d(..), d.d);
        $style.getStackComponentStyle();
        ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$8(b.b(..));
        ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$0($state);
        new ButtonComponentViewKt$ButtonComponentView$3$1$1(0);
        p0.e0(-390121041);
        p0.f(ButtonComponentStateKt.rememberButtonComponentState(..));
        p0.f($state);
        p0.f($style);
        p0.h($componentInteractionTracker);
        p0.h(d);
        p0.h($onClick);
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_257;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_25b;
      L_257:
      L_25b:
      L_260:
        new ButtonComponentViewKt$ButtonComponentView$3$1$2$1(ButtonComponentStateKt.rememberButtonComponentState(..), $state, $style, $componentInteractionTracker, $style, h.g(..), h.g(..));
        p0.o0(new ButtonComponentViewKt$ButtonComponentView$3$1$2$1(..));
      L_270:
        p0.q(0);
        StackComponentViewKt.StackComponentView(ButtonComponentStyle.getStackComponentStyle(..), $state, new ButtonComponentViewKt$ButtonComponentView$3$1$1(..), 0, new ButtonComponentViewKt$ButtonComponentView$3$1$2$1(..), ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$0(..), 0, ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$8(..), $componentInteractionTracker, p0, 384, 72);
        ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$9(b.b(..));
        zx6.g(xu3.d, ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$9(..));
        $style.getStackComponentStyle();
        StackComponentStyle.getBackground();
        ButtonComponentViewKt.access$progressColorFor(StackComponentStyle.getBackground(..), p0, 0);
        ku4.b(zx6.g(..), ButtonComponentViewKt.access$progressColorFor(..), new ButtonComponentViewKt$ButtonComponentView$3$1$1(..), 0, 0L, ButtonComponentViewKt$ButtonComponentView$3.invoke$lambda$0(..), 0, p0, 0, 28);
        p0.q($state);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView$3$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView$3$1$1 extends SuspendLambda {
    int label;

    public ButtonComponentViewKt$ButtonComponentView$3$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new ButtonComponentViewKt$ButtonComponentView$3$1$1(p1);
        return new ButtonComponentViewKt$ButtonComponentView$3$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        ButtonComponentViewKt$ButtonComponentView$3$1$1.create(p0, p1);
        ButtonComponentViewKt$ButtonComponentView$3$1$1.invokeSuspend(Unit.a);
        return ButtonComponentViewKt$ButtonComponentView$3$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        ButtonComponentViewKt$ButtonComponentView$3$1$1.invoke(p0, p1);
        return ButtonComponentViewKt$ButtonComponentView$3$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView$3$1$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView$3$1$2$1 extends Lambda {
    final ButtonComponentState $buttonState;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final CoroutineScope $coroutineScope;
    final uy3 $myActionInProgress$delegate;
    final Function2 $onClick;
    final PaywallState$Loaded$Components $state;
    final ButtonComponentStyle $style;

    public ButtonComponentViewKt$ButtonComponentView$3$1$2$1(ButtonComponentState p0, PaywallState$Loaded$Components p1, ButtonComponentStyle p2, PaywallComponentInteractionTracker p3, CoroutineScope p4, uy3 p5, Function2 p6) {
        $buttonState = p0;
        $state = p1;
        $style = p2;
        $componentInteractionTracker = p3;
        $coroutineScope = p4;
        $myActionInProgress$delegate = p5;
        $onClick = p6;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ButtonComponentViewKt$ButtonComponentView$3$1$2$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $buttonState.getAction();
        if (if-nez(ButtonComponentState.getAction(..))) goto L_b;
        return;
      L_b:
        ButtonComponentViewKt$ButtonComponentView$3.access$invoke$lambda$3($myActionInProgress$delegate, 1);
        PaywallState$Loaded$Components.update$default($state, 0, 0, Boolean.TRUE, 3, 0);
        $style.getAction();
        ButtonComponentInteractionKt.isPurchaseRelated(ButtonComponentStyle.getAction(..));
        if (if-eqz(ButtonComponentInteractionKt.isPurchaseRelated(..))) goto L_80;
        $style.getAction();
        ButtonComponentViewKt.access$packageForPurchaseButtonInteraction(ButtonComponentStyle.getAction(..), $state);
        WebCheckoutUrlResolverKt.resolvedWebCheckoutInteractionUrl(ButtonComponentState.getAction(..), $state);
        if (if-eqz($state)) goto L_4f;
        if (if-eqz(WebCheckoutUrlResolverKt.resolvedWebCheckoutInteractionUrl(..))) goto L_4f;
        PaywallAction$External$LaunchWebCheckout.copy$default(ButtonComponentState.getAction(..), 0, 0, 0, 0, WebCheckoutUrlResolverKt.resolvedWebCheckoutInteractionUrl(..), 15, 0);
      L_4f:
        $style.getComponentName();
        $style.getAction();
        ButtonComponentStyle.getAction(..).getDescription();
        if (if-eqz(ButtonComponentViewKt.access$packageForPurchaseButtonInteraction(..))) goto L_68;
        Package.getIdentifier();
      L_68:
      L_69:
        if (if-eqz(ButtonComponentViewKt.access$packageForPurchaseButtonInteraction(..))) goto L_76;
        Package.getProduct();
        if (if-eqz(Package.getProduct(..))) goto L_76;
        PaywallProductIdentifierKt.paywallProductIdentifier(Package.getProduct(..));
      L_76:
      L_77:
        PaywallComponentInteractionFactoriesKt.paywallPurchaseButtonAction(ButtonComponentStyle.getComponentName(..), ButtonComponentStyle$Action.getDescription(..), WebCheckoutUrlResolverKt.resolvedWebCheckoutInteractionUrl(..), 0, 0);
        $componentInteractionTracker.track(PaywallComponentInteractionFactoriesKt.paywallPurchaseButtonAction(..));
      L_7e:
      L_80:
        ButtonComponentViewKt.access$navigationUrlForComponentInteraction(PaywallAction$External$LaunchWebCheckout.copy$default(..));
        $style.getAction();
        ButtonComponentInteractionKt.componentInteraction(ButtonComponentStyle.getAction(..), ButtonComponentViewKt.access$navigationUrlForComponentInteraction(..));
        if (if-eqz(ButtonComponentInteractionKt.componentInteraction(..))) goto L_7e;
        $style.getComponentName();
        ButtonComponentInteraction.getValue();
        ButtonComponentInteraction.getUrl();
        new PaywallComponentInteractionData(PaywallComponentType.BUTTON, ButtonComponentStyle.getComponentName(..), ButtonComponentInteraction.getValue(..), ButtonComponentInteraction.getUrl(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        $componentInteractionTracker.track(new PaywallComponentInteractionData(..));
      L_c9:
        new ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1($onClick, ButtonComponentInteraction.getValue(..), $state, $myActionInProgress$delegate, 0);
        BuildersKt.d($coroutineScope, 0, 0, new ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1(..), 3);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1 extends SuspendLambda {
    final PaywallAction $actionForClick;
    final uy3 $myActionInProgress$delegate;
    final Function2 $onClick;
    final PaywallState$Loaded$Components $state;
    int label;

    public ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1(Function2 p0, PaywallAction p1, PaywallState$Loaded$Components p2, uy3 p3, nv0 p4) {
        $onClick = p0;
        $actionForClick = p1;
        $state = p2;
        $myActionInProgress$delegate = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1($onClick, $actionForClick, $state, $myActionInProgress$delegate, p1);
        return new ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1.invoke(p0, p1);
        return ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1.create(p0, p1);
        ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1.invokeSuspend(Unit.a);
        return ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_18;
        if (if-ne(label, 1)) goto L_11;
        b.b(p0);
      L_11:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_18:
        b.b(CoroutineSingletons.d);
        label = 1;
        $onClick.invoke($actionForClick, 0);
        if (if-ne(Function2.invoke(..), CoroutineSingletons.d)) goto L_28;
        return CoroutineSingletons.d;
      L_28:
        ButtonComponentViewKt$ButtonComponentView$3.access$invoke$lambda$3($myActionInProgress$delegate, 0);
        PaywallState$Loaded$Components.update$default($state, 0, 0, Boolean.FALSE, 3, 0);
        return Unit.a;
      L_3b:
        ButtonComponentViewKt$ButtonComponentView$3.access$invoke$lambda$3($myActionInProgress$delegate, 0);
        PaywallState$Loaded$Components.update$default($state, 0, 0, Boolean.FALSE, 3, 0);
        throw $myActionInProgress$delegate;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView$3$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView$3$2$1 {
    final float $marginBottom;
    final float $marginEnd;
    final float $marginStart;
    final float $marginTop;

    public ButtonComponentViewKt$ButtonComponentView$3$2$1(float p0, float p1, float p2, float p3) {
        $marginStart = p0;
        $marginEnd = p1;
        $marginTop = p2;
        $marginBottom = p3;
        new Object();
        return;
    }

    public int maxIntrinsicHeight(hs2 p0, List p1, int p2) {
        qn3.maxIntrinsicHeight(p0, p1, p2);
        return qn3.maxIntrinsicHeight(..);
    }

    public int maxIntrinsicWidth(hs2 p0, List p1, int p2) {
        qn3.maxIntrinsicWidth(p0, p1, p2);
        return qn3.maxIntrinsicWidth(..);
    }

    public final rn3 measure-3p2s80s(sn3 p0, List p1, long p2) {
        p0.getClass();
        p1.getClass();
        p1.get(0);
        List.get(..).P(p2, v14);
        p0.k0($marginStart);
        p0.k0($marginEnd);
        p0.k0($marginTop);
        p0.k0($marginBottom);
        ButtonComponentViewKt.access$progressSize(p0, d, e, c81.k0(..), c81.k0(..), c81.k0(..), c81.k0(..));
        p1.get(1);
        ht0.a(ButtonComponentViewKt.access$progressSize(..), ButtonComponentViewKt.access$progressSize(..), ButtonComponentViewKt.access$progressSize(..), ButtonComponentViewKt.access$progressSize(..));
        List.get(..).P(ht0.a(..), v14);
        new ButtonComponentViewKt$ButtonComponentView$3$2$1$1(nn3.P(..), nn3.P(..), c81.k0(..), e, c81.k0(..), ht0.a(..));
        sn3.j0(p0, d, e, new ButtonComponentViewKt$ButtonComponentView$3$2$1$1(..));
        return sn3.j0(..);
    }

    public int minIntrinsicHeight(hs2 p0, List p1, int p2) {
        qn3.minIntrinsicHeight(p0, p1, p2);
        return qn3.minIntrinsicHeight(..);
    }

    public int minIntrinsicWidth(hs2 p0, List p1, int p2) {
        qn3.minIntrinsicWidth(p0, p1, p2);
        return qn3.minIntrinsicWidth(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView$3$2$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView$3$2$1$1 extends Lambda {
    final float $marginStartPx;
    final float $marginTopPx;
    final xk4 $progress;
    final xk4 $stack;
    final float $stackHeightMinusMargin;
    final float $stackWidthMinusMargin;

    public ButtonComponentViewKt$ButtonComponentView$3$2$1$1(xk4 p0, xk4 p1, float p2, float p3, float p4, float p5) {
        $stack = p0;
        $progress = p1;
        $marginStartPx = p2;
        $stackWidthMinusMargin = p3;
        $marginTopPx = p4;
        $stackHeightMinusMargin = p5;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        ButtonComponentViewKt$ButtonComponentView$3$2$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(h p0) {
        p0.getClass();
        h.q(p0, $stack, 0, 0);
        gn3.b($stackWidthMinusMargin);
        gn3.b($stackHeightMinusMargin);
        h.q(p0, $progress, gn3.b(..), gn3.b(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView$3$contentAlpha$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView$3$contentAlpha$2$1 extends Lambda {
    final PaywallState$Loaded$Components $anyActionInProgress$delegate;
    final uy3 $myActionInProgress$delegate;

    public ButtonComponentViewKt$ButtonComponentView$3$contentAlpha$2$1(uy3 p0, PaywallState$Loaded$Components p1) {
        $myActionInProgress$delegate = p0;
        $anyActionInProgress$delegate = p1;
        new Lambda(0);
        return;
    }

    public final Float invoke() {
        ButtonComponentViewKt$ButtonComponentView$3.access$invoke$lambda$2($myActionInProgress$delegate);
        if (if-eqz(ButtonComponentViewKt$ButtonComponentView$3.access$invoke$lambda$2(..))) goto L_a;
      L_a:
        ButtonComponentViewKt$ButtonComponentView$3.access$invoke$lambda$0($anyActionInProgress$delegate);
        if (if-eqz(ButtonComponentViewKt$ButtonComponentView$3.access$invoke$lambda$0(..))) goto L_16;
      L_16:
      L_18:
        Float.valueOf(1.0f);
        return Float.valueOf(..);
    }

    public Object invoke() {
        ButtonComponentViewKt$ButtonComponentView$3$contentAlpha$2$1.invoke();
        return ButtonComponentViewKt$ButtonComponentView$3$contentAlpha$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView$3$progressAlpha$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView$3$progressAlpha$2$1 extends Lambda {
    final uy3 $myActionInProgress$delegate;

    public ButtonComponentViewKt$ButtonComponentView$3$progressAlpha$2$1(uy3 p0) {
        $myActionInProgress$delegate = p0;
        new Lambda(0);
        return;
    }

    public final Float invoke() {
        ButtonComponentViewKt$ButtonComponentView$3.access$invoke$lambda$2($myActionInProgress$delegate);
        if (if-eqz(ButtonComponentViewKt$ButtonComponentView$3.access$invoke$lambda$2(..))) goto L_b;
      L_b:
      L_c:
        Float.valueOf(0);
        return Float.valueOf(..);
    }

    public Object invoke() {
        ButtonComponentViewKt$ButtonComponentView$3$progressAlpha$2$1.invoke();
        return ButtonComponentViewKt$ButtonComponentView$3$progressAlpha$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView$4 extends Lambda {
    final int $$changed;
    final int $$default;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final av3 $modifier;
    final Function2 $onClick;
    final PaywallState$Loaded$Components $state;
    final ButtonComponentStyle $style;

    public ButtonComponentViewKt$ButtonComponentView$4(ButtonComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, int p5, int p6) {
        $style = p0;
        $state = p1;
        $onClick = p2;
        $modifier = p3;
        $componentInteractionTracker = p4;
        $$changed = p5;
        $$default = p6;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ButtonComponentViewKt$ButtonComponentView$4.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ButtonComponentViewKt.ButtonComponentView($style, $state, $onClick, $modifier, $componentInteractionTracker, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView_Preview_Default$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView_Preview_Default$1 extends SuspendLambda {
    int label;

    public ButtonComponentViewKt$ButtonComponentView_Preview_Default$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new ButtonComponentViewKt$ButtonComponentView_Preview_Default$1(p1);
        return new ButtonComponentViewKt$ButtonComponentView_Preview_Default$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        ButtonComponentViewKt$ButtonComponentView_Preview_Default$1.create(p0, p1);
        ButtonComponentViewKt$ButtonComponentView_Preview_Default$1.invokeSuspend(Unit.a);
        return ButtonComponentViewKt$ButtonComponentView_Preview_Default$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        ButtonComponentViewKt$ButtonComponentView_Preview_Default$1.invoke(p0, p1);
        return ButtonComponentViewKt$ButtonComponentView_Preview_Default$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView_Preview_Default$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView_Preview_Default$2 extends Lambda {
    final int $$changed;

    public ButtonComponentViewKt$ButtonComponentView_Preview_Default$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ButtonComponentViewKt$ButtonComponentView_Preview_Default$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ButtonComponentViewKt.access$ButtonComponentView_Preview_Default(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1 extends SuspendLambda {
    int label;

    public ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1(p1);
        return new ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1.create(p0, p1);
        ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1.invokeSuspend(Unit.a);
        return ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1.invoke(p0, p1);
        return ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.button.ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.button;

final class ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$2 extends Lambda {
    final int $$changed;

    public ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ButtonComponentViewKt.access$ButtonComponentView_Preview_Narrow(p0, ec4.S(..));
        return;
    }

}

