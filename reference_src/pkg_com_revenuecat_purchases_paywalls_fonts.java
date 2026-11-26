// Package bundle: com.revenuecat.purchases.paywalls.fonts (2 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.fonts.DownloadableFontInfo
// ============================================================
package com.revenuecat.purchases.paywalls.fonts;

public final class DownloadableFontInfo {
    private final String expectedMd5;
    private final String family;
    private final FontStyle style;
    private final String url;
    private final int weight;

    public DownloadableFontInfo(String p0, String p1, String p2, int p3, FontStyle p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p4.getClass();
        new Object();
        url = p0;
        expectedMd5 = p1;
        family = p2;
        weight = p3;
        style = p4;
        return;
    }

    public static DownloadableFontInfo copy$default(DownloadableFontInfo p0, String p1, String p2, String p3, int p4, FontStyle p5, int p6, Object p7) {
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
        p0.copy(url, expectedMd5, family, weight, style);
        return DownloadableFontInfo.copy(..);
    }

    public final String component1() {
        return url;
    }

    public final String component2() {
        return expectedMd5;
    }

    public final String component3() {
        return family;
    }

    public final int component4() {
        return weight;
    }

    public final FontStyle component5() {
        return style;
    }

    public final DownloadableFontInfo copy(String p0, String p1, String p2, int p3, FontStyle p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p4.getClass();
        new DownloadableFontInfo(p0, p1, p2, p3, p4);
        return new DownloadableFontInfo(..);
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
        Intrinsics.c(expectedMd5, expectedMd5);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(family, family);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(weight, weight)) goto L_34;
        return 0;
      L_34:
        if (if-eq(style, style)) goto L_3b;
        return 0;
      L_3b:
        return 1;
    }

    public final String getExpectedMd5() {
        return expectedMd5;
    }

    public final String getFamily() {
        return family;
    }

    public final FontStyle getStyle() {
        return style;
    }

    public final String getUrl() {
        return url;
    }

    public final int getWeight() {
        return weight;
    }

    public int hashCode() {
        url.hashCode();
        xp5.f(String.hashCode(..), expectedMd5, 31);
        xp5.f(xp5.f(..), family, 31);
        sx2.a(weight, xp5.f(..), 31);
        style.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("DownloadableFontInfo(url=");
        new StringBuilder(..).append(url);
        new StringBuilder(..).append(", expectedMd5=");
        new StringBuilder(..).append(expectedMd5);
        new StringBuilder(..).append(", family=");
        new StringBuilder(..).append(family);
        new StringBuilder(..).append(", weight=");
        new StringBuilder(..).append(weight);
        new StringBuilder(..).append(", style=");
        new StringBuilder(..).append(style);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.fonts.DownloadableFontInfoKt
// ============================================================
package com.revenuecat.purchases.paywalls.fonts;

public final class DownloadableFontInfoKt {
    public static final Result toDownloadableFontInfo(UiConfig$AppConfig$FontsConfig$FontInfo$Name p0) {
        p0.getClass();
        p0.getUrl();
        if (if-eqz(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getUrl(..))) goto L_95;
        StringsKt.N(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getUrl(..));
        if (if-eqz(StringsKt.N(..))) goto L_13;
      L_13:
        p0.getHash();
        if (if-eqz(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getHash(..))) goto L_7d;
        StringsKt.N(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getHash(..));
        if (if-eqz(StringsKt.N(..))) goto L_20;
      L_20:
        p0.getFamily();
        if (if-eqz(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getFamily(..))) goto L_67;
        StringsKt.N(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getFamily(..));
        if (if-eqz(StringsKt.N(..))) goto L_2d;
      L_2d:
        p0.getWeight();
        if (if-nez(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getWeight(..))) goto L_49;
        new StringBuilder("Font weight is null for ");
        p0.getValue();
        new StringBuilder(..).append(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        new StringBuilder(..).append(". Cannot download font. Please try to re-upload your font in the RevenueCat dashboard.");
        new StringBuilder(..).toString();
      L_49:
        p0.getStyle();
        if (if-nez(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getStyle(..))) goto L_65;
        new StringBuilder("Font style is null for ");
        p0.getValue();
        new StringBuilder(..).append(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        new StringBuilder(..).append(". Cannot download font. Please try to re-upload your font in the RevenueCat dashboard.");
        new StringBuilder(..).toString();
      L_65:
      L_67:
        new StringBuilder("Font family is empty for ");
        p0.getValue();
        new StringBuilder(..).append(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        new StringBuilder(..).append(". Cannot download font. Please try to re-upload your font in the RevenueCat dashboard.");
        new StringBuilder(..).toString();
      L_7d:
        new StringBuilder("Font hash is empty for ");
        p0.getValue();
        new StringBuilder(..).append(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        new StringBuilder(..).append(". Cannot validate downloaded font. Please try to re-upload your font in the RevenueCat dashboard.");
        new StringBuilder(..).toString();
      L_95:
        new StringBuilder("Font URL is empty for ");
        p0.getValue();
        new StringBuilder(..).append(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        new StringBuilder(..).append(". Cannot validate downloaded font. Please try to re-upload your font in the RevenueCat dashboard.");
        new StringBuilder(..).toString();
      L_aa:
        if (if-eqz(StringBuilder.toString(..))) goto L_b2;
        new Result$Error(StringBuilder.toString(..));
        return new Result$Error(..);
      L_b2:
        new Result$Error(..).getUrl();
        Object.getClass();
        new Result$Error(..).getHash();
        Object.getClass();
        new Result$Error(..).getFamily();
        Object.getClass();
        new Result$Error(..).getWeight();
        Object.getClass();
        Integer.intValue();
        new Result$Error(..).getStyle();
        Object.getClass();
        new DownloadableFontInfo(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getUrl(..), UiConfig$AppConfig$FontsConfig$FontInfo$Name.getHash(..), UiConfig$AppConfig$FontsConfig$FontInfo$Name.getFamily(..), Integer.intValue(..), UiConfig$AppConfig$FontsConfig$FontInfo$Name.getStyle(..));
        new Result$Success(new DownloadableFontInfo(..));
        return new Result$Success(..);
    }

}

