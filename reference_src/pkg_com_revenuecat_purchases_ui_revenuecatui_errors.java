// Package bundle: com.revenuecat.purchases.ui.revenuecatui.errors (23 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PackageConfigurationError
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PackageConfigurationError extends Throwable {
    public static final int $stable;
    private final String message;

    public PackageConfigurationError(String p0) {
        p0.getClass();
        new Throwable(p0);
        message = p0;
        return;
    }

    public String getMessage() {
        return message;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public abstract class PaywallValidationError extends Throwable {
    public static final int $stable;

    private PaywallValidationError() {
        new Throwable();
        return;
    }

    public PaywallValidationError(DefaultConstructorMarker p0) {
        new PaywallValidationError();
        return;
    }

    public final String associatedErrorString(Offering p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_2a;
        PaywallValidationError$InvalidIcons.getInvalidIcons();
        CollectionsKt.S(PaywallValidationError$InvalidIcons.getInvalidIcons(..), 0, 0, 0, 0, 63);
        Arrays.copyOf(v8, 1);
        String.format("One or more icons were not recognized: %s", Arrays.copyOf(..));
        return String.format(..);
      L_2a:
        if (if-eqz(v0)) goto L_43;
        String.format(..).getTemplateName();
        Arrays.copyOf(v8, 1);
        String.format("Template name is not recognized: %s", Arrays.copyOf(..));
        return String.format(..);
      L_43:
        if (if-eqz(v0)) goto L_69;
        String.format(..).getUnrecognizedVariables();
        CollectionsKt.S(PaywallValidationError$InvalidVariables.getUnrecognizedVariables(..), 0, 0, 0, 0, 63);
        Arrays.copyOf(v8, 1);
        String.format("There were some errors validating variables in the paywall strings. The unrecognized variables are: %s", Arrays.copyOf(..));
        return String.format(..);
      L_69:
        if (if-eqz(v0)) goto L_80;
        Offering.getIdentifier();
        Arrays.copyOf(v8, 1);
        String.format("Displaying default template because paywall is missing for offering '%s'. If you expected to see a v2 Paywall, make sure it is published.", Arrays.copyOf(..));
        return String.format(..);
      L_80:
        if (if-eqz(v0)) goto L_97;
        Offering.getIdentifier();
        Arrays.copyOf(v8, 1);
        String.format("Displaying default template because paywall tiers are missing for offering '%s'.", Arrays.copyOf(..));
        return String.format(..);
      L_97:
        if (if-eqz("Displaying default template because paywall tiers are missing for offering '%s'.")) goto L_bd;
        String.format(..).getTierIds();
        CollectionsKt.S(PaywallValidationError$MissingTierConfigurations.getTierIds(..), 0, 0, 0, 0, 63);
        Arrays.copyOf(v8, 1);
        String.format("There are required tier configurations missing for: '%s'.", Arrays.copyOf(..));
        return String.format(..);
      L_bd:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_c8;
        String.format(..).getMessage();
        return PaywallValidationError$MissingStringLocalization.getMessage(..);
      L_c8:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_d3;
        PaywallValidationError$MissingImageLocalization.getMessage();
        return PaywallValidationError$MissingImageLocalization.getMessage(..);
      L_d3:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_de;
        PaywallValidationError$MissingVideoLocalization.getMessage();
        return PaywallValidationError$MissingVideoLocalization.getMessage(..);
      L_de:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_e9;
        PaywallValidationError$AllLocalizationsMissing.getMessage();
        return PaywallValidationError$AllLocalizationsMissing.getMessage(..);
      L_e9:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_f4;
        PaywallValidationError$AllVariableLocalizationsMissing.getMessage();
        return PaywallValidationError$AllVariableLocalizationsMissing.getMessage(..);
      L_f4:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_ff;
        PaywallValidationError$MissingPackage.getMessage();
        return PaywallValidationError$MissingPackage.getMessage(..);
      L_ff:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_10a;
        PaywallValidationError$MissingColorAlias.getMessage();
        return PaywallValidationError$MissingColorAlias.getMessage(..);
      L_10a:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_115;
        PaywallValidationError$AliasedColorIsAlias.getMessage();
        return PaywallValidationError$AliasedColorIsAlias.getMessage(..);
      L_115:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_120;
        PaywallValidationError$MissingFontAlias.getMessage();
        return PaywallValidationError$MissingFontAlias.getMessage(..);
      L_120:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_127;
        return "Paywalls V2 does not support footer modes. Falling back to legacy fallback paywall.";
      L_127:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_132;
        PaywallValidationError$TabsComponentWithoutTabs.getMessage();
        return PaywallValidationError$TabsComponentWithoutTabs.getMessage(..);
      L_132:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_13d;
        PaywallValidationError$TabControlNotInTab.getMessage();
        return PaywallValidationError$TabControlNotInTab.getMessage(..);
      L_13d:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_148;
        PaywallValidationError$UnsupportedBackgroundType.getMessage();
        return PaywallValidationError$UnsupportedBackgroundType.getMessage(..);
      L_148:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_153;
        PaywallValidationError$RootComponentUnsupportedProperties.getMessage();
        return PaywallValidationError$RootComponentUnsupportedProperties.getMessage(..);
      L_153:
        if (if-eqz("There are required tier configurations missing for: '%s'.")) goto L_15e;
        PaywallValidationError$WorkflowButtonMissingComponentId.getMessage();
        return PaywallValidationError$WorkflowButtonMissingComponentId.getMessage(..);
      L_15e:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$AliasedColorIsAlias
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$AliasedColorIsAlias extends PaywallValidationError {
    public static final int $stable;
    private final String alias;
    private final String aliasedValue;
    private final String message;

    private PaywallValidationError$AliasedColorIsAlias(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new PaywallValidationError(0);
        alias = p0;
        aliasedValue = p1;
        Arrays.copyOf(PaywallValidationError.<init>(..), 2);
        String.format("Aliased color '%s' has an aliased value '%s', which is not allowed.", Arrays.copyOf(..));
        message = String.format(..);
        return;
    }

    public PaywallValidationError$AliasedColorIsAlias(String p0, String p1, DefaultConstructorMarker p2) {
        new PaywallValidationError$AliasedColorIsAlias(p0, p1);
        return;
    }

    public static PaywallValidationError$AliasedColorIsAlias copy-tjeIzsg$default(PaywallValidationError$AliasedColorIsAlias p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy-tjeIzsg(alias, aliasedValue);
        return PaywallValidationError$AliasedColorIsAlias.copy-tjeIzsg(..);
    }

    public final String component1-671NwFM() {
        return alias;
    }

    public final String component2-671NwFM() {
        return aliasedValue;
    }

    public final PaywallValidationError$AliasedColorIsAlias copy-tjeIzsg(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new PaywallValidationError$AliasedColorIsAlias(p0, p1, 0);
        return new PaywallValidationError$AliasedColorIsAlias(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        ColorAlias.equals-impl0(alias, alias);
        if (if-nez(ColorAlias.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        ColorAlias.equals-impl0(aliasedValue, aliasedValue);
        if (if-nez(ColorAlias.equals-impl0(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getAlias-671NwFM() {
        return alias;
    }

    public final String getAliasedValue-671NwFM() {
        return aliasedValue;
    }

    public String getMessage() {
        return message;
    }

    public int hashCode() {
        ColorAlias.hashCode-impl(alias);
        ColorAlias.hashCode-impl(aliasedValue);
        return ColorAlias.hashCode-impl(..);
    }

    public String toString() {
        new StringBuilder("AliasedColorIsAlias(alias=");
        ColorAlias.toString-impl(alias);
        new StringBuilder(..).append(ColorAlias.toString-impl(..));
        new StringBuilder(..).append(", aliasedValue=");
        ColorAlias.toString-impl(aliasedValue);
        new StringBuilder(..).append(ColorAlias.toString-impl(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$AllLocalizationsMissing
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$AllLocalizationsMissing extends PaywallValidationError {
    public static final int $stable;
    private final String locale;
    private final String message;

    private PaywallValidationError$AllLocalizationsMissing(String p0) {
        p0.getClass();
        new PaywallValidationError(0);
        locale = p0;
        Arrays.copyOf(PaywallValidationError.<init>(..), 1);
        String.format("All localizations for locale '%s' are missing.", Arrays.copyOf(..));
        message = String.format(..);
        return;
    }

    public PaywallValidationError$AllLocalizationsMissing(String p0, DefaultConstructorMarker p1) {
        new PaywallValidationError$AllLocalizationsMissing(p0);
        return;
    }

    public static PaywallValidationError$AllLocalizationsMissing copy-_KYeFs0$default(PaywallValidationError$AllLocalizationsMissing p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy-_KYeFs0(locale);
        return PaywallValidationError$AllLocalizationsMissing.copy-_KYeFs0(..);
    }

    public final String component1-uqtKvyA() {
        return locale;
    }

    public final PaywallValidationError$AllLocalizationsMissing copy-_KYeFs0(String p0) {
        p0.getClass();
        new PaywallValidationError$AllLocalizationsMissing(p0, 0);
        return new PaywallValidationError$AllLocalizationsMissing(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        LocaleId.equals-impl0(locale, locale);
        if (if-nez(LocaleId.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getLocale-uqtKvyA() {
        return locale;
    }

    public String getMessage() {
        return message;
    }

    public int hashCode() {
        LocaleId.hashCode-impl(locale);
        return LocaleId.hashCode-impl(..);
    }

    public String toString() {
        new StringBuilder("AllLocalizationsMissing(locale=");
        LocaleId.toString-impl(locale);
        new StringBuilder(..).append(LocaleId.toString-impl(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$AllVariableLocalizationsMissing
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$AllVariableLocalizationsMissing extends PaywallValidationError {
    public static final int $stable;
    private final String locale;
    private final String message;

    private PaywallValidationError$AllVariableLocalizationsMissing(String p0) {
        p0.getClass();
        new PaywallValidationError(0);
        locale = p0;
        Arrays.copyOf(PaywallValidationError.<init>(..), 1);
        String.format("All variable localizations for locale '%s' are missing.", Arrays.copyOf(..));
        message = String.format(..);
        return;
    }

    public PaywallValidationError$AllVariableLocalizationsMissing(String p0, DefaultConstructorMarker p1) {
        new PaywallValidationError$AllVariableLocalizationsMissing(p0);
        return;
    }

    public static PaywallValidationError$AllVariableLocalizationsMissing copy-_KYeFs0$default(PaywallValidationError$AllVariableLocalizationsMissing p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy-_KYeFs0(locale);
        return PaywallValidationError$AllVariableLocalizationsMissing.copy-_KYeFs0(..);
    }

    public final String component1-uqtKvyA() {
        return locale;
    }

    public final PaywallValidationError$AllVariableLocalizationsMissing copy-_KYeFs0(String p0) {
        p0.getClass();
        new PaywallValidationError$AllVariableLocalizationsMissing(p0, 0);
        return new PaywallValidationError$AllVariableLocalizationsMissing(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        LocaleId.equals-impl0(locale, locale);
        if (if-nez(LocaleId.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getLocale-uqtKvyA() {
        return locale;
    }

    public String getMessage() {
        return message;
    }

    public int hashCode() {
        LocaleId.hashCode-impl(locale);
        return LocaleId.hashCode-impl(..);
    }

    public String toString() {
        new StringBuilder("AllVariableLocalizationsMissing(locale=");
        LocaleId.toString-impl(locale);
        new StringBuilder(..).append(LocaleId.toString-impl(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$InvalidIcons
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$InvalidIcons extends PaywallValidationError {
    public static final int $stable = 8;
    private final Set invalidIcons;

    public PaywallValidationError$InvalidIcons(Set p0) {
        p0.getClass();
        new PaywallValidationError(0);
        invalidIcons = p0;
        return;
    }

    public static PaywallValidationError$InvalidIcons copy$default(PaywallValidationError$InvalidIcons p0, Set p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(invalidIcons);
        return PaywallValidationError$InvalidIcons.copy(..);
    }

    public final Set component1() {
        return invalidIcons;
    }

    public final PaywallValidationError$InvalidIcons copy(Set p0) {
        p0.getClass();
        new PaywallValidationError$InvalidIcons(p0);
        return new PaywallValidationError$InvalidIcons(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(invalidIcons, invalidIcons);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Set getInvalidIcons() {
        return invalidIcons;
    }

    public int hashCode() {
        invalidIcons.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("InvalidIcons(invalidIcons=");
        new StringBuilder(..).append(invalidIcons);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$InvalidModeForComponentsPaywall
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$InvalidModeForComponentsPaywall extends PaywallValidationError {
    public static final int $stable;
    public static final PaywallValidationError$InvalidModeForComponentsPaywall INSTANCE;

    static <clinit>() {
        new PaywallValidationError$InvalidModeForComponentsPaywall();
        INSTANCE = new PaywallValidationError$InvalidModeForComponentsPaywall(..);
        return;
    }

    private PaywallValidationError$InvalidModeForComponentsPaywall() {
        new PaywallValidationError(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$InvalidTemplate
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$InvalidTemplate extends PaywallValidationError {
    public static final int $stable;
    private final String templateName;

    public PaywallValidationError$InvalidTemplate(String p0) {
        p0.getClass();
        new PaywallValidationError(0);
        templateName = p0;
        return;
    }

    public static PaywallValidationError$InvalidTemplate copy$default(PaywallValidationError$InvalidTemplate p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(templateName);
        return PaywallValidationError$InvalidTemplate.copy(..);
    }

    public final String component1() {
        return templateName;
    }

    public final PaywallValidationError$InvalidTemplate copy(String p0) {
        p0.getClass();
        new PaywallValidationError$InvalidTemplate(p0);
        return new PaywallValidationError$InvalidTemplate(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(templateName, templateName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getTemplateName() {
        return templateName;
    }

    public int hashCode() {
        templateName.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("InvalidTemplate(templateName=");
        sx2.r(new StringBuilder(..), templateName, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$InvalidVariables
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$InvalidVariables extends PaywallValidationError {
    public static final int $stable = 8;
    private final Set unrecognizedVariables;

    public PaywallValidationError$InvalidVariables(Set p0) {
        p0.getClass();
        new PaywallValidationError(0);
        unrecognizedVariables = p0;
        return;
    }

    public static PaywallValidationError$InvalidVariables copy$default(PaywallValidationError$InvalidVariables p0, Set p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(unrecognizedVariables);
        return PaywallValidationError$InvalidVariables.copy(..);
    }

    public final Set component1() {
        return unrecognizedVariables;
    }

    public final PaywallValidationError$InvalidVariables copy(Set p0) {
        p0.getClass();
        new PaywallValidationError$InvalidVariables(p0);
        return new PaywallValidationError$InvalidVariables(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(unrecognizedVariables, unrecognizedVariables);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Set getUnrecognizedVariables() {
        return unrecognizedVariables;
    }

    public int hashCode() {
        unrecognizedVariables.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("InvalidVariables(unrecognizedVariables=");
        new StringBuilder(..).append(unrecognizedVariables);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$MissingColorAlias
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$MissingColorAlias extends PaywallValidationError {
    public static final int $stable;
    private final String alias;
    private final String message;

    private PaywallValidationError$MissingColorAlias(String p0) {
        p0.getClass();
        new PaywallValidationError(0);
        alias = p0;
        Arrays.copyOf(PaywallValidationError.<init>(..), 1);
        String.format("Aliased color '%s' does not exist.", Arrays.copyOf(..));
        message = String.format(..);
        return;
    }

    public PaywallValidationError$MissingColorAlias(String p0, DefaultConstructorMarker p1) {
        new PaywallValidationError$MissingColorAlias(p0);
        return;
    }

    public static PaywallValidationError$MissingColorAlias copy-iZ0V_xs$default(PaywallValidationError$MissingColorAlias p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy-iZ0V_xs(alias);
        return PaywallValidationError$MissingColorAlias.copy-iZ0V_xs(..);
    }

    public final String component1-671NwFM() {
        return alias;
    }

    public final PaywallValidationError$MissingColorAlias copy-iZ0V_xs(String p0) {
        p0.getClass();
        new PaywallValidationError$MissingColorAlias(p0, 0);
        return new PaywallValidationError$MissingColorAlias(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        ColorAlias.equals-impl0(alias, alias);
        if (if-nez(ColorAlias.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getAlias-671NwFM() {
        return alias;
    }

    public String getMessage() {
        return message;
    }

    public int hashCode() {
        ColorAlias.hashCode-impl(alias);
        return ColorAlias.hashCode-impl(..);
    }

    public String toString() {
        new StringBuilder("MissingColorAlias(alias=");
        ColorAlias.toString-impl(alias);
        new StringBuilder(..).append(ColorAlias.toString-impl(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$MissingFontAlias
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$MissingFontAlias extends PaywallValidationError {
    public static final int $stable;
    private final String alias;
    private final String message;

    private PaywallValidationError$MissingFontAlias(String p0) {
        p0.getClass();
        new PaywallValidationError(0);
        alias = p0;
        Arrays.copyOf(PaywallValidationError.<init>(..), 1);
        String.format("Aliased font '%s' does not exist.", Arrays.copyOf(..));
        message = String.format(..);
        return;
    }

    public PaywallValidationError$MissingFontAlias(String p0, DefaultConstructorMarker p1) {
        new PaywallValidationError$MissingFontAlias(p0);
        return;
    }

    public static PaywallValidationError$MissingFontAlias copy-Qd9eHpM$default(PaywallValidationError$MissingFontAlias p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy-Qd9eHpM(alias);
        return PaywallValidationError$MissingFontAlias.copy-Qd9eHpM(..);
    }

    public final String component1-BejUyPs() {
        return alias;
    }

    public final PaywallValidationError$MissingFontAlias copy-Qd9eHpM(String p0) {
        p0.getClass();
        new PaywallValidationError$MissingFontAlias(p0, 0);
        return new PaywallValidationError$MissingFontAlias(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        FontAlias.equals-impl0(alias, alias);
        if (if-nez(FontAlias.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getAlias-BejUyPs() {
        return alias;
    }

    public String getMessage() {
        return message;
    }

    public int hashCode() {
        FontAlias.hashCode-impl(alias);
        return FontAlias.hashCode-impl(..);
    }

    public String toString() {
        new StringBuilder("MissingFontAlias(alias=");
        FontAlias.toString-impl(alias);
        new StringBuilder(..).append(FontAlias.toString-impl(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$MissingImageLocalization
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$MissingImageLocalization extends PaywallValidationError {
    public static final int $stable;
    private final String key;
    private final String locale;
    private final String message;

    private PaywallValidationError$MissingImageLocalization(String p0, String p1) {
        p0.getClass();
        new PaywallValidationError(0);
        key = p0;
        locale = p1;
        if (if-eqz(p1)) goto L_1d;
        Arrays.copyOf(PaywallValidationError.<init>(..), 2);
        String.format("Missing image localization for property with id: '%s', for locale: '%s'.", Arrays.copyOf(..));
      L_1d:
        Arrays.copyOf(v2, 1);
        String.format("Missing image localization for property with id: '%s'", Arrays.copyOf(..));
      L_2c:
        message = String.format(..);
        return;
    }

    public PaywallValidationError$MissingImageLocalization(String p0, String p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        new PaywallValidationError$MissingImageLocalization(p0, 0, 0);
        return;
    }

    public PaywallValidationError$MissingImageLocalization(String p0, String p1, DefaultConstructorMarker p2) {
        new PaywallValidationError$MissingImageLocalization(p0, p1);
        return;
    }

    public static PaywallValidationError$MissingImageLocalization copy-bzYoJhk$default(PaywallValidationError$MissingImageLocalization p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy-bzYoJhk(key, locale);
        return PaywallValidationError$MissingImageLocalization.copy-bzYoJhk(..);
    }

    public final String component1-z7Tp-4o() {
        return key;
    }

    public final String component2-DxqohGs() {
        return locale;
    }

    public final PaywallValidationError$MissingImageLocalization copy-bzYoJhk(String p0, String p1) {
        p0.getClass();
        new PaywallValidationError$MissingImageLocalization(p0, p1, 0);
        return new PaywallValidationError$MissingImageLocalization(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        LocalizationKey.equals-impl0(key, key);
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        if (if-nez(locale)) goto L_23;
        if (if-nez(locale)) goto L_21;
      L_21:
      L_23:
        if (if-nez(locale)) goto L_26;
      L_26:
        LocaleId.equals-impl0(0, locale);
      L_2a:
        if (if-nez(LocaleId.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getKey-z7Tp-4o() {
        return key;
    }

    public final String getLocale-DxqohGs() {
        return locale;
    }

    public String getMessage() {
        return message;
    }

    public int hashCode() {
        LocalizationKey.hashCode-impl(key);
        if (if-nez(locale)) goto L_e;
      L_e:
        LocaleId.hashCode-impl(0);
      L_12:
        return LocalizationKey.hashCode-impl(..);
    }

    public String toString() {
        new StringBuilder("MissingImageLocalization(key=");
        LocalizationKey.toString-impl(key);
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(", locale=");
        if (if-nez(locale)) goto L_1c;
      L_1c:
        LocaleId.toString-impl("null");
      L_20:
        new StringBuilder(..).append(LocaleId.toString-impl(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$MissingPackage
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$MissingPackage extends PaywallValidationError {
    public static final int $stable = 8;
    private final Collection allPackageIds;
    private final String message;
    private final String missingPackageId;
    private final String offeringId;

    public PaywallValidationError$MissingPackage(String p0, String p1, Collection p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new PaywallValidationError(0);
        offeringId = p0;
        missingPackageId = p1;
        allPackageIds = p2;
        CollectionsKt.S(p2, 0, 0, 0, 0, 63);
        Arrays.copyOf(v8, 3);
        String.format("The Paywall references a package with id '%s', but Offering '%s' does not contain such a package. It has these packages instead: [%s]. Either add the missing package to the Offering or remove it from the Paywall.", Arrays.copyOf(..));
        message = String.format(..);
        return;
    }

    public static PaywallValidationError$MissingPackage copy$default(PaywallValidationError$MissingPackage p0, String p1, String p2, Collection p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(offeringId, missingPackageId, allPackageIds);
        return PaywallValidationError$MissingPackage.copy(..);
    }

    public final String component1() {
        return offeringId;
    }

    public final String component2() {
        return missingPackageId;
    }

    public final Collection component3() {
        return allPackageIds;
    }

    public final PaywallValidationError$MissingPackage copy(String p0, String p1, Collection p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new PaywallValidationError$MissingPackage(p0, p1, p2);
        return new PaywallValidationError$MissingPackage(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(offeringId, offeringId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(missingPackageId, missingPackageId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(allPackageIds, allPackageIds);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final Collection getAllPackageIds() {
        return allPackageIds;
    }

    public String getMessage() {
        return message;
    }

    public final String getMissingPackageId() {
        return missingPackageId;
    }

    public final String getOfferingId() {
        return offeringId;
    }

    public int hashCode() {
        offeringId.hashCode();
        xp5.f(String.hashCode(..), missingPackageId, 31);
        allPackageIds.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("MissingPackage(offeringId=");
        new StringBuilder(..).append(offeringId);
        new StringBuilder(..).append(", missingPackageId=");
        new StringBuilder(..).append(missingPackageId);
        new StringBuilder(..).append(", allPackageIds=");
        new StringBuilder(..).append(allPackageIds);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$MissingPaywall
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$MissingPaywall extends PaywallValidationError {
    public static final int $stable;
    public static final PaywallValidationError$MissingPaywall INSTANCE;

    static <clinit>() {
        new PaywallValidationError$MissingPaywall();
        INSTANCE = new PaywallValidationError$MissingPaywall(..);
        return;
    }

    private PaywallValidationError$MissingPaywall() {
        new PaywallValidationError(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$MissingStringLocalization
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$MissingStringLocalization extends PaywallValidationError {
    public static final int $stable;
    private final String key;
    private final String locale;
    private final String message;

    private PaywallValidationError$MissingStringLocalization(String p0, String p1) {
        p0.getClass();
        new PaywallValidationError(0);
        key = p0;
        locale = p1;
        if (if-eqz(p1)) goto L_1d;
        Arrays.copyOf(PaywallValidationError.<init>(..), 2);
        String.format("Missing string localization for property with id: '%s', for locale: '%s'.", Arrays.copyOf(..));
      L_1d:
        Arrays.copyOf(v2, 1);
        String.format("Missing string localization for property with id: '%s'", Arrays.copyOf(..));
      L_2c:
        message = String.format(..);
        return;
    }

    public PaywallValidationError$MissingStringLocalization(String p0, String p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        new PaywallValidationError$MissingStringLocalization(p0, 0, 0);
        return;
    }

    public PaywallValidationError$MissingStringLocalization(String p0, String p1, DefaultConstructorMarker p2) {
        new PaywallValidationError$MissingStringLocalization(p0, p1);
        return;
    }

    public static PaywallValidationError$MissingStringLocalization copy-bzYoJhk$default(PaywallValidationError$MissingStringLocalization p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy-bzYoJhk(key, locale);
        return PaywallValidationError$MissingStringLocalization.copy-bzYoJhk(..);
    }

    public final String component1-z7Tp-4o() {
        return key;
    }

    public final String component2-DxqohGs() {
        return locale;
    }

    public final PaywallValidationError$MissingStringLocalization copy-bzYoJhk(String p0, String p1) {
        p0.getClass();
        new PaywallValidationError$MissingStringLocalization(p0, p1, 0);
        return new PaywallValidationError$MissingStringLocalization(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        LocalizationKey.equals-impl0(key, key);
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        if (if-nez(locale)) goto L_23;
        if (if-nez(locale)) goto L_21;
      L_21:
      L_23:
        if (if-nez(locale)) goto L_26;
      L_26:
        LocaleId.equals-impl0(0, locale);
      L_2a:
        if (if-nez(LocaleId.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getKey-z7Tp-4o() {
        return key;
    }

    public final String getLocale-DxqohGs() {
        return locale;
    }

    public String getMessage() {
        return message;
    }

    public int hashCode() {
        LocalizationKey.hashCode-impl(key);
        if (if-nez(locale)) goto L_e;
      L_e:
        LocaleId.hashCode-impl(0);
      L_12:
        return LocalizationKey.hashCode-impl(..);
    }

    public String toString() {
        new StringBuilder("MissingStringLocalization(key=");
        LocalizationKey.toString-impl(key);
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(", locale=");
        if (if-nez(locale)) goto L_1c;
      L_1c:
        LocaleId.toString-impl("null");
      L_20:
        new StringBuilder(..).append(LocaleId.toString-impl(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$MissingTierConfigurations
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$MissingTierConfigurations extends PaywallValidationError {
    public static final int $stable = 8;
    private final Set tierIds;

    public PaywallValidationError$MissingTierConfigurations(Set p0) {
        p0.getClass();
        new PaywallValidationError(0);
        tierIds = p0;
        return;
    }

    public static PaywallValidationError$MissingTierConfigurations copy$default(PaywallValidationError$MissingTierConfigurations p0, Set p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(tierIds);
        return PaywallValidationError$MissingTierConfigurations.copy(..);
    }

    public final Set component1() {
        return tierIds;
    }

    public final PaywallValidationError$MissingTierConfigurations copy(Set p0) {
        p0.getClass();
        new PaywallValidationError$MissingTierConfigurations(p0);
        return new PaywallValidationError$MissingTierConfigurations(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(tierIds, tierIds);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Set getTierIds() {
        return tierIds;
    }

    public int hashCode() {
        tierIds.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("MissingTierConfigurations(tierIds=");
        new StringBuilder(..).append(tierIds);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$MissingTiers
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$MissingTiers extends PaywallValidationError {
    public static final int $stable;
    public static final PaywallValidationError$MissingTiers INSTANCE;

    static <clinit>() {
        new PaywallValidationError$MissingTiers();
        INSTANCE = new PaywallValidationError$MissingTiers(..);
        return;
    }

    private PaywallValidationError$MissingTiers() {
        new PaywallValidationError(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$MissingVideoLocalization
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$MissingVideoLocalization extends PaywallValidationError {
    public static final int $stable;
    private final String key;
    private final String locale;
    private final String message;

    private PaywallValidationError$MissingVideoLocalization(String p0, String p1) {
        p0.getClass();
        new PaywallValidationError(0);
        key = p0;
        locale = p1;
        if (if-eqz(p1)) goto L_1d;
        Arrays.copyOf(PaywallValidationError.<init>(..), 2);
        String.format("Missing video localization for property with id: '%s', for locale: '%s'.", Arrays.copyOf(..));
      L_1d:
        Arrays.copyOf(v2, 1);
        String.format("Missing video localization for property with id: '%s'", Arrays.copyOf(..));
      L_2c:
        message = String.format(..);
        return;
    }

    public PaywallValidationError$MissingVideoLocalization(String p0, String p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        new PaywallValidationError$MissingVideoLocalization(p0, 0, 0);
        return;
    }

    public PaywallValidationError$MissingVideoLocalization(String p0, String p1, DefaultConstructorMarker p2) {
        new PaywallValidationError$MissingVideoLocalization(p0, p1);
        return;
    }

    public static PaywallValidationError$MissingVideoLocalization copy-bzYoJhk$default(PaywallValidationError$MissingVideoLocalization p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy-bzYoJhk(key, locale);
        return PaywallValidationError$MissingVideoLocalization.copy-bzYoJhk(..);
    }

    public final String component1-z7Tp-4o() {
        return key;
    }

    public final String component2-DxqohGs() {
        return locale;
    }

    public final PaywallValidationError$MissingVideoLocalization copy-bzYoJhk(String p0, String p1) {
        p0.getClass();
        new PaywallValidationError$MissingVideoLocalization(p0, p1, 0);
        return new PaywallValidationError$MissingVideoLocalization(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        LocalizationKey.equals-impl0(key, key);
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        if (if-nez(locale)) goto L_23;
        if (if-nez(locale)) goto L_21;
      L_21:
      L_23:
        if (if-nez(locale)) goto L_26;
      L_26:
        LocaleId.equals-impl0(0, locale);
      L_2a:
        if (if-nez(LocaleId.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getKey-z7Tp-4o() {
        return key;
    }

    public final String getLocale-DxqohGs() {
        return locale;
    }

    public String getMessage() {
        return message;
    }

    public int hashCode() {
        LocalizationKey.hashCode-impl(key);
        if (if-nez(locale)) goto L_e;
      L_e:
        LocaleId.hashCode-impl(0);
      L_12:
        return LocalizationKey.hashCode-impl(..);
    }

    public String toString() {
        new StringBuilder("MissingVideoLocalization(key=");
        LocalizationKey.toString-impl(key);
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(", locale=");
        if (if-nez(locale)) goto L_1c;
      L_1c:
        LocaleId.toString-impl("null");
      L_20:
        new StringBuilder(..).append(LocaleId.toString-impl(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$RootComponentUnsupportedProperties
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$RootComponentUnsupportedProperties extends PaywallValidationError {
    public static final int $stable = 8;
    private final PaywallComponent component;
    private final String message;

    public PaywallValidationError$RootComponentUnsupportedProperties(PaywallComponent p0) {
        p0.getClass();
        new PaywallValidationError(0);
        component = p0;
        p0.getClass();
        Object.getClass(..).getSimpleName();
        Arrays.copyOf(v2, 1);
        String.format("This paywall's root component is hidden because it contains unsupported properties: %s", Arrays.copyOf(..));
        message = String.format(..);
        return;
    }

    public static PaywallValidationError$RootComponentUnsupportedProperties copy$default(PaywallValidationError$RootComponentUnsupportedProperties p0, PaywallComponent p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(component);
        return PaywallValidationError$RootComponentUnsupportedProperties.copy(..);
    }

    public final PaywallComponent component1() {
        return component;
    }

    public final PaywallValidationError$RootComponentUnsupportedProperties copy(PaywallComponent p0) {
        p0.getClass();
        new PaywallValidationError$RootComponentUnsupportedProperties(p0);
        return new PaywallValidationError$RootComponentUnsupportedProperties(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(component, component);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final PaywallComponent getComponent() {
        return component;
    }

    public String getMessage() {
        return message;
    }

    public int hashCode() {
        component.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("RootComponentUnsupportedProperties(component=");
        new StringBuilder(..).append(component);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$TabControlNotInTab
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$TabControlNotInTab extends PaywallValidationError {
    public static final int $stable;
    public static final PaywallValidationError$TabControlNotInTab INSTANCE;
    private static final String message;

    static <clinit>() {
        new PaywallValidationError$TabControlNotInTab();
        INSTANCE = new PaywallValidationError$TabControlNotInTab(..);
        message = "Encountered a Tab Control component that is not in any tab.";
        return;
    }

    private PaywallValidationError$TabControlNotInTab() {
        new PaywallValidationError(0);
        return;
    }

    public String getMessage() {
        return PaywallValidationError$TabControlNotInTab.message;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$TabsComponentWithoutTabs
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$TabsComponentWithoutTabs extends PaywallValidationError {
    public static final int $stable;
    public static final PaywallValidationError$TabsComponentWithoutTabs INSTANCE;
    private static final String message;

    static <clinit>() {
        new PaywallValidationError$TabsComponentWithoutTabs();
        INSTANCE = new PaywallValidationError$TabsComponentWithoutTabs(..);
        message = "Tabs component has no tabs configured.";
        return;
    }

    private PaywallValidationError$TabsComponentWithoutTabs() {
        new PaywallValidationError(0);
        return;
    }

    public String getMessage() {
        return PaywallValidationError$TabsComponentWithoutTabs.message;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$UnsupportedBackgroundType
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$UnsupportedBackgroundType extends PaywallValidationError {
    public static final int $stable = 8;
    private final Background$Unknown background;
    private final String message;

    public PaywallValidationError$UnsupportedBackgroundType(Background$Unknown p0) {
        p0.getClass();
        new PaywallValidationError(0);
        background = p0;
        p0.getType();
        Arrays.copyOf(v2, 1);
        String.format("This SDK version does not support this background type: %s", Arrays.copyOf(..));
        message = String.format(..);
        return;
    }

    public static PaywallValidationError$UnsupportedBackgroundType copy$default(PaywallValidationError$UnsupportedBackgroundType p0, Background$Unknown p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(background);
        return PaywallValidationError$UnsupportedBackgroundType.copy(..);
    }

    public final Background$Unknown component1() {
        return background;
    }

    public final PaywallValidationError$UnsupportedBackgroundType copy(Background$Unknown p0) {
        p0.getClass();
        new PaywallValidationError$UnsupportedBackgroundType(p0);
        return new PaywallValidationError$UnsupportedBackgroundType(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Background$Unknown getBackground() {
        return background;
    }

    public String getMessage() {
        return message;
    }

    public int hashCode() {
        background.hashCode();
        return Background$Unknown.hashCode(..);
    }

    public String toString() {
        new StringBuilder("UnsupportedBackgroundType(background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError$WorkflowButtonMissingComponentId
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.errors;

public final class PaywallValidationError$WorkflowButtonMissingComponentId extends PaywallValidationError {
    public static final int $stable;
    private final String componentName;
    private final String message;

    public PaywallValidationError$WorkflowButtonMissingComponentId(String p0) {
        new PaywallValidationError(0);
        componentName = p0;
        if (if-nez(p0)) goto L_a;
      L_a:
        Arrays.copyOf(PaywallValidationError.<init>(..), 1);
        String.format("Workflow button '%s' has no component id and will not respond to taps.", Arrays.copyOf(..));
        message = String.format(..);
        return;
    }

    public static PaywallValidationError$WorkflowButtonMissingComponentId copy$default(PaywallValidationError$WorkflowButtonMissingComponentId p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(componentName);
        return PaywallValidationError$WorkflowButtonMissingComponentId.copy(..);
    }

    public final String component1() {
        return componentName;
    }

    public final PaywallValidationError$WorkflowButtonMissingComponentId copy(String p0) {
        new PaywallValidationError$WorkflowButtonMissingComponentId(p0);
        return new PaywallValidationError$WorkflowButtonMissingComponentId(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(componentName, componentName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getComponentName() {
        return componentName;
    }

    public String getMessage() {
        return message;
    }

    public int hashCode() {
        if (if-nez(componentName)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WorkflowButtonMissingComponentId(componentName=");
        sx2.r(new StringBuilder(..), componentName, 41);
        return sx2.r(..);
    }

}

