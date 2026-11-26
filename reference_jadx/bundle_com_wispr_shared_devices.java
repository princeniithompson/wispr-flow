
// ===== FILE: com/wispr/shared/devices/NotetakerBannerResolverKt.java =====
package com.wispr.shared.devices;

import com.wispr.flowapp.sentry.MicPermissionSheetTelemetry;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a(\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003¨\u0006\u0007"}, m14736d2 = {"resolveNotetakerBanner", "Lcom/wispr/shared/devices/NotetakerBannerVariant;", "flagEnabled", "", "deviceListLoaded", "hasMac", MicPermissionSheetTelemetry.Stage.DISMISSED, "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class NotetakerBannerResolverKt {
    public static final NotetakerBannerVariant resolveNotetakerBanner(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z && z2 && !z4) {
            return z3 ? NotetakerBannerVariant.INFO : NotetakerBannerVariant.TRY_DESKTOP;
        }
        return null;
    }
}

// ===== FILE: com/wispr/shared/devices/NotetakerBannerVariant.java =====
package com.wispr.shared.devices;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/shared/devices/NotetakerBannerVariant;", "", "<init>", "(Ljava/lang/String;I)V", "INFO", "TRY_DESKTOP", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class NotetakerBannerVariant {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ NotetakerBannerVariant[] $VALUES;
    public static final NotetakerBannerVariant INFO = new NotetakerBannerVariant("INFO", 0);
    public static final NotetakerBannerVariant TRY_DESKTOP = new NotetakerBannerVariant("TRY_DESKTOP", 1);

    private static final /* synthetic */ NotetakerBannerVariant[] $values() {
        return new NotetakerBannerVariant[]{INFO, TRY_DESKTOP};
    }

    static {
        NotetakerBannerVariant[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private NotetakerBannerVariant(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static NotetakerBannerVariant valueOf(String str) {
        return (NotetakerBannerVariant) Enum.valueOf(NotetakerBannerVariant.class, str);
    }

    public static NotetakerBannerVariant[] values() {
        return (NotetakerBannerVariant[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/shared/devices/RegisteredDevicesKt.java =====
package com.wispr.shared.devices;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.C3328d;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, m14736d2 = {"hasFlowOnMac", "", "", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class RegisteredDevicesKt {
    public static final boolean hasFlowOnMac(List<String> list) {
        list.getClass();
        if (!list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (C3328d.m15213t((String) it.next(), "darwin_", false)) {
                    return true;
                }
            }
        }
        return false;
    }
}
