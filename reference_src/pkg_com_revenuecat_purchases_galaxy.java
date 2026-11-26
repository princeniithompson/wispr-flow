// Package bundle: com.revenuecat.purchases.galaxy (8 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.galaxy.GalaxyBillingMode
// ============================================================
package com.revenuecat.purchases.galaxy;

public abstract class GalaxyBillingMode {
    public static final GalaxyBillingMode ALWAYS_FAIL;
    public static final GalaxyBillingMode$Companion Companion;
    public static final GalaxyBillingMode PRODUCTION;
    public static final GalaxyBillingMode TEST;
    private final String name;

    static <clinit>() {
        new GalaxyBillingMode$Companion(0);
        Companion = new GalaxyBillingMode$Companion(..);
        new GalaxyBillingMode$Companion$PRODUCTION$1();
        PRODUCTION = new GalaxyBillingMode$Companion$PRODUCTION$1(..);
        new GalaxyBillingMode$Companion$TEST$1();
        TEST = new GalaxyBillingMode$Companion$TEST$1(..);
        new GalaxyBillingMode$Companion$ALWAYS_FAIL$1();
        ALWAYS_FAIL = new GalaxyBillingMode$Companion$ALWAYS_FAIL$1(..);
        return;
    }

    public GalaxyBillingMode(String p0) {
        p0.getClass();
        new Object();
        name = p0;
        return;
    }

    public final String getName() {
        return name;
    }

    public String toString() {
        return name;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.galaxy.GalaxyBillingWrapperFactory
// ============================================================
package com.revenuecat.purchases.galaxy;

public final class GalaxyBillingWrapperFactory {
    public static final GalaxyBillingWrapperFactory INSTANCE;

    static <clinit>() {
        new GalaxyBillingWrapperFactory();
        INSTANCE = new GalaxyBillingWrapperFactory(..);
        return;
    }

    private GalaxyBillingWrapperFactory() {
        new Object();
        return;
    }

    private final Void handleMissingConstructor(NoSuchMethodException p0) {
        new IllegalStateException("Failed to find GalaxyBillingWrapper constructor. Please ensure that you've declared a dependency on the purchases-galaxy module.", p0);
        throw new IllegalStateException(..);
    }

    private final Void handleMissingGalaxyModule(ClassNotFoundException p0) {
        p0.getMessage();
        new NoClassDefFoundError(Throwable.getMessage(..));
        new NoClassDefFoundError(..).initCause(p0);
        throw new NoClassDefFoundError(..);
    }

    private final Void handleWrapperCreationFailure(ReflectiveOperationException p0) {
        new IllegalStateException("Failed to create GalaxyBillingWrapper", p0);
        throw new IllegalStateException(..);
    }

    public final BillingAbstract createGalaxyBillingWrapper(PurchasesStateProvider p0, Context p1, GalaxyBillingMode p2, DeviceCache p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        Class.forName("com.revenuecat.purchases.galaxy.GalaxyBillingWrapper");
        Class.forName(..).getDeclaredConstructor(v2);
        Class.getDeclaredConstructor(..).newInstance(v7);
        if (if-eqz(p1)) goto L_38;
        return Constructor.newInstance(..);
      L_38:
        new IllegalStateException("GalaxyBillingWrapper does not implement BillingAbstract");
        throw new IllegalStateException(..);
      L_40:
        GalaxyBillingWrapperFactory.handleWrapperCreationFailure("GalaxyBillingWrapper does not implement BillingAbstract");
        l61.b();
        return 0;
      L_47:
        GalaxyBillingWrapperFactory.handleMissingConstructor("GalaxyBillingWrapper does not implement BillingAbstract");
        l61.b();
        return 0;
      L_4e:
        GalaxyBillingWrapperFactory.handleMissingGalaxyModule("GalaxyBillingWrapper does not implement BillingAbstract");
        l61.b();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.galaxy.GalaxyOfferingParser
// ============================================================
package com.revenuecat.purchases.galaxy;

public final class GalaxyOfferingParser extends OfferingParser {
    public GalaxyOfferingParser() {
        new GalaxyOfferingParser(0, 1, 0);
        return;
    }

    public GalaxyOfferingParser(Function0 p0) {
        p0.getClass();
        new OfferingParser(p0);
        return;
    }

    public GalaxyOfferingParser(Function0 p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_6;
      L_6:
        new GalaxyOfferingParser(GalaxyOfferingParser$1.INSTANCE);
        return;
    }

    public StoreProduct findMatchingProduct(Map p0, JSONObject p1) {
        p0.getClass();
        p1.getClass();
        p1.getString("platform_product_identifier");
        p0.get(JSONObject.getString(..));
        if (if-eqz(Map.get(..))) goto L_1b;
        CollectionsKt.firstOrNull(Map.get(..));
        return CollectionsKt.firstOrNull(..);
      L_1b:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.galaxy.GalaxyBillingMode$Companion
// ============================================================
package com.revenuecat.purchases.galaxy;

public final class GalaxyBillingMode$Companion {
    private GalaxyBillingMode$Companion() {
        new Object();
        return;
    }

    public GalaxyBillingMode$Companion(DefaultConstructorMarker p0) {
        new GalaxyBillingMode$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.galaxy.GalaxyBillingMode$Companion$ALWAYS_FAIL$1
// ============================================================
package com.revenuecat.purchases.galaxy;

public final class GalaxyBillingMode$Companion$ALWAYS_FAIL$1 extends GalaxyBillingMode {
    public GalaxyBillingMode$Companion$ALWAYS_FAIL$1() {
        new GalaxyBillingMode("ALWAYS_FAIL");
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.galaxy.GalaxyBillingMode$Companion$PRODUCTION$1
// ============================================================
package com.revenuecat.purchases.galaxy;

public final class GalaxyBillingMode$Companion$PRODUCTION$1 extends GalaxyBillingMode {
    public GalaxyBillingMode$Companion$PRODUCTION$1() {
        new GalaxyBillingMode("PRODUCTION");
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.galaxy.GalaxyBillingMode$Companion$TEST$1
// ============================================================
package com.revenuecat.purchases.galaxy;

public final class GalaxyBillingMode$Companion$TEST$1 extends GalaxyBillingMode {
    public GalaxyBillingMode$Companion$TEST$1() {
        new GalaxyBillingMode("TEST");
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.galaxy.GalaxyOfferingParser$1
// ============================================================
package com.revenuecat.purchases.galaxy;

final class GalaxyOfferingParser$1 extends Lambda {
    public static final GalaxyOfferingParser$1 INSTANCE;

    static <clinit>() {
        new GalaxyOfferingParser$1();
        INSTANCE = new GalaxyOfferingParser$1(..);
        return;
    }

    public GalaxyOfferingParser$1() {
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        return Boolean.TRUE;
    }

    public Object invoke() {
        GalaxyOfferingParser$1.invoke();
        return GalaxyOfferingParser$1.invoke(..);
    }

}

