// Package bundle: com.revenuecat.purchases.virtualcurrencies (20 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencies
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencies {
    private static final KSerializer[] $childSerializers;
    public static final Parcelable$Creator CREATOR;
    public static final VirtualCurrencies$Companion Companion;
    private final Map all;

    static <clinit>() {
        new VirtualCurrencies$Companion(0);
        Companion = new VirtualCurrencies$Companion(..);
        new VirtualCurrencies$Creator();
        CREATOR = new VirtualCurrencies$Creator(..);
        new kb2(bw5.a, VirtualCurrency$$serializer.INSTANCE, 1);
        $childSerializers = bw5.a;
        return;
    }

    public VirtualCurrencies(int p0, Map p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        all = p1;
        return;
      L_b:
        VirtualCurrencies$$serializer.getDescriptor();
        de4.H(p0, 1, VirtualCurrencies$$serializer.getDescriptor(..));
        throw 0;
    }

    public VirtualCurrencies(Map p0) {
        p0.getClass();
        new Object();
        all = p0;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return VirtualCurrencies.$childSerializers;
    }

    public static void getAll$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(VirtualCurrencies p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, VirtualCurrencies.$childSerializers, all);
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
        Intrinsics.c(all, all);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final VirtualCurrency get(String p0) {
        p0.getClass();
        all.get(p0);
        return Map.get(..);
    }

    public final Map getAll() {
        return all;
    }

    public int hashCode() {
        all.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("VirtualCurrencies(all=");
        xp5.o(new StringBuilder(..), all, 41);
        return xp5.o(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        all.size();
        p0.writeInt(Map.size(..));
        all.entrySet();
        Map.entrySet(..).iterator();
      L_14:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_33;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        p0.writeString(Map$Entry.getKey(..));
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).writeToParcel(p0, p1);
      L_33:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrenciesFactory
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrenciesFactory {
    public static final VirtualCurrenciesFactory INSTANCE;

    static <clinit>() {
        new VirtualCurrenciesFactory();
        INSTANCE = new VirtualCurrenciesFactory(..);
        return;
    }

    private VirtualCurrenciesFactory() {
        new Object();
        return;
    }

    public final VirtualCurrencies buildVirtualCurrencies(HTTPResult p0) {
        p0.getClass();
        p0.getBody();
        VirtualCurrenciesFactory.buildVirtualCurrencies(HTTPResult.getBody(..));
        return VirtualCurrenciesFactory.buildVirtualCurrencies(..);
    }

    public final VirtualCurrencies buildVirtualCurrencies(String p0) {
        p0.getClass();
        JsonProvider.Companion.getDefaultJson();
        Object.getClass();
        VirtualCurrencies.Companion.serializer();
        xu2.b(p0, VirtualCurrencies$Companion.serializer(..));
        return xu2.b(..);
    }

    public final VirtualCurrencies buildVirtualCurrencies(JSONObject p0) {
        p0.getClass();
        JsonProvider.Companion.getDefaultJson();
        p0.toString();
        JSONObject.toString(..).getClass();
        Object.getClass();
        VirtualCurrencies.Companion.serializer();
        xu2.b(JSONObject.toString(..), VirtualCurrencies$Companion.serializer(..));
        return xu2.b(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrency
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrency {
    public static final Parcelable$Creator CREATOR;
    public static final VirtualCurrency$Companion Companion;
    private final int balance;
    private final String code;
    private final String name;
    private final String serverDescription;

    static <clinit>() {
        new VirtualCurrency$Companion(0);
        Companion = new VirtualCurrency$Companion(..);
        new VirtualCurrency$Creator();
        CREATOR = new VirtualCurrency$Creator(..);
        return;
    }

    public VirtualCurrency(int p0, int p1, String p2, String p3, String p4, ih5 p5) {
        if (if-ne(7, p5)) goto L_19;
        new Object();
        balance = p1;
        name = p2;
        code = p3;
        if (if-nez(p0)) goto L_16;
        serverDescription = 0;
        return;
      L_16:
        serverDescription = p4;
        return;
      L_19:
        VirtualCurrency$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 7, VirtualCurrency$$serializer.getDescriptor(..));
        throw 0;
    }

    public VirtualCurrency(int p0, String p1, String p2, String p3) {
        p1.getClass();
        p2.getClass();
        new Object();
        balance = p0;
        name = p1;
        code = p2;
        serverDescription = p3;
        return;
    }

    public VirtualCurrency(int p0, String p1, String p2, String p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        new VirtualCurrency(p0, p1, p2, 0);
        return;
    }

    public static void getServerDescription$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(VirtualCurrency p0, lp0 p1, SerialDescriptor p2) {
        p1.N(0, balance, p2);
        p1.U(p2, 1, name);
        p1.U(p2, 2, code);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_19;
      L_19:
        if (if-eqz(serverDescription)) goto L_25;
      L_1d:
        p1.A(p2, 3, bw5.a, serverDescription);
      L_25:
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
        if (if-eq(balance, balance)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(code, code);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(serverDescription, serverDescription);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        return 1;
    }

    public final int getBalance() {
        return balance;
    }

    public final String getCode() {
        return code;
    }

    public final String getName() {
        return name;
    }

    public final String getServerDescription() {
        return serverDescription;
    }

    public int hashCode() {
        xp5.f(balance, name, 31);
        xp5.f(xp5.f(..), code, 31);
        if (if-nez(serverDescription)) goto L_17;
      L_17:
        0.hashCode();
      L_1b:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("VirtualCurrency(balance=");
        new StringBuilder(..).append(balance);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", code=");
        new StringBuilder(..).append(code);
        new StringBuilder(..).append(", serverDescription=");
        sx2.r(new StringBuilder(..), serverDescription, 41);
        return sx2.r(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeInt(balance);
        p0.writeString(name);
        p0.writeString(code);
        p0.writeString(serverDescription);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencyManager
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencyManager {
    private final AppConfig appConfig;
    private final Backend backend;
    private final DeviceCache deviceCache;
    private final IdentityManager identityManager;

    public VirtualCurrencyManager(IdentityManager p0, DeviceCache p1, Backend p2, AppConfig p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        identityManager = p0;
        deviceCache = p1;
        backend = p2;
        appConfig = p3;
        return;
    }

    public static final void access$cacheVirtualCurrencies(VirtualCurrencyManager p0, VirtualCurrencies p1, String p2) {
        p0.cacheVirtualCurrencies(p1, p2);
        return;
    }

    private final void cacheVirtualCurrencies(VirtualCurrencies p0, String p1) {
        deviceCache.cacheVirtualCurrencies$purchases_defaultsRelease(p1, p0);
        return;
    }

    private final VirtualCurrencies fetchCachedVirtualCurrencies(String p0, boolean p1, boolean p2) {
        if (if-nez(p2)) goto L_c;
        deviceCache.isVirtualCurrenciesCacheStale$purchases_defaultsRelease(p0, p1);
        if (if-eqz(DeviceCache.isVirtualCurrenciesCacheStale$purchases_defaultsRelease(..))) goto L_c;
        return 0;
      L_c:
        deviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(p0);
        if (if-nez(DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..))) goto L_1d5;
        new VirtualCurrencyManager$fetchCachedVirtualCurrencies$$inlined$log$1(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1d5:
        return DeviceCache.getCachedVirtualCurrencies$purchases_defaultsRelease(..);
    }

    private final void fetchVirtualCurrenciesFromBackend(String p0, boolean p1, GetVirtualCurrenciesCallback p2) {
        new VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$1(p2);
        new VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$2(p2);
        backend.getVirtualCurrencies(p0, p1, new VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$1(..), new VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$2(..));
        return;
    }

    private final GetVirtualCurrenciesCallback handleVirtualCurrenciesRequestResult(GetVirtualCurrenciesCallback p0, String p1) {
        new VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1(this, p1, p0);
        return new VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1(..);
    }

    public final VirtualCurrencies cachedVirtualCurrencies() {
        identityManager.getCurrentAppUserID();
        appConfig.isAppBackgrounded();
        VirtualCurrencyManager.fetchCachedVirtualCurrencies(IdentityManager.getCurrentAppUserID(..), AppConfig.isAppBackgrounded(..), 1);
        if (if-eqz(VirtualCurrencyManager.fetchCachedVirtualCurrencies(..))) goto L_23a;
        new VirtualCurrencyManager$cachedVirtualCurrencies$$inlined$log$1(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_23a;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_23a;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_23a;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_23a;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_111:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_23a;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_23a;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_23a;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_23a;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_23a;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_23a;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_23a:
        return VirtualCurrencyManager.fetchCachedVirtualCurrencies(..);
      L_23c:
        throw StringBuilder.toString(..);
    }

    public final void invalidateVirtualCurrenciesCache() {
        identityManager.getCurrentAppUserID();
        new VirtualCurrencyManager$invalidateVirtualCurrenciesCache$$inlined$log$1(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_104:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_22d:
        deviceCache.clearVirtualCurrenciesCache$purchases_defaultsRelease(IdentityManager.getCurrentAppUserID(..));
        return;
      L_234:
        throw deviceCache;
    }

    public final void virtualCurrencies(GetVirtualCurrenciesCallback p0) {
        p0.getClass();
        identityManager.getCurrentAppUserID();
        appConfig.isAppBackgrounded();
        VirtualCurrencyManager.fetchCachedVirtualCurrencies(IdentityManager.getCurrentAppUserID(..), AppConfig.isAppBackgrounded(..), 0);
        if (if-eqz(VirtualCurrencyManager.fetchCachedVirtualCurrencies(..))) goto L_271;
        new VirtualCurrencyManager$virtualCurrencies$$inlined$log$1(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder(Function0.invoke(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_140:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder(StringBuilder.toString(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_26c:
        p0.onReceived(VirtualCurrencyManager.fetchCachedVirtualCurrencies(..));
        return;
      L_271:
        new VirtualCurrencyManager$virtualCurrencies$$inlined$log$2(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_498;
        new StringBuilder(new VirtualCurrencyManager$virtualCurrencies$$inlined$log$1(..));
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_498;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_498;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_498;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_498;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_498;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_498;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_498;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_498;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_498;
        new StringBuilder(LogWrapperKt$WhenMappings.$EnumSwitchMapping$0);
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_498:
        VirtualCurrencyManager.handleVirtualCurrenciesRequestResult(p0, Enum.ordinal(..));
        VirtualCurrencyManager.fetchVirtualCurrenciesFromBackend(Enum.ordinal(..), AppConfig.isAppBackgrounded(..), VirtualCurrencyManager.handleVirtualCurrenciesRequestResult(..));
        return;
      L_4a3:
        throw VirtualCurrencyManager.handleVirtualCurrenciesRequestResult(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencies$$serializer
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencies$$serializer {
    public static final VirtualCurrencies$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new VirtualCurrencies$$serializer();
        INSTANCE = new VirtualCurrencies$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.virtualcurrencies.VirtualCurrencies", new VirtualCurrencies$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("virtual_currencies", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private VirtualCurrencies$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        VirtualCurrencies.access$get$childSerializers$cp();
        return 1;
    }

    public VirtualCurrencies deserialize(Decoder p0) {
        p0.getClass();
        VirtualCurrencies$$serializer.getDescriptor();
        p0.a(VirtualCurrencies$$serializer.getDescriptor(..));
        VirtualCurrencies.access$get$childSerializers$cp();
      L_15:
        if (if-eqz(1)) goto L_33;
        Decoder.a(..).u(VirtualCurrencies$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_31;
        if (if-nez(kp0.u(..))) goto L_2d;
        Decoder.a(..).c0(VirtualCurrencies$$serializer.getDescriptor(..), 0, 0, 0);
      L_2d:
        l61.f(kp0.u(..));
        return 0;
      L_31:
      L_33:
        Decoder.a(..).b(VirtualCurrencies$$serializer.getDescriptor(..));
        new VirtualCurrencies(1, kp0.c0(..), 0);
        return new VirtualCurrencies(..);
    }

    public Object deserialize(Decoder p0) {
        VirtualCurrencies$$serializer.deserialize(p0);
        return VirtualCurrencies$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return VirtualCurrencies$$serializer.descriptor;
    }

    public void serialize(Encoder p0, VirtualCurrencies p1) {
        p0.getClass();
        p1.getClass();
        VirtualCurrencies$$serializer.getDescriptor();
        p0.a(VirtualCurrencies$$serializer.getDescriptor(..));
        VirtualCurrencies.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), VirtualCurrencies$$serializer.getDescriptor(..));
        Encoder.a(..).b(VirtualCurrencies$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        VirtualCurrencies$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencies$Companion
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencies$Companion {
    private VirtualCurrencies$Companion() {
        new Object();
        return;
    }

    public VirtualCurrencies$Companion(DefaultConstructorMarker p0) {
        new VirtualCurrencies$Companion();
        return;
    }

    public final KSerializer serializer() {
        return VirtualCurrencies$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencies$Creator
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencies$Creator {
    public VirtualCurrencies$Creator() {
        new Object();
        return;
    }

    public final VirtualCurrencies createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readInt();
        new LinkedHashMap(Parcel.readInt(..));
      L_d:
        if (if-eq(0, Parcel.readInt(..))) goto L_1f;
        p0.readString();
        VirtualCurrency.CREATOR.createFromParcel(p0);
        new LinkedHashMap(..).put(Parcel.readString(..), Parcelable$Creator.createFromParcel(..));
      L_1f:
        new VirtualCurrencies(new LinkedHashMap(..));
        return new VirtualCurrencies(..);
    }

    public Object createFromParcel(Parcel p0) {
        VirtualCurrencies$Creator.createFromParcel(p0);
        return VirtualCurrencies$Creator.createFromParcel(..);
    }

    public final VirtualCurrencies[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        VirtualCurrencies$Creator.newArray(p0);
        return VirtualCurrencies$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrency$$serializer
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrency$$serializer {
    public static final VirtualCurrency$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new VirtualCurrency$$serializer();
        INSTANCE = new VirtualCurrency$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.virtualcurrencies.VirtualCurrency", new VirtualCurrency$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("balance", 0);
        PluginGeneratedSerialDescriptor.j("name", 0);
        PluginGeneratedSerialDescriptor.j("code", 0);
        PluginGeneratedSerialDescriptor.j("description", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private VirtualCurrency$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        return 4;
    }

    public VirtualCurrency deserialize(Decoder p0) {
        p0.getClass();
        VirtualCurrency$$serializer.getDescriptor();
        p0.a(VirtualCurrency$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_4e;
        Decoder.a(..).u(VirtualCurrency$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4c;
        if (if-eqz(kp0.u(..))) goto L_45;
        if (if-eq(kp0.u(..), 1)) goto L_3e;
        if (if-eq(kp0.u(..), 2)) goto L_37;
        if (if-ne(kp0.u(..), 3)) goto L_33;
        Decoder.a(..).a0(VirtualCurrency$$serializer.getDescriptor(..), 3, bw5.a, 0);
      L_33:
        l61.f(kp0.a0(..));
        return 0;
      L_37:
        Decoder.a(..).r(VirtualCurrency$$serializer.getDescriptor(..), 3);
      L_3e:
        Decoder.a(..).r(VirtualCurrency$$serializer.getDescriptor(..), 1);
      L_45:
        Decoder.a(..).n(VirtualCurrency$$serializer.getDescriptor(..), 0);
      L_4c:
      L_4e:
        Decoder.a(..).b(VirtualCurrency$$serializer.getDescriptor(..));
        new VirtualCurrency(0, kp0.n(..), kp0.r(..), kp0.r(..), kp0.a0(..), 0);
        return new VirtualCurrency(..);
    }

    public Object deserialize(Decoder p0) {
        VirtualCurrency$$serializer.deserialize(p0);
        return VirtualCurrency$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return VirtualCurrency$$serializer.descriptor;
    }

    public void serialize(Encoder p0, VirtualCurrency p1) {
        p0.getClass();
        p1.getClass();
        VirtualCurrency$$serializer.getDescriptor();
        p0.a(VirtualCurrency$$serializer.getDescriptor(..));
        VirtualCurrency.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), VirtualCurrency$$serializer.getDescriptor(..));
        Encoder.a(..).b(VirtualCurrency$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        VirtualCurrency$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrency$Companion
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrency$Companion {
    private VirtualCurrency$Companion() {
        new Object();
        return;
    }

    public VirtualCurrency$Companion(DefaultConstructorMarker p0) {
        new VirtualCurrency$Companion();
        return;
    }

    public final KSerializer serializer() {
        return VirtualCurrency$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrency$Creator
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrency$Creator {
    public VirtualCurrency$Creator() {
        new Object();
        return;
    }

    public final VirtualCurrency createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readInt();
        p0.readString();
        p0.readString();
        p0.readString();
        new VirtualCurrency(Parcel.readInt(..), Parcel.readString(..), Parcel.readString(..), Parcel.readString(..));
        return new VirtualCurrency(..);
    }

    public Object createFromParcel(Parcel p0) {
        VirtualCurrency$Creator.createFromParcel(p0);
        return VirtualCurrency$Creator.createFromParcel(..);
    }

    public final VirtualCurrency[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        VirtualCurrency$Creator.newArray(p0);
        return VirtualCurrency$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencyManager$cachedVirtualCurrencies$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencyManager$cachedVirtualCurrencies$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public VirtualCurrencyManager$cachedVirtualCurrencies$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VirtualCurrencyManager$cachedVirtualCurrencies$$inlined$log$1.invoke();
        return VirtualCurrencyManager$cachedVirtualCurrencies$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Vending VirtualCurrencies from cache.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencyManager$fetchCachedVirtualCurrencies$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencyManager$fetchCachedVirtualCurrencies$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public VirtualCurrencyManager$fetchCachedVirtualCurrencies$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VirtualCurrencyManager$fetchCachedVirtualCurrencies$$inlined$log$1.invoke();
        return VirtualCurrencyManager$fetchCachedVirtualCurrencies$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" There are no cached VirtualCurrencies.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$1
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

final class VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$1 extends Lambda {
    final GetVirtualCurrenciesCallback $callback;

    public VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$1(GetVirtualCurrenciesCallback p0) {
        $callback = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(VirtualCurrencies p0) {
        p0.getClass();
        $callback.onReceived(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$2
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

final class VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$2 extends Lambda {
    final GetVirtualCurrenciesCallback $callback;

    public VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$2(GetVirtualCurrenciesCallback p0) {
        $callback = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        $callback.onError(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1 {
    final String $appUserID;
    final GetVirtualCurrenciesCallback $completion;
    final VirtualCurrencyManager this$0;

    public VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1(VirtualCurrencyManager p0, String p1, GetVirtualCurrenciesCallback p2) {
        this$0 = p0;
        $appUserID = p1;
        $completion = p2;
        new Object();
        return;
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        new VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onError$$inlined$log$1(LogIntent.RC_ERROR, p0);
        LogIntent.RC_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_cd:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1c6:
        $completion.onError(p0);
        return;
    }

    public void onReceived(VirtualCurrencies p0) {
        p0.getClass();
        new VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onReceived$$inlined$log$1(LogIntent.RC_SUCCESS);
        LogIntent.RC_SUCCESS.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_cd:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1c6:
        VirtualCurrencyManager.access$cacheVirtualCurrencies(this$0, p0, $appUserID);
        $completion.onReceived(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onError$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onError$$inlined$log$1 extends Lambda {
    final PurchasesError $error$inlined;
    final LogIntent $intent;

    public VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onError$$inlined$log$1(LogIntent p0, PurchasesError p1) {
        $intent = p0;
        $error$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onError$$inlined$log$1.invoke();
        return VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onError$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Attempt to update VirtualCurrencies from network failed. Error: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onReceived$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onReceived$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onReceived$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onReceived$$inlined$log$1.invoke();
        return VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onReceived$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" VirtualCurrencies updated from the network.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencyManager$invalidateVirtualCurrenciesCache$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencyManager$invalidateVirtualCurrenciesCache$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public VirtualCurrencyManager$invalidateVirtualCurrenciesCache$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VirtualCurrencyManager$invalidateVirtualCurrenciesCache$$inlined$log$1.invoke();
        return VirtualCurrencyManager$invalidateVirtualCurrenciesCache$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Invalidating VirtualCurrencies cache.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencyManager$virtualCurrencies$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencyManager$virtualCurrencies$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public VirtualCurrencyManager$virtualCurrencies$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VirtualCurrencyManager$virtualCurrencies$$inlined$log$1.invoke();
        return VirtualCurrencyManager$virtualCurrencies$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Vending VirtualCurrencies from cache.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.virtualcurrencies.VirtualCurrencyManager$virtualCurrencies$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.virtualcurrencies;

public final class VirtualCurrencyManager$virtualCurrencies$$inlined$log$2 extends Lambda {
    final LogIntent $intent;

    public VirtualCurrencyManager$virtualCurrencies$$inlined$log$2(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VirtualCurrencyManager$virtualCurrencies$$inlined$log$2.invoke();
        return VirtualCurrencyManager$virtualCurrencies$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" VirtualCurrencies cache is stale, updating from network.");
        return String.concat(..);
    }

}

