// Package bundle: io.sentry.internal.modules (6 classes)

// ============================================================
// CLASS: io.sentry.internal.modules.AppClass_352 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.internal.modules.AppClass_352
package io.sentry.internal.modules;

public abstract class AppClass_352 /* orig: a */ {
    public abstract Map a() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.internal.modules.AppClass_353 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.internal.modules.AppClass_353
package io.sentry.internal.modules;

public final class AppClass_353 /* orig: b */ {
    public String a;
    public String b;

}


// ============================================================
// CLASS: io.sentry.internal.modules.AppClass_354 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.internal.modules.AppClass_354
package io.sentry.internal.modules;

public final class AppClass_354 /* orig: c */ extends d {
    public Pattern e;
    public Pattern f;
    public ClassLoader g;

    public final Map b() {
        new HashMap();
        new ArrayList();
        g.getResources("META-INF/MANIFEST.MF");
      L_12:
        ClassLoader.getResources(..).hasMoreElements();
        if (if-eqz(Enumeration.hasMoreElements(..))) goto L_76;
        ClassLoader.getResources(..).nextElement();
        Enumeration.nextElement(..).toString();
        e.matcher(URL.toString(..));
        Pattern.matcher(..).matches();
        if (if-eqz(Matcher.matches(..))) goto L_3b;
        Pattern.matcher(..).groupCount();
        if (if-ne(Matcher.groupCount(..), 1)) goto L_3b;
        Pattern.matcher(..).group(1);
      L_3b:
      L_3c:
        if (if-nez(0)) goto L_3f;
      L_3f:
        f.matcher(0);
        Pattern.matcher(..).matches();
        if (if-eqz(Matcher.matches(..))) goto L_66;
        Pattern.matcher(..).groupCount();
        if (if-ne(Matcher.groupCount(..), 2)) goto L_66;
        Pattern.matcher(..).group(1);
        Pattern.matcher(..).group(2);
        new Object();
        a = Matcher.group(..);
        b = Matcher.group(..);
        VarHandle.storeStoreFence();
      L_66:
        if (if-eqz(new Object(..))) goto L_12;
        new ArrayList(..).add(new Object(..));
        a.d(SentryLevel.ERROR, "Unable to detect modules via manifest files.", ClassLoader.getResources(..));
      L_76:
        new ArrayList(..).iterator();
      L_7a:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8e;
        ArrayList.iterator(..).next();
        new HashMap(..).put(a, b);
      L_8e:
        return new HashMap(..);
    }

}


// ============================================================
// CLASS: io.sentry.internal.modules.AppClass_355 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.internal.modules.AppClass_355
package io.sentry.internal.modules;

public abstract class AppClass_355 /* orig: d */ {
    public static final Charset d;
    public final r0 a;
    public final AutoClosableReentrantLock b;
    public Map c;

    static <clinit>() {
        Charset.forName("UTF-8");
        d = Charset.forName(..);
        return;
    }

    public d(r0 p0) {
        new Object();
        new ReentrantLock();
        b = new ReentrantLock(..);
        c = 0;
        a = p0;
        return;
    }

    public final Map a() {
        if (if-nez(c)) goto L_24;
        b.a();
        if (if-nez(c)) goto L_17;
        d.b();
        c = d.b(..);
      L_17:
        AutoClosableReentrantLock.a(..).close();
      L_1b:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_23:
        throw this;
      L_24:
        return c;
    }

    public abstract Map b() {
        // native or abstract
    }

    public final TreeMap c(InputStream p0) {
        new TreeMap();
        new InputStreamReader(p0, d.d);
        new BufferedReader(new InputStreamReader(..));
        new BufferedReader(..).readLine();
      L_17:
        if (if-eqz(BufferedReader.readLine(..))) goto L_34;
        BufferedReader.readLine(..).lastIndexOf(58);
        BufferedReader.readLine(..).substring(0, String.lastIndexOf(..));
        BufferedReader.readLine(..).substring(String.lastIndexOf(..));
        new TreeMap(..).put(String.substring(..), String.substring(..));
        new BufferedReader(..).readLine();
      L_34:
        new TreeMap(..).size();
        Integer.valueOf(TreeMap.size(..));
        a.f(SentryLevel.DEBUG, "Extracted %d modules from resources.", v3);
        new BufferedReader(..).close();
        return new TreeMap(..);
      L_4f:
        new BufferedReader(..).close();
        SentryLevel.DEBUG.addSuppressed(new BufferedReader(..));
      L_57:
        throw SentryLevel.DEBUG;
      L_58:
        a.b(SentryLevel.ERROR, SentryLevel.DEBUG, "%s file is malformed.", Throwable.addSuppressed(..));
      L_66:
        a.d(SentryLevel.ERROR, "Error extracting modules.", SentryLevel.DEBUG);
      L_6d:
        return new TreeMap(..);
    }

}


// ============================================================
// CLASS: io.sentry.internal.modules.AppClass_356 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.internal.modules.AppClass_356
package io.sentry.internal.modules;

public final class AppClass_356 /* orig: e */ {
    public static final e a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final Map a() {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.internal.modules.AppClass_357 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.internal.modules.AppClass_357
package io.sentry.internal.modules;

public final class AppClass_357 /* orig: f */ extends d {
    public final int e;
    public Object f;

    public f(r0 p0, int p1) {
        e = p1;
        new d(p0);
        return;
    }

    public final Map b() {
        new TreeMap();
        f.iterator();
      L_18:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2e;
        List.iterator(..).next();
        Iterator.next(..).a();
        if (if-eqz(a.a(..))) goto L_18;
        new TreeMap(..).putAll(a.a(..));
      L_2e:
        return new TreeMap(..);
        new TreeMap();
        f.getAssets();
        Context.getAssets(..).open("sentry-external-modules.txt");
        List.iterator(..).c(AssetManager.open(..));
        if (if-eqz(AssetManager.open(..))) goto L_49;
        AssetManager.open(..).close();
      L_49:
        if (if-eqz(AssetManager.open(..))) goto L_58;
        AssetManager.open(..).close();
        d.c(..).addSuppressed(AssetManager.open(..));
      L_58:
        throw d.c(..);
      L_59:
        a.d(SentryLevel.ERROR, "Error extracting modules.", d.c(..));
        a.f(SentryLevel.INFO, SentryLevel.ERROR, r0.d(..));
      L_6a:
        return d.c(..);
        new TreeMap();
        f.getResourceAsStream(r0.d(..));
        if (if-nez(ClassLoader.getResourceAsStream(..))) goto L_8f;
        a.f(SentryLevel.INFO, SentryLevel.ERROR, v2);
        if (if-eqz(ClassLoader.getResourceAsStream(..))) goto L_b2;
        ClassLoader.getResourceAsStream(..).close();
      L_8f:
        SentryLevel.INFO.c(ClassLoader.getResourceAsStream(..));
        ClassLoader.getResourceAsStream(..).close();
      L_98:
        if (if-eqz(ClassLoader.getResourceAsStream(..))) goto L_a2;
        ClassLoader.getResourceAsStream(..).close();
        d.c(..).addSuppressed(SentryLevel.ERROR);
      L_a2:
        throw d.c(..);
      L_a3:
        a.d(SentryLevel.INFO, "Access to resources failed.", d.c(..));
      L_ab:
        a.d(SentryLevel.INFO, "Access to resources denied.", d.c(..));
      L_b2:
        return d.c(..);
    }

}

