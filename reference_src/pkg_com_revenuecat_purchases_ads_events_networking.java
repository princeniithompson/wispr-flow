// Package bundle: com.revenuecat.purchases.ads.events.networking (3 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.networking.AdEventsRequest
// ============================================================
package com.revenuecat.purchases.ads.events.networking;

public final class AdEventsRequest {
    private static final KSerializer[] $childSerializers;
    public static final AdEventsRequest$Companion Companion;
    private final List events;

    static <clinit>() {
        new AdEventsRequest$Companion(0);
        Companion = new AdEventsRequest$Companion(..);
        new ep(BackendEvent$Ad$$serializer.INSTANCE, 0);
        $childSerializers = 1;
        return;
    }

    public AdEventsRequest(int p0, List p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        events = p1;
        return;
      L_b:
        AdEventsRequest$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 1, AdEventsRequest$$serializer.getDescriptor(..));
        throw 0;
    }

    public AdEventsRequest(List p0) {
        p0.getClass();
        new Object();
        events = p0;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return AdEventsRequest.$childSerializers;
    }

    public static AdEventsRequest copy$default(AdEventsRequest p0, List p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(events);
        return AdEventsRequest.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(AdEventsRequest p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, AdEventsRequest.$childSerializers, events);
        return;
    }

    public final List component1() {
        return events;
    }

    public final AdEventsRequest copy(List p0) {
        p0.getClass();
        new AdEventsRequest(p0);
        return new AdEventsRequest(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(events, events);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final List getCacheKey() {
        ok0.p(events, 10);
        new ArrayList(ok0.p(..));
        events.iterator();
      L_11:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_29;
        Iterable.iterator(..).next();
        Iterator.next(..).hashCode();
        String.valueOf(BackendEvent$Ad.hashCode(..));
        new ArrayList(..).add(String.valueOf(..));
      L_29:
        return new ArrayList(..);
    }

    public final List getEvents() {
        return events;
    }

    public int hashCode() {
        events.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("AdEventsRequest(events=");
        db0.q(new StringBuilder(..), events, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.networking.AdEventsRequest$$serializer
// ============================================================
package com.revenuecat.purchases.ads.events.networking;

public final class AdEventsRequest$$serializer {
    public static final AdEventsRequest$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new AdEventsRequest$$serializer();
        INSTANCE = new AdEventsRequest$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.ads.events.networking.AdEventsRequest", new AdEventsRequest$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("events", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AdEventsRequest$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        AdEventsRequest.access$get$childSerializers$cp();
        return 1;
    }

    public AdEventsRequest deserialize(Decoder p0) {
        p0.getClass();
        AdEventsRequest$$serializer.getDescriptor();
        p0.a(AdEventsRequest$$serializer.getDescriptor(..));
        AdEventsRequest.access$get$childSerializers$cp();
      L_15:
        if (if-eqz(1)) goto L_33;
        Decoder.a(..).u(AdEventsRequest$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_31;
        if (if-nez(kp0.u(..))) goto L_2d;
        Decoder.a(..).c0(AdEventsRequest$$serializer.getDescriptor(..), 0, 0, 0);
      L_2d:
        l61.f(kp0.u(..));
        return 0;
      L_31:
      L_33:
        Decoder.a(..).b(AdEventsRequest$$serializer.getDescriptor(..));
        new AdEventsRequest(1, kp0.c0(..), 0);
        return new AdEventsRequest(..);
    }

    public Object deserialize(Decoder p0) {
        AdEventsRequest$$serializer.deserialize(p0);
        return AdEventsRequest$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return AdEventsRequest$$serializer.descriptor;
    }

    public void serialize(Encoder p0, AdEventsRequest p1) {
        p0.getClass();
        p1.getClass();
        AdEventsRequest$$serializer.getDescriptor();
        p0.a(AdEventsRequest$$serializer.getDescriptor(..));
        AdEventsRequest.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), AdEventsRequest$$serializer.getDescriptor(..));
        Encoder.a(..).b(AdEventsRequest$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AdEventsRequest$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.networking.AdEventsRequest$Companion
// ============================================================
package com.revenuecat.purchases.ads.events.networking;

public final class AdEventsRequest$Companion {
    private AdEventsRequest$Companion() {
        new Object();
        return;
    }

    public AdEventsRequest$Companion(DefaultConstructorMarker p0) {
        new AdEventsRequest$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AdEventsRequest$$serializer.INSTANCE;
    }

}

