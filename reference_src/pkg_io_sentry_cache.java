// Package bundle: io.sentry.cache (6 classes)

// ============================================================
// CLASS: io.sentry.cache.AppClass_303 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.cache.AppClass_303
package io.sentry.cache;

public abstract class AppClass_303 /* orig: a */ {
    public static final Charset a;

    static <clinit>() {
        Charset.forName("UTF-8");
        a = Charset.forName(..);
        return;
    }

    public static void a(v5 p0, String p1, String p2) {
        a.b(p0, p1);
        if (if-nez(a.b(..))) goto L_15;
        p0.getLogger();
        r0.f(SentryLevel.INFO, "Cache dir is not set, cannot delete from scope cache", 0);
        return;
      L_15:
        new File(SentryLevel.INFO, 0);
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "Deleting %s from scope cache", v5);
        new File(..).delete();
        if (if-nez(File.delete(..))) goto L_42;
        v5.getLogger();
        new File(..).getAbsolutePath();
        r0.f(SentryLevel.INFO, "Failed to delete: %s", v5);
      L_42:
        return;
    }

    public static File b(v5 p0, String p1) {
        p0.getCacheDirPath();
        if (if-nez(v5.getCacheDirPath(..))) goto L_8;
        return 0;
      L_8:
        new File(0, p1);
        new File(..).mkdirs();
        return new File(..);
    }

    public static Object c(v5 p0, String p1, String p2, Class p3) {
        a.b(p0, p1);
        if (if-nez(a.b(..))) goto L_16;
        p0.getLogger();
        r0.f(SentryLevel.INFO, "Cache dir is not set, cannot read from scope cache", 0);
        return 0;
      L_16:
        new File(SentryLevel.INFO, 0);
        new File(..).exists();
        if (if-eqz(File.exists(..))) goto L_5a;
        new FileInputStream(new File(..));
        new InputStreamReader(new FileInputStream(..), a.a);
        new BufferedReader(new InputStreamReader(..));
        v5.getSerializer();
        d1.e(new BufferedReader(..), "Cache dir is not set, cannot read from scope cache");
        new BufferedReader(..).close();
        return d1.e(..);
        new BufferedReader(..).close();
        d1.e(..).addSuppressed(new BufferedReader(..));
      L_49:
        throw d1.e(..);
      L_4a:
        v5.getLogger();
        r0.b(SentryLevel.ERROR, new BufferedReader(..), "Error reading entity from scope cache: %s", v6);
        return 0;
      L_5a:
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "No entry stored for %s", v6);
        return 0;
    }

    public static void d(v5 p0, Object p1, String p2, String p3) {
        a.b(p0, p2);
        if (if-nez(a.b(..))) goto L_15;
        p0.getLogger();
        r0.f(SentryLevel.INFO, "Cache dir is not set, cannot store in scope cache", 0);
        return;
      L_15:
        new File(0, "Cache dir is not set, cannot store in scope cache");
        new FileOutputStream(new File(..));
        new OutputStreamWriter(new FileOutputStream(..), a.a);
        new BufferedWriter(new OutputStreamWriter(..));
        v5.getSerializer();
        d1.a(new BufferedWriter(..), SentryLevel.INFO);
        new BufferedWriter(..).close();
        new FileOutputStream(..).close();
        return;
        new BufferedWriter(..).close();
        SentryLevel.INFO.addSuppressed(new BufferedWriter(..));
      L_46:
        throw SentryLevel.INFO;
      L_47:
        new FileOutputStream(..).close();
        SentryLevel.INFO.addSuppressed(new FileOutputStream(..));
      L_4f:
        throw SentryLevel.INFO;
      L_50:
        v5.getLogger();
        r0.b(SentryLevel.ERROR, SentryLevel.INFO, "Error persisting entity: %s", v6);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.cache.AppClass_304 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.cache.AppClass_304
package io.sentry.cache;

public final class AppClass_304 /* orig: b */ {
    public final boolean accept(File p0, String p1) {
        p1.endsWith(".envelope");
        return String.endsWith(..);
    }

}


// ============================================================
// CLASS: io.sentry.cache.AppClass_305 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.cache.AppClass_305
package io.sentry.cache;

public class AppClass_305 /* orig: c */ {
    public static final Charset M;
    public final WeakHashMap A;
    public final AutoClosableReentrantLock B;
    public final AutoClosableReentrantLock L;
    public final v5 d;
    public final e e;
    public final File i;
    public final int v;
    public final CountDownLatch w;

    static <clinit>() {
        Charset.forName("UTF-8");
        M = Charset.forName(..);
        return;
    }

    public c(v5 p0, String p1, int p2) {
        new Object();
        new e(10);
        e = new Object(..);
        VarHandle.storeStoreFence();
        new e(new e(..));
        e = new e(..);
        a.P(p0, "SentryOptions is required.");
        d = p0;
        new File(p1);
        i = new File(..);
        v = p2;
        new WeakHashMap();
        A = new WeakHashMap(..);
        new ReentrantLock();
        B = new ReentrantLock(..);
        new ReentrantLock();
        L = new ReentrantLock(..);
        new CountDownLatch(1);
        w = new CountDownLatch(..);
        return;
    }

    public final void K(c p0) {
        c.b(p0);
        c.b(..).delete();
        if (if-eqz(File.delete(..))) goto L_20;
        d.getLogger();
        c.b(..).getAbsolutePath();
        r0.f(SentryLevel.DEBUG, "Discarding envelope from cache: %s", v3);
        return;
      L_20:
        v5.getLogger();
        File.getAbsolutePath();
        r0.f(SentryLevel.DEBUG, "Envelope was not cached or could not be deleted: %s", v3);
        return;
    }

    public final File[] a() {
        i.isDirectory();
        if (if-eqz(File.isDirectory(..))) goto L_21;
        i.canWrite();
        if (if-eqz(File.canWrite(..))) goto L_21;
        i.canRead();
        if (if-nez(File.canRead(..))) goto L_15;
      L_15:
        new Object();
        i.listFiles(new Object(..));
        if (if-eqz(File.listFiles(..))) goto L_36;
        return File.listFiles(..);
      L_21:
        d.getLogger();
        i.getAbsolutePath();
        r0.f(SentryLevel.ERROR, "The directory for caching files is inaccessible.: %s", v0);
      L_36:
        return 0;
    }

    public final File b(c p0) {
        B.a();
        A.containsKey(p0);
        if (if-eqz(WeakHashMap.containsKey(..))) goto L_19;
        A.get(p0);
      L_19:
        a.t();
        a.t(..).concat(".envelope");
        A.put(WeakHashMap.get(..), String.concat(..));
      L_25:
        i.getAbsolutePath();
        new File(File.getAbsolutePath(..), String.concat(..));
        AutoClosableReentrantLock.a(..).close();
        return new File(..);
      L_34:
        AutoClosableReentrantLock.a(..).close();
        File.getAbsolutePath(..).addSuppressed(String.concat(..));
      L_3c:
        throw File.getAbsolutePath(..);
    }

    public final void c(File p0, File p1) {
        L.a();
        p0.exists();
        if (if-nez(File.exists(..))) goto L_10;
        AutoClosableReentrantLock.a(..).close();
        return;
      L_10:
        p1.exists();
        if (if-eqz(File.exists(..))) goto L_3e;
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Previous session file already exists, deleting it.", v5);
        p1.delete();
        if (if-nez(File.delete(..))) goto L_3e;
        d.getLogger();
        r0.f(SentryLevel.WARNING, "Unable to delete previous session file: %s", v5);
      L_3e:
        d.getLogger();
        r0.f(SentryLevel.INFO, "Moving current session to previous session.", v5);
        p0.renameTo(p1);
        if (if-nez(File.renameTo(..))) goto L_6b;
        d.getLogger();
        r0.f(SentryLevel.WARNING, "Unable to move current session to previous session.", 0);
        d.getLogger();
        r0.d(SentryLevel.ERROR, "Error moving current session to previous session.", v5.getLogger(..));
      L_6b:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_6f:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(v5.getLogger(..));
      L_77:
        throw v5.getLogger(..);
    }

    public final c d(File p0) {
        new FileInputStream(p0);
        new BufferedInputStream(new FileInputStream(..));
        e.a();
        e.a(..).c(new BufferedInputStream(..));
        new BufferedInputStream(..).close();
        return d1.c(..);
        new BufferedInputStream(..).close();
        d1.c(..).addSuppressed(new BufferedInputStream(..));
      L_25:
        throw d1.c(..);
      L_26:
        d.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to deserialize the envelope.", d1.c(..));
        return 0;
    }

    public final f6 f(o4 p0) {
        p0.f();
        new ByteArrayInputStream(o4.f(..));
        new InputStreamReader(new ByteArrayInputStream(..), c.M);
        new BufferedReader(new InputStreamReader(..));
        e.a();
        e.a(..).e(new BufferedReader(..), f6.class);
        new BufferedReader(..).close();
        return d1.e(..);
        new BufferedReader(..).close();
        d1.e(..).addSuppressed(new BufferedReader(..));
      L_34:
        throw d1.e(..);
      L_35:
        d.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to deserialize the session.", d1.e(..));
        return 0;
    }

    public final boolean h() {
        d.getSessionFlushTimeoutMillis();
        w.await(v5.getSessionFlushTimeoutMillis(..), v2, TimeUnit.MILLISECONDS);
        return CountDownLatch.await(..);
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Timed out waiting for previous session to flush.", TimeUnit.MILLISECONDS);
        return 0;
    }

    public final void i(File p0, f6 p1) {
        new FileOutputStream(p0);
        new OutputStreamWriter(new FileOutputStream(..), c.M);
        new BufferedWriter(new OutputStreamWriter(..));
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Overwriting session to offline storage: %s", v6);
        e.a();
        e.a(..).a(new BufferedWriter(..), p1);
        new BufferedWriter(..).close();
        new FileOutputStream(..).close();
        return;
        new BufferedWriter(..).close();
        e.a(..).addSuppressed(new BufferedWriter(..));
      L_43:
        throw e.a(..);
      L_44:
        new FileOutputStream(..).close();
        e.a(..).addSuppressed(new BufferedWriter(..));
      L_4c:
        throw e.a(..);
      L_4d:
        d.getLogger();
        r0.b(SentryLevel.ERROR, e.a(..), "Error writing Session to offline storage: %s", v0);
        return;
    }

    public final Iterator iterator() {
        c.a();
        new ArrayList(v3);
      L_e:
        if (if-ge(0, v3)) goto L_6d;
        new FileInputStream(v5);
        new BufferedInputStream(new FileInputStream(..));
        e.a();
        e.a(..).c(new BufferedInputStream(..));
        new ArrayList(..).add(d1.c(..));
        new BufferedInputStream(..).close();
        new BufferedInputStream(..).close();
        d1.c(..).addSuppressed(new BufferedInputStream(..));
      L_3a:
        throw d1.c(..);
      L_3b:
        d.getLogger();
        File.getAbsolutePath();
        new StringBuilder("Error while reading cached envelope from file ");
        new StringBuilder(..).append(File.getAbsolutePath(..));
        new StringBuilder(..).toString();
        r0.d(SentryLevel.ERROR, StringBuilder.toString(..), new BufferedInputStream(..));
        d.getLogger();
        StringBuilder.toString(..).getAbsolutePath();
        r0.f(SentryLevel.DEBUG, "Envelope file '%s' disappeared while converting all cached files to envelopes.", v5);
      L_6a:
      L_6d:
        new ArrayList(..).iterator();
        return ArrayList.iterator(..);
    }

    public boolean p(c p0, f0 p1) {
        c.a();
        if (if-lt(v0, v)) goto L_236;
        d.getLogger();
        r0.f(SentryLevel.WARNING, "Cache folder if full (respecting maxSize). Rotating files", v14);
        if (if-le(v5.getLogger(..), 1)) goto L_30;
        new b1(1);
        Arrays.sort(c.a(..), new b1(..));
      L_30:
        Arrays.copyOfRange(c.a(..), v, v0);
      L_38:
        if (if-ge(0, v)) goto L_236;
        c.d("Cache folder if full (respecting maxSize). Rotating files");
        if (if-eqz(c.d(..))) goto L_52;
        i.iterator();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_5a;
      L_52:
      L_5a:
        d.getClientReportRecorder();
        e.j(DiscardReason.CACHE_OVERFLOW, c.d(..));
        i.iterator();
      L_67:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_89;
        Iterable.iterator(..).next();
        if (if-nez(Iterator.next(..))) goto L_77;
      L_77:
        w.equals(SentryItemType.Session);
      L_81:
        if (if-nez(Object.equals(..))) goto L_84;
      L_84:
        c.f(Iterator.next(..));
      L_89:
      L_8a:
        if (if-eqz(0)) goto L_52;
        B.equals(Session$State.Ok);
        if (if-nez(Object.equals(..))) goto L_99;
      L_99:
        if (if-eqz(w)) goto L_9d;
      L_9d:
      L_9e:
        if (if-nez(0)) goto L_a1;
      L_a1:
        if (if-eqz(A)) goto L_52;
        A.booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_ac;
      L_ac:
      L_ae:
        if (if-ge(0, 0)) goto L_52;
        c.d(0);
        if (if-eqz(c.d(..))) goto L_ca;
        i.iterator();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_d4;
      L_ca:
      L_d4:
        i.iterator();
      L_d8:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_18b;
        Iterable.iterator(..).next();
        if (if-nez(Iterator.next(..))) goto L_f0;
      L_f0:
        w.equals(SentryItemType.Session);
      L_fe:
        if (if-nez(Object.equals(..))) goto L_107;
      L_100:
      L_107:
        c.f(Iterable.iterator(..));
        if (if-eqz(c.f(..))) goto L_100;
        B.equals(Session$State.Ok);
        if (if-nez(Object.equals(..))) goto L_11c;
      L_11c:
        if (if-eqz(w)) goto L_120;
      L_120:
      L_121:
        if (if-nez(0)) goto L_12c;
      L_12c:
        if (if-eqz(A)) goto L_147;
        A.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_147;
        d.getLogger();
        r0.f(SentryLevel.ERROR, "Session %s has 2 times the init flag.", v5);
      L_147:
        if (if-eqz(v5)) goto L_17d;
        String.equals("Session %s has 2 times the init flag.");
        if (if-eqz(String.equals(..))) goto L_17d;
        A = Boolean.TRUE;
        0.a();
        o4.d(e.a(..), v5.getLogger(..));
        Iterable.iterator(..).remove();
      L_167:
        d.getLogger();
        r0.b(SentryLevel.ERROR, v5.getLogger(..), "Failed to create new envelope item for the session %s", v6);
      L_17d:
      L_18b:
      L_194:
        if (if-eqz(0)) goto L_204;
        new ArrayList();
        i.iterator();
      L_19f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1af;
        Iterable.iterator(..).next();
        new ArrayList(..).add(Iterator.next(..));
      L_1af:
        new ArrayList(..).add(0);
        new c(e, new ArrayList(..));
        0.lastModified();
        0.delete();
        if (if-nez(File.delete(..))) goto L_1d6;
        d.getLogger();
        0.getAbsolutePath();
        r0.f(SentryLevel.WARNING, "File can't be deleted: %s", v6);
      L_1d6:
        new FileOutputStream(0);
        0.a();
        e.a(..).d(new c(..), new FileOutputStream(..));
        0.setLastModified(File.lastModified(..), 0);
        new FileOutputStream(..).close();
        new FileOutputStream(..).close();
        e.a(..).addSuppressed(e.a(..));
      L_1f7:
        throw e.a(..);
      L_1f8:
        d.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to serialize the new envelope to the disk.", e.a(..));
      L_204:
      L_213:
        File.delete();
        if (if-nez(File.delete(..))) goto L_22a;
        d.getLogger();
        File.getAbsolutePath();
        r0.f(SentryLevel.WARNING, "File can't be deleted: %s", v5);
      L_22a:
      L_236:
        i.getAbsolutePath();
        new File(File.getAbsolutePath(..), "session.json");
        i.getAbsolutePath();
        new File(File.getAbsolutePath(..), "previous_session.json");
        a.D(p1, h.class);
        if (if-eqz(a.D(..))) goto L_26e;
        new File(..).delete();
        if (if-nez(File.delete(..))) goto L_26e;
        d.getLogger();
        r0.f(SentryLevel.WARNING, "Current envelope doesn't exist.", Arrays.copyOfRange(..));
      L_26e:
        p1.b("sentry:typeCheckHint");
        a.class.isInstance(f0.b(..));
        if (if-nez(Class.isInstance(..))) goto L_290;
        p1.b("sentry:typeCheckHint");
        f.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_28d;
      L_28d:
      L_290:
        p1.b("sentry:typeCheckHint");
        i.getAbsolutePath();
        new File(File.getAbsolutePath(..), "previous_session.json");
        new File(..).exists();
        if (if-eqz(File.exists(..))) goto L_374;
        d.getLogger();
        r0.f(SentryLevel.WARNING, "Previous session is not ended, we'd need to end it.", "File can't be deleted: %s");
        new FileInputStream(new File(..));
        new InputStreamReader(new FileInputStream(..), c.M);
        new BufferedReader(new InputStreamReader(..));
        0.a();
        e.a(..).e(new BufferedReader(..), f6.class);
        if (if-eqz(d1.e(..))) goto L_35d;
        if (if-eqz(new FileInputStream(..))) goto L_316;
        f0.b(..).b();
        if (if-eqz(a.b(..))) goto L_308;
        a.b(..).longValue();
        a.w(Long.longValue(..), "File can't be deleted: %s");
        d1.e(..).c();
        if (if-eqz(f6.c(..))) goto L_2f4;
        a.w(..).before(f6.c(..));
        if (if-eqz(Date.before(..))) goto L_309;
      L_2f4:
        d.getLogger();
        r0.f(SentryLevel.WARNING, "Abnormal exit happened before previous session start, not ending the session.", new File(..));
        new BufferedReader(..).close();
      L_308:
      L_309:
        a.e();
        f6.d(Session$State.Abnormal, 0, 1, a.e(..));
      L_316:
        if (if-eqz(0)) goto L_353;
        a.w(v, 0);
        f6.c();
        if (if-eqz(f6.c(..))) goto L_330;
        a.w(..).before(f6.c(..));
        if (if-eqz(Date.before(..))) goto L_332;
      L_330:
      L_332:
        f6.d(Session$State.Crashed, 0, 1, 0);
      L_33c:
      L_341:
        d.getLogger();
        r0.f(Session$State.Crashed, "Native crash exit happened before previous session start, not ending the session.", new File(..));
      L_34d:
        new BufferedReader(..).close();
      L_353:
      L_356:
        f6.b(0);
        c.i(new File(..), v5.getLogger(..));
      L_35d:
      L_35f:
        new BufferedReader(..).close();
        Throwable.addSuppressed(v5.getLogger(..));
      L_367:
        throw "Native crash exit happened before previous session start, not ending the session.";
      L_368:
        d.getLogger();
        r0.d(SentryLevel.ERROR, "Error processing previous session.", v5.getLogger(..));
      L_374:
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "No previous session file to end.", "Error processing previous session.");
      L_383:
        p1.b("sentry:typeCheckHint");
        i.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_481;
        c.c(new File(..), new File(..));
        i.iterator();
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_41a;
        i.iterator();
        Iterable.iterator(..).next();
        SentryItemType.Session.equals(w);
        if (if-eqz(Object.equals(..))) goto L_40a;
        Iterator.next(..).f();
        new ByteArrayInputStream(o4.f(..));
        new InputStreamReader(new ByteArrayInputStream(..), c.M);
        new BufferedReader(new InputStreamReader(..));
        0.a();
        e.a(..).e(new BufferedReader(..), f6.class);
        if (if-nez(d1.e(..))) goto L_3ec;
        d.getLogger();
        r0.f(SentryLevel.ERROR, "Item of type %s returned null by the parser.", v7);
      L_3ec:
        c.i(v5.getLogger(..), v5.getLogger(..));
      L_3ef:
        new BufferedReader(..).close();
      L_3f5:
        new BufferedReader(..).close();
        Throwable.addSuppressed(v5.getLogger(..));
      L_3fd:
        throw v5.getLogger(..);
      L_3fe:
        d.getLogger();
        r0.d(SentryLevel.ERROR, "Item failed to process.", v5.getLogger(..));
      L_40a:
        d.getLogger();
        r0.f(SentryLevel.INFO, "Current envelope has a different envelope type %s", v7);
      L_41a:
        d.getLogger();
        SentryLevel.INFO.getAbsolutePath();
        r0.f(SentryLevel.INFO, "Current envelope %s is empty", v5);
      L_42d:
        d.getCacheDirPath();
        new File(v5.getCacheDirPath(..), ".sentry-native/last_crash");
        new File(..).exists();
        if (if-nez(File.exists(..))) goto L_475;
        d.getCacheDirPath();
        new File(v5.getCacheDirPath(..), "last_crash");
        new File(..).exists();
        if (if-eqz(File.exists(..))) goto L_475;
        d.getLogger();
        r0.f(SentryLevel.INFO, "Crash marker file exists, crashedLastRun will return true.", "Item of type %s returned null by the parser.");
        new File(..).delete();
        if (if-nez(File.delete(..))) goto L_476;
        d.getLogger();
        new File(..).getAbsolutePath();
        r0.f(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", v0);
      L_475:
      L_476:
        f4.c.a();
        w.countDown();
      L_481:
      L_482:
        c.b(p0);
        c.b(..).exists();
        if (if-eqz(File.exists(..))) goto L_4a2;
        d.getLogger();
        c.b(..).getAbsolutePath();
        r0.f(SentryLevel.WARNING, "Not adding Envelope to offline storage because it already exists: %s", v1);
      L_4a2:
        d.getLogger();
        File.getAbsolutePath();
        r0.f(SentryLevel.DEBUG, "Adding Envelope to offline storage: %s", v6);
        File.exists();
        if (if-eqz(File.exists(..))) goto L_4e5;
        d.getLogger();
        File.getAbsolutePath();
        r0.f(SentryLevel.DEBUG, "Overwriting envelope to offline storage: %s", v6);
        File.delete();
        if (if-nez(File.delete(..))) goto L_4e5;
        d.getLogger();
        File.getAbsolutePath();
        r0.f(SentryLevel.ERROR, "Failed to delete: %s", v6);
      L_4e5:
        new FileOutputStream(v1);
        0.a();
        e.a(..).d(SentryLevel.WARNING, new FileOutputStream(..));
        new FileOutputStream(..).close();
        new FileOutputStream(..).close();
        e.a(..).addSuppressed(e.a(..));
      L_504:
        throw e.a(..);
      L_505:
        d.getLogger();
        File.getAbsolutePath();
        r0.b(SentryLevel.ERROR, e.a(..), "Error writing Envelope %s to offline storage", v1);
      L_519:
        f0.b("sentry:typeCheckHint");
        q6.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_561;
        d.getCacheDirPath();
        new File(v5.getCacheDirPath(..), "last_crash");
        new FileOutputStream(new File(..));
        a.v();
        a.B(a.v(..));
        a.B(..).getBytes(c.M);
        new FileOutputStream(..).write(String.getBytes(..));
        new FileOutputStream(..).flush();
        new FileOutputStream(..).close();
        new FileOutputStream(..).close();
        String.getBytes(..).addSuppressed(String.getBytes(..));
      L_555:
        throw String.getBytes(..);
      L_556:
        d.getLogger();
        r0.d(SentryLevel.ERROR, "Error writing the crash marker file to the disk", String.getBytes(..));
      L_561:
      L_562:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.cache.AppClass_306 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.cache.AppClass_306
package io.sentry.cache;

public abstract class AppClass_306 /* orig: d */ {
    public abstract void K(c p0) {
        // native or abstract
    }

    public abstract boolean p(c p0, f0 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.cache.AppClass_307 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.cache.AppClass_307
package io.sentry.cache;

public final class AppClass_307 /* orig: e */ {
    public v5 a;

    public final void a(String p0) {
        a.a(a, ".options-cache", p0);
        return;
    }

    public final void b(Object p0, String p1) {
        a.d(a, p0, ".options-cache", p1);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.cache.AppClass_308 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.cache.AppClass_308
package io.sentry.cache;

public final class AppClass_308 /* orig: f */ extends p3 {
    public static final Charset c;
    public v5 a;
    public e b;

    static <clinit>() {
        Charset.forName("UTF-8");
        c = Charset.forName(..);
        return;
    }

    public final void a(String p0) {
        a.a(a, ".scope-cache", p0);
        return;
    }

    public final Object b(v5 p0, String p1, Class p2) {
        p1.equals("breadcrumbs.json");
        if (if-eqz(String.equals(..))) goto L_4b;
        b.a();
        e.a(..).size();
        e.a(..).size();
        Math.min(e.size(..), e.size(..));
        new ArrayList(Math.min(..));
        e.a(..).iterator();
      L_27:
        if (if-ge(0, Math.min(..))) goto L_33;
        Iterable.iterator(..).next();
        new ArrayList(..).add(Iterator.next(..));
      L_33:
        Collections.unmodifiableList(new ArrayList(..));
        p2.cast(Collections.unmodifiableList(..));
        return Class.cast(..);
        p0.getLogger();
        r0.f(SentryLevel.ERROR, "Unable to read serialized breadcrumbs from QueueFile", 0);
        return 0;
      L_4b:
        a.c(SentryLevel.ERROR, ".scope-cache", 0, "Unable to read serialized breadcrumbs from QueueFile");
        return a.c(..);
    }

    public final void c(Runnable p0) {
        a.isEnableScopePersistence();
        if (if-nez(v5.isEnableScopePersistence(..))) goto L_9;
        return;
      L_9:
        Thread.currentThread();
        Thread.currentThread(..).getName();
        Thread.getName(..).contains("SentryExecutor");
        if (if-eqz(String.contains(..))) goto L_2a;
        p0.run();
        return;
        a.getLogger();
        r0.d(SentryLevel.ERROR, "Serialization task failed", this);
        return;
      L_2a:
        SentryLevel.ERROR.getExecutorService();
        new q3(17);
        e = this;
        i = v5.getLogger(..);
        VarHandle.storeStoreFence();
        b1.submit(new q3(..));
        return;
        SentryLevel.ERROR.getLogger();
        r0.d(SentryLevel.ERROR, "Serialization task could not be scheduled", this);
        return;
    }

    public final void d(Object p0, String p1) {
        a.d(a, p0, ".scope-cache", p1);
        return;
    }

    public final void e(f0 p0) {
        new q3(11);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        f.c(new q3(..));
        return;
    }

    public final void o(f p0) {
        new q3(13);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        f.c(new q3(..));
        return;
    }

    public final void p(Collection p0) {
        p0.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_15;
        new a(10);
        e = this;
        VarHandle.storeStoreFence();
        f.c(new a(..));
      L_15:
        return;
    }

    public final void q(u p0) {
        new q3(15);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        f.c(new q3(..));
        return;
    }

    public final void r(h6 p0, n3 p1) {
        new p3(26);
        e = this;
        i = p0;
        v = p1;
        VarHandle.storeStoreFence();
        f.c(new p3(..));
        return;
    }

    public final void s(c p0) {
        new q3(14);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        f.c(new q3(..));
        return;
    }

    public final void u(ConcurrentHashMap p0) {
        new q3(12);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        f.c(new q3(..));
        return;
    }

    public final void v(String p0) {
        new q3(16);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        f.c(new q3(..));
        return;
    }

}

