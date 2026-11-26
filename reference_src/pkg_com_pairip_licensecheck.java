// Package bundle: com.pairip.licensecheck (18 classes)

// ============================================================
// CLASS: com.pairip.licensecheck.ILicenseV2ResultListener
// ============================================================
package com.pairip.licensecheck;

public abstract class ILicenseV2ResultListener {
    public static final String DESCRIPTOR = "com.android.vending.licensing.ILicenseV2ResultListener";

    public abstract void verifyLicense(int p0, Bundle p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseActivity
// ============================================================
package com.pairip.licensecheck;

public class LicenseActivity extends Activity {
    public static final String ACTIVITY_TYPE_ARG_NAME = "activitytype";
    public static final String PAYWALL_INTENT_ARG_NAME = "paywallintent";
    private static final String TAG = "LicenseActivity";

    public static void $r8$lambda$N5_Pzpb-eSKmOONXn3Kn0QvMbys(LicenseActivity p0) {
        p0.lambda$showErrorDialog$0();
        return;
    }

    public static void $r8$lambda$fE_XZ7S0hhHsxQNTfy8mxeJ7kEU(LicenseActivity p0, DialogInterface p1, int p2) {
        p0.lambda$showErrorDialog$1(p1, p2);
        return;
    }

    public static void $r8$lambda$x-JmBIDmuVzGN23Wk7Dd1TBpzO0(LicenseActivity p0, PendingIntent p1) {
        p0.lambda$showPaywallAndCloseApp$0(p1);
        return;
    }

    public LicenseActivity() {
        new Activity();
        return;
    }

    private void closeApp() {
        if (if-eqz(LicenseClient.gracefulShutdownEnabled)) goto L_8;
        LicenseActivity.closeAllTasks();
      L_8:
        LicenseActivity.exitApp();
      L_b:
        return;
    }

    private void lambda$showErrorDialog$0() {
        new AlertDialog$Builder(this);
        new AlertDialog$Builder(..).setTitle("Something went wrong");
        AlertDialog$Builder.setTitle(..).setMessage("Check that Google Play is enabled on your device and that you're using an up-to-date version before opening the app. If the problem persists try reinstalling the app.");
        new LicenseActivity$$ExternalSyntheticLambda2(this);
        AlertDialog$Builder.setMessage(..).setPositiveButton("Close", new LicenseActivity$$ExternalSyntheticLambda2(..));
        AlertDialog$Builder.setCancelable(0);
        AlertDialog$Builder.show();
        Log.getStackTraceString(AlertDialog$Builder.setCancelable(..));
        new StringBuilder("Couldn't show the error dialog. ");
        new StringBuilder(..).append(Log.getStackTraceString(..));
        new StringBuilder(..).toString();
        Log.d("LicenseActivity", StringBuilder.toString(..));
      L_3d:
        return;
    }

    private void lambda$showErrorDialog$1(DialogInterface p0, int p1) {
        LicenseActivity.closeApp();
        return;
    }

    private void lambda$showPaywallAndCloseApp$0(PendingIntent p0) {
        if (if-lt(Build$VERSION.SDK_INT, 34)) goto L_17;
        ActivityOptions.makeBasic();
        ActivityOptions.makeBasic(..).setPendingIntentBackgroundActivityStartMode(1);
        ActivityOptions.toBundle();
        p0.send(ActivityOptions.toBundle(..));
      L_17:
        p0.send();
      L_1a:
        LicenseActivity.closeApp();
        LicenseActivity.logAndShowErrorDialog("Paywall intent unexpectedly cancelled.", p0);
      L_24:
        return;
    }

    private void logAndShowErrorDialog(String p0) {
        Log.e("LicenseActivity", p0);
        LicenseActivity.showErrorDialog();
        return;
    }

    private void logAndShowErrorDialog(String p0, Exception p1) {
        Log.getStackTraceString(p1);
        new StringBuilder();
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(" ");
        new StringBuilder(..).append(Log.getStackTraceString(..));
        new StringBuilder(..).toString();
        LicenseActivity.logAndShowErrorDialog(StringBuilder.toString(..));
        return;
    }

    private void showErrorDialog() {
        new LicenseActivity$$ExternalSyntheticLambda1(this);
        LicenseActivity.runOnUiThread(new LicenseActivity$$ExternalSyntheticLambda1(..));
        return;
    }

    private void showPaywallAndCloseApp() {
        LicenseActivity.getIntent();
        LicenseActivity.getIntent(..).getParcelableExtra("paywallintent");
        if (if-nez(Intent.getParcelableExtra(..))) goto L_14;
        LicenseActivity.logAndShowErrorDialog("Paywall intent is not provided.");
      L_14:
        new LicenseActivity$$ExternalSyntheticLambda0(this, "Paywall intent is not provided.");
        LicenseActivity.runOnUiThread(new LicenseActivity$$ExternalSyntheticLambda0(..));
      L_1c:
        return;
    }

    protected void closeAllTasks() {
        LicenseActivity.getSystemService("activity");
        if (if-eqz(LicenseActivity.getSystemService(..))) goto L_3d;
        LicenseActivity.getSystemService(..).getAppTasks();
        ActivityManager.getAppTasks(..).iterator();
      L_12:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        List.iterator(..).next();
        Iterator.next(..).finishAndRemoveTask();
        Iterator.next(..).getTaskInfo();
        new StringBuilder("Failed to gracefully clear task=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).toString();
        Log.e("LicenseActivity", StringBuilder.toString(..), v2);
      L_3c:
      L_3d:
        LicenseActivity.exitApp();
        return;
    }

    protected void exitApp() {
        LicenseActivity.finishAndRemoveTask();
        System.exit(0);
        return;
    }

    public void onStart() {
        Activity.onStart();
        LicenseActivity.getIntent();
        LicenseActivity.getIntent(..).getSerializableExtra("activitytype");
        Intent.getSerializableExtra(..).ordinal();
        if (if-eqz(LicenseActivity$ActivityType.ordinal(..))) goto L_1c;
        if (if-ne(LicenseActivity$ActivityType.ordinal(..), 1)) goto L_26;
        LicenseActivity.showErrorDialog();
      L_1c:
        LicenseActivity.showPaywallAndCloseApp();
        LicenseActivity.logAndShowErrorDialog("Couldn't process license activity correctly.", LicenseActivity$ActivityType.ordinal(..));
      L_26:
        return;
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseCheckException
// ============================================================
package com.pairip.licensecheck;

public final class LicenseCheckException extends Exception {
    public LicenseCheckException(String p0) {
        new Exception(p0);
        return;
    }

    public LicenseCheckException(String p0, Throwable p1) {
        new Exception(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseClient
// ============================================================
package com.pairip.licensecheck;

public class LicenseClient {
    private static final String BACKGROUND_SERVICE_INTERFACE_CLASS_NAME = "com.android.vending.licensing.IBackgroundLicensingService";
    private static final int ERROR_INVALID_PACKAGE_NAME = 3;
    private static final int EVENTUAL_SHUTDOWN_DELAY_MILLIS = 30000;
    private static final String EXTRA_END_CUSTOM_TRIAL = "end_custom_trial";
    private static final int FIRST_ISOLATED_UID = 99000;
    private static final int FLAG_RPC_CALL = 0;
    private static final int LAST_ISOLATED_UID = 99999;
    private static final int LICENSED = 0;
    private static final int MAX_RETRIES = 3;
    private static final int MILLIS_PER_SEC = 1000;
    private static final long MIN_TRIAL_END_INTERVAL_MILLIS = 3000L;
    private static final int NOT_LICENSED = 2;
    private static final String PAYLOAD_PAYWALL = "PAYWALL_INTENT";
    private static final int PER_USER_RANGE = 100000;
    private static final int REPEATED_CHECK_RETRY_DELAY_MILLIS = 300000;
    private static final int RETRY_DELAY_MILLIS = 2000;
    private static final String SERVICE_INTERFACE_CLASS_NAME = "com.android.vending.licensing.ILicensingService";
    private static final String SERVICE_PACKAGE = "com.android.vending";
    private static final String TAG = "LicenseClient";
    private static final int TRANSACTION_CHECK_LICENSE_V2 = 2;
    private static final int TRANSACTION_REPORT_SUCCESSFUL_LICENSE_CHECK = 3;
    protected static boolean backgroundLicensingServiceEnabled = true;
    protected static LicenseClient$ImmediateTaskExecutor backgroundRunner = null;
    protected static boolean customTrialEndTriggered = false;
    protected static boolean eventualShutdownEnabled = true;
    protected static Runnable exitAction = null;
    public static boolean gracefulShutdownEnabled = true;
    private static final Handler handler = null;
    private static LicenseClient instance = null;
    protected static long lastTrialEndElapsedRealtimeMillis = 0L;
    protected static LicenseClient$LicenseCheckState licenseCheckState = null;
    protected static String licensePubKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAxhJWXs6KrNvJhOM1Jzk8w0tkHsDomxjyjKW3NcvIu9FrFMdkcsMmf8EgtET4uOF+Poh3aZSTBjAojiZWL+FQGl5pmn945eF6IB5GdfEL8n/KQWOVB9Z08ejBfiJvF2ijvEaOcQINc0tjkFTgpUHRA2UYEAkxEF/D/slSwa6lY3ivcVu/6xYqSU/XyIFoOeZtuq0Ak9AKd8G2a47PDS8Ai7rcwvQLvnFZJ+qroz1zDcwyoQQz/cOaN1MHacCCfD+1KQ00l49IBl+SaxLzEHfDbqZrqXtc5le9DX7IyA4joQBjpD7p9JB9yLypx78EjXX9Ci+6bB3px+dqLJjy1w1IyQIDAQAB";
    protected static boolean localCheckEnabled = true;
    protected static LicenseClient$ImmediateTaskExecutor mainThreadRunner = null;
    protected static String packageName = "com.wispr.flowapp";
    protected static boolean repeatedCheckEnabled = true;
    protected static Bundle responsePayload;
    private final Context context;
    protected LicenseClient$DelayedTaskExecutor delayedTaskExecutor;
    protected boolean isBound;
    private long repeatedCheckStartElapsedRealtime;
    protected int retryNum;
    protected boolean waitingForRepeatedCheck;

    public static void $r8$lambda$8YRQpF8qc5JOZUcKq79QHnbGjYY(LicenseClient p0, RepeatedCheckMetadata p1) {
        p0.lambda$scheduleRepeatedLicenseCheck$0(p1);
        return;
    }

    public static void $r8$lambda$GS82Fij7VQePgSFog-s63-Rcyb0(LicenseClient p0) {
        p0.lambda$initializeLicenseCheck$0();
        return;
    }

    public static void $r8$lambda$gb-vmUiJUmqdCloCudVdY-igh7I(LicenseClient p0, IBinder p1) {
        p0.lambda$onServiceConnected$1(p1);
        return;
    }

    public static void $r8$lambda$nn58bl0tYjCXTurL0z1br2IkQ-g(LicenseClient p0, LicenseCheckException p1) {
        p0.lambda$handleError$0(p1);
        return;
    }

    public static void $r8$lambda$ot_XkRbEJeEFG1Hy-d3H6N4DX_I(LicenseClient p0, RepeatedCheckMetadata p1, Bundle p2) {
        p0.lambda$processResponse$0(p1, p2);
        return;
    }

    public static void $r8$lambda$q2q7YKfx3jIZHqiUNn7fQ55wwzI(LicenseClient p0, boolean p1) {
        p0.lambda$initializeLicenseCheck$1(p1);
        return;
    }

    public static void $r8$lambda$tB8S6FJPE8_x6-ohvmHs84x5lek(LicenseClient p0, boolean p1, LicenseCheckException p2, boolean p3) {
        p0.lambda$retryOrThrow$0(p1, p2, p3);
        return;
    }

    public static void $r8$lambda$x_INbtAE1cLJhbPOU3l3uRiKDN8(LicenseClient p0, boolean p1) {
        p0.lambda$retryOrThrow$1(p1);
        return;
    }

    public static void $r8$lambda$xzrAfByzooHDT9oIsgTdQvzthuE(LicenseClient p0, IBinder p1) {
        p0.lambda$onServiceConnected$0(p1);
        return;
    }

    static void -$$Nest$mprocessResponse(LicenseClient p0, int p1, Bundle p2) {
        p0.processResponse(p1, p2);
        return;
    }

    static <clinit>() {
        new LicenseClient$1();
        exitAction = new LicenseClient$1(..);
        licenseCheckState = LicenseClient$LicenseCheckState.CHECK_REQUIRED;
        new LicenseClient$$ExternalSyntheticLambda5();
        backgroundRunner = new LicenseClient$$ExternalSyntheticLambda5(..);
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        handler = new Handler(..);
        Objects.requireNonNull(new Handler(..));
        new LicenseClient$$ExternalSyntheticLambda6(new Handler(..));
        mainThreadRunner = new LicenseClient$$ExternalSyntheticLambda6(..);
        customTrialEndTriggered = 0;
        lastTrialEndElapsedRealtimeMillis = 0L;
        return;
    }

    public LicenseClient(Context p0) {
        new Object();
        new LicenseClient$DelayedTaskExecutorImpl(0);
        delayedTaskExecutor = new LicenseClient$DelayedTaskExecutorImpl(..);
        retryNum = 0;
        isBound = 0;
        waitingForRepeatedCheck = 0;
        repeatedCheckStartElapsedRealtime = 0L;
        context = p0;
        return;
    }

    private void bindToLicensingService(boolean p0) {
        LicenseClient.unbindFromLicensingService();
        if (if-eqz(p0)) goto L_8;
      L_8:
      L_a:
        Log.d("LicenseClient", "Connecting to the main licensing service...");
        if (if-eqz(p0)) goto L_14;
      L_14:
      L_16:
        new Intent("com.android.vending.licensing.ILicensingService");
        new Intent(..).setPackage("com.android.vending");
        Intent.setPackage(..).setAction("com.android.vending.licensing.ILicensingService");
        if (if-nez(p0)) goto L_30;
        LicenseClient.isLocalCheckPassed();
        if (if-nez(LicenseClient.isLocalCheckPassed(..))) goto L_30;
      L_30:
      L_31:
        context.bindService(Intent.setAction(..), this, 1);
        if (if-nez(Context.bindService(..))) goto L_48;
        String.concat("com.android.vending.licensing.ILicensingService");
        new LicenseCheckException(String.concat(..));
        LicenseClient.retryOrThrow(new LicenseCheckException(..), 1, p0);
      L_48:
        isBound = "Could not bind with the licensing service: ";
        String.concat(String.concat(..));
        new LicenseCheckException(String.concat(..), new LicenseCheckException(..));
        LicenseClient.retryOrThrow(new LicenseCheckException(..), 1, p0);
      L_5a:
        return;
    }

    public static void checkLicense(Context p0) {
        if (if-nez(p0)) goto L_a;
        Log.w("LicenseClient", "Cannot check license with null context.");
      L_a:
        LicenseClient.isIsolatedProcess();
        if (if-eqz(LicenseClient.isIsolatedProcess(..))) goto L_16;
        Log.i("LicenseClient", "Skipping license check in isolated process.");
      L_16:
        new LicenseClient$$ExternalSyntheticLambda7("Skipping license check in isolated process.");
        LicenseClient.mainThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda7(..));
      L_20:
        return;
    }

    private void checkLicenseInternal(IBinder p0) {
        if (if-nez(p0)) goto L_f;
        new LicenseCheckException("Received a null binder.");
        LicenseClient.retryOrThrow(new LicenseCheckException(..));
      L_f:
        new LicenseCheckException(..).getInterfaceDescriptor();
        IBinder.getInterfaceDescriptor(..).equals("com.android.vending.licensing.IBackgroundLicensingService");
        if (if-nez(String.equals(..))) goto L_6c;
        Log.d("LicenseClient", "Sending request to licensing service...");
        Parcel.obtain();
        Parcel.obtain();
        LicenseClient.populateInputDataForLicenseCheckV2(Parcel.obtain(..), new LicenseCheckException(..));
        new LicenseCheckException(..).transact(2, Parcel.obtain(..), Parcel.obtain(..), 0);
        if (if-nez(IBinder.transact(..))) goto L_57;
        new LicenseCheckException("Licensing service could not process request.");
        LicenseClient.handleError(new LicenseCheckException(..));
        new LicenseCheckException("Error when calling licensing service.", new LicenseCheckException(..));
        LicenseClient.handleError(new LicenseCheckException(..));
        new LicenseCheckException("Licensing service process died.", new LicenseCheckException(..));
        LicenseClient.retryOrThrow(new LicenseCheckException(..));
      L_57:
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        Log.d("LicenseClient", "Received a null binder.");
      L_60:
        return;
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        Log.d("LicenseClient", "Received a null binder.");
        throw this;
      L_6c:
        new LicenseCheckException("Background licensing service does not support full license check.");
        throw new LicenseCheckException(..);
    }

    static TrialStatus checkTrialStatus() {
        LicenseClient.isIsolatedProcess();
        if (if-eqz(LicenseClient.isIsolatedProcess(..))) goto L_10;
        Log.i("LicenseClient", "Skipping trial status check in isolated process.");
      L_10:
        LicenseClient.licenseCheckState.ordinal();
        if (if-eqz(LicenseClient$LicenseCheckState.ordinal(..))) goto L_31;
        if (if-eq(LicenseClient$LicenseCheckState.ordinal(..), 1)) goto L_2e;
        if (if-eq(LicenseClient$LicenseCheckState.ordinal(..), 2)) goto L_2e;
        if (if-eq(LicenseClient$LicenseCheckState.ordinal(..), 3)) goto L_2e;
        if (if-ne(LicenseClient$LicenseCheckState.ordinal(..), 4)) goto L_27;
      L_27:
        new RuntimeException(0, 0);
        throw new RuntimeException(..);
      L_2e:
      L_31:
      L_33:
        return TrialStatus.UNKNOWN;
    }

    private Intent createCloseAppIntentOrExitIfAppInBackground() {
        LicenseClient.isForeground();
        if (if-nez(LicenseClient.isForeground(..))) goto L_b;
        LicenseClient.exitAction.run();
      L_b:
        new Intent(context, LicenseActivity.class);
        if (if-eqz(LicenseClient.gracefulShutdownEnabled)) goto L_1e;
        new Intent(..).addFlags(0x10000);
      L_1e:
        new Intent(..).addFlags(0x4000000);
        new Intent(..).addFlags(32768);
      L_29:
        new Intent(..).addFlags(0x10000000);
        return new Intent(..);
    }

    private static ILicenseV2ResultListener createResultListener(LicenseClient p0) {
        new LicenseClient$2(p0);
        return new LicenseClient$2(..);
    }

    private static LicenseClient getInstance(Context p0) {
        if (if-nez(LicenseClient.instance)) goto L_e;
        new LicenseClient(p0);
        instance = new LicenseClient(..);
      L_e:
        return new LicenseClient(..);
      L_10:
        throw p0;
    }

    public static String getLicensePubKey() {
        return LicenseClient.licensePubKey;
    }

    private void handleError(LicenseCheckException p0) {
        new LicenseClient$$ExternalSyntheticLambda4(this, p0);
        LicenseClient.mainThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda4(..));
        return;
    }

    private void initiateFreshLicensingServiceConnection(boolean p0) {
        retryNum = 0;
        LicenseClient.bindToLicensingService(p0);
        return;
    }

    private boolean isForeground() {
        new ActivityManager$RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(new ActivityManager$RunningAppProcessInfo(..));
        if (if-gt(importance, 100)) goto L_10;
      L_10:
      L_11:
        return 0;
    }

    private static boolean isIsolatedProcess() {
        if (if-lt(Build$VERSION.SDK_INT, 28)) goto L_b;
        Process.isIsolated();
      L_b:
        Process.myUid();
        if (if-lt(Process.myUid(..), 99000)) goto L_1f;
        if (if-gt(Process.myUid(..), 99999)) goto L_1f;
      L_1f:
      L_20:
        return 0;
    }

    private static boolean isLocalCheckPassed() {
        LicenseClient.licenseCheckState.equals(LicenseClient$LicenseCheckState.LOCAL_CHECK_OK);
        if (if-nez(LicenseClient$LicenseCheckState.equals(..))) goto L_16;
        LicenseClient.licenseCheckState.equals(LicenseClient$LicenseCheckState.LOCAL_CHECK_REPORTED);
        if (if-nez(LicenseClient$LicenseCheckState.equals(..))) goto L_16;
      L_16:
      L_17:
        return 1;
    }

    static void lambda$checkLicense$0(Context p0) {
        LicenseClient.getInstance(p0);
        LicenseClient.getInstance(..).initializeLicenseCheck();
        return;
    }

    private void lambda$handleError$0(LicenseCheckException p0) {
        Log.getStackTraceString(p0);
        new StringBuilder("Error while checking license: ");
        new StringBuilder(..).append(Log.getStackTraceString(..));
        new StringBuilder(..).toString();
        Log.e("LicenseClient", StringBuilder.toString(..));
        LicenseClient.unbindFromLicensingService();
        LicenseClient.licenseCheckState.equals(LicenseClient$LicenseCheckState.FULL_CHECK_OK);
        if (if-nez(LicenseClient$LicenseCheckState.equals(..))) goto L_2d;
        LicenseClient.isLocalCheckPassed();
        if (if-nez(LicenseClient.isLocalCheckPassed(..))) goto L_2d;
        LicenseClient.startErrorDialogActivity();
      L_2d:
        return;
    }

    private void lambda$initializeLicenseCheck$0() {
        LicenseClient.performLocalInstallerCheck();
        new LicenseClient$$ExternalSyntheticLambda1(this, LicenseClient.performLocalInstallerCheck(..));
        LicenseClient.mainThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda1(..));
        return;
    }

    private void lambda$initializeLicenseCheck$1(boolean p0) {
        if (if-eqz(p0)) goto L_c;
        licenseCheckState = LicenseClient$LicenseCheckState.LOCAL_CHECK_OK;
        if (if-eqz(LicenseClient.backgroundLicensingServiceEnabled)) goto L_c;
      L_c:
      L_d:
        LicenseClient.initiateFreshLicensingServiceConnection(0);
        return;
    }

    private void lambda$onServiceConnected$0(IBinder p0) {
        LicenseClient.checkLicenseInternal(p0);
        new LicenseCheckException("Error when getting interface descriptor.", p0);
        LicenseClient.handleError(new LicenseCheckException(..));
        LicenseClient.handleError(p0);
      L_14:
        return;
    }

    private void lambda$onServiceConnected$1(IBinder p0) {
        LicenseClient.reportSuccessfulLicenseCheck(p0);
        Log.getStackTraceString(p0);
        new StringBuilder("Error while reporting license check: ");
        new StringBuilder(..).append(Log.getStackTraceString(..));
        new StringBuilder(..).toString();
        Log.e("LicenseClient", StringBuilder.toString(..));
        new LicenseClient$$ExternalSyntheticLambda0(this);
        LicenseClient.mainThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda0(..));
      L_26:
        return;
    }

    private void lambda$processResponse$0(RepeatedCheckMetadata p0, Bundle p1) {
        if (if-eqz(p0)) goto L_10;
        licenseCheckState = LicenseClient$LicenseCheckState.REPEATED_CHECK_REQUIRED;
        LicenseClient.getElapsedRealtimeMillis();
        repeatedCheckStartElapsedRealtime = LicenseClient.getElapsedRealtimeMillis(..);
        LicenseClient.scheduleRepeatedLicenseCheck(p0);
      L_10:
        licenseCheckState = LicenseClient$LicenseCheckState.FULL_CHECK_OK;
      L_14:
        responsePayload = p1;
        return;
    }

    static void lambda$reportSuccessfulLicenseCheck$0() {
        licenseCheckState = LicenseClient$LicenseCheckState.LOCAL_CHECK_REPORTED;
        return;
    }

    private void lambda$retryOrThrow$0(boolean p0, LicenseCheckException p1, boolean p2) {
        LicenseClient.unbindFromLicensingService();
        if (if-ge(retryNum, 3)) goto L_3d;
        retryNum = retryNum;
        new LicenseClient$$ExternalSyntheticLambda13(this, p0);
        delayedTaskExecutor.schedule(new LicenseClient$$ExternalSyntheticLambda13(..), 2000L, v4);
        Integer.valueOf(retryNum);
        if (if-nez(p1)) goto L_25;
      L_25:
        p1.getMessage();
      L_29:
        Long.valueOf(2L, delayedTaskExecutor);
        String.format("Retry #%d. License check failed with error '%s'. Next try in %ds...", v5);
        Log.d("LicenseClient", String.format(..));
      L_3d:
        if (if-eqz(delayedTaskExecutor)) goto L_55;
        String.valueOf(Long.valueOf(..));
        new StringBuilder("Retry limit reached for: ");
        new StringBuilder(..).append(String.valueOf(..));
        new StringBuilder(..).toString();
        Log.e("LicenseClient", StringBuilder.toString(..));
      L_55:
        StringBuilder.toString(..).handleError("Retry limit reached for: ");
      L_58:
        return;
    }

    private void lambda$retryOrThrow$1(boolean p0) {
        LicenseClient.bindToLicensingService(p0);
        return;
    }

    private void lambda$scheduleRepeatedLicenseCheck$0(RepeatedCheckMetadata p0) {
        LicenseClient.getElapsedRealtimeMillis();
        LicenseClient.getCurrentTimeMillis();
        p0.getTimeToRetryMillis();
        if (if-gez(LicenseClient.getCurrentTimeMillis(..))) goto L_26;
        p0.getDurationToRetryMillis();
        if (if-gez(LicenseClient.getElapsedRealtimeMillis(..))) goto L_26;
        Log.d("LicenseClient", "Repeated license check is rescheduled.");
        LicenseClient.scheduleRepeatedLicenseCheck(p0);
      L_26:
        waitingForRepeatedCheck = 0;
        LicenseClient.initiateFreshLicensingServiceConnection(0);
      L_2c:
        return;
    }

    static void lambda$static$0(Runnable p0) {
        new Thread(p0);
        new Thread(..).start();
        return;
    }

    static void lambda$stopTrial$0(Context p0) {
        LicenseClient.getInstance(p0);
        LicenseClient.getInstance(..).handleTrialEnd();
        return;
    }

    private boolean performLocalInstallerCheck() {
        if (if-ge(Build$VERSION.SDK_INT, 30)) goto L_f;
        Log.i("LicenseClient", "Local install check bypassed due to old SDK version.");
      L_f:
        context.getPackageManager();
        if (if-nez(Context.getPackageManager(..))) goto L_1d;
        Log.i("LicenseClient", "Local install check bypassed due to package manager not found.");
      L_1d:
        PackageManager.getPackageInfo(LicenseClient.packageName, 0);
        if (if-eqz(PackageManager.getPackageInfo(..))) goto L_5f;
        if (if-eqz(applicationInfo)) goto L_5f;
        if (if-nez(applicationInfo)) goto L_58;
        if (if-nez(flags)) goto L_58;
        PackageManager.getInstallSourceInfo(LicenseClient.packageName);
        if (if-nez(PackageManager.getInstallSourceInfo(..))) goto L_44;
        Log.i("LicenseClient", "Local install check bypassed due to install source info not found.");
      L_44:
        InstallSourceInfo.getInstallingPackageName();
        if (if-eqz(InstallSourceInfo.getInstallingPackageName(..))) goto L_52;
        String.equals("com.android.vending");
        if (if-nez(String.equals(..))) goto L_5d;
      L_52:
        Log.i("LicenseClient", "Local install check failed due to wrong installer.");
      L_58:
        Log.i("LicenseClient", "Local install check passed due to system app.");
      L_5d:
      L_5f:
        Log.i("LicenseClient", "Local install check bypassed due to app package info not found.");
        Log.w("LicenseClient", "Could not obtain package info for local installer check.", "Local install check bypassed due to app package info not found.");
      L_6b:
        return 1;
    }

    private void populateInputDataForLicenseCheckV2(Parcel p0, IBinder p1) {
        p1.getInterfaceDescriptor();
        p0.writeInterfaceToken(IBinder.getInterfaceDescriptor(..));
        p0.writeString(LicenseClient.packageName);
        LicenseClient.createResultListener(this);
        ILicenseV2ResultListener.asBinder();
        p0.writeStrongBinder(ILicenseV2ResultListener.asBinder(..));
        new Bundle();
        if (if-eqz(LicenseClient.customTrialEndTriggered)) goto L_26;
        new Bundle(..).putBoolean("end_custom_trial", 1);
      L_26:
        new Bundle(..).isEmpty();
        if (if-nez(Bundle.isEmpty(..))) goto L_34;
        p0.writeInt(1);
        new Bundle(..).writeToParcel(p0, 0);
      L_34:
        p0.writeInt(0);
      L_37:
        return;
    }

    private void populateInputDataForReportAutoVerifiedLicense(Parcel p0, IBinder p1) {
        p1.getInterfaceDescriptor();
        p0.writeInterfaceToken(IBinder.getInterfaceDescriptor(..));
        p0.writeString(LicenseClient.packageName);
        p0.writeInt(0);
        return;
    }

    private void processResponse(int p0, Bundle p1) {
        if (if-eq(p0, 3)) goto L_50;
        if (if-nez(p0)) goto L_26;
        LicenseResponseHelper.validateResponse(p1, LicenseClient.packageName);
        Log.i("LicenseClient", "License check succeeded.");
        if (if-eqz(LicenseClient.repeatedCheckEnabled)) goto L_1a;
        LicenseResponseHelper.getRepeatedCheckMetadata(p1);
      L_1a:
      L_1b:
        new LicenseClient$$ExternalSyntheticLambda11(this, 0, p1);
        LicenseClient.mainThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda11(..));
      L_26:
        if (if-ne(0, 2)) goto L_3c;
        p1.getParcelable("PAYWALL_INTENT");
        LicenseClient.startPaywallActivity(Bundle.getParcelable(..));
      L_34:
        new LicenseClient$$ExternalSyntheticLambda0(this);
      L_3c:
        Integer.valueOf(LicenseClient.mainThreadRunner);
        String.format("Unexpected response code %d received.", v3);
        new LicenseCheckException(String.format(..));
        throw new LicenseCheckException(..);
      L_50:
        new LicenseCheckException("Request package name invalid.");
        throw new LicenseCheckException(..);
        LicenseClient.handleError(new LicenseCheckException(..));
        new LicenseClient$$ExternalSyntheticLambda0(this);
      L_63:
        LicenseClient.mainThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda0(..));
        return;
        new LicenseClient$$ExternalSyntheticLambda0(this);
        LicenseClient.mainThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda0(..));
        throw LicenseClient.mainThreadRunner;
    }

    private void retryOrThrow(LicenseCheckException p0) {
        LicenseClient.retryOrThrow(p0, 0, 0);
        return;
    }

    private void retryOrThrow(LicenseCheckException p0, boolean p1, boolean p2) {
        new LicenseClient$$ExternalSyntheticLambda2(this, p2, p0, p1);
        LicenseClient.mainThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda2(..));
        return;
    }

    private void scheduleAppShutdown() {
        if (if-eqz(LicenseClient.eventualShutdownEnabled)) goto L_d;
        delayedTaskExecutor.schedule(LicenseClient.exitAction, 30000L, v2);
      L_d:
        return;
    }

    private void scheduleRepeatedLicenseCheck(RepeatedCheckMetadata p0) {
        LicenseClient.getCurrentTimeMillis();
        p0.getDurationToRetryMillis();
        p0.getTimeToRetryMillis();
        Math.max(0L, v1, RepeatedCheckMetadata.getTimeToRetryMillis(..), v5);
        Math.min(RepeatedCheckMetadata.getDurationToRetryMillis(..), v3, Math.max(..), v1);
        Math.min(Math.min(..), v1, 300000L, v3);
        if (if-nez(waitingForRepeatedCheck)) goto L_25;
        waitingForRepeatedCheck = 1;
      L_25:
        new LicenseClient$$ExternalSyntheticLambda14(this, p0);
        delayedTaskExecutor.schedule(new LicenseClient$$ExternalSyntheticLambda14(..), Math.min(..), v1);
        Long.valueOf(Math.min(..), v1);
        String.format("Repeated license check is scheduled in %d ms...", v6);
        Log.d("LicenseClient", String.format(..));
        return;
    }

    private void startErrorDialogActivity() {
        LicenseClient.createCloseAppIntentOrExitIfAppInBackground();
        Intent.putExtra("activitytype", LicenseActivity$ActivityType.ERROR_DIALOG);
        LicenseClient.scheduleAppShutdown();
        context.startActivity(LicenseClient.createCloseAppIntentOrExitIfAppInBackground(..));
        return;
    }

    private void startPaywallActivity(PendingIntent p0) {
        LicenseClient.createCloseAppIntentOrExitIfAppInBackground();
        Intent.putExtra("paywallintent", p0);
        Intent.putExtra("activitytype", LicenseActivity$ActivityType.PAYWALL);
        LicenseClient.scheduleAppShutdown();
        context.startActivity(LicenseClient.createCloseAppIntentOrExitIfAppInBackground(..));
        return;
    }

    static void stopTrial(Context p0) {
        if (if-nez(p0)) goto L_a;
        Log.w("LicenseClient", "Cannot trigger trial end with null context.");
      L_a:
        LicenseClient.isIsolatedProcess();
        if (if-eqz(LicenseClient.isIsolatedProcess(..))) goto L_16;
        Log.i("LicenseClient", "Skipping trial end in isolated process.");
      L_16:
        new LicenseClient$$ExternalSyntheticLambda3("Skipping trial end in isolated process.");
        LicenseClient.mainThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda3(..));
      L_20:
        return;
    }

    protected long getCurrentTimeMillis() {
        System.currentTimeMillis();
        return System.currentTimeMillis(..);
    }

    protected long getElapsedRealtimeMillis() {
        SystemClock.elapsedRealtime();
        return SystemClock.elapsedRealtime(..);
    }

    protected void handleTrialEnd() {
        LicenseClient.getElapsedRealtimeMillis();
        if (if-lez(LicenseClient.lastTrialEndElapsedRealtimeMillis)) goto L_28;
        if (if-gez(LicenseClient.lastTrialEndElapsedRealtimeMillis)) goto L_28;
        Long.valueOf(v4, v5);
        String.format("Trial end trigger throttled. Ignoring request (sent %d ms ago).", v8);
        Log.w("LicenseClient", String.format(..));
      L_28:
        Log.i("LicenseClient", "Trial end event triggered; initiating full license check.");
        lastTrialEndElapsedRealtimeMillis = "Trial end trigger throttled. Ignoring request (sent %d ms ago).";
        customTrialEndTriggered = 1;
        licenseCheckState = LicenseClient$LicenseCheckState.CHECK_REQUIRED;
        waitingForRepeatedCheck = 0;
        String.format(..).initiateFreshLicensingServiceConnection(0);
      L_3c:
        return;
    }

    public void initializeLicenseCheck() {
        LicenseClient.licenseCheckState.ordinal();
        if (if-eqz(LicenseClient$LicenseCheckState.ordinal(..))) goto L_20;
        if (if-eq(LicenseClient$LicenseCheckState.ordinal(..), 1)) goto L_13;
        if (if-ne(LicenseClient$LicenseCheckState.ordinal(..), 4)) goto L_36;
        LicenseClient.initiateFreshLicensingServiceConnection(0);
      L_13:
        LicenseResponseHelper.validateResponse(LicenseClient.responsePayload, LicenseClient.packageName);
        LicenseClient.handleError(LicenseClient.responsePayload);
      L_20:
        if (if-eqz(LicenseClient.localCheckEnabled)) goto L_33;
        if (if-nez(LicenseClient.customTrialEndTriggered)) goto L_33;
        new LicenseClient$$ExternalSyntheticLambda8(this);
        LicenseClient.backgroundRunner.run(new LicenseClient$$ExternalSyntheticLambda8(..));
      L_33:
        LicenseClient.initiateFreshLicensingServiceConnection(new LicenseClient$$ExternalSyntheticLambda8(..));
      L_36:
        return;
    }

    public void onServiceConnected(ComponentName p0, IBinder p1) {
        Log.d("LicenseClient", "Connected to the licensing service.");
        LicenseClient.licenseCheckState.ordinal();
        if (if-eqz(LicenseClient$LicenseCheckState.ordinal(..))) goto L_2b;
        if (if-eq(LicenseClient$LicenseCheckState.ordinal(..), 1)) goto L_27;
        if (if-eq(LicenseClient$LicenseCheckState.ordinal(..), 2)) goto L_1c;
        if (if-eq(LicenseClient$LicenseCheckState.ordinal(..), 3)) goto L_27;
        if (if-eq(LicenseClient$LicenseCheckState.ordinal(..), 4)) goto L_2b;
      L_1c:
        new LicenseClient$$ExternalSyntheticLambda10(this, p1);
        LicenseClient.backgroundRunner.run(new LicenseClient$$ExternalSyntheticLambda10(..));
      L_27:
        LicenseClient.unbindFromLicensingService();
      L_2b:
        new LicenseClient$$ExternalSyntheticLambda9(this, p1);
        LicenseClient.backgroundRunner.run(new LicenseClient$$ExternalSyntheticLambda9(..));
      L_35:
        return;
    }

    public void onServiceDisconnected(ComponentName p0) {
        isBound = 0;
        LicenseClient.licenseCheckState.equals(LicenseClient$LicenseCheckState.REPEATED_CHECK_REQUIRED);
        if (if-eqz(LicenseClient$LicenseCheckState.equals(..))) goto L_19;
        if (if-eqz(waitingForRepeatedCheck)) goto L_19;
        Log.d("LicenseClient", "Ignoring service disconnection in REPEATED_CHECK_REQUIRED state.");
      L_19:
        Log.w("LicenseClient", "Unexpectedly disconnected from the licensing service.");
        LicenseClient.isLocalCheckPassed();
        if (if-eqz(LicenseClient.isLocalCheckPassed(..))) goto L_29;
        if (if-eqz(LicenseClient.backgroundLicensingServiceEnabled)) goto L_29;
      L_29:
        new LicenseCheckException("Licensing service unexpectedly disconnected.");
        LicenseClient.retryOrThrow(new LicenseCheckException(..), LicenseClient.isLocalCheckPassed(..), 1);
      L_33:
        return;
    }

    public void reportSuccessfulLicenseCheck(IBinder p0) {
        if (if-nez(p0)) goto L_14;
        new LicenseCheckException("Received a null binder.");
        LicenseClient.retryOrThrow(new LicenseCheckException(..), 1, LicenseClient.backgroundLicensingServiceEnabled);
      L_14:
        Log.d("LicenseClient", "Sending request to license reporting service...");
        Parcel.obtain();
        Parcel.obtain();
        LicenseClient.populateInputDataForReportAutoVerifiedLicense(Parcel.obtain(..), new LicenseCheckException(..));
        new LicenseCheckException(..).transact(3, Parcel.obtain(..), Parcel.obtain(..), 0);
        if (if-nez(IBinder.transact(..))) goto L_34;
        Log.e("LicenseClient", "Error sending request to license reporting service.");
      L_34:
        new LicenseClient$$ExternalSyntheticLambda12();
        LicenseClient.mainThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda12(..));
      L_3e:
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        new LicenseClient$$ExternalSyntheticLambda0(this);
        String.valueOf(LicenseClient.mainThreadRunner);
        new StringBuilder(new LicenseClient$$ExternalSyntheticLambda0(..));
        new StringBuilder(..).append(String.valueOf(..));
        new StringBuilder(..).toString();
        Log.e("LicenseClient", StringBuilder.toString(..));
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        new LicenseClient$$ExternalSyntheticLambda0(this);
        new LicenseCheckException("Licensing service process died.", LicenseClient.mainThreadRunner);
        LicenseClient.retryOrThrow(new LicenseCheckException(..), new StringBuilder(..), LicenseClient.backgroundLicensingServiceEnabled);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        new LicenseClient$$ExternalSyntheticLambda0(this);
      L_88:
        LicenseClient.mainThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda0(..));
        Log.d("LicenseClient", LicenseClient.backgroundLicensingServiceEnabled);
      L_8e:
        return;
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        new LicenseClient$$ExternalSyntheticLambda0(this);
        LicenseClient.mainThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda0(..));
        Log.d("LicenseClient", LicenseClient.backgroundLicensingServiceEnabled);
        throw LicenseClient.mainThreadRunner;
    }

    protected void unbindFromLicensingService() {
        if (if-eqz(isBound)) goto L_15;
        isBound = 0;
        context.unbindService(this);
        Log.e("LicenseClient", "Failed to unbind from licensing service.", this);
      L_15:
        return;
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseClient-IA
// ============================================================
package com.pairip.licensecheck;

public final class LicenseClient-IA {
}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseContentProvider
// ============================================================
package com.pairip.licensecheck;

public class LicenseContentProvider extends ContentProvider {
    public LicenseContentProvider() {
        new ContentProvider();
        return;
    }

    public int delete(Uri p0, String p1, String[] p2) {
        new UnsupportedOperationException("Delete is not supported ");
        throw new UnsupportedOperationException(..);
    }

    public String getType(Uri p0) {
        new UnsupportedOperationException("GetType is not supported ");
        throw new UnsupportedOperationException(..);
    }

    public Uri insert(Uri p0, ContentValues p1) {
        new UnsupportedOperationException("Insert is not supported ");
        throw new UnsupportedOperationException(..);
    }

    public boolean onCreate() {
        LicenseContentProvider.getContext();
        LicenseClient.checkLicense(LicenseContentProvider.getContext(..));
        return 1;
    }

    public Cursor query(Uri p0, String[] p1, String p2, String[] p3, String p4) {
        new UnsupportedOperationException("Query is not supported ");
        throw new UnsupportedOperationException(..);
    }

    public int update(Uri p0, ContentValues p1, String p2, String[] p3) {
        new UnsupportedOperationException("Update is not supported ");
        throw new UnsupportedOperationException(..);
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseResponseHelper
// ============================================================
package com.pairip.licensecheck;

public class LicenseResponseHelper {
    private static final String KEY_FACTORY_ALGORITHM = "RSA";
    private static final String PAYLOAD_LICENSE_DATA = "LICENSE_DATA";
    private static final String PAYLOAD_PACKAGE_NAME = "packageName";
    private static final String PAYLOAD_REPEATED_CHECK_DURATION_TO_RETRY_MILLIS = "repeatedCheckDurationToRetryMillis";
    private static final String PAYLOAD_REPEATED_CHECK_TIME_TO_RETRY_MILLIS = "repeatedCheckTimeToRetryMillis";
    private static final String SIGNATURE_ALGORITHM = "SHA256withRSA";
    private static final Charset UTF_8;

    static <clinit>() {
        Charset.forName("UTF-8");
        UTF_8 = Charset.forName(..);
        return;
    }

    private LicenseResponseHelper() {
        new Object();
        return;
    }

    private static JSONObject base64ToJson(String p0) {
        Base64.decode(p0, 8);
        new String(Base64.decode(..), LicenseResponseHelper.UTF_8);
        new JSONObject(new String(..));
        return new JSONObject(..);
      L_16:
        new LicenseCheckException("Invalid response", new JSONObject(..));
        throw new LicenseCheckException(..);
    }

    private static String[] getJwsPartsForLicenseData(Bundle p0) {
        p0.getString("LICENSE_DATA");
        if (if-eqz(Bundle.getString(..))) goto L_1c;
        Bundle.getString(..).split("\\.", -1);
        if (if-ne("\\.", 3)) goto L_16;
        return String.split(..);
      L_16:
        new LicenseCheckException("Invalid response");
        throw new LicenseCheckException(..);
      L_1c:
        new LicenseCheckException("Invalid response");
        throw new LicenseCheckException(..);
    }

    private static PublicKey getPublicKey() {
        LicenseClient.getLicensePubKey();
        Base64.decode(LicenseClient.getLicensePubKey(..), 0);
        KeyFactory.getInstance("RSA");
        new X509EncodedKeySpec(Base64.decode(..));
        KeyFactory.getInstance(..).generatePublic(new X509EncodedKeySpec(..));
        return KeyFactory.generatePublic(..);
        new LicenseCheckException("Could not create key specification from the public key", KeyFactory.generatePublic(..));
        throw new LicenseCheckException(..);
        new LicenseCheckException("Could not decode public key", KeyFactory.generatePublic(..));
        throw new LicenseCheckException(..);
        String.format("%s algorithm not found on device", LicenseCheckException.<init>(..));
        new LicenseCheckException(String.format(..), new LicenseCheckException(..));
        throw new LicenseCheckException(..);
    }

    public static RepeatedCheckMetadata getRepeatedCheckMetadata(Bundle p0) {
        LicenseResponseHelper.getJwsPartsForLicenseData(p0);
        LicenseResponseHelper.base64ToJson(LicenseResponseHelper.getJwsPartsForLicenseData(..));
        JSONObject.has("repeatedCheckDurationToRetryMillis");
        if (if-eqz(JSONObject.has(..))) goto L_29;
        JSONObject.has("repeatedCheckTimeToRetryMillis");
        if (if-eqz(JSONObject.has(..))) goto L_29;
        JSONObject.getLong("repeatedCheckDurationToRetryMillis");
        JSONObject.getLong("repeatedCheckTimeToRetryMillis");
        new RepeatedCheckMetadata(JSONObject.getLong(..), JSONObject.has(..), JSONObject.getLong(..), v4);
      L_29:
      L_2a:
        return 0;
        new LicenseCheckException("Invalid repeated check payload", 0);
        throw new LicenseCheckException(..);
        new LicenseCheckException("Could not decode json", 0);
        throw new LicenseCheckException(..);
    }

    public static void validateResponse(Bundle p0, String p1) {
        LicenseResponseHelper.getJwsPartsForLicenseData(p0);
        LicenseResponseHelper.base64ToJson(v1);
        LicenseResponseHelper.base64ToJson(v3);
        new StringBuilder();
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(".");
        new StringBuilder(..).append(LicenseResponseHelper.getJwsPartsForLicenseData(..));
        new StringBuilder(..).toString();
        JSONObject.getString("alg");
        JSONObject.getString(..).equals("RS256");
        if (if-eqz(String.equals(..))) goto L_59;
        LicenseResponseHelper.getPublicKey();
        LicenseResponseHelper.verifySignature(StringBuilder.toString(..), 2, "SHA256withRSA", LicenseResponseHelper.getPublicKey(..));
        JSONObject.getString("packageName");
        JSONObject.getString(..).equals(p1);
        if (if-eqz(String.equals(..))) goto L_51;
        return;
      L_51:
        new LicenseCheckException("Package name doesn't match.");
        throw new LicenseCheckException(..);
      L_59:
        new LicenseCheckException("Response must be signed with RS256 algorithm.");
        throw new LicenseCheckException(..);
        new LicenseCheckException("Could not decode json", new LicenseCheckException(..));
        throw new LicenseCheckException(..);
    }

    private static void verifySignature(String p0, String p1, String p2, PublicKey p3) {
        Signature.getInstance(p2);
        Signature.getInstance(..).initVerify(p3);
        p0.getBytes(LicenseResponseHelper.UTF_8);
        Signature.getInstance(..).update(String.getBytes(..));
        Base64.decode(p1, 8);
        Signature.getInstance(..).verify(Base64.decode(..));
        if (if-eqz(Signature.verify(..))) goto L_1d;
        return;
      L_1d:
        new LicenseCheckException("Signature verification failed.");
        throw new LicenseCheckException(..);
        new LicenseCheckException("Could not base64 decode returned signature", new LicenseCheckException(..));
        throw new LicenseCheckException(..);
        new LicenseCheckException("Could not parse returned signature.", new LicenseCheckException(..));
        throw new LicenseCheckException(..);
        new LicenseCheckException("Could not sign data with the public key", new LicenseCheckException(..));
        throw new LicenseCheckException(..);
        String.format("Could not find %s algorithm on the device", LicenseCheckException.<init>(..));
        new LicenseCheckException(String.format(..), new LicenseCheckException(..));
        throw new LicenseCheckException(..);
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.RepeatedCheckMetadata
// ============================================================
package com.pairip.licensecheck;

public class RepeatedCheckMetadata {
    private final long durationToRetryMillis;
    private final long timeToRetryMillis;

    public RepeatedCheckMetadata(long p0, long p1) {
        new Object();
        if (if-lez(v2)) goto L_1a;
        if (if-lez(0L)) goto L_12;
        durationToRetryMillis = p0;
        timeToRetryMillis = p1;
        return;
      L_12:
        new IllegalArgumentException("Time to retry must be positive.");
        throw new IllegalArgumentException(..);
      L_1a:
        new IllegalArgumentException("Duration to retry must be positive.");
        throw new IllegalArgumentException(..);
    }

    public long getDurationToRetryMillis() {
        return durationToRetryMillis;
    }

    public long getTimeToRetryMillis() {
        return timeToRetryMillis;
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.TrialClient
// ============================================================
package com.pairip.licensecheck;

public final class TrialClient {
    private TrialClient() {
        new Object();
        return;
    }

    public static int checkTrialStatus(Context p0) {
        Objects.requireNonNull(p0, "Context must not be null.");
        LicenseClient.checkTrialStatus();
        LicenseClient.checkTrialStatus(..).getStatusCode();
        return TrialStatus.getStatusCode(..);
    }

    public static void stopTrial(Context p0) {
        LicenseClient.stopTrial(p0);
        return;
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.TrialStatus
// ============================================================
package com.pairip.licensecheck;

public final class TrialStatus extends Enum {
    private static final TrialStatus[] $VALUES;
    public static final TrialStatus NOT_UNDER_TRIAL;
    public static final TrialStatus UNDER_TRIAL;
    public static final TrialStatus UNKNOWN;
    private final int statusCode;

    private static TrialStatus[] $values() {
        return v0;
    }

    static <clinit>() {
        new TrialStatus("UNKNOWN", 0, 0);
        UNKNOWN = new TrialStatus(..);
        new TrialStatus("UNDER_TRIAL", 1, 1);
        UNDER_TRIAL = new TrialStatus(..);
        new TrialStatus("NOT_UNDER_TRIAL", 2, 2);
        NOT_UNDER_TRIAL = new TrialStatus(..);
        TrialStatus.$values();
        $VALUES = TrialStatus.$values(..);
        return;
    }

    private TrialStatus(String p0, int p1, int p2) {
        new Enum(p0, p1);
        statusCode = p2;
        return;
    }

    public static TrialStatus valueOf(String p0) {
        Enum.valueOf(TrialStatus.class, p0);
        return Enum.valueOf(..);
    }

    public static TrialStatus[] values() {
        TrialStatus.$VALUES.clone();
        return TrialStatus[].clone(..);
    }

    public int getStatusCode() {
        return statusCode;
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.ILicenseV2ResultListener$Stub
// ============================================================
package com.pairip.licensecheck;

public abstract class ILicenseV2ResultListener$Stub extends Binder {
    static final int TRANSACTION_VERIFY_LICENSE = 1;

    public ILicenseV2ResultListener$Stub() {
        new Binder();
        new Binder(..).attachInterface(new Binder(..), "com.android.vending.licensing.ILicenseV2ResultListener");
        return;
    }

    private static Object readTypedObject(Parcel p0, Parcelable$Creator p1) {
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_b;
        p1.createFromParcel(p0);
      L_b:
      L_c:
        return 0;
    }

    public IBinder asBinder() {
        return this;
    }

    public boolean onTransact(int p0, Parcel p1, Parcel p2, int p3) {
        if (if-lt(p0, 1)) goto L_d;
        if (if-gt(p0, 16777215)) goto L_d;
        p1.enforceInterface("com.android.vending.licensing.ILicenseV2ResultListener");
      L_d:
        if (if-eq(p0, 1)) goto L_1d;
        if (if-eq(p0, 1598968902)) goto L_19;
        Binder.onTransact(p0, p1, p2, p3);
      L_19:
        p2.writeString("com.android.vending.licensing.ILicenseV2ResultListener");
      L_1d:
        p1.readInt();
        ILicenseV2ResultListener$Stub.readTypedObject(p1, Bundle.CREATOR);
        ILicenseV2ResultListener$Stub.verifyLicense(Parcel.readInt(..), ILicenseV2ResultListener$Stub.readTypedObject(..));
      L_2c:
        return Binder.onTransact(..);
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseActivity$ActivityType
// ============================================================
package com.pairip.licensecheck;

public final class LicenseActivity$ActivityType extends Enum {
    private static final LicenseActivity$ActivityType[] $VALUES;
    public static final LicenseActivity$ActivityType ERROR_DIALOG;
    public static final LicenseActivity$ActivityType PAYWALL;

    private static LicenseActivity$ActivityType[] $values() {
        return v0;
    }

    static <clinit>() {
        new LicenseActivity$ActivityType("PAYWALL", 0);
        PAYWALL = new LicenseActivity$ActivityType(..);
        new LicenseActivity$ActivityType("ERROR_DIALOG", 1);
        ERROR_DIALOG = new LicenseActivity$ActivityType(..);
        LicenseActivity$ActivityType.$values();
        $VALUES = LicenseActivity$ActivityType.$values(..);
        return;
    }

    private LicenseActivity$ActivityType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static LicenseActivity$ActivityType valueOf(String p0) {
        Enum.valueOf(LicenseActivity$ActivityType.class, p0);
        return Enum.valueOf(..);
    }

    public static LicenseActivity$ActivityType[] values() {
        LicenseActivity$ActivityType.$VALUES.clone();
        return LicenseActivity$ActivityType[].clone(..);
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseClient$1
// ============================================================
package com.pairip.licensecheck;

class LicenseClient$1 {
    LicenseClient$1() {
        new Object();
        return;
    }

    public void run() {
        System.exit(0);
        return;
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseClient$2
// ============================================================
package com.pairip.licensecheck;

class LicenseClient$2 extends ILicenseV2ResultListener$Stub {
    final LicenseClient val$client;

    LicenseClient$2(LicenseClient p0) {
        val$client = p0;
        new ILicenseV2ResultListener$Stub();
        return;
    }

    public void verifyLicense(int p0, Bundle p1) {
        LicenseClient.-$$Nest$mprocessResponse(val$client, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseClient$DelayedTaskExecutor
// ============================================================
package com.pairip.licensecheck;

public abstract class LicenseClient$DelayedTaskExecutor {
    public abstract void schedule(Runnable p0, long p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseClient$DelayedTaskExecutorImpl
// ============================================================
package com.pairip.licensecheck;

class LicenseClient$DelayedTaskExecutorImpl {
    private final Handler handler;

    private LicenseClient$DelayedTaskExecutorImpl() {
        new Object();
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        handler = new Handler(..);
        return;
    }

    LicenseClient$DelayedTaskExecutorImpl(LicenseClient-IA p0) {
        new LicenseClient$DelayedTaskExecutorImpl();
        return;
    }

    public void schedule(Runnable p0, long p1) {
        handler.postDelayed(p0, p1, v3);
        return;
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseClient$ImmediateTaskExecutor
// ============================================================
package com.pairip.licensecheck;

public abstract class LicenseClient$ImmediateTaskExecutor {
    public abstract void run(Runnable p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.pairip.licensecheck.LicenseClient$LicenseCheckState
// ============================================================
package com.pairip.licensecheck;

public final class LicenseClient$LicenseCheckState extends Enum {
    private static final LicenseClient$LicenseCheckState[] $VALUES;
    public static final LicenseClient$LicenseCheckState CHECK_REQUIRED;
    public static final LicenseClient$LicenseCheckState FULL_CHECK_OK;
    public static final LicenseClient$LicenseCheckState LOCAL_CHECK_OK;
    public static final LicenseClient$LicenseCheckState LOCAL_CHECK_REPORTED;
    public static final LicenseClient$LicenseCheckState REPEATED_CHECK_REQUIRED;

    private static LicenseClient$LicenseCheckState[] $values() {
        return v0;
    }

    static <clinit>() {
        new LicenseClient$LicenseCheckState("CHECK_REQUIRED", 0);
        CHECK_REQUIRED = new LicenseClient$LicenseCheckState(..);
        new LicenseClient$LicenseCheckState("FULL_CHECK_OK", 1);
        FULL_CHECK_OK = new LicenseClient$LicenseCheckState(..);
        new LicenseClient$LicenseCheckState("LOCAL_CHECK_OK", 2);
        LOCAL_CHECK_OK = new LicenseClient$LicenseCheckState(..);
        new LicenseClient$LicenseCheckState("LOCAL_CHECK_REPORTED", 3);
        LOCAL_CHECK_REPORTED = new LicenseClient$LicenseCheckState(..);
        new LicenseClient$LicenseCheckState("REPEATED_CHECK_REQUIRED", 4);
        REPEATED_CHECK_REQUIRED = new LicenseClient$LicenseCheckState(..);
        LicenseClient$LicenseCheckState.$values();
        $VALUES = LicenseClient$LicenseCheckState.$values(..);
        return;
    }

    private LicenseClient$LicenseCheckState(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static LicenseClient$LicenseCheckState valueOf(String p0) {
        Enum.valueOf(LicenseClient$LicenseCheckState.class, p0);
        return Enum.valueOf(..);
    }

    public static LicenseClient$LicenseCheckState[] values() {
        LicenseClient$LicenseCheckState[].clone();
        return LicenseClient$LicenseCheckState[].clone(..);
    }

}

