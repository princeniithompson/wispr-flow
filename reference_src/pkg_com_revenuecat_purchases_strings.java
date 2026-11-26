// Package bundle: com.revenuecat.purchases.strings (15 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.strings.AttributionStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class AttributionStrings {
    public static final String AMAZON_COULD_NOT_GET_ADID = "Couldn't get Amazon advertising identifier. Message: %s";
    public static final String ATTRIBUTES_SYNC_ERROR = "Error when syncing subscriber attributes. App User ID: %s, Error: %s";
    public static final String ATTRIBUTES_SYNC_SUCCESS = "Subscriber attributes synced successfully for App User ID: %s";
    public static final String COPYING_ATTRIBUTES_FROM_TO_USER = "Copying unsynced subscriber attributes from user %s to user %s";
    public static final String DELETING_ATTRIBUTES = "Deleting subscriber attributes for %s from cache";
    public static final String DELETING_ATTRIBUTES_OTHER_USERS = "Deleting old synced subscriber attributes that don't belong to %s";
    public static final String GOOGLE_PLAY_ADVERTISING_ID_NOT_AVAILABLE = "Google Advertising ID is all zeros, ignoring. Make sure you've added the 'com.google.android.gms.permission.AD_ID' permission in your AndroidManifest file.";
    public static final String GOOGLE_PLAY_SERVICES_NOT_INSTALLED_FETCHING_ADVERTISING_IDENTIFIER = "GooglePlayServices is not installed. Couldn't get advertising identifier. Message: %s";
    public static final String GOOGLE_PLAY_SERVICES_REPAIRABLE_EXCEPTION_WHEN_FETCHING_ADVERTISING_IDENTIFIER = "GooglePlayServicesRepairableException when getting advertising identifier. Message: %s";
    public static final AttributionStrings INSTANCE = null;
    public static final String IO_EXCEPTION_WHEN_FETCHING_ADVERTISING_IDENTIFIER = "IOException when getting advertising identifier. Message: %s";
    public static final String MARKING_ATTRIBUTES_SYNCED = "Marking the following attributes as synced for App User ID: %s";
    public static final String METHOD_CALLED = "%s called";
    public static final String NO_SUBSCRIBER_ATTRIBUTES_TO_SYNCHRONIZE = "No subscriber attributes to synchronize.";
    public static final String NO_SUCH_METHOD_WHEN_FETCHING_ADVERTISING_IDENTIFIER = "NoSuchMethodError when getting advertising identifier. com.google.android.gms.ads library is not available.";
    public static final String NULL_EXCEPTION_WHEN_FETCHING_ADVERTISING_IDENTIFIER = "NullPointerException when getting advertising identifier. Message: %s";
    public static final String SUBSCRIBER_ATTRIBUTES_ERROR = "There were some subscriber attributes errors: %s";
    public static final String TIMEOUT_EXCEPTION_WHEN_FETCHING_ADVERTISING_IDENTIFIER = "TimeoutException when getting advertising identifier. Message: %s";
    public static final String UNSYNCED_ATTRIBUTES_COUNT = "Found %d unsynced attributes for App User ID: %s";

    static <clinit>() {
        new AttributionStrings();
        INSTANCE = new AttributionStrings(..);
        return;
    }

    private AttributionStrings() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.BillingStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class BillingStrings {
    public static final String BILLING_AMAZON_ERROR_LWA_CONSENT_STATUS = "Error obtaining LWA Consent Status in Amazon: %s";
    public static final String BILLING_AMAZON_ERROR_STOREFRONT = "Error obtaining storefront in Amazon: %s";
    public static final String BILLING_CLIENT_DISCONNECTED = "Billing is disconnected and purchase methods won't work. Stacktrace: %s";
    public static final String BILLING_CLIENT_ENDING = "Ending connection for %s";
    public static final String BILLING_CLIENT_ERROR = "Billing Service Setup finished with error code: %s";
    public static final String BILLING_CLIENT_RETRY = "Retrying BillingClient connection after backoff of %s milliseconds.";
    public static final String BILLING_CLIENT_RETRY_ALREADY_SCHEDULED = "BillingClient connection retry already scheduled. Ignoring";
    public static final String BILLING_CLIENT_STARTING = "Starting connection for %s";
    public static final String BILLING_CONFIG_NULL_ON_SUCCESS = "Billing config is null even though Google return OK result";
    public static final String BILLING_CONNECTION_ERROR_INAPP_MESSAGES = "Error connecting to billing client to display in-app messages: %s";
    public static final String BILLING_CONNECTION_ERROR_LWA_CONSENT_STATUS = "Error connecting to billing client to get LWA consent status: %s";
    public static final String BILLING_CONNECTION_ERROR_STORE_COUNTRY = "Error connecting to billing client to get store country: %s";
    public static final String BILLING_COUNTRY_CODE = "Billing connected with country code: %s";
    public static final String BILLING_INAPP_MESSAGE_NONE = "No Google Play in-app message was available.";
    public static final String BILLING_INAPP_MESSAGE_SHOW_EXCEPTION = "Error showing Google Play in-app message: %s";
    public static final String BILLING_INAPP_MESSAGE_UNEXPECTED_CODE = "Unexpected billing code: %s";
    public static final String BILLING_INAPP_MESSAGE_UPDATE = "Subscription status was updated from in-app message.";
    public static final String BILLING_INITIATE_GETTING_COUNTRY_CODE = "Billing client: Initiating getting country code.";
    public static final String BILLING_INTENT_FAILED = "Failed to launch billing intent. %s";
    public static final String BILLING_PURCHASE_HISTORY_RECORD_MORE_THAN_ONE_SKU = "There's more than one sku in the PurchaseHistoryRecord, but only one will be used.";
    public static final String BILLING_SERVICE_DISCONNECTED = "Billing Service disconnected";
    public static final String BILLING_SERVICE_DISCONNECTED_INSTANCE = "Billing Service disconnected for %s";
    public static final String BILLING_SERVICE_SETUP_FINISHED = "Billing Service Setup finished for %s";
    public static final String BILLING_SERVICE_UNAVAILABLE = "Billing is unavailable. Will retry with backoff. App is in background: %s";
    public static final String BILLING_STOREFRONT_CACHING = "Setting storefront cache to %s";
    public static final String BILLING_STOREFRONT_NULL_FROM_CACHE = "Getting storefront from cache was null.";
    public static final String BILLING_UNAVAILABLE = "Billing is not available in this device. %s";
    public static final String BILLING_UNAVAILABLE_LESS_THAN_3 = "Billing is not available in this device. Make sure there's an account configured in Play Store. Reopen the Play Store or clean its caches if this keeps happening. Original error message: %s";
    public static final String BILLING_UNSPECIFIED_INAPP_MESSAGE_TYPES = "Tried to show in-app messages without specifying any types. Please add what types of in-app message you want to display.";
    public static final String BILLING_WRAPPER_PURCHASES_ERROR = "BillingWrapper purchases failed to update: %s";
    public static final String BILLING_WRAPPER_PURCHASES_UPDATED = "BillingWrapper purchases updated: %s";
    public static final String CANNOT_CALL_CAN_MAKE_PAYMENTS = "canMakePayments requires the Google Play Store. Skipping any checks and returning true.";
    public static final String ILLEGAL_STATE_EXCEPTION_WHEN_CONNECTING = "There was an IllegalStateException when connecting to BillingClient. This has been reported to occur on Samsung devices in unknown circumstances.\nException: %s";
    public static final BillingStrings INSTANCE = null;
    public static final String NULL_ACTIVITY_INTENT = "Activity passed into launchBillingFlow has a null intent, which may cause a crash. See https://github.com/RevenueCat/purchases-android/issues/381 for more information.";
    public static final String SECURITY_EXCEPTION_WHEN_CONNECTING = "There was a SecurityException when connecting to BillingClient. This has been reported to occur on some devices in unknown circumstances. See issuetracker: https://issuetracker.google.com/issues/457463701";

    static <clinit>() {
        new BillingStrings();
        INSTANCE = new BillingStrings(..);
        return;
    }

    private BillingStrings() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.ConfigureStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class ConfigureStrings {
    public static final String AMAZON_API_KEY_GALAXY_STORE = "Looks like you're using an Amazon API key but have configured the SDK for the Galaxy Store.\nEither use a Galaxy Store API key which should look like 'galx_1a2b3c4d5e6f7h' or configure the SDK to use Amazon.\nSee https://rev.cat/auth for more details.";
    public static final String AMAZON_API_KEY_GOOGLE_STORE = "Looks like you're using an Amazon API key but have configured the SDK for the Google play store.\nEither use a Google API key which should look like 'goog_1a2b3c4d5e6f7h' or configure the SDK to use Amazon.\nSee https://rev.cat/auth for more details.";
    public static final String APP_BACKGROUNDED = "App backgrounded";
    public static final String APP_FOREGROUNDED = "App foregrounded";
    public static final String AUTO_SYNC_PURCHASES_DISABLED = "Automatic syncing of purchases has been disabled. \nRevenueCat won’t observe the new purchases from the store, and it will not sync any purchase \nautomatically. Call syncPurchases whenever a new transaction is completed so the \nreceipt is sent to RevenueCat’s backend. Consumables disappear from the receipt \nafter the transaction is finished, so make sure purchases are synced before \nfinishing any consumable transaction, otherwise RevenueCat won’t register the \npurchase.";
    public static final String CONFIGURING_PURCHASES_PROXY_URL_SET = "Purchases is being configured using a proxy for RevenueCat";
    public static final String DEBUG_ENABLED = "Debug logging enabled";
    public static final String GALAXY_API_KEY_AMAZON_STORE = "Looks like you're using a Galaxy Store API key but have configured the SDK for the Amazon App Store.\nEither use an Amazon API key which should look like 'amzn_1a2b3c4d5e6f7h' or configure the SDK to use the Galaxy Store.\nSee https://rev.cat/auth for more details.";
    public static final String GALAXY_API_KEY_GOOGLE_STORE = "Looks like you're using a Galaxy Store API key but have configured the SDK for the Google Play Store.\nEither use a Google API key which should look like 'goog_1a2b3c4d5e6f7h' or configure the SDK to use the Galaxy Store.\nSee https://rev.cat/auth for more details.";
    public static final String GOOGLE_API_KEY_AMAZON_STORE = "Looks like you're using a Google API key but have configured the SDK for the Amazon app store.\nEither use an Amazon API key which should look like 'amzn_1a2b3c4d5e6f7h' or configure the SDK to use Google.\nSee https://rev.cat/auth for more details.";
    public static final String GOOGLE_API_KEY_GALAXY_STORE = "Looks like you're using a Google API key but have configured the SDK for the Galaxy Store.\nEither use a Galaxy Store API key which should look like 'galx_1a2b3c4d5e6f7h' or configure the SDK to use the Play Store.\nSee https://rev.cat/auth for more details.";
    public static final String INITIAL_APP_USER_ID = "Initial App User ID - %s";
    public static final ConfigureStrings INSTANCE = null;
    public static final String INSTANCE_ALREADY_EXISTS = "Purchases instance already set. Did you mean to configure two Purchases objects?";
    public static final String INSTANCE_ALREADY_EXISTS_WITH_SAME_CONFIG = "Purchases instance already set with the same configuration. Ignoring duplicate call.";
    public static final String INVALID_API_KEY = "The specified API Key is not recognized.\nEnsure that you are using the public app-specific API key, which should look like 'goog_1a2b3c4d5e6f7h', 'amzn_1a2b3c4d5e6f7h', or 'galx_1a2b3c4d5e6f7h'.\nSee https://rev.cat/auth for more details.";
    public static final String LEGACY_API_KEY = "Looks like you're using a legacy API key.\nThis is still supported, but it's recommended to migrate to using platform-specific API key, which should look like 'goog_1a2b3c4d5e6f7h', 'amzn_1a2b3c4d5e6f7h', or 'galx_1a2b3c4d5e6f7h'.\nSee https://rev.cat/auth for more details.";
    public static final String LISTENER_SET = "Listener set";
    public static final String NO_SINGLETON_INSTANCE = "There is no singleton instance. Make sure you configure Purchases before trying to get the default instance. More info here: https://errors.rev.cat/configuring-sdk";
    public static final String PACKAGE_NAME = "Package name - %s";
    public static final String SDK_VERSION = "SDK Version - %s";
    public static final String SIMULATED_STORE_API_KEY = "Using a Test Store API key.\nThe Test Store is for development only. Never use a Test Store API key in production. Our SDK will crash if using it in production. Test Store purchases are simulated, do not use Google Play or Amazon store, and generate no revenue. Apps submitted with a Test Store API key will be rejected during App Review.";
    public static final String VERIFICATION_MODE_SELECTED = "Purchases configured with response verification: %s";

    static <clinit>() {
        new ConfigureStrings();
        INSTANCE = new ConfigureStrings(..);
        return;
    }

    private ConfigureStrings() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.CustomerInfoStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class CustomerInfoStrings {
    public static final String COMPUTING_OFFLINE_CUSTOMER_INFO_FAILED = "Error computing offline CustomerInfo. Will return original error. Creation error: %s";
    public static final String CUSTOMERINFO_STALE_UPDATING_BACKGROUND = "CustomerInfo cache is stale, updating from network in background.";
    public static final String CUSTOMERINFO_STALE_UPDATING_FOREGROUND = "CustomerInfo cache is stale, updating from network in foreground.";
    public static final String CUSTOMERINFO_UPDATED_FROM_NETWORK = "CustomerInfo updated from network.";
    public static final String CUSTOMERINFO_UPDATED_FROM_SYNCING_PENDING_PURCHASES = "CustomerInfo updated from syncing pending purchases.";
    public static final String CUSTOMERINFO_UPDATED_NOTIFYING_LISTENER = "CustomerInfo updated, sending to listener.";
    public static final String ERROR_FETCHING_CUSTOMER_INFO = "Error fetching customer data: %s.";
    public static final CustomerInfoStrings INSTANCE = null;
    public static final String INVALIDATING_CUSTOMERINFO_CACHE = "Invalidating CustomerInfo cache.";
    public static final String MISSING_CACHED_CUSTOMER_INFO = "Requested a cached CustomerInfo but it's not available.";
    public static final String NO_CACHED_CUSTOMERINFO = "No cached CustomerInfo, fetching from network.";
    public static final String RETRIEVING_CUSTOMER_INFO = "Retrieving customer info with policy: %s";
    public static final String SENDING_LATEST_CUSTOMERINFO_TO_LISTENER = "Sending latest CustomerInfo to listener.";
    public static final String VENDING_CACHE = "Vending CustomerInfo from cache.";

    static <clinit>() {
        new CustomerInfoStrings();
        INSTANCE = new CustomerInfoStrings(..);
        return;
    }

    private CustomerInfoStrings() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.Emojis
// ============================================================
package com.revenuecat.purchases.strings;

public final class Emojis {
    public static final String BOX = "������";
    public static final String DOUBLE_EXCLAMATION = "‼️";
    public static final String HEART_CAT_EYES = "������";
    public static final String INFO = "ℹ️";
    public static final Emojis INSTANCE = null;
    public static final String MONEY_BAG = "������";
    public static final String PERSON = "������";
    public static final String ROBOT = "������";
    public static final String SAD_CAT_EYES = "������";
    public static final String STARS = "✨";
    public static final String WARNING = "⚠️";

    static <clinit>() {
        new Emojis();
        INSTANCE = new Emojis(..);
        return;
    }

    private Emojis() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.IdentityStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class IdentityStrings {
    public static final String ALIAS_OLD_USER_ID_TO_CURRENT_SUCCESSFUL = "Successfully aliased old user ID %s to current user ID %s.";
    public static final String CONFIGURING_WITH_PREVIEW_MODE_USER_ID = "Configuring with UI preview mode user ID";
    public static final String EMPTY_APP_USER_ID_WILL_BECOME_ANONYMOUS = "Identifying with empty App User ID will be treated as anonymous.";
    public static final String IDENTIFYING_APP_USER_ID = "Identifying App User ID: %s";
    public static final IdentityStrings INSTANCE = null;
    public static final String INVALIDATING_CACHED_ETAG_CACHE = "Detected unverified cached CustomerInfo but verification is enabled. Invalidating Etag cache.";
    public static final String LOGGING_IN = "Logging in from %s -> %s";
    public static final String LOG_IN_ERROR_MISSING_APP_USER_ID = "Error logging in: appUserID can't be null, empty or blank";
    public static final String LOG_IN_SUCCESSFUL = "Logged in successfully as %s. Created: %s";
    public static final String LOG_OUT_CALLED_ON_ANONYMOUS_USER = "Called logOut but the current user is anonymous";
    public static final String LOG_OUT_SUCCESSFUL = "Logged out successfully";
    public static final String OPERATION_NOT_SUPPORTED_IN_PREVIEW_MODE = "Operation not supported in UI preview mode";
    public static final String SETTING_NEW_ANON_ID = "Setting new anonymous App User ID - %s";
    public static final String SWITCHING_USER = "Switching to user %s.";
    public static final String SWITCHING_USER_SAME_APP_USER_ID = "switchUser called with the same appUserID as the current user %s. This has no effect.";

    static <clinit>() {
        new IdentityStrings();
        INSTANCE = new IdentityStrings(..);
        return;
    }

    private IdentityStrings() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.NetworkStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class NetworkStrings {
    public static final String API_REQUEST_COMPLETED = "API request completed with status: %s %s %s";
    public static final String API_REQUEST_STARTED = "API request started: %s %s";
    public static final String ETAG_CALL_ALREADY_RETRIED = "We can't find the cached response, but call has already been retried. Returning result from backend: %s";
    public static final String ETAG_RETRYING_CALL = "We were expecting to be able to return a cached response, but we can't find it. Retrying call with a new ETag";
    public static final String HTTP_RESPONSE_PAYLOAD_NULL = "HTTP Response payload is null";
    public static final NetworkStrings INSTANCE = null;
    public static final String PROBLEM_CONNECTING = "Unable to start a network connection due to a network configuration issue: %s";
    public static final String RETRYING_CALL_WITH_FALLBACK_URL = "Retrying request %s using fallback URL %s";
    public static final String RETRYING_CALL_WITH_NEXT_API_SOURCE = "Retrying request %s using next API source host %s";
    public static final String SAME_CALL_ALREADY_IN_PROGRESS = "Same call already in progress, adding to callbacks map with key: %s";
    public static final String SAME_CALL_SCHEDULED_WITHOUT_JITTER = "Request already scheduled without jitter delay, adding callbacks to unjittered request with key: %s";
    public static final String SAME_CALL_SCHEDULED_WITH_JITTER = "Request already scheduled with jitter delay, adding existing callbacks to unjittered request with key: %s";
    public static final String VERIFICATION_ERROR = "Verification: Request to '%s' failed verification.";
    public static final String VERIFICATION_INTERMEDIATE_KEY_FAILED = "Verification: Request to '%s' provided an intermediate key that did not verify correctly. Reason %s";
    public static final String VERIFICATION_INVALID_SIZE = "Verification: Request to '%s' has signature with wrong size. '%s'";
    public static final String VERIFICATION_MISSING_BODY_OR_ETAG = "Verification: Request to '%s' requires a body or etag but none provided.";
    public static final String VERIFICATION_MISSING_REQUEST_TIME = "Verification: Request to '%s' requires a request time but none provided.";
    public static final String VERIFICATION_MISSING_SIGNATURE = "Verification: Request to '%s' requires a signature but none provided.";
    public static final String VERIFICATION_SUCCESS = "Verification: Request to '%s' verified successfully.";

    static <clinit>() {
        new NetworkStrings();
        INSTANCE = new NetworkStrings(..);
        return;
    }

    private NetworkStrings() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.OfferingStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class OfferingStrings {
    public static final String BUILDING_OFFERINGS = "Building offerings response with %d products";
    public static final String CANNOT_FIND_PRODUCT_CONFIGURATION_ERROR = "Could not find ProductDetails for %s \nThere is a problem with your configuration in Play Store Developer Console. More info here: https://errors.rev.cat/configuring-products";
    public static final String CANNOT_FIND_PRODUCT_CONFIGURATION_ERROR_TEST_STORE = "Could not find ProductDetails for %s \nThere is a problem with your configuration in the RevenueCat dashboard. More info here: https://errors.rev.cat/configuring-products";
    public static final String CONFIGURATION_ERROR_PRODUCTS_NOT_FOUND = "There's a problem with your configuration. None of the products registered in the RevenueCat dashboard could be fetched from the Play Store.\nMore information: https://rev.cat/why-are-offerings-empty";
    public static final String CONFIGURATION_ERROR_PRODUCTS_NOT_FOUND_TEST_STORE = "There's a problem with your configuration. None of the products registered in the RevenueCat dashboard could be found.\nMore information: https://rev.cat/why-are-offerings-empty";
    public static final String CREATED_OFFERINGS = "Offerings object created with %d offerings";
    public static final String EMPTY_PRODUCT_ID_LIST = "productId list is empty, skipping queryProductDetailsAsync call";
    public static final String ERROR_FETCHING_OFFERINGS_USING_DISK_CACHE = "Error fetching offerings. Using disk cache.";
    public static final String EXTRA_GET_BILLING_CONFIG_RESPONSE = "BillingClient getBillingConfigAsync has returned more than once, with result: %s.";
    public static final String EXTRA_QUERY_PRODUCT_DETAILS_RESPONSE = "BillingClient queryProductDetails has returned more than once, with result: %s. More info here: https://rev.cat/google-duplicated-listener-timeouts";
    public static final String EXTRA_QUERY_PURCHASES_RESPONSE = "BillingClient queryPurchases has returned more than once, with result: %s.";
    public static final String FETCHING_OFFERINGS_ERROR = "Error fetching offerings - %s";
    public static final String FETCHING_PRODUCTS = "Requesting products from the store with identifiers: %s";
    public static final String FETCHING_PRODUCTS_FINISHED = "Products request finished for %s";
    public static final String FORCE_OFFERINGS_FETCHING_NETWORK = "Latest Offerings requested, fetching from network";
    public static final OfferingStrings INSTANCE = null;
    public static final String JSON_EXCEPTION_ERROR = "JSONException when building Offerings object. Message: %s";
    public static final String LIST_PRODUCTS = "%s - %s";
    public static final String LIST_UNFETCHED_PRODUCTS = "Product not found: %s - Product Type: %s, Reason: %s, Serialized doc ID: %s";
    public static final String MISSING_PRODUCT_DETAILS = "Missing productDetails: %s";
    public static final String NO_CACHED_OFFERINGS_FETCHING_NETWORK = "No cached Offerings, fetching from network";
    public static final String OFFERINGS_CACHE_INVALIDATED_SKIPPING_STALE_WRITE = "Offerings cache was invalidated during fetch; skipping stale cache write.";
    public static final String OFFERINGS_STALE_UPDATING_IN_BACKGROUND = "Offerings cache is stale, updating from network in background";
    public static final String OFFERINGS_STALE_UPDATING_IN_FOREGROUND = "Offerings cache is stale, updating from network in foreground";
    public static final String OFFERINGS_START_UPDATE_FROM_NETWORK = "Start Offerings update from network.";
    public static final String OFFERING_EMPTY = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
    public static final String OFFERING_EMPTY_TEST_STORE = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
    public static final String RETRIEVED_PRODUCTS = "Retrieved productDetailsList: %s";
    public static final String TARGETING_ERROR = "Error while parsing targeting - skipping";
    public static final String VENDING_OFFERINGS_CACHE = "Vending Offerings from cache";

    static <clinit>() {
        new OfferingStrings();
        INSTANCE = new OfferingStrings(..);
        return;
    }

    private OfferingStrings() {
        new Object();
        return;
    }

    public final String getConfigurationErrorNoProductsForOfferings(APIKeyValidator$ValidationResult p0, Store p1) {
        p0.getClass();
        p1.getClass();
        OfferingStringsKt.access$storeNameForLogging(p0, p1);
        if (if-eqz(OfferingStringsKt.access$storeNameForLogging(..))) goto L_2e;
        OfferingStringsKt.access$indefiniteArticle(p0, p1);
        new StringBuilder("You have configured the SDK with ");
        new StringBuilder(..).append(OfferingStringsKt.access$indefiniteArticle(..));
        new StringBuilder(..).append(32);
        new StringBuilder(..).append(OfferingStringsKt.access$storeNameForLogging(..));
        new StringBuilder(..).append(" API key, but there are no ");
        db0.o(new StringBuilder(..), OfferingStringsKt.access$storeNameForLogging(..), " products registered in the RevenueCat dashboard for your offerings.");
      L_2e:
      L_30:
        String.concat(" If you don't want to use the offerings system, you can safely ignore this message. To configure offerings and their products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.OfferingStringsKt
// ============================================================
package com.revenuecat.purchases.strings;

public final class OfferingStringsKt {
    public static final String access$indefiniteArticle(APIKeyValidator$ValidationResult p0, Store p1) {
        OfferingStringsKt.indefiniteArticle(p0, p1);
        return OfferingStringsKt.indefiniteArticle(..);
    }

    public static final String access$storeNameForLogging(APIKeyValidator$ValidationResult p0, Store p1) {
        OfferingStringsKt.storeNameForLogging(p0, p1);
        return OfferingStringsKt.storeNameForLogging(..);
    }

    private static final String indefiniteArticle(APIKeyValidator$ValidationResult p0, Store p1) {
        p0.ordinal();
        ra0.d();
        return 0;
        return "a";
        p1.ordinal();
        if (if-eq(OfferingStringsKt$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_25;
        if (if-eq(OfferingStringsKt$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_22;
        return "a";
      L_22:
        return "an";
      L_25:
        return "a";
    }

    private static final String storeNameForLogging(APIKeyValidator$ValidationResult p0, Store p1) {
        p0.ordinal();
        ra0.d();
        return 0;
        return 0;
        return "Test Store";
        return "Play Store";
        p1.ordinal();
        if (if-eq(OfferingStringsKt$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_30;
        if (if-eq(OfferingStringsKt$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_2d;
        if (if-eq(OfferingStringsKt$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_2a;
        return 0;
      L_2a:
        return "Galaxy Store";
      L_2d:
        return "Amazon Appstore";
      L_30:
        return "Play Store";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.OfflineEntitlementsStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class OfflineEntitlementsStrings {
    public static final String ALREADY_CALCULATING_OFFLINE_CUSTOMER_INFO = "Already calculating offline customer info for %s.";
    public static final String ERROR_PARSING_PRODUCT_ENTITLEMENT_MAPPING = "Error parsing cached product entitlement mapping: %s";
    public static final String ERROR_UPDATING_PRODUCT_ENTITLEMENTS = "Error updating product entitlement mappings. Error: %s.";
    public static final OfflineEntitlementsStrings INSTANCE = null;
    public static final String OFFLINE_ENTITLEMENTS_NOT_ENABLED = "Offline entitlements not enabled in this version.";
    public static final String OFFLINE_ENTITLEMENTS_UNSUPPORTED_INAPP_PURCHASES = "Offline entitlements are not supported for one time purchases. Found one time purchases. See for more info: https://rev.cat/offline-entitlements";
    public static final String PRODUCT_ENTITLEMENT_MAPPING_REQUIRED = "Product entitlement mapping is required for offline entitlements. Skipping offline customer info calculation.";
    public static final String RESETTING_OFFLINE_CUSTOMER_INFO_CACHE = "Resetting offline customer info cache.";
    public static final String SUCCESSFULLY_UPDATED_PRODUCT_ENTITLEMENTS = "Successfully updated product entitlement mappings.";
    public static final String UPDATING_PRODUCT_ENTITLEMENT_MAPPING = "Product entitlement mappings are stale. Updating.";
    public static final String USING_OFFLINE_ENTITLEMENTS_CUSTOMER_INFO = "Using offline computed customer info. In this state EntitlementInfo's isSandbox will always be false. Additionally, the expiration date may be inaccurate. Once the transactions are synced with our backend, these values will be automatically corrected.";

    static <clinit>() {
        new OfflineEntitlementsStrings();
        INSTANCE = new OfflineEntitlementsStrings(..);
        return;
    }

    private OfflineEntitlementsStrings() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.PurchaseStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class PurchaseStrings {
    public static final String ACKNOWLEDGING_PURCHASE = "Acknowledging purchase with token %s";
    public static final String ACKNOWLEDGING_PURCHASE_ERROR = "Error acknowledging purchase. Will retry next queryPurchases. %s";
    public static final String ACKNOWLEDGING_PURCHASE_ERROR_RESTORE = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
    public static final String BILLING_CLIENT_NOT_CONNECTED = "Skipping updating pending purchase queue since BillingClient is not connected yet.";
    public static final String CONSUMING_PURCHASE = "Consuming purchase with token %s";
    public static final String CONSUMING_PURCHASE_ERROR = "Error consuming purchase. Will retry next queryPurchases. %s";
    public static final String CONSUMING_PURCHASE_ERROR_RESTORE = "Couldn't consume purchase after restoring it, this most likely means the product has already been consumed.";
    public static final String DEFERRED_PRODUCT_CHANGE_WITH_BASE_PLAN_ID = "Passing a basePlanId in oldProductId (%s) during a DEFERRED product change is not recommended. The basePlanId will be stripped automatically.";
    public static final String EMPTY_ADD_ONS_LIST_PASSED = "An empty list of add-ons was provided. Will proceed with purchasing the base product.";
    public static final String ENTITLEMENT_EXPIRED_OUTSIDE_GRACE_PERIOD = "Entitlement %s is no longer active (expired %s) and it's outside grace period window (last updated %s)";
    public static final String ERROR_FINDING_PURCHASE = "Error finding existing purchase for SKU: %s";
    public static final String EXCEPTION_CANMAKEPAYMENTS = "Exception received when checking if device can make payments: \n%s.";
    public static final String EXTRA_CALLBACK_CANMAKEPAYMENTS = "Callback has already been called when checking if device can make payments.";
    public static final String EXTRA_CONNECTION_CANMAKEPAYMENTS = "BillingClient has returned more than once when checking if device can make payments with result: %s.";
    public static final String FOUND_EXISTING_PURCHASE = "Found existing purchase for SKU: %s";
    public static final PurchaseStrings INSTANCE = null;
    public static final String INVALID_CALLBACK_TYPE_INTERNAL_ERROR = "Internal SDK error -- invalid callback type passed to startProductChange.";
    public static final String INVALID_PRODUCT_NO_PRICE = "Error finding a price for %s.";
    public static final String INVALID_PRODUCT_TYPE = "Invalid product type passed to %s.";
    public static final String INVALID_PURCHASE_TYPE = "Purchase for a %s purchase must be a %s.";
    public static final String INVALID_STORE_PRODUCT_TYPE = "StoreProduct for a %s purchase must be a %s.";
    public static final String NOT_CONSUMING_IN_APP_PURCHASE_ACCORDING_TO_BACKEND = "Not consuming in-app purchase according to server configuration. This is expected for non-consumable products. The user won't be able to purchase this product again.";
    public static final String NOT_RECOGNIZED_PRODUCT_TYPE = "Type of product not recognized.";
    public static final String NO_EXISTING_PURCHASE = "Couldn't find existing purchase for SKU: %s";
    public static final String NO_PENDING_PURCHASES_TO_SYNC = "No pending purchases to sync";
    public static final String OFFERING = " - offering: ";
    public static final String PRODUCT_CHANGE_STARTED = "Product change started: %s";
    public static final String PURCHASE_FINISH_TRANSACTION_FALSE = "finishTransactions is set to false and a purchase has been started. Are you sure you want to do this? More info here: https://errors.rev.cat/finishTransactions";
    public static final String PURCHASE_STARTED = "Purchase started - product: %s";
    public static final String PURCHASE_SYNCED = "Purchase %s synced";
    public static final String PURCHASE_SYNCED_USER_ID = "Purchase %s synced %s";
    public static final String PURCHASING_ADD_ONS_ONLY_SUPPORTED_ON_PLAY_STORE = "Making a purchase with add-ons is only supported on the Play Store.";
    public static final String PURCHASING_PRODUCT = "Purchasing product: %s";
    public static final String SKIPPING_AUTOMATIC_SYNC = "Skipping automatic synchronization.";
    public static final String SYNCED_PURCHASES_SUCCESSFULLY = "Synced purchases successfully";
    public static final String SYNCING_PURCHASES = "Syncing purchases";
    public static final String SYNCING_PURCHASES_ERROR = "Error syncing purchases. Error: %s";
    public static final String SYNCING_PURCHASES_ERROR_DETAILS = "Error syncing purchases %s. Error: %s";
    public static final String SYNCING_PURCHASE_ERROR_DETAILS_USER_ID = "Error syncing purchase %s for store user ID %s. Error: %s";
    public static final String SYNCING_PURCHASE_SKIPPING = "Skipping syncing purchase %s for store user ID %s. It has already been posted";
    public static final String SYNCING_PURCHASE_STORE_USER_ID = "Syncing purchase with token %s, for store user ID %s";
    public static final String UPDATING_PENDING_PURCHASE_QUEUE = "Updating pending purchase queue";
    public static final String UPGRADING_INVALID_TYPE = "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.";
    public static final String UPGRADING_SKU = "Moving from old SKU %s to sku %s";
    public static final String UPGRADING_SKU_ERROR = "There was an error trying to upgrade. BillingResponseCode: %s";

    static <clinit>() {
        new PurchaseStrings();
        INSTANCE = new PurchaseStrings(..);
        return;
    }

    private PurchaseStrings() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.ReceiptStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class ReceiptStrings {
    public static final String CHECKING_IF_CACHE_STALE = "Checking if cache is stale AppInBackground %s";
    public static final String CLEANING_PREV_SENT_HASHED_TOKEN = "Cleaning previously sent tokens";
    public static final ReceiptStrings INSTANCE = null;
    public static final String SAVING_TOKENS = "Saving tokens %s";
    public static final String SAVING_TOKENS_WITH_HASH = "Saving token %s with hash %s";
    public static final String TOKENS_ALREADY_POSTED = "Tokens already posted: %s";
    public static final String TOKENS_IN_CACHE = "Tokens in cache before saving %s";

    static <clinit>() {
        new ReceiptStrings();
        INSTANCE = new ReceiptStrings(..);
        return;
    }

    private ReceiptStrings() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.RestoreStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class RestoreStrings {
    public static final String EXTRA_QUERY_PURCHASE_HISTORY_RESPONSE = "BillingClient queryPurchaseHistory has returned more than once, with result: %s. More info here: https://rev.cat/google-duplicated-listener-timeouts";
    public static final RestoreStrings INSTANCE = null;
    public static final String PURCHASE_HISTORY_EMPTY = "Purchase history is empty.";
    public static final String PURCHASE_HISTORY_RETRIEVED = "Purchase history retrieved %s";
    public static final String PURCHASE_RESTORED = "Purchase %s restored";
    public static final String QUERYING_INAPP_ERROR = "Error when querying inapps. %s";
    public static final String QUERYING_PURCHASE = "Querying purchases";
    public static final String QUERYING_PURCHASE_HISTORY = "Querying purchase history for type %s";
    public static final String QUERYING_PURCHASE_WITH_HASH = "Purchase of type %s with hash %s";
    public static final String QUERYING_PURCHASE_WITH_TYPE = "Querying Purchase with %s and type %s";
    public static final String QUERYING_SUBS_ERROR = "Error when querying subscriptions. %s";
    public static final String RESTORE_PURCHASES_NO_PURCHASES_FOUND = "No purchases found to restore. This will happen if the user does not have any active subscriptions or unconsumed one-time products.Please make sure you're using the correct Store account (Google/Amazon) and that you have configured your one-time products correctly as either consumables (that can be purchased multiple times) or non-consumables (that can only be purchased one by each user) in the RevenueCat dashboard. This will return the current CustomerInfo.";
    public static final String RESTORE_PURCHASES_SIMULATED_STORE = "Restoring purchases not available in test store. Returning current CustomerInfo.";
    public static final String RESTORING_PURCHASE = "Restoring purchases";
    public static final String RESTORING_PURCHASE_ERROR = "Error restoring purchase: %s. Error: %s";
    public static final String SHARING_ACC_RESTORE_FALSE = "allowSharingPlayStoreAccount is set to false and restorePurchases has been called. This will 'alias' any app user id's sharing the same receipt. Are you sure you want to do this? More info here: https://errors.rev.cat/allowsSharingPlayStoreAccount";
    public static final String SYNC_PURCHASES_SIMULATED_STORE = "Syncing purchases not available in test store. Returning current CustomerInfo.";

    static <clinit>() {
        new RestoreStrings();
        INSTANCE = new RestoreStrings(..);
        return;
    }

    private RestoreStrings() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.SyncAttributesAndOfferingsStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class SyncAttributesAndOfferingsStrings {
    public static final SyncAttributesAndOfferingsStrings INSTANCE = null;
    public static final String RATE_LIMIT_REACHED = "Sync attributes and offerings rate limit reached: %d per %d seconds. Returning offerings from cache";

    static <clinit>() {
        new SyncAttributesAndOfferingsStrings();
        INSTANCE = new SyncAttributesAndOfferingsStrings(..);
        return;
    }

    private SyncAttributesAndOfferingsStrings() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.strings.VirtualCurrencyStrings
// ============================================================
package com.revenuecat.purchases.strings;

public final class VirtualCurrencyStrings {
    public static final String ERROR_DECODING_CACHED_VIRTUAL_CURRENCIES = "Couldn't decode cached VirtualCurrencies. Error: %s";
    public static final VirtualCurrencyStrings INSTANCE = null;
    public static final String INVALIDATING_VIRTUAL_CURRENCIES_CACHE = "Invalidating VirtualCurrencies cache.";
    public static final String NO_CACHED_VIRTUAL_CURRENCIES = "There are no cached VirtualCurrencies.";
    public static final String VENDING_FROM_CACHE = "Vending VirtualCurrencies from cache.";
    public static final String VIRTUAL_CURRENCIES_STALE_UPDATING_FROM_NETWORK = "VirtualCurrencies cache is stale, updating from network.";
    public static final String VIRTUAL_CURRENCIES_UPDATED_FROM_NETWORK = "VirtualCurrencies updated from the network.";
    public static final String VIRTUAL_CURRENCIES_UPDATED_FROM_NETWORK_ERROR = "Attempt to update VirtualCurrencies from network failed. Error: %s";

    static <clinit>() {
        new VirtualCurrencyStrings();
        INSTANCE = new VirtualCurrencyStrings(..);
        return;
    }

    private VirtualCurrencyStrings() {
        new Object();
        return;
    }

}

