// Package bundle: io.sentry.android.core.internal.threaddump (3 classes)

// ============================================================
// CLASS: io.sentry.android.core.internal.threaddump.AppClass_535 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.threaddump.AppClass_535
package io.sentry.android.core.internal.threaddump;

public final class AppClass_535 /* orig: a */ {
    public String a;

}


// ============================================================
// CLASS: io.sentry.android.core.internal.threaddump.AppClass_536 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.threaddump.AppClass_536
package io.sentry.android.core.internal.threaddump;

public final class AppClass_536 /* orig: b */ {
    public ArrayList a;
    public int b;
    public int c;

    public final a a() {
        if (if-ltz(c)) goto L_15;
        if (if-ge(c, b)) goto L_15;
        c = v2;
        a.get(c);
        return ArrayList.get(..);
      L_15:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.threaddump.AppClass_537 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.threaddump.AppClass_537
package io.sentry.android.core.internal.threaddump;

public final class AppClass_537 /* orig: c */ {
    public static final Pattern f;
    public static final Pattern g;
    public static final Pattern h;
    public static final Pattern i;
    public static final Pattern j;
    public static final Pattern k;
    public static final Pattern l;
    public static final Pattern m;
    public static final Pattern n;
    public static final Pattern o;
    public static final Pattern p;
    public static final Pattern q;
    public v5 a;
    public boolean b;
    public s c;
    public HashMap d;
    public ArrayList e;

    static <clinit>() {
        Pattern.compile("\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)");
        f = Pattern.compile(..);
        Pattern.compile("\"(.*)\" (.*) ?sysTid=(\\d+)");
        g = Pattern.compile(..);
        Pattern.compile(" *(?:native: )?#(\\d+) \\S+ ([0-9a-fA-F]+)\\s+((.*?)(?:\\s+\\(deleted\\))?(?:\\s+\\(offset (.*?)\\))?)(?:\\s+\\((?:\\?\\?\\?|(.*?)(?:\\+(\\d+))?)\\))?(?:\\s+\\(BuildId: (.*?)\\))?");
        h = Pattern.compile(..);
        Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)");
        i = Pattern.compile(..);
        Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)");
        j = Pattern.compile(..);
        Pattern.compile(" *- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
        k = Pattern.compile(..);
        Pattern.compile(" *- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
        l = Pattern.compile(..);
        Pattern.compile(" *- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
        m = Pattern.compile(..);
        Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
        n = Pattern.compile(..);
        Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))");
        o = Pattern.compile(..);
        Pattern.compile(" *- waiting to lock an unknown object");
        p = Pattern.compile(..);
        Pattern.compile("\\s+");
        q = Pattern.compile(..);
        return;
    }

    public static void a(b0 p0, y4 p1) {
        if (if-nez(N)) goto L_9;
        new HashMap();
      L_9:
        new HashMap(..).get(e);
        if (if-eqz(Map.get(..))) goto L_1e;
        Math.max(d, d);
        d = Math.max(..);
      L_1e:
        new Object();
        d = d;
        e = e;
        i = i;
        v = v;
        w = w;
        a.K(A);
        A = a.K(..);
        new HashMap(..).put(e, new Object(..));
      L_42:
        N = new HashMap(..);
        return;
    }

    public static Long b(Matcher p0, int p1) {
        p0.group(p1);
        if (if-eqz(Matcher.group(..))) goto L_16;
        Matcher.group(..).length();
        if (if-nez(String.length(..))) goto L_d;
      L_d:
        Long.parseLong(Matcher.group(..));
        Long.valueOf(Long.parseLong(..), String.length(..));
        return Long.valueOf(..);
      L_16:
        return 0;
    }

    public static boolean c(Matcher p0, String p1) {
        p0.reset(p1);
        p0.matches();
        return Matcher.matches(..);
    }

    public final void d(b p0) {
        c.f.matcher("");
        c.g.matcher("");
      L_16:
        if (if-ge(c, b)) goto L_407;
        p0.a();
        if (if-nez(b.a(..))) goto L_2f;
        a.getLogger();
        r0.f(SentryLevel.WARNING, "Internal error while parsing thread dump.", b);
        return;
      L_2f:
        c.c(Pattern.matcher(..), a);
        if (if-nez(c.c(..))) goto L_4e;
        c.c(Pattern.matcher(..), a);
        if (if-eqz(c.c(..))) goto L_3e;
      L_3e:
      L_4e:
        c = c;
        new Object();
        c.f.matcher("");
        c.g.matcher("");
        if (if-ge(c, b)) goto L_78;
        SentryLevel.WARNING.a();
        if (if-nez(b.a(..))) goto L_8a;
        a.getLogger();
        r0.f(SentryLevel.WARNING, "Internal error while parsing thread dump.", 0);
      L_78:
      L_8a:
        c.c(Pattern.matcher(..), a);
        if (if-eqz(c.c(..))) goto L_d1;
        c.b(Pattern.matcher(..), 4);
        if (if-nez(c.b(..))) goto L_a8;
        a.getLogger();
        r0.f(SentryLevel.DEBUG, "No thread id in the dump, skipping thread.", 0);
      L_a8:
        d = c.b(..);
        Pattern.matcher(..).group(1);
        i = Matcher.group(..);
        Pattern.matcher(..).group(5);
        if (if-eqz(Matcher.group(..))) goto L_f4;
        Matcher.group(..).contains(" ");
        if (if-eqz(String.contains(..))) goto L_ce;
        Matcher.group(..).indexOf(32);
        Matcher.group(..).substring(0, String.indexOf(..));
        v = String.substring(..);
      L_ce:
        v = Matcher.group(..);
      L_d1:
        c.c(0, a);
        if (if-eqz(c.c(..))) goto L_f4;
        c.b(0, 3);
        if (if-nez(c.b(..))) goto L_eb;
        a.getLogger();
        r0.f(SentryLevel.DEBUG, String.substring(..), 0);
      L_eb:
        d = c.b(..);
        0.group(1);
        i = Matcher.group(..);
      L_f4:
        if (if-eqz(i)) goto L_119;
        i.equals("main");
        Boolean.valueOf(String.equals(..));
        L = Boolean.valueOf(..);
        Boolean.valueOf(String.equals(..));
        w = Boolean.valueOf(..);
        if (if-eqz(String.equals(..))) goto L_112;
        if (if-nez(b)) goto L_112;
      L_112:
      L_113:
        Boolean.valueOf(0);
        A = Boolean.valueOf(..);
      L_119:
        new ArrayList();
        c.h.matcher("");
        c.i.matcher("");
        c.j.matcher("");
        c.k.matcher("");
        c.m.matcher("");
        c.l.matcher("");
        c.o.matcher("");
        c.n.matcher("");
        c.p.matcher("");
        c.q.matcher("");
      L_172:
        if (if-ge(c, b)) goto L_188;
        SentryLevel.WARNING.a();
        if (if-nez(b.a(..))) goto L_18c;
        a.getLogger();
        r0.f(SentryLevel.WARNING, 0, 0);
      L_188:
      L_18c:
        c.c(Pattern.matcher(..), a);
        if (if-eqz(c.c(..))) goto L_1f2;
        new Object();
        Pattern.matcher(..).group(1);
        Pattern.matcher(..).group(2);
        g.d(Matcher.group(..), ".", Matcher.group(..));
        A = g.d(..);
        Pattern.matcher(..).group(3);
        w = Matcher.group(..);
        Pattern.matcher(..).group(4);
        v = Matcher.group(..);
        Pattern.matcher(..).group(5);
        if (if-eqz(Matcher.group(..))) goto L_1d8;
        Matcher.group(..).length();
        if (if-nez(String.length(..))) goto L_1cd;
      L_1cd:
        Integer.parseInt(Matcher.group(..));
        Integer.valueOf(Integer.parseInt(..));
        if (if-ltz(Integer.parseInt(..))) goto L_1d8;
      L_1d8:
      L_1da:
        B = 0;
        c.d(g.d(..));
        O = s.d(..);
        new ArrayList(..).add(new Object(..));
      L_1e7:
      L_1ee:
      L_1f2:
        c.c(Pattern.matcher(..), s.d(..));
        if (if-eqz(c.c(..))) goto L_28a;
        new Object();
        Pattern.matcher(..).group(3);
        P = Matcher.group(..);
        Pattern.matcher(..).group(6);
        w = Matcher.group(..);
        Pattern.matcher(..).group(7);
        if (if-eqz(Matcher.group(..))) goto L_227;
        Matcher.group(..).length();
        if (if-nez(String.length(..))) goto L_21e;
      L_21e:
        Integer.parseInt(Matcher.group(..));
        Integer.valueOf(Integer.parseInt(..));
      L_227:
      L_229:
        B = 0;
        new StringBuilder("0x");
        Pattern.matcher(..).group(Pattern.matcher(..));
        new StringBuilder(..).append(Matcher.group(..));
        new StringBuilder(..).toString();
        U = StringBuilder.toString(..);
        R = "native";
        Pattern.matcher(..).group(8);
        if (if-nez(Matcher.group(..))) goto L_24c;
      L_24c:
        a.d(Matcher.group(..));
      L_250:
        if (if-eqz(a.d(..))) goto L_281;
        d.containsKey(a.d(..));
        if (if-nez(HashMap.containsKey(..))) goto L_276;
        new DebugImage();
        new DebugImage(..).setDebugId(a.d(..));
        new DebugImage(..).setType("elf");
        Pattern.matcher(..).group(4);
        new DebugImage(..).setCodeFile(Matcher.group(..));
        new DebugImage(..).setCodeId(Matcher.group(..));
        d.put(a.d(..), new DebugImage(..));
      L_276:
      L_278:
        "rel:".concat(a.d(..));
        V = String.concat(..);
      L_281:
      L_283:
        new ArrayList(..).add(new Object(..));
      L_28a:
        c.c(SentryLevel.WARNING, new Object(..));
        if (if-eqz(c.c(..))) goto L_2bc;
        new Object();
        SentryLevel.WARNING.group(1);
        SentryLevel.WARNING.group(a.d(..));
        g.d(Matcher.group(..), String.concat(..), Matcher.group(..));
        A = g.d(..);
        SentryLevel.WARNING.group(3);
        w = Matcher.group(..);
        c.d(g.d(..));
        O = s.d(..);
        Q = Boolean.TRUE;
        new ArrayList(..).add(new Object(..));
      L_2bc:
        c.c(0, Boolean.TRUE);
        if (if-eqz(c.c(..))) goto L_2e6;
        if (if-eqz(new Object(..))) goto L_1e7;
        new Object();
        d = 1;
        0.group(1);
        e = Matcher.group(..);
        0.group(Matcher.group(..));
        i = Matcher.group(..);
        0.group(3);
        v = Matcher.group(..);
        Z = new Object(..);
        c.a(v5.getLogger(..), new Object(..));
      L_2e6:
        c.c(Pattern.matcher(..), new Object(..));
        if (if-eqz(c.c(..))) goto L_310;
        if (if-eqz(new Object(..))) goto L_1e7;
        new Object();
        d = Matcher.group(..);
        Pattern.matcher(..).group(1);
        e = Matcher.group(..);
        Pattern.matcher(..).group(Matcher.group(..));
        i = Matcher.group(..);
        Pattern.matcher(..).group(3);
        v = Matcher.group(..);
        Z = new Object(..);
        c.a(v5.getLogger(..), new Object(..));
      L_310:
        c.c(Pattern.matcher(..), new Object(..));
        if (if-eqz(c.c(..))) goto L_33b;
        if (if-eqz(new Object(..))) goto L_1e7;
        new Object();
        d = 4;
        Pattern.matcher(..).group(1);
        e = Matcher.group(..);
        Pattern.matcher(..).group(Matcher.group(..));
        i = Matcher.group(..);
        Pattern.matcher(..).group(3);
        v = Matcher.group(..);
        Z = new Object(..);
        c.a(v5.getLogger(..), new Object(..));
      L_33b:
        c.c(Pattern.matcher(..), new Object(..));
        if (if-eqz(c.c(..))) goto L_36c;
        if (if-eqz(new Object(..))) goto L_1e7;
        new Object();
        d = 4;
        Pattern.matcher(..).group(1);
        e = Matcher.group(..);
        Pattern.matcher(..).group(Matcher.group(..));
        i = Matcher.group(..);
        Pattern.matcher(..).group(3);
        v = Matcher.group(..);
        c.b(Pattern.matcher(..), 4);
        w = c.b(..);
        Z = new Object(..);
        c.a(v5.getLogger(..), new Object(..));
      L_36c:
        c.c(Pattern.matcher(..), new Object(..));
        if (if-eqz(c.c(..))) goto L_3a5;
        if (if-eqz(new Object(..))) goto L_39e;
        new Object();
        d = 4;
        Pattern.matcher(..).group(1);
        e = Matcher.group(..);
        Pattern.matcher(..).group(c.b(..));
        i = Matcher.group(..);
        Pattern.matcher(..).group(3);
        v = Matcher.group(..);
        Z = new Object(..);
        c.a(v5.getLogger(..), new Object(..));
      L_39b:
      L_39e:
      L_3a5:
        c.c(Pattern.matcher(..), new Object(..));
        if (if-eqz(c.c(..))) goto L_3bf;
        if (if-eqz(new Object(..))) goto L_39b;
        new Object();
        d = Pattern.matcher(..);
        Z = new Object(..);
        c.a(v5.getLogger(..), new Object(..));
      L_3bf:
        new Object(..).length();
        if (if-eqz(String.length(..))) goto L_3de;
        c.c(Pattern.matcher(..), new Object(..));
        if (if-eqz(c.c(..))) goto L_3ce;
      L_3ce:
      L_3de:
        Collections.reverse(new ArrayList(..));
        new z(new ArrayList(..));
        i = Boolean.TRUE;
        M = new z(..);
      L_3ec:
        if (if-eqz(v5.getLogger(..))) goto L_3f5;
        e.add(v5.getLogger(..));
      L_3f5:
      L_407:
        return;
    }

}

