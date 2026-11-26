// Package bundle: com.wispr.flowapp.extensions (5 classes)

// ============================================================
// CLASS: com.wispr.flowapp.extensions.ActivityExtensionsKt
// ============================================================
package com.wispr.flowapp.extensions;

public final class ActivityExtensionsKt {
    public static final void testSentryCrash(Activity p0) {
        p0.getClass();
        new ActivityExtensionsKt$testSentryCrash$listener$1(p0);
        p0.findViewById(16908290);
        Activity.findViewById(..).getViewTreeObserver();
        View.getViewTreeObserver(..).addOnGlobalLayoutListener(new ActivityExtensionsKt$testSentryCrash$listener$1(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.extensions.ApplicationExtensionsKt
// ============================================================
package com.wispr.flowapp.extensions;

public final class ApplicationExtensionsKt {
    private static final long APPSFLYER_BOOT_SETTLE_MS = 120000L;
    private static final String CRITICAL_STORAGE_MESSAGE = "Warning, low storage. Wispr Flow may run out space during long dictations.";
    private static final List FIRST_PARTY_API_DOMAINS = null;
    public static final String LOGCAT_LOG_ORIGIN = "auto.log.logcat";
    private static final Regex STATUS_CODE_REGEX = null;
    private static final String STORAGE_CHANNEL_ID = "low_storage_warning";
    private static final int STORAGE_NOTIFICATION_ID = 1001;
    private static final List THIRD_PARTY_HTTP_DOMAINS;

    static <clinit>() {
        new Regex("status code:\\s*(\\d+)");
        STATUS_CODE_REGEX = new Regex(..);
        a.c("posthog.com");
        THIRD_PARTY_HTTP_DOMAINS = a.c(..);
        b.j(v0);
        FIRST_PARTY_API_DOMAINS = b.j(..);
        return;
    }

    public static Double a(j3 p0) {
        ApplicationExtensionsKt.initSentry$lambda$0$2(p0);
        return ApplicationExtensionsKt.initSentry$lambda$0$2(..);
    }

    public static void b(Application p0, SentryAndroidOptions p1) {
        ApplicationExtensionsKt.initSentry$lambda$0(p0, p1);
        return;
    }

    public static void c(MainApplication p0) {
        ApplicationExtensionsKt.showLowStorageNotification$lambda$0(p0);
        return;
    }

    public static z4 d(z4 p0) {
        ApplicationExtensionsKt.initSentry$lambda$0$dropLogcatLog(p0);
        return ApplicationExtensionsKt.initSentry$lambda$0$dropLogcatLog(..);
    }

    public static final z4 dropLogcatLog(z4 p0) {
        p0.getClass();
        if (if-eqz(A)) goto L_15;
        A.get("sentry.origin");
        if (if-eqz(Map.get(..))) goto L_15;
      L_15:
      L_16:
        Intrinsics.c(0, "auto.log.logcat");
        if (if-eqz(Intrinsics.c(..))) goto L_1f;
        return 0;
      L_1f:
        return p0;
    }

    public static void e(MainApplication p0) {
        ApplicationExtensionsKt.showLowStorageToast$lambda$0(p0);
        return;
    }

    private static final Integer extractStatusCodeFromMessage(q4 p0) {
        p0.d();
        if (if-eqz(q4.d(..))) goto L_2f;
        q4.d(..).iterator();
      L_c:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_27;
        ArrayList.iterator(..).next();
        if (if-eqz(d)) goto L_c;
        StringsKt.F(d, "SentryHttpClientException", 0);
        if (if-ne(StringsKt.F(..), 1)) goto L_c;
      L_27:
      L_28:
        if (if-eqz(0)) goto L_2f;
      L_2f:
      L_30:
        if (if-eqz(0)) goto L_4d;
        Regex.a(ApplicationExtensionsKt.STATUS_CODE_REGEX, 0);
        if (if-eqz(Regex.a(..))) goto L_4d;
        Regex.a(..).b();
        cn3.b(..).get(1);
        if (if-eqz(bn3.get(..))) goto L_4d;
        StringsKt.toIntOrNull(bn3.get(..));
        return StringsKt.toIntOrNull(..);
      L_4d:
        return 0;
    }

    public static boolean f(q4 p0, f0 p1, boolean p2) {
        ApplicationExtensionsKt.initSentry$lambda$0$1(p0, p1, p2);
        return ApplicationExtensionsKt.initSentry$lambda$0$1(..);
    }

    public static void g(Application p0) {
        ApplicationExtensionsKt.initAppsFlyer$lambda$1(p0);
        return;
    }

    public static q4 h(q4 p0, f0 p1) {
        ApplicationExtensionsKt.initSentry$lambda$0$3(p0, p1);
        return ApplicationExtensionsKt.initSentry$lambda$0$3(..);
    }

    public static final void handleStorageLevel(MainApplication p0, TranscriptionHistoryLimitProvider$StorageLevel p1) {
        p0.getClass();
        p1.getClass();
        p1.ordinal();
        if (if-eq(ApplicationExtensionsKt$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_53;
        if (if-ne(ApplicationExtensionsKt$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_4f;
        KotlinExtensionKt.tag(p0);
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), "Device storage critical", 0, 4, 0);
        new q4();
        new Object();
        e = "Device storage critical";
        U = new Object(..);
        Y = SentryLevel.INFO;
        String.valueOf(Build$VERSION.SDK_INT);
        new q4(..).c("sdk_version", String.valueOf(..));
        p1.toString();
        new q4(..).c("level", Object.toString(..));
        y3.b(new q4(..));
        ApplicationExtensionsKt.showLowStorageToast(p0);
        ApplicationExtensionsKt.showLowStorageNotification(p0);
        return;
      L_4f:
        ra0.d();
        return;
      L_53:
        KotlinExtensionKt.tag(p0);
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), "Device storage low", 0, "sdk_version", 0);
        return;
    }

    public static final void initAppsFlyer(Application p0) {
        p0.getClass();
        StringsKt.N("UdvZiXEuu5DDozKs7prEc4");
        if (if-eqz(StringsKt.N(..))) goto L_15;
        FlowLoggerKt.logw$default("MainApplication", "AppsFlyer dev key is empty, skipping initialization", 0, 4, 0);
        return;
      L_15:
        AppsFlyerLib.getInstance();
        AppsFlyerLib.getInstance(..).setDebugLog(0);
        AppsFlyerLib.getInstance(..).init("UdvZiXEuu5DDozKs7prEc4", 0, "AppsFlyer dev key is empty, skipping initialization");
        new l3(4);
        e = "AppsFlyer dev key is empty, skipping initialization";
        VarHandle.storeStoreFence();
        new Thread(new l3(..));
        new Thread(..).setName("appsflyer-init");
        new Thread(..).start();
        return;
        FlowLoggerKt.logw("MainApplication", "AppsFlyer init failed", "appsflyer-init");
        y3.c("appsflyer-init");
        return;
    }

    private static final void initAppsFlyer$lambda$1(Application p0) {
        SystemClock.elapsedRealtime();
        if (if-lez(v8)) goto L_39;
        new StringBuilder("Boot detected, delaying AppsFlyer start by ");
        new StringBuilder(..).append(SystemClock.elapsedRealtime(..), v3);
        new StringBuilder(..).append("ms");
        new StringBuilder(..).toString();
        FlowLoggerKt.logd("MainApplication", StringBuilder.toString(..));
        Thread.sleep(SystemClock.elapsedRealtime(..), v3);
        SystemClock.elapsedRealtime();
        if (if-lez(SystemClock.elapsedRealtime(..))) goto L_39;
        Thread.sleep(120000L, v5);
      L_39:
        AppsFlyerLib.getInstance();
        AppsFlyerLib.getInstance(..).start(p0);
        return;
      L_41:
        FlowLoggerKt.logw("MainApplication", "AppsFlyer start failed", p0);
        y3.c(p0);
        y3.c(..).getClass();
        return;
    }

    public static final void initSentry(Application p0) {
        p0.getClass();
        new t8(2);
        e = p0;
        VarHandle.storeStoreFence();
        new v(3);
        y0.b(p0, new v(..), new t8(..));
        return;
    }

    private static final void initSentry$lambda$0(Application p0, SentryAndroidOptions p1) {
        p1.getClass();
        p1.setDsn("https://10c5f75b382811eb6d270aeedc8a4d53@o4506267787395072.ingest.us.sentry.io/4510613839216640");
        p1.setTag("device_manufacturer", Build.MANUFACTURER);
        p0.getResources();
        Context.getResources(..).getConfiguration();
        FontScaleTags.INSTANCE.deviceDefault(p0);
        FontScaleTags.INSTANCE.processTags(fontScale, FontScaleTags.deviceDefault(..));
        FontScaleTags.processTags(..).entrySet();
        Map.entrySet(..).iterator();
      L_2b:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_47;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        p1.setTag(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_47:
        p1.setEnableNdk(0);
        p1.setSendDefaultPii(0);
        p1.setEnableUserInteractionBreadcrumbs(0);
        p1.setAttachScreenshot(0);
        new ra0(9);
        p1.setBeforeScreenshotCaptureCallback(new ra0(..));
        p1.setAttachViewHierarchy(0);
        Double.valueOf(0.05, 9);
        p1.setSampleRate(Double.valueOf(..));
        new ra0(10);
        p1.setTracesSampler(new ra0(..));
        p1.getLogs();
        a = 1;
        p1.getLogs();
        new ra0(11);
        b = new ra0(..);
        new ra0(12);
        p1.setBeforeSend(new ra0(..));
        return;
    }

    private static final boolean initSentry$lambda$0$1(q4 p0, f0 p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        p0.e();
        if (if-eqz(q4.e(..))) goto L_e;
        return 1;
      L_e:
        if (if-eqz(p2)) goto L_11;
      L_11:
        if (if-ne(Y, SentryLevel.FATAL)) goto L_18;
        return 1;
      L_18:
        return 0;
    }

    private static final Double initSentry$lambda$0$2(j3 p0) {
        p0.getClass();
        T.hashCode();
        if (if-eq(String.hashCode(..), -1180441743)) goto L_1f;
        if (if-eq(String.hashCode(..), -1173989061)) goto L_16;
      L_16:
        T.equals("dictation.lifecycle");
        if (if-eqz(String.equals(..))) goto L_27;
      L_1f:
        String.equals(..).equals("service.lifecycle");
        if (if-nez(String.equals(..))) goto L_31;
      L_27:
        Double.valueOf(0.05, -1173989061);
        return Double.valueOf(..);
      L_31:
        Double.valueOf(Color(0x3FD00000), -1173989061);
        return Double.valueOf(..);
    }

    private static final q4 initSentry$lambda$0$3(q4 p0, f0 p1) {
        p0.getClass();
        p1.getClass();
        ApplicationExtensionsKt.isNonActionableHttpError(p0);
        if (if-eqz(ApplicationExtensionsKt.isNonActionableHttpError(..))) goto L_d;
      L_d:
        return 0;
    }

    private static final z4 initSentry$lambda$0$dropLogcatLog(z4 p0) {
        p0.getClass();
        ApplicationExtensionsKt.dropLogcatLog(p0);
        return ApplicationExtensionsKt.dropLogcatLog(..);
    }

    private static final boolean isNonActionableHttpError(q4 p0) {
        p0.d();
        if (if-eqz(q4.d(..))) goto L_bf;
        q4.d(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_f;
      L_f:
        q4.d(..).iterator();
      L_13:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_bf;
        ArrayList.iterator(..).next();
        if (if-eqz(d)) goto L_13;
        StringsKt.F(d, "SentryHttpClientException", 0);
        if (if-ne(StringsKt.F(..), 1)) goto L_13;
        if (if-eqz(v)) goto L_bf;
        if (if-nez(d)) goto L_36;
      L_36:
        new URI(d);
        new URI(..).getHost();
        if (if-nez(URI.getHost(..))) goto L_43;
      L_43:
        if (if-eqz(ApplicationExtensionsKt.THIRD_PARTY_HTTP_DOMAINS)) goto L_50;
        Collection.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_50;
      L_50:
        Iterable.iterator();
      L_54:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_79;
        Iterable.iterator(..).next();
        URI.getHost(..).equals(Iterator.next(..));
        if (if-nez(Object.equals(..))) goto L_be;
        new StringBuilder(".");
        new StringBuilder(..).append(Iterator.next(..));
        new StringBuilder(..).toString();
        d.m(URI.getHost(..), StringBuilder.toString(..), 0);
        if (if-eqz(d.m(..))) goto L_54;
      L_79:
        if (if-eqz(ApplicationExtensionsKt.FIRST_PARTY_API_DOMAINS)) goto L_84;
        Collection.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_84;
      L_84:
        Iterable.iterator();
      L_88:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_bf;
        Iterable.iterator(..).next();
        URI.getHost(..).equals(Iterator.next(..));
        if (if-nez(Object.equals(..))) goto L_ac;
        new StringBuilder(".");
        new StringBuilder(..).append(Iterator.next(..));
        new StringBuilder(..).toString();
        d.m(URI.getHost(..), StringBuilder.toString(..), 0);
        if (if-eqz(d.m(..))) goto L_88;
      L_ac:
        ApplicationExtensionsKt.extractStatusCodeFromMessage(p0);
        if (if-eqz(ApplicationExtensionsKt.extractStatusCodeFromMessage(..))) goto L_bf;
        Integer.intValue();
        if (if-gt(500, Integer.intValue(..))) goto L_bf;
        if (if-ge(Integer.intValue(..), 600)) goto L_bf;
      L_be:
        return 1;
      L_bf:
        return 0;
    }

    private static final void showLowStorageNotification(MainApplication p0) {
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new eo(1);
        e = p0;
        VarHandle.storeStoreFence();
        new Handler(..).post(new eo(..));
        return;
    }

    private static final void showLowStorageNotification$lambda$0(MainApplication p0) {
        p0.getSystemService(NotificationManager.class);
        new NotificationChannel("low_storage_warning", "Storage Warnings", 4);
        Context.getSystemService(..).createNotificationChannel(new NotificationChannel(..));
        new Intent("android.settings.INTERNAL_STORAGE_SETTINGS");
        PendingIntent.getActivity(p0, 0, new Intent(..), 0x4000000);
        new z34(p0, "low_storage_warning");
        icon = 0x7F08014D;
        z34.c("Low Storage");
        e = z34.c(..);
        z34.c("Warning, low storage. Wispr Flow may run out space during long dictations.");
        f = z34.c(..);
        j = 1;
        new z34(..).a(0, PendingIntent.getActivity(..), "Manage Storage");
        new z34(..).d(16, 1);
        new z34(..).b();
        z34.b(..).getClass();
        Context.getSystemService(..).notify(1001, z34.b(..));
        return;
    }

    private static final void showLowStorageToast(MainApplication p0) {
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new eo(0);
        e = p0;
        VarHandle.storeStoreFence();
        new Handler(..).post(new eo(..));
        return;
    }

    private static final void showLowStorageToast$lambda$0(MainApplication p0) {
        Toast.makeText(p0, "Warning, low storage. Wispr Flow may run out space during long dictations.", 1);
        Toast.makeText(..).show();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.extensions.SentryExtensionKt
// ============================================================
package com.wispr.flowapp.extensions;

public final class SentryExtensionKt {
    public static final void checkConfigurationCompatibility(nz2 p0) {
        p0.getClass();
        p0.getSimpleName();
        if (if-nez(nz2.getSimpleName(..))) goto L_b;
      L_b:
        ConfigurationCompat.hasCompleteConfigurationApi31();
        if (if-nez(ConfigurationCompat.hasCompleteConfigurationApi31(..))) goto L_3b;
        new q4();
        new Object();
        e = "Device has incomplete Configuration API - may experience font rendering issues";
        U = new Object(..);
        Y = SentryLevel.INFO;
        String.valueOf(Build$VERSION.SDK_INT);
        new q4(..).c("sdk_version", String.valueOf(..));
        y3.b(new q4(..));
        FlowLoggerKt.logw$default("application", "Device has incomplete Configuration API - may experience font rendering issues", 0, 4, 0);
        return;
      L_3b:
        return;
      L_3c:
        FlowLoggerKt.loge("application", "Error checking Configuration compatibility", "Device has incomplete Configuration API - may experience font rendering issues");
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.extensions.StringExtensionsKt
// ============================================================
package com.wispr.flowapp.extensions;

public final class StringExtensionsKt {
    public static final String appVersionString() {
        return "APP VERSION 2.8.7";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.extensions.ActivityExtensionsKt$testSentryCrash$listener$1
// ============================================================
package com.wispr.flowapp.extensions;

public final class ActivityExtensionsKt$testSentryCrash$listener$1 {
    final Activity $this_testSentryCrash;

    public ActivityExtensionsKt$testSentryCrash$listener$1(Activity p0) {
        $this_testSentryCrash = p0;
        new Object();
        return;
    }

    public void onGlobalLayout() {
        new Exception("Sentry integrated. This is a test!!!");
        throw new Exception(..);
        y3.c(new Exception(..));
        $this_testSentryCrash.findViewById(16908290);
        Activity.findViewById(..).getViewTreeObserver();
        View.getViewTreeObserver(..).removeOnGlobalLayoutListener(this);
        return;
      L_1f:
        $this_testSentryCrash.findViewById(View.getViewTreeObserver(..));
        Activity.findViewById(..).getViewTreeObserver();
        View.getViewTreeObserver(..).removeOnGlobalLayoutListener(this);
        throw $this_testSentryCrash;
    }

}

