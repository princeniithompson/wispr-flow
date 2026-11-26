// Package bundle: com.revenuecat.purchases.paywalls.components.properties (143 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Badge
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Badge {
    public static final Badge$Companion Companion;
    private final TwoDimensionalAlignment alignment;
    private final StackComponent stack;
    private final Badge$Style style;

    static <clinit>() {
        new Badge$Companion(0);
        Companion = new Badge$Companion(..);
        return;
    }

    public Badge(int p0, StackComponent p1, Badge$Style p2, TwoDimensionalAlignment p3, ih5 p4) {
        if (if-ne(7, p4)) goto L_f;
        new Object();
        stack = p1;
        style = p2;
        alignment = p3;
        return;
      L_f:
        Badge$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 7, Badge$$serializer.getDescriptor(..));
        throw 0;
    }

    public Badge(StackComponent p0, Badge$Style p1, TwoDimensionalAlignment p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        stack = p0;
        style = p1;
        alignment = p2;
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(Badge p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, StackComponent$$serializer.INSTANCE, stack);
        p1.V(p2, 1, BadgeStyleSerializer.INSTANCE, style);
        p1.V(p2, 2, TwoDimensionalAlignmentDeserializer.INSTANCE, alignment);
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
        if (if-eq(style, style)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(alignment, alignment)) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final TwoDimensionalAlignment getAlignment() {
        return alignment;
    }

    public final StackComponent getStack() {
        return stack;
    }

    public final Badge$Style getStyle() {
        return style;
    }

    public int hashCode() {
        stack.hashCode();
        style.hashCode();
        alignment.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Badge(stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(", style=");
        new StringBuilder(..).append(style);
        new StringBuilder(..).append(", alignment=");
        new StringBuilder(..).append(alignment);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.BadgeStyleSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class BadgeStyleSerializer extends EnumDeserializerWithDefault {
    public static final BadgeStyleSerializer INSTANCE;

    static <clinit>() {
        new BadgeStyleSerializer();
        INSTANCE = new BadgeStyleSerializer(..);
        return;
    }

    private BadgeStyleSerializer() {
        new EnumDeserializerWithDefault(Badge$Style.Overlay, BadgeStyleSerializer$1.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Border
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Border {
    public static final Border$Companion Companion;
    private final ColorScheme color;
    private final double width;

    static <clinit>() {
        new Border$Companion(0);
        Companion = new Border$Companion(..);
        return;
    }

    public Border(int p0, ColorScheme p1, double p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        color = p1;
        width = p2;
        return;
      L_d:
        Border$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 3, Border$$serializer.getDescriptor(..));
        throw 0;
    }

    public Border(ColorScheme p0, double p1) {
        p0.getClass();
        new Object();
        color = p0;
        width = p1;
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(Border p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ColorScheme$$serializer.INSTANCE, color);
        p1.d0(p2, 1, width, 0);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Double.compare(width, v4, width, p0);
        if (if-eqz(Double.compare(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final ColorScheme getColor() {
        return color;
    }

    public final double getWidth() {
        return width;
    }

    public int hashCode() {
        color.hashCode();
        Double.hashCode(width, v2);
        return Double.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Border(color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(", width=");
        new StringBuilder(..).append(width, v2);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public abstract class ColorInfo {
    public static final ColorInfo$Companion Companion;

    static <clinit>() {
        Companion = ColorInfo$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorScheme
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorScheme {
    private static final KSerializer[] $childSerializers;
    public static final ColorScheme$Companion Companion;
    private final ColorInfo dark;
    private final ColorInfo light;

    static <clinit>() {
        new ColorScheme$Companion(0);
        Companion = new ColorScheme$Companion(..);
        f35.a.getOrCreateKotlinClass(ColorInfo.class);
        f35.a.getOrCreateKotlinClass(ColorInfo$Alias.class);
        f35.a.getOrCreateKotlinClass(ColorInfo$Gradient$Linear.class);
        f35.a.getOrCreateKotlinClass(ColorInfo$Gradient$Radial.class);
        f35.a.getOrCreateKotlinClass(ColorInfo$Hex.class);
        new ke5("com.revenuecat.purchases.paywalls.components.properties.ColorInfo", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..));
        f35.a.getOrCreateKotlinClass(ColorInfo.class);
        f35.a.getOrCreateKotlinClass(ColorInfo$Alias.class);
        f35.a.getOrCreateKotlinClass(ColorInfo$Gradient$Linear.class);
        f35.a.getOrCreateKotlinClass(ColorInfo$Gradient$Radial.class);
        f35.a.getOrCreateKotlinClass(ColorInfo$Hex.class);
        new ke5("com.revenuecat.purchases.paywalls.components.properties.ColorInfo", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..));
        $childSerializers = g35.getOrCreateKotlinClass(..);
        return;
    }

    public ColorScheme(int p0, ColorInfo p1, ColorInfo p2, ih5 p3) {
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
        ColorScheme$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 1, ColorScheme$$serializer.getDescriptor(..));
        throw 0;
    }

    public ColorScheme(ColorInfo p0, ColorInfo p1) {
        p0.getClass();
        new Object();
        light = p0;
        dark = p1;
        return;
    }

    public ColorScheme(ColorInfo p0, ColorInfo p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new ColorScheme(p0, 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ColorScheme.$childSerializers;
    }

    public static final void write$Self$purchases_defaultsRelease(ColorScheme p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, v2, light);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_13;
      L_13:
        if (if-eqz(dark)) goto L_21;
      L_17:
        p1.A(p2, 1, ColorScheme.$childSerializers, dark);
      L_21:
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

    public final ColorInfo getDark() {
        return dark;
    }

    public final ColorInfo getLight() {
        return light;
    }

    public int hashCode() {
        light.hashCode();
        if (if-nez(dark)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ColorScheme(light=");
        new StringBuilder(..).append(light);
        new StringBuilder(..).append(", dark=");
        new StringBuilder(..).append(dark);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.CornerRadiuses
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public abstract class CornerRadiuses {
    public static final CornerRadiuses$Companion Companion;

    static <clinit>() {
        Companion = CornerRadiuses$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.CornerRadiusesSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class CornerRadiusesSerializer {
    public static final CornerRadiusesSerializer INSTANCE;
    private static final SerialDescriptor descriptor;
    private static final KSerializer serializer;

    static <clinit>() {
        new CornerRadiusesSerializer();
        INSTANCE = new CornerRadiusesSerializer(..);
        CornerRadiuses$Dp.Companion.serializer();
        serializer = CornerRadiuses$Dp$Companion.serializer(..);
        kh5.getDescriptor();
        descriptor = kh5.getDescriptor(..);
        return;
    }

    private CornerRadiusesSerializer() {
        new Object();
        return;
    }

    public CornerRadiuses deserialize(Decoder p0) {
        p0.getClass();
        p0.v(CornerRadiusesSerializer.serializer);
        return Decoder.v(..);
    }

    public Object deserialize(Decoder p0) {
        CornerRadiusesSerializer.deserialize(p0);
        return CornerRadiusesSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CornerRadiusesSerializer.descriptor;
    }

    public void serialize(Encoder p0, CornerRadiuses p1) {
        p0.getClass();
        p1.getClass();
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CornerRadiusesSerializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Dimension
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public abstract class Dimension {
    public static final Dimension$Companion Companion;

    static <clinit>() {
        Companion = Dimension$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FitMode
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FitMode extends Enum {
    private static final FitMode[] $VALUES;
    public static final FitMode$Companion Companion;
    public static final FitMode FILL;
    public static final FitMode FIT;

    private static final FitMode[] $values() {
        return v0;
    }

    static <clinit>() {
        new FitMode("FIT", 0);
        FIT = new FitMode(..);
        new FitMode("FILL", 1);
        FILL = new FitMode(..);
        FitMode.$values();
        $VALUES = FitMode.$values(..);
        new FitMode$Companion(0);
        Companion = new FitMode$Companion(..);
        return;
    }

    private FitMode(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static FitMode valueOf(String p0) {
        Enum.valueOf(FitMode.class, p0);
        return Enum.valueOf(..);
    }

    public static FitMode[] values() {
        FitMode.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FitModeDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FitModeDeserializer extends EnumDeserializerWithDefault {
    public static final FitModeDeserializer INSTANCE;

    static <clinit>() {
        new FitModeDeserializer();
        INSTANCE = new FitModeDeserializer(..);
        return;
    }

    private FitModeDeserializer() {
        new EnumDeserializerWithDefault(FitMode.FIT, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FlexDistribution
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FlexDistribution extends Enum {
    private static final FlexDistribution[] $VALUES;
    public static final FlexDistribution CENTER;
    public static final FlexDistribution$Companion Companion;
    public static final FlexDistribution END;
    public static final FlexDistribution SPACE_AROUND;
    public static final FlexDistribution SPACE_BETWEEN;
    public static final FlexDistribution SPACE_EVENLY;
    public static final FlexDistribution START;

    private static final FlexDistribution[] $values() {
        return v0;
    }

    static <clinit>() {
        new FlexDistribution("START", 0);
        START = new FlexDistribution(..);
        new FlexDistribution("END", 1);
        END = new FlexDistribution(..);
        new FlexDistribution("CENTER", 2);
        CENTER = new FlexDistribution(..);
        new FlexDistribution("SPACE_BETWEEN", 3);
        SPACE_BETWEEN = new FlexDistribution(..);
        new FlexDistribution("SPACE_AROUND", 4);
        SPACE_AROUND = new FlexDistribution(..);
        new FlexDistribution("SPACE_EVENLY", 5);
        SPACE_EVENLY = new FlexDistribution(..);
        FlexDistribution.$values();
        $VALUES = FlexDistribution.$values(..);
        new FlexDistribution$Companion(0);
        Companion = new FlexDistribution$Companion(..);
        return;
    }

    private FlexDistribution(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static FlexDistribution valueOf(String p0) {
        Enum.valueOf(FlexDistribution.class, p0);
        return Enum.valueOf(..);
    }

    public static FlexDistribution[] values() {
        FlexDistribution.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FlexDistributionDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FlexDistributionDeserializer extends EnumDeserializerWithDefault {
    public static final FlexDistributionDeserializer INSTANCE;

    static <clinit>() {
        new FlexDistributionDeserializer();
        INSTANCE = new FlexDistributionDeserializer(..);
        return;
    }

    private FlexDistributionDeserializer() {
        new EnumDeserializerWithDefault(FlexDistribution.START, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FontSize
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FontSize extends Enum {
    private static final FontSize[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final FontSize BODY_L;
    public static final FontSize BODY_M;
    public static final FontSize BODY_S;
    public static final FontSize BODY_XL;
    public static final FontSize$Companion Companion;
    public static final FontSize HEADING_L;
    public static final FontSize HEADING_M;
    public static final FontSize HEADING_S;
    public static final FontSize HEADING_XL;
    public static final FontSize HEADING_XS;
    public static final FontSize HEADING_XXL;

    private static final FontSize[] $values() {
        return v0;
    }

    static <clinit>() {
        new FontSize("HEADING_XXL", 0);
        HEADING_XXL = new FontSize(..);
        new FontSize("HEADING_XL", 1);
        HEADING_XL = new FontSize(..);
        new FontSize("HEADING_L", 2);
        HEADING_L = new FontSize(..);
        new FontSize("HEADING_M", 3);
        HEADING_M = new FontSize(..);
        new FontSize("HEADING_S", 4);
        HEADING_S = new FontSize(..);
        new FontSize("HEADING_XS", 5);
        HEADING_XS = new FontSize(..);
        new FontSize("BODY_XL", 6);
        BODY_XL = new FontSize(..);
        new FontSize("BODY_L", 7);
        BODY_L = new FontSize(..);
        new FontSize("BODY_M", 8);
        BODY_M = new FontSize(..);
        new FontSize("BODY_S", 9);
        BODY_S = new FontSize(..);
        FontSize.$values();
        $VALUES = FontSize.$values(..);
        new FontSize$Companion(0);
        Companion = new FontSize$Companion(..);
        a.a(LazyThreadSafetyMode.e, FontSize$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private FontSize(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return FontSize.$cachedSerializer$delegate;
    }

    public static FontSize valueOf(String p0) {
        Enum.valueOf(FontSize.class, p0);
        return Enum.valueOf(..);
    }

    public static FontSize[] values() {
        FontSize.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FontStyle
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FontStyle extends Enum {
    private static final FontStyle[] $VALUES;
    public static final FontStyle$Companion Companion;
    public static final FontStyle ITALIC;
    public static final FontStyle NORMAL;

    private static final FontStyle[] $values() {
        return v0;
    }

    static <clinit>() {
        new FontStyle("NORMAL", 0);
        NORMAL = new FontStyle(..);
        new FontStyle("ITALIC", 1);
        ITALIC = new FontStyle(..);
        FontStyle.$values();
        $VALUES = FontStyle.$values(..);
        new FontStyle$Companion(0);
        Companion = new FontStyle$Companion(..);
        return;
    }

    private FontStyle(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static FontStyle valueOf(String p0) {
        Enum.valueOf(FontStyle.class, p0);
        return Enum.valueOf(..);
    }

    public static FontStyle[] values() {
        FontStyle.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FontStyleDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FontStyleDeserializer extends EnumDeserializerWithDefault {
    public static final FontStyleDeserializer INSTANCE;

    static <clinit>() {
        new FontStyleDeserializer();
        INSTANCE = new FontStyleDeserializer(..);
        return;
    }

    private FontStyleDeserializer() {
        new EnumDeserializerWithDefault(FontStyle.NORMAL, FontStyleDeserializer$1.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FontWeight
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FontWeight extends Enum {
    private static final FontWeight[] $VALUES;
    public static final FontWeight BLACK;
    public static final FontWeight BOLD;
    public static final FontWeight$Companion Companion;
    public static final FontWeight EXTRA_BOLD;
    public static final FontWeight EXTRA_LIGHT;
    public static final FontWeight LIGHT;
    public static final FontWeight MEDIUM;
    public static final FontWeight REGULAR;
    public static final FontWeight SEMI_BOLD;
    public static final FontWeight THIN;

    private static final FontWeight[] $values() {
        return v0;
    }

    static <clinit>() {
        new FontWeight("EXTRA_LIGHT", 0);
        EXTRA_LIGHT = new FontWeight(..);
        new FontWeight("THIN", 1);
        THIN = new FontWeight(..);
        new FontWeight("LIGHT", 2);
        LIGHT = new FontWeight(..);
        new FontWeight("REGULAR", 3);
        REGULAR = new FontWeight(..);
        new FontWeight("MEDIUM", 4);
        MEDIUM = new FontWeight(..);
        new FontWeight("SEMI_BOLD", 5);
        SEMI_BOLD = new FontWeight(..);
        new FontWeight("BOLD", 6);
        BOLD = new FontWeight(..);
        new FontWeight("EXTRA_BOLD", 7);
        EXTRA_BOLD = new FontWeight(..);
        new FontWeight("BLACK", 8);
        BLACK = new FontWeight(..);
        FontWeight.$values();
        $VALUES = FontWeight.$values(..);
        new FontWeight$Companion(0);
        Companion = new FontWeight$Companion(..);
        return;
    }

    private FontWeight(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static FontWeight valueOf(String p0) {
        Enum.valueOf(FontWeight.class, p0);
        return Enum.valueOf(..);
    }

    public static FontWeight[] values() {
        FontWeight.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FontWeightDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FontWeightDeserializer extends EnumDeserializerWithDefault {
    public static final FontWeightDeserializer INSTANCE;

    static <clinit>() {
        new FontWeightDeserializer();
        INSTANCE = new FontWeightDeserializer(..);
        return;
    }

    private FontWeightDeserializer() {
        new EnumDeserializerWithDefault(FontWeight.REGULAR, FontWeightDeserializer$1.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.HorizontalAlignment
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class HorizontalAlignment extends Enum {
    private static final HorizontalAlignment[] $VALUES;
    public static final HorizontalAlignment CENTER;
    public static final HorizontalAlignment$Companion Companion;
    public static final HorizontalAlignment LEADING;
    public static final HorizontalAlignment TRAILING;

    private static final HorizontalAlignment[] $values() {
        return v0;
    }

    static <clinit>() {
        new HorizontalAlignment("LEADING", 0);
        LEADING = new HorizontalAlignment(..);
        new HorizontalAlignment("CENTER", 1);
        CENTER = new HorizontalAlignment(..);
        new HorizontalAlignment("TRAILING", 2);
        TRAILING = new HorizontalAlignment(..);
        HorizontalAlignment.$values();
        $VALUES = HorizontalAlignment.$values(..);
        new HorizontalAlignment$Companion(0);
        Companion = new HorizontalAlignment$Companion(..);
        return;
    }

    private HorizontalAlignment(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static HorizontalAlignment valueOf(String p0) {
        Enum.valueOf(HorizontalAlignment.class, p0);
        return Enum.valueOf(..);
    }

    public static HorizontalAlignment[] values() {
        HorizontalAlignment.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.HorizontalAlignmentDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class HorizontalAlignmentDeserializer extends EnumDeserializerWithDefault {
    public static final HorizontalAlignmentDeserializer INSTANCE;

    static <clinit>() {
        new HorizontalAlignmentDeserializer();
        INSTANCE = new HorizontalAlignmentDeserializer(..);
        return;
    }

    private HorizontalAlignmentDeserializer() {
        new EnumDeserializerWithDefault(HorizontalAlignment.LEADING, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ImageUrls
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ImageUrls {
    public static final ImageUrls$Companion Companion;
    private final int height;
    private final URL original;
    private final URL webp;
    private final URL webpLowRes;
    private final int width;

    static <clinit>() {
        new ImageUrls$Companion(0);
        Companion = new ImageUrls$Companion(..);
        return;
    }

    private ImageUrls(int p0, URL p1, URL p2, URL p3, uh6 p4, uh6 p5, ih5 p6) {
        if (if-ne(31, p6)) goto L_18;
        new Object();
        original = p1;
        webp = p2;
        webpLowRes = p3;
        width = d;
        height = d;
        return;
      L_18:
        ImageUrls$$serializer.INSTANCE.getDescriptor();
        de4.H(d, 31, ImageUrls$$serializer.getDescriptor(..));
        throw 0;
    }

    public ImageUrls(int p0, URL p1, URL p2, URL p3, uh6 p4, uh6 p5, ih5 p6, DefaultConstructorMarker p7) {
        new ImageUrls(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    private ImageUrls(URL p0, URL p1, URL p2, int p3, int p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        original = p0;
        webp = p1;
        webpLowRes = p2;
        width = p3;
        height = p4;
        return;
    }

    public ImageUrls(URL p0, URL p1, URL p2, int p3, int p4, DefaultConstructorMarker p5) {
        new ImageUrls(p0, p1, p2, p3, p4);
        return;
    }

    public static void getOriginal$annotations() {
        return;
    }

    public static void getWebp$annotations() {
        return;
    }

    public static void getWebpLowRes$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ImageUrls p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, URLSerializer.INSTANCE, original);
        p1.V(p2, 1, URLSerializer.INSTANCE, webp);
        p1.V(p2, 2, URLSerializer.INSTANCE, webpLowRes);
        uh6.b(width);
        p1.V(p2, 3, yh6.a, uh6.b(..));
        uh6.b(height);
        p1.V(p2, 4, yh6.a, uh6.b(..));
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(original, original);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(webp, webp);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(webpLowRes, webpLowRes);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(width, width)) goto L_34;
        return 0;
      L_34:
        if (if-eq(height, height)) goto L_3b;
        return 0;
      L_3b:
        return 1;
    }

    public final int getHeight-pVg5ArA() {
        return height;
    }

    public final URL getOriginal() {
        return original;
    }

    public final URL getWebp() {
        return webp;
    }

    public final URL getWebpLowRes() {
        return webpLowRes;
    }

    public final int getWidth-pVg5ArA() {
        return width;
    }

    public int hashCode() {
        original.hashCode();
        webp.hashCode();
        webpLowRes.hashCode();
        return URL.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ImageUrls(original=");
        new StringBuilder(..).append(original);
        new StringBuilder(..).append(", webp=");
        new StringBuilder(..).append(webp);
        new StringBuilder(..).append(", webpLowRes=");
        new StringBuilder(..).append(webpLowRes);
        new StringBuilder(..).append(", width=");
        uh6.c(width);
        new StringBuilder(..).append(uh6.c(..));
        new StringBuilder(..).append(", height=");
        uh6.c(height);
        new StringBuilder(..).append(uh6.c(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShape
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public abstract class MaskShape {
    public static final MaskShape$Companion Companion;

    static <clinit>() {
        Companion = MaskShape$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShapeDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class MaskShapeDeserializer extends SealedDeserializerWithDefault {
    public static final MaskShapeDeserializer INSTANCE;

    static <clinit>() {
        new MaskShapeDeserializer();
        INSTANCE = new MaskShapeDeserializer(..);
        return;
    }

    private MaskShapeDeserializer() {
        new Pair("rectangle", MaskShapeDeserializer$1.INSTANCE);
        new Pair("concave", MaskShapeDeserializer$2.INSTANCE);
        new Pair("convex", MaskShapeDeserializer$3.INSTANCE);
        new Pair("circle", MaskShapeDeserializer$4.INSTANCE);
        c.f(Pair.<init>(..));
        new SealedDeserializerWithDefault("MaskShape", c.f(..), MaskShapeDeserializer$5.INSTANCE, 0, 8, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Padding
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Padding {
    public static final Padding$Companion Companion;
    private static final Padding default;
    private static final Padding zero;
    private final double bottom;
    private final double leading;
    private final double top;
    private final double trailing;

    static <clinit>() {
        new Padding$Companion(0);
        Companion = new Padding$Companion(..);
        new Padding(0L, v4, 0L, v6, 0L, v8, 0L, v10);
        zero = new Padding(..);
        new Padding(Color(0x40240000), 0L, Color(0x40240000), 0L, Color(0x40340000), 0L, Color(0x40340000), v11);
        default = new Padding(..);
        return;
    }

    public Padding() {
        new Padding(0L, v2, 0L, v4, 0L, v6, 0L, v8, 15, 0);
        return;
    }

    public Padding(double p0, double p1, double p2, double p3) {
        new Object();
        top = p0;
        bottom = p1;
        leading = p2;
        trailing = p3;
        return;
    }

    public Padding(double p0, double p1, double p2, double p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_7;
      L_7:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p5)) goto L_11;
      L_11:
        if (if-eqz(p4)) goto L_16;
      L_16:
        new Padding(0L, v4, 0L, v6, 0L, v8, 0L, v10);
        return;
    }

    public Padding(int p0, double p1, double p2, double p3, double p4, ih5 p5) {
        new Object();
        if (if-nez(p5)) goto L_c;
        top = 0L;
      L_c:
        top = p1;
      L_e:
        if (if-nez(p1)) goto L_15;
        bottom = 0L;
      L_15:
        bottom = p2;
      L_17:
        if (if-nez(p1)) goto L_1e;
        leading = 0L;
      L_1e:
        leading = p3;
      L_20:
        if (if-nez(p0)) goto L_27;
        trailing = 0L;
        return;
      L_27:
        trailing = p4;
        return;
    }

    public static final Padding access$getDefault$cp() {
        return Padding.default;
    }

    public static final Padding access$getZero$cp() {
        return Padding.zero;
    }

    public static final void write$Self$purchases_defaultsRelease(Padding p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9;
      L_9:
        Double.compare(top, v4, 0L, v2);
        if (if-eqz(Double.compare(..))) goto L_17;
      L_11:
        p1.d0(p2, 0, top, v4);
      L_17:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1e;
      L_1e:
        Double.compare(bottom, v4, 0L, v2);
        if (if-eqz(Double.compare(..))) goto L_2c;
      L_26:
        p1.d0(p2, 1, bottom, v4);
      L_2c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_33;
      L_33:
        Double.compare(leading, v4, 0L, v2);
        if (if-eqz(Double.compare(..))) goto L_41;
      L_3b:
        p1.d0(p2, 2, leading, v4);
      L_41:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_48;
      L_48:
        Double.compare(trailing, v4, 0L, v2);
        if (if-eqz(Double.compare(..))) goto L_56;
      L_50:
        p1.d0(p2, 3, trailing, 0L);
      L_56:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Double.compare(top, v4, top, v6);
        if (if-eqz(Double.compare(..))) goto L_17;
        return 0;
      L_17:
        Double.compare(bottom, v4, bottom, v6);
        if (if-eqz(Double.compare(..))) goto L_22;
        return 0;
      L_22:
        Double.compare(leading, v4, leading, v6);
        if (if-eqz(Double.compare(..))) goto L_2d;
        return 0;
      L_2d:
        Double.compare(trailing, v4, trailing, p0);
        if (if-eqz(Double.compare(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final double getBottom() {
        return bottom;
    }

    public final double getLeading() {
        return leading;
    }

    public final double getTop() {
        return top;
    }

    public final double getTrailing() {
        return trailing;
    }

    public int hashCode() {
        Double.hashCode(top, v1);
        Double.hashCode(bottom, v2);
        Double.hashCode(leading, v3);
        Double.hashCode(trailing, leading);
        return Double.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Padding(top=");
        new StringBuilder(..).append(top, v2);
        new StringBuilder(..).append(", bottom=");
        new StringBuilder(..).append(bottom, v2);
        new StringBuilder(..).append(", leading=");
        new StringBuilder(..).append(leading, v2);
        new StringBuilder(..).append(", trailing=");
        new StringBuilder(..).append(trailing, v2);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.RgbaStringArgbColorIntDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class RgbaStringArgbColorIntDeserializer {
    public static final RgbaStringArgbColorIntDeserializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new RgbaStringArgbColorIntDeserializer();
        INSTANCE = new RgbaStringArgbColorIntDeserializer(..);
        np3.G0(op2.a);
        descriptor = cq2.b;
        return;
    }

    private RgbaStringArgbColorIntDeserializer() {
        new Object();
        return;
    }

    public Integer deserialize(Decoder p0) {
        p0.getClass();
        p0.S();
        ColorUtilsKt.parseRGBAColor(Decoder.S(..));
        Integer.valueOf(ColorUtilsKt.parseRGBAColor(..));
        return Integer.valueOf(..);
    }

    public Object deserialize(Decoder p0) {
        RgbaStringArgbColorIntDeserializer.deserialize(p0);
        return RgbaStringArgbColorIntDeserializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return RgbaStringArgbColorIntDeserializer.descriptor;
    }

    public void serialize(Encoder p0, int p1) {
        p0.getClass();
        new IllegalStateException("Serialization is not implemented as it is not (yet) needed.");
        throw new IllegalStateException(..);
    }

    public void serialize(Encoder p0, Object p1) {
        p1.intValue();
        RgbaStringArgbColorIntDeserializer.serialize(p0, Number.intValue(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Shadow
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Shadow {
    public static final Shadow$Companion Companion;
    private final ColorScheme color;
    private final double radius;
    private final double x;
    private final double y;

    static <clinit>() {
        new Shadow$Companion(0);
        Companion = new Shadow$Companion(..);
        return;
    }

    public Shadow(int p0, ColorScheme p1, double p2, double p3, double p4, ih5 p5) {
        if (if-ne(15, p5)) goto L_12;
        new Object();
        color = p1;
        radius = p2;
        x = p3;
        y = p4;
        return;
      L_12:
        Shadow$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 15, Shadow$$serializer.getDescriptor(..));
        throw 0;
    }

    public Shadow(ColorScheme p0, double p1, double p2, double p3) {
        p0.getClass();
        new Object();
        color = p0;
        radius = p1;
        x = p2;
        y = p3;
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(Shadow p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ColorScheme$$serializer.INSTANCE, color);
        p1.d0(p2, 1, radius, 0);
        p1.d0(p2, 2, x, 0);
        p1.d0(p2, 3, y, 0);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Double.compare(radius, v4, radius, v6);
        if (if-eqz(Double.compare(..))) goto L_22;
        return 0;
      L_22:
        Double.compare(x, v4, x, v6);
        if (if-eqz(Double.compare(..))) goto L_2d;
        return 0;
      L_2d:
        Double.compare(y, v4, y, p0);
        if (if-eqz(Double.compare(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final ColorScheme getColor() {
        return color;
    }

    public final double getRadius() {
        return radius;
    }

    public final double getX() {
        return x;
    }

    public final double getY() {
        return y;
    }

    public int hashCode() {
        color.hashCode();
        Double.hashCode(radius, v2);
        Double.hashCode(x, v3);
        Double.hashCode(y, x);
        return Double.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Shadow(color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(", radius=");
        new StringBuilder(..).append(radius, v2);
        new StringBuilder(..).append(", x=");
        new StringBuilder(..).append(x, v2);
        new StringBuilder(..).append(", y=");
        new StringBuilder(..).append(y, v2);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Shape
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public abstract class Shape {
    public static final Shape$Companion Companion;

    static <clinit>() {
        Companion = Shape$Companion.$$INSTANCE;
        return;
    }

    public static CornerRadiuses access$getCornerRadiuses$jd(Shape p0) {
        p0.getCornerRadiuses();
        return Shape.getCornerRadiuses(..);
    }

    public CornerRadiuses getCornerRadiuses() {
        if (if-eqz(v0)) goto L_13;
        Shape$Rectangle.getCorners();
        if (if-nez(Shape$Rectangle.getCorners(..))) goto L_12;
        CornerRadiuses$Dp.Companion.getZero();
      L_12:
        return CornerRadiuses$Dp$Companion.getZero(..);
      L_13:
        Shape$Companion.access$getPillCornerRadiuses$p();
        return Shape$Companion.access$getPillCornerRadiuses$p(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ShapeDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ShapeDeserializer extends SealedDeserializerWithDefault {
    public static final ShapeDeserializer INSTANCE;

    static <clinit>() {
        new ShapeDeserializer();
        INSTANCE = new ShapeDeserializer(..);
        return;
    }

    private ShapeDeserializer() {
        new Pair("rectangle", ShapeDeserializer$1.INSTANCE);
        new Pair("pill", ShapeDeserializer$2.INSTANCE);
        c.f(Pair.<init>(..));
        new SealedDeserializerWithDefault("Shape", c.f(..), ShapeDeserializer$3.INSTANCE, 0, 8, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Size
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Size {
    public static final Size$Companion Companion;
    private final SizeConstraint height;
    private final SizeConstraint width;

    static <clinit>() {
        new Size$Companion(0);
        Companion = new Size$Companion(..);
        return;
    }

    public Size(int p0, SizeConstraint p1, SizeConstraint p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        width = p1;
        height = p2;
        return;
      L_d:
        Size$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 3, Size$$serializer.getDescriptor(..));
        throw 0;
    }

    public Size(SizeConstraint p0, SizeConstraint p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        width = p0;
        height = p1;
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(Size p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, SizeConstraintDeserializer.INSTANCE, width);
        p1.V(p2, 1, SizeConstraintDeserializer.INSTANCE, height);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(width, width);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(height, height);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final SizeConstraint getHeight() {
        return height;
    }

    public final SizeConstraint getWidth() {
        return width;
    }

    public int hashCode() {
        width.hashCode();
        height.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Size(width=");
        new StringBuilder(..).append(width);
        new StringBuilder(..).append(", height=");
        new StringBuilder(..).append(height);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraint
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public abstract class SizeConstraint {
    public static final SizeConstraint$Companion Companion;

    static <clinit>() {
        Companion = SizeConstraint$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraintDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class SizeConstraintDeserializer extends SealedDeserializerWithDefault {
    public static final SizeConstraintDeserializer INSTANCE;

    static <clinit>() {
        new SizeConstraintDeserializer();
        INSTANCE = new SizeConstraintDeserializer(..);
        return;
    }

    private SizeConstraintDeserializer() {
        new Pair("fit", SizeConstraintDeserializer$1.INSTANCE);
        new Pair("fill", SizeConstraintDeserializer$2.INSTANCE);
        new Pair("fixed", SizeConstraintDeserializer$3.INSTANCE);
        c.f(Pair.<init>(..));
        new SealedDeserializerWithDefault("SizeConstraint", c.f(..), SizeConstraintDeserializer$4.INSTANCE, 0, 8, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ThemeImageUrls
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ThemeImageUrls {
    public static final ThemeImageUrls$Companion Companion;
    private final ImageUrls dark;
    private final ImageUrls light;

    static <clinit>() {
        new ThemeImageUrls$Companion(0);
        Companion = new ThemeImageUrls$Companion(..);
        return;
    }

    public ThemeImageUrls(int p0, ImageUrls p1, ImageUrls p2, ih5 p3) {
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
        ThemeImageUrls$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 1, ThemeImageUrls$$serializer.getDescriptor(..));
        throw 0;
    }

    public ThemeImageUrls(ImageUrls p0, ImageUrls p1) {
        p0.getClass();
        new Object();
        light = p0;
        dark = p1;
        return;
    }

    public ThemeImageUrls(ImageUrls p0, ImageUrls p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new ThemeImageUrls(p0, 0);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ThemeImageUrls p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ImageUrls$$serializer.INSTANCE, light);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f;
      L_f:
        if (if-eqz(dark)) goto L_19;
      L_13:
        p1.A(p2, 1, ImageUrls$$serializer.INSTANCE, dark);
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

    public final ImageUrls getDark() {
        return dark;
    }

    public final ImageUrls getLight() {
        return light;
    }

    public int hashCode() {
        light.hashCode();
        if (if-nez(dark)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return ImageUrls.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ThemeImageUrls(light=");
        new StringBuilder(..).append(light);
        new StringBuilder(..).append(", dark=");
        new StringBuilder(..).append(dark);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ThemeVideoUrls
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ThemeVideoUrls {
    public static final ThemeVideoUrls$Companion Companion;
    private final VideoUrls dark;
    private final VideoUrls light;

    static <clinit>() {
        new ThemeVideoUrls$Companion(0);
        Companion = new ThemeVideoUrls$Companion(..);
        return;
    }

    public ThemeVideoUrls(int p0, VideoUrls p1, VideoUrls p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        light = p1;
        dark = p2;
        return;
      L_d:
        ThemeVideoUrls$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 3, ThemeVideoUrls$$serializer.getDescriptor(..));
        throw 0;
    }

    public ThemeVideoUrls(VideoUrls p0, VideoUrls p1) {
        p0.getClass();
        new Object();
        light = p0;
        dark = p1;
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ThemeVideoUrls p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, VideoUrls$$serializer.INSTANCE, light);
        p1.A(p2, 1, VideoUrls$$serializer.INSTANCE, dark);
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

    public final VideoUrls getDark() {
        return dark;
    }

    public final VideoUrls getLight() {
        return light;
    }

    public int hashCode() {
        light.hashCode();
        if (if-nez(dark)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return VideoUrls.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ThemeVideoUrls(light=");
        new StringBuilder(..).append(light);
        new StringBuilder(..).append(", dark=");
        new StringBuilder(..).append(dark);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.TwoDimensionalAlignment
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class TwoDimensionalAlignment extends Enum {
    private static final TwoDimensionalAlignment[] $VALUES;
    public static final TwoDimensionalAlignment BOTTOM;
    public static final TwoDimensionalAlignment BOTTOM_LEADING;
    public static final TwoDimensionalAlignment BOTTOM_TRAILING;
    public static final TwoDimensionalAlignment CENTER;
    public static final TwoDimensionalAlignment$Companion Companion;
    public static final TwoDimensionalAlignment LEADING;
    public static final TwoDimensionalAlignment TOP;
    public static final TwoDimensionalAlignment TOP_LEADING;
    public static final TwoDimensionalAlignment TOP_TRAILING;
    public static final TwoDimensionalAlignment TRAILING;

    private static final TwoDimensionalAlignment[] $values() {
        return v0;
    }

    static <clinit>() {
        new TwoDimensionalAlignment("CENTER", 0);
        CENTER = new TwoDimensionalAlignment(..);
        new TwoDimensionalAlignment("LEADING", 1);
        LEADING = new TwoDimensionalAlignment(..);
        new TwoDimensionalAlignment("TRAILING", 2);
        TRAILING = new TwoDimensionalAlignment(..);
        new TwoDimensionalAlignment("TOP", 3);
        TOP = new TwoDimensionalAlignment(..);
        new TwoDimensionalAlignment("BOTTOM", 4);
        BOTTOM = new TwoDimensionalAlignment(..);
        new TwoDimensionalAlignment("TOP_LEADING", 5);
        TOP_LEADING = new TwoDimensionalAlignment(..);
        new TwoDimensionalAlignment("TOP_TRAILING", 6);
        TOP_TRAILING = new TwoDimensionalAlignment(..);
        new TwoDimensionalAlignment("BOTTOM_LEADING", 7);
        BOTTOM_LEADING = new TwoDimensionalAlignment(..);
        new TwoDimensionalAlignment("BOTTOM_TRAILING", 8);
        BOTTOM_TRAILING = new TwoDimensionalAlignment(..);
        TwoDimensionalAlignment.$values();
        $VALUES = TwoDimensionalAlignment.$values(..);
        new TwoDimensionalAlignment$Companion(0);
        Companion = new TwoDimensionalAlignment$Companion(..);
        return;
    }

    private TwoDimensionalAlignment(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static TwoDimensionalAlignment valueOf(String p0) {
        Enum.valueOf(TwoDimensionalAlignment.class, p0);
        return Enum.valueOf(..);
    }

    public static TwoDimensionalAlignment[] values() {
        TwoDimensionalAlignment.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.TwoDimensionalAlignmentDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class TwoDimensionalAlignmentDeserializer extends EnumDeserializerWithDefault {
    public static final TwoDimensionalAlignmentDeserializer INSTANCE;

    static <clinit>() {
        new TwoDimensionalAlignmentDeserializer();
        INSTANCE = new TwoDimensionalAlignmentDeserializer(..);
        return;
    }

    private TwoDimensionalAlignmentDeserializer() {
        new EnumDeserializerWithDefault(TwoDimensionalAlignment.TOP, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.VerticalAlignment
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class VerticalAlignment extends Enum {
    private static final VerticalAlignment[] $VALUES;
    public static final VerticalAlignment BOTTOM;
    public static final VerticalAlignment CENTER;
    public static final VerticalAlignment$Companion Companion;
    public static final VerticalAlignment TOP;

    private static final VerticalAlignment[] $values() {
        return v0;
    }

    static <clinit>() {
        new VerticalAlignment("TOP", 0);
        TOP = new VerticalAlignment(..);
        new VerticalAlignment("CENTER", 1);
        CENTER = new VerticalAlignment(..);
        new VerticalAlignment("BOTTOM", 2);
        BOTTOM = new VerticalAlignment(..);
        VerticalAlignment.$values();
        $VALUES = VerticalAlignment.$values(..);
        new VerticalAlignment$Companion(0);
        Companion = new VerticalAlignment$Companion(..);
        return;
    }

    private VerticalAlignment(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static VerticalAlignment valueOf(String p0) {
        Enum.valueOf(VerticalAlignment.class, p0);
        return Enum.valueOf(..);
    }

    public static VerticalAlignment[] values() {
        VerticalAlignment.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.VerticalAlignmentDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class VerticalAlignmentDeserializer extends EnumDeserializerWithDefault {
    public static final VerticalAlignmentDeserializer INSTANCE;

    static <clinit>() {
        new VerticalAlignmentDeserializer();
        INSTANCE = new VerticalAlignmentDeserializer(..);
        return;
    }

    private VerticalAlignmentDeserializer() {
        new EnumDeserializerWithDefault(VerticalAlignment.TOP, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.VideoUrls
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class VideoUrls {
    public static final VideoUrls$Companion Companion;
    private final Checksum checksum;
    private final Checksum checksumLowRes;
    private final int height;
    private final URL url;
    private final URL urlLowRes;
    private final int width;

    static <clinit>() {
        new VideoUrls$Companion(0);
        Companion = new VideoUrls$Companion(..);
        return;
    }

    private VideoUrls(int p0, int p1, URL p2, Checksum p3, URL p4, Checksum p5) {
        p2.getClass();
        new Object();
        width = p0;
        height = p1;
        url = p2;
        checksum = p3;
        urlLowRes = p4;
        checksumLowRes = p5;
        return;
    }

    public VideoUrls(int p0, int p1, URL p2, Checksum p3, URL p4, Checksum p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p6)) goto L_10;
      L_10:
        new VideoUrls(p0, p1, p2, 0, 0, 0, 0);
        return;
    }

    public VideoUrls(int p0, int p1, URL p2, Checksum p3, URL p4, Checksum p5, DefaultConstructorMarker p6) {
        new VideoUrls(p0, p1, p2, p3, p4, p5);
        return;
    }

    private VideoUrls(int p0, uh6 p1, uh6 p2, URL p3, Checksum p4, URL p5, Checksum p6, ih5 p7) {
        if (if-ne(7, p7)) goto L_2f;
        new Object();
        width = d;
        height = d;
        url = p3;
        if (if-nez(d)) goto L_1a;
        checksum = 0;
      L_1a:
        checksum = p4;
      L_1c:
        if (if-nez(d)) goto L_23;
        urlLowRes = 0;
      L_23:
        urlLowRes = p5;
      L_25:
        if (if-nez(p0)) goto L_2c;
        checksumLowRes = 0;
        return;
      L_2c:
        checksumLowRes = p6;
        return;
      L_2f:
        VideoUrls$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 7, VideoUrls$$serializer.getDescriptor(..));
        throw 0;
    }

    public VideoUrls(int p0, uh6 p1, uh6 p2, URL p3, Checksum p4, URL p5, Checksum p6, ih5 p7, DefaultConstructorMarker p8) {
        new VideoUrls(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static void getChecksumLowRes$annotations() {
        return;
    }

    public static void getUrl$annotations() {
        return;
    }

    public static void getUrlLowRes$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(VideoUrls p0, lp0 p1, SerialDescriptor p2) {
        uh6.b(width);
        p1.V(p2, 0, yh6.a, uh6.b(..));
        uh6.b(height);
        p1.V(p2, 1, yh6.a, uh6.b(..));
        p1.V(p2, 2, URLSerializer.INSTANCE, url);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_25;
      L_25:
        if (if-eqz(checksum)) goto L_31;
      L_29:
        p1.A(p2, 3, Checksum$$serializer.INSTANCE, checksum);
      L_31:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_38;
      L_38:
        if (if-eqz(urlLowRes)) goto L_42;
      L_3c:
        p1.A(p2, 4, URLSerializer.INSTANCE, urlLowRes);
      L_42:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_49;
      L_49:
        if (if-eqz(checksumLowRes)) goto L_55;
      L_4d:
        p1.A(p2, 5, Checksum$$serializer.INSTANCE, checksumLowRes);
      L_55:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(width, width)) goto L_13;
        return 0;
      L_13:
        if (if-eq(height, height)) goto L_1a;
        return 0;
      L_1a:
        Intrinsics.c(url, url);
        if (if-nez(Intrinsics.c(..))) goto L_25;
        return 0;
      L_25:
        Intrinsics.c(checksum, checksum);
        if (if-nez(Intrinsics.c(..))) goto L_30;
        return 0;
      L_30:
        Intrinsics.c(urlLowRes, urlLowRes);
        if (if-nez(Intrinsics.c(..))) goto L_3b;
        return 0;
      L_3b:
        Intrinsics.c(checksumLowRes, checksumLowRes);
        if (if-nez(Intrinsics.c(..))) goto L_46;
        return 0;
      L_46:
        return 1;
    }

    public final Checksum getChecksum() {
        return checksum;
    }

    public final Checksum getChecksumLowRes() {
        return checksumLowRes;
    }

    public final int getHeight-pVg5ArA() {
        return height;
    }

    public final URL getUrl() {
        return url;
    }

    public final URL getUrlLowRes() {
        return urlLowRes;
    }

    public final int getWidth-pVg5ArA() {
        return width;
    }

    public int hashCode() {
        url.hashCode();
        if (if-nez(checksum)) goto L_19;
      L_19:
        0.hashCode();
      L_1d:
        if (if-nez(urlLowRes)) goto L_26;
      L_26:
        0.hashCode();
      L_2a:
        if (if-nez(checksumLowRes)) goto L_32;
      L_32:
        checksumLowRes.hashCode();
      L_36:
        return URL.hashCode(..);
    }

    public String toString() {
        new StringBuilder("VideoUrls(width=");
        uh6.c(width);
        new StringBuilder(..).append(uh6.c(..));
        new StringBuilder(..).append(", height=");
        uh6.c(height);
        new StringBuilder(..).append(uh6.c(..));
        new StringBuilder(..).append(", url=");
        new StringBuilder(..).append(url);
        new StringBuilder(..).append(", checksum=");
        new StringBuilder(..).append(checksum);
        new StringBuilder(..).append(", urlLowRes=");
        new StringBuilder(..).append(urlLowRes);
        new StringBuilder(..).append(", checksumLowRes=");
        new StringBuilder(..).append(checksumLowRes);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Badge$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Badge$$serializer {
    public static final Badge$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Badge$$serializer();
        INSTANCE = new Badge$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.Badge", new Badge$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("stack", 0);
        PluginGeneratedSerialDescriptor.j("style", 0);
        PluginGeneratedSerialDescriptor.j("alignment", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Badge$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 3;
    }

    public Badge deserialize(Decoder p0) {
        p0.getClass();
        Badge$$serializer.getDescriptor();
        p0.a(Badge$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_4d;
        Decoder.a(..).u(Badge$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4b;
        if (if-eqz(kp0.u(..))) goto L_3f;
        if (if-eq(kp0.u(..), 1)) goto L_33;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        Decoder.a(..).c0(Badge$$serializer.getDescriptor(..), 2, TwoDimensionalAlignmentDeserializer.INSTANCE, 0);
      L_2f:
        l61.f(kp0.c0(..));
        return 0;
      L_33:
        Decoder.a(..).c0(Badge$$serializer.getDescriptor(..), 1, BadgeStyleSerializer.INSTANCE, 0);
      L_3f:
        Decoder.a(..).c0(Badge$$serializer.getDescriptor(..), 0, StackComponent$$serializer.INSTANCE, 0);
      L_4b:
      L_4d:
        Decoder.a(..).b(Badge$$serializer.getDescriptor(..));
        new Badge(0, kp0.c0(..), kp0.c0(..), kp0.c0(..), 0);
        return new Badge(..);
    }

    public Object deserialize(Decoder p0) {
        Badge$$serializer.deserialize(p0);
        return Badge$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Badge$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Badge p1) {
        p0.getClass();
        p1.getClass();
        Badge$$serializer.getDescriptor();
        p0.a(Badge$$serializer.getDescriptor(..));
        Badge.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Badge$$serializer.getDescriptor(..));
        Encoder.a(..).b(Badge$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Badge$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Badge$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Badge$Companion {
    private Badge$Companion() {
        new Object();
        return;
    }

    public Badge$Companion(DefaultConstructorMarker p0) {
        new Badge$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Badge$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Badge$Style
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Badge$Style extends Enum {
    private static final Badge$Style[] $VALUES;
    public static final Badge$Style$Companion Companion;
    public static final Badge$Style EdgeToEdge;
    public static final Badge$Style Nested;
    public static final Badge$Style Overlay;

    private static final Badge$Style[] $values() {
        return v0;
    }

    static <clinit>() {
        new Badge$Style("Overlay", 0);
        Overlay = new Badge$Style(..);
        new Badge$Style("EdgeToEdge", 1);
        EdgeToEdge = new Badge$Style(..);
        new Badge$Style("Nested", 2);
        Nested = new Badge$Style(..);
        Badge$Style.$values();
        $VALUES = Badge$Style.$values(..);
        new Badge$Style$Companion(0);
        Companion = new Badge$Style$Companion(..);
        return;
    }

    private Badge$Style(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static Badge$Style valueOf(String p0) {
        Enum.valueOf(Badge$Style.class, p0);
        return Enum.valueOf(..);
    }

    public static Badge$Style[] values() {
        Badge$Style.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Badge$Style$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Badge$Style$Companion {
    private Badge$Style$Companion() {
        new Object();
        return;
    }

    public Badge$Style$Companion(DefaultConstructorMarker p0) {
        new Badge$Style$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BadgeStyleSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.BadgeStyleSerializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class BadgeStyleSerializer$1 extends Lambda {
    public static final BadgeStyleSerializer$1 INSTANCE;

    static <clinit>() {
        new BadgeStyleSerializer$1();
        INSTANCE = new BadgeStyleSerializer$1(..);
        return;
    }

    public BadgeStyleSerializer$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BadgeStyleSerializer$1.invoke(p0);
        return BadgeStyleSerializer$1.invoke(..);
    }

    public final String invoke(Badge$Style p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(BadgeStyleSerializer$1$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_1f;
        if (if-eq(BadgeStyleSerializer$1$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_1c;
        if (if-ne(BadgeStyleSerializer$1$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_17;
        return "nested";
      L_17:
        ra0.d();
        return 0;
      L_1c:
        return "edge_to_edge";
      L_1f:
        return "overlay";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Border$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Border$$serializer {
    public static final Border$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Border$$serializer();
        INSTANCE = new Border$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.Border", new Border$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("color", 0);
        PluginGeneratedSerialDescriptor.j("width", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Border$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public Border deserialize(Decoder p0) {
        p0.getClass();
        Border$$serializer.getDescriptor();
        p0.a(Border$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_3a;
        Decoder.a(..).u(Border$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_38;
        if (if-eqz(kp0.u(..))) goto L_2c;
        if (if-ne(kp0.u(..), 1)) goto L_28;
        Decoder.a(..).b0(Border$$serializer.getDescriptor(..), 1);
      L_28:
        l61.f(kp0.u(..));
        return 0;
      L_2c:
        Decoder.a(..).c0(Border$$serializer.getDescriptor(..), 0, ColorScheme$$serializer.INSTANCE, 0);
      L_38:
      L_3a:
        Decoder.a(..).b(Border$$serializer.getDescriptor(..));
        new Border(0, kp0.c0(..), kp0.b0(..), v9, 0);
        return new Border(..);
    }

    public Object deserialize(Decoder p0) {
        Border$$serializer.deserialize(p0);
        return Border$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Border$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Border p1) {
        p0.getClass();
        p1.getClass();
        Border$$serializer.getDescriptor();
        p0.a(Border$$serializer.getDescriptor(..));
        Border.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Border$$serializer.getDescriptor(..));
        Encoder.a(..).b(Border$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Border$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Border$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Border$Companion {
    private Border$Companion() {
        new Object();
        return;
    }

    public Border$Companion(DefaultConstructorMarker p0) {
        new Border$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Border$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Alias
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Alias {
    public static final ColorInfo$Alias$Companion Companion;
    private final String value;

    static <clinit>() {
        new ColorInfo$Alias$Companion(0);
        Companion = new ColorInfo$Alias$Companion(..);
        return;
    }

    private ColorInfo$Alias(int p0, String p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        value = p1;
        return;
      L_b:
        ColorInfo$Alias$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 1, ColorInfo$Alias$$serializer.getDescriptor(..));
        throw 0;
    }

    public ColorInfo$Alias(int p0, String p1, ih5 p2, DefaultConstructorMarker p3) {
        new ColorInfo$Alias(p0, p1, p2);
        return;
    }

    private ColorInfo$Alias(String p0) {
        p0.getClass();
        new Object();
        value = p0;
        return;
    }

    public ColorInfo$Alias(String p0, DefaultConstructorMarker p1) {
        new ColorInfo$Alias(p0);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ColorInfo$Alias p0, lp0 p1, SerialDescriptor p2) {
        ColorAlias.box-impl(value);
        p1.V(p2, 0, ColorAlias$$serializer.INSTANCE, ColorAlias.box-impl(..));
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        ColorAlias.equals-impl0(value, value);
        if (if-nez(ColorAlias.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getValue-671NwFM() {
        return value;
    }

    public int hashCode() {
        ColorAlias.hashCode-impl(value);
        return ColorAlias.hashCode-impl(..);
    }

    public String toString() {
        new StringBuilder("Alias(value=");
        ColorAlias.toString-impl(value);
        new StringBuilder(..).append(ColorAlias.toString-impl(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Alias$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Alias$$serializer {
    public static final ColorInfo$Alias$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ColorInfo$Alias$$serializer();
        INSTANCE = new ColorInfo$Alias$$serializer(..);
        new PluginGeneratedSerialDescriptor("alias", new ColorInfo$Alias$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ColorInfo$Alias$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public ColorInfo$Alias deserialize(Decoder p0) {
        p0.getClass();
        ColorInfo$Alias$$serializer.getDescriptor();
        p0.a(ColorInfo$Alias$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_3c;
        Decoder.a(..).u(ColorInfo$Alias$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_3a;
        if (if-nez(kp0.u(..))) goto L_36;
        if (if-eqz(0)) goto L_25;
        ColorAlias.box-impl(0);
      L_25:
      L_26:
        Decoder.a(..).c0(ColorInfo$Alias$$serializer.getDescriptor(..), 0, ColorAlias$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.c0(..))) goto L_33;
        kp0.c0(..).unbox-impl();
      L_33:
      L_34:
      L_36:
        l61.f(kp0.u(..));
        return 0;
      L_3a:
      L_3c:
        Decoder.a(..).b(ColorInfo$Alias$$serializer.getDescriptor(..));
        new ColorInfo$Alias(1, 0, 0, 0);
        return new ColorInfo$Alias(..);
    }

    public Object deserialize(Decoder p0) {
        ColorInfo$Alias$$serializer.deserialize(p0);
        return ColorInfo$Alias$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ColorInfo$Alias$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ColorInfo$Alias p1) {
        p0.getClass();
        p1.getClass();
        ColorInfo$Alias$$serializer.getDescriptor();
        p0.a(ColorInfo$Alias$$serializer.getDescriptor(..));
        ColorInfo$Alias.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ColorInfo$Alias$$serializer.getDescriptor(..));
        Encoder.a(..).b(ColorInfo$Alias$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ColorInfo$Alias$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Alias$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Alias$Companion {
    private ColorInfo$Alias$Companion() {
        new Object();
        return;
    }

    public ColorInfo$Alias$Companion(DefaultConstructorMarker p0) {
        new ColorInfo$Alias$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ColorInfo$Alias$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Companion {
    static final ColorInfo$Companion $$INSTANCE;

    static <clinit>() {
        new ColorInfo$Companion();
        $$INSTANCE = new ColorInfo$Companion(..);
        return;
    }

    private ColorInfo$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        f35.a.getOrCreateKotlinClass(ColorInfo.class);
        f35.a.getOrCreateKotlinClass(ColorInfo$Alias.class);
        f35.a.getOrCreateKotlinClass(ColorInfo$Gradient$Linear.class);
        f35.a.getOrCreateKotlinClass(ColorInfo$Gradient$Radial.class);
        f35.a.getOrCreateKotlinClass(ColorInfo$Hex.class);
        new ke5("com.revenuecat.purchases.paywalls.components.properties.ColorInfo", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), ColorInfo$Gradient$Linear$$serializer.INSTANCE);
        return new ke5(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Gradient
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public abstract class ColorInfo$Gradient {
}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Gradient$Linear
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Gradient$Linear {
    private static final KSerializer[] $childSerializers;
    public static final ColorInfo$Gradient$Linear$Companion Companion;
    private final float degrees;
    private final List points;

    static <clinit>() {
        new ColorInfo$Gradient$Linear$Companion(0);
        Companion = new ColorInfo$Gradient$Linear$Companion(..);
        new ep(ColorInfo$Gradient$Point$$serializer.INSTANCE, 0);
        $childSerializers = 2;
        return;
    }

    public ColorInfo$Gradient$Linear(float p0, List p1) {
        p1.getClass();
        new Object();
        degrees = p0;
        points = p1;
        return;
    }

    public ColorInfo$Gradient$Linear(int p0, float p1, List p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        degrees = p1;
        points = p2;
        return;
      L_d:
        ColorInfo$Gradient$Linear$$serializer.getDescriptor();
        de4.H(p0, 3, ColorInfo$Gradient$Linear$$serializer.getDescriptor(..));
        throw 0;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ColorInfo$Gradient$Linear.$childSerializers;
    }

    public static final void write$Self$purchases_defaultsRelease(ColorInfo$Gradient$Linear p0, lp0 p1, SerialDescriptor p2) {
        p1.M(p2, 0, degrees);
        p1.V(p2, 1, ColorInfo$Gradient$Linear.$childSerializers, points);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Float.compare(degrees, degrees);
        if (if-eqz(Float.compare(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(points, points);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final float getDegrees() {
        return degrees;
    }

    public final List getPoints() {
        return points;
    }

    public int hashCode() {
        Float.hashCode(degrees);
        points.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Linear(degrees=");
        new StringBuilder(..).append(degrees);
        new StringBuilder(..).append(", points=");
        db0.q(new StringBuilder(..), points, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Gradient$Linear$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Gradient$Linear$$serializer {
    public static final ColorInfo$Gradient$Linear$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ColorInfo$Gradient$Linear$$serializer();
        INSTANCE = new ColorInfo$Gradient$Linear$$serializer(..);
        new PluginGeneratedSerialDescriptor("linear", new ColorInfo$Gradient$Linear$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("degrees", 0);
        PluginGeneratedSerialDescriptor.j("points", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ColorInfo$Gradient$Linear$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        ColorInfo$Gradient$Linear.access$get$childSerializers$cp();
        return 2;
    }

    public ColorInfo$Gradient$Linear deserialize(Decoder p0) {
        p0.getClass();
        ColorInfo$Gradient$Linear$$serializer.getDescriptor();
        p0.a(ColorInfo$Gradient$Linear$$serializer.getDescriptor(..));
        ColorInfo$Gradient$Linear.access$get$childSerializers$cp();
      L_16:
        if (if-eqz(1)) goto L_3d;
        Decoder.a(..).u(ColorInfo$Gradient$Linear$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_3b;
        if (if-eqz(kp0.u(..))) goto L_34;
        if (if-ne(kp0.u(..), 1)) goto L_30;
        Decoder.a(..).c0(ColorInfo$Gradient$Linear$$serializer.getDescriptor(..), 1, kp0.u(..), 0);
      L_30:
        l61.f(kp0.u(..));
        return 0;
      L_34:
        Decoder.a(..).F(ColorInfo$Gradient$Linear$$serializer.getDescriptor(..), 0);
      L_3b:
      L_3d:
        Decoder.a(..).b(ColorInfo$Gradient$Linear$$serializer.getDescriptor(..));
        new ColorInfo$Gradient$Linear(0, kp0.F(..), kp0.c0(..), 0);
        return new ColorInfo$Gradient$Linear(..);
    }

    public Object deserialize(Decoder p0) {
        ColorInfo$Gradient$Linear$$serializer.deserialize(p0);
        return ColorInfo$Gradient$Linear$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ColorInfo$Gradient$Linear$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ColorInfo$Gradient$Linear p1) {
        p0.getClass();
        p1.getClass();
        ColorInfo$Gradient$Linear$$serializer.getDescriptor();
        p0.a(ColorInfo$Gradient$Linear$$serializer.getDescriptor(..));
        ColorInfo$Gradient$Linear.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ColorInfo$Gradient$Linear$$serializer.getDescriptor(..));
        Encoder.a(..).b(ColorInfo$Gradient$Linear$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ColorInfo$Gradient$Linear$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Gradient$Linear$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Gradient$Linear$Companion {
    private ColorInfo$Gradient$Linear$Companion() {
        new Object();
        return;
    }

    public ColorInfo$Gradient$Linear$Companion(DefaultConstructorMarker p0) {
        new ColorInfo$Gradient$Linear$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ColorInfo$Gradient$Linear$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Gradient$Point
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Gradient$Point {
    public static final ColorInfo$Gradient$Point$Companion Companion;
    private final int color;
    private final float percent;

    static <clinit>() {
        new ColorInfo$Gradient$Point$Companion(0);
        Companion = new ColorInfo$Gradient$Point$Companion(..);
        return;
    }

    public ColorInfo$Gradient$Point(int p0, float p1) {
        new Object();
        color = p0;
        percent = p1;
        return;
    }

    public ColorInfo$Gradient$Point(int p0, int p1, float p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        color = p1;
        percent = p2;
        return;
      L_d:
        ColorInfo$Gradient$Point$$serializer.getDescriptor();
        de4.H(p0, 3, ColorInfo$Gradient$Point$$serializer.getDescriptor(..));
        throw 0;
    }

    public static void getColor$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ColorInfo$Gradient$Point p0, lp0 p1, SerialDescriptor p2) {
        Integer.valueOf(color);
        p1.V(p2, 0, RgbaStringArgbColorIntDeserializer.INSTANCE, Integer.valueOf(..));
        p1.M(p2, 1, percent);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(color, color)) goto L_13;
        return 0;
      L_13:
        Float.compare(percent, percent);
        if (if-eqz(Float.compare(..))) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final int getColor() {
        return color;
    }

    public final float getPercent() {
        return percent;
    }

    public int hashCode() {
        Float.hashCode(percent);
        return Float.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Point(color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(", percent=");
        g.f(new StringBuilder(..), percent, 41);
        return g.f(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Gradient$Point$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Gradient$Point$$serializer {
    public static final ColorInfo$Gradient$Point$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ColorInfo$Gradient$Point$$serializer();
        INSTANCE = new ColorInfo$Gradient$Point$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.ColorInfo.Gradient.Point", new ColorInfo$Gradient$Point$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("color", 0);
        PluginGeneratedSerialDescriptor.j("percent", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ColorInfo$Gradient$Point$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public ColorInfo$Gradient$Point deserialize(Decoder p0) {
        p0.getClass();
        ColorInfo$Gradient$Point$$serializer.getDescriptor();
        p0.a(ColorInfo$Gradient$Point$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_3f;
        Decoder.a(..).u(ColorInfo$Gradient$Point$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_3d;
        if (if-eqz(kp0.u(..))) goto L_2a;
        if (if-ne(kp0.u(..), 1)) goto L_26;
        Decoder.a(..).F(ColorInfo$Gradient$Point$$serializer.getDescriptor(..), 1);
      L_26:
        l61.f(kp0.u(..));
        return 0;
      L_2a:
        Integer.valueOf(0);
        Decoder.a(..).c0(ColorInfo$Gradient$Point$$serializer.getDescriptor(..), 0, RgbaStringArgbColorIntDeserializer.INSTANCE, Integer.valueOf(..));
        kp0.c0(..).intValue();
      L_3d:
      L_3f:
        Decoder.a(..).b(ColorInfo$Gradient$Point$$serializer.getDescriptor(..));
        new ColorInfo$Gradient$Point(0, Number.intValue(..), kp0.F(..), RgbaStringArgbColorIntDeserializer.INSTANCE);
        return new ColorInfo$Gradient$Point(..);
    }

    public Object deserialize(Decoder p0) {
        ColorInfo$Gradient$Point$$serializer.deserialize(p0);
        return ColorInfo$Gradient$Point$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ColorInfo$Gradient$Point$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ColorInfo$Gradient$Point p1) {
        p0.getClass();
        p1.getClass();
        ColorInfo$Gradient$Point$$serializer.getDescriptor();
        p0.a(ColorInfo$Gradient$Point$$serializer.getDescriptor(..));
        ColorInfo$Gradient$Point.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ColorInfo$Gradient$Point$$serializer.getDescriptor(..));
        Encoder.a(..).b(ColorInfo$Gradient$Point$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ColorInfo$Gradient$Point$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Gradient$Point$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Gradient$Point$Companion {
    private ColorInfo$Gradient$Point$Companion() {
        new Object();
        return;
    }

    public ColorInfo$Gradient$Point$Companion(DefaultConstructorMarker p0) {
        new ColorInfo$Gradient$Point$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ColorInfo$Gradient$Point$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Gradient$Radial
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Gradient$Radial {
    private static final KSerializer[] $childSerializers;
    public static final ColorInfo$Gradient$Radial$Companion Companion;
    private final List points;

    static <clinit>() {
        new ColorInfo$Gradient$Radial$Companion(0);
        Companion = new ColorInfo$Gradient$Radial$Companion(..);
        new ep(ColorInfo$Gradient$Point$$serializer.INSTANCE, 0);
        $childSerializers = 1;
        return;
    }

    public ColorInfo$Gradient$Radial(int p0, List p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        points = p1;
        return;
      L_b:
        ColorInfo$Gradient$Radial$$serializer.getDescriptor();
        de4.H(p0, 1, ColorInfo$Gradient$Radial$$serializer.getDescriptor(..));
        throw 0;
    }

    public ColorInfo$Gradient$Radial(List p0) {
        p0.getClass();
        new Object();
        points = p0;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ColorInfo$Gradient$Radial.$childSerializers;
    }

    public static final void write$Self$purchases_defaultsRelease(ColorInfo$Gradient$Radial p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ColorInfo$Gradient$Radial.$childSerializers, points);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(points, points);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final List getPoints() {
        return points;
    }

    public int hashCode() {
        points.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Radial(points=");
        db0.q(new StringBuilder(..), points, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Gradient$Radial$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Gradient$Radial$$serializer {
    public static final ColorInfo$Gradient$Radial$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ColorInfo$Gradient$Radial$$serializer();
        INSTANCE = new ColorInfo$Gradient$Radial$$serializer(..);
        new PluginGeneratedSerialDescriptor("radial", new ColorInfo$Gradient$Radial$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("points", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ColorInfo$Gradient$Radial$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        ColorInfo$Gradient$Radial.access$get$childSerializers$cp();
        return 1;
    }

    public ColorInfo$Gradient$Radial deserialize(Decoder p0) {
        p0.getClass();
        ColorInfo$Gradient$Radial$$serializer.getDescriptor();
        p0.a(ColorInfo$Gradient$Radial$$serializer.getDescriptor(..));
        ColorInfo$Gradient$Radial.access$get$childSerializers$cp();
      L_15:
        if (if-eqz(1)) goto L_33;
        Decoder.a(..).u(ColorInfo$Gradient$Radial$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_31;
        if (if-nez(kp0.u(..))) goto L_2d;
        Decoder.a(..).c0(ColorInfo$Gradient$Radial$$serializer.getDescriptor(..), 0, 0, 0);
      L_2d:
        l61.f(kp0.u(..));
        return 0;
      L_31:
      L_33:
        Decoder.a(..).b(ColorInfo$Gradient$Radial$$serializer.getDescriptor(..));
        new ColorInfo$Gradient$Radial(1, kp0.c0(..), 0);
        return new ColorInfo$Gradient$Radial(..);
    }

    public Object deserialize(Decoder p0) {
        ColorInfo$Gradient$Radial$$serializer.deserialize(p0);
        return ColorInfo$Gradient$Radial$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ColorInfo$Gradient$Radial$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ColorInfo$Gradient$Radial p1) {
        p0.getClass();
        p1.getClass();
        ColorInfo$Gradient$Radial$$serializer.getDescriptor();
        p0.a(ColorInfo$Gradient$Radial$$serializer.getDescriptor(..));
        ColorInfo$Gradient$Radial.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ColorInfo$Gradient$Radial$$serializer.getDescriptor(..));
        Encoder.a(..).b(ColorInfo$Gradient$Radial$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ColorInfo$Gradient$Radial$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Gradient$Radial$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Gradient$Radial$Companion {
    private ColorInfo$Gradient$Radial$Companion() {
        new Object();
        return;
    }

    public ColorInfo$Gradient$Radial$Companion(DefaultConstructorMarker p0) {
        new ColorInfo$Gradient$Radial$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ColorInfo$Gradient$Radial$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Hex
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Hex {
    public static final ColorInfo$Hex$Companion Companion;
    private final int value;

    static <clinit>() {
        new ColorInfo$Hex$Companion(0);
        Companion = new ColorInfo$Hex$Companion(..);
        return;
    }

    public ColorInfo$Hex(int p0) {
        new Object();
        value = p0;
        return;
    }

    public ColorInfo$Hex(int p0, int p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        value = p1;
        return;
      L_b:
        ColorInfo$Hex$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 1, ColorInfo$Hex$$serializer.getDescriptor(..));
        throw 0;
    }

    public static void getValue$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ColorInfo$Hex p0, lp0 p1, SerialDescriptor p2) {
        Integer.valueOf(value);
        p1.V(p2, 0, RgbaStringArgbColorIntDeserializer.INSTANCE, Integer.valueOf(..));
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(value, value)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public final int getValue() {
        return value;
    }

    public int hashCode() {
        return value;
    }

    public String toString() {
        new StringBuilder("Hex(value=");
        db0.l(new StringBuilder(..), value, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Hex$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Hex$$serializer {
    public static final ColorInfo$Hex$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ColorInfo$Hex$$serializer();
        INSTANCE = new ColorInfo$Hex$$serializer(..);
        new PluginGeneratedSerialDescriptor("hex", new ColorInfo$Hex$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ColorInfo$Hex$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public ColorInfo$Hex deserialize(Decoder p0) {
        p0.getClass();
        ColorInfo$Hex$$serializer.getDescriptor();
        p0.a(ColorInfo$Hex$$serializer.getDescriptor(..));
      L_10:
        if (if-eqz(1)) goto L_34;
        Decoder.a(..).u(ColorInfo$Hex$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_32;
        if (if-nez(kp0.u(..))) goto L_2e;
        Integer.valueOf(0);
        Decoder.a(..).c0(ColorInfo$Hex$$serializer.getDescriptor(..), 0, RgbaStringArgbColorIntDeserializer.INSTANCE, Integer.valueOf(..));
        kp0.c0(..).intValue();
      L_2e:
        l61.f(kp0.u(..));
        return 0;
      L_32:
      L_34:
        Decoder.a(..).b(ColorInfo$Hex$$serializer.getDescriptor(..));
        new ColorInfo$Hex(1, Number.intValue(..), 0);
        return new ColorInfo$Hex(..);
    }

    public Object deserialize(Decoder p0) {
        ColorInfo$Hex$$serializer.deserialize(p0);
        return ColorInfo$Hex$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ColorInfo$Hex$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ColorInfo$Hex p1) {
        p0.getClass();
        p1.getClass();
        ColorInfo$Hex$$serializer.getDescriptor();
        p0.a(ColorInfo$Hex$$serializer.getDescriptor(..));
        ColorInfo$Hex.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ColorInfo$Hex$$serializer.getDescriptor(..));
        Encoder.a(..).b(ColorInfo$Hex$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ColorInfo$Hex$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorInfo$Hex$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorInfo$Hex$Companion {
    private ColorInfo$Hex$Companion() {
        new Object();
        return;
    }

    public ColorInfo$Hex$Companion(DefaultConstructorMarker p0) {
        new ColorInfo$Hex$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ColorInfo$Hex$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorScheme$$serializer {
    public static final ColorScheme$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ColorScheme$$serializer();
        INSTANCE = new ColorScheme$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.ColorScheme", new ColorScheme$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("light", 0);
        PluginGeneratedSerialDescriptor.j("dark", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ColorScheme$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        ColorScheme.access$get$childSerializers$cp();
        np3.H(ColorScheme.access$get$childSerializers$cp(..));
        return 2;
    }

    public ColorScheme deserialize(Decoder p0) {
        p0.getClass();
        ColorScheme$$serializer.getDescriptor();
        p0.a(ColorScheme$$serializer.getDescriptor(..));
        ColorScheme.access$get$childSerializers$cp();
      L_16:
        if (if-eqz(1)) goto L_43;
        Decoder.a(..).u(ColorScheme$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_41;
        if (if-eqz(kp0.u(..))) goto L_34;
        if (if-ne(kp0.u(..), 1)) goto L_30;
        Decoder.a(..).a0(ColorScheme$$serializer.getDescriptor(..), 1, kp0.u(..), 0);
      L_30:
        l61.f(kp0.u(..));
        return 0;
      L_34:
        Decoder.a(..).c0(ColorScheme$$serializer.getDescriptor(..), 0, kp0.u(..), 0);
      L_41:
      L_43:
        Decoder.a(..).b(ColorScheme$$serializer.getDescriptor(..));
        new ColorScheme(0, kp0.c0(..), kp0.a0(..), 0);
        return new ColorScheme(..);
    }

    public Object deserialize(Decoder p0) {
        ColorScheme$$serializer.deserialize(p0);
        return ColorScheme$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ColorScheme$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ColorScheme p1) {
        p0.getClass();
        p1.getClass();
        ColorScheme$$serializer.getDescriptor();
        p0.a(ColorScheme$$serializer.getDescriptor(..));
        ColorScheme.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ColorScheme$$serializer.getDescriptor(..));
        Encoder.a(..).b(ColorScheme$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ColorScheme$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ColorScheme$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ColorScheme$Companion {
    private ColorScheme$Companion() {
        new Object();
        return;
    }

    public ColorScheme$Companion(DefaultConstructorMarker p0) {
        new ColorScheme$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ColorScheme$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.CornerRadiuses$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class CornerRadiuses$Companion {
    static final CornerRadiuses$Companion $$INSTANCE;

    static <clinit>() {
        new CornerRadiuses$Companion();
        $$INSTANCE = new CornerRadiuses$Companion(..);
        return;
    }

    private CornerRadiuses$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        return CornerRadiusesSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.AppClass_012 (orig: CornerRadiuses$Dp)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.paywalls.components.properties.AppClass_012
package com.revenuecat.purchases.paywalls.components.properties;

public final class AppClass_012 /* orig: CornerRadiuses$Dp */ {
    public static final CornerRadiuses$Dp$Companion Companion;
    private static final CornerRadiuses$Dp default;
    private static final CornerRadiuses$Dp zero;
    private final double bottomLeading;
    private final double bottomTrailing;
    private final double topLeading;
    private final double topTrailing;

    static <clinit>() {
        new CornerRadiuses$Dp$Companion(0);
        Companion = new CornerRadiuses$Dp$Companion(..);
        new CornerRadiuses$Dp(0L, v4, 0L, v6, 0L, v8, 0L, v10);
        zero = new CornerRadiuses$Dp(..);
        default = new CornerRadiuses$Dp(..);
        return;
    }

    public CornerRadiuses$Dp(double p0) {
        new CornerRadiuses$Dp(p0, v2, p0, v4, p0, v6, p0, v8);
        return;
    }

    public CornerRadiuses$Dp(double p0, double p1, double p2, double p3) {
        new Object();
        topLeading = p0;
        topTrailing = p1;
        bottomLeading = p2;
        bottomTrailing = p3;
        return;
    }

    public CornerRadiuses$Dp(int p0, double p1, double p2, double p3, double p4, ih5 p5) {
        if (if-ne(15, p5)) goto L_12;
        new Object();
        topLeading = p1;
        topTrailing = p2;
        bottomLeading = p3;
        bottomTrailing = p4;
        return;
      L_12:
        CornerRadiuses$Dp$$serializer.getDescriptor();
        de4.H(p0, 15, CornerRadiuses$Dp$$serializer.getDescriptor(..));
        throw 0;
    }

    public static final CornerRadiuses$Dp access$getDefault$cp() {
        return CornerRadiuses$Dp.default;
    }

    public static final CornerRadiuses$Dp access$getZero$cp() {
        return CornerRadiuses$Dp.zero;
    }

    public static CornerRadiuses$Dp copy$default(CornerRadiuses$Dp p0, double p1, double p2, double p3, double p4, int p5, Object p6) {
        if (if-eqz(v0)) goto L_6;
      L_6:
        if (if-eqz(topLeading)) goto L_d;
      L_d:
        if (if-eqz(topLeading)) goto L_14;
      L_14:
        if (if-eqz(topLeading)) goto L_1e;
      L_1c:
      L_1e:
      L_21:
        p0.copy(topLeading, v2, topTrailing, v4, bottomLeading, v6, p4, v8);
        return CornerRadiuses$Dp.copy(..);
    }

    public static void getBottomLeading$annotations() {
        return;
    }

    public static void getBottomTrailing$annotations() {
        return;
    }

    public static void getTopLeading$annotations() {
        return;
    }

    public static void getTopTrailing$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CornerRadiuses$Dp p0, lp0 p1, SerialDescriptor p2) {
        p1.d0(p2, 0, topLeading, v2);
        p1.d0(p2, 1, topTrailing, v2);
        p1.d0(p2, 2, bottomLeading, v2);
        p1.d0(p2, 3, bottomTrailing, v2);
        return;
    }

    public final CornerRadiuses$Dp copy(double p0, double p1, double p2, double p3) {
        new CornerRadiuses$Dp(p0, v2, p1, v4, p2, v6, p3, v8);
        return new CornerRadiuses$Dp(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Double.compare(topLeading, v4, topLeading, v6);
        if (if-eqz(Double.compare(..))) goto L_17;
        return 0;
      L_17:
        Double.compare(topTrailing, v4, topTrailing, v6);
        if (if-eqz(Double.compare(..))) goto L_22;
        return 0;
      L_22:
        Double.compare(bottomLeading, v4, bottomLeading, v6);
        if (if-eqz(Double.compare(..))) goto L_2d;
        return 0;
      L_2d:
        Double.compare(bottomTrailing, v4, bottomTrailing, p0);
        if (if-eqz(Double.compare(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final double getBottomLeading() {
        return bottomLeading;
    }

    public final double getBottomTrailing() {
        return bottomTrailing;
    }

    public final double getTopLeading() {
        return topLeading;
    }

    public final double getTopTrailing() {
        return topTrailing;
    }

    public int hashCode() {
        Double.hashCode(topLeading, v1);
        Double.hashCode(topTrailing, v2);
        Double.hashCode(bottomLeading, v3);
        Double.hashCode(bottomTrailing, bottomLeading);
        return Double.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Dp(topLeading=");
        new StringBuilder(..).append(topLeading, v2);
        new StringBuilder(..).append(", topTrailing=");
        new StringBuilder(..).append(topTrailing, v2);
        new StringBuilder(..).append(", bottomLeading=");
        new StringBuilder(..).append(bottomLeading, v2);
        new StringBuilder(..).append(", bottomTrailing=");
        new StringBuilder(..).append(bottomTrailing, v2);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.CornerRadiuses$Dp$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class CornerRadiuses$Dp$$serializer {
    public static final CornerRadiuses$Dp$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CornerRadiuses$Dp$$serializer();
        INSTANCE = new CornerRadiuses$Dp$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.CornerRadiuses.Dp", new CornerRadiuses$Dp$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("top_leading", 0);
        PluginGeneratedSerialDescriptor.j("top_trailing", 0);
        PluginGeneratedSerialDescriptor.j("bottom_leading", 0);
        PluginGeneratedSerialDescriptor.j("bottom_trailing", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CornerRadiuses$Dp$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 4;
    }

    public CornerRadiuses$Dp deserialize(Decoder p0) {
        p0.getClass();
        CornerRadiuses$Dp$$serializer.getDescriptor();
        p0.a(CornerRadiuses$Dp$$serializer.getDescriptor(..));
      L_17:
        if (if-eqz(1)) goto L_4d;
        Decoder.a(..).u(CornerRadiuses$Dp$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4b;
        if (if-eqz(kp0.u(..))) goto L_44;
        if (if-eq(kp0.u(..), 1)) goto L_3d;
        if (if-eq(kp0.u(..), 2)) goto L_36;
        if (if-ne(kp0.u(..), 3)) goto L_31;
        Decoder.a(..).b0(CornerRadiuses$Dp$$serializer.getDescriptor(..), 3);
      L_31:
        l61.f(kp0.u(..));
        return 0;
      L_36:
        Decoder.a(..).b0(0, 3);
      L_3d:
        Decoder.a(..).b0(0, 1);
      L_44:
        Decoder.a(..).b0(0, 0);
      L_4b:
      L_4d:
        Decoder.a(..).b(0);
        new CornerRadiuses$Dp(0, kp0.b0(..), v9, kp0.b0(..), v11, kp0.b0(..), v13, kp0.b0(..), v15, 0);
        return new CornerRadiuses$Dp(..);
    }

    public Object deserialize(Decoder p0) {
        CornerRadiuses$Dp$$serializer.deserialize(p0);
        return CornerRadiuses$Dp$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CornerRadiuses$Dp$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CornerRadiuses$Dp p1) {
        p0.getClass();
        p1.getClass();
        CornerRadiuses$Dp$$serializer.getDescriptor();
        p0.a(CornerRadiuses$Dp$$serializer.getDescriptor(..));
        CornerRadiuses$Dp.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CornerRadiuses$Dp$$serializer.getDescriptor(..));
        Encoder.a(..).b(CornerRadiuses$Dp$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CornerRadiuses$Dp$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.CornerRadiuses$Dp$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class CornerRadiuses$Dp$Companion {
    private CornerRadiuses$Dp$Companion() {
        new Object();
        return;
    }

    public CornerRadiuses$Dp$Companion(DefaultConstructorMarker p0) {
        new CornerRadiuses$Dp$Companion();
        return;
    }

    public final CornerRadiuses$Dp getDefault() {
        CornerRadiuses$Dp.access$getDefault$cp();
        return CornerRadiuses$Dp.access$getDefault$cp(..);
    }

    public final CornerRadiuses$Dp getZero() {
        CornerRadiuses$Dp.access$getZero$cp();
        return CornerRadiuses$Dp.access$getZero$cp(..);
    }

    public final KSerializer serializer() {
        return CornerRadiuses$Dp$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.CornerRadiuses$Percentage
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class CornerRadiuses$Percentage {
    public static final CornerRadiuses$Percentage$Companion Companion;
    private final int bottomLeading;
    private final int bottomTrailing;
    private final int topLeading;
    private final int topTrailing;

    static <clinit>() {
        new CornerRadiuses$Percentage$Companion(0);
        Companion = new CornerRadiuses$Percentage$Companion(..);
        return;
    }

    public CornerRadiuses$Percentage(int p0) {
        new CornerRadiuses$Percentage(p0, p0, p0, p0);
        return;
    }

    public CornerRadiuses$Percentage(int p0, int p1, int p2, int p3) {
        new Object();
        topLeading = p0;
        topTrailing = p1;
        bottomLeading = p2;
        bottomTrailing = p3;
        return;
    }

    public CornerRadiuses$Percentage(int p0, int p1, int p2, int p3, int p4, ih5 p5) {
        if (if-ne(15, p5)) goto L_12;
        new Object();
        topLeading = p1;
        topTrailing = p2;
        bottomLeading = p3;
        bottomTrailing = p4;
        return;
      L_12:
        CornerRadiuses$Percentage$$serializer.getDescriptor();
        de4.H(p0, 15, CornerRadiuses$Percentage$$serializer.getDescriptor(..));
        throw 0;
    }

    public static void getBottomLeading$annotations() {
        return;
    }

    public static void getBottomTrailing$annotations() {
        return;
    }

    public static void getTopLeading$annotations() {
        return;
    }

    public static void getTopTrailing$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CornerRadiuses$Percentage p0, lp0 p1, SerialDescriptor p2) {
        p1.N(0, topLeading, p2);
        p1.N(1, topTrailing, p2);
        p1.N(2, bottomLeading, p2);
        p1.N(3, bottomTrailing, p2);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(topLeading, topLeading)) goto L_13;
        return 0;
      L_13:
        if (if-eq(topTrailing, topTrailing)) goto L_1a;
        return 0;
      L_1a:
        if (if-eq(bottomLeading, bottomLeading)) goto L_21;
        return 0;
      L_21:
        if (if-eq(bottomTrailing, bottomTrailing)) goto L_28;
        return 0;
      L_28:
        return 1;
    }

    public final int getBottomLeading() {
        return bottomLeading;
    }

    public final int getBottomTrailing() {
        return bottomTrailing;
    }

    public final int getTopLeading() {
        return topLeading;
    }

    public final int getTopTrailing() {
        return topTrailing;
    }

    public int hashCode() {
        return topLeading;
    }

    public String toString() {
        new StringBuilder("Percentage(topLeading=");
        new StringBuilder(..).append(topLeading);
        new StringBuilder(..).append(", topTrailing=");
        new StringBuilder(..).append(topTrailing);
        new StringBuilder(..).append(", bottomLeading=");
        new StringBuilder(..).append(bottomLeading);
        new StringBuilder(..).append(", bottomTrailing=");
        db0.l(new StringBuilder(..), bottomTrailing, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.CornerRadiuses$Percentage$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class CornerRadiuses$Percentage$$serializer {
    public static final CornerRadiuses$Percentage$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CornerRadiuses$Percentage$$serializer();
        INSTANCE = new CornerRadiuses$Percentage$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.CornerRadiuses.Percentage", new CornerRadiuses$Percentage$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("top_leading", 0);
        PluginGeneratedSerialDescriptor.j("top_trailing", 0);
        PluginGeneratedSerialDescriptor.j("bottom_leading", 0);
        PluginGeneratedSerialDescriptor.j("bottom_trailing", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CornerRadiuses$Percentage$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 4;
    }

    public CornerRadiuses$Percentage deserialize(Decoder p0) {
        p0.getClass();
        CornerRadiuses$Percentage$$serializer.getDescriptor();
        p0.a(CornerRadiuses$Percentage$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_49;
        Decoder.a(..).u(CornerRadiuses$Percentage$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_47;
        if (if-eqz(kp0.u(..))) goto L_40;
        if (if-eq(kp0.u(..), 1)) goto L_39;
        if (if-eq(kp0.u(..), 2)) goto L_32;
        if (if-ne(kp0.u(..), 3)) goto L_2d;
        Decoder.a(..).n(CornerRadiuses$Percentage$$serializer.getDescriptor(..), 3);
      L_2d:
        l61.f(kp0.u(..));
        return 0;
      L_32:
        Decoder.a(..).n(0, 2);
      L_39:
        Decoder.a(..).n(0, 1);
      L_40:
        Decoder.a(..).n(0, 0);
      L_47:
      L_49:
        Decoder.a(..).b(0);
        new CornerRadiuses$Percentage(0, kp0.n(..), kp0.n(..), kp0.n(..), kp0.n(..), 0);
        return new CornerRadiuses$Percentage(..);
    }

    public Object deserialize(Decoder p0) {
        CornerRadiuses$Percentage$$serializer.deserialize(p0);
        return CornerRadiuses$Percentage$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CornerRadiuses$Percentage$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CornerRadiuses$Percentage p1) {
        p0.getClass();
        p1.getClass();
        CornerRadiuses$Percentage$$serializer.getDescriptor();
        p0.a(CornerRadiuses$Percentage$$serializer.getDescriptor(..));
        CornerRadiuses$Percentage.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CornerRadiuses$Percentage$$serializer.getDescriptor(..));
        Encoder.a(..).b(CornerRadiuses$Percentage$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CornerRadiuses$Percentage$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.CornerRadiuses$Percentage$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class CornerRadiuses$Percentage$Companion {
    private CornerRadiuses$Percentage$Companion() {
        new Object();
        return;
    }

    public CornerRadiuses$Percentage$Companion(DefaultConstructorMarker p0) {
        new CornerRadiuses$Percentage$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CornerRadiuses$Percentage$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Dimension$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Dimension$Companion {
    static final Dimension$Companion $$INSTANCE;

    static <clinit>() {
        new Dimension$Companion();
        $$INSTANCE = new Dimension$Companion(..);
        return;
    }

    private Dimension$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        f35.a.getOrCreateKotlinClass(Dimension.class);
        f35.a.getOrCreateKotlinClass(Dimension$Horizontal.class);
        f35.a.getOrCreateKotlinClass(Dimension$Vertical.class);
        f35.a.getOrCreateKotlinClass(Dimension$ZLayer.class);
        new ke5("com.revenuecat.purchases.paywalls.components.properties.Dimension", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), 3, 2);
        return new ke5(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Dimension$Horizontal
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Dimension$Horizontal {
    public static final Dimension$Horizontal$Companion Companion;
    private final VerticalAlignment alignment;
    private final FlexDistribution distribution;

    static <clinit>() {
        new Dimension$Horizontal$Companion(0);
        Companion = new Dimension$Horizontal$Companion(..);
        return;
    }

    public Dimension$Horizontal(int p0, VerticalAlignment p1, FlexDistribution p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        alignment = p1;
        distribution = p2;
        return;
      L_d:
        Dimension$Horizontal$$serializer.getDescriptor();
        de4.H(p0, 3, Dimension$Horizontal$$serializer.getDescriptor(..));
        throw 0;
    }

    public Dimension$Horizontal(VerticalAlignment p0, FlexDistribution p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        alignment = p0;
        distribution = p1;
        return;
    }

    public static Dimension$Horizontal copy$default(Dimension$Horizontal p0, VerticalAlignment p1, FlexDistribution p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(alignment, distribution);
        return Dimension$Horizontal.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(Dimension$Horizontal p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, VerticalAlignmentDeserializer.INSTANCE, alignment);
        p1.V(p2, 1, FlexDistributionDeserializer.INSTANCE, distribution);
        return;
    }

    public final VerticalAlignment component1() {
        return alignment;
    }

    public final FlexDistribution component2() {
        return distribution;
    }

    public final Dimension$Horizontal copy(VerticalAlignment p0, FlexDistribution p1) {
        p0.getClass();
        p1.getClass();
        new Dimension$Horizontal(p0, p1);
        return new Dimension$Horizontal(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(alignment, alignment)) goto L_13;
        return 0;
      L_13:
        if (if-eq(distribution, distribution)) goto L_1a;
        return 0;
      L_1a:
        return 1;
    }

    public final VerticalAlignment getAlignment() {
        return alignment;
    }

    public final FlexDistribution getDistribution() {
        return distribution;
    }

    public int hashCode() {
        alignment.hashCode();
        distribution.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Horizontal(alignment=");
        new StringBuilder(..).append(alignment);
        new StringBuilder(..).append(", distribution=");
        new StringBuilder(..).append(distribution);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Dimension$Horizontal$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Dimension$Horizontal$$serializer {
    public static final Dimension$Horizontal$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Dimension$Horizontal$$serializer();
        INSTANCE = new Dimension$Horizontal$$serializer(..);
        new PluginGeneratedSerialDescriptor("horizontal", new Dimension$Horizontal$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("alignment", 0);
        PluginGeneratedSerialDescriptor.j("distribution", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Dimension$Horizontal$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public Dimension$Horizontal deserialize(Decoder p0) {
        p0.getClass();
        Dimension$Horizontal$$serializer.getDescriptor();
        p0.a(Dimension$Horizontal$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(Dimension$Horizontal$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).c0(Dimension$Horizontal$$serializer.getDescriptor(..), 1, FlexDistributionDeserializer.INSTANCE, 0);
      L_2a:
        l61.f(FlexDistributionDeserializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).c0(Dimension$Horizontal$$serializer.getDescriptor(..), 0, VerticalAlignmentDeserializer.INSTANCE, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(Dimension$Horizontal$$serializer.getDescriptor(..));
        new Dimension$Horizontal(0, kp0.c0(..), kp0.c0(..), 0);
        return new Dimension$Horizontal(..);
    }

    public Object deserialize(Decoder p0) {
        Dimension$Horizontal$$serializer.deserialize(p0);
        return Dimension$Horizontal$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Dimension$Horizontal$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Dimension$Horizontal p1) {
        p0.getClass();
        p1.getClass();
        Dimension$Horizontal$$serializer.getDescriptor();
        p0.a(Dimension$Horizontal$$serializer.getDescriptor(..));
        Dimension$Horizontal.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Dimension$Horizontal$$serializer.getDescriptor(..));
        Encoder.a(..).b(Dimension$Horizontal$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Dimension$Horizontal$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Dimension$Horizontal$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Dimension$Horizontal$Companion {
    private Dimension$Horizontal$Companion() {
        new Object();
        return;
    }

    public Dimension$Horizontal$Companion(DefaultConstructorMarker p0) {
        new Dimension$Horizontal$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Dimension$Horizontal$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Dimension$Vertical
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Dimension$Vertical {
    public static final Dimension$Vertical$Companion Companion;
    private final HorizontalAlignment alignment;
    private final FlexDistribution distribution;

    static <clinit>() {
        new Dimension$Vertical$Companion(0);
        Companion = new Dimension$Vertical$Companion(..);
        return;
    }

    public Dimension$Vertical(int p0, HorizontalAlignment p1, FlexDistribution p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        alignment = p1;
        distribution = p2;
        return;
      L_d:
        Dimension$Vertical$$serializer.getDescriptor();
        de4.H(p0, 3, Dimension$Vertical$$serializer.getDescriptor(..));
        throw 0;
    }

    public Dimension$Vertical(HorizontalAlignment p0, FlexDistribution p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        alignment = p0;
        distribution = p1;
        return;
    }

    public static Dimension$Vertical copy$default(Dimension$Vertical p0, HorizontalAlignment p1, FlexDistribution p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(alignment, distribution);
        return Dimension$Vertical.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(Dimension$Vertical p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, HorizontalAlignmentDeserializer.INSTANCE, alignment);
        p1.V(p2, 1, FlexDistributionDeserializer.INSTANCE, distribution);
        return;
    }

    public final HorizontalAlignment component1() {
        return alignment;
    }

    public final FlexDistribution component2() {
        return distribution;
    }

    public final Dimension$Vertical copy(HorizontalAlignment p0, FlexDistribution p1) {
        p0.getClass();
        p1.getClass();
        new Dimension$Vertical(p0, p1);
        return new Dimension$Vertical(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(alignment, alignment)) goto L_13;
        return 0;
      L_13:
        if (if-eq(distribution, distribution)) goto L_1a;
        return 0;
      L_1a:
        return 1;
    }

    public final HorizontalAlignment getAlignment() {
        return alignment;
    }

    public final FlexDistribution getDistribution() {
        return distribution;
    }

    public int hashCode() {
        alignment.hashCode();
        distribution.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Vertical(alignment=");
        new StringBuilder(..).append(alignment);
        new StringBuilder(..).append(", distribution=");
        new StringBuilder(..).append(distribution);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Dimension$Vertical$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Dimension$Vertical$$serializer {
    public static final Dimension$Vertical$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Dimension$Vertical$$serializer();
        INSTANCE = new Dimension$Vertical$$serializer(..);
        new PluginGeneratedSerialDescriptor("vertical", new Dimension$Vertical$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("alignment", 0);
        PluginGeneratedSerialDescriptor.j("distribution", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Dimension$Vertical$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public Dimension$Vertical deserialize(Decoder p0) {
        p0.getClass();
        Dimension$Vertical$$serializer.getDescriptor();
        p0.a(Dimension$Vertical$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(Dimension$Vertical$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).c0(Dimension$Vertical$$serializer.getDescriptor(..), 1, FlexDistributionDeserializer.INSTANCE, 0);
      L_2a:
        l61.f(FlexDistributionDeserializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).c0(Dimension$Vertical$$serializer.getDescriptor(..), 0, HorizontalAlignmentDeserializer.INSTANCE, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(Dimension$Vertical$$serializer.getDescriptor(..));
        new Dimension$Vertical(0, kp0.c0(..), kp0.c0(..), 0);
        return new Dimension$Vertical(..);
    }

    public Object deserialize(Decoder p0) {
        Dimension$Vertical$$serializer.deserialize(p0);
        return Dimension$Vertical$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Dimension$Vertical$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Dimension$Vertical p1) {
        p0.getClass();
        p1.getClass();
        Dimension$Vertical$$serializer.getDescriptor();
        p0.a(Dimension$Vertical$$serializer.getDescriptor(..));
        Dimension$Vertical.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Dimension$Vertical$$serializer.getDescriptor(..));
        Encoder.a(..).b(Dimension$Vertical$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Dimension$Vertical$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Dimension$Vertical$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Dimension$Vertical$Companion {
    private Dimension$Vertical$Companion() {
        new Object();
        return;
    }

    public Dimension$Vertical$Companion(DefaultConstructorMarker p0) {
        new Dimension$Vertical$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Dimension$Vertical$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Dimension$ZLayer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Dimension$ZLayer {
    public static final Dimension$ZLayer$Companion Companion;
    private final TwoDimensionalAlignment alignment;

    static <clinit>() {
        new Dimension$ZLayer$Companion(0);
        Companion = new Dimension$ZLayer$Companion(..);
        return;
    }

    public Dimension$ZLayer(int p0, TwoDimensionalAlignment p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        alignment = p1;
        return;
      L_b:
        Dimension$ZLayer$$serializer.getDescriptor();
        de4.H(p0, 1, Dimension$ZLayer$$serializer.getDescriptor(..));
        throw 0;
    }

    public Dimension$ZLayer(TwoDimensionalAlignment p0) {
        p0.getClass();
        new Object();
        alignment = p0;
        return;
    }

    public static Dimension$ZLayer copy$default(Dimension$ZLayer p0, TwoDimensionalAlignment p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(alignment);
        return Dimension$ZLayer.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(Dimension$ZLayer p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, TwoDimensionalAlignmentDeserializer.INSTANCE, alignment);
        return;
    }

    public final TwoDimensionalAlignment component1() {
        return alignment;
    }

    public final Dimension$ZLayer copy(TwoDimensionalAlignment p0) {
        p0.getClass();
        new Dimension$ZLayer(p0);
        return new Dimension$ZLayer(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(alignment, alignment)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public final TwoDimensionalAlignment getAlignment() {
        return alignment;
    }

    public int hashCode() {
        alignment.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ZLayer(alignment=");
        new StringBuilder(..).append(alignment);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Dimension$ZLayer$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Dimension$ZLayer$$serializer {
    public static final Dimension$ZLayer$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Dimension$ZLayer$$serializer();
        INSTANCE = new Dimension$ZLayer$$serializer(..);
        new PluginGeneratedSerialDescriptor("zlayer", new Dimension$ZLayer$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("alignment", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Dimension$ZLayer$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public Dimension$ZLayer deserialize(Decoder p0) {
        p0.getClass();
        Dimension$ZLayer$$serializer.getDescriptor();
        p0.a(Dimension$ZLayer$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(Dimension$ZLayer$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(Dimension$ZLayer$$serializer.getDescriptor(..), 0, TwoDimensionalAlignmentDeserializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(Dimension$ZLayer$$serializer.getDescriptor(..));
        new Dimension$ZLayer(1, kp0.c0(..), 0);
        return new Dimension$ZLayer(..);
    }

    public Object deserialize(Decoder p0) {
        Dimension$ZLayer$$serializer.deserialize(p0);
        return Dimension$ZLayer$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Dimension$ZLayer$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Dimension$ZLayer p1) {
        p0.getClass();
        p1.getClass();
        Dimension$ZLayer$$serializer.getDescriptor();
        p0.a(Dimension$ZLayer$$serializer.getDescriptor(..));
        Dimension$ZLayer.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Dimension$ZLayer$$serializer.getDescriptor(..));
        Encoder.a(..).b(Dimension$ZLayer$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Dimension$ZLayer$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Dimension$ZLayer$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Dimension$ZLayer$Companion {
    private Dimension$ZLayer$Companion() {
        new Object();
        return;
    }

    public Dimension$ZLayer$Companion(DefaultConstructorMarker p0) {
        new Dimension$ZLayer$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Dimension$ZLayer$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FitMode$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FitMode$Companion {
    private FitMode$Companion() {
        new Object();
        return;
    }

    public FitMode$Companion(DefaultConstructorMarker p0) {
        new FitMode$Companion();
        return;
    }

    public final KSerializer serializer() {
        return FitModeDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FlexDistribution$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FlexDistribution$Companion {
    private FlexDistribution$Companion() {
        new Object();
        return;
    }

    public FlexDistribution$Companion(DefaultConstructorMarker p0) {
        new FlexDistribution$Companion();
        return;
    }

    public final KSerializer serializer() {
        return FlexDistributionDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FontSize$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FontSize$Companion {
    private FontSize$Companion() {
        new Object();
        return;
    }

    public FontSize$Companion(DefaultConstructorMarker p0) {
        new FontSize$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        FontSize.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        FontSize$Companion.get$cachedSerializer();
        return FontSize$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FontSize$Companion$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class FontSize$Companion$1 extends Lambda {
    public static final FontSize$Companion$1 INSTANCE;

    static <clinit>() {
        new FontSize$Companion$1();
        INSTANCE = new FontSize$Companion$1(..);
        return;
    }

    public FontSize$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        FontSize$Companion$1.invoke();
        return FontSize$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        FontSize.values();
        db7.s("com.revenuecat.purchases.paywalls.components.properties.FontSize", FontSize.values(..), v0, v1);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FontStyle$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FontStyle$Companion {
    private FontStyle$Companion() {
        new Object();
        return;
    }

    public FontStyle$Companion(DefaultConstructorMarker p0) {
        new FontStyle$Companion();
        return;
    }

    public final KSerializer serializer() {
        return FontStyleDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FontStyleDeserializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class FontStyleDeserializer$1 extends Lambda {
    public static final FontStyleDeserializer$1 INSTANCE;

    static <clinit>() {
        new FontStyleDeserializer$1();
        INSTANCE = new FontStyleDeserializer$1(..);
        return;
    }

    public FontStyleDeserializer$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        FontStyleDeserializer$1.invoke(p0);
        return FontStyleDeserializer$1.invoke(..);
    }

    public final String invoke(FontStyle p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(FontStyleDeserializer$1$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_19;
        if (if-ne(FontStyleDeserializer$1$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_14;
        return "italic";
      L_14:
        ra0.d();
        return 0;
      L_19:
        return "normal";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FontWeight$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class FontWeight$Companion {
    private FontWeight$Companion() {
        new Object();
        return;
    }

    public FontWeight$Companion(DefaultConstructorMarker p0) {
        new FontWeight$Companion();
        return;
    }

    public final KSerializer serializer() {
        return FontWeightDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.FontWeightDeserializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class FontWeightDeserializer$1 extends Lambda {
    public static final FontWeightDeserializer$1 INSTANCE;

    static <clinit>() {
        new FontWeightDeserializer$1();
        INSTANCE = new FontWeightDeserializer$1(..);
        return;
    }

    public FontWeightDeserializer$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        FontWeightDeserializer$1.invoke(p0);
        return FontWeightDeserializer$1.invoke(..);
    }

    public final String invoke(FontWeight p0) {
        p0.getClass();
        p0.ordinal();
        ra0.d();
        return 0;
        return "black";
        return "extra_bold";
        return "bold";
        return "semibold";
        return "medium";
        return "regular";
        return "light";
        return "thin";
        return "extra_light";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.HorizontalAlignment$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class HorizontalAlignment$Companion {
    private HorizontalAlignment$Companion() {
        new Object();
        return;
    }

    public HorizontalAlignment$Companion(DefaultConstructorMarker p0) {
        new HorizontalAlignment$Companion();
        return;
    }

    public final KSerializer serializer() {
        return HorizontalAlignmentDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ImageUrls$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ImageUrls$$serializer {
    public static final ImageUrls$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ImageUrls$$serializer();
        INSTANCE = new ImageUrls$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.ImageUrls", new ImageUrls$$serializer(..), 5);
        PluginGeneratedSerialDescriptor.j("original", 0);
        PluginGeneratedSerialDescriptor.j("webp", 0);
        PluginGeneratedSerialDescriptor.j("webp_low_res", 0);
        PluginGeneratedSerialDescriptor.j("width", 0);
        PluginGeneratedSerialDescriptor.j("height", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ImageUrls$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 5;
    }

    public ImageUrls deserialize(Decoder p0) {
        p0.getClass();
        ImageUrls$$serializer.getDescriptor();
        p0.a(ImageUrls$$serializer.getDescriptor(..));
      L_15:
        if (if-eqz(1)) goto L_6d;
        Decoder.a(..).u(ImageUrls$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_6b;
        if (if-eqz(kp0.u(..))) goto L_5f;
        if (if-eq(kp0.u(..), 1)) goto L_53;
        if (if-eq(kp0.u(..), 2)) goto L_47;
        if (if-eq(kp0.u(..), 3)) goto L_3b;
        if (if-ne(kp0.u(..), 4)) goto L_37;
        Decoder.a(..).c0(ImageUrls$$serializer.getDescriptor(..), 4, yh6.a, 0);
      L_37:
        l61.f(kp0.c0(..));
        return 0;
      L_3b:
        Decoder.a(..).c0(ImageUrls$$serializer.getDescriptor(..), 4, yh6.a, 0);
      L_47:
        Decoder.a(..).c0(ImageUrls$$serializer.getDescriptor(..), 4, URLSerializer.INSTANCE, 0);
      L_53:
        Decoder.a(..).c0(ImageUrls$$serializer.getDescriptor(..), 1, URLSerializer.INSTANCE, 0);
      L_5f:
        Decoder.a(..).c0(ImageUrls$$serializer.getDescriptor(..), 0, URLSerializer.INSTANCE, 0);
      L_6b:
      L_6d:
        Decoder.a(..).b(ImageUrls$$serializer.getDescriptor(..));
        new ImageUrls(0, kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), 0, 0);
        return new ImageUrls(..);
    }

    public Object deserialize(Decoder p0) {
        ImageUrls$$serializer.deserialize(p0);
        return ImageUrls$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ImageUrls$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ImageUrls p1) {
        p0.getClass();
        p1.getClass();
        ImageUrls$$serializer.getDescriptor();
        p0.a(ImageUrls$$serializer.getDescriptor(..));
        ImageUrls.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ImageUrls$$serializer.getDescriptor(..));
        Encoder.a(..).b(ImageUrls$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ImageUrls$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ImageUrls$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ImageUrls$Companion {
    private ImageUrls$Companion() {
        new Object();
        return;
    }

    public ImageUrls$Companion(DefaultConstructorMarker p0) {
        new ImageUrls$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ImageUrls$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShape$Circle
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class MaskShape$Circle {
    private static final y63 $cachedSerializer$delegate;
    public static final MaskShape$Circle INSTANCE;

    static <clinit>() {
        new MaskShape$Circle();
        INSTANCE = new MaskShape$Circle(..);
        a.a(LazyThreadSafetyMode.e, MaskShape$Circle$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private MaskShape$Circle() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        MaskShape$Circle.get$cachedSerializer();
        return MaskShape$Circle.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShape$Circle$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class MaskShape$Circle$1 extends Lambda {
    public static final MaskShape$Circle$1 INSTANCE;

    static <clinit>() {
        new MaskShape$Circle$1();
        INSTANCE = new MaskShape$Circle$1(..);
        return;
    }

    public MaskShape$Circle$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MaskShape$Circle$1.invoke();
        return MaskShape$Circle$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.properties.MaskShape.Circle", MaskShape$Circle.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShape$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class MaskShape$Companion {
    static final MaskShape$Companion $$INSTANCE;

    static <clinit>() {
        new MaskShape$Companion();
        $$INSTANCE = new MaskShape$Companion(..);
        return;
    }

    private MaskShape$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        return MaskShapeDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShape$Concave
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class MaskShape$Concave {
    private static final y63 $cachedSerializer$delegate;
    public static final MaskShape$Concave INSTANCE;

    static <clinit>() {
        new MaskShape$Concave();
        INSTANCE = new MaskShape$Concave(..);
        a.a(LazyThreadSafetyMode.e, MaskShape$Concave$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private MaskShape$Concave() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        MaskShape$Concave.get$cachedSerializer();
        return MaskShape$Concave.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShape$Concave$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class MaskShape$Concave$1 extends Lambda {
    public static final MaskShape$Concave$1 INSTANCE;

    static <clinit>() {
        new MaskShape$Concave$1();
        INSTANCE = new MaskShape$Concave$1(..);
        return;
    }

    public MaskShape$Concave$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MaskShape$Concave$1.invoke();
        return MaskShape$Concave$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.properties.MaskShape.Concave", MaskShape$Concave.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShape$Convex
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class MaskShape$Convex {
    private static final y63 $cachedSerializer$delegate;
    public static final MaskShape$Convex INSTANCE;

    static <clinit>() {
        new MaskShape$Convex();
        INSTANCE = new MaskShape$Convex(..);
        a.a(LazyThreadSafetyMode.e, MaskShape$Convex$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private MaskShape$Convex() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        MaskShape$Convex.get$cachedSerializer();
        return MaskShape$Convex.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShape$Convex$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class MaskShape$Convex$1 extends Lambda {
    public static final MaskShape$Convex$1 INSTANCE;

    static <clinit>() {
        new MaskShape$Convex$1();
        INSTANCE = new MaskShape$Convex$1(..);
        return;
    }

    public MaskShape$Convex$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MaskShape$Convex$1.invoke();
        return MaskShape$Convex$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.properties.MaskShape.Convex", MaskShape$Convex.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShape$Rectangle
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class MaskShape$Rectangle {
    public static final MaskShape$Rectangle$Companion Companion;
    private final CornerRadiuses corners;

    static <clinit>() {
        new MaskShape$Rectangle$Companion(0);
        Companion = new MaskShape$Rectangle$Companion(..);
        return;
    }

    public MaskShape$Rectangle() {
        new MaskShape$Rectangle(0, 1, 0);
        return;
    }

    public MaskShape$Rectangle(int p0, CornerRadiuses p1, ih5 p2) {
        new Object();
        if (if-nez(p0)) goto L_b;
        corners = 0;
        return;
      L_b:
        corners = p1;
        return;
    }

    public MaskShape$Rectangle(CornerRadiuses p0) {
        new Object();
        corners = p0;
        return;
    }

    public MaskShape$Rectangle(CornerRadiuses p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new MaskShape$Rectangle(0);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(MaskShape$Rectangle p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(corners)) goto L_13;
      L_b:
        p1.A(p2, 0, CornerRadiusesSerializer.INSTANCE, corners);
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
        Intrinsics.c(corners, corners);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final CornerRadiuses getCorners() {
        return corners;
    }

    public int hashCode() {
        if (if-nez(corners)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Rectangle(corners=");
        new StringBuilder(..).append(corners);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShape$Rectangle$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class MaskShape$Rectangle$$serializer {
    public static final MaskShape$Rectangle$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new MaskShape$Rectangle$$serializer();
        INSTANCE = new MaskShape$Rectangle$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.MaskShape.Rectangle", new MaskShape$Rectangle$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("corners", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private MaskShape$Rectangle$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(CornerRadiusesSerializer.INSTANCE);
        return 1;
    }

    public MaskShape$Rectangle deserialize(Decoder p0) {
        p0.getClass();
        MaskShape$Rectangle$$serializer.getDescriptor();
        p0.a(MaskShape$Rectangle$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(MaskShape$Rectangle$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).a0(MaskShape$Rectangle$$serializer.getDescriptor(..), 0, CornerRadiusesSerializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(MaskShape$Rectangle$$serializer.getDescriptor(..));
        new MaskShape$Rectangle(1, kp0.a0(..), 0);
        return new MaskShape$Rectangle(..);
    }

    public Object deserialize(Decoder p0) {
        MaskShape$Rectangle$$serializer.deserialize(p0);
        return MaskShape$Rectangle$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return MaskShape$Rectangle$$serializer.descriptor;
    }

    public void serialize(Encoder p0, MaskShape$Rectangle p1) {
        p0.getClass();
        p1.getClass();
        MaskShape$Rectangle$$serializer.getDescriptor();
        p0.a(MaskShape$Rectangle$$serializer.getDescriptor(..));
        MaskShape$Rectangle.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), MaskShape$Rectangle$$serializer.getDescriptor(..));
        Encoder.a(..).b(MaskShape$Rectangle$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        MaskShape$Rectangle$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShape$Rectangle$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class MaskShape$Rectangle$Companion {
    private MaskShape$Rectangle$Companion() {
        new Object();
        return;
    }

    public MaskShape$Rectangle$Companion(DefaultConstructorMarker p0) {
        new MaskShape$Rectangle$Companion();
        return;
    }

    public final KSerializer serializer() {
        return MaskShape$Rectangle$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShapeDeserializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class MaskShapeDeserializer$1 extends Lambda {
    public static final MaskShapeDeserializer$1 INSTANCE;

    static <clinit>() {
        new MaskShapeDeserializer$1();
        INSTANCE = new MaskShapeDeserializer$1(..);
        return;
    }

    public MaskShapeDeserializer$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MaskShapeDeserializer$1.invoke();
        return MaskShapeDeserializer$1.invoke(..);
    }

    public final KSerializer invoke() {
        MaskShape$Rectangle.Companion.serializer();
        return MaskShape$Rectangle$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShapeDeserializer$2
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class MaskShapeDeserializer$2 extends Lambda {
    public static final MaskShapeDeserializer$2 INSTANCE;

    static <clinit>() {
        new MaskShapeDeserializer$2();
        INSTANCE = new MaskShapeDeserializer$2(..);
        return;
    }

    public MaskShapeDeserializer$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MaskShapeDeserializer$2.invoke();
        return MaskShapeDeserializer$2.invoke(..);
    }

    public final KSerializer invoke() {
        MaskShape$Concave.INSTANCE.serializer();
        return MaskShape$Concave.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShapeDeserializer$3
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class MaskShapeDeserializer$3 extends Lambda {
    public static final MaskShapeDeserializer$3 INSTANCE;

    static <clinit>() {
        new MaskShapeDeserializer$3();
        INSTANCE = new MaskShapeDeserializer$3(..);
        return;
    }

    public MaskShapeDeserializer$3() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MaskShapeDeserializer$3.invoke();
        return MaskShapeDeserializer$3.invoke(..);
    }

    public final KSerializer invoke() {
        MaskShape$Convex.INSTANCE.serializer();
        return MaskShape$Convex.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShapeDeserializer$4
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class MaskShapeDeserializer$4 extends Lambda {
    public static final MaskShapeDeserializer$4 INSTANCE;

    static <clinit>() {
        new MaskShapeDeserializer$4();
        INSTANCE = new MaskShapeDeserializer$4(..);
        return;
    }

    public MaskShapeDeserializer$4() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MaskShapeDeserializer$4.invoke();
        return MaskShapeDeserializer$4.invoke(..);
    }

    public final KSerializer invoke() {
        MaskShape$Circle.INSTANCE.serializer();
        return MaskShape$Circle.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.MaskShapeDeserializer$5
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class MaskShapeDeserializer$5 extends Lambda {
    public static final MaskShapeDeserializer$5 INSTANCE;

    static <clinit>() {
        new MaskShapeDeserializer$5();
        INSTANCE = new MaskShapeDeserializer$5(..);
        return;
    }

    public MaskShapeDeserializer$5() {
        new Lambda(1);
        return;
    }

    public final MaskShape invoke(String p0) {
        p0.getClass();
        new MaskShape$Rectangle(0, 1, 0);
        return new MaskShape$Rectangle(..);
    }

    public Object invoke(Object p0) {
        MaskShapeDeserializer$5.invoke(p0);
        return MaskShapeDeserializer$5.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Padding$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Padding$$serializer {
    public static final Padding$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Padding$$serializer();
        INSTANCE = new Padding$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.Padding", new Padding$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("top", 1);
        PluginGeneratedSerialDescriptor.j("bottom", 1);
        PluginGeneratedSerialDescriptor.j("leading", 1);
        PluginGeneratedSerialDescriptor.j("trailing", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Padding$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 4;
    }

    public Padding deserialize(Decoder p0) {
        p0.getClass();
        Padding$$serializer.getDescriptor();
        p0.a(Padding$$serializer.getDescriptor(..));
      L_17:
        if (if-eqz(1)) goto L_4d;
        Decoder.a(..).u(Padding$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4b;
        if (if-eqz(kp0.u(..))) goto L_44;
        if (if-eq(kp0.u(..), 1)) goto L_3d;
        if (if-eq(kp0.u(..), 2)) goto L_36;
        if (if-ne(kp0.u(..), 3)) goto L_31;
        Decoder.a(..).b0(Padding$$serializer.getDescriptor(..), 3);
      L_31:
        l61.f(kp0.u(..));
        return 0;
      L_36:
        Decoder.a(..).b0(0, 3);
      L_3d:
        Decoder.a(..).b0(0, 1);
      L_44:
        Decoder.a(..).b0(0, 0);
      L_4b:
      L_4d:
        Decoder.a(..).b(0);
        new Padding(0, kp0.b0(..), v9, kp0.b0(..), v11, kp0.b0(..), v13, kp0.b0(..), v15, 0);
        return new Padding(..);
    }

    public Object deserialize(Decoder p0) {
        Padding$$serializer.deserialize(p0);
        return Padding$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Padding$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Padding p1) {
        p0.getClass();
        p1.getClass();
        Padding$$serializer.getDescriptor();
        p0.a(Padding$$serializer.getDescriptor(..));
        Padding.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Padding$$serializer.getDescriptor(..));
        Encoder.a(..).b(Padding$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Padding$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Padding$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Padding$Companion {
    private Padding$Companion() {
        new Object();
        return;
    }

    public Padding$Companion(DefaultConstructorMarker p0) {
        new Padding$Companion();
        return;
    }

    public final Padding getDefault() {
        Padding.access$getDefault$cp();
        return Padding.access$getDefault$cp(..);
    }

    public final Padding getZero() {
        Padding.access$getZero$cp();
        return Padding.access$getZero$cp(..);
    }

    public final KSerializer serializer() {
        return Padding$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Shadow$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Shadow$$serializer {
    public static final Shadow$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Shadow$$serializer();
        INSTANCE = new Shadow$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.Shadow", new Shadow$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("color", 0);
        PluginGeneratedSerialDescriptor.j("radius", 0);
        PluginGeneratedSerialDescriptor.j("x", 0);
        PluginGeneratedSerialDescriptor.j("y", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Shadow$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 4;
    }

    public Shadow deserialize(Decoder p0) {
        p0.getClass();
        Shadow$$serializer.getDescriptor();
        p0.a(Shadow$$serializer.getDescriptor(..));
      L_18:
        if (if-eqz(1)) goto L_52;
        Decoder.a(..).u(Shadow$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_50;
        if (if-eqz(kp0.u(..))) goto L_44;
        if (if-eq(kp0.u(..), 1)) goto L_3d;
        if (if-eq(kp0.u(..), 2)) goto L_36;
        if (if-ne(kp0.u(..), 3)) goto L_32;
        Decoder.a(..).b0(Shadow$$serializer.getDescriptor(..), 3);
      L_32:
        l61.f(kp0.u(..));
        return 0;
      L_36:
        Decoder.a(..).b0(Shadow$$serializer.getDescriptor(..), 3);
      L_3d:
        Decoder.a(..).b0(Shadow$$serializer.getDescriptor(..), 1);
      L_44:
        Decoder.a(..).c0(Shadow$$serializer.getDescriptor(..), 0, ColorScheme$$serializer.INSTANCE, 0);
      L_50:
      L_52:
        Decoder.a(..).b(Shadow$$serializer.getDescriptor(..));
        new Shadow(0, kp0.c0(..), kp0.b0(..), v11, kp0.b0(..), v13, kp0.b0(..), v15, 0);
        return new Shadow(..);
    }

    public Object deserialize(Decoder p0) {
        Shadow$$serializer.deserialize(p0);
        return Shadow$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Shadow$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Shadow p1) {
        p0.getClass();
        p1.getClass();
        Shadow$$serializer.getDescriptor();
        p0.a(Shadow$$serializer.getDescriptor(..));
        Shadow.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Shadow$$serializer.getDescriptor(..));
        Encoder.a(..).b(Shadow$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Shadow$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Shadow$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Shadow$Companion {
    private Shadow$Companion() {
        new Object();
        return;
    }

    public Shadow$Companion(DefaultConstructorMarker p0) {
        new Shadow$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Shadow$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Shape$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Shape$Companion {
    static final Shape$Companion $$INSTANCE;
    private static final CornerRadiuses$Percentage pillCornerRadiuses;

    static <clinit>() {
        new Shape$Companion();
        $$INSTANCE = new Shape$Companion(..);
        new CornerRadiuses$Percentage(50);
        pillCornerRadiuses = new CornerRadiuses$Percentage(..);
        return;
    }

    private Shape$Companion() {
        new Object();
        return;
    }

    public static final CornerRadiuses$Percentage access$getPillCornerRadiuses$p() {
        return Shape$Companion.pillCornerRadiuses;
    }

    public final KSerializer serializer() {
        return ShapeDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Shape$DefaultImpls
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Shape$DefaultImpls {
    public static CornerRadiuses getCornerRadiuses(Shape p0) {
        Shape.access$getCornerRadiuses$jd(p0);
        return Shape.access$getCornerRadiuses$jd(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Shape$Pill
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Shape$Pill {
    private static final y63 $cachedSerializer$delegate;
    public static final Shape$Pill INSTANCE;

    static <clinit>() {
        new Shape$Pill();
        INSTANCE = new Shape$Pill(..);
        a.a(LazyThreadSafetyMode.e, Shape$Pill$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private Shape$Pill() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        Shape$Pill.get$cachedSerializer();
        return Shape$Pill.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Shape$Pill$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class Shape$Pill$1 extends Lambda {
    public static final Shape$Pill$1 INSTANCE;

    static <clinit>() {
        new Shape$Pill$1();
        INSTANCE = new Shape$Pill$1(..);
        return;
    }

    public Shape$Pill$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        Shape$Pill$1.invoke();
        return Shape$Pill$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.properties.Shape.Pill", Shape$Pill.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Shape$Rectangle
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Shape$Rectangle {
    public static final Shape$Rectangle$Companion Companion;
    private final CornerRadiuses corners;

    static <clinit>() {
        new Shape$Rectangle$Companion(0);
        Companion = new Shape$Rectangle$Companion(..);
        return;
    }

    public Shape$Rectangle() {
        new Shape$Rectangle(0, 1, 0);
        return;
    }

    public Shape$Rectangle(int p0, CornerRadiuses p1, ih5 p2) {
        new Object();
        if (if-nez(p0)) goto L_b;
        corners = 0;
        return;
      L_b:
        corners = p1;
        return;
    }

    public Shape$Rectangle(CornerRadiuses p0) {
        new Object();
        corners = p0;
        return;
    }

    public Shape$Rectangle(CornerRadiuses p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new Shape$Rectangle(0);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(Shape$Rectangle p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(corners)) goto L_13;
      L_b:
        p1.A(p2, 0, CornerRadiusesSerializer.INSTANCE, corners);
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
        Intrinsics.c(corners, corners);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final CornerRadiuses getCorners() {
        return corners;
    }

    public int hashCode() {
        if (if-nez(corners)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Rectangle(corners=");
        new StringBuilder(..).append(corners);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Shape$Rectangle$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Shape$Rectangle$$serializer {
    public static final Shape$Rectangle$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Shape$Rectangle$$serializer();
        INSTANCE = new Shape$Rectangle$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.Shape.Rectangle", new Shape$Rectangle$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("corners", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Shape$Rectangle$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(CornerRadiusesSerializer.INSTANCE);
        return 1;
    }

    public Shape$Rectangle deserialize(Decoder p0) {
        p0.getClass();
        Shape$Rectangle$$serializer.getDescriptor();
        p0.a(Shape$Rectangle$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(Shape$Rectangle$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).a0(Shape$Rectangle$$serializer.getDescriptor(..), 0, CornerRadiusesSerializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(Shape$Rectangle$$serializer.getDescriptor(..));
        new Shape$Rectangle(1, kp0.a0(..), 0);
        return new Shape$Rectangle(..);
    }

    public Object deserialize(Decoder p0) {
        Shape$Rectangle$$serializer.deserialize(p0);
        return Shape$Rectangle$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Shape$Rectangle$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Shape$Rectangle p1) {
        p0.getClass();
        p1.getClass();
        Shape$Rectangle$$serializer.getDescriptor();
        p0.a(Shape$Rectangle$$serializer.getDescriptor(..));
        Shape$Rectangle.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Shape$Rectangle$$serializer.getDescriptor(..));
        Encoder.a(..).b(Shape$Rectangle$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Shape$Rectangle$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Shape$Rectangle$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Shape$Rectangle$Companion {
    private Shape$Rectangle$Companion() {
        new Object();
        return;
    }

    public Shape$Rectangle$Companion(DefaultConstructorMarker p0) {
        new Shape$Rectangle$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Shape$Rectangle$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ShapeDeserializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class ShapeDeserializer$1 extends Lambda {
    public static final ShapeDeserializer$1 INSTANCE;

    static <clinit>() {
        new ShapeDeserializer$1();
        INSTANCE = new ShapeDeserializer$1(..);
        return;
    }

    public ShapeDeserializer$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ShapeDeserializer$1.invoke();
        return ShapeDeserializer$1.invoke(..);
    }

    public final KSerializer invoke() {
        Shape$Rectangle.Companion.serializer();
        return Shape$Rectangle$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ShapeDeserializer$2
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class ShapeDeserializer$2 extends Lambda {
    public static final ShapeDeserializer$2 INSTANCE;

    static <clinit>() {
        new ShapeDeserializer$2();
        INSTANCE = new ShapeDeserializer$2(..);
        return;
    }

    public ShapeDeserializer$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ShapeDeserializer$2.invoke();
        return ShapeDeserializer$2.invoke(..);
    }

    public final KSerializer invoke() {
        Shape$Pill.INSTANCE.serializer();
        return Shape$Pill.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ShapeDeserializer$3
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class ShapeDeserializer$3 extends Lambda {
    public static final ShapeDeserializer$3 INSTANCE;

    static <clinit>() {
        new ShapeDeserializer$3();
        INSTANCE = new ShapeDeserializer$3(..);
        return;
    }

    public ShapeDeserializer$3() {
        new Lambda(1);
        return;
    }

    public final Shape invoke(String p0) {
        p0.getClass();
        new Shape$Rectangle(0, 1, 0);
        return new Shape$Rectangle(..);
    }

    public Object invoke(Object p0) {
        ShapeDeserializer$3.invoke(p0);
        return ShapeDeserializer$3.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Size$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Size$$serializer {
    public static final Size$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Size$$serializer();
        INSTANCE = new Size$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.Size", new Size$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("width", 0);
        PluginGeneratedSerialDescriptor.j("height", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Size$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public Size deserialize(Decoder p0) {
        p0.getClass();
        Size$$serializer.getDescriptor();
        p0.a(Size$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(Size$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).c0(Size$$serializer.getDescriptor(..), 1, SizeConstraintDeserializer.INSTANCE, 0);
      L_2a:
        l61.f(SizeConstraintDeserializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).c0(Size$$serializer.getDescriptor(..), 0, SizeConstraintDeserializer.INSTANCE, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(Size$$serializer.getDescriptor(..));
        new Size(0, kp0.c0(..), kp0.c0(..), 0);
        return new Size(..);
    }

    public Object deserialize(Decoder p0) {
        Size$$serializer.deserialize(p0);
        return Size$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Size$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Size p1) {
        p0.getClass();
        p1.getClass();
        Size$$serializer.getDescriptor();
        p0.a(Size$$serializer.getDescriptor(..));
        Size.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Size$$serializer.getDescriptor(..));
        Encoder.a(..).b(Size$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Size$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.Size$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class Size$Companion {
    private Size$Companion() {
        new Object();
        return;
    }

    public Size$Companion(DefaultConstructorMarker p0) {
        new Size$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Size$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraint$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class SizeConstraint$Companion {
    static final SizeConstraint$Companion $$INSTANCE;

    static <clinit>() {
        new SizeConstraint$Companion();
        $$INSTANCE = new SizeConstraint$Companion(..);
        return;
    }

    private SizeConstraint$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        return SizeConstraintDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraint$Fill
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class SizeConstraint$Fill {
    private static final y63 $cachedSerializer$delegate;
    public static final SizeConstraint$Fill INSTANCE;

    static <clinit>() {
        new SizeConstraint$Fill();
        INSTANCE = new SizeConstraint$Fill(..);
        a.a(LazyThreadSafetyMode.e, SizeConstraint$Fill$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private SizeConstraint$Fill() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        SizeConstraint$Fill.get$cachedSerializer();
        return SizeConstraint$Fill.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraint$Fill$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class SizeConstraint$Fill$1 extends Lambda {
    public static final SizeConstraint$Fill$1 INSTANCE;

    static <clinit>() {
        new SizeConstraint$Fill$1();
        INSTANCE = new SizeConstraint$Fill$1(..);
        return;
    }

    public SizeConstraint$Fill$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SizeConstraint$Fill$1.invoke();
        return SizeConstraint$Fill$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.properties.SizeConstraint.Fill", SizeConstraint$Fill.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraint$Fit
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class SizeConstraint$Fit {
    public static final SizeConstraint$Fit$Companion Companion;
    private final uh6 default;

    static <clinit>() {
        new SizeConstraint$Fit$Companion(0);
        Companion = new SizeConstraint$Fit$Companion(..);
        return;
    }

    private SizeConstraint$Fit(int p0, uh6 p1, ih5 p2) {
        new Object();
        if (if-nez(p0)) goto L_b;
        default = 0;
        return;
      L_b:
        default = p1;
        return;
    }

    public SizeConstraint$Fit(int p0, uh6 p1, ih5 p2, DefaultConstructorMarker p3) {
        new SizeConstraint$Fit(p0, p1, p2);
        return;
    }

    private SizeConstraint$Fit(uh6 p0) {
        new Object();
        default = p0;
        return;
    }

    public SizeConstraint$Fit(uh6 p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_6;
      L_6:
        new SizeConstraint$Fit(0, 0);
        return;
    }

    public SizeConstraint$Fit(uh6 p0, DefaultConstructorMarker p1) {
        new SizeConstraint$Fit(p0);
        return;
    }

    public static void getDefault-0hXNFcg$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(SizeConstraint$Fit p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(default)) goto L_13;
      L_b:
        p1.A(p2, 0, yh6.a, default);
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
        Intrinsics.c(default, default);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final uh6 getDefault-0hXNFcg() {
        return default;
    }

    public int hashCode() {
        if (if-nez(default)) goto L_6;
        return 0;
      L_6:
        Integer.hashCode(d);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Fit(default=");
        new StringBuilder(..).append(default);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraint$Fit$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class SizeConstraint$Fit$$serializer {
    public static final SizeConstraint$Fit$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new SizeConstraint$Fit$$serializer();
        INSTANCE = new SizeConstraint$Fit$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.SizeConstraint.Fit", new SizeConstraint$Fit$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("default", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private SizeConstraint$Fit$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(yh6.a);
        return 1;
    }

    public SizeConstraint$Fit deserialize(Decoder p0) {
        p0.getClass();
        SizeConstraint$Fit$$serializer.getDescriptor();
        p0.a(SizeConstraint$Fit$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(SizeConstraint$Fit$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).a0(SizeConstraint$Fit$$serializer.getDescriptor(..), 0, yh6.a, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(SizeConstraint$Fit$$serializer.getDescriptor(..));
        new SizeConstraint$Fit(1, kp0.a0(..), 0, 0);
        return new SizeConstraint$Fit(..);
    }

    public Object deserialize(Decoder p0) {
        SizeConstraint$Fit$$serializer.deserialize(p0);
        return SizeConstraint$Fit$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return SizeConstraint$Fit$$serializer.descriptor;
    }

    public void serialize(Encoder p0, SizeConstraint$Fit p1) {
        p0.getClass();
        p1.getClass();
        SizeConstraint$Fit$$serializer.getDescriptor();
        p0.a(SizeConstraint$Fit$$serializer.getDescriptor(..));
        SizeConstraint$Fit.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), SizeConstraint$Fit$$serializer.getDescriptor(..));
        Encoder.a(..).b(SizeConstraint$Fit$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        SizeConstraint$Fit$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraint$Fit$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class SizeConstraint$Fit$Companion {
    private SizeConstraint$Fit$Companion() {
        new Object();
        return;
    }

    public SizeConstraint$Fit$Companion(DefaultConstructorMarker p0) {
        new SizeConstraint$Fit$Companion();
        return;
    }

    public final KSerializer serializer() {
        return SizeConstraint$Fit$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraint$Fixed
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class SizeConstraint$Fixed {
    public static final SizeConstraint$Fixed$Companion Companion;
    private final int value;

    static <clinit>() {
        new SizeConstraint$Fixed$Companion(0);
        Companion = new SizeConstraint$Fixed$Companion(..);
        return;
    }

    private SizeConstraint$Fixed(int p0) {
        new Object();
        value = p0;
        return;
    }

    public SizeConstraint$Fixed(int p0, DefaultConstructorMarker p1) {
        new SizeConstraint$Fixed(p0);
        return;
    }

    private SizeConstraint$Fixed(int p0, uh6 p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_d;
        new Object();
        value = d;
        return;
      L_d:
        SizeConstraint$Fixed$$serializer.getDescriptor();
        de4.H(d, 1, SizeConstraint$Fixed$$serializer.getDescriptor(..));
        throw 0;
    }

    public SizeConstraint$Fixed(int p0, uh6 p1, ih5 p2, DefaultConstructorMarker p3) {
        new SizeConstraint$Fixed(p0, p1, p2);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(SizeConstraint$Fixed p0, lp0 p1, SerialDescriptor p2) {
        uh6.b(value);
        p1.V(p2, 0, yh6.a, uh6.b(..));
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(value, value)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public final int getValue-pVg5ArA() {
        return value;
    }

    public int hashCode() {
        return value;
    }

    public String toString() {
        new StringBuilder("Fixed(value=");
        uh6.c(value);
        new StringBuilder(..).append(uh6.c(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraint$Fixed$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class SizeConstraint$Fixed$$serializer {
    public static final SizeConstraint$Fixed$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new SizeConstraint$Fixed$$serializer();
        INSTANCE = new SizeConstraint$Fixed$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.SizeConstraint.Fixed", new SizeConstraint$Fixed$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private SizeConstraint$Fixed$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public SizeConstraint$Fixed deserialize(Decoder p0) {
        p0.getClass();
        SizeConstraint$Fixed$$serializer.getDescriptor();
        p0.a(SizeConstraint$Fixed$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(SizeConstraint$Fixed$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(SizeConstraint$Fixed$$serializer.getDescriptor(..), 0, yh6.a, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(SizeConstraint$Fixed$$serializer.getDescriptor(..));
        new SizeConstraint$Fixed(1, kp0.c0(..), 0, 0);
        return new SizeConstraint$Fixed(..);
    }

    public Object deserialize(Decoder p0) {
        SizeConstraint$Fixed$$serializer.deserialize(p0);
        return SizeConstraint$Fixed$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return SizeConstraint$Fixed$$serializer.descriptor;
    }

    public void serialize(Encoder p0, SizeConstraint$Fixed p1) {
        p0.getClass();
        p1.getClass();
        SizeConstraint$Fixed$$serializer.getDescriptor();
        p0.a(SizeConstraint$Fixed$$serializer.getDescriptor(..));
        SizeConstraint$Fixed.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), SizeConstraint$Fixed$$serializer.getDescriptor(..));
        Encoder.a(..).b(SizeConstraint$Fixed$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        SizeConstraint$Fixed$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraint$Fixed$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class SizeConstraint$Fixed$Companion {
    private SizeConstraint$Fixed$Companion() {
        new Object();
        return;
    }

    public SizeConstraint$Fixed$Companion(DefaultConstructorMarker p0) {
        new SizeConstraint$Fixed$Companion();
        return;
    }

    public final KSerializer serializer() {
        return SizeConstraint$Fixed$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraintDeserializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class SizeConstraintDeserializer$1 extends Lambda {
    public static final SizeConstraintDeserializer$1 INSTANCE;

    static <clinit>() {
        new SizeConstraintDeserializer$1();
        INSTANCE = new SizeConstraintDeserializer$1(..);
        return;
    }

    public SizeConstraintDeserializer$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SizeConstraintDeserializer$1.invoke();
        return SizeConstraintDeserializer$1.invoke(..);
    }

    public final KSerializer invoke() {
        SizeConstraint$Fit.Companion.serializer();
        return SizeConstraint$Fit$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraintDeserializer$2
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class SizeConstraintDeserializer$2 extends Lambda {
    public static final SizeConstraintDeserializer$2 INSTANCE;

    static <clinit>() {
        new SizeConstraintDeserializer$2();
        INSTANCE = new SizeConstraintDeserializer$2(..);
        return;
    }

    public SizeConstraintDeserializer$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SizeConstraintDeserializer$2.invoke();
        return SizeConstraintDeserializer$2.invoke(..);
    }

    public final KSerializer invoke() {
        SizeConstraint$Fill.INSTANCE.serializer();
        return SizeConstraint$Fill.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraintDeserializer$3
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class SizeConstraintDeserializer$3 extends Lambda {
    public static final SizeConstraintDeserializer$3 INSTANCE;

    static <clinit>() {
        new SizeConstraintDeserializer$3();
        INSTANCE = new SizeConstraintDeserializer$3(..);
        return;
    }

    public SizeConstraintDeserializer$3() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SizeConstraintDeserializer$3.invoke();
        return SizeConstraintDeserializer$3.invoke(..);
    }

    public final KSerializer invoke() {
        SizeConstraint$Fixed.Companion.serializer();
        return SizeConstraint$Fixed$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.SizeConstraintDeserializer$4
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

final class SizeConstraintDeserializer$4 extends Lambda {
    public static final SizeConstraintDeserializer$4 INSTANCE;

    static <clinit>() {
        new SizeConstraintDeserializer$4();
        INSTANCE = new SizeConstraintDeserializer$4(..);
        return;
    }

    public SizeConstraintDeserializer$4() {
        new Lambda(1);
        return;
    }

    public final SizeConstraint invoke(String p0) {
        p0.getClass();
        new SizeConstraint$Fit(0, 1, 0);
        return new SizeConstraint$Fit(..);
    }

    public Object invoke(Object p0) {
        SizeConstraintDeserializer$4.invoke(p0);
        return SizeConstraintDeserializer$4.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ThemeImageUrls$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ThemeImageUrls$$serializer {
    public static final ThemeImageUrls$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ThemeImageUrls$$serializer();
        INSTANCE = new ThemeImageUrls$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.ThemeImageUrls", new ThemeImageUrls$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("light", 0);
        PluginGeneratedSerialDescriptor.j("dark", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ThemeImageUrls$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(ImageUrls$$serializer.INSTANCE);
        return 2;
    }

    public ThemeImageUrls deserialize(Decoder p0) {
        p0.getClass();
        ThemeImageUrls$$serializer.getDescriptor();
        p0.a(ThemeImageUrls$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(ThemeImageUrls$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).a0(ThemeImageUrls$$serializer.getDescriptor(..), 1, ImageUrls$$serializer.INSTANCE, 0);
      L_2a:
        l61.f(ImageUrls$$serializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).c0(ThemeImageUrls$$serializer.getDescriptor(..), 0, ImageUrls$$serializer.INSTANCE, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(ThemeImageUrls$$serializer.getDescriptor(..));
        new ThemeImageUrls(0, kp0.c0(..), kp0.a0(..), 0);
        return new ThemeImageUrls(..);
    }

    public Object deserialize(Decoder p0) {
        ThemeImageUrls$$serializer.deserialize(p0);
        return ThemeImageUrls$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ThemeImageUrls$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ThemeImageUrls p1) {
        p0.getClass();
        p1.getClass();
        ThemeImageUrls$$serializer.getDescriptor();
        p0.a(ThemeImageUrls$$serializer.getDescriptor(..));
        ThemeImageUrls.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ThemeImageUrls$$serializer.getDescriptor(..));
        Encoder.a(..).b(ThemeImageUrls$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ThemeImageUrls$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ThemeImageUrls$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ThemeImageUrls$Companion {
    private ThemeImageUrls$Companion() {
        new Object();
        return;
    }

    public ThemeImageUrls$Companion(DefaultConstructorMarker p0) {
        new ThemeImageUrls$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ThemeImageUrls$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ThemeVideoUrls$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ThemeVideoUrls$$serializer {
    public static final ThemeVideoUrls$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ThemeVideoUrls$$serializer();
        INSTANCE = new ThemeVideoUrls$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.ThemeVideoUrls", new ThemeVideoUrls$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("light", 0);
        PluginGeneratedSerialDescriptor.j("dark", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ThemeVideoUrls$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(VideoUrls$$serializer.INSTANCE);
        return 2;
    }

    public ThemeVideoUrls deserialize(Decoder p0) {
        p0.getClass();
        ThemeVideoUrls$$serializer.getDescriptor();
        p0.a(ThemeVideoUrls$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(ThemeVideoUrls$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).a0(ThemeVideoUrls$$serializer.getDescriptor(..), 1, VideoUrls$$serializer.INSTANCE, 0);
      L_2a:
        l61.f(VideoUrls$$serializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).c0(ThemeVideoUrls$$serializer.getDescriptor(..), 0, VideoUrls$$serializer.INSTANCE, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(ThemeVideoUrls$$serializer.getDescriptor(..));
        new ThemeVideoUrls(0, kp0.c0(..), kp0.a0(..), 0);
        return new ThemeVideoUrls(..);
    }

    public Object deserialize(Decoder p0) {
        ThemeVideoUrls$$serializer.deserialize(p0);
        return ThemeVideoUrls$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ThemeVideoUrls$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ThemeVideoUrls p1) {
        p0.getClass();
        p1.getClass();
        ThemeVideoUrls$$serializer.getDescriptor();
        p0.a(ThemeVideoUrls$$serializer.getDescriptor(..));
        ThemeVideoUrls.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ThemeVideoUrls$$serializer.getDescriptor(..));
        Encoder.a(..).b(ThemeVideoUrls$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ThemeVideoUrls$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.ThemeVideoUrls$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class ThemeVideoUrls$Companion {
    private ThemeVideoUrls$Companion() {
        new Object();
        return;
    }

    public ThemeVideoUrls$Companion(DefaultConstructorMarker p0) {
        new ThemeVideoUrls$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ThemeVideoUrls$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.TwoDimensionalAlignment$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class TwoDimensionalAlignment$Companion {
    private TwoDimensionalAlignment$Companion() {
        new Object();
        return;
    }

    public TwoDimensionalAlignment$Companion(DefaultConstructorMarker p0) {
        new TwoDimensionalAlignment$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TwoDimensionalAlignmentDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.VerticalAlignment$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class VerticalAlignment$Companion {
    private VerticalAlignment$Companion() {
        new Object();
        return;
    }

    public VerticalAlignment$Companion(DefaultConstructorMarker p0) {
        new VerticalAlignment$Companion();
        return;
    }

    public final KSerializer serializer() {
        return VerticalAlignmentDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.VideoUrls$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class VideoUrls$$serializer {
    public static final VideoUrls$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new VideoUrls$$serializer();
        INSTANCE = new VideoUrls$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.properties.VideoUrls", new VideoUrls$$serializer(..), 6);
        PluginGeneratedSerialDescriptor.j("width", 0);
        PluginGeneratedSerialDescriptor.j("height", 0);
        PluginGeneratedSerialDescriptor.j("url", 0);
        PluginGeneratedSerialDescriptor.j("checksum", 1);
        PluginGeneratedSerialDescriptor.j("url_low_res", 1);
        PluginGeneratedSerialDescriptor.j("checksum_low_res", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private VideoUrls$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(Checksum$$serializer.INSTANCE);
        np3.H(URLSerializer.INSTANCE);
        np3.H(Checksum$$serializer.INSTANCE);
        return 6;
    }

    public VideoUrls deserialize(Decoder p0) {
        p0.getClass();
        VideoUrls$$serializer.getDescriptor();
        p0.a(VideoUrls$$serializer.getDescriptor(..));
      L_16:
        if (if-eqz(1)) goto L_71;
        Decoder.a(..).u(VideoUrls$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(VideoUrls$$serializer.getDescriptor(..), 5, Checksum$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(VideoUrls$$serializer.getDescriptor(..), 4, URLSerializer.INSTANCE, 0);
        Decoder.a(..).a0(VideoUrls$$serializer.getDescriptor(..), 3, Checksum$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(VideoUrls$$serializer.getDescriptor(..), 2, URLSerializer.INSTANCE, 0);
        Decoder.a(..).c0(VideoUrls$$serializer.getDescriptor(..), 1, yh6.a, 0);
        Decoder.a(..).c0(VideoUrls$$serializer.getDescriptor(..), 0, yh6.a, 0);
      L_71:
        Decoder.a(..).b(VideoUrls$$serializer.getDescriptor(..));
        new VideoUrls(0, kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0, 0);
        return new VideoUrls(..);
    }

    public Object deserialize(Decoder p0) {
        VideoUrls$$serializer.deserialize(p0);
        return VideoUrls$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return VideoUrls$$serializer.descriptor;
    }

    public void serialize(Encoder p0, VideoUrls p1) {
        p0.getClass();
        p1.getClass();
        VideoUrls$$serializer.getDescriptor();
        p0.a(VideoUrls$$serializer.getDescriptor(..));
        VideoUrls.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), VideoUrls$$serializer.getDescriptor(..));
        Encoder.a(..).b(VideoUrls$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        VideoUrls$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.properties.VideoUrls$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components.properties;

public final class VideoUrls$Companion {
    private VideoUrls$Companion() {
        new Object();
        return;
    }

    public VideoUrls$Companion(DefaultConstructorMarker p0) {
        new VideoUrls$Companion();
        return;
    }

    public final KSerializer serializer() {
        return VideoUrls$$serializer.INSTANCE;
    }

}

