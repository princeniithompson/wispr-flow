// Package bundle: io.sentry.android.core.internal.tombstone (59 classes)

// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_538 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_538
package io.sentry.android.core.internal.tombstone;

public final class AppClass_538 /* orig: a */ {
    public final InputStream d;
    public final HashMap e;

    public a(InputStream p0) {
        new Object();
        new HashMap();
        e = new HashMap(..);
        d = p0;
        new HashMap(..).put("SIGILL", "IllegalInstruction");
        new HashMap(..).put("SIGTRAP", "Trap");
        new HashMap(..).put("SIGABRT", "Abort");
        new HashMap(..).put("SIGBUS", "BusError");
        new HashMap(..).put("SIGFPE", "FloatingPointException");
        new HashMap(..).put("SIGSEGV", "Segfault");
        return;
    }

    public final void close() {
        d.close();
        return;
    }

    public final q4 e() {
        TombstoneProtos$Tombstone.parseFrom(d);
        new q4();
        Y = SentryLevel.FATAL;
        L = "native";
        new Object();
        TombstoneProtos$Tombstone.getSignalInfo();
        TombstoneProtos$Tombstone.getCommandLineList();
        String.join(" ", TombstoneProtos$Tombstone.getCommandLineList(..));
        TombstoneProtos$Tombstone.hasSignalInfo();
        if (if-eqz(TombstoneProtos$Tombstone.hasSignalInfo(..))) goto L_95;
        TombstoneProtos$Tombstone.getAbortMessage();
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_43;
        String.concat(": ");
      L_43:
      L_45:
        TombstoneProtos$Signal.getName();
        TombstoneProtos$Signal.getNumber();
        TombstoneProtos$Signal.getCodeName();
        TombstoneProtos$Signal.getCode();
        TombstoneProtos$Tombstone.getPid();
        new StringBuilder();
        new StringBuilder(..).append("");
        new StringBuilder(..).append("Fatal signal ");
        new StringBuilder(..).append(TombstoneProtos$Signal.getName(..));
        new StringBuilder(..).append(" (");
        new StringBuilder(..).append(TombstoneProtos$Signal.getNumber(..));
        new StringBuilder(..).append("), ");
        new StringBuilder(..).append(TombstoneProtos$Signal.getCodeName(..));
        new StringBuilder(..).append(" (");
        new StringBuilder(..).append(TombstoneProtos$Signal.getCode(..));
        new StringBuilder(..).append("), pid = ");
        new StringBuilder(..).append(TombstoneProtos$Tombstone.getPid(..));
        new StringBuilder(..).append(" (");
        new StringBuilder(..).append(String.join(..));
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        d = StringBuilder.toString(..);
      L_95:
        TombstoneProtos$Tombstone.getPid();
        new StringBuilder("Fatal exit pid = ");
        new StringBuilder(..).append(TombstoneProtos$Tombstone.getPid(..));
        new StringBuilder(..).append(" (");
        new StringBuilder(..).append(String.join(..));
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        d = StringBuilder.toString(..);
      L_b4:
        U = new Object(..);
        new ArrayList();
        TombstoneProtos$Tombstone.getMemoryMappingsList();
        List.iterator();
      L_c3:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_131;
        List.iterator(..).next();
        Iterator.next(..).getBuildId();
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_c3;
        Iterator.next(..).getMappingName();
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_c3;
        Iterator.next(..).getExecute();
        if (if-nez(TombstoneProtos$MemoryMapping.getExecute(..))) goto L_ec;
      L_ec:
        new DebugImage();
        Iterator.next(..).getBuildId();
        new DebugImage(..).setCodeId(TombstoneProtos$MemoryMapping.getBuildId(..));
        Iterator.next(..).getMappingName();
        new DebugImage(..).setCodeFile(TombstoneProtos$MemoryMapping.getMappingName(..));
        a.d(TombstoneProtos$MemoryMapping.getBuildId(..));
        if (if-eqz(a.d(..))) goto L_106;
      L_106:
        new DebugImage(..).setDebugId(a.d(..));
        Iterator.next(..).getBeginAddress();
        Long.valueOf(TombstoneProtos$MemoryMapping.getBeginAddress(..), a.d(..));
        String.format("0x%x", v7);
        new DebugImage(..).setImageAddr(String.format(..));
        Iterator.next(..).getEndAddress();
        Iterator.next(..).getBeginAddress();
        new DebugImage(..).setImageSize(TombstoneProtos$MemoryMapping.getEndAddress(..), a.d(..));
        new DebugImage(..).setType("elf");
        new ArrayList(..).add(new DebugImage(..));
      L_131:
        new Object();
        new ArrayList(new ArrayList(..));
        e = new ArrayList(..);
        R = new Object(..);
        new Object();
        TombstoneProtos$Tombstone.hasSignalInfo();
        if (if-eqz(TombstoneProtos$Tombstone.hasSignalInfo(..))) goto L_1ad;
        TombstoneProtos$Tombstone.getSignalInfo();
        TombstoneProtos$Signal.getName();
        d = TombstoneProtos$Signal.getName(..);
        TombstoneProtos$Signal.getName();
        e.get(TombstoneProtos$Signal.getName(..));
        e = HashMap.get(..);
        new Object();
        d = "signalhandler";
        v = Boolean.FALSE;
        B = Boolean.TRUE;
        new HashMap();
        TombstoneProtos$Signal.getNumber();
        Integer.valueOf(TombstoneProtos$Signal.getNumber(..));
        new HashMap(..).put("number", Integer.valueOf(..));
        TombstoneProtos$Signal.getName();
        new HashMap(..).put("name", TombstoneProtos$Signal.getName(..));
        TombstoneProtos$Signal.getCode();
        Integer.valueOf(TombstoneProtos$Signal.getCode(..));
        new HashMap(..).put("code", Integer.valueOf(..));
        TombstoneProtos$Signal.getCodeName();
        new HashMap(..).put("code_name", TombstoneProtos$Signal.getCodeName(..));
        new HashMap(new HashMap(..));
        w = new HashMap(..);
        A = new Object(..);
      L_1ad:
        TombstoneProtos$Tombstone.getTid();
        Long.valueOf(new HashMap(..), new HashMap(..));
        v = Long.valueOf(..);
        new ArrayList(1);
        new ArrayList(..).add(new Object(..));
        new w1(new ArrayList(..));
        X = new w1(..);
        new q4(..).d();
        Objects.requireNonNull(q4.d(..));
        q4.d(..).get(0);
        new ArrayList();
        TombstoneProtos$Tombstone.getThreadsMap();
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_1e7:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2aa;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        new Object();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).intValue();
        Long.valueOf(TombstoneProtos$Signal.getNumber(..), TombstoneProtos$Signal.getCodeName(..));
        d = Long.valueOf(..);
        Map$Entry.getValue(..).getName();
        i = TombstoneProtos$Thread.getName(..);
        new ArrayList();
        Map$Entry.getValue(..).getCurrentBacktraceList();
        List.iterator();
      L_222:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_255;
        List.iterator(..).next();
        new Object();
        Iterator.next(..).getFileName();
        P = TombstoneProtos$BacktraceFrame.getFileName(..);
        Iterator.next(..).getFunctionName();
        w = TombstoneProtos$BacktraceFrame.getFunctionName(..);
        Iterator.next(..).getPc();
        Long.valueOf(TombstoneProtos$BacktraceFrame.getPc(..), v13);
        String.format(String.format(..), v10);
        U = String.format(..);
        new ArrayList(..).add(0, new Object(..));
      L_255:
        new Object();
        d = new ArrayList(..);
        v = SentryStackTrace$InstructionAddressAdjustment.NONE;
        new HashMap();
        Map$Entry.getValue(..).getRegistersList();
        List.iterator();
      L_26d:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_291;
        List.iterator(..).next();
        Iterator.next(..).getName();
        Iterator.next(..).getU64();
        Long.valueOf(TombstoneProtos$Register.getU64(..), v14);
        String.format(String.format(..), v11);
        new HashMap(..).put(TombstoneProtos$Register.getName(..), String.format(..));
      L_291:
        e = new HashMap(..);
        M = new Object(..);
        TombstoneProtos$Tombstone.getTid();
        Map$Entry.getValue(..).getId();
        if (if-ne(TombstoneProtos$Tombstone.getTid(..), TombstoneProtos$Thread.getId(..))) goto L_2a5;
        w = Boolean.TRUE;
        w = new Object(..);
      L_2a5:
        new ArrayList(..).add(new Object(..));
      L_2aa:
        new w1(new ArrayList(..));
        W = new w1(..);
        return new q4(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_539 (orig: a0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_539
package io.sentry.android.core.internal.tombstone;

public final class AppClass_539 /* orig: a0 */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_540 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_540
package io.sentry.android.core.internal.tombstone;

public final class AppClass_540 /* orig: b */ {
    public final tq2 findValueByNumber(int p0) {
        TombstoneProtos$Architecture.forNumber(p0);
        return TombstoneProtos$Architecture.forNumber(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_541 (orig: b0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_541
package io.sentry.android.core.internal.tombstone;

public abstract class AppClass_541 /* orig: b0 */ {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_542 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_542
package io.sentry.android.core.internal.tombstone;

public final class AppClass_542 /* orig: c */ {
    public static final c a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final boolean isInRange(int p0) {
        TombstoneProtos$Architecture.forNumber(p0);
        if (if-eqz(TombstoneProtos$Architecture.forNumber(..))) goto L_8;
        return 1;
      L_8:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_543 (orig: c0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_543
package io.sentry.android.core.internal.tombstone;

public final class AppClass_543 /* orig: c0 */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_544 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_544
package io.sentry.android.core.internal.tombstone;

public final class AppClass_544 /* orig: d */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_545 (orig: d0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_545
package io.sentry.android.core.internal.tombstone;

public final class AppClass_545 /* orig: d0 */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_546 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_546
package io.sentry.android.core.internal.tombstone;

public final class AppClass_546 /* orig: e */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_547 (orig: e0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_547
package io.sentry.android.core.internal.tombstone;

public final class AppClass_547 /* orig: e0 */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_548 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_548
package io.sentry.android.core.internal.tombstone;

public abstract class AppClass_548 /* orig: f */ {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_549 (orig: f0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_549
package io.sentry.android.core.internal.tombstone;

public abstract class AppClass_549 /* orig: f0 */ {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_550 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_550
package io.sentry.android.core.internal.tombstone;

public final class AppClass_550 /* orig: g */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_551 (orig: g0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_551
package io.sentry.android.core.internal.tombstone;

public final class AppClass_551 /* orig: g0 */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_552 (orig: h)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_552
package io.sentry.android.core.internal.tombstone;

public abstract class AppClass_552 /* orig: h */ {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_553 (orig: h0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_553
package io.sentry.android.core.internal.tombstone;

public final class AppClass_553 /* orig: h0 */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_554 (orig: i)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_554
package io.sentry.android.core.internal.tombstone;

public final class AppClass_554 /* orig: i */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_555 (orig: i0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_555
package io.sentry.android.core.internal.tombstone;

public abstract class AppClass_555 /* orig: i0 */ {
    public static final hm3 a;

    static <clinit>() {
        Integer.valueOf(0);
        TombstoneProtos$Thread.getDefaultInstance();
        hm3.b(WireFormat$FieldType.B, Integer.valueOf(..), WireFormat$FieldType.A, TombstoneProtos$Thread.getDefaultInstance(..));
        a = hm3.b(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_556 (orig: j)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_556
package io.sentry.android.core.internal.tombstone;

public abstract class AppClass_556 /* orig: j */ {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_557 (orig: j0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_557
package io.sentry.android.core.internal.tombstone;

public abstract class AppClass_557 /* orig: j0 */ {
    public static final hm3 a;

    static <clinit>() {
        Integer.valueOf(0);
        TombstoneProtos$Thread.getDefaultInstance();
        hm3.b(WireFormat$FieldType.B, Integer.valueOf(..), WireFormat$FieldType.A, TombstoneProtos$Thread.getDefaultInstance(..));
        a = hm3.b(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_558 (orig: k)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_558
package io.sentry.android.core.internal.tombstone;

public final class AppClass_558 /* orig: k */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_559 (orig: l)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_559
package io.sentry.android.core.internal.tombstone;

public abstract class AppClass_559 /* orig: l */ {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_560 (orig: m)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_560
package io.sentry.android.core.internal.tombstone;

public final class AppClass_560 /* orig: m */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_561 (orig: n)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_561
package io.sentry.android.core.internal.tombstone;

public final class AppClass_561 /* orig: n */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_562 (orig: o)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_562
package io.sentry.android.core.internal.tombstone;

public abstract class AppClass_562 /* orig: o */ {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_563 (orig: p)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_563
package io.sentry.android.core.internal.tombstone;

public final class AppClass_563 /* orig: p */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_564 (orig: q)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_564
package io.sentry.android.core.internal.tombstone;

public abstract class AppClass_564 /* orig: q */ {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_565 (orig: r)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_565
package io.sentry.android.core.internal.tombstone;

public final class AppClass_565 /* orig: r */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_566 (orig: s)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_566
package io.sentry.android.core.internal.tombstone;

public abstract class AppClass_566 /* orig: s */ {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_567 (orig: t)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_567
package io.sentry.android.core.internal.tombstone;

public final class AppClass_567 /* orig: t */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_568 (orig: u)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_568
package io.sentry.android.core.internal.tombstone;

public final class AppClass_568 /* orig: u */ {
    public final tq2 findValueByNumber(int p0) {
        TombstoneProtos$MemoryError$Tool.forNumber(p0);
        return TombstoneProtos$MemoryError$Tool.forNumber(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_569 (orig: v)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_569
package io.sentry.android.core.internal.tombstone;

public final class AppClass_569 /* orig: v */ {
    public static final v a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final boolean isInRange(int p0) {
        TombstoneProtos$MemoryError$Tool.forNumber(p0);
        if (if-eqz(TombstoneProtos$MemoryError$Tool.forNumber(..))) goto L_8;
        return 1;
      L_8:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_570 (orig: w)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_570
package io.sentry.android.core.internal.tombstone;

public final class AppClass_570 /* orig: w */ {
    public final tq2 findValueByNumber(int p0) {
        TombstoneProtos$MemoryError$Type.forNumber(p0);
        return TombstoneProtos$MemoryError$Type.forNumber(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_571 (orig: x)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_571
package io.sentry.android.core.internal.tombstone;

public final class AppClass_571 /* orig: x */ {
    public static final x a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final boolean isInRange(int p0) {
        TombstoneProtos$MemoryError$Type.forNumber(p0);
        if (if-eqz(TombstoneProtos$MemoryError$Type.forNumber(..))) goto L_8;
        return 1;
      L_8:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_572 (orig: y)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_572
package io.sentry.android.core.internal.tombstone;

public final class AppClass_572 /* orig: y */ extends i1 {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_573 (orig: z)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_573
package io.sentry.android.core.internal.tombstone;

public abstract class AppClass_573 /* orig: z */ {
}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$Architecture
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$Architecture extends Enum {
    private static final TombstoneProtos$Architecture[] $VALUES = null;
    public static final TombstoneProtos$Architecture ARM32 = null;
    public static final int ARM32_VALUE = 0;
    public static final TombstoneProtos$Architecture ARM64 = null;
    public static final int ARM64_VALUE = 1;
    public static final TombstoneProtos$Architecture NONE = null;
    public static final int NONE_VALUE = 5;
    public static final TombstoneProtos$Architecture RISCV64 = null;
    public static final int RISCV64_VALUE = 4;
    public static final TombstoneProtos$Architecture UNRECOGNIZED = null;
    public static final TombstoneProtos$Architecture X86 = null;
    public static final TombstoneProtos$Architecture X86_64 = null;
    public static final int X86_64_VALUE = 3;
    public static final int X86_VALUE = 2;
    private static final uq2 internalValueMap;
    private final int value;

    private static TombstoneProtos$Architecture[] $values() {
        return v0;
    }

    static <clinit>() {
        new TombstoneProtos$Architecture("ARM32", 0, 0);
        ARM32 = new TombstoneProtos$Architecture(..);
        new TombstoneProtos$Architecture("ARM64", 1, 1);
        ARM64 = new TombstoneProtos$Architecture(..);
        new TombstoneProtos$Architecture("X86", 2, 2);
        X86 = new TombstoneProtos$Architecture(..);
        new TombstoneProtos$Architecture("X86_64", 3, 3);
        X86_64 = new TombstoneProtos$Architecture(..);
        new TombstoneProtos$Architecture("RISCV64", 4, 4);
        RISCV64 = new TombstoneProtos$Architecture(..);
        new TombstoneProtos$Architecture("NONE", 5, 5);
        NONE = new TombstoneProtos$Architecture(..);
        new TombstoneProtos$Architecture("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = new TombstoneProtos$Architecture(..);
        TombstoneProtos$Architecture.$values();
        $VALUES = TombstoneProtos$Architecture.$values(..);
        new Object();
        internalValueMap = new Object(..);
        return;
    }

    private TombstoneProtos$Architecture(String p0, int p1, int p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static TombstoneProtos$Architecture forNumber(int p0) {
        if (if-eqz(p0)) goto L_22;
        if (if-eq(p0, 1)) goto L_1f;
        if (if-eq(p0, 2)) goto L_1c;
        if (if-eq(p0, 3)) goto L_19;
        if (if-eq(p0, 4)) goto L_16;
        if (if-eq(p0, 5)) goto L_13;
        return 0;
      L_13:
        return TombstoneProtos$Architecture.NONE;
      L_16:
        return TombstoneProtos$Architecture.RISCV64;
      L_19:
        return TombstoneProtos$Architecture.X86_64;
      L_1c:
        return TombstoneProtos$Architecture.X86;
      L_1f:
        return TombstoneProtos$Architecture.ARM64;
      L_22:
        return TombstoneProtos$Architecture.ARM32;
    }

    public static uq2 internalGetValueMap() {
        return TombstoneProtos$Architecture.internalValueMap;
    }

    public static vq2 internalGetVerifier() {
        return c.a;
    }

    public static TombstoneProtos$Architecture valueOf(int p0) {
        TombstoneProtos$Architecture.forNumber(p0);
        return TombstoneProtos$Architecture.forNumber(..);
    }

    public static TombstoneProtos$Architecture valueOf(String p0) {
        Enum.valueOf(TombstoneProtos$Architecture.class, p0);
        return Enum.valueOf(..);
    }

    public static TombstoneProtos$Architecture[] values() {
        TombstoneProtos$Architecture.$VALUES.clone();
        return TombstoneProtos$Architecture[].clone(..);
    }

    public final int getNumber() {
        if (if-eq(this, TombstoneProtos$Architecture.UNRECOGNIZED)) goto L_7;
        return value;
      L_7:
        ra0.j("Can't get the number of an unknown enum value.");
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$ArmMTEMetadata
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$ArmMTEMetadata extends l1 {
    private static final TombstoneProtos$ArmMTEMetadata DEFAULT_INSTANCE = null;
    public static final int MEMORY_TAGS_FIELD_NUMBER = 1;
    private static dh4 PARSER;
    private ByteString memoryTags_;

    static <clinit>() {
        new TombstoneProtos$ArmMTEMetadata();
        DEFAULT_INSTANCE = new TombstoneProtos$ArmMTEMetadata(..);
        l1.registerDefaultInstance(TombstoneProtos$ArmMTEMetadata.class, new TombstoneProtos$ArmMTEMetadata(..));
        return;
    }

    private TombstoneProtos$ArmMTEMetadata() {
        new l1();
        memoryTags_ = ByteString.e;
        return;
    }

    public static TombstoneProtos$ArmMTEMetadata access$23800() {
        return TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE;
    }

    public static void access$23900(TombstoneProtos$ArmMTEMetadata p0, ByteString p1) {
        p0.setMemoryTags(p1);
        return;
    }

    public static void access$24000(TombstoneProtos$ArmMTEMetadata p0) {
        p0.clearMemoryTags();
        return;
    }

    private void clearMemoryTags() {
        TombstoneProtos$ArmMTEMetadata.getDefaultInstance();
        TombstoneProtos$ArmMTEMetadata.getMemoryTags();
        memoryTags_ = TombstoneProtos$ArmMTEMetadata.getMemoryTags(..);
        return;
    }

    public static TombstoneProtos$ArmMTEMetadata getDefaultInstance() {
        return TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE;
    }

    public static d newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static d newBuilder(TombstoneProtos$ArmMTEMetadata p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$ArmMTEMetadata parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$ArmMTEMetadata parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$ArmMTEMetadata parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$ArmMTEMetadata parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$ArmMTEMetadata parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$ArmMTEMetadata parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$ArmMTEMetadata parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$ArmMTEMetadata parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$ArmMTEMetadata parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$ArmMTEMetadata parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$ArmMTEMetadata parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$ArmMTEMetadata parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void setMemoryTags(ByteString p0) {
        p0.getClass();
        memoryTags_ = p0;
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_55;
        if (if-eq(Enum.ordinal(..), 2)) goto L_46;
        if (if-eq(Enum.ordinal(..), 3)) goto L_40;
        if (if-eq(Enum.ordinal(..), 4)) goto L_36;
        if (if-eq(Enum.ordinal(..), 5)) goto L_33;
        if (if-ne(Enum.ordinal(..), 6)) goto L_31;
        if (if-nez(TombstoneProtos$ArmMTEMetadata.PARSER)) goto L_30;
        if (if-nez(TombstoneProtos$ArmMTEMetadata.PARSER)) goto L_2c;
        new f72(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2c:
        return new f72(..);
      L_2e:
        throw new f72(..);
      L_30:
        return new f72(..);
      L_31:
        throw 0;
      L_33:
        return TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE;
      L_36:
        TombstoneProtos$ArmMTEMetadata.access$23800();
        new i1(TombstoneProtos$ArmMTEMetadata.access$23800(..));
        return new i1(..);
      L_40:
        new TombstoneProtos$ArmMTEMetadata();
        return new TombstoneProtos$ArmMTEMetadata(..);
      L_46:
        l1.newMessageInfo(TombstoneProtos$ArmMTEMetadata.DEFAULT_INSTANCE, "������������\n", TombstoneProtos$ArmMTEMetadata.<init>(..));
        return l1.newMessageInfo(..);
      L_55:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public ByteString getMemoryTags() {
        return memoryTags_;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$BacktraceFrame
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$BacktraceFrame extends l1 {
    public static final int BUILD_ID_FIELD_NUMBER = 8;
    private static final TombstoneProtos$BacktraceFrame DEFAULT_INSTANCE = null;
    public static final int FILE_MAP_OFFSET_FIELD_NUMBER = 7;
    public static final int FILE_NAME_FIELD_NUMBER = 6;
    public static final int FUNCTION_NAME_FIELD_NUMBER = 4;
    public static final int FUNCTION_OFFSET_FIELD_NUMBER = 5;
    private static dh4 PARSER = null;
    public static final int PC_FIELD_NUMBER = 2;
    public static final int REL_PC_FIELD_NUMBER = 1;
    public static final int SP_FIELD_NUMBER = 3;
    private String buildId_;
    private long fileMapOffset_;
    private String fileName_;
    private String functionName_;
    private long functionOffset_;
    private long pc_;
    private long relPc_;
    private long sp_;

    static <clinit>() {
        new TombstoneProtos$BacktraceFrame();
        DEFAULT_INSTANCE = new TombstoneProtos$BacktraceFrame(..);
        l1.registerDefaultInstance(TombstoneProtos$BacktraceFrame.class, new TombstoneProtos$BacktraceFrame(..));
        return;
    }

    private TombstoneProtos$BacktraceFrame() {
        new l1();
        functionName_ = "";
        fileName_ = "";
        buildId_ = "";
        return;
    }

    public static TombstoneProtos$BacktraceFrame access$21700() {
        return TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE;
    }

    public static void access$21800(TombstoneProtos$BacktraceFrame p0, long p1) {
        p0.setRelPc(p1, v2);
        return;
    }

    public static void access$21900(TombstoneProtos$BacktraceFrame p0) {
        p0.clearRelPc();
        return;
    }

    public static void access$22000(TombstoneProtos$BacktraceFrame p0, long p1) {
        p0.setPc(p1, v2);
        return;
    }

    public static void access$22100(TombstoneProtos$BacktraceFrame p0) {
        p0.clearPc();
        return;
    }

    public static void access$22200(TombstoneProtos$BacktraceFrame p0, long p1) {
        p0.setSp(p1, v2);
        return;
    }

    public static void access$22300(TombstoneProtos$BacktraceFrame p0) {
        p0.clearSp();
        return;
    }

    public static void access$22400(TombstoneProtos$BacktraceFrame p0, String p1) {
        p0.setFunctionName(p1);
        return;
    }

    public static void access$22500(TombstoneProtos$BacktraceFrame p0) {
        p0.clearFunctionName();
        return;
    }

    public static void access$22600(TombstoneProtos$BacktraceFrame p0, ByteString p1) {
        p0.setFunctionNameBytes(p1);
        return;
    }

    public static void access$22700(TombstoneProtos$BacktraceFrame p0, long p1) {
        p0.setFunctionOffset(p1, v2);
        return;
    }

    public static void access$22800(TombstoneProtos$BacktraceFrame p0) {
        p0.clearFunctionOffset();
        return;
    }

    public static void access$22900(TombstoneProtos$BacktraceFrame p0, String p1) {
        p0.setFileName(p1);
        return;
    }

    public static void access$23000(TombstoneProtos$BacktraceFrame p0) {
        p0.clearFileName();
        return;
    }

    public static void access$23100(TombstoneProtos$BacktraceFrame p0, ByteString p1) {
        p0.setFileNameBytes(p1);
        return;
    }

    public static void access$23200(TombstoneProtos$BacktraceFrame p0, long p1) {
        p0.setFileMapOffset(p1, v2);
        return;
    }

    public static void access$23300(TombstoneProtos$BacktraceFrame p0) {
        p0.clearFileMapOffset();
        return;
    }

    public static void access$23400(TombstoneProtos$BacktraceFrame p0, String p1) {
        p0.setBuildId(p1);
        return;
    }

    public static void access$23500(TombstoneProtos$BacktraceFrame p0) {
        p0.clearBuildId();
        return;
    }

    public static void access$23600(TombstoneProtos$BacktraceFrame p0, ByteString p1) {
        p0.setBuildIdBytes(p1);
        return;
    }

    private void clearBuildId() {
        TombstoneProtos$BacktraceFrame.getDefaultInstance();
        TombstoneProtos$BacktraceFrame.getBuildId();
        buildId_ = TombstoneProtos$BacktraceFrame.getBuildId(..);
        return;
    }

    private void clearFileMapOffset() {
        fileMapOffset_ = 0L;
        return;
    }

    private void clearFileName() {
        TombstoneProtos$BacktraceFrame.getDefaultInstance();
        TombstoneProtos$BacktraceFrame.getFileName();
        fileName_ = TombstoneProtos$BacktraceFrame.getFileName(..);
        return;
    }

    private void clearFunctionName() {
        TombstoneProtos$BacktraceFrame.getDefaultInstance();
        TombstoneProtos$BacktraceFrame.getFunctionName();
        functionName_ = TombstoneProtos$BacktraceFrame.getFunctionName(..);
        return;
    }

    private void clearFunctionOffset() {
        functionOffset_ = 0L;
        return;
    }

    private void clearPc() {
        pc_ = 0L;
        return;
    }

    private void clearRelPc() {
        relPc_ = 0L;
        return;
    }

    private void clearSp() {
        sp_ = 0L;
        return;
    }

    public static TombstoneProtos$BacktraceFrame getDefaultInstance() {
        return TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE;
    }

    public static e newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static e newBuilder(TombstoneProtos$BacktraceFrame p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$BacktraceFrame parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$BacktraceFrame parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$BacktraceFrame parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$BacktraceFrame parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$BacktraceFrame parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$BacktraceFrame parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$BacktraceFrame parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$BacktraceFrame parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$BacktraceFrame parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$BacktraceFrame parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$BacktraceFrame parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$BacktraceFrame parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void setBuildId(String p0) {
        p0.getClass();
        buildId_ = p0;
        return;
    }

    private void setBuildIdBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        buildId_ = ByteString.m(..);
        return;
    }

    private void setFileMapOffset(long p0) {
        fileMapOffset_ = p0;
        return;
    }

    private void setFileName(String p0) {
        p0.getClass();
        fileName_ = p0;
        return;
    }

    private void setFileNameBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        fileName_ = ByteString.m(..);
        return;
    }

    private void setFunctionName(String p0) {
        p0.getClass();
        functionName_ = p0;
        return;
    }

    private void setFunctionNameBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        functionName_ = ByteString.m(..);
        return;
    }

    private void setFunctionOffset(long p0) {
        functionOffset_ = p0;
        return;
    }

    private void setPc(long p0) {
        pc_ = p0;
        return;
    }

    private void setRelPc(long p0) {
        relPc_ = p0;
        return;
    }

    private void setSp(long p0) {
        sp_ = p0;
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_64;
        if (if-eq(Enum.ordinal(..), 2)) goto L_47;
        if (if-eq(Enum.ordinal(..), 3)) goto L_41;
        if (if-eq(Enum.ordinal(..), 4)) goto L_37;
        if (if-eq(Enum.ordinal(..), 5)) goto L_34;
        if (if-ne(Enum.ordinal(..), 6)) goto L_32;
        if (if-nez(TombstoneProtos$BacktraceFrame.PARSER)) goto L_31;
        if (if-nez(TombstoneProtos$BacktraceFrame.PARSER)) goto L_2d;
        new f72(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2d:
        return v0;
      L_2f:
        throw v0;
      L_31:
        return v0;
      L_32:
        throw 0;
      L_34:
        return TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE;
      L_37:
        TombstoneProtos$BacktraceFrame.access$21700();
        new i1(TombstoneProtos$BacktraceFrame.access$21700(..));
        return new i1(..);
      L_41:
        new TombstoneProtos$BacktraceFrame();
        return new TombstoneProtos$BacktraceFrame(..);
      L_47:
        l1.newMessageInfo(TombstoneProtos$BacktraceFrame.DEFAULT_INSTANCE, "������������ȈȈȈ", TombstoneProtos$BacktraceFrame.<init>(..));
        return l1.newMessageInfo(..);
      L_64:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public String getBuildId() {
        return buildId_;
    }

    public ByteString getBuildIdBytes() {
        ByteString.d(buildId_);
        return ByteString.d(..);
    }

    public long getFileMapOffset() {
        return fileMapOffset_;
    }

    public String getFileName() {
        return fileName_;
    }

    public ByteString getFileNameBytes() {
        ByteString.d(fileName_);
        return ByteString.d(..);
    }

    public String getFunctionName() {
        return functionName_;
    }

    public ByteString getFunctionNameBytes() {
        ByteString.d(functionName_);
        return ByteString.d(..);
    }

    public long getFunctionOffset() {
        return functionOffset_;
    }

    public long getPc() {
        return pc_;
    }

    public long getRelPc() {
        return relPc_;
    }

    public long getSp() {
        return sp_;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$Cause
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$Cause extends l1 {
    private static final TombstoneProtos$Cause DEFAULT_INSTANCE = null;
    public static final int HUMAN_READABLE_FIELD_NUMBER = 1;
    public static final int MEMORY_ERROR_FIELD_NUMBER = 2;
    private static dh4 PARSER;
    private int detailsCase_;
    private Object details_;
    private String humanReadable_;

    static <clinit>() {
        new TombstoneProtos$Cause();
        DEFAULT_INSTANCE = new TombstoneProtos$Cause(..);
        l1.registerDefaultInstance(TombstoneProtos$Cause.class, new TombstoneProtos$Cause(..));
        return;
    }

    private TombstoneProtos$Cause() {
        new l1();
        detailsCase_ = 0;
        humanReadable_ = "";
        return;
    }

    public static TombstoneProtos$Cause access$16200() {
        return TombstoneProtos$Cause.DEFAULT_INSTANCE;
    }

    public static void access$16300(TombstoneProtos$Cause p0) {
        p0.clearDetails();
        return;
    }

    public static void access$16400(TombstoneProtos$Cause p0, String p1) {
        p0.setHumanReadable(p1);
        return;
    }

    public static void access$16500(TombstoneProtos$Cause p0) {
        p0.clearHumanReadable();
        return;
    }

    public static void access$16600(TombstoneProtos$Cause p0, ByteString p1) {
        p0.setHumanReadableBytes(p1);
        return;
    }

    public static void access$16700(TombstoneProtos$Cause p0, TombstoneProtos$MemoryError p1) {
        p0.setMemoryError(p1);
        return;
    }

    public static void access$16800(TombstoneProtos$Cause p0, TombstoneProtos$MemoryError p1) {
        p0.mergeMemoryError(p1);
        return;
    }

    public static void access$16900(TombstoneProtos$Cause p0) {
        p0.clearMemoryError();
        return;
    }

    private void clearDetails() {
        detailsCase_ = 0;
        details_ = 0;
        return;
    }

    private void clearHumanReadable() {
        TombstoneProtos$Cause.getDefaultInstance();
        TombstoneProtos$Cause.getHumanReadable();
        humanReadable_ = TombstoneProtos$Cause.getHumanReadable(..);
        return;
    }

    private void clearMemoryError() {
        if (if-ne(detailsCase_, 2)) goto L_b;
        detailsCase_ = 0;
        details_ = 0;
      L_b:
        return;
    }

    public static TombstoneProtos$Cause getDefaultInstance() {
        return TombstoneProtos$Cause.DEFAULT_INSTANCE;
    }

    private void mergeMemoryError(TombstoneProtos$MemoryError p0) {
        p0.getClass();
        if (if-ne(detailsCase_, 2)) goto L_25;
        TombstoneProtos$MemoryError.getDefaultInstance();
        if (if-eq(details_, TombstoneProtos$MemoryError.getDefaultInstance(..))) goto L_25;
        TombstoneProtos$MemoryError.newBuilder(details_);
        i1.mergeFrom(p0);
        i1.mergeFrom(..).buildPartial();
        details_ = i1.buildPartial(..);
      L_25:
        details_ = i1.buildPartial(..);
      L_27:
        detailsCase_ = 2;
        return;
    }

    public static g newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static g newBuilder(TombstoneProtos$Cause p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$Cause parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$Cause.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$Cause parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$Cause.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$Cause parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$Cause.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Cause parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Cause.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Cause parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$Cause.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Cause parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Cause.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Cause parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$Cause.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Cause parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Cause.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Cause parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$Cause.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Cause parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Cause.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Cause parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$Cause.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Cause parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Cause.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void setHumanReadable(String p0) {
        p0.getClass();
        humanReadable_ = p0;
        return;
    }

    private void setHumanReadableBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        humanReadable_ = ByteString.m(..);
        return;
    }

    private void setMemoryError(TombstoneProtos$MemoryError p0) {
        p0.getClass();
        details_ = p0;
        detailsCase_ = 2;
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_5b;
        if (if-eq(Enum.ordinal(..), 2)) goto L_46;
        if (if-eq(Enum.ordinal(..), 3)) goto L_40;
        if (if-eq(Enum.ordinal(..), 4)) goto L_36;
        if (if-eq(Enum.ordinal(..), 5)) goto L_33;
        if (if-ne(Enum.ordinal(..), 6)) goto L_31;
        if (if-nez(TombstoneProtos$Cause.PARSER)) goto L_30;
        if (if-nez(TombstoneProtos$Cause.PARSER)) goto L_2c;
        new f72(TombstoneProtos$Cause.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2c:
        return new f72(..);
      L_2e:
        throw new f72(..);
      L_30:
        return new f72(..);
      L_31:
        throw 0;
      L_33:
        return TombstoneProtos$Cause.DEFAULT_INSTANCE;
      L_36:
        TombstoneProtos$Cause.access$16200();
        new i1(TombstoneProtos$Cause.access$16200(..));
        return new i1(..);
      L_40:
        new TombstoneProtos$Cause();
        return new TombstoneProtos$Cause(..);
      L_46:
        l1.newMessageInfo(TombstoneProtos$Cause.DEFAULT_INSTANCE, "����������Ȉ<��", TombstoneProtos$Cause.<init>(..));
        return l1.newMessageInfo(..);
      L_5b:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public TombstoneProtos$Cause$DetailsCase getDetailsCase() {
        TombstoneProtos$Cause$DetailsCase.forNumber(detailsCase_);
        return TombstoneProtos$Cause$DetailsCase.forNumber(..);
    }

    public String getHumanReadable() {
        return humanReadable_;
    }

    public ByteString getHumanReadableBytes() {
        ByteString.d(humanReadable_);
        return ByteString.d(..);
    }

    public TombstoneProtos$MemoryError getMemoryError() {
        if (if-ne(detailsCase_, 2)) goto L_a;
        return details_;
      L_a:
        TombstoneProtos$MemoryError.getDefaultInstance();
        return TombstoneProtos$MemoryError.getDefaultInstance(..);
    }

    public boolean hasMemoryError() {
        if (if-ne(detailsCase_, 2)) goto L_7;
        return 1;
      L_7:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$Cause$DetailsCase
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$Cause$DetailsCase extends Enum {
    private static final TombstoneProtos$Cause$DetailsCase[] $VALUES;
    public static final TombstoneProtos$Cause$DetailsCase DETAILS_NOT_SET;
    public static final TombstoneProtos$Cause$DetailsCase MEMORY_ERROR;
    private final int value;

    private static TombstoneProtos$Cause$DetailsCase[] $values() {
        return v0;
    }

    static <clinit>() {
        new TombstoneProtos$Cause$DetailsCase("MEMORY_ERROR", 0, 2);
        MEMORY_ERROR = new TombstoneProtos$Cause$DetailsCase(..);
        new TombstoneProtos$Cause$DetailsCase("DETAILS_NOT_SET", 1, 0);
        DETAILS_NOT_SET = new TombstoneProtos$Cause$DetailsCase(..);
        TombstoneProtos$Cause$DetailsCase.$values();
        $VALUES = TombstoneProtos$Cause$DetailsCase.$values(..);
        return;
    }

    private TombstoneProtos$Cause$DetailsCase(String p0, int p1, int p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static TombstoneProtos$Cause$DetailsCase forNumber(int p0) {
        if (if-eqz(p0)) goto L_a;
        if (if-eq(p0, 2)) goto L_7;
        return 0;
      L_7:
        return TombstoneProtos$Cause$DetailsCase.MEMORY_ERROR;
      L_a:
        return TombstoneProtos$Cause$DetailsCase.DETAILS_NOT_SET;
    }

    public static TombstoneProtos$Cause$DetailsCase valueOf(int p0) {
        TombstoneProtos$Cause$DetailsCase.forNumber(p0);
        return TombstoneProtos$Cause$DetailsCase.forNumber(..);
    }

    public static TombstoneProtos$Cause$DetailsCase valueOf(String p0) {
        Enum.valueOf(TombstoneProtos$Cause$DetailsCase.class, p0);
        return Enum.valueOf(..);
    }

    public static TombstoneProtos$Cause$DetailsCase[] values() {
        TombstoneProtos$Cause$DetailsCase[].clone();
        return TombstoneProtos$Cause$DetailsCase[].clone(..);
    }

    public int getNumber() {
        return value;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$CrashDetail
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$CrashDetail extends l1 {
    public static final int DATA_FIELD_NUMBER = 2;
    private static final TombstoneProtos$CrashDetail DEFAULT_INSTANCE = null;
    public static final int NAME_FIELD_NUMBER = 1;
    private static dh4 PARSER;
    private ByteString data_;
    private ByteString name_;

    static <clinit>() {
        new TombstoneProtos$CrashDetail();
        DEFAULT_INSTANCE = new TombstoneProtos$CrashDetail(..);
        l1.registerDefaultInstance(TombstoneProtos$CrashDetail.class, new TombstoneProtos$CrashDetail(..));
        return;
    }

    private TombstoneProtos$CrashDetail() {
        new l1();
        name_ = ByteString.e;
        data_ = ByteString.e;
        return;
    }

    public static TombstoneProtos$CrashDetail access$000() {
        return TombstoneProtos$CrashDetail.DEFAULT_INSTANCE;
    }

    public static void access$100(TombstoneProtos$CrashDetail p0, ByteString p1) {
        p0.setName(p1);
        return;
    }

    public static void access$200(TombstoneProtos$CrashDetail p0) {
        p0.clearName();
        return;
    }

    public static void access$300(TombstoneProtos$CrashDetail p0, ByteString p1) {
        p0.setData(p1);
        return;
    }

    public static void access$400(TombstoneProtos$CrashDetail p0) {
        p0.clearData();
        return;
    }

    private void clearData() {
        TombstoneProtos$CrashDetail.getDefaultInstance();
        TombstoneProtos$CrashDetail.getData();
        data_ = TombstoneProtos$CrashDetail.getData(..);
        return;
    }

    private void clearName() {
        TombstoneProtos$CrashDetail.getDefaultInstance();
        TombstoneProtos$CrashDetail.getName();
        name_ = TombstoneProtos$CrashDetail.getName(..);
        return;
    }

    public static TombstoneProtos$CrashDetail getDefaultInstance() {
        return TombstoneProtos$CrashDetail.DEFAULT_INSTANCE;
    }

    public static i newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static i newBuilder(TombstoneProtos$CrashDetail p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$CrashDetail parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$CrashDetail parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$CrashDetail parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$CrashDetail parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$CrashDetail parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$CrashDetail parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$CrashDetail parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$CrashDetail parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$CrashDetail parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$CrashDetail parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$CrashDetail parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$CrashDetail parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void setData(ByteString p0) {
        p0.getClass();
        data_ = p0;
        return;
    }

    private void setName(ByteString p0) {
        p0.getClass();
        name_ = p0;
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_57;
        if (if-eq(Enum.ordinal(..), 2)) goto L_46;
        if (if-eq(Enum.ordinal(..), 3)) goto L_40;
        if (if-eq(Enum.ordinal(..), 4)) goto L_36;
        if (if-eq(Enum.ordinal(..), 5)) goto L_33;
        if (if-ne(Enum.ordinal(..), 6)) goto L_31;
        if (if-nez(TombstoneProtos$CrashDetail.PARSER)) goto L_30;
        if (if-nez(TombstoneProtos$CrashDetail.PARSER)) goto L_2c;
        new f72(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2c:
        return new f72(..);
      L_2e:
        throw new f72(..);
      L_30:
        return new f72(..);
      L_31:
        throw 0;
      L_33:
        return TombstoneProtos$CrashDetail.DEFAULT_INSTANCE;
      L_36:
        TombstoneProtos$CrashDetail.access$000();
        new i1(TombstoneProtos$CrashDetail.access$000(..));
        return new i1(..);
      L_40:
        new TombstoneProtos$CrashDetail();
        return new TombstoneProtos$CrashDetail(..);
      L_46:
        l1.newMessageInfo(TombstoneProtos$CrashDetail.DEFAULT_INSTANCE, "������������\n\n", TombstoneProtos$CrashDetail.<init>(..));
        return l1.newMessageInfo(..);
      L_57:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public ByteString getData() {
        return data_;
    }

    public ByteString getName() {
        return name_;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.AppClass_574 (orig: TombstoneProtos$FD)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.tombstone.AppClass_574
package io.sentry.android.core.internal.tombstone;

public final class AppClass_574 /* orig: TombstoneProtos$FD */ extends l1 {
    private static final TombstoneProtos$FD DEFAULT_INSTANCE = null;
    public static final int FD_FIELD_NUMBER = 1;
    public static final int OWNER_FIELD_NUMBER = 3;
    private static dh4 PARSER = null;
    public static final int PATH_FIELD_NUMBER = 2;
    public static final int TAG_FIELD_NUMBER = 4;
    private int fd_;
    private String owner_;
    private String path_;
    private long tag_;

    static <clinit>() {
        new TombstoneProtos$FD();
        DEFAULT_INSTANCE = new TombstoneProtos$FD(..);
        l1.registerDefaultInstance(TombstoneProtos$FD.class, new TombstoneProtos$FD(..));
        return;
    }

    private TombstoneProtos$FD() {
        new l1();
        path_ = "";
        owner_ = "";
        return;
    }

    public static TombstoneProtos$FD access$28000() {
        return TombstoneProtos$FD.DEFAULT_INSTANCE;
    }

    public static void access$28100(TombstoneProtos$FD p0, int p1) {
        p0.setFd(p1);
        return;
    }

    public static void access$28200(TombstoneProtos$FD p0) {
        p0.clearFd();
        return;
    }

    public static void access$28300(TombstoneProtos$FD p0, String p1) {
        p0.setPath(p1);
        return;
    }

    public static void access$28400(TombstoneProtos$FD p0) {
        p0.clearPath();
        return;
    }

    public static void access$28500(TombstoneProtos$FD p0, ByteString p1) {
        p0.setPathBytes(p1);
        return;
    }

    public static void access$28600(TombstoneProtos$FD p0, String p1) {
        p0.setOwner(p1);
        return;
    }

    public static void access$28700(TombstoneProtos$FD p0) {
        p0.clearOwner();
        return;
    }

    public static void access$28800(TombstoneProtos$FD p0, ByteString p1) {
        p0.setOwnerBytes(p1);
        return;
    }

    public static void access$28900(TombstoneProtos$FD p0, long p1) {
        p0.setTag(p1, v2);
        return;
    }

    public static void access$29000(TombstoneProtos$FD p0) {
        p0.clearTag();
        return;
    }

    private void clearFd() {
        fd_ = 0;
        return;
    }

    private void clearOwner() {
        TombstoneProtos$FD.getDefaultInstance();
        TombstoneProtos$FD.getOwner();
        owner_ = TombstoneProtos$FD.getOwner(..);
        return;
    }

    private void clearPath() {
        TombstoneProtos$FD.getDefaultInstance();
        TombstoneProtos$FD.getPath();
        path_ = TombstoneProtos$FD.getPath(..);
        return;
    }

    private void clearTag() {
        tag_ = 0L;
        return;
    }

    public static TombstoneProtos$FD getDefaultInstance() {
        return TombstoneProtos$FD.DEFAULT_INSTANCE;
    }

    public static k newBuilder() {
        TombstoneProtos$FD.DEFAULT_INSTANCE.createBuilder();
        return l1.createBuilder(..);
    }

    public static k newBuilder(TombstoneProtos$FD p0) {
        TombstoneProtos$FD.DEFAULT_INSTANCE.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$FD parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$FD.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$FD parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$FD.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$FD parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$FD.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$FD parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$FD.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$FD parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$FD.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$FD parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$FD.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$FD parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$FD.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$FD parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$FD.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$FD parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$FD.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$FD parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$FD.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$FD parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$FD.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$FD parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$FD.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        TombstoneProtos$FD.DEFAULT_INSTANCE.getParserForType();
        return l1.getParserForType(..);
    }

    private void setFd(int p0) {
        fd_ = p0;
        return;
    }

    private void setOwner(String p0) {
        p0.getClass();
        owner_ = p0;
        return;
    }

    private void setOwnerBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        owner_ = ByteString.m(..);
        return;
    }

    private void setPath(String p0) {
        p0.getClass();
        path_ = p0;
        return;
    }

    private void setPathBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        path_ = ByteString.m(..);
        return;
    }

    private void setTag(long p0) {
        tag_ = p0;
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_5b;
        if (if-eq(Enum.ordinal(..), 2)) goto L_46;
        if (if-eq(Enum.ordinal(..), 3)) goto L_40;
        if (if-eq(Enum.ordinal(..), 4)) goto L_36;
        if (if-eq(Enum.ordinal(..), 5)) goto L_33;
        if (if-ne(Enum.ordinal(..), 6)) goto L_31;
        if (if-nez(TombstoneProtos$FD.PARSER)) goto L_30;
        if (if-nez(TombstoneProtos$FD.PARSER)) goto L_2c;
        new f72(TombstoneProtos$FD.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2c:
        return new f72(..);
      L_2e:
        throw new f72(..);
      L_30:
        return new f72(..);
      L_31:
        throw 0;
      L_33:
        return TombstoneProtos$FD.DEFAULT_INSTANCE;
      L_36:
        TombstoneProtos$FD.access$28000();
        new i1(TombstoneProtos$FD.access$28000(..));
        return new i1(..);
      L_40:
        new TombstoneProtos$FD();
        return new TombstoneProtos$FD(..);
      L_46:
        l1.newMessageInfo(TombstoneProtos$FD.DEFAULT_INSTANCE, "������������ȈȈ", TombstoneProtos$FD.<init>(..));
        return l1.newMessageInfo(..);
      L_5b:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public int getFd() {
        return fd_;
    }

    public String getOwner() {
        return owner_;
    }

    public ByteString getOwnerBytes() {
        ByteString.d(owner_);
        return ByteString.d(..);
    }

    public String getPath() {
        return path_;
    }

    public ByteString getPathBytes() {
        ByteString.d(path_);
        return ByteString.d(..);
    }

    public long getTag() {
        return tag_;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$HeapObject
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$HeapObject extends l1 {
    public static final int ADDRESS_FIELD_NUMBER = 1;
    public static final int ALLOCATION_BACKTRACE_FIELD_NUMBER = 4;
    public static final int ALLOCATION_TID_FIELD_NUMBER = 3;
    public static final int DEALLOCATION_BACKTRACE_FIELD_NUMBER = 6;
    public static final int DEALLOCATION_TID_FIELD_NUMBER = 5;
    private static final TombstoneProtos$HeapObject DEFAULT_INSTANCE = null;
    private static dh4 PARSER = null;
    public static final int SIZE_FIELD_NUMBER = 2;
    private long address_;
    private br2 allocationBacktrace_;
    private long allocationTid_;
    private br2 deallocationBacktrace_;
    private long deallocationTid_;
    private long size_;

    static <clinit>() {
        new TombstoneProtos$HeapObject();
        DEFAULT_INSTANCE = new TombstoneProtos$HeapObject(..);
        l1.registerDefaultInstance(TombstoneProtos$HeapObject.class, new TombstoneProtos$HeapObject(..));
        return;
    }

    private TombstoneProtos$HeapObject() {
        new l1();
        l1.emptyProtobufList();
        allocationBacktrace_ = l1.emptyProtobufList(..);
        l1.emptyProtobufList();
        deallocationBacktrace_ = l1.emptyProtobufList(..);
        return;
    }

    public static TombstoneProtos$HeapObject access$12800() {
        return TombstoneProtos$HeapObject.DEFAULT_INSTANCE;
    }

    public static void access$12900(TombstoneProtos$HeapObject p0, long p1) {
        p0.setAddress(p1, v2);
        return;
    }

    public static void access$13000(TombstoneProtos$HeapObject p0) {
        p0.clearAddress();
        return;
    }

    public static void access$13100(TombstoneProtos$HeapObject p0, long p1) {
        p0.setSize(p1, v2);
        return;
    }

    public static void access$13200(TombstoneProtos$HeapObject p0) {
        p0.clearSize();
        return;
    }

    public static void access$13300(TombstoneProtos$HeapObject p0, long p1) {
        p0.setAllocationTid(p1, v2);
        return;
    }

    public static void access$13400(TombstoneProtos$HeapObject p0) {
        p0.clearAllocationTid();
        return;
    }

    public static void access$13500(TombstoneProtos$HeapObject p0, int p1, TombstoneProtos$BacktraceFrame p2) {
        p0.setAllocationBacktrace(p1, p2);
        return;
    }

    public static void access$13600(TombstoneProtos$HeapObject p0, TombstoneProtos$BacktraceFrame p1) {
        p0.addAllocationBacktrace(p1);
        return;
    }

    public static void access$13700(TombstoneProtos$HeapObject p0, int p1, TombstoneProtos$BacktraceFrame p2) {
        p0.addAllocationBacktrace(p1, p2);
        return;
    }

    public static void access$13800(TombstoneProtos$HeapObject p0, Iterable p1) {
        p0.addAllAllocationBacktrace(p1);
        return;
    }

    public static void access$13900(TombstoneProtos$HeapObject p0) {
        p0.clearAllocationBacktrace();
        return;
    }

    public static void access$14000(TombstoneProtos$HeapObject p0, int p1) {
        p0.removeAllocationBacktrace(p1);
        return;
    }

    public static void access$14100(TombstoneProtos$HeapObject p0, long p1) {
        p0.setDeallocationTid(p1, v2);
        return;
    }

    public static void access$14200(TombstoneProtos$HeapObject p0) {
        p0.clearDeallocationTid();
        return;
    }

    public static void access$14300(TombstoneProtos$HeapObject p0, int p1, TombstoneProtos$BacktraceFrame p2) {
        p0.setDeallocationBacktrace(p1, p2);
        return;
    }

    public static void access$14400(TombstoneProtos$HeapObject p0, TombstoneProtos$BacktraceFrame p1) {
        p0.addDeallocationBacktrace(p1);
        return;
    }

    public static void access$14500(TombstoneProtos$HeapObject p0, int p1, TombstoneProtos$BacktraceFrame p2) {
        p0.addDeallocationBacktrace(p1, p2);
        return;
    }

    public static void access$14600(TombstoneProtos$HeapObject p0, Iterable p1) {
        p0.addAllDeallocationBacktrace(p1);
        return;
    }

    public static void access$14700(TombstoneProtos$HeapObject p0) {
        p0.clearDeallocationBacktrace();
        return;
    }

    public static void access$14800(TombstoneProtos$HeapObject p0, int p1) {
        p0.removeDeallocationBacktrace(p1);
        return;
    }

    private void addAllAllocationBacktrace(Iterable p0) {
        TombstoneProtos$HeapObject.ensureAllocationBacktraceIsMutable();
        a.addAll(p0, allocationBacktrace_);
        return;
    }

    private void addAllDeallocationBacktrace(Iterable p0) {
        TombstoneProtos$HeapObject.ensureDeallocationBacktraceIsMutable();
        a.addAll(p0, deallocationBacktrace_);
        return;
    }

    private void addAllocationBacktrace(int p0, TombstoneProtos$BacktraceFrame p1) {
        p1.getClass();
        TombstoneProtos$HeapObject.ensureAllocationBacktraceIsMutable();
        allocationBacktrace_.add(p0, p1);
        return;
    }

    private void addAllocationBacktrace(TombstoneProtos$BacktraceFrame p0) {
        p0.getClass();
        TombstoneProtos$HeapObject.ensureAllocationBacktraceIsMutable();
        allocationBacktrace_.add(p0);
        return;
    }

    private void addDeallocationBacktrace(int p0, TombstoneProtos$BacktraceFrame p1) {
        p1.getClass();
        TombstoneProtos$HeapObject.ensureDeallocationBacktraceIsMutable();
        deallocationBacktrace_.add(p0, p1);
        return;
    }

    private void addDeallocationBacktrace(TombstoneProtos$BacktraceFrame p0) {
        p0.getClass();
        TombstoneProtos$HeapObject.ensureDeallocationBacktraceIsMutable();
        deallocationBacktrace_.add(p0);
        return;
    }

    private void clearAddress() {
        address_ = 0L;
        return;
    }

    private void clearAllocationBacktrace() {
        l1.emptyProtobufList();
        allocationBacktrace_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearAllocationTid() {
        allocationTid_ = 0L;
        return;
    }

    private void clearDeallocationBacktrace() {
        l1.emptyProtobufList();
        deallocationBacktrace_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearDeallocationTid() {
        deallocationTid_ = 0L;
        return;
    }

    private void clearSize() {
        size_ = 0L;
        return;
    }

    private void ensureAllocationBacktraceIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(allocationBacktrace_);
        allocationBacktrace_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    private void ensureDeallocationBacktraceIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(deallocationBacktrace_);
        deallocationBacktrace_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    public static TombstoneProtos$HeapObject getDefaultInstance() {
        return TombstoneProtos$HeapObject.DEFAULT_INSTANCE;
    }

    public static m newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static m newBuilder(TombstoneProtos$HeapObject p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$HeapObject parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$HeapObject parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$HeapObject parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$HeapObject parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$HeapObject parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$HeapObject parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$HeapObject parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$HeapObject parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$HeapObject parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$HeapObject parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$HeapObject parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$HeapObject parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void removeAllocationBacktrace(int p0) {
        TombstoneProtos$HeapObject.ensureAllocationBacktraceIsMutable();
        allocationBacktrace_.remove(p0);
        return;
    }

    private void removeDeallocationBacktrace(int p0) {
        TombstoneProtos$HeapObject.ensureDeallocationBacktraceIsMutable();
        deallocationBacktrace_.remove(p0);
        return;
    }

    private void setAddress(long p0) {
        address_ = p0;
        return;
    }

    private void setAllocationBacktrace(int p0, TombstoneProtos$BacktraceFrame p1) {
        p1.getClass();
        TombstoneProtos$HeapObject.ensureAllocationBacktraceIsMutable();
        allocationBacktrace_.set(p0, p1);
        return;
    }

    private void setAllocationTid(long p0) {
        allocationTid_ = p0;
        return;
    }

    private void setDeallocationBacktrace(int p0, TombstoneProtos$BacktraceFrame p1) {
        p1.getClass();
        TombstoneProtos$HeapObject.ensureDeallocationBacktraceIsMutable();
        deallocationBacktrace_.set(p0, p1);
        return;
    }

    private void setDeallocationTid(long p0) {
        deallocationTid_ = p0;
        return;
    }

    private void setSize(long p0) {
        size_ = p0;
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_64;
        if (if-eq(Enum.ordinal(..), 2)) goto L_47;
        if (if-eq(Enum.ordinal(..), 3)) goto L_41;
        if (if-eq(Enum.ordinal(..), 4)) goto L_37;
        if (if-eq(Enum.ordinal(..), 5)) goto L_34;
        if (if-ne(Enum.ordinal(..), 6)) goto L_32;
        if (if-nez(TombstoneProtos$HeapObject.PARSER)) goto L_31;
        if (if-nez(TombstoneProtos$HeapObject.PARSER)) goto L_2d;
        new f72(TombstoneProtos$HeapObject.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2d:
        return v0;
      L_2f:
        throw v0;
      L_31:
        return v0;
      L_32:
        throw 0;
      L_34:
        return TombstoneProtos$HeapObject.DEFAULT_INSTANCE;
      L_37:
        TombstoneProtos$HeapObject.access$12800();
        new i1(TombstoneProtos$HeapObject.access$12800(..));
        return new i1(..);
      L_41:
        new TombstoneProtos$HeapObject();
        return new TombstoneProtos$HeapObject(..);
      L_47:
        l1.newMessageInfo(TombstoneProtos$HeapObject.DEFAULT_INSTANCE, "����������", TombstoneProtos$HeapObject.<init>(..));
        return l1.newMessageInfo(..);
      L_64:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public long getAddress() {
        return address_;
    }

    public TombstoneProtos$BacktraceFrame getAllocationBacktrace(int p0) {
        allocationBacktrace_.get(p0);
        return List.get(..);
    }

    public int getAllocationBacktraceCount() {
        allocationBacktrace_.size();
        return List.size(..);
    }

    public List getAllocationBacktraceList() {
        return allocationBacktrace_;
    }

    public f getAllocationBacktraceOrBuilder(int p0) {
        allocationBacktrace_.get(p0);
        return List.get(..);
    }

    public List getAllocationBacktraceOrBuilderList() {
        return allocationBacktrace_;
    }

    public long getAllocationTid() {
        return allocationTid_;
    }

    public TombstoneProtos$BacktraceFrame getDeallocationBacktrace(int p0) {
        deallocationBacktrace_.get(p0);
        return List.get(..);
    }

    public int getDeallocationBacktraceCount() {
        deallocationBacktrace_.size();
        return List.size(..);
    }

    public List getDeallocationBacktraceList() {
        return deallocationBacktrace_;
    }

    public f getDeallocationBacktraceOrBuilder(int p0) {
        deallocationBacktrace_.get(p0);
        return List.get(..);
    }

    public List getDeallocationBacktraceOrBuilderList() {
        return deallocationBacktrace_;
    }

    public long getDeallocationTid() {
        return deallocationTid_;
    }

    public long getSize() {
        return size_;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$LogBuffer
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$LogBuffer extends l1 {
    private static final TombstoneProtos$LogBuffer DEFAULT_INSTANCE = null;
    public static final int LOGS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static dh4 PARSER;
    private br2 logs_;
    private String name_;

    static <clinit>() {
        new TombstoneProtos$LogBuffer();
        DEFAULT_INSTANCE = new TombstoneProtos$LogBuffer(..);
        l1.registerDefaultInstance(TombstoneProtos$LogBuffer.class, new TombstoneProtos$LogBuffer(..));
        return;
    }

    private TombstoneProtos$LogBuffer() {
        new l1();
        name_ = "";
        l1.emptyProtobufList();
        logs_ = l1.emptyProtobufList(..);
        return;
    }

    public static TombstoneProtos$LogBuffer access$29200() {
        return TombstoneProtos$LogBuffer.DEFAULT_INSTANCE;
    }

    public static void access$29300(TombstoneProtos$LogBuffer p0, String p1) {
        p0.setName(p1);
        return;
    }

    public static void access$29400(TombstoneProtos$LogBuffer p0) {
        p0.clearName();
        return;
    }

    public static void access$29500(TombstoneProtos$LogBuffer p0, ByteString p1) {
        p0.setNameBytes(p1);
        return;
    }

    public static void access$29600(TombstoneProtos$LogBuffer p0, int p1, TombstoneProtos$LogMessage p2) {
        p0.setLogs(p1, p2);
        return;
    }

    public static void access$29700(TombstoneProtos$LogBuffer p0, TombstoneProtos$LogMessage p1) {
        p0.addLogs(p1);
        return;
    }

    public static void access$29800(TombstoneProtos$LogBuffer p0, int p1, TombstoneProtos$LogMessage p2) {
        p0.addLogs(p1, p2);
        return;
    }

    public static void access$29900(TombstoneProtos$LogBuffer p0, Iterable p1) {
        p0.addAllLogs(p1);
        return;
    }

    public static void access$30000(TombstoneProtos$LogBuffer p0) {
        p0.clearLogs();
        return;
    }

    public static void access$30100(TombstoneProtos$LogBuffer p0, int p1) {
        p0.removeLogs(p1);
        return;
    }

    private void addAllLogs(Iterable p0) {
        TombstoneProtos$LogBuffer.ensureLogsIsMutable();
        a.addAll(p0, logs_);
        return;
    }

    private void addLogs(int p0, TombstoneProtos$LogMessage p1) {
        p1.getClass();
        TombstoneProtos$LogBuffer.ensureLogsIsMutable();
        logs_.add(p0, p1);
        return;
    }

    private void addLogs(TombstoneProtos$LogMessage p0) {
        p0.getClass();
        TombstoneProtos$LogBuffer.ensureLogsIsMutable();
        logs_.add(p0);
        return;
    }

    private void clearLogs() {
        l1.emptyProtobufList();
        logs_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearName() {
        TombstoneProtos$LogBuffer.getDefaultInstance();
        TombstoneProtos$LogBuffer.getName();
        name_ = TombstoneProtos$LogBuffer.getName(..);
        return;
    }

    private void ensureLogsIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(logs_);
        logs_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    public static TombstoneProtos$LogBuffer getDefaultInstance() {
        return TombstoneProtos$LogBuffer.DEFAULT_INSTANCE;
    }

    public static n newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static n newBuilder(TombstoneProtos$LogBuffer p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$LogBuffer parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$LogBuffer parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$LogBuffer parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogBuffer parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogBuffer parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogBuffer parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogBuffer parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogBuffer parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogBuffer parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogBuffer parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogBuffer parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogBuffer parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void removeLogs(int p0) {
        TombstoneProtos$LogBuffer.ensureLogsIsMutable();
        logs_.remove(p0);
        return;
    }

    private void setLogs(int p0, TombstoneProtos$LogMessage p1) {
        p1.getClass();
        TombstoneProtos$LogBuffer.ensureLogsIsMutable();
        logs_.set(p0, p1);
        return;
    }

    private void setName(String p0) {
        p0.getClass();
        name_ = p0;
        return;
    }

    private void setNameBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        name_ = ByteString.m(..);
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_59;
        if (if-eq(Enum.ordinal(..), 2)) goto L_46;
        if (if-eq(Enum.ordinal(..), 3)) goto L_40;
        if (if-eq(Enum.ordinal(..), 4)) goto L_36;
        if (if-eq(Enum.ordinal(..), 5)) goto L_33;
        if (if-ne(Enum.ordinal(..), 6)) goto L_31;
        if (if-nez(TombstoneProtos$LogBuffer.PARSER)) goto L_30;
        if (if-nez(TombstoneProtos$LogBuffer.PARSER)) goto L_2c;
        new f72(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2c:
        return new f72(..);
      L_2e:
        throw new f72(..);
      L_30:
        return new f72(..);
      L_31:
        throw 0;
      L_33:
        return TombstoneProtos$LogBuffer.DEFAULT_INSTANCE;
      L_36:
        TombstoneProtos$LogBuffer.access$29200();
        new i1(TombstoneProtos$LogBuffer.access$29200(..));
        return new i1(..);
      L_40:
        new TombstoneProtos$LogBuffer();
        return new TombstoneProtos$LogBuffer(..);
      L_46:
        l1.newMessageInfo(TombstoneProtos$LogBuffer.DEFAULT_INSTANCE, "����������Ȉ", TombstoneProtos$LogBuffer.<init>(..));
        return l1.newMessageInfo(..);
      L_59:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public TombstoneProtos$LogMessage getLogs(int p0) {
        logs_.get(p0);
        return List.get(..);
    }

    public int getLogsCount() {
        logs_.size();
        return List.size(..);
    }

    public List getLogsList() {
        return logs_;
    }

    public q getLogsOrBuilder(int p0) {
        logs_.get(p0);
        return List.get(..);
    }

    public List getLogsOrBuilderList() {
        return logs_;
    }

    public String getName() {
        return name_;
    }

    public ByteString getNameBytes() {
        ByteString.d(name_);
        return ByteString.d(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$LogMessage
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$LogMessage extends l1 {
    private static final TombstoneProtos$LogMessage DEFAULT_INSTANCE = null;
    public static final int MESSAGE_FIELD_NUMBER = 6;
    private static dh4 PARSER = null;
    public static final int PID_FIELD_NUMBER = 2;
    public static final int PRIORITY_FIELD_NUMBER = 4;
    public static final int TAG_FIELD_NUMBER = 5;
    public static final int TID_FIELD_NUMBER = 3;
    public static final int TIMESTAMP_FIELD_NUMBER = 1;
    private String message_;
    private int pid_;
    private int priority_;
    private String tag_;
    private int tid_;
    private String timestamp_;

    static <clinit>() {
        new TombstoneProtos$LogMessage();
        DEFAULT_INSTANCE = new TombstoneProtos$LogMessage(..);
        l1.registerDefaultInstance(TombstoneProtos$LogMessage.class, new TombstoneProtos$LogMessage(..));
        return;
    }

    private TombstoneProtos$LogMessage() {
        new l1();
        timestamp_ = "";
        tag_ = "";
        message_ = "";
        return;
    }

    public static TombstoneProtos$LogMessage access$30300() {
        return TombstoneProtos$LogMessage.DEFAULT_INSTANCE;
    }

    public static void access$30400(TombstoneProtos$LogMessage p0, String p1) {
        p0.setTimestamp(p1);
        return;
    }

    public static void access$30500(TombstoneProtos$LogMessage p0) {
        p0.clearTimestamp();
        return;
    }

    public static void access$30600(TombstoneProtos$LogMessage p0, ByteString p1) {
        p0.setTimestampBytes(p1);
        return;
    }

    public static void access$30700(TombstoneProtos$LogMessage p0, int p1) {
        p0.setPid(p1);
        return;
    }

    public static void access$30800(TombstoneProtos$LogMessage p0) {
        p0.clearPid();
        return;
    }

    public static void access$30900(TombstoneProtos$LogMessage p0, int p1) {
        p0.setTid(p1);
        return;
    }

    public static void access$31000(TombstoneProtos$LogMessage p0) {
        p0.clearTid();
        return;
    }

    public static void access$31100(TombstoneProtos$LogMessage p0, int p1) {
        p0.setPriority(p1);
        return;
    }

    public static void access$31200(TombstoneProtos$LogMessage p0) {
        p0.clearPriority();
        return;
    }

    public static void access$31300(TombstoneProtos$LogMessage p0, String p1) {
        p0.setTag(p1);
        return;
    }

    public static void access$31400(TombstoneProtos$LogMessage p0) {
        p0.clearTag();
        return;
    }

    public static void access$31500(TombstoneProtos$LogMessage p0, ByteString p1) {
        p0.setTagBytes(p1);
        return;
    }

    public static void access$31600(TombstoneProtos$LogMessage p0, String p1) {
        p0.setMessage(p1);
        return;
    }

    public static void access$31700(TombstoneProtos$LogMessage p0) {
        p0.clearMessage();
        return;
    }

    public static void access$31800(TombstoneProtos$LogMessage p0, ByteString p1) {
        p0.setMessageBytes(p1);
        return;
    }

    private void clearMessage() {
        TombstoneProtos$LogMessage.getDefaultInstance();
        TombstoneProtos$LogMessage.getMessage();
        message_ = TombstoneProtos$LogMessage.getMessage(..);
        return;
    }

    private void clearPid() {
        pid_ = 0;
        return;
    }

    private void clearPriority() {
        priority_ = 0;
        return;
    }

    private void clearTag() {
        TombstoneProtos$LogMessage.getDefaultInstance();
        TombstoneProtos$LogMessage.getTag();
        tag_ = TombstoneProtos$LogMessage.getTag(..);
        return;
    }

    private void clearTid() {
        tid_ = 0;
        return;
    }

    private void clearTimestamp() {
        TombstoneProtos$LogMessage.getDefaultInstance();
        TombstoneProtos$LogMessage.getTimestamp();
        timestamp_ = TombstoneProtos$LogMessage.getTimestamp(..);
        return;
    }

    public static TombstoneProtos$LogMessage getDefaultInstance() {
        return TombstoneProtos$LogMessage.DEFAULT_INSTANCE;
    }

    public static p newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static p newBuilder(TombstoneProtos$LogMessage p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$LogMessage parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$LogMessage parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$LogMessage parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogMessage parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogMessage parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogMessage parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogMessage parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogMessage parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogMessage parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogMessage parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogMessage parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$LogMessage parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void setMessage(String p0) {
        p0.getClass();
        message_ = p0;
        return;
    }

    private void setMessageBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        message_ = ByteString.m(..);
        return;
    }

    private void setPid(int p0) {
        pid_ = p0;
        return;
    }

    private void setPriority(int p0) {
        priority_ = p0;
        return;
    }

    private void setTag(String p0) {
        p0.getClass();
        tag_ = p0;
        return;
    }

    private void setTagBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        tag_ = ByteString.m(..);
        return;
    }

    private void setTid(int p0) {
        tid_ = p0;
        return;
    }

    private void setTimestamp(String p0) {
        p0.getClass();
        timestamp_ = p0;
        return;
    }

    private void setTimestampBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        timestamp_ = ByteString.m(..);
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_60;
        if (if-eq(Enum.ordinal(..), 2)) goto L_47;
        if (if-eq(Enum.ordinal(..), 3)) goto L_41;
        if (if-eq(Enum.ordinal(..), 4)) goto L_37;
        if (if-eq(Enum.ordinal(..), 5)) goto L_34;
        if (if-ne(Enum.ordinal(..), 6)) goto L_32;
        if (if-nez(TombstoneProtos$LogMessage.PARSER)) goto L_31;
        if (if-nez(TombstoneProtos$LogMessage.PARSER)) goto L_2d;
        new f72(TombstoneProtos$LogMessage.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2d:
        return v0;
      L_2f:
        throw v0;
      L_31:
        return v0;
      L_32:
        throw 0;
      L_34:
        return TombstoneProtos$LogMessage.DEFAULT_INSTANCE;
      L_37:
        TombstoneProtos$LogMessage.access$30300();
        new i1(TombstoneProtos$LogMessage.access$30300(..));
        return new i1(..);
      L_41:
        new TombstoneProtos$LogMessage();
        return new TombstoneProtos$LogMessage(..);
      L_47:
        l1.newMessageInfo(TombstoneProtos$LogMessage.DEFAULT_INSTANCE, "������������ȈȈȈ", TombstoneProtos$LogMessage.<init>(..));
        return l1.newMessageInfo(..);
      L_60:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public String getMessage() {
        return message_;
    }

    public ByteString getMessageBytes() {
        ByteString.d(message_);
        return ByteString.d(..);
    }

    public int getPid() {
        return pid_;
    }

    public int getPriority() {
        return priority_;
    }

    public String getTag() {
        return tag_;
    }

    public ByteString getTagBytes() {
        ByteString.d(tag_);
        return ByteString.d(..);
    }

    public int getTid() {
        return tid_;
    }

    public String getTimestamp() {
        return timestamp_;
    }

    public ByteString getTimestampBytes() {
        ByteString.d(timestamp_);
        return ByteString.d(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$MemoryDump
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$MemoryDump extends l1 {
    public static final int ARM_MTE_METADATA_FIELD_NUMBER = 6;
    public static final int BEGIN_ADDRESS_FIELD_NUMBER = 3;
    private static final TombstoneProtos$MemoryDump DEFAULT_INSTANCE = null;
    public static final int MAPPING_NAME_FIELD_NUMBER = 2;
    public static final int MEMORY_FIELD_NUMBER = 4;
    private static dh4 PARSER = null;
    public static final int REGISTER_NAME_FIELD_NUMBER = 1;
    private long beginAddress_;
    private String mappingName_;
    private ByteString memory_;
    private int metadataCase_;
    private Object metadata_;
    private String registerName_;

    static <clinit>() {
        new TombstoneProtos$MemoryDump();
        DEFAULT_INSTANCE = new TombstoneProtos$MemoryDump(..);
        l1.registerDefaultInstance(TombstoneProtos$MemoryDump.class, new TombstoneProtos$MemoryDump(..));
        return;
    }

    private TombstoneProtos$MemoryDump() {
        new l1();
        metadataCase_ = 0;
        registerName_ = "";
        mappingName_ = "";
        memory_ = ByteString.e;
        return;
    }

    public static TombstoneProtos$MemoryDump access$24200() {
        return TombstoneProtos$MemoryDump.DEFAULT_INSTANCE;
    }

    public static void access$24300(TombstoneProtos$MemoryDump p0) {
        p0.clearMetadata();
        return;
    }

    public static void access$24400(TombstoneProtos$MemoryDump p0, String p1) {
        p0.setRegisterName(p1);
        return;
    }

    public static void access$24500(TombstoneProtos$MemoryDump p0) {
        p0.clearRegisterName();
        return;
    }

    public static void access$24600(TombstoneProtos$MemoryDump p0, ByteString p1) {
        p0.setRegisterNameBytes(p1);
        return;
    }

    public static void access$24700(TombstoneProtos$MemoryDump p0, String p1) {
        p0.setMappingName(p1);
        return;
    }

    public static void access$24800(TombstoneProtos$MemoryDump p0) {
        p0.clearMappingName();
        return;
    }

    public static void access$24900(TombstoneProtos$MemoryDump p0, ByteString p1) {
        p0.setMappingNameBytes(p1);
        return;
    }

    public static void access$25000(TombstoneProtos$MemoryDump p0, long p1) {
        p0.setBeginAddress(p1, v2);
        return;
    }

    public static void access$25100(TombstoneProtos$MemoryDump p0) {
        p0.clearBeginAddress();
        return;
    }

    public static void access$25200(TombstoneProtos$MemoryDump p0, ByteString p1) {
        p0.setMemory(p1);
        return;
    }

    public static void access$25300(TombstoneProtos$MemoryDump p0) {
        p0.clearMemory();
        return;
    }

    public static void access$25400(TombstoneProtos$MemoryDump p0, TombstoneProtos$ArmMTEMetadata p1) {
        p0.setArmMteMetadata(p1);
        return;
    }

    public static void access$25500(TombstoneProtos$MemoryDump p0, TombstoneProtos$ArmMTEMetadata p1) {
        p0.mergeArmMteMetadata(p1);
        return;
    }

    public static void access$25600(TombstoneProtos$MemoryDump p0) {
        p0.clearArmMteMetadata();
        return;
    }

    private void clearArmMteMetadata() {
        if (if-ne(metadataCase_, 6)) goto L_b;
        metadataCase_ = 0;
        metadata_ = 0;
      L_b:
        return;
    }

    private void clearBeginAddress() {
        beginAddress_ = 0L;
        return;
    }

    private void clearMappingName() {
        TombstoneProtos$MemoryDump.getDefaultInstance();
        TombstoneProtos$MemoryDump.getMappingName();
        mappingName_ = TombstoneProtos$MemoryDump.getMappingName(..);
        return;
    }

    private void clearMemory() {
        TombstoneProtos$MemoryDump.getDefaultInstance();
        TombstoneProtos$MemoryDump.getMemory();
        memory_ = TombstoneProtos$MemoryDump.getMemory(..);
        return;
    }

    private void clearMetadata() {
        metadataCase_ = 0;
        metadata_ = 0;
        return;
    }

    private void clearRegisterName() {
        TombstoneProtos$MemoryDump.getDefaultInstance();
        TombstoneProtos$MemoryDump.getRegisterName();
        registerName_ = TombstoneProtos$MemoryDump.getRegisterName(..);
        return;
    }

    public static TombstoneProtos$MemoryDump getDefaultInstance() {
        return TombstoneProtos$MemoryDump.DEFAULT_INSTANCE;
    }

    private void mergeArmMteMetadata(TombstoneProtos$ArmMTEMetadata p0) {
        p0.getClass();
        if (if-ne(metadataCase_, 6)) goto L_25;
        TombstoneProtos$ArmMTEMetadata.getDefaultInstance();
        if (if-eq(metadata_, TombstoneProtos$ArmMTEMetadata.getDefaultInstance(..))) goto L_25;
        TombstoneProtos$ArmMTEMetadata.newBuilder(metadata_);
        i1.mergeFrom(p0);
        i1.mergeFrom(..).buildPartial();
        metadata_ = i1.buildPartial(..);
      L_25:
        metadata_ = i1.buildPartial(..);
      L_27:
        metadataCase_ = 6;
        return;
    }

    public static r newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static r newBuilder(TombstoneProtos$MemoryDump p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$MemoryDump parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$MemoryDump parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$MemoryDump parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryDump parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryDump parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryDump parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryDump parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryDump parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryDump parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryDump parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryDump parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryDump parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void setArmMteMetadata(TombstoneProtos$ArmMTEMetadata p0) {
        p0.getClass();
        metadata_ = p0;
        metadataCase_ = 6;
        return;
    }

    private void setBeginAddress(long p0) {
        beginAddress_ = p0;
        return;
    }

    private void setMappingName(String p0) {
        p0.getClass();
        mappingName_ = p0;
        return;
    }

    private void setMappingNameBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        mappingName_ = ByteString.m(..);
        return;
    }

    private void setMemory(ByteString p0) {
        p0.getClass();
        memory_ = p0;
        return;
    }

    private void setRegisterName(String p0) {
        p0.getClass();
        registerName_ = p0;
        return;
    }

    private void setRegisterNameBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        registerName_ = ByteString.m(..);
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_62;
        if (if-eq(Enum.ordinal(..), 2)) goto L_47;
        if (if-eq(Enum.ordinal(..), 3)) goto L_41;
        if (if-eq(Enum.ordinal(..), 4)) goto L_37;
        if (if-eq(Enum.ordinal(..), 5)) goto L_34;
        if (if-ne(Enum.ordinal(..), 6)) goto L_32;
        if (if-nez(TombstoneProtos$MemoryDump.PARSER)) goto L_31;
        if (if-nez(TombstoneProtos$MemoryDump.PARSER)) goto L_2d;
        new f72(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2d:
        return v0;
      L_2f:
        throw v0;
      L_31:
        return v0;
      L_32:
        throw 0;
      L_34:
        return TombstoneProtos$MemoryDump.DEFAULT_INSTANCE;
      L_37:
        TombstoneProtos$MemoryDump.access$24200();
        new i1(TombstoneProtos$MemoryDump.access$24200(..));
        return new i1(..);
      L_41:
        new TombstoneProtos$MemoryDump();
        return new TombstoneProtos$MemoryDump(..);
      L_47:
        l1.newMessageInfo(TombstoneProtos$MemoryDump.DEFAULT_INSTANCE, "����������ȈȈ\n<��", TombstoneProtos$MemoryDump.<init>(..));
        return l1.newMessageInfo(..);
      L_62:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public TombstoneProtos$ArmMTEMetadata getArmMteMetadata() {
        if (if-ne(metadataCase_, 6)) goto L_a;
        return metadata_;
      L_a:
        TombstoneProtos$ArmMTEMetadata.getDefaultInstance();
        return TombstoneProtos$ArmMTEMetadata.getDefaultInstance(..);
    }

    public long getBeginAddress() {
        return beginAddress_;
    }

    public String getMappingName() {
        return mappingName_;
    }

    public ByteString getMappingNameBytes() {
        ByteString.d(mappingName_);
        return ByteString.d(..);
    }

    public ByteString getMemory() {
        return memory_;
    }

    public TombstoneProtos$MemoryDump$MetadataCase getMetadataCase() {
        TombstoneProtos$MemoryDump$MetadataCase.forNumber(metadataCase_);
        return TombstoneProtos$MemoryDump$MetadataCase.forNumber(..);
    }

    public String getRegisterName() {
        return registerName_;
    }

    public ByteString getRegisterNameBytes() {
        ByteString.d(registerName_);
        return ByteString.d(..);
    }

    public boolean hasArmMteMetadata() {
        if (if-ne(metadataCase_, 6)) goto L_7;
        return 1;
      L_7:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$MemoryDump$MetadataCase
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$MemoryDump$MetadataCase extends Enum {
    private static final TombstoneProtos$MemoryDump$MetadataCase[] $VALUES;
    public static final TombstoneProtos$MemoryDump$MetadataCase ARM_MTE_METADATA;
    public static final TombstoneProtos$MemoryDump$MetadataCase METADATA_NOT_SET;
    private final int value;

    private static TombstoneProtos$MemoryDump$MetadataCase[] $values() {
        return v0;
    }

    static <clinit>() {
        new TombstoneProtos$MemoryDump$MetadataCase("ARM_MTE_METADATA", 0, 6);
        ARM_MTE_METADATA = new TombstoneProtos$MemoryDump$MetadataCase(..);
        new TombstoneProtos$MemoryDump$MetadataCase("METADATA_NOT_SET", 1, 0);
        METADATA_NOT_SET = new TombstoneProtos$MemoryDump$MetadataCase(..);
        TombstoneProtos$MemoryDump$MetadataCase.$values();
        $VALUES = TombstoneProtos$MemoryDump$MetadataCase.$values(..);
        return;
    }

    private TombstoneProtos$MemoryDump$MetadataCase(String p0, int p1, int p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static TombstoneProtos$MemoryDump$MetadataCase forNumber(int p0) {
        if (if-eqz(p0)) goto L_a;
        if (if-eq(p0, 6)) goto L_7;
        return 0;
      L_7:
        return TombstoneProtos$MemoryDump$MetadataCase.ARM_MTE_METADATA;
      L_a:
        return TombstoneProtos$MemoryDump$MetadataCase.METADATA_NOT_SET;
    }

    public static TombstoneProtos$MemoryDump$MetadataCase valueOf(int p0) {
        TombstoneProtos$MemoryDump$MetadataCase.forNumber(p0);
        return TombstoneProtos$MemoryDump$MetadataCase.forNumber(..);
    }

    public static TombstoneProtos$MemoryDump$MetadataCase valueOf(String p0) {
        Enum.valueOf(TombstoneProtos$MemoryDump$MetadataCase.class, p0);
        return Enum.valueOf(..);
    }

    public static TombstoneProtos$MemoryDump$MetadataCase[] values() {
        TombstoneProtos$MemoryDump$MetadataCase[].clone();
        return TombstoneProtos$MemoryDump$MetadataCase[].clone(..);
    }

    public int getNumber() {
        return value;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$MemoryError
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$MemoryError extends l1 {
    private static final TombstoneProtos$MemoryError DEFAULT_INSTANCE = null;
    public static final int HEAP_FIELD_NUMBER = 3;
    private static dh4 PARSER = null;
    public static final int TOOL_FIELD_NUMBER = 1;
    public static final int TYPE_FIELD_NUMBER = 2;
    private int locationCase_;
    private Object location_;
    private int tool_;
    private int type_;

    static <clinit>() {
        new TombstoneProtos$MemoryError();
        DEFAULT_INSTANCE = new TombstoneProtos$MemoryError(..);
        l1.registerDefaultInstance(TombstoneProtos$MemoryError.class, new TombstoneProtos$MemoryError(..));
        return;
    }

    private TombstoneProtos$MemoryError() {
        new l1();
        locationCase_ = 0;
        return;
    }

    public static TombstoneProtos$MemoryError access$15000() {
        return TombstoneProtos$MemoryError.DEFAULT_INSTANCE;
    }

    public static void access$15100(TombstoneProtos$MemoryError p0) {
        p0.clearLocation();
        return;
    }

    public static void access$15200(TombstoneProtos$MemoryError p0, int p1) {
        p0.setToolValue(p1);
        return;
    }

    public static void access$15300(TombstoneProtos$MemoryError p0, TombstoneProtos$MemoryError$Tool p1) {
        p0.setTool(p1);
        return;
    }

    public static void access$15400(TombstoneProtos$MemoryError p0) {
        p0.clearTool();
        return;
    }

    public static void access$15500(TombstoneProtos$MemoryError p0, int p1) {
        p0.setTypeValue(p1);
        return;
    }

    public static void access$15600(TombstoneProtos$MemoryError p0, TombstoneProtos$MemoryError$Type p1) {
        p0.setType(p1);
        return;
    }

    public static void access$15700(TombstoneProtos$MemoryError p0) {
        p0.clearType();
        return;
    }

    public static void access$15800(TombstoneProtos$MemoryError p0, TombstoneProtos$HeapObject p1) {
        p0.setHeap(p1);
        return;
    }

    public static void access$15900(TombstoneProtos$MemoryError p0, TombstoneProtos$HeapObject p1) {
        p0.mergeHeap(p1);
        return;
    }

    public static void access$16000(TombstoneProtos$MemoryError p0) {
        p0.clearHeap();
        return;
    }

    private void clearHeap() {
        if (if-ne(locationCase_, 3)) goto L_b;
        locationCase_ = 0;
        location_ = 0;
      L_b:
        return;
    }

    private void clearLocation() {
        locationCase_ = 0;
        location_ = 0;
        return;
    }

    private void clearTool() {
        tool_ = 0;
        return;
    }

    private void clearType() {
        type_ = 0;
        return;
    }

    public static TombstoneProtos$MemoryError getDefaultInstance() {
        return TombstoneProtos$MemoryError.DEFAULT_INSTANCE;
    }

    private void mergeHeap(TombstoneProtos$HeapObject p0) {
        p0.getClass();
        if (if-ne(locationCase_, 3)) goto L_25;
        TombstoneProtos$HeapObject.getDefaultInstance();
        if (if-eq(location_, TombstoneProtos$HeapObject.getDefaultInstance(..))) goto L_25;
        TombstoneProtos$HeapObject.newBuilder(location_);
        i1.mergeFrom(p0);
        i1.mergeFrom(..).buildPartial();
        location_ = i1.buildPartial(..);
      L_25:
        location_ = i1.buildPartial(..);
      L_27:
        locationCase_ = 3;
        return;
    }

    public static t newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static t newBuilder(TombstoneProtos$MemoryError p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$MemoryError parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$MemoryError parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$MemoryError parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryError parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryError parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryError parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryError parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryError parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryError parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryError parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryError parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryError parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void setHeap(TombstoneProtos$HeapObject p0) {
        p0.getClass();
        location_ = p0;
        locationCase_ = 3;
        return;
    }

    private void setTool(TombstoneProtos$MemoryError$Tool p0) {
        p0.getNumber();
        tool_ = TombstoneProtos$MemoryError$Tool.getNumber(..);
        return;
    }

    private void setToolValue(int p0) {
        tool_ = p0;
        return;
    }

    private void setType(TombstoneProtos$MemoryError$Type p0) {
        p0.getNumber();
        type_ = TombstoneProtos$MemoryError$Type.getNumber(..);
        return;
    }

    private void setTypeValue(int p0) {
        type_ = p0;
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_5d;
        if (if-eq(Enum.ordinal(..), 2)) goto L_46;
        if (if-eq(Enum.ordinal(..), 3)) goto L_40;
        if (if-eq(Enum.ordinal(..), 4)) goto L_36;
        if (if-eq(Enum.ordinal(..), 5)) goto L_33;
        if (if-ne(Enum.ordinal(..), 6)) goto L_31;
        if (if-nez(TombstoneProtos$MemoryError.PARSER)) goto L_30;
        if (if-nez(TombstoneProtos$MemoryError.PARSER)) goto L_2c;
        new f72(TombstoneProtos$MemoryError.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2c:
        return new f72(..);
      L_2e:
        throw new f72(..);
      L_30:
        return new f72(..);
      L_31:
        throw 0;
      L_33:
        return TombstoneProtos$MemoryError.DEFAULT_INSTANCE;
      L_36:
        TombstoneProtos$MemoryError.access$15000();
        new i1(TombstoneProtos$MemoryError.access$15000(..));
        return new i1(..);
      L_40:
        new TombstoneProtos$MemoryError();
        return new TombstoneProtos$MemoryError(..);
      L_46:
        l1.newMessageInfo(TombstoneProtos$MemoryError.DEFAULT_INSTANCE, "����������<��", TombstoneProtos$MemoryError.<init>(..));
        return l1.newMessageInfo(..);
      L_5d:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public TombstoneProtos$HeapObject getHeap() {
        if (if-ne(locationCase_, 3)) goto L_a;
        return location_;
      L_a:
        TombstoneProtos$HeapObject.getDefaultInstance();
        return TombstoneProtos$HeapObject.getDefaultInstance(..);
    }

    public TombstoneProtos$MemoryError$LocationCase getLocationCase() {
        TombstoneProtos$MemoryError$LocationCase.forNumber(locationCase_);
        return TombstoneProtos$MemoryError$LocationCase.forNumber(..);
    }

    public TombstoneProtos$MemoryError$Tool getTool() {
        TombstoneProtos$MemoryError$Tool.forNumber(tool_);
        if (if-nez(TombstoneProtos$MemoryError$Tool.forNumber(..))) goto L_a;
      L_a:
        return TombstoneProtos$MemoryError$Tool.UNRECOGNIZED;
    }

    public int getToolValue() {
        return tool_;
    }

    public TombstoneProtos$MemoryError$Type getType() {
        TombstoneProtos$MemoryError$Type.forNumber(type_);
        if (if-nez(TombstoneProtos$MemoryError$Type.forNumber(..))) goto L_a;
      L_a:
        return TombstoneProtos$MemoryError$Type.UNRECOGNIZED;
    }

    public int getTypeValue() {
        return type_;
    }

    public boolean hasHeap() {
        if (if-ne(locationCase_, 3)) goto L_7;
        return 1;
      L_7:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$MemoryError$LocationCase
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$MemoryError$LocationCase extends Enum {
    private static final TombstoneProtos$MemoryError$LocationCase[] $VALUES;
    public static final TombstoneProtos$MemoryError$LocationCase HEAP;
    public static final TombstoneProtos$MemoryError$LocationCase LOCATION_NOT_SET;
    private final int value;

    private static TombstoneProtos$MemoryError$LocationCase[] $values() {
        return v0;
    }

    static <clinit>() {
        new TombstoneProtos$MemoryError$LocationCase("HEAP", 0, 3);
        HEAP = new TombstoneProtos$MemoryError$LocationCase(..);
        new TombstoneProtos$MemoryError$LocationCase("LOCATION_NOT_SET", 1, 0);
        LOCATION_NOT_SET = new TombstoneProtos$MemoryError$LocationCase(..);
        TombstoneProtos$MemoryError$LocationCase.$values();
        $VALUES = TombstoneProtos$MemoryError$LocationCase.$values(..);
        return;
    }

    private TombstoneProtos$MemoryError$LocationCase(String p0, int p1, int p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static TombstoneProtos$MemoryError$LocationCase forNumber(int p0) {
        if (if-eqz(p0)) goto L_a;
        if (if-eq(p0, 3)) goto L_7;
        return 0;
      L_7:
        return TombstoneProtos$MemoryError$LocationCase.HEAP;
      L_a:
        return TombstoneProtos$MemoryError$LocationCase.LOCATION_NOT_SET;
    }

    public static TombstoneProtos$MemoryError$LocationCase valueOf(int p0) {
        TombstoneProtos$MemoryError$LocationCase.forNumber(p0);
        return TombstoneProtos$MemoryError$LocationCase.forNumber(..);
    }

    public static TombstoneProtos$MemoryError$LocationCase valueOf(String p0) {
        Enum.valueOf(TombstoneProtos$MemoryError$LocationCase.class, p0);
        return Enum.valueOf(..);
    }

    public static TombstoneProtos$MemoryError$LocationCase[] values() {
        TombstoneProtos$MemoryError$LocationCase[].clone();
        return TombstoneProtos$MemoryError$LocationCase[].clone(..);
    }

    public int getNumber() {
        return value;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$MemoryError$Tool
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$MemoryError$Tool extends Enum {
    private static final TombstoneProtos$MemoryError$Tool[] $VALUES = null;
    public static final TombstoneProtos$MemoryError$Tool GWP_ASAN = null;
    public static final int GWP_ASAN_VALUE = 0;
    public static final TombstoneProtos$MemoryError$Tool SCUDO = null;
    public static final int SCUDO_VALUE = 1;
    public static final TombstoneProtos$MemoryError$Tool UNRECOGNIZED;
    private static final uq2 internalValueMap;
    private final int value;

    private static TombstoneProtos$MemoryError$Tool[] $values() {
        return v0;
    }

    static <clinit>() {
        new TombstoneProtos$MemoryError$Tool("GWP_ASAN", 0, 0);
        GWP_ASAN = new TombstoneProtos$MemoryError$Tool(..);
        new TombstoneProtos$MemoryError$Tool("SCUDO", 1, 1);
        SCUDO = new TombstoneProtos$MemoryError$Tool(..);
        new TombstoneProtos$MemoryError$Tool("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = new TombstoneProtos$MemoryError$Tool(..);
        TombstoneProtos$MemoryError$Tool.$values();
        $VALUES = TombstoneProtos$MemoryError$Tool.$values(..);
        new Object();
        internalValueMap = new Object(..);
        return;
    }

    private TombstoneProtos$MemoryError$Tool(String p0, int p1, int p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static TombstoneProtos$MemoryError$Tool forNumber(int p0) {
        if (if-eqz(p0)) goto L_a;
        if (if-eq(p0, 1)) goto L_7;
        return 0;
      L_7:
        return TombstoneProtos$MemoryError$Tool.SCUDO;
      L_a:
        return TombstoneProtos$MemoryError$Tool.GWP_ASAN;
    }

    public static uq2 internalGetValueMap() {
        return TombstoneProtos$MemoryError$Tool.internalValueMap;
    }

    public static vq2 internalGetVerifier() {
        return v.a;
    }

    public static TombstoneProtos$MemoryError$Tool valueOf(int p0) {
        TombstoneProtos$MemoryError$Tool.forNumber(p0);
        return TombstoneProtos$MemoryError$Tool.forNumber(..);
    }

    public static TombstoneProtos$MemoryError$Tool valueOf(String p0) {
        Enum.valueOf(TombstoneProtos$MemoryError$Tool.class, p0);
        return Enum.valueOf(..);
    }

    public static TombstoneProtos$MemoryError$Tool[] values() {
        TombstoneProtos$MemoryError$Tool[].clone();
        return TombstoneProtos$MemoryError$Tool[].clone(..);
    }

    public final int getNumber() {
        if (if-eq(this, TombstoneProtos$MemoryError$Tool.UNRECOGNIZED)) goto L_7;
        return value;
      L_7:
        ra0.j("Can't get the number of an unknown enum value.");
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$MemoryError$Type
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$MemoryError$Type extends Enum {
    private static final TombstoneProtos$MemoryError$Type[] $VALUES = null;
    public static final TombstoneProtos$MemoryError$Type BUFFER_OVERFLOW = null;
    public static final int BUFFER_OVERFLOW_VALUE = 4;
    public static final TombstoneProtos$MemoryError$Type BUFFER_UNDERFLOW = null;
    public static final int BUFFER_UNDERFLOW_VALUE = 5;
    public static final TombstoneProtos$MemoryError$Type DOUBLE_FREE = null;
    public static final int DOUBLE_FREE_VALUE = 2;
    public static final TombstoneProtos$MemoryError$Type INVALID_FREE = null;
    public static final int INVALID_FREE_VALUE = 3;
    public static final TombstoneProtos$MemoryError$Type UNKNOWN = null;
    public static final int UNKNOWN_VALUE = 0;
    public static final TombstoneProtos$MemoryError$Type UNRECOGNIZED = null;
    public static final TombstoneProtos$MemoryError$Type USE_AFTER_FREE = null;
    public static final int USE_AFTER_FREE_VALUE = 1;
    private static final uq2 internalValueMap;
    private final int value;

    private static TombstoneProtos$MemoryError$Type[] $values() {
        return v0;
    }

    static <clinit>() {
        new TombstoneProtos$MemoryError$Type("UNKNOWN", 0, 0);
        UNKNOWN = new TombstoneProtos$MemoryError$Type(..);
        new TombstoneProtos$MemoryError$Type("USE_AFTER_FREE", 1, 1);
        USE_AFTER_FREE = new TombstoneProtos$MemoryError$Type(..);
        new TombstoneProtos$MemoryError$Type("DOUBLE_FREE", 2, 2);
        DOUBLE_FREE = new TombstoneProtos$MemoryError$Type(..);
        new TombstoneProtos$MemoryError$Type("INVALID_FREE", 3, 3);
        INVALID_FREE = new TombstoneProtos$MemoryError$Type(..);
        new TombstoneProtos$MemoryError$Type("BUFFER_OVERFLOW", 4, 4);
        BUFFER_OVERFLOW = new TombstoneProtos$MemoryError$Type(..);
        new TombstoneProtos$MemoryError$Type("BUFFER_UNDERFLOW", 5, 5);
        BUFFER_UNDERFLOW = new TombstoneProtos$MemoryError$Type(..);
        new TombstoneProtos$MemoryError$Type("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = new TombstoneProtos$MemoryError$Type(..);
        TombstoneProtos$MemoryError$Type.$values();
        $VALUES = TombstoneProtos$MemoryError$Type.$values(..);
        new Object();
        internalValueMap = new Object(..);
        return;
    }

    private TombstoneProtos$MemoryError$Type(String p0, int p1, int p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static TombstoneProtos$MemoryError$Type forNumber(int p0) {
        if (if-eqz(p0)) goto L_22;
        if (if-eq(p0, 1)) goto L_1f;
        if (if-eq(p0, 2)) goto L_1c;
        if (if-eq(p0, 3)) goto L_19;
        if (if-eq(p0, 4)) goto L_16;
        if (if-eq(p0, 5)) goto L_13;
        return 0;
      L_13:
        return TombstoneProtos$MemoryError$Type.BUFFER_UNDERFLOW;
      L_16:
        return TombstoneProtos$MemoryError$Type.BUFFER_OVERFLOW;
      L_19:
        return TombstoneProtos$MemoryError$Type.INVALID_FREE;
      L_1c:
        return TombstoneProtos$MemoryError$Type.DOUBLE_FREE;
      L_1f:
        return TombstoneProtos$MemoryError$Type.USE_AFTER_FREE;
      L_22:
        return TombstoneProtos$MemoryError$Type.UNKNOWN;
    }

    public static uq2 internalGetValueMap() {
        return TombstoneProtos$MemoryError$Type.internalValueMap;
    }

    public static vq2 internalGetVerifier() {
        return x.a;
    }

    public static TombstoneProtos$MemoryError$Type valueOf(int p0) {
        TombstoneProtos$MemoryError$Type.forNumber(p0);
        return TombstoneProtos$MemoryError$Type.forNumber(..);
    }

    public static TombstoneProtos$MemoryError$Type valueOf(String p0) {
        Enum.valueOf(TombstoneProtos$MemoryError$Type.class, p0);
        return Enum.valueOf(..);
    }

    public static TombstoneProtos$MemoryError$Type[] values() {
        TombstoneProtos$MemoryError$Type[].clone();
        return TombstoneProtos$MemoryError$Type[].clone(..);
    }

    public final int getNumber() {
        if (if-eq(this, TombstoneProtos$MemoryError$Type.UNRECOGNIZED)) goto L_7;
        return value;
      L_7:
        ra0.j("Can't get the number of an unknown enum value.");
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$MemoryMapping
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$MemoryMapping extends l1 {
    public static final int BEGIN_ADDRESS_FIELD_NUMBER = 1;
    public static final int BUILD_ID_FIELD_NUMBER = 8;
    private static final TombstoneProtos$MemoryMapping DEFAULT_INSTANCE = null;
    public static final int END_ADDRESS_FIELD_NUMBER = 2;
    public static final int EXECUTE_FIELD_NUMBER = 6;
    public static final int LOAD_BIAS_FIELD_NUMBER = 9;
    public static final int MAPPING_NAME_FIELD_NUMBER = 7;
    public static final int OFFSET_FIELD_NUMBER = 3;
    private static dh4 PARSER = null;
    public static final int READ_FIELD_NUMBER = 4;
    public static final int WRITE_FIELD_NUMBER = 5;
    private long beginAddress_;
    private String buildId_;
    private long endAddress_;
    private boolean execute_;
    private long loadBias_;
    private String mappingName_;
    private long offset_;
    private boolean read_;
    private boolean write_;

    static <clinit>() {
        new TombstoneProtos$MemoryMapping();
        DEFAULT_INSTANCE = new TombstoneProtos$MemoryMapping(..);
        l1.registerDefaultInstance(TombstoneProtos$MemoryMapping.class, new TombstoneProtos$MemoryMapping(..));
        return;
    }

    private TombstoneProtos$MemoryMapping() {
        new l1();
        mappingName_ = "";
        buildId_ = "";
        return;
    }

    public static TombstoneProtos$MemoryMapping access$25800() {
        return TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE;
    }

    public static void access$25900(TombstoneProtos$MemoryMapping p0, long p1) {
        p0.setBeginAddress(p1, v2);
        return;
    }

    public static void access$26000(TombstoneProtos$MemoryMapping p0) {
        p0.clearBeginAddress();
        return;
    }

    public static void access$26100(TombstoneProtos$MemoryMapping p0, long p1) {
        p0.setEndAddress(p1, v2);
        return;
    }

    public static void access$26200(TombstoneProtos$MemoryMapping p0) {
        p0.clearEndAddress();
        return;
    }

    public static void access$26300(TombstoneProtos$MemoryMapping p0, long p1) {
        p0.setOffset(p1, v2);
        return;
    }

    public static void access$26400(TombstoneProtos$MemoryMapping p0) {
        p0.clearOffset();
        return;
    }

    public static void access$26500(TombstoneProtos$MemoryMapping p0, boolean p1) {
        p0.setRead(p1);
        return;
    }

    public static void access$26600(TombstoneProtos$MemoryMapping p0) {
        p0.clearRead();
        return;
    }

    public static void access$26700(TombstoneProtos$MemoryMapping p0, boolean p1) {
        p0.setWrite(p1);
        return;
    }

    public static void access$26800(TombstoneProtos$MemoryMapping p0) {
        p0.clearWrite();
        return;
    }

    public static void access$26900(TombstoneProtos$MemoryMapping p0, boolean p1) {
        p0.setExecute(p1);
        return;
    }

    public static void access$27000(TombstoneProtos$MemoryMapping p0) {
        p0.clearExecute();
        return;
    }

    public static void access$27100(TombstoneProtos$MemoryMapping p0, String p1) {
        p0.setMappingName(p1);
        return;
    }

    public static void access$27200(TombstoneProtos$MemoryMapping p0) {
        p0.clearMappingName();
        return;
    }

    public static void access$27300(TombstoneProtos$MemoryMapping p0, ByteString p1) {
        p0.setMappingNameBytes(p1);
        return;
    }

    public static void access$27400(TombstoneProtos$MemoryMapping p0, String p1) {
        p0.setBuildId(p1);
        return;
    }

    public static void access$27500(TombstoneProtos$MemoryMapping p0) {
        p0.clearBuildId();
        return;
    }

    public static void access$27600(TombstoneProtos$MemoryMapping p0, ByteString p1) {
        p0.setBuildIdBytes(p1);
        return;
    }

    public static void access$27700(TombstoneProtos$MemoryMapping p0, long p1) {
        p0.setLoadBias(p1, v2);
        return;
    }

    public static void access$27800(TombstoneProtos$MemoryMapping p0) {
        p0.clearLoadBias();
        return;
    }

    private void clearBeginAddress() {
        beginAddress_ = 0L;
        return;
    }

    private void clearBuildId() {
        TombstoneProtos$MemoryMapping.getDefaultInstance();
        TombstoneProtos$MemoryMapping.getBuildId();
        buildId_ = TombstoneProtos$MemoryMapping.getBuildId(..);
        return;
    }

    private void clearEndAddress() {
        endAddress_ = 0L;
        return;
    }

    private void clearExecute() {
        execute_ = 0;
        return;
    }

    private void clearLoadBias() {
        loadBias_ = 0L;
        return;
    }

    private void clearMappingName() {
        TombstoneProtos$MemoryMapping.getDefaultInstance();
        TombstoneProtos$MemoryMapping.getMappingName();
        mappingName_ = TombstoneProtos$MemoryMapping.getMappingName(..);
        return;
    }

    private void clearOffset() {
        offset_ = 0L;
        return;
    }

    private void clearRead() {
        read_ = 0;
        return;
    }

    private void clearWrite() {
        write_ = 0;
        return;
    }

    public static TombstoneProtos$MemoryMapping getDefaultInstance() {
        return TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE;
    }

    public static y newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static y newBuilder(TombstoneProtos$MemoryMapping p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$MemoryMapping parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$MemoryMapping parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$MemoryMapping parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryMapping parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryMapping parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryMapping parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryMapping parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryMapping parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryMapping parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryMapping parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryMapping parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$MemoryMapping parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void setBeginAddress(long p0) {
        beginAddress_ = p0;
        return;
    }

    private void setBuildId(String p0) {
        p0.getClass();
        buildId_ = p0;
        return;
    }

    private void setBuildIdBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        buildId_ = ByteString.m(..);
        return;
    }

    private void setEndAddress(long p0) {
        endAddress_ = p0;
        return;
    }

    private void setExecute(boolean p0) {
        execute_ = p0;
        return;
    }

    private void setLoadBias(long p0) {
        loadBias_ = p0;
        return;
    }

    private void setMappingName(String p0) {
        p0.getClass();
        mappingName_ = p0;
        return;
    }

    private void setMappingNameBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        mappingName_ = ByteString.m(..);
        return;
    }

    private void setOffset(long p0) {
        offset_ = p0;
        return;
    }

    private void setRead(boolean p0) {
        read_ = p0;
        return;
    }

    private void setWrite(boolean p0) {
        write_ = p0;
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_66;
        if (if-eq(Enum.ordinal(..), 2)) goto L_47;
        if (if-eq(Enum.ordinal(..), 3)) goto L_41;
        if (if-eq(Enum.ordinal(..), 4)) goto L_37;
        if (if-eq(Enum.ordinal(..), 5)) goto L_34;
        if (if-ne(Enum.ordinal(..), 6)) goto L_32;
        if (if-nez(TombstoneProtos$MemoryMapping.PARSER)) goto L_31;
        if (if-nez(TombstoneProtos$MemoryMapping.PARSER)) goto L_2d;
        new f72(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2d:
        return v0;
      L_2f:
        throw v0;
      L_31:
        return v0;
      L_32:
        throw 0;
      L_34:
        return TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE;
      L_37:
        TombstoneProtos$MemoryMapping.access$25800();
        new i1(TombstoneProtos$MemoryMapping.access$25800(..));
        return new i1(..);
      L_41:
        new TombstoneProtos$MemoryMapping();
        return new TombstoneProtos$MemoryMapping(..);
      L_47:
        l1.newMessageInfo(TombstoneProtos$MemoryMapping.DEFAULT_INSTANCE, "��\t����\t\t������ȈȈ\t", TombstoneProtos$MemoryMapping.<init>(..));
        return l1.newMessageInfo(..);
      L_66:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public long getBeginAddress() {
        return beginAddress_;
    }

    public String getBuildId() {
        return buildId_;
    }

    public ByteString getBuildIdBytes() {
        ByteString.d(buildId_);
        return ByteString.d(..);
    }

    public long getEndAddress() {
        return endAddress_;
    }

    public boolean getExecute() {
        return execute_;
    }

    public long getLoadBias() {
        return loadBias_;
    }

    public String getMappingName() {
        return mappingName_;
    }

    public ByteString getMappingNameBytes() {
        ByteString.d(mappingName_);
        return ByteString.d(..);
    }

    public long getOffset() {
        return offset_;
    }

    public boolean getRead() {
        return read_;
    }

    public boolean getWrite() {
        return write_;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$Register
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$Register extends l1 {
    private static final TombstoneProtos$Register DEFAULT_INSTANCE = null;
    public static final int NAME_FIELD_NUMBER = 1;
    private static dh4 PARSER = null;
    public static final int U64_FIELD_NUMBER = 2;
    private String name_;
    private long u64_;

    static <clinit>() {
        new TombstoneProtos$Register();
        DEFAULT_INSTANCE = new TombstoneProtos$Register(..);
        l1.registerDefaultInstance(TombstoneProtos$Register.class, new TombstoneProtos$Register(..));
        return;
    }

    private TombstoneProtos$Register() {
        new l1();
        name_ = "";
        return;
    }

    public static TombstoneProtos$Register access$17100() {
        return TombstoneProtos$Register.DEFAULT_INSTANCE;
    }

    public static void access$17200(TombstoneProtos$Register p0, String p1) {
        p0.setName(p1);
        return;
    }

    public static void access$17300(TombstoneProtos$Register p0) {
        p0.clearName();
        return;
    }

    public static void access$17400(TombstoneProtos$Register p0, ByteString p1) {
        p0.setNameBytes(p1);
        return;
    }

    public static void access$17500(TombstoneProtos$Register p0, long p1) {
        p0.setU64(p1, v2);
        return;
    }

    public static void access$17600(TombstoneProtos$Register p0) {
        p0.clearU64();
        return;
    }

    private void clearName() {
        TombstoneProtos$Register.getDefaultInstance();
        TombstoneProtos$Register.getName();
        name_ = TombstoneProtos$Register.getName(..);
        return;
    }

    private void clearU64() {
        u64_ = 0L;
        return;
    }

    public static TombstoneProtos$Register getDefaultInstance() {
        return TombstoneProtos$Register.DEFAULT_INSTANCE;
    }

    public static a0 newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static a0 newBuilder(TombstoneProtos$Register p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$Register parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$Register.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$Register parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$Register.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$Register parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$Register.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Register parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Register.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Register parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$Register.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Register parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Register.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Register parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$Register.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Register parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Register.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Register parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$Register.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Register parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Register.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Register parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$Register.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Register parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Register.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void setName(String p0) {
        p0.getClass();
        name_ = p0;
        return;
    }

    private void setNameBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        name_ = ByteString.m(..);
        return;
    }

    private void setU64(long p0) {
        u64_ = p0;
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_57;
        if (if-eq(Enum.ordinal(..), 2)) goto L_46;
        if (if-eq(Enum.ordinal(..), 3)) goto L_40;
        if (if-eq(Enum.ordinal(..), 4)) goto L_36;
        if (if-eq(Enum.ordinal(..), 5)) goto L_33;
        if (if-ne(Enum.ordinal(..), 6)) goto L_31;
        if (if-nez(TombstoneProtos$Register.PARSER)) goto L_30;
        if (if-nez(TombstoneProtos$Register.PARSER)) goto L_2c;
        new f72(TombstoneProtos$Register.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2c:
        return new f72(..);
      L_2e:
        throw new f72(..);
      L_30:
        return new f72(..);
      L_31:
        throw 0;
      L_33:
        return TombstoneProtos$Register.DEFAULT_INSTANCE;
      L_36:
        TombstoneProtos$Register.access$17100();
        new i1(TombstoneProtos$Register.access$17100(..));
        return new i1(..);
      L_40:
        new TombstoneProtos$Register();
        return new TombstoneProtos$Register(..);
      L_46:
        l1.newMessageInfo(TombstoneProtos$Register.DEFAULT_INSTANCE, "������������Ȉ", TombstoneProtos$Register.<init>(..));
        return l1.newMessageInfo(..);
      L_57:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public String getName() {
        return name_;
    }

    public ByteString getNameBytes() {
        ByteString.d(name_);
        return ByteString.d(..);
    }

    public long getU64() {
        return u64_;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$Signal
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$Signal extends l1 {
    public static final int CODE_FIELD_NUMBER = 3;
    public static final int CODE_NAME_FIELD_NUMBER = 4;
    private static final TombstoneProtos$Signal DEFAULT_INSTANCE = null;
    public static final int FAULT_ADDRESS_FIELD_NUMBER = 9;
    public static final int FAULT_ADJACENT_METADATA_FIELD_NUMBER = 10;
    public static final int HAS_FAULT_ADDRESS_FIELD_NUMBER = 8;
    public static final int HAS_SENDER_FIELD_NUMBER = 5;
    public static final int NAME_FIELD_NUMBER = 2;
    public static final int NUMBER_FIELD_NUMBER = 1;
    private static dh4 PARSER = null;
    public static final int SENDER_PID_FIELD_NUMBER = 7;
    public static final int SENDER_UID_FIELD_NUMBER = 6;
    private int bitField0_;
    private String codeName_;
    private int code_;
    private long faultAddress_;
    private TombstoneProtos$MemoryDump faultAdjacentMetadata_;
    private boolean hasFaultAddress_;
    private boolean hasSender_;
    private String name_;
    private int number_;
    private int senderPid_;
    private int senderUid_;

    static <clinit>() {
        new TombstoneProtos$Signal();
        DEFAULT_INSTANCE = new TombstoneProtos$Signal(..);
        l1.registerDefaultInstance(TombstoneProtos$Signal.class, new TombstoneProtos$Signal(..));
        return;
    }

    private TombstoneProtos$Signal() {
        new l1();
        name_ = "";
        codeName_ = "";
        return;
    }

    public static TombstoneProtos$Signal access$10300() {
        return TombstoneProtos$Signal.DEFAULT_INSTANCE;
    }

    public static void access$10400(TombstoneProtos$Signal p0, int p1) {
        p0.setNumber(p1);
        return;
    }

    public static void access$10500(TombstoneProtos$Signal p0) {
        p0.clearNumber();
        return;
    }

    public static void access$10600(TombstoneProtos$Signal p0, String p1) {
        p0.setName(p1);
        return;
    }

    public static void access$10700(TombstoneProtos$Signal p0) {
        p0.clearName();
        return;
    }

    public static void access$10800(TombstoneProtos$Signal p0, ByteString p1) {
        p0.setNameBytes(p1);
        return;
    }

    public static void access$10900(TombstoneProtos$Signal p0, int p1) {
        p0.setCode(p1);
        return;
    }

    public static void access$11000(TombstoneProtos$Signal p0) {
        p0.clearCode();
        return;
    }

    public static void access$11100(TombstoneProtos$Signal p0, String p1) {
        p0.setCodeName(p1);
        return;
    }

    public static void access$11200(TombstoneProtos$Signal p0) {
        p0.clearCodeName();
        return;
    }

    public static void access$11300(TombstoneProtos$Signal p0, ByteString p1) {
        p0.setCodeNameBytes(p1);
        return;
    }

    public static void access$11400(TombstoneProtos$Signal p0, boolean p1) {
        p0.setHasSender(p1);
        return;
    }

    public static void access$11500(TombstoneProtos$Signal p0) {
        p0.clearHasSender();
        return;
    }

    public static void access$11600(TombstoneProtos$Signal p0, int p1) {
        p0.setSenderUid(p1);
        return;
    }

    public static void access$11700(TombstoneProtos$Signal p0) {
        p0.clearSenderUid();
        return;
    }

    public static void access$11800(TombstoneProtos$Signal p0, int p1) {
        p0.setSenderPid(p1);
        return;
    }

    public static void access$11900(TombstoneProtos$Signal p0) {
        p0.clearSenderPid();
        return;
    }

    public static void access$12000(TombstoneProtos$Signal p0, boolean p1) {
        p0.setHasFaultAddress(p1);
        return;
    }

    public static void access$12100(TombstoneProtos$Signal p0) {
        p0.clearHasFaultAddress();
        return;
    }

    public static void access$12200(TombstoneProtos$Signal p0, long p1) {
        p0.setFaultAddress(p1, v2);
        return;
    }

    public static void access$12300(TombstoneProtos$Signal p0) {
        p0.clearFaultAddress();
        return;
    }

    public static void access$12400(TombstoneProtos$Signal p0, TombstoneProtos$MemoryDump p1) {
        p0.setFaultAdjacentMetadata(p1);
        return;
    }

    public static void access$12500(TombstoneProtos$Signal p0, TombstoneProtos$MemoryDump p1) {
        p0.mergeFaultAdjacentMetadata(p1);
        return;
    }

    public static void access$12600(TombstoneProtos$Signal p0) {
        p0.clearFaultAdjacentMetadata();
        return;
    }

    private void clearCode() {
        code_ = 0;
        return;
    }

    private void clearCodeName() {
        TombstoneProtos$Signal.getDefaultInstance();
        TombstoneProtos$Signal.getCodeName();
        codeName_ = TombstoneProtos$Signal.getCodeName(..);
        return;
    }

    private void clearFaultAddress() {
        faultAddress_ = 0L;
        return;
    }

    private void clearFaultAdjacentMetadata() {
        faultAdjacentMetadata_ = 0;
        bitField0_ = bitField0_;
        return;
    }

    private void clearHasFaultAddress() {
        hasFaultAddress_ = 0;
        return;
    }

    private void clearHasSender() {
        hasSender_ = 0;
        return;
    }

    private void clearName() {
        TombstoneProtos$Signal.getDefaultInstance();
        TombstoneProtos$Signal.getName();
        name_ = TombstoneProtos$Signal.getName(..);
        return;
    }

    private void clearNumber() {
        number_ = 0;
        return;
    }

    private void clearSenderPid() {
        senderPid_ = 0;
        return;
    }

    private void clearSenderUid() {
        senderUid_ = 0;
        return;
    }

    public static TombstoneProtos$Signal getDefaultInstance() {
        return TombstoneProtos$Signal.DEFAULT_INSTANCE;
    }

    private void mergeFaultAdjacentMetadata(TombstoneProtos$MemoryDump p0) {
        p0.getClass();
        if (if-eqz(faultAdjacentMetadata_)) goto L_22;
        TombstoneProtos$MemoryDump.getDefaultInstance();
        if (if-eq(faultAdjacentMetadata_, TombstoneProtos$MemoryDump.getDefaultInstance(..))) goto L_22;
        TombstoneProtos$MemoryDump.newBuilder(faultAdjacentMetadata_);
        i1.mergeFrom(p0);
        i1.mergeFrom(..).buildPartial();
        faultAdjacentMetadata_ = i1.buildPartial(..);
      L_22:
        faultAdjacentMetadata_ = i1.buildPartial(..);
      L_24:
        bitField0_ = bitField0_;
        return;
    }

    public static c0 newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static c0 newBuilder(TombstoneProtos$Signal p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$Signal parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$Signal.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$Signal parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$Signal.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$Signal parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$Signal.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Signal parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Signal.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Signal parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$Signal.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Signal parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Signal.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Signal parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$Signal.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Signal parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Signal.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Signal parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$Signal.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Signal parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Signal.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Signal parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$Signal.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Signal parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Signal.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void setCode(int p0) {
        code_ = p0;
        return;
    }

    private void setCodeName(String p0) {
        p0.getClass();
        codeName_ = p0;
        return;
    }

    private void setCodeNameBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        codeName_ = ByteString.m(..);
        return;
    }

    private void setFaultAddress(long p0) {
        faultAddress_ = p0;
        return;
    }

    private void setFaultAdjacentMetadata(TombstoneProtos$MemoryDump p0) {
        p0.getClass();
        faultAdjacentMetadata_ = p0;
        bitField0_ = bitField0_;
        return;
    }

    private void setHasFaultAddress(boolean p0) {
        hasFaultAddress_ = p0;
        return;
    }

    private void setHasSender(boolean p0) {
        hasSender_ = p0;
        return;
    }

    private void setName(String p0) {
        p0.getClass();
        name_ = p0;
        return;
    }

    private void setNameBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        name_ = ByteString.m(..);
        return;
    }

    private void setNumber(int p0) {
        number_ = p0;
        return;
    }

    private void setSenderPid(int p0) {
        senderPid_ = p0;
        return;
    }

    private void setSenderUid(int p0) {
        senderUid_ = p0;
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_6a;
        if (if-eq(Enum.ordinal(..), 2)) goto L_47;
        if (if-eq(Enum.ordinal(..), 3)) goto L_41;
        if (if-eq(Enum.ordinal(..), 4)) goto L_37;
        if (if-eq(Enum.ordinal(..), 5)) goto L_34;
        if (if-ne(Enum.ordinal(..), 6)) goto L_32;
        if (if-nez(TombstoneProtos$Signal.PARSER)) goto L_31;
        if (if-nez(TombstoneProtos$Signal.PARSER)) goto L_2d;
        new f72(TombstoneProtos$Signal.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2d:
        return v0;
      L_2f:
        throw v0;
      L_31:
        return v0;
      L_32:
        throw 0;
      L_34:
        return TombstoneProtos$Signal.DEFAULT_INSTANCE;
      L_37:
        TombstoneProtos$Signal.access$10300();
        new i1(TombstoneProtos$Signal.access$10300(..));
        return new i1(..);
      L_41:
        new TombstoneProtos$Signal();
        return new TombstoneProtos$Signal(..);
      L_47:
        l1.newMessageInfo(TombstoneProtos$Signal.DEFAULT_INSTANCE, "��\n��\n\n������ȈȈ\t\nဉ��", TombstoneProtos$Signal.<init>(..));
        return l1.newMessageInfo(..);
      L_6a:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public int getCode() {
        return code_;
    }

    public String getCodeName() {
        return codeName_;
    }

    public ByteString getCodeNameBytes() {
        ByteString.d(codeName_);
        return ByteString.d(..);
    }

    public long getFaultAddress() {
        return faultAddress_;
    }

    public TombstoneProtos$MemoryDump getFaultAdjacentMetadata() {
        if (if-nez(faultAdjacentMetadata_)) goto L_8;
        TombstoneProtos$MemoryDump.getDefaultInstance();
      L_8:
        return TombstoneProtos$MemoryDump.getDefaultInstance(..);
    }

    public boolean getHasFaultAddress() {
        return hasFaultAddress_;
    }

    public boolean getHasSender() {
        return hasSender_;
    }

    public String getName() {
        return name_;
    }

    public ByteString getNameBytes() {
        ByteString.d(name_);
        return ByteString.d(..);
    }

    public int getNumber() {
        return number_;
    }

    public int getSenderPid() {
        return senderPid_;
    }

    public int getSenderUid() {
        return senderUid_;
    }

    public boolean hasFaultAdjacentMetadata() {
        if (if-eqz(bitField0_)) goto L_7;
        return 1;
      L_7:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$StackHistoryBuffer
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$StackHistoryBuffer extends l1 {
    private static final TombstoneProtos$StackHistoryBuffer DEFAULT_INSTANCE = null;
    public static final int ENTRIES_FIELD_NUMBER = 2;
    private static dh4 PARSER = null;
    public static final int TID_FIELD_NUMBER = 1;
    private br2 entries_;
    private long tid_;

    static <clinit>() {
        new TombstoneProtos$StackHistoryBuffer();
        DEFAULT_INSTANCE = new TombstoneProtos$StackHistoryBuffer(..);
        l1.registerDefaultInstance(TombstoneProtos$StackHistoryBuffer.class, new TombstoneProtos$StackHistoryBuffer(..));
        return;
    }

    private TombstoneProtos$StackHistoryBuffer() {
        new l1();
        l1.emptyProtobufList();
        entries_ = l1.emptyProtobufList(..);
        return;
    }

    public static TombstoneProtos$StackHistoryBuffer access$1500() {
        return TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE;
    }

    public static void access$1600(TombstoneProtos$StackHistoryBuffer p0, long p1) {
        p0.setTid(p1, v2);
        return;
    }

    public static void access$1700(TombstoneProtos$StackHistoryBuffer p0) {
        p0.clearTid();
        return;
    }

    public static void access$1800(TombstoneProtos$StackHistoryBuffer p0, int p1, TombstoneProtos$StackHistoryBufferEntry p2) {
        p0.setEntries(p1, p2);
        return;
    }

    public static void access$1900(TombstoneProtos$StackHistoryBuffer p0, TombstoneProtos$StackHistoryBufferEntry p1) {
        p0.addEntries(p1);
        return;
    }

    public static void access$2000(TombstoneProtos$StackHistoryBuffer p0, int p1, TombstoneProtos$StackHistoryBufferEntry p2) {
        p0.addEntries(p1, p2);
        return;
    }

    public static void access$2100(TombstoneProtos$StackHistoryBuffer p0, Iterable p1) {
        p0.addAllEntries(p1);
        return;
    }

    public static void access$2200(TombstoneProtos$StackHistoryBuffer p0) {
        p0.clearEntries();
        return;
    }

    public static void access$2300(TombstoneProtos$StackHistoryBuffer p0, int p1) {
        p0.removeEntries(p1);
        return;
    }

    private void addAllEntries(Iterable p0) {
        TombstoneProtos$StackHistoryBuffer.ensureEntriesIsMutable();
        a.addAll(p0, entries_);
        return;
    }

    private void addEntries(int p0, TombstoneProtos$StackHistoryBufferEntry p1) {
        p1.getClass();
        TombstoneProtos$StackHistoryBuffer.ensureEntriesIsMutable();
        entries_.add(p0, p1);
        return;
    }

    private void addEntries(TombstoneProtos$StackHistoryBufferEntry p0) {
        p0.getClass();
        TombstoneProtos$StackHistoryBuffer.ensureEntriesIsMutable();
        entries_.add(p0);
        return;
    }

    private void clearEntries() {
        l1.emptyProtobufList();
        entries_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearTid() {
        tid_ = 0L;
        return;
    }

    private void ensureEntriesIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(entries_);
        entries_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    public static TombstoneProtos$StackHistoryBuffer getDefaultInstance() {
        return TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE;
    }

    public static d0 newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static d0 newBuilder(TombstoneProtos$StackHistoryBuffer p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$StackHistoryBuffer parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$StackHistoryBuffer parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$StackHistoryBuffer parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBuffer parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBuffer parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBuffer parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBuffer parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBuffer parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBuffer parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBuffer parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBuffer parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBuffer parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void removeEntries(int p0) {
        TombstoneProtos$StackHistoryBuffer.ensureEntriesIsMutable();
        entries_.remove(p0);
        return;
    }

    private void setEntries(int p0, TombstoneProtos$StackHistoryBufferEntry p1) {
        p1.getClass();
        TombstoneProtos$StackHistoryBuffer.ensureEntriesIsMutable();
        entries_.set(p0, p1);
        return;
    }

    private void setTid(long p0) {
        tid_ = p0;
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_59;
        if (if-eq(Enum.ordinal(..), 2)) goto L_46;
        if (if-eq(Enum.ordinal(..), 3)) goto L_40;
        if (if-eq(Enum.ordinal(..), 4)) goto L_36;
        if (if-eq(Enum.ordinal(..), 5)) goto L_33;
        if (if-ne(Enum.ordinal(..), 6)) goto L_31;
        if (if-nez(TombstoneProtos$StackHistoryBuffer.PARSER)) goto L_30;
        if (if-nez(TombstoneProtos$StackHistoryBuffer.PARSER)) goto L_2c;
        new f72(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2c:
        return new f72(..);
      L_2e:
        throw new f72(..);
      L_30:
        return new f72(..);
      L_31:
        throw 0;
      L_33:
        return TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE;
      L_36:
        TombstoneProtos$StackHistoryBuffer.access$1500();
        new i1(TombstoneProtos$StackHistoryBuffer.access$1500(..));
        return new i1(..);
      L_40:
        new TombstoneProtos$StackHistoryBuffer();
        return new TombstoneProtos$StackHistoryBuffer(..);
      L_46:
        l1.newMessageInfo(TombstoneProtos$StackHistoryBuffer.DEFAULT_INSTANCE, "����������", TombstoneProtos$StackHistoryBuffer.<init>(..));
        return l1.newMessageInfo(..);
      L_59:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public TombstoneProtos$StackHistoryBufferEntry getEntries(int p0) {
        entries_.get(p0);
        return List.get(..);
    }

    public int getEntriesCount() {
        entries_.size();
        return List.size(..);
    }

    public List getEntriesList() {
        return entries_;
    }

    public f0 getEntriesOrBuilder(int p0) {
        entries_.get(p0);
        return List.get(..);
    }

    public List getEntriesOrBuilderList() {
        return entries_;
    }

    public long getTid() {
        return tid_;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$StackHistoryBufferEntry
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$StackHistoryBufferEntry extends l1 {
    public static final int ADDR_FIELD_NUMBER = 1;
    private static final TombstoneProtos$StackHistoryBufferEntry DEFAULT_INSTANCE = null;
    public static final int FP_FIELD_NUMBER = 2;
    private static dh4 PARSER = null;
    public static final int TAG_FIELD_NUMBER = 3;
    private TombstoneProtos$BacktraceFrame addr_;
    private int bitField0_;
    private long fp_;
    private long tag_;

    static <clinit>() {
        new TombstoneProtos$StackHistoryBufferEntry();
        DEFAULT_INSTANCE = new TombstoneProtos$StackHistoryBufferEntry(..);
        l1.registerDefaultInstance(TombstoneProtos$StackHistoryBufferEntry.class, new TombstoneProtos$StackHistoryBufferEntry(..));
        return;
    }

    private TombstoneProtos$StackHistoryBufferEntry() {
        new l1();
        return;
    }

    public static void access$1000(TombstoneProtos$StackHistoryBufferEntry p0, long p1) {
        p0.setFp(p1, v2);
        return;
    }

    public static void access$1100(TombstoneProtos$StackHistoryBufferEntry p0) {
        p0.clearFp();
        return;
    }

    public static void access$1200(TombstoneProtos$StackHistoryBufferEntry p0, long p1) {
        p0.setTag(p1, v2);
        return;
    }

    public static void access$1300(TombstoneProtos$StackHistoryBufferEntry p0) {
        p0.clearTag();
        return;
    }

    public static TombstoneProtos$StackHistoryBufferEntry access$600() {
        return TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE;
    }

    public static void access$700(TombstoneProtos$StackHistoryBufferEntry p0, TombstoneProtos$BacktraceFrame p1) {
        p0.setAddr(p1);
        return;
    }

    public static void access$800(TombstoneProtos$StackHistoryBufferEntry p0, TombstoneProtos$BacktraceFrame p1) {
        p0.mergeAddr(p1);
        return;
    }

    public static void access$900(TombstoneProtos$StackHistoryBufferEntry p0) {
        p0.clearAddr();
        return;
    }

    private void clearAddr() {
        addr_ = 0;
        bitField0_ = bitField0_;
        return;
    }

    private void clearFp() {
        fp_ = 0L;
        return;
    }

    private void clearTag() {
        tag_ = 0L;
        return;
    }

    public static TombstoneProtos$StackHistoryBufferEntry getDefaultInstance() {
        return TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE;
    }

    private void mergeAddr(TombstoneProtos$BacktraceFrame p0) {
        p0.getClass();
        if (if-eqz(addr_)) goto L_22;
        TombstoneProtos$BacktraceFrame.getDefaultInstance();
        if (if-eq(addr_, TombstoneProtos$BacktraceFrame.getDefaultInstance(..))) goto L_22;
        TombstoneProtos$BacktraceFrame.newBuilder(addr_);
        i1.mergeFrom(p0);
        i1.mergeFrom(..).buildPartial();
        addr_ = i1.buildPartial(..);
      L_22:
        addr_ = i1.buildPartial(..);
      L_24:
        bitField0_ = bitField0_;
        return;
    }

    public static e0 newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static e0 newBuilder(TombstoneProtos$StackHistoryBufferEntry p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$StackHistoryBufferEntry parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$StackHistoryBufferEntry parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$StackHistoryBufferEntry parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBufferEntry parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBufferEntry parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBufferEntry parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBufferEntry parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBufferEntry parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBufferEntry parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBufferEntry parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBufferEntry parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$StackHistoryBufferEntry parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void setAddr(TombstoneProtos$BacktraceFrame p0) {
        p0.getClass();
        addr_ = p0;
        bitField0_ = bitField0_;
        return;
    }

    private void setFp(long p0) {
        fp_ = p0;
        return;
    }

    private void setTag(long p0) {
        tag_ = p0;
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_5b;
        if (if-eq(Enum.ordinal(..), 2)) goto L_46;
        if (if-eq(Enum.ordinal(..), 3)) goto L_40;
        if (if-eq(Enum.ordinal(..), 4)) goto L_36;
        if (if-eq(Enum.ordinal(..), 5)) goto L_33;
        if (if-ne(Enum.ordinal(..), 6)) goto L_31;
        if (if-nez(TombstoneProtos$StackHistoryBufferEntry.PARSER)) goto L_30;
        if (if-nez(TombstoneProtos$StackHistoryBufferEntry.PARSER)) goto L_2c;
        new f72(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2c:
        return new f72(..);
      L_2e:
        throw new f72(..);
      L_30:
        return new f72(..);
      L_31:
        throw 0;
      L_33:
        return TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE;
      L_36:
        TombstoneProtos$StackHistoryBufferEntry.access$600();
        new i1(TombstoneProtos$StackHistoryBufferEntry.access$600(..));
        return new i1(..);
      L_40:
        new TombstoneProtos$StackHistoryBufferEntry();
        return new TombstoneProtos$StackHistoryBufferEntry(..);
      L_46:
        l1.newMessageInfo(TombstoneProtos$StackHistoryBufferEntry.DEFAULT_INSTANCE, "����������ဉ��", TombstoneProtos$StackHistoryBufferEntry.<init>(..));
        return l1.newMessageInfo(..);
      L_5b:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public TombstoneProtos$BacktraceFrame getAddr() {
        if (if-nez(addr_)) goto L_8;
        TombstoneProtos$BacktraceFrame.getDefaultInstance();
      L_8:
        return TombstoneProtos$BacktraceFrame.getDefaultInstance(..);
    }

    public long getFp() {
        return fp_;
    }

    public long getTag() {
        return tag_;
    }

    public boolean hasAddr() {
        if (if-eqz(bitField0_)) goto L_7;
        return 1;
      L_7:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$Thread
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$Thread extends l1 {
    public static final int BACKTRACE_NOTE_FIELD_NUMBER = 7;
    public static final int CURRENT_BACKTRACE_FIELD_NUMBER = 4;
    private static final TombstoneProtos$Thread DEFAULT_INSTANCE = null;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int MEMORY_DUMP_FIELD_NUMBER = 5;
    public static final int NAME_FIELD_NUMBER = 2;
    public static final int PAC_ENABLED_KEYS_FIELD_NUMBER = 8;
    private static dh4 PARSER = null;
    public static final int REGISTERS_FIELD_NUMBER = 3;
    public static final int TAGGED_ADDR_CTRL_FIELD_NUMBER = 6;
    public static final int UNREADABLE_ELF_FILES_FIELD_NUMBER = 9;
    private br2 backtraceNote_;
    private br2 currentBacktrace_;
    private int id_;
    private br2 memoryDump_;
    private String name_;
    private long pacEnabledKeys_;
    private br2 registers_;
    private long taggedAddrCtrl_;
    private br2 unreadableElfFiles_;

    static <clinit>() {
        new TombstoneProtos$Thread();
        DEFAULT_INSTANCE = new TombstoneProtos$Thread(..);
        l1.registerDefaultInstance(TombstoneProtos$Thread.class, new TombstoneProtos$Thread(..));
        return;
    }

    private TombstoneProtos$Thread() {
        new l1();
        name_ = "";
        l1.emptyProtobufList();
        registers_ = l1.emptyProtobufList(..);
        l1.emptyProtobufList();
        backtraceNote_ = l1.emptyProtobufList(..);
        l1.emptyProtobufList();
        unreadableElfFiles_ = l1.emptyProtobufList(..);
        l1.emptyProtobufList();
        currentBacktrace_ = l1.emptyProtobufList(..);
        l1.emptyProtobufList();
        memoryDump_ = l1.emptyProtobufList(..);
        return;
    }

    public static TombstoneProtos$Thread access$17800() {
        return TombstoneProtos$Thread.DEFAULT_INSTANCE;
    }

    public static void access$17900(TombstoneProtos$Thread p0, int p1) {
        p0.setId(p1);
        return;
    }

    public static void access$18000(TombstoneProtos$Thread p0) {
        p0.clearId();
        return;
    }

    public static void access$18100(TombstoneProtos$Thread p0, String p1) {
        p0.setName(p1);
        return;
    }

    public static void access$18200(TombstoneProtos$Thread p0) {
        p0.clearName();
        return;
    }

    public static void access$18300(TombstoneProtos$Thread p0, ByteString p1) {
        p0.setNameBytes(p1);
        return;
    }

    public static void access$18400(TombstoneProtos$Thread p0, int p1, TombstoneProtos$Register p2) {
        p0.setRegisters(p1, p2);
        return;
    }

    public static void access$18500(TombstoneProtos$Thread p0, TombstoneProtos$Register p1) {
        p0.addRegisters(p1);
        return;
    }

    public static void access$18600(TombstoneProtos$Thread p0, int p1, TombstoneProtos$Register p2) {
        p0.addRegisters(p1, p2);
        return;
    }

    public static void access$18700(TombstoneProtos$Thread p0, Iterable p1) {
        p0.addAllRegisters(p1);
        return;
    }

    public static void access$18800(TombstoneProtos$Thread p0) {
        p0.clearRegisters();
        return;
    }

    public static void access$18900(TombstoneProtos$Thread p0, int p1) {
        p0.removeRegisters(p1);
        return;
    }

    public static void access$19000(TombstoneProtos$Thread p0, int p1, String p2) {
        p0.setBacktraceNote(p1, p2);
        return;
    }

    public static void access$19100(TombstoneProtos$Thread p0, String p1) {
        p0.addBacktraceNote(p1);
        return;
    }

    public static void access$19200(TombstoneProtos$Thread p0, Iterable p1) {
        p0.addAllBacktraceNote(p1);
        return;
    }

    public static void access$19300(TombstoneProtos$Thread p0) {
        p0.clearBacktraceNote();
        return;
    }

    public static void access$19400(TombstoneProtos$Thread p0, ByteString p1) {
        p0.addBacktraceNoteBytes(p1);
        return;
    }

    public static void access$19500(TombstoneProtos$Thread p0, int p1, String p2) {
        p0.setUnreadableElfFiles(p1, p2);
        return;
    }

    public static void access$19600(TombstoneProtos$Thread p0, String p1) {
        p0.addUnreadableElfFiles(p1);
        return;
    }

    public static void access$19700(TombstoneProtos$Thread p0, Iterable p1) {
        p0.addAllUnreadableElfFiles(p1);
        return;
    }

    public static void access$19800(TombstoneProtos$Thread p0) {
        p0.clearUnreadableElfFiles();
        return;
    }

    public static void access$19900(TombstoneProtos$Thread p0, ByteString p1) {
        p0.addUnreadableElfFilesBytes(p1);
        return;
    }

    public static void access$20000(TombstoneProtos$Thread p0, int p1, TombstoneProtos$BacktraceFrame p2) {
        p0.setCurrentBacktrace(p1, p2);
        return;
    }

    public static void access$20100(TombstoneProtos$Thread p0, TombstoneProtos$BacktraceFrame p1) {
        p0.addCurrentBacktrace(p1);
        return;
    }

    public static void access$20200(TombstoneProtos$Thread p0, int p1, TombstoneProtos$BacktraceFrame p2) {
        p0.addCurrentBacktrace(p1, p2);
        return;
    }

    public static void access$20300(TombstoneProtos$Thread p0, Iterable p1) {
        p0.addAllCurrentBacktrace(p1);
        return;
    }

    public static void access$20400(TombstoneProtos$Thread p0) {
        p0.clearCurrentBacktrace();
        return;
    }

    public static void access$20500(TombstoneProtos$Thread p0, int p1) {
        p0.removeCurrentBacktrace(p1);
        return;
    }

    public static void access$20600(TombstoneProtos$Thread p0, int p1, TombstoneProtos$MemoryDump p2) {
        p0.setMemoryDump(p1, p2);
        return;
    }

    public static void access$20700(TombstoneProtos$Thread p0, TombstoneProtos$MemoryDump p1) {
        p0.addMemoryDump(p1);
        return;
    }

    public static void access$20800(TombstoneProtos$Thread p0, int p1, TombstoneProtos$MemoryDump p2) {
        p0.addMemoryDump(p1, p2);
        return;
    }

    public static void access$20900(TombstoneProtos$Thread p0, Iterable p1) {
        p0.addAllMemoryDump(p1);
        return;
    }

    public static void access$21000(TombstoneProtos$Thread p0) {
        p0.clearMemoryDump();
        return;
    }

    public static void access$21100(TombstoneProtos$Thread p0, int p1) {
        p0.removeMemoryDump(p1);
        return;
    }

    public static void access$21200(TombstoneProtos$Thread p0, long p1) {
        p0.setTaggedAddrCtrl(p1, v2);
        return;
    }

    public static void access$21300(TombstoneProtos$Thread p0) {
        p0.clearTaggedAddrCtrl();
        return;
    }

    public static void access$21400(TombstoneProtos$Thread p0, long p1) {
        p0.setPacEnabledKeys(p1, v2);
        return;
    }

    public static void access$21500(TombstoneProtos$Thread p0) {
        p0.clearPacEnabledKeys();
        return;
    }

    private void addAllBacktraceNote(Iterable p0) {
        TombstoneProtos$Thread.ensureBacktraceNoteIsMutable();
        a.addAll(p0, backtraceNote_);
        return;
    }

    private void addAllCurrentBacktrace(Iterable p0) {
        TombstoneProtos$Thread.ensureCurrentBacktraceIsMutable();
        a.addAll(p0, currentBacktrace_);
        return;
    }

    private void addAllMemoryDump(Iterable p0) {
        TombstoneProtos$Thread.ensureMemoryDumpIsMutable();
        a.addAll(p0, memoryDump_);
        return;
    }

    private void addAllRegisters(Iterable p0) {
        TombstoneProtos$Thread.ensureRegistersIsMutable();
        a.addAll(p0, registers_);
        return;
    }

    private void addAllUnreadableElfFiles(Iterable p0) {
        TombstoneProtos$Thread.ensureUnreadableElfFilesIsMutable();
        a.addAll(p0, unreadableElfFiles_);
        return;
    }

    private void addBacktraceNote(String p0) {
        p0.getClass();
        TombstoneProtos$Thread.ensureBacktraceNoteIsMutable();
        backtraceNote_.add(p0);
        return;
    }

    private void addBacktraceNoteBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        TombstoneProtos$Thread.ensureBacktraceNoteIsMutable();
        p0.m();
        backtraceNote_.add(ByteString.m(..));
        return;
    }

    private void addCurrentBacktrace(int p0, TombstoneProtos$BacktraceFrame p1) {
        p1.getClass();
        TombstoneProtos$Thread.ensureCurrentBacktraceIsMutable();
        currentBacktrace_.add(p0, p1);
        return;
    }

    private void addCurrentBacktrace(TombstoneProtos$BacktraceFrame p0) {
        p0.getClass();
        TombstoneProtos$Thread.ensureCurrentBacktraceIsMutable();
        currentBacktrace_.add(p0);
        return;
    }

    private void addMemoryDump(int p0, TombstoneProtos$MemoryDump p1) {
        p1.getClass();
        TombstoneProtos$Thread.ensureMemoryDumpIsMutable();
        memoryDump_.add(p0, p1);
        return;
    }

    private void addMemoryDump(TombstoneProtos$MemoryDump p0) {
        p0.getClass();
        TombstoneProtos$Thread.ensureMemoryDumpIsMutable();
        memoryDump_.add(p0);
        return;
    }

    private void addRegisters(int p0, TombstoneProtos$Register p1) {
        p1.getClass();
        TombstoneProtos$Thread.ensureRegistersIsMutable();
        registers_.add(p0, p1);
        return;
    }

    private void addRegisters(TombstoneProtos$Register p0) {
        p0.getClass();
        TombstoneProtos$Thread.ensureRegistersIsMutable();
        registers_.add(p0);
        return;
    }

    private void addUnreadableElfFiles(String p0) {
        p0.getClass();
        TombstoneProtos$Thread.ensureUnreadableElfFilesIsMutable();
        unreadableElfFiles_.add(p0);
        return;
    }

    private void addUnreadableElfFilesBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        TombstoneProtos$Thread.ensureUnreadableElfFilesIsMutable();
        p0.m();
        unreadableElfFiles_.add(ByteString.m(..));
        return;
    }

    private void clearBacktraceNote() {
        l1.emptyProtobufList();
        backtraceNote_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearCurrentBacktrace() {
        l1.emptyProtobufList();
        currentBacktrace_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearId() {
        id_ = 0;
        return;
    }

    private void clearMemoryDump() {
        l1.emptyProtobufList();
        memoryDump_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearName() {
        TombstoneProtos$Thread.getDefaultInstance();
        TombstoneProtos$Thread.getName();
        name_ = TombstoneProtos$Thread.getName(..);
        return;
    }

    private void clearPacEnabledKeys() {
        pacEnabledKeys_ = 0L;
        return;
    }

    private void clearRegisters() {
        l1.emptyProtobufList();
        registers_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearTaggedAddrCtrl() {
        taggedAddrCtrl_ = 0L;
        return;
    }

    private void clearUnreadableElfFiles() {
        l1.emptyProtobufList();
        unreadableElfFiles_ = l1.emptyProtobufList(..);
        return;
    }

    private void ensureBacktraceNoteIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(backtraceNote_);
        backtraceNote_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    private void ensureCurrentBacktraceIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(currentBacktrace_);
        currentBacktrace_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    private void ensureMemoryDumpIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(memoryDump_);
        memoryDump_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    private void ensureRegistersIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(registers_);
        registers_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    private void ensureUnreadableElfFilesIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(unreadableElfFiles_);
        unreadableElfFiles_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    public static TombstoneProtos$Thread getDefaultInstance() {
        return TombstoneProtos$Thread.DEFAULT_INSTANCE;
    }

    public static g0 newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static g0 newBuilder(TombstoneProtos$Thread p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$Thread parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$Thread.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$Thread parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$Thread.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$Thread parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$Thread.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Thread parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Thread.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Thread parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$Thread.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Thread parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Thread.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Thread parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$Thread.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Thread parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Thread.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Thread parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$Thread.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Thread parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Thread.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Thread parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$Thread.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Thread parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Thread.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void removeCurrentBacktrace(int p0) {
        TombstoneProtos$Thread.ensureCurrentBacktraceIsMutable();
        currentBacktrace_.remove(p0);
        return;
    }

    private void removeMemoryDump(int p0) {
        TombstoneProtos$Thread.ensureMemoryDumpIsMutable();
        memoryDump_.remove(p0);
        return;
    }

    private void removeRegisters(int p0) {
        TombstoneProtos$Thread.ensureRegistersIsMutable();
        registers_.remove(p0);
        return;
    }

    private void setBacktraceNote(int p0, String p1) {
        p1.getClass();
        TombstoneProtos$Thread.ensureBacktraceNoteIsMutable();
        backtraceNote_.set(p0, p1);
        return;
    }

    private void setCurrentBacktrace(int p0, TombstoneProtos$BacktraceFrame p1) {
        p1.getClass();
        TombstoneProtos$Thread.ensureCurrentBacktraceIsMutable();
        currentBacktrace_.set(p0, p1);
        return;
    }

    private void setId(int p0) {
        id_ = p0;
        return;
    }

    private void setMemoryDump(int p0, TombstoneProtos$MemoryDump p1) {
        p1.getClass();
        TombstoneProtos$Thread.ensureMemoryDumpIsMutable();
        memoryDump_.set(p0, p1);
        return;
    }

    private void setName(String p0) {
        p0.getClass();
        name_ = p0;
        return;
    }

    private void setNameBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        name_ = ByteString.m(..);
        return;
    }

    private void setPacEnabledKeys(long p0) {
        pacEnabledKeys_ = p0;
        return;
    }

    private void setRegisters(int p0, TombstoneProtos$Register p1) {
        p1.getClass();
        TombstoneProtos$Thread.ensureRegistersIsMutable();
        registers_.set(p0, p1);
        return;
    }

    private void setTaggedAddrCtrl(long p0) {
        taggedAddrCtrl_ = p0;
        return;
    }

    private void setUnreadableElfFiles(int p0, String p1) {
        p1.getClass();
        TombstoneProtos$Thread.ensureUnreadableElfFilesIsMutable();
        unreadableElfFiles_.set(p0, p1);
        return;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_6c;
        if (if-eq(Enum.ordinal(..), 2)) goto L_47;
        if (if-eq(Enum.ordinal(..), 3)) goto L_41;
        if (if-eq(Enum.ordinal(..), 4)) goto L_37;
        if (if-eq(Enum.ordinal(..), 5)) goto L_34;
        if (if-ne(Enum.ordinal(..), 6)) goto L_32;
        if (if-nez(TombstoneProtos$Thread.PARSER)) goto L_31;
        if (if-nez(TombstoneProtos$Thread.PARSER)) goto L_2d;
        new f72(TombstoneProtos$Thread.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2d:
        return v0;
      L_2f:
        throw v0;
      L_31:
        return v0;
      L_32:
        throw 0;
      L_34:
        return TombstoneProtos$Thread.DEFAULT_INSTANCE;
      L_37:
        TombstoneProtos$Thread.access$17800();
        new i1(TombstoneProtos$Thread.access$17800(..));
        return new i1(..);
      L_41:
        new TombstoneProtos$Thread();
        return new TombstoneProtos$Thread(..);
      L_47:
        l1.newMessageInfo(TombstoneProtos$Thread.DEFAULT_INSTANCE, "��\t����\t\t����ȈȚ\tȚ", TombstoneProtos$Thread.<init>(..));
        return l1.newMessageInfo(..);
      L_6c:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public String getBacktraceNote(int p0) {
        backtraceNote_.get(p0);
        return List.get(..);
    }

    public ByteString getBacktraceNoteBytes(int p0) {
        backtraceNote_.get(p0);
        ByteString.d(List.get(..));
        return ByteString.d(..);
    }

    public int getBacktraceNoteCount() {
        backtraceNote_.size();
        return List.size(..);
    }

    public List getBacktraceNoteList() {
        return backtraceNote_;
    }

    public TombstoneProtos$BacktraceFrame getCurrentBacktrace(int p0) {
        currentBacktrace_.get(p0);
        return List.get(..);
    }

    public int getCurrentBacktraceCount() {
        currentBacktrace_.size();
        return List.size(..);
    }

    public List getCurrentBacktraceList() {
        return currentBacktrace_;
    }

    public f getCurrentBacktraceOrBuilder(int p0) {
        currentBacktrace_.get(p0);
        return List.get(..);
    }

    public List getCurrentBacktraceOrBuilderList() {
        return currentBacktrace_;
    }

    public int getId() {
        return id_;
    }

    public TombstoneProtos$MemoryDump getMemoryDump(int p0) {
        memoryDump_.get(p0);
        return List.get(..);
    }

    public int getMemoryDumpCount() {
        memoryDump_.size();
        return List.size(..);
    }

    public List getMemoryDumpList() {
        return memoryDump_;
    }

    public s getMemoryDumpOrBuilder(int p0) {
        memoryDump_.get(p0);
        return List.get(..);
    }

    public List getMemoryDumpOrBuilderList() {
        return memoryDump_;
    }

    public String getName() {
        return name_;
    }

    public ByteString getNameBytes() {
        ByteString.d(name_);
        return ByteString.d(..);
    }

    public long getPacEnabledKeys() {
        return pacEnabledKeys_;
    }

    public TombstoneProtos$Register getRegisters(int p0) {
        registers_.get(p0);
        return List.get(..);
    }

    public int getRegistersCount() {
        registers_.size();
        return List.size(..);
    }

    public List getRegistersList() {
        return registers_;
    }

    public b0 getRegistersOrBuilder(int p0) {
        registers_.get(p0);
        return List.get(..);
    }

    public List getRegistersOrBuilderList() {
        return registers_;
    }

    public long getTaggedAddrCtrl() {
        return taggedAddrCtrl_;
    }

    public String getUnreadableElfFiles(int p0) {
        unreadableElfFiles_.get(p0);
        return List.get(..);
    }

    public ByteString getUnreadableElfFilesBytes(int p0) {
        unreadableElfFiles_.get(p0);
        ByteString.d(List.get(..));
        return ByteString.d(..);
    }

    public int getUnreadableElfFilesCount() {
        unreadableElfFiles_.size();
        return List.size(..);
    }

    public List getUnreadableElfFilesList() {
        return unreadableElfFiles_;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.tombstone.TombstoneProtos$Tombstone
// ============================================================
package io.sentry.android.core.internal.tombstone;

public final class TombstoneProtos$Tombstone extends l1 {
    public static final int ABORT_MESSAGE_FIELD_NUMBER = 14;
    public static final int ARCH_FIELD_NUMBER = 1;
    public static final int BUILD_FINGERPRINT_FIELD_NUMBER = 2;
    public static final int CAUSES_FIELD_NUMBER = 15;
    public static final int COMMAND_LINE_FIELD_NUMBER = 9;
    public static final int CRASH_DETAILS_FIELD_NUMBER = 21;
    private static final TombstoneProtos$Tombstone DEFAULT_INSTANCE = null;
    public static final int GUEST_ARCH_FIELD_NUMBER = 24;
    public static final int GUEST_THREADS_FIELD_NUMBER = 25;
    public static final int HAS_BEEN_16KB_MODE_FIELD_NUMBER = 23;
    public static final int LOG_BUFFERS_FIELD_NUMBER = 18;
    public static final int MEMORY_MAPPINGS_FIELD_NUMBER = 17;
    public static final int OPEN_FDS_FIELD_NUMBER = 19;
    public static final int PAGE_SIZE_FIELD_NUMBER = 22;
    private static dh4 PARSER = null;
    public static final int PID_FIELD_NUMBER = 5;
    public static final int PROCESS_UPTIME_FIELD_NUMBER = 20;
    public static final int REVISION_FIELD_NUMBER = 3;
    public static final int SELINUX_LABEL_FIELD_NUMBER = 8;
    public static final int SIGNAL_INFO_FIELD_NUMBER = 10;
    public static final int STACK_HISTORY_BUFFER_FIELD_NUMBER = 26;
    public static final int THREADS_FIELD_NUMBER = 16;
    public static final int TID_FIELD_NUMBER = 6;
    public static final int TIMESTAMP_FIELD_NUMBER = 4;
    public static final int UID_FIELD_NUMBER = 7;
    private String abortMessage_;
    private int arch_;
    private int bitField0_;
    private String buildFingerprint_;
    private br2 causes_;
    private br2 commandLine_;
    private br2 crashDetails_;
    private int guestArch_;
    private MapFieldLite guestThreads_;
    private boolean hasBeen16KbMode_;
    private br2 logBuffers_;
    private br2 memoryMappings_;
    private br2 openFds_;
    private int pageSize_;
    private int pid_;
    private int processUptime_;
    private String revision_;
    private String selinuxLabel_;
    private TombstoneProtos$Signal signalInfo_;
    private TombstoneProtos$StackHistoryBuffer stackHistoryBuffer_;
    private MapFieldLite threads_;
    private int tid_;
    private String timestamp_;
    private int uid_;

    static <clinit>() {
        new TombstoneProtos$Tombstone();
        DEFAULT_INSTANCE = new TombstoneProtos$Tombstone(..);
        l1.registerDefaultInstance(TombstoneProtos$Tombstone.class, new TombstoneProtos$Tombstone(..));
        return;
    }

    private TombstoneProtos$Tombstone() {
        new l1();
        threads_ = MapFieldLite.e;
        guestThreads_ = MapFieldLite.e;
        buildFingerprint_ = "";
        revision_ = "";
        timestamp_ = "";
        selinuxLabel_ = "";
        l1.emptyProtobufList();
        commandLine_ = l1.emptyProtobufList(..);
        abortMessage_ = "";
        l1.emptyProtobufList();
        crashDetails_ = l1.emptyProtobufList(..);
        l1.emptyProtobufList();
        causes_ = l1.emptyProtobufList(..);
        l1.emptyProtobufList();
        memoryMappings_ = l1.emptyProtobufList(..);
        l1.emptyProtobufList();
        logBuffers_ = l1.emptyProtobufList(..);
        l1.emptyProtobufList();
        openFds_ = l1.emptyProtobufList(..);
        return;
    }

    public static void access$10000(TombstoneProtos$Tombstone p0, TombstoneProtos$StackHistoryBuffer p1) {
        p0.mergeStackHistoryBuffer(p1);
        return;
    }

    public static void access$10100(TombstoneProtos$Tombstone p0) {
        p0.clearStackHistoryBuffer();
        return;
    }

    public static TombstoneProtos$Tombstone access$2500() {
        return TombstoneProtos$Tombstone.DEFAULT_INSTANCE;
    }

    public static void access$2600(TombstoneProtos$Tombstone p0, int p1) {
        p0.setArchValue(p1);
        return;
    }

    public static void access$2700(TombstoneProtos$Tombstone p0, TombstoneProtos$Architecture p1) {
        p0.setArch(p1);
        return;
    }

    public static void access$2800(TombstoneProtos$Tombstone p0) {
        p0.clearArch();
        return;
    }

    public static void access$2900(TombstoneProtos$Tombstone p0, int p1) {
        p0.setGuestArchValue(p1);
        return;
    }

    public static void access$3000(TombstoneProtos$Tombstone p0, TombstoneProtos$Architecture p1) {
        p0.setGuestArch(p1);
        return;
    }

    public static void access$3100(TombstoneProtos$Tombstone p0) {
        p0.clearGuestArch();
        return;
    }

    public static void access$3200(TombstoneProtos$Tombstone p0, String p1) {
        p0.setBuildFingerprint(p1);
        return;
    }

    public static void access$3300(TombstoneProtos$Tombstone p0) {
        p0.clearBuildFingerprint();
        return;
    }

    public static void access$3400(TombstoneProtos$Tombstone p0, ByteString p1) {
        p0.setBuildFingerprintBytes(p1);
        return;
    }

    public static void access$3500(TombstoneProtos$Tombstone p0, String p1) {
        p0.setRevision(p1);
        return;
    }

    public static void access$3600(TombstoneProtos$Tombstone p0) {
        p0.clearRevision();
        return;
    }

    public static void access$3700(TombstoneProtos$Tombstone p0, ByteString p1) {
        p0.setRevisionBytes(p1);
        return;
    }

    public static void access$3800(TombstoneProtos$Tombstone p0, String p1) {
        p0.setTimestamp(p1);
        return;
    }

    public static void access$3900(TombstoneProtos$Tombstone p0) {
        p0.clearTimestamp();
        return;
    }

    public static void access$4000(TombstoneProtos$Tombstone p0, ByteString p1) {
        p0.setTimestampBytes(p1);
        return;
    }

    public static void access$4100(TombstoneProtos$Tombstone p0, int p1) {
        p0.setPid(p1);
        return;
    }

    public static void access$4200(TombstoneProtos$Tombstone p0) {
        p0.clearPid();
        return;
    }

    public static void access$4300(TombstoneProtos$Tombstone p0, int p1) {
        p0.setTid(p1);
        return;
    }

    public static void access$4400(TombstoneProtos$Tombstone p0) {
        p0.clearTid();
        return;
    }

    public static void access$4500(TombstoneProtos$Tombstone p0, int p1) {
        p0.setUid(p1);
        return;
    }

    public static void access$4600(TombstoneProtos$Tombstone p0) {
        p0.clearUid();
        return;
    }

    public static void access$4700(TombstoneProtos$Tombstone p0, String p1) {
        p0.setSelinuxLabel(p1);
        return;
    }

    public static void access$4800(TombstoneProtos$Tombstone p0) {
        p0.clearSelinuxLabel();
        return;
    }

    public static void access$4900(TombstoneProtos$Tombstone p0, ByteString p1) {
        p0.setSelinuxLabelBytes(p1);
        return;
    }

    public static void access$5000(TombstoneProtos$Tombstone p0, int p1, String p2) {
        p0.setCommandLine(p1, p2);
        return;
    }

    public static void access$5100(TombstoneProtos$Tombstone p0, String p1) {
        p0.addCommandLine(p1);
        return;
    }

    public static void access$5200(TombstoneProtos$Tombstone p0, Iterable p1) {
        p0.addAllCommandLine(p1);
        return;
    }

    public static void access$5300(TombstoneProtos$Tombstone p0) {
        p0.clearCommandLine();
        return;
    }

    public static void access$5400(TombstoneProtos$Tombstone p0, ByteString p1) {
        p0.addCommandLineBytes(p1);
        return;
    }

    public static void access$5500(TombstoneProtos$Tombstone p0, int p1) {
        p0.setProcessUptime(p1);
        return;
    }

    public static void access$5600(TombstoneProtos$Tombstone p0) {
        p0.clearProcessUptime();
        return;
    }

    public static void access$5700(TombstoneProtos$Tombstone p0, TombstoneProtos$Signal p1) {
        p0.setSignalInfo(p1);
        return;
    }

    public static void access$5800(TombstoneProtos$Tombstone p0, TombstoneProtos$Signal p1) {
        p0.mergeSignalInfo(p1);
        return;
    }

    public static void access$5900(TombstoneProtos$Tombstone p0) {
        p0.clearSignalInfo();
        return;
    }

    public static void access$6000(TombstoneProtos$Tombstone p0, String p1) {
        p0.setAbortMessage(p1);
        return;
    }

    public static void access$6100(TombstoneProtos$Tombstone p0) {
        p0.clearAbortMessage();
        return;
    }

    public static void access$6200(TombstoneProtos$Tombstone p0, ByteString p1) {
        p0.setAbortMessageBytes(p1);
        return;
    }

    public static void access$6300(TombstoneProtos$Tombstone p0, int p1, TombstoneProtos$CrashDetail p2) {
        p0.setCrashDetails(p1, p2);
        return;
    }

    public static void access$6400(TombstoneProtos$Tombstone p0, TombstoneProtos$CrashDetail p1) {
        p0.addCrashDetails(p1);
        return;
    }

    public static void access$6500(TombstoneProtos$Tombstone p0, int p1, TombstoneProtos$CrashDetail p2) {
        p0.addCrashDetails(p1, p2);
        return;
    }

    public static void access$6600(TombstoneProtos$Tombstone p0, Iterable p1) {
        p0.addAllCrashDetails(p1);
        return;
    }

    public static void access$6700(TombstoneProtos$Tombstone p0) {
        p0.clearCrashDetails();
        return;
    }

    public static void access$6800(TombstoneProtos$Tombstone p0, int p1) {
        p0.removeCrashDetails(p1);
        return;
    }

    public static void access$6900(TombstoneProtos$Tombstone p0, int p1, TombstoneProtos$Cause p2) {
        p0.setCauses(p1, p2);
        return;
    }

    public static void access$7000(TombstoneProtos$Tombstone p0, TombstoneProtos$Cause p1) {
        p0.addCauses(p1);
        return;
    }

    public static void access$7100(TombstoneProtos$Tombstone p0, int p1, TombstoneProtos$Cause p2) {
        p0.addCauses(p1, p2);
        return;
    }

    public static void access$7200(TombstoneProtos$Tombstone p0, Iterable p1) {
        p0.addAllCauses(p1);
        return;
    }

    public static void access$7300(TombstoneProtos$Tombstone p0) {
        p0.clearCauses();
        return;
    }

    public static void access$7400(TombstoneProtos$Tombstone p0, int p1) {
        p0.removeCauses(p1);
        return;
    }

    public static Map access$7500(TombstoneProtos$Tombstone p0) {
        p0.getMutableThreadsMap();
        return TombstoneProtos$Tombstone.getMutableThreadsMap(..);
    }

    public static Map access$7600(TombstoneProtos$Tombstone p0) {
        p0.getMutableGuestThreadsMap();
        return TombstoneProtos$Tombstone.getMutableGuestThreadsMap(..);
    }

    public static void access$7700(TombstoneProtos$Tombstone p0, int p1, TombstoneProtos$MemoryMapping p2) {
        p0.setMemoryMappings(p1, p2);
        return;
    }

    public static void access$7800(TombstoneProtos$Tombstone p0, TombstoneProtos$MemoryMapping p1) {
        p0.addMemoryMappings(p1);
        return;
    }

    public static void access$7900(TombstoneProtos$Tombstone p0, int p1, TombstoneProtos$MemoryMapping p2) {
        p0.addMemoryMappings(p1, p2);
        return;
    }

    public static void access$8000(TombstoneProtos$Tombstone p0, Iterable p1) {
        p0.addAllMemoryMappings(p1);
        return;
    }

    public static void access$8100(TombstoneProtos$Tombstone p0) {
        p0.clearMemoryMappings();
        return;
    }

    public static void access$8200(TombstoneProtos$Tombstone p0, int p1) {
        p0.removeMemoryMappings(p1);
        return;
    }

    public static void access$8300(TombstoneProtos$Tombstone p0, int p1, TombstoneProtos$LogBuffer p2) {
        p0.setLogBuffers(p1, p2);
        return;
    }

    public static void access$8400(TombstoneProtos$Tombstone p0, TombstoneProtos$LogBuffer p1) {
        p0.addLogBuffers(p1);
        return;
    }

    public static void access$8500(TombstoneProtos$Tombstone p0, int p1, TombstoneProtos$LogBuffer p2) {
        p0.addLogBuffers(p1, p2);
        return;
    }

    public static void access$8600(TombstoneProtos$Tombstone p0, Iterable p1) {
        p0.addAllLogBuffers(p1);
        return;
    }

    public static void access$8700(TombstoneProtos$Tombstone p0) {
        p0.clearLogBuffers();
        return;
    }

    public static void access$8800(TombstoneProtos$Tombstone p0, int p1) {
        p0.removeLogBuffers(p1);
        return;
    }

    public static void access$8900(TombstoneProtos$Tombstone p0, int p1, TombstoneProtos$FD p2) {
        p0.setOpenFds(p1, p2);
        return;
    }

    public static void access$9000(TombstoneProtos$Tombstone p0, TombstoneProtos$FD p1) {
        p0.addOpenFds(p1);
        return;
    }

    public static void access$9100(TombstoneProtos$Tombstone p0, int p1, TombstoneProtos$FD p2) {
        p0.addOpenFds(p1, p2);
        return;
    }

    public static void access$9200(TombstoneProtos$Tombstone p0, Iterable p1) {
        p0.addAllOpenFds(p1);
        return;
    }

    public static void access$9300(TombstoneProtos$Tombstone p0) {
        p0.clearOpenFds();
        return;
    }

    public static void access$9400(TombstoneProtos$Tombstone p0, int p1) {
        p0.removeOpenFds(p1);
        return;
    }

    public static void access$9500(TombstoneProtos$Tombstone p0, int p1) {
        p0.setPageSize(p1);
        return;
    }

    public static void access$9600(TombstoneProtos$Tombstone p0) {
        p0.clearPageSize();
        return;
    }

    public static void access$9700(TombstoneProtos$Tombstone p0, boolean p1) {
        p0.setHasBeen16KbMode(p1);
        return;
    }

    public static void access$9800(TombstoneProtos$Tombstone p0) {
        p0.clearHasBeen16KbMode();
        return;
    }

    public static void access$9900(TombstoneProtos$Tombstone p0, TombstoneProtos$StackHistoryBuffer p1) {
        p0.setStackHistoryBuffer(p1);
        return;
    }

    private void addAllCauses(Iterable p0) {
        TombstoneProtos$Tombstone.ensureCausesIsMutable();
        a.addAll(p0, causes_);
        return;
    }

    private void addAllCommandLine(Iterable p0) {
        TombstoneProtos$Tombstone.ensureCommandLineIsMutable();
        a.addAll(p0, commandLine_);
        return;
    }

    private void addAllCrashDetails(Iterable p0) {
        TombstoneProtos$Tombstone.ensureCrashDetailsIsMutable();
        a.addAll(p0, crashDetails_);
        return;
    }

    private void addAllLogBuffers(Iterable p0) {
        TombstoneProtos$Tombstone.ensureLogBuffersIsMutable();
        a.addAll(p0, logBuffers_);
        return;
    }

    private void addAllMemoryMappings(Iterable p0) {
        TombstoneProtos$Tombstone.ensureMemoryMappingsIsMutable();
        a.addAll(p0, memoryMappings_);
        return;
    }

    private void addAllOpenFds(Iterable p0) {
        TombstoneProtos$Tombstone.ensureOpenFdsIsMutable();
        a.addAll(p0, openFds_);
        return;
    }

    private void addCauses(int p0, TombstoneProtos$Cause p1) {
        p1.getClass();
        TombstoneProtos$Tombstone.ensureCausesIsMutable();
        causes_.add(p0, p1);
        return;
    }

    private void addCauses(TombstoneProtos$Cause p0) {
        p0.getClass();
        TombstoneProtos$Tombstone.ensureCausesIsMutable();
        causes_.add(p0);
        return;
    }

    private void addCommandLine(String p0) {
        p0.getClass();
        TombstoneProtos$Tombstone.ensureCommandLineIsMutable();
        commandLine_.add(p0);
        return;
    }

    private void addCommandLineBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        TombstoneProtos$Tombstone.ensureCommandLineIsMutable();
        p0.m();
        commandLine_.add(ByteString.m(..));
        return;
    }

    private void addCrashDetails(int p0, TombstoneProtos$CrashDetail p1) {
        p1.getClass();
        TombstoneProtos$Tombstone.ensureCrashDetailsIsMutable();
        crashDetails_.add(p0, p1);
        return;
    }

    private void addCrashDetails(TombstoneProtos$CrashDetail p0) {
        p0.getClass();
        TombstoneProtos$Tombstone.ensureCrashDetailsIsMutable();
        crashDetails_.add(p0);
        return;
    }

    private void addLogBuffers(int p0, TombstoneProtos$LogBuffer p1) {
        p1.getClass();
        TombstoneProtos$Tombstone.ensureLogBuffersIsMutable();
        logBuffers_.add(p0, p1);
        return;
    }

    private void addLogBuffers(TombstoneProtos$LogBuffer p0) {
        p0.getClass();
        TombstoneProtos$Tombstone.ensureLogBuffersIsMutable();
        logBuffers_.add(p0);
        return;
    }

    private void addMemoryMappings(int p0, TombstoneProtos$MemoryMapping p1) {
        p1.getClass();
        TombstoneProtos$Tombstone.ensureMemoryMappingsIsMutable();
        memoryMappings_.add(p0, p1);
        return;
    }

    private void addMemoryMappings(TombstoneProtos$MemoryMapping p0) {
        p0.getClass();
        TombstoneProtos$Tombstone.ensureMemoryMappingsIsMutable();
        memoryMappings_.add(p0);
        return;
    }

    private void addOpenFds(int p0, TombstoneProtos$FD p1) {
        p1.getClass();
        TombstoneProtos$Tombstone.ensureOpenFdsIsMutable();
        openFds_.add(p0, p1);
        return;
    }

    private void addOpenFds(TombstoneProtos$FD p0) {
        p0.getClass();
        TombstoneProtos$Tombstone.ensureOpenFdsIsMutable();
        openFds_.add(p0);
        return;
    }

    private void clearAbortMessage() {
        TombstoneProtos$Tombstone.getDefaultInstance();
        TombstoneProtos$Tombstone.getAbortMessage();
        abortMessage_ = TombstoneProtos$Tombstone.getAbortMessage(..);
        return;
    }

    private void clearArch() {
        arch_ = 0;
        return;
    }

    private void clearBuildFingerprint() {
        TombstoneProtos$Tombstone.getDefaultInstance();
        TombstoneProtos$Tombstone.getBuildFingerprint();
        buildFingerprint_ = TombstoneProtos$Tombstone.getBuildFingerprint(..);
        return;
    }

    private void clearCauses() {
        l1.emptyProtobufList();
        causes_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearCommandLine() {
        l1.emptyProtobufList();
        commandLine_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearCrashDetails() {
        l1.emptyProtobufList();
        crashDetails_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearGuestArch() {
        guestArch_ = 0;
        return;
    }

    private void clearHasBeen16KbMode() {
        hasBeen16KbMode_ = 0;
        return;
    }

    private void clearLogBuffers() {
        l1.emptyProtobufList();
        logBuffers_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearMemoryMappings() {
        l1.emptyProtobufList();
        memoryMappings_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearOpenFds() {
        l1.emptyProtobufList();
        openFds_ = l1.emptyProtobufList(..);
        return;
    }

    private void clearPageSize() {
        pageSize_ = 0;
        return;
    }

    private void clearPid() {
        pid_ = 0;
        return;
    }

    private void clearProcessUptime() {
        processUptime_ = 0;
        return;
    }

    private void clearRevision() {
        TombstoneProtos$Tombstone.getDefaultInstance();
        TombstoneProtos$Tombstone.getRevision();
        revision_ = TombstoneProtos$Tombstone.getRevision(..);
        return;
    }

    private void clearSelinuxLabel() {
        TombstoneProtos$Tombstone.getDefaultInstance();
        TombstoneProtos$Tombstone.getSelinuxLabel();
        selinuxLabel_ = TombstoneProtos$Tombstone.getSelinuxLabel(..);
        return;
    }

    private void clearSignalInfo() {
        signalInfo_ = 0;
        bitField0_ = bitField0_;
        return;
    }

    private void clearStackHistoryBuffer() {
        stackHistoryBuffer_ = 0;
        bitField0_ = bitField0_;
        return;
    }

    private void clearTid() {
        tid_ = 0;
        return;
    }

    private void clearTimestamp() {
        TombstoneProtos$Tombstone.getDefaultInstance();
        TombstoneProtos$Tombstone.getTimestamp();
        timestamp_ = TombstoneProtos$Tombstone.getTimestamp(..);
        return;
    }

    private void clearUid() {
        uid_ = 0;
        return;
    }

    private void ensureCausesIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(causes_);
        causes_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    private void ensureCommandLineIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(commandLine_);
        commandLine_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    private void ensureCrashDetailsIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(crashDetails_);
        crashDetails_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    private void ensureLogBuffersIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(logBuffers_);
        logBuffers_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    private void ensureMemoryMappingsIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(memoryMappings_);
        memoryMappings_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    private void ensureOpenFdsIsMutable() {
        if (if-nez(d)) goto L_f;
        l1.mutableCopy(openFds_);
        openFds_ = l1.mutableCopy(..);
      L_f:
        return;
    }

    public static TombstoneProtos$Tombstone getDefaultInstance() {
        return TombstoneProtos$Tombstone.DEFAULT_INSTANCE;
    }

    private Map getMutableGuestThreadsMap() {
        TombstoneProtos$Tombstone.internalGetMutableGuestThreads();
        return TombstoneProtos$Tombstone.internalGetMutableGuestThreads(..);
    }

    private Map getMutableThreadsMap() {
        TombstoneProtos$Tombstone.internalGetMutableThreads();
        return TombstoneProtos$Tombstone.internalGetMutableThreads(..);
    }

    private MapFieldLite internalGetGuestThreads() {
        return guestThreads_;
    }

    private MapFieldLite internalGetMutableGuestThreads() {
        if (if-nez(d)) goto L_c;
        guestThreads_.c();
        guestThreads_ = MapFieldLite.c(..);
      L_c:
        return guestThreads_;
    }

    private MapFieldLite internalGetMutableThreads() {
        if (if-nez(d)) goto L_c;
        threads_.c();
        threads_ = MapFieldLite.c(..);
      L_c:
        return threads_;
    }

    private MapFieldLite internalGetThreads() {
        return threads_;
    }

    private void mergeSignalInfo(TombstoneProtos$Signal p0) {
        p0.getClass();
        if (if-eqz(signalInfo_)) goto L_22;
        TombstoneProtos$Signal.getDefaultInstance();
        if (if-eq(signalInfo_, TombstoneProtos$Signal.getDefaultInstance(..))) goto L_22;
        TombstoneProtos$Signal.newBuilder(signalInfo_);
        i1.mergeFrom(p0);
        i1.mergeFrom(..).buildPartial();
        signalInfo_ = i1.buildPartial(..);
      L_22:
        signalInfo_ = i1.buildPartial(..);
      L_24:
        bitField0_ = bitField0_;
        return;
    }

    private void mergeStackHistoryBuffer(TombstoneProtos$StackHistoryBuffer p0) {
        p0.getClass();
        if (if-eqz(stackHistoryBuffer_)) goto L_22;
        TombstoneProtos$StackHistoryBuffer.getDefaultInstance();
        if (if-eq(stackHistoryBuffer_, TombstoneProtos$StackHistoryBuffer.getDefaultInstance(..))) goto L_22;
        TombstoneProtos$StackHistoryBuffer.newBuilder(stackHistoryBuffer_);
        i1.mergeFrom(p0);
        i1.mergeFrom(..).buildPartial();
        stackHistoryBuffer_ = i1.buildPartial(..);
      L_22:
        stackHistoryBuffer_ = i1.buildPartial(..);
      L_24:
        bitField0_ = bitField0_;
        return;
    }

    public static h0 newBuilder() {
        l1.createBuilder();
        return l1.createBuilder(..);
    }

    public static h0 newBuilder(TombstoneProtos$Tombstone p0) {
        l1.createBuilder(p0);
        return l1.createBuilder(..);
    }

    public static TombstoneProtos$Tombstone parseDelimitedFrom(InputStream p0) {
        l1.parseDelimitedFrom(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, p0);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$Tombstone parseDelimitedFrom(InputStream p0, yq1 p1) {
        l1.parseDelimitedFrom(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, p0, p1);
        return l1.parseDelimitedFrom(..);
    }

    public static TombstoneProtos$Tombstone parseFrom(ByteString p0) {
        l1.parseFrom(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Tombstone parseFrom(ByteString p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Tombstone parseFrom(f p0) {
        l1.parseFrom(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Tombstone parseFrom(f p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Tombstone parseFrom(InputStream p0) {
        l1.parseFrom(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Tombstone parseFrom(InputStream p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Tombstone parseFrom(ByteBuffer p0) {
        l1.parseFrom(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Tombstone parseFrom(ByteBuffer p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Tombstone parseFrom(byte[] p0) {
        l1.parseFrom(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, p0);
        return l1.parseFrom(..);
    }

    public static TombstoneProtos$Tombstone parseFrom(byte[] p0, yq1 p1) {
        l1.parseFrom(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, p0, p1);
        return l1.parseFrom(..);
    }

    public static dh4 parser() {
        l1.getParserForType();
        return l1.getParserForType(..);
    }

    private void removeCauses(int p0) {
        TombstoneProtos$Tombstone.ensureCausesIsMutable();
        causes_.remove(p0);
        return;
    }

    private void removeCrashDetails(int p0) {
        TombstoneProtos$Tombstone.ensureCrashDetailsIsMutable();
        crashDetails_.remove(p0);
        return;
    }

    private void removeLogBuffers(int p0) {
        TombstoneProtos$Tombstone.ensureLogBuffersIsMutable();
        logBuffers_.remove(p0);
        return;
    }

    private void removeMemoryMappings(int p0) {
        TombstoneProtos$Tombstone.ensureMemoryMappingsIsMutable();
        memoryMappings_.remove(p0);
        return;
    }

    private void removeOpenFds(int p0) {
        TombstoneProtos$Tombstone.ensureOpenFdsIsMutable();
        openFds_.remove(p0);
        return;
    }

    private void setAbortMessage(String p0) {
        p0.getClass();
        abortMessage_ = p0;
        return;
    }

    private void setAbortMessageBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        abortMessage_ = ByteString.m(..);
        return;
    }

    private void setArch(TombstoneProtos$Architecture p0) {
        p0.getNumber();
        arch_ = TombstoneProtos$Architecture.getNumber(..);
        return;
    }

    private void setArchValue(int p0) {
        arch_ = p0;
        return;
    }

    private void setBuildFingerprint(String p0) {
        p0.getClass();
        buildFingerprint_ = p0;
        return;
    }

    private void setBuildFingerprintBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        buildFingerprint_ = ByteString.m(..);
        return;
    }

    private void setCauses(int p0, TombstoneProtos$Cause p1) {
        p1.getClass();
        TombstoneProtos$Tombstone.ensureCausesIsMutable();
        causes_.set(p0, p1);
        return;
    }

    private void setCommandLine(int p0, String p1) {
        p1.getClass();
        TombstoneProtos$Tombstone.ensureCommandLineIsMutable();
        commandLine_.set(p0, p1);
        return;
    }

    private void setCrashDetails(int p0, TombstoneProtos$CrashDetail p1) {
        p1.getClass();
        TombstoneProtos$Tombstone.ensureCrashDetailsIsMutable();
        crashDetails_.set(p0, p1);
        return;
    }

    private void setGuestArch(TombstoneProtos$Architecture p0) {
        p0.getNumber();
        guestArch_ = TombstoneProtos$Architecture.getNumber(..);
        return;
    }

    private void setGuestArchValue(int p0) {
        guestArch_ = p0;
        return;
    }

    private void setHasBeen16KbMode(boolean p0) {
        hasBeen16KbMode_ = p0;
        return;
    }

    private void setLogBuffers(int p0, TombstoneProtos$LogBuffer p1) {
        p1.getClass();
        TombstoneProtos$Tombstone.ensureLogBuffersIsMutable();
        logBuffers_.set(p0, p1);
        return;
    }

    private void setMemoryMappings(int p0, TombstoneProtos$MemoryMapping p1) {
        p1.getClass();
        TombstoneProtos$Tombstone.ensureMemoryMappingsIsMutable();
        memoryMappings_.set(p0, p1);
        return;
    }

    private void setOpenFds(int p0, TombstoneProtos$FD p1) {
        p1.getClass();
        TombstoneProtos$Tombstone.ensureOpenFdsIsMutable();
        openFds_.set(p0, p1);
        return;
    }

    private void setPageSize(int p0) {
        pageSize_ = p0;
        return;
    }

    private void setPid(int p0) {
        pid_ = p0;
        return;
    }

    private void setProcessUptime(int p0) {
        processUptime_ = p0;
        return;
    }

    private void setRevision(String p0) {
        p0.getClass();
        revision_ = p0;
        return;
    }

    private void setRevisionBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        revision_ = ByteString.m(..);
        return;
    }

    private void setSelinuxLabel(String p0) {
        p0.getClass();
        selinuxLabel_ = p0;
        return;
    }

    private void setSelinuxLabelBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        selinuxLabel_ = ByteString.m(..);
        return;
    }

    private void setSignalInfo(TombstoneProtos$Signal p0) {
        p0.getClass();
        signalInfo_ = p0;
        bitField0_ = bitField0_;
        return;
    }

    private void setStackHistoryBuffer(TombstoneProtos$StackHistoryBuffer p0) {
        p0.getClass();
        stackHistoryBuffer_ = p0;
        bitField0_ = bitField0_;
        return;
    }

    private void setTid(int p0) {
        tid_ = p0;
        return;
    }

    private void setTimestamp(String p0) {
        p0.getClass();
        timestamp_ = p0;
        return;
    }

    private void setTimestampBytes(ByteString p0) {
        a.checkByteStringIsUtf8(p0);
        p0.m();
        timestamp_ = ByteString.m(..);
        return;
    }

    private void setUid(int p0) {
        uid_ = p0;
        return;
    }

    public boolean containsGuestThreads(int p0) {
        TombstoneProtos$Tombstone.internalGetGuestThreads();
        Integer.valueOf(p0);
        AbstractMap.containsKey(Integer.valueOf(..));
        return AbstractMap.containsKey(..);
    }

    public boolean containsThreads(int p0) {
        TombstoneProtos$Tombstone.internalGetThreads();
        Integer.valueOf(p0);
        AbstractMap.containsKey(Integer.valueOf(..));
        return AbstractMap.containsKey(..);
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke p0, Object p1, Object p2) {
        p0.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_91;
        if (if-eq(Enum.ordinal(..), 2)) goto L_46;
        if (if-eq(Enum.ordinal(..), 3)) goto L_40;
        if (if-eq(Enum.ordinal(..), 4)) goto L_36;
        if (if-eq(Enum.ordinal(..), 5)) goto L_33;
        if (if-ne(Enum.ordinal(..), 6)) goto L_31;
        if (if-nez(TombstoneProtos$Tombstone.PARSER)) goto L_30;
        if (if-nez(TombstoneProtos$Tombstone.PARSER)) goto L_2c;
        new f72(TombstoneProtos$Tombstone.DEFAULT_INSTANCE);
        PARSER = new f72(..);
      L_2c:
        return new f72(..);
      L_2e:
        throw new f72(..);
      L_30:
        return new f72(..);
      L_31:
        throw 0;
      L_33:
        return TombstoneProtos$Tombstone.DEFAULT_INSTANCE;
      L_36:
        TombstoneProtos$Tombstone.access$2500();
        new i1(TombstoneProtos$Tombstone.access$2500(..));
        return new i1(..);
      L_40:
        new TombstoneProtos$Tombstone();
        return new TombstoneProtos$Tombstone(..);
      L_46:
        l1.newMessageInfo(TombstoneProtos$Tombstone.DEFAULT_INSTANCE, "������ȈȈȈȈ\tȚ\nဉ��Ȉ22ဉ", TombstoneProtos$Tombstone.<init>(..));
        return l1.newMessageInfo(..);
      L_91:
        Byte.valueOf(1);
        return Byte.valueOf(..);
    }

    public String getAbortMessage() {
        return abortMessage_;
    }

    public ByteString getAbortMessageBytes() {
        ByteString.d(abortMessage_);
        return ByteString.d(..);
    }

    public TombstoneProtos$Architecture getArch() {
        TombstoneProtos$Architecture.forNumber(arch_);
        if (if-nez(TombstoneProtos$Architecture.forNumber(..))) goto L_a;
      L_a:
        return TombstoneProtos$Architecture.UNRECOGNIZED;
    }

    public int getArchValue() {
        return arch_;
    }

    public String getBuildFingerprint() {
        return buildFingerprint_;
    }

    public ByteString getBuildFingerprintBytes() {
        ByteString.d(buildFingerprint_);
        return ByteString.d(..);
    }

    public TombstoneProtos$Cause getCauses(int p0) {
        causes_.get(p0);
        return List.get(..);
    }

    public int getCausesCount() {
        causes_.size();
        return List.size(..);
    }

    public List getCausesList() {
        return causes_;
    }

    public h getCausesOrBuilder(int p0) {
        causes_.get(p0);
        return List.get(..);
    }

    public List getCausesOrBuilderList() {
        return causes_;
    }

    public String getCommandLine(int p0) {
        commandLine_.get(p0);
        return List.get(..);
    }

    public ByteString getCommandLineBytes(int p0) {
        commandLine_.get(p0);
        ByteString.d(List.get(..));
        return ByteString.d(..);
    }

    public int getCommandLineCount() {
        commandLine_.size();
        return List.size(..);
    }

    public List getCommandLineList() {
        return commandLine_;
    }

    public TombstoneProtos$CrashDetail getCrashDetails(int p0) {
        crashDetails_.get(p0);
        return List.get(..);
    }

    public int getCrashDetailsCount() {
        crashDetails_.size();
        return List.size(..);
    }

    public List getCrashDetailsList() {
        return crashDetails_;
    }

    public j getCrashDetailsOrBuilder(int p0) {
        crashDetails_.get(p0);
        return List.get(..);
    }

    public List getCrashDetailsOrBuilderList() {
        return crashDetails_;
    }

    public TombstoneProtos$Architecture getGuestArch() {
        TombstoneProtos$Architecture.forNumber(guestArch_);
        if (if-nez(TombstoneProtos$Architecture.forNumber(..))) goto L_a;
      L_a:
        return TombstoneProtos$Architecture.UNRECOGNIZED;
    }

    public int getGuestArchValue() {
        return guestArch_;
    }

    public Map getGuestThreads() {
        TombstoneProtos$Tombstone.getGuestThreadsMap();
        return TombstoneProtos$Tombstone.getGuestThreadsMap(..);
    }

    public int getGuestThreadsCount() {
        TombstoneProtos$Tombstone.internalGetGuestThreads();
        AbstractMap.size();
        return AbstractMap.size(..);
    }

    public Map getGuestThreadsMap() {
        TombstoneProtos$Tombstone.internalGetGuestThreads();
        Collections.unmodifiableMap(TombstoneProtos$Tombstone.internalGetGuestThreads(..));
        return Collections.unmodifiableMap(..);
    }

    public TombstoneProtos$Thread getGuestThreadsOrDefault(int p0, TombstoneProtos$Thread p1) {
        TombstoneProtos$Tombstone.internalGetGuestThreads();
        Integer.valueOf(p0);
        LinkedHashMap.get(Integer.valueOf(..));
        if (if-eqz(LinkedHashMap.get(..))) goto L_11;
        return LinkedHashMap.get(..);
      L_11:
        return p1;
    }

    public TombstoneProtos$Thread getGuestThreadsOrThrow(int p0) {
        TombstoneProtos$Tombstone.internalGetGuestThreads();
        Integer.valueOf(p0);
        LinkedHashMap.get(Integer.valueOf(..));
        if (if-eqz(LinkedHashMap.get(..))) goto L_11;
        return LinkedHashMap.get(..);
      L_11:
        ts3.q();
        return 0;
    }

    public boolean getHasBeen16KbMode() {
        return hasBeen16KbMode_;
    }

    public TombstoneProtos$LogBuffer getLogBuffers(int p0) {
        logBuffers_.get(p0);
        return List.get(..);
    }

    public int getLogBuffersCount() {
        logBuffers_.size();
        return List.size(..);
    }

    public List getLogBuffersList() {
        return logBuffers_;
    }

    public o getLogBuffersOrBuilder(int p0) {
        logBuffers_.get(p0);
        return List.get(..);
    }

    public List getLogBuffersOrBuilderList() {
        return logBuffers_;
    }

    public TombstoneProtos$MemoryMapping getMemoryMappings(int p0) {
        memoryMappings_.get(p0);
        return List.get(..);
    }

    public int getMemoryMappingsCount() {
        memoryMappings_.size();
        return List.size(..);
    }

    public List getMemoryMappingsList() {
        return memoryMappings_;
    }

    public z getMemoryMappingsOrBuilder(int p0) {
        memoryMappings_.get(p0);
        return List.get(..);
    }

    public List getMemoryMappingsOrBuilderList() {
        return memoryMappings_;
    }

    public TombstoneProtos$FD getOpenFds(int p0) {
        openFds_.get(p0);
        return List.get(..);
    }

    public int getOpenFdsCount() {
        openFds_.size();
        return List.size(..);
    }

    public List getOpenFdsList() {
        return openFds_;
    }

    public l getOpenFdsOrBuilder(int p0) {
        openFds_.get(p0);
        return List.get(..);
    }

    public List getOpenFdsOrBuilderList() {
        return openFds_;
    }

    public int getPageSize() {
        return pageSize_;
    }

    public int getPid() {
        return pid_;
    }

    public int getProcessUptime() {
        return processUptime_;
    }

    public String getRevision() {
        return revision_;
    }

    public ByteString getRevisionBytes() {
        ByteString.d(revision_);
        return ByteString.d(..);
    }

    public String getSelinuxLabel() {
        return selinuxLabel_;
    }

    public ByteString getSelinuxLabelBytes() {
        ByteString.d(selinuxLabel_);
        return ByteString.d(..);
    }

    public TombstoneProtos$Signal getSignalInfo() {
        if (if-nez(signalInfo_)) goto L_8;
        TombstoneProtos$Signal.getDefaultInstance();
      L_8:
        return TombstoneProtos$Signal.getDefaultInstance(..);
    }

    public TombstoneProtos$StackHistoryBuffer getStackHistoryBuffer() {
        if (if-nez(stackHistoryBuffer_)) goto L_8;
        TombstoneProtos$StackHistoryBuffer.getDefaultInstance();
      L_8:
        return TombstoneProtos$StackHistoryBuffer.getDefaultInstance(..);
    }

    public Map getThreads() {
        TombstoneProtos$Tombstone.getThreadsMap();
        return TombstoneProtos$Tombstone.getThreadsMap(..);
    }

    public int getThreadsCount() {
        TombstoneProtos$Tombstone.internalGetThreads();
        AbstractMap.size();
        return AbstractMap.size(..);
    }

    public Map getThreadsMap() {
        TombstoneProtos$Tombstone.internalGetThreads();
        Collections.unmodifiableMap(TombstoneProtos$Tombstone.internalGetThreads(..));
        return Collections.unmodifiableMap(..);
    }

    public TombstoneProtos$Thread getThreadsOrDefault(int p0, TombstoneProtos$Thread p1) {
        TombstoneProtos$Tombstone.internalGetThreads();
        Integer.valueOf(p0);
        LinkedHashMap.get(Integer.valueOf(..));
        if (if-eqz(LinkedHashMap.get(..))) goto L_11;
        return LinkedHashMap.get(..);
      L_11:
        return p1;
    }

    public TombstoneProtos$Thread getThreadsOrThrow(int p0) {
        TombstoneProtos$Tombstone.internalGetThreads();
        Integer.valueOf(p0);
        LinkedHashMap.get(Integer.valueOf(..));
        if (if-eqz(LinkedHashMap.get(..))) goto L_11;
        return LinkedHashMap.get(..);
      L_11:
        ts3.q();
        return 0;
    }

    public int getTid() {
        return tid_;
    }

    public String getTimestamp() {
        return timestamp_;
    }

    public ByteString getTimestampBytes() {
        ByteString.d(timestamp_);
        return ByteString.d(..);
    }

    public int getUid() {
        return uid_;
    }

    public boolean hasSignalInfo() {
        if (if-eqz(bitField0_)) goto L_7;
        return 1;
      L_7:
        return 0;
    }

    public boolean hasStackHistoryBuffer() {
        if (if-eqz(bitField0_)) goto L_8;
        return 1;
      L_8:
        return 0;
    }

}

