// Package bundle: io.customer.messagingpush.config (1 classes)

// ============================================================
// CLASS: io.customer.messagingpush.config.PushClickBehavior
// ============================================================
package io.customer.messagingpush.config;

public final class PushClickBehavior extends Enum {
    private static final qm1 $ENTRIES;
    private static final PushClickBehavior[] $VALUES;
    public static final PushClickBehavior ACTIVITY_NO_FLAGS;
    public static final PushClickBehavior ACTIVITY_PREVENT_RESTART;
    public static final PushClickBehavior RESET_TASK_STACK;

    private static final PushClickBehavior[] $values() {
        return v0;
    }

    static <clinit>() {
        new PushClickBehavior("RESET_TASK_STACK", 0);
        RESET_TASK_STACK = new PushClickBehavior(..);
        new PushClickBehavior("ACTIVITY_PREVENT_RESTART", 1);
        ACTIVITY_PREVENT_RESTART = new PushClickBehavior(..);
        new PushClickBehavior("ACTIVITY_NO_FLAGS", 2);
        ACTIVITY_NO_FLAGS = new PushClickBehavior(..);
        PushClickBehavior.$values();
        $VALUES = PushClickBehavior.$values(..);
        a.a(PushClickBehavior.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private PushClickBehavior(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return PushClickBehavior.$ENTRIES;
    }

    public static PushClickBehavior valueOf(String p0) {
        Enum.valueOf(PushClickBehavior.class, p0);
        return Enum.valueOf(..);
    }

    public static PushClickBehavior[] values() {
        PushClickBehavior.$VALUES.clone();
        return Object.clone(..);
    }

}

