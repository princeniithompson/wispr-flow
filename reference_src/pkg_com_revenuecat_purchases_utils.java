// Package bundle: com.revenuecat.purchases.utils (65 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.utils.AlertDialogHelper
// ============================================================
package com.revenuecat.purchases.utils;

public abstract class AlertDialogHelper {
    public abstract void showDialog(Activity p0, String p1, String p2, String p3, String p4, String p5, Function0 p6, Function0 p7, Function0 p8) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.AndroidVersionUtilsKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class AndroidVersionUtilsKt {
    public static final boolean isAndroidNOrNewer() {
        return 1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.CurrentActivityTracker
// ============================================================
package com.revenuecat.purchases.utils;

public final class CurrentActivityTracker {
    private final List startedActivities;

    public CurrentActivityTracker() {
        new Object();
        new ArrayList();
        startedActivities = new ArrayList(..);
        return;
    }

    public final Activity getCurrentActivity() {
        startedActivities.getClass();
        new l75(startedActivities);
        new l75(..).listIterator(0);
      L_10:
        e.hasPrevious();
        if (if-eqz(ListIterator.hasPrevious(..))) goto L_45;
        e.previous();
        ListIterator.previous(..).get();
        if (if-eqz(Reference.get(..))) goto L_43;
        Reference.get(..).isFinishing();
        if (if-nez(Activity.isFinishing(..))) goto L_43;
        Reference.get(..).isDestroyed();
        if (if-nez(Activity.isDestroyed(..))) goto L_43;
      L_43:
        if (if-eqz(Reference.get(..))) goto L_10;
      L_45:
        return Reference.get(..);
      L_47:
        throw l75.listIterator(..);
    }

    public final void onActivityStarted(Activity p0) {
        p0.getClass();
        new CurrentActivityTracker$onActivityStarted$1(p0);
        sk0.x(startedActivities, new CurrentActivityTracker$onActivityStarted$1(..));
        new WeakReference(p0);
        startedActivities.add(new WeakReference(..));
        return;
        throw p0;
    }

    public final void onActivityStopped(Activity p0) {
        p0.getClass();
        new CurrentActivityTracker$onActivityStopped$1(p0);
        sk0.x(startedActivities, new CurrentActivityTracker$onActivityStopped$1(..));
        return;
        throw p0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.CustomActivityLifecycleHandler
// ============================================================
package com.revenuecat.purchases.utils;

public abstract class CustomActivityLifecycleHandler {
    public static void access$onActivityCreated$jd(CustomActivityLifecycleHandler p0, Activity p1, Bundle p2) {
        p0.onActivityCreated(p1, p2);
        return;
    }

    public static void access$onActivityDestroyed$jd(CustomActivityLifecycleHandler p0, Activity p1) {
        p0.onActivityDestroyed(p1);
        return;
    }

    public static void access$onActivityPaused$jd(CustomActivityLifecycleHandler p0, Activity p1) {
        p0.onActivityPaused(p1);
        return;
    }

    public static void access$onActivityResumed$jd(CustomActivityLifecycleHandler p0, Activity p1) {
        p0.onActivityResumed(p1);
        return;
    }

    public static void access$onActivitySaveInstanceState$jd(CustomActivityLifecycleHandler p0, Activity p1, Bundle p2) {
        p0.onActivitySaveInstanceState(p1, p2);
        return;
    }

    public static void access$onActivityStarted$jd(CustomActivityLifecycleHandler p0, Activity p1) {
        p0.onActivityStarted(p1);
        return;
    }

    public static void access$onActivityStopped$jd(CustomActivityLifecycleHandler p0, Activity p1) {
        p0.onActivityStopped(p1);
        return;
    }

    public void onActivityCreated(Activity p0, Bundle p1) {
        p0.getClass();
        return;
    }

    public void onActivityDestroyed(Activity p0) {
        p0.getClass();
        return;
    }

    public void onActivityPaused(Activity p0) {
        p0.getClass();
        return;
    }

    public void onActivityResumed(Activity p0) {
        p0.getClass();
        return;
    }

    public void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        p0.getClass();
        p1.getClass();
        return;
    }

    public void onActivityStarted(Activity p0) {
        p0.getClass();
        return;
    }

    public void onActivityStopped(Activity p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.DateActive
// ============================================================
package com.revenuecat.purchases.utils;

public final class DateActive {
    private final boolean inGracePeriod;
    private final boolean isActive;

    public DateActive(boolean p0, boolean p1) {
        new Object();
        isActive = p0;
        inGracePeriod = p1;
        return;
    }

    public static DateActive copy$default(DateActive p0, boolean p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(isActive, inGracePeriod);
        return DateActive.copy(..);
    }

    public final boolean component1() {
        return isActive;
    }

    public final boolean component2() {
        return inGracePeriod;
    }

    public final DateActive copy(boolean p0, boolean p1) {
        new DateActive(p0, p1);
        return new DateActive(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(isActive, isActive)) goto L_13;
        return 0;
      L_13:
        if (if-eq(inGracePeriod, inGracePeriod)) goto L_1a;
        return 0;
      L_1a:
        return 1;
    }

    public final boolean getInGracePeriod() {
        return inGracePeriod;
    }

    public int hashCode() {
        Boolean.hashCode(isActive);
        Boolean.hashCode(inGracePeriod);
        return Boolean.hashCode(..);
    }

    public final boolean isActive() {
        return isActive;
    }

    public String toString() {
        new StringBuilder("DateActive(isActive=");
        new StringBuilder(..).append(isActive);
        new StringBuilder(..).append(", inGracePeriod=");
        sx2.s(new StringBuilder(..), inGracePeriod, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.DateHelper
// ============================================================
package com.revenuecat.purchases.utils;

public final class DateHelper {
    public static final DateHelper$Companion Companion;
    private static final long ENTITLEMENT_GRACE_PERIOD;

    static <clinit>() {
        new DateHelper$Companion(0);
        Companion = new DateHelper$Companion(..);
        dd0.k0(3, DurationUnit.B);
        ENTITLEMENT_GRACE_PERIOD = dd0.k0(..);
        return;
    }

    private DateHelper() {
        new Object();
        return;
    }

    public static final long access$getENTITLEMENT_GRACE_PERIOD$cp() {
        return DateHelper.ENTITLEMENT_GRACE_PERIOD;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.DefaultAlertDialogHelper
// ============================================================
package com.revenuecat.purchases.utils;

public final class DefaultAlertDialogHelper {
    public DefaultAlertDialogHelper() {
        new Object();
        return;
    }

    public static void a(Function0 p0, DialogInterface p1, int p2) {
        DefaultAlertDialogHelper.showDialog$lambda$2(p0, p1, p2);
        return;
    }

    public static void b(Function0 p0, DialogInterface p1, int p2) {
        DefaultAlertDialogHelper.showDialog$lambda$0(p0, p1, p2);
        return;
    }

    public static void c(Function0 p0, DialogInterface p1, int p2) {
        DefaultAlertDialogHelper.showDialog$lambda$1(p0, p1, p2);
        return;
    }

    public static void d(Function0 p0, DialogInterface p1) {
        DefaultAlertDialogHelper.showDialog$lambda$3(p0, p1);
        return;
    }

    private static final void showDialog$lambda$0(Function0 p0, DialogInterface p1, int p2) {
        p1.dismiss();
        p0.invoke();
        return;
    }

    private static final void showDialog$lambda$1(Function0 p0, DialogInterface p1, int p2) {
        p1.dismiss();
        p0.invoke();
        return;
    }

    private static final void showDialog$lambda$2(Function0 p0, DialogInterface p1, int p2) {
        p1.dismiss();
        p0.invoke();
        return;
    }

    private static final void showDialog$lambda$3(Function0 p0, DialogInterface p1) {
        p0.invoke();
        return;
    }

    public void showDialog(Activity p0, String p1, String p2, String p3, String p4, String p5, Function0 p6, Function0 p7, Function0 p8) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        new AlertDialog$Builder(p0);
        new AlertDialog$Builder(..).setTitle(p1);
        AlertDialog$Builder.setTitle(..).setMessage(p2);
        new y01(0);
        e = p6;
        VarHandle.storeStoreFence();
        AlertDialog$Builder.setMessage(..).setPositiveButton(p3, new y01(..));
        new y01(1);
        e = p7;
        VarHandle.storeStoreFence();
        AlertDialog$Builder.setNegativeButton(p4, new y01(..));
        new y01(2);
        e = p8;
        VarHandle.storeStoreFence();
        AlertDialog$Builder.setNeutralButton(p5, new y01(..));
        new Object();
        d = p8;
        VarHandle.storeStoreFence();
        AlertDialog$Builder.setOnCancelListener(new Object(..));
        AlertDialog$Builder.show();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.DefaultIsDebugBuildProvider
// ============================================================
package com.revenuecat.purchases.utils;

public final class DefaultIsDebugBuildProvider {
    private final Context context;

    public DefaultIsDebugBuildProvider(Context p0) {
        p0.getClass();
        new Object();
        p0.getApplicationContext();
        Context.getApplicationContext(..).getClass();
        context = Context.getApplicationContext(..);
        return;
    }

    public boolean invoke() {
        context.getApplicationInfo();
        if (if-eqz(flags)) goto L_e;
        return 1;
      L_e:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.DefaultTimestampProvider
// ============================================================
package com.revenuecat.purchases.utils;

public final class DefaultTimestampProvider {
    public DefaultTimestampProvider() {
        new Object();
        return;
    }

    public long getCurrentTimeMillis() {
        System.currentTimeMillis();
        return System.currentTimeMillis(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.DefaultUrlConnection
// ============================================================
package com.revenuecat.purchases.utils;

final class DefaultUrlConnection {
    private final HttpURLConnection connection;

    public DefaultUrlConnection(HttpURLConnection p0) {
        p0.getClass();
        new Object();
        connection = p0;
        return;
    }

    public void disconnect() {
        connection.disconnect();
        return;
    }

    public InputStream getInputStream() {
        connection.getInputStream();
        URLConnection.getInputStream(..).getClass();
        return URLConnection.getInputStream(..);
    }

    public int getResponseCode() {
        connection.getResponseCode();
        return HttpURLConnection.getResponseCode(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.DefaultUrlConnectionFactory
// ============================================================
package com.revenuecat.purchases.utils;

public final class DefaultUrlConnectionFactory {
    public DefaultUrlConnectionFactory() {
        new Object();
        return;
    }

    public UrlConnection createConnection(String p0, int p1, int p2, String p3) {
        p0.getClass();
        p3.getClass();
        new URL(p0);
        new URL(..).openConnection();
        URL.openConnection(..).getClass();
        URL.openConnection(..).setConnectTimeout(p1);
        URL.openConnection(..).setReadTimeout(p2);
        URL.openConnection(..).setRequestMethod(p3);
        URL.openConnection(..).setDoInput(1);
        new DefaultUrlConnection(URL.openConnection(..));
        return new DefaultUrlConnection(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.DoubleExtensionsKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class DoubleExtensionsKt {
    private static final double DECIMAL_BASE = 10.0;

    public static final double roundToDecimalPlaces(double p0, int p1) {
        Math.pow(Color(0x40240000), v1, v2, v3);
        Math.floor(p0, v5);
        return Math.floor(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.EntitlementInfoHelper
// ============================================================
package com.revenuecat.purchases.utils;

public final class EntitlementInfoHelper {
    public static final EntitlementInfoHelper INSTANCE;

    static <clinit>() {
        new EntitlementInfoHelper();
        INSTANCE = new EntitlementInfoHelper(..);
        return;
    }

    private EntitlementInfoHelper() {
        new Object();
        return;
    }

    public final boolean getWillRenew(Store p0, Date p1, Date p2, Date p3, PeriodType p4) {
        p0.getClass();
        if (if-ne(p0, Store.PROMOTIONAL)) goto L_b;
      L_b:
      L_c:
        if (if-nez(p1)) goto L_10;
      L_10:
      L_11:
        if (if-eqz(p2)) goto L_15;
      L_15:
      L_16:
        if (if-eqz(p3)) goto L_1a;
      L_1a:
      L_1b:
        if (if-ne(p4, PeriodType.PREPAID)) goto L_21;
      L_21:
      L_22:
        if (if-nez(0)) goto L_2d;
        if (if-nez(0)) goto L_2d;
        if (if-nez(0)) goto L_2d;
        if (if-nez(0)) goto L_2d;
        if (if-nez(0)) goto L_2d;
        return 1;
      L_2d:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.Event
// ============================================================
package com.revenuecat.purchases.utils;

public abstract class Event {
    public abstract String toString() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.EventsFileHelper
// ============================================================
package com.revenuecat.purchases.utils;

public class EventsFileHelper {
    public static final EventsFileHelper$Companion Companion = null;
    public static final int MAX_EVENT_PROPERTY_SIZE = 80;
    private Function1 debugEventCallback;
    private final Function1 eventDeserializer;
    private final Function1 eventSerializer;
    private final FileHelper fileHelper;
    private final String filePath;

    static <clinit>() {
        new EventsFileHelper$Companion(0);
        Companion = new EventsFileHelper$Companion(..);
        return;
    }

    public EventsFileHelper(FileHelper p0, String p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        new Object();
        fileHelper = p0;
        filePath = p1;
        eventSerializer = p2;
        eventDeserializer = p3;
        return;
    }

    public EventsFileHelper(FileHelper p0, String p1, Function1 p2, Function1 p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p4)) goto L_b;
      L_b:
        new EventsFileHelper(p0, p1, 0, 0);
        return;
    }

    public static final Event access$mapToEvent(EventsFileHelper p0, String p1) {
        p0.mapToEvent(p1);
        return EventsFileHelper.mapToEvent(..);
    }

    private final Event mapToEvent(String p0) {
        if (if-nez(eventDeserializer)) goto L_20;
        if (if-eqz(debugEventCallback)) goto L_a6;
        c.c();
        new DebugEvent(DebugEventName.DESERIALIZATION_ERROR, c.c(..));
        debugEventCallback.invoke(new DebugEvent(..));
        return 0;
      L_20:
        eventDeserializer.invoke(new DebugEvent(..));
        return Function1.invoke(..);
      L_2d:
        if (if-eqz(debugEventCallback)) goto L_56;
        new MapBuilder();
        new MapBuilder(..).put("exceptionType", "IllegalArgumentException");
        Function1.invoke(..).getMessage();
        if (if-eqz(Throwable.getMessage(..))) goto L_4a;
        pw5.D(80, Throwable.getMessage(..));
        new MapBuilder(..).put("message", pw5.D(..));
      L_4a:
        new MapBuilder(..).b();
        new DebugEvent(DebugEventName.DESERIALIZATION_ERROR, MapBuilder.b(..));
        debugEventCallback.invoke(new DebugEvent(..));
      L_56:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder(DebugEventName.DESERIALIZATION_ERROR);
        new StringBuilder(..).append(new DebugEvent(..));
        new StringBuilder(..).toString();
        LogHandler.e(c.c(..), StringBuilder.toString(..), Function1.invoke(..));
      L_6a:
        if (if-eqz(debugEventCallback)) goto L_93;
        new MapBuilder();
        new MapBuilder(..).put(new DebugEvent(..), "SerializationException");
        Function1.invoke(..).getMessage();
        if (if-eqz(Throwable.getMessage(..))) goto L_87;
        pw5.D(80, Throwable.getMessage(..));
        new MapBuilder(..).put(new StringBuilder(..), pw5.D(..));
      L_87:
        new MapBuilder(..).b();
        new DebugEvent(DebugEventName.DESERIALIZATION_ERROR, MapBuilder.b(..));
        debugEventCallback.invoke(new DebugEvent(..));
      L_93:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder(DebugEventName.DESERIALIZATION_ERROR);
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).toString();
        LogHandler.e(c.c(..), StringBuilder.toString(..), Function1.invoke(..));
      L_a6:
        return 0;
    }

    public final void appendEvent(Event p0) {
        p0.getClass();
        new StringBuilder();
        if (if-eqz(eventSerializer)) goto L_1e;
        eventSerializer.invoke(p0);
        if (if-nez(Function1.invoke(..))) goto L_22;
      L_1e:
        p0.toString();
      L_22:
        new StringBuilder(..).append(Event.toString(..));
        new StringBuilder(..).append(10);
        new StringBuilder(..).toString();
        fileHelper.appendToFile(filePath, StringBuilder.toString(..));
        return;
      L_33:
        if (if-eqz(debugEventCallback)) goto L_72;
        new MapBuilder();
        StringBuilder.toString(..).getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        if (if-nez(nz2.getSimpleName(..))) goto L_52;
      L_52:
        new MapBuilder(..).put("exceptionType", "Unknown");
        StringBuilder.toString(..).getMessage();
        if (if-eqz(Throwable.getMessage(..))) goto L_66;
        pw5.D(80, Throwable.getMessage(..));
        new MapBuilder(..).put("message", pw5.D(..));
      L_66:
        new MapBuilder(..).b();
        new DebugEvent(DebugEventName.APPEND_EVENT_EXCEPTION, MapBuilder.b(..));
        debugEventCallback.invoke(new DebugEvent(..));
      L_72:
        throw StringBuilder.toString(..);
      L_73:
        throw StringBuilder.toString(..);
    }

    public final void clear(int p0) {
        new EventsFileHelper$clear$1(this);
        fileHelper.removeFirstLinesFromFile(filePath, p0, new EventsFileHelper$clear$1(..));
        return;
        throw p0;
    }

    public final void deleteFile() {
        fileHelper.deleteFile(filePath);
        if (if-nez(FileHelper.deleteFile(..))) goto L_4a;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_4a;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder("Failed to delete events file in ");
        new StringBuilder(..).append(filePath);
        new StringBuilder(..).append(46);
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), StringBuilder.toString(..));
      L_4a:
        return;
      L_4c:
        throw StringBuilder.toString(..);
    }

    public final double fileSizeInKB() {
        fileHelper.fileSizeInKB(filePath);
        return FileHelper.fileSizeInKB(..);
        throw FileHelper.fileSizeInKB(..);
    }

    public final Function1 getDebugEventCallback() {
        return debugEventCallback;
    }

    public final void readFile(Function1 p0) {
        p0.getClass();
        if (if-eqz(eventDeserializer)) goto L_22;
        fileHelper.fileIsEmpty(filePath);
        if (if-eqz(FileHelper.fileIsEmpty(..))) goto L_13;
      L_13:
        new EventsFileHelper$readFile$1(p0, this);
        fileHelper.readFilePerLines(filePath, new EventsFileHelper$readFile$1(..));
      L_22:
        p0.invoke(kl1.a);
      L_27:
        return;
      L_29:
        throw p0;
    }

    public final void readFileAsJson(Function1 p0) {
        p0.getClass();
        fileHelper.fileIsEmpty(filePath);
        if (if-eqz(FileHelper.fileIsEmpty(..))) goto L_16;
        p0.invoke(kl1.a);
      L_16:
        new EventsFileHelper$readFileAsJson$1(p0);
        fileHelper.readFilePerLines(filePath, new EventsFileHelper$readFileAsJson$1(..));
      L_22:
        return;
      L_24:
        throw p0;
    }

    public final void setDebugEventCallback(Function1 p0) {
        debugEventCallback = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.FileExtensionsKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class FileExtensionsKt {
    private static final double BYTE_UNIT_CONVERSION = 1024.0;

    public static final long getSizeInBytes(File p0) {
        p0.getClass();
        p0.length();
        return File.length(..);
    }

    public static final double getSizeInKB(File p0) {
        p0.getClass();
        FileExtensionsKt.getSizeInBytes(p0);
        return FileExtensionsKt.getSizeInBytes(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.IsDebugBuildProvider
// ============================================================
package com.revenuecat.purchases.utils;

public abstract class IsDebugBuildProvider {
    public abstract boolean invoke() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.Iso8601Utils
// ============================================================
package com.revenuecat.purchases.utils;

public final class Iso8601Utils {
    private static final String GMT_ID = "GMT";
    private static final TimeZone TIMEZONE_Z;

    static <clinit>() {
        TimeZone.getTimeZone("GMT");
        TIMEZONE_Z = TimeZone.getTimeZone(..);
        return;
    }

    public Iso8601Utils() {
        new Object();
        return;
    }

    private static boolean checkOffset(String p0, int p1, char p2) {
        p0.length();
        if (if-ge(p1, String.length(..))) goto L_e;
        p0.charAt(p1);
        if (if-ne(String.charAt(..), p2)) goto L_e;
        return 1;
      L_e:
        return 0;
    }

    public static String format(Date p0) {
        new GregorianCalendar(Iso8601Utils.TIMEZONE_Z, Locale.US);
        new GregorianCalendar(..).setTime(p0);
        new StringBuilder(24);
        new GregorianCalendar(..).get(1);
        Iso8601Utils.padInt(new StringBuilder(..), Calendar.get(..), 4);
        new StringBuilder(..).append(45);
        new GregorianCalendar(..).get(2);
        Iso8601Utils.padInt(new StringBuilder(..), Calendar.get(..), 2);
        new StringBuilder(..).append(45);
        new GregorianCalendar(..).get(5);
        Iso8601Utils.padInt(new StringBuilder(..), Calendar.get(..), 2);
        new StringBuilder(..).append(84);
        new GregorianCalendar(..).get(11);
        Iso8601Utils.padInt(new StringBuilder(..), Calendar.get(..), 2);
        new StringBuilder(..).append(58);
        new GregorianCalendar(..).get(12);
        Iso8601Utils.padInt(new StringBuilder(..), Calendar.get(..), 2);
        new StringBuilder(..).append(58);
        new GregorianCalendar(..).get(13);
        Iso8601Utils.padInt(new StringBuilder(..), Calendar.get(..), 2);
        new StringBuilder(..).append(46);
        new GregorianCalendar(..).get(14);
        Iso8601Utils.padInt(new StringBuilder(..), Calendar.get(..), 3);
        new StringBuilder(..).append(90);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    private static int indexOfNonDigit(String p0, int p1) {
      L_0:
        p0.length();
        if (if-ge(p1, String.length(..))) goto L_17;
        p0.charAt(p1);
        if (if-lt(String.charAt(..), 48)) goto L_16;
        if (if-le(String.charAt(..), 57)) goto L_13;
      L_13:
      L_16:
        return p1;
      L_17:
        p0.length();
        return String.length(..);
    }

    private static void padInt(StringBuilder p0, int p1, int p2) {
        Integer.toString(p1);
        Integer.toString(..).length();
      L_9:
        if (if-lez(p2)) goto L_13;
        p0.append(48);
      L_13:
        p0.append(Integer.toString(..));
        return;
    }

    public static Date parse(String p0) {
        Iso8601Utils.parseInt(p0, 0, 4);
        Iso8601Utils.checkOffset(p0, 4, 45);
        if (if-eqz(Iso8601Utils.checkOffset(..))) goto L_17;
      L_17:
        Iso8601Utils.parseInt(p0, 5, Iso8601Utils.checkOffset(..));
        Iso8601Utils.checkOffset(p0, Iso8601Utils.checkOffset(..), 45);
        if (if-eqz(Iso8601Utils.checkOffset(..))) goto L_25;
      L_25:
        Iso8601Utils.parseInt(p0, Iso8601Utils.checkOffset(..), 5);
        Iso8601Utils.checkOffset(p0, 5, 84);
        if (if-nez(Iso8601Utils.checkOffset(..))) goto L_48;
        p0.length();
        if (if-gt(String.length(..), 5)) goto L_48;
        new GregorianCalendar(Iso8601Utils.parseInt(..), Iso8601Utils.parseInt(..), Iso8601Utils.parseInt(..));
        new GregorianCalendar(..).getTime();
        return Calendar.getTime(..);
      L_48:
        if (if-eqz(Iso8601Utils.checkOffset(..))) goto L_c9;
        Iso8601Utils.parseInt(p0, 5, Iso8601Utils.checkOffset(..));
        Iso8601Utils.checkOffset(p0, Iso8601Utils.checkOffset(..), 58);
        if (if-eqz(Iso8601Utils.checkOffset(..))) goto L_60;
      L_60:
        Iso8601Utils.parseInt(p0, Iso8601Utils.checkOffset(..), Iso8601Utils.checkOffset(..));
        Iso8601Utils.checkOffset(p0, Iso8601Utils.checkOffset(..), 58);
        if (if-eqz(Iso8601Utils.checkOffset(..))) goto L_6f;
      L_6f:
        p0.length();
        if (if-le(String.length(..), Iso8601Utils.checkOffset(..))) goto L_c2;
        p0.charAt(Iso8601Utils.checkOffset(..));
        if (if-eq(String.charAt(..), 90)) goto L_c2;
        if (if-eq(String.charAt(..), 43)) goto L_c2;
        if (if-eq(String.charAt(..), 45)) goto L_c2;
        Iso8601Utils.parseInt(p0, Iso8601Utils.checkOffset(..), String.charAt(..));
        if (if-le(Iso8601Utils.parseInt(..), 59)) goto L_8f;
        if (if-ge(Iso8601Utils.parseInt(..), 63)) goto L_8f;
      L_8f:
        Iso8601Utils.checkOffset(p0, String.charAt(..), 46);
        if (if-eqz(Iso8601Utils.checkOffset(..))) goto L_bc;
        Iso8601Utils.indexOfNonDigit(p0, Iso8601Utils.checkOffset(..));
        Math.min(Iso8601Utils.indexOfNonDigit(..), Iso8601Utils.checkOffset(..));
        Iso8601Utils.parseInt(p0, String.charAt(..), Math.min(..));
        Math.pow(Color(0x40240000), 90, Math.min(..), String.charAt(..));
      L_bc:
      L_c2:
      L_c7:
      L_c9:
      L_cd:
        p0.length();
        if (if-le(String.length(..), 0)) goto L_184;
        p0.charAt(0);
        if (if-ne(String.charAt(..), 90)) goto L_df;
      L_df:
        if (if-eq(String.charAt(..), 43)) goto L_fd;
        if (if-ne(String.charAt(..), 45)) goto L_e6;
      L_e6:
        new StringBuilder("Invalid time zone indicator '");
        new StringBuilder(..).append(String.charAt(..));
        new StringBuilder(..).append("'");
        new StringBuilder(..).toString();
        new IndexOutOfBoundsException(StringBuilder.toString(..));
        throw new IndexOutOfBoundsException(..);
      L_fd:
        p0.substring(0);
        "+0000".equals(String.substring(..));
        if (if-nez(String.equals(..))) goto L_153;
        "+00:00".equals(String.substring(..));
        if (if-eqz(String.equals(..))) goto L_112;
      L_112:
        StringBuilder.toString(..).concat(String.substring(..));
        TimeZone.getTimeZone(String.concat(..));
        TimeZone.getTimeZone(..).getID();
        TimeZone.getID(..).equals(String.concat(..));
        if (if-nez(String.equals(..))) goto L_151;
        TimeZone.getID(..).replace(":", "");
        String.replace(..).equals(String.concat(..));
        if (if-eqz(String.equals(..))) goto L_133;
      L_133:
        new StringBuilder(new IndexOutOfBoundsException(..));
        new StringBuilder(..).append(String.concat(..));
        new StringBuilder(..).append(" given, resolves to ");
        TimeZone.getTimeZone(..).getID();
        new StringBuilder(..).append(TimeZone.getID(..));
        new StringBuilder(..).toString();
        new IndexOutOfBoundsException(StringBuilder.toString(..));
        throw new IndexOutOfBoundsException(..);
      L_151:
      L_153:
      L_155:
        new GregorianCalendar(Iso8601Utils.TIMEZONE_Z);
        new GregorianCalendar(..).setLenient(0);
        new GregorianCalendar(..).set(1, Iso8601Utils.parseInt(..));
        new GregorianCalendar(..).set(2, Iso8601Utils.parseInt(..));
        new GregorianCalendar(..).set(5, Iso8601Utils.parseInt(..));
        new GregorianCalendar(..).set(11, new StringBuilder(..));
        new GregorianCalendar(..).set(12, 0);
        new GregorianCalendar(..).set(13, 0);
        new GregorianCalendar(..).set(14, 0);
        new GregorianCalendar(..).getTime();
        return Calendar.getTime(..);
      L_184:
        new IllegalArgumentException("No time zone indicator");
        throw new IllegalArgumentException(..);
      L_18c:
        db0.i("Not an RFC 3339 date: ", p0);
        new SerializationException(db0.i(..), new IllegalArgumentException(..));
        throw new SerializationException(..);
    }

    private static int parseInt(String p0, int p1, int p2) {
        if (if-ltz(p1)) goto L_51;
        p0.length();
        if (if-gt(p2, String.length(..))) goto L_51;
        if (if-gt(p1, p2)) goto L_51;
        if (if-ge(p1, p2)) goto L_2c;
        p0.charAt(p1);
        Character.digit(String.charAt(..), 10);
        if (if-ltz(Character.digit(..))) goto L_1e;
      L_1e:
        p0.substring(p1, p2);
        "Invalid number: ".concat(String.substring(..));
        new NumberFormatException(String.concat(..));
        throw new NumberFormatException(..);
      L_2c:
      L_2e:
        if (if-ge(p1, p2)) goto L_4f;
        String.concat(..).charAt(p1);
        Character.digit(String.charAt(..), new NumberFormatException(..));
        if (if-ltz(Character.digit(..))) goto L_41;
      L_41:
        String.concat(..).substring(p1, p2);
        "Invalid number: ".concat(String.substring(..));
        new NumberFormatException(String.concat(..));
        throw new NumberFormatException(..);
      L_4f:
        return String.concat(..);
      L_51:
        new NumberFormatException(String.concat(..));
        throw new NumberFormatException(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.JSONArrayExtensionsKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class JSONArrayExtensionsKt {
    public static final List replaceJsonNullWithKotlinNull(List p0) {
        p0.getClass();
        ok0.p(p0, 10);
        new ArrayList(ok0.p(..));
        p0.iterator();
      L_12:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3f;
        Iterable.iterator(..).next();
        if (if-eqz(v2)) goto L_27;
        JSONObjectExtensionsKt.replaceJsonNullWithKotlinNull(Iterator.next(..));
      L_27:
        if (if-eqz(v2)) goto L_32;
        JSONArrayExtensionsKt.replaceJsonNullWithKotlinNull(JSONObjectExtensionsKt.replaceJsonNullWithKotlinNull(..));
      L_32:
        Intrinsics.c(JSONArrayExtensionsKt.replaceJsonNullWithKotlinNull(..), JSONObject.NULL);
        if (if-eqz(Intrinsics.c(..))) goto L_3b;
      L_3b:
        new ArrayList(..).add(0);
      L_3f:
        return new ArrayList(..);
    }

    public static final List toList(JSONArray p0) {
        p0.getClass();
        new ArrayList();
        p0.length();
      L_d:
        if (if-ge(0, JSONArray.length(..))) goto L_2f;
        p0.get(0);
        if (if-eqz(v4)) goto L_1f;
        JSONObjectExtensionsKt.toMap(JSONArray.get(..), 1);
      L_1f:
        if (if-eqz(1)) goto L_29;
        JSONArrayExtensionsKt.toList(JSONObjectExtensionsKt.toMap(..));
      L_29:
        new ArrayList(..).add(JSONArrayExtensionsKt.toList(..));
      L_2f:
        return new ArrayList(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.JSONObjectExtensionsKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class JSONObjectExtensionsKt {
    public static final JSONObject copy(JSONObject p0, boolean p1) {
        p0.getClass();
        JSONObjectExtensionsKt.toMap(p0, p1);
        new JSONObject(JSONObjectExtensionsKt.toMap(..));
        return new JSONObject(..);
    }

    public static JSONObject copy$default(JSONObject p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        JSONObjectExtensionsKt.copy(p0, 0);
        return JSONObjectExtensionsKt.copy(..);
    }

    public static final Date getDate(JSONObject p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.getString(p1);
        Iso8601Utils.parse(JSONObject.getString(..));
        Iso8601Utils.parse(..).getClass();
        return Iso8601Utils.parse(..);
    }

    public static final Integer getNullableInt(JSONObject p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.isNull(p1);
        if (if-nez(JSONObject.isNull(..))) goto L_e;
      L_e:
      L_f:
        if (if-eqz(0)) goto L_1a;
        0.getInt(p1);
        Integer.valueOf(JSONObject.getInt(..));
        return Integer.valueOf(..);
      L_1a:
        return 0;
    }

    public static final String getNullableString(JSONObject p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.isNull(p1);
        if (if-nez(JSONObject.isNull(..))) goto L_e;
      L_e:
      L_f:
        if (if-eqz(0)) goto L_16;
        0.getString(p1);
        return JSONObject.getString(..);
      L_16:
        return 0;
    }

    public static final Date optDate(JSONObject p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.isNull(p1);
        if (if-nez(JSONObject.isNull(..))) goto L_e;
      L_e:
      L_f:
        if (if-eqz(0)) goto L_16;
        JSONObjectExtensionsKt.getDate(0, p1);
        return JSONObjectExtensionsKt.getDate(..);
      L_16:
        return 0;
    }

    public static final Integer optNullableInt(JSONObject p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.has(p1);
        if (if-eqz(JSONObject.has(..))) goto L_e;
      L_e:
      L_f:
        if (if-eqz(0)) goto L_16;
        JSONObjectExtensionsKt.getNullableInt(0, p1);
        return JSONObjectExtensionsKt.getNullableInt(..);
      L_16:
        return 0;
    }

    public static final Long optNullableLong(JSONObject p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.has(p1);
        if (if-eqz(JSONObject.has(..))) goto L_14;
        p0.isNull(p1);
        if (if-nez(JSONObject.isNull(..))) goto L_14;
      L_14:
      L_15:
        if (if-eqz(0)) goto L_20;
        0.getLong(p1);
        Long.valueOf(JSONObject.getLong(..), p1);
        return Long.valueOf(..);
      L_20:
        return 0;
    }

    public static final String optNullableString(JSONObject p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.has(p1);
        if (if-eqz(JSONObject.has(..))) goto L_e;
      L_e:
      L_f:
        if (if-eqz(0)) goto L_16;
        JSONObjectExtensionsKt.getNullableString(0, p1);
        return JSONObjectExtensionsKt.getNullableString(..);
      L_16:
        return 0;
    }

    public static final Map replaceJsonNullWithKotlinNull(Map p0) {
        p0.getClass();
        p0.size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_1a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_51;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        if (if-eqz(v3)) goto L_39;
        JSONObjectExtensionsKt.replaceJsonNullWithKotlinNull(Map$Entry.getValue(..));
      L_39:
        if (if-eqz(v3)) goto L_44;
        JSONArrayExtensionsKt.replaceJsonNullWithKotlinNull(JSONObjectExtensionsKt.replaceJsonNullWithKotlinNull(..));
      L_44:
        Intrinsics.c(JSONArrayExtensionsKt.replaceJsonNullWithKotlinNull(..), JSONObject.NULL);
        if (if-eqz(Intrinsics.c(..))) goto L_4d;
      L_4d:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), 0);
      L_51:
        return new LinkedHashMap(..);
    }

    public static final Map toMap(JSONObject p0, boolean p1) {
        p0.getClass();
        p0.keys();
        JSONObject.keys(..).getClass();
        bh5.c(JSONObject.keys(..));
        new JSONObjectExtensionsKt$toMap$1(p1, p0);
        a.q(bh5.c(..), new JSONObjectExtensionsKt$toMap$1(..));
        c.n(a.q(..));
        return c.n(..);
    }

    public static Map toMap$default(JSONObject p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        JSONObjectExtensionsKt.toMap(p0, 0);
        return JSONObjectExtensionsKt.toMap(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.JSONObjectParceler
// ============================================================
package com.revenuecat.purchases.utils;

public final class JSONObjectParceler {
    public static final JSONObjectParceler INSTANCE;

    static <clinit>() {
        new JSONObjectParceler();
        INSTANCE = new JSONObjectParceler(..);
        return;
    }

    private JSONObjectParceler() {
        new Object();
        return;
    }

    public Object create(Parcel p0) {
        JSONObjectParceler.create(p0);
        return JSONObjectParceler.create(..);
    }

    public JSONObject create(Parcel p0) {
        p0.getClass();
        p0.readString();
        new JSONObject(Parcel.readString(..));
        return new JSONObject(..);
    }

    public Object[] newArray(int p0) {
        JSONObjectParceler.newArray(p0);
        return JSONObjectParceler.newArray(..);
    }

    public JSONObject[] newArray(int p0) {
        new Error("Generated by Android Extensions automatically");
        throw new Error(..);
    }

    public void write(Object p0, Parcel p1, int p2) {
        JSONObjectParceler.write(p0, p1, p2);
        return;
    }

    public void write(JSONObject p0, Parcel p1, int p2) {
        p0.getClass();
        p1.getClass();
        p0.toString();
        p1.writeString(JSONObject.toString(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.JsonElementExtensionsKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class JsonElementExtensionsKt {
    public static final Map asMap(b p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_4a;
        vv2.h(p0);
        d.entrySet();
        ok0.p(Map.entrySet(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_22;
      L_22:
        new LinkedHashMap(16);
        Map.entrySet(..).iterator();
      L_2b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_49;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        JsonElementExtensionsKt.getExtractedContent(Map$Entry.getValue(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), JsonElementExtensionsKt.getExtractedContent(..));
      L_49:
        return new LinkedHashMap(..);
      L_4a:
        return 0;
    }

    private static final Object getExtractedContent(b p0) {
        if (if-eqz(v0)) goto L_45;
        vv2.i(p0);
        d.b();
        if (if-eqz(d.b(..))) goto L_14;
        d.a();
        return d.a(..);
      L_14:
        vv2.e(d.a(..));
        if (if-nez(vv2.e(..))) goto L_44;
        vv2.f(d.a(..));
        if (if-nez(vv2.f(..))) goto L_44;
        vv2.j(d.a(..));
        if (if-nez(vv2.j(..))) goto L_44;
        d.a(..).a();
        c.g(d.a(..));
        if (if-nez(c.g(..))) goto L_44;
        d.a(..).a();
        c.f(d.a(..));
        if (if-nez(c.f(..))) goto L_44;
        if (if-eqz(c.f(..))) goto L_3f;
        return 0;
      L_3f:
        d.a(..).a();
        return d.a(..);
      L_44:
        return c.f(..);
      L_45:
        if (if-eqz(c.f(..))) goto L_73;
        vv2.g(d.a(..));
        ok0.p(vv2.g(..), 10);
        new ArrayList(ok0.p(..));
        d.iterator();
      L_5e:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_72;
        List.iterator(..).next();
        JsonElementExtensionsKt.getExtractedContent(Iterator.next(..));
        new ArrayList(..).add(JsonElementExtensionsKt.getExtractedContent(..));
      L_72:
        return new ArrayList(..);
      L_73:
        if (if-eqz(new ArrayList(..))) goto L_b7;
        vv2.h(List.iterator(..));
        d.entrySet();
        ok0.p(Map.entrySet(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_90;
      L_90:
        new LinkedHashMap(16);
        Map.entrySet(..).iterator();
      L_99:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b7;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        JsonElementExtensionsKt.getExtractedContent(Map$Entry.getValue(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), JsonElementExtensionsKt.getExtractedContent(..));
      L_b7:
        return new LinkedHashMap(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.LocaleExtensionsKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class LocaleExtensionsKt {
    public static final Locale convertToCorrectlyFormattedLocale(Locale p0) {
        p0.getClass();
        p0.toString();
        Locale.toString(..).getClass();
        LocaleExtensionsKt.toLocale(Locale.toString(..));
        return LocaleExtensionsKt.toLocale(..);
    }

    public static final List getDefaultLocales() {
        yh3.c();
        LocaleExtensionsKt.toList(yh3.c(..));
        return LocaleExtensionsKt.toList(..);
    }

    private static final String inferScript(Locale p0) {
        p0.getScript();
        if (if-eqz(Locale.getScript(..))) goto L_15;
        Locale.getScript(..).length();
        if (if-nez(CharSequence.length(..))) goto L_d;
      L_d:
        p0.getScript();
        Locale.getScript(..).getClass();
        return Locale.getScript(..);
      L_15:
        Locale.getScript(..).getLanguage();
        Intrinsics.c(Locale.getLanguage(..), "zh");
        if (if-eqz(Intrinsics.c(..))) goto L_75;
        Locale.getScript(..).getCountry();
        if (if-eqz(Locale.getCountry(..))) goto L_75;
        Locale.getCountry(..).hashCode();
        if (if-eq(String.hashCode(..), 2155)) goto L_69;
        if (if-eq(String.hashCode(..), 2307)) goto L_5d;
        if (if-eq(String.hashCode(..), 2466)) goto L_54;
        if (if-eq(String.hashCode(..), 2644)) goto L_4b;
        if (if-eq(String.hashCode(..), 2691)) goto L_42;
      L_42:
        Locale.getCountry(..).equals("TW");
        if (if-nez(String.equals(..))) goto L_66;
      L_4b:
        String.equals(..).equals("SG");
        if (if-nez(String.equals(..))) goto L_72;
      L_54:
        String.equals(..).equals("MO");
        if (if-nez(String.equals(..))) goto L_66;
      L_5d:
        String.equals(..).equals("HK");
        if (if-nez(String.equals(..))) goto L_66;
      L_66:
        return "Hant";
      L_69:
        "Hant".equals("CN");
        if (if-nez(String.equals(..))) goto L_72;
      L_72:
        return "Hans";
      L_75:
        return "";
    }

    public static final boolean sharedLanguageCodeWith(Locale p0, Locale p1) {
        p0.getClass();
        p1.getClass();
        p0.getISO3Language();
        p1.getISO3Language();
        Intrinsics.c(Locale.getISO3Language(..), Locale.getISO3Language(..));
        LocaleExtensionsKt.inferScript(p0);
        LocaleExtensionsKt.inferScript(p1);
        Intrinsics.c(LocaleExtensionsKt.inferScript(..), LocaleExtensionsKt.inferScript(..));
        if (if-eqz(Intrinsics.c(..))) goto L_24;
        if (if-eqz(Intrinsics.c(..))) goto L_24;
        return 1;
      L_24:
        return 0;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Locale ");
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(" or ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(" can't obtain ISO3 language code (");
        new StringBuilder(..).append(Intrinsics.c(..));
        new StringBuilder(..).append("). Falling back to language.");
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        0.getLanguage();
        p1.getLanguage();
        Intrinsics.c(Locale.getLanguage(..), Locale.getLanguage(..));
        return Intrinsics.c(..);
    }

    private static final List toList(yh3 p0) {
        a.size();
      L_b:
        if (if-ge(0, LocaleList.size(..))) goto L_16;
        p0.b(0);
      L_16:
        yp.v(v1);
        return yp.v(..);
    }

    public static final Locale toLocale(String p0) {
        p0.getClass();
        d.r(p0, "_", "-");
        Locale.forLanguageTag(d.r(..));
        Locale.forLanguageTag(..).getClass();
        return Locale.forLanguageTag(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.MapExtensionsKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class MapExtensionsKt {
    public static final Map filterNotNullValues(Map p0) {
        p0.getClass();
        new LinkedHashMap();
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_10:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2e;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        if (if-eqz(Map$Entry.getValue(..))) goto L_10;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_2e:
        return new LinkedHashMap(..);
    }

    public static final String getStringValueForPrimitive(Map p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.get(p1);
        if (if-nez(Map.get(..))) goto L_e;
        return 0;
      L_e:
        if (if-eqz(v0)) goto L_15;
      L_15:
      L_17:
        if (if-eqz(1)) goto L_1b;
      L_1b:
      L_1d:
        if (if-eqz(1)) goto L_20;
      L_20:
      L_22:
        if (if-eqz(1)) goto L_2f;
        Map.get(..).toString();
        StringsKt.N(Object.toString(..));
        if (if-nez(StringsKt.N(..))) goto L_2f;
        return Object.toString(..);
      L_2f:
        return 0;
    }

    public static final Map mapNotNullKeys(Map p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        p0.size();
        new LinkedHashMap(Map.size(..));
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_17:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_31;
        Set.iterator(..).next();
        p1.invoke(Iterator.next(..));
        if (if-eqz(Function1.invoke(..))) goto L_17;
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Function1.invoke(..), Map$Entry.getValue(..));
      L_31:
        return new LinkedHashMap(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.OfferingImagePreDownloader
// ============================================================
package com.revenuecat.purchases.utils;

public final class OfferingImagePreDownloader {
    private final PaywallAssetWarming assetWarming;

    public OfferingImagePreDownloader(PaywallAssetWarming p0) {
        p0.getClass();
        new Object();
        assetWarming = p0;
        return;
    }

    private final void downloadV1Images(Offering p0) {
        p0.getPaywall();
        if (if-nez(Offering.getPaywall(..))) goto L_7;
        return;
      L_7:
        Offering.getPaywall(..).getConfig();
        PaywallData.getConfig(..).getImages();
        PaywallData$Configuration$Images.getAll$purchases_defaultsRelease();
        ok0.p(PaywallData$Configuration$Images.getAll$purchases_defaultsRelease(..), 10);
        new ArrayList(ok0.p(..));
        Iterable.iterator();
      L_22:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4a;
        Iterable.iterator(..).next();
        Offering.getPaywall(..).getAssetBaseURL();
        PaywallData.getAssetBaseURL(..).toString();
        Uri.parse(URL.toString(..));
        Uri.parse(..).buildUpon();
        Uri.buildUpon(..).path(Iterator.next(..));
        Uri$Builder.path(..).build();
        new ArrayList(..).add(Uri$Builder.build(..));
      L_4a:
        assetWarming.warmImages(new ArrayList(..));
        return;
    }

    private final void downloadV2Images(Offering p0) {
        PaywallComponentAssetsKt.baseComponentsConfig(p0);
        if (if-eqz(PaywallComponentAssetsKt.baseComponentsConfig(..))) goto L_29;
        PaywallComponentAssetsKt.collectAssets(PaywallComponentAssetsKt.baseComponentsConfig(..));
        if (if-nez(PaywallComponentAssetsKt.collectAssets(..))) goto L_d;
      L_d:
        PaywallComponentAssets.getImageUris();
        assetWarming.warmImages(PaywallComponentAssets.getImageUris(..));
        PaywallComponentAssets.getWebViewUrls();
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_29;
        assetWarming.prebootWebView();
      L_29:
        return;
    }

    public final void preDownloadOfferingImages(Offering p0) {
        p0.getClass();
        assetWarming.isAvailable();
        if (if-nez(PaywallAssetWarming.isAvailable(..))) goto L_35;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_34;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "OfferingImagePreDownloader won't pre-download images");
      L_34:
        return;
      L_35:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_51;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "OfferingImagePreDownloader: starting image download");
      L_51:
        StringBuilder.toString(..).downloadV1Images(LogWrapperKt.getCurrentLogHandler(..));
        StringBuilder.toString(..).downloadV2Images(LogWrapperKt.getCurrentLogHandler(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.OfferingVideoPredownloader
// ============================================================
package com.revenuecat.purchases.utils;

public final class OfferingVideoPredownloader {
    private final PaywallAssetWarming assetWarming;
    private final FileRepository fileRepository;

    public OfferingVideoPredownloader(Context p0, PaywallAssetWarming p1, FileRepository p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        assetWarming = p1;
        fileRepository = p2;
        return;
    }

    public OfferingVideoPredownloader(Context p0, PaywallAssetWarming p1, FileRepository p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_b;
        new DefaultFileRepository(p0, 0, 2, 0);
      L_b:
        new OfferingVideoPredownloader(p0, p1, new DefaultFileRepository(..));
        return;
    }

    public final void downloadVideos(Offering p0) {
        p0.getClass();
        assetWarming.isAvailable();
        if (if-nez(PaywallAssetWarming.isAvailable(..))) goto L_c;
      L_c:
        PaywallComponentAssetsKt.baseComponentsConfig(p0);
        if (if-eqz(PaywallComponentAssetsKt.baseComponentsConfig(..))) goto L_56;
        PaywallComponentsConfig.getStack();
        if (if-nez(PaywallComponentsConfig.getStack(..))) goto L_19;
      L_19:
        PaywallComponentFilterExtensionKt.flatten(PaywallComponentsConfig.getStack(..));
        new ArrayList();
        Iterable.iterator();
      L_26:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_38;
        Iterable.iterator(..).next();
        if (if-eqz(v2)) goto L_26;
        new ArrayList(..).add(Iterator.next(..));
      L_38:
        new ArrayList(..).iterator();
      L_3c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_56;
        Iterable.iterator(..).next();
        Iterator.next(..).getSource();
        OfferingVideoPredownloaderKt.access$checkedUrls(VideoComponent.getSource(..));
        fileRepository.prefetch(OfferingVideoPredownloaderKt.access$checkedUrls(..));
      L_56:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.OfferingVideoPredownloaderKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class OfferingVideoPredownloaderKt {
    public static final List access$checkedUrls(ThemeVideoUrls p0) {
        OfferingVideoPredownloaderKt.checkedUrls(p0);
        return OfferingVideoPredownloaderKt.checkedUrls(..);
    }

    private static final List checkedUrls(ThemeVideoUrls p0) {
        p0.getLight();
        ThemeVideoUrls.getLight(..).getUrl();
        p0.getLight();
        ThemeVideoUrls.getLight(..).getChecksum();
        new Pair(VideoUrls.getUrl(..), VideoUrls.getChecksum(..));
        p0.getDark();
        if (if-eqz(ThemeVideoUrls.getDark(..))) goto L_30;
        ThemeVideoUrls.getDark(..).getUrl();
        if (if-eqz(VideoUrls.getUrl(..))) goto L_30;
        p0.getDark();
        ThemeVideoUrls.getDark(..).getChecksum();
        new Pair(VideoUrls.getUrl(..), VideoUrls.getChecksum(..));
      L_30:
      L_31:
        p0.getLight();
        ThemeVideoUrls.getLight(..).getUrlLowRes();
        if (if-eqz(VideoUrls.getUrlLowRes(..))) goto L_49;
        p0.getLight();
        ThemeVideoUrls.getLight(..).getChecksumLowRes();
        new Pair(VideoUrls.getUrlLowRes(..), VideoUrls.getChecksumLowRes(..));
      L_49:
      L_4a:
        p0.getDark();
        if (if-eqz(ThemeVideoUrls.getDark(..))) goto L_63;
        ThemeVideoUrls.getDark(..).getUrlLowRes();
        if (if-eqz(VideoUrls.getUrlLowRes(..))) goto L_63;
        p0.getDark();
        ThemeVideoUrls.getDark(..).getChecksumLowRes();
        new Pair(VideoUrls.getUrlLowRes(..), VideoUrls.getChecksumLowRes(..));
      L_63:
        yp.v(Pair.<init>(..));
        return yp.v(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.OfferingWebViewPrewarmer
// ============================================================
package com.revenuecat.purchases.utils;

public final class OfferingWebViewPrewarmer {
    private final PaywallAssetWarming assetWarming;

    public OfferingWebViewPrewarmer(PaywallAssetWarming p0) {
        p0.getClass();
        new Object();
        assetWarming = p0;
        return;
    }

    public final void prewarmWebViews(List p0) {
        p0.getClass();
        assetWarming.isAvailable();
        if (if-nez(PaywallAssetWarming.isAvailable(..))) goto L_c;
        return;
      L_c:
        new LinkedHashSet();
        p0.iterator();
      L_15:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        Iterable.iterator(..).next();
        PaywallComponentAssetsKt.baseComponentsConfig(Iterator.next(..));
        if (if-eqz(PaywallComponentAssetsKt.baseComponentsConfig(..))) goto L_32;
        PaywallComponentAssetsKt.collectAssets(PaywallComponentAssetsKt.baseComponentsConfig(..));
        if (if-eqz(PaywallComponentAssetsKt.collectAssets(..))) goto L_32;
        PaywallComponentAssets.getWebViewUrls();
      L_32:
      L_33:
        if (if-nez(0)) goto L_37;
      L_37:
        sk0.t(EmptySet.d, new LinkedHashSet(..));
      L_3d:
        assetWarming.warmWebViewUrls(new LinkedHashSet(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PaywallComponentAssets
// ============================================================
package com.revenuecat.purchases.utils;

public final class PaywallComponentAssets {
    private final Set imageUris;
    private final Set webViewUrls;

    public PaywallComponentAssets(Set p0, Set p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        imageUris = p0;
        webViewUrls = p1;
        return;
    }

    public static PaywallComponentAssets copy$default(PaywallComponentAssets p0, Set p1, Set p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(imageUris, webViewUrls);
        return PaywallComponentAssets.copy(..);
    }

    public final Set component1() {
        return imageUris;
    }

    public final Set component2() {
        return webViewUrls;
    }

    public final PaywallComponentAssets copy(Set p0, Set p1) {
        p0.getClass();
        p1.getClass();
        new PaywallComponentAssets(p0, p1);
        return new PaywallComponentAssets(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(imageUris, imageUris);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(webViewUrls, webViewUrls);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Set getImageUris() {
        return imageUris;
    }

    public final Set getWebViewUrls() {
        return webViewUrls;
    }

    public int hashCode() {
        imageUris.hashCode();
        webViewUrls.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PaywallComponentAssets(imageUris=");
        new StringBuilder(..).append(imageUris);
        new StringBuilder(..).append(", webViewUrls=");
        new StringBuilder(..).append(webViewUrls);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PaywallComponentAssetsKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class PaywallComponentAssetsKt {
    public static final Set access$findImageUris(Background p0) {
        PaywallComponentAssetsKt.findImageUris(p0);
        return PaywallComponentAssetsKt.findImageUris(..);
    }

    public static final Set access$findImageUris(ThemeImageUrls p0) {
        PaywallComponentAssetsKt.findImageUris(p0);
        return PaywallComponentAssetsKt.findImageUris(..);
    }

    public static final PaywallComponentsConfig baseComponentsConfig(Offering p0) {
        p0.getClass();
        p0.getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_45;
        Offering.getPaywallComponents(..).getData-d1pmJ48();
        Result.b(Offering$PaywallComponents.getData-d1pmJ48(..));
        if (if-nez(Result.b(..))) goto L_15;
      L_15:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Error deserializing paywall components data for '");
        p0.getIdentifier();
        new StringBuilder(..).append(Offering.getIdentifier(..));
        new StringBuilder(..).append("'. Skipping its assets.");
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), Result.b(..));
      L_36:
        if (if-eqz(0)) goto L_45;
        0.getComponentsConfig();
        if (if-eqz(PaywallComponentsData.getComponentsConfig(..))) goto L_45;
        ComponentsConfig.getBase();
        return ComponentsConfig.getBase(..);
      L_45:
        return 0;
    }

    public static final PaywallComponentAssets collectAssets(PaywallComponentsConfig p0) {
        p0.getClass();
        p0.getBackground();
        PaywallComponentAssetsKt.findImageUris(PaywallComponentsConfig.getBackground(..));
        CollectionsKt.p0(PaywallComponentAssetsKt.findImageUris(..));
        new LinkedHashSet();
        p0.getStack();
        p0.getHeader();
        if (if-eqz(PaywallComponentsConfig.getHeader(..))) goto L_26;
        HeaderComponent.getStack();
      L_26:
      L_27:
        p0.getStickyFooter();
        if (if-eqz(PaywallComponentsConfig.getStickyFooter(..))) goto L_31;
        StickyFooterComponent.getStack();
      L_31:
        yp.v(v5);
        yp.v(..).iterator();
      L_3f:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_76;
        ArrayList.iterator(..).next();
        PaywallComponentFilterExtensionKt.flatten(Iterator.next(..));
        Iterable.iterator();
      L_53:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3f;
        Iterable.iterator(..).next();
        PaywallComponentAssetsKt.findImageUris(Iterator.next(..));
        sk0.t(PaywallComponentAssetsKt.findImageUris(..), CollectionsKt.p0(..));
        if (if-eqz(PaywallComponentAssetsKt.findImageUris(..))) goto L_53;
        Iterator.next(..).getUrl();
        new LinkedHashSet(..).add(WebViewComponent.getUrl(..));
      L_76:
        new PaywallComponentAssets(CollectionsKt.p0(..), new LinkedHashSet(..));
        return new PaywallComponentAssets(..);
    }

    private static final Set findImageUris(PaywallComponent p0) {
        if (if-eqz(v0)) goto L_1f;
        p0.getBackground();
        PaywallComponentAssetsKt.findImageUris(StackComponent.getBackground(..));
        p0.getOverrides();
        PaywallComponentAssetsKt.imageUris(StackComponent.getOverrides(..), PaywallComponentAssetsKt$findImageUris$1.INSTANCE);
        oj5.h(PaywallComponentAssetsKt.findImageUris(..), PaywallComponentAssetsKt.imageUris(..));
        return oj5.h(..);
      L_1f:
        if (if-eqz(PaywallComponentAssetsKt.findImageUris(..))) goto L_46;
        oj5.h(..).getBaseUrl();
        Uri.parse(IconComponent.getBaseUrl(..));
        Uri.parse(..).buildUpon();
        oj5.h(..).getFormats();
        IconComponent.getFormats(..).getWebp();
        Uri.buildUpon(..).appendEncodedPath(IconComponent$Formats.getWebp(..));
        Uri$Builder.appendEncodedPath(..).build();
        mj5.b(Uri$Builder.build(..));
        return mj5.b(..);
      L_46:
        if (if-eqz(Uri.buildUpon(..))) goto L_65;
        mj5.b(..).getBackground();
        PaywallComponentAssetsKt.findImageUris(CarouselComponent.getBackground(..));
        mj5.b(..).getOverrides();
        PaywallComponentAssetsKt.imageUris(CarouselComponent.getOverrides(..), PaywallComponentAssetsKt$findImageUris$2.INSTANCE);
        oj5.h(PaywallComponentAssetsKt.findImageUris(..), PaywallComponentAssetsKt.imageUris(..));
        return oj5.h(..);
      L_65:
        if (if-eqz(PaywallComponentAssetsKt.findImageUris(..))) goto L_84;
        oj5.h(..).getBackground();
        PaywallComponentAssetsKt.findImageUris(TabsComponent.getBackground(..));
        oj5.h(..).getOverrides();
        PaywallComponentAssetsKt.imageUris(TabsComponent.getOverrides(..), PaywallComponentAssetsKt$findImageUris$3.INSTANCE);
        oj5.h(PaywallComponentAssetsKt.findImageUris(..), PaywallComponentAssetsKt.imageUris(..));
        return oj5.h(..);
      L_84:
        if (if-eqz(PaywallComponentAssetsKt.findImageUris(..))) goto L_a3;
        oj5.h(..).getSource();
        PaywallComponentAssetsKt.findImageUris(ImageComponent.getSource(..));
        oj5.h(..).getOverrides();
        PaywallComponentAssetsKt.imageUris(ImageComponent.getOverrides(..), PaywallComponentAssetsKt$findImageUris$4.INSTANCE);
        oj5.h(PaywallComponentAssetsKt.findImageUris(..), PaywallComponentAssetsKt.imageUris(..));
        return oj5.h(..);
      L_a3:
        if (if-eqz(PaywallComponentAssetsKt.findImageUris(..))) goto L_c9;
        oj5.h(..).getFallbackSource();
        if (if-eqz(VideoComponent.getFallbackSource(..))) goto L_b4;
        PaywallComponentAssetsKt.findImageUris(VideoComponent.getFallbackSource(..));
      L_b4:
        if (if-nez(PaywallComponentAssetsKt.findImageUris(..))) goto L_b8;
      L_b8:
        oj5.h(..).getOverrides();
        PaywallComponentAssetsKt.imageUris(VideoComponent.getOverrides(..), PaywallComponentAssetsKt$findImageUris$5.INSTANCE);
        oj5.h(EmptySet.d, PaywallComponentAssetsKt.imageUris(..));
        return oj5.h(..);
      L_c9:
        if (if-eqz(PaywallComponentAssetsKt$findImageUris$5.INSTANCE)) goto L_d0;
      L_d0:
      L_d2:
        if (if-eqz(1)) goto L_d6;
      L_d6:
      L_d8:
        if (if-eqz(1)) goto L_dc;
      L_dc:
      L_de:
        if (if-eqz(1)) goto L_e2;
      L_e2:
      L_e4:
        if (if-eqz(1)) goto L_e8;
      L_e8:
      L_ea:
        if (if-eqz(1)) goto L_ee;
      L_ee:
      L_f0:
        if (if-eqz(1)) goto L_f4;
      L_f4:
      L_f6:
        if (if-eqz(1)) goto L_fa;
      L_fa:
      L_fc:
        if (if-eqz(1)) goto L_100;
      L_100:
      L_102:
        if (if-eqz(1)) goto L_106;
      L_106:
      L_108:
        if (if-eqz(1)) goto L_10c;
      L_10c:
      L_10e:
        if (if-eqz(1)) goto L_111;
      L_111:
      L_113:
        if (if-eqz(1)) goto L_118;
        return EmptySet.d;
      L_118:
        ra0.d();
        return EmptySet.d;
    }

    private static final Set findImageUris(Background p0) {
        if (if-eqz(v0)) goto L_3e;
        p0.getValue();
        Background$Image.getValue(..).getLight();
        ThemeImageUrls.getLight(..).getWebpLowRes();
        ImageUrls.getWebpLowRes(..).toString();
        Uri.parse(URL.toString(..));
        p0.getValue();
        Background$Image.getValue(..).getDark();
        if (if-eqz(ThemeImageUrls.getDark(..))) goto L_35;
        ThemeImageUrls.getDark(..).getWebpLowRes();
        if (if-eqz(ImageUrls.getWebpLowRes(..))) goto L_35;
        ImageUrls.getWebpLowRes(..).toString();
        if (if-eqz(URL.toString(..))) goto L_35;
        Uri.parse(URL.toString(..));
      L_35:
        nj5.d(v3);
        return nj5.d(..);
      L_3e:
        if (if-eqz(Uri.parse(..))) goto L_7b;
        nj5.d(..).getFallbackImage();
        ThemeImageUrls.getLight();
        ThemeImageUrls.getLight(..).getWebpLowRes();
        ImageUrls.getWebpLowRes(..).toString();
        Uri.parse(URL.toString(..));
        nj5.d(..).getFallbackImage();
        ThemeImageUrls.getDark();
        if (if-eqz(ThemeImageUrls.getDark(..))) goto L_72;
        ThemeImageUrls.getDark(..).getWebpLowRes();
        if (if-eqz(ImageUrls.getWebpLowRes(..))) goto L_72;
        ImageUrls.getWebpLowRes(..).toString();
        if (if-eqz(URL.toString(..))) goto L_72;
        Uri.parse(URL.toString(..));
      L_72:
        nj5.d(v3);
        return nj5.d(..);
      L_7b:
        if (if-eqz(Uri.parse(..))) goto L_82;
      L_82:
      L_84:
        if (if-eqz(1)) goto L_87;
      L_87:
        if (if-nez(nj5.d(..))) goto L_8a;
      L_8a:
      L_8b:
        if (if-eqz(0)) goto L_90;
        return EmptySet.d;
      L_90:
        ra0.d();
        return Uri.parse(..);
    }

    private static final Set findImageUris(ThemeImageUrls p0) {
        p0.getLight();
        ThemeImageUrls.getLight(..).getWebpLowRes();
        ImageUrls.getWebpLowRes(..).toString();
        Uri.parse(URL.toString(..));
        p0.getDark();
        if (if-eqz(ThemeImageUrls.getDark(..))) goto L_27;
        ThemeImageUrls.getDark(..).getWebpLowRes();
        if (if-eqz(ImageUrls.getWebpLowRes(..))) goto L_27;
        ImageUrls.getWebpLowRes(..).toString();
        if (if-eqz(URL.toString(..))) goto L_27;
        Uri.parse(URL.toString(..));
      L_27:
      L_28:
        nj5.d(v1);
        return nj5.d(..);
    }

    private static final Set imageUris(List p0, Function1 p1) {
        if (if-eqz(p0)) goto L_28;
        new LinkedHashSet();
        p0.iterator();
      L_b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_27;
        Iterable.iterator(..).next();
        Iterator.next(..).getProperties();
        p1.invoke(ComponentOverride.getProperties(..));
        sk0.t(Function1.invoke(..), new LinkedHashSet(..));
      L_27:
        return new LinkedHashSet(..);
      L_28:
        return EmptySet.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PaywallComponentFilterExtensionKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class PaywallComponentFilterExtensionKt {
    public static final List filter(PaywallComponent p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new ArrayList();
        new cp();
        new cp(..).addLast(p0);
      L_13:
        new cp(..).isEmpty();
        if (if-nez(cp.isEmpty(..))) goto L_155;
        new cp(..).removeFirst();
        p1.invoke(cp.removeFirst(..));
        Function1.invoke(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_2e;
        new ArrayList(..).add(cp.removeFirst(..));
      L_2e:
        if (if-eqz(Boolean.booleanValue(..))) goto L_3c;
        cp.removeFirst(..).getComponents();
        new cp(..).addAll(StackComponent.getComponents(..));
      L_3c:
        if (if-eqz(Boolean.booleanValue(..))) goto L_4a;
        StackComponent.getComponents(..).getStack();
        new cp(..).addLast(PurchaseButtonComponent.getStack(..));
      L_4a:
        if (if-eqz(Boolean.booleanValue(..))) goto L_58;
        PurchaseButtonComponent.getStack(..).getStack();
        new cp(..).addLast(ButtonComponent.getStack(..));
      L_58:
        if (if-eqz(Boolean.booleanValue(..))) goto L_66;
        ButtonComponent.getStack(..).getStack();
        new cp(..).addLast(PackageComponent.getStack(..));
      L_66:
        if (if-eqz(Boolean.booleanValue(..))) goto L_74;
        PackageComponent.getStack(..).getStack();
        new cp(..).addLast(HeaderComponent.getStack(..));
      L_74:
        if (if-eqz(Boolean.booleanValue(..))) goto L_82;
        HeaderComponent.getStack(..).getStack();
        new cp(..).addLast(StickyFooterComponent.getStack(..));
      L_82:
        if (if-eqz(Boolean.booleanValue(..))) goto L_90;
        StickyFooterComponent.getStack(..).getPages();
        new cp(..).addAll(CarouselComponent.getPages(..));
      L_90:
        if (if-eqz(Boolean.booleanValue(..))) goto L_9f;
        CarouselComponent.getPages(..).getStack();
        new cp(..).addLast(TabControlButtonComponent.getStack(..));
      L_9f:
        if (if-eqz(Boolean.booleanValue(..))) goto L_f0;
        TabsComponent.getControl();
        if (if-eqz(v3)) goto L_b7;
        TabsComponent.getControl(..).getStack();
        new cp(..).addLast(TabsComponent$TabControl$Buttons.getStack(..));
      L_b7:
        if (if-eqz(v3)) goto L_c4;
        TabsComponent$TabControl$Toggle.getStack();
        new cp(..).addLast(TabsComponent$TabControl$Toggle.getStack(..));
      L_c4:
        TabsComponent.getTabs();
        ok0.p(TabsComponent.getTabs(..), 10);
        new ArrayList(ok0.p(..));
        TabsComponent.getTabs(..).iterator();
      L_d7:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_eb;
        Iterable.iterator(..).next();
        Iterator.next(..).getStack();
        new ArrayList(..).add(TabsComponent$Tab.getStack(..));
      L_eb:
        new cp(..).addAll(new ArrayList(..));
      L_f0:
        if (if-eqz(new ArrayList(..))) goto L_134;
        Iterable.iterator(..).getItems();
        new ArrayList();
        TimelineComponent.getItems(..).iterator();
      L_103:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_12f;
        Iterable.iterator(..).next();
        Iterator.next(..).getTitle();
        Iterator.next(..).getDescription();
        Iterator.next(..).getIcon();
        yp.v(3);
        sk0.t(yp.v(..), new ArrayList(..));
      L_12f:
        new cp(..).addAll(new ArrayList(..));
      L_134:
        if (if-eqz(new ArrayList(..))) goto L_13;
        Iterable.iterator(..).getCountdownStack();
        new cp(..).addLast(CountdownComponent.getCountdownStack(..));
        Iterable.iterator(..).getEndStack();
        if (if-eqz(CountdownComponent.getEndStack(..))) goto L_14a;
        new cp(..).addLast(CountdownComponent.getEndStack(..));
      L_14a:
        Iterable.iterator(..).getFallback();
        if (if-eqz(CountdownComponent.getFallback(..))) goto L_13;
        new cp(..).addLast(CountdownComponent.getFallback(..));
      L_155:
        return new ArrayList(..);
    }

    public static final List flatten(PaywallComponent p0) {
        p0.getClass();
        PaywallComponentFilterExtensionKt.filter(p0, PaywallComponentFilterExtensionKt$flatten$1.INSTANCE);
        return PaywallComponentFilterExtensionKt.filter(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PreviewOfferingParser
// ============================================================
package com.revenuecat.purchases.utils;

final class PreviewOfferingParser extends OfferingParser {
    public PreviewOfferingParser() {
        new OfferingParser(0, 1, 0);
        return;
    }

    public StoreProduct findMatchingProduct(Map p0, JSONObject p1) {
        Integer.valueOf(1);
        p0.getClass();
        p1.getClass();
        p1.getString("identifier");
        PackageType.values();
      L_19:
        if (if-ge(0, v4)) goto L_19f;
        PackageType.getIdentifier();
        Intrinsics.c(PackageType.getIdentifier(..), JSONObject.getString(..));
        if (if-eqz(Intrinsics.c(..))) goto L_19b;
        Enum.ordinal();
        return 0;
        new Price("$ 1.49", 1490000L, v4, "USD");
        new Period(1, Period$Unit.WEEK, "P1W");
        new TestStoreProduct("com.revenuecat.weekly_product", "Weekly", "Weekly (App name)", "Weekly", new Price(..), new Period(..), 0, 0, 192, 0);
        return new TestStoreProduct(..);
        new Price("$ 7.99", 7990000L, Period$Unit.WEEK, "USD");
        new Period(1, Period$Unit.MONTH, "P1M");
        new TestStoreProduct("com.revenuecat.monthly_product", "Monthly", "Monthly (App name)", "Monthly", new Price(..), new Period(..), 0, 0, 192, 0);
        return new TestStoreProduct(..);
        new Price("$ 15.99", 15990000L, "Monthly", "USD");
        new Period(0, Period$Unit.MONTH, "P2M");
        new Period(new TestStoreProduct(..), Period$Unit.MONTH, "P1M");
        new Price(192, 0, 0, "USD");
        new PricingPhase(new Period(..), RecurrenceMode.FINITE_RECURRING, "com.revenuecat.monthly_product", new Price(..));
        new TestStoreProduct("com.revenuecat.bimonthly_product", "2 month", "2 month (App name)", "2 month", new Price(..), new Period(..), 0, new PricingPhase(..), 0, 320, 0);
        return new TestStoreProduct(..);
        new Price("$ 23.99", 23990000L, "com.revenuecat.weekly_product", 0);
        new Period(3, Period$Unit.MONTH, "P3M");
        new Period(0, Period$Unit.WEEK, "P2W");
        new Price("2 month", "2 month", "2 month (App name)", 0);
        new PricingPhase(new Period(..), RecurrenceMode.FINITE_RECURRING, new TestStoreProduct(..), new Price(..));
        new Period(RecurrenceMode.FINITE_RECURRING, Period$Unit.MONTH, 320);
        new Price(new PricingPhase(..), 3990000L, "2 month", 0);
        new PricingPhase(new Period(..), RecurrenceMode.FINITE_RECURRING, new TestStoreProduct(..), new Price(..));
        new TestStoreProduct("com.revenuecat.quarterly_product", "3 month", "3 month (App name)", "3 month", new Price(..), new Period(..), new PricingPhase(..), new PricingPhase(..), 0, 256, 0);
        return new TestStoreProduct(..);
        new Price("$ 39.99", 39990000L, new TestStoreProduct(..), 256);
        new Period(6, Period$Unit.MONTH, "P6M");
        new TestStoreProduct("com.revenuecat.semester_product", "6 month", "6 month (App name)", "6 month", new Price(..), new Period(..), 0, 0, 192, 0);
        return new TestStoreProduct(..);
        new Price("$ 67.99", 67990000L, "6 month", 192);
        new Period(Period$Unit.MONTH, Period$Unit.YEAR, "P1Y");
        new Period(Period$Unit.MONTH, Period$Unit.MONTH, 0);
        new Price("6 month", new TestStoreProduct(..), "com.revenuecat.semester_product", 192);
        new PricingPhase(new Period(..), RecurrenceMode.FINITE_RECURRING, "P6M", new Price(..));
        new TestStoreProduct("com.revenuecat.annual_product", "Annual", "Annual (App name)", "Annual", new Price(..), new Period(..), new PricingPhase(..), 0, 0, 384, 0);
        return new TestStoreProduct(..);
        new Price("$ 1,000.00", 1000000000L, new PricingPhase(..), 0);
        new TestStoreProduct("com.revenuecat.lifetime_product", "Lifetime", "Lifetime (App name)", "Lifetime", new Price(..), 0, 0, 0, 192, 0);
        return new TestStoreProduct(..);
      L_19b:
      L_19f:
        ag5.m("Array contains no element matching the predicate.");
        return "com.revenuecat.lifetime_product";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PrewarmTargetOfferingsKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class PrewarmTargetOfferingsKt {
    public static final Set prewarmTargetOfferingIds(Offerings p0) {
        p0.getClass();
        new LinkedHashSet();
        p0.getCurrent();
        if (if-eqz(Offerings.getCurrent(..))) goto L_17;
        Offerings.getCurrent(..).getIdentifier();
        if (if-eqz(Offering.getIdentifier(..))) goto L_17;
        new LinkedHashSet(..).add(Offering.getIdentifier(..));
      L_17:
        p0.getPlacements$purchases_defaultsRelease();
        if (if-eqz(Offerings.getPlacements$purchases_defaultsRelease(..))) goto L_4f;
        Offerings$Placements.getOfferingIdsByPlacement();
        Object.getClass();
        new TreeMap(Offerings$Placements.getOfferingIdsByPlacement(..));
        new TreeMap(..).values();
        TreeMap.values(..).getClass();
        TreeMap.values(..).iterator();
      L_36:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_46;
        Iterable.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_36;
        new LinkedHashSet(..).add(Iterator.next(..));
      L_46:
        Offerings$Placements.getFallbackOfferingId();
        if (if-eqz(Offerings$Placements.getFallbackOfferingId(..))) goto L_4f;
        new LinkedHashSet(..).add(Offerings$Placements.getFallbackOfferingId(..));
      L_4f:
        return new LinkedHashSet(..);
    }

    public static final List prewarmTargetOfferings(Offerings p0) {
        p0.getClass();
        PrewarmTargetOfferingsKt.prewarmTargetOfferingIds(p0);
        new ArrayList();
        Iterable.iterator();
      L_12:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_28;
        Iterable.iterator(..).next();
        p0.getOffering(Iterator.next(..));
        if (if-eqz(Offerings.getOffering(..))) goto L_12;
        new ArrayList(..).add(Offerings.getOffering(..));
      L_28:
        return new ArrayList(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PriceExtensionsKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class PriceExtensionsKt {
    public static final Price pricePerDay(Price p0, Period p1, Locale p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p1.getValueInDays();
        PriceExtensionsKt.pricePerPeriod(p0, Period.getValueInDays(..), v1, p2);
        return PriceExtensionsKt.pricePerPeriod(..);
    }

    public static final Price pricePerMonth(Price p0, Period p1, Locale p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p1.getValueInMonths();
        PriceExtensionsKt.pricePerPeriod(p0, Period.getValueInMonths(..), v1, p2);
        return PriceExtensionsKt.pricePerPeriod(..);
    }

    private static final Price pricePerPeriod(Price p0, double p1, Locale p2) {
        p0.getAmountMicros();
        p0.getCurrencyCode();
        PriceFactory.INSTANCE.createPrice$purchases_defaultsRelease(Price.getAmountMicros(..), v1, Price.getCurrencyCode(..), p2);
        return PriceFactory.createPrice$purchases_defaultsRelease(..);
    }

    public static final Price pricePerWeek(Price p0, Period p1, Locale p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p1.getValueInWeeks();
        PriceExtensionsKt.pricePerPeriod(p0, Period.getValueInWeeks(..), v1, p2);
        return PriceExtensionsKt.pricePerPeriod(..);
    }

    public static final Price pricePerYear(Price p0, Period p1, Locale p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p1.getValueInYears();
        PriceExtensionsKt.pricePerPeriod(p0, Period.getValueInYears(..), v1, p2);
        return PriceExtensionsKt.pricePerPeriod(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PriceFactory
// ============================================================
package com.revenuecat.purchases.utils;

public final class PriceFactory {
    public static final PriceFactory INSTANCE;

    static <clinit>() {
        new PriceFactory();
        INSTANCE = new PriceFactory(..);
        return;
    }

    private PriceFactory() {
        new Object();
        return;
    }

    public final Price createPrice$purchases_defaultsRelease(long p0, String p1, Locale p2) {
        p1.getClass();
        p2.getClass();
        Currency.getInstance(p1);
        Currency.getInstance(..).getDefaultFractionDigits();
        if (if-gez(Currency.getDefaultFractionDigits(..))) goto L_11;
      L_11:
        DoubleExtensionsKt.roundToDecimalPlaces(v1, v2, 0);
        NumberFormat.getCurrencyInstance(p2);
        NumberFormat.getCurrencyInstance(..).setCurrency(Currency.getInstance(..));
        NumberFormat.getCurrencyInstance(..).setMaximumFractionDigits(0);
        NumberFormat.getCurrencyInstance(..).setMinimumFractionDigits(0);
        NumberFormat.getCurrencyInstance(..).format(DoubleExtensionsKt.roundToDecimalPlaces(..), v2);
        NumberFormat.format(..).getClass();
        new Price(NumberFormat.format(..), p0, v7, p1);
        return new Price(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PurchaseParamsValidator
// ============================================================
package com.revenuecat.purchases.utils;

public final class PurchaseParamsValidator {
    public static final PurchaseParamsValidator$Companion Companion = null;
    public static final int MAX_NUMBER_OF_ADD_ON_PRODUCTS = 49;

    static <clinit>() {
        new PurchaseParamsValidator$Companion(0);
        Companion = new PurchaseParamsValidator$Companion(..);
        return;
    }

    public PurchaseParamsValidator() {
        new Object();
        return;
    }

    private final Result validateAddOnProducts(PurchaseParams p0) {
        p0.getPurchasingData$purchases_defaultsRelease();
        if (if-nez(PurchaseParams.getPurchasingData$purchases_defaultsRelease(..))) goto L_20;
        p0.getContainsAddOnItems$purchases_defaultsRelease();
        if (if-eqz(PurchaseParams.getContainsAddOnItems$purchases_defaultsRelease(..))) goto L_20;
        new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, "Add-ons are currently only supported for Google subscriptions.");
        LogUtilsKt.errorLog(new PurchasesError(..));
        new Result$Error(new PurchasesError(..));
        return new Result$Error(..);
      L_20:
        new Result$Error(..).getPurchasingData$purchases_defaultsRelease();
        if (if-eqz(new Result$Error(..))) goto L_2c;
      L_2c:
      L_2d:
        if (if-eqz(0)) goto L_2f1;
        0.getAddOnProducts();
        if (if-nez(GooglePurchasingData$Subscription.getAddOnProducts(..))) goto L_37;
      L_37:
        List.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_207;
        new PurchaseParamsValidator$validateAddOnProducts$$inlined$log$1(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ff;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1ff;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ff;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ff;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_106:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ff;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1ff;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1ff;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1ff;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ff;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1ff;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1ff:
        new Result$Success(Unit.a);
        return new Result$Success(..);
      L_207:
        Unit.a.size();
        if (if-le(Collection.size(..), 49)) goto L_221;
        new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, "Multi-line purchases cannot contain more than 50 products (1 base + 49 add-ons).");
        LogUtilsKt.errorLog(new PurchasesError(..));
        new Result$Error(new PurchasesError(..));
        return new Result$Error(..);
      L_221:
        new LinkedHashSet();
        new PurchasesError(..).getProductId();
        new LinkedHashSet(..).add(GooglePurchasingData$Subscription.getProductId(..));
        new Result$Error(..).iterator();
      L_231:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_277;
        List.iterator(..).next();
        if (if-eqz(v5)) goto L_267;
        Iterator.next(..).getProductId();
        new LinkedHashSet(..).contains(PurchasingData.getProductId(..));
        if (if-eqz(Set.contains(..))) goto L_263;
        db0.j("Multi-line purchases cannot contain multiple purchases for the same product. Multiple instances for the product ", PurchasingData.getProductId(..), " were provided.");
        new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, db0.j(..));
        LogUtilsKt.errorLog(new PurchasesError(..));
        new Result$Error(new PurchasesError(..));
        return new Result$Error(..);
      L_263:
        new LinkedHashSet(..).add(PurchasingData.getProductId(..));
      L_267:
        new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, db0.j(..));
        LogUtilsKt.errorLog(new PurchasesError(..));
        new Result$Error(new PurchasesError(..));
        return new Result$Error(..);
      L_277:
        new PurchasesError(..).getBillingPeriod();
        if (if-eqz(GooglePurchasingData$Subscription.getBillingPeriod(..))) goto L_281;
        Period.getIso8601();
      L_281:
        if (if-eqz(Period.getIso8601(..))) goto L_2e9;
        new ArrayList();
        new Result$Error(..).iterator();
      L_28c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_29e;
        Iterable.iterator(..).next();
        if (if-eqz(new LinkedHashSet(..))) goto L_28c;
        new ArrayList(..).add(Iterator.next(..));
      L_29e:
        new ArrayList();
        new ArrayList(..).iterator();
      L_2a7:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2bd;
        Iterable.iterator(..).next();
        Iterator.next(..).getBillingPeriod();
        if (if-eqz(GooglePurchasingData$Subscription.getBillingPeriod(..))) goto L_2a7;
        new ArrayList(..).add(GooglePurchasingData$Subscription.getBillingPeriod(..));
      L_2bd:
        new ArrayList(..).iterator();
      L_2c1:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2e9;
        List.iterator(..).next();
        Iterator.next(..).getIso8601();
        Intrinsics.c(Period.getIso8601(..), Period.getIso8601(..));
        if (if-nez(Intrinsics.c(..))) goto L_2c1;
        new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, "All items in a multi-line purchase must have the same billing period.");
        LogUtilsKt.errorLog(new PurchasesError(..));
        new Result$Error(new PurchasesError(..));
        return new Result$Error(..);
      L_2e9:
        new Result$Success(Unit.a);
        return new Result$Success(..);
      L_2f1:
        new Result$Success(Unit.a);
        return new Result$Success(..);
    }

    public final Result validate(PurchaseParams p0) {
        p0.getClass();
        p0.getContainsAddOnItems$purchases_defaultsRelease();
        if (if-eqz(PurchaseParams.getContainsAddOnItems$purchases_defaultsRelease(..))) goto L_12;
        PurchaseParamsValidator.validateAddOnProducts(p0);
        if (if-eqz(p0)) goto L_12;
        return PurchaseParamsValidator.validateAddOnProducts(..);
      L_12:
        new Result$Success(Unit.a);
        return new Result$Success(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.RateLimiter
// ============================================================
package com.revenuecat.purchases.utils;

public final class RateLimiter {
    private final long[] callTimestamps;
    private int index;
    private final int maxCallInclusive;
    private final int maxCallsInPeriod;
    private final long periodSeconds;

    private RateLimiter(int p0, long p1) {
        new Object();
        maxCallsInPeriod = p0;
        periodSeconds = p1;
        maxCallInclusive = p0;
        callTimestamps = p0;
        return;
    }

    public RateLimiter(int p0, long p1, DefaultConstructorMarker p2) {
        new RateLimiter(p0, p1, v3);
        return;
    }

    public final int getMaxCallsInPeriod() {
        return maxCallsInPeriod;
    }

    public final long getPeriodSeconds-UwyO8pc() {
        return periodSeconds;
    }

    public final boolean shouldProceed() {
        System.currentTimeMillis();
        if (if-eqz(0L)) goto L_28;
        xh1.e(periodSeconds, v7);
        if (if-lez(callTimestamps)) goto L_23;
      L_23:
        return 0;
      L_28:
        index = index;
        return 1;
      L_32:
        throw System.currentTimeMillis(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.Result
// ============================================================
package com.revenuecat.purchases.utils;

public abstract class Result {
    private Result() {
        new Object();
        return;
    }

    public Result(DefaultConstructorMarker p0) {
        new Result();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.SerializationException
// ============================================================
package com.revenuecat.purchases.utils;

public class SerializationException extends RuntimeException {
    public SerializationException(String p0, Throwable p1) {
        p0.getClass();
        new RuntimeException(p0, p1);
        return;
    }

    public SerializationException(String p0, Throwable p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new SerializationException(p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.TimestampProvider
// ============================================================
package com.revenuecat.purchases.utils;

public abstract class TimestampProvider {
    public abstract long getCurrentTimeMillis() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.UrlConnection
// ============================================================
package com.revenuecat.purchases.utils;

public abstract class UrlConnection {
    public abstract void disconnect() {
        // native or abstract
    }

    public abstract InputStream getInputStream() {
        // native or abstract
    }

    public abstract int getResponseCode() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.UrlConnectionFactory
// ============================================================
package com.revenuecat.purchases.utils;

public abstract class UrlConnectionFactory {
    public static UrlConnection createConnection$default(UrlConnectionFactory p0, String p1, int p2, int p3, String p4, int p5, Object p6) {
        if (if-nez(p6)) goto L_d;
        if (if-eqz(p5)) goto L_8;
      L_8:
        p0.createConnection(p1, p2, p3, "GET");
        return UrlConnectionFactory.createConnection(..);
      L_d:
        ts3.m("Super calls with default arguments not supported in this target, function: createConnection");
        return 0;
    }

    public abstract UrlConnection createConnection(String p0, int p1, int p2, String p3) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.UrlConnectionFactoryKt
// ============================================================
package com.revenuecat.purchases.utils;

public final class UrlConnectionFactoryKt {
    public static final int DEFAULT_CONNECTION_TIMEOUT_MS = 5000;
    private static final int DOWNLOAD_BUFFER_SIZE = 262144;

    public static final void downloadToFile(UrlConnectionFactory p0, String p1, File p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_36;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        sx2.p("Downloading ", p3, " from ", p1);
        LogHandler.v(db0.g(..), sx2.p(..));
      L_36:
        UrlConnectionFactory.createConnection$default(p0, p1, 5000, 5000, 0, 8, 0);
        UrlConnection.getResponseCode();
        if (if-ne(UrlConnection.getResponseCode(..), 200)) goto L_7b;
        UrlConnection.getInputStream();
        new FileOutputStream(p2);
        a.j(new FileOutputStream(..), p2);
        ra7.s(UrlConnection.getInputStream(..), a.j(..));
        a.j(..).close();
        UrlConnection.getInputStream(..).close();
        UrlConnection.disconnect();
        return;
        throw "HTTP ";
        ra7.n("HTTP ", "HTTP ");
        throw "HTTP ";
      L_74:
        throw "HTTP ";
        ra7.n("HTTP ", "HTTP ");
        throw "HTTP ";
      L_7b:
        new StringBuilder("HTTP ");
        UrlConnection.getResponseCode();
        new StringBuilder(..).append(UrlConnection.getResponseCode(..));
        new StringBuilder(..).append(" when downloading ");
        new StringBuilder(..).append("HTTP ");
        new StringBuilder(..).append(" from ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        new IOException(StringBuilder.toString(..));
        throw new IOException(..);
      L_a2:
        if (if-eqz(0)) goto L_a7;
        0.disconnect();
      L_a7:
        throw " when downloading ";
    }

    public static final void downloadToFileAndVerifyChecksum(UrlConnectionFactory p0, String p1, File p2, Checksum p3, String p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_3f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        sx2.p("Downloading ", p4, " from ", p1);
        LogHandler.v(db0.g(..), sx2.p(..));
      L_3f:
        p3.getAlgorithm();
        Checksum.getAlgorithm(..).getAlgorithmName();
        MessageDigest.getInstance(Checksum$Algorithm.getAlgorithmName(..));
        UrlConnectionFactory.createConnection$default(p0, p1, 5000, 5000, 0, 8, 0);
        UrlConnection.getResponseCode();
        if (if-ne(UrlConnection.getResponseCode(..), 200)) goto L_fa;
        UrlConnection.getInputStream();
        new FileOutputStream(p2);
        a.j(new FileOutputStream(..), p2);
        MessageDigest.getInstance(..).getClass();
        UrlConnectionFactoryKt.streamWithDigest(UrlConnection.getInputStream(..), a.j(..), MessageDigest.getInstance(..));
        a.j(..).close();
        ra7.n(UrlConnection.getInputStream(..), 0);
        p3.getAlgorithm();
        MessageDigest.getInstance(..).digest();
        MessageDigest.digest(..).getClass();
        ChecksumKt.toHexString(MessageDigest.digest(..));
        new Checksum(Checksum.getAlgorithm(..), ChecksumKt.toHexString(..));
        new Checksum(..).equals(p3);
        if (if-eqz(Checksum.equals(..))) goto L_9b;
        UrlConnection.disconnect();
        return;
      L_9b:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Downloaded ");
        new StringBuilder(..).append(p4);
        new StringBuilder(..).append(" at ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(" failed ");
        p3.getAlgorithm();
        Checksum.getAlgorithm(..).getAlgorithmName();
        new StringBuilder(..).append(Checksum$Algorithm.getAlgorithmName(..));
        new StringBuilder(..).append(" verification. expected=");
        p3.getValue();
        new StringBuilder(..).append(Checksum.getValue(..));
        new StringBuilder(..).append(", actual=");
        new Checksum(..).getValue();
        new StringBuilder(..).append(Checksum.getValue(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        new Checksum$ChecksumValidationException();
        throw new Checksum$ChecksumValidationException(..);
        throw new Checksum$ChecksumValidationException(..);
        ra7.n(LogWrapperKt.getCurrentLogHandler(..), new Checksum$ChecksumValidationException(..));
        throw new Checksum$ChecksumValidationException(..);
      L_f4:
        throw new Checksum$ChecksumValidationException(..);
        ra7.n(p3, new Checksum$ChecksumValidationException(..));
        throw new Checksum$ChecksumValidationException(..);
      L_fa:
        new StringBuilder("HTTP ");
        UrlConnection.getResponseCode();
        new StringBuilder(..).append(UrlConnection.getResponseCode(..));
        new StringBuilder(..).append(" when downloading ");
        new StringBuilder(..).append(p4);
        new StringBuilder(..).append(" from ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        new IOException(StringBuilder.toString(..));
        throw new IOException(..);
      L_11f:
        if (if-eqz(UrlConnectionFactory.createConnection$default(..))) goto L_124;
        UrlConnection.disconnect();
      L_124:
        throw new IOException(..);
    }

    private static final void streamWithDigest(InputStream p0, OutputStream p1, MessageDigest p2) {
      L_4:
        p0.read(0x40000);
        if (if-eq(InputStream.read(..), -1)) goto L_13;
        p2.update(0x40000, 0, InputStream.read(..));
        p1.write(0x40000, 0, InputStream.read(..));
      L_13:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.CurrentActivityTracker$onActivityStarted$1
// ============================================================
package com.revenuecat.purchases.utils;

final class CurrentActivityTracker$onActivityStarted$1 extends Lambda {
    final Activity $activity;

    public CurrentActivityTracker$onActivityStarted$1(Activity p0) {
        $activity = p0;
        new Lambda(1);
        return;
    }

    public final Boolean invoke(WeakReference p0) {
        p0.getClass();
        p0.get();
        if (if-eqz(Reference.get(..))) goto L_18;
        p0.get();
        Intrinsics.c(Reference.get(..), $activity);
        if (if-eqz(Intrinsics.c(..))) goto L_16;
      L_16:
      L_18:
      L_19:
        Boolean.valueOf(1);
        return Boolean.valueOf(..);
    }

    public Object invoke(Object p0) {
        CurrentActivityTracker$onActivityStarted$1.invoke(p0);
        return CurrentActivityTracker$onActivityStarted$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.CurrentActivityTracker$onActivityStopped$1
// ============================================================
package com.revenuecat.purchases.utils;

final class CurrentActivityTracker$onActivityStopped$1 extends Lambda {
    final Activity $activity;

    public CurrentActivityTracker$onActivityStopped$1(Activity p0) {
        $activity = p0;
        new Lambda(1);
        return;
    }

    public final Boolean invoke(WeakReference p0) {
        p0.getClass();
        p0.get();
        if (if-eqz(Reference.get(..))) goto L_18;
        p0.get();
        Intrinsics.c(Reference.get(..), $activity);
        if (if-eqz(Intrinsics.c(..))) goto L_16;
      L_16:
      L_18:
      L_19:
        Boolean.valueOf(1);
        return Boolean.valueOf(..);
    }

    public Object invoke(Object p0) {
        CurrentActivityTracker$onActivityStopped$1.invoke(p0);
        return CurrentActivityTracker$onActivityStopped$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.CustomActivityLifecycleHandler$DefaultImpls
// ============================================================
package com.revenuecat.purchases.utils;

public final class CustomActivityLifecycleHandler$DefaultImpls {
    public static void onActivityCreated(CustomActivityLifecycleHandler p0, Activity p1, Bundle p2) {
        p1.getClass();
        CustomActivityLifecycleHandler.access$onActivityCreated$jd(p0, p1, p2);
        return;
    }

    public static void onActivityDestroyed(CustomActivityLifecycleHandler p0, Activity p1) {
        p1.getClass();
        CustomActivityLifecycleHandler.access$onActivityDestroyed$jd(p0, p1);
        return;
    }

    public static void onActivityPaused(CustomActivityLifecycleHandler p0, Activity p1) {
        p1.getClass();
        CustomActivityLifecycleHandler.access$onActivityPaused$jd(p0, p1);
        return;
    }

    public static void onActivityResumed(CustomActivityLifecycleHandler p0, Activity p1) {
        p1.getClass();
        CustomActivityLifecycleHandler.access$onActivityResumed$jd(p0, p1);
        return;
    }

    public static void onActivitySaveInstanceState(CustomActivityLifecycleHandler p0, Activity p1, Bundle p2) {
        p1.getClass();
        p2.getClass();
        CustomActivityLifecycleHandler.access$onActivitySaveInstanceState$jd(p0, p1, p2);
        return;
    }

    public static void onActivityStarted(CustomActivityLifecycleHandler p0, Activity p1) {
        p1.getClass();
        CustomActivityLifecycleHandler.access$onActivityStarted$jd(p0, p1);
        return;
    }

    public static void onActivityStopped(CustomActivityLifecycleHandler p0, Activity p1) {
        p1.getClass();
        CustomActivityLifecycleHandler.access$onActivityStopped$jd(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.DateHelper$Companion
// ============================================================
package com.revenuecat.purchases.utils;

public final class DateHelper$Companion {
    private DateHelper$Companion() {
        new Object();
        return;
    }

    public DateHelper$Companion(DefaultConstructorMarker p0) {
        new DateHelper$Companion();
        return;
    }

    public static DateActive isDateActive-SxA4cEA$default(DateHelper$Companion p0, Date p1, Date p2, long p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_8;
        DateHelper.access$getENTITLEMENT_GRACE_PERIOD$cp();
      L_8:
        p0.isDateActive-SxA4cEA(p1, p2, DateHelper.access$getENTITLEMENT_GRACE_PERIOD$cp(..), v4);
        return DateHelper$Companion.isDateActive-SxA4cEA(..);
    }

    public final DateActive isDateActive-SxA4cEA(Date p0, Date p1, long p2) {
        p1.getClass();
        if (if-nez(p0)) goto L_c;
        new DateActive(1, 1);
        return new DateActive(..);
      L_c:
        new Date();
        new Date(..).getTime();
        p1.getTime();
        xh1.e(p2, v8);
        if (if-gtz(xh1.e(..))) goto L_23;
      L_23:
      L_24:
        if (if-eqz(0)) goto L_27;
      L_27:
        new Date();
      L_2c:
        new DateActive(..).after(new Date(..));
        new DateActive(Date.after(..), 0);
        return new DateActive(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.EventsFileHelper$Companion
// ============================================================
package com.revenuecat.purchases.utils;

public final class EventsFileHelper$Companion {
    private EventsFileHelper$Companion() {
        new Object();
        return;
    }

    public EventsFileHelper$Companion(DefaultConstructorMarker p0) {
        new EventsFileHelper$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.EventsFileHelper$clear$1
// ============================================================
package com.revenuecat.purchases.utils;

final class EventsFileHelper$clear$1 extends Lambda {
    final EventsFileHelper this$0;

    public EventsFileHelper$clear$1(EventsFileHelper p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        EventsFileHelper$clear$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Throwable p0) {
        p0.getClass();
        this$0.getDebugEventCallback();
        if (if-eqz(EventsFileHelper.getDebugEventCallback(..))) goto L_46;
        new MapBuilder();
        p0.getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        if (if-nez(nz2.getSimpleName(..))) goto L_24;
      L_24:
        new MapBuilder(..).put("exceptionType", "Unknown");
        p0.getMessage();
        if (if-eqz(Throwable.getMessage(..))) goto L_3a;
        pw5.D(80, Throwable.getMessage(..));
        new MapBuilder(..).put("message", pw5.D(..));
      L_3a:
        new MapBuilder(..).b();
        new DebugEvent(DebugEventName.REMOVE_LINES_EXCEPTION, MapBuilder.b(..));
        Function1.invoke(new DebugEvent(..));
      L_46:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.EventsFileHelper$readFile$1
// ============================================================
package com.revenuecat.purchases.utils;

final class EventsFileHelper$readFile$1 extends Lambda {
    final Function1 $block;
    final EventsFileHelper this$0;

    public EventsFileHelper$readFile$1(Function1 p0, EventsFileHelper p1) {
        $block = p0;
        this$0 = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        EventsFileHelper$readFile$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Sequence p0) {
        p0.getClass();
        new EventsFileHelper$readFile$1$1(this$0);
        a.q(p0, new EventsFileHelper$readFile$1$1(..));
        $block.invoke(a.q(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.EventsFileHelper$readFile$1$1
// ============================================================
package com.revenuecat.purchases.utils;

final class EventsFileHelper$readFile$1$1 extends Lambda {
    final EventsFileHelper this$0;

    public EventsFileHelper$readFile$1$1(EventsFileHelper p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public final Event invoke(String p0) {
        p0.getClass();
        EventsFileHelper.access$mapToEvent(this$0, p0);
        return EventsFileHelper.access$mapToEvent(..);
    }

    public Object invoke(Object p0) {
        EventsFileHelper$readFile$1$1.invoke(p0);
        return EventsFileHelper$readFile$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.EventsFileHelper$readFileAsJson$1
// ============================================================
package com.revenuecat.purchases.utils;

final class EventsFileHelper$readFileAsJson$1 extends Lambda {
    final Function1 $block;

    public EventsFileHelper$readFileAsJson$1(Function1 p0) {
        $block = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        EventsFileHelper$readFileAsJson$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Sequence p0) {
        p0.getClass();
        a.q(p0, EventsFileHelper$readFileAsJson$1$1.INSTANCE);
        $block.invoke(a.q(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.EventsFileHelper$readFileAsJson$1$1
// ============================================================
package com.revenuecat.purchases.utils;

final class EventsFileHelper$readFileAsJson$1$1 extends Lambda {
    public static final EventsFileHelper$readFileAsJson$1$1 INSTANCE;

    static <clinit>() {
        new EventsFileHelper$readFileAsJson$1$1();
        INSTANCE = new EventsFileHelper$readFileAsJson$1$1(..);
        return;
    }

    public EventsFileHelper$readFileAsJson$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        EventsFileHelper$readFileAsJson$1$1.invoke(p0);
        return EventsFileHelper$readFileAsJson$1$1.invoke(..);
    }

    public final JSONObject invoke(String p0) {
        p0.getClass();
        new JSONObject(p0);
        return new JSONObject(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.JSONObjectExtensionsKt$toMap$1
// ============================================================
package com.revenuecat.purchases.utils;

final class JSONObjectExtensionsKt$toMap$1 extends Lambda {
    final boolean $deep;
    final JSONObject $this_toMap;

    public JSONObjectExtensionsKt$toMap$1(boolean p0, JSONObject p1) {
        $deep = p0;
        $this_toMap = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        JSONObjectExtensionsKt$toMap$1.invoke(p0);
        return JSONObjectExtensionsKt$toMap$1.invoke(..);
    }

    public final Pair invoke(String p0) {
        if (if-eqz($deep)) goto L_26;
        $this_toMap.get(p0);
        if (if-eqz($deep)) goto L_16;
        JSONObjectExtensionsKt.toMap(JSONObject.get(..), 1);
      L_16:
        if (if-eqz(1)) goto L_20;
        JSONArrayExtensionsKt.toList(JSONObjectExtensionsKt.toMap(..));
      L_20:
        new Pair(p0, JSONArrayExtensionsKt.toList(..));
        return new Pair(..);
      L_26:
        JSONArrayExtensionsKt.toList(..).get(p0);
        new Pair(p0, JSONObject.get(..));
        return new Pair(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PaywallComponentAssetsKt$findImageUris$1
// ============================================================
package com.revenuecat.purchases.utils;

final class PaywallComponentAssetsKt$findImageUris$1 extends Lambda {
    public static final PaywallComponentAssetsKt$findImageUris$1 INSTANCE;

    static <clinit>() {
        new PaywallComponentAssetsKt$findImageUris$1();
        INSTANCE = new PaywallComponentAssetsKt$findImageUris$1(..);
        return;
    }

    public PaywallComponentAssetsKt$findImageUris$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        PaywallComponentAssetsKt$findImageUris$1.invoke(p0);
        return PaywallComponentAssetsKt$findImageUris$1.invoke(..);
    }

    public final Set invoke(PartialStackComponent p0) {
        p0.getClass();
        p0.getBackground();
        PaywallComponentAssetsKt.access$findImageUris(PartialStackComponent.getBackground(..));
        return PaywallComponentAssetsKt.access$findImageUris(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PaywallComponentAssetsKt$findImageUris$2
// ============================================================
package com.revenuecat.purchases.utils;

final class PaywallComponentAssetsKt$findImageUris$2 extends Lambda {
    public static final PaywallComponentAssetsKt$findImageUris$2 INSTANCE;

    static <clinit>() {
        new PaywallComponentAssetsKt$findImageUris$2();
        INSTANCE = new PaywallComponentAssetsKt$findImageUris$2(..);
        return;
    }

    public PaywallComponentAssetsKt$findImageUris$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        PaywallComponentAssetsKt$findImageUris$2.invoke(p0);
        return PaywallComponentAssetsKt$findImageUris$2.invoke(..);
    }

    public final Set invoke(PartialCarouselComponent p0) {
        p0.getClass();
        p0.getBackground();
        PaywallComponentAssetsKt.access$findImageUris(PartialCarouselComponent.getBackground(..));
        return PaywallComponentAssetsKt.access$findImageUris(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PaywallComponentAssetsKt$findImageUris$3
// ============================================================
package com.revenuecat.purchases.utils;

final class PaywallComponentAssetsKt$findImageUris$3 extends Lambda {
    public static final PaywallComponentAssetsKt$findImageUris$3 INSTANCE;

    static <clinit>() {
        new PaywallComponentAssetsKt$findImageUris$3();
        INSTANCE = new PaywallComponentAssetsKt$findImageUris$3(..);
        return;
    }

    public PaywallComponentAssetsKt$findImageUris$3() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        PaywallComponentAssetsKt$findImageUris$3.invoke(p0);
        return PaywallComponentAssetsKt$findImageUris$3.invoke(..);
    }

    public final Set invoke(PartialTabsComponent p0) {
        p0.getClass();
        p0.getBackground();
        PaywallComponentAssetsKt.access$findImageUris(PartialTabsComponent.getBackground(..));
        return PaywallComponentAssetsKt.access$findImageUris(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PaywallComponentAssetsKt$findImageUris$4
// ============================================================
package com.revenuecat.purchases.utils;

final class PaywallComponentAssetsKt$findImageUris$4 extends Lambda {
    public static final PaywallComponentAssetsKt$findImageUris$4 INSTANCE;

    static <clinit>() {
        new PaywallComponentAssetsKt$findImageUris$4();
        INSTANCE = new PaywallComponentAssetsKt$findImageUris$4(..);
        return;
    }

    public PaywallComponentAssetsKt$findImageUris$4() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        PaywallComponentAssetsKt$findImageUris$4.invoke(p0);
        return PaywallComponentAssetsKt$findImageUris$4.invoke(..);
    }

    public final Set invoke(PartialImageComponent p0) {
        p0.getClass();
        p0.getSource();
        if (if-eqz(PartialImageComponent.getSource(..))) goto L_e;
        PaywallComponentAssetsKt.access$findImageUris(PartialImageComponent.getSource(..));
      L_e:
      L_f:
        if (if-nez(0)) goto L_13;
      L_13:
        return EmptySet.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PaywallComponentAssetsKt$findImageUris$5
// ============================================================
package com.revenuecat.purchases.utils;

final class PaywallComponentAssetsKt$findImageUris$5 extends Lambda {
    public static final PaywallComponentAssetsKt$findImageUris$5 INSTANCE;

    static <clinit>() {
        new PaywallComponentAssetsKt$findImageUris$5();
        INSTANCE = new PaywallComponentAssetsKt$findImageUris$5(..);
        return;
    }

    public PaywallComponentAssetsKt$findImageUris$5() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        PaywallComponentAssetsKt$findImageUris$5.invoke(p0);
        return PaywallComponentAssetsKt$findImageUris$5.invoke(..);
    }

    public final Set invoke(PartialVideoComponent p0) {
        p0.getClass();
        p0.getFallbackSource();
        if (if-eqz(PartialVideoComponent.getFallbackSource(..))) goto L_e;
        PaywallComponentAssetsKt.access$findImageUris(PartialVideoComponent.getFallbackSource(..));
      L_e:
      L_f:
        if (if-nez(0)) goto L_13;
      L_13:
        return EmptySet.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PaywallComponentFilterExtensionKt$flatten$1
// ============================================================
package com.revenuecat.purchases.utils;

final class PaywallComponentFilterExtensionKt$flatten$1 extends Lambda {
    public static final PaywallComponentFilterExtensionKt$flatten$1 INSTANCE;

    static <clinit>() {
        new PaywallComponentFilterExtensionKt$flatten$1();
        INSTANCE = new PaywallComponentFilterExtensionKt$flatten$1(..);
        return;
    }

    public PaywallComponentFilterExtensionKt$flatten$1() {
        new Lambda(1);
        return;
    }

    public final Boolean invoke(PaywallComponent p0) {
        p0.getClass();
        return Boolean.TRUE;
    }

    public Object invoke(Object p0) {
        PaywallComponentFilterExtensionKt$flatten$1.invoke(p0);
        return PaywallComponentFilterExtensionKt$flatten$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PurchaseParamsValidator$Companion
// ============================================================
package com.revenuecat.purchases.utils;

public final class PurchaseParamsValidator$Companion {
    private PurchaseParamsValidator$Companion() {
        new Object();
        return;
    }

    public PurchaseParamsValidator$Companion(DefaultConstructorMarker p0) {
        new PurchaseParamsValidator$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.PurchaseParamsValidator$validateAddOnProducts$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.utils;

public final class PurchaseParamsValidator$validateAddOnProducts$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public PurchaseParamsValidator$validateAddOnProducts$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseParamsValidator$validateAddOnProducts$$inlined$log$1.invoke();
        return PurchaseParamsValidator$validateAddOnProducts$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" An empty list of add-ons was provided. Will proceed with purchasing the base product.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.Result$Error
// ============================================================
package com.revenuecat.purchases.utils;

public final class Result$Error extends Result {
    private final Object value;

    public Result$Error(Object p0) {
        new Result(0);
        value = p0;
        return;
    }

    public final Object getValue() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.Result$Success
// ============================================================
package com.revenuecat.purchases.utils;

public final class Result$Success extends Result {
    private final Object value;

    public Result$Success(Object p0) {
        new Result(0);
        value = p0;
        return;
    }

    public final Object getValue() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.utils.UrlConnectionFactory$DefaultImpls
// ============================================================
package com.revenuecat.purchases.utils;

public final class UrlConnectionFactory$DefaultImpls {
    public static UrlConnection createConnection$default(UrlConnectionFactory p0, String p1, int p2, int p3, String p4, int p5, Object p6) {
        UrlConnectionFactory.createConnection$default(p0, p1, p2, p3, p4, p5, p6);
        return UrlConnectionFactory.createConnection$default(..);
    }

}

