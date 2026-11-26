// Package bundle: com.revenuecat.purchases.amazon.attribution (2 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.amazon.attribution.AmazonDeviceIdentifiersFetcher
// ============================================================
package com.revenuecat.purchases.amazon.attribution;

public final class AmazonDeviceIdentifiersFetcher {
    public AmazonDeviceIdentifiersFetcher() {
        new Object();
        return;
    }

    public void getDeviceIdentifiers(Application p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        p0.getContentResolver();
        Settings$Secure.getInt(Context.getContentResolver(..), "limit_ad_tracking");
        if (if-nez(Settings$Secure.getInt(..))) goto L_1de;
        Settings$Secure.getString(Context.getContentResolver(..), "advertising_id");
        new AmazonDeviceIdentifiersFetcher$getDeviceIdentifiers$$inlined$log$1(LogIntent.AMAZON_ERROR, Context.getContentResolver(..));
        LogIntent.AMAZON_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), Settings$Secure.getString(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1de;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Settings$Secure.getString(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1de;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1de;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1de;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_e5:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1de;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1de;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Settings$Secure.getString(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1de;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1de;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1de;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Settings$Secure.getString(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1de;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1de:
        SubscriberAttributeKey.getBackendKey();
        new Pair(SubscriberAttributeKey.getBackendKey(..), Settings$Secure.getString(..));
        SubscriberAttributeKey.getBackendKey();
        new Pair(SubscriberAttributeKey.getBackendKey(..), "true");
        SubscriberAttributeKey.getBackendKey();
        new Pair(SubscriberAttributeKey.getBackendKey(..), "true");
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        p1.invoke(MapExtensionsKt.filterNotNullValues(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.attribution.AmazonDeviceIdentifiersFetcher$getDeviceIdentifiers$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon.attribution;

public final class AmazonDeviceIdentifiersFetcher$getDeviceIdentifiers$$inlined$log$1 extends Lambda {
    final Settings$SettingNotFoundException $e$inlined;
    final LogIntent $intent;

    public AmazonDeviceIdentifiersFetcher$getDeviceIdentifiers$$inlined$log$1(LogIntent p0, Settings$SettingNotFoundException p1) {
        $intent = p0;
        $e$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AmazonDeviceIdentifiersFetcher$getDeviceIdentifiers$$inlined$log$1.invoke();
        return AmazonDeviceIdentifiersFetcher$getDeviceIdentifiers$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $e$inlined.getLocalizedMessage();
        sx2.t(v8, 1, "Couldn't get Amazon advertising identifier. Message: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}

