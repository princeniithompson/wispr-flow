// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.ktx (12 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.ktx.AlignmentKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.ktx;

public final class AlignmentKt {
    public static final xa toAlignment(HorizontalAlignment p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1f;
        if (if-eq(Enum.ordinal(..), 2)) goto L_1c;
        if (if-ne(Enum.ordinal(..), 3)) goto L_17;
        return g26.V;
      L_17:
        ra0.d();
        return 0;
      L_1c:
        return g26.U;
      L_1f:
        return g26.T;
    }

    public static final ya toAlignment(VerticalAlignment p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1f;
        if (if-eq(Enum.ordinal(..), 2)) goto L_1c;
        if (if-ne(Enum.ordinal(..), 3)) goto L_17;
        return g26.S;
      L_17:
        ra0.d();
        return 0;
      L_1c:
        return g26.R;
      L_1f:
        return g26.Q;
    }

    public static final za toAlignment(TwoDimensionalAlignment p0) {
        p0.getClass();
        p0.ordinal();
        ra0.d();
        return 0;
        return g26.P;
        return g26.N;
        return g26.A;
        return g26.v;
        return g26.O;
        return g26.w;
        return g26.M;
        return g26.B;
        return g26.L;
    }

    public static final xa toHorizontalAlignmentOrNull(TwoDimensionalAlignment p0) {
        p0.getClass();
        p0.ordinal();
        ra0.d();
        return 0;
        return g26.V;
        return g26.T;
        return g26.V;
        return g26.T;
        return 0;
        return g26.V;
        return g26.T;
        return g26.U;
    }

    public static final int toTextAlign(HorizontalAlignment p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1c;
        if (if-eq(Enum.ordinal(..), 2)) goto L_1b;
        if (if-ne(Enum.ordinal(..), 3)) goto L_16;
        return 6;
      L_16:
        ra0.d();
        return 0;
      L_1b:
        return 3;
      L_1c:
        return 5;
    }

    public static final ya toVerticalAlignmentOrNull(TwoDimensionalAlignment p0) {
        p0.getClass();
        p0.ordinal();
        ra0.d();
        return 0;
        return g26.S;
        return g26.Q;
        return g26.S;
        return g26.Q;
        return 0;
        return g26.R;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.ktx.ColorSchemeKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.ktx;

public final class ColorSchemeKt {
    public static final ColorInfo getColorsForCurrentTheme(ColorScheme p0, yo0 p1, int p2) {
        p0.getClass();
        p1.e0(1507855460);
        ls2.z(p1);
        if (if-eqz(ls2.z(..))) goto L_17;
        p0.getDark();
        if (if-nez(ColorScheme.getDark(..))) goto L_1b;
      L_17:
        p0.getLight();
      L_1b:
        p1.q(0);
        return ColorScheme.getLight(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.ktx.DistributionKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.ktx;

public final class DistributionKt {
    public static final to toHorizontalArrangement-3ABfNKs(FlexDistribution p0, float p1) {
        p0.getClass();
        p0.ordinal();
        ra0.d();
        return 0;
        return wo.a;
        wo.h(p1, g26.U);
        return wo.h(..);
        wo.h(p1, g26.V);
        return wo.h(..);
        wo.h(p1, g26.T);
        return wo.h(..);
    }

    public static final vo toVerticalArrangement-3ABfNKs(FlexDistribution p0, float p1) {
        p0.getClass();
        p0.ordinal();
        ra0.d();
        return 0;
        return wo.c;
        wo.i(p1, g26.R);
        return wo.i(..);
        wo.i(p1, g26.S);
        return wo.i(..);
        wo.i(p1, g26.Q);
        return wo.i(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.ktx.FitModeKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.ktx;

public final class FitModeKt {
    public static final ku0 toContentScale(FitMode p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1e;
        if (if-ne(Enum.ordinal(..), 2)) goto L_19;
        ku0.a.getClass();
        return g26.e0;
      L_19:
        ra0.d();
        return 0;
      L_1e:
        ku0.a.getClass();
        return g26.f0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.ktx.FontKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.ktx;

public final class FontKt {
    public static final b22 toFontWeight(FontWeight p0) {
        p0.getClass();
        p0.ordinal();
        ra0.d();
        return 0;
        return b22.Q;
        return b22.P;
        return b22.O;
        return b22.N;
        return b22.M;
        return b22.L;
        return b22.B;
        return b22.w;
        return b22.A;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.ktx.LocalizationKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.ktx;

public final class LocalizationKt {
    private static final Map scriptByRegion;

    static <clinit>() {
        new Pair("CN", "Hans");
        new Pair("SG", "Hans");
        new Pair("MY", "Hans");
        new Pair("TW", "Hant");
        new Pair("HK", "Hant");
        new Pair("MO", "Hant");
        c.f(Pair.<init>(..));
        scriptByRegion = c.f(..);
        return;
    }

    public static final Object getBestMatch-64pKzr8(Map p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.keySet();
        LocalizationKt.getBestMatch-64pKzr8(Map.keySet(..), p1);
        if (if-eqz(LocalizationKt.getBestMatch-64pKzr8(..))) goto L_19;
        LocaleId.box-impl(LocalizationKt.getBestMatch-64pKzr8(..));
        p0.get(LocaleId.box-impl(..));
        return Map.get(..);
      L_19:
        return 0;
    }

    public static final String getBestMatch-64pKzr8(Set p0, String p1) {
        p0.getClass();
        p1.getClass();
        LocaleId.box-impl(p1);
        p0.contains(LocaleId.box-impl(..));
        if (if-eqz(Set.contains(..))) goto L_11;
        return p1;
      L_11:
        LocalizationKt.withFallbackLanguages-_KYeFs0(p1);
        Iterable.iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_175;
        Iterable.iterator(..).next();
        Iterator.next(..).getLanguage();
        Iterator.next(..).getCountry();
        Iterator.next(..).getScript();
        Locale.getScript(..).getClass();
        StringsKt.N(Locale.getScript(..));
        if (if-nez(StringsKt.N(..))) goto L_3c;
      L_3c:
      L_3d:
        if (if-nez(0)) goto L_47;
        LocalizationKt.scriptByRegion.get(Locale.getCountry(..));
      L_47:
        Locale.getLanguage(..).getClass();
        LocaleId.constructor-impl(Locale.getLanguage(..));
        if (if-eqz(Map.get(..))) goto L_69;
        new StringBuilder();
        new StringBuilder(..).append(Locale.getLanguage(..));
        new StringBuilder(..).append(95);
        new StringBuilder(..).append(Map.get(..));
        new StringBuilder(..).toString();
        LocaleId.constructor-impl(StringBuilder.toString(..));
      L_69:
      L_6a:
        if (if-eqz(Map.get(..))) goto L_89;
        new StringBuilder();
        new StringBuilder(..).append(Locale.getLanguage(..));
        new StringBuilder(..).append(95);
        new StringBuilder(..).append(Map.get(..));
        new StringBuilder(..).append(95);
        new StringBuilder(..).append(Locale.getCountry(..));
        new StringBuilder(..).toString();
        LocaleId.constructor-impl(StringBuilder.toString(..));
      L_89:
      L_8a:
        LocalizationKt.toLocaleId(Iterator.next(..));
        a.b();
        LocaleId.box-impl(LocalizationKt.toLocaleId(..));
        a.b(..).add(LocaleId.box-impl(..));
        if (if-eqz(0)) goto L_a2;
        LocaleId.box-impl(0);
        a.b(..).add(LocaleId.box-impl(..));
      L_a2:
        if (if-eqz(0)) goto L_ab;
        LocaleId.box-impl(0);
        a.b(..).add(LocaleId.box-impl(..));
      L_ab:
        LocaleId.box-impl(LocaleId.constructor-impl(..));
        a.b(..).add(LocaleId.box-impl(..));
        a.a(a.b(..));
        a.a(..).listIterator(0);
      L_bb:
        ListBuilder.listIterator(..).hasNext();
        if (if-eqz(ed2.hasNext(..))) goto L_da;
        ListBuilder.listIterator(..).next();
        ed2.next(..).unbox-impl();
        LocaleId.box-impl(LocaleId.unbox-impl(..));
        p0.contains(LocaleId.box-impl(..));
        if (if-eqz(Set.contains(..))) goto L_bb;
      L_da:
      L_db:
        if (if-eqz(0)) goto L_e4;
        0.unbox-impl();
      L_e4:
      L_e5:
        if (if-eqz(0)) goto L_e9;
      L_e9:
        ok0.p(p0, 10);
        new ArrayList(ok0.p(..));
        p0.iterator();
      L_fb:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_113;
        Iterable.iterator(..).next();
        Iterator.next(..).unbox-impl();
        LocalizationKt.toJavaLocale-_KYeFs0(LocaleId.unbox-impl(..));
        new ArrayList(..).add(LocalizationKt.toJavaLocale-_KYeFs0(..));
      L_113:
        new ArrayList(..).iterator();
      L_117:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_139;
        ArrayList.iterator(..).next();
        Iterator.next(..).getLanguage();
        Intrinsics.c(Locale.getLanguage(..), Locale.getLanguage(..));
        if (if-eqz(Intrinsics.c(..))) goto L_117;
        Iterator.next(..).getScript();
        Intrinsics.c(Locale.getScript(..), Map.get(..));
        if (if-eqz(Intrinsics.c(..))) goto L_117;
      L_139:
      L_13a:
        if (if-eqz(0)) goto L_143;
        LocalizationKt.toLocaleId(0);
      L_143:
        new ArrayList(..).iterator();
      L_147:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_15f;
        ArrayList.iterator(..).next();
        Iterator.next(..).getLanguage();
        Intrinsics.c(Locale.getLanguage(..), Locale.getLanguage(..));
        if (if-eqz(Intrinsics.c(..))) goto L_147;
      L_15f:
      L_160:
        if (if-eqz(0)) goto L_169;
        LocalizationKt.toLocaleId(0);
      L_169:
      L_16a:
        if (if-eqz(0)) goto L_171;
        LocaleId.box-impl(0);
      L_171:
      L_172:
        if (if-eqz(0)) goto L_19;
      L_175:
      L_176:
        if (if-eqz(0)) goto L_17d;
        0.unbox-impl();
        return LocaleId.unbox-impl(..);
      L_17d:
        return 0;
    }

    private static final List getFallbackLanguages(Locale p0) {
        p0.getLanguage();
        Intrinsics.c(Locale.getLanguage(..), "nb");
        if (if-eqz(Intrinsics.c(..))) goto L_20;
        p0.getCountry();
        p0.getVariant();
        new Locale("no", Locale.getCountry(..), Locale.getVariant(..));
        a.c(new Locale(..));
        return a.c(..);
      L_20:
        Intrinsics.c(new Locale(..), "nn");
        if (if-eqz(Intrinsics.c(..))) goto L_3a;
        a.c(..).getCountry();
        a.c(..).getVariant();
        new Locale("no", Locale.getCountry(..), Locale.getVariant(..));
        a.c(new Locale(..));
        return a.c(..);
      L_3a:
        return EmptyList.d;
    }

    public static final Result image-7v81vok(NonEmptyMap p0, String p1) {
        p0.getClass();
        p1.getClass();
        LocalizationKey.box-impl(p1);
        p0.get(LocalizationKey.box-impl(..));
        if (if-eqz(LocalizationKey.box-impl(..))) goto L_1a;
        NonEmptyMap.get(..).unbox-impl();
      L_1a:
      L_1b:
        if (if-eqz(0)) goto L_23;
        new Result$Success(0);
        return new Result$Success(..);
      L_23:
        new PaywallValidationError$MissingImageLocalization(new Result$Success(..), 0, 2, 0);
        new Result$Error(new PaywallValidationError$MissingImageLocalization(..));
        return new Result$Error(..);
    }

    public static final Result imageForAllLocales-7v81vok(NonEmptyMap p0, String p1) {
        p0.getClass();
        p1.getClass();
        NonEmptyMap.access$getAll$p(p0);
        NonEmptyMap.access$getAll$p(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        NonEmptyMap.access$getAll$p(..).entrySet();
        Map.entrySet(..).iterator();
      L_21:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_71;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).unbox-impl();
        Iterator.next(..).getValue();
        LocalizationKt.image-7v81vok(Map$Entry.getValue(..), p1);
        if (if-eqz(v6)) goto L_4b;
      L_4b:
        if (if-eqz(v6)) goto L_6d;
        LocalizationKt.image-7v81vok(..).getValue();
        new PaywallValidationError$MissingImageLocalization(p1, LocaleId.unbox-impl(..), 0);
        NonEmptyListKt.nonEmptyListOf(new PaywallValidationError$MissingImageLocalization(..), 0);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_69:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), new Result$Error(..));
      L_6d:
        ra0.d();
        return new Result$Error(..);
      L_71:
        p0.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        p0.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        c.d(new LinkedHashMap(..), Map$Entry.getKey(..));
        new Pair(Map$Entry.getKey(..), c.d(..));
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), new LinkedHashMap(..));
        new LinkedHashMap();
        new ArrayList();
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getValue();
        if (if-eqz(new Result$Error(..))) goto L_b5;
        Map$Entry.getValue(..).getValue();
        new Result$Success(Result$Success.getValue(..));
      L_b5:
        if (if-eqz(new Result$Success(..))) goto L_160;
      L_b9:
        if (if-eqz(new Result$Success(..))) goto L_d6;
        new Result$Success(..).getValue();
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        new Pair(Map$Entry.getKey(..), Result$Success.getValue(..));
        new Result$Success(new Pair(..));
      L_d6:
        if (if-eqz(Map$Entry.getKey(..))) goto L_15c;
      L_da:
        if (if-nez(Map$Entry.getKey(..))) goto L_ee;
        if (if-eqz(Map$Entry.getKey(..))) goto L_ee;
        new Result$Success(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_ee:
        NonEmptyMapKt.nonEmptyMapOf(..).entrySet();
        Map.entrySet(..).iterator();
      L_f6:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_140;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        if (if-eqz(LocaleId.unbox-impl(..))) goto L_130;
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_f6;
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        Intrinsics.c(Map$Entry.getKey(..), Map$Entry.getKey(..));
        if (if-nez(Intrinsics.c(..))) goto L_f6;
        Map$Entry.getValue(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Result$Success.getValue(..));
      L_130:
        if (if-eqz(Map$Entry.getKey(..))) goto L_f6;
        Result$Success.getValue(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_140:
        NonEmptyListKt.toNonEmptyListOrNull(new ArrayList(..));
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_14c;
        new Result$Error(NonEmptyListKt.toNonEmptyListOrNull(..));
        return new Result$Error(..);
      L_14c:
        ResultKt.getOrThrow(new Result$Success(..));
        NonEmptyMapKt.nonEmptyMapOf(ResultKt.getOrThrow(..), new Result$Error(..));
        new Result$Success(NonEmptyMapKt.nonEmptyMapOf(..));
        return new Result$Success(..);
      L_15c:
        ra0.d();
        return Result$Error.getValue(..);
      L_160:
        ra0.d();
        return Result$Error.getValue(..);
    }

    public static final Result string-7v81vok(NonEmptyMap p0, String p1) {
        p0.getClass();
        p1.getClass();
        LocalizationKey.box-impl(p1);
        p0.get(LocalizationKey.box-impl(..));
        if (if-eqz(LocalizationKey.box-impl(..))) goto L_1a;
        NonEmptyMap.get(..).unbox-impl();
      L_1a:
      L_1b:
        if (if-eqz(0)) goto L_23;
        new Result$Success(0);
        return new Result$Success(..);
      L_23:
        new PaywallValidationError$MissingStringLocalization(new Result$Success(..), 0, 2, 0);
        new Result$Error(new PaywallValidationError$MissingStringLocalization(..));
        return new Result$Error(..);
    }

    public static final Result stringForAllLocales-7v81vok(NonEmptyMap p0, String p1) {
        p0.getClass();
        p1.getClass();
        NonEmptyMap.access$getAll$p(p0);
        NonEmptyMap.access$getAll$p(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        NonEmptyMap.access$getAll$p(..).entrySet();
        Map.entrySet(..).iterator();
      L_21:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_71;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).unbox-impl();
        Iterator.next(..).getValue();
        LocalizationKt.string-7v81vok(Map$Entry.getValue(..), p1);
        if (if-eqz(v6)) goto L_4b;
      L_4b:
        if (if-eqz(v6)) goto L_6d;
        LocalizationKt.string-7v81vok(..).getValue();
        new PaywallValidationError$MissingStringLocalization(p1, LocaleId.unbox-impl(..), 0);
        NonEmptyListKt.nonEmptyListOf(new PaywallValidationError$MissingStringLocalization(..), 0);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_69:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), new Result$Error(..));
      L_6d:
        ra0.d();
        return new Result$Error(..);
      L_71:
        p0.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        p0.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        c.d(new LinkedHashMap(..), Map$Entry.getKey(..));
        new Pair(Map$Entry.getKey(..), c.d(..));
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), new LinkedHashMap(..));
        new LinkedHashMap();
        new ArrayList();
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getValue();
        if (if-eqz(new Result$Error(..))) goto L_b5;
        Map$Entry.getValue(..).getValue();
        new Result$Success(Result$Success.getValue(..));
      L_b5:
        if (if-eqz(new Result$Success(..))) goto L_160;
      L_b9:
        if (if-eqz(new Result$Success(..))) goto L_d6;
        new Result$Success(..).getValue();
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        new Pair(Map$Entry.getKey(..), Result$Success.getValue(..));
        new Result$Success(new Pair(..));
      L_d6:
        if (if-eqz(Map$Entry.getKey(..))) goto L_15c;
      L_da:
        if (if-nez(Map$Entry.getKey(..))) goto L_ee;
        if (if-eqz(Map$Entry.getKey(..))) goto L_ee;
        new Result$Success(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_ee:
        NonEmptyMapKt.nonEmptyMapOf(..).entrySet();
        Map.entrySet(..).iterator();
      L_f6:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_140;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        if (if-eqz(LocaleId.unbox-impl(..))) goto L_130;
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_f6;
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        Intrinsics.c(Map$Entry.getKey(..), Map$Entry.getKey(..));
        if (if-nez(Intrinsics.c(..))) goto L_f6;
        Map$Entry.getValue(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Result$Success.getValue(..));
      L_130:
        if (if-eqz(Map$Entry.getKey(..))) goto L_f6;
        Result$Success.getValue(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_140:
        NonEmptyListKt.toNonEmptyListOrNull(new ArrayList(..));
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_14c;
        new Result$Error(NonEmptyListKt.toNonEmptyListOrNull(..));
        return new Result$Error(..);
      L_14c:
        ResultKt.getOrThrow(new Result$Success(..));
        NonEmptyMapKt.nonEmptyMapOf(ResultKt.getOrThrow(..), new Result$Error(..));
        new Result$Success(NonEmptyMapKt.nonEmptyMapOf(..));
        return new Result$Success(..);
      L_15c:
        ra0.d();
        return Result$Error.getValue(..);
      L_160:
        ra0.d();
        return Result$Error.getValue(..);
    }

    public static final NonEmptyMap stringForAllLocalesOrEmpty-7v81vok(NonEmptyMap p0, String p1) {
        p0.getClass();
        p1.getClass();
        NonEmptyMap.access$getAll$p(p0);
        NonEmptyMap.access$getAll$p(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        NonEmptyMap.access$getAll$p(..).entrySet();
        Map.entrySet(..).iterator();
      L_21:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_77;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).unbox-impl();
        Iterator.next(..).getValue();
        LocalizationKt.string-7v81vok(Map$Entry.getValue(..), p1);
        if (if-eqz(v5)) goto L_50;
        LocalizationKt.string-7v81vok(..).getValue();
      L_50:
        if (if-eqz(v5)) goto L_73;
        Result$Success.getValue(..).getValue();
        new PaywallValidationError$MissingStringLocalization(p1, LocaleId.unbox-impl(..), 0);
        PaywallValidationError$MissingStringLocalization.getMessage();
        Logger.INSTANCE.w(PaywallValidationError$MissingStringLocalization.getMessage(..));
      L_6d:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), "");
      L_73:
        ra0.d();
        return 0;
      L_77:
        p0.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        p0.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        c.d(new LinkedHashMap(..), Map$Entry.getKey(..));
        new Pair(Map$Entry.getKey(..), c.d(..));
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), new LinkedHashMap(..));
        return NonEmptyMapKt.nonEmptyMapOf(..);
    }

    public static final vh3 toComposeLocale(Locale p0) {
        p0.getClass();
        p0.toLanguageTag();
        Locale.toLanguageTag(..).getClass();
        new vh3(Locale.toLanguageTag(..));
        return new vh3(..);
    }

    public static final vh3 toComposeLocale-_KYeFs0(String p0) {
        p0.getClass();
        p0.replace(95, 45);
        String.replace(..).getClass();
        new vh3(String.replace(..));
        return new vh3(..);
    }

    public static final Locale toJavaLocale(vh3 p0) {
        p0.getClass();
        a.toLanguageTag();
        Locale.forLanguageTag(Locale.toLanguageTag(..));
        Locale.forLanguageTag(..).getClass();
        return Locale.forLanguageTag(..);
    }

    public static final Locale toJavaLocale-_KYeFs0(String p0) {
        p0.getClass();
        p0.replace(95, 45);
        String.replace(..).getClass();
        Locale.forLanguageTag(String.replace(..));
        Locale.forLanguageTag(..).getClass();
        return Locale.forLanguageTag(..);
    }

    public static final String toLocaleId(Locale p0) {
        p0.getClass();
        p0.toLanguageTag();
        Locale.toLanguageTag(..).getClass();
        Locale.toLanguageTag(..).replace(45, 95);
        String.replace(..).getClass();
        LocaleId.constructor-impl(String.replace(..));
        return LocaleId.constructor-impl(..);
    }

    public static final String toLocaleId(vh3 p0) {
        p0.getClass();
        a.toLanguageTag();
        d.q(Locale.toLanguageTag(..), 45, 95);
        LocaleId.constructor-impl(d.q(..));
        return LocaleId.constructor-impl(..);
    }

    public static final Result video-7v81vok(NonEmptyMap p0, String p1) {
        p0.getClass();
        p1.getClass();
        LocalizationKey.box-impl(p1);
        p0.get(LocalizationKey.box-impl(..));
        if (if-eqz(LocalizationKey.box-impl(..))) goto L_1a;
        NonEmptyMap.get(..).unbox-impl();
      L_1a:
      L_1b:
        if (if-eqz(0)) goto L_23;
        new Result$Success(0);
        return new Result$Success(..);
      L_23:
        new PaywallValidationError$MissingVideoLocalization(new Result$Success(..), 0, 2, 0);
        new Result$Error(new PaywallValidationError$MissingVideoLocalization(..));
        return new Result$Error(..);
    }

    public static final Result videoForAllLocales-7v81vok(NonEmptyMap p0, String p1) {
        p0.getClass();
        p1.getClass();
        NonEmptyMap.access$getAll$p(p0);
        NonEmptyMap.access$getAll$p(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        NonEmptyMap.access$getAll$p(..).entrySet();
        Map.entrySet(..).iterator();
      L_21:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_71;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).unbox-impl();
        Iterator.next(..).getValue();
        LocalizationKt.video-7v81vok(Map$Entry.getValue(..), p1);
        if (if-eqz(v6)) goto L_4b;
      L_4b:
        if (if-eqz(v6)) goto L_6d;
        LocalizationKt.video-7v81vok(..).getValue();
        new PaywallValidationError$MissingVideoLocalization(p1, LocaleId.unbox-impl(..), 0);
        NonEmptyListKt.nonEmptyListOf(new PaywallValidationError$MissingVideoLocalization(..), 0);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_69:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), new Result$Error(..));
      L_6d:
        ra0.d();
        return new Result$Error(..);
      L_71:
        p0.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        p0.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        c.d(new LinkedHashMap(..), Map$Entry.getKey(..));
        new Pair(Map$Entry.getKey(..), c.d(..));
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), new LinkedHashMap(..));
        new LinkedHashMap();
        new ArrayList();
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getValue();
        if (if-eqz(new Result$Error(..))) goto L_b5;
        Map$Entry.getValue(..).getValue();
        new Result$Success(Result$Success.getValue(..));
      L_b5:
        if (if-eqz(new Result$Success(..))) goto L_160;
      L_b9:
        if (if-eqz(new Result$Success(..))) goto L_d6;
        new Result$Success(..).getValue();
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        new Pair(Map$Entry.getKey(..), Result$Success.getValue(..));
        new Result$Success(new Pair(..));
      L_d6:
        if (if-eqz(Map$Entry.getKey(..))) goto L_15c;
      L_da:
        if (if-nez(Map$Entry.getKey(..))) goto L_ee;
        if (if-eqz(Map$Entry.getKey(..))) goto L_ee;
        new Result$Success(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_ee:
        NonEmptyMapKt.nonEmptyMapOf(..).entrySet();
        Map.entrySet(..).iterator();
      L_f6:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_140;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        if (if-eqz(LocaleId.unbox-impl(..))) goto L_130;
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_f6;
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        Intrinsics.c(Map$Entry.getKey(..), Map$Entry.getKey(..));
        if (if-nez(Intrinsics.c(..))) goto L_f6;
        Map$Entry.getValue(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Result$Success.getValue(..));
      L_130:
        if (if-eqz(Map$Entry.getKey(..))) goto L_f6;
        Result$Success.getValue(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_140:
        NonEmptyListKt.toNonEmptyListOrNull(new ArrayList(..));
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_14c;
        new Result$Error(NonEmptyListKt.toNonEmptyListOrNull(..));
        return new Result$Error(..);
      L_14c:
        ResultKt.getOrThrow(new Result$Success(..));
        NonEmptyMapKt.nonEmptyMapOf(ResultKt.getOrThrow(..), new Result$Error(..));
        new Result$Success(NonEmptyMapKt.nonEmptyMapOf(..));
        return new Result$Success(..);
      L_15c:
        ra0.d();
        return Result$Error.getValue(..);
      L_160:
        ra0.d();
        return Result$Error.getValue(..);
    }

    private static final List withFallbackLanguages-_KYeFs0(String p0) {
        LocalizationKt.toJavaLocale-_KYeFs0(p0);
        LocalizationKt.getFallbackLanguages(LocalizationKt.toJavaLocale-_KYeFs0(..));
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_1d;
        a.b();
        a.b(..).add(LocalizationKt.toJavaLocale-_KYeFs0(..));
        a.b(..).addAll(LocalizationKt.getFallbackLanguages(..));
        a.a(a.b(..));
        return a.a(..);
      L_1d:
        a.c(a.a(..));
        return a.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.ktx.PaddingKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.ktx;

public final class PaddingKt {
    public static final cd4 toPaddingValues(Padding p0, boolean p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_72;
        p0.getTop();
        p0.getBottom();
        p0.getLeading();
        p0.getTrailing();
      L_23:
        if (if-ge(0, 3)) goto L_2e;
        Math.min(Padding.getTop(..), v3, 2, v5);
      L_2e:
        if (if-gez(3)) goto L_72;
        new StringBuilder("Received negative padding/margin value(s) (top=");
        p0.getTop();
        new StringBuilder(..).append(Padding.getTop(..), 2);
        new StringBuilder(..).append(", bottom=");
        p0.getBottom();
        new StringBuilder(..).append(Padding.getBottom(..), 2);
        new StringBuilder(..).append(", leading=");
        p0.getLeading();
        new StringBuilder(..).append(Padding.getLeading(..), 2);
        new StringBuilder(..).append(", trailing=");
        p0.getTrailing();
        new StringBuilder(..).append(Padding.getTrailing(..), 2);
        new StringBuilder(..).append("). Negative padding/margin is not supported on Android; clamping to 0.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
      L_72:
        p0.getLeading();
        if (if-gez(Logger.INSTANCE)) goto L_7b;
      L_7b:
        p0.getTop();
        if (if-gez(2)) goto L_85;
      L_85:
        p0.getTrailing();
        if (if-gez(v5)) goto L_8f;
      L_8f:
        p0.getBottom();
        if (if-gez(p0)) goto L_99;
      L_99:
      L_9a:
        new gd4(Logger.INSTANCE, 0L, 0L, p0);
        return new gd4(..);
    }

    public static cd4 toPaddingValues$default(Padding p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        PaddingKt.toPaddingValues(p0, 0);
        return PaddingKt.toPaddingValues(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.ktx.ShapeKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.ktx;

public final class ShapeKt {
    private static final float SCALE_Y_OFFSET_CONCAVE_CONVEX = 0.1f;

    private static final ek5 convertCornerRadiusesToShape(CornerRadiuses p0) {
        if (if-eqz(v0)) goto L_2e;
        p0.getTopLeading();
        p0.getTopTrailing();
        p0.getBottomTrailing();
        p0.getBottomLeading();
        v27.c(CornerRadiuses$Percentage.getTopLeading(..));
        v27.c(CornerRadiuses$Percentage.getTopTrailing(..));
        v27.c(CornerRadiuses$Percentage.getBottomTrailing(..));
        v27.c(CornerRadiuses$Percentage.getBottomLeading(..));
        new e95(v27.c(..), v27.c(..), v27.c(..), v27.c(..));
        return new e95(..);
      L_2e:
        if (if-eqz(v27.c(..))) goto L_4d;
        CornerRadiuses$Dp.getTopLeading();
        CornerRadiuses$Dp.getTopTrailing();
        CornerRadiuses$Dp.getBottomTrailing();
        CornerRadiuses$Dp.getBottomLeading();
        f95.c(CornerRadiuses$Dp.getTopLeading(..), CornerRadiuses$Dp.getTopTrailing(..), CornerRadiuses$Dp.getBottomTrailing(..), v27.c(..));
        return f95.c(..);
      L_4d:
        ra0.d();
        return 0;
    }

    public static final ek5 toShape(MaskShape p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_1a;
        p0.getCorners();
        if (if-eqz(MaskShape$Rectangle.getCorners(..))) goto L_17;
        ShapeKt.convertCornerRadiusesToShape(MaskShape$Rectangle.getCorners(..));
        if (if-nez(ShapeKt.convertCornerRadiusesToShape(..))) goto L_16;
      L_16:
        return ShapeKt.convertCornerRadiusesToShape(..);
      L_17:
        return np3.O;
      L_1a:
        if (if-eqz(v0)) goto L_26;
        new q72(ShapeKt$toShape$1.INSTANCE);
        return new q72(..);
      L_26:
        if (if-eqz(ShapeKt$toShape$1.INSTANCE)) goto L_32;
        new q72(ShapeKt$toShape$2.INSTANCE);
        return new q72(..);
      L_32:
        if (if-eqz(new q72(..))) goto L_39;
        return f95.a;
      L_39:
        ra0.d();
        return 0;
    }

    public static final ek5 toShape(Shape p0) {
        p0.getClass();
        p0.getCornerRadiuses();
        ShapeKt.convertCornerRadiusesToShape(Shape.getCornerRadiuses(..));
        return ShapeKt.convertCornerRadiusesToShape(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.ktx.SizeKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.ktx;

public final class SizeKt {
    public static final Size addMargin(Size p0, cd4 p1, LayoutDirection p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getWidth();
        PaddingValuesKt.calculateHorizontalPadding(p1, p2);
        ba4.g(v2, v3);
        SizeKt.addMargin-Qn1smSk(Size.getWidth(..), ba4.g(..));
        p0.getHeight();
        PaddingValuesKt.calculateVerticalPadding(p1);
        ba4.g(Size.getWidth(..), v2);
        SizeKt.addMargin-Qn1smSk(Size.getHeight(..), ba4.g(..));
        new Size(SizeKt.addMargin-Qn1smSk(..), SizeKt.addMargin-Qn1smSk(..));
        return new Size(..);
    }

    private static final SizeConstraint addMargin-Qn1smSk(SizeConstraint p0, int p1) {
        if (if-eqz(v0)) goto L_14;
        p0.getValue-pVg5ArA();
        new SizeConstraint$Fixed(SizeConstraint$Fixed.getValue-pVg5ArA(..), 0);
        return new SizeConstraint$Fixed(..);
      L_14:
        if (if-eqz(uh6.e)) goto L_1a;
      L_1a:
      L_1c:
        if (if-eqz(1)) goto L_1f;
        return SizeConstraint$Fixed.getValue-pVg5ArA(..);
      L_1f:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.ktx.ThemeImageUrlsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.ktx;

public final class ThemeImageUrlsKt {
    public static final ImageUrls getUrlsForCurrentTheme(ThemeImageUrls p0, yo0 p1, int p2) {
        p0.getClass();
        ls2.z(p1);
        if (if-eqz(ls2.z(..))) goto L_15;
        p0.getDark();
        if (if-nez(ThemeImageUrls.getDark(..))) goto L_14;
        p0.getLight();
        return ThemeImageUrls.getLight(..);
      L_14:
        return ThemeImageUrls.getDark(..);
      L_15:
        ThemeImageUrls.getLight(..).getLight();
        return ThemeImageUrls.getLight(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.ktx.ShapeKt$toShape$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.ktx;

final class ShapeKt$toShape$1 extends Lambda {
    public static final ShapeKt$toShape$1 INSTANCE;

    static <clinit>() {
        new ShapeKt$toShape$1();
        INSTANCE = new ShapeKt$toShape$1(..);
        return;
    }

    public ShapeKt$toShape$1() {
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        ShapeKt$toShape$1.invoke-12SF9DM(p0, a, v1, p2);
        return Unit.a;
    }

    public final void invoke-12SF9DM(lh4 p0, long p1, LayoutDirection p2) {
        p0.getClass();
        p2.getClass();
        cn5.c(p1, v7);
        a.moveTo(0, 0);
        cn5.e(p1, v7);
        p0.f(cn5.e(..), 0);
        cn5.e(p1, v7);
        cn5.c(p1, v7);
        p0.f(cn5.e(..), cn5.c(..));
        cn5.e(p1, v7);
        cn5.c(p1, v7);
        cn5.c(p1, v7);
        a.quadTo(cn5.e(..), cn5.c(..), 0, cn5.c(..));
        p0.f(0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.ktx.ShapeKt$toShape$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.ktx;

final class ShapeKt$toShape$2 extends Lambda {
    public static final ShapeKt$toShape$2 INSTANCE;

    static <clinit>() {
        new ShapeKt$toShape$2();
        INSTANCE = new ShapeKt$toShape$2(..);
        return;
    }

    public ShapeKt$toShape$2() {
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        ShapeKt$toShape$2.invoke-12SF9DM(p0, a, v1, p2);
        return Unit.a;
    }

    public final void invoke-12SF9DM(lh4 p0, long p1, LayoutDirection p2) {
        p0.getClass();
        p2.getClass();
        cn5.c(p1, v6);
        a.moveTo(0, 0);
        cn5.e(p1, v6);
        p0.f(cn5.e(..), 0);
        cn5.e(p1, v6);
        cn5.c(p1, v6);
        p0.f(cn5.e(..), cn5.c(..));
        cn5.e(p1, v6);
        cn5.c(p1, v6);
        cn5.c(p1, v6);
        a.quadTo(cn5.e(..), cn5.c(..), 0, cn5.c(..));
        p0.f(0, 0);
        return;
    }

}

