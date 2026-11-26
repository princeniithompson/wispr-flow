// Package bundle: com.revenuecat.purchases.google.usecase (56 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.AcknowledgePurchaseUseCase
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class AcknowledgePurchaseUseCase extends BillingClientUseCase {
    private final Function1 onError;
    private final Function1 onReceive;
    private final AcknowledgePurchaseUseCaseParams useCaseParams;
    private final Function1 withConnectedClient;

    public AcknowledgePurchaseUseCase(AcknowledgePurchaseUseCaseParams p0, Function1 p1, Function1 p2, Function1 p3, Function2 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new BillingClientUseCase(p0, p2, p4);
        useCaseParams = p0;
        onReceive = p1;
        onError = p2;
        withConnectedClient = p3;
        return;
    }

    public static final AcknowledgePurchaseUseCaseParams access$getUseCaseParams$p(AcknowledgePurchaseUseCase p0) {
        return useCaseParams;
    }

    public void executeAsync() {
        new AcknowledgePurchaseUseCase$executeAsync$1(this);
        withConnectedClient.invoke(new AcknowledgePurchaseUseCase$executeAsync$1(..));
        return;
    }

    public boolean getBackoffForNetworkErrors() {
        useCaseParams.getInitiationSource();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1d;
        if (if-eq(Enum.ordinal(..), 2)) goto L_1d;
        if (if-ne(Enum.ordinal(..), 3)) goto L_18;
        return 1;
      L_18:
        ra0.d();
        return 0;
      L_1d:
        return 0;
    }

    public String getErrorMessage() {
        return "Error acknowledging purchase";
    }

    public final Function1 getOnError() {
        return onError;
    }

    public final Function1 getOnReceive() {
        return onReceive;
    }

    public final Function1 getWithConnectedClient() {
        return withConnectedClient;
    }

    public void onOk(Object p0) {
        AcknowledgePurchaseUseCase.onOk(p0);
        return;
    }

    public void onOk(String p0) {
        p0.getClass();
        onReceive.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.AcknowledgePurchaseUseCaseParams
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class AcknowledgePurchaseUseCaseParams {
    private final boolean appInBackground;
    private final PostReceiptInitiationSource initiationSource;
    private final String purchaseToken;

    public AcknowledgePurchaseUseCaseParams(String p0, PostReceiptInitiationSource p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        purchaseToken = p0;
        initiationSource = p1;
        appInBackground = p2;
        return;
    }

    public boolean getAppInBackground() {
        return appInBackground;
    }

    public final PostReceiptInitiationSource getInitiationSource() {
        return initiationSource;
    }

    public final String getPurchaseToken() {
        return purchaseToken;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.BillingClientUseCase
// ============================================================
package com.revenuecat.purchases.google.usecase;

public abstract class BillingClientUseCase {
    private final boolean backoffForNetworkErrors;
    private final Function2 executeRequestOnUIThread;
    private final int maxRetries;
    private final Function1 onError;
    private int retryAttempt;
    private long retryBackoff;
    private final UseCaseParams useCaseParams;

    public BillingClientUseCase(UseCaseParams p0, Function1 p1, Function2 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        useCaseParams = p0;
        onError = p1;
        executeRequestOnUIThread = p2;
        maxRetries = 3;
        BillingClientUseCaseKt.access$getRETRY_TIMER_START$p();
        retryBackoff = BillingClientUseCaseKt.access$getRETRY_TIMER_START$p(..);
        return;
    }

    public static final void access$forwardError(BillingClientUseCase p0, h20 p1) {
        p0.forwardError(p1);
        return;
    }

    public static final Function1 access$getOnError$p(BillingClientUseCase p0) {
        return onError;
    }

    public static final String access$getStackTrace(BillingClientUseCase p0) {
        p0.getStackTrace();
        return BillingClientUseCase.getStackTrace(..);
    }

    public static final UseCaseParams access$getUseCaseParams$p(BillingClientUseCase p0) {
        return useCaseParams;
    }

    private final void backoffOrErrorIfServiceUnavailable(Function1 p0, h20 p1) {
        new BillingClientUseCase$backoffOrErrorIfServiceUnavailable$$inlined$log$1(LogIntent.GOOGLE_WARNING, this);
        LogIntent.GOOGLE_WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_ca:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1c3:
        useCaseParams.getAppInBackground();
        if (if-eqz(UseCaseParams.getAppInBackground(..))) goto L_1d0;
        BillingClientUseCaseKt.getRETRY_TIMER_MAX_TIME();
      L_1d0:
        BillingClientUseCaseKt.getRETRY_TIMER_SERVICE_UNAVAILABLE_MAX_TIME_FOREGROUND();
      L_1d4:
        xh1.d(retryBackoff, new StringBuilder(..), BillingClientUseCaseKt.getRETRY_TIMER_SERVICE_UNAVAILABLE_MAX_TIME_FOREGROUND(..), Function0.invoke(..));
        if (if-gez(xh1.d(..))) goto L_1e0;
        BillingClientUseCase.retryWithBackoff();
        return;
      L_1e0:
        p0.invoke(p1);
        return;
    }

    private final void backoffOrRetryNetworkError(Function1 p0, h20 p1) {
        BillingClientUseCase.getBackoffForNetworkErrors();
        if (if-eqz(BillingClientUseCase.getBackoffForNetworkErrors(..))) goto L_16;
        BillingClientUseCaseKt.getRETRY_TIMER_MAX_TIME();
        xh1.d(retryBackoff, v1, BillingClientUseCaseKt.getRETRY_TIMER_MAX_TIME(..), v3);
        if (if-gez(xh1.d(..))) goto L_16;
        BillingClientUseCase.retryWithBackoff();
        return;
      L_16:
        BillingClientUseCase.getBackoffForNetworkErrors();
        if (if-nez(BillingClientUseCase.getBackoffForNetworkErrors(..))) goto L_2a;
        if (if-ge(retryAttempt, maxRetries)) goto L_2a;
        retryAttempt = retryAttempt;
        BillingClientUseCase.executeAsync();
        return;
      L_2a:
        p0.invoke(p1);
        return;
    }

    private final void forwardError(h20 p0) {
        new StringBuilder();
        BillingClientUseCase.getErrorMessage();
        new StringBuilder(..).append(BillingClientUseCase.getErrorMessage(..));
        new StringBuilder(..).append(" - ");
        BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription(p0);
        new StringBuilder(..).append(BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription(..));
        new StringBuilder(..).toString();
        new BillingClientUseCase$forwardError$$inlined$log$1(LogIntent.GOOGLE_ERROR, StringBuilder.toString(..));
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1df;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1df;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1df;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1df;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_e6:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1df;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1df;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1df;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1df;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1df;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1df;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1df:
        ErrorsKt.billingResponseToPurchasesError(a, StringBuilder.toString(..));
        LogUtilsKt.errorLog(ErrorsKt.billingResponseToPurchasesError(..));
        onError.invoke(ErrorsKt.billingResponseToPurchasesError(..));
        return;
    }

    private final String getStackTrace() {
        new StringWriter();
        new PrintWriter(new StringWriter(..));
        new RuntimeException("Billing client disconnected stack trace snapshot");
        new RuntimeException(..).printStackTrace(new PrintWriter(..));
        new StringWriter(..).toString();
        StringWriter.toString(..).getClass();
        return StringWriter.toString(..);
    }

    public static void processResult$default(BillingClientUseCase p0, h20 p1, Object p2, Function1 p3, Function1 p4, int p5, Object p6) {
        if (if-nez(p6)) goto L_18;
        if (if-eqz(p6)) goto L_b;
        new BillingClientUseCase$processResult$1(p0);
      L_b:
        if (if-eqz(p5)) goto L_14;
        new BillingClientUseCase$processResult$2(p0);
      L_14:
        p0.processResult(p1, p2, new BillingClientUseCase$processResult$1(..), new BillingClientUseCase$processResult$2(..));
        return;
      L_18:
        ts3.m("Super calls with default arguments not supported in this target, function: processResult");
        return;
    }

    private final void retryWithBackoff() {
        xh1.i(2, retryBackoff, v1);
        BillingClientUseCaseKt.getRETRY_TIMER_MAX_TIME();
        DurationExtensionsKt.min-QTBD994(xh1.i(..), v3, BillingClientUseCaseKt.getRETRY_TIMER_MAX_TIME(..), v5);
        retryBackoff = DurationExtensionsKt.min-QTBD994(..);
        xh1.e(retryBackoff, v1);
        BillingClientUseCase.run(xh1.e(..), v1);
        return;
    }

    public static void run$default(BillingClientUseCase p0, long p1, int p2, Object p3) {
        if (if-nez(p3)) goto L_c;
        if (if-eqz(p2)) goto L_8;
      L_8:
        p0.run(0L, v2);
        return;
      L_c:
        ts3.m("Super calls with default arguments not supported in this target, function: run");
        return;
    }

    public abstract void executeAsync() {
        // native or abstract
    }

    public boolean getBackoffForNetworkErrors() {
        return backoffForNetworkErrors;
    }

    public abstract String getErrorMessage() {
        // native or abstract
    }

    public final Function2 getExecuteRequestOnUIThread() {
        return executeRequestOnUIThread;
    }

    public abstract void onOk(Object p0) {
        // native or abstract
    }

    public final void processResult(h20 p0, Object p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        BillingResponse.Companion.fromCode(a);
        Intrinsics.c(BillingResponse$Companion.fromCode(..), BillingResponse$OK.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_23;
        BillingClientUseCaseKt.access$getRETRY_TIMER_START$p();
        retryBackoff = BillingClientUseCaseKt.access$getRETRY_TIMER_START$p(..);
        p2.invoke(p1);
        return;
      L_23:
        Intrinsics.c(BillingClientUseCaseKt.access$getRETRY_TIMER_START$p(..), BillingResponse$ServiceDisconnected.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_1f5;
        new BillingClientUseCase$processResult$$inlined$log$1(LogIntent.GOOGLE_ERROR);
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ef;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ef;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ef;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ef;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_f6:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ef;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1ef;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ef;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1ef;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ef;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ef;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1ef:
        BillingClientUseCase.run$default(this, 0L, Function0.invoke(..), 1, 0);
        return;
      L_1f5:
        Intrinsics.c(0, BillingResponse$ServiceUnavailable.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_201;
        BillingClientUseCase.backoffOrErrorIfServiceUnavailable(LogWrapperKt.getCurrentLogHandler(..), 0L);
        return;
      L_201:
        Intrinsics.c(0, BillingResponse$NetworkError.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_20a;
      L_20a:
        Intrinsics.c(0, BillingResponse$Error.INSTANCE);
      L_210:
        if (if-eqz(Intrinsics.c(..))) goto L_216;
        BillingClientUseCase.backoffOrRetryNetworkError(LogWrapperKt.getCurrentLogHandler(..), 0L);
        return;
      L_216:
        Function1.invoke(0L);
        return;
    }

    public final void run(long p0) {
        Long.valueOf(p0, v3);
        new BillingClientUseCase$run$1(this);
        executeRequestOnUIThread.invoke(Long.valueOf(..), new BillingClientUseCase$run$1(..));
        return;
    }

    public final void withConnectedClient(x10 p0, Function1 p1) {
        p1.getClass();
        if (if-eqz(p0)) goto L_19;
        p0.F();
        if (if-eqz(y10.F(..))) goto L_10;
      L_10:
      L_11:
        if (if-eqz(0)) goto L_19;
        p1.invoke(0);
      L_19:
      L_1a:
        if (if-nez(0)) goto L_1dd;
        new BillingClientUseCase$withConnectedClient$$inlined$log$1(LogIntent.GOOGLE_WARNING, this);
        LogIntent.GOOGLE_WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dd;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dd;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dd;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1dd;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1dd;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1dd;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1dd;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1dd;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dd;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1dd;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1dd:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.BillingClientUseCaseKt
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class BillingClientUseCaseKt {
    private static final int MAX_RETRIES_DEFAULT = 3;
    private static final long RETRY_TIMER_MAX_TIME;
    private static final long RETRY_TIMER_SERVICE_UNAVAILABLE_MAX_TIME_FOREGROUND;
    private static final long RETRY_TIMER_START;

    static <clinit>() {
        dd0.k0(878, DurationUnit.i);
        RETRY_TIMER_START = dd0.k0(..);
        dd0.k0(15, DurationUnit.w);
        RETRY_TIMER_MAX_TIME = dd0.k0(..);
        dd0.k0(4, DurationUnit.v);
        RETRY_TIMER_SERVICE_UNAVAILABLE_MAX_TIME_FOREGROUND = dd0.k0(..);
        return;
    }

    public static final long access$getRETRY_TIMER_START$p() {
        return BillingClientUseCaseKt.RETRY_TIMER_START;
    }

    public static final long getRETRY_TIMER_MAX_TIME() {
        return BillingClientUseCaseKt.RETRY_TIMER_MAX_TIME;
    }

    public static final long getRETRY_TIMER_SERVICE_UNAVAILABLE_MAX_TIME_FOREGROUND() {
        return BillingClientUseCaseKt.RETRY_TIMER_SERVICE_UNAVAILABLE_MAX_TIME_FOREGROUND;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.ConsumePurchaseUseCase
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class ConsumePurchaseUseCase extends BillingClientUseCase {
    private final Function1 onError;
    private final Function1 onReceive;
    private final ConsumePurchaseUseCaseParams useCaseParams;
    private final Function1 withConnectedClient;

    public ConsumePurchaseUseCase(ConsumePurchaseUseCaseParams p0, Function1 p1, Function1 p2, Function1 p3, Function2 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new BillingClientUseCase(p0, p2, p4);
        useCaseParams = p0;
        onReceive = p1;
        onError = p2;
        withConnectedClient = p3;
        return;
    }

    public static final ConsumePurchaseUseCaseParams access$getUseCaseParams$p(ConsumePurchaseUseCase p0) {
        return useCaseParams;
    }

    public void executeAsync() {
        new ConsumePurchaseUseCase$executeAsync$1(this);
        withConnectedClient.invoke(new ConsumePurchaseUseCase$executeAsync$1(..));
        return;
    }

    public boolean getBackoffForNetworkErrors() {
        useCaseParams.getInitiationSource();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1d;
        if (if-eq(Enum.ordinal(..), 2)) goto L_1d;
        if (if-ne(Enum.ordinal(..), 3)) goto L_18;
        return 1;
      L_18:
        ra0.d();
        return 0;
      L_1d:
        return 0;
    }

    public String getErrorMessage() {
        return "Error consuming purchase";
    }

    public final Function1 getOnError() {
        return onError;
    }

    public final Function1 getOnReceive() {
        return onReceive;
    }

    public final Function1 getWithConnectedClient() {
        return withConnectedClient;
    }

    public void onOk(Object p0) {
        ConsumePurchaseUseCase.onOk(p0);
        return;
    }

    public void onOk(String p0) {
        p0.getClass();
        onReceive.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.ConsumePurchaseUseCaseParams
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class ConsumePurchaseUseCaseParams {
    private final boolean appInBackground;
    private final PostReceiptInitiationSource initiationSource;
    private final String purchaseToken;

    public ConsumePurchaseUseCaseParams(String p0, PostReceiptInitiationSource p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        purchaseToken = p0;
        initiationSource = p1;
        appInBackground = p2;
        return;
    }

    public boolean getAppInBackground() {
        return appInBackground;
    }

    public final PostReceiptInitiationSource getInitiationSource() {
        return initiationSource;
    }

    public final String getPurchaseToken() {
        return purchaseToken;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.GetBillingConfigUseCase
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class GetBillingConfigUseCase extends BillingClientUseCase {
    private final DeviceCache deviceCache;
    private final Function1 onError;
    private final Function1 onReceive;
    private final Function1 withConnectedClient;

    public GetBillingConfigUseCase(GetBillingConfigUseCaseParams p0, DeviceCache p1, Function1 p2, Function1 p3, Function1 p4, Function2 p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new BillingClientUseCase(p0, p3, p5);
        deviceCache = p1;
        onReceive = p2;
        onError = p3;
        withConnectedClient = p4;
        return;
    }

    public void executeAsync() {
        new GetBillingConfigUseCase$executeAsync$1(this);
        withConnectedClient.invoke(new GetBillingConfigUseCase$executeAsync$1(..));
        return;
    }

    public final DeviceCache getDeviceCache() {
        return deviceCache;
    }

    public String getErrorMessage() {
        return "Error getting billing config";
    }

    public final Function1 getOnError() {
        return onError;
    }

    public final Function1 getOnReceive() {
        return onReceive;
    }

    public final Function1 getWithConnectedClient() {
        return withConnectedClient;
    }

    public void onOk(a20 p0) {
        if (if-nez(p0)) goto L_11;
        new PurchasesError(PurchasesErrorCode.StoreProblemError, "Billing config is null even though Google return OK result");
        onError.invoke(new PurchasesError(..));
        return;
      L_11:
        a.getClass();
        deviceCache.setStorefront$purchases_defaultsRelease(a);
        onReceive.invoke(new PurchasesError(..));
        return;
    }

    public void onOk(Object p0) {
        GetBillingConfigUseCase.onOk(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.GetBillingConfigUseCaseParams
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class GetBillingConfigUseCaseParams {
    private final boolean appInBackground;

    public GetBillingConfigUseCaseParams(boolean p0) {
        new Object();
        appInBackground = p0;
        return;
    }

    public static GetBillingConfigUseCaseParams copy$default(GetBillingConfigUseCaseParams p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(appInBackground);
        return GetBillingConfigUseCaseParams.copy(..);
    }

    public final boolean component1() {
        return appInBackground;
    }

    public final GetBillingConfigUseCaseParams copy(boolean p0) {
        new GetBillingConfigUseCaseParams(p0);
        return new GetBillingConfigUseCaseParams(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(appInBackground, appInBackground)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public boolean getAppInBackground() {
        return appInBackground;
    }

    public int hashCode() {
        Boolean.hashCode(appInBackground);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("GetBillingConfigUseCaseParams(appInBackground=");
        sx2.s(new StringBuilder(..), appInBackground, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryProductDetailsUseCase
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryProductDetailsUseCase extends BillingClientUseCase {
    private final Function1 onError;
    private final Function1 onReceive;
    private final QueryProductDetailsUseCaseParams useCaseParams;
    private final Function1 withConnectedClient;

    public QueryProductDetailsUseCase(QueryProductDetailsUseCaseParams p0, Function1 p1, Function1 p2, Function1 p3, Function2 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new BillingClientUseCase(p0, p2, p4);
        useCaseParams = p0;
        onReceive = p1;
        onError = p2;
        withConnectedClient = p3;
        return;
    }

    public static void a(AtomicBoolean p0, QueryProductDetailsUseCase p1, Set p2, String p3, Date p4, yt4 p5, h20 p6, vx4 p7) {
        QueryProductDetailsUseCase.queryProductDetailsAsyncEnsuringOneResponse$lambda$14(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final String access$convertUnfetchedProductStatusCodeToString(QueryProductDetailsUseCase p0, int p1) {
        p0.convertUnfetchedProductStatusCodeToString(p1);
        return QueryProductDetailsUseCase.convertUnfetchedProductStatusCodeToString(..);
    }

    public static final QueryProductDetailsUseCaseParams access$getUseCaseParams$p(QueryProductDetailsUseCase p0) {
        return useCaseParams;
    }

    public static final void access$queryProductDetailsAsyncEnsuringOneResponse(QueryProductDetailsUseCase p0, x10 p1, String p2, Set p3, yt4 p4) {
        p0.queryProductDetailsAsyncEnsuringOneResponse(p1, p2, p3, p4);
        return;
    }

    private final String convertUnfetchedProductStatusCodeToString(int p0) {
        if (if-eqz(p0)) goto L_1b;
        if (if-eq(p0, 2)) goto L_18;
        if (if-eq(p0, 3)) goto L_15;
        if (if-eq(p0, 4)) goto L_12;
        xp5.j(p0, "UNKNOWN_STATUS_CODE: ");
        return xp5.j(..);
      L_12:
        return "NO_ELIGIBLE_OFFER";
      L_15:
        return "PRODUCT_NOT_FOUND";
      L_18:
        return "INVALID_PRODUCT_ID_FORMAT";
      L_1b:
        return "UNKNOWN";
    }

    private final void queryProductDetailsAsyncEnsuringOneResponse(x10 p0, String p1, Set p2, yt4 p3) {
        BillingClientParamBuildersKt.buildQueryProductDetailsParams(p1, p2);
        new AtomicBoolean(0);
        useCaseParams.getDateProvider();
        DateProvider.getNow();
        new Object();
        d = new AtomicBoolean(..);
        e = this;
        i = p2;
        v = p1;
        w = DateProvider.getNow(..);
        A = p3;
        VarHandle.storeStoreFence();
        p0.f(BillingClientParamBuildersKt.buildQueryProductDetailsParams(..), new Object(..));
        return;
        throw p0;
    }

    private static final void queryProductDetailsAsyncEnsuringOneResponse$lambda$14(AtomicBoolean p0, QueryProductDetailsUseCase p1, Set p2, String p3, Date p4, yt4 p5, h20 p6, vx4 p7) {
        p6.getClass();
        p7.getClass();
        p0.getAndSet(1);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_1d0;
        new QueryProductDetailsUseCase$queryProductDetailsAsyncEnsuringOneResponse$lambda$14$$inlined$log$1(LogIntent.GOOGLE_ERROR, p6);
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1cf:
        return;
      L_1d0:
        Function0.invoke(..).trackGoogleQueryProductDetailsRequestIfNeeded(LogWrapperKt.getCurrentLogHandler(..), new StringBuilder(..), p6, "[Purchases] - ");
        p5.b(p6, p7);
        return;
    }

    private final void trackGoogleQueryProductDetailsRequestIfNeeded(Set p0, String p1, h20 p2, Date p3) {
        useCaseParams.getDiagnosticsTrackerIfEnabled();
        if (if-eqz(QueryProductDetailsUseCaseParams.getDiagnosticsTrackerIfEnabled(..))) goto L_24;
        c.getClass();
        useCaseParams.getDateProvider();
        DateProvider.getNow();
        DurationExtensionsKt.between(xh1.e, p3, DateProvider.getNow(..));
        DiagnosticsTracker.trackGoogleQueryProductDetailsRequest-9VgGkz4(p0, p1, a, c, DurationExtensionsKt.between(..), v7);
      L_24:
        return;
    }

    public void executeAsync() {
        useCaseParams.getProductIds();
        new ArrayList();
        Iterable.iterator();
      L_11:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_28;
        Iterable.iterator(..).next();
        Iterator.next(..).length();
        if (if-lez(CharSequence.length(..))) goto L_11;
        new ArrayList(..).add(Iterator.next(..));
      L_28:
        CollectionsKt.q0(new ArrayList(..));
        CollectionsKt.q0(..).isEmpty();
        if (if-eqz(Set.isEmpty(..))) goto L_1fd;
        new QueryProductDetailsUseCase$executeAsync$$inlined$log$1(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f5;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1f5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1f5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_fc:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1f5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1f5;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1f5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1f5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f5;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1f5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1f5:
        onReceive.invoke(EmptyList.d);
        return;
      L_1fd:
        new QueryProductDetailsUseCase$executeAsync$2(onReceive, EmptyList.d);
        withConnectedClient.invoke(new QueryProductDetailsUseCase$executeAsync$2(..));
        return;
    }

    public String getErrorMessage() {
        return "Error when fetching products";
    }

    public final Function1 getOnError() {
        return onError;
    }

    public final Function1 getOnReceive() {
        return onReceive;
    }

    public final Function1 getWithConnectedClient() {
        return withConnectedClient;
    }

    public void onOk(Object p0) {
        QueryProductDetailsUseCase.onOk(p0);
        return;
    }

    public void onOk(vx4 p0) {
        p0.getClass();
        new QueryProductDetailsUseCase$onOk$$inlined$log$1(LogIntent.DEBUG, this);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d1:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1ca:
        new QueryProductDetailsUseCase$onOk$$inlined$log$2(LogIntent.PURCHASE, p0);
        LogIntent.PURCHASE.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_38f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_38f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_38f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_38f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_38f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_38f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_38f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_38f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_38f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_38f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_38f:
        b.getClass();
        b.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_39a;
      L_39a:
      L_39b:
        if (if-eqz(0)) goto L_559;
        new QueryProductDetailsUseCase$onOk$lambda$6$$inlined$log$1(LogIntent.INFO, p0);
        LogIntent.INFO.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_559;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_559;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_559;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_559;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_460:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_559;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_559;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_559;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_559;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_559;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_559;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_559:
        a.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_561;
      L_561:
      L_562:
        if (if-eqz(0)) goto L_731;
        0.iterator();
      L_568:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_731;
        Iterable.iterator(..).next();
        new QueryProductDetailsUseCase$onOk$lambda$9$$inlined$log$1(LogIntent.PURCHASE, Iterator.next(..));
        LogIntent.PURCHASE.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_568;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_568;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_568;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_568;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_635:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_568;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_568;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_568;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_568;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_568;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_568;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_731:
        b.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_738;
      L_738:
      L_739:
        if (if-eqz(0)) goto L_908;
        0.iterator();
      L_73f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_908;
        Iterable.iterator(..).next();
        new QueryProductDetailsUseCase$onOk$lambda$12$$inlined$log$1(LogIntent.INFO, Iterator.next(..), this);
        LogIntent.INFO.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_73f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_73f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_73f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_73f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_80c:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_73f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_73f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_73f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_73f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_73f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_73f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_908:
        a.getClass();
        StoreProductConversionsKt.toStoreProducts(a);
        onReceive.invoke(StoreProductConversionsKt.toStoreProducts(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryProductDetailsUseCaseParams
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryProductDetailsUseCaseParams {
    private final boolean appInBackground;
    private final DateProvider dateProvider;
    private final DiagnosticsTracker diagnosticsTrackerIfEnabled;
    private final Set productIds;
    private final ProductType productType;

    public QueryProductDetailsUseCaseParams(DateProvider p0, DiagnosticsTracker p1, Set p2, ProductType p3, boolean p4) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        dateProvider = p0;
        diagnosticsTrackerIfEnabled = p1;
        productIds = p2;
        productType = p3;
        appInBackground = p4;
        return;
    }

    public QueryProductDetailsUseCaseParams(DateProvider p0, DiagnosticsTracker p1, Set p2, ProductType p3, boolean p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p5)) goto L_9;
        new DefaultDateProvider();
      L_9:
        new QueryProductDetailsUseCaseParams(new DefaultDateProvider(..), p1, p2, p3, p4);
        return;
    }

    public static QueryProductDetailsUseCaseParams copy$default(QueryProductDetailsUseCaseParams p0, DateProvider p1, DiagnosticsTracker p2, Set p3, ProductType p4, boolean p5, int p6, Object p7) {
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
        p0.copy(dateProvider, diagnosticsTrackerIfEnabled, productIds, productType, appInBackground);
        return QueryProductDetailsUseCaseParams.copy(..);
    }

    public final DateProvider component1() {
        return dateProvider;
    }

    public final DiagnosticsTracker component2() {
        return diagnosticsTrackerIfEnabled;
    }

    public final Set component3() {
        return productIds;
    }

    public final ProductType component4() {
        return productType;
    }

    public final boolean component5() {
        return appInBackground;
    }

    public final QueryProductDetailsUseCaseParams copy(DateProvider p0, DiagnosticsTracker p1, Set p2, ProductType p3, boolean p4) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new QueryProductDetailsUseCaseParams(p0, p1, p2, p3, p4);
        return new QueryProductDetailsUseCaseParams(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(dateProvider, dateProvider);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(diagnosticsTrackerIfEnabled, diagnosticsTrackerIfEnabled);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(productIds, productIds);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(productType, productType)) goto L_34;
        return 0;
      L_34:
        if (if-eq(appInBackground, appInBackground)) goto L_3b;
        return 0;
      L_3b:
        return 1;
    }

    public boolean getAppInBackground() {
        return appInBackground;
    }

    public final DateProvider getDateProvider() {
        return dateProvider;
    }

    public final DiagnosticsTracker getDiagnosticsTrackerIfEnabled() {
        return diagnosticsTrackerIfEnabled;
    }

    public final Set getProductIds() {
        return productIds;
    }

    public final ProductType getProductType() {
        return productType;
    }

    public int hashCode() {
        dateProvider.hashCode();
        if (if-nez(diagnosticsTrackerIfEnabled)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        productIds.hashCode();
        productType.hashCode();
        Boolean.hashCode(appInBackground);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("QueryProductDetailsUseCaseParams(dateProvider=");
        new StringBuilder(..).append(dateProvider);
        new StringBuilder(..).append(", diagnosticsTrackerIfEnabled=");
        new StringBuilder(..).append(diagnosticsTrackerIfEnabled);
        new StringBuilder(..).append(", productIds=");
        new StringBuilder(..).append(productIds);
        new StringBuilder(..).append(", productType=");
        new StringBuilder(..).append(productType);
        new StringBuilder(..).append(", appInBackground=");
        sx2.s(new StringBuilder(..), appInBackground, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchaseHistoryUseCase
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryPurchaseHistoryUseCase extends BillingClientUseCase {
    private final Function1 onError;
    private final Function1 onReceive;
    private final QueryPurchaseHistoryUseCaseParams useCaseParams;
    private final Function1 withConnectedClient;

    public QueryPurchaseHistoryUseCase(QueryPurchaseHistoryUseCaseParams p0, Function1 p1, Function1 p2, Function1 p3, Function2 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new BillingClientUseCase(p0, p2, p4);
        useCaseParams = p0;
        onReceive = p1;
        onError = p2;
        withConnectedClient = p3;
        return;
    }

    public static final QueryPurchaseHistoryUseCaseParams access$getUseCaseParams$p(QueryPurchaseHistoryUseCase p0) {
        return useCaseParams;
    }

    public static final void access$trackGoogleQueryPurchaseHistoryRequestIfNeeded(QueryPurchaseHistoryUseCase p0, String p1, h20 p2, Date p3) {
        p0.trackGoogleQueryPurchaseHistoryRequestIfNeeded(p1, p2, p3);
        return;
    }

    private final void trackGoogleQueryPurchaseHistoryRequestIfNeeded(String p0, h20 p1, Date p2) {
        useCaseParams.getDiagnosticsTrackerIfEnabled();
        if (if-eqz(QueryPurchaseHistoryUseCaseParams.getDiagnosticsTrackerIfEnabled(..))) goto L_23;
        c.getClass();
        useCaseParams.getDateProvider();
        DateProvider.getNow();
        DurationExtensionsKt.between(xh1.e, p2, DateProvider.getNow(..));
        DiagnosticsTracker.trackGoogleQueryPurchaseHistoryRequest-Wn2Vu4Y(p0, a, c, DurationExtensionsKt.between(..), v6);
      L_23:
        return;
    }

    public void executeAsync() {
        new QueryPurchaseHistoryUseCase$executeAsync$1(this);
        withConnectedClient.invoke(new QueryPurchaseHistoryUseCase$executeAsync$1(..));
        return;
    }

    public String getErrorMessage() {
        return "Error receiving purchase history";
    }

    public final Function1 getOnError() {
        return onError;
    }

    public final Function1 getOnReceive() {
        return onReceive;
    }

    public final Function1 getWithConnectedClient() {
        return withConnectedClient;
    }

    public void onOk(Object p0) {
        QueryPurchaseHistoryUseCase.onOk(p0);
        return;
    }

    public void onOk(List p0) {
        if (if-nez(p0)) goto L_6;
      L_6:
        onReceive.invoke(EmptyList.d);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchaseHistoryUseCaseParams
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryPurchaseHistoryUseCaseParams {
    private final boolean appInBackground;
    private final DateProvider dateProvider;
    private final DiagnosticsTracker diagnosticsTrackerIfEnabled;
    private final String productType;

    public QueryPurchaseHistoryUseCaseParams(DateProvider p0, DiagnosticsTracker p1, String p2, boolean p3) {
        p0.getClass();
        p2.getClass();
        new Object();
        dateProvider = p0;
        diagnosticsTrackerIfEnabled = p1;
        productType = p2;
        appInBackground = p3;
        return;
    }

    public QueryPurchaseHistoryUseCaseParams(DateProvider p0, DiagnosticsTracker p1, String p2, boolean p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_9;
        new DefaultDateProvider();
      L_9:
        new QueryPurchaseHistoryUseCaseParams(new DefaultDateProvider(..), p1, p2, p3);
        return;
    }

    public static QueryPurchaseHistoryUseCaseParams copy$default(QueryPurchaseHistoryUseCaseParams p0, DateProvider p1, DiagnosticsTracker p2, String p3, boolean p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(dateProvider, diagnosticsTrackerIfEnabled, productType, appInBackground);
        return QueryPurchaseHistoryUseCaseParams.copy(..);
    }

    public final DateProvider component1() {
        return dateProvider;
    }

    public final DiagnosticsTracker component2() {
        return diagnosticsTrackerIfEnabled;
    }

    public final String component3() {
        return productType;
    }

    public final boolean component4() {
        return appInBackground;
    }

    public final QueryPurchaseHistoryUseCaseParams copy(DateProvider p0, DiagnosticsTracker p1, String p2, boolean p3) {
        p0.getClass();
        p2.getClass();
        new QueryPurchaseHistoryUseCaseParams(p0, p1, p2, p3);
        return new QueryPurchaseHistoryUseCaseParams(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(dateProvider, dateProvider);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(diagnosticsTrackerIfEnabled, diagnosticsTrackerIfEnabled);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(productType, productType);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(appInBackground, appInBackground)) goto L_34;
        return 0;
      L_34:
        return 1;
    }

    public boolean getAppInBackground() {
        return appInBackground;
    }

    public final DateProvider getDateProvider() {
        return dateProvider;
    }

    public final DiagnosticsTracker getDiagnosticsTrackerIfEnabled() {
        return diagnosticsTrackerIfEnabled;
    }

    public final String getProductType() {
        return productType;
    }

    public int hashCode() {
        dateProvider.hashCode();
        if (if-nez(diagnosticsTrackerIfEnabled)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        xp5.f(Object.hashCode(..), productType, 31);
        Boolean.hashCode(appInBackground);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("QueryPurchaseHistoryUseCaseParams(dateProvider=");
        new StringBuilder(..).append(dateProvider);
        new StringBuilder(..).append(", diagnosticsTrackerIfEnabled=");
        new StringBuilder(..).append(diagnosticsTrackerIfEnabled);
        new StringBuilder(..).append(", productType=");
        new StringBuilder(..).append(productType);
        new StringBuilder(..).append(", appInBackground=");
        sx2.s(new StringBuilder(..), appInBackground, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchasesByTypeUseCase
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryPurchasesByTypeUseCase extends BillingClientUseCase {
    private final Function1 onError;
    private final Function1 onSuccess;
    private final QueryPurchasesByTypeUseCaseParams useCaseParams;
    private final Function1 withConnectedClient;

    public QueryPurchasesByTypeUseCase(QueryPurchasesByTypeUseCaseParams p0, Function1 p1, Function1 p2, Function1 p3, Function2 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new BillingClientUseCase(p0, p2, p4);
        useCaseParams = p0;
        onSuccess = p1;
        onError = p2;
        withConnectedClient = p3;
        return;
    }

    public static void a(AtomicBoolean p0, QueryPurchasesByTypeUseCase p1, String p2, Date p3, jx4 p4, h20 p5, List p6) {
        QueryPurchasesByTypeUseCase.queryPurchasesAsyncWithTrackingEnsuringOneResponse$lambda$2(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final QueryPurchasesByTypeUseCaseParams access$getUseCaseParams$p(QueryPurchasesByTypeUseCase p0) {
        return useCaseParams;
    }

    public static final void access$queryPurchasesAsyncWithTrackingEnsuringOneResponse(QueryPurchasesByTypeUseCase p0, x10 p1, String p2, yx4 p3, jx4 p4) {
        p0.queryPurchasesAsyncWithTrackingEnsuringOneResponse(p1, p2, p3, p4);
        return;
    }

    public static final Map access$toMapOfGooglePurchaseWrapper(QueryPurchasesByTypeUseCase p0, List p1, String p2) {
        p0.toMapOfGooglePurchaseWrapper(p1, p2);
        return QueryPurchasesByTypeUseCase.toMapOfGooglePurchaseWrapper(..);
    }

    private final void queryPurchasesAsyncWithTrackingEnsuringOneResponse(x10 p0, String p1, yx4 p2, jx4 p3) {
        new AtomicBoolean(0);
        useCaseParams.getDateProvider();
        DateProvider.getNow();
        new Object();
        e = new AtomicBoolean(..);
        i = this;
        d = p1;
        v = DateProvider.getNow(..);
        w = p3;
        VarHandle.storeStoreFence();
        p0.g(p2, new Object(..));
        return;
    }

    private static final void queryPurchasesAsyncWithTrackingEnsuringOneResponse$lambda$2(AtomicBoolean p0, QueryPurchasesByTypeUseCase p1, String p2, Date p3, jx4 p4, h20 p5, List p6) {
        p5.getClass();
        p6.getClass();
        p0.getAndSet(1);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_1d0;
        new QueryPurchasesByTypeUseCase$queryPurchasesAsyncWithTrackingEnsuringOneResponse$lambda$2$$inlined$log$1(LogIntent.GOOGLE_ERROR, p5);
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1cf:
        return;
      L_1d0:
        new ArrayList();
        p6.iterator();
      L_1d9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1ed;
        Iterable.iterator(..).next();
        Iterator.next(..).a();
        sk0.t(Purchase.a(..), new ArrayList(..));
      L_1ed:
        Function0.invoke(..).trackGoogleQueryPurchasesRequestIfNeeded(LogWrapperKt.getCurrentLogHandler(..), new ArrayList(..), p5, new StringBuilder(..));
        "[Purchases] - ".a(p5, p6);
        return;
    }

    private final Map toMapOfGooglePurchaseWrapper(List p0, String p1) {
        ok0.p(p0, 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_f;
      L_f:
        new LinkedHashMap(16);
        p0.iterator();
      L_18:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_43;
        Iterable.iterator(..).next();
        Iterator.next(..).b();
        Purchase.b(..).getClass();
        UtilsKt.sha1(Purchase.b(..));
        ProductTypeConversionsKt.toRevenueCatProductType(p1);
        StoreTransactionConversionsKt.toStoreTransaction$default(Iterator.next(..), ProductTypeConversionsKt.toRevenueCatProductType(..), 0, 0, 0, 0, 30, 0);
        new LinkedHashMap(..).put(UtilsKt.sha1(..), StoreTransactionConversionsKt.toStoreTransaction$default(..));
      L_43:
        return new LinkedHashMap(..);
    }

    private final void trackGoogleQueryPurchasesRequestIfNeeded(String p0, List p1, h20 p2, Date p3) {
        useCaseParams.getDiagnosticsTrackerIfEnabled();
        if (if-eqz(QueryPurchasesByTypeUseCaseParams.getDiagnosticsTrackerIfEnabled(..))) goto L_24;
        c.getClass();
        useCaseParams.getDateProvider();
        DateProvider.getNow();
        DurationExtensionsKt.between(xh1.e, p3, DateProvider.getNow(..));
        DiagnosticsTracker.trackGoogleQueryPurchasesRequest-zkXUZaI(p0, a, c, DurationExtensionsKt.between(..), v6, p1);
      L_24:
        return;
    }

    public void executeAsync() {
        new QueryPurchasesByTypeUseCase$executeAsync$1(this);
        withConnectedClient.invoke(new QueryPurchasesByTypeUseCase$executeAsync$1(..));
        return;
    }

    public String getErrorMessage() {
        new StringBuilder("Error when querying purchases of type ");
        useCaseParams.getProductType();
        new StringBuilder(..).append(QueryPurchasesByTypeUseCaseParams.getProductType(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final Function1 getOnError() {
        return onError;
    }

    public final Function1 getOnSuccess() {
        return onSuccess;
    }

    public final Function1 getWithConnectedClient() {
        return withConnectedClient;
    }

    public void onOk(Object p0) {
        QueryPurchasesByTypeUseCase.onOk(p0);
        return;
    }

    public void onOk(Map p0) {
        p0.getClass();
        onSuccess.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchasesByTypeUseCaseParams
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryPurchasesByTypeUseCaseParams {
    private final boolean appInBackground;
    private final DateProvider dateProvider;
    private final DiagnosticsTracker diagnosticsTrackerIfEnabled;
    private final String productType;

    public QueryPurchasesByTypeUseCaseParams(DateProvider p0, DiagnosticsTracker p1, boolean p2, String p3) {
        p0.getClass();
        p3.getClass();
        new Object();
        dateProvider = p0;
        diagnosticsTrackerIfEnabled = p1;
        appInBackground = p2;
        productType = p3;
        return;
    }

    public QueryPurchasesByTypeUseCaseParams(DateProvider p0, DiagnosticsTracker p1, boolean p2, String p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_9;
        new DefaultDateProvider();
      L_9:
        new QueryPurchasesByTypeUseCaseParams(new DefaultDateProvider(..), p1, p2, p3);
        return;
    }

    public static QueryPurchasesByTypeUseCaseParams copy$default(QueryPurchasesByTypeUseCaseParams p0, DateProvider p1, DiagnosticsTracker p2, boolean p3, String p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(dateProvider, diagnosticsTrackerIfEnabled, appInBackground, productType);
        return QueryPurchasesByTypeUseCaseParams.copy(..);
    }

    public final DateProvider component1() {
        return dateProvider;
    }

    public final DiagnosticsTracker component2() {
        return diagnosticsTrackerIfEnabled;
    }

    public final boolean component3() {
        return appInBackground;
    }

    public final String component4() {
        return productType;
    }

    public final QueryPurchasesByTypeUseCaseParams copy(DateProvider p0, DiagnosticsTracker p1, boolean p2, String p3) {
        p0.getClass();
        p3.getClass();
        new QueryPurchasesByTypeUseCaseParams(p0, p1, p2, p3);
        return new QueryPurchasesByTypeUseCaseParams(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(dateProvider, dateProvider);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(diagnosticsTrackerIfEnabled, diagnosticsTrackerIfEnabled);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(appInBackground, appInBackground)) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(productType, productType);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        return 1;
    }

    public boolean getAppInBackground() {
        return appInBackground;
    }

    public final DateProvider getDateProvider() {
        return dateProvider;
    }

    public final DiagnosticsTracker getDiagnosticsTrackerIfEnabled() {
        return diagnosticsTrackerIfEnabled;
    }

    public final String getProductType() {
        return productType;
    }

    public int hashCode() {
        dateProvider.hashCode();
        if (if-nez(diagnosticsTrackerIfEnabled)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        xp5.e(Object.hashCode(..), 31, appInBackground);
        productType.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("QueryPurchasesByTypeUseCaseParams(dateProvider=");
        new StringBuilder(..).append(dateProvider);
        new StringBuilder(..).append(", diagnosticsTrackerIfEnabled=");
        new StringBuilder(..).append(diagnosticsTrackerIfEnabled);
        new StringBuilder(..).append(", appInBackground=");
        new StringBuilder(..).append(appInBackground);
        new StringBuilder(..).append(", productType=");
        sx2.r(new StringBuilder(..), productType, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchasesUseCase
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryPurchasesUseCase extends BillingClientUseCase {
    private final Function1 onError;
    private final Function1 onSuccess;
    private final QueryPurchasesUseCaseParams useCaseParams;
    private final Function1 withConnectedClient;

    public QueryPurchasesUseCase(QueryPurchasesUseCaseParams p0, Function1 p1, Function1 p2, Function1 p3, Function2 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new BillingClientUseCase(p0, p2, p4);
        useCaseParams = p0;
        onSuccess = p1;
        onError = p2;
        withConnectedClient = p3;
        return;
    }

    public static final void access$queryInApps(QueryPurchasesUseCase p0, Function1 p1, Function1 p2) {
        p0.queryInApps(p1, p2);
        return;
    }

    public static final void access$querySubscriptions(QueryPurchasesUseCase p0, Function1 p1, Function1 p2) {
        p0.querySubscriptions(p1, p2);
        return;
    }

    private final void queryInApps(Function1 p0, Function1 p1) {
        useCaseParams.getDateProvider();
        useCaseParams.getDiagnosticsTrackerIfEnabled();
        useCaseParams.getAppInBackground();
        new QueryPurchasesByTypeUseCaseParams(QueryPurchasesUseCaseParams.getDateProvider(..), QueryPurchasesUseCaseParams.getDiagnosticsTrackerIfEnabled(..), QueryPurchasesUseCaseParams.getAppInBackground(..), "inapp");
        BillingClientUseCase.getExecuteRequestOnUIThread();
        new QueryPurchasesByTypeUseCase(new QueryPurchasesByTypeUseCaseParams(..), p0, p1, withConnectedClient, BillingClientUseCase.getExecuteRequestOnUIThread(..));
        BillingClientUseCase.run$default(new QueryPurchasesByTypeUseCase(..), 0L, p0, 1, 0);
        return;
    }

    private final void querySubscriptions(Function1 p0, Function1 p1) {
        useCaseParams.getDateProvider();
        useCaseParams.getDiagnosticsTrackerIfEnabled();
        useCaseParams.getAppInBackground();
        new QueryPurchasesByTypeUseCaseParams(QueryPurchasesUseCaseParams.getDateProvider(..), QueryPurchasesUseCaseParams.getDiagnosticsTrackerIfEnabled(..), QueryPurchasesUseCaseParams.getAppInBackground(..), "subs");
        BillingClientUseCase.getExecuteRequestOnUIThread();
        new QueryPurchasesByTypeUseCase(new QueryPurchasesByTypeUseCaseParams(..), p0, p1, withConnectedClient, BillingClientUseCase.getExecuteRequestOnUIThread(..));
        BillingClientUseCase.run$default(new QueryPurchasesByTypeUseCase(..), 0L, p0, 1, 0);
        return;
    }

    public void executeAsync() {
        new QueryPurchasesUseCase$executeAsync$1(this);
        withConnectedClient.invoke(new QueryPurchasesUseCase$executeAsync$1(..));
        return;
    }

    public String getErrorMessage() {
        return "Error when querying purchases";
    }

    public final Function1 getOnError() {
        return onError;
    }

    public final Function1 getOnSuccess() {
        return onSuccess;
    }

    public final Function1 getWithConnectedClient() {
        return withConnectedClient;
    }

    public void onOk(Object p0) {
        QueryPurchasesUseCase.onOk(p0);
        return;
    }

    public void onOk(Map p0) {
        p0.getClass();
        onSuccess.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchasesUseCaseParams
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryPurchasesUseCaseParams {
    private final boolean appInBackground;
    private final DateProvider dateProvider;
    private final DiagnosticsTracker diagnosticsTrackerIfEnabled;

    public QueryPurchasesUseCaseParams(DateProvider p0, DiagnosticsTracker p1, boolean p2) {
        p0.getClass();
        new Object();
        dateProvider = p0;
        diagnosticsTrackerIfEnabled = p1;
        appInBackground = p2;
        return;
    }

    public QueryPurchasesUseCaseParams(DateProvider p0, DiagnosticsTracker p1, boolean p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_9;
        new DefaultDateProvider();
      L_9:
        new QueryPurchasesUseCaseParams(new DefaultDateProvider(..), p1, p2);
        return;
    }

    public static QueryPurchasesUseCaseParams copy$default(QueryPurchasesUseCaseParams p0, DateProvider p1, DiagnosticsTracker p2, boolean p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(dateProvider, diagnosticsTrackerIfEnabled, appInBackground);
        return QueryPurchasesUseCaseParams.copy(..);
    }

    public final DateProvider component1() {
        return dateProvider;
    }

    public final DiagnosticsTracker component2() {
        return diagnosticsTrackerIfEnabled;
    }

    public final boolean component3() {
        return appInBackground;
    }

    public final QueryPurchasesUseCaseParams copy(DateProvider p0, DiagnosticsTracker p1, boolean p2) {
        p0.getClass();
        new QueryPurchasesUseCaseParams(p0, p1, p2);
        return new QueryPurchasesUseCaseParams(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(dateProvider, dateProvider);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(diagnosticsTrackerIfEnabled, diagnosticsTrackerIfEnabled);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(appInBackground, appInBackground)) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public boolean getAppInBackground() {
        return appInBackground;
    }

    public final DateProvider getDateProvider() {
        return dateProvider;
    }

    public final DiagnosticsTracker getDiagnosticsTrackerIfEnabled() {
        return diagnosticsTrackerIfEnabled;
    }

    public int hashCode() {
        dateProvider.hashCode();
        if (if-nez(diagnosticsTrackerIfEnabled)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        Boolean.hashCode(appInBackground);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("QueryPurchasesUseCaseParams(dateProvider=");
        new StringBuilder(..).append(dateProvider);
        new StringBuilder(..).append(", diagnosticsTrackerIfEnabled=");
        new StringBuilder(..).append(diagnosticsTrackerIfEnabled);
        new StringBuilder(..).append(", appInBackground=");
        sx2.s(new StringBuilder(..), appInBackground, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.UseCaseParams
// ============================================================
package com.revenuecat.purchases.google.usecase;

public abstract class UseCaseParams {
    public abstract boolean getAppInBackground() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.AppClass_009 (orig: a)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.google.usecase.AppClass_009
package com.revenuecat.purchases.google.usecase;

public final class AppClass_009 /* orig: a */ {
    public BillingClientUseCase d;

    public void a(h20 p0, List p1) {
        QueryPurchasesByTypeUseCase$executeAsync$1.a(d, p0, p1);
        return;
    }

    public void b(h20 p0, vx4 p1) {
        QueryProductDetailsUseCase$executeAsync$2.a(d, p0, p1);
        return;
    }

    public void c(h20 p0) {
        AcknowledgePurchaseUseCase$executeAsync$1.a(d, p0);
        return;
    }

    public void d(h20 p0, String p1) {
        ConsumePurchaseUseCase$executeAsync$1.a(d, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.AppClass_010 (orig: b)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.google.usecase.AppClass_010
package com.revenuecat.purchases.google.usecase;

public final class AppClass_010 /* orig: b */ {
    public AtomicBoolean a;
    public GetBillingConfigUseCase b;

    public final void a(h20 p0, a20 p1) {
        GetBillingConfigUseCase$executeAsync$1.a(a, b, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.AppClass_011 (orig: c)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.google.usecase.AppClass_011
package com.revenuecat.purchases.google.usecase;

public final class AppClass_011 /* orig: c */ {
    public AtomicBoolean d;
    public QueryPurchaseHistoryUseCase e;
    public Date i;

    public final void a(h20 p0, List p1) {
        QueryPurchaseHistoryUseCase$executeAsync$1.a(d, e, i, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.AcknowledgePurchaseUseCase$executeAsync$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class AcknowledgePurchaseUseCase$executeAsync$1 extends Lambda {
    final AcknowledgePurchaseUseCase this$0;

    public AcknowledgePurchaseUseCase$executeAsync$1(AcknowledgePurchaseUseCase p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public static void a(AcknowledgePurchaseUseCase p0, h20 p1) {
        AcknowledgePurchaseUseCase$executeAsync$1.invoke$lambda$0(p0, p1);
        return;
    }

    private static final void invoke$lambda$0(AcknowledgePurchaseUseCase p0, h20 p1) {
        p1.getClass();
        AcknowledgePurchaseUseCase.access$getUseCaseParams$p(p0);
        AcknowledgePurchaseUseCaseParams.getPurchaseToken();
        new AcknowledgePurchaseUseCase$executeAsync$1$1$1(p0);
        BillingClientUseCase.processResult$default(p0, p1, AcknowledgePurchaseUseCaseParams.getPurchaseToken(..), 0, new AcknowledgePurchaseUseCase$executeAsync$1$1$1(..), 4, 0);
        return;
    }

    public Object invoke(Object p0) {
        AcknowledgePurchaseUseCase$executeAsync$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(x10 p0) {
        p0.getClass();
        AcknowledgePurchaseUseCase.access$getUseCaseParams$p(this$0);
        AcknowledgePurchaseUseCaseParams.getPurchaseToken();
        if (if-eqz(AcknowledgePurchaseUseCaseParams.getPurchaseToken(..))) goto L_27;
        new r02(2);
        e = AcknowledgePurchaseUseCaseParams.getPurchaseToken(..);
        new Object();
        d = this$0;
        VarHandle.storeStoreFence();
        p0.a(new r02(..), new Object(..));
        return;
      L_27:
        ra0.j("Purchase token must be set");
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.AcknowledgePurchaseUseCase$executeAsync$1$1$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class AcknowledgePurchaseUseCase$executeAsync$1$1$1 extends Lambda {
    final AcknowledgePurchaseUseCase this$0;

    public AcknowledgePurchaseUseCase$executeAsync$1$1$1(AcknowledgePurchaseUseCase p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AcknowledgePurchaseUseCase$executeAsync$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(h20 p0) {
        p0.getClass();
        if (if-ne(a, 8)) goto L_1df;
        AcknowledgePurchaseUseCase.access$getUseCaseParams$p(this$0);
        AcknowledgePurchaseUseCaseParams.getInitiationSource();
        if (if-ne(AcknowledgePurchaseUseCaseParams.getInitiationSource(..), PostReceiptInitiationSource.RESTORE)) goto L_1df;
        new AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1(LogIntent.GOOGLE_WARNING, "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.");
        LogIntent.GOOGLE_WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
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
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_e3:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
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
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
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
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1df:
        new StringBuilder();
        this$0.getErrorMessage();
        new StringBuilder(..).append(AcknowledgePurchaseUseCase.getErrorMessage(..));
        new StringBuilder(..).append(" - ");
        BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription(p0);
        new StringBuilder(..).append(BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription(..));
        new StringBuilder(..).toString();
        new AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2(LogIntent.GOOGLE_ERROR, StringBuilder.toString(..));
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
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
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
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
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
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
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_3c4:
        this$0.getOnError();
        ErrorsKt.billingResponseToPurchasesError(a, StringBuilder.toString(..));
        Function1.invoke(ErrorsKt.billingResponseToPurchasesError(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $underlyingErrorMessage$inlined;

    public AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1(LogIntent p0, String p1) {
        $intent = p0;
        $underlyingErrorMessage$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1.invoke();
        return AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        new StringBuilder(..).append($underlyingErrorMessage$inlined);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2 extends Lambda {
    final LogIntent $intent;
    final String $underlyingErrorMessage$inlined;

    public AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2(LogIntent p0, String p1) {
        $intent = p0;
        $underlyingErrorMessage$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2.invoke();
        return AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        new StringBuilder(..).append($underlyingErrorMessage$inlined);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.BillingClientUseCase$backoffOrErrorIfServiceUnavailable$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class BillingClientUseCase$backoffOrErrorIfServiceUnavailable$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final BillingClientUseCase this$0;

    public BillingClientUseCase$backoffOrErrorIfServiceUnavailable$$inlined$log$1(LogIntent p0, BillingClientUseCase p1) {
        $intent = p0;
        this$0 = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingClientUseCase$backoffOrErrorIfServiceUnavailable$$inlined$log$1.invoke();
        return BillingClientUseCase$backoffOrErrorIfServiceUnavailable$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        BillingClientUseCase.access$getUseCaseParams$p(this$0);
        UseCaseParams.getAppInBackground();
        Boolean.valueOf(UseCaseParams.getAppInBackground(..));
        sx2.t(v8, 1, "Billing is unavailable. Will retry with backoff. App is in background: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.BillingClientUseCase$forwardError$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class BillingClientUseCase$forwardError$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $underlyingErrorMessage$inlined;

    public BillingClientUseCase$forwardError$$inlined$log$1(LogIntent p0, String p1) {
        $intent = p0;
        $underlyingErrorMessage$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingClientUseCase$forwardError$$inlined$log$1.invoke();
        return BillingClientUseCase$forwardError$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        new StringBuilder(..).append($underlyingErrorMessage$inlined);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.BillingClientUseCase$processResult$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class BillingClientUseCase$processResult$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public BillingClientUseCase$processResult$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingClientUseCase$processResult$$inlined$log$1.invoke();
        return BillingClientUseCase$processResult$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Billing Service disconnected");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.BillingClientUseCase$processResult$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class BillingClientUseCase$processResult$1 extends FunctionReferenceImpl {
    public BillingClientUseCase$processResult$1(Object p0) {
        new FunctionReference(1, p0, BillingClientUseCase.class, "onOk", "onOk(Ljava/lang/Object;)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        BillingClientUseCase$processResult$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Object p0) {
        receiver.onOk(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.BillingClientUseCase$processResult$2
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class BillingClientUseCase$processResult$2 extends FunctionReferenceImpl {
    public BillingClientUseCase$processResult$2(Object p0) {
        new FunctionReference(1, p0, BillingClientUseCase.class, "forwardError", "forwardError(Lcom/android/billingclient/api/BillingResult;)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        BillingClientUseCase$processResult$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(h20 p0) {
        p0.getClass();
        BillingClientUseCase.access$forwardError(receiver, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.BillingClientUseCase$run$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class BillingClientUseCase$run$1 extends Lambda {
    final BillingClientUseCase this$0;

    public BillingClientUseCase$run$1(BillingClientUseCase p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingClientUseCase$run$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        if (if-nez(p0)) goto L_8;
        this$0.executeAsync();
        return;
      L_8:
        BillingClientUseCase.access$getOnError$p(this$0);
        Function1.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.BillingClientUseCase$withConnectedClient$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class BillingClientUseCase$withConnectedClient$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final BillingClientUseCase this$0;

    public BillingClientUseCase$withConnectedClient$$inlined$log$1(LogIntent p0, BillingClientUseCase p1) {
        $intent = p0;
        this$0 = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingClientUseCase$withConnectedClient$$inlined$log$1.invoke();
        return BillingClientUseCase$withConnectedClient$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        BillingClientUseCase.access$getStackTrace(this$0);
        sx2.t(v8, 1, "Billing is disconnected and purchase methods won't work. Stacktrace: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.ConsumePurchaseUseCase$executeAsync$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class ConsumePurchaseUseCase$executeAsync$1 extends Lambda {
    final ConsumePurchaseUseCase this$0;

    public ConsumePurchaseUseCase$executeAsync$1(ConsumePurchaseUseCase p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public static void a(ConsumePurchaseUseCase p0, h20 p1, String p2) {
        ConsumePurchaseUseCase$executeAsync$1.invoke$lambda$0(p0, p1, p2);
        return;
    }

    private static final void invoke$lambda$0(ConsumePurchaseUseCase p0, h20 p1, String p2) {
        p1.getClass();
        p2.getClass();
        new ConsumePurchaseUseCase$executeAsync$1$1$1(p0);
        BillingClientUseCase.processResult$default(p0, p1, p2, 0, new ConsumePurchaseUseCase$executeAsync$1$1$1(..), 4, 0);
        return;
    }

    public Object invoke(Object p0) {
        ConsumePurchaseUseCase$executeAsync$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(x10 p0) {
        p0.getClass();
        ConsumePurchaseUseCase.access$getUseCaseParams$p(this$0);
        ConsumePurchaseUseCaseParams.getPurchaseToken();
        if (if-eqz(ConsumePurchaseUseCaseParams.getPurchaseToken(..))) goto L_26;
        new s02();
        b = ConsumePurchaseUseCaseParams.getPurchaseToken(..);
        new Object();
        d = this$0;
        VarHandle.storeStoreFence();
        p0.b(new s02(..), new Object(..));
        return;
      L_26:
        ra0.j("Purchase token must be set");
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.ConsumePurchaseUseCase$executeAsync$1$1$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class ConsumePurchaseUseCase$executeAsync$1$1$1 extends Lambda {
    final ConsumePurchaseUseCase this$0;

    public ConsumePurchaseUseCase$executeAsync$1$1$1(ConsumePurchaseUseCase p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        ConsumePurchaseUseCase$executeAsync$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(h20 p0) {
        p0.getClass();
        if (if-ne(a, 8)) goto L_1df;
        ConsumePurchaseUseCase.access$getUseCaseParams$p(this$0);
        ConsumePurchaseUseCaseParams.getInitiationSource();
        if (if-ne(ConsumePurchaseUseCaseParams.getInitiationSource(..), PostReceiptInitiationSource.RESTORE)) goto L_1df;
        new ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1(LogIntent.GOOGLE_WARNING, "Couldn't consume purchase after restoring it, this most likely means the product has already been consumed.");
        LogIntent.GOOGLE_WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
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
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_e3:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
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
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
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
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1df:
        new StringBuilder();
        this$0.getErrorMessage();
        new StringBuilder(..).append(ConsumePurchaseUseCase.getErrorMessage(..));
        new StringBuilder(..).append(" - ");
        BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription(p0);
        new StringBuilder(..).append(BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription(..));
        new StringBuilder(..).toString();
        new ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2(LogIntent.GOOGLE_ERROR, StringBuilder.toString(..));
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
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
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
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
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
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
        if (if-gtz(Enum.compareTo(..))) goto L_3c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_3c4:
        this$0.getOnError();
        ErrorsKt.billingResponseToPurchasesError(a, StringBuilder.toString(..));
        Function1.invoke(ErrorsKt.billingResponseToPurchasesError(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $underlyingErrorMessage$inlined;

    public ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1(LogIntent p0, String p1) {
        $intent = p0;
        $underlyingErrorMessage$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1.invoke();
        return ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        new StringBuilder(..).append($underlyingErrorMessage$inlined);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2 extends Lambda {
    final LogIntent $intent;
    final String $underlyingErrorMessage$inlined;

    public ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2(LogIntent p0, String p1) {
        $intent = p0;
        $underlyingErrorMessage$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2.invoke();
        return ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        new StringBuilder(..).append($underlyingErrorMessage$inlined);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.GetBillingConfigUseCase$executeAsync$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class GetBillingConfigUseCase$executeAsync$1 extends Lambda {
    final GetBillingConfigUseCase this$0;

    public GetBillingConfigUseCase$executeAsync$1(GetBillingConfigUseCase p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public static void a(AtomicBoolean p0, GetBillingConfigUseCase p1, h20 p2, a20 p3) {
        GetBillingConfigUseCase$executeAsync$1.invoke$lambda$1(p0, p1, p2, p3);
        return;
    }

    private static final void invoke$lambda$1(AtomicBoolean p0, GetBillingConfigUseCase p1, h20 p2, a20 p3) {
        p2.getClass();
        p0.getAndSet(1);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_1cd;
        new GetBillingConfigUseCase$executeAsync$1$invoke$lambda$1$$inlined$log$1(LogIntent.GOOGLE_ERROR, p2);
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1cc:
        return;
      L_1cd:
        BillingClientUseCase.processResult$default(Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..), new StringBuilder(..), 0, 0, 12, 0);
        return;
    }

    public Object invoke(Object p0) {
        GetBillingConfigUseCase$executeAsync$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(x10 p0) {
        p0.getClass();
        new AtomicBoolean(0);
        new Object();
        a = new AtomicBoolean(..);
        b = this$0;
        VarHandle.storeStoreFence();
        p0.getClass();
        new vw6(1);
        e = p0;
        i = new Object(..);
        VarHandle.storeStoreFence();
        new j65(10);
        e = p0;
        i = new Object(..);
        VarHandle.storeStoreFence();
        p0.s();
        p0.j();
        y10.k(new vw6(..), 30000L, v4, new j65(..), y10.s(..), y10.j(..));
        if (if-nez(y10.k(..))) goto L_56;
        p0.v();
        p0.J(13, y10.v(..), zzjd.d0);
        new Object(..).a(y10.v(..), 0);
      L_56:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.GetBillingConfigUseCase$executeAsync$1$invoke$lambda$1$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class GetBillingConfigUseCase$executeAsync$1$invoke$lambda$1$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final h20 $result$inlined;

    public GetBillingConfigUseCase$executeAsync$1$invoke$lambda$1$$inlined$log$1(LogIntent p0, h20 p1) {
        $intent = p0;
        $result$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        GetBillingConfigUseCase$executeAsync$1$invoke$lambda$1$$inlined$log$1.invoke();
        return GetBillingConfigUseCase$executeAsync$1$invoke$lambda$1$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        Integer.valueOf(a);
        sx2.t(v8, 1, "BillingClient getBillingConfigAsync has returned more than once, with result: %s.", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryProductDetailsUseCase$executeAsync$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryProductDetailsUseCase$executeAsync$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public QueryProductDetailsUseCase$executeAsync$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        QueryProductDetailsUseCase$executeAsync$$inlined$log$1.invoke();
        return QueryProductDetailsUseCase$executeAsync$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" productId list is empty, skipping queryProductDetailsAsync call");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryProductDetailsUseCase$executeAsync$2
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class QueryProductDetailsUseCase$executeAsync$2 extends Lambda {
    final Set $nonEmptyProductIds;
    final QueryProductDetailsUseCase this$0;

    public QueryProductDetailsUseCase$executeAsync$2(QueryProductDetailsUseCase p0, Set p1) {
        this$0 = p0;
        $nonEmptyProductIds = p1;
        new Lambda(1);
        return;
    }

    public static void a(QueryProductDetailsUseCase p0, h20 p1, vx4 p2) {
        QueryProductDetailsUseCase$executeAsync$2.invoke$processResult(p0, p1, p2);
        return;
    }

    private static final void invoke$processResult(QueryProductDetailsUseCase p0, h20 p1, vx4 p2) {
        BillingClientUseCase.processResult$default(p0, p1, p2, 0, 0, 12, 0);
        return;
    }

    public Object invoke(Object p0) {
        QueryProductDetailsUseCase$executeAsync$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(x10 p0) {
        p0.getClass();
        QueryProductDetailsUseCase.access$getUseCaseParams$p(this$0);
        QueryProductDetailsUseCaseParams.getProductType();
        ProductTypeConversionsKt.toGoogleProductType(QueryProductDetailsUseCaseParams.getProductType(..));
        if (if-nez(ProductTypeConversionsKt.toGoogleProductType(..))) goto L_15;
      L_15:
        new Object();
        d = this$0;
        VarHandle.storeStoreFence();
        QueryProductDetailsUseCase.access$queryProductDetailsAsyncEnsuringOneResponse(this$0, p0, "inapp", $nonEmptyProductIds, new Object(..));
        return;
        this$0.getOnError();
        new StringBuilder();
        p0.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).append(": ");
        p0.getCause();
        if (if-eqz(Throwable.getCause(..))) goto L_4e;
        Throwable.getCause(..).getMessage();
      L_4e:
      L_4f:
        new StringBuilder(..).append(0);
        new StringBuilder(..).toString();
        new PurchasesError(PurchasesErrorCode.StoreProblemError, StringBuilder.toString(..));
        Function1.invoke(new PurchasesError(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryProductDetailsUseCase$onOk$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryProductDetailsUseCase$onOk$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final QueryProductDetailsUseCase this$0;

    public QueryProductDetailsUseCase$onOk$$inlined$log$1(LogIntent p0, QueryProductDetailsUseCase p1) {
        $intent = p0;
        this$0 = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        QueryProductDetailsUseCase$onOk$$inlined$log$1.invoke();
        return QueryProductDetailsUseCase$onOk$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        QueryProductDetailsUseCase.access$getUseCaseParams$p(this$0);
        QueryProductDetailsUseCaseParams.getProductIds();
        CollectionsKt.S(QueryProductDetailsUseCaseParams.getProductIds(..), 0, 0, 0, 0, 63);
        sx2.t(v8, 1, "Products request finished for %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryProductDetailsUseCase$onOk$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryProductDetailsUseCase$onOk$$inlined$log$2 extends Lambda {
    final LogIntent $intent;
    final vx4 $received$inlined;

    public QueryProductDetailsUseCase$onOk$$inlined$log$2(LogIntent p0, vx4 p1) {
        $intent = p0;
        $received$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        QueryProductDetailsUseCase$onOk$$inlined$log$2.invoke();
        return QueryProductDetailsUseCase$onOk$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        a.getClass();
        CollectionsKt.S(a, 0, 0, 0, QueryProductDetailsUseCase$onOk$2$1.INSTANCE, 31);
        sx2.t(v8, 1, "Retrieved productDetailsList: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryProductDetailsUseCase$onOk$2$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class QueryProductDetailsUseCase$onOk$2$1 extends Lambda {
    public static final QueryProductDetailsUseCase$onOk$2$1 INSTANCE;

    static <clinit>() {
        new QueryProductDetailsUseCase$onOk$2$1();
        INSTANCE = new QueryProductDetailsUseCase$onOk$2$1(..);
        return;
    }

    public QueryProductDetailsUseCase$onOk$2$1() {
        new Lambda(1);
        return;
    }

    public final CharSequence invoke(xt4 p0) {
        p0.toString();
        return xt4.toString(..);
    }

    public Object invoke(Object p0) {
        QueryProductDetailsUseCase$onOk$2$1.invoke(p0);
        return QueryProductDetailsUseCase$onOk$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryProductDetailsUseCase$onOk$4$1$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class QueryProductDetailsUseCase$onOk$4$1$1 extends Lambda {
    public static final QueryProductDetailsUseCase$onOk$4$1$1 INSTANCE;

    static <clinit>() {
        new QueryProductDetailsUseCase$onOk$4$1$1();
        INSTANCE = new QueryProductDetailsUseCase$onOk$4$1$1(..);
        return;
    }

    public QueryProductDetailsUseCase$onOk$4$1$1() {
        new Lambda(1);
        return;
    }

    public final CharSequence invoke(ti6 p0) {
        p0.toString();
        return ti6.toString(..);
    }

    public Object invoke(Object p0) {
        QueryProductDetailsUseCase$onOk$4$1$1.invoke(p0);
        return QueryProductDetailsUseCase$onOk$4$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryProductDetailsUseCase$onOk$lambda$12$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryProductDetailsUseCase$onOk$lambda$12$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final ti6 $it$inlined;
    final QueryProductDetailsUseCase this$0;

    public QueryProductDetailsUseCase$onOk$lambda$12$$inlined$log$1(LogIntent p0, ti6 p1, QueryProductDetailsUseCase p2) {
        $intent = p0;
        $it$inlined = p1;
        this$0 = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        QueryProductDetailsUseCase$onOk$lambda$12$$inlined$log$1.invoke();
        return QueryProductDetailsUseCase$onOk$lambda$12$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        QueryProductDetailsUseCase.access$convertUnfetchedProductStatusCodeToString(this$0, d);
        sx2.t(v8, 4, "Product not found: %s - Product Type: %s, Reason: %s, Serialized doc ID: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryProductDetailsUseCase$onOk$lambda$6$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryProductDetailsUseCase$onOk$lambda$6$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final vx4 $received$inlined;

    public QueryProductDetailsUseCase$onOk$lambda$6$$inlined$log$1(LogIntent p0, vx4 p1) {
        $intent = p0;
        $received$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        QueryProductDetailsUseCase$onOk$lambda$6$$inlined$log$1.invoke();
        return QueryProductDetailsUseCase$onOk$lambda$6$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        b.getClass();
        CollectionsKt.S(b, 0, 0, 0, QueryProductDetailsUseCase$onOk$4$1$1.INSTANCE, 31);
        sx2.t(v8, 1, "Missing productDetails: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryProductDetailsUseCase$onOk$lambda$9$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryProductDetailsUseCase$onOk$lambda$9$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final xt4 $it$inlined;

    public QueryProductDetailsUseCase$onOk$lambda$9$$inlined$log$1(LogIntent p0, xt4 p1) {
        $intent = p0;
        $it$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        QueryProductDetailsUseCase$onOk$lambda$9$$inlined$log$1.invoke();
        return QueryProductDetailsUseCase$onOk$lambda$9$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 2, "%s - %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryProductDetailsUseCase$queryProductDetailsAsyncEnsuringOneResponse$lambda$14$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryProductDetailsUseCase$queryProductDetailsAsyncEnsuringOneResponse$lambda$14$$inlined$log$1 extends Lambda {
    final h20 $billingResult$inlined;
    final LogIntent $intent;

    public QueryProductDetailsUseCase$queryProductDetailsAsyncEnsuringOneResponse$lambda$14$$inlined$log$1(LogIntent p0, h20 p1) {
        $intent = p0;
        $billingResult$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        QueryProductDetailsUseCase$queryProductDetailsAsyncEnsuringOneResponse$lambda$14$$inlined$log$1.invoke();
        return QueryProductDetailsUseCase$queryProductDetailsAsyncEnsuringOneResponse$lambda$14$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        Integer.valueOf(a);
        sx2.t(v8, 1, "BillingClient queryProductDetails has returned more than once, with result: %s. More info here: https://rev.cat/google-duplicated-listener-timeouts", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchaseHistoryUseCase$executeAsync$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class QueryPurchaseHistoryUseCase$executeAsync$1 extends Lambda {
    final QueryPurchaseHistoryUseCase this$0;

    public QueryPurchaseHistoryUseCase$executeAsync$1(QueryPurchaseHistoryUseCase p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public static void a(AtomicBoolean p0, QueryPurchaseHistoryUseCase p1, Date p2, h20 p3, List p4) {
        QueryPurchaseHistoryUseCase$executeAsync$1.invoke$lambda$7$lambda$6(p0, p1, p2, p3, p4);
        return;
    }

    private static final void invoke$lambda$7$lambda$6(AtomicBoolean p0, QueryPurchaseHistoryUseCase p1, Date p2, h20 p3, List p4) {
        p3.getClass();
        p4.getClass();
        p0.getAndSet(1);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_1d2;
        new QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$1(LogIntent.GOOGLE_ERROR, p3);
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1d1:
        return;
      L_1d2:
        QueryPurchaseHistoryUseCase.access$getUseCaseParams$p(p1);
        QueryPurchaseHistoryUseCaseParams.getProductType();
        QueryPurchaseHistoryUseCase.access$trackGoogleQueryPurchaseHistoryRequestIfNeeded(p1, QueryPurchaseHistoryUseCaseParams.getProductType(..), Function0.invoke(..), p2);
        p4.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_1e6;
      L_1e6:
      L_1e7:
        if (if-eqz(0)) goto L_3b9;
        0.iterator();
      L_1ed:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3b6;
        Iterable.iterator(..).next();
        new QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$lambda$3$$inlined$log$1(LogIntent.RC_PURCHASE_SUCCESS, Iterator.next(..));
        LogIntent.RC_PURCHASE_SUCCESS.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ed;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ed;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ed;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ed;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_2ba:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ed;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1ed;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ed;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1ed;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ed;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ed;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_3b6:
      L_3b9:
      L_3ba:
        if (if-nez(0)) goto L_583;
        new QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$2(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_583;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_583;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_583;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_583;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_583;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_583;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_583;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_583;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_583;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_583;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_583:
        ok0.p(p4, 10);
        new ArrayList(ok0.p(..));
        p4.iterator();
      L_594:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5bf;
        Iterable.iterator(..).next();
        Iterator.next(..).getClass();
        QueryPurchaseHistoryUseCase.access$getUseCaseParams$p(p1);
        QueryPurchaseHistoryUseCaseParams.getProductType();
        ProductTypeConversionsKt.toRevenueCatProductType(QueryPurchaseHistoryUseCaseParams.getProductType(..));
        StoreTransactionConversionsKt.toStoreTransaction$default(Iterator.next(..), ProductTypeConversionsKt.toRevenueCatProductType(..), 0, 0, 0, 0, 30, 0);
        new ArrayList(..).add(StoreTransactionConversionsKt.toStoreTransaction$default(..));
      L_5bf:
        BillingClientUseCase.processResult$default(p1, Function0.invoke(..), new ArrayList(..), 0, 0, 12, 0);
        return;
    }

    public Object invoke(Object p0) {
        QueryPurchaseHistoryUseCase$executeAsync$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(x10 p0) {
        p0.getClass();
        new AtomicBoolean(0);
        QueryPurchaseHistoryUseCase.access$getUseCaseParams$p(this$0);
        QueryPurchaseHistoryUseCaseParams.getDateProvider();
        DateProvider.getNow();
        QueryPurchaseHistoryUseCase.access$getUseCaseParams$p(this$0);
        QueryPurchaseHistoryUseCaseParams.getProductType();
        BillingClientParamBuildersKt.buildQueryPurchasesParams(QueryPurchaseHistoryUseCaseParams.getProductType(..));
        if (if-eqz(BillingClientParamBuildersKt.buildQueryPurchasesParams(..))) goto L_3e;
        new Object();
        d = new AtomicBoolean(..);
        e = this$0;
        i = DateProvider.getNow(..);
        VarHandle.storeStoreFence();
        p0.g(BillingClientParamBuildersKt.buildQueryPurchasesParams(..), new Object(..));
      L_3e:
      L_3f:
        if (if-nez(0)) goto L_71;
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v12, 1);
        String.format("Invalid product type passed to %s.", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        h20.a();
        a = 5;
        h20.a(..).a();
        BillingClientUseCase.processResult$default(this$0, h.a(..), 0, 0, 0, 12, 0);
      L_71:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$1 extends Lambda {
    final h20 $billingResult$inlined;
    final LogIntent $intent;

    public QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$1(LogIntent p0, h20 p1) {
        $intent = p0;
        $billingResult$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$1.invoke();
        return QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        Integer.valueOf(a);
        sx2.t(v8, 1, "BillingClient queryPurchaseHistory has returned more than once, with result: %s. More info here: https://rev.cat/google-duplicated-listener-timeouts", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$2 extends Lambda {
    final LogIntent $intent;

    public QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$2(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$2.invoke();
        return QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Purchase history is empty.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$lambda$3$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$lambda$3$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final Purchase $it$inlined;

    public QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$lambda$3$$inlined$log$1(LogIntent p0, Purchase p1) {
        $intent = p0;
        $it$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$lambda$3$$inlined$log$1.invoke();
        return QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$lambda$3$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $it$inlined.getClass();
        PurchaseExtensionsKt.toHumanReadableDescription($it$inlined);
        sx2.t(v8, 1, "Purchase history retrieved %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchasesByTypeUseCase$executeAsync$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class QueryPurchasesByTypeUseCase$executeAsync$1 extends Lambda {
    final QueryPurchasesByTypeUseCase this$0;

    public QueryPurchasesByTypeUseCase$executeAsync$1(QueryPurchasesByTypeUseCase p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public static void a(QueryPurchasesByTypeUseCase p0, h20 p1, List p2) {
        QueryPurchasesByTypeUseCase$executeAsync$1.invoke$lambda$1$lambda$0(p0, p1, p2);
        return;
    }

    private static final void invoke$lambda$1$lambda$0(QueryPurchasesByTypeUseCase p0, h20 p1, List p2) {
        p1.getClass();
        p2.getClass();
        QueryPurchasesByTypeUseCase.access$getUseCaseParams$p(p0);
        QueryPurchasesByTypeUseCaseParams.getProductType();
        QueryPurchasesByTypeUseCase.access$toMapOfGooglePurchaseWrapper(p0, p2, QueryPurchasesByTypeUseCaseParams.getProductType(..));
        BillingClientUseCase.processResult$default(p0, p1, QueryPurchasesByTypeUseCase.access$toMapOfGooglePurchaseWrapper(..), 0, 0, 12, 0);
        return;
    }

    public Object invoke(Object p0) {
        QueryPurchasesByTypeUseCase$executeAsync$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(x10 p0) {
        p0.getClass();
        QueryPurchasesByTypeUseCase.access$getUseCaseParams$p(this$0);
        QueryPurchasesByTypeUseCaseParams.getProductType();
        BillingClientParamBuildersKt.buildQueryPurchasesParams(QueryPurchasesByTypeUseCaseParams.getProductType(..));
        if (if-eqz(BillingClientParamBuildersKt.buildQueryPurchasesParams(..))) goto L_2e;
        QueryPurchasesByTypeUseCase.access$getUseCaseParams$p(this$0);
        QueryPurchasesByTypeUseCaseParams.getProductType();
        new Object();
        d = this$0;
        VarHandle.storeStoreFence();
        QueryPurchasesByTypeUseCase.access$queryPurchasesAsyncWithTrackingEnsuringOneResponse(this$0, p0, QueryPurchasesByTypeUseCaseParams.getProductType(..), BillingClientParamBuildersKt.buildQueryPurchasesParams(..), new Object(..));
      L_2e:
      L_2f:
        if (if-nez(0)) goto L_64;
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v10, 1);
        String.format("Invalid product type passed to %s.", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        h20.a();
        a = 5;
        h20.a(..).a();
        c.c();
        BillingClientUseCase.processResult$default(this$0, h.a(..), c.c(..), 0, 0, 12, 0);
      L_64:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchasesByTypeUseCase$queryPurchasesAsyncWithTrackingEnsuringOneResponse$lambda$2$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

public final class QueryPurchasesByTypeUseCase$queryPurchasesAsyncWithTrackingEnsuringOneResponse$lambda$2$$inlined$log$1 extends Lambda {
    final h20 $billingResult$inlined;
    final LogIntent $intent;

    public QueryPurchasesByTypeUseCase$queryPurchasesAsyncWithTrackingEnsuringOneResponse$lambda$2$$inlined$log$1(LogIntent p0, h20 p1) {
        $intent = p0;
        $billingResult$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        QueryPurchasesByTypeUseCase$queryPurchasesAsyncWithTrackingEnsuringOneResponse$lambda$2$$inlined$log$1.invoke();
        return QueryPurchasesByTypeUseCase$queryPurchasesAsyncWithTrackingEnsuringOneResponse$lambda$2$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        Integer.valueOf(a);
        sx2.t(v8, 1, "BillingClient queryPurchases has returned more than once, with result: %s.", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchasesUseCase$executeAsync$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class QueryPurchasesUseCase$executeAsync$1 extends Lambda {
    final QueryPurchasesUseCase this$0;

    public QueryPurchasesUseCase$executeAsync$1(QueryPurchasesUseCase p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        QueryPurchasesUseCase$executeAsync$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(x10 p0) {
        p0.getClass();
        new QueryPurchasesUseCase$executeAsync$1$1(this$0);
        this$0.getOnError();
        QueryPurchasesUseCase.access$querySubscriptions(this$0, new QueryPurchasesUseCase$executeAsync$1$1(..), QueryPurchasesUseCase.getOnError(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchasesUseCase$executeAsync$1$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class QueryPurchasesUseCase$executeAsync$1$1 extends Lambda {
    final QueryPurchasesUseCase this$0;

    public QueryPurchasesUseCase$executeAsync$1$1(QueryPurchasesUseCase p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        QueryPurchasesUseCase$executeAsync$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Map p0) {
        p0.getClass();
        new QueryPurchasesUseCase$executeAsync$1$1$1(this$0, p0);
        this$0.getOnError();
        QueryPurchasesUseCase.access$queryInApps(this$0, new QueryPurchasesUseCase$executeAsync$1$1$1(..), QueryPurchasesUseCase.getOnError(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.usecase.QueryPurchasesUseCase$executeAsync$1$1$1
// ============================================================
package com.revenuecat.purchases.google.usecase;

final class QueryPurchasesUseCase$executeAsync$1$1$1 extends Lambda {
    final Map $activeSubs;
    final QueryPurchasesUseCase this$0;

    public QueryPurchasesUseCase$executeAsync$1$1$1(QueryPurchasesUseCase p0, Map p1) {
        this$0 = p0;
        $activeSubs = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        QueryPurchasesUseCase$executeAsync$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Map p0) {
        p0.getClass();
        c.j($activeSubs, p0);
        this$0.onOk(c.j(..));
        return;
    }

}

