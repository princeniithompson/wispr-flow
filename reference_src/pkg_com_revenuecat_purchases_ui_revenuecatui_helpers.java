// Package bundle: com.revenuecat.purchases.ui.revenuecatui.helpers (70 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.AppStyleExtractor
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class AppStyleExtractor {
    public static final int $stable;
    public static final AppStyleExtractor INSTANCE;

    static <clinit>() {
        new AppStyleExtractor();
        INSTANCE = new AppStyleExtractor(..);
        return;
    }

    private AppStyleExtractor() {
        new Object();
        return;
    }

    private final Triple colorKeyToTuple(int p0) {
        AppStyleExtractor.normalizedColorComponent(p0, 16);
        AppStyleExtractor.normalizedColorComponent(p0, 8);
        Double.valueOf(AppStyleExtractor.normalizedColorComponent(..), v1);
        Double.valueOf(AppStyleExtractor.normalizedColorComponent(..), v3);
        Double.valueOf(this, p0);
        new Triple(Double.valueOf(..), Double.valueOf(..), Double.valueOf(..));
        return new Triple(..);
    }

    public static Object getProminentColorsFromBitmap$default(AppStyleExtractor p0, Bitmap p1, int p2, CoroutineDispatcher p3, nv0 p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        if (if-eqz(p5)) goto L_b;
      L_b:
        p0.getProminentColorsFromBitmap(p1, 2, Dispatchers.a, p4);
        return AppStyleExtractor.getProminentColorsFromBitmap(..);
    }

    private final double normalizedColorComponent(int p0, int p1) {
        return this;
    }

    private final Integer quantizedColorKeyOrNull(int p0) {
        if (if-lt(this, 128)) goto L_35;
        if (if-lt(v2, 50)) goto L_35;
        if (if-gt(v2, 700)) goto L_35;
        Integer.valueOf(this);
        return Integer.valueOf(..);
      L_35:
        return 0;
    }

    private final long toColor-vNxB06k(Triple p0) {
        d.doubleValue();
        e.doubleValue();
        i.doubleValue();
        dd0.c(d, Number.doubleValue(..), i, 1.0f, kl0.e);
        return dd0.c(..);
    }

    private final Triple toTriple-8_81llA(long p0) {
        wk0.i(p0, v5);
        Double.valueOf(wk0.i(..), v1);
        wk0.h(p0, v5);
        Double.valueOf(wk0.h(..), v2);
        wk0.f(p0, v5);
        Double.valueOf(wk0.f(..), v5);
        new Triple(Double.valueOf(..), Double.valueOf(..), Double.valueOf(..));
        return new Triple(..);
    }

    public final List extractProminentColors$revenuecatui_defaultsRelease(Bitmap p0, int p1) {
        Double.valueOf(Color(0x3FF00000), v1);
        Double.valueOf(0L, v2);
        if (if-nez(p0)) goto L_11;
        return EmptyList.d;
      L_11:
        if (if-gtz(p1)) goto L_16;
        return EmptyList.d;
      L_16:
        p0.getWidth();
        p0.getHeight();
        if (if-nez(Bitmap.getHeight(..))) goto L_24;
        return EmptyList.d;
      L_24:
        new LinkedHashMap();
        Math.max(1L, v8, v5, v6);
        ny4.m(0, Bitmap.getHeight(..));
        ny4.l(Math.max(..), ny4.m(..));
        if (if-lez(i)) goto L_4b;
        if (if-le(d, e)) goto L_4f;
      L_4b:
        if (if-gez(i)) goto L_77;
        if (if-gt(e, d)) goto L_77;
      L_4f:
        p0.getPixel(v9, v10);
        EmptyList.d.quantizedColorKeyOrNull(Bitmap.getPixel(..));
        if (if-eqz(AppStyleExtractor.quantizedColorKeyOrNull(..))) goto L_73;
        Integer.valueOf(0);
        new LinkedHashMap(..).getOrDefault(AppStyleExtractor.quantizedColorKeyOrNull(..), Integer.valueOf(..));
        LinkedHashMap.getOrDefault(..).intValue();
        Integer.valueOf(Number.intValue(..));
        new LinkedHashMap(..).put(AppStyleExtractor.quantizedColorKeyOrNull(..), Integer.valueOf(..));
      L_73:
        if (if-eq(d, e)) goto L_77;
      L_77:
        new ArrayList();
        new Triple(Double.valueOf(..), Double.valueOf(..), Double.valueOf(..));
        new Triple(Double.valueOf(..), Double.valueOf(..), Double.valueOf(..));
        new LinkedHashMap(..).entrySet();
        new AppStyleExtractor$extractProminentColors$$inlined$sortedByDescending$1();
        CollectionsKt.i0(LinkedHashMap.entrySet(..), new AppStyleExtractor$extractProminentColors$$inlined$sortedByDescending$1(..));
        CollectionsKt.i0(..).iterator();
      L_99:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_10b;
        List.iterator(..).next();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).intValue();
        EmptyList.d.colorKeyToTuple(Number.intValue(..));
        ColorComputationHelpersKt.colorDistance(AppStyleExtractor.colorKeyToTuple(..), new Triple(..));
        if (if-ltz(ColorComputationHelpersKt.colorDistance(..))) goto L_ca;
        ColorComputationHelpersKt.colorDistance(AppStyleExtractor.colorKeyToTuple(..), new Triple(..));
        if (if-ltz(ColorComputationHelpersKt.colorDistance(..))) goto L_ca;
      L_ca:
      L_cb:
        new ArrayList(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_d3;
      L_d1:
      L_d3:
        new ArrayList(..).iterator();
      L_d7:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_d1;
        ArrayList.iterator(..).next();
        AppStyleExtractor.INSTANCE.toTriple-8_81llA(a, Integer.valueOf(..));
        ColorComputationHelpersKt.colorDistance(AppStyleExtractor.colorKeyToTuple(..), AppStyleExtractor.toTriple-8_81llA(..));
        if (if-gez(AppStyleExtractor.toTriple-8_81llA(..))) goto L_d7;
      L_f6:
        if (if-eqz(0)) goto L_99;
        if (if-nez(1)) goto L_99;
        EmptyList.d.toColor-vNxB06k(AppStyleExtractor.colorKeyToTuple(..));
        wk0.a(AppStyleExtractor.toColor-vNxB06k(..), 0);
        new ArrayList(..).add(wk0.a(..));
        new ArrayList(..).size();
        if (if-lt(ArrayList.size(..), p1)) goto L_99;
      L_10b:
        return new ArrayList(..);
    }

    public final Bitmap getAppIconBitmap(Context p0) {
        p0.getClass();
        p0.getPackageManager();
        p0.getApplicationInfo();
        Context.getApplicationInfo(..).loadIcon(Context.getPackageManager(..));
        PackageItemInfo.loadIcon(..).getClass();
        db7.a0(PackageItemInfo.loadIcon(..));
        return db7.a0(..);
        Logger.INSTANCE.e("Failed to load app icon bitmap.", db7.a0(..));
        return 0;
    }

    public final String getAppName(Context p0) {
        p0.getClass();
        p0.getApplicationInfo();
        p0.getPackageManager();
        Context.getApplicationInfo(..).loadLabel(Context.getPackageManager(..));
        PackageItemInfo.loadLabel(..).toString();
        return Object.toString(..);
    }

    public final Object getProminentColorsFromBitmap(Bitmap p0, int p1, CoroutineDispatcher p2, nv0 p3) {
        new AppStyleExtractor$getProminentColorsFromBitmap$2(p0, p1, 0);
        BuildersKt.g(p2, new AppStyleExtractor$getProminentColorsFromBitmap$2(..), p3);
        return BuildersKt.g(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.CancellableContinuationExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class CancellableContinuationExtensionsKt {
    public static final void safeResume(CancellableContinuation p0, Object p1) {
        p0.getClass();
        p0.isActive();
        if (if-eqz(CancellableContinuation.isActive(..))) goto L_e;
        p0.resumeWith(p1);
      L_e:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.CarouselPageChangeInteraction
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class CarouselPageChangeInteraction {
    public static final int $stable;
    private final String componentName;
    private final int defaultPageIndex;
    private final String destinationContextName;
    private final int destinationPageIndex;
    private final String originContextName;
    private final int originPageIndex;

    public CarouselPageChangeInteraction(String p0, int p1, int p2, int p3, String p4, String p5) {
        new Object();
        componentName = p0;
        destinationPageIndex = p1;
        originPageIndex = p2;
        defaultPageIndex = p3;
        originContextName = p4;
        destinationContextName = p5;
        return;
    }

    public static CarouselPageChangeInteraction copy$default(CarouselPageChangeInteraction p0, String p1, int p2, int p3, int p4, String p5, String p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_c;
      L_c:
        if (if-eqz(p8)) goto L_12;
      L_12:
        if (if-eqz(p8)) goto L_18;
      L_18:
        if (if-eqz(p8)) goto L_1e;
      L_1e:
        if (if-eqz(p7)) goto L_24;
      L_24:
        p0.copy(componentName, destinationPageIndex, originPageIndex, defaultPageIndex, originContextName, destinationContextName);
        return CarouselPageChangeInteraction.copy(..);
    }

    public final String component1() {
        return componentName;
    }

    public final int component2() {
        return destinationPageIndex;
    }

    public final int component3() {
        return originPageIndex;
    }

    public final int component4() {
        return defaultPageIndex;
    }

    public final String component5() {
        return originContextName;
    }

    public final String component6() {
        return destinationContextName;
    }

    public final CarouselPageChangeInteraction copy(String p0, int p1, int p2, int p3, String p4, String p5) {
        new CarouselPageChangeInteraction(p0, p1, p2, p3, p4, p5);
        return new CarouselPageChangeInteraction(..);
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
        if (if-eq(destinationPageIndex, destinationPageIndex)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(originPageIndex, originPageIndex)) goto L_25;
        return 0;
      L_25:
        if (if-eq(defaultPageIndex, defaultPageIndex)) goto L_2c;
        return 0;
      L_2c:
        Intrinsics.c(originContextName, originContextName);
        if (if-nez(Intrinsics.c(..))) goto L_37;
        return 0;
      L_37:
        Intrinsics.c(destinationContextName, destinationContextName);
        if (if-nez(Intrinsics.c(..))) goto L_42;
        return 0;
      L_42:
        return 1;
    }

    public final String getComponentName() {
        return componentName;
    }

    public final int getDefaultPageIndex() {
        return defaultPageIndex;
    }

    public final String getDestinationContextName() {
        return destinationContextName;
    }

    public final int getDestinationPageIndex() {
        return destinationPageIndex;
    }

    public final String getOriginContextName() {
        return originContextName;
    }

    public final int getOriginPageIndex() {
        return originPageIndex;
    }

    public int hashCode() {
        if (if-nez(componentName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        sx2.a(destinationPageIndex, String.hashCode(..), 31);
        sx2.a(originPageIndex, sx2.a(..), 31);
        sx2.a(defaultPageIndex, sx2.a(..), 31);
        if (if-nez(originContextName)) goto L_26;
      L_26:
        0.hashCode();
      L_2a:
        if (if-nez(destinationContextName)) goto L_31;
      L_31:
        destinationContextName.hashCode();
      L_35:
        return sx2.a(..);
    }

    public String toString() {
        new StringBuilder("CarouselPageChangeInteraction(componentName=");
        new StringBuilder(..).append(componentName);
        new StringBuilder(..).append(", destinationPageIndex=");
        new StringBuilder(..).append(destinationPageIndex);
        new StringBuilder(..).append(", originPageIndex=");
        new StringBuilder(..).append(originPageIndex);
        new StringBuilder(..).append(", defaultPageIndex=");
        new StringBuilder(..).append(defaultPageIndex);
        new StringBuilder(..).append(", originContextName=");
        new StringBuilder(..).append(originContextName);
        new StringBuilder(..).append(", destinationContextName=");
        sx2.r(new StringBuilder(..), destinationContextName, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ColorComputationHelpersKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class ColorComputationHelpersKt {
    public static final double colorDistance(Triple p0, Triple p1) {
        p0.getClass();
        p1.getClass();
        d.doubleValue();
        e.doubleValue();
        i.doubleValue();
        d.doubleValue();
        e.doubleValue();
        i.doubleValue();
        Math.pow(Number.doubleValue(..), v1, Color(0x40000000), v7);
        Math.pow(Number.doubleValue(..), v3, Color(0x40000000), v7);
        Math.pow(Number.doubleValue(..), v5, Color(0x40000000), v7);
        Math.sqrt(Math.pow(..), p1);
        return Math.sqrt(..);
    }

    public static final double contrastRatio--OWjLjI(long p0, long p1) {
        ColorComputationHelpersKt.relativeLuminance-8_81llA(p0, v3);
        ColorComputationHelpersKt.relativeLuminance-8_81llA(p1, v5);
        Math.max(ColorComputationHelpersKt.relativeLuminance-8_81llA(..), v3, ColorComputationHelpersKt.relativeLuminance-8_81llA(..), v5);
        Math.min(ColorComputationHelpersKt.relativeLuminance-8_81llA(..), v3, ColorComputationHelpersKt.relativeLuminance-8_81llA(..), v5);
        return Math.max(..);
    }

    public static final double relativeLuminance-8_81llA(long p0) {
        wk0.i(p0, v7);
        ColorComputationHelpersKt.relativeLuminance_8_81llA$adjust(wk0.i(..));
        wk0.h(p0, v7);
        ColorComputationHelpersKt.relativeLuminance_8_81llA$adjust(wk0.h(..));
        wk0.f(p0, v7);
        ColorComputationHelpersKt.relativeLuminance_8_81llA$adjust(wk0.f(..));
        return ColorComputationHelpersKt.relativeLuminance_8_81llA$adjust(..);
    }

    private static final double relativeLuminance_8_81llA$adjust(float p0) {
        if (if-gtz(1025565713)) goto L_f;
        return 1025565713;
      L_f:
        Math.pow(1025565713, v1, 2.4, v3);
        return Math.pow(..);
    }

    public static final wk0 selectColorWithBestContrast-4WTKRHQ(List p0, long p1) {
        p0.getClass();
        p0.iterator();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_f;
      L_f:
        0.next();
        0.hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_1b;
      L_19:
      L_1b:
        ColorComputationHelpersKt.contrastRatio--OWjLjI(a, v2, p1, v9);
      L_24:
        Iterator.next(..).next();
        ColorComputationHelpersKt.contrastRatio--OWjLjI(a, v5, p1, v9);
        Double.compare(ColorComputationHelpersKt.contrastRatio--OWjLjI(..), v2, ColorComputationHelpersKt.contrastRatio--OWjLjI(..), v5);
        if (if-gez(Double.compare(..))) goto L_39;
      L_39:
        Iterator.next(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_24;
      L_40:
        return Iterator.next(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ColorExtractionConstants
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class ColorExtractionConstants {
    public static final int $stable = 0;
    public static final int ALPHA_CHANNEL_SHIFT = 24;
    public static final int COLOR_COMPONENT_MASK = 255;
    public static final int COLOR_QUANTIZATION_DIVISOR = 16;
    public static final int GREEN_CHANNEL_SHIFT = 8;
    public static final ColorExtractionConstants INSTANCE = null;
    public static final int MAXIMUM_BRIGHTNESS_THRESHOLD = 700;
    public static final int MAX_PIXEL_SAMPLES = 10000;
    public static final int MINIMUM_ALPHA_THRESHOLD = 128;
    public static final int MINIMUM_BRIGHTNESS_THRESHOLD = 50;
    public static final double MINIMUM_COLOR_DISTANCE = 0.25;
    public static final double MINIMUM_DISTANCE_FROM_BLACK_WHITE = 0.3;
    public static final int RED_CHANNEL_SHIFT = 16;
    public static final double RGB_NORMALIZATION_DIVISOR = 255.0;
    public static final double WCAG_BLUE_LUMINANCE_WEIGHT = 0.0722;
    public static final float WCAG_COMPONENT_THRESHOLD = 0.03928f;
    public static final double WCAG_CONTRAST_OFFSET = 0.05;
    public static final double WCAG_GAMMA_EXPONENT = 2.4;
    public static final double WCAG_GAMMA_OFFSET = 0.055;
    public static final double WCAG_GAMMA_SCALE = 1.055;
    public static final double WCAG_GREEN_LUMINANCE_WEIGHT = 0.7152;
    public static final double WCAG_LINEAR_COMPONENT_DIVISOR = 12.92;
    public static final double WCAG_RED_LUMINANCE_WEIGHT = 0.2126;

    static <clinit>() {
        new ColorExtractionConstants();
        INSTANCE = new ColorExtractionConstants(..);
        return;
    }

    private ColorExtractionConstants() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ContextExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class ContextExtensionsKt {
    public static final Activity getActivity(Context p0) {
        p0.getClass();
      L_3:
        if (if-eqz(v0)) goto L_18;
        if (if-eqz(v0)) goto L_e;
        return p0;
      L_e:
        p0.getBaseContext();
        ContextWrapper.getBaseContext(..).getClass();
      L_18:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.HelperFunctionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class HelperFunctionsKt {
    private static final vw4 LocalActivity;

    static <clinit>() {
        nx3.y(HelperFunctionsKt$LocalActivity$1.INSTANCE);
        LocalActivity = nx3.y(..);
        return;
    }

    public static final vw4 getLocalActivity() {
        return HelperFunctionsKt.LocalActivity;
    }

    public static final boolean isInPreviewMode(yo0 p0, int p1) {
        p0.j(q.a);
        gp0.j(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public static final Function1 shouldDisplayBlockForEntitlementIdentifier(String p0) {
        p0.getClass();
        new HelperFunctionsKt$shouldDisplayBlockForEntitlementIdentifier$1(p0);
        return new HelperFunctionsKt$shouldDisplayBlockForEntitlementIdentifier$1(..);
    }

    public static final Object shouldDisplayPaywall(Function1 p0, nv0 p1) {
        ms2.b(p1);
        new CancellableContinuationImpl(1, ms2.b(..));
        new CancellableContinuationImpl(..).s();
        new HelperFunctionsKt$shouldDisplayPaywall$2$1(new CancellableContinuationImpl(..));
        HelperFunctionsKt.shouldDisplayPaywall(p0, new HelperFunctionsKt$shouldDisplayPaywall$2$1(..));
        new CancellableContinuationImpl(..).r();
        return CancellableContinuationImpl.r(..);
    }

    public static final void shouldDisplayPaywall(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        Purchases.Companion.getSharedInstance();
        new HelperFunctionsKt$shouldDisplayPaywall$3(p1);
        new HelperFunctionsKt$shouldDisplayPaywall$4(p0, p1);
        ListenerConversionsKt.getCustomerInfoWith(Purchases$Companion.getSharedInstance(..), new HelperFunctionsKt$shouldDisplayPaywall$3(..), new HelperFunctionsKt$shouldDisplayPaywall$4(..));
        return;
    }

    public static final float windowAspectRatio(yo0 p0, int p1) {
        p0.j(g.a);
        return screenHeightDp;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ImagePreviewsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class ImagePreviewsKt {
    private static final vw4 LocalPreviewImageLoader;

    static <clinit>() {
        new vw4(ImagePreviewsKt$LocalPreviewImageLoader$1.INSTANCE);
        LocalPreviewImageLoader = new vw4(..);
        return;
    }

    public static final void ProvidePreviewImageLoader(pk2 p0, Function2 p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.g0(-887489443);
        if (if-nez(-887489443)) goto L_20;
        p2.h(p1);
        if (if-eqz(gp0.h(..))) goto L_1d;
      L_1d:
      L_1e:
      L_20:
      L_21:
        if (if-ne(v2, 16)) goto L_30;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_2c;
      L_2c:
        p2.Y();
      L_30:
        vw4.a(0);
        nx3.f(vw4.a(..), p1, p2, p3);
      L_3f:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_4c;
        new ImagePreviewsKt$ProvidePreviewImageLoader$1(p0, p1, p3);
        d = new ImagePreviewsKt$ProvidePreviewImageLoader$1(..);
      L_4c:
        return;
    }

    public static final vw4 getLocalPreviewImageLoader() {
        return ImagePreviewsKt.LocalPreviewImageLoader;
    }

    public static final mf4 getPreviewPlaceholderBlocking(pk2 p0, al2 p1) {
        p0.getClass();
        p1.getClass();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.LocaleHelpersKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class LocaleHelpersKt {
    public static final Locale createLocaleFromString(String p0) {
        p0.getClass();
        StringsKt.G(p0, 45);
        if (if-nez(StringsKt.G(..))) goto L_1a;
        StringsKt.G(p0, 95);
        if (if-eqz(StringsKt.G(..))) goto L_14;
      L_14:
        new Locale(p0);
        return new Locale(..);
      L_1a:
        StringsKt.G(p0, new Locale(..));
        if (if-eqz(StringsKt.G(..))) goto L_2c;
        StringsKt.U(p0, StringsKt.G(..), 2);
      L_2c:
        StringsKt.U(StringsKt.U(..), new Locale(..), 2);
      L_34:
        StringsKt.U(..).size();
        if (if-lt(List.size(..), 2)) goto L_4c;
        StringsKt.U(..).get(0);
        StringsKt.U(..).get(1);
        new Locale(List.get(..), List.get(..));
        return new Locale(..);
      L_4c:
        List.get(..).get(0);
        new Locale(List.get(..));
        return new Locale(..);
    }

    public static final LayoutDirection toLayoutDirection(Locale p0) {
        p0.getClass();
        new Configuration();
        new Configuration(..).setLocale(p0);
        new Configuration(..).getLayoutDirection();
        if (if-ne(Configuration.getLayoutDirection(..), 1)) goto L_15;
        return LayoutDirection.e;
      L_15:
        return LayoutDirection.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.Logger
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class Logger {
    public static final int $stable = 0;
    public static final Logger INSTANCE = null;
    private static final String TAG = "[Purchases]";

    static <clinit>() {
        new Logger();
        INSTANCE = new Logger(..);
        return;
    }

    private Logger() {
        new Object();
        return;
    }

    public final void d(String p0) {
        p0.getClass();
        return;
    }

    public final void e(String p0) {
        p0.getClass();
        j0.d("[Purchases]", p0);
        return;
    }

    public final void e(String p0, Throwable p1) {
        p0.getClass();
        p1.getClass();
        j0.e("[Purchases]", p0, p1);
        return;
    }

    public final void i(String p0) {
        p0.getClass();
        return;
    }

    public final void w(String p0) {
        p0.getClass();
        j0.o("[Purchases]", p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.NonEmptyList
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class NonEmptyList {
    public static final int $stable = 8;
    private final List all;

    public NonEmptyList(Object p0, List p1) {
        p1.getClass();
        a.c(p0);
        CollectionsKt.Z(p1, a.c(..));
        new NonEmptyList(CollectionsKt.Z(..));
        return;
    }

    private NonEmptyList(List p0) {
        new Object();
        all = p0;
        return;
    }

    public void add(int p0, Object p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean add(Object p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean addAll(int p0, Collection p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean addAll(Collection p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void addFirst(Object p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void addLast(Object p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void clear() {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean contains(Object p0) {
        all.contains(p0);
        return List.contains(..);
    }

    public boolean containsAll(Collection p0) {
        p0.getClass();
        all.containsAll(p0);
        return List.containsAll(..);
    }

    public boolean equals(Object p0) {
        if (if-eqz(v0)) goto L_f;
        Intrinsics.c(all, all);
        return Intrinsics.c(..);
      L_f:
        Intrinsics.c(Intrinsics.c(..), all);
        return Intrinsics.c(..);
    }

    public Object get(int p0) {
        all.get(p0);
        return List.get(..);
    }

    public final Object getHead() {
        CollectionsKt.N(all);
        return CollectionsKt.N(..);
    }

    public int getSize() {
        all.size();
        return List.size(..);
    }

    public int hashCode() {
        all.hashCode();
        return Object.hashCode(..);
    }

    public int indexOf(Object p0) {
        all.indexOf(p0);
        return List.indexOf(..);
    }

    public boolean isEmpty() {
        return 0;
    }

    public Iterator iterator() {
        all.iterator();
        return List.iterator(..);
    }

    public int lastIndexOf(Object p0) {
        all.lastIndexOf(p0);
        return List.lastIndexOf(..);
    }

    public ListIterator listIterator() {
        all.listIterator();
        return List.listIterator(..);
    }

    public ListIterator listIterator(int p0) {
        all.listIterator(p0);
        return List.listIterator(..);
    }

    public final NonEmptyList map(Function1 p0) {
        p0.getClass();
        ok0.p(all, 10);
        new ArrayList(ok0.p(..));
        all.iterator();
      L_14:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_26;
        Iterable.iterator(..).next();
        p0.invoke(Iterator.next(..));
        new ArrayList(..).add(Function1.invoke(..));
      L_26:
        new NonEmptyList(new ArrayList(..));
        return new NonEmptyList(..);
    }

    public final NonEmptyList mapIndexed(Function2 p0) {
        p0.getClass();
        ok0.p(all, 10);
        new ArrayList(ok0.p(..));
        all.iterator();
      L_15:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_35;
        Iterable.iterator(..).next();
        if (if-ltz(0)) goto L_30;
        Integer.valueOf(0);
        p0.invoke(Integer.valueOf(..), Iterator.next(..));
        new ArrayList(..).add(Function2.invoke(..));
      L_30:
        b.o();
        throw 0;
      L_35:
        new NonEmptyList(new ArrayList(..));
        return new NonEmptyList(..);
    }

    public Object remove(int p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean remove(Object p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean removeAll(Collection p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object removeFirst() {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object removeLast() {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void replaceAll(UnaryOperator p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean retainAll(Collection p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object set(int p0, Object p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public final int size() {
        NonEmptyList.getSize();
        return NonEmptyList.getSize(..);
    }

    public void sort(Comparator p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public List subList(int p0, int p1) {
        all.subList(p0, p1);
        return List.subList(..);
    }

    public Object[] toArray() {
        t40.T(this);
        return t40.T(..);
    }

    public Object[] toArray(Object[] p0) {
        p0.getClass();
        t40.U(this, p0);
        return t40.U(..);
    }

    public final List toList() {
        return all;
    }

    public String toString() {
        new StringBuilder("NonEmptyList(");
        CollectionsKt.S(all, 0, 0, 0, 0, 63);
        sx2.r(new StringBuilder(..), CollectionsKt.S(..), 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.NonEmptyListKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class NonEmptyListKt {
    public static final Result flatten(NonEmptyList p0) {
        p0.getClass();
        new ArrayList();
        new ArrayList();
        p0.iterator();
      L_11:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_41;
        Iterable.iterator(..).next();
        if (if-eqz(v3)) goto L_31;
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_11;
        Iterator.next(..).getValue();
        new ArrayList(..).add(Result$Success.getValue(..));
      L_31:
        if (if-eqz(List.isEmpty(..))) goto L_11;
        Result$Success.getValue(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_41:
        NonEmptyListKt.toNonEmptyListOrNull(new ArrayList(..));
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_4d;
        new Result$Error(NonEmptyListKt.toNonEmptyListOrNull(..));
      L_4d:
        new Result$Success(new Result$Error(..));
      L_53:
        if (if-eqz(new Result$Success(..))) goto L_6c;
        new Result$Success(..).getValue();
        NonEmptyListKt.toNonEmptyListOrNull(Result$Success.getValue(..));
        Object.getClass();
        new Result$Success(NonEmptyListKt.toNonEmptyListOrNull(..));
        return new Result$Success(..);
      L_6c:
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_71;
        return new Result$Success(..);
      L_71:
        ra0.d();
        return 0;
    }

    public static final NonEmptyList nonEmptyListOf(Object p0, Object[] p1) {
        p1.getClass();
        yp.O(p1);
        new NonEmptyList(p0, yp.O(..));
        return new NonEmptyList(..);
    }

    public static final NonEmptyList toNonEmptyListOrNull(Iterable p0) {
        p0.getClass();
        p0.iterator();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_f;
        return 0;
      L_f:
        0.next();
        new NonEmptyListKt$toNonEmptyListOrNull$$inlined$Iterable$1(0);
        CollectionsKt.n0(new NonEmptyListKt$toNonEmptyListOrNull$$inlined$Iterable$1(..));
        new NonEmptyList(Iterator.next(..), CollectionsKt.n0(..));
        return new NonEmptyList(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.NonEmptyMap
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class NonEmptyMap {
    public static final int $stable = 8;
    private final Map all;
    private final Map$Entry entry;
    private final NonEmptySet keys;

    private NonEmptyMap(Map$Entry p0, Map p1) {
        new Object();
        entry = p0;
        all = p1;
        p0.getKey();
        p1.keySet();
        new NonEmptySet(Map$Entry.getKey(..), Map.keySet(..));
        keys = new NonEmptySet(..);
        return;
    }

    public NonEmptyMap(Pair p0, Map p1) {
        p0.getClass();
        p1.getClass();
        um3.b(p0);
        um3.b(..).entrySet();
        CollectionsKt.M(Map.entrySet(..));
        c.k(p0, p1);
        new NonEmptyMap(CollectionsKt.M(..), c.k(..));
        return;
    }

    public static final Map access$getAll$p(NonEmptyMap p0) {
        return all;
    }

    public void clear() {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object compute(Object p0, BiFunction p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object computeIfAbsent(Object p0, Function p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object computeIfPresent(Object p0, BiFunction p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean containsKey(Object p0) {
        all.containsKey(p0);
        return Map.containsKey(..);
    }

    public boolean containsValue(Object p0) {
        all.containsValue(p0);
        return Map.containsValue(..);
    }

    public final Set entrySet() {
        NonEmptyMap.getEntries();
        return NonEmptyMap.getEntries(..);
    }

    public boolean equals(Object p0) {
        if (if-eqz(v0)) goto L_1e;
        Intrinsics.c(entry, entry);
        if (if-eqz(Intrinsics.c(..))) goto L_1c;
        Intrinsics.c(all, all);
        if (if-eqz(Intrinsics.c(..))) goto L_1c;
        return 1;
      L_1c:
        return 0;
      L_1e:
        Intrinsics.c(all, all);
        return Intrinsics.c(..);
    }

    public Object get(Object p0) {
        all.get(p0);
        return Map.get(..);
    }

    public Set getEntries() {
        all.entrySet();
        return Map.entrySet(..);
    }

    public final Map$Entry getEntry() {
        return entry;
    }

    public NonEmptySet getKeys() {
        return keys;
    }

    public int getSize() {
        all.size();
        return Map.size(..);
    }

    public Collection getValues() {
        all.values();
        return Map.values(..);
    }

    public int hashCode() {
        all.hashCode();
        return Object.hashCode(..);
    }

    public boolean isEmpty() {
        return 0;
    }

    public final NonEmptySet keySet() {
        NonEmptyMap.getKeys();
        return NonEmptyMap.getKeys(..);
    }

    public Set keySet() {
        NonEmptyMap.keySet();
        return NonEmptyMap.keySet(..);
    }

    public final NonEmptyMap mapKeys(Function1 p0) {
        p0.getClass();
        NonEmptyMap.getEntry();
        p0.invoke(NonEmptyMap.getEntry(..));
        NonEmptyMap.access$getAll$p(this);
        NonEmptyMap.access$getAll$p(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        NonEmptyMap.access$getAll$p(..).entrySet();
        Map.entrySet(..).iterator();
      L_26:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_52;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        NonEmptyMap.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        Intrinsics.c(Map$Entry.getKey(..), Map$Entry.getKey(..));
        if (if-eqz(Intrinsics.c(..))) goto L_46;
      L_46:
        p0.invoke(Iterator.next(..));
      L_4a:
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Function1.invoke(..), Map$Entry.getValue(..));
      L_52:
        c.d(new LinkedHashMap(..), Function1.invoke(..));
        new Pair(Function1.invoke(..), c.d(..));
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), new LinkedHashMap(..));
        return NonEmptyMapKt.nonEmptyMapOf(..);
    }

    public final NonEmptyMap mapValues(Function1 p0) {
        p0.getClass();
        NonEmptyMap.access$getAll$p(this);
        NonEmptyMap.access$getAll$p(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        NonEmptyMap.access$getAll$p(..).entrySet();
        Map.entrySet(..).iterator();
      L_1e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_37;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        p0.invoke(Iterator.next(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Function1.invoke(..));
      L_37:
        NonEmptyMap.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        NonEmptyMap.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        c.d(new LinkedHashMap(..), Map$Entry.getKey(..));
        new Pair(Map$Entry.getKey(..), c.d(..));
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), new LinkedHashMap(..));
        return NonEmptyMapKt.nonEmptyMapOf(..);
    }

    public Object merge(Object p0, Object p1, BiFunction p2) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object put(Object p0, Object p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void putAll(Map p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object putIfAbsent(Object p0, Object p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object remove(Object p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean remove(Object p0, Object p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object replace(Object p0, Object p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean replace(Object p0, Object p1, Object p2) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void replaceAll(BiFunction p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public final int size() {
        NonEmptyMap.getSize();
        return NonEmptyMap.getSize(..);
    }

    public final Map toMap() {
        return all;
    }

    public String toString() {
        new StringBuilder("NonEmptyMap(");
        all.entrySet();
        CollectionsKt.S(Map.entrySet(..), 0, 0, 0, 0, 63);
        sx2.r(new StringBuilder(..), CollectionsKt.S(..), 41);
        return sx2.r(..);
    }

    public final Collection values() {
        NonEmptyMap.getValues();
        return NonEmptyMap.getValues(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.NonEmptyMapKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class NonEmptyMapKt {
    public static void a(Object p0, Function1 p1) {
        NonEmptyMapKt.toNonEmptyMapOrNull$lambda$0(p1, p0);
        return;
    }

    public static final NonEmptyMap nonEmptyMapOf(Pair p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new NonEmptyMap(p0, p1);
        return new NonEmptyMap(..);
    }

    public static final NonEmptyMap nonEmptyMapOf(Pair p0, Pair[] p1) {
        p0.getClass();
        p1.getClass();
        c.q(p1);
        new NonEmptyMap(p0, c.q(..));
        return new NonEmptyMap(..);
    }

    public static final NonEmptyMap toNonEmptyMapOrNull(Map p0) {
        p0.getClass();
        p0.entrySet();
        Map.entrySet(..).iterator();
        Set.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_13;
        return 0;
      L_13:
        Set.iterator(..).next();
        0.size();
        new LinkedHashMap(Map.size(..));
        new NonEmptyMapKt$toNonEmptyMapOrNull$1(new LinkedHashMap(..));
        new d34(0);
        b = new NonEmptyMapKt$toNonEmptyMapOrNull$1(..);
        VarHandle.storeStoreFence();
        Set.iterator(..).forEachRemaining(new d34(..));
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new Pair(Map$Entry.getKey(..), Map$Entry.getValue(..));
        new NonEmptyMap(new Pair(..), new LinkedHashMap(..));
        return new NonEmptyMap(..);
    }

    private static final void toNonEmptyMapOrNull$lambda$0(Function1 p0, Object p1) {
        p0.invoke(p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.NonEmptySet
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class NonEmptySet {
    public static final int $stable = 8;
    private final Set all;
    private final Object head;

    public NonEmptySet(Object p0, Iterable p1) {
        p1.getClass();
        CollectionsKt.q0(p1);
        oj5.g(p0, CollectionsKt.q0(..));
        new NonEmptySet(p0, oj5.g(..));
        return;
    }

    private NonEmptySet(Object p0, Set p1) {
        new Object();
        head = p0;
        all = p1;
        return;
    }

    public boolean add(Object p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean addAll(Collection p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void clear() {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean contains(Object p0) {
        all.contains(p0);
        return Set.contains(..);
    }

    public boolean containsAll(Collection p0) {
        p0.getClass();
        all.containsAll(p0);
        return Set.containsAll(..);
    }

    public boolean equals(Object p0) {
        if (if-eqz(v0)) goto L_f;
        Intrinsics.c(all, all);
        return Intrinsics.c(..);
      L_f:
        Intrinsics.c(Intrinsics.c(..), all);
        return Intrinsics.c(..);
    }

    public final Object getHead() {
        return head;
    }

    public int getSize() {
        all.size();
        return Set.size(..);
    }

    public int hashCode() {
        all.hashCode();
        return Object.hashCode(..);
    }

    public boolean isEmpty() {
        return 0;
    }

    public Iterator iterator() {
        all.iterator();
        return Set.iterator(..);
    }

    public boolean remove(Object p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean removeAll(Collection p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean retainAll(Collection p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public final int size() {
        NonEmptySet.getSize();
        return NonEmptySet.getSize(..);
    }

    public Object[] toArray() {
        t40.T(this);
        return t40.T(..);
    }

    public Object[] toArray(Object[] p0) {
        p0.getClass();
        t40.U(this, p0);
        return t40.U(..);
    }

    public final Set toSet() {
        return all;
    }

    public String toString() {
        new StringBuilder("NonEmptySet(");
        CollectionsKt.S(all, 0, 0, 0, 0, 63);
        sx2.r(new StringBuilder(..), CollectionsKt.S(..), 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.NonEmptySetKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class NonEmptySetKt {
    public static final NonEmptySet nonEmptySetOf(Object p0, Object[] p1) {
        p1.getClass();
        yp.q(p1);
        new NonEmptySet(p0, yp.q(..));
        return new NonEmptySet(..);
    }

    public static final NonEmptySet toNonEmptySetOrNull(Iterable p0) {
        p0.getClass();
        p0.iterator();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_f;
        return 0;
      L_f:
        0.next();
        new NonEmptySetKt$toNonEmptySetOrNull$$inlined$Iterable$1(0);
        new NonEmptySet(Iterator.next(..), new NonEmptySetKt$toNonEmptySetOrNull$$inlined$Iterable$1(..));
        return new NonEmptySet(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.OfferingToStateMapperKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class OfferingToStateMapperKt {
    public static final boolean containsUnsupportedCondition(PaywallComponent p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_e;
        OfferingToStateMapperKt.containsUnsupportedCondition(p0);
        return OfferingToStateMapperKt.containsUnsupportedCondition(..);
      L_e:
        if (if-eqz(v0)) goto L_1d;
        TextComponent.getOverrides();
        OfferingToStateMapperKt.hasUnsupportedCondition(TextComponent.getOverrides(..));
        return OfferingToStateMapperKt.hasUnsupportedCondition(..);
      L_1d:
        if (if-eqz(v0)) goto L_2c;
        ImageComponent.getOverrides();
        OfferingToStateMapperKt.hasUnsupportedCondition(ImageComponent.getOverrides(..));
        return OfferingToStateMapperKt.hasUnsupportedCondition(..);
      L_2c:
        if (if-eqz(v0)) goto L_42;
        VideoComponent.getOverrides();
        if (if-eqz(VideoComponent.getOverrides(..))) goto L_41;
        OfferingToStateMapperKt.hasUnsupportedCondition(VideoComponent.getOverrides(..));
        if (if-ne(OfferingToStateMapperKt.hasUnsupportedCondition(..), 1)) goto L_41;
        return 1;
      L_41:
        return 0;
      L_42:
        if (if-eqz(v0)) goto L_51;
        IconComponent.getOverrides();
        OfferingToStateMapperKt.hasUnsupportedCondition(IconComponent.getOverrides(..));
        return OfferingToStateMapperKt.hasUnsupportedCondition(..);
      L_51:
        if (if-eqz(v0)) goto L_b5;
        ButtonComponent.getStack();
        OfferingToStateMapperKt.containsUnsupportedCondition(ButtonComponent.getStack(..));
        if (if-nez(OfferingToStateMapperKt.containsUnsupportedCondition(..))) goto L_b4;
        ButtonComponent.getAction();
        if (if-eqz(OfferingToStateMapperKt.containsUnsupportedCondition(..))) goto L_6d;
      L_6d:
      L_6e:
        if (if-eqz(0)) goto L_74;
        0.getDestination();
      L_74:
        if (if-eqz(0)) goto L_87;
        ButtonComponent$Destination$Sheet.getStack();
        if (if-eqz(ButtonComponent$Destination$Sheet.getStack(..))) goto L_85;
        OfferingToStateMapperKt.containsUnsupportedCondition(ButtonComponent$Destination$Sheet.getStack(..));
      L_85:
      L_87:
        if (if-eqz(0)) goto L_8d;
      L_8d:
      L_8f:
        if (if-eqz(1)) goto L_93;
      L_93:
      L_95:
        if (if-eqz(1)) goto L_99;
      L_99:
      L_9b:
        if (if-eqz(1)) goto L_9f;
      L_9f:
      L_a1:
        if (if-eqz(1)) goto L_a5;
      L_a3:
      L_a5:
        if (if-nez(ButtonComponent$Action$NavigateTo.getDestination(..))) goto L_a8;
      L_a8:
      L_a9:
        if (if-eqz(0)) goto L_b0;
      L_ac:
        if (if-eqz(0)) goto L_af;
      L_af:
        return 0;
      L_b0:
        ra0.d();
        return 0;
      L_b4:
        return 1;
      L_b5:
        if (if-eqz(OfferingToStateMapperKt.containsUnsupportedCondition(..))) goto L_d2;
        0.getOverrides();
        OfferingToStateMapperKt.hasUnsupportedCondition(PackageComponent.getOverrides(..));
        if (if-nez(OfferingToStateMapperKt.hasUnsupportedCondition(..))) goto L_d1;
        0.getStack();
        OfferingToStateMapperKt.containsUnsupportedCondition(PackageComponent.getStack(..));
        if (if-eqz(OfferingToStateMapperKt.containsUnsupportedCondition(..))) goto L_d0;
      L_d0:
        return 0;
      L_d1:
        return 1;
      L_d2:
        if (if-eqz(OfferingToStateMapperKt.hasUnsupportedCondition(..))) goto L_e1;
        PurchaseButtonComponent.getStack();
        OfferingToStateMapperKt.containsUnsupportedCondition(PurchaseButtonComponent.getStack(..));
        return OfferingToStateMapperKt.containsUnsupportedCondition(..);
      L_e1:
        if (if-eqz(OfferingToStateMapperKt.hasUnsupportedCondition(..))) goto L_f0;
        HeaderComponent.getStack();
        OfferingToStateMapperKt.containsUnsupportedCondition(HeaderComponent.getStack(..));
        return OfferingToStateMapperKt.containsUnsupportedCondition(..);
      L_f0:
        if (if-eqz(OfferingToStateMapperKt.hasUnsupportedCondition(..))) goto L_ff;
        StickyFooterComponent.getStack();
        OfferingToStateMapperKt.containsUnsupportedCondition(StickyFooterComponent.getStack(..));
        return OfferingToStateMapperKt.containsUnsupportedCondition(..);
      L_ff:
        if (if-eqz(OfferingToStateMapperKt.hasUnsupportedCondition(..))) goto L_139;
        CarouselComponent.getOverrides();
        OfferingToStateMapperKt.hasUnsupportedCondition(CarouselComponent.getOverrides(..));
        if (if-nez(OfferingToStateMapperKt.hasUnsupportedCondition(..))) goto L_138;
        CarouselComponent.getPages();
        if (if-eqz(CarouselComponent.getPages(..))) goto L_11d;
        CarouselComponent.getPages(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_11d;
      L_11b:
      L_11d:
        0.iterator();
      L_121:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_11b;
        Iterable.iterator(..).next();
        OfferingToStateMapperKt.containsUnsupportedCondition(Iterator.next(..));
        if (if-eqz(OfferingToStateMapperKt.containsUnsupportedCondition(..))) goto L_121;
      L_134:
        if (if-eqz(1)) goto L_137;
      L_137:
        return 0;
      L_138:
        return 1;
      L_139:
        if (if-eqz(OfferingToStateMapperKt.containsUnsupportedCondition(..))) goto L_19e;
        1.getOverrides();
        OfferingToStateMapperKt.hasUnsupportedCondition(TabsComponent.getOverrides(..));
        if (if-nez(OfferingToStateMapperKt.hasUnsupportedCondition(..))) goto L_19d;
        1.getTabs();
        if (if-eqz(TabsComponent.getTabs(..))) goto L_157;
        TabsComponent.getTabs(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_157;
      L_155:
      L_157:
        0.iterator();
      L_15b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_155;
        Iterable.iterator(..).next();
        Iterator.next(..).getStack();
        OfferingToStateMapperKt.containsUnsupportedCondition(TabsComponent$Tab.getStack(..));
        if (if-eqz(OfferingToStateMapperKt.containsUnsupportedCondition(..))) goto L_15b;
      L_172:
        if (if-nez(1)) goto L_19d;
        1.getControl();
        if (if-eqz(1)) goto L_187;
        TabsComponent.getControl(..).getStack();
        OfferingToStateMapperKt.containsUnsupportedCondition(TabsComponent$TabControl$Buttons.getStack(..));
      L_187:
        if (if-eqz(1)) goto L_199;
        TabsComponent$TabControl$Toggle.getStack();
        OfferingToStateMapperKt.containsUnsupportedCondition(TabsComponent$TabControl$Toggle.getStack(..));
      L_195:
        if (if-eqz(OfferingToStateMapperKt.containsUnsupportedCondition(..))) goto L_198;
      L_198:
        return 0;
      L_199:
        ra0.d();
        return 0;
      L_19d:
        return 1;
      L_19e:
        if (if-eqz(1)) goto L_215;
        TimelineComponent.getOverrides();
        OfferingToStateMapperKt.hasUnsupportedCondition(TimelineComponent.getOverrides(..));
        if (if-nez(OfferingToStateMapperKt.hasUnsupportedCondition(..))) goto L_214;
        TimelineComponent.getItems();
        if (if-eqz(TimelineComponent.getItems(..))) goto L_1bc;
        TimelineComponent.getItems(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_1bc;
      L_1ba:
      L_1bc:
        0.iterator();
      L_1c0:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1ba;
        Iterable.iterator(..).next();
        Iterator.next(..).getOverrides();
        OfferingToStateMapperKt.hasUnsupportedCondition(TimelineComponent$Item.getOverrides(..));
        if (if-nez(OfferingToStateMapperKt.hasUnsupportedCondition(..))) goto L_20c;
        Iterator.next(..).getTitle();
        TimelineComponent$Item.getTitle(..).getOverrides();
        OfferingToStateMapperKt.hasUnsupportedCondition(TextComponent.getOverrides(..));
        if (if-nez(OfferingToStateMapperKt.hasUnsupportedCondition(..))) goto L_20c;
        Iterator.next(..).getDescription();
        if (if-eqz(TimelineComponent$Item.getDescription(..))) goto L_1f8;
        TextComponent.getOverrides();
        if (if-eqz(TextComponent.getOverrides(..))) goto L_1f8;
        OfferingToStateMapperKt.hasUnsupportedCondition(TextComponent.getOverrides(..));
        if (if-ne(OfferingToStateMapperKt.hasUnsupportedCondition(..), 1)) goto L_1f8;
      L_1f8:
      L_1f9:
        if (if-nez(0)) goto L_20c;
        Iterator.next(..).getIcon();
        TimelineComponent$Item.getIcon(..).getOverrides();
        OfferingToStateMapperKt.hasUnsupportedCondition(IconComponent.getOverrides(..));
        if (if-eqz(OfferingToStateMapperKt.hasUnsupportedCondition(..))) goto L_20a;
      L_20a:
      L_20c:
      L_20d:
        if (if-eqz(1)) goto L_1c0;
      L_210:
        if (if-eqz(1)) goto L_213;
      L_213:
        return 0;
      L_214:
        return 1;
      L_215:
        if (if-eqz(1)) goto L_24a;
        1.getCountdownStack();
        OfferingToStateMapperKt.containsUnsupportedCondition(CountdownComponent.getCountdownStack(..));
        if (if-nez(OfferingToStateMapperKt.containsUnsupportedCondition(..))) goto L_249;
        1.getEndStack();
        if (if-eqz(CountdownComponent.getEndStack(..))) goto L_233;
        OfferingToStateMapperKt.containsUnsupportedCondition(CountdownComponent.getEndStack(..));
        if (if-ne(OfferingToStateMapperKt.containsUnsupportedCondition(..), 1)) goto L_233;
      L_233:
      L_234:
        if (if-nez(0)) goto L_249;
        1.getFallback();
        if (if-eqz(CountdownComponent.getFallback(..))) goto L_244;
        OfferingToStateMapperKt.containsUnsupportedCondition(CountdownComponent.getFallback(..));
        if (if-ne(OfferingToStateMapperKt.containsUnsupportedCondition(..), 1)) goto L_244;
      L_244:
      L_245:
        if (if-eqz(0)) goto L_248;
      L_248:
        return 0;
      L_249:
        return 1;
      L_24a:
        if (if-eqz(0)) goto L_259;
        0.getStack();
        OfferingToStateMapperKt.containsUnsupportedCondition(TabControlButtonComponent.getStack(..));
        return OfferingToStateMapperKt.containsUnsupportedCondition(..);
      L_259:
        if (if-eqz(0)) goto L_25e;
        return 0;
      L_25e:
        if (if-eqz(0)) goto L_263;
        return 0;
      L_263:
        if (if-eqz(0)) goto L_268;
        return 0;
      L_268:
        if (if-eqz(0)) goto L_277;
        WebViewComponent.getOverrides();
        OfferingToStateMapperKt.hasUnsupportedCondition(WebViewComponent.getOverrides(..));
        return OfferingToStateMapperKt.hasUnsupportedCondition(..);
      L_277:
        ra0.d();
        return 0;
    }

    public static final boolean containsUnsupportedCondition(StackComponent p0) {
        p0.getClass();
        p0.getOverrides();
        OfferingToStateMapperKt.hasUnsupportedCondition(StackComponent.getOverrides(..));
        if (if-nez(OfferingToStateMapperKt.hasUnsupportedCondition(..))) goto L_33;
        p0.getComponents();
        if (if-eqz(StackComponent.getComponents(..))) goto L_1a;
        StackComponent.getComponents(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_1a;
      L_1a:
        StackComponent.getComponents(..).iterator();
      L_1e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_31;
        Iterable.iterator(..).next();
        OfferingToStateMapperKt.containsUnsupportedCondition(Iterator.next(..));
        if (if-eqz(OfferingToStateMapperKt.containsUnsupportedCondition(..))) goto L_1e;
      L_31:
        return 0;
      L_33:
        return 1;
    }

    public static final boolean containsUnsupportedCondition(PaywallComponentsConfig p0) {
        p0.getClass();
        p0.getStack();
        OfferingToStateMapperKt.containsUnsupportedCondition(PaywallComponentsConfig.getStack(..));
        if (if-nez(OfferingToStateMapperKt.containsUnsupportedCondition(..))) goto L_36;
        p0.getHeader();
        if (if-eqz(PaywallComponentsConfig.getHeader(..))) goto L_21;
        HeaderComponent.getStack();
        if (if-eqz(HeaderComponent.getStack(..))) goto L_21;
        OfferingToStateMapperKt.containsUnsupportedCondition(HeaderComponent.getStack(..));
        if (if-ne(OfferingToStateMapperKt.containsUnsupportedCondition(..), 1)) goto L_21;
      L_21:
        p0.getStickyFooter();
        if (if-eqz(PaywallComponentsConfig.getStickyFooter(..))) goto L_34;
        StickyFooterComponent.getStack();
        if (if-eqz(StickyFooterComponent.getStack(..))) goto L_34;
        OfferingToStateMapperKt.containsUnsupportedCondition(StickyFooterComponent.getStack(..));
        if (if-ne(OfferingToStateMapperKt.containsUnsupportedCondition(..), 1)) goto L_34;
      L_34:
        return 0;
      L_36:
        return 1;
    }

    public static final PaywallValidationResult$Legacy fallbackPaywall(Offering p0, fl0 p1, ResourceProvider p2, PaywallValidationError p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        NonEmptyListKt.nonEmptyListOf(p3, 0);
        OfferingToStateMapperKt.fallbackPaywall(p0, p1, p2, NonEmptyListKt.nonEmptyListOf(..));
        return OfferingToStateMapperKt.fallbackPaywall(..);
    }

    private static final PaywallValidationResult$Legacy fallbackPaywall(Offering p0, fl0 p1, ResourceProvider p2, NonEmptyList p3) {
        p0.getAvailablePackages();
        PaywallDataExtensionsKt.createDefault(PaywallData.Companion, Offering.getAvailablePackages(..), p1, p2);
        PaywallDataExtensionsKt.getDefaultTemplate(PaywallData.Companion);
        new PaywallValidationResult$Legacy(PaywallDataExtensionsKt.createDefault(..), PaywallDataExtensionsKt.getDefaultTemplate(..), p3);
        return new PaywallValidationResult$Legacy(..);
    }

    private static final Map getDefaultLocalization(PaywallComponentsData p0) {
        p0.getComponentsLocalizations();
        p0.getDefaultLocaleIdentifier-uqtKvyA();
        LocalizationKt.getBestMatch-64pKzr8(PaywallComponentsData.getComponentsLocalizations(..), PaywallComponentsData.getDefaultLocaleIdentifier-uqtKvyA(..));
        return LocalizationKt.getBestMatch-64pKzr8(..);
    }

    private static final Map getDefaultVariableLocalization(Offering$PaywallComponents p0) {
        p0.getDataOrNull();
        if (if-eqz(Offering$PaywallComponents.getDataOrNull(..))) goto L_19;
        PaywallComponentsData.getDefaultLocaleIdentifier-uqtKvyA();
        p0.getUiConfig();
        UiConfig.getLocalizations();
        LocalizationKt.getBestMatch-64pKzr8(UiConfig.getLocalizations(..), PaywallComponentsData.getDefaultLocaleIdentifier-uqtKvyA(..));
        return LocalizationKt.getBestMatch-64pKzr8(..);
      L_19:
        return 0;
    }

    private static final Set getMissingElements(Set p0, Set p1) {
        if (if-nez(p1)) goto L_4;
      L_4:
        CollectionsKt.q0(EmptySet.d);
        oj5.f(p0, CollectionsKt.q0(..));
        oj5.f(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_1a;
        return oj5.f(..);
      L_1a:
        return 0;
    }

    public static final boolean hasUnsupportedCondition(List p0) {
        p0.getClass();
        if (if-eqz(p0)) goto L_d;
        p0.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_d;
        return 0;
      L_d:
        p0.iterator();
      L_11:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_40;
        Iterable.iterator(..).next();
        Iterator.next(..).getConditions();
        if (if-eqz(ComponentOverride.getConditions(..))) goto L_2a;
        ComponentOverride.getConditions(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_2a;
      L_2a:
        ComponentOverride.getConditions(..).iterator();
      L_2e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_11;
        Iterable.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_2e;
        return 1;
      L_40:
        return 0;
    }

    public static final PaywallState$Loaded$Components toComponentsPaywallState(Offering p0, PaywallValidationResult$Components p1, String p2, Function0 p3, PurchasesType p4, Map p5, Map p6, PaywallStateStore p7, zt5 p8) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p8.getClass();
        if (if-eqz(p2)) goto L_25;
        p1.getZeroDecimalPlaceCountries();
        Set.contains(p2);
      L_25:
        if (if-eqz(p7)) goto L_32;
        p1.getStateDeclarations();
        p7.registerDeclarations(PaywallValidationResult$Components.getStateDeclarations(..));
      L_2f:
      L_32:
        p1.getStateDeclarations();
        new PaywallStateStore(PaywallValidationResult$Components.getStateDeclarations(..));
      L_3c:
        p1.getStack();
        p1.getHeader();
        p1.getStickyFooter();
        p1.getBackground();
        p1.getVariableConfig();
        p1.getVariableDataProvider();
        p1.getLocales();
        p1.getPackages();
        p1.getInitialSelectedTabIndex();
        p1.getMainStackHasHeroImage();
        new PaywallState$Loaded$Components(PaywallValidationResult$Components.getStack(..), PaywallValidationResult$Components.getHeader(..), PaywallValidationResult$Components.getStickyFooter(..), PaywallValidationResult$Components.getBackground(..), PaywallValidationResult$Components.getMainStackHasHeroImage(..), 1, PaywallValidationResult$Components.getVariableConfig(..), PaywallValidationResult$Components.getVariableDataProvider(..), p0, PaywallValidationResult$Components.getLocales(..), p2, p3, PaywallValidationResult$Components.getPackages(..), p5, p6);
        return new PaywallState$Loaded$Components(..);
    }

    public static PaywallState$Loaded$Components toComponentsPaywallState$default(Offering p0, PaywallValidationResult$Components p1, String p2, Function0 p3, PurchasesType p4, Map p5, Map p6, PaywallStateStore p7, zt5 p8, int p9, Object p10) {
        if (if-eqz(v1)) goto L_c;
        c.c();
      L_c:
      L_e:
        if (if-eqz(c.c(..))) goto L_18;
        c.c();
      L_18:
      L_1a:
        if (if-eqz(c.c(..))) goto L_21;
      L_21:
      L_23:
        if (if-eqz(p9)) goto L_34;
        h.g(Boolean.FALSE);
      L_2e:
      L_34:
      L_37:
        OfferingToStateMapperKt.toComponentsPaywallState(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return OfferingToStateMapperKt.toComponentsPaywallState(..);
    }

    public static final PaywallState toLegacyPaywallState(Offering p0, VariableDataProvider p1, PaywallMode p2, PaywallData p3, PaywallTemplate p4, boolean p5, String p6, PaywallWarning p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p0.getAvailablePackages();
        TemplateConfigurationFactory.create-hUnOzRk(p1, p2, p3, Offering.getAvailablePackages(..), p4, p6);
        Result.b(TemplateConfigurationFactory.create-hUnOzRk(..));
        if (if-nez(Result.b(..))) goto L_38;
        TemplateConfiguration.getPackages();
        TemplateConfiguration$PackageConfiguration.getDefault();
        new PaywallState$Loaded$Legacy(p0, TemplateConfigurationFactory.create-hUnOzRk(..), TemplateConfiguration$PackageConfiguration.getDefault(..), p5, p7);
        return new PaywallState$Loaded$Legacy(..);
      L_38:
        Result.b(..).getMessage();
        if (if-nez(Throwable.getMessage(..))) goto L_42;
      L_42:
        new PaywallState$Error("Unknown error");
        return new PaywallState$Error(..);
    }

    public static PaywallState toLegacyPaywallState$default(Offering p0, VariableDataProvider p1, PaywallMode p2, PaywallData p3, PaywallTemplate p4, boolean p5, String p6, PaywallWarning p7, int p8, Object p9) {
        if (if-eqz(v0)) goto L_e;
      L_6:
      L_e:
      L_11:
        OfferingToStateMapperKt.toLegacyPaywallState(p0, p1, p2, p3, p4, p5, p6, p7);
        return OfferingToStateMapperKt.toLegacyPaywallState(..);
    }

    private static final PaywallValidationError validate(PaywallData$LocalizedConfiguration p0) {
        OfferingToStateMapperKt.validateVariables(p0);
        if (if-eqz(OfferingToStateMapperKt.validateVariables(..))) goto L_7;
        return OfferingToStateMapperKt.validateVariables(..);
      L_7:
        OfferingToStateMapperKt.validateIcons(p0);
        if (if-eqz(OfferingToStateMapperKt.validateIcons(..))) goto L_e;
        return OfferingToStateMapperKt.validateIcons(..);
      L_e:
        return 0;
    }

    public static final PaywallValidationResult$Legacy validate(PaywallData p0, fl0 p1, ResourceProvider p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        OfferingToStateMapperKt.validate(p0);
        Result.b(OfferingToStateMapperKt.validate(..));
        if (if-nez(Result.b(..))) goto L_20;
        new PaywallValidationResult$Legacy(p0, OfferingToStateMapperKt.validate(..), 0, 4, 0);
        return new PaywallValidationResult$Legacy(..);
      L_20:
        p0.getConfig();
        PaywallData.getConfig(..).getPackageIds();
        PaywallDataExtensionsKt.createDefaultForIdentifiers(PaywallData.Companion, PaywallData$Configuration.getPackageIds(..), p1, p2);
        PaywallDataExtensionsKt.getDefaultTemplate(PaywallData.Companion);
        new PaywallValidationResult$Legacy(PaywallDataExtensionsKt.createDefaultForIdentifiers(..), PaywallDataExtensionsKt.getDefaultTemplate(..), Result.b(..));
        return new PaywallValidationResult$Legacy(..);
    }

    private static final Object validate(PaywallData p0) {
        OfferingToStateMapperKt.validateTemplate(p0);
        if (if-nez(OfferingToStateMapperKt.validateTemplate(..))) goto L_16;
        p0.getTemplateName();
        new PaywallValidationError$InvalidTemplate(PaywallData.getTemplateName(..));
        b.a(new PaywallValidationError$InvalidTemplate(..));
        return b.a(..);
      L_16:
        PaywallTemplate.getConfigurationType();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_106;
        if (if-eq(Enum.ordinal(..), 2)) goto L_106;
        if (if-eq(Enum.ordinal(..), 3)) goto L_2d;
      L_2d:
        b.a(..).getConfig();
        PaywallData.getConfig(..).getTiers();
        if (if-nez(PaywallData$Configuration.getTiers(..))) goto L_39;
      L_39:
        EmptyList.d.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_48;
        b.a(PaywallValidationError$MissingTiers.INSTANCE);
        return b.a(..);
      L_48:
        ok0.p(EmptyList.d, 10);
        new ArrayList(ok0.p(..));
        EmptyList.d.iterator();
      L_57:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6b;
        Iterable.iterator(..).next();
        Iterator.next(..).getId();
        new ArrayList(..).add(PaywallData$Configuration$Tier.getId(..));
      L_6b:
        CollectionsKt.q0(new ArrayList(..));
        b.a(..).getConfig();
        PaywallData.getConfig(..).getColorsByTier();
        if (if-eqz(PaywallData$Configuration.getColorsByTier(..))) goto L_7f;
        Map.keySet();
      L_7f:
      L_80:
        OfferingToStateMapperKt.getMissingElements(CollectionsKt.q0(..), 0);
        if (if-eqz(OfferingToStateMapperKt.getMissingElements(..))) goto L_92;
        new PaywallValidationError$MissingTierConfigurations(OfferingToStateMapperKt.getMissingElements(..));
        b.a(new PaywallValidationError$MissingTierConfigurations(..));
        return b.a(..);
      L_92:
        b.a(..).getConfig();
        PaywallData.getConfig(..).getImagesByTier();
        if (if-eqz(PaywallData$Configuration.getImagesByTier(..))) goto L_a0;
        Map.keySet();
      L_a0:
        OfferingToStateMapperKt.getMissingElements(CollectionsKt.q0(..), Map.keySet(..));
        if (if-eqz(OfferingToStateMapperKt.getMissingElements(..))) goto L_bf;
        CollectionsKt.S(OfferingToStateMapperKt.getMissingElements(..), ",", 0, 0, 0, 62);
        "Missing images for tier(s): ".concat(CollectionsKt.S(..));
        Logger.INSTANCE.w(String.concat(..));
      L_bf:
        b.a(..).getTieredLocalizedConfiguration();
        e.keySet();
        OfferingToStateMapperKt.getMissingElements(CollectionsKt.q0(..), Map.keySet(..));
        if (if-eqz(OfferingToStateMapperKt.getMissingElements(..))) goto L_dd;
        new PaywallValidationError$MissingTierConfigurations(OfferingToStateMapperKt.getMissingElements(..));
        b.a(new PaywallValidationError$MissingTierConfigurations(..));
        return b.a(..);
      L_dd:
        b.a(..).entrySet();
        Map.entrySet(..).iterator();
      L_e7:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_11b;
        Iterable.iterator(..).next();
        Iterator.next(..).getValue();
        OfferingToStateMapperKt.validate(Map$Entry.getValue(..));
        if (if-eqz(OfferingToStateMapperKt.validate(..))) goto L_e7;
        b.a(OfferingToStateMapperKt.validate(..));
        return b.a(..);
      L_106:
        b.a(..).getLocalizedConfiguration();
        OfferingToStateMapperKt.validate(e);
        if (if-eqz(OfferingToStateMapperKt.validate(..))) goto L_11b;
        b.a(OfferingToStateMapperKt.validate(..));
        return b.a(..);
      L_11b:
        return Result.e;
    }

    private static final PaywallValidationError$InvalidIcons validateIcons(PaywallData$LocalizedConfiguration p0) {
        p0.getFeatures();
        new ArrayList();
        Iterable.iterator();
      L_d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_23;
        Iterable.iterator(..).next();
        OfferingToStateMapperKt.validateIcons$validateIcon(Iterator.next(..));
        if (if-eqz(OfferingToStateMapperKt.validateIcons$validateIcon(..))) goto L_d;
        new ArrayList(..).add(OfferingToStateMapperKt.validateIcons$validateIcon(..));
      L_23:
        CollectionsKt.q0(new ArrayList(..));
        CollectionsKt.q0(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_36;
        new PaywallValidationError$InvalidIcons(CollectionsKt.q0(..));
        return new PaywallValidationError$InvalidIcons(..);
      L_36:
        return 0;
    }

    private static final String validateIcons$validateIcon(PaywallData$LocalizedConfiguration$Feature p0) {
        p0.getIconID();
        if (if-eqz(PaywallData$LocalizedConfiguration$Feature.getIconID(..))) goto L_10;
        PaywallIconName.Companion.fromValue(PaywallData$LocalizedConfiguration$Feature.getIconID(..));
        if (if-nez(PaywallIconName$Companion.fromValue(..))) goto L_10;
        return PaywallData$LocalizedConfiguration$Feature.getIconID(..);
      L_10:
        return 0;
    }

    public static final Result validatePaywallComponentsDataOrNull(Offering p0, ResourceProvider p1) {
        p0.getClass();
        p1.getClass();
        p0.getPaywallComponents();
        if (if-nez(Offering.getPaywallComponents(..))) goto L_10;
        return 0;
      L_10:
        Offering.getPaywallComponents(..).getData-d1pmJ48();
        Result.b(Offering$PaywallComponents.getData-d1pmJ48(..));
        if (if-nez(Result.b(..))) goto L_5d8;
        OfferingToStateMapperKt.getDefaultLocalization(Offering$PaywallComponents.getData-d1pmJ48(..));
        PaywallComponentsData.getDefaultLocaleIdentifier-uqtKvyA();
        new PaywallValidationError$AllLocalizationsMissing(PaywallComponentsData.getDefaultLocaleIdentifier-uqtKvyA(..), 0);
        ResultKt.errorIfNull(OfferingToStateMapperKt.getDefaultLocalization(..), new PaywallValidationError$AllLocalizationsMissing(..));
        if (if-eqz(new PaywallValidationError$AllLocalizationsMissing(..))) goto L_33;
      L_33:
        if (if-eqz(new PaywallValidationError$AllLocalizationsMissing(..))) goto L_5d4;
        ResultKt.errorIfNull(..).getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), new PaywallValidationError$AllLocalizationsMissing(..));
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_4b:
        if (if-eqz(new Result$Error(..))) goto L_5be;
        new Result$Error(..).getValue();
        PaywallComponentsData.getDefaultLocaleIdentifier-uqtKvyA();
        LocaleId.box-impl(PaywallComponentsData.getDefaultLocaleIdentifier-uqtKvyA(..));
        new Pair(LocaleId.box-impl(..), Result$Success.getValue(..));
        PaywallComponentsData.getComponentsLocalizations();
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), PaywallComponentsData.getComponentsLocalizations(..));
        NonEmptyMap.access$getAll$p(NonEmptyMapKt.nonEmptyMapOf(..));
        NonEmptyMap.access$getAll$p(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        NonEmptyMap.access$getAll$p(..).entrySet();
        Map.entrySet(..).iterator();
      L_87:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_d9;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).unbox-impl();
        Iterator.next(..).getValue();
        NonEmptyMapKt.toNonEmptyMapOrNull(Map$Entry.getValue(..));
        new PaywallValidationError$AllLocalizationsMissing(LocaleId.unbox-impl(..), 0);
        ResultKt.errorIfNull(NonEmptyMapKt.toNonEmptyMapOrNull(..), new PaywallValidationError$AllLocalizationsMissing(..));
        if (if-eqz(LocaleId.unbox-impl(..))) goto L_b9;
      L_b9:
        if (if-eqz(LocaleId.unbox-impl(..))) goto L_d5;
        ResultKt.errorIfNull(..).getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), LocaleId.unbox-impl(..));
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_d1:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), new Result$Error(..));
      L_d5:
        ra0.d();
        return 0;
      L_d9:
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        c.d(new LinkedHashMap(..), Map$Entry.getKey(..));
        new Pair(Map$Entry.getKey(..), c.d(..));
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), new LinkedHashMap(..));
        new LinkedHashMap();
        new ArrayList();
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getValue();
        if (if-eqz(Map$Entry.getKey(..))) goto L_11d;
        Map$Entry.getValue(..).getValue();
        new Result$Success(Result$Success.getValue(..));
      L_11d:
        if (if-eqz(new Result$Success(..))) goto L_5ba;
      L_121:
        if (if-eqz(new Result$Success(..))) goto L_13e;
        new Result$Success(..).getValue();
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        new Pair(Map$Entry.getKey(..), Result$Success.getValue(..));
        new Result$Success(new Pair(..));
      L_13e:
        if (if-eqz(Map$Entry.getKey(..))) goto L_5b6;
      L_142:
        if (if-nez(Map$Entry.getKey(..))) goto L_156;
        if (if-eqz(Map$Entry.getKey(..))) goto L_156;
        new Result$Success(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_156:
        NonEmptyMapKt.nonEmptyMapOf(..).entrySet();
        Map.entrySet(..).iterator();
      L_15e:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1a8;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        if (if-eqz(v12)) goto L_198;
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_15e;
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        Intrinsics.c(Map$Entry.getKey(..), Map$Entry.getKey(..));
        if (if-nez(Intrinsics.c(..))) goto L_15e;
        Map$Entry.getValue(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Result$Success.getValue(..));
      L_198:
        if (if-eqz(Map$Entry.getKey(..))) goto L_15e;
        Result$Success.getValue(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_1a8:
        NonEmptyListKt.toNonEmptyListOrNull(new ArrayList(..));
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_1b4;
        new Result$Error(NonEmptyListKt.toNonEmptyListOrNull(..));
      L_1b4:
        ResultKt.getOrThrow(new Result$Success(..));
        NonEmptyMapKt.nonEmptyMapOf(ResultKt.getOrThrow(..), new Result$Error(..));
        new Result$Success(NonEmptyMapKt.nonEmptyMapOf(..));
      L_1c4:
        if (if-eqz(new Result$Success(..))) goto L_5a0;
        new Result$Success(..).getValue();
        OfferingToStateMapperKt.getDefaultVariableLocalization(Offering.getPaywallComponents(..));
        PaywallComponentsData.getDefaultLocaleIdentifier-uqtKvyA();
        new PaywallValidationError$AllVariableLocalizationsMissing(PaywallComponentsData.getDefaultLocaleIdentifier-uqtKvyA(..), 0);
        ResultKt.errorIfNull(OfferingToStateMapperKt.getDefaultVariableLocalization(..), new PaywallValidationError$AllVariableLocalizationsMissing(..));
        if (if-eqz(new PaywallValidationError$AllVariableLocalizationsMissing(..))) goto L_1e7;
      L_1e7:
        if (if-eqz(new PaywallValidationError$AllVariableLocalizationsMissing(..))) goto L_59c;
        ResultKt.errorIfNull(..).getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), new PaywallValidationError$AllVariableLocalizationsMissing(..));
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_1ff:
        if (if-eqz(new Result$Error(..))) goto L_586;
        new Result$Error(..).getValue();
        PaywallComponentsData.getDefaultLocaleIdentifier-uqtKvyA();
        LocaleId.box-impl(PaywallComponentsData.getDefaultLocaleIdentifier-uqtKvyA(..));
        new Pair(LocaleId.box-impl(..), Result$Success.getValue(..));
        Offering.getPaywallComponents(..).getUiConfig();
        UiConfig.getLocalizations();
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), UiConfig.getLocalizations(..));
        NonEmptyMap.access$getAll$p(NonEmptyMapKt.nonEmptyMapOf(..));
        NonEmptyMap.access$getAll$p(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        NonEmptyMap.access$getAll$p(..).entrySet();
        Map.entrySet(..).iterator();
      L_23f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_291;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).unbox-impl();
        Iterator.next(..).getValue();
        NonEmptyMapKt.toNonEmptyMapOrNull(Map$Entry.getValue(..));
        new PaywallValidationError$AllLocalizationsMissing(LocaleId.unbox-impl(..), 0);
        ResultKt.errorIfNull(NonEmptyMapKt.toNonEmptyMapOrNull(..), new PaywallValidationError$AllLocalizationsMissing(..));
        if (if-eqz(LocaleId.unbox-impl(..))) goto L_271;
      L_271:
        if (if-eqz(LocaleId.unbox-impl(..))) goto L_28d;
        ResultKt.errorIfNull(..).getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), LocaleId.unbox-impl(..));
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_289:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), new Result$Error(..));
      L_28d:
        ra0.d();
        return 0;
      L_291:
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        c.d(new LinkedHashMap(..), Map$Entry.getKey(..));
        new Pair(Map$Entry.getKey(..), c.d(..));
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), new LinkedHashMap(..));
        new LinkedHashMap();
        new ArrayList();
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getValue();
        if (if-eqz(Map$Entry.getKey(..))) goto L_2d5;
        Map$Entry.getValue(..).getValue();
        new Result$Success(Result$Success.getValue(..));
      L_2d5:
        if (if-eqz(new Result$Success(..))) goto L_582;
      L_2d9:
        if (if-eqz(new Result$Success(..))) goto L_2f6;
        new Result$Success(..).getValue();
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        new Pair(Map$Entry.getKey(..), Result$Success.getValue(..));
        new Result$Success(new Pair(..));
      L_2f6:
        if (if-eqz(Map$Entry.getKey(..))) goto L_57e;
      L_2fa:
        if (if-nez(Map$Entry.getKey(..))) goto L_30e;
        if (if-eqz(Map$Entry.getKey(..))) goto L_30e;
        new Result$Success(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_30e:
        NonEmptyMapKt.nonEmptyMapOf(..).entrySet();
        Map.entrySet(..).iterator();
      L_316:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_360;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        if (if-eqz(v13)) goto L_350;
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_316;
        NonEmptyMapKt.nonEmptyMapOf(..).getEntry();
        NonEmptyMap.getEntry(..).getKey();
        Intrinsics.c(Map$Entry.getKey(..), Map$Entry.getKey(..));
        if (if-nez(Intrinsics.c(..))) goto L_316;
        Map$Entry.getValue(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Result$Success.getValue(..));
      L_350:
        if (if-eqz(Map$Entry.getKey(..))) goto L_316;
        Result$Success.getValue(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_360:
        NonEmptyListKt.toNonEmptyListOrNull(new ArrayList(..));
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_36c;
        new Result$Error(NonEmptyListKt.toNonEmptyListOrNull(..));
      L_36c:
        ResultKt.getOrThrow(new Result$Success(..));
        NonEmptyMapKt.nonEmptyMapOf(ResultKt.getOrThrow(..), new Result$Error(..));
        new Result$Success(NonEmptyMapKt.nonEmptyMapOf(..));
      L_37c:
        if (if-eqz(new Result$Success(..))) goto L_568;
        new Result$Success(..).getValue();
        Offering.getPaywallComponents(..).getUiConfig();
        UiConfig.getApp();
        UiConfig.getApp(..).getColors();
        Offering.getPaywallComponents(..).getUiConfig();
        UiConfig.getApp();
        UiConfig.getApp(..).getFonts();
        FontSpecKt.determineFontSpecs(UiConfig$AppConfig.getFonts(..), p1);
        PaywallComponentsData.getComponentsConfig();
        ComponentsConfig.getBase();
        OfferingToStateMapperKt.containsUnsupportedCondition(ComponentsConfig.getBase(..));
        if (if-eqz(OfferingToStateMapperKt.containsUnsupportedCondition(..))) goto L_3ba;
        Logger.INSTANCE.w("Unsupported paywall rule encountered. Rendering paywall without conditional overrides.");
      L_3ba:
        new StyleFactory(Result$Success.getValue(..), UiConfig$AppConfig.getColors(..), FontSpecKt.determineFontSpecs(..), Result$Success.getValue(..), p0, OfferingToStateMapperKt.containsUnsupportedCondition(..));
        ComponentsConfig.getBase(..).getStack();
        ComponentsConfig.getBase(..).getHeader();
        if (if-nez(PaywallComponentsConfig.getHeader(..))) goto L_3cf;
      L_3cf:
      L_3d0:
        ComponentsConfig.getBase(..).getStickyFooter();
        if (if-nez(PaywallComponentsConfig.getStickyFooter(..))) goto L_3d8;
      L_3d8:
      L_3d9:
        new StyleFactory.create(PaywallComponentsConfig.getStack(..), 0, 0, 1);
        ComponentsConfig.getBase(..).getHeader();
        if (if-eqz(PaywallComponentsConfig.getHeader(..))) goto L_3f2;
        StyleFactory.create$default(new StyleFactory, PaywallComponentsConfig.getHeader(..), 0, 0, 1, 6, 0);
      L_3f2:
      L_3f3:
        ResultKt.orSuccessfullyNull(0);
        ComponentsConfig.getBase(..).getStickyFooter();
        if (if-eqz(PaywallComponentsConfig.getStickyFooter(..))) goto L_40c;
        StyleFactory.create$default(new StyleFactory, PaywallComponentsConfig.getStickyFooter(..), 0, 1, 1, 2, 0);
      L_40c:
      L_40d:
        ResultKt.orSuccessfullyNull(0);
        ComponentsConfig.getBase(..).getBackground();
        BackgroundStyleKt.toBackgroundStyles(PaywallComponentsConfig.getBackground(..), UiConfig$AppConfig.getColors(..));
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_444;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_444:
        StyleFactory.create(..).getClass();
        StyleFactory.create(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        Object.getClass();
        Result$Success.getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        Result$Success.getValue(..).getComponentStyle();
        if (if-eqz(Result$Success.getValue(..))) goto L_48a;
        Result$Success.getValue(..).getComponentStyle();
      L_48a:
      L_48b:
        if (if-eqz(Result$Success.getValue(..))) goto L_493;
        Result$Success.getValue(..).getComponentStyle();
      L_493:
      L_494:
        if (if-eqz(StyleFactory$StyleResult.getComponentStyle(..))) goto L_49c;
      L_49c:
      L_49d:
        if (if-eqz(0)) goto L_4f6;
        0.getSize();
        StackComponentStyle.getSize(..).getHeight();
        if (if-eqz(Size.getHeight(..))) goto L_4ae;
      L_4ae:
      L_4b0:
        if (if-eqz(0)) goto L_4f6;
        new Size(SizeConstraint$Fill.INSTANCE, SizeConstraint$Fill.INSTANCE);
        StackComponentStyle.copy-h6c5tkY$default(0, 0, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        if (if-eqz(StackComponentStyle.copy-h6c5tkY$default(..))) goto L_4f6;
      L_4f6:
      L_4f7:
        Result$Success.getValue(..).keySet();
        PaywallComponentsData.getZeroDecimalPlaceCountries();
        CollectionsKt.q0(PaywallComponentsData.getZeroDecimalPlaceCountries(..));
        Offering.getPaywallComponents(..).getUiConfig();
        UiConfig.getVariableConfig();
        new VariableDataProvider(new Result$Error(..), 0, 2, 0);
        Result$Success.getValue(..).getAvailablePackages();
        if (if-eqz(Result$Success.getValue(..))) goto L_521;
        Result$Success.getValue(..).getAvailablePackages();
      L_521:
      L_522:
        PaywallState$Loaded$Components$AvailablePackages.merge(0);
        if (if-eqz(Result$Success.getValue(..))) goto L_52d;
        Result$Success.getValue(..).getAvailablePackages();
      L_52d:
      L_52e:
        PaywallState$Loaded$Components$AvailablePackages.merge(0);
        Result$Success.getValue(..).getDefaultTabIndex();
        if (if-nez(StyleFactory$StyleResult.getDefaultTabIndex(..))) goto L_54b;
        if (if-eqz(Result$Success.getValue(..))) goto L_53f;
        Result$Success.getValue(..).getDefaultTabIndex();
      L_53f:
      L_540:
        if (if-nez(0)) goto L_54b;
        if (if-eqz(Result$Success.getValue(..))) goto L_548;
        Result$Success.getValue(..).getDefaultTabIndex();
      L_548:
      L_54b:
      L_54d:
        Result$Success.getValue(..).getHeroImageDetected();
        PaywallComponentsData.getStateDeclarations();
        if (if-nez(PaywallComponentsData.getStateDeclarations(..))) goto L_55b;
        c.c();
      L_55b:
        new PaywallValidationResult$Components(StyleFactory$StyleResult.getComponentStyle(..), 0, 0, Result$Success.getValue(..), NonEmptyMap.keySet(..), CollectionsKt.q0(..), UiConfig.getVariableConfig(..), new VariableDataProvider(..), PaywallState$Loaded$Components$AvailablePackages.merge(..), 0, StyleFactory$StyleResult.getHeroImageDetected(..), c.c(..));
        new Result$Success(new PaywallValidationResult$Components(..));
        return new Result$Success(..);
      L_568:
        if (if-eqz(new Result$Success(..))) goto L_57a;
        Result$Success.getValue(..).getValue();
        new Result$Error(Result$Error.getValue(..));
        return new Result$Error(..);
      L_57a:
        ra0.d();
        return StyleFactory$StyleResult.getDefaultTabIndex(..);
      L_57e:
        ra0.d();
        return StyleFactory$StyleResult.getDefaultTabIndex(..);
      L_582:
        ra0.d();
        return StyleFactory$StyleResult.getDefaultTabIndex(..);
      L_586:
        if (if-eqz(Result$Error.getValue(..))) goto L_598;
        0.getValue();
        new Result$Error(Result$Error.getValue(..));
        return new Result$Error(..);
      L_598:
        ra0.d();
        return StyleFactory$StyleResult.getDefaultTabIndex(..);
      L_59c:
        ra0.d();
        return StyleFactory$StyleResult.getDefaultTabIndex(..);
      L_5a0:
        if (if-eqz(Result$Error.getValue(..))) goto L_5b2;
        Result$Success.getValue(..).getValue();
        new Result$Error(Result$Error.getValue(..));
        return new Result$Error(..);
      L_5b2:
        ra0.d();
        return StyleFactory$StyleResult.getDefaultTabIndex(..);
      L_5b6:
        ra0.d();
        return StyleFactory$StyleResult.getDefaultTabIndex(..);
      L_5ba:
        ra0.d();
        return StyleFactory$StyleResult.getDefaultTabIndex(..);
      L_5be:
        if (if-eqz(Result$Error.getValue(..))) goto L_5d0;
        0.getValue();
        new Result$Error(Result$Error.getValue(..));
        return new Result$Error(..);
      L_5d0:
        ra0.d();
        return StyleFactory$StyleResult.getDefaultTabIndex(..);
      L_5d4:
        ra0.d();
        return StyleFactory$StyleResult.getDefaultTabIndex(..);
      L_5d8:
        Logger.INSTANCE.e("Error deserializing paywall components data. Falling back to default paywall.", 0);
        return StyleFactory$StyleResult.getDefaultTabIndex(..);
    }

    private static final PaywallTemplate validateTemplate(PaywallData p0) {
        p0.getTemplateName();
        PaywallTemplate.Companion.fromId(PaywallData.getTemplateName(..));
        return PaywallTemplate$Companion.fromId(..);
    }

    private static final PaywallValidationError$InvalidVariables validateVariables(PaywallData$LocalizedConfiguration p0) {
        p0.getTitle();
        OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(PaywallData$LocalizedConfiguration.getTitle(..));
        p0.getSubtitle();
        OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(PaywallData$LocalizedConfiguration.getSubtitle(..));
        oj5.h(OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(..), OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(..));
        p0.getCallToAction();
        OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(PaywallData$LocalizedConfiguration.getCallToAction(..));
        oj5.h(oj5.h(..), OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(..));
        p0.getCallToActionWithIntroOffer();
        OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(PaywallData$LocalizedConfiguration.getCallToActionWithIntroOffer(..));
        oj5.h(oj5.h(..), OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(..));
        p0.getOfferDetails();
        OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(PaywallData$LocalizedConfiguration.getOfferDetails(..));
        oj5.h(oj5.h(..), OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(..));
        p0.getOfferDetailsWithIntroOffer();
        OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(PaywallData$LocalizedConfiguration.getOfferDetailsWithIntroOffer(..));
        oj5.h(oj5.h(..), OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(..));
        p0.getOfferName();
        OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(PaywallData$LocalizedConfiguration.getOfferName(..));
        oj5.h(oj5.h(..), OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(..));
        p0.getFeatures();
        new ArrayList();
        Iterable.iterator();
      L_69:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8f;
        Iterable.iterator(..).next();
        Iterator.next(..).getTitle();
        OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(PaywallData$LocalizedConfiguration$Feature.getTitle(..));
        Iterator.next(..).getContent();
        OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(PaywallData$LocalizedConfiguration$Feature.getContent(..));
        oj5.h(OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(..), OfferingToStateMapperKt.validateVariables$validateVariablesInProperty(..));
        sk0.t(oj5.h(..), new ArrayList(..));
      L_8f:
        oj5.h(oj5.h(..), new ArrayList(..));
        oj5.h(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_9f;
        new PaywallValidationError$InvalidVariables(oj5.h(..));
        return new PaywallValidationError$InvalidVariables(..);
      L_9f:
        return 0;
    }

    private static final Set validateVariables$validateVariablesInProperty(String p0) {
        if (if-eqz(p0)) goto L_c;
        VariableProcessor.INSTANCE.validateVariables(p0);
        if (if-nez(VariableProcessor.validateVariables(..))) goto L_b;
      L_b:
        return VariableProcessor.validateVariables(..);
      L_c:
        return EmptySet.d;
    }

    public static final PaywallValidationResult validatedPaywall(Offering p0, fl0 p1, ResourceProvider p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        OfferingToStateMapperKt.validatePaywallComponentsDataOrNull(p0, p2);
        if (if-eqz(OfferingToStateMapperKt.validatePaywallComponentsDataOrNull(..))) goto L_35;
        if (if-eqz(v1)) goto L_1c;
        Result$Success.getValue();
      L_1c:
        if (if-eqz(v1)) goto L_30;
        Result$Success.getValue(..).getValue();
        OfferingToStateMapperKt.fallbackPaywall(p0, p1, p2, Result$Error.getValue(..));
      L_2c:
        if (if-nez(OfferingToStateMapperKt.fallbackPaywall(..))) goto L_2f;
      L_2f:
        return OfferingToStateMapperKt.fallbackPaywall(..);
      L_30:
        ra0.d();
        return 0;
      L_35:
        0.getPaywall();
        if (if-eqz(Offering.getPaywall(..))) goto L_40;
        OfferingToStateMapperKt.validate(Offering.getPaywall(..), p1, p2);
        return OfferingToStateMapperKt.validate(..);
      L_40:
        OfferingToStateMapperKt.fallbackPaywall(OfferingToStateMapperKt.validate(..), p1, p2, PaywallValidationError$MissingPaywall.INSTANCE);
        return OfferingToStateMapperKt.fallbackPaywall(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallComponentInteractionFactoriesKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallComponentInteractionFactoriesKt {
    public static final PaywallComponentInteractionData paywallCarouselPageChange(CarouselPageChangeInteraction p0) {
        p0.getClass();
        p0.getComponentName();
        p0.getDestinationPageIndex();
        String.valueOf(CarouselPageChangeInteraction.getDestinationPageIndex(..));
        p0.getOriginPageIndex();
        Integer.valueOf(CarouselPageChangeInteraction.getOriginPageIndex(..));
        p0.getDestinationPageIndex();
        Integer.valueOf(CarouselPageChangeInteraction.getDestinationPageIndex(..));
        p0.getOriginContextName();
        p0.getDestinationContextName();
        p0.getDefaultPageIndex();
        Integer.valueOf(CarouselPageChangeInteraction.getDefaultPageIndex(..));
        new PaywallComponentInteractionData(PaywallComponentType.CAROUSEL, CarouselPageChangeInteraction.getComponentName(..), String.valueOf(..), 0, Integer.valueOf(..), Integer.valueOf(..), CarouselPageChangeInteraction.getOriginContextName(..), CarouselPageChangeInteraction.getDestinationContextName(..), Integer.valueOf(..), 0, 0, 0, 0, 0, 0);
        return new PaywallComponentInteractionData(..);
    }

    public static final PaywallComponentInteractionData paywallPackageRowSelection(String p0, Package p1, Package p2, Package p3) {
        p1.getClass();
        p1.getIdentifier();
        if (if-eqz(p2)) goto L_14;
        p2.getIdentifier();
      L_14:
      L_15:
        p1.getIdentifier();
        if (if-eqz(p3)) goto L_21;
        p3.getIdentifier();
      L_21:
      L_22:
        if (if-eqz(p2)) goto L_30;
        p2.getProduct();
        if (if-eqz(Package.getProduct(..))) goto L_30;
        PaywallProductIdentifierKt.paywallProductIdentifier(Package.getProduct(..));
      L_30:
      L_31:
        p1.getProduct();
        PaywallProductIdentifierKt.paywallProductIdentifier(Package.getProduct(..));
        if (if-eqz(p3)) goto L_45;
        p3.getProduct();
        if (if-eqz(Package.getProduct(..))) goto L_45;
        PaywallProductIdentifierKt.paywallProductIdentifier(Package.getProduct(..));
      L_45:
        new PaywallComponentInteractionData(PaywallComponentType.PACKAGE, p0, Package.getIdentifier(..), 0, 0, 0, 0, 0, 0, 0, Package.getIdentifier(..), 0, 0, PaywallProductIdentifierKt.paywallProductIdentifier(..), PaywallProductIdentifierKt.paywallProductIdentifier(..));
        return new PaywallComponentInteractionData(..);
    }

    public static PaywallComponentInteractionData paywallPackageRowSelection$default(String p0, Package p1, Package p2, Package p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        PaywallComponentInteractionFactoriesKt.paywallPackageRowSelection(0, p1, p2, p3);
        return PaywallComponentInteractionFactoriesKt.paywallPackageRowSelection(..);
    }

    public static final PaywallComponentInteractionData paywallPackageSelectionSheetClose(String p0, Package p1, Package p2) {
        if (if-eqz(p1)) goto L_e;
        p1.getIdentifier();
      L_e:
      L_10:
        if (if-eqz(p2)) goto L_19;
        p2.getIdentifier();
      L_19:
      L_1b:
        if (if-eqz(p1)) goto L_2a;
        p1.getProduct();
        if (if-eqz(Package.getProduct(..))) goto L_2a;
        PaywallProductIdentifierKt.paywallProductIdentifier(Package.getProduct(..));
      L_2a:
      L_2c:
        if (if-eqz(p2)) goto L_38;
        p2.getProduct();
        if (if-eqz(Package.getProduct(..))) goto L_38;
        PaywallProductIdentifierKt.paywallProductIdentifier(Package.getProduct(..));
      L_38:
        new PaywallComponentInteractionData(PaywallComponentType.PACKAGE_SELECTION_SHEET, p0, "close", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        return new PaywallComponentInteractionData(..);
    }

    public static final PaywallComponentInteractionData paywallPackageSelectionSheetOpen(String p0, Package p1) {
        if (if-eqz(p1)) goto L_e;
        p1.getIdentifier();
      L_e:
      L_10:
        if (if-eqz(p1)) goto L_1c;
        p1.getProduct();
        if (if-eqz(Package.getProduct(..))) goto L_1c;
        PaywallProductIdentifierKt.paywallProductIdentifier(Package.getProduct(..));
      L_1c:
        new PaywallComponentInteractionData(PaywallComponentType.PACKAGE_SELECTION_SHEET, p0, "open", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        return new PaywallComponentInteractionData(..);
    }

    public static final PaywallComponentInteractionData paywallPurchaseButtonAction(String p0, String p1, String p2, String p3, String p4) {
        p1.getClass();
        new PaywallComponentInteractionData(PaywallComponentType.PURCHASE_BUTTON, p0, p1, p2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        return new PaywallComponentInteractionData(..);
    }

    public static final PaywallComponentInteractionData paywallTabControlButtonSelection(String p0, String p1, Integer p2, Integer p3, String p4, String p5, Integer p6) {
        p1.getClass();
        new PaywallComponentInteractionData(PaywallComponentType.TAB, p0, p1, 0, p2, p3, p4, p5, p6, 0, 0, 0, 0, 0, 0);
        return new PaywallComponentInteractionData(..);
    }

    public static final PaywallComponentInteractionData paywallTierSelection(String p0, String p1, Package p2, Package p3) {
        p0.getClass();
        if (if-eqz(p2)) goto L_10;
        p2.getIdentifier();
      L_10:
      L_11:
        if (if-eqz(p3)) goto L_19;
        p3.getIdentifier();
      L_19:
      L_1a:
        if (if-eqz(p2)) goto L_28;
        p2.getProduct();
        if (if-eqz(Package.getProduct(..))) goto L_28;
        PaywallProductIdentifierKt.paywallProductIdentifier(Package.getProduct(..));
      L_28:
      L_29:
        if (if-eqz(p3)) goto L_35;
        p3.getProduct();
        if (if-eqz(Package.getProduct(..))) goto L_35;
        PaywallProductIdentifierKt.paywallProductIdentifier(Package.getProduct(..));
      L_35:
        new PaywallComponentInteractionData(PaywallComponentType.TAB, p1, p0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, PaywallProductIdentifierKt.paywallProductIdentifier(..), 0);
        return new PaywallComponentInteractionData(..);
    }

    public static PaywallComponentInteractionData paywallTierSelection$default(String p0, String p1, Package p2, Package p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        PaywallComponentInteractionFactoriesKt.paywallTierSelection(p0, 0, p2, p3);
        return PaywallComponentInteractionFactoriesKt.paywallTierSelection(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallComponentInteractionTracker
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public abstract class PaywallComponentInteractionTracker {
    public abstract void track(PaywallComponentInteractionData p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallLegacyComponentInteraction
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallLegacyComponentInteraction {
    public static final int $stable = 0;
    public static final String ALL_PLANS_BUTTON_NAME = "all_plans_button";
    public static final PaywallLegacyComponentInteraction INSTANCE = null;
    public static final String PRIVACY_LINK_NAME = "privacy_link";
    public static final String PURCHASE_BUTTON_NAME = "purchase_button";
    public static final String RESTORE_BUTTON_NAME = "restore_button";
    public static final String TERMS_LINK_NAME = "terms_link";
    public static final String TIER_SELECTOR_NAME = "tier_selector";

    static <clinit>() {
        new PaywallLegacyComponentInteraction();
        INSTANCE = new PaywallLegacyComponentInteraction(..);
        return;
    }

    private PaywallLegacyComponentInteraction() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallProductIdentifierKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallProductIdentifierKt {
    public static final String paywallProductIdentifier(StoreProduct p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_e;
        p0.getProductId();
        return GoogleStoreProduct.getProductId(..);
      L_e:
        GoogleStoreProduct.getProductId(..).getId();
        return StoreProduct.getId(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallResourceProvider
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallResourceProvider {
    public static final int $stable = 8;
    private final String applicationName;
    private final String packageName;
    private final Resources resources;

    public PaywallResourceProvider(Context p0) {
        p0.getClass();
        p0.getApplicationContext();
        Context.getApplicationContext(..).getClass();
        PaywallResourceProviderKt.access$applicationName(Context.getApplicationContext(..));
        p0.getPackageName();
        Context.getPackageName(..).getClass();
        p0.getResources();
        Context.getResources(..).getClass();
        new PaywallResourceProvider(PaywallResourceProviderKt.access$applicationName(..), Context.getPackageName(..), Context.getResources(..));
        return;
    }

    public PaywallResourceProvider(String p0, String p1, Resources p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        applicationName = p0;
        packageName = p1;
        resources = p2;
        return;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public Map getAssetFontPaths(List p0) {
        p0.getClass();
        ResourceProvider.Companion.getASSETS_FONTS_DIRS();
        ok0.p(ResourceProvider$Companion.getASSETS_FONTS_DIRS(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_1a;
      L_1a:
        new LinkedHashMap(16);
        Iterable.iterator();
      L_21:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3c;
        Iterable.iterator(..).next();
        resources.getAssets();
        Resources.getAssets(..).list(Iterator.next(..));
        new LinkedHashMap(..).put(Iterator.next(..), AssetManager.list(..));
      L_3c:
        new ArrayList();
        p0.iterator();
      L_45:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_ab;
        Iterable.iterator(..).next();
        d.m(Iterator.next(..), ".ttf", 0);
        if (if-eqz(d.m(..))) goto L_5d;
      L_5d:
        Iterator.next(..).concat(Iterator.next(..));
      L_61:
        ResourceProvider.Companion.getASSETS_FONTS_DIRS();
        Iterable.iterator();
      L_6b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9d;
        Iterable.iterator(..).next();
        new LinkedHashMap(..).get(Iterator.next(..));
        if (if-eqz(LinkedHashMap.get(..))) goto L_99;
      L_81:
        if (if-ge(0, v8)) goto L_8f;
        Intrinsics.c(v10, String.concat(..));
        if (if-eqz(Intrinsics.c(..))) goto L_8c;
      L_8c:
      L_8f:
      L_90:
        if (if-eqz(0)) goto L_99;
        sx2.h(47, Iterator.next(..), 0);
      L_99:
      L_9a:
        if (if-eqz(0)) goto L_6b;
      L_9d:
      L_9e:
        if (if-eqz(0)) goto L_a5;
        new Pair(Iterator.next(..), 0);
      L_a5:
        if (if-eqz(new Pair(..))) goto L_45;
        new ArrayList(..).add(new Pair(..));
      L_ab:
        c.o(new ArrayList(..));
        c.o(..).isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_b6;
        return c.o(..);
      L_b6:
        return new Pair(..);
    }

    public AssetManager getAssetManager() {
        resources.getAssets();
        return Resources.getAssets(..);
    }

    public DownloadedFontFamily getCachedFontFamilyOrStartDownload(UiConfig$AppConfig$FontsConfig$FontInfo$Name p0) {
        p0.getClass();
        Purchases.Companion.isConfigured();
        if (if-eqz(Purchases$Companion.isConfigured(..))) goto L_14;
        Purchases.Companion.getSharedInstance();
        Purchases.getCachedFontFamilyOrStartDownload(p0);
        return Purchases.getCachedFontFamilyOrStartDownload(..);
      L_14:
        Logger.INSTANCE.e("getCachedFontFileOrStartDownload called before Purchases is configured. Returning null.");
        return 0;
    }

    public Locale getLocale() {
        resources.getConfiguration();
        Resources.getConfiguration(..).getLocales();
        Configuration.getLocales(..).get(0);
        LocaleList.get(..).getClass();
        return LocaleList.get(..);
    }

    public int getResourceIdentifier(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        resources.getIdentifier(p0, p1, packageName);
        return Resources.getIdentifier(..);
    }

    public String getString(int p0, Object[] p1) {
        p1.getClass();
        Arrays.copyOf(p1, v0);
        resources.getString(p0, Arrays.copyOf(..));
        Resources.getString(..).getClass();
        return Resources.getString(..);
    }

    public x02 getXmlFontFamily(int p0) {
        resources.getXml(p0);
        Resources.getXml(..).getClass();
        FontFamilyXmlParser.INSTANCE.parse(Resources.getXml(..));
        Resources.getXml(..).close();
        return FontFamilyXmlParser.parse(..);
        PaywallResourceProviderKt.access$getResourceEntryNameOrNull(resources, p0);
        new StringBuilder("Error parsing XML font family with resource ID ");
        if (if-nez(PaywallResourceProviderKt.access$getResourceEntryNameOrNull(..))) goto L_2d;
        Integer.valueOf(p0);
      L_2d:
        new StringBuilder(..).append(Integer.valueOf(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..), FontFamilyXmlParser.INSTANCE);
        Resources.getXml(..).close();
        return 0;
      L_3b:
        Resources.getXml(..).close();
        throw StringBuilder.toString(..);
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallResourceProviderKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallResourceProviderKt {
    public static final String access$applicationName(Context p0) {
        PaywallResourceProviderKt.applicationName(p0);
        return PaywallResourceProviderKt.applicationName(..);
    }

    public static final String access$getResourceEntryNameOrNull(Resources p0, int p1) {
        PaywallResourceProviderKt.getResourceEntryNameOrNull(p0, p1);
        return PaywallResourceProviderKt.getResourceEntryNameOrNull(..);
    }

    private static final String applicationName(Context p0) {
        p0.getApplicationInfo();
        p0.getPackageManager();
        Context.getApplicationInfo(..).loadLabel(Context.getPackageManager(..));
        PackageItemInfo.loadLabel(..).toString();
        return Object.toString(..);
    }

    private static final String getResourceEntryNameOrNull(Resources p0, int p1) {
        p0.getResourceEntryName(p1);
        return Resources.getResourceEntryName(..);
        return 0;
    }

    public static final ResourceProvider toResourceProvider(Context p0) {
        p0.getClass();
        new PaywallResourceProvider(p0);
        return new PaywallResourceProvider(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallValidationResult
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public abstract class PaywallValidationResult {
    public abstract NonEmptyList getErrors() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public abstract class PaywallWarning {
    public static final int $stable;
    public static final PaywallWarning$Companion Companion;

    static <clinit>() {
        new PaywallWarning$Companion(0);
        Companion = new PaywallWarning$Companion(..);
        return;
    }

    private PaywallWarning() {
        new Object();
        return;
    }

    public PaywallWarning(DefaultConstructorMarker p0) {
        new PaywallWarning();
        return;
    }

    public final String getBodyText() {
        if (if-eqz(v0)) goto L_1e;
        new StringBuilder("Your `");
        PaywallWarning$NoPaywall.getOfferingId();
        new StringBuilder(..).append(PaywallWarning$NoPaywall.getOfferingId(..));
        new StringBuilder(..).append("` offering has no configured paywalls. Set one up in the RevenueCat Dashboard to begin.");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_1e:
        if (if-eqz(new StringBuilder(..))) goto L_25;
        return "We could not detect any offerings. Set one up in the RevenueCat Dashboard to begin.";
      L_25:
        if (if-eqz(new StringBuilder(..))) goto L_48;
        PaywallWarning$NoProducts.getError();
        Throwable.getLocalizedMessage();
        if (if-nez(Throwable.getLocalizedMessage(..))) goto L_41;
        PaywallWarning$NoProducts.getError();
        Throwable.getMessage();
        if (if-nez(Throwable.getMessage(..))) goto L_41;
      L_41:
        "We could not fetch any products: ".concat("Unknown error");
        return String.concat(..);
      L_48:
        if (if-eqz("Unknown error")) goto L_4f;
        return "Your paywall is missing a localization. Add a localization in the RevenueCat Dashboard to begin.";
      L_4f:
        if (if-eqz("Unknown error")) goto L_56;
        return "Your paywall is missing any tiers. Add some tiers in the RevenueCat Dashboard to begin.";
      L_56:
        if (if-eqz("Unknown error")) goto L_74;
        new StringBuilder("The tier with ID: ");
        PaywallWarning$MissingTier.getTierId();
        new StringBuilder(..).append(PaywallWarning$MissingTier.getTierId(..));
        new StringBuilder(..).append(" is missing a localization. Add a localization in the RevenueCat Dashboard to begin.");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_74:
        if (if-eqz(new StringBuilder(..))) goto L_92;
        new StringBuilder("The tier: ");
        StringBuilder.toString(..).getTierId();
        new StringBuilder(..).append(PaywallWarning$MissingTierName.getTierId(..));
        new StringBuilder(..).append(" is missing a name. Add a name in the RevenueCat Dashboard to continue.");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_92:
        if (if-eqz(new StringBuilder(..))) goto L_b0;
        new StringBuilder("The template with ID: `");
        StringBuilder.toString(..).getTemplateName();
        new StringBuilder(..).append(PaywallWarning$InvalidTemplate.getTemplateName(..));
        new StringBuilder(..).append("` does not exist for this version of the SDK. Please make sure to update your SDK to the latest version and try again.");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_b0:
        if (if-eqz(new StringBuilder(..))) goto L_d4;
        StringBuilder.toString(..).getVariables();
        CollectionsKt.h0(PaywallWarning$InvalidVariables.getVariables(..));
        CollectionsKt.S(CollectionsKt.h0(..), ", ", 0, 0, 0, 62);
        db0.j("The following variables are not recognized: ", CollectionsKt.S(..), ". Please check the docs for a list of valid variables.");
        return db0.j(..);
      L_d4:
        if (if-eqz("The following variables are not recognized: ")) goto L_f8;
        db0.j(..).getIcons();
        CollectionsKt.h0(PaywallWarning$InvalidIcons.getIcons(..));
        CollectionsKt.S(CollectionsKt.h0(..), ", ", 0, 0, 0, 62);
        db0.j("The following icon names are not valid: ", CollectionsKt.S(..), ". Please check `PaywallIcon` for the list of valid icon names.");
        return db0.j(..);
      L_f8:
        if (if-eqz("The following icon names are not valid: ")) goto L_111;
        new StringBuilder("Paywall validation failed with message: ");
        db0.j(..).getMessage();
        new StringBuilder(..).append(PaywallWarning$Other.getMessage(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_111:
        ra0.d();
        return 0;
    }

    public final String getHelpUrl() {
        if (if-eqz(v0)) goto L_7;
      L_7:
      L_9:
        if (if-eqz(1)) goto L_d;
      L_d:
      L_f:
        if (if-eqz(1)) goto L_12;
      L_12:
      L_14:
        if (if-eqz(1)) goto L_19;
        return "https://www.revenuecat.com/docs/tools/paywalls";
      L_19:
        if (if-eqz(1)) goto L_20;
        return "https://www.revenuecat.com/docs/offerings/overview";
      L_20:
        if (if-eqz(1)) goto L_27;
        return "https://www.revenuecat.com/docs/offerings/products-overview";
      L_27:
        if (if-eqz("https://www.revenuecat.com/docs/offerings/products-overview")) goto L_2e;
        return "https://www.revenuecat.com/docs/tools/paywalls/creating-paywalls/variables";
      L_2e:
        return 0;
    }

    public final String getTitle() {
        if (if-eqz(v0)) goto L_7;
        return "No Paywall configured";
      L_7:
        if (if-eqz(v0)) goto L_e;
        return "No Offering found";
      L_e:
        if (if-eqz(v0)) goto L_15;
        return "Could not fetch products";
      L_15:
        if (if-eqz(v0)) goto L_1c;
        return "Missing localization";
      L_1c:
        if (if-eqz(v0)) goto L_23;
        return "No Tiers";
      L_23:
        if (if-eqz(v0)) goto L_2a;
        return "Tier is missing localization";
      L_2a:
        if (if-eqz(v0)) goto L_48;
        new StringBuilder("Tier ");
        "Tier is missing localization".getTierId();
        new StringBuilder(..).append(PaywallWarning$MissingTierName.getTierId(..));
        new StringBuilder(..).append(" is missing a name");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_48:
        if (if-eqz(new StringBuilder(..))) goto L_4f;
        return "Unknown Template";
      L_4f:
        if (if-eqz(new StringBuilder(..))) goto L_56;
        return "Unrecognized variables";
      L_56:
        if (if-eqz(new StringBuilder(..))) goto L_5d;
        return "Invalid icon names";
      L_5d:
        if (if-eqz("Invalid icon names")) goto L_64;
        return "Paywall Misconfigured";
      L_64:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PromoOfferResolver
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PromoOfferResolver {
    public static final int $stable;
    public static final PromoOfferResolver INSTANCE;

    static <clinit>() {
        new PromoOfferResolver();
        INSTANCE = new PromoOfferResolver(..);
        return;
    }

    private PromoOfferResolver() {
        new Object();
        return;
    }

    private final SubscriptionOption findOfferById(List p0, String p1) {
        p0.iterator();
      L_4:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_27;
        Iterable.iterator(..).next();
        if (if-eqz(v2)) goto L_19;
      L_19:
      L_1a:
        if (if-eqz(0)) goto L_20;
        0.getOfferId();
      L_20:
        Intrinsics.c(GoogleSubscriptionOption.getOfferId(..), p1);
        if (if-eqz(Intrinsics.c(..))) goto L_4;
      L_27:
        return Iterator.next(..);
    }

    public final ResolvedOffer resolve(Package p0, PromoOfferConfig p1) {
        p0.getClass();
        p0.getProduct();
        Package.getProduct(..).getDefaultOption();
        if (if-nez(p1)) goto L_13;
        new ResolvedOffer$NoConfiguration(StoreProduct.getDefaultOption(..));
        return new ResolvedOffer$NoConfiguration(..);
      L_13:
        Package.getProduct();
        Package.getProduct(..).getSubscriptionOptions();
        if (if-eqz(StoreProduct.getSubscriptionOptions(..))) goto L_28;
        p1.getOfferId();
        PromoOfferResolver.INSTANCE.findOfferById(StoreProduct.getSubscriptionOptions(..), PromoOfferConfig.getOfferId(..));
      L_28:
      L_29:
        if (if-eqz(0)) goto L_31;
        new ResolvedOffer$ConfiguredOffer(0);
        return new ResolvedOffer$ConfiguredOffer(..);
      L_31:
        if (if-nez(StoreProduct.getSubscriptionOptions(..))) goto L_36;
      L_36:
      L_38:
        new StringBuilder("Configured offer '");
        p1.getOfferId();
        new StringBuilder(..).append(PromoOfferConfig.getOfferId(..));
        new StringBuilder(..).append("' for package '");
        Package.getIdentifier();
        new StringBuilder(..).append(Package.getIdentifier(..));
        new StringBuilder(..).append("': ");
        new StringBuilder(..).append("offer not found in available options");
        new StringBuilder(..).append(". Falling back to default option.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        p1.getOfferId();
        new ResolvedOffer$OfferNotFound(PromoOfferConfig.getOfferId(..), new ResolvedOffer$ConfiguredOffer(..));
        return new ResolvedOffer$OfferNotFound(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ResolvedOffer
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public abstract class ResolvedOffer {
    public static final int $stable;

    private ResolvedOffer() {
        new Object();
        return;
    }

    public ResolvedOffer(DefaultConstructorMarker p0) {
        new ResolvedOffer();
        return;
    }

    public final SubscriptionOption getSubscriptionOption() {
        if (if-eqz(v0)) goto L_b;
        ResolvedOffer$ConfiguredOffer.getOption();
        return ResolvedOffer$ConfiguredOffer.getOption(..);
      L_b:
        if (if-eqz(v0)) goto L_16;
        ResolvedOffer$NoConfiguration.getOption();
        return ResolvedOffer$NoConfiguration.getOption(..);
      L_16:
        if (if-eqz(v0)) goto L_21;
        ResolvedOffer$OfferNotFound.getFallbackOption();
        return ResolvedOffer$OfferNotFound.getFallbackOption(..);
      L_21:
        ra0.d();
        return 0;
    }

    public final boolean isPromoOffer() {
        return this;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ResourceProvider
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public abstract class ResourceProvider {
    public static final ResourceProvider$Companion Companion;

    static <clinit>() {
        Companion = ResourceProvider$Companion.$$INSTANCE;
        return;
    }

    public abstract String getApplicationName() {
        // native or abstract
    }

    public abstract Map getAssetFontPaths(List p0) {
        // native or abstract
    }

    public abstract AssetManager getAssetManager() {
        // native or abstract
    }

    public abstract DownloadedFontFamily getCachedFontFamilyOrStartDownload(UiConfig$AppConfig$FontsConfig$FontInfo$Name p0) {
        // native or abstract
    }

    public abstract Locale getLocale() {
        // native or abstract
    }

    public abstract int getResourceIdentifier(String p0, String p1) {
        // native or abstract
    }

    public abstract String getString(int p0, Object[] p1) {
        // native or abstract
    }

    public abstract x02 getXmlFontFamily(int p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.Result
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public abstract class Result {
    public static final int $stable;

    private Result() {
        new Object();
        return;
    }

    public Result(DefaultConstructorMarker p0) {
        new Result();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ResultKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class ResultKt {
    public static final List access$collectErrors(List p0) {
        ResultKt.collectErrors(p0);
        return ResultKt.collectErrors(..);
    }

    private static final List collectErrors(List p0) {
        new ArrayList();
        p0.iterator();
      L_9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Iterable.iterator(..).next();
        if (if-eqz(v2)) goto L_1d;
      L_1d:
      L_1e:
        if (if-eqz(0)) goto L_27;
        0.getValue();
      L_27:
        if (if-eqz(Result$Error.getValue(..))) goto L_9;
        new ArrayList(..).add(Result$Error.getValue(..));
      L_2d:
        ok0.q(new ArrayList(..));
        return ok0.q(..);
    }

    public static final Result errorIfNull(Object p0, Object p1) {
        if (if-eqz(p0)) goto L_8;
        new Result$Success(p0);
        return new Result$Success(..);
      L_8:
        new Result$Error(new Result$Success(..));
        return new Result$Error(..);
    }

    public static final Object errorOrNull(Result p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_9;
        return 0;
      L_9:
        if (if-eqz(v0)) goto L_14;
        p0.getValue();
        return Result$Error.getValue(..);
      L_14:
        ra0.d();
        return 0;
    }

    public static final Result flatMap(Result p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_17;
        p0.getValue();
        p1.invoke(Result$Success.getValue(..));
        return Function1.invoke(..);
      L_17:
        if (if-eqz(p1)) goto L_1c;
        return Function1.invoke(..);
      L_1c:
        ra0.d();
        return 0;
    }

    public static final Result flatMapError(Result p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_b;
        return p0;
      L_b:
        if (if-eqz(v0)) goto L_1c;
        p0.getValue();
        p1.invoke(Result$Error.getValue(..));
        return Function1.invoke(..);
      L_1c:
        ra0.d();
        return 0;
    }

    public static final Object getOrElse(Result p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_11;
        p0.getValue();
        return Result$Success.getValue(..);
      L_11:
        if (if-eqz(v0)) goto L_20;
        Result$Success.getValue(..).getValue();
        p1.invoke(Result$Error.getValue(..));
        return Function1.invoke(..);
      L_20:
        ra0.d();
        return 0;
    }

    public static final Object getOrNull(Result p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_e;
        p0.getValue();
        return Result$Success.getValue(..);
      L_e:
        if (if-eqz(Result$Success.getValue(..))) goto L_14;
        return 0;
      L_14:
        ra0.d();
        return 0;
    }

    public static final Object getOrThrow(Result p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_e;
        p0.getValue();
        return Result$Success.getValue(..);
      L_e:
        if (if-eqz(v0)) goto L_2e;
        Result$Success.getValue(..).getValue();
        if (if-nez(Result$Error.getValue(..))) goto L_27;
        Result$Success.getValue(..).getValue();
        ts3.v(Result$Error.getValue(..), "Result was unsuccessful: ");
        return 0;
      L_27:
        Result$Error.getValue(..).getValue();
        throw Result$Error.getValue(..);
      L_2e:
        ra0.d();
        return 0;
    }

    public static final boolean isError(Result p0) {
        p0.getClass();
        return p0;
    }

    public static final boolean isSuccess(Result p0) {
        p0.getClass();
        return p0;
    }

    public static final Result map(Result p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_1a;
        p0.getValue();
        p1.invoke(Result$Success.getValue(..));
        new Result$Success(Function1.invoke(..));
        return new Result$Success(..);
      L_1a:
        if (if-eqz(p1)) goto L_1f;
        return Function1.invoke(..);
      L_1f:
        ra0.d();
        return 0;
    }

    public static final Result mapError(Result p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_b;
        return p0;
      L_b:
        if (if-eqz(v0)) goto L_1f;
        p0.getValue();
        p1.invoke(Result$Error.getValue(..));
        new Result$Error(Function1.invoke(..));
        return new Result$Error(..);
      L_1f:
        ra0.d();
        return 0;
    }

    public static final Result mapOrAccumulate(Iterable p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new ArrayList();
        new ArrayList();
        p0.iterator();
      L_14:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_48;
        Iterable.iterator(..).next();
        if (if-eqz(v3)) goto L_38;
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_14;
        Iterator.next(..).getValue();
        p1.invoke(Result$Success.getValue(..));
        new ArrayList(..).add(Function1.invoke(..));
      L_38:
        if (if-eqz(List.isEmpty(..))) goto L_14;
        Function1.invoke(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_48:
        NonEmptyListKt.toNonEmptyListOrNull(new ArrayList(..));
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_54;
        new Result$Error(NonEmptyListKt.toNonEmptyListOrNull(..));
        return new Result$Error(..);
      L_54:
        new Result$Success(new ArrayList(..));
        return new Result$Success(..);
    }

    public static final Result mapValuesOrAccumulate(NonEmptyMap p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new LinkedHashMap();
        new ArrayList();
        p0.getEntry();
        NonEmptyMap.getEntry(..).getValue();
        if (if-eqz(v3)) goto L_30;
        Map$Entry.getValue(..).getValue();
        p1.invoke(Result$Success.getValue(..));
        new Result$Success(Function1.invoke(..));
      L_30:
        if (if-eqz(new Result$Success(..))) goto L_dd;
      L_34:
        if (if-eqz(new Result$Success(..))) goto L_51;
        new Result$Success(..).getValue();
        p0.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        new Pair(Map$Entry.getKey(..), Result$Success.getValue(..));
        new Result$Success(new Pair(..));
      L_51:
        if (if-eqz(Map$Entry.getKey(..))) goto L_d9;
      L_55:
        if (if-nez(Map$Entry.getKey(..))) goto L_69;
        if (if-eqz(Map$Entry.getKey(..))) goto L_69;
        new Result$Success(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_69:
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_71:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_bd;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        if (if-eqz(v6)) goto L_ad;
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_71;
        p0.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        Intrinsics.c(Map$Entry.getKey(..), Map$Entry.getKey(..));
        if (if-nez(Intrinsics.c(..))) goto L_71;
        Map$Entry.getValue(..).getValue();
        p1.invoke(Result$Success.getValue(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Function1.invoke(..));
      L_ad:
        if (if-eqz(Map$Entry.getKey(..))) goto L_71;
        Function1.invoke(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_bd:
        NonEmptyListKt.toNonEmptyListOrNull(new ArrayList(..));
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_c9;
        new Result$Error(NonEmptyListKt.toNonEmptyListOrNull(..));
        return new Result$Error(..);
      L_c9:
        ResultKt.getOrThrow(new Result$Success(..));
        NonEmptyMapKt.nonEmptyMapOf(ResultKt.getOrThrow(..), new LinkedHashMap(..));
        new Result$Success(NonEmptyMapKt.nonEmptyMapOf(..));
        return new Result$Success(..);
      L_d9:
        ra0.d();
        return Result$Error.getValue(..);
      L_dd:
        ra0.d();
        return Result$Error.getValue(..);
    }

    public static final Result mapValuesOrAccumulate(Map p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new LinkedHashMap();
        new ArrayList();
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_18:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_56;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        if (if-eqz(v4)) goto L_46;
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_18;
        Map$Entry.getValue(..).getValue();
        p1.invoke(Result$Success.getValue(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Function1.invoke(..));
      L_46:
        if (if-eqz(Map$Entry.getKey(..))) goto L_18;
        Function1.invoke(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_56:
        NonEmptyListKt.toNonEmptyListOrNull(new ArrayList(..));
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_62;
        new Result$Error(NonEmptyListKt.toNonEmptyListOrNull(..));
        return new Result$Error(..);
      L_62:
        new Result$Success(new LinkedHashMap(..));
        return new Result$Success(..);
    }

    public static final Result onError(Result p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        if (if-nez(v0)) goto L_18;
        if (if-eqz(v0)) goto L_18;
        p0.getValue();
        p1.invoke(Result$Error.getValue(..));
      L_18:
        return p0;
    }

    public static final Result orSuccessfullyNull(Result p0) {
        if (if-nez(p0)) goto L_8;
        new Result$Success(0);
      L_8:
        return new Result$Success(..);
    }

    public static final Result zipOrAccumulate(Result p0, Result p1, Result p2, Result p3, Result p4, Result p5, Result p6, y52 p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        sx2.d(Object.getClass(..));
        if (if-eqz(sx2.d(..))) goto L_28;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_28:
        new Result$Error(..).getValue();
        p1.getValue();
        p2.getValue();
        p3.getValue();
        p4.getValue();
        p5.getValue();
        p6.getValue();
        p7.invoke(Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..));
        new Result$Success(y52.invoke(..));
        return new Result$Success(..);
    }

    public static final Result zipOrAccumulate(Result p0, Result p1, Result p2, Result p3, Result p4, Result p5, x52 p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        sx2.d(Object.getClass(..));
        if (if-eqz(sx2.d(..))) goto L_25;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_25:
        new Result$Error(..).getValue();
        p1.getValue();
        p2.getValue();
        p3.getValue();
        p4.getValue();
        p5.getValue();
        p6.invoke(Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..));
        new Result$Success(x52.invoke(..));
        return new Result$Success(..);
    }

    public static final Result zipOrAccumulate(Result p0, Result p1, Result p2, Result p3, Result p4, w52 p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_3a;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_3a:
        new Result$Error(..).getValue();
        p1.getValue();
        p2.getValue();
        p3.getValue();
        p4.getValue();
        new Result$Success(..).getValue();
        p5.invoke(Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..));
        new Result$Success(w52.invoke(..));
        return new Result$Success(..);
    }

    public static final Result zipOrAccumulate(Result p0, Result p1, Result p2, Result p3, v52 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_3c;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_3c:
        new Result$Error(..).getValue();
        p1.getValue();
        p2.getValue();
        p3.getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        p4.invoke(Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..));
        new Result$Success(v52.invoke(..));
        return new Result$Success(..);
    }

    public static final Result zipOrAccumulate(Result p0, Result p1, Result p2, u52 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_3e;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_3e:
        new Result$Error(..).getValue();
        p1.getValue();
        p2.getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        p3.invoke(Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..));
        new Result$Success(u52.invoke(..));
        return new Result$Success(..);
    }

    public static final Result zipOrAccumulate(Result p0, Result p1, Function2 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_40;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_40:
        new Result$Error(..).getValue();
        p1.getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        p2.invoke(Result$Success.getValue(..), Result$Success.getValue(..));
        new Result$Success(Function2.invoke(..));
        return new Result$Success(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.SdkConfigurationState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class SdkConfigurationState {
    public static final int $stable;
    public static final Parcelable$Creator CREATOR;
    public static final SdkConfigurationState$Companion Companion;
    private final String apiKey;
    private final String appUserId;
    private final DangerousSettings dangerousSettings;
    private final boolean diagnosticsEnabled;
    private final boolean pendingTransactionsForPrepaidPlansEnabled;
    private final PurchasesAreCompletedBy purchasesAreCompletedBy;
    private final boolean showInAppMessagesAutomatically;
    private final Store store;
    private final EntitlementVerificationMode verificationMode;

    static <clinit>() {
        new SdkConfigurationState$Companion(0);
        Companion = new SdkConfigurationState$Companion(..);
        $stable = 8;
        new SdkConfigurationState$Creator();
        CREATOR = new SdkConfigurationState$Creator(..);
        return;
    }

    public SdkConfigurationState(String p0, String p1, PurchasesAreCompletedBy p2, boolean p3, Store p4, boolean p5, EntitlementVerificationMode p6, DangerousSettings p7, boolean p8) {
        p0.getClass();
        p2.getClass();
        p4.getClass();
        p6.getClass();
        p7.getClass();
        new Object();
        apiKey = p0;
        appUserId = p1;
        purchasesAreCompletedBy = p2;
        showInAppMessagesAutomatically = p3;
        store = p4;
        diagnosticsEnabled = p5;
        verificationMode = p6;
        dangerousSettings = p7;
        pendingTransactionsForPrepaidPlansEnabled = p8;
        return;
    }

    public static SdkConfigurationState copy$default(SdkConfigurationState p0, String p1, String p2, PurchasesAreCompletedBy p3, boolean p4, Store p5, boolean p6, EntitlementVerificationMode p7, DangerousSettings p8, boolean p9, int p10, Object p11) {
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
        p0.copy(apiKey, appUserId, purchasesAreCompletedBy, showInAppMessagesAutomatically, store, diagnosticsEnabled, verificationMode, dangerousSettings, pendingTransactionsForPrepaidPlansEnabled);
        return SdkConfigurationState.copy(..);
    }

    public final String component1() {
        return apiKey;
    }

    public final String component2() {
        return appUserId;
    }

    public final PurchasesAreCompletedBy component3() {
        return purchasesAreCompletedBy;
    }

    public final boolean component4() {
        return showInAppMessagesAutomatically;
    }

    public final Store component5() {
        return store;
    }

    public final boolean component6() {
        return diagnosticsEnabled;
    }

    public final EntitlementVerificationMode component7() {
        return verificationMode;
    }

    public final DangerousSettings component8() {
        return dangerousSettings;
    }

    public final boolean component9() {
        return pendingTransactionsForPrepaidPlansEnabled;
    }

    public final SdkConfigurationState copy(String p0, String p1, PurchasesAreCompletedBy p2, boolean p3, Store p4, boolean p5, EntitlementVerificationMode p6, DangerousSettings p7, boolean p8) {
        p0.getClass();
        p2.getClass();
        p4.getClass();
        p6.getClass();
        p7.getClass();
        new SdkConfigurationState(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return new SdkConfigurationState(..);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(apiKey, apiKey);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(appUserId, appUserId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(purchasesAreCompletedBy, purchasesAreCompletedBy)) goto L_29;
        return 0;
      L_29:
        if (if-eq(showInAppMessagesAutomatically, showInAppMessagesAutomatically)) goto L_30;
        return 0;
      L_30:
        if (if-eq(store, store)) goto L_37;
        return 0;
      L_37:
        if (if-eq(diagnosticsEnabled, diagnosticsEnabled)) goto L_3e;
        return 0;
      L_3e:
        if (if-eq(verificationMode, verificationMode)) goto L_45;
        return 0;
      L_45:
        Intrinsics.c(dangerousSettings, dangerousSettings);
        if (if-nez(Intrinsics.c(..))) goto L_50;
        return 0;
      L_50:
        if (if-eq(pendingTransactionsForPrepaidPlansEnabled, pendingTransactionsForPrepaidPlansEnabled)) goto L_57;
        return 0;
      L_57:
        return 1;
    }

    public final String getApiKey() {
        return apiKey;
    }

    public final String getAppUserId() {
        return appUserId;
    }

    public final DangerousSettings getDangerousSettings() {
        return dangerousSettings;
    }

    public final boolean getDiagnosticsEnabled() {
        return diagnosticsEnabled;
    }

    public final boolean getPendingTransactionsForPrepaidPlansEnabled() {
        return pendingTransactionsForPrepaidPlansEnabled;
    }

    public final PurchasesAreCompletedBy getPurchasesAreCompletedBy() {
        return purchasesAreCompletedBy;
    }

    public final boolean getShowInAppMessagesAutomatically() {
        return showInAppMessagesAutomatically;
    }

    public final Store getStore() {
        return store;
    }

    public final EntitlementVerificationMode getVerificationMode() {
        return verificationMode;
    }

    public int hashCode() {
        apiKey.hashCode();
        if (if-nez(appUserId)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        purchasesAreCompletedBy.hashCode();
        xp5.e(Object.hashCode(..), 31, showInAppMessagesAutomatically);
        store.hashCode();
        xp5.e(Object.hashCode(..), 31, diagnosticsEnabled);
        Object.hashCode();
        dangerousSettings.hashCode();
        Boolean.hashCode(pendingTransactionsForPrepaidPlansEnabled);
        return Boolean.hashCode(..);
    }

    public final PurchasesConfiguration toConfiguration(Context p0) {
        p0.getClass();
        new PurchasesConfiguration$Builder(p0, apiKey);
        PurchasesConfiguration$Builder.appUserID(appUserId);
        PurchasesConfiguration$Builder.purchasesAreCompletedBy(purchasesAreCompletedBy);
        PurchasesConfiguration$Builder.showInAppMessagesAutomatically(showInAppMessagesAutomatically);
        PurchasesConfiguration$Builder.store(store);
        PurchasesConfiguration$Builder.diagnosticsEnabled(diagnosticsEnabled);
        PurchasesConfiguration$Builder.entitlementVerificationMode(verificationMode);
        PurchasesConfiguration$Builder.dangerousSettings(dangerousSettings);
        PurchasesConfiguration$Builder.pendingTransactionsForPrepaidPlansEnabled(pendingTransactionsForPrepaidPlansEnabled);
        PurchasesConfiguration$Builder.build();
        return PurchasesConfiguration$Builder.build(..);
    }

    public String toString() {
        new StringBuilder("SdkConfigurationState(apiKey=");
        new StringBuilder(..).append(apiKey);
        new StringBuilder(..).append(", appUserId=");
        new StringBuilder(..).append(appUserId);
        new StringBuilder(..).append(", purchasesAreCompletedBy=");
        new StringBuilder(..).append(purchasesAreCompletedBy);
        new StringBuilder(..).append(", showInAppMessagesAutomatically=");
        new StringBuilder(..).append(showInAppMessagesAutomatically);
        new StringBuilder(..).append(", store=");
        new StringBuilder(..).append(store);
        new StringBuilder(..).append(", diagnosticsEnabled=");
        new StringBuilder(..).append(diagnosticsEnabled);
        new StringBuilder(..).append(", verificationMode=");
        new StringBuilder(..).append(verificationMode);
        new StringBuilder(..).append(", dangerousSettings=");
        new StringBuilder(..).append(dangerousSettings);
        new StringBuilder(..).append(", pendingTransactionsForPrepaidPlansEnabled=");
        sx2.s(new StringBuilder(..), pendingTransactionsForPrepaidPlansEnabled, 41);
        return sx2.s(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeString(apiKey);
        p0.writeString(appUserId);
        purchasesAreCompletedBy.name();
        p0.writeString(Enum.name(..));
        p0.writeInt(showInAppMessagesAutomatically);
        store.name();
        p0.writeString(Enum.name(..));
        p0.writeInt(diagnosticsEnabled);
        Enum.name();
        p0.writeString(Enum.name(..));
        p0.writeParcelable(dangerousSettings, p1);
        p0.writeInt(pendingTransactionsForPrepaidPlansEnabled);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.SdkConfigurationStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class SdkConfigurationStateKt {
    private static final String SDK_CONFIG_EXTRA = "sdk_config_args";

    private static final SdkConfigurationState getSdkConfigurationState(Bundle p0) {
        p0.getParcelable("sdk_config_args", SdkConfigurationState.class);
        return Bundle.getParcelable(..);
    }

    public static final void restoreSdkConfigurationIfNeeded(Context p0, Bundle p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_39;
        SdkConfigurationStateKt.getSdkConfigurationState(p1);
        if (if-nez(SdkConfigurationStateKt.getSdkConfigurationState(..))) goto L_c;
      L_c:
        SdkConfigurationState.toConfiguration(p0);
        Purchases.Companion.isConfigured();
        if (if-eqz(Purchases$Companion.isConfigured(..))) goto L_36;
        Purchases.Companion.getSharedInstance();
        Purchases.getCurrentConfiguration();
        Intrinsics.c(Purchases.getCurrentConfiguration(..), SdkConfigurationState.toConfiguration(..));
        if (if-eqz(Intrinsics.c(..))) goto L_2e;
        Logger.INSTANCE.i("Skipping Purchases reconfiguration, configuration is unchanged.");
        return;
      L_2e:
        Logger.INSTANCE.i("Purchases already configured with different parameters; not reconfiguring.");
        return;
      L_36:
        Purchases$Companion.configure(Logger.INSTANCE);
      L_39:
        return;
    }

    public static final void saveSdkConfiguration(Bundle p0) {
        p0.getClass();
        Purchases.Companion.isConfigured();
        if (if-nez(Purchases$Companion.isConfigured(..))) goto L_c;
        return;
      L_c:
        Purchases.Companion.getSharedInstance();
        Purchases.getCurrentConfiguration();
        SdkConfigurationState.Companion.from(Purchases.getCurrentConfiguration(..));
        p0.putParcelable("sdk_config_args", SdkConfigurationState$Companion.from(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.TestTag
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class TestTag {
    public static final int $stable = 0;
    public static final TestTag INSTANCE = null;
    public static final String PURCHASE_BUTTON_TAG = "PurchaseButton";

    static <clinit>() {
        new TestTag();
        INSTANCE = new TestTag(..);
        return;
    }

    private TestTag() {
        new Object();
        return;
    }

    public final String selectButtonTestTag(String p0) {
        p0.getClass();
        new StringBuilder("SelectButton_");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.WebCheckoutUrlResolverKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class WebCheckoutUrlResolverKt {
    private static final String resolveCustomCheckoutUrl(PaywallState$Loaded$Components p0, String p1, PaywallAction$External$LaunchWebCheckout$ParamBehavior p2, Package p3, String p4) {
        new URI(p1);
        new StringBuilder("Invalid custom URI: ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..), new URI(..));
      L_1c:
        if (if-eqz(0)) goto L_67;
        new MapBuilder();
        new MapBuilder(..).put("rc_source", "app");
        if (if-eqz("rc_source")) goto L_59;
        p2.getAppUserIdParam();
        if (if-eqz(PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append.getAppUserIdParam(..))) goto L_40;
        p0.getAppUserID();
        new MapBuilder(..).putIfAbsent(PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append.getAppUserIdParam(..), PaywallState$Loaded$Components.getAppUserID(..));
      L_40:
        p2.getEnvParam();
        if (if-eqz(PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append.getEnvParam(..))) goto L_4e;
        new MapBuilder(..).putIfAbsent(PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append.getEnvParam(..), "production");
      L_4e:
        if (if-eqz(p4)) goto L_59;
        if (if-eqz(p3)) goto L_59;
        p3.getIdentifier();
        new MapBuilder(..).putIfAbsent(p4, Package.getIdentifier(..));
      L_59:
        new MapBuilder(..).b();
        URIExtensionsKt.upsertQueryParameters(0, MapBuilder.b(..));
        if (if-eqz(URIExtensionsKt.upsertQueryParameters(..))) goto L_67;
        URI.toString();
      L_67:
        return URI.toString(..);
    }

    public static final String resolveWebCheckoutUrlForInteraction(PaywallState$Loaded$Components p0, PaywallAction$External$LaunchWebCheckout p1) {
        p0.getClass();
        p1.getClass();
        p1.getResolvedUrl();
        if (if-eqz(PaywallAction$External$LaunchWebCheckout.getResolvedUrl(..))) goto L_d;
        return PaywallAction$External$LaunchWebCheckout.getResolvedUrl(..);
      L_d:
        p1.getCustomUrl();
        p1.getParamBehavior();
        if (if-eqz(v1)) goto L_39;
        PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append.getRcPackage();
        if (if-nez(PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append.getRcPackage(..))) goto L_2f;
        p0.getSelectedPackageInfo();
        if (if-eqz(PaywallState$Loaded$Components.getSelectedPackageInfo(..))) goto L_2e;
        PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage();
      L_2e:
      L_2f:
        PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append.getPackageParam();
        new Pair(0, PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append.getPackageParam(..));
      L_39:
        if (if-eqz(PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append.getPackageParam(..))) goto L_75;
        new Pair(0, 0);
      L_42:
        if (if-eqz(PaywallAction$External$LaunchWebCheckout.getCustomUrl(..))) goto L_51;
        WebCheckoutUrlResolverKt.resolveCustomCheckoutUrl(p0, PaywallAction$External$LaunchWebCheckout.getCustomUrl(..), PaywallAction$External$LaunchWebCheckout.getParamBehavior(..), d, e);
      L_51:
      L_52:
        if (if-nez(0)) goto L_74;
        if (if-eqz(d)) goto L_61;
        d.getWebCheckoutURL();
        if (if-eqz(Package.getWebCheckoutURL(..))) goto L_61;
        Package.getWebCheckoutURL(..).toString();
      L_61:
      L_62:
        if (if-nez(0)) goto L_74;
        p0.getOffering();
        Offering.getWebCheckoutURL();
        if (if-eqz(Offering.getWebCheckoutURL(..))) goto L_73;
        Offering.getWebCheckoutURL(..).toString();
        return URL.toString(..);
      L_73:
        return 0;
      L_74:
        return 0;
      L_75:
        ra0.d();
        return 0;
    }

    public static final String resolvedWebCheckoutInteractionUrl(PaywallAction p0, PaywallState$Loaded$Components p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_2f;
        p0.getOpenMethod();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_2a;
        if (if-eq(Enum.ordinal(..), 2)) goto L_2a;
        if (if-eq(Enum.ordinal(..), 3)) goto L_2a;
        if (if-ne(Enum.ordinal(..), 4)) goto L_26;
        return 0;
      L_26:
        ra0.d();
        return 0;
      L_2a:
        WebCheckoutUrlResolverKt.resolveWebCheckoutUrlForInteraction(p1, 4);
        return WebCheckoutUrlResolverKt.resolveWebCheckoutUrlForInteraction(..);
      L_2f:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.WindowHelperKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class WindowHelperKt {
    public static final ht6 computeWindowHeightSizeClass(yo0 p0, int p1) {
        WindowHelperKt.windowSizeClass(p0, 0);
        if (if-ltz(0)) goto L_22;
        if (if-gez(480.0f)) goto L_16;
      L_16:
        if (if-gez(ht6.b)) goto L_1f;
      L_1f:
      L_21:
        return ht6.d;
      L_22:
        new StringBuilder("Height must be positive, received ");
        new StringBuilder(..).append(ht6.d);
        new StringBuilder(..).toString();
        StringBuilder.toString(..).toString();
        new IllegalArgumentException(Object.toString(..));
        throw new IllegalArgumentException(..);
    }

    public static final xu6 computeWindowWidthSizeClass(yo0 p0, int p1) {
        WindowHelperKt.windowSizeClass(p0, 0);
        WindowHelperKt.windowSizeClass(..).a();
        return wu6.a(..);
    }

    private static final Pair getScreenSize(yo0 p0, int p1) {
        HelperFunctionsKt.getLocalActivity();
        p0.j(HelperFunctionsKt.getLocalActivity(..));
        HelperFunctionsKt.isInPreviewMode(p0, 0);
        if (if-nez(HelperFunctionsKt.isInPreviewMode(..))) goto L_5f;
        if (if-nez(gp0.j(..))) goto L_16;
      L_16:
        gp0.j(..).getResources();
        Context.getResources(..).getDisplayMetrics();
        pu6.a.getClass();
        ou6.b.getClass();
        if (if-lt(Build$VERSION.SDK_INT, 34)) goto L_33;
      L_33:
      L_35:
        tf6.w.g(gp0.j(..), b);
        a.c();
        u40.c(..).width();
        Float.valueOf(Rect.width(..));
        a.c();
        u40.c(..).height();
        Float.valueOf(Rect.height(..));
        new Pair(Float.valueOf(..), Float.valueOf(..));
        return new Pair(..);
      L_5f:
        Float.valueOf(..).j(g.a);
        Float.valueOf(screenWidthDp);
        Float.valueOf(screenHeightDp);
        new Pair(Float.valueOf(..), Float.valueOf(..));
        return new Pair(..);
    }

    public static final boolean hasCompactDimension(yo0 p0, int p1) {
        WindowHelperKt.computeWindowHeightSizeClass(p0, 0);
        Intrinsics.c(WindowHelperKt.computeWindowHeightSizeClass(..), ht6.b);
        if (if-nez(Intrinsics.c(..))) goto L_19;
        WindowHelperKt.computeWindowWidthSizeClass(p0, 0);
        Intrinsics.c(WindowHelperKt.computeWindowWidthSizeClass(..), xu6.b);
        if (if-eqz(Intrinsics.c(..))) goto L_1a;
      L_19:
      L_1a:
        return 1;
    }

    public static final boolean shouldUseLandscapeLayout(PaywallMode p0, ht6 p1) {
        p0.getClass();
        p1.getClass();
        PaywallModeKt.isFullScreen(p0);
        if (if-eqz(PaywallModeKt.isFullScreen(..))) goto L_16;
        Intrinsics.c(p1, ht6.b);
        if (if-eqz(Intrinsics.c(..))) goto L_16;
        return 1;
      L_16:
        return 0;
    }

    private static final boolean shouldUseLandscapeLayout(PaywallMode p0, yo0 p1, int p2) {
        WindowHelperKt.computeWindowHeightSizeClass(p1, 0);
        WindowHelperKt.shouldUseLandscapeLayout(p0, WindowHelperKt.computeWindowHeightSizeClass(..));
        return WindowHelperKt.shouldUseLandscapeLayout(..);
    }

    public static final boolean shouldUseLandscapeLayout(PaywallState$Loaded$Legacy p0, yo0 p1, int p2) {
        p0.getClass();
        p0.getTemplateConfiguration();
        TemplateConfiguration.getMode();
        WindowHelperKt.shouldUseLandscapeLayout(TemplateConfiguration.getMode(..), p1, 0);
        return WindowHelperKt.shouldUseLandscapeLayout(..);
    }

    private static final wu6 windowSizeClass(yo0 p0, int p1) {
        WindowHelperKt.getScreenSize(p0, 0);
        d.floatValue();
        e.floatValue();
        if (if-ltz(840.0f)) goto L_20;
      L_20:
        if (if-ltz(840)) goto L_29;
      L_29:
      L_2a:
        if (if-ltz(900.0f)) goto L_33;
      L_33:
        if (if-ltz(Number.floatValue(..))) goto L_3b;
      L_3b:
        new wu6(0, 480);
        return new wu6(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.AppStyleExtractor$extractProminentColors$$inlined$sortedByDescending$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class AppStyleExtractor$extractProminentColors$$inlined$sortedByDescending$1 {
    public AppStyleExtractor$extractProminentColors$$inlined$sortedByDescending$1() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p1.getValue();
        p0.getValue();
        jm0.a(Map$Entry.getValue(..), Map$Entry.getValue(..));
        return jm0.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.AppStyleExtractor$getProminentColorsFromBitmap$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

final class AppStyleExtractor$getProminentColorsFromBitmap$2 extends SuspendLambda {
    final Bitmap $bitmap;
    final int $count;
    int label;

    public AppStyleExtractor$getProminentColorsFromBitmap$2(Bitmap p0, int p1, nv0 p2) {
        $bitmap = p0;
        $count = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppStyleExtractor$getProminentColorsFromBitmap$2($bitmap, $count, p1);
        return new AppStyleExtractor$getProminentColorsFromBitmap$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppStyleExtractor$getProminentColorsFromBitmap$2.invoke(p0, p1);
        return AppStyleExtractor$getProminentColorsFromBitmap$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppStyleExtractor$getProminentColorsFromBitmap$2.create(p0, p1);
        AppStyleExtractor$getProminentColorsFromBitmap$2.invokeSuspend(Unit.a);
        return AppStyleExtractor$getProminentColorsFromBitmap$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_14;
        b.b(p0);
        AppStyleExtractor.INSTANCE.extractProminentColors$revenuecatui_defaultsRelease($bitmap, $count);
        return AppStyleExtractor.extractProminentColors$revenuecatui_defaultsRelease(..);
      L_14:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.HelperFunctionsKt$LocalActivity$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

final class HelperFunctionsKt$LocalActivity$1 extends Lambda {
    public static final HelperFunctionsKt$LocalActivity$1 INSTANCE;

    static <clinit>() {
        new HelperFunctionsKt$LocalActivity$1();
        INSTANCE = new HelperFunctionsKt$LocalActivity$1(..);
        return;
    }

    public HelperFunctionsKt$LocalActivity$1() {
        new Lambda(0);
        return;
    }

    public final Activity invoke() {
        return 0;
    }

    public Object invoke() {
        HelperFunctionsKt$LocalActivity$1.invoke();
        return HelperFunctionsKt$LocalActivity$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.HelperFunctionsKt$shouldDisplayBlockForEntitlementIdentifier$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

final class HelperFunctionsKt$shouldDisplayBlockForEntitlementIdentifier$1 extends Lambda {
    final String $entitlement;

    public HelperFunctionsKt$shouldDisplayBlockForEntitlementIdentifier$1(String p0) {
        $entitlement = p0;
        new Lambda(1);
        return;
    }

    public final Boolean invoke(CustomerInfo p0) {
        p0.getClass();
        p0.getEntitlements();
        CustomerInfo.getEntitlements(..).get($entitlement);
        if (if-eqz(EntitlementInfos.get(..))) goto L_18;
        EntitlementInfos.get(..).isActive();
        if (if-ne(EntitlementInfo.isActive(..), 1)) goto L_18;
      L_18:
        Boolean.valueOf(EntitlementInfo.isActive(..));
        return Boolean.valueOf(..);
    }

    public Object invoke(Object p0) {
        HelperFunctionsKt$shouldDisplayBlockForEntitlementIdentifier$1.invoke(p0);
        return HelperFunctionsKt$shouldDisplayBlockForEntitlementIdentifier$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.HelperFunctionsKt$shouldDisplayPaywall$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

final class HelperFunctionsKt$shouldDisplayPaywall$2$1 extends Lambda {
    final CancellableContinuation $continuation;

    public HelperFunctionsKt$shouldDisplayPaywall$2$1(CancellableContinuation p0) {
        $continuation = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        p0.booleanValue();
        HelperFunctionsKt$shouldDisplayPaywall$2$1.invoke(Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(boolean p0) {
        Boolean.valueOf(p0);
        CancellableContinuationExtensionsKt.safeResume($continuation, Boolean.valueOf(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.HelperFunctionsKt$shouldDisplayPaywall$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

final class HelperFunctionsKt$shouldDisplayPaywall$3 extends Lambda {
    final Function1 $result;

    public HelperFunctionsKt$shouldDisplayPaywall$3(Function1 p0) {
        $result = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        HelperFunctionsKt$shouldDisplayPaywall$3.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        new PurchasesException(p0);
        Logger.INSTANCE.e("Error fetching customer info to display paywall", new PurchasesException(..));
        $result.invoke(Boolean.FALSE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.HelperFunctionsKt$shouldDisplayPaywall$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

final class HelperFunctionsKt$shouldDisplayPaywall$4 extends Lambda {
    final Function1 $result;
    final Function1 $shouldDisplayBlock;

    public HelperFunctionsKt$shouldDisplayPaywall$4(Function1 p0, Function1 p1) {
        $shouldDisplayBlock = p0;
        $result = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        HelperFunctionsKt$shouldDisplayPaywall$4.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerInfo p0) {
        p0.getClass();
        $shouldDisplayBlock.invoke(p0);
        Function1.invoke(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_19;
        Logger.INSTANCE.d("Displaying paywall according to display logic");
      L_19:
        Logger.INSTANCE.d("Not displaying paywall according to display logic");
      L_20:
        $result.invoke(Function1.invoke(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ImagePreviewsKt$LocalPreviewImageLoader$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

final class ImagePreviewsKt$LocalPreviewImageLoader$1 extends Lambda {
    public static final ImagePreviewsKt$LocalPreviewImageLoader$1 INSTANCE;

    static <clinit>() {
        new ImagePreviewsKt$LocalPreviewImageLoader$1();
        INSTANCE = new ImagePreviewsKt$LocalPreviewImageLoader$1(..);
        return;
    }

    public ImagePreviewsKt$LocalPreviewImageLoader$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ImagePreviewsKt$LocalPreviewImageLoader$1.invoke();
        return ImagePreviewsKt$LocalPreviewImageLoader$1.invoke(..);
    }

    public final pk2 invoke() {
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ImagePreviewsKt$ProvidePreviewImageLoader$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

final class ImagePreviewsKt$ProvidePreviewImageLoader$1 extends Lambda {
    final int $$changed;
    final Function2 $content;
    final pk2 $imageLoader;

    public ImagePreviewsKt$ProvidePreviewImageLoader$1(pk2 p0, Function2 p1, int p2) {
        $imageLoader = p0;
        $content = p1;
        $$changed = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImagePreviewsKt$ProvidePreviewImageLoader$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ImagePreviewsKt.ProvidePreviewImageLoader($imageLoader, $content, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.NonEmptyListKt$toNonEmptyListOrNull$$inlined$Iterable$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class NonEmptyListKt$toNonEmptyListOrNull$$inlined$Iterable$1 {
    final Iterator $iterator$inlined;

    public NonEmptyListKt$toNonEmptyListOrNull$$inlined$Iterable$1(Iterator p0) {
        $iterator$inlined = p0;
        new Object();
        return;
    }

    public Iterator iterator() {
        return $iterator$inlined;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.NonEmptyMapKt$toNonEmptyMapOrNull$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

final class NonEmptyMapKt$toNonEmptyMapOrNull$1 extends Lambda {
    final LinkedHashMap $remaining;

    public NonEmptyMapKt$toNonEmptyMapOrNull$1(LinkedHashMap p0) {
        $remaining = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        NonEmptyMapKt$toNonEmptyMapOrNull$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Map$Entry p0) {
        p0.getClass();
        p0.getKey();
        p0.getValue();
        $remaining.put(Map$Entry.getKey(..), Map$Entry.getValue(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.NonEmptySetKt$toNonEmptySetOrNull$$inlined$Iterable$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class NonEmptySetKt$toNonEmptySetOrNull$$inlined$Iterable$1 {
    final Iterator $iterator$inlined;

    public NonEmptySetKt$toNonEmptySetOrNull$$inlined$Iterable$1(Iterator p0) {
        $iterator$inlined = p0;
        new Object();
        return;
    }

    public Iterator iterator() {
        return $iterator$inlined;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallLegacyComponentInteraction$Value
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallLegacyComponentInteraction$Value {
    public static final int $stable = 0;
    public static final PaywallLegacyComponentInteraction$Value INSTANCE = null;
    public static final String IN_APP_CHECKOUT = "in_app_checkout";
    public static final String NAVIGATE_TO_PRIVACY_POLICY = "navigate_to_privacy_policy";
    public static final String NAVIGATE_TO_TERMS = "navigate_to_terms";
    public static final String RESTORE_PURCHASES = "restore_purchases";
    public static final String TOGGLE_ALL_PLANS = "toggle_all_plans";

    static <clinit>() {
        new PaywallLegacyComponentInteraction$Value();
        INSTANCE = new PaywallLegacyComponentInteraction$Value(..);
        return;
    }

    private PaywallLegacyComponentInteraction$Value() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallValidationResult$Components
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallValidationResult$Components {
    public static final int $stable = 8;
    private final BackgroundStyles background;
    private final NonEmptyList errors;
    private final ComponentStyle header;
    private final Integer initialSelectedTabIndex;
    private final NonEmptySet locales;
    private final boolean mainStackHasHeroImage;
    private final PaywallState$Loaded$Components$AvailablePackages packages;
    private final ComponentStyle stack;
    private final Map stateDeclarations;
    private final ComponentStyle stickyFooter;
    private final UiConfig$VariableConfig variableConfig;
    private final VariableDataProvider variableDataProvider;
    private final Set zeroDecimalPlaceCountries;

    public PaywallValidationResult$Components(ComponentStyle p0, ComponentStyle p1, ComponentStyle p2, BackgroundStyles p3, NonEmptySet p4, Set p5, UiConfig$VariableConfig p6, VariableDataProvider p7, PaywallState$Loaded$Components$AvailablePackages p8, Integer p9, boolean p10, Map p11) {
        p0.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p11.getClass();
        new Object();
        stack = p0;
        header = p1;
        stickyFooter = p2;
        background = p3;
        locales = p4;
        zeroDecimalPlaceCountries = p5;
        variableConfig = p6;
        variableDataProvider = p7;
        packages = p8;
        initialSelectedTabIndex = p9;
        mainStackHasHeroImage = p10;
        stateDeclarations = p11;
        return;
    }

    public PaywallValidationResult$Components(ComponentStyle p0, ComponentStyle p1, ComponentStyle p2, BackgroundStyles p3, NonEmptySet p4, Set p5, UiConfig$VariableConfig p6, VariableDataProvider p7, PaywallState$Loaded$Components$AvailablePackages p8, Integer p9, boolean p10, Map p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(p12)) goto L_2a;
        c.c();
      L_14:
      L_2a:
      L_2d:
        new PaywallValidationResult$Components(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static PaywallValidationResult$Components copy$default(PaywallValidationResult$Components p0, ComponentStyle p1, ComponentStyle p2, ComponentStyle p3, BackgroundStyles p4, NonEmptySet p5, Set p6, UiConfig$VariableConfig p7, VariableDataProvider p8, PaywallState$Loaded$Components$AvailablePackages p9, Integer p10, boolean p11, Map p12, int p13, Object p14) {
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
        p0.copy(stack, header, stickyFooter, background, locales, zeroDecimalPlaceCountries, variableConfig, variableDataProvider, packages, initialSelectedTabIndex, mainStackHasHeroImage, stateDeclarations);
        return PaywallValidationResult$Components.copy(..);
    }

    public final ComponentStyle component1() {
        return stack;
    }

    public final Integer component10() {
        return initialSelectedTabIndex;
    }

    public final boolean component11() {
        return mainStackHasHeroImage;
    }

    public final Map component12() {
        return stateDeclarations;
    }

    public final ComponentStyle component2() {
        return header;
    }

    public final ComponentStyle component3() {
        return stickyFooter;
    }

    public final BackgroundStyles component4() {
        return background;
    }

    public final NonEmptySet component5() {
        return locales;
    }

    public final Set component6() {
        return zeroDecimalPlaceCountries;
    }

    public final UiConfig$VariableConfig component7() {
        return variableConfig;
    }

    public final VariableDataProvider component8() {
        return variableDataProvider;
    }

    public final PaywallState$Loaded$Components$AvailablePackages component9() {
        return packages;
    }

    public final PaywallValidationResult$Components copy(ComponentStyle p0, ComponentStyle p1, ComponentStyle p2, BackgroundStyles p3, NonEmptySet p4, Set p5, UiConfig$VariableConfig p6, VariableDataProvider p7, PaywallState$Loaded$Components$AvailablePackages p8, Integer p9, boolean p10, Map p11) {
        p0.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p11.getClass();
        new PaywallValidationResult$Components(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return new PaywallValidationResult$Components(..);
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
        Intrinsics.c(header, header);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(stickyFooter, stickyFooter);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(locales, locales);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(zeroDecimalPlaceCountries, zeroDecimalPlaceCountries);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(variableConfig, variableConfig);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(variableDataProvider, variableDataProvider);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(packages, packages);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        Intrinsics.c(initialSelectedTabIndex, initialSelectedTabIndex);
        if (if-nez(Intrinsics.c(..))) goto L_7a;
        return 0;
      L_7a:
        if (if-eq(mainStackHasHeroImage, mainStackHasHeroImage)) goto L_81;
        return 0;
      L_81:
        Intrinsics.c(stateDeclarations, stateDeclarations);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
        return 0;
      L_8c:
        return 1;
    }

    public final BackgroundStyles getBackground() {
        return background;
    }

    public NonEmptyList getErrors() {
        return errors;
    }

    public final ComponentStyle getHeader() {
        return header;
    }

    public final Integer getInitialSelectedTabIndex() {
        return initialSelectedTabIndex;
    }

    public final NonEmptySet getLocales() {
        return locales;
    }

    public final boolean getMainStackHasHeroImage() {
        return mainStackHasHeroImage;
    }

    public final PaywallState$Loaded$Components$AvailablePackages getPackages() {
        return packages;
    }

    public final ComponentStyle getStack() {
        return stack;
    }

    public final Map getStateDeclarations() {
        return stateDeclarations;
    }

    public final ComponentStyle getStickyFooter() {
        return stickyFooter;
    }

    public final UiConfig$VariableConfig getVariableConfig() {
        return variableConfig;
    }

    public final VariableDataProvider getVariableDataProvider() {
        return variableDataProvider;
    }

    public final Set getZeroDecimalPlaceCountries() {
        return zeroDecimalPlaceCountries;
    }

    public int hashCode() {
        stack.hashCode();
        if (if-nez(header)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        if (if-nez(stickyFooter)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        background.hashCode();
        locales.hashCode();
        zeroDecimalPlaceCountries.hashCode();
        UiConfig$VariableConfig.hashCode();
        Object.hashCode();
        packages.hashCode();
        if (if-nez(initialSelectedTabIndex)) goto L_57;
      L_57:
        initialSelectedTabIndex.hashCode();
      L_5b:
        xp5.e(PaywallState$Loaded$Components$AvailablePackages.hashCode(..), 31, mainStackHasHeroImage);
        stateDeclarations.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Components(stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(", header=");
        new StringBuilder(..).append(header);
        new StringBuilder(..).append(", stickyFooter=");
        new StringBuilder(..).append(stickyFooter);
        new StringBuilder(..).append(", background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", locales=");
        new StringBuilder(..).append(locales);
        new StringBuilder(..).append(", zeroDecimalPlaceCountries=");
        new StringBuilder(..).append(zeroDecimalPlaceCountries);
        new StringBuilder(..).append(", variableConfig=");
        new StringBuilder(..).append(variableConfig);
        new StringBuilder(..).append(", variableDataProvider=");
        new StringBuilder(..).append(variableDataProvider);
        new StringBuilder(..).append(", packages=");
        new StringBuilder(..).append(packages);
        new StringBuilder(..).append(", initialSelectedTabIndex=");
        new StringBuilder(..).append(initialSelectedTabIndex);
        new StringBuilder(..).append(", mainStackHasHeroImage=");
        new StringBuilder(..).append(mainStackHasHeroImage);
        new StringBuilder(..).append(", stateDeclarations=");
        xp5.o(new StringBuilder(..), stateDeclarations, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallValidationResult$Legacy
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallValidationResult$Legacy {
    public static final int $stable = 8;
    private final PaywallData displayablePaywall;
    private final NonEmptyList errors;
    private final PaywallTemplate template;

    public PaywallValidationResult$Legacy(PaywallData p0, PaywallTemplate p1, PaywallValidationError p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        NonEmptyListKt.nonEmptyListOf(p2, 0);
        new PaywallValidationResult$Legacy(p0, p1, NonEmptyListKt.nonEmptyListOf(..));
        return;
    }

    public PaywallValidationResult$Legacy(PaywallData p0, PaywallTemplate p1, NonEmptyList p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        displayablePaywall = p0;
        template = p1;
        errors = p2;
        return;
    }

    public PaywallValidationResult$Legacy(PaywallData p0, PaywallTemplate p1, NonEmptyList p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        new PaywallValidationResult$Legacy(p0, p1, 0);
        return;
    }

    public static PaywallValidationResult$Legacy copy$default(PaywallValidationResult$Legacy p0, PaywallData p1, PaywallTemplate p2, NonEmptyList p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(displayablePaywall, template, errors);
        return PaywallValidationResult$Legacy.copy(..);
    }

    public final PaywallData component1() {
        return displayablePaywall;
    }

    public final PaywallTemplate component2() {
        return template;
    }

    public final NonEmptyList component3() {
        return errors;
    }

    public final PaywallValidationResult$Legacy copy(PaywallData p0, PaywallTemplate p1, NonEmptyList p2) {
        p0.getClass();
        p1.getClass();
        new PaywallValidationResult$Legacy(p0, p1, p2);
        return new PaywallValidationResult$Legacy(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(displayablePaywall, displayablePaywall);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(template, template)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(errors, errors);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final PaywallData getDisplayablePaywall() {
        return displayablePaywall;
    }

    public NonEmptyList getErrors() {
        return errors;
    }

    public final PaywallTemplate getTemplate() {
        return template;
    }

    public final PaywallWarning getWarning() {
        PaywallValidationResult$Legacy.getErrors();
        if (if-eqz(PaywallValidationResult$Legacy.getErrors(..))) goto L_15;
        NonEmptyList.getHead();
        if (if-eqz(NonEmptyList.getHead(..))) goto L_15;
        PaywallWarning.Companion.from(NonEmptyList.getHead(..));
        return PaywallWarning$Companion.from(..);
      L_15:
        return 0;
    }

    public int hashCode() {
        displayablePaywall.hashCode();
        template.hashCode();
        if (if-nez(errors)) goto L_17;
      L_17:
        0.hashCode();
      L_1b:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Legacy(displayablePaywall=");
        new StringBuilder(..).append(displayablePaywall);
        new StringBuilder(..).append(", template=");
        new StringBuilder(..).append(template);
        new StringBuilder(..).append(", errors=");
        new StringBuilder(..).append(errors);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallWarning$Companion {
    private PaywallWarning$Companion() {
        new Object();
        return;
    }

    public PaywallWarning$Companion(DefaultConstructorMarker p0) {
        new PaywallWarning$Companion();
        return;
    }

    public final PaywallWarning from(PaywallValidationError p0) {
        p0.getClass();
        if (if-eqz(this)) goto L_f;
        new PaywallWarning$NoPaywall("unknown");
        return new PaywallWarning$NoPaywall(..);
      L_f:
        if (if-eqz(new PaywallWarning$NoPaywall(..))) goto L_1f;
        p0.getTemplateName();
        new PaywallWarning$InvalidTemplate(PaywallValidationError$InvalidTemplate.getTemplateName(..));
        return new PaywallWarning$InvalidTemplate(..);
      L_1f:
        if (if-eqz(new PaywallWarning$InvalidTemplate(..))) goto L_2f;
        PaywallValidationError$InvalidVariables.getUnrecognizedVariables();
        new PaywallWarning$InvalidVariables(PaywallValidationError$InvalidVariables.getUnrecognizedVariables(..));
        return new PaywallWarning$InvalidVariables(..);
      L_2f:
        if (if-eqz(new PaywallWarning$InvalidVariables(..))) goto L_3f;
        PaywallValidationError$InvalidIcons.getInvalidIcons();
        new PaywallWarning$InvalidIcons(PaywallValidationError$InvalidIcons.getInvalidIcons(..));
        return new PaywallWarning$InvalidIcons(..);
      L_3f:
        if (if-eqz(new PaywallWarning$InvalidIcons(..))) goto L_46;
        return PaywallWarning$MissingTiers.INSTANCE;
      L_46:
        if (if-eqz(PaywallWarning$MissingTiers.INSTANCE)) goto L_62;
        PaywallValidationError$MissingTierConfigurations.getTierIds();
        CollectionsKt.O(PaywallValidationError$MissingTierConfigurations.getTierIds(..));
        if (if-nez(CollectionsKt.O(..))) goto L_5d;
      L_5d:
      L_5e:
        new PaywallWarning$MissingTier(CollectionsKt.O(..));
        return new PaywallWarning$MissingTier(..);
      L_62:
        if (if-eqz(new PaywallWarning$MissingTier(..))) goto L_69;
      L_69:
      L_6b:
        if (if-eqz(1)) goto L_6f;
      L_6f:
      L_71:
        if (if-eqz(1)) goto L_75;
      L_75:
      L_77:
        if (if-eqz(1)) goto L_7a;
      L_7a:
      L_7c:
        if (if-eqz(1)) goto L_81;
        return PaywallWarning$MissingLocalization.INSTANCE;
      L_81:
        CollectionsKt.O(..).getMessage();
        if (if-nez(Throwable.getMessage(..))) goto L_8b;
      L_8b:
        new PaywallWarning$Other("Unknown error");
        return new PaywallWarning$Other(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning$InvalidIcons
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallWarning$InvalidIcons extends PaywallWarning {
    public static final int $stable = 8;
    private final Set icons;

    public PaywallWarning$InvalidIcons(Set p0) {
        p0.getClass();
        new PaywallWarning(0);
        icons = p0;
        return;
    }

    public static PaywallWarning$InvalidIcons copy$default(PaywallWarning$InvalidIcons p0, Set p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(icons);
        return PaywallWarning$InvalidIcons.copy(..);
    }

    public final Set component1() {
        return icons;
    }

    public final PaywallWarning$InvalidIcons copy(Set p0) {
        p0.getClass();
        new PaywallWarning$InvalidIcons(p0);
        return new PaywallWarning$InvalidIcons(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(icons, icons);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Set getIcons() {
        return icons;
    }

    public int hashCode() {
        icons.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("InvalidIcons(icons=");
        new StringBuilder(..).append(icons);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning$InvalidTemplate
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallWarning$InvalidTemplate extends PaywallWarning {
    public static final int $stable;
    private final String templateName;

    public PaywallWarning$InvalidTemplate(String p0) {
        p0.getClass();
        new PaywallWarning(0);
        templateName = p0;
        return;
    }

    public static PaywallWarning$InvalidTemplate copy$default(PaywallWarning$InvalidTemplate p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(templateName);
        return PaywallWarning$InvalidTemplate.copy(..);
    }

    public final String component1() {
        return templateName;
    }

    public final PaywallWarning$InvalidTemplate copy(String p0) {
        p0.getClass();
        new PaywallWarning$InvalidTemplate(p0);
        return new PaywallWarning$InvalidTemplate(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning$InvalidVariables
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallWarning$InvalidVariables extends PaywallWarning {
    public static final int $stable = 8;
    private final Set variables;

    public PaywallWarning$InvalidVariables(Set p0) {
        p0.getClass();
        new PaywallWarning(0);
        variables = p0;
        return;
    }

    public static PaywallWarning$InvalidVariables copy$default(PaywallWarning$InvalidVariables p0, Set p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(variables);
        return PaywallWarning$InvalidVariables.copy(..);
    }

    public final Set component1() {
        return variables;
    }

    public final PaywallWarning$InvalidVariables copy(Set p0) {
        p0.getClass();
        new PaywallWarning$InvalidVariables(p0);
        return new PaywallWarning$InvalidVariables(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(variables, variables);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Set getVariables() {
        return variables;
    }

    public int hashCode() {
        Object.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("InvalidVariables(variables=");
        new StringBuilder(..).append(variables);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning$MissingLocalization
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallWarning$MissingLocalization extends PaywallWarning {
    public static final int $stable;
    public static final PaywallWarning$MissingLocalization INSTANCE;

    static <clinit>() {
        new PaywallWarning$MissingLocalization();
        INSTANCE = new PaywallWarning$MissingLocalization(..);
        return;
    }

    private PaywallWarning$MissingLocalization() {
        new PaywallWarning(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning$MissingTier
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallWarning$MissingTier extends PaywallWarning {
    public static final int $stable;
    private final String tierId;

    public PaywallWarning$MissingTier(String p0) {
        p0.getClass();
        new PaywallWarning(0);
        tierId = p0;
        return;
    }

    public static PaywallWarning$MissingTier copy$default(PaywallWarning$MissingTier p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(tierId);
        return PaywallWarning$MissingTier.copy(..);
    }

    public final String component1() {
        return tierId;
    }

    public final PaywallWarning$MissingTier copy(String p0) {
        p0.getClass();
        new PaywallWarning$MissingTier(p0);
        return new PaywallWarning$MissingTier(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(tierId, tierId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getTierId() {
        return tierId;
    }

    public int hashCode() {
        tierId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("MissingTier(tierId=");
        sx2.r(new StringBuilder(..), tierId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning$MissingTierName
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallWarning$MissingTierName extends PaywallWarning {
    public static final int $stable;
    private final String tierId;

    public PaywallWarning$MissingTierName(String p0) {
        p0.getClass();
        new PaywallWarning(0);
        tierId = p0;
        return;
    }

    public static PaywallWarning$MissingTierName copy$default(PaywallWarning$MissingTierName p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(tierId);
        return PaywallWarning$MissingTierName.copy(..);
    }

    public final String component1() {
        return tierId;
    }

    public final PaywallWarning$MissingTierName copy(String p0) {
        p0.getClass();
        new PaywallWarning$MissingTierName(p0);
        return new PaywallWarning$MissingTierName(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(tierId, tierId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getTierId() {
        return tierId;
    }

    public int hashCode() {
        tierId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("MissingTierName(tierId=");
        sx2.r(new StringBuilder(..), tierId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning$MissingTiers
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallWarning$MissingTiers extends PaywallWarning {
    public static final int $stable;
    public static final PaywallWarning$MissingTiers INSTANCE;

    static <clinit>() {
        new PaywallWarning$MissingTiers();
        INSTANCE = new PaywallWarning$MissingTiers(..);
        return;
    }

    private PaywallWarning$MissingTiers() {
        new PaywallWarning(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning$NoOffering
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallWarning$NoOffering extends PaywallWarning {
    public static final int $stable;
    public static final PaywallWarning$NoOffering INSTANCE;

    static <clinit>() {
        new PaywallWarning$NoOffering();
        INSTANCE = new PaywallWarning$NoOffering(..);
        return;
    }

    private PaywallWarning$NoOffering() {
        new PaywallWarning(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning$NoPaywall
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallWarning$NoPaywall extends PaywallWarning {
    public static final int $stable;
    private final String offeringId;

    public PaywallWarning$NoPaywall(String p0) {
        p0.getClass();
        new PaywallWarning(0);
        offeringId = p0;
        return;
    }

    public static PaywallWarning$NoPaywall copy$default(PaywallWarning$NoPaywall p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(offeringId);
        return PaywallWarning$NoPaywall.copy(..);
    }

    public final String component1() {
        return offeringId;
    }

    public final PaywallWarning$NoPaywall copy(String p0) {
        p0.getClass();
        new PaywallWarning$NoPaywall(p0);
        return new PaywallWarning$NoPaywall(..);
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
        return 1;
    }

    public final String getOfferingId() {
        return offeringId;
    }

    public int hashCode() {
        offeringId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("NoPaywall(offeringId=");
        sx2.r(new StringBuilder(..), offeringId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning$NoProducts
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallWarning$NoProducts extends PaywallWarning {
    public static final int $stable = 8;
    private final Throwable error;

    public PaywallWarning$NoProducts(Throwable p0) {
        p0.getClass();
        new PaywallWarning(0);
        error = p0;
        return;
    }

    public static PaywallWarning$NoProducts copy$default(PaywallWarning$NoProducts p0, Throwable p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(error);
        return PaywallWarning$NoProducts.copy(..);
    }

    public final Throwable component1() {
        return error;
    }

    public final PaywallWarning$NoProducts copy(Throwable p0) {
        p0.getClass();
        new PaywallWarning$NoProducts(p0);
        return new PaywallWarning$NoProducts(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(error, error);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Throwable getError() {
        return error;
    }

    public int hashCode() {
        error.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("NoProducts(error=");
        new StringBuilder(..).append(error);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallWarning$Other
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class PaywallWarning$Other extends PaywallWarning {
    public static final int $stable;
    private final String message;

    public PaywallWarning$Other(String p0) {
        p0.getClass();
        new PaywallWarning(0);
        message = p0;
        return;
    }

    public static PaywallWarning$Other copy$default(PaywallWarning$Other p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(message);
        return PaywallWarning$Other.copy(..);
    }

    public final String component1() {
        return message;
    }

    public final PaywallWarning$Other copy(String p0) {
        p0.getClass();
        new PaywallWarning$Other(p0);
        return new PaywallWarning$Other(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getMessage() {
        return message;
    }

    public int hashCode() {
        message.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Other(message=");
        sx2.r(new StringBuilder(..), message, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ResolvedOffer$ConfiguredOffer
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class ResolvedOffer$ConfiguredOffer extends ResolvedOffer {
    public static final int $stable = 8;
    private final SubscriptionOption option;

    public ResolvedOffer$ConfiguredOffer(SubscriptionOption p0) {
        p0.getClass();
        new ResolvedOffer(0);
        option = p0;
        return;
    }

    public static ResolvedOffer$ConfiguredOffer copy$default(ResolvedOffer$ConfiguredOffer p0, SubscriptionOption p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(option);
        return ResolvedOffer$ConfiguredOffer.copy(..);
    }

    public final SubscriptionOption component1() {
        return option;
    }

    public final ResolvedOffer$ConfiguredOffer copy(SubscriptionOption p0) {
        p0.getClass();
        new ResolvedOffer$ConfiguredOffer(p0);
        return new ResolvedOffer$ConfiguredOffer(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(option, option);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final SubscriptionOption getOption() {
        return option;
    }

    public int hashCode() {
        option.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ConfiguredOffer(option=");
        new StringBuilder(..).append(option);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ResolvedOffer$NoConfiguration
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class ResolvedOffer$NoConfiguration extends ResolvedOffer {
    public static final int $stable = 8;
    private final SubscriptionOption option;

    public ResolvedOffer$NoConfiguration(SubscriptionOption p0) {
        new ResolvedOffer(0);
        option = p0;
        return;
    }

    public static ResolvedOffer$NoConfiguration copy$default(ResolvedOffer$NoConfiguration p0, SubscriptionOption p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(option);
        return ResolvedOffer$NoConfiguration.copy(..);
    }

    public final SubscriptionOption component1() {
        return option;
    }

    public final ResolvedOffer$NoConfiguration copy(SubscriptionOption p0) {
        new ResolvedOffer$NoConfiguration(p0);
        return new ResolvedOffer$NoConfiguration(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(option, option);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final SubscriptionOption getOption() {
        return option;
    }

    public int hashCode() {
        if (if-nez(option)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("NoConfiguration(option=");
        new StringBuilder(..).append(option);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ResolvedOffer$OfferNotFound
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class ResolvedOffer$OfferNotFound extends ResolvedOffer {
    public static final int $stable = 8;
    private final String configuredOfferId;
    private final SubscriptionOption fallbackOption;

    public ResolvedOffer$OfferNotFound(String p0, SubscriptionOption p1) {
        p0.getClass();
        new ResolvedOffer(0);
        configuredOfferId = p0;
        fallbackOption = p1;
        return;
    }

    public static ResolvedOffer$OfferNotFound copy$default(ResolvedOffer$OfferNotFound p0, String p1, SubscriptionOption p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(configuredOfferId, fallbackOption);
        return ResolvedOffer$OfferNotFound.copy(..);
    }

    public final String component1() {
        return configuredOfferId;
    }

    public final SubscriptionOption component2() {
        return fallbackOption;
    }

    public final ResolvedOffer$OfferNotFound copy(String p0, SubscriptionOption p1) {
        p0.getClass();
        new ResolvedOffer$OfferNotFound(p0, p1);
        return new ResolvedOffer$OfferNotFound(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(configuredOfferId, configuredOfferId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(fallbackOption, fallbackOption);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getConfiguredOfferId() {
        return configuredOfferId;
    }

    public final SubscriptionOption getFallbackOption() {
        return fallbackOption;
    }

    public int hashCode() {
        configuredOfferId.hashCode();
        if (if-nez(fallbackOption)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("OfferNotFound(configuredOfferId=");
        new StringBuilder(..).append(configuredOfferId);
        new StringBuilder(..).append(", fallbackOption=");
        new StringBuilder(..).append(fallbackOption);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.ResourceProvider$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class ResourceProvider$Companion {
    static final ResourceProvider$Companion $$INSTANCE;
    private static final List ASSETS_FONTS_DIRS;

    static <clinit>() {
        new ResourceProvider$Companion();
        $$INSTANCE = new ResourceProvider$Companion(..);
        b.j(ResourceProvider$Companion.<init>(..));
        ASSETS_FONTS_DIRS = b.j(..);
        return;
    }

    private ResourceProvider$Companion() {
        new Object();
        return;
    }

    public final List getASSETS_FONTS_DIRS() {
        return ResourceProvider$Companion.ASSETS_FONTS_DIRS;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.Result$Error
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class Result$Error extends Result {
    public static final int $stable;
    private final Object value;

    public Result$Error(Object p0) {
        new Result(0);
        value = p0;
        return;
    }

    public final Object getValue() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.Result$Success
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class Result$Success extends Result {
    public static final int $stable;
    private final Object value;

    public Result$Success(Object p0) {
        new Result(0);
        value = p0;
        return;
    }

    public final Object getValue() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.SdkConfigurationState$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class SdkConfigurationState$Companion {
    private SdkConfigurationState$Companion() {
        new Object();
        return;
    }

    public SdkConfigurationState$Companion(DefaultConstructorMarker p0) {
        new SdkConfigurationState$Companion();
        return;
    }

    public final SdkConfigurationState from(PurchasesConfiguration p0) {
        p0.getClass();
        p0.getApiKey();
        p0.getAppUserID();
        p0.getPurchasesAreCompletedBy();
        p0.getShowInAppMessagesAutomatically();
        p0.getStore();
        p0.getDiagnosticsEnabled();
        p0.getVerificationMode();
        p0.getDangerousSettings();
        p0.getPendingTransactionsForPrepaidPlansEnabled();
        new SdkConfigurationState(PurchasesConfiguration.getApiKey(..), PurchasesConfiguration.getAppUserID(..), PurchasesConfiguration.getPurchasesAreCompletedBy(..), PurchasesConfiguration.getShowInAppMessagesAutomatically(..), PurchasesConfiguration.getStore(..), PurchasesConfiguration.getDiagnosticsEnabled(..), PurchasesConfiguration.getVerificationMode(..), PurchasesConfiguration.getDangerousSettings(..), PurchasesConfiguration.getPendingTransactionsForPrepaidPlansEnabled(..));
        return new SdkConfigurationState(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.helpers.SdkConfigurationState$Creator
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.helpers;

public final class SdkConfigurationState$Creator {
    public SdkConfigurationState$Creator() {
        new Object();
        return;
    }

    public final SdkConfigurationState createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readString();
        p0.readString();
        p0.readString();
        PurchasesAreCompletedBy.valueOf(Parcel.readString(..));
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_20;
      L_20:
      L_21:
        p0.readString();
        Store.valueOf(Parcel.readString(..));
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_33;
      L_33:
      L_36:
        p0.readString();
        EntitlementVerificationMode.valueOf(Parcel.readString(..));
        SdkConfigurationState.class.getClassLoader();
        p0.readParcelable(Class.getClassLoader(..));
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_55;
      L_55:
      L_58:
        new SdkConfigurationState(Parcel.readString(..), Parcel.readString(..), PurchasesAreCompletedBy.valueOf(..), 1, 1, 1, Parcel.readParcelable(..), Store.valueOf(..), 1);
        return new SdkConfigurationState(..);
    }

    public Object createFromParcel(Parcel p0) {
        SdkConfigurationState$Creator.createFromParcel(p0);
        return SdkConfigurationState$Creator.createFromParcel(..);
    }

    public final SdkConfigurationState[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        SdkConfigurationState$Creator.newArray(p0);
        return SdkConfigurationState$Creator.newArray(..);
    }

}

