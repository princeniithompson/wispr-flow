
// ===== FILE: com/wispr/flowapp/util/ConfigurationCompat.java =====
package com.wispr.flowapp.util;

import android.content.res.Configuration;
import android.os.Build;
import com.wispr.util.FlowLogger;
import java.lang.reflect.Field;
import kotlin.Metadata;
import p000.sx2;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0007b\u0002\b\u000b¢\u0006\u0002\u0010\nJ\u0014\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0007b\u0002\b\u000bJ\u0014\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0007b\u0002\b\u000bJ\f\u0010\u000f\u001a\u00020\u0010H\u0007b\u0002\b\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/flowapp/util/ConfigurationCompat;", "", "<init>", "()V", "TAG", "", "getFontWeightAdjustment", "", "config", "Landroid/content/res/Configuration;", "(Landroid/content/res/Configuration;)Ljava/lang/Integer;", "Lkotlin/jvm/JvmStatic;", "clampFontScale", "", "safelyResetFontWeightAdjustment", "hasCompleteConfigurationApi31", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ConfigurationCompat {
    public static final int $stable = 0;
    public static final ConfigurationCompat INSTANCE = new ConfigurationCompat();
    private static final String TAG = "ConfigurationCompat";

    private ConfigurationCompat() {
    }

    public static final void clampFontScale(Configuration config) {
        config.getClass();
        float f = config.fontScale;
        if (f == 1.3f) {
            config.fontScale = 1.0f;
        } else if (f >= 1.3f) {
            config.fontScale = 1.3f;
        }
    }

    public static final Integer getFontWeightAdjustment(Configuration config) {
        config.getClass();
        try {
            Field declaredField = Configuration.class.getDeclaredField("fontWeightAdjustment");
            declaredField.setAccessible(true);
            return Integer.valueOf(declaredField.getInt(config));
        } catch (IllegalAccessException e) {
            FlowLogger.INSTANCE.logw(TAG, "Cannot access fontWeightAdjustment field", e);
            return null;
        } catch (NoSuchFieldException e2) {
            FlowLogger.INSTANCE.logw(TAG, "fontWeightAdjustment field not found on API " + Build.VERSION.SDK_INT, e2);
            return null;
        } catch (Exception e3) {
            FlowLogger.INSTANCE.logw(TAG, "Unexpected error accessing fontWeightAdjustment", e3);
            return null;
        } catch (NoSuchFieldError e4) {
            FlowLogger.INSTANCE.logw(TAG, "fontWeightAdjustment field does not exist in Configuration class", e4);
            return null;
        }
    }

    public static final boolean hasCompleteConfigurationApi31() {
        try {
            Configuration.class.getDeclaredField("fontWeightAdjustment");
            return true;
        } catch (NoSuchFieldException unused) {
            FlowLogger.logw$default(FlowLogger.INSTANCE, TAG, sx2.m19177i(Build.VERSION.SDK_INT, "Device reports API ", " but missing Configuration.fontWeightAdjustment"), null, 4, null);
            return false;
        }
    }

    public static final void safelyResetFontWeightAdjustment(Configuration config) {
        config.getClass();
        try {
            Field declaredField = Configuration.class.getDeclaredField("fontWeightAdjustment");
            declaredField.setAccessible(true);
            declaredField.setInt(config, 0);
        } catch (IllegalAccessException e) {
            FlowLogger.INSTANCE.logw(TAG, "Cannot reset fontWeightAdjustment: field not accessible", e);
        } catch (NoSuchFieldError e2) {
            FlowLogger.INSTANCE.logw(TAG, "Cannot reset fontWeightAdjustment: field does not exist", e2);
        } catch (NoSuchFieldException e3) {
            FlowLogger.INSTANCE.logw(TAG, "Cannot reset fontWeightAdjustment: field not found on API " + Build.VERSION.SDK_INT, e3);
        } catch (Exception e4) {
            FlowLogger.INSTANCE.logw(TAG, "Unexpected error resetting fontWeightAdjustment", e4);
        }
    }
}

// ===== FILE: com/wispr/flowapp/util/FontScaleTags.java =====
package com.wispr.flowapp.util;

import android.content.Context;
import android.provider.Settings;
import io.sentry.AbstractC3159y3;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ)\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0012J\"\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bJ\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/flowapp/util/FontScaleTags;", "", "<init>", "()V", "SYSTEM", "", "EFFECTIVE", "DEVICE_DEFAULT", "UNSET", "DEVICE_FONT_SCALE_SETTING", "deviceDefault", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Ljava/lang/Float;", "processTags", "", "systemFontScale", "(FLjava/lang/Float;)Ljava/util/Map;", "activityTags", "effectiveFontScale", "tagActivity", "", "format", "fontScale", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FontScaleTags {
    public static final int $stable = 0;
    public static final String DEVICE_DEFAULT = "font_scale_device_default";
    private static final String DEVICE_FONT_SCALE_SETTING = "device_font_scale";
    public static final String EFFECTIVE = "font_scale_effective";
    public static final FontScaleTags INSTANCE = new FontScaleTags();
    public static final String SYSTEM = "font_scale_system";
    public static final String UNSET = "unset";

    private FontScaleTags() {
    }

    private final String format(float fontScale) {
        return String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fontScale)}, 1));
    }

    public final Map<String, String> activityTags(float systemFontScale, float effectiveFontScale) {
        return C3248c.m14838f(new Pair(SYSTEM, format(systemFontScale)), new Pair(EFFECTIVE, format(effectiveFontScale)));
    }

    public final Float deviceDefault(Context context) {
        context.getClass();
        Float valueOf = Float.valueOf(Settings.System.getFloat(context.getContentResolver(), DEVICE_FONT_SCALE_SETTING, Float.NaN));
        if (Float.isNaN(valueOf.floatValue())) {
            return null;
        }
        return valueOf;
    }

    public final Map<String, String> processTags(float systemFontScale, Float deviceDefault) {
        String str;
        Pair pair = new Pair(SYSTEM, format(systemFontScale));
        if (deviceDefault == null || (str = format(deviceDefault.floatValue())) == null) {
            str = UNSET;
        }
        return C3248c.m14838f(pair, new Pair(DEVICE_DEFAULT, str));
    }

    public final void tagActivity(float systemFontScale, float effectiveFontScale) {
        for (Map.Entry<String, String> entry : activityTags(systemFontScale, effectiveFontScale).entrySet()) {
            AbstractC3159y3.m13852m(entry.getKey(), entry.getValue());
        }
    }
}

// ===== FILE: com/wispr/flowapp/util/HandlerMainScheduler.java =====
package com.wispr.flowapp.util;

import android.os.Handler;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/util/HandlerMainScheduler;", "Lcom/wispr/flowapp/util/MainScheduler;", "handler", "Landroid/os/Handler;", "<init>", "(Landroid/os/Handler;)V", "post", "", "runnable", "Ljava/lang/Runnable;", "postDelayed", "delayMs", "", "remove", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
final class HandlerMainScheduler implements MainScheduler {
    private final Handler handler;

    public HandlerMainScheduler(Handler handler) {
        handler.getClass();
        this.handler = handler;
    }

    @Override // com.wispr.flowapp.util.MainScheduler
    public void post(Runnable runnable) {
        runnable.getClass();
        this.handler.post(runnable);
    }

    @Override // com.wispr.flowapp.util.MainScheduler
    public void postDelayed(Runnable runnable, long delayMs) {
        runnable.getClass();
        this.handler.postDelayed(runnable, delayMs);
    }

    @Override // com.wispr.flowapp.util.MainScheduler
    public void remove(Runnable runnable) {
        runnable.getClass();
        this.handler.removeCallbacks(runnable);
    }
}

// ===== FILE: com/wispr/flowapp/util/MainScheduler.java =====
package com.wispr.flowapp.util;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/util/MainScheduler;", "", "post", "", "runnable", "Ljava/lang/Runnable;", "postDelayed", "delayMs", "", "remove", "Companion", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface MainScheduler {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0004\u001a\u00020\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/util/MainScheduler$Companion;", "", "<init>", "()V", "handler", "Lcom/wispr/flowapp/util/MainScheduler;", "Landroid/os/Handler;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public static /* synthetic */ MainScheduler handler$default(Companion companion, Handler handler, int i, Object obj) {
            if ((i & 1) != 0) {
                handler = new Handler(Looper.getMainLooper());
            }
            return companion.handler(handler);
        }

        public final MainScheduler handler(Handler handler) {
            handler.getClass();
            return new HandlerMainScheduler(handler);
        }
    }

    void post(Runnable runnable);

    void postDelayed(Runnable runnable, long delayMs);

    void remove(Runnable runnable);
}

// ===== FILE: com/wispr/flowapp/util/SingleJobSlot.java =====
package com.wispr.flowapp.util;

import com.wispr.auth.AuthSignalTelemetry;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlinx.coroutines.Job;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\fR\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/flowapp/util/SingleJobSlot;", "", "<init>", "()V", "current", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlinx/coroutines/Job;", "cancelEpoch", "Ljava/util/concurrent/atomic/AtomicLong;", "beginArm", "", AuthSignalTelemetry.C1705a.f11507e, "", "job", "armEpoch", "cancel", "", "isArmed", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SingleJobSlot {
    public static final int $stable = 8;
    private final AtomicReference<Job> current = new AtomicReference<>(null);
    private final AtomicLong cancelEpoch = new AtomicLong(0);

    public final boolean arm(Job job, long armEpoch) {
        job.getClass();
        if (this.cancelEpoch.get() != armEpoch) {
            job.mo15328e(null);
            return false;
        }
        Job andSet = this.current.getAndSet(job);
        if (andSet != null) {
            andSet.mo15328e(null);
        }
        if (this.cancelEpoch.get() == armEpoch) {
            return true;
        }
        this.current.compareAndSet(job, null);
        job.mo15328e(null);
        return false;
    }

    public final long beginArm() {
        return this.cancelEpoch.get();
    }

    public final void cancel() {
        this.cancelEpoch.incrementAndGet();
        Job andSet = this.current.getAndSet(null);
        if (andSet != null) {
            andSet.mo15328e(null);
        }
    }

    public final boolean isArmed() {
        Job job = this.current.get();
        return job != null && job.isActive();
    }
}
