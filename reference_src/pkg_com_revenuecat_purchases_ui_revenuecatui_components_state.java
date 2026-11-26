// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.state (5 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.state.PackageAwareDelegate
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.state;

public final class PackageAwareDelegate {
    public static final int $stable = 8;
    private final zt5 isSelected$delegate;
    private final zt5 offerEligibility$delegate;
    private final Function0 selectedOfferEligibilityProvider;
    private final Function0 selectedPackageInfoProvider;
    private final Function0 selectedTabIndexProvider;
    private final PackageContext style;

    public PackageAwareDelegate(PackageContext p0, Function0 p1, Function0 p2, Function0 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        style = p0;
        selectedPackageInfoProvider = p1;
        selectedTabIndexProvider = p2;
        selectedOfferEligibilityProvider = p3;
        new PackageAwareDelegate$isSelected$2(new Object(..));
        h.e(new PackageAwareDelegate$isSelected$2(..));
        isSelected$delegate = h.e(..);
        new PackageAwareDelegate$offerEligibility$2(new Object(..));
        h.e(new PackageAwareDelegate$offerEligibility$2(..));
        offerEligibility$delegate = h.e(..);
        return;
    }

    public static final Function0 access$getSelectedOfferEligibilityProvider$p(PackageAwareDelegate p0) {
        return selectedOfferEligibilityProvider;
    }

    public static final Function0 access$getSelectedPackageInfoProvider$p(PackageAwareDelegate p0) {
        return selectedPackageInfoProvider;
    }

    public static final Function0 access$getSelectedTabIndexProvider$p(PackageAwareDelegate p0) {
        return selectedTabIndexProvider;
    }

    public static final PackageContext access$getStyle$p(PackageAwareDelegate p0) {
        return style;
    }

    public final OfferEligibility getOfferEligibility() {
        offerEligibility$delegate.getValue();
        return zt5.getValue(..);
    }

    public final boolean isSelected() {
        isSelected$delegate.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.state.PackageContext
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.state;

public abstract class PackageContext {
    public static boolean access$computeIsSelected$jd(PackageContext p0, PaywallState$Loaded$Components$SelectedPackageInfo p1, int p2) {
        p0.computeIsSelected(p1, p2);
        return PackageContext.computeIsSelected(..);
    }

    public static String access$getPackageUniqueId$jd(PackageContext p0) {
        p0.getPackageUniqueId();
        return PackageContext.getPackageUniqueId(..);
    }

    public static OfferEligibility access$resolveOfferEligibility$jd(PackageContext p0, OfferEligibility p1) {
        p0.resolveOfferEligibility(p1);
        return PackageContext.resolveOfferEligibility(..);
    }

    public boolean computeIsSelected(PaywallState$Loaded$Components$SelectedPackageInfo p0, int p1) {
        PackageContext.getPackageUniqueId();
        PackageContext.getRcPackage();
        PackageContext.getTabIndex();
        if (if-eqz(PackageContext.getPackageUniqueId(..))) goto L_1a;
        if (if-eqz(p0)) goto L_15;
        p0.getUniqueId();
      L_15:
        Object.equals(PaywallState$Loaded$Components$SelectedPackageInfo.getUniqueId(..));
        return Object.equals(..);
      L_1a:
        if (if-eqz(PackageContext.getRcPackage(..))) goto L_31;
        PackageContext.getRcPackage(..).getIdentifier();
        if (if-eqz(p0)) goto L_2c;
        p0.getRcPackage();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..))) goto L_2c;
        Package.getIdentifier();
      L_2c:
        Intrinsics.c(Package.getIdentifier(..), Package.getIdentifier(..));
        return Intrinsics.c(..);
      L_31:
        if (if-eqz(Intrinsics.c(..))) goto L_3c;
        Intrinsics.c(..).intValue();
        if (if-ne(Integer.intValue(..), p1)) goto L_3c;
        return 1;
      L_3c:
        return 0;
    }

    public abstract OfferEligibility getOfferEligibility() {
        // native or abstract
    }

    public String getPackageUniqueId() {
        PackageContext.getRcPackage();
        if (if-nez(PackageContext.getRcPackage(..))) goto L_8;
        return 0;
      L_8:
        PackageContext.getResolvedOffer();
        if (if-eqz(v2)) goto L_13;
      L_13:
      L_14:
        if (if-eqz(0)) goto L_20;
        0.getOption();
        if (if-eqz(ResolvedOffer$ConfiguredOffer.getOption(..))) goto L_20;
        SubscriptionOption.getId();
      L_20:
        if (if-eqz(SubscriptionOption.getId(..))) goto L_3b;
        new StringBuilder();
        PackageContext.getRcPackage(..).getIdentifier();
        new StringBuilder(..).append(Package.getIdentifier(..));
        new StringBuilder(..).append(58);
        new StringBuilder(..).append(SubscriptionOption.getId(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_3b:
        58.getIdentifier();
        return Package.getIdentifier(..);
    }

    public abstract Package getRcPackage() {
        // native or abstract
    }

    public abstract ResolvedOffer getResolvedOffer() {
        // native or abstract
    }

    public abstract Integer getTabIndex() {
        // native or abstract
    }

    public OfferEligibility resolveOfferEligibility(OfferEligibility p0) {
        p0.getClass();
        PackageContext.getOfferEligibility();
        if (if-nez(PackageContext.getOfferEligibility(..))) goto L_a;
        return p0;
      L_a:
        return PackageContext.getOfferEligibility(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.state.PackageAwareDelegate$isSelected$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.state;

final class PackageAwareDelegate$isSelected$2 extends Lambda {
    final PackageAwareDelegate this$0;

    public PackageAwareDelegate$isSelected$2(PackageAwareDelegate p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        PackageAwareDelegate.access$getStyle$p(this$0);
        PackageAwareDelegate.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        PackageAwareDelegate.access$getSelectedTabIndexProvider$p(this$0);
        Function0.invoke();
        Function0.invoke(..).intValue();
        PackageContext.computeIsSelected(Function0.invoke(..), Number.intValue(..));
        Boolean.valueOf(PackageContext.computeIsSelected(..));
        return Boolean.valueOf(..);
    }

    public Object invoke() {
        PackageAwareDelegate$isSelected$2.invoke();
        return PackageAwareDelegate$isSelected$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.state.PackageAwareDelegate$offerEligibility$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.state;

final class PackageAwareDelegate$offerEligibility$2 extends Lambda {
    final PackageAwareDelegate this$0;

    public PackageAwareDelegate$offerEligibility$2(PackageAwareDelegate p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final OfferEligibility invoke() {
        PackageAwareDelegate.access$getStyle$p(this$0);
        PackageAwareDelegate.access$getSelectedOfferEligibilityProvider$p(this$0);
        Function0.invoke();
        PackageContext.resolveOfferEligibility(Function0.invoke(..));
        return PackageContext.resolveOfferEligibility(..);
    }

    public Object invoke() {
        PackageAwareDelegate$offerEligibility$2.invoke();
        return PackageAwareDelegate$offerEligibility$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.state.PackageContext$DefaultImpls
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.state;

public final class PackageContext$DefaultImpls {
    public static boolean computeIsSelected(PackageContext p0, PaywallState$Loaded$Components$SelectedPackageInfo p1, int p2) {
        PackageContext.access$computeIsSelected$jd(p0, p1, p2);
        return PackageContext.access$computeIsSelected$jd(..);
    }

    public static String getPackageUniqueId(PackageContext p0) {
        PackageContext.access$getPackageUniqueId$jd(p0);
        return PackageContext.access$getPackageUniqueId$jd(..);
    }

    public static OfferEligibility resolveOfferEligibility(PackageContext p0, OfferEligibility p1) {
        p1.getClass();
        PackageContext.access$resolveOfferEligibility$jd(p0, p1);
        return PackageContext.access$resolveOfferEligibility$jd(..);
    }

}

