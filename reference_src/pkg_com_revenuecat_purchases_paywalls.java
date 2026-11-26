// Package bundle: com.revenuecat.purchases.paywalls (46 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.ColorUtilsKt
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class ColorUtilsKt {
    private static final int ALPHA_MATCH_GROUP_INDEX = 4;
    private static final int ALPHA_SHIFT_BITS = 24;
    private static final String DEFAULT_ALPHA_HEX = "FF";
    private static final int GREEN_SHIFT_BITS = 8;
    private static final int HEX_RADIX = 16;
    private static final int RED_SHIFT_BITS = 16;
    private static final Regex rgbaColorRegex;

    static <clinit>() {
        new Regex("^#([A-Fa-f0-9]{2})([A-Fa-f0-9]{2})([A-Fa-f0-9]{2})([A-Fa-f0-9]{2})?$");
        rgbaColorRegex = new Regex(..);
        return;
    }

    public static final int colorInt(int p0, int p1, int p2, int p3) {
        return p0;
    }

    public static final int parseRGBAColor(String p0) {
        p0.getClass();
        ColorUtilsKt.rgbaColorRegex.d(p0);
        if (if-eqz(Regex.d(..))) goto L_7c;
        Regex.d(..).a();
        d.b();
        cn3.b(..).get(1);
        d.b();
        cn3.b(..).get(2);
        d.b();
        cn3.b(..).get(3);
        Regex.d(..).b();
        CollectionsKt.P(4, cn3.b(..));
        if (if-eqz(CollectionsKt.P(..))) goto L_4e;
        StringsKt.N(CollectionsKt.P(..));
        if (if-eqz(StringsKt.N(..))) goto L_4f;
      L_4e:
      L_4f:
        if (if-nez(0)) goto L_55;
      L_55:
        CharsKt.checkRadix(16);
        Integer.parseInt("FF", CharsKt.checkRadix(..));
        CharsKt.checkRadix(16);
        Integer.parseInt(bn3.get(..), CharsKt.checkRadix(..));
        CharsKt.checkRadix(16);
        Integer.parseInt(bn3.get(..), CharsKt.checkRadix(..));
        CharsKt.checkRadix(16);
        Integer.parseInt(bn3.get(..), CharsKt.checkRadix(..));
        ColorUtilsKt.colorInt(Integer.parseInt(..), Integer.parseInt(..), Integer.parseInt(..), Integer.parseInt(..));
        return ColorUtilsKt.colorInt(..);
      L_7c:
        Color.parseColor(ColorUtilsKt.colorInt(..));
        return Color.parseColor(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.DownloadedFont
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class DownloadedFont {
    private final File file;
    private final FontStyle style;
    private final int weight;

    public DownloadedFont(int p0, FontStyle p1, File p2) {
        p1.getClass();
        p2.getClass();
        new Object();
        weight = p0;
        style = p1;
        file = p2;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(weight, weight)) goto L_13;
        return 0;
      L_13:
        if (if-eq(style, style)) goto L_1a;
        return 0;
      L_1a:
        Intrinsics.c(file, file);
        if (if-nez(Intrinsics.c(..))) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final File getFile() {
        return file;
    }

    public final FontStyle getStyle() {
        return style;
    }

    public final int getWeight() {
        return weight;
    }

    public int hashCode() {
        style.hashCode();
        file.hashCode();
        return File.hashCode(..);
    }

    public String toString() {
        new StringBuilder("DownloadedFont(weight=");
        new StringBuilder(..).append(weight);
        new StringBuilder(..).append(", style=");
        new StringBuilder(..).append(style);
        new StringBuilder(..).append(", file=");
        new StringBuilder(..).append(file);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.DownloadedFontFamily
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class DownloadedFontFamily {
    private final String family;
    private final List fonts;

    public DownloadedFontFamily(String p0, List p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        family = p0;
        fonts = p1;
        return;
    }

    public DownloadedFontFamily(String p0, List p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        new DownloadedFontFamily(p0, EmptyList.d);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(family, family);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(fonts, fonts);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getFamily() {
        return family;
    }

    public final List getFonts() {
        return fonts;
    }

    public int hashCode() {
        family.hashCode();
        fonts.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("DownloadedFontFamily(family=");
        new StringBuilder(..).append(family);
        new StringBuilder(..).append(", fonts=");
        db0.q(new StringBuilder(..), fonts, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.EmptyStringToNullSerializer
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class EmptyStringToNullSerializer {
    public static final EmptyStringToNullSerializer INSTANCE;
    private static final KSerializer delegate;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new EmptyStringToNullSerializer();
        INSTANCE = new EmptyStringToNullSerializer(..);
        np3.H0(yv5.a);
        np3.H(bw5.a);
        delegate = np3.H(..);
        vb4.c("EmptyStringToNullSerializer", at4.j);
        descriptor = vb4.c(..);
        return;
    }

    private EmptyStringToNullSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        EmptyStringToNullSerializer.deserialize(p0);
        return EmptyStringToNullSerializer.deserialize(..);
    }

    public String deserialize(Decoder p0) {
        p0.getClass();
        EmptyStringToNullSerializer.delegate.deserialize(p0);
        if (if-eqz(KSerializer.deserialize(..))) goto L_15;
        StringsKt.N(KSerializer.deserialize(..));
        if (if-nez(StringsKt.N(..))) goto L_15;
        return KSerializer.deserialize(..);
      L_15:
        return 0;
    }

    public SerialDescriptor getDescriptor() {
        return EmptyStringToNullSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        EmptyStringToNullSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, String p1) {
        p0.getClass();
        if (if-nez(p1)) goto L_b;
        p0.g0("");
        return;
      L_b:
        p0.g0(p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.FontLoader
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class FontLoader {
    private final y63 cacheDirectory$delegate;
    private final Map cachedFontFamilyByFamilyName;
    private final Map cachedFontFamilyByFontInfo;
    private final Context context;
    private final Map fontInfosForHash;
    private AtomicBoolean hasCheckedFoldersExist;
    private final CoroutineScope ioScope;
    private final Object lock;
    private final File providedCacheDir;
    private final UrlConnectionFactory urlConnectionFactory;

    public FontLoader(Context p0, File p1, CoroutineScope p2, UrlConnectionFactory p3) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        context = p0;
        providedCacheDir = p1;
        ioScope = p2;
        urlConnectionFactory = p3;
        new AtomicBoolean(0);
        hasCheckedFoldersExist = new AtomicBoolean(..);
        new FontLoader$cacheDirectory$2(new Object(..));
        a.a(LazyThreadSafetyMode.d, new FontLoader$cacheDirectory$2(..));
        cacheDirectory$delegate = a.a(..);
        new LinkedHashMap();
        fontInfosForHash = new LinkedHashMap(..);
        new Object();
        lock = new Object(..);
        new LinkedHashMap();
        cachedFontFamilyByFontInfo = new LinkedHashMap(..);
        new LinkedHashMap();
        cachedFontFamilyByFamilyName = new LinkedHashMap(..);
        return;
    }

    public FontLoader(Context p0, File p1, CoroutineScope p2, UrlConnectionFactory p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        if (if-eqz(p5)) goto L_1b;
        SupervisorKt.b();
        e.c(SupervisorKt.b(..), DefaultIoScheduler.e);
        CoroutineScopeKt.a(e.c(..));
      L_1b:
        if (if-eqz(p4)) goto L_24;
        new DefaultUrlConnectionFactory();
      L_24:
        new FontLoader(p0, 0, CoroutineScopeKt.a(..), new DefaultUrlConnectionFactory(..));
        return;
    }

    public static final void access$addFileToCache(FontLoader p0, String p1, File p2) {
        p0.addFileToCache(p1, p2);
        return;
    }

    public static final boolean access$ensureFoldersExist(FontLoader p0, File p1) {
        p0.ensureFoldersExist(p1);
        return FontLoader.ensureFoldersExist(..);
    }

    public static final File access$getCacheDirectory(FontLoader p0) {
        p0.getCacheDirectory();
        return FontLoader.getCacheDirectory(..);
    }

    public static final Context access$getContext$p(FontLoader p0) {
        return context;
    }

    public static final Map access$getFontInfosForHash$p(FontLoader p0) {
        return fontInfosForHash;
    }

    public static final Object access$getLock$p(FontLoader p0) {
        return lock;
    }

    public static final File access$getProvidedCacheDir$p(FontLoader p0) {
        return providedCacheDir;
    }

    public static final Object access$performDownloadAndCache-yxL6bBk(FontLoader p0, String p1, String p2, String p3, String p4, File p5) {
        p0.performDownloadAndCache-yxL6bBk(p1, p2, p3, p4, p5);
        return FontLoader.performDownloadAndCache-yxL6bBk(..);
    }

    private final void addFileToCache(String p0, File p1) {
        fontInfosForHash.get(p0);
        if (if-nez(Map.get(..))) goto L_13;
      L_13:
        EmptySet.d.iterator();
      L_17:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c6;
        Set.iterator(..).next();
        Iterator.next(..).getFamily();
        cachedFontFamilyByFontInfo.get(Iterator.next(..));
        if (if-eqz(Map.get(..))) goto L_70;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_17;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder();
        new StringBuilder(..).append("Font already cached for ");
        new StringBuilder(..).append(DownloadableFontInfo.getFamily(..));
        new StringBuilder(..).append(". Skipping download.");
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), StringBuilder.toString(..));
      L_70:
        cachedFontFamilyByFamilyName.get(StringBuilder.toString(..));
        if (if-eqz(Map.get(..))) goto L_a4;
        Map.get(..).getFamily();
        Map.get(..).getFonts();
        StringBuilder.toString(..).getWeight();
        StringBuilder.toString(..).getStyle();
        new DownloadedFont(DownloadableFontInfo.getWeight(..), DownloadableFontInfo.getStyle(..), p1);
        CollectionsKt.b0(DownloadedFontFamily.getFonts(..), new DownloadedFont(..));
        new DownloadedFontFamily(DownloadedFontFamily.getFamily(..), CollectionsKt.b0(..));
        cachedFontFamilyByFamilyName.put(StringBuilder.toString(..), new DownloadedFontFamily(..));
        cachedFontFamilyByFontInfo.put(StringBuilder.toString(..), StringBuilder.toString(..));
      L_a4:
        StringBuilder.toString(..).getWeight();
        StringBuilder.toString(..).getStyle();
        new DownloadedFont(DownloadableFontInfo.getWeight(..), DownloadableFontInfo.getStyle(..), p1);
        a.c(new DownloadedFont(..));
        new DownloadedFontFamily(StringBuilder.toString(..), a.c(..));
        cachedFontFamilyByFontInfo.put(StringBuilder.toString(..), StringBuilder.toString(..));
        cachedFontFamilyByFamilyName.put(StringBuilder.toString(..), new DownloadedFontFamily(..));
      L_c6:
        fontInfosForHash.remove(p0);
        return;
      L_d0:
        throw Map.remove(..);
    }

    private final boolean ensureFoldersExist(File p0) {
        hasCheckedFoldersExist.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_a;
        return 1;
      L_a:
        p0.exists();
        if (if-nez(File.exists(..))) goto L_35;
        p0.mkdirs();
        if (if-nez(File.mkdirs(..))) goto L_35;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Unable to create cache directory for remote fonts: ");
        p0.getAbsolutePath();
        new StringBuilder(..).append(File.getAbsolutePath(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
      L_33:
      L_35:
        StringBuilder.toString(..).isDirectory();
        if (if-nez(File.isDirectory(..))) goto L_55;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Remote fonts cache path exists but is not a directory: ");
        StringBuilder.toString(..).getAbsolutePath();
        new StringBuilder(..).append(File.getAbsolutePath(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
      L_55:
        hasCheckedFoldersExist.set(new StringBuilder(..));
        return new StringBuilder(..);
    }

    private final File getCacheDirectory() {
        cacheDirectory$delegate.getValue();
        return y63.getValue(..);
    }

    private final Object performDownloadAndCache-yxL6bBk(String p0, String p1, String p2, String p3, File p4) {
        sx2.h(46, p2, p3);
        new File(p4, sx2.h(..));
        new StringBuilder(".");
        new StringBuilder(..).append(p3);
        new StringBuilder(..).toString();
        File.createTempFile("rc_paywall_font_download_", StringBuilder.toString(..), p4);
        File.createTempFile(..).getClass();
        UrlConnectionFactoryKt.downloadToFile(urlConnectionFactory, p0, File.createTempFile(..), "paywall font");
        tu1.a(File.createTempFile(..));
        UtilsKt.md5Hex(tu1.a(..));
        d.n(UtilsKt.md5Hex(..), p1, 1);
        if (if-nez(d.n(..))) goto L_81;
        File.createTempFile(..).delete();
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Downloaded font file is corrupt for ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(". expected=");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(", actual=");
        new StringBuilder(..).append(UtilsKt.md5Hex(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        new StringBuilder("Downloaded font file is corrupt for ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new IOException(StringBuilder.toString(..));
        b.a(new IOException(..));
        return b.a(..);
      L_81:
        File.createTempFile(..).renameTo(new File(..));
        if (if-nez(File.renameTo(..))) goto L_8d;
        vu1.e(File.createTempFile(..), new File(..));
        File.createTempFile(..).delete();
      L_8d:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_be;
        new StringBuilder(". expected=");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder(new StringBuilder(..));
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        LogHandler.d(StringBuilder.toString(..), StringBuilder.toString(..));
      L_be:
        return new File(..);
      L_c1:
        File.createTempFile(..).exists();
        if (if-eqz(File.exists(..))) goto L_ca;
        File.createTempFile(..).delete();
      L_ca:
        LogWrapperKt.getCurrentLogHandler();
        g.l("Error downloading font from ", p0, ": ");
        Result.e.getMessage();
        g.l(..).append(Throwable.getMessage(..));
        g.l(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        b.a(Result.e);
        return b.a(..);
    }

    private final void startFontDownload(DownloadableFontInfo p0) {
        p0.getUrl();
        p0.getExpectedMd5();
        new FontLoader$startFontDownload$1(this, DownloadableFontInfo.getUrl(..), DownloadableFontInfo.getExpectedMd5(..), p0, 0);
        BuildersKt.d(ioScope, 0, 0, new FontLoader$startFontDownload$1(..), 3);
        return;
    }

    public final DownloadedFontFamily getCachedFontFamilyOrStartDownload(UiConfig$AppConfig$FontsConfig$FontInfo$Name p0) {
        p0.getClass();
        DownloadableFontInfoKt.toDownloadableFontInfo(p0);
        if (if-eqz(v0)) goto L_db;
        Result$Success.getValue();
        new Object();
        cachedFontFamilyByFontInfo.get(Result$Success.getValue(..));
        cachedFontFamilyByFamilyName.get(Map.get(..));
        d = Map.get(..);
        if (if-eqz(Map.get(..))) goto L_d4;
        Map.get(..).getFonts();
        if (if-eqz(DownloadedFontFamily.getFonts(..))) goto L_3f;
        DownloadedFontFamily.getFonts(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_3f;
      L_3f:
        DownloadedFontFamily.getFonts(..).iterator();
      L_43:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_cf;
        Iterable.iterator(..).next();
        Iterator.next(..).getFile();
        DownloadedFont.getFile(..).exists();
        if (if-nez(File.exists(..))) goto L_43;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_94;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Cached font files missing for ");
        d.getFamily();
        new StringBuilder(..).append(DownloadedFontFamily.getFamily(..));
        new StringBuilder(..).append(", re-downloading");
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_94:
        d.getFamily();
        cachedFontFamilyByFamilyName.get(DownloadedFontFamily.getFamily(..));
        if (if-ne(Map.get(..), d)) goto L_cb;
        d.getFamily();
        cachedFontFamilyByFamilyName.remove(DownloadedFontFamily.getFamily(..));
        cachedFontFamilyByFontInfo.entrySet();
        new FontLoader$getCachedFontFamilyOrStartDownload$4$1(new Object(..));
        Map.entrySet(..).getClass();
        sk0.w(Map.entrySet(..), new FontLoader$getCachedFontFamilyOrStartDownload$4$1(..), 1);
      L_cb:
      L_cd:
        throw this;
      L_cf:
        return d;
      L_d4:
        d.startFontDownload(Result$Success.getValue(..));
        return 0;
        throw d;
      L_db:
        if (if-eqz(d)) goto L_f1;
        LogWrapperKt.getCurrentLogHandler();
        Result$Success.getValue(..).getValue();
        LogHandler.e("[Purchases] - ERROR", Result$Error.getValue(..), 0);
        return 0;
      L_f1:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.OfferingFontPreDownloader
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class OfferingFontPreDownloader {
    private final List assetsFontsDirs;
    private final Context context;
    private final FontLoader fontLoader;
    private final Set genericFonts;

    public OfferingFontPreDownloader(Context p0, FontLoader p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        context = p0;
        fontLoader = p1;
        b.j(Object.<init>(..));
        assetsFontsDirs = b.j(..);
        yp.P(v2);
        genericFonts = yp.P(..);
        return;
    }

    private final String getAssetFontPath(Context p0, String p1) {
        d.m(p1, ".ttf", 0);
        if (if-eqz(d.m(..))) goto L_a;
      L_a:
        p1.concat(".ttf");
      L_e:
        assetsFontsDirs.iterator();
      L_14:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4a;
        Iterable.iterator(..).next();
        p0.getResources();
        Context.getResources(..).getAssets();
        Resources.getAssets(..).list(Iterator.next(..));
        if (if-eqz(AssetManager.list(..))) goto L_48;
      L_31:
        if (if-ge(0, v4)) goto L_3f;
        Intrinsics.c(v6, String.concat(..));
        if (if-eqz(Intrinsics.c(..))) goto L_3c;
      L_3c:
      L_3f:
      L_40:
        if (if-eqz(0)) goto L_48;
        sx2.h(47, Iterator.next(..), 0);
      L_48:
        if (if-eqz(sx2.h(..))) goto L_14;
      L_4a:
        return sx2.h(..);
    }

    private final int getResourceIdentifier(Context p0, String p1, String p2) {
        p0.getResources();
        p0.getPackageName();
        Context.getResources(..).getIdentifier(p1, p2, Context.getPackageName(..));
        return Resources.getIdentifier(..);
    }

    private final boolean isBundled(UiConfig$AppConfig$FontsConfig$FontInfo$Name p0) {
        p0.getValue();
        CharSequence.length();
        if (if-nez(CharSequence.length(..))) goto L_c;
        return 0;
      L_c:
        p0.getValue();
        genericFonts.contains(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        if (if-eqz(Set.contains(..))) goto L_1a;
        return 1;
      L_1a:
        p0.getValue();
        OfferingFontPreDownloader.getResourceIdentifier(context, UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..), "font");
        if (if-nez(OfferingFontPreDownloader.getResourceIdentifier(..))) goto L_36;
        p0.getValue();
        OfferingFontPreDownloader.getAssetFontPath(context, UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        if (if-eqz(OfferingFontPreDownloader.getAssetFontPath(..))) goto L_35;
      L_35:
        return 0;
      L_36:
        return 1;
    }

    public final void preDownloadFontsIfNeeded(Collection p0) {
        p0.getClass();
        ok0.p(p0, 10);
        new ArrayList(ok0.p(..));
        p0.iterator();
      L_14:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_28;
        Iterable.iterator(..).next();
        Iterator.next(..).getAndroid();
        new ArrayList(..).add(UiConfig$AppConfig$FontsConfig.getAndroid(..));
      L_28:
        new ArrayList();
        new ArrayList(..).iterator();
      L_31:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_43;
        Iterable.iterator(..).next();
        if (if-eqz(v2)) goto L_31;
        new ArrayList(..).add(Iterator.next(..));
      L_43:
        new ArrayList();
        new ArrayList(..).iterator();
      L_4c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6b;
        Iterable.iterator(..).next();
        DownloadableFontInfoKt.toDownloadableFontInfo(Iterator.next(..));
        if (if-eqz(DownloadableFontInfoKt.toDownloadableFontInfo(..))) goto L_4c;
        OfferingFontPreDownloader.isBundled(Iterator.next(..));
        if (if-nez(OfferingFontPreDownloader.isBundled(..))) goto L_4c;
        new ArrayList(..).add(Iterator.next(..));
      L_6b:
        new ArrayList();
        new ArrayList(..).iterator();
      L_74:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b0;
        Iterable.iterator(..).next();
        Iterator.next(..).getUrl();
        new URL(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getUrl(..));
        new ArrayList(..).add(Iterator.next(..));
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Malformed URL for font: ");
        Iterator.next(..).getValue();
        new StringBuilder(..).append(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        new StringBuilder(..).append(". Skipping download.");
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), Iterator.next(..));
      L_b0:
        new ArrayList(..).iterator();
      L_b4:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c6;
        List.iterator(..).next();
        fontLoader.getCachedFontFamilyOrStartDownload(Iterator.next(..));
      L_c6:
        return;
    }

    public final void preDownloadOfferingFontsIfNeeded(Offerings p0) {
        p0.getClass();
        p0.getAll();
        Offerings.getAll(..).values();
        Map.values(..).iterator();
      L_11:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3c;
        Iterable.iterator(..).next();
        Iterator.next(..).getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_3a;
        Offering.getPaywallComponents(..).getUiConfig();
        if (if-eqz(Offering$PaywallComponents.getUiConfig(..))) goto L_3a;
        UiConfig.getApp();
        if (if-eqz(UiConfig.getApp(..))) goto L_3a;
        UiConfig.getApp(..).getFonts();
        if (if-eqz(UiConfig$AppConfig.getFonts(..))) goto L_3a;
        UiConfig$AppConfig.getFonts(..).values();
      L_3a:
        if (if-eqz(Map.values(..))) goto L_11;
      L_3c:
        if (if-nez(Map.values(..))) goto L_40;
      L_40:
        OfferingFontPreDownloader.preDownloadFontsIfNeeded(EmptyList.d);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallAssetWarmer
// ============================================================
package com.revenuecat.purchases.paywalls;

public abstract class PaywallAssetWarmer {
    public abstract void prebootWebView(Context p0) {
        // native or abstract
    }

    public abstract void warmImages(Context p0, List p1) {
        // native or abstract
    }

    public abstract void warmWebViewUrls(Context p0, List p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallAssetWarming
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallAssetWarming {
    private static final PaywallAssetWarming$Companion Companion;
    private final Context context;
    private final y63 mainHandler$delegate;
    private final y63 warmer$delegate;

    static <clinit>() {
        new PaywallAssetWarming$Companion(0);
        Companion = new PaywallAssetWarming$Companion(..);
        return;
    }

    public PaywallAssetWarming(Context p0, Function0 p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        context = p0;
        new PaywallAssetWarming$warmer$2(p1);
        a.b(new PaywallAssetWarming$warmer$2(..));
        warmer$delegate = a.b(..);
        a.b(PaywallAssetWarming$mainHandler$2.INSTANCE);
        mainHandler$delegate = a.b(..);
        return;
    }

    public PaywallAssetWarming(Context p0, Function0 p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_b;
        new PaywallAssetWarming$1(PaywallAssetWarming.Companion);
      L_b:
        new PaywallAssetWarming(p0, new PaywallAssetWarming$1(..));
        return;
    }

    public static void a(PaywallAssetWarming p0, PaywallAssetWarmer p1, Collection p2) {
        PaywallAssetWarming.warmWebViewUrls$lambda$12(p0, p1, p2);
        return;
    }

    private final Handler getMainHandler() {
        mainHandler$delegate.getValue();
        return y63.getValue(..);
    }

    private final PaywallAssetWarmer getWarmer() {
        warmer$delegate.getValue();
        return y63.getValue(..);
    }

    private static final void warmWebViewUrls$lambda$12(PaywallAssetWarming p0, PaywallAssetWarmer p1, Collection p2) {
        CollectionsKt.n0(p2);
        p1.warmWebViewUrls(context, CollectionsKt.n0(..));
        b.a(Unit.a);
      L_17:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_28;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Paywalls V2 web_view warming failed.", Result.b(..));
      L_28:
        return;
    }

    public final boolean isAvailable() {
        PaywallAssetWarming.getWarmer();
        if (if-eqz(PaywallAssetWarming.getWarmer(..))) goto L_8;
        return 1;
      L_8:
        return 0;
    }

    public final void prebootWebView() {
        PaywallAssetWarming.getWarmer();
        if (if-nez(PaywallAssetWarming.getWarmer(..))) goto L_7;
      L_7:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_25;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Prebooting the WebView engine for a paywall web_view component.");
      L_25:
        PaywallAssetWarming.getWarmer(..).prebootWebView(context);
        b.a(Unit.a);
      L_36:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_47;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Paywalls V2 WebView preboot failed.", Result.b(..));
      L_47:
        return;
    }

    public final void warmImages(Collection p0) {
        p0.getClass();
        p0.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_a;
      L_a:
        PaywallAssetWarming.getWarmer();
        if (if-nez(PaywallAssetWarming.getWarmer(..))) goto L_11;
      L_11:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_4b;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Pre-downloading ");
        p0.size();
        new StringBuilder(..).append(Collection.size(..));
        new StringBuilder(..).append(" paywall image(s): ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_4b:
        CollectionsKt.n0(p0);
        PaywallAssetWarming.getWarmer(..).warmImages(context, CollectionsKt.n0(..));
        b.a(Unit.a);
      L_62:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_73;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Paywall image warming failed.", Result.b(..));
      L_73:
        return;
    }

    public final void warmWebViewUrls(Collection p0) {
        p0.getClass();
        p0.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_a;
      L_a:
        PaywallAssetWarming.getWarmer();
        if (if-nez(PaywallAssetWarming.getWarmer(..))) goto L_11;
      L_10:
        return;
      L_11:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_4b;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Warming ");
        p0.size();
        new StringBuilder(..).append(Collection.size(..));
        new StringBuilder(..).append(" Paywalls V2 web_view bundle(s): ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_4b:
        PaywallAssetWarming.prebootWebView();
        PaywallAssetWarming.getMainHandler();
        new p3(13);
        e = this;
        i = PaywallAssetWarming.getWarmer(..);
        v = p0;
        VarHandle.storeStoreFence();
        Handler.post(new p3(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallColor
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallColor {
    private final int colorInt;
    private final String stringRepresentation;
    private final Color underlyingColor;

    public PaywallColor(int p0) {
        Integer.valueOf(16777215);
        Arrays.copyOf(v1, 1);
        String.format(Locale.US, "#%06X", Arrays.copyOf(..));
        Color.valueOf(p0);
        new PaywallColor(String.format(..), Color.valueOf(..));
        return;
    }

    public PaywallColor(String p0) {
        p0.getClass();
        ColorUtilsKt.parseRGBAColor(p0);
        Color.valueOf(ColorUtilsKt.parseRGBAColor(..));
        new PaywallColor(p0, Color.valueOf(..));
        return;
    }

    public PaywallColor(String p0, Color p1) {
        p0.getClass();
        new Object();
        stringRepresentation = p0;
        underlyingColor = p1;
        ColorUtilsKt.parseRGBAColor(p0);
        colorInt = ColorUtilsKt.parseRGBAColor(..);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stringRepresentation, stringRepresentation);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(underlyingColor, underlyingColor);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final int getColorInt() {
        return colorInt;
    }

    public final String getStringRepresentation() {
        return stringRepresentation;
    }

    public final Color getUnderlyingColor() {
        return underlyingColor;
    }

    public int hashCode() {
        stringRepresentation.hashCode();
        if (if-nez(underlyingColor)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PaywallColor(stringRepresentation=");
        new StringBuilder(..).append(stringRepresentation);
        new StringBuilder(..).append(", underlyingColor=");
        new StringBuilder(..).append(underlyingColor);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallColorKt
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallColorKt {
    private static final String COLOR_HEX_FORMAT = "#%06X";
    private static final int COLOR_WHITE_HEX = 16777215;

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData {
    private static final KSerializer[] $childSerializers;
    public static final PaywallData$Companion Companion;
    private final URL assetBaseURL;
    private final PaywallData$Configuration config;
    private final String defaultLocale;
    private final String id;
    private final Map localization;
    private final Map localizationByTier;
    private final int revision;
    private final String templateName;
    private final List zeroDecimalPlaceCountries;

    static <clinit>() {
        new PaywallData$Companion(0);
        Companion = new PaywallData$Companion(..);
        new kb2(bw5.a, PaywallData$LocalizedConfiguration$$serializer.INSTANCE, 1);
        new kb2(bw5.a, PaywallData$LocalizedConfiguration$$serializer.INSTANCE, 1);
        new kb2(bw5.a, new kb2(..), 1);
        $childSerializers = 9;
        return;
    }

    public PaywallData(int p0, String p1, String p2, PaywallData$Configuration p3, URL p4, int p5, Map p6, Map p7, List p8, String p9, ih5 p10) {
        if (if-ne(46, p10)) goto L_47;
        new Object();
        if (if-nez(p10)) goto L_11;
        id = 0;
      L_11:
        id = p1;
      L_13:
        templateName = p2;
        config = p3;
        assetBaseURL = p4;
        if (if-nez(p1)) goto L_21;
        revision = 0;
      L_21:
        revision = p5;
      L_23:
        localization = p6;
        if (if-nez(0)) goto L_30;
        c.c();
        localizationByTier = c.c(..);
      L_30:
        localizationByTier = p7;
      L_32:
        if (if-nez(c.c(..))) goto L_3b;
        zeroDecimalPlaceCountries = EmptyList.d;
      L_3b:
        zeroDecimalPlaceCountries = p8;
      L_3d:
        if (if-nez(p0)) goto L_44;
        defaultLocale = 0;
        return;
      L_44:
        defaultLocale = p9;
        return;
      L_47:
        PaywallData$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 46, PaywallData$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallData(String p0, String p1, PaywallData$Configuration p2, URL p3, int p4, Map p5, Map p6, List p7, String p8) {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        new Object();
        id = p0;
        templateName = p1;
        config = p2;
        assetBaseURL = p3;
        revision = p4;
        localization = p5;
        localizationByTier = p6;
        zeroDecimalPlaceCountries = p7;
        defaultLocale = p8;
        return;
    }

    public PaywallData(String p0, String p1, PaywallData$Configuration p2, URL p3, int p4, Map p5, Map p6, List p7, String p8, int p9, DefaultConstructorMarker p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_b;
      L_b:
        if (if-eqz(p10)) goto L_13;
        c.c();
      L_13:
        if (if-eqz(p10)) goto L_19;
      L_19:
        if (if-eqz(p9)) goto L_1e;
      L_1e:
        new PaywallData(0, p1, p2, p3, 0, p5, c.c(..), EmptyList.d, 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return PaywallData.$childSerializers;
    }

    public static PaywallData copy$default(PaywallData p0, String p1, PaywallData$Configuration p2, URL p3, int p4, Map p5, Map p6, List p7, String p8, int p9, Object p10) {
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
        p0.copy(templateName, config, assetBaseURL, revision, localization, localizationByTier, zeroDecimalPlaceCountries, defaultLocale);
        return PaywallData.copy(..);
    }

    public static void getAssetBaseURL$annotations() {
        return;
    }

    public static void getDefaultLocale$annotations() {
        return;
    }

    public static void getLocalization$purchases_defaultsRelease$annotations() {
        return;
    }

    public static void getLocalizationByTier$purchases_defaultsRelease$annotations() {
        return;
    }

    public static void getTemplateName$annotations() {
        return;
    }

    public static void getZeroDecimalPlaceCountries$annotations() {
        return;
    }

    private final Pair tieredConfigForLocales(List p0) {
        p0.iterator();
      L_4:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_20;
        List.iterator(..).next();
        LocaleExtensionsKt.convertToCorrectlyFormattedLocale(Iterator.next(..));
        PaywallData.tieredConfigForLocale(LocaleExtensionsKt.convertToCorrectlyFormattedLocale(..));
        if (if-eqz(PaywallData.tieredConfigForLocale(..))) goto L_4;
        new Pair(LocaleExtensionsKt.convertToCorrectlyFormattedLocale(..), PaywallData.tieredConfigForLocale(..));
        return new Pair(..);
      L_20:
        if (if-eqz(defaultLocale)) goto L_6b;
        localizationByTier.entrySet();
        Map.entrySet(..).iterator();
      L_30:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_52;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        LocaleExtensionsKt.toLocale(Map$Entry.getKey(..));
        LocaleExtensionsKt.toLocale(defaultLocale);
        Intrinsics.c(LocaleExtensionsKt.toLocale(..), LocaleExtensionsKt.toLocale(..));
        if (if-eqz(Intrinsics.c(..))) goto L_30;
      L_52:
      L_53:
        if (if-eqz(0)) goto L_6b;
        0.getKey();
        LocaleExtensionsKt.toLocale(Map$Entry.getKey(..));
        0.getValue();
        new Pair(LocaleExtensionsKt.toLocale(..), Map$Entry.getValue(..));
        return new Pair(..);
      L_6b:
        localizationByTier.entrySet();
        CollectionsKt.M(Map.entrySet(..));
        CollectionsKt.M(..).getKey();
        LocaleExtensionsKt.toLocale(Map$Entry.getKey(..));
        CollectionsKt.M(..).getValue();
        new Pair(LocaleExtensionsKt.toLocale(..), Map$Entry.getValue(..));
        return new Pair(..);
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallData p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9;
      L_9:
        if (if-eqz(id)) goto L_15;
      L_d:
        p1.A(p2, 0, bw5.a, id);
      L_15:
        p1.U(p2, 1, templateName);
        p1.V(p2, 2, PaywallData$Configuration$$serializer.INSTANCE, config);
        p1.V(p2, 3, URLSerializer.INSTANCE, assetBaseURL);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_32;
      L_32:
        if (if-eqz(revision)) goto L_3c;
      L_36:
        p1.N(4, revision, p2);
      L_3c:
        p1.V(p2, 5, 4, localization);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4d;
      L_4d:
        c.c();
        Intrinsics.c(localizationByTier, c.c(..));
        if (if-nez(Intrinsics.c(..))) goto L_63;
      L_59:
        p1.V(p2, 6, PaywallData.$childSerializers, localizationByTier);
      L_63:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_6a;
      L_6a:
        Intrinsics.c(zeroDecimalPlaceCountries, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_7c;
      L_74:
        p1.V(p2, 7, GoogleListSerializer.INSTANCE, zeroDecimalPlaceCountries);
      L_7c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_83;
      L_83:
        if (if-eqz(defaultLocale)) goto L_90;
      L_87:
        p1.A(p2, 8, bw5.a, defaultLocale);
      L_90:
        return;
    }

    public final PaywallData$LocalizedConfiguration configForLocale(Locale p0) {
        p0.getClass();
        p0.toString();
        localization.get(Locale.toString(..));
        if (if-nez(Map.get(..))) goto L_49;
        localization.entrySet();
        Map.entrySet(..).iterator();
      L_1d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3c;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        LocaleExtensionsKt.toLocale(Map$Entry.getKey(..));
        LocaleExtensionsKt.sharedLanguageCodeWith(p0, LocaleExtensionsKt.toLocale(..));
        if (if-eqz(LocaleExtensionsKt.sharedLanguageCodeWith(..))) goto L_1d;
      L_3c:
      L_3d:
        if (if-eqz(0)) goto L_48;
        0.getValue();
        return Map$Entry.getValue(..);
      L_48:
        return 0;
      L_49:
        return 0;
    }

    public final PaywallData copy(String p0, PaywallData$Configuration p1, URL p2, int p3, Map p4, Map p5, List p6, String p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new PaywallData(0, p0, p1, p2, p3, p4, p5, p6, p7, 1, 0);
        return new PaywallData(..);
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
        Intrinsics.c(templateName, templateName);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(config, config);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(assetBaseURL, assetBaseURL);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        if (if-eq(revision, revision)) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(localization, localization);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(localizationByTier, localizationByTier);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(zeroDecimalPlaceCountries, zeroDecimalPlaceCountries);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(defaultLocale, defaultLocale);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        return 1;
    }

    public final URL getAssetBaseURL() {
        return assetBaseURL;
    }

    public final PaywallData$Configuration getConfig() {
        return config;
    }

    public final String getDefaultLocale() {
        return defaultLocale;
    }

    public final String getId() {
        return id;
    }

    public final Map getLocalization$purchases_defaultsRelease() {
        return localization;
    }

    public final Map getLocalizationByTier$purchases_defaultsRelease() {
        return localizationByTier;
    }

    public final Pair getLocalizedConfiguration() {
        LocaleExtensionsKt.getDefaultLocales();
        PaywallData.localizedConfiguration(LocaleExtensionsKt.getDefaultLocales(..));
        return PaywallData.localizedConfiguration(..);
    }

    public final int getRevision() {
        return revision;
    }

    public final String getTemplateName() {
        return templateName;
    }

    public final Pair getTieredLocalizedConfiguration() {
        LocaleExtensionsKt.getDefaultLocales();
        PaywallData.tieredConfigForLocales(LocaleExtensionsKt.getDefaultLocales(..));
        return PaywallData.tieredConfigForLocales(..);
    }

    public final List getZeroDecimalPlaceCountries() {
        return zeroDecimalPlaceCountries;
    }

    public int hashCode() {
        if (if-nez(id)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        xp5.f(String.hashCode(..), templateName, 31);
        config.hashCode();
        assetBaseURL.hashCode();
        xp5.h(localization, URL.hashCode(..), 31);
        xp5.h(localizationByTier, xp5.h(..), 31);
        xp5.d(xp5.h(..), 31, zeroDecimalPlaceCountries);
        if (if-nez(defaultLocale)) goto L_3f;
      L_3f:
        defaultLocale.hashCode();
      L_43:
        return xp5.d(..);
    }

    public final Pair localizedConfiguration(List p0) {
        p0.getClass();
        p0.iterator();
      L_7:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_23;
        List.iterator(..).next();
        LocaleExtensionsKt.convertToCorrectlyFormattedLocale(Iterator.next(..));
        PaywallData.configForLocale(LocaleExtensionsKt.convertToCorrectlyFormattedLocale(..));
        if (if-eqz(PaywallData.configForLocale(..))) goto L_7;
        new Pair(LocaleExtensionsKt.convertToCorrectlyFormattedLocale(..), PaywallData.configForLocale(..));
        return new Pair(..);
      L_23:
        if (if-eqz(defaultLocale)) goto L_6e;
        localization.entrySet();
        Map.entrySet(..).iterator();
      L_33:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_55;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        LocaleExtensionsKt.toLocale(Map$Entry.getKey(..));
        LocaleExtensionsKt.toLocale(defaultLocale);
        Intrinsics.c(LocaleExtensionsKt.toLocale(..), LocaleExtensionsKt.toLocale(..));
        if (if-eqz(Intrinsics.c(..))) goto L_33;
      L_55:
      L_56:
        if (if-eqz(0)) goto L_6e;
        0.getKey();
        LocaleExtensionsKt.toLocale(Map$Entry.getKey(..));
        0.getValue();
        new Pair(LocaleExtensionsKt.toLocale(..), Map$Entry.getValue(..));
        return new Pair(..);
      L_6e:
        localization.entrySet();
        CollectionsKt.M(Map.entrySet(..));
        CollectionsKt.M(..).getKey();
        LocaleExtensionsKt.toLocale(Map$Entry.getKey(..));
        CollectionsKt.M(..).getValue();
        new Pair(LocaleExtensionsKt.toLocale(..), Map$Entry.getValue(..));
        return new Pair(..);
    }

    public final Map tieredConfigForLocale(Locale p0) {
        p0.getClass();
        p0.toString();
        localizationByTier.get(Locale.toString(..));
        if (if-nez(Map.get(..))) goto L_49;
        localizationByTier.entrySet();
        Map.entrySet(..).iterator();
      L_1d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3c;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        LocaleExtensionsKt.toLocale(Map$Entry.getKey(..));
        LocaleExtensionsKt.sharedLanguageCodeWith(p0, LocaleExtensionsKt.toLocale(..));
        if (if-eqz(LocaleExtensionsKt.sharedLanguageCodeWith(..))) goto L_1d;
      L_3c:
      L_3d:
        if (if-eqz(0)) goto L_48;
        0.getValue();
        return Map$Entry.getValue(..);
      L_48:
        return 0;
      L_49:
        return 0;
    }

    public String toString() {
        new StringBuilder("PaywallData(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", templateName=");
        new StringBuilder(..).append(templateName);
        new StringBuilder(..).append(", config=");
        new StringBuilder(..).append(config);
        new StringBuilder(..).append(", assetBaseURL=");
        new StringBuilder(..).append(assetBaseURL);
        new StringBuilder(..).append(", revision=");
        new StringBuilder(..).append(revision);
        new StringBuilder(..).append(", localization=");
        new StringBuilder(..).append(localization);
        new StringBuilder(..).append(", localizationByTier=");
        new StringBuilder(..).append(localizationByTier);
        new StringBuilder(..).append(", zeroDecimalPlaceCountries=");
        new StringBuilder(..).append(zeroDecimalPlaceCountries);
        new StringBuilder(..).append(", defaultLocale=");
        sx2.r(new StringBuilder(..), defaultLocale, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallPresentedCache
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallPresentedCache {
    private PaywallEvent lastPurchaseInitiatedEvent;

    public PaywallPresentedCache() {
        new Object();
        return;
    }

    public final PaywallEvent getAndRemovePurchaseInitiatedEventIfNeeded(List p0, Long p1) {
        p0.getClass();
        if (if-eqz(lastPurchaseInitiatedEvent)) goto L_42;
        if (if-eqz(p1)) goto L_24;
        p1.longValue();
        lastPurchaseInitiatedEvent.getCreationData();
        PaywallEvent.getCreationData(..).getDate();
        Date.getTime();
        if (if-gtz(PaywallEvent$CreationData.getDate(..))) goto L_24;
      L_24:
        lastPurchaseInitiatedEvent.getType();
        if (if-ne(PaywallEvent.getType(..), PaywallEventType.PURCHASE_INITIATED)) goto L_42;
        lastPurchaseInitiatedEvent.getData();
        PaywallEvent.getData(..).getProductIdentifier();
        CollectionsKt.H(PaywallEvent$Data.getProductIdentifier(..), p0);
        if (if-eqz(CollectionsKt.H(..))) goto L_42;
        if (if-eqz(1)) goto L_42;
        lastPurchaseInitiatedEvent = 0;
        return lastPurchaseInitiatedEvent;
      L_42:
        return 0;
      L_44:
        throw lastPurchaseInitiatedEvent;
    }

    public final boolean hasCachedPurchaseInitiatedData() {
        if (if-eqz(lastPurchaseInitiatedEvent)) goto L_6;
        return 1;
      L_6:
        return 0;
    }

    public final void receiveEvent(PaywallEvent p0) {
        p0.getClass();
        p0.getType();
        PaywallEvent.getType(..).ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_4c;
        if (if-eq(Enum.ordinal(..), 2)) goto L_1e;
        if (if-eq(Enum.ordinal(..), 3)) goto L_1e;
      L_1e:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_48;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Clearing cached paywall purchase initiated event.");
      L_48:
        lastPurchaseInitiatedEvent = 0;
      L_4c:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_73;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Caching paywall purchase initiated event.");
      L_73:
        lastPurchaseInitiatedEvent = 0;
      L_75:
        return;
      L_77:
        throw 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.FontLoader$cacheDirectory$2
// ============================================================
package com.revenuecat.purchases.paywalls;

final class FontLoader$cacheDirectory$2 extends Lambda {
    final FontLoader this$0;

    public FontLoader$cacheDirectory$2(FontLoader p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final File invoke() {
        FontLoader.access$getProvidedCacheDir$p(this$0);
        if (if-nez(FontLoader.access$getProvidedCacheDir$p(..))) goto L_1e;
        FontLoader.access$getContext$p(this$0);
        FontLoader.access$getContext$p(..).getCacheDir();
        if (if-eqz(Context.getCacheDir(..))) goto L_1c;
        new File(Context.getCacheDir(..), "rc_paywall_fonts");
        return new File(..);
      L_1c:
        return 0;
      L_1e:
        return new File(..);
    }

    public Object invoke() {
        FontLoader$cacheDirectory$2.invoke();
        return FontLoader$cacheDirectory$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.FontLoader$getCachedFontFamilyOrStartDownload$4$1
// ============================================================
package com.revenuecat.purchases.paywalls;

final class FontLoader$getCachedFontFamilyOrStartDownload$4$1 extends Lambda {
    final Ref$ObjectRef $cachedFontFamily;

    public FontLoader$getCachedFontFamilyOrStartDownload$4$1(Ref$ObjectRef p0) {
        $cachedFontFamily = p0;
        new Lambda(1);
        return;
    }

    public final Boolean invoke(Map$Entry p0) {
        p0.getClass();
        p0.getValue();
        d.getFamily();
        Intrinsics.c(Map$Entry.getValue(..), DownloadedFontFamily.getFamily(..));
        Boolean.valueOf(Intrinsics.c(..));
        return Boolean.valueOf(..);
    }

    public Object invoke(Object p0) {
        FontLoader$getCachedFontFamilyOrStartDownload$4$1.invoke(p0);
        return FontLoader$getCachedFontFamilyOrStartDownload$4$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.FontLoader$startFontDownload$1
// ============================================================
package com.revenuecat.purchases.paywalls;

final class FontLoader$startFontDownload$1 extends SuspendLambda {
    final String $expectedMd5;
    final DownloadableFontInfo $fontInfo;
    final String $url;
    int label;
    final FontLoader this$0;

    public FontLoader$startFontDownload$1(FontLoader p0, String p1, String p2, DownloadableFontInfo p3, nv0 p4) {
        this$0 = p0;
        $url = p1;
        $expectedMd5 = p2;
        $fontInfo = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new FontLoader$startFontDownload$1(this$0, $url, $expectedMd5, $fontInfo, p1);
        return new FontLoader$startFontDownload$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        FontLoader$startFontDownload$1.invoke(p0, p1);
        return FontLoader$startFontDownload$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        FontLoader$startFontDownload$1.create(p0, p1);
        FontLoader$startFontDownload$1.invokeSuspend(Unit.a);
        return FontLoader$startFontDownload$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_16a;
        b.b(p0);
        FontLoader.access$getCacheDirectory(this$0);
        if (if-nez(FontLoader.access$getCacheDirectory(..))) goto L_28;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Cannot download font: cache directory is not available", 0);
        return Unit.a;
      L_28:
        FontLoader.access$ensureFoldersExist(this$0, FontLoader.access$getCacheDirectory(..));
        if (if-nez(FontLoader.access$ensureFoldersExist(..))) goto L_33;
        return Unit.a;
      L_33:
        $url.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        UtilsKt.md5Hex(String.getBytes(..));
        StringsKt.b0(46, $url, "");
        sx2.h(46, UtilsKt.md5Hex(..), StringsKt.b0(..));
        new File(FontLoader.access$getCacheDirectory(..), sx2.h(..));
        FontLoader.access$getLock$p(this$0);
        FontLoader.access$getFontInfosForHash$p(this$0);
        Map.get(UtilsKt.md5Hex(..));
        if (if-nez(Map.get(..))) goto L_130;
        FontLoader.access$getFontInfosForHash$p(this$0);
        nj5.c(v1);
        Map.put(UtilsKt.md5Hex(..), nj5.c(..));
        new File(..).exists();
        if (if-eqz(File.exists(..))) goto L_8c;
        FontLoader.access$addFileToCache(this$0, UtilsKt.md5Hex(..), new File(..));
        return Unit.a;
      L_8c:
        FontLoader.access$performDownloadAndCache-yxL6bBk(this$0, $url, $expectedMd5, UtilsKt.md5Hex(..), StringsKt.b0(..), FontLoader.access$getCacheDirectory(..));
        if (if-nez(Result.e)) goto L_a6;
        FontLoader.access$addFileToCache(this$0, UtilsKt.md5Hex(..), FontLoader.access$performDownloadAndCache-yxL6bBk(..));
      L_a6:
        Result.b(this$0);
        if (if-eqz(Result.b(..))) goto L_c7;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to download font for ");
        $fontInfo.getFamily();
        new StringBuilder(..).append(DownloadableFontInfo.getFamily(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
      L_c7:
        FontLoader.access$getLock$p(this$0);
        FontLoader.access$getFontInfosForHash$p(this$0);
        Map.remove(UtilsKt.md5Hex(..));
      L_da:
        throw StringBuilder.toString(..);
      L_e0:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Error downloading remote font from ");
        new StringBuilder(..).append($url);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), FontLoader.access$getLock$p(..));
        FontLoader.access$getLock$p(this$0);
        FontLoader.access$getFontInfosForHash$p(this$0);
        Map.remove(UtilsKt.md5Hex(..));
      L_10b:
        return Unit.a;
        throw StringBuilder.toString(..);
        FontLoader.access$getLock$p(this$0);
        FontLoader.access$getFontInfosForHash$p(this$0);
        Map.remove(UtilsKt.md5Hex(..));
        throw StringBuilder.toString(..);
        throw this$0;
      L_130:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_161;
        new StringBuilder(FontLoader.access$getLock$p(..));
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder(this$0);
        new StringBuilder(..).append($expectedMd5);
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), StringBuilder.toString(..));
      L_161:
        Map.get(..).add($url);
        return Unit.a;
      L_168:
        throw Unit.a;
      L_16a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallAssetWarming$1
// ============================================================
package com.revenuecat.purchases.paywalls;

final class PaywallAssetWarming$1 extends FunctionReferenceImpl {
    public PaywallAssetWarming$1(Object p0) {
        new FunctionReference(0, p0, PaywallAssetWarming$Companion.class, "loadWarmer", "loadWarmer()Lcom/revenuecat/purchases/paywalls/PaywallAssetWarmer;", 0);
        return;
    }

    public final PaywallAssetWarmer invoke() {
        receiver.loadWarmer();
        return PaywallAssetWarming$Companion.loadWarmer(..);
    }

    public Object invoke() {
        PaywallAssetWarming$1.invoke();
        return PaywallAssetWarming$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallAssetWarming$Companion
// ============================================================
package com.revenuecat.purchases.paywalls;

final class PaywallAssetWarming$Companion {
    private PaywallAssetWarming$Companion() {
        new Object();
        return;
    }

    public PaywallAssetWarming$Companion(DefaultConstructorMarker p0) {
        new PaywallAssetWarming$Companion();
        return;
    }

    public final PaywallAssetWarmer loadWarmer() {
        PaywallAssetWarmer.class.getClassLoader();
        ServiceLoader.load(PaywallAssetWarmer.class, Class.getClassLoader(..));
        ServiceLoader.load(..).getClass();
        CollectionsKt.O(ServiceLoader.load(..));
        b.a(CollectionsKt.O(..));
      L_1d:
        Result.b(b.a(..));
        if (if-nez(Result.b(..))) goto L_24;
      L_24:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to load a PaywallAssetWarmer implementation.", Result.b(..));
      L_30:
        if (if-nez(0)) goto L_52;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_52;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "No PaywallAssetWarmer found, so paywall asset warming is off (no RevenueCatUI dependency, or META-INF/services stripped by packaging).");
      L_52:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallAssetWarming$mainHandler$2
// ============================================================
package com.revenuecat.purchases.paywalls;

final class PaywallAssetWarming$mainHandler$2 extends Lambda {
    public static final PaywallAssetWarming$mainHandler$2 INSTANCE;

    static <clinit>() {
        new PaywallAssetWarming$mainHandler$2();
        INSTANCE = new PaywallAssetWarming$mainHandler$2(..);
        return;
    }

    public PaywallAssetWarming$mainHandler$2() {
        new Lambda(0);
        return;
    }

    public final Handler invoke() {
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        return new Handler(..);
    }

    public Object invoke() {
        PaywallAssetWarming$mainHandler$2.invoke();
        return PaywallAssetWarming$mainHandler$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallAssetWarming$warmer$2
// ============================================================
package com.revenuecat.purchases.paywalls;

final class PaywallAssetWarming$warmer$2 extends Lambda {
    final Function0 $warmerProvider;

    public PaywallAssetWarming$warmer$2(Function0 p0) {
        $warmerProvider = p0;
        new Lambda(0);
        return;
    }

    public final PaywallAssetWarmer invoke() {
        $warmerProvider.invoke();
        return Function0.invoke(..);
    }

    public Object invoke() {
        PaywallAssetWarming$warmer$2.invoke();
        return PaywallAssetWarming$warmer$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallColor$Serializer
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallColor$Serializer {
    public static final PaywallColor$Serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new PaywallColor$Serializer();
        INSTANCE = new PaywallColor$Serializer(..);
        vb4.c("PaywallColor", at4.j);
        descriptor = vb4.c(..);
        return;
    }

    private PaywallColor$Serializer() {
        new Object();
        return;
    }

    public PaywallColor deserialize(Decoder p0) {
        p0.getClass();
        p0.S();
        new PaywallColor(Decoder.S(..));
        return new PaywallColor(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallColor$Serializer.deserialize(p0);
        return PaywallColor$Serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallColor$Serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallColor p1) {
        p0.getClass();
        p1.getClass();
        p1.toString();
        p0.g0(PaywallColor.toString(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallColor$Serializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$$serializer {
    public static final PaywallData$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallData$$serializer();
        INSTANCE = new PaywallData$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.PaywallData", new PaywallData$$serializer(..), 9);
        PluginGeneratedSerialDescriptor.j("id", 1);
        PluginGeneratedSerialDescriptor.j("template_name", 0);
        PluginGeneratedSerialDescriptor.j("config", 0);
        PluginGeneratedSerialDescriptor.j("asset_base_url", 0);
        PluginGeneratedSerialDescriptor.j("revision", 1);
        PluginGeneratedSerialDescriptor.j("localized_strings", 0);
        PluginGeneratedSerialDescriptor.j("localized_strings_by_tier", 1);
        PluginGeneratedSerialDescriptor.j("zero_decimal_place_countries", 1);
        PluginGeneratedSerialDescriptor.j("default_locale", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallData$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        PaywallData.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 9;
    }

    public PaywallData deserialize(Decoder p0) {
        p0.getClass();
        PaywallData$$serializer.getDescriptor();
        p0.a(PaywallData$$serializer.getDescriptor(..));
        PaywallData.access$get$childSerializers$cp();
      L_1e:
        if (if-eqz(1)) goto L_a0;
        Decoder.a(..).u(PaywallData$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PaywallData$$serializer.getDescriptor(..), 8, bw5.a, 0);
        Decoder.a(..).c0(PaywallData$$serializer.getDescriptor(..), 7, GoogleListSerializer.INSTANCE, 0);
        Decoder.a(..).c0(PaywallData$$serializer.getDescriptor(..), 6, 7, 0);
        Decoder.a(..).c0(PaywallData$$serializer.getDescriptor(..), 5, 7, 0);
        Decoder.a(..).n(PaywallData$$serializer.getDescriptor(..), 4);
        Decoder.a(..).c0(PaywallData$$serializer.getDescriptor(..), 3, URLSerializer.INSTANCE, 0);
        Decoder.a(..).c0(PaywallData$$serializer.getDescriptor(..), 2, PaywallData$Configuration$$serializer.INSTANCE, 0);
        Decoder.a(..).r(PaywallData$$serializer.getDescriptor(..), 1);
        Decoder.a(..).a0(PaywallData$$serializer.getDescriptor(..), 0, bw5.a, 0);
      L_a0:
        Decoder.a(..).b(PaywallData$$serializer.getDescriptor(..));
        new PaywallData(0, kp0.a0(..), kp0.r(..), kp0.c0(..), kp0.c0(..), kp0.n(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), 0);
        return new PaywallData(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallData$$serializer.deserialize(p0);
        return PaywallData$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallData$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallData p1) {
        p0.getClass();
        p1.getClass();
        PaywallData$$serializer.getDescriptor();
        p0.a(PaywallData$$serializer.getDescriptor(..));
        PaywallData.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallData$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallData$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallData$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Companion
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Companion {
    private PaywallData$Companion() {
        new Object();
        return;
    }

    public PaywallData$Companion(DefaultConstructorMarker p0) {
        new PaywallData$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallData$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration {
    private static final KSerializer[] $childSerializers;
    public static final PaywallData$Configuration$Companion Companion;
    private final boolean blurredBackgroundImage;
    private final PaywallData$Configuration$ColorInformation colors;
    private final Map colorsByTier;
    private final String defaultPackage;
    private final String defaultTier;
    private final boolean displayRestorePurchases;
    private final Map imagesByTier;
    private final PaywallData$Configuration$Images imagesWebp;
    private final PaywallData$Configuration$Images legacyImages;
    private final List packageIds;
    private final URL privacyURL;
    private final URL termsOfServiceURL;
    private final List tiers;

    static <clinit>() {
        new PaywallData$Configuration$Companion(0);
        Companion = new PaywallData$Configuration$Companion(..);
        new ep(bw5.a, 0);
        new kb2(bw5.a, PaywallData$Configuration$Images$$serializer.INSTANCE, 1);
        new kb2(bw5.a, PaywallData$Configuration$ColorInformation$$serializer.INSTANCE, 1);
        new ep(PaywallData$Configuration$Tier$$serializer.INSTANCE, 0);
        $childSerializers = 13;
        return;
    }

    public PaywallData$Configuration(int p0, List p1, String p2, PaywallData$Configuration$Images p3, PaywallData$Configuration$Images p4, Map p5, boolean p6, boolean p7, URL p8, URL p9, PaywallData$Configuration$ColorInformation p10, Map p11, List p12, String p13, ih5 p14) {
        if (if-ne(512, v0)) goto L_7e;
        new Object();
        if (if-nez(v0)) goto L_10;
      L_10:
        packageIds = EmptyList.d;
        if (if-nez(EmptyList.d)) goto L_19;
        defaultPackage = 0;
      L_19:
        defaultPackage = p2;
      L_1b:
        if (if-nez(EmptyList.d)) goto L_22;
        imagesWebp = 0;
      L_22:
        imagesWebp = p3;
      L_24:
        if (if-nez(EmptyList.d)) goto L_2b;
        legacyImages = 0;
      L_2b:
        legacyImages = p4;
      L_2d:
        if (if-nez(EmptyList.d)) goto L_34;
        imagesByTier = 0;
      L_34:
        imagesByTier = p5;
      L_36:
        if (if-nez(EmptyList.d)) goto L_3e;
        blurredBackgroundImage = 0;
      L_3e:
        blurredBackgroundImage = p6;
      L_40:
        if (if-nez(0)) goto L_48;
        displayRestorePurchases = 1;
      L_48:
        displayRestorePurchases = p7;
      L_4a:
        if (if-nez(1)) goto L_51;
        termsOfServiceURL = 0;
      L_51:
        termsOfServiceURL = p8;
      L_53:
        if (if-nez(1)) goto L_5a;
        privacyURL = 0;
      L_5a:
        privacyURL = p9;
      L_5c:
        colors = p10;
        if (if-nez(1)) goto L_65;
        colorsByTier = 0;
      L_65:
        colorsByTier = p11;
      L_67:
        if (if-nez(1)) goto L_6e;
        tiers = 0;
      L_6e:
        tiers = p12;
      L_72:
        if (if-nez(p0)) goto L_79;
        defaultTier = 0;
        return;
      L_79:
        defaultTier = p13;
        return;
      L_7e:
        PaywallData$Configuration$$serializer.getDescriptor();
        de4.H(p13, 512, PaywallData$Configuration$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallData$Configuration(List p0, String p1, PaywallData$Configuration$Images p2, PaywallData$Configuration$Images p3, Map p4, boolean p5, boolean p6, URL p7, URL p8, PaywallData$Configuration$ColorInformation p9, Map p10, List p11, String p12) {
        p0.getClass();
        p9.getClass();
        new Object();
        packageIds = p0;
        defaultPackage = p1;
        imagesWebp = p2;
        legacyImages = p3;
        imagesByTier = p4;
        blurredBackgroundImage = p5;
        displayRestorePurchases = p6;
        termsOfServiceURL = p7;
        privacyURL = p8;
        colors = p9;
        colorsByTier = p10;
        tiers = p11;
        defaultTier = p12;
        return;
    }

    public PaywallData$Configuration(List p0, String p1, PaywallData$Configuration$Images p2, PaywallData$Configuration$Images p3, Map p4, boolean p5, boolean p6, URL p7, URL p8, PaywallData$Configuration$ColorInformation p9, Map p10, List p11, String p12, int p13, DefaultConstructorMarker p14) {
        if (if-eqz(v1)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(EmptyList.d)) goto L_13;
      L_13:
      L_15:
        if (if-eqz(EmptyList.d)) goto L_1b;
      L_1b:
      L_1d:
        if (if-eqz(EmptyList.d)) goto L_23;
      L_23:
      L_25:
        if (if-eqz(EmptyList.d)) goto L_2b;
      L_2b:
      L_2d:
        if (if-eqz(EmptyList.d)) goto L_34;
      L_34:
      L_36:
        if (if-eqz(0)) goto L_3d;
      L_3d:
      L_3f:
        if (if-eqz(1)) goto L_45;
      L_45:
      L_47:
        if (if-eqz(1)) goto L_4d;
      L_4d:
      L_4f:
        if (if-eqz(1)) goto L_55;
      L_55:
      L_57:
        if (if-eqz(1)) goto L_5d;
      L_5d:
      L_5f:
        if (if-eqz(p13)) goto L_69;
      L_69:
      L_6f:
        new PaywallData$Configuration(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public PaywallData$Configuration(List p0, String p1, PaywallData$Configuration$Images p2, Map p3, PaywallData$Configuration$ColorInformation p4, Map p5, List p6, boolean p7, boolean p8, URL p9, URL p10) {
        p0.getClass();
        p2.getClass();
        p4.getClass();
        new PaywallData$Configuration(p0, p1, p2, 0, p3, p7, p8, p9, p10, p4, p5, p6, 0, 4104, 0);
        return;
    }

    public PaywallData$Configuration(List p0, String p1, PaywallData$Configuration$Images p2, Map p3, PaywallData$Configuration$ColorInformation p4, Map p5, List p6, boolean p7, boolean p8, URL p9, URL p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(p12)) goto L_6;
      L_6:
        if (if-eqz(p12)) goto L_b;
      L_b:
        if (if-eqz(p12)) goto L_10;
      L_10:
        if (if-eqz(p12)) goto L_15;
      L_15:
        if (if-eqz(p12)) goto L_1a;
      L_1a:
        if (if-eqz(p12)) goto L_1f;
      L_1f:
        if (if-eqz(p12)) goto L_24;
      L_24:
        if (if-eqz(p11)) goto L_29;
      L_29:
        new PaywallData$Configuration(p0, 0, p2, 0, p4, 0, 0, 0, 1, 0, 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return PaywallData$Configuration.$childSerializers;
    }

    public static PaywallData$Configuration copy$default(PaywallData$Configuration p0, List p1, String p2, PaywallData$Configuration$Images p3, PaywallData$Configuration$Images p4, Map p5, boolean p6, boolean p7, URL p8, URL p9, PaywallData$Configuration$ColorInformation p10, Map p11, List p12, String p13, int p14, Object p15) {
        if (if-eqz(v1)) goto L_8;
      L_8:
        if (if-eqz(v1)) goto L_f;
      L_f:
      L_10:
        if (if-eqz(v2)) goto L_17;
      L_17:
      L_18:
        if (if-eqz(v3)) goto L_1f;
      L_1f:
      L_21:
        if (if-eqz(v4)) goto L_28;
      L_28:
      L_2a:
        if (if-eqz(v5)) goto L_31;
      L_31:
      L_33:
        if (if-eqz(v6)) goto L_3a;
      L_3a:
      L_3c:
        if (if-eqz(v7)) goto L_43;
      L_43:
      L_45:
        if (if-eqz(v8)) goto L_4c;
      L_4c:
      L_4e:
        if (if-eqz(v9)) goto L_55;
      L_55:
      L_57:
        if (if-eqz(v10)) goto L_5e;
      L_5e:
      L_60:
        if (if-eqz(v11)) goto L_67;
      L_67:
      L_69:
        if (if-eqz(p14)) goto L_8a;
      L_71:
      L_8a:
      L_8d:
        p0.copy(packageIds, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p11);
        return PaywallData$Configuration.copy(..);
    }

    public static void getBlurredBackgroundImage$annotations() {
        return;
    }

    public static void getColorsByTier$annotations() {
        return;
    }

    public static void getDefaultPackage$annotations() {
        return;
    }

    public static void getDefaultTier$annotations() {
        return;
    }

    public static void getDisplayRestorePurchases$annotations() {
        return;
    }

    public static void getImagesByTier$annotations() {
        return;
    }

    public static void getImagesWebp$purchases_defaultsRelease$annotations() {
        return;
    }

    public static void getLegacyImages$purchases_defaultsRelease$annotations() {
        return;
    }

    public static void getPackageIds$annotations() {
        return;
    }

    public static void getPrivacyURL$annotations() {
        return;
    }

    public static void getTermsOfServiceURL$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallData$Configuration p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9;
      L_9:
        Intrinsics.c(packageIds, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_1d;
      L_13:
        p1.V(p2, 0, EmptyList.d, packageIds);
      L_1d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_25;
      L_25:
        if (if-eqz(defaultPackage)) goto L_30;
      L_29:
        p1.A(p2, 1, bw5.a, defaultPackage);
      L_30:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_37;
      L_37:
        if (if-eqz(imagesWebp)) goto L_43;
      L_3b:
        p1.A(p2, 2, PaywallData$Configuration$Images$$serializer.INSTANCE, imagesWebp);
      L_43:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4a;
      L_4a:
        if (if-eqz(legacyImages)) goto L_56;
      L_4e:
        p1.A(p2, 3, PaywallData$Configuration$Images$$serializer.INSTANCE, legacyImages);
      L_56:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_5d;
      L_5d:
        if (if-eqz(imagesByTier)) goto L_6b;
      L_61:
        p1.A(p2, 4, legacyImages, imagesByTier);
      L_6b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_72;
      L_72:
        if (if-eqz(blurredBackgroundImage)) goto L_7c;
      L_76:
        p1.T(p2, 5, blurredBackgroundImage);
      L_7c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_83;
      L_83:
        if (if-eq(displayRestorePurchases, 1)) goto L_8d;
      L_87:
        p1.T(p2, 6, displayRestorePurchases);
      L_8d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_94;
      L_94:
        if (if-eqz(termsOfServiceURL)) goto L_a0;
      L_98:
        p1.A(p2, 7, OptionalURLSerializer.INSTANCE, termsOfServiceURL);
      L_a0:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a7;
      L_a7:
        if (if-eqz(privacyURL)) goto L_b4;
      L_ab:
        p1.A(p2, 8, OptionalURLSerializer.INSTANCE, privacyURL);
      L_b4:
        p1.V(p2, 9, PaywallData$Configuration$ColorInformation$$serializer.INSTANCE, colors);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_c4;
      L_c4:
        if (if-eqz(colorsByTier)) goto L_d3;
      L_c8:
        p1.A(p2, 10, colors, colorsByTier);
      L_d3:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_da;
      L_da:
        if (if-eqz(tiers)) goto L_e9;
      L_de:
        p1.A(p2, 11, PaywallData$Configuration.$childSerializers, tiers);
      L_e9:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f0;
      L_f0:
        if (if-eqz(defaultTier)) goto L_fd;
      L_f4:
        p1.A(p2, 12, bw5.a, defaultTier);
      L_fd:
        return;
    }

    public final PaywallData$Configuration copy(List p0, String p1, PaywallData$Configuration$Images p2, PaywallData$Configuration$Images p3, Map p4, boolean p5, boolean p6, URL p7, URL p8, PaywallData$Configuration$ColorInformation p9, Map p10, List p11, String p12) {
        p0.getClass();
        p9.getClass();
        new PaywallData$Configuration(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return new PaywallData$Configuration(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(packageIds, packageIds);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(defaultPackage, defaultPackage);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(imagesWebp, imagesWebp);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(legacyImages, legacyImages);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(imagesByTier, imagesByTier);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        if (if-eq(blurredBackgroundImage, blurredBackgroundImage)) goto L_4a;
        return 0;
      L_4a:
        if (if-eq(displayRestorePurchases, displayRestorePurchases)) goto L_51;
        return 0;
      L_51:
        Intrinsics.c(termsOfServiceURL, termsOfServiceURL);
        if (if-nez(Intrinsics.c(..))) goto L_5c;
        return 0;
      L_5c:
        Intrinsics.c(privacyURL, privacyURL);
        if (if-nez(Intrinsics.c(..))) goto L_67;
        return 0;
      L_67:
        Intrinsics.c(colors, colors);
        if (if-nez(Intrinsics.c(..))) goto L_72;
        return 0;
      L_72:
        Intrinsics.c(colorsByTier, colorsByTier);
        if (if-nez(Intrinsics.c(..))) goto L_7d;
        return 0;
      L_7d:
        Intrinsics.c(tiers, tiers);
        if (if-nez(Intrinsics.c(..))) goto L_88;
        return 0;
      L_88:
        Intrinsics.c(defaultTier, defaultTier);
        if (if-nez(Intrinsics.c(..))) goto L_93;
        return 0;
      L_93:
        return 1;
    }

    public final boolean getBlurredBackgroundImage() {
        return blurredBackgroundImage;
    }

    public final PaywallData$Configuration$ColorInformation getColors() {
        return colors;
    }

    public final Map getColorsByTier() {
        return colorsByTier;
    }

    public final String getDefaultPackage() {
        return defaultPackage;
    }

    public final String getDefaultTier() {
        return defaultTier;
    }

    public final boolean getDisplayRestorePurchases() {
        return displayRestorePurchases;
    }

    public final PaywallData$Configuration$Images getImages() {
        if (if-eqz(imagesWebp)) goto L_d;
        imagesWebp.getHeader();
        if (if-nez(PaywallData$Configuration$Images.getHeader(..))) goto L_17;
      L_d:
        if (if-eqz(legacyImages)) goto L_16;
        legacyImages.getHeader();
      L_16:
      L_17:
        if (if-eqz(imagesWebp)) goto L_21;
        imagesWebp.getBackground();
        if (if-nez(PaywallData$Configuration$Images.getBackground(..))) goto L_2b;
      L_21:
        if (if-eqz(legacyImages)) goto L_2a;
        legacyImages.getBackground();
      L_2a:
      L_2b:
        if (if-eqz(imagesWebp)) goto L_38;
        imagesWebp.getIcon();
        if (if-nez(PaywallData$Configuration$Images.getIcon(..))) goto L_36;
      L_36:
      L_38:
        if (if-eqz(legacyImages)) goto L_40;
        legacyImages.getIcon();
      L_40:
        new PaywallData$Configuration$Images(0, 0, PaywallData$Configuration$Images.getIcon(..));
        return new PaywallData$Configuration$Images(..);
    }

    public final Map getImagesByTier() {
        return imagesByTier;
    }

    public final PaywallData$Configuration$Images getImagesWebp$purchases_defaultsRelease() {
        return imagesWebp;
    }

    public final PaywallData$Configuration$Images getLegacyImages$purchases_defaultsRelease() {
        return legacyImages;
    }

    public final List getPackageIds() {
        return packageIds;
    }

    public final URL getPrivacyURL() {
        return privacyURL;
    }

    public final URL getTermsOfServiceURL() {
        return termsOfServiceURL;
    }

    public final List getTiers() {
        return tiers;
    }

    public int hashCode() {
        packageIds.hashCode();
        if (if-nez(defaultPackage)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        if (if-nez(imagesWebp)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        if (if-nez(legacyImages)) goto L_28;
      L_28:
        0.hashCode();
      L_2c:
        if (if-nez(imagesByTier)) goto L_34;
      L_34:
        0.hashCode();
      L_38:
        xp5.e(Object.hashCode(..), 31, blurredBackgroundImage);
        xp5.e(xp5.e(..), 31, displayRestorePurchases);
        if (if-nez(termsOfServiceURL)) goto L_4c;
      L_4c:
        0.hashCode();
      L_50:
        if (if-nez(privacyURL)) goto L_58;
      L_58:
        0.hashCode();
      L_5c:
        colors.hashCode();
        if (if-nez(colorsByTier)) goto L_6c;
      L_6c:
        0.hashCode();
      L_70:
        if (if-nez(tiers)) goto L_78;
      L_78:
        0.hashCode();
      L_7c:
        if (if-nez(defaultTier)) goto L_83;
      L_83:
        defaultTier.hashCode();
      L_87:
        return PaywallData$Configuration$ColorInformation.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Configuration(packageIds=");
        new StringBuilder(..).append(packageIds);
        new StringBuilder(..).append(", defaultPackage=");
        new StringBuilder(..).append(defaultPackage);
        new StringBuilder(..).append(", imagesWebp=");
        new StringBuilder(..).append(imagesWebp);
        new StringBuilder(..).append(", legacyImages=");
        new StringBuilder(..).append(legacyImages);
        new StringBuilder(..).append(", imagesByTier=");
        new StringBuilder(..).append(imagesByTier);
        new StringBuilder(..).append(", blurredBackgroundImage=");
        new StringBuilder(..).append(blurredBackgroundImage);
        new StringBuilder(..).append(", displayRestorePurchases=");
        new StringBuilder(..).append(displayRestorePurchases);
        new StringBuilder(..).append(", termsOfServiceURL=");
        new StringBuilder(..).append(termsOfServiceURL);
        new StringBuilder(..).append(", privacyURL=");
        new StringBuilder(..).append(privacyURL);
        new StringBuilder(..).append(", colors=");
        new StringBuilder(..).append(colors);
        new StringBuilder(..).append(", colorsByTier=");
        new StringBuilder(..).append(colorsByTier);
        new StringBuilder(..).append(", tiers=");
        new StringBuilder(..).append(tiers);
        new StringBuilder(..).append(", defaultTier=");
        sx2.r(new StringBuilder(..), defaultTier, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$$serializer {
    public static final PaywallData$Configuration$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallData$Configuration$$serializer();
        INSTANCE = new PaywallData$Configuration$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.PaywallData.Configuration", new PaywallData$Configuration$$serializer(..), 13);
        PluginGeneratedSerialDescriptor.j("packages", 1);
        PluginGeneratedSerialDescriptor.j("default_package", 1);
        PluginGeneratedSerialDescriptor.j("images_webp", 1);
        PluginGeneratedSerialDescriptor.j("images", 1);
        PluginGeneratedSerialDescriptor.j("images_by_tier", 1);
        PluginGeneratedSerialDescriptor.j("blurred_background_image", 1);
        PluginGeneratedSerialDescriptor.j("display_restore_purchases", 1);
        PluginGeneratedSerialDescriptor.j("tos_url", 1);
        PluginGeneratedSerialDescriptor.j("privacy_url", 1);
        PluginGeneratedSerialDescriptor.j("colors", 0);
        PluginGeneratedSerialDescriptor.j("colors_by_tier", 1);
        PluginGeneratedSerialDescriptor.j("tiers", 1);
        PluginGeneratedSerialDescriptor.j("default_tier", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallData$Configuration$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        PaywallData$Configuration.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(PaywallData$Configuration$Images$$serializer.INSTANCE);
        np3.H(PaywallData$Configuration$Images$$serializer.INSTANCE);
        np3.H(v7);
        np3.H(OptionalURLSerializer.INSTANCE);
        np3.H(OptionalURLSerializer.INSTANCE);
        np3.H(v11);
        np3.H(PaywallData$Configuration.access$get$childSerializers$cp(..));
        np3.H(bw5.a);
        return 13;
    }

    public PaywallData$Configuration deserialize(Decoder p0) {
        p0.getClass();
        PaywallData$Configuration$$serializer.getDescriptor();
        p0.a(PaywallData$Configuration$$serializer.getDescriptor(..));
        PaywallData$Configuration.access$get$childSerializers$cp();
      L_27:
        if (if-eqz(1)) goto L_11e;
        Decoder.a(..).u(PaywallData$Configuration$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PaywallData$Configuration$$serializer.getDescriptor(..), 12, bw5.a, 0);
      L_44:
      L_46:
        Decoder.a(..).a0(PaywallData$Configuration$$serializer.getDescriptor(..), 11, 0, 0);
        Decoder.a(..).a0(PaywallData$Configuration$$serializer.getDescriptor(..), 10, 0, 0);
        Decoder.a(..).c0(PaywallData$Configuration$$serializer.getDescriptor(..), 9, PaywallData$Configuration$ColorInformation$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$Configuration$$serializer.getDescriptor(..), 8, OptionalURLSerializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$Configuration$$serializer.getDescriptor(..), 7, OptionalURLSerializer.INSTANCE, 0);
        Decoder.a(..).W(PaywallData$Configuration$$serializer.getDescriptor(..), 6);
        Decoder.a(..).W(PaywallData$Configuration$$serializer.getDescriptor(..), 5);
        Decoder.a(..).a0(PaywallData$Configuration$$serializer.getDescriptor(..), 4, kp0.W(..), 0);
        Decoder.a(..).a0(PaywallData$Configuration$$serializer.getDescriptor(..), 3, PaywallData$Configuration$Images$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$Configuration$$serializer.getDescriptor(..), 2, PaywallData$Configuration$Images$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$Configuration$$serializer.getDescriptor(..), 1, bw5.a, 0);
        Decoder.a(..).c0(PaywallData$Configuration$$serializer.getDescriptor(..), 0, bw5.a, 0);
      L_11e:
        Decoder.a(..).b(PaywallData$Configuration$$serializer.getDescriptor(..));
        new PaywallData$Configuration(0, kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), bw5.a, 0, kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new PaywallData$Configuration(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallData$Configuration$$serializer.deserialize(p0);
        return PaywallData$Configuration$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallData$Configuration$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallData$Configuration p1) {
        p0.getClass();
        p1.getClass();
        PaywallData$Configuration$$serializer.getDescriptor();
        p0.a(PaywallData$Configuration$$serializer.getDescriptor(..));
        PaywallData$Configuration.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallData$Configuration$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallData$Configuration$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallData$Configuration$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$ColorInformation
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$ColorInformation {
    public static final PaywallData$Configuration$ColorInformation$Companion Companion;
    private final PaywallData$Configuration$Colors dark;
    private final PaywallData$Configuration$Colors light;

    static <clinit>() {
        new PaywallData$Configuration$ColorInformation$Companion(0);
        Companion = new PaywallData$Configuration$ColorInformation$Companion(..);
        return;
    }

    public PaywallData$Configuration$ColorInformation(int p0, PaywallData$Configuration$Colors p1, PaywallData$Configuration$Colors p2, ih5 p3) {
        if (if-ne(1, p3)) goto L_15;
        new Object();
        light = p1;
        if (if-nez(p0)) goto L_12;
        dark = 0;
        return;
      L_12:
        dark = p2;
        return;
      L_15:
        PaywallData$Configuration$ColorInformation$$serializer.getDescriptor();
        de4.H(p0, 1, PaywallData$Configuration$ColorInformation$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallData$Configuration$ColorInformation(PaywallData$Configuration$Colors p0, PaywallData$Configuration$Colors p1) {
        p0.getClass();
        new Object();
        light = p0;
        dark = p1;
        return;
    }

    public PaywallData$Configuration$ColorInformation(PaywallData$Configuration$Colors p0, PaywallData$Configuration$Colors p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new PaywallData$Configuration$ColorInformation(p0, 0);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallData$Configuration$ColorInformation p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, PaywallData$Configuration$Colors$$serializer.INSTANCE, light);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f;
      L_f:
        if (if-eqz(dark)) goto L_19;
      L_13:
        p1.A(p2, 1, PaywallData$Configuration$Colors$$serializer.INSTANCE, dark);
      L_19:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(light, light);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(dark, dark);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final PaywallData$Configuration$Colors getDark() {
        return dark;
    }

    public final PaywallData$Configuration$Colors getLight() {
        return light;
    }

    public int hashCode() {
        light.hashCode();
        if (if-nez(dark)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return PaywallData$Configuration$Colors.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ColorInformation(light=");
        new StringBuilder(..).append(light);
        new StringBuilder(..).append(", dark=");
        new StringBuilder(..).append(dark);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$ColorInformation$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$ColorInformation$$serializer {
    public static final PaywallData$Configuration$ColorInformation$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallData$Configuration$ColorInformation$$serializer();
        INSTANCE = new PaywallData$Configuration$ColorInformation$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.PaywallData.Configuration.ColorInformation", new PaywallData$Configuration$ColorInformation$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("light", 0);
        PluginGeneratedSerialDescriptor.j("dark", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallData$Configuration$ColorInformation$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(PaywallData$Configuration$Colors$$serializer.INSTANCE);
        return 2;
    }

    public PaywallData$Configuration$ColorInformation deserialize(Decoder p0) {
        p0.getClass();
        PaywallData$Configuration$ColorInformation$$serializer.getDescriptor();
        p0.a(PaywallData$Configuration$ColorInformation$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(PaywallData$Configuration$ColorInformation$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).a0(PaywallData$Configuration$ColorInformation$$serializer.getDescriptor(..), 1, PaywallData$Configuration$Colors$$serializer.INSTANCE, 0);
      L_2a:
        l61.f(PaywallData$Configuration$Colors$$serializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).c0(PaywallData$Configuration$ColorInformation$$serializer.getDescriptor(..), 0, PaywallData$Configuration$Colors$$serializer.INSTANCE, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(PaywallData$Configuration$ColorInformation$$serializer.getDescriptor(..));
        new PaywallData$Configuration$ColorInformation(0, kp0.c0(..), kp0.a0(..), 0);
        return new PaywallData$Configuration$ColorInformation(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallData$Configuration$ColorInformation$$serializer.deserialize(p0);
        return PaywallData$Configuration$ColorInformation$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallData$Configuration$ColorInformation$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallData$Configuration$ColorInformation p1) {
        p0.getClass();
        p1.getClass();
        PaywallData$Configuration$ColorInformation$$serializer.getDescriptor();
        p0.a(PaywallData$Configuration$ColorInformation$$serializer.getDescriptor(..));
        PaywallData$Configuration$ColorInformation.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallData$Configuration$ColorInformation$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallData$Configuration$ColorInformation$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallData$Configuration$ColorInformation$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$ColorInformation$Companion
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$ColorInformation$Companion {
    private PaywallData$Configuration$ColorInformation$Companion() {
        new Object();
        return;
    }

    public PaywallData$Configuration$ColorInformation$Companion(DefaultConstructorMarker p0) {
        new PaywallData$Configuration$ColorInformation$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallData$Configuration$ColorInformation$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$Colors
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$Colors {
    public static final PaywallData$Configuration$Colors$Companion Companion;
    private final PaywallColor accent1;
    private final PaywallColor accent2;
    private final PaywallColor accent3;
    private final PaywallColor background;
    private final PaywallColor callToActionBackground;
    private final PaywallColor callToActionForeground;
    private final PaywallColor callToActionSecondaryBackground;
    private final PaywallColor closeButton;
    private final PaywallColor text1;
    private final PaywallColor text2;
    private final PaywallColor text3;
    private final PaywallColor tierControlBackground;
    private final PaywallColor tierControlForeground;
    private final PaywallColor tierControlSelectedBackground;
    private final PaywallColor tierControlSelectedForeground;

    static <clinit>() {
        new PaywallData$Configuration$Colors$Companion(0);
        Companion = new PaywallData$Configuration$Colors$Companion(..);
        return;
    }

    public PaywallData$Configuration$Colors(int p0, PaywallColor p1, PaywallColor p2, PaywallColor p3, PaywallColor p4, PaywallColor p5, PaywallColor p6, PaywallColor p7, PaywallColor p8, PaywallColor p9, PaywallColor p10, PaywallColor p11, PaywallColor p12, PaywallColor p13, PaywallColor p14, PaywallColor p15, ih5 p16) {
        if (if-ne(51, v0)) goto L_7e;
        new Object();
        background = p1;
        text1 = p2;
        if (if-nez(p1)) goto L_15;
        text2 = 0;
      L_15:
        text2 = p3;
      L_17:
        if (if-nez(p1)) goto L_1e;
        text3 = 0;
      L_1e:
        text3 = p4;
      L_20:
        callToActionBackground = p5;
        callToActionForeground = p6;
        if (if-nez(p1)) goto L_2b;
        callToActionSecondaryBackground = 0;
      L_2b:
        callToActionSecondaryBackground = p7;
      L_2d:
        if (if-nez(p1)) goto L_34;
        accent1 = 0;
      L_34:
        accent1 = p8;
      L_36:
        if (if-nez(p1)) goto L_3d;
        accent2 = 0;
      L_3d:
        accent2 = p9;
      L_3f:
        if (if-nez(p1)) goto L_46;
        accent3 = 0;
      L_46:
        accent3 = p10;
      L_48:
        if (if-nez(p1)) goto L_4f;
        closeButton = 0;
      L_4f:
        closeButton = p11;
      L_51:
        if (if-nez(p1)) goto L_58;
        tierControlBackground = 0;
      L_58:
        tierControlBackground = p12;
      L_5c:
        if (if-nez(p12)) goto L_63;
        tierControlForeground = 0;
      L_63:
        tierControlForeground = p13;
      L_67:
        if (if-nez(p13)) goto L_6e;
        tierControlSelectedBackground = 0;
      L_6e:
        tierControlSelectedBackground = p14;
      L_72:
        if (if-nez(p0)) goto L_79;
        tierControlSelectedForeground = 0;
        return;
      L_79:
        tierControlSelectedForeground = p15;
        return;
      L_7e:
        PaywallData$Configuration$Colors$$serializer.getDescriptor();
        de4.H(p15, 51, PaywallData$Configuration$Colors$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallData$Configuration$Colors(PaywallColor p0, PaywallColor p1, PaywallColor p2, PaywallColor p3, PaywallColor p4, PaywallColor p5, PaywallColor p6, PaywallColor p7, PaywallColor p8, PaywallColor p9, PaywallColor p10, PaywallColor p11, PaywallColor p12, PaywallColor p13, PaywallColor p14) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        background = p0;
        text1 = p1;
        text2 = p2;
        text3 = p3;
        callToActionBackground = p4;
        callToActionForeground = p5;
        callToActionSecondaryBackground = p6;
        accent1 = p7;
        accent2 = p8;
        accent3 = p9;
        closeButton = p10;
        tierControlBackground = p11;
        tierControlForeground = p12;
        tierControlSelectedBackground = p13;
        tierControlSelectedForeground = p14;
        return;
    }

    public PaywallData$Configuration$Colors(PaywallColor p0, PaywallColor p1, PaywallColor p2, PaywallColor p3, PaywallColor p4, PaywallColor p5, PaywallColor p6, PaywallColor p7, PaywallColor p8, PaywallColor p9, PaywallColor p10, PaywallColor p11, PaywallColor p12, PaywallColor p13, PaywallColor p14, int p15, DefaultConstructorMarker p16) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v1)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v1)) goto L_19;
      L_19:
      L_1b:
        if (if-eqz(v1)) goto L_21;
      L_21:
      L_23:
        if (if-eqz(v1)) goto L_29;
      L_29:
      L_2b:
        if (if-eqz(v1)) goto L_31;
      L_31:
      L_33:
        if (if-eqz(v1)) goto L_39;
      L_39:
      L_3b:
        if (if-eqz(v1)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v1)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(v1)) goto L_53;
      L_53:
      L_55:
        if (if-eqz(p15)) goto L_66;
      L_5b:
      L_66:
      L_69:
        new PaywallData$Configuration$Colors(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static void getAccent1$annotations() {
        return;
    }

    public static void getAccent2$annotations() {
        return;
    }

    public static void getAccent3$annotations() {
        return;
    }

    public static void getBackground$annotations() {
        return;
    }

    public static void getCallToActionBackground$annotations() {
        return;
    }

    public static void getCallToActionForeground$annotations() {
        return;
    }

    public static void getCallToActionSecondaryBackground$annotations() {
        return;
    }

    public static void getCloseButton$annotations() {
        return;
    }

    public static void getText1$annotations() {
        return;
    }

    public static void getText2$annotations() {
        return;
    }

    public static void getText3$annotations() {
        return;
    }

    public static void getTierControlBackground$annotations() {
        return;
    }

    public static void getTierControlForeground$annotations() {
        return;
    }

    public static void getTierControlSelectedBackground$annotations() {
        return;
    }

    public static void getTierControlSelectedForeground$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallData$Configuration$Colors p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, PaywallColor$Serializer.INSTANCE, background);
        p1.V(p2, 1, PaywallColor$Serializer.INSTANCE, text1);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_15;
      L_15:
        if (if-eqz(text2)) goto L_1f;
      L_19:
        p1.A(p2, 2, PaywallColor$Serializer.INSTANCE, text2);
      L_1f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_26;
      L_26:
        if (if-eqz(text3)) goto L_30;
      L_2a:
        p1.A(p2, 3, PaywallColor$Serializer.INSTANCE, text3);
      L_30:
        p1.V(p2, 4, PaywallColor$Serializer.INSTANCE, callToActionBackground);
        p1.V(p2, 5, PaywallColor$Serializer.INSTANCE, callToActionForeground);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_43;
      L_43:
        if (if-eqz(callToActionSecondaryBackground)) goto L_4d;
      L_47:
        p1.A(p2, 6, PaywallColor$Serializer.INSTANCE, callToActionSecondaryBackground);
      L_4d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_54;
      L_54:
        if (if-eqz(accent1)) goto L_5e;
      L_58:
        p1.A(p2, 7, PaywallColor$Serializer.INSTANCE, accent1);
      L_5e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_65;
      L_65:
        if (if-eqz(accent2)) goto L_70;
      L_69:
        p1.A(p2, 8, PaywallColor$Serializer.INSTANCE, accent2);
      L_70:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_77;
      L_77:
        if (if-eqz(accent3)) goto L_82;
      L_7b:
        p1.A(p2, 9, PaywallColor$Serializer.INSTANCE, accent3);
      L_82:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_89;
      L_89:
        if (if-eqz(closeButton)) goto L_94;
      L_8d:
        p1.A(p2, 10, PaywallColor$Serializer.INSTANCE, closeButton);
      L_94:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9b;
      L_9b:
        if (if-eqz(tierControlBackground)) goto L_a6;
      L_9f:
        p1.A(p2, 11, PaywallColor$Serializer.INSTANCE, tierControlBackground);
      L_a6:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_ad;
      L_ad:
        if (if-eqz(tierControlForeground)) goto L_b8;
      L_b1:
        p1.A(p2, 12, PaywallColor$Serializer.INSTANCE, tierControlForeground);
      L_b8:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_bf;
      L_bf:
        if (if-eqz(tierControlSelectedBackground)) goto L_ca;
      L_c3:
        p1.A(p2, 13, PaywallColor$Serializer.INSTANCE, tierControlSelectedBackground);
      L_ca:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d1;
      L_d1:
        if (if-eqz(tierControlSelectedForeground)) goto L_dc;
      L_d5:
        p1.A(p2, 14, PaywallColor$Serializer.INSTANCE, tierControlSelectedForeground);
      L_dc:
        return;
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
        Intrinsics.c(text1, text1);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(text2, text2);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(text3, text3);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(callToActionBackground, callToActionBackground);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(callToActionForeground, callToActionForeground);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(callToActionSecondaryBackground, callToActionSecondaryBackground);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(accent1, accent1);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(accent2, accent2);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        Intrinsics.c(accent3, accent3);
        if (if-nez(Intrinsics.c(..))) goto L_7a;
        return 0;
      L_7a:
        Intrinsics.c(closeButton, closeButton);
        if (if-nez(Intrinsics.c(..))) goto L_85;
        return 0;
      L_85:
        Intrinsics.c(tierControlBackground, tierControlBackground);
        if (if-nez(Intrinsics.c(..))) goto L_90;
        return 0;
      L_90:
        Intrinsics.c(tierControlForeground, tierControlForeground);
        if (if-nez(Intrinsics.c(..))) goto L_9b;
        return 0;
      L_9b:
        Intrinsics.c(tierControlSelectedBackground, tierControlSelectedBackground);
        if (if-nez(Intrinsics.c(..))) goto L_a6;
        return 0;
      L_a6:
        Intrinsics.c(tierControlSelectedForeground, tierControlSelectedForeground);
        if (if-nez(Intrinsics.c(..))) goto L_b1;
        return 0;
      L_b1:
        return 1;
    }

    public final PaywallColor getAccent1() {
        return accent1;
    }

    public final PaywallColor getAccent2() {
        return accent2;
    }

    public final PaywallColor getAccent3() {
        return accent3;
    }

    public final PaywallColor getBackground() {
        return background;
    }

    public final PaywallColor getCallToActionBackground() {
        return callToActionBackground;
    }

    public final PaywallColor getCallToActionForeground() {
        return callToActionForeground;
    }

    public final PaywallColor getCallToActionSecondaryBackground() {
        return callToActionSecondaryBackground;
    }

    public final PaywallColor getCloseButton() {
        return closeButton;
    }

    public final PaywallColor getText1() {
        return text1;
    }

    public final PaywallColor getText2() {
        return text2;
    }

    public final PaywallColor getText3() {
        return text3;
    }

    public final PaywallColor getTierControlBackground() {
        return tierControlBackground;
    }

    public final PaywallColor getTierControlForeground() {
        return tierControlForeground;
    }

    public final PaywallColor getTierControlSelectedBackground() {
        return tierControlSelectedBackground;
    }

    public final PaywallColor getTierControlSelectedForeground() {
        return tierControlSelectedForeground;
    }

    public int hashCode() {
        background.hashCode();
        text1.hashCode();
        if (if-nez(text2)) goto L_18;
      L_18:
        0.hashCode();
      L_1c:
        if (if-nez(text3)) goto L_25;
      L_25:
        0.hashCode();
      L_29:
        callToActionBackground.hashCode();
        callToActionForeground.hashCode();
        if (if-nez(callToActionSecondaryBackground)) goto L_44;
      L_44:
        0.hashCode();
      L_48:
        if (if-nez(accent1)) goto L_51;
      L_51:
        0.hashCode();
      L_55:
        if (if-nez(accent2)) goto L_5e;
      L_5e:
        0.hashCode();
      L_62:
        if (if-nez(accent3)) goto L_6b;
      L_6b:
        0.hashCode();
      L_6f:
        if (if-nez(closeButton)) goto L_78;
      L_78:
        0.hashCode();
      L_7c:
        if (if-nez(tierControlBackground)) goto L_85;
      L_85:
        0.hashCode();
      L_89:
        if (if-nez(tierControlForeground)) goto L_92;
      L_92:
        0.hashCode();
      L_96:
        if (if-nez(tierControlSelectedBackground)) goto L_9f;
      L_9f:
        0.hashCode();
      L_a3:
        if (if-nez(tierControlSelectedForeground)) goto L_ab;
      L_ab:
        tierControlSelectedForeground.hashCode();
      L_af:
        return PaywallColor.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Colors(background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", text1=");
        new StringBuilder(..).append(text1);
        new StringBuilder(..).append(", text2=");
        new StringBuilder(..).append(text2);
        new StringBuilder(..).append(", text3=");
        new StringBuilder(..).append(text3);
        new StringBuilder(..).append(", callToActionBackground=");
        new StringBuilder(..).append(callToActionBackground);
        new StringBuilder(..).append(", callToActionForeground=");
        new StringBuilder(..).append(callToActionForeground);
        new StringBuilder(..).append(", callToActionSecondaryBackground=");
        new StringBuilder(..).append(callToActionSecondaryBackground);
        new StringBuilder(..).append(", accent1=");
        new StringBuilder(..).append(accent1);
        new StringBuilder(..).append(", accent2=");
        new StringBuilder(..).append(accent2);
        new StringBuilder(..).append(", accent3=");
        new StringBuilder(..).append(accent3);
        new StringBuilder(..).append(", closeButton=");
        new StringBuilder(..).append(closeButton);
        new StringBuilder(..).append(", tierControlBackground=");
        new StringBuilder(..).append(tierControlBackground);
        new StringBuilder(..).append(", tierControlForeground=");
        new StringBuilder(..).append(tierControlForeground);
        new StringBuilder(..).append(", tierControlSelectedBackground=");
        new StringBuilder(..).append(tierControlSelectedBackground);
        new StringBuilder(..).append(", tierControlSelectedForeground=");
        new StringBuilder(..).append(tierControlSelectedForeground);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$Colors$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$Colors$$serializer {
    public static final PaywallData$Configuration$Colors$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallData$Configuration$Colors$$serializer();
        INSTANCE = new PaywallData$Configuration$Colors$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.PaywallData.Configuration.Colors", new PaywallData$Configuration$Colors$$serializer(..), 15);
        PluginGeneratedSerialDescriptor.j("background", 0);
        PluginGeneratedSerialDescriptor.j("text_1", 0);
        PluginGeneratedSerialDescriptor.j("text_2", 1);
        PluginGeneratedSerialDescriptor.j("text_3", 1);
        PluginGeneratedSerialDescriptor.j("call_to_action_background", 0);
        PluginGeneratedSerialDescriptor.j("call_to_action_foreground", 0);
        PluginGeneratedSerialDescriptor.j("call_to_action_secondary_background", 1);
        PluginGeneratedSerialDescriptor.j("accent_1", 1);
        PluginGeneratedSerialDescriptor.j("accent_2", 1);
        PluginGeneratedSerialDescriptor.j("accent_3", 1);
        PluginGeneratedSerialDescriptor.j("close_button", 1);
        PluginGeneratedSerialDescriptor.j("tier_control_background", 1);
        PluginGeneratedSerialDescriptor.j("tier_control_foreground", 1);
        PluginGeneratedSerialDescriptor.j("tier_control_selected_background", 1);
        PluginGeneratedSerialDescriptor.j("tier_control_selected_foreground", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallData$Configuration$Colors$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        return 15;
    }

    public PaywallData$Configuration$Colors deserialize(Decoder p0) {
        p0.getClass();
        PaywallData$Configuration$Colors$$serializer.getDescriptor();
        p0.a(PaywallData$Configuration$Colors$$serializer.getDescriptor(..));
      L_23:
        if (if-eqz(1)) goto L_170;
        Decoder.a(..).u(PaywallData$Configuration$Colors$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 14, PaywallColor$Serializer.INSTANCE, 0);
      L_40:
        Decoder.a(..).a0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 13, PaywallColor$Serializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 12, PaywallColor$Serializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 11, PaywallColor$Serializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 10, PaywallColor$Serializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 9, PaywallColor$Serializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 8, PaywallColor$Serializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 7, PaywallColor$Serializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 6, PaywallColor$Serializer.INSTANCE, 0);
        Decoder.a(..).c0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 5, PaywallColor$Serializer.INSTANCE, 0);
        Decoder.a(..).c0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 4, PaywallColor$Serializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 3, PaywallColor$Serializer.INSTANCE, 4);
      L_108:
        Decoder.a(..).a0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 2, PaywallColor$Serializer.INSTANCE, kp0.c0(..));
      L_121:
        Decoder.a(..).c0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 1, PaywallColor$Serializer.INSTANCE, 0);
        Decoder.a(..).c0(PaywallData$Configuration$Colors$$serializer.getDescriptor(..), 0, PaywallColor$Serializer.INSTANCE, 0);
      L_159:
      L_170:
        Decoder.a(..).b(PaywallData$Configuration$Colors$$serializer.getDescriptor(..));
        new PaywallData$Configuration$Colors(0, kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..));
        return new PaywallData$Configuration$Colors(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallData$Configuration$Colors$$serializer.deserialize(p0);
        return PaywallData$Configuration$Colors$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallData$Configuration$Colors$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallData$Configuration$Colors p1) {
        p0.getClass();
        p1.getClass();
        PaywallData$Configuration$Colors$$serializer.getDescriptor();
        p0.a(PaywallData$Configuration$Colors$$serializer.getDescriptor(..));
        PaywallData$Configuration$Colors.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallData$Configuration$Colors$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallData$Configuration$Colors$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallData$Configuration$Colors$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$Colors$Companion
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$Colors$Companion {
    private PaywallData$Configuration$Colors$Companion() {
        new Object();
        return;
    }

    public PaywallData$Configuration$Colors$Companion(DefaultConstructorMarker p0) {
        new PaywallData$Configuration$Colors$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallData$Configuration$Colors$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$Companion
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$Companion {
    private PaywallData$Configuration$Companion() {
        new Object();
        return;
    }

    public PaywallData$Configuration$Companion(DefaultConstructorMarker p0) {
        new PaywallData$Configuration$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallData$Configuration$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$Images
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$Images {
    public static final PaywallData$Configuration$Images$Companion Companion;
    private final String background;
    private final String header;
    private final String icon;

    static <clinit>() {
        new PaywallData$Configuration$Images$Companion(0);
        Companion = new PaywallData$Configuration$Images$Companion(..);
        return;
    }

    public PaywallData$Configuration$Images() {
        new PaywallData$Configuration$Images(0, 0, 0, 7, 0);
        return;
    }

    public PaywallData$Configuration$Images(int p0, String p1, String p2, String p3, ih5 p4) {
        new Object();
        if (if-nez(p4)) goto L_b;
        header = 0;
      L_b:
        header = p1;
      L_d:
        if (if-nez(p1)) goto L_14;
        background = 0;
      L_14:
        background = p2;
      L_16:
        if (if-nez(p0)) goto L_1d;
        icon = 0;
        return;
      L_1d:
        icon = p3;
        return;
    }

    public PaywallData$Configuration$Images(String p0, String p1, String p2) {
        new Object();
        header = p0;
        background = p1;
        icon = p2;
        return;
    }

    public PaywallData$Configuration$Images(String p0, String p1, String p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p4)) goto L_b;
      L_b:
        if (if-eqz(p3)) goto L_10;
      L_10:
        new PaywallData$Configuration$Images(0, 0, 0);
        return;
    }

    public static void getBackground$annotations() {
        return;
    }

    public static void getHeader$annotations() {
        return;
    }

    public static void getIcon$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallData$Configuration$Images p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(header)) goto L_13;
      L_b:
        p1.A(p2, 0, EmptyStringToNullSerializer.INSTANCE, header);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(background)) goto L_26;
      L_1e:
        p1.A(p2, 1, EmptyStringToNullSerializer.INSTANCE, background);
      L_26:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2d;
      L_2d:
        if (if-eqz(icon)) goto L_39;
      L_31:
        p1.A(p2, 2, EmptyStringToNullSerializer.INSTANCE, icon);
      L_39:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(header, header);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(icon, icon);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final List getAll$purchases_defaultsRelease() {
        yp.v(v2);
        return yp.v(..);
    }

    public final String getBackground() {
        return background;
    }

    public final String getHeader() {
        return header;
    }

    public final String getIcon() {
        return icon;
    }

    public int hashCode() {
        if (if-nez(header)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(background)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(icon)) goto L_1f;
      L_1f:
        icon.hashCode();
      L_23:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Images(header=");
        new StringBuilder(..).append(header);
        new StringBuilder(..).append(", background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", icon=");
        sx2.r(new StringBuilder(..), icon, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$Images$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$Images$$serializer {
    public static final PaywallData$Configuration$Images$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallData$Configuration$Images$$serializer();
        INSTANCE = new PaywallData$Configuration$Images$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.PaywallData.Configuration.Images", new PaywallData$Configuration$Images$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("header", 1);
        PluginGeneratedSerialDescriptor.j("background", 1);
        PluginGeneratedSerialDescriptor.j("icon", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallData$Configuration$Images$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        return 3;
    }

    public PaywallData$Configuration$Images deserialize(Decoder p0) {
        p0.getClass();
        PaywallData$Configuration$Images$$serializer.getDescriptor();
        p0.a(PaywallData$Configuration$Images$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_4d;
        Decoder.a(..).u(PaywallData$Configuration$Images$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4b;
        if (if-eqz(kp0.u(..))) goto L_3f;
        if (if-eq(kp0.u(..), 1)) goto L_33;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        Decoder.a(..).a0(PaywallData$Configuration$Images$$serializer.getDescriptor(..), 2, EmptyStringToNullSerializer.INSTANCE, 0);
      L_2f:
        l61.f(kp0.a0(..));
        return 0;
      L_33:
        Decoder.a(..).a0(PaywallData$Configuration$Images$$serializer.getDescriptor(..), 1, EmptyStringToNullSerializer.INSTANCE, 0);
      L_3f:
        Decoder.a(..).a0(PaywallData$Configuration$Images$$serializer.getDescriptor(..), 0, EmptyStringToNullSerializer.INSTANCE, 0);
      L_4b:
      L_4d:
        Decoder.a(..).b(PaywallData$Configuration$Images$$serializer.getDescriptor(..));
        new PaywallData$Configuration$Images(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new PaywallData$Configuration$Images(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallData$Configuration$Images$$serializer.deserialize(p0);
        return PaywallData$Configuration$Images$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallData$Configuration$Images$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallData$Configuration$Images p1) {
        p0.getClass();
        p1.getClass();
        PaywallData$Configuration$Images$$serializer.getDescriptor();
        p0.a(PaywallData$Configuration$Images$$serializer.getDescriptor(..));
        PaywallData$Configuration$Images.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallData$Configuration$Images$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallData$Configuration$Images$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallData$Configuration$Images$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$Images$Companion
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$Images$Companion {
    private PaywallData$Configuration$Images$Companion() {
        new Object();
        return;
    }

    public PaywallData$Configuration$Images$Companion(DefaultConstructorMarker p0) {
        new PaywallData$Configuration$Images$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallData$Configuration$Images$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$Tier
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$Tier {
    private static final KSerializer[] $childSerializers;
    public static final PaywallData$Configuration$Tier$Companion Companion;
    private final String defaultPackageId;
    private final String id;
    private final List packageIds;

    static <clinit>() {
        new PaywallData$Configuration$Tier$Companion(0);
        Companion = new PaywallData$Configuration$Tier$Companion(..);
        new ep(bw5.a, 0);
        $childSerializers = 3;
        return;
    }

    public PaywallData$Configuration$Tier(int p0, String p1, List p2, String p3, ih5 p4) {
        if (if-ne(7, p4)) goto L_f;
        new Object();
        id = p1;
        packageIds = p2;
        defaultPackageId = p3;
        return;
      L_f:
        PaywallData$Configuration$Tier$$serializer.getDescriptor();
        de4.H(p0, 7, PaywallData$Configuration$Tier$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallData$Configuration$Tier(String p0, List p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        id = p0;
        packageIds = p1;
        defaultPackageId = p2;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return PaywallData$Configuration$Tier.$childSerializers;
    }

    public static void getDefaultPackageId$annotations() {
        return;
    }

    public static void getPackageIds$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallData$Configuration$Tier p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, id);
        p1.V(p2, 1, PaywallData$Configuration$Tier.$childSerializers, packageIds);
        p1.U(p2, 2, defaultPackageId);
        return;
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
        Intrinsics.c(packageIds, packageIds);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(defaultPackageId, defaultPackageId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getDefaultPackageId() {
        return defaultPackageId;
    }

    public final String getId() {
        return id;
    }

    public final List getPackageIds() {
        return packageIds;
    }

    public int hashCode() {
        id.hashCode();
        xp5.d(String.hashCode(..), 31, packageIds);
        defaultPackageId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Tier(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", packageIds=");
        new StringBuilder(..).append(packageIds);
        new StringBuilder(..).append(", defaultPackageId=");
        sx2.r(new StringBuilder(..), defaultPackageId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$Tier$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$Tier$$serializer {
    public static final PaywallData$Configuration$Tier$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallData$Configuration$Tier$$serializer();
        INSTANCE = new PaywallData$Configuration$Tier$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.PaywallData.Configuration.Tier", new PaywallData$Configuration$Tier$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("packages", 0);
        PluginGeneratedSerialDescriptor.j("default_package", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallData$Configuration$Tier$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        PaywallData$Configuration$Tier.access$get$childSerializers$cp();
        return 3;
    }

    public PaywallData$Configuration$Tier deserialize(Decoder p0) {
        p0.getClass();
        PaywallData$Configuration$Tier$$serializer.getDescriptor();
        p0.a(PaywallData$Configuration$Tier$$serializer.getDescriptor(..));
        PaywallData$Configuration$Tier.access$get$childSerializers$cp();
      L_17:
        if (if-eqz(1)) goto L_49;
        Decoder.a(..).u(PaywallData$Configuration$Tier$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_47;
        if (if-eqz(kp0.u(..))) goto L_40;
        if (if-eq(kp0.u(..), 1)) goto L_32;
        if (if-ne(kp0.u(..), 2)) goto L_2e;
        Decoder.a(..).r(PaywallData$Configuration$Tier$$serializer.getDescriptor(..), 2);
      L_2e:
        l61.f(kp0.u(..));
        return 0;
      L_32:
        Decoder.a(..).c0(PaywallData$Configuration$Tier$$serializer.getDescriptor(..), 1, kp0.u(..), 0);
      L_40:
        Decoder.a(..).r(PaywallData$Configuration$Tier$$serializer.getDescriptor(..), 0);
      L_47:
      L_49:
        Decoder.a(..).b(PaywallData$Configuration$Tier$$serializer.getDescriptor(..));
        new PaywallData$Configuration$Tier(0, kp0.r(..), kp0.c0(..), kp0.r(..), 0);
        return new PaywallData$Configuration$Tier(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallData$Configuration$Tier$$serializer.deserialize(p0);
        return PaywallData$Configuration$Tier$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallData$Configuration$Tier$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallData$Configuration$Tier p1) {
        p0.getClass();
        p1.getClass();
        PaywallData$Configuration$Tier$$serializer.getDescriptor();
        p0.a(PaywallData$Configuration$Tier$$serializer.getDescriptor(..));
        PaywallData$Configuration$Tier.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallData$Configuration$Tier$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallData$Configuration$Tier$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallData$Configuration$Tier$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$Configuration$Tier$Companion
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$Configuration$Tier$Companion {
    private PaywallData$Configuration$Tier$Companion() {
        new Object();
        return;
    }

    public PaywallData$Configuration$Tier$Companion(DefaultConstructorMarker p0) {
        new PaywallData$Configuration$Tier$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallData$Configuration$Tier$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$LocalizedConfiguration
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$LocalizedConfiguration {
    private static final KSerializer[] $childSerializers;
    public static final PaywallData$LocalizedConfiguration$Companion Companion;
    private final String callToAction;
    private final String callToActionWithIntroOffer;
    private final String callToActionWithMultipleIntroOffers;
    private final List features;
    private final String offerDetails;
    private final String offerDetailsWithIntroOffer;
    private final String offerDetailsWithMultipleIntroOffers;
    private final String offerName;
    private final Map offerOverrides;
    private final String subtitle;
    private final String tierName;
    private final String title;

    static <clinit>() {
        new PaywallData$LocalizedConfiguration$Companion(0);
        Companion = new PaywallData$LocalizedConfiguration$Companion(..);
        new ep(PaywallData$LocalizedConfiguration$Feature$$serializer.INSTANCE, 0);
        new kb2(bw5.a, PaywallData$LocalizedConfiguration$OfferOverride$$serializer.INSTANCE, 1);
        $childSerializers = 12;
        return;
    }

    public PaywallData$LocalizedConfiguration(int p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, List p10, String p11, Map p12, ih5 p13) {
        if (if-ne(5, v0)) goto L_6e;
        new Object();
        title = p1;
        if (if-nez(p1)) goto L_12;
        subtitle = 0;
      L_12:
        subtitle = p2;
      L_14:
        callToAction = p3;
        if (if-nez(p1)) goto L_1d;
        callToActionWithIntroOffer = 0;
      L_1d:
        callToActionWithIntroOffer = p4;
      L_1f:
        if (if-nez(p1)) goto L_26;
        callToActionWithMultipleIntroOffers = 0;
      L_26:
        callToActionWithMultipleIntroOffers = p5;
      L_28:
        if (if-nez(p1)) goto L_2f;
        offerDetails = 0;
      L_2f:
        offerDetails = p6;
      L_31:
        if (if-nez(p1)) goto L_38;
        offerDetailsWithIntroOffer = 0;
      L_38:
        offerDetailsWithIntroOffer = p7;
      L_3a:
        if (if-nez(p1)) goto L_41;
        offerDetailsWithMultipleIntroOffers = 0;
      L_41:
        offerDetailsWithMultipleIntroOffers = p8;
      L_43:
        if (if-nez(p1)) goto L_4a;
        offerName = 0;
      L_4a:
        offerName = p9;
      L_4c:
        if (if-nez(p1)) goto L_55;
        features = EmptyList.d;
      L_55:
        features = p10;
      L_57:
        if (if-nez(EmptyList.d)) goto L_5e;
        tierName = 0;
      L_5e:
        tierName = p11;
      L_60:
        if (if-nez(p0)) goto L_6b;
        c.c();
      L_68:
        offerOverrides = c.c(..);
        return;
      L_6b:
      L_6e:
        PaywallData$LocalizedConfiguration$$serializer.getDescriptor();
        de4.H(p12, 5, PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallData$LocalizedConfiguration(String p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, List p9, String p10, Map p11) {
        p0.getClass();
        p2.getClass();
        p9.getClass();
        p11.getClass();
        new Object();
        title = p0;
        subtitle = p1;
        callToAction = p2;
        callToActionWithIntroOffer = p3;
        callToActionWithMultipleIntroOffers = p4;
        offerDetails = p5;
        offerDetailsWithIntroOffer = p6;
        offerDetailsWithMultipleIntroOffers = p7;
        offerName = p8;
        features = p9;
        tierName = p10;
        offerOverrides = p11;
        return;
    }

    public PaywallData$LocalizedConfiguration(String p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, List p9, String p10, Map p11, int p12, DefaultConstructorMarker p13) {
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
        if (if-eqz(p13)) goto L_1f;
      L_1f:
        if (if-eqz(p13)) goto L_24;
      L_24:
        if (if-eqz(p13)) goto L_2a;
      L_2a:
        if (if-eqz(p13)) goto L_2f;
      L_2f:
        if (if-eqz(p12)) goto L_37;
        c.c();
      L_37:
        new PaywallData$LocalizedConfiguration(p0, 0, p2, 0, 0, 0, 0, 0, 0, EmptyList.d, 0, c.c(..));
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return PaywallData$LocalizedConfiguration.$childSerializers;
    }

    public static void getCallToAction$annotations() {
        return;
    }

    public static void getCallToActionWithIntroOffer$annotations() {
        return;
    }

    public static void getCallToActionWithMultipleIntroOffers$annotations() {
        return;
    }

    public static void getOfferDetails$annotations() {
        return;
    }

    public static void getOfferDetailsWithIntroOffer$annotations() {
        return;
    }

    public static void getOfferDetailsWithMultipleIntroOffers$annotations() {
        return;
    }

    public static void getOfferName$annotations() {
        return;
    }

    public static void getOfferOverrides$annotations() {
        return;
    }

    public static void getSubtitle$annotations() {
        return;
    }

    public static void getTierName$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallData$LocalizedConfiguration p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, title);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f;
      L_f:
        if (if-eqz(subtitle)) goto L_1b;
      L_13:
        p1.A(p2, 1, EmptyStringToNullSerializer.INSTANCE, subtitle);
      L_1b:
        p1.U(p2, 2, callToAction);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_28;
      L_28:
        if (if-eqz(callToActionWithIntroOffer)) goto L_34;
      L_2c:
        p1.A(p2, 3, EmptyStringToNullSerializer.INSTANCE, callToActionWithIntroOffer);
      L_34:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_3b;
      L_3b:
        if (if-eqz(callToActionWithMultipleIntroOffers)) goto L_47;
      L_3f:
        p1.A(p2, 4, EmptyStringToNullSerializer.INSTANCE, callToActionWithMultipleIntroOffers);
      L_47:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4e;
      L_4e:
        if (if-eqz(offerDetails)) goto L_5a;
      L_52:
        p1.A(p2, 5, EmptyStringToNullSerializer.INSTANCE, offerDetails);
      L_5a:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_61;
      L_61:
        if (if-eqz(offerDetailsWithIntroOffer)) goto L_6d;
      L_65:
        p1.A(p2, 6, EmptyStringToNullSerializer.INSTANCE, offerDetailsWithIntroOffer);
      L_6d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_74;
      L_74:
        if (if-eqz(offerDetailsWithMultipleIntroOffers)) goto L_80;
      L_78:
        p1.A(p2, 7, EmptyStringToNullSerializer.INSTANCE, offerDetailsWithMultipleIntroOffers);
      L_80:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_87;
      L_87:
        if (if-eqz(offerName)) goto L_94;
      L_8b:
        p1.A(p2, 8, EmptyStringToNullSerializer.INSTANCE, offerName);
      L_94:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9b;
      L_9b:
        Intrinsics.c(features, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_b0;
      L_a5:
        p1.V(p2, 9, EmptyList.d, features);
      L_b0:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b7;
      L_b7:
        if (if-eqz(tierName)) goto L_c4;
      L_bb:
        p1.A(p2, 10, EmptyStringToNullSerializer.INSTANCE, tierName);
      L_c4:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_cb;
      L_cb:
        c.c();
        Intrinsics.c(offerOverrides, c.c(..));
        if (if-nez(Intrinsics.c(..))) goto L_e2;
      L_d7:
        p1.V(p2, 11, PaywallData$LocalizedConfiguration.$childSerializers, offerOverrides);
      L_e2:
        return;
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
        Intrinsics.c(subtitle, subtitle);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(callToAction, callToAction);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(callToActionWithIntroOffer, callToActionWithIntroOffer);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(callToActionWithMultipleIntroOffers, callToActionWithMultipleIntroOffers);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(offerDetails, offerDetails);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(offerDetailsWithIntroOffer, offerDetailsWithIntroOffer);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(offerDetailsWithMultipleIntroOffers, offerDetailsWithMultipleIntroOffers);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(offerName, offerName);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        Intrinsics.c(features, features);
        if (if-nez(Intrinsics.c(..))) goto L_7a;
        return 0;
      L_7a:
        Intrinsics.c(tierName, tierName);
        if (if-nez(Intrinsics.c(..))) goto L_85;
        return 0;
      L_85:
        Intrinsics.c(offerOverrides, offerOverrides);
        if (if-nez(Intrinsics.c(..))) goto L_90;
        return 0;
      L_90:
        return 1;
    }

    public final String getCallToAction() {
        return callToAction;
    }

    public final String getCallToActionWithIntroOffer() {
        return callToActionWithIntroOffer;
    }

    public final String getCallToActionWithMultipleIntroOffers() {
        return callToActionWithMultipleIntroOffers;
    }

    public final List getFeatures() {
        return features;
    }

    public final String getOfferDetails() {
        return offerDetails;
    }

    public final String getOfferDetailsWithIntroOffer() {
        return offerDetailsWithIntroOffer;
    }

    public final String getOfferDetailsWithMultipleIntroOffers() {
        return offerDetailsWithMultipleIntroOffers;
    }

    public final String getOfferName() {
        return offerName;
    }

    public final Map getOfferOverrides() {
        return offerOverrides;
    }

    public final String getSubtitle() {
        return subtitle;
    }

    public final String getTierName() {
        return tierName;
    }

    public final String getTitle() {
        return title;
    }

    public int hashCode() {
        title.hashCode();
        if (if-nez(subtitle)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        xp5.f(String.hashCode(..), callToAction, 31);
        if (if-nez(callToActionWithIntroOffer)) goto L_22;
      L_22:
        0.hashCode();
      L_26:
        if (if-nez(callToActionWithMultipleIntroOffers)) goto L_2e;
      L_2e:
        0.hashCode();
      L_32:
        if (if-nez(offerDetails)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(offerDetailsWithIntroOffer)) goto L_46;
      L_46:
        0.hashCode();
      L_4a:
        if (if-nez(offerDetailsWithMultipleIntroOffers)) goto L_52;
      L_52:
        0.hashCode();
      L_56:
        if (if-nez(offerName)) goto L_5e;
      L_5e:
        0.hashCode();
      L_62:
        xp5.d(xp5.f(..), 31, features);
        if (if-nez(tierName)) goto L_6f;
      L_6f:
        tierName.hashCode();
      L_73:
        offerOverrides.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("LocalizedConfiguration(title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", subtitle=");
        new StringBuilder(..).append(subtitle);
        new StringBuilder(..).append(", callToAction=");
        new StringBuilder(..).append(callToAction);
        new StringBuilder(..).append(", callToActionWithIntroOffer=");
        new StringBuilder(..).append(callToActionWithIntroOffer);
        new StringBuilder(..).append(", callToActionWithMultipleIntroOffers=");
        new StringBuilder(..).append(callToActionWithMultipleIntroOffers);
        new StringBuilder(..).append(", offerDetails=");
        new StringBuilder(..).append(offerDetails);
        new StringBuilder(..).append(", offerDetailsWithIntroOffer=");
        new StringBuilder(..).append(offerDetailsWithIntroOffer);
        new StringBuilder(..).append(", offerDetailsWithMultipleIntroOffers=");
        new StringBuilder(..).append(offerDetailsWithMultipleIntroOffers);
        new StringBuilder(..).append(", offerName=");
        new StringBuilder(..).append(offerName);
        new StringBuilder(..).append(", features=");
        new StringBuilder(..).append(features);
        new StringBuilder(..).append(", tierName=");
        new StringBuilder(..).append(tierName);
        new StringBuilder(..).append(", offerOverrides=");
        xp5.o(new StringBuilder(..), offerOverrides, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$LocalizedConfiguration$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$LocalizedConfiguration$$serializer {
    public static final PaywallData$LocalizedConfiguration$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallData$LocalizedConfiguration$$serializer();
        INSTANCE = new PaywallData$LocalizedConfiguration$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.PaywallData.LocalizedConfiguration", new PaywallData$LocalizedConfiguration$$serializer(..), 12);
        PluginGeneratedSerialDescriptor.j("title", 0);
        PluginGeneratedSerialDescriptor.j("subtitle", 1);
        PluginGeneratedSerialDescriptor.j("call_to_action", 0);
        PluginGeneratedSerialDescriptor.j("call_to_action_with_intro_offer", 1);
        PluginGeneratedSerialDescriptor.j("call_to_action_with_multiple_intro_offers", 1);
        PluginGeneratedSerialDescriptor.j("offer_details", 1);
        PluginGeneratedSerialDescriptor.j("offer_details_with_intro_offer", 1);
        PluginGeneratedSerialDescriptor.j("offer_details_with_multiple_intro_offers", 1);
        PluginGeneratedSerialDescriptor.j("offer_name", 1);
        PluginGeneratedSerialDescriptor.j("features", 1);
        PluginGeneratedSerialDescriptor.j("tier_name", 1);
        PluginGeneratedSerialDescriptor.j("offer_overrides", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallData$LocalizedConfiguration$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        PaywallData$LocalizedConfiguration.access$get$childSerializers$cp();
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        return 12;
    }

    public PaywallData$LocalizedConfiguration deserialize(Decoder p0) {
        p0.getClass();
        PaywallData$LocalizedConfiguration$$serializer.getDescriptor();
        p0.a(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..));
        PaywallData$LocalizedConfiguration.access$get$childSerializers$cp();
      L_23:
        if (if-eqz(1)) goto L_107;
        Decoder.a(..).u(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).c0(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..), 11, v19, 0);
      L_44:
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..), 10, EmptyStringToNullSerializer.INSTANCE, 0);
        Decoder.a(..).c0(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..), 9, 10, 0);
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..), 8, EmptyStringToNullSerializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..), 7, EmptyStringToNullSerializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..), 6, EmptyStringToNullSerializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..), 5, EmptyStringToNullSerializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..), 4, EmptyStringToNullSerializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..), 3, EmptyStringToNullSerializer.INSTANCE, 0);
        Decoder.a(..).r(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..), 2);
      L_df:
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..), 1, EmptyStringToNullSerializer.INSTANCE, 0);
        Decoder.a(..).r(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..), 0);
      L_107:
        Decoder.a(..).b(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..));
        new PaywallData$LocalizedConfiguration(0, kp0.r(..), kp0.a0(..), kp0.r(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.c0(..), 0);
        return new PaywallData$LocalizedConfiguration(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallData$LocalizedConfiguration$$serializer.deserialize(p0);
        return PaywallData$LocalizedConfiguration$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallData$LocalizedConfiguration$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallData$LocalizedConfiguration p1) {
        p0.getClass();
        p1.getClass();
        PaywallData$LocalizedConfiguration$$serializer.getDescriptor();
        p0.a(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..));
        PaywallData$LocalizedConfiguration.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallData$LocalizedConfiguration$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallData$LocalizedConfiguration$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$LocalizedConfiguration$Companion
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$LocalizedConfiguration$Companion {
    private PaywallData$LocalizedConfiguration$Companion() {
        new Object();
        return;
    }

    public PaywallData$LocalizedConfiguration$Companion(DefaultConstructorMarker p0) {
        new PaywallData$LocalizedConfiguration$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallData$LocalizedConfiguration$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$LocalizedConfiguration$Feature
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$LocalizedConfiguration$Feature {
    public static final PaywallData$LocalizedConfiguration$Feature$Companion Companion;
    private final String content;
    private final String iconID;
    private final String title;

    static <clinit>() {
        new PaywallData$LocalizedConfiguration$Feature$Companion(0);
        Companion = new PaywallData$LocalizedConfiguration$Feature$Companion(..);
        return;
    }

    public PaywallData$LocalizedConfiguration$Feature(int p0, String p1, String p2, String p3, ih5 p4) {
        if (if-ne(1, p4)) goto L_1e;
        new Object();
        title = p1;
        if (if-nez(p1)) goto L_12;
        content = 0;
      L_12:
        content = p2;
      L_14:
        if (if-nez(p0)) goto L_1b;
        iconID = 0;
        return;
      L_1b:
        iconID = p3;
        return;
      L_1e:
        PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor();
        de4.H(p0, 1, PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallData$LocalizedConfiguration$Feature(String p0, String p1, String p2) {
        p0.getClass();
        new Object();
        title = p0;
        content = p1;
        iconID = p2;
        return;
    }

    public PaywallData$LocalizedConfiguration$Feature(String p0, String p1, String p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_b;
      L_b:
        new PaywallData$LocalizedConfiguration$Feature(p0, 0, 0);
        return;
    }

    public static PaywallData$LocalizedConfiguration$Feature copy$default(PaywallData$LocalizedConfiguration$Feature p0, String p1, String p2, String p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(title, content, iconID);
        return PaywallData$LocalizedConfiguration$Feature.copy(..);
    }

    public static void getIconID$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallData$LocalizedConfiguration$Feature p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, title);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d;
      L_d:
        if (if-eqz(content)) goto L_19;
      L_11:
        p1.A(p2, 1, bw5.a, content);
      L_19:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_20;
      L_20:
        if (if-eqz(iconID)) goto L_2c;
      L_24:
        p1.A(p2, 2, bw5.a, iconID);
      L_2c:
        return;
    }

    public final PaywallData$LocalizedConfiguration$Feature copy(String p0, String p1, String p2) {
        p0.getClass();
        new PaywallData$LocalizedConfiguration$Feature(p0, p1, p2);
        return new PaywallData$LocalizedConfiguration$Feature(..);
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
        Intrinsics.c(content, content);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(iconID, iconID);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getContent() {
        return content;
    }

    public final String getIconID() {
        return iconID;
    }

    public final String getTitle() {
        return title;
    }

    public int hashCode() {
        title.hashCode();
        if (if-nez(content)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        if (if-nez(iconID)) goto L_1b;
      L_1b:
        iconID.hashCode();
      L_1f:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Feature(title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", content=");
        new StringBuilder(..).append(content);
        new StringBuilder(..).append(", iconID=");
        sx2.r(new StringBuilder(..), iconID, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$LocalizedConfiguration$Feature$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$LocalizedConfiguration$Feature$$serializer {
    public static final PaywallData$LocalizedConfiguration$Feature$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallData$LocalizedConfiguration$Feature$$serializer();
        INSTANCE = new PaywallData$LocalizedConfiguration$Feature$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.PaywallData.LocalizedConfiguration.Feature", new PaywallData$LocalizedConfiguration$Feature$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("title", 0);
        PluginGeneratedSerialDescriptor.j("content", 1);
        PluginGeneratedSerialDescriptor.j("icon_id", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallData$LocalizedConfiguration$Feature$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 3;
    }

    public PaywallData$LocalizedConfiguration$Feature deserialize(Decoder p0) {
        p0.getClass();
        PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor();
        p0.a(PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_48;
        Decoder.a(..).u(PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_46;
        if (if-eqz(kp0.u(..))) goto L_3f;
        if (if-eq(kp0.u(..), 1)) goto L_33;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor(..), 2, bw5.a, 0);
      L_2f:
        l61.f(kp0.a0(..));
        return 0;
      L_33:
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor(..), 1, bw5.a, 0);
      L_3f:
        Decoder.a(..).r(PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor(..), 0);
      L_46:
      L_48:
        Decoder.a(..).b(PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor(..));
        new PaywallData$LocalizedConfiguration$Feature(0, kp0.r(..), kp0.a0(..), kp0.a0(..), 0);
        return new PaywallData$LocalizedConfiguration$Feature(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallData$LocalizedConfiguration$Feature$$serializer.deserialize(p0);
        return PaywallData$LocalizedConfiguration$Feature$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallData$LocalizedConfiguration$Feature$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallData$LocalizedConfiguration$Feature p1) {
        p0.getClass();
        p1.getClass();
        PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor();
        p0.a(PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor(..));
        PaywallData$LocalizedConfiguration$Feature.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallData$LocalizedConfiguration$Feature$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallData$LocalizedConfiguration$Feature$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$LocalizedConfiguration$Feature$Companion
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$LocalizedConfiguration$Feature$Companion {
    private PaywallData$LocalizedConfiguration$Feature$Companion() {
        new Object();
        return;
    }

    public PaywallData$LocalizedConfiguration$Feature$Companion(DefaultConstructorMarker p0) {
        new PaywallData$LocalizedConfiguration$Feature$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallData$LocalizedConfiguration$Feature$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$LocalizedConfiguration$OfferOverride
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$LocalizedConfiguration$OfferOverride {
    public static final PaywallData$LocalizedConfiguration$OfferOverride$Companion Companion;
    private final String offerBadge;
    private final String offerDetails;
    private final String offerDetailsWithIntroOffer;
    private final String offerDetailsWithMultipleIntroOffers;
    private final String offerName;

    static <clinit>() {
        new PaywallData$LocalizedConfiguration$OfferOverride$Companion(0);
        Companion = new PaywallData$LocalizedConfiguration$OfferOverride$Companion(..);
        return;
    }

    public PaywallData$LocalizedConfiguration$OfferOverride(int p0, String p1, String p2, String p3, String p4, String p5, ih5 p6) {
        if (if-ne(3, p6)) goto L_29;
        new Object();
        offerName = p1;
        offerDetails = p2;
        if (if-nez(p1)) goto L_14;
        offerDetailsWithIntroOffer = 0;
      L_14:
        offerDetailsWithIntroOffer = p3;
      L_16:
        if (if-nez(p1)) goto L_1d;
        offerDetailsWithMultipleIntroOffers = 0;
      L_1d:
        offerDetailsWithMultipleIntroOffers = p4;
      L_1f:
        if (if-nez(p0)) goto L_26;
        offerBadge = 0;
        return;
      L_26:
        offerBadge = p5;
        return;
      L_29:
        PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor();
        de4.H(p0, 3, PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallData$LocalizedConfiguration$OfferOverride(String p0, String p1, String p2, String p3, String p4) {
        p0.getClass();
        p1.getClass();
        new Object();
        offerName = p0;
        offerDetails = p1;
        offerDetailsWithIntroOffer = p2;
        offerDetailsWithMultipleIntroOffers = p3;
        offerBadge = p4;
        return;
    }

    public PaywallData$LocalizedConfiguration$OfferOverride(String p0, String p1, String p2, String p3, String p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        if (if-eqz(p5)) goto L_10;
      L_10:
        new PaywallData$LocalizedConfiguration$OfferOverride(p0, p1, 0, 0, 0);
        return;
    }

    public static void getOfferBadge$annotations() {
        return;
    }

    public static void getOfferDetails$annotations() {
        return;
    }

    public static void getOfferDetailsWithIntroOffer$annotations() {
        return;
    }

    public static void getOfferDetailsWithMultipleIntroOffers$annotations() {
        return;
    }

    public static void getOfferName$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallData$LocalizedConfiguration$OfferOverride p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, offerName);
        p1.U(p2, 1, offerDetails);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_13;
      L_13:
        if (if-eqz(offerDetailsWithIntroOffer)) goto L_1f;
      L_17:
        p1.A(p2, 2, EmptyStringToNullSerializer.INSTANCE, offerDetailsWithIntroOffer);
      L_1f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_26;
      L_26:
        if (if-eqz(offerDetailsWithMultipleIntroOffers)) goto L_32;
      L_2a:
        p1.A(p2, 3, EmptyStringToNullSerializer.INSTANCE, offerDetailsWithMultipleIntroOffers);
      L_32:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_39;
      L_39:
        if (if-eqz(offerBadge)) goto L_45;
      L_3d:
        p1.A(p2, 4, EmptyStringToNullSerializer.INSTANCE, offerBadge);
      L_45:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(offerName, offerName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(offerDetails, offerDetails);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(offerDetailsWithIntroOffer, offerDetailsWithIntroOffer);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(offerDetailsWithMultipleIntroOffers, offerDetailsWithMultipleIntroOffers);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(offerBadge, offerBadge);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        return 1;
    }

    public final String getOfferBadge() {
        return offerBadge;
    }

    public final String getOfferDetails() {
        return offerDetails;
    }

    public final String getOfferDetailsWithIntroOffer() {
        return offerDetailsWithIntroOffer;
    }

    public final String getOfferDetailsWithMultipleIntroOffers() {
        return offerDetailsWithMultipleIntroOffers;
    }

    public final String getOfferName() {
        return offerName;
    }

    public int hashCode() {
        offerName.hashCode();
        xp5.f(String.hashCode(..), offerDetails, 31);
        if (if-nez(offerDetailsWithIntroOffer)) goto L_16;
      L_16:
        0.hashCode();
      L_1a:
        if (if-nez(offerDetailsWithMultipleIntroOffers)) goto L_22;
      L_22:
        0.hashCode();
      L_26:
        if (if-nez(offerBadge)) goto L_2d;
      L_2d:
        offerBadge.hashCode();
      L_31:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("OfferOverride(offerName=");
        new StringBuilder(..).append(offerName);
        new StringBuilder(..).append(", offerDetails=");
        new StringBuilder(..).append(offerDetails);
        new StringBuilder(..).append(", offerDetailsWithIntroOffer=");
        new StringBuilder(..).append(offerDetailsWithIntroOffer);
        new StringBuilder(..).append(", offerDetailsWithMultipleIntroOffers=");
        new StringBuilder(..).append(offerDetailsWithMultipleIntroOffers);
        new StringBuilder(..).append(", offerBadge=");
        sx2.r(new StringBuilder(..), offerBadge, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$LocalizedConfiguration$OfferOverride$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$LocalizedConfiguration$OfferOverride$$serializer {
    public static final PaywallData$LocalizedConfiguration$OfferOverride$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallData$LocalizedConfiguration$OfferOverride$$serializer();
        INSTANCE = new PaywallData$LocalizedConfiguration$OfferOverride$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.PaywallData.LocalizedConfiguration.OfferOverride", new PaywallData$LocalizedConfiguration$OfferOverride$$serializer(..), 5);
        PluginGeneratedSerialDescriptor.j("offer_name", 0);
        PluginGeneratedSerialDescriptor.j("offer_details", 0);
        PluginGeneratedSerialDescriptor.j("offer_details_with_intro_offer", 1);
        PluginGeneratedSerialDescriptor.j("offer_details_with_multiple_intro_offers", 1);
        PluginGeneratedSerialDescriptor.j("offer_badge", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallData$LocalizedConfiguration$OfferOverride$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        return 5;
    }

    public PaywallData$LocalizedConfiguration$OfferOverride deserialize(Decoder p0) {
        p0.getClass();
        PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor();
        p0.a(PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor(..));
      L_15:
        if (if-eqz(1)) goto L_63;
        Decoder.a(..).u(PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_61;
        if (if-eqz(kp0.u(..))) goto L_5a;
        if (if-eq(kp0.u(..), 1)) goto L_53;
        if (if-eq(kp0.u(..), 2)) goto L_47;
        if (if-eq(kp0.u(..), 3)) goto L_3b;
        if (if-ne(kp0.u(..), 4)) goto L_37;
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor(..), 4, EmptyStringToNullSerializer.INSTANCE, 0);
      L_37:
        l61.f(kp0.a0(..));
        return 0;
      L_3b:
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor(..), 4, EmptyStringToNullSerializer.INSTANCE, 0);
      L_47:
        Decoder.a(..).a0(PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor(..), 4, EmptyStringToNullSerializer.INSTANCE, 0);
      L_53:
        Decoder.a(..).r(PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor(..), 1);
      L_5a:
        Decoder.a(..).r(PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor(..), 0);
      L_61:
      L_63:
        Decoder.a(..).b(PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor(..));
        new PaywallData$LocalizedConfiguration$OfferOverride(0, kp0.r(..), kp0.r(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new PaywallData$LocalizedConfiguration$OfferOverride(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallData$LocalizedConfiguration$OfferOverride$$serializer.deserialize(p0);
        return PaywallData$LocalizedConfiguration$OfferOverride$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallData$LocalizedConfiguration$OfferOverride$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallData$LocalizedConfiguration$OfferOverride p1) {
        p0.getClass();
        p1.getClass();
        PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor();
        p0.a(PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor(..));
        PaywallData$LocalizedConfiguration$OfferOverride.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallData$LocalizedConfiguration$OfferOverride$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallData$LocalizedConfiguration$OfferOverride$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.PaywallData$LocalizedConfiguration$OfferOverride$Companion
// ============================================================
package com.revenuecat.purchases.paywalls;

public final class PaywallData$LocalizedConfiguration$OfferOverride$Companion {
    private PaywallData$LocalizedConfiguration$OfferOverride$Companion() {
        new Object();
        return;
    }

    public PaywallData$LocalizedConfiguration$OfferOverride$Companion(DefaultConstructorMarker p0) {
        new PaywallData$LocalizedConfiguration$OfferOverride$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallData$LocalizedConfiguration$OfferOverride$$serializer.INSTANCE;
    }

}

