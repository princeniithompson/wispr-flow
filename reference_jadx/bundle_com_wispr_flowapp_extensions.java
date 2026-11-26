
// ===== FILE: com/wispr/flowapp/extensions/ActivityExtensionsKt.java =====
package com.wispr.flowapp.extensions;

import android.R;
import android.app.Activity;
import android.view.ViewTreeObserver;
import io.sentry.AbstractC3159y3;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m14736d2 = {"testSentryCrash", "", "Landroid/app/Activity;", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ActivityExtensionsKt {
    public static final void testSentryCrash(final Activity activity) {
        activity.getClass();
        activity.findViewById(R.id.content).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.wispr.flowapp.extensions.ActivityExtensionsKt$testSentryCrash$listener$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    try {
                        throw new Exception("Sentry integrated. This is a test!!!");
                    } catch (Exception e) {
                        AbstractC3159y3.m13842c(e);
                        activity.findViewById(R.id.content).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                } catch (Throwable th) {
                    activity.findViewById(R.id.content).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    throw th;
                }
            }
        });
    }
}

// ===== FILE: com/wispr/flowapp/extensions/ApplicationExtensionsKt.java =====
package com.wispr.flowapp.extensions;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.Toast;
import com.appsflyer.AppsFlyerLib;
import com.wispr.flowapp.MainApplication;
import com.wispr.flowapp.R;
import com.wispr.flowapp.util.FontScaleTags;
import com.wispr.transcription.TranscriptionHistoryLimitProvider;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import io.sentry.AbstractC3159y3;
import io.sentry.C2600a5;
import io.sentry.C2865f0;
import io.sentry.C2931j3;
import io.sentry.C3049q4;
import io.sentry.C3167z4;
import io.sentry.SentryLevel;
import io.sentry.android.core.AbstractC2727y0;
import io.sentry.android.core.C2720v;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.C3027m;
import io.sentry.protocol.C3029o;
import io.sentry.protocol.C3037t;
import java.lang.invoke.VarHandle;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C3245a;
import kotlin.collections.C3246b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p000.C3709t8;
import p000.RunnableC2286eo;
import p000.RunnableC3383l3;
import p000.bn3;
import p000.cn3;
import p000.ra0;
import p000.z34;

@Metadata(m14735d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0003\u001a\u0019\u0010\u0014\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u0001*\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\u0001*\u00020\u0011H\u0003¢\u0006\u0004\b\u0018\u0010\u0017\"\u0014\u0010\u001a\u001a\u00020\u00198\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\"\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!\"\u0014\u0010$\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%\"\u0014\u0010&\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001b\"\u0014\u0010'\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010(\"\u0014\u0010)\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u001b¨\u0006*"}, m14736d2 = {"Landroid/app/Application;", "", "initSentry", "(Landroid/app/Application;)V", "Lio/sentry/z4;", "log", "dropLogcatLog", "(Lio/sentry/z4;)Lio/sentry/z4;", "Lio/sentry/q4;", "event", "", "isNonActionableHttpError", "(Lio/sentry/q4;)Z", "", "extractStatusCodeFromMessage", "(Lio/sentry/q4;)Ljava/lang/Integer;", "initAppsFlyer", "Lcom/wispr/flowapp/MainApplication;", "Lcom/wispr/transcription/TranscriptionHistoryLimitProvider$StorageLevel;", "storageLevel", "handleStorageLevel", "(Lcom/wispr/flowapp/MainApplication;Lcom/wispr/transcription/TranscriptionHistoryLimitProvider$StorageLevel;)V", "showLowStorageToast", "(Lcom/wispr/flowapp/MainApplication;)V", "showLowStorageNotification", "", "LOGCAT_LOG_ORIGIN", "Ljava/lang/String;", "Lkotlin/text/Regex;", "STATUS_CODE_REGEX", "Lkotlin/text/Regex;", "", "THIRD_PARTY_HTTP_DOMAINS", "Ljava/util/List;", "FIRST_PARTY_API_DOMAINS", "", "APPSFLYER_BOOT_SETTLE_MS", "J", "STORAGE_CHANNEL_ID", "STORAGE_NOTIFICATION_ID", "I", "CRITICAL_STORAGE_MESSAGE", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ApplicationExtensionsKt {
    private static final long APPSFLYER_BOOT_SETTLE_MS = 120000;
    private static final String CRITICAL_STORAGE_MESSAGE = "Warning, low storage. Wispr Flow may run out space during long dictations.";
    public static final String LOGCAT_LOG_ORIGIN = "auto.log.logcat";
    private static final String STORAGE_CHANNEL_ID = "low_storage_warning";
    private static final int STORAGE_NOTIFICATION_ID = 1001;
    private static final Regex STATUS_CODE_REGEX = new Regex("status code:\\s*(\\d+)");
    private static final List<String> THIRD_PARTY_HTTP_DOMAINS = C3245a.m14794c("posthog.com");
    private static final List<String> FIRST_PARTY_API_DOMAINS = C3246b.m14801j("api.wisprflow.ai", "api-east.wisprflow.ai");

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TranscriptionHistoryLimitProvider.StorageLevel.values().length];
            try {
                iArr[TranscriptionHistoryLimitProvider.StorageLevel.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TranscriptionHistoryLimitProvider.StorageLevel.CRITICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final C3167z4 dropLogcatLog(C3167z4 c3167z4) {
        C2600a5 c2600a5;
        c3167z4.getClass();
        Map map = c3167z4.f24869A;
        if (Intrinsics.m14858c((map == null || (c2600a5 = (C2600a5) map.get("sentry.origin")) == null) ? null : c2600a5.f22891e, LOGCAT_LOG_ORIGIN)) {
            return null;
        }
        return c3167z4;
    }

    private static final Integer extractStatusCodeFromMessage(C3049q4 c3049q4) {
        String str;
        cn3 m15154a;
        String str2;
        Object obj;
        ArrayList m13682d = c3049q4.m13682d();
        if (m13682d != null) {
            Iterator it = m13682d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                String str3 = ((C3037t) obj).f24486d;
                if (str3 != null && StringsKt.m15161F(str3, "SentryHttpClientException", false)) {
                    break;
                }
            }
            C3037t c3037t = (C3037t) obj;
            if (c3037t != null) {
                str = c3037t.f24487e;
                if (str != null || (m15154a = Regex.m15154a(STATUS_CODE_REGEX, str)) == null || (str2 = (String) ((bn3) m15154a.mo3144b()).get(1)) == null) {
                    return null;
                }
                return StringsKt.toIntOrNull(str2);
            }
        }
        str = null;
        if (str != null) {
        }
        return null;
    }

    public static final void handleStorageLevel(MainApplication mainApplication, TranscriptionHistoryLimitProvider.StorageLevel storageLevel) {
        mainApplication.getClass();
        storageLevel.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[storageLevel.ordinal()];
        if (i == 1) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(mainApplication), "Device storage low", (Throwable) null, 4, (Object) null);
            return;
        }
        if (i != 2) {
            ra0.m18540d();
            return;
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(mainApplication), "Device storage critical", (Throwable) null, 4, (Object) null);
        C3049q4 c3049q4 = new C3049q4();
        C3027m c3027m = new C3027m();
        c3027m.f24434e = "Device storage critical";
        c3049q4.f24547U = c3027m;
        c3049q4.f24551Y = SentryLevel.INFO;
        c3049q4.m13446c("sdk_version", String.valueOf(Build.VERSION.SDK_INT));
        c3049q4.m13446c("level", storageLevel.toString());
        AbstractC3159y3.m13841b(c3049q4);
        showLowStorageToast(mainApplication);
        showLowStorageNotification(mainApplication);
    }

    public static final void initAppsFlyer(Application application) {
        application.getClass();
        int i = 4;
        if (StringsKt.m15169N("UdvZiXEuu5DDozKs7prEc4")) {
            FlowLoggerKt.logw$default("MainApplication", "AppsFlyer dev key is empty, skipping initialization", (Throwable) null, 4, (Object) null);
            return;
        }
        try {
            AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
            appsFlyerLib.setDebugLog(false);
            appsFlyerLib.init("UdvZiXEuu5DDozKs7prEc4", null, application);
            RunnableC3383l3 runnableC3383l3 = new RunnableC3383l3(i);
            runnableC3383l3.f29770e = application;
            VarHandle.storeStoreFence();
            Thread thread = new Thread(runnableC3383l3);
            thread.setName("appsflyer-init");
            thread.start();
        } catch (Throwable th) {
            FlowLoggerKt.logw("MainApplication", "AppsFlyer init failed", th);
            AbstractC3159y3.m13842c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAppsFlyer$lambda$1(Application application) {
        try {
            long elapsedRealtime = 120000 - SystemClock.elapsedRealtime();
            if (elapsedRealtime > 0) {
                FlowLoggerKt.logd("MainApplication", "Boot detected, delaying AppsFlyer start by " + elapsedRealtime + "ms");
                Thread.sleep(elapsedRealtime);
                long elapsedRealtime2 = 120000 - SystemClock.elapsedRealtime();
                if (elapsedRealtime2 > 0) {
                    Thread.sleep(elapsedRealtime2);
                }
            }
            AppsFlyerLib.getInstance().start(application);
        } catch (Throwable th) {
            FlowLoggerKt.logw("MainApplication", "AppsFlyer start failed", th);
            AbstractC3159y3.m13842c(th).getClass();
        }
    }

    public static final void initSentry(Application application) {
        application.getClass();
        C3709t8 c3709t8 = new C3709t8(2);
        c3709t8.f38328e = application;
        VarHandle.storeStoreFence();
        AbstractC2727y0.m13208b(application, new C2720v(3), c3709t8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSentry$lambda$0(Application application, SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.getClass();
        sentryAndroidOptions.setDsn("https://10c5f75b382811eb6d270aeedc8a4d53@o4506267787395072.ingest.us.sentry.io/4510613839216640");
        sentryAndroidOptions.setTag("device_manufacturer", Build.MANUFACTURER);
        FontScaleTags fontScaleTags = FontScaleTags.INSTANCE;
        for (Map.Entry<String, String> entry : fontScaleTags.processTags(application.getResources().getConfiguration().fontScale, fontScaleTags.deviceDefault(application)).entrySet()) {
            sentryAndroidOptions.setTag(entry.getKey(), entry.getValue());
        }
        sentryAndroidOptions.setEnableNdk(false);
        sentryAndroidOptions.setSendDefaultPii(false);
        sentryAndroidOptions.setEnableUserInteractionBreadcrumbs(false);
        sentryAndroidOptions.setAttachScreenshot(false);
        sentryAndroidOptions.setBeforeScreenshotCaptureCallback(new ra0(9));
        sentryAndroidOptions.setAttachViewHierarchy(false);
        sentryAndroidOptions.setSampleRate(Double.valueOf(0.05d));
        sentryAndroidOptions.setTracesSampler(new ra0(10));
        sentryAndroidOptions.getLogs().f24213a = true;
        sentryAndroidOptions.getLogs().f24214b = new ra0(11);
        sentryAndroidOptions.setBeforeSend(new ra0(12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initSentry$lambda$0$1(C3049q4 c3049q4, C2865f0 c2865f0, boolean z) {
        c3049q4.getClass();
        c2865f0.getClass();
        if (c3049q4.m13683e() != null) {
            return true;
        }
        return !z && c3049q4.f24551Y == SentryLevel.FATAL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Double initSentry$lambda$0$2(C2931j3 c2931j3) {
        c2931j3.getClass();
        String str = c2931j3.f24087a.f24217T;
        int hashCode = str.hashCode();
        return (hashCode == -1180441743 ? str.equals("service.lifecycle") : hashCode == -1173989061 && str.equals("dictation.lifecycle")) ? Double.valueOf(0.25d) : Double.valueOf(0.05d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3049q4 initSentry$lambda$0$3(C3049q4 c3049q4, C2865f0 c2865f0) {
        c3049q4.getClass();
        c2865f0.getClass();
        if (isNonActionableHttpError(c3049q4)) {
            return null;
        }
        return c3049q4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3167z4 initSentry$lambda$0$dropLogcatLog(C3167z4 c3167z4) {
        c3167z4.getClass();
        return dropLogcatLog(c3167z4);
    }

    private static final boolean isNonActionableHttpError(C3049q4 c3049q4) {
        String str;
        int intValue;
        ArrayList m13682d = c3049q4.m13682d();
        if (m13682d != null && !m13682d.isEmpty()) {
            Iterator it = m13682d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str2 = ((C3037t) it.next()).f24486d;
                if (str2 != null && StringsKt.m15161F(str2, "SentryHttpClientException", false)) {
                    C3029o c3029o = c3049q4.f23880v;
                    if (c3029o != null && (str = c3029o.f24451d) != null) {
                        try {
                            String host = new URI(str).getHost();
                            if (host != null) {
                                List<String> list = THIRD_PARTY_HTTP_DOMAINS;
                                if (list == null || !list.isEmpty()) {
                                    for (String str3 : list) {
                                        if (host.equals(str3)) {
                                            break;
                                        }
                                        if (C3328d.m15206m(host, "." + str3, false)) {
                                            break;
                                        }
                                    }
                                }
                                List<String> list2 = FIRST_PARTY_API_DOMAINS;
                                if (list2 == null || !list2.isEmpty()) {
                                    for (String str4 : list2) {
                                        if (!host.equals(str4)) {
                                            if (C3328d.m15206m(host, "." + str4, false)) {
                                            }
                                        }
                                        Integer extractStatusCodeFromMessage = extractStatusCodeFromMessage(c3049q4);
                                        if (extractStatusCodeFromMessage == null || 500 > (intValue = extractStatusCodeFromMessage.intValue()) || intValue >= 600) {
                                            break;
                                        }
                                        return true;
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        return false;
    }

    private static final void showLowStorageNotification(MainApplication mainApplication) {
        Handler handler = new Handler(Looper.getMainLooper());
        RunnableC2286eo runnableC2286eo = new RunnableC2286eo(1);
        runnableC2286eo.f17198e = mainApplication;
        VarHandle.storeStoreFence();
        handler.post(runnableC2286eo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLowStorageNotification$lambda$0(MainApplication mainApplication) {
        NotificationManager notificationManager = (NotificationManager) mainApplication.getSystemService(NotificationManager.class);
        notificationManager.createNotificationChannel(new NotificationChannel(STORAGE_CHANNEL_ID, "Storage Warnings", 4));
        PendingIntent activity = PendingIntent.getActivity(mainApplication, 0, new Intent("android.settings.INTERNAL_STORAGE_SETTINGS"), 67108864);
        z34 z34Var = new z34(mainApplication, STORAGE_CHANNEL_ID);
        z34Var.f44033u.icon = R.drawable.ic_wispr_medium;
        z34Var.f44017e = z34.m21476c("Low Storage");
        z34Var.f44018f = z34.m21476c(CRITICAL_STORAGE_MESSAGE);
        z34Var.f44022j = 1;
        z34Var.m21477a(0, activity, "Manage Storage");
        z34Var.m21479d(16, true);
        Notification m21478b = z34Var.m21478b();
        m21478b.getClass();
        notificationManager.notify(STORAGE_NOTIFICATION_ID, m21478b);
    }

    private static final void showLowStorageToast(MainApplication mainApplication) {
        Handler handler = new Handler(Looper.getMainLooper());
        RunnableC2286eo runnableC2286eo = new RunnableC2286eo(0);
        runnableC2286eo.f17198e = mainApplication;
        VarHandle.storeStoreFence();
        handler.post(runnableC2286eo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLowStorageToast$lambda$0(MainApplication mainApplication) {
        Toast.makeText(mainApplication, CRITICAL_STORAGE_MESSAGE, 1).show();
    }
}

// ===== FILE: com/wispr/flowapp/extensions/SentryExtensionKt.java =====
package com.wispr.flowapp.extensions;

import android.os.Build;
import com.wispr.flowapp.service.MainServiceWatchdog;
import com.wispr.flowapp.util.ConfigurationCompat;
import com.wispr.util.FlowLoggerKt;
import io.sentry.AbstractC3159y3;
import io.sentry.C3049q4;
import io.sentry.SentryLevel;
import io.sentry.protocol.C3027m;
import kotlin.Metadata;
import p000.nz2;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14736d2 = {"Lnz2;", "Lcom/wispr/flowapp/MainApplication;", "callingClazz", "", "checkConfigurationCompatibility", "(Lnz2;)V", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SentryExtensionKt {
    public static final void checkConfigurationCompatibility(nz2 nz2Var) {
        nz2Var.getClass();
        String simpleName = nz2Var.getSimpleName();
        if (simpleName == null) {
            simpleName = MainServiceWatchdog.SOURCE_APPLICATION;
        }
        try {
            if (ConfigurationCompat.hasCompleteConfigurationApi31()) {
                return;
            }
            C3049q4 c3049q4 = new C3049q4();
            C3027m c3027m = new C3027m();
            c3027m.f24434e = "Device has incomplete Configuration API - may experience font rendering issues";
            c3049q4.f24547U = c3027m;
            c3049q4.f24551Y = SentryLevel.INFO;
            c3049q4.m13446c("sdk_version", String.valueOf(Build.VERSION.SDK_INT));
            AbstractC3159y3.m13841b(c3049q4);
            FlowLoggerKt.logw$default(simpleName, "Device has incomplete Configuration API - may experience font rendering issues", (Throwable) null, 4, (Object) null);
        } catch (Exception e) {
            FlowLoggerKt.loge(simpleName, "Error checking Configuration compatibility", (Throwable) e);
        }
    }
}

// ===== FILE: com/wispr/flowapp/extensions/StringExtensionsKt.java =====
package com.wispr.flowapp.extensions;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, m14736d2 = {"appVersionString", "", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class StringExtensionsKt {
    public static final String appVersionString() {
        return "APP VERSION 2.8.7";
    }
}
