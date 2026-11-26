// Package bundle: com.revenuecat.purchases.common.networking (91 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.APISourceFailover
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class APISourceFailover {
    private final AppConfig appConfig;
    private final DeviceConnectivityChecker connectivityChecker;
    private final SourceHealthChecker healthChecker;
    private final RemoteConfigSourceProvider sourceProvider;

    public APISourceFailover(AppConfig p0, RemoteConfigSourceProvider p1, SourceHealthChecker p2, DeviceConnectivityChecker p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        appConfig = p0;
        sourceProvider = p1;
        healthChecker = p2;
        connectivityChecker = p3;
        return;
    }

    private final APISourceFailover$ResolvedSource currentResolvedSource() {
      L_0:
        sourceProvider.currentAPISource();
        if (if-nez(RemoteConfigSourceProvider.currentAPISource(..))) goto L_a;
        return 0;
      L_a:
        RemoteConfigSourceHandle.getUrl();
        new URL(RemoteConfigSourceHandle.getUrl(..));
        new APISourceFailover$ResolvedSource(RemoteConfigSourceProvider.currentAPISource(..), new URL(..));
        return new APISourceFailover$ResolvedSource(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_54;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Skipping API source with malformed url ");
        RemoteConfigSourceHandle.getUrl();
        new StringBuilder(..).append(RemoteConfigSourceHandle.getUrl(..));
        new StringBuilder(..).append(": ");
        new StringBuilder(..).append(new APISourceFailover$ResolvedSource(..));
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_54:
        sourceProvider.reportUnhealthy(RemoteConfigSourceProvider.currentAPISource(..));
    }

    public final APISourceFailover$ResolvedSource currentSource(Endpoint p0, URL p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        appConfig.getUsesRemoteConfigAPISources();
        if (if-eqz(AppConfig.getUsesRemoteConfigAPISources(..))) goto L_27;
        if (if-nez(p2)) goto L_27;
        p0.getUsesAPISources();
        if (if-eqz(Endpoint.getUsesAPISources(..))) goto L_27;
        p1.toString();
        Intrinsics.c(URL.toString(..), "https://api.revenuecat.com/");
        if (if-eqz(Intrinsics.c(..))) goto L_27;
        APISourceFailover.currentResolvedSource();
        return APISourceFailover.currentResolvedSource(..);
      L_27:
        return 0;
    }

    public final APISourceFailover$FailureDecision onRequestFailure(APISourceFailover$ResolvedSource p0, IOException p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_1d3;
        connectivityChecker.isDeviceOffline();
        if (if-eqz(DeviceConnectivityChecker.isDeviceOffline(..))) goto L_1d3;
        new APISourceFailover$onRequestFailure$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d7:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1d0:
        return APISourceFailover$FailureDecision$DeviceOffline.INSTANCE;
      L_1d3:
        APISourceFailover$ResolvedSource.getHandle();
        RemoteConfigSourceHandle.getUrl();
        healthChecker.isHealthy(RemoteConfigSourceHandle.getUrl(..));
        if (if-eqz(SourceHealthChecker.isHealthy(..))) goto L_3ad;
        new APISourceFailover$onRequestFailure$$inlined$log$2(LogIntent.DEBUG, LogWrapperKt.getCurrentLogHandler(..));
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3aa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3aa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3aa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3aa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3aa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3aa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3aa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3aa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3aa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3aa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_3aa:
        return APISourceFailover$FailureDecision$SourceHealthy.INSTANCE;
      L_3ad:
        APISourceFailover$ResolvedSource.getHandle();
        sourceProvider.reportUnhealthy(APISourceFailover$ResolvedSource.getHandle(..));
        APISourceFailover.currentResolvedSource();
        if (if-eqz(APISourceFailover.currentResolvedSource(..))) goto L_3c2;
        new APISourceFailover$FailureDecision$RetryNextSource(APISourceFailover.currentResolvedSource(..));
        return new APISourceFailover$FailureDecision$RetryNextSource(..);
      L_3c2:
        return APISourceFailover$FailureDecision$SourcesExhausted.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.ConnectionErrorReason
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class ConnectionErrorReason extends Enum {
    private static final ConnectionErrorReason[] $VALUES;
    public static final ConnectionErrorReason$Companion Companion;
    public static final ConnectionErrorReason NO_NETWORK;
    public static final ConnectionErrorReason OTHER;
    public static final ConnectionErrorReason TIMEOUT;

    private static final ConnectionErrorReason[] $values() {
        return v0;
    }

    static <clinit>() {
        new ConnectionErrorReason("TIMEOUT", 0);
        TIMEOUT = new ConnectionErrorReason(..);
        new ConnectionErrorReason("NO_NETWORK", 1);
        NO_NETWORK = new ConnectionErrorReason(..);
        new ConnectionErrorReason("OTHER", 2);
        OTHER = new ConnectionErrorReason(..);
        ConnectionErrorReason.$values();
        $VALUES = ConnectionErrorReason.$values(..);
        new ConnectionErrorReason$Companion(0);
        Companion = new ConnectionErrorReason$Companion(..);
        return;
    }

    private ConnectionErrorReason(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static ConnectionErrorReason valueOf(String p0) {
        Enum.valueOf(ConnectionErrorReason.class, p0);
        return Enum.valueOf(..);
    }

    public static ConnectionErrorReason[] values() {
        ConnectionErrorReason.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.DeviceConnectivityChecker
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class DeviceConnectivityChecker {
    private final Context applicationContext;

    public DeviceConnectivityChecker(Context p0) {
        p0.getClass();
        new Object();
        p0.getApplicationContext();
        applicationContext = Context.getApplicationContext(..);
        return;
    }

    public final boolean isDeviceOffline() {
        applicationContext.getSystemService("connectivity");
        if (if-eqz("connectivity")) goto L_12;
      L_12:
      L_13:
        if (if-nez(0)) goto L_16;
        return 0;
      L_16:
        0.getActiveNetwork();
        if (if-nez(ConnectivityManager.getActiveNetwork(..))) goto L_1e;
        return 1;
      L_1e:
        return 0;
      L_1f:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_4d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Could not determine device connectivity, assuming online: ");
        new StringBuilder(..).append(1);
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_4d:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.ETagCacheMetadata
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class ETagCacheMetadata {
    public static final ETagCacheMetadata$Companion Companion = null;
    private static final String SERIALIZATION_NAME_ETAG = "eTag";
    private static final String SERIALIZATION_NAME_IS_FALLBACK_URL = "isFallbackURL";
    private static final String SERIALIZATION_NAME_IS_LOAD_SHEDDER_RESPONSE = "isLoadShedderResponse";
    private static final String SERIALIZATION_NAME_LAST_REFRESH_TIME = "lastRefreshTime";
    private static final String SERIALIZATION_NAME_PAYLOAD_CHECKSUM = "payloadChecksum";
    private static final String SERIALIZATION_NAME_REQUEST_DATE = "requestDate";
    private static final String SERIALIZATION_NAME_RESPONSE_CODE = "responseCode";
    private static final String SERIALIZATION_NAME_VERIFICATION_RESULT = "verificationResult";
    private final ETagData eTagData;
    private final boolean isFallbackURL;
    private final boolean isLoadShedderResponse;
    private final long payloadChecksum;
    private final Date requestDate;
    private final int responseCode;
    private final VerificationResult verificationResult;

    static <clinit>() {
        new ETagCacheMetadata$Companion(0);
        Companion = new ETagCacheMetadata$Companion(..);
        return;
    }

    public ETagCacheMetadata(ETagData p0, int p1, Date p2, VerificationResult p3, boolean p4, boolean p5, long p6) {
        p0.getClass();
        p3.getClass();
        new Object();
        eTagData = p0;
        responseCode = p1;
        requestDate = p2;
        verificationResult = p3;
        isLoadShedderResponse = p4;
        isFallbackURL = p5;
        payloadChecksum = p6;
        return;
    }

    public static ETagCacheMetadata copy$default(ETagCacheMetadata p0, ETagData p1, int p2, Date p3, VerificationResult p4, boolean p5, boolean p6, long p7, int p8, Object p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_c;
      L_c:
        if (if-eqz(p9)) goto L_12;
      L_12:
        if (if-eqz(p9)) goto L_18;
      L_18:
        if (if-eqz(p9)) goto L_1e;
      L_1e:
        if (if-eqz(p9)) goto L_24;
      L_24:
        if (if-eqz(p8)) goto L_2a;
      L_2a:
        p0.copy(eTagData, responseCode, requestDate, verificationResult, isLoadShedderResponse, isFallbackURL, payloadChecksum, p9);
        return ETagCacheMetadata.copy(..);
    }

    public final ETagData component1() {
        return eTagData;
    }

    public final int component2() {
        return responseCode;
    }

    public final Date component3() {
        return requestDate;
    }

    public final VerificationResult component4() {
        return verificationResult;
    }

    public final boolean component5() {
        return isLoadShedderResponse;
    }

    public final boolean component6() {
        return isFallbackURL;
    }

    public final long component7() {
        return payloadChecksum;
    }

    public final ETagCacheMetadata copy(ETagData p0, int p1, Date p2, VerificationResult p3, boolean p4, boolean p5, long p6) {
        p0.getClass();
        p3.getClass();
        new ETagCacheMetadata(p0, p1, p2, p3, p4, p5, p6, v8);
        return new ETagCacheMetadata(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(eTagData, eTagData);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(responseCode, responseCode)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(requestDate, requestDate);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        if (if-eq(verificationResult, verificationResult)) goto L_30;
        return 0;
      L_30:
        if (if-eq(isLoadShedderResponse, isLoadShedderResponse)) goto L_37;
        return 0;
      L_37:
        if (if-eq(isFallbackURL, isFallbackURL)) goto L_3e;
        return 0;
      L_3e:
        if (if-eqz(payloadChecksum)) goto L_47;
        return 0;
      L_47:
        return 1;
    }

    public final ETagData getETagData() {
        return eTagData;
    }

    public final long getPayloadChecksum() {
        return payloadChecksum;
    }

    public final Date getRequestDate() {
        return requestDate;
    }

    public final int getResponseCode() {
        return responseCode;
    }

    public final VerificationResult getVerificationResult() {
        return verificationResult;
    }

    public int hashCode() {
        eTagData.hashCode();
        sx2.a(responseCode, ETagData.hashCode(..), 31);
        if (if-nez(requestDate)) goto L_15;
      L_15:
        0.hashCode();
      L_19:
        Object.hashCode();
        xp5.e(Object.hashCode(..), 31, isLoadShedderResponse);
        xp5.e(xp5.e(..), 31, isFallbackURL);
        Long.hashCode(payloadChecksum, isFallbackURL);
        return Long.hashCode(..);
    }

    public final boolean isFallbackURL() {
        return isFallbackURL;
    }

    public final boolean isLoadShedderResponse() {
        return isLoadShedderResponse;
    }

    public final String serialize() {
        new JSONObject();
        eTagData.getETag();
        new JSONObject(..).put("eTag", ETagData.getETag(..));
        eTagData.getLastRefreshTime();
        if (if-eqz(ETagData.getLastRefreshTime(..))) goto L_21;
        ETagData.getLastRefreshTime(..).getTime();
        new JSONObject(..).put("lastRefreshTime", Date.getTime(..), v4);
      L_21:
        new JSONObject(..).put("responseCode", responseCode);
        if (if-eqz(requestDate)) goto L_35;
        requestDate.getTime();
        new JSONObject(..).put("requestDate", Date.getTime(..), v4);
      L_35:
        Enum.name();
        new JSONObject(..).put("verificationResult", Enum.name(..));
        new JSONObject(..).put("isLoadShedderResponse", isLoadShedderResponse);
        new JSONObject(..).put("isFallbackURL", isFallbackURL);
        new JSONObject(..).put("payloadChecksum", payloadChecksum, Date.getTime(..));
        new JSONObject(..).toString();
        JSONObject.toString(..).getClass();
        return JSONObject.toString(..);
    }

    public final HTTPResult toHTTPResult(String p0) {
        p0.getClass();
        new HTTPResult(responseCode, p0, HTTPResult$Origin.CACHE, requestDate, verificationResult, isLoadShedderResponse, isFallbackURL);
        return new HTTPResult(..);
    }

    public String toString() {
        new StringBuilder("ETagCacheMetadata(eTagData=");
        new StringBuilder(..).append(eTagData);
        new StringBuilder(..).append(", responseCode=");
        new StringBuilder(..).append(responseCode);
        new StringBuilder(..).append(", requestDate=");
        new StringBuilder(..).append(requestDate);
        new StringBuilder(..).append(", verificationResult=");
        new StringBuilder(..).append(verificationResult);
        new StringBuilder(..).append(", isLoadShedderResponse=");
        new StringBuilder(..).append(isLoadShedderResponse);
        new StringBuilder(..).append(", isFallbackURL=");
        new StringBuilder(..).append(isFallbackURL);
        new StringBuilder(..).append(", payloadChecksum=");
        new StringBuilder(..).append(payloadChecksum, v2);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.ETagData
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class ETagData {
    private final String eTag;
    private final Date lastRefreshTime;

    public ETagData(String p0, Date p1) {
        p0.getClass();
        new Object();
        eTag = p0;
        lastRefreshTime = p1;
        return;
    }

    public static ETagData copy$default(ETagData p0, String p1, Date p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(eTag, lastRefreshTime);
        return ETagData.copy(..);
    }

    public final String component1() {
        return eTag;
    }

    public final Date component2() {
        return lastRefreshTime;
    }

    public final ETagData copy(String p0, Date p1) {
        p0.getClass();
        new ETagData(p0, p1);
        return new ETagData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(eTag, eTag);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(lastRefreshTime, lastRefreshTime);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getETag() {
        return eTag;
    }

    public final Date getLastRefreshTime() {
        return lastRefreshTime;
    }

    public int hashCode() {
        eTag.hashCode();
        if (if-nez(lastRefreshTime)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ETagData(eTag=");
        new StringBuilder(..).append(eTag);
        new StringBuilder(..).append(", lastRefreshTime=");
        new StringBuilder(..).append(lastRefreshTime);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.ETagManager
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class ETagManager {
    public static final ETagManager$Companion Companion = null;
    private static final String LEGACY_PREFERENCES_FILE_SUFFIX = "_preferences_etags";
    private static final String PREFERENCES_FILE_SUFFIX = "_preferences_etags_v2";
    private final DateProvider dateProvider;
    private final ETagPayloadStore payloadStore;
    private final y63 prefs;

    static <clinit>() {
        new ETagManager$Companion(0);
        Companion = new ETagManager$Companion(..);
        return;
    }

    public ETagManager(Context p0, y63 p1, DateProvider p2, ETagPayloadStore p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        prefs = p1;
        dateProvider = p2;
        payloadStore = p3;
        return;
    }

    public ETagManager(Context p0, y63 p1, DateProvider p2, ETagPayloadStore p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_d;
        new ETagManager$1(p0);
        a.b(new ETagManager$1(..));
      L_d:
        if (if-eqz(p5)) goto L_16;
        new DefaultDateProvider();
      L_16:
        if (if-eqz(p4)) goto L_1f;
        new ETagPayloadStore(p0);
      L_1f:
        new ETagManager(p0, a.b(..), new DefaultDateProvider(..), new ETagPayloadStore(..));
        return;
    }

    public static Map getETagHeaders$purchases_defaultsRelease$default(ETagManager p0, String p1, boolean p2, boolean p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        p0.getETagHeaders$purchases_defaultsRelease(p1, p2, 0);
        return ETagManager.getETagHeaders$purchases_defaultsRelease(..);
    }

    private final ETagCacheMetadata getStoredMetadata(String p0) {
        prefs.getValue();
        y63.getValue(..).getString(p0, 0);
        if (if-eqz(SharedPreferences.getString(..))) goto L_16;
        ETagCacheMetadata.Companion.deserialize(SharedPreferences.getString(..));
        return ETagCacheMetadata$Companion.deserialize(..);
      L_16:
        return 0;
    }

    private final boolean shouldStoreBackendResult(HTTPResult p0) {
        p0.getResponseCode();
        if (if-eq(HTTPResult.getResponseCode(..), 304)) goto L_16;
        if (if-ge(HTTPResult.getResponseCode(..), 500)) goto L_16;
        p0.getVerificationResult();
        if (if-eq(HTTPResult.getVerificationResult(..), VerificationResult.FAILED)) goto L_16;
        return 1;
      L_16:
        return 0;
    }

    private final boolean shouldUseETag(VerificationResult p0, boolean p1) {
        p0.ordinal();
        if (if-eq(ETagManager$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_20;
        if (if-eq(ETagManager$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_1c;
        if (if-eq(ETagManager$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_1b;
        if (if-ne(ETagManager$WhenMappings.$EnumSwitchMapping$0, 4)) goto L_16;
      L_16:
        ra0.d();
        return 0;
      L_1b:
        return 0;
      L_1c:
        if (if-nez(p1)) goto L_1f;
        return 4;
      L_1f:
        return 0;
      L_20:
        return 4;
    }

    private final void storeResult(String p0, HTTPResult p1, String p2) {
        p1.getPayloadText();
        payloadStore.write(p0, HTTPResult.getPayloadText(..));
        if (if-eqz(ETagPayloadStore.write(..))) goto L_3d;
        ETagPayloadStore.write(..).longValue();
        dateProvider.getNow();
        new ETagData(p2, DateProvider.getNow(..));
        ETagCacheMetadata.Companion.fromResult(p1, new ETagData(..), Long.longValue(..), HTTPResult.getPayloadText(..));
        prefs.getValue();
        y63.getValue(..).edit();
        ETagCacheMetadata.serialize();
        SharedPreferences.edit(..).putString(p0, ETagCacheMetadata.serialize(..));
        SharedPreferences$Editor.apply();
        return;
      L_3d:
        return;
      L_3f:
        throw SharedPreferences$Editor.putString(..);
    }

    public final void clearCaches$purchases_defaultsRelease() {
        prefs.getValue();
        y63.getValue(..).edit();
        SharedPreferences.edit(..).clear();
        SharedPreferences$Editor.clear(..).apply();
        payloadStore.clear();
        return;
        throw payloadStore;
    }

    public final Map getETagHeaders$purchases_defaultsRelease(String p0, boolean p1, boolean p2) {
        p0.getClass();
        if (if-eqz(p2)) goto L_8;
      L_8:
        ETagManager.getStoredMetadata(0);
      L_c:
        if (if-eqz(ETagManager.getStoredMetadata(..))) goto L_1f;
        ETagManager.getStoredMetadata(..).getETagData();
        if (if-eqz(ETagCacheMetadata.getETagData(..))) goto L_1f;
        ETagManager.getStoredMetadata(..).getVerificationResult();
        ETagManager.shouldUseETag(ETagCacheMetadata.getVerificationResult(..), p1);
        if (if-eqz(ETagManager.shouldUseETag(..))) goto L_1f;
      L_1f:
      L_20:
        if (if-eqz(0)) goto L_27;
        0.getETag();
      L_27:
      L_28:
        if (if-nez(0)) goto L_2c;
      L_2c:
        new Pair("X-RevenueCat-ETag", "");
        if (if-eqz(0)) goto L_47;
        0.getLastRefreshTime();
        if (if-eqz(ETagData.getLastRefreshTime(..))) goto L_47;
        ETagData.getLastRefreshTime(..).getTime();
        Long.valueOf(Date.getTime(..), 0);
        Long.valueOf(..).toString();
      L_47:
        new Pair("X-RC-Last-Refresh-Time", Long.toString(..));
        c.f(Pair.<init>(..));
        return c.f(..);
    }

    public final HTTPResult getHTTPResultFromCacheOrBackend$purchases_defaultsRelease(int p0, String p1, String p2, String p3, boolean p4, Date p5, VerificationResult p6, boolean p7, boolean p8) {
        p1.getClass();
        p3.getClass();
        p6.getClass();
        new HTTPResult(p0, p1, HTTPResult$Origin.BACKEND, p5, p6, p7, p8);
        if (if-eqz(p2)) goto L_20f;
        ETagManager.shouldUseCachedVersion$purchases_defaultsRelease(p0);
        if (if-eqz(ETagManager.shouldUseCachedVersion$purchases_defaultsRelease(..))) goto L_20c;
        ETagManager.getStoredResult$purchases_defaultsRelease(p3);
        if (if-eqz(ETagManager.getStoredResult$purchases_defaultsRelease(..))) goto L_43;
        if (if-nez(p5)) goto L_32;
        HTTPResult.getRequestDate();
      L_32:
      L_34:
        HTTPResult.copy$default(ETagManager.getStoredResult$purchases_defaultsRelease(..), 0, 0, 0, p5, p6, 0, 0, 103, 0);
      L_43:
      L_44:
        if (if-nez(0)) goto L_20b;
        if (if-eqz(p4)) goto L_20a;
        new ETagManager$getHTTPResultFromCacheOrBackend$lambda$3$$inlined$log$1(LogIntent.WARNING, new HTTPResult(..));
        LogIntent.WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), db0.g(..));
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_20f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), db0.g(..));
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_20f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), db0.g(..));
        return new HTTPResult(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return new HTTPResult(..);
      L_20a:
        return db0.g(..);
      L_20b:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_20c:
        db0.g(..).storeBackendResultIfNoError$purchases_defaultsRelease(p3, new HTTPResult(..), Function0.invoke(..));
      L_20f:
        return new HTTPResult(..);
    }

    public final HTTPResult getStoredResult$purchases_defaultsRelease(String p0) {
        p0.getClass();
        prefs.getValue();
        y63.getValue(..).getString(p0, 0);
        if (if-nez(SharedPreferences.getString(..))) goto L_13;
        return 0;
      L_13:
        ETagCacheMetadata.Companion.deserialize(SharedPreferences.getString(..));
        if (if-nez(ETagCacheMetadata$Companion.deserialize(..))) goto L_1c;
        return 0;
      L_1c:
        ETagCacheMetadata.getPayloadChecksum();
        payloadStore.read(p0, ETagCacheMetadata.getPayloadChecksum(..), v3);
        if (if-nez(ETagPayloadStore.read(..))) goto L_29;
        return 0;
      L_29:
        ETagCacheMetadata.toHTTPResult(ETagPayloadStore.read(..));
        return ETagCacheMetadata.toHTTPResult(..);
    }

    public final boolean shouldUseCachedVersion$purchases_defaultsRelease(int p0) {
        if (if-ne(p0, 304)) goto L_6;
        return 1;
      L_6:
        return 0;
    }

    public final void storeBackendResultIfNoError$purchases_defaultsRelease(String p0, HTTPResult p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        ETagManager.shouldStoreBackendResult(p1);
        if (if-eqz(ETagManager.shouldStoreBackendResult(..))) goto L_12;
        ETagManager.storeResult(p0, p1, p2);
      L_12:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.ETagPayloadStore
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class ETagPayloadStore {
    public static final int CHUNK_CHARS = 65536;
    private static final ETagPayloadStore$Companion Companion = null;
    public static final String DIRECTORY_NAME = "etag_payloads";
    public static final String TEMP_SUFFIX = ".tmp";
    public static final String TRASH_SUFFIX = ".trash";
    public static final String VENDOR_DIRECTORY = "RevenueCat";
    public static final int WRITE_BUFFER_BYTES = 262144;
    private final File directory;

    static <clinit>() {
        new ETagPayloadStore$Companion(0);
        Companion = new ETagPayloadStore$Companion(..);
        return;
    }

    public ETagPayloadStore(Context p0) {
        p0.getClass();
        p0.getCacheDir();
        new File(Context.getCacheDir(..), "RevenueCat");
        new File(new File(..), "etag_payloads");
        new ETagPayloadStore(new File(..));
        return;
    }

    public ETagPayloadStore(File p0) {
        p0.getClass();
        new Object();
        directory = p0;
        return;
    }

    public static boolean a(ETagPayloadStore p0, File p1) {
        ETagPayloadStore.deleteTrash$lambda$5(p0, p1);
        return ETagPayloadStore.deleteTrash$lambda$5(..);
    }

    private final long crc32Of(byte[] p0) {
        new CRC32();
        new CRC32(..).update(p0);
        new CRC32(..).getValue();
        return CRC32.getValue(..);
    }

    private final void deleteTrash() {
        directory.getParentFile();
        if (if-eqz(File.getParentFile(..))) goto L_27;
        new Object();
        a = this;
        VarHandle.storeStoreFence();
        File.getParentFile(..).listFiles(new Object(..));
        if (if-eqz(File.listFiles(..))) goto L_27;
      L_1a:
        if (if-ge(0, File.getParentFile(..))) goto L_27;
        Object.getClass();
        vu1.f(v2);
      L_27:
        return;
    }

    private static final boolean deleteTrash$lambda$5(ETagPayloadStore p0, File p1) {
        p1.getName();
        File.getName(..).getClass();
        new StringBuilder();
        directory.getName();
        new StringBuilder(..).append(File.getName(..));
        new StringBuilder(..).append(".trash");
        new StringBuilder(..).toString();
        d.t(File.getName(..), StringBuilder.toString(..), 0);
        return d.t(..);
    }

    private final void drainInto(OutputStream p0, ByteBuffer p1, Function0 p2) {
      L_0:
        p2.invoke();
        Function0.invoke(..).isError();
        if (if-eqz(CoderResult.isError(..))) goto L_f;
        Function0.invoke(..).throwException();
      L_f:
        p1.array();
        p1.position();
        p0.write(ByteBuffer.array(..), 0, Buffer.position(..));
        p1.clear();
        Function0.invoke(..).isUnderflow();
        if (if-eqz(CoderResult.isUnderflow(..))) goto L_0;
        return;
    }

    private final long encodeTo(OutputStream p0, String p1) {
        Charsets.UTF_8.newEncoder();
        Charset.newEncoder(..).onMalformedInput(CodingErrorAction.REPORT);
        CharsetEncoder.onMalformedInput(..).onUnmappableCharacter(CodingErrorAction.REPORT);
        new CRC32();
        new CheckedOutputStream(p0, new CRC32(..));
        CharBuffer.wrap(v2);
        ByteBuffer.allocate(0x40000);
      L_2b:
        p1.length();
        Math.min(v8, String.length(..));
        p1.getChars(0, String.length(..), v2, 0);
        p1.length();
        if (if-ne(String.length(..), String.length(..))) goto L_43;
      L_43:
      L_44:
        CharBuffer.wrap(..).position(0);
        CharBuffer.wrap(..).limit(0);
        ByteBuffer.allocate(..).getClass();
      L_4e:
        CharsetEncoder.encode(CharBuffer.wrap(..), ByteBuffer.allocate(..), 0);
        CharsetEncoder.encode(..).getClass();
        CharsetEncoder.encode(..).isError();
        if (if-eqz(CoderResult.isError(..))) goto L_5e;
        CharsetEncoder.encode(..).throwException();
      L_5e:
        ByteBuffer.allocate(..).array();
        ByteBuffer.allocate(..).position();
        new CheckedOutputStream(..).write(ByteBuffer.array(..), 0, Buffer.position(..));
        ByteBuffer.allocate(..).clear();
        CharsetEncoder.encode(..).isUnderflow();
        if (if-eqz(CoderResult.isUnderflow(..))) goto L_4e;
        CharBuffer.wrap(..).remaining();
        if (if-lez(Buffer.remaining(..))) goto L_7f;
        CharBuffer.wrap(..).position();
        System.arraycopy(v2, Buffer.position(..), v2, 0, Buffer.remaining(..));
      L_7f:
        p1.length();
        if (if-lt(String.length(..), String.length(..))) goto L_ae;
      L_85:
        CharsetEncoder.flush(ByteBuffer.allocate(..));
        CharsetEncoder.flush(..).getClass();
        CharsetEncoder.flush(..).isError();
        if (if-eqz(CoderResult.isError(..))) goto L_95;
        CharsetEncoder.flush(..).throwException();
      L_95:
        ByteBuffer.allocate(..).array();
        ByteBuffer.allocate(..).position();
        new CheckedOutputStream(..).write(ByteBuffer.array(..), 0, Buffer.position(..));
        ByteBuffer.allocate(..).clear();
        CharsetEncoder.flush(..).isUnderflow();
        if (if-eqz(CoderResult.isUnderflow(..))) goto L_85;
        new CRC32(..).getValue();
        return CRC32.getValue(..);
      L_ae:
    }

    private final File fileFor(String p0) {
        p0.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        Checksum.Companion.generate(String.getBytes(..), Checksum$Algorithm.SHA256);
        Checksum$Companion.generate(..).getValue();
        new File(directory, Checksum.getValue(..));
        return new File(..);
    }

    public final void clear() {
        directory.exists();
        if (if-nez(File.exists(..))) goto L_9;
      L_9:
        directory.getParentFile();
        new StringBuilder();
        directory.getName();
        new StringBuilder(..).append(File.getName(..));
        new StringBuilder(..).append(".trash");
        System.nanoTime();
        new StringBuilder(..).append(System.nanoTime(..), v4);
        new StringBuilder(..).toString();
        new File(File.getParentFile(..), StringBuilder.toString(..));
        directory.renameTo(new File(..));
        if (if-nez(File.renameTo(..))) goto L_3f;
        vu1.f(directory);
      L_3f:
        return;
    }

    public final String read(String p0, long p1) {
        p0.getClass();
        ETagPayloadStore.fileFor(p0);
        new FileInputStream(ETagPayloadStore.fileFor(..));
        a.g(new FileInputStream(..), ETagPayloadStore.fileFor(..));
        a.g(..).getChannel();
        FileInputStream.getChannel(..).size();
        if (if-lez(2147483647L)) goto L_26;
        a.g(..).close();
        return 0;
      L_26:
        new DataInputStream(a.g(..));
        new DataInputStream(..).readFully(FileChannel.size(..));
        ETagPayloadStore.crc32Of(FileChannel.size(..));
        if (if-eqz(this)) goto L_3d;
        a.g(..).close();
        return 0;
      L_3d:
        new String(FileChannel.size(..), Charsets.UTF_8);
        a.g(..).close();
        return new String(..);
        throw new String(..);
        ra7.n(a.g(..), new String(..));
        throw Charsets.UTF_8;
      L_4f:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to read ETag payload from disk.", new String(..));
        return 0;
    }

    public final Long write(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        directory.exists();
        if (if-nez(File.exists(..))) goto L_34;
        ETagPayloadStore.deleteTrash();
        directory.mkdirs();
        if (if-nez(File.mkdirs(..))) goto L_34;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to create ETag payload directory: ");
        new StringBuilder(..).append(directory);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        return 0;
      L_34:
        StringBuilder.toString(..).fileFor(LogWrapperKt.getCurrentLogHandler(..));
        new StringBuilder();
        ETagPayloadStore.fileFor(..).getName();
        new StringBuilder(..).append(File.getName(..));
        new StringBuilder(..).append(".tmp");
        new StringBuilder(..).toString();
        new File(directory, StringBuilder.toString(..));
        new FileOutputStream(new File(..));
        a.j(new FileOutputStream(..), new File(..));
        StringBuilder.toString(..).encodeTo(a.j(..), new StringBuilder(..));
        a.j(..).close();
        new File(..).renameTo(ETagPayloadStore.fileFor(..));
        if (if-eqz(File.renameTo(..))) goto L_71;
        Long.valueOf(ETagPayloadStore.encodeTo(..), ".tmp");
        return Long.valueOf(..);
      L_71:
        return 0;
        throw Long.valueOf(..);
        ra7.n(a.j(..), Long.valueOf(..));
        throw ETagPayloadStore.fileFor(..);
      L_79:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to persist ETag payload to disk.", Long.valueOf(..));
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint
// ============================================================
package com.revenuecat.purchases.common.networking;

public abstract class Endpoint {
    private final boolean expectsRCFormatResponse;
    private final String fallbackPath;
    private final String name;
    private final String pathTemplate;

    private Endpoint(String p0, String p1, String p2) {
        new Object();
        pathTemplate = p0;
        name = p1;
        fallbackPath = p2;
        return;
    }

    public Endpoint(String p0, String p1, String p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        new Endpoint(p0, p1, 0, 0);
        return;
    }

    public Endpoint(String p0, String p1, String p2, DefaultConstructorMarker p3) {
        new Endpoint(p0, p1, p2);
        return;
    }

    public static String getPath$default(Endpoint p0, boolean p1, int p2, Object p3) {
        if (if-nez(p3)) goto L_c;
        if (if-eqz(p2)) goto L_7;
      L_7:
        p0.getPath(0);
        return Endpoint.getPath(..);
      L_c:
        ts3.m("Super calls with default arguments not supported in this target, function: getPath");
        return 0;
    }

    public boolean getExpectsRCFormatResponse() {
        return expectsRCFormatResponse;
    }

    public final String getFallbackPath() {
        return fallbackPath;
    }

    public final String getName() {
        return name;
    }

    public final boolean getNeedsNonceToPerformSigning() {
        if (if-eqz(v0)) goto L_7;
      L_7:
        Object.equals(Endpoint$LogIn.INSTANCE);
      L_d:
        if (if-eqz(Object.equals(..))) goto L_11;
      L_11:
        Object.equals(Endpoint$PostReceipt.INSTANCE);
      L_17:
        if (if-eqz(Object.equals(..))) goto L_1b;
      L_1b:
        Object.equals(Endpoint$PostRedeemWebPurchase.INSTANCE);
      L_21:
        if (if-eqz(Object.equals(..))) goto L_25;
      L_25:
      L_27:
        if (if-eqz(1)) goto L_2b;
      L_2b:
      L_2d:
        if (if-eqz(1)) goto L_31;
      L_31:
      L_33:
        if (if-eqz(1)) goto L_36;
        return 1;
      L_36:
        if (if-eqz(1)) goto L_3c;
      L_3c:
      L_3e:
        if (if-eqz(1)) goto L_42;
      L_42:
      L_44:
        if (if-eqz(1)) goto L_48;
      L_48:
        Object.equals(Endpoint$PostDiagnostics.INSTANCE);
      L_4e:
        if (if-eqz(Object.equals(..))) goto L_52;
      L_52:
        Object.equals(Endpoint$PostEvents.INSTANCE);
      L_58:
        if (if-eqz(Object.equals(..))) goto L_5c;
      L_5c:
        Object.equals(Endpoint$GetProductEntitlementMapping.INSTANCE);
      L_62:
        if (if-eqz(Object.equals(..))) goto L_66;
      L_66:
      L_68:
        if (if-eqz(1)) goto L_6c;
      L_6c:
        Object.equals(Endpoint$PostCreateSupportTicket.INSTANCE);
      L_72:
        if (if-eqz(Object.equals(..))) goto L_76;
      L_76:
      L_78:
        if (if-eqz(1)) goto L_7c;
      L_7c:
      L_7e:
        if (if-eqz(1)) goto L_81;
      L_81:
      L_83:
        if (if-eqz(1)) goto L_87;
        return 0;
      L_87:
        ra0.d();
        return 0;
    }

    public abstract String getPath(boolean p0) {
        // native or abstract
    }

    public final String getPathTemplate() {
        return pathTemplate;
    }

    public final boolean getSupportsFallbackBaseURLs() {
        if (if-eqz(fallbackPath)) goto L_6;
        return 1;
      L_6:
        return 0;
    }

    public final boolean getSupportsSignatureVerification() {
        if (if-eqz(v0)) goto L_7;
      L_7:
        Object.equals(Endpoint$LogIn.INSTANCE);
      L_d:
        if (if-eqz(Object.equals(..))) goto L_11;
      L_11:
        Object.equals(Endpoint$PostReceipt.INSTANCE);
      L_17:
        if (if-eqz(Object.equals(..))) goto L_1b;
      L_1b:
      L_1d:
        if (if-eqz(1)) goto L_21;
      L_21:
        Object.equals(Endpoint$GetProductEntitlementMapping.INSTANCE);
      L_27:
        if (if-eqz(Object.equals(..))) goto L_2b;
      L_2b:
        Object.equals(Endpoint$PostRedeemWebPurchase.INSTANCE);
      L_31:
        if (if-eqz(Object.equals(..))) goto L_35;
      L_35:
      L_37:
        if (if-eqz(1)) goto L_3b;
      L_3b:
      L_3d:
        if (if-eqz(1)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(1)) goto L_47;
      L_47:
      L_49:
        if (if-eqz(1)) goto L_4c;
        return 1;
      L_4c:
        if (if-eqz(1)) goto L_52;
      L_52:
      L_54:
        if (if-eqz(1)) goto L_58;
      L_58:
        Object.equals(Endpoint$PostDiagnostics.INSTANCE);
      L_5e:
        if (if-eqz(Object.equals(..))) goto L_62;
      L_62:
        Object.equals(Endpoint$PostEvents.INSTANCE);
      L_68:
        if (if-eqz(Object.equals(..))) goto L_6c;
      L_6c:
      L_6e:
        if (if-eqz(1)) goto L_72;
      L_72:
        Object.equals(Endpoint$PostCreateSupportTicket.INSTANCE);
      L_78:
        if (if-eqz(Object.equals(..))) goto L_7c;
      L_7c:
      L_7e:
        if (if-eqz(1)) goto L_81;
      L_81:
      L_83:
        if (if-eqz(1)) goto L_87;
        return 0;
      L_87:
        ra0.d();
        return 0;
    }

    public final boolean getTargetsFallbackHost() {
        return this;
    }

    public final boolean getUsesAPISources() {
        if (if-eqz(v0)) goto L_7;
      L_7:
        Object.equals(Endpoint$LogIn.INSTANCE);
      L_d:
        if (if-eqz(Object.equals(..))) goto L_11;
      L_11:
        Object.equals(Endpoint$PostReceipt.INSTANCE);
      L_17:
        if (if-eqz(Object.equals(..))) goto L_1b;
      L_1b:
      L_1d:
        if (if-eqz(1)) goto L_21;
      L_21:
      L_23:
        if (if-eqz(1)) goto L_27;
      L_27:
      L_29:
        if (if-eqz(1)) goto L_2d;
      L_2d:
      L_2f:
        if (if-eqz(1)) goto L_33;
      L_33:
        Object.equals(Endpoint$GetProductEntitlementMapping.INSTANCE);
      L_39:
        if (if-eqz(Object.equals(..))) goto L_3d;
      L_3d:
      L_3f:
        if (if-eqz(1)) goto L_43;
      L_43:
      L_45:
        if (if-eqz(1)) goto L_49;
      L_49:
        Object.equals(Endpoint$PostCreateSupportTicket.INSTANCE);
      L_4f:
        if (if-eqz(Object.equals(..))) goto L_53;
      L_53:
        Object.equals(Endpoint$PostRedeemWebPurchase.INSTANCE);
      L_59:
        if (if-eqz(Object.equals(..))) goto L_5d;
      L_5d:
      L_5f:
        if (if-eqz(1)) goto L_63;
      L_63:
      L_65:
        if (if-eqz(1)) goto L_69;
      L_69:
      L_6b:
        if (if-eqz(1)) goto L_6e;
        return 1;
      L_6e:
        Object.equals(Endpoint$PostDiagnostics.INSTANCE);
        if (if-eqz(Object.equals(..))) goto L_78;
      L_78:
        Object.equals(Endpoint$PostEvents.INSTANCE);
      L_7e:
        if (if-eqz(Object.equals(..))) goto L_81;
      L_81:
      L_83:
        if (if-eqz(1)) goto L_87;
        return 0;
      L_87:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPRequest
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class HTTPRequest {
    public static final HTTPRequest$Companion Companion = null;
    public static final String ETAG_HEADER_NAME = "X-RevenueCat-ETag";
    public static final String LAST_REFRESH_TIME_HEADER_NAME = "X-RC-Last-Refresh-Time";
    public static final String POST_PARAMS_HASH = "X-Post-Params-Hash";
    private final JSONObject body;
    private final URL fullURL;
    private final Map headers;

    static <clinit>() {
        new HTTPRequest$Companion(0);
        Companion = new HTTPRequest$Companion(..);
        return;
    }

    public HTTPRequest(URL p0, Map p1, JSONObject p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        fullURL = p0;
        headers = p1;
        body = p2;
        return;
    }

    public static HTTPRequest copy$default(HTTPRequest p0, URL p1, Map p2, JSONObject p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(fullURL, headers, body);
        return HTTPRequest.copy(..);
    }

    public final URL component1() {
        return fullURL;
    }

    public final Map component2() {
        return headers;
    }

    public final JSONObject component3() {
        return body;
    }

    public final HTTPRequest copy(URL p0, Map p1, JSONObject p2) {
        p0.getClass();
        p1.getClass();
        new HTTPRequest(p0, p1, p2);
        return new HTTPRequest(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(fullURL, fullURL);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(headers, headers);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(body, body);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final JSONObject getBody() {
        return body;
    }

    public final URL getFullURL() {
        return fullURL;
    }

    public final Map getHeaders() {
        return headers;
    }

    public int hashCode() {
        fullURL.hashCode();
        xp5.h(headers, URL.hashCode(..), 31);
        if (if-nez(body)) goto L_15;
      L_15:
        0.hashCode();
      L_19:
        return xp5.h(..);
    }

    public String toString() {
        new StringBuilder("HTTPRequest(fullURL=");
        new StringBuilder(..).append(fullURL);
        new StringBuilder(..).append(", headers=");
        new StringBuilder(..).append(headers);
        new StringBuilder(..).append(", body=");
        new StringBuilder(..).append(body);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPResult
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class HTTPResult {
    public static final HTTPResult$Companion Companion = null;
    public static final String ETAG_HEADER_NAME = "X-RevenueCat-ETag";
    public static final String LOAD_SHEDDER_HEADER_NAME = "x-revenuecat-fortress";
    public static final String REQUEST_TIME_HEADER_NAME = "X-RevenueCat-Request-Time";
    public static final String SIGNATURE_HEADER_NAME = "X-Signature";
    private final Integer backendErrorCode;
    private final String backendErrorMessage;
    private final y63 body$delegate;
    private final boolean isFallbackURL;
    private final boolean isLoadShedderResponse;
    private final HTTPResult$Origin origin;
    private final HTTPResult$Payload payload;
    private final String payloadText;
    private final Date requestDate;
    private final int responseCode;
    private final VerificationResult verificationResult;

    static <clinit>() {
        new HTTPResult$Companion(0);
        Companion = new HTTPResult$Companion(..);
        return;
    }

    public HTTPResult(int p0, HTTPResult$Payload p1, HTTPResult$Origin p2, Date p3, VerificationResult p4, boolean p5, boolean p6) {
        p1.getClass();
        p2.getClass();
        p4.getClass();
        new Object();
        responseCode = p0;
        payload = p1;
        origin = p2;
        requestDate = p3;
        verificationResult = p4;
        isLoadShedderResponse = p5;
        isFallbackURL = p6;
        p1.getText();
        payloadText = HTTPResult$Payload.getText(..);
        new HTTPResult$body$2(new Object(..));
        a.b(new HTTPResult$body$2(..));
        body$delegate = a.b(..);
        BackendHelperKt.isSuccessful(new Object(..));
        if (if-nez(BackendHelperKt.isSuccessful(..))) goto L_47;
        new Object(..).getBody();
        HTTPResult.getBody(..).optInt("code");
        Integer.valueOf(JSONObject.optInt(..));
        Integer.valueOf(..).intValue();
        if (if-lez(Number.intValue(..))) goto L_47;
      L_47:
      L_48:
        backendErrorCode = 0;
        BackendHelperKt.isSuccessful(new Object(..));
        if (if-nez(BackendHelperKt.isSuccessful(..))) goto L_64;
        new Object(..).getBody();
        HTTPResult.getBody(..).optString("message");
        JSONObject.optString(..).getClass();
        StringsKt.N(JSONObject.optString(..));
        if (if-nez(StringsKt.N(..))) goto L_64;
      L_64:
        backendErrorMessage = JSONObject.optString(..);
        return;
    }

    public HTTPResult(int p0, String p1, HTTPResult$Origin p2, Date p3, VerificationResult p4, boolean p5, boolean p6) {
        p1.getClass();
        p2.getClass();
        p4.getClass();
        new HTTPResult$Payload$Text(p1);
        new HTTPResult(p0, new HTTPResult$Payload$Text(..), p2, p3, p4, p5, p6);
        return;
    }

    public static final JSONObject access$parseBody(HTTPResult p0) {
        p0.parseBody();
        return HTTPResult.parseBody(..);
    }

    public static HTTPResult copy$default(HTTPResult p0, int p1, HTTPResult$Payload p2, HTTPResult$Origin p3, Date p4, VerificationResult p5, boolean p6, boolean p7, int p8, Object p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_c;
      L_c:
        if (if-eqz(p9)) goto L_12;
      L_12:
        if (if-eqz(p9)) goto L_18;
      L_18:
        if (if-eqz(p9)) goto L_1e;
      L_1e:
        if (if-eqz(p9)) goto L_24;
      L_24:
        if (if-eqz(p8)) goto L_2a;
      L_2a:
        p0.copy(responseCode, payload, origin, requestDate, verificationResult, isLoadShedderResponse, isFallbackURL);
        return HTTPResult.copy(..);
    }

    private final JSONObject parseBody() {
        StringsKt.N(payloadText);
        if (if-nez(StringsKt.N(..))) goto L_a;
      L_a:
      L_b:
        if (if-eqz(0)) goto L_27;
        new JSONObject(0);
        LogWrapperKt.getCurrentLogHandler();
        "Failed to parse payload as JSON: ".concat(0);
        LogHandler.e("[Purchases] - ERROR", String.concat(..), new JSONObject(..));
      L_24:
        if (if-eqz(new JSONObject(..))) goto L_27;
      L_27:
        new JSONObject();
      L_2c:
        return new JSONObject(..);
    }

    public final int component1() {
        return responseCode;
    }

    public final HTTPResult$Payload component2() {
        return payload;
    }

    public final HTTPResult$Origin component3() {
        return origin;
    }

    public final Date component4() {
        return requestDate;
    }

    public final VerificationResult component5() {
        return verificationResult;
    }

    public final boolean component6() {
        return isLoadShedderResponse;
    }

    public final boolean component7() {
        return isFallbackURL;
    }

    public final HTTPResult copy(int p0, HTTPResult$Payload p1, HTTPResult$Origin p2, Date p3, VerificationResult p4, boolean p5, boolean p6) {
        p1.getClass();
        p2.getClass();
        p4.getClass();
        new HTTPResult(p0, p1, p2, p3, p4, p5, p6);
        return new HTTPResult(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(responseCode, responseCode)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(payload, payload);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(origin, origin)) goto L_25;
        return 0;
      L_25:
        Intrinsics.c(requestDate, requestDate);
        if (if-nez(Intrinsics.c(..))) goto L_30;
        return 0;
      L_30:
        if (if-eq(verificationResult, verificationResult)) goto L_37;
        return 0;
      L_37:
        if (if-eq(isLoadShedderResponse, isLoadShedderResponse)) goto L_3e;
        return 0;
      L_3e:
        if (if-eq(isFallbackURL, isFallbackURL)) goto L_45;
        return 0;
      L_45:
        return 1;
    }

    public final Integer getBackendErrorCode() {
        return backendErrorCode;
    }

    public final String getBackendErrorMessage() {
        return backendErrorMessage;
    }

    public final JSONObject getBody() {
        body$delegate.getValue();
        return y63.getValue(..);
    }

    public final HTTPResult$Origin getOrigin() {
        return origin;
    }

    public final HTTPResult$Payload getPayload() {
        return payload;
    }

    public final String getPayloadText() {
        return payloadText;
    }

    public final Date getRequestDate() {
        return requestDate;
    }

    public final int getResponseCode() {
        return responseCode;
    }

    public final VerificationResult getVerificationResult() {
        return verificationResult;
    }

    public int hashCode() {
        Integer.hashCode(responseCode);
        payload.hashCode();
        origin.hashCode();
        if (if-nez(requestDate)) goto L_1f;
      L_1f:
        0.hashCode();
      L_23:
        Object.hashCode();
        xp5.e(Object.hashCode(..), 31, isLoadShedderResponse);
        Boolean.hashCode(isFallbackURL);
        return Boolean.hashCode(..);
    }

    public final boolean isFallbackURL() {
        return isFallbackURL;
    }

    public final boolean isLoadShedderResponse() {
        return isLoadShedderResponse;
    }

    public String toString() {
        new StringBuilder("HTTPResult(responseCode=");
        new StringBuilder(..).append(responseCode);
        new StringBuilder(..).append(", payload=");
        new StringBuilder(..).append(payload);
        new StringBuilder(..).append(", origin=");
        new StringBuilder(..).append(origin);
        new StringBuilder(..).append(", requestDate=");
        new StringBuilder(..).append(requestDate);
        new StringBuilder(..).append(", verificationResult=");
        new StringBuilder(..).append(verificationResult);
        new StringBuilder(..).append(", isLoadShedderResponse=");
        new StringBuilder(..).append(isLoadShedderResponse);
        new StringBuilder(..).append(", isFallbackURL=");
        sx2.s(new StringBuilder(..), isFallbackURL, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPTimeoutManager
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class HTTPTimeoutManager {
    public static final HTTPTimeoutManager$Companion Companion = null;
    public static final long DEFAULT_TIMEOUT_MS = 30000L;
    public static final long FALLBACK_HOST_TIMEOUT_MS = 30000L;
    public static final long MAIN_SOURCE_NO_FALLBACK_REDUCED_TIMEOUT_MS = 5000L;
    public static final long MAIN_SOURCE_NO_FALLBACK_TIMEOUT_MS = 15000L;
    public static final long REDUCED_TIMEOUT_MS = 2000L;
    public static final long SUPPORTED_FALLBACK_TIMEOUT_MS = 5000L;
    public static final long TEST_DIVIDER = 10L;
    public static final long TIMEOUT_RESET_INTERVAL_MS = 600000L;
    private final AppConfig appConfig;
    private final DateProvider dateProvider;
    private final ConcurrentHashMap lastTimeoutByHost;

    static <clinit>() {
        new HTTPTimeoutManager$Companion(0);
        Companion = new HTTPTimeoutManager$Companion(..);
        return;
    }

    public HTTPTimeoutManager(AppConfig p0, DateProvider p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        appConfig = p0;
        dateProvider = p1;
        new ConcurrentHashMap();
        lastTimeoutByHost = new ConcurrentHashMap(..);
        return;
    }

    public HTTPTimeoutManager(AppConfig p0, DateProvider p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_9;
        new DefaultDateProvider();
      L_9:
        new HTTPTimeoutManager(p0, new DefaultDateProvider(..));
        return;
    }

    private final boolean hasRecentTimeout(String p0) {
        lastTimeoutByHost.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_c;
        return 0;
      L_c:
        ConcurrentHashMap.get(..).longValue();
        dateProvider.getNow();
        DateProvider.getNow(..).getTime();
        if (if-ltz(DateProvider.getNow(..))) goto L_24;
      L_24:
        if (if-eqz(1)) goto L_2f;
        Long.valueOf(Number.longValue(..), v3);
        lastTimeoutByHost.remove(p0, Long.valueOf(..));
      L_2f:
        return lastTimeoutByHost;
    }

    public final long getTimeoutForRequest(String p0, boolean p1, boolean p2, boolean p3, boolean p4) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        if (if-eqz(p3)) goto L_8;
      L_8:
        if (if-eqz(p0)) goto L_f;
        HTTPTimeoutManager.hasRecentTimeout(p0);
      L_f:
      L_10:
        if (if-eqz(p2)) goto L_17;
        if (if-eqz(0)) goto L_17;
      L_17:
        if (if-eqz(p2)) goto L_1d;
      L_1b:
      L_1d:
        if (if-nez(p4)) goto L_20;
      L_20:
        if (if-eqz(0)) goto L_23;
      L_23:
      L_25:
        appConfig.getRunningTests();
        if (if-eqz(AppConfig.getRunningTests(..))) goto L_30;
      L_30:
        return 15000L;
    }

    public final void recordRequestResult(String p0, HTTPTimeoutManager$RequestResult p1) {
        p1.getClass();
        if (if-nez(p0)) goto L_6;
      L_6:
        p1.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_29;
        if (if-eq(Enum.ordinal(..), 2)) goto L_15;
      L_14:
        return;
      L_15:
        dateProvider.getNow();
        DateProvider.getNow(..).getTime();
        Long.valueOf(Date.getTime(..), v1);
        lastTimeoutByHost.put(p0, Long.valueOf(..));
        return;
      L_29:
        lastTimeoutByHost.remove(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.MapConverter
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class MapConverter {
    public MapConverter() {
        new Object();
        return;
    }

    private final Object tryCast(Object p0, Function1 p1) {
        Intrinsics.h();
        throw 0;
    }

    public final JSONObject convertToJSON$purchases_defaultsRelease(Map p0) {
        p0.getClass();
        p0.size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_1a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_80;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        if (if-eqz(v3)) goto L_72;
        if (if-eqz(v4)) goto L_43;
        Map$Entry.getValue(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_43;
      L_43:
        Map$Entry.getValue(..).iterator();
      L_47:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_56;
        Iterable.iterator(..).next();
        if (if-nez(Iterator.next(..))) goto L_47;
      L_56:
        new JSONArray(Map$Entry.getValue(..));
        new Pair("temp_key", new JSONArray(..));
        um3.b(new Pair(..));
        new JSONObject(um3.b(..));
        new JSONObject(..).getJSONArray("temp_key");
      L_72:
        if (if-eqz(new JSONObject(..))) goto L_7c;
        MapConverter.convertToJSON$purchases_defaultsRelease(JSONObject.getJSONArray(..));
      L_7c:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), MapConverter.convertToJSON$purchases_defaultsRelease(..));
      L_80:
        MapConverter.createJSONObject$purchases_defaultsRelease(new LinkedHashMap(..));
        return MapConverter.createJSONObject$purchases_defaultsRelease(..);
    }

    public final JSONObject createJSONObject$purchases_defaultsRelease(Map p0) {
        p0.getClass();
        new JSONObject(p0);
        return new JSONObject(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.NullPointerReadingErrorStreamException
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class NullPointerReadingErrorStreamException extends Exception {
    public NullPointerReadingErrorStreamException(String p0, Throwable p1) {
        new Exception(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.PostReceiptProductInfo
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class PostReceiptProductInfo {
    private final Boolean shouldConsume;

    public PostReceiptProductInfo(Boolean p0) {
        new Object();
        shouldConsume = p0;
        return;
    }

    public static PostReceiptProductInfo copy$default(PostReceiptProductInfo p0, Boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(shouldConsume);
        return PostReceiptProductInfo.copy(..);
    }

    public final Boolean component1() {
        return shouldConsume;
    }

    public final PostReceiptProductInfo copy(Boolean p0) {
        new PostReceiptProductInfo(p0);
        return new PostReceiptProductInfo(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(shouldConsume, shouldConsume);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Boolean getShouldConsume() {
        return shouldConsume;
    }

    public int hashCode() {
        if (if-nez(shouldConsume)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PostReceiptProductInfo(shouldConsume=");
        new StringBuilder(..).append(shouldConsume);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.PostReceiptResponse
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class PostReceiptResponse {
    private final JSONObject body;
    private final CustomerInfo customerInfo;
    private final Map productInfoByProductId;

    public PostReceiptResponse(CustomerInfo p0, Map p1, JSONObject p2) {
        p0.getClass();
        p2.getClass();
        new Object();
        customerInfo = p0;
        productInfoByProductId = p1;
        body = p2;
        return;
    }

    public static PostReceiptResponse copy$default(PostReceiptResponse p0, CustomerInfo p1, Map p2, JSONObject p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(customerInfo, productInfoByProductId, body);
        return PostReceiptResponse.copy(..);
    }

    public final CustomerInfo component1() {
        return customerInfo;
    }

    public final Map component2() {
        return productInfoByProductId;
    }

    public final JSONObject component3() {
        return body;
    }

    public final PostReceiptResponse copy(CustomerInfo p0, Map p1, JSONObject p2) {
        p0.getClass();
        p2.getClass();
        new PostReceiptResponse(p0, p1, p2);
        return new PostReceiptResponse(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(customerInfo, customerInfo);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(productInfoByProductId, productInfoByProductId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(body, body);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final JSONObject getBody() {
        return body;
    }

    public final CustomerInfo getCustomerInfo() {
        return customerInfo;
    }

    public final Map getProductInfoByProductId() {
        return productInfoByProductId;
    }

    public int hashCode() {
        customerInfo.hashCode();
        if (if-nez(productInfoByProductId)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        body.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PostReceiptResponse(customerInfo=");
        new StringBuilder(..).append(customerInfo);
        new StringBuilder(..).append(", productInfoByProductId=");
        new StringBuilder(..).append(productInfoByProductId);
        new StringBuilder(..).append(", body=");
        new StringBuilder(..).append(body);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.PostReceiptResponseKt
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class PostReceiptResponseKt {
    public static final PostReceiptResponse buildPostReceiptResponse(HTTPResult p0) {
        p0.getClass();
        CustomerInfoFactory.INSTANCE.buildCustomerInfo(p0);
        p0.getBody();
        HTTPResult.getBody(..).optJSONObject("purchased_products");
        if (if-eqz(JSONObject.optJSONObject(..))) goto L_69;
        JSONObjectExtensionsKt.toMap$default(JSONObject.optJSONObject(..), 0, 1, 0);
        Map.size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_33:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_68;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).has("should_consume");
        if (if-eqz(JSONObject.has(..))) goto L_52;
      L_52:
      L_53:
        if (if-eqz(0)) goto L_5e;
        0.optBoolean("should_consume");
        Boolean.valueOf(JSONObject.optBoolean(..));
      L_5e:
      L_5f:
        new PostReceiptProductInfo(0);
        new LinkedHashMap(..).put(Map$Entry.getKey(..), new PostReceiptProductInfo(..));
      L_68:
      L_69:
        p0.getBody();
        new PostReceiptResponse(CustomerInfoFactory.buildCustomerInfo(..), new LinkedHashMap(..), HTTPResult.getBody(..));
        return new PostReceiptResponse(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RCContainer
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class RCContainer {
    private static final int ALIGNMENT = 8;
    private static final int BYTE_MASK = 255;
    private static final int CHECKSUM_SIZE = 24;
    public static final RCContainer$Companion Companion = null;
    private static final int ELEMENT_HEADER_SIZE = 32;
    private static final int ELEM_RESERVED_SIZE = 4;
    private static final int HEADER_FIXED_SIZE = 8;
    private static final int HEADER_RESERVED_SIZE = 4;
    private static final int HEX_RADIX = 16;
    private static final byte MAGIC_C = 67;
    private static final byte MAGIC_R = 82;
    private static final long RESERVED_UPPER_BITS_MASK = 4294967040L;
    private static final int SUPPORTED_VERSION = 1;
    private static final long UINT32_MASK = 4294967295L;
    private static final int UINT32_SIZE = 4;
    private final byte[] config;
    private final List contentElements;
    private final int flags;
    private final int version;

    static <clinit>() {
        new RCContainer$Companion(0);
        Companion = new RCContainer$Companion(..);
        return;
    }

    private RCContainer(int p0, int p1, byte[] p2, List p3) {
        new Object();
        version = p0;
        flags = p1;
        config = p2;
        contentElements = p3;
        return;
    }

    public RCContainer(int p0, int p1, byte[] p2, List p3, DefaultConstructorMarker p4) {
        new RCContainer(p0, p1, p2, p3);
        return;
    }

    public final byte[] getConfig() {
        return config;
    }

    public final List getContentElements() {
        return contentElements;
    }

    public final int getFlags() {
        return flags;
    }

    public final int getVersion() {
        return version;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RCContainerFormatException
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class RCContainerFormatException extends SerializationException {
    public RCContainerFormatException(String p0, Throwable p1) {
        p0.getClass();
        new SerializationException(p0, p1);
        return;
    }

    public RCContainerFormatException(String p0, Throwable p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new RCContainerFormatException(p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RCContentEncoding
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class RCContentEncoding extends Enum {
    private static final RCContentEncoding[] $VALUES;
    public static final RCContentEncoding BROTLI;
    public static final RCContentEncoding$Companion Companion;
    public static final RCContentEncoding GZIP;
    public static final RCContentEncoding NONE;
    public static final RCContentEncoding ZSTD;
    private final int id;

    private static final RCContentEncoding[] $values() {
        return v0;
    }

    static <clinit>() {
        new RCContentEncoding("NONE", 0, 0);
        NONE = new RCContentEncoding(..);
        new RCContentEncoding("GZIP", 1, 1);
        GZIP = new RCContentEncoding(..);
        new RCContentEncoding("BROTLI", 2, 2);
        BROTLI = new RCContentEncoding(..);
        new RCContentEncoding("ZSTD", 3, 3);
        ZSTD = new RCContentEncoding(..);
        RCContentEncoding.$values();
        $VALUES = RCContentEncoding.$values(..);
        new RCContentEncoding$Companion(0);
        Companion = new RCContentEncoding$Companion(..);
        return;
    }

    private RCContentEncoding(String p0, int p1, int p2) {
        new Enum(p0, p1);
        id = p2;
        return;
    }

    public static RCContentEncoding valueOf(String p0) {
        Enum.valueOf(RCContentEncoding.class, p0);
        return Enum.valueOf(..);
    }

    public static RCContentEncoding[] values() {
        RCContentEncoding.$VALUES.clone();
        return Object.clone(..);
    }

    public final int getId() {
        return id;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RCElement
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class RCElement {
    private static final RCElement$Companion Companion = null;
    private static final String SHA_256_ALGORITHM = "SHA-256";
    private final byte[] checksum;
    private final int codec;
    private final ByteBuffer data;

    static <clinit>() {
        new RCElement$Companion(0);
        Companion = new RCElement$Companion(..);
        return;
    }

    public RCElement(byte[] p0, ByteBuffer p1, int p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        checksum = p0;
        data = p1;
        codec = p2;
        return;
    }

    public RCElement(byte[] p0, ByteBuffer p1, int p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_a;
        RCContentEncoding.NONE.getId();
      L_a:
        new RCElement(p0, p1, RCContentEncoding.getId(..));
        return;
    }

    private final boolean matchesChecksum(byte[] p0) {
        MessageDigest.getInstance("SHA-256");
        MessageDigest.getInstance(..).digest(p0);
        MessageDigest.digest(..).getClass();
        Arrays.copyOf(MessageDigest.digest(..), checksum);
        Arrays.equals(Arrays.copyOf(..), checksum);
        return Arrays.equals(..);
    }

    public final String checksumBase64() {
        Base64.encodeToString(checksum, 11);
        Base64.encodeToString(..).getClass();
        return Base64.encodeToString(..);
    }

    public final byte[] decode() {
        RCContentEncoding.Companion.decode(data, codec);
        RCElement.matchesChecksum(RCContentEncoding$Companion.decode(..));
        if (if-eqz(RCElement.matchesChecksum(..))) goto L_11;
        return RCContentEncoding$Companion.decode(..);
      L_11:
        new RCContainerFormatException("RC element checksum verification failed.", 0, 2, 0);
        throw new RCContainerFormatException(..);
    }

    public final byte[] getChecksum() {
        return checksum;
    }

    public final int getCodec() {
        return codec;
    }

    public final ByteBuffer getData() {
        return data;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RCHTTPStatusCodes
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class RCHTTPStatusCodes {
    public static final int BAD_REQUEST = 400;
    public static final int CREATED = 201;
    public static final int ERROR = 500;
    public static final int FORBIDDEN = 403;
    public static final RCHTTPStatusCodes INSTANCE = null;
    public static final int NOT_FOUND = 404;
    public static final int NOT_MODIFIED = 304;
    public static final int NO_CONTENT = 204;
    public static final int SUCCESS = 200;
    public static final int UNAUTHORIZED = 401;
    public static final int UNSUCCESSFUL = 300;

    static <clinit>() {
        new RCHTTPStatusCodes();
        INSTANCE = new RCHTTPStatusCodes(..);
        return;
    }

    private RCHTTPStatusCodes() {
        new Object();
        return;
    }

    public final boolean isServerError(int p0) {
        if (if-lt(p0, 500)) goto L_6;
        return 1;
      L_6:
        return 0;
    }

    public final boolean isSuccessful(int p0) {
        if (if-ge(p0, 400)) goto L_6;
        return 1;
      L_6:
        return 0;
    }

    public final boolean isSynced(int p0) {
        RCHTTPStatusCodes.isSuccessful(p0);
        if (if-nez(RCHTTPStatusCodes.isSuccessful(..))) goto L_13;
        RCHTTPStatusCodes.isServerError(p0);
        if (if-nez(RCHTTPStatusCodes.isServerError(..))) goto L_11;
        if (if-eq(p0, 404)) goto L_11;
      L_11:
        return 0;
      L_13:
        return 1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RewardVerificationResponse
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class RewardVerificationResponse {
    private static final KSerializer[] $childSerializers;
    public static final RewardVerificationResponse$Companion Companion;
    private final String failureReason;
    private final String message;
    private final List moreRewards;
    private final b reward;
    private final String status;

    static <clinit>() {
        new RewardVerificationResponse$Companion(0);
        Companion = new RewardVerificationResponse$Companion(..);
        new ep(xv2.a, 0);
        $childSerializers = 5;
        return;
    }

    public RewardVerificationResponse(int p0, String p1, b p2, List p3, String p4, String p5, ih5 p6) {
        if (if-ne(1, p6)) goto L_30;
        new Object();
        status = p1;
        if (if-nez(p1)) goto L_12;
        reward = 0;
      L_12:
        reward = p2;
      L_14:
        if (if-nez(p1)) goto L_1b;
        moreRewards = 0;
      L_1b:
        moreRewards = p3;
      L_1d:
        if (if-nez(p1)) goto L_24;
        failureReason = 0;
      L_24:
        failureReason = p4;
      L_26:
        if (if-nez(p0)) goto L_2d;
        message = 0;
        return;
      L_2d:
        message = p5;
        return;
      L_30:
        RewardVerificationResponse$$serializer.getDescriptor();
        de4.H(p0, 1, RewardVerificationResponse$$serializer.getDescriptor(..));
        throw 0;
    }

    public RewardVerificationResponse(String p0, b p1, List p2, String p3, String p4) {
        p0.getClass();
        new Object();
        status = p0;
        reward = p1;
        moreRewards = p2;
        failureReason = p3;
        message = p4;
        return;
    }

    public RewardVerificationResponse(String p0, b p1, List p2, String p3, String p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        if (if-eqz(p6)) goto L_10;
      L_10:
        if (if-eqz(p5)) goto L_15;
      L_15:
        new RewardVerificationResponse(p0, 0, 0, 0, 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return RewardVerificationResponse.$childSerializers;
    }

    public static RewardVerificationResponse copy$default(RewardVerificationResponse p0, String p1, b p2, List p3, String p4, String p5, int p6, Object p7) {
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
        p0.copy(status, reward, moreRewards, failureReason, message);
        return RewardVerificationResponse.copy(..);
    }

    public static void getFailureReason$annotations() {
        return;
    }

    public static void getMoreRewards$annotations() {
        return;
    }

    private final VerifiedReward toEntitlementRewardOrUnsupported(c p0) {
        p0.get("identifier");
        if (if-eqz(c.get(..))) goto L_19;
        vv2.i(c.get(..));
        if (if-eqz(v1)) goto L_14;
      L_14:
        d.a();
      L_19:
      L_1a:
        p0.get("expires_at");
        if (if-eqz(c.get(..))) goto L_31;
        vv2.i(c.get(..));
        if (if-eqz(v2)) goto L_2d;
      L_2d:
        d.a();
      L_31:
        if (if-eqz(0)) goto L_87;
        StringsKt.N(0);
        if (if-eqz(StringsKt.N(..))) goto L_3c;
      L_3c:
        if (if-eqz(d.a(..))) goto L_87;
        StringsKt.N(d.a(..));
        if (if-eqz(StringsKt.N(..))) goto L_45;
      L_45:
        Iso8601Utils.parse(d.a(..));
        Iso8601Utils.parse(..).getClass();
        new VerifiedReward$Entitlement(0, Iso8601Utils.parse(..));
        return new VerifiedReward$Entitlement(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_84;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        g.l("Malformed entitlement reward expires_at '", d.a(..), "': ");
        0.getMessage();
        g.l(..).append(Throwable.getMessage(..));
        g.l(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_84:
        return VerifiedReward$UnsupportedReward.INSTANCE;
      L_87:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_b3;
        new StringBuilder("Malformed entitlement reward expires_at '");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Malformed entitlement reward payload: ");
        new StringBuilder(..).append(db0.g(..));
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_b3:
        return VerifiedReward$UnsupportedReward.INSTANCE;
    }

    private final VerifiedReward toVerifiedReward(b p0) {
        if (if-eqz(p0)) goto L_40;
        if (if-eqz(v2)) goto L_a;
      L_a:
        if (if-eqz(v2)) goto L_11;
      L_11:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Unexpected reward verification reward payload shape: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_3d:
        return VerifiedReward$UnsupportedReward.INSTANCE;
      L_40:
      L_41:
        if (if-eqz(LogWrapperKt.getCurrentLogHandler(..))) goto L_a1;
        c.get("type");
        if (if-eqz(c.get(..))) goto L_5a;
        vv2.i(c.get(..));
        if (if-eqz(v3)) goto L_56;
      L_56:
        d.a();
      L_5a:
        if (if-nez(d.a(..))) goto L_5e;
      L_5e:
        "".equals("virtual_currency");
        if (if-eqz(Object.equals(..))) goto L_6b;
        RewardVerificationResponse.toVirtualCurrencyRewardOrUnsupported(LogWrapperKt.getCurrentLogHandler(..));
      L_6b:
        "".equals("entitlement");
        if (if-eqz(Object.equals(..))) goto L_78;
        RewardVerificationResponse.toEntitlementRewardOrUnsupported(LogWrapperKt.getCurrentLogHandler(..));
      L_78:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_9c;
        new StringBuilder(new StringBuilder(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        String.concat("");
        LogHandler.w(db0.g(..), String.concat(..));
      L_9c:
      L_9e:
        if (if-eqz(VerifiedReward$UnsupportedReward.INSTANCE)) goto L_a1;
        return VerifiedReward$UnsupportedReward.INSTANCE;
      L_a1:
        return VerifiedReward$NoReward.INSTANCE;
    }

    private final VerifiedReward toVirtualCurrencyRewardOrUnsupported(c p0) {
        p0.get("code");
        if (if-eqz(c.get(..))) goto L_19;
        vv2.i(c.get(..));
        if (if-eqz(v1)) goto L_14;
      L_14:
        d.a();
      L_19:
      L_1a:
        p0.get("amount");
        if (if-eqz(c.get(..))) goto L_2c;
        vv2.i(c.get(..));
        vv2.f(vv2.i(..));
      L_2c:
        if (if-eqz(0)) goto L_47;
        StringsKt.N(0);
        if (if-eqz(StringsKt.N(..))) goto L_35;
      L_35:
        if (if-eqz(vv2.f(..))) goto L_47;
        Integer.intValue();
        if (if-lez(Integer.intValue(..))) goto L_47;
        Integer.intValue();
        new VerifiedReward$VirtualCurrency(0, Integer.intValue(..));
        return new VerifiedReward$VirtualCurrency(..);
      L_47:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_75;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Malformed virtual_currency reward payload: ");
        new StringBuilder(..).append(new VerifiedReward$VirtualCurrency(..));
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_75:
        return VerifiedReward$UnsupportedReward.INSTANCE;
    }

    public static final void write$Self$purchases_defaultsRelease(RewardVerificationResponse p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, status);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f;
      L_f:
        if (if-eqz(reward)) goto L_1b;
      L_13:
        p1.A(p2, 1, xv2.a, reward);
      L_1b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_22;
      L_22:
        if (if-eqz(moreRewards)) goto L_30;
      L_26:
        p1.A(p2, 2, RewardVerificationResponse.$childSerializers, moreRewards);
      L_30:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_37;
      L_37:
        if (if-eqz(failureReason)) goto L_43;
      L_3b:
        p1.A(p2, 3, bw5.a, failureReason);
      L_43:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4a;
      L_4a:
        if (if-eqz(message)) goto L_56;
      L_4e:
        p1.A(p2, 4, bw5.a, message);
      L_56:
        return;
    }

    public final String component1() {
        return status;
    }

    public final b component2() {
        return reward;
    }

    public final List component3() {
        return moreRewards;
    }

    public final String component4() {
        return failureReason;
    }

    public final String component5() {
        return message;
    }

    public final RewardVerificationResponse copy(String p0, b p1, List p2, String p3, String p4) {
        p0.getClass();
        new RewardVerificationResponse(p0, p1, p2, p3, p4);
        return new RewardVerificationResponse(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(status, status);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(reward, reward);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(moreRewards, moreRewards);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(failureReason, failureReason);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        return 1;
    }

    public final String getFailureReason() {
        return failureReason;
    }

    public final String getMessage() {
        return message;
    }

    public final List getMoreRewards() {
        return moreRewards;
    }

    public final b getReward() {
        return reward;
    }

    public final String getStatus() {
        return status;
    }

    public int hashCode() {
        status.hashCode();
        if (if-nez(reward)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        if (if-nez(moreRewards)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        if (if-nez(failureReason)) goto L_29;
      L_29:
        0.hashCode();
      L_2d:
        if (if-nez(message)) goto L_35;
      L_35:
        message.hashCode();
      L_39:
        return String.hashCode(..);
    }

    public final RewardVerificationPollStatus toRewardVerificationPollStatus() {
        status.toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        String.toLowerCase(..).hashCode();
        if (if-eq(String.hashCode(..), -1994383672)) goto L_3e;
        if (if-eq(String.hashCode(..), -1281977283)) goto L_2b;
        if (if-eq(String.hashCode(..), -682587753)) goto L_1f;
      L_1f:
        String.toLowerCase(..).equals("pending");
        if (if-nez(String.equals(..))) goto L_28;
      L_28:
        return RewardVerificationPollStatus$PENDING.INSTANCE;
      L_2b:
        String.equals(..).equals("failed");
        if (if-nez(String.equals(..))) goto L_34;
      L_34:
        new RewardVerificationPollStatus$Failed(failureReason, message);
        return new RewardVerificationPollStatus$Failed(..);
      L_3e:
        String.equals("verified");
        if (if-nez(String.equals(..))) goto L_79;
      L_46:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_76;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Unknown reward verification status: ");
        new StringBuilder(..).append(status);
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_76:
        return RewardVerificationPollStatus$UNKNOWN.INSTANCE;
      L_79:
        RewardVerificationResponse.toVerifiedReward(reward);
        if (if-nez(moreRewards)) goto L_85;
      L_85:
        ok0.p(EmptyList.d, 10);
        new ArrayList(ok0.p(..));
        EmptyList.d.iterator();
      L_94:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a8;
        Iterable.iterator(..).next();
        RewardVerificationResponse.toVerifiedReward(Iterator.next(..));
        new ArrayList(..).add(RewardVerificationResponse.toVerifiedReward(..));
      L_a8:
        new RewardVerificationPollStatus$Verified(RewardVerificationResponse.toVerifiedReward(..), new ArrayList(..));
        return new RewardVerificationPollStatus$Verified(..);
    }

    public String toString() {
        new StringBuilder("RewardVerificationResponse(status=");
        new StringBuilder(..).append(status);
        new StringBuilder(..).append(", reward=");
        new StringBuilder(..).append(reward);
        new StringBuilder(..).append(", moreRewards=");
        new StringBuilder(..).append(moreRewards);
        new StringBuilder(..).append(", failureReason=");
        new StringBuilder(..).append(failureReason);
        new StringBuilder(..).append(", message=");
        sx2.r(new StringBuilder(..), message, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.SourceHealthChecker
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class SourceHealthChecker {
    private static final SourceHealthChecker$Companion Companion = null;
    private static final IntRange HEALTHY_RESPONSE_CODES = null;
    public static final int HEALTH_CHECK_TIMEOUT_MS = 5000;
    public static final String HEALTH_PATH = "v1/health/connectivity";
    public static final long RESULT_VALIDITY_MS = 10000L;
    private final Map cachedResults;
    private final DateProvider dateProvider;
    private final Object lock;
    private final Map pendingChecks;
    private final UrlConnectionFactory urlConnectionFactory;

    static <clinit>() {
        new SourceHealthChecker$Companion(0);
        Companion = new SourceHealthChecker$Companion(..);
        new a(200, 299, 1);
        HEALTHY_RESPONSE_CODES = new a(..);
        return;
    }

    public SourceHealthChecker() {
        new SourceHealthChecker(0, 0, 3, 0);
        return;
    }

    public SourceHealthChecker(UrlConnectionFactory p0, DateProvider p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        urlConnectionFactory = p0;
        dateProvider = p1;
        new Object();
        lock = new Object(..);
        new LinkedHashMap();
        pendingChecks = new LinkedHashMap(..);
        new LinkedHashMap();
        cachedResults = new LinkedHashMap(..);
        return;
    }

    public SourceHealthChecker(UrlConnectionFactory p0, DateProvider p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_9;
        new DefaultUrlConnectionFactory();
      L_9:
        if (if-eqz(p2)) goto L_12;
        new DefaultDateProvider();
      L_12:
        new SourceHealthChecker(new DefaultUrlConnectionFactory(..), new DefaultDateProvider(..));
        return;
    }

    public static final IntRange access$getHEALTHY_RESPONSE_CODES$cp() {
        return SourceHealthChecker.HEALTHY_RESPONSE_CODES;
    }

    private final String healthUrl(String p0) {
        new StringBuilder();
        StringsKt.i0(p0, 1);
        new StringBuilder(..).append(StringsKt.i0(..));
        new StringBuilder(..).append("/v1/health/connectivity");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    private final boolean performCheck(String p0) {
        UrlConnectionFactory.createConnection$default(urlConnectionFactory, p0, 5000, 5000, 0, 8, 0);
        UrlConnection.getResponseCode();
        if (if-gt(UrlConnection.getResponseCode(..), e)) goto L_25;
        if (if-gt(d, UrlConnection.getResponseCode(..))) goto L_25;
      L_25:
      L_26:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_73;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder("Health check for ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(" returned ");
        new StringBuilder(..).append(UrlConnection.getResponseCode(..));
        new StringBuilder(..).append(" (healthy=");
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), StringBuilder.toString(..));
      L_71:
      L_73:
        UrlConnection.disconnect();
        return 0;
      L_7a:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_b3;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder("Health check for ");
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(" failed to connect: ");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), StringBuilder.toString(..));
      L_b3:
        if (if-eqz(UrlConnectionFactory.createConnection$default(..))) goto L_b8;
        UrlConnection.disconnect();
      L_b8:
        return 0;
      L_b9:
        if (if-eqz(UrlConnectionFactory.createConnection$default(..))) goto L_be;
        UrlConnection.disconnect();
      L_be:
        throw StringBuilder.toString(..);
    }

    private final boolean performOwnedCheck(String p0, SourceHealthChecker$PendingCheck p1) {
        SourceHealthChecker.performCheck(p0);
        p1.setHealthy(SourceHealthChecker.performCheck(..));
        dateProvider.getNow();
        DateProvider.getNow(..).getTime();
        p1.isHealthy();
        new SourceHealthChecker$CachedResult(Date.getTime(..), v4, SourceHealthChecker$PendingCheck.isHealthy(..));
        cachedResults.put(p0, new SourceHealthChecker$CachedResult(..));
        pendingChecks.remove(p0);
        p1.getLatch();
        CountDownLatch.countDown();
        p1.isHealthy();
        return SourceHealthChecker$PendingCheck.isHealthy(..);
        throw SourceHealthChecker$PendingCheck.isHealthy(..);
        dateProvider.getNow();
        DateProvider.getNow(..).getTime();
        p1.isHealthy();
        new SourceHealthChecker$CachedResult(Date.getTime(..), SourceHealthChecker$PendingCheck.isHealthy(..), SourceHealthChecker$PendingCheck.isHealthy(..));
        cachedResults.put(p0, new SourceHealthChecker$CachedResult(..));
        pendingChecks.remove(p0);
        p1.getLatch();
        CountDownLatch.countDown();
        throw lock;
        throw SourceHealthChecker$PendingCheck.getLatch(..);
    }

    private final Boolean validCachedResult(String p0) {
        cachedResults.get(p0);
        if (if-eqz(Map.get(..))) goto L_29;
        Map.get(..).isHealthy();
        Boolean.valueOf(SourceHealthChecker$CachedResult.isHealthy(..));
        dateProvider.getNow();
        DateProvider.getNow(..).getTime();
        Map.get(..).getTimestampMs();
        if (if-gez(10000L)) goto L_29;
        return Boolean.valueOf(..);
      L_29:
        return 0;
    }

    public final boolean isHealthy(String p0) {
        p0.getClass();
        SourceHealthChecker.healthUrl(p0);
        SourceHealthChecker.validCachedResult(SourceHealthChecker.healthUrl(..));
        if (if-eqz(SourceHealthChecker.validCachedResult(..))) goto L_18;
        Boolean.booleanValue();
        return Boolean.booleanValue(..);
      L_18:
        pendingChecks.get(SourceHealthChecker.healthUrl(..));
        if (if-nez(Map.get(..))) goto L_2a;
        new SourceHealthChecker$PendingCheck();
        pendingChecks.put(SourceHealthChecker.healthUrl(..), new SourceHealthChecker$PendingCheck(..));
      L_2a:
      L_2b:
        if (if-eqz(0)) goto L_35;
        Boolean.booleanValue(..).performOwnedCheck(SourceHealthChecker.healthUrl(..), new SourceHealthChecker$PendingCheck(..));
        return SourceHealthChecker.performOwnedCheck(..);
      L_35:
        SourceHealthChecker$PendingCheck.getLatch();
        CountDownLatch.await();
        SourceHealthChecker$PendingCheck.isHealthy();
        return SourceHealthChecker$PendingCheck.isHealthy(..);
      L_41:
        throw SourceHealthChecker$PendingCheck.isHealthy(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingPhase
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingPhase {
    public static final WebBillingPhase$Companion Companion;
    private final int cycleCount;
    private final String periodDuration;
    private final WebBillingPrice price;

    static <clinit>() {
        new WebBillingPhase$Companion(0);
        Companion = new WebBillingPhase$Companion(..);
        return;
    }

    public WebBillingPhase() {
        new WebBillingPhase(0, 0, 0, 7, 0);
        return;
    }

    public WebBillingPhase(int p0, WebBillingPrice p1, String p2, int p3, ih5 p4) {
        new Object();
        if (if-nez(p4)) goto L_b;
        price = 0;
      L_b:
        price = p1;
      L_d:
        if (if-nez(p1)) goto L_14;
        periodDuration = 0;
      L_14:
        periodDuration = p2;
      L_16:
        if (if-nez(p0)) goto L_1e;
        cycleCount = 1;
        return;
      L_1e:
        cycleCount = p3;
        return;
    }

    public WebBillingPhase(WebBillingPrice p0, String p1, int p2) {
        new Object();
        price = p0;
        periodDuration = p1;
        cycleCount = p2;
        return;
    }

    public WebBillingPhase(WebBillingPrice p0, String p1, int p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p4)) goto L_b;
      L_b:
        if (if-eqz(p3)) goto L_10;
      L_10:
        new WebBillingPhase(0, 0, 1);
        return;
    }

    public static WebBillingPhase copy$default(WebBillingPhase p0, WebBillingPrice p1, String p2, int p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(price, periodDuration, cycleCount);
        return WebBillingPhase.copy(..);
    }

    public static void getCycleCount$annotations() {
        return;
    }

    public static void getPeriodDuration$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(WebBillingPhase p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(price)) goto L_13;
      L_b:
        p1.A(p2, 0, WebBillingPrice$$serializer.INSTANCE, price);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1b;
      L_1b:
        if (if-eqz(periodDuration)) goto L_26;
      L_1f:
        p1.A(p2, 1, bw5.a, periodDuration);
      L_26:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2d;
      L_2d:
        if (if-eq(cycleCount, 1)) goto L_37;
      L_31:
        p1.N(2, cycleCount, p2);
      L_37:
        return;
    }

    public final WebBillingPrice component1() {
        return price;
    }

    public final String component2() {
        return periodDuration;
    }

    public final int component3() {
        return cycleCount;
    }

    public final WebBillingPhase copy(WebBillingPrice p0, String p1, int p2) {
        new WebBillingPhase(p0, p1, p2);
        return new WebBillingPhase(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(price, price);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(periodDuration, periodDuration);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(cycleCount, cycleCount)) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final int getCycleCount() {
        return cycleCount;
    }

    public final String getPeriodDuration() {
        return periodDuration;
    }

    public final WebBillingPrice getPrice() {
        return price;
    }

    public int hashCode() {
        if (if-nez(price)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(periodDuration)) goto L_12;
      L_12:
        periodDuration.hashCode();
      L_16:
        Integer.hashCode(cycleCount);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebBillingPhase(price=");
        new StringBuilder(..).append(price);
        new StringBuilder(..).append(", periodDuration=");
        new StringBuilder(..).append(periodDuration);
        new StringBuilder(..).append(", cycleCount=");
        db0.l(new StringBuilder(..), cycleCount, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingPrice
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingPrice {
    public static final WebBillingPrice$Companion Companion;
    private final long amountMicros;
    private final String currency;

    static <clinit>() {
        new WebBillingPrice$Companion(0);
        Companion = new WebBillingPrice$Companion(..);
        return;
    }

    public WebBillingPrice(int p0, long p1, String p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        amountMicros = p1;
        currency = p2;
        return;
      L_d:
        WebBillingPrice$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 3, WebBillingPrice$$serializer.getDescriptor(..));
        throw 0;
    }

    public WebBillingPrice(long p0, String p1) {
        p1.getClass();
        new Object();
        amountMicros = p0;
        currency = p1;
        return;
    }

    public static WebBillingPrice copy$default(WebBillingPrice p0, long p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(amountMicros, v2, currency);
        return WebBillingPrice.copy(..);
    }

    public static void getAmountMicros$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(WebBillingPrice p0, lp0 p1, SerialDescriptor p2) {
        p1.f0(p2, 0, amountMicros, v2);
        p1.U(p2, 1, currency);
        return;
    }

    public final long component1() {
        return amountMicros;
    }

    public final String component2() {
        return currency;
    }

    public final WebBillingPrice copy(long p0, String p1) {
        p1.getClass();
        new WebBillingPrice(p0, v2, p1);
        return new WebBillingPrice(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(v1)) goto L_15;
        return 0;
      L_15:
        Intrinsics.c(currency, currency);
        if (if-nez(Intrinsics.c(..))) goto L_20;
        return 0;
      L_20:
        return 1;
    }

    public final long getAmountMicros() {
        return amountMicros;
    }

    public final String getCurrency() {
        return currency;
    }

    public int hashCode() {
        Long.hashCode(amountMicros, v1);
        currency.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebBillingPrice(amountMicros=");
        new StringBuilder(..).append(amountMicros, v2);
        new StringBuilder(..).append(", currency=");
        sx2.r(new StringBuilder(..), currency, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingProductResponse
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingProductResponse {
    private static final KSerializer[] $childSerializers;
    public static final WebBillingProductResponse$Companion Companion;
    private final String defaultPurchaseOptionId;
    private final String description;
    private final String identifier;
    private final String productType;
    private final Map purchaseOptions;
    private final String title;

    static <clinit>() {
        new WebBillingProductResponse$Companion(0);
        Companion = new WebBillingProductResponse$Companion(..);
        new kb2(bw5.a, WebBillingPurchaseOption$$serializer.INSTANCE, 1);
        $childSerializers = 6;
        return;
    }

    public WebBillingProductResponse(int p0, String p1, String p2, String p3, String p4, String p5, Map p6, ih5 p7) {
        if (if-ne(39, p7)) goto L_25;
        new Object();
        identifier = p1;
        productType = p2;
        title = p3;
        if (if-nez(p1)) goto L_17;
        description = 0;
      L_17:
        description = p4;
      L_19:
        if (if-nez(p0)) goto L_20;
        defaultPurchaseOptionId = 0;
      L_20:
        defaultPurchaseOptionId = p5;
      L_22:
        purchaseOptions = p6;
        return;
      L_25:
        WebBillingProductResponse$$serializer.getDescriptor();
        de4.H(p0, 39, WebBillingProductResponse$$serializer.getDescriptor(..));
        throw 0;
    }

    public WebBillingProductResponse(String p0, String p1, String p2, String p3, String p4, Map p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p5.getClass();
        new Object();
        identifier = p0;
        productType = p1;
        title = p2;
        description = p3;
        defaultPurchaseOptionId = p4;
        purchaseOptions = p5;
        return;
    }

    public WebBillingProductResponse(String p0, String p1, String p2, String p3, String p4, Map p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        new WebBillingProductResponse(p0, p1, p2, 0, 0, p5);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return WebBillingProductResponse.$childSerializers;
    }

    public static WebBillingProductResponse copy$default(WebBillingProductResponse p0, String p1, String p2, String p3, String p4, String p5, Map p6, int p7, Object p8) {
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
        p0.copy(identifier, productType, title, description, defaultPurchaseOptionId, purchaseOptions);
        return WebBillingProductResponse.copy(..);
    }

    public static void getDefaultPurchaseOptionId$annotations() {
        return;
    }

    public static void getProductType$annotations() {
        return;
    }

    public static void getPurchaseOptions$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(WebBillingProductResponse p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, identifier);
        p1.U(p2, 1, productType);
        p1.U(p2, 2, title);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1b;
      L_1b:
        if (if-eqz(description)) goto L_27;
      L_1f:
        p1.A(p2, 3, bw5.a, description);
      L_27:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2e;
      L_2e:
        if (if-eqz(defaultPurchaseOptionId)) goto L_3a;
      L_32:
        p1.A(p2, 4, bw5.a, defaultPurchaseOptionId);
      L_3a:
        p1.V(p2, 5, WebBillingProductResponse.$childSerializers, purchaseOptions);
        return;
    }

    public final String component1() {
        return identifier;
    }

    public final String component2() {
        return productType;
    }

    public final String component3() {
        return title;
    }

    public final String component4() {
        return description;
    }

    public final String component5() {
        return defaultPurchaseOptionId;
    }

    public final Map component6() {
        return purchaseOptions;
    }

    public final WebBillingProductResponse copy(String p0, String p1, String p2, String p3, String p4, Map p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p5.getClass();
        new WebBillingProductResponse(p0, p1, p2, p3, p4, p5);
        return new WebBillingProductResponse(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(identifier, identifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(productType, productType);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(description, description);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(defaultPurchaseOptionId, defaultPurchaseOptionId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(purchaseOptions, purchaseOptions);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final String getDefaultPurchaseOptionId() {
        return defaultPurchaseOptionId;
    }

    public final String getDescription() {
        return description;
    }

    public final String getIdentifier() {
        return identifier;
    }

    public final String getProductType() {
        return productType;
    }

    public final Map getPurchaseOptions() {
        return purchaseOptions;
    }

    public final String getTitle() {
        return title;
    }

    public int hashCode() {
        identifier.hashCode();
        xp5.f(String.hashCode(..), productType, 31);
        xp5.f(xp5.f(..), title, 31);
        if (if-nez(description)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        if (if-nez(defaultPurchaseOptionId)) goto L_27;
      L_27:
        defaultPurchaseOptionId.hashCode();
      L_2b:
        purchaseOptions.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebBillingProductResponse(identifier=");
        new StringBuilder(..).append(identifier);
        new StringBuilder(..).append(", productType=");
        new StringBuilder(..).append(productType);
        new StringBuilder(..).append(", title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", description=");
        new StringBuilder(..).append(description);
        new StringBuilder(..).append(", defaultPurchaseOptionId=");
        new StringBuilder(..).append(defaultPurchaseOptionId);
        new StringBuilder(..).append(", purchaseOptions=");
        xp5.o(new StringBuilder(..), purchaseOptions, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingProductsResponse
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingProductsResponse {
    private static final KSerializer[] $childSerializers;
    public static final WebBillingProductsResponse$Companion Companion;
    private final List productDetails;

    static <clinit>() {
        new WebBillingProductsResponse$Companion(0);
        Companion = new WebBillingProductsResponse$Companion(..);
        new ep(WebBillingProductResponse$$serializer.INSTANCE, 0);
        $childSerializers = 1;
        return;
    }

    public WebBillingProductsResponse(int p0, List p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        productDetails = p1;
        return;
      L_b:
        WebBillingProductsResponse$$serializer.getDescriptor();
        de4.H(p0, 1, WebBillingProductsResponse$$serializer.getDescriptor(..));
        throw 0;
    }

    public WebBillingProductsResponse(List p0) {
        p0.getClass();
        new Object();
        productDetails = p0;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return WebBillingProductsResponse.$childSerializers;
    }

    public static WebBillingProductsResponse copy$default(WebBillingProductsResponse p0, List p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(productDetails);
        return WebBillingProductsResponse.copy(..);
    }

    public static void getProductDetails$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(WebBillingProductsResponse p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, WebBillingProductsResponse.$childSerializers, productDetails);
        return;
    }

    public final List component1() {
        return productDetails;
    }

    public final WebBillingProductsResponse copy(List p0) {
        p0.getClass();
        new WebBillingProductsResponse(p0);
        return new WebBillingProductsResponse(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(productDetails, productDetails);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final List getProductDetails() {
        return productDetails;
    }

    public int hashCode() {
        productDetails.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebBillingProductsResponse(productDetails=");
        db0.q(new StringBuilder(..), productDetails, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingPurchaseOption
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingPurchaseOption {
    public static final WebBillingPurchaseOption$Companion Companion;
    private final WebBillingPhase base;
    private final WebBillingPrice basePrice;
    private final WebBillingPhase introPrice;
    private final WebBillingPhase trial;

    static <clinit>() {
        new WebBillingPurchaseOption$Companion(0);
        Companion = new WebBillingPurchaseOption$Companion(..);
        return;
    }

    public WebBillingPurchaseOption() {
        new WebBillingPurchaseOption(0, 0, 0, 0, 15, 0);
        return;
    }

    public WebBillingPurchaseOption(int p0, WebBillingPrice p1, WebBillingPhase p2, WebBillingPhase p3, WebBillingPhase p4, ih5 p5) {
        new Object();
        if (if-nez(p5)) goto L_b;
        basePrice = 0;
      L_b:
        basePrice = p1;
      L_d:
        if (if-nez(p1)) goto L_14;
        base = 0;
      L_14:
        base = p2;
      L_16:
        if (if-nez(p1)) goto L_1d;
        trial = 0;
      L_1d:
        trial = p3;
      L_1f:
        if (if-nez(p0)) goto L_26;
        introPrice = 0;
        return;
      L_26:
        introPrice = p4;
        return;
    }

    public WebBillingPurchaseOption(WebBillingPrice p0, WebBillingPhase p1, WebBillingPhase p2, WebBillingPhase p3) {
        new Object();
        basePrice = p0;
        base = p1;
        trial = p2;
        introPrice = p3;
        return;
    }

    public WebBillingPurchaseOption(WebBillingPrice p0, WebBillingPhase p1, WebBillingPhase p2, WebBillingPhase p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        if (if-eqz(p5)) goto L_10;
      L_10:
        if (if-eqz(p4)) goto L_15;
      L_15:
        new WebBillingPurchaseOption(0, 0, 0, 0);
        return;
    }

    public static WebBillingPurchaseOption copy$default(WebBillingPurchaseOption p0, WebBillingPrice p1, WebBillingPhase p2, WebBillingPhase p3, WebBillingPhase p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(basePrice, base, trial, introPrice);
        return WebBillingPurchaseOption.copy(..);
    }

    public static void getBasePrice$annotations() {
        return;
    }

    public static void getIntroPrice$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(WebBillingPurchaseOption p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(basePrice)) goto L_13;
      L_b:
        p1.A(p2, 0, WebBillingPrice$$serializer.INSTANCE, basePrice);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(base)) goto L_26;
      L_1e:
        p1.A(p2, 1, WebBillingPhase$$serializer.INSTANCE, base);
      L_26:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2d;
      L_2d:
        if (if-eqz(trial)) goto L_39;
      L_31:
        p1.A(p2, 2, WebBillingPhase$$serializer.INSTANCE, trial);
      L_39:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_40;
      L_40:
        if (if-eqz(introPrice)) goto L_4c;
      L_44:
        p1.A(p2, 3, WebBillingPhase$$serializer.INSTANCE, introPrice);
      L_4c:
        return;
    }

    public final WebBillingPrice component1() {
        return basePrice;
    }

    public final WebBillingPhase component2() {
        return base;
    }

    public final WebBillingPhase component3() {
        return trial;
    }

    public final WebBillingPhase component4() {
        return introPrice;
    }

    public final WebBillingPurchaseOption copy(WebBillingPrice p0, WebBillingPhase p1, WebBillingPhase p2, WebBillingPhase p3) {
        new WebBillingPurchaseOption(p0, p1, p2, p3);
        return new WebBillingPurchaseOption(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(basePrice, basePrice);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(base, base);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(trial, trial);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(introPrice, introPrice);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final WebBillingPhase getBase() {
        return base;
    }

    public final WebBillingPrice getBasePrice() {
        return basePrice;
    }

    public final WebBillingPhase getIntroPrice() {
        return introPrice;
    }

    public final WebBillingPhase getTrial() {
        return trial;
    }

    public int hashCode() {
        if (if-nez(basePrice)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(base)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(trial)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(introPrice)) goto L_2c;
      L_2c:
        introPrice.hashCode();
      L_30:
        return WebBillingPrice.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebBillingPurchaseOption(basePrice=");
        new StringBuilder(..).append(basePrice);
        new StringBuilder(..).append(", base=");
        new StringBuilder(..).append(base);
        new StringBuilder(..).append(", trial=");
        new StringBuilder(..).append(trial);
        new StringBuilder(..).append(", introPrice=");
        new StringBuilder(..).append(introPrice);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.APISourceFailover$FailureDecision
// ============================================================
package com.revenuecat.purchases.common.networking;

public abstract class APISourceFailover$FailureDecision {
}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.APISourceFailover$FailureDecision$DeviceOffline
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class APISourceFailover$FailureDecision$DeviceOffline {
    public static final APISourceFailover$FailureDecision$DeviceOffline INSTANCE;

    static <clinit>() {
        new APISourceFailover$FailureDecision$DeviceOffline();
        INSTANCE = new APISourceFailover$FailureDecision$DeviceOffline(..);
        return;
    }

    private APISourceFailover$FailureDecision$DeviceOffline() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.APISourceFailover$FailureDecision$RetryNextSource
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class APISourceFailover$FailureDecision$RetryNextSource {
    private final APISourceFailover$ResolvedSource next;

    public APISourceFailover$FailureDecision$RetryNextSource(APISourceFailover$ResolvedSource p0) {
        p0.getClass();
        new Object();
        next = p0;
        return;
    }

    public static APISourceFailover$FailureDecision$RetryNextSource copy$default(APISourceFailover$FailureDecision$RetryNextSource p0, APISourceFailover$ResolvedSource p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(next);
        return APISourceFailover$FailureDecision$RetryNextSource.copy(..);
    }

    public final APISourceFailover$ResolvedSource component1() {
        return next;
    }

    public final APISourceFailover$FailureDecision$RetryNextSource copy(APISourceFailover$ResolvedSource p0) {
        p0.getClass();
        new APISourceFailover$FailureDecision$RetryNextSource(p0);
        return new APISourceFailover$FailureDecision$RetryNextSource(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(next, next);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final APISourceFailover$ResolvedSource getNext() {
        return next;
    }

    public int hashCode() {
        next.hashCode();
        return APISourceFailover$ResolvedSource.hashCode(..);
    }

    public String toString() {
        new StringBuilder("RetryNextSource(next=");
        new StringBuilder(..).append(next);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.APISourceFailover$FailureDecision$SourceHealthy
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class APISourceFailover$FailureDecision$SourceHealthy {
    public static final APISourceFailover$FailureDecision$SourceHealthy INSTANCE;

    static <clinit>() {
        new APISourceFailover$FailureDecision$SourceHealthy();
        INSTANCE = new APISourceFailover$FailureDecision$SourceHealthy(..);
        return;
    }

    private APISourceFailover$FailureDecision$SourceHealthy() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.APISourceFailover$FailureDecision$SourcesExhausted
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class APISourceFailover$FailureDecision$SourcesExhausted {
    public static final APISourceFailover$FailureDecision$SourcesExhausted INSTANCE;

    static <clinit>() {
        new APISourceFailover$FailureDecision$SourcesExhausted();
        INSTANCE = new APISourceFailover$FailureDecision$SourcesExhausted(..);
        return;
    }

    private APISourceFailover$FailureDecision$SourcesExhausted() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.APISourceFailover$ResolvedSource
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class APISourceFailover$ResolvedSource {
    private final RemoteConfigSourceHandle handle;
    private final URL url;

    public APISourceFailover$ResolvedSource(RemoteConfigSourceHandle p0, URL p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        handle = p0;
        url = p1;
        return;
    }

    public static APISourceFailover$ResolvedSource copy$default(APISourceFailover$ResolvedSource p0, RemoteConfigSourceHandle p1, URL p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(handle, url);
        return APISourceFailover$ResolvedSource.copy(..);
    }

    public final RemoteConfigSourceHandle component1() {
        return handle;
    }

    public final URL component2() {
        return url;
    }

    public final APISourceFailover$ResolvedSource copy(RemoteConfigSourceHandle p0, URL p1) {
        p0.getClass();
        p1.getClass();
        new APISourceFailover$ResolvedSource(p0, p1);
        return new APISourceFailover$ResolvedSource(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(handle, handle);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(url, url);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final RemoteConfigSourceHandle getHandle() {
        return handle;
    }

    public final URL getUrl() {
        return url;
    }

    public int hashCode() {
        handle.hashCode();
        url.hashCode();
        return URL.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ResolvedSource(handle=");
        new StringBuilder(..).append(handle);
        new StringBuilder(..).append(", url=");
        new StringBuilder(..).append(url);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.APISourceFailover$onRequestFailure$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class APISourceFailover$onRequestFailure$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final APISourceFailover$ResolvedSource $source$inlined;

    public APISourceFailover$onRequestFailure$$inlined$log$1(LogIntent p0, APISourceFailover$ResolvedSource p1) {
        $intent = p0;
        $source$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        APISourceFailover$onRequestFailure$$inlined$log$1.invoke();
        return APISourceFailover$onRequestFailure$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        new StringBuilder("Device appears to be offline; not failing over from ");
        $source$inlined.getHandle();
        RemoteConfigSourceHandle.getUrl();
        new StringBuilder(..).append(RemoteConfigSourceHandle.getUrl(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.APISourceFailover$onRequestFailure$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class APISourceFailover$onRequestFailure$$inlined$log$2 extends Lambda {
    final LogIntent $intent;
    final APISourceFailover$ResolvedSource $source$inlined;

    public APISourceFailover$onRequestFailure$$inlined$log$2(LogIntent p0, APISourceFailover$ResolvedSource p1) {
        $intent = p0;
        $source$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        APISourceFailover$onRequestFailure$$inlined$log$2.invoke();
        return APISourceFailover$onRequestFailure$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        new StringBuilder("API source ");
        $source$inlined.getHandle();
        RemoteConfigSourceHandle.getUrl();
        new StringBuilder(..).append(RemoteConfigSourceHandle.getUrl(..));
        new StringBuilder(..).append(" is healthy despite the request failing; not failing over.");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.ConnectionErrorReason$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class ConnectionErrorReason$Companion {
    private ConnectionErrorReason$Companion() {
        new Object();
        return;
    }

    public ConnectionErrorReason$Companion(DefaultConstructorMarker p0) {
        new ConnectionErrorReason$Companion();
        return;
    }

    public final ConnectionErrorReason fromIOException(IOException p0) {
        p0.getClass();
        if (if-eqz(this)) goto L_a;
        return ConnectionErrorReason.TIMEOUT;
      L_a:
        if (if-eqz(ConnectionErrorReason.TIMEOUT)) goto L_10;
      L_10:
      L_12:
        if (if-eqz(1)) goto L_17;
        return ConnectionErrorReason.NO_NETWORK;
      L_17:
        return ConnectionErrorReason.OTHER;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.ETagCacheMetadata$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class ETagCacheMetadata$Companion {
    private ETagCacheMetadata$Companion() {
        new Object();
        return;
    }

    public ETagCacheMetadata$Companion(DefaultConstructorMarker p0) {
        new ETagCacheMetadata$Companion();
        return;
    }

    public final ETagCacheMetadata deserialize(String p0) {
        p0.getClass();
        new JSONObject(p0);
        new JSONObject(..).optLong("lastRefreshTime", -1L, v3);
        Long.valueOf(JSONObject.optLong(..), v5);
        Long.valueOf(..).longValue();
        if (if-eqz(Number.longValue(..))) goto L_20;
      L_20:
      L_21:
        if (if-eqz(0)) goto L_2d;
        0.longValue();
        new Date(Number.longValue(..), v5);
      L_2d:
      L_2e:
        new JSONObject(..).optLong("requestDate", -1L, v3);
        Long.valueOf(JSONObject.optLong(..), v5);
        Long.valueOf(..).longValue();
        if (if-eqz(-1L)) goto L_41;
      L_41:
      L_42:
        if (if-eqz(0)) goto L_4f;
        0.longValue();
        new Date(Number.longValue(..), v3);
      L_4f:
      L_50:
        new JSONObject(..).has("verificationResult");
        if (if-eqz(JSONObject.has(..))) goto L_63;
        new JSONObject(..).getString("verificationResult");
        JSONObject.getString(..).getClass();
        VerificationResult.valueOf(JSONObject.getString(..));
      L_61:
      L_63:
      L_66:
        new JSONObject(..).getString("eTag");
        JSONObject.getString(..).getClass();
        new ETagData(JSONObject.getString(..), 0);
        new JSONObject(..).getInt("responseCode");
        new JSONObject(..).optBoolean("isLoadShedderResponse", 0);
        new JSONObject(..).optBoolean("isFallbackURL", 0);
        new JSONObject(..).getLong("payloadChecksum");
        new ETagCacheMetadata(new ETagData(..), JSONObject.getInt(..), 0, VerificationResult.valueOf(..), JSONObject.optBoolean(..), JSONObject.optBoolean(..), JSONObject.getLong(..), v13);
        return new ETagCacheMetadata(..);
        return 0;
    }

    public final ETagCacheMetadata fromResult(HTTPResult p0, ETagData p1, long p2) {
        p0.getClass();
        p1.getClass();
        p0.getResponseCode();
        p0.getRequestDate();
        p0.getVerificationResult();
        p0.isLoadShedderResponse();
        p0.isFallbackURL();
        new ETagCacheMetadata(p1, HTTPResult.getResponseCode(..), HTTPResult.getRequestDate(..), HTTPResult.getVerificationResult(..), HTTPResult.isLoadShedderResponse(..), HTTPResult.isFallbackURL(..), p2, v8);
        return new ETagCacheMetadata(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.ETagManager$1
// ============================================================
package com.revenuecat.purchases.common.networking;

final class ETagManager$1 extends Lambda {
    final Context $context;

    public ETagManager$1(Context p0) {
        $context = p0;
        new Lambda(0);
        return;
    }

    public final SharedPreferences invoke() {
        ETagManager.Companion.deleteLegacyPreferencesFile$purchases_defaultsRelease($context);
        ETagManager.Companion.initializeSharedPreferences($context);
        return ETagManager$Companion.initializeSharedPreferences(..);
    }

    public Object invoke() {
        ETagManager$1.invoke();
        return ETagManager$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.ETagManager$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class ETagManager$Companion {
    private ETagManager$Companion() {
        new Object();
        return;
    }

    public ETagManager$Companion(DefaultConstructorMarker p0) {
        new ETagManager$Companion();
        return;
    }

    public final void deleteLegacyPreferencesFile$purchases_defaultsRelease(Context p0) {
        p0.getClass();
        AndroidVersionUtilsKt.isAndroidNOrNewer();
        if (if-eqz(AndroidVersionUtilsKt.isAndroidNOrNewer(..))) goto L_2e;
        new StringBuilder();
        p0.getPackageName();
        new StringBuilder(..).append(Context.getPackageName(..));
        new StringBuilder(..).append("_preferences_etags");
        new StringBuilder(..).toString();
        p0.deleteSharedPreferences(StringBuilder.toString(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to delete the legacy ETag preferences file.", StringBuilder.toString(..));
      L_2e:
        return;
    }

    public final SharedPreferences initializeSharedPreferences(Context p0) {
        p0.getClass();
        new StringBuilder();
        p0.getPackageName();
        new StringBuilder(..).append(Context.getPackageName(..));
        new StringBuilder(..).append("_preferences_etags_v2");
        new StringBuilder(..).toString();
        p0.getSharedPreferences(StringBuilder.toString(..), 0);
        Context.getSharedPreferences(..).getClass();
        return Context.getSharedPreferences(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.ETagManager$getHTTPResultFromCacheOrBackend$lambda$3$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class ETagManager$getHTTPResultFromCacheOrBackend$lambda$3$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final HTTPResult $resultFromBackend$inlined;

    public ETagManager$getHTTPResultFromCacheOrBackend$lambda$3$$inlined$log$1(LogIntent p0, HTTPResult p1) {
        $intent = p0;
        $resultFromBackend$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ETagManager$getHTTPResultFromCacheOrBackend$lambda$3$$inlined$log$1.invoke();
        return ETagManager$getHTTPResultFromCacheOrBackend$lambda$3$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "We can't find the cached response, but call has already been retried. Returning result from backend: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.ETagPayloadStore$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

final class ETagPayloadStore$Companion {
    private ETagPayloadStore$Companion() {
        new Object();
        return;
    }

    public ETagPayloadStore$Companion(DefaultConstructorMarker p0) {
        new ETagPayloadStore$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$AliasUsers
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$AliasUsers extends Endpoint {
    private final String userId;

    public Endpoint$AliasUsers(String p0) {
        p0.getClass();
        new Endpoint("/v1/subscribers/%s/alias", "alias_users", 0, 4, 0);
        userId = p0;
        return;
    }

    public static Endpoint$AliasUsers copy$default(Endpoint$AliasUsers p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(userId);
        return Endpoint$AliasUsers.copy(..);
    }

    public final String component1() {
        return userId;
    }

    public final Endpoint$AliasUsers copy(String p0) {
        p0.getClass();
        new Endpoint$AliasUsers(p0);
        return new Endpoint$AliasUsers(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        Uri.encode(userId);
        Arrays.copyOf(v1, 1);
        String.format(Endpoint.getPathTemplate(..), Arrays.copyOf(..));
        return String.format(..);
    }

    public final String getUserId() {
        return userId;
    }

    public int hashCode() {
        userId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("AliasUsers(userId=");
        sx2.r(new StringBuilder(..), userId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$GetAmazonReceipt
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$GetAmazonReceipt extends Endpoint {
    private final String receiptId;
    private final String userId;

    public Endpoint$GetAmazonReceipt(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Endpoint("/v1/receipts/amazon/%s/%s", "get_amazon_receipt", 0, 4, 0);
        userId = p0;
        receiptId = p1;
        return;
    }

    public static Endpoint$GetAmazonReceipt copy$default(Endpoint$GetAmazonReceipt p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(userId, receiptId);
        return Endpoint$GetAmazonReceipt.copy(..);
    }

    public final String component1() {
        return userId;
    }

    public final String component2() {
        return receiptId;
    }

    public final Endpoint$GetAmazonReceipt copy(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Endpoint$GetAmazonReceipt(p0, p1);
        return new Endpoint$GetAmazonReceipt(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(receiptId, receiptId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        Uri.encode(userId);
        Arrays.copyOf(v1, 2);
        String.format(Endpoint.getPathTemplate(..), Arrays.copyOf(..));
        return String.format(..);
    }

    public final String getReceiptId() {
        return receiptId;
    }

    public final String getUserId() {
        return userId;
    }

    public int hashCode() {
        userId.hashCode();
        receiptId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("GetAmazonReceipt(userId=");
        new StringBuilder(..).append(userId);
        new StringBuilder(..).append(", receiptId=");
        sx2.r(new StringBuilder(..), receiptId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$GetCustomerCenterConfig
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$GetCustomerCenterConfig extends Endpoint {
    private final String userId;

    public Endpoint$GetCustomerCenterConfig(String p0) {
        p0.getClass();
        new Endpoint("/v1/customercenter/%s", "get_customer_center_config", 0, 4, 0);
        userId = p0;
        return;
    }

    public static Endpoint$GetCustomerCenterConfig copy$default(Endpoint$GetCustomerCenterConfig p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(userId);
        return Endpoint$GetCustomerCenterConfig.copy(..);
    }

    public final String component1() {
        return userId;
    }

    public final Endpoint$GetCustomerCenterConfig copy(String p0) {
        p0.getClass();
        new Endpoint$GetCustomerCenterConfig(p0);
        return new Endpoint$GetCustomerCenterConfig(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        Uri.encode(userId);
        Arrays.copyOf(v1, 1);
        String.format(Endpoint.getPathTemplate(..), Arrays.copyOf(..));
        return String.format(..);
    }

    public final String getUserId() {
        return userId;
    }

    public int hashCode() {
        userId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("GetCustomerCenterConfig(userId=");
        sx2.r(new StringBuilder(..), userId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$GetCustomerInfo
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$GetCustomerInfo extends Endpoint {
    private final String userId;

    public Endpoint$GetCustomerInfo(String p0) {
        p0.getClass();
        new Endpoint("/v1/subscribers/%s", "get_customer", 0, 4, 0);
        userId = p0;
        return;
    }

    public static Endpoint$GetCustomerInfo copy$default(Endpoint$GetCustomerInfo p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(userId);
        return Endpoint$GetCustomerInfo.copy(..);
    }

    public final String component1() {
        return userId;
    }

    public final Endpoint$GetCustomerInfo copy(String p0) {
        p0.getClass();
        new Endpoint$GetCustomerInfo(p0);
        return new Endpoint$GetCustomerInfo(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        Uri.encode(userId);
        Arrays.copyOf(v1, 1);
        String.format(Endpoint.getPathTemplate(..), Arrays.copyOf(..));
        return String.format(..);
    }

    public final String getUserId() {
        return userId;
    }

    public int hashCode() {
        userId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("GetCustomerInfo(userId=");
        sx2.r(new StringBuilder(..), userId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$GetOfferings
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$GetOfferings extends Endpoint {
    private final String userId;

    public Endpoint$GetOfferings(String p0) {
        p0.getClass();
        new Endpoint("/v1/subscribers/%s/offerings", "get_offerings", "/v1/offerings", 0);
        userId = p0;
        return;
    }

    public static Endpoint$GetOfferings copy$default(Endpoint$GetOfferings p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(userId);
        return Endpoint$GetOfferings.copy(..);
    }

    public final String component1() {
        return userId;
    }

    public final Endpoint$GetOfferings copy(String p0) {
        p0.getClass();
        new Endpoint$GetOfferings(p0);
        return new Endpoint$GetOfferings(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public String getPath(boolean p0) {
        if (if-eqz(p0)) goto L_d;
        Endpoint.getFallbackPath();
        if (if-eqz(Endpoint.getFallbackPath(..))) goto L_d;
        Endpoint.getFallbackPath();
        return Endpoint.getFallbackPath(..);
      L_d:
        Endpoint.getFallbackPath(..).getPathTemplate();
        Uri.encode(userId);
        Arrays.copyOf(v1, 1);
        String.format(Endpoint.getPathTemplate(..), Arrays.copyOf(..));
        return String.format(..);
    }

    public final String getUserId() {
        return userId;
    }

    public int hashCode() {
        userId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("GetOfferings(userId=");
        sx2.r(new StringBuilder(..), userId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$GetProductEntitlementMapping
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$GetProductEntitlementMapping extends Endpoint {
    public static final Endpoint$GetProductEntitlementMapping INSTANCE;

    static <clinit>() {
        new Endpoint$GetProductEntitlementMapping();
        INSTANCE = new Endpoint$GetProductEntitlementMapping(..);
        return;
    }

    private Endpoint$GetProductEntitlementMapping() {
        new Endpoint("/v1/product_entitlement_mapping", "get_product_entitlement_mapping", "/v1/product_entitlement_mapping", 0);
        return;
    }

    public String getPath(boolean p0) {
        if (if-eqz(p0)) goto L_d;
        Endpoint.getFallbackPath();
        if (if-eqz(Endpoint.getFallbackPath(..))) goto L_d;
        Endpoint.getFallbackPath();
        return Endpoint.getFallbackPath(..);
      L_d:
        Endpoint.getFallbackPath(..).getPathTemplate();
        return Endpoint.getPathTemplate(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$GetRemoteConfig
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$GetRemoteConfig extends Endpoint {
    private final String domain;
    private final boolean expectsRCFormatResponse;

    public Endpoint$GetRemoteConfig(String p0) {
        p0.getClass();
        new Endpoint("/v1/config/%s", "remote_config", 0, 4, 0);
        domain = p0;
        expectsRCFormatResponse = 1;
        return;
    }

    public static Endpoint$GetRemoteConfig copy$default(Endpoint$GetRemoteConfig p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(domain);
        return Endpoint$GetRemoteConfig.copy(..);
    }

    public final String component1() {
        return domain;
    }

    public final Endpoint$GetRemoteConfig copy(String p0) {
        p0.getClass();
        new Endpoint$GetRemoteConfig(p0);
        return new Endpoint$GetRemoteConfig(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(domain, domain);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getDomain() {
        return domain;
    }

    public boolean getExpectsRCFormatResponse() {
        return expectsRCFormatResponse;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        Uri.encode(domain);
        Arrays.copyOf(v1, 1);
        String.format(Endpoint.getPathTemplate(..), Arrays.copyOf(..));
        return String.format(..);
    }

    public int hashCode() {
        domain.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("GetRemoteConfig(domain=");
        sx2.r(new StringBuilder(..), domain, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$GetRemoteConfigFallback
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$GetRemoteConfigFallback extends Endpoint {
    private final String domain;

    public Endpoint$GetRemoteConfigFallback(String p0) {
        p0.getClass();
        new Endpoint("/v1/config/%s", "remote_config_fallback", 0, 4, 0);
        domain = p0;
        return;
    }

    public static Endpoint$GetRemoteConfigFallback copy$default(Endpoint$GetRemoteConfigFallback p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(domain);
        return Endpoint$GetRemoteConfigFallback.copy(..);
    }

    public final String component1() {
        return domain;
    }

    public final Endpoint$GetRemoteConfigFallback copy(String p0) {
        p0.getClass();
        new Endpoint$GetRemoteConfigFallback(p0);
        return new Endpoint$GetRemoteConfigFallback(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(domain, domain);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getDomain() {
        return domain;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        Uri.encode(domain);
        Arrays.copyOf(v1, 1);
        String.format(Endpoint.getPathTemplate(..), Arrays.copyOf(..));
        return String.format(..);
    }

    public int hashCode() {
        domain.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("GetRemoteConfigFallback(domain=");
        sx2.r(new StringBuilder(..), domain, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$GetRewardVerification
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$GetRewardVerification extends Endpoint {
    private final String clientTransactionId;
    private final String userId;

    public Endpoint$GetRewardVerification(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Endpoint("/v1/subscribers/%s/ads/reward_verifications/%s", "get_reward_verification", 0, 4, 0);
        userId = p0;
        clientTransactionId = p1;
        return;
    }

    public static Endpoint$GetRewardVerification copy$default(Endpoint$GetRewardVerification p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(userId, clientTransactionId);
        return Endpoint$GetRewardVerification.copy(..);
    }

    public final String component1() {
        return userId;
    }

    public final String component2() {
        return clientTransactionId;
    }

    public final Endpoint$GetRewardVerification copy(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Endpoint$GetRewardVerification(p0, p1);
        return new Endpoint$GetRewardVerification(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(clientTransactionId, clientTransactionId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getClientTransactionId() {
        return clientTransactionId;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        Uri.encode(userId);
        Uri.encode(clientTransactionId);
        Arrays.copyOf(v1, 2);
        String.format(Endpoint.getPathTemplate(..), Arrays.copyOf(..));
        return String.format(..);
    }

    public final String getUserId() {
        return userId;
    }

    public int hashCode() {
        userId.hashCode();
        clientTransactionId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("GetRewardVerification(userId=");
        new StringBuilder(..).append(userId);
        new StringBuilder(..).append(", clientTransactionId=");
        sx2.r(new StringBuilder(..), clientTransactionId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$GetVirtualCurrencies
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$GetVirtualCurrencies extends Endpoint {
    private final String userId;

    public Endpoint$GetVirtualCurrencies(String p0) {
        p0.getClass();
        new Endpoint("/v1/subscribers/%s/virtual_currencies", "get_virtual_currencies", 0, 4, 0);
        userId = p0;
        return;
    }

    public static Endpoint$GetVirtualCurrencies copy$default(Endpoint$GetVirtualCurrencies p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(userId);
        return Endpoint$GetVirtualCurrencies.copy(..);
    }

    public final String component1() {
        return userId;
    }

    public final Endpoint$GetVirtualCurrencies copy(String p0) {
        p0.getClass();
        new Endpoint$GetVirtualCurrencies(p0);
        return new Endpoint$GetVirtualCurrencies(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        Uri.encode(userId);
        Arrays.copyOf(v1, 1);
        String.format(Endpoint.getPathTemplate(..), Arrays.copyOf(..));
        return String.format(..);
    }

    public final String getUserId() {
        return userId;
    }

    public int hashCode() {
        userId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("GetVirtualCurrencies(userId=");
        sx2.r(new StringBuilder(..), userId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$LogIn
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$LogIn extends Endpoint {
    public static final Endpoint$LogIn INSTANCE;

    static <clinit>() {
        new Endpoint$LogIn();
        INSTANCE = new Endpoint$LogIn(..);
        return;
    }

    private Endpoint$LogIn() {
        new Endpoint("/v1/subscribers/identify", "log_in", 0, 4, 0);
        return;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        return Endpoint.getPathTemplate(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$PostAttributes
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$PostAttributes extends Endpoint {
    private final String userId;

    public Endpoint$PostAttributes(String p0) {
        p0.getClass();
        new Endpoint("/v1/subscribers/%s/attributes", "post_attributes", 0, 4, 0);
        userId = p0;
        return;
    }

    public static Endpoint$PostAttributes copy$default(Endpoint$PostAttributes p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(userId);
        return Endpoint$PostAttributes.copy(..);
    }

    public final String component1() {
        return userId;
    }

    public final Endpoint$PostAttributes copy(String p0) {
        p0.getClass();
        new Endpoint$PostAttributes(p0);
        return new Endpoint$PostAttributes(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        Uri.encode(userId);
        Arrays.copyOf(v1, 1);
        String.format(Endpoint.getPathTemplate(..), Arrays.copyOf(..));
        return String.format(..);
    }

    public final String getUserId() {
        return userId;
    }

    public int hashCode() {
        userId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PostAttributes(userId=");
        sx2.r(new StringBuilder(..), userId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$PostCreateSupportTicket
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$PostCreateSupportTicket extends Endpoint {
    public static final Endpoint$PostCreateSupportTicket INSTANCE;

    static <clinit>() {
        new Endpoint$PostCreateSupportTicket();
        INSTANCE = new Endpoint$PostCreateSupportTicket(..);
        return;
    }

    private Endpoint$PostCreateSupportTicket() {
        new Endpoint("/v1/customercenter/support/create-ticket", "post_create_support_ticket", 0, 4, 0);
        return;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        return Endpoint.getPathTemplate(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$PostDiagnostics
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$PostDiagnostics extends Endpoint {
    public static final Endpoint$PostDiagnostics INSTANCE;

    static <clinit>() {
        new Endpoint$PostDiagnostics();
        INSTANCE = new Endpoint$PostDiagnostics(..);
        return;
    }

    private Endpoint$PostDiagnostics() {
        new Endpoint("/v1/diagnostics", "post_diagnostics", 0, 4, 0);
        return;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        return Endpoint.getPathTemplate(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$PostEvents
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$PostEvents extends Endpoint {
    public static final Endpoint$PostEvents INSTANCE;

    static <clinit>() {
        new Endpoint$PostEvents();
        INSTANCE = new Endpoint$PostEvents(..);
        return;
    }

    private Endpoint$PostEvents() {
        new Endpoint("/v1/events", "post_paywall_events", 0, 4, 0);
        return;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        return Endpoint.getPathTemplate(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$PostReceipt
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$PostReceipt extends Endpoint {
    public static final Endpoint$PostReceipt INSTANCE;

    static <clinit>() {
        new Endpoint$PostReceipt();
        INSTANCE = new Endpoint$PostReceipt(..);
        return;
    }

    private Endpoint$PostReceipt() {
        new Endpoint("/v1/receipts", "post_receipt", 0, 4, 0);
        return;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        return Endpoint.getPathTemplate(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$PostRedeemWebPurchase
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$PostRedeemWebPurchase extends Endpoint {
    public static final Endpoint$PostRedeemWebPurchase INSTANCE;

    static <clinit>() {
        new Endpoint$PostRedeemWebPurchase();
        INSTANCE = new Endpoint$PostRedeemWebPurchase(..);
        return;
    }

    private Endpoint$PostRedeemWebPurchase() {
        new Endpoint("/v1/subscribers/redeem_purchase", "post_redeem_web_purchase", 0, 4, 0);
        return;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        return Endpoint.getPathTemplate(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$WebBillingGetProducts
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class Endpoint$WebBillingGetProducts extends Endpoint {
    private final Set productIds;
    private final String userId;

    public Endpoint$WebBillingGetProducts(String p0, Set p1) {
        p0.getClass();
        p1.getClass();
        new Endpoint("/rcbilling/v1/subscribers/%s/products?id=%s", "web_billing_get_products", 0, 4, 0);
        userId = p0;
        productIds = p1;
        return;
    }

    public static Endpoint$WebBillingGetProducts copy$default(Endpoint$WebBillingGetProducts p0, String p1, Set p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(userId, productIds);
        return Endpoint$WebBillingGetProducts.copy(..);
    }

    public final String component1() {
        return userId;
    }

    public final Set component2() {
        return productIds;
    }

    public final Endpoint$WebBillingGetProducts copy(String p0, Set p1) {
        p0.getClass();
        p1.getClass();
        new Endpoint$WebBillingGetProducts(p0, p1);
        return new Endpoint$WebBillingGetProducts(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(productIds, productIds);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public String getPath(boolean p0) {
        Endpoint.getPathTemplate();
        Uri.encode(userId);
        CollectionsKt.S(productIds, "&id=", 0, 0, Endpoint$WebBillingGetProducts$getPath$1.INSTANCE, 30);
        Arrays.copyOf(v7, 2);
        String.format(Endpoint.getPathTemplate(..), Arrays.copyOf(..));
        return String.format(..);
    }

    public final Set getProductIds() {
        return productIds;
    }

    public final String getUserId() {
        return userId;
    }

    public int hashCode() {
        userId.hashCode();
        productIds.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebBillingGetProducts(userId=");
        new StringBuilder(..).append(userId);
        new StringBuilder(..).append(", productIds=");
        new StringBuilder(..).append(productIds);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.Endpoint$WebBillingGetProducts$getPath$1
// ============================================================
package com.revenuecat.purchases.common.networking;

final class Endpoint$WebBillingGetProducts$getPath$1 extends Lambda {
    public static final Endpoint$WebBillingGetProducts$getPath$1 INSTANCE;

    static <clinit>() {
        new Endpoint$WebBillingGetProducts$getPath$1();
        INSTANCE = new Endpoint$WebBillingGetProducts$getPath$1(..);
        return;
    }

    public Endpoint$WebBillingGetProducts$getPath$1() {
        new Lambda(1);
        return;
    }

    public final CharSequence invoke(String p0) {
        p0.getClass();
        Uri.encode(p0);
        Uri.encode(..).getClass();
        return Uri.encode(..);
    }

    public Object invoke(Object p0) {
        Endpoint$WebBillingGetProducts$getPath$1.invoke(p0);
        return Endpoint$WebBillingGetProducts$getPath$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPRequest$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class HTTPRequest$Companion {
    private HTTPRequest$Companion() {
        new Object();
        return;
    }

    public HTTPRequest$Companion(DefaultConstructorMarker p0) {
        new HTTPRequest$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPResult$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class HTTPResult$Companion {
    private HTTPResult$Companion() {
        new Object();
        return;
    }

    public HTTPResult$Companion(DefaultConstructorMarker p0) {
        new HTTPResult$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPResult$Origin
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class HTTPResult$Origin extends Enum {
    private static final HTTPResult$Origin[] $VALUES;
    public static final HTTPResult$Origin BACKEND;
    public static final HTTPResult$Origin CACHE;

    private static final HTTPResult$Origin[] $values() {
        return v0;
    }

    static <clinit>() {
        new HTTPResult$Origin("BACKEND", 0);
        BACKEND = new HTTPResult$Origin(..);
        new HTTPResult$Origin("CACHE", 1);
        CACHE = new HTTPResult$Origin(..);
        HTTPResult$Origin.$values();
        $VALUES = HTTPResult$Origin.$values(..);
        return;
    }

    private HTTPResult$Origin(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static HTTPResult$Origin valueOf(String p0) {
        Enum.valueOf(HTTPResult$Origin.class, p0);
        return Enum.valueOf(..);
    }

    public static HTTPResult$Origin[] values() {
        HTTPResult$Origin.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPResult$Payload
// ============================================================
package com.revenuecat.purchases.common.networking;

public abstract class HTTPResult$Payload {
    public static String access$getText$jd(HTTPResult$Payload p0) {
        p0.getText();
        return HTTPResult$Payload.getText(..);
    }

    public String getText() {
        if (if-eqz(v0)) goto L_b;
        HTTPResult$Payload$Text.getValue();
        return HTTPResult$Payload$Text.getValue(..);
      L_b:
        if (if-eqz(HTTPResult$Payload$Text.getValue(..))) goto L_12;
        return "";
      L_12:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPResult$Payload$DefaultImpls
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class HTTPResult$Payload$DefaultImpls {
    public static String getText(HTTPResult$Payload p0) {
        HTTPResult$Payload.access$getText$jd(p0);
        return HTTPResult$Payload.access$getText$jd(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPResult$Payload$RCFormat
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class HTTPResult$Payload$RCFormat {
    private final byte[] bytes;

    public HTTPResult$Payload$RCFormat(byte[] p0) {
        p0.getClass();
        new Object();
        bytes = p0;
        return;
    }

    public boolean equals(Object p0) {
        if (if-eq(this, p0)) goto L_15;
        if (if-eqz(v0)) goto L_13;
        Arrays.equals(bytes, bytes);
        if (if-eqz(Arrays.equals(..))) goto L_13;
      L_13:
        return 0;
      L_15:
        return 1;
    }

    public final byte[] getBytes() {
        return bytes;
    }

    public int hashCode() {
        Arrays.hashCode(bytes);
        return Arrays.hashCode(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPResult$Payload$Text
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class HTTPResult$Payload$Text {
    private final String value;

    public HTTPResult$Payload$Text(String p0) {
        p0.getClass();
        new Object();
        value = p0;
        return;
    }

    public static HTTPResult$Payload$Text copy$default(HTTPResult$Payload$Text p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value);
        return HTTPResult$Payload$Text.copy(..);
    }

    public final String component1() {
        return value;
    }

    public final HTTPResult$Payload$Text copy(String p0) {
        p0.getClass();
        new HTTPResult$Payload$Text(p0);
        return new HTTPResult$Payload$Text(..);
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

    public final String getValue() {
        return value;
    }

    public int hashCode() {
        String.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Text(value=");
        sx2.r(new StringBuilder(..), value, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPResult$body$2
// ============================================================
package com.revenuecat.purchases.common.networking;

final class HTTPResult$body$2 extends Lambda {
    final HTTPResult this$0;

    public HTTPResult$body$2(HTTPResult p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        HTTPResult$body$2.invoke();
        return HTTPResult$body$2.invoke(..);
    }

    public final JSONObject invoke() {
        HTTPResult.access$parseBody(this$0);
        return HTTPResult.access$parseBody(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPTimeoutManager$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class HTTPTimeoutManager$Companion {
    private HTTPTimeoutManager$Companion() {
        new Object();
        return;
    }

    public HTTPTimeoutManager$Companion(DefaultConstructorMarker p0) {
        new HTTPTimeoutManager$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.HTTPTimeoutManager$RequestResult
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class HTTPTimeoutManager$RequestResult extends Enum {
    private static final HTTPTimeoutManager$RequestResult[] $VALUES;
    public static final HTTPTimeoutManager$RequestResult MAIN_SOURCE_TIMED_OUT;
    public static final HTTPTimeoutManager$RequestResult OTHER_RESULT;
    public static final HTTPTimeoutManager$RequestResult SUCCESS_ON_MAIN_BACKEND;

    private static final HTTPTimeoutManager$RequestResult[] $values() {
        return v0;
    }

    static <clinit>() {
        new HTTPTimeoutManager$RequestResult("SUCCESS_ON_MAIN_BACKEND", 0);
        SUCCESS_ON_MAIN_BACKEND = new HTTPTimeoutManager$RequestResult(..);
        new HTTPTimeoutManager$RequestResult("MAIN_SOURCE_TIMED_OUT", 1);
        MAIN_SOURCE_TIMED_OUT = new HTTPTimeoutManager$RequestResult(..);
        new HTTPTimeoutManager$RequestResult("OTHER_RESULT", 2);
        OTHER_RESULT = new HTTPTimeoutManager$RequestResult(..);
        HTTPTimeoutManager$RequestResult.$values();
        $VALUES = HTTPTimeoutManager$RequestResult.$values(..);
        return;
    }

    private HTTPTimeoutManager$RequestResult(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static HTTPTimeoutManager$RequestResult valueOf(String p0) {
        Enum.valueOf(HTTPTimeoutManager$RequestResult.class, p0);
        return Enum.valueOf(..);
    }

    public static HTTPTimeoutManager$RequestResult[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RCContainer$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class RCContainer$Companion {
    private RCContainer$Companion() {
        new Object();
        return;
    }

    public RCContainer$Companion(DefaultConstructorMarker p0) {
        new RCContainer$Companion();
        return;
    }

    private final void alignTo(ByteBuffer p0, int p1) {
        p0.position();
        if (if-nez(Buffer.position(..))) goto L_8;
        return;
      L_8:
        p0.remaining();
        if (if-le(p1, Buffer.remaining(..))) goto L_17;
        p0.limit();
        p0.position(Buffer.limit(..));
        return;
      L_17:
        p0.position();
        p0.position(Buffer.position(..));
        return;
    }

    private final Pair readAndValidateHeaderMeta(ByteBuffer p0) {
        p0.get();
        if (if-ne(ByteBuffer.get(..), 82)) goto L_88;
        p0.get();
        if (if-ne(ByteBuffer.get(..), 67)) goto L_88;
        p0.get();
        if (if-ne(ByteBuffer.get(..), 1)) goto L_7a;
        p0.get();
        if (if-eqz(ByteBuffer.get(..))) goto L_63;
        CharsKt.checkRadix(16);
        Integer.toString(ByteBuffer.get(..), CharsKt.checkRadix(..));
        Integer.toString(..).getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_63;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("RC Container header flags non-zero (0x");
        new StringBuilder(..).append(Integer.toString(..));
        new StringBuilder(..).append("); ignoring unknown flags.");
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_63:
        p0.position();
        p0.position(Buffer.position(..));
        Integer.valueOf(ByteBuffer.get(..));
        Integer.valueOf(ByteBuffer.get(..));
        new Pair(Integer.valueOf(..), Integer.valueOf(..));
        return new Pair(..);
      L_7a:
        sx2.i(Integer.valueOf(..), "Unsupported version ", ". Expected 1.");
        new RCContainerFormatException(sx2.i(..), db0.g(..), Buffer.position(..), db0.g(..));
        throw new RCContainerFormatException(..);
      L_88:
        new RCContainerFormatException("Invalid magic bytes. Expected ASCII \"RC\".", db0.g(..), Buffer.position(..), db0.g(..));
        throw new RCContainerFormatException(..);
    }

    private final long readUnsignedInt(ByteBuffer p0) {
        p0.getInt();
        return ByteBuffer.getInt(..);
    }

    private final void require(ByteBuffer p0, int p1, Function0 p2) {
        p0.remaining();
        if (if-lt(Buffer.remaining(..), p1)) goto L_7;
        return;
      L_7:
        p2.invoke();
        new RCContainerFormatException(Function0.invoke(..), 0, 2, 0);
        throw new RCContainerFormatException(..);
    }

    private final ByteBuffer sliceBytes(ByteBuffer p0, long p1, String p2) {
        if (if-ltz(this)) goto L_2b;
        p0.remaining();
        if (if-gtz(Buffer.remaining(..))) goto L_2b;
        p0.position();
        p0.duplicate();
        ByteBuffer.duplicate(..).limit(Buffer.position(..));
        ByteBuffer.duplicate(..).slice();
        ByteBuffer.slice(..).asReadOnlyBuffer();
        p0.position(Buffer.position(..));
        ByteBuffer.asReadOnlyBuffer(..).getClass();
        return ByteBuffer.asReadOnlyBuffer(..);
      L_2b:
        p0.remaining();
        new StringBuilder("Declared ");
        new StringBuilder(..).append(p2);
        new StringBuilder(..).append(" size ");
        new StringBuilder(..).append(Buffer.position(..), v5);
        new StringBuilder(..).append(" exceeds remaining ");
        new StringBuilder(..).append(Buffer.remaining(..));
        new StringBuilder(..).append(" bytes.");
        new StringBuilder(..).toString();
        new RCContainerFormatException(StringBuilder.toString(..), 0, 2, 0);
        throw new RCContainerFormatException(..);
    }

    public final RCContainer parse(ByteBuffer p0) {
        p0.getClass();
        p0.slice();
        ByteBuffer.slice(..).asReadOnlyBuffer();
        ByteBuffer.asReadOnlyBuffer(..).order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer.order(..).getClass();
        new RCContainer$Companion$parse$1(ByteBuffer.order(..));
        RCContainer$Companion.require(ByteBuffer.order(..), 8, new RCContainer$Companion$parse$1(..));
        RCContainer$Companion.readAndValidateHeaderMeta(ByteBuffer.order(..));
        d.intValue();
        e.intValue();
        new ArrayList();
      L_37:
        ByteBuffer.order(..).hasRemaining();
        if (if-eqz(Buffer.hasRemaining(..))) goto L_b9;
        new RCContainer$Companion$parse$2(ByteBuffer.order(..));
        RCContainer$Companion.require(ByteBuffer.order(..), 32, new RCContainer$Companion$parse$2(..));
        ByteBuffer.order(..).get(24);
        RCContainer$Companion.readUnsignedInt(ByteBuffer.order(..));
        RCContainer$Companion.readUnsignedInt(ByteBuffer.order(..));
        if (if-eqz(0L)) goto L_a6;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_a6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("RC element reserved bits non-zero (0x");
        CharsKt.checkRadix(16);
        Long.toString(RCContainer$Companion.readUnsignedInt(..), v9, CharsKt.checkRadix(..));
        Long.toString(..).getClass();
        new StringBuilder(..).append(Long.toString(..));
        new StringBuilder(..).append("); ignoring unknown reserved bits.");
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_a6:
        RCContainer$Companion.sliceBytes(ByteBuffer.order(..), RCContainer$Companion.readUnsignedInt(..), v7, "element");
        RCContainer$Companion.alignTo(ByteBuffer.order(..), 8);
        new RCElement(24, RCContainer$Companion.sliceBytes(..), 32);
        new ArrayList(..).add(new RCElement(..));
      L_b9:
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_d5;
        CollectionsKt.N(new ArrayList(..));
        CollectionsKt.N(..).decode();
        CollectionsKt.I(1, new ArrayList(..));
        new RCContainer(Number.intValue(..), Number.intValue(..), RCElement.decode(..), CollectionsKt.I(..), 0);
        return new RCContainer(..);
      L_d5:
        new RCContainerFormatException("Missing config element (element 0).", 0, 2, 0);
        throw new RCContainerFormatException(..);
    }

    public final RCContainer parse(byte[] p0) {
        p0.getClass();
        ByteBuffer.wrap(p0);
        ByteBuffer.wrap(..).asReadOnlyBuffer();
        ByteBuffer.asReadOnlyBuffer(..).getClass();
        RCContainer$Companion.parse(ByteBuffer.asReadOnlyBuffer(..));
        return RCContainer$Companion.parse(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RCContainer$Companion$parse$1
// ============================================================
package com.revenuecat.purchases.common.networking;

final class RCContainer$Companion$parse$1 extends Lambda {
    final ByteBuffer $source;

    public RCContainer$Companion$parse$1(ByteBuffer p0) {
        $source = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        RCContainer$Companion$parse$1.invoke();
        return RCContainer$Companion$parse$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder("Buffer too small for header: need at least 8 bytes, got ");
        $source.remaining();
        new StringBuilder(..).append(Buffer.remaining(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RCContainer$Companion$parse$2
// ============================================================
package com.revenuecat.purchases.common.networking;

final class RCContainer$Companion$parse$2 extends Lambda {
    final ByteBuffer $source;

    public RCContainer$Companion$parse$2(ByteBuffer p0) {
        $source = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        RCContainer$Companion$parse$2.invoke();
        return RCContainer$Companion$parse$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder("Truncated element header: need 32 bytes, got ");
        $source.remaining();
        new StringBuilder(..).append(Buffer.remaining(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RCContentEncoding$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class RCContentEncoding$Companion {
    private RCContentEncoding$Companion() {
        new Object();
        return;
    }

    public RCContentEncoding$Companion(DefaultConstructorMarker p0) {
        new RCContentEncoding$Companion();
        return;
    }

    private final byte[] gunzip(ByteBuffer p0) {
        RCContentEncoding$Companion.toByteArray(p0);
        new ByteArrayInputStream(RCContentEncoding$Companion.toByteArray(..));
        new GZIPInputStream(new ByteArrayInputStream(..));
        ra7.U(new GZIPInputStream(..));
        new GZIPInputStream(..).close();
        return ra7.U(..);
        throw ra7.U(..);
        ra7.n(new GZIPInputStream(..), ra7.U(..));
        throw new ByteArrayInputStream(..);
        new RCContainerFormatException("Failed to gzip-decode element.", ra7.U(..));
        throw new RCContainerFormatException(..);
    }

    private final byte[] toByteArray(ByteBuffer p0) {
        p0.duplicate();
        ByteBuffer.duplicate(..).rewind();
        ByteBuffer.duplicate(..).remaining();
        ByteBuffer.duplicate(..).get(Buffer.remaining(..));
        return Buffer.remaining(..);
    }

    public final byte[] decode(ByteBuffer p0, int p1) {
        p0.getClass();
        RCContentEncoding$Companion.fromId(p1);
        if (if-nez(RCContentEncoding$Companion.fromId(..))) goto L_c;
      L_c:
        -1.ordinal();
      L_14:
        if (if-eq(Enum.ordinal(..), -1)) goto L_31;
        if (if-eq(Enum.ordinal(..), 1)) goto L_2c;
        if (if-eq(Enum.ordinal(..), 2)) goto L_27;
        if (if-eq(Enum.ordinal(..), 3)) goto L_31;
        if (if-eq(Enum.ordinal(..), 4)) goto L_31;
        ra0.d();
        return 0;
      L_27:
        4.gunzip(p0);
        return RCContentEncoding$Companion.gunzip(..);
      L_2c:
        RCContentEncoding$Companion.toByteArray(p0);
        return RCContentEncoding$Companion.toByteArray(..);
      L_31:
        sx2.n("Unsupported content encoding id ", p1, 46);
        new RCContainerFormatException(sx2.n(..), 0, 2, 0);
        throw new RCContainerFormatException(..);
    }

    public final RCContentEncoding fromId(int p0) {
        RCContentEncoding.values();
      L_6:
        if (if-ge(0, v0)) goto L_14;
        RCContentEncoding.getId();
        if (if-ne(RCContentEncoding.getId(..), p0)) goto L_11;
        return v2;
      L_11:
      L_14:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RCElement$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

final class RCElement$Companion {
    private RCElement$Companion() {
        new Object();
        return;
    }

    public RCElement$Companion(DefaultConstructorMarker p0) {
        new RCElement$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RewardVerificationResponse$$serializer
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class RewardVerificationResponse$$serializer {
    public static final RewardVerificationResponse$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new RewardVerificationResponse$$serializer();
        INSTANCE = new RewardVerificationResponse$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.networking.RewardVerificationResponse", new RewardVerificationResponse$$serializer(..), 5);
        PluginGeneratedSerialDescriptor.j("status", 0);
        PluginGeneratedSerialDescriptor.j("reward", 1);
        PluginGeneratedSerialDescriptor.j("more_rewards", 1);
        PluginGeneratedSerialDescriptor.j("failure_reason", 1);
        PluginGeneratedSerialDescriptor.j("message", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private RewardVerificationResponse$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        RewardVerificationResponse.access$get$childSerializers$cp();
        np3.H(xv2.a);
        np3.H(RewardVerificationResponse.access$get$childSerializers$cp(..));
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 5;
    }

    public RewardVerificationResponse deserialize(Decoder p0) {
        p0.getClass();
        RewardVerificationResponse$$serializer.getDescriptor();
        p0.a(RewardVerificationResponse$$serializer.getDescriptor(..));
        RewardVerificationResponse.access$get$childSerializers$cp();
      L_19:
        if (if-eqz(1)) goto L_6e;
        Decoder.a(..).u(RewardVerificationResponse$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_6c;
        if (if-eqz(kp0.u(..))) goto L_65;
        if (if-eq(kp0.u(..), 1)) goto L_59;
        if (if-eq(kp0.u(..), 2)) goto L_4b;
        if (if-eq(kp0.u(..), 3)) goto L_3f;
        if (if-ne(kp0.u(..), 4)) goto L_3b;
        Decoder.a(..).a0(RewardVerificationResponse$$serializer.getDescriptor(..), 4, bw5.a, 0);
      L_3b:
        l61.f(kp0.a0(..));
        return 0;
      L_3f:
        Decoder.a(..).a0(RewardVerificationResponse$$serializer.getDescriptor(..), 4, bw5.a, 0);
      L_4b:
        Decoder.a(..).a0(RewardVerificationResponse$$serializer.getDescriptor(..), 4, kp0.a0(..), 0);
      L_59:
        Decoder.a(..).a0(RewardVerificationResponse$$serializer.getDescriptor(..), 1, xv2.a, 0);
      L_65:
        Decoder.a(..).r(RewardVerificationResponse$$serializer.getDescriptor(..), 0);
      L_6c:
      L_6e:
        Decoder.a(..).b(RewardVerificationResponse$$serializer.getDescriptor(..));
        new RewardVerificationResponse(0, kp0.r(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new RewardVerificationResponse(..);
    }

    public Object deserialize(Decoder p0) {
        RewardVerificationResponse$$serializer.deserialize(p0);
        return RewardVerificationResponse$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return RewardVerificationResponse$$serializer.descriptor;
    }

    public void serialize(Encoder p0, RewardVerificationResponse p1) {
        p0.getClass();
        p1.getClass();
        RewardVerificationResponse$$serializer.getDescriptor();
        p0.a(RewardVerificationResponse$$serializer.getDescriptor(..));
        RewardVerificationResponse.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), RewardVerificationResponse$$serializer.getDescriptor(..));
        Encoder.a(..).b(RewardVerificationResponse$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        RewardVerificationResponse$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.RewardVerificationResponse$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class RewardVerificationResponse$Companion {
    private RewardVerificationResponse$Companion() {
        new Object();
        return;
    }

    public RewardVerificationResponse$Companion(DefaultConstructorMarker p0) {
        new RewardVerificationResponse$Companion();
        return;
    }

    public final KSerializer serializer() {
        return RewardVerificationResponse$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.SourceHealthChecker$CachedResult
// ============================================================
package com.revenuecat.purchases.common.networking;

final class SourceHealthChecker$CachedResult {
    private final boolean isHealthy;
    private final long timestampMs;

    public SourceHealthChecker$CachedResult(long p0, boolean p1) {
        new Object();
        timestampMs = p0;
        isHealthy = p1;
        return;
    }

    public static SourceHealthChecker$CachedResult copy$default(SourceHealthChecker$CachedResult p0, long p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(timestampMs, v2, isHealthy);
        return SourceHealthChecker$CachedResult.copy(..);
    }

    public final long component1() {
        return timestampMs;
    }

    public final boolean component2() {
        return isHealthy;
    }

    public final SourceHealthChecker$CachedResult copy(long p0, boolean p1) {
        new SourceHealthChecker$CachedResult(p0, v2, p1);
        return new SourceHealthChecker$CachedResult(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(v1)) goto L_15;
        return 0;
      L_15:
        if (if-eq(isHealthy, isHealthy)) goto L_1c;
        return 0;
      L_1c:
        return 1;
    }

    public final long getTimestampMs() {
        return timestampMs;
    }

    public int hashCode() {
        Long.hashCode(timestampMs, v1);
        Boolean.hashCode(isHealthy);
        return Boolean.hashCode(..);
    }

    public final boolean isHealthy() {
        return isHealthy;
    }

    public String toString() {
        new StringBuilder("CachedResult(timestampMs=");
        new StringBuilder(..).append(timestampMs, v2);
        new StringBuilder(..).append(", isHealthy=");
        sx2.s(new StringBuilder(..), isHealthy, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.SourceHealthChecker$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

final class SourceHealthChecker$Companion {
    private SourceHealthChecker$Companion() {
        new Object();
        return;
    }

    public SourceHealthChecker$Companion(DefaultConstructorMarker p0) {
        new SourceHealthChecker$Companion();
        return;
    }

    public final IntRange getHEALTHY_RESPONSE_CODES() {
        SourceHealthChecker.access$getHEALTHY_RESPONSE_CODES$cp();
        return SourceHealthChecker.access$getHEALTHY_RESPONSE_CODES$cp(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.SourceHealthChecker$PendingCheck
// ============================================================
package com.revenuecat.purchases.common.networking;

final class SourceHealthChecker$PendingCheck {
    private boolean isHealthy;
    private final CountDownLatch latch;

    public SourceHealthChecker$PendingCheck() {
        new Object();
        new CountDownLatch(1);
        latch = new CountDownLatch(..);
        return;
    }

    public final CountDownLatch getLatch() {
        return latch;
    }

    public final boolean isHealthy() {
        return isHealthy;
    }

    public final void setHealthy(boolean p0) {
        isHealthy = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingPhase$$serializer
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingPhase$$serializer {
    public static final WebBillingPhase$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WebBillingPhase$$serializer();
        INSTANCE = new WebBillingPhase$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.networking.WebBillingPhase", new WebBillingPhase$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("price", 1);
        PluginGeneratedSerialDescriptor.j("period_duration", 1);
        PluginGeneratedSerialDescriptor.j("cycle_count", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WebBillingPhase$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(WebBillingPrice$$serializer.INSTANCE);
        np3.H(bw5.a);
        return 3;
    }

    public WebBillingPhase deserialize(Decoder p0) {
        p0.getClass();
        WebBillingPhase$$serializer.getDescriptor();
        p0.a(WebBillingPhase$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_48;
        Decoder.a(..).u(WebBillingPhase$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_46;
        if (if-eqz(kp0.u(..))) goto L_3a;
        if (if-eq(kp0.u(..), 1)) goto L_2e;
        if (if-ne(kp0.u(..), 2)) goto L_2a;
        Decoder.a(..).n(WebBillingPhase$$serializer.getDescriptor(..), 2);
      L_2a:
        l61.f(kp0.u(..));
        return 0;
      L_2e:
        Decoder.a(..).a0(WebBillingPhase$$serializer.getDescriptor(..), 1, bw5.a, 0);
      L_3a:
        Decoder.a(..).a0(WebBillingPhase$$serializer.getDescriptor(..), 0, WebBillingPrice$$serializer.INSTANCE, 0);
      L_46:
      L_48:
        Decoder.a(..).b(WebBillingPhase$$serializer.getDescriptor(..));
        new WebBillingPhase(0, kp0.a0(..), kp0.a0(..), kp0.n(..), 0);
        return new WebBillingPhase(..);
    }

    public Object deserialize(Decoder p0) {
        WebBillingPhase$$serializer.deserialize(p0);
        return WebBillingPhase$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WebBillingPhase$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WebBillingPhase p1) {
        p0.getClass();
        p1.getClass();
        WebBillingPhase$$serializer.getDescriptor();
        p0.a(WebBillingPhase$$serializer.getDescriptor(..));
        WebBillingPhase.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WebBillingPhase$$serializer.getDescriptor(..));
        Encoder.a(..).b(WebBillingPhase$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WebBillingPhase$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingPhase$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingPhase$Companion {
    private WebBillingPhase$Companion() {
        new Object();
        return;
    }

    public WebBillingPhase$Companion(DefaultConstructorMarker p0) {
        new WebBillingPhase$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WebBillingPhase$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingPrice$$serializer
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingPrice$$serializer {
    public static final WebBillingPrice$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WebBillingPrice$$serializer();
        INSTANCE = new WebBillingPrice$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.networking.WebBillingPrice", new WebBillingPrice$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("amount_micros", 0);
        PluginGeneratedSerialDescriptor.j("currency", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WebBillingPrice$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public WebBillingPrice deserialize(Decoder p0) {
        p0.getClass();
        WebBillingPrice$$serializer.getDescriptor();
        p0.a(WebBillingPrice$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_35;
        Decoder.a(..).u(WebBillingPrice$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_33;
        if (if-eqz(kp0.u(..))) goto L_2c;
        if (if-ne(kp0.u(..), 1)) goto L_28;
        Decoder.a(..).r(WebBillingPrice$$serializer.getDescriptor(..), 1);
      L_28:
        l61.f(kp0.u(..));
        return 0;
      L_2c:
        Decoder.a(..).i(WebBillingPrice$$serializer.getDescriptor(..), 0);
      L_33:
      L_35:
        Decoder.a(..).b(WebBillingPrice$$serializer.getDescriptor(..));
        new WebBillingPrice(0, kp0.i(..), v8, kp0.r(..), 0);
        return new WebBillingPrice(..);
    }

    public Object deserialize(Decoder p0) {
        WebBillingPrice$$serializer.deserialize(p0);
        return WebBillingPrice$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WebBillingPrice$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WebBillingPrice p1) {
        p0.getClass();
        p1.getClass();
        WebBillingPrice$$serializer.getDescriptor();
        p0.a(WebBillingPrice$$serializer.getDescriptor(..));
        WebBillingPrice.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WebBillingPrice$$serializer.getDescriptor(..));
        Encoder.a(..).b(WebBillingPrice$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WebBillingPrice$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingPrice$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingPrice$Companion {
    private WebBillingPrice$Companion() {
        new Object();
        return;
    }

    public WebBillingPrice$Companion(DefaultConstructorMarker p0) {
        new WebBillingPrice$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WebBillingPrice$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingProductResponse$$serializer
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingProductResponse$$serializer {
    public static final WebBillingProductResponse$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WebBillingProductResponse$$serializer();
        INSTANCE = new WebBillingProductResponse$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.networking.WebBillingProductResponse", new WebBillingProductResponse$$serializer(..), 6);
        PluginGeneratedSerialDescriptor.j("identifier", 0);
        PluginGeneratedSerialDescriptor.j("product_type", 0);
        PluginGeneratedSerialDescriptor.j("title", 0);
        PluginGeneratedSerialDescriptor.j("description", 1);
        PluginGeneratedSerialDescriptor.j("default_purchase_option_id", 1);
        PluginGeneratedSerialDescriptor.j("purchase_options", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WebBillingProductResponse$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        WebBillingProductResponse.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 6;
    }

    public WebBillingProductResponse deserialize(Decoder p0) {
        p0.getClass();
        WebBillingProductResponse$$serializer.getDescriptor();
        p0.a(WebBillingProductResponse$$serializer.getDescriptor(..));
        WebBillingProductResponse.access$get$childSerializers$cp();
      L_1a:
        if (if-eqz(1)) goto L_68;
        Decoder.a(..).u(WebBillingProductResponse$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).c0(WebBillingProductResponse$$serializer.getDescriptor(..), 5, v13, 0);
        Decoder.a(..).a0(WebBillingProductResponse$$serializer.getDescriptor(..), 4, bw5.a, 0);
        Decoder.a(..).a0(WebBillingProductResponse$$serializer.getDescriptor(..), 3, bw5.a, 0);
        Decoder.a(..).r(WebBillingProductResponse$$serializer.getDescriptor(..), 2);
        Decoder.a(..).r(WebBillingProductResponse$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(WebBillingProductResponse$$serializer.getDescriptor(..), 0);
      L_68:
        Decoder.a(..).b(WebBillingProductResponse$$serializer.getDescriptor(..));
        new WebBillingProductResponse(0, kp0.r(..), kp0.r(..), kp0.r(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), 0);
        return new WebBillingProductResponse(..);
    }

    public Object deserialize(Decoder p0) {
        WebBillingProductResponse$$serializer.deserialize(p0);
        return WebBillingProductResponse$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WebBillingProductResponse$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WebBillingProductResponse p1) {
        p0.getClass();
        p1.getClass();
        WebBillingProductResponse$$serializer.getDescriptor();
        p0.a(WebBillingProductResponse$$serializer.getDescriptor(..));
        WebBillingProductResponse.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WebBillingProductResponse$$serializer.getDescriptor(..));
        Encoder.a(..).b(WebBillingProductResponse$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WebBillingProductResponse$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingProductResponse$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingProductResponse$Companion {
    private WebBillingProductResponse$Companion() {
        new Object();
        return;
    }

    public WebBillingProductResponse$Companion(DefaultConstructorMarker p0) {
        new WebBillingProductResponse$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WebBillingProductResponse$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingProductsResponse$$serializer
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingProductsResponse$$serializer {
    public static final WebBillingProductsResponse$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WebBillingProductsResponse$$serializer();
        INSTANCE = new WebBillingProductsResponse$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.networking.WebBillingProductsResponse", new WebBillingProductsResponse$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("product_details", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WebBillingProductsResponse$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        WebBillingProductsResponse.access$get$childSerializers$cp();
        return 1;
    }

    public WebBillingProductsResponse deserialize(Decoder p0) {
        p0.getClass();
        WebBillingProductsResponse$$serializer.getDescriptor();
        p0.a(WebBillingProductsResponse$$serializer.getDescriptor(..));
        WebBillingProductsResponse.access$get$childSerializers$cp();
      L_15:
        if (if-eqz(1)) goto L_33;
        Decoder.a(..).u(WebBillingProductsResponse$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_31;
        if (if-nez(kp0.u(..))) goto L_2d;
        Decoder.a(..).c0(WebBillingProductsResponse$$serializer.getDescriptor(..), 0, 0, 0);
      L_2d:
        l61.f(kp0.u(..));
        return 0;
      L_31:
      L_33:
        Decoder.a(..).b(WebBillingProductsResponse$$serializer.getDescriptor(..));
        new WebBillingProductsResponse(1, kp0.c0(..), 0);
        return new WebBillingProductsResponse(..);
    }

    public Object deserialize(Decoder p0) {
        WebBillingProductsResponse$$serializer.deserialize(p0);
        return WebBillingProductsResponse$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WebBillingProductsResponse$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WebBillingProductsResponse p1) {
        p0.getClass();
        p1.getClass();
        WebBillingProductsResponse$$serializer.getDescriptor();
        p0.a(WebBillingProductsResponse$$serializer.getDescriptor(..));
        WebBillingProductsResponse.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WebBillingProductsResponse$$serializer.getDescriptor(..));
        Encoder.a(..).b(WebBillingProductsResponse$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WebBillingProductsResponse$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingProductsResponse$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingProductsResponse$Companion {
    private WebBillingProductsResponse$Companion() {
        new Object();
        return;
    }

    public WebBillingProductsResponse$Companion(DefaultConstructorMarker p0) {
        new WebBillingProductsResponse$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WebBillingProductsResponse$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingPurchaseOption$$serializer
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingPurchaseOption$$serializer {
    public static final WebBillingPurchaseOption$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WebBillingPurchaseOption$$serializer();
        INSTANCE = new WebBillingPurchaseOption$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.networking.WebBillingPurchaseOption", new WebBillingPurchaseOption$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("base_price", 1);
        PluginGeneratedSerialDescriptor.j("base", 1);
        PluginGeneratedSerialDescriptor.j("trial", 1);
        PluginGeneratedSerialDescriptor.j("intro_price", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WebBillingPurchaseOption$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(WebBillingPrice$$serializer.INSTANCE);
        np3.H(WebBillingPhase$$serializer.INSTANCE);
        np3.H(WebBillingPhase$$serializer.INSTANCE);
        np3.H(WebBillingPhase$$serializer.INSTANCE);
        return 4;
    }

    public WebBillingPurchaseOption deserialize(Decoder p0) {
        p0.getClass();
        WebBillingPurchaseOption$$serializer.getDescriptor();
        p0.a(WebBillingPurchaseOption$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_5d;
        Decoder.a(..).u(WebBillingPurchaseOption$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_5b;
        if (if-eqz(kp0.u(..))) goto L_4f;
        if (if-eq(kp0.u(..), 1)) goto L_43;
        if (if-eq(kp0.u(..), 2)) goto L_37;
        if (if-ne(kp0.u(..), 3)) goto L_33;
        Decoder.a(..).a0(WebBillingPurchaseOption$$serializer.getDescriptor(..), 3, WebBillingPhase$$serializer.INSTANCE, 0);
      L_33:
        l61.f(kp0.a0(..));
        return 0;
      L_37:
        Decoder.a(..).a0(WebBillingPurchaseOption$$serializer.getDescriptor(..), 3, WebBillingPhase$$serializer.INSTANCE, 0);
      L_43:
        Decoder.a(..).a0(WebBillingPurchaseOption$$serializer.getDescriptor(..), 1, WebBillingPhase$$serializer.INSTANCE, 0);
      L_4f:
        Decoder.a(..).a0(WebBillingPurchaseOption$$serializer.getDescriptor(..), 0, WebBillingPrice$$serializer.INSTANCE, 0);
      L_5b:
      L_5d:
        Decoder.a(..).b(WebBillingPurchaseOption$$serializer.getDescriptor(..));
        new WebBillingPurchaseOption(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new WebBillingPurchaseOption(..);
    }

    public Object deserialize(Decoder p0) {
        WebBillingPurchaseOption$$serializer.deserialize(p0);
        return WebBillingPurchaseOption$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WebBillingPurchaseOption$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WebBillingPurchaseOption p1) {
        p0.getClass();
        p1.getClass();
        WebBillingPurchaseOption$$serializer.getDescriptor();
        p0.a(WebBillingPurchaseOption$$serializer.getDescriptor(..));
        WebBillingPurchaseOption.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WebBillingPurchaseOption$$serializer.getDescriptor(..));
        Encoder.a(..).b(WebBillingPurchaseOption$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WebBillingPurchaseOption$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.networking.WebBillingPurchaseOption$Companion
// ============================================================
package com.revenuecat.purchases.common.networking;

public final class WebBillingPurchaseOption$Companion {
    private WebBillingPurchaseOption$Companion() {
        new Object();
        return;
    }

    public WebBillingPurchaseOption$Companion(DefaultConstructorMarker p0) {
        new WebBillingPurchaseOption$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WebBillingPurchaseOption$$serializer.INSTANCE;
    }

}

