// Package bundle: com.revenuecat.purchases.common.audiences (6 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.audiences.Audience
// ============================================================
package com.revenuecat.purchases.common.audiences;

public final class Audience {
    public static final Audience$Companion Companion;
    private final String id;
    private final String rules;

    static <clinit>() {
        new Audience$Companion(0);
        Companion = new Audience$Companion(..);
        return;
    }

    public Audience(int p0, String p1, String p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        id = p1;
        rules = p2;
        return;
      L_d:
        Audience$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 3, Audience$$serializer.getDescriptor(..));
        throw 0;
    }

    public Audience(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        id = p0;
        rules = p1;
        return;
    }

    public static Audience copy$default(Audience p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(id, rules);
        return Audience.copy(..);
    }

    public static void getRules$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(Audience p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, id);
        p1.V(p2, 1, JsonObjectStringSerializer.INSTANCE, rules);
        return;
    }

    public final String component1() {
        return id;
    }

    public final String component2() {
        return rules;
    }

    public final Audience copy(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Audience(p0, p1);
        return new Audience(..);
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
        Intrinsics.c(rules, rules);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getId() {
        return id;
    }

    public final String getRules() {
        return rules;
    }

    public int hashCode() {
        id.hashCode();
        rules.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Audience(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", rules=");
        sx2.r(new StringBuilder(..), rules, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.audiences.AudiencesConfigProvider
// ============================================================
package com.revenuecat.purchases.common.audiences;

public final class AudiencesConfigProvider {
    private final RemoteConfigManager manager;

    public AudiencesConfigProvider(RemoteConfigManager p0) {
        p0.getClass();
        new Object();
        manager = p0;
        return;
    }

    public final Object getAudience(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new AudiencesConfigProvider$getAudience$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_33;
        if (if-ne(label, 1)) goto L_2d;
        b.b(result);
      L_2d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_33:
        b.b(result);
        L$0 = L$0;
        label = 1;
        manager.topic(RemoteConfigTopic.Audiences, new AudiencesConfigProvider$getAudience$1(..));
        if (if-ne(RemoteConfigManager.topic(..), CoroutineSingletons.d)) goto L_45;
        return CoroutineSingletons.d;
      L_45:
        if (if-eqz(RemoteConfigManager.topic(..))) goto L_81;
        RemoteConfigManager.topic(..).get(L$0);
        if (if-eqz(ConfigTopic.get(..))) goto L_81;
        ConfigTopic.get(..).getMetadata();
        if (if-eqz(RemoteConfiguration$ConfigItem.getMetadata(..))) goto L_81;
        JsonTools.INSTANCE.getJson();
        JsonTools.getJson(..).getClass();
        Audience.Companion.serializer();
        JsonTools.getJson(..).a(Audience$Companion.serializer(..), RemoteConfiguration$ConfigItem.getMetadata(..));
        return xu2.a(..);
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Failed to parse remote config metadata for audience '", L$0, "' as JSON.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), xu2.a(..));
      L_81:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.audiences.JsonObjectStringSerializer
// ============================================================
package com.revenuecat.purchases.common.audiences;

public final class JsonObjectStringSerializer {
    public static final JsonObjectStringSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new JsonObjectStringSerializer();
        INSTANCE = new JsonObjectStringSerializer(..);
        c.Companion.serializer();
        JsonObject$Companion.serializer(..).getDescriptor();
        descriptor = kh5.getDescriptor(..);
        return;
    }

    private JsonObjectStringSerializer() {
        new Object();
        return;
    }

    public Object deserialize(Decoder p0) {
        JsonObjectStringSerializer.deserialize(p0);
        return JsonObjectStringSerializer.deserialize(..);
    }

    public String deserialize(Decoder p0) {
        p0.getClass();
        if (if-eqz(this)) goto L_b;
      L_b:
      L_c:
        if (if-eqz(0)) goto L_28;
        0.k();
        if (if-eqz(0)) goto L_19;
      L_19:
        if (if-eqz(qv2.k(..))) goto L_20;
        qv2.k(..).toString();
        return c.toString(..);
      L_20:
        new IllegalArgumentException("Audience rules must be a JSON object.");
        throw new IllegalArgumentException(..);
      L_28:
        new IllegalArgumentException("Audience rules can only be deserialized from JSON.");
        throw new IllegalArgumentException(..);
    }

    public SerialDescriptor getDescriptor() {
        return JsonObjectStringSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        JsonObjectStringSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, String p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(this)) goto L_e;
      L_e:
      L_f:
        if (if-eqz(0)) goto L_2e;
        0.d();
        zv2.d(..).e(p1);
        if (if-eqz(p1)) goto L_20;
      L_20:
        if (if-eqz(xu2.e(..))) goto L_26;
        0.p(xu2.e(..));
        return;
      L_26:
        new IllegalArgumentException("Audience rules must be a JSON object.");
        throw new IllegalArgumentException(..);
      L_2e:
        new IllegalArgumentException("Audience rules can only be serialized to JSON.");
        throw new IllegalArgumentException(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.audiences.Audience$$serializer
// ============================================================
package com.revenuecat.purchases.common.audiences;

public final class Audience$$serializer {
    public static final Audience$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Audience$$serializer();
        INSTANCE = new Audience$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.audiences.Audience", new Audience$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("rules", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Audience$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public Audience deserialize(Decoder p0) {
        p0.getClass();
        Audience$$serializer.getDescriptor();
        p0.a(Audience$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_37;
        Decoder.a(..).u(Audience$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_35;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).c0(Audience$$serializer.getDescriptor(..), 1, JsonObjectStringSerializer.INSTANCE, 0);
      L_2a:
        l61.f(JsonObjectStringSerializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).r(Audience$$serializer.getDescriptor(..), 0);
      L_35:
      L_37:
        Decoder.a(..).b(Audience$$serializer.getDescriptor(..));
        new Audience(0, kp0.r(..), kp0.c0(..), 0);
        return new Audience(..);
    }

    public Object deserialize(Decoder p0) {
        Audience$$serializer.deserialize(p0);
        return Audience$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Audience$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Audience p1) {
        p0.getClass();
        p1.getClass();
        Audience$$serializer.getDescriptor();
        p0.a(Audience$$serializer.getDescriptor(..));
        Audience.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Audience$$serializer.getDescriptor(..));
        Encoder.a(..).b(Audience$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Audience$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.audiences.Audience$Companion
// ============================================================
package com.revenuecat.purchases.common.audiences;

public final class Audience$Companion {
    private Audience$Companion() {
        new Object();
        return;
    }

    public Audience$Companion(DefaultConstructorMarker p0) {
        new Audience$Companion();
        return;
    }

    public final KSerializer serializer() {
        return Audience$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.audiences.AudiencesConfigProvider$getAudience$1
// ============================================================
package com.revenuecat.purchases.common.audiences;

final class AudiencesConfigProvider$getAudience$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final AudiencesConfigProvider this$0;

    public AudiencesConfigProvider$getAudience$1(AudiencesConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.getAudience(0, this);
        return AudiencesConfigProvider.getAudience(..);
    }

}

