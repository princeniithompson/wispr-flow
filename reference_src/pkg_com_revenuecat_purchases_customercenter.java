// Package bundle: com.revenuecat.purchases.customercenter (85 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomActionData
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomActionData {
    private final String actionIdentifier;
    private final String purchaseIdentifier;

    public CustomActionData(String p0, String p1) {
        p0.getClass();
        new Object();
        actionIdentifier = p0;
        purchaseIdentifier = p1;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(actionIdentifier, actionIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(purchaseIdentifier, purchaseIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getActionIdentifier() {
        return actionIdentifier;
    }

    public final String getPurchaseIdentifier() {
        return purchaseIdentifier;
    }

    public int hashCode() {
        actionIdentifier.hashCode();
        if (if-nez(purchaseIdentifier)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomActionData(actionIdentifier=");
        new StringBuilder(..).append(actionIdentifier);
        new StringBuilder(..).append(", purchaseIdentifier=");
        sx2.r(new StringBuilder(..), purchaseIdentifier, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData {
    public static final CustomerCenterConfigData$Companion Companion;
    private final CustomerCenterConfigData$Appearance appearance;
    private final String lastPublishedAppVersion;
    private final CustomerCenterConfigData$Localization localization;
    private final Map screens;
    private final CustomerCenterConfigData$Support support;

    static <clinit>() {
        new CustomerCenterConfigData$Companion(0);
        Companion = new CustomerCenterConfigData$Companion(..);
        return;
    }

    public CustomerCenterConfigData(int p0, Map p1, CustomerCenterConfigData$Appearance p2, CustomerCenterConfigData$Localization p3, CustomerCenterConfigData$Support p4, String p5, ih5 p6) {
        if (if-ne(15, p6)) goto L_1c;
        new Object();
        screens = p1;
        appearance = p2;
        localization = p3;
        support = p4;
        if (if-nez(p0)) goto L_19;
        lastPublishedAppVersion = 0;
        return;
      L_19:
        lastPublishedAppVersion = p5;
        return;
      L_1c:
        CustomerCenterConfigData$$serializer.getDescriptor();
        de4.H(p0, 15, CustomerCenterConfigData$$serializer.getDescriptor(..));
        throw 0;
    }

    public CustomerCenterConfigData(Map p0, CustomerCenterConfigData$Appearance p1, CustomerCenterConfigData$Localization p2, CustomerCenterConfigData$Support p3, String p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        screens = p0;
        appearance = p1;
        localization = p2;
        support = p3;
        lastPublishedAppVersion = p4;
        return;
    }

    public CustomerCenterConfigData(Map p0, CustomerCenterConfigData$Appearance p1, CustomerCenterConfigData$Localization p2, CustomerCenterConfigData$Support p3, String p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        new CustomerCenterConfigData(p0, p1, p2, p3, 0);
        return;
    }

    public static CustomerCenterConfigData copy$default(CustomerCenterConfigData p0, Map p1, CustomerCenterConfigData$Appearance p2, CustomerCenterConfigData$Localization p3, CustomerCenterConfigData$Support p4, String p5, int p6, Object p7) {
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
        p0.copy(screens, appearance, localization, support, lastPublishedAppVersion);
        return CustomerCenterConfigData.copy(..);
    }

    public static void getLastPublishedAppVersion$annotations() {
        return;
    }

    public static void getScreens$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ScreenMapSerializer.INSTANCE, screens);
        p1.V(p2, 1, CustomerCenterConfigData$Appearance$$serializer.INSTANCE, appearance);
        p1.V(p2, 2, CustomerCenterConfigData$Localization$$serializer.INSTANCE, localization);
        p1.V(p2, 3, CustomerCenterConfigData$Support$$serializer.INSTANCE, support);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_27;
      L_27:
        if (if-eqz(lastPublishedAppVersion)) goto L_33;
      L_2b:
        p1.A(p2, 4, EmptyStringToNullSerializer.INSTANCE, lastPublishedAppVersion);
      L_33:
        return;
    }

    public final Map component1() {
        return screens;
    }

    public final CustomerCenterConfigData$Appearance component2() {
        return appearance;
    }

    public final CustomerCenterConfigData$Localization component3() {
        return localization;
    }

    public final CustomerCenterConfigData$Support component4() {
        return support;
    }

    public final String component5() {
        return lastPublishedAppVersion;
    }

    public final CustomerCenterConfigData copy(Map p0, CustomerCenterConfigData$Appearance p1, CustomerCenterConfigData$Localization p2, CustomerCenterConfigData$Support p3, String p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new CustomerCenterConfigData(p0, p1, p2, p3, p4);
        return new CustomerCenterConfigData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(screens, screens);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(appearance, appearance);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(localization, localization);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(support, support);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(lastPublishedAppVersion, lastPublishedAppVersion);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        return 1;
    }

    public final CustomerCenterConfigData$Appearance getAppearance() {
        return appearance;
    }

    public final String getLastPublishedAppVersion() {
        return lastPublishedAppVersion;
    }

    public final CustomerCenterConfigData$Localization getLocalization() {
        return localization;
    }

    public final CustomerCenterConfigData$Screen getManagementScreen() {
        screens.get(CustomerCenterConfigData$Screen$ScreenType.MANAGEMENT);
        return Map.get(..);
    }

    public final CustomerCenterConfigData$Screen getNoActiveScreen() {
        screens.get(CustomerCenterConfigData$Screen$ScreenType.NO_ACTIVE);
        return Map.get(..);
    }

    public final Map getScreens() {
        return screens;
    }

    public final CustomerCenterConfigData$Support getSupport() {
        return support;
    }

    public int hashCode() {
        screens.hashCode();
        appearance.hashCode();
        localization.hashCode();
        support.hashCode();
        if (if-nez(lastPublishedAppVersion)) goto L_29;
      L_29:
        0.hashCode();
      L_2d:
        return CustomerCenterConfigData$Support.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomerCenterConfigData(screens=");
        new StringBuilder(..).append(screens);
        new StringBuilder(..).append(", appearance=");
        new StringBuilder(..).append(appearance);
        new StringBuilder(..).append(", localization=");
        new StringBuilder(..).append(localization);
        new StringBuilder(..).append(", support=");
        new StringBuilder(..).append(support);
        new StringBuilder(..).append(", lastPublishedAppVersion=");
        sx2.r(new StringBuilder(..), lastPublishedAppVersion, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigDataKt
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigDataKt {
    public static void RCColor$annotations() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterListener
// ============================================================
package com.revenuecat.purchases.customercenter;

public abstract class CustomerCenterListener {
    public static void access$onCustomActionSelected$jd(CustomerCenterListener p0, String p1, String p2) {
        p0.onCustomActionSelected(p1, p2);
        return;
    }

    public static void access$onFeedbackSurveyCompleted$jd(CustomerCenterListener p0, String p1) {
        p0.onFeedbackSurveyCompleted(p1);
        return;
    }

    public static void access$onManagementOptionSelected$jd(CustomerCenterListener p0, CustomerCenterManagementOption p1) {
        p0.onManagementOptionSelected(p1);
        return;
    }

    public static void access$onPromotionalOfferSucceeded$jd(CustomerCenterListener p0, CustomerInfo p1, StoreTransaction p2) {
        p0.onPromotionalOfferSucceeded(p1, p2);
        return;
    }

    public static void access$onRestoreCompleted$jd(CustomerCenterListener p0, CustomerInfo p1) {
        p0.onRestoreCompleted(p1);
        return;
    }

    public static void access$onRestoreFailed$jd(CustomerCenterListener p0, PurchasesError p1) {
        p0.onRestoreFailed(p1);
        return;
    }

    public static void access$onRestoreInitiated$jd(CustomerCenterListener p0, Resumable p1) {
        p0.onRestoreInitiated(p1);
        return;
    }

    public static void access$onRestoreStarted$jd(CustomerCenterListener p0) {
        p0.onRestoreStarted();
        return;
    }

    public static void access$onShowingManageSubscriptions$jd(CustomerCenterListener p0) {
        p0.onShowingManageSubscriptions();
        return;
    }

    public void onCustomActionSelected(String p0, String p1) {
        p0.getClass();
        return;
    }

    public void onFeedbackSurveyCompleted(String p0) {
        p0.getClass();
        return;
    }

    public void onManagementOptionSelected(CustomerCenterManagementOption p0) {
        p0.getClass();
        return;
    }

    public void onPromotionalOfferSucceeded(CustomerInfo p0, StoreTransaction p1) {
        p0.getClass();
        p1.getClass();
        return;
    }

    public void onRestoreCompleted(CustomerInfo p0) {
        p0.getClass();
        return;
    }

    public void onRestoreFailed(PurchasesError p0) {
        p0.getClass();
        return;
    }

    public void onRestoreInitiated(Resumable p0) {
        p0.getClass();
        Resumable.invoke$default(p0, 0, 1, 0);
        return;
    }

    public void onRestoreStarted() {
        return;
    }

    public void onShowingManageSubscriptions() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterManagementOption
// ============================================================
package com.revenuecat.purchases.customercenter;

public abstract class CustomerCenterManagementOption {
}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterRoot
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterRoot {
    public static final CustomerCenterRoot$Companion Companion;
    private final CustomerCenterConfigData customerCenter;

    static <clinit>() {
        new CustomerCenterRoot$Companion(0);
        Companion = new CustomerCenterRoot$Companion(..);
        return;
    }

    public CustomerCenterRoot(int p0, CustomerCenterConfigData p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        customerCenter = p1;
        return;
      L_b:
        CustomerCenterRoot$$serializer.getDescriptor();
        de4.H(p0, 1, CustomerCenterRoot$$serializer.getDescriptor(..));
        throw 0;
    }

    public CustomerCenterRoot(CustomerCenterConfigData p0) {
        p0.getClass();
        new Object();
        customerCenter = p0;
        return;
    }

    public static void getCustomerCenter$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterRoot p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, CustomerCenterConfigData$$serializer.INSTANCE, customerCenter);
        return;
    }

    public final CustomerCenterConfigData getCustomerCenter() {
        return customerCenter;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.HelpPathsSerializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class HelpPathsSerializer {
    public static final HelpPathsSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new HelpPathsSerializer();
        INSTANCE = new HelpPathsSerializer(..);
        CustomerCenterConfigData$HelpPath$Companion.serializer();
        Object.getClass();
        kh5.getDescriptor();
        kh5.getDescriptor(..).getClass();
        new zo(kh5.getDescriptor(..), 1);
        descriptor = new zo(..);
        return;
    }

    private HelpPathsSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        HelpPathsSerializer.deserialize(p0);
        return HelpPathsSerializer.deserialize(..);
    }

    public List deserialize(Decoder p0) {
        p0.getClass();
        new ArrayList();
        if (if-eqz(v0)) goto L_10;
      L_10:
      L_11:
        if (if-eqz(0)) goto L_72;
        0.k();
        vv2.g(qv2.k(..));
        d.iterator();
      L_21:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_71;
        List.iterator(..).next();
        0.d();
        CustomerCenterConfigData$HelpPath$Companion.serializer();
        qv2.d(..).a(CustomerCenterConfigData$HelpPath$Companion.serializer(..), Iterator.next(..));
        new ArrayList(..).add(xu2.a(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_21;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Issue deserializing CustomerCenter HelpPath. Ignoring. Error: ");
        new StringBuilder(..).append(xu2.a(..));
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_71:
        return new ArrayList(..);
      L_72:
        ra0.p("Can be deserialized only by JSON");
        return StringBuilder.toString(..);
    }

    public SerialDescriptor getDescriptor() {
        return HelpPathsSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        HelpPathsSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, List p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$HelpPath$Companion.serializer();
        Object.getClass();
        kh5.getDescriptor();
        kh5.getDescriptor(..).getClass();
        new zo(kh5.getDescriptor(..), 1);
        p1.size();
        p0.t(new zo(..), Collection.size(..));
        p1.iterator();
      L_29:
        if (if-ge(0, Collection.size(..))) goto L_38;
        Collection.iterator(..).next();
        Encoder.t(..).V(new zo(..), 0, CustomerCenterConfigData$HelpPath$Companion.serializer(..), Iterator.next(..));
      L_38:
        Encoder.t(..).b(new zo(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.Resumable
// ============================================================
package com.revenuecat.purchases.customercenter;

public abstract class Resumable {
    public static void access$invoke$jd(Resumable p0, boolean p1) {
        p0.invoke(p1);
        return;
    }

    public static void invoke$default(Resumable p0, boolean p1, int p2, Object p3) {
        if (if-nez(p3)) goto L_b;
        if (if-eqz(p2)) goto L_7;
      L_7:
        p0.invoke(1);
        return;
      L_b:
        ts3.m("Super calls with default arguments not supported in this target, function: invoke");
        return;
    }

    public void invoke(boolean p0) {
        Resumable.resume(p0);
        return;
    }

    public abstract void resume(boolean p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.ScreenMapSerializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class ScreenMapSerializer {
    public static final ScreenMapSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new ScreenMapSerializer();
        INSTANCE = new ScreenMapSerializer(..);
        CustomerCenterConfigData$Screen$ScreenType$Companion.serializer();
        CustomerCenterConfigData$Screen$Companion.serializer();
        np3.e(CustomerCenterConfigData$Screen$ScreenType$Companion.serializer(..), CustomerCenterConfigData$Screen$Companion.serializer(..));
        descriptor = d;
        return;
    }

    private ScreenMapSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        ScreenMapSerializer.deserialize(p0);
        return ScreenMapSerializer.deserialize(..);
    }

    public Map deserialize(Decoder p0) {
        p0.getClass();
        new LinkedHashMap();
        if (if-eqz(v0)) goto L_10;
      L_10:
      L_11:
        if (if-eqz(0)) goto L_8a;
        0.k();
        vv2.h(qv2.k(..));
        d.entrySet();
        Map.entrySet(..).iterator();
      L_25:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_89;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        CustomerCenterConfigData$Screen$ScreenType.valueOf(Map$Entry.getKey(..));
        0.d();
        CustomerCenterConfigData$Screen$Companion.serializer();
        qv2.d(..).a(CustomerCenterConfigData$Screen$Companion.serializer(..), Map$Entry.getValue(..));
        new LinkedHashMap(..).put(CustomerCenterConfigData$Screen$ScreenType.valueOf(..), xu2.a(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_25;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Unknown CustomerCenter ScreenType: ");
        new StringBuilder(..).append(Map$Entry.getKey(..));
        new StringBuilder(..).append(". Ignoring.");
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_89:
        return new LinkedHashMap(..);
      L_8a:
        ra0.p("Can be deserialized only by JSON");
        return db0.g(..);
    }

    public SerialDescriptor getDescriptor() {
        return ScreenMapSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        ScreenMapSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, Map p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$Screen$ScreenType$Companion.serializer();
        CustomerCenterConfigData$Screen$Companion.serializer();
        np3.e(CustomerCenterConfigData$Screen$ScreenType$Companion.serializer(..), CustomerCenterConfigData$Screen$Companion.serializer(..));
        np3.e(..).serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.ScreenOfferingExtensionsKt
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class ScreenOfferingExtensionsKt {
    public static final void resolveOffering(CustomerCenterConfigData$Screen p0, Purchases p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p0.getOffering();
        if (if-nez(CustomerCenterConfigData$Screen.getOffering(..))) goto L_17;
        p3.invoke(0);
        return;
      L_17:
        new ScreenOfferingExtensionsKt$resolveOffering$2(0, p3);
        ListenerConversionsCommonKt.getOfferingsWith(p1, p2, new ScreenOfferingExtensionsKt$resolveOffering$2(..));
        return;
    }

    public static void resolveOffering$default(CustomerCenterConfigData$Screen p0, Purchases p1, Function1 p2, Function1 p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        ScreenOfferingExtensionsKt.resolveOffering(p0, p1, ScreenOfferingExtensionsKt$resolveOffering$1.INSTANCE, p3);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$$serializer {
    public static final CustomerCenterConfigData$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$$serializer();
        INSTANCE = new CustomerCenterConfigData$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData", new CustomerCenterConfigData$$serializer(..), 5);
        PluginGeneratedSerialDescriptor.j("screens", 0);
        PluginGeneratedSerialDescriptor.j("appearance", 0);
        PluginGeneratedSerialDescriptor.j("localization", 0);
        PluginGeneratedSerialDescriptor.j("support", 0);
        PluginGeneratedSerialDescriptor.j("last_published_app_version", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        return 5;
    }

    public CustomerCenterConfigData deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$$serializer.getDescriptor(..));
      L_15:
        if (if-eqz(1)) goto L_6d;
        Decoder.a(..).u(CustomerCenterConfigData$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_6b;
        if (if-eqz(kp0.u(..))) goto L_5f;
        if (if-eq(kp0.u(..), 1)) goto L_53;
        if (if-eq(kp0.u(..), 2)) goto L_47;
        if (if-eq(kp0.u(..), 3)) goto L_3b;
        if (if-ne(kp0.u(..), 4)) goto L_37;
        Decoder.a(..).a0(CustomerCenterConfigData$$serializer.getDescriptor(..), 4, EmptyStringToNullSerializer.INSTANCE, 0);
      L_37:
        l61.f(kp0.a0(..));
        return 0;
      L_3b:
        Decoder.a(..).c0(CustomerCenterConfigData$$serializer.getDescriptor(..), 4, CustomerCenterConfigData$Support$$serializer.INSTANCE, 0);
      L_47:
        Decoder.a(..).c0(CustomerCenterConfigData$$serializer.getDescriptor(..), 4, CustomerCenterConfigData$Localization$$serializer.INSTANCE, 0);
      L_53:
        Decoder.a(..).c0(CustomerCenterConfigData$$serializer.getDescriptor(..), 1, CustomerCenterConfigData$Appearance$$serializer.INSTANCE, 0);
      L_5f:
        Decoder.a(..).c0(CustomerCenterConfigData$$serializer.getDescriptor(..), 0, ScreenMapSerializer.INSTANCE, 0);
      L_6b:
      L_6d:
        Decoder.a(..).b(CustomerCenterConfigData$$serializer.getDescriptor(..));
        new CustomerCenterConfigData(0, kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), 0);
        return new CustomerCenterConfigData(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$$serializer.deserialize(p0);
        return CustomerCenterConfigData$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$$serializer.getDescriptor(..));
        CustomerCenterConfigData.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Appearance
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Appearance {
    public static final CustomerCenterConfigData$Appearance$Companion Companion;
    private final CustomerCenterConfigData$Appearance$ColorInformation dark;
    private final CustomerCenterConfigData$Appearance$ColorInformation light;

    static <clinit>() {
        new CustomerCenterConfigData$Appearance$Companion(0);
        Companion = new CustomerCenterConfigData$Appearance$Companion(..);
        return;
    }

    public CustomerCenterConfigData$Appearance() {
        new CustomerCenterConfigData$Appearance(0, 0, 3, 0);
        return;
    }

    public CustomerCenterConfigData$Appearance(int p0, CustomerCenterConfigData$Appearance$ColorInformation p1, CustomerCenterConfigData$Appearance$ColorInformation p2, ih5 p3) {
        new Object();
        if (if-nez(p3)) goto L_b;
        light = 0;
      L_b:
        light = p1;
      L_d:
        if (if-nez(p0)) goto L_14;
        dark = 0;
        return;
      L_14:
        dark = p2;
        return;
    }

    public CustomerCenterConfigData$Appearance(CustomerCenterConfigData$Appearance$ColorInformation p0, CustomerCenterConfigData$Appearance$ColorInformation p1) {
        new Object();
        light = p0;
        dark = p1;
        return;
    }

    public CustomerCenterConfigData$Appearance(CustomerCenterConfigData$Appearance$ColorInformation p0, CustomerCenterConfigData$Appearance$ColorInformation p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        if (if-eqz(p2)) goto L_b;
      L_b:
        new CustomerCenterConfigData$Appearance(0, 0);
        return;
    }

    public static CustomerCenterConfigData$Appearance copy$default(CustomerCenterConfigData$Appearance p0, CustomerCenterConfigData$Appearance$ColorInformation p1, CustomerCenterConfigData$Appearance$ColorInformation p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(light, dark);
        return CustomerCenterConfigData$Appearance.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$Appearance p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(light)) goto L_13;
      L_b:
        p1.A(p2, 0, CustomerCenterConfigData$Appearance$ColorInformation$$serializer.INSTANCE, light);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(dark)) goto L_26;
      L_1e:
        p1.A(p2, 1, CustomerCenterConfigData$Appearance$ColorInformation$$serializer.INSTANCE, dark);
      L_26:
        return;
    }

    public final CustomerCenterConfigData$Appearance$ColorInformation component1() {
        return light;
    }

    public final CustomerCenterConfigData$Appearance$ColorInformation component2() {
        return dark;
    }

    public final CustomerCenterConfigData$Appearance copy(CustomerCenterConfigData$Appearance$ColorInformation p0, CustomerCenterConfigData$Appearance$ColorInformation p1) {
        new CustomerCenterConfigData$Appearance(p0, p1);
        return new CustomerCenterConfigData$Appearance(..);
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

    public final CustomerCenterConfigData$Appearance$ColorInformation getDark() {
        return dark;
    }

    public final CustomerCenterConfigData$Appearance$ColorInformation getLight() {
        return light;
    }

    public int hashCode() {
        if (if-nez(light)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(dark)) goto L_12;
      L_12:
        dark.hashCode();
      L_16:
        return CustomerCenterConfigData$Appearance$ColorInformation.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Appearance(light=");
        new StringBuilder(..).append(light);
        new StringBuilder(..).append(", dark=");
        new StringBuilder(..).append(dark);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Appearance$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Appearance$$serializer {
    public static final CustomerCenterConfigData$Appearance$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$Appearance$$serializer();
        INSTANCE = new CustomerCenterConfigData$Appearance$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Appearance", new CustomerCenterConfigData$Appearance$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("light", 1);
        PluginGeneratedSerialDescriptor.j("dark", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$Appearance$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.INSTANCE);
        np3.H(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.INSTANCE);
        return 2;
    }

    public CustomerCenterConfigData$Appearance deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$Appearance$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Appearance$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(CustomerCenterConfigData$Appearance$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).a0(CustomerCenterConfigData$Appearance$$serializer.getDescriptor(..), 1, CustomerCenterConfigData$Appearance$ColorInformation$$serializer.INSTANCE, 0);
      L_2a:
        l61.f(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).a0(CustomerCenterConfigData$Appearance$$serializer.getDescriptor(..), 0, CustomerCenterConfigData$Appearance$ColorInformation$$serializer.INSTANCE, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(CustomerCenterConfigData$Appearance$$serializer.getDescriptor(..));
        new CustomerCenterConfigData$Appearance(0, kp0.a0(..), kp0.a0(..), 0);
        return new CustomerCenterConfigData$Appearance(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$Appearance$$serializer.deserialize(p0);
        return CustomerCenterConfigData$Appearance$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$Appearance$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$Appearance p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$Appearance$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Appearance$$serializer.getDescriptor(..));
        CustomerCenterConfigData$Appearance.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$Appearance$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$Appearance$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$Appearance$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Appearance$ColorInformation
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Appearance$ColorInformation {
    public static final CustomerCenterConfigData$Appearance$ColorInformation$Companion Companion;
    private final PaywallColor accentColor;
    private final PaywallColor backgroundColor;
    private final PaywallColor buttonBackgroundColor;
    private final PaywallColor buttonTextColor;
    private final PaywallColor textColor;

    static <clinit>() {
        new CustomerCenterConfigData$Appearance$ColorInformation$Companion(0);
        Companion = new CustomerCenterConfigData$Appearance$ColorInformation$Companion(..);
        return;
    }

    public CustomerCenterConfigData$Appearance$ColorInformation() {
        new CustomerCenterConfigData$Appearance$ColorInformation(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public CustomerCenterConfigData$Appearance$ColorInformation(int p0, PaywallColor p1, PaywallColor p2, PaywallColor p3, PaywallColor p4, PaywallColor p5, ih5 p6) {
        new Object();
        if (if-nez(p6)) goto L_b;
        accentColor = 0;
      L_b:
        accentColor = p1;
      L_d:
        if (if-nez(p1)) goto L_14;
        textColor = 0;
      L_14:
        textColor = p2;
      L_16:
        if (if-nez(p1)) goto L_1d;
        backgroundColor = 0;
      L_1d:
        backgroundColor = p3;
      L_1f:
        if (if-nez(p1)) goto L_26;
        buttonTextColor = 0;
      L_26:
        buttonTextColor = p4;
      L_28:
        if (if-nez(p0)) goto L_2f;
        buttonBackgroundColor = 0;
        return;
      L_2f:
        buttonBackgroundColor = p5;
        return;
    }

    public CustomerCenterConfigData$Appearance$ColorInformation(PaywallColor p0, PaywallColor p1, PaywallColor p2, PaywallColor p3, PaywallColor p4) {
        new Object();
        accentColor = p0;
        textColor = p1;
        backgroundColor = p2;
        buttonTextColor = p3;
        buttonBackgroundColor = p4;
        return;
    }

    public CustomerCenterConfigData$Appearance$ColorInformation(PaywallColor p0, PaywallColor p1, PaywallColor p2, PaywallColor p3, PaywallColor p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        if (if-eqz(p6)) goto L_10;
      L_10:
        if (if-eqz(p6)) goto L_15;
      L_15:
        if (if-eqz(p5)) goto L_1a;
      L_1a:
        new CustomerCenterConfigData$Appearance$ColorInformation(0, 0, 0, 0, 0);
        return;
    }

    public static CustomerCenterConfigData$Appearance$ColorInformation copy$default(CustomerCenterConfigData$Appearance$ColorInformation p0, PaywallColor p1, PaywallColor p2, PaywallColor p3, PaywallColor p4, PaywallColor p5, int p6, Object p7) {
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
        p0.copy(accentColor, textColor, backgroundColor, buttonTextColor, buttonBackgroundColor);
        return CustomerCenterConfigData$Appearance$ColorInformation.copy(..);
    }

    public static void getAccentColor$annotations() {
        return;
    }

    public static void getBackgroundColor$annotations() {
        return;
    }

    public static void getButtonBackgroundColor$annotations() {
        return;
    }

    public static void getButtonTextColor$annotations() {
        return;
    }

    public static void getTextColor$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$Appearance$ColorInformation p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(accentColor)) goto L_13;
      L_b:
        p1.A(p2, 0, PaywallColor$Serializer.INSTANCE, accentColor);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(textColor)) goto L_26;
      L_1e:
        p1.A(p2, 1, PaywallColor$Serializer.INSTANCE, textColor);
      L_26:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2d;
      L_2d:
        if (if-eqz(backgroundColor)) goto L_39;
      L_31:
        p1.A(p2, 2, PaywallColor$Serializer.INSTANCE, backgroundColor);
      L_39:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_40;
      L_40:
        if (if-eqz(buttonTextColor)) goto L_4c;
      L_44:
        p1.A(p2, 3, PaywallColor$Serializer.INSTANCE, buttonTextColor);
      L_4c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_53;
      L_53:
        if (if-eqz(buttonBackgroundColor)) goto L_5f;
      L_57:
        p1.A(p2, 4, PaywallColor$Serializer.INSTANCE, buttonBackgroundColor);
      L_5f:
        return;
    }

    public final PaywallColor component1() {
        return accentColor;
    }

    public final PaywallColor component2() {
        return textColor;
    }

    public final PaywallColor component3() {
        return backgroundColor;
    }

    public final PaywallColor component4() {
        return buttonTextColor;
    }

    public final PaywallColor component5() {
        return buttonBackgroundColor;
    }

    public final CustomerCenterConfigData$Appearance$ColorInformation copy(PaywallColor p0, PaywallColor p1, PaywallColor p2, PaywallColor p3, PaywallColor p4) {
        new CustomerCenterConfigData$Appearance$ColorInformation(p0, p1, p2, p3, p4);
        return new CustomerCenterConfigData$Appearance$ColorInformation(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(accentColor, accentColor);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(textColor, textColor);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(backgroundColor, backgroundColor);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(buttonTextColor, buttonTextColor);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(buttonBackgroundColor, buttonBackgroundColor);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        return 1;
    }

    public final PaywallColor getAccentColor() {
        return accentColor;
    }

    public final PaywallColor getBackgroundColor() {
        return backgroundColor;
    }

    public final PaywallColor getButtonBackgroundColor() {
        return buttonBackgroundColor;
    }

    public final PaywallColor getButtonTextColor() {
        return buttonTextColor;
    }

    public final PaywallColor getTextColor() {
        return textColor;
    }

    public int hashCode() {
        if (if-nez(accentColor)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(textColor)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(backgroundColor)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(buttonTextColor)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(buttonBackgroundColor)) goto L_39;
      L_39:
        buttonBackgroundColor.hashCode();
      L_3d:
        return PaywallColor.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ColorInformation(accentColor=");
        new StringBuilder(..).append(accentColor);
        new StringBuilder(..).append(", textColor=");
        new StringBuilder(..).append(textColor);
        new StringBuilder(..).append(", backgroundColor=");
        new StringBuilder(..).append(backgroundColor);
        new StringBuilder(..).append(", buttonTextColor=");
        new StringBuilder(..).append(buttonTextColor);
        new StringBuilder(..).append(", buttonBackgroundColor=");
        new StringBuilder(..).append(buttonBackgroundColor);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Appearance$ColorInformation$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Appearance$ColorInformation$$serializer {
    public static final CustomerCenterConfigData$Appearance$ColorInformation$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$Appearance$ColorInformation$$serializer();
        INSTANCE = new CustomerCenterConfigData$Appearance$ColorInformation$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Appearance.ColorInformation", new CustomerCenterConfigData$Appearance$ColorInformation$$serializer(..), 5);
        PluginGeneratedSerialDescriptor.j("accent_color", 1);
        PluginGeneratedSerialDescriptor.j("text_color", 1);
        PluginGeneratedSerialDescriptor.j("background_color", 1);
        PluginGeneratedSerialDescriptor.j("button_text_color", 1);
        PluginGeneratedSerialDescriptor.j("button_background_color", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$Appearance$ColorInformation$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        np3.H(PaywallColor$Serializer.INSTANCE);
        return 5;
    }

    public CustomerCenterConfigData$Appearance$ColorInformation deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor(..));
      L_15:
        if (if-eqz(1)) goto L_6d;
        Decoder.a(..).u(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_6b;
        if (if-eqz(kp0.u(..))) goto L_5f;
        if (if-eq(kp0.u(..), 1)) goto L_53;
        if (if-eq(kp0.u(..), 2)) goto L_47;
        if (if-eq(kp0.u(..), 3)) goto L_3b;
        if (if-ne(kp0.u(..), 4)) goto L_37;
        Decoder.a(..).a0(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor(..), 4, PaywallColor$Serializer.INSTANCE, 0);
      L_37:
        l61.f(kp0.a0(..));
        return 0;
      L_3b:
        Decoder.a(..).a0(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor(..), 4, PaywallColor$Serializer.INSTANCE, 0);
      L_47:
        Decoder.a(..).a0(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor(..), 4, PaywallColor$Serializer.INSTANCE, 0);
      L_53:
        Decoder.a(..).a0(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor(..), 1, PaywallColor$Serializer.INSTANCE, 0);
      L_5f:
        Decoder.a(..).a0(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor(..), 0, PaywallColor$Serializer.INSTANCE, 0);
      L_6b:
      L_6d:
        Decoder.a(..).b(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor(..));
        new CustomerCenterConfigData$Appearance$ColorInformation(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new CustomerCenterConfigData$Appearance$ColorInformation(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$Appearance$ColorInformation$$serializer.deserialize(p0);
        return CustomerCenterConfigData$Appearance$ColorInformation$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$Appearance$ColorInformation$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$Appearance$ColorInformation p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor(..));
        CustomerCenterConfigData$Appearance$ColorInformation.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$Appearance$ColorInformation$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$Appearance$ColorInformation$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Appearance$ColorInformation$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Appearance$ColorInformation$Companion {
    private CustomerCenterConfigData$Appearance$ColorInformation$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$Appearance$ColorInformation$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$Appearance$ColorInformation$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$Appearance$ColorInformation$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Appearance$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Appearance$Companion {
    private CustomerCenterConfigData$Appearance$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$Appearance$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$Appearance$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$Appearance$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Companion {
    private CustomerCenterConfigData$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath {
    private static final KSerializer[] $childSerializers;
    public static final CustomerCenterConfigData$HelpPath$Companion Companion;
    private final String actionIdentifier;
    private final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey feedbackSurvey;
    private final String id;
    private final CustomerCenterConfigData$HelpPath$OpenMethod openMethod;
    private final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer promotionalOffer;
    private final String title;
    private final CustomerCenterConfigData$HelpPath$PathType type;
    private final String url;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$Companion(0);
        Companion = new CustomerCenterConfigData$HelpPath$Companion(..);
        CustomerCenterConfigData$HelpPath$PathType$Companion.serializer();
        CustomerCenterConfigData$HelpPath$OpenMethod$Companion.serializer();
        $childSerializers = 8;
        return;
    }

    public CustomerCenterConfigData$HelpPath(int p0, String p1, String p2, CustomerCenterConfigData$HelpPath$PathType p3, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p4, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey p5, String p6, CustomerCenterConfigData$HelpPath$OpenMethod p7, String p8, ih5 p9) {
        if (if-ne(7, p9)) goto L_3d;
        new Object();
        id = p1;
        title = p2;
        type = p3;
        if (if-nez(p1)) goto L_16;
        promotionalOffer = 0;
      L_16:
        promotionalOffer = p4;
      L_18:
        if (if-nez(p1)) goto L_1f;
        feedbackSurvey = 0;
      L_1f:
        feedbackSurvey = p5;
      L_21:
        if (if-nez(p1)) goto L_28;
        url = 0;
      L_28:
        url = p6;
      L_2a:
        if (if-nez(p1)) goto L_31;
        openMethod = 0;
      L_31:
        openMethod = p7;
      L_33:
        if (if-nez(p0)) goto L_3a;
        actionIdentifier = 0;
        return;
      L_3a:
        actionIdentifier = p8;
        return;
      L_3d:
        CustomerCenterConfigData$HelpPath$$serializer.getDescriptor();
        de4.H(p0, 7, CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..));
        throw 0;
    }

    public CustomerCenterConfigData$HelpPath(String p0, String p1, CustomerCenterConfigData$HelpPath$PathType p2, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p3, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey p4, String p5, CustomerCenterConfigData$HelpPath$OpenMethod p6, String p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        id = p0;
        title = p1;
        type = p2;
        promotionalOffer = p3;
        feedbackSurvey = p4;
        url = p5;
        openMethod = p6;
        actionIdentifier = p7;
        return;
    }

    public CustomerCenterConfigData$HelpPath(String p0, String p1, CustomerCenterConfigData$HelpPath$PathType p2, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p3, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey p4, String p5, CustomerCenterConfigData$HelpPath$OpenMethod p6, String p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_b;
      L_b:
        if (if-eqz(p9)) goto L_10;
      L_10:
        if (if-eqz(p9)) goto L_15;
      L_15:
        if (if-eqz(p8)) goto L_1a;
      L_1a:
        new CustomerCenterConfigData$HelpPath(p0, p1, p2, 0, 0, 0, 0, 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return CustomerCenterConfigData$HelpPath.$childSerializers;
    }

    public static CustomerCenterConfigData$HelpPath copy$default(CustomerCenterConfigData$HelpPath p0, String p1, String p2, CustomerCenterConfigData$HelpPath$PathType p3, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p4, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey p5, String p6, CustomerCenterConfigData$HelpPath$OpenMethod p7, String p8, int p9, Object p10) {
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
        p0.copy(id, title, type, promotionalOffer, feedbackSurvey, url, openMethod, actionIdentifier);
        return CustomerCenterConfigData$HelpPath.copy(..);
    }

    public static void getActionIdentifier$annotations() {
        return;
    }

    public static void getFeedbackSurvey$annotations() {
        return;
    }

    public static void getOpenMethod$annotations() {
        return;
    }

    public static void getPromotionalOffer$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$HelpPath p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, id);
        p1.U(p2, 1, title);
        p1.V(p2, 2, title, type);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1f;
      L_1f:
        if (if-eqz(promotionalOffer)) goto L_2b;
      L_23:
        p1.A(p2, 3, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.INSTANCE, promotionalOffer);
      L_2b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_32;
      L_32:
        if (if-eqz(feedbackSurvey)) goto L_3e;
      L_36:
        p1.A(p2, 4, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.INSTANCE, feedbackSurvey);
      L_3e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_45;
      L_45:
        if (if-eqz(url)) goto L_51;
      L_49:
        p1.A(p2, 5, bw5.a, url);
      L_51:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_58;
      L_58:
        if (if-eqz(openMethod)) goto L_66;
      L_5c:
        p1.A(p2, 6, CustomerCenterConfigData$HelpPath.$childSerializers, openMethod);
      L_66:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_6d;
      L_6d:
        if (if-eqz(actionIdentifier)) goto L_79;
      L_71:
        p1.A(p2, 7, bw5.a, actionIdentifier);
      L_79:
        return;
    }

    public final String component1() {
        return id;
    }

    public final String component2() {
        return title;
    }

    public final CustomerCenterConfigData$HelpPath$PathType component3() {
        return type;
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer component4() {
        return promotionalOffer;
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey component5() {
        return feedbackSurvey;
    }

    public final String component6() {
        return url;
    }

    public final CustomerCenterConfigData$HelpPath$OpenMethod component7() {
        return openMethod;
    }

    public final String component8() {
        return actionIdentifier;
    }

    public final CustomerCenterConfigData$HelpPath copy(String p0, String p1, CustomerCenterConfigData$HelpPath$PathType p2, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p3, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey p4, String p5, CustomerCenterConfigData$HelpPath$OpenMethod p6, String p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new CustomerCenterConfigData$HelpPath(p0, p1, p2, p3, p4, p5, p6, p7);
        return new CustomerCenterConfigData$HelpPath(..);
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
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(type, type)) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(promotionalOffer, promotionalOffer);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(feedbackSurvey, feedbackSurvey);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(url, url);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        if (if-eq(openMethod, openMethod)) goto L_51;
        return 0;
      L_51:
        Intrinsics.c(actionIdentifier, actionIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_5c;
        return 0;
      L_5c:
        return 1;
    }

    public final String getActionIdentifier() {
        return actionIdentifier;
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey getFeedbackSurvey() {
        return feedbackSurvey;
    }

    public final String getId() {
        return id;
    }

    public final CustomerCenterConfigData$HelpPath$OpenMethod getOpenMethod() {
        return openMethod;
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer getPromotionalOffer() {
        return promotionalOffer;
    }

    public final String getTitle() {
        return title;
    }

    public final CustomerCenterConfigData$HelpPath$PathType getType() {
        return type;
    }

    public final String getUrl() {
        return url;
    }

    public int hashCode() {
        id.hashCode();
        xp5.f(String.hashCode(..), title, 31);
        type.hashCode();
        if (if-nez(promotionalOffer)) goto L_1e;
      L_1e:
        0.hashCode();
      L_22:
        if (if-nez(feedbackSurvey)) goto L_2a;
      L_2a:
        0.hashCode();
      L_2e:
        if (if-nez(url)) goto L_36;
      L_36:
        0.hashCode();
      L_3a:
        if (if-nez(openMethod)) goto L_42;
      L_42:
        0.hashCode();
      L_46:
        if (if-nez(actionIdentifier)) goto L_4d;
      L_4d:
        actionIdentifier.hashCode();
      L_51:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("HelpPath(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", promotionalOffer=");
        new StringBuilder(..).append(promotionalOffer);
        new StringBuilder(..).append(", feedbackSurvey=");
        new StringBuilder(..).append(feedbackSurvey);
        new StringBuilder(..).append(", url=");
        new StringBuilder(..).append(url);
        new StringBuilder(..).append(", openMethod=");
        new StringBuilder(..).append(openMethod);
        new StringBuilder(..).append(", actionIdentifier=");
        sx2.r(new StringBuilder(..), actionIdentifier, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$$serializer {
    public static final CustomerCenterConfigData$HelpPath$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$$serializer();
        INSTANCE = new CustomerCenterConfigData$HelpPath$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.HelpPath", new CustomerCenterConfigData$HelpPath$$serializer(..), 8);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("title", 0);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("promotional_offer", 1);
        PluginGeneratedSerialDescriptor.j("feedback_survey", 1);
        PluginGeneratedSerialDescriptor.j("url", 1);
        PluginGeneratedSerialDescriptor.j("open_method", 1);
        PluginGeneratedSerialDescriptor.j("action_identifier", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$HelpPath$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        CustomerCenterConfigData$HelpPath.access$get$childSerializers$cp();
        np3.H(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.INSTANCE);
        np3.H(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.INSTANCE);
        np3.H(bw5.a);
        np3.H(CustomerCenterConfigData$HelpPath.access$get$childSerializers$cp(..));
        np3.H(bw5.a);
        return 8;
    }

    public CustomerCenterConfigData$HelpPath deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$HelpPath$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..));
        CustomerCenterConfigData$HelpPath.access$get$childSerializers$cp();
      L_1d:
        if (if-eqz(1)) goto L_8f;
        Decoder.a(..).u(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..), 7, bw5.a, 0);
      L_36:
        Decoder.a(..).a0(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..), 6, 0, 0);
        Decoder.a(..).a0(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..), 5, bw5.a, 0);
        Decoder.a(..).a0(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..), 4, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..), 3, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..), 2, 3, 0);
        Decoder.a(..).r(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..), 0);
      L_8f:
        Decoder.a(..).b(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..));
        new CustomerCenterConfigData$HelpPath(0, kp0.r(..), kp0.r(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new CustomerCenterConfigData$HelpPath(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$HelpPath$$serializer.deserialize(p0);
        return CustomerCenterConfigData$HelpPath$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$HelpPath$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$HelpPath p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$HelpPath$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..));
        CustomerCenterConfigData$HelpPath.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$HelpPath$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$HelpPath$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$Companion {
    private CustomerCenterConfigData$HelpPath$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$HelpPath$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$HelpPath$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$HelpPath$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$OpenMethod
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$OpenMethod extends Enum {
    private static final CustomerCenterConfigData$HelpPath$OpenMethod[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final CustomerCenterConfigData$HelpPath$OpenMethod$Companion Companion;
    public static final CustomerCenterConfigData$HelpPath$OpenMethod EXTERNAL;
    public static final CustomerCenterConfigData$HelpPath$OpenMethod IN_APP;

    private static final CustomerCenterConfigData$HelpPath$OpenMethod[] $values() {
        return v0;
    }

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$OpenMethod("IN_APP", 0);
        IN_APP = new CustomerCenterConfigData$HelpPath$OpenMethod(..);
        new CustomerCenterConfigData$HelpPath$OpenMethod("EXTERNAL", 1);
        EXTERNAL = new CustomerCenterConfigData$HelpPath$OpenMethod(..);
        CustomerCenterConfigData$HelpPath$OpenMethod.$values();
        $VALUES = CustomerCenterConfigData$HelpPath$OpenMethod.$values(..);
        new CustomerCenterConfigData$HelpPath$OpenMethod$Companion(0);
        Companion = new CustomerCenterConfigData$HelpPath$OpenMethod$Companion(..);
        a.a(LazyThreadSafetyMode.e, CustomerCenterConfigData$HelpPath$OpenMethod$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private CustomerCenterConfigData$HelpPath$OpenMethod(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return CustomerCenterConfigData$HelpPath$OpenMethod.$cachedSerializer$delegate;
    }

    public static CustomerCenterConfigData$HelpPath$OpenMethod valueOf(String p0) {
        Enum.valueOf(CustomerCenterConfigData$HelpPath$OpenMethod.class, p0);
        return Enum.valueOf(..);
    }

    public static CustomerCenterConfigData$HelpPath$OpenMethod[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$OpenMethod$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$OpenMethod$Companion {
    private CustomerCenterConfigData$HelpPath$OpenMethod$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$HelpPath$OpenMethod$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$HelpPath$OpenMethod$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        CustomerCenterConfigData$HelpPath$OpenMethod.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        CustomerCenterConfigData$HelpPath$OpenMethod$Companion.get$cachedSerializer();
        return CustomerCenterConfigData$HelpPath$OpenMethod$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$OpenMethod$Companion$1
// ============================================================
package com.revenuecat.purchases.customercenter;

final class CustomerCenterConfigData$HelpPath$OpenMethod$Companion$1 extends Lambda {
    public static final CustomerCenterConfigData$HelpPath$OpenMethod$Companion$1 INSTANCE;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$OpenMethod$Companion$1();
        INSTANCE = new CustomerCenterConfigData$HelpPath$OpenMethod$Companion$1(..);
        return;
    }

    public CustomerCenterConfigData$HelpPath$OpenMethod$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterConfigData$HelpPath$OpenMethod$Companion$1.invoke();
        return CustomerCenterConfigData$HelpPath$OpenMethod$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        CustomerCenterConfigData$HelpPath$OpenMethod.values();
        Object.getClass();
        new wm1("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.HelpPath.OpenMethod", CustomerCenterConfigData$HelpPath$OpenMethod.values(..));
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail
// ============================================================
package com.revenuecat.purchases.customercenter;

public abstract class CustomerCenterConfigData$HelpPath$PathDetail {
    private static final y63 $cachedSerializer$delegate;
    public static final CustomerCenterConfigData$HelpPath$PathDetail$Companion Companion;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$PathDetail$Companion(0);
        Companion = new CustomerCenterConfigData$HelpPath$PathDetail$Companion(..);
        a.a(LazyThreadSafetyMode.e, CustomerCenterConfigData$HelpPath$PathDetail$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private CustomerCenterConfigData$HelpPath$PathDetail() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail(int p0, ih5 p1) {
        new Object();
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$HelpPath$PathDetail();
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return CustomerCenterConfigData$HelpPath$PathDetail.$cachedSerializer$delegate;
    }

    public static final void write$Self(CustomerCenterConfigData$HelpPath$PathDetail p0, lp0 p1, SerialDescriptor p2) {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$Companion {
    private CustomerCenterConfigData$HelpPath$PathDetail$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$HelpPath$PathDetail$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        CustomerCenterConfigData$HelpPath$PathDetail.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        CustomerCenterConfigData$HelpPath$PathDetail$Companion.get$cachedSerializer();
        return CustomerCenterConfigData$HelpPath$PathDetail$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$Companion$1
// ============================================================
package com.revenuecat.purchases.customercenter;

final class CustomerCenterConfigData$HelpPath$PathDetail$Companion$1 extends Lambda {
    public static final CustomerCenterConfigData$HelpPath$PathDetail$Companion$1 INSTANCE;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$PathDetail$Companion$1();
        INSTANCE = new CustomerCenterConfigData$HelpPath$PathDetail$Companion$1(..);
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterConfigData$HelpPath$PathDetail$Companion$1.invoke();
        return CustomerCenterConfigData$HelpPath$PathDetail$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        f35.a.getOrCreateKotlinClass(CustomerCenterConfigData$HelpPath$PathDetail.class);
        f35.a.getOrCreateKotlinClass(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey.class);
        f35.a.getOrCreateKotlinClass(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.class);
        new ke5("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.HelpPath.PathDetail", g35.getOrCreateKotlinClass(..), 2, 2, 0);
        return new ke5(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey extends CustomerCenterConfigData$HelpPath$PathDetail {
    private static final KSerializer[] $childSerializers;
    public static final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Companion Companion;
    private final List options;
    private final String title;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Companion(0);
        Companion = new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Companion(..);
        new ep(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.INSTANCE, 0);
        $childSerializers = 2;
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey(int p0, String p1, List p2, ih5 p3) {
        if (if-ne(3, v0)) goto L_d;
        new CustomerCenterConfigData$HelpPath$PathDetail(p0, p3);
        title = p1;
        options = p2;
        return;
      L_d:
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.getDescriptor();
        de4.H(p0, 3, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.getDescriptor(..));
        throw 0;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey(String p0, List p1) {
        p0.getClass();
        p1.getClass();
        new CustomerCenterConfigData$HelpPath$PathDetail(0);
        title = p0;
        options = p1;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey.$childSerializers;
    }

    public static CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey copy$default(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey p0, String p1, List p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(title, options);
        return CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey p0, lp0 p1, SerialDescriptor p2) {
        CustomerCenterConfigData$HelpPath$PathDetail.write$Self(p0, p1, p2);
        p1.U(p2, 0, title);
        p1.V(p2, 1, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey.$childSerializers, options);
        return;
    }

    public final String component1() {
        return title;
    }

    public final List component2() {
        return options;
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey copy(String p0, List p1) {
        p0.getClass();
        p1.getClass();
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey(p0, p1);
        return new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey(..);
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
        Intrinsics.c(options, options);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final List getOptions() {
        return options;
    }

    public final String getTitle() {
        return title;
    }

    public int hashCode() {
        title.hashCode();
        options.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("FeedbackSurvey(title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", options=");
        db0.q(new StringBuilder(..), options, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer {
    public static final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer();
        INSTANCE = new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.HelpPath.PathDetail.FeedbackSurvey", new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("title", 0);
        PluginGeneratedSerialDescriptor.j("options", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey.access$get$childSerializers$cp();
        return 2;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.getDescriptor(..));
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey.access$get$childSerializers$cp();
      L_16:
        if (if-eqz(1)) goto L_3d;
        Decoder.a(..).u(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_3b;
        if (if-eqz(kp0.u(..))) goto L_34;
        if (if-ne(kp0.u(..), 1)) goto L_30;
        Decoder.a(..).c0(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.getDescriptor(..), 1, kp0.u(..), 0);
      L_30:
        l61.f(kp0.u(..));
        return 0;
      L_34:
        Decoder.a(..).r(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.getDescriptor(..), 0);
      L_3b:
      L_3d:
        Decoder.a(..).b(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.getDescriptor(..));
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey(0, kp0.r(..), kp0.c0(..), 0);
        return new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.deserialize(p0);
        return CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.getDescriptor(..));
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Companion {
    private CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option {
    public static final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$Companion Companion;
    private final String id;
    private final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer promotionalOffer;
    private final String title;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$Companion(0);
        Companion = new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$Companion(..);
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option(int p0, String p1, String p2, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p3, ih5 p4) {
        if (if-ne(3, p4)) goto L_17;
        new Object();
        id = p1;
        title = p2;
        if (if-nez(p0)) goto L_14;
        promotionalOffer = 0;
        return;
      L_14:
        promotionalOffer = p3;
        return;
      L_17:
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor();
        de4.H(p0, 3, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor(..));
        throw 0;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option(String p0, String p1, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        id = p0;
        title = p1;
        promotionalOffer = p2;
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option(String p0, String p1, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option(p0, p1, 0);
        return;
    }

    public static CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option copy$default(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option p0, String p1, String p2, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(id, title, promotionalOffer);
        return CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option.copy(..);
    }

    public static void getPromotionalOffer$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, id);
        p1.U(p2, 1, title);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_13;
      L_13:
        if (if-eqz(promotionalOffer)) goto L_1f;
      L_17:
        p1.A(p2, 2, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.INSTANCE, promotionalOffer);
      L_1f:
        return;
    }

    public final String component1() {
        return id;
    }

    public final String component2() {
        return title;
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer component3() {
        return promotionalOffer;
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option copy(String p0, String p1, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p2) {
        p0.getClass();
        p1.getClass();
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option(p0, p1, p2);
        return new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option(..);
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
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(promotionalOffer, promotionalOffer);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getId() {
        return id;
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer getPromotionalOffer() {
        return promotionalOffer;
    }

    public final String getTitle() {
        return title;
    }

    public int hashCode() {
        id.hashCode();
        xp5.f(String.hashCode(..), title, 31);
        if (if-nez(promotionalOffer)) goto L_15;
      L_15:
        0.hashCode();
      L_19:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("Option(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", promotionalOffer=");
        new StringBuilder(..).append(promotionalOffer);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer {
    public static final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer();
        INSTANCE = new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.HelpPath.PathDetail.FeedbackSurvey.Option", new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("title", 0);
        PluginGeneratedSerialDescriptor.j("promotional_offer", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.INSTANCE);
        return 3;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_43;
        Decoder.a(..).u(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_41;
        if (if-eqz(kp0.u(..))) goto L_3a;
        if (if-eq(kp0.u(..), 1)) goto L_33;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        Decoder.a(..).a0(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor(..), 2, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.INSTANCE, 0);
      L_2f:
        l61.f(kp0.a0(..));
        return 0;
      L_33:
        Decoder.a(..).r(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor(..), 1);
      L_3a:
        Decoder.a(..).r(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor(..), 0);
      L_41:
      L_43:
        Decoder.a(..).b(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor(..));
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option(0, kp0.r(..), kp0.r(..), kp0.a0(..), 0);
        return new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.deserialize(p0);
        return CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor(..));
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$Companion {
    private CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer extends CustomerCenterConfigData$HelpPath$PathDetail {
    private static final KSerializer[] $childSerializers;
    public static final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$Companion Companion;
    private final String androidOfferId;
    private final Map crossProductPromotions;
    private final boolean eligible;
    private final Map productMapping;
    private final String subtitle;
    private final String title;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$Companion(0);
        Companion = new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$Companion(..);
        new kb2(bw5.a, bw5.a, 1);
        new kb2(bw5.a, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.INSTANCE, 1);
        $childSerializers = 6;
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer(int p0, String p1, boolean p2, String p3, String p4, Map p5, Map p6, ih5 p7) {
        if (if-ne(31, v0)) goto L_21;
        new CustomerCenterConfigData$HelpPath$PathDetail(p0, p7);
        androidOfferId = p1;
        eligible = p2;
        title = p3;
        subtitle = p4;
        productMapping = p5;
        if (if-nez(p0)) goto L_1e;
        c.c();
        crossProductPromotions = c.c(..);
        return;
      L_1e:
        crossProductPromotions = p6;
        return;
      L_21:
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor();
        de4.H(c.c(..), 31, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..));
        throw 0;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer(String p0, boolean p1, String p2, String p3, Map p4) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        c.c();
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer(p0, p1, p2, p3, p4, c.c(..));
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer(String p0, boolean p1, String p2, String p3, Map p4, Map p5) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new CustomerCenterConfigData$HelpPath$PathDetail(0);
        androidOfferId = p0;
        eligible = p1;
        title = p2;
        subtitle = p3;
        productMapping = p4;
        crossProductPromotions = p5;
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer(String p0, boolean p1, String p2, String p3, Map p4, Map p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p6)) goto L_8;
        c.c();
      L_8:
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer(p0, p1, p2, p3, p4, c.c(..));
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.$childSerializers;
    }

    public static CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer copy$default(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p0, String p1, boolean p2, String p3, String p4, Map p5, int p6, Object p7) {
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
        p0.copy(androidOfferId, eligible, title, subtitle, productMapping);
        return CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.copy(..);
    }

    public static CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer copy$default(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p0, String p1, boolean p2, String p3, String p4, Map p5, Map p6, int p7, Object p8) {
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
        p0.copy(androidOfferId, eligible, title, subtitle, productMapping, crossProductPromotions);
        return CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.copy(..);
    }

    public static void getAndroidOfferId$annotations() {
        return;
    }

    public static void getCrossProductPromotions$annotations() {
        return;
    }

    public static void getProductMapping$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p0, lp0 p1, SerialDescriptor p2) {
        CustomerCenterConfigData$HelpPath$PathDetail.write$Self(p0, p1, p2);
        p1.U(p2, 0, androidOfferId);
        p1.T(p2, 1, eligible);
        p1.U(p2, 2, title);
        p1.U(p2, 3, subtitle);
        p1.V(p2, 4, subtitle, productMapping);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2e;
      L_2e:
        c.c();
        Intrinsics.c(crossProductPromotions, c.c(..));
        if (if-nez(Intrinsics.c(..))) goto L_44;
      L_3a:
        p1.V(p2, 5, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.$childSerializers, crossProductPromotions);
      L_44:
        return;
    }

    public final String component1() {
        return androidOfferId;
    }

    public final boolean component2() {
        return eligible;
    }

    public final String component3() {
        return title;
    }

    public final String component4() {
        return subtitle;
    }

    public final Map component5() {
        return productMapping;
    }

    public final Map component6() {
        return crossProductPromotions;
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer copy(String p0, boolean p1, String p2, String p3, Map p4) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        c.c();
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.copy(p0, p1, p2, p3, p4, c.c(..));
        return CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.copy(..);
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer copy(String p0, boolean p1, String p2, String p3, Map p4, Map p5) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer(p0, p1, p2, p3, p4, p5);
        return new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(androidOfferId, androidOfferId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(eligible, eligible)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(subtitle, subtitle);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(productMapping, productMapping);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(crossProductPromotions, crossProductPromotions);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        return 1;
    }

    public final String getAndroidOfferId() {
        return androidOfferId;
    }

    public final Map getCrossProductPromotions() {
        return crossProductPromotions;
    }

    public final boolean getEligible() {
        return eligible;
    }

    public final Map getProductMapping() {
        return productMapping;
    }

    public final String getSubtitle() {
        return subtitle;
    }

    public final String getTitle() {
        return title;
    }

    public int hashCode() {
        androidOfferId.hashCode();
        xp5.e(String.hashCode(..), 31, eligible);
        xp5.f(xp5.e(..), title, 31);
        xp5.f(xp5.f(..), subtitle, 31);
        xp5.h(productMapping, xp5.f(..), 31);
        crossProductPromotions.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PromotionalOffer(androidOfferId=");
        new StringBuilder(..).append(androidOfferId);
        new StringBuilder(..).append(", eligible=");
        new StringBuilder(..).append(eligible);
        new StringBuilder(..).append(", title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", subtitle=");
        new StringBuilder(..).append(subtitle);
        new StringBuilder(..).append(", productMapping=");
        new StringBuilder(..).append(productMapping);
        new StringBuilder(..).append(", crossProductPromotions=");
        xp5.o(new StringBuilder(..), crossProductPromotions, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer {
    public static final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer();
        INSTANCE = new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer", new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer(..), 6);
        PluginGeneratedSerialDescriptor.j("android_offer_id", 0);
        PluginGeneratedSerialDescriptor.j("eligible", 0);
        PluginGeneratedSerialDescriptor.j("title", 0);
        PluginGeneratedSerialDescriptor.j("subtitle", 0);
        PluginGeneratedSerialDescriptor.j("product_mapping", 0);
        PluginGeneratedSerialDescriptor.j("cross_product_promotions", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.access$get$childSerializers$cp();
        return 6;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..));
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.access$get$childSerializers$cp();
      L_1a:
        if (if-eqz(1)) goto L_65;
        Decoder.a(..).u(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).c0(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..), 5, v13, 0);
        Decoder.a(..).c0(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..), 4, v13, 0);
        Decoder.a(..).r(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..), 3);
        Decoder.a(..).r(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..), 2);
        Decoder.a(..).W(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..), 0);
      L_65:
        Decoder.a(..).b(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..));
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer(0, kp0.r(..), kp0.W(..), kp0.r(..), kp0.r(..), kp0.c0(..), kp0.c0(..), 0);
        return new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.deserialize(p0);
        return CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..));
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$Companion {
    private CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion {
    public static final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$Companion Companion;
    private final String storeOfferIdentifier;
    private final String targetProductId;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$Companion(0);
        Companion = new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$Companion(..);
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion(int p0, String p1, String p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        storeOfferIdentifier = p1;
        targetProductId = p2;
        return;
      L_d:
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.getDescriptor();
        de4.H(p0, 3, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.getDescriptor(..));
        throw 0;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        storeOfferIdentifier = p0;
        targetProductId = p1;
        return;
    }

    public static void getStoreOfferIdentifier$annotations() {
        return;
    }

    public static void getTargetProductId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, storeOfferIdentifier);
        p1.U(p2, 1, targetProductId);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(storeOfferIdentifier, storeOfferIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(targetProductId, targetProductId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getStoreOfferIdentifier() {
        return storeOfferIdentifier;
    }

    public final String getTargetProductId() {
        return targetProductId;
    }

    public int hashCode() {
        storeOfferIdentifier.hashCode();
        targetProductId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CrossProductPromotion(storeOfferIdentifier=");
        new StringBuilder(..).append(storeOfferIdentifier);
        new StringBuilder(..).append(", targetProductId=");
        sx2.r(new StringBuilder(..), targetProductId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer {
    public static final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer();
        INSTANCE = new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer.CrossProductPromotion", new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("store_offer_identifier", 0);
        PluginGeneratedSerialDescriptor.j("target_product_id", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_33;
        Decoder.a(..).u(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_31;
        if (if-eqz(kp0.u(..))) goto L_2a;
        if (if-ne(kp0.u(..), 1)) goto L_26;
        Decoder.a(..).r(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.getDescriptor(..), 1);
      L_26:
        l61.f(kp0.u(..));
        return 0;
      L_2a:
        Decoder.a(..).r(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.getDescriptor(..), 0);
      L_31:
      L_33:
        Decoder.a(..).b(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.getDescriptor(..));
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion(0, kp0.r(..), kp0.r(..), 0);
        return new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.deserialize(p0);
        return CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.getDescriptor(..));
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$Companion {
    private CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathType
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathType extends Enum {
    private static final CustomerCenterConfigData$HelpPath$PathType[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final CustomerCenterConfigData$HelpPath$PathType CANCEL;
    public static final CustomerCenterConfigData$HelpPath$PathType CHANGE_PLANS;
    public static final CustomerCenterConfigData$HelpPath$PathType CUSTOM_ACTION;
    public static final CustomerCenterConfigData$HelpPath$PathType CUSTOM_URL;
    public static final CustomerCenterConfigData$HelpPath$PathType$Companion Companion;
    public static final CustomerCenterConfigData$HelpPath$PathType MISSING_PURCHASE;
    public static final CustomerCenterConfigData$HelpPath$PathType REFUND_REQUEST;
    public static final CustomerCenterConfigData$HelpPath$PathType UNKNOWN;

    private static final CustomerCenterConfigData$HelpPath$PathType[] $values() {
        return v0;
    }

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$PathType("MISSING_PURCHASE", 0);
        MISSING_PURCHASE = new CustomerCenterConfigData$HelpPath$PathType(..);
        new CustomerCenterConfigData$HelpPath$PathType("REFUND_REQUEST", 1);
        REFUND_REQUEST = new CustomerCenterConfigData$HelpPath$PathType(..);
        new CustomerCenterConfigData$HelpPath$PathType("CHANGE_PLANS", 2);
        CHANGE_PLANS = new CustomerCenterConfigData$HelpPath$PathType(..);
        new CustomerCenterConfigData$HelpPath$PathType("CANCEL", 3);
        CANCEL = new CustomerCenterConfigData$HelpPath$PathType(..);
        new CustomerCenterConfigData$HelpPath$PathType("CUSTOM_URL", 4);
        CUSTOM_URL = new CustomerCenterConfigData$HelpPath$PathType(..);
        new CustomerCenterConfigData$HelpPath$PathType("CUSTOM_ACTION", 5);
        CUSTOM_ACTION = new CustomerCenterConfigData$HelpPath$PathType(..);
        new CustomerCenterConfigData$HelpPath$PathType("UNKNOWN", 6);
        UNKNOWN = new CustomerCenterConfigData$HelpPath$PathType(..);
        CustomerCenterConfigData$HelpPath$PathType.$values();
        $VALUES = CustomerCenterConfigData$HelpPath$PathType.$values(..);
        new CustomerCenterConfigData$HelpPath$PathType$Companion(0);
        Companion = new CustomerCenterConfigData$HelpPath$PathType$Companion(..);
        a.a(LazyThreadSafetyMode.e, CustomerCenterConfigData$HelpPath$PathType$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private CustomerCenterConfigData$HelpPath$PathType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return CustomerCenterConfigData$HelpPath$PathType.$cachedSerializer$delegate;
    }

    public static CustomerCenterConfigData$HelpPath$PathType valueOf(String p0) {
        Enum.valueOf(CustomerCenterConfigData$HelpPath$PathType.class, p0);
        return Enum.valueOf(..);
    }

    public static CustomerCenterConfigData$HelpPath$PathType[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathType$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$HelpPath$PathType$Companion {
    private CustomerCenterConfigData$HelpPath$PathType$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathType$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$HelpPath$PathType$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        CustomerCenterConfigData$HelpPath$PathType.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        CustomerCenterConfigData$HelpPath$PathType$Companion.get$cachedSerializer();
        return CustomerCenterConfigData$HelpPath$PathType$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$HelpPath$PathType$Companion$1
// ============================================================
package com.revenuecat.purchases.customercenter;

final class CustomerCenterConfigData$HelpPath$PathType$Companion$1 extends Lambda {
    public static final CustomerCenterConfigData$HelpPath$PathType$Companion$1 INSTANCE;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath$PathType$Companion$1();
        INSTANCE = new CustomerCenterConfigData$HelpPath$PathType$Companion$1(..);
        return;
    }

    public CustomerCenterConfigData$HelpPath$PathType$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterConfigData$HelpPath$PathType$Companion$1.invoke();
        return CustomerCenterConfigData$HelpPath$PathType$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        CustomerCenterConfigData$HelpPath$PathType.values();
        Object.getClass();
        new wm1("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.HelpPath.PathType", CustomerCenterConfigData$HelpPath$PathType.values(..));
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Localization
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Localization {
    private static final KSerializer[] $childSerializers;
    public static final CustomerCenterConfigData$Localization$Companion Companion;
    private final String locale;
    private final Map localizedStrings;

    static <clinit>() {
        new CustomerCenterConfigData$Localization$Companion(0);
        Companion = new CustomerCenterConfigData$Localization$Companion(..);
        new kb2(bw5.a, bw5.a, 1);
        $childSerializers = 2;
        return;
    }

    public CustomerCenterConfigData$Localization(int p0, String p1, Map p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        locale = p1;
        localizedStrings = p2;
        return;
      L_d:
        CustomerCenterConfigData$Localization$$serializer.getDescriptor();
        de4.H(p0, 3, CustomerCenterConfigData$Localization$$serializer.getDescriptor(..));
        throw 0;
    }

    public CustomerCenterConfigData$Localization(String p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        locale = p0;
        localizedStrings = p1;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return CustomerCenterConfigData$Localization.$childSerializers;
    }

    public static CustomerCenterConfigData$Localization copy$default(CustomerCenterConfigData$Localization p0, String p1, Map p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(locale, localizedStrings);
        return CustomerCenterConfigData$Localization.copy(..);
    }

    public static void getLocalizedStrings$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$Localization p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, locale);
        p1.V(p2, 1, CustomerCenterConfigData$Localization.$childSerializers, localizedStrings);
        return;
    }

    public final String commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString p0) {
        p0.getClass();
        p0.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        localizedStrings.get(String.toLowerCase(..));
        if (if-nez(Map.get(..))) goto L_1e;
        p0.getDefaultValue();
      L_1e:
        return CustomerCenterConfigData$Localization$CommonLocalizedString.getDefaultValue(..);
    }

    public final String component1() {
        return locale;
    }

    public final Map component2() {
        return localizedStrings;
    }

    public final CustomerCenterConfigData$Localization copy(String p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new CustomerCenterConfigData$Localization(p0, p1);
        return new CustomerCenterConfigData$Localization(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(locale, locale);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(localizedStrings, localizedStrings);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getLocale() {
        return locale;
    }

    public final Map getLocalizedStrings() {
        return localizedStrings;
    }

    public int hashCode() {
        locale.hashCode();
        localizedStrings.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Localization(locale=");
        new StringBuilder(..).append(locale);
        new StringBuilder(..).append(", localizedStrings=");
        xp5.o(new StringBuilder(..), localizedStrings, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Localization$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Localization$$serializer {
    public static final CustomerCenterConfigData$Localization$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$Localization$$serializer();
        INSTANCE = new CustomerCenterConfigData$Localization$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Localization", new CustomerCenterConfigData$Localization$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("locale", 0);
        PluginGeneratedSerialDescriptor.j("localized_strings", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$Localization$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        CustomerCenterConfigData$Localization.access$get$childSerializers$cp();
        return 2;
    }

    public CustomerCenterConfigData$Localization deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$Localization$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Localization$$serializer.getDescriptor(..));
        CustomerCenterConfigData$Localization.access$get$childSerializers$cp();
      L_16:
        if (if-eqz(1)) goto L_3d;
        Decoder.a(..).u(CustomerCenterConfigData$Localization$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_3b;
        if (if-eqz(kp0.u(..))) goto L_34;
        if (if-ne(kp0.u(..), 1)) goto L_30;
        Decoder.a(..).c0(CustomerCenterConfigData$Localization$$serializer.getDescriptor(..), 1, kp0.u(..), 0);
      L_30:
        l61.f(kp0.u(..));
        return 0;
      L_34:
        Decoder.a(..).r(CustomerCenterConfigData$Localization$$serializer.getDescriptor(..), 0);
      L_3b:
      L_3d:
        Decoder.a(..).b(CustomerCenterConfigData$Localization$$serializer.getDescriptor(..));
        new CustomerCenterConfigData$Localization(0, kp0.r(..), kp0.c0(..), 0);
        return new CustomerCenterConfigData$Localization(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$Localization$$serializer.deserialize(p0);
        return CustomerCenterConfigData$Localization$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$Localization$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$Localization p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$Localization$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Localization$$serializer.getDescriptor(..));
        CustomerCenterConfigData$Localization.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$Localization$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$Localization$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$Localization$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Localization$CommonLocalizedString
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Localization$CommonLocalizedString extends Enum {
    private static final CustomerCenterConfigData$Localization$CommonLocalizedString[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString ACTIVE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString AMAZON_STORE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString AMAZON_SUBSCRIPTION_MANAGE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString APPLE_SUBSCRIPTION_MANAGE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString APP_STORE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString BADGE_CANCELLED;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString BADGE_FREE_TRIAL;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString BADGE_FREE_TRIAL_CANCELLED;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString BADGE_LIFETIME;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString BILLING_CYCLE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString BUY_SUBSCRIPTION;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString CANCEL;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString CARD_STORE_PROMOTIONAL;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString CHARACTERS_REMAINING;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString CHECK_PAST_PURCHASES;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString CONTACT_SUPPORT;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString CURRENT_PRICE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString$Companion Companion;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString DEFAULT_BODY;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString DEFAULT_SUBJECT;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString DESCRIPTION;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString DISCOUNTED_RECURRING_PAYMENT_THEN_PRICE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString DISCOUNTED_RECURRING_THEN_PRICE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString DISMISS;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString DONE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString EMAIL;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString ENTER_EMAIL;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString EXPIRED;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString EXPIRES;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString FREE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString FREE_TRIAL_DISCOUNTED_RECURRING_PAYMENT_THEN_PRICE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString FREE_TRIAL_DISCOUNTED_THEN_PRICE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString FREE_TRIAL_SINGLE_PAYMENT_THEN_PRICE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString FREE_TRIAL_THEN_PRICE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString GALAXY_STORE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString GOING_TO_CHECK_PURCHASES;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString GOOGLE_PLAY_STORE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString GOOGLE_SUBSCRIPTION_MANAGE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString INVALID_EMAIL_ERROR;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString LAST_CHARGE_WAS;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString MAC_APP_STORE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString MANAGE_SUBSCRIPTION;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString NEVER;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString NEXT_BILLING_DATE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString NEXT_BILLING_DATE_ON;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString NO_SUBSCRIPTIONS_FOUND;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString NO_THANKS;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString NO_VIRTUAL_CURRENCY_BALANCES_FOUND;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString PLATFORM_MISMATCH;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString PLEASE_CONTACT_SUPPORT;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString PURCHASES_NOT_FOUND;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString PURCHASES_NOT_RECOVERED;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString PURCHASES_RECOVERED;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString PURCHASES_RECOVERED_EXPLANATION;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString PURCHASES_RESTORING;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString PURCHASE_INFO_EXPIRED_ON_DATE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString PURCHASE_INFO_EXPIRES_ON_DATE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString REFUND_CANCELED;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString REFUND_ERROR_GENERIC;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString REFUND_GRANTED;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString REFUND_STATUS;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString RENEWS_ON_DATE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString RENEWS_ON_DATE_FOR_PRICE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString RESTORE_PURCHASES;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString RESUBSCRIBE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString SEE_ALL_VIRTUAL_CURRENCIES;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString SENT;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString SINGLE_PAYMENT_THEN_PRICE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString SUBMIT_TICKET;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString SUB_EARLIEST_EXPIRATION;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString SUB_EARLIEST_RENEWAL;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString SUB_EXPIRED;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString SUPPORT_TICKET_CREATE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString SUPPORT_TICKET_FAILED;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString TEST_STORE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString TRY_CHECK_RESTORE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString TYPE_ONE_TIME_PURCHASE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString TYPE_SUBSCRIPTION;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString UNKNOWN_STORE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString UPDATE_WARNING_DESCRIPTION;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString UPDATE_WARNING_IGNORE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString UPDATE_WARNING_TITLE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString UPDATE_WARNING_UPDATE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString VIRTUAL_CURRENCY_BALANCES_SCREEN_HEADER;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString WEB_STORE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString WEB_SUBSCRIPTION_MANAGE;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString YOU_HAVE_LIFETIME;
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString YOU_HAVE_PROMO;

    private static final CustomerCenterConfigData$Localization$CommonLocalizedString[] $values() {
        return v0;
    }

    static <clinit>() {
        new CustomerCenterConfigData$Localization$CommonLocalizedString("NO_THANKS", 0);
        NO_THANKS = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("NO_SUBSCRIPTIONS_FOUND", 1);
        NO_SUBSCRIPTIONS_FOUND = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("TRY_CHECK_RESTORE", 2);
        TRY_CHECK_RESTORE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("RESTORE_PURCHASES", 3);
        RESTORE_PURCHASES = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("CANCEL", 4);
        CANCEL = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("BILLING_CYCLE", 5);
        BILLING_CYCLE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("CURRENT_PRICE", 6);
        CURRENT_PRICE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("EXPIRED", 7);
        EXPIRED = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("EXPIRES", 8);
        EXPIRES = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("NEXT_BILLING_DATE", 9);
        NEXT_BILLING_DATE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("REFUND_CANCELED", 10);
        REFUND_CANCELED = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("REFUND_ERROR_GENERIC", 11);
        REFUND_ERROR_GENERIC = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("REFUND_GRANTED", 12);
        REFUND_GRANTED = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("REFUND_STATUS", 13);
        REFUND_STATUS = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("SUB_EARLIEST_EXPIRATION", 14);
        SUB_EARLIEST_EXPIRATION = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("SUB_EARLIEST_RENEWAL", 15);
        SUB_EARLIEST_RENEWAL = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("SUB_EXPIRED", 16);
        SUB_EXPIRED = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("CONTACT_SUPPORT", 17);
        CONTACT_SUPPORT = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("DEFAULT_BODY", 18);
        DEFAULT_BODY = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("DEFAULT_SUBJECT", 19);
        DEFAULT_SUBJECT = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("DISMISS", 20);
        DISMISS = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("UPDATE_WARNING_TITLE", 21);
        UPDATE_WARNING_TITLE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("UPDATE_WARNING_DESCRIPTION", 22);
        UPDATE_WARNING_DESCRIPTION = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("UPDATE_WARNING_UPDATE", 23);
        UPDATE_WARNING_UPDATE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("UPDATE_WARNING_IGNORE", 24);
        UPDATE_WARNING_IGNORE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("PLEASE_CONTACT_SUPPORT", 25);
        PLEASE_CONTACT_SUPPORT = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("APPLE_SUBSCRIPTION_MANAGE", 26);
        APPLE_SUBSCRIPTION_MANAGE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("GOOGLE_SUBSCRIPTION_MANAGE", 27);
        GOOGLE_SUBSCRIPTION_MANAGE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("AMAZON_SUBSCRIPTION_MANAGE", 28);
        AMAZON_SUBSCRIPTION_MANAGE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("PLATFORM_MISMATCH", 29);
        PLATFORM_MISMATCH = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("GOING_TO_CHECK_PURCHASES", 30);
        GOING_TO_CHECK_PURCHASES = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("CHECK_PAST_PURCHASES", 31);
        CHECK_PAST_PURCHASES = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("PURCHASES_RECOVERED", 32);
        PURCHASES_RECOVERED = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("PURCHASES_RECOVERED_EXPLANATION", 33);
        PURCHASES_RECOVERED_EXPLANATION = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("PURCHASES_NOT_RECOVERED", 34);
        PURCHASES_NOT_RECOVERED = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("PURCHASES_NOT_FOUND", 35);
        PURCHASES_NOT_FOUND = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("PURCHASES_RESTORING", 36);
        PURCHASES_RESTORING = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("MANAGE_SUBSCRIPTION", 37);
        MANAGE_SUBSCRIPTION = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("YOU_HAVE_PROMO", 38);
        YOU_HAVE_PROMO = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("YOU_HAVE_LIFETIME", 39);
        YOU_HAVE_LIFETIME = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("WEB_SUBSCRIPTION_MANAGE", 40);
        WEB_SUBSCRIPTION_MANAGE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("FREE", 41);
        FREE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("NEVER", 42);
        NEVER = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("FREE_TRIAL_THEN_PRICE", 43);
        FREE_TRIAL_THEN_PRICE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("SINGLE_PAYMENT_THEN_PRICE", 44);
        SINGLE_PAYMENT_THEN_PRICE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("DISCOUNTED_RECURRING_THEN_PRICE", 45);
        DISCOUNTED_RECURRING_THEN_PRICE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("FREE_TRIAL_SINGLE_PAYMENT_THEN_PRICE", 46);
        FREE_TRIAL_SINGLE_PAYMENT_THEN_PRICE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("FREE_TRIAL_DISCOUNTED_THEN_PRICE", 47);
        FREE_TRIAL_DISCOUNTED_THEN_PRICE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("DISCOUNTED_RECURRING_PAYMENT_THEN_PRICE", 48);
        DISCOUNTED_RECURRING_PAYMENT_THEN_PRICE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("FREE_TRIAL_DISCOUNTED_RECURRING_PAYMENT_THEN_PRICE", 49);
        FREE_TRIAL_DISCOUNTED_RECURRING_PAYMENT_THEN_PRICE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("DONE", 50);
        DONE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("RENEWS_ON_DATE_FOR_PRICE", 51);
        RENEWS_ON_DATE_FOR_PRICE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("RENEWS_ON_DATE", 52);
        RENEWS_ON_DATE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("PURCHASE_INFO_EXPIRED_ON_DATE", 53);
        PURCHASE_INFO_EXPIRED_ON_DATE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("PURCHASE_INFO_EXPIRES_ON_DATE", 54);
        PURCHASE_INFO_EXPIRES_ON_DATE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("ACTIVE", 55);
        ACTIVE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("BADGE_CANCELLED", 56);
        BADGE_CANCELLED = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("BADGE_FREE_TRIAL", 57);
        BADGE_FREE_TRIAL = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("BADGE_FREE_TRIAL_CANCELLED", 58);
        BADGE_FREE_TRIAL_CANCELLED = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("BADGE_LIFETIME", 59);
        BADGE_LIFETIME = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("APP_STORE", 60);
        APP_STORE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("MAC_APP_STORE", 61);
        MAC_APP_STORE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("GOOGLE_PLAY_STORE", 62);
        GOOGLE_PLAY_STORE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("AMAZON_STORE", 63);
        AMAZON_STORE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("GALAXY_STORE", 64);
        GALAXY_STORE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("WEB_STORE", 65);
        WEB_STORE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("UNKNOWN_STORE", 66);
        UNKNOWN_STORE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("TEST_STORE", 67);
        TEST_STORE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("CARD_STORE_PROMOTIONAL", 68);
        CARD_STORE_PROMOTIONAL = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("RESUBSCRIBE", 69);
        RESUBSCRIBE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("TYPE_SUBSCRIPTION", 70);
        TYPE_SUBSCRIPTION = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("TYPE_ONE_TIME_PURCHASE", 71);
        TYPE_ONE_TIME_PURCHASE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("BUY_SUBSCRIPTION", 72);
        BUY_SUBSCRIPTION = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("LAST_CHARGE_WAS", 73);
        LAST_CHARGE_WAS = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("NEXT_BILLING_DATE_ON", 74);
        NEXT_BILLING_DATE_ON = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("SEE_ALL_VIRTUAL_CURRENCIES", 75);
        SEE_ALL_VIRTUAL_CURRENCIES = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("VIRTUAL_CURRENCY_BALANCES_SCREEN_HEADER", 76);
        VIRTUAL_CURRENCY_BALANCES_SCREEN_HEADER = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("NO_VIRTUAL_CURRENCY_BALANCES_FOUND", 77);
        NO_VIRTUAL_CURRENCY_BALANCES_FOUND = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("SUPPORT_TICKET_CREATE", 78);
        SUPPORT_TICKET_CREATE = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("EMAIL", 79);
        EMAIL = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("ENTER_EMAIL", 80);
        ENTER_EMAIL = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("DESCRIPTION", 81);
        DESCRIPTION = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("SENT", 82);
        SENT = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("SUPPORT_TICKET_FAILED", 83);
        SUPPORT_TICKET_FAILED = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("SUBMIT_TICKET", 84);
        SUBMIT_TICKET = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("INVALID_EMAIL_ERROR", 85);
        INVALID_EMAIL_ERROR = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString("CHARACTERS_REMAINING", 86);
        CHARACTERS_REMAINING = new CustomerCenterConfigData$Localization$CommonLocalizedString(..);
        CustomerCenterConfigData$Localization$CommonLocalizedString.$values();
        $VALUES = CustomerCenterConfigData$Localization$CommonLocalizedString.$values(..);
        new CustomerCenterConfigData$Localization$CommonLocalizedString$Companion(0);
        Companion = new CustomerCenterConfigData$Localization$CommonLocalizedString$Companion(..);
        a.a(LazyThreadSafetyMode.e, CustomerCenterConfigData$Localization$CommonLocalizedString$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private CustomerCenterConfigData$Localization$CommonLocalizedString(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return CustomerCenterConfigData$Localization$CommonLocalizedString.$cachedSerializer$delegate;
    }

    public static CustomerCenterConfigData$Localization$CommonLocalizedString valueOf(String p0) {
        Enum.valueOf(CustomerCenterConfigData$Localization$CommonLocalizedString.class, p0);
        return Enum.valueOf(..);
    }

    public static CustomerCenterConfigData$Localization$CommonLocalizedString[] values() {
        Object.clone();
        return Object.clone(..);
    }

    public final String getDefaultValue() {
        Enum.ordinal();
        ra0.d();
        return 0;
        return "{{ count }} characters";
        return "Please enter a valid email address";
        return "Submit ticket";
        return "Failed to send, please try again.";
        return "Message sent";
        return "Description";
        return "Enter your email";
        return "Email";
        return "Create a support ticket";
        return "It doesn't look like you've purchased any in-app currencies.";
        return "In-App Currencies";
        return "See all in-app currencies";
        return "Next billing date: {{ date }}";
        return "Last charge: {{ price }}";
        return "Buy Subscription";
        return "One time purchase";
        return "Subscription";
        return "Resubscribe";
        return "Via Support";
        return "Test Store";
        return "Unknown";
        return "Web";
        return "Galaxy Store";
        return "Amazon Store";
        return "Google Play Store";
        return "Mac App Store";
        return "App Store";
        return "Lifetime";
        return "Cancelled Trial";
        return "Free Trial";
        return "Cancelled";
        return "Active";
        return "Expires on {{ date }}";
        return "Expired on {{ date }}";
        return "Renews on {{ date }}";
        return "Your next charge is {{ price }} on {{ date }}.";
        return "Done";
        return "Try {{ sub_offer_duration }} for free, then {{ discounted_recurring_payment_price_per_period }} for {{ discounted_recurring_payment_cycles }} periods, and {{ price }} thereafter";
        return "{{ discounted_recurring_payment_price_per_period }} for {{ discounted_recurring_payment_cycles }} periods, then {{ price }}";
        return "Try {{ sub_offer_duration }} for free, then {{ sub_offer_price_2 }} during {{ sub_offer_duration_2 }}, and {{ price }} thereafter";
        return "Try {{ sub_offer_duration }} for free, then {{ sub_offer_duration_2 }} for {{ sub_offer_price_2 }}, and {{ price }} thereafter";
        return "{{ sub_offer_price }} during {{ sub_offer_duration }}, then {{ price }}";
        return "{{ sub_offer_duration }} for {{ sub_offer_price }}, then {{ price }}";
        return "First {{ sub_offer_duration }} free, then {{ price }}";
        return "Never";
        return "Free";
        return "You have an active subscription that was purchased on the web. You can manage your subscription using the button below.";
        return "Your active lifetime subscription";
        return "You've been granted a subscription that doesn't renew";
        return "Manage your subscription";
        return "Restoring...";
        return "No past purchases";
        return "We could not find any purchases with your account. If you think this is an error, please contact support.";
        return "We restored your past purchases and applied them to your account.";
        return "Purchases restored";
        return "Check past purchases";
        return "Let's take a look! We're going to check your account for missing purchases.";
        return "You have an active subscription from the Amazon Appstore. You can manage your subscription in the Amazon Appstore app.";
        return "You have an active subscription from the Google Play Store";
        return "You can manage your subscription by using the App Store app on an Apple device.";
        return "Please contact support to manage your subscription.";
        return "Platform mismatch";
        return "Continue";
        return "Update";
        return "Downloading the latest version of the app may help solve the problem.";
        return "Update available";
        return "Dismiss";
        return "Support Request";
        return "Please describe your issue or question.";
        return "Contact support";
        return "This subscription has expired.";
        return "This is your subscription with the earliest billing date.";
        return "This is your subscription with the earliest expiration date.";
        return "Refund status";
        return "Refund granted successfully!";
        return "An error occurred while processing the refund request. Please try again.";
        return "Refund canceled";
        return "Next billing date";
        return "Expires";
        return "Expired";
        return "Current price";
        return "Billing cycle";
        return "Cancel";
        return "Restore purchases";
        return "We can try checking your Apple account for any previous purchases";
        return "No Subscriptions found";
        return "No, thanks";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Localization$CommonLocalizedString$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Localization$CommonLocalizedString$Companion {
    private CustomerCenterConfigData$Localization$CommonLocalizedString$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$Localization$CommonLocalizedString$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$Localization$CommonLocalizedString$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        CustomerCenterConfigData$Localization$CommonLocalizedString.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        CustomerCenterConfigData$Localization$CommonLocalizedString$Companion.get$cachedSerializer();
        return CustomerCenterConfigData$Localization$CommonLocalizedString$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Localization$CommonLocalizedString$Companion$1
// ============================================================
package com.revenuecat.purchases.customercenter;

final class CustomerCenterConfigData$Localization$CommonLocalizedString$Companion$1 extends Lambda {
    public static final CustomerCenterConfigData$Localization$CommonLocalizedString$Companion$1 INSTANCE;

    static <clinit>() {
        new CustomerCenterConfigData$Localization$CommonLocalizedString$Companion$1();
        INSTANCE = new CustomerCenterConfigData$Localization$CommonLocalizedString$Companion$1(..);
        return;
    }

    public CustomerCenterConfigData$Localization$CommonLocalizedString$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterConfigData$Localization$CommonLocalizedString$Companion$1.invoke();
        return CustomerCenterConfigData$Localization$CommonLocalizedString$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        CustomerCenterConfigData$Localization$CommonLocalizedString.values();
        db7.s("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Localization.CommonLocalizedString", CustomerCenterConfigData$Localization$CommonLocalizedString.values(..), v1, v2);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Localization$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Localization$Companion {
    private CustomerCenterConfigData$Localization$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$Localization$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$Localization$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$Localization$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Localization$VariableName
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Localization$VariableName extends Enum {
    private static final CustomerCenterConfigData$Localization$VariableName[] $VALUES;
    public static final CustomerCenterConfigData$Localization$VariableName$Companion Companion;
    public static final CustomerCenterConfigData$Localization$VariableName DISCOUNTED_RECURRING_PAYMENT_CYCLES;
    public static final CustomerCenterConfigData$Localization$VariableName DISCOUNTED_RECURRING_PAYMENT_PRICE_PER_PERIOD;
    public static final CustomerCenterConfigData$Localization$VariableName PRICE;
    public static final CustomerCenterConfigData$Localization$VariableName SUB_OFFER_DURATION;
    public static final CustomerCenterConfigData$Localization$VariableName SUB_OFFER_DURATION_2;
    public static final CustomerCenterConfigData$Localization$VariableName SUB_OFFER_PRICE;
    public static final CustomerCenterConfigData$Localization$VariableName SUB_OFFER_PRICE_2;
    private static final y63 valueMap$delegate;
    private final String identifier;

    private static final CustomerCenterConfigData$Localization$VariableName[] $values() {
        return v0;
    }

    static <clinit>() {
        new CustomerCenterConfigData$Localization$VariableName("PRICE", 0, "price");
        PRICE = new CustomerCenterConfigData$Localization$VariableName(..);
        new CustomerCenterConfigData$Localization$VariableName("SUB_OFFER_DURATION", 1, "sub_offer_duration");
        SUB_OFFER_DURATION = new CustomerCenterConfigData$Localization$VariableName(..);
        new CustomerCenterConfigData$Localization$VariableName("SUB_OFFER_DURATION_2", 2, "sub_offer_duration_2");
        SUB_OFFER_DURATION_2 = new CustomerCenterConfigData$Localization$VariableName(..);
        new CustomerCenterConfigData$Localization$VariableName("SUB_OFFER_PRICE", 3, "sub_offer_price");
        SUB_OFFER_PRICE = new CustomerCenterConfigData$Localization$VariableName(..);
        new CustomerCenterConfigData$Localization$VariableName("SUB_OFFER_PRICE_2", 4, "sub_offer_price_2");
        SUB_OFFER_PRICE_2 = new CustomerCenterConfigData$Localization$VariableName(..);
        new CustomerCenterConfigData$Localization$VariableName("DISCOUNTED_RECURRING_PAYMENT_PRICE_PER_PERIOD", 5, "discounted_recurring_payment_price_per_period");
        DISCOUNTED_RECURRING_PAYMENT_PRICE_PER_PERIOD = new CustomerCenterConfigData$Localization$VariableName(..);
        new CustomerCenterConfigData$Localization$VariableName("DISCOUNTED_RECURRING_PAYMENT_CYCLES", 6, "discounted_recurring_payment_cycles");
        DISCOUNTED_RECURRING_PAYMENT_CYCLES = new CustomerCenterConfigData$Localization$VariableName(..);
        CustomerCenterConfigData$Localization$VariableName.$values();
        $VALUES = CustomerCenterConfigData$Localization$VariableName.$values(..);
        new CustomerCenterConfigData$Localization$VariableName$Companion(0);
        Companion = new CustomerCenterConfigData$Localization$VariableName$Companion(..);
        a.b(CustomerCenterConfigData$Localization$VariableName$Companion$valueMap$2.INSTANCE);
        valueMap$delegate = a.b(..);
        return;
    }

    private CustomerCenterConfigData$Localization$VariableName(String p0, int p1, String p2) {
        new Enum(p0, p1);
        identifier = p2;
        return;
    }

    public static final y63 access$getValueMap$delegate$cp() {
        return CustomerCenterConfigData$Localization$VariableName.valueMap$delegate;
    }

    public static CustomerCenterConfigData$Localization$VariableName valueOf(String p0) {
        Enum.valueOf(CustomerCenterConfigData$Localization$VariableName.class, p0);
        return Enum.valueOf(..);
    }

    public static CustomerCenterConfigData$Localization$VariableName[] values() {
        Object.clone();
        return Object.clone(..);
    }

    public final String getIdentifier() {
        return identifier;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Localization$VariableName$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Localization$VariableName$Companion {
    private CustomerCenterConfigData$Localization$VariableName$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$Localization$VariableName$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$Localization$VariableName$Companion();
        return;
    }

    private final Map getValueMap() {
        CustomerCenterConfigData$Localization$VariableName.access$getValueMap$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final CustomerCenterConfigData$Localization$VariableName valueOfIdentifier(String p0) {
        p0.getClass();
        CustomerCenterConfigData$Localization$VariableName$Companion.getValueMap();
        Map.get(p0);
        return Map.get(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Localization$VariableName$Companion$valueMap$2
// ============================================================
package com.revenuecat.purchases.customercenter;

final class CustomerCenterConfigData$Localization$VariableName$Companion$valueMap$2 extends Lambda {
    public static final CustomerCenterConfigData$Localization$VariableName$Companion$valueMap$2 INSTANCE;

    static <clinit>() {
        new CustomerCenterConfigData$Localization$VariableName$Companion$valueMap$2();
        INSTANCE = new CustomerCenterConfigData$Localization$VariableName$Companion$valueMap$2(..);
        return;
    }

    public CustomerCenterConfigData$Localization$VariableName$Companion$valueMap$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterConfigData$Localization$VariableName$Companion$valueMap$2.invoke();
        return CustomerCenterConfigData$Localization$VariableName$Companion$valueMap$2.invoke(..);
    }

    public final Map invoke() {
        CustomerCenterConfigData$Localization$VariableName.values();
        um3.a(v0);
        if (if-ge(um3.a(..), 16)) goto L_e;
      L_e:
        new LinkedHashMap(16);
      L_15:
        if (if-ge(0, 16)) goto L_23;
        CustomerCenterConfigData$Localization$VariableName.getIdentifier();
        new LinkedHashMap(..).put(CustomerCenterConfigData$Localization$VariableName.getIdentifier(..), v3);
      L_23:
        return new LinkedHashMap(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Screen
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Screen {
    private static final KSerializer[] $childSerializers;
    public static final CustomerCenterConfigData$Screen$Companion Companion;
    private final CustomerCenterConfigData$ScreenOffering offering;
    private final List paths;
    private final String subtitle;
    private final String title;
    private final CustomerCenterConfigData$Screen$ScreenType type;

    static <clinit>() {
        new CustomerCenterConfigData$Screen$Companion(0);
        Companion = new CustomerCenterConfigData$Screen$Companion(..);
        CustomerCenterConfigData$Screen$ScreenType$Companion.serializer();
        $childSerializers = 5;
        return;
    }

    public CustomerCenterConfigData$Screen(int p0, CustomerCenterConfigData$Screen$ScreenType p1, String p2, String p3, List p4, CustomerCenterConfigData$ScreenOffering p5, ih5 p6) {
        if (if-ne(11, p6)) goto L_23;
        new Object();
        type = p1;
        title = p2;
        if (if-nez(p1)) goto L_15;
        subtitle = 0;
      L_15:
        subtitle = p3;
      L_17:
        paths = p4;
        if (if-nez(p0)) goto L_20;
        offering = 0;
        return;
      L_20:
        offering = p5;
        return;
      L_23:
        CustomerCenterConfigData$Screen$$serializer.getDescriptor();
        de4.H(p0, 11, CustomerCenterConfigData$Screen$$serializer.getDescriptor(..));
        throw 0;
    }

    public CustomerCenterConfigData$Screen(CustomerCenterConfigData$Screen$ScreenType p0, String p1, String p2, List p3, CustomerCenterConfigData$ScreenOffering p4) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        new Object();
        type = p0;
        title = p1;
        subtitle = p2;
        paths = p3;
        offering = p4;
        return;
    }

    public CustomerCenterConfigData$Screen(CustomerCenterConfigData$Screen$ScreenType p0, String p1, String p2, List p3, CustomerCenterConfigData$ScreenOffering p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        new CustomerCenterConfigData$Screen(p0, p1, 0, p3, 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return CustomerCenterConfigData$Screen.$childSerializers;
    }

    public static CustomerCenterConfigData$Screen copy$default(CustomerCenterConfigData$Screen p0, CustomerCenterConfigData$Screen$ScreenType p1, String p2, String p3, List p4, CustomerCenterConfigData$ScreenOffering p5, int p6, Object p7) {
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
        p0.copy(type, title, subtitle, paths, offering);
        return CustomerCenterConfigData$Screen.copy(..);
    }

    public static void getPaths$annotations() {
        return;
    }

    public static void getSubtitle$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$Screen p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, CustomerCenterConfigData$Screen.$childSerializers, type);
        p1.U(p2, 1, title);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_19;
      L_19:
        if (if-eqz(subtitle)) goto L_25;
      L_1d:
        p1.A(p2, 2, EmptyStringToNullSerializer.INSTANCE, subtitle);
      L_25:
        p1.V(p2, 3, HelpPathsSerializer.INSTANCE, paths);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_34;
      L_34:
        if (if-eqz(offering)) goto L_40;
      L_38:
        p1.A(p2, 4, CustomerCenterConfigData$ScreenOffering$$serializer.INSTANCE, offering);
      L_40:
        return;
    }

    public final CustomerCenterConfigData$Screen$ScreenType component1() {
        return type;
    }

    public final String component2() {
        return title;
    }

    public final String component3() {
        return subtitle;
    }

    public final List component4() {
        return paths;
    }

    public final CustomerCenterConfigData$ScreenOffering component5() {
        return offering;
    }

    public final CustomerCenterConfigData$Screen copy(CustomerCenterConfigData$Screen$ScreenType p0, String p1, String p2, List p3, CustomerCenterConfigData$ScreenOffering p4) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        new CustomerCenterConfigData$Screen(p0, p1, p2, p3, p4);
        return new CustomerCenterConfigData$Screen(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(type, type)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(subtitle, subtitle);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(paths, paths);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(offering, offering);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        return 1;
    }

    public final CustomerCenterConfigData$ScreenOffering getOffering() {
        return offering;
    }

    public final List getPaths() {
        return paths;
    }

    public final String getSubtitle() {
        return subtitle;
    }

    public final String getTitle() {
        return title;
    }

    public final CustomerCenterConfigData$Screen$ScreenType getType() {
        return type;
    }

    public int hashCode() {
        type.hashCode();
        xp5.f(Object.hashCode(..), title, 31);
        if (if-nez(subtitle)) goto L_16;
      L_16:
        0.hashCode();
      L_1a:
        xp5.d(xp5.f(..), 31, paths);
        if (if-nez(offering)) goto L_27;
      L_27:
        offering.hashCode();
      L_2b:
        return xp5.d(..);
    }

    public String toString() {
        new StringBuilder("Screen(type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", subtitle=");
        new StringBuilder(..).append(subtitle);
        new StringBuilder(..).append(", paths=");
        new StringBuilder(..).append(paths);
        new StringBuilder(..).append(", offering=");
        new StringBuilder(..).append(offering);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Screen$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Screen$$serializer {
    public static final CustomerCenterConfigData$Screen$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$Screen$$serializer();
        INSTANCE = new CustomerCenterConfigData$Screen$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Screen", new CustomerCenterConfigData$Screen$$serializer(..), 5);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("title", 0);
        PluginGeneratedSerialDescriptor.j("subtitle", 1);
        PluginGeneratedSerialDescriptor.j("paths", 0);
        PluginGeneratedSerialDescriptor.j("offering", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$Screen$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        CustomerCenterConfigData$Screen.access$get$childSerializers$cp();
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(CustomerCenterConfigData$ScreenOffering$$serializer.INSTANCE);
        return 5;
    }

    public CustomerCenterConfigData$Screen deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$Screen$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Screen$$serializer.getDescriptor(..));
        CustomerCenterConfigData$Screen.access$get$childSerializers$cp();
      L_19:
        if (if-eqz(1)) goto L_6e;
        Decoder.a(..).u(CustomerCenterConfigData$Screen$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_6c;
        if (if-eqz(kp0.u(..))) goto L_5e;
        if (if-eq(kp0.u(..), 1)) goto L_57;
        if (if-eq(kp0.u(..), 2)) goto L_4b;
        if (if-eq(kp0.u(..), 3)) goto L_3f;
        if (if-ne(kp0.u(..), 4)) goto L_3b;
        Decoder.a(..).a0(CustomerCenterConfigData$Screen$$serializer.getDescriptor(..), 4, CustomerCenterConfigData$ScreenOffering$$serializer.INSTANCE, 0);
      L_3b:
        l61.f(kp0.a0(..));
        return 0;
      L_3f:
        Decoder.a(..).c0(CustomerCenterConfigData$Screen$$serializer.getDescriptor(..), 4, HelpPathsSerializer.INSTANCE, 0);
      L_4b:
        Decoder.a(..).a0(CustomerCenterConfigData$Screen$$serializer.getDescriptor(..), 4, EmptyStringToNullSerializer.INSTANCE, 0);
      L_57:
        Decoder.a(..).r(CustomerCenterConfigData$Screen$$serializer.getDescriptor(..), 1);
      L_5e:
        Decoder.a(..).c0(CustomerCenterConfigData$Screen$$serializer.getDescriptor(..), 0, kp0.a0(..), 0);
      L_6c:
      L_6e:
        Decoder.a(..).b(CustomerCenterConfigData$Screen$$serializer.getDescriptor(..));
        new CustomerCenterConfigData$Screen(0, kp0.c0(..), kp0.r(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), 0);
        return new CustomerCenterConfigData$Screen(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$Screen$$serializer.deserialize(p0);
        return CustomerCenterConfigData$Screen$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$Screen$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$Screen p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$Screen$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Screen$$serializer.getDescriptor(..));
        CustomerCenterConfigData$Screen.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$Screen$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$Screen$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$Screen$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Screen$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Screen$Companion {
    private CustomerCenterConfigData$Screen$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$Screen$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$Screen$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$Screen$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Screen$ScreenType
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Screen$ScreenType extends Enum {
    private static final CustomerCenterConfigData$Screen$ScreenType[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final CustomerCenterConfigData$Screen$ScreenType$Companion Companion;
    public static final CustomerCenterConfigData$Screen$ScreenType MANAGEMENT;
    public static final CustomerCenterConfigData$Screen$ScreenType NO_ACTIVE;
    public static final CustomerCenterConfigData$Screen$ScreenType UNKNOWN;

    private static final CustomerCenterConfigData$Screen$ScreenType[] $values() {
        return v0;
    }

    static <clinit>() {
        new CustomerCenterConfigData$Screen$ScreenType("MANAGEMENT", 0);
        MANAGEMENT = new CustomerCenterConfigData$Screen$ScreenType(..);
        new CustomerCenterConfigData$Screen$ScreenType("NO_ACTIVE", 1);
        NO_ACTIVE = new CustomerCenterConfigData$Screen$ScreenType(..);
        new CustomerCenterConfigData$Screen$ScreenType("UNKNOWN", 2);
        UNKNOWN = new CustomerCenterConfigData$Screen$ScreenType(..);
        CustomerCenterConfigData$Screen$ScreenType.$values();
        $VALUES = CustomerCenterConfigData$Screen$ScreenType.$values(..);
        new CustomerCenterConfigData$Screen$ScreenType$Companion(0);
        Companion = new CustomerCenterConfigData$Screen$ScreenType$Companion(..);
        a.a(LazyThreadSafetyMode.e, CustomerCenterConfigData$Screen$ScreenType$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private CustomerCenterConfigData$Screen$ScreenType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return CustomerCenterConfigData$Screen$ScreenType.$cachedSerializer$delegate;
    }

    public static CustomerCenterConfigData$Screen$ScreenType valueOf(String p0) {
        Enum.valueOf(CustomerCenterConfigData$Screen$ScreenType.class, p0);
        return Enum.valueOf(..);
    }

    public static CustomerCenterConfigData$Screen$ScreenType[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Screen$ScreenType$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Screen$ScreenType$Companion {
    private CustomerCenterConfigData$Screen$ScreenType$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$Screen$ScreenType$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$Screen$ScreenType$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        CustomerCenterConfigData$Screen$ScreenType.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        CustomerCenterConfigData$Screen$ScreenType$Companion.get$cachedSerializer();
        return CustomerCenterConfigData$Screen$ScreenType$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Screen$ScreenType$Companion$1
// ============================================================
package com.revenuecat.purchases.customercenter;

final class CustomerCenterConfigData$Screen$ScreenType$Companion$1 extends Lambda {
    public static final CustomerCenterConfigData$Screen$ScreenType$Companion$1 INSTANCE;

    static <clinit>() {
        new CustomerCenterConfigData$Screen$ScreenType$Companion$1();
        INSTANCE = new CustomerCenterConfigData$Screen$ScreenType$Companion$1(..);
        return;
    }

    public CustomerCenterConfigData$Screen$ScreenType$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterConfigData$Screen$ScreenType$Companion$1.invoke();
        return CustomerCenterConfigData$Screen$ScreenType$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        CustomerCenterConfigData$Screen$ScreenType.values();
        Object.getClass();
        new wm1("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Screen.ScreenType", CustomerCenterConfigData$Screen$ScreenType.values(..));
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$ScreenOffering
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$ScreenOffering {
    private static final KSerializer[] $childSerializers;
    public static final CustomerCenterConfigData$ScreenOffering$Companion Companion;
    private final String buttonText;
    private final String offeringId;
    private final CustomerCenterConfigData$ScreenOffering$ScreenOfferingType type;

    static <clinit>() {
        new CustomerCenterConfigData$ScreenOffering$Companion(0);
        Companion = new CustomerCenterConfigData$ScreenOffering$Companion(..);
        CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion.serializer();
        $childSerializers = 3;
        return;
    }

    public CustomerCenterConfigData$ScreenOffering(int p0, CustomerCenterConfigData$ScreenOffering$ScreenOfferingType p1, String p2, String p3, ih5 p4) {
        if (if-ne(1, p4)) goto L_1e;
        new Object();
        type = p1;
        if (if-nez(p1)) goto L_12;
        offeringId = 0;
      L_12:
        offeringId = p2;
      L_14:
        if (if-nez(p0)) goto L_1b;
        buttonText = 0;
        return;
      L_1b:
        buttonText = p3;
        return;
      L_1e:
        CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor();
        de4.H(p0, 1, CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor(..));
        throw 0;
    }

    public CustomerCenterConfigData$ScreenOffering(CustomerCenterConfigData$ScreenOffering$ScreenOfferingType p0, String p1, String p2) {
        p0.getClass();
        new Object();
        type = p0;
        offeringId = p1;
        buttonText = p2;
        return;
    }

    public CustomerCenterConfigData$ScreenOffering(CustomerCenterConfigData$ScreenOffering$ScreenOfferingType p0, String p1, String p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_b;
      L_b:
        new CustomerCenterConfigData$ScreenOffering(p0, 0, 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return CustomerCenterConfigData$ScreenOffering.$childSerializers;
    }

    public static CustomerCenterConfigData$ScreenOffering copy$default(CustomerCenterConfigData$ScreenOffering p0, CustomerCenterConfigData$ScreenOffering$ScreenOfferingType p1, String p2, String p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(type, offeringId, buttonText);
        return CustomerCenterConfigData$ScreenOffering.copy(..);
    }

    public static void getButtonText$annotations() {
        return;
    }

    public static void getOfferingId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$ScreenOffering p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, CustomerCenterConfigData$ScreenOffering.$childSerializers, type);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_13;
      L_13:
        if (if-eqz(offeringId)) goto L_1f;
      L_17:
        p1.A(p2, 1, bw5.a, offeringId);
      L_1f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_26;
      L_26:
        if (if-eqz(buttonText)) goto L_32;
      L_2a:
        p1.A(p2, 2, bw5.a, buttonText);
      L_32:
        return;
    }

    public final CustomerCenterConfigData$ScreenOffering$ScreenOfferingType component1() {
        return type;
    }

    public final String component2() {
        return offeringId;
    }

    public final String component3() {
        return buttonText;
    }

    public final CustomerCenterConfigData$ScreenOffering copy(CustomerCenterConfigData$ScreenOffering$ScreenOfferingType p0, String p1, String p2) {
        p0.getClass();
        new CustomerCenterConfigData$ScreenOffering(p0, p1, p2);
        return new CustomerCenterConfigData$ScreenOffering(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(type, type)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(offeringId, offeringId);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(buttonText, buttonText);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final String getButtonText() {
        return buttonText;
    }

    public final String getOfferingId() {
        return offeringId;
    }

    public final CustomerCenterConfigData$ScreenOffering$ScreenOfferingType getType() {
        return type;
    }

    public int hashCode() {
        type.hashCode();
        if (if-nez(offeringId)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        if (if-nez(buttonText)) goto L_1b;
      L_1b:
        buttonText.hashCode();
      L_1f:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ScreenOffering(type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", offeringId=");
        new StringBuilder(..).append(offeringId);
        new StringBuilder(..).append(", buttonText=");
        sx2.r(new StringBuilder(..), buttonText, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$ScreenOffering$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$ScreenOffering$$serializer {
    public static final CustomerCenterConfigData$ScreenOffering$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$ScreenOffering$$serializer();
        INSTANCE = new CustomerCenterConfigData$ScreenOffering$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.ScreenOffering", new CustomerCenterConfigData$ScreenOffering$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("offering_id", 1);
        PluginGeneratedSerialDescriptor.j("button_text", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$ScreenOffering$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        CustomerCenterConfigData$ScreenOffering.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 3;
    }

    public CustomerCenterConfigData$ScreenOffering deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor(..));
        CustomerCenterConfigData$ScreenOffering.access$get$childSerializers$cp();
      L_17:
        if (if-eqz(1)) goto L_53;
        Decoder.a(..).u(CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_51;
        if (if-eqz(kp0.u(..))) goto L_43;
        if (if-eq(kp0.u(..), 1)) goto L_37;
        if (if-ne(kp0.u(..), 2)) goto L_33;
        Decoder.a(..).a0(CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor(..), 2, bw5.a, 0);
      L_33:
        l61.f(kp0.a0(..));
        return 0;
      L_37:
        Decoder.a(..).a0(CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor(..), 1, bw5.a, 0);
      L_43:
        Decoder.a(..).c0(CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor(..), 0, kp0.a0(..), 0);
      L_51:
      L_53:
        Decoder.a(..).b(CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor(..));
        new CustomerCenterConfigData$ScreenOffering(0, kp0.c0(..), kp0.a0(..), kp0.a0(..), 0);
        return new CustomerCenterConfigData$ScreenOffering(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$ScreenOffering$$serializer.deserialize(p0);
        return CustomerCenterConfigData$ScreenOffering$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$ScreenOffering$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$ScreenOffering p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor(..));
        CustomerCenterConfigData$ScreenOffering.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$ScreenOffering$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$ScreenOffering$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$ScreenOffering$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$ScreenOffering$Companion {
    private CustomerCenterConfigData$ScreenOffering$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$ScreenOffering$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$ScreenOffering$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$ScreenOffering$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$ScreenOffering$ScreenOfferingType
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$ScreenOffering$ScreenOfferingType extends Enum {
    private static final CustomerCenterConfigData$ScreenOffering$ScreenOfferingType[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final CustomerCenterConfigData$ScreenOffering$ScreenOfferingType CURRENT;
    public static final CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion Companion;
    public static final CustomerCenterConfigData$ScreenOffering$ScreenOfferingType SPECIFIC;
    private final String value;

    private static final CustomerCenterConfigData$ScreenOffering$ScreenOfferingType[] $values() {
        return v0;
    }

    static <clinit>() {
        new CustomerCenterConfigData$ScreenOffering$ScreenOfferingType("CURRENT", 0, "CURRENT");
        CURRENT = new CustomerCenterConfigData$ScreenOffering$ScreenOfferingType(..);
        new CustomerCenterConfigData$ScreenOffering$ScreenOfferingType("SPECIFIC", 1, "SPECIFIC");
        SPECIFIC = new CustomerCenterConfigData$ScreenOffering$ScreenOfferingType(..);
        CustomerCenterConfigData$ScreenOffering$ScreenOfferingType.$values();
        $VALUES = CustomerCenterConfigData$ScreenOffering$ScreenOfferingType.$values(..);
        new CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion(0);
        Companion = new CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion(..);
        a.a(LazyThreadSafetyMode.e, CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private CustomerCenterConfigData$ScreenOffering$ScreenOfferingType(String p0, int p1, String p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return CustomerCenterConfigData$ScreenOffering$ScreenOfferingType.$cachedSerializer$delegate;
    }

    public static CustomerCenterConfigData$ScreenOffering$ScreenOfferingType valueOf(String p0) {
        Enum.valueOf(CustomerCenterConfigData$ScreenOffering$ScreenOfferingType.class, p0);
        return Enum.valueOf(..);
    }

    public static CustomerCenterConfigData$ScreenOffering$ScreenOfferingType[] values() {
        Object.clone();
        return Object.clone(..);
    }

    public final String getValue() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion {
    private CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        CustomerCenterConfigData$ScreenOffering$ScreenOfferingType.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion.get$cachedSerializer();
        return CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion$1
// ============================================================
package com.revenuecat.purchases.customercenter;

final class CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion$1 extends Lambda {
    public static final CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion$1 INSTANCE;

    static <clinit>() {
        new CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion$1();
        INSTANCE = new CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion$1(..);
        return;
    }

    public CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion$1.invoke();
        return CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        CustomerCenterConfigData$ScreenOffering$ScreenOfferingType.values();
        db7.s("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.ScreenOffering.ScreenOfferingType", CustomerCenterConfigData$ScreenOffering$ScreenOfferingType.values(..), v0, v1);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Support
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Support {
    public static final CustomerCenterConfigData$Support$Companion Companion;
    private final Boolean displayVirtualCurrencies;
    private final String email;
    private final Boolean shouldWarnCustomerToUpdate;
    private final CustomerCenterConfigData$Support$SupportTickets supportTickets;

    static <clinit>() {
        new CustomerCenterConfigData$Support$Companion(0);
        Companion = new CustomerCenterConfigData$Support$Companion(..);
        return;
    }

    public CustomerCenterConfigData$Support() {
        new CustomerCenterConfigData$Support(0, 0, 0, 0, 15, 0);
        return;
    }

    public CustomerCenterConfigData$Support(int p0, String p1, Boolean p2, Boolean p3, CustomerCenterConfigData$Support$SupportTickets p4, ih5 p5) {
        new Object();
        if (if-nez(p5)) goto L_b;
        email = 0;
      L_b:
        email = p1;
      L_d:
        if (if-nez(p1)) goto L_14;
        shouldWarnCustomerToUpdate = 0;
      L_14:
        shouldWarnCustomerToUpdate = p2;
      L_16:
        if (if-nez(p1)) goto L_1d;
        displayVirtualCurrencies = 0;
      L_1d:
        displayVirtualCurrencies = p3;
      L_1f:
        if (if-nez(p0)) goto L_30;
        new CustomerCenterConfigData$Support$SupportTickets(0, 0, 0, 7, 0);
        supportTickets = new CustomerCenterConfigData$Support$SupportTickets(..);
        return;
      L_30:
        supportTickets = p4;
        return;
    }

    public CustomerCenterConfigData$Support(String p0, Boolean p1, Boolean p2, CustomerCenterConfigData$Support$SupportTickets p3) {
        p3.getClass();
        new Object();
        email = p0;
        shouldWarnCustomerToUpdate = p1;
        displayVirtualCurrencies = p2;
        supportTickets = p3;
        return;
    }

    public CustomerCenterConfigData$Support(String p0, Boolean p1, Boolean p2, CustomerCenterConfigData$Support$SupportTickets p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        if (if-eqz(p5)) goto L_10;
      L_10:
        if (if-eqz(p4)) goto L_1f;
        new CustomerCenterConfigData$Support$SupportTickets(0, 0, 0, 7, 0);
      L_1f:
        new CustomerCenterConfigData$Support(0, 0, 0, new CustomerCenterConfigData$Support$SupportTickets(..));
        return;
    }

    public static CustomerCenterConfigData$Support copy$default(CustomerCenterConfigData$Support p0, String p1, Boolean p2, Boolean p3, CustomerCenterConfigData$Support$SupportTickets p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(email, shouldWarnCustomerToUpdate, displayVirtualCurrencies, supportTickets);
        return CustomerCenterConfigData$Support.copy(..);
    }

    public static void getDisplayVirtualCurrencies$annotations() {
        return;
    }

    public static void getEmail$annotations() {
        return;
    }

    public static void getShouldWarnCustomerToUpdate$annotations() {
        return;
    }

    public static void getSupportTickets$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$Support p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(email)) goto L_13;
      L_b:
        p1.A(p2, 0, EmptyStringToNullSerializer.INSTANCE, email);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(shouldWarnCustomerToUpdate)) goto L_26;
      L_1e:
        p1.A(p2, 1, z30.a, shouldWarnCustomerToUpdate);
      L_26:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2d;
      L_2d:
        if (if-eqz(displayVirtualCurrencies)) goto L_39;
      L_31:
        p1.A(p2, 2, z30.a, displayVirtualCurrencies);
      L_39:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_40;
      L_40:
        new CustomerCenterConfigData$Support$SupportTickets(0, 0, 0, 7, 0);
        Intrinsics.c(supportTickets, new CustomerCenterConfigData$Support$SupportTickets(..));
        if (if-nez(Intrinsics.c(..))) goto L_5a;
      L_52:
        p1.V(p2, 3, CustomerCenterConfigData$Support$SupportTickets$$serializer.INSTANCE, supportTickets);
      L_5a:
        return;
    }

    public final String component1() {
        return email;
    }

    public final Boolean component2() {
        return shouldWarnCustomerToUpdate;
    }

    public final Boolean component3() {
        return displayVirtualCurrencies;
    }

    public final CustomerCenterConfigData$Support$SupportTickets component4() {
        return supportTickets;
    }

    public final CustomerCenterConfigData$Support copy(String p0, Boolean p1, Boolean p2, CustomerCenterConfigData$Support$SupportTickets p3) {
        p3.getClass();
        new CustomerCenterConfigData$Support(p0, p1, p2, p3);
        return new CustomerCenterConfigData$Support(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(email, email);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(shouldWarnCustomerToUpdate, shouldWarnCustomerToUpdate);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(displayVirtualCurrencies, displayVirtualCurrencies);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(supportTickets, supportTickets);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final Boolean getDisplayVirtualCurrencies() {
        return displayVirtualCurrencies;
    }

    public final String getEmail() {
        return email;
    }

    public final Boolean getShouldWarnCustomerToUpdate() {
        return shouldWarnCustomerToUpdate;
    }

    public final CustomerCenterConfigData$Support$SupportTickets getSupportTickets() {
        return supportTickets;
    }

    public int hashCode() {
        if (if-nez(email)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(shouldWarnCustomerToUpdate)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(displayVirtualCurrencies)) goto L_1f;
      L_1f:
        displayVirtualCurrencies.hashCode();
      L_23:
        supportTickets.hashCode();
        return CustomerCenterConfigData$Support$SupportTickets.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Support(email=");
        new StringBuilder(..).append(email);
        new StringBuilder(..).append(", shouldWarnCustomerToUpdate=");
        new StringBuilder(..).append(shouldWarnCustomerToUpdate);
        new StringBuilder(..).append(", displayVirtualCurrencies=");
        new StringBuilder(..).append(displayVirtualCurrencies);
        new StringBuilder(..).append(", supportTickets=");
        new StringBuilder(..).append(supportTickets);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Support$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Support$$serializer {
    public static final CustomerCenterConfigData$Support$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$Support$$serializer();
        INSTANCE = new CustomerCenterConfigData$Support$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Support", new CustomerCenterConfigData$Support$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("email", 1);
        PluginGeneratedSerialDescriptor.j("should_warn_customer_to_update", 1);
        PluginGeneratedSerialDescriptor.j("display_virtual_currencies", 1);
        PluginGeneratedSerialDescriptor.j("support_tickets", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$Support$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(EmptyStringToNullSerializer.INSTANCE);
        np3.H(z30.a);
        np3.H(z30.a);
        return 4;
    }

    public CustomerCenterConfigData$Support deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$Support$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Support$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_5d;
        Decoder.a(..).u(CustomerCenterConfigData$Support$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_5b;
        if (if-eqz(kp0.u(..))) goto L_4f;
        if (if-eq(kp0.u(..), 1)) goto L_43;
        if (if-eq(kp0.u(..), 2)) goto L_37;
        if (if-ne(kp0.u(..), 3)) goto L_33;
        Decoder.a(..).c0(CustomerCenterConfigData$Support$$serializer.getDescriptor(..), 3, CustomerCenterConfigData$Support$SupportTickets$$serializer.INSTANCE, 0);
      L_33:
        l61.f(kp0.c0(..));
        return 0;
      L_37:
        Decoder.a(..).a0(CustomerCenterConfigData$Support$$serializer.getDescriptor(..), 3, z30.a, 0);
      L_43:
        Decoder.a(..).a0(CustomerCenterConfigData$Support$$serializer.getDescriptor(..), 1, z30.a, 0);
      L_4f:
        Decoder.a(..).a0(CustomerCenterConfigData$Support$$serializer.getDescriptor(..), 0, EmptyStringToNullSerializer.INSTANCE, 0);
      L_5b:
      L_5d:
        Decoder.a(..).b(CustomerCenterConfigData$Support$$serializer.getDescriptor(..));
        new CustomerCenterConfigData$Support(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), 0);
        return new CustomerCenterConfigData$Support(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$Support$$serializer.deserialize(p0);
        return CustomerCenterConfigData$Support$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$Support$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$Support p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$Support$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Support$$serializer.getDescriptor(..));
        CustomerCenterConfigData$Support.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$Support$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$Support$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$Support$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Support$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Support$Companion {
    private CustomerCenterConfigData$Support$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$Support$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$Support$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$Support$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Support$SupportTickets
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Support$SupportTickets {
    private static final KSerializer[] $childSerializers;
    public static final CustomerCenterConfigData$Support$SupportTickets$Companion Companion;
    private final boolean allowCreation;
    private final CustomerCenterConfigData$Support$SupportTickets$CustomerDetails customerDetails;
    private final CustomerCenterConfigData$Support$SupportTickets$CustomerType customerType;

    static <clinit>() {
        new CustomerCenterConfigData$Support$SupportTickets$Companion(0);
        Companion = new CustomerCenterConfigData$Support$SupportTickets$Companion(..);
        CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion.serializer();
        $childSerializers = 3;
        return;
    }

    public CustomerCenterConfigData$Support$SupportTickets() {
        new CustomerCenterConfigData$Support$SupportTickets(0, 0, 0, 7, 0);
        return;
    }

    public CustomerCenterConfigData$Support$SupportTickets(int p0, boolean p1, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails p2, CustomerCenterConfigData$Support$SupportTickets$CustomerType p3, ih5 p4) {
        new Object();
        if (if-nez(v1)) goto L_d;
      L_a:
        allowCreation = 0;
      L_d:
      L_10:
        if (if-nez(p1)) goto L_2f;
        new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383);
        customerDetails = new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(..);
      L_2f:
        customerDetails = p2;
      L_33:
        if (if-nez(p2)) goto L_3c;
      L_39:
        customerType = CustomerCenterConfigData$Support$SupportTickets$CustomerType.NOT_ACTIVE;
        return;
      L_3c:
    }

    public CustomerCenterConfigData$Support$SupportTickets(boolean p0, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails p1, CustomerCenterConfigData$Support$SupportTickets$CustomerType p2) {
        p1.getClass();
        p2.getClass();
        new Object();
        allowCreation = p0;
        customerDetails = p1;
        customerType = p2;
        return;
    }

    public CustomerCenterConfigData$Support$SupportTickets(boolean p0, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails p1, CustomerCenterConfigData$Support$SupportTickets$CustomerType p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(v0)) goto L_6;
      L_6:
      L_8:
        if (if-eqz(v1)) goto L_25;
        new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383);
      L_25:
      L_27:
        if (if-eqz(v1)) goto L_30;
      L_2d:
      L_30:
      L_33:
        new CustomerCenterConfigData$Support$SupportTickets(p0, p1, p2);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return CustomerCenterConfigData$Support$SupportTickets.$childSerializers;
    }

    public static CustomerCenterConfigData$Support$SupportTickets copy$default(CustomerCenterConfigData$Support$SupportTickets p0, boolean p1, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails p2, CustomerCenterConfigData$Support$SupportTickets$CustomerType p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(allowCreation, customerDetails, customerType);
        return CustomerCenterConfigData$Support$SupportTickets.copy(..);
    }

    public static void getAllowCreation$annotations() {
        return;
    }

    public static void getCustomerDetails$annotations() {
        return;
    }

    public static void getCustomerType$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$Support$SupportTickets p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f;
      L_f:
        if (if-eqz(allowCreation)) goto L_19;
      L_13:
        p1.T(p2, 0, allowCreation);
      L_19:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_20;
      L_20:
        new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383);
        Intrinsics.c(customerDetails, new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(..));
        if (if-nez(Intrinsics.c(..))) goto L_4b;
      L_43:
        p1.V(p2, 1, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.INSTANCE, customerDetails);
      L_4b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_52;
      L_52:
        if (if-eq(customerType, CustomerCenterConfigData$Support$SupportTickets$CustomerType.NOT_ACTIVE)) goto L_62;
      L_58:
        p1.V(p2, 2, CustomerCenterConfigData$Support$SupportTickets.$childSerializers, customerType);
      L_62:
        return;
    }

    public final boolean allowsActiveCustomers() {
        if (if-eq(customerType, CustomerCenterConfigData$Support$SupportTickets$CustomerType.ALL)) goto L_d;
        if (if-ne(customerType, CustomerCenterConfigData$Support$SupportTickets$CustomerType.ACTIVE)) goto L_b;
      L_b:
        return 0;
      L_d:
        return 1;
    }

    public final boolean allowsNonActiveCustomers() {
        if (if-eq(customerType, CustomerCenterConfigData$Support$SupportTickets$CustomerType.ALL)) goto L_d;
        if (if-ne(customerType, CustomerCenterConfigData$Support$SupportTickets$CustomerType.NOT_ACTIVE)) goto L_b;
      L_b:
        return 0;
      L_d:
        return 1;
    }

    public final boolean component1() {
        return allowCreation;
    }

    public final CustomerCenterConfigData$Support$SupportTickets$CustomerDetails component2() {
        return customerDetails;
    }

    public final CustomerCenterConfigData$Support$SupportTickets$CustomerType component3() {
        return customerType;
    }

    public final CustomerCenterConfigData$Support$SupportTickets copy(boolean p0, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails p1, CustomerCenterConfigData$Support$SupportTickets$CustomerType p2) {
        p1.getClass();
        p2.getClass();
        new CustomerCenterConfigData$Support$SupportTickets(p0, p1, p2);
        return new CustomerCenterConfigData$Support$SupportTickets(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(allowCreation, allowCreation)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(customerDetails, customerDetails);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(customerType, customerType)) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final boolean getAllowCreation() {
        return allowCreation;
    }

    public final CustomerCenterConfigData$Support$SupportTickets$CustomerDetails getCustomerDetails() {
        return customerDetails;
    }

    public final CustomerCenterConfigData$Support$SupportTickets$CustomerType getCustomerType() {
        return customerType;
    }

    public int hashCode() {
        Boolean.hashCode(allowCreation);
        customerDetails.hashCode();
        customerType.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("SupportTickets(allowCreation=");
        new StringBuilder(..).append(allowCreation);
        new StringBuilder(..).append(", customerDetails=");
        new StringBuilder(..).append(customerDetails);
        new StringBuilder(..).append(", customerType=");
        new StringBuilder(..).append(customerType);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Support$SupportTickets$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Support$SupportTickets$$serializer {
    public static final CustomerCenterConfigData$Support$SupportTickets$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$Support$SupportTickets$$serializer();
        INSTANCE = new CustomerCenterConfigData$Support$SupportTickets$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Support.SupportTickets", new CustomerCenterConfigData$Support$SupportTickets$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("allow_creation", 1);
        PluginGeneratedSerialDescriptor.j("customer_details", 1);
        PluginGeneratedSerialDescriptor.j("customer_type", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$Support$SupportTickets$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        CustomerCenterConfigData$Support$SupportTickets.access$get$childSerializers$cp();
        return 3;
    }

    public CustomerCenterConfigData$Support$SupportTickets deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$Support$SupportTickets$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Support$SupportTickets$$serializer.getDescriptor(..));
        CustomerCenterConfigData$Support$SupportTickets.access$get$childSerializers$cp();
      L_17:
        if (if-eqz(1)) goto L_4e;
        Decoder.a(..).u(CustomerCenterConfigData$Support$SupportTickets$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4c;
        if (if-eqz(kp0.u(..))) goto L_45;
        if (if-eq(kp0.u(..), 1)) goto L_39;
        if (if-ne(kp0.u(..), 2)) goto L_35;
        Decoder.a(..).c0(CustomerCenterConfigData$Support$SupportTickets$$serializer.getDescriptor(..), 2, kp0.u(..), 0);
      L_35:
        l61.f(kp0.c0(..));
        return 0;
      L_39:
        Decoder.a(..).c0(CustomerCenterConfigData$Support$SupportTickets$$serializer.getDescriptor(..), 1, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.INSTANCE, 0);
      L_45:
        Decoder.a(..).W(CustomerCenterConfigData$Support$SupportTickets$$serializer.getDescriptor(..), 0);
      L_4c:
      L_4e:
        Decoder.a(..).b(CustomerCenterConfigData$Support$SupportTickets$$serializer.getDescriptor(..));
        new CustomerCenterConfigData$Support$SupportTickets(0, kp0.W(..), kp0.c0(..), kp0.c0(..), 0);
        return new CustomerCenterConfigData$Support$SupportTickets(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$Support$SupportTickets$$serializer.deserialize(p0);
        return CustomerCenterConfigData$Support$SupportTickets$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$Support$SupportTickets$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$Support$SupportTickets p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$Support$SupportTickets$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Support$SupportTickets$$serializer.getDescriptor(..));
        CustomerCenterConfigData$Support$SupportTickets.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$Support$SupportTickets$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$Support$SupportTickets$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$Support$SupportTickets$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Support$SupportTickets$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Support$SupportTickets$Companion {
    private CustomerCenterConfigData$Support$SupportTickets$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$Support$SupportTickets$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$Support$SupportTickets$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$Support$SupportTickets$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Support$SupportTickets$CustomerDetails
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Support$SupportTickets$CustomerDetails {
    public static final CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$Companion Companion;
    private final boolean activeEntitlements;
    private final boolean appUserId;
    private final boolean attConsent;
    private final boolean country;
    private final boolean deviceVersion;
    private final boolean email;
    private final boolean facebookAnonId;
    private final boolean idfa;
    private final boolean idfv;
    private final boolean ip;
    private final boolean lastOpened;
    private final boolean lastSeenAppVersion;
    private final boolean totalSpent;
    private final boolean userSince;

    static <clinit>() {
        new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$Companion(0);
        Companion = new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$Companion(..);
        return;
    }

    public CustomerCenterConfigData$Support$SupportTickets$CustomerDetails() {
        new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383);
        return;
    }

    public CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(int p0, boolean p1, boolean p2, boolean p3, boolean p4, boolean p5, boolean p6, boolean p7, boolean p8, boolean p9, boolean p10, boolean p11, boolean p12, boolean p13, boolean p14, ih5 p15) {
        new Object();
        if (if-nez(v0)) goto L_b;
        activeEntitlements = 0;
      L_b:
        activeEntitlements = p1;
      L_d:
        if (if-nez(p1)) goto L_14;
        appUserId = 0;
      L_14:
        appUserId = p2;
      L_16:
        if (if-nez(p1)) goto L_1d;
        attConsent = 0;
      L_1d:
        attConsent = p3;
      L_1f:
        if (if-nez(p1)) goto L_26;
        country = 0;
      L_26:
        country = p4;
      L_28:
        if (if-nez(p1)) goto L_2f;
        deviceVersion = 0;
      L_2f:
        deviceVersion = p5;
      L_31:
        if (if-nez(p1)) goto L_38;
        email = 0;
      L_38:
        email = p6;
      L_3a:
        if (if-nez(p1)) goto L_41;
        facebookAnonId = 0;
      L_41:
        facebookAnonId = p7;
      L_43:
        if (if-nez(p1)) goto L_4a;
        idfa = 0;
      L_4a:
        idfa = p8;
      L_4c:
        if (if-nez(p1)) goto L_53;
        idfv = 0;
      L_53:
        idfv = p9;
      L_55:
        if (if-nez(p1)) goto L_5c;
        ip = 0;
      L_5c:
        ip = p10;
      L_5e:
        if (if-nez(p1)) goto L_65;
        lastOpened = 0;
      L_65:
        lastOpened = p11;
      L_67:
        if (if-nez(p1)) goto L_6e;
        lastSeenAppVersion = 0;
      L_6e:
        lastSeenAppVersion = p12;
      L_70:
        if (if-nez(p1)) goto L_77;
        totalSpent = 0;
      L_77:
        totalSpent = p13;
      L_7b:
        if (if-nez(p0)) goto L_82;
        userSince = 0;
        return;
      L_82:
        userSince = p14;
        return;
    }

    public CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(boolean p0, boolean p1, boolean p2, boolean p3, boolean p4, boolean p5, boolean p6, boolean p7, boolean p8, boolean p9, boolean p10, boolean p11, boolean p12, boolean p13) {
        new Object();
        activeEntitlements = p0;
        appUserId = p1;
        attConsent = p2;
        country = p3;
        deviceVersion = p4;
        email = p5;
        facebookAnonId = p6;
        idfa = p7;
        idfv = p8;
        ip = p9;
        lastOpened = p10;
        lastSeenAppVersion = p11;
        totalSpent = p12;
        userSince = p13;
        return;
    }

    public CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(boolean p0, boolean p1, boolean p2, boolean p3, boolean p4, boolean p5, boolean p6, boolean p7, boolean p8, boolean p9, boolean p10, boolean p11, boolean p12, boolean p13, int p14, DefaultConstructorMarker p15) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v3)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v4)) goto L_19;
      L_19:
      L_1b:
        if (if-eqz(v5)) goto L_21;
      L_21:
      L_23:
        if (if-eqz(v6)) goto L_29;
      L_29:
      L_2b:
        if (if-eqz(v7)) goto L_31;
      L_31:
      L_33:
        if (if-eqz(v8)) goto L_39;
      L_39:
      L_3b:
        if (if-eqz(v9)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v10)) goto L_49;
      L_49:
      L_4b:
        if (if-eqz(v11)) goto L_51;
      L_51:
      L_53:
        if (if-eqz(v12)) goto L_59;
      L_59:
      L_5b:
        if (if-eqz(v13)) goto L_61;
      L_61:
      L_63:
        if (if-eqz(v14)) goto L_69;
      L_69:
      L_6b:
        if (if-eqz(p14)) goto L_8e;
      L_71:
      L_8e:
      L_91:
        new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p12);
        return;
    }

    public static CustomerCenterConfigData$Support$SupportTickets$CustomerDetails copy$default(CustomerCenterConfigData$Support$SupportTickets$CustomerDetails p0, boolean p1, boolean p2, boolean p3, boolean p4, boolean p5, boolean p6, boolean p7, boolean p8, boolean p9, boolean p10, boolean p11, boolean p12, boolean p13, boolean p14, int p15, Object p16) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_a:
        if (if-eqz(v2)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v3)) goto L_1a;
      L_1a:
      L_1c:
        if (if-eqz(v4)) goto L_23;
      L_23:
      L_25:
        if (if-eqz(v5)) goto L_2c;
      L_2c:
      L_2e:
        if (if-eqz(v6)) goto L_35;
      L_35:
      L_37:
        if (if-eqz(v7)) goto L_3e;
      L_3e:
      L_40:
        if (if-eqz(v8)) goto L_47;
      L_47:
      L_49:
        if (if-eqz(v9)) goto L_50;
      L_50:
      L_52:
        if (if-eqz(v10)) goto L_59;
      L_59:
      L_5b:
        if (if-eqz(v11)) goto L_62;
      L_62:
      L_64:
        if (if-eqz(v12)) goto L_6b;
      L_6b:
      L_6d:
        if (if-eqz(v13)) goto L_74;
      L_74:
      L_76:
        if (if-eqz(p15)) goto L_9a;
      L_7e:
      L_9a:
      L_9d:
        p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p13);
        return CustomerCenterConfigData$Support$SupportTickets$CustomerDetails.copy(..);
    }

    public static void getActiveEntitlements$annotations() {
        return;
    }

    public static void getAppUserId$annotations() {
        return;
    }

    public static void getAttConsent$annotations() {
        return;
    }

    public static void getDeviceVersion$annotations() {
        return;
    }

    public static void getFacebookAnonId$annotations() {
        return;
    }

    public static void getLastOpened$annotations() {
        return;
    }

    public static void getLastSeenAppVersion$annotations() {
        return;
    }

    public static void getTotalSpent$annotations() {
        return;
    }

    public static void getUserSince$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CustomerCenterConfigData$Support$SupportTickets$CustomerDetails p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(activeEntitlements)) goto L_11;
      L_b:
        p1.T(p2, 0, activeEntitlements);
      L_11:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_18;
      L_18:
        if (if-eqz(appUserId)) goto L_22;
      L_1c:
        p1.T(p2, 1, appUserId);
      L_22:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_29;
      L_29:
        if (if-eqz(attConsent)) goto L_33;
      L_2d:
        p1.T(p2, 2, attConsent);
      L_33:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_3a;
      L_3a:
        if (if-eqz(country)) goto L_44;
      L_3e:
        p1.T(p2, 3, country);
      L_44:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4b;
      L_4b:
        if (if-eqz(deviceVersion)) goto L_55;
      L_4f:
        p1.T(p2, 4, deviceVersion);
      L_55:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_5c;
      L_5c:
        if (if-eqz(email)) goto L_66;
      L_60:
        p1.T(p2, 5, email);
      L_66:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_6d;
      L_6d:
        if (if-eqz(facebookAnonId)) goto L_77;
      L_71:
        p1.T(p2, 6, facebookAnonId);
      L_77:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7e;
      L_7e:
        if (if-eqz(idfa)) goto L_88;
      L_82:
        p1.T(p2, 7, idfa);
      L_88:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_8f;
      L_8f:
        if (if-eqz(idfv)) goto L_9a;
      L_93:
        p1.T(p2, 8, idfv);
      L_9a:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a1;
      L_a1:
        if (if-eqz(ip)) goto L_ac;
      L_a5:
        p1.T(p2, 9, ip);
      L_ac:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b3;
      L_b3:
        if (if-eqz(lastOpened)) goto L_be;
      L_b7:
        p1.T(p2, 10, lastOpened);
      L_be:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_c5;
      L_c5:
        if (if-eqz(lastSeenAppVersion)) goto L_d0;
      L_c9:
        p1.T(p2, 11, lastSeenAppVersion);
      L_d0:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d7;
      L_d7:
        if (if-eqz(totalSpent)) goto L_e2;
      L_db:
        p1.T(p2, 12, totalSpent);
      L_e2:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_e9;
      L_e9:
        if (if-eqz(userSince)) goto L_f4;
      L_ed:
        p1.T(p2, 13, userSince);
      L_f4:
        return;
    }

    public final boolean component1() {
        return activeEntitlements;
    }

    public final boolean component10() {
        return ip;
    }

    public final boolean component11() {
        return lastOpened;
    }

    public final boolean component12() {
        return lastSeenAppVersion;
    }

    public final boolean component13() {
        return totalSpent;
    }

    public final boolean component14() {
        return userSince;
    }

    public final boolean component2() {
        return appUserId;
    }

    public final boolean component3() {
        return attConsent;
    }

    public final boolean component4() {
        return country;
    }

    public final boolean component5() {
        return deviceVersion;
    }

    public final boolean component6() {
        return email;
    }

    public final boolean component7() {
        return facebookAnonId;
    }

    public final boolean component8() {
        return idfa;
    }

    public final boolean component9() {
        return idfv;
    }

    public final CustomerCenterConfigData$Support$SupportTickets$CustomerDetails copy(boolean p0, boolean p1, boolean p2, boolean p3, boolean p4, boolean p5, boolean p6, boolean p7, boolean p8, boolean p9, boolean p10, boolean p11, boolean p12, boolean p13) {
        new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(activeEntitlements, activeEntitlements)) goto L_13;
        return 0;
      L_13:
        if (if-eq(appUserId, appUserId)) goto L_1a;
        return 0;
      L_1a:
        if (if-eq(attConsent, attConsent)) goto L_21;
        return 0;
      L_21:
        if (if-eq(country, country)) goto L_28;
        return 0;
      L_28:
        if (if-eq(deviceVersion, deviceVersion)) goto L_2f;
        return 0;
      L_2f:
        if (if-eq(email, email)) goto L_36;
        return 0;
      L_36:
        if (if-eq(facebookAnonId, facebookAnonId)) goto L_3d;
        return 0;
      L_3d:
        if (if-eq(idfa, idfa)) goto L_44;
        return 0;
      L_44:
        if (if-eq(idfv, idfv)) goto L_4b;
        return 0;
      L_4b:
        if (if-eq(ip, ip)) goto L_52;
        return 0;
      L_52:
        if (if-eq(lastOpened, lastOpened)) goto L_59;
        return 0;
      L_59:
        if (if-eq(lastSeenAppVersion, lastSeenAppVersion)) goto L_60;
        return 0;
      L_60:
        if (if-eq(totalSpent, totalSpent)) goto L_67;
        return 0;
      L_67:
        if (if-eq(userSince, userSince)) goto L_6e;
        return 0;
      L_6e:
        return 1;
    }

    public final boolean getActiveEntitlements() {
        return activeEntitlements;
    }

    public final boolean getAppUserId() {
        return appUserId;
    }

    public final boolean getAttConsent() {
        return attConsent;
    }

    public final boolean getCountry() {
        return country;
    }

    public final boolean getDeviceVersion() {
        return deviceVersion;
    }

    public final boolean getEmail() {
        return email;
    }

    public final boolean getFacebookAnonId() {
        return facebookAnonId;
    }

    public final boolean getIdfa() {
        return idfa;
    }

    public final boolean getIdfv() {
        return idfv;
    }

    public final boolean getIp() {
        return ip;
    }

    public final boolean getLastOpened() {
        return lastOpened;
    }

    public final boolean getLastSeenAppVersion() {
        return lastSeenAppVersion;
    }

    public final boolean getTotalSpent() {
        return totalSpent;
    }

    public final boolean getUserSince() {
        return userSince;
    }

    public int hashCode() {
        Boolean.hashCode(activeEntitlements);
        xp5.e(Boolean.hashCode(..), 31, appUserId);
        xp5.e(xp5.e(..), 31, attConsent);
        xp5.e(xp5.e(..), 31, country);
        xp5.e(xp5.e(..), 31, deviceVersion);
        xp5.e(xp5.e(..), 31, email);
        xp5.e(xp5.e(..), 31, facebookAnonId);
        xp5.e(xp5.e(..), 31, idfa);
        xp5.e(xp5.e(..), 31, idfv);
        xp5.e(xp5.e(..), 31, ip);
        xp5.e(xp5.e(..), 31, lastOpened);
        xp5.e(xp5.e(..), 31, lastSeenAppVersion);
        xp5.e(xp5.e(..), 31, totalSpent);
        Boolean.hashCode(userSince);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomerDetails(activeEntitlements=");
        new StringBuilder(..).append(activeEntitlements);
        new StringBuilder(..).append(", appUserId=");
        new StringBuilder(..).append(appUserId);
        new StringBuilder(..).append(", attConsent=");
        new StringBuilder(..).append(attConsent);
        new StringBuilder(..).append(", country=");
        new StringBuilder(..).append(country);
        new StringBuilder(..).append(", deviceVersion=");
        new StringBuilder(..).append(deviceVersion);
        new StringBuilder(..).append(", email=");
        new StringBuilder(..).append(email);
        new StringBuilder(..).append(", facebookAnonId=");
        new StringBuilder(..).append(facebookAnonId);
        new StringBuilder(..).append(", idfa=");
        new StringBuilder(..).append(idfa);
        new StringBuilder(..).append(", idfv=");
        new StringBuilder(..).append(idfv);
        new StringBuilder(..).append(", ip=");
        new StringBuilder(..).append(ip);
        new StringBuilder(..).append(", lastOpened=");
        new StringBuilder(..).append(lastOpened);
        new StringBuilder(..).append(", lastSeenAppVersion=");
        new StringBuilder(..).append(lastSeenAppVersion);
        new StringBuilder(..).append(", totalSpent=");
        new StringBuilder(..).append(totalSpent);
        new StringBuilder(..).append(", userSince=");
        sx2.s(new StringBuilder(..), userSince, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer {
    public static final CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer();
        INSTANCE = new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Support.SupportTickets.CustomerDetails", new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer(..), 14);
        PluginGeneratedSerialDescriptor.j("active_entitlements", 1);
        PluginGeneratedSerialDescriptor.j("app_user_id", 1);
        PluginGeneratedSerialDescriptor.j("att_consent", 1);
        PluginGeneratedSerialDescriptor.j("country", 1);
        PluginGeneratedSerialDescriptor.j("device_version", 1);
        PluginGeneratedSerialDescriptor.j("email", 1);
        PluginGeneratedSerialDescriptor.j("facebook_anon_id", 1);
        PluginGeneratedSerialDescriptor.j("idfa", 1);
        PluginGeneratedSerialDescriptor.j("idfv", 1);
        PluginGeneratedSerialDescriptor.j("ip", 1);
        PluginGeneratedSerialDescriptor.j("last_opened", 1);
        PluginGeneratedSerialDescriptor.j("last_seen_app_version", 1);
        PluginGeneratedSerialDescriptor.j("total_spent", 1);
        PluginGeneratedSerialDescriptor.j("user_since", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 14;
    }

    public CustomerCenterConfigData$Support$SupportTickets$CustomerDetails deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.getDescriptor(..));
      L_24:
        if (if-eqz(1)) goto L_aa;
        Decoder.a(..).u(CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).W(0, 13);
        Decoder.a(..).W(0, 12);
        Decoder.a(..).W(0, 11);
        Decoder.a(..).W(0, 10);
        Decoder.a(..).W(0, 9);
        Decoder.a(..).W(0, 8);
        Decoder.a(..).W(0, 7);
        Decoder.a(..).W(0, 6);
        Decoder.a(..).W(0, 5);
        Decoder.a(..).W(0, 4);
        Decoder.a(..).W(0, 3);
        Decoder.a(..).W(0, 2);
        Decoder.a(..).W(0, 1);
        Decoder.a(..).W(0, 0);
      L_aa:
        Decoder.a(..).b(0);
        new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(0, kp0.W(..), kp0.W(..), kp0.W(..), kp0.W(..), kp0.W(..), kp0.W(..), kp0.W(..), kp0.W(..), kp0.W(..), kp0.W(..), kp0.W(..), kp0.W(..), kp0.W(..), kp0.W(..));
        return new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.deserialize(p0);
        return CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.getDescriptor();
        p0.a(CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.getDescriptor(..));
        CustomerCenterConfigData$Support$SupportTickets$CustomerDetails.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$Companion {
    private CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Support$SupportTickets$CustomerType
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Support$SupportTickets$CustomerType extends Enum {
    private static final CustomerCenterConfigData$Support$SupportTickets$CustomerType[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final CustomerCenterConfigData$Support$SupportTickets$CustomerType ACTIVE;
    public static final CustomerCenterConfigData$Support$SupportTickets$CustomerType ALL;
    public static final CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion Companion;
    public static final CustomerCenterConfigData$Support$SupportTickets$CustomerType NONE;
    public static final CustomerCenterConfigData$Support$SupportTickets$CustomerType NOT_ACTIVE;

    private static final CustomerCenterConfigData$Support$SupportTickets$CustomerType[] $values() {
        return v0;
    }

    static <clinit>() {
        new CustomerCenterConfigData$Support$SupportTickets$CustomerType("NOT_ACTIVE", 0);
        NOT_ACTIVE = new CustomerCenterConfigData$Support$SupportTickets$CustomerType(..);
        new CustomerCenterConfigData$Support$SupportTickets$CustomerType("NONE", 1);
        NONE = new CustomerCenterConfigData$Support$SupportTickets$CustomerType(..);
        new CustomerCenterConfigData$Support$SupportTickets$CustomerType("ALL", 2);
        ALL = new CustomerCenterConfigData$Support$SupportTickets$CustomerType(..);
        new CustomerCenterConfigData$Support$SupportTickets$CustomerType("ACTIVE", 3);
        ACTIVE = new CustomerCenterConfigData$Support$SupportTickets$CustomerType(..);
        CustomerCenterConfigData$Support$SupportTickets$CustomerType.$values();
        $VALUES = CustomerCenterConfigData$Support$SupportTickets$CustomerType.$values(..);
        new CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion(0);
        Companion = new CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion(..);
        a.a(LazyThreadSafetyMode.e, CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private CustomerCenterConfigData$Support$SupportTickets$CustomerType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return CustomerCenterConfigData$Support$SupportTickets$CustomerType.$cachedSerializer$delegate;
    }

    public static CustomerCenterConfigData$Support$SupportTickets$CustomerType valueOf(String p0) {
        Enum.valueOf(CustomerCenterConfigData$Support$SupportTickets$CustomerType.class, p0);
        return Enum.valueOf(..);
    }

    public static CustomerCenterConfigData$Support$SupportTickets$CustomerType[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion {
    private CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion() {
        new Object();
        return;
    }

    public CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        CustomerCenterConfigData$Support$SupportTickets$CustomerType.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion.get$cachedSerializer();
        return CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion$1
// ============================================================
package com.revenuecat.purchases.customercenter;

final class CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion$1 extends Lambda {
    public static final CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion$1 INSTANCE;

    static <clinit>() {
        new CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion$1();
        INSTANCE = new CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion$1(..);
        return;
    }

    public CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion$1.invoke();
        return CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        CustomerCenterConfigData$Support$SupportTickets$CustomerType.values();
        db7.s("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Support.SupportTickets.CustomerType", CustomerCenterConfigData$Support$SupportTickets$CustomerType.values(..), v0, v1);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterListener$DefaultImpls
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterListener$DefaultImpls {
    public static void onCustomActionSelected(CustomerCenterListener p0, String p1, String p2) {
        p1.getClass();
        CustomerCenterListener.access$onCustomActionSelected$jd(p0, p1, p2);
        return;
    }

    public static void onFeedbackSurveyCompleted(CustomerCenterListener p0, String p1) {
        p1.getClass();
        CustomerCenterListener.access$onFeedbackSurveyCompleted$jd(p0, p1);
        return;
    }

    public static void onManagementOptionSelected(CustomerCenterListener p0, CustomerCenterManagementOption p1) {
        p1.getClass();
        CustomerCenterListener.access$onManagementOptionSelected$jd(p0, p1);
        return;
    }

    public static void onPromotionalOfferSucceeded(CustomerCenterListener p0, CustomerInfo p1, StoreTransaction p2) {
        p1.getClass();
        p2.getClass();
        CustomerCenterListener.access$onPromotionalOfferSucceeded$jd(p0, p1, p2);
        return;
    }

    public static void onRestoreCompleted(CustomerCenterListener p0, CustomerInfo p1) {
        p1.getClass();
        CustomerCenterListener.access$onRestoreCompleted$jd(p0, p1);
        return;
    }

    public static void onRestoreFailed(CustomerCenterListener p0, PurchasesError p1) {
        p1.getClass();
        CustomerCenterListener.access$onRestoreFailed$jd(p0, p1);
        return;
    }

    public static void onRestoreInitiated(CustomerCenterListener p0, Resumable p1) {
        p1.getClass();
        CustomerCenterListener.access$onRestoreInitiated$jd(p0, p1);
        return;
    }

    public static void onRestoreStarted(CustomerCenterListener p0) {
        CustomerCenterListener.access$onRestoreStarted$jd(p0);
        return;
    }

    public static void onShowingManageSubscriptions(CustomerCenterListener p0) {
        CustomerCenterListener.access$onShowingManageSubscriptions$jd(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterManagementOption$Cancel
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterManagementOption$Cancel {
    public static final CustomerCenterManagementOption$Cancel INSTANCE;

    static <clinit>() {
        new CustomerCenterManagementOption$Cancel();
        INSTANCE = new CustomerCenterManagementOption$Cancel(..);
        return;
    }

    private CustomerCenterManagementOption$Cancel() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterManagementOption$CustomAction
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterManagementOption$CustomAction {
    private final String actionIdentifier;
    private final String purchaseIdentifier;

    public CustomerCenterManagementOption$CustomAction(String p0, String p1) {
        p0.getClass();
        new Object();
        actionIdentifier = p0;
        purchaseIdentifier = p1;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(actionIdentifier, actionIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(purchaseIdentifier, purchaseIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getActionIdentifier() {
        return actionIdentifier;
    }

    public final String getPurchaseIdentifier() {
        return purchaseIdentifier;
    }

    public int hashCode() {
        actionIdentifier.hashCode();
        if (if-nez(purchaseIdentifier)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomAction(actionIdentifier=");
        new StringBuilder(..).append(actionIdentifier);
        new StringBuilder(..).append(", purchaseIdentifier=");
        sx2.r(new StringBuilder(..), purchaseIdentifier, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterManagementOption$CustomUrl
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterManagementOption$CustomUrl {
    private final Uri uri;

    public CustomerCenterManagementOption$CustomUrl(Uri p0) {
        p0.getClass();
        new Object();
        uri = p0;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(uri, uri);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Uri getUri() {
        return uri;
    }

    public int hashCode() {
        uri.hashCode();
        return Uri.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomUrl(uri=");
        new StringBuilder(..).append(uri);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterManagementOption$MissingPurchase
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterManagementOption$MissingPurchase {
    public static final CustomerCenterManagementOption$MissingPurchase INSTANCE;

    static <clinit>() {
        new CustomerCenterManagementOption$MissingPurchase();
        INSTANCE = new CustomerCenterManagementOption$MissingPurchase(..);
        return;
    }

    private CustomerCenterManagementOption$MissingPurchase() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterRoot$$serializer
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterRoot$$serializer {
    public static final CustomerCenterRoot$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CustomerCenterRoot$$serializer();
        INSTANCE = new CustomerCenterRoot$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.customercenter.CustomerCenterRoot", new CustomerCenterRoot$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("customer_center", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CustomerCenterRoot$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public CustomerCenterRoot deserialize(Decoder p0) {
        p0.getClass();
        CustomerCenterRoot$$serializer.getDescriptor();
        p0.a(CustomerCenterRoot$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(CustomerCenterRoot$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(CustomerCenterRoot$$serializer.getDescriptor(..), 0, CustomerCenterConfigData$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(CustomerCenterRoot$$serializer.getDescriptor(..));
        new CustomerCenterRoot(1, kp0.c0(..), 0);
        return new CustomerCenterRoot(..);
    }

    public Object deserialize(Decoder p0) {
        CustomerCenterRoot$$serializer.deserialize(p0);
        return CustomerCenterRoot$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CustomerCenterRoot$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CustomerCenterRoot p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterRoot$$serializer.getDescriptor();
        p0.a(CustomerCenterRoot$$serializer.getDescriptor(..));
        CustomerCenterRoot.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CustomerCenterRoot$$serializer.getDescriptor(..));
        Encoder.a(..).b(CustomerCenterRoot$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CustomerCenterRoot$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.CustomerCenterRoot$Companion
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class CustomerCenterRoot$Companion {
    private CustomerCenterRoot$Companion() {
        new Object();
        return;
    }

    public CustomerCenterRoot$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterRoot$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CustomerCenterRoot$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.Resumable$DefaultImpls
// ============================================================
package com.revenuecat.purchases.customercenter;

public final class Resumable$DefaultImpls {
    public static void invoke(Resumable p0, boolean p1) {
        Resumable.access$invoke$jd(p0, p1);
        return;
    }

    public static void invoke$default(Resumable p0, boolean p1, int p2, Object p3) {
        Resumable.invoke$default(p0, p1, p2, p3);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.ScreenOfferingExtensionsKt$resolveOffering$1
// ============================================================
package com.revenuecat.purchases.customercenter;

final class ScreenOfferingExtensionsKt$resolveOffering$1 extends Lambda {
    public static final ScreenOfferingExtensionsKt$resolveOffering$1 INSTANCE;

    static <clinit>() {
        new ScreenOfferingExtensionsKt$resolveOffering$1();
        INSTANCE = new ScreenOfferingExtensionsKt$resolveOffering$1(..);
        return;
    }

    public ScreenOfferingExtensionsKt$resolveOffering$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        ScreenOfferingExtensionsKt$resolveOffering$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.ScreenOfferingExtensionsKt$resolveOffering$2
// ============================================================
package com.revenuecat.purchases.customercenter;

final class ScreenOfferingExtensionsKt$resolveOffering$2 extends Lambda {
    final Function1 $onSuccess;
    final CustomerCenterConfigData$ScreenOffering $screenOffering;

    public ScreenOfferingExtensionsKt$resolveOffering$2(CustomerCenterConfigData$ScreenOffering p0, Function1 p1) {
        $screenOffering = p0;
        $onSuccess = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        ScreenOfferingExtensionsKt$resolveOffering$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Offerings p0) {
        p0.getClass();
        $screenOffering.getType();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_30;
        if (if-ne(Enum.ordinal(..), 2)) goto L_2c;
        $screenOffering.getOfferingId();
        if (if-eqz(CustomerCenterConfigData$ScreenOffering.getOfferingId(..))) goto L_2a;
        p0.getAll();
        Offerings.getAll(..).get(CustomerCenterConfigData$ScreenOffering.getOfferingId(..));
      L_2a:
      L_2c:
        ra0.d();
        return;
      L_30:
        0.getCurrent();
      L_34:
        $onSuccess.invoke(Offerings.getCurrent(..));
        return;
    }

}

