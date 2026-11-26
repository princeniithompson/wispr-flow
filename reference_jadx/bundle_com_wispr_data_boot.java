
// ===== FILE: com/wispr/data/boot/BootStartDecision.java =====
package com.wispr.data.boot;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u001f\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, m14736d2 = {"Lcom/wispr/data/boot/BootStartDecision;", "", "<init>", "()V", "classify", "Lcom/wispr/data/boot/BootStartPlan;", "accessibilityEnabled", "", "bootStartWhenA11yDisabledEnabled", "bootStartSnapshotEnabled", "rawFlag", "signedIn", "(Ljava/lang/Object;Z)Ljava/lang/Boolean;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BootStartDecision {
    public static final BootStartDecision INSTANCE = new BootStartDecision();

    private BootStartDecision() {
    }

    public final Boolean bootStartSnapshotEnabled(Object rawFlag, boolean signedIn) {
        if (rawFlag == null) {
            return null;
        }
        return Boolean.valueOf(rawFlag.equals(Boolean.TRUE) && signedIn);
    }

    public final BootStartPlan classify(boolean accessibilityEnabled, boolean bootStartWhenA11yDisabledEnabled) {
        return accessibilityEnabled ? new BootStartPlan(true, false, BootStartOutcome.STARTED) : bootStartWhenA11yDisabledEnabled ? new BootStartPlan(true, true, BootStartOutcome.STARTED_A11Y_OFF) : new BootStartPlan(false, true, BootStartOutcome.NOTIFY_ONLY);
    }
}

// ===== FILE: com/wispr/data/boot/BootStartOutcome.java =====
package com.wispr.data.boot;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/data/boot/BootStartOutcome;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "STARTED", "STARTED_A11Y_OFF", "NOTIFY_ONLY", "THREW", "OBSERVED", "FOREGROUND_REFUSED", "SKIPPED_NO_EXEMPTION", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BootStartOutcome {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ BootStartOutcome[] $VALUES;
    private final String wire;
    public static final BootStartOutcome STARTED = new BootStartOutcome("STARTED", 0, "started");
    public static final BootStartOutcome STARTED_A11Y_OFF = new BootStartOutcome("STARTED_A11Y_OFF", 1, "started_a11y_off");
    public static final BootStartOutcome NOTIFY_ONLY = new BootStartOutcome("NOTIFY_ONLY", 2, "notify_only");
    public static final BootStartOutcome THREW = new BootStartOutcome("THREW", 3, "threw");
    public static final BootStartOutcome OBSERVED = new BootStartOutcome("OBSERVED", 4, "observed");
    public static final BootStartOutcome FOREGROUND_REFUSED = new BootStartOutcome("FOREGROUND_REFUSED", 5, "foreground_refused");
    public static final BootStartOutcome SKIPPED_NO_EXEMPTION = new BootStartOutcome("SKIPPED_NO_EXEMPTION", 6, "skipped_no_exemption");

    private static final /* synthetic */ BootStartOutcome[] $values() {
        return new BootStartOutcome[]{STARTED, STARTED_A11Y_OFF, NOTIFY_ONLY, THREW, OBSERVED, FOREGROUND_REFUSED, SKIPPED_NO_EXEMPTION};
    }

    static {
        BootStartOutcome[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private BootStartOutcome(String str, int i, String str2) {
        this.wire = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static BootStartOutcome valueOf(String str) {
        return (BootStartOutcome) Enum.valueOf(BootStartOutcome.class, str);
    }

    public static BootStartOutcome[] values() {
        return (BootStartOutcome[]) $VALUES.clone();
    }

    public final String getWire() {
        return this.wire;
    }
}

// ===== FILE: com/wispr/data/boot/BootStartPlan.java =====
package com.wispr.data.boot;

import kotlin.Metadata;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/data/boot/BootStartPlan;", "", "startService", "", "showDisabledNotification", "plannedOutcome", "Lcom/wispr/data/boot/BootStartOutcome;", "<init>", "(ZZLcom/wispr/data/boot/BootStartOutcome;)V", "getStartService", "()Z", "getShowDisabledNotification", "getPlannedOutcome", "()Lcom/wispr/data/boot/BootStartOutcome;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class BootStartPlan {
    private final BootStartOutcome plannedOutcome;
    private final boolean showDisabledNotification;
    private final boolean startService;

    public BootStartPlan(boolean z, boolean z2, BootStartOutcome bootStartOutcome) {
        bootStartOutcome.getClass();
        this.startService = z;
        this.showDisabledNotification = z2;
        this.plannedOutcome = bootStartOutcome;
    }

    public static /* synthetic */ BootStartPlan copy$default(BootStartPlan bootStartPlan, boolean z, boolean z2, BootStartOutcome bootStartOutcome, int i, Object obj) {
        if ((i & 1) != 0) {
            z = bootStartPlan.startService;
        }
        if ((i & 2) != 0) {
            z2 = bootStartPlan.showDisabledNotification;
        }
        if ((i & 4) != 0) {
            bootStartOutcome = bootStartPlan.plannedOutcome;
        }
        return bootStartPlan.copy(z, z2, bootStartOutcome);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getStartService() {
        return this.startService;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getShowDisabledNotification() {
        return this.showDisabledNotification;
    }

    /* renamed from: component3, reason: from getter */
    public final BootStartOutcome getPlannedOutcome() {
        return this.plannedOutcome;
    }

    public final BootStartPlan copy(boolean startService, boolean showDisabledNotification, BootStartOutcome plannedOutcome) {
        plannedOutcome.getClass();
        return new BootStartPlan(startService, showDisabledNotification, plannedOutcome);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BootStartPlan)) {
            return false;
        }
        BootStartPlan bootStartPlan = (BootStartPlan) other;
        return this.startService == bootStartPlan.startService && this.showDisabledNotification == bootStartPlan.showDisabledNotification && this.plannedOutcome == bootStartPlan.plannedOutcome;
    }

    public final BootStartOutcome getPlannedOutcome() {
        return this.plannedOutcome;
    }

    public final boolean getShowDisabledNotification() {
        return this.showDisabledNotification;
    }

    public final boolean getStartService() {
        return this.startService;
    }

    public int hashCode() {
        return this.plannedOutcome.hashCode() + xp5.m20973e(Boolean.hashCode(this.startService) * 31, 31, this.showDisabledNotification);
    }

    public String toString() {
        return "BootStartPlan(startService=" + this.startService + ", showDisabledNotification=" + this.showDisabledNotification + ", plannedOutcome=" + this.plannedOutcome + ")";
    }
}

// ===== FILE: com/wispr/data/boot/BootStartRecord.java =====
package com.wispr.data.boot;

import com.wispr.auth.AuthSignalTelemetry;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u0017J\u0006\u0010\u0018\u001a\u00020\tJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J=\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006%"}, m14736d2 = {"Lcom/wispr/data/boot/BootStartRecord;", "", "trigger", "Lcom/wispr/data/boot/BootStartTrigger;", "accessibilityEnabled", "", AuthSignalTelemetry.C1705a.OUTCOME, "Lcom/wispr/data/boot/BootStartOutcome;", "exceptionClass", "", "startAnywayEnabled", "<init>", "(Lcom/wispr/data/boot/BootStartTrigger;ZLcom/wispr/data/boot/BootStartOutcome;Ljava/lang/String;Z)V", "getTrigger", "()Lcom/wispr/data/boot/BootStartTrigger;", "getAccessibilityEnabled", "()Z", "getOutcome", "()Lcom/wispr/data/boot/BootStartOutcome;", "getExceptionClass", "()Ljava/lang/String;", "getStartAnywayEnabled", "toProperties", "", "encode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class BootStartRecord {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DELIMITER = "|";
    private static final int FIELD_COUNT = 6;
    private static final int SCHEMA_VERSION = 1;
    private final boolean accessibilityEnabled;
    private final String exceptionClass;
    private final BootStartOutcome outcome;
    private final boolean startAnywayEnabled;
    private final BootStartTrigger trigger;

    public BootStartRecord(BootStartTrigger bootStartTrigger, boolean z, BootStartOutcome bootStartOutcome, String str, boolean z2) {
        bootStartTrigger.getClass();
        bootStartOutcome.getClass();
        this.trigger = bootStartTrigger;
        this.accessibilityEnabled = z;
        this.outcome = bootStartOutcome;
        this.exceptionClass = str;
        this.startAnywayEnabled = z2;
    }

    public static /* synthetic */ BootStartRecord copy$default(BootStartRecord bootStartRecord, BootStartTrigger bootStartTrigger, boolean z, BootStartOutcome bootStartOutcome, String str, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            bootStartTrigger = bootStartRecord.trigger;
        }
        if ((i & 2) != 0) {
            z = bootStartRecord.accessibilityEnabled;
        }
        if ((i & 4) != 0) {
            bootStartOutcome = bootStartRecord.outcome;
        }
        if ((i & 8) != 0) {
            str = bootStartRecord.exceptionClass;
        }
        if ((i & 16) != 0) {
            z2 = bootStartRecord.startAnywayEnabled;
        }
        boolean z3 = z2;
        BootStartOutcome bootStartOutcome2 = bootStartOutcome;
        return bootStartRecord.copy(bootStartTrigger, z, bootStartOutcome2, str, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final BootStartTrigger getTrigger() {
        return this.trigger;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getAccessibilityEnabled() {
        return this.accessibilityEnabled;
    }

    /* renamed from: component3, reason: from getter */
    public final BootStartOutcome getOutcome() {
        return this.outcome;
    }

    /* renamed from: component4, reason: from getter */
    public final String getExceptionClass() {
        return this.exceptionClass;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getStartAnywayEnabled() {
        return this.startAnywayEnabled;
    }

    public final BootStartRecord copy(BootStartTrigger trigger, boolean accessibilityEnabled, BootStartOutcome outcome, String exceptionClass, boolean startAnywayEnabled) {
        trigger.getClass();
        outcome.getClass();
        return new BootStartRecord(trigger, accessibilityEnabled, outcome, exceptionClass, startAnywayEnabled);
    }

    public final String encode() {
        String name = this.trigger.name();
        String valueOf = String.valueOf(this.accessibilityEnabled);
        String name2 = this.outcome.name();
        String str = this.exceptionClass;
        if (str == null) {
            str = "";
        }
        return CollectionsKt.m14762S(C3246b.m14801j("1", name, valueOf, name2, str, String.valueOf(this.startAnywayEnabled)), DELIMITER, null, null, null, 62);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BootStartRecord)) {
            return false;
        }
        BootStartRecord bootStartRecord = (BootStartRecord) other;
        return this.trigger == bootStartRecord.trigger && this.accessibilityEnabled == bootStartRecord.accessibilityEnabled && this.outcome == bootStartRecord.outcome && Intrinsics.m14858c(this.exceptionClass, bootStartRecord.exceptionClass) && this.startAnywayEnabled == bootStartRecord.startAnywayEnabled;
    }

    public final boolean getAccessibilityEnabled() {
        return this.accessibilityEnabled;
    }

    public final String getExceptionClass() {
        return this.exceptionClass;
    }

    public final BootStartOutcome getOutcome() {
        return this.outcome;
    }

    public final boolean getStartAnywayEnabled() {
        return this.startAnywayEnabled;
    }

    public final BootStartTrigger getTrigger() {
        return this.trigger;
    }

    public int hashCode() {
        int hashCode = (this.outcome.hashCode() + xp5.m20973e(this.trigger.hashCode() * 31, 31, this.accessibilityEnabled)) * 31;
        String str = this.exceptionClass;
        return Boolean.hashCode(this.startAnywayEnabled) + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final Map<String, Object> toProperties() {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("trigger", this.trigger.getWire());
        mapBuilder.put("accessibility_enabled", Boolean.valueOf(this.accessibilityEnabled));
        mapBuilder.put(AuthSignalTelemetry.C1705a.OUTCOME, this.outcome.getWire());
        mapBuilder.put("start_anyway_enabled", Boolean.valueOf(this.startAnywayEnabled));
        String str = this.exceptionClass;
        if (str != null) {
            mapBuilder.put("exception_class", str);
        }
        return mapBuilder.m14824b();
    }

    public String toString() {
        BootStartTrigger bootStartTrigger = this.trigger;
        boolean z = this.accessibilityEnabled;
        BootStartOutcome bootStartOutcome = this.outcome;
        String str = this.exceptionClass;
        boolean z2 = this.startAnywayEnabled;
        StringBuilder sb = new StringBuilder("BootStartRecord(trigger=");
        sb.append(bootStartTrigger);
        sb.append(", accessibilityEnabled=");
        sb.append(z);
        sb.append(", outcome=");
        sb.append(bootStartOutcome);
        sb.append(", exceptionClass=");
        sb.append(str);
        sb.append(", startAnywayEnabled=");
        return AbstractC2387g.m11489k(sb, z2, ")");
    }

    @Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/boot/BootStartRecord$Companion;", "", "<init>", "()V", "SCHEMA_VERSION", "", "DELIMITER", "", "decode", "Lcom/wispr/data/boot/BootStartRecord;", "raw", "FIELD_COUNT", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BootStartRecord decode(String raw) {
            List split$default;
            Integer intOrNull;
            Object obj;
            Boolean m15187f0;
            Object obj2;
            Boolean m15187f02;
            raw.getClass();
            split$default = StringsKt__StringsKt.split$default(raw, new String[]{BootStartRecord.DELIMITER}, false, 0, 6, null);
            if (split$default.size() == 6 && (intOrNull = StringsKt.toIntOrNull((String) split$default.get(0))) != null && intOrNull.intValue() == 1) {
                Iterator<E> it = BootStartTrigger.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.m14858c(((BootStartTrigger) obj).name(), split$default.get(1))) {
                        break;
                    }
                }
                BootStartTrigger bootStartTrigger = (BootStartTrigger) obj;
                if (bootStartTrigger != null && (m15187f0 = StringsKt.m15187f0((String) split$default.get(2))) != null) {
                    boolean booleanValue = m15187f0.booleanValue();
                    Iterator<E> it2 = BootStartOutcome.getEntries().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it2.next();
                        if (Intrinsics.m14858c(((BootStartOutcome) obj2).name(), split$default.get(3))) {
                            break;
                        }
                    }
                    BootStartOutcome bootStartOutcome = (BootStartOutcome) obj2;
                    if (bootStartOutcome != null && (m15187f02 = StringsKt.m15187f0((String) split$default.get(5))) != null) {
                        boolean booleanValue2 = m15187f02.booleanValue();
                        CharSequence charSequence = (CharSequence) split$default.get(4);
                        return new BootStartRecord(bootStartTrigger, booleanValue, bootStartOutcome, (String) (charSequence.length() != 0 ? charSequence : null), booleanValue2);
                    }
                }
            }
            return null;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/boot/BootStartStore.java =====
package com.wispr.data.boot;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.shared.preferences.PreferenceKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

@Metadata(m14735d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u0011\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\u0018\u001a\u00020\bJ\u0016\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010!\u001a\u00020\u001dJ\u000e\u0010\"\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010#\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\b\u0010$\u001a\u0004\u0018\u00010\nJ\b\u0010%\u001a\u0004\u0018\u00010\nJ\u0006\u0010&\u001a\u00020'J\u000e\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020'J\u0006\u0010*\u001a\u00020\bJ\u000e\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020-J\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u001d\u0018\u00010/R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b1¨\u00060"}, m14736d2 = {"Lcom/wispr/data/boot/BootStartStore;", "", "sharedPrefsManager", "Lcom/wispr/data/preferences/SharedPrefsManager;", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;)V", "Ljavax/inject/Inject;", "recordBootOutcome", "", "record", "Lcom/wispr/data/boot/BootStartRecord;", "drainBootOutcome", "persistFlagSnapshot", "enabled", "", "isFlagSnapshotEnabled", "recordScreenUnlockOutcome", "drainScreenUnlockOutcome", "persistScreenUnlockRecoverySnapshot", "isScreenUnlockRecoverySnapshotEnabled", "persistRecoveryJobSnapshot", "snapshot", "Lcom/wispr/data/boot/FlagSnapshot;", "readRecoveryJobSnapshot", "clearGhostFlagSnapshots", "recordSelfKill", "pid", "", "nowMs", "", "readSelfKills", "", "Lcom/wispr/data/boot/SelfKillRecord;", "readGhostAlertStampMs", "persistGhostAlertStampMs", "recordJobOutcome", "drainJobOutcome", "peekJobOutcome", "readRecoveryJobState", "Lcom/wispr/data/boot/RecoveryJobState;", "persistRecoveryJobState", "state", "clearRecoveryJobState", "recordTaskRemoved", "manufacturer", "", "drainTaskRemoved", "Lkotlin/Pair;", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BootStartStore {
    private final SharedPrefsManager sharedPrefsManager;

    public BootStartStore(SharedPrefsManager sharedPrefsManager) {
        sharedPrefsManager.getClass();
        this.sharedPrefsManager = sharedPrefsManager;
    }

    public final void clearGhostFlagSnapshots() {
        this.sharedPrefsManager.remove(PreferenceKeys.KEY_RECOVERY_JOB_SNAPSHOT, true);
    }

    public final void clearRecoveryJobState() {
        this.sharedPrefsManager.remove(PreferenceKeys.KEY_RECOVERY_JOB_STATE, true);
    }

    public final BootStartRecord drainBootOutcome() {
        String string = this.sharedPrefsManager.getString(PreferenceKeys.KEY_BOOT_START_OUTCOME, null);
        if (string == null) {
            return null;
        }
        this.sharedPrefsManager.remove(PreferenceKeys.KEY_BOOT_START_OUTCOME, true);
        return BootStartRecord.INSTANCE.decode(string);
    }

    public final BootStartRecord drainJobOutcome() {
        String string = this.sharedPrefsManager.getString(PreferenceKeys.KEY_JOB_START_OUTCOME, null);
        if (string == null) {
            return null;
        }
        this.sharedPrefsManager.remove(PreferenceKeys.KEY_JOB_START_OUTCOME, true);
        return BootStartRecord.INSTANCE.decode(string);
    }

    public final BootStartRecord drainScreenUnlockOutcome() {
        String string = this.sharedPrefsManager.getString(PreferenceKeys.KEY_SCREEN_UNLOCK_START_OUTCOME, null);
        if (string == null) {
            return null;
        }
        this.sharedPrefsManager.remove(PreferenceKeys.KEY_SCREEN_UNLOCK_START_OUTCOME, true);
        return BootStartRecord.INSTANCE.decode(string);
    }

    public final Pair<String, Long> drainTaskRemoved() {
        List split$default;
        Long m15188g0;
        String string = this.sharedPrefsManager.getString(PreferenceKeys.KEY_TASK_REMOVED_BREADCRUMB, null);
        if (string != null) {
            this.sharedPrefsManager.remove(PreferenceKeys.KEY_TASK_REMOVED_BREADCRUMB, true);
            split$default = StringsKt__StringsKt.split$default(string, new String[]{"|"}, false, 2, 2, null);
            if (split$default.size() == 2 && (m15188g0 = StringsKt.m15188g0((String) split$default.get(1))) != null) {
                return new Pair<>(split$default.get(0), m15188g0);
            }
        }
        return null;
    }

    public final boolean isFlagSnapshotEnabled() {
        return this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_BOOT_START_A11Y_OFF_ELIGIBLE, false);
    }

    public final boolean isScreenUnlockRecoverySnapshotEnabled() {
        return this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_SCREEN_UNLOCK_RECOVERY_ENABLED, false);
    }

    public final BootStartRecord peekJobOutcome() {
        String string = this.sharedPrefsManager.getString(PreferenceKeys.KEY_JOB_START_OUTCOME, null);
        if (string != null) {
            return BootStartRecord.INSTANCE.decode(string);
        }
        return null;
    }

    public final void persistFlagSnapshot(boolean enabled) {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_BOOT_START_A11Y_OFF_ELIGIBLE, enabled, false, 4, null);
    }

    public final void persistGhostAlertStampMs(long nowMs) {
        SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_GHOST_ALERT_STAMP, nowMs, false, 4, null);
    }

    public final void persistRecoveryJobSnapshot(FlagSnapshot snapshot) {
        snapshot.getClass();
        SharedPrefsManager.putString$default(this.sharedPrefsManager, PreferenceKeys.KEY_RECOVERY_JOB_SNAPSHOT, snapshot.encode(), false, 4, null);
    }

    public final void persistRecoveryJobState(RecoveryJobState state) {
        state.getClass();
        this.sharedPrefsManager.putString(PreferenceKeys.KEY_RECOVERY_JOB_STATE, state.encode(), true);
    }

    public final void persistScreenUnlockRecoverySnapshot(boolean enabled) {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_SCREEN_UNLOCK_RECOVERY_ENABLED, enabled, false, 4, null);
    }

    public final long readGhostAlertStampMs() {
        return this.sharedPrefsManager.getLong(PreferenceKeys.KEY_GHOST_ALERT_STAMP, 0L);
    }

    public final FlagSnapshot readRecoveryJobSnapshot() {
        return FlagSnapshot.INSTANCE.decode(this.sharedPrefsManager.getString(PreferenceKeys.KEY_RECOVERY_JOB_SNAPSHOT, null));
    }

    public final RecoveryJobState readRecoveryJobState() {
        return RecoveryJobState.INSTANCE.decode(this.sharedPrefsManager.getString(PreferenceKeys.KEY_RECOVERY_JOB_STATE, null));
    }

    public final List<SelfKillRecord> readSelfKills(long nowMs) {
        List<SelfKillRecord> decodeAll = SelfKillRecord.INSTANCE.decodeAll(this.sharedPrefsManager.getString(PreferenceKeys.KEY_SELF_KILLED_PIDS, null));
        ArrayList arrayList = new ArrayList();
        for (Object obj : decodeAll) {
            if (nowMs - ((SelfKillRecord) obj).getRecordedAtMs() <= 604800000) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void recordBootOutcome(BootStartRecord record) {
        record.getClass();
        this.sharedPrefsManager.putString(PreferenceKeys.KEY_BOOT_START_OUTCOME, record.encode(), true);
    }

    public final void recordJobOutcome(BootStartRecord record) {
        record.getClass();
        this.sharedPrefsManager.putString(PreferenceKeys.KEY_JOB_START_OUTCOME, record.encode(), true);
    }

    public final void recordScreenUnlockOutcome(BootStartRecord record) {
        record.getClass();
        this.sharedPrefsManager.putString(PreferenceKeys.KEY_SCREEN_UNLOCK_START_OUTCOME, record.encode(), true);
    }

    public final void recordSelfKill(int pid, long nowMs) {
        List<SelfKillRecord> readSelfKills = readSelfKills(nowMs);
        ArrayList arrayList = new ArrayList();
        for (Object obj : readSelfKills) {
            if (((SelfKillRecord) obj).getPid() != pid) {
                arrayList.add(obj);
            }
        }
        this.sharedPrefsManager.putString(PreferenceKeys.KEY_SELF_KILLED_PIDS, SelfKillRecord.INSTANCE.encodeAll(CollectionsKt.m14780k0(8, CollectionsKt.m14771b0(arrayList, new SelfKillRecord(pid, nowMs)))), true);
    }

    public final void recordTaskRemoved(String manufacturer) {
        manufacturer.getClass();
        this.sharedPrefsManager.putString(PreferenceKeys.KEY_TASK_REMOVED_BREADCRUMB, manufacturer + "|" + System.currentTimeMillis(), true);
    }
}

// ===== FILE: com/wispr/data/boot/BootStartStore_Factory.java =====
package com.wispr.data.boot;

import com.wispr.data.preferences.SharedPrefsManager;
import p000.xw4;

/* loaded from: classes2.dex */
public final class BootStartStore_Factory implements xw4 {
    private final xw4 sharedPrefsManagerProvider;

    private BootStartStore_Factory(xw4 xw4Var) {
        this.sharedPrefsManagerProvider = xw4Var;
    }

    public static BootStartStore_Factory create(xw4 xw4Var) {
        return new BootStartStore_Factory(xw4Var);
    }

    public static BootStartStore newInstance(SharedPrefsManager sharedPrefsManager) {
        return new BootStartStore(sharedPrefsManager);
    }

    @Override // p000.yw4
    public BootStartStore get() {
        return newInstance((SharedPrefsManager) this.sharedPrefsManagerProvider.get());
    }
}

// ===== FILE: com/wispr/data/boot/BootStartTrigger.java =====
package com.wispr.data.boot;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/boot/BootStartTrigger;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "BOOT_COMPLETED", "PACKAGE_REPLACED", "SCREEN_UNLOCK", "JOB", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BootStartTrigger {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ BootStartTrigger[] $VALUES;
    private final String wire;
    public static final BootStartTrigger BOOT_COMPLETED = new BootStartTrigger("BOOT_COMPLETED", 0, "boot_completed");
    public static final BootStartTrigger PACKAGE_REPLACED = new BootStartTrigger("PACKAGE_REPLACED", 1, "package_replaced");
    public static final BootStartTrigger SCREEN_UNLOCK = new BootStartTrigger("SCREEN_UNLOCK", 2, "screen_unlock");
    public static final BootStartTrigger JOB = new BootStartTrigger("JOB", 3, "job");

    private static final /* synthetic */ BootStartTrigger[] $values() {
        return new BootStartTrigger[]{BOOT_COMPLETED, PACKAGE_REPLACED, SCREEN_UNLOCK, JOB};
    }

    static {
        BootStartTrigger[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private BootStartTrigger(String str, int i, String str2) {
        this.wire = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static BootStartTrigger valueOf(String str) {
        return (BootStartTrigger) Enum.valueOf(BootStartTrigger.class, str);
    }

    public static BootStartTrigger[] values() {
        return (BootStartTrigger[]) $VALUES.clone();
    }

    public final String getWire() {
        return this.wire;
    }
}

// ===== FILE: com/wispr/data/boot/FlagSnapshot.java =====
package com.wispr.data.boot;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p000.db0;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/data/boot/FlagSnapshot;", "", "variant", "", "signedIn", "", "payloadJson", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getVariant", "()Ljava/lang/String;", "getSignedIn", "()Z", "getPayloadJson", "encode", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class FlagSnapshot {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DELIMITER = "|";
    private static final int FIELD_COUNT = 4;
    private static final int SCHEMA_VERSION = 1;
    private final String payloadJson;
    private final boolean signedIn;
    private final String variant;

    public FlagSnapshot(String str, boolean z, String str2) {
        str.getClass();
        this.variant = str;
        this.signedIn = z;
        this.payloadJson = str2;
    }

    public static /* synthetic */ FlagSnapshot copy$default(FlagSnapshot flagSnapshot, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = flagSnapshot.variant;
        }
        if ((i & 2) != 0) {
            z = flagSnapshot.signedIn;
        }
        if ((i & 4) != 0) {
            str2 = flagSnapshot.payloadJson;
        }
        return flagSnapshot.copy(str, z, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getSignedIn() {
        return this.signedIn;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPayloadJson() {
        return this.payloadJson;
    }

    public final FlagSnapshot copy(String variant, boolean signedIn, String payloadJson) {
        variant.getClass();
        return new FlagSnapshot(variant, signedIn, payloadJson);
    }

    public final String encode() {
        String str = this.variant;
        String valueOf = String.valueOf(this.signedIn);
        String str2 = this.payloadJson;
        if (str2 == null) {
            str2 = "";
        }
        return CollectionsKt.m14762S(C3246b.m14801j("1", str, valueOf, str2), DELIMITER, null, null, null, 62);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlagSnapshot)) {
            return false;
        }
        FlagSnapshot flagSnapshot = (FlagSnapshot) other;
        return Intrinsics.m14858c(this.variant, flagSnapshot.variant) && this.signedIn == flagSnapshot.signedIn && Intrinsics.m14858c(this.payloadJson, flagSnapshot.payloadJson);
    }

    public final String getPayloadJson() {
        return this.payloadJson;
    }

    public final boolean getSignedIn() {
        return this.signedIn;
    }

    public final String getVariant() {
        return this.variant;
    }

    public int hashCode() {
        int m20973e = xp5.m20973e(this.variant.hashCode() * 31, 31, this.signedIn);
        String str = this.payloadJson;
        return m20973e + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.variant;
        boolean z = this.signedIn;
        String str2 = this.payloadJson;
        StringBuilder sb = new StringBuilder("FlagSnapshot(variant=");
        sb.append(str);
        sb.append(", signedIn=");
        sb.append(z);
        sb.append(", payloadJson=");
        return db0.m9165o(sb, str2, ")");
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/boot/FlagSnapshot$Companion;", "", "<init>", "()V", "SCHEMA_VERSION", "", "DELIMITER", "", "FIELD_COUNT", "decode", "Lcom/wispr/data/boot/FlagSnapshot;", "raw", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x0003, code lost:
        
            r6 = kotlin.text.StringsKt__StringsKt.split$default(r6, new java.lang.String[]{com.wispr.data.boot.FlagSnapshot.DELIMITER}, false, 4, 2, null);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final FlagSnapshot decode(String raw) {
            List split$default;
            Integer intOrNull;
            Boolean m15187f0;
            if (raw == null || split$default == null || split$default.size() != 4 || (intOrNull = StringsKt.toIntOrNull((String) split$default.get(0))) == null || intOrNull.intValue() != 1 || ((CharSequence) split$default.get(1)).length() == 0 || StringsKt.m15161F((CharSequence) split$default.get(1), FlagSnapshot.DELIMITER, false) || (m15187f0 = StringsKt.m15187f0((String) split$default.get(2))) == null) {
                return null;
            }
            boolean booleanValue = m15187f0.booleanValue();
            String str = (String) split$default.get(1);
            CharSequence charSequence = (CharSequence) split$default.get(3);
            return new FlagSnapshot(str, booleanValue, (String) (charSequence.length() != 0 ? charSequence : null));
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/boot/RecoveryJobPolicy.java =====
package com.wispr.data.boot;

import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.data.experiment.RecoveryJobArm;
import com.wispr.data.experiment.RecoveryJobConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.sx2;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\tJ>\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006!"}, m14736d2 = {"Lcom/wispr/data/boot/RecoveryJobPolicy;", "", "<init>", "()V", "shouldSchedule", "", AuthSignalTelemetry.C1705a.ARM, "Lcom/wispr/data/experiment/RecoveryJobArm;", "config", "Lcom/wispr/data/experiment/RecoveryJobConfig;", "signedIn", "bubbleEligible", "batteryExempt", "evaluateRun", "Lcom/wispr/data/boot/RecoveryJobRunDecision;", "input", "Lcom/wispr/data/boot/RecoveryJobPolicy$RunInput;", "nextDelayMs", "", "state", "Lcom/wispr/data/boot/RecoveryJobState;", "afterRun", "decision", "wasNoop", "threw", "nowMs", "dayKey", "", "MAX_THREW_STREAK", "", "MINUTE_MS", "HOUR_MS", "RunInput", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class RecoveryJobPolicy {
    private static final long HOUR_MS = 3600000;
    public static final RecoveryJobPolicy INSTANCE = new RecoveryJobPolicy();
    public static final int MAX_THREW_STREAK = 3;
    private static final long MINUTE_MS = 60000;

    @Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003J\t\u00101\u001a\u00020\rHÆ\u0003J\t\u00102\u001a\u00020\rHÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\u0081\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\rHÆ\u0001J\u0014\u00105\u001a\u00020\r2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00107\u001a\u000208HÖ\u0081\u0004J\n\u00109\u001a\u00020\u000bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0011\u0010\u0013\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!¨\u0006:"}, m14736d2 = {"Lcom/wispr/data/boot/RecoveryJobPolicy$RunInput;", "", AuthSignalTelemetry.C1705a.ARM, "Lcom/wispr/data/experiment/RecoveryJobArm;", "config", "Lcom/wispr/data/experiment/RecoveryJobConfig;", "state", "Lcom/wispr/data/boot/RecoveryJobState;", "nowMs", "", "dayKey", "", "signedIn", "", "bubbleEligible", "batteryExempt", "screenOn", "powerSave", "serviceRunning", "healthy", "<init>", "(Lcom/wispr/data/experiment/RecoveryJobArm;Lcom/wispr/data/experiment/RecoveryJobConfig;Lcom/wispr/data/boot/RecoveryJobState;JLjava/lang/String;ZZZZZZZ)V", "getArm", "()Lcom/wispr/data/experiment/RecoveryJobArm;", "getConfig", "()Lcom/wispr/data/experiment/RecoveryJobConfig;", "getState", "()Lcom/wispr/data/boot/RecoveryJobState;", "getNowMs", "()J", "getDayKey", "()Ljava/lang/String;", "getSignedIn", "()Z", "getBubbleEligible", "getBatteryExempt", "getScreenOn", "getPowerSave", "getServiceRunning", "getHealthy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class RunInput {
        private final RecoveryJobArm arm;
        private final boolean batteryExempt;
        private final boolean bubbleEligible;
        private final RecoveryJobConfig config;
        private final String dayKey;
        private final boolean healthy;
        private final long nowMs;
        private final boolean powerSave;
        private final boolean screenOn;
        private final boolean serviceRunning;
        private final boolean signedIn;
        private final RecoveryJobState state;

        public RunInput(RecoveryJobArm recoveryJobArm, RecoveryJobConfig recoveryJobConfig, RecoveryJobState recoveryJobState, long j, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
            recoveryJobArm.getClass();
            recoveryJobConfig.getClass();
            recoveryJobState.getClass();
            str.getClass();
            this.arm = recoveryJobArm;
            this.config = recoveryJobConfig;
            this.state = recoveryJobState;
            this.nowMs = j;
            this.dayKey = str;
            this.signedIn = z;
            this.bubbleEligible = z2;
            this.batteryExempt = z3;
            this.screenOn = z4;
            this.powerSave = z5;
            this.serviceRunning = z6;
            this.healthy = z7;
        }

        public static /* synthetic */ RunInput copy$default(RunInput runInput, RecoveryJobArm recoveryJobArm, RecoveryJobConfig recoveryJobConfig, RecoveryJobState recoveryJobState, long j, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, Object obj) {
            if ((i & 1) != 0) {
                recoveryJobArm = runInput.arm;
            }
            return runInput.copy(recoveryJobArm, (i & 2) != 0 ? runInput.config : recoveryJobConfig, (i & 4) != 0 ? runInput.state : recoveryJobState, (i & 8) != 0 ? runInput.nowMs : j, (i & 16) != 0 ? runInput.dayKey : str, (i & 32) != 0 ? runInput.signedIn : z, (i & 64) != 0 ? runInput.bubbleEligible : z2, (i & 128) != 0 ? runInput.batteryExempt : z3, (i & y13.f42929j) != 0 ? runInput.screenOn : z4, (i & 512) != 0 ? runInput.powerSave : z5, (i & 1024) != 0 ? runInput.serviceRunning : z6, (i & 2048) != 0 ? runInput.healthy : z7);
        }

        /* renamed from: component1, reason: from getter */
        public final RecoveryJobArm getArm() {
            return this.arm;
        }

        /* renamed from: component10, reason: from getter */
        public final boolean getPowerSave() {
            return this.powerSave;
        }

        /* renamed from: component11, reason: from getter */
        public final boolean getServiceRunning() {
            return this.serviceRunning;
        }

        /* renamed from: component12, reason: from getter */
        public final boolean getHealthy() {
            return this.healthy;
        }

        /* renamed from: component2, reason: from getter */
        public final RecoveryJobConfig getConfig() {
            return this.config;
        }

        /* renamed from: component3, reason: from getter */
        public final RecoveryJobState getState() {
            return this.state;
        }

        /* renamed from: component4, reason: from getter */
        public final long getNowMs() {
            return this.nowMs;
        }

        /* renamed from: component5, reason: from getter */
        public final String getDayKey() {
            return this.dayKey;
        }

        /* renamed from: component6, reason: from getter */
        public final boolean getSignedIn() {
            return this.signedIn;
        }

        /* renamed from: component7, reason: from getter */
        public final boolean getBubbleEligible() {
            return this.bubbleEligible;
        }

        /* renamed from: component8, reason: from getter */
        public final boolean getBatteryExempt() {
            return this.batteryExempt;
        }

        /* renamed from: component9, reason: from getter */
        public final boolean getScreenOn() {
            return this.screenOn;
        }

        public final RunInput copy(RecoveryJobArm arm, RecoveryJobConfig config, RecoveryJobState state, long nowMs, String dayKey, boolean signedIn, boolean bubbleEligible, boolean batteryExempt, boolean screenOn, boolean powerSave, boolean serviceRunning, boolean healthy) {
            arm.getClass();
            config.getClass();
            state.getClass();
            dayKey.getClass();
            return new RunInput(arm, config, state, nowMs, dayKey, signedIn, bubbleEligible, batteryExempt, screenOn, powerSave, serviceRunning, healthy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RunInput)) {
                return false;
            }
            RunInput runInput = (RunInput) other;
            return this.arm == runInput.arm && Intrinsics.m14858c(this.config, runInput.config) && Intrinsics.m14858c(this.state, runInput.state) && this.nowMs == runInput.nowMs && Intrinsics.m14858c(this.dayKey, runInput.dayKey) && this.signedIn == runInput.signedIn && this.bubbleEligible == runInput.bubbleEligible && this.batteryExempt == runInput.batteryExempt && this.screenOn == runInput.screenOn && this.powerSave == runInput.powerSave && this.serviceRunning == runInput.serviceRunning && this.healthy == runInput.healthy;
        }

        public final RecoveryJobArm getArm() {
            return this.arm;
        }

        public final boolean getBatteryExempt() {
            return this.batteryExempt;
        }

        public final boolean getBubbleEligible() {
            return this.bubbleEligible;
        }

        public final RecoveryJobConfig getConfig() {
            return this.config;
        }

        public final String getDayKey() {
            return this.dayKey;
        }

        public final boolean getHealthy() {
            return this.healthy;
        }

        public final long getNowMs() {
            return this.nowMs;
        }

        public final boolean getPowerSave() {
            return this.powerSave;
        }

        public final boolean getScreenOn() {
            return this.screenOn;
        }

        public final boolean getServiceRunning() {
            return this.serviceRunning;
        }

        public final boolean getSignedIn() {
            return this.signedIn;
        }

        public final RecoveryJobState getState() {
            return this.state;
        }

        public int hashCode() {
            return Boolean.hashCode(this.healthy) + xp5.m20973e(xp5.m20973e(xp5.m20973e(xp5.m20973e(xp5.m20973e(xp5.m20973e(xp5.m20974f(sx2.m19170b((this.state.hashCode() + ((this.config.hashCode() + (this.arm.hashCode() * 31)) * 31)) * 31, 31, this.nowMs), this.dayKey, 31), 31, this.signedIn), 31, this.bubbleEligible), 31, this.batteryExempt), 31, this.screenOn), 31, this.powerSave), 31, this.serviceRunning);
        }

        public String toString() {
            return "RunInput(arm=" + this.arm + ", config=" + this.config + ", state=" + this.state + ", nowMs=" + this.nowMs + ", dayKey=" + this.dayKey + ", signedIn=" + this.signedIn + ", bubbleEligible=" + this.bubbleEligible + ", batteryExempt=" + this.batteryExempt + ", screenOn=" + this.screenOn + ", powerSave=" + this.powerSave + ", serviceRunning=" + this.serviceRunning + ", healthy=" + this.healthy + ")";
        }
    }

    private RecoveryJobPolicy() {
    }

    public final RecoveryJobState afterRun(RecoveryJobState state, RecoveryJobRunDecision decision, boolean wasNoop, boolean threw, RecoveryJobConfig config, long nowMs, String dayKey) {
        state.getClass();
        decision.getClass();
        config.getClass();
        dayKey.getClass();
        RecoveryJobState copy$default = RecoveryJobState.copy$default(state, dayKey, (Intrinsics.m14858c(state.getDayKey(), dayKey) ? state.getRunsToday() : 0) + 1, wasNoop ? state.getNoopStreak() + 1 : 0, threw ? state.getThrewStreak() + 1 : 0, 0L, state.getEpisodeStartMs() == 0 ? nowMs : state.getEpisodeStartMs(), 0L, 80, null);
        return decision.getCancels() ? RecoveryJobState.copy$default(copy$default, null, 0, 0, 0, 0L, 0L, 0L, 63, null) : RecoveryJobState.copy$default(copy$default, null, 0, 0, 0, 0L, 0L, nextDelayMs(copy$default, config), 63, null);
    }

    public final RecoveryJobRunDecision evaluateRun(RunInput input) {
        input.getClass();
        return !input.getArm().getSchedules() ? RecoveryJobRunDecision.CANCEL_FLAG_OFF : !input.getSignedIn() ? RecoveryJobRunDecision.CANCEL_SIGNED_OUT : !input.getBubbleEligible() ? RecoveryJobRunDecision.CANCEL_NOT_ELIGIBLE : (!input.getConfig().getRequireBatteryExempt() || input.getBatteryExempt()) ? (input.getState().getEpisodeStartMs() <= 0 || input.getNowMs() - input.getState().getEpisodeStartMs() <= input.getConfig().getMaxEpisodeHours() * 3600000) ? (!input.getServiceRunning() || !input.getHealthy() || input.getState().getHealthySinceMs() <= 0 || input.getNowMs() - input.getState().getHealthySinceMs() < input.getConfig().getCancelAfterHealthyMin() * 60000) ? (Intrinsics.m14858c(input.getState().getDayKey(), input.getDayKey()) ? input.getState().getRunsToday() : 0) >= input.getConfig().getMaxRunsPerDay() ? RecoveryJobRunDecision.CANCEL_DAILY_CAP : input.getState().getThrewStreak() >= 3 ? RecoveryJobRunDecision.CANCEL_THREW : (input.getScreenOn() || input.getConfig().getRunWhenScreenOff()) ? (input.getPowerSave() && input.getConfig().getSkipPowerSave()) ? RecoveryJobRunDecision.SKIP_POWER_SAVE : !input.getArm().getStarts() ? RecoveryJobRunDecision.OBSERVE : RecoveryJobRunDecision.RECOVER : RecoveryJobRunDecision.SKIP_SCREEN_OFF : RecoveryJobRunDecision.CANCEL_HEALTHY : RecoveryJobRunDecision.CANCEL_EPISODE_EXPIRED : RecoveryJobRunDecision.CANCEL_NO_EXEMPTION;
    }

    public final long nextDelayMs(RecoveryJobState state, RecoveryJobConfig config) {
        state.getClass();
        config.getClass();
        long periodMin = config.getPeriodMin() * 60000;
        long maxPeriodMin = config.getMaxPeriodMin() * 60000;
        if (state.getNoopStreak() < config.getNoopRunsBeforeBackoff()) {
            return periodMin;
        }
        int noopStreak = (state.getNoopStreak() - config.getNoopRunsBeforeBackoff()) + 1;
        for (int i = 0; i < noopStreak; i++) {
            periodMin *= 2;
            if (periodMin > maxPeriodMin) {
                periodMin = maxPeriodMin;
            }
        }
        return periodMin > maxPeriodMin ? maxPeriodMin : periodMin;
    }

    public final boolean shouldSchedule(RecoveryJobArm arm, RecoveryJobConfig config, boolean signedIn, boolean bubbleEligible, boolean batteryExempt) {
        arm.getClass();
        config.getClass();
        if (arm.getSchedules() && signedIn && bubbleEligible) {
            return batteryExempt || !config.getRequireBatteryExempt();
        }
        return false;
    }
}

// ===== FILE: com/wispr/data/boot/RecoveryJobRunDecision.java =====
package com.wispr.data.boot;

import com.wispr.auth.AuthSignalTelemetry;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/data/boot/RecoveryJobRunDecision;", "", AuthSignalTelemetry.C1705a.f11505c, "Lcom/wispr/data/boot/BootStartOutcome;", "cancels", "", "<init>", "(Ljava/lang/String;ILcom/wispr/data/boot/BootStartOutcome;Z)V", "getOutcome", "()Lcom/wispr/data/boot/BootStartOutcome;", "getCancels", "()Z", "CANCEL_FLAG_OFF", "CANCEL_SIGNED_OUT", "CANCEL_NOT_ELIGIBLE", "CANCEL_NO_EXEMPTION", "CANCEL_EPISODE_EXPIRED", "CANCEL_HEALTHY", "CANCEL_DAILY_CAP", "CANCEL_THREW", "SKIP_SCREEN_OFF", "SKIP_POWER_SAVE", "OBSERVE", "RECOVER", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class RecoveryJobRunDecision {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ RecoveryJobRunDecision[] $VALUES;
    private final boolean cancels;
    private final BootStartOutcome outcome;
    public static final RecoveryJobRunDecision CANCEL_FLAG_OFF = new RecoveryJobRunDecision("CANCEL_FLAG_OFF", 0, null, true);
    public static final RecoveryJobRunDecision CANCEL_SIGNED_OUT = new RecoveryJobRunDecision("CANCEL_SIGNED_OUT", 1, null, true);
    public static final RecoveryJobRunDecision CANCEL_NOT_ELIGIBLE = new RecoveryJobRunDecision("CANCEL_NOT_ELIGIBLE", 2, null, true);
    public static final RecoveryJobRunDecision CANCEL_NO_EXEMPTION = new RecoveryJobRunDecision("CANCEL_NO_EXEMPTION", 3, BootStartOutcome.SKIPPED_NO_EXEMPTION, true);
    public static final RecoveryJobRunDecision CANCEL_EPISODE_EXPIRED = new RecoveryJobRunDecision("CANCEL_EPISODE_EXPIRED", 4, null, true);
    public static final RecoveryJobRunDecision CANCEL_HEALTHY = new RecoveryJobRunDecision("CANCEL_HEALTHY", 5, null, true);
    public static final RecoveryJobRunDecision CANCEL_DAILY_CAP = new RecoveryJobRunDecision("CANCEL_DAILY_CAP", 6, null, true);
    public static final RecoveryJobRunDecision CANCEL_THREW = new RecoveryJobRunDecision("CANCEL_THREW", 7, null, true);
    public static final RecoveryJobRunDecision SKIP_SCREEN_OFF = new RecoveryJobRunDecision("SKIP_SCREEN_OFF", 8, null, false);
    public static final RecoveryJobRunDecision SKIP_POWER_SAVE = new RecoveryJobRunDecision("SKIP_POWER_SAVE", 9, null, false);
    public static final RecoveryJobRunDecision OBSERVE = new RecoveryJobRunDecision("OBSERVE", 10, BootStartOutcome.OBSERVED, false);
    public static final RecoveryJobRunDecision RECOVER = new RecoveryJobRunDecision("RECOVER", 11, BootStartOutcome.STARTED, false);

    private static final /* synthetic */ RecoveryJobRunDecision[] $values() {
        return new RecoveryJobRunDecision[]{CANCEL_FLAG_OFF, CANCEL_SIGNED_OUT, CANCEL_NOT_ELIGIBLE, CANCEL_NO_EXEMPTION, CANCEL_EPISODE_EXPIRED, CANCEL_HEALTHY, CANCEL_DAILY_CAP, CANCEL_THREW, SKIP_SCREEN_OFF, SKIP_POWER_SAVE, OBSERVE, RECOVER};
    }

    static {
        RecoveryJobRunDecision[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private RecoveryJobRunDecision(String str, int i, BootStartOutcome bootStartOutcome, boolean z) {
        this.outcome = bootStartOutcome;
        this.cancels = z;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static RecoveryJobRunDecision valueOf(String str) {
        return (RecoveryJobRunDecision) Enum.valueOf(RecoveryJobRunDecision.class, str);
    }

    public static RecoveryJobRunDecision[] values() {
        return (RecoveryJobRunDecision[]) $VALUES.clone();
    }

    public final boolean getCancels() {
        return this.cancels;
    }

    public final BootStartOutcome getOutcome() {
        return this.outcome;
    }
}

// ===== FILE: com/wispr/data/boot/RecoveryJobState.java =====
package com.wispr.data.boot;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import p000.AbstractC2387g;
import p000.db0;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0018\u001a\u00020\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015¨\u0006'"}, m14736d2 = {"Lcom/wispr/data/boot/RecoveryJobState;", "", "dayKey", "", "runsToday", "", "noopStreak", "threwStreak", "healthySinceMs", "", "episodeStartMs", "currentDelayMs", "<init>", "(Ljava/lang/String;IIIJJJ)V", "getDayKey", "()Ljava/lang/String;", "getRunsToday", "()I", "getNoopStreak", "getThrewStreak", "getHealthySinceMs", "()J", "getEpisodeStartMs", "getCurrentDelayMs", "encode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class RecoveryJobState {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DELIMITER = "|";
    private static final int FIELD_COUNT = 8;
    private static final int SCHEMA_VERSION = 1;
    private final long currentDelayMs;
    private final String dayKey;
    private final long episodeStartMs;
    private final long healthySinceMs;
    private final int noopStreak;
    private final int runsToday;
    private final int threwStreak;

    public /* synthetic */ RecoveryJobState(String str, int i, int i2, int i3, long j, long j2, long j3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? 0L : j, (i4 & 32) != 0 ? 0L : j2, (i4 & 64) != 0 ? 0L : j3);
    }

    public static /* synthetic */ RecoveryJobState copy$default(RecoveryJobState recoveryJobState, String str, int i, int i2, int i3, long j, long j2, long j3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = recoveryJobState.dayKey;
        }
        if ((i4 & 2) != 0) {
            i = recoveryJobState.runsToday;
        }
        if ((i4 & 4) != 0) {
            i2 = recoveryJobState.noopStreak;
        }
        if ((i4 & 8) != 0) {
            i3 = recoveryJobState.threwStreak;
        }
        if ((i4 & 16) != 0) {
            j = recoveryJobState.healthySinceMs;
        }
        if ((i4 & 32) != 0) {
            j2 = recoveryJobState.episodeStartMs;
        }
        if ((i4 & 64) != 0) {
            j3 = recoveryJobState.currentDelayMs;
        }
        long j4 = j3;
        long j5 = j2;
        long j6 = j;
        return recoveryJobState.copy(str, i, i2, i3, j6, j5, j4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDayKey() {
        return this.dayKey;
    }

    /* renamed from: component2, reason: from getter */
    public final int getRunsToday() {
        return this.runsToday;
    }

    /* renamed from: component3, reason: from getter */
    public final int getNoopStreak() {
        return this.noopStreak;
    }

    /* renamed from: component4, reason: from getter */
    public final int getThrewStreak() {
        return this.threwStreak;
    }

    /* renamed from: component5, reason: from getter */
    public final long getHealthySinceMs() {
        return this.healthySinceMs;
    }

    /* renamed from: component6, reason: from getter */
    public final long getEpisodeStartMs() {
        return this.episodeStartMs;
    }

    /* renamed from: component7, reason: from getter */
    public final long getCurrentDelayMs() {
        return this.currentDelayMs;
    }

    public final RecoveryJobState copy(String dayKey, int runsToday, int noopStreak, int threwStreak, long healthySinceMs, long episodeStartMs, long currentDelayMs) {
        dayKey.getClass();
        return new RecoveryJobState(dayKey, runsToday, noopStreak, threwStreak, healthySinceMs, episodeStartMs, currentDelayMs);
    }

    public final String encode() {
        return CollectionsKt.m14762S(C3246b.m14801j("1", this.dayKey, String.valueOf(this.runsToday), String.valueOf(this.noopStreak), String.valueOf(this.threwStreak), String.valueOf(this.healthySinceMs), String.valueOf(this.episodeStartMs), String.valueOf(this.currentDelayMs)), DELIMITER, null, null, null, 62);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecoveryJobState)) {
            return false;
        }
        RecoveryJobState recoveryJobState = (RecoveryJobState) other;
        return Intrinsics.m14858c(this.dayKey, recoveryJobState.dayKey) && this.runsToday == recoveryJobState.runsToday && this.noopStreak == recoveryJobState.noopStreak && this.threwStreak == recoveryJobState.threwStreak && this.healthySinceMs == recoveryJobState.healthySinceMs && this.episodeStartMs == recoveryJobState.episodeStartMs && this.currentDelayMs == recoveryJobState.currentDelayMs;
    }

    public final long getCurrentDelayMs() {
        return this.currentDelayMs;
    }

    public final String getDayKey() {
        return this.dayKey;
    }

    public final long getEpisodeStartMs() {
        return this.episodeStartMs;
    }

    public final long getHealthySinceMs() {
        return this.healthySinceMs;
    }

    public final int getNoopStreak() {
        return this.noopStreak;
    }

    public final int getRunsToday() {
        return this.runsToday;
    }

    public final int getThrewStreak() {
        return this.threwStreak;
    }

    public int hashCode() {
        return Long.hashCode(this.currentDelayMs) + sx2.m19170b(sx2.m19170b(sx2.m19169a(this.threwStreak, sx2.m19169a(this.noopStreak, sx2.m19169a(this.runsToday, this.dayKey.hashCode() * 31, 31), 31), 31), 31, this.healthySinceMs), 31, this.episodeStartMs);
    }

    public String toString() {
        String str = this.dayKey;
        int i = this.runsToday;
        int i2 = this.noopStreak;
        int i3 = this.threwStreak;
        long j = this.healthySinceMs;
        long j2 = this.episodeStartMs;
        long j3 = this.currentDelayMs;
        StringBuilder m19190v = sx2.m19190v(i, "RecoveryJobState(dayKey=", str, ", runsToday=", ", noopStreak=");
        db0.m9176z(m19190v, i2, ", threwStreak=", i3, ", healthySinceMs=");
        m19190v.append(j);
        AbstractC2387g.m11477C(m19190v, ", episodeStartMs=", j2, ", currentDelayMs=");
        return sx2.m19180l(j3, ")", m19190v);
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/boot/RecoveryJobState$Companion;", "", "<init>", "()V", "SCHEMA_VERSION", "", "DELIMITER", "", "FIELD_COUNT", "decode", "Lcom/wispr/data/boot/RecoveryJobState;", "raw", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RecoveryJobState decode(String raw) {
            List split$default;
            Integer intOrNull;
            if (raw != null) {
                split$default = StringsKt__StringsKt.split$default(raw, new String[]{RecoveryJobState.DELIMITER}, false, 0, 6, null);
                if (split$default != null) {
                    if (split$default.size() != 8 || (intOrNull = StringsKt.toIntOrNull((String) split$default.get(0))) == null || intOrNull.intValue() != 1) {
                        return new RecoveryJobState(null, 0, 0, 0, 0L, 0L, 0L, 127, null);
                    }
                    String str = (String) split$default.get(1);
                    Integer intOrNull2 = StringsKt.toIntOrNull((String) split$default.get(2));
                    int intValue = intOrNull2 != null ? intOrNull2.intValue() : 0;
                    Integer intOrNull3 = StringsKt.toIntOrNull((String) split$default.get(3));
                    int intValue2 = intOrNull3 != null ? intOrNull3.intValue() : 0;
                    Integer intOrNull4 = StringsKt.toIntOrNull((String) split$default.get(4));
                    int intValue3 = intOrNull4 != null ? intOrNull4.intValue() : 0;
                    Long m15188g0 = StringsKt.m15188g0((String) split$default.get(5));
                    long longValue = m15188g0 != null ? m15188g0.longValue() : 0L;
                    Long m15188g02 = StringsKt.m15188g0((String) split$default.get(6));
                    long longValue2 = m15188g02 != null ? m15188g02.longValue() : 0L;
                    Long m15188g03 = StringsKt.m15188g0((String) split$default.get(7));
                    return new RecoveryJobState(str, intValue, intValue2, intValue3, longValue, longValue2, m15188g03 != null ? m15188g03.longValue() : 0L);
                }
            }
            return new RecoveryJobState(null, 0, 0, 0, 0L, 0L, 0L, 127, null);
        }

        private Companion() {
        }
    }

    public RecoveryJobState(String str, int i, int i2, int i3, long j, long j2, long j3) {
        str.getClass();
        this.dayKey = str;
        this.runsToday = i;
        this.noopStreak = i2;
        this.threwStreak = i3;
        this.healthySinceMs = j;
        this.episodeStartMs = j2;
        this.currentDelayMs = j3;
    }

    public RecoveryJobState() {
        this(null, 0, 0, 0, 0L, 0L, 0L, 127, null);
    }
}

// ===== FILE: com/wispr/data/boot/SelfKillRecord.java =====
package com.wispr.data.boot;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import p000.lf5;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/data/boot/SelfKillRecord;", "", "pid", "", "recordedAtMs", "", "<init>", "(IJ)V", "getPid", "()I", "getRecordedAtMs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class SelfKillRecord {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ENTRY_DELIMITER = ",";
    private static final String FIELD_DELIMITER = ":";
    public static final long MAX_AGE_MS = 604800000;
    public static final int MAX_ENTRIES = 8;
    private final int pid;
    private final long recordedAtMs;

    public SelfKillRecord(int i, long j) {
        this.pid = i;
        this.recordedAtMs = j;
    }

    public static /* synthetic */ SelfKillRecord copy$default(SelfKillRecord selfKillRecord, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = selfKillRecord.pid;
        }
        if ((i2 & 2) != 0) {
            j = selfKillRecord.recordedAtMs;
        }
        return selfKillRecord.copy(i, j);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPid() {
        return this.pid;
    }

    /* renamed from: component2, reason: from getter */
    public final long getRecordedAtMs() {
        return this.recordedAtMs;
    }

    public final SelfKillRecord copy(int pid, long recordedAtMs) {
        return new SelfKillRecord(pid, recordedAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfKillRecord)) {
            return false;
        }
        SelfKillRecord selfKillRecord = (SelfKillRecord) other;
        return this.pid == selfKillRecord.pid && this.recordedAtMs == selfKillRecord.recordedAtMs;
    }

    public final int getPid() {
        return this.pid;
    }

    public final long getRecordedAtMs() {
        return this.recordedAtMs;
    }

    public int hashCode() {
        return Long.hashCode(this.recordedAtMs) + (Integer.hashCode(this.pid) * 31);
    }

    public String toString() {
        return "SelfKillRecord(pid=" + this.pid + ", recordedAtMs=" + this.recordedAtMs + ")";
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u000b\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/data/boot/SelfKillRecord$Companion;", "", "<init>", "()V", "MAX_ENTRIES", "", "MAX_AGE_MS", "", "ENTRY_DELIMITER", "", "FIELD_DELIMITER", "encodeAll", "records", "", "Lcom/wispr/data/boot/SelfKillRecord;", "decodeAll", "raw", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence encodeAll$lambda$0(SelfKillRecord selfKillRecord) {
            selfKillRecord.getClass();
            return selfKillRecord.getPid() + ":" + selfKillRecord.getRecordedAtMs();
        }

        public final List<SelfKillRecord> decodeAll(String raw) {
            List split$default;
            List split$default2;
            Integer intOrNull;
            if (raw == null || raw.length() == 0) {
                return EmptyList.f27311d;
            }
            split$default = StringsKt__StringsKt.split$default(raw, new String[]{SelfKillRecord.ENTRY_DELIMITER}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList();
            Iterator it = split$default.iterator();
            while (it.hasNext()) {
                split$default2 = StringsKt__StringsKt.split$default((String) it.next(), new String[]{":"}, false, 0, 6, null);
                SelfKillRecord selfKillRecord = null;
                if (split$default2.size() == 2 && (intOrNull = StringsKt.toIntOrNull((String) split$default2.get(0))) != null) {
                    int intValue = intOrNull.intValue();
                    Long m15188g0 = StringsKt.m15188g0((String) split$default2.get(1));
                    if (m15188g0 != null) {
                        long longValue = m15188g0.longValue();
                        if (intValue > 0 && longValue >= 0) {
                            selfKillRecord = new SelfKillRecord(intValue, longValue);
                        }
                    }
                }
                if (selfKillRecord != null) {
                    arrayList.add(selfKillRecord);
                }
            }
            return arrayList;
        }

        public final String encodeAll(List<SelfKillRecord> records) {
            records.getClass();
            return CollectionsKt.m14762S(records, SelfKillRecord.ENTRY_DELIMITER, null, null, new lf5(4), 30);
        }

        private Companion() {
        }
    }
}
