// Package bundle: com.revenuecat.purchases.ui.revenuecatui.activity (37 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivity
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivity extends en0 {
    public static final int $stable = 0;
    public static final String ARGS_EXTRA = "paywall_args";
    public static final PaywallActivity$Companion Companion = null;
    public static final String RESULT_EXTRA = "paywall_result";
    private final l8 exitOfferLauncher;

    static <clinit>() {
        new PaywallActivity$Companion(0);
        Companion = new PaywallActivity$Companion(..);
        $stable = 8;
        return;
    }

    public PaywallActivity() {
        new en0();
        new PaywallContract();
        new t8(23);
        e = new en0(..);
        VarHandle.storeStoreFence();
        new en0(..).registerForActivityResult(new PaywallContract(..), new t8(..));
        exitOfferLauncher = en0.registerForActivityResult(..);
        return;
    }

    public static final Intent access$createResultIntent(PaywallActivity p0, PaywallResult p1) {
        p0.createResultIntent(p1);
        return PaywallActivity.createResultIntent(..);
    }

    public static final FontProvider access$getFontProvider(PaywallActivity p0) {
        p0.getFontProvider();
        return PaywallActivity.getFontProvider(..);
    }

    public static final void access$onDismissRequest(PaywallActivity p0, Offering p1, PaywallResult p2) {
        p0.onDismissRequest(p1, p2);
        return;
    }

    private final Intent createResultIntent(PaywallResult p0) {
        new Intent();
        new Intent(..).putExtra("paywall_result", p0);
        Intent.putExtra(..).getClass();
        return Intent.putExtra(..);
    }

    private static final void exitOfferLauncher$lambda$0(PaywallActivity p0, PaywallResult p1) {
        p1.getClass();
        p0.createResultIntent(p1);
        p0.setResult(-1, PaywallActivity.createResultIntent(..));
        p0.finish();
        return;
    }

    public static void f(PaywallActivity p0, PaywallResult p1) {
        PaywallActivity.exitOfferLauncher$lambda$0(p0, p1);
        return;
    }

    private final PaywallActivityArgs getArgs() {
        Activity.getIntent();
        Activity.getIntent(..).getParcelableExtra("paywall_args", PaywallActivityArgs.class);
        return Intent.getParcelableExtra(..);
    }

    private final FontProvider getFontProvider() {
        new LinkedHashMap();
        PaywallActivity.getArgs();
        if (if-eqz(PaywallActivity.getArgs(..))) goto L_105;
        PaywallActivity.getArgs(..).getFonts();
        if (if-eqz(PaywallActivityArgs.getFonts(..))) goto L_105;
        PaywallActivityArgs.getFonts(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        PaywallActivityArgs.getFonts(..).entrySet();
        Map.entrySet(..).iterator();
      L_29:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_ff;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        if (if-eqz(Map$Entry.getValue(..))) goto L_f0;
        Map$Entry.getValue(..).getFonts();
        if (if-eqz(PaywallFontFamily.getFonts(..))) goto L_f0;
        ok0.p(PaywallFontFamily.getFonts(..), 10);
        new ArrayList(ok0.p(..));
        PaywallFontFamily.getFonts(..).iterator();
      L_56:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_f1;
        Iterable.iterator(..).next();
        if (if-eqz(v8)) goto L_79;
        Iterator.next(..).getResourceId();
        Iterator.next(..).getFontWeight();
        Iterator.next(..).getFontStyle();
        dd0.g(PaywallFont$ResourceFont.getResourceId(..), PaywallFont$ResourceFont.getFontWeight(..), PaywallFont$ResourceFont.getFontStyle(..));
      L_79:
        if (if-eqz(PaywallFont$ResourceFont.getResourceId(..))) goto L_97;
        dd0.g(..).getPath();
        Context.getAssets();
        Context.getAssets(..).getClass();
        dd0.g(..).getFontWeight();
        dd0.g(..).getFontStyle();
        o40.d(PaywallFont$AssetFont.getPath(..), Context.getAssets(..), PaywallFont$AssetFont.getFontWeight(..), PaywallFont$AssetFont.getFontStyle(..));
      L_97:
        if (if-eqz(PaywallFont$AssetFont.getPath(..))) goto L_ec;
        o40.d(..).getFontProvider();
        new LinkedHashMap(..).get(PaywallFont$GoogleFont.getFontProvider(..));
        if (if-nez(LinkedHashMap.get(..))) goto L_ae;
        GoogleFontProvider.toGoogleProvider();
        new LinkedHashMap(..).put(PaywallFont$GoogleFont.getFontProvider(..), GoogleFontProvider.toGoogleProvider(..));
      L_ae:
        o40.d(..).getFontName();
        String.length();
        if (if-lez(String.length(..))) goto L_e6;
        o40.d(..).getFontWeight();
        o40.d(..).getFontStyle();
        new a22(0);
        new xd(2, hc2.c0, new a22(..));
        a = PaywallFont$GoogleFont.getFontName(..);
        b = GoogleFontProvider.toGoogleProvider(..);
        c = PaywallFont$GoogleFont.getFontWeight(..);
        d = PaywallFont$GoogleFont.getFontStyle(..);
        e = 1;
        VarHandle.storeStoreFence();
      L_e1:
        new ArrayList(..).add(new xd(..));
      L_e6:
        ra0.j("name cannot be empty");
        return 0;
      L_ec:
        ra0.d();
        return 0;
      L_f0:
      L_f1:
        if (if-eqz(0)) goto L_f9;
        new c12(0);
      L_f9:
      L_fa:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), 0);
      L_ff:
        new PaywallActivity$getFontProvider$1(new LinkedHashMap(..));
        return new PaywallActivity$getFontProvider$1(..);
      L_105:
        return 0;
    }

    private final void launchExitOfferActivity(Offering p0) {
        PaywallActivity.getArgs();
        if (if-nez(PaywallActivity.getArgs(..))) goto L_a;
        Activity.finish();
        return;
      L_a:
        p0.getIdentifier();
        new OfferingSelection$IdAndPresentedOfferingContext(Offering.getIdentifier(..), 0);
        PaywallActivityArgs.copy$default(PaywallActivity.getArgs(..), 0, new OfferingSelection$IdAndPresentedOfferingContext(..), 0, 0, 0, 0, 0, 0, 253, 0);
        exitOfferLauncher.a(PaywallActivityArgs.copy$default(..));
        return;
    }

    private final void onDismissRequest(Offering p0, PaywallResult p1) {
        if (if-eqz(p1)) goto L_a;
        PaywallActivity.createResultIntent(p1);
        Activity.setResult(-1, PaywallActivity.createResultIntent(..));
      L_a:
        if (if-eqz(p0)) goto L_10;
        PaywallActivity.launchExitOfferActivity(p0);
        return;
      L_10:
        Activity.finish();
        return;
    }

    public void onCreate(Bundle p0) {
        Activity.requestWindowFeature(1);
        en0.onCreate(p0);
        SdkConfigurationStateKt.restoreSdkConfigurationIfNeeded(this, p0);
        PaywallActivity.getArgs();
        if (if-eqz(PaywallActivity.getArgs(..))) goto L_16;
        PaywallActivity.getArgs(..).getWasLaunchedThroughSDK();
      L_16:
      L_17:
        if (if-nez(0)) goto L_2c;
        Purchases.Companion.isConfigured();
        if (if-nez(Purchases$Companion.isConfigured(..))) goto L_2c;
        Logger.INSTANCE.e("PaywallActivity was launched incorrectly. Please use PaywallActivityLauncher, or Paywall/PaywallDialog/PaywallFooter composables to display the Paywall.");
        Activity.finish();
        return;
      L_2c:
        if (if-eqz(PaywallActivity.getArgs(..))) goto L_40;
        PaywallActivity.getArgs(..).getNonSerializableArgsKey();
        if (if-eqz(PaywallActivityArgs.getNonSerializableArgsKey(..))) goto L_40;
        Number.intValue();
        PaywallActivityNonSerializableArgsStore.get(Number.intValue(..));
      L_40:
      L_41:
        if (if-eqz(PaywallActivity.getArgs(..))) goto L_48;
        PaywallActivity.getArgs(..).getNonSerializableArgsKey();
      L_48:
      L_49:
        if (if-eqz(0)) goto L_62;
        if (if-nez(0)) goto L_62;
        Logger.INSTANCE.w("PaywallActivity was recreated after process death causing PurchaseLogic and/or PaywallListener to be lost. Finishing activity.");
        PaywallActivity.createResultIntent(PaywallResult$Cancelled.INSTANCE);
        Activity.setResult(-1, PaywallActivity.createResultIntent(..));
        Activity.finish();
        return;
      L_62:
        if (if-eqz(0)) goto L_69;
        0.getListener();
      L_69:
      L_6a:
        if (if-eqz(0)) goto L_72;
        0.getPurchaseLogic();
      L_72:
      L_73:
        new PaywallActivity$onCreate$compositeListener$1(0, this);
        if (if-eqz(PaywallActivity.getArgs(..))) goto L_81;
        PaywallActivity.getArgs(..).getEdgeToEdge();
        if (if-ne(PaywallActivityArgs.getEdgeToEdge(..), -1)) goto L_81;
      L_81:
        if (if-eqz(-1)) goto L_86;
        cj1.b(this);
      L_86:
        if (if-eqz(PaywallActivity.getArgs(..))) goto L_8e;
        PaywallActivity.getArgs(..).getOfferingIdAndPresentedOfferingContext();
      L_8e:
      L_8f:
        if (if-eqz(PaywallActivity.getArgs(..))) goto L_9b;
        PaywallActivity.getArgs(..).getRequiredEntitlementIdentifier();
        if (if-eqz(PaywallActivityArgs.getRequiredEntitlementIdentifier(..))) goto L_9b;
        HelperFunctionsKt.shouldDisplayBlockForEntitlementIdentifier(PaywallActivityArgs.getRequiredEntitlementIdentifier(..));
      L_9b:
        new PaywallActivity$onCreate$1(this, 0, PaywallActivity.getArgs(..), new PaywallActivity$onCreate$compositeListener$1(..), 0, HelperFunctionsKt.shouldDisplayBlockForEntitlementIdentifier(..));
        new a(-1, 2032214180, new PaywallActivity$onCreate$1(..));
        fn0.a(this, new a(..));
        return;
    }

    public void onSaveInstanceState(Bundle p0) {
        p0.getClass();
        SdkConfigurationStateKt.saveSdkConfiguration(p0);
        en0.onSaveInstanceState(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityArgs
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivityArgs {
    public static final int $stable = 8;
    public static final Parcelable$Creator CREATOR;
    private final Map customVariables;
    private final boolean edgeToEdge;
    private final Map fonts;
    private final Integer nonSerializableArgsKey;
    private final OfferingSelection$IdAndPresentedOfferingContext offeringIdAndPresentedOfferingContext;
    private final String requiredEntitlementIdentifier;
    private final boolean shouldDisplayDismissButton;
    private final boolean wasLaunchedThroughSDK;

    static <clinit>() {
        new PaywallActivityArgs$Creator();
        CREATOR = new PaywallActivityArgs$Creator(..);
        return;
    }

    public PaywallActivityArgs() {
        new PaywallActivityArgs(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public PaywallActivityArgs(String p0, OfferingSelection$IdAndPresentedOfferingContext p1, ParcelizableFontProvider p2, boolean p3, boolean p4, boolean p5, Map p6, Integer p7) {
        p6.getClass();
        if (if-eqz(p2)) goto L_2a;
        TypographyType.values();
        um3.a(v1);
        if (if-ge(um3.a(..), 16)) goto L_13;
      L_13:
        new LinkedHashMap(16);
      L_1a:
        if (if-ge(0, 16)) goto L_28;
        p2.getFont(v4);
        new LinkedHashMap(..).put(v4, ParcelizableFontProvider.getFont(..));
      L_28:
      L_2a:
      L_2c:
        new PaywallActivityArgs(p0, p1, new LinkedHashMap(..), p3, p4, p5, p6, p7);
        return;
    }

    public PaywallActivityArgs(String p0, OfferingSelection$IdAndPresentedOfferingContext p1, ParcelizableFontProvider p2, boolean p3, boolean p4, boolean p5, Map p6, Integer p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_b;
      L_b:
        if (if-eqz(p9)) goto L_11;
      L_11:
        if (if-eqz(p9)) goto L_19;
        PaywallActivityArgsKt.getDefaultEdgeToEdge();
      L_19:
        if (if-eqz(p9)) goto L_1e;
      L_1e:
        if (if-eqz(p9)) goto L_26;
        c.c();
      L_26:
        if (if-eqz(p8)) goto L_2b;
      L_2b:
        new PaywallActivityArgs(0, 0, p2, 1, PaywallActivityArgsKt.getDefaultEdgeToEdge(..), 1, c.c(..), 0);
        return;
    }

    public PaywallActivityArgs(String p0, OfferingSelection$IdAndPresentedOfferingContext p1, Map p2, boolean p3, boolean p4, boolean p5, Map p6, Integer p7) {
        p6.getClass();
        new Object();
        requiredEntitlementIdentifier = p0;
        offeringIdAndPresentedOfferingContext = p1;
        fonts = p2;
        shouldDisplayDismissButton = p3;
        edgeToEdge = p4;
        wasLaunchedThroughSDK = p5;
        customVariables = p6;
        nonSerializableArgsKey = p7;
        return;
    }

    public PaywallActivityArgs(String p0, OfferingSelection$IdAndPresentedOfferingContext p1, Map p2, boolean p3, boolean p4, boolean p5, Map p6, Integer p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_b;
      L_b:
        if (if-eqz(p9)) goto L_10;
      L_10:
        if (if-eqz(p9)) goto L_16;
      L_16:
        if (if-eqz(p9)) goto L_1e;
        PaywallActivityArgsKt.getDefaultEdgeToEdge();
      L_1e:
        if (if-eqz(p9)) goto L_23;
      L_23:
        if (if-eqz(p9)) goto L_2b;
        c.c();
      L_2b:
        if (if-eqz(p8)) goto L_30;
      L_30:
        new PaywallActivityArgs(0, 0, 0, 1, PaywallActivityArgsKt.getDefaultEdgeToEdge(..), 1, c.c(..), 0);
        return;
    }

    public static PaywallActivityArgs copy$default(PaywallActivityArgs p0, String p1, OfferingSelection$IdAndPresentedOfferingContext p2, Map p3, boolean p4, boolean p5, boolean p6, Map p7, Integer p8, int p9, Object p10) {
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
        p0.copy(requiredEntitlementIdentifier, offeringIdAndPresentedOfferingContext, fonts, shouldDisplayDismissButton, edgeToEdge, wasLaunchedThroughSDK, customVariables, nonSerializableArgsKey);
        return PaywallActivityArgs.copy(..);
    }

    public final String component1() {
        return requiredEntitlementIdentifier;
    }

    public final OfferingSelection$IdAndPresentedOfferingContext component2() {
        return offeringIdAndPresentedOfferingContext;
    }

    public final Map component3() {
        return fonts;
    }

    public final boolean component4() {
        return shouldDisplayDismissButton;
    }

    public final boolean component5() {
        return edgeToEdge;
    }

    public final boolean component6() {
        return wasLaunchedThroughSDK;
    }

    public final Map component7() {
        return customVariables;
    }

    public final Integer component8() {
        return nonSerializableArgsKey;
    }

    public final PaywallActivityArgs copy(String p0, OfferingSelection$IdAndPresentedOfferingContext p1, Map p2, boolean p3, boolean p4, boolean p5, Map p6, Integer p7) {
        p6.getClass();
        new PaywallActivityArgs(p0, p1, p2, p3, p4, p5, p6, p7);
        return new PaywallActivityArgs(..);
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
        Intrinsics.c(requiredEntitlementIdentifier, requiredEntitlementIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(offeringIdAndPresentedOfferingContext, offeringIdAndPresentedOfferingContext);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(fonts, fonts);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(shouldDisplayDismissButton, shouldDisplayDismissButton)) goto L_34;
        return 0;
      L_34:
        if (if-eq(edgeToEdge, edgeToEdge)) goto L_3b;
        return 0;
      L_3b:
        if (if-eq(wasLaunchedThroughSDK, wasLaunchedThroughSDK)) goto L_42;
        return 0;
      L_42:
        Intrinsics.c(customVariables, customVariables);
        if (if-nez(Intrinsics.c(..))) goto L_4d;
        return 0;
      L_4d:
        Intrinsics.c(nonSerializableArgsKey, nonSerializableArgsKey);
        if (if-nez(Intrinsics.c(..))) goto L_58;
        return 0;
      L_58:
        return 1;
    }

    public final Map getCustomVariables() {
        return customVariables;
    }

    public final boolean getEdgeToEdge() {
        return edgeToEdge;
    }

    public final Map getFonts() {
        return fonts;
    }

    public final Integer getNonSerializableArgsKey() {
        return nonSerializableArgsKey;
    }

    public final OfferingSelection$IdAndPresentedOfferingContext getOfferingIdAndPresentedOfferingContext() {
        return offeringIdAndPresentedOfferingContext;
    }

    public final String getRequiredEntitlementIdentifier() {
        return requiredEntitlementIdentifier;
    }

    public final boolean getShouldDisplayDismissButton() {
        return shouldDisplayDismissButton;
    }

    public final boolean getWasLaunchedThroughSDK() {
        return wasLaunchedThroughSDK;
    }

    public int hashCode() {
        if (if-nez(requiredEntitlementIdentifier)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(offeringIdAndPresentedOfferingContext)) goto L_14;
      L_14:
        0.hashCode();
      L_18:
        if (if-nez(fonts)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        xp5.e(String.hashCode(..), 31, shouldDisplayDismissButton);
        xp5.e(xp5.e(..), 31, edgeToEdge);
        xp5.e(xp5.e(..), 31, wasLaunchedThroughSDK);
        xp5.h(customVariables, xp5.e(..), 31);
        if (if-nez(nonSerializableArgsKey)) goto L_43;
      L_43:
        nonSerializableArgsKey.hashCode();
      L_47:
        return xp5.h(..);
    }

    public String toString() {
        new StringBuilder("PaywallActivityArgs(requiredEntitlementIdentifier=");
        new StringBuilder(..).append(requiredEntitlementIdentifier);
        new StringBuilder(..).append(", offeringIdAndPresentedOfferingContext=");
        new StringBuilder(..).append(offeringIdAndPresentedOfferingContext);
        new StringBuilder(..).append(", fonts=");
        new StringBuilder(..).append(fonts);
        new StringBuilder(..).append(", shouldDisplayDismissButton=");
        new StringBuilder(..).append(shouldDisplayDismissButton);
        new StringBuilder(..).append(", edgeToEdge=");
        new StringBuilder(..).append(edgeToEdge);
        new StringBuilder(..).append(", wasLaunchedThroughSDK=");
        new StringBuilder(..).append(wasLaunchedThroughSDK);
        new StringBuilder(..).append(", customVariables=");
        new StringBuilder(..).append(customVariables);
        new StringBuilder(..).append(", nonSerializableArgsKey=");
        new StringBuilder(..).append(nonSerializableArgsKey);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeString(requiredEntitlementIdentifier);
        if (if-nez(offeringIdAndPresentedOfferingContext)) goto L_12;
        p0.writeInt(0);
      L_12:
        p0.writeInt(1);
        OfferingSelection$IdAndPresentedOfferingContext.writeToParcel(p0, p1);
      L_18:
        if (if-nez(fonts)) goto L_20;
        p0.writeInt(0);
      L_20:
        p0.writeInt(1);
        fonts.size();
        p0.writeInt(Map.size(..));
        fonts.entrySet();
        Map.entrySet(..).iterator();
      L_32:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5e;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).name();
        p0.writeString(Enum.name(..));
        Iterator.next(..).getValue();
        if (if-nez(Map$Entry.getValue(..))) goto L_57;
        p0.writeInt(0);
      L_57:
        p0.writeInt(1);
        Map$Entry.getValue(..).writeToParcel(p0, p1);
      L_5e:
        p0.writeInt(shouldDisplayDismissButton);
        p0.writeInt(edgeToEdge);
        p0.writeInt(wasLaunchedThroughSDK);
        customVariables.size();
        p0.writeInt(Map.size(..));
        customVariables.entrySet();
        Map.entrySet(..).iterator();
      L_7e:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9d;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        p0.writeString(Map$Entry.getKey(..));
        Iterator.next(..).getValue();
        p0.writeParcelable(Map$Entry.getValue(..), p1);
      L_9d:
        if (if-nez(nonSerializableArgsKey)) goto L_a5;
        p0.writeInt(0);
        return;
      L_a5:
        p0.writeInt(1);
        nonSerializableArgsKey.intValue();
        p0.writeInt(Integer.intValue(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityArgsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivityArgsKt {
    public static final boolean DEFAULT_DISPLAY_DISMISS_BUTTON = true;
    private static final boolean defaultEdgeToEdge;

    static <clinit>() {
        if (if-lt(Build$VERSION.SDK_INT, 35)) goto L_8;
      L_8:
      L_9:
        defaultEdgeToEdge = 0;
        return;
    }

    public static final boolean getDefaultEdgeToEdge() {
        return PaywallActivityArgsKt.defaultEdgeToEdge;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityLaunchIfNeededOptions
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivityLaunchIfNeededOptions {
    public static final int $stable = 8;
    private final Map customVariables;
    private final boolean edgeToEdge;
    private final ParcelizableFontProvider fontProvider;
    private final PaywallListener listener;
    private final Offering offering;
    private final String offeringIdentifier;
    private final PaywallDisplayCallback paywallDisplayCallback;
    private final PresentedOfferingContext presentedOfferingContext;
    private final PaywallPurchaseLogic purchaseLogic;
    private final String requiredEntitlementIdentifier;
    private final Function1 shouldDisplayBlock;
    private final boolean shouldDisplayDismissButton;

    private PaywallActivityLaunchIfNeededOptions(Offering p0, ParcelizableFontProvider p1, boolean p2, boolean p3, Map p4, String p5, Function1 p6, PaywallDisplayCallback p7, String p8, PresentedOfferingContext p9, PaywallPurchaseLogic p10, PaywallListener p11) {
        new Object();
        offering = p0;
        fontProvider = p1;
        shouldDisplayDismissButton = p2;
        edgeToEdge = p3;
        customVariables = p4;
        requiredEntitlementIdentifier = p5;
        shouldDisplayBlock = p6;
        paywallDisplayCallback = p7;
        offeringIdentifier = p8;
        presentedOfferingContext = p9;
        purchaseLogic = p10;
        listener = p11;
        return;
    }

    public PaywallActivityLaunchIfNeededOptions(Offering p0, ParcelizableFontProvider p1, boolean p2, boolean p3, Map p4, String p5, Function1 p6, PaywallDisplayCallback p7, String p8, PresentedOfferingContext p9, PaywallPurchaseLogic p10, PaywallListener p11, DefaultConstructorMarker p12) {
        new PaywallActivityLaunchIfNeededOptions(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public final Map getCustomVariables$revenuecatui_defaultsRelease() {
        return customVariables;
    }

    public final boolean getEdgeToEdge$revenuecatui_defaultsRelease() {
        return edgeToEdge;
    }

    public final ParcelizableFontProvider getFontProvider$revenuecatui_defaultsRelease() {
        return fontProvider;
    }

    public final PaywallListener getListener$revenuecatui_defaultsRelease() {
        return listener;
    }

    public final Offering getOffering$revenuecatui_defaultsRelease() {
        return offering;
    }

    public final String getOfferingIdentifier$revenuecatui_defaultsRelease() {
        return offeringIdentifier;
    }

    public final PaywallDisplayCallback getPaywallDisplayCallback$revenuecatui_defaultsRelease() {
        return paywallDisplayCallback;
    }

    public final PresentedOfferingContext getPresentedOfferingContext$revenuecatui_defaultsRelease() {
        return presentedOfferingContext;
    }

    public final PaywallPurchaseLogic getPurchaseLogic$revenuecatui_defaultsRelease() {
        return purchaseLogic;
    }

    public final String getRequiredEntitlementIdentifier$revenuecatui_defaultsRelease() {
        return requiredEntitlementIdentifier;
    }

    public final Function1 getShouldDisplayBlock$revenuecatui_defaultsRelease() {
        return shouldDisplayBlock;
    }

    public final boolean getShouldDisplayDismissButton$revenuecatui_defaultsRelease() {
        return shouldDisplayDismissButton;
    }

    public final OfferingSelection$IdAndPresentedOfferingContext toOfferingSelection$revenuecatui_defaultsRelease() {
        if (if-eqz(offeringIdentifier)) goto L_e;
        new OfferingSelection$IdAndPresentedOfferingContext(offeringIdentifier, presentedOfferingContext);
        return new OfferingSelection$IdAndPresentedOfferingContext(..);
      L_e:
        if (if-eqz(offering)) goto L_24;
        offering.getIdentifier();
        offering.getPresentedOfferingContext();
        new OfferingSelection$IdAndPresentedOfferingContext(Offering.getIdentifier(..), Offering.getPresentedOfferingContext(..));
        return new OfferingSelection$IdAndPresentedOfferingContext(..);
      L_24:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityLaunchOptions
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivityLaunchOptions {
    public static final int $stable = 8;
    private final Map customVariables;
    private final boolean edgeToEdge;
    private final ParcelizableFontProvider fontProvider;
    private final PaywallListener listener;
    private final Offering offering;
    private final String offeringIdentifier;
    private final PresentedOfferingContext presentedOfferingContext;
    private final PaywallPurchaseLogic purchaseLogic;
    private final boolean shouldDisplayDismissButton;

    private PaywallActivityLaunchOptions(Offering p0, ParcelizableFontProvider p1, boolean p2, boolean p3, Map p4, PaywallPurchaseLogic p5, PaywallListener p6, String p7, PresentedOfferingContext p8) {
        new Object();
        offering = p0;
        fontProvider = p1;
        shouldDisplayDismissButton = p2;
        edgeToEdge = p3;
        customVariables = p4;
        purchaseLogic = p5;
        listener = p6;
        offeringIdentifier = p7;
        presentedOfferingContext = p8;
        return;
    }

    public PaywallActivityLaunchOptions(Offering p0, ParcelizableFontProvider p1, boolean p2, boolean p3, Map p4, PaywallPurchaseLogic p5, PaywallListener p6, String p7, PresentedOfferingContext p8, DefaultConstructorMarker p9) {
        new PaywallActivityLaunchOptions(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public final Map getCustomVariables$revenuecatui_defaultsRelease() {
        return customVariables;
    }

    public final boolean getEdgeToEdge$revenuecatui_defaultsRelease() {
        return edgeToEdge;
    }

    public final ParcelizableFontProvider getFontProvider$revenuecatui_defaultsRelease() {
        return fontProvider;
    }

    public final PaywallListener getListener$revenuecatui_defaultsRelease() {
        return listener;
    }

    public final Offering getOffering$revenuecatui_defaultsRelease() {
        return offering;
    }

    public final String getOfferingIdentifier$revenuecatui_defaultsRelease() {
        return offeringIdentifier;
    }

    public final PresentedOfferingContext getPresentedOfferingContext$revenuecatui_defaultsRelease() {
        return presentedOfferingContext;
    }

    public final PaywallPurchaseLogic getPurchaseLogic$revenuecatui_defaultsRelease() {
        return purchaseLogic;
    }

    public final boolean getShouldDisplayDismissButton$revenuecatui_defaultsRelease() {
        return shouldDisplayDismissButton;
    }

    public final OfferingSelection$IdAndPresentedOfferingContext toOfferingSelection$revenuecatui_defaultsRelease() {
        if (if-eqz(offeringIdentifier)) goto L_e;
        new OfferingSelection$IdAndPresentedOfferingContext(offeringIdentifier, presentedOfferingContext);
        return new OfferingSelection$IdAndPresentedOfferingContext(..);
      L_e:
        if (if-eqz(offering)) goto L_24;
        offering.getIdentifier();
        offering.getPresentedOfferingContext();
        new OfferingSelection$IdAndPresentedOfferingContext(Offering.getIdentifier(..), Offering.getPresentedOfferingContext(..));
        return new OfferingSelection$IdAndPresentedOfferingContext(..);
      L_24:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityLauncher
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivityLauncher {
    public static final int $stable = 8;
    private final l8 activityResultLauncher;
    private Integer currentNonSerializableArgsKey;
    private final WeakReference weakActivity;
    private final WeakReference weakFragment;

    public PaywallActivityLauncher(e8 p0, PaywallResultHandler p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        if (if-eqz(v1)) goto L_14;
      L_14:
      L_15:
        new WeakReference(0);
        weakActivity = new WeakReference(..);
        if (if-eqz(0)) goto L_23;
      L_23:
        new WeakReference(p0);
        weakFragment = new WeakReference(..);
        new PaywallActivityLauncher$wrappedHandler$1(new Object(..), p1);
        new PaywallContract();
        p0.registerForActivityResult(new PaywallContract(..), new PaywallActivityLauncher$wrappedHandler$1(..));
        activityResultLauncher = e8.registerForActivityResult(..);
        return;
    }

    public static final Integer access$getCurrentNonSerializableArgsKey$p(PaywallActivityLauncher p0) {
        return currentNonSerializableArgsKey;
    }

    public static final void access$launchPaywallWithArgs(PaywallActivityLauncher p0, PaywallActivityArgs p1) {
        p0.launchPaywallWithArgs(p1);
        return;
    }

    public static final void access$setCurrentNonSerializableArgsKey$p(PaywallActivityLauncher p0, Integer p1) {
        currentNonSerializableArgsKey = p1;
        return;
    }

    public static final Integer access$storeNonSerializableArgsIfNeeded(PaywallActivityLauncher p0, PaywallPurchaseLogic p1, PaywallListener p2) {
        p0.storeNonSerializableArgsIfNeeded(p1, p2);
        return PaywallActivityLauncher.storeNonSerializableArgsIfNeeded(..);
    }

    private final boolean isActivityFinishing() {
        weakActivity.get();
        weakFragment.get();
        if (if-nez(Reference.get(..))) goto L_21;
        if (if-eqz(Reference.get(..))) goto L_1e;
        if (if-nez(W)) goto L_1b;
      L_1b:
      L_1e:
      L_1f:
        if (if-eqz(0)) goto L_3b;
      L_21:
        if (if-eqz(Reference.get(..))) goto L_2a;
        Reference.get(..).isFinishing();
        if (if-ne(Activity.isFinishing(..), 1)) goto L_2a;
      L_2a:
        if (if-eqz(Reference.get(..))) goto L_3c;
        if (if-nez(W)) goto L_31;
      L_31:
      L_33:
        if (if-eqz(S)) goto L_3c;
        S.isFinishing();
        if (if-ne(Activity.isFinishing(..), 1)) goto L_3c;
      L_3b:
        return 1;
      L_3c:
        return 0;
    }

    public static void launch$default(PaywallActivityLauncher p0, Offering p1, ParcelizableFontProvider p2, boolean p3, boolean p4, Map p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p7)) goto L_10;
      L_10:
        if (if-eqz(p7)) goto L_18;
        PaywallActivityArgsKt.getDefaultEdgeToEdge();
      L_18:
        if (if-eqz(p6)) goto L_20;
        c.c();
      L_20:
        p0.launch(0, 0, 1, PaywallActivityArgsKt.getDefaultEdgeToEdge(..), c.c(..));
        return;
    }

    public static void launch$default(PaywallActivityLauncher p0, String p1, ParcelizableFontProvider p2, boolean p3, boolean p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        if (if-eqz(p6)) goto L_a;
      L_a:
        if (if-eqz(p5)) goto L_12;
        PaywallActivityArgsKt.getDefaultEdgeToEdge();
      L_12:
        p0.launch(p1, 0, 1, PaywallActivityArgsKt.getDefaultEdgeToEdge(..));
        return;
    }

    public static void launchIfNeeded$default(PaywallActivityLauncher p0, Offering p1, ParcelizableFontProvider p2, boolean p3, boolean p4, Function1 p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p7)) goto L_10;
      L_10:
        if (if-eqz(p6)) goto L_18;
        PaywallActivityArgsKt.getDefaultEdgeToEdge();
      L_18:
        p0.launchIfNeeded(0, 0, 1, PaywallActivityArgsKt.getDefaultEdgeToEdge(..), p5);
        return;
    }

    public static void launchIfNeeded$default(PaywallActivityLauncher p0, String p1, Offering p2, ParcelizableFontProvider p3, boolean p4, boolean p5, PaywallDisplayCallback p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_b;
      L_b:
        if (if-eqz(p8)) goto L_10;
      L_10:
        if (if-eqz(p8)) goto L_18;
        PaywallActivityArgsKt.getDefaultEdgeToEdge();
      L_18:
        if (if-eqz(p7)) goto L_1d;
      L_1d:
        p0.launchIfNeeded(p1, 0, 0, 1, PaywallActivityArgsKt.getDefaultEdgeToEdge(..), 0);
        return;
    }

    public static void launchIfNeeded$default(PaywallActivityLauncher p0, String p1, String p2, ParcelizableFontProvider p3, boolean p4, boolean p5, PaywallDisplayCallback p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_b;
      L_b:
        if (if-eqz(p8)) goto L_13;
        PaywallActivityArgsKt.getDefaultEdgeToEdge();
      L_13:
        if (if-eqz(p7)) goto L_18;
      L_18:
        p0.launchIfNeeded(p1, p2, 0, 1, PaywallActivityArgsKt.getDefaultEdgeToEdge(..), 0);
        return;
    }

    public static void launchIfNeededWithOfferingId$default(PaywallActivityLauncher p0, String p1, String p2, PresentedOfferingContext p3, ParcelizableFontProvider p4, boolean p5, boolean p6, PaywallDisplayCallback p7, int p8, Object p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_b;
      L_b:
        if (if-eqz(p9)) goto L_13;
        PaywallActivityArgsKt.getDefaultEdgeToEdge();
      L_13:
        if (if-eqz(p8)) goto L_18;
      L_18:
        p0.launchIfNeededWithOfferingId(p1, p2, p3, 0, 1, PaywallActivityArgsKt.getDefaultEdgeToEdge(..), 0);
        return;
    }

    private final void launchPaywallWithArgs(PaywallActivityArgs p0) {
        PaywallActivityLauncher.isActivityFinishing();
        if (if-eqz(PaywallActivityLauncher.isActivityFinishing(..))) goto L_e;
        Logger.INSTANCE.e("Not displaying paywall because activity/fragment is finishing or has finished.");
        return;
      L_e:
        activityResultLauncher.a("Not displaying paywall because activity/fragment is finishing or has finished.");
        return;
    }

    public static void launchWithOfferingId$default(PaywallActivityLauncher p0, String p1, PresentedOfferingContext p2, ParcelizableFontProvider p3, boolean p4, boolean p5, Map p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_5;
      L_5:
        if (if-eqz(0)) goto L_b;
      L_b:
        if (if-eqz(0)) goto L_14;
        PaywallActivityArgsKt.getDefaultEdgeToEdge();
      L_14:
        if (if-eqz(0)) goto L_1d;
        c.c();
      L_1d:
        p0.launchWithOfferingId(p1, p2, 0, 1, PaywallActivityArgsKt.getDefaultEdgeToEdge(..), c.c(..));
        return;
    }

    private final Integer storeNonSerializableArgsIfNeeded(PaywallPurchaseLogic p0, PaywallListener p1) {
        if (if-nez(p0)) goto L_6;
        if (if-nez(p1)) goto L_6;
        return 0;
      L_6:
        new PaywallActivityNonSerializableArgs(p0, p1);
        PaywallActivityNonSerializableArgsStore.store(new PaywallActivityNonSerializableArgs(..));
        Integer.valueOf(PaywallActivityNonSerializableArgsStore.store(..));
        currentNonSerializableArgsKey = Integer.valueOf(..);
        Integer.valueOf(PaywallActivityNonSerializableArgsStore.store(..));
        return Integer.valueOf(..);
    }

    public final void launch() {
        PaywallActivityLauncher.launch$default(this, 0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public final void launch(Offering p0) {
        PaywallActivityLauncher.launch$default(this, p0, 0, 0, 0, 0, 30, 0);
        return;
    }

    public final void launch(Offering p0, ParcelizableFontProvider p1) {
        PaywallActivityLauncher.launch$default(this, p0, p1, 0, 0, 0, 28, 0);
        return;
    }

    public final void launch(Offering p0, ParcelizableFontProvider p1, boolean p2) {
        PaywallActivityLauncher.launch$default(this, p0, p1, p2, 0, 0, 24, 0);
        return;
    }

    public final void launch(Offering p0, ParcelizableFontProvider p1, boolean p2, boolean p3) {
        PaywallActivityLauncher.launch$default(this, p0, p1, p2, p3, 0, 16, 0);
        return;
    }

    public final void launch(Offering p0, ParcelizableFontProvider p1, boolean p2, boolean p3, Map p4) {
        p4.getClass();
        if (if-eqz(p0)) goto L_16;
        p0.getIdentifier();
        p0.getPresentedOfferingContext();
        new OfferingSelection$IdAndPresentedOfferingContext(Offering.getIdentifier(..), Offering.getPresentedOfferingContext(..));
      L_14:
      L_16:
      L_18:
        new PaywallActivityArgs(0, new OfferingSelection$IdAndPresentedOfferingContext(..), p1, p2, p3, 0, p4, 0, 161, 0);
        activityResultLauncher.a(new PaywallActivityArgs(..));
        return;
    }

    public final void launch(String p0, ParcelizableFontProvider p1, boolean p2, boolean p3) {
        p0.getClass();
        new OfferingSelection$IdAndPresentedOfferingContext(p0, 0);
        new PaywallActivityArgs(0, new OfferingSelection$IdAndPresentedOfferingContext(..), p1, p2, p3, 0, 0, 0, 225, 0);
        activityResultLauncher.a(new PaywallActivityArgs(..));
        return;
    }

    public final void launchIfNeeded(Offering p0, ParcelizableFontProvider p1, Function1 p2) {
        p2.getClass();
        PaywallActivityLauncher.launchIfNeeded$default(this, p0, p1, 0, 0, p2, 12, 0);
        return;
    }

    public final void launchIfNeeded(Offering p0, ParcelizableFontProvider p1, boolean p2, Function1 p3) {
        p3.getClass();
        PaywallActivityLauncher.launchIfNeeded$default(this, p0, p1, p2, 0, p3, 8, 0);
        return;
    }

    public final void launchIfNeeded(Offering p0, ParcelizableFontProvider p1, boolean p2, boolean p3, Function1 p4) {
        p4.getClass();
        new PaywallActivityLauncher$launchIfNeeded$3(this, p0, p1, p2, p3);
        HelperFunctionsKt.shouldDisplayPaywall(p4, new PaywallActivityLauncher$launchIfNeeded$3(..));
        return;
    }

    public final void launchIfNeeded(Offering p0, Function1 p1) {
        p1.getClass();
        PaywallActivityLauncher.launchIfNeeded$default(this, p0, 0, 0, 0, p1, 14, 0);
        return;
    }

    public final void launchIfNeeded(String p0) {
        p0.getClass();
        PaywallActivityLauncher.launchIfNeeded$default(this, p0, 0, 0, 0, 0, 0, 62, 0);
        return;
    }

    public final void launchIfNeeded(String p0, Offering p1) {
        p0.getClass();
        PaywallActivityLauncher.launchIfNeeded$default(this, p0, p1, 0, 0, 0, 0, 60, 0);
        return;
    }

    public final void launchIfNeeded(String p0, Offering p1, ParcelizableFontProvider p2) {
        p0.getClass();
        PaywallActivityLauncher.launchIfNeeded$default(this, p0, p1, p2, 0, 0, 0, 56, 0);
        return;
    }

    public final void launchIfNeeded(String p0, Offering p1, ParcelizableFontProvider p2, boolean p3) {
        p0.getClass();
        PaywallActivityLauncher.launchIfNeeded$default(this, p0, p1, p2, p3, 0, 0, 48, 0);
        return;
    }

    public final void launchIfNeeded(String p0, Offering p1, ParcelizableFontProvider p2, boolean p3, boolean p4) {
        p0.getClass();
        PaywallActivityLauncher.launchIfNeeded$default(this, p0, p1, p2, p3, p4, 0, 32, 0);
        return;
    }

    public final void launchIfNeeded(String p0, Offering p1, ParcelizableFontProvider p2, boolean p3, boolean p4, PaywallDisplayCallback p5) {
        p0.getClass();
        HelperFunctionsKt.shouldDisplayBlockForEntitlementIdentifier(p0);
        new PaywallActivityLauncher$launchIfNeeded$1(p5, this, p0, p1, p2, p3, p4);
        HelperFunctionsKt.shouldDisplayPaywall(HelperFunctionsKt.shouldDisplayBlockForEntitlementIdentifier(..), new PaywallActivityLauncher$launchIfNeeded$1(..));
        return;
    }

    public final void launchIfNeeded(String p0, String p1, ParcelizableFontProvider p2, boolean p3, boolean p4, PaywallDisplayCallback p5) {
        p0.getClass();
        p1.getClass();
        HelperFunctionsKt.shouldDisplayBlockForEntitlementIdentifier(p0);
        new PaywallActivityLauncher$launchIfNeeded$2(p5, this, p0, p1, p2, p3, p4);
        HelperFunctionsKt.shouldDisplayPaywall(HelperFunctionsKt.shouldDisplayBlockForEntitlementIdentifier(..), new PaywallActivityLauncher$launchIfNeeded$2(..));
        return;
    }

    public final void launchIfNeeded(Function1 p0) {
        p0.getClass();
        PaywallActivityLauncher.launchIfNeeded$default(this, 0, 0, 0, 0, p0, 15, 0);
        return;
    }

    public final void launchIfNeededWithOfferingId(String p0, String p1, PresentedOfferingContext p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        PaywallActivityLauncher.launchIfNeededWithOfferingId$default(this, p0, p1, p2, 0, 0, 0, 0, 120, 0);
        return;
    }

    public final void launchIfNeededWithOfferingId(String p0, String p1, PresentedOfferingContext p2, ParcelizableFontProvider p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        PaywallActivityLauncher.launchIfNeededWithOfferingId$default(this, p0, p1, p2, p3, 0, 0, 0, 112, 0);
        return;
    }

    public final void launchIfNeededWithOfferingId(String p0, String p1, PresentedOfferingContext p2, ParcelizableFontProvider p3, boolean p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        PaywallActivityLauncher.launchIfNeededWithOfferingId$default(this, p0, p1, p2, p3, p4, 0, 0, 96, 0);
        return;
    }

    public final void launchIfNeededWithOfferingId(String p0, String p1, PresentedOfferingContext p2, ParcelizableFontProvider p3, boolean p4, boolean p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        PaywallActivityLauncher.launchIfNeededWithOfferingId$default(this, p0, p1, p2, p3, p4, p5, 0, 64, 0);
        return;
    }

    public final void launchIfNeededWithOfferingId(String p0, String p1, PresentedOfferingContext p2, ParcelizableFontProvider p3, boolean p4, boolean p5, PaywallDisplayCallback p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new PaywallActivityLaunchIfNeededOptions$Builder();
        PaywallActivityLaunchIfNeededOptions$Builder.setRequiredEntitlementIdentifier(p0);
        PaywallActivityLaunchIfNeededOptions$Builder.setOfferingIdentifier(p1, p2);
        PaywallActivityLaunchIfNeededOptions$Builder.setFontProvider(p3);
        PaywallActivityLaunchIfNeededOptions$Builder.setShouldDisplayDismissButton(p4);
        PaywallActivityLaunchIfNeededOptions$Builder.setEdgeToEdge(p5);
        PaywallActivityLaunchIfNeededOptions$Builder.setPaywallDisplayCallback(p6);
        PaywallActivityLaunchIfNeededOptions$Builder.build();
        PaywallActivityLauncher.launchIfNeededWithOptions(PaywallActivityLaunchIfNeededOptions$Builder.build(..));
        return;
    }

    public final void launchIfNeededWithOptions(PaywallActivityLaunchIfNeededOptions p0) {
        p0.getClass();
        p0.getRequiredEntitlementIdentifier$revenuecatui_defaultsRelease();
        if (if-eqz(PaywallActivityLaunchIfNeededOptions.getRequiredEntitlementIdentifier$revenuecatui_defaultsRelease(..))) goto L_12;
        p0.getRequiredEntitlementIdentifier$revenuecatui_defaultsRelease();
        HelperFunctionsKt.shouldDisplayBlockForEntitlementIdentifier(PaywallActivityLaunchIfNeededOptions.getRequiredEntitlementIdentifier$revenuecatui_defaultsRelease(..));
      L_12:
        p0.getShouldDisplayBlock$revenuecatui_defaultsRelease();
        Object.getClass();
      L_19:
        new PaywallActivityLauncher$launchIfNeededWithOptions$1(p0, this);
        HelperFunctionsKt.shouldDisplayPaywall(PaywallActivityLaunchIfNeededOptions.getShouldDisplayBlock$revenuecatui_defaultsRelease(..), new PaywallActivityLauncher$launchIfNeededWithOptions$1(..));
        return;
    }

    public final void launchWithOfferingId(String p0, PresentedOfferingContext p1) {
        p0.getClass();
        p1.getClass();
        PaywallActivityLauncher.launchWithOfferingId$default(this, p0, p1, 0, 0, 0, 0, 60, 0);
        return;
    }

    public final void launchWithOfferingId(String p0, PresentedOfferingContext p1, ParcelizableFontProvider p2) {
        p0.getClass();
        p1.getClass();
        PaywallActivityLauncher.launchWithOfferingId$default(this, p0, p1, p2, 0, 0, 0, 56, 0);
        return;
    }

    public final void launchWithOfferingId(String p0, PresentedOfferingContext p1, ParcelizableFontProvider p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        PaywallActivityLauncher.launchWithOfferingId$default(this, p0, p1, p2, p3, 0, 0, 48, 0);
        return;
    }

    public final void launchWithOfferingId(String p0, PresentedOfferingContext p1, ParcelizableFontProvider p2, boolean p3, boolean p4) {
        p0.getClass();
        p1.getClass();
        PaywallActivityLauncher.launchWithOfferingId$default(this, p0, p1, p2, p3, p4, 0, 32, 0);
        return;
    }

    public final void launchWithOfferingId(String p0, PresentedOfferingContext p1, ParcelizableFontProvider p2, boolean p3, boolean p4, Map p5) {
        p0.getClass();
        p1.getClass();
        p5.getClass();
        new PaywallActivityLaunchOptions$Builder();
        PaywallActivityLaunchOptions$Builder.setOfferingIdentifier(p0, p1);
        PaywallActivityLaunchOptions$Builder.setFontProvider(p2);
        PaywallActivityLaunchOptions$Builder.setShouldDisplayDismissButton(p3);
        PaywallActivityLaunchOptions$Builder.setEdgeToEdge(p4);
        PaywallActivityLaunchOptions$Builder.setCustomVariables(p5);
        PaywallActivityLaunchOptions$Builder.build();
        PaywallActivityLauncher.launchWithOptions(PaywallActivityLaunchOptions$Builder.build(..));
        return;
    }

    public final void launchWithOptions(PaywallActivityLaunchOptions p0) {
        p0.getClass();
        p0.getPurchaseLogic$revenuecatui_defaultsRelease();
        p0.getListener$revenuecatui_defaultsRelease();
        PaywallActivityLauncher.storeNonSerializableArgsIfNeeded(PaywallActivityLaunchOptions.getPurchaseLogic$revenuecatui_defaultsRelease(..), PaywallActivityLaunchOptions.getListener$revenuecatui_defaultsRelease(..));
        p0.toOfferingSelection$revenuecatui_defaultsRelease();
        p0.getFontProvider$revenuecatui_defaultsRelease();
        p0.getShouldDisplayDismissButton$revenuecatui_defaultsRelease();
        p0.getEdgeToEdge$revenuecatui_defaultsRelease();
        p0.getCustomVariables$revenuecatui_defaultsRelease();
        new PaywallActivityArgs(0, PaywallActivityLaunchOptions.toOfferingSelection$revenuecatui_defaultsRelease(..), PaywallActivityLaunchOptions.getFontProvider$revenuecatui_defaultsRelease(..), PaywallActivityLaunchOptions.getShouldDisplayDismissButton$revenuecatui_defaultsRelease(..), PaywallActivityLaunchOptions.getEdgeToEdge$revenuecatui_defaultsRelease(..), 0, PaywallActivityLaunchOptions.getCustomVariables$revenuecatui_defaultsRelease(..), PaywallActivityLauncher.storeNonSerializableArgsIfNeeded(..), 33, 0);
        activityResultLauncher.a(new PaywallActivityArgs(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityNonSerializableArgs
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivityNonSerializableArgs {
    public static final int $stable;
    private final PaywallListener listener;
    private final PaywallPurchaseLogic purchaseLogic;

    public PaywallActivityNonSerializableArgs() {
        new PaywallActivityNonSerializableArgs(0, 0, 3, 0);
        return;
    }

    public PaywallActivityNonSerializableArgs(PaywallPurchaseLogic p0, PaywallListener p1) {
        new Object();
        purchaseLogic = p0;
        listener = p1;
        return;
    }

    public PaywallActivityNonSerializableArgs(PaywallPurchaseLogic p0, PaywallListener p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        if (if-eqz(p2)) goto L_b;
      L_b:
        new PaywallActivityNonSerializableArgs(0, 0);
        return;
    }

    public static PaywallActivityNonSerializableArgs copy$default(PaywallActivityNonSerializableArgs p0, PaywallPurchaseLogic p1, PaywallListener p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(purchaseLogic, listener);
        return PaywallActivityNonSerializableArgs.copy(..);
    }

    public final PaywallPurchaseLogic component1() {
        return purchaseLogic;
    }

    public final PaywallListener component2() {
        return listener;
    }

    public final PaywallActivityNonSerializableArgs copy(PaywallPurchaseLogic p0, PaywallListener p1) {
        new PaywallActivityNonSerializableArgs(p0, p1);
        return new PaywallActivityNonSerializableArgs(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(purchaseLogic, purchaseLogic);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(listener, listener);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final PaywallListener getListener() {
        return listener;
    }

    public final PaywallPurchaseLogic getPurchaseLogic() {
        return purchaseLogic;
    }

    public int hashCode() {
        if (if-nez(purchaseLogic)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(listener)) goto L_12;
      L_12:
        listener.hashCode();
      L_16:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PaywallActivityNonSerializableArgs(purchaseLogic=");
        new StringBuilder(..).append(purchaseLogic);
        new StringBuilder(..).append(", listener=");
        new StringBuilder(..).append(listener);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityNonSerializableArgsStore
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivityNonSerializableArgsStore {
    public static final int $stable;
    public static final PaywallActivityNonSerializableArgsStore INSTANCE;
    private static final Map argsByHashCode;

    static <clinit>() {
        new PaywallActivityNonSerializableArgsStore();
        INSTANCE = new PaywallActivityNonSerializableArgsStore(..);
        new LinkedHashMap();
        argsByHashCode = new LinkedHashMap(..);
        $stable = 8;
        return;
    }

    private PaywallActivityNonSerializableArgsStore() {
        new Object();
        return;
    }

    public final void clear() {
        Map.clear();
        return;
        throw PaywallActivityNonSerializableArgsStore.argsByHashCode;
    }

    public final PaywallActivityNonSerializableArgs get(int p0) {
        Integer.valueOf(p0);
        Map.get(Integer.valueOf(..));
        return Map.get(..);
        throw Map.get(..);
    }

    public final void remove(int p0) {
        Integer.valueOf(p0);
        Map.remove(Integer.valueOf(..));
        return;
        throw Integer.valueOf(..);
    }

    public final int store(PaywallActivityNonSerializableArgs p0) {
        p0.getClass();
        System.identityHashCode(p0);
        Integer.valueOf(System.identityHashCode(..));
        Map.put(Integer.valueOf(..), p0);
        return System.identityHashCode(..);
        throw p0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallContract
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallContract extends g8 {
    public static final int $stable;

    public PaywallContract() {
        new Object();
        return;
    }

    public Intent createIntent(Context p0, PaywallActivityArgs p1) {
        p0.getClass();
        p1.getClass();
        new Intent(p0, PaywallActivity.class);
        new Intent(..).putExtra("paywall_args", p1);
        return new Intent(..);
    }

    public Intent createIntent(Context p0, Object p1) {
        PaywallContract.createIntent(p0, p1);
        return PaywallContract.createIntent(..);
    }

    public PaywallResult parseResult(int p0, Intent p1) {
        if (if-ne(p0, -1)) goto L_21;
        if (if-nez(p1)) goto L_6;
      L_6:
        p1.getParcelableExtra("paywall_result", PaywallResult.class);
        if (if-nez(Intent.getParcelableExtra(..))) goto L_20;
        new PurchasesError(PurchasesErrorCode.UnknownError, "PaywallActivity returned null result");
        new PaywallResult$Error(new PurchasesError(..));
      L_20:
        return new PaywallResult$Error(..);
      L_21:
        return PaywallResult$Cancelled.INSTANCE;
    }

    public Object parseResult(int p0, Intent p1) {
        PaywallContract.parseResult(p0, p1);
        return PaywallContract.parseResult(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallDisplayCallback
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public abstract class PaywallDisplayCallback {
    public abstract void onPaywallDisplayResult(boolean p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallResult
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public abstract class PaywallResult {
    public static final int $stable;

    private PaywallResult() {
        new Object();
        return;
    }

    public PaywallResult(DefaultConstructorMarker p0) {
        new PaywallResult();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallResultHandler
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public abstract class PaywallResultHandler {
    public abstract void onActivityResult(Object p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivity$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivity$Companion {
    private PaywallActivity$Companion() {
        new Object();
        return;
    }

    public PaywallActivity$Companion(DefaultConstructorMarker p0) {
        new PaywallActivity$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivity$getFontProvider$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivity$getFontProvider$1 {
    final Map $fontsMap;

    public PaywallActivity$getFontProvider$1(Map p0) {
        $fontsMap = p0;
        new Object();
        return;
    }

    public x02 getFont(TypographyType p0) {
        p0.getClass();
        $fontsMap.get(p0);
        return Map.get(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivity$onCreate$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

final class PaywallActivity$onCreate$1 extends Lambda {
    final PaywallActivityArgs $args;
    final PaywallActivity$onCreate$compositeListener$1 $compositeListener;
    final OfferingSelection$IdAndPresentedOfferingContext $offeringSelection;
    final PaywallPurchaseLogic $purchaseLogic;
    final Function1 $shouldDisplayBlock;
    final PaywallActivity this$0;

    public PaywallActivity$onCreate$1(PaywallActivity p0, OfferingSelection$IdAndPresentedOfferingContext p1, PaywallActivityArgs p2, PaywallActivity$onCreate$compositeListener$1 p3, PaywallPurchaseLogic p4, Function1 p5) {
        this$0 = p0;
        $offeringSelection = p1;
        $args = p2;
        $compositeListener = p3;
        $purchaseLogic = p4;
        $shouldDisplayBlock = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PaywallActivity$onCreate$1.invoke(p0, Number.intValue(..));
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
        new PaywallActivity$onCreate$1$1(this$0, $offeringSelection, $args, $compositeListener, $purchaseLogic, $shouldDisplayBlock);
        i13.E(-588670640, new PaywallActivity$onCreate$1$1(..), p0);
        dn3.b(0, 0, 0, i13.E(..), p0, 3072, 7);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivity$onCreate$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

final class PaywallActivity$onCreate$1$1 extends Lambda {
    final PaywallActivityArgs $args;
    final PaywallActivity$onCreate$compositeListener$1 $compositeListener;
    final OfferingSelection$IdAndPresentedOfferingContext $offeringSelection;
    final PaywallPurchaseLogic $purchaseLogic;
    final Function1 $shouldDisplayBlock;
    final PaywallActivity this$0;

    public PaywallActivity$onCreate$1$1(PaywallActivity p0, OfferingSelection$IdAndPresentedOfferingContext p1, PaywallActivityArgs p2, PaywallActivity$onCreate$compositeListener$1 p3, PaywallPurchaseLogic p4, Function1 p5) {
        this$0 = p0;
        $offeringSelection = p1;
        $args = p2;
        $compositeListener = p3;
        $purchaseLogic = p4;
        $shouldDisplayBlock = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PaywallActivity$onCreate$1$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        new zv1(0);
        new PaywallActivity$onCreate$1$1$1(this$0, $offeringSelection, $args, $compositeListener, $purchaseLogic, $shouldDisplayBlock);
        i13.E(2025926559, new PaywallActivity$onCreate$1$1$1(..), p0);
        ec4.a(0, 0, 0, 0, 0, 0, 0L, $shouldDisplayBlock, 0L, v9, new zv1(..), i13.E(..), p0, 0x30000000, 255);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivity$onCreate$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

final class PaywallActivity$onCreate$1$1$1 extends Lambda {
    final PaywallActivityArgs $args;
    final PaywallActivity$onCreate$compositeListener$1 $compositeListener;
    final OfferingSelection$IdAndPresentedOfferingContext $offeringSelection;
    final PaywallPurchaseLogic $purchaseLogic;
    final Function1 $shouldDisplayBlock;
    final PaywallActivity this$0;

    public PaywallActivity$onCreate$1$1$1(PaywallActivity p0, OfferingSelection$IdAndPresentedOfferingContext p1, PaywallActivityArgs p2, PaywallActivity$onCreate$compositeListener$1 p3, PaywallPurchaseLogic p4, Function1 p5) {
        this$0 = p0;
        $offeringSelection = p1;
        $args = p2;
        $compositeListener = p3;
        $purchaseLogic = p4;
        $shouldDisplayBlock = p5;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        PaywallActivity$onCreate$1$1$1.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(cd4 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(p0, 16)) goto L_17;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_13;
      L_13:
        p1.Y();
        return;
      L_17:
        x40.d(g26.v, 0);
        np3.F(p1);
        p1.l();
        b.d(p1, b.c);
        Object.getClass();
        p1.i0();
        if (if-eqz(S)) goto L_4d;
        p1.k(d.b);
      L_4d:
        p1.r0();
      L_50:
        ha4.z(p1, x40.d(..), d.g);
        ha4.z(p1, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6e;
        p1.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_71;
      L_6e:
        g.s(np3.F(..), p1, np3.F(..), d.j);
      L_71:
        ha4.z(p1, b.d(..), d.d);
        p1.e0(1035100146);
        p1.h(this$0);
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_8a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_92;
      L_8a:
        new PaywallActivity$onCreate$1$1$1$1$paywallOptions$1$1(this$0);
        p1.o0(new PaywallActivity$onCreate$1$1$1$1$paywallOptions$1$1(..));
      L_92:
        p1.q(0);
        new PaywallOptions$Builder(new PaywallActivity$onCreate$1$1$1$1$paywallOptions$1$1(..));
        new PaywallOptions$Builder(..).setOfferingSelection$revenuecatui_defaultsRelease($offeringSelection);
        PaywallActivity.access$getFontProvider(this$0);
        PaywallOptions$Builder.setFontProvider(PaywallActivity.access$getFontProvider(..));
        if (if-eqz($args)) goto L_b0;
        $args.getShouldDisplayDismissButton();
      L_b0:
      L_b1:
        PaywallOptions$Builder.setShouldDisplayDismissButton(1);
        PaywallOptions$Builder.setListener($compositeListener);
        PaywallOptions$Builder.setPurchaseLogic($purchaseLogic);
        p1.e0(1035119020);
        p1.h(this$0);
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_cf;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_d7;
      L_cf:
        new PaywallActivity$onCreate$1$1$1$1$paywallOptions$2$1(this$0);
        p1.o0(new PaywallActivity$onCreate$1$1$1$1$paywallOptions$2$1(..));
      L_d7:
        p1.q(0);
        PaywallOptions$Builder.setDismissRequestWithExitOffering$revenuecatui_defaultsRelease(new PaywallActivity$onCreate$1$1$1$1$paywallOptions$2$1(..));
        if (if-eqz($args)) goto L_ea;
        $args.getCustomVariables();
        if (if-nez(PaywallActivityArgs.getCustomVariables(..))) goto L_ee;
      L_ea:
        c.c();
      L_ee:
        PaywallOptions$Builder.setCustomVariables(c.c(..));
        PaywallOptions$Builder.build();
        InternalPaywallKt.getPaywallViewModel(PaywallOptions$Builder.build(..), $shouldDisplayBlock, p1, 0, 0);
        p1.e0(1035131825);
        p1.f(InternalPaywallKt.getPaywallViewModel(..));
        p1.Q();
        if (if-nez(gp0.f(..))) goto L_10e;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_117;
      L_10e:
        new PaywallActivity$onCreate$1$1$1$1$1$1(InternalPaywallKt.getPaywallViewModel(..), 0);
        p1.o0(new PaywallActivity$onCreate$1$1$1$1$1$1(..));
      L_117:
        p1.q(0);
        tj1.d(p1, Unit.a, new PaywallActivity$onCreate$1$1$1$1$1$1(..));
        PaywallKt.Paywall(PaywallOptions$Builder.build(..), p1, 0);
        p1.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivity$onCreate$1$1$1$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

final class PaywallActivity$onCreate$1$1$1$1$1$1 extends SuspendLambda {
    final PaywallViewModel $viewModel;
    int label;

    public PaywallActivity$onCreate$1$1$1$1$1$1(PaywallViewModel p0, nv0 p1) {
        $viewModel = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new PaywallActivity$onCreate$1$1$1$1$1$1($viewModel, p1);
        return new PaywallActivity$onCreate$1$1$1$1$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        PaywallActivity$onCreate$1$1$1$1$1$1.invoke(p0, p1);
        return PaywallActivity$onCreate$1$1$1$1$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        PaywallActivity$onCreate$1$1$1$1$1$1.create(p0, p1);
        PaywallActivity$onCreate$1$1$1$1$1$1.invokeSuspend(Unit.a);
        return PaywallActivity$onCreate$1$1$1$1$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_11;
        b.b(p0);
        $viewModel.preloadExitOffering();
        return Unit.a;
      L_11:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivity$onCreate$1$1$1$1$paywallOptions$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

final class PaywallActivity$onCreate$1$1$1$1$paywallOptions$1$1 extends Lambda {
    final PaywallActivity this$0;

    public PaywallActivity$onCreate$1$1$1$1$paywallOptions$1$1(PaywallActivity p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PaywallActivity$onCreate$1$1$1$1$paywallOptions$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        PaywallActivity.access$onDismissRequest(this$0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivity$onCreate$1$1$1$1$paywallOptions$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

final class PaywallActivity$onCreate$1$1$1$1$paywallOptions$2$1 extends FunctionReferenceImpl {
    public PaywallActivity$onCreate$1$1$1$1$paywallOptions$2$1(Object p0) {
        new FunctionReference(2, p0, PaywallActivity.class, "onDismissRequest", "onDismissRequest(Lcom/revenuecat/purchases/Offering;Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;)V", 0);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        PaywallActivity$onCreate$1$1$1$1$paywallOptions$2$1.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Offering p0, PaywallResult p1) {
        PaywallActivity.access$onDismissRequest(receiver, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivity$onCreate$compositeListener$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivity$onCreate$compositeListener$1 {
    final PaywallListener $userListener;
    final PaywallActivity this$0;

    public PaywallActivity$onCreate$compositeListener$1(PaywallListener p0, PaywallActivity p1) {
        $userListener = p0;
        this$0 = p1;
        new Object();
        return;
    }

    public void onPurchaseCancelled() {
        if (if-eqz($userListener)) goto L_7;
        $userListener.onPurchaseCancelled();
      L_7:
        return;
    }

    public void onPurchaseCompleted(CustomerInfo p0, StoreTransaction p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz($userListener)) goto L_d;
        $userListener.onPurchaseCompleted(p0, p1);
      L_d:
        new PaywallResult$Purchased(p0);
        PaywallActivity.access$createResultIntent(this$0, new PaywallResult$Purchased(..));
        this$0.setResult(-1, PaywallActivity.access$createResultIntent(..));
        return;
    }

    public void onPurchaseError(PurchasesError p0) {
        p0.getClass();
        if (if-eqz($userListener)) goto L_a;
        $userListener.onPurchaseError(p0);
      L_a:
        p0.getCode();
        if (if-ne(PurchasesError.getCode(..), PurchasesErrorCode.PurchaseCancelledError)) goto L_15;
      L_15:
        new PaywallResult$Error(PaywallResult$Cancelled.INSTANCE);
      L_1b:
        PaywallActivity.access$createResultIntent(this$0, new PaywallResult$Error(..));
        this$0.setResult(-1, PaywallActivity.access$createResultIntent(..));
        return;
    }

    public void onPurchasePackageInitiated(Package p0, Resumable p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz($userListener)) goto L_e;
        $userListener.onPurchasePackageInitiated(p0, p1);
        return;
      L_e:
        Resumable.invoke$default(p1, 0, 1, 0);
        return;
    }

    public void onPurchaseStarted(Package p0) {
        p0.getClass();
        if (if-eqz($userListener)) goto L_a;
        $userListener.onPurchaseStarted(p0);
      L_a:
        return;
    }

    public void onRestoreCompleted(CustomerInfo p0) {
        p0.getClass();
        if (if-eqz($userListener)) goto L_a;
        $userListener.onRestoreCompleted(p0);
      L_a:
        new PaywallResult$Restored(p0);
        PaywallActivity.access$createResultIntent(this$0, new PaywallResult$Restored(..));
        this$0.setResult(-1, PaywallActivity.access$createResultIntent(..));
        return;
    }

    public void onRestoreError(PurchasesError p0) {
        p0.getClass();
        if (if-eqz($userListener)) goto L_a;
        $userListener.onRestoreError(p0);
      L_a:
        new PaywallResult$Error(p0);
        PaywallActivity.access$createResultIntent(this$0, new PaywallResult$Error(..));
        this$0.setResult(-1, PaywallActivity.access$createResultIntent(..));
        return;
    }

    public void onRestoreInitiated(Resumable p0) {
        p0.getClass();
        if (if-eqz($userListener)) goto L_b;
        $userListener.onRestoreInitiated(p0);
        return;
      L_b:
        Resumable.invoke$default(p0, 0, 1, 0);
        return;
    }

    public void onRestoreStarted() {
        if (if-eqz($userListener)) goto L_7;
        $userListener.onRestoreStarted();
      L_7:
        return;
    }

    public void onUrlOpened(String p0) {
        p0.getClass();
        if (if-eqz($userListener)) goto L_a;
        $userListener.onUrlOpened(p0);
      L_a:
        return;
    }

    public void onWebCheckoutOpened() {
        if (if-eqz($userListener)) goto L_7;
        $userListener.onWebCheckoutOpened();
      L_7:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityArgs$Creator
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivityArgs$Creator {
    public PaywallActivityArgs$Creator() {
        new Object();
        return;
    }

    public final PaywallActivityArgs createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readString();
        p0.readInt();
        if (if-nez(Parcel.readInt(..))) goto L_10;
      L_10:
        Parcelable$Creator.createFromParcel(p0);
      L_16:
        p0.readInt();
        if (if-nez(Parcel.readInt(..))) goto L_22;
      L_22:
        p0.readInt();
        new LinkedHashMap(Parcel.readInt(..));
      L_2c:
        if (if-eq(0, Parcel.readInt(..))) goto L_4a;
        p0.readString();
        TypographyType.valueOf(Parcel.readString(..));
        p0.readInt();
        if (if-nez(Parcel.readInt(..))) goto L_3e;
      L_3e:
        PaywallFontFamily.CREATOR.createFromParcel(p0);
      L_44:
        new LinkedHashMap(..).put(TypographyType.valueOf(..), Parcelable$Creator.createFromParcel(..));
      L_4a:
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_55;
      L_55:
      L_58:
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_60;
      L_60:
      L_62:
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_69;
      L_69:
      L_6a:
        p0.readInt();
        new LinkedHashMap(Parcel.readInt(..));
      L_74:
        if (if-eq(new LinkedHashMap(..), Parcel.readInt(..))) goto L_8a;
        p0.readString();
        PaywallActivityArgs.class.getClassLoader();
        p0.readParcelable(Class.getClassLoader(..));
        new LinkedHashMap(..).put(Parcel.readString(..), Parcel.readParcelable(..));
      L_8a:
        p0.readInt();
        if (if-nez(Parcel.readInt(..))) goto L_92;
      L_90:
      L_92:
        p0.readInt();
        Integer.valueOf(Parcel.readInt(..));
      L_9b:
        new PaywallActivityArgs(Parcel.readString(..), Parcelable$Creator.createFromParcel(..), 1, new LinkedHashMap(..), new LinkedHashMap(..), new LinkedHashMap(..), new LinkedHashMap(..), 0);
        return new PaywallActivityArgs(..);
    }

    public Object createFromParcel(Parcel p0) {
        PaywallActivityArgs$Creator.createFromParcel(p0);
        return PaywallActivityArgs$Creator.createFromParcel(..);
    }

    public final PaywallActivityArgs[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        PaywallActivityArgs$Creator.newArray(p0);
        return PaywallActivityArgs$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityLaunchIfNeededOptions$Builder
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivityLaunchIfNeededOptions$Builder {
    public static final int $stable = 8;
    private Map customVariables;
    private boolean edgeToEdge;
    private ParcelizableFontProvider fontProvider;
    private PaywallListener listener;
    private Offering offering;
    private String offeringIdentifier;
    private PaywallDisplayCallback paywallDisplayCallback;
    private PresentedOfferingContext presentedOfferingContext;
    private PaywallPurchaseLogic purchaseLogic;
    private String requiredEntitlementIdentifier;
    private Function1 shouldDisplayBlock;
    private boolean shouldDisplayDismissButton;

    public PaywallActivityLaunchIfNeededOptions$Builder() {
        new Object();
        shouldDisplayDismissButton = 1;
        PaywallActivityArgsKt.getDefaultEdgeToEdge();
        edgeToEdge = PaywallActivityArgsKt.getDefaultEdgeToEdge(..);
        c.c();
        customVariables = c.c(..);
        return;
    }

    public final PaywallActivityLaunchIfNeededOptions build() {
        if (if-nez(requiredEntitlementIdentifier)) goto L_10;
        if (if-eqz(shouldDisplayBlock)) goto L_9;
      L_9:
        ra0.j("PaywallActivityLaunchIfNeededOptions requires either requiredEntitlementIdentifier or shouldDisplayBlock to be set. Use PaywallActivityLaunchOptions for unconditional launches.");
        return 0;
      L_10:
        new PaywallActivityLaunchIfNeededOptions(offering, fontProvider, shouldDisplayDismissButton, edgeToEdge, customVariables, requiredEntitlementIdentifier, shouldDisplayBlock, paywallDisplayCallback, offeringIdentifier, presentedOfferingContext, purchaseLogic, listener, 0);
        return new PaywallActivityLaunchIfNeededOptions(..);
    }

    public final PaywallActivityLaunchIfNeededOptions$Builder setCustomVariables(Map p0) {
        p0.getClass();
        CustomVariableKeyValidator.INSTANCE.validateAndFilter(p0);
        customVariables = CustomVariableKeyValidator.validateAndFilter(..);
        return this;
    }

    public final PaywallActivityLaunchIfNeededOptions$Builder setEdgeToEdge(boolean p0) {
        edgeToEdge = p0;
        return this;
    }

    public final PaywallActivityLaunchIfNeededOptions$Builder setFontProvider(ParcelizableFontProvider p0) {
        fontProvider = p0;
        return this;
    }

    public final PaywallActivityLaunchIfNeededOptions$Builder setListener(PaywallListener p0) {
        listener = p0;
        return this;
    }

    public final PaywallActivityLaunchIfNeededOptions$Builder setOffering(Offering p0) {
        offering = p0;
        offeringIdentifier = 0;
        presentedOfferingContext = 0;
        return this;
    }

    public final PaywallActivityLaunchIfNeededOptions$Builder setOfferingIdentifier(String p0, PresentedOfferingContext p1) {
        p0.getClass();
        p1.getClass();
        offeringIdentifier = p0;
        presentedOfferingContext = p1;
        offering = 0;
        return this;
    }

    public final PaywallActivityLaunchIfNeededOptions$Builder setPaywallDisplayCallback(PaywallDisplayCallback p0) {
        paywallDisplayCallback = p0;
        return this;
    }

    public final PaywallActivityLaunchIfNeededOptions$Builder setPurchaseLogic(PaywallPurchaseLogic p0) {
        purchaseLogic = p0;
        return this;
    }

    public final PaywallActivityLaunchIfNeededOptions$Builder setRequiredEntitlementIdentifier(String p0) {
        p0.getClass();
        requiredEntitlementIdentifier = p0;
        shouldDisplayBlock = 0;
        return this;
    }

    public final PaywallActivityLaunchIfNeededOptions$Builder setShouldDisplayBlock(Function1 p0) {
        p0.getClass();
        shouldDisplayBlock = p0;
        requiredEntitlementIdentifier = 0;
        return this;
    }

    public final PaywallActivityLaunchIfNeededOptions$Builder setShouldDisplayDismissButton(boolean p0) {
        shouldDisplayDismissButton = p0;
        return this;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityLaunchOptions$Builder
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivityLaunchOptions$Builder {
    public static final int $stable = 8;
    private Map customVariables;
    private boolean edgeToEdge;
    private ParcelizableFontProvider fontProvider;
    private PaywallListener listener;
    private Offering offering;
    private String offeringIdentifier;
    private PresentedOfferingContext presentedOfferingContext;
    private PaywallPurchaseLogic purchaseLogic;
    private boolean shouldDisplayDismissButton;

    public PaywallActivityLaunchOptions$Builder() {
        new Object();
        shouldDisplayDismissButton = 1;
        PaywallActivityArgsKt.getDefaultEdgeToEdge();
        edgeToEdge = PaywallActivityArgsKt.getDefaultEdgeToEdge(..);
        c.c();
        customVariables = c.c(..);
        return;
    }

    public final PaywallActivityLaunchOptions build() {
        new PaywallActivityLaunchOptions(offering, fontProvider, shouldDisplayDismissButton, edgeToEdge, customVariables, purchaseLogic, listener, offeringIdentifier, presentedOfferingContext, 0);
        return new PaywallActivityLaunchOptions(..);
    }

    public final PaywallActivityLaunchOptions$Builder setCustomVariables(Map p0) {
        p0.getClass();
        CustomVariableKeyValidator.INSTANCE.validateAndFilter(p0);
        customVariables = CustomVariableKeyValidator.validateAndFilter(..);
        return this;
    }

    public final PaywallActivityLaunchOptions$Builder setEdgeToEdge(boolean p0) {
        edgeToEdge = p0;
        return this;
    }

    public final PaywallActivityLaunchOptions$Builder setFontProvider(ParcelizableFontProvider p0) {
        fontProvider = p0;
        return this;
    }

    public final PaywallActivityLaunchOptions$Builder setListener(PaywallListener p0) {
        listener = p0;
        return this;
    }

    public final PaywallActivityLaunchOptions$Builder setOffering(Offering p0) {
        offering = p0;
        offeringIdentifier = 0;
        presentedOfferingContext = 0;
        return this;
    }

    public final PaywallActivityLaunchOptions$Builder setOfferingIdentifier(String p0, PresentedOfferingContext p1) {
        p0.getClass();
        p1.getClass();
        offeringIdentifier = p0;
        presentedOfferingContext = p1;
        offering = 0;
        return this;
    }

    public final PaywallActivityLaunchOptions$Builder setPurchaseLogic(PaywallPurchaseLogic p0) {
        purchaseLogic = p0;
        return this;
    }

    public final PaywallActivityLaunchOptions$Builder setShouldDisplayDismissButton(boolean p0) {
        shouldDisplayDismissButton = p0;
        return this;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityLauncher$launchIfNeeded$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

final class PaywallActivityLauncher$launchIfNeeded$1 extends Lambda {
    final boolean $edgeToEdge;
    final ParcelizableFontProvider $fontProvider;
    final Offering $offering;
    final PaywallDisplayCallback $paywallDisplayCallback;
    final String $requiredEntitlementIdentifier;
    final boolean $shouldDisplayDismissButton;
    final PaywallActivityLauncher this$0;

    public PaywallActivityLauncher$launchIfNeeded$1(PaywallDisplayCallback p0, PaywallActivityLauncher p1, String p2, Offering p3, ParcelizableFontProvider p4, boolean p5, boolean p6) {
        $paywallDisplayCallback = p0;
        this$0 = p1;
        $requiredEntitlementIdentifier = p2;
        $offering = p3;
        $fontProvider = p4;
        $shouldDisplayDismissButton = p5;
        $edgeToEdge = p6;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        p0.booleanValue();
        PaywallActivityLauncher$launchIfNeeded$1.invoke(Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(boolean p0) {
        if (if-eqz($paywallDisplayCallback)) goto L_7;
        $paywallDisplayCallback.onPaywallDisplayResult(p0);
      L_7:
        if (if-eqz(p0)) goto L_34;
        if (if-eqz($offering)) goto L_1f;
        $offering.getIdentifier();
        $offering.getPresentedOfferingContext();
        new OfferingSelection$IdAndPresentedOfferingContext(Offering.getIdentifier(..), Offering.getPresentedOfferingContext(..));
      L_1f:
      L_20:
        new PaywallActivityArgs($requiredEntitlementIdentifier, 0, $fontProvider, $shouldDisplayDismissButton, $edgeToEdge, 0, 0, 0, 224, 0);
        PaywallActivityLauncher.access$launchPaywallWithArgs(this$0, new PaywallActivityArgs(..));
      L_34:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityLauncher$launchIfNeeded$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

final class PaywallActivityLauncher$launchIfNeeded$2 extends Lambda {
    final boolean $edgeToEdge;
    final ParcelizableFontProvider $fontProvider;
    final String $offeringIdentifier;
    final PaywallDisplayCallback $paywallDisplayCallback;
    final String $requiredEntitlementIdentifier;
    final boolean $shouldDisplayDismissButton;
    final PaywallActivityLauncher this$0;

    public PaywallActivityLauncher$launchIfNeeded$2(PaywallDisplayCallback p0, PaywallActivityLauncher p1, String p2, String p3, ParcelizableFontProvider p4, boolean p5, boolean p6) {
        $paywallDisplayCallback = p0;
        this$0 = p1;
        $requiredEntitlementIdentifier = p2;
        $offeringIdentifier = p3;
        $fontProvider = p4;
        $shouldDisplayDismissButton = p5;
        $edgeToEdge = p6;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        p0.booleanValue();
        PaywallActivityLauncher$launchIfNeeded$2.invoke(Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(boolean p0) {
        if (if-eqz($paywallDisplayCallback)) goto L_7;
        $paywallDisplayCallback.onPaywallDisplayResult(p0);
      L_7:
        if (if-eqz(p0)) goto L_29;
        new OfferingSelection$IdAndPresentedOfferingContext($offeringIdentifier, 0);
        new PaywallActivityArgs($requiredEntitlementIdentifier, new OfferingSelection$IdAndPresentedOfferingContext(..), $fontProvider, $shouldDisplayDismissButton, $edgeToEdge, 0, 0, 0, 224, 0);
        PaywallActivityLauncher.access$launchPaywallWithArgs(this$0, new PaywallActivityArgs(..));
      L_29:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityLauncher$launchIfNeeded$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

final class PaywallActivityLauncher$launchIfNeeded$3 extends Lambda {
    final boolean $edgeToEdge;
    final ParcelizableFontProvider $fontProvider;
    final Offering $offering;
    final boolean $shouldDisplayDismissButton;
    final PaywallActivityLauncher this$0;

    public PaywallActivityLauncher$launchIfNeeded$3(PaywallActivityLauncher p0, Offering p1, ParcelizableFontProvider p2, boolean p3, boolean p4) {
        this$0 = p0;
        $offering = p1;
        $fontProvider = p2;
        $shouldDisplayDismissButton = p3;
        $edgeToEdge = p4;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        p0.booleanValue();
        PaywallActivityLauncher$launchIfNeeded$3.invoke(Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(boolean p0) {
        if (if-eqz(p0)) goto L_2e;
        if (if-eqz($offering)) goto L_17;
        $offering.getIdentifier();
        $offering.getPresentedOfferingContext();
        new OfferingSelection$IdAndPresentedOfferingContext(Offering.getIdentifier(..), Offering.getPresentedOfferingContext(..));
      L_15:
      L_17:
      L_19:
        new PaywallActivityArgs(0, new OfferingSelection$IdAndPresentedOfferingContext(..), $fontProvider, $shouldDisplayDismissButton, $edgeToEdge, 0, 0, 0, 225, 0);
        PaywallActivityLauncher.access$launchPaywallWithArgs(this$0, new PaywallActivityArgs(..));
      L_2e:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityLauncher$launchIfNeededWithOptions$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

final class PaywallActivityLauncher$launchIfNeededWithOptions$1 extends Lambda {
    final PaywallActivityLaunchIfNeededOptions $options;
    final PaywallActivityLauncher this$0;

    public PaywallActivityLauncher$launchIfNeededWithOptions$1(PaywallActivityLaunchIfNeededOptions p0, PaywallActivityLauncher p1) {
        $options = p0;
        this$0 = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        p0.booleanValue();
        PaywallActivityLauncher$launchIfNeededWithOptions$1.invoke(Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(boolean p0) {
        $options.getPaywallDisplayCallback$revenuecatui_defaultsRelease();
        if (if-eqz(PaywallActivityLaunchIfNeededOptions.getPaywallDisplayCallback$revenuecatui_defaultsRelease(..))) goto L_b;
        PaywallDisplayCallback.onPaywallDisplayResult(p0);
      L_b:
        if (if-eqz(p0)) goto L_51;
        $options.getPurchaseLogic$revenuecatui_defaultsRelease();
        $options.getListener$revenuecatui_defaultsRelease();
        PaywallActivityLauncher.access$storeNonSerializableArgsIfNeeded(this$0, PaywallActivityLaunchIfNeededOptions.getPurchaseLogic$revenuecatui_defaultsRelease(..), PaywallActivityLaunchIfNeededOptions.getListener$revenuecatui_defaultsRelease(..));
        $options.getRequiredEntitlementIdentifier$revenuecatui_defaultsRelease();
        $options.toOfferingSelection$revenuecatui_defaultsRelease();
        $options.getFontProvider$revenuecatui_defaultsRelease();
        $options.getShouldDisplayDismissButton$revenuecatui_defaultsRelease();
        $options.getEdgeToEdge$revenuecatui_defaultsRelease();
        $options.getCustomVariables$revenuecatui_defaultsRelease();
        new PaywallActivityArgs(PaywallActivityLaunchIfNeededOptions.getRequiredEntitlementIdentifier$revenuecatui_defaultsRelease(..), PaywallActivityLaunchIfNeededOptions.toOfferingSelection$revenuecatui_defaultsRelease(..), PaywallActivityLaunchIfNeededOptions.getFontProvider$revenuecatui_defaultsRelease(..), PaywallActivityLaunchIfNeededOptions.getShouldDisplayDismissButton$revenuecatui_defaultsRelease(..), PaywallActivityLaunchIfNeededOptions.getEdgeToEdge$revenuecatui_defaultsRelease(..), 0, PaywallActivityLaunchIfNeededOptions.getCustomVariables$revenuecatui_defaultsRelease(..), PaywallActivityLauncher.access$storeNonSerializableArgsIfNeeded(..), 32, 0);
        PaywallActivityLauncher.access$launchPaywallWithArgs(this$0, new PaywallActivityArgs(..));
      L_51:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivityLauncher$wrappedHandler$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallActivityLauncher$wrappedHandler$1 {
    final PaywallResultHandler $resultHandler;
    final PaywallActivityLauncher this$0;

    public PaywallActivityLauncher$wrappedHandler$1(PaywallActivityLauncher p0, PaywallResultHandler p1) {
        this$0 = p0;
        $resultHandler = p1;
        new Object();
        return;
    }

    public void onActivityResult(PaywallResult p0) {
        p0.getClass();
        PaywallActivityLauncher.access$getCurrentNonSerializableArgsKey$p(this$0);
        if (if-eqz(PaywallActivityLauncher.access$getCurrentNonSerializableArgsKey$p(..))) goto L_1a;
        Number.intValue();
        PaywallActivityNonSerializableArgsStore.remove(Number.intValue(..));
        PaywallActivityLauncher.access$setCurrentNonSerializableArgsKey$p(this$0, 0);
      L_1a:
        $resultHandler.onActivityResult(p0);
        return;
    }

    public void onActivityResult(Object p0) {
        PaywallActivityLauncher$wrappedHandler$1.onActivityResult(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallResult$Cancelled
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallResult$Cancelled extends PaywallResult {
    public static final int $stable;
    public static final Parcelable$Creator CREATOR;
    public static final PaywallResult$Cancelled INSTANCE;

    static <clinit>() {
        new PaywallResult$Cancelled();
        INSTANCE = new PaywallResult$Cancelled(..);
        new PaywallResult$Cancelled$Creator();
        CREATOR = new PaywallResult$Cancelled$Creator(..);
        return;
    }

    private PaywallResult$Cancelled() {
        new PaywallResult(0);
        return;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeInt(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallResult$Cancelled$Creator
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallResult$Cancelled$Creator {
    public PaywallResult$Cancelled$Creator() {
        new Object();
        return;
    }

    public final PaywallResult$Cancelled createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readInt();
        return PaywallResult$Cancelled.INSTANCE;
    }

    public Object createFromParcel(Parcel p0) {
        PaywallResult$Cancelled$Creator.createFromParcel(p0);
        return PaywallResult$Cancelled$Creator.createFromParcel(..);
    }

    public final PaywallResult$Cancelled[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        PaywallResult$Cancelled$Creator.newArray(p0);
        return PaywallResult$Cancelled$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallResult$Error
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallResult$Error extends PaywallResult {
    public static final int $stable;
    public static final Parcelable$Creator CREATOR;
    private final PurchasesError error;

    static <clinit>() {
        new PaywallResult$Error$Creator();
        CREATOR = new PaywallResult$Error$Creator(..);
        return;
    }

    public PaywallResult$Error(PurchasesError p0) {
        p0.getClass();
        new PaywallResult(0);
        error = p0;
        return;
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
        Intrinsics.c(error, error);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final PurchasesError getError() {
        return error;
    }

    public int hashCode() {
        error.hashCode();
        return PurchasesError.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Error(error=");
        new StringBuilder(..).append(error);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeParcelable(error, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallResult$Error$Creator
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallResult$Error$Creator {
    public PaywallResult$Error$Creator() {
        new Object();
        return;
    }

    public final PaywallResult$Error createFromParcel(Parcel p0) {
        p0.getClass();
        PaywallResult$Error.class.getClassLoader();
        p0.readParcelable(Class.getClassLoader(..));
        new PaywallResult$Error(Parcel.readParcelable(..));
        return new PaywallResult$Error(..);
    }

    public Object createFromParcel(Parcel p0) {
        PaywallResult$Error$Creator.createFromParcel(p0);
        return PaywallResult$Error$Creator.createFromParcel(..);
    }

    public final PaywallResult$Error[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        PaywallResult$Error$Creator.newArray(p0);
        return PaywallResult$Error$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallResult$Purchased
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallResult$Purchased extends PaywallResult {
    public static final int $stable = 8;
    public static final Parcelable$Creator CREATOR;
    private final CustomerInfo customerInfo;

    static <clinit>() {
        new PaywallResult$Purchased$Creator();
        CREATOR = new PaywallResult$Purchased$Creator(..);
        return;
    }

    public PaywallResult$Purchased(CustomerInfo p0) {
        p0.getClass();
        new PaywallResult(0);
        customerInfo = p0;
        return;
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
        Intrinsics.c(customerInfo, customerInfo);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final CustomerInfo getCustomerInfo() {
        return customerInfo;
    }

    public int hashCode() {
        customerInfo.hashCode();
        return CustomerInfo.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Purchased(customerInfo=");
        new StringBuilder(..).append(customerInfo);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeParcelable(customerInfo, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallResult$Purchased$Creator
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallResult$Purchased$Creator {
    public PaywallResult$Purchased$Creator() {
        new Object();
        return;
    }

    public final PaywallResult$Purchased createFromParcel(Parcel p0) {
        p0.getClass();
        PaywallResult$Purchased.class.getClassLoader();
        p0.readParcelable(Class.getClassLoader(..));
        new PaywallResult$Purchased(Parcel.readParcelable(..));
        return new PaywallResult$Purchased(..);
    }

    public Object createFromParcel(Parcel p0) {
        PaywallResult$Purchased$Creator.createFromParcel(p0);
        return PaywallResult$Purchased$Creator.createFromParcel(..);
    }

    public final PaywallResult$Purchased[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        PaywallResult$Purchased$Creator.newArray(p0);
        return PaywallResult$Purchased$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallResult$Restored
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallResult$Restored extends PaywallResult {
    public static final int $stable = 8;
    public static final Parcelable$Creator CREATOR;
    private final CustomerInfo customerInfo;

    static <clinit>() {
        new PaywallResult$Restored$Creator();
        CREATOR = new PaywallResult$Restored$Creator(..);
        return;
    }

    public PaywallResult$Restored(CustomerInfo p0) {
        p0.getClass();
        new PaywallResult(0);
        customerInfo = p0;
        return;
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
        Intrinsics.c(customerInfo, customerInfo);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final CustomerInfo getCustomerInfo() {
        return customerInfo;
    }

    public int hashCode() {
        customerInfo.hashCode();
        return CustomerInfo.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Restored(customerInfo=");
        new StringBuilder(..).append(customerInfo);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeParcelable(customerInfo, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.activity.PaywallResult$Restored$Creator
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.activity;

public final class PaywallResult$Restored$Creator {
    public PaywallResult$Restored$Creator() {
        new Object();
        return;
    }

    public final PaywallResult$Restored createFromParcel(Parcel p0) {
        p0.getClass();
        PaywallResult$Restored.class.getClassLoader();
        p0.readParcelable(Class.getClassLoader(..));
        new PaywallResult$Restored(Parcel.readParcelable(..));
        return new PaywallResult$Restored(..);
    }

    public Object createFromParcel(Parcel p0) {
        PaywallResult$Restored$Creator.createFromParcel(p0);
        return PaywallResult$Restored$Creator.createFromParcel(..);
    }

    public final PaywallResult$Restored[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        PaywallResult$Restored$Creator.newArray(p0);
        return PaywallResult$Restored$Creator.newArray(..);
    }

}

