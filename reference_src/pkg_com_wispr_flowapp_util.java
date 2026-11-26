// Package bundle: com.wispr.flowapp.util (6 classes)

// ============================================================
// CLASS: com.wispr.flowapp.util.ConfigurationCompat
// ============================================================
package com.wispr.flowapp.util;

public final class ConfigurationCompat {
    public static final int $stable = 0;
    public static final ConfigurationCompat INSTANCE = null;
    private static final String TAG = "ConfigurationCompat";

    static <clinit>() {
        new ConfigurationCompat();
        INSTANCE = new ConfigurationCompat(..);
        return;
    }

    private ConfigurationCompat() {
        new Object();
        return;
    }

    public static final void clampFontScale(Configuration p0) {
        p0.getClass();
        if (if-nez(v2)) goto L_11;
        fontScale = 1.0f;
        return;
      L_11:
        if (if-ltz(1.0f)) goto L_17;
        fontScale = 1067869798;
      L_17:
        return;
    }

    public static final Integer getFontWeightAdjustment(Configuration p0) {
        p0.getClass();
        Configuration.class.getDeclaredField("fontWeightAdjustment");
        Class.getDeclaredField(..).setAccessible(1);
        Class.getDeclaredField(..).getInt(p0);
        Integer.valueOf(Field.getInt(..));
        return Integer.valueOf(..);
      L_22:
        FlowLogger.INSTANCE.logw("ConfigurationCompat", "Unexpected error accessing fontWeightAdjustment", Integer.valueOf(..));
      L_2a:
        FlowLogger.INSTANCE.logw("ConfigurationCompat", "fontWeightAdjustment field does not exist in Configuration class", Integer.valueOf(..));
      L_32:
        FlowLogger.INSTANCE.logw("ConfigurationCompat", "Cannot access fontWeightAdjustment field", Integer.valueOf(..));
      L_3a:
        new StringBuilder("fontWeightAdjustment field not found on API ");
        new StringBuilder(..).append(Build$VERSION.SDK_INT);
        new StringBuilder(..).toString();
        FlowLogger.INSTANCE.logw("ConfigurationCompat", StringBuilder.toString(..), Integer.valueOf(..));
      L_4f:
        return 0;
    }

    public static final boolean hasCompleteConfigurationApi31() {
        Configuration.class.getDeclaredField("fontWeightAdjustment");
        return 1;
        sx2.i(Build$VERSION.SDK_INT, "Device reports API ", " but missing Configuration.fontWeightAdjustment");
        FlowLogger.logw$default(FlowLogger.INSTANCE, "ConfigurationCompat", sx2.i(..), 0, 4, 0);
        return 0;
    }

    public static final void safelyResetFontWeightAdjustment(Configuration p0) {
        p0.getClass();
        Configuration.class.getDeclaredField("fontWeightAdjustment");
        Class.getDeclaredField(..).setAccessible(1);
        Class.getDeclaredField(..).setInt(p0, 0);
        return;
      L_1e:
        FlowLogger.INSTANCE.logw("ConfigurationCompat", "Unexpected error resetting fontWeightAdjustment", p0);
      L_26:
        FlowLogger.INSTANCE.logw("ConfigurationCompat", "Cannot reset fontWeightAdjustment: field does not exist", p0);
      L_2e:
        FlowLogger.INSTANCE.logw("ConfigurationCompat", "Cannot reset fontWeightAdjustment: field not accessible", p0);
      L_36:
        new StringBuilder("Cannot reset fontWeightAdjustment: field not found on API ");
        new StringBuilder(..).append(Build$VERSION.SDK_INT);
        new StringBuilder(..).toString();
        FlowLogger.INSTANCE.logw("ConfigurationCompat", StringBuilder.toString(..), p0);
      L_4b:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.util.FontScaleTags
// ============================================================
package com.wispr.flowapp.util;

public final class FontScaleTags {
    public static final int $stable = 0;
    public static final String DEVICE_DEFAULT = "font_scale_device_default";
    private static final String DEVICE_FONT_SCALE_SETTING = "device_font_scale";
    public static final String EFFECTIVE = "font_scale_effective";
    public static final FontScaleTags INSTANCE = null;
    public static final String SYSTEM = "font_scale_system";
    public static final String UNSET = "unset";

    static <clinit>() {
        new FontScaleTags();
        INSTANCE = new FontScaleTags(..);
        return;
    }

    private FontScaleTags() {
        new Object();
        return;
    }

    private final String format(float p0) {
        Float.valueOf(p0);
        Arrays.copyOf(v2, 1);
        String.format(Locale.US, "%.2f", Arrays.copyOf(..));
        return String.format(..);
    }

    public final Map activityTags(float p0, float p1) {
        FontScaleTags.format(p0);
        new Pair("font_scale_system", FontScaleTags.format(..));
        FontScaleTags.format(p1);
        new Pair("font_scale_effective", FontScaleTags.format(..));
        c.f(Pair.<init>(..));
        return c.f(..);
    }

    public final Float deviceDefault(Context p0) {
        p0.getClass();
        p0.getContentResolver();
        Settings$System.getFloat(Context.getContentResolver(..), "device_font_scale", 0x7fc00000);
        Float.valueOf(Settings$System.getFloat(..));
        Float.valueOf(..).floatValue();
        Float.isNaN(Number.floatValue(..));
        if (if-nez(Float.isNaN(..))) goto L_1e;
        return Float.valueOf(..);
      L_1e:
        return 0;
    }

    public final Map processTags(float p0, Float p1) {
        FontScaleTags.format(p0);
        new Pair("font_scale_system", FontScaleTags.format(..));
        if (if-eqz(p1)) goto L_17;
        p1.floatValue();
        FontScaleTags.format(Number.floatValue(..));
        if (if-nez(FontScaleTags.format(..))) goto L_19;
      L_17:
      L_19:
        new Pair("font_scale_device_default", "unset");
        c.f(Pair.<init>(..));
        return c.f(..);
    }

    public final void tagActivity(float p0, float p1) {
        FontScaleTags.activityTags(p0, p1);
        FontScaleTags.activityTags(..).entrySet();
        Map.entrySet(..).iterator();
      L_c:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_28;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        y3.m(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_28:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.util.HandlerMainScheduler
// ============================================================
package com.wispr.flowapp.util;

final class HandlerMainScheduler {
    private final Handler handler;

    public HandlerMainScheduler(Handler p0) {
        p0.getClass();
        new Object();
        handler = p0;
        return;
    }

    public void post(Runnable p0) {
        p0.getClass();
        handler.post(p0);
        return;
    }

    public void postDelayed(Runnable p0, long p1) {
        p0.getClass();
        handler.postDelayed(p0, p1, v3);
        return;
    }

    public void remove(Runnable p0) {
        p0.getClass();
        handler.removeCallbacks(p0);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.util.MainScheduler
// ============================================================
package com.wispr.flowapp.util;

public abstract class MainScheduler {
    public static final MainScheduler$Companion Companion;

    static <clinit>() {
        Companion = MainScheduler$Companion.$$INSTANCE;
        return;
    }

    public abstract void post(Runnable p0) {
        // native or abstract
    }

    public abstract void postDelayed(Runnable p0, long p1) {
        // native or abstract
    }

    public abstract void remove(Runnable p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.util.SingleJobSlot
// ============================================================
package com.wispr.flowapp.util;

public final class SingleJobSlot {
    public static final int $stable = 8;
    private final AtomicLong cancelEpoch;
    private final AtomicReference current;

    public SingleJobSlot() {
        new Object();
        new AtomicReference(0);
        current = new AtomicReference(..);
        new AtomicLong(0L, v2);
        cancelEpoch = new AtomicLong(..);
        return;
    }

    public final boolean arm(Job p0, long p1) {
        p0.getClass();
        cancelEpoch.get();
        if (if-eqz(AtomicLong.get(..))) goto L_13;
        p0.e(0);
        return 0;
      L_13:
        current.getAndSet(p0);
        if (if-eqz(AtomicReference.getAndSet(..))) goto L_20;
        AtomicReference.getAndSet(..).e(0);
      L_20:
        cancelEpoch.get();
        if (if-eqz(p1)) goto L_33;
        current.compareAndSet(p0, 0);
        p0.e(0);
        return 0;
      L_33:
        return 1;
    }

    public final long beginArm() {
        cancelEpoch.get();
        return AtomicLong.get(..);
    }

    public final void cancel() {
        cancelEpoch.incrementAndGet();
        current.getAndSet(0);
        if (if-eqz(AtomicReference.getAndSet(..))) goto L_13;
        AtomicReference.getAndSet(..).e(0);
      L_13:
        return;
    }

    public final boolean isArmed() {
        current.get();
        if (if-eqz(AtomicReference.get(..))) goto L_13;
        AtomicReference.get(..).isActive();
        if (if-ne(Job.isActive(..), 1)) goto L_13;
        return 1;
      L_13:
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.util.MainScheduler$Companion
// ============================================================
package com.wispr.flowapp.util;

public final class MainScheduler$Companion {
    static final MainScheduler$Companion $$INSTANCE;

    static <clinit>() {
        new MainScheduler$Companion();
        $$INSTANCE = new MainScheduler$Companion(..);
        return;
    }

    private MainScheduler$Companion() {
        new Object();
        return;
    }

    public static MainScheduler handler$default(MainScheduler$Companion p0, Handler p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_d;
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
      L_d:
        p0.handler(new Handler(..));
        return MainScheduler$Companion.handler(..);
    }

    public final MainScheduler handler(Handler p0) {
        p0.getClass();
        new HandlerMainScheduler(p0);
        return new HandlerMainScheduler(..);
    }

}

