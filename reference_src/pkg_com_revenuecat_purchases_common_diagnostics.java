// Package bundle: com.revenuecat.purchases.common.diagnostics (22 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

public final class DiagnosticsEntry {
    public static final String APP_SESSION_ID_KEY = "app_session_id";
    private static final DiagnosticsEntry$Companion Companion = null;
    public static final String ID_KEY = "id";
    public static final String NAME_KEY = "name";
    public static final String PROPERTIES_KEY = "properties";
    public static final String TIMESTAMP_KEY = "timestamp";
    public static final int VERSION = 1;
    public static final String VERSION_KEY = "version";
    private final UUID appSessionID;
    private final DateProvider dateProvider;
    private final Date dateTime;
    private final UUID id;
    private final DiagnosticsEntryName name;
    private final Map properties;

    static <clinit>() {
        new DiagnosticsEntry$Companion(0);
        Companion = new DiagnosticsEntry$Companion(..);
        return;
    }

    public DiagnosticsEntry(UUID p0, DiagnosticsEntryName p1, Map p2, UUID p3, DateProvider p4, Date p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        id = p0;
        name = p1;
        properties = p2;
        appSessionID = p3;
        dateProvider = p4;
        dateTime = p5;
        return;
    }

    public DiagnosticsEntry(UUID p0, DiagnosticsEntryName p1, Map p2, UUID p3, DateProvider p4, Date p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_b;
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
      L_b:
        if (if-eqz(p7)) goto L_14;
        new DefaultDateProvider();
      L_14:
        if (if-eqz(p6)) goto L_1c;
        new DefaultDateProvider(..).getNow();
      L_1c:
        new DiagnosticsEntry(UUID.randomUUID(..), p1, p2, p3, new DefaultDateProvider(..), DateProvider.getNow(..));
        return;
    }

    public static DiagnosticsEntry copy$default(DiagnosticsEntry p0, UUID p1, DiagnosticsEntryName p2, Map p3, UUID p4, DateProvider p5, Date p6, int p7, Object p8) {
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
        p0.copy(id, name, properties, appSessionID, dateProvider, dateTime);
        return DiagnosticsEntry.copy(..);
    }

    private final JSONObject toJSONObject() {
        new JSONObject();
        new JSONObject(..).put("id", id);
        new JSONObject(..).put("version", 1);
        name.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        new JSONObject(..).put("name", String.toLowerCase(..));
        new JSONObject(properties);
        new JSONObject(..).put("properties", new JSONObject(..));
        new JSONObject(..).put("app_session_id", appSessionID);
        Iso8601Utils.format(dateTime);
        new JSONObject(..).put("timestamp", Iso8601Utils.format(..));
        return new JSONObject(..);
    }

    public final UUID component1() {
        return id;
    }

    public final DiagnosticsEntryName component2() {
        return name;
    }

    public final Map component3() {
        return properties;
    }

    public final UUID component4() {
        return appSessionID;
    }

    public final DateProvider component5() {
        return dateProvider;
    }

    public final Date component6() {
        return dateTime;
    }

    public final DiagnosticsEntry copy(UUID p0, DiagnosticsEntryName p1, Map p2, UUID p3, DateProvider p4, Date p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new DiagnosticsEntry(p0, p1, p2, p3, p4, p5);
        return new DiagnosticsEntry(..);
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
        if (if-eq(name, name)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(properties, properties);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(appSessionID, appSessionID);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(dateProvider, dateProvider);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(dateTime, dateTime);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        return 1;
    }

    public final UUID getAppSessionID() {
        return appSessionID;
    }

    public final DateProvider getDateProvider() {
        return dateProvider;
    }

    public final Date getDateTime() {
        return dateTime;
    }

    public final UUID getId() {
        return id;
    }

    public final DiagnosticsEntryName getName() {
        return name;
    }

    public final Map getProperties() {
        return properties;
    }

    public int hashCode() {
        id.hashCode();
        name.hashCode();
        xp5.h(properties, Object.hashCode(..), 31);
        db0.b(appSessionID, xp5.h(..), 31);
        dateProvider.hashCode();
        dateTime.hashCode();
        return Date.hashCode(..);
    }

    public String toString() {
        DiagnosticsEntry.toJSONObject();
        DiagnosticsEntry.toJSONObject(..).toString();
        JSONObject.toString(..).getClass();
        return JSONObject.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsEntryName
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

public final class DiagnosticsEntryName extends Enum {
    private static final DiagnosticsEntryName[] $VALUES;
    public static final DiagnosticsEntryName AMAZON_PURCHASE_ATTEMPT;
    public static final DiagnosticsEntryName AMAZON_QUERY_PRODUCT_DETAILS_REQUEST;
    public static final DiagnosticsEntryName AMAZON_QUERY_PURCHASES_REQUEST;
    public static final DiagnosticsEntryName CLEARING_DIAGNOSTICS_AFTER_FAILED_SYNC;
    public static final DiagnosticsEntryName CUSTOMER_INFO_VERIFICATION_RESULT;
    public static final DiagnosticsEntryName ENTERED_OFFLINE_ENTITLEMENTS_MODE;
    public static final DiagnosticsEntryName ERROR_ENTERING_OFFLINE_ENTITLEMENTS_MODE;
    public static final DiagnosticsEntryName GET_CUSTOMER_INFO_RESULT;
    public static final DiagnosticsEntryName GET_CUSTOMER_INFO_STARTED;
    public static final DiagnosticsEntryName GET_OFFERINGS_RESULT;
    public static final DiagnosticsEntryName GET_OFFERINGS_STARTED;
    public static final DiagnosticsEntryName GET_PRODUCTS_RESULT;
    public static final DiagnosticsEntryName GET_PRODUCTS_STARTED;
    public static final DiagnosticsEntryName GOOGLE_BILLING_SERVICE_DISCONNECTED;
    public static final DiagnosticsEntryName GOOGLE_BILLING_SETUP_FINISHED;
    public static final DiagnosticsEntryName GOOGLE_BILLING_START_CONNECTION;
    public static final DiagnosticsEntryName GOOGLE_PURCHASES_UPDATE_RECEIVED;
    public static final DiagnosticsEntryName GOOGLE_PURCHASE_STARTED;
    public static final DiagnosticsEntryName GOOGLE_QUERY_PRODUCT_DETAILS_REQUEST;
    public static final DiagnosticsEntryName GOOGLE_QUERY_PURCHASES_REQUEST;
    public static final DiagnosticsEntryName GOOGLE_QUERY_PURCHASE_HISTORY_REQUEST;
    public static final DiagnosticsEntryName HTTP_REQUEST_PERFORMED;
    public static final DiagnosticsEntryName MAX_DIAGNOSTICS_SYNC_RETRIES_REACHED;
    public static final DiagnosticsEntryName MAX_EVENTS_STORED_LIMIT_REACHED;
    public static final DiagnosticsEntryName PRODUCT_DETAILS_NOT_SUPPORTED;
    public static final DiagnosticsEntryName PURCHASE_RESULT;
    public static final DiagnosticsEntryName PURCHASE_STARTED;
    public static final DiagnosticsEntryName RESTORE_PURCHASES_RESULT;
    public static final DiagnosticsEntryName RESTORE_PURCHASES_STARTED;
    public static final DiagnosticsEntryName SYNC_PURCHASES_RESULT;
    public static final DiagnosticsEntryName SYNC_PURCHASES_STARTED;

    private static final DiagnosticsEntryName[] $values() {
        return v0;
    }

    static <clinit>() {
        new DiagnosticsEntryName("HTTP_REQUEST_PERFORMED", 0);
        HTTP_REQUEST_PERFORMED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("MAX_EVENTS_STORED_LIMIT_REACHED", 1);
        MAX_EVENTS_STORED_LIMIT_REACHED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("MAX_DIAGNOSTICS_SYNC_RETRIES_REACHED", 2);
        MAX_DIAGNOSTICS_SYNC_RETRIES_REACHED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("CLEARING_DIAGNOSTICS_AFTER_FAILED_SYNC", 3);
        CLEARING_DIAGNOSTICS_AFTER_FAILED_SYNC = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GOOGLE_QUERY_PRODUCT_DETAILS_REQUEST", 4);
        GOOGLE_QUERY_PRODUCT_DETAILS_REQUEST = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GOOGLE_QUERY_PURCHASES_REQUEST", 5);
        GOOGLE_QUERY_PURCHASES_REQUEST = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GOOGLE_QUERY_PURCHASE_HISTORY_REQUEST", 6);
        GOOGLE_QUERY_PURCHASE_HISTORY_REQUEST = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GOOGLE_BILLING_START_CONNECTION", 7);
        GOOGLE_BILLING_START_CONNECTION = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GOOGLE_BILLING_SETUP_FINISHED", 8);
        GOOGLE_BILLING_SETUP_FINISHED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GOOGLE_BILLING_SERVICE_DISCONNECTED", 9);
        GOOGLE_BILLING_SERVICE_DISCONNECTED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("PRODUCT_DETAILS_NOT_SUPPORTED", 10);
        PRODUCT_DETAILS_NOT_SUPPORTED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("CUSTOMER_INFO_VERIFICATION_RESULT", 11);
        CUSTOMER_INFO_VERIFICATION_RESULT = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("AMAZON_QUERY_PRODUCT_DETAILS_REQUEST", 12);
        AMAZON_QUERY_PRODUCT_DETAILS_REQUEST = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("AMAZON_QUERY_PURCHASES_REQUEST", 13);
        AMAZON_QUERY_PURCHASES_REQUEST = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("AMAZON_PURCHASE_ATTEMPT", 14);
        AMAZON_PURCHASE_ATTEMPT = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("ENTERED_OFFLINE_ENTITLEMENTS_MODE", 15);
        ENTERED_OFFLINE_ENTITLEMENTS_MODE = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("ERROR_ENTERING_OFFLINE_ENTITLEMENTS_MODE", 16);
        ERROR_ENTERING_OFFLINE_ENTITLEMENTS_MODE = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GOOGLE_PURCHASE_STARTED", 17);
        GOOGLE_PURCHASE_STARTED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GOOGLE_PURCHASES_UPDATE_RECEIVED", 18);
        GOOGLE_PURCHASES_UPDATE_RECEIVED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GET_OFFERINGS_STARTED", 19);
        GET_OFFERINGS_STARTED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GET_OFFERINGS_RESULT", 20);
        GET_OFFERINGS_RESULT = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GET_PRODUCTS_STARTED", 21);
        GET_PRODUCTS_STARTED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GET_PRODUCTS_RESULT", 22);
        GET_PRODUCTS_RESULT = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("PURCHASE_STARTED", 23);
        PURCHASE_STARTED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("PURCHASE_RESULT", 24);
        PURCHASE_RESULT = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("SYNC_PURCHASES_STARTED", 25);
        SYNC_PURCHASES_STARTED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("SYNC_PURCHASES_RESULT", 26);
        SYNC_PURCHASES_RESULT = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("RESTORE_PURCHASES_STARTED", 27);
        RESTORE_PURCHASES_STARTED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("RESTORE_PURCHASES_RESULT", 28);
        RESTORE_PURCHASES_RESULT = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GET_CUSTOMER_INFO_STARTED", 29);
        GET_CUSTOMER_INFO_STARTED = new DiagnosticsEntryName(..);
        new DiagnosticsEntryName("GET_CUSTOMER_INFO_RESULT", 30);
        GET_CUSTOMER_INFO_RESULT = new DiagnosticsEntryName(..);
        DiagnosticsEntryName.$values();
        $VALUES = DiagnosticsEntryName.$values(..);
        return;
    }

    private DiagnosticsEntryName(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static DiagnosticsEntryName valueOf(String p0) {
        Enum.valueOf(DiagnosticsEntryName.class, p0);
        return Enum.valueOf(..);
    }

    public static DiagnosticsEntryName[] values() {
        DiagnosticsEntryName.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsEventTrackerListener
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

public abstract class DiagnosticsEventTrackerListener {
    public abstract void onEventTracked() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsFileHelper
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

public final class DiagnosticsFileHelper extends EventsFileHelper {
    public static final DiagnosticsFileHelper$Companion Companion = null;
    public static final int DIAGNOSTICS_FILE_LIMIT_IN_KB = 500;
    public static final String DIAGNOSTICS_FILE_PATH = "RevenueCat/diagnostics/diagnostic_entries.jsonl";
    public static final int DIAGNOSTICS_FILE_SYNC_LIMIT_IN_KB = 200;
    private final FileHelper fileHelper;

    static <clinit>() {
        new DiagnosticsFileHelper$Companion(0);
        Companion = new DiagnosticsFileHelper$Companion(..);
        return;
    }

    public DiagnosticsFileHelper(FileHelper p0) {
        p0.getClass();
        new EventsFileHelper(p0, "RevenueCat/diagnostics/diagnostic_entries.jsonl", 0, 0, 8, 0);
        fileHelper = p0;
        return;
    }

    private final double diagnosticsFileSize() {
        fileHelper.fileSizeInKB("RevenueCat/diagnostics/diagnostic_entries.jsonl");
        return FileHelper.fileSizeInKB(..);
    }

    public final boolean isDiagnosticsFileBigEnoughToSync() {
        DiagnosticsFileHelper.diagnosticsFileSize();
        if (if-lez(DiagnosticsFileHelper.diagnosticsFileSize(..))) goto L_d;
      L_d:
      L_e:
        return 0;
        throw 0;
    }

    public final boolean isDiagnosticsFileTooBig() {
        DiagnosticsFileHelper.diagnosticsFileSize();
        if (if-lez(DiagnosticsFileHelper.diagnosticsFileSize(..))) goto L_10;
      L_10:
      L_11:
        return 0;
        throw 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsHelper
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

public final class DiagnosticsHelper {
    public static final String CONSECUTIVE_FAILURES_COUNT_KEY = "consecutive_failures_count";
    public static final DiagnosticsHelper$Companion Companion;
    private final DiagnosticsFileHelper diagnosticsFileHelper;
    private final y63 sharedPreferences;

    static <clinit>() {
        new DiagnosticsHelper$Companion(0);
        Companion = new DiagnosticsHelper$Companion(..);
        return;
    }

    public DiagnosticsHelper(Context p0, DiagnosticsFileHelper p1, y63 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        diagnosticsFileHelper = p1;
        sharedPreferences = p2;
        return;
    }

    public DiagnosticsHelper(Context p0, DiagnosticsFileHelper p1, y63 p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_d;
        new DiagnosticsHelper$1(p0);
        a.b(new DiagnosticsHelper$1(..));
      L_d:
        new DiagnosticsHelper(p0, p1, a.b(..));
        return;
    }

    public final void clearConsecutiveNumberOfErrors() {
        sharedPreferences.getValue();
        y63.getValue(..).edit();
        SharedPreferences.edit(..).remove("consecutive_failures_count");
        SharedPreferences$Editor.remove(..).apply();
        return;
    }

    public final int increaseConsecutiveNumberOfErrors() {
        sharedPreferences.getValue();
        y63.getValue(..).getInt("consecutive_failures_count", 0);
        sharedPreferences.getValue();
        y63.getValue(..).edit();
        SharedPreferences.edit(..).putInt("consecutive_failures_count", SharedPreferences.getInt(..));
        SharedPreferences$Editor.putInt(..).apply();
        return SharedPreferences.getInt(..);
    }

    public final void resetDiagnosticsStatus() {
        DiagnosticsHelper.clearConsecutiveNumberOfErrors();
        diagnosticsFileHelper.deleteFile();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsSynchronizer
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

public final class DiagnosticsSynchronizer {
    public static final DiagnosticsSynchronizer$Companion Companion = null;
    public static final int MAX_EVENTS_TO_SYNC_PER_REQUEST = 200;
    public static final int MAX_NUMBER_POST_RETRIES = 3;
    private final Backend backend;
    private final Dispatcher diagnosticsDispatcher;
    private final DiagnosticsFileHelper diagnosticsFileHelper;
    private final DiagnosticsHelper diagnosticsHelper;
    private final DiagnosticsTracker diagnosticsTracker;
    private final AtomicBoolean isSyncing;

    static <clinit>() {
        new DiagnosticsSynchronizer$Companion(0);
        Companion = new DiagnosticsSynchronizer$Companion(..);
        return;
    }

    public DiagnosticsSynchronizer(DiagnosticsHelper p0, DiagnosticsFileHelper p1, DiagnosticsTracker p2, Backend p3, Dispatcher p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Object();
        diagnosticsHelper = p0;
        diagnosticsFileHelper = p1;
        diagnosticsTracker = p2;
        backend = p3;
        diagnosticsDispatcher = p4;
        new AtomicBoolean(0);
        isSyncing = new AtomicBoolean(..);
        return;
    }

    public static void a(Function0 p0) {
        DiagnosticsSynchronizer.enqueue$lambda$0(p0);
        return;
    }

    public static final Backend access$getBackend$p(DiagnosticsSynchronizer p0) {
        return backend;
    }

    public static final DiagnosticsFileHelper access$getDiagnosticsFileHelper$p(DiagnosticsSynchronizer p0) {
        return diagnosticsFileHelper;
    }

    public static final DiagnosticsHelper access$getDiagnosticsHelper$p(DiagnosticsSynchronizer p0) {
        return diagnosticsHelper;
    }

    public static final DiagnosticsTracker access$getDiagnosticsTracker$p(DiagnosticsSynchronizer p0) {
        return diagnosticsTracker;
    }

    public static final List access$getEventsToSync(DiagnosticsSynchronizer p0) {
        p0.getEventsToSync();
        return DiagnosticsSynchronizer.getEventsToSync(..);
    }

    private final void enqueue(Function0 p0) {
        new c9(8);
        e = p0;
        VarHandle.storeStoreFence();
        Dispatcher.enqueue$default(diagnosticsDispatcher, new c9(..), 0, 2, 0);
        return;
    }

    private static final void enqueue$lambda$0(Function0 p0) {
        p0.invoke();
        return;
    }

    private final List getEventsToSync() {
        new Object();
        d = EmptyList.d;
        new DiagnosticsSynchronizer$getEventsToSync$1(new Object(..));
        diagnosticsFileHelper.readFileAsJson(new DiagnosticsSynchronizer$getEventsToSync$1(..));
        return d;
    }

    private final void syncDiagnosticsFileIfBigEnough() {
        new DiagnosticsSynchronizer$syncDiagnosticsFileIfBigEnough$1(this);
        DiagnosticsSynchronizer.enqueue(new DiagnosticsSynchronizer$syncDiagnosticsFileIfBigEnough$1(..));
        return;
    }

    public final AtomicBoolean isSyncing() {
        return isSyncing;
    }

    public void onEventTracked() {
        DiagnosticsSynchronizer.syncDiagnosticsFileIfBigEnough();
        return;
    }

    public final void syncDiagnosticsFileIfNeeded() {
        new DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1(this);
        DiagnosticsSynchronizer.enqueue(new DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

public final class DiagnosticsTracker {
    public static final String BACKEND_ERROR_CODE_KEY = "backend_error_code";
    public static final String BILLING_DEBUG_MESSAGE = "billing_debug_message";
    public static final String BILLING_RESPONSE_CODE = "billing_response_code";
    public static final String CACHE_STATUS_KEY = "cache_status";
    public static final String CONNECTION_ERROR_REASON_KEY = "connection_error_reason";
    private static final DiagnosticsTracker$Companion Companion = null;
    public static final String ENDPOINT_NAME_KEY = "endpoint_name";
    public static final String ERROR_CODE_KEY = "error_code";
    public static final String ERROR_MESSAGE_KEY = "error_message";
    public static final String ETAG_HIT_KEY = "etag_hit";
    public static final String FETCH_POLICY_KEY = "fetch_policy";
    public static final String FOUND_PRODUCT_IDS_KEY = "found_product_ids";
    public static final String HAD_UNSYNCED_PURCHASES_BEFORE_KEY = "had_unsynced_purchases_before";
    public static final String HAS_INTRO_PRICE_KEY = "has_intro_price";
    public static final String HAS_INTRO_TRIAL_KEY = "has_intro_trial";
    public static final String HOST_KEY = "host";
    public static final String IS_RETRY = "is_retry";
    public static final String NOT_FOUND_PRODUCT_IDS_KEY = "not_found_product_ids";
    public static final String OLD_PRODUCT_ID_KEY = "old_product_id";
    public static final String PENDING_REQUEST_COUNT = "pending_request_count";
    public static final String PRODUCT_IDS_KEY = "product_ids";
    public static final String PRODUCT_ID_KEY = "product_id";
    public static final String PRODUCT_TYPE_KEY = "product_type";
    public static final String PRODUCT_TYPE_QUERIED_KEY = "product_type_queried";
    public static final String PURCHASE_STATUSES_KEY = "purchase_statuses";
    public static final String REQUESTED_PRODUCT_IDS_KEY = "requested_product_ids";
    public static final String REQUEST_STATUS_KEY = "request_status";
    public static final String RESPONSE_CODE_KEY = "response_code";
    public static final String RESPONSE_TIME_MILLIS_KEY = "response_time_millis";
    public static final String SUCCESSFUL_KEY = "successful";
    public static final String VERIFICATION_RESULT_KEY = "verification_result";
    private final AppConfig appConfig;
    private final UUID appSessionID;
    private final Map commonProperties;
    private final Dispatcher diagnosticsDispatcher;
    private final DiagnosticsFileHelper diagnosticsFileHelper;
    private final DiagnosticsHelper diagnosticsHelper;
    private DiagnosticsEventTrackerListener listener;

    static <clinit>() {
        new DiagnosticsTracker$Companion(0);
        Companion = new DiagnosticsTracker$Companion(..);
        return;
    }

    public DiagnosticsTracker(AppConfig p0, DiagnosticsFileHelper p1, DiagnosticsHelper p2, Dispatcher p3, UUID p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Object();
        appConfig = p0;
        diagnosticsFileHelper = p1;
        diagnosticsHelper = p2;
        diagnosticsDispatcher = p3;
        appSessionID = p4;
        p0.getStore();
        if (if-ne(AppConfig.getStore(..), Store.PLAY_STORE)) goto L_47;
        p0.getPlayStoreVersionName();
        new Pair("play_store_version", AppConfig.getPlayStoreVersionName(..));
        p0.getPlayServicesVersionName();
        new Pair("play_services_version", AppConfig.getPlayServicesVersionName(..));
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
      L_47:
        c.c();
      L_4b:
        commonProperties = c.c(..);
        return;
    }

    public DiagnosticsTracker(AppConfig p0, DiagnosticsFileHelper p1, DiagnosticsHelper p2, Dispatcher p3, UUID p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p5)) goto L_a;
        EventsManager.Companion.getAppSessionID$purchases_defaultsRelease();
      L_a:
        new DiagnosticsTracker(p0, p1, p2, p3, EventsManager$Companion.getAppSessionID$purchases_defaultsRelease(..));
        return;
    }

    public static void a(Function0 p0) {
        DiagnosticsTracker.enqueue$lambda$2(p0);
        return;
    }

    public static final DiagnosticsFileHelper access$getDiagnosticsFileHelper$p(DiagnosticsTracker p0) {
        return diagnosticsFileHelper;
    }

    public static final DiagnosticsHelper access$getDiagnosticsHelper$p(DiagnosticsTracker p0) {
        return diagnosticsHelper;
    }

    private final void checkAndClearDiagnosticsFileIfTooBig(Function0 p0) {
        new DiagnosticsTracker$checkAndClearDiagnosticsFileIfTooBig$1(this, p0);
        DiagnosticsTracker.enqueue(new DiagnosticsTracker$checkAndClearDiagnosticsFileIfTooBig$1(..));
        return;
    }

    private final void enqueue(Function0 p0) {
        new c9(9);
        e = p0;
        VarHandle.storeStoreFence();
        Dispatcher.enqueue$default(diagnosticsDispatcher, new c9(..), 0, 2, 0);
        return;
    }

    private static final void enqueue$lambda$2(Function0 p0) {
        p0.invoke();
        return;
    }

    private final void trackEvent(DiagnosticsEntryName p0, Map p1) {
        c.j(commonProperties, p1);
        new DiagnosticsEntry(0, p0, c.j(..), appSessionID, 0, 0, 49, 0);
        DiagnosticsTracker.trackEvent(new DiagnosticsEntry(..));
        return;
    }

    public static void trackMaxEventsStoredLimitReached$default(DiagnosticsTracker p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.trackMaxEventsStoredLimitReached(1);
        return;
    }

    public final DiagnosticsEventTrackerListener getListener() {
        return listener;
    }

    public final void setListener(DiagnosticsEventTrackerListener p0) {
        listener = p0;
        return;
    }

    public final void trackAmazonPurchaseAttempt-9VgGkz4(String p0, String p1, Integer p2, String p3, long p4) {
        p0.getClass();
        new Pair("product_id", p0);
        new Pair("request_status", p1);
        new Pair("error_code", p2);
        new Pair("error_message", p3);
        xh1.e(p4, v9);
        Long.valueOf(xh1.e(..), p4);
        new Pair("response_time_millis", Long.valueOf(..));
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.AMAZON_PURCHASE_ATTEMPT, MapExtensionsKt.filterNotNullValues(..));
        return;
    }

    public final void trackAmazonQueryProductDetailsRequest-KLykuaI(long p0, boolean p1, Set p2) {
        p2.getClass();
        Boolean.valueOf(p1);
        new Pair("successful", Boolean.valueOf(..));
        xh1.e(p0, v5);
        Long.valueOf(xh1.e(..), v5);
        new Pair("response_time_millis", Long.valueOf(..));
        new Pair("requested_product_ids", p2);
        c.f(Pair.<init>(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.AMAZON_QUERY_PRODUCT_DETAILS_REQUEST, c.f(..));
        return;
    }

    public final void trackAmazonQueryPurchasesRequest-KLykuaI(long p0, boolean p1, List p2) {
        Boolean.valueOf(p1);
        new Pair("successful", Boolean.valueOf(..));
        xh1.e(p0, v5);
        Long.valueOf(xh1.e(..), v5);
        new Pair("response_time_millis", Long.valueOf(..));
        new Pair("found_product_ids", p2);
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.AMAZON_QUERY_PURCHASES_REQUEST, MapExtensionsKt.filterNotNullValues(..));
        return;
    }

    public final void trackClearingDiagnosticsAfterFailedSync() {
        c.c();
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.CLEARING_DIAGNOSTICS_AFTER_FAILED_SYNC, c.c(..));
        return;
    }

    public final void trackCustomerInfoVerificationResultIfNeeded(CustomerInfo p0) {
        p0.getClass();
        p0.getEntitlements();
        CustomerInfo.getEntitlements(..).getVerification();
        if (if-ne(EntitlementInfos.getVerification(..), VerificationResult.NOT_REQUESTED)) goto L_10;
        return;
      L_10:
        EntitlementInfos.getVerification(..).name();
        xp5.q("verification_result", Enum.name(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.CUSTOMER_INFO_VERIFICATION_RESULT, xp5.q(..));
        return;
    }

    public final void trackEnteredOfflineEntitlementsMode() {
        c.c();
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.ENTERED_OFFLINE_ENTITLEMENTS_MODE, c.c(..));
        return;
    }

    public final void trackErrorEnteringOfflineEntitlementsMode(PurchasesError p0) {
        p0.getClass();
        p0.getCode();
        if (if-ne(PurchasesError.getCode(..), PurchasesErrorCode.UnsupportedError)) goto L_1a;
        p0.getUnderlyingErrorMessage();
        Intrinsics.c(PurchasesError.getUnderlyingErrorMessage(..), "Offline entitlements are not supported for one time purchases. Found one time purchases. See for more info: https://rev.cat/offline-entitlements");
        if (if-eqz(Intrinsics.c(..))) goto L_1a;
      L_1a:
        p0.getCode();
        if (if-ne(PurchasesError.getCode(..), PurchasesErrorCode.CustomerInfoError)) goto L_31;
        p0.getUnderlyingErrorMessage();
        Intrinsics.c(PurchasesError.getUnderlyingErrorMessage(..), "Product entitlement mapping is required for offline entitlements. Skipping offline customer info calculation.");
        if (if-eqz(Intrinsics.c(..))) goto L_31;
      L_31:
      L_33:
        new Pair("offline_entitlement_error_reason", "unknown");
        new StringBuilder();
        p0.getMessage();
        new StringBuilder(..).append(PurchasesError.getMessage(..));
        new StringBuilder(..).append(" Underlying error: ");
        p0.getUnderlyingErrorMessage();
        new StringBuilder(..).append(PurchasesError.getUnderlyingErrorMessage(..));
        new StringBuilder(..).toString();
        new Pair("error_message", StringBuilder.toString(..));
        c.f(Pair.<init>(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.ERROR_ENTERING_OFFLINE_ENTITLEMENTS_MODE, c.f(..));
        return;
    }

    public final void trackEvent(DiagnosticsEntry p0) {
        p0.getClass();
        new DiagnosticsTracker$trackEvent$1(this, p0);
        DiagnosticsTracker.checkAndClearDiagnosticsFileIfTooBig(new DiagnosticsTracker$trackEvent$1(..));
        return;
    }

    public final void trackEventInCurrentThread$purchases_defaultsRelease(DiagnosticsEntry p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_31;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Tracking diagnostics entry: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_31:
        diagnosticsFileHelper.appendEvent(p0);
        if (if-eqz(listener)) goto L_6b;
        listener.onEventTracked();
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_6b;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Error tracking diagnostics entry: ");
        new StringBuilder(..).append(listener);
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_6b:
        return;
    }

    public final void trackGetCustomerInfoResult-17CK4j0(CacheFetchPolicy p0, VerificationResult p1, Boolean p2, String p3, Integer p4, long p5) {
        p0.getClass();
        p0.name();
        new Pair("fetch_policy", Enum.name(..));
        if (if-eqz(p1)) goto L_19;
        p1.name();
      L_17:
      L_19:
      L_1b:
        new Pair("verification_result", 0);
        new Pair("had_unsynced_purchases_before", p2);
        new Pair("error_message", p3);
        new Pair("error_code", p4);
        xh1.e(p5, v3);
        Long.valueOf(xh1.e(..), p5);
        new Pair("response_time_millis", Long.valueOf(..));
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GET_CUSTOMER_INFO_RESULT, MapExtensionsKt.filterNotNullValues(..));
        return;
    }

    public final void trackGetCustomerInfoStarted() {
        c.c();
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GET_CUSTOMER_INFO_STARTED, c.c(..));
        return;
    }

    public final void trackGetOfferingsResult-B8UsjHI(Set p0, Set p1, String p2, Integer p3, String p4, DiagnosticsTracker$CacheStatus p5, long p6) {
        p5.getClass();
        new Pair("requested_product_ids", p0);
        new Pair("not_found_product_ids", p1);
        new Pair("error_message", p2);
        new Pair("error_code", p3);
        new Pair("verification_result", p4);
        p5.name();
        new Pair("cache_status", Enum.name(..));
        xh1.e(p6, v11);
        Long.valueOf(xh1.e(..), v11);
        new Pair("response_time_millis", Long.valueOf(..));
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GET_OFFERINGS_RESULT, MapExtensionsKt.filterNotNullValues(..));
        return;
    }

    public final void trackGetOfferingsStarted() {
        c.c();
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GET_OFFERINGS_STARTED, c.c(..));
        return;
    }

    public final void trackGetProductsResult-9VgGkz4(Set p0, Set p1, String p2, Integer p3, long p4) {
        p0.getClass();
        p1.getClass();
        new Pair("requested_product_ids", p0);
        new Pair("not_found_product_ids", p1);
        new Pair("error_message", p2);
        new Pair("error_code", p3);
        xh1.e(p4, v9);
        Long.valueOf(xh1.e(..), p4);
        new Pair("response_time_millis", Long.valueOf(..));
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GET_PRODUCTS_RESULT, MapExtensionsKt.filterNotNullValues(..));
        return;
    }

    public final void trackGetProductsStarted(Set p0) {
        p0.getClass();
        new Pair("requested_product_ids", p0);
        um3.b(new Pair(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GET_PRODUCTS_STARTED, um3.b(..));
        return;
    }

    public final void trackGoogleBillingServiceDisconnected() {
        c.c();
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GOOGLE_BILLING_SERVICE_DISCONNECTED, c.c(..));
        return;
    }

    public final void trackGoogleBillingSetupFinished(int p0, String p1, int p2) {
        p1.getClass();
        Integer.valueOf(p0);
        new Pair("billing_response_code", Integer.valueOf(..));
        new Pair("billing_debug_message", p1);
        Integer.valueOf(p2);
        new Pair("pending_request_count", Integer.valueOf(..));
        c.f(Pair.<init>(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GOOGLE_BILLING_SETUP_FINISHED, c.f(..));
        return;
    }

    public final void trackGoogleBillingStartConnection() {
        c.c();
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GOOGLE_BILLING_START_CONNECTION, c.c(..));
        return;
    }

    public final void trackGooglePurchaseStarted(String p0, String p1, Boolean p2, Boolean p3) {
        p0.getClass();
        new Pair("product_id", p0);
        new Pair("old_product_id", p1);
        new Pair("has_intro_trial", p2);
        new Pair("has_intro_price", p3);
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GOOGLE_PURCHASE_STARTED, MapExtensionsKt.filterNotNullValues(..));
        return;
    }

    public final void trackGooglePurchaseUpdateReceived(List p0, List p1, int p2, String p3) {
        p3.getClass();
        new Pair("product_ids", p0);
        new Pair("purchase_statuses", p1);
        Integer.valueOf(p2);
        new Pair("billing_response_code", Integer.valueOf(..));
        new Pair("billing_debug_message", p3);
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GOOGLE_PURCHASES_UPDATE_RECEIVED, MapExtensionsKt.filterNotNullValues(..));
        return;
    }

    public final void trackGoogleQueryProductDetailsRequest-9VgGkz4(Set p0, String p1, int p2, String p3, long p4) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        new Pair("requested_product_ids", p0);
        new Pair("product_type_queried", p1);
        Integer.valueOf(p2);
        new Pair("billing_response_code", Integer.valueOf(..));
        new Pair("billing_debug_message", p3);
        xh1.e(p4, v9);
        Long.valueOf(xh1.e(..), p4);
        new Pair("response_time_millis", Long.valueOf(..));
        c.f(Pair.<init>(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GOOGLE_QUERY_PRODUCT_DETAILS_REQUEST, c.f(..));
        return;
    }

    public final void trackGoogleQueryPurchaseHistoryRequest-Wn2Vu4Y(String p0, int p1, String p2, long p3) {
        p0.getClass();
        p2.getClass();
        new Pair("product_type_queried", p0);
        Integer.valueOf(p1);
        new Pair("billing_response_code", Integer.valueOf(..));
        new Pair("billing_debug_message", p2);
        xh1.e(p3, v8);
        Long.valueOf(xh1.e(..), p3);
        new Pair("response_time_millis", Long.valueOf(..));
        c.f(Pair.<init>(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GOOGLE_QUERY_PURCHASE_HISTORY_REQUEST, c.f(..));
        return;
    }

    public final void trackGoogleQueryPurchasesRequest-zkXUZaI(String p0, int p1, String p2, long p3, List p4) {
        p0.getClass();
        p2.getClass();
        p4.getClass();
        new Pair("product_type_queried", p0);
        Integer.valueOf(p1);
        new Pair("billing_response_code", Integer.valueOf(..));
        new Pair("billing_debug_message", p2);
        xh1.e(p3, v8);
        Long.valueOf(xh1.e(..), p3);
        new Pair("response_time_millis", Long.valueOf(..));
        new Pair("found_product_ids", p4);
        c.f(Pair.<init>(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.GOOGLE_QUERY_PURCHASES_REQUEST, c.f(..));
        return;
    }

    public final void trackHttpRequestPerformed--XzGXFE(String p0, Endpoint p1, long p2, boolean p3, int p4, Integer p5, HTTPResult$Origin p6, VerificationResult p7, boolean p8, ConnectionErrorReason p9) {
        p0.getClass();
        p1.getClass();
        p7.getClass();
        if (if-ne(p6, HTTPResult$Origin.CACHE)) goto L_11;
      L_11:
      L_12:
        new Pair("host", p0);
        p1.getName();
        new Pair("endpoint_name", Endpoint.getName(..));
        xh1.e(p2, v15);
        Long.valueOf(xh1.e(..), v4);
        new Pair("response_time_millis", Long.valueOf(..));
        Boolean.valueOf(p3);
        new Pair("successful", Boolean.valueOf(..));
        Integer.valueOf(p4);
        new Pair("response_code", Integer.valueOf(..));
        new Pair("backend_error_code", p5);
        Boolean.valueOf(0);
        new Pair("etag_hit", Boolean.valueOf(..));
        p7.name();
        new Pair("verification_result", Enum.name(..));
        Boolean.valueOf(p8);
        new Pair("is_retry", Boolean.valueOf(..));
        if (if-eqz(p9)) goto L_7c;
        p9.name();
      L_7c:
      L_7d:
        new Pair("connection_error_reason", 0);
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.HTTP_REQUEST_PERFORMED, MapExtensionsKt.filterNotNullValues(..));
        return;
    }

    public final void trackMaxDiagnosticsSyncRetriesReached() {
        c.c();
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.MAX_DIAGNOSTICS_SYNC_RETRIES_REACHED, c.c(..));
        return;
    }

    public final void trackMaxEventsStoredLimitReached(boolean p0) {
        new DiagnosticsEntry(0, DiagnosticsEntryName.MAX_EVENTS_STORED_LIMIT_REACHED, commonProperties, appSessionID, 0, 0, 49, 0);
        if (if-eqz(p0)) goto L_17;
        DiagnosticsTracker.trackEventInCurrentThread$purchases_defaultsRelease(new DiagnosticsEntry(..));
        return;
      L_17:
        DiagnosticsTracker.trackEvent(new DiagnosticsEntry(..));
        return;
    }

    public final void trackProductDetailsNotSupported(int p0, String p1) {
        p1.getClass();
        appConfig.getPlayStoreVersionName();
        if (if-nez(AppConfig.getPlayStoreVersionName(..))) goto L_10;
      L_10:
        new Pair("play_store_version", "");
        appConfig.getPlayServicesVersionName();
        if (if-nez(AppConfig.getPlayServicesVersionName(..))) goto L_20;
      L_20:
      L_21:
        new Pair("play_services_version", AppConfig.getPlayServicesVersionName(..));
        Integer.valueOf(p0);
        new Pair("billing_response_code", Integer.valueOf(..));
        new Pair("billing_debug_message", p1);
        c.f(Pair.<init>(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.PRODUCT_DETAILS_NOT_SUPPORTED, c.f(..));
        return;
    }

    public final void trackPurchaseResult-myKFqkg(String p0, ProductType p1, Integer p2, String p3, long p4, VerificationResult p5) {
        p0.getClass();
        p1.getClass();
        new Pair("product_id", p0);
        DiagnosticsTrackerKt.access$getDiagnosticsName(p1);
        new Pair("product_type", DiagnosticsTrackerKt.access$getDiagnosticsName(..));
        new Pair("error_code", p2);
        new Pair("error_message", p3);
        xh1.e(p4, v9);
        Long.valueOf(xh1.e(..), v9);
        new Pair("response_time_millis", Long.valueOf(..));
        if (if-eqz(p5)) goto L_43;
        p5.name();
      L_43:
      L_44:
        new Pair("verification_result", 0);
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.PURCHASE_RESULT, MapExtensionsKt.filterNotNullValues(..));
        return;
    }

    public final void trackPurchaseStarted(String p0, ProductType p1) {
        p0.getClass();
        p1.getClass();
        new Pair("product_id", p0);
        DiagnosticsTrackerKt.access$getDiagnosticsName(p1);
        new Pair("product_type", DiagnosticsTrackerKt.access$getDiagnosticsName(..));
        c.f(Pair.<init>(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.PURCHASE_STARTED, c.f(..));
        return;
    }

    public final void trackRestorePurchasesResult-SxA4cEA(Integer p0, String p1, long p2) {
        new Pair("error_code", p0);
        new Pair("error_message", p1);
        xh1.e(p2, v7);
        Long.valueOf(xh1.e(..), p2);
        new Pair("response_time_millis", Long.valueOf(..));
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.RESTORE_PURCHASES_RESULT, MapExtensionsKt.filterNotNullValues(..));
        return;
    }

    public final void trackRestorePurchasesStarted() {
        c.c();
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.RESTORE_PURCHASES_STARTED, c.c(..));
        return;
    }

    public final void trackSyncPurchasesResult-SxA4cEA(Integer p0, String p1, long p2) {
        new Pair("error_code", p0);
        new Pair("error_message", p1);
        xh1.e(p2, v7);
        Long.valueOf(xh1.e(..), p2);
        new Pair("response_time_millis", Long.valueOf(..));
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.SYNC_PURCHASES_RESULT, MapExtensionsKt.filterNotNullValues(..));
        return;
    }

    public final void trackSyncPurchasesStarted() {
        c.c();
        DiagnosticsTracker.trackEvent(DiagnosticsEntryName.SYNC_PURCHASES_STARTED, c.c(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsTrackerKt
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

public final class DiagnosticsTrackerKt {
    public static final String access$getDiagnosticsName(ProductType p0) {
        DiagnosticsTrackerKt.getDiagnosticsName(p0);
        return DiagnosticsTrackerKt.getDiagnosticsName(..);
    }

    private static final String getDiagnosticsName(ProductType p0) {
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1c;
        if (if-eq(Enum.ordinal(..), 2)) goto L_19;
        if (if-ne(Enum.ordinal(..), 3)) goto L_14;
        return "UNKNOWN";
      L_14:
        ra0.d();
        return 0;
      L_19:
        return "NON_SUBSCRIPTION";
      L_1c:
        return "AUTO_RENEWABLE_SUBSCRIPTION";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry$Companion
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

final class DiagnosticsEntry$Companion {
    private DiagnosticsEntry$Companion() {
        new Object();
        return;
    }

    public DiagnosticsEntry$Companion(DefaultConstructorMarker p0) {
        new DiagnosticsEntry$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsFileHelper$Companion
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

public final class DiagnosticsFileHelper$Companion {
    private DiagnosticsFileHelper$Companion() {
        new Object();
        return;
    }

    public DiagnosticsFileHelper$Companion(DefaultConstructorMarker p0) {
        new DiagnosticsFileHelper$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsHelper$1
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

final class DiagnosticsHelper$1 extends Lambda {
    final Context $context;

    public DiagnosticsHelper$1(Context p0) {
        $context = p0;
        new Lambda(0);
        return;
    }

    public final SharedPreferences invoke() {
        DiagnosticsHelper.Companion.initializeSharedPreferences($context);
        return DiagnosticsHelper$Companion.initializeSharedPreferences(..);
    }

    public Object invoke() {
        DiagnosticsHelper$1.invoke();
        return DiagnosticsHelper$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsHelper$Companion
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

public final class DiagnosticsHelper$Companion {
    private DiagnosticsHelper$Companion() {
        new Object();
        return;
    }

    public DiagnosticsHelper$Companion(DefaultConstructorMarker p0) {
        new DiagnosticsHelper$Companion();
        return;
    }

    public static void getCONSECUTIVE_FAILURES_COUNT_KEY$annotations() {
        return;
    }

    public final SharedPreferences initializeSharedPreferences(Context p0) {
        p0.getClass();
        new StringBuilder("com_revenuecat_purchases_");
        p0.getPackageName();
        new StringBuilder(..).append(Context.getPackageName(..));
        new StringBuilder(..).append("_preferences_diagnostics");
        new StringBuilder(..).toString();
        p0.getSharedPreferences(StringBuilder.toString(..), 0);
        Context.getSharedPreferences(..).getClass();
        return Context.getSharedPreferences(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsSynchronizer$Companion
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

public final class DiagnosticsSynchronizer$Companion {
    private DiagnosticsSynchronizer$Companion() {
        new Object();
        return;
    }

    public DiagnosticsSynchronizer$Companion(DefaultConstructorMarker p0) {
        new DiagnosticsSynchronizer$Companion();
        return;
    }

    public static void getMAX_EVENTS_TO_SYNC_PER_REQUEST$annotations() {
        return;
    }

    public static void getMAX_NUMBER_POST_RETRIES$annotations() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsSynchronizer$getEventsToSync$1
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

final class DiagnosticsSynchronizer$getEventsToSync$1 extends Lambda {
    final Ref$ObjectRef $eventsToSync;

    public DiagnosticsSynchronizer$getEventsToSync$1(Ref$ObjectRef p0) {
        $eventsToSync = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        DiagnosticsSynchronizer$getEventsToSync$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Sequence p0) {
        p0.getClass();
        a.s(p0, 200);
        a.t(a.s(..));
        d = a.t(..);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsSynchronizer$syncDiagnosticsFileIfBigEnough$1
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

final class DiagnosticsSynchronizer$syncDiagnosticsFileIfBigEnough$1 extends Lambda {
    final DiagnosticsSynchronizer this$0;

    public DiagnosticsSynchronizer$syncDiagnosticsFileIfBigEnough$1(DiagnosticsSynchronizer p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DiagnosticsSynchronizer$syncDiagnosticsFileIfBigEnough$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        DiagnosticsSynchronizer.access$getDiagnosticsFileHelper$p(this$0);
        DiagnosticsFileHelper.isDiagnosticsFileBigEnoughToSync();
        if (if-eqz(DiagnosticsFileHelper.isDiagnosticsFileBigEnoughToSync(..))) goto L_3a;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_35;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Diagnostics file is big enough to sync. Syncing it.");
      L_35:
        this$0.syncDiagnosticsFileIfNeeded();
      L_3a:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

final class DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1 extends Lambda {
    final DiagnosticsSynchronizer this$0;

    public DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1(DiagnosticsSynchronizer p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        this$0.isSyncing();
        AtomicBoolean.getAndSet(1);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_3b;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_3a;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Already syncing diagnostics file.");
        return;
      L_3a:
        return;
      L_3b:
        DiagnosticsSynchronizer.access$getEventsToSync(this$0);
        List.size();
        if (if-nez(List.size(..))) goto L_78;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_6e;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "No diagnostics to sync.");
      L_6e:
        this$0.isSyncing();
        AtomicBoolean.set(0);
        return;
      L_78:
        DiagnosticsSynchronizer.access$getBackend$p(this$0);
        new DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$3(this$0, LogWrapperKt.getCurrentLogHandler(..));
        new DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$4(this$0);
        Backend.postDiagnostics(DiagnosticsSynchronizer.isSyncing(..), new DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$3(..), new DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$4(..));
        return;
      L_90:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_bc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Error syncing diagnostics file: ");
        new StringBuilder(..).append(DiagnosticsSynchronizer.isSyncing(..));
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_bc:
        DiagnosticsSynchronizer.access$getDiagnosticsHelper$p(this$0);
        DiagnosticsHelper.resetDiagnosticsStatus();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_f3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Error deleting diagnostics file: ");
        new StringBuilder(..).append(DiagnosticsSynchronizer.access$getDiagnosticsHelper$p(..));
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_f3:
        this$0.isSyncing();
        AtomicBoolean.set(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$3
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

final class DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$3 extends Lambda {
    final int $diagnosticsCount;
    final DiagnosticsSynchronizer this$0;

    public DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$3(DiagnosticsSynchronizer p0, int p1) {
        this$0 = p0;
        $diagnosticsCount = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$3.invoke(p0);
        return Unit.a;
    }

    public final void invoke(JSONObject p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_2c;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Synced diagnostics file successfully.");
      L_2c:
        DiagnosticsSynchronizer.access$getDiagnosticsHelper$p(this$0);
        DiagnosticsHelper.clearConsecutiveNumberOfErrors();
        DiagnosticsSynchronizer.access$getDiagnosticsFileHelper$p(this$0);
        EventsFileHelper.clear($diagnosticsCount);
        this$0.isSyncing();
        AtomicBoolean.set(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$4
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

final class DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$4 extends Lambda {
    final DiagnosticsSynchronizer this$0;

    public DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$4(DiagnosticsSynchronizer p0) {
        this$0 = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.booleanValue();
        DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$4.invoke(p0, Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(PurchasesError p0, boolean p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_83;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_38;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Error syncing diagnostics file: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(". Will retry the next time the SDK is initialized");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_38:
        DiagnosticsSynchronizer.access$getDiagnosticsHelper$p(this$0);
        DiagnosticsHelper.increaseConsecutiveNumberOfErrors();
        if (if-lt(DiagnosticsHelper.increaseConsecutiveNumberOfErrors(..), 3)) goto L_c4;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_70;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Error syncing diagnostics file: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(". This was the final attempt (3). Deleting diagnostics file without posting.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_70:
        DiagnosticsSynchronizer.access$getDiagnosticsHelper$p(this$0);
        DiagnosticsHelper.resetDiagnosticsStatus();
        DiagnosticsSynchronizer.access$getDiagnosticsTracker$p(this$0);
        DiagnosticsTracker.trackMaxDiagnosticsSyncRetriesReached();
      L_83:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_b2;
        new StringBuilder(new StringBuilder(..));
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Error syncing diagnostics file: ");
        new StringBuilder(..).append(DiagnosticsSynchronizer.access$getDiagnosticsTracker$p(..));
        new StringBuilder(..).append(". Deleting diagnostics file without retrying.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_b2:
        DiagnosticsSynchronizer.access$getDiagnosticsHelper$p(this$0);
        DiagnosticsHelper.resetDiagnosticsStatus();
        DiagnosticsSynchronizer.access$getDiagnosticsTracker$p(this$0);
        DiagnosticsTracker.trackClearingDiagnosticsAfterFailedSync();
      L_c4:
        this$0.isSyncing();
        AtomicBoolean.set(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker$CacheStatus
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

public final class DiagnosticsTracker$CacheStatus extends Enum {
    private static final DiagnosticsTracker$CacheStatus[] $VALUES;
    public static final DiagnosticsTracker$CacheStatus NOT_CHECKED;
    public static final DiagnosticsTracker$CacheStatus NOT_FOUND;
    public static final DiagnosticsTracker$CacheStatus STALE;
    public static final DiagnosticsTracker$CacheStatus VALID;

    private static final DiagnosticsTracker$CacheStatus[] $values() {
        return v0;
    }

    static <clinit>() {
        new DiagnosticsTracker$CacheStatus("NOT_CHECKED", 0);
        NOT_CHECKED = new DiagnosticsTracker$CacheStatus(..);
        new DiagnosticsTracker$CacheStatus("NOT_FOUND", 1);
        NOT_FOUND = new DiagnosticsTracker$CacheStatus(..);
        new DiagnosticsTracker$CacheStatus("STALE", 2);
        STALE = new DiagnosticsTracker$CacheStatus(..);
        new DiagnosticsTracker$CacheStatus("VALID", 3);
        VALID = new DiagnosticsTracker$CacheStatus(..);
        DiagnosticsTracker$CacheStatus.$values();
        $VALUES = DiagnosticsTracker$CacheStatus.$values(..);
        return;
    }

    private DiagnosticsTracker$CacheStatus(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static DiagnosticsTracker$CacheStatus valueOf(String p0) {
        Enum.valueOf(DiagnosticsTracker$CacheStatus.class, p0);
        return Enum.valueOf(..);
    }

    public static DiagnosticsTracker$CacheStatus[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker$Companion
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

final class DiagnosticsTracker$Companion {
    private DiagnosticsTracker$Companion() {
        new Object();
        return;
    }

    public DiagnosticsTracker$Companion(DefaultConstructorMarker p0) {
        new DiagnosticsTracker$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker$checkAndClearDiagnosticsFileIfTooBig$1
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

final class DiagnosticsTracker$checkAndClearDiagnosticsFileIfTooBig$1 extends Lambda {
    final Function0 $completion;
    final DiagnosticsTracker this$0;

    public DiagnosticsTracker$checkAndClearDiagnosticsFileIfTooBig$1(DiagnosticsTracker p0, Function0 p1) {
        this$0 = p0;
        $completion = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DiagnosticsTracker$checkAndClearDiagnosticsFileIfTooBig$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        DiagnosticsTracker.access$getDiagnosticsFileHelper$p(this$0);
        DiagnosticsFileHelper.isDiagnosticsFileTooBig();
        if (if-eqz(DiagnosticsFileHelper.isDiagnosticsFileTooBig(..))) goto L_46;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_35;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Diagnostics file is too big. Deleting it.");
      L_35:
        DiagnosticsTracker.access$getDiagnosticsHelper$p(this$0);
        DiagnosticsHelper.resetDiagnosticsStatus();
        DiagnosticsTracker.trackMaxEventsStoredLimitReached$default(this$0, 0, 1, 0);
      L_46:
        $completion.invoke();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker$trackEvent$1
// ============================================================
package com.revenuecat.purchases.common.diagnostics;

final class DiagnosticsTracker$trackEvent$1 extends Lambda {
    final DiagnosticsEntry $diagnosticsEntry;
    final DiagnosticsTracker this$0;

    public DiagnosticsTracker$trackEvent$1(DiagnosticsTracker p0, DiagnosticsEntry p1) {
        this$0 = p0;
        $diagnosticsEntry = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DiagnosticsTracker$trackEvent$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        this$0.trackEventInCurrentThread$purchases_defaultsRelease($diagnosticsEntry);
        return;
    }

}

