// Package bundle: io.github.jan.supabase.logging (1 classes)

// ============================================================
// CLASS: io.github.jan.supabase.logging.LogLevel
// ============================================================
package io.github.jan.supabase.logging;

public final class LogLevel extends Enum {
    public static final LogLevel d;
    public static final LogLevel e;
    public static final LogLevel i;
    public static final LogLevel[] v;

    static <clinit>() {
        new Enum("DEBUG", 0);
        d = new Enum(..);
        new Enum("INFO", 1);
        e = new Enum(..);
        new Enum("WARNING", 2);
        new Enum("ERROR", 3);
        i = new Enum(..);
        new Enum("NONE", 4);
        v = Enum.<init>(..);
        a.a(Enum.<init>(..));
        return;
    }

    public static LogLevel valueOf(String p0) {
        Enum.valueOf(LogLevel.class, p0);
        return Enum.valueOf(..);
    }

    public static LogLevel[] values() {
        LogLevel.v.clone();
        return Object.clone(..);
    }

}

