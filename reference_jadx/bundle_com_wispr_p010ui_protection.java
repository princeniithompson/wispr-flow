
// ===== FILE: com/wispr/p010ui/protection/BatteryPermissionCoordinator.java =====
package com.wispr.p010ui.protection;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import com.wispr.util.FlowLoggerKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p000.AbstractC2387g;
import p000.C3693st;
import p000.db0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rJ5\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0000¢\u0006\u0002\b\u0012J\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eJ\u001d\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\tH\u0000¢\u0006\u0002\b\u0018J\u0015\u0010\u0019\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u001aJG\u0010\u001b\u001a\u00020\t\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u001d\u001a\u0002H\u001c2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u0002H\u001c\u0012\u0006\u0012\u0004\u0018\u0001H\u001c0\r2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u0002H\u001c\u0012\u0004\u0012\u00020\t0\rH\u0000¢\u0006\u0004\b \u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000Ê\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0002¨\u0006\""}, m14736d2 = {"Lcom/wispr/ui/protection/BatteryPermissionCoordinator;", "", "<init>", "()V", "TAG", "", "NEW_TASK_FLAG_MASK", "", "launchBatteryOptimizationRequest", "", "context", "Landroid/content/Context;", "launchForResult", "Lkotlin/Function1;", "Landroid/content/Intent;", "", "launchIntent", "intent", "launchIntent$ui", "launchBestBatterySettings", "safeLaunchIntent", "computeLaunchFlags", "existingFlags", "isActivityContext", "computeLaunchFlags$ui", "hasActivityInContextChain", "hasActivityInContextChain$ui", "hasMatchInChain", "T", "start", "next", "isMatch", "hasMatchInChain$ui", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BatteryPermissionCoordinator {
    public static final int $stable = 0;
    public static final BatteryPermissionCoordinator INSTANCE = new BatteryPermissionCoordinator();
    public static final int NEW_TASK_FLAG_MASK = 268435456;
    private static final String TAG = "BatteryPermissionCoordinator";

    private BatteryPermissionCoordinator() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context hasActivityInContextChain$lambda$0(Context context) {
        context.getClass();
        ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
        if (contextWrapper != null) {
            return contextWrapper.getBaseContext();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasActivityInContextChain$lambda$1(Context context) {
        context.getClass();
        return context instanceof Activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean launchBatteryOptimizationRequest$default(BatteryPermissionCoordinator batteryPermissionCoordinator, Context context, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        return batteryPermissionCoordinator.launchBatteryOptimizationRequest(context, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean launchIntent$ui$default(BatteryPermissionCoordinator batteryPermissionCoordinator, Context context, Intent intent, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        return batteryPermissionCoordinator.launchIntent$ui(context, intent, function1);
    }

    public final int computeLaunchFlags$ui(int existingFlags, boolean isActivityContext) {
        return isActivityContext ? existingFlags : 268435456 | existingFlags;
    }

    public final boolean hasActivityInContextChain$ui(Context context) {
        context.getClass();
        return hasMatchInChain$ui(context, new C3693st(14), new C3693st(15));
    }

    public final <T> boolean hasMatchInChain$ui(T start, Function1<? super T, ? extends T> next, Function1<? super T, Boolean> isMatch) {
        next.getClass();
        isMatch.getClass();
        while (start != null) {
            if (((Boolean) isMatch.invoke(start)).booleanValue()) {
                return true;
            }
            start = (T) next.invoke(start);
        }
        return false;
    }

    public final boolean launchBatteryOptimizationRequest(Context context, Function1<? super Intent, Unit> launchForResult) {
        context.getClass();
        return launchIntent$ui(context, DeviceProtectionManager.INSTANCE.getBatteryOptimizationExemptionIntent(context), launchForResult);
    }

    public final boolean launchBestBatterySettings(Context context) {
        context.getClass();
        for (Pair<String, Intent> pair : DeviceProtectionManager.INSTANCE.getOemBatterySettingsIntents(context)) {
            String str = (String) pair.f27293d;
            if (safeLaunchIntent(context, (Intent) pair.f27294e)) {
                AbstractC2387g.m11503y("Launched OEM battery settings: ", str, TAG);
                return true;
            }
        }
        FlowLoggerKt.logd(TAG, "No OEM intent resolved, falling back to app battery settings");
        return safeLaunchIntent(context, DeviceProtectionManager.INSTANCE.getAppBatterySettingsIntent(context));
    }

    public final boolean launchIntent$ui(Context context, Intent intent, Function1<? super Intent, Unit> launchForResult) {
        Object m14747a;
        context.getClass();
        intent.getClass();
        if (launchForResult != null) {
            try {
                u55 u55Var = Result.f27295e;
                launchForResult.invoke(intent);
                m14747a = Boolean.TRUE;
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            Throwable m14743b = Result.m14743b(m14747a);
            if (m14743b != null) {
                db0.m9175y("Failed to launch via activity result: ", m14743b.getMessage(), TAG, m14743b);
                m14747a = Boolean.FALSE;
            }
            if (((Boolean) m14747a).booleanValue()) {
                return true;
            }
        }
        return safeLaunchIntent(context, intent);
    }

    public final boolean safeLaunchIntent(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        try {
            Intent intent2 = new Intent(intent);
            BatteryPermissionCoordinator batteryPermissionCoordinator = INSTANCE;
            intent2.setFlags(batteryPermissionCoordinator.computeLaunchFlags$ui(intent2.getFlags(), batteryPermissionCoordinator.hasActivityInContextChain$ui(context)));
            if (intent2.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent2);
                return true;
            }
            Object component = intent2.getComponent();
            if (component == null) {
                component = intent2.getAction();
            }
            FlowLoggerKt.logd(TAG, "Intent not resolvable: " + component);
            return false;
        } catch (Exception e) {
            db0.m9174x("Failed to launch intent: ", e.getMessage(), TAG, e);
            return false;
        }
    }
}

// ===== FILE: com/wispr/p010ui/protection/DeviceProtectionManager.java =====
package com.wispr.p010ui.protection;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.EmptyList;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import p000.C3204jo;
import p000.C3916yp;
import p000.C3958zu;
import p000.db0;
import p000.qm1;
import p000.ra0;
import p000.w31;

@Metadata(m14735d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001:\u00014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0002\b\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0006\u0010\u000e\u001a\u00020\bJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0010J\u0010\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u0007\u001a\u00020\u0005J \u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u001c0\u001b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u001d\u001a\u00020\u00102\b\b\u0002\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u001f\u001a\u00020\bJa\u0010 \u001a\u00020\u0010\"\u0004\b\u0000\u0010!2\u0018\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H!0\u001c0\u001b2\u0006\u0010#\u001a\u0002H!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u0002H!\u0012\u0004\u0012\u00020\u00100%2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020'0%H\u0000¢\u0006\u0004\b(\u0010)J\"\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u001c0\u001b2\u0006\u0010+\u001a\u00020\bH\u0002J\"\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u001c0\u001b2\u0006\u0010+\u001a\u00020\bH\u0002J\"\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u001c0\u001b2\u0006\u0010+\u001a\u00020\bH\u0002J\"\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u001c0\u001b2\u0006\u0010+\u001a\u00020\bH\u0002J\"\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u001c0\u001b2\u0006\u0010+\u001a\u00020\bH\u0002J\"\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u001c0\u001b2\u0006\u0010+\u001a\u00020\bH\u0002J\"\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u001c0\u001b2\u0006\u0010+\u001a\u00020\bH\u0002J\"\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u001c0\u001b2\u0006\u0010+\u001a\u00020\bH\u0002J\"\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u001c0\u001b2\u0006\u0010+\u001a\u00020\bH\u0002R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b6\u0012\b\b7\u0012\u0004\b\u0003\u0010\u0002¨\u00065"}, m14736d2 = {"Lcom/wispr/ui/protection/DeviceProtectionManager;", "", "<init>", "()V", "getManufacturer", "Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;", "resolveManufacturer", "manufacturer", "", "brand", "emulatorAvdName", "resolveManufacturer$ui", "getSystemProperty", SubscriberAttributeKt.JSON_NAME_KEY, "getOemSkinVersion", "isBatteryOptimizationExempt", "", "context", "Landroid/content/Context;", "getBatteryOptimizationExemptionIntent", "Landroid/content/Intent;", "getAppBatterySettingsIntent", "requiresOemBatterySetup", "OFF_ACTIVITY_BATTERY_MANUFACTURERS", "", "requiresOffActivityBatteryFlow", "getOemBatterySettingsIntents", "", "Lkotlin/Pair;", "requiresAutostartForGhostRecovery", "launchAutostartSettings", "getProtectionInstructions", "launchWithFallback", "T", "candidates", "fallbackTarget", "launch", "Lkotlin/Function1;", "onCandidateLaunched", "", "launchWithFallback$ui", "(Ljava/util/List;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z", "samsungIntents", "packageName", "xiaomiIntents", "huaweiIntents", "oppoIntents", "vivoIntents", "realmeIntents", "onePlusIntents", "motorolaIntents", "transsionIntents", "Manufacturer", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DeviceProtectionManager {
    public static final int $stable = 0;
    public static final DeviceProtectionManager INSTANCE = new DeviceProtectionManager();
    private static final Set<Manufacturer> OFF_ACTIVITY_BATTERY_MANUFACTURERS = C3916yp.m21332P(new Manufacturer[]{Manufacturer.REALME, Manufacturer.OPPO, Manufacturer.VIVO, Manufacturer.HUAWEI, Manufacturer.ONEPLUS, Manufacturer.TRANSSION, Manufacturer.XIAOMI});

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;", "", "<init>", "(Ljava/lang/String;I)V", "SAMSUNG", "GOOGLE", "ONEPLUS", "MOTOROLA", "XIAOMI", "HUAWEI", "OPPO", "VIVO", "REALME", "TRANSSION", "OTHER", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Manufacturer {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ Manufacturer[] $VALUES;
        public static final Manufacturer SAMSUNG = new Manufacturer("SAMSUNG", 0);
        public static final Manufacturer GOOGLE = new Manufacturer("GOOGLE", 1);
        public static final Manufacturer ONEPLUS = new Manufacturer("ONEPLUS", 2);
        public static final Manufacturer MOTOROLA = new Manufacturer("MOTOROLA", 3);
        public static final Manufacturer XIAOMI = new Manufacturer("XIAOMI", 4);
        public static final Manufacturer HUAWEI = new Manufacturer("HUAWEI", 5);
        public static final Manufacturer OPPO = new Manufacturer("OPPO", 6);
        public static final Manufacturer VIVO = new Manufacturer("VIVO", 7);
        public static final Manufacturer REALME = new Manufacturer("REALME", 8);
        public static final Manufacturer TRANSSION = new Manufacturer("TRANSSION", 9);
        public static final Manufacturer OTHER = new Manufacturer("OTHER", 10);

        private static final /* synthetic */ Manufacturer[] $values() {
            return new Manufacturer[]{SAMSUNG, GOOGLE, ONEPLUS, MOTOROLA, XIAOMI, HUAWEI, OPPO, VIVO, REALME, TRANSSION, OTHER};
        }

        static {
            Manufacturer[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private Manufacturer(String str, int i) {
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static Manufacturer valueOf(String str) {
            return (Manufacturer) Enum.valueOf(Manufacturer.class, str);
        }

        public static Manufacturer[] values() {
            return (Manufacturer[]) $VALUES.clone();
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Manufacturer.values().length];
            try {
                iArr[Manufacturer.XIAOMI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Manufacturer.OPPO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Manufacturer.REALME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Manufacturer.VIVO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Manufacturer.SAMSUNG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Manufacturer.HUAWEI.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Manufacturer.ONEPLUS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Manufacturer.MOTOROLA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Manufacturer.TRANSSION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Manufacturer.GOOGLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Manufacturer.OTHER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DeviceProtectionManager() {
    }

    private final String getSystemProperty(String key) {
        try {
            Object invoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, key);
            String str = invoke instanceof String ? (String) invoke : null;
            if (str != null) {
                if (!StringsKt.m15169N(str)) {
                    return str;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private final List<Pair<String, Intent>> huaweiIntents(String packageName) {
        Intent intent = new Intent();
        Pair m9172v = db0.m9172v("com.huawei.systemmanager", "com.huawei.systemmanager.startupmgr.ui.StartupNormalAppListActivity", intent, "App launch management", intent);
        Intent intent2 = new Intent();
        Pair m9172v2 = db0.m9172v("com.huawei.systemmanager", "com.huawei.systemmanager.optimize.process.ProtectActivity", intent2, "Startup manager", intent2);
        Intent intent3 = new Intent();
        Pair m9172v3 = db0.m9172v("com.huawei.systemmanager", "com.huawei.systemmanager.power.ui.HwPowerManagerActivity", intent3, "Power management", intent3);
        Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent4.setData(Uri.parse("package:" + packageName));
        return C3246b.m14801j(m9172v, m9172v2, m9172v3, new Pair("App details", intent4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean launchAutostartSettings$lambda$0(Context context, Intent intent) {
        intent.getClass();
        try {
            context.startActivity(intent.addFlags(BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchWithFallback$lambda$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean launchWithFallback$ui$default(DeviceProtectionManager deviceProtectionManager, List list, Object obj, Function1 function1, Function1 function12, int i, Object obj2) {
        if ((i & 8) != 0) {
            function12 = new w31(17);
        }
        return deviceProtectionManager.launchWithFallback$ui(list, obj, function1, function12);
    }

    private final List<Pair<String, Intent>> motorolaIntents(String packageName) {
        Intent intent = new Intent();
        Pair m9172v = db0.m9172v("com.android.settings", "com.android.settings.Settings$BatteryOptimizationActivity", intent, "Battery optimization", intent);
        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent2.setData(Uri.parse("package:" + packageName));
        return C3246b.m14801j(m9172v, new Pair("App details", intent2));
    }

    private final List<Pair<String, Intent>> onePlusIntents(String packageName) {
        Intent intent = new Intent();
        Pair m9172v = db0.m9172v("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity", intent, "Auto-launch management", intent);
        Intent intent2 = new Intent();
        Pair m9172v2 = db0.m9172v("com.oneplus.security", "com.oneplus.security.chainlaunch.view.ChainLaunchAppListActivity", intent2, "App auto-launch", intent2);
        Intent intent3 = new Intent();
        Pair m9172v3 = db0.m9172v("com.android.settings", "com.android.settings.Settings$BatteryOptimizationActivity", intent3, "Battery optimization", intent3);
        Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent4.setData(Uri.parse("package:" + packageName));
        return C3246b.m14801j(m9172v, m9172v2, m9172v3, new Pair("App details", intent4));
    }

    private final List<Pair<String, Intent>> oppoIntents(String packageName) {
        Intent intent = new Intent();
        Pair m9172v = db0.m9172v("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity", intent, "Auto-launch management", intent);
        Intent intent2 = new Intent();
        Pair m9172v2 = db0.m9172v("com.coloros.safecenter", "com.coloros.safecenter.startupapp.StartupAppListActivity", intent2, "Startup manager", intent2);
        Intent intent3 = new Intent();
        Pair m9172v3 = db0.m9172v("com.coloros.oppoguardelf", "com.coloros.powermanager.fuelgaue.PowerUsageModelActivity", intent3, "Battery optimization", intent3);
        Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent4.setData(Uri.parse("package:" + packageName));
        return C3246b.m14801j(m9172v, m9172v2, m9172v3, new Pair("App details", intent4));
    }

    private final List<Pair<String, Intent>> realmeIntents(String packageName) {
        Intent intent = new Intent();
        Pair m9172v = db0.m9172v("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity", intent, "Auto-launch management", intent);
        Intent intent2 = new Intent();
        Pair m9172v2 = db0.m9172v("com.coloros.safecenter", "com.coloros.safecenter.startupapp.StartupAppListActivity", intent2, "Startup manager", intent2);
        Intent intent3 = new Intent();
        Pair m9172v3 = db0.m9172v("com.oplus.battery", "com.oplus.powermanager.fuelgaue.PowerUsageModelActivity", intent3, "App power management", intent3);
        Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent4.setData(Uri.parse("package:" + packageName));
        return C3246b.m14801j(m9172v, m9172v2, m9172v3, new Pair("App details", intent4));
    }

    public static /* synthetic */ boolean requiresAutostartForGhostRecovery$default(DeviceProtectionManager deviceProtectionManager, Manufacturer manufacturer, int i, Object obj) {
        if ((i & 1) != 0) {
            manufacturer = deviceProtectionManager.getManufacturer();
        }
        return deviceProtectionManager.requiresAutostartForGhostRecovery(manufacturer);
    }

    public static /* synthetic */ boolean requiresOffActivityBatteryFlow$default(DeviceProtectionManager deviceProtectionManager, Manufacturer manufacturer, int i, Object obj) {
        if ((i & 1) != 0) {
            manufacturer = deviceProtectionManager.getManufacturer();
        }
        return deviceProtectionManager.requiresOffActivityBatteryFlow(manufacturer);
    }

    public static /* synthetic */ Manufacturer resolveManufacturer$ui$default(DeviceProtectionManager deviceProtectionManager, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return deviceProtectionManager.resolveManufacturer$ui(str, str2, str3);
    }

    private final List<Pair<String, Intent>> samsungIntents(String packageName) {
        Intent intent = new Intent();
        Pair m9172v = db0.m9172v("com.samsung.android.lool", "com.samsung.android.sm.battery.ui.usage.BatteryUsageLimitActivity", intent, "Battery usage limits", intent);
        Intent intent2 = new Intent();
        Pair m9172v2 = db0.m9172v("com.samsung.android.lool", "com.samsung.android.sm.battery.ui.BatteryActivity", intent2, "Sleeping apps", intent2);
        Intent intent3 = new Intent();
        Pair m9172v3 = db0.m9172v("com.samsung.android.lool", "com.samsung.android.sm.ui.battery.BatteryActivity", intent3, "Device care battery", intent3);
        Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent4.setData(Uri.parse("package:" + packageName));
        return C3246b.m14801j(m9172v, m9172v2, m9172v3, new Pair("App power management", intent4));
    }

    private final List<Pair<String, Intent>> transsionIntents(String packageName) {
        Intent intent = new Intent();
        Pair m9172v = db0.m9172v("com.transsion.phonemanager", "com.transsion.phonemanager.permission.autorun.AutoRunPermissionActivity", intent, "Autostart management", intent);
        Intent intent2 = new Intent();
        Pair m9172v2 = db0.m9172v("com.itel.phonemaster", "com.transsion.phonemanager.permission.autorun.AutoRunPermissionActivity", intent2, "Phone manager autostart", intent2);
        Intent intent3 = new Intent();
        Pair m9172v3 = db0.m9172v("com.transsion.security", "com.transsion.security.permission.autorun.AutoRunPermissionActivity", intent3, "Security center", intent3);
        Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent4.setData(Uri.parse("package:" + packageName));
        return C3246b.m14801j(m9172v, m9172v2, m9172v3, new Pair("App details", intent4));
    }

    private final List<Pair<String, Intent>> vivoIntents(String packageName) {
        Intent intent = new Intent();
        Pair m9172v = db0.m9172v("com.iqoo.secure", "com.iqoo.secure.ui.phoneoptimize.AddWhiteListActivity", intent, "Autostart management", intent);
        Intent intent2 = new Intent();
        Pair m9172v2 = db0.m9172v("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.BgStartUpManagerActivity", intent2, "Background app management", intent2);
        Intent intent3 = new Intent();
        Pair m9172v3 = db0.m9172v("com.iqoo.secure", "com.iqoo.secure.ui.phoneoptimize.BgStartUpManager", intent3, "i-Manager whitelist", intent3);
        Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent4.setData(Uri.parse("package:" + packageName));
        return C3246b.m14801j(m9172v, m9172v2, m9172v3, new Pair("App details", intent4));
    }

    private final List<Pair<String, Intent>> xiaomiIntents(String packageName) {
        Intent intent = new Intent();
        Pair m9172v = db0.m9172v("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity", intent, "Autostart management", intent);
        Intent intent2 = new Intent("miui.intent.action.POWER_HIDE_MODE_APP_LIST");
        intent2.putExtra("package_name", packageName);
        intent2.putExtra("package_label", "Wispr Flow");
        Pair pair = new Pair("App battery saver", intent2);
        Intent intent3 = new Intent();
        intent3.setComponent(new ComponentName("com.miui.powerkeeper", "com.miui.powerkeeper.ui.HiddenAppsConfigActivity"));
        intent3.putExtra("package_name", packageName);
        intent3.putExtra("package_label", "Wispr Flow");
        Pair pair2 = new Pair("Battery saver", intent3);
        Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent4.setData(Uri.parse("package:" + packageName));
        return C3246b.m14801j(m9172v, pair, pair2, new Pair("App details", intent4));
    }

    public final Intent getAppBatterySettingsIntent(Context context) {
        context.getClass();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        return intent;
    }

    public final Intent getBatteryOptimizationExemptionIntent(Context context) {
        context.getClass();
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        return intent;
    }

    public final Manufacturer getManufacturer() {
        String systemProperty = getSystemProperty("ro.boot.qemu.avd_name");
        if (systemProperty == null) {
            systemProperty = getSystemProperty("ro.kernel.qemu.avd_name");
        }
        String str = Build.MANUFACTURER;
        str.getClass();
        String str2 = Build.BRAND;
        str2.getClass();
        return resolveManufacturer$ui(str, str2, systemProperty);
    }

    public final List<Pair<String, Intent>> getOemBatterySettingsIntents(Context context) {
        context.getClass();
        String packageName = context.getPackageName();
        switch (WhenMappings.$EnumSwitchMapping$0[getManufacturer().ordinal()]) {
            case 1:
                packageName.getClass();
                return xiaomiIntents(packageName);
            case 2:
                packageName.getClass();
                return oppoIntents(packageName);
            case 3:
                packageName.getClass();
                return realmeIntents(packageName);
            case 4:
                packageName.getClass();
                return vivoIntents(packageName);
            case 5:
                packageName.getClass();
                return samsungIntents(packageName);
            case 6:
                packageName.getClass();
                return huaweiIntents(packageName);
            case 7:
                packageName.getClass();
                return onePlusIntents(packageName);
            case 8:
                packageName.getClass();
                return motorolaIntents(packageName);
            case 9:
                packageName.getClass();
                return transsionIntents(packageName);
            case 10:
            case 11:
                return EmptyList.f27311d;
            default:
                ra0.m18540d();
                return null;
        }
    }

    public final String getOemSkinVersion() {
        String systemProperty;
        switch (WhenMappings.$EnumSwitchMapping$0[getManufacturer().ordinal()]) {
            case 1:
                systemProperty = getSystemProperty("ro.miui.ui.version.name");
                break;
            case 2:
            case 3:
                systemProperty = getSystemProperty("ro.build.version.opporom");
                break;
            case 4:
                systemProperty = getSystemProperty("ro.vivo.os.version");
                break;
            case 5:
                systemProperty = getSystemProperty("ro.build.version.oneui");
                break;
            case 6:
                systemProperty = getSystemProperty("ro.build.version.emui");
                break;
            default:
                systemProperty = null;
                break;
        }
        if (systemProperty != null) {
            return systemProperty;
        }
        String str = Build.DISPLAY;
        str.getClass();
        return str;
    }

    public final String getProtectionInstructions() {
        switch (WhenMappings.$EnumSwitchMapping$0[getManufacturer().ordinal()]) {
            case 1:
                return "1. Go to Settings > Apps > Manage apps > Wispr Flow > Autostart (enable)\n2. Go to Settings > Apps > Wispr Flow > Battery saver > No restrictions\n3. Lock Wispr Flow in Recent Apps (swipe down on the app card)";
            case 2:
                return "1. Go to Settings > App Management > App List > Wispr Flow\n2. Enable \"Allow Auto-Launch\" and \"Allow Background Activity\"\n3. Disable power saving mode or add Wispr Flow to exceptions";
            case 3:
                return "1. Go to Settings > Battery > Battery Optimization\n2. Set Wispr Flow to \"Not optimized\"\n3. Enable Auto Launch and allow background activity";
            case 4:
                return "1. Go to Settings > More Settings > Applications > Autostart\n2. Enable Wispr Flow\n3. Lock Wispr Flow in recent apps (swipe down on the app card)";
            case 5:
                return "1. Go to Settings > Battery > Background usage limits\n2. Add Wispr Flow to \"Never sleeping apps\"\n3. Go to Settings > Apps > Wispr Flow > Battery > Unrestricted\n4. Disable \"Put unused apps to sleep\"";
            case 6:
                return "1. Go to Settings > Apps > App launch > Wispr Flow\n2. Set to \"Manage manually\" and enable all three toggles\n3. Go to Settings > Apps > Special access > Battery optimization\n4. Set Wispr Flow to \"Don't allow\"";
            case 7:
                return "1. Go to Settings > Battery > Battery Optimization\n2. Set Wispr Flow to \"Don't optimize\"\n3. Go to Settings > Apps > App Auto-Launch > enable Wispr Flow\n4. Lock Wispr Flow in recent apps";
            case 8:
                return "1. Go to Settings > Apps > Special app access > Battery optimization\n2. Set Wispr Flow to \"Don't optimize\"\n3. Lock Wispr Flow in recent apps";
            case 9:
                return "1. Go to Security > Permissions > Autostart > enable Wispr Flow\n2. Go to Settings > Battery > Battery optimization\n3. Set Wispr Flow to \"Don't optimize\"\n4. Lock Wispr Flow in recent apps";
            case 10:
                return "1. Go to Settings > Apps > Wispr Flow > Battery\n2. Select \"Unrestricted\"";
            case 11:
                return "1. Go to Settings > Apps > Wispr Flow > Battery\n2. Disable battery optimization\n3. If available, enable autostart for Wispr Flow\n4. Lock Wispr Flow in recent apps";
            default:
                ra0.m18540d();
                return null;
        }
    }

    public final boolean isBatteryOptimizationExempt(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (powerManager == null) {
            return false;
        }
        return powerManager.isIgnoringBatteryOptimizations(context.getPackageName());
    }

    public final boolean launchAutostartSettings(Context context) {
        context.getClass();
        List<Pair<String, Intent>> oemBatterySettingsIntents = getOemBatterySettingsIntents(context);
        Intent appBatterySettingsIntent = getAppBatterySettingsIntent(context);
        C3204jo c3204jo = new C3204jo(1);
        c3204jo.f26076e = context;
        VarHandle.storeStoreFence();
        return launchWithFallback$ui$default(this, oemBatterySettingsIntents, appBatterySettingsIntent, c3204jo, null, 8, null);
    }

    public final <T> boolean launchWithFallback$ui(List<? extends Pair<String, ? extends T>> candidates, T fallbackTarget, Function1<? super T, Boolean> launch, Function1<? super String, Unit> onCandidateLaunched) {
        candidates.getClass();
        launch.getClass();
        onCandidateLaunched.getClass();
        for (Pair<String, ? extends T> pair : candidates) {
            String str = (String) pair.f27293d;
            if (((Boolean) launch.invoke(pair.f27294e)).booleanValue()) {
                onCandidateLaunched.invoke(str);
                return true;
            }
        }
        return ((Boolean) launch.invoke(fallbackTarget)).booleanValue();
    }

    public final boolean requiresAutostartForGhostRecovery(Manufacturer manufacturer) {
        manufacturer.getClass();
        return manufacturer == Manufacturer.XIAOMI || manufacturer == Manufacturer.HUAWEI || manufacturer == Manufacturer.TRANSSION;
    }

    public final boolean requiresOemBatterySetup() {
        return getManufacturer() != Manufacturer.GOOGLE;
    }

    public final boolean requiresOffActivityBatteryFlow(Manufacturer manufacturer) {
        manufacturer.getClass();
        return OFF_ACTIVITY_BATTERY_MANUFACTURERS.contains(manufacturer);
    }

    public final Manufacturer resolveManufacturer$ui(String manufacturer, String brand, String emulatorAvdName) {
        String str;
        manufacturer.getClass();
        brand.getClass();
        Locale locale = Locale.ROOT;
        String lowerCase = manufacturer.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = brand.toLowerCase(locale);
        lowerCase2.getClass();
        if (emulatorAvdName != null) {
            str = emulatorAvdName.toLowerCase(locale);
            str.getClass();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        return (StringsKt.m15161F(lowerCase, "samsung", false) || StringsKt.m15161F(lowerCase2, "samsung", false) || StringsKt.m15161F(str, "samsung", false) || StringsKt.m15161F(str, "galaxy", false)) ? Manufacturer.SAMSUNG : (StringsKt.m15161F(lowerCase, C3958zu.f44745b, false) || StringsKt.m15161F(lowerCase2, C3958zu.f44745b, false)) ? Manufacturer.GOOGLE : (StringsKt.m15161F(lowerCase, "oneplus", false) || StringsKt.m15161F(lowerCase2, "oneplus", false) || StringsKt.m15161F(str, "oneplus", false) || StringsKt.m15161F(str, "oxygen", false)) ? Manufacturer.ONEPLUS : (StringsKt.m15161F(lowerCase, "motorola", false) || StringsKt.m15161F(lowerCase2, "motorola", false) || StringsKt.m15161F(lowerCase, "lenovo", false) || StringsKt.m15161F(str, "motorola", false) || StringsKt.m15161F(str, "lenovo", false)) ? Manufacturer.MOTOROLA : (StringsKt.m15161F(lowerCase, "xiaomi", false) || StringsKt.m15161F(lowerCase2, "xiaomi", false) || StringsKt.m15161F(lowerCase, "redmi", false) || StringsKt.m15161F(lowerCase2, "redmi", false) || StringsKt.m15161F(lowerCase2, "poco", false) || StringsKt.m15161F(str, "xiaomi", false) || StringsKt.m15161F(str, "redmi", false) || StringsKt.m15161F(str, "poco", false)) ? Manufacturer.XIAOMI : (StringsKt.m15161F(lowerCase, "huawei", false) || StringsKt.m15161F(lowerCase2, "huawei", false) || StringsKt.m15161F(lowerCase, "honor", false) || StringsKt.m15161F(lowerCase2, "honor", false) || StringsKt.m15161F(str, "huawei", false) || StringsKt.m15161F(str, "honor", false)) ? Manufacturer.HUAWEI : (StringsKt.m15161F(lowerCase, "oppo", false) || StringsKt.m15161F(lowerCase2, "oppo", false) || StringsKt.m15161F(str, "oppo", false)) ? Manufacturer.OPPO : (StringsKt.m15161F(lowerCase, "vivo", false) || StringsKt.m15161F(lowerCase2, "vivo", false) || StringsKt.m15161F(str, "vivo", false)) ? Manufacturer.VIVO : (StringsKt.m15161F(lowerCase, "realme", false) || StringsKt.m15161F(lowerCase2, "realme", false) || StringsKt.m15161F(str, "realme", false)) ? Manufacturer.REALME : (StringsKt.m15161F(lowerCase, "tecno", false) || StringsKt.m15161F(lowerCase2, "tecno", false) || StringsKt.m15161F(lowerCase, "infinix", false) || StringsKt.m15161F(lowerCase2, "infinix", false) || StringsKt.m15161F(lowerCase, "itel", false) || StringsKt.m15161F(lowerCase2, "itel", false) || StringsKt.m15161F(lowerCase, "transsion", false) || StringsKt.m15161F(str, "tecno", false) || StringsKt.m15161F(str, "infinix", false) || StringsKt.m15161F(str, "itel", false) || StringsKt.m15161F(str, "transsion", false)) ? Manufacturer.TRANSSION : Manufacturer.OTHER;
    }
}
