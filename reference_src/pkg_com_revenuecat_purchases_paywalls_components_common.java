// Package bundle: com.revenuecat.purchases.paywalls.components.common (139 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public abstract class Background {
    public static final Background$Companion Companion;

    static <clinit>() {
        Companion = Background$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.BackgroundDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class BackgroundDeserializer extends SealedDeserializerWithDefault {
    public static final BackgroundDeserializer INSTANCE;

    static <clinit>() {
        new BackgroundDeserializer();
        INSTANCE = new BackgroundDeserializer(..);
        return;
    }

    private BackgroundDeserializer() {
        new Pair("color", BackgroundDeserializer$1.INSTANCE);
        new Pair("image", BackgroundDeserializer$2.INSTANCE);
        new Pair("video", BackgroundDeserializer$3.INSTANCE);
        c.f(Pair.<init>(..));
        new SealedDeserializerWithDefault("Background", c.f(..), BackgroundDeserializer$4.INSTANCE, 0, 8, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride {
    private static final SerialDescriptor $cachedDescriptor;
    private static final KSerializer[] $childSerializers;
    public static final ComponentOverride$Companion Companion;
    private final List conditions;
    private final PartialComponent properties;

    static <clinit>() {
        new ComponentOverride$Companion(0);
        Companion = new ComponentOverride$Companion(..);
        new ep(ConditionSerializer.INSTANCE, 0);
        $childSerializers = v4;
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.ComponentOverride", 0, 2);
        PluginGeneratedSerialDescriptor.j("conditions", 0);
        PluginGeneratedSerialDescriptor.j("properties", 0);
        $cachedDescriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    public ComponentOverride(int p0, List p1, PartialComponent p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        conditions = p1;
        properties = p2;
        return;
      L_d:
        de4.H(p0, 3, ComponentOverride.$cachedDescriptor);
        throw 0;
    }

    public ComponentOverride(List p0, PartialComponent p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        conditions = p0;
        properties = p1;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ComponentOverride.$childSerializers;
    }

    public static final void write$Self$purchases_defaultsRelease(ComponentOverride p0, lp0 p1, SerialDescriptor p2, KSerializer p3) {
        p1.V(p2, 0, ComponentOverride.$childSerializers, conditions);
        p1.V(p2, 1, p3, properties);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(conditions, conditions);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(properties, properties);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final List getConditions() {
        return conditions;
    }

    public final PartialComponent getProperties() {
        return properties;
    }

    public int hashCode() {
        conditions.hashCode();
        properties.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ComponentOverride(conditions=");
        new StringBuilder(..).append(conditions);
        new StringBuilder(..).append(", properties=");
        new StringBuilder(..).append(properties);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentsConfig
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentsConfig {
    public static final ComponentsConfig$Companion Companion;
    private final PaywallComponentsConfig base;

    static <clinit>() {
        new ComponentsConfig$Companion(0);
        Companion = new ComponentsConfig$Companion(..);
        return;
    }

    public ComponentsConfig(int p0, PaywallComponentsConfig p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        base = p1;
        return;
      L_b:
        ComponentsConfig$$serializer.getDescriptor();
        de4.H(p0, 1, ComponentsConfig$$serializer.getDescriptor(..));
        throw 0;
    }

    public ComponentsConfig(PaywallComponentsConfig p0) {
        p0.getClass();
        new Object();
        base = p0;
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ComponentsConfig p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, PaywallComponentsConfig$$serializer.INSTANCE, base);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(base, base);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final PaywallComponentsConfig getBase() {
        return base;
    }

    public int hashCode() {
        base.hashCode();
        return PaywallComponentsConfig.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ComponentsConfig(base=");
        new StringBuilder(..).append(base);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ConditionSerializer extends SealedDeserializerWithDefault {
    public static final ConditionSerializer INSTANCE;

    static <clinit>() {
        new ConditionSerializer();
        INSTANCE = new ConditionSerializer(..);
        return;
    }

    private ConditionSerializer() {
        new Pair("compact", ConditionSerializer$1.INSTANCE);
        new Pair("medium", ConditionSerializer$2.INSTANCE);
        new Pair("expanded", ConditionSerializer$3.INSTANCE);
        new Pair("intro_offer", ConditionSerializer$4.INSTANCE);
        new Pair("intro_offer_condition", ConditionSerializer$5.INSTANCE);
        new Pair("multiple_intro_offers", ConditionSerializer$6.INSTANCE);
        new Pair("selected", ConditionSerializer$7.INSTANCE);
        new Pair("promo_offer", ConditionSerializer$8.INSTANCE);
        new Pair("promo_offer_condition", ConditionSerializer$9.INSTANCE);
        new Pair("selected_package_condition", ConditionSerializer$10.INSTANCE);
        new Pair("variable_condition", ConditionSerializer$11.INSTANCE);
        new Pair("state_condition", ConditionSerializer$12.INSTANCE);
        c.f(Pair.<init>(..));
        new SealedDeserializerWithDefault("Condition", c.f(..), ConditionSerializer$13.INSTANCE, 0, 8, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ExitOffer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ExitOffer {
    public static final ExitOffer$Companion Companion;
    private final String offeringId;

    static <clinit>() {
        new ExitOffer$Companion(0);
        Companion = new ExitOffer$Companion(..);
        return;
    }

    public ExitOffer(int p0, String p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        offeringId = p1;
        return;
      L_b:
        ExitOffer$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 1, ExitOffer$$serializer.getDescriptor(..));
        throw 0;
    }

    public ExitOffer(String p0) {
        p0.getClass();
        new Object();
        offeringId = p0;
        return;
    }

    public static void getOfferingId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ExitOffer p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, offeringId);
        return;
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
        new StringBuilder("ExitOffer(offeringId=");
        sx2.r(new StringBuilder(..), offeringId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ExitOffers
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ExitOffers {
    public static final ExitOffers$Companion Companion;
    private final ExitOffer dismiss;

    static <clinit>() {
        new ExitOffers$Companion(0);
        Companion = new ExitOffers$Companion(..);
        return;
    }

    public ExitOffers() {
        new ExitOffers(0, 1, 0);
        return;
    }

    public ExitOffers(int p0, ExitOffer p1, ih5 p2) {
        new Object();
        if (if-nez(p0)) goto L_b;
        dismiss = 0;
        return;
      L_b:
        dismiss = p1;
        return;
    }

    public ExitOffers(ExitOffer p0) {
        new Object();
        dismiss = p0;
        return;
    }

    public ExitOffers(ExitOffer p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new ExitOffers(0);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ExitOffers p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(dismiss)) goto L_13;
      L_b:
        p1.A(p2, 0, ExitOffer$$serializer.INSTANCE, dismiss);
      L_13:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(dismiss, dismiss);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final ExitOffer getDismiss() {
        return dismiss;
    }

    public int hashCode() {
        if (if-nez(dismiss)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return ExitOffer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ExitOffers(dismiss=");
        new StringBuilder(..).append(dismiss);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocaleId
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocaleId {
    public static final LocaleId$Companion Companion;
    private final String value;

    static <clinit>() {
        new LocaleId$Companion(0);
        Companion = new LocaleId$Companion(..);
        return;
    }

    private LocaleId(String p0) {
        new Object();
        value = p0;
        return;
    }

    public static final LocaleId box-impl(String p0) {
        new LocaleId(p0);
        return new LocaleId(..);
    }

    public static String constructor-impl(String p0) {
        p0.getClass();
        return p0;
    }

    public static boolean equals-impl(String p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        p1.unbox-impl();
        Intrinsics.c(p0, LocaleId.unbox-impl(..));
        if (if-nez(Intrinsics.c(..))) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public static final boolean equals-impl0(String p0, String p1) {
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public static int hashCode-impl(String p0) {
        p0.hashCode();
        return String.hashCode(..);
    }

    public static String toString-impl(String p0) {
        xp5.i(41, "LocaleId(value=", p0);
        return xp5.i(..);
    }

    public boolean equals(Object p0) {
        LocaleId.equals-impl(value, p0);
        return LocaleId.equals-impl(..);
    }

    public final String getValue() {
        return value;
    }

    public int hashCode() {
        LocaleId.hashCode-impl(value);
        return LocaleId.hashCode-impl(..);
    }

    public String toString() {
        LocaleId.toString-impl(value);
        return LocaleId.toString-impl(..);
    }

    public final String unbox-impl() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationData
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public abstract class LocalizationData {
    public static final LocalizationData$Companion Companion;

    static <clinit>() {
        Companion = LocalizationData$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationDataSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class LocalizationDataSerializer {
    public static final LocalizationDataSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new LocalizationDataSerializer();
        INSTANCE = new LocalizationDataSerializer(..);
        vb4.m("LocalizationData", po4.c, 0);
        descriptor = vb4.m(..);
        return;
    }

    private LocalizationDataSerializer() {
        new Object();
        return;
    }

    public static void getDescriptor$annotations() {
        return;
    }

    public LocalizationData deserialize(Decoder p0) {
        p0.getClass();
        LocalizationData$Text.Companion.serializer();
        p0.v(LocalizationData$Text$Companion.serializer(..));
        return Decoder.v(..);
        LocalizationData$Image.Companion.serializer();
        p0.v(LocalizationData$Image$Companion.serializer(..));
        return Decoder.v(..);
    }

    public Object deserialize(Decoder p0) {
        LocalizationDataSerializer.deserialize(p0);
        return LocalizationDataSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return LocalizationDataSerializer.descriptor;
    }

    public void serialize(Encoder p0, LocalizationData p1) {
        p0.getClass();
        p1.getClass();
        new IllegalStateException("Serialization is not implemented as it is not (yet) needed.");
        throw new IllegalStateException(..);
    }

    public void serialize(Encoder p0, Object p1) {
        LocalizationDataSerializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationKey
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationKey {
    public static final LocalizationKey$Companion Companion;
    private final String value;

    static <clinit>() {
        new LocalizationKey$Companion(0);
        Companion = new LocalizationKey$Companion(..);
        return;
    }

    private LocalizationKey(String p0) {
        new Object();
        value = p0;
        return;
    }

    public static final LocalizationKey box-impl(String p0) {
        new LocalizationKey(p0);
        return new LocalizationKey(..);
    }

    public static String constructor-impl(String p0) {
        p0.getClass();
        return p0;
    }

    public static boolean equals-impl(String p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        p1.unbox-impl();
        Intrinsics.c(p0, LocalizationKey.unbox-impl(..));
        if (if-nez(Intrinsics.c(..))) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public static final boolean equals-impl0(String p0, String p1) {
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public static int hashCode-impl(String p0) {
        p0.hashCode();
        return String.hashCode(..);
    }

    public static String toString-impl(String p0) {
        xp5.i(41, "LocalizationKey(value=", p0);
        return xp5.i(..);
    }

    public boolean equals(Object p0) {
        LocalizationKey.equals-impl(value, p0);
        return LocalizationKey.equals-impl(..);
    }

    public final String getValue() {
        return value;
    }

    public int hashCode() {
        LocalizationKey.hashCode-impl(value);
        return LocalizationKey.hashCode-impl(..);
    }

    public String toString() {
        LocalizationKey.toString-impl(value);
        return LocalizationKey.toString-impl(..);
    }

    public final String unbox-impl() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizedVariableLocalizationKeyMapSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizedVariableLocalizationKeyMapSerializer {
    public static final LocalizedVariableLocalizationKeyMapSerializer INSTANCE;
    private static final KSerializer delegate;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new LocalizedVariableLocalizationKeyMapSerializer();
        INSTANCE = new LocalizedVariableLocalizationKeyMapSerializer(..);
        LocaleId.Companion.serializer();
        np3.e(LocaleId$Companion.serializer(..), VariableLocalizationKeyMapSerializer.INSTANCE);
        delegate = np3.e(..);
        descriptor = d;
        return;
    }

    private LocalizedVariableLocalizationKeyMapSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        LocalizedVariableLocalizationKeyMapSerializer.deserialize(p0);
        return LocalizedVariableLocalizationKeyMapSerializer.deserialize(..);
    }

    public Map deserialize(Decoder p0) {
        p0.getClass();
        KSerializer.deserialize(p0);
        return KSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return LocalizedVariableLocalizationKeyMapSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        LocalizedVariableLocalizationKeyMapSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, Map p1) {
        p0.getClass();
        p1.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.PaywallComponentsConfig
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class PaywallComponentsConfig {
    public static final PaywallComponentsConfig$Companion Companion;
    private final Background background;
    private final HeaderComponent header;
    private final StackComponent stack;
    private final StickyFooterComponent stickyFooter;

    static <clinit>() {
        new PaywallComponentsConfig$Companion(0);
        Companion = new PaywallComponentsConfig$Companion(..);
        return;
    }

    public PaywallComponentsConfig(int p0, StackComponent p1, Background p2, StickyFooterComponent p3, HeaderComponent p4, ih5 p5) {
        if (if-ne(3, p5)) goto L_20;
        new Object();
        stack = p1;
        background = p2;
        if (if-nez(p1)) goto L_14;
        stickyFooter = 0;
      L_14:
        stickyFooter = p3;
      L_16:
        if (if-nez(p0)) goto L_1d;
        header = 0;
        return;
      L_1d:
        header = p4;
        return;
      L_20:
        PaywallComponentsConfig$$serializer.getDescriptor();
        de4.H(p0, 3, PaywallComponentsConfig$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallComponentsConfig(StackComponent p0, Background p1, StickyFooterComponent p2, HeaderComponent p3) {
        p0.getClass();
        p1.getClass();
        new Object();
        stack = p0;
        background = p1;
        stickyFooter = p2;
        header = p3;
        return;
    }

    public PaywallComponentsConfig(StackComponent p0, Background p1, StickyFooterComponent p2, HeaderComponent p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p4)) goto L_b;
      L_b:
        new PaywallComponentsConfig(p0, p1, 0, 0);
        return;
    }

    public static void getStickyFooter$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallComponentsConfig p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, StackComponent$$serializer.INSTANCE, stack);
        p1.V(p2, 1, BackgroundDeserializer.INSTANCE, background);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_17;
      L_17:
        if (if-eqz(stickyFooter)) goto L_23;
      L_1b:
        p1.A(p2, 2, StickyFooterComponent$$serializer.INSTANCE, stickyFooter);
      L_23:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2a;
      L_2a:
        if (if-eqz(header)) goto L_36;
      L_2e:
        p1.A(p2, 3, HeaderComponent$$serializer.INSTANCE, header);
      L_36:
        return;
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
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(stickyFooter, stickyFooter);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(header, header);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final Background getBackground() {
        return background;
    }

    public final HeaderComponent getHeader() {
        return header;
    }

    public final StackComponent getStack() {
        return stack;
    }

    public final StickyFooterComponent getStickyFooter() {
        return stickyFooter;
    }

    public int hashCode() {
        stack.hashCode();
        background.hashCode();
        if (if-nez(stickyFooter)) goto L_18;
      L_18:
        0.hashCode();
      L_1c:
        if (if-nez(header)) goto L_24;
      L_24:
        header.hashCode();
      L_28:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PaywallComponentsConfig(stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(", background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", stickyFooter=");
        new StringBuilder(..).append(stickyFooter);
        new StringBuilder(..).append(", header=");
        new StringBuilder(..).append(header);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.PaywallComponentsData
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class PaywallComponentsData {
    private static final KSerializer[] $childSerializers;
    public static final PaywallComponentsData$Companion Companion;
    private final URL assetBaseURL;
    private final boolean automaticallyScaleFontSize;
    private final ComponentsConfig componentsConfig;
    private final Map componentsLocalizations;
    private final String defaultLocaleIdentifier;
    private final ExitOffers exitOffers;
    private final String id;
    private final ProductChangeConfig productChangeConfig;
    private final int revision;
    private final Map stateDeclarations;
    private final String templateName;
    private final List zeroDecimalPlaceCountries;

    static <clinit>() {
        new PaywallComponentsData$Companion(0);
        Companion = new PaywallComponentsData$Companion(..);
        new kb2(LocalizationKey$$serializer.INSTANCE, LocalizationDataSerializer.INSTANCE, 1);
        new kb2(LocaleId$$serializer.INSTANCE, new kb2(..), 1);
        $childSerializers = 12;
        return;
    }

    private PaywallComponentsData(int p0, String p1, String p2, URL p3, ComponentsConfig p4, Map p5, String p6, int p7, List p8, ExitOffers p9, ProductChangeConfig p10, boolean p11, Map p12, ih5 p13) {
        if (if-ne(62, v0)) goto L_5a;
        new Object();
        if (if-nez(v0)) goto L_11;
        id = 0;
      L_11:
        id = p1;
      L_13:
        templateName = p2;
        assetBaseURL = p3;
        componentsConfig = p4;
        componentsLocalizations = p5;
        defaultLocaleIdentifier = p6;
        if (if-nez(p1)) goto L_25;
        revision = 0;
      L_25:
        revision = p7;
      L_27:
        if (if-nez(0)) goto L_30;
        zeroDecimalPlaceCountries = EmptyList.d;
      L_30:
        zeroDecimalPlaceCountries = p8;
      L_32:
        if (if-nez(EmptyList.d)) goto L_39;
        exitOffers = 0;
      L_39:
        exitOffers = p9;
      L_3b:
        if (if-nez(EmptyList.d)) goto L_42;
        productChangeConfig = 0;
      L_42:
        productChangeConfig = p10;
      L_44:
        if (if-nez(EmptyList.d)) goto L_4c;
        automaticallyScaleFontSize = 1;
      L_4c:
        automaticallyScaleFontSize = p11;
      L_4e:
        if (if-nez(p0)) goto L_55;
        stateDeclarations = 0;
        return;
      L_55:
        stateDeclarations = p12;
        return;
      L_5a:
        PaywallComponentsData$$serializer.getDescriptor();
        de4.H(p12, 62, PaywallComponentsData$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallComponentsData(int p0, String p1, String p2, URL p3, ComponentsConfig p4, Map p5, String p6, int p7, List p8, ExitOffers p9, ProductChangeConfig p10, boolean p11, Map p12, ih5 p13, DefaultConstructorMarker p14) {
        new PaywallComponentsData(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    private PaywallComponentsData(String p0, String p1, URL p2, ComponentsConfig p3, Map p4, String p5, int p6, List p7, ExitOffers p8, ProductChangeConfig p9, boolean p10, Map p11) {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p7.getClass();
        new Object();
        id = p0;
        templateName = p1;
        assetBaseURL = p2;
        componentsConfig = p3;
        componentsLocalizations = p4;
        defaultLocaleIdentifier = p5;
        revision = p6;
        zeroDecimalPlaceCountries = p7;
        exitOffers = p8;
        productChangeConfig = p9;
        automaticallyScaleFontSize = p10;
        stateDeclarations = p11;
        return;
    }

    public PaywallComponentsData(String p0, String p1, URL p2, ComponentsConfig p3, Map p4, String p5, int p6, List p7, ExitOffers p8, ProductChangeConfig p9, boolean p10, Map p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(p13)) goto L_6;
      L_6:
        if (if-eqz(p13)) goto L_b;
      L_b:
        if (if-eqz(p13)) goto L_11;
      L_11:
        if (if-eqz(p13)) goto L_16;
      L_16:
        if (if-eqz(p13)) goto L_1b;
      L_1b:
        if (if-eqz(p13)) goto L_20;
      L_20:
        if (if-eqz(p12)) goto L_25;
      L_25:
        new PaywallComponentsData(0, p1, p2, p3, p4, p5, 0, EmptyList.d, 0, 0, 1, 0, 0);
        return;
    }

    public PaywallComponentsData(String p0, String p1, URL p2, ComponentsConfig p3, Map p4, String p5, int p6, List p7, ExitOffers p8, ProductChangeConfig p9, boolean p10, Map p11, DefaultConstructorMarker p12) {
        new PaywallComponentsData(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return PaywallComponentsData.$childSerializers;
    }

    public static void getAssetBaseURL$annotations() {
        return;
    }

    public static void getAutomaticallyScaleFontSize$annotations() {
        return;
    }

    public static void getComponentsConfig$annotations() {
        return;
    }

    public static void getComponentsLocalizations$annotations() {
        return;
    }

    public static void getDefaultLocaleIdentifier-uqtKvyA$annotations() {
        return;
    }

    public static void getExitOffers$annotations() {
        return;
    }

    public static void getProductChangeConfig$annotations() {
        return;
    }

    public static void getStateDeclarations$annotations() {
        return;
    }

    public static void getTemplateName$annotations() {
        return;
    }

    public static void getZeroDecimalPlaceCountries$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallComponentsData p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9;
      L_9:
        if (if-eqz(id)) goto L_15;
      L_d:
        p1.A(p2, 0, bw5.a, id);
      L_15:
        p1.U(p2, 1, templateName);
        p1.V(p2, 2, URLSerializer.INSTANCE, assetBaseURL);
        p1.V(p2, 3, ComponentsConfig$$serializer.INSTANCE, componentsConfig);
        p1.V(p2, 4, PaywallComponentsData.$childSerializers, componentsLocalizations);
        LocaleId.box-impl(defaultLocaleIdentifier);
        p1.V(p2, 5, LocaleId$$serializer.INSTANCE, LocaleId.box-impl(..));
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_48;
      L_48:
        if (if-eqz(revision)) goto L_52;
      L_4c:
        p1.N(6, revision, p2);
      L_52:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_59;
      L_59:
        Intrinsics.c(zeroDecimalPlaceCountries, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
      L_63:
        p1.V(p2, 7, GoogleListSerializer.INSTANCE, zeroDecimalPlaceCountries);
      L_6b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_72;
      L_72:
        if (if-eqz(exitOffers)) goto L_7f;
      L_76:
        p1.A(p2, 8, ExitOffers$$serializer.INSTANCE, exitOffers);
      L_7f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_86;
      L_86:
        if (if-eqz(productChangeConfig)) goto L_93;
      L_8a:
        p1.A(p2, 9, ProductChangeConfigSerializer.INSTANCE, productChangeConfig);
      L_93:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9a;
      L_9a:
        if (if-eq(automaticallyScaleFontSize, 1)) goto L_a5;
      L_9e:
        p1.T(p2, 10, automaticallyScaleFontSize);
      L_a5:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_ac;
      L_ac:
        if (if-eqz(stateDeclarations)) goto L_b9;
      L_b0:
        p1.A(p2, 11, StateDeclarationMapSerializer.INSTANCE, stateDeclarations);
      L_b9:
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
        Intrinsics.c(templateName, templateName);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(assetBaseURL, assetBaseURL);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(componentsConfig, componentsConfig);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(componentsLocalizations, componentsLocalizations);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        LocaleId.equals-impl0(defaultLocaleIdentifier, defaultLocaleIdentifier);
        if (if-nez(LocaleId.equals-impl0(..))) goto L_4e;
        return 0;
      L_4e:
        if (if-eq(revision, revision)) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(zeroDecimalPlaceCountries, zeroDecimalPlaceCountries);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(exitOffers, exitOffers);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(productChangeConfig, productChangeConfig);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        if (if-eq(automaticallyScaleFontSize, automaticallyScaleFontSize)) goto L_7d;
        return 0;
      L_7d:
        Intrinsics.c(stateDeclarations, stateDeclarations);
        if (if-nez(Intrinsics.c(..))) goto L_88;
        return 0;
      L_88:
        return 1;
    }

    public final URL getAssetBaseURL() {
        return assetBaseURL;
    }

    public final boolean getAutomaticallyScaleFontSize() {
        return automaticallyScaleFontSize;
    }

    public final ComponentsConfig getComponentsConfig() {
        return componentsConfig;
    }

    public final Map getComponentsLocalizations() {
        return componentsLocalizations;
    }

    public final String getDefaultLocaleIdentifier-uqtKvyA() {
        return defaultLocaleIdentifier;
    }

    public final ExitOffers getExitOffers() {
        return exitOffers;
    }

    public final String getId() {
        return id;
    }

    public final ProductChangeConfig getProductChangeConfig() {
        return productChangeConfig;
    }

    public final int getRevision() {
        return revision;
    }

    public final Map getStateDeclarations() {
        return stateDeclarations;
    }

    public final String getTemplateName() {
        return templateName;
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
        assetBaseURL.hashCode();
        componentsConfig.hashCode();
        xp5.h(componentsLocalizations, ComponentsConfig.hashCode(..), 31);
        LocaleId.hashCode-impl(defaultLocaleIdentifier);
        xp5.d(LocaleId.hashCode-impl(..), 31, zeroDecimalPlaceCountries);
        if (if-nez(exitOffers)) goto L_42;
      L_42:
        0.hashCode();
      L_46:
        if (if-nez(productChangeConfig)) goto L_4e;
      L_4e:
        0.hashCode();
      L_52:
        xp5.e(xp5.d(..), 31, automaticallyScaleFontSize);
        if (if-nez(stateDeclarations)) goto L_5f;
      L_5f:
        stateDeclarations.hashCode();
      L_63:
        return xp5.e(..);
    }

    public String toString() {
        new StringBuilder("PaywallComponentsData(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", templateName=");
        new StringBuilder(..).append(templateName);
        new StringBuilder(..).append(", assetBaseURL=");
        new StringBuilder(..).append(assetBaseURL);
        new StringBuilder(..).append(", componentsConfig=");
        new StringBuilder(..).append(componentsConfig);
        new StringBuilder(..).append(", componentsLocalizations=");
        new StringBuilder(..).append(componentsLocalizations);
        new StringBuilder(..).append(", defaultLocaleIdentifier=");
        LocaleId.toString-impl(defaultLocaleIdentifier);
        new StringBuilder(..).append(LocaleId.toString-impl(..));
        new StringBuilder(..).append(", revision=");
        new StringBuilder(..).append(revision);
        new StringBuilder(..).append(", zeroDecimalPlaceCountries=");
        new StringBuilder(..).append(zeroDecimalPlaceCountries);
        new StringBuilder(..).append(", exitOffers=");
        new StringBuilder(..).append(exitOffers);
        new StringBuilder(..).append(", productChangeConfig=");
        new StringBuilder(..).append(productChangeConfig);
        new StringBuilder(..).append(", automaticallyScaleFontSize=");
        new StringBuilder(..).append(automaticallyScaleFontSize);
        new StringBuilder(..).append(", stateDeclarations=");
        xp5.o(new StringBuilder(..), stateDeclarations, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ProductChangeConfig
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ProductChangeConfig {
    public static final ProductChangeConfig$Companion Companion;
    private final StoreReplacementMode downgradeReplacementMode;
    private final StoreReplacementMode upgradeReplacementMode;

    static <clinit>() {
        new ProductChangeConfig$Companion(0);
        Companion = new ProductChangeConfig$Companion(..);
        return;
    }

    public ProductChangeConfig() {
        new ProductChangeConfig(0, 0, 3, 0);
        return;
    }

    public ProductChangeConfig(int p0, StoreReplacementMode p1, StoreReplacementMode p2, ih5 p3) {
        new Object();
        if (if-nez(p3)) goto L_9;
      L_9:
        upgradeReplacementMode = StoreReplacementMode.CHARGE_PRORATED_PRICE;
        if (if-nez(p0)) goto L_14;
        downgradeReplacementMode = StoreReplacementMode.DEFERRED;
        return;
      L_14:
        downgradeReplacementMode = p2;
        return;
    }

    public ProductChangeConfig(StoreReplacementMode p0, StoreReplacementMode p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        upgradeReplacementMode = p0;
        downgradeReplacementMode = p1;
        return;
    }

    public ProductChangeConfig(StoreReplacementMode p0, StoreReplacementMode p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        if (if-eqz(p2)) goto L_c;
      L_c:
        new ProductChangeConfig(StoreReplacementMode.CHARGE_PRORATED_PRICE, StoreReplacementMode.DEFERRED);
        return;
    }

    public static void getDowngradeReplacementMode$annotations() {
        return;
    }

    public static void getUpgradeReplacementMode$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ProductChangeConfig p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        Intrinsics.c(upgradeReplacementMode, StoreReplacementMode.CHARGE_PRORATED_PRICE);
        if (if-nez(Intrinsics.c(..))) goto L_19;
      L_11:
        p1.V(p2, 0, UpgradeReplacementModeDeserializer.INSTANCE, upgradeReplacementMode);
      L_19:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_20;
      L_20:
        Intrinsics.c(downgradeReplacementMode, StoreReplacementMode.DEFERRED);
        if (if-nez(Intrinsics.c(..))) goto L_32;
      L_2a:
        p1.V(p2, 1, DowngradeReplacementModeDeserializer.INSTANCE, downgradeReplacementMode);
      L_32:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(upgradeReplacementMode, upgradeReplacementMode);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(downgradeReplacementMode, downgradeReplacementMode);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final StoreReplacementMode getDowngradeReplacementMode() {
        return downgradeReplacementMode;
    }

    public final StoreReplacementMode getUpgradeReplacementMode() {
        return upgradeReplacementMode;
    }

    public int hashCode() {
        upgradeReplacementMode.hashCode();
        downgradeReplacementMode.hashCode();
        return StoreReplacementMode.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ProductChangeConfig(upgradeReplacementMode=");
        new StringBuilder(..).append(upgradeReplacementMode);
        new StringBuilder(..).append(", downgradeReplacementMode=");
        new StringBuilder(..).append(downgradeReplacementMode);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ProductChangeConfigSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ProductChangeConfigSerializer extends EmptyObjectToNullSerializer {
    public static final ProductChangeConfigSerializer INSTANCE;

    static <clinit>() {
        new ProductChangeConfigSerializer();
        INSTANCE = new ProductChangeConfigSerializer(..);
        return;
    }

    private ProductChangeConfigSerializer() {
        ProductChangeConfig.Companion.serializer();
        new EmptyObjectToNullSerializer(ProductChangeConfig$Companion.serializer(..), 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.PromoOfferConfig
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class PromoOfferConfig {
    public static final PromoOfferConfig$Companion Companion;
    private final String offerId;

    static <clinit>() {
        new PromoOfferConfig$Companion(0);
        Companion = new PromoOfferConfig$Companion(..);
        return;
    }

    public PromoOfferConfig(int p0, String p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        offerId = p1;
        return;
      L_b:
        PromoOfferConfig$$serializer.getDescriptor();
        de4.H(p0, 1, PromoOfferConfig$$serializer.getDescriptor(..));
        throw 0;
    }

    public PromoOfferConfig(String p0) {
        p0.getClass();
        new Object();
        offerId = p0;
        return;
    }

    public static void getOfferId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PromoOfferConfig p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, offerId);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(offerId, offerId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getOfferId() {
        return offerId;
    }

    public int hashCode() {
        offerId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PromoOfferConfig(offerId=");
        sx2.r(new StringBuilder(..), offerId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ResilientPromoOfferConfigSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ResilientPromoOfferConfigSerializer extends EmptyObjectToNullSerializer {
    public static final ResilientPromoOfferConfigSerializer INSTANCE;

    static <clinit>() {
        new ResilientPromoOfferConfigSerializer();
        INSTANCE = new ResilientPromoOfferConfigSerializer(..);
        return;
    }

    private ResilientPromoOfferConfigSerializer() {
        PromoOfferConfig.Companion.serializer();
        new EmptyObjectToNullSerializer(PromoOfferConfig$Companion.serializer(..), 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateDeclaration
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateDeclaration {
    public static final StateDeclaration$Companion Companion;
    private final d defaultValue;
    private final StateDeclaration$ValueType type;

    static <clinit>() {
        new StateDeclaration$Companion(0);
        Companion = new StateDeclaration$Companion(..);
        return;
    }

    public StateDeclaration(int p0, StateDeclaration$ValueType p1, d p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        type = p1;
        defaultValue = p2;
        return;
      L_d:
        StateDeclaration$$serializer.getDescriptor();
        de4.H(p0, 3, StateDeclaration$$serializer.getDescriptor(..));
        throw 0;
    }

    public StateDeclaration(StateDeclaration$ValueType p0, d p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        type = p0;
        defaultValue = p1;
        return;
    }

    public static void getDefaultValue$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(StateDeclaration p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ValueTypeSerializer.INSTANCE, type);
        p1.V(p2, 1, sw2.a, defaultValue);
        return;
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
        Intrinsics.c(defaultValue, defaultValue);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final d getDefaultValue() {
        return defaultValue;
    }

    public final StateDeclaration$ValueType getType() {
        return type;
    }

    public int hashCode() {
        type.hashCode();
        defaultValue.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("StateDeclaration(type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", defaultValue=");
        new StringBuilder(..).append(defaultValue);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateDeclarationMapSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateDeclarationMapSerializer {
    public static final StateDeclarationMapSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new StateDeclarationMapSerializer();
        INSTANCE = new StateDeclarationMapSerializer(..);
        c.Companion.serializer();
        JsonObject$Companion.serializer(..).getDescriptor();
        descriptor = kh5.getDescriptor(..);
        return;
    }

    private StateDeclarationMapSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        StateDeclarationMapSerializer.deserialize(p0);
        return StateDeclarationMapSerializer.deserialize(..);
    }

    public Map deserialize(Decoder p0) {
        p0.getClass();
        if (if-eqz(this)) goto L_b;
      L_b:
      L_c:
        if (if-nez(0)) goto L_13;
        c.c();
        return c.c(..);
      L_13:
        0.k();
        if (if-eqz(v1)) goto L_1e;
      L_1e:
      L_1f:
        if (if-nez(0)) goto L_26;
        c.c();
        return c.c(..);
      L_26:
        new ArrayList();
        d.entrySet();
        Map.entrySet(..).iterator();
      L_35:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_78;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        0.d();
        StateDeclaration.Companion.serializer();
        qv2.d(..).a(StateDeclaration$Companion.serializer(..), Map$Entry.getValue(..));
        xu2.a(..).getDefaultValue();
        if (if-nez(StateDeclaration.getDefaultValue(..))) goto L_68;
      L_68:
      L_69:
        if (if-eqz(0)) goto L_71;
        new Pair(Map$Entry.getKey(..), 0);
      L_71:
      L_72:
        if (if-eqz(0)) goto L_35;
        new ArrayList(..).add(0);
      L_78:
        c.o(new ArrayList(..));
        return c.o(..);
    }

    public SerialDescriptor getDescriptor() {
        return StateDeclarationMapSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        StateDeclarationMapSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new Error("Serialization is not implemented because it is not needed.");
        throw new Error(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateUpdate
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public abstract class StateUpdate {
    public static final StateUpdate$Companion Companion;

    static <clinit>() {
        Companion = StateUpdate$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateUpdateSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateUpdateSerializer {
    public static final StateUpdateSerializer INSTANCE = null;
    private static final String KEY_SET = "set";
    private static final String KEY_TO = "to";
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new StateUpdateSerializer();
        INSTANCE = new StateUpdateSerializer(..);
        c.Companion.serializer();
        JsonObject$Companion.serializer(..).getDescriptor();
        descriptor = kh5.getDescriptor(..);
        return;
    }

    private StateUpdateSerializer() {
        new Object();
        return;
    }

    public StateUpdate deserialize(Decoder p0) {
        p0.getClass();
        if (if-eqz(this)) goto L_b;
      L_b:
      L_c:
        if (if-nez(0)) goto L_11;
        return StateUpdate$Unsupported.INSTANCE;
      L_11:
        0.k();
        if (if-eqz(0)) goto L_1c;
      L_1c:
      L_1d:
        if (if-nez(0)) goto L_22;
        return StateUpdate$Unsupported.INSTANCE;
      L_22:
        StateUpdate$Unsupported.INSTANCE.get("set");
        if (if-eqz(v1)) goto L_2f;
      L_2f:
      L_30:
        if (if-eqz(0)) goto L_75;
        0.b();
        if (if-eqz(d.b(..))) goto L_39;
      L_39:
      L_3a:
        if (if-eqz(0)) goto L_75;
        0.a();
        if (if-nez(d.a(..))) goto L_43;
      L_43:
        StateUpdate$Unsupported.INSTANCE.get("to");
        if (if-eqz("to")) goto L_50;
      L_50:
        if (if-nez(c.get(..))) goto L_55;
        return StateUpdate$Unsupported.INSTANCE;
      L_55:
        c.get(..).b();
        if (if-eqz(d.b(..))) goto L_6a;
        c.get(..).a();
        Intrinsics.c(d.a(..), "$value");
        if (if-eqz(Intrinsics.c(..))) goto L_6a;
      L_6a:
        new StateUpdateValue$Literal(c.get(..));
      L_6f:
        new StateUpdate$Set(d.a(..), new StateUpdateValue$Literal(..));
        return new StateUpdate$Set(..);
      L_75:
        return StateUpdate$Unsupported.INSTANCE;
    }

    public Object deserialize(Decoder p0) {
        StateUpdateSerializer.deserialize(p0);
        return StateUpdateSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return StateUpdateSerializer.descriptor;
    }

    public void serialize(Encoder p0, StateUpdate p1) {
        p0.getClass();
        p1.getClass();
        new Error("Serialization is not implemented because it is not needed.");
        throw new Error(..);
    }

    public void serialize(Encoder p0, Object p1) {
        StateUpdateSerializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateUpdateValue
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public abstract class StateUpdateValue {
    public static final StateUpdateValue$Companion Companion = null;
    public static final String PAYLOAD_REFERENCE_TOKEN = "$value";

    static <clinit>() {
        Companion = StateUpdateValue$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ValueTypeSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ValueTypeSerializer extends EnumDeserializerWithDefault {
    public static final ValueTypeSerializer INSTANCE;

    static <clinit>() {
        new ValueTypeSerializer();
        INSTANCE = new ValueTypeSerializer(..);
        return;
    }

    private ValueTypeSerializer() {
        new EnumDeserializerWithDefault(StateDeclaration$ValueType.UNKNOWN, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.VariableLocalizationKey
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class VariableLocalizationKey extends Enum {
    private static final VariableLocalizationKey[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final VariableLocalizationKey ANNUAL;
    public static final VariableLocalizationKey ANNUALLY;
    public static final VariableLocalizationKey ANNUAL_SHORT;
    public static final VariableLocalizationKey$Companion Companion;
    public static final VariableLocalizationKey DAILY;
    public static final VariableLocalizationKey DAY;
    public static final VariableLocalizationKey DAY_SHORT;
    public static final VariableLocalizationKey FREE_PRICE;
    public static final VariableLocalizationKey LIFETIME;
    public static final VariableLocalizationKey MONTH;
    public static final VariableLocalizationKey MONTHLY;
    public static final VariableLocalizationKey MONTH_SHORT;
    public static final VariableLocalizationKey NUM_DAYS_SHORT;
    public static final VariableLocalizationKey NUM_DAY_FEW;
    public static final VariableLocalizationKey NUM_DAY_MANY;
    public static final VariableLocalizationKey NUM_DAY_ONE;
    public static final VariableLocalizationKey NUM_DAY_OTHER;
    public static final VariableLocalizationKey NUM_DAY_TWO;
    public static final VariableLocalizationKey NUM_DAY_ZERO;
    public static final VariableLocalizationKey NUM_MONTHS_SHORT;
    public static final VariableLocalizationKey NUM_MONTH_FEW;
    public static final VariableLocalizationKey NUM_MONTH_MANY;
    public static final VariableLocalizationKey NUM_MONTH_ONE;
    public static final VariableLocalizationKey NUM_MONTH_OTHER;
    public static final VariableLocalizationKey NUM_MONTH_TWO;
    public static final VariableLocalizationKey NUM_MONTH_ZERO;
    public static final VariableLocalizationKey NUM_WEEKS_SHORT;
    public static final VariableLocalizationKey NUM_WEEK_FEW;
    public static final VariableLocalizationKey NUM_WEEK_MANY;
    public static final VariableLocalizationKey NUM_WEEK_ONE;
    public static final VariableLocalizationKey NUM_WEEK_OTHER;
    public static final VariableLocalizationKey NUM_WEEK_TWO;
    public static final VariableLocalizationKey NUM_WEEK_ZERO;
    public static final VariableLocalizationKey NUM_YEARS_SHORT;
    public static final VariableLocalizationKey NUM_YEAR_FEW;
    public static final VariableLocalizationKey NUM_YEAR_MANY;
    public static final VariableLocalizationKey NUM_YEAR_ONE;
    public static final VariableLocalizationKey NUM_YEAR_OTHER;
    public static final VariableLocalizationKey NUM_YEAR_TWO;
    public static final VariableLocalizationKey NUM_YEAR_ZERO;
    public static final VariableLocalizationKey PERCENT;
    public static final VariableLocalizationKey WEEK;
    public static final VariableLocalizationKey WEEKLY;
    public static final VariableLocalizationKey WEEK_SHORT;
    public static final VariableLocalizationKey YEAR;
    public static final VariableLocalizationKey YEARLY;
    public static final VariableLocalizationKey YEAR_SHORT;

    private static final VariableLocalizationKey[] $values() {
        return v0;
    }

    static <clinit>() {
        new VariableLocalizationKey("DAY", 0);
        DAY = new VariableLocalizationKey(..);
        new VariableLocalizationKey("DAILY", 1);
        DAILY = new VariableLocalizationKey(..);
        new VariableLocalizationKey("DAY_SHORT", 2);
        DAY_SHORT = new VariableLocalizationKey(..);
        new VariableLocalizationKey("WEEK", 3);
        WEEK = new VariableLocalizationKey(..);
        new VariableLocalizationKey("WEEKLY", 4);
        WEEKLY = new VariableLocalizationKey(..);
        new VariableLocalizationKey("WEEK_SHORT", 5);
        WEEK_SHORT = new VariableLocalizationKey(..);
        new VariableLocalizationKey("MONTH", 6);
        MONTH = new VariableLocalizationKey(..);
        new VariableLocalizationKey("MONTHLY", 7);
        MONTHLY = new VariableLocalizationKey(..);
        new VariableLocalizationKey("MONTH_SHORT", 8);
        MONTH_SHORT = new VariableLocalizationKey(..);
        new VariableLocalizationKey("YEAR", 9);
        YEAR = new VariableLocalizationKey(..);
        new VariableLocalizationKey("YEARLY", 10);
        YEARLY = new VariableLocalizationKey(..);
        new VariableLocalizationKey("YEAR_SHORT", 11);
        YEAR_SHORT = new VariableLocalizationKey(..);
        new VariableLocalizationKey("ANNUAL", 12);
        ANNUAL = new VariableLocalizationKey(..);
        new VariableLocalizationKey("ANNUALLY", 13);
        ANNUALLY = new VariableLocalizationKey(..);
        new VariableLocalizationKey("ANNUAL_SHORT", 14);
        ANNUAL_SHORT = new VariableLocalizationKey(..);
        new VariableLocalizationKey("LIFETIME", 15);
        LIFETIME = new VariableLocalizationKey(..);
        new VariableLocalizationKey("FREE_PRICE", 16);
        FREE_PRICE = new VariableLocalizationKey(..);
        new VariableLocalizationKey("PERCENT", 17);
        PERCENT = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_DAY_ZERO", 18);
        NUM_DAY_ZERO = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_DAY_ONE", 19);
        NUM_DAY_ONE = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_DAY_TWO", 20);
        NUM_DAY_TWO = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_DAY_FEW", 21);
        NUM_DAY_FEW = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_DAY_MANY", 22);
        NUM_DAY_MANY = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_DAY_OTHER", 23);
        NUM_DAY_OTHER = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_WEEK_ZERO", 24);
        NUM_WEEK_ZERO = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_WEEK_ONE", 25);
        NUM_WEEK_ONE = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_WEEK_TWO", 26);
        NUM_WEEK_TWO = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_WEEK_FEW", 27);
        NUM_WEEK_FEW = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_WEEK_MANY", 28);
        NUM_WEEK_MANY = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_WEEK_OTHER", 29);
        NUM_WEEK_OTHER = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_MONTH_ZERO", 30);
        NUM_MONTH_ZERO = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_MONTH_ONE", 31);
        NUM_MONTH_ONE = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_MONTH_TWO", 32);
        NUM_MONTH_TWO = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_MONTH_FEW", 33);
        NUM_MONTH_FEW = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_MONTH_MANY", 34);
        NUM_MONTH_MANY = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_MONTH_OTHER", 35);
        NUM_MONTH_OTHER = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_YEAR_ZERO", 36);
        NUM_YEAR_ZERO = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_YEAR_ONE", 37);
        NUM_YEAR_ONE = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_YEAR_TWO", 38);
        NUM_YEAR_TWO = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_YEAR_FEW", 39);
        NUM_YEAR_FEW = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_YEAR_MANY", 40);
        NUM_YEAR_MANY = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_YEAR_OTHER", 41);
        NUM_YEAR_OTHER = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_DAYS_SHORT", 42);
        NUM_DAYS_SHORT = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_WEEKS_SHORT", 43);
        NUM_WEEKS_SHORT = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_MONTHS_SHORT", 44);
        NUM_MONTHS_SHORT = new VariableLocalizationKey(..);
        new VariableLocalizationKey("NUM_YEARS_SHORT", 45);
        NUM_YEARS_SHORT = new VariableLocalizationKey(..);
        VariableLocalizationKey.$values();
        $VALUES = VariableLocalizationKey.$values(..);
        new VariableLocalizationKey$Companion(0);
        Companion = new VariableLocalizationKey$Companion(..);
        a.a(LazyThreadSafetyMode.e, VariableLocalizationKey$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private VariableLocalizationKey(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return VariableLocalizationKey.$cachedSerializer$delegate;
    }

    public static VariableLocalizationKey valueOf(String p0) {
        Enum.valueOf(VariableLocalizationKey.class, p0);
        return Enum.valueOf(..);
    }

    public static VariableLocalizationKey[] values() {
        VariableLocalizationKey.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.VariableLocalizationKeyMapSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class VariableLocalizationKeyMapSerializer {
    public static final VariableLocalizationKeyMapSerializer INSTANCE;
    private static final KSerializer delegate;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new VariableLocalizationKeyMapSerializer();
        INSTANCE = new VariableLocalizationKeyMapSerializer(..);
        np3.H0(yv5.a);
        np3.e(bw5.a, bw5.a);
        delegate = np3.e(..);
        descriptor = d;
        return;
    }

    private VariableLocalizationKeyMapSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        VariableLocalizationKeyMapSerializer.deserialize(p0);
        return VariableLocalizationKeyMapSerializer.deserialize(..);
    }

    public Map deserialize(Decoder p0) {
        p0.getClass();
        p0.v(VariableLocalizationKeyMapSerializer.delegate);
        MapExtensionsKt.mapNotNullKeys(Decoder.v(..), VariableLocalizationKeyMapSerializer$deserialize$1.INSTANCE);
        return MapExtensionsKt.mapNotNullKeys(..);
    }

    public SerialDescriptor getDescriptor() {
        return VariableLocalizationKeyMapSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        VariableLocalizationKeyMapSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, Map p1) {
        p0.getClass();
        p1.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Color
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Color {
    public static final Background$Color$Companion Companion;
    private final ColorScheme value;

    static <clinit>() {
        new Background$Color$Companion(0);
        Companion = new Background$Color$Companion(..);
        return;
    }

    public Background$Color(int p0, ColorScheme p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        value = p1;
        return;
      L_b:
        Background$Color$$serializer.getDescriptor();
        de4.H(p0, 1, Background$Color$$serializer.getDescriptor(..));
        throw 0;
    }

    public Background$Color(ColorScheme p0) {
        p0.getClass();
        new Object();
        value = p0;
        return;
    }

    public static Background$Color copy$default(Background$Color p0, ColorScheme p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value);
        return Background$Color.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(Background$Color p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ColorScheme$$serializer.INSTANCE, value);
        return;
    }

    public final ColorScheme component1() {
        return value;
    }

    public final Background$Color copy(ColorScheme p0) {
        p0.getClass();
        new Background$Color(p0);
        return new Background$Color(..);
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
        return 1;
    }

    public final ColorScheme getValue() {
        return value;
    }

    public int hashCode() {
        ColorScheme.hashCode();
        return ColorScheme.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Color(value=");
        new StringBuilder(..).append(value);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Color$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Color$$serializer {
    public static final Background$Color$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Background$Color$$serializer();
        INSTANCE = new Background$Color$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.Background.Color", new Background$Color$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Background$Color$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public Background$Color deserialize(Decoder p0) {
        p0.getClass();
        Background$Color$$serializer.getDescriptor();
        p0.a(Background$Color$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(Background$Color$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(Background$Color$$serializer.getDescriptor(..), 0, ColorScheme$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(Background$Color$$serializer.getDescriptor(..));
        new Background$Color(1, kp0.c0(..), 0);
        return new Background$Color(..);
    }

    public Object deserialize(Decoder p0) {
        Background$Color$$serializer.deserialize(p0);
        return Background$Color$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Background$Color$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Background$Color p1) {
        p0.getClass();
        p1.getClass();
        Background$Color$$serializer.getDescriptor();
        p0.a(Background$Color$$serializer.getDescriptor(..));
        Background$Color.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Background$Color$$serializer.getDescriptor(..));
        Encoder.a(..).b(Background$Color$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Background$Color$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Color$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Color$Companion {
    private Background$Color$Companion() {
        new Object();
        return;
    }

    public Background$Color$Companion(DefaultConstructorMarker p0) {
        new Background$Color$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Background$Color$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Companion {
    static final Background$Companion $$INSTANCE;

    static <clinit>() {
        new Background$Companion();
        $$INSTANCE = new Background$Companion(..);
        return;
    }

    private Background$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        return BackgroundDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Image
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Image {
    public static final Background$Image$Companion Companion;
    private final ColorScheme colorOverlay;
    private final FitMode fitMode;
    private final ThemeImageUrls value;

    static <clinit>() {
        new Background$Image$Companion(0);
        Companion = new Background$Image$Companion(..);
        return;
    }

    public Background$Image(int p0, ThemeImageUrls p1, FitMode p2, ColorScheme p3, ih5 p4) {
        if (if-ne(1, p4)) goto L_20;
        new Object();
        value = p1;
        if (if-nez(p1)) goto L_14;
        fitMode = FitMode.FILL;
      L_14:
        fitMode = p2;
      L_16:
        if (if-nez(p0)) goto L_1d;
        colorOverlay = 0;
        return;
      L_1d:
        colorOverlay = p3;
        return;
      L_20:
        Background$Image$$serializer.getDescriptor();
        de4.H(p0, 1, Background$Image$$serializer.getDescriptor(..));
        throw 0;
    }

    public Background$Image(ThemeImageUrls p0, FitMode p1, ColorScheme p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        value = p0;
        fitMode = p1;
        colorOverlay = p2;
        return;
    }

    public Background$Image(ThemeImageUrls p0, FitMode p1, ColorScheme p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_b;
      L_b:
        new Background$Image(p0, FitMode.FILL, 0);
        return;
    }

    public static Background$Image copy$default(Background$Image p0, ThemeImageUrls p1, FitMode p2, ColorScheme p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(value, fitMode, colorOverlay);
        return Background$Image.copy(..);
    }

    public static void getColorOverlay$annotations() {
        return;
    }

    public static void getFitMode$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(Background$Image p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ThemeImageUrls$$serializer.INSTANCE, value);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f;
      L_f:
        if (if-eq(fitMode, FitMode.FILL)) goto L_1d;
      L_15:
        p1.V(p2, 1, FitModeDeserializer.INSTANCE, fitMode);
      L_1d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_24;
      L_24:
        if (if-eqz(colorOverlay)) goto L_30;
      L_28:
        p1.A(p2, 2, ColorScheme$$serializer.INSTANCE, colorOverlay);
      L_30:
        return;
    }

    public final ThemeImageUrls component1() {
        return value;
    }

    public final FitMode component2() {
        return fitMode;
    }

    public final ColorScheme component3() {
        return colorOverlay;
    }

    public final Background$Image copy(ThemeImageUrls p0, FitMode p1, ColorScheme p2) {
        p0.getClass();
        p1.getClass();
        new Background$Image(p0, p1, p2);
        return new Background$Image(..);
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
        if (if-eq(fitMode, fitMode)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(colorOverlay, colorOverlay);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final ColorScheme getColorOverlay() {
        return colorOverlay;
    }

    public final FitMode getFitMode() {
        return fitMode;
    }

    public final ThemeImageUrls getValue() {
        return value;
    }

    public int hashCode() {
        ThemeImageUrls.hashCode();
        fitMode.hashCode();
        if (if-nez(colorOverlay)) goto L_17;
      L_17:
        0.hashCode();
      L_1b:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Image(value=");
        new StringBuilder(..).append(value);
        new StringBuilder(..).append(", fitMode=");
        new StringBuilder(..).append(fitMode);
        new StringBuilder(..).append(", colorOverlay=");
        new StringBuilder(..).append(colorOverlay);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Image$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Image$$serializer {
    public static final Background$Image$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Background$Image$$serializer();
        INSTANCE = new Background$Image$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.Background.Image", new Background$Image$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("value", 0);
        PluginGeneratedSerialDescriptor.j("fit_mode", 1);
        PluginGeneratedSerialDescriptor.j("color_overlay", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Background$Image$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(ColorScheme$$serializer.INSTANCE);
        return 3;
    }

    public Background$Image deserialize(Decoder p0) {
        p0.getClass();
        Background$Image$$serializer.getDescriptor();
        p0.a(Background$Image$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_4d;
        Decoder.a(..).u(Background$Image$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4b;
        if (if-eqz(kp0.u(..))) goto L_3f;
        if (if-eq(kp0.u(..), 1)) goto L_33;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        Decoder.a(..).a0(Background$Image$$serializer.getDescriptor(..), 2, ColorScheme$$serializer.INSTANCE, 0);
      L_2f:
        l61.f(kp0.a0(..));
        return 0;
      L_33:
        Decoder.a(..).c0(Background$Image$$serializer.getDescriptor(..), 1, FitModeDeserializer.INSTANCE, 0);
      L_3f:
        Decoder.a(..).c0(Background$Image$$serializer.getDescriptor(..), 0, ThemeImageUrls$$serializer.INSTANCE, 0);
      L_4b:
      L_4d:
        Decoder.a(..).b(Background$Image$$serializer.getDescriptor(..));
        new Background$Image(0, kp0.c0(..), kp0.c0(..), kp0.a0(..), 0);
        return new Background$Image(..);
    }

    public Object deserialize(Decoder p0) {
        Background$Image$$serializer.deserialize(p0);
        return Background$Image$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Background$Image$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Background$Image p1) {
        p0.getClass();
        p1.getClass();
        Background$Image$$serializer.getDescriptor();
        p0.a(Background$Image$$serializer.getDescriptor(..));
        Background$Image.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Background$Image$$serializer.getDescriptor(..));
        Encoder.a(..).b(Background$Image$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Background$Image$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Image$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Image$Companion {
    private Background$Image$Companion() {
        new Object();
        return;
    }

    public Background$Image$Companion(DefaultConstructorMarker p0) {
        new Background$Image$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Background$Image$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Unknown
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Unknown {
    public static final Background$Unknown$Companion Companion;
    private final String type;

    static <clinit>() {
        new Background$Unknown$Companion(0);
        Companion = new Background$Unknown$Companion(..);
        return;
    }

    public Background$Unknown(int p0, String p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        type = p1;
        return;
      L_b:
        Background$Unknown$$serializer.getDescriptor();
        de4.H(p0, 1, Background$Unknown$$serializer.getDescriptor(..));
        throw 0;
    }

    public Background$Unknown(String p0) {
        p0.getClass();
        new Object();
        type = p0;
        return;
    }

    public static Background$Unknown copy$default(Background$Unknown p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(type);
        return Background$Unknown.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(Background$Unknown p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, type);
        return;
    }

    public final String component1() {
        return type;
    }

    public final Background$Unknown copy(String p0) {
        p0.getClass();
        new Background$Unknown(p0);
        return new Background$Unknown(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(type, type);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getType() {
        return type;
    }

    public int hashCode() {
        type.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Unknown(type=");
        sx2.r(new StringBuilder(..), type, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Unknown$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Unknown$$serializer {
    public static final Background$Unknown$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Background$Unknown$$serializer();
        INSTANCE = new Background$Unknown$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.Background.Unknown", new Background$Unknown$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("type", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Background$Unknown$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public Background$Unknown deserialize(Decoder p0) {
        p0.getClass();
        Background$Unknown$$serializer.getDescriptor();
        p0.a(Background$Unknown$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_28;
        Decoder.a(..).u(Background$Unknown$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_26;
        if (if-nez(kp0.u(..))) goto L_22;
        Decoder.a(..).r(Background$Unknown$$serializer.getDescriptor(..), 0);
      L_22:
        l61.f(kp0.u(..));
        return 0;
      L_26:
      L_28:
        Decoder.a(..).b(Background$Unknown$$serializer.getDescriptor(..));
        new Background$Unknown(1, kp0.r(..), 0);
        return new Background$Unknown(..);
    }

    public Object deserialize(Decoder p0) {
        Background$Unknown$$serializer.deserialize(p0);
        return Background$Unknown$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Background$Unknown$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Background$Unknown p1) {
        p0.getClass();
        p1.getClass();
        Background$Unknown$$serializer.getDescriptor();
        p0.a(Background$Unknown$$serializer.getDescriptor(..));
        Background$Unknown.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Background$Unknown$$serializer.getDescriptor(..));
        Encoder.a(..).b(Background$Unknown$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Background$Unknown$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Unknown$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Unknown$Companion {
    private Background$Unknown$Companion() {
        new Object();
        return;
    }

    public Background$Unknown$Companion(DefaultConstructorMarker p0) {
        new Background$Unknown$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Background$Unknown$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Video
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Video {
    public static final Background$Video$Companion Companion;
    private final ColorScheme colorOverlay;
    private final ThemeImageUrls fallbackImage;
    private final FitMode fitMode;
    private final boolean loop;
    private final boolean muteAudio;
    private final ThemeVideoUrls value;

    static <clinit>() {
        new Background$Video$Companion(0);
        Companion = new Background$Video$Companion(..);
        return;
    }

    public Background$Video(int p0, ThemeVideoUrls p1, ThemeImageUrls p2, boolean p3, boolean p4, FitMode p5, ColorScheme p6, ih5 p7) {
        if (if-ne(15, p7)) goto L_27;
        new Object();
        value = p1;
        fallbackImage = p2;
        loop = p3;
        muteAudio = p4;
        if (if-nez(p1)) goto L_1b;
        fitMode = FitMode.FILL;
      L_1b:
        fitMode = p5;
      L_1d:
        if (if-nez(p0)) goto L_24;
        colorOverlay = 0;
        return;
      L_24:
        colorOverlay = p6;
        return;
      L_27:
        Background$Video$$serializer.getDescriptor();
        de4.H(p0, 15, Background$Video$$serializer.getDescriptor(..));
        throw 0;
    }

    public Background$Video(ThemeVideoUrls p0, ThemeImageUrls p1, boolean p2, boolean p3, FitMode p4, ColorScheme p5) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        new Object();
        value = p0;
        fallbackImage = p1;
        loop = p2;
        muteAudio = p3;
        fitMode = p4;
        colorOverlay = p5;
        return;
    }

    public Background$Video(ThemeVideoUrls p0, ThemeImageUrls p1, boolean p2, boolean p3, FitMode p4, ColorScheme p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(FitMode.FILL)) goto L_c;
      L_c:
        new Background$Video(p0, p1, p2, p3, FitMode.FILL, 0);
        return;
    }

    public static Background$Video copy$default(Background$Video p0, ThemeVideoUrls p1, ThemeImageUrls p2, boolean p3, boolean p4, FitMode p5, ColorScheme p6, int p7, Object p8) {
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
        p0.copy(value, fallbackImage, loop, muteAudio, fitMode, colorOverlay);
        return Background$Video.copy(..);
    }

    public static void getColorOverlay$annotations() {
        return;
    }

    public static void getFallbackImage$annotations() {
        return;
    }

    public static void getFitMode$annotations() {
        return;
    }

    public static void getMuteAudio$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(Background$Video p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ThemeVideoUrls$$serializer.INSTANCE, value);
        p1.V(p2, 1, ThemeImageUrls$$serializer.INSTANCE, fallbackImage);
        p1.T(p2, 2, loop);
        p1.T(p2, 3, muteAudio);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_23;
      L_23:
        if (if-eq(fitMode, FitMode.FILL)) goto L_31;
      L_29:
        p1.V(p2, 4, FitModeDeserializer.INSTANCE, fitMode);
      L_31:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_38;
      L_38:
        if (if-eqz(colorOverlay)) goto L_44;
      L_3c:
        p1.A(p2, 5, ColorScheme$$serializer.INSTANCE, colorOverlay);
      L_44:
        return;
    }

    public final ThemeVideoUrls component1() {
        return value;
    }

    public final ThemeImageUrls component2() {
        return fallbackImage;
    }

    public final boolean component3() {
        return loop;
    }

    public final boolean component4() {
        return muteAudio;
    }

    public final FitMode component5() {
        return fitMode;
    }

    public final ColorScheme component6() {
        return colorOverlay;
    }

    public final Background$Video copy(ThemeVideoUrls p0, ThemeImageUrls p1, boolean p2, boolean p3, FitMode p4, ColorScheme p5) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        new Background$Video(p0, p1, p2, p3, p4, p5);
        return new Background$Video(..);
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
        Intrinsics.c(fallbackImage, fallbackImage);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(loop, loop)) goto L_29;
        return 0;
      L_29:
        if (if-eq(muteAudio, muteAudio)) goto L_30;
        return 0;
      L_30:
        if (if-eq(fitMode, fitMode)) goto L_37;
        return 0;
      L_37:
        Intrinsics.c(colorOverlay, colorOverlay);
        if (if-nez(Intrinsics.c(..))) goto L_42;
        return 0;
      L_42:
        return 1;
    }

    public final ColorScheme getColorOverlay() {
        return colorOverlay;
    }

    public final ThemeImageUrls getFallbackImage() {
        return fallbackImage;
    }

    public final FitMode getFitMode() {
        return fitMode;
    }

    public final boolean getLoop() {
        return loop;
    }

    public final boolean getMuteAudio() {
        return muteAudio;
    }

    public final ThemeVideoUrls getValue() {
        return value;
    }

    public int hashCode() {
        ThemeVideoUrls.hashCode();
        fallbackImage.hashCode();
        xp5.e(ThemeImageUrls.hashCode(..), 31, loop);
        xp5.e(xp5.e(..), 31, muteAudio);
        fitMode.hashCode();
        if (if-nez(colorOverlay)) goto L_2b;
      L_2b:
        0.hashCode();
      L_2f:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Video(value=");
        new StringBuilder(..).append(value);
        new StringBuilder(..).append(", fallbackImage=");
        new StringBuilder(..).append(fallbackImage);
        new StringBuilder(..).append(", loop=");
        new StringBuilder(..).append(loop);
        new StringBuilder(..).append(", muteAudio=");
        new StringBuilder(..).append(muteAudio);
        new StringBuilder(..).append(", fitMode=");
        new StringBuilder(..).append(fitMode);
        new StringBuilder(..).append(", colorOverlay=");
        new StringBuilder(..).append(colorOverlay);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Video$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Video$$serializer {
    public static final Background$Video$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Background$Video$$serializer();
        INSTANCE = new Background$Video$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.Background.Video", new Background$Video$$serializer(..), 6);
        PluginGeneratedSerialDescriptor.j("value", 0);
        PluginGeneratedSerialDescriptor.j("fallback_image", 0);
        PluginGeneratedSerialDescriptor.j("loop", 0);
        PluginGeneratedSerialDescriptor.j("mute_audio", 0);
        PluginGeneratedSerialDescriptor.j("fit_mode", 1);
        PluginGeneratedSerialDescriptor.j("color_overlay", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Background$Video$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(ColorScheme$$serializer.INSTANCE);
        return 6;
    }

    public Background$Video deserialize(Decoder p0) {
        p0.getClass();
        Background$Video$$serializer.getDescriptor();
        p0.a(Background$Video$$serializer.getDescriptor(..));
      L_16:
        if (if-eqz(1)) goto L_67;
        Decoder.a(..).u(Background$Video$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(Background$Video$$serializer.getDescriptor(..), 5, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(Background$Video$$serializer.getDescriptor(..), 4, FitModeDeserializer.INSTANCE, 0);
        Decoder.a(..).W(Background$Video$$serializer.getDescriptor(..), 3);
        Decoder.a(..).W(Background$Video$$serializer.getDescriptor(..), 2);
        Decoder.a(..).c0(Background$Video$$serializer.getDescriptor(..), 1, ThemeImageUrls$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(Background$Video$$serializer.getDescriptor(..), 0, ThemeVideoUrls$$serializer.INSTANCE, 0);
      L_67:
        Decoder.a(..).b(Background$Video$$serializer.getDescriptor(..));
        new Background$Video(0, kp0.c0(..), kp0.c0(..), kp0.W(..), kp0.W(..), kp0.c0(..), kp0.a0(..), 0);
        return new Background$Video(..);
    }

    public Object deserialize(Decoder p0) {
        Background$Video$$serializer.deserialize(p0);
        return Background$Video$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Background$Video$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Background$Video p1) {
        p0.getClass();
        p1.getClass();
        Background$Video$$serializer.getDescriptor();
        p0.a(Background$Video$$serializer.getDescriptor(..));
        Background$Video.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Background$Video$$serializer.getDescriptor(..));
        Encoder.a(..).b(Background$Video$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Background$Video$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.Background$Video$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class Background$Video$Companion {
    private Background$Video$Companion() {
        new Object();
        return;
    }

    public Background$Video$Companion(DefaultConstructorMarker p0) {
        new Background$Video$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Background$Video$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.BackgroundDeserializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class BackgroundDeserializer$1 extends Lambda {
    public static final BackgroundDeserializer$1 INSTANCE;

    static <clinit>() {
        new BackgroundDeserializer$1();
        INSTANCE = new BackgroundDeserializer$1(..);
        return;
    }

    public BackgroundDeserializer$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BackgroundDeserializer$1.invoke();
        return BackgroundDeserializer$1.invoke(..);
    }

    public final KSerializer invoke() {
        Background$Color.Companion.serializer();
        return Background$Color$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.BackgroundDeserializer$2
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class BackgroundDeserializer$2 extends Lambda {
    public static final BackgroundDeserializer$2 INSTANCE;

    static <clinit>() {
        new BackgroundDeserializer$2();
        INSTANCE = new BackgroundDeserializer$2(..);
        return;
    }

    public BackgroundDeserializer$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BackgroundDeserializer$2.invoke();
        return BackgroundDeserializer$2.invoke(..);
    }

    public final KSerializer invoke() {
        Background$Image.Companion.serializer();
        return Background$Image$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.BackgroundDeserializer$3
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class BackgroundDeserializer$3 extends Lambda {
    public static final BackgroundDeserializer$3 INSTANCE;

    static <clinit>() {
        new BackgroundDeserializer$3();
        INSTANCE = new BackgroundDeserializer$3(..);
        return;
    }

    public BackgroundDeserializer$3() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BackgroundDeserializer$3.invoke();
        return BackgroundDeserializer$3.invoke(..);
    }

    public final KSerializer invoke() {
        Background$Video.Companion.serializer();
        return Background$Video$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.BackgroundDeserializer$4
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class BackgroundDeserializer$4 extends Lambda {
    public static final BackgroundDeserializer$4 INSTANCE;

    static <clinit>() {
        new BackgroundDeserializer$4();
        INSTANCE = new BackgroundDeserializer$4(..);
        return;
    }

    public BackgroundDeserializer$4() {
        new Lambda(1);
        return;
    }

    public final Background invoke(String p0) {
        p0.getClass();
        new Background$Unknown(p0);
        return new Background$Unknown(..);
    }

    public Object invoke(Object p0) {
        BackgroundDeserializer$4.invoke(p0);
        return BackgroundDeserializer$4.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$$serializer {
    private final PluginGeneratedSerialDescriptor descriptor;
    private final KSerializer typeSerial0;

    private ComponentOverride$$serializer() {
        new Object();
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.ComponentOverride", new Object(..), 2);
        PluginGeneratedSerialDescriptor.j("conditions", 0);
        PluginGeneratedSerialDescriptor.j("properties", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    public ComponentOverride$$serializer(KSerializer p0) {
        p0.getClass();
        new ComponentOverride$$serializer();
        typeSerial0 = p0;
        return;
    }

    private final KSerializer getTypeSerial0() {
        return typeSerial0;
    }

    public KSerializer[] childSerializers() {
        ComponentOverride.access$get$childSerializers$cp();
        return 2;
    }

    public ComponentOverride deserialize(Decoder p0) {
        p0.getClass();
        ComponentOverride$$serializer.getDescriptor();
        p0.a(ComponentOverride$$serializer.getDescriptor(..));
        ComponentOverride.access$get$childSerializers$cp();
      L_16:
        if (if-eqz(1)) goto L_43;
        Decoder.a(..).u(ComponentOverride$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_41;
        if (if-eqz(kp0.u(..))) goto L_34;
        if (if-ne(kp0.u(..), 1)) goto L_30;
        Decoder.a(..).c0(ComponentOverride$$serializer.getDescriptor(..), 1, typeSerial0, 0);
      L_30:
        l61.f(typeSerial0);
        return 0;
      L_34:
        Decoder.a(..).c0(ComponentOverride$$serializer.getDescriptor(..), 0, typeSerial0, 0);
      L_41:
      L_43:
        Decoder.a(..).b(ComponentOverride$$serializer.getDescriptor(..));
        new ComponentOverride(0, kp0.c0(..), kp0.c0(..), 0);
        return new ComponentOverride(..);
    }

    public Object deserialize(Decoder p0) {
        ComponentOverride$$serializer.deserialize(p0);
        return ComponentOverride$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(Encoder p0, ComponentOverride p1) {
        p0.getClass();
        p1.getClass();
        ComponentOverride$$serializer.getDescriptor();
        p0.a(ComponentOverride$$serializer.getDescriptor(..));
        ComponentOverride.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ComponentOverride$$serializer.getDescriptor(..), typeSerial0);
        Encoder.a(..).b(ComponentOverride$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ComponentOverride$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return 1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$ArrayOperator
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$ArrayOperator extends Enum {
    private static final ComponentOverride$ArrayOperator[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final ComponentOverride$ArrayOperator$Companion Companion;
    public static final ComponentOverride$ArrayOperator IN;
    public static final ComponentOverride$ArrayOperator NOT_IN;

    private static final ComponentOverride$ArrayOperator[] $values() {
        return v0;
    }

    static <clinit>() {
        new ComponentOverride$ArrayOperator("IN", 0);
        IN = new ComponentOverride$ArrayOperator(..);
        new ComponentOverride$ArrayOperator("NOT_IN", 1);
        NOT_IN = new ComponentOverride$ArrayOperator(..);
        ComponentOverride$ArrayOperator.$values();
        $VALUES = ComponentOverride$ArrayOperator.$values(..);
        new ComponentOverride$ArrayOperator$Companion(0);
        Companion = new ComponentOverride$ArrayOperator$Companion(..);
        a.a(LazyThreadSafetyMode.e, ComponentOverride$ArrayOperator$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ComponentOverride$ArrayOperator(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return ComponentOverride$ArrayOperator.$cachedSerializer$delegate;
    }

    public static ComponentOverride$ArrayOperator valueOf(String p0) {
        Enum.valueOf(ComponentOverride$ArrayOperator.class, p0);
        return Enum.valueOf(..);
    }

    public static ComponentOverride$ArrayOperator[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$ArrayOperator$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$ArrayOperator$Companion {
    private ComponentOverride$ArrayOperator$Companion() {
        new Object();
        return;
    }

    public ComponentOverride$ArrayOperator$Companion(DefaultConstructorMarker p0) {
        new ComponentOverride$ArrayOperator$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        ComponentOverride$ArrayOperator.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ComponentOverride$ArrayOperator$Companion.get$cachedSerializer();
        return ComponentOverride$ArrayOperator$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$ArrayOperator$Companion$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ComponentOverride$ArrayOperator$Companion$1 extends Lambda {
    public static final ComponentOverride$ArrayOperator$Companion$1 INSTANCE;

    static <clinit>() {
        new ComponentOverride$ArrayOperator$Companion$1();
        INSTANCE = new ComponentOverride$ArrayOperator$Companion$1(..);
        return;
    }

    public ComponentOverride$ArrayOperator$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ComponentOverride$ArrayOperator$Companion$1.invoke();
        return ComponentOverride$ArrayOperator$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$ArrayOperator.values();
        db7.s("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.ArrayOperator", ComponentOverride$ArrayOperator.values(..), v0, v1);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Companion {
    private ComponentOverride$Companion() {
        new Object();
        return;
    }

    public ComponentOverride$Companion(DefaultConstructorMarker p0) {
        new ComponentOverride$Companion();
        return;
    }

    public final KSerializer serializer(KSerializer p0) {
        p0.getClass();
        new ComponentOverride$$serializer(p0);
        return new ComponentOverride$$serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public abstract class ComponentOverride$Condition {
    public static final ComponentOverride$Condition$Companion Companion;

    static <clinit>() {
        Companion = ComponentOverride$Condition$Companion.$$INSTANCE;
        return;
    }

    public static boolean access$isRule$jd(ComponentOverride$Condition p0) {
        p0.isRule();
        return ComponentOverride$Condition.isRule(..);
    }

    public boolean isRule() {
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Compact
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$Compact {
    private static final y63 $cachedSerializer$delegate;
    public static final ComponentOverride$Condition$Compact INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$Compact();
        INSTANCE = new ComponentOverride$Condition$Compact(..);
        a.a(LazyThreadSafetyMode.e, ComponentOverride$Condition$Compact$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ComponentOverride$Condition$Compact() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ComponentOverride$Condition$Compact.get$cachedSerializer();
        return ComponentOverride$Condition$Compact.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Compact$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ComponentOverride$Condition$Compact$1 extends Lambda {
    public static final ComponentOverride$Condition$Compact$1 INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$Compact$1();
        INSTANCE = new ComponentOverride$Condition$Compact$1(..);
        return;
    }

    public ComponentOverride$Condition$Compact$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ComponentOverride$Condition$Compact$1.invoke();
        return ComponentOverride$Condition$Compact$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.Compact", ComponentOverride$Condition$Compact.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$Companion {
    static final ComponentOverride$Condition$Companion $$INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$Companion();
        $$INSTANCE = new ComponentOverride$Condition$Companion(..);
        return;
    }

    private ComponentOverride$Condition$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        return ConditionSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$DefaultImpls
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$DefaultImpls {
    public static boolean isRule(ComponentOverride$Condition p0) {
        ComponentOverride$Condition.access$isRule$jd(p0);
        return ComponentOverride$Condition.access$isRule$jd(..);
    }

    public static void isRule$annotations() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Expanded
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$Expanded {
    private static final y63 $cachedSerializer$delegate;
    public static final ComponentOverride$Condition$Expanded INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$Expanded();
        INSTANCE = new ComponentOverride$Condition$Expanded(..);
        a.a(LazyThreadSafetyMode.e, ComponentOverride$Condition$Expanded$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ComponentOverride$Condition$Expanded() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ComponentOverride$Condition$Expanded.get$cachedSerializer();
        return ComponentOverride$Condition$Expanded.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Expanded$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ComponentOverride$Condition$Expanded$1 extends Lambda {
    public static final ComponentOverride$Condition$Expanded$1 INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$Expanded$1();
        INSTANCE = new ComponentOverride$Condition$Expanded$1(..);
        return;
    }

    public ComponentOverride$Condition$Expanded$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ComponentOverride$Condition$Expanded$1.invoke();
        return ComponentOverride$Condition$Expanded$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.Expanded", ComponentOverride$Condition$Expanded.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$IntroOffer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$IntroOffer {
    private static final y63 $cachedSerializer$delegate;
    public static final ComponentOverride$Condition$IntroOffer INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$IntroOffer();
        INSTANCE = new ComponentOverride$Condition$IntroOffer(..);
        a.a(LazyThreadSafetyMode.e, ComponentOverride$Condition$IntroOffer$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ComponentOverride$Condition$IntroOffer() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ComponentOverride$Condition$IntroOffer.get$cachedSerializer();
        return ComponentOverride$Condition$IntroOffer.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$IntroOffer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ComponentOverride$Condition$IntroOffer$1 extends Lambda {
    public static final ComponentOverride$Condition$IntroOffer$1 INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$IntroOffer$1();
        INSTANCE = new ComponentOverride$Condition$IntroOffer$1(..);
        return;
    }

    public ComponentOverride$Condition$IntroOffer$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ComponentOverride$Condition$IntroOffer$1.invoke();
        return ComponentOverride$Condition$IntroOffer$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.IntroOffer", ComponentOverride$Condition$IntroOffer.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$IntroOfferRule
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$IntroOfferRule {
    private static final KSerializer[] $childSerializers;
    public static final ComponentOverride$Condition$IntroOfferRule$Companion Companion;
    private final ComponentOverride$EqualityOperator operator;
    private final boolean value;

    static <clinit>() {
        new ComponentOverride$Condition$IntroOfferRule$Companion(0);
        Companion = new ComponentOverride$Condition$IntroOfferRule$Companion(..);
        ComponentOverride$EqualityOperator$Companion.serializer();
        $childSerializers = 2;
        return;
    }

    public ComponentOverride$Condition$IntroOfferRule(int p0, ComponentOverride$EqualityOperator p1, boolean p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        operator = p1;
        value = p2;
        return;
      L_d:
        ComponentOverride$Condition$IntroOfferRule$$serializer.getDescriptor();
        de4.H(p0, 3, ComponentOverride$Condition$IntroOfferRule$$serializer.getDescriptor(..));
        throw 0;
    }

    public ComponentOverride$Condition$IntroOfferRule(ComponentOverride$EqualityOperator p0, boolean p1) {
        p0.getClass();
        new Object();
        operator = p0;
        value = p1;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ComponentOverride$Condition$IntroOfferRule.$childSerializers;
    }

    public static ComponentOverride$Condition$IntroOfferRule copy$default(ComponentOverride$Condition$IntroOfferRule p0, ComponentOverride$EqualityOperator p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(operator, value);
        return ComponentOverride$Condition$IntroOfferRule.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(ComponentOverride$Condition$IntroOfferRule p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ComponentOverride$Condition$IntroOfferRule.$childSerializers, operator);
        p1.T(p2, 1, value);
        return;
    }

    public final ComponentOverride$EqualityOperator component1() {
        return operator;
    }

    public final boolean component2() {
        return value;
    }

    public final ComponentOverride$Condition$IntroOfferRule copy(ComponentOverride$EqualityOperator p0, boolean p1) {
        p0.getClass();
        new ComponentOverride$Condition$IntroOfferRule(p0, p1);
        return new ComponentOverride$Condition$IntroOfferRule(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(operator, operator)) goto L_13;
        return 0;
      L_13:
        if (if-eq(value, value)) goto L_1a;
        return 0;
      L_1a:
        return 1;
    }

    public final ComponentOverride$EqualityOperator getOperator() {
        return operator;
    }

    public final boolean getValue() {
        return value;
    }

    public int hashCode() {
        operator.hashCode();
        Boolean.hashCode(value);
        return Boolean.hashCode(..);
    }

    public boolean isRule() {
        return 1;
    }

    public String toString() {
        new StringBuilder("IntroOfferRule(operator=");
        new StringBuilder(..).append(operator);
        new StringBuilder(..).append(", value=");
        sx2.s(new StringBuilder(..), value, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$IntroOfferRule$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$IntroOfferRule$$serializer {
    public static final ComponentOverride$Condition$IntroOfferRule$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ComponentOverride$Condition$IntroOfferRule$$serializer();
        INSTANCE = new ComponentOverride$Condition$IntroOfferRule$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.IntroOfferRule", new ComponentOverride$Condition$IntroOfferRule$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("operator", 0);
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ComponentOverride$Condition$IntroOfferRule$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        ComponentOverride$Condition$IntroOfferRule.access$get$childSerializers$cp();
        return 2;
    }

    public ComponentOverride$Condition$IntroOfferRule deserialize(Decoder p0) {
        p0.getClass();
        ComponentOverride$Condition$IntroOfferRule$$serializer.getDescriptor();
        p0.a(ComponentOverride$Condition$IntroOfferRule$$serializer.getDescriptor(..));
        ComponentOverride$Condition$IntroOfferRule.access$get$childSerializers$cp();
      L_16:
        if (if-eqz(1)) goto L_3d;
        Decoder.a(..).u(ComponentOverride$Condition$IntroOfferRule$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_3b;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).W(ComponentOverride$Condition$IntroOfferRule$$serializer.getDescriptor(..), 1);
      L_2a:
        l61.f(kp0.u(..));
        return 0;
      L_2e:
        Decoder.a(..).c0(ComponentOverride$Condition$IntroOfferRule$$serializer.getDescriptor(..), 0, kp0.u(..), 0);
      L_3b:
      L_3d:
        Decoder.a(..).b(ComponentOverride$Condition$IntroOfferRule$$serializer.getDescriptor(..));
        new ComponentOverride$Condition$IntroOfferRule(0, kp0.c0(..), kp0.W(..), 0);
        return new ComponentOverride$Condition$IntroOfferRule(..);
    }

    public Object deserialize(Decoder p0) {
        ComponentOverride$Condition$IntroOfferRule$$serializer.deserialize(p0);
        return ComponentOverride$Condition$IntroOfferRule$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ComponentOverride$Condition$IntroOfferRule$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ComponentOverride$Condition$IntroOfferRule p1) {
        p0.getClass();
        p1.getClass();
        ComponentOverride$Condition$IntroOfferRule$$serializer.getDescriptor();
        p0.a(ComponentOverride$Condition$IntroOfferRule$$serializer.getDescriptor(..));
        ComponentOverride$Condition$IntroOfferRule.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ComponentOverride$Condition$IntroOfferRule$$serializer.getDescriptor(..));
        Encoder.a(..).b(ComponentOverride$Condition$IntroOfferRule$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ComponentOverride$Condition$IntroOfferRule$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$IntroOfferRule$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$IntroOfferRule$Companion {
    private ComponentOverride$Condition$IntroOfferRule$Companion() {
        new Object();
        return;
    }

    public ComponentOverride$Condition$IntroOfferRule$Companion(DefaultConstructorMarker p0) {
        new ComponentOverride$Condition$IntroOfferRule$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ComponentOverride$Condition$IntroOfferRule$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Medium
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$Medium {
    private static final y63 $cachedSerializer$delegate;
    public static final ComponentOverride$Condition$Medium INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$Medium();
        INSTANCE = new ComponentOverride$Condition$Medium(..);
        a.a(LazyThreadSafetyMode.e, ComponentOverride$Condition$Medium$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ComponentOverride$Condition$Medium() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ComponentOverride$Condition$Medium.get$cachedSerializer();
        return ComponentOverride$Condition$Medium.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Medium$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ComponentOverride$Condition$Medium$1 extends Lambda {
    public static final ComponentOverride$Condition$Medium$1 INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$Medium$1();
        INSTANCE = new ComponentOverride$Condition$Medium$1(..);
        return;
    }

    public ComponentOverride$Condition$Medium$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ComponentOverride$Condition$Medium$1.invoke();
        return ComponentOverride$Condition$Medium$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.Medium", ComponentOverride$Condition$Medium.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$MultiplePhaseOffers
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$MultiplePhaseOffers {
    private static final y63 $cachedSerializer$delegate;
    public static final ComponentOverride$Condition$MultiplePhaseOffers INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$MultiplePhaseOffers();
        INSTANCE = new ComponentOverride$Condition$MultiplePhaseOffers(..);
        a.a(LazyThreadSafetyMode.e, ComponentOverride$Condition$MultiplePhaseOffers$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ComponentOverride$Condition$MultiplePhaseOffers() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ComponentOverride$Condition$MultiplePhaseOffers.get$cachedSerializer();
        return ComponentOverride$Condition$MultiplePhaseOffers.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$MultiplePhaseOffers$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ComponentOverride$Condition$MultiplePhaseOffers$1 extends Lambda {
    public static final ComponentOverride$Condition$MultiplePhaseOffers$1 INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$MultiplePhaseOffers$1();
        INSTANCE = new ComponentOverride$Condition$MultiplePhaseOffers$1(..);
        return;
    }

    public ComponentOverride$Condition$MultiplePhaseOffers$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ComponentOverride$Condition$MultiplePhaseOffers$1.invoke();
        return ComponentOverride$Condition$MultiplePhaseOffers$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.MultiplePhaseOffers", ComponentOverride$Condition$MultiplePhaseOffers.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$PromoOffer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$PromoOffer {
    private static final y63 $cachedSerializer$delegate;
    public static final ComponentOverride$Condition$PromoOffer INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$PromoOffer();
        INSTANCE = new ComponentOverride$Condition$PromoOffer(..);
        a.a(LazyThreadSafetyMode.e, ComponentOverride$Condition$PromoOffer$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ComponentOverride$Condition$PromoOffer() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ComponentOverride$Condition$PromoOffer.get$cachedSerializer();
        return ComponentOverride$Condition$PromoOffer.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$PromoOffer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ComponentOverride$Condition$PromoOffer$1 extends Lambda {
    public static final ComponentOverride$Condition$PromoOffer$1 INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$PromoOffer$1();
        INSTANCE = new ComponentOverride$Condition$PromoOffer$1(..);
        return;
    }

    public ComponentOverride$Condition$PromoOffer$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ComponentOverride$Condition$PromoOffer$1.invoke();
        return ComponentOverride$Condition$PromoOffer$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.PromoOffer", ComponentOverride$Condition$PromoOffer.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$PromoOfferRule
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$PromoOfferRule {
    private static final KSerializer[] $childSerializers;
    public static final ComponentOverride$Condition$PromoOfferRule$Companion Companion;
    private final ComponentOverride$EqualityOperator operator;
    private final boolean value;

    static <clinit>() {
        new ComponentOverride$Condition$PromoOfferRule$Companion(0);
        Companion = new ComponentOverride$Condition$PromoOfferRule$Companion(..);
        ComponentOverride$EqualityOperator$Companion.serializer();
        $childSerializers = 2;
        return;
    }

    public ComponentOverride$Condition$PromoOfferRule(int p0, ComponentOverride$EqualityOperator p1, boolean p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        operator = p1;
        value = p2;
        return;
      L_d:
        ComponentOverride$Condition$PromoOfferRule$$serializer.getDescriptor();
        de4.H(p0, 3, ComponentOverride$Condition$PromoOfferRule$$serializer.getDescriptor(..));
        throw 0;
    }

    public ComponentOverride$Condition$PromoOfferRule(ComponentOverride$EqualityOperator p0, boolean p1) {
        p0.getClass();
        new Object();
        operator = p0;
        value = p1;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ComponentOverride$Condition$PromoOfferRule.$childSerializers;
    }

    public static ComponentOverride$Condition$PromoOfferRule copy$default(ComponentOverride$Condition$PromoOfferRule p0, ComponentOverride$EqualityOperator p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(operator, value);
        return ComponentOverride$Condition$PromoOfferRule.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(ComponentOverride$Condition$PromoOfferRule p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ComponentOverride$Condition$PromoOfferRule.$childSerializers, operator);
        p1.T(p2, 1, value);
        return;
    }

    public final ComponentOverride$EqualityOperator component1() {
        return operator;
    }

    public final boolean component2() {
        return value;
    }

    public final ComponentOverride$Condition$PromoOfferRule copy(ComponentOverride$EqualityOperator p0, boolean p1) {
        p0.getClass();
        new ComponentOverride$Condition$PromoOfferRule(p0, p1);
        return new ComponentOverride$Condition$PromoOfferRule(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(operator, operator)) goto L_13;
        return 0;
      L_13:
        if (if-eq(value, value)) goto L_1a;
        return 0;
      L_1a:
        return 1;
    }

    public final ComponentOverride$EqualityOperator getOperator() {
        return operator;
    }

    public final boolean getValue() {
        return value;
    }

    public int hashCode() {
        operator.hashCode();
        Boolean.hashCode(value);
        return Boolean.hashCode(..);
    }

    public boolean isRule() {
        return 1;
    }

    public String toString() {
        new StringBuilder("PromoOfferRule(operator=");
        new StringBuilder(..).append(operator);
        new StringBuilder(..).append(", value=");
        sx2.s(new StringBuilder(..), value, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$PromoOfferRule$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$PromoOfferRule$$serializer {
    public static final ComponentOverride$Condition$PromoOfferRule$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ComponentOverride$Condition$PromoOfferRule$$serializer();
        INSTANCE = new ComponentOverride$Condition$PromoOfferRule$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.PromoOfferRule", new ComponentOverride$Condition$PromoOfferRule$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("operator", 0);
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ComponentOverride$Condition$PromoOfferRule$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        ComponentOverride$Condition$PromoOfferRule.access$get$childSerializers$cp();
        return 2;
    }

    public ComponentOverride$Condition$PromoOfferRule deserialize(Decoder p0) {
        p0.getClass();
        ComponentOverride$Condition$PromoOfferRule$$serializer.getDescriptor();
        p0.a(ComponentOverride$Condition$PromoOfferRule$$serializer.getDescriptor(..));
        ComponentOverride$Condition$PromoOfferRule.access$get$childSerializers$cp();
      L_16:
        if (if-eqz(1)) goto L_3d;
        Decoder.a(..).u(ComponentOverride$Condition$PromoOfferRule$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_3b;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).W(ComponentOverride$Condition$PromoOfferRule$$serializer.getDescriptor(..), 1);
      L_2a:
        l61.f(kp0.u(..));
        return 0;
      L_2e:
        Decoder.a(..).c0(ComponentOverride$Condition$PromoOfferRule$$serializer.getDescriptor(..), 0, kp0.u(..), 0);
      L_3b:
      L_3d:
        Decoder.a(..).b(ComponentOverride$Condition$PromoOfferRule$$serializer.getDescriptor(..));
        new ComponentOverride$Condition$PromoOfferRule(0, kp0.c0(..), kp0.W(..), 0);
        return new ComponentOverride$Condition$PromoOfferRule(..);
    }

    public Object deserialize(Decoder p0) {
        ComponentOverride$Condition$PromoOfferRule$$serializer.deserialize(p0);
        return ComponentOverride$Condition$PromoOfferRule$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ComponentOverride$Condition$PromoOfferRule$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ComponentOverride$Condition$PromoOfferRule p1) {
        p0.getClass();
        p1.getClass();
        ComponentOverride$Condition$PromoOfferRule$$serializer.getDescriptor();
        p0.a(ComponentOverride$Condition$PromoOfferRule$$serializer.getDescriptor(..));
        ComponentOverride$Condition$PromoOfferRule.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ComponentOverride$Condition$PromoOfferRule$$serializer.getDescriptor(..));
        Encoder.a(..).b(ComponentOverride$Condition$PromoOfferRule$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ComponentOverride$Condition$PromoOfferRule$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$PromoOfferRule$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$PromoOfferRule$Companion {
    private ComponentOverride$Condition$PromoOfferRule$Companion() {
        new Object();
        return;
    }

    public ComponentOverride$Condition$PromoOfferRule$Companion(DefaultConstructorMarker p0) {
        new ComponentOverride$Condition$PromoOfferRule$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ComponentOverride$Condition$PromoOfferRule$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Selected
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$Selected {
    private static final y63 $cachedSerializer$delegate;
    public static final ComponentOverride$Condition$Selected INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$Selected();
        INSTANCE = new ComponentOverride$Condition$Selected(..);
        a.a(LazyThreadSafetyMode.e, ComponentOverride$Condition$Selected$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ComponentOverride$Condition$Selected() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ComponentOverride$Condition$Selected.get$cachedSerializer();
        return ComponentOverride$Condition$Selected.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Selected$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ComponentOverride$Condition$Selected$1 extends Lambda {
    public static final ComponentOverride$Condition$Selected$1 INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$Selected$1();
        INSTANCE = new ComponentOverride$Condition$Selected$1(..);
        return;
    }

    public ComponentOverride$Condition$Selected$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ComponentOverride$Condition$Selected$1.invoke();
        return ComponentOverride$Condition$Selected$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.Selected", ComponentOverride$Condition$Selected.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$SelectedPackage
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$SelectedPackage {
    private static final KSerializer[] $childSerializers;
    public static final ComponentOverride$Condition$SelectedPackage$Companion Companion;
    private final ComponentOverride$ArrayOperator operator;
    private final List packages;

    static <clinit>() {
        new ComponentOverride$Condition$SelectedPackage$Companion(0);
        Companion = new ComponentOverride$Condition$SelectedPackage$Companion(..);
        ComponentOverride$ArrayOperator$Companion.serializer();
        new ep(bw5.a, 0);
        $childSerializers = 2;
        return;
    }

    public ComponentOverride$Condition$SelectedPackage(int p0, ComponentOverride$ArrayOperator p1, List p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        operator = p1;
        packages = p2;
        return;
      L_d:
        ComponentOverride$Condition$SelectedPackage$$serializer.getDescriptor();
        de4.H(p0, 3, ComponentOverride$Condition$SelectedPackage$$serializer.getDescriptor(..));
        throw 0;
    }

    public ComponentOverride$Condition$SelectedPackage(ComponentOverride$ArrayOperator p0, List p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        operator = p0;
        packages = p1;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ComponentOverride$Condition$SelectedPackage.$childSerializers;
    }

    public static ComponentOverride$Condition$SelectedPackage copy$default(ComponentOverride$Condition$SelectedPackage p0, ComponentOverride$ArrayOperator p1, List p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(operator, packages);
        return ComponentOverride$Condition$SelectedPackage.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(ComponentOverride$Condition$SelectedPackage p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, v2, operator);
        p1.V(p2, 1, ComponentOverride$Condition$SelectedPackage.$childSerializers, packages);
        return;
    }

    public final ComponentOverride$ArrayOperator component1() {
        return operator;
    }

    public final List component2() {
        return packages;
    }

    public final ComponentOverride$Condition$SelectedPackage copy(ComponentOverride$ArrayOperator p0, List p1) {
        p0.getClass();
        p1.getClass();
        new ComponentOverride$Condition$SelectedPackage(p0, p1);
        return new ComponentOverride$Condition$SelectedPackage(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(operator, operator)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(packages, packages);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final ComponentOverride$ArrayOperator getOperator() {
        return operator;
    }

    public final List getPackages() {
        return packages;
    }

    public int hashCode() {
        operator.hashCode();
        packages.hashCode();
        return Object.hashCode(..);
    }

    public boolean isRule() {
        return 1;
    }

    public String toString() {
        new StringBuilder("SelectedPackage(operator=");
        new StringBuilder(..).append(operator);
        new StringBuilder(..).append(", packages=");
        db0.q(new StringBuilder(..), packages, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$SelectedPackage$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$SelectedPackage$$serializer {
    public static final ComponentOverride$Condition$SelectedPackage$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ComponentOverride$Condition$SelectedPackage$$serializer();
        INSTANCE = new ComponentOverride$Condition$SelectedPackage$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.SelectedPackage", new ComponentOverride$Condition$SelectedPackage$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("operator", 0);
        PluginGeneratedSerialDescriptor.j("packages", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ComponentOverride$Condition$SelectedPackage$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        ComponentOverride$Condition$SelectedPackage.access$get$childSerializers$cp();
        return 2;
    }

    public ComponentOverride$Condition$SelectedPackage deserialize(Decoder p0) {
        p0.getClass();
        ComponentOverride$Condition$SelectedPackage$$serializer.getDescriptor();
        p0.a(ComponentOverride$Condition$SelectedPackage$$serializer.getDescriptor(..));
        ComponentOverride$Condition$SelectedPackage.access$get$childSerializers$cp();
      L_16:
        if (if-eqz(1)) goto L_43;
        Decoder.a(..).u(ComponentOverride$Condition$SelectedPackage$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_41;
        if (if-eqz(kp0.u(..))) goto L_34;
        if (if-ne(kp0.u(..), 1)) goto L_30;
        Decoder.a(..).c0(ComponentOverride$Condition$SelectedPackage$$serializer.getDescriptor(..), 1, kp0.u(..), 0);
      L_30:
        l61.f(kp0.u(..));
        return 0;
      L_34:
        Decoder.a(..).c0(ComponentOverride$Condition$SelectedPackage$$serializer.getDescriptor(..), 0, kp0.u(..), 0);
      L_41:
      L_43:
        Decoder.a(..).b(ComponentOverride$Condition$SelectedPackage$$serializer.getDescriptor(..));
        new ComponentOverride$Condition$SelectedPackage(0, kp0.c0(..), kp0.c0(..), 0);
        return new ComponentOverride$Condition$SelectedPackage(..);
    }

    public Object deserialize(Decoder p0) {
        ComponentOverride$Condition$SelectedPackage$$serializer.deserialize(p0);
        return ComponentOverride$Condition$SelectedPackage$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ComponentOverride$Condition$SelectedPackage$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ComponentOverride$Condition$SelectedPackage p1) {
        p0.getClass();
        p1.getClass();
        ComponentOverride$Condition$SelectedPackage$$serializer.getDescriptor();
        p0.a(ComponentOverride$Condition$SelectedPackage$$serializer.getDescriptor(..));
        ComponentOverride$Condition$SelectedPackage.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ComponentOverride$Condition$SelectedPackage$$serializer.getDescriptor(..));
        Encoder.a(..).b(ComponentOverride$Condition$SelectedPackage$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ComponentOverride$Condition$SelectedPackage$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$SelectedPackage$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$SelectedPackage$Companion {
    private ComponentOverride$Condition$SelectedPackage$Companion() {
        new Object();
        return;
    }

    public ComponentOverride$Condition$SelectedPackage$Companion(DefaultConstructorMarker p0) {
        new ComponentOverride$Condition$SelectedPackage$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ComponentOverride$Condition$SelectedPackage$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$State
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$State {
    private static final KSerializer[] $childSerializers;
    public static final ComponentOverride$Condition$State$Companion Companion;
    private final String name;
    private final ComponentOverride$EqualityOperator operator;
    private final d value;

    static <clinit>() {
        new ComponentOverride$Condition$State$Companion(0);
        Companion = new ComponentOverride$Condition$State$Companion(..);
        ComponentOverride$EqualityOperator$Companion.serializer();
        $childSerializers = 3;
        return;
    }

    public ComponentOverride$Condition$State(int p0, ComponentOverride$EqualityOperator p1, String p2, d p3, ih5 p4) {
        if (if-ne(7, p4)) goto L_1a;
        new Object();
        operator = p1;
        name = p2;
        value = p3;
        if (if-nez(new Object(..))) goto L_13;
        return;
      L_13:
        ra0.j("State condition value must not be null");
        throw 0;
      L_1a:
        ComponentOverride$Condition$State$$serializer.getDescriptor();
        de4.H(p0, 7, ComponentOverride$Condition$State$$serializer.getDescriptor(..));
        throw 0;
    }

    public ComponentOverride$Condition$State(ComponentOverride$EqualityOperator p0, String p1, d p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        operator = p0;
        name = p1;
        value = p2;
        if (if-nez(new Object(..))) goto L_17;
        return;
      L_17:
        ra0.j("State condition value must not be null");
        throw 0;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ComponentOverride$Condition$State.$childSerializers;
    }

    public static ComponentOverride$Condition$State copy$default(ComponentOverride$Condition$State p0, ComponentOverride$EqualityOperator p1, String p2, d p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(operator, name, value);
        return ComponentOverride$Condition$State.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(ComponentOverride$Condition$State p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ComponentOverride$Condition$State.$childSerializers, operator);
        p1.U(p2, 1, name);
        p1.V(p2, 2, sw2.a, value);
        return;
    }

    public final ComponentOverride$EqualityOperator component1() {
        return operator;
    }

    public final String component2() {
        return name;
    }

    public final d component3() {
        return value;
    }

    public final ComponentOverride$Condition$State copy(ComponentOverride$EqualityOperator p0, String p1, d p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new ComponentOverride$Condition$State(p0, p1, p2);
        return new ComponentOverride$Condition$State(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(operator, operator)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(value, value);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final String getName() {
        return name;
    }

    public final ComponentOverride$EqualityOperator getOperator() {
        return operator;
    }

    public final d getValue() {
        return value;
    }

    public int hashCode() {
        operator.hashCode();
        xp5.f(Object.hashCode(..), name, 31);
        Object.hashCode();
        return Object.hashCode(..);
    }

    public boolean isRule() {
        return 1;
    }

    public String toString() {
        new StringBuilder("State(operator=");
        new StringBuilder(..).append(operator);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", value=");
        new StringBuilder(..).append(value);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$State$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$State$$serializer {
    public static final ComponentOverride$Condition$State$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ComponentOverride$Condition$State$$serializer();
        INSTANCE = new ComponentOverride$Condition$State$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.State", new ComponentOverride$Condition$State$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("operator", 0);
        PluginGeneratedSerialDescriptor.j("name", 0);
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ComponentOverride$Condition$State$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        ComponentOverride$Condition$State.access$get$childSerializers$cp();
        return 3;
    }

    public ComponentOverride$Condition$State deserialize(Decoder p0) {
        p0.getClass();
        ComponentOverride$Condition$State$$serializer.getDescriptor();
        p0.a(ComponentOverride$Condition$State$$serializer.getDescriptor(..));
        ComponentOverride$Condition$State.access$get$childSerializers$cp();
      L_17:
        if (if-eqz(1)) goto L_4e;
        Decoder.a(..).u(ComponentOverride$Condition$State$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4c;
        if (if-eqz(kp0.u(..))) goto L_3e;
        if (if-eq(kp0.u(..), 1)) goto L_37;
        if (if-ne(kp0.u(..), 2)) goto L_33;
        Decoder.a(..).c0(ComponentOverride$Condition$State$$serializer.getDescriptor(..), 2, sw2.a, 0);
      L_33:
        l61.f(kp0.c0(..));
        return 0;
      L_37:
        Decoder.a(..).r(ComponentOverride$Condition$State$$serializer.getDescriptor(..), 1);
      L_3e:
        Decoder.a(..).c0(ComponentOverride$Condition$State$$serializer.getDescriptor(..), 0, kp0.c0(..), 0);
      L_4c:
      L_4e:
        Decoder.a(..).b(ComponentOverride$Condition$State$$serializer.getDescriptor(..));
        new ComponentOverride$Condition$State(0, kp0.c0(..), kp0.r(..), kp0.c0(..), 0);
        return new ComponentOverride$Condition$State(..);
    }

    public Object deserialize(Decoder p0) {
        ComponentOverride$Condition$State$$serializer.deserialize(p0);
        return ComponentOverride$Condition$State$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ComponentOverride$Condition$State$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ComponentOverride$Condition$State p1) {
        p0.getClass();
        p1.getClass();
        ComponentOverride$Condition$State$$serializer.getDescriptor();
        p0.a(ComponentOverride$Condition$State$$serializer.getDescriptor(..));
        ComponentOverride$Condition$State.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ComponentOverride$Condition$State$$serializer.getDescriptor(..));
        Encoder.a(..).b(ComponentOverride$Condition$State$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ComponentOverride$Condition$State$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$State$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$State$Companion {
    private ComponentOverride$Condition$State$Companion() {
        new Object();
        return;
    }

    public ComponentOverride$Condition$State$Companion(DefaultConstructorMarker p0) {
        new ComponentOverride$Condition$State$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ComponentOverride$Condition$State$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Unsupported
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$Unsupported {
    private static final y63 $cachedSerializer$delegate;
    public static final ComponentOverride$Condition$Unsupported INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$Unsupported();
        INSTANCE = new ComponentOverride$Condition$Unsupported(..);
        a.a(LazyThreadSafetyMode.e, ComponentOverride$Condition$Unsupported$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ComponentOverride$Condition$Unsupported() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ComponentOverride$Condition$Unsupported.get$cachedSerializer();
        return ComponentOverride$Condition$Unsupported.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Unsupported$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ComponentOverride$Condition$Unsupported$1 extends Lambda {
    public static final ComponentOverride$Condition$Unsupported$1 INSTANCE;

    static <clinit>() {
        new ComponentOverride$Condition$Unsupported$1();
        INSTANCE = new ComponentOverride$Condition$Unsupported$1(..);
        return;
    }

    public ComponentOverride$Condition$Unsupported$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ComponentOverride$Condition$Unsupported$1.invoke();
        return ComponentOverride$Condition$Unsupported$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.Unsupported", ComponentOverride$Condition$Unsupported.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Variable
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$Variable {
    private static final KSerializer[] $childSerializers;
    public static final ComponentOverride$Condition$Variable$Companion Companion;
    private final ComponentOverride$EqualityOperator operator;
    private final d value;
    private final String variable;

    static <clinit>() {
        new ComponentOverride$Condition$Variable$Companion(0);
        Companion = new ComponentOverride$Condition$Variable$Companion(..);
        ComponentOverride$EqualityOperator$Companion.serializer();
        $childSerializers = 3;
        return;
    }

    public ComponentOverride$Condition$Variable(int p0, ComponentOverride$EqualityOperator p1, String p2, d p3, ih5 p4) {
        if (if-ne(7, p4)) goto L_f;
        new Object();
        operator = p1;
        variable = p2;
        value = p3;
        return;
      L_f:
        ComponentOverride$Condition$Variable$$serializer.getDescriptor();
        de4.H(p0, 7, ComponentOverride$Condition$Variable$$serializer.getDescriptor(..));
        throw 0;
    }

    public ComponentOverride$Condition$Variable(ComponentOverride$EqualityOperator p0, String p1, d p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        operator = p0;
        variable = p1;
        value = p2;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ComponentOverride$Condition$Variable.$childSerializers;
    }

    public static ComponentOverride$Condition$Variable copy$default(ComponentOverride$Condition$Variable p0, ComponentOverride$EqualityOperator p1, String p2, d p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(operator, variable, value);
        return ComponentOverride$Condition$Variable.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(ComponentOverride$Condition$Variable p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ComponentOverride$Condition$Variable.$childSerializers, operator);
        p1.U(p2, 1, variable);
        p1.V(p2, 2, sw2.a, value);
        return;
    }

    public final ComponentOverride$EqualityOperator component1() {
        return operator;
    }

    public final String component2() {
        return variable;
    }

    public final d component3() {
        return value;
    }

    public final ComponentOverride$Condition$Variable copy(ComponentOverride$EqualityOperator p0, String p1, d p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new ComponentOverride$Condition$Variable(p0, p1, p2);
        return new ComponentOverride$Condition$Variable(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(operator, operator)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(variable, variable);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(value, value);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final ComponentOverride$EqualityOperator getOperator() {
        return operator;
    }

    public final d getValue() {
        return value;
    }

    public final String getVariable() {
        return variable;
    }

    public int hashCode() {
        operator.hashCode();
        xp5.f(Object.hashCode(..), variable, 31);
        Object.hashCode();
        return Object.hashCode(..);
    }

    public boolean isRule() {
        return 1;
    }

    public String toString() {
        new StringBuilder("Variable(operator=");
        new StringBuilder(..).append(operator);
        new StringBuilder(..).append(", variable=");
        new StringBuilder(..).append(variable);
        new StringBuilder(..).append(", value=");
        new StringBuilder(..).append(value);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Variable$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$Variable$$serializer {
    public static final ComponentOverride$Condition$Variable$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ComponentOverride$Condition$Variable$$serializer();
        INSTANCE = new ComponentOverride$Condition$Variable$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.Variable", new ComponentOverride$Condition$Variable$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("operator", 0);
        PluginGeneratedSerialDescriptor.j("variable", 0);
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ComponentOverride$Condition$Variable$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        ComponentOverride$Condition$Variable.access$get$childSerializers$cp();
        return 3;
    }

    public ComponentOverride$Condition$Variable deserialize(Decoder p0) {
        p0.getClass();
        ComponentOverride$Condition$Variable$$serializer.getDescriptor();
        p0.a(ComponentOverride$Condition$Variable$$serializer.getDescriptor(..));
        ComponentOverride$Condition$Variable.access$get$childSerializers$cp();
      L_17:
        if (if-eqz(1)) goto L_4e;
        Decoder.a(..).u(ComponentOverride$Condition$Variable$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4c;
        if (if-eqz(kp0.u(..))) goto L_3e;
        if (if-eq(kp0.u(..), 1)) goto L_37;
        if (if-ne(kp0.u(..), 2)) goto L_33;
        Decoder.a(..).c0(ComponentOverride$Condition$Variable$$serializer.getDescriptor(..), 2, sw2.a, 0);
      L_33:
        l61.f(kp0.c0(..));
        return 0;
      L_37:
        Decoder.a(..).r(ComponentOverride$Condition$Variable$$serializer.getDescriptor(..), 1);
      L_3e:
        Decoder.a(..).c0(ComponentOverride$Condition$Variable$$serializer.getDescriptor(..), 0, kp0.c0(..), 0);
      L_4c:
      L_4e:
        Decoder.a(..).b(ComponentOverride$Condition$Variable$$serializer.getDescriptor(..));
        new ComponentOverride$Condition$Variable(0, kp0.c0(..), kp0.r(..), kp0.c0(..), 0);
        return new ComponentOverride$Condition$Variable(..);
    }

    public Object deserialize(Decoder p0) {
        ComponentOverride$Condition$Variable$$serializer.deserialize(p0);
        return ComponentOverride$Condition$Variable$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ComponentOverride$Condition$Variable$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ComponentOverride$Condition$Variable p1) {
        p0.getClass();
        p1.getClass();
        ComponentOverride$Condition$Variable$$serializer.getDescriptor();
        p0.a(ComponentOverride$Condition$Variable$$serializer.getDescriptor(..));
        ComponentOverride$Condition$Variable.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ComponentOverride$Condition$Variable$$serializer.getDescriptor(..));
        Encoder.a(..).b(ComponentOverride$Condition$Variable$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ComponentOverride$Condition$Variable$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$Condition$Variable$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$Condition$Variable$Companion {
    private ComponentOverride$Condition$Variable$Companion() {
        new Object();
        return;
    }

    public ComponentOverride$Condition$Variable$Companion(DefaultConstructorMarker p0) {
        new ComponentOverride$Condition$Variable$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ComponentOverride$Condition$Variable$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$EqualityOperator
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$EqualityOperator extends Enum {
    private static final ComponentOverride$EqualityOperator[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final ComponentOverride$EqualityOperator$Companion Companion;
    public static final ComponentOverride$EqualityOperator EQUALS;
    public static final ComponentOverride$EqualityOperator NOT_EQUALS;

    private static final ComponentOverride$EqualityOperator[] $values() {
        return v0;
    }

    static <clinit>() {
        new ComponentOverride$EqualityOperator("EQUALS", 0);
        EQUALS = new ComponentOverride$EqualityOperator(..);
        new ComponentOverride$EqualityOperator("NOT_EQUALS", 1);
        NOT_EQUALS = new ComponentOverride$EqualityOperator(..);
        ComponentOverride$EqualityOperator.$values();
        $VALUES = ComponentOverride$EqualityOperator.$values(..);
        new ComponentOverride$EqualityOperator$Companion(0);
        Companion = new ComponentOverride$EqualityOperator$Companion(..);
        a.a(LazyThreadSafetyMode.e, ComponentOverride$EqualityOperator$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ComponentOverride$EqualityOperator(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return ComponentOverride$EqualityOperator.$cachedSerializer$delegate;
    }

    public static ComponentOverride$EqualityOperator valueOf(String p0) {
        Enum.valueOf(ComponentOverride$EqualityOperator.class, p0);
        return Enum.valueOf(..);
    }

    public static ComponentOverride$EqualityOperator[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$EqualityOperator$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentOverride$EqualityOperator$Companion {
    private ComponentOverride$EqualityOperator$Companion() {
        new Object();
        return;
    }

    public ComponentOverride$EqualityOperator$Companion(DefaultConstructorMarker p0) {
        new ComponentOverride$EqualityOperator$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        ComponentOverride$EqualityOperator.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ComponentOverride$EqualityOperator$Companion.get$cachedSerializer();
        return ComponentOverride$EqualityOperator$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentOverride$EqualityOperator$Companion$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ComponentOverride$EqualityOperator$Companion$1 extends Lambda {
    public static final ComponentOverride$EqualityOperator$Companion$1 INSTANCE;

    static <clinit>() {
        new ComponentOverride$EqualityOperator$Companion$1();
        INSTANCE = new ComponentOverride$EqualityOperator$Companion$1(..);
        return;
    }

    public ComponentOverride$EqualityOperator$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ComponentOverride$EqualityOperator$Companion$1.invoke();
        return ComponentOverride$EqualityOperator$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$EqualityOperator.values();
        db7.s("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.EqualityOperator", ComponentOverride$EqualityOperator.values(..), v0, v1);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentsConfig$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentsConfig$$serializer {
    public static final ComponentsConfig$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ComponentsConfig$$serializer();
        INSTANCE = new ComponentsConfig$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.ComponentsConfig", new ComponentsConfig$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("base", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ComponentsConfig$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public ComponentsConfig deserialize(Decoder p0) {
        p0.getClass();
        ComponentsConfig$$serializer.getDescriptor();
        p0.a(ComponentsConfig$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(ComponentsConfig$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(ComponentsConfig$$serializer.getDescriptor(..), 0, PaywallComponentsConfig$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(ComponentsConfig$$serializer.getDescriptor(..));
        new ComponentsConfig(1, kp0.c0(..), 0);
        return new ComponentsConfig(..);
    }

    public Object deserialize(Decoder p0) {
        ComponentsConfig$$serializer.deserialize(p0);
        return ComponentsConfig$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ComponentsConfig$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ComponentsConfig p1) {
        p0.getClass();
        p1.getClass();
        ComponentsConfig$$serializer.getDescriptor();
        p0.a(ComponentsConfig$$serializer.getDescriptor(..));
        ComponentsConfig.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ComponentsConfig$$serializer.getDescriptor(..));
        Encoder.a(..).b(ComponentsConfig$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ComponentsConfig$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ComponentsConfig$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ComponentsConfig$Companion {
    private ComponentsConfig$Companion() {
        new Object();
        return;
    }

    public ComponentsConfig$Companion(DefaultConstructorMarker p0) {
        new ComponentsConfig$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ComponentsConfig$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$1 extends Lambda {
    public static final ConditionSerializer$1 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$1();
        INSTANCE = new ConditionSerializer$1(..);
        return;
    }

    public ConditionSerializer$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConditionSerializer$1.invoke();
        return ConditionSerializer$1.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$Condition$Compact.serializer();
        return ComponentOverride$Condition$Compact.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$10
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$10 extends Lambda {
    public static final ConditionSerializer$10 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$10();
        INSTANCE = new ConditionSerializer$10(..);
        return;
    }

    public ConditionSerializer$10() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConditionSerializer$10.invoke();
        return ConditionSerializer$10.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$Condition$SelectedPackage$Companion.serializer();
        return ComponentOverride$Condition$SelectedPackage$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$11
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$11 extends Lambda {
    public static final ConditionSerializer$11 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$11();
        INSTANCE = new ConditionSerializer$11(..);
        return;
    }

    public ConditionSerializer$11() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConditionSerializer$11.invoke();
        return ConditionSerializer$11.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$Condition$Variable$Companion.serializer();
        return ComponentOverride$Condition$Variable$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$12
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$12 extends Lambda {
    public static final ConditionSerializer$12 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$12();
        INSTANCE = new ConditionSerializer$12(..);
        return;
    }

    public ConditionSerializer$12() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConditionSerializer$12.invoke();
        return ConditionSerializer$12.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$Condition$State$Companion.serializer();
        return ComponentOverride$Condition$State$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$13
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$13 extends Lambda {
    public static final ConditionSerializer$13 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$13();
        INSTANCE = new ConditionSerializer$13(..);
        return;
    }

    public ConditionSerializer$13() {
        new Lambda(1);
        return;
    }

    public final ComponentOverride$Condition invoke(String p0) {
        p0.getClass();
        return ComponentOverride$Condition$Unsupported.INSTANCE;
    }

    public Object invoke(Object p0) {
        ConditionSerializer$13.invoke(p0);
        return ConditionSerializer$13.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$2
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$2 extends Lambda {
    public static final ConditionSerializer$2 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$2();
        INSTANCE = new ConditionSerializer$2(..);
        return;
    }

    public ConditionSerializer$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConditionSerializer$2.invoke();
        return ConditionSerializer$2.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$Condition$Medium.serializer();
        return ComponentOverride$Condition$Medium.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$3
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$3 extends Lambda {
    public static final ConditionSerializer$3 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$3();
        INSTANCE = new ConditionSerializer$3(..);
        return;
    }

    public ConditionSerializer$3() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConditionSerializer$3.invoke();
        return ConditionSerializer$3.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$Condition$Expanded.serializer();
        return ComponentOverride$Condition$Expanded.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$4
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$4 extends Lambda {
    public static final ConditionSerializer$4 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$4();
        INSTANCE = new ConditionSerializer$4(..);
        return;
    }

    public ConditionSerializer$4() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConditionSerializer$4.invoke();
        return ConditionSerializer$4.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$Condition$IntroOffer.serializer();
        return ComponentOverride$Condition$IntroOffer.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$5
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$5 extends Lambda {
    public static final ConditionSerializer$5 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$5();
        INSTANCE = new ConditionSerializer$5(..);
        return;
    }

    public ConditionSerializer$5() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConditionSerializer$5.invoke();
        return ConditionSerializer$5.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$Condition$IntroOfferRule$Companion.serializer();
        return ComponentOverride$Condition$IntroOfferRule$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$6
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$6 extends Lambda {
    public static final ConditionSerializer$6 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$6();
        INSTANCE = new ConditionSerializer$6(..);
        return;
    }

    public ConditionSerializer$6() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConditionSerializer$6.invoke();
        return ConditionSerializer$6.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$Condition$MultiplePhaseOffers.serializer();
        return ComponentOverride$Condition$MultiplePhaseOffers.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$7
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$7 extends Lambda {
    public static final ConditionSerializer$7 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$7();
        INSTANCE = new ConditionSerializer$7(..);
        return;
    }

    public ConditionSerializer$7() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConditionSerializer$7.invoke();
        return ConditionSerializer$7.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$Condition$Selected.serializer();
        return ComponentOverride$Condition$Selected.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$8
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$8 extends Lambda {
    public static final ConditionSerializer$8 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$8();
        INSTANCE = new ConditionSerializer$8(..);
        return;
    }

    public ConditionSerializer$8() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConditionSerializer$8.invoke();
        return ConditionSerializer$8.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$Condition$PromoOffer.serializer();
        return ComponentOverride$Condition$PromoOffer.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ConditionSerializer$9
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class ConditionSerializer$9 extends Lambda {
    public static final ConditionSerializer$9 INSTANCE;

    static <clinit>() {
        new ConditionSerializer$9();
        INSTANCE = new ConditionSerializer$9(..);
        return;
    }

    public ConditionSerializer$9() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConditionSerializer$9.invoke();
        return ConditionSerializer$9.invoke(..);
    }

    public final KSerializer invoke() {
        ComponentOverride$Condition$PromoOfferRule$Companion.serializer();
        return ComponentOverride$Condition$PromoOfferRule$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ExitOffer$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ExitOffer$$serializer {
    public static final ExitOffer$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ExitOffer$$serializer();
        INSTANCE = new ExitOffer$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.ExitOffer", new ExitOffer$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("offering_id", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ExitOffer$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public ExitOffer deserialize(Decoder p0) {
        p0.getClass();
        ExitOffer$$serializer.getDescriptor();
        p0.a(ExitOffer$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_28;
        Decoder.a(..).u(ExitOffer$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_26;
        if (if-nez(kp0.u(..))) goto L_22;
        Decoder.a(..).r(ExitOffer$$serializer.getDescriptor(..), 0);
      L_22:
        l61.f(kp0.u(..));
        return 0;
      L_26:
      L_28:
        Decoder.a(..).b(ExitOffer$$serializer.getDescriptor(..));
        new ExitOffer(1, kp0.r(..), 0);
        return new ExitOffer(..);
    }

    public Object deserialize(Decoder p0) {
        ExitOffer$$serializer.deserialize(p0);
        return ExitOffer$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ExitOffer$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ExitOffer p1) {
        p0.getClass();
        p1.getClass();
        ExitOffer$$serializer.getDescriptor();
        p0.a(ExitOffer$$serializer.getDescriptor(..));
        ExitOffer.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ExitOffer$$serializer.getDescriptor(..));
        Encoder.a(..).b(ExitOffer$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ExitOffer$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ExitOffer$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ExitOffer$Companion {
    private ExitOffer$Companion() {
        new Object();
        return;
    }

    public ExitOffer$Companion(DefaultConstructorMarker p0) {
        new ExitOffer$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ExitOffer$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ExitOffers$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ExitOffers$$serializer {
    public static final ExitOffers$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ExitOffers$$serializer();
        INSTANCE = new ExitOffers$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.ExitOffers", new ExitOffers$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("dismiss", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ExitOffers$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(ExitOffer$$serializer.INSTANCE);
        return 1;
    }

    public ExitOffers deserialize(Decoder p0) {
        p0.getClass();
        ExitOffers$$serializer.getDescriptor();
        p0.a(ExitOffers$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(ExitOffers$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).a0(ExitOffers$$serializer.getDescriptor(..), 0, ExitOffer$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(ExitOffers$$serializer.getDescriptor(..));
        new ExitOffers(1, kp0.a0(..), 0);
        return new ExitOffers(..);
    }

    public Object deserialize(Decoder p0) {
        ExitOffers$$serializer.deserialize(p0);
        return ExitOffers$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ExitOffers$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ExitOffers p1) {
        p0.getClass();
        p1.getClass();
        ExitOffers$$serializer.getDescriptor();
        p0.a(ExitOffers$$serializer.getDescriptor(..));
        ExitOffers.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ExitOffers$$serializer.getDescriptor(..));
        Encoder.a(..).b(ExitOffers$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ExitOffers$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ExitOffers$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ExitOffers$Companion {
    private ExitOffers$Companion() {
        new Object();
        return;
    }

    public ExitOffers$Companion(DefaultConstructorMarker p0) {
        new ExitOffers$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ExitOffers$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocaleId$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocaleId$$serializer {
    public static final LocaleId$$serializer INSTANCE;
    private static final hn2 descriptor;

    static <clinit>() {
        new LocaleId$$serializer();
        INSTANCE = new LocaleId$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.LocaleId", new LocaleId$$serializer(..), 1);
        l = 1;
        VarHandle.storeStoreFence();
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private LocaleId$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public Object deserialize(Decoder p0) {
        LocaleId$$serializer.deserialize-8pYHj4M(p0);
        LocaleId.box-impl(LocaleId$$serializer.deserialize-8pYHj4M(..));
        return LocaleId.box-impl(..);
    }

    public String deserialize-8pYHj4M(Decoder p0) {
        p0.getClass();
        LocaleId$$serializer.getDescriptor();
        p0.y(LocaleId$$serializer.getDescriptor(..));
        Decoder.y(..).S();
        LocaleId.constructor-impl(Decoder.S(..));
        return LocaleId.constructor-impl(..);
    }

    public SerialDescriptor getDescriptor() {
        return LocaleId$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        p1.unbox-impl();
        LocaleId$$serializer.serialize-64pKzr8(p0, LocaleId.unbox-impl(..));
        return;
    }

    public void serialize-64pKzr8(Encoder p0, String p1) {
        p0.getClass();
        p1.getClass();
        LocaleId$$serializer.getDescriptor();
        p0.x(LocaleId$$serializer.getDescriptor(..));
        if (if-nez(Encoder.x(..))) goto L_11;
        return;
      L_11:
        Encoder.x(..).g0(p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocaleId$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocaleId$Companion {
    private LocaleId$Companion() {
        new Object();
        return;
    }

    public LocaleId$Companion(DefaultConstructorMarker p0) {
        new LocaleId$Companion();
        return;
    }

    public final KSerializer serializer() {
        return LocaleId$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationData$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationData$Companion {
    static final LocalizationData$Companion $$INSTANCE;

    static <clinit>() {
        new LocalizationData$Companion();
        $$INSTANCE = new LocalizationData$Companion(..);
        return;
    }

    private LocalizationData$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        return LocalizationDataSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationData$Image
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationData$Image {
    public static final LocalizationData$Image$Companion Companion;
    private final ThemeImageUrls value;

    static <clinit>() {
        new LocalizationData$Image$Companion(0);
        Companion = new LocalizationData$Image$Companion(..);
        return;
    }

    private LocalizationData$Image(ThemeImageUrls p0) {
        new Object();
        value = p0;
        return;
    }

    public static final LocalizationData$Image box-impl(ThemeImageUrls p0) {
        new LocalizationData$Image(p0);
        return new LocalizationData$Image(..);
    }

    public static ThemeImageUrls constructor-impl(ThemeImageUrls p0) {
        p0.getClass();
        return p0;
    }

    public static boolean equals-impl(ThemeImageUrls p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        p1.unbox-impl();
        Intrinsics.c(p0, LocalizationData$Image.unbox-impl(..));
        if (if-nez(Intrinsics.c(..))) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public static final boolean equals-impl0(ThemeImageUrls p0, ThemeImageUrls p1) {
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public static int hashCode-impl(ThemeImageUrls p0) {
        p0.hashCode();
        return ThemeImageUrls.hashCode(..);
    }

    public static String toString-impl(ThemeImageUrls p0) {
        new StringBuilder("Image(value=");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public boolean equals(Object p0) {
        LocalizationData$Image.equals-impl(value, p0);
        return LocalizationData$Image.equals-impl(..);
    }

    public final ThemeImageUrls getValue() {
        return value;
    }

    public int hashCode() {
        LocalizationData$Image.hashCode-impl(value);
        return LocalizationData$Image.hashCode-impl(..);
    }

    public String toString() {
        LocalizationData$Image.toString-impl(value);
        return LocalizationData$Image.toString-impl(..);
    }

    public final ThemeImageUrls unbox-impl() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationData$Image$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationData$Image$$serializer {
    public static final LocalizationData$Image$$serializer INSTANCE;
    private static final hn2 descriptor;

    static <clinit>() {
        new LocalizationData$Image$$serializer();
        INSTANCE = new LocalizationData$Image$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.LocalizationData.Image", new LocalizationData$Image$$serializer(..), 1);
        l = 1;
        VarHandle.storeStoreFence();
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private LocalizationData$Image$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public Object deserialize(Decoder p0) {
        LocalizationData$Image$$serializer.deserialize-xI4gazs(p0);
        LocalizationData$Image.box-impl(LocalizationData$Image$$serializer.deserialize-xI4gazs(..));
        return LocalizationData$Image.box-impl(..);
    }

    public ThemeImageUrls deserialize-xI4gazs(Decoder p0) {
        p0.getClass();
        LocalizationData$Image$$serializer.getDescriptor();
        p0.y(LocalizationData$Image$$serializer.getDescriptor(..));
        Decoder.y(..).v(ThemeImageUrls$$serializer.INSTANCE);
        LocalizationData$Image.constructor-impl(Decoder.v(..));
        return LocalizationData$Image.constructor-impl(..);
    }

    public SerialDescriptor getDescriptor() {
        return LocalizationData$Image$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        p1.unbox-impl();
        LocalizationData$Image$$serializer.serialize-qu_9WGk(p0, LocalizationData$Image.unbox-impl(..));
        return;
    }

    public void serialize-qu_9WGk(Encoder p0, ThemeImageUrls p1) {
        p0.getClass();
        p1.getClass();
        LocalizationData$Image$$serializer.getDescriptor();
        p0.x(LocalizationData$Image$$serializer.getDescriptor(..));
        if (if-nez(Encoder.x(..))) goto L_11;
        return;
      L_11:
        Encoder.x(..).Q(ThemeImageUrls$$serializer.INSTANCE, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationData$Image$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationData$Image$Companion {
    private LocalizationData$Image$Companion() {
        new Object();
        return;
    }

    public LocalizationData$Image$Companion(DefaultConstructorMarker p0) {
        new LocalizationData$Image$Companion();
        return;
    }

    public final KSerializer serializer() {
        return LocalizationData$Image$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationData$Text
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationData$Text {
    public static final LocalizationData$Text$Companion Companion;
    private final String value;

    static <clinit>() {
        new LocalizationData$Text$Companion(0);
        Companion = new LocalizationData$Text$Companion(..);
        return;
    }

    private LocalizationData$Text(String p0) {
        new Object();
        value = p0;
        return;
    }

    public static final LocalizationData$Text box-impl(String p0) {
        new LocalizationData$Text(p0);
        return new LocalizationData$Text(..);
    }

    public static String constructor-impl(String p0) {
        p0.getClass();
        return p0;
    }

    public static boolean equals-impl(String p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        p1.unbox-impl();
        Intrinsics.c(p0, LocalizationData$Text.unbox-impl(..));
        if (if-nez(Intrinsics.c(..))) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public static final boolean equals-impl0(String p0, String p1) {
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public static int hashCode-impl(String p0) {
        p0.hashCode();
        return String.hashCode(..);
    }

    public static String toString-impl(String p0) {
        xp5.i(41, "Text(value=", p0);
        return xp5.i(..);
    }

    public boolean equals(Object p0) {
        LocalizationData$Text.equals-impl(value, p0);
        return LocalizationData$Text.equals-impl(..);
    }

    public final String getValue() {
        return value;
    }

    public int hashCode() {
        LocalizationData$Text.hashCode-impl(value);
        return LocalizationData$Text.hashCode-impl(..);
    }

    public String toString() {
        LocalizationData$Text.toString-impl(value);
        return LocalizationData$Text.toString-impl(..);
    }

    public final String unbox-impl() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationData$Text$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationData$Text$$serializer {
    public static final LocalizationData$Text$$serializer INSTANCE;
    private static final hn2 descriptor;

    static <clinit>() {
        new LocalizationData$Text$$serializer();
        INSTANCE = new LocalizationData$Text$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.LocalizationData.Text", new LocalizationData$Text$$serializer(..), 1);
        l = 1;
        VarHandle.storeStoreFence();
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private LocalizationData$Text$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public Object deserialize(Decoder p0) {
        LocalizationData$Text$$serializer.deserialize-hwxatic(p0);
        LocalizationData$Text.box-impl(LocalizationData$Text$$serializer.deserialize-hwxatic(..));
        return LocalizationData$Text.box-impl(..);
    }

    public String deserialize-hwxatic(Decoder p0) {
        p0.getClass();
        LocalizationData$Text$$serializer.getDescriptor();
        p0.y(LocalizationData$Text$$serializer.getDescriptor(..));
        Decoder.y(..).S();
        LocalizationData$Text.constructor-impl(Decoder.S(..));
        return LocalizationData$Text.constructor-impl(..);
    }

    public SerialDescriptor getDescriptor() {
        return LocalizationData$Text$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        p1.unbox-impl();
        LocalizationData$Text$$serializer.serialize-A1Miogs(p0, LocalizationData$Text.unbox-impl(..));
        return;
    }

    public void serialize-A1Miogs(Encoder p0, String p1) {
        p0.getClass();
        p1.getClass();
        LocalizationData$Text$$serializer.getDescriptor();
        p0.x(LocalizationData$Text$$serializer.getDescriptor(..));
        if (if-nez(Encoder.x(..))) goto L_11;
        return;
      L_11:
        Encoder.x(..).g0(p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationData$Text$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationData$Text$Companion {
    private LocalizationData$Text$Companion() {
        new Object();
        return;
    }

    public LocalizationData$Text$Companion(DefaultConstructorMarker p0) {
        new LocalizationData$Text$Companion();
        return;
    }

    public final KSerializer serializer() {
        return LocalizationData$Text$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationData$Video
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationData$Video {
    public static final LocalizationData$Video$Companion Companion;
    private final ThemeVideoUrls value;

    static <clinit>() {
        new LocalizationData$Video$Companion(0);
        Companion = new LocalizationData$Video$Companion(..);
        return;
    }

    private LocalizationData$Video(ThemeVideoUrls p0) {
        new Object();
        value = p0;
        return;
    }

    public static final LocalizationData$Video box-impl(ThemeVideoUrls p0) {
        new LocalizationData$Video(p0);
        return new LocalizationData$Video(..);
    }

    public static ThemeVideoUrls constructor-impl(ThemeVideoUrls p0) {
        p0.getClass();
        return p0;
    }

    public static boolean equals-impl(ThemeVideoUrls p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        p1.unbox-impl();
        Intrinsics.c(p0, LocalizationData$Video.unbox-impl(..));
        if (if-nez(Intrinsics.c(..))) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public static final boolean equals-impl0(ThemeVideoUrls p0, ThemeVideoUrls p1) {
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public static int hashCode-impl(ThemeVideoUrls p0) {
        p0.hashCode();
        return ThemeVideoUrls.hashCode(..);
    }

    public static String toString-impl(ThemeVideoUrls p0) {
        new StringBuilder("Video(value=");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public boolean equals(Object p0) {
        LocalizationData$Video.equals-impl(value, p0);
        return LocalizationData$Video.equals-impl(..);
    }

    public final ThemeVideoUrls getValue() {
        return value;
    }

    public int hashCode() {
        LocalizationData$Video.hashCode-impl(value);
        return LocalizationData$Video.hashCode-impl(..);
    }

    public String toString() {
        LocalizationData$Video.toString-impl(value);
        return LocalizationData$Video.toString-impl(..);
    }

    public final ThemeVideoUrls unbox-impl() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationData$Video$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationData$Video$$serializer {
    public static final LocalizationData$Video$$serializer INSTANCE;
    private static final hn2 descriptor;

    static <clinit>() {
        new LocalizationData$Video$$serializer();
        INSTANCE = new LocalizationData$Video$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.LocalizationData.Video", new LocalizationData$Video$$serializer(..), 1);
        l = 1;
        VarHandle.storeStoreFence();
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private LocalizationData$Video$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public Object deserialize(Decoder p0) {
        LocalizationData$Video$$serializer.deserialize-ujSbH98(p0);
        LocalizationData$Video.box-impl(LocalizationData$Video$$serializer.deserialize-ujSbH98(..));
        return LocalizationData$Video.box-impl(..);
    }

    public ThemeVideoUrls deserialize-ujSbH98(Decoder p0) {
        p0.getClass();
        LocalizationData$Video$$serializer.getDescriptor();
        p0.y(LocalizationData$Video$$serializer.getDescriptor(..));
        Decoder.y(..).v(ThemeVideoUrls$$serializer.INSTANCE);
        LocalizationData$Video.constructor-impl(Decoder.v(..));
        return LocalizationData$Video.constructor-impl(..);
    }

    public SerialDescriptor getDescriptor() {
        return LocalizationData$Video$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        p1.unbox-impl();
        LocalizationData$Video$$serializer.serialize-fSCuikk(p0, LocalizationData$Video.unbox-impl(..));
        return;
    }

    public void serialize-fSCuikk(Encoder p0, ThemeVideoUrls p1) {
        p0.getClass();
        p1.getClass();
        LocalizationData$Video$$serializer.getDescriptor();
        p0.x(LocalizationData$Video$$serializer.getDescriptor(..));
        if (if-nez(Encoder.x(..))) goto L_11;
        return;
      L_11:
        Encoder.x(..).Q(ThemeVideoUrls$$serializer.INSTANCE, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationData$Video$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationData$Video$Companion {
    private LocalizationData$Video$Companion() {
        new Object();
        return;
    }

    public LocalizationData$Video$Companion(DefaultConstructorMarker p0) {
        new LocalizationData$Video$Companion();
        return;
    }

    public final KSerializer serializer() {
        return LocalizationData$Video$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationKey$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationKey$$serializer {
    public static final LocalizationKey$$serializer INSTANCE;
    private static final hn2 descriptor;

    static <clinit>() {
        new LocalizationKey$$serializer();
        INSTANCE = new LocalizationKey$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.LocalizationKey", new LocalizationKey$$serializer(..), 1);
        l = 1;
        VarHandle.storeStoreFence();
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private LocalizationKey$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public Object deserialize(Decoder p0) {
        LocalizationKey$$serializer.deserialize-4Zn71J0(p0);
        LocalizationKey.box-impl(LocalizationKey$$serializer.deserialize-4Zn71J0(..));
        return LocalizationKey.box-impl(..);
    }

    public String deserialize-4Zn71J0(Decoder p0) {
        p0.getClass();
        LocalizationKey$$serializer.getDescriptor();
        p0.y(LocalizationKey$$serializer.getDescriptor(..));
        Decoder.y(..).S();
        LocalizationKey.constructor-impl(Decoder.S(..));
        return LocalizationKey.constructor-impl(..);
    }

    public SerialDescriptor getDescriptor() {
        return LocalizationKey$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        p1.unbox-impl();
        LocalizationKey$$serializer.serialize-7v81vok(p0, LocalizationKey.unbox-impl(..));
        return;
    }

    public void serialize-7v81vok(Encoder p0, String p1) {
        p0.getClass();
        p1.getClass();
        LocalizationKey$$serializer.getDescriptor();
        p0.x(LocalizationKey$$serializer.getDescriptor(..));
        if (if-nez(Encoder.x(..))) goto L_11;
        return;
      L_11:
        Encoder.x(..).g0(p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.LocalizationKey$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class LocalizationKey$Companion {
    private LocalizationKey$Companion() {
        new Object();
        return;
    }

    public LocalizationKey$Companion(DefaultConstructorMarker p0) {
        new LocalizationKey$Companion();
        return;
    }

    public final KSerializer serializer() {
        return LocalizationKey$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.PaywallComponentsConfig$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class PaywallComponentsConfig$$serializer {
    public static final PaywallComponentsConfig$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallComponentsConfig$$serializer();
        INSTANCE = new PaywallComponentsConfig$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.PaywallComponentsConfig", new PaywallComponentsConfig$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("stack", 0);
        PluginGeneratedSerialDescriptor.j("background", 0);
        PluginGeneratedSerialDescriptor.j("sticky_footer", 1);
        PluginGeneratedSerialDescriptor.j("header", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallComponentsConfig$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(StickyFooterComponent$$serializer.INSTANCE);
        np3.H(HeaderComponent$$serializer.INSTANCE);
        return 4;
    }

    public PaywallComponentsConfig deserialize(Decoder p0) {
        p0.getClass();
        PaywallComponentsConfig$$serializer.getDescriptor();
        p0.a(PaywallComponentsConfig$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_5d;
        Decoder.a(..).u(PaywallComponentsConfig$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_5b;
        if (if-eqz(kp0.u(..))) goto L_4f;
        if (if-eq(kp0.u(..), 1)) goto L_43;
        if (if-eq(kp0.u(..), 2)) goto L_37;
        if (if-ne(kp0.u(..), 3)) goto L_33;
        Decoder.a(..).a0(PaywallComponentsConfig$$serializer.getDescriptor(..), 3, HeaderComponent$$serializer.INSTANCE, 0);
      L_33:
        l61.f(kp0.a0(..));
        return 0;
      L_37:
        Decoder.a(..).a0(PaywallComponentsConfig$$serializer.getDescriptor(..), 3, StickyFooterComponent$$serializer.INSTANCE, 0);
      L_43:
        Decoder.a(..).c0(PaywallComponentsConfig$$serializer.getDescriptor(..), 1, BackgroundDeserializer.INSTANCE, 0);
      L_4f:
        Decoder.a(..).c0(PaywallComponentsConfig$$serializer.getDescriptor(..), 0, StackComponent$$serializer.INSTANCE, 0);
      L_5b:
      L_5d:
        Decoder.a(..).b(PaywallComponentsConfig$$serializer.getDescriptor(..));
        new PaywallComponentsConfig(0, kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), 0);
        return new PaywallComponentsConfig(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallComponentsConfig$$serializer.deserialize(p0);
        return PaywallComponentsConfig$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallComponentsConfig$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallComponentsConfig p1) {
        p0.getClass();
        p1.getClass();
        PaywallComponentsConfig$$serializer.getDescriptor();
        p0.a(PaywallComponentsConfig$$serializer.getDescriptor(..));
        PaywallComponentsConfig.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallComponentsConfig$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallComponentsConfig$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallComponentsConfig$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.PaywallComponentsConfig$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class PaywallComponentsConfig$Companion {
    private PaywallComponentsConfig$Companion() {
        new Object();
        return;
    }

    public PaywallComponentsConfig$Companion(DefaultConstructorMarker p0) {
        new PaywallComponentsConfig$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallComponentsConfig$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.PaywallComponentsData$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class PaywallComponentsData$$serializer {
    public static final PaywallComponentsData$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallComponentsData$$serializer();
        INSTANCE = new PaywallComponentsData$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.PaywallComponentsData", new PaywallComponentsData$$serializer(..), 12);
        PluginGeneratedSerialDescriptor.j("id", 1);
        PluginGeneratedSerialDescriptor.j("template_name", 0);
        PluginGeneratedSerialDescriptor.j("asset_base_url", 0);
        PluginGeneratedSerialDescriptor.j("components_config", 0);
        PluginGeneratedSerialDescriptor.j("components_localizations", 0);
        PluginGeneratedSerialDescriptor.j("default_locale", 0);
        PluginGeneratedSerialDescriptor.j("revision", 1);
        PluginGeneratedSerialDescriptor.j("zero_decimal_place_countries", 1);
        PluginGeneratedSerialDescriptor.j("exit_offers", 1);
        PluginGeneratedSerialDescriptor.j("play_store_product_change_mode", 1);
        PluginGeneratedSerialDescriptor.j("automatically_scale_font_size", 1);
        PluginGeneratedSerialDescriptor.j("state_declarations", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallComponentsData$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        PaywallComponentsData.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(ExitOffers$$serializer.INSTANCE);
        np3.H(ProductChangeConfigSerializer.INSTANCE);
        np3.H(StateDeclarationMapSerializer.INSTANCE);
        return 12;
    }

    public PaywallComponentsData deserialize(Decoder p0) {
        p0.getClass();
        PaywallComponentsData$$serializer.getDescriptor();
        p0.a(PaywallComponentsData$$serializer.getDescriptor(..));
        PaywallComponentsData.access$get$childSerializers$cp();
      L_24:
        if (if-eqz(1)) goto L_e0;
        Decoder.a(..).u(PaywallComponentsData$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PaywallComponentsData$$serializer.getDescriptor(..), 11, StateDeclarationMapSerializer.INSTANCE, 0);
        Decoder.a(..).W(PaywallComponentsData$$serializer.getDescriptor(..), 10);
        Decoder.a(..).a0(PaywallComponentsData$$serializer.getDescriptor(..), 9, ProductChangeConfigSerializer.INSTANCE, 0);
        Decoder.a(..).a0(PaywallComponentsData$$serializer.getDescriptor(..), 8, ExitOffers$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(PaywallComponentsData$$serializer.getDescriptor(..), 7, GoogleListSerializer.INSTANCE, 0);
        Decoder.a(..).n(PaywallComponentsData$$serializer.getDescriptor(..), 6);
        if (if-eqz(0)) goto L_82;
        LocaleId.box-impl(0);
      L_82:
      L_84:
        Decoder.a(..).c0(PaywallComponentsData$$serializer.getDescriptor(..), 5, LocaleId$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.c0(..))) goto L_93;
        kp0.c0(..).unbox-impl();
      L_93:
      L_95:
        Decoder.a(..).c0(PaywallComponentsData$$serializer.getDescriptor(..), 4, 0, 0);
        Decoder.a(..).c0(PaywallComponentsData$$serializer.getDescriptor(..), 3, ComponentsConfig$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(PaywallComponentsData$$serializer.getDescriptor(..), 2, URLSerializer.INSTANCE, 0);
        Decoder.a(..).r(PaywallComponentsData$$serializer.getDescriptor(..), 1);
        Decoder.a(..).a0(PaywallComponentsData$$serializer.getDescriptor(..), 0, bw5.a, 0);
      L_e0:
        Decoder.a(..).b(PaywallComponentsData$$serializer.getDescriptor(..));
        new PaywallComponentsData(0, kp0.a0(..), kp0.r(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), 0, kp0.n(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.W(..), kp0.a0(..), 0, 0);
        return new PaywallComponentsData(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallComponentsData$$serializer.deserialize(p0);
        return PaywallComponentsData$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallComponentsData$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallComponentsData p1) {
        p0.getClass();
        p1.getClass();
        PaywallComponentsData$$serializer.getDescriptor();
        p0.a(PaywallComponentsData$$serializer.getDescriptor(..));
        PaywallComponentsData.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallComponentsData$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallComponentsData$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallComponentsData$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.PaywallComponentsData$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class PaywallComponentsData$Companion {
    private PaywallComponentsData$Companion() {
        new Object();
        return;
    }

    public PaywallComponentsData$Companion(DefaultConstructorMarker p0) {
        new PaywallComponentsData$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallComponentsData$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ProductChangeConfig$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ProductChangeConfig$$serializer {
    public static final ProductChangeConfig$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ProductChangeConfig$$serializer();
        INSTANCE = new ProductChangeConfig$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.ProductChangeConfig", new ProductChangeConfig$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("upgrade_replacement_mode", 1);
        PluginGeneratedSerialDescriptor.j("downgrade_replacement_mode", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ProductChangeConfig$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public ProductChangeConfig deserialize(Decoder p0) {
        p0.getClass();
        ProductChangeConfig$$serializer.getDescriptor();
        p0.a(ProductChangeConfig$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(ProductChangeConfig$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).c0(ProductChangeConfig$$serializer.getDescriptor(..), 1, DowngradeReplacementModeDeserializer.INSTANCE, 0);
      L_2a:
        l61.f(DowngradeReplacementModeDeserializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).c0(ProductChangeConfig$$serializer.getDescriptor(..), 0, UpgradeReplacementModeDeserializer.INSTANCE, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(ProductChangeConfig$$serializer.getDescriptor(..));
        new ProductChangeConfig(0, kp0.c0(..), kp0.c0(..), 0);
        return new ProductChangeConfig(..);
    }

    public Object deserialize(Decoder p0) {
        ProductChangeConfig$$serializer.deserialize(p0);
        return ProductChangeConfig$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ProductChangeConfig$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ProductChangeConfig p1) {
        p0.getClass();
        p1.getClass();
        ProductChangeConfig$$serializer.getDescriptor();
        p0.a(ProductChangeConfig$$serializer.getDescriptor(..));
        ProductChangeConfig.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ProductChangeConfig$$serializer.getDescriptor(..));
        Encoder.a(..).b(ProductChangeConfig$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ProductChangeConfig$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.ProductChangeConfig$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class ProductChangeConfig$Companion {
    private ProductChangeConfig$Companion() {
        new Object();
        return;
    }

    public ProductChangeConfig$Companion(DefaultConstructorMarker p0) {
        new ProductChangeConfig$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ProductChangeConfig$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.PromoOfferConfig$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class PromoOfferConfig$$serializer {
    public static final PromoOfferConfig$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PromoOfferConfig$$serializer();
        INSTANCE = new PromoOfferConfig$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.PromoOfferConfig", new PromoOfferConfig$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("offer_id", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PromoOfferConfig$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public PromoOfferConfig deserialize(Decoder p0) {
        p0.getClass();
        PromoOfferConfig$$serializer.getDescriptor();
        p0.a(PromoOfferConfig$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_28;
        Decoder.a(..).u(PromoOfferConfig$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_26;
        if (if-nez(kp0.u(..))) goto L_22;
        Decoder.a(..).r(PromoOfferConfig$$serializer.getDescriptor(..), 0);
      L_22:
        l61.f(kp0.u(..));
        return 0;
      L_26:
      L_28:
        Decoder.a(..).b(PromoOfferConfig$$serializer.getDescriptor(..));
        new PromoOfferConfig(1, kp0.r(..), 0);
        return new PromoOfferConfig(..);
    }

    public Object deserialize(Decoder p0) {
        PromoOfferConfig$$serializer.deserialize(p0);
        return PromoOfferConfig$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PromoOfferConfig$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PromoOfferConfig p1) {
        p0.getClass();
        p1.getClass();
        PromoOfferConfig$$serializer.getDescriptor();
        p0.a(PromoOfferConfig$$serializer.getDescriptor(..));
        PromoOfferConfig.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PromoOfferConfig$$serializer.getDescriptor(..));
        Encoder.a(..).b(PromoOfferConfig$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PromoOfferConfig$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.PromoOfferConfig$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class PromoOfferConfig$Companion {
    private PromoOfferConfig$Companion() {
        new Object();
        return;
    }

    public PromoOfferConfig$Companion(DefaultConstructorMarker p0) {
        new PromoOfferConfig$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PromoOfferConfig$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateDeclaration$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateDeclaration$$serializer {
    public static final StateDeclaration$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new StateDeclaration$$serializer();
        INSTANCE = new StateDeclaration$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.common.StateDeclaration", new StateDeclaration$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("default", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private StateDeclaration$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public StateDeclaration deserialize(Decoder p0) {
        p0.getClass();
        StateDeclaration$$serializer.getDescriptor();
        p0.a(StateDeclaration$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(StateDeclaration$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).c0(StateDeclaration$$serializer.getDescriptor(..), 1, sw2.a, 0);
      L_2a:
        l61.f(sw2.a);
        return 0;
      L_2e:
        Decoder.a(..).c0(StateDeclaration$$serializer.getDescriptor(..), 0, ValueTypeSerializer.INSTANCE, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(StateDeclaration$$serializer.getDescriptor(..));
        new StateDeclaration(0, kp0.c0(..), kp0.c0(..), 0);
        return new StateDeclaration(..);
    }

    public Object deserialize(Decoder p0) {
        StateDeclaration$$serializer.deserialize(p0);
        return StateDeclaration$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return StateDeclaration$$serializer.descriptor;
    }

    public void serialize(Encoder p0, StateDeclaration p1) {
        p0.getClass();
        p1.getClass();
        StateDeclaration$$serializer.getDescriptor();
        p0.a(StateDeclaration$$serializer.getDescriptor(..));
        StateDeclaration.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), StateDeclaration$$serializer.getDescriptor(..));
        Encoder.a(..).b(StateDeclaration$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        StateDeclaration$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateDeclaration$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateDeclaration$Companion {
    private StateDeclaration$Companion() {
        new Object();
        return;
    }

    public StateDeclaration$Companion(DefaultConstructorMarker p0) {
        new StateDeclaration$Companion();
        return;
    }

    public final KSerializer serializer() {
        return StateDeclaration$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateDeclaration$ValueType
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateDeclaration$ValueType extends Enum {
    private static final StateDeclaration$ValueType[] $VALUES;
    public static final StateDeclaration$ValueType BOOLEAN;
    public static final StateDeclaration$ValueType$Companion Companion;
    public static final StateDeclaration$ValueType DOUBLE;
    public static final StateDeclaration$ValueType INTEGER;
    public static final StateDeclaration$ValueType STRING;
    public static final StateDeclaration$ValueType UNKNOWN;

    private static final StateDeclaration$ValueType[] $values() {
        return v0;
    }

    static <clinit>() {
        new StateDeclaration$ValueType("BOOLEAN", 0);
        BOOLEAN = new StateDeclaration$ValueType(..);
        new StateDeclaration$ValueType("INTEGER", 1);
        INTEGER = new StateDeclaration$ValueType(..);
        new StateDeclaration$ValueType("DOUBLE", 2);
        DOUBLE = new StateDeclaration$ValueType(..);
        new StateDeclaration$ValueType("STRING", 3);
        STRING = new StateDeclaration$ValueType(..);
        new StateDeclaration$ValueType("UNKNOWN", 4);
        UNKNOWN = new StateDeclaration$ValueType(..);
        StateDeclaration$ValueType.$values();
        $VALUES = StateDeclaration$ValueType.$values(..);
        new StateDeclaration$ValueType$Companion(0);
        Companion = new StateDeclaration$ValueType$Companion(..);
        return;
    }

    private StateDeclaration$ValueType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static StateDeclaration$ValueType valueOf(String p0) {
        Enum.valueOf(StateDeclaration$ValueType.class, p0);
        return Enum.valueOf(..);
    }

    public static StateDeclaration$ValueType[] values() {
        StateDeclaration$ValueType.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateDeclaration$ValueType$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateDeclaration$ValueType$Companion {
    private StateDeclaration$ValueType$Companion() {
        new Object();
        return;
    }

    public StateDeclaration$ValueType$Companion(DefaultConstructorMarker p0) {
        new StateDeclaration$ValueType$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ValueTypeSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateUpdate$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateUpdate$Companion {
    static final StateUpdate$Companion $$INSTANCE;

    static <clinit>() {
        new StateUpdate$Companion();
        $$INSTANCE = new StateUpdate$Companion(..);
        return;
    }

    private StateUpdate$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        return StateUpdateSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateUpdate$Set
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateUpdate$Set {
    private final String key;
    private final StateUpdateValue value;

    public StateUpdate$Set(String p0, StateUpdateValue p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        key = p0;
        value = p1;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(key, key);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(value, value);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getKey() {
        return key;
    }

    public final StateUpdateValue getValue() {
        return value;
    }

    public int hashCode() {
        key.hashCode();
        Object.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Set(key=");
        new StringBuilder(..).append(key);
        new StringBuilder(..).append(", value=");
        new StringBuilder(..).append(value);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateUpdate$Unsupported
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateUpdate$Unsupported {
    public static final StateUpdate$Unsupported INSTANCE;

    static <clinit>() {
        new StateUpdate$Unsupported();
        INSTANCE = new StateUpdate$Unsupported(..);
        return;
    }

    private StateUpdate$Unsupported() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateUpdateValue$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateUpdateValue$Companion {
    static final StateUpdateValue$Companion $$INSTANCE = null;
    public static final String PAYLOAD_REFERENCE_TOKEN = "$value";

    static <clinit>() {
        new StateUpdateValue$Companion();
        $$INSTANCE = new StateUpdateValue$Companion(..);
        return;
    }

    private StateUpdateValue$Companion() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateUpdateValue$Literal
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateUpdateValue$Literal {
    private final d value;

    public StateUpdateValue$Literal(d p0) {
        p0.getClass();
        new Object();
        value = p0;
        return;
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
        return 1;
    }

    public final d getValue() {
        return value;
    }

    public int hashCode() {
        Object.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Literal(value=");
        new StringBuilder(..).append(value);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.StateUpdateValue$PayloadReference
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class StateUpdateValue$PayloadReference {
    public static final StateUpdateValue$PayloadReference INSTANCE;

    static <clinit>() {
        new StateUpdateValue$PayloadReference();
        INSTANCE = new StateUpdateValue$PayloadReference(..);
        return;
    }

    private StateUpdateValue$PayloadReference() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.VariableLocalizationKey$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

public final class VariableLocalizationKey$Companion {
    private VariableLocalizationKey$Companion() {
        new Object();
        return;
    }

    public VariableLocalizationKey$Companion(DefaultConstructorMarker p0) {
        new VariableLocalizationKey$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        VariableLocalizationKey.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        VariableLocalizationKey$Companion.get$cachedSerializer();
        return VariableLocalizationKey$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.VariableLocalizationKey$Companion$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class VariableLocalizationKey$Companion$1 extends Lambda {
    public static final VariableLocalizationKey$Companion$1 INSTANCE;

    static <clinit>() {
        new VariableLocalizationKey$Companion$1();
        INSTANCE = new VariableLocalizationKey$Companion$1(..);
        return;
    }

    public VariableLocalizationKey$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VariableLocalizationKey$Companion$1.invoke();
        return VariableLocalizationKey$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        VariableLocalizationKey.values();
        db7.s("com.revenuecat.purchases.paywalls.components.common.VariableLocalizationKey", VariableLocalizationKey.values(..), v1, v2);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.VariableLocalizationKeyMapSerializer$deserialize$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common;

final class VariableLocalizationKeyMapSerializer$deserialize$1 extends Lambda {
    public static final VariableLocalizationKeyMapSerializer$deserialize$1 INSTANCE;

    static <clinit>() {
        new VariableLocalizationKeyMapSerializer$deserialize$1();
        INSTANCE = new VariableLocalizationKeyMapSerializer$deserialize$1(..);
        return;
    }

    public VariableLocalizationKeyMapSerializer$deserialize$1() {
        new Lambda(1);
        return;
    }

    public final VariableLocalizationKey invoke(Map$Entry p0) {
        p0.getClass();
        p0.getKey();
        Map$Entry.getKey(..).toUpperCase(Locale.ROOT);
        String.toUpperCase(..).getClass();
        VariableLocalizationKey.valueOf(String.toUpperCase(..));
        return VariableLocalizationKey.valueOf(..);
        return 0;
    }

    public Object invoke(Object p0) {
        VariableLocalizationKeyMapSerializer$deserialize$1.invoke(p0);
        return VariableLocalizationKeyMapSerializer$deserialize$1.invoke(..);
    }

}

