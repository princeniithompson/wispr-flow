// Package bundle: com.revenuecat.purchases.utils.serializers (13 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.DateSerializer
// ============================================================
package com.revenuecat.purchases.utils.serializers;

public final class DateSerializer {
    public static final DateSerializer INSTANCE;

    static <clinit>() {
        new DateSerializer();
        INSTANCE = new DateSerializer(..);
        return;
    }

    private DateSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        DateSerializer.deserialize(p0);
        return DateSerializer.deserialize(..);
    }

    public Date deserialize(Decoder p0) {
        p0.getClass();
        p0.q();
        new Date(Decoder.q(..), v1);
        return new Date(..);
    }

    public SerialDescriptor getDescriptor() {
        vb4.c("Date", at4.h);
        return vb4.c(..);
    }

    public void serialize(Encoder p0, Object p1) {
        DateSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, Date p1) {
        p0.getClass();
        p1.getClass();
        p1.getTime();
        p0.z(Date.getTime(..), v1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.EmptyObjectToNullSerializer
// ============================================================
package com.revenuecat.purchases.utils.serializers;

public abstract class EmptyObjectToNullSerializer {
    private final KSerializer delegate;
    private final SerialDescriptor descriptor;
    private final boolean resilient;

    public EmptyObjectToNullSerializer(KSerializer p0, boolean p1) {
        p0.getClass();
        new Object();
        delegate = p0;
        resilient = p1;
        p0.getDescriptor();
        descriptor = kh5.getDescriptor(..);
        return;
    }

    public EmptyObjectToNullSerializer(KSerializer p0, boolean p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new EmptyObjectToNullSerializer(p0, 1);
        return;
    }

    public Object deserialize(Decoder p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_c;
      L_c:
      L_d:
        if (if-nez(0)) goto L_16;
        delegate.deserialize(p0);
        return KSerializer.deserialize(..);
      L_16:
        0.k();
        if (if-eqz(v2)) goto L_48;
        d.isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_2a;
      L_2a:
        if (if-eqz(resilient)) goto L_3b;
        0.d();
        qv2.d(..).a(delegate, qv2.k(..));
        return xu2.a(..);
      L_3b:
        qv2.d(..).d();
        qv2.d(..).a(delegate, qv2.k(..));
        return xu2.a(..);
      L_48:
        return 0;
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_a;
        delegate.serialize(p0, p1);
      L_a:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.EnumDeserializerWithDefault
// ============================================================
package com.revenuecat.purchases.utils.serializers;

public abstract class EnumDeserializerWithDefault {
    private final Enum defaultValue;
    private final SerialDescriptor descriptor;
    private final String enumName;
    private final Map valuesByType;

    public EnumDeserializerWithDefault(Enum p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        p0.getClass();
        Object.getClass(..).getEnumConstants();
        Class.getEnumConstants(..).getClass();
        um3.a(v1);
        if (if-ge(um3.a(..), 16)) goto L_1b;
      L_1b:
        new LinkedHashMap(16);
      L_22:
        if (if-ge(0, 16)) goto L_30;
        p1.invoke(v4);
        new LinkedHashMap(..).put(Function1.invoke(..), v4);
      L_30:
        new EnumDeserializerWithDefault(new LinkedHashMap(..), p0);
        return;
    }

    public EnumDeserializerWithDefault(Enum p0, Function1 p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        new EnumDeserializerWithDefault(p0, EnumDeserializerWithDefault$1.INSTANCE);
        return;
    }

    public EnumDeserializerWithDefault(Map p0, Enum p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        valuesByType = p0;
        defaultValue = p1;
        p1.getClass();
        Object.getClass(..).getSimpleName();
        enumName = Class.getSimpleName(..);
        vb4.c(Class.getSimpleName(..), at4.j);
        descriptor = vb4.c(..);
        return;
    }

    public Enum deserialize(Decoder p0) {
        p0.getClass();
        p0.S();
        Map.get(Decoder.S(..));
        if (if-nez(Map.get(..))) goto L_14;
        return defaultValue;
      L_14:
        return Map.get(..);
    }

    public Object deserialize(Decoder p0) {
        EnumDeserializerWithDefault.deserialize(p0);
        return EnumDeserializerWithDefault.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(Encoder p0, Enum p1) {
        p0.getClass();
        p1.getClass();
        new Error("Serialization is not implemented because it is not needed.");
        throw new Error(..);
    }

    public void serialize(Encoder p0, Object p1) {
        EnumDeserializerWithDefault.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.GoogleListSerializer
// ============================================================
package com.revenuecat.purchases.utils.serializers;

public final class GoogleListSerializer {
    public static final GoogleListSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new GoogleListSerializer();
        INSTANCE = new GoogleListSerializer(..);
        vb4.c("GoogleList", at4.j);
        descriptor = vb4.c(..);
        return;
    }

    private GoogleListSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        GoogleListSerializer.deserialize(p0);
        return GoogleListSerializer.deserialize(..);
    }

    public List deserialize(Decoder p0) {
        p0.getClass();
        if (if-eqz(this)) goto L_b;
      L_b:
      L_c:
        if (if-eqz(0)) goto L_53;
        0.k();
        vv2.h(qv2.k(..));
        c.get("google");
        if (if-eqz(c.get(..))) goto L_24;
        vv2.g(c.get(..));
      L_24:
        if (if-eqz(vv2.g(..))) goto L_50;
        ok0.p(vv2.g(..), 10);
        new ArrayList(ok0.p(..));
        d.iterator();
      L_37:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4f;
        List.iterator(..).next();
        vv2.i(Iterator.next(..));
        d.a();
        new ArrayList(..).add(d.a(..));
      L_4f:
        return new ArrayList(..);
      L_50:
        return EmptyList.d;
      L_53:
        ra0.p("This serializer can be used only with JSON format");
        return d.a(..);
    }

    public SerialDescriptor getDescriptor() {
        return GoogleListSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        GoogleListSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, List p1) {
        p0.getClass();
        p1.getClass();
        new UnsupportedOperationException("Serialization is not supported");
        throw new UnsupportedOperationException(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.ISO8601DateSerializer
// ============================================================
package com.revenuecat.purchases.utils.serializers;

public final class ISO8601DateSerializer {
    public static final ISO8601DateSerializer INSTANCE;

    static <clinit>() {
        new ISO8601DateSerializer();
        INSTANCE = new ISO8601DateSerializer(..);
        return;
    }

    private ISO8601DateSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        ISO8601DateSerializer.deserialize(p0);
        return ISO8601DateSerializer.deserialize(..);
    }

    public Date deserialize(Decoder p0) {
        p0.getClass();
        p0.S();
        Iso8601Utils.parse(Decoder.S(..));
        Iso8601Utils.parse(..).getClass();
        return Iso8601Utils.parse(..);
    }

    public SerialDescriptor getDescriptor() {
        vb4.c("ISO8601Date", at4.j);
        return vb4.c(..);
    }

    public void serialize(Encoder p0, Object p1) {
        ISO8601DateSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, Date p1) {
        p0.getClass();
        p1.getClass();
        Iso8601Utils.format(p1);
        Iso8601Utils.format(..).getClass();
        p0.g0(Iso8601Utils.format(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.JsonObjectToMapSerializer
// ============================================================
package com.revenuecat.purchases.utils.serializers;

public final class JsonObjectToMapSerializer {
    public static final JsonObjectToMapSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new JsonObjectToMapSerializer();
        INSTANCE = new JsonObjectToMapSerializer(..);
        c.Companion.serializer();
        JsonObject$Companion.serializer(..).getDescriptor();
        descriptor = kh5.getDescriptor(..);
        return;
    }

    private JsonObjectToMapSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        JsonObjectToMapSerializer.deserialize(p0);
        return JsonObjectToMapSerializer.deserialize(..);
    }

    public Map deserialize(Decoder p0) {
        p0.getClass();
        if (if-eqz(this)) goto L_b;
      L_b:
      L_c:
        if (if-eqz(0)) goto L_25;
        0.k();
        if (if-eqz(0)) goto L_19;
      L_19:
        if (if-nez(qv2.k(..))) goto L_20;
        c.c();
        return c.c(..);
      L_20:
        JsonObjectToMapSerializerKt.access$toAnyMap(qv2.k(..));
        return JsonObjectToMapSerializerKt.access$toAnyMap(..);
      L_25:
        ra0.p("Only JSON decoding is supported");
        return qv2.k(..);
    }

    public SerialDescriptor getDescriptor() {
        return JsonObjectToMapSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        JsonObjectToMapSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new IllegalStateException("Serialization of Map<String, Any> is not supported");
        throw new IllegalStateException(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.JsonObjectToMapSerializerKt
// ============================================================
package com.revenuecat.purchases.utils.serializers;

public final class JsonObjectToMapSerializerKt {
    public static final Map access$toAnyMap(c p0) {
        JsonObjectToMapSerializerKt.toAnyMap(p0);
        return JsonObjectToMapSerializerKt.toAnyMap(..);
    }

    private static final Object toAny(b p0) {
        if (if-eqz(v0)) goto L_6;
        return 0;
      L_6:
        if (if-eqz(v0)) goto L_5c;
        p0.b();
        if (if-eqz(d.b(..))) goto L_17;
        p0.a();
        return d.a(..);
      L_17:
        vv2.e(d.a(..));
        if (if-eqz(vv2.e(..))) goto L_25;
        vv2.e(d.a(..));
        Object.getClass();
        return vv2.e(..);
      L_25:
        vv2.f(vv2.e(..));
        if (if-eqz(vv2.f(..))) goto L_33;
        vv2.f(vv2.e(..));
        Object.getClass();
        return vv2.f(..);
      L_33:
        vv2.j(vv2.f(..));
        if (if-eqz(vv2.j(..))) goto L_41;
        vv2.j(vv2.f(..));
        Object.getClass();
        return vv2.j(..);
      L_41:
        d.a();
        c.f(d.a(..));
        if (if-eqz(c.f(..))) goto L_57;
        d.a();
        c.f(d.a(..));
        c.f(..).getClass();
        return c.f(..);
      L_57:
        c.f(..).a();
        return d.a(..);
      L_5c:
        if (if-eqz(c.f(..))) goto L_67;
        JsonObjectToMapSerializerKt.toAnyMap(d.a(..));
        return JsonObjectToMapSerializerKt.toAnyMap(..);
      L_67:
        if (if-eqz(c.f(..))) goto L_8d;
        new ArrayList();
        Iterable.iterator();
      L_76:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8c;
        Iterable.iterator(..).next();
        JsonObjectToMapSerializerKt.toAny(Iterator.next(..));
        if (if-eqz(JsonObjectToMapSerializerKt.toAny(..))) goto L_76;
        new ArrayList(..).add(JsonObjectToMapSerializerKt.toAny(..));
      L_8c:
        return new ArrayList(..);
      L_8d:
        ra0.d();
        return JsonObjectToMapSerializerKt.toAny(..);
    }

    private static final Map toAnyMap(c p0) {
        d.entrySet();
        new ArrayList();
        Map.entrySet(..).iterator();
      L_11:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        JsonObjectToMapSerializerKt.toAny(Map$Entry.getValue(..));
        if (if-nez(JsonObjectToMapSerializerKt.toAny(..))) goto L_31;
      L_31:
        new Pair(Map$Entry.getKey(..), 0);
      L_37:
        if (if-eqz(new Pair(..))) goto L_11;
        new ArrayList(..).add(new Pair(..));
      L_3d:
        c.o(new ArrayList(..));
        return c.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.OptionalURLSerializer
// ============================================================
package com.revenuecat.purchases.utils.serializers;

public final class OptionalURLSerializer {
    public static final OptionalURLSerializer INSTANCE;
    private static final KSerializer delegate;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new OptionalURLSerializer();
        INSTANCE = new OptionalURLSerializer(..);
        np3.H(URLSerializer.INSTANCE);
        delegate = np3.H(..);
        vb4.c("URL?", at4.j);
        descriptor = vb4.c(..);
        return;
    }

    private OptionalURLSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        OptionalURLSerializer.deserialize(p0);
        return OptionalURLSerializer.deserialize(..);
    }

    public URL deserialize(Decoder p0) {
        p0.getClass();
        OptionalURLSerializer.delegate.deserialize(p0);
        return KSerializer.deserialize(..);
        return 0;
    }

    public SerialDescriptor getDescriptor() {
        return OptionalURLSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        OptionalURLSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, URL p1) {
        p0.getClass();
        if (if-nez(p1)) goto L_b;
        p0.g0("");
        return;
      L_b:
        OptionalURLSerializer.delegate.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.SealedDeserializerWithDefault
// ============================================================
package com.revenuecat.purchases.utils.serializers;

public abstract class SealedDeserializerWithDefault {
    private final Function1 defaultValue;
    private final SerialDescriptor descriptor;
    private final String serialName;
    private final Map serializerByType;
    private final String typeDiscriminator;

    public SealedDeserializerWithDefault(String p0, Map p1, Function1 p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        serialName = p0;
        serializerByType = p1;
        defaultValue = p2;
        typeDiscriminator = p3;
        new SealedDeserializerWithDefault$descriptor$1(new Object(..));
        vb4.j(p0, 0, new SealedDeserializerWithDefault$descriptor$1(..));
        descriptor = vb4.j(..);
        return;
    }

    public SealedDeserializerWithDefault(String p0, Map p1, Function1 p2, String p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        new SealedDeserializerWithDefault(p0, p1, p2, "type");
        return;
    }

    public static final String access$getTypeDiscriminator$p(SealedDeserializerWithDefault p0) {
        return typeDiscriminator;
    }

    public Object deserialize(Decoder p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_c;
      L_c:
      L_d:
        if (if-eqz(0)) goto L_68;
        0.k();
        if (if-eqz(v2)) goto L_1a;
      L_1a:
      L_1b:
        if (if-nez(0)) goto L_26;
        defaultValue.invoke("null");
        return Function1.invoke(..);
      L_26:
        0.get(typeDiscriminator);
        if (if-eqz(v4)) goto L_33;
      L_33:
      L_34:
        if (if-eqz(0)) goto L_3a;
        0.a();
      L_3a:
        if (if-eqz(d.a(..))) goto L_5d;
        serializerByType.get(d.a(..));
        if (if-nez(Map.get(..))) goto L_47;
      L_47:
        0.d();
        Map.get(..).invoke();
        qv2.d(..).a(Function0.invoke(..), 0);
        return xu2.a(..);
        defaultValue.invoke(d.a(..));
        return Function1.invoke(..);
      L_5d:
        if (if-nez(d.a(..))) goto L_62;
      L_62:
      L_63:
        defaultValue.invoke(d.a(..));
        return Function1.invoke(..);
      L_68:
        new StringBuilder("Can only deserialize ");
        new StringBuilder(..).append(serialName);
        new StringBuilder(..).append(" from JSON, got: ");
        0.getClass();
        sx2.m(f35.a, Object.getClass(..), new StringBuilder(..));
        new IllegalArgumentException(sx2.m(..));
        throw new IllegalArgumentException(..);
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        p0.getClass();
        p1.getClass();
        new Error("Serialization is not implemented because it is not needed.");
        throw new Error(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.URLSerializer
// ============================================================
package com.revenuecat.purchases.utils.serializers;

public final class URLSerializer {
    public static final URLSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new URLSerializer();
        INSTANCE = new URLSerializer(..);
        vb4.c("URL", at4.j);
        descriptor = vb4.c(..);
        return;
    }

    private URLSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        URLSerializer.deserialize(p0);
        return URLSerializer.deserialize(..);
    }

    public URL deserialize(Decoder p0) {
        p0.getClass();
        p0.S();
        new URL(Decoder.S(..));
        return new URL(..);
    }

    public SerialDescriptor getDescriptor() {
        return URLSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        URLSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, URL p1) {
        p0.getClass();
        p1.getClass();
        p1.toString();
        URL.toString(..).getClass();
        p0.g0(URL.toString(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.UUIDSerializer
// ============================================================
package com.revenuecat.purchases.utils.serializers;

public final class UUIDSerializer {
    public static final UUIDSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new UUIDSerializer();
        INSTANCE = new UUIDSerializer(..);
        vb4.c("UUID", at4.j);
        descriptor = vb4.c(..);
        return;
    }

    private UUIDSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        UUIDSerializer.deserialize(p0);
        return UUIDSerializer.deserialize(..);
    }

    public UUID deserialize(Decoder p0) {
        p0.getClass();
        p0.S();
        UUID.fromString(Decoder.S(..));
        UUID.fromString(..).getClass();
        return UUID.fromString(..);
    }

    public SerialDescriptor getDescriptor() {
        return UUIDSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        UUIDSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, UUID p1) {
        p0.getClass();
        p1.getClass();
        p1.toString();
        UUID.toString(..).getClass();
        p0.g0(UUID.toString(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.EnumDeserializerWithDefault$1
// ============================================================
package com.revenuecat.purchases.utils.serializers;

final class EnumDeserializerWithDefault$1 extends Lambda {
    public static final EnumDeserializerWithDefault$1 INSTANCE;

    static <clinit>() {
        new EnumDeserializerWithDefault$1();
        INSTANCE = new EnumDeserializerWithDefault$1(..);
        return;
    }

    public EnumDeserializerWithDefault$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        EnumDeserializerWithDefault$1.invoke(p0);
        return EnumDeserializerWithDefault$1.invoke(..);
    }

    public final String invoke(Enum p0) {
        p0.getClass();
        p0.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        return String.toLowerCase(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.serializers.SealedDeserializerWithDefault$descriptor$1
// ============================================================
package com.revenuecat.purchases.utils.serializers;

final class SealedDeserializerWithDefault$descriptor$1 extends Lambda {
    final SealedDeserializerWithDefault this$0;

    public SealedDeserializerWithDefault$descriptor$1(SealedDeserializerWithDefault p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        SealedDeserializerWithDefault$descriptor$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(uh0 p0) {
        p0.getClass();
        SealedDeserializerWithDefault.access$getTypeDiscriminator$p(this$0);
        np3.H0(yv5.a);
        p0.a(SealedDeserializerWithDefault.access$getTypeDiscriminator$p(..), bw5.b, EmptyList.d);
        return;
    }

}

