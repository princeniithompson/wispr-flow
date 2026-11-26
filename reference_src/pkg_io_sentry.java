// Package bundle: io.sentry (226 classes)

// ============================================================
// CLASS: io.sentry.CircularFifoQueue
// ============================================================
package io.sentry;

final class CircularFifoQueue extends AbstractCollection {
    private static final long serialVersionUID = -8423413834657610406L;
    public Object[] d;
    public int e;
    public int i;
    public boolean v;
    public final int w;

    public CircularFifoQueue(int p0) {
        new AbstractCollection();
        e = 0;
        i = 0;
        v = 0;
        if (if-lez(p0)) goto L_14;
        d = p0;
        w = p0;
        return;
      L_14:
        ra0.j("The size must be greater than 0");
        throw 0;
    }

    private void readObject(ObjectInputStream p0) {
        p0.defaultReadObject();
        d = v1;
        p0.readInt();
      L_f:
        if (if-ge(0, ObjectInputStream.readInt(..))) goto L_1c;
        p0.readObject();
      L_1c:
        e = 0;
        if (if-ne(ObjectInputStream.readInt(..), w)) goto L_22;
      L_22:
      L_23:
        v = 0;
        if (if-eqz(0)) goto L_2a;
        i = 0;
        return;
      L_2a:
        i = ObjectInputStream.readInt(..);
        return;
    }

    private void writeObject(ObjectOutputStream p0) {
        p0.defaultWriteObject();
        CircularFifoQueue.size();
        p0.writeInt(CircularFifoQueue.size(..));
        CircularFifoQueue.iterator();
      L_e:
        CircularFifoQueue.iterator(..).hasNext();
        if (if-eqz(g.hasNext(..))) goto L_1f;
        CircularFifoQueue.iterator(..).next();
        p0.writeObject(g.next(..));
      L_1f:
        return;
    }

    public final boolean add(Object p0) {
        if (if-eqz(p0)) goto L_26;
        CircularFifoQueue.size();
        if (if-ne(CircularFifoQueue.size(..), w)) goto L_d;
        CircularFifoQueue.remove();
      L_d:
        i = v3;
        if (if-lt(v3, w)) goto L_1c;
        i = 0;
      L_1c:
        if (if-ne(i, e)) goto L_25;
        v = 1;
      L_25:
        return 1;
      L_26:
        jl0.d("Attempted to add null object to queue");
        return 0;
    }

    public final void clear() {
        v = 0;
        e = 0;
        i = 0;
        Arrays.fill(d, 0);
        return;
    }

    public final Object element() {
        CircularFifoQueue.isEmpty();
        if (if-nez(CircularFifoQueue.isEmpty(..))) goto L_b;
        CircularFifoQueue.peek();
        return CircularFifoQueue.peek(..);
      L_b:
        ag5.m("queue is empty");
        return 0;
    }

    public final boolean isEmpty() {
        CircularFifoQueue.size();
        if (if-nez(CircularFifoQueue.size(..))) goto L_8;
        return 1;
      L_8:
        return 0;
    }

    public final Iterator iterator() {
        new Object();
        v = this;
        d = e;
        e = -1;
        i = v;
        VarHandle.storeStoreFence();
        return new Object(..);
    }

    public final boolean offer(Object p0) {
        CircularFifoQueue.add(p0);
        return 1;
    }

    public final Object peek() {
        CircularFifoQueue.isEmpty();
        if (if-eqz(CircularFifoQueue.isEmpty(..))) goto L_8;
        return 0;
      L_8:
        return e;
    }

    public final Object poll() {
        CircularFifoQueue.isEmpty();
        if (if-eqz(CircularFifoQueue.isEmpty(..))) goto L_8;
        return 0;
      L_8:
        0.remove();
        return CircularFifoQueue.remove(..);
    }

    public final Object remove() {
        CircularFifoQueue.isEmpty();
        if (if-nez(CircularFifoQueue.isEmpty(..))) goto L_1f;
        if (if-eqz(v2)) goto L_1e;
        e = v3;
        if (if-lt(v3, w)) goto L_1c;
        e = 0;
      L_1c:
        v = 0;
      L_1e:
        return v2;
      L_1f:
        ag5.m("queue is empty");
        return 0;
    }

    public final int size() {
        if (if-ge(i, e)) goto L_b;
        return w;
      L_b:
        if (if-ne(i, e)) goto L_14;
        if (if-eqz(v)) goto L_12;
        return w;
      L_12:
        return 0;
      L_14:
        return i;
    }

}


// ============================================================
// CLASS: io.sentry.DataCategory
// ============================================================
package io.sentry;

public final class DataCategory extends Enum {
    private static final DataCategory[] $VALUES;
    public static final DataCategory All;
    public static final DataCategory Attachment;
    public static final DataCategory Default;
    public static final DataCategory Error;
    public static final DataCategory Feedback;
    public static final DataCategory LogByte;
    public static final DataCategory LogItem;
    public static final DataCategory Monitor;
    public static final DataCategory Profile;
    public static final DataCategory ProfileChunk;
    public static final DataCategory ProfileChunkUi;
    public static final DataCategory Replay;
    public static final DataCategory Security;
    public static final DataCategory Session;
    public static final DataCategory Span;
    public static final DataCategory TraceMetric;
    public static final DataCategory Transaction;
    public static final DataCategory Unknown;
    public static final DataCategory UserReport;
    private final String category;

    private static DataCategory[] $values() {
        return v0;
    }

    static <clinit>() {
        new DataCategory("All", 0, "__all__");
        All = new DataCategory(..);
        new DataCategory("Default", 1, "default");
        Default = new DataCategory(..);
        new DataCategory("Error", 2, "error");
        Error = new DataCategory(..);
        new DataCategory("Feedback", 3, "feedback");
        Feedback = new DataCategory(..);
        new DataCategory("Session", 4, "session");
        Session = new DataCategory(..);
        new DataCategory("Attachment", 5, "attachment");
        Attachment = new DataCategory(..);
        new DataCategory("LogItem", 6, "log_item");
        LogItem = new DataCategory(..);
        new DataCategory("LogByte", 7, "log_byte");
        LogByte = new DataCategory(..);
        new DataCategory("TraceMetric", 8, "trace_metric");
        TraceMetric = new DataCategory(..);
        new DataCategory("Monitor", 9, "monitor");
        Monitor = new DataCategory(..);
        new DataCategory("Profile", 10, "profile");
        Profile = new DataCategory(..);
        new DataCategory("ProfileChunkUi", 11, "profile_chunk_ui");
        ProfileChunkUi = new DataCategory(..);
        new DataCategory("ProfileChunk", 12, "profile_chunk");
        ProfileChunk = new DataCategory(..);
        new DataCategory("Transaction", 13, "transaction");
        Transaction = new DataCategory(..);
        new DataCategory("Replay", 14, "replay");
        Replay = new DataCategory(..);
        new DataCategory("Span", 15, "span");
        Span = new DataCategory(..);
        new DataCategory("Security", 16, "security");
        Security = new DataCategory(..);
        new DataCategory("UserReport", 17, "user_report");
        UserReport = new DataCategory(..);
        new DataCategory("Unknown", 18, "unknown");
        Unknown = new DataCategory(..);
        DataCategory.$values();
        $VALUES = DataCategory.$values(..);
        return;
    }

    private DataCategory(String p0, int p1, String p2) {
        new Enum(p0, p1);
        category = p2;
        return;
    }

    public static DataCategory valueOf(String p0) {
        Enum.valueOf(DataCategory.class, p0);
        return Enum.valueOf(..);
    }

    public static DataCategory[] values() {
        DataCategory.$VALUES.clone();
        return DataCategory[].clone(..);
    }

    public String getCategory() {
        return category;
    }

}


// ============================================================
// CLASS: io.sentry.DisabledQueue
// ============================================================
package io.sentry;

final class DisabledQueue extends AbstractCollection {
    private static final long serialVersionUID = -8423413834657610417L;

    public DisabledQueue() {
        new AbstractCollection();
        return;
    }

    public final boolean add(Object p0) {
        return 0;
    }

    public final void clear() {
        return;
    }

    public final Object element() {
        return 0;
    }

    public final boolean isEmpty() {
        return 1;
    }

    public final Iterator iterator() {
        new Object();
        return new Object(..);
    }

    public final boolean offer(Object p0) {
        return 0;
    }

    public final Object peek() {
        return 0;
    }

    public final Object poll() {
        return 0;
    }

    public final Object remove() {
        new NoSuchElementException("queue is disabled");
        throw new NoSuchElementException(..);
    }

    public final int size() {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.InitPriority
// ============================================================
package io.sentry;

public final class InitPriority extends Enum {
    private static final InitPriority[] $VALUES;
    public static final InitPriority HIGH;
    public static final InitPriority HIGHEST;
    public static final InitPriority LOW;
    public static final InitPriority LOWEST;
    public static final InitPriority MEDIUM;

    private static InitPriority[] $values() {
        return v0;
    }

    static <clinit>() {
        new InitPriority("LOWEST", 0);
        LOWEST = new InitPriority(..);
        new InitPriority("LOW", 1);
        LOW = new InitPriority(..);
        new InitPriority("MEDIUM", 2);
        MEDIUM = new InitPriority(..);
        new InitPriority("HIGH", 3);
        HIGH = new InitPriority(..);
        new InitPriority("HIGHEST", 4);
        HIGHEST = new InitPriority(..);
        InitPriority.$values();
        $VALUES = InitPriority.$values(..);
        return;
    }

    private InitPriority(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static InitPriority valueOf(String p0) {
        Enum.valueOf(InitPriority.class, p0);
        return Enum.valueOf(..);
    }

    public static InitPriority[] values() {
        InitPriority.$VALUES.clone();
        return InitPriority[].clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.Instrumenter
// ============================================================
package io.sentry;

public final class Instrumenter extends Enum {
    private static final Instrumenter[] $VALUES;
    public static final Instrumenter OTEL;
    public static final Instrumenter SENTRY;

    private static Instrumenter[] $values() {
        return v0;
    }

    static <clinit>() {
        new Instrumenter("SENTRY", 0);
        SENTRY = new Instrumenter(..);
        new Instrumenter("OTEL", 1);
        OTEL = new Instrumenter(..);
        Instrumenter.$values();
        $VALUES = Instrumenter.$values(..);
        return;
    }

    private Instrumenter(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static Instrumenter valueOf(String p0) {
        Enum.valueOf(Instrumenter.class, p0);
        return Enum.valueOf(..);
    }

    public static Instrumenter[] values() {
        Instrumenter.$VALUES.clone();
        return Instrumenter[].clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.ProfileLifecycle
// ============================================================
package io.sentry;

public final class ProfileLifecycle extends Enum {
    private static final ProfileLifecycle[] $VALUES;
    public static final ProfileLifecycle MANUAL;
    public static final ProfileLifecycle TRACE;

    private static ProfileLifecycle[] $values() {
        return v0;
    }

    static <clinit>() {
        new ProfileLifecycle("MANUAL", 0);
        MANUAL = new ProfileLifecycle(..);
        new ProfileLifecycle("TRACE", 1);
        TRACE = new ProfileLifecycle(..);
        ProfileLifecycle.$values();
        $VALUES = ProfileLifecycle.$values(..);
        return;
    }

    private ProfileLifecycle(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static ProfileLifecycle valueOf(String p0) {
        Enum.valueOf(ProfileLifecycle.class, p0);
        return Enum.valueOf(..);
    }

    public static ProfileLifecycle[] values() {
        ProfileLifecycle.$VALUES.clone();
        return ProfileLifecycle[].clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.ScopeBindingMode
// ============================================================
package io.sentry;

public final class ScopeBindingMode extends Enum {
    private static final ScopeBindingMode[] $VALUES;
    public static final ScopeBindingMode AUTO;
    public static final ScopeBindingMode OFF;
    public static final ScopeBindingMode ON;

    private static ScopeBindingMode[] $values() {
        return v0;
    }

    static <clinit>() {
        new ScopeBindingMode("AUTO", 0);
        AUTO = new ScopeBindingMode(..);
        new ScopeBindingMode("ON", 1);
        ON = new ScopeBindingMode(..);
        new ScopeBindingMode("OFF", 2);
        OFF = new ScopeBindingMode(..);
        ScopeBindingMode.$values();
        $VALUES = ScopeBindingMode.$values(..);
        return;
    }

    private ScopeBindingMode(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static ScopeBindingMode valueOf(String p0) {
        Enum.valueOf(ScopeBindingMode.class, p0);
        return Enum.valueOf(..);
    }

    public static ScopeBindingMode[] values() {
        ScopeBindingMode.$VALUES.clone();
        return ScopeBindingMode[].clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.ScopeType
// ============================================================
package io.sentry;

public final class ScopeType extends Enum {
    private static final ScopeType[] $VALUES;
    public static final ScopeType COMBINED;
    public static final ScopeType CURRENT;
    public static final ScopeType GLOBAL;
    public static final ScopeType ISOLATION;

    private static ScopeType[] $values() {
        return v0;
    }

    static <clinit>() {
        new ScopeType("CURRENT", 0);
        CURRENT = new ScopeType(..);
        new ScopeType("ISOLATION", 1);
        ISOLATION = new ScopeType(..);
        new ScopeType("GLOBAL", 2);
        GLOBAL = new ScopeType(..);
        new ScopeType("COMBINED", 3);
        COMBINED = new ScopeType(..);
        ScopeType.$values();
        $VALUES = ScopeType.$values(..);
        return;
    }

    private ScopeType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static ScopeType valueOf(String p0) {
        Enum.valueOf(ScopeType.class, p0);
        return Enum.valueOf(..);
    }

    public static ScopeType[] values() {
        ScopeType.$VALUES.clone();
        return ScopeType[].clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.ScreenshotStrategyType
// ============================================================
package io.sentry;

public final class ScreenshotStrategyType extends Enum {
    private static final ScreenshotStrategyType[] $VALUES;
    public static final ScreenshotStrategyType CANVAS;
    public static final ScreenshotStrategyType PIXEL_COPY;

    private static ScreenshotStrategyType[] $values() {
        return v0;
    }

    static <clinit>() {
        new ScreenshotStrategyType("CANVAS", 0);
        CANVAS = new ScreenshotStrategyType(..);
        new ScreenshotStrategyType("PIXEL_COPY", 1);
        PIXEL_COPY = new ScreenshotStrategyType(..);
        ScreenshotStrategyType.$values();
        $VALUES = ScreenshotStrategyType.$values(..);
        return;
    }

    private ScreenshotStrategyType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static ScreenshotStrategyType valueOf(String p0) {
        Enum.valueOf(ScreenshotStrategyType.class, p0);
        return Enum.valueOf(..);
    }

    public static ScreenshotStrategyType[] values() {
        ScreenshotStrategyType.$VALUES.clone();
        return ScreenshotStrategyType[].clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.SentryAttributeType
// ============================================================
package io.sentry;

public final class SentryAttributeType extends Enum {
    private static final SentryAttributeType[] $VALUES;
    public static final SentryAttributeType BOOLEAN;
    public static final SentryAttributeType DOUBLE;
    public static final SentryAttributeType INTEGER;
    public static final SentryAttributeType STRING;

    private static SentryAttributeType[] $values() {
        return v0;
    }

    static <clinit>() {
        new SentryAttributeType("STRING", 0);
        STRING = new SentryAttributeType(..);
        new SentryAttributeType("BOOLEAN", 1);
        BOOLEAN = new SentryAttributeType(..);
        new SentryAttributeType("INTEGER", 2);
        INTEGER = new SentryAttributeType(..);
        new SentryAttributeType("DOUBLE", 3);
        DOUBLE = new SentryAttributeType(..);
        SentryAttributeType.$values();
        $VALUES = SentryAttributeType.$values(..);
        return;
    }

    private SentryAttributeType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static SentryAttributeType valueOf(String p0) {
        Enum.valueOf(SentryAttributeType.class, p0);
        return Enum.valueOf(..);
    }

    public static SentryAttributeType[] values() {
        SentryAttributeType.$VALUES.clone();
        return SentryAttributeType[].clone(..);
    }

    public String apiName() {
        Enum.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        return String.toLowerCase(..);
    }

}


// ============================================================
// CLASS: io.sentry.SentryItemType
// ============================================================
package io.sentry;

public final class SentryItemType extends Enum {
    private static final SentryItemType[] $VALUES;
    public static final SentryItemType Attachment;
    public static final SentryItemType CheckIn;
    public static final SentryItemType ClientReport;
    public static final SentryItemType Event;
    public static final SentryItemType Feedback;
    public static final SentryItemType Log;
    public static final SentryItemType Profile;
    public static final SentryItemType ProfileChunk;
    public static final SentryItemType ReplayEvent;
    public static final SentryItemType ReplayRecording;
    public static final SentryItemType ReplayVideo;
    public static final SentryItemType Session;
    public static final SentryItemType Span;
    public static final SentryItemType TraceMetric;
    public static final SentryItemType Transaction;
    public static final SentryItemType Unknown;
    public static final SentryItemType UserFeedback;
    private final String itemType;

    private static SentryItemType[] $values() {
        return v0;
    }

    static <clinit>() {
        new SentryItemType("Session", 0, "session");
        Session = new SentryItemType(..);
        new SentryItemType("Event", 1, "event");
        Event = new SentryItemType(..);
        new SentryItemType("UserFeedback", 2, "user_report");
        UserFeedback = new SentryItemType(..);
        new SentryItemType("Attachment", 3, "attachment");
        Attachment = new SentryItemType(..);
        new SentryItemType("Transaction", 4, "transaction");
        Transaction = new SentryItemType(..);
        new SentryItemType("Profile", 5, "profile");
        Profile = new SentryItemType(..);
        new SentryItemType("ProfileChunk", 6, "profile_chunk");
        ProfileChunk = new SentryItemType(..);
        new SentryItemType("ClientReport", 7, "client_report");
        ClientReport = new SentryItemType(..);
        new SentryItemType("ReplayEvent", 8, "replay_event");
        ReplayEvent = new SentryItemType(..);
        new SentryItemType("ReplayRecording", 9, "replay_recording");
        ReplayRecording = new SentryItemType(..);
        new SentryItemType("ReplayVideo", 10, "replay_video");
        ReplayVideo = new SentryItemType(..);
        new SentryItemType("CheckIn", 11, "check_in");
        CheckIn = new SentryItemType(..);
        new SentryItemType("Feedback", 12, "feedback");
        Feedback = new SentryItemType(..);
        new SentryItemType("Log", 13, "log");
        Log = new SentryItemType(..);
        new SentryItemType("TraceMetric", 14, "trace_metric");
        TraceMetric = new SentryItemType(..);
        new SentryItemType("Span", 15, "span");
        Span = new SentryItemType(..);
        new SentryItemType("Unknown", 16, "__unknown__");
        Unknown = new SentryItemType(..);
        SentryItemType.$values();
        $VALUES = SentryItemType.$values(..);
        return;
    }

    private SentryItemType(String p0, int p1, String p2) {
        new Enum(p0, p1);
        itemType = p2;
        return;
    }

    public static SentryItemType resolve(Object p0) {
        if (if-eqz(v0)) goto L_1a;
        e.w(h.class, "feedback");
        if (if-nez(c.w(..))) goto L_17;
        return SentryItemType.Event;
      L_17:
        return SentryItemType.Feedback;
      L_1a:
        if (if-eqz("feedback")) goto L_21;
        return SentryItemType.Transaction;
      L_21:
        if (if-eqz("feedback")) goto L_28;
        return SentryItemType.Session;
      L_28:
        if (if-eqz(SentryItemType.Session)) goto L_2f;
        return SentryItemType.ClientReport;
      L_2f:
        return SentryItemType.Attachment;
    }

    public static SentryItemType valueOf(String p0) {
        Enum.valueOf(SentryItemType.class, p0);
        return Enum.valueOf(..);
    }

    public static SentryItemType valueOfLabel(String p0) {
        SentryItemType.values();
      L_6:
        if (if-ge(0, v1)) goto L_16;
        itemType.equals(p0);
        if (if-eqz(String.equals(..))) goto L_13;
        return v3;
      L_13:
      L_16:
        return SentryItemType.Unknown;
    }

    public static SentryItemType[] values() {
        SentryItemType.$VALUES.clone();
        return SentryItemType[].clone(..);
    }

    public String getItemType() {
        return itemType;
    }

    public void serialize(w2 p0, r0 p1) {
        p0.z(itemType);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.SentryLevel
// ============================================================
package io.sentry;

public final class SentryLevel extends Enum {
    private static final SentryLevel[] $VALUES;
    public static final SentryLevel DEBUG;
    public static final SentryLevel ERROR;
    public static final SentryLevel FATAL;
    public static final SentryLevel INFO;
    public static final SentryLevel WARNING;

    private static SentryLevel[] $values() {
        return v0;
    }

    static <clinit>() {
        new SentryLevel("DEBUG", 0);
        DEBUG = new SentryLevel(..);
        new SentryLevel("INFO", 1);
        INFO = new SentryLevel(..);
        new SentryLevel("WARNING", 2);
        WARNING = new SentryLevel(..);
        new SentryLevel("ERROR", 3);
        ERROR = new SentryLevel(..);
        new SentryLevel("FATAL", 4);
        FATAL = new SentryLevel(..);
        SentryLevel.$values();
        $VALUES = SentryLevel.$values(..);
        return;
    }

    private SentryLevel(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static SentryLevel valueOf(String p0) {
        Enum.valueOf(SentryLevel.class, p0);
        return Enum.valueOf(..);
    }

    public static SentryLevel[] values() {
        SentryLevel.$VALUES.clone();
        return SentryLevel[].clone(..);
    }

    public void serialize(w2 p0, r0 p1) {
        Enum.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        p0.z(String.toLowerCase(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.SentryLogLevel
// ============================================================
package io.sentry;

public final class SentryLogLevel extends Enum {
    private static final SentryLogLevel[] $VALUES;
    public static final SentryLogLevel DEBUG;
    public static final SentryLogLevel ERROR;
    public static final SentryLogLevel FATAL;
    public static final SentryLogLevel INFO;
    public static final SentryLogLevel TRACE;
    public static final SentryLogLevel WARN;
    private final int severityNumber;

    private static SentryLogLevel[] $values() {
        return v0;
    }

    static <clinit>() {
        new SentryLogLevel("TRACE", 0, 1);
        TRACE = new SentryLogLevel(..);
        new SentryLogLevel("DEBUG", 1, 5);
        DEBUG = new SentryLogLevel(..);
        new SentryLogLevel("INFO", 2, 9);
        INFO = new SentryLogLevel(..);
        new SentryLogLevel("WARN", 3, 13);
        WARN = new SentryLogLevel(..);
        new SentryLogLevel("ERROR", 4, 17);
        ERROR = new SentryLogLevel(..);
        new SentryLogLevel("FATAL", 5, 21);
        FATAL = new SentryLogLevel(..);
        SentryLogLevel.$values();
        $VALUES = SentryLogLevel.$values(..);
        return;
    }

    private SentryLogLevel(String p0, int p1, int p2) {
        new Enum(p0, p1);
        severityNumber = p2;
        return;
    }

    public static SentryLogLevel valueOf(String p0) {
        Enum.valueOf(SentryLogLevel.class, p0);
        return Enum.valueOf(..);
    }

    public static SentryLogLevel[] values() {
        SentryLogLevel.$VALUES.clone();
        return SentryLogLevel[].clone(..);
    }

    public int getSeverityNumber() {
        return severityNumber;
    }

    public void serialize(w2 p0, r0 p1) {
        Enum.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        p0.z(String.toLowerCase(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.SentryOpenTelemetryMode
// ============================================================
package io.sentry;

public final class SentryOpenTelemetryMode extends Enum {
    private static final SentryOpenTelemetryMode[] $VALUES;
    public static final SentryOpenTelemetryMode AGENT;
    public static final SentryOpenTelemetryMode AGENTLESS;
    public static final SentryOpenTelemetryMode AGENTLESS_SPRING;
    public static final SentryOpenTelemetryMode AUTO;
    public static final SentryOpenTelemetryMode OFF;

    private static SentryOpenTelemetryMode[] $values() {
        return v0;
    }

    static <clinit>() {
        new SentryOpenTelemetryMode("AUTO", 0);
        AUTO = new SentryOpenTelemetryMode(..);
        new SentryOpenTelemetryMode("OFF", 1);
        OFF = new SentryOpenTelemetryMode(..);
        new SentryOpenTelemetryMode("AGENT", 2);
        AGENT = new SentryOpenTelemetryMode(..);
        new SentryOpenTelemetryMode("AGENTLESS", 3);
        AGENTLESS = new SentryOpenTelemetryMode(..);
        new SentryOpenTelemetryMode("AGENTLESS_SPRING", 4);
        AGENTLESS_SPRING = new SentryOpenTelemetryMode(..);
        SentryOpenTelemetryMode.$values();
        $VALUES = SentryOpenTelemetryMode.$values(..);
        return;
    }

    private SentryOpenTelemetryMode(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static SentryOpenTelemetryMode valueOf(String p0) {
        Enum.valueOf(SentryOpenTelemetryMode.class, p0);
        return Enum.valueOf(..);
    }

    public static SentryOpenTelemetryMode[] values() {
        SentryOpenTelemetryMode.$VALUES.clone();
        return SentryOpenTelemetryMode[].clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.ShutdownHookIntegration
// ============================================================
package io.sentry;

public final class ShutdownHookIntegration {
    public Runtime d;
    public Thread e;

    public final void K(v5 p0) {
        p0.isEnableShutdownHook();
        if (if-eqz(v5.isEnableShutdownHook(..))) goto L_44;
        new v3(3);
        e = p0;
        VarHandle.storeStoreFence();
        new Thread(new v3(..), "sentry-shutdownhook");
        e = new Thread(..);
        new q3(1);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        new q3(..).run();
        return;
        Throwable.getMessage();
        if (if-eqz(Throwable.getMessage(..))) goto L_43;
        Throwable.getMessage(..).equals("Shutdown in progress");
        if (if-nez(String.equals(..))) goto L_42;
        Throwable.getMessage(..).equals("VM already shutting down");
        if (if-eqz(String.equals(..))) goto L_43;
      L_42:
        return;
      L_43:
        throw this;
      L_44:
        String.equals(..).getLogger();
        r0.f(SentryLevel.INFO, "enableShutdownHook is disabled.", 0);
        return;
    }

    public final void close() {
        if (if-eqz(e)) goto L_25;
        d.removeShutdownHook(e);
        return;
        e.getMessage();
        if (if-eqz(Throwable.getMessage(..))) goto L_24;
        Throwable.getMessage(..).equals("Shutdown in progress");
        if (if-nez(String.equals(..))) goto L_25;
        Throwable.getMessage(..).equals("VM already shutting down");
        if (if-eqz(String.equals(..))) goto L_24;
      L_24:
        throw e;
      L_25:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.SpanStatus
// ============================================================
package io.sentry;

public final class SpanStatus extends Enum {
    private static final SpanStatus[] $VALUES;
    public static final SpanStatus ABORTED;
    public static final SpanStatus ALREADY_EXISTS;
    public static final SpanStatus CANCELLED;
    public static final SpanStatus DATA_LOSS;
    public static final SpanStatus DEADLINE_EXCEEDED;
    public static final SpanStatus FAILED_PRECONDITION;
    public static final SpanStatus INTERNAL_ERROR;
    public static final SpanStatus INVALID_ARGUMENT;
    public static final SpanStatus NOT_FOUND;
    public static final SpanStatus OK;
    public static final SpanStatus OUT_OF_RANGE;
    public static final SpanStatus PERMISSION_DENIED;
    public static final SpanStatus RESOURCE_EXHAUSTED;
    public static final SpanStatus UNAUTHENTICATED;
    public static final SpanStatus UNAVAILABLE;
    public static final SpanStatus UNIMPLEMENTED;
    public static final SpanStatus UNKNOWN;
    public static final SpanStatus UNKNOWN_ERROR;
    private final int maxHttpStatusCode;
    private final int minHttpStatusCode;

    private static SpanStatus[] $values() {
        return v0;
    }

    static <clinit>() {
        new SpanStatus("OK", 0, 0, 399);
        OK = new SpanStatus(..);
        new SpanStatus("CANCELLED", 1, 499);
        CANCELLED = new SpanStatus(..);
        new SpanStatus("INTERNAL_ERROR", 2, 500);
        INTERNAL_ERROR = new SpanStatus(..);
        new SpanStatus("UNKNOWN", 3, 500);
        UNKNOWN = new SpanStatus(..);
        new SpanStatus("UNKNOWN_ERROR", 4, 500);
        UNKNOWN_ERROR = new SpanStatus(..);
        new SpanStatus("INVALID_ARGUMENT", 5, 400);
        INVALID_ARGUMENT = new SpanStatus(..);
        new SpanStatus("DEADLINE_EXCEEDED", 6, 504);
        DEADLINE_EXCEEDED = new SpanStatus(..);
        new SpanStatus("NOT_FOUND", 7, 404);
        NOT_FOUND = new SpanStatus(..);
        new SpanStatus("ALREADY_EXISTS", 8, 409);
        ALREADY_EXISTS = new SpanStatus(..);
        new SpanStatus("PERMISSION_DENIED", 9, 403);
        PERMISSION_DENIED = new SpanStatus(..);
        new SpanStatus("RESOURCE_EXHAUSTED", 10, 429);
        RESOURCE_EXHAUSTED = new SpanStatus(..);
        new SpanStatus("FAILED_PRECONDITION", 11, 400);
        FAILED_PRECONDITION = new SpanStatus(..);
        new SpanStatus("ABORTED", 12, 409);
        ABORTED = new SpanStatus(..);
        new SpanStatus("OUT_OF_RANGE", 13, 400);
        OUT_OF_RANGE = new SpanStatus(..);
        new SpanStatus("UNIMPLEMENTED", 14, 501);
        UNIMPLEMENTED = new SpanStatus(..);
        new SpanStatus("UNAVAILABLE", 15, 503);
        UNAVAILABLE = new SpanStatus(..);
        new SpanStatus("DATA_LOSS", 16, 500);
        DATA_LOSS = new SpanStatus(..);
        new SpanStatus("UNAUTHENTICATED", 17, 401);
        UNAUTHENTICATED = new SpanStatus(..);
        SpanStatus.$values();
        $VALUES = SpanStatus.$values(..);
        return;
    }

    private SpanStatus(String p0, int p1, int p2) {
        new Enum(p0, p1);
        minHttpStatusCode = p2;
        maxHttpStatusCode = p2;
        return;
    }

    private SpanStatus(String p0, int p1, int p2, int p3) {
        new Enum(p0, p1);
        minHttpStatusCode = p2;
        maxHttpStatusCode = p3;
        return;
    }

    public static SpanStatus fromApiNameSafely(String p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.toUpperCase(Locale.ROOT);
        SpanStatus.valueOf(String.toUpperCase(..));
        return SpanStatus.valueOf(..);
        return 0;
    }

    public static SpanStatus fromHttpStatusCode(int p0) {
        SpanStatus.values();
      L_6:
        if (if-ge(0, v1)) goto L_14;
        SpanStatus.matches(p0);
        if (if-eqz(SpanStatus.matches(..))) goto L_11;
        return v3;
      L_11:
      L_14:
        return 0;
    }

    public static SpanStatus fromHttpStatusCode(Integer p0, SpanStatus p1) {
        if (if-eqz(p0)) goto L_b;
        p0.intValue();
        SpanStatus.fromHttpStatusCode(Integer.intValue(..));
      L_b:
      L_c:
        if (if-eqz(p1)) goto L_f;
        return p1;
      L_f:
        return p1;
    }

    private boolean matches(int p0) {
        if (if-lt(p0, minHttpStatusCode)) goto L_a;
        if (if-gt(p0, maxHttpStatusCode)) goto L_a;
        return 1;
      L_a:
        return 0;
    }

    public static SpanStatus valueOf(String p0) {
        Enum.valueOf(SpanStatus.class, p0);
        return Enum.valueOf(..);
    }

    public static SpanStatus[] values() {
        SpanStatus.$VALUES.clone();
        return SpanStatus[].clone(..);
    }

    public String apiName() {
        Enum.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        return String.toLowerCase(..);
    }

    public void serialize(w2 p0, r0 p1) {
        SpanStatus.apiName();
        p0.z(SpanStatus.apiName(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.SpotlightIntegration
// ============================================================
package io.sentry;

public final class SpotlightIntegration {
    public v5 d;
    public r0 e;
    public b1 i;

    public static void e(HttpURLConnection p0) {
        p0.getInputStream();
        URLConnection.getInputStream(..).close();
        p0.disconnect();
        return;
        p0.disconnect();
        throw URLConnection.getInputStream(..);
        p0.disconnect();
        return;
    }

    public static HttpURLConnection g(String p0) {
        URI.create(p0);
        URI.create(..).toURL();
        URI.toURL(..).openConnection();
        URL.openConnection(..).setReadTimeout(1000);
        URL.openConnection(..).setConnectTimeout(1000);
        URL.openConnection(..).setRequestMethod("POST");
        URL.openConnection(..).setDoOutput(1);
        URL.openConnection(..).setRequestProperty("Content-Encoding", "gzip");
        URL.openConnection(..).setRequestProperty("Content-Type", "application/x-sentry-envelope");
        URL.openConnection(..).setRequestProperty("Accept", "application/json");
        URL.openConnection(..).setRequestProperty("Connection", "close");
        URL.openConnection(..).connect();
        return URL.openConnection(..);
    }

    public final void K(v5 p0) {
        d = p0;
        p0.getLogger();
        e = v5.getLogger(..);
        p0.getBeforeEnvelopeCallback();
        if (if-nez(v5.getBeforeEnvelopeCallback(..))) goto L_30;
        p0.isEnableSpotlight();
        if (if-eqz(v5.isEnableSpotlight(..))) goto L_30;
        new t4(p0);
        i = new t4(..);
        p0.setBeforeEnvelopeCallback(this);
        e.f(SentryLevel.DEBUG, "SpotlightIntegration enabled.", 0);
        a.a("Spotlight");
        return;
      L_30:
        e.f(SentryLevel.DEBUG, "SpotlightIntegration is not enabled. BeforeEnvelopeCallback is already set or spotlight is not enabled.", 0);
        return;
    }

    public final void close() {
        i.c(0L, v2);
        if (if-eqz(d)) goto L_17;
        d.getBeforeEnvelopeCallback();
        if (if-ne(v5.getBeforeEnvelopeCallback(..), this)) goto L_17;
        d.setBeforeEnvelopeCallback(0);
      L_17:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.SynchronizedCollection
// ============================================================
package io.sentry;

abstract class SynchronizedCollection {
    private static final long serialVersionUID = 2412805092710877986L;
    public Collection d;
    public AutoClosableReentrantLock e;

    public final boolean add(Object p0) {
        e.a();
        d.add(p0);
        AutoClosableReentrantLock.a(..).close();
        return Collection.add(..);
        AutoClosableReentrantLock.a(..).close();
        Collection.add(..).addSuppressed(p0);
      L_1d:
        throw Collection.add(..);
    }

    public final boolean addAll(Collection p0) {
        e.a();
        d.addAll(p0);
        AutoClosableReentrantLock.a(..).close();
        return Collection.addAll(..);
        AutoClosableReentrantLock.a(..).close();
        Collection.addAll(..).addSuppressed(p0);
      L_1d:
        throw Collection.addAll(..);
    }

    public final void clear() {
        e.a();
        d.clear();
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        d.addSuppressed(AutoClosableReentrantLock.a(..));
      L_1c:
        throw d;
    }

    public final boolean contains(Object p0) {
        e.a();
        d.contains(p0);
        AutoClosableReentrantLock.a(..).close();
        return Collection.contains(..);
        AutoClosableReentrantLock.a(..).close();
        Collection.contains(..).addSuppressed(p0);
      L_1d:
        throw Collection.contains(..);
    }

    public final boolean containsAll(Collection p0) {
        e.a();
        d.containsAll(p0);
        AutoClosableReentrantLock.a(..).close();
        return Collection.containsAll(..);
        AutoClosableReentrantLock.a(..).close();
        Collection.containsAll(..).addSuppressed(p0);
      L_1d:
        throw Collection.containsAll(..);
    }

    public final boolean isEmpty() {
        e.a();
        d.isEmpty();
        AutoClosableReentrantLock.a(..).close();
        return Collection.isEmpty(..);
        AutoClosableReentrantLock.a(..).close();
        Collection.isEmpty(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_1d:
        throw Collection.isEmpty(..);
    }

    public final Iterator iterator() {
        d.iterator();
        return Collection.iterator(..);
    }

    public final boolean remove(Object p0) {
        e.a();
        d.remove(p0);
        AutoClosableReentrantLock.a(..).close();
        return Collection.remove(..);
        AutoClosableReentrantLock.a(..).close();
        Collection.remove(..).addSuppressed(p0);
      L_1d:
        throw Collection.remove(..);
    }

    public final boolean removeAll(Collection p0) {
        e.a();
        d.removeAll(p0);
        AutoClosableReentrantLock.a(..).close();
        return Collection.removeAll(..);
        AutoClosableReentrantLock.a(..).close();
        Collection.removeAll(..).addSuppressed(p0);
      L_1d:
        throw Collection.removeAll(..);
    }

    public final boolean retainAll(Collection p0) {
        e.a();
        d.retainAll(p0);
        AutoClosableReentrantLock.a(..).close();
        return Collection.retainAll(..);
        AutoClosableReentrantLock.a(..).close();
        Collection.retainAll(..).addSuppressed(p0);
      L_1d:
        throw Collection.retainAll(..);
    }

    public final int size() {
        e.a();
        d.size();
        AutoClosableReentrantLock.a(..).close();
        return Collection.size(..);
        AutoClosableReentrantLock.a(..).close();
        Collection.size(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_1d:
        throw Collection.size(..);
    }

    public final String toString() {
        e.a();
        d.toString();
        AutoClosableReentrantLock.a(..).close();
        return Object.toString(..);
        AutoClosableReentrantLock.a(..).close();
        Object.toString(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_1d:
        throw Object.toString(..);
    }

}


// ============================================================
// CLASS: io.sentry.SynchronizedQueue
// ============================================================
package io.sentry;

final class SynchronizedQueue extends SynchronizedCollection {
    private static final long serialVersionUID = 1L;

    public final Object element() {
        e.a();
        d.element();
        AutoClosableReentrantLock.a(..).close();
        return Queue.element(..);
        AutoClosableReentrantLock.a(..).close();
        Queue.element(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_1b:
        throw Queue.element(..);
    }

    public final boolean equals(Object p0) {
        if (if-ne(p0, this)) goto L_4;
        return 1;
      L_4:
        e.a();
        d.equals(p0);
        AutoClosableReentrantLock.a(..).close();
        return Object.equals(..);
        AutoClosableReentrantLock.a(..).close();
        Object.equals(..).addSuppressed(p0);
      L_1f:
        throw Object.equals(..);
    }

    public final int hashCode() {
        e.a();
        d.hashCode();
        AutoClosableReentrantLock.a(..).close();
        return Object.hashCode(..);
        AutoClosableReentrantLock.a(..).close();
        Object.hashCode(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_1b:
        throw Object.hashCode(..);
    }

    public final boolean offer(Object p0) {
        e.a();
        d.offer(p0);
        AutoClosableReentrantLock.a(..).close();
        return Queue.offer(..);
        AutoClosableReentrantLock.a(..).close();
        Queue.offer(..).addSuppressed(p0);
      L_1b:
        throw Queue.offer(..);
    }

    public final Object peek() {
        e.a();
        d.peek();
        AutoClosableReentrantLock.a(..).close();
        return Queue.peek(..);
        AutoClosableReentrantLock.a(..).close();
        Queue.peek(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_1b:
        throw Queue.peek(..);
    }

    public final Object poll() {
        e.a();
        d.poll();
        AutoClosableReentrantLock.a(..).close();
        return Queue.poll(..);
        AutoClosableReentrantLock.a(..).close();
        Queue.poll(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_1b:
        throw Queue.poll(..);
    }

    public final Object remove() {
        e.a();
        d.remove();
        AutoClosableReentrantLock.a(..).close();
        return Queue.remove(..);
        AutoClosableReentrantLock.a(..).close();
        Queue.remove(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_1b:
        throw Queue.remove(..);
    }

    public final Object[] toArray() {
        e.a();
        d.toArray();
        AutoClosableReentrantLock.a(..).close();
        return Collection.toArray(..);
        AutoClosableReentrantLock.a(..).close();
        Collection.toArray(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_1b:
        throw Collection.toArray(..);
    }

    public final Object[] toArray(Object[] p0) {
        e.a();
        d.toArray(p0);
        AutoClosableReentrantLock.a(..).close();
        return Collection.toArray(..);
        AutoClosableReentrantLock.a(..).close();
        Collection.toArray(..).addSuppressed(p0);
      L_1b:
        throw Collection.toArray(..);
    }

}


// ============================================================
// CLASS: io.sentry.UncaughtExceptionHandlerIntegration
// ============================================================
package io.sentry;

public final class UncaughtExceptionHandlerIntegration {
    public static final AutoClosableReentrantLock A;
    public Thread$UncaughtExceptionHandler d;
    public s3 e;
    public v5 i;
    public boolean v;
    public f2 w;

    static <clinit>() {
        new ReentrantLock();
        A = new ReentrantLock(..);
        return;
    }

    public final void K(v5 p0) {
        if (if-eqz(v)) goto L_19;
        p0.getLogger();
        r0.f(SentryLevel.ERROR, "Attempt to register a UncaughtExceptionHandlerIntegration twice.", w);
        return;
      L_19:
        v = 1;
        e = "Attempt to register a UncaughtExceptionHandlerIntegration twice.";
        i = SentryLevel.ERROR;
        SentryLevel.ERROR.getLogger();
        i.isEnableUncaughtExceptionHandler();
        Boolean.valueOf(v5.isEnableUncaughtExceptionHandler(..));
        r0.f(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration enabled: %s", v3);
        i.isEnableUncaughtExceptionHandler();
        if (if-eqz(v5.isEnableUncaughtExceptionHandler(..))) goto L_b2;
        AutoClosableReentrantLock.a();
        w.getClass();
        Thread.getDefaultUncaughtExceptionHandler();
        if (if-eqz(Thread.getDefaultUncaughtExceptionHandler(..))) goto L_90;
        i.getLogger();
        new StringBuilder("default UncaughtExceptionHandler class='");
        Object.getClass();
        Object.getClass(..).getName();
        new StringBuilder(..).append(Class.getName(..));
        new StringBuilder(..).append("'");
        new StringBuilder(..).toString();
        r0.f(SentryLevel.DEBUG, StringBuilder.toString(..), new StringBuilder(..));
        if (if-eqz(StringBuilder.toString(..))) goto L_8e;
        if (if-eqz(e)) goto L_8b;
        e.getClass();
        d = d;
      L_8b:
        d = d;
      L_8e:
        d = d;
      L_90:
        Thread.setDefaultUncaughtExceptionHandler(v5.getLogger(..));
        AutoClosableReentrantLock.a(..).close();
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration installed.", d);
        a.a("UncaughtExceptionHandler");
        return;
      L_a9:
        q.close();
        "UncaughtExceptionHandler".addSuppressed("UncaughtExceptionHandlerIntegration installed.");
      L_b1:
        throw "UncaughtExceptionHandler";
      L_b2:
        return;
    }

    public final void close() {
        AutoClosableReentrantLock.a();
        w.getClass();
        Thread.getDefaultUncaughtExceptionHandler();
        if (if-ne(this, Thread.getDefaultUncaughtExceptionHandler(..))) goto L_2b;
        Thread.setDefaultUncaughtExceptionHandler(d);
        if (if-eqz(i)) goto L_37;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration removed.", 0);
      L_2b:
        Thread.getDefaultUncaughtExceptionHandler();
        new HashSet();
        UncaughtExceptionHandlerIntegration.e(Thread.getDefaultUncaughtExceptionHandler(..), new HashSet(..));
      L_37:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_3b:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(Thread.getDefaultUncaughtExceptionHandler(..));
      L_43:
        throw v5.getLogger(..);
    }

    public final void e(Thread$UncaughtExceptionHandler p0, HashSet p1) {
        if (if-nez(p0)) goto L_15;
        if (if-eqz(i)) goto L_4d;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Found no UncaughtExceptionHandler to remove.", 0);
        return;
      L_15:
        HashSet.add(SentryLevel.DEBUG);
        if (if-nez(HashSet.add(..))) goto L_2d;
        if (if-eqz(i)) goto L_4d;
        i.getLogger();
        r0.f(SentryLevel.WARNING, "Cycle detected in UncaughtExceptionHandler chain while removing handler.", 0);
        return;
      L_2d:
        if (if-nez(HashSet.add(..))) goto L_32;
      L_32:
        if (if-ne(v5.getLogger(..), d)) goto L_4e;
        d = d;
        if (if-eqz(i)) goto L_4d;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration removed.", 0);
      L_4d:
        return;
      L_4e:
        UncaughtExceptionHandlerIntegration.e(d, "UncaughtExceptionHandlerIntegration removed.");
        return;
    }

    public final void uncaughtException(Thread p0, Throwable p1) {
        if (if-eqz(i)) goto L_cb;
        if (if-eqz(e)) goto L_cb;
        i.getLogger();
        r0.f(SentryLevel.INFO, "Uncaught exception received.", v4);
        i.getFlushTimeoutMillis();
        i.getLogger();
        new c(v5.getFlushTimeoutMillis(..), "Uncaught exception received.", v5.getLogger(..));
        new AtomicReference();
        v = new AtomicReference(..);
        VarHandle.storeStoreFence();
        new Object();
        v = Boolean.FALSE;
        d = "UncaughtExceptionHandler";
        new ExceptionMechanismException(new Object(..), p1, p0, 0);
        new q4(new ExceptionMechanismException(..));
        Y = SentryLevel.FATAL;
        e.n();
        if (if-nez(s3.n(..))) goto L_5e;
        if (if-eqz(d)) goto L_5e;
        new c(..).g(d);
      L_5e:
        a.l(new c(..));
        e.v(new q4(..), a.l(..));
        s3.v(..).equals(u.e);
        a.l(..).c(EventDropReason.class, "sentry:eventDropReason");
        if (if-eqz(u.equals(..))) goto L_82;
        Object.equals(f0.c(..));
        if (if-eqz(Object.equals(..))) goto L_a9;
      L_82:
        new c(..).d();
        if (if-nez(c.d(..))) goto L_a9;
        i.getLogger();
        r0.f(SentryLevel.WARNING, "Timed out waiting to flush event to disk before crashing. Event: %s", v1);
      L_9c:
        i.getLogger();
        r0.d(SentryLevel.ERROR, "Error sending uncaught exception to Sentry.", v5.getLogger(..));
      L_a9:
        if (if-eqz(d)) goto L_c2;
        i.getLogger();
        r0.f(SentryLevel.INFO, "Invoking inner uncaught exception handler.", 0);
        d.uncaughtException(p0, p1);
      L_c2:
        SentryLevel.INFO.isPrintUncaughtStackTrace();
        if (if-eqz(v5.isPrintUncaughtStackTrace(..))) goto L_cb;
        p1.printStackTrace();
      L_cb:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_031 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_031
package io.sentry;

public final class AppClass_031 /* orig: a */ {
    public byte[] a;
    public g0 b;
    public j4 c;
    public String d;
    public String e;
    public String f;

}


// ============================================================
// CLASS: io.sentry.AppClass_032 (orig: a0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_032
package io.sentry;

public abstract class AppClass_032 /* orig: a0 */ {
    public c0 A(c0 p0, f0 p1) {
        return p0;
    }

    public w5 e(w5 p0, f0 p1) {
        return p0;
    }

    public d5 g(d5 p0) {
        return p0;
    }

    public z4 p(z4 p0) {
        return p0;
    }

    public abstract q4 w(q4 p0, f0 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_033 (orig: a1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_033
package io.sentry;

public abstract class AppClass_033 /* orig: a1 */ {
    public abstract void a(boolean p0) {
        // native or abstract
    }

    public abstract void b(long p0) {
        // native or abstract
    }

    public abstract u c(w5 p0, w0 p1, f0 p2) {
        // native or abstract
    }

    public boolean d() {
        return 1;
    }

    public abstract void e(z4 p0, w0 p1) {
        // native or abstract
    }

    public abstract void f(d5 p0, w0 p1) {
        // native or abstract
    }

    public abstract u g(c0 p0, l6 p1, w0 p2, f0 p3, d3 p4) {
        // native or abstract
    }

    public abstract p h() {
        // native or abstract
    }

    public abstract boolean isEnabled() {
        // native or abstract
    }

    public abstract void j(f6 p0, f0 p1) {
        // native or abstract
    }

    public abstract u k(c p0, f0 p1) {
        // native or abstract
    }

    public abstract u l(q4 p0, w0 p1, f0 p2) {
        // native or abstract
    }

    public abstract u p(b3 p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_034 (orig: a2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_034
package io.sentry;

public final class AppClass_034 /* orig: a2 */ {
    public v5 d;
    public r4 e;
    public r4 i;
    public i0 v;

    public final c0 A(c0 p0, f0 p1) {
        if (if-nez(L)) goto L_8;
        L = "java";
      L_8:
        d.a(R, d);
        if (if-eqz(d.a(..))) goto L_14;
        R = d.a(..);
      L_14:
        a2.K(p0, p1);
        if (if-eqz(a2.K(..))) goto L_1d;
        a2.D(p0);
      L_1d:
        return p0;
    }

    public final void D(d4 p0) {
        if (if-nez(A)) goto L_c;
        d.getRelease();
        A = v5.getRelease(..);
      L_c:
        if (if-nez(B)) goto L_18;
        d.getEnvironment();
        B = v5.getEnvironment(..);
      L_18:
        if (if-nez(O)) goto L_24;
        d.getServerName();
        O = v5.getServerName(..);
      L_24:
        d.isAttachServerName();
        if (if-eqz(v5.isAttachServerName(..))) goto L_46;
        if (if-nez(O)) goto L_46;
        if (if-nez(v)) goto L_3a;
        i0.b();
        v = i0.b(..);
      L_3a:
        if (if-eqz(v)) goto L_46;
        i0.a();
        O = i0.a(..);
      L_46:
        if (if-nez(P)) goto L_52;
        d.getDist();
        P = v5.getDist(..);
      L_52:
        if (if-nez(i)) goto L_5e;
        d.getSdkVersion();
        i = v5.getSdkVersion(..);
      L_5e:
        if (if-nez(w)) goto L_75;
        d.getTags();
        new HashMap(v5.getTags(..));
        new HashMap(new HashMap(..));
        w = new HashMap(..);
      L_75:
        new HashMap(..).getTags();
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_81:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a9;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        w.containsKey(Map$Entry.getKey(..));
        if (if-nez(Map.containsKey(..))) goto L_81;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        p0.c(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_a9:
        if (if-nez(M)) goto L_b4;
        new Object();
        M = new Object(..);
      L_b4:
        if (if-nez(v)) goto L_c4;
        d.isSendDefaultPii();
        if (if-eqz(v5.isSendDefaultPii(..))) goto L_c4;
        v = "{{auto}}";
      L_c4:
        return;
    }

    public final boolean K(d4 p0, f0 p1) {
        a.R(p1);
        if (if-eqz(a.R(..))) goto L_8;
        return 1;
      L_8:
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", v2);
        return 0;
    }

    public final void close() {
        if (if-eqz(v)) goto L_b;
        f.shutdown();
      L_b:
        return;
    }

    public final w5 e(w5 p0, f0 p1) {
        if (if-nez(L)) goto L_8;
        L = "java";
      L_8:
        a2.K(p0, p1);
        if (if-eqz(a2.K(..))) goto L_1d;
        a2.D(p0);
        d.getSessionReplay();
        if (if-eqz(k)) goto L_1d;
        i = k;
      L_1d:
        return p0;
    }

    public final z4 p(z4 p0) {
        return p0;
    }

    public final q4 w(q4 p0, f0 p1) {
        if (if-nez(L)) goto L_a;
        L = "java";
      L_a:
        if (if-eqz(N)) goto L_33;
        i.getClass();
        new AtomicInteger(-1);
        new HashSet();
        new ArrayDeque();
        i.a(N, new AtomicInteger(..), new HashSet(..), new ArrayDeque(..), 0);
        new ArrayList(new ArrayDeque(..));
        new w1(new ArrayList(..));
        X = new w1(..);
      L_33:
        d.a(R, d);
        if (if-eqz(d.a(..))) goto L_3d;
        R = d.a(..);
      L_3d:
        d.getModulesLoader();
        a.a();
        if (if-nez(a.a(..))) goto L_48;
      L_48:
        if (if-nez(c0)) goto L_54;
        new HashMap(a.a(..));
        c0 = new HashMap(..);
      L_54:
        new HashMap(..).putAll(a.a(..));
      L_57:
        a2.K(p0, p1);
        if (if-eqz(a2.K(..))) goto L_118;
        a2.D(p0);
        if (if-eqz(W)) goto L_6a;
      L_6a:
      L_6b:
        if (if-nez(0)) goto L_118;
        p0.d();
        if (if-eqz(q4.d(..))) goto L_9f;
        q4.d(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_9f;
        q4.d(..).iterator();
      L_7e:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a0;
        ArrayList.iterator(..).next();
        if (if-eqz(A)) goto L_7e;
        if (if-eqz(v)) goto L_7e;
        if (if-nez(0)) goto L_99;
        new ArrayList();
      L_99:
        new ArrayList(..).add(v);
      L_9f:
      L_a0:
        d.isAttachThreads();
        if (if-nez(v5.isAttachThreads(..))) goto L_f3;
        p1.b("sentry:typeCheckHint");
        a.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_b6;
      L_b6:
        d.isAttachStacktrace();
        if (if-eqz(v5.isAttachStacktrace(..))) goto L_118;
        if (if-eqz(q4.d(..))) goto L_c4;
        q4.d(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_118;
      L_c4:
        p1.b("sentry:typeCheckHint");
        d.class.isInstance(f0.b(..));
        if (if-nez(Class.isInstance(..))) goto L_118;
        d.isAttachStacktrace();
        e.getClass();
        new HashMap();
        Thread.currentThread();
        Thread.currentThread(..).getStackTrace();
        new HashMap(..).put(Thread.currentThread(..), Thread.getStackTrace(..));
        e.b(new HashMap(..), 0, 0, v5.isAttachStacktrace(..));
        new w1(r4.b(..));
        W = new w1(..);
        return p0;
      L_f3:
        new w1(..).b("sentry:typeCheckHint");
        new HashMap(..).isAttachStacktrace();
        if (if-eqz(Thread.currentThread(..))) goto L_106;
        f0.b(..).c();
      L_106:
        r4.b(..).getClass();
        Thread.getAllStackTraces();
        r4.b(..).b(Thread.getAllStackTraces(..), 0, a.c(..), 1);
        new w1(r4.b(..));
        W = new w1(..);
      L_118:
        return p0;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_035 (orig: a3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_035
package io.sentry;

public final class AppClass_035 /* orig: a3 */ {
    public u a;
    public u b;
    public ConcurrentHashMap c;
    public File d;
    public double e;
    public String f;

}


// ============================================================
// CLASS: io.sentry.AppClass_036 (orig: a4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_036
package io.sentry;

public final class AppClass_036 /* orig: a4 */ {
    public String a;
    public SentryAttributeType b;
    public String c;

    public static a4 a(String p0, String p1) {
        new Object();
        a = p0;
        b = SentryAttributeType.STRING;
        c = p1;
        VarHandle.storeStoreFence();
        return new Object(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_037 (orig: a5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_037
package io.sentry;

public final class AppClass_037 /* orig: a5 */ {
    public final String d;
    public final Object e;
    public HashMap i;

    public a5(SentryAttributeType p0, Object p1) {
        p0.apiName();
        new a5(SentryAttributeType.apiName(..), p1);
        return;
    }

    public a5(String p0, Object p1) {
        new Object();
        d = p0;
        if (if-eqz(p1)) goto L_16;
        p0.equals("string");
        if (if-eqz(String.equals(..))) goto L_16;
        p1.toString();
        e = Object.toString(..);
        return;
      L_16:
        e = p1;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("type");
        p0.w(p1, d);
        p0.q("value");
        p0.w(p1, e);
        if (if-eqz(i)) goto L_37;
        i.keySet();
        Map.keySet(..).iterator();
      L_25:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_37;
        Set.iterator(..).next();
        xp5.z(i, Iterator.next(..), p0, Iterator.next(..), p1);
      L_37:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_038 (orig: a6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_038
package io.sentry;

public final class AppClass_038 /* orig: a6 */ {
    public e6 d;

    public void d(g6 p0) {
        if (if-eqz(q)) goto L_9;
        q.a(p0);
      L_9:
        if (if-eqz(h)) goto L_34;
        if (if-eqz(g)) goto L_30;
        c.listIterator();
      L_1b:
        ListIterator.hasNext();
        if (if-eqz(ListIterator.hasNext(..))) goto L_30;
        ListIterator.next();
        if (if-nez(g)) goto L_1b;
        if (if-nez(b)) goto L_1b;
        return;
      L_30:
        d.u();
        return;
      L_34:
        if (if-eqz(a)) goto L_3e;
        d.x(b, 0);
      L_3e:
        return;
    }

    public void f(w0 p0) {
        new b6(0);
        i = d;
        e = p0;
        VarHandle.storeStoreFence();
        p0.K(new b6(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_039 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_039
package io.sentry;

public abstract class AppClass_039 /* orig: b */ {
    public static final List a;

    static <clinit>() {
        Arrays.asList(v0);
        a = Arrays.asList(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_040 (orig: b0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_040
package io.sentry;

public final class AppClass_040 /* orig: b0 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_041 (orig: b1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_041
package io.sentry;

public abstract class AppClass_041 /* orig: b1 */ {
    public abstract void c(long p0) {
        // native or abstract
    }

    public abstract void g() {
        // native or abstract
    }

    public abstract boolean isClosed() {
        // native or abstract
    }

    public abstract Future k(Runnable p0, long p1) {
        // native or abstract
    }

    public abstract Future submit(Runnable p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_042 (orig: b2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_042
package io.sentry;

public final class AppClass_042 /* orig: b2 */ {
    public final int d;
    public Object e;

    public b2(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
      L_c:
        e.c();
        i.size();
        if (if-ge(ConcurrentLinkedQueue.size(..), 1000)) goto L_c;
        A.a();
        i.isEmpty();
        if (if-nez(ConcurrentLinkedQueue.isEmpty(..))) goto L_2d;
        e.d(1, 0);
      L_2d:
        B = 0;
      L_2f:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_33:
        AutoClosableReentrantLock.a(..).close();
        e.addSuppressed(AutoClosableReentrantLock.a(..));
      L_3b:
        throw e;
      L_41:
        e.c();
        i.size();
        if (if-ge(ConcurrentLinkedQueue.size(..), 100)) goto L_41;
        A.a();
        i.isEmpty();
        if (if-nez(ConcurrentLinkedQueue.isEmpty(..))) goto L_62;
        e.e(1, 0);
      L_62:
        B = 0;
      L_64:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_68:
        AutoClosableReentrantLock.a(..).close();
        e.addSuppressed(AutoClosableReentrantLock.a(..));
      L_70:
        throw e;
        e.invoke();
        return;
        e.invoke();
        return;
        e.invoke();
        return;
        e.invoke();
        return;
        e.invoke();
        return;
        e.invoke();
        return;
        e.getCacheDirPath();
        if (if-nez(v5.getCacheDirPath(..))) goto L_b9;
        e.getLogger();
        r0.f(SentryLevel.INFO, "Cache dir is not set, not moving the previous session.", 0);
      L_b9:
        v5.isEnableAutoSessionTracking();
        if (if-nez(v5.isEnableAutoSessionTracking(..))) goto L_cd;
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "Session tracking is disabled, bailing from previous session mover.", 0);
      L_cd:
        v5.getEnvelopeDiskCache();
        if (if-eqz("Session tracking is disabled, bailing from previous session mover.")) goto L_ef;
        new File(SentryLevel.DEBUG, "session.json");
        new File(SentryLevel.DEBUG, "previous_session.json");
        c.c(new File(..), new File(..));
        w.countDown();
      L_ef:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_043 (orig: b3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_043
package io.sentry;

public final class AppClass_043 /* orig: b3 */ {
    public String A;
    public String B;
    public String L;
    public String M;
    public double N;
    public final File O;
    public String P;
    public a Q;
    public ConcurrentHashMap R;
    public d d;
    public u e;
    public u i;
    public s v;
    public final Map w;

    public b3(u p0, u p1, File p2, Map p3, Double p4, String p5, v5 p6) {
        new Object();
        P = 0;
        e = p0;
        i = p1;
        O = p2;
        w = p3;
        d = 0;
        p6.getSdkVersion();
        v = v5.getSdkVersion(..);
        p6.getRelease();
        if (if-eqz(v5.getRelease(..))) goto L_21;
        p6.getRelease();
      L_21:
      L_23:
        B = "";
        p6.getEnvironment();
        L = v5.getEnvironment(..);
        A = p5;
        M = "2";
        p4.doubleValue();
        N = Double.doubleValue(..);
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
      L_4:
        if (if-nez(v0)) goto L_a;
      L_a:
        Objects.equals(d, d);
        if (if-eqz(Objects.equals(..))) goto L_86;
        Objects.equals(e, e);
        if (if-eqz(Objects.equals(..))) goto L_86;
        Objects.equals(i, i);
        if (if-eqz(Objects.equals(..))) goto L_86;
        Objects.equals(v, v);
        if (if-eqz(Objects.equals(..))) goto L_86;
        Objects.equals(w, w);
        if (if-eqz(Objects.equals(..))) goto L_86;
        Objects.equals(A, A);
        if (if-eqz(Objects.equals(..))) goto L_86;
        Objects.equals(B, B);
        if (if-eqz(Objects.equals(..))) goto L_86;
        Objects.equals(L, L);
        if (if-eqz(Objects.equals(..))) goto L_86;
        Objects.equals(M, M);
        if (if-eqz(Objects.equals(..))) goto L_86;
        Objects.equals(P, P);
        if (if-eqz(Objects.equals(..))) goto L_86;
        Objects.equals(R, R);
        if (if-eqz(Objects.equals(..))) goto L_86;
        Objects.equals(Q, Q);
        if (if-eqz(Objects.equals(..))) goto L_86;
      L_84:
        return 1;
      L_86:
        return 0;
    }

    public final int hashCode() {
        Objects.hash(v12);
        return Objects.hash(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("debug_meta");
        p0.w(p1, d);
      L_13:
        p0.q("profiler_id");
        p0.w(p1, e);
        p0.q("chunk_id");
        p0.w(p1, i);
        if (if-eqz(v)) goto L_35;
        p0.q("client_sdk");
        p0.w(p1, v);
      L_35:
        w.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_53;
        p0.t("");
        p0.q("measurements");
        p0.w(p1, w);
        p0.t(v);
      L_53:
        p0.q("platform");
        p0.w(p1, A);
        p0.q("release");
        p0.w(p1, B);
        if (if-eqz(L)) goto L_75;
        p0.q("environment");
        p0.w(p1, L);
      L_75:
        p0.q("version");
        p0.w(p1, M);
        if (if-eqz(P)) goto L_8d;
        p0.q("sampled_profile");
        p0.w(p1, P);
      L_8d:
        p0.q("timestamp");
        BigDecimal.valueOf(N, v);
        BigDecimal.valueOf(..).setScale(6, RoundingMode.DOWN);
        p0.w(p1, BigDecimal.setScale(..));
        if (if-eqz(Q)) goto L_b0;
        p0.q("profile");
        p0.w(p1, Q);
      L_b0:
        if (if-eqz(R)) goto L_ce;
        R.keySet();
        Map.keySet(..).iterator();
      L_bc:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_ce;
        Set.iterator(..).next();
        xp5.A(R, Iterator.next(..), p0, Iterator.next(..), p1);
      L_ce:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_044 (orig: b4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_044
package io.sentry;

public final class AppClass_044 /* orig: b4 */ {
    public final ConcurrentHashMap a;

    public b4(ConcurrentHashMap p0) {
        new Object();
        a = p0;
        return;
    }

    public static b4 a(a4[] p0) {
        if (if-nez(p0)) goto L_d;
        new ConcurrentHashMap();
        new b4(new ConcurrentHashMap(..));
        return new b4(..);
      L_d:
        new ConcurrentHashMap(v2);
        new b4(new ConcurrentHashMap(..));
      L_1a:
        if (if-ge(0, new ConcurrentHashMap(..))) goto L_2b;
        if (if-nez(v3)) goto L_21;
      L_21:
        a.put(a, v3);
      L_28:
      L_2b:
        return new b4(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_045 (orig: b5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_045
package io.sentry;

public final class AppClass_045 /* orig: b5 */ {
    public final List d;
    public HashMap e;

    public b5(List p0) {
        new Object();
        d = p0;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("items");
        p0.w(p1, d);
        if (if-eqz(e)) goto L_2d;
        e.keySet();
        Map.keySet(..).iterator();
      L_1b:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Set.iterator(..).next();
        xp5.z(e, Iterator.next(..), p0, Iterator.next(..), p1);
      L_2d:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_046 (orig: b6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_046
package io.sentry;

public final class AppClass_046 /* orig: b6 */ {
    public final int d;
    public Object e;
    public Object i;

    public b6(int p0) {
        d = p0;
        new Object();
        return;
    }

    public void a(k p0) {
        if (if-eqz(f)) goto L_67;
        e.F();
        e.p();
        b.toString();
        d.d("sentry-trace_id", u.toString(..));
        i.retrieveParsedDsn();
        d.d("sentry-public_key", b);
        i.getRelease();
        d.d("sentry-release", v5.getRelease(..));
        i.getEnvironment();
        d.d("sentry-environment", v5.getEnvironment(..));
        u.e.equals(w0.p(..));
        if (if-nez(u.equals(..))) goto L_53;
        w0.p(..).toString();
        d.d("sentry-replay_id", u.toString(..));
      L_53:
        d.d("sentry-transaction", 0);
        if (if-eqz(f)) goto L_5f;
        c = 0;
      L_5f:
        d.d("sentry-sampled", 0);
        f = 0;
      L_67:
        return;
    }

    public void c(h1 p0) {
        if (if-ne(p0, w)) goto L_14;
        e.A();
      L_14:
        return;
        if (if-ne(p0, i)) goto L_22;
        e.A();
      L_22:
        return;
        if (if-ne(p0, i)) goto L_30;
        e.A();
      L_30:
        return;
    }

    public Object call() {
        d.write(e);
        Integer.valueOf(e);
        return Integer.valueOf(..);
        d.read();
        e.set(FileInputStream.read(..));
        if (if-eq(FileInputStream.read(..), -1)) goto L_2e;
      L_2e:
      L_2f:
        Integer.valueOf(0);
        return Integer.valueOf(..);
        d.read(e);
        Integer.valueOf(FileInputStream.read(..));
        return Integer.valueOf(..);
    }

    public void f(w0 p0) {
        a.J(p0, e);
        b = a.J(..);
        return;
        new l41(9);
        e = i;
        i = p0;
        v = e;
        VarHandle.storeStoreFence();
        p0.K(new l41(..));
        return;
        new Object();
        d = i;
        e = p0;
        i = e;
        VarHandle.storeStoreFence();
        p0.K(new Object(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_047 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_047
package io.sentry;

public final class AppClass_047 /* orig: c */ {
    public static final pg i;
    public final ConcurrentHashMap a;
    public final AutoClosableReentrantLock b;
    public Double c;
    public Double d;
    public final String e;
    public boolean f;
    public final boolean g;
    public final r0 h;

    static <clinit>() {
        new pg(3);
        i = new pg(..);
        return;
    }

    public c(r0 p0) {
        new ConcurrentHashMap();
        new c(new ConcurrentHashMap(..), 0, 0, 0, 0, p0);
        return;
    }

    public c(ConcurrentHashMap p0, Double p1, Double p2, String p3, boolean p4, r0 p5) {
        new Object();
        new ReentrantLock();
        b = new ReentrantLock(..);
        a = p0;
        c = p1;
        d = p2;
        h = p5;
        e = p3;
        f = 1;
        g = p4;
        return;
    }

    public static c a(r0 p0, String p1) {
        new ConcurrentHashMap();
        new ArrayList();
        if (if-eqz(p1)) goto L_d3;
        p1.split(",", -1);
      L_1f:
        if (if-ge(0, v9)) goto L_c1;
        String.trim();
        String.trim(..).startsWith("sentry-");
        if (if-eqz(String.startsWith(..))) goto L_b4;
        String.indexOf("=");
        String.substring(0, String.indexOf(..));
        String.substring(..).trim();
        URLDecoder.decode(String.trim(..), "UTF-8");
        String.substring(String.indexOf(..));
        String.substring(..).trim();
        URLDecoder.decode(String.trim(..), "UTF-8");
        "sentry-sample_rate".equals(URLDecoder.decode(..));
        if (if-eqz(String.equals(..))) goto L_75;
        if (if-eqz(URLDecoder.decode(..))) goto L_72;
        Double.parseDouble(URLDecoder.decode(..));
        Double.valueOf(Double.parseDouble(..), v17);
        a.H(Double.valueOf(..), 0);
        if (if-eqz(a.H(..))) goto L_72;
        Double.valueOf(Double.parseDouble(..), v17);
      L_70:
      L_72:
      L_73:
      L_75:
        "sentry-sample_rand".equals(URLDecoder.decode(..));
        if (if-eqz(String.equals(..))) goto L_95;
        if (if-eqz(Double.valueOf(..))) goto L_92;
        Double.parseDouble(Double.valueOf(..));
        Double.valueOf(Double.parseDouble(..), v17);
        a.H(Double.valueOf(..), 0);
        if (if-eqz(a.H(..))) goto L_93;
        Double.valueOf(Double.parseDouble(..), v17);
      L_92:
      L_93:
      L_95:
        new ConcurrentHashMap(..).put(URLDecoder.decode(..), Double.valueOf(..));
      L_99:
        "sentry-sample_rand".equalsIgnoreCase(String.trim(..));
        if (if-nez(String.equalsIgnoreCase(..))) goto L_bb;
      L_a5:
        p0.b(SentryLevel.ERROR, String.equalsIgnoreCase(..), "Unable to decode baggage key value pair %s", v14);
      L_b4:
        String.trim();
        new ArrayList(..).add(String.trim(..));
      L_bb:
      L_c1:
      L_c2:
      L_c7:
        p0.b(SentryLevel.ERROR, String.trim(..), "Unable to decode baggage header %s", ArrayList.add(..));
      L_d3:
      L_d5:
        new ArrayList(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_dd;
      L_dd:
        j.c(0);
      L_e2:
        new c(new ConcurrentHashMap(..), 0, 0, j.c(..), 1, p0);
        return new c(..);
    }

    public static String c(Double p0) {
        a.H(p0, 0);
        if (if-nez(a.H(..))) goto L_9;
        return 0;
      L_9:
        c.i.get();
        ThreadLocal.get(..).format(0);
        return Format.format(..);
    }

    public final String b(String p0) {
        a.get(p0);
        return ConcurrentHashMap.get(..);
    }

    public final void d(String p0, String p1) {
        if (if-eqz(f)) goto L_f;
        if (if-nez(p1)) goto L_c;
        a.remove(p0);
        return;
      L_c:
        a.put(p0, p1);
      L_f:
        return;
    }

    public final void e(u p0, u p1, v5 p2, n6 p3, String p4, TransactionNameSource p5) {
        p0.toString();
        c.d("sentry-trace_id", u.toString(..));
        p2.retrieveParsedDsn();
        c.d("sentry-public_key", b);
        p2.getRelease();
        c.d("sentry-release", v5.getRelease(..));
        p2.getEnvironment();
        c.d("sentry-environment", v5.getEnvironment(..));
        if (if-eqz(p5)) goto L_32;
        TransactionNameSource.URL.equals(p5);
        if (if-nez(Object.equals(..))) goto L_32;
      L_32:
      L_33:
        c.d("sentry-transaction", 0);
        if (if-eqz(p1)) goto L_4b;
        u.e.equals(p1);
        if (if-nez(u.equals(..))) goto L_4b;
        p1.toString();
        c.d("sentry-replay_id", u.toString(..));
      L_4b:
        if (if-nez(p3)) goto L_4f;
      L_4f:
      L_51:
        if (if-eqz(f)) goto L_57;
        c = b;
      L_57:
        if (if-nez(p3)) goto L_5b;
      L_5b:
      L_5d:
        if (if-nez(a)) goto L_61;
      L_61:
        0.toString();
      L_65:
        c.d("sentry-sampled", Object.toString(..));
        if (if-nez(p3)) goto L_6d;
      L_6d:
      L_6f:
        if (if-eqz(f)) goto L_75;
        d = c;
      L_75:
        return;
    }

    public final l6 f() {
        c.b("sentry-trace_id");
        c.b("sentry-replay_id");
        c.b("sentry-public_key");
        if (if-eqz(c.b(..))) goto L_aa;
        if (if-eqz(c.b(..))) goto L_aa;
        new u(c.b(..));
        c.b("sentry-release");
        c.b("sentry-environment");
        c.b("sentry-user_id");
        c.b("sentry-transaction");
        c.c(c);
        c.b("sentry-sampled");
        if (if-nez(c.b(..))) goto L_46;
      L_44:
      L_46:
        new u(c.b(..));
      L_4c:
        c.c(d);
        new l6(new u(..), c.b(..), c.b(..), c.b(..), c.b(..), c.b(..), c.c(..), c.b(..), 0, c.c(..));
        new ConcurrentHashMap();
        b.a();
        a.entrySet();
        ConcurrentHashMap.entrySet(..).iterator();
      L_6a:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9b;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        b.a.contains(Map$Entry.getKey(..));
        if (if-nez(List.contains(..))) goto L_6a;
        if (if-eqz(Map$Entry.getValue(..))) goto L_6a;
        Map$Entry.getKey(..).replaceFirst("sentry-", "");
        new ConcurrentHashMap(..).put(String.replaceFirst(..), Map$Entry.getValue(..));
      L_9b:
        AutoClosableReentrantLock.a(..).close();
        O = new ConcurrentHashMap(..);
        return new l6(..);
      L_a1:
        AutoClosableReentrantLock.a(..).close();
        new ConcurrentHashMap(..).addSuppressed(new ConcurrentHashMap(..));
      L_a9:
        throw new ConcurrentHashMap(..);
      L_aa:
        return Map$Entry.getValue(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_048 (orig: c0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_048
package io.sentry;

public final class AppClass_048 /* orig: c0 */ {
    public Boolean A;
    public Boolean B;
    public Boolean C;
    public String D;
    public List E;
    public List F;
    public Boolean G;
    public Boolean H;
    public Boolean I;
    public Boolean J;
    public Boolean K;
    public Boolean L;
    public Double M;
    public String N;
    public ProfileLifecycle O;
    public m5 P;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public Boolean f;
    public Boolean g;
    public Boolean h;
    public Double i;
    public Double j;
    public SentryOptions$RequestSize k;
    public ConcurrentHashMap l;
    public t5 m;
    public CopyOnWriteArrayList n;
    public CopyOnWriteArrayList o;
    public CopyOnWriteArrayList p;
    public CopyOnWriteArrayList q;
    public String r;
    public Long s;
    public CopyOnWriteArraySet t;
    public List u;
    public Boolean v;
    public Boolean w;
    public CopyOnWriteArraySet x;
    public Boolean y;
    public Boolean z;

}


// ============================================================
// CLASS: io.sentry.AppClass_049 (orig: c1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_049
package io.sentry;

public abstract class AppClass_049 /* orig: c1 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_050 (orig: c2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_050
package io.sentry;

public final class AppClass_050 /* orig: c2 */ {
    public static final c2 a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final void a(g6 p0) {
        return;
    }

    public final List b(String p0) {
        return 0;
    }

    public final void c(g6 p0) {
        return;
    }

    public final void close() {
        return;
    }

    public final void d(e6 p0) {
        return;
    }

    public final List e(h1 p0) {
        return 0;
    }

    public final void f(String p0) {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_051 (orig: c3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_051
package io.sentry;

public final class AppClass_051 /* orig: c3 */ {
    public u d;
    public ConcurrentHashMap e;

    public c3(u p0) {
        new Object();
        d = p0;
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v0)) goto L_a;
        return 0;
      L_a:
        d.equals(d);
        return u.equals(..);
    }

    public final int hashCode() {
        Arrays.hashCode(v0);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("profiler_id");
        p0.w(p1, d);
        if (if-eqz(e)) goto L_2d;
        e.keySet();
        Map.keySet(..).iterator();
      L_1b:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Set.iterator(..).next();
        xp5.A(e, Iterator.next(..), p0, Iterator.next(..), p1);
      L_2d:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_052 (orig: c4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_052
package io.sentry;

public final class AppClass_052 /* orig: c4 */ {
    public h4 a;

    public final g4 b() {
        a.b();
        return h4.b(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_053 (orig: c5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_053
package io.sentry;

public final class AppClass_053 /* orig: c5 */ extends g4 {
    public final long d;

    public c5(long p0) {
        new Object();
        d = p0;
        return;
    }

    public final long e() {
        return d;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_054 (orig: c6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_054
package io.sentry;

public final class AppClass_054 /* orig: c6 */ extends TimerTask {
    public final int d;
    public final e6 e;

    public c6(e6 p0, int p1) {
        d = p1;
        e = p0;
        new TimerTask();
        return;
    }

    public final void run() {
        e.getStatus();
        if (if-eqz(e6.getStatus(..))) goto L_f;
      L_f:
      L_11:
        if (if-eqz(h)) goto L_19;
      L_19:
      L_1a:
        e.d(SpanStatus.DEADLINE_EXCEEDED, 0, 0);
        m.set(0);
        return;
        m.getStatus();
        if (if-eqz(e6.getStatus(..))) goto L_2b;
      L_2b:
      L_2d:
        m.o(SpanStatus.OK);
        l.set(0);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_055 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_055
package io.sentry;

public final class AppClass_055 /* orig: d */ {
    public final int a;
    public Object b;

    public d(int p0) {
        a = p0;
        new Object();
        return;
    }

    public static d i() {
        new d(7);
        new ReentrantLock();
        b = new ReentrantLock(..);
        VarHandle.storeStoreFence();
        return new d(..);
    }

    public static d j(c p0, List p1) {
        if (if-eqz(p1)) goto L_16;
        j.c(p1);
        c.a(h, j.c(..));
      L_16:
        c.a(c.a(..), 0);
      L_1a:
        new StringBuilder();
        if (if-eqz(e)) goto L_4d;
        e.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_4d;
        new StringBuilder(..).append(e);
      L_36:
        e.length();
        if (if-ge(0, String.length(..))) goto L_49;
        e.charAt(0);
        if (if-ne(String.charAt(..), 44)) goto L_46;
      L_46:
      L_49:
      L_4d:
      L_50:
        b.a();
        a.keys();
        Collections.list(ConcurrentHashMap.keys(..));
        new TreeSet(Collections.list(..));
        AutoClosableReentrantLock.a(..).close();
        new TreeSet(..).add("sentry-sample_rate");
        new TreeSet(..).add("sentry-sample_rand");
        new TreeSet(..).iterator();
      L_76:
        TreeSet.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_124;
        TreeSet.iterator(..).next();
        "sentry-sample_rate".equals(Iterator.next(..));
        if (if-eqz(String.equals(..))) goto L_93;
        c.c(c);
      L_91:
      L_93:
        "sentry-sample_rand".equals(Iterator.next(..));
        if (if-eqz(String.equals(..))) goto L_a0;
        c.c(d);
      L_a0:
        a.get(Iterator.next(..));
      L_a7:
        if (if-eqz(c.c(..))) goto L_bc;
        if (if-lt(0, 64)) goto L_bf;
        Integer.valueOf(64);
        h.f(SentryLevel.ERROR, "Not adding baggage value %s as the total number of list members would exceed the maximum of %s.", v0);
      L_bc:
      L_bf:
        URLEncoder.encode("Not adding baggage value %s as the total number of list members would exceed the maximum of %s.", "UTF-8");
        URLEncoder.encode(..).replaceAll("\\+", "%20");
        URLEncoder.encode(SentryLevel.ERROR, "UTF-8");
        URLEncoder.encode(..).replaceAll("\\+", "%20");
        new StringBuilder();
        new StringBuilder(..).append("");
        new StringBuilder(..).append(String.replaceAll(..));
        new StringBuilder(..).append("=");
        new StringBuilder(..).append(String.replaceAll(..));
        new StringBuilder(..).toString();
        StringBuilder.toString(..).length();
        new StringBuilder(..).length();
        if (if-le(StringBuilder.length(..), 8192)) goto L_107;
        Integer.valueOf(8192);
        h.f(SentryLevel.ERROR, "Not adding baggage value %s as the total header value length would exceed the maximum of %s.", v1);
      L_107:
        new StringBuilder(..).append(SentryLevel.ERROR);
      L_111:
        h.b(SentryLevel.ERROR, SentryLevel.ERROR, "Unable to encode baggage key value pair (key=%s,value=%s).", StringBuilder.append(..));
      L_11c:
      L_124:
        new StringBuilder(..).toString();
        StringBuilder.toString(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_131;
        return 0;
      L_131:
        new d(0);
        b = StringBuilder.toString(..);
        VarHandle.storeStoreFence();
        return new d(..);
        "sentry-sample_rate".close();
        StringBuilder.toString(..).addSuppressed(StringBuilder.toString(..));
      L_147:
        throw StringBuilder.toString(..);
    }

    public int a(int p0) {
        b.getLineTop(p0);
        return Layout.getLineTop(..);
    }

    public float b(int p0, int p1) {
        b.getPrimaryHorizontal(p1);
        return Layout.getPrimaryHorizontal(..);
    }

    public int c(int p0) {
        b.getLineStart(p0);
        return Layout.getLineStart(..);
    }

    public b clone() {
        d.i();
        return d.i(..);
    }

    public Object clone() {
        Object.clone();
        return Object.clone(..);
        d.i();
        return d.i(..);
    }

    public int d() {
        b.getLineCount();
        return Layout.getLineCount(..);
    }

    public Integer e() {
        b.getText();
        if (if-nez(Layout.getText(..))) goto L_e;
      L_e:
        b.getText();
        Layout.getText(..).getClass();
        b.getText();
        Layout.getText(..).length();
        Layout.getText(..).getSpans(0, CharSequence.length(..), ForegroundColorSpan.class);
        Spanned.getSpans(..).getClass();
      L_2f:
        if (if-ge(0, CharSequence.length(..))) goto L_62;
        b.getText();
        Layout.getText(..).getClass();
        Layout.getText(..).getSpanStart(v6);
        b.getText();
        Layout.getText(..).getClass();
        Layout.getText(..).getSpanEnd(v6);
        if (if-eq(Spanned.getSpanStart(..), -1)) goto L_5f;
        if (if-ne(Spanned.getSpanEnd(..), -1)) goto L_53;
      L_53:
        if (if-le(Spanned.getSpanEnd(..), 0x80000000)) goto L_5f;
        ForegroundColorSpan.getForegroundColor();
        Integer.valueOf(ForegroundColorSpan.getForegroundColor(..));
      L_5f:
      L_62:
        if (if-eqz(Integer.valueOf(..))) goto L_70;
        Integer.valueOf(..).intValue();
        Integer.valueOf(Integer.intValue(..));
        return Integer.valueOf(..);
      L_70:
        return 0;
    }

    public int f(int p0) {
        b.getLineVisibleEnd(p0);
        return Layout.getLineVisibleEnd(..);
    }

    public int g(int p0) {
        b.getEllipsisCount(p0);
        return Layout.getEllipsisCount(..);
    }

    public int h(int p0) {
        b.getLineBottom(p0);
        return Layout.getLineBottom(..);
    }

    public Serializable k(a p0, int p1) {
        if (if-eqz(b)) goto L_a;
        return 0;
      L_a:
        if (if-lt(p1, 100)) goto L_12;
        a = 1;
        return 0;
      L_12:
        p0.K0();
        a.K0(..).ordinal();
        b = 1;
        return 0;
        p0.G0();
        return 0;
        p0.P();
        Boolean.valueOf(a.P(..));
        return Boolean.valueOf(..);
        p0.Q();
        Double.valueOf(a.Q(..), p0);
        return Double.valueOf(..);
        p0.I0();
        return a.I0(..);
        new ArrayList();
        p0.e();
      L_47:
        p0.L();
        if (if-eqz(a.L(..))) goto L_5b;
        if (if-nez(b)) goto L_5b;
        a.I0(..).k(p0, b);
        new ArrayList(..).add(d.k(..));
      L_5b:
        p0.A();
        return new ArrayList(..);
        b = 1;
        return new ArrayList(..);
        new LinkedHashMap();
        p0.g();
      L_6a:
        p0.L();
        if (if-eqz(a.L(..))) goto L_82;
        if (if-nez(b)) goto L_82;
        p0.q0();
        a.I0(..).k(p0, v5);
        new LinkedHashMap(..).put(a.q0(..), d.k(..));
      L_82:
        p0.D();
        return new LinkedHashMap(..);
        b = 1;
        return new LinkedHashMap(..);
        b = 1;
        return 0;
    }

    public void l(c p0, r0 p1, Object p2) {
        if (if-nez(p2)) goto L_a;
        e.w();
        return;
      L_a:
        if (if-eqz(v1)) goto L_1c;
        p2.charValue();
        Character.toString(Character.charValue(..));
        p0.z(Character.toString(..));
        return;
      L_1c:
        if (if-eqz(v1)) goto L_26;
        p0.z(p2);
        return;
      L_26:
        if (if-eqz(v1)) goto L_34;
        p2.booleanValue();
        p0.A(Boolean.booleanValue(..));
        return;
      L_34:
        if (if-eqz(v1)) goto L_3e;
        p0.y(p2);
        return;
      L_3e:
        if (if-eqz(v1)) goto L_5a;
        a.B(p2);
        p0.z(a.B(..));
        p1.d(SentryLevel.ERROR, "Error when serializing Date", a.B(..));
        e.w();
      L_5a:
        if (if-eqz(v1)) goto L_76;
        "Error when serializing Date".getID();
        SentryLevel.ERROR.z(TimeZone.getID(..));
        p1.d(SentryLevel.ERROR, "Error when serializing TimeZone", TimeZone.getID(..));
        e.w();
      L_76:
        if (if-eqz(e)) goto L_80;
        "Error when serializing TimeZone".serialize(SentryLevel.ERROR, p1);
        return;
      L_80:
        if (if-eqz(e)) goto L_8a;
        TimeZone.getID(..).m(SentryLevel.ERROR, p1, "Error when serializing TimeZone");
        return;
      L_8a:
        if (if-eqz(e)) goto L_aa;
        new ArrayList(v2);
      L_98:
        if (if-ge(0, v2)) goto L_a6;
        Boolean.valueOf(v3);
        new ArrayList(..).add(Boolean.valueOf(..));
      L_a6:
        TimeZone.getID(..).m(SentryLevel.ERROR, p1, new ArrayList(..));
        return;
      L_aa:
        if (if-eqz(new ArrayList(..))) goto L_c9;
        new ArrayList(v2);
      L_b7:
        if (if-ge(0, v2)) goto L_c5;
        Byte.valueOf(Boolean.valueOf(..));
        new ArrayList(..).add(Byte.valueOf(..));
      L_c5:
        TimeZone.getID(..).m(SentryLevel.ERROR, p1, new ArrayList(..));
        return;
      L_c9:
        if (if-eqz(new ArrayList(..))) goto L_e8;
        new ArrayList(v2);
      L_d6:
        if (if-ge(0, v2)) goto L_e4;
        Short.valueOf(Byte.valueOf(..));
        new ArrayList(..).add(Short.valueOf(..));
      L_e4:
        TimeZone.getID(..).m(SentryLevel.ERROR, p1, new ArrayList(..));
        return;
      L_e8:
        if (if-eqz(new ArrayList(..))) goto L_107;
        new ArrayList(v2);
      L_f5:
        if (if-ge(0, v2)) goto L_103;
        Character.valueOf(Short.valueOf(..));
        new ArrayList(..).add(Character.valueOf(..));
      L_103:
        TimeZone.getID(..).m(SentryLevel.ERROR, p1, new ArrayList(..));
        return;
      L_107:
        if (if-eqz(new ArrayList(..))) goto L_126;
        new ArrayList(v2);
      L_114:
        if (if-ge(0, v2)) goto L_122;
        Integer.valueOf(Character.valueOf(..));
        new ArrayList(..).add(Integer.valueOf(..));
      L_122:
        TimeZone.getID(..).m(SentryLevel.ERROR, p1, new ArrayList(..));
        return;
      L_126:
        if (if-eqz(new ArrayList(..))) goto L_145;
        new ArrayList(v2);
      L_133:
        if (if-ge(0, v2)) goto L_141;
        Long.valueOf(Integer.valueOf(..), v4);
        new ArrayList(..).add(Long.valueOf(..));
      L_141:
        TimeZone.getID(..).m(SentryLevel.ERROR, p1, new ArrayList(..));
        return;
      L_145:
        if (if-eqz(new ArrayList(..))) goto L_164;
        new ArrayList(v2);
      L_152:
        if (if-ge(0, v2)) goto L_160;
        Float.valueOf(Long.valueOf(..));
        new ArrayList(..).add(Float.valueOf(..));
      L_160:
        TimeZone.getID(..).m(SentryLevel.ERROR, p1, new ArrayList(..));
        return;
      L_164:
        if (if-eqz(new ArrayList(..))) goto L_183;
        new ArrayList(v2);
      L_171:
        if (if-ge(0, v2)) goto L_17f;
        Double.valueOf(Float.valueOf(..), v4);
        new ArrayList(..).add(Double.valueOf(..));
      L_17f:
        TimeZone.getID(..).m(SentryLevel.ERROR, p1, new ArrayList(..));
        return;
      L_183:
        "Error when serializing TimeZone".getClass();
        Object.getClass(..).isArray();
        if (if-eqz(Class.isArray(..))) goto L_197;
        Arrays.asList("Error when serializing TimeZone");
        TimeZone.getID(..).m(SentryLevel.ERROR, p1, Arrays.asList(..));
        return;
      L_197:
        if (if-eqz(Class.isArray(..))) goto L_1a1;
        TimeZone.getID(..).n(SentryLevel.ERROR, p1, Arrays.asList(..));
        return;
      L_1a1:
        if (if-eqz(Class.isArray(..))) goto L_1ad;
        Arrays.asList(..).toString();
        SentryLevel.ERROR.z(Object.toString(..));
        return;
      L_1ad:
        if (if-eqz(Class.isArray(..))) goto L_1d2;
        Arrays.asList(..).length();
        new ArrayList(AtomicIntegerArray.length(..));
      L_1be:
        if (if-ge(0, AtomicIntegerArray.length(..))) goto L_1ce;
        Arrays.asList(..).get(0);
        Integer.valueOf(AtomicIntegerArray.get(..));
        new ArrayList(..).add(Integer.valueOf(..));
      L_1ce:
        Object.toString(..).m(SentryLevel.ERROR, p1, new ArrayList(..));
        return;
      L_1d2:
        if (if-eqz(AtomicIntegerArray.length(..))) goto L_1e0;
        Arrays.asList(..).get();
        SentryLevel.ERROR.A(AtomicBoolean.get(..));
        return;
      L_1e0:
        if (if-eqz(AtomicIntegerArray.length(..))) goto L_1ec;
        Arrays.asList(..).toString();
        SentryLevel.ERROR.z(Object.toString(..));
        return;
      L_1ec:
        if (if-eqz(AtomicIntegerArray.length(..))) goto L_1f8;
        Arrays.asList(..).toString();
        SentryLevel.ERROR.z(Object.toString(..));
        return;
      L_1f8:
        if (if-eqz(AtomicIntegerArray.length(..))) goto L_204;
        Arrays.asList(..).toString();
        SentryLevel.ERROR.z(Object.toString(..));
        return;
      L_204:
        if (if-eqz(AtomicIntegerArray.length(..))) goto L_210;
        Arrays.asList(..).toString();
        SentryLevel.ERROR.z(Object.toString(..));
        return;
      L_210:
        if (if-eqz(AtomicIntegerArray.length(..))) goto L_21e;
        c.b(Arrays.asList(..));
        Object.toString(..).n(SentryLevel.ERROR, p1, c.b(..));
        return;
      L_21e:
        c.b(..).getClass();
        Object.getClass(..).isEnum();
        if (if-eqz(Class.isEnum(..))) goto L_230;
        c.b(..).toString();
        SentryLevel.ERROR.z(Object.toString(..));
        return;
      L_230:
        b.k(p1, c.b(..));
        Object.toString(..).l(SentryLevel.ERROR, p1, q47.k(..));
        return;
        p1.d(SentryLevel.ERROR, "Failed serializing unknown object.", Object.toString(..));
        SentryLevel.ERROR.z("[OBJECT]");
      L_249:
        return;
    }

    public void m(c p0, r0 p1, Collection p2) {
        e.K();
        e.e();
        if (if-ne(i, v3)) goto L_19;
        Arrays.copyOf(e, i);
        e = Arrays.copyOf(..);
      L_19:
        i = v3;
        d.write(91);
        p2.iterator();
      L_2f:
        Collection.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        Collection.iterator(..).next();
        d.l(p0, p1, Iterator.next(..));
      L_3d:
        e.g(93, 1, 2);
        return;
    }

    public void n(c p0, r0 p1, Map p2) {
        p0.k();
        p2.keySet();
        Map.keySet(..).iterator();
      L_b:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_27;
        Set.iterator(..).next();
        if (if-eqz(v2)) goto L_b;
        p0.q(Iterator.next(..));
        p2.get(Iterator.next(..));
        d.l(p0, p1, Map.get(..));
      L_27:
        p0.m();
        return;
    }

    public g o() {
        b.a();
        AutoClosableReentrantLock.a(..).close();
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_056 (orig: d0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_056
package io.sentry;

public final class AppClass_056 /* orig: d0 */ {
    public final String a;
    public final Pattern b;

    public d0(String p0) {
        new Object();
        a = p0;
        Pattern.compile(p0);
        y3.e();
        y3.e(..).m();
        y0.m(..).getLogger();
        r0.f(SentryLevel.DEBUG, "Only using filter string for String comparison as it could not be parsed as regex: %s", v4);
      L_22:
        b = 0;
        return;
    }

    public final boolean equals(Object p0) {
        if (if-eqz(p0)) goto L_16;
        p0.getClass();
        if (if-eq(d0.class, Object.getClass(..))) goto L_b;
      L_b:
        Objects.equals(a, a);
        return Objects.equals(..);
      L_16:
        return 0;
    }

    public final int hashCode() {
        Objects.hash(v0);
        return Objects.hash(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_057 (orig: d1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_057
package io.sentry;

public abstract class AppClass_057 /* orig: d1 */ {
    public abstract void a(Writer p0, Object p1) {
        // native or abstract
    }

    public abstract String b(ConcurrentHashMap p0) {
        // native or abstract
    }

    public abstract c c(BufferedInputStream p0) {
        // native or abstract
    }

    public abstract void d(c p0, OutputStream p1) {
        // native or abstract
    }

    public abstract Object e(Reader p0, Class p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_058 (orig: d2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_058
package io.sentry;

public final class AppClass_058 /* orig: d2 */ {
    public final IConnectionStatusProvider$ConnectionStatus I() {
        return IConnectionStatusProvider$ConnectionStatus.UNKNOWN;
    }

    public final void close() {
        return;
    }

    public final boolean o0(l0 p0) {
        return 0;
    }

    public final void t0(l0 p0) {
        return;
    }

    public final String u() {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_059 (orig: d3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_059
package io.sentry;

public final class AppClass_059 /* orig: d3 */ {
    public String A;
    public String B;
    public String L;
    public String M;
    public boolean N;
    public String O;
    public List P;
    public String Q;
    public String R;
    public String S;
    public final ArrayList T;
    public String U;
    public String V;
    public String W;
    public String X;
    public String Y;
    public String Z;
    public String a0;
    public String b0;
    public String c0;
    public final File d;
    public Date d0;
    public final Callable e;
    public final Map e0;
    public String f0;
    public ConcurrentHashMap g0;
    public int i;
    public String v;
    public String w;

    public d3(File p0, Date p1, ArrayList p2, String p3, String p4, String p5, String p6, int p7, String p8, Callable p9, String p10, String p11, String p12, Boolean p13, String p14, String p15, String p16, String p17, String p18, Map p19) {
        new Object();
        new ArrayList();
        P = new ArrayList(..);
        f0 = 0;
        d = p0;
        d0 = p1;
        O = p8;
        e = p9;
        i = p7;
        Locale.getDefault();
        Locale.getDefault(..).toString();
        v = Locale.toString(..);
        if (if-eqz(p10)) goto L_28;
      L_28:
      L_29:
        w = "";
        if (if-eqz(p11)) goto L_2e;
      L_2e:
      L_2f:
        A = "";
        if (if-eqz(p12)) goto L_35;
      L_35:
      L_36:
        M = "";
        if (if-eqz(p13)) goto L_3f;
        p13.booleanValue();
      L_3f:
      L_40:
        N = 0;
        if (if-eqz(p14)) goto L_47;
      L_47:
      L_49:
        Q = "0";
        B = "";
        L = "android";
        R = "android";
        if (if-eqz(p15)) goto L_58;
      L_58:
      L_59:
        S = "";
        T = p2;
        p3.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_65;
      L_65:
        U = "unknown";
        V = p6;
        W = "";
        if (if-eqz(p16)) goto L_6f;
      L_6f:
        X = p16;
        Y = p4;
        Z = p5;
        a.t();
        a0 = a.t(..);
        if (if-eqz(p17)) goto L_80;
      L_80:
      L_82:
        b0 = "production";
        c0 = p18;
        p18.equals("normal");
        if (if-nez(String.equals(..))) goto L_a5;
        c0.equals("timeout");
        if (if-nez(String.equals(..))) goto L_a5;
        c0.equals("backgrounded");
        if (if-eqz(String.equals(..))) goto L_a3;
      L_a3:
        c0 = "normal";
      L_a5:
        e0 = p19;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("android_api_level");
        Integer.valueOf(i);
        p0.w(p1, Integer.valueOf(..));
        p0.q("device_locale");
        p0.w(p1, v);
        p0.q("device_manufacturer");
        p0.z(w);
        p0.q("device_model");
        p0.z(A);
        p0.q("device_os_build_number");
        p0.z(B);
        p0.q("device_os_name");
        p0.z(L);
        p0.q("device_os_version");
        p0.z(M);
        p0.q("device_is_emulator");
        p0.A(N);
        p0.q("architecture");
        p0.w(p1, O);
        p0.q("device_cpu_frequencies");
        p0.w(p1, P);
        p0.q("device_physical_memory_bytes");
        p0.z(Q);
        p0.q("platform");
        p0.z(R);
        p0.q("build_id");
        p0.z(S);
        p0.q("transaction_name");
        p0.z(U);
        p0.q("duration_ns");
        p0.z(V);
        p0.q("version_name");
        p0.z(X);
        p0.q("version_code");
        p0.z(W);
        T.isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_c3;
        p0.q("transactions");
        p0.w(p1, T);
      L_c3:
        p0.q("transaction_id");
        p0.z(Y);
        p0.q("trace_id");
        p0.z(Z);
        p0.q("profile_id");
        p0.z(a0);
        p0.q("environment");
        p0.z(b0);
        p0.q("truncation_reason");
        p0.z(c0);
        if (if-eqz(f0)) goto L_103;
        p0.q("sampled_profile");
        p0.z(f0);
      L_103:
        p0.t("");
        p0.q("measurements");
        p0.w(p1, e0);
        p0.t(v);
        p0.q("timestamp");
        p0.w(p1, d0);
        if (if-eqz(g0)) goto L_143;
        g0.keySet();
        Map.keySet(..).iterator();
      L_131:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_143;
        Set.iterator(..).next();
        xp5.A(g0, Iterator.next(..), p0, Iterator.next(..), p1);
      L_143:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_060 (orig: d4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_060
package io.sentry;

public abstract class AppClass_060 /* orig: d4 */ {
    public String A;
    public String B;
    public String L;
    public f0 M;
    public Throwable N;
    public String O;
    public String P;
    public List Q;
    public d R;
    public AbstractMap S;
    public u d;
    public final c e;
    public s i;
    public o v;
    public AbstractMap w;

    public d4() {
        new u();
        new d4(new u(..));
        return;
    }

    public d4(u p0) {
        new Object();
        new c();
        e = new c(..);
        d = p0;
        return;
    }

    public final Throwable a() {
        if (if-eqz(v0)) goto L_a;
      L_a:
        return e;
    }

    public final void b(Object p0, String p1) {
        if (if-nez(S)) goto L_b;
        new HashMap();
        S = new HashMap(..);
      L_b:
        S.put(p1, p0);
        return;
    }

    public final void c(String p0, String p1) {
        if (if-nez(w)) goto L_b;
        new HashMap();
        w = new HashMap(..);
      L_b:
        if (if-nez(p0)) goto L_e;
      L_e:
        if (if-nez(p1)) goto L_18;
        if (if-eqz(w)) goto L_17;
        w.remove(p0);
      L_17:
        return;
      L_18:
        w.put(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_061 (orig: d5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_061
package io.sentry;

public final class AppClass_061 /* orig: d5 */ {
    public final String A;
    public final Double B;
    public Map L;
    public HashMap M;
    public final u d;
    public k6 e;
    public final Double i;
    public final String v;
    public String w;

    public d5(u p0, Double p1, String p2, String p3, Double p4) {
        new Object();
        d = p0;
        i = p1;
        v = p2;
        A = p3;
        B = p4;
        return;
    }

    public final void a(String p0, a5 p1) {
        if (if-nez(L)) goto L_b;
        new HashMap();
        L = new HashMap(..);
      L_b:
        L.put(p0, p1);
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("timestamp");
        a.o(i);
        p0.w(p1, a.o(..));
        p0.q("type");
        p0.z(A);
        p0.q("name");
        p0.z(v);
        p0.q("value");
        p0.y(B);
        p0.q("trace_id");
        p0.w(p1, d);
        if (if-eqz(e)) goto L_49;
        p0.q("span_id");
        p0.w(p1, e);
      L_49:
        if (if-eqz(w)) goto L_57;
        p0.q("unit");
        p0.w(p1, w);
      L_57:
        if (if-eqz(L)) goto L_65;
        p0.q("attributes");
        p0.w(p1, L);
      L_65:
        if (if-eqz(M)) goto L_83;
        M.keySet();
        Map.keySet(..).iterator();
      L_71:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_83;
        Set.iterator(..).next();
        xp5.z(M, Iterator.next(..), p0, Iterator.next(..), p1);
      L_83:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_062 (orig: d6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_062
package io.sentry;

public final class AppClass_062 /* orig: d6 */ {
    public static final d6 c;
    public final boolean a;
    public final SpanStatus b;

    static <clinit>() {
        new d6(0, 0);
        c = new d6(..);
        return;
    }

    public d6(boolean p0, SpanStatus p1) {
        new Object();
        a = p0;
        b = p1;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_063 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_063
package io.sentry;

public final class AppClass_063 /* orig: e */ {
    public final int a;

    public e(int p0) {
        a = p0;
        new Object();
        return;
    }

    public static h6 b(x1 p0, r0 p1) {
        p0.g();
      L_d:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_f4;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
        x1.H0(..).equals("trace_id");
        if (if-nez(String.equals(..))) goto L_30;
      L_30:
        x1.H0(..).equals("tags");
        if (if-nez(String.equals(..))) goto L_3d;
      L_3d:
        x1.H0(..).equals("data");
        if (if-nez(String.equals(..))) goto L_48;
      L_48:
        x1.H0(..).equals("op");
        if (if-nez(String.equals(..))) goto L_53;
      L_53:
        x1.H0(..).equals("status");
        if (if-nez(String.equals(..))) goto L_5e;
      L_5e:
        x1.H0(..).equals("origin");
        if (if-nez(String.equals(..))) goto L_69;
      L_69:
        x1.H0(..).equals("description");
        if (if-nez(String.equals(..))) goto L_74;
      L_74:
        x1.H0(..).equals("parent_span_id");
        if (if-nez(String.equals(..))) goto L_7f;
      L_7f:
        x1.H0(..).equals("span_id");
        if (if-nez(String.equals(..))) goto L_8a;
      L_8a:
      L_8b:
        if (if-nez(0)) goto L_95;
        new ConcurrentHashMap();
      L_95:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        p0.K0();
        new u(x1.K0(..));
        p0.I0();
        a.K(x1.I0(..));
        p0.I0();
        p0.K0();
        new e(24);
        p0.J0(p1, new e(..));
        p0.K0();
        p0.K0();
        new e(23);
        p0.J0(p1, new e(..));
        p0.K0();
        new k6(x1.K0(..));
      L_f4:
        if (if-eqz(new u(..))) goto L_122;
        if (if-eqz(new k6(..))) goto L_115;
        if (if-nez(x1.K0(..))) goto L_fc;
      L_fc:
        new h6(new u(..), new k6(..), "", x1.J0(..));
        A = x1.K0(..);
        B = x1.J0(..);
        M = x1.K0(..);
        if (if-eqz(a.K(..))) goto L_10b;
        L = a.K(..);
      L_10b:
        if (if-eqz(x1.I0(..))) goto L_10f;
        N = x1.I0(..);
      L_10f:
        O = new ConcurrentHashMap(..);
        p0.w();
        return new h6(..);
      L_115:
        new IllegalStateException("Missing required field \"span_id\"");
        new h6(..).d(SentryLevel.ERROR, "Missing required field \"span_id\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
      L_122:
        new IllegalStateException("Missing required field \"trace_id\"");
        new h6(..).d(SentryLevel.ERROR, "Missing required field \"trace_id\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
    }

    private final Object c(x1 p0, r0 p1) {
        p0.g();
        a.v();
        new ConcurrentHashMap();
      L_13:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_d1;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
        x1.H0(..).equals("message");
        if (if-nez(String.equals(..))) goto L_35;
      L_35:
        x1.H0(..).equals("level");
        if (if-nez(String.equals(..))) goto L_40;
      L_40:
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_4b;
      L_4b:
        x1.H0(..).equals("category");
        if (if-nez(String.equals(..))) goto L_56;
      L_56:
        x1.H0(..).equals("type");
        if (if-nez(String.equals(..))) goto L_61;
      L_61:
        x1.H0(..).equals("data");
        if (if-nez(String.equals(..))) goto L_6c;
      L_6c:
        x1.H0(..).equals("origin");
        if (if-nez(String.equals(..))) goto L_77;
      L_77:
      L_78:
        if (if-nez(0)) goto L_82;
        new ConcurrentHashMap();
      L_82:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        p0.L0();
        p0.K0();
        x1.K0(..).toUpperCase(Locale.ROOT);
        SentryLevel.valueOf(String.toUpperCase(..));
        p1.b(SentryLevel.ERROR, String.toUpperCase(..), "Error when deserializing SentryLevel", 0);
        p0.K(p1);
        if (if-eqz(x1.K(..))) goto L_13;
        p0.L0();
        p0.L0();
        p0.I0();
        a.K(x1.I0(..));
        if (if-eqz(a.K(..))) goto L_13;
        p0.L0();
      L_d1:
        new Object();
        new ConcurrentHashMap();
        A = new ConcurrentHashMap(..);
        System.nanoTime();
        Long.valueOf(System.nanoTime(..), SentryLevel.ERROR);
        i = Long.valueOf(..);
        e = x1.K(..);
        d = 0;
        v = x1.L0(..);
        w = x1.L0(..);
        A = a.K(..);
        B = x1.L0(..);
        L = x1.L0(..);
        M = SentryLevel.valueOf(..);
        N = new ConcurrentHashMap(..);
        p0.w();
        return new Object(..);
    }

    private final Object d(x1 p0, r0 p1) {
        p0.g();
        new File("dummy");
        new HashMap();
        Double.valueOf(0L, v6);
        v5.empty();
        new b3(u.e, u.e, new File(..), new HashMap(..), Double.valueOf(..), "android", v5.empty(..));
      L_24:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_189;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
        x1.H0(..).equals("chunk_id");
        if (if-nez(String.equals(..))) goto L_4b;
      L_4b:
        x1.H0(..).equals("sampled_profile");
        if (if-nez(String.equals(..))) goto L_59;
      L_59:
        x1.H0(..).equals("platform");
        if (if-nez(String.equals(..))) goto L_67;
      L_67:
        x1.H0(..).equals("client_sdk");
        if (if-nez(String.equals(..))) goto L_75;
      L_75:
        x1.H0(..).equals("release");
        if (if-nez(String.equals(..))) goto L_81;
      L_81:
        x1.H0(..).equals("version");
        if (if-nez(String.equals(..))) goto L_8c;
      L_8c:
        x1.H0(..).equals("profiler_id");
        if (if-nez(String.equals(..))) goto L_97;
      L_97:
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_a2;
      L_a2:
        x1.H0(..).equals("environment");
        if (if-nez(String.equals(..))) goto L_ad;
      L_ad:
        x1.H0(..).equals("profile");
        if (if-nez(String.equals(..))) goto L_b8;
      L_b8:
        x1.H0(..).equals("measurements");
        if (if-nez(String.equals(..))) goto L_c3;
      L_c3:
        x1.H0(..).equals("debug_meta");
        if (if-nez(String.equals(..))) goto L_ce;
      L_ce:
      L_cf:
        if (if-nez(0)) goto L_db;
        new ConcurrentHashMap();
      L_db:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        new a(23);
        p0.J0(p1, new a(..));
        if (if-eqz(x1.J0(..))) goto L_24;
        i = x1.J0(..);
        p0.L0();
        if (if-eqz(x1.L0(..))) goto L_24;
        P = x1.L0(..);
        p0.L0();
        if (if-eqz(x1.L0(..))) goto L_24;
        A = x1.L0(..);
        new a(21);
        p0.J0(p1, new a(..));
        if (if-eqz(x1.J0(..))) goto L_24;
        v = x1.J0(..);
        p0.L0();
        if (if-eqz(x1.L0(..))) goto L_24;
        B = x1.L0(..);
        p0.L0();
        if (if-eqz(x1.L0(..))) goto L_24;
        M = x1.L0(..);
        new a(21);
        p0.J0(p1, new a(..));
        if (if-eqz(x1.J0(..))) goto L_24;
        e = x1.J0(..);
        p0.N();
        if (if-eqz(x1.N(..))) goto L_24;
        x1.N(..).doubleValue();
        N = Double.doubleValue(..);
        p0.L0();
        if (if-eqz(x1.L0(..))) goto L_24;
        L = x1.L0(..);
        new a0(5);
        p0.J0(p1, new a0(..));
        if (if-eqz(x1.J0(..))) goto L_24;
        Q = x1.J0(..);
        new a(2);
        p0.G0(p1, new a(..));
        if (if-eqz(x1.G0(..))) goto L_24;
        w.putAll(x1.G0(..));
        new a(8);
        p0.J0(p1, new a(..));
        if (if-eqz(x1.J0(..))) goto L_24;
        d = x1.J0(..);
      L_189:
        R = new ConcurrentHashMap(..);
        p0.w();
        return new b3(..);
    }

    public static IllegalStateException e(r0 p0, String p1) {
        db0.j("Missing required field \"", p1, "\"");
        new IllegalStateException(db0.j(..));
        p0.d(SentryLevel.ERROR, db0.j(..), new IllegalStateException(..));
        return new IllegalStateException(..);
    }

    public static IllegalStateException f(r0 p0, String p1) {
        db0.j("Missing required field \"", p1, "\"");
        new IllegalStateException(db0.j(..));
        p0.d(SentryLevel.ERROR, db0.j(..), new IllegalStateException(..));
        return new IllegalStateException(..);
    }

    public final Object a(x1 p0, r0 p1) {
        p0.g();
      L_2c:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_95;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_42:
        x1.H0(..).equals("event_id");
        if (if-nez(String.equals(..))) goto L_4e;
      L_4e:
        x1.H0(..).equals("email");
        if (if-nez(String.equals(..))) goto L_59;
      L_59:
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_62;
      L_62:
        x1.H0(..).equals("comments");
        if (if-nez(String.equals(..))) goto L_6d;
      L_6d:
      L_6e:
        if (if-nez(0)) goto L_78;
        new HashMap();
      L_78:
        p0.M0(p1, new HashMap(..), x1.H0(..));
        p0.K0();
        new u(x1.K0(..));
        p0.L0();
        p0.L0();
        p0.L0();
      L_95:
        p0.w();
        if (if-eqz(new u(..))) goto L_ad;
        new Object();
        d = new u(..);
        e = x1.L0(..);
        i = x1.L0(..);
        v = x1.L0(..);
        VarHandle.storeStoreFence();
        w = new HashMap(..);
        return new Object(..);
      L_ad:
        new IllegalStateException("Missing required field \"event_id\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"event_id\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
        new IllegalStateException(..).g();
      L_ca:
        new IllegalStateException(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_1aa;
        new IllegalStateException(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_e0:
        x1.H0(..).equals("transaction");
        if (if-nez(String.equals(..))) goto L_ed;
      L_ed:
        x1.H0(..).equals("public_key");
        if (if-nez(String.equals(..))) goto L_fa;
      L_fa:
        x1.H0(..).equals("sampled");
        if (if-nez(String.equals(..))) goto L_107;
      L_107:
        x1.H0(..).equals("trace_id");
        if (if-nez(String.equals(..))) goto L_111;
      L_111:
        x1.H0(..).equals(x1.L0(..));
        if (if-nez(String.equals(..))) goto L_11b;
      L_11b:
        x1.H0(..).equals("sample_rate");
        if (if-nez(String.equals(..))) goto L_127;
      L_127:
        x1.H0(..).equals("sample_rand");
        if (if-nez(String.equals(..))) goto L_132;
      L_132:
        x1.H0(..).equals(x1.L0(..));
        if (if-nez(String.equals(..))) goto L_13b;
      L_13b:
        x1.H0(..).equals("user_id");
        if (if-nez(String.equals(..))) goto L_146;
      L_146:
        x1.H0(..).equals("replay_id");
        if (if-nez(String.equals(..))) goto L_151;
      L_151:
      L_152:
        if (if-nez(0)) goto L_15c;
        new ConcurrentHashMap();
      L_15c:
        new IllegalStateException(..).M0(p1, new ConcurrentHashMap(..), x1.H0(..));
      L_15f:
        new IllegalStateException(..).L0();
        new IllegalStateException(..).K0();
        new IllegalStateException(..).L0();
        new IllegalStateException(..).K0();
        new u(x1.K0(..));
        new IllegalStateException(..).L0();
        new IllegalStateException(..).L0();
        new IllegalStateException(..).L0();
        new IllegalStateException(..).L0();
        new IllegalStateException(..).L0();
        new IllegalStateException(..).K0();
        new u(x1.K0(..));
      L_1a6:
      L_1aa:
        if (if-eqz(new u(..))) goto L_1c6;
        if (if-eqz(x1.K0(..))) goto L_1bf;
        new l6(new u(..), x1.K0(..), x1.L0(..), x1.K0(..), x1.L0(..), x1.L0(..), x1.L0(..), x1.L0(..), new u(..), x1.L0(..));
        O = new ConcurrentHashMap(..);
        new IllegalStateException(..).w();
        return new l6(..);
      L_1bf:
        e.f(p1, "public_key");
        throw e.f(..);
      L_1c6:
        e.f(p1, new u(..));
        throw e.f(..);
        e.f(..).K0();
        x1.K0(..).toUpperCase(Locale.ROOT);
        SpanStatus.valueOf(String.toUpperCase(..));
        return SpanStatus.valueOf(..);
        SpanStatus.valueOf(..).K0();
        new k6(x1.K0(..));
        return new k6(..);
        e.b(p0, p1);
        return e.b(..);
        e.b(..).g();
      L_209:
        e.b(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_4cc;
        e.b(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_21f:
        x1.H0(..).equals("abnormal_mechanism");
        if (if-nez(String.equals(..))) goto L_22c;
      L_22c:
        x1.H0(..).equals("attrs");
        if (if-nez(String.equals(..))) goto L_239;
      L_239:
        x1.H0(..).equals(x1.L0(..));
        if (if-nez(String.equals(..))) goto L_244;
      L_244:
        x1.H0(..).equals("init");
        if (if-nez(String.equals(..))) goto L_251;
      L_251:
        x1.H0(..).equals("sid");
        if (if-nez(String.equals(..))) goto L_25d;
      L_25d:
        x1.H0(..).equals("seq");
        if (if-nez(String.equals(..))) goto L_269;
      L_269:
        x1.H0(..).equals("did");
        if (if-nez(String.equals(..))) goto L_275;
      L_275:
        x1.H0(..).equals("status");
        if (if-nez(String.equals(..))) goto L_280;
      L_280:
        x1.H0(..).equals("errors");
        if (if-nez(String.equals(..))) goto L_28b;
      L_28b:
        x1.H0(..).equals("started");
        if (if-nez(String.equals(..))) goto L_296;
      L_296:
        x1.H0(..).equals("duration");
        if (if-nez(String.equals(..))) goto L_2a2;
      L_2a2:
      L_2a3:
        if (if-nez(0)) goto L_2ad;
        new ConcurrentHashMap();
      L_2ad:
        e.b(..).M0(p1, new ConcurrentHashMap(..), x1.H0(..));
      L_2b0:
        e.b(..).L0();
        e.b(..).g();
      L_2c1:
        e.b(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_425;
        e.b(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_2d7:
        -1.equals("user_agent");
        if (if-nez(String.equals(..))) goto L_2e3;
      L_2e3:
        3.equals("ip_address");
        if (if-nez(String.equals(..))) goto L_2ee;
      L_2ee:
        2.equals(new u(..));
        if (if-nez(String.equals(..))) goto L_2f7;
      L_2f7:
        1.equals(x1.K0(..));
        if (if-nez(String.equals(..))) goto L_300;
      L_300:
      L_301:
      L_314:
        if (if-nez(L)) goto L_31c;
        e.w();
      L_31c:
        if (if-ne(a.w(..), 3)) goto L_32d;
        e.L0(1);
      L_323:
      L_325:
      L_326:
      L_32d:
        if (if-ne(1, 1)) goto L_334;
        e.L0(3);
      L_334:
        if (if-ne(1, 4)) goto L_33f;
        Q = Q;
      L_33f:
        if (if-ne(Q, 2)) goto L_34b;
        Q = Q;
      L_34b:
        if (if-eq(1, x1.K0(..))) goto L_353;
        if (if-ne(1, 10)) goto L_356;
      L_353:
      L_356:
        if (if-eq(1, 8)) goto L_37b;
        if (if-ne(1, 12)) goto L_35d;
      L_35d:
        if (if-eq(1, 9)) goto L_375;
        if (if-ne(1, 13)) goto L_366;
      L_366:
        if (if-ne(1, 16)) goto L_371;
        v = v;
      L_371:
      L_375:
        e.N0(34);
      L_37b:
        e.N0(39);
      L_381:
      L_382:
        if (if-ge(v, w)) goto L_3cf;
        if (if-eq(v, 9)) goto L_3c8;
        if (if-eq(v, 10)) goto L_3c8;
        if (if-eq(v, N)) goto L_3c8;
        if (if-eq(v, 13)) goto L_3c8;
        if (if-eq(v, 32)) goto L_3c8;
        if (if-eq(v, 35)) goto L_3c5;
        if (if-eq(v, 44)) goto L_3c8;
        if (if-eq(v, 47)) goto L_3c5;
        if (if-eq(v, 61)) goto L_3c5;
        if (if-eq(v, 123)) goto L_3c8;
        if (if-eq(v, 125)) goto L_3c8;
        if (if-eq(v, 58)) goto L_3c8;
        if (if-eq(v, 59)) goto L_3c5;
      L_3c5:
        e.p();
      L_3c8:
        v = v;
      L_3cf:
        v = v;
        e.K(1);
        if (if-nez(a.K(..))) goto L_381;
      L_3da:
      L_3db:
        L = 0;
        if (if-nez(0)) goto L_314;
        e.b(..).L0();
        e.b(..).L0();
        e.b(..).L0();
        e.b(..).L0();
      L_425:
        e.b(..).w();
        p0.K(p1);
        e.b(..).D();
        e.b(..).L0();
        if (if-eqz(x1.L0(..))) goto L_468;
        x1.L0(..).length();
        if (if-eq(String.length(..), 36)) goto L_464;
        x1.L0(..).length();
        if (if-ne(String.length(..), 32)) goto L_468;
      L_464:
      L_468:
        p1.f(SentryLevel.ERROR, "%s sid is not valid.", v4);
        e.b(..).F0();
        e.b(..).L0();
        e.b(..).L0();
        j.b(x1.L0(..));
        if (if-eqz(j.b(..))) goto L_209;
        Session$State.valueOf(j.b(..));
        e.b(..).d0();
        p0.K(p1);
        e.b(..).N();
      L_4cc:
        if (if-eqz(Session$State.valueOf(..))) goto L_4f8;
        if (if-eqz(x1.K(..))) goto L_4f1;
        if (if-eqz(x1.d0(..))) goto L_4ea;
        if (if-eqz(x1.L0(..))) goto L_4e5;
        x1.d0(..).intValue();
        new f6(Session$State.valueOf(..), x1.K(..), x1.K(..), Integer.intValue(..), x1.L0(..), x1.L0(..), x1.D(..), x1.F0(..), x1.N(..), x1.L0(..), x1.L0(..), x1.L0(..), x1.L0(..), x1.L0(..));
        T = new ConcurrentHashMap(..);
        e.b(..).w();
        return new f6(..);
      L_4e5:
        e.e(p1, new u(..));
        throw e.e(..);
      L_4ea:
        e.e(p1, "errors");
        throw e.e(..);
      L_4f1:
        e.e(p1, "started");
        throw e.e(..);
      L_4f8:
        e.e(p1, "status");
        throw e.e(..);
        e.e(..).K0();
        x1.K0(..).toUpperCase(Locale.ROOT);
        SentryReplayEvent$ReplayType.valueOf(String.toUpperCase(..));
        return SentryReplayEvent$ReplayType.valueOf(..);
        new w5();
        x1.g();
      L_524:
        x1.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_600;
        x1.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_53a:
        x1.H0(..).equals("segment_id");
        if (if-nez(String.equals(..))) goto L_547;
      L_547:
        x1.H0(..).equals("replay_type");
        if (if-nez(String.equals(..))) goto L_554;
      L_554:
        x1.H0(..).equals("trace_ids");
        if (if-nez(String.equals(..))) goto L_560;
      L_560:
        x1.H0(..).equals("error_ids");
        if (if-nez(String.equals(..))) goto L_56c;
      L_56c:
        x1.H0(..).equals(x1.L0(..));
        if (if-nez(String.equals(..))) goto L_576;
      L_576:
        x1.H0(..).equals("urls");
        if (if-nez(String.equals(..))) goto L_581;
      L_581:
        x1.H0(..).equals(a.K(..));
        if (if-nez(String.equals(..))) goto L_58a;
      L_58a:
        x1.H0(..).equals("replay_start_timestamp");
        if (if-nez(String.equals(..))) goto L_595;
      L_595:
        x1.H0(..).equals("replay_id");
        if (if-nez(String.equals(..))) goto L_5a0;
      L_5a0:
      L_5a1:
        a.n(new w5(..), x1.H0(..), SentryReplayEvent$ReplayType.valueOf(..), p1);
        if (if-nez(a.n(..))) goto L_5fd;
        if (if-nez(0)) goto L_5b1;
        new HashMap();
      L_5b1:
        x1.M0(p1, new HashMap(..), x1.H0(..));
        x1.d0();
        new e(20);
        x1.J0(p1, new e(..));
        x1.I0();
        x1.I0();
        p0.K(p1);
        x1.I0();
        x1.L0();
        p0.K(p1);
        new a(23);
        x1.J0(p1, new a(..));
      L_5fd:
      L_600:
        x1.w();
        if (if-eqz(x1.L0(..))) goto L_607;
        U = x1.L0(..);
      L_607:
        if (if-eqz(x1.J0(..))) goto L_60b;
        V = x1.J0(..);
      L_60b:
        if (if-eqz(x1.d0(..))) goto L_613;
        x1.d0(..).intValue();
        X = Integer.intValue(..);
      L_613:
        if (if-eqz(x1.K(..))) goto L_617;
        Y = x1.K(..);
      L_617:
        W = x1.J0(..);
        Z = x1.K(..);
        a0 = x1.I0(..);
        b0 = x1.I0(..);
        c0 = x1.I0(..);
        d0 = new HashMap(..);
        return new w5(..);
        Integer.intValue(..).g();
      L_629:
        Integer.intValue(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_658;
        Integer.intValue(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("items");
        if (if-nez(String.equals(..))) goto L_64b;
        if (if-nez(0)) goto L_647;
        new HashMap();
      L_647:
        Integer.intValue(..).M0(p1, new HashMap(..), x1.H0(..));
      L_64b:
        new e(17);
        Integer.intValue(..).f0(p1, new e(..));
      L_658:
        Integer.intValue(..).w();
        if (if-eqz(x1.f0(..))) goto L_665;
        new e5(x1.f0(..));
        e = new HashMap(..);
        return new e5(..);
      L_665:
        new IllegalStateException("Missing required field \"items\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"items\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
        new IllegalStateException(..).g();
      L_685:
        new IllegalStateException(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_750;
        new IllegalStateException(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_69b:
        x1.H0(..).equals(0);
        if (if-nez(String.equals(..))) goto L_6a6;
      L_6a6:
        x1.H0(..).equals("attributes");
        if (if-nez(String.equals(..))) goto L_6b2;
      L_6b2:
        x1.H0(..).equals("value");
        if (if-nez(String.equals(..))) goto L_6be;
      L_6be:
        x1.H0(..).equals(x1.L0(..));
        if (if-nez(String.equals(..))) goto L_6c8;
      L_6c8:
        x1.H0(..).equals("unit");
        if (if-nez(String.equals(..))) goto L_6d3;
      L_6d3:
        x1.H0(..).equals(a.K(..));
        if (if-nez(String.equals(..))) goto L_6dc;
      L_6dc:
        x1.H0(..).equals(x1.K(..));
        if (if-nez(String.equals(..))) goto L_6e5;
      L_6e5:
        x1.H0(..).equals("span_id");
        if (if-nez(String.equals(..))) goto L_6f0;
      L_6f0:
      L_6f1:
        if (if-nez(0)) goto L_6fb;
        new HashMap();
      L_6fb:
        new IllegalStateException(..).M0(p1, new HashMap(..), x1.H0(..));
        new a(23);
        new IllegalStateException(..).J0(p1, new a(..));
        new e(x1.I0(..));
        new IllegalStateException(..).G0(p1, new e(..));
        new IllegalStateException(..).N();
        new IllegalStateException(..).N();
        new IllegalStateException(..).L0();
        new IllegalStateException(..).L0();
        new IllegalStateException(..).L0();
        new e(23);
        new IllegalStateException(..).J0(p1, new e(..));
      L_750:
        new IllegalStateException(..).w();
        if (if-eqz(x1.J0(..))) goto L_7a1;
        if (if-eqz(x1.N(..))) goto L_794;
        if (if-eqz(x1.L0(..))) goto L_787;
        if (if-eqz(x1.L0(..))) goto L_77a;
        if (if-eqz(x1.N(..))) goto L_76d;
        new d5(x1.J0(..), x1.N(..), x1.L0(..), x1.L0(..), x1.N(..));
        L = x1.G0(..);
        e = x1.J0(..);
        w = x1.L0(..);
        M = new HashMap(..);
        return new d5(..);
      L_76d:
        new IllegalStateException("Missing required field \"value\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"value\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
      L_77a:
        new IllegalStateException("Missing required field \"name\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"name\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
      L_787:
        new IllegalStateException("Missing required field \"type\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"type\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
      L_794:
        new IllegalStateException("Missing required field \"timestamp\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"timestamp\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
      L_7a1:
        new IllegalStateException("Missing required field \"trace_id\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"trace_id\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
        new IllegalStateException(..).K0();
        x1.K0(..).toUpperCase(Locale.ROOT);
        SentryLogLevel.valueOf(String.toUpperCase(..));
        return SentryLogLevel.valueOf(..);
        SentryLogLevel.valueOf(..).g();
      L_7c2:
        SentryLogLevel.valueOf(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_7f3;
        SentryLogLevel.valueOf(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("items");
        if (if-nez(String.equals(..))) goto L_7e6;
        if (if-nez(0)) goto L_7e0;
        new HashMap();
      L_7e0:
        SentryLogLevel.valueOf(..).M0(p1, new HashMap(..), x1.H0(..));
      L_7e6:
        new e(13);
        SentryLogLevel.valueOf(..).f0(p1, new e(..));
      L_7f3:
        SentryLogLevel.valueOf(..).w();
        if (if-eqz(x1.f0(..))) goto L_800;
        new b5(x1.f0(..));
        e = new HashMap(..);
        return new b5(..);
      L_800:
        new IllegalStateException("Missing required field \"items\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"items\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
        new IllegalStateException(..).g();
      L_813:
        new IllegalStateException(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_846;
        new IllegalStateException(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals(a.K(..));
        if (if-nez(String.equals(..))) goto L_840;
        x1.H0(..).equals("value");
        if (if-nez(String.equals(..))) goto L_83b;
        if (if-nez(0)) goto L_837;
        new HashMap();
      L_837:
        new IllegalStateException(..).M0(p1, new HashMap(..), x1.H0(..));
      L_83b:
        new IllegalStateException(..).I0();
      L_840:
        new IllegalStateException(..).L0();
      L_846:
        new IllegalStateException(..).w();
        if (if-eqz(x1.L0(..))) goto L_853;
        new a5(x1.L0(..), x1.I0(..));
        i = new HashMap(..);
        return new a5(..);
      L_853:
        new IllegalStateException("Missing required field \"type\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"type\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
        new IllegalStateException(..).g();
      L_86c:
        new IllegalStateException(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_90b;
        new IllegalStateException(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_882:
        x1.H0(..).equals(0);
        if (if-nez(String.equals(..))) goto L_88c;
      L_88c:
        x1.H0(..).equals("attributes");
        if (if-nez(String.equals(..))) goto L_898;
      L_898:
        x1.H0(..).equals("level");
        if (if-nez(String.equals(..))) goto L_8a3;
      L_8a3:
        x1.H0(..).equals(x1.L0(..));
        if (if-nez(String.equals(..))) goto L_8ac;
      L_8ac:
        x1.H0(..).equals("body");
        if (if-nez(String.equals(..))) goto L_8b7;
      L_8b7:
        x1.H0(..).equals("severity_number");
        if (if-nez(String.equals(..))) goto L_8c2;
      L_8c2:
      L_8c3:
        if (if-nez(0)) goto L_8cd;
        new HashMap();
      L_8cd:
        new IllegalStateException(..).M0(p1, new HashMap(..), x1.H0(..));
        new a(23);
        new IllegalStateException(..).J0(p1, new a(..));
        new e(x1.L0(..));
        new IllegalStateException(..).G0(p1, new e(..));
        new e(16);
        new IllegalStateException(..).J0(p1, new e(..));
        new IllegalStateException(..).N();
        new IllegalStateException(..).L0();
        new IllegalStateException(..).d0();
      L_90b:
        new IllegalStateException(..).w();
        if (if-eqz(x1.J0(..))) goto L_949;
        if (if-eqz(x1.N(..))) goto L_93c;
        if (if-eqz(x1.L0(..))) goto L_92f;
        if (if-eqz(x1.J0(..))) goto L_922;
        new z4(x1.J0(..), x1.N(..), x1.L0(..), x1.J0(..));
        A = x1.G0(..);
        w = x1.d0(..);
        B = new HashMap(..);
        return new z4(..);
      L_922:
        new IllegalStateException("Missing required field \"level\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"level\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
      L_92f:
        new IllegalStateException("Missing required field \"body\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"body\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
      L_93c:
        new IllegalStateException("Missing required field \"timestamp\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"timestamp\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
      L_949:
        new IllegalStateException("Missing required field \"trace_id\"");
        p1.d(SentryLevel.ERROR, "Missing required field \"trace_id\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
        new Object();
        new IllegalStateException(..).g();
      L_960:
        new IllegalStateException(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_9de;
        new IllegalStateException(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_976:
        x1.H0(..).equals(23);
        if (if-nez(String.equals(..))) goto L_980;
      L_980:
        x1.H0(..).equals("class_name");
        if (if-nez(String.equals(..))) goto L_98b;
      L_98b:
        x1.H0(..).equals("address");
        if (if-nez(String.equals(..))) goto L_996;
      L_996:
        x1.H0(..).equals("thread_id");
        if (if-nez(String.equals(..))) goto L_9a1;
      L_9a1:
        x1.H0(..).equals("package_name");
        if (if-nez(String.equals(..))) goto L_9ac;
      L_9ac:
      L_9ad:
        if (if-nez(0)) goto L_9b7;
        new ConcurrentHashMap();
      L_9b7:
        new IllegalStateException(..).M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        new IllegalStateException(..).Q();
        d = x1.Q(..);
        new IllegalStateException(..).L0();
        v = x1.L0(..);
        new IllegalStateException(..).L0();
        e = x1.L0(..);
        new IllegalStateException(..).F0();
        w = x1.F0(..);
        new IllegalStateException(..).L0();
        i = x1.L0(..);
      L_9de:
        A = new ConcurrentHashMap(..);
        new IllegalStateException(..).w();
        return new Object(..);
        new IllegalStateException(..).K0();
        x1.K0(..).toUpperCase(Locale.ROOT);
        SentryLevel.valueOf(String.toUpperCase(..));
        return SentryLevel.valueOf(..);
        SentryLevel.valueOf(..).K0();
        x1.K0(..).toLowerCase(Locale.ROOT);
        SentryItemType.valueOfLabel(String.toLowerCase(..));
        return SentryItemType.valueOfLabel(..);
        SentryItemType.valueOfLabel(..).g();
        new q4();
      L_a0c:
        SentryItemType.valueOfLabel(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_b2e;
        SentryItemType.valueOfLabel(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_a22:
        x1.H0(..).equals("transaction");
        if (if-nez(String.equals(..))) goto L_a2f;
      L_a2f:
        x1.H0(..).equals("exception");
        if (if-nez(String.equals(..))) goto L_a3c;
      L_a3c:
        x1.H0(..).equals("modules");
        if (if-nez(String.equals(..))) goto L_a48;
      L_a48:
        x1.H0(..).equals("message");
        if (if-nez(String.equals(..))) goto L_a54;
      L_a54:
        x1.H0(..).equals("level");
        if (if-nez(String.equals(..))) goto L_a60;
      L_a60:
        x1.H0(..).equals(x1.L0(..));
        if (if-nez(String.equals(..))) goto L_a69;
      L_a69:
        x1.H0(..).equals("logger");
        if (if-nez(String.equals(..))) goto L_a74;
      L_a74:
        x1.H0(..).equals("threads");
        if (if-nez(String.equals(..))) goto L_a7f;
      L_a7f:
        x1.H0(..).equals("fingerprint");
        if (if-nez(String.equals(..))) goto L_a8a;
      L_a8a:
      L_a8b:
        a.n(new q4(..), x1.H0(..), SentryItemType.valueOfLabel(..), p1);
        if (if-nez(a.n(..))) goto L_a0c;
        if (if-nez(0)) goto L_a9b;
        new ConcurrentHashMap();
      L_a9b:
        SentryItemType.valueOfLabel(..).M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        SentryItemType.valueOfLabel(..).L0();
        Z = x1.L0(..);
        SentryItemType.valueOfLabel(..).g();
        SentryItemType.valueOfLabel(..).H0();
        new a(22);
        SentryItemType.valueOfLabel(..).f0(p1, new a(..));
        new w1(x1.f0(..));
        X = new w1(..);
        SentryItemType.valueOfLabel(..).w();
        SentryItemType.valueOfLabel(..).I0();
        a.K(x1.I0(..));
        c0 = a.K(..);
        new a(17);
        SentryItemType.valueOfLabel(..).J0(p1, new a(..));
        U = x1.J0(..);
        new e(11);
        SentryItemType.valueOfLabel(..).J0(p1, new e(..));
        Y = x1.J0(..);
        p0.K(p1);
        if (if-eqz(x1.K(..))) goto L_a0c;
        T = x1.K(..);
        SentryItemType.valueOfLabel(..).L0();
        V = x1.L0(..);
        SentryItemType.valueOfLabel(..).g();
        SentryItemType.valueOfLabel(..).H0();
        new a0(x1.d0(..));
        SentryItemType.valueOfLabel(..).f0(p1, new a0(..));
        new w1(x1.f0(..));
        W = new w1(..);
        SentryItemType.valueOfLabel(..).w();
        SentryItemType.valueOfLabel(..).I0();
        if (if-eqz(x1.I0(..))) goto L_a0c;
        a0 = x1.I0(..);
      L_b2e:
        b0 = new ConcurrentHashMap(..);
        SentryItemType.valueOfLabel(..).w();
        return new q4(..);
        SentryItemType.valueOfLabel(..).g();
      L_b40:
        SentryItemType.valueOfLabel(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_bee;
        SentryItemType.valueOfLabel(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_b56:
        x1.H0(..).equals("platform");
        if (if-nez(String.equals(..))) goto L_b62;
      L_b62:
        x1.H0(..).equals("content_type");
        if (if-nez(String.equals(..))) goto L_b6e;
      L_b6e:
        x1.H0(..).equals(23);
        if (if-nez(String.equals(..))) goto L_b78;
      L_b78:
        x1.H0(..).equals("attachment_type");
        if (if-nez(String.equals(..))) goto L_b83;
      L_b83:
        x1.H0(..).equals("filename");
        if (if-nez(String.equals(..))) goto L_b8e;
      L_b8e:
        x1.H0(..).equals("length");
        if (if-nez(String.equals(..))) goto L_b99;
      L_b99:
        x1.H0(..).equals("item_count");
        if (if-nez(String.equals(..))) goto L_ba4;
      L_ba4:
      L_ba5:
        if (if-nez(0)) goto L_baf;
        new HashMap();
      L_baf:
        SentryItemType.valueOfLabel(..).M0(p1, new HashMap(..), x1.H0(..));
      L_bb2:
        SentryItemType.valueOfLabel(..).L0();
        SentryItemType.valueOfLabel(..).L0();
        new e(10);
        SentryItemType.valueOfLabel(..).J0(p1, new e(..));
        SentryItemType.valueOfLabel(..).L0();
        SentryItemType.valueOfLabel(..).L0();
        SentryItemType.valueOfLabel(..).Q();
        SentryItemType.valueOfLabel(..).d0();
      L_bee:
        if (if-eqz(x1.J0(..))) goto L_c0f;
        new Object();
        w = x1.J0(..);
        d = x1.L0(..);
        A = x1.Q(..);
        i = x1.L0(..);
        B = 0;
        L = x1.L0(..);
        v = x1.L0(..);
        e = x1.d0(..);
        VarHandle.storeStoreFence();
        M = new HashMap(..);
        SentryItemType.valueOfLabel(..).w();
        return new Object(..);
      L_c0f:
        new IllegalStateException("Missing required field \"type\"");
        new Object(..).d(SentryLevel.ERROR, "Missing required field \"type\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
        new IllegalStateException(..).g();
      L_c25:
        new IllegalStateException(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_ca8;
        new IllegalStateException(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_c3b:
        x1.H0(..).equals("sent_at");
        if (if-nez(String.equals(..))) goto L_c47;
      L_c47:
        x1.H0(..).equals("event_id");
        if (if-nez(String.equals(..))) goto L_c52;
      L_c52:
        x1.H0(..).equals("trace");
        if (if-nez(String.equals(..))) goto L_c5d;
      L_c5d:
        x1.H0(..).equals("sdk");
        if (if-nez(String.equals(..))) goto L_c68;
      L_c68:
      L_c69:
        if (if-nez(0)) goto L_c73;
        new HashMap();
      L_c73:
        new IllegalStateException(..).M0(new Object(..), new HashMap(..), x1.H0(..));
        p0.K(p1);
        new a(23);
        new IllegalStateException(..).J0(new Object(..), new a(..));
        new e(25);
        new IllegalStateException(..).J0(new Object(..), new e(..));
        new a(21);
        new IllegalStateException(..).J0(new Object(..), new a(..));
      L_ca8:
        new i4(x1.J0(..), x1.J0(..), x1.J0(..));
        v = x1.K(..);
        w = new HashMap(..);
        new IllegalStateException(..).w();
        return new i4(..);
        new IllegalStateException(..).g();
        new Object();
        i = new HashMap(..);
        v = 0;
        d = new HashMap(..);
        e = 0;
        M = new HashMap(..);
        w = 0;
        A = new HashMap(..);
        B = new HashMap(..);
        P = ProfileLifecycle.MANUAL;
        L = new HashMap(..);
        N = 1;
        O = new HashMap(..);
      L_cdf:
        new IllegalStateException(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_e41;
        new IllegalStateException(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_cf5:
        x1.H0(..).equals("profile_sample_rate");
        if (if-nez(String.equals(..))) goto L_d02;
      L_d02:
        x1.H0(..).equals("trace_sample_rate");
        if (if-nez(String.equals(..))) goto L_d0f;
      L_d0f:
        x1.H0(..).equals("profiling_traces_hz");
        if (if-nez(String.equals(..))) goto L_d1b;
      L_d1b:
        x1.H0(..).equals("continuous_profile_sampled");
        if (if-nez(String.equals(..))) goto L_d27;
      L_d27:
        x1.H0(..).equals("profile_lifecycle");
        if (if-nez(String.equals(..))) goto L_d34;
      L_d34:
        x1.H0(..).equals("profile_sampled");
        if (if-nez(String.equals(..))) goto L_d40;
      L_d40:
        x1.H0(..).equals("is_start_profiler_on_app_start");
        if (if-nez(String.equals(..))) goto L_d4c;
      L_d4c:
        x1.H0(..).equals("is_profiling_enabled");
        if (if-nez(String.equals(..))) goto L_d58;
      L_d58:
        x1.H0(..).equals("is_continuous_profiling_enabled");
        if (if-nez(String.equals(..))) goto L_d63;
      L_d63:
        x1.H0(..).equals("profiling_traces_dir_path");
        if (if-nez(String.equals(..))) goto L_d6e;
      L_d6e:
        x1.H0(..).equals("trace_sampled");
        if (if-nez(String.equals(..))) goto L_d7a;
      L_d7a:
        x1.H0(..).equals("is_enable_app_start_profiling");
        if (if-nez(String.equals(..))) goto L_d86;
      L_d86:
      L_d87:
        if (if-nez(0)) goto L_d91;
        new ConcurrentHashMap();
      L_d91:
        new IllegalStateException(..).M0(new i4(..), new ConcurrentHashMap(..), x1.H0(..));
        new IllegalStateException(..).N();
        if (if-eqz(x1.N(..))) goto L_cdf;
        e = x1.N(..);
        new IllegalStateException(..).N();
        if (if-eqz(x1.N(..))) goto L_cdf;
        v = x1.N(..);
        new IllegalStateException(..).d0();
        if (if-eqz(x1.d0(..))) goto L_cdf;
        x1.d0(..).intValue();
        L = Integer.intValue(..);
        new IllegalStateException(..).D();
        if (if-eqz(x1.D(..))) goto L_cdf;
        x1.D(..).booleanValue();
        M = Boolean.booleanValue(..);
        new IllegalStateException(..).L0();
        if (if-eqz(x1.L0(..))) goto L_cdf;
        ProfileLifecycle.valueOf(x1.L0(..));
        P = ProfileLifecycle.valueOf(..);
        String.concat(x1.L0(..));
        new i4(..).f(SentryLevel.ERROR, String.concat(..), "Error when deserializing ProfileLifecycle: ");
        new IllegalStateException(..).D();
        if (if-eqz(x1.D(..))) goto L_cdf;
        x1.D(..).booleanValue();
        d = Boolean.booleanValue(..);
        new IllegalStateException(..).D();
        if (if-eqz(x1.D(..))) goto L_cdf;
        x1.D(..).booleanValue();
        O = Boolean.booleanValue(..);
        new IllegalStateException(..).D();
        if (if-eqz(x1.D(..))) goto L_cdf;
        x1.D(..).booleanValue();
        A = Boolean.booleanValue(..);
        new IllegalStateException(..).D();
        if (if-eqz(x1.D(..))) goto L_cdf;
        x1.D(..).booleanValue();
        B = Boolean.booleanValue(..);
        new IllegalStateException(..).L0();
        if (if-eqz(x1.L0(..))) goto L_cdf;
        w = x1.L0(..);
        new IllegalStateException(..).D();
        if (if-eqz(x1.D(..))) goto L_cdf;
        x1.D(..).booleanValue();
        i = Boolean.booleanValue(..);
        new IllegalStateException(..).D();
        if (if-eqz(x1.D(..))) goto L_cdf;
        x1.D(..).booleanValue();
        N = Boolean.booleanValue(..);
      L_e41:
        Q = new ConcurrentHashMap(..);
        new IllegalStateException(..).w();
        return new Object(..);
        new Object();
        new IllegalStateException(..).g();
      L_e52:
        new IllegalStateException(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_e79;
        new IllegalStateException(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("segment_id");
        if (if-nez(String.equals(..))) goto L_e74;
        if (if-nez(0)) goto L_e70;
        new HashMap();
      L_e70:
        new IllegalStateException(..).M0(new i4(..), new HashMap(..), x1.H0(..));
      L_e74:
        new IllegalStateException(..).d0();
      L_e79:
        new IllegalStateException(..).w();
        new IllegalStateException(..).P0(1);
        new IllegalStateException(..).I0();
        new IllegalStateException(..).P0(new HashMap(..));
        if (if-eqz(x1.I0(..))) goto L_fd2;
        x1.I0(..).size();
        new ArrayList(List.size(..));
        x1.I0(..).iterator();
      L_e98:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_fd0;
        List.iterator(..).next();
        if (if-eqz(1)) goto L_fcc;
        new x1();
        new ArrayDeque();
        e = new ArrayDeque(..);
        new AbstractMap$SimpleEntry(0, Iterator.next(..));
        new ArrayDeque(..).addLast(new AbstractMap$SimpleEntry(..));
        VarHandle.storeStoreFence();
        Iterator.next(..).entrySet();
        Map.entrySet(..).iterator();
      L_ec8:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_fcc;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getKey(..).equals(23);
        if (if-eqz(String.equals(..))) goto L_fc8;
        RRWebEventType.values();
        Map$Entry.getValue(..).intValue();
        Integer.intValue(..).ordinal();
        if (if-eq(h3.b, 1)) goto L_f7c;
        if (if-eq(h3.b, 2)) goto L_f73;
        if (if-eq(h3.b, 3)) goto L_f10;
        new i4(..).f(SentryLevel.DEBUG, "Unsupported rrweb event type %s", v10);
      L_f0e:
      L_f10:
        Iterator.next(..).get("data");
        if (if-nez(Map.get(..))) goto L_f1a;
      L_f1a:
        Collections.EMPTY_MAP.get("tag");
        if (if-eqz(Map.get(..))) goto L_f0e;
        Map.get(..).hashCode();
      L_f2b:
        -1.equals("breadcrumb");
        if (if-nez(String.equals(..))) goto L_f37;
      L_f37:
        2.equals("video");
        if (if-nez(String.equals(..))) goto L_f42;
      L_f42:
        1.equals("performanceSpan");
        if (if-nez(String.equals(..))) goto L_f4d;
      L_f4d:
      L_f4e:
        new i4(..).f(SentryLevel.DEBUG, 1, v10);
        a0.b(new x1(..), new i4(..));
        new ArrayList(..).add(a0.b(..));
        a0.g(new x1(..), new i4(..));
        new ArrayList(..).add(a0.g(..));
        a0.f(new x1(..), new i4(..));
        new ArrayList(..).add(a0.f(..));
      L_f73:
        a0.e(new x1(..), new i4(..));
        new ArrayList(..).add(a0.e(..));
      L_f7c:
        Iterator.next(..).get("performanceSpan");
        if (if-nez(Map.get(..))) goto L_f87;
      L_f87:
        Collections.EMPTY_MAP.get("source");
        if (if-eqz(Map.get(..))) goto L_f0e;
        RRWebIncrementalSnapshotEvent$IncrementalSource.values();
        Map.get(..).intValue();
        Integer.intValue(..).ordinal();
        if (if-eq(h3.a, 1)) goto L_fbf;
        if (if-eq(h3.a, 2)) goto L_fb6;
        new i4(..).f(SentryLevel.DEBUG, "Unsupported rrweb incremental snapshot type %s", v10);
      L_fb6:
        a0.d(new x1(..), new i4(..));
        new ArrayList(..).add(a0.d(..));
      L_fbf:
        a0.c(new x1(..), new i4(..));
        new ArrayList(..).add(a0.c(..));
      L_fc8:
      L_fcc:
      L_fd0:
      L_fd2:
      L_fd3:
        d = x1.d0(..);
        e = 0;
        i = new HashMap(..);
        return new Object(..);
        new ArrayList(..).g();
        Long.valueOf(0L, x1.d0(..));
        new e3(t2.a, Long.valueOf(..), Long.valueOf(..));
      L_fee:
        new ArrayList(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_10a4;
        new ArrayList(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_1004:
        x1.H0(..).equals("relative_cpu_start_ms");
        if (if-nez(String.equals(..))) goto L_1010;
      L_1010:
        x1.H0(..).equals("relative_cpu_end_ms");
        if (if-nez(String.equals(..))) goto L_101c;
      L_101c:
        x1.H0(..).equals("Unsupported rrweb incremental snapshot type %s");
        if (if-nez(String.equals(..))) goto L_1026;
      L_1026:
        x1.H0(..).equals(Iterator.next(..));
        if (if-nez(String.equals(..))) goto L_102f;
      L_102f:
        x1.H0(..).equals("id");
        if (if-nez(String.equals(..))) goto L_103a;
      L_103a:
        x1.H0(..).equals("relative_end_ns");
        if (if-nez(String.equals(..))) goto L_1045;
      L_1045:
        x1.H0(..).equals("relative_start_ns");
        if (if-nez(String.equals(..))) goto L_1050;
      L_1050:
      L_1051:
        if (if-nez(0)) goto L_105b;
        new ConcurrentHashMap();
      L_105b:
        new ArrayList(..).M0(new i4(..), new ConcurrentHashMap(..), x1.H0(..));
        new ArrayList(..).F0();
        if (if-eqz(x1.F0(..))) goto L_fee;
        A = x1.F0(..);
        new ArrayList(..).F0();
        if (if-eqz(x1.F0(..))) goto L_fee;
        B = x1.F0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_fee;
        e = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_fee;
        i = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_fee;
        d = x1.L0(..);
        new ArrayList(..).F0();
        if (if-eqz(x1.F0(..))) goto L_fee;
        w = x1.F0(..);
        new ArrayList(..).F0();
        if (if-eqz(x1.F0(..))) goto L_fee;
        v = x1.F0(..);
      L_10a4:
        L = new ConcurrentHashMap(..);
        new ArrayList(..).w();
        return new e3(..);
        new ArrayList(..).g();
        new File("dummy");
        a.v();
        new ArrayList();
        u.e.toString();
        new h6(u.e, k6.e, "op", 0);
        d.toString();
        new g0(2);
        new HashMap();
        new d3(new File(..), a.v(..), new ArrayList(..), "", u.toString(..), u.toString(..), "0", 0, "", new g0(..), 0, 0, 0, 0, 0);
      L_110f:
        new ArrayList(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_13c2;
        new ArrayList(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_1125:
        x1.H0(..).equals("transactions");
        if (if-nez(String.equals(..))) goto L_1132;
      L_1132:
        x1.H0(..).equals("sampled_profile");
        if (if-nez(String.equals(..))) goto L_113f;
      L_113f:
        x1.H0(..).equals("platform");
        if (if-nez(String.equals(..))) goto L_114c;
      L_114c:
        x1.H0(..).equals("Unsupported rrweb incremental snapshot type %s");
        if (if-nez(String.equals(..))) goto L_1157;
      L_1157:
        x1.H0(..).equals("truncation_reason");
        if (if-nez(String.equals(..))) goto L_1164;
      L_1164:
        x1.H0(..).equals("device_os_version");
        if (if-nez(String.equals(..))) goto L_1171;
      L_1171:
        x1.H0(..).equals("transaction_id");
        if (if-nez(String.equals(..))) goto L_117e;
      L_117e:
        x1.H0(..).equals("architecture");
        if (if-nez(String.equals(..))) goto L_118b;
      L_118b:
        x1.H0(..).equals("device_os_name");
        if (if-nez(String.equals(..))) goto L_1198;
      L_1198:
        x1.H0(..).equals("transaction_name");
        if (if-nez(String.equals(..))) goto L_11a5;
      L_11a5:
        x1.H0(..).equals(SentryLevel.DEBUG);
        if (if-nez(String.equals(..))) goto L_11b1;
      L_11b1:
        x1.H0(..).equals(Set.iterator(..));
        if (if-nez(String.equals(..))) goto L_11bd;
      L_11bd:
        x1.H0(..).equals("version_name");
        if (if-nez(String.equals(..))) goto L_11cb;
      L_11cb:
        x1.H0(..).equals("version_code");
        if (if-nez(String.equals(..))) goto L_11d9;
      L_11d9:
        x1.H0(..).equals("device_cpu_frequencies");
        if (if-nez(String.equals(..))) goto L_11e7;
      L_11e7:
        x1.H0(..).equals("device_physical_memory_bytes");
        if (if-nez(String.equals(..))) goto L_11f5;
      L_11f5:
        x1.H0(..).equals("measurements");
        if (if-nez(String.equals(..))) goto L_1203;
      L_1203:
        x1.H0(..).equals("duration_ns");
        if (if-nez(String.equals(..))) goto L_1211;
      L_1211:
        x1.H0(..).equals("device_is_emulator");
        if (if-nez(String.equals(..))) goto L_121f;
      L_121f:
        x1.H0(..).equals("device_model");
        if (if-nez(String.equals(..))) goto L_122c;
      L_122c:
        x1.H0(..).equals("device_os_build_number");
        if (if-nez(String.equals(..))) goto L_1239;
      L_1239:
        x1.H0(..).equals("profile_id");
        if (if-nez(String.equals(..))) goto L_1246;
      L_1246:
        x1.H0(..).equals("device_locale");
        if (if-nez(String.equals(..))) goto L_1253;
      L_1253:
        x1.H0(..).equals("build_id");
        if (if-nez(String.equals(..))) goto L_1260;
      L_1260:
        x1.H0(..).equals("android_api_level");
        if (if-nez(String.equals(..))) goto L_126d;
      L_126d:
        x1.H0(..).equals("device_manufacturer");
        if (if-nez(String.equals(..))) goto L_127a;
      L_127a:
      L_127c:
        if (if-nez(0)) goto L_1286;
        new ConcurrentHashMap();
      L_1286:
        new ArrayList(..).M0(new i4(..), new ConcurrentHashMap(..), x1.H0(..));
        new e(4);
        new ArrayList(..).f0(new i4(..), new e(..));
        if (if-eqz(x1.f0(..))) goto L_129c;
        T.addAll(x1.f0(..));
      L_129c:
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        f0 = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        R = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        Z = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        c0 = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        M = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        Y = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        O = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        L = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        U = x1.L0(..);
        p0.K(p1);
        if (if-eqz(x1.K(..))) goto L_129c;
        d0 = x1.K(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        b0 = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        X = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        W = x1.L0(..);
        new ArrayList(..).I0();
        if (if-eqz(x1.I0(..))) goto L_129c;
        P = x1.I0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_129c;
        Q = x1.L0(..);
        new a(2);
        new ArrayList(..).G0(new i4(..), new a(..));
        if (if-eqz(x1.G0(..))) goto L_110f;
        e0.putAll(x1.G0(..));
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_110f;
        V = x1.L0(..);
        new ArrayList(..).D();
        if (if-eqz(x1.D(..))) goto L_110f;
        x1.D(..).booleanValue();
        N = Boolean.booleanValue(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_110f;
        A = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_110f;
        B = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_110f;
        a0 = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_110f;
        v = x1.L0(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_110f;
        S = x1.L0(..);
        new ArrayList(..).d0();
        if (if-eqz(x1.d0(..))) goto L_110f;
        x1.d0(..).intValue();
        i = Integer.intValue(..);
        new ArrayList(..).L0();
        if (if-eqz(x1.L0(..))) goto L_110f;
        w = x1.L0(..);
      L_13c2:
        g0 = new ConcurrentHashMap(..);
        new ArrayList(..).w();
        return new d3(..);
        new ArrayList(..).g();
        new c3(u.e);
      L_13d4:
        new ArrayList(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_140a;
        new ArrayList(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("profiler_id");
        if (if-nez(String.equals(..))) goto L_13f8;
        if (if-nez(0)) goto L_13f2;
        new ConcurrentHashMap();
      L_13f2:
        new ArrayList(..).M0(new i4(..), new ConcurrentHashMap(..), x1.H0(..));
      L_13f8:
        new a(23);
        new ArrayList(..).J0(new i4(..), new a(..));
        if (if-eqz(x1.J0(..))) goto L_13d4;
        d = x1.J0(..);
      L_140a:
        e = new ConcurrentHashMap(..);
        new ArrayList(..).w();
        return new c3(..);
        x1.K0(..).d(p0, p1);
        return e.d(..);
        x1.K0(..).c(p0, p1);
        return e.c(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_064 (orig: e0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_064
package io.sentry;

public final class AppClass_064 /* orig: e0 */ {
    public static final e0 b;
    public CopyOnWriteArrayList a;

    static <clinit>() {
        new Object();
        new CopyOnWriteArrayList();
        a = new CopyOnWriteArrayList(..);
        VarHandle.storeStoreFence();
        b = new Object(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_065 (orig: e1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_065
package io.sentry;

public abstract class AppClass_065 /* orig: e1 */ {
    public abstract void a() {
        // native or abstract
    }

    public abstract void e() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_066 (orig: e2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_066
package io.sentry;

public final class AppClass_066 /* orig: e2 */ {
    public static final e2 d;

    static <clinit>() {
        new Object();
        d = new Object(..);
        return;
    }

    public final void a(boolean p0) {
        return;
    }

    public final void b(ProfileLifecycle p0, m6 p1) {
        return;
    }

    public final void c() {
        return;
    }

    public final void d(ProfileLifecycle p0) {
        return;
    }

    public final u e() {
        return u.e;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_067 (orig: e3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_067
package io.sentry;

public final class AppClass_067 /* orig: e3 */ {
    public Long A;
    public Long B;
    public ConcurrentHashMap L;
    public String d;
    public String e;
    public String i;
    public Long v;
    public Long w;

    public e3(h1 p0, Long p1, Long p2) {
        new Object();
        p0.h();
        h1.h(..).toString();
        d = u.toString(..);
        p0.v();
        d.toString();
        e = u.toString(..);
        p0.getName();
        h1.getName(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_26;
      L_26:
        "unknown".getName();
      L_2a:
        i = h1.getName(..);
        v = p1;
        A = p2;
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-eqz(p0)) goto L_62;
        p0.getClass();
        if (if-eq(e3.class, Object.getClass(..))) goto L_e;
      L_e:
        d.equals(d);
        if (if-eqz(String.equals(..))) goto L_62;
        e.equals(e);
        if (if-eqz(String.equals(..))) goto L_62;
        i.equals(i);
        if (if-eqz(String.equals(..))) goto L_62;
        Long.equals(v);
        if (if-eqz(Long.equals(..))) goto L_62;
        A.equals(A);
        if (if-eqz(Long.equals(..))) goto L_62;
        a.q(B, B);
        if (if-eqz(a.q(..))) goto L_62;
        a.q(w, w);
        if (if-eqz(a.q(..))) goto L_62;
        a.q(L, L);
        if (if-eqz(a.q(..))) goto L_62;
      L_60:
        return 1;
      L_62:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v8);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("id");
        p0.w(p1, d);
        p0.q("trace_id");
        p0.w(p1, e);
        p0.q("name");
        p0.w(p1, i);
        p0.q("relative_start_ns");
        p0.w(p1, v);
        p0.q("relative_end_ns");
        p0.w(p1, w);
        p0.q("relative_cpu_start_ms");
        p0.w(p1, A);
        p0.q("relative_cpu_end_ms");
        p0.w(p1, B);
        if (if-eqz(L)) goto L_69;
        L.keySet();
        Map.keySet(..).iterator();
      L_57:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_69;
        Set.iterator(..).next();
        xp5.A(L, Iterator.next(..), p0, Iterator.next(..), p1);
      L_69:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_068 (orig: e4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_068
package io.sentry;

public final class AppClass_068 /* orig: e4 */ {
    public final int compare(Object p0, Object p1) {
        p0.c();
        p1.c();
        f.c(..).compareTo(f.c(..));
        return Date.compareTo(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_069 (orig: e5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_069
package io.sentry;

public final class AppClass_069 /* orig: e5 */ {
    public final List d;
    public HashMap e;

    public e5(List p0) {
        new Object();
        d = p0;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("items");
        p0.w(p1, d);
        if (if-eqz(e)) goto L_2d;
        e.keySet();
        Map.keySet(..).iterator();
      L_1b:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Set.iterator(..).next();
        xp5.z(e, Iterator.next(..), p0, Iterator.next(..), p1);
      L_2d:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_070 (orig: e6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_070
package io.sentry;

public final class AppClass_070 /* orig: e6 */ {
    public u a;
    public g6 b;
    public CopyOnWriteArrayList c;
    public r3 d;
    public String e;
    public d6 f;
    public c6 g;
    public c6 h;
    public Timer i;
    public AutoClosableReentrantLock j;
    public AutoClosableReentrantLock k;
    public AtomicBoolean l;
    public AtomicBoolean m;
    public TransactionNameSource n;
    public Instrumenter o;
    public c p;
    public l q;
    public p6 r;

    public final void A() {
        j.a();
        if (if-eqz(h)) goto L_1b;
        h.cancel();
        m.set(0);
        h = 0;
      L_1b:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_1f:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_27:
        throw this;
    }

    public final void B() {
        j.a();
        if (if-eqz(g)) goto L_1b;
        g.cancel();
        l.set(0);
        g = 0;
      L_1b:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_1f:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_27:
        throw this;
    }

    public final f1 C(h6 p0, n51 p1) {
        if (if-eqz(g)) goto L_d;
      L_d:
        o.equals(P);
        if (if-nez(Object.equals(..))) goto L_18;
      L_18:
        d.m();
        r3.m(..).getIgnoredSpanOrigins();
        i.a(e, v5.getIgnoredSpanOrigins(..));
        if (if-eqz(i.a(..))) goto L_2b;
      L_2a:
        return r2.a;
      L_2b:
        c.size();
        d.m();
        r3.m(..).getMaxSpans();
        if (if-ge(CopyOnWriteArrayList.size(..), v5.getMaxSpans(..))) goto L_b6;
        a.P(i, "parentSpanId is required");
        a.P(w, "operation is required");
        e6.B();
        new Object();
        d = this;
        VarHandle.storeStoreFence();
        new Object();
        g = 0;
        new AtomicBoolean(0);
        h = new AtomicBoolean(..);
        new ConcurrentHashMap();
        k = new ConcurrentHashMap(..);
        new ConcurrentHashMap();
        l = new ConcurrentHashMap(..);
        new ConcurrentHashMap();
        new ReentrantLock();
        c = p0;
        M = e;
        d = this;
        f = d;
        i = p1;
        j = new Object(..);
        if (if-eqz(c)) goto L_99;
        a = c;
      L_95:
        VarHandle.storeStoreFence();
      L_99:
        d.m();
        r3.m(..).getDateProvider();
        h4.b();
        a = h4.b(..);
      L_a8:
        e6.G(new Object(..));
        c.add(new Object(..));
        if (if-eqz(q)) goto L_b5;
        q.c(new Object(..));
      L_b5:
        return new Object(..);
      L_b6:
        d.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", v0);
        return new Object(..);
    }

    public final void D(SpanStatus p0, g4 p1, boolean p2, f0 p3) {
        if (if-eqz(p1)) goto L_a;
      L_a:
        if (if-nez(p1)) goto L_1a;
        d.m();
        r3.m(..).getDateProvider();
        h4.b();
      L_1a:
        c.iterator();
      L_20:
        CopyOnWriteArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        CopyOnWriteArrayList.iterator(..).next();
        i.getClass();
      L_32:
        new d6(1, p0);
        f = new d6(..);
        if (if-nez(g)) goto L_2de;
        if (if-eqz(g)) goto L_63;
        c.listIterator();
      L_4e:
        ListIterator.hasNext();
        if (if-eqz(ListIterator.hasNext(..))) goto L_63;
        ListIterator.next();
        if (if-nez(g)) goto L_4e;
        if (if-nez(b)) goto L_4e;
        return;
      L_63:
        new AtomicReference();
        new l41(7);
        e = this;
        i = j;
        v = new AtomicReference(..);
        VarHandle.storeStoreFence();
        j = new l41(..);
        b.x(b, h4.b(..));
        e6.F();
        Boolean.TRUE.equals(e6.F(..));
        if (if-eqz(Boolean.equals(..))) goto L_be;
        if (if-nez(v)) goto L_9b;
      L_9b:
      L_9d:
        Boolean.TRUE.equals(d);
        if (if-eqz(Boolean.equals(..))) goto L_be;
        d.m();
        r3.m(..).getTransactionProfiler();
        new AtomicReference(..).get();
        d.m();
        i1.i(this, AtomicReference.get(..), r3.m(..));
      L_be:
      L_bf:
        d.m();
        r3.m(..).isContinuousProfilingEnabled();
        if (if-eqz(v5.isContinuousProfilingEnabled(..))) goto L_f4;
        d.m();
        r3.m(..).getProfileLifecycle();
        if (if-ne(v5.getProfileLifecycle(..), ProfileLifecycle.TRACE)) goto L_f4;
        S.equals(u.e);
        if (if-eqz(u.equals(..))) goto L_f4;
        d.m();
        r3.m(..).getContinuousProfiler();
        n0.d(ProfileLifecycle.TRACE);
      L_f4:
        new AtomicReference(..).get();
        if (if-eqz(AtomicReference.get(..))) goto L_103;
        new AtomicReference(..).get();
        AtomicReference.get(..).clear();
      L_103:
        new Object();
        d = this;
        VarHandle.storeStoreFence();
        d.r(new Object(..));
        new d4(a);
        new ArrayList();
        W = new ArrayList(..);
        new HashMap();
        X = new HashMap(..);
        a.e();
        Double.valueOf(g4.e(..), u.e);
        U = Double.valueOf(..);
        a.d(b);
        Double.valueOf(g4.d(..), b);
        V = Double.valueOf(..);
        T = e;
        c.iterator();
      L_156:
        CopyOnWriteArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1ec;
        CopyOnWriteArrayList.iterator(..).next();
        if (if-nez(v)) goto L_16c;
      L_16c:
      L_16e:
        Boolean.TRUE.equals(a);
        if (if-eqz(Boolean.equals(..))) goto L_156;
        new Object();
        B = A;
        A = w;
        v = e;
        w = i;
        i = d;
        L = B;
        M = M;
        a.K(L);
        if (if-eqz(a.K(..))) goto L_1a4;
      L_1a4:
        new ConcurrentHashMap();
      L_1a9:
        N = new ConcurrentHashMap(..);
        a.K(l);
        if (if-eqz(a.K(..))) goto L_1b4;
      L_1b4:
        new ConcurrentHashMap();
      L_1b9:
        P = new ConcurrentHashMap(..);
        if (if-nez(b)) goto L_1c1;
      L_1c1:
        a.d(0);
        Double.valueOf(g4.d(..), a);
      L_1cd:
        e = Double.valueOf(..);
        a.e();
        Double.valueOf(g4.e(..), a);
        d = Double.valueOf(..);
        O = k;
        R.o();
        VarHandle.storeStoreFence();
        W.add(new Object(..));
      L_1ec:
        e.l(p);
        new h6(d, e, i, w, A, v, B, M);
        L.entrySet();
        Map.entrySet(..).iterator();
      L_216:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_232;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new d4(..).c(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_232:
        if (if-eqz(k)) goto L_261;
        k.entrySet();
        ConcurrentHashMap.entrySet(..).iterator();
      L_23c:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_261;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        if (if-nez(Map$Entry.getKey(..))) goto L_255;
      L_255:
        if (if-nez(Map$Entry.getValue(..))) goto L_25d;
        N.remove(Map$Entry.getKey(..));
      L_25d:
        N.put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_261:
        R.o();
        e.v(new h6(..));
        n.apiName();
        new e0(TransactionNameSource.apiName(..));
        Y = new e0(..);
        if (if-eqz(i)) goto L_2a2;
        j.a();
        if (if-eqz(i)) goto L_295;
        e6.B();
        e6.A();
        i.cancel();
        i = 0;
      L_295:
        AutoClosableReentrantLock.a(..).close();
      L_299:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(this);
      L_2a1:
        throw this;
      L_2a2:
        if (if-eqz(p2)) goto L_2ca;
        c.isEmpty();
        if (if-eqz(CopyOnWriteArrayList.isEmpty(..))) goto L_2ca;
        if (if-eqz(h)) goto L_2ca;
        d.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.DEBUG, "Dropping idle transaction %s because it has no child spans", v0);
        return;
      L_2ca:
        X.putAll(l);
        e6.k();
        d.y(SentryLevel.DEBUG, e6.k(..), p3, v5.getLogger(..));
      L_2de:
        return;
    }

    public final u E() {
        S.equals(u.e);
        if (if-nez(u.equals(..))) goto L_13;
        return S;
      L_13:
        d.m();
        r3.m(..).getContinuousProfiler();
        n0.e();
        return n0.e(..);
    }

    public final Boolean F() {
        if (if-nez(v)) goto L_a;
        return 0;
      L_a:
        return a;
    }

    public final void G(g6 p0) {
        d.m();
        r3.m(..).getThreadChecker();
        e6.E();
        e6.E(..).equals(u.e);
        if (if-nez(u.equals(..))) goto L_31;
        if (if-nez(v)) goto L_20;
      L_20:
      L_22:
        Boolean.TRUE.equals(a);
        if (if-eqz(Boolean.equals(..))) goto L_31;
        e6.E(..).toString();
        p0.r(u.toString(..), "profiler_id");
      L_31:
        a.c();
        String.valueOf(a.c(..), a);
        p0.r(String.valueOf(..), "thread.id");
        a.b();
        p0.r(a.b(..), "thread.name");
        return;
    }

    public final void H(c p0) {
        k.a();
        if (if-eqz(f)) goto L_6c;
        new AtomicReference();
        d.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_2c;
        d.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", v8);
      L_2c:
        e.b(0);
        k.b(..).p();
        new AtomicReference(..).set(w0.p(..));
        d.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error in the 'configureScope' callback.", w0.p(..));
      L_4b:
        new AtomicReference(..).get();
        d.m();
        p0.e(d, AtomicReference.get(..), r3.m(..), v, e, n);
        f = 0;
      L_6c:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_70:
        AutoClosableReentrantLock.a(..).close();
        c.addSuppressed(c);
      L_79:
        throw c;
    }

    public final void a(SpanStatus p0) {
        if (if-eqz(g)) goto L_25;
        d.m();
        r3.m(..).getLogger();
        if (if-nez(p0)) goto L_17;
      L_17:
        "null".name();
      L_1b:
        r0.f(SentryLevel.DEBUG, "The transaction is already finished. Status %s cannot be set", v3);
        return;
      L_25:
        B = v3;
        return;
    }

    public final z5 b() {
        b.b();
        return g6.b(..);
    }

    public final boolean c() {
        return g;
    }

    public final void d(SpanStatus p0, boolean p1, f0 p2) {
        if (if-eqz(g)) goto L_7;
        return;
      L_7:
        d.m();
        r3.m(..).getDateProvider();
        h4.b();
        new CopyOnWriteArrayList(c);
        new CopyOnWriteArrayList(..).size();
        new CopyOnWriteArrayList(..).listIterator(CopyOnWriteArrayList.size(..));
      L_24:
        ListIterator.hasPrevious();
        if (if-eqz(ListIterator.hasPrevious(..))) goto L_37;
        ListIterator.previous();
        j = 0;
        ListIterator.previous(..).x(p0, h4.b(..));
      L_37:
        e6.D(p0, h4.b(..), p1, p2);
        return;
    }

    public final void e() {
        e6.getStatus();
        e6.x(e6.getStatus(..), 0);
        return;
    }

    public final void f(String p0) {
        if (if-eqz(g)) goto L_1c;
        d.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.DEBUG, "The transaction is already finished. Description %s cannot be set", v3);
        return;
      L_1c:
        A = v3;
        return;
    }

    public final f1 g(String p0, String p1, g4 p2, Instrumenter p3, n51 p4) {
        if (if-eqz(g)) goto L_b;
      L_b:
        o.equals(p3);
        if (if-nez(Object.equals(..))) goto L_14;
      L_13:
        return r2.a;
      L_14:
        c.size();
        d.m();
        r3.m(..).getMaxSpans();
        if (if-ge(CopyOnWriteArrayList.size(..), v5.getMaxSpans(..))) goto L_2b;
        b.g(p0, p1, p2, p3, p4);
        return g6.g(..);
      L_2b:
        d.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", v5);
        return r2.a;
    }

    public final String getDescription() {
        return A;
    }

    public final String getName() {
        return e;
    }

    public final SpanStatus getStatus() {
        return B;
    }

    public final u h() {
        return a;
    }

    public final f1 i(String p0) {
        e6.y(p0, 0);
        return e6.y(..);
    }

    public final void j(String p0, Long p1, MeasurementUnit$Duration p2) {
        b.j(p0, p1, p2);
        return;
    }

    public final l6 k() {
        d.m();
        r3.m(..).isTraceSampling();
        if (if-eqz(v5.isTraceSampling(..))) goto L_1c;
        if (if-eqz(Q)) goto L_1c;
        e6.H(Q);
        Q.f();
        return c.f(..);
      L_1c:
        return 0;
    }

    public final boolean l() {
        return 0;
    }

    public final void m(Number p0, String p1) {
        b.m(p0, p1);
        return;
    }

    public final void n(Throwable p0) {
        if (if-eqz(g)) goto L_1b;
        d.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.DEBUG, "The transaction is already finished. Throwable cannot be set", 0);
        return;
      L_1b:
        e = SentryLevel.DEBUG;
        return;
    }

    public final void o(SpanStatus p0) {
        e6.x(p0, 0);
        return;
    }

    public final d p(List p0) {
        d.m();
        r3.m(..).isTraceSampling();
        if (if-eqz(v5.isTraceSampling(..))) goto L_1c;
        if (if-eqz(Q)) goto L_1c;
        e6.H(Q);
        d.j(Q, p0);
        return d.j(..);
      L_1c:
        return 0;
    }

    public final f1 q(String p0, String p1, g4 p2, Instrumenter p3) {
        new n51();
        e6.g(p0, p1, p2, p3, new n51(..));
        return e6.g(..);
    }

    public final void r(Object p0, String p1) {
        if (if-eqz(g)) goto L_1c;
        d.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.DEBUG, "The transaction is already finished. Data %s cannot be set", v4);
        return;
      L_1c:
        g6.r(SentryLevel.DEBUG, v4);
        return;
    }

    public final void s() {
        d.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_1b;
        d.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", 0);
      L_1b:
        e.b(0);
        k.b(..).w(v5.getLogger(..));
        SentryLevel.WARNING.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error in the 'configureScope' callback.", v5.getLogger(..));
      L_36:
        return;
    }

    public final f1 t() {
        new CopyOnWriteArrayList(c);
        new CopyOnWriteArrayList(..).size();
        new CopyOnWriteArrayList(..).listIterator(CopyOnWriteArrayList.size(..));
      L_f:
        ListIterator.hasPrevious();
        if (if-eqz(ListIterator.hasPrevious(..))) goto L_20;
        ListIterator.previous();
        if (if-nez(g)) goto L_f;
        return ListIterator.previous(..);
      L_20:
        return 0;
    }

    public final void u() {
        j.a();
        if (if-eqz(i)) goto L_53;
        if (if-eqz(h)) goto L_53;
        e6.B();
        l.set(1);
        new c6(this, 0);
        g = new c6(..);
        h.longValue();
        i.schedule(g, Long.longValue(..), v6);
        d.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.WARNING, "Failed to schedule finish timer", h);
        e6.getStatus();
        if (if-eqz(e6.getStatus(..))) goto L_46;
      L_46:
      L_48:
        e6.o(SpanStatus.OK);
        l.set(0);
      L_53:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_57:
        AutoClosableReentrantLock.a(..).close();
        l.addSuppressed(AutoClosableReentrantLock.a(..));
      L_5f:
        throw l;
    }

    public final h6 v() {
        return c;
    }

    public final g4 w() {
        return b;
    }

    public final void x(SpanStatus p0, g4 p1) {
        e6.D(p0, p1, 1, 0);
        return;
    }

    public final f1 y(String p0, String p1) {
        new n51();
        e6.g(p0, p1, 0, Instrumenter.SENTRY, new n51(..));
        return e6.g(..);
    }

    public final g4 z() {
        return a;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_071 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_071
package io.sentry;

public final class AppClass_071 /* orig: f */ {
    public ConcurrentHashMap A;
    public String B;
    public String L;
    public SentryLevel M;
    public ConcurrentHashMap N;
    public Long d;
    public Date e;
    public Long i;
    public String v;
    public String w;

    public f() {
        System.currentTimeMillis();
        new f(System.currentTimeMillis(..), v1);
        return;
    }

    public f(long p0) {
        new Object();
        new ConcurrentHashMap();
        A = new ConcurrentHashMap(..);
        System.nanoTime();
        Long.valueOf(System.nanoTime(..), v1);
        i = Long.valueOf(..);
        Long.valueOf(p0, v4);
        d = Long.valueOf(..);
        e = 0;
        return;
    }

    public static boolean b(f p0, f p1) {
        p0.c();
        f.c(..).getTime();
        p1.c();
        f.c(..).getTime();
        if (if-nez(Date.getTime(..))) goto L_44;
        a.q(v, v);
        if (if-eqz(a.q(..))) goto L_44;
        a.q(w, w);
        if (if-eqz(a.q(..))) goto L_44;
        a.q(B, B);
        if (if-eqz(a.q(..))) goto L_44;
        a.q(L, L);
        if (if-eqz(a.q(..))) goto L_44;
        if (if-ne(M, M)) goto L_44;
        return 1;
      L_44:
        return 0;
    }

    public final Date c() {
        if (if-eqz(e)) goto L_b;
        e.clone();
        return Date.clone(..);
      L_b:
        if (if-eqz(d)) goto L_1a;
        d.longValue();
        a.w(Long.longValue(..), v1);
        e = a.w(..);
        return a.w(..);
      L_1a:
        ra0.p("No timestamp set for breadcrumb");
        return 0;
    }

    public final int compareTo(Object p0) {
        i.compareTo(i);
        return Long.compareTo(..);
    }

    public final void d(Object p0, String p1) {
        if (if-nez(p1)) goto L_3;
        return;
      L_3:
        if (if-nez(p0)) goto L_b;
        A.remove(p1);
        return;
      L_b:
        A.put(p1, p0);
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
      L_4:
        if (if-eqz(p0)) goto L_8d;
        p0.getClass();
        if (if-eq(f.class, Object.getClass(..))) goto L_10;
      L_10:
        "http".equals(w);
        if (if-eqz(String.equals(..))) goto L_88;
        f.b(this, p0);
        if (if-eqz(f.b(..))) goto L_8d;
        A.get("status_code");
        A.get("status_code");
        a.q(Map.get(..), Map.get(..));
        if (if-eqz(a.q(..))) goto L_8d;
        A.get("url");
        A.get("url");
        a.q(Map.get(..), Map.get(..));
        if (if-eqz(a.q(..))) goto L_8d;
        A.get("method");
        A.get("method");
        a.q(Map.get(..), Map.get(..));
        if (if-eqz(a.q(..))) goto L_8d;
        A.get("http.fragment");
        A.get("http.fragment");
        a.q(Map.get(..), Map.get(..));
        if (if-eqz(a.q(..))) goto L_8d;
        A.get("http.query");
        A.get("http.query");
        a.q(Map.get(..), Map.get(..));
        if (if-eqz(a.q(..))) goto L_8d;
      L_86:
        return 1;
      L_88:
        f.b(1, Map.get(..));
        return f.b(..);
      L_8d:
        return 0;
    }

    public final int hashCode() {
        "http".equals(w);
        if (if-eqz(String.equals(..))) goto L_51;
        f.c();
        f.c(..).getTime();
        Long.valueOf(Date.getTime(..), w);
        A.get("status_code");
        A.get("url");
        A.get("method");
        A.get("http.fragment");
        A.get("http.query");
        Arrays.hashCode(v13);
        return Arrays.hashCode(..);
      L_51:
        Arrays.hashCode(..).c();
        f.c(..).getTime();
        Long.valueOf(Date.getTime(..), A);
        Arrays.hashCode(v13);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("timestamp");
        f.c();
        p0.w(p1, f.c(..));
        if (if-eqz(v)) goto L_1f;
        p0.q("message");
        p0.z(v);
      L_1f:
        if (if-eqz(w)) goto L_2d;
        p0.q("type");
        p0.z(w);
      L_2d:
        p0.q("data");
        p0.w(p1, A);
        if (if-eqz(B)) goto L_45;
        p0.q("category");
        p0.z(B);
      L_45:
        if (if-eqz(L)) goto L_53;
        p0.q("origin");
        p0.z(L);
      L_53:
        if (if-eqz(M)) goto L_61;
        p0.q("level");
        p0.w(p1, M);
      L_61:
        if (if-eqz(N)) goto L_7f;
        N.keySet();
        Map.keySet(..).iterator();
      L_6d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7f;
        Set.iterator(..).next();
        xp5.A(N, Iterator.next(..), p0, Iterator.next(..), p1);
      L_7f:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_072 (orig: f0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_072
package io.sentry;

public final class AppClass_072 /* orig: f0 */ {
    public static final HashMap h;
    public final HashMap a;
    public final ArrayList b;
    public final AutoClosableReentrantLock c;
    public a d;
    public a e;
    public a f;
    public i3 g;

    static <clinit>() {
        new HashMap();
        h = new HashMap(..);
        new HashMap(..).put("boolean", Boolean.class);
        new HashMap(..).put("char", Character.class);
        new HashMap(..).put("byte", Byte.class);
        new HashMap(..).put("short", Short.class);
        new HashMap(..).put("int", Integer.class);
        new HashMap(..).put("long", Long.class);
        new HashMap(..).put("float", Float.class);
        new HashMap(..).put("double", Double.class);
        return;
    }

    public f0() {
        new Object();
        new HashMap();
        a = new HashMap(..);
        new ArrayList();
        b = new ArrayList(..);
        new ReentrantLock();
        c = new ReentrantLock(..);
        d = 0;
        e = 0;
        f = 0;
        g = 0;
        return;
    }

    public final void a() {
        c.a();
        a.entrySet();
        HashMap.entrySet(..).iterator();
      L_10:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_37;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        if (if-eqz(Map$Entry.getKey(..))) goto L_33;
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).startsWith("sentry:");
        if (if-nez(String.startsWith(..))) goto L_10;
      L_33:
        Set.iterator(..).remove();
      L_37:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_3b:
        AutoClosableReentrantLock.a(..).close();
        Set.iterator(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_43:
        throw Set.iterator(..);
    }

    public final Object b(String p0) {
        c.a();
        a.get(p0);
        AutoClosableReentrantLock.a(..).close();
        return HashMap.get(..);
        AutoClosableReentrantLock.a(..).close();
        HashMap.get(..).addSuppressed(p0);
      L_19:
        throw HashMap.get(..);
    }

    public final Object c(Class p0, String p1) {
        c.a();
        a.get(p1);
        p0.isInstance(HashMap.get(..));
        if (if-eqz(Class.isInstance(..))) goto L_16;
        AutoClosableReentrantLock.a(..).close();
        return HashMap.get(..);
      L_16:
        p0.getCanonicalName();
        f0.h.get(Class.getCanonicalName(..));
        if (if-eqz(HashMap.get(..))) goto L_36;
        p0.isPrimitive();
        if (if-eqz(Class.isPrimitive(..))) goto L_36;
        if (if-eqz(HashMap.get(..))) goto L_36;
        HashMap.get(..).isInstance(HashMap.get(..));
        if (if-eqz(Class.isInstance(..))) goto L_36;
        AutoClosableReentrantLock.a(..).close();
        return HashMap.get(..);
      L_36:
        AutoClosableReentrantLock.a(..).close();
        return 0;
        AutoClosableReentrantLock.a(..).close();
        0.addSuppressed(Class.isInstance(..));
      L_44:
        throw 0;
    }

    public final void d(Object p0, String p1) {
        c.a();
        a.put(p1, p0);
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        a.addSuppressed(p0);
      L_18:
        throw a;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_073 (orig: f1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_073
package io.sentry;

public abstract class AppClass_073 /* orig: f1 */ {
    public abstract void a(SpanStatus p0) {
        // native or abstract
    }

    public abstract z5 b() {
        // native or abstract
    }

    public abstract boolean c() {
        // native or abstract
    }

    public abstract void e() {
        // native or abstract
    }

    public abstract void f(String p0) {
        // native or abstract
    }

    public abstract f1 g(String p0, String p1, g4 p2, Instrumenter p3, n51 p4) {
        // native or abstract
    }

    public abstract String getDescription() {
        // native or abstract
    }

    public abstract SpanStatus getStatus() {
        // native or abstract
    }

    public abstract f1 i(String p0) {
        // native or abstract
    }

    public abstract void j(String p0, Long p1, MeasurementUnit$Duration p2) {
        // native or abstract
    }

    public abstract l6 k() {
        // native or abstract
    }

    public abstract boolean l() {
        // native or abstract
    }

    public abstract void m(Number p0, String p1) {
        // native or abstract
    }

    public abstract void n(Throwable p0) {
        // native or abstract
    }

    public abstract void o(SpanStatus p0) {
        // native or abstract
    }

    public abstract d p(List p0) {
        // native or abstract
    }

    public abstract f1 q(String p0, String p1, g4 p2, Instrumenter p3) {
        // native or abstract
    }

    public abstract void r(Object p0, String p1) {
        // native or abstract
    }

    public abstract void s() {
        // native or abstract
    }

    public abstract h6 v() {
        // native or abstract
    }

    public abstract g4 w() {
        // native or abstract
    }

    public abstract void x(SpanStatus p0, g4 p1) {
        // native or abstract
    }

    public abstract f1 y(String p0, String p1) {
        // native or abstract
    }

    public abstract g4 z() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_074 (orig: f2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_074
package io.sentry;

public final class AppClass_074 /* orig: f2 */ {
    public static final f2 d;
    public static final f2 e;
    public static final f2 i;
    public static final f2 v;
    public static final f2 w;

    static <clinit>() {
        new Object();
        d = new Object(..);
        new Object();
        e = new Object(..);
        new Object();
        i = new Object(..);
        new Object();
        v = new Object(..);
        new Object();
        w = new Object(..);
        return;
    }

    public void A(Boolean p0) {
        return;
    }

    public void L() {
        return;
    }

    public f3 N() {
        return k2.a;
    }

    public void a(h1 p0) {
        return;
    }

    public void b(SentryLevel p0, Throwable p1, String p2, Object[] p3) {
        String.format(p2, p3);
        p1.toString();
        new StringWriter();
        new PrintWriter(new StringWriter(..));
        p1.printStackTrace(new PrintWriter(..));
        new StringWriter(..).toString();
        new StringBuilder();
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(": ");
        new StringBuilder(..).append(String.format(..));
        new StringBuilder(..).append(" \n ");
        new StringBuilder(..).append(Throwable.toString(..));
        new StringBuilder(..).append("\n");
        new StringBuilder(..).append(StringWriter.toString(..));
        new StringBuilder(..).toString();
        System.out.println(StringBuilder.toString(..));
        return;
    }

    public void c(long p0) {
        return;
    }

    public void close() {
        return;
    }

    public void d(SentryLevel p0, String p1, Throwable p2) {
        if (if-nez(p2)) goto L_9;
        f2.f(p0, p1, 0);
        return;
      L_9:
        0.toString();
        String.format(p1, v0);
        new StringWriter();
        new PrintWriter(new StringWriter(..));
        0.printStackTrace(new PrintWriter(..));
        new StringWriter(..).toString();
        new StringBuilder();
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(": ");
        new StringBuilder(..).append(String.format(..));
        new StringBuilder(..).append("\n");
        new StringBuilder(..).append(StringWriter.toString(..));
        new StringBuilder(..).toString();
        System.out.println(StringBuilder.toString(..));
        return;
    }

    public void e() {
        return;
    }

    public void f(SentryLevel p0, String p1, Object[] p2) {
        String.format(p1, p2);
        new StringBuilder();
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(": ");
        new StringBuilder(..).append(String.format(..));
        new StringBuilder(..).toString();
        System.out.println(StringBuilder.toString(..));
        return;
    }

    public void g() {
        return;
    }

    public boolean h(SentryLevel p0) {
        return 1;
    }

    public d3 i(e6 p0, List p1, v5 p2) {
        return 0;
    }

    public boolean isClosed() {
        return 0;
    }

    public boolean isRunning() {
        return 0;
    }

    public g j(v5 p0, c p1) {
        new Object();
        new ConcurrentHashMap();
        i = new ConcurrentHashMap(..);
        new CopyOnWriteArrayList();
        v = new CopyOnWriteArrayList(..);
        w = 0;
        new ReentrantLock();
        A = new ReentrantLock(..);
        d = d.d;
        e = p0;
        VarHandle.storeStoreFence();
        p0.getTransportGate();
        p0.getMaxQueueSize();
        p0.getEnvelopeDiskCache();
        p0.getLogger();
        p0.getDateProvider();
        new Object();
        a = v5.getEnvelopeDiskCache(..);
        b = v5.getLogger(..);
        VarHandle.storeStoreFence();
        new h0(4);
        new LinkedBlockingQueue();
        new ThreadPoolExecutor(1, 1, 0L, v13, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(..), new h0(..), new Object(..));
        e = 0;
        new q();
        w = new q(..);
        d = v5.getMaxQueueSize(..);
        i = v5.getLogger(..);
        v = v5.getDateProvider(..);
        VarHandle.storeStoreFence();
        new Object();
        b = p1;
        c = p0;
        d = new Object(..);
        p0.getProxy();
        if (if-eqz(v5.getProxy(..))) goto L_b5;
        Integer.parseInt(b);
        new InetSocketAddress(a, Integer.parseInt(..));
        new Proxy(Proxy$Type.HTTP, new InetSocketAddress(..));
        c.getLogger();
        db0.j("Failed to parse Sentry Proxy port: ", b, ". Proxy is ignored");
        r0.b(SentryLevel.ERROR, new Proxy(..), db0.j(..), 0);
      L_b5:
      L_b6:
        a = 0;
        if (if-eqz(0)) goto L_df;
        p0.getProxy();
        if (if-eqz(v5.getProxy(..))) goto L_df;
        p0.getProxy();
        p0.getProxy();
        if (if-eqz(c)) goto L_df;
        if (if-eqz(d)) goto L_df;
        new Authenticator();
        a = c;
        b = d;
        VarHandle.storeStoreFence();
        Authenticator.setDefault(new Authenticator(..));
      L_df:
        VarHandle.storeStoreFence();
        new Object();
        B = 0;
        d = new ThreadPoolExecutor(..);
        p0.getEnvelopeDiskCache();
        a.P(v5.getEnvelopeDiskCache(..), "envelopeCache is required");
        e = v5.getEnvelopeDiskCache(..);
        i = p0;
        v = new Object(..);
        a.P(v5.getTransportGate(..), "transportGate is required");
        w = v5.getTransportGate(..);
        A = new Object(..);
        VarHandle.storeStoreFence();
        return new Object(..);
    }

    public Future k(Runnable p0, long p1) {
        new g0(1);
        new FutureTask(new g0(..));
        return new FutureTask(..);
    }

    public u p() {
        return u.e;
    }

    public void pause() {
        return;
    }

    public void start() {
        return;
    }

    public void stop() {
        return;
    }

    public Future submit(Runnable p0) {
        new g0(1);
        new FutureTask(new g0(..));
        return new FutureTask(..);
    }

    public void w(a p0) {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_075 (orig: f3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_075
package io.sentry;

public abstract class AppClass_075 /* orig: f3 */ {
    public abstract b a(f p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_076 (orig: f4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_076
package io.sentry;

public final class AppClass_076 /* orig: f4 */ {
    public static final f4 c;
    public boolean a;
    public AutoClosableReentrantLock b;

    static <clinit>() {
        new Object();
        new ReentrantLock();
        b = new ReentrantLock(..);
        VarHandle.storeStoreFence();
        c = new Object(..);
        return;
    }

    public final void a() {
        b.a();
        if (if-nez(a)) goto L_10;
        a = 1;
      L_10:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_14:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_1c:
        throw this;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_077 (orig: f5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_077
package io.sentry;

public final class AppClass_077 /* orig: f5 */ extends g4 {
    public final Date d;
    public final long e;

    public f5() {
        a.v();
        System.nanoTime();
        new f5(a.v(..), System.nanoTime(..), v2);
        return;
    }

    public f5(Date p0, long p1) {
        new Object();
        d = p0;
        e = p1;
        return;
    }

    public final int b(g4 p0) {
        if (if-eqz(v0)) goto L_34;
        d.getTime();
        d.getTime();
        if (if-nez(v4)) goto L_27;
        Long.valueOf(e, v1);
        Long.valueOf(e, v1);
        Long.valueOf(..).compareTo(Long.valueOf(..));
        return Long.compareTo(..);
      L_27:
        Long.valueOf(e, v1);
        Long.valueOf(Date.getTime(..), v3);
        Long.valueOf(..).compareTo(Long.valueOf(..));
        return Long.compareTo(..);
      L_34:
        Long.compareTo(..).b(Long.valueOf(..));
        return g4.b(..);
    }

    public final long c(g4 p0) {
        if (if-eqz(v0)) goto L_c;
        return e;
      L_c:
        e.c(p0);
        return g4.c(..);
    }

    public final int compareTo(Object p0) {
        f5.b(p0);
        return f5.b(..);
    }

    public final long d(g4 p0) {
        if (if-eqz(p0)) goto L_21;
        if (if-eqz(v0)) goto L_21;
        f5.b(p0);
        if (if-gez(f5.b(..))) goto L_1a;
        f5.e();
        return f5.e(..);
      L_1a:
        p0.e();
        return f5.e(..);
      L_21:
        f5.e(..).d(f5.b(..));
        return g4.d(..);
    }

    public final long e() {
        d.getTime();
        return Date.getTime(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_078 (orig: f6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_078
package io.sentry;

public final class AppClass_078 /* orig: f6 */ {
    public Boolean A;
    public Session$State B;
    public Long L;
    public Double M;
    public final String N;
    public String O;
    public final String P;
    public final String Q;
    public String R;
    public final AutoClosableReentrantLock S;
    public ConcurrentHashMap T;
    public final Date d;
    public Date e;
    public final AtomicInteger i;
    public final String v;
    public final String w;

    public f6(Session$State p0, Date p1, Date p2, int p3, String p4, String p5, Boolean p6, Long p7, Double p8, String p9, String p10, String p11, String p12, String p13) {
        new Object();
        new ReentrantLock();
        S = new ReentrantLock(..);
        B = p0;
        d = p1;
        e = p2;
        new AtomicInteger(p3);
        i = new AtomicInteger(..);
        v = p4;
        w = p5;
        A = p6;
        L = p7;
        M = p8;
        N = p9;
        O = p10;
        P = p11;
        Q = p12;
        R = p13;
        return;
    }

    public final f6 a() {
        i.get();
        new f6(B, d, e, AtomicInteger.get(..), v, w, A, L, M, N, O, P, Q, R);
        return new f6(..);
    }

    public final void b(Date p0) {
        S.a();
        A = 0;
        if (if-ne(B, Session$State.Ok)) goto L_16;
        B = Session$State.Exited;
      L_16:
        if (if-eqz(p0)) goto L_1b;
        e = p0;
      L_1b:
        a.v();
        e = a.v(..);
      L_21:
        if (if-eqz(e)) goto L_57;
        e.getTime();
        d.getTime();
        Math.abs(Date.getTime(..), Session$State.Ok);
        Double.valueOf(Math.abs(..), Session$State.Ok);
        M = Double.valueOf(..);
        e.getTime();
        if (if-gez(e)) goto L_51;
        Math.abs(Date.getTime(..), Session$State.Ok);
      L_51:
        Long.valueOf(Math.abs(..), Session$State.Ok);
        L = Long.valueOf(..);
      L_57:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_5b:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(Long.valueOf(..));
      L_63:
        throw this;
    }

    public final Date c() {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.clone();
        return Date.clone(..);
    }

    public final Object clone() {
        f6.a();
        return f6.a(..);
    }

    public final boolean d(Session$State p0, String p1, boolean p2, String p3) {
        S.a();
        if (if-eqz(p0)) goto L_f;
        B = p0;
      L_f:
      L_10:
        if (if-eqz(p1)) goto L_15;
        O = p1;
      L_15:
        if (if-eqz(p2)) goto L_1d;
        i.addAndGet(1);
      L_1d:
        if (if-eqz(p3)) goto L_22;
        R = p3;
      L_22:
      L_23:
        if (if-eqz(1)) goto L_4e;
        A = 0;
        a.v();
        e = a.v(..);
        if (if-eqz(a.v(..))) goto L_4e;
        a.v(..).getTime();
        if (if-gez(0L)) goto L_3e;
        Math.abs(Date.getTime(..), p1);
      L_3e:
        Long.valueOf(Math.abs(..), p1);
        L = Long.valueOf(..);
      L_45:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(Long.valueOf(..));
      L_4d:
        throw this;
      L_4e:
        AutoClosableReentrantLock.a(..).close();
        return 1;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(w)) goto L_11;
        p0.q("sid");
        p0.z(w);
      L_11:
        if (if-eqz(v)) goto L_1d;
        p0.q("did");
        p0.z(v);
      L_1d:
        if (if-eqz(A)) goto L_2b;
        p0.q("init");
        p0.x(A);
      L_2b:
        p0.q("started");
        p0.w(p1, d);
        p0.q("status");
        B.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        p0.w(p1, String.toLowerCase(..));
        if (if-eqz(L)) goto L_57;
        p0.q("seq");
        p0.y(L);
      L_57:
        p0.q("errors");
        i.intValue();
        p0.v(AtomicInteger.intValue(..), Locale.ROOT);
        if (if-eqz(M)) goto L_74;
        p0.q("duration");
        p0.y(M);
      L_74:
        if (if-eqz(e)) goto L_82;
        p0.q("timestamp");
        p0.w(p1, e);
      L_82:
        if (if-eqz(R)) goto L_90;
        p0.q("abnormal_mechanism");
        p0.w(p1, R);
      L_90:
        p0.q("attrs");
        p0.k();
        p0.q("release");
        p0.w(p1, Q);
        if (if-eqz(P)) goto L_ae;
        p0.q("environment");
        p0.w(p1, P);
      L_ae:
        if (if-eqz(N)) goto L_ba;
        p0.q("ip_address");
        p0.w(p1, N);
      L_ba:
        if (if-eqz(O)) goto L_c8;
        p0.q("user_agent");
        p0.w(p1, O);
      L_c8:
        p0.m();
        if (if-eqz(T)) goto L_e9;
        T.keySet();
        Map.keySet(..).iterator();
      L_d7:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_e9;
        Set.iterator(..).next();
        xp5.A(T, Iterator.next(..), p0, Iterator.next(..), p1);
      L_e9:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_079 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_079
package io.sentry;

public final class AppClass_079 /* orig: g */ {
    public int d;
    public int e;
    public boolean i;
    public CircularFifoQueue v;

    public final boolean hasNext() {
        if (if-nez(i)) goto L_f;
        if (if-eq(d, i)) goto L_d;
      L_d:
        return 0;
      L_f:
        return 1;
    }

    public final Object next() {
        g.hasNext();
        if (if-eqz(g.hasNext(..))) goto L_1e;
        i = 0;
        e = d;
        if (if-lt(v3, w)) goto L_16;
      L_16:
      L_17:
        d = v3;
        return d;
      L_1e:
        ag5.q();
        return 0;
    }

    public final void remove() {
        if (if-eq(e, -1)) goto L_5e;
        if (if-ne(e, e)) goto L_13;
        CircularFifoQueue.remove();
        e = -1;
        return;
      L_13:
        if (if-ge(e, e)) goto L_23;
        if (if-ge(v5, i)) goto L_23;
        System.arraycopy(d, v5, d, e, i);
      L_23:
        if (if-eq(v5, i)) goto L_42;
        if (if-lt(v5, w)) goto L_33;
      L_31:
      L_33:
        if (if-gez(i)) goto L_39;
      L_39:
        if (if-lt(0, w)) goto L_23;
      L_42:
        e = -1;
        if (if-gez(i)) goto L_4b;
      L_4b:
        i = i;
        v = 0;
        if (if-gez(d)) goto L_5b;
      L_5b:
        d = d;
        return;
      L_5e:
        l.l();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_080 (orig: g0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_080
package io.sentry;

public final class AppClass_080 /* orig: g0 */ {
    public final int d;

    public g0(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final Object call() {
        e.c.a();
        return e.a(..);
        new ArrayList();
        return new ArrayList(..);
        return 0;
        InetAddress.getLocalHost();
        return InetAddress.getLocalHost(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_081 (orig: g1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_081
package io.sentry;

public abstract class AppClass_081 /* orig: g1 */ {
    public abstract h1 a(o6 p0, r3 p1, p6 p2, l p3) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_082 (orig: g2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_082
package io.sentry;

public final class AppClass_082 /* orig: g2 */ {
    public static final g2 a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final c a(BufferedInputStream p0) {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_083 (orig: g3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_083
package io.sentry;

public abstract class AppClass_083 /* orig: g3 */ {
    public abstract void A(Boolean p0) {
        // native or abstract
    }

    public abstract void L() {
        // native or abstract
    }

    public abstract f3 N() {
        // native or abstract
    }

    public abstract void e() {
        // native or abstract
    }

    public abstract u p() {
        // native or abstract
    }

    public abstract void pause() {
        // native or abstract
    }

    public abstract void stop() {
        // native or abstract
    }

    public abstract void w(a p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_084 (orig: g4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_084
package io.sentry;

public abstract class AppClass_084 /* orig: g4 */ {
    public int b(g4 p0) {
        g4.e();
        Long.valueOf(g4.e(..), v1);
        p0.e();
        Long.valueOf(g4.e(..), v1);
        Long.valueOf(..).compareTo(Long.valueOf(..));
        return Long.compareTo(..);
    }

    public long c(g4 p0) {
        g4.e();
        p0.e();
        return g4.e(..);
    }

    public int compareTo(Object p0) {
        g4.b(p0);
        return g4.b(..);
    }

    public long d(g4 p0) {
        if (if-eqz(p0)) goto L_d;
        g4.b(p0);
        if (if-gez(g4.b(..))) goto L_d;
        p0.e();
        return g4.e(..);
      L_d:
        g4.e(..).e();
        return g4.e(..);
    }

    public abstract long e() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_085 (orig: g5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_085
package io.sentry;

public final class AppClass_085 /* orig: g5 */ {
    public final int d;
    public v5 e;

    public g5(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final Object c() {
        i.h(e, "androidx.core.view.ScrollingView");
        Boolean.valueOf(i.h(..));
        return Boolean.valueOf(..);
        v5.b(e);
        return v5.b(..);
        new z1(e);
        return new z1(..);
        v5.a(e);
        return v5.a(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_086 (orig: g6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_086
package io.sentry;

public final class AppClass_086 /* orig: g6 */ {
    public g4 a;
    public g4 b;
    public h6 c;
    public e6 d;
    public Throwable e;
    public r3 f;
    public boolean g;
    public AtomicBoolean h;
    public n51 i;
    public i6 j;
    public ConcurrentHashMap k;
    public ConcurrentHashMap l;

    public final void a(SpanStatus p0) {
        B = p0;
        return;
    }

    public final z5 b() {
        if (if-nez(v)) goto L_e;
      L_e:
      L_10:
        new z5(d, e, a);
        return new z5(..);
    }

    public final boolean c() {
        return g;
    }

    public final void e() {
        g6.o(B);
        return;
    }

    public final void f(String p0) {
        A = p0;
        return;
    }

    public final f1 g(String p0, String p1, g4 p2, Instrumenter p3, n51 p4) {
        if (if-eqz(g)) goto L_7;
        return r2.a;
      L_7:
        new k6();
        new h6(d, new k6(..), e, p0, 0, v, 0, "manual");
        A = p1;
        P = p3;
        c = p2;
        d.C(new h6(..), p4);
        return e6.C(..);
    }

    public final String getDescription() {
        return A;
    }

    public final SpanStatus getStatus() {
        return B;
    }

    public final f1 i(String p0) {
        g6.y(p0, 0);
        return g6.y(..);
    }

    public final void j(String p0, Long p1, MeasurementUnit$Duration p2) {
        if (if-eqz(g)) goto L_1a;
        f.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set", v4);
        return;
      L_1a:
        MeasurementUnit$Duration.apiName();
        new k(SentryLevel.DEBUG, MeasurementUnit$Duration.apiName(..));
        l.put(v4, new k(..));
        if (if-eq(b, v5.getLogger(..))) goto L_39;
        l.containsKey(v4);
        if (if-nez(ConcurrentHashMap.containsKey(..))) goto L_39;
        d.j(v4, SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set");
      L_39:
        return;
    }

    public final boolean l() {
        return 0;
    }

    public final void m(Number p0, String p1) {
        if (if-eqz(g)) goto L_1a;
        f.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set", v5);
        return;
      L_1a:
        new k(SentryLevel.DEBUG, 0);
        l.put(v5, new k(..));
        if (if-eq(b, v5.getLogger(..))) goto L_36;
        l.containsKey(v5);
        if (if-nez(ConcurrentHashMap.containsKey(..))) goto L_36;
        d.m(SentryLevel.DEBUG, v5);
      L_36:
        return;
    }

    public final void n(Throwable p0) {
        e = p0;
        return;
    }

    public final void o(SpanStatus p0) {
        f.m();
        r3.m(..).getDateProvider();
        h4.b();
        g6.x(p0, h4.b(..));
        return;
    }

    public final d p(List p0) {
        d.p(p0);
        return e6.p(..);
    }

    public final f1 q(String p0, String p1, g4 p2, Instrumenter p3) {
        new n51();
        g6.g(p0, p1, p2, p3, new n51(..));
        return g6.g(..);
    }

    public final void r(Object p0, String p1) {
        if (if-nez(p1)) goto L_3;
        return;
      L_3:
        if (if-nez(p0)) goto L_b;
        k.remove(p1);
        return;
      L_b:
        k.put(p1, p0);
        return;
    }

    public final h6 v() {
        return c;
    }

    public final g4 w() {
        return b;
    }

    public final void x(SpanStatus p0, g4 p1) {
        if (if-nez(g)) goto L_c7;
        h.compareAndSet(0, 1);
        if (if-nez(AtomicBoolean.compareAndSet(..))) goto L_18;
      L_18:
        B = p0;
        if (if-nez(p1)) goto L_2a;
        f.m();
        r3.m(..).getDateProvider();
        h4.b();
      L_2a:
        b = h4.b(..);
        i.getClass();
        if (if-eqz(b)) goto L_b3;
        e.equals(e);
        if (if-eqz(k6.equals(..))) goto L_42;
      L_42:
        new ArrayList();
        c.iterator();
      L_4b:
        CopyOnWriteArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_67;
        CopyOnWriteArrayList.iterator(..).next();
        if (if-eqz(i)) goto L_4b;
        i.equals(e);
        if (if-eqz(k6.equals(..))) goto L_4b;
        new ArrayList(..).add(Iterator.next(..));
      L_67:
      L_68:
        new ArrayList(..).iterator();
      L_6e:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9b;
        List.iterator(..).next();
        if (if-eqz(0)) goto L_88;
        a.c(0);
        if (if-gez(a)) goto L_8a;
      L_88:
      L_8a:
        if (if-eqz(0)) goto L_98;
        if (if-eqz(b)) goto L_6e;
        b.c(0);
        if (if-lez(b)) goto L_6e;
      L_98:
      L_9b:
        if (if-eqz(b)) goto L_b3;
        if (if-eqz(b)) goto L_b3;
        if (if-eqz(b)) goto L_ad;
        b.c(b);
        if (if-lez(g4.c(..))) goto L_b3;
      L_ad:
        if (if-eqz(b)) goto L_b3;
        b = b;
      L_b3:
        if (if-eqz(e)) goto L_be;
        e.z(e, this, e);
      L_be:
        if (if-eqz(j)) goto L_c5;
        j.d(this);
      L_c5:
        g = 1;
      L_c7:
        return;
    }

    public final f1 y(String p0, String p1) {
        if (if-eqz(g)) goto L_7;
        return r2.a;
      L_7:
        d.getClass();
        new n51();
        new k6();
        new h6(d, new k6(..), e, p0, 0, v, 0, "manual");
        A = p1;
        P = Instrumenter.SENTRY;
        d.C(new h6(..), new n51(..));
        return e6.C(..);
    }

    public final g4 z() {
        return a;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_087 (orig: h)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_087
package io.sentry;

public abstract class AppClass_087 /* orig: h */ {
    public static final int[] a;

    static <clinit>() {
        ScopeType.values();
        a = ScopeType.values(..);
        ScopeType.CURRENT.ordinal();
        ScopeType.ISOLATION.ordinal();
        ScopeType.GLOBAL.ordinal();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_088 (orig: h0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_088
package io.sentry;

public final class AppClass_088 /* orig: h0 */ {
    public final int a;
    public int b;

    public h0(int p0) {
        a = p0;
        new Object();
        return;
    }

    public final Thread newThread(Runnable p0) {
        new StringBuilder("SentryAsyncConnection-");
        b = v4;
        new StringBuilder(..).append(b);
        new StringBuilder(..).toString();
        new Thread(p0, StringBuilder.toString(..));
        new Thread(..).setDaemon(1);
        return new Thread(..);
        p0.getClass();
        new StringBuilder("SentryReplayPersister-");
        b = v4;
        new StringBuilder(..).append(b);
        new StringBuilder(..).toString();
        new Thread(p0, StringBuilder.toString(..));
        new Thread(..).setDaemon(1);
        return new Thread(..);
        p0.getClass();
        new StringBuilder("SentryReplayIntegration-");
        b = v4;
        new StringBuilder(..).append(b);
        new StringBuilder(..).toString();
        new Thread(p0, StringBuilder.toString(..));
        new Thread(..).setDaemon(1);
        return new Thread(..);
        new StringBuilder("SentryExecutorServiceThreadFactory-");
        b = v4;
        new StringBuilder(..).append(b);
        new StringBuilder(..).toString();
        new Thread(p0, StringBuilder.toString(..));
        new Thread(..).setDaemon(1);
        return new Thread(..);
        new StringBuilder("SentryHostnameCache-");
        b = v4;
        new StringBuilder(..).append(b);
        new StringBuilder(..).toString();
        new Thread(p0, StringBuilder.toString(..));
        new Thread(..).setDaemon(1);
        return new Thread(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_089 (orig: h1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_089
package io.sentry;

public abstract class AppClass_089 /* orig: h1 */ {
    public abstract void d(SpanStatus p0, boolean p1, f0 p2) {
        // native or abstract
    }

    public abstract String getName() {
        // native or abstract
    }

    public abstract u h() {
        // native or abstract
    }

    public abstract f1 t() {
        // native or abstract
    }

    public abstract void u() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_090 (orig: h2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_090
package io.sentry;

public final class AppClass_090 /* orig: h2 */ {
    public static final h2 b;
    public v5 a;

    static <clinit>() {
        new Object();
        v5.empty();
        a = v5.empty(..);
        VarHandle.storeStoreFence();
        b = new Object(..);
        return;
    }

    public final void a(boolean p0) {
        return;
    }

    public final void b(long p0) {
        return;
    }

    public final f1 c() {
        return 0;
    }

    public final q0 clone() {
        return h2.b;
    }

    public final Object clone() {
        return h2.b;
    }

    public final boolean d() {
        return 1;
    }

    public final void e(f0 p0) {
        return;
    }

    public final void f(String p0, String p1) {
        return;
    }

    public final void g() {
        return;
    }

    public final p h() {
        return 0;
    }

    public final void i() {
        return;
    }

    public final boolean isEnabled() {
        return 0;
    }

    public final void j(f p0, f0 p1) {
        return;
    }

    public final u k(c p0, f0 p1) {
        return u.e;
    }

    public final boolean l() {
        return 1;
    }

    public final v5 m() {
        return a;
    }

    public final h1 n() {
        return 0;
    }

    public final void o(f p0) {
        return;
    }

    public final u p(b3 p0) {
        return u.e;
    }

    public final a q() {
        return e.d;
    }

    public final void r(o3 p0) {
        return;
    }

    public final a s() {
        return f.d;
    }

    public final u t(w5 p0, f0 p1) {
        return u.e;
    }

    public final u u(String p0, SentryLevel p1) {
        return u.e;
    }

    public final u v(q4 p0, f0 p1) {
        return u.e;
    }

    public final h1 w(o6 p0, p6 p1) {
        return t2.a;
    }

    public final u x(Throwable p0, f0 p1) {
        return u.e;
    }

    public final u y(c0 p0, l6 p1, f0 p2, d3 p3) {
        return u.e;
    }

    public final y0 z(String p0) {
        return l2.b;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_091 (orig: h3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_091
package io.sentry;

public abstract class AppClass_091 /* orig: h3 */ {
    public static final int[] a;
    public static final int[] b;

    static <clinit>() {
        RRWebEventType.values();
        b = RRWebEventType.values(..);
        RRWebEventType.IncrementalSnapshot.ordinal();
        RRWebEventType.Meta.ordinal();
        RRWebEventType.Custom.ordinal();
        RRWebIncrementalSnapshotEvent$IncrementalSource.values();
        a = RRWebIncrementalSnapshotEvent$IncrementalSource.values(..);
        Enum.ordinal();
        Enum.ordinal();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_092 (orig: h4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_092
package io.sentry;

public abstract class AppClass_092 /* orig: h4 */ {
    public abstract g4 b() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_093 (orig: h5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_093
package io.sentry;

public abstract class AppClass_093 /* orig: h5 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_094 (orig: h6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_094
package io.sentry;

public class AppClass_094 /* orig: h6 */ {
    public String A;
    public SpanStatus B;
    public ConcurrentHashMap L;
    public String M;
    public Map N;
    public ConcurrentHashMap O;
    public Instrumenter P;
    public c Q;
    public d R;
    public u S;
    public u d;
    public k6 e;
    public k6 i;
    public n6 v;
    public String w;

    public h6(u p0, k6 p1, k6 p2, String p3, String p4, n6 p5, SpanStatus p6, String p7) {
        new Object();
        new ConcurrentHashMap();
        L = new ConcurrentHashMap(..);
        M = "manual";
        new ConcurrentHashMap();
        N = new ConcurrentHashMap(..);
        P = Instrumenter.SENTRY;
        d.i();
        R = d.i(..);
        S = u.e;
        a.P(p0, "traceId is required");
        d = p0;
        a.P(p1, "spanId is required");
        e = p1;
        a.P(p3, "operation is required");
        w = p3;
        i = p2;
        A = p4;
        B = p6;
        M = p7;
        new Object(..).a(p5);
        y3.e();
        y3.e(..).m();
        y0.m(..).getThreadChecker();
        a.c();
        String.valueOf(a.c(..), p3);
        N.put("thread.id", String.valueOf(..));
        a.b();
        N.put("thread.name", a.b(..));
        return;
    }

    public h6(u p0, k6 p1, String p2, k6 p3) {
        new h6(p0, p1, p3, p2, 0, 0, 0, "manual");
        return;
    }

    public final void a(n6 p0) {
        v = p0;
        if (if-eqz(Q)) goto L_2a;
        if (if-nez(p0)) goto L_9;
      L_9:
        if (if-nez(a)) goto L_11;
      L_11:
        0.toString();
      L_15:
        Q.d("sentry-sampled", Object.toString(..));
        if (if-eqz(c)) goto L_24;
        if (if-eqz(f)) goto L_24;
        d = c;
      L_24:
        if (if-eqz(b)) goto L_2a;
        c = b;
      L_2a:
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        d.equals(d);
        if (if-eqz(u.equals(..))) goto L_45;
        e.equals(e);
        if (if-eqz(k6.equals(..))) goto L_45;
        a.q(i, i);
        if (if-eqz(a.q(..))) goto L_45;
        w.equals(w);
        if (if-eqz(String.equals(..))) goto L_45;
        a.q(A, A);
        if (if-eqz(a.q(..))) goto L_45;
        if (if-ne(B, B)) goto L_45;
        return 1;
      L_45:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v6);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("trace_id");
        d.serialize(p0, p1);
        p0.q("span_id");
        e.serialize(p0, p1);
        if (if-eqz(i)) goto L_25;
        p0.q("parent_span_id");
        i.serialize(p0, p1);
      L_25:
        p0.q("op");
        p0.z(w);
        if (if-eqz(A)) goto L_3d;
        p0.q("description");
        p0.z(A);
      L_3d:
        if (if-eqz(B)) goto L_4b;
        p0.q("status");
        p0.w(p1, B);
      L_4b:
        if (if-eqz(M)) goto L_59;
        p0.q("origin");
        p0.w(p1, M);
      L_59:
        L.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_6b;
        p0.q("tags");
        p0.w(p1, L);
      L_6b:
        N.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_7d;
        p0.q("data");
        p0.w(p1, N);
      L_7d:
        if (if-eqz(O)) goto L_9b;
        O.keySet();
        Map.keySet(..).iterator();
      L_89:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9b;
        Set.iterator(..).next();
        xp5.A(O, Iterator.next(..), p0, Iterator.next(..), p1);
      L_9b:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_095 (orig: i)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_095
package io.sentry;

public final class AppClass_095 /* orig: i */ extends c {
    public ScopeType A;
    public c i;
    public c v;
    public c w;

    public final boolean a(Object p0) {
        throw 0;
    }

    public final Set b() {
        i.y();
        d.entrySet();
        return ConcurrentHashMap.entrySet(..);
    }

    public final Object c(Object p0) {
        w.c(p0);
        if (if-eqz(c.c(..))) goto L_9;
        return c.c(..);
      L_9:
        c.c(p0);
        if (if-eqz(c.c(..))) goto L_12;
        return c.c(..);
      L_12:
        i.c(p0);
        return c.c(..);
    }

    public final a d() {
        w.d();
        if (if-eqz(c.d(..))) goto L_9;
        return c.d(..);
      L_9:
        c.d();
        if (if-eqz(c.d(..))) goto L_12;
        return c.d(..);
      L_12:
        i.d();
        return c.d(..);
    }

    public final e e() {
        w.e();
        if (if-eqz(c.e(..))) goto L_9;
        return c.e(..);
      L_9:
        c.e();
        if (if-eqz(c.e(..))) goto L_12;
        return c.e(..);
      L_12:
        i.e();
        return c.e(..);
    }

    public final g f() {
        w.f();
        if (if-eqz(c.f(..))) goto L_9;
        return c.f(..);
      L_9:
        c.f();
        if (if-eqz(c.f(..))) goto L_12;
        return c.f(..);
      L_12:
        i.f();
        return c.f(..);
    }

    public final n g() {
        w.g();
        if (if-eqz(c.g(..))) goto L_9;
        return c.g(..);
      L_9:
        c.g();
        if (if-eqz(c.g(..))) goto L_12;
        return c.g(..);
      L_12:
        i.g();
        return c.g(..);
    }

    public final w h() {
        w.h();
        if (if-eqz(c.h(..))) goto L_9;
        return c.h(..);
      L_9:
        c.h();
        if (if-eqz(c.h(..))) goto L_12;
        return c.h(..);
      L_12:
        i.h();
        return c.h(..);
    }

    public final h6 i() {
        w.i();
        if (if-eqz(c.i(..))) goto L_9;
        return c.i(..);
      L_9:
        c.i();
        if (if-eqz(c.i(..))) goto L_12;
        return c.i(..);
      L_12:
        i.i();
        return c.i(..);
    }

    public final Enumeration j() {
        i.y();
        d.keys();
        return ConcurrentHashMap.keys(..);
    }

    public final Object k(Object p0, String p1) {
        i.x();
        i.x(..).k(p0, p1);
        return c.k(..);
    }

    public final void l(c p0) {
        throw 0;
    }

    public final void m(a p0) {
        i.x();
        i.x(..).m(p0);
        return;
    }

    public final void n(b p0) {
        i.x();
        i.x(..).n(p0);
        return;
    }

    public final void o(e p0) {
        i.x();
        i.x(..).o(p0);
        return;
    }

    public final void p(g p0) {
        throw 0;
    }

    public final void q(j p0) {
        i.x();
        i.x(..).q(p0);
        return;
    }

    public final void r(n p0) {
        i.x();
        i.x(..).r(p0);
        return;
    }

    public final void s(q p0) {
        i.x();
        i.x(..).s(p0);
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        i.y();
        i.y(..).serialize(p0, p1);
        return;
    }

    public final void t(w p0) {
        i.x();
        i.x(..).t(p0);
        return;
    }

    public final void u(d0 p0) {
        i.x();
        i.x(..).u(p0);
        return;
    }

    public final void v(h6 p0) {
        i.x();
        i.x(..).v(p0);
        return;
    }

    public final c x() {
        A.ordinal();
        if (if-eq(h.a, 1)) goto L_1c;
        if (if-eq(h.a, 2)) goto L_19;
        if (if-eq(h.a, 3)) goto L_16;
        return w;
      L_16:
        return i;
      L_19:
        return v;
      L_1c:
        return w;
    }

    public final c y() {
        new c();
        new c(..).l(i);
        new c(..).l(v);
        new c(..).l(w);
        return new c(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_096 (orig: i0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_096
package io.sentry;

public final class AppClass_096 /* orig: i0 */ {
    public static i0 g;
    public static final AutoClosableReentrantLock h;
    public long a;
    public String b;
    public long c;
    public AtomicBoolean d;
    public g0 e;
    public ExecutorService f;

    static <clinit>() {
        new ReentrantLock();
        h = new ReentrantLock(..);
        return;
    }

    public static i0 b() {
        if (if-nez(i0.g)) goto L_4a;
        i0.h.a();
        if (if-nez(i0.g)) goto L_3d;
        new g0(0);
        new Object();
        new AtomicBoolean(0);
        d = new AtomicBoolean(..);
        new h0(0);
        Executors.newSingleThreadExecutor(new h0(..));
        f = Executors.newSingleThreadExecutor(..);
        a = 18000000L;
        e = new g0(..);
        new Object(..).c();
        VarHandle.storeStoreFence();
        g = new Object(..);
      L_3d:
        AutoClosableReentrantLock.a(..).close();
      L_41:
        AutoClosableReentrantLock.a(..).close();
        new Object(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_49:
        throw new Object(..);
      L_4a:
        return i0.g;
    }

    public final String a() {
        System.currentTimeMillis();
        if (if-gez(c)) goto L_17;
        d.compareAndSet(0, 1);
        if (if-eqz(AtomicBoolean.compareAndSet(..))) goto L_17;
        i0.c();
      L_17:
        return b;
    }

    public final void c() {
        new k4(18);
        e = this;
        VarHandle.storeStoreFence();
        f.submit(new k4(..));
        ExecutorService.submit(..).get(1000L, v2, TimeUnit.MILLISECONDS);
        return;
        System.currentTimeMillis();
        c = System.currentTimeMillis(..);
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
        System.currentTimeMillis();
        c = System.currentTimeMillis(..);
      L_30:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_097 (orig: i1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_097
package io.sentry;

public abstract class AppClass_097 /* orig: i1 */ {
    public abstract void a(h1 p0) {
        // native or abstract
    }

    public abstract void close() {
        // native or abstract
    }

    public abstract d3 i(e6 p0, List p1, v5 p2) {
        // native or abstract
    }

    public abstract boolean isRunning() {
        // native or abstract
    }

    public abstract void start() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_098 (orig: i2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_098
package io.sentry;

public final class AppClass_098 /* orig: i2 */ {
    public static final i2 d;

    static <clinit>() {
        new Object();
        d = new Object(..);
        return;
    }

    public final void b(SentryLevel p0, Throwable p1, String p2, Object[] p3) {
        return;
    }

    public final void d(SentryLevel p0, String p1, Throwable p2) {
        return;
    }

    public final void f(SentryLevel p0, String p1, Object[] p2) {
        return;
    }

    public final boolean h(SentryLevel p0) {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_099 (orig: i3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_099
package io.sentry;

public final class AppClass_099 /* orig: i3 */ {
    public Integer d;
    public List e;
    public HashMap i;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_27;
        p0.getClass();
        if (if-eq(i3.class, Object.getClass(..))) goto L_10;
      L_10:
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_27;
        a.q(e, e);
        if (if-eqz(a.q(..))) goto L_27;
        return 1;
      L_27:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v1);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_17;
        p0.q("segment_id");
        p0.y(d);
      L_17:
        if (if-eqz(i)) goto L_35;
        i.keySet();
        Map.keySet(..).iterator();
      L_23:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_35;
        Set.iterator(..).next();
        xp5.z(i, Iterator.next(..), p0, Iterator.next(..), p1);
      L_35:
        p0.m();
        A = 1;
        if (if-eqz(d)) goto L_4c;
        e.K();
        e.e();
        d.append("\n");
      L_4c:
        if (if-eqz(e)) goto L_53;
        p0.w(p1, e);
      L_53:
        A = 0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_100 (orig: i4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_100
package io.sentry;

public final class AppClass_100 /* orig: i4 */ {
    public final u d;
    public final s e;
    public final l6 i;
    public Date v;
    public HashMap w;

    public i4(u p0, s p1, l6 p2) {
        new Object();
        d = p0;
        e = p1;
        i = p2;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_11;
        p0.q("event_id");
        p0.w(p1, d);
      L_11:
        if (if-eqz(e)) goto L_1d;
        p0.q("sdk");
        p0.w(p1, e);
      L_1d:
        if (if-eqz(i)) goto L_29;
        p0.q("trace");
        p0.w(p1, i);
      L_29:
        if (if-eqz(v)) goto L_3b;
        p0.q("sent_at");
        a.B(v);
        p0.w(p1, a.B(..));
      L_3b:
        if (if-eqz(w)) goto L_59;
        w.keySet();
        Map.keySet(..).iterator();
      L_47:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_59;
        Set.iterator(..).next();
        xp5.z(w, Iterator.next(..), p0, Iterator.next(..), p1);
      L_59:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_101 (orig: i5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_101
package io.sentry;

public abstract class AppClass_101 /* orig: i5 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_102 (orig: i6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_102
package io.sentry;

public abstract class AppClass_102 /* orig: i6 */ {
    public abstract void d(g6 p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_103 (orig: j)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_103
package io.sentry;

public abstract class AppClass_103 /* orig: j */ {
    public static final int[] a;

    static <clinit>() {
        ScopeType.values();
        a = ScopeType.values(..);
        ScopeType.CURRENT.ordinal();
        ScopeType.ISOLATION.ordinal();
        ScopeType.GLOBAL.ordinal();
        ScopeType.COMBINED.ordinal();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_104 (orig: j0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_104
package io.sentry;

public final class AppClass_104 /* orig: j0 */ {
    public final int a;
    public final int b;

    public j0(int p0, int p1) {
        new Object();
        a = p0;
        b = p1;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_105 (orig: j1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_105
package io.sentry;

public abstract class AppClass_105 /* orig: j1 */ {
    public abstract g j(v5 p0, c p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_106 (orig: j2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_106
package io.sentry;

public final class AppClass_106 /* orig: j2 */ {
    public static final j2 a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_107 (orig: j3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_107
package io.sentry;

public final class AppClass_107 /* orig: j3 */ {
    public final o6 a;
    public final Double b;

    public j3(o6 p0, Double p1) {
        new Object();
        a = p0;
        b = p1;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_108 (orig: j4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_108
package io.sentry;

public final class AppClass_108 /* orig: j4 */ {
    public final int d;
    public Object e;
    public Object i;

    public j4(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final Object call() {
        d.getLogger();
        i.isRecycled();
        if (if-eqz(Bitmap.isRecycled(..))) goto L_1b;
      L_1b:
        new ByteArrayOutputStream();
        i.compress(Bitmap$CompressFormat.PNG, 0, new ByteArrayOutputStream(..));
        i.recycle();
        new ByteArrayOutputStream(..).size();
        if (if-gtz(ByteArrayOutputStream.size(..))) goto L_40;
        r0.f(SentryLevel.DEBUG, "Screenshot is 0 bytes, not attaching the image.", 0);
        new ByteArrayOutputStream(..).close();
      L_40:
        new ByteArrayOutputStream(..).toByteArray();
        new ByteArrayOutputStream(..).close();
      L_49:
        new ByteArrayOutputStream(..).close();
        Throwable.addSuppressed(new ByteArrayOutputStream(..));
      L_51:
        throw ByteArrayOutputStream.toByteArray(..);
      L_52:
        r0.d(SentryLevel.ERROR, "Compressing bitmap failed.", ByteArrayOutputStream.toByteArray(..));
      L_59:
        return ByteArrayOutputStream.toByteArray(..);
        n0.c(d, i);
        return n0.c(..);
        new ByteArrayOutputStream();
        new OutputStreamWriter(new ByteArrayOutputStream(..), o4.d);
        new BufferedWriter(new OutputStreamWriter(..));
        e.a(new BufferedWriter(..), i);
        new ByteArrayOutputStream(..).toByteArray();
        new BufferedWriter(..).close();
        new ByteArrayOutputStream(..).close();
        return ByteArrayOutputStream.toByteArray(..);
        new BufferedWriter(..).close();
        Throwable.addSuppressed(e);
      L_9b:
        throw ByteArrayOutputStream.toByteArray(..);
      L_9c:
        new ByteArrayOutputStream(..).close();
        Throwable.addSuppressed(e);
      L_a4:
        throw ByteArrayOutputStream.toByteArray(..);
        new ByteArrayOutputStream();
        new OutputStreamWriter(new ByteArrayOutputStream(..), o4.d);
        new BufferedWriter(new OutputStreamWriter(..));
        e.a(new BufferedWriter(..), i);
        new ByteArrayOutputStream(..).toByteArray();
        new BufferedWriter(..).close();
        new ByteArrayOutputStream(..).close();
        return ByteArrayOutputStream.toByteArray(..);
        new BufferedWriter(..).close();
        Throwable.addSuppressed(e);
      L_d7:
        throw ByteArrayOutputStream.toByteArray(..);
      L_d8:
        new ByteArrayOutputStream(..).close();
        Throwable.addSuppressed(e);
      L_e0:
        throw ByteArrayOutputStream.toByteArray(..);
        new ByteArrayOutputStream();
        new OutputStreamWriter(new ByteArrayOutputStream(..), o4.d);
        new BufferedWriter(new OutputStreamWriter(..));
        e.a(new BufferedWriter(..), i);
        new ByteArrayOutputStream(..).toByteArray();
        new BufferedWriter(..).close();
        new ByteArrayOutputStream(..).close();
        return ByteArrayOutputStream.toByteArray(..);
        new BufferedWriter(..).close();
        Throwable.addSuppressed(e);
      L_113:
        throw ByteArrayOutputStream.toByteArray(..);
      L_114:
        new ByteArrayOutputStream(..).close();
        Throwable.addSuppressed(e);
      L_11c:
        throw ByteArrayOutputStream.toByteArray(..);
        new ByteArrayOutputStream();
        new OutputStreamWriter(new ByteArrayOutputStream(..), o4.d);
        new BufferedWriter(new OutputStreamWriter(..));
        e.a(new BufferedWriter(..), i);
        new ByteArrayOutputStream(..).toByteArray();
        new BufferedWriter(..).close();
        new ByteArrayOutputStream(..).close();
        return ByteArrayOutputStream.toByteArray(..);
        new BufferedWriter(..).close();
        Throwable.addSuppressed(e);
      L_14f:
        throw ByteArrayOutputStream.toByteArray(..);
      L_150:
        new ByteArrayOutputStream(..).close();
        Throwable.addSuppressed(e);
      L_158:
        throw ByteArrayOutputStream.toByteArray(..);
        new ByteArrayOutputStream();
        new OutputStreamWriter(new ByteArrayOutputStream(..), o4.d);
        new BufferedWriter(new OutputStreamWriter(..));
        e.a(new BufferedWriter(..), i);
        new ByteArrayOutputStream(..).toByteArray();
        new BufferedWriter(..).close();
        new ByteArrayOutputStream(..).close();
        return ByteArrayOutputStream.toByteArray(..);
        new BufferedWriter(..).close();
        Throwable.addSuppressed(e);
      L_18b:
        throw ByteArrayOutputStream.toByteArray(..);
      L_18c:
        new ByteArrayOutputStream(..).close();
        Throwable.addSuppressed(e);
      L_194:
        throw ByteArrayOutputStream.toByteArray(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_109 (orig: j5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_109
package io.sentry;

public abstract class AppClass_109 /* orig: j5 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_110 (orig: j6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_110
package io.sentry;

public final class AppClass_110 /* orig: j6 */ {
    public final int d;
    public String e;

    public j6(int p0) {
        d = p0;
        new Object();
        return;
    }

    public Object c() {
        return e;
        e.equals("0000-0000");
        if (if-eqz(String.equals(..))) goto L_14;
      L_14:
        String.replace("-", "");
        return String.replace(..);
    }

    public void f(w0 p0) {
        p0.G(e);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_111 (orig: k)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_111
package io.sentry;

public final class AppClass_111 /* orig: k */ {
    public final int a;
    public Object b;
    public Object c;
    public Object d;

    public k(int p0) {
        a = p0;
        new u();
        new k6();
        new k(new u(..), new k6(..), 0);
        return;
        new Object();
        return;
    }

    public k(k p0) {
        a = 1;
        new k(b, c, d);
        return;
    }

    public k(u p0, k6 p1, c p2) {
        a = 1;
        new Object();
        b = p0;
        c = p1;
        a.p(p2, 0, 0, 0);
        d = a.p(..);
        return;
    }

    public k(Object p0, Object p1, Object p2, int p3) {
        a = p3;
        b = p0;
        c = p1;
        d = p2;
        new Object();
        return;
    }

    public void A() {
        k.b(0);
        k.b(..).A();
        return;
    }

    public b B() {
        b.m();
        b.B();
        c.B();
        d.B();
        w0.m(..).getMaxFeatureFlags();
        if (if-gtz(v5.getMaxFeatureFlags(..))) goto L_29;
      L_29:
        if (if-eqz(v4)) goto L_31;
      L_31:
      L_32:
        if (if-eqz(v4)) goto L_39;
      L_39:
      L_3a:
        if (if-eqz(v4)) goto L_41;
      L_41:
      L_42:
        if (if-nez(0)) goto L_46;
      L_46:
      L_48:
        if (if-nez(0)) goto L_4c;
      L_4c:
      L_4e:
        if (if-nez(0)) goto L_52;
      L_52:
      L_54:
        if (if-nez(a)) goto L_59;
      L_59:
        a.size();
      L_5d:
        if (if-nez(a)) goto L_61;
      L_61:
        a.size();
      L_65:
        if (if-nez(a)) goto L_68;
      L_68:
        a.size();
      L_6c:
        if (if-nez(CopyOnWriteArrayList.size(..))) goto L_73;
        if (if-nez(CopyOnWriteArrayList.size(..))) goto L_73;
        if (if-nez(CopyOnWriteArrayList.size(..))) goto L_73;
      L_72:
        return c.a;
      L_73:
        if (if-eqz(a)) goto L_89;
        if (if-gez(CopyOnWriteArrayList.size(..))) goto L_7e;
      L_7e:
        a.get(CopyOnWriteArrayList.size(..));
        if (if-nez(CopyOnWriteArrayList.get(..))) goto L_85;
      L_85:
        ts3.d();
        return 0;
      L_89:
        if (if-eqz(a)) goto L_99;
        if (if-gez(CopyOnWriteArrayList.size(..))) goto L_8e;
      L_8e:
        a.get(CopyOnWriteArrayList.size(..));
        if (if-nez(CopyOnWriteArrayList.get(..))) goto L_95;
      L_95:
        ts3.d();
        return 0;
      L_99:
        if (if-eqz(a)) goto L_a9;
        if (if-gez(CopyOnWriteArrayList.size(..))) goto L_9e;
      L_9e:
        a.get(CopyOnWriteArrayList.size(..));
        if (if-nez(CopyOnWriteArrayList.get(..))) goto L_a5;
      L_a5:
        ts3.d();
        return 0;
      L_a9:
        new LinkedHashMap(v5.getMaxFeatureFlags(..));
        new LinkedHashMap(..).size();
        new LinkedHashMap(..).values();
        new ArrayList(LinkedHashMap.values(..));
        Collections.reverse(new ArrayList(..));
        new CopyOnWriteArrayList(new ArrayList(..));
        new Object();
        new ReentrantLock();
        a = new CopyOnWriteArrayList(..);
        return new Object(..);
    }

    public f6 C() {
        d.C();
        if (if-eqz(w0.C(..))) goto L_b;
        return w0.C(..);
      L_b:
        c.C();
        if (if-eqz(w0.C(..))) goto L_16;
        return w0.C(..);
      L_16:
        b.C();
        return w0.C(..);
    }

    public void D(k p0) {
        k.b(0);
        k.b(..).D(p0);
        return;
    }

    public SentryLevel E() {
        d.E();
        if (if-eqz(w0.E(..))) goto L_b;
        return w0.E(..);
      L_b:
        c.E();
        if (if-eqz(w0.E(..))) goto L_16;
        return w0.E(..);
      L_16:
        b.E();
        return w0.E(..);
    }

    public k F() {
        k.b(0);
        k.b(..).F();
        return w0.F(..);
    }

    public void G(String p0) {
        k.b(0);
        k.b(..).G(p0);
        return;
    }

    public List H() {
        new CopyOnWriteArrayList();
        b.H();
        new CopyOnWriteArrayList(..).addAll(w0.H(..));
        c.H();
        new CopyOnWriteArrayList(..).addAll(w0.H(..));
        d.H();
        new CopyOnWriteArrayList(..).addAll(w0.H(..));
        return new CopyOnWriteArrayList(..);
    }

    public void I(q4 p0) {
        b.I(p0);
        return;
    }

    public k J(k3 p0) {
        k.b(0);
        k.b(..).J(p0);
        return w0.J(..);
    }

    public void K(m3 p0) {
        k.b(0);
        k.b(..).K(p0);
        return;
    }

    public void L(u p0) {
        b.L(p0);
        c.L(p0);
        d.L(p0);
        return;
    }

    public List M() {
        k.t();
        a.X(k.t(..));
        return a.X(..);
    }

    public o a() {
        d.a();
        if (if-eqz(w0.a(..))) goto L_b;
        return w0.a(..);
      L_b:
        c.a();
        if (if-eqz(w0.a(..))) goto L_16;
        return w0.a(..);
      L_16:
        b.a();
        return w0.a(..);
    }

    public w0 b(ScopeType p0) {
        if (if-eqz(p0)) goto L_27;
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_26;
        if (if-eq(Enum.ordinal(..), 2)) goto L_25;
        if (if-eq(Enum.ordinal(..), 3)) goto L_24;
        if (if-eq(Enum.ordinal(..), 4)) goto L_23;
      L_23:
        return this;
      L_24:
        return b;
      L_25:
        return c;
      L_26:
        return d;
      L_27:
        b.m();
        w0.m(..).getDefaultScopeType();
        Enum.ordinal();
        if (if-eq(j.a, 1)) goto L_40;
        if (if-eq(j.a, 2)) goto L_3f;
        if (if-eq(j.a, 3)) goto L_3e;
        return d;
      L_3e:
        return b;
      L_3f:
        return c;
      L_40:
        return d;
    }

    public f1 c() {
        d.c();
        if (if-eqz(w0.c(..))) goto L_b;
        return w0.c(..);
      L_b:
        c.c();
        if (if-eqz(w0.c(..))) goto L_16;
        return w0.c(..);
      L_16:
        b.c();
        return w0.c(..);
    }

    public void clear() {
        k.b(0);
        k.b(..).clear();
        return;
    }

    public w0 clone() {
        c.clone();
        d.clone();
        new k(b, w0.clone(..), w0.clone(..), 0);
        return new k(..);
    }

    public Object clone() {
        Object.clone();
        return Object.clone(..);
        Object.clone(..).clone();
        return k.clone(..);
    }

    public String d() {
        if (if-eqz(d)) goto L_f;
        d.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_f;
      L_f:
      L_11:
        new StringBuilder("00-");
        new StringBuilder(..).append(b);
        new StringBuilder(..).append("-");
        new StringBuilder(..).append(c);
        new StringBuilder(..).append("-");
        new StringBuilder(..).append("00");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public void e(f0 p0) {
        k.b(0);
        k.b(..).e(p0);
        return;
    }

    public void f(String p0, String p1) {
        k.b(0);
        k.b(..).f(p0, p1);
        return;
    }

    public f6 g() {
        k.b(0);
        k.b(..).g();
        return w0.g(..);
    }

    public a1 getClient() {
        d.getClient();
        if (if-nez(v1)) goto L_d;
        return w0.getClient(..);
      L_d:
        c.getClient();
        if (if-nez(v1)) goto L_1a;
        return w0.getClient(..);
      L_1a:
        b.getClient();
        return w0.getClient(..);
    }

    public Map getExtras() {
        new ConcurrentHashMap();
        b.getExtras();
        new ConcurrentHashMap(..).putAll(w0.getExtras(..));
        c.getExtras();
        new ConcurrentHashMap(..).putAll(w0.getExtras(..));
        d.getExtras();
        new ConcurrentHashMap(..).putAll(w0.getExtras(..));
        return new ConcurrentHashMap(..);
    }

    public Map getTags() {
        new ConcurrentHashMap();
        b.getTags();
        new ConcurrentHashMap(..).putAll(w0.getTags(..));
        c.getTags();
        new ConcurrentHashMap(..).putAll(w0.getTags(..));
        d.getTags();
        new ConcurrentHashMap(..).putAll(w0.getTags(..));
        return new ConcurrentHashMap(..);
    }

    public f0 getUser() {
        d.getUser();
        if (if-eqz(w0.getUser(..))) goto L_b;
        return w0.getUser(..);
      L_b:
        c.getUser();
        if (if-eqz(w0.getUser(..))) goto L_16;
        return w0.getUser(..);
      L_16:
        b.getUser();
        return w0.getUser(..);
    }

    public c i() {
        k.b(0);
        k.b(..).i();
        return w0.i(..);
    }

    public void j(f p0, f0 p1) {
        k.b(0);
        k.b(..).j(p0, p1);
        return;
    }

    public v5 m() {
        b.m();
        return w0.m(..);
    }

    public h1 n() {
        d.n();
        if (if-eqz(w0.n(..))) goto L_b;
        return w0.n(..);
      L_b:
        c.n();
        if (if-eqz(w0.n(..))) goto L_16;
        return w0.n(..);
      L_16:
        b.n();
        return w0.n(..);
    }

    public g o() {
        k.B();
        k.B(..).o();
        return b.o(..);
    }

    public u p() {
        d.p();
        u.e.equals(w0.p(..));
        if (if-nez(u.equals(..))) goto L_11;
        return w0.p(..);
      L_11:
        c.p();
        u.e.equals(w0.p(..));
        if (if-nez(u.equals(..))) goto L_20;
        return w0.p(..);
      L_20:
        b.p();
        return w0.p(..);
    }

    public void q(u p0) {
        k.b(0);
        k.b(..).q(p0);
        return;
    }

    public Queue r() {
        new ArrayList();
        b.r();
        new ArrayList(..).addAll(w0.r(..));
        c.r();
        new ArrayList(..).addAll(w0.r(..));
        d.r();
        new ArrayList(..).addAll(w0.r(..));
        Collections.sort(new ArrayList(..));
        d.m();
        w0.m(..).getMaxBreadcrumbs();
        n3.b(v5.getMaxBreadcrumbs(..));
        n3.b(..).addAll(new ArrayList(..));
        return n3.b(..);
    }

    public f6 s(l3 p0) {
        k.b(0);
        k.b(..).s(p0);
        return w0.s(..);
    }

    public List t() {
        new CopyOnWriteArrayList();
        b.t();
        new CopyOnWriteArrayList(..).addAll(w0.t(..));
        c.t();
        new CopyOnWriteArrayList(..).addAll(w0.t(..));
        d.t();
        new CopyOnWriteArrayList(..).addAll(w0.t(..));
        Collections.sort(new CopyOnWriteArrayList(..));
        return new CopyOnWriteArrayList(..);
    }

    public String toString() {
        Object.toString();
        return Object.toString(..);
        new StringBuilder("ReplayNetworkRequestOrResponse{size=");
        new StringBuilder(..).append(b);
        new StringBuilder(..).append(", body=");
        new StringBuilder(..).append(c);
        new StringBuilder(..).append(", headers=");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(125);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public c u() {
        b.u();
        c.u();
        d.u();
        b.m();
        w0.m(..).getDefaultScopeType();
        new c();
        i = w0.u(..);
        v = w0.u(..);
        w = w0.u(..);
        A = v5.getDefaultScopeType(..);
        VarHandle.storeStoreFence();
        return new c(..);
    }

    public String v() {
        d.v();
        if (if-eqz(w0.v(..))) goto L_b;
        return w0.v(..);
      L_b:
        c.v();
        if (if-eqz(w0.v(..))) goto L_16;
        return w0.v(..);
      L_16:
        b.v();
        return w0.v(..);
    }

    public void w(h1 p0) {
        k.b(0);
        k.b(..).w(p0);
        return;
    }

    public List x() {
        d.x();
        w0.x(..).isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_f;
        return w0.x(..);
      L_f:
        c.x();
        w0.x(..).isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_1e;
        return w0.x(..);
      L_1e:
        b.x();
        return w0.x(..);
    }

    public String y() {
        d.y();
        if (if-eqz(w0.y(..))) goto L_b;
        return w0.y(..);
      L_b:
        c.y();
        if (if-eqz(w0.y(..))) goto L_16;
        return w0.y(..);
      L_16:
        b.y();
        return w0.y(..);
    }

    public void z(Throwable p0, g6 p1, String p2) {
        b.z(p0, p1, p2);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_112 (orig: k0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_112
package io.sentry;

public final class AppClass_112 /* orig: k0 */ {
    public r3 a;

    public final void a(boolean p0) {
        a.a(p0);
        return;
    }

    public final void b(long p0) {
        a.b(p0, v2);
        return;
    }

    public final f1 c() {
        a.c();
        return r3.c(..);
    }

    public final q0 clone() {
        a.clone();
        return r3.clone(..);
    }

    public final Object clone() {
        a.clone();
        return r3.clone(..);
    }

    public final boolean d() {
        a.d();
        return r3.d(..);
    }

    public final void e(f0 p0) {
        a.e(p0);
        return;
    }

    public final void f(String p0, String p1) {
        a.f(p0, p1);
        return;
    }

    public final void g() {
        a.g();
        return;
    }

    public final p h() {
        a.h();
        return r3.h(..);
    }

    public final void i() {
        a.i();
        return;
    }

    public final boolean isEnabled() {
        a.isEnabled();
        return r3.isEnabled(..);
    }

    public final void j(f p0, f0 p1) {
        a.j(p0, p1);
        return;
    }

    public final u k(c p0, f0 p1) {
        a.k(p0, p1);
        return r3.k(..);
    }

    public final v5 m() {
        a.m();
        return r3.m(..);
    }

    public final h1 n() {
        a.n();
        return r3.n(..);
    }

    public final void o(f p0) {
        a.o(p0);
        return;
    }

    public final u p(b3 p0) {
        a.p(p0);
        return r3.p(..);
    }

    public final a q() {
        return g;
    }

    public final void r(o3 p0) {
        a.r(p0);
        return;
    }

    public final a s() {
        return f;
    }

    public final u t(w5 p0, f0 p1) {
        a.t(p0, p1);
        return r3.t(..);
    }

    public final u u(String p0, SentryLevel p1) {
        a.u(p0, p1);
        return r3.u(..);
    }

    public final u v(q4 p0, f0 p1) {
        a.v(p0, p1);
        return r3.v(..);
    }

    public final h1 w(o6 p0, p6 p1) {
        a.w(p0, p1);
        return r3.w(..);
    }

    public final u x(Throwable p0, f0 p1) {
        a.x(p0, p1);
        return r3.x(..);
    }

    public final u y(c0 p0, l6 p1, f0 p2, d3 p3) {
        a.y(p0, p1, p2, p3);
        return r3.y(..);
    }

    public final y0 z(String p0) {
        a.z("getCurrentScopes");
        return r3.z(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_113 (orig: k1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_113
package io.sentry;

public abstract class AppClass_113 /* orig: k1 */ {
    public abstract boolean a() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_114 (orig: k2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_114
package io.sentry;

public final class AppClass_114 /* orig: k2 */ {
    public static final k2 a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final b a(f p0) {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_115 (orig: k3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_115
package io.sentry;

public abstract class AppClass_115 /* orig: k3 */ {
    public abstract void a(k p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_116 (orig: k4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_116
package io.sentry;

public final class AppClass_116 /* orig: k4 */ {
    public final int d;
    public Object e;

    public k4(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final Object call() {
        e.getClass();
        InetAddress.getLocalHost();
        InetAddress.getLocalHost(..).getCanonicalHostName();
        b = InetAddress.getCanonicalHostName(..);
        System.currentTimeMillis();
        c = System.currentTimeMillis(..);
        d.set(0);
        return 0;
        d.set(0);
        throw System.currentTimeMillis(..);
        d.p();
        return c.p(..);
        c.p(..).p();
        Integer.valueOf(c.p(..));
        return Integer.valueOf(..);
        Integer.valueOf(..).p();
        return c.p(..);
        c.p(..).p();
        Integer.valueOf(c.p(..));
        return Integer.valueOf(..);
        Integer.valueOf(..).p();
        return c.p(..);
        c.p(..).p();
        return c.p(..);
        c.p(..).p();
        Integer.valueOf(c.p(..));
        return Integer.valueOf(..);
        Integer.valueOf(..).p();
        return c.p(..);
        c.p(..).p();
        Integer.valueOf(c.p(..));
        return Integer.valueOf(..);
        Integer.valueOf(..).p();
        return c.p(..);
        c.p(..).p();
        Integer.valueOf(c.p(..));
        return Integer.valueOf(..);
        Integer.valueOf(..).p();
        Integer.valueOf(c.p(..));
        return Integer.valueOf(..);
        Integer.valueOf(..).p();
        return c.p(..);
        c.p(..).p();
        Integer.valueOf(c.p(..));
        return Integer.valueOf(..);
        Integer.valueOf(..).p();
        return c.p(..);
        c.p(..).p();
        Integer.valueOf(c.p(..));
        return Integer.valueOf(..);
        Integer.valueOf(..).p();
        return c.p(..);
        c.p(..).p();
        Integer.valueOf(c.p(..));
        return Integer.valueOf(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_117 (orig: k5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_117
package io.sentry;

public abstract class AppClass_117 /* orig: k5 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_118 (orig: k6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_118
package io.sentry;

public final class AppClass_118 /* orig: k6 */ {
    public static final k6 e;
    public final e d;

    static <clinit>() {
        String.replace("-", "");
        String.replace(..).substring(0, 16);
        new k6(String.substring(..));
        e = new k6(..);
        return;
    }

    public k6() {
        new Object();
        new l(7);
        new e(new l(..));
        d = new e(..);
        return;
    }

    public k6(String p0) {
        new Object();
        Objects.requireNonNull(p0, "value is required");
        new j6(0);
        e = p0;
        VarHandle.storeStoreFence();
        new e(new j6(..));
        d = new e(..);
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_24;
        p0.getClass();
        if (if-eq(k6.class, Object.getClass(..))) goto L_f;
      L_f:
        d.a();
        d.a();
        e.a(..).equals(e.a(..));
        return String.equals(..);
      L_24:
        return 0;
    }

    public final int hashCode() {
        d.a();
        e.a(..).hashCode();
        return String.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        d.a();
        p0.z(e.a(..));
        return;
    }

    public final String toString() {
        d.a();
        return e.a(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_119 (orig: l)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_119
package io.sentry;

public abstract class AppClass_119 /* orig: l */ {
    public abstract void a(g6 p0) {
        // native or abstract
    }

    public abstract List b(String p0) {
        // native or abstract
    }

    public abstract void c(g6 p0) {
        // native or abstract
    }

    public abstract void close() {
        // native or abstract
    }

    public abstract void d(e6 p0) {
        // native or abstract
    }

    public abstract List e(h1 p0) {
        // native or abstract
    }

    public abstract void f(String p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_120 (orig: l0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_120
package io.sentry;

public abstract class AppClass_120 /* orig: l0 */ {
    public abstract void g(IConnectionStatusProvider$ConnectionStatus p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_121 (orig: l1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_121
package io.sentry;

public abstract class AppClass_121 /* orig: l1 */ {
    public abstract void K(v5 p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_122 (orig: l2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_122
package io.sentry;

public final class AppClass_122 /* orig: l2 */ {
    public static final l2 b;
    public e a;

    static <clinit>() {
        new Object();
        new l(4);
        new e(new l(..));
        a = new e(..);
        VarHandle.storeStoreFence();
        b = new Object(..);
        return;
    }

    public final void a(boolean p0) {
        return;
    }

    public final void b(long p0) {
        return;
    }

    public final f1 c() {
        return 0;
    }

    public final q0 clone() {
        return h2.b;
    }

    public final Object clone() {
        return h2.b;
    }

    public final boolean d() {
        return 1;
    }

    public final void e(f0 p0) {
        return;
    }

    public final void f(String p0, String p1) {
        return;
    }

    public final void g() {
        return;
    }

    public final p h() {
        return 0;
    }

    public final void i() {
        return;
    }

    public final boolean isEnabled() {
        return 0;
    }

    public final void j(f p0, f0 p1) {
        return;
    }

    public final u k(c p0, f0 p1) {
        return u.e;
    }

    public final boolean l() {
        return 1;
    }

    public final v5 m() {
        a.a();
        return e.a(..);
    }

    public final h1 n() {
        return 0;
    }

    public final void o(f p0) {
        return;
    }

    public final u p(b3 p0) {
        return u.e;
    }

    public final a q() {
        return e.d;
    }

    public final void r(o3 p0) {
        return;
    }

    public final a s() {
        return f.d;
    }

    public final u t(w5 p0, f0 p1) {
        return u.e;
    }

    public final u u(String p0, SentryLevel p1) {
        return u.e;
    }

    public final u v(q4 p0, f0 p1) {
        return u.e;
    }

    public final h1 w(o6 p0, p6 p1) {
        return t2.a;
    }

    public final u x(Throwable p0, f0 p1) {
        return u.e;
    }

    public final u y(c0 p0, l6 p1, f0 p2, d3 p3) {
        return u.e;
    }

    public final y0 z(String p0) {
        return l2.b;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_123 (orig: l3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_123
package io.sentry;

public abstract class AppClass_123 /* orig: l3 */ {
    public abstract void b(f6 p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_124 (orig: l4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_124
package io.sentry;

public final class AppClass_124 /* orig: l4 */ {
    public final int d;
    public long e;
    public d1 i;
    public Object v;
    public Object w;

    public l4(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final Object call() {
        File.exists();
        if (if-eqz(File.exists(..))) goto L_a2;
        File.getPath();
        a.N(e, v3, File.getPath(..));
        a.a(a.N(..));
        new String(a.a(..), "US-ASCII");
        new String(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_95;
        f0 = new String(..);
        e.call();
        P = Callable.call(..);
        new ByteArrayOutputStream();
        new OutputStreamWriter(new ByteArrayOutputStream(..), o4.d);
        new BufferedWriter(new OutputStreamWriter(..));
        i.a(new BufferedWriter(..), w);
        new ByteArrayOutputStream(..).toByteArray();
        new BufferedWriter(..).close();
        new ByteArrayOutputStream(..).close();
        File.delete();
        new BufferedWriter(..).close();
        Throwable.addSuppressed(new BufferedWriter(..));
      L_71:
        throw ByteArrayOutputStream.toByteArray(..);
      L_72:
        ByteArrayOutputStream.close();
        Throwable.addSuppressed(ByteArrayOutputStream.toByteArray(..));
      L_7a:
        throw ByteArrayOutputStream.toByteArray(..);
      L_7b:
        Throwable.getMessage();
        new StringBuilder("Failed to serialize profiling trace data\n");
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        new Exception(StringBuilder.toString(..));
        throw new Exception(..);
      L_91:
        File.delete();
        throw StringBuilder.toString(..);
      L_95:
        new Exception("Profiling trace file is empty");
        throw new Exception(..);
        ra0.h(new Exception(..));
      L_a1:
        return new Exception(..);
      L_a2:
        "Profiling trace file is empty".getName();
        db0.j("Dropping profiling trace data, because the file '", File.getName(..), "' doesn't exists");
        new Exception(db0.j(..));
        throw new Exception(..);
        if (if-eqz(a)) goto L_cc;
        o4.a(v, "Dropping profiling trace data, because the file '", e, new OutputStreamWriter(..), d);
      L_cc:
        if (if-eqz(b)) goto L_119;
        new ByteArrayOutputStream();
        new OutputStreamWriter(new ByteArrayOutputStream(..), c.a);
        new BufferedWriter(new OutputStreamWriter(..));
        i.a(new BufferedWriter(..), b);
        new ByteArrayOutputStream(..).toByteArray();
        new BufferedWriter(..).close();
        new ByteArrayOutputStream(..).close();
        new BufferedWriter(..).close();
        Throwable.addSuppressed(b);
      L_ff:
        throw ByteArrayOutputStream.toByteArray(..);
      L_100:
        new ByteArrayOutputStream(..).close();
        Throwable.addSuppressed(new ByteArrayOutputStream(..));
      L_108:
        throw ByteArrayOutputStream.toByteArray(..);
      L_109:
        w.d(SentryLevel.ERROR, "Could not serialize serializable", new ByteArrayOutputStream(..));
      L_110:
        if (if-eqz(ByteArrayOutputStream.toByteArray(..))) goto L_12c;
        o4.a(SentryLevel.ERROR, "Could not serialize serializable", e, new OutputStreamWriter(..), d);
      L_119:
        if (if-eqz(c)) goto L_12c;
        c.call();
        if (if-eqz(j4.call(..))) goto L_12c;
        o4.a(new ByteArrayOutputStream(..), ByteArrayOutputStream.toByteArray(..), e, new OutputStreamWriter(..), d);
      L_12b:
        return j4.call(..);
      L_12c:
        db0.j("Couldn't attach the attachment ", d, ".\nPlease check that either bytes, serializable, path or provider is set.");
        new Exception(db0.j(..));
        throw new Exception(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_125 (orig: l5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_125
package io.sentry;

public abstract class AppClass_125 /* orig: l5 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_126 (orig: l6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_126
package io.sentry;

public final class AppClass_126 /* orig: l6 */ {
    public final String A;
    public final String B;
    public final String L;
    public final String M;
    public final u N;
    public ConcurrentHashMap O;
    public final u d;
    public final String e;
    public final String i;
    public final String v;
    public final String w;

    public l6(u p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, u p8, String p9) {
        new Object();
        d = p0;
        e = p1;
        i = p2;
        v = p3;
        w = p4;
        A = p5;
        B = p6;
        M = p7;
        N = p8;
        L = p9;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("trace_id");
        p0.w(p1, d);
        p0.q("public_key");
        p0.z(e);
        if (if-eqz(i)) goto L_25;
        p0.q("release");
        p0.z(i);
      L_25:
        if (if-eqz(v)) goto L_31;
        p0.q("environment");
        p0.z(v);
      L_31:
        if (if-eqz(w)) goto L_3d;
        p0.q("user_id");
        p0.z(w);
      L_3d:
        if (if-eqz(A)) goto L_49;
        p0.q("transaction");
        p0.z(A);
      L_49:
        if (if-eqz(B)) goto L_55;
        p0.q("sample_rate");
        p0.z(B);
      L_55:
        if (if-eqz(L)) goto L_61;
        p0.q("sample_rand");
        p0.z(L);
      L_61:
        if (if-eqz(M)) goto L_6d;
        p0.q("sampled");
        p0.z(M);
      L_6d:
        if (if-eqz(N)) goto L_79;
        p0.q("replay_id");
        p0.w(p1, N);
      L_79:
        if (if-eqz(O)) goto L_97;
        O.keySet();
        Map.keySet(..).iterator();
      L_85:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_97;
        Set.iterator(..).next();
        xp5.A(O, Iterator.next(..), p0, Iterator.next(..), p1);
      L_97:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_127 (orig: m)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_127
package io.sentry;

public final class AppClass_127 /* orig: m */ {
    public final int d;
    public Map e;
    public v5 i;

    public m(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final q4 w(q4 p0, f0 p1) {
        i.isEnableDeduplication();
        if (if-eqz(v5.isEnableDeduplication(..))) goto L_60;
        p0.a();
        if (if-eqz(d4.a(..))) goto L_6e;
        e.containsKey(d4.a(..));
        if (if-nez(Map.containsKey(..))) goto L_4d;
        new ArrayList();
      L_22:
        d4.a(..).getCause();
        if (if-eqz(Throwable.getCause(..))) goto L_34;
        d4.a(..).getCause();
        new ArrayList(..).add(Throwable.getCause(..));
        d4.a(..).getCause();
      L_34:
        new ArrayList(..).iterator();
      L_38:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_49;
        ArrayList.iterator(..).next();
        e.containsKey(Iterator.next(..));
        if (if-eqz(Map.containsKey(..))) goto L_38;
      L_49:
        e.put(d4.a(..), 0);
      L_4d:
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Duplicate Exception detected. Event %s will be discarded.", v6);
      L_60:
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "Event deduplication is disabled.", 0);
      L_6e:
        return 0;
        SentryLevel.DEBUG.b("sentry:typeCheckHint");
        q6.class.isInstance(f0.b(..));
        if (if-nez(Class.isInstance(..))) goto L_80;
      L_80:
        0.e();
        if (if-nez(q4.e(..))) goto L_87;
      L_87:
        if (if-nez(d)) goto L_8c;
      L_8c:
        if (if-nez(v)) goto L_91;
      L_91:
        e.get(d);
        if (if-eqz(Map.get(..))) goto L_bb;
        Map.get(..).equals(v);
        if (if-nez(Long.equals(..))) goto L_bb;
        i.getLogger();
        r0.f(SentryLevel.INFO, "Event %s has been dropped due to multi-threaded deduplication", v6);
        SentryLevel.DEBUG.d(EventDropReason.MULTITHREADED_DEDUPLICATION, "sentry:eventDropReason");
      L_bb:
        SentryLevel.INFO.put(d, "Event %s has been dropped due to multi-threaded deduplication");
      L_be:
        return "Event deduplication is disabled.";
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_128 (orig: m0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_128
package io.sentry;

public abstract class AppClass_128 /* orig: m0 */ {
    public abstract IConnectionStatusProvider$ConnectionStatus I() {
        // native or abstract
    }

    public abstract boolean o0(l0 p0) {
        // native or abstract
    }

    public abstract void t0(l0 p0) {
        // native or abstract
    }

    public abstract String u() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_129 (orig: m1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_129
package io.sentry;

public final class AppClass_129 /* orig: m1 */ {
    public Runtime a;

    public final void a() {
        return;
    }

    public final void b(y2 p0) {
        a.totalMemory();
        a.freeMemory();
        Long.valueOf(Runtime.totalMemory(..), v1);
        b = Long.valueOf(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_130 (orig: m2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_130
package io.sentry;

public final class AppClass_130 /* orig: m2 */ {
    public static final m2 d;

    static <clinit>() {
        new Object();
        d = new Object(..);
        return;
    }

    public final void close() {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_131 (orig: m3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_131
package io.sentry;

public abstract class AppClass_131 /* orig: m3 */ {
    public abstract void c(h1 p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_132 (orig: m4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_132
package io.sentry;

public final class AppClass_132 /* orig: m4 */ {
    public boolean A;
    public d1 d;
    public w5 e;
    public i3 i;
    public File v;
    public r0 w;

    public final Object call() {
        new ByteArrayOutputStream();
        new OutputStreamWriter(new ByteArrayOutputStream(..), o4.d);
        new BufferedWriter(new OutputStreamWriter(..));
        new LinkedHashMap();
        d.a(new BufferedWriter(..), e);
        SentryItemType.ReplayEvent.getItemType();
        new ByteArrayOutputStream(..).toByteArray();
        new LinkedHashMap(..).put(SentryItemType.getItemType(..), ByteArrayOutputStream.toByteArray(..));
        new ByteArrayOutputStream(..).reset();
        if (if-eqz(i)) goto L_4d;
        d.a(new BufferedWriter(..), i);
        SentryItemType.ReplayRecording.getItemType();
        new ByteArrayOutputStream(..).toByteArray();
        new LinkedHashMap(..).put(SentryItemType.getItemType(..), ByteArrayOutputStream.toByteArray(..));
        new ByteArrayOutputStream(..).reset();
      L_4d:
        if (if-eqz(v)) goto L_6c;
        File.exists();
        if (if-eqz(File.exists(..))) goto L_6c;
        File.getPath();
        a.N(10485760L, i, File.getPath(..));
        if (if-lez(10485760L)) goto L_6c;
        SentryItemType.ReplayVideo.getItemType();
        new LinkedHashMap(..).put(SentryItemType.getItemType(..), a.N(..));
      L_6c:
        o4.j(new LinkedHashMap(..));
        new BufferedWriter(..).close();
        new ByteArrayOutputStream(..).close();
        if (if-eqz(v)) goto L_85;
        if (if-eqz(A)) goto L_82;
        File.getParentFile();
        a.m(File.getParentFile(..));
        return o4.j(..);
      L_82:
        File.delete();
      L_85:
        return o4.j(..);
      L_8a:
        new BufferedWriter(..).close();
        o4.j(..).addSuppressed(SentryItemType.getItemType(..));
      L_92:
        throw o4.j(..);
      L_93:
        new ByteArrayOutputStream(..).close();
        o4.j(..).addSuppressed(SentryItemType.getItemType(..));
      L_9b:
        throw o4.j(..);
      L_9c:
        w.d(SentryLevel.ERROR, "Could not serialize replay recording", o4.j(..));
        if (if-eqz(v)) goto L_b2;
        if (if-eqz(File.getParentFile(..))) goto L_af;
        File.getParentFile();
        a.m(File.getParentFile(..));
      L_af:
        File.delete();
      L_b2:
        return 0;
        if (if-eqz(v)) goto L_c4;
        if (if-eqz(0)) goto L_c1;
        File.getParentFile();
        a.m(File.getParentFile(..));
      L_c1:
        File.delete();
      L_c4:
        throw o4.j(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_133 (orig: m5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_133
package io.sentry;

public final class AppClass_133 /* orig: m5 */ {
    public Long a;
    public Long b;
    public String c;
    public Long d;
    public Long e;

}


// ============================================================
// CLASS: io.sentry.AppClass_134 (orig: m6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_134
package io.sentry;

public final class AppClass_134 /* orig: m6 */ {
    public final v5 a;

    public m6(v5 p0) {
        new Object();
        a = p0;
        return;
    }

    public final n6 a(j3 p0) {
        if (if-eqz(v)) goto L_d;
        a.b(v);
        return a.b(..);
      L_d:
        a.getProfilesSampler();
        a.getProfilesSampleRate();
        if (if-eqz(v5.getProfilesSampleRate(..))) goto L_28;
        Double.doubleValue();
        b.doubleValue();
        if (if-ltz(v)) goto L_28;
      L_28:
      L_29:
        Boolean.valueOf(0);
        a.getTracesSampler();
        if (if-eqz(v5.getTracesSampler(..))) goto L_6b;
        a.getTracesSampler();
        Object.getClass();
        ApplicationExtensionsKt.a(p0);
        a.getLogger();
        r0.d(SentryLevel.ERROR, "Error in the 'TracesSamplerCallback' callback.", v5.getTracesSampler(..));
      L_50:
        if (if-eqz(0)) goto L_6b;
        0.doubleValue();
        b.doubleValue();
        if (if-ltz(a)) goto L_61;
      L_61:
        Boolean.valueOf(1);
        new n6(Boolean.valueOf(..), 0, b, Boolean.valueOf(..), v5.getProfilesSampleRate(..));
        return new n6(..);
      L_6b:
        if (if-eqz(V)) goto L_76;
        a.b(V);
        return a.b(..);
      L_76:
        a.b(..).getTracesSampleRate();
        a.b(..).getBackpressureMonitor();
        b.a();
        Math.pow(Color(0x40000000), v11, SentryLevel.ERROR, Double.doubleValue(..));
        if (if-nez(v5.getTracesSampleRate(..))) goto L_8c;
      L_8c:
        Double.doubleValue();
        Double.valueOf(Double.doubleValue(..), Boolean.valueOf(..));
      L_95:
        if (if-eqz(Double.valueOf(..))) goto L_af;
        Double.valueOf(..).doubleValue();
        b.doubleValue();
        if (if-ltz(b.a(..))) goto L_a6;
      L_a6:
        Boolean.valueOf(Boolean.valueOf(..));
        new n6(Boolean.valueOf(..), Double.valueOf(..), b, Boolean.valueOf(..), v5.getProfilesSampleRate(..));
        return new n6(..);
      L_af:
        new n6(Boolean.FALSE, 0, b, Boolean.FALSE, 0);
        return new n6(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_135 (orig: n)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_135
package io.sentry;

public final class AppClass_135 /* orig: n */ extends TimerTask {
    public final ArrayList d;
    public final p e;

    public n(p p0, ArrayList p1) {
        e = p0;
        d = p1;
        new TimerTask();
        return;
    }

    public final void run() {
        System.currentTimeMillis();
        if (if-gtz(i)) goto L_12;
      L_12:
        d.clear();
        i = System.currentTimeMillis(..);
        g.getDateProvider();
        h4.b();
        h4.b(..).e();
        new Object();
        a = 0;
        b = 0;
        c = 0;
        d = g4.e(..);
        VarHandle.storeStoreFence();
        d.iterator();
      L_3e:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4e;
        ArrayList.iterator(..).next();
        Iterator.next(..).b(new Object(..));
      L_4e:
        c.values();
        ConcurrentHashMap.values(..).iterator();
      L_58:
        Collection.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8d;
        Collection.iterator(..).next();
        a.add(new Object(..));
        if (if-eqz(b)) goto L_58;
        g.getDateProvider();
        h4.b();
        h4.b(..).e();
        if (if-lez(c)) goto L_58;
        d.add(b);
      L_8d:
        d.iterator();
      L_91:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a1;
        ArrayList.iterator(..).next();
        e.e(Iterator.next(..));
      L_a1:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_136 (orig: n0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_136
package io.sentry;

public abstract class AppClass_136 /* orig: n0 */ {
    public abstract void a(boolean p0) {
        // native or abstract
    }

    public abstract void b(ProfileLifecycle p0, m6 p1) {
        // native or abstract
    }

    public abstract void c() {
        // native or abstract
    }

    public abstract void d(ProfileLifecycle p0) {
        // native or abstract
    }

    public abstract u e() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_137 (orig: n1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_137
package io.sentry;

public abstract class AppClass_137 /* orig: n1 */ {
    public abstract Object a(x1 p0, r0 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_138 (orig: n2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_138
package io.sentry;

public final class AppClass_138 /* orig: n2 */ {
    public static final n2 a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final c1 a(y0 p0) {
        return m2.d;
    }

    public final void close() {
        return;
    }

    public final y0 get() {
        return l2.b;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_139 (orig: n3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_139
package io.sentry;

public final class AppClass_139 /* orig: n3 */ {
    public h1 a;
    public WeakReference b;
    public f0 c;
    public String d;
    public o e;
    public ArrayList f;
    public Queue g;
    public ConcurrentHashMap h;
    public ConcurrentHashMap i;
    public CopyOnWriteArrayList j;
    public v5 k;
    public f6 l;
    public AutoClosableReentrantLock m;
    public AutoClosableReentrantLock n;
    public AutoClosableReentrantLock o;
    public c p;
    public CopyOnWriteArrayList q;
    public k r;
    public u s;
    public a1 t;
    public Map u;
    public b v;

    public n3(v5 p0) {
        new Object();
        new WeakReference(0);
        b = new WeakReference(..);
        new ArrayList();
        f = new ArrayList(..);
        new ConcurrentHashMap();
        h = new ConcurrentHashMap(..);
        new ConcurrentHashMap();
        i = new ConcurrentHashMap(..);
        new CopyOnWriteArrayList();
        j = new CopyOnWriteArrayList(..);
        new ReentrantLock();
        m = new ReentrantLock(..);
        new ReentrantLock();
        n = new ReentrantLock(..);
        new ReentrantLock();
        o = new ReentrantLock(..);
        new c();
        p = new c(..);
        new CopyOnWriteArrayList();
        q = new CopyOnWriteArrayList(..);
        s = u.e;
        t = o2.d;
        new WeakHashMap();
        Collections.synchronizedMap(new WeakHashMap(..));
        u = Collections.synchronizedMap(..);
        a.P(p0, "SentryOptions is required.");
        k = p0;
        k.getMaxBreadcrumbs();
        n3.b(v5.getMaxBreadcrumbs(..));
        g = n3.b(..);
        p0.getMaxFeatureFlags();
        if (if-lez(v5.getMaxFeatureFlags(..))) goto L_88;
        new Object();
        new ReentrantLock();
        new CopyOnWriteArrayList();
        a = new CopyOnWriteArrayList(..);
      L_88:
      L_8a:
        v = c.a;
        new k(1);
        r = new k(..);
        return;
    }

    public static Queue b(int p0) {
        if (if-lez(p0)) goto L_16;
        new CircularFifoQueue(p0);
        new Object();
        d = new CircularFifoQueue(..);
        new ReentrantLock();
        e = new ReentrantLock(..);
        return new Object(..);
      L_16:
        new DisabledQueue();
        return new DisabledQueue(..);
    }

    public final void A() {
        n.a();
        a = 0;
        AutoClosableReentrantLock.a(..).close();
        k.getScopeObservers();
        List.iterator();
      L_16:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_29;
        List.iterator(..).next();
        Iterator.next(..).v(0);
        Iterator.next(..).r(0, this);
      L_29:
        return;
        List.iterator(..).close();
        Throwable.addSuppressed(List.iterator(..));
      L_33:
        throw this;
    }

    public final b B() {
        return v;
    }

    public final f6 C() {
        return l;
    }

    public final void D(k p0) {
        r = p0;
        new h6(b, c, "default", 0);
        M = "auto";
        k.getScopeObservers();
        List.iterator();
      L_20:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_30;
        List.iterator(..).next();
        Iterator.next(..).r(new h6(..), this);
      L_30:
        return;
    }

    public final SentryLevel E() {
        return 0;
    }

    public final k F() {
        return r;
    }

    public final void G(String p0) {
        d = p0;
        p.d();
        if (if-nez(c.d(..))) goto L_12;
        new Object();
        p.m(new Object(..));
      L_12:
        if (if-nez(p0)) goto L_18;
        M = 0;
      L_18:
        new ArrayList(1);
        new ArrayList(..).add(0);
        M = new ArrayList(..);
      L_23:
        k.getScopeObservers();
        List.iterator();
      L_2d:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        List.iterator(..).next();
        Iterator.next(..).s(p);
      L_3d:
        return;
    }

    public final List H() {
        new CopyOnWriteArrayList(q);
        return new CopyOnWriteArrayList(..);
    }

    public final void I(q4 p0) {
        k.isTracingEnabled();
        if (if-eqz(v5.isTracingEnabled(..))) goto L_57;
        p0.a();
        if (if-eqz(d4.a(..))) goto L_57;
        p0.a();
        a.P(d4.a(..), "throwable cannot be null");
      L_19:
        d4.a(..).getCause();
        if (if-eqz(Throwable.getCause(..))) goto L_2a;
        d4.a(..).getCause();
        if (if-eq(Throwable.getCause(..), d4.a(..))) goto L_2a;
        d4.a(..).getCause();
      L_2a:
        u.get(Throwable.getCause(..));
        if (if-eqz(Map.get(..))) goto L_57;
        e.i();
        if (if-nez(c.i(..))) goto L_4d;
        a.get();
        if (if-eqz(Reference.get(..))) goto L_4d;
        Reference.get(..).v();
        e.v(f1.v(..));
      L_4d:
        if (if-nez(Z)) goto L_57;
        if (if-eqz(b)) goto L_57;
        Z = b;
      L_57:
        return;
    }

    public final k J(k3 p0) {
        o.a();
        p0.a(r);
        new k(r);
        AutoClosableReentrantLock.a(..).close();
        return new k(..);
        AutoClosableReentrantLock.a(..).close();
        r.addSuppressed(new k(..));
      L_1f:
        throw r;
    }

    public final void K(m3 p0) {
        n.a();
        p0.c(a);
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        a.addSuppressed(p0);
      L_18:
        throw a;
    }

    public final void L(u p0) {
        return;
    }

    public final List M() {
        a.X(j);
        return a.X(..);
    }

    public final o a() {
        return e;
    }

    public final f1 c() {
        b.get();
        if (if-eqz(Reference.get(..))) goto L_b;
        return Reference.get(..);
      L_b:
        if (if-eqz(a)) goto L_16;
        a.t();
        if (if-eqz(h1.t(..))) goto L_16;
        return h1.t(..);
      L_16:
        return a;
    }

    public final void clear() {
        c = 0;
        e = 0;
        d = 0;
        f.clear();
        g.clear();
        k.getScopeObservers();
        List.iterator();
      L_1b:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        List.iterator(..).next();
        Iterator.next(..).p(g);
      L_2d:
        h.clear();
        i.clear();
        j.clear();
        n3.A();
        q.clear();
        return;
    }

    public final w0 clone() {
        new Object();
        new WeakReference(0);
        b = new WeakReference(..);
        new ArrayList();
        f = new ArrayList(..);
        new ConcurrentHashMap();
        h = new ConcurrentHashMap(..);
        new ConcurrentHashMap();
        i = new ConcurrentHashMap(..);
        new CopyOnWriteArrayList();
        j = new CopyOnWriteArrayList(..);
        new ReentrantLock();
        m = new ReentrantLock(..);
        new ReentrantLock();
        n = new ReentrantLock(..);
        new ReentrantLock();
        o = new ReentrantLock(..);
        new c();
        p = new c(..);
        new CopyOnWriteArrayList();
        q = new CopyOnWriteArrayList(..);
        s = u.e;
        t = o2.d;
        new WeakHashMap();
        Collections.synchronizedMap(new WeakHashMap(..));
        u = Collections.synchronizedMap(..);
        a = a;
        b = b;
        l = l;
        k = k;
        t = t;
        if (if-eqz(c)) goto L_a5;
        new Object();
        d = d;
        i = i;
        e = e;
        v = v;
        w = w;
        A = A;
        a.K(B);
        B = a.K(..);
        a.K(L);
        L = a.K(..);
      L_a5:
      L_a6:
        c = 0;
        d = d;
        s = s;
        if (if-eqz(e)) goto L_f9;
        new Object();
        d = d;
        w = w;
        e = e;
        i = i;
        a.K(A);
        A = a.K(..);
        a.K(B);
        B = a.K(..);
        a.K(M);
        M = a.K(..);
        a.K(P);
        P = a.K(..);
        v = v;
        N = N;
        L = L;
        O = O;
      L_f9:
        e = new Object(..);
        new ArrayList(f);
        f = new ArrayList(..);
        new CopyOnWriteArrayList(j);
        j = new CopyOnWriteArrayList(..);
        g.toArray(L);
        k.getMaxBreadcrumbs();
        n3.b(v5.getMaxBreadcrumbs(..));
      L_123:
        if (if-ge(0, a.K(..))) goto L_174;
        new Object();
        new ConcurrentHashMap();
        A = new ConcurrentHashMap(..);
        System.nanoTime();
        Long.valueOf(System.nanoTime(..), v8);
        i = Long.valueOf(..);
        e = e;
        d = d;
        v = v;
        w = w;
        B = B;
        L = L;
        a.K(A);
        if (if-eqz(a.K(..))) goto L_15f;
        A = a.K(..);
      L_15f:
        a.K(N);
        N = a.K(..);
        M = M;
        VarHandle.storeStoreFence();
        n3.b(..).add(new Object(..));
      L_174:
        g = n3.b(..);
        new ConcurrentHashMap();
        h.entrySet();
        ConcurrentHashMap.entrySet(..).iterator();
      L_185:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1a3;
        Set.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_185;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new ConcurrentHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_1a3:
        h = new ConcurrentHashMap(..);
        new ConcurrentHashMap();
        i.entrySet();
        ConcurrentHashMap.entrySet(..).iterator();
      L_1b4:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1d0;
        Set.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_1b4;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new ConcurrentHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_1d0:
        i = new ConcurrentHashMap(..);
        new c(p);
        p = new c(..);
        new CopyOnWriteArrayList(q);
        q = new CopyOnWriteArrayList(..);
        b.clone();
        v = b.clone(..);
        new k(r);
        r = new k(..);
        VarHandle.storeStoreFence();
        return new Object(..);
    }

    public final Object clone() {
        n3.clone();
        return n3.clone(..);
    }

    public final void e(f0 p0) {
        c = p0;
        k.getScopeObservers();
        List.iterator();
      L_c:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1c;
        List.iterator(..).next();
        Iterator.next(..).e(p0);
      L_1c:
        return;
    }

    public final void f(String p0, String p1) {
        if (if-nez(p0)) goto L_3;
      L_3:
        if (if-nez(p1)) goto L_29;
        h.remove(p0);
        k.getScopeObservers();
        List.iterator();
      L_14:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4b;
        List.iterator(..).next();
        Iterator.next(..).t(p0);
        Iterator.next(..).u(h);
      L_29:
        Iterator.next(..).put(p0, List.iterator(..));
        k.getScopeObservers();
        List.iterator();
      L_36:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4b;
        List.iterator(..).next();
        Iterator.next(..).f(p0, List.iterator(..));
        Iterator.next(..).u(h);
      L_4b:
        return;
    }

    public final f6 g() {
        m.a();
        if (if-eqz(l)) goto L_2c;
        l.getClass();
        a.v();
        l.b(a.v(..));
        k.getContinuousProfiler();
        n0.c();
        l.a();
        l = 0;
      L_2c:
        AutoClosableReentrantLock.a(..).close();
        return f6.a(..);
      L_30:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_38:
        throw this;
    }

    public final a1 getClient() {
        return t;
    }

    public final Map getExtras() {
        return i;
    }

    public final Map getTags() {
        a.K(h);
        return a.K(..);
    }

    public final f0 getUser() {
        return c;
    }

    public final c i() {
        m.a();
        if (if-eqz(l)) goto L_26;
        l.getClass();
        a.v();
        l.b(a.v(..));
        k.getContinuousProfiler();
        n0.c();
      L_26:
        k.getRelease();
        if (if-eqz(v5.getRelease(..))) goto L_85;
        k.getDistinctId();
        k.getEnvironment();
        k.getRelease();
        a.v();
        a.v();
        a.t();
        if (if-eqz(c)) goto L_5d;
      L_5d:
      L_5e:
        new f6(Session$State.Ok, a.v(..), a.v(..), 0, v5.getDistinctId(..), a.t(..), Boolean.TRUE, 0, 0, 0, 0, v5.getEnvironment(..), v5.getRelease(..), 0);
        l = new f6(..);
        if (if-eqz(l)) goto L_70;
        l.a();
      L_70:
        l.a();
        new c(4);
        i = f6.a(..);
        e = f6.a(..);
        VarHandle.storeStoreFence();
      L_85:
        k.getLogger();
        r0.f(SentryLevel.WARNING, "Release is not set on SentryOptions. Session could not be started", 0);
      L_95:
        AutoClosableReentrantLock.a(..).close();
        return new c(..);
      L_99:
        AutoClosableReentrantLock.a(..).close();
        SentryLevel.WARNING.addSuppressed(v5.getLogger(..));
      L_a1:
        throw SentryLevel.WARNING;
    }

    public final void j(f p0, f0 p1) {
        if (if-eqz(p0)) goto L_72;
        if (if-eqz(g)) goto L_9;
      L_9:
        if (if-nez(p1)) goto L_10;
        new f0();
      L_10:
        k.getBeforeBreadcrumb();
        if (if-eqz(v5.getBeforeBreadcrumb(..))) goto L_3c;
        c.n(p0, new f0(..));
        k.getLogger();
        r0.d(SentryLevel.ERROR, "The BeforeBreadcrumbCallback callback threw an exception. Exception details will be added to the breadcrumb.", new f0(..));
        new f0(..).getMessage();
        if (if-eqz(Throwable.getMessage(..))) goto L_3c;
        new f0(..).getMessage();
        c.n(..).d(Throwable.getMessage(..), "sentry:message");
      L_3c:
        if (if-eqz(c.n(..))) goto L_62;
        g.add(c.n(..));
        k.getScopeObservers();
        List.iterator();
      L_4d:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_72;
        List.iterator(..).next();
        Iterator.next(..).o(c.n(..));
        Iterator.next(..).p(g);
      L_62:
        k.getLogger();
        r0.f(SentryLevel.INFO, "Breadcrumb was dropped by beforeBreadcrumb", 0);
      L_72:
        return;
    }

    public final v5 m() {
        return k;
    }

    public final h1 n() {
        return a;
    }

    public final g o() {
        b.o();
        return b.o(..);
    }

    public final u p() {
        return s;
    }

    public final void q(u p0) {
        s = p0;
        k.getScopeObservers();
        List.iterator();
      L_c:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1c;
        List.iterator(..).next();
        Iterator.next(..).q(p0);
      L_1c:
        return;
    }

    public final Queue r() {
        return g;
    }

    public final f6 s(l3 p0) {
        m.a();
        p0.b(l);
        if (if-eqz(l)) goto L_18;
        l.a();
      L_18:
      L_19:
        AutoClosableReentrantLock.a(..).close();
        return 0;
      L_1d:
        AutoClosableReentrantLock.a(..).close();
        0.addSuppressed(l);
      L_25:
        throw 0;
    }

    public final List t() {
        return j;
    }

    public final c u() {
        return p;
    }

    public final String v() {
        return d;
    }

    public final void w(h1 p0) {
        n.a();
        a = p0;
        k.getScopeObservers();
        List.iterator();
      L_12:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_39;
        List.iterator(..).next();
        if (if-eqz(p0)) goto L_31;
        p0.getName();
        Iterator.next(..).v(h1.getName(..));
        p0.v();
        Iterator.next(..).r(f1.v(..), this);
      L_31:
        Iterator.next(..).v(0);
        Iterator.next(..).r(0, this);
      L_39:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_3d:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(p0);
      L_45:
        throw this;
    }

    public final List x() {
        return f;
    }

    public final String y() {
        if (if-eqz(a)) goto L_9;
        a.getName();
        return h1.getName(..);
      L_9:
        return 0;
    }

    public final void z(Throwable p0, g6 p1, String p2) {
        a.P(p0, "throwable is required");
        a.P(p2, "transactionName is required");
      L_a:
        p0.getCause();
        if (if-eqz(Throwable.getCause(..))) goto L_1b;
        p0.getCause();
        if (if-eq(Throwable.getCause(..), p0)) goto L_1b;
        p0.getCause();
      L_1b:
        u.containsKey(Throwable.getCause(..));
        if (if-nez(Map.containsKey(..))) goto L_37;
        new WeakReference(p1);
        new Object();
        a = new WeakReference(..);
        b = p2;
        VarHandle.storeStoreFence();
        u.put(Throwable.getCause(..), new Object(..));
      L_37:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_140 (orig: n4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_140
package io.sentry;

public final class AppClass_140 /* orig: n4 */ {
    public File d;
    public b3 e;
    public v0 i;
    public d1 v;

    public final Object call() {
        d.exists();
        if (if-eqz(File.exists(..))) goto L_c0;
        "java".equals(A);
        if (if-eqz(String.equals(..))) goto L_3f;
        if (if-eq(j2.a, i)) goto L_37;
        d.getAbsolutePath();
        i.getClass();
        new a();
        Q = new a(..);
        new Exception("Profile conversion failed", v);
        throw new Exception(..);
      L_37:
        new Exception("No ProfileConverter available, dropping chunk.");
        throw new Exception(..);
      L_3f:
        File.getPath();
        a.N(52428800L, A, File.getPath(..));
        a.a(a.N(..));
        new String(a.a(..), "US-ASCII");
        new String(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_b2;
        P = new String(..);
      L_5d:
        new ByteArrayOutputStream();
        new OutputStreamWriter(new ByteArrayOutputStream(..), o4.d);
        new BufferedWriter(new OutputStreamWriter(..));
        new Exception(..).a(new BufferedWriter(..), "Profile conversion failed");
        new ByteArrayOutputStream(..).toByteArray();
        new BufferedWriter(..).close();
        new ByteArrayOutputStream(..).close();
        File.delete();
        return ByteArrayOutputStream.toByteArray(..);
        new BufferedWriter(..).close();
        Throwable.addSuppressed("Profile conversion failed");
      L_8e:
        throw ByteArrayOutputStream.toByteArray(..);
      L_8f:
        new ByteArrayOutputStream(..).close();
        Throwable.addSuppressed("Profile conversion failed");
      L_97:
        throw ByteArrayOutputStream.toByteArray(..);
      L_98:
        Throwable.getMessage();
        new StringBuilder("Failed to serialize profile chunk\n");
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        new Exception(StringBuilder.toString(..));
        throw new Exception(..);
      L_ae:
        File.delete();
        throw StringBuilder.toString(..);
      L_b2:
        new Exception("Profiling trace file is empty");
        throw new Exception(..);
        ra0.h(new Exception(..));
        return 0;
      L_c0:
        "Profiling trace file is empty".getName();
        db0.j("Dropping profile chunk, because the file '", File.getName(..), "' doesn't exists");
        new Exception(db0.j(..));
        throw new Exception(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_141 (orig: n5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_141
package io.sentry;

public final class AppClass_141 /* orig: n5 */ {
    public String a;
    public String b;
    public String c;
    public String d;

    public n5() {
        new Object();
        a = "";
        b = "";
        c = "";
        d = 0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_142 (orig: n6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_142
package io.sentry;

public final class AppClass_142 /* orig: n6 */ {
    public final Boolean a;
    public final Double b;
    public final Double c;
    public final Boolean d;
    public final Double e;

    public n6(Boolean p0, Double p1) {
        new n6(p0, p1, 0, Boolean.FALSE, 0);
        return;
    }

    public n6(Boolean p0, Double p1, Double p2, Boolean p3, Double p4) {
        new Object();
        a = p0;
        b = p1;
        c = p2;
        p0.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_17;
        p3.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_17;
      L_17:
      L_18:
        Boolean.valueOf(0);
        d = Boolean.valueOf(..);
        e = p4;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_143 (orig: o)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_143
package io.sentry;

public final class AppClass_143 /* orig: o */ {
    public final ArrayList a;
    public final h1 b;
    public final long c;
    public final p d;

    public o(p p0, e6 p1) {
        new Object();
        d = p0;
        new ArrayList();
        a = new ArrayList(..);
        b = p1;
        g.getDateProvider();
        h4.b();
        h4.b(..).e();
        c = g4.e(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_144 (orig: o0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_144
package io.sentry;

public abstract class AppClass_144 /* orig: o0 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_145 (orig: o1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_145
package io.sentry;

public final class AppClass_145 /* orig: o1 */ {
    public final int d;
    public x1 e;

    public o1(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final Object e() {
        e.P();
        Boolean.valueOf(a.P(..));
        return Boolean.valueOf(..);
        e.d0();
        Integer.valueOf(a.d0(..));
        Integer.valueOf(..).Q();
        Double.valueOf(a.Q(..), v1);
        Double.valueOf(..).f0();
        Long.valueOf(a.f0(..), v1);
      L_32:
        return Long.valueOf(..);
        e.I0();
        return a.I0(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_146 (orig: o2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_146
package io.sentry;

public final class AppClass_146 /* orig: o2 */ {
    public static final o2 d;

    static <clinit>() {
        new Object();
        d = new Object(..);
        return;
    }

    public final void a(boolean p0) {
        return;
    }

    public final void b(long p0) {
        return;
    }

    public final u c(w5 p0, w0 p1, f0 p2) {
        return u.e;
    }

    public final void e(z4 p0, w0 p1) {
        return;
    }

    public final void f(d5 p0, w0 p1) {
        return;
    }

    public final u g(c0 p0, l6 p1, w0 p2, f0 p3, d3 p4) {
        return u.e;
    }

    public final p h() {
        return 0;
    }

    public final boolean isEnabled() {
        return 0;
    }

    public final void j(f6 p0, f0 p1) {
        return;
    }

    public final u k(c p0, f0 p1) {
        return u.e;
    }

    public final u l(q4 p0, w0 p1, f0 p2) {
        return u.e;
    }

    public final u p(b3 p0) {
        return u.e;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_147 (orig: o3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_147
package io.sentry;

public abstract class AppClass_147 /* orig: o3 */ {
    public abstract void f(w0 p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_148 (orig: o4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_148
package io.sentry;

public final class AppClass_148 /* orig: o4 */ {
    public static final Charset d;
    public p4 a;
    public Callable b;
    public byte[] c;

    static <clinit>() {
        Charset.forName("UTF-8");
        d = Charset.forName(..);
        return;
    }

    public o4(p4 p0, Callable p1) {
        new Object();
        a = p0;
        b = p1;
        c = 0;
        return;
    }

    public static void a(long p0, long p1, String p2) {
        if (if-gtz(v0)) goto L_5;
        return;
      L_5:
        Long.valueOf(p0, v2);
        Long.valueOf(p1, v4);
        String.format("Dropping attachment with filename '%s', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes.", v1);
        new Exception(String.format(..));
        throw new Exception(..);
    }

    public static o4 b(d1 p0, b p1) {
        a.P(p0, "ISerializer is required.");
        new j4(2);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        new c(new j4(..));
        SentryItemType.resolve(p1);
        new k4(9);
        e = new c(..);
        VarHandle.storeStoreFence();
        new p4(SentryItemType.resolve(..), new k4(..), "application/json", 0, 0);
        new k4(10);
        e = new c(..);
        VarHandle.storeStoreFence();
        new o4(new p4(..), new k4(..));
        return new o4(..);
    }

    public static o4 c(b3 p0, d1 p1, v0 p2) {
        new Object();
        d = O;
        e = p0;
        i = p2;
        v = p1;
        VarHandle.storeStoreFence();
        new c(new Object(..));
        new k4(14);
        e = new c(..);
        VarHandle.storeStoreFence();
        O.getName();
        new p4(SentryItemType.ProfileChunk, new k4(..), "application-json", File.getName(..), 0, A, 0);
        new k4(15);
        e = new c(..);
        VarHandle.storeStoreFence();
        new o4(new p4(..), new k4(..));
        return new o4(..);
    }

    public static o4 d(d1 p0, f6 p1) {
        a.P(p0, "ISerializer is required.");
        a.P(p1, "Session is required.");
        new j4(3);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        new c(new j4(..));
        new k4(16);
        e = new c(..);
        VarHandle.storeStoreFence();
        new p4(SentryItemType.Session, new k4(..), "application/json", 0, 0);
        new k4(17);
        e = new c(..);
        VarHandle.storeStoreFence();
        new o4(new p4(..), new k4(..));
        return new o4(..);
    }

    public static byte[] j(LinkedHashMap p0) {
        new ByteArrayOutputStream();
        p0.size();
        new ByteArrayOutputStream(..).write(Map.size(..));
        p0.entrySet();
        LinkedHashMap.entrySet(..).iterator();
      L_17:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_64;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).getBytes(o4.d);
        new ByteArrayOutputStream(..).write(-39);
        new ByteArrayOutputStream(..).write(o4.d);
        new ByteArrayOutputStream(..).write(String.getBytes(..));
        Iterator.next(..).getValue();
        new ByteArrayOutputStream(..).write(-58);
        ByteBuffer.allocate(4);
        ByteBuffer.allocate(..).order(ByteOrder.BIG_ENDIAN);
        ByteBuffer.order(..).putInt(String.getBytes(..));
        ByteBuffer.putInt(..).array();
        new ByteArrayOutputStream(..).write(ByteBuffer.array(..));
        new ByteArrayOutputStream(..).write(Map$Entry.getValue(..));
      L_64:
        new ByteArrayOutputStream(..).toByteArray();
        new ByteArrayOutputStream(..).close();
        return ByteArrayOutputStream.toByteArray(..);
      L_6c:
        new ByteArrayOutputStream(..).close();
        Throwable.addSuppressed(new ByteArrayOutputStream(..));
      L_74:
        throw ByteArrayOutputStream.toByteArray(..);
    }

    public final b e(d1 p0) {
        if (if-eqz(a)) goto L_36;
        if (if-eq(w, SentryItemType.ClientReport)) goto L_b;
      L_b:
        o4.f();
        new ByteArrayInputStream(o4.f(..));
        new InputStreamReader(new ByteArrayInputStream(..), o4.d);
        new BufferedReader(new InputStreamReader(..));
        p0.e(new BufferedReader(..), b.class);
        new BufferedReader(..).close();
        return d1.e(..);
        new BufferedReader(..).close();
        d1.e(..).addSuppressed(p0);
      L_35:
        throw d1.e(..);
      L_36:
        return 0;
    }

    public final byte[] f() {
        if (if-nez(c)) goto L_10;
        if (if-eqz(b)) goto L_10;
        b.call();
        c = Callable.call(..);
      L_10:
        return c;
    }

    public final b5 g(d1 p0) {
        if (if-eqz(a)) goto L_36;
        if (if-eq(w, SentryItemType.Log)) goto L_b;
      L_b:
        o4.f();
        new ByteArrayInputStream(o4.f(..));
        new InputStreamReader(new ByteArrayInputStream(..), o4.d);
        new BufferedReader(new InputStreamReader(..));
        p0.e(new BufferedReader(..), b5.class);
        new BufferedReader(..).close();
        return d1.e(..);
        new BufferedReader(..).close();
        d1.e(..).addSuppressed(p0);
      L_35:
        throw d1.e(..);
      L_36:
        return 0;
    }

    public final e5 h(d1 p0) {
        if (if-eqz(a)) goto L_36;
        if (if-eq(w, SentryItemType.TraceMetric)) goto L_b;
      L_b:
        o4.f();
        new ByteArrayInputStream(o4.f(..));
        new InputStreamReader(new ByteArrayInputStream(..), o4.d);
        new BufferedReader(new InputStreamReader(..));
        p0.e(new BufferedReader(..), e5.class);
        new BufferedReader(..).close();
        return d1.e(..);
        new BufferedReader(..).close();
        d1.e(..).addSuppressed(p0);
      L_35:
        throw d1.e(..);
      L_36:
        return 0;
    }

    public final c0 i(d1 p0) {
        if (if-eqz(a)) goto L_36;
        if (if-eq(w, SentryItemType.Transaction)) goto L_b;
      L_b:
        o4.f();
        new ByteArrayInputStream(o4.f(..));
        new InputStreamReader(new ByteArrayInputStream(..), o4.d);
        new BufferedReader(new InputStreamReader(..));
        p0.e(new BufferedReader(..), c0.class);
        new BufferedReader(..).close();
        return d1.e(..);
        new BufferedReader(..).close();
        d1.e(..).addSuppressed(p0);
      L_35:
        throw d1.e(..);
      L_36:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_149 (orig: o5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_149
package io.sentry;

public final class AppClass_149 /* orig: o5 */ {
    public boolean a;
    public ra0 b;
    public c c;

    public final boolean a() {
        return a;
    }

    public final void b(boolean p0) {
        a = p0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_150 (orig: o6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_150
package io.sentry;

public final class AppClass_150 /* orig: o6 */ extends h6 {
    public static final TransactionNameSource W;
    public String T;
    public final TransactionNameSource U;
    public final n6 V;

    static <clinit>() {
        W = TransactionNameSource.CUSTOM;
        return;
    }

    public o6(u p0, k6 p1, n6 p2, c p3) {
        new h6(p0, p1, "default", 0);
        T = "<unlabeled transaction>";
        V = p2;
        U = o6.W;
        if (if-nez(p2)) goto L_14;
      L_14:
      L_16:
        if (if-nez(p2)) goto L_1a;
      L_1a:
      L_1c:
        if (if-nez(p2)) goto L_1f;
      L_1f:
      L_21:
        a.p(p3, a, b, c);
        Q = a.p(..);
        return;
    }

    public o6(String p0, TransactionNameSource p1, String p2, n6 p3) {
        new u();
        new k6();
        new h6(new u(..), new k6(..), p2, 0);
        a.P(p0, "name is required");
        T = p0;
        U = p1;
        new h6(..).a(p3);
        if (if-nez(p3)) goto L_1e;
      L_1e:
      L_20:
        if (if-nez(p3)) goto L_24;
      L_24:
      L_26:
        if (if-nez(p3)) goto L_2a;
      L_2a:
      L_2c:
        a.p(0, a, b, c);
        Q = a.p(..);
        return;
    }

    public o6(String p0, String p1) {
        new o6(p0, TransactionNameSource.CUSTOM, p1, 0);
        return;
    }

    public static o6 b(k p0) {
        p0.getClass();
        new o6(b, c, 0, d);
        return new o6(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_151 (orig: p)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_151
package io.sentry;

public final class AppClass_151 /* orig: p */ {
    public AutoClosableReentrantLock a;
    public Timer b;
    public ConcurrentHashMap c;
    public ArrayList d;
    public ArrayList e;
    public boolean f;
    public v5 g;
    public AtomicBoolean h;
    public long i;

    public final void a(g6 p0) {
        e.iterator();
      L_6:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_16;
        ArrayList.iterator(..).next();
        Iterator.next(..).e(p0);
      L_16:
        return;
    }

    public final List b(String p0) {
        c.remove(p0);
        g.getLogger();
        db0.i("stop collecting performance info for ", p0);
        r0.f(SentryLevel.DEBUG, db0.i(..), 0);
        c.isEmpty();
        if (if-eqz(ConcurrentHashMap.isEmpty(..))) goto L_25;
        p.close();
      L_25:
        if (if-eqz(ConcurrentHashMap.remove(..))) goto L_2a;
        return a;
      L_2a:
        return 0;
    }

    public final void c(g6 p0) {
        e.iterator();
      L_6:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_16;
        ArrayList.iterator(..).next();
        Iterator.next(..).f(p0);
      L_16:
        return;
    }

    public final void close() {
        g.getLogger();
        r0.f(SentryLevel.DEBUG, "stop collecting all performance info for transactions", v3);
        c.clear();
        e.iterator();
      L_1b:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2b;
        ArrayList.iterator(..).next();
        Iterator.next(..).d();
      L_2b:
        h.getAndSet(0);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_55;
        a.a();
        if (if-eqz(b)) goto L_48;
        b.cancel();
        b = 0;
      L_48:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_4c:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_54:
        throw this;
      L_55:
        return;
    }

    public final void d(e6 p0) {
        if (if-eqz(f)) goto L_17;
        g.getLogger();
        r0.f(SentryLevel.INFO, "No collector found. Performance stats will not be captured during transactions.", 0);
        return;
      L_17:
        e.iterator();
      L_1d:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        ArrayList.iterator(..).next();
        Iterator.next(..).f(SentryLevel.INFO);
      L_2d:
        a.toString();
        0.containsKey(u.toString(..));
        if (if-nez(ConcurrentHashMap.containsKey(..))) goto L_41;
        new o(v5.getLogger(..), SentryLevel.INFO);
        0.put(u.toString(..), new o(..));
      L_41:
        p.f(u.toString(..));
        return;
    }

    public final List e(h1 p0) {
        g.getLogger();
        p0.getName();
        p0.v();
        d.toString();
        r0.f(SentryLevel.DEBUG, "stop collecting performance info for transactions %s (%s)", v2);
        e.iterator();
      L_25:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_35;
        ArrayList.iterator(..).next();
        Iterator.next(..).e(p0);
      L_35:
        p0.h();
        h1.h(..).toString();
        p.b(u.toString(..));
        return p.b(..);
    }

    public final void f(String p0) {
        if (if-eqz(f)) goto L_15;
        g.getLogger();
        r0.f(SentryLevel.INFO, "No collector found. Performance stats will not be captured during transactions.", 0);
        return;
      L_15:
        c.containsKey(SentryLevel.INFO);
        if (if-nez(ConcurrentHashMap.containsKey(..))) goto L_28;
        new o(v5.getLogger(..), 0);
        c.put(SentryLevel.INFO, new o(..));
      L_28:
        h.getAndSet(1);
        if (if-nez(AtomicBoolean.getAndSet(..))) goto L_74;
        a.a();
        if (if-nez(b)) goto L_46;
        new Timer(1);
        b = new Timer(..);
      L_46:
        new jq4(1, 2);
        b.schedule(new jq4(..), 0L, v3);
        new ArrayList();
        new n(1, new ArrayList(..));
        b.scheduleAtFixedRate(new n(..), 100L, v4, 100L, v6);
        AutoClosableReentrantLock.a(..).close();
        return;
      L_6a:
        AutoClosableReentrantLock.a(..).close();
        1.addSuppressed(new ArrayList(..));
      L_73:
        throw 1;
      L_74:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_152 (orig: p0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_152
package io.sentry;

public abstract class AppClass_152 /* orig: p0 */ {
    public abstract c a(BufferedInputStream p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_153 (orig: p1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_153
package io.sentry;

public abstract class AppClass_153 /* orig: p1 */ {
    public static final int[] a;

    static <clinit>() {
        JsonToken.values();
        a = JsonToken.values(..);
        JsonToken.BEGIN_ARRAY.ordinal();
        JsonToken.END_ARRAY.ordinal();
        JsonToken.BEGIN_OBJECT.ordinal();
        JsonToken.END_OBJECT.ordinal();
        JsonToken.NAME.ordinal();
        JsonToken.STRING.ordinal();
        JsonToken.NUMBER.ordinal();
        JsonToken.BOOLEAN.ordinal();
        JsonToken.NULL.ordinal();
        JsonToken.END_DOCUMENT.ordinal();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_154 (orig: p2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_154
package io.sentry;

public final class AppClass_154 /* orig: p2 */ {
    public static final p2 a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final void a(Writer p0, Object p1) {
        return;
    }

    public final String b(ConcurrentHashMap p0) {
        return "";
    }

    public final c c(BufferedInputStream p0) {
        return 0;
    }

    public final void d(c p0, OutputStream p1) {
        return;
    }

    public final Object e(Reader p0, Class p1) {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_155 (orig: p3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_155
package io.sentry;

public abstract class AppClass_155 /* orig: p3 */ {
    public void f(String p0, String p1) {
        return;
    }

    public void p(Collection p0) {
        return;
    }

    public void q(u p0) {
        return;
    }

    public void s(c p0) {
        return;
    }

    public void t(String p0) {
        return;
    }

    public void u(ConcurrentHashMap p0) {
        return;
    }

    public void v(String p0) {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_156 (orig: p4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_156
package io.sentry;

public final class AppClass_156 /* orig: p4 */ {
    public int A;
    public Callable B;
    public String L;
    public HashMap M;
    public String d;
    public Integer e;
    public String i;
    public String v;
    public SentryItemType w;

    public p4(SentryItemType p0, Callable p1, String p2, String p3, String p4) {
        new p4(p0, p1, p2, p3, p4, 0, 0);
        return;
    }

    public p4(SentryItemType p0, Callable p1, String p2, String p3, String p4, String p5, Integer p6) {
        new Object();
        a.P(p0, "type is required");
        w = p0;
        d = p2;
        A = -1;
        i = p3;
        B = p1;
        L = p4;
        v = p5;
        e = p6;
        return;
    }

    public final int a() {
        if (if-eqz(B)) goto L_11;
        B.call();
        Callable.call(..).intValue();
        return Integer.intValue(..);
        return -1;
      L_11:
        return A;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_19;
        p0.q("content_type");
        p0.z(d);
      L_19:
        if (if-eqz(i)) goto L_23;
        p0.q("filename");
        p0.z(i);
      L_23:
        p0.q("type");
        p0.w(p1, w);
        if (if-eqz(L)) goto L_37;
        p0.q("attachment_type");
        p0.z(L);
      L_37:
        if (if-eqz(v)) goto L_41;
        p0.q("platform");
        p0.z(v);
      L_41:
        if (if-eqz(e)) goto L_4b;
        p0.q("item_count");
        p0.y(e);
      L_4b:
        p0.q("length");
        p4.a();
        p0.v(p4.a(..), "item_count");
        if (if-eqz(M)) goto L_76;
        M.keySet();
        Map.keySet(..).iterator();
      L_64:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_76;
        Set.iterator(..).next();
        xp5.z(M, Iterator.next(..), p0, Iterator.next(..), p1);
      L_76:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_157 (orig: p5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_157
package io.sentry;

public final class AppClass_157 /* orig: p5 */ {
    public boolean a;
    public c b;

    public final boolean a() {
        return a;
    }

    public final void b(boolean p0) {
        a = p0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_158 (orig: p6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_158
package io.sentry;

public final class AppClass_158 /* orig: p6 */ extends n51 {
    public boolean f;
    public boolean g;
    public Long h;
    public Long i;
    public f j;

    public p6() {
        new n51();
        f = 0;
        g = 0;
        h = 0;
        i = 0;
        j = 0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_159 (orig: q)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_159
package io.sentry;

public final class AppClass_159 /* orig: q */ {
    public final int d;
    public Object e;

    public q(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void close() {
        e.unlock();
        return;
        r.a.set(e);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_160 (orig: q0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_160
package io.sentry;

public abstract class AppClass_160 /* orig: q0 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_161 (orig: q1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_161
package io.sentry;

public abstract class AppClass_161 /* orig: q1 */ {
    public abstract Object e() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_162 (orig: q2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_162
package io.sentry;

public final class AppClass_162 /* orig: q2 */ {
    public static final q2 d;

    static <clinit>() {
        new Object();
        d = new Object(..);
        return;
    }

    public final void a() {
        return;
    }

    public final void e() {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_163 (orig: q3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_163
package io.sentry;

public final class AppClass_163 /* orig: q3 */ {
    public final int d;
    public Object e;
    public Object i;

    public q3(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        e.getClass();
        i.run();
        a.getLogger();
        r0.d(SentryLevel.ERROR, "Serialization task failed", e);
      L_25:
        return;
        if (if-nez(i)) goto L_36;
        e.a("transaction.json");
      L_36:
        e.d(i, "transaction.json");
      L_39:
        return;
        e.d(i, "replay.json");
        return;
        e.d(i, "contexts.json");
        return;
        b.a();
        e.a(..).D(i);
        a.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to add breadcrumb to file queue", e.a(..));
      L_7a:
        return;
        e.d(i, "tags.json");
        return;
        if (if-nez(i)) goto L_99;
        e.a("user.json");
      L_99:
        e.d(i, "user.json");
      L_9c:
        return;
        e.run();
        e.getLogger();
        if (if-eqz(v3)) goto L_bc;
      L_bc:
      L_be:
        "Failed to execute task ".concat("");
        r0.d(SentryLevel.ERROR, String.concat(..), e);
      L_c7:
        return;
        a.m(e);
        i.k(-1);
        return;
        d.toString();
        e.toString();
        b.getClass();
        NativeScope.nativeSetTrace(u.toString(..), k6.toString(..));
        return;
        if (if-nez(i)) goto L_108;
        b.getClass();
        NativeScope.nativeRemoveUser();
      L_108:
        b.getClass();
        NativeScope.nativeSetUser(e, d, v, i);
      L_116:
        return;
        b.getClass();
        NativeScope.nativeRemoveTag(i);
        return;
        if (if-eqz(M)) goto L_144;
        M.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
      L_144:
      L_145:
        i.c();
        a.B(f.c(..));
        A.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_160;
        a.getSerializer();
        d1.b(A);
      L_160:
      L_162:
        a.getLogger();
        r0.b(SentryLevel.ERROR, A, "Breadcrumb data is not serializable.", e);
      L_170:
        b.getClass();
        NativeScope.nativeAddBreadcrumb(0, v, B, w, a.B(..), d1.b(..));
        return;
        Choreographer.getInstance();
        N = Choreographer.getInstance(..);
        i.d(SentryLevel.ERROR, "Error retrieving Choreographer instance. Slow and frozen frames will not be reported.", e);
      L_196:
        return;
        e.g(i);
        return;
        e.getClass();
        if (if-eqz(d)) goto L_256;
        d.getSpotlightConnectionUrl();
        if (if-eqz(v5.getSpotlightConnectionUrl(..))) goto L_1c2;
        d.getSpotlightConnectionUrl();
      L_1c2:
        if (if-eqz(g.a)) goto L_1c9;
      L_1c9:
      L_1cb:
        SpotlightIntegration.g("http://localhost:8969/stream");
        SpotlightIntegration.g(..).getOutputStream();
        new GZIPOutputStream(URLConnection.getOutputStream(..));
        d.getSerializer();
        d1.d(i, new GZIPOutputStream(..));
        new GZIPOutputStream(..).close();
        if (if-eqz(URLConnection.getOutputStream(..))) goto L_1ed;
        URLConnection.getOutputStream(..).close();
      L_1ed:
        SpotlightIntegration.g(..).getResponseCode();
        Integer.valueOf(HttpURLConnection.getResponseCode(..));
        e.f(SentryLevel.DEBUG, "Envelope sent to spotlight: %d", v11);
      L_200:
        SpotlightIntegration.e(SpotlightIntegration.g(..));
        new GZIPOutputStream(..).close();
        e.addSuppressed(e);
      L_214:
        throw e;
      L_215:
        if (if-eqz(SentryLevel.DEBUG)) goto L_21f;
        SentryLevel.DEBUG.close();
        e.addSuppressed(e);
      L_21f:
        throw e;
      L_220:
        e.d(SentryLevel.ERROR, "An exception occurred while submitting the envelope to the Sentry server.", e);
        SpotlightIntegration.g(..).getResponseCode();
        Integer.valueOf(HttpURLConnection.getResponseCode(..));
        e.f(SentryLevel.DEBUG, "Envelope sent to spotlight: %d", v11);
        SpotlightIntegration.g(..).getResponseCode();
        Integer.valueOf(HttpURLConnection.getResponseCode(..));
        e.f(SentryLevel.DEBUG, "Envelope sent to spotlight: %d", v0);
        SpotlightIntegration.e(SpotlightIntegration.g(..));
        throw e;
      L_256:
        new IllegalArgumentException("SentryOptions are required to send envelopes.");
        throw new IllegalArgumentException(..);
      L_25e:
        e.d(SentryLevel.ERROR, "An exception occurred while creating the connection to spotlight.", new IllegalArgumentException(..));
      L_267:
        return;
        d.addShutdownHook(e);
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "ShutdownHookIntegration installed.", SentryLevel.ERROR);
        a.a("ShutdownHook");
        return;
        e.m();
        r3.m(..).getShutdownTimeoutMillis();
        i.c(v5.getShutdownTimeoutMillis(..), SentryLevel.ERROR);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_164 (orig: q4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_164
package io.sentry;

public final class AppClass_164 /* orig: q4 */ extends d4 {
    public Date T;
    public m U;
    public String V;
    public w1 W;
    public w1 X;
    public SentryLevel Y;
    public String Z;
    public List a0;
    public ConcurrentHashMap b0;
    public AbstractMap c0;

    public q4() {
        new u();
        a.v();
        new d4(new u(..));
        T = a.v(..);
        return;
    }

    public q4(Throwable p0) {
        new q4();
        N = p0;
        return;
    }

    public final ArrayList d() {
        if (if-nez(X)) goto L_6;
        return 0;
      L_6:
        return a;
    }

    public final t e() {
        if (if-eqz(X)) goto L_25;
        a.iterator();
      L_a:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_25;
        ArrayList.iterator(..).next();
        if (if-eqz(A)) goto L_a;
        if (if-eqz(v)) goto L_a;
        Boolean.booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_a;
        return Iterator.next(..);
      L_25:
        return 0;
    }

    public final boolean f() {
        if (if-eqz(X)) goto L_e;
        a.isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_e;
        return 1;
      L_e:
        return 0;
    }

    public final void g(List p0) {
        if (if-eqz(p0)) goto L_8;
        new ArrayList(p0);
      L_8:
      L_9:
        a0 = 0;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("timestamp");
        p0.w(p1, T);
        if (if-eqz(U)) goto L_1d;
        p0.q("message");
        p0.w(p1, U);
      L_1d:
        if (if-eqz(V)) goto L_2b;
        p0.q("logger");
        p0.z(V);
      L_2b:
        if (if-eqz(W)) goto L_4e;
        a.isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_4e;
        p0.q("threads");
        p0.k();
        p0.q("values");
        p0.w(p1, a);
        p0.m();
      L_4e:
        if (if-eqz(X)) goto L_6f;
        a.isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_6f;
        p0.q("exception");
        p0.k();
        p0.q("values");
        p0.w(p1, a);
        p0.m();
      L_6f:
        if (if-eqz(Y)) goto L_7d;
        p0.q("level");
        p0.w(p1, Y);
      L_7d:
        if (if-eqz(Z)) goto L_8b;
        p0.q("transaction");
        p0.z(Z);
      L_8b:
        if (if-eqz(a0)) goto L_99;
        p0.q("fingerprint");
        p0.w(p1, a0);
      L_99:
        if (if-eqz(c0)) goto L_a7;
        p0.q("modules");
        p0.w(p1, c0);
      L_a7:
        a.Q(this, p0, p1);
        if (if-eqz(b0)) goto L_c8;
        b0.keySet();
        Map.keySet(..).iterator();
      L_b6:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c8;
        Set.iterator(..).next();
        xp5.A(b0, Iterator.next(..), p0, Iterator.next(..), p1);
      L_c8:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_165 (orig: q5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_165
package io.sentry;

public abstract class AppClass_165 /* orig: q5 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_166 (orig: q6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_166
package io.sentry;

public final class AppClass_166 /* orig: q6 */ extends c {
    public AtomicReference v;

    public final boolean f(u p0) {
        AtomicReference.get();
        if (if-eqz(AtomicReference.get(..))) goto L_12;
        AtomicReference.get(..).equals(p0);
        if (if-eqz(u.equals(..))) goto L_12;
        return 1;
      L_12:
        return 0;
    }

    public final void g(u p0) {
        AtomicReference.set(p0);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_167 (orig: r)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_167
package io.sentry;

public final class AppClass_167 /* orig: r */ {
    public static final ThreadLocal a;

    static <clinit>() {
        new ThreadLocal();
        a = new ThreadLocal(..);
        return;
    }

    public final c1 a(y0 p0) {
        r.get();
        r.a.set(p0);
        new q(0);
        e = r.get(..);
        VarHandle.storeStoreFence();
        return new q(..);
    }

    public final void close() {
        r.a.remove();
        return;
    }

    public final y0 get() {
        r.a.get();
        return ThreadLocal.get(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_168 (orig: r0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_168
package io.sentry;

public abstract class AppClass_168 /* orig: r0 */ {
    public abstract void b(SentryLevel p0, Throwable p1, String p2, Object[] p3) {
        // native or abstract
    }

    public abstract void d(SentryLevel p0, String p1, Throwable p2) {
        // native or abstract
    }

    public abstract void f(SentryLevel p0, String p1, Object[] p2) {
        // native or abstract
    }

    public abstract boolean h(SentryLevel p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_169 (orig: r1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_169
package io.sentry;

public abstract class AppClass_169 /* orig: r1 */ {
    public abstract Object getValue() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_170 (orig: r2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_170
package io.sentry;

public final class AppClass_170 /* orig: r2 */ {
    public static final r2 a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final void a(SpanStatus p0) {
        return;
    }

    public final z5 b() {
        new z5(u.e, k6.e, Boolean.FALSE);
        return new z5(..);
    }

    public final boolean c() {
        return 0;
    }

    public final void e() {
        return;
    }

    public final void f(String p0) {
        return;
    }

    public final String getDescription() {
        return 0;
    }

    public final SpanStatus getStatus() {
        return 0;
    }

    public final f1 i(String p0) {
        return r2.a;
    }

    public final void j(String p0, Long p1, MeasurementUnit$Duration p2) {
        return;
    }

    public final boolean l() {
        return 1;
    }

    public final void m(Number p0, String p1) {
        return;
    }

    public final void n(Throwable p0) {
        return;
    }

    public final void o(SpanStatus p0) {
        return;
    }

    public final d p(List p0) {
        return 0;
    }

    public final f1 q(String p0, String p1, g4 p2, Instrumenter p3) {
        return r2.a;
    }

    public final void r(Object p0, String p1) {
        return;
    }

    public final h6 v() {
        new h6(u.e, k6.e, "op", 0);
        return new h6(..);
    }

    public final g4 w() {
        new f5();
        return new f5(..);
    }

    public final void x(SpanStatus p0, g4 p1) {
        return;
    }

    public final f1 y(String p0, String p1) {
        return r2.a;
    }

    public final g4 z() {
        new f5();
        return new f5(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_171 (orig: r3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_171
package io.sentry;

public final class AppClass_171 /* orig: r3 */ {
    public final w0 a;
    public final w0 b;
    public final w0 c;
    public final l d;
    public final k e;
    public final d f;
    public final d g;

    public r3(w0 p0, w0 p1, w0 p2) {
        new Object();
        new k(p2, p1, p0, 0);
        e = new k(..);
        a = p0;
        b = p1;
        c = p2;
        new Object(..).m();
        a.P(r3.m(..), "SentryOptions is required.");
        r3.m(..).getDsn();
        if (if-eqz(v5.getDsn(..))) goto L_49;
        r3.m(..).getDsn();
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_49;
        r3.m(..).getCompositePerformanceCollector();
        d = v5.getCompositePerformanceCollector(..);
        new Object();
        d = new Object(..);
        VarHandle.storeStoreFence();
        f = new Object(..);
        new Object();
        d = new Object(..);
        VarHandle.storeStoreFence();
        g = new Object(..);
        return;
      L_49:
        ra0.j("Scopes requires a DSN to be instantiated. Considering using the NoOpScopes if no DSN is available.");
        throw 0;
    }

    public final void a(boolean p0) {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_19;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'close' call is a no-op.", 0);
        return;
      L_19:
        r3.m();
        r3.m(..).getIntegrations();
        List.iterator();
      L_25:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_54;
        List.iterator(..).next();
        if (if-eqz(v3)) goto L_25;
        Iterator.next(..).close();
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Failed to close the integration {}.", v2);
      L_54:
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_70;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", "Failed to close the integration {}.");
      L_70:
        e.b(0);
        k.b(..).clear();
        r3.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error in the 'configureScope' callback.", k.b(..));
      L_87:
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_9f;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", SentryLevel.ERROR);
      L_9f:
        e.b(v5.getLogger(..));
        k.b(..).clear();
        r3.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error in the 'configureScope' callback.", k.b(..));
      L_b5:
        r3.m();
        r3.m(..).getBackpressureMonitor();
        b.close();
        r3.m();
        r3.m(..).getTransactionProfiler();
        i1.close();
        r3.m();
        r3.m(..).getContinuousProfiler();
        n0.a(1);
        r3.m();
        r3.m(..).getCompositePerformanceCollector();
        l.close();
        r3.m();
        r3.m(..).getConnectionStatusProvider();
        Closeable.close();
        r3.m();
        r3.m(..).getExecutorService();
        if (if-eqz(SentryLevel.WARNING)) goto L_123;
        new q3(0);
        e = v5.getLogger(..);
        i = v5.getExecutorService(..);
        VarHandle.storeStoreFence();
        b1.submit(new q3(..));
        r3.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.WARNING, "Failed to submit executor service shutdown task during restart. Shutting down synchronously.", new q3(..));
        r3.m();
        r3.m(..).getShutdownTimeoutMillis();
        b1.c(v5.getShutdownTimeoutMillis(..), v5.getLogger(..));
      L_123:
        r3.m();
        r3.m(..).getShutdownTimeoutMillis();
        b1.c(v5.getShutdownTimeoutMillis(..), v5.getLogger(..));
      L_12e:
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_146;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", v5.getLogger(..));
      L_146:
        e.b(v5.getLogger(..));
        k.b(..).getClient();
        w0.getClient(..).a(SentryLevel.WARNING);
        r3.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error in the 'configureScope' callback.", w0.getClient(..));
      L_160:
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_178;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", SentryLevel.ERROR);
      L_178:
        e.b(v5.getLogger(..));
        k.b(..).getClient();
        w0.getClient(..).a(SentryLevel.WARNING);
        r3.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error in the 'configureScope' callback.", w0.getClient(..));
      L_192:
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_1aa;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", 0);
      L_1aa:
        e.b(SentryLevel.WARNING);
        k.b(..).getClient();
        w0.getClient(..).a(v5.getLogger(..));
        r3.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error in the 'configureScope' callback.", v5.getLogger(..));
      L_1c5:
        r3.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error while closing the Scopes.", v5.getLogger(..));
      L_1d4:
        return;
    }

    public final void b(long p0) {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_19;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'flush' call is a no-op.", 0);
        return;
      L_19:
        e.getClient();
        k.getClient(..).b(SentryLevel.WARNING, 0);
        return;
        r3.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error in the 'client.flush'.", SentryLevel.WARNING);
        return;
    }

    public final f1 c() {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_1a;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'getSpan' call is a no-op.", 0);
        return 0;
      L_1a:
        e.c();
        return k.c(..);
    }

    public final q0 clone() {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_18;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Disabled Scopes cloned.", 0);
      L_18:
        r3.z("scopes clone");
        new Object();
        a = r3.z(..);
        VarHandle.storeStoreFence();
        return new Object(..);
    }

    public final Object clone() {
        r3.clone();
        return r3.clone(..);
    }

    public final boolean d() {
        e.getClient();
        k.getClient(..).d();
        return a1.d(..);
    }

    public final void e(f0 p0) {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_19;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'setUser' call is a no-op.", 0);
        return;
      L_19:
        e.e(SentryLevel.WARNING);
        return;
    }

    public final void f(String p0, String p1) {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_19;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'setTag' call is a no-op.", r3.isEnabled(..));
        return;
      L_19:
        if (if-eqz(SentryLevel.WARNING)) goto L_24;
        if (if-nez("Instance is disabled and this 'setTag' call is a no-op.")) goto L_1e;
      L_1e:
        e.f(SentryLevel.WARNING, "Instance is disabled and this 'setTag' call is a no-op.");
        return;
      L_24:
        e.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "setTag called with null parameter.", r3.isEnabled(..));
        return;
    }

    public final void g() {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_19;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'endSession' call is a no-op.", 0);
        return;
      L_19:
        e.g();
        if (if-eqz(k.g(..))) goto L_31;
        new Object();
        a.l(new Object(..));
        e.getClient();
        k.getClient(..).j(k.g(..), a.l(..));
      L_31:
        return;
    }

    public final p h() {
        e.getClient();
        k.getClient(..).h();
        return a1.h(..);
    }

    public final void i() {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_19;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'startSession' call is a no-op.", 0);
        return;
      L_19:
        e.i();
        if (if-eqz(k.i(..))) goto L_4c;
        if (if-eqz(e)) goto L_37;
        new Object();
        a.l(new Object(..));
        e.getClient();
        k.getClient(..).j(e, a.l(..));
      L_37:
        new Object();
        a.l(new Object(..));
        e.getClient();
        k.getClient(..).j(i, a.l(..));
        return;
      L_4c:
        a.l(..).m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Session could not be started.", i);
        return;
    }

    public final boolean isEnabled() {
        e.getClient();
        k.getClient(..).isEnabled();
        return a1.isEnabled(..);
    }

    public final void j(f p0, f0 p1) {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_19;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'addBreadcrumb' call is a no-op.", r3.isEnabled(..));
        return;
      L_19:
        if (if-nez(SentryLevel.WARNING)) goto L_2d;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "addBreadcrumb called with null parameter.", r3.isEnabled(..));
        return;
      L_2d:
        e.j(SentryLevel.WARNING, "addBreadcrumb called with null parameter.");
        return;
    }

    public final u k(c p0, f0 p1) {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_1b;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'captureEnvelope' call is a no-op.", 0);
        return u.e;
      L_1b:
        e.getClient();
        k.getClient(..).k(SentryLevel.WARNING, 0);
        if (if-eqz(a1.k(..))) goto L_28;
        return a1.k(..);
      L_28:
        return u.e;
        a1.k(..).m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error while capturing envelope.", SentryLevel.WARNING);
        return u.e;
    }

    public final v5 m() {
        b.m();
        return w0.m(..);
    }

    public final h1 n() {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_1a;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'getTransaction' call is a no-op.", 0);
        return 0;
      L_1a:
        e.n();
        return k.n(..);
    }

    public final void o(f p0) {
        new f0();
        r3.j(p0, new f0(..));
        return;
    }

    public final u p(b3 p0) {
        a.P(p0, "profilingContinuousData is required");
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_20;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", 0);
        return u.e;
      L_20:
        e.getClient();
        k.getClient(..).p(SentryLevel.WARNING);
        return a1.p(..);
        a1.p(..).m();
        r3.m(..).getLogger();
        new StringBuilder("Error while capturing profile chunk with id: ");
        new StringBuilder(..).append(i);
        new StringBuilder(..).toString();
        r0.d(SentryLevel.ERROR, StringBuilder.toString(..), k.getClient(..));
        return u.e;
    }

    public final a q() {
        return g;
    }

    public final void r(o3 p0) {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_19;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", 0);
        return;
      L_19:
        e.b(0);
        SentryLevel.WARNING.f(k.b(..));
        return;
        r3.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error in the 'configureScope' callback.", SentryLevel.WARNING);
        return;
    }

    public final a s() {
        return f;
    }

    public final u t(w5 p0, f0 p1) {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_1d;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'captureReplay' call is a no-op.", 0);
        return u.e;
      L_1d:
        k.getClient();
        k.getClient(..).c(SentryLevel.WARNING, "Instance is disabled and this 'captureReplay' call is a no-op.", 0);
        return a1.c(..);
        a1.c(..).m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error while capturing replay", SentryLevel.WARNING);
        return u.e;
    }

    public final u u(String p0, SentryLevel p1) {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_1d;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'captureMessage' call is a no-op.", 0);
      L_1d:
        e.getClient();
        k.getClient(..).getClass();
        new q4();
        new Object();
        d = SentryLevel.WARNING;
        U = new Object(..);
        Y = "Instance is disabled and this 'captureMessage' call is a no-op.";
        k.getClient(..).l(new q4(..), e, 0);
        r3.m();
        r3.m(..).getLogger();
        "Error while capturing message: ".concat(SentryLevel.WARNING);
        r0.d(SentryLevel.ERROR, String.concat(..), 0);
      L_4e:
        e.L(a1.l(..));
        return a1.l(..);
    }

    public final u v(q4 p0, f0 p1) {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_1d;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'captureEvent' call is a no-op.", 0);
        return u.e;
      L_1d:
        0.I(SentryLevel.WARNING);
        0.getClient();
        k.getClient(..).l(SentryLevel.WARNING, 0, "Instance is disabled and this 'captureEvent' call is a no-op.");
        0.L(a1.l(..));
        return a1.l(..);
        r3.m();
        r3.m(..).getLogger();
        new StringBuilder("Error while capturing event with id: ");
        new StringBuilder(..).append(d);
        new StringBuilder(..).toString();
        r0.d(SentryLevel.ERROR, StringBuilder.toString(..), "Instance is disabled and this 'captureEvent' call is a no-op.");
        return a1.l(..);
    }

    public final h1 w(o6 p0, p6 p1) {
        M = e;
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_22;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'startTransaction' returns a no-op.", 0);
      L_22:
        r3.m();
        r3.m(..).getIgnoredSpanOrigins();
        i.a(M, v5.getIgnoredSpanOrigins(..));
        if (if-eqz(i.a(..))) goto L_49;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.DEBUG, "Returning no-op for span origin %s as the SDK has been configured to ignore it", v7);
      L_49:
        r3.m();
        r3.m(..).getInstrumenter();
        Object.equals(P);
        if (if-nez(Object.equals(..))) goto L_78;
        r3.m();
        r3.m(..).getLogger();
        r3.m();
        r3.m(..).getInstrumenter();
        r0.f(SentryLevel.DEBUG, "Returning no-op for instrumenter %s as the SDK has been configured to use instrumenter %s", v6);
      L_78:
        r3.m();
        r3.m(..).isTracingEnabled();
        if (if-nez(v5.isTracingEnabled(..))) goto L_95;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.INFO, "Tracing is disabled and this 'startTransaction' returns a no-op.", SentryLevel.DEBUG);
      L_95:
        if (if-eqz(Q)) goto L_9e;
        if (if-eqz(d)) goto L_9e;
      L_9e:
        e.F();
        if (if-nez(d)) goto L_af;
      L_af:
        0L.doubleValue();
      L_b3:
        Double.valueOf(Double.doubleValue(..), SentryLevel.DEBUG);
      L_b7:
        new j3(SentryLevel.INFO, Double.valueOf(..));
        r3.m();
        r3.m(..).getInternalTracesSampler();
        m6.a(new j3(..));
        SentryLevel.INFO.a(m6.a(..));
        r3.m();
        r3.m(..).getSpanFactory();
        a.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_10e;
        r3.m();
        r3.m(..).isContinuousProfilingEnabled();
        if (if-eqz(v5.isContinuousProfilingEnabled(..))) goto L_10e;
        r3.m();
        r3.m(..).getProfileLifecycle();
        if (if-ne(v5.getProfileLifecycle(..), ProfileLifecycle.TRACE)) goto L_10e;
        S.equals(u.e);
        if (if-eqz(u.equals(..))) goto L_10e;
        r3.m();
        r3.m(..).getContinuousProfiler();
        r3.m();
        r3.m(..).getInternalTracesSampler();
        n0.b(ProfileLifecycle.TRACE, v5.getInternalTracesSampler(..));
      L_10e:
        g1.a(SentryLevel.INFO, v5.getLogger(..), p1, d);
        a.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_13e;
        d.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_13e;
        r3.m();
        r3.m(..).getTransactionProfiler();
        i1.isRunning();
        if (if-nez(i1.isRunning(..))) goto L_137;
        i1.start();
        i1.a(g1.a(..));
      L_137:
        if (if-eqz(f)) goto L_13e;
        i1.a(g1.a(..));
      L_13e:
        if (if-ne(ScopeBindingMode.ON, d)) goto L_149;
        g1.a(..).s();
      L_149:
        return g1.a(..);
    }

    public final u x(Throwable p0, f0 p1) {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_1d;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'captureException' call is a no-op.", r3.isEnabled(..));
      L_1d:
        if (if-nez(SentryLevel.WARNING)) goto L_31;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "captureException called with null parameter.", r3.isEnabled(..));
      L_31:
        new q4(SentryLevel.WARNING);
        e.I(new q4(..));
        e.getClient();
        k.getClient(..).l(new q4(..), e, "captureException called with null parameter.");
        r3.m();
        r3.m(..).getLogger();
        new StringBuilder("Error while capturing exception: ");
        SentryLevel.WARNING.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        r0.d(SentryLevel.ERROR, StringBuilder.toString(..), "captureException called with null parameter.");
      L_62:
        e.L(a1.l(..));
        return a1.l(..);
    }

    public final u y(c0 p0, l6 p1, f0 p2, d3 p3) {
        r3.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_1f;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", p2);
        return u.e;
      L_1f:
        if (if-eqz(V)) goto L_e0;
        e.i();
        if (if-nez(c.i(..))) goto L_2f;
      L_2f:
      L_31:
        if (if-nez(v)) goto L_34;
      L_34:
        a.booleanValue();
      L_3a:
        Boolean.valueOf(Boolean.booleanValue(..));
        Boolean.TRUE.equals(Boolean.valueOf(..));
        if (if-nez(Boolean.equals(..))) goto L_af;
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.DEBUG, "Transaction %s was dropped due to sampling decision.", v8);
        r3.m();
        r3.m(..).getBackpressureMonitor();
        b.a();
        if (if-lez(b.a(..))) goto L_8b;
        r3.m();
        r3.m(..).getClientReportRecorder();
        e.a(DiscardReason.BACKPRESSURE, DataCategory.Transaction);
        r3.m();
        r3.m(..).getClientReportRecorder();
        W.size();
        e.c(DiscardReason.BACKPRESSURE, DataCategory.Span, ArrayList.size(..), "Transaction %s was dropped due to sampling decision.");
        return u.e;
      L_8b:
        r3.m();
        r3.m(..).getClientReportRecorder();
        e.a(DiscardReason.SAMPLE_RATE, DataCategory.Transaction);
        r3.m();
        r3.m(..).getClientReportRecorder();
        W.size();
        e.c(DiscardReason.SAMPLE_RATE, DataCategory.Span, ArrayList.size(..), "Transaction %s was dropped due to sampling decision.");
        return u.e;
      L_af:
        e.getClient();
        k.getClient(..).g(DataCategory.Span, DiscardReason.SAMPLE_RATE, e, ArrayList.size(..), "Transaction %s was dropped due to sampling decision.");
        return a1.g(..);
      L_bd:
      L_c2:
        a1.g(..).m();
        r3.m(..).getLogger();
        new StringBuilder("Error while capturing transaction with id: ");
        new StringBuilder(..).append(d);
        new StringBuilder(..).toString();
        r0.d(SentryLevel.ERROR, StringBuilder.toString(..), k.getClient(..));
        return u.e;
      L_e0:
        r3.m();
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Transaction: %s is not finished and this 'captureTransaction' call is a no-op.", v9);
        return u.e;
    }

    public final y0 z(String p0) {
        a.clone();
        b.clone();
        new r3(w0.clone(..), w0.clone(..), c);
        return new r3(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_172 (orig: r4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_172
package io.sentry;

public final class AppClass_172 /* orig: r4 */ {
    public s a;

    public r4(s p0) {
        new Object();
        a = p0;
        return;
    }

    public static t c(Throwable p0, l p1, Long p2, List p3, boolean p4) {
        p0.getClass();
        Object.getClass(..).getPackage();
        p0.getClass();
        Object.getClass(..).getName();
        new Object();
        p0.getMessage();
        if (if-eqz(Class.getPackage(..))) goto L_36;
        new StringBuilder();
        Class.getPackage(..).getName();
        new StringBuilder(..).append(Package.getName(..));
        new StringBuilder(..).append(".");
        new StringBuilder(..).toString();
        Class.getName(..).replace(StringBuilder.toString(..), "");
      L_36:
        if (if-eqz(Class.getPackage(..))) goto L_3d;
        Class.getPackage(..).getName();
      L_3d:
      L_3e:
        if (if-eqz(p3)) goto L_53;
        p3.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_53;
        new z(p3);
        if (if-eqz(p4)) goto L_51;
        i = Boolean.TRUE;
      L_51:
        w = new z(..);
      L_53:
        v = p2;
        d = String.replace(..);
        A = p1;
        i = 0;
        e = Throwable.getMessage(..);
        return new Object(..);
    }

    public void a(Throwable p0, AtomicInteger p1, HashSet p2, ArrayDeque p3, String p4) {
        p1.get();
      L_4:
        if (if-eqz(p0)) goto L_95;
        p2.add(p0);
        if (if-eqz(HashSet.add(..))) goto L_95;
        if (if-nez(p4)) goto L_10;
      L_10:
        if (if-eqz(HashSet.add(..))) goto L_24;
      L_24:
        new Object();
        Thread.currentThread();
      L_2f:
        Boolean.FALSE.equals(v);
        e.getStackTrace();
        a.c(Throwable.getStackTrace(..), Boolean.equals(..));
        Thread.currentThread(..).getId();
        Long.valueOf(Thread.getId(..), Throwable.getStackTrace(..));
        r4.c(e, new Object(..), Long.valueOf(..), s.c(..), 0);
        p3.addFirst(r4.c(..));
        if (if-nez(d)) goto L_56;
        d = "chained";
      L_56:
        p1.get();
        if (if-ltz(AtomicInteger.get(..))) goto L_62;
        Integer.valueOf(AtomicInteger.get(..));
        M = Integer.valueOf(..);
      L_62:
        p1.incrementAndGet();
        Integer.valueOf(AtomicInteger.incrementAndGet(..));
        L = Integer.valueOf(..);
        e.getSuppressed();
        if (if-eqz(Throwable.getSuppressed(..))) goto L_86;
        if (if-lez(d)) goto L_86;
      L_76:
        if (if-ge(0, d)) goto L_86;
        r4.a(Long.valueOf(..), p1, p2, p3, "suppressed");
      L_86:
        e.getCause();
      L_95:
        return;
    }

    public ArrayList b(Map p0, ArrayList p1, boolean p2, boolean p3) {
        Thread.currentThread();
        p0.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_b6;
        new ArrayList();
        p0.containsKey(Thread.currentThread(..));
        if (if-nez(Map.containsKey(..))) goto L_1c;
        Thread.currentThread(..).getStackTrace();
        p0.put(Thread.currentThread(..), Thread.getStackTrace(..));
      L_1c:
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_24:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b5;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        if (if-ne(Map$Entry.getKey(..), Thread.currentThread(..))) goto L_3b;
        if (if-eqz(p2)) goto L_4d;
      L_3b:
        if (if-eqz(p1)) goto L_4f;
        Map$Entry.getKey(..).getId();
        Long.valueOf(Thread.getId(..), v6);
        p1.contains(Long.valueOf(..));
        if (if-eqz(List.contains(..))) goto L_4f;
        if (if-nez(p2)) goto L_4f;
      L_4d:
      L_4f:
      L_50:
        Iterator.next(..).getValue();
        Iterator.next(..).getKey();
        new Object();
        Map$Entry.getKey(..).getName();
        i = Thread.getName(..);
        Map$Entry.getKey(..).getPriority();
        Integer.valueOf(Thread.getPriority(..));
        e = Integer.valueOf(..);
        Map$Entry.getKey(..).getId();
        Long.valueOf(Thread.getId(..), v8);
        d = Long.valueOf(..);
        Map$Entry.getKey(..).isDaemon();
        Boolean.valueOf(Thread.isDaemon(..));
        B = Boolean.valueOf(..);
        Map$Entry.getKey(..).getState();
        Thread.getState(..).name();
        v = Enum.name(..);
        Boolean.valueOf(0);
        w = Boolean.valueOf(..);
        if (if-eqz(p3)) goto L_b0;
        a.c(Map$Entry.getValue(..), 0);
        if (if-eqz(s.c(..))) goto L_b0;
        s.c(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_b0;
        new z(s.c(..));
        i = Boolean.TRUE;
        M = new z(..);
      L_b0:
        new ArrayList(..).add(new Object(..));
      L_b5:
        return new ArrayList(..);
      L_b6:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_173 (orig: r5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_173
package io.sentry;

public abstract class AppClass_173 /* orig: r5 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_174 (orig: r6)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_174
package io.sentry;

public final class AppClass_174 /* orig: r6 */ {
    public u d;
    public String e;
    public String i;
    public String v;
    public HashMap w;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("event_id");
        d.serialize(p0, p1);
        if (if-eqz(e)) goto L_1f;
        p0.q("name");
        p0.z(e);
      L_1f:
        if (if-eqz(i)) goto L_29;
        p0.q("email");
        p0.z(i);
      L_29:
        if (if-eqz(v)) goto L_33;
        p0.q("comments");
        p0.z(v);
      L_33:
        if (if-eqz(w)) goto L_51;
        w.keySet();
        Map.keySet(..).iterator();
      L_3f:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_51;
        Set.iterator(..).next();
        xp5.z(w, Iterator.next(..), p0, Iterator.next(..), p1);
      L_51:
        p0.m();
        return;
    }

    public final String toString() {
        new StringBuilder("UserFeedback{eventId=");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(", name='");
        new StringBuilder(..).append(e);
        new StringBuilder(..).append("', email='");
        new StringBuilder(..).append(i);
        new StringBuilder(..).append("', comments='");
        db0.o(new StringBuilder(..), v, "'}");
        return db0.o(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_175 (orig: s)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_175
package io.sentry;

public final class AppClass_175 /* orig: s */ {
    public final int a;
    public v5 b;

    public s(int p0) {
        a = p0;
        new Object();
        return;
    }

    public s(v5 p0) {
        a = 2;
        new Object();
        b = p0;
        return;
    }

    public boolean a() {
        if (if-nez(a.d)) goto L_3e;
        a.e.a();
        if (if-nez(a.d)) goto L_31;
        new Object();
        a = 0;
        new Object();
        b = new Object(..);
        new ReentrantLock();
        c = new ReentrantLock(..);
        VarHandle.storeStoreFence();
        d = new Object(..);
      L_31:
        AutoClosableReentrantLock.a(..).close();
      L_35:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_3d:
        throw this;
      L_3e:
        if (if-eqz(a)) goto L_46;
      L_46:
        c.a();
        if (if-eqz(a)) goto L_5b;
      L_51:
        AutoClosableReentrantLock.a(..).close();
        a = 1;
      L_5b:
        ClassLoader.getSystemClassLoader();
        ClassLoader.getSystemClassLoader(..).getResources("META-INF/MANIFEST.MF");
      L_65:
        ClassLoader.getResources(..).hasMoreElements();
        if (if-eqz(Enumeration.hasMoreElements(..))) goto L_51;
        ClassLoader.getResources(..).nextElement();
        Enumeration.nextElement(..).openStream();
        new Manifest(URL.openStream(..));
        new Manifest(..).getMainAttributes();
        if (if-eqz(Manifest.getMainAttributes(..))) goto L_65;
        Manifest.getMainAttributes(..).getValue("Sentry-Opentelemetry-SDK-Name");
        Manifest.getMainAttributes(..).getValue("Implementation-Version");
        Manifest.getMainAttributes(..).getValue("Sentry-SDK-Name");
        Manifest.getMainAttributes(..).getValue("Sentry-SDK-Package-Name");
        if (if-eqz(Attributes.getValue(..))) goto L_ff;
        if (if-eqz(Attributes.getValue(..))) goto L_ff;
        b.getClass();
        b.getClass();
        Manifest.getMainAttributes(..).getValue("Sentry-Opentelemetry-Version-Name");
        if (if-eqz(Attributes.getValue(..))) goto L_c3;
        x4.d();
        x4.d(..).b("maven:io.opentelemetry:opentelemetry-sdk", Attributes.getValue(..));
        x4.d();
        x4.d(..).a("OpenTelemetry");
      L_c3:
        Manifest.getMainAttributes(..).getValue("Sentry-Opentelemetry-Javaagent-Version-Name");
        if (if-eqz(Attributes.getValue(..))) goto L_dd;
        x4.d();
        x4.d(..).b("maven:io.opentelemetry.javaagent:opentelemetry-javaagent", Attributes.getValue(..));
        x4.d();
        x4.d(..).a("OpenTelemetry-Agent");
      L_dd:
        Attributes.getValue(..).equals("sentry.java.opentelemetry.agentless");
        if (if-eqz(String.equals(..))) goto L_ee;
        x4.d();
        x4.d(..).a("OpenTelemetry-Agentless");
      L_ee:
        Attributes.getValue(..).equals("sentry.java.opentelemetry.agentless-spring");
        if (if-eqz(String.equals(..))) goto L_ff;
        x4.d();
        x4.d(..).a("OpenTelemetry-Agentless-Spring");
      L_ff:
        if (if-eqz(Attributes.getValue(..))) goto L_65;
        if (if-eqz(Attributes.getValue(..))) goto L_65;
        if (if-eqz(Attributes.getValue(..))) goto L_65;
        Attributes.getValue(..).startsWith("sentry.java");
        if (if-eqz(String.startsWith(..))) goto L_65;
        x4.d();
        x4.d(..).b(Attributes.getValue(..), Attributes.getValue(..));
      L_116:
        AutoClosableReentrantLock.a(..).close();
        ClassLoader.getResources(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_11e:
        throw ClassLoader.getResources(..);
      L_11f:
        a = 1;
        throw this;
      L_122:
        x4.d();
        b.getFatalLogger();
        x4.d(..).c(v5.getFatalLogger(..));
        return x4.c(..);
        x4.d();
        b.getFatalLogger();
        x4.d(..).c(v5.getFatalLogger(..));
        return x4.c(..);
    }

    public List b() {
        new Exception();
        new Exception(..).getStackTrace();
        s.c(Throwable.getStackTrace(..), 0);
        if (if-nez(s.c(..))) goto L_13;
        return Collections.EMPTY_LIST;
      L_13:
        Collections.EMPTY_LIST.size();
        new ArrayList(ArrayList.size(..));
        Collections.EMPTY_LIST.iterator();
      L_20:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3b;
        ArrayList.iterator(..).next();
        Boolean.TRUE.equals(O);
        if (if-eqz(Boolean.equals(..))) goto L_20;
        new ArrayList(..).add(Iterator.next(..));
      L_3b:
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_42;
        return new ArrayList(..);
      L_42:
        Collections.EMPTY_LIST.size();
        new ArrayList(ArrayList.size(..));
        Collections.EMPTY_LIST.iterator();
      L_4f:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_85;
        ArrayList.iterator(..).next();
        if (if-eqz(A)) goto L_81;
        A.startsWith("sun.");
        if (if-nez(String.startsWith(..))) goto L_4f;
        A.startsWith("java.");
        if (if-nez(String.startsWith(..))) goto L_4f;
        A.startsWith("android.");
        if (if-nez(String.startsWith(..))) goto L_4f;
        A.startsWith("com.android.");
        if (if-eqz(String.startsWith(..))) goto L_81;
      L_81:
        new ArrayList(..).add(Iterator.next(..));
      L_85:
        return new ArrayList(..);
    }

    public ArrayList c(StackTraceElement[] p0, boolean p1) {
        if (if-eqz(p0)) goto L_77;
        if (if-lez(v0)) goto L_77;
        new ArrayList();
      L_c:
        if (if-ge(0, v1)) goto L_73;
        if (if-eqz(v3)) goto L_70;
        StackTraceElement.getClassName();
        if (if-nez(p1)) goto L_31;
        StackTraceElement.getClassName(..).startsWith("io.sentry.");
        if (if-eqz(String.startsWith(..))) goto L_31;
        StackTraceElement.getClassName(..).startsWith("io.sentry.samples.");
        if (if-nez(String.startsWith(..))) goto L_31;
        StackTraceElement.getClassName(..).startsWith("io.sentry.mobile.");
        if (if-nez(String.startsWith(..))) goto L_31;
      L_31:
        new Object();
        s.d(StackTraceElement.getClassName(..));
        O = s.d(..);
        A = StackTraceElement.getClassName(..);
        StackTraceElement.getMethodName();
        w = StackTraceElement.getMethodName(..);
        StackTraceElement.getFileName();
        v = StackTraceElement.getFileName(..);
        StackTraceElement.getLineNumber();
        if (if-ltz(StackTraceElement.getLineNumber(..))) goto L_5a;
        StackTraceElement.getLineNumber();
        Integer.valueOf(StackTraceElement.getLineNumber(..));
        B = Integer.valueOf(..);
      L_5a:
        StackTraceElement.isNativeMethod();
        Boolean.valueOf(StackTraceElement.isNativeMethod(..));
        Q = Boolean.valueOf(..);
        new ArrayList(..).add(new Object(..));
        new ArrayList(..).size();
        if (if-lt(ArrayList.size(..), 100)) goto L_70;
      L_70:
      L_73:
        Collections.reverse(new ArrayList(..));
        return new ArrayList(..);
      L_77:
        return 0;
    }

    public Boolean d(String p0) {
        if (if-eqz(p0)) goto L_47;
        p0.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_b;
      L_b:
        b.getInAppIncludes();
        List.iterator();
      L_13:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_28;
        List.iterator(..).next();
        p0.startsWith(Iterator.next(..));
        if (if-eqz(String.startsWith(..))) goto L_13;
        return Boolean.TRUE;
      L_28:
        Boolean.TRUE.getInAppExcludes();
        List.iterator();
      L_30:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_45;
        List.iterator(..).next();
        p0.startsWith(Iterator.next(..));
        if (if-eqz(String.startsWith(..))) goto L_30;
        return Boolean.FALSE;
      L_45:
        return 0;
      L_47:
        return Boolean.TRUE;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_176 (orig: s0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_176
package io.sentry;

public abstract class AppClass_176 /* orig: s0 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_177 (orig: s1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_177
package io.sentry;

public final class AppClass_177 /* orig: s1 */ {
    public ArrayList a;

    public final Object getValue() {
        return a;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_178 (orig: s2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_178
package io.sentry;

public final class AppClass_178 /* orig: s2 */ {
    public static final s2 b;
    public final int a;

    static <clinit>() {
        new s2(0);
        b = new s2(..);
        return;
    }

    public s2(int p0) {
        a = p0;
        new Object();
        return;
    }

    public final h1 a(o6 p0, r3 p1, p6 p2, l p3) {
        new Object();
        new u();
        a = new u(..);
        new CopyOnWriteArrayList();
        c = new CopyOnWriteArrayList(..);
        f = d6.c;
        i = 0;
        new ReentrantLock();
        j = new ReentrantLock(..);
        new ReentrantLock();
        k = new ReentrantLock(..);
        new AtomicBoolean(0);
        l = new AtomicBoolean(..);
        new AtomicBoolean(0);
        m = new AtomicBoolean(..);
        new c();
        p = new c(..);
        new Object();
        g = 0;
        new AtomicBoolean(0);
        h = new AtomicBoolean(..);
        new ConcurrentHashMap();
        k = new ConcurrentHashMap(..);
        new ConcurrentHashMap();
        l = new ConcurrentHashMap(..);
        new ConcurrentHashMap();
        new ReentrantLock();
        c = p0;
        M = e;
        d = new Object(..);
        f = p1;
        j = 0;
        if (if-eqz(c)) goto L_80;
        a = c;
      L_80:
        p1.m();
        r3.m(..).getDateProvider();
        h4.b();
        a = h4.b(..);
      L_8e:
        i = p2;
        b = new Object(..);
        e = T;
        o = P;
        d = p1;
        new Object(..).F();
        Boolean.TRUE.equals(e6.F(..));
        if (if-eqz(Boolean.equals(..))) goto L_a9;
      L_a9:
      L_aa:
        q = 0;
        n = U;
        r = p2;
        new Object(..).G(new Object(..));
        new Object(..).E();
        e6.E(..).equals(u.e);
        if (if-nez(u.equals(..))) goto L_d5;
        new Object(..).F();
        Boolean.TRUE.equals(e6.F(..));
        if (if-eqz(Boolean.equals(..))) goto L_d5;
        new c3(e6.E(..));
        new c(..).k(new c3(..), "profile");
      L_d5:
        if (if-eqz(0)) goto L_da;
        0.d(new Object(..));
      L_da:
        if (if-nez(h)) goto L_e8;
        if (if-eqz(i)) goto L_e3;
      L_e3:
        VarHandle.storeStoreFence();
      L_e8:
        new Timer(1);
        i = new Timer(..);
        if (if-eqz(i)) goto L_150;
        new ReentrantLock(..).a();
        if (if-eqz(i)) goto L_143;
        new Object(..).A();
        new AtomicBoolean(..).set(1);
        new c6(new Object(..), 1);
        h = new c6(..);
        i.longValue();
        i.schedule(h, Long.longValue(..), e6.F(..));
        d.m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.WARNING, "Failed to schedule finish timer", i);
        new Object(..).getStatus();
        if (if-eqz(e6.getStatus(..))) goto L_12e;
      L_12e:
      L_130:
        if (if-eqz(h)) goto L_137;
      L_137:
      L_138:
        new Object(..).d(SpanStatus.DEADLINE_EXCEEDED, 0, 0);
        m.set(0);
      L_143:
        AutoClosableReentrantLock.a(..).close();
      L_147:
        AutoClosableReentrantLock.a(..).close();
        new Object(..).addSuppressed(m);
      L_14f:
        throw new Object(..);
      L_150:
        new Object(..).u();
      L_154:
        return new Object(..);
        return t2.a;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_179 (orig: s3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_179
package io.sentry;

public final class AppClass_179 /* orig: s3 */ {
    public static final s3 a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final void a(boolean p0) {
        y3.d();
        return;
    }

    public final void b(long p0) {
        y3.e();
        y3.e(..).b(p0, v2);
        return;
    }

    public final f1 c() {
        y3.e();
        y3.e(..).c();
        return y0.c(..);
    }

    public final q0 clone() {
        y3.e();
        y3.e(..).clone();
        return y0.clone(..);
    }

    public final Object clone() {
        s3.clone();
        return s3.clone(..);
    }

    public final boolean d() {
        y3.e();
        y3.e(..).d();
        return y0.d(..);
    }

    public final void e(f0 p0) {
        y3.n(p0);
        return;
    }

    public final void f(String p0, String p1) {
        y3.m(p0, p1);
        return;
    }

    public final void g() {
        y3.e();
        y3.e(..).g();
        return;
    }

    public final p h() {
        y3.e();
        y3.e(..).h();
        return y0.h(..);
    }

    public final void i() {
        y3.e();
        y3.e(..).i();
        return;
    }

    public final boolean isEnabled() {
        y3.j();
        return y3.j(..);
    }

    public final void j(f p0, f0 p1) {
        y3.e();
        y3.e(..).j(p0, p1);
        return;
    }

    public final u k(c p0, f0 p1) {
        y3.e();
        y3.e(..).k(p0, p1);
        return y0.k(..);
    }

    public final v5 m() {
        y3.e();
        y3.e(..).m();
        return y0.m(..);
    }

    public final h1 n() {
        y3.e();
        y3.e(..).n();
        return y0.n(..);
    }

    public final void o(f p0) {
        new f0();
        s3.j(p0, new f0(..));
        return;
    }

    public final u p(b3 p0) {
        y3.e();
        y3.e(..).p(p0);
        return y0.p(..);
    }

    public final a q() {
        y3.e();
        y3.e(..).q();
        return y0.q(..);
    }

    public final void r(o3 p0) {
        y3.e();
        y3.e(..).r(p0);
        return;
    }

    public final a s() {
        y3.e();
        y3.e(..).s();
        return y0.s(..);
    }

    public final u t(w5 p0, f0 p1) {
        y3.e();
        y3.e(..).t(p0, p1);
        return y0.t(..);
    }

    public final u u(String p0, SentryLevel p1) {
        y3.e();
        y3.e(..).u(p0, p1);
        return y0.u(..);
    }

    public final u v(q4 p0, f0 p1) {
        y3.e();
        y3.e(..).v(p0, p1);
        return y0.v(..);
    }

    public final h1 w(o6 p0, p6 p1) {
        y3.o(p0, p1);
        return y3.o(..);
    }

    public final u x(Throwable p0, f0 p1) {
        y3.e();
        y3.e(..).x(p0, p1);
        return y0.x(..);
    }

    public final u y(c0 p0, l6 p1, f0 p2, d3 p3) {
        y3.e();
        y3.e(..).y(p0, p1, p2, p3);
        return y0.y(..);
    }

    public final y0 z(String p0) {
        y3.e();
        y3.e(..).z("getCurrentScopes");
        return y0.z(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_180 (orig: s4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_180
package io.sentry;

public final class AppClass_180 /* orig: s4 */ {
    public final boolean cancel(boolean p0) {
        return 1;
    }

    public final Object get() {
        new CancellationException();
        throw new CancellationException(..);
    }

    public final Object get(long p0, TimeUnit p1) {
        new CancellationException();
        throw new CancellationException(..);
    }

    public final boolean isCancelled() {
        return 1;
    }

    public final boolean isDone() {
        return 1;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_181 (orig: s5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_181
package io.sentry;

public abstract class AppClass_181 /* orig: s5 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_182 (orig: t)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_182
package io.sentry;

public final class AppClass_182 /* orig: t */ {
    public v a;

    public final boolean accept(File p0, String p1) {
        a.a(p1);
        return v.a(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_183 (orig: t0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_183
package io.sentry;

public abstract class AppClass_183 /* orig: t0 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_184 (orig: t1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_184
package io.sentry;

public final class AppClass_184 /* orig: t1 */ {
    public HashMap a;

    public final Object getValue() {
        return a;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_185 (orig: t2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_185
package io.sentry;

public final class AppClass_185 /* orig: t2 */ {
    public static final t2 a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final void a(SpanStatus p0) {
        return;
    }

    public final z5 b() {
        new z5(u.e, k6.e, Boolean.FALSE);
        return new z5(..);
    }

    public final boolean c() {
        return 1;
    }

    public final void d(SpanStatus p0, boolean p1, f0 p2) {
        return;
    }

    public final void e() {
        return;
    }

    public final void f(String p0) {
        return;
    }

    public final f1 g(String p0, String p1, g4 p2, Instrumenter p3, n51 p4) {
        return r2.a;
    }

    public final String getDescription() {
        return 0;
    }

    public final String getName() {
        return "";
    }

    public final SpanStatus getStatus() {
        return 0;
    }

    public final u h() {
        return u.e;
    }

    public final f1 i(String p0) {
        return r2.a;
    }

    public final void j(String p0, Long p1, MeasurementUnit$Duration p2) {
        return;
    }

    public final l6 k() {
        new l6(u.e, "", 0, 0, 0, 0, 0, 0, 0, 0);
        return new l6(..);
    }

    public final boolean l() {
        return 1;
    }

    public final void m(Number p0, String p1) {
        return;
    }

    public final void n(Throwable p0) {
        return;
    }

    public final void o(SpanStatus p0) {
        return;
    }

    public final d p(List p0) {
        return 0;
    }

    public final f1 q(String p0, String p1, g4 p2, Instrumenter p3) {
        return r2.a;
    }

    public final void r(Object p0, String p1) {
        return;
    }

    public final void s() {
        return;
    }

    public final f1 t() {
        return 0;
    }

    public final void u() {
        return;
    }

    public final h6 v() {
        new h6(u.e, k6.e, "op", 0);
        return new h6(..);
    }

    public final g4 w() {
        new f5();
        return new f5(..);
    }

    public final void x(SpanStatus p0, g4 p1) {
        return;
    }

    public final f1 y(String p0, String p1) {
        return r2.a;
    }

    public final g4 z() {
        new f5();
        return new f5(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_186 (orig: t3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_186
package io.sentry;

public final class AppClass_186 /* orig: t3 */ {
    public r0 a;
    public String b;
    public v c;
    public File d;

    public final void a() {
        a.f(SentryLevel.DEBUG, "Started processing cached files from %s", v5);
        d.getAbsolutePath();
        b.f(SentryLevel.DEBUG, "Processing dir. %s", v7);
        new Object();
        a = c;
        VarHandle.storeStoreFence();
        d.listFiles(new Object(..));
        if (if-nez(File.listFiles(..))) goto L_48;
        d.getAbsolutePath();
        b.f(SentryLevel.ERROR, "Cache dir %s is null or is not a directory.", v4);
      L_48:
        Integer.valueOf(v8);
        d.getAbsolutePath();
        b.f("Cache dir %s is null or is not a directory.", "Processing %d items from cache dir %s", v8);
      L_5d:
        if (if-ge(0, "Cache dir %s is null or is not a directory.")) goto L_f2;
        File.getAbsolutePath(..).isFile();
        if (if-nez(File.isFile(..))) goto L_77;
        File.getAbsolutePath(..).getAbsolutePath();
        b.f(SentryLevel.DEBUG, "File %s is not a File.", v9);
      L_77:
        File.getAbsolutePath();
        SynchronizedCollection.contains(File.getAbsolutePath(..));
        if (if-eqz(SynchronizedCollection.contains(..))) goto L_90;
        b.f(SentryLevel.DEBUG, "File '%s' has already been processed so it will not be processed again.", v10);
      L_90:
        a.h();
        if (if-eqz(y0.h(..))) goto L_aa;
        y0.h(..).g(DataCategory.All);
        if (if-eqz(p.g(..))) goto L_aa;
        b.f(SentryLevel.INFO, "DirectoryProcessor, rate limiting active.", v4);
      L_aa:
        b.f(SentryLevel.DEBUG, "Processing file: %s", r0.f(..));
        new Object();
        d = 0;
        e = 0;
        v = c;
        A = v10;
        B = v4;
        new CountDownLatch(1);
        i = new CountDownLatch(..);
        w = b;
        VarHandle.storeStoreFence();
        a.l(new Object(..));
        SentryLevel.INFO.b(SentryLevel.DEBUG, a.l(..));
        Thread.sleep(100L, a.l(..));
      L_df:
      L_e3:
        d.getAbsolutePath();
        b.b(SentryLevel.ERROR, SentryLevel.INFO, "Failed processing '%s'", v14);
      L_f2:
        a.f(SentryLevel.DEBUG, "Finished processing cached files from %s", r0.b(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_187 (orig: t4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_187
package io.sentry;

public final class AppClass_187 /* orig: t4 */ {
    public v5 d;
    public Object e;
    public Object i;
    public Object v;

    public t4() {
        new h0(1);
        new ScheduledThreadPoolExecutor(1, new h0(..));
        new t4(new ScheduledThreadPoolExecutor(..), 0);
        return;
    }

    public t4(v5 p0) {
        new h0(1);
        new ScheduledThreadPoolExecutor(1, new h0(..));
        new t4(new ScheduledThreadPoolExecutor(..), p0);
        return;
    }

    public t4(ScheduledThreadPoolExecutor p0, v5 p1) {
        new Object();
        new ReentrantLock();
        i = new ReentrantLock(..);
        new p(1);
        v = new p(..);
        e = p0;
        d = p1;
        return;
    }

    public void c(long p0) {
        i.a();
        e.isShutdown();
        if (if-nez(ExecutorService.isShutdown(..))) goto L_2d;
        e.shutdown();
        e.awaitTermination(p0, v4, TimeUnit.MILLISECONDS);
        if (if-nez(ExecutorService.awaitTermination(..))) goto L_2d;
        e.shutdownNow();
        e.shutdownNow();
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
      L_2d:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_31:
        AutoClosableReentrantLock.a(..).close();
        Thread.currentThread(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_39:
        throw Thread.currentThread(..);
    }

    public void g() {
        new a(2);
        e = this;
        VarHandle.storeStoreFence();
        e.submit(new a(..));
        return;
        if (if-eqz(d)) goto L_2f;
        d.getLogger();
        new StringBuilder("Prewarm task rejected from ");
        new StringBuilder(..).append(e);
        new StringBuilder(..).toString();
        r0.d(SentryLevel.WARNING, StringBuilder.toString(..), new a(..));
      L_2f:
        return;
    }

    public boolean isClosed() {
        i.a();
        e.isShutdown();
        AutoClosableReentrantLock.a(..).close();
        return ExecutorService.isShutdown(..);
        AutoClosableReentrantLock.a(..).close();
        ExecutorService.isShutdown(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_1d:
        throw ExecutorService.isShutdown(..);
    }

    public Future k(Runnable p0, long p1) {
        e.schedule(p0, p1, v4, TimeUnit.MILLISECONDS);
        return ScheduledThreadPoolExecutor.schedule(..);
    }

    public Future submit(Runnable p0) {
        e.getQueue();
        Collection.size();
        if (if-lt(Collection.size(..), 271)) goto L_13;
        e.purge();
      L_13:
        e.getQueue();
        Collection.size();
        if (if-ge(Collection.size(..), 271)) goto L_22;
        e.submit(p0);
        return ScheduledThreadPoolExecutor.submit(..);
      L_22:
        if (if-eqz(d)) goto L_48;
        d.getLogger();
        new StringBuilder("Task ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(" rejected from ");
        new StringBuilder(..).append(e);
        new StringBuilder(..).toString();
        r0.f(SentryLevel.WARNING, StringBuilder.toString(..), 0);
      L_48:
        new Object();
        return new Object(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_188 (orig: t5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_188
package io.sentry;

public final class AppClass_188 /* orig: t5 */ {
    public String a;
    public String b;
    public String c;
    public String d;

}


// ============================================================
// CLASS: io.sentry.AppClass_189 (orig: u)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_189
package io.sentry;

public final class AppClass_189 /* orig: u */ {
    public String A;
    public Queue B;
    public boolean d;
    public boolean e;
    public CountDownLatch i;
    public long v;
    public r0 w;

    public final boolean a() {
        return d;
    }

    public final void b(boolean p0) {
        e = p0;
        i.countDown();
        return;
    }

    public final void c(boolean p0) {
        d = p0;
        return;
    }

    public final boolean d() {
        i.await(v, v2, TimeUnit.MILLISECONDS);
        return CountDownLatch.await(..);
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
        w.d(SentryLevel.ERROR, "Exception while awaiting on lock.", i);
        return 0;
    }

    public final boolean e() {
        return e;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_190 (orig: u0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_190
package io.sentry;

public abstract class AppClass_190 /* orig: u0 */ {
    public abstract void a() {
        // native or abstract
    }

    public abstract void b(y2 p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_191 (orig: u1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_191
package io.sentry;

public final class AppClass_191 /* orig: u1 */ {
    public String a;

    public final Object getValue() {
        return a;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_192 (orig: u2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_192
package io.sentry;

public final class AppClass_192 /* orig: u2 */ {
    public static final u2 d;

    static <clinit>() {
        new Object();
        d = new Object(..);
        return;
    }

    public final g j(v5 p0, c p1) {
        return j.d;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_193 (orig: u3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_193
package io.sentry;

public final class AppClass_193 /* orig: u3 */ {
    public final int a;
    public q b;

    public u3(int p0) {
        a = p0;
        new Object();
        return;
    }

    public static boolean b(r0 p0, String p1) {
        if (if-eqz(p1)) goto L_b;
        p1.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_9;
      L_9:
        return 1;
      L_b:
        1.f(SentryLevel.INFO, "No cached dir path is defined in options.", v2);
        return 0;
    }

    public final t3 a(y0 p0, v5 p1) {
        a.P(p0, "Scopes are required");
        a.P(p1, "SentryOptions is required");
        d.getOutboxPath();
        if (if-eqz(v5.getOutboxPath(..))) goto L_5a;
        p1.getLogger();
        u3.b(v5.getLogger(..), v5.getOutboxPath(..));
        if (if-nez(u3.b(..))) goto L_26;
      L_26:
        p1.getEnvelopeReader();
        p1.getSerializer();
        p1.getLogger();
        p1.getFlushTimeoutMillis();
        p1.getMaxQueueSize();
        new x2(p0, v5.getEnvelopeReader(..), v5.getSerializer(..), v5.getLogger(..), v5.getFlushTimeoutMillis(..), v9, v5.getMaxQueueSize(..));
        p1.getLogger();
        new File(v5.getOutboxPath(..));
        new Object();
        a = v5.getLogger(..);
        b = v5.getOutboxPath(..);
        c = new x2(..);
        d = new File(..);
        VarHandle.storeStoreFence();
      L_5a:
        new File(..).getLogger();
        r0.f(SentryLevel.ERROR, "No outbox dir path is defined in options.", u3.b(..));
      L_67:
        return new Object(..);
        a.P(SentryLevel.ERROR, p0);
        a.P("No outbox dir path is defined in options.", new x2(..));
        d.getCacheDirPath();
        if (if-eqz(v5.getCacheDirPath(..))) goto L_c8;
        v5.getLogger();
        u3.b(v5.getLogger(..), v5.getCacheDirPath(..));
        if (if-nez(u3.b(..))) goto L_86;
      L_86:
        v5.getSerializer();
        v5.getLogger();
        v5.getFlushTimeoutMillis();
        v5.getMaxQueueSize();
        new v(SentryLevel.ERROR, v5.getLogger(..), v5.getFlushTimeoutMillis(..), v5.getSerializer(..), v5.getMaxQueueSize(..));
        e = SentryLevel.ERROR;
        a.P(v5.getSerializer(..), "Serializer is required.");
        f = v5.getSerializer(..);
        a.P(v5.getLogger(..), "Logger is required.");
        g = v5.getLogger(..);
        VarHandle.storeStoreFence();
        v5.getLogger();
        new File(v5.getCacheDirPath(..));
        new Object();
        a = v5.getLogger(..);
        b = v5.getCacheDirPath(..);
        c = new v(..);
        d = new File(..);
        VarHandle.storeStoreFence();
      L_c8:
        new File(..).getLogger();
        r0.f(SentryLevel.ERROR, "No cache dir path is defined in options.", "Serializer is required.");
      L_d5:
        return new Object(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_194 (orig: u4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_194
package io.sentry;

public final class AppClass_194 /* orig: u4 */ {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;

    public final boolean a() {
        return c;
    }

    public final boolean b() {
        return a;
    }

    public final boolean c() {
        return f;
    }

    public final boolean d() {
        return d;
    }

    public final boolean e() {
        return b;
    }

    public final boolean f() {
        return e;
    }

    public final void g(boolean p0) {
        c = p0;
        return;
    }

    public final void h(boolean p0) {
        a = p0;
        return;
    }

    public final void i(boolean p0) {
        f = p0;
        return;
    }

    public final void j(boolean p0) {
        d = p0;
        return;
    }

    public final void k(boolean p0) {
        b = p0;
        return;
    }

    public final void l(boolean p0) {
        e = p0;
        return;
    }

    public final String toString() {
        new StringBuilder("SentryFeedbackOptions{isNameRequired=");
        new StringBuilder(..).append(a);
        new StringBuilder(..).append(", showName=");
        new StringBuilder(..).append(b);
        new StringBuilder(..).append(", isEmailRequired=");
        new StringBuilder(..).append(c);
        new StringBuilder(..).append(", showEmail=");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(", useSentryUser=");
        new StringBuilder(..).append(e);
        new StringBuilder(..).append(", showBranding=");
        g.k(new StringBuilder(..), f, ", formTitle='Report a Bug', submitButtonLabel='Send Bug Report', cancelButtonLabel='Cancel', nameLabel='Name', namePlaceholder='Your Name', emailLabel='Email', emailPlaceholder='your.email@example.org', isRequiredLabel=' (Required)', messageLabel='Description', messagePlaceholder='What's the bug? What did you expect?'}");
        return g.k(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_195 (orig: u5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_195
package io.sentry;

public abstract class AppClass_195 /* orig: u5 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_196 (orig: v)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_196
package io.sentry;

public abstract class AppClass_196 /* orig: v */ {
    public final y0 a;
    public final r0 b;
    public final long c;
    public final Queue d;

    public v(y0 p0, r0 p1, long p2, int p3) {
        new Object();
        a = p0;
        b = p1;
        c = p2;
        new CircularFifoQueue(p3);
        new Object();
        d = new CircularFifoQueue(..);
        new ReentrantLock();
        e = new ReentrantLock(..);
        d = new Object(..);
        return;
    }

    public abstract boolean a(String p0) {
        // native or abstract
    }

    public abstract void b(File p0, f0 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_197 (orig: v0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_197
package io.sentry;

public abstract class AppClass_197 /* orig: v0 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_198 (orig: v1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_198
package io.sentry;

public final class AppClass_198 /* orig: v1 */ {
    public Object a;

    public final Object getValue() {
        return a;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_199 (orig: v2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_199
package io.sentry;

public final class AppClass_199 /* orig: v2 */ {
    public static final v2 a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final boolean a() {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_200 (orig: v3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_200
package io.sentry;

public final class AppClass_200 /* orig: v3 */ {
    public final int d;
    public v5 e;

    public v3(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        e.getFlushTimeoutMillis();
        y3.e();
        y3.e(..).b(v5.getFlushTimeoutMillis(..), v1);
        return;
        y3.e(..).getOptionsObservers();
        List.iterator();
      L_1b:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_96;
        List.iterator(..).next();
        y3.e(..).getRelease();
        if (if-nez(v5.getRelease(..))) goto L_38;
        Iterator.next(..).a("release.json");
      L_38:
        Iterator.next(..).b(v5.getRelease(..), "release.json");
      L_3b:
        y3.e(..).getProguardUuid();
        if (if-nez(v5.getProguardUuid(..))) goto L_49;
        Iterator.next(..).a("proguard-uuid.json");
      L_49:
        Iterator.next(..).b(v5.getProguardUuid(..), "proguard-uuid.json");
      L_4c:
        y3.e(..).getSdkVersion();
        if (if-nez(v5.getSdkVersion(..))) goto L_58;
        Iterator.next(..).a("sdk-version.json");
      L_58:
        Iterator.next(..).b(v5.getSdkVersion(..), "sdk-version.json");
      L_5b:
        y3.e(..).getDist();
        if (if-nez(v5.getDist(..))) goto L_67;
        Iterator.next(..).a("dist.json");
      L_67:
        Iterator.next(..).b(v5.getDist(..), "dist.json");
      L_6a:
        y3.e(..).getEnvironment();
        if (if-nez(v5.getEnvironment(..))) goto L_76;
        Iterator.next(..).a("environment.json");
      L_76:
        Iterator.next(..).b(v5.getEnvironment(..), "environment.json");
      L_79:
        y3.e(..).getTags();
        Iterator.next(..).b(v5.getTags(..), "tags.json");
        y3.e(..).getSessionReplay();
        if (if-nez(b)) goto L_8e;
        Iterator.next(..).a("replay-error-sample-rate.json");
      L_8e:
        b.toString();
        Iterator.next(..).b(Double.toString(..), "replay-error-sample-rate.json");
      L_96:
        y3.e(..).findPersistingScopeObserver();
        if (if-eqz(v5.findPersistingScopeObserver(..))) goto L_e1;
        b.a();
        e.a(..).clear();
        a.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to clear breadcrumbs from file queue", e.a(..));
      L_b6:
        f.a("user.json");
        f.a("level.json");
        f.a("request.json");
        f.a("fingerprint.json");
        f.a("contexts.json");
        f.a("extras.json");
        f.a(Double.toString(..));
        f.a("trace.json");
        f.a("transaction.json");
      L_e1:
        return;
        v5.getCacheDirPathWithoutDsn();
        if (if-eqz(v5.getCacheDirPathWithoutDsn(..))) goto L_19a;
        new File(v5.getCacheDirPathWithoutDsn(..), "app_start_profiling_config");
        a.m(new File(..));
        v5.isEnableAppStartProfiling();
        if (if-nez(v5.isEnableAppStartProfiling(..))) goto L_103;
        v5.isStartProfilerOnAppStart();
        if (if-nez(v5.isStartProfilerOnAppStart(..))) goto L_103;
      L_103:
        v5.isStartProfilerOnAppStart();
        if (if-nez(v5.isStartProfilerOnAppStart(..))) goto L_11f;
        v5.isTracingEnabled();
        if (if-nez(v5.isTracingEnabled(..))) goto L_11f;
        v5.getLogger();
        r0.f(SentryLevel.INFO, "Tracing is disabled and app start profiling will not start.", 0);
      L_11f:
        SentryLevel.INFO.createNewFile();
        if (if-eqz(File.createNewFile(..))) goto L_19a;
        v5.isEnableAppStartProfiling();
        if (if-eqz(v5.isEnableAppStartProfiling(..))) goto L_14e;
        new o6("app.launch", "profile");
        h.a();
        h.a(..).c();
        Double.valueOf(Random.c(..), "Failed to clear breadcrumbs from file queue");
        new j3(new o6(..), Double.valueOf(..));
        v5.getInternalTracesSampler();
        m6.a(new j3(..));
      L_14e:
        new n6(Boolean.FALSE, 0);
      L_156:
        new z3(v5.findPersistingScopeObserver(..), new n6(..));
        new FileOutputStream(SentryLevel.INFO);
        new OutputStreamWriter(new FileOutputStream(..), y3.e);
        new BufferedWriter(new OutputStreamWriter(..));
        v5.getSerializer();
        d1.a(new BufferedWriter(..), new z3(..));
        new BufferedWriter(..).close();
        new FileOutputStream(..).close();
        new BufferedWriter(..).close();
        new z3(..).addSuppressed(new BufferedWriter(..));
      L_185:
        throw new z3(..);
      L_186:
        new FileOutputStream(..).close();
        new BufferedWriter(..).addSuppressed(new FileOutputStream(..));
      L_18e:
        throw new BufferedWriter(..);
      L_18f:
        v5.getLogger();
        r0.d(SentryLevel.ERROR, "Unable to create app start profiling config file. ", new FileOutputStream(..));
      L_19a:
        return;
        v5.loadLazyFields();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_201 (orig: v4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_201
package io.sentry;

public final class AppClass_201 /* orig: v4 */ extends g4 {
    public Instant d;

    public final long e() {
        d.getEpochSecond();
        d.getNano();
        return Instant.getEpochSecond(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_202 (orig: v5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_202
package io.sentry;

public class AppClass_202 /* orig: v5 */ {
    static final SentryLevel DEFAULT_DIAGNOSTIC_LEVEL = null;
    private static final String DEFAULT_ENVIRONMENT = "production";
    public static final String DEFAULT_PROPAGATION_TARGETS = ".*";
    public static final long MAX_EVENT_SIZE_BYTES = 1048576L;
    private boolean attachServerName;
    private boolean attachStacktrace;
    private boolean attachThreads;
    private b backpressureMonitor;
    private h5 beforeBreadcrumb;
    private i5 beforeEnvelopeCallback;
    private j5 beforeSend;
    private j5 beforeSendFeedback;
    private k5 beforeSendReplay;
    private l5 beforeSendTransaction;
    private final Set bundleIds;
    private String cacheDirPath;
    private boolean captureOpenTelemetryEvents;
    e clientReportRecorder;
    private l compositePerformanceCollector;
    private m0 connectionStatusProvider;
    private int connectionTimeoutMillis;
    private final List contextTags;
    private n0 continuousProfiler;
    private m5 cron;
    private final e dateProvider;
    private long deadlineTimeout;
    private boolean debug;
    private a debugMetaLoader;
    private ScopeType defaultScopeType;
    private final List defaultTracePropagationTargets;
    private SentryLevel diagnosticLevel;
    private String dist;
    private String distinctId;
    private n5 distribution;
    private o0 distributionController;
    private String dsn;
    private String dsnHash;
    private boolean enableAppStartProfiling;
    private boolean enableAutoSessionTracking;
    private boolean enableBackpressureHandling;
    private boolean enableDeduplication;
    private boolean enableEventSizeLimiting;
    private boolean enableExternalConfiguration;
    private boolean enablePrettySerializationOutput;
    private boolean enableScopePersistence;
    private boolean enableScreenTracking;
    private boolean enableShutdownHook;
    private boolean enableSpotlight;
    private boolean enableTimeToFullDisplayTracing;
    private boolean enableUncaughtExceptionHandler;
    private boolean enableUserInteractionBreadcrumbs;
    private boolean enableUserInteractionTracing;
    private boolean enabled;
    private d envelopeDiskCache;
    private final e envelopeReader;
    private String environment;
    private final List eventProcessors;
    private b1 executorService;
    private final b0 experimental;
    private r0 fatalLogger;
    private u4 feedbackOptions;
    private long flushTimeoutMillis;
    private boolean forceInit;
    private e0 fullyDisplayedReporter;
    private final List gestureTargetLocators;
    private Boolean globalHubMode;
    private Long idleTimeout;
    private List ignoredCheckIns;
    private List ignoredErrors;
    private final Set ignoredExceptionsForType;
    private List ignoredSpanOrigins;
    private List ignoredTransactions;
    private final List inAppExcludes;
    private final List inAppIncludes;
    private InitPriority initPriority;
    private Instrumenter instrumenter;
    private final List integrations;
    private m6 internalTracesSampler;
    protected final AutoClosableReentrantLock lock;
    private r0 logger;
    private o5 logs;
    private long maxAttachmentSize;
    private int maxBreadcrumbs;
    private int maxCacheItems;
    private int maxDepth;
    private int maxFeatureFlags;
    private int maxQueueSize;
    private SentryOptions$RequestSize maxRequestBodySize;
    private int maxSpans;
    private long maxTraceFileSize;
    private p5 metrics;
    private a modulesLoader;
    private final List observers;
    private q5 onDiscard;
    private r5 onOversizedEvent;
    private SentryOpenTelemetryMode openTelemetryMode;
    private final List optionsObservers;
    private final e parsedDsn;
    private final List performanceCollectors;
    private boolean printUncaughtStackTrace;
    private ProfileLifecycle profileLifecycle;
    private Double profileSessionSampleRate;
    private v0 profilerConverter;
    private Double profilesSampleRate;
    private s5 profilesSampler;
    private String profilingTracesDirPath;
    private int profilingTracesHz;
    private String proguardUuid;
    private boolean propagateTraceparent;
    private t5 proxy;
    private int readTimeoutMillis;
    private String release;
    private g3 replayController;
    private b runtimeManager;
    private Double sampleRate;
    private s sdkVersion;
    private boolean sendClientReports;
    private boolean sendDefaultPii;
    private boolean sendModules;
    private String sentryClientName;
    private final e serializer;
    private String serverName;
    private long sessionFlushTimeoutMillis;
    private x5 sessionReplay;
    private long sessionTrackingIntervalMillis;
    private long shutdownTimeoutMillis;
    private e1 socketTagger;
    private g1 spanFactory;
    private String spotlightConnectionUrl;
    private SSLSocketFactory sslSocketFactory;
    private boolean startProfilerOnAppStart;
    private final Map tags;
    private a threadChecker;
    private boolean traceOptionsRequests;
    private List tracePropagationTargets;
    private boolean traceSampling;
    private Double tracesSampleRate;
    private u5 tracesSampler;
    private i1 transactionProfiler;
    private j1 transportFactory;
    private h transportGate;
    private k1 versionDetector;
    private final List viewHierarchyExporters;

    static <clinit>() {
        DEFAULT_DIAGNOSTIC_LEVEL = SentryLevel.DEBUG;
        return;
    }

    public v5(boolean p0) {
        new Object();
        new CopyOnWriteArrayList();
        eventProcessors = new CopyOnWriteArrayList(..);
        new CopyOnWriteArraySet();
        ignoredExceptionsForType = new CopyOnWriteArraySet(..);
        ignoredErrors = 0;
        new CopyOnWriteArrayList();
        integrations = new CopyOnWriteArrayList(..);
        new CopyOnWriteArraySet();
        bundleIds = new CopyOnWriteArraySet(..);
        new g5(0);
        e = new Object(..);
        VarHandle.storeStoreFence();
        new e(new g5(..));
        parsedDsn = new e(..);
        shutdownTimeoutMillis = 2000L;
        flushTimeoutMillis = 15000L;
        sessionFlushTimeoutMillis = 15000L;
        logger = i2.d;
        fatalLogger = i2.d;
        diagnosticLevel = v5.DEFAULT_DIAGNOSTIC_LEVEL;
        new g5(1);
        e = new Object(..);
        VarHandle.storeStoreFence();
        new e(new g5(..));
        serializer = new e(..);
        new g5(2);
        e = new Object(..);
        VarHandle.storeStoreFence();
        new e(new g5(..));
        envelopeReader = new e(..);
        maxDepth = 100;
        maxCacheItems = 30;
        maxQueueSize = 30;
        maxBreadcrumbs = 100;
        maxFeatureFlags = 100;
        new CopyOnWriteArrayList();
        inAppExcludes = new CopyOnWriteArrayList(..);
        new CopyOnWriteArrayList();
        inAppIncludes = new CopyOnWriteArrayList(..);
        transportFactory = u2.d;
        transportGate = k.a;
        attachStacktrace = 1;
        enableAutoSessionTracking = 1;
        sessionTrackingIntervalMillis = 30000L;
        attachServerName = 1;
        enableUncaughtExceptionHandler = 1;
        printUncaughtStackTrace = 0;
        executorService = f2.i;
        connectionTimeoutMillis = 30000;
        readTimeoutMillis = 30000;
        envelopeDiskCache = i.d;
        sendDefaultPii = 0;
        new CopyOnWriteArrayList();
        observers = new CopyOnWriteArrayList(..);
        new CopyOnWriteArrayList();
        optionsObservers = new CopyOnWriteArrayList(..);
        new ConcurrentHashMap();
        tags = new ConcurrentHashMap(..);
        maxAttachmentSize = 20971520L;
        enableDeduplication = 1;
        enableEventSizeLimiting = 0;
        maxSpans = 1000;
        enableShutdownHook = 1;
        maxRequestBodySize = SentryOptions$RequestSize.NONE;
        traceSampling = 1;
        maxTraceFileSize = 5242880L;
        transactionProfiler = f2.v;
        continuousProfiler = e2.d;
        profilerConverter = j2.a;
        tracePropagationTargets = 0;
        Collections.singletonList(".*");
        defaultTracePropagationTargets = Collections.singletonList(..);
        propagateTraceparent = 0;
        Long.valueOf(3000L, v9);
        idleTimeout = Long.valueOf(..);
        new CopyOnWriteArrayList();
        contextTags = new CopyOnWriteArrayList(..);
        sendClientReports = 1;
        new c(new Object(..));
        clientReportRecorder = new c(..);
        modulesLoader = e.a;
        debugMetaLoader = b.d;
        enableUserInteractionTracing = 0;
        enableUserInteractionBreadcrumbs = 1;
        instrumenter = Instrumenter.SENTRY;
        new ArrayList();
        gestureTargetLocators = new ArrayList(..);
        new ArrayList();
        viewHierarchyExporters = new ArrayList(..);
        threadChecker = b.a;
        traceOptionsRequests = 1;
        new l(6);
        new e(new l(..));
        dateProvider = new e(..);
        new ArrayList();
        performanceCollectors = new ArrayList(..);
        compositePerformanceCollector = c2.a;
        enableTimeToFullDisplayTracing = 0;
        fullyDisplayedReporter = e0.b;
        new Object();
        connectionStatusProvider = new Object(..);
        enabled = 1;
        enablePrettySerializationOutput = 1;
        sendModules = 1;
        enableSpotlight = 0;
        enableScopePersistence = 1;
        ignoredCheckIns = 0;
        ignoredSpanOrigins = 0;
        ignoredTransactions = 0;
        backpressureMonitor = c.d;
        enableBackpressureHandling = 1;
        enableAppStartProfiling = 0;
        spanFactory = s2.b;
        profilingTracesHz = 101;
        cron = 0;
        replayController = f2.e;
        distributionController = f2.d;
        enableScreenTracking = 1;
        defaultScopeType = ScopeType.ISOLATION;
        initPriority = InitPriority.MEDIUM;
        forceInit = 0;
        globalHubMode = 0;
        new ReentrantLock();
        lock = new ReentrantLock(..);
        openTelemetryMode = SentryOpenTelemetryMode.AUTO;
        captureOpenTelemetryEvents = 0;
        versionDetector = v2.a;
        profileLifecycle = ProfileLifecycle.MANUAL;
        startProfilerOnAppStart = 0;
        deadlineTimeout = 30000L;
        new Object();
        a = 0;
        new Object();
        c = new Object(..);
        logs = new Object(..);
        new Object();
        a = 1;
        new Object();
        b = new Object(..);
        metrics = new Object(..);
        socketTagger = q2.d;
        new Object();
        runtimeManager = new Object(..);
        new n5();
        distribution = new n5(..);
        new s("sentry.java", "8.30.0");
        e = "8.30.0";
        new Object();
        experimental = new Object(..);
        new Object();
        new CopyOnWriteArraySet();
        c = new CopyOnWriteArraySet(..);
        new CopyOnWriteArraySet();
        d = new CopyOnWriteArraySet(..);
        e = SentryReplayOptions$SentryReplayQuality.MEDIUM;
        f = 1;
        g = 30000L;
        h = 5000L;
        i = 3600000L;
        j = 1;
        l = 0;
        m = ScreenshotStrategyType.PIXEL_COPY;
        n = Collections.EMPTY_LIST;
        o = Collections.EMPTY_LIST;
        p = 1;
        q = x5.s;
        r = x5.s;
        if (if-nez(p0)) goto L_252;
        new CopyOnWriteArraySet(..).add("android.widget.TextView");
        new CopyOnWriteArraySet(..).remove("android.widget.TextView");
        new CopyOnWriteArraySet(..).add("android.widget.ImageView");
        new CopyOnWriteArraySet(..).remove("android.widget.ImageView");
        new CopyOnWriteArraySet(..).add("android.webkit.WebView");
        new CopyOnWriteArraySet(..).add("android.widget.VideoView");
        new CopyOnWriteArraySet(..).add("androidx.media3.ui.PlayerView");
        new CopyOnWriteArraySet(..).add("com.google.android.exoplayer2.ui.PlayerView");
        new CopyOnWriteArraySet(..).add("com.google.android.exoplayer2.ui.StyledPlayerView");
        k = new s(..);
      L_252:
        sessionReplay = new Object(..);
        new Object();
        a = 0;
        b = 1;
        c = 0;
        d = 1;
        e = 1;
        f = 1;
        feedbackOptions = new Object(..);
        if (if-nez(p0)) goto L_34c;
        if (if-nez(g.a)) goto L_28c;
        i.f(i2.d, "io.sentry.opentelemetry.OtelSpanFactory");
        if (if-eqz(i.f(..))) goto L_28c;
        i.k(i2.d, "io.sentry.opentelemetry.OtelSpanFactory");
        if (if-eqz(i.k(..))) goto L_28c;
        i.k(..).getDeclaredConstructor(0);
        Class.getDeclaredConstructor(..).newInstance(0);
        if (if-eqz(Constructor.newInstance(..))) goto L_28c;
        if (if-eqz(i.f(..))) goto L_28c;
      L_28c:
        new s2(1);
      L_291:
        new Object(..).setSpanFactory(new s2(..));
        new t4(new Object(..));
        executorService = new t4(..);
        new t4(..).g();
        new Object();
        v = 0;
        w = f2.w;
        VarHandle.storeStoreFence();
        integrations.add(new Object(..));
        Runtime.getRuntime();
        new Object();
        a.P(Runtime.getRuntime(..), "Runtime is required");
        d = Runtime.getRuntime(..);
        VarHandle.storeStoreFence();
        integrations.add(new Object(..));
        new Object();
        e = i2.d;
        i = f2.i;
        integrations.add(new Object(..));
        new Object();
        v = 0;
        d = new Object(..);
        new s(new Object(..));
        new r4(new s(..));
        i = new r4(..);
        new Object();
        a = new s(..);
        VarHandle.storeStoreFence();
        e = new Object(..);
        VarHandle.storeStoreFence();
        eventProcessors.add(new Object(..));
        new m(1);
        new WeakHashMap();
        Collections.synchronizedMap(new WeakHashMap(..));
        e = Collections.synchronizedMap(..);
        i = new Object(..);
        VarHandle.storeStoreFence();
        eventProcessors.add(new m(..));
        if (if-nez(g.a)) goto L_33b;
        System.getProperty("java.version");
        System.getProperty("java.vendor");
        new Object();
        d = System.getProperty(..);
        e = System.getProperty(..);
        VarHandle.storeStoreFence();
        eventProcessors.add(new Object(..));
      L_33b:
        new Object(..).setSentryClientName("sentry.java/8.30.0");
        new Object(..).setSdkVersion(new s(..));
        x4.d();
        x4.d(..).b("maven:io.sentry:sentry", "8.30.0");
      L_34c:
        return;
    }

    public static x a(v5 p0) {
        new Object();
        a.P(dsn, "The DSN is required.");
        new URI(dsn);
        new URI(..).normalize();
        URI.normalize(..).getScheme();
        "http".equalsIgnoreCase(URI.getScheme(..));
        if (if-nez(String.equalsIgnoreCase(..))) goto L_40;
        "https".equalsIgnoreCase(URI.getScheme(..));
        if (if-eqz(String.equalsIgnoreCase(..))) goto L_2e;
      L_2e:
        new StringBuilder("Invalid DSN scheme: ");
        new StringBuilder(..).append(URI.getScheme(..));
        new StringBuilder(..).toString();
        new IllegalArgumentException(StringBuilder.toString(..));
        throw new IllegalArgumentException(..);
      L_40:
        new IllegalArgumentException(..).getUserInfo();
        if (if-eqz(URI.getUserInfo(..))) goto L_d4;
        URI.getUserInfo(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_d4;
        URI.getUserInfo(..).split(":", -1);
        b = -1;
        if (if-eqz(-1)) goto L_ce;
        -1.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_ce;
        if (if-le("Invalid DSN: No public key provided.", 1)) goto L_69;
      L_69:
      L_6a:
        a = 0;
        new IllegalArgumentException(..).getPath();
        URI.getPath(..).endsWith("/");
        if (if-eqz(String.endsWith(..))) goto L_7f;
        URI.getPath(..).length();
        URI.getPath(..).substring(0, String.length(..));
      L_7f:
        String.substring(..).lastIndexOf("/");
        String.substring(..).substring(0, String.lastIndexOf(..));
        String.substring(..).endsWith("/");
        if (if-nez(String.endsWith(..))) goto L_92;
        String.substring(..).concat("/");
      L_92:
        String.substring(..).substring(String.lastIndexOf(..));
        String.substring(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_c6;
        new IllegalArgumentException(..).getHost();
        new IllegalArgumentException(..).getPort();
        new StringBuilder();
        new StringBuilder(..).append(String.concat(..));
        new StringBuilder(..).append("api/");
        new StringBuilder(..).append(String.substring(..));
        new StringBuilder(..).toString();
        new URI(URI.getScheme(..), 0, URI.getHost(..), URI.getPort(..), StringBuilder.toString(..), 0, 0);
        c = new URI(..);
        VarHandle.storeStoreFence();
        return StringBuilder.toString(..);
      L_c6:
        new IllegalArgumentException("Invalid DSN: A Project Id is required.");
        throw new IllegalArgumentException(..);
      L_ce:
        new IllegalArgumentException(new URI(..));
        throw new IllegalArgumentException(..);
      L_d4:
        new IllegalArgumentException(new URI(..));
        throw new IllegalArgumentException(..);
        new IllegalArgumentException("Invalid DSN: A Project Id is required.");
        throw new IllegalArgumentException(..);
    }

    public static y b(v5 p0) {
        serializer.a();
        new Object();
        a = e.a(..);
        VarHandle.storeStoreFence();
        return new Object(..);
    }

    public static v5 empty() {
        new v5(1);
        return new v5(..);
    }

    public void addBundleId(String p0) {
        if (if-eqz(p0)) goto L_11;
        p0.trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_11;
        bundleIds.add(String.trim(..));
      L_11:
        return;
    }

    public void addContextTag(String p0) {
        contextTags.add(p0);
        return;
    }

    public void addEventProcessor(a0 p0) {
        eventProcessors.add(p0);
        return;
    }

    public void addIgnoredCheckIn(String p0) {
        if (if-nez(ignoredCheckIns)) goto L_b;
        new ArrayList();
        ignoredCheckIns = new ArrayList(..);
      L_b:
        new d0(p0);
        ignoredCheckIns.add(new d0(..));
        return;
    }

    public void addIgnoredError(String p0) {
        if (if-nez(ignoredErrors)) goto L_b;
        new ArrayList();
        ignoredErrors = new ArrayList(..);
      L_b:
        new d0(p0);
        ignoredErrors.add(new d0(..));
        return;
    }

    public void addIgnoredExceptionForType(Class p0) {
        ignoredExceptionsForType.add(p0);
        return;
    }

    public void addIgnoredSpanOrigin(String p0) {
        if (if-nez(ignoredSpanOrigins)) goto L_b;
        new ArrayList();
        ignoredSpanOrigins = new ArrayList(..);
      L_b:
        new d0(p0);
        ignoredSpanOrigins.add(new d0(..));
        return;
    }

    public void addIgnoredTransaction(String p0) {
        if (if-nez(ignoredTransactions)) goto L_b;
        new ArrayList();
        ignoredTransactions = new ArrayList(..);
      L_b:
        new d0(p0);
        ignoredTransactions.add(new d0(..));
        return;
    }

    public void addInAppExclude(String p0) {
        inAppExcludes.add(p0);
        return;
    }

    public void addInAppInclude(String p0) {
        inAppIncludes.add(p0);
        return;
    }

    public void addIntegration(l1 p0) {
        integrations.add(p0);
        return;
    }

    public void addOptionsObserver(s0 p0) {
        optionsObservers.add(p0);
        return;
    }

    public void addPerformanceCollector(t0 p0) {
        performanceCollectors.add(p0);
        return;
    }

    public void addScopeObserver(x0 p0) {
        observers.add(p0);
        return;
    }

    public boolean containsIgnoredExceptionForType(Throwable p0) {
        p0.getClass();
        ignoredExceptionsForType.contains(Object.getClass(..));
        return Set.contains(..);
    }

    public f findPersistingScopeObserver() {
        observers.iterator();
      L_6:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_19;
        List.iterator(..).next();
        if (if-eqz(v1)) goto L_6;
        return Iterator.next(..);
      L_19:
        return 0;
    }

    public b getBackpressureMonitor() {
        return backpressureMonitor;
    }

    public h5 getBeforeBreadcrumb() {
        return beforeBreadcrumb;
    }

    public i5 getBeforeEnvelopeCallback() {
        return beforeEnvelopeCallback;
    }

    public j5 getBeforeSend() {
        return beforeSend;
    }

    public j5 getBeforeSendFeedback() {
        return beforeSendFeedback;
    }

    public k5 getBeforeSendReplay() {
        return 0;
    }

    public l5 getBeforeSendTransaction() {
        return 0;
    }

    public Set getBundleIds() {
        return bundleIds;
    }

    public String getCacheDirPath() {
        if (if-eqz(cacheDirPath)) goto L_20;
        cacheDirPath.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_b;
      L_b:
        if (if-eqz(dsnHash)) goto L_1d;
        new File(cacheDirPath, dsnHash);
        new File(..).getAbsolutePath();
        return File.getAbsolutePath(..);
      L_1d:
        return cacheDirPath;
      L_20:
        return 0;
    }

    public String getCacheDirPathWithoutDsn() {
        if (if-eqz(cacheDirPath)) goto L_e;
        cacheDirPath.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_b;
      L_b:
        return cacheDirPath;
      L_e:
        return 0;
    }

    public e getClientReportRecorder() {
        return clientReportRecorder;
    }

    public l getCompositePerformanceCollector() {
        return compositePerformanceCollector;
    }

    public m0 getConnectionStatusProvider() {
        return connectionStatusProvider;
    }

    public int getConnectionTimeoutMillis() {
        return connectionTimeoutMillis;
    }

    public List getContextTags() {
        return contextTags;
    }

    public n0 getContinuousProfiler() {
        return continuousProfiler;
    }

    public m5 getCron() {
        return cron;
    }

    public h4 getDateProvider() {
        dateProvider.a();
        return e.a(..);
    }

    public long getDeadlineTimeout() {
        return deadlineTimeout;
    }

    public a getDebugMetaLoader() {
        return debugMetaLoader;
    }

    public ScopeType getDefaultScopeType() {
        return defaultScopeType;
    }

    public SentryLevel getDiagnosticLevel() {
        return diagnosticLevel;
    }

    public String getDist() {
        return dist;
    }

    public String getDistinctId() {
        return distinctId;
    }

    public n5 getDistribution() {
        return distribution;
    }

    public o0 getDistributionController() {
        return distributionController;
    }

    public String getDsn() {
        return dsn;
    }

    public d getEnvelopeDiskCache() {
        return envelopeDiskCache;
    }

    public p0 getEnvelopeReader() {
        envelopeReader.a();
        return e.a(..);
    }

    public String getEnvironment() {
        if (if-eqz(environment)) goto L_5;
        return environment;
      L_5:
        return "production";
    }

    public List getEventProcessors() {
        return eventProcessors;
    }

    public b1 getExecutorService() {
        return executorService;
    }

    public b0 getExperimental() {
        return experimental;
    }

    public r0 getFatalLogger() {
        return fatalLogger;
    }

    public u4 getFeedbackOptions() {
        return feedbackOptions;
    }

    public long getFlushTimeoutMillis() {
        return flushTimeoutMillis;
    }

    public e0 getFullyDisplayedReporter() {
        return fullyDisplayedReporter;
    }

    public List getGestureTargetLocators() {
        return gestureTargetLocators;
    }

    public Long getIdleTimeout() {
        return idleTimeout;
    }

    public List getIgnoredCheckIns() {
        return ignoredCheckIns;
    }

    public List getIgnoredErrors() {
        return ignoredErrors;
    }

    public Set getIgnoredExceptionsForType() {
        return ignoredExceptionsForType;
    }

    public List getIgnoredSpanOrigins() {
        return ignoredSpanOrigins;
    }

    public List getIgnoredTransactions() {
        return ignoredTransactions;
    }

    public List getInAppExcludes() {
        return inAppExcludes;
    }

    public List getInAppIncludes() {
        return inAppIncludes;
    }

    public InitPriority getInitPriority() {
        return initPriority;
    }

    public Instrumenter getInstrumenter() {
        return instrumenter;
    }

    public List getIntegrations() {
        return integrations;
    }

    public m6 getInternalTracesSampler() {
        if (if-nez(internalTracesSampler)) goto L_25;
        lock.a();
        if (if-nez(internalTracesSampler)) goto L_18;
        new m6(this);
        internalTracesSampler = new m6(..);
      L_18:
        AutoClosableReentrantLock.a(..).close();
      L_1c:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_24:
        throw this;
      L_25:
        return internalTracesSampler;
    }

    public r0 getLogger() {
        return logger;
    }

    public o5 getLogs() {
        return logs;
    }

    public long getMaxAttachmentSize() {
        return maxAttachmentSize;
    }

    public int getMaxBreadcrumbs() {
        return maxBreadcrumbs;
    }

    public int getMaxCacheItems() {
        return maxCacheItems;
    }

    public int getMaxDepth() {
        return maxDepth;
    }

    public int getMaxFeatureFlags() {
        return maxFeatureFlags;
    }

    public int getMaxQueueSize() {
        return maxQueueSize;
    }

    public SentryOptions$RequestSize getMaxRequestBodySize() {
        return maxRequestBodySize;
    }

    public int getMaxSpans() {
        return maxSpans;
    }

    public long getMaxTraceFileSize() {
        return maxTraceFileSize;
    }

    public p5 getMetrics() {
        return metrics;
    }

    public a getModulesLoader() {
        return modulesLoader;
    }

    public q5 getOnDiscard() {
        return 0;
    }

    public r5 getOnOversizedEvent() {
        return 0;
    }

    public SentryOpenTelemetryMode getOpenTelemetryMode() {
        return openTelemetryMode;
    }

    public List getOptionsObservers() {
        return optionsObservers;
    }

    public String getOutboxPath() {
        v5.getCacheDirPath();
        if (if-nez(v5.getCacheDirPath(..))) goto L_8;
        return 0;
      L_8:
        new File(0, "outbox");
        new File(..).getAbsolutePath();
        return File.getAbsolutePath(..);
    }

    public List getPerformanceCollectors() {
        return performanceCollectors;
    }

    public ProfileLifecycle getProfileLifecycle() {
        return profileLifecycle;
    }

    public Double getProfileSessionSampleRate() {
        return profileSessionSampleRate;
    }

    public v0 getProfilerConverter() {
        return profilerConverter;
    }

    public Double getProfilesSampleRate() {
        return profilesSampleRate;
    }

    public s5 getProfilesSampler() {
        return 0;
    }

    public String getProfilingTracesDirPath() {
        if (if-eqz(profilingTracesDirPath)) goto L_1f;
        profilingTracesDirPath.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_1f;
        if (if-eqz(dsnHash)) goto L_1c;
        new File(profilingTracesDirPath, dsnHash);
        new File(..).getAbsolutePath();
        return File.getAbsolutePath(..);
      L_1c:
        return profilingTracesDirPath;
      L_1f:
        profilingTracesDirPath.getCacheDirPath();
        if (if-nez(v5.getCacheDirPath(..))) goto L_27;
        return 0;
      L_27:
        new File(0, "profiling_traces");
        new File(..).getAbsolutePath();
        return File.getAbsolutePath(..);
    }

    public int getProfilingTracesHz() {
        return profilingTracesHz;
    }

    public String getProguardUuid() {
        return proguardUuid;
    }

    public t5 getProxy() {
        return proxy;
    }

    public int getReadTimeoutMillis() {
        return readTimeoutMillis;
    }

    public String getRelease() {
        return release;
    }

    public g3 getReplayController() {
        return replayController;
    }

    public b getRuntimeManager() {
        return runtimeManager;
    }

    public Double getSampleRate() {
        return sampleRate;
    }

    public List getScopeObservers() {
        return observers;
    }

    public s getSdkVersion() {
        return sdkVersion;
    }

    public String getSentryClientName() {
        return sentryClientName;
    }

    public d1 getSerializer() {
        serializer.a();
        return e.a(..);
    }

    public String getServerName() {
        return serverName;
    }

    public long getSessionFlushTimeoutMillis() {
        return sessionFlushTimeoutMillis;
    }

    public x5 getSessionReplay() {
        return sessionReplay;
    }

    public long getSessionTrackingIntervalMillis() {
        return sessionTrackingIntervalMillis;
    }

    public long getShutdownTimeoutMillis() {
        return shutdownTimeoutMillis;
    }

    public e1 getSocketTagger() {
        return socketTagger;
    }

    public g1 getSpanFactory() {
        return spanFactory;
    }

    public String getSpotlightConnectionUrl() {
        return spotlightConnectionUrl;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return sslSocketFactory;
    }

    public Map getTags() {
        return tags;
    }

    public a getThreadChecker() {
        return threadChecker;
    }

    public List getTracePropagationTargets() {
        if (if-nez(tracePropagationTargets)) goto L_7;
        return defaultTracePropagationTargets;
      L_7:
        return tracePropagationTargets;
    }

    public Double getTracesSampleRate() {
        return tracesSampleRate;
    }

    public u5 getTracesSampler() {
        return tracesSampler;
    }

    public i1 getTransactionProfiler() {
        return transactionProfiler;
    }

    public j1 getTransportFactory() {
        return transportFactory;
    }

    public h getTransportGate() {
        return transportGate;
    }

    public k1 getVersionDetector() {
        return versionDetector;
    }

    public final List getViewHierarchyExporters() {
        return viewHierarchyExporters;
    }

    public boolean isAttachServerName() {
        return attachServerName;
    }

    public boolean isAttachStacktrace() {
        return attachStacktrace;
    }

    public boolean isAttachThreads() {
        return attachThreads;
    }

    public boolean isCaptureOpenTelemetryEvents() {
        return captureOpenTelemetryEvents;
    }

    public boolean isContinuousProfilingEnabled() {
        if (if-nez(profilesSampleRate)) goto L_14;
        if (if-eqz(profileSessionSampleRate)) goto L_14;
        profileSessionSampleRate.doubleValue();
        if (if-lez(profileSessionSampleRate)) goto L_14;
        return 1;
      L_14:
        return 0;
    }

    public boolean isDebug() {
        return debug;
    }

    public boolean isEnableAppStartProfiling() {
        v5.isProfilingEnabled();
        if (if-nez(v5.isProfilingEnabled(..))) goto L_c;
        v5.isContinuousProfilingEnabled();
        if (if-eqz(v5.isContinuousProfilingEnabled(..))) goto L_12;
      L_c:
        if (if-eqz(enableAppStartProfiling)) goto L_12;
        return 1;
      L_12:
        return 0;
    }

    public boolean isEnableAutoSessionTracking() {
        return enableAutoSessionTracking;
    }

    public boolean isEnableBackpressureHandling() {
        return enableBackpressureHandling;
    }

    public boolean isEnableDeduplication() {
        return enableDeduplication;
    }

    public boolean isEnableEventSizeLimiting() {
        return enableEventSizeLimiting;
    }

    public boolean isEnableExternalConfiguration() {
        return enableExternalConfiguration;
    }

    public boolean isEnablePrettySerializationOutput() {
        return enablePrettySerializationOutput;
    }

    public boolean isEnableScopePersistence() {
        return enableScopePersistence;
    }

    public boolean isEnableScreenTracking() {
        return enableScreenTracking;
    }

    public boolean isEnableShutdownHook() {
        return enableShutdownHook;
    }

    public boolean isEnableSpotlight() {
        return enableSpotlight;
    }

    public boolean isEnableTimeToFullDisplayTracing() {
        return enableTimeToFullDisplayTracing;
    }

    public boolean isEnableUncaughtExceptionHandler() {
        return enableUncaughtExceptionHandler;
    }

    public boolean isEnableUserInteractionBreadcrumbs() {
        return enableUserInteractionBreadcrumbs;
    }

    public boolean isEnableUserInteractionTracing() {
        return enableUserInteractionTracing;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public boolean isForceInit() {
        return forceInit;
    }

    public Boolean isGlobalHubMode() {
        return globalHubMode;
    }

    public boolean isPrintUncaughtStackTrace() {
        return printUncaughtStackTrace;
    }

    public boolean isProfilingEnabled() {
        if (if-eqz(profilesSampleRate)) goto L_11;
        profilesSampleRate.doubleValue();
        if (if-gtz(profilesSampleRate)) goto L_f;
      L_f:
        return 1;
      L_11:
        return 0;
    }

    public boolean isPropagateTraceparent() {
        return propagateTraceparent;
    }

    public boolean isSendClientReports() {
        return sendClientReports;
    }

    public boolean isSendDefaultPii() {
        return sendDefaultPii;
    }

    public boolean isSendModules() {
        return sendModules;
    }

    public boolean isStartProfilerOnAppStart() {
        return startProfilerOnAppStart;
    }

    public boolean isTraceOptionsRequests() {
        return traceOptionsRequests;
    }

    public boolean isTraceSampling() {
        return traceSampling;
    }

    public boolean isTracingEnabled() {
        v5.getTracesSampleRate();
        if (if-nez(v5.getTracesSampleRate(..))) goto L_f;
        v5.getTracesSampler();
        if (if-eqz(v5.getTracesSampler(..))) goto L_d;
      L_d:
        return 0;
      L_f:
        return 1;
    }

    public void loadLazyFields() {
        v5.getSerializer();
        v5.retrieveParsedDsn();
        v5.getEnvelopeReader();
        v5.getDateProvider();
        return;
    }

    public void merge(c0 p0) {
        if (if-eqz(a)) goto L_7;
        v5.setDsn(a);
      L_7:
        if (if-eqz(b)) goto L_e;
        v5.setEnvironment(b);
      L_e:
        if (if-eqz(c)) goto L_15;
        v5.setRelease(c);
      L_15:
        if (if-eqz(d)) goto L_1c;
        v5.setDist(d);
      L_1c:
        if (if-eqz(e)) goto L_23;
        v5.setServerName(e);
      L_23:
        if (if-eqz(m)) goto L_2a;
        v5.setProxy(m);
      L_2a:
        if (if-eqz(f)) goto L_35;
        f.booleanValue();
        v5.setEnableUncaughtExceptionHandler(Boolean.booleanValue(..));
      L_35:
        if (if-eqz(v)) goto L_40;
        Boolean.booleanValue();
        v5.setPrintUncaughtStackTrace(Boolean.booleanValue(..));
      L_40:
        if (if-eqz(i)) goto L_47;
        v5.setTracesSampleRate(i);
      L_47:
        if (if-eqz(j)) goto L_4e;
        v5.setProfilesSampleRate(j);
      L_4e:
        if (if-eqz(g)) goto L_59;
        g.booleanValue();
        v5.setDebug(Boolean.booleanValue(..));
      L_59:
        if (if-eqz(h)) goto L_64;
        h.booleanValue();
        v5.setEnableDeduplication(Boolean.booleanValue(..));
      L_64:
        if (if-eqz(w)) goto L_6f;
        w.booleanValue();
        v5.setSendClientReports(Boolean.booleanValue(..));
      L_6f:
        if (if-eqz(K)) goto L_7a;
        K.booleanValue();
        v5.setForceInit(Boolean.booleanValue(..));
      L_7a:
        new HashMap(l);
        new HashMap(..).entrySet();
        HashMap.entrySet(..).iterator();
      L_89:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a7;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        tags.put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_a7:
        new ArrayList(o);
        new ArrayList(..).iterator();
      L_b2:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c2;
        ArrayList.iterator(..).next();
        v5.addInAppInclude(Iterator.next(..));
      L_c2:
        new ArrayList(n);
        new ArrayList(..).iterator();
      L_cd:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_dd;
        ArrayList.iterator(..).next();
        v5.addInAppExclude(Iterator.next(..));
      L_dd:
        new HashSet(t);
        new HashSet(..).iterator();
      L_e8:
        HashSet.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_f8;
        HashSet.iterator(..).next();
        v5.addIgnoredExceptionForType(Iterator.next(..));
      L_f8:
        if (if-eqz(p)) goto L_106;
        new ArrayList(p);
        v5.setTracePropagationTargets(new ArrayList(..));
      L_106:
        new ArrayList(q);
        new ArrayList(..).iterator();
      L_111:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_121;
        ArrayList.iterator(..).next();
        v5.addContextTag(Iterator.next(..));
      L_121:
        if (if-eqz(r)) goto L_128;
        v5.setProguardUuid(r);
      L_128:
        if (if-eqz(s)) goto L_12f;
        v5.setIdleTimeout(s);
      L_12f:
        x.iterator();
      L_135:
        CopyOnWriteArraySet.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_145;
        CopyOnWriteArraySet.iterator(..).next();
        v5.addBundleId(Iterator.next(..));
      L_145:
        if (if-eqz(y)) goto L_150;
        y.booleanValue();
        v5.setEnabled(Boolean.booleanValue(..));
      L_150:
        if (if-eqz(z)) goto L_15b;
        z.booleanValue();
        v5.setEnablePrettySerializationOutput(Boolean.booleanValue(..));
      L_15b:
        if (if-eqz(G)) goto L_166;
        G.booleanValue();
        v5.setSendModules(Boolean.booleanValue(..));
      L_166:
        if (if-eqz(E)) goto L_174;
        new ArrayList(E);
        v5.setIgnoredCheckIns(new ArrayList(..));
      L_174:
        if (if-eqz(F)) goto L_182;
        new ArrayList(F);
        v5.setIgnoredTransactions(new ArrayList(..));
      L_182:
        if (if-eqz(u)) goto L_190;
        new ArrayList(u);
        v5.setIgnoredErrors(new ArrayList(..));
      L_190:
        if (if-eqz(I)) goto L_19b;
        I.booleanValue();
        v5.setEnableBackpressureHandling(Boolean.booleanValue(..));
      L_19b:
        if (if-eqz(k)) goto L_1a2;
        v5.setMaxRequestBodySize(k);
      L_1a2:
        if (if-eqz(H)) goto L_1ad;
        H.booleanValue();
        v5.setSendDefaultPii(Boolean.booleanValue(..));
      L_1ad:
        if (if-eqz(L)) goto L_1b8;
        L.booleanValue();
        v5.setCaptureOpenTelemetryEvents(Boolean.booleanValue(..));
      L_1b8:
        if (if-eqz(A)) goto L_1c3;
        A.booleanValue();
        v5.setEnableSpotlight(Boolean.booleanValue(..));
      L_1c3:
        if (if-eqz(D)) goto L_1ca;
        v5.setSpotlightConnectionUrl(D);
      L_1ca:
        if (if-eqz(J)) goto L_1d1;
        v5.setGlobalHubMode(J);
      L_1d1:
        if (if-eqz(P)) goto L_22f;
        v5.getCron();
        if (if-nez(v5.getCron(..))) goto L_1e1;
        v5.setCron(P);
      L_1e1:
        if (if-eqz(a)) goto L_1ef;
        v5.getCron();
        a = a;
      L_1ef:
        if (if-eqz(b)) goto L_1ff;
        v5.getCron();
        b = b;
      L_1ff:
        if (if-eqz(c)) goto L_20f;
        v5.getCron();
        c = c;
      L_20f:
        if (if-eqz(d)) goto L_21f;
        v5.getCron();
        d = d;
      L_21f:
        if (if-eqz(e)) goto L_22f;
        v5.getCron();
        e = e;
      L_22f:
        if (if-eqz(B)) goto L_23f;
        v5.getLogs();
        B.booleanValue();
        a = Boolean.booleanValue(..);
      L_23f:
        if (if-eqz(C)) goto L_24f;
        v5.getMetrics();
        C.booleanValue();
        a = Boolean.booleanValue(..);
      L_24f:
        if (if-eqz(M)) goto L_256;
        v5.setProfileSessionSampleRate(M);
      L_256:
        if (if-eqz(N)) goto L_25d;
        v5.setProfilingTracesDirPath(N);
      L_25d:
        if (if-eqz(O)) goto L_264;
        v5.setProfileLifecycle(O);
      L_264:
        return;
    }

    public x retrieveParsedDsn() {
        parsedDsn.a();
        return e.a(..);
    }

    public void setAttachServerName(boolean p0) {
        attachServerName = p0;
        return;
    }

    public void setAttachStacktrace(boolean p0) {
        attachStacktrace = p0;
        return;
    }

    public void setAttachThreads(boolean p0) {
        attachThreads = p0;
        return;
    }

    public void setBackpressureMonitor(b p0) {
        backpressureMonitor = p0;
        return;
    }

    public void setBeforeBreadcrumb(h5 p0) {
        beforeBreadcrumb = p0;
        return;
    }

    public void setBeforeEnvelopeCallback(i5 p0) {
        beforeEnvelopeCallback = p0;
        return;
    }

    public void setBeforeSend(j5 p0) {
        beforeSend = p0;
        return;
    }

    public void setBeforeSendFeedback(j5 p0) {
        beforeSendFeedback = p0;
        return;
    }

    public void setBeforeSendReplay(k5 p0) {
        return;
    }

    public void setBeforeSendTransaction(l5 p0) {
        return;
    }

    public void setCacheDirPath(String p0) {
        cacheDirPath = p0;
        return;
    }

    public void setCaptureOpenTelemetryEvents(boolean p0) {
        captureOpenTelemetryEvents = p0;
        return;
    }

    public void setCompositePerformanceCollector(l p0) {
        compositePerformanceCollector = p0;
        return;
    }

    public void setConnectionStatusProvider(m0 p0) {
        connectionStatusProvider = p0;
        return;
    }

    public void setConnectionTimeoutMillis(int p0) {
        connectionTimeoutMillis = p0;
        return;
    }

    public void setContinuousProfiler(n0 p0) {
        if (if-ne(continuousProfiler, e2.d)) goto L_a;
        if (if-eqz(p0)) goto L_a;
        continuousProfiler = p0;
      L_a:
        return;
    }

    public void setCron(m5 p0) {
        cron = p0;
        return;
    }

    public void setDateProvider(h4 p0) {
        dateProvider.b(p0);
        return;
    }

    public void setDeadlineTimeout(long p0) {
        deadlineTimeout = p0;
        return;
    }

    public void setDebug(boolean p0) {
        debug = p0;
        return;
    }

    public void setDebugMetaLoader(a p0) {
        if (if-eqz(p0)) goto L_3;
      L_3:
      L_5:
        debugMetaLoader = b.d;
        return;
    }

    public void setDefaultScopeType(ScopeType p0) {
        defaultScopeType = p0;
        return;
    }

    public void setDiagnosticLevel(SentryLevel p0) {
        if (if-eqz(p0)) goto L_3;
      L_3:
      L_5:
        diagnosticLevel = v5.DEFAULT_DIAGNOSTIC_LEVEL;
        return;
    }

    public void setDist(String p0) {
        dist = p0;
        return;
    }

    public void setDistinctId(String p0) {
        distinctId = p0;
        return;
    }

    public void setDistribution(n5 p0) {
        if (if-eqz(p0)) goto L_3;
      L_3:
        new n5();
      L_8:
        distribution = new n5(..);
        return;
    }

    public void setDistributionController(o0 p0) {
        if (if-eqz(p0)) goto L_3;
      L_3:
      L_5:
        distributionController = f2.d;
        return;
    }

    public void setDsn(String p0) {
        dsn = p0;
        c.a();
        a = 0;
        AutoClosableReentrantLock.a(..).close();
        if (if-eqz(dsn)) goto L_5c;
        dsn.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_1f;
      L_1f:
        MessageDigest.getInstance("SHA-1");
        dsn.getBytes(j.a);
        MessageDigest.getInstance(..).digest(String.getBytes(..));
        new BigInteger(1, MessageDigest.digest(..));
        new BigInteger(..).toString(16);
        new StringBuilder(BigInteger.toString(..));
        new StringBuilder(..).toString();
      L_49:
        logger.f(SentryLevel.INFO, "string: %s could not calculate its hash", v6);
      L_55:
        logger.d(SentryLevel.INFO, "SHA-1 isn't available to calculate the hash.", v6);
      L_5c:
        dsnHash = StringBuilder.toString(..);
        return;
        logger.close();
        Throwable.addSuppressed(v6);
      L_68:
        throw this;
    }

    public void setEnableAppStartProfiling(boolean p0) {
        enableAppStartProfiling = p0;
        return;
    }

    public void setEnableAutoSessionTracking(boolean p0) {
        enableAutoSessionTracking = p0;
        return;
    }

    public void setEnableBackpressureHandling(boolean p0) {
        enableBackpressureHandling = p0;
        return;
    }

    public void setEnableDeduplication(boolean p0) {
        enableDeduplication = p0;
        return;
    }

    public void setEnableEventSizeLimiting(boolean p0) {
        enableEventSizeLimiting = p0;
        return;
    }

    public void setEnableExternalConfiguration(boolean p0) {
        enableExternalConfiguration = p0;
        return;
    }

    public void setEnablePrettySerializationOutput(boolean p0) {
        enablePrettySerializationOutput = p0;
        return;
    }

    public void setEnableScopePersistence(boolean p0) {
        enableScopePersistence = p0;
        return;
    }

    public void setEnableScreenTracking(boolean p0) {
        enableScreenTracking = p0;
        return;
    }

    public void setEnableShutdownHook(boolean p0) {
        enableShutdownHook = p0;
        return;
    }

    public void setEnableSpotlight(boolean p0) {
        enableSpotlight = p0;
        return;
    }

    public void setEnableTimeToFullDisplayTracing(boolean p0) {
        enableTimeToFullDisplayTracing = p0;
        return;
    }

    public void setEnableUncaughtExceptionHandler(boolean p0) {
        enableUncaughtExceptionHandler = p0;
        return;
    }

    public void setEnableUserInteractionBreadcrumbs(boolean p0) {
        enableUserInteractionBreadcrumbs = p0;
        return;
    }

    public void setEnableUserInteractionTracing(boolean p0) {
        enableUserInteractionTracing = p0;
        return;
    }

    public void setEnabled(boolean p0) {
        enabled = p0;
        return;
    }

    public void setEnvelopeDiskCache(d p0) {
        if (if-eqz(p0)) goto L_3;
      L_3:
      L_5:
        envelopeDiskCache = i.d;
        return;
    }

    public void setEnvelopeReader(p0 p0) {
        if (if-eqz(p0)) goto L_5;
      L_5:
      L_7:
        envelopeReader.b(g2.a);
        return;
    }

    public void setEnvironment(String p0) {
        environment = p0;
        return;
    }

    public void setExecutorService(b1 p0) {
        if (if-eqz(p0)) goto L_4;
        executorService = p0;
      L_4:
        return;
    }

    public void setFatalLogger(r0 p0) {
        if (if-nez(p0)) goto L_4;
      L_4:
        fatalLogger = i2.d;
        return;
    }

    public void setFeedbackOptions(u4 p0) {
        feedbackOptions = p0;
        return;
    }

    public void setFlushTimeoutMillis(long p0) {
        flushTimeoutMillis = p0;
        return;
    }

    public void setForceInit(boolean p0) {
        forceInit = p0;
        return;
    }

    public void setFullyDisplayedReporter(e0 p0) {
        fullyDisplayedReporter = p0;
        return;
    }

    public void setGestureTargetLocators(List p0) {
        gestureTargetLocators.clear();
        gestureTargetLocators.addAll(p0);
        return;
    }

    public void setGlobalHubMode(Boolean p0) {
        globalHubMode = p0;
        return;
    }

    public void setIdleTimeout(Long p0) {
        idleTimeout = p0;
        return;
    }

    public void setIgnoredCheckIns(List p0) {
        if (if-nez(p0)) goto L_6;
        ignoredCheckIns = 0;
        return;
      L_6:
        new ArrayList();
        0.iterator();
      L_f:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2a;
        List.iterator(..).next();
        Iterator.next(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_f;
        new d0(Iterator.next(..));
        new ArrayList(..).add(new d0(..));
      L_2a:
        ignoredCheckIns = new ArrayList(..);
        return;
    }

    public void setIgnoredErrors(List p0) {
        if (if-nez(p0)) goto L_6;
        ignoredErrors = 0;
        return;
      L_6:
        new ArrayList();
        0.iterator();
      L_f:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2c;
        List.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_f;
        Iterator.next(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_f;
        new d0(Iterator.next(..));
        new ArrayList(..).add(new d0(..));
      L_2c:
        ignoredErrors = new ArrayList(..);
        return;
    }

    public void setIgnoredSpanOrigins(List p0) {
        if (if-nez(p0)) goto L_6;
        ignoredSpanOrigins = 0;
        return;
      L_6:
        new ArrayList();
        0.iterator();
      L_f:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2c;
        List.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_f;
        Iterator.next(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_f;
        new d0(Iterator.next(..));
        new ArrayList(..).add(new d0(..));
      L_2c:
        ignoredSpanOrigins = new ArrayList(..);
        return;
    }

    public void setIgnoredTransactions(List p0) {
        if (if-nez(p0)) goto L_6;
        ignoredTransactions = 0;
        return;
      L_6:
        new ArrayList();
        0.iterator();
      L_f:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2c;
        List.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_f;
        Iterator.next(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_f;
        new d0(Iterator.next(..));
        new ArrayList(..).add(new d0(..));
      L_2c:
        ignoredTransactions = new ArrayList(..);
        return;
    }

    public void setInitPriority(InitPriority p0) {
        initPriority = p0;
        return;
    }

    public void setInstrumenter(Instrumenter p0) {
        instrumenter = p0;
        return;
    }

    public void setLogger(r0 p0) {
        if (if-nez(p0)) goto L_5;
      L_5:
        new c(1);
        i = this;
        e = i2.d;
        VarHandle.storeStoreFence();
      L_13:
        logger = new c(..);
        return;
    }

    public void setLogs(o5 p0) {
        logs = p0;
        return;
    }

    public void setMaxAttachmentSize(long p0) {
        maxAttachmentSize = p0;
        return;
    }

    public void setMaxBreadcrumbs(int p0) {
        maxBreadcrumbs = p0;
        return;
    }

    public void setMaxCacheItems(int p0) {
        maxCacheItems = p0;
        return;
    }

    public void setMaxDepth(int p0) {
        maxDepth = p0;
        return;
    }

    public void setMaxFeatureFlags(int p0) {
        maxFeatureFlags = p0;
        return;
    }

    public void setMaxQueueSize(int p0) {
        if (if-lez(p0)) goto L_4;
        maxQueueSize = p0;
      L_4:
        return;
    }

    public void setMaxRequestBodySize(SentryOptions$RequestSize p0) {
        maxRequestBodySize = p0;
        return;
    }

    public void setMaxSpans(int p0) {
        maxSpans = p0;
        return;
    }

    public void setMaxTraceFileSize(long p0) {
        maxTraceFileSize = p0;
        return;
    }

    public void setMetrics(p5 p0) {
        metrics = p0;
        return;
    }

    public void setModulesLoader(a p0) {
        if (if-eqz(p0)) goto L_3;
      L_3:
      L_5:
        modulesLoader = e.a;
        return;
    }

    public void setOnDiscard(q5 p0) {
        return;
    }

    public void setOnOversizedEvent(r5 p0) {
        return;
    }

    public void setOpenTelemetryMode(SentryOpenTelemetryMode p0) {
        openTelemetryMode = p0;
        return;
    }

    public void setPrintUncaughtStackTrace(boolean p0) {
        printUncaughtStackTrace = p0;
        return;
    }

    public void setProfileLifecycle(ProfileLifecycle p0) {
        profileLifecycle = p0;
        if (if-ne(p0, ProfileLifecycle.TRACE)) goto L_18;
        v5.isTracingEnabled();
        if (if-nez(v5.isTracingEnabled(..))) goto L_18;
        logger.f(SentryLevel.WARNING, "Profiling lifecycle is set to TRACE but tracing is disabled. Profiling will not be started automatically.", 0);
      L_18:
        return;
    }

    public void setProfileSessionSampleRate(Double p0) {
        a.H(p0, 1);
        if (if-eqz(a.H(..))) goto L_a;
        profileSessionSampleRate = p0;
        return;
      L_a:
        z92.t("The value ", p0, " is not valid. Use values between 0.0 and 1.0.");
        return;
    }

    public void setProfilerConverter(v0 p0) {
        profilerConverter = p0;
        return;
    }

    public void setProfilesSampleRate(Double p0) {
        a.H(p0, 1);
        if (if-eqz(a.H(..))) goto L_a;
        profilesSampleRate = p0;
        return;
      L_a:
        z92.t("The value ", p0, " is not valid. Use null to disable or values between 0.0 and 1.0.");
        return;
    }

    public void setProfilesSampler(s5 p0) {
        return;
    }

    public void setProfilingTracesDirPath(String p0) {
        profilingTracesDirPath = p0;
        return;
    }

    public void setProfilingTracesHz(int p0) {
        profilingTracesHz = p0;
        return;
    }

    public void setProguardUuid(String p0) {
        proguardUuid = p0;
        return;
    }

    public void setPropagateTraceparent(boolean p0) {
        propagateTraceparent = p0;
        return;
    }

    public void setProxy(t5 p0) {
        proxy = p0;
        return;
    }

    public void setReadTimeoutMillis(int p0) {
        readTimeoutMillis = p0;
        return;
    }

    public void setRelease(String p0) {
        release = p0;
        return;
    }

    public void setReplayController(g3 p0) {
        if (if-eqz(p0)) goto L_3;
      L_3:
      L_5:
        replayController = f2.e;
        return;
    }

    public void setRuntimeManager(b p0) {
        runtimeManager = p0;
        return;
    }

    public void setSampleRate(Double p0) {
        a.H(p0, 1);
        if (if-eqz(a.H(..))) goto L_a;
        sampleRate = p0;
        return;
      L_a:
        z92.t("The value ", p0, " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
        return;
    }

    public void setSdkVersion(s p0) {
        v5.getSessionReplay();
        if (if-eqz(sdkVersion)) goto L_18;
        if (if-eqz(k)) goto L_18;
        sdkVersion.equals(k);
        if (if-eqz(s.equals(..))) goto L_18;
        v5.getSessionReplay();
        k = p0;
      L_18:
        sdkVersion = p0;
        return;
    }

    public void setSendClientReports(boolean p0) {
        sendClientReports = p0;
        if (if-eqz(p0)) goto L_c;
        new c(this);
        clientReportRecorder = new c(..);
        return;
      L_c:
        new Object();
        clientReportRecorder = new Object(..);
        return;
    }

    public void setSendDefaultPii(boolean p0) {
        sendDefaultPii = p0;
        return;
    }

    public void setSendModules(boolean p0) {
        sendModules = p0;
        return;
    }

    public void setSentryClientName(String p0) {
        sentryClientName = p0;
        return;
    }

    public void setSerializer(d1 p0) {
        if (if-eqz(p0)) goto L_5;
      L_5:
      L_7:
        serializer.b(p2.a);
        return;
    }

    public void setServerName(String p0) {
        serverName = p0;
        return;
    }

    public void setSessionFlushTimeoutMillis(long p0) {
        sessionFlushTimeoutMillis = p0;
        return;
    }

    public void setSessionReplay(x5 p0) {
        sessionReplay = p0;
        return;
    }

    public void setSessionTrackingIntervalMillis(long p0) {
        sessionTrackingIntervalMillis = p0;
        return;
    }

    public void setShutdownTimeoutMillis(long p0) {
        shutdownTimeoutMillis = p0;
        return;
    }

    public void setSocketTagger(e1 p0) {
        if (if-eqz(p0)) goto L_3;
      L_3:
      L_5:
        socketTagger = q2.d;
        return;
    }

    public void setSpanFactory(g1 p0) {
        spanFactory = p0;
        return;
    }

    public void setSpotlightConnectionUrl(String p0) {
        spotlightConnectionUrl = p0;
        return;
    }

    public void setSslSocketFactory(SSLSocketFactory p0) {
        sslSocketFactory = p0;
        return;
    }

    public void setStartProfilerOnAppStart(boolean p0) {
        startProfilerOnAppStart = p0;
        return;
    }

    public void setTag(String p0, String p1) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        if (if-nez(p1)) goto L_b;
        tags.remove(p0);
        return;
      L_b:
        tags.put(p0, p1);
        return;
    }

    public void setThreadChecker(a p0) {
        threadChecker = p0;
        return;
    }

    public void setTraceOptionsRequests(boolean p0) {
        traceOptionsRequests = p0;
        return;
    }

    public void setTracePropagationTargets(List p0) {
        if (if-nez(p0)) goto L_6;
        tracePropagationTargets = 0;
        return;
      L_6:
        new ArrayList();
        0.iterator();
      L_f:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_25;
        List.iterator(..).next();
        Iterator.next(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_f;
        new ArrayList(..).add(Iterator.next(..));
      L_25:
        tracePropagationTargets = new ArrayList(..);
        return;
    }

    public void setTraceSampling(boolean p0) {
        traceSampling = p0;
        return;
    }

    public void setTracesSampleRate(Double p0) {
        a.H(p0, 1);
        if (if-eqz(a.H(..))) goto L_a;
        tracesSampleRate = p0;
        return;
      L_a:
        z92.t("The value ", p0, " is not valid. Use null to disable or values between 0.0 and 1.0.");
        return;
    }

    public void setTracesSampler(u5 p0) {
        tracesSampler = p0;
        return;
    }

    public void setTransactionProfiler(i1 p0) {
        if (if-ne(transactionProfiler, f2.v)) goto L_a;
        if (if-eqz(p0)) goto L_a;
        transactionProfiler = p0;
      L_a:
        return;
    }

    public void setTransportFactory(j1 p0) {
        if (if-eqz(p0)) goto L_3;
      L_3:
      L_5:
        transportFactory = u2.d;
        return;
    }

    public void setTransportGate(h p0) {
        if (if-eqz(p0)) goto L_3;
      L_3:
      L_5:
        transportGate = k.a;
        return;
    }

    public void setVersionDetector(k1 p0) {
        versionDetector = p0;
        return;
    }

    public void setViewHierarchyExporters(List p0) {
        List.clear();
        List.addAll(p0);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_203 (orig: w)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_203
package io.sentry;

public final class AppClass_203 /* orig: w */ {
    public final boolean hasNext() {
        return 0;
    }

    public final Object next() {
        new NoSuchElementException();
        throw new NoSuchElementException(..);
    }

    public final void remove() {
        new IllegalStateException();
        throw new IllegalStateException(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_204 (orig: w0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_204
package io.sentry;

public abstract class AppClass_204 /* orig: w0 */ {
    public abstract void A() {
        // native or abstract
    }

    public abstract b B() {
        // native or abstract
    }

    public abstract f6 C() {
        // native or abstract
    }

    public abstract void D(k p0) {
        // native or abstract
    }

    public abstract SentryLevel E() {
        // native or abstract
    }

    public abstract k F() {
        // native or abstract
    }

    public abstract void G(String p0) {
        // native or abstract
    }

    public abstract List H() {
        // native or abstract
    }

    public abstract void I(q4 p0) {
        // native or abstract
    }

    public abstract k J(k3 p0) {
        // native or abstract
    }

    public abstract void K(m3 p0) {
        // native or abstract
    }

    public abstract void L(u p0) {
        // native or abstract
    }

    public abstract List M() {
        // native or abstract
    }

    public abstract o a() {
        // native or abstract
    }

    public abstract f1 c() {
        // native or abstract
    }

    public abstract void clear() {
        // native or abstract
    }

    public abstract w0 clone() {
        // native or abstract
    }

    public abstract void e(f0 p0) {
        // native or abstract
    }

    public abstract void f(String p0, String p1) {
        // native or abstract
    }

    public abstract f6 g() {
        // native or abstract
    }

    public abstract a1 getClient() {
        // native or abstract
    }

    public abstract Map getExtras() {
        // native or abstract
    }

    public abstract Map getTags() {
        // native or abstract
    }

    public abstract f0 getUser() {
        // native or abstract
    }

    public abstract c i() {
        // native or abstract
    }

    public abstract void j(f p0, f0 p1) {
        // native or abstract
    }

    public abstract v5 m() {
        // native or abstract
    }

    public abstract h1 n() {
        // native or abstract
    }

    public abstract g o() {
        // native or abstract
    }

    public abstract u p() {
        // native or abstract
    }

    public abstract void q(u p0) {
        // native or abstract
    }

    public abstract Queue r() {
        // native or abstract
    }

    public abstract f6 s(l3 p0) {
        // native or abstract
    }

    public abstract List t() {
        // native or abstract
    }

    public abstract c u() {
        // native or abstract
    }

    public abstract String v() {
        // native or abstract
    }

    public abstract void w(h1 p0) {
        // native or abstract
    }

    public abstract List x() {
        // native or abstract
    }

    public abstract String y() {
        // native or abstract
    }

    public abstract void z(Throwable p0, g6 p1, String p2) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_205 (orig: w1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_205
package io.sentry;

public final class AppClass_205 /* orig: w1 */ {
    public ArrayList a;

    public w1(List p0) {
        new Object();
        if (if-nez(p0)) goto L_b;
        new ArrayList(0);
      L_b:
        new ArrayList(new ArrayList(..));
        a = new ArrayList(..);
        return;
    }

    public r1 a() {
        a.isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_a;
        return 0;
      L_a:
        db0.e(1, 0);
        return db0.e(..);
    }

    public boolean b() {
        a.size();
        if (if-ne(ArrayList.size(..), 1)) goto L_a;
        return 1;
      L_a:
        w1.a();
        w1.e();
        w1.a();
        if (if-eqz(w1.a(..))) goto L_3a;
        w1.a();
        w1.e();
        w1.a();
        if (if-eqz(w1.a(..))) goto L_55;
        if (if-eqz(w1.a(..))) goto L_55;
        if (if-eqz(w1.a(..))) goto L_55;
        w1.a(..).getValue();
        a.put(a, r1.getValue(..));
      L_3a:
        a.a();
        if (if-eqz(w1.a(..))) goto L_55;
        a.a();
        if (if-eqz(r1.getValue(..))) goto L_55;
        if (if-eqz(w1.a(..))) goto L_55;
        r1.getValue(..).getValue();
        a.add(r1.getValue(..));
      L_55:
        return 0;
    }

    public boolean c(q1 p0) {
        p0.e();
        w1.a();
        if (if-nez(w1.a(..))) goto L_1d;
        if (if-eqz(q1.e(..))) goto L_1d;
        new Object();
        a = q1.e(..);
        VarHandle.storeStoreFence();
        a.add(new Object(..));
        return 1;
      L_1d:
        1.a();
        if (if-eqz(w1.a(..))) goto L_3c;
        1.a();
        1.e();
        1.a();
        a.put(a, q1.e(..));
      L_3c:
        a.a();
        if (if-eqz(w1.a(..))) goto L_4f;
        a.a();
        a.add(q1.e(..));
      L_4f:
        return 0;
    }

    public void d(x1 p0) {
        e.K0();
        a.K0(..).ordinal();
        e.G0();
        new l(1);
        w1.c(new l(..));
        new o1(2);
        e = p0;
        VarHandle.storeStoreFence();
        w1.c(new o1(..));
        new o1(w1.c(..));
        e = p0;
        VarHandle.storeStoreFence();
        w1.c(new o1(..));
        new o1(0);
        e = p0;
        VarHandle.storeStoreFence();
        w1.c(new o1(..));
        e.q0();
        new Object();
        a = a.q0(..);
        VarHandle.storeStoreFence();
        new o1(..).add(new Object(..));
        p0.w();
        w1.b();
        p0.g();
        new Object();
        new HashMap();
        a = new HashMap(..);
        VarHandle.storeStoreFence();
        new o1(..).add(new Object(..));
        p0.p();
        w1.b();
        p0.e();
        new Object();
        new ArrayList();
        a = new ArrayList(..);
        VarHandle.storeStoreFence();
        new o1(..).add(new Object(..));
      L_a2:
      L_a3:
        if (if-nez(0)) goto L_a8;
        w1.d(p0);
      L_a8:
        return;
    }

    public void e() {
        a.isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_9;
        return;
      L_9:
        a.size();
        a.remove(ArrayList.size(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_206 (orig: w2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_206
package io.sentry;

public abstract class AppClass_206 /* orig: w2 */ {
}


// ============================================================
// CLASS: io.sentry.AppClass_207 (orig: w3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_207
package io.sentry;

public final class AppClass_207 /* orig: w3 */ {
    public final int d;
    public File e;

    public w3(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final Object run() {
        e.delete();
        Boolean.valueOf(File.delete(..));
        return Boolean.valueOf(..);
        Boolean.valueOf(..).exists();
        Boolean.valueOf(File.exists(..));
        return Boolean.valueOf(..);
        Boolean.valueOf(..).mkdirs();
        Boolean.valueOf(File.mkdirs(..));
        return Boolean.valueOf(..);
        Boolean.valueOf(..).mkdirs();
        Boolean.valueOf(File.mkdirs(..));
        return Boolean.valueOf(..);
        Boolean.valueOf(..).mkdirs();
        Boolean.valueOf(File.mkdirs(..));
        return Boolean.valueOf(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_208 (orig: w4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_208
package io.sentry;

public final class AppClass_208 /* orig: w4 */ {
    public final int a;

    public w4(int p0) {
        a = p0;
        new Object();
        return;
    }

    public final g4 b() {
        new f5();
        return new f5(..);
        Instant.now();
        new Object();
        d = Instant.now(..);
        VarHandle.storeStoreFence();
        return new Object(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_209 (orig: w5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_209
package io.sentry;

public final class AppClass_209 /* orig: w5 */ extends d4 {
    public File T;
    public String U;
    public SentryReplayEvent$ReplayType V;
    public u W;
    public int X;
    public Date Y;
    public Date Z;
    public List a0;
    public List b0;
    public List c0;
    public HashMap d0;

    public w5() {
        new d4();
        new u();
        W = new u(..);
        U = "replay_event";
        V = SentryReplayEvent$ReplayType.SESSION;
        new ArrayList();
        b0 = new ArrayList(..);
        new ArrayList();
        c0 = new ArrayList(..);
        new ArrayList();
        a0 = new ArrayList(..);
        a.v();
        Y = a.v(..);
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_51;
        p0.getClass();
        if (if-eq(w5.class, Object.getClass(..))) goto L_10;
      L_10:
        if (if-ne(X, X)) goto L_51;
        a.q(U, U);
        if (if-eqz(a.q(..))) goto L_51;
        if (if-ne(V, V)) goto L_51;
        a.q(W, W);
        if (if-eqz(a.q(..))) goto L_51;
        a.q(a0, a0);
        if (if-eqz(a.q(..))) goto L_51;
        a.q(b0, b0);
        if (if-eqz(a.q(..))) goto L_51;
        a.q(c0, c0);
        if (if-eqz(a.q(..))) goto L_51;
        return 1;
      L_51:
        return 0;
    }

    public final int hashCode() {
        Integer.valueOf(X);
        Arrays.hashCode(v7);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("type");
        p0.z(U);
        p0.q("replay_type");
        p0.w(p1, V);
        p0.q("segment_id");
        p0.v(X, v1);
        p0.q("timestamp");
        p0.w(p1, Y);
        if (if-eqz(W)) goto L_3c;
        p0.q("replay_id");
        p0.w(p1, W);
      L_3c:
        if (if-eqz(Z)) goto L_4a;
        p0.q("replay_start_timestamp");
        p0.w(p1, Z);
      L_4a:
        if (if-eqz(a0)) goto L_58;
        p0.q("urls");
        p0.w(p1, a0);
      L_58:
        if (if-eqz(b0)) goto L_66;
        p0.q("error_ids");
        p0.w(p1, b0);
      L_66:
        if (if-eqz(c0)) goto L_74;
        p0.q("trace_ids");
        p0.w(p1, c0);
      L_74:
        a.Q(this, p0, p1);
        if (if-eqz(d0)) goto L_95;
        d0.keySet();
        Map.keySet(..).iterator();
      L_83:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_95;
        Set.iterator(..).next();
        xp5.z(d0, Iterator.next(..), p0, Iterator.next(..), p1);
      L_95:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_210 (orig: x)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_210
package io.sentry;

public final class AppClass_210 /* orig: x */ {
    public String a;
    public String b;
    public URI c;

}


// ============================================================
// CLASS: io.sentry.AppClass_211 (orig: x0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_211
package io.sentry;

public abstract class AppClass_211 /* orig: x0 */ {
    public abstract void e(f0 p0) {
        // native or abstract
    }

    public abstract void f(String p0, String p1) {
        // native or abstract
    }

    public abstract void o(f p0) {
        // native or abstract
    }

    public abstract void p(Collection p0) {
        // native or abstract
    }

    public abstract void q(u p0) {
        // native or abstract
    }

    public abstract void r(h6 p0, n3 p1) {
        // native or abstract
    }

    public abstract void s(c p0) {
        // native or abstract
    }

    public abstract void t(String p0) {
        // native or abstract
    }

    public abstract void u(ConcurrentHashMap p0) {
        // native or abstract
    }

    public abstract void v(String p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_212 (orig: x1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_212
package io.sentry;

public final class AppClass_212 /* orig: x1 */ {
    public final int d;
    public Object e;

    public x1() {
        d = 1;
        new Object();
        return;
    }

    public x1(Reader p0) {
        d = 0;
        new Object();
        new a(p0);
        e = new a(..);
        return;
    }

    private final void Q0(boolean p0) {
        return;
    }

    private final void R0() {
        return;
    }

    public final boolean A() {
        e.isEmpty();
        return ArrayDeque.isEmpty(..);
        e.L();
        return a.L(..);
    }

    public final Boolean D() {
        x1.N0();
        return x1.N0(..);
        e.K0();
        if (if-ne(a.K0(..), JsonToken.NULL)) goto L_1d;
        e.G0();
      L_1d:
        0.P();
        Boolean.valueOf(a.P(..));
      L_25:
        return Boolean.valueOf(..);
    }

    public final Long F0() {
        x1.N0();
        if (if-eqz(d)) goto L_18;
        x1.N0(..).longValue();
        Long.valueOf(Number.longValue(..), 0);
      L_18:
        return Long.valueOf(..);
        e.K0();
        if (if-ne(a.K0(..), JsonToken.NULL)) goto L_29;
        e.G0();
      L_29:
        e.f0();
        Long.valueOf(a.f0(..), Long.valueOf(..));
      L_31:
        return Long.valueOf(..);
    }

    public final HashMap G0(r0 p0, n1 p1) {
        x1.O0();
        if (if-ne(x1.O0(..), JsonToken.NULL)) goto L_21;
        x1.N0();
        if (if-nez(x1.N0(..))) goto L_17;
      L_17:
        x1.O0();
        l.m(x1.O0(..), "Expected null but was ");
      L_21:
        x1.O0(..).g();
        new HashMap();
        x1.O0(..).A();
        if (if-eqz(x1.A(..))) goto L_51;
      L_2f:
        x1.O0(..).H0();
        p1.a(x1.O0(..), "Expected null but was ");
        new HashMap(..).put(x1.H0(..), n1.a(..));
        "Expected null but was ".d(SentryLevel.WARNING, "Failed to deserialize object in map.", x1.H0(..));
      L_41:
        x1.O0(..).O0();
        if (if-eq(x1.O0(..), JsonToken.BEGIN_OBJECT)) goto L_2f;
        x1.O0(..).O0();
        if (if-eq(x1.O0(..), JsonToken.NAME)) goto L_2f;
      L_51:
        x1.O0(..).w();
      L_54:
        return new HashMap(..);
        new IOException(x1.O0(..));
        throw new IOException(..);
        e.K0();
        if (if-ne(a.K0(..), JsonToken.NULL)) goto L_6c;
        e.G0();
      L_6c:
        e.g();
        new HashMap();
        e.L();
        if (if-eqz(a.L(..))) goto L_9c;
      L_7a:
        e.q0();
        p1.a(x1.O0(..), new IOException(..));
        new HashMap(..).put(a.q0(..), n1.a(..));
        new IOException(..).d(SentryLevel.WARNING, "Failed to deserialize object in map.", a.q0(..));
      L_8c:
        e.K0();
        if (if-eq(a.K0(..), JsonToken.BEGIN_OBJECT)) goto L_7a;
        e.K0();
        if (if-eq(a.K0(..), JsonToken.NAME)) goto L_7a;
      L_9c:
        e.D();
      L_9f:
        return new HashMap(..);
    }

    public final String H0() {
        e.peekLast();
        if (if-eqz(ArrayDeque.peekLast(..))) goto L_1e;
        ArrayDeque.peekLast(..).getKey();
        if (if-eqz(Map$Entry.getKey(..))) goto L_1e;
        ArrayDeque.peekLast(..).getKey();
      L_1e:
        Map$Entry.getKey(..).O0();
        l.m(x1.O0(..), "Expected a name but was ");
      L_28:
        return 0;
        e.q0();
        return a.q0(..);
    }

    public final Object I0() {
        x1.N0();
        return x1.N0(..);
        new Object();
        new ArrayList();
        a = new ArrayList(..);
        VarHandle.storeStoreFence();
        new Object(..).d(x1.N0(..));
        new Object(..).a();
        if (if-eqz(w1.a(..))) goto L_27;
        w1.a(..).getValue();
      L_27:
      L_28:
        return 0;
    }

    public final Object J0(r0 p0, n1 p1) {
        e.peekLast();
        if (if-nez(ArrayDeque.peekLast(..))) goto L_13;
      L_13:
        ArrayDeque.peekLast(..).getValue();
        if (if-eqz(p0)) goto L_1e;
        p1.a(this, p0);
      L_1e:
        e.removeLast();
      L_21:
        return n1.a(..);
        e.K0();
        if (if-ne(a.K0(..), JsonToken.NULL)) goto L_32;
        e.G0();
      L_32:
        p1.a(this, p0);
      L_36:
        return n1.a(..);
    }

    public final Date K(r0 p0) {
        x1.N0();
        if (if-nez(x1.N0(..))) goto L_11;
      L_11:
        a.x(x1.N0(..));
        a.y(x1.N0(..));
        p0.d(SentryLevel.ERROR, "Error when deserializing millis timestamp format.", x1.N0(..));
      L_21:
        return a.y(..);
        e.K0();
        if (if-ne(a.K0(..), JsonToken.NULL)) goto L_32;
        e.G0();
      L_32:
        e.I0();
        if (if-nez(a.I0(..))) goto L_39;
      L_39:
        a.x(a.I0(..));
        a.y(a.I0(..));
        p0.d(SentryLevel.ERROR, "Error when deserializing millis timestamp format.", a.I0(..));
      L_49:
        return a.y(..);
    }

    public final String K0() {
        x1.N0();
        if (if-eqz(x1.N0(..))) goto L_e;
      L_e:
        z92.g("Expected string");
      L_14:
        return 0;
        e.I0();
        return a.I0(..);
    }

    public final double L() {
        x1.N0();
        if (if-eqz(d)) goto L_14;
        x1.N0(..).doubleValue();
      L_14:
        z92.g("Expected double");
      L_1b:
        return 0L;
        e.Q();
        return a.Q(..);
    }

    public final String L0() {
        x1.N0();
        return x1.N0(..);
        e.K0();
        if (if-ne(a.K0(..), JsonToken.NULL)) goto L_1d;
        e.G0();
      L_1d:
        0.I0();
      L_21:
        return a.I0(..);
    }

    public final void M0(r0 p0, AbstractMap p1, String p2) {
        x1.N0();
        p1.put(p2, x1.N0(..));
        p0.b(SentryLevel.ERROR, x1.N0(..), "Error deserializing unknown key: %s", Map.put(..));
      L_19:
        return;
        x1.N0(..).I0();
        SentryLevel.ERROR.put(Map.put(..), x1.I0(..));
        p0.b(SentryLevel.ERROR, x1.I0(..), "Error deserializing unknown key: %s", Map.put(..));
      L_2c:
        return;
    }

    public final Double N() {
        x1.N0();
        if (if-eqz(d)) goto L_18;
        x1.N0(..).doubleValue();
        Double.valueOf(Number.doubleValue(..), 0);
      L_18:
        return Double.valueOf(..);
        e.K0();
        if (if-ne(a.K0(..), JsonToken.NULL)) goto L_29;
        e.G0();
      L_29:
        e.Q();
        Double.valueOf(a.Q(..), Double.valueOf(..));
      L_31:
        return Double.valueOf(..);
    }

    public Object N0() {
        e.peekLast();
        if (if-nez(ArrayDeque.peekLast(..))) goto L_e;
        return 0;
      L_e:
        ArrayDeque.peekLast(..).getValue();
        0.removeLast();
        return Map$Entry.getValue(..);
        new IOException(0);
        throw new IOException(..);
    }

    public final float O() {
        x1.N0();
        if (if-eqz(d)) goto L_14;
        x1.N0(..).floatValue();
      L_14:
        z92.g("Expected float");
      L_1a:
        return 0;
        e.Q();
        return e;
    }

    public final JsonToken O0() {
        e.isEmpty();
        if (if-eqz(ArrayDeque.isEmpty(..))) goto L_12;
      L_12:
        JsonToken.END_DOCUMENT.peekLast();
        if (if-nez(ArrayDeque.peekLast(..))) goto L_1d;
      L_1d:
        JsonToken.END_DOCUMENT.getKey();
        if (if-eqz(Map$Entry.getKey(..))) goto L_26;
      L_26:
        JsonToken.NAME.getValue();
        if (if-eqz(Map$Entry.getKey(..))) goto L_31;
      L_31:
        if (if-eqz(Map$Entry.getKey(..))) goto L_38;
      L_38:
        if (if-eqz(Map$Entry.getKey(..))) goto L_3f;
      L_3f:
        if (if-eqz(Map$Entry.getKey(..))) goto L_46;
      L_46:
        if (if-eqz(Map$Entry.getKey(..))) goto L_4d;
      L_4d:
        if (if-eqz(Map$Entry.getKey(..))) goto L_54;
      L_54:
      L_56:
        return JsonToken.END_DOCUMENT;
        e.K0();
        return a.K0(..);
    }

    public final Float P() {
        x1.N0();
        if (if-eqz(d)) goto L_18;
        x1.N0(..).floatValue();
        Float.valueOf(Number.floatValue(..));
      L_18:
        return Float.valueOf(..);
        e.K0();
        if (if-ne(a.K0(..), JsonToken.NULL)) goto L_29;
        e.G0();
      L_29:
        Number.floatValue(..).O();
        Float.valueOf(x1.O(..));
      L_31:
        return Float.valueOf(..);
    }

    public final void P0(boolean p0) {
        return;
        e = p0;
        return;
    }

    public final int Q() {
        x1.N0();
        if (if-eqz(d)) goto L_14;
        x1.N0(..).intValue();
      L_14:
        z92.g("Expected int");
      L_1a:
        return 0;
        e.d0();
        return a.d0(..);
    }

    public final void close() {
        e.clear();
        return;
        e.close();
        return;
    }

    public final Integer d0() {
        x1.N0();
        if (if-eqz(d)) goto L_18;
        x1.N0(..).intValue();
        Integer.valueOf(Number.intValue(..));
      L_18:
        return Integer.valueOf(..);
        e.K0();
        if (if-ne(a.K0(..), JsonToken.NULL)) goto L_29;
        e.G0();
      L_29:
        e.d0();
        Integer.valueOf(a.d0(..));
      L_31:
        return Integer.valueOf(..);
    }

    public final void e() {
        e.removeLast();
        if (if-eqz(ArrayDeque.removeLast(..))) goto L_43;
        ArrayDeque.removeLast(..).getValue();
        if (if-eqz(v1)) goto L_3d;
        new AbstractMap$SimpleEntry(0, JsonToken.END_ARRAY);
        e.addLast(new AbstractMap$SimpleEntry(..));
        Map$Entry.getValue(..).size();
      L_2c:
        if (if-ltz(List.size(..))) goto L_48;
        Map$Entry.getValue(..).get(List.size(..));
        new AbstractMap$SimpleEntry(0, List.get(..));
        e.addLast(new AbstractMap$SimpleEntry(..));
      L_3d:
        z92.g("Current token is not an object");
      L_43:
        z92.g("No more entries");
      L_48:
        return;
        e.e();
        return;
    }

    public final ArrayList f0(r0 p0, n1 p1) {
        x1.O0();
        if (if-ne(x1.O0(..), JsonToken.NULL)) goto L_21;
        x1.N0();
        if (if-nez(x1.N0(..))) goto L_17;
      L_17:
        x1.O0();
        l.m(x1.O0(..), "Expected null but was ");
      L_21:
        x1.O0(..).e();
        new ArrayList();
        x1.O0(..).A();
        if (if-eqz(x1.A(..))) goto L_45;
      L_2f:
        p1.a(x1.O0(..), "Expected null but was ");
        new ArrayList(..).add(n1.a(..));
        "Expected null but was ".d(SentryLevel.WARNING, "Failed to deserialize object in list.", n1.a(..));
      L_3d:
        x1.O0(..).O0();
        if (if-eq(x1.O0(..), JsonToken.BEGIN_OBJECT)) goto L_2f;
      L_45:
        x1.O0(..).p();
      L_48:
        return new ArrayList(..);
        new IOException(x1.O0(..));
        throw new IOException(..);
        e.K0();
        if (if-ne(a.K0(..), JsonToken.NULL)) goto L_60;
        e.G0();
      L_60:
        e.e();
        new ArrayList();
        e.L();
        if (if-eqz(a.L(..))) goto L_84;
      L_6e:
        p1.a(x1.O0(..), new IOException(..));
        new ArrayList(..).add(n1.a(..));
        new IOException(..).d(SentryLevel.WARNING, "Failed to deserialize object in list.", n1.a(..));
      L_7c:
        e.K0();
        if (if-eq(a.K0(..), JsonToken.BEGIN_OBJECT)) goto L_6e;
      L_84:
        e.A();
      L_87:
        return new ArrayList(..);
    }

    public final void g() {
        e.removeLast();
        if (if-eqz(ArrayDeque.removeLast(..))) goto L_44;
        ArrayDeque.removeLast(..).getValue();
        if (if-eqz(v1)) goto L_3e;
        new AbstractMap$SimpleEntry(0, JsonToken.END_OBJECT);
        e.addLast(new AbstractMap$SimpleEntry(..));
        Map$Entry.getValue(..).entrySet();
        Map.entrySet(..).iterator();
      L_2e:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_49;
        Set.iterator(..).next();
        e.addLast(Iterator.next(..));
      L_3e:
        z92.g("Current token is not an object");
      L_44:
        z92.g("No more entries");
      L_49:
        return;
        e.g();
        return;
    }

    public final void p() {
        e.size();
        if (if-le(ArrayDeque.size(..), 1)) goto L_13;
        e.removeLast();
      L_13:
        return;
        e.A();
        return;
    }

    public final long q0() {
        x1.N0();
        if (if-eqz(d)) goto L_14;
        x1.N0(..).longValue();
      L_14:
        z92.g("Expected long");
      L_1b:
        return 0L;
        e.f0();
        return a.f0(..);
    }

    public final void w() {
        e.size();
        if (if-le(ArrayDeque.size(..), 1)) goto L_13;
        e.removeLast();
      L_13:
        return;
        e.D();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_213 (orig: x2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_213
package io.sentry;

public final class AppClass_213 /* orig: x2 */ extends v {
    public static final Charset i;
    public final y0 e;
    public final p0 f;
    public final d1 g;
    public final r0 h;

    static <clinit>() {
        Charset.forName("UTF-8");
        i = Charset.forName(..);
        return;
    }

    public x2(y0 p0, p0 p1, d1 p2, r0 p3, long p4, int p5) {
        new v(p0, p3, p4, v4, p5);
        a.P(p0, "Scopes are required.");
        e = p0;
        a.P(p1, "Envelope reader is required.");
        f = p1;
        a.P(p2, "Serializer is required.");
        g = p2;
        a.P(p3, "Logger is required.");
        h = p3;
        return;
    }

    public static void c(x2 p0, File p1, g p2) {
        p2.a();
        if (if-nez(g.a(..))) goto L_2c;
        p1.delete();
        if (if-nez(File.delete(..))) goto L_2c;
        p1.getAbsolutePath();
        h.f(SentryLevel.ERROR, "Failed to delete: %s", v1);
        return;
        p1.getAbsolutePath();
        h.b(SentryLevel.ERROR, SentryLevel.ERROR, "Failed to delete: %s", v3);
      L_2c:
        return;
    }

    public final boolean a(String p0) {
        if (if-eqz(p0)) goto L_1c;
        p0.startsWith("session");
        if (if-nez(String.startsWith(..))) goto L_1c;
        p0.startsWith("previous_session");
        if (if-nez(String.startsWith(..))) goto L_1c;
        p0.startsWith("startup_crash");
        if (if-nez(String.startsWith(..))) goto L_1c;
        return 1;
      L_1c:
        return 0;
    }

    public final void b(File p0, f0 p1) {
        p0.getName();
        x2.a(File.getName(..));
        if (if-nez(x2.a(..))) goto L_20;
        p0.getAbsolutePath();
        h.f(SentryLevel.DEBUG, "File '%s' should be ignored.", v8);
        return;
      L_20:
        new FileInputStream(v8);
        new BufferedInputStream(new FileInputStream(..));
        f.a(new BufferedInputStream(..));
        if (if-nez(p0.a(..))) goto L_44;
        File.getAbsolutePath();
        h.f(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", v6);
      L_44:
        SentryLevel.DEBUG.e(SentryLevel.ERROR, "File '%s' should be ignored.");
        File.getAbsolutePath();
        h.f(SentryLevel.DEBUG, "File '%s' is done.", v6);
      L_56:
        new BufferedInputStream(..).close();
        "File '%s' should be ignored.".b("sentry:typeCheckHint");
        "File '%s' should be ignored.".b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_6f;
        if (if-eqz(f0.b(..))) goto L_6f;
        x2.c(SentryLevel.DEBUG, v8, f0.b(..));
        return;
      L_6f:
        a.I(g.class, f0.b(..), h);
        return;
      L_77:
        f0.b(..).close();
        SentryLevel.DEBUG.addSuppressed(f0.b(..));
      L_7f:
        throw SentryLevel.DEBUG;
      L_80:
        h.d(SentryLevel.ERROR, "Error processing envelope.", f0.b(..));
        Class.isInstance(..).b("sentry:typeCheckHint");
        Class.isInstance(..).b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_9d;
        if (if-eqz(f0.b(..))) goto L_9d;
        x2.c(SentryLevel.DEBUG, v8, f0.b(..));
      L_9d:
        a.I(g.class, f0.b(..), h);
      L_a0:
        return;
      L_a1:
        Class.isInstance(..).b("sentry:typeCheckHint");
        Class.isInstance(..).b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_b7;
        if (if-eqz(f0.b(..))) goto L_b7;
        x2.c(SentryLevel.DEBUG, v8, f0.b(..));
      L_b7:
        a.I(g.class, f0.b(..), h);
      L_ba:
        throw f0.b(..);
    }

    public final n6 d(l6 p0) {
        if (if-eqz(p0)) goto L_57;
        if (if-eqz(B)) goto L_57;
        Double.parseDouble(B);
        Double.valueOf(Double.parseDouble(..), v2);
        a.H(Double.valueOf(..), 0);
        if (if-nez(a.H(..))) goto L_23;
        h.f(SentryLevel.ERROR, "Invalid sample rate parsed from TraceContext: %s", v2);
      L_23:
        if (if-eqz(L)) goto L_40;
        Double.parseDouble(L);
        Double.valueOf(Double.parseDouble(..), v3);
        a.H(Double.valueOf(..), "Invalid sample rate parsed from TraceContext: %s");
        if (if-eqz(a.H(..))) goto L_40;
        new n6(Boolean.TRUE, Double.valueOf(..), Double.valueOf(..), Boolean.FALSE, 0);
        return new n6(..);
      L_40:
        new n6(Boolean.TRUE, Double.valueOf(..));
        a.b(new n6(..));
        return a.b(..);
        a.b(..).f(SentryLevel.ERROR, "Unable to parse sample rate from TraceContext: %s", v0);
      L_57:
        new n6(Boolean.TRUE, 0);
        return new n6(..);
    }

    public final void e(c p0, f0 p1) {
        if (if-eqz(e)) goto L_1d;
        i.size();
      L_1d:
        i.iterator();
      L_22:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2e;
        Iterable.iterator(..).next();
      L_2e:
      L_2f:
        Integer.valueOf(0);
        h.f(SentryLevel.DEBUG, "Processing Envelope with %d item(s)", v0);
        i.iterator();
      L_43:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_289;
        Iterable.iterator(..).next();
        if (if-nez(a)) goto L_6e;
        Integer.valueOf(v9);
        h.f(SentryLevel.ERROR, "Item %d has no header", v4);
      L_6b:
      L_6e:
        SentryItemType.Event.equals(w);
        if (if-eqz(Object.equals(..))) goto L_14d;
        0.f();
        new ByteArrayInputStream(o4.f(..));
        new InputStreamReader(new ByteArrayInputStream(..), x2.i);
        new BufferedReader(new InputStreamReader(..));
        g.e(new BufferedReader(..), q4.class);
        if (if-nez(d1.e(..))) goto L_c1;
        Integer.valueOf(v9);
        h.f(SentryLevel.ERROR, "Item %d of type %s returned null by the parser.", v3);
      L_be:
      L_c1:
        if (if-eqz(i)) goto L_e9;
        d.startsWith("sentry.javascript");
        if (if-nez(String.startsWith(..))) goto L_df;
        d.startsWith("sentry.dart");
        if (if-nez(String.startsWith(..))) goto L_df;
        d.startsWith("sentry.dotnet");
        if (if-eqz(String.startsWith(..))) goto L_e9;
      L_df:
        p1.d(Boolean.TRUE, "sentry:isFromHybridSdk");
      L_e9:
        if (if-eqz(d)) goto L_10d;
        d.equals(d);
        if (if-nez(u.equals(..))) goto L_10d;
        Integer.valueOf(v9);
        h.f(SentryLevel.ERROR, "Item %d of has a different event id (%s) to the envelope header (%s)", v0);
        new BufferedReader(..).close();
      L_10d:
        e.v(v0, p1);
        Integer.valueOf(v9);
        h.f(SentryLevel.DEBUG, "Item %d is being captured.", v4);
        x2.f(p1);
        if (if-nez(x2.f(..))) goto L_133;
        h.f(SentryLevel.WARNING, "Timed out waiting for event id submission: %s", v0);
        new BufferedReader(..).close();
      L_133:
        new BufferedReader(..).close();
      L_138:
        new BufferedReader(..).close();
        SentryLevel.WARNING.addSuppressed(v0);
      L_140:
        throw SentryLevel.WARNING;
      L_144:
        h.d(SentryLevel.ERROR, d, v0);
      L_14d:
        SentryItemType.Transaction.equals(w);
        if (if-eqz(Object.equals(..))) goto L_209;
        d.f();
        new ByteArrayInputStream(o4.f(..));
        new InputStreamReader(new ByteArrayInputStream(..), SentryLevel.ERROR);
        new BufferedReader(new InputStreamReader(..));
        g.e(new BufferedReader(..), c0.class);
        if (if-nez(d1.e(..))) goto L_18d;
        Integer.valueOf(v9);
        h.f(SentryLevel.ERROR, "Item %d of type %s returned null by the parser.", v3);
      L_18b:
      L_18d:
        if (if-eqz(d)) goto L_1b3;
        d.equals(d);
        if (if-nez(u.equals(..))) goto L_1b3;
        Integer.valueOf(v9);
        h.f(SentryLevel.ERROR, "Item %d of has a different event id (%s) to the envelope header (%s)", v0);
        new BufferedReader(..).close();
      L_1b3:
        e.i();
        if (if-eqz(c.i(..))) goto L_1ca;
        e.i();
        x2.d(i);
        c.i(..).a(x2.d(..));
      L_1ca:
        e.y(v0, i, p1, 0);
        Integer.valueOf(v9);
        h.f(SentryLevel.DEBUG, "Item %d is being captured.", v4);
        x2.f(p1);
        if (if-nez(x2.f(..))) goto L_1f1;
        h.f(SentryLevel.WARNING, "Timed out waiting for event id submission: %s", v0);
        new BufferedReader(..).close();
      L_1f1:
        new BufferedReader(..).close();
      L_1f5:
        new BufferedReader(..).close();
        SentryLevel.WARNING.addSuppressed(v0);
      L_1fd:
        throw SentryLevel.WARNING;
      L_201:
        h.d(SentryLevel.ERROR, v4, v0);
      L_209:
        new c(d, e, d);
        e.k(new c(..), p1);
        SentryItemType.getItemType();
        Integer.valueOf(v9);
        h.f(SentryLevel.DEBUG, "%s item %d is being captured.", v4);
        x2.f(p1);
        if (if-nez(x2.f(..))) goto L_240;
        SentryItemType.getItemType();
        h.f(SentryLevel.WARNING, "Timed out waiting for item type submission: %s", v0);
      L_240:
        f0.b("sentry:typeCheckHint");
        if (if-eqz(v4)) goto L_262;
        f0.b(..).e();
        if (if-nez(j.e(..))) goto L_262;
        Integer.valueOf(v9);
        h.f(SentryLevel.WARNING, "Envelope had a failed capture at item %d. No more items will be sent.", v1);
      L_262:
        f0.b(SentryLevel.WARNING);
        f0.b(SentryLevel.WARNING);
        p0.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_6b;
        if (if-eqz(f0.b(..))) goto L_6b;
        new CountDownLatch(1);
        i = new CountDownLatch(..);
        d = 0;
        e = 0;
      L_283:
      L_289:
        return;
    }

    public final boolean f(f0 p0) {
        p0.b("sentry:typeCheckHint");
        if (if-eqz("sentry:typeCheckHint")) goto L_11;
        f0.b(..).d();
        return e.d(..);
      L_11:
        a.I(e.class, f0.b(..), h);
        return 1;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_214 (orig: x3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_214
package io.sentry;

public abstract class AppClass_214 /* orig: x3 */ {
    public abstract void d(v5 p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_215 (orig: x4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_215
package io.sentry;

public final class AppClass_215 /* orig: x4 */ {
    public static x4 c;
    public static final AutoClosableReentrantLock d;
    public static Boolean e;
    public static final AutoClosableReentrantLock f;
    public CopyOnWriteArraySet a;
    public CopyOnWriteArraySet b;

    static <clinit>() {
        new ReentrantLock();
        d = new ReentrantLock(..);
        e = 0;
        new ReentrantLock();
        f = new ReentrantLock(..);
        return;
    }

    public static x4 d() {
        if (if-nez(x4.c)) goto L_36;
        x4.d.a();
        if (if-nez(x4.c)) goto L_29;
        new Object();
        new CopyOnWriteArraySet();
        a = new CopyOnWriteArraySet(..);
        new CopyOnWriteArraySet();
        b = new CopyOnWriteArraySet(..);
        VarHandle.storeStoreFence();
        c = new Object(..);
      L_29:
        AutoClosableReentrantLock.a(..).close();
      L_2d:
        AutoClosableReentrantLock.a(..).close();
        new Object(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_35:
        throw new Object(..);
      L_36:
        return x4.c;
    }

    public final void a(String p0) {
        a.P(p0, "integration is required.");
        a.add(p0);
        return;
    }

    public final void b(String p0, String p1) {
        new v(p0, p1);
        b.add(new v(..));
        x4.f.a();
        e = 0;
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        0.addSuppressed(AutoClosableReentrantLock.a(..));
      L_20:
        throw 0;
    }

    public final boolean c(r0 p0) {
        if (if-eqz(x4.e)) goto L_d;
        x4.e.booleanValue();
        return Boolean.booleanValue(..);
      L_d:
        x4.f.a();
        b.iterator();
      L_1b:
        CopyOnWriteArraySet.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4c;
        CopyOnWriteArraySet.iterator(..).next();
        d.startsWith("maven:io.sentry:");
        if (if-eqz(String.startsWith(..))) goto L_1b;
        "8.30.0".equalsIgnoreCase(e);
        if (if-nez(String.equalsIgnoreCase(..))) goto L_1b;
        p0.f(SentryLevel.ERROR, "The Sentry SDK has been configured with mixed versions. Expected %s to match core SDK version %s but was %s", v5);
      L_4c:
        if (if-eqz(1)) goto L_64;
        p0.f(SentryLevel.ERROR, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", "8.30.0");
        p0.f(SentryLevel.ERROR, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", "8.30.0");
        p0.f(SentryLevel.ERROR, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", "8.30.0");
        p0.f(SentryLevel.ERROR, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", "8.30.0");
      L_64:
        Boolean.valueOf(1);
        e = Boolean.valueOf(..);
        AutoClosableReentrantLock.a(..).close();
        return 1;
      L_6e:
        AutoClosableReentrantLock.a(..).close();
        Boolean.valueOf(..).addSuppressed(p0);
      L_76:
        throw Boolean.valueOf(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_216 (orig: x5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_216
package io.sentry;

public final class AppClass_216 /* orig: x5 */ {
    public static final List s;
    public Double a;
    public Double b;
    public CopyOnWriteArraySet c;
    public CopyOnWriteArraySet d;
    public SentryReplayOptions$SentryReplayQuality e;
    public int f;
    public long g;
    public long h;
    public long i;
    public boolean j;
    public s k;
    public boolean l;
    public ScreenshotStrategyType m;
    public List n;
    public List o;
    public boolean p;
    public List q;
    public List r;

    static <clinit>() {
        Arrays.asList(v0);
        Collections.unmodifiableList(Arrays.asList(..));
        s = Collections.unmodifiableList(..);
        return;
    }

    public final List a() {
        return n;
    }

    public final List b() {
        return o;
    }

    public final List c() {
        return q;
    }

    public final List d() {
        return r;
    }

    public final Double e() {
        return b;
    }

    public final Double f() {
        return a;
    }

    public final boolean g() {
        return p;
    }

    public final void h(boolean p0) {
        l = p0;
        return;
    }

    public final void i(boolean p0) {
        p = p0;
        return;
    }

    public final void j(ArrayList p0) {
        new ArrayList(p0);
        Collections.unmodifiableList(new ArrayList(..));
        n = Collections.unmodifiableList(..);
        return;
    }

    public final void k(ArrayList p0) {
        new ArrayList(p0);
        Collections.unmodifiableList(new ArrayList(..));
        o = Collections.unmodifiableList(..);
        return;
    }

    public final void l(ArrayList p0) {
        new LinkedHashSet();
        new LinkedHashSet(..).addAll(x5.s);
        new LinkedHashSet(..).addAll(p0);
        new ArrayList(new LinkedHashSet(..));
        Collections.unmodifiableList(new ArrayList(..));
        q = Collections.unmodifiableList(..);
        return;
    }

    public final void m(ArrayList p0) {
        new LinkedHashSet();
        new LinkedHashSet(..).addAll(x5.s);
        new LinkedHashSet(..).addAll(p0);
        new ArrayList(new LinkedHashSet(..));
        Collections.unmodifiableList(new ArrayList(..));
        r = Collections.unmodifiableList(..);
        return;
    }

    public final void n(Double p0) {
        a.H(p0, 1);
        if (if-eqz(a.H(..))) goto L_a;
        b = p0;
        return;
      L_a:
        z92.t("The value ", p0, " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
        return;
    }

    public final void o(Double p0) {
        a.H(p0, 1);
        if (if-eqz(a.H(..))) goto L_a;
        a = p0;
        return;
      L_a:
        z92.t("The value ", p0, " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_217 (orig: y)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_217
package io.sentry;

public final class AppClass_217 /* orig: y */ {
    public static final Charset b;
    public d1 a;

    static <clinit>() {
        Charset.forName("UTF-8");
        b = Charset.forName(..);
        return;
    }

    public final c a(BufferedInputStream p0) {
        new ByteArrayOutputStream();
      L_11:
        p0.read(1024);
        if (if-lez(InputStream.read(..))) goto L_30;
      L_1a:
        if (if-ne(-1, -1)) goto L_2b;
        if (if-ge(0, InputStream.read(..))) goto L_2b;
        if (if-ne(v10, 10)) goto L_25;
      L_25:
      L_2b:
        new ByteArrayOutputStream(..).write(1024, 0, InputStream.read(..));
      L_30:
        new ByteArrayOutputStream(..).toByteArray();
        if (if-eqz(1024)) goto L_15a;
        if (if-eq(-1, -1)) goto L_152;
        new String(ByteArrayOutputStream.toByteArray(..), 0, -1, y.b);
        new StringReader(new String(..));
        a.e(new StringReader(..), i4.class);
        new StringReader(..).close();
        if (if-eqz(d1.e(..))) goto L_140;
        new ArrayList();
      L_57:
      L_58:
        if (if-ge(-1, InputStream.read(..))) goto L_63;
        if (if-ne(InputStream.read(..), 10)) goto L_60;
      L_60:
      L_63:
      L_64:
        if (if-eq(-1, -1)) goto L_120;
        new String(ByteArrayOutputStream.toByteArray(..), -1, InputStream.read(..), y.b);
        new StringReader(new String(..));
        a.e(new StringReader(..), p4.class);
        new StringReader(..).close();
        if (if-eqz(d1.e(..))) goto L_f6;
        d1.e(..).a();
        if (if-lez(p4.a(..))) goto L_f6;
        d1.e(..).a();
        if (if-gt(new String(..), v10)) goto L_c5;
        Arrays.copyOfRange(ByteArrayOutputStream.toByteArray(..), -1, new String(..));
        new Object();
        a = d1.e(..);
        c = Arrays.copyOfRange(..);
        b = 0;
        VarHandle.storeStoreFence();
        new ArrayList(..).add(new Object(..));
        if (if-ne(new String(..), 0)) goto L_ab;
      L_ab:
        if (if-ne(p4.a(..), 0)) goto L_57;
        if (if-ne(a, 10)) goto L_bd;
      L_b4:
        new c(d1.e(..), new ArrayList(..));
        new ByteArrayOutputStream(..).close();
        return new c(..);
      L_bd:
        new IllegalArgumentException("Envelope has invalid data following an item.");
        throw new IllegalArgumentException(..);
      L_c5:
        new StringBuilder();
        new StringBuilder(..).append("Invalid length for item at index '");
        new ArrayList(..).size();
        new StringBuilder(..).append(ArrayList.size(..));
        new StringBuilder(..).append("'. Item is '");
        new StringBuilder(..).append(new String(..));
        new StringBuilder(..).append("' bytes. There are '");
        new StringBuilder(..).append("Envelope has invalid data following an item.");
        new StringBuilder(..).append("' in the buffer.");
        new StringBuilder(..).toString();
        new IllegalArgumentException(StringBuilder.toString(..));
        throw new IllegalArgumentException(..);
      L_f6:
        new StringBuilder();
        new StringBuilder(..).append("Item header at index '");
        new ArrayList(..).size();
        new StringBuilder(..).append(ArrayList.size(..));
        new StringBuilder(..).append("' is null or empty.");
        new StringBuilder(..).toString();
        new IllegalArgumentException(StringBuilder.toString(..));
        throw new IllegalArgumentException(..);
        p4.a(..).close();
        new IllegalArgumentException(..).addSuppressed(StringBuilder.toString(..));
      L_11f:
        throw new IllegalArgumentException(..);
      L_120:
        new StringBuilder();
        new StringBuilder(..).append("Invalid envelope. Item at index '");
        new ArrayList(..).size();
        new StringBuilder(..).append(ArrayList.size(..));
        new StringBuilder(..).append("'. has no header delimiter.");
        new StringBuilder(..).toString();
        new IllegalArgumentException(StringBuilder.toString(..));
        throw new IllegalArgumentException(..);
      L_140:
        new IllegalArgumentException("Envelope header is null.");
        throw new IllegalArgumentException(..);
        new ArrayList(..).close();
        new IllegalArgumentException(..).addSuppressed("Envelope header is null.");
      L_151:
        throw new IllegalArgumentException(..);
      L_152:
        new IllegalArgumentException("Envelope contains no header.");
        throw new IllegalArgumentException(..);
      L_15a:
        new IllegalArgumentException("Empty stream.");
        throw new IllegalArgumentException(..);
      L_162:
        new ByteArrayOutputStream(..).close();
        new IllegalArgumentException(..).addSuppressed("Empty stream.");
      L_16a:
        throw new IllegalArgumentException(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_218 (orig: y0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_218
package io.sentry;

public abstract class AppClass_218 /* orig: y0 */ {
    public abstract void a(boolean p0) {
        // native or abstract
    }

    public abstract void b(long p0) {
        // native or abstract
    }

    public abstract f1 c() {
        // native or abstract
    }

    public abstract q0 clone() {
        // native or abstract
    }

    public abstract boolean d() {
        // native or abstract
    }

    public abstract void e(f0 p0) {
        // native or abstract
    }

    public abstract void f(String p0, String p1) {
        // native or abstract
    }

    public abstract void g() {
        // native or abstract
    }

    public abstract p h() {
        // native or abstract
    }

    public abstract void i() {
        // native or abstract
    }

    public abstract boolean isEnabled() {
        // native or abstract
    }

    public abstract void j(f p0, f0 p1) {
        // native or abstract
    }

    public abstract u k(c p0, f0 p1) {
        // native or abstract
    }

    public boolean l() {
        return 0;
    }

    public abstract v5 m() {
        // native or abstract
    }

    public abstract h1 n() {
        // native or abstract
    }

    public abstract void o(f p0) {
        // native or abstract
    }

    public abstract u p(b3 p0) {
        // native or abstract
    }

    public abstract a q() {
        // native or abstract
    }

    public abstract void r(o3 p0) {
        // native or abstract
    }

    public abstract a s() {
        // native or abstract
    }

    public abstract u t(w5 p0, f0 p1) {
        // native or abstract
    }

    public abstract u u(String p0, SentryLevel p1) {
        // native or abstract
    }

    public abstract u v(q4 p0, f0 p1) {
        // native or abstract
    }

    public abstract h1 w(o6 p0, p6 p1) {
        // native or abstract
    }

    public abstract u x(Throwable p0, f0 p1) {
        // native or abstract
    }

    public abstract u y(c0 p0, l6 p1, f0 p2, d3 p3) {
        // native or abstract
    }

    public abstract y0 z(String p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_219 (orig: y1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_219
package io.sentry;

public abstract class AppClass_219 /* orig: y1 */ {
    public abstract void serialize(w2 p0, r0 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_220 (orig: y2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_220
package io.sentry;

public final class AppClass_220 /* orig: y2 */ {
    public Double a;
    public Long b;
    public Long c;
    public long d;

}


// ============================================================
// CLASS: io.sentry.AppClass_221 (orig: y3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_221
package io.sentry;

public abstract class AppClass_221 /* orig: y3 */ {
    public static z0 a;
    public static y0 b;
    public static final n3 c;
    public static boolean d;
    public static final Charset e;
    public static final long f;
    public static final AutoClosableReentrantLock g;

    static <clinit>() {
        a = n2.a;
        b = l2.b;
        v5.empty();
        new n3(v5.empty(..));
        c = new n3(..);
        d = 0;
        Charset.forName("UTF-8");
        e = Charset.forName(..);
        System.currentTimeMillis();
        f = System.currentTimeMillis(..);
        new ReentrantLock();
        g = new ReentrantLock(..);
        return;
    }

    public static void a(f p0) {
        y3.e();
        y3.e(..).o(p0);
        return;
    }

    public static u b(q4 p0) {
        y3.e();
        y3.e(..).getClass();
        new f0();
        y3.e(..).v(p0, new f0(..));
        return y0.v(..);
    }

    public static u c(Throwable p0) {
        y3.e();
        y3.e(..).getClass();
        new f0();
        y3.e(..).x(p0, new f0(..));
        return y0.x(..);
    }

    public static void d() {
        y3.g.a();
        y3.e();
        b = l2.b;
        y3.a.close();
        y3.e(..).a(0);
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        y3.e(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_24:
        throw y3.e(..);
    }

    public static y0 e() {
        if (if-eqz(y3.d)) goto L_7;
        return y3.b;
      L_7:
        y3.a.get();
        if (if-eqz(z0.get(..))) goto L_17;
        z0.get(..).l();
        if (if-eqz(y0.l(..))) goto L_16;
      L_16:
        return z0.get(..);
      L_17:
        y3.b.z("getCurrentScopes");
        y3.a.a(y0.z(..));
        return y0.z(..);
    }

    public static f1 f() {
        if (if-eqz(y3.d)) goto L_11;
        if (if-eqz(g.a)) goto L_11;
        y3.e();
        y3.e(..).n();
        return y0.n(..);
      L_11:
        y3.e();
        y3.e(..).c();
        return y0.c(..);
    }

    public static void g(d p0, f p1) {
        b.getDeclaredConstructor(0);
        Class.getDeclaredConstructor(..).newInstance(0);
        p1.d(Constructor.newInstance(..));
        Constructor.newInstance(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", p1);
      L_1f:
        y3.g.a();
        Constructor.newInstance(..).getClass();
        Object.getClass(..).getName();
        Class.getName(..).equals("io.sentry.android.core.SentryAndroidOptions");
        if (if-nez(String.equals(..))) goto L_53;
        if (if-nez(g.a)) goto L_3e;
      L_3e:
        Constructor.newInstance(..).getClass();
        Object.getClass(..).getName();
        String.concat(Class.getName(..));
        new IllegalArgumentException(String.concat(..));
        throw new IllegalArgumentException(..);
      L_53:
        y3.l(String.concat(..));
        if (if-nez(y3.l(..))) goto L_5e;
      L_59:
        AutoClosableReentrantLock.a(..).close();
      L_5e:
        String.concat(..).isGlobalHubMode();
        if (if-eqz(v5.isGlobalHubMode(..))) goto L_6a;
        Boolean.booleanValue();
      L_6a:
      L_6b:
        String.concat(..).getLogger();
        String.valueOf(1);
        r0.f(SentryLevel.INFO, "GlobalHubMode: '%s'", v7);
        d = 1;
        String.concat(..).getFatalLogger();
        if (if-eqz(v5.getFatalLogger(..))) goto L_90;
        new Object();
        String.concat(..).setFatalLogger(new Object(..));
      L_90:
        y3.j();
        a.S(k, String.concat(..), y3.j(..));
        if (if-eqz(a.S(..))) goto L_249;
        y3.j();
        if (if-eqz(y3.j(..))) goto L_b2;
        String.concat(..).getLogger();
        r0.f(SentryLevel.WARNING, "Sentry has been already initialized. Previous configuration will be overwritten.", v8);
      L_b2:
        y3.e();
        y3.e(..).a(1);
        k = String.concat(..);
        String.concat(..).getMaxBreadcrumbs();
        n3.b(v5.getMaxBreadcrumbs(..));
        g = n3.b(..);
        g.iterator();
      L_cb:
        Collection.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_db;
        Collection.iterator(..).next();
        y3.c.j(Iterator.next(..), 0);
      L_db:
        new n3(String.concat(..));
        new n3(String.concat(..));
        new r3(new n3(..), new n3(..), y3.c);
        b = new r3(..);
        String.concat(..).isDebug();
        if (if-eqz(v5.isDebug(..))) goto L_102;
        String.concat(..).getLogger();
        if (if-eqz(v5.getLogger(..))) goto L_102;
        new Object();
        String.concat(..).setLogger(new Object(..));
      L_102:
        y3.i(String.concat(..));
        y3.a.a(y3.b);
        y3.h(String.concat(..));
        new le4(String.concat(..));
        t = new le4(..);
        String.concat(..).getExecutorService();
        b1.isClosed();
        if (if-eqz(b1.isClosed(..))) goto L_12f;
        new t4(String.concat(..));
        String.concat(..).setExecutorService(new t4(..));
        String.concat(..).getExecutorService();
        b1.g();
      L_12f:
        String.concat(..).getExecutorService();
        new v3(0);
        e = String.concat(..);
        VarHandle.storeStoreFence();
        b1.submit(new v3(..));
        String.concat(..).getLogger();
        r0.d(SentryLevel.DEBUG, "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?", v5.getExecutorService(..));
      L_14d:
        String.concat(..).getExecutorService();
        new b2(0);
        e = String.concat(..);
        VarHandle.storeStoreFence();
        b1.submit(new b2(..));
        String.concat(..).getLogger();
        r0.d(SentryLevel.DEBUG, "Failed to move previous session.", v5.getExecutorService(..));
      L_16b:
        String.concat(..).getIntegrations();
        List.iterator();
      L_173:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1a7;
        List.iterator(..).next();
        Iterator.next(..).K(String.concat(..));
        String.concat(..).getLogger();
        new StringBuilder();
        new StringBuilder(..).append("Failed to register the integration ");
        Iterator.next(..).getClass();
        Object.getClass(..).getName();
        new StringBuilder(..).append(Class.getName(..));
        new StringBuilder(..).toString();
        r0.d(SentryLevel.WARNING, StringBuilder.toString(..), SentryLevel.DEBUG);
      L_1a7:
        String.concat(..).getExecutorService();
        new v3(2);
        e = String.concat(..);
        VarHandle.storeStoreFence();
        b1.submit(new v3(..));
        String.concat(..).getLogger();
        r0.d(SentryLevel.DEBUG, "Failed to notify options observers.", v5.getExecutorService(..));
      L_1c6:
        String.concat(..).getExecutorService();
        new Object();
        d = String.concat(..);
        e = new IllegalArgumentException(..);
        VarHandle.storeStoreFence();
        b1.submit(new Object(..));
        String.concat(..).getLogger();
        r0.d(SentryLevel.DEBUG, "Failed to finalize previous session.", new IllegalArgumentException(..));
      L_1e6:
        String.concat(..).getExecutorService();
        new v3(1);
        e = String.concat(..);
        VarHandle.storeStoreFence();
        b1.submit(new v3(..));
        String.concat(..).getLogger();
        r0.d(SentryLevel.ERROR, "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?", v5.getExecutorService(..));
      L_204:
        String.concat(..).getLogger();
        String.concat(..).getOpenTelemetryMode();
        r0.f(SentryLevel.DEBUG, "Using openTelemetryMode %s", v3);
        String.concat(..).getLogger();
        String.concat(..).getSpanFactory();
        Object.getClass();
        Object.getClass(..).getName();
        r0.f(SentryLevel.DEBUG, "Using span factory %s", v3);
        String.concat(..).getLogger();
        y3.a.getClass();
        Object.getClass(..).getName();
        r0.f(SentryLevel.DEBUG, "Using scopes storage %s", v1);
      L_249:
        v5.getLogger();
        r0.f(SentryLevel.WARNING, "This init call has been ignored due to priority being too low.", v1);
      L_258:
        return;
      L_259:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(SentryLevel.WARNING);
      L_261:
        throw v5.getLogger(..);
    }

    public static void h(v5 p0) {
        p0.getLogger();
        p0.getDsn();
        r0.f(SentryLevel.INFO, "Initializing SDK with DSN: '%s'", v2);
        p0.getOutboxPath();
        if (if-eqz(v5.getOutboxPath(..))) goto L_31;
        new File(v5.getOutboxPath(..));
        p0.getRuntimeManager();
        new w3(0);
        e = new File(..);
        VarHandle.storeStoreFence();
        b.b(new w3(..));
      L_31:
        new File(..).f(v5.getRuntimeManager(..), "No outbox dir path is defined in options.", v4);
      L_38:
        p0.getCacheDirPath();
        if (if-eqz(v5.getCacheDirPath(..))) goto L_82;
        new File(v5.getCacheDirPath(..));
        p0.getRuntimeManager();
        new w3(1);
        e = new File(..);
        VarHandle.storeStoreFence();
        b.b(new w3(..));
        p0.getEnvelopeDiskCache();
        if (if-eqz(v5.getEnvelopeDiskCache(..))) goto L_82;
        p0.getCacheDirPath();
        p0.getMaxCacheItems();
        if (if-nez(v5.getCacheDirPath(..))) goto L_79;
        p0.getLogger();
        r0.f(SentryLevel.WARNING, "cacheDirPath is null, returning NoOpEnvelopeCache", v5);
      L_79:
        new c(p0, i.d, SentryLevel.WARNING);
      L_7f:
        p0.setEnvelopeDiskCache(new c(..));
      L_82:
        p0.getProfilingTracesDirPath();
        p0.isProfilingEnabled();
        if (if-nez(v5.isProfilingEnabled(..))) goto L_93;
        p0.isContinuousProfilingEnabled();
        if (if-eqz(v5.isContinuousProfilingEnabled(..))) goto L_c9;
      L_93:
        if (if-eqz(v5.getProfilingTracesDirPath(..))) goto L_c9;
        new File(v5.getProfilingTracesDirPath(..));
        p0.getRuntimeManager();
        new w3(2);
        e = new File(..);
        VarHandle.storeStoreFence();
        b.b(new w3(..));
        p0.getExecutorService();
        new a(1);
        e = new File(..);
        VarHandle.storeStoreFence();
        b1.submit(new a(..));
        p0.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?", v5.getExecutorService(..));
      L_c9:
        p0.getModulesLoader();
        p0.isSendModules();
        if (if-nez(v5.isSendModules(..))) goto L_d9;
        p0.setModulesLoader(e.a);
      L_d9:
        if (if-eqz(e.a)) goto L_138;
        p0.getLogger();
        c.class.getClassLoader();
        new d(v5.getLogger(..));
        Pattern.compile(".*/(.+)!/META-INF/MANIFEST.MF");
        e = Pattern.compile(..);
        Pattern.compile("(.*?)-(\\d+\\.\\d+.*).jar");
        f = Pattern.compile(..);
        a.e(Class.getClassLoader(..));
        g = a.e(..);
        VarHandle.storeStoreFence();
        p0.getLogger();
        f.class.getClassLoader();
        new f(v5.getLogger(..), 0);
        a.e(Class.getClassLoader(..));
        f = a.e(..);
        VarHandle.storeStoreFence();
        Arrays.asList(a.e(..));
        p0.getLogger();
        new f(v5.getLogger(..), 2);
        f = Arrays.asList(..);
        VarHandle.storeStoreFence();
        p0.setModulesLoader(new f(..));
      L_138:
        p0.getDebugMetaLoader();
        if (if-eqz(v5.getDebugMetaLoader(..))) goto L_15d;
        p0.getLogger();
        c.class.getClassLoader();
        new c(0);
        e = v5.getLogger(..);
        a.e(Class.getClassLoader(..));
        i = a.e(..);
        VarHandle.storeStoreFence();
        p0.setDebugMetaLoader(new c(..));
      L_15d:
        p0.getDebugMetaLoader();
        a.e();
        if (if-eqz(a.e(..))) goto L_2c5;
        p0.getBundleIds();
        Set.isEmpty();
        if (if-eqz(Set.isEmpty(..))) goto L_1ab;
        a.e(..).iterator();
      L_175:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1ab;
        List.iterator(..).next();
        Iterator.next(..).getProperty("io.sentry.bundle-ids");
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "Bundle IDs found: %s", v7);
        if (if-eqz(Properties.getProperty(..))) goto L_175;
        Properties.getProperty(..).split(",", -1);
      L_1a1:
        if (if-ge(0, ",")) goto L_175;
        p0.addBundleId("Bundle IDs found: %s");
      L_1ab:
        p0.getProguardUuid();
        if (if-nez(v5.getProguardUuid(..))) goto L_1db;
        a.e(..).iterator();
      L_1b5:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1db;
        List.iterator(..).next();
        Iterator.next(..).getProperty("io.sentry.ProguardUuids");
        if (if-eqz(Properties.getProperty(..))) goto L_1b5;
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "Proguard UUID found: %s", v6);
        p0.setProguardUuid(Properties.getProperty(..));
      L_1db:
        a.e(..).iterator();
      L_1df:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_213;
        List.iterator(..).next();
        Iterator.next(..).getProperty("io.sentry.build-tool");
        if (if-eqz(Properties.getProperty(..))) goto L_1df;
        Iterator.next(..).getProperty("io.sentry.build-tool-version");
        if (if-nez(Properties.getProperty(..))) goto L_1fd;
      L_1fd:
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "Build tool found: %s, version %s", v7);
        x4.d();
        x4.d(..).b(Properties.getProperty(..), "unknown");
      L_213:
        a.e(..).iterator();
      L_217:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2c5;
        List.iterator(..).next();
        Iterator.next(..).getProperty("io.sentry.distribution.org-slug");
        Iterator.next(..).getProperty("io.sentry.distribution.project-slug");
        Iterator.next(..).getProperty("io.sentry.distribution.auth-token");
        Iterator.next(..).getProperty("io.sentry.distribution.build-configuration");
        if (if-nez(Properties.getProperty(..))) goto L_243;
        if (if-nez(Properties.getProperty(..))) goto L_243;
        if (if-nez(Properties.getProperty(..))) goto L_243;
        if (if-eqz(Properties.getProperty(..))) goto L_217;
      L_243:
        p0.getDistribution();
        if (if-eqz(Properties.getProperty(..))) goto L_268;
        Properties.getProperty(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_268;
        b.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_268;
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "Distribution org slug found: %s", v9);
        b = Properties.getProperty(..);
      L_268:
        if (if-eqz(Properties.getProperty(..))) goto L_289;
        Properties.getProperty(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_289;
        c.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_289;
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "Distribution project slug found: %s", v8);
        c = Properties.getProperty(..);
      L_289:
        if (if-eqz(Properties.getProperty(..))) goto L_2a8;
        Properties.getProperty(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_2a8;
        a.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_2a8;
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "Distribution org auth token found", "Distribution project slug found: %s");
        a = Properties.getProperty(..);
      L_2a8:
        if (if-eqz(Properties.getProperty(..))) goto L_2c5;
        Properties.getProperty(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_2c5;
        if (if-nez(d)) goto L_2c5;
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "Distribution build configuration found: %s", v6);
        d = Properties.getProperty(..);
      L_2c5:
        p0.getThreadChecker();
        if (if-eqz(v5.getThreadChecker(..))) goto L_2d2;
        p0.setThreadChecker(c.b);
      L_2d2:
        p0.getPerformanceCollectors();
        List.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_2ed;
        new Object();
        Runtime.getRuntime();
        a = Runtime.getRuntime(..);
        VarHandle.storeStoreFence();
        p0.addPerformanceCollector(new Object(..));
      L_2ed:
        p0.isEnableBackpressureHandling();
        if (if-eqz(v5.isEnableBackpressureHandling(..))) goto L_323;
        if (if-nez(g.a)) goto L_323;
        p0.getBackpressureMonitor();
        if (if-eqz(v5.getBackpressureMonitor(..))) goto L_31c;
        new Object();
        i = 0;
        v = 0;
        new ReentrantLock();
        w = new ReentrantLock(..);
        d = p0;
        e = s3.a;
        VarHandle.storeStoreFence();
        p0.setBackpressureMonitor(new Object(..));
      L_31c:
        p0.getBackpressureMonitor();
        b.start();
      L_323:
        if (if-nez(g.a)) goto L_3c0;
        p0.isContinuousProfilingEnabled();
        if (if-eqz(v5.isContinuousProfilingEnabled(..))) goto L_3c0;
        p0.getContinuousProfiler();
        if (if-eqz(v5.getContinuousProfiler(..))) goto L_3c0;
        p0.getProfilingTracesDirPath();
        if (if-eqz(v5.getProfilingTracesDirPath(..))) goto L_33c;
      L_33c:
        System.getProperty("java.io.tmpdir");
        new File(System.getProperty(..), "sentry_profiling_traces");
        new File(..).mkdirs();
        if (if-nez(File.mkdirs(..))) goto L_360;
        new File(..).exists();
        if (if-eqz(File.exists(..))) goto L_356;
      L_356:
        new File(..).getAbsolutePath();
        l.i(File.getAbsolutePath(..), "Creating a fallback directory for profiling failed in ");
      L_360:
        File.getAbsolutePath(..).getAbsolutePath();
        p0.setProfilingTracesDirPath(File.getAbsolutePath(..));
      L_367:
        p0.getLogger();
        p0.getProfilingTracesHz();
        p0.getExecutorService();
        ServiceLoader.load(a.class);
        ServiceLoader.load(..).iterator();
        ServiceLoader.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_386;
        ServiceLoader.iterator(..).next();
      L_386:
      L_387:
        if (if-nez(0)) goto L_395;
        r0.f(SentryLevel.DEBUG, "No continuous profiler provider found, using NoOpContinuousProfiler", "Distribution build configuration found: %s");
      L_395:
        new ClassCastException();
        throw new ClassCastException(..);
      L_39b:
        r0.d(SentryLevel.ERROR, "Failed to load continuous profiler provider, using NoOpContinuousProfiler", new ClassCastException(..));
      L_3a2:
        p0.getLogger();
        r0.f(SentryLevel.WARNING, "Could not load profiler, profiling will be disabled. If you are using Spring or Spring Boot with the OTEL Agent profiler init will be retried.", "Failed to load continuous profiler provider, using NoOpContinuousProfiler");
        p0.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to create default profiling traces directory", v5.getLogger(..));
      L_3bc:
        p0.getContinuousProfiler();
      L_3c0:
        p0.getContinuousProfiler();
      L_3c3:
        if (if-nez(g.a)) goto L_41d;
        p0.isContinuousProfilingEnabled();
        if (if-eqz(v5.isContinuousProfilingEnabled(..))) goto L_41d;
        p0.getProfilerConverter();
        if (if-eqz(v5.getProfilerConverter(..))) goto L_41d;
        k.getLogger();
        ServiceLoader.load(b.class);
        ServiceLoader.load(..).iterator();
        ServiceLoader.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3f1;
        ServiceLoader.iterator(..).next();
      L_3f1:
        if (if-nez(Iterator.next(..))) goto L_3ff;
        r0.f(SentryLevel.DEBUG, "No profile converter provider found, using NoOpProfileConverter", Iterator.hasNext(..));
      L_3ff:
        new ClassCastException();
        throw new ClassCastException(..);
      L_405:
        r0.d(SentryLevel.ERROR, "Failed to load profile converter provider, using NoOpProfileConverter", new ClassCastException(..));
      L_40c:
        p0.getLogger();
        r0.f(SentryLevel.WARNING, "Could not load profile converter. If you are using Spring or Spring Boot with the OTEL Agent, profile converter init will be retried.", 0);
        p0.getProfilerConverter();
      L_41d:
        p0.getProfilerConverter();
      L_420:
        p0.getLogger();
        p0.isContinuousProfilingEnabled();
        Boolean.valueOf(v5.isContinuousProfilingEnabled(..));
        p0.getProfileLifecycle();
        r0.f(SentryLevel.INFO, "Continuous profiler is enabled %s mode: %s", v10);
        return;
    }

    public static void i(v5 p0) {
        if (if-eqz(g.a)) goto L_7;
      L_7:
        p0.getOpenTelemetryMode();
        SentryOpenTelemetryMode.AUTO.equals(v5.getOpenTelemetryMode(..));
        if (if-eqz(Object.equals(..))) goto L_64;
        i.f(i2.d, "io.sentry.opentelemetry.agent.AgentMarker");
        if (if-eqz(i.f(..))) goto L_2f;
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENT", 0);
        p0.setOpenTelemetryMode(SentryOpenTelemetryMode.AGENT);
      L_2f:
        i.f(i2.d, "io.sentry.opentelemetry.agent.AgentlessMarker");
        if (if-eqz(i.f(..))) goto L_4a;
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENTLESS", 0);
        p0.setOpenTelemetryMode(SentryOpenTelemetryMode.AGENTLESS);
      L_4a:
        i.f(i2.d, "io.sentry.opentelemetry.agent.AgentlessSpringMarker");
        if (if-eqz(i.f(..))) goto L_64;
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENTLESS_SPRING", 0);
        p0.setOpenTelemetryMode(SentryOpenTelemetryMode.AGENTLESS_SPRING);
      L_64:
        p0.getOpenTelemetryMode();
        if (if-ne(SentryOpenTelemetryMode.OFF, v5.getOpenTelemetryMode(..))) goto L_75;
        new s2(1);
        p0.setSpanFactory(new s2(..));
      L_75:
        y3.a.close();
        p0.getOpenTelemetryMode();
        if (if-ne(SentryOpenTelemetryMode.OFF, v5.getOpenTelemetryMode(..))) goto L_88;
        new Object();
        a = new Object(..);
      L_88:
        if (if-nez(g.a)) goto L_aa;
        i.f(new Object(..), "io.sentry.opentelemetry.OtelContextScopesStorage");
        if (if-eqz(i.f(..))) goto L_aa;
        i.k(new Object(..), "io.sentry.opentelemetry.OtelContextScopesStorage");
        if (if-eqz(i.k(..))) goto L_aa;
        i.k(..).getDeclaredConstructor(0);
        Class.getDeclaredConstructor(..).newInstance(0);
        if (if-eqz(Constructor.newInstance(..))) goto L_aa;
        if (if-eqz(0)) goto L_aa;
      L_aa:
        new Object();
      L_af:
        a = new Object(..);
      L_b1:
        if (if-nez(g.a)) goto L_14e;
        p0.getOpenTelemetryMode();
        SentryOpenTelemetryMode.OFF.equals(v5.getOpenTelemetryMode(..));
        if (if-eqz(Object.equals(..))) goto L_c4;
      L_c4:
        new ArrayList();
        if (if-eq(SentryOpenTelemetryMode.AGENT, Collections.EMPTY_LIST)) goto L_d3;
        if (if-ne(SentryOpenTelemetryMode.AGENTLESS_SPRING, Collections.EMPTY_LIST)) goto L_12d;
      L_d3:
        new ArrayList(..).add("auto.http.spring_jakarta.webmvc");
        new ArrayList(..).add("auto.http.spring.webmvc");
        new ArrayList(..).add("auto.http.spring7.webmvc");
        new ArrayList(..).add("auto.spring_jakarta.webflux");
        new ArrayList(..).add("auto.spring.webflux");
        new ArrayList(..).add("auto.spring7.webflux");
        new ArrayList(..).add("auto.db.jdbc");
        new ArrayList(..).add("auto.http.spring_jakarta.webclient");
        new ArrayList(..).add("auto.http.spring.webclient");
        new ArrayList(..).add("auto.http.spring7.webclient");
        new ArrayList(..).add("auto.http.spring_jakarta.restclient");
        new ArrayList(..).add("auto.http.spring.restclient");
        new ArrayList(..).add("auto.http.spring7.restclient");
        new ArrayList(..).add("auto.http.spring_jakarta.resttemplate");
        new ArrayList(..).add("auto.http.spring.resttemplate");
        new ArrayList(..).add("auto.http.spring7.resttemplate");
        new ArrayList(..).add("auto.http.openfeign");
        new ArrayList(..).add("auto.http.ktor-client");
      L_12d:
        if (if-ne(SentryOpenTelemetryMode.AGENT, Collections.EMPTY_LIST)) goto L_139;
        new ArrayList(..).add("auto.graphql.graphql");
        new ArrayList(..).add("auto.graphql.graphql22");
      L_139:
      L_13a:
        new ArrayList(..).iterator();
      L_13e:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_14e;
        List.iterator(..).next();
        p0.addIgnoredSpanOrigin(Iterator.next(..));
      L_14e:
        return;
    }

    public static boolean j() {
        y3.e();
        y3.e(..).isEnabled();
        return y0.isEnabled(..);
    }

    public static a k() {
        y3.e();
        y3.e(..).s();
        return y0.s(..);
    }

    public static boolean l(v5 p0) {
        p0.isEnableExternalConfiguration();
        if (if-eqz(v5.isEnableExternalConfiguration(..))) goto L_3f9;
        new Object();
        new ArrayList();
        System.getProperties();
        new e("sentry.", System.getProperties(..));
        new ArrayList(..).add(new e(..));
        new Object();
        new ArrayList(..).add(new Object(..));
        System.getProperty("sentry.properties.file");
        if (if-eqz(System.getProperty(..))) goto L_45;
        new bb7(System.getProperty(..), new Object(..), 1);
        new bb7(..).m();
        if (if-eqz(bb7.m(..))) goto L_45;
        new e(bb7.m(..));
        new ArrayList(..).add(new e(..));
      L_45:
        System.getenv("SENTRY_PROPERTIES_FILE");
        if (if-eqz(System.getenv(..))) goto L_60;
        new bb7(System.getenv(..), new Object(..), 1);
        new bb7(..).m();
        if (if-eqz(bb7.m(..))) goto L_60;
        new e(bb7.m(..));
        new ArrayList(..).add(new e(..));
      L_60:
        a.class.getClassLoader();
        a.e(Class.getClassLoader(..));
        a.e(..).getResourceAsStream("sentry.properties");
        if (if-eqz(ClassLoader.getResourceAsStream(..))) goto L_9c;
        new BufferedInputStream(ClassLoader.getResourceAsStream(..));
        new Properties();
        new Properties(..).load(new BufferedInputStream(..));
        new BufferedInputStream(..).close();
        ClassLoader.getResourceAsStream(..).close();
        new BufferedInputStream(..).close();
        new Properties(..).addSuppressed(new BufferedInputStream(..));
      L_92:
        throw new Properties(..);
      L_93:
        ClassLoader.getResourceAsStream(..).close();
        new BufferedInputStream(..).addSuppressed(ClassLoader.getResourceAsStream(..));
      L_9b:
        throw new BufferedInputStream(..);
      L_9c:
        if (if-eqz(ClassLoader.getResourceAsStream(..))) goto L_a1;
        ClassLoader.getResourceAsStream(..).close();
      L_a1:
      L_a3:
        new Object(..).b(SentryLevel.ERROR, ClassLoader.getResourceAsStream(..), "Failed to load Sentry configuration from classpath resource: %s", InputStream.close(..));
      L_af:
        if (if-eqz("Failed to load Sentry configuration from classpath resource: %s")) goto L_b9;
        new e("Failed to load Sentry configuration from classpath resource: %s");
        new ArrayList(..).add(new e(..));
      L_b9:
        new bb7("sentry.properties", new Object(..), 0);
        new bb7(..).m();
        if (if-eqz(bb7.m(..))) goto L_cc;
        new e(bb7.m(..));
        new ArrayList(..).add(new e(..));
      L_cc:
        new Object();
        a = new ArrayList(..);
        VarHandle.storeStoreFence();
        p0.getLogger();
        new Object();
        new ConcurrentHashMap();
        l = new ConcurrentHashMap(..);
        new CopyOnWriteArrayList();
        n = new CopyOnWriteArrayList(..);
        new CopyOnWriteArrayList();
        o = new CopyOnWriteArrayList(..);
        p = 0;
        new CopyOnWriteArrayList();
        q = new CopyOnWriteArrayList(..);
        new CopyOnWriteArraySet();
        t = new CopyOnWriteArraySet(..);
        new CopyOnWriteArraySet();
        x = new CopyOnWriteArraySet(..);
        VarHandle.storeStoreFence();
        new Object(..).getProperty("dsn");
        a = b.getProperty(..);
        new Object(..).getProperty("environment");
        b = b.getProperty(..);
        new Object(..).getProperty("release");
        c = b.getProperty(..);
        new Object(..).getProperty("dist");
        d = b.getProperty(..);
        new Object(..).getProperty("servername");
        e = b.getProperty(..);
        new Object(..).d("uncaught.handler.enabled");
        f = d.d(..);
        new Object(..).d("uncaught.handler.print-stacktrace");
        v = d.d(..);
        new Object(..).getProperty("traces-sample-rate");
        if (if-eqz(b.getProperty(..))) goto L_153;
        Double.valueOf(b.getProperty(..));
      L_153:
      L_154:
        i = 0;
        new Object(..).getProperty("profiles-sample-rate");
        if (if-eqz(b.getProperty(..))) goto L_163;
        Double.valueOf(b.getProperty(..));
      L_163:
      L_164:
        j = 0;
        new Object(..).d("debug");
        g = d.d(..);
        new Object(..).d("enable-deduplication");
        h = d.d(..);
        new Object(..).d("send-client-reports");
        w = d.d(..);
        new Object(..).d("force-init");
        K = d.d(..);
        new Object(..).getProperty("max-request-body-size");
        if (if-eqz(b.getProperty(..))) goto L_19a;
        b.getProperty(..).toUpperCase(Locale.ROOT);
        SentryOptions$RequestSize.valueOf(String.toUpperCase(..));
        k = SentryOptions$RequestSize.valueOf(..);
      L_19a:
        new Object(..).b();
        b.b(..).entrySet();
        ConcurrentHashMap.entrySet(..).iterator();
      L_1a8:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1c6;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        l.put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_1c6:
        new Object(..).getProperty("proxy.host");
        new Object(..).getProperty("proxy.user");
        new Object(..).getProperty("proxy.pass");
        new Object(..).getProperty("proxy.port");
        if (if-eqz(b.getProperty(..))) goto L_1e1;
      L_1e1:
      L_1e3:
        if (if-eqz(b.getProperty(..))) goto L_1f4;
        new Object();
        a = b.getProperty(..);
        b = "80";
        c = b.getProperty(..);
        d = b.getProperty(..);
        m = new Object(..);
      L_1f4:
        new Object(..).c("in-app-includes");
        d.c(..).iterator();
      L_1fe:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_210;
        List.iterator(..).next();
        o.add(Iterator.next(..));
      L_210:
        new Object(..).c("in-app-excludes");
        d.c(..).iterator();
      L_21a:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_22c;
        List.iterator(..).next();
        n.add(Iterator.next(..));
      L_22c:
        new Object(..).getProperty("trace-propagation-targets");
        if (if-eqz(b.getProperty(..))) goto L_239;
        new Object(..).c("trace-propagation-targets");
      L_239:
      L_23a:
        if (if-nez(0)) goto L_248;
        new Object(..).getProperty("tracing-origins");
        if (if-eqz(b.getProperty(..))) goto L_248;
        new Object(..).c("tracing-origins");
      L_248:
        if (if-eqz(d.c(..))) goto L_271;
        d.c(..).iterator();
      L_24e:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_271;
        List.iterator(..).next();
        if (if-nez(p)) goto L_265;
        new CopyOnWriteArrayList();
        p = new CopyOnWriteArrayList(..);
      L_265:
        Iterator.next(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_24e;
        p.add(Iterator.next(..));
      L_271:
        new Object(..).c("context-tags");
        d.c(..).iterator();
      L_27b:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_28d;
        List.iterator(..).next();
        q.add(Iterator.next(..));
      L_28d:
        new Object(..).getProperty("proguard-uuid");
        r = b.getProperty(..);
        new Object(..).c("bundle-ids");
        d.c(..).iterator();
      L_29f:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2b1;
        List.iterator(..).next();
        x.add(Iterator.next(..));
      L_2b1:
        new Object(..).a("idle-timeout");
        s = d.a(..);
        new Object(..).getProperty("ignored-errors");
        if (if-eqz(b.getProperty(..))) goto L_2cc;
        b.getProperty(..).split(",");
        Arrays.asList(String.split(..));
      L_2cc:
      L_2cd:
        u = 0;
        new Object(..).d("enabled");
        y = d.d(..);
        new Object(..).d("enable-pretty-serialization-output");
        z = d.d(..);
        new Object(..).d("send-modules");
        G = d.d(..);
        new Object(..).d("send-default-pii");
        H = d.d(..);
        new Object(..).getProperty("ignored-checkins");
        if (if-eqz(b.getProperty(..))) goto L_300;
        b.getProperty(..).split(",");
        Arrays.asList(String.split(..));
      L_300:
      L_301:
        E = 0;
        new Object(..).getProperty("ignored-transactions");
        if (if-eqz(b.getProperty(..))) goto L_314;
        b.getProperty(..).split(",");
        Arrays.asList(String.split(..));
      L_314:
      L_315:
        F = 0;
        new Object(..).d("enable-backpressure-handling");
        I = d.d(..);
        new Object(..).d("global-hub-mode");
        J = d.d(..);
        new Object(..).d("capture-open-telemetry-events");
        L = d.d(..);
        new Object(..).d("logs.enabled");
        B = d.d(..);
        new Object(..).d("metrics.enabled");
        C = d.d(..);
        new Object(..).c("ignored-exceptions-for-type");
        d.c(..).iterator();
      L_349:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_37f;
        List.iterator(..).next();
        Class.forName(Iterator.next(..));
        Throwable.class.isAssignableFrom(Class.forName(..));
        if (if-eqz(Class.isAssignableFrom(..))) goto L_367;
        t.add(Class.forName(..));
      L_367:
        r0.f(SentryLevel.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s does not extend Throwable", CopyOnWriteArraySet.add(..));
        r0.f(SentryLevel.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s class is not found", r0.f(..));
      L_37f:
        new Object(..).a("cron.default-checkin-margin");
        new Object(..).a("cron.default-max-runtime");
        new Object(..).getProperty("cron.default-timezone");
        new Object(..).a("cron.default-failure-issue-threshold");
        new Object(..).a("cron.default-recovery-threshold");
        if (if-nez(d.a(..))) goto L_3a7;
        if (if-nez(d.a(..))) goto L_3a7;
        if (if-nez(b.getProperty(..))) goto L_3a7;
        if (if-nez(d.a(..))) goto L_3a7;
        if (if-eqz(d.a(..))) goto L_3b8;
      L_3a7:
        new Object();
        a = d.a(..);
        b = d.a(..);
        c = b.getProperty(..);
        d = d.a(..);
        e = d.a(..);
        P = new Object(..);
      L_3b8:
        new Object(..).d("enable-spotlight");
        A = d.d(..);
        new Object(..).getProperty("spotlight-connection-url");
        D = b.getProperty(..);
        new Object(..).getProperty("profile-session-sample-rate");
        if (if-eqz(b.getProperty(..))) goto L_3d4;
        Double.valueOf(b.getProperty(..));
      L_3d4:
        M = Double.valueOf(..);
        new Object(..).getProperty("profiling-traces-dir-path");
        N = b.getProperty(..);
        new Object(..).getProperty("profile-lifecycle");
        if (if-eqz(b.getProperty(..))) goto L_3f6;
        b.getProperty(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_3f6;
        b.getProperty(..).toUpperCase();
        ProfileLifecycle.valueOf(String.toUpperCase(..));
        O = ProfileLifecycle.valueOf(..);
      L_3f6:
        p0.merge(new Object(..));
      L_3f9:
        p0.getDsn();
        p0.isEnabled();
        if (if-eqz(v5.isEnabled(..))) goto L_418;
        if (if-eqz(v5.getDsn(..))) goto L_40c;
        String.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_40c;
      L_40c:
        if (if-eqz(v5.getDsn(..))) goto L_412;
        p0.retrieveParsedDsn();
        return 1;
      L_412:
        ra0.j("DSN is required. Use empty string or set enabled to false in SentryOptions to disable SDK.");
        return 0;
      L_418:
        y3.d();
        return 0;
    }

    public static void m(String p0, String p1) {
        y3.e();
        y3.e(..).f(p0, p1);
        return;
    }

    public static void n(f0 p0) {
        y3.e();
        y3.e(..).e(p0);
        return;
    }

    public static h1 o(o6 p0, p6 p1) {
        y3.e();
        y3.e(..).w(p0, p1);
        return y0.w(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_222 (orig: y4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_222
package io.sentry;

public final class AppClass_222 /* orig: y4 */ {
    public ConcurrentHashMap A;
    public int d;
    public String e;
    public String i;
    public String v;
    public Long w;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_1a;
        p0.getClass();
        if (if-eq(y4.class, Object.getClass(..))) goto L_f;
      L_f:
        a.q(e, e);
        return a.q(..);
      L_1a:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v0);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("type");
        p0.v(d, v1);
        if (if-eqz(e)) goto L_1e;
        p0.q("address");
        p0.z(e);
      L_1e:
        if (if-eqz(i)) goto L_2c;
        p0.q("package_name");
        p0.z(i);
      L_2c:
        if (if-eqz(v)) goto L_3a;
        p0.q("class_name");
        p0.z(v);
      L_3a:
        if (if-eqz(w)) goto L_48;
        p0.q("thread_id");
        p0.y(w);
      L_48:
        if (if-eqz(A)) goto L_66;
        A.keySet();
        Map.keySet(..).iterator();
      L_54:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_66;
        Set.iterator(..).next();
        xp5.A(A, Iterator.next(..), p0, Iterator.next(..), p1);
      L_66:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_223 (orig: y5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_223
package io.sentry;

public final class AppClass_223 /* orig: y5 */ {
    public String d;
    public String e;

    public final c0 A(c0 p0, f0 p1) {
        y5.a(p0);
        return p0;
    }

    public final void a(d4 p0) {
        e.h();
        if (if-nez(c.h(..))) goto L_10;
        new Object();
        e.t(new Object(..));
      L_10:
        e.h();
        if (if-eqz(c.h(..))) goto L_26;
        if (if-nez(d)) goto L_26;
        if (if-nez(e)) goto L_26;
        d = e;
        e = d;
      L_26:
        return;
    }

    public final q4 w(q4 p0, f0 p1) {
        y5.a(p0);
        return p0;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_224 (orig: z)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_224
package io.sentry;

public final class AppClass_224 /* orig: z */ extends v {
    public y0 e;
    public d1 f;
    public r0 g;

    public static void c(z p0, File p1, g p2) {
        p2.a();
        if (if-nez(g.a(..))) goto L_3e;
        p1.delete();
        if (if-nez(File.delete(..))) goto L_2e;
        p1.getAbsolutePath();
        g.f(SentryLevel.ERROR, "Failed to delete '%s' %s", v2);
        p1.getAbsolutePath();
        g.b(SentryLevel.ERROR, SentryLevel.ERROR, "Failed to delete '%s' %s", v6);
      L_2e:
        p1.getAbsolutePath();
        g.f(SentryLevel.DEBUG, "Deleted file %s.", v5);
        return;
      L_3e:
        File.getAbsolutePath();
        g.f(SentryLevel.INFO, "File not deleted since retry was marked. %s.", v5);
        return;
    }

    public final boolean a(String p0) {
        p0.endsWith(".envelope");
        return String.endsWith(..);
    }

    public final void b(File p0, f0 p1) {
        p0.isFile();
        if (if-nez(File.isFile(..))) goto L_1c;
        p0.getAbsolutePath();
        g.f(SentryLevel.DEBUG, "'%s' is not a file.", v9);
        return;
      L_1c:
        File.getName();
        File.getName(..).endsWith(".envelope");
        if (if-nez(String.endsWith(..))) goto L_38;
        File.getAbsolutePath();
        g.f(SentryLevel.DEBUG, "File '%s' doesn't match extension expected.", v9);
        return;
      L_38:
        File.getParentFile();
        File.getParentFile(..).canWrite();
        if (if-nez(File.canWrite(..))) goto L_52;
        File.getAbsolutePath();
        g.f(SentryLevel.WARNING, "File '%s' cannot be deleted so it will not be processed.", v9);
        return;
      L_52:
        new FileInputStream(v9);
        new BufferedInputStream(new FileInputStream(..));
        f.c(new BufferedInputStream(..));
        if (if-nez(d1.c(..))) goto L_77;
        File.getAbsolutePath();
        g.f(SentryLevel.ERROR, "Failed to deserialize cached envelope %s", v7);
      L_77:
        e.k(SentryLevel.ERROR, "File '%s' cannot be deleted so it will not be processed.");
      L_7c:
        f0.b("sentry:typeCheckHint");
        f0.b("sentry:typeCheckHint");
        e.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_a0;
        if (if-eqz(f0.b(..))) goto L_a0;
        f0.b(..).d();
        if (if-nez(e.d(..))) goto L_a3;
        g.f(SentryLevel.WARNING, "Timed out waiting for envelope submission.", Class.isInstance(..));
      L_a0:
        a.I(SentryLevel.WARNING, "Timed out waiting for envelope submission.", g);
      L_a3:
        new BufferedInputStream(..).close();
        f0.b("sentry:typeCheckHint");
        f0.b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_bc;
        if (if-eqz(f0.b(..))) goto L_bc;
        z.c(SentryLevel.WARNING, v9, f0.b(..));
        return;
      L_bc:
        a.I(g.class, f0.b(..), g);
        return;
      L_c7:
        new BufferedInputStream(..).close();
        SentryLevel.WARNING.addSuppressed(new BufferedInputStream(..));
      L_cf:
        throw SentryLevel.WARNING;
      L_d0:
        File.getAbsolutePath();
        g.b(SentryLevel.ERROR, new BufferedInputStream(..), "Failed to capture cached envelope %s", v7);
        Class.isInstance(..).b("sentry:typeCheckHint");
        Class.isInstance(..).b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_104;
        if (if-eqz(f0.b(..))) goto L_104;
        f0.b(..).c(f0.b(..));
        File.getAbsolutePath();
        g.b(SentryLevel.INFO, new BufferedInputStream(..), "File '%s' won't retry.", v6);
      L_104:
        a.I(g.class, "File '%s' won't retry.", g);
      L_107:
        Class.isInstance(..).b("sentry:typeCheckHint");
        Class.isInstance(..).b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_11d;
        if (if-eqz(f0.b(..))) goto L_11d;
      L_117:
        z.c(SentryLevel.WARNING, v9, f0.b(..));
      L_11d:
        a.I(g.class, f0.b(..), g);
      L_123:
        File.getAbsolutePath();
        g.b(SentryLevel.ERROR, f0.b(..), "I/O on file '%s' failed.", v6);
        Class.isInstance(..).b("sentry:typeCheckHint");
        Class.isInstance(..).b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_11d;
        if (if-eqz(f0.b(..))) goto L_11d;
      L_143:
        File.getAbsolutePath();
        g.b(SentryLevel.ERROR, f0.b(..), "File '%s' cannot be found.", v6);
        Class.isInstance(..).b("sentry:typeCheckHint");
        Class.isInstance(..).b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_11d;
        if (if-eqz(f0.b(..))) goto L_11d;
      L_163:
        return;
      L_164:
        Class.isInstance(..).b("sentry:typeCheckHint");
        Class.isInstance(..).b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_17a;
        if (if-eqz(f0.b(..))) goto L_17a;
        z.c(SentryLevel.WARNING, v9, f0.b(..));
      L_17a:
        a.I(g.class, f0.b(..), g);
      L_17d:
        throw f0.b(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_225 (orig: z0)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_225
package io.sentry;

public abstract class AppClass_225 /* orig: z0 */ {
    public abstract c1 a(y0 p0) {
        // native or abstract
    }

    public abstract void close() {
        // native or abstract
    }

    public abstract y0 get() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_226 (orig: z1)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_226
package io.sentry;

public final class AppClass_226 /* orig: z1 */ {
    public static final Charset c;
    public final v5 a;
    public final HashMap b;

    static <clinit>() {
        Charset.forName("UTF-8");
        c = Charset.forName(..);
        return;
    }

    public z1(v5 p0) {
        new Object();
        a = p0;
        new HashMap();
        b = new HashMap(..);
        new a(4);
        new HashMap(..).put(a.class, new a(..));
        new e(0);
        new HashMap(..).put(f.class, new e(..));
        new a(5);
        new HashMap(..).put(b.class, new a(..));
        new a(6);
        new HashMap(..).put(c.class, new a(..));
        new a(7);
        new HashMap(..).put(DebugImage.class, new a(..));
        new a(8);
        new HashMap(..).put(d.class, new a(..));
        new a(9);
        new HashMap(..).put(e.class, new a(..));
        new a(10);
        new HashMap(..).put(Device$DeviceOrientation.class, new a(..));
        new a(12);
        new HashMap(..).put(h.class, new a(..));
        new a(14);
        new HashMap(..).put(j.class, new a(..));
        new a(29);
        new HashMap(..).put(SentryStackTrace$InstructionAddressAdjustment.class, new a(..));
        new a(15);
        new HashMap(..).put(k.class, new a(..));
        new a(16);
        new HashMap(..).put(l.class, new a(..));
        new a(17);
        new HashMap(..).put(m.class, new a(..));
        new a(18);
        new HashMap(..).put(n.class, new a(..));
        new e(1);
        new HashMap(..).put(b3.class, new e(..));
        new e(2);
        new HashMap(..).put(c3.class, new e(..));
        new e(3);
        new HashMap(..).put(d3.class, new e(..));
        new e(4);
        new HashMap(..).put(e3.class, new e(..));
        new a(2);
        new HashMap(..).put(a.class, new a(..));
        new a(3);
        new HashMap(..).put(b.class, new a(..));
        new a(19);
        new HashMap(..).put(o.class, new a(..));
        new e(5);
        new HashMap(..).put(i3.class, new e(..));
        new a0(9);
        new HashMap(..).put(a.class, new a0(..));
        new a0(10);
        new HashMap(..).put(RRWebEventType.class, new a0(..));
        new a0(12);
        new HashMap(..).put(d.class, new a0(..));
        new a0(14);
        new HashMap(..).put(f.class, new a0(..));
        new a0(16);
        new HashMap(..).put(g.class, new a0(..));
        new a0(17);
        new HashMap(..).put(i.class, new a0(..));
        new a0(18);
        new HashMap(..).put(j.class, new a0(..));
        new a(20);
        new HashMap(..).put(r.class, new a(..));
        new a(21);
        new HashMap(..).put(s.class, new a(..));
        new e(7);
        new HashMap(..).put(i4.class, new e(..));
        new e(8);
        new HashMap(..).put(p4.class, new e(..));
        new e(9);
        new HashMap(..).put(q4.class, new e(..));
        new a(22);
        new HashMap(..).put(t.class, new a(..));
        new e(10);
        new HashMap(..).put(SentryItemType.class, new e(..));
        new e(11);
        new HashMap(..).put(SentryLevel.class, new e(..));
        new e(12);
        new HashMap(..).put(y4.class, new e(..));
        new e(15);
        new HashMap(..).put(b5.class, new e(..));
        new e(18);
        new HashMap(..).put(e5.class, new e(..));
        new a(24);
        new HashMap(..).put(v.class, new a(..));
        new a(25);
        new HashMap(..).put(w.class, new a(..));
        new e(19);
        new HashMap(..).put(w5.class, new e(..));
        new a(26);
        new HashMap(..).put(x.class, new a(..));
        new a(27);
        new HashMap(..).put(y.class, new a(..));
        new a(28);
        new HashMap(..).put(z.class, new a(..));
        new e(6);
        new HashMap(..).put(z3.class, new e(..));
        new a0(0);
        new HashMap(..).put(b0.class, new a0(..));
        new a0(1);
        new HashMap(..).put(c0.class, new a0(..));
        new e(21);
        new HashMap(..).put(f6.class, new e(..));
        new e(22);
        new HashMap(..).put(h6.class, new e(..));
        new e(23);
        new HashMap(..).put(k6.class, new e(..));
        new e(24);
        new HashMap(..).put(SpanStatus.class, new e(..));
        new a0(2);
        new HashMap(..).put(f0.class, new a0(..));
        new a(13);
        new HashMap(..).put(i.class, new a(..));
        new e(26);
        new HashMap(..).put(r6.class, new e(..));
        new a(0);
        new HashMap(..).put(b.class, new a(..));
        new a0(4);
        new HashMap(..).put(h0.class, new a0(..));
        new a0(3);
        new HashMap(..).put(g0.class, new a0(..));
        return;
    }

    public final void a(Writer p0, Object p1) {
        a.P(p1, "The entity is required.");
        a.getLogger();
        r0.h(SentryLevel.DEBUG);
        if (if-eqz(r0.h(..))) goto L_28;
        a.isEnablePrettySerializationOutput();
        z1.f(p1, v5.isEnablePrettySerializationOutput(..));
        a.getLogger();
        r0.f(SentryLevel.DEBUG, "Serializing object: %s", v4);
      L_28:
        a.getMaxDepth();
        new c(p0, v5.getMaxDepth(..));
        a.getLogger();
        i.l(new c(..), v5.getLogger(..), p1);
        p0.flush();
        return;
    }

    public final String b(ConcurrentHashMap p0) {
        z1.f(p0, 0);
        return z1.f(..);
    }

    public final c c(BufferedInputStream p0) {
        a.getEnvelopeReader();
        p0.a(p0);
        return p0.a(..);
        p0.a(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error deserializing envelope.", p0);
        return 0;
    }

    public final void d(c p0, OutputStream p1) {
        a.P(p0, "The SentryEnvelope object is required.");
        new BufferedOutputStream(p1);
        new OutputStreamWriter(new BufferedOutputStream(..), z1.c);
        new BufferedWriter(new OutputStreamWriter(..));
        a.getMaxDepth();
        new c(new BufferedWriter(..), v5.getMaxDepth(..));
        a.getLogger();
        e.serialize(new c(..), v5.getLogger(..));
        new BufferedWriter(..).write("\n");
        i.iterator();
      L_39:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_77;
        Iterable.iterator(..).next();
        Iterator.next(..).f();
        a.getMaxDepth();
        new c(new BufferedWriter(..), v5.getMaxDepth(..));
        a.getLogger();
        a.serialize(new c(..), v5.getLogger(..));
        new BufferedWriter(..).write("\n");
        new BufferedWriter(..).flush();
        p1.write(o4.f(..));
        new BufferedWriter(..).write("\n");
        a.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to create envelope item. Dropping it.", a);
      L_77:
        new BufferedWriter(..).flush();
        return;
      L_7b:
        new BufferedWriter(..).flush();
        throw a;
    }

    public final Object e(Reader p0, Class p1) {
        new x1(p0);
        b.get(p1);
        if (if-eqz(HashMap.get(..))) goto L_26;
        a.getLogger();
        HashMap.get(..).a(new x1(..), v5.getLogger(..));
        p1.cast(n1.a(..));
      L_1e:
        new x1(..).close();
        return Class.cast(..);
      L_26:
        p1.isArray();
        if (if-nez(Class.isArray(..))) goto L_49;
        Collection.class.isAssignableFrom(p1);
        if (if-nez(Class.isAssignableFrom(..))) goto L_49;
        String.class.isAssignableFrom(p1);
        if (if-nez(Class.isAssignableFrom(..))) goto L_49;
        Map.class.isAssignableFrom(p1);
        if (if-eqz(Class.isAssignableFrom(..))) goto L_45;
      L_45:
        new x1(..).close();
        return 0;
      L_49:
        new x1(..).I0();
      L_4e:
        new x1(..).close();
        x1.I0(..).addSuppressed(v5.getLogger(..));
      L_56:
        throw x1.I0(..);
      L_57:
        a.getLogger();
        r0.d(SentryLevel.ERROR, "Error when deserializing", x1.I0(..));
        return 0;
    }

    public final String f(Object p0, boolean p1) {
        new StringWriter();
        a.getMaxDepth();
        new c(new StringWriter(..), v5.getMaxDepth(..));
        if (if-eqz(p1)) goto L_17;
        new c(..).t("\t");
      L_17:
        a.getLogger();
        i.l(new c(..), v5.getLogger(..), p0);
        new StringWriter(..).toString();
        return StringWriter.toString(..);
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_227 (orig: z2)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_227
package io.sentry;

public final class AppClass_227 /* orig: z2 */ {
    public static final Charset i;
    public v5 d;
    public s3 e;

    static <clinit>() {
        Charset.forName("UTF-8");
        i = Charset.forName(..);
        return;
    }

    public final Date a(File p0) {
        new FileInputStream(p0);
        new InputStreamReader(new FileInputStream(..), z2.i);
        new BufferedReader(new InputStreamReader(..));
        new BufferedReader(..).readLine();
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Crash marker file has %s timestamp.", v4);
        a.x(BufferedReader.readLine(..));
        new BufferedReader(..).close();
        return a.x(..);
        new BufferedReader(..).close();
        a.x(..).addSuppressed(new BufferedReader(..));
      L_3b:
        throw a.x(..);
      L_3c:
        d.getLogger();
        r0.b(SentryLevel.ERROR, a.x(..), "Error converting the crash timestamp.", 0);
      L_4b:
        v5.getLogger();
        r0.d(SentryLevel.ERROR, "Error reading the crash marker file.", a.x(..));
      L_56:
        return 0;
    }

    public final void run() {
        d.getCacheDirPath();
        if (if-nez(v5.getCacheDirPath(..))) goto L_17;
        d.getLogger();
        r0.f(SentryLevel.INFO, "Cache dir is not set, not finalizing the previous session.", 0);
        return;
      L_17:
        SentryLevel.INFO.isEnableAutoSessionTracking();
        if (if-nez(v5.isEnableAutoSessionTracking(..))) goto L_2b;
        SentryLevel.INFO.getLogger();
        r0.f(SentryLevel.DEBUG, "Session tracking is disabled, bailing from previous session finalizer.", 0);
        return;
      L_2b:
        SentryLevel.DEBUG.getEnvelopeDiskCache();
        if (if-eqz(v4)) goto L_49;
        c.h();
        if (if-nez(c.h(..))) goto L_49;
        SentryLevel.DEBUG.getLogger();
        r0.f(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file in session finalizer.", 0);
        return;
      L_49:
        new File("Timed out waiting to flush previous session to its own file in session finalizer.", "previous_session.json");
        SentryLevel.WARNING.getSerializer();
        new File(..).exists();
        if (if-eqz(File.exists(..))) goto L_159;
        SentryLevel.WARNING.getLogger();
        r0.f(SentryLevel.WARNING, "Current session is not ended, we'd need to end it.", v7);
        new FileInputStream(new File(..));
        new InputStreamReader(new FileInputStream(..), z2.i);
        new BufferedReader(new InputStreamReader(..));
        d1.e(new BufferedReader(..), f6.class);
        if (if-nez(d1.e(..))) goto L_9c;
        SentryLevel.WARNING.getLogger();
        new File(..).getAbsolutePath();
        r0.f(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", v6);
      L_9c:
        SentryLevel.WARNING.getCacheDirPath();
        new File(v5.getCacheDirPath(..), ".sentry-native/last_crash");
        if (if-ne(B, Session$State.Crashed)) goto L_c9;
        b.a();
        a = 0;
        AutoClosableReentrantLock.a(..).close();
        f4.c.a();
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(SentryLevel.ERROR);
      L_c8:
        throw v5.getLogger(..);
      L_c9:
        new File(..).exists();
        if (if-eqz(File.exists(..))) goto L_e8;
        SentryLevel.WARNING.getLogger();
        r0.f(SentryLevel.INFO, "Crash marker file exists, last Session is gonna be Crashed.", v12);
        z2.a(new File(..));
        f6.d(AutoClosableReentrantLock.a(..), 0, 1, 0);
        f6.b(z2.a(..));
      L_e8:
        if (if-nez(R)) goto L_f3;
        a.v();
        f6.b(a.v(..));
      L_f3:
        new File(..).exists();
        if (if-eqz(File.exists(..))) goto L_112;
        new File(..).delete();
        if (if-nez(File.delete(..))) goto L_112;
        SentryLevel.WARNING.getLogger();
        new File(..).getAbsolutePath();
        r0.f(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", v6);
      L_112:
        SentryLevel.WARNING.getSdkVersion();
        o4.d(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.");
        new c(0, v5.getSdkVersion(..), o4.d(..));
        e.getClass();
        new f0();
        e.k(new c(..), new f0(..));
      L_12c:
        new BufferedReader(..).close();
      L_132:
        new BufferedReader(..).close();
        e.addSuppressed(new f0(..));
      L_13a:
        throw e;
      L_13b:
        SentryLevel.WARNING.getLogger();
        r0.d(SentryLevel.ERROR, "Error processing previous session.", e);
      L_146:
        new File(..).delete();
        if (if-nez(File.delete(..))) goto L_159;
        SentryLevel.WARNING.getLogger();
        r0.f(SentryLevel.WARNING, "Failed to delete the previous session file.", 0);
      L_159:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_228 (orig: z3)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_228
package io.sentry;

public final class AppClass_228 /* orig: z3 */ {
    public boolean A;
    public boolean B;
    public int L;
    public boolean M;
    public boolean N;
    public boolean O;
    public ProfileLifecycle P;
    public ConcurrentHashMap Q;
    public boolean d;
    public Double e;
    public boolean i;
    public Double v;
    public String w;

    public z3(v5 p0, n6 p1) {
        new Object();
        a.booleanValue();
        i = Boolean.booleanValue(..);
        v = b;
        d.booleanValue();
        d = Boolean.booleanValue(..);
        e = e;
        p0.getInternalTracesSampler();
        h.a();
        h.a(..).c();
        a.getProfileSessionSampleRate();
        if (if-eqz(v5.getProfileSessionSampleRate(..))) goto L_39;
        Double.doubleValue();
        if (if-ltz(v5.getProfileSessionSampleRate(..))) goto L_39;
      L_39:
      L_3a:
        M = 0;
        p0.getProfilingTracesDirPath();
        w = v5.getProfilingTracesDirPath(..);
        p0.isProfilingEnabled();
        A = v5.isProfilingEnabled(..);
        p0.isContinuousProfilingEnabled();
        B = v5.isContinuousProfilingEnabled(..);
        p0.getProfileLifecycle();
        P = v5.getProfileLifecycle(..);
        p0.getProfilingTracesHz();
        L = v5.getProfilingTracesHz(..);
        p0.isEnableAppStartProfiling();
        N = v5.isEnableAppStartProfiling(..);
        p0.isStartProfilerOnAppStart();
        O = v5.isStartProfilerOnAppStart(..);
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("profile_sampled");
        Boolean.valueOf(d);
        p0.w(p1, Boolean.valueOf(..));
        p0.q("profile_sample_rate");
        p0.w(p1, e);
        p0.q("continuous_profile_sampled");
        Boolean.valueOf(M);
        p0.w(p1, Boolean.valueOf(..));
        p0.q("trace_sampled");
        Boolean.valueOf(i);
        p0.w(p1, Boolean.valueOf(..));
        p0.q("trace_sample_rate");
        p0.w(p1, v);
        p0.q("profiling_traces_dir_path");
        p0.w(p1, w);
        p0.q("is_profiling_enabled");
        Boolean.valueOf(A);
        p0.w(p1, Boolean.valueOf(..));
        p0.q("is_continuous_profiling_enabled");
        Boolean.valueOf(B);
        p0.w(p1, Boolean.valueOf(..));
        p0.q("profile_lifecycle");
        P.name();
        p0.w(p1, Enum.name(..));
        p0.q("profiling_traces_hz");
        Integer.valueOf(L);
        p0.w(p1, Integer.valueOf(..));
        p0.q("is_enable_app_start_profiling");
        Boolean.valueOf(N);
        p0.w(p1, Boolean.valueOf(..));
        p0.q("is_start_profiler_on_app_start");
        Boolean.valueOf(O);
        p0.w(p1, Boolean.valueOf(..));
        if (if-eqz(Q)) goto L_bf;
        Q.keySet();
        Map.keySet(..).iterator();
      L_ad:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_bf;
        Set.iterator(..).next();
        xp5.A(Q, Iterator.next(..), p0, Iterator.next(..), p1);
      L_bf:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_229 (orig: z4)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_229
package io.sentry;

public final class AppClass_229 /* orig: z4 */ {
    public Map A;
    public HashMap B;
    public final u d;
    public final Double e;
    public final String i;
    public final SentryLogLevel v;
    public Integer w;

    public z4(u p0, Double p1, String p2, SentryLogLevel p3) {
        new Object();
        d = p0;
        e = p1;
        i = p2;
        v = p3;
        return;
    }

    public final void a(String p0, a5 p1) {
        if (if-nez(A)) goto L_b;
        new HashMap();
        A = new HashMap(..);
      L_b:
        A.put(p0, p1);
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("timestamp");
        a.o(e);
        p0.w(p1, a.o(..));
        p0.q("trace_id");
        p0.w(p1, d);
        p0.q("body");
        p0.z(i);
        p0.q("level");
        p0.w(p1, v);
        if (if-eqz(w)) goto L_3f;
        p0.q("severity_number");
        p0.w(p1, w);
      L_3f:
        if (if-eqz(A)) goto L_4d;
        p0.q("attributes");
        p0.w(p1, A);
      L_4d:
        if (if-eqz(B)) goto L_6b;
        B.keySet();
        Map.keySet(..).iterator();
      L_59:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6b;
        Set.iterator(..).next();
        xp5.z(B, Iterator.next(..), p0, Iterator.next(..), p1);
      L_6b:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.AppClass_230 (orig: z5)
// ============================================================
// Original DEX symbol: io.sentry.AppClass_230
package io.sentry;

public final class AppClass_230 /* orig: z5 */ {
    public final u a;
    public final k6 b;
    public final Boolean c;

    static <clinit>() {
        Pattern.compile("^[ \\t]*([0-9a-f]{32})-([0-9a-f]{16})(-[01])?[ \\t]*$", 2);
        return;
    }

    public z5(u p0, k6 p1, Boolean p2) {
        new Object();
        a = p0;
        b = p1;
        c = p2;
        return;
    }

    public final String a() {
        if (if-eqz(c)) goto L_2e;
        c.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_13;
      L_13:
      L_15:
        new StringBuilder();
        new StringBuilder(..).append(a);
        new StringBuilder(..).append("-");
        new StringBuilder(..).append(b);
        new StringBuilder(..).append("-");
        new StringBuilder(..).append("0");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_2e:
        new StringBuilder();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append("-");
        new StringBuilder(..).append(b);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.sentry.IConnectionStatusProvider$ConnectionStatus
// ============================================================
package io.sentry;

public final class IConnectionStatusProvider$ConnectionStatus extends Enum {
    private static final IConnectionStatusProvider$ConnectionStatus[] $VALUES;
    public static final IConnectionStatusProvider$ConnectionStatus CONNECTED;
    public static final IConnectionStatusProvider$ConnectionStatus DISCONNECTED;
    public static final IConnectionStatusProvider$ConnectionStatus NO_PERMISSION;
    public static final IConnectionStatusProvider$ConnectionStatus UNKNOWN;

    private static IConnectionStatusProvider$ConnectionStatus[] $values() {
        return v0;
    }

    static <clinit>() {
        new IConnectionStatusProvider$ConnectionStatus("UNKNOWN", 0);
        UNKNOWN = new IConnectionStatusProvider$ConnectionStatus(..);
        new IConnectionStatusProvider$ConnectionStatus("CONNECTED", 1);
        CONNECTED = new IConnectionStatusProvider$ConnectionStatus(..);
        new IConnectionStatusProvider$ConnectionStatus("DISCONNECTED", 2);
        DISCONNECTED = new IConnectionStatusProvider$ConnectionStatus(..);
        new IConnectionStatusProvider$ConnectionStatus("NO_PERMISSION", 3);
        NO_PERMISSION = new IConnectionStatusProvider$ConnectionStatus(..);
        IConnectionStatusProvider$ConnectionStatus.$values();
        $VALUES = IConnectionStatusProvider$ConnectionStatus.$values(..);
        return;
    }

    private IConnectionStatusProvider$ConnectionStatus(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static IConnectionStatusProvider$ConnectionStatus valueOf(String p0) {
        Enum.valueOf(IConnectionStatusProvider$ConnectionStatus.class, p0);
        return Enum.valueOf(..);
    }

    public static IConnectionStatusProvider$ConnectionStatus[] values() {
        IConnectionStatusProvider$ConnectionStatus[].clone();
        return IConnectionStatusProvider$ConnectionStatus[].clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.MeasurementUnit$Duration
// ============================================================
package io.sentry;

public final class MeasurementUnit$Duration extends Enum {
    private static final MeasurementUnit$Duration[] $VALUES;
    public static final MeasurementUnit$Duration DAY;
    public static final MeasurementUnit$Duration HOUR;
    public static final MeasurementUnit$Duration MICROSECOND;
    public static final MeasurementUnit$Duration MILLISECOND;
    public static final MeasurementUnit$Duration MINUTE;
    public static final MeasurementUnit$Duration NANOSECOND;
    public static final MeasurementUnit$Duration SECOND;
    public static final MeasurementUnit$Duration WEEK;

    private static MeasurementUnit$Duration[] $values() {
        return v0;
    }

    static <clinit>() {
        new MeasurementUnit$Duration("NANOSECOND", 0);
        NANOSECOND = new MeasurementUnit$Duration(..);
        new MeasurementUnit$Duration("MICROSECOND", 1);
        MICROSECOND = new MeasurementUnit$Duration(..);
        new MeasurementUnit$Duration("MILLISECOND", 2);
        MILLISECOND = new MeasurementUnit$Duration(..);
        new MeasurementUnit$Duration("SECOND", 3);
        SECOND = new MeasurementUnit$Duration(..);
        new MeasurementUnit$Duration("MINUTE", 4);
        MINUTE = new MeasurementUnit$Duration(..);
        new MeasurementUnit$Duration("HOUR", 5);
        HOUR = new MeasurementUnit$Duration(..);
        new MeasurementUnit$Duration("DAY", 6);
        DAY = new MeasurementUnit$Duration(..);
        new MeasurementUnit$Duration("WEEK", 7);
        WEEK = new MeasurementUnit$Duration(..);
        MeasurementUnit$Duration.$values();
        $VALUES = MeasurementUnit$Duration.$values(..);
        return;
    }

    private MeasurementUnit$Duration(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static MeasurementUnit$Duration valueOf(String p0) {
        Enum.valueOf(MeasurementUnit$Duration.class, p0);
        return Enum.valueOf(..);
    }

    public static MeasurementUnit$Duration[] values() {
        MeasurementUnit$Duration.$VALUES.clone();
        return MeasurementUnit$Duration[].clone(..);
    }

    public String apiName() {
        Enum.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        return String.toLowerCase(..);
    }

}


// ============================================================
// CLASS: io.sentry.SentryOptions$RequestSize
// ============================================================
package io.sentry;

public final class SentryOptions$RequestSize extends Enum {
    private static final SentryOptions$RequestSize[] $VALUES;
    public static final SentryOptions$RequestSize ALWAYS;
    public static final SentryOptions$RequestSize MEDIUM;
    public static final SentryOptions$RequestSize NONE;
    public static final SentryOptions$RequestSize SMALL;

    private static SentryOptions$RequestSize[] $values() {
        return v0;
    }

    static <clinit>() {
        new SentryOptions$RequestSize("NONE", 0);
        NONE = new SentryOptions$RequestSize(..);
        new SentryOptions$RequestSize("SMALL", 1);
        SMALL = new SentryOptions$RequestSize(..);
        new SentryOptions$RequestSize("MEDIUM", 2);
        MEDIUM = new SentryOptions$RequestSize(..);
        new SentryOptions$RequestSize("ALWAYS", 3);
        ALWAYS = new SentryOptions$RequestSize(..);
        SentryOptions$RequestSize.$values();
        $VALUES = SentryOptions$RequestSize.$values(..);
        return;
    }

    private SentryOptions$RequestSize(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static SentryOptions$RequestSize valueOf(String p0) {
        Enum.valueOf(SentryOptions$RequestSize.class, p0);
        return Enum.valueOf(..);
    }

    public static SentryOptions$RequestSize[] values() {
        SentryOptions$RequestSize.$VALUES.clone();
        return SentryOptions$RequestSize[].clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.SentryReplayEvent$ReplayType
// ============================================================
package io.sentry;

public final class SentryReplayEvent$ReplayType extends Enum {
    private static final SentryReplayEvent$ReplayType[] $VALUES;
    public static final SentryReplayEvent$ReplayType BUFFER;
    public static final SentryReplayEvent$ReplayType SESSION;

    private static SentryReplayEvent$ReplayType[] $values() {
        return v0;
    }

    static <clinit>() {
        new SentryReplayEvent$ReplayType("SESSION", 0);
        SESSION = new SentryReplayEvent$ReplayType(..);
        new SentryReplayEvent$ReplayType("BUFFER", 1);
        BUFFER = new SentryReplayEvent$ReplayType(..);
        SentryReplayEvent$ReplayType.$values();
        $VALUES = SentryReplayEvent$ReplayType.$values(..);
        return;
    }

    private SentryReplayEvent$ReplayType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static SentryReplayEvent$ReplayType valueOf(String p0) {
        Enum.valueOf(SentryReplayEvent$ReplayType.class, p0);
        return Enum.valueOf(..);
    }

    public static SentryReplayEvent$ReplayType[] values() {
        SentryReplayEvent$ReplayType.$VALUES.clone();
        return SentryReplayEvent$ReplayType[].clone(..);
    }

    public void serialize(w2 p0, r0 p1) {
        Enum.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        p0.z(String.toLowerCase(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.SentryReplayOptions$SentryReplayQuality
// ============================================================
package io.sentry;

public final class SentryReplayOptions$SentryReplayQuality extends Enum {
    private static final SentryReplayOptions$SentryReplayQuality[] $VALUES;
    public static final SentryReplayOptions$SentryReplayQuality HIGH;
    public static final SentryReplayOptions$SentryReplayQuality LOW;
    public static final SentryReplayOptions$SentryReplayQuality MEDIUM;
    public final int bitRate;
    public final int screenshotQuality;
    public final float sizeScale;

    private static SentryReplayOptions$SentryReplayQuality[] $values() {
        return v0;
    }

    static <clinit>() {
        new SentryReplayOptions$SentryReplayQuality("LOW", 0, 1061997773, 50000, 10);
        LOW = new SentryReplayOptions$SentryReplayQuality(..);
        new SentryReplayOptions$SentryReplayQuality("MEDIUM", 1, 1.0f, 75000, 30);
        MEDIUM = new SentryReplayOptions$SentryReplayQuality(..);
        new SentryReplayOptions$SentryReplayQuality("HIGH", 2, 1.0f, 100000, 50);
        HIGH = new SentryReplayOptions$SentryReplayQuality(..);
        SentryReplayOptions$SentryReplayQuality.$values();
        $VALUES = SentryReplayOptions$SentryReplayQuality.$values(..);
        return;
    }

    private SentryReplayOptions$SentryReplayQuality(String p0, int p1, float p2, int p3, int p4) {
        new Enum(p0, p1);
        sizeScale = p2;
        bitRate = p3;
        screenshotQuality = p4;
        return;
    }

    public static SentryReplayOptions$SentryReplayQuality valueOf(String p0) {
        Enum.valueOf(SentryReplayOptions$SentryReplayQuality.class, p0);
        return Enum.valueOf(..);
    }

    public static SentryReplayOptions$SentryReplayQuality[] values() {
        SentryReplayOptions$SentryReplayQuality[].clone();
        return SentryReplayOptions$SentryReplayQuality[].clone(..);
    }

    public String serializedName() {
        Enum.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        return String.toLowerCase(..);
    }

}


// ============================================================
// CLASS: io.sentry.Session$State
// ============================================================
package io.sentry;

public final class Session$State extends Enum {
    private static final Session$State[] $VALUES;
    public static final Session$State Abnormal;
    public static final Session$State Crashed;
    public static final Session$State Exited;
    public static final Session$State Ok;

    private static Session$State[] $values() {
        return v0;
    }

    static <clinit>() {
        new Session$State("Ok", 0);
        Ok = new Session$State(..);
        new Session$State("Exited", 1);
        Exited = new Session$State(..);
        new Session$State("Crashed", 2);
        Crashed = new Session$State(..);
        new Session$State("Abnormal", 3);
        Abnormal = new Session$State(..);
        Session$State.$values();
        $VALUES = Session$State.$values(..);
        return;
    }

    private Session$State(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static Session$State valueOf(String p0) {
        Enum.valueOf(Session$State.class, p0);
        return Enum.valueOf(..);
    }

    public static Session$State[] values() {
        Session$State.$VALUES.clone();
        return Session$State[].clone(..);
    }

}

