// Package bundle: com.revenuecat.purchases.ui.revenuecatui.customercenter.extensions (2 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.extensions.SubscriptionOptionExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.extensions;

public final class SubscriptionOptionExtensionsKt {
    public static final String getLocalizedDescription(SubscriptionOption p0, CustomerCenterConfigData$Localization p1, Locale p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getPricingPhases();
        List.size();
        if (if-eq(List.size(..), 2)) goto L_2f;
        if (if-eq(List.size(..), 3)) goto L_2a;
        p0.getPricingPhases();
        CollectionsKt.N(SubscriptionOption.getPricingPhases(..));
        CollectionsKt.N(..).getPrice();
        PricingPhase.getPrice(..).getFormatted();
        return Price.getFormatted(..);
      L_2a:
        SubscriptionOptionExtensionsKt.getThreePhaseDescription(Price.getFormatted(..), p1, p2);
        return SubscriptionOptionExtensionsKt.getThreePhaseDescription(..);
      L_2f:
        SubscriptionOptionExtensionsKt.getTwoPhaseDescription(SubscriptionOptionExtensionsKt.getThreePhaseDescription(..), p1, p2);
        return SubscriptionOptionExtensionsKt.getTwoPhaseDescription(..);
    }

    private static final String getThreePhaseDescription(SubscriptionOption p0, CustomerCenterConfigData$Localization p1, Locale p2) {
        p0.getPricingPhases();
        CollectionsKt.N(SubscriptionOption.getPricingPhases(..));
        p0.getPricingPhases();
        List.get(1);
        p0.getPricingPhases();
        CollectionsKt.U(SubscriptionOption.getPricingPhases(..));
        CollectionsKt.U(..).getPrice();
        CollectionsKt.U(..).getBillingPeriod();
        PriceExtensionsKt.localizedPerPeriod(PricingPhase.getPrice(..), PricingPhase.getBillingPeriod(..), p2, 0);
        CollectionsKt.N(..).getOfferPaymentMode();
        if (if-eq(PricingPhase.getOfferPaymentMode(..), OfferPaymentMode.FREE_TRIAL)) goto L_39;
        SubscriptionOptionExtensionsKt.getTwoPhaseDescription(p0, p1, p2);
        return SubscriptionOptionExtensionsKt.getTwoPhaseDescription(..);
      L_39:
        SubscriptionOptionExtensionsKt.localizedTotalDuration(CollectionsKt.N(..), p2);
        SubscriptionOptionExtensionsKt.localizedTotalDuration(List.get(..), p2);
        List.get(..).getBillingCycleCount();
        if (if-eqz(PricingPhase.getBillingCycleCount(..))) goto L_4b;
        Integer.intValue();
      L_4b:
        List.get(..).getPrice();
        List.get(..).getBillingPeriod();
        PriceExtensionsKt.localizedPerPeriod(PricingPhase.getPrice(..), PricingPhase.getBillingPeriod(..), p2, 0);
        new Pair(CustomerCenterConfigData$Localization$VariableName.SUB_OFFER_DURATION, SubscriptionOptionExtensionsKt.localizedTotalDuration(..));
        new Pair(CustomerCenterConfigData$Localization$VariableName.SUB_OFFER_DURATION_2, SubscriptionOptionExtensionsKt.localizedTotalDuration(..));
        List.get(..).getPrice();
        PricingPhase.getPrice(..).getFormatted();
        new Pair(CustomerCenterConfigData$Localization$VariableName.SUB_OFFER_PRICE_2, Price.getFormatted(..));
        new Pair(CustomerCenterConfigData$Localization$VariableName.DISCOUNTED_RECURRING_PAYMENT_PRICE_PER_PERIOD, PriceExtensionsKt.localizedPerPeriod(..));
        new Pair(CustomerCenterConfigData$Localization$VariableName.PRICE, PriceExtensionsKt.localizedPerPeriod(..));
        String.valueOf(Integer.intValue(..));
        new Pair(CustomerCenterConfigData$Localization$VariableName.DISCOUNTED_RECURRING_PAYMENT_CYCLES, String.valueOf(..));
        c.f(Pair.<init>(..));
        List.get(..).getOfferPaymentMode();
        if (if-nez(PricingPhase.getOfferPaymentMode(..))) goto L_9d;
      L_9d:
        -1.ordinal();
      L_a5:
        if (if-eq(Enum.ordinal(..), 2)) goto L_b7;
        if (if-eq(Enum.ordinal(..), 3)) goto L_ac;
        return PriceExtensionsKt.localizedPerPeriod(..);
      L_ac:
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.FREE_TRIAL_DISCOUNTED_RECURRING_PAYMENT_THEN_PRICE);
        SubscriptionOptionExtensionsKt.replaceVariables(CustomerCenterConfigData$Localization.commonLocalizedString(..), c.f(..));
        return SubscriptionOptionExtensionsKt.replaceVariables(..);
      L_b7:
        CustomerCenterConfigData$Localization.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.FREE_TRIAL_SINGLE_PAYMENT_THEN_PRICE);
        SubscriptionOptionExtensionsKt.replaceVariables(CustomerCenterConfigData$Localization.commonLocalizedString(..), SubscriptionOptionExtensionsKt.replaceVariables(..));
        return SubscriptionOptionExtensionsKt.replaceVariables(..);
    }

    private static final String getTwoPhaseDescription(SubscriptionOption p0, CustomerCenterConfigData$Localization p1, Locale p2) {
        p0.getPricingPhases();
        CollectionsKt.N(SubscriptionOption.getPricingPhases(..));
        SubscriptionOptionExtensionsKt.localizedTotalDuration(CollectionsKt.N(..), p2);
        p0.getPricingPhases();
        CollectionsKt.U(SubscriptionOption.getPricingPhases(..));
        CollectionsKt.U(..).getPrice();
        CollectionsKt.U(..).getBillingPeriod();
        PriceExtensionsKt.localizedPerPeriod(PricingPhase.getPrice(..), PricingPhase.getBillingPeriod(..), p2, 0);
        CollectionsKt.N(..).getBillingCycleCount();
        if (if-eqz(PricingPhase.getBillingCycleCount(..))) goto L_31;
        Integer.intValue();
      L_31:
      L_32:
        CollectionsKt.N(..).getPrice();
        CollectionsKt.N(..).getBillingPeriod();
        PriceExtensionsKt.localizedPerPeriod(PricingPhase.getPrice(..), PricingPhase.getBillingPeriod(..), p2, 0);
        new Pair(CustomerCenterConfigData$Localization$VariableName.SUB_OFFER_DURATION, SubscriptionOptionExtensionsKt.localizedTotalDuration(..));
        CollectionsKt.N(..).getPrice();
        PricingPhase.getPrice(..).getFormatted();
        new Pair(CustomerCenterConfigData$Localization$VariableName.SUB_OFFER_PRICE, Price.getFormatted(..));
        new Pair(CustomerCenterConfigData$Localization$VariableName.PRICE, PriceExtensionsKt.localizedPerPeriod(..));
        new Pair(CustomerCenterConfigData$Localization$VariableName.DISCOUNTED_RECURRING_PAYMENT_PRICE_PER_PERIOD, PriceExtensionsKt.localizedPerPeriod(..));
        String.valueOf(1);
        new Pair(CustomerCenterConfigData$Localization$VariableName.DISCOUNTED_RECURRING_PAYMENT_CYCLES, String.valueOf(..));
        c.f(Pair.<init>(..));
        CollectionsKt.N(..).getOfferPaymentMode();
        if (if-nez(PricingPhase.getOfferPaymentMode(..))) goto L_7d;
      L_7d:
        -1.ordinal();
      L_85:
        if (if-eq(Enum.ordinal(..), 1)) goto L_a4;
        if (if-eq(Enum.ordinal(..), 2)) goto L_99;
        if (if-eq(Enum.ordinal(..), 3)) goto L_8e;
        return PriceExtensionsKt.localizedPerPeriod(..);
      L_8e:
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.DISCOUNTED_RECURRING_PAYMENT_THEN_PRICE);
        SubscriptionOptionExtensionsKt.replaceVariables(CustomerCenterConfigData$Localization.commonLocalizedString(..), c.f(..));
        return SubscriptionOptionExtensionsKt.replaceVariables(..);
      L_99:
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.SINGLE_PAYMENT_THEN_PRICE);
        SubscriptionOptionExtensionsKt.replaceVariables(CustomerCenterConfigData$Localization.commonLocalizedString(..), c.f(..));
        return SubscriptionOptionExtensionsKt.replaceVariables(..);
      L_a4:
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.FREE_TRIAL_THEN_PRICE);
        SubscriptionOptionExtensionsKt.replaceVariables(CustomerCenterConfigData$Localization.commonLocalizedString(..), c.f(..));
        return SubscriptionOptionExtensionsKt.replaceVariables(..);
    }

    private static final String localizedTotalDuration(PricingPhase p0, Locale p1) {
        p0.getBillingCycleCount();
        if (if-eqz(PricingPhase.getBillingCycleCount(..))) goto L_b;
        Integer.intValue();
      L_b:
      L_c:
        p0.getBillingPeriod();
        PricingPhase.getBillingPeriod(..).getValue();
        MeasureFormat.getInstance(p1, MeasureFormat$FormatWidth.WIDE);
        Integer.valueOf(Period.getValue(..));
        p0.getBillingPeriod();
        PricingPhase.getBillingPeriod(..).getUnit();
        PeriodExtensionsKt.getMeasureUnit(Period.getUnit(..));
        new Measure(Integer.valueOf(..), PeriodExtensionsKt.getMeasureUnit(..));
        MeasureFormat.getInstance(..).format(new Measure(..));
        Format.format(..).getClass();
        return Format.format(..);
    }

    private static final String replaceVariables(String p0, Map p1) {
        new Regex("\\{\\{\\s*([^}]+)\\s*\\}\\}");
        new SubscriptionOptionExtensionsKt$replaceVariables$1(p1);
        new Regex(..).f(p0, new SubscriptionOptionExtensionsKt$replaceVariables$1(..));
        return Regex.f(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.extensions.SubscriptionOptionExtensionsKt$replaceVariables$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.extensions;

final class SubscriptionOptionExtensionsKt$replaceVariables$1 extends Lambda {
    final Map $replacements;

    public SubscriptionOptionExtensionsKt$replaceVariables$1(Map p0) {
        $replacements = p0;
        new Lambda(1);
        return;
    }

    public final CharSequence invoke(MatchResult p0) {
        p0.getClass();
        p0.b();
        MatchResult.b(..).get(1);
        StringsKt.h0(List.get(..));
        StringsKt.h0(..).toString();
        $replacements.entrySet();
        Map.entrySet(..).iterator();
      L_22:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_40;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).getIdentifier();
        Intrinsics.c(CustomerCenterConfigData$Localization$VariableName.getIdentifier(..), Object.toString(..));
        if (if-eqz(Intrinsics.c(..))) goto L_22;
      L_40:
      L_41:
        if (if-eqz(0)) goto L_4e;
        0.getValue();
        if (if-eqz(Map$Entry.getValue(..))) goto L_4e;
        return Map$Entry.getValue(..);
      L_4e:
        p0.getValue();
        return MatchResult.getValue(..);
    }

    public Object invoke(Object p0) {
        SubscriptionOptionExtensionsKt$replaceVariables$1.invoke(p0);
        return SubscriptionOptionExtensionsKt$replaceVariables$1.invoke(..);
    }

}

