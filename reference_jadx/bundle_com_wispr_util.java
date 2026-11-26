
// ===== FILE: com/wispr/util/AuthStorageTelemetry.java =====
package com.wispr.util;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.linkedin.LinkedInConnectManager;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import java.security.UnrecoverableKeyException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.AEADBadTagException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.C3248c;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.functions.Function0;
import p000.qm1;
import p000.u55;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005 !\"#$B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00062\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bJ8\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t0\u0019J\b\u0010\u001a\u001a\u00020\tH\u0002J\u000e\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dJ\r\u0010\u001e\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u001fR\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, m14736d2 = {"Lcom/wispr/util/AuthStorageTelemetry;", "", "<init>", "()V", "sink", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wispr/util/AuthStorageTelemetry$Sink;", "killSwitch", "Lkotlin/Function0;", "", "gate", "Lcom/wispr/util/AuthStorageTelemetry$Gate;", "kotlin.jvm.PlatformType", "preSinkDrops", "Ljava/util/concurrent/atomic/AtomicInteger;", "configure", "", "isEnabled", "emit", "event", "Lcom/wispr/util/AuthStorageTelemetry$Event;", AuthSignalTelemetry.C1705a.OUTCOME, "", "reason", "flags", "", "enabled", "classifyFailure", "e", "", "resetForTesting", "resetForTesting$Flow_App_shared", "Event", "Outcome", "Flag", "Sink", "Gate", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthStorageTelemetry {
    public static final AuthStorageTelemetry INSTANCE = new AuthStorageTelemetry();
    private static final AtomicReference<Sink> sink = new AtomicReference<>(null);
    private static final AtomicReference<Function0<Boolean>> killSwitch = new AtomicReference<>(null);
    private static final AtomicReference<Gate> gate = new AtomicReference<>(Gate.UNRESOLVED);
    private static final AtomicInteger preSinkDrops = new AtomicInteger(0);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m14736d2 = {"Lcom/wispr/util/AuthStorageTelemetry$Event;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "MIGRATION", "SESSION_RESTORE", "SESSION_WRITE", "SESSION_DELETE", "CIPHER", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Event {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ Event[] $VALUES;
        private final String key;
        public static final Event MIGRATION = new Event("MIGRATION", 0, "migration");
        public static final Event SESSION_RESTORE = new Event("SESSION_RESTORE", 1, "session_restore");
        public static final Event SESSION_WRITE = new Event("SESSION_WRITE", 2, "session_write");
        public static final Event SESSION_DELETE = new Event("SESSION_DELETE", 3, "session_delete");
        public static final Event CIPHER = new Event("CIPHER", 4, "cipher");

        private static final /* synthetic */ Event[] $values() {
            return new Event[]{MIGRATION, SESSION_RESTORE, SESSION_WRITE, SESSION_DELETE, CIPHER};
        }

        static {
            Event[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private Event(String str, int i, String str2) {
            this.key = str2;
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        public final String getKey() {
            return this.key;
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14736d2 = {"Lcom/wispr/util/AuthStorageTelemetry$Flag;", "", "<init>", "()V", "LEGACY_PREFS_NONEMPTY", "", "UNMATCHED_SB_KEY", "PURGE_FAILED", "FROM_LEGACY", "WORKOS_STORE", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Flag {
        public static final String FROM_LEGACY = "from_legacy";
        public static final Flag INSTANCE = new Flag();
        public static final String LEGACY_PREFS_NONEMPTY = "legacy_prefs_nonempty";
        public static final String PURGE_FAILED = "purge_failed";
        public static final String UNMATCHED_SB_KEY = "unmatched_sb_key";
        public static final String WORKOS_STORE = "workos_store";

        private Flag() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/util/AuthStorageTelemetry$Gate;", "", "<init>", "(Ljava/lang/String;I)V", "UNRESOLVED", "ON", "OFF", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Gate {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ Gate[] $VALUES;
        public static final Gate UNRESOLVED = new Gate("UNRESOLVED", 0);

        /* renamed from: ON */
        public static final Gate f15143ON = new Gate("ON", 1);
        public static final Gate OFF = new Gate("OFF", 2);

        private static final /* synthetic */ Gate[] $values() {
            return new Gate[]{UNRESOLVED, f15143ON, OFF};
        }

        static {
            Gate[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private Gate(String str, int i) {
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static Gate valueOf(String str) {
            return (Gate) Enum.valueOf(Gate.class, str);
        }

        public static Gate[] values() {
            return (Gate[]) $VALUES.clone();
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/util/AuthStorageTelemetry$Outcome;", "", "<init>", "()V", "NO_LEGACY", "", "IMPORTED", "ALREADY_IMPORTED", "NO_BLOB", "TARGET_OCCUPIED", "CLAIM_FAILED", "IMPORT_WRITE_FAILED", "RESTORED", "ABSENT", "READ_FAILED", "DECRYPT_FAILED", "DECODE_FAILED", "STORED", "ENCODE_FAILED", "WRITE_FAILED", "DELETED", "DELETE_FAILED_KEY_INVALIDATED", "ENCRYPT_FAILED", "INVALIDATE_FAILED", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Outcome {
        public static final String ABSENT = "absent";
        public static final String ALREADY_IMPORTED = "already_imported";
        public static final String CLAIM_FAILED = "claim_failed";
        public static final String DECODE_FAILED = "decode_failed";
        public static final String DECRYPT_FAILED = "decrypt_failed";
        public static final String DELETED = "deleted";
        public static final String DELETE_FAILED_KEY_INVALIDATED = "delete_failed_key_invalidated";
        public static final String ENCODE_FAILED = "encode_failed";
        public static final String ENCRYPT_FAILED = "encrypt_failed";
        public static final String IMPORTED = "imported";
        public static final String IMPORT_WRITE_FAILED = "import_write_failed";
        public static final Outcome INSTANCE = new Outcome();
        public static final String INVALIDATE_FAILED = "invalidate_failed";
        public static final String NO_BLOB = "no_blob";
        public static final String NO_LEGACY = "no_legacy";
        public static final String READ_FAILED = "read_failed";
        public static final String RESTORED = "restored";
        public static final String STORED = "stored";
        public static final String TARGET_OCCUPIED = "target_occupied";
        public static final String WRITE_FAILED = "write_failed";

        private Outcome() {
        }
    }

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\nH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/util/AuthStorageTelemetry$Sink;", "", "onEvent", "", "event", "Lcom/wispr/util/AuthStorageTelemetry$Event;", AuthSignalTelemetry.C1705a.OUTCOME, "", "reason", "flags", "", "", "onPreSinkDrops", "count", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface Sink {
        void onEvent(Event event, String outcome, String reason, Map<String, Boolean> flags);

        void onPreSinkDrops(int count);
    }

    private AuthStorageTelemetry() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void emit$default(AuthStorageTelemetry authStorageTelemetry, Event event, String str, String str2, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            map = C3248c.m14835c();
        }
        authStorageTelemetry.emit(event, str, str2, map);
    }

    private final boolean enabled() {
        Object m14747a;
        Gate gate2 = gate.get();
        if (gate2 == Gate.UNRESOLVED) {
            try {
                u55 u55Var = Result.f27295e;
                Function0<Boolean> function0 = killSwitch.get();
                m14747a = function0 != null ? (Boolean) function0.invoke() : null;
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            Boolean bool = (Boolean) (m14747a instanceof Result.Failure ? null : m14747a);
            if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                AtomicReference<Gate> atomicReference = gate;
                atomicReference.compareAndSet(Gate.UNRESOLVED, booleanValue ? Gate.f15143ON : Gate.OFF);
                return atomicReference.get() == Gate.f15143ON;
            }
        } else if (gate2 != Gate.f15143ON) {
            return false;
        }
        return true;
    }

    public final String classifyFailure(Throwable e) {
        e.getClass();
        Objects.checkIndex(0, 9);
        return e == null ? "other" : e instanceof UnrecoverableKeyException ? "key_unrecoverable" : e instanceof InvalidKeyException ? "key_invalid" : e instanceof AEADBadTagException ? "bad_tag" : e instanceof KeyStoreException ? "keystore_error" : e instanceof ProviderException ? LinkedInConnectManager.PROVIDER_ERROR_REASON : e instanceof GeneralSecurityException ? "security_error" : e instanceof IllegalArgumentException ? "bad_payload" : e instanceof IllegalStateException ? "illegal_state" : "other";
    }

    public final void configure(Sink sink2, Function0<Boolean> isEnabled) {
        sink2.getClass();
        isEnabled.getClass();
        killSwitch.set(isEnabled);
        sink.set(sink2);
    }

    public final void emit(Event event, String outcome, String reason, Map<String, Boolean> flags) {
        event.getClass();
        outcome.getClass();
        flags.getClass();
        Sink sink2 = sink.get();
        if (sink2 == null) {
            preSinkDrops.incrementAndGet();
            return;
        }
        if (enabled()) {
            int andSet = preSinkDrops.getAndSet(0);
            if (andSet > 0) {
                try {
                    u55 u55Var = Result.f27295e;
                    sink2.onPreSinkDrops(andSet);
                } catch (Throwable th) {
                    u55 u55Var2 = Result.f27295e;
                    AbstractC3244b.m14747a(th);
                }
            }
            try {
                u55 u55Var3 = Result.f27295e;
                sink2.onEvent(event, outcome, reason, flags);
            } catch (Throwable th2) {
                u55 u55Var4 = Result.f27295e;
                AbstractC3244b.m14747a(th2);
            }
        }
    }

    public final void resetForTesting$Flow_App_shared() {
        sink.set(null);
        killSwitch.set(null);
        gate.set(Gate.UNRESOLVED);
        preSinkDrops.set(0);
    }
}

// ===== FILE: com/wispr/util/FlowLogger.java =====
package com.wispr.util;

import com.wispr.shared.SharedBuildConfig;
import com.wispr.util.SentryLogBridge;
import io.sentry.SentryLevel;
import io.sentry.SentryLogLevel;
import io.sentry.android.core.AbstractC2691j0;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082\bJ\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\"\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\"\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rJ\u0016\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\"\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/util/FlowLogger;", "", "<init>", "()V", "isLoggingEnabled", "", "logd", "", "tag", "", "message", "loge", "throwable", "", "logi", "logw", "logv", "logwtf", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FlowLogger {
    public static final FlowLogger INSTANCE = new FlowLogger();

    private FlowLogger() {
    }

    private final boolean isLoggingEnabled() {
        return SharedBuildConfig.INSTANCE.getDEBUG();
    }

    public static /* synthetic */ void loge$default(FlowLogger flowLogger, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        flowLogger.loge(str, str2, th);
    }

    public static /* synthetic */ void logw$default(FlowLogger flowLogger, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        flowLogger.logw(str, str2, th);
    }

    public static /* synthetic */ void logwtf$default(FlowLogger flowLogger, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        flowLogger.logwtf(str, str2, th);
    }

    public final void logd(String tag, String message) {
        tag.getClass();
        message.getClass();
        SharedBuildConfig.INSTANCE.getDEBUG();
        SentryLogBridge.Handler handler = SentryLogBridge.INSTANCE.getHandler();
        if (handler != null) {
            SentryLogBridge.Handler.onLog$default(handler, SentryLogBridge.Level.DEBUG, tag, message, null, 8, null);
        }
    }

    public final void loge(String tag, String message, Throwable throwable) {
        tag.getClass();
        message.getClass();
        if (SharedBuildConfig.INSTANCE.getDEBUG()) {
            if (throwable != null) {
                AbstractC2691j0.m13141e(tag, message, throwable);
            } else {
                AbstractC2691j0.m13140d(tag, message);
            }
        }
        SentryLogBridge.Handler handler = SentryLogBridge.INSTANCE.getHandler();
        if (handler != null) {
            handler.onLog(SentryLogBridge.Level.ERROR, tag, message, throwable);
        }
    }

    public final void logi(String tag, String message) {
        tag.getClass();
        message.getClass();
        SharedBuildConfig.INSTANCE.getDEBUG();
        SentryLogBridge.Handler handler = SentryLogBridge.INSTANCE.getHandler();
        if (handler != null) {
            SentryLogBridge.Handler.onLog$default(handler, SentryLogBridge.Level.INFO, tag, message, null, 8, null);
        }
    }

    public final void logv(String tag, String message) {
        tag.getClass();
        message.getClass();
        SharedBuildConfig.INSTANCE.getDEBUG();
    }

    public final void logw(String tag, String message, Throwable throwable) {
        tag.getClass();
        message.getClass();
        if (SharedBuildConfig.INSTANCE.getDEBUG()) {
            if (throwable != null) {
                AbstractC2691j0.m13152p(tag, message, throwable);
            } else {
                AbstractC2691j0.m13151o(tag, message);
            }
        }
        SentryLogBridge.Handler handler = SentryLogBridge.INSTANCE.getHandler();
        if (handler != null) {
            handler.onLog(SentryLogBridge.Level.WARN, tag, message, throwable);
        }
    }

    public final void logwtf(String tag, String message, Throwable throwable) {
        tag.getClass();
        message.getClass();
        if (SharedBuildConfig.INSTANCE.getDEBUG()) {
            if (throwable != null) {
                AbstractC2691j0.m13153q(tag, message, throwable);
            } else {
                AbstractC2691j0.m13137a(tag, SentryLevel.ERROR, message, null);
                AbstractC2691j0.m13138b(SentryLogLevel.FATAL, message, null);
            }
        }
    }
}

// ===== FILE: com/wispr/util/FlowLoggerKt.java =====
package com.wispr.util;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001e\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a\u0012\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001e\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a\u0012\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001e\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004\u001a\"\u0010\u0005\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a\u0016\u0010\b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004\u001a\"\u0010\t\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a\u0016\u0010\n\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004\u001a\"\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\r"}, m14736d2 = {"logd", "", "", "message", "", "loge", "throwable", "", "logi", "logw", "logv", "logwtf", "tag", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FlowLoggerKt {
    public static final void logd(Object obj, String str) {
        obj.getClass();
        str.getClass();
        FlowLogger flowLogger = FlowLogger.INSTANCE;
        String tag = KotlinExtensionKt.tag(obj);
        if (tag == null) {
            tag = "Unknown";
        }
        flowLogger.logd(tag, str);
    }

    public static final void loge(Object obj, String str, Throwable th) {
        obj.getClass();
        str.getClass();
        FlowLogger flowLogger = FlowLogger.INSTANCE;
        String tag = KotlinExtensionKt.tag(obj);
        if (tag == null) {
            tag = "Unknown";
        }
        flowLogger.loge(tag, str, th);
    }

    public static /* synthetic */ void loge$default(Object obj, String str, Throwable th, int i, Object obj2) {
        if ((i & 2) != 0) {
            th = null;
        }
        loge(obj, str, th);
    }

    public static final void logi(Object obj, String str) {
        obj.getClass();
        str.getClass();
        FlowLogger flowLogger = FlowLogger.INSTANCE;
        String tag = KotlinExtensionKt.tag(obj);
        if (tag == null) {
            tag = "Unknown";
        }
        flowLogger.logi(tag, str);
    }

    public static final void logv(Object obj, String str) {
        obj.getClass();
        str.getClass();
        FlowLogger flowLogger = FlowLogger.INSTANCE;
        String tag = KotlinExtensionKt.tag(obj);
        if (tag == null) {
            tag = "Unknown";
        }
        flowLogger.logv(tag, str);
    }

    public static final void logw(Object obj, String str, Throwable th) {
        obj.getClass();
        str.getClass();
        FlowLogger flowLogger = FlowLogger.INSTANCE;
        String tag = KotlinExtensionKt.tag(obj);
        if (tag == null) {
            tag = "Unknown";
        }
        flowLogger.logw(tag, str, th);
    }

    public static /* synthetic */ void logw$default(Object obj, String str, Throwable th, int i, Object obj2) {
        if ((i & 2) != 0) {
            th = null;
        }
        logw(obj, str, th);
    }

    public static final void logwtf(Object obj, String str, Throwable th) {
        obj.getClass();
        str.getClass();
        FlowLogger flowLogger = FlowLogger.INSTANCE;
        String tag = KotlinExtensionKt.tag(obj);
        if (tag == null) {
            tag = "Unknown";
        }
        flowLogger.logwtf(tag, str, th);
    }

    public static /* synthetic */ void logwtf$default(Object obj, String str, Throwable th, int i, Object obj2) {
        if ((i & 2) != 0) {
            th = null;
        }
        logwtf(obj, str, th);
    }

    public static /* synthetic */ void loge$default(String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        loge(str, str2, th);
    }

    public static /* synthetic */ void logw$default(String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        logw(str, str2, th);
    }

    public static /* synthetic */ void logwtf$default(String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        logwtf(str, str2, th);
    }

    public static final void logd(String str, String str2) {
        str.getClass();
        str2.getClass();
        FlowLogger.INSTANCE.logd(str, str2);
    }

    public static final void loge(String str, String str2, Throwable th) {
        str.getClass();
        str2.getClass();
        FlowLogger.INSTANCE.loge(str, str2, th);
    }

    public static final void logi(String str, String str2) {
        str.getClass();
        str2.getClass();
        FlowLogger.INSTANCE.logi(str, str2);
    }

    public static final void logv(String str, String str2) {
        str.getClass();
        str2.getClass();
        FlowLogger.INSTANCE.logv(str, str2);
    }

    public static final void logw(String str, String str2, Throwable th) {
        str.getClass();
        str2.getClass();
        FlowLogger.INSTANCE.logw(str, str2, th);
    }

    public static final void logwtf(String str, String str2, Throwable th) {
        str.getClass();
        str2.getClass();
        FlowLogger.INSTANCE.logwtf(str, str2, th);
    }
}

// ===== FILE: com/wispr/util/KotlinExtensionKt$deduplicateBy$$inlined$map$1.java =====
package com.wispr.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;
import p000.sz0;

/* JADX INFO: Add missing generic type declarations: [T] */
@Metadata(m14735d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lnv0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class KotlinExtensionKt$deduplicateBy$$inlined$map$1<T> implements Flow<List<? extends T>> {
    final /* synthetic */ Function1 $selector$inlined;
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.util.KotlinExtensionKt$deduplicateBy$$inlined$map$1", m19201f = "KotlinExtension.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.util.KotlinExtensionKt$deduplicateBy$$inlined$map$1$1 */
    public static final class C22061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C22061(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinExtensionKt$deduplicateBy$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.util.KotlinExtensionKt$deduplicateBy$$inlined$map$1$2 */
    public static final class C22072<T> implements FlowCollector {
        final /* synthetic */ Function1 $selector$inlined;
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.util.KotlinExtensionKt$deduplicateBy$$inlined$map$1$2", m19201f = "KotlinExtension.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.util.KotlinExtensionKt$deduplicateBy$$inlined$map$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(nv0 nv0Var) {
                super(nv0Var);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return C22072.this.emit(null, this);
            }
        }

        public C22072(FlowCollector flowCollector, Function1 function1) {
            this.$this_unsafeFlow = flowCollector;
            this.$selector$inlined = function1;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, nv0 nv0Var) {
            AnonymousClass1 anonymousClass1;
            int i;
            if (nv0Var instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) nv0Var;
                int i2 = anonymousClass1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = anonymousClass1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = anonymousClass1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        for (T t : (List) obj) {
                            if (hashSet.add(this.$selector$inlined.invoke(t))) {
                                arrayList.add(t);
                            }
                        }
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj2);
                    }
                    return Unit.f27308a;
                }
            }
            anonymousClass1 = new AnonymousClass1(nv0Var);
            Object obj22 = anonymousClass1.result;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
            i = anonymousClass1.label;
            if (i != 0) {
            }
            return Unit.f27308a;
        }
    }

    public KotlinExtensionKt$deduplicateBy$$inlined$map$1(Flow flow, Function1 function1) {
        this.$this_unsafeTransform$inlined = flow;
        this.$selector$inlined = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C22061 c22061;
        int i;
        if (nv0Var instanceof C22061) {
            c22061 = (C22061) nv0Var;
            int i2 = c22061.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22061.label = i2 - Integer.MIN_VALUE;
                Object obj = c22061.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c22061.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C22072 c22072 = new C22072(flowCollector, this.$selector$inlined);
                    c22061.L$0 = null;
                    c22061.L$1 = null;
                    c22061.L$2 = null;
                    c22061.label = 1;
                    if (flow.collect(c22072, c22061) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                return Unit.f27308a;
            }
        }
        c22061 = new C22061(nv0Var);
        Object obj2 = c22061.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c22061.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/util/KotlinExtensionKt.java =====
package com.wispr.util;

import java.text.BreakIterator;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import p000.f35;
import p000.ny4;
import p000.ok0;
import p000.rp2;
import p000.u55;

@Metadata(m14735d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\f\u001a\u00020\u000b*\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\r\u001aE\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000f\"\u0004\b\u0000\u0010\u000e*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001aS\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010\"\u0004\b\u0000\u0010\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u00112\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0011¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0011\u0010\u001c\u001a\u00020\u0007*\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001e"}, m14736d2 = {"R", "Lkotlin/Function0;", "block", "Lkotlin/Result;", "suspendRunCatching", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "", "tag", "(Ljava/lang/Object;)Ljava/lang/String;", "language", "", "wordCount", "(Ljava/lang/String;Ljava/lang/String;)I", "T", "Lkotlinx/coroutines/flow/Flow;", "", "Lkotlin/Function1;", "selector", "deduplicateBy", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", "items", "keySelector", "", "onDuplicateKey", "ensureUniqueKeys", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "toIsoTimestamp", "(J)Ljava/lang/String;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class KotlinExtensionKt {
    public static final <T> Flow<List<T>> deduplicateBy(Flow<? extends List<? extends T>> flow, Function1<? super T, ? extends Object> function1) {
        flow.getClass();
        function1.getClass();
        return new KotlinExtensionKt$deduplicateBy$$inlined$map$1(flow, function1);
    }

    public static final <T> List<Object> ensureUniqueKeys(List<? extends T> list, Function1<? super T, ? extends Object> function1, Function1<Object, Unit> function12) {
        list.getClass();
        function1.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList(ok0.m17613p(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Object invoke = function1.invoke(it.next());
            if (!linkedHashSet.add(invoke)) {
                if (function12 != null) {
                    function12.invoke(invoke);
                }
                String str = invoke + "_1";
                int i = 1;
                while (!linkedHashSet.add(str)) {
                    i++;
                    str = invoke + "_" + i;
                }
                invoke = str;
            }
            arrayList.add(invoke);
        }
        return arrayList;
    }

    public static /* synthetic */ List ensureUniqueKeys$default(List list, Function1 function1, Function1 function12, int i, Object obj) {
        if ((i & 4) != 0) {
            function12 = null;
        }
        return ensureUniqueKeys(list, function1, function12);
    }

    public static final <R> Object suspendRunCatching(Function0<? extends R> function0) {
        function0.getClass();
        try {
            u55 u55Var = Result.f27295e;
            return function0.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            return AbstractC3244b.m14747a(th);
        }
    }

    public static final String tag(Object obj) {
        obj.getClass();
        return String.valueOf(f35.f17688a.getOrCreateKotlinClass(obj.getClass()).getSimpleName());
    }

    public static final String toIsoTimestamp(long j) {
        String format = DateTimeFormatter.ISO_INSTANT.format(Instant.ofEpochMilli(j));
        format.getClass();
        return format;
    }

    public static final int wordCount(String str, String str2) {
        str.getClass();
        if (str.length() == 0) {
            return 0;
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance((str2 == null || str2.length() == 0) ? Locale.ROOT : Locale.forLanguageTag(str2));
        wordInstance.setText(str);
        int first = wordInstance.first();
        int i = 0;
        for (int next = wordInstance.next(); next != -1; next = wordInstance.next()) {
            Iterable m17301m = ny4.m17301m(first, next);
            if (!(m17301m instanceof Collection) || !((Collection) m17301m).isEmpty()) {
                Iterator it = m17301m.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Character.isLetterOrDigit(str.charAt(((rp2) it).nextInt()))) {
                        i++;
                        break;
                    }
                }
            }
            first = next;
        }
        return i;
    }

    public static /* synthetic */ int wordCount$default(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = null;
        }
        return wordCount(str, str2);
    }
}

// ===== FILE: com/wispr/util/SensitiveClipKt.java =====
package com.wispr.util;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.PersistableBundle;
import com.wispr.data.privacy.AudioSharingTelemetry;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u0005"}, m14736d2 = {"sensitivePlainTextClip", "Landroid/content/ClipData;", "label", "", AudioSharingTelemetry.Content.TEXT, "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SensitiveClipKt {
    public static final ClipData sensitivePlainTextClip(CharSequence charSequence, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        ClipData newPlainText = ClipData.newPlainText(charSequence, charSequence2);
        ClipDescription description = newPlainText.getDescription();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
        description.setExtras(persistableBundle);
        return newPlainText;
    }
}

// ===== FILE: com/wispr/util/SentryLogBridge.java =====
package com.wispr.util;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;
import p000.ts3;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, m14736d2 = {"Lcom/wispr/util/SentryLogBridge;", "", "<init>", "()V", "value", "Lcom/wispr/util/SentryLogBridge$Handler;", "handler", "getHandler", "()Lcom/wispr/util/SentryLogBridge$Handler;", "configure", "", "Level", "Handler", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SentryLogBridge {
    public static final SentryLogBridge INSTANCE = new SentryLogBridge();
    private static volatile Handler handler;

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/util/SentryLogBridge$Handler;", "", "onLog", "", "level", "Lcom/wispr/util/SentryLogBridge$Level;", "tag", "", "message", "throwable", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface Handler {

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 816)
        public static final class DefaultImpls {
        }

        static /* synthetic */ void onLog$default(Handler handler, Level level, String str, String str2, Throwable th, int i, Object obj) {
            if (obj != null) {
                ts3.m19572m("Super calls with default arguments not supported in this target, function: onLog");
                return;
            }
            if ((i & 8) != 0) {
                th = null;
            }
            handler.onLog(level, str, str2, th);
        }

        void onLog(Level level, String tag, String message, Throwable throwable);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/util/SentryLogBridge$Level;", "", "<init>", "(Ljava/lang/String;I)V", "DEBUG", "INFO", "WARN", "ERROR", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Level {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ Level[] $VALUES;
        public static final Level DEBUG = new Level("DEBUG", 0);
        public static final Level INFO = new Level("INFO", 1);
        public static final Level WARN = new Level("WARN", 2);
        public static final Level ERROR = new Level("ERROR", 3);

        private static final /* synthetic */ Level[] $values() {
            return new Level[]{DEBUG, INFO, WARN, ERROR};
        }

        static {
            Level[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private Level(String str, int i) {
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static Level valueOf(String str) {
            return (Level) Enum.valueOf(Level.class, str);
        }

        public static Level[] values() {
            return (Level[]) $VALUES.clone();
        }
    }

    private SentryLogBridge() {
    }

    public final void configure(Handler handler2) {
        handler2.getClass();
        handler = handler2;
    }

    public final Handler getHandler() {
        return handler;
    }
}
