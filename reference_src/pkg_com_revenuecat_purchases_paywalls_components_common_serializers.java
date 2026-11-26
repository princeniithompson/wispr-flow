// Package bundle: com.revenuecat.purchases.paywalls.components.common.serializers (5 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.serializers.DowngradeReplacementModeDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common.serializers;

public final class DowngradeReplacementModeDeserializer extends StoreReplacementModeDeserializer {
    public static final DowngradeReplacementModeDeserializer INSTANCE;

    static <clinit>() {
        new DowngradeReplacementModeDeserializer();
        INSTANCE = new DowngradeReplacementModeDeserializer(..);
        return;
    }

    private DowngradeReplacementModeDeserializer() {
        new StoreReplacementModeDeserializer(StoreReplacementMode.DEFERRED, DowngradeReplacementModeDeserializer$1.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.serializers.StoreReplacementModeDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common.serializers;

public abstract class StoreReplacementModeDeserializer {
    private final StoreReplacementMode defaultValue;
    private final SerialDescriptor descriptor;
    private final Map valuesByType;

    public StoreReplacementModeDeserializer(StoreReplacementMode p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        defaultValue = p0;
        b.j(Object.<init>(..));
        ok0.p(b.j(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_2c;
      L_2c:
        new LinkedHashMap(16);
        b.j(..).iterator();
      L_35:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_47;
        Iterable.iterator(..).next();
        p1.invoke(Iterator.next(..));
        new LinkedHashMap(..).put(Function1.invoke(..), Iterator.next(..));
      L_47:
        valuesByType = new LinkedHashMap(..);
        vb4.c("StoreReplacementMode", at4.j);
        descriptor = vb4.c(..);
        return;
    }

    public StoreReplacementMode deserialize(Decoder p0) {
        p0.getClass();
        p0.S();
        Map.get(Decoder.S(..));
        if (if-nez(Map.get(..))) goto L_14;
        return defaultValue;
      L_14:
        return Map.get(..);
    }

    public Object deserialize(Decoder p0) {
        StoreReplacementModeDeserializer.deserialize(p0);
        return StoreReplacementModeDeserializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(Encoder p0, StoreReplacementMode p1) {
        p0.getClass();
        p1.getClass();
        new Error("Serialization is not implemented because it is not needed.");
        throw new Error(..);
    }

    public void serialize(Encoder p0, Object p1) {
        StoreReplacementModeDeserializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.serializers.UpgradeReplacementModeDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components.common.serializers;

public final class UpgradeReplacementModeDeserializer extends StoreReplacementModeDeserializer {
    public static final UpgradeReplacementModeDeserializer INSTANCE;

    static <clinit>() {
        new UpgradeReplacementModeDeserializer();
        INSTANCE = new UpgradeReplacementModeDeserializer(..);
        return;
    }

    private UpgradeReplacementModeDeserializer() {
        new StoreReplacementModeDeserializer(StoreReplacementMode.CHARGE_PRORATED_PRICE, UpgradeReplacementModeDeserializer$1.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.serializers.DowngradeReplacementModeDeserializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common.serializers;

final class DowngradeReplacementModeDeserializer$1 extends Lambda {
    public static final DowngradeReplacementModeDeserializer$1 INSTANCE;

    static <clinit>() {
        new DowngradeReplacementModeDeserializer$1();
        INSTANCE = new DowngradeReplacementModeDeserializer$1(..);
        return;
    }

    public DowngradeReplacementModeDeserializer$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        DowngradeReplacementModeDeserializer$1.invoke(p0);
        return DowngradeReplacementModeDeserializer$1.invoke(..);
    }

    public final String invoke(StoreReplacementMode p0) {
        p0.getClass();
        p0.getName();
        StoreReplacementMode.getName(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        return String.toLowerCase(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.common.serializers.UpgradeReplacementModeDeserializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components.common.serializers;

final class UpgradeReplacementModeDeserializer$1 extends Lambda {
    public static final UpgradeReplacementModeDeserializer$1 INSTANCE;

    static <clinit>() {
        new UpgradeReplacementModeDeserializer$1();
        INSTANCE = new UpgradeReplacementModeDeserializer$1(..);
        return;
    }

    public UpgradeReplacementModeDeserializer$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        UpgradeReplacementModeDeserializer$1.invoke(p0);
        return UpgradeReplacementModeDeserializer$1.invoke(..);
    }

    public final String invoke(StoreReplacementMode p0) {
        p0.getClass();
        p0.getName();
        StoreReplacementMode.getName(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        return String.toLowerCase(..);
    }

}

