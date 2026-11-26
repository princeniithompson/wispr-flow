// Package bundle: io.sentry.internal.debugmeta (3 classes)

// ============================================================
// CLASS: io.sentry.internal.debugmeta.AppClass_347 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.internal.debugmeta.AppClass_347
package io.sentry.internal.debugmeta;

public abstract class AppClass_347 /* orig: a */ {
    public abstract List e() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.internal.debugmeta.AppClass_348 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.internal.debugmeta.AppClass_348
package io.sentry.internal.debugmeta;

public final class AppClass_348 /* orig: b */ {
    public static final b d;

    static <clinit>() {
        new Object();
        d = new Object(..);
        return;
    }

    public final List e() {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.internal.debugmeta.AppClass_349 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.internal.debugmeta.AppClass_349
package io.sentry.internal.debugmeta;

public final class AppClass_349 /* orig: c */ {
    public final int d;
    public Object e;
    public Object i;

    public c(int p0) {
        d = p0;
        new Object();
        return;
    }

    public c(i4 p0, List p1) {
        d = 5;
        new Object();
        a.P(p0, "SentryEnvelopeHeader is required.");
        e = p0;
        a.P(p1, "SentryEnvelope items are required.");
        i = p1;
        return;
    }

    public c(u p0, s p1, o4 p2) {
        d = 5;
        new Object();
        new i4(p0, p1, 0);
        e = new i4(..);
        new ArrayList(1);
        new ArrayList(..).add(p2);
        i = new ArrayList(..);
        return;
    }

    public c(v5 p0) {
        d = 9;
        new Object();
        i = p0;
        new d(6);
        new l(19);
        new e(new l(..));
        b = new e(..);
        VarHandle.storeStoreFence();
        e = new d(..);
        return;
    }

    public c(Serializable p0, List p1) {
        d = 10;
        new Object();
        e = p0;
        i = p1;
        return;
    }

    public c(Writer p0, int p1) {
        d = 2;
        new Object();
        new Object();
        e = 32;
        i = 0;
        if (if-nez(v3)) goto L_1d;
        Arrays.copyOf(32, 0);
        e = Arrays.copyOf(..);
      L_1d:
        i = v3;
        w = ":";
        L = 1;
        d = p0;
        VarHandle.storeStoreFence();
        e = new Object(..);
        new d(1);
        new q47(11);
        new HashSet();
        i = new HashSet(..);
        e = p1;
        VarHandle.storeStoreFence();
        b = new q47(..);
        VarHandle.storeStoreFence();
        i = new d(..);
        return;
    }

    public c(Callable p0) {
        d = 6;
        new Object();
        i = p0;
        return;
    }

    public static DataCategory l(SentryItemType p0) {
        SentryItemType.Event.equals(p0);
        if (if-eqz(Object.equals(..))) goto L_b;
        return DataCategory.Error;
      L_b:
        SentryItemType.Session.equals(DataCategory.Error);
        if (if-eqz(Object.equals(..))) goto L_16;
        return DataCategory.Session;
      L_16:
        SentryItemType.Transaction.equals(DataCategory.Session);
        if (if-eqz(Object.equals(..))) goto L_21;
        return DataCategory.Transaction;
      L_21:
        SentryItemType.UserFeedback.equals(DataCategory.Transaction);
        if (if-eqz(Object.equals(..))) goto L_2c;
        return DataCategory.UserReport;
      L_2c:
        SentryItemType.Feedback.equals(DataCategory.UserReport);
        if (if-eqz(Object.equals(..))) goto L_37;
        return DataCategory.Feedback;
      L_37:
        SentryItemType.Profile.equals(DataCategory.Feedback);
        if (if-eqz(Object.equals(..))) goto L_42;
        return DataCategory.Profile;
      L_42:
        SentryItemType.ProfileChunk.equals(DataCategory.Profile);
        if (if-eqz(Object.equals(..))) goto L_4d;
        return DataCategory.ProfileChunkUi;
      L_4d:
        SentryItemType.Attachment.equals(DataCategory.ProfileChunkUi);
        if (if-eqz(Object.equals(..))) goto L_58;
        return DataCategory.Attachment;
      L_58:
        SentryItemType.CheckIn.equals(DataCategory.Attachment);
        if (if-eqz(Object.equals(..))) goto L_63;
        return DataCategory.Monitor;
      L_63:
        SentryItemType.ReplayVideo.equals(DataCategory.Monitor);
        if (if-eqz(Object.equals(..))) goto L_6e;
        return DataCategory.Replay;
      L_6e:
        SentryItemType.Log.equals(DataCategory.Replay);
        if (if-eqz(Object.equals(..))) goto L_79;
        return DataCategory.LogItem;
      L_79:
        SentryItemType.Span.equals(DataCategory.LogItem);
        if (if-eqz(Object.equals(..))) goto L_84;
        return DataCategory.Span;
      L_84:
        SentryItemType.TraceMetric.equals(DataCategory.Span);
        if (if-eqz(Object.equals(..))) goto L_8f;
        return DataCategory.TraceMetric;
      L_8f:
        return DataCategory.Default;
    }

    public c A(boolean p0) {
        e.K();
        e.e();
        if (if-eqz(p0)) goto L_11;
      L_11:
      L_13:
        d.write("false");
        return this;
    }

    public void a(DiscardReason p0, DataCategory p1) {
        c.c(p0, p1, 1L, v1);
        return;
    }

    public void b(SentryLevel p0, Throwable p1, String p2, Object[] p3) {
        c.h(p0);
        if (if-eqz(c.h(..))) goto L_d;
        e.b(p0, p1, p2, p3);
      L_d:
        return;
    }

    public void c(DiscardReason p0, DataCategory p1, long p2) {
        p0.getReason();
        p1.getCategory();
        Long.valueOf(p2, v4);
        c.r(DiscardReason.getReason(..), DataCategory.getCategory(..), Long.valueOf(..));
        c.o();
        return;
        i.getLogger();
        r0.b(SentryLevel.ERROR, DiscardReason.getReason(..), "Unable to record lost event.", 0);
        return;
    }

    public void d(SentryLevel p0, String p1, Throwable p2) {
        c.h(p0);
        if (if-eqz(c.h(..))) goto L_d;
        e.d(p0, p1, p2);
      L_d:
        return;
    }

    public List e() {
        i.getAssets();
        Context.getAssets(..).open("sentry-debug-meta.properties");
        new BufferedInputStream(AssetManager.open(..));
        new Properties();
        new Properties(..).load(new BufferedInputStream(..));
        Collections.singletonList(new Properties(..));
        new BufferedInputStream(..).close();
        new BufferedInputStream(..).close();
        Collections.singletonList(..).addSuppressed(new BufferedInputStream(..));
      L_3d:
        throw Collections.singletonList(..);
      L_3e:
        e.b(SentryLevel.ERROR, Collections.singletonList(..), "%s file is malformed.", Throwable.addSuppressed(..));
      L_48:
        e.d(SentryLevel.ERROR, "Error getting Proguard UUIDs.", Collections.singletonList(..));
        e.f(SentryLevel.INFO, "%s file was not found.", r0.d(..));
      L_5b:
        return Collections.singletonList(..);
        new ArrayList();
        i.getResources(r0.d(..));
      L_6d:
        ClassLoader.getResources(..).hasMoreElements();
        if (if-eqz(Enumeration.hasMoreElements(..))) goto L_be;
        ClassLoader.getResources(..).nextElement();
        Enumeration.nextElement(..).openStream();
        new Properties();
        new Properties(..).load(URL.openStream(..));
        new ArrayList(..).add(new Properties(..));
        e.f(SentryLevel.INFO, "Debug Meta Data Properties loaded from %s", ArrayList.add(..));
        if (if-eqz(URL.openStream(..))) goto L_6d;
        URL.openStream(..).close();
        if (if-eqz(URL.openStream(..))) goto L_a8;
        URL.openStream(..).close();
        SentryLevel.INFO.addSuppressed(URL.openStream(..));
      L_a8:
        throw SentryLevel.INFO;
      L_a9:
        e.b(SentryLevel.ERROR, URL.openStream(..), "%s file was not found.", Throwable.addSuppressed(..));
      L_b3:
        e.b(SentryLevel.ERROR, ClassLoader.getResources(..), "Failed to load %s", r0.b(..));
      L_be:
        new ArrayList(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_d0;
        e.f(SentryLevel.INFO, "No %s file was found.", v3);
      L_d0:
      L_d1:
        return new ArrayList(..);
    }

    public void f(SentryLevel p0, String p1, Object[] p2) {
        c.h(p0);
        if (if-eqz(c.h(..))) goto L_d;
        e.f(p0, p1, p2);
      L_d:
        return;
    }

    public void g(DiscardReason p0, o4 p1) {
        Long.valueOf(1L, v1);
        if (if-nez(p1)) goto L_e;
      L_e:
        SentryItemType.ClientReport.equals(w);
        if (if-eqz(Object.equals(..))) goto L_3a;
        i.getSerializer();
        p1.e(v5.getSerializer(..));
        c.s(o4.e(..));
        i.getLogger();
        r0.f(SentryLevel.ERROR, "Unable to restore counts from previous client report.", 1L);
      L_3a:
        c.l(w);
        c.l(..).equals(DataCategory.Transaction);
        if (if-eqz(Object.equals(..))) goto L_7f;
        i.getSerializer();
        o4.i(v5.getSerializer(..));
        if (if-eqz(o4.i(..))) goto L_6f;
        SentryLevel.ERROR.getReason();
        DataCategory.Span.getCategory();
        W.size();
        Long.valueOf(ArrayList.size(..), v9);
        c.r(DiscardReason.getReason(..), DataCategory.getCategory(..), Long.valueOf(..));
        W.size();
        c.o();
      L_6f:
        SentryLevel.ERROR.getReason();
        c.l(..).getCategory();
        c.r(DiscardReason.getReason(..), DataCategory.getCategory(..), Long.valueOf(..));
        c.o();
      L_7f:
        c.l(..).equals(DataCategory.LogItem);
        if (if-eqz(Object.equals(..))) goto L_d0;
        i.getSerializer();
        DataCategory.getCategory(..).g(v5.getSerializer(..));
        if (if-eqz(o4.g(..))) goto L_c2;
        d.size();
        DiscardReason.getReason(..).getReason();
        c.l(..).getCategory();
        Long.valueOf(List.size(..), v1);
        c.r(DiscardReason.getReason(..), DataCategory.getCategory(..), Long.valueOf(..));
        DataCategory.getCategory(..).f();
        DiscardReason.getReason(..).getReason();
        DataCategory.LogByte.getCategory();
        Long.valueOf(Long.valueOf(..), v1);
        c.r(DiscardReason.getReason(..), DataCategory.getCategory(..), Long.valueOf(..));
        c.o();
      L_c2:
        i.getLogger();
        r0.f(SentryLevel.ERROR, "Unable to parse lost logs envelope item.", Long.valueOf(..));
      L_d0:
        DataCategory.getCategory(..).equals(DataCategory.TraceMetric);
        if (if-eqz(Object.equals(..))) goto L_10a;
        i.getSerializer();
        o4.h(v5.getSerializer(..));
        if (if-eqz(o4.h(..))) goto L_fc;
        d.size();
        SentryLevel.ERROR.getReason();
        DataCategory.getCategory(..).getCategory();
        Long.valueOf(v5.getSerializer(..), v1);
        c.r(DiscardReason.getReason(..), DataCategory.getCategory(..), Long.valueOf(..));
        c.o();
      L_fc:
        i.getLogger();
        r0.f(SentryLevel.ERROR, "Unable to parse lost metrics envelope item.", Long.valueOf(..));
      L_10a:
        SentryLevel.ERROR.getReason();
        DataCategory.getCategory(..).getCategory();
        c.r(DiscardReason.getReason(..), DataCategory.getCategory(..), DiscardReason.getReason(..));
        c.o();
      L_119:
        i.getLogger();
        r0.b(SentryLevel.ERROR, v5.getLogger(..), "Unable to record lost envelope item.", v1);
      L_126:
        return;
    }

    public boolean h(SentryLevel p0) {
        i.getDiagnosticLevel();
        if (if-nez(p0)) goto L_b;
      L_b:
        i.isDebug();
        if (if-eqz(v5.isDebug(..))) goto L_1d;
        p0.ordinal();
        Enum.ordinal();
        if (if-lt(Enum.ordinal(..), Enum.ordinal(..))) goto L_1d;
        return 1;
      L_1d:
        return 0;
    }

    public c i(c p0) {
        a.v();
        e.getClass();
        new ArrayList();
        b.a();
        e.a(..).entrySet();
        Map.entrySet(..).iterator();
      L_26:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5f;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).getAndSet(0L, v6);
        Long.valueOf(AtomicLong.getAndSet(..), v8);
        if (if-lez(0L)) goto L_26;
        Iterator.next(..).getKey();
        Iterator.next(..).getKey();
        new d(a, b, Long.valueOf(..));
        new ArrayList(..).add(new d(..));
      L_5f:
        new ArrayList(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_67;
      L_67:
        new b(a.v(..), new ArrayList(..));
      L_6c:
        if (if-nez(new b(..))) goto L_6f;
        return p0;
      L_6f:
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Attaching client report to envelope.", new d(..));
        new ArrayList();
        i.iterator();
      L_8a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9c;
        Iterable.iterator(..).next();
        new ArrayList(..).add(Iterator.next(..));
      L_9c:
        i.getSerializer();
        o4.b(v5.getSerializer(..), new b(..));
        new ArrayList(..).add(o4.b(..));
        new c(e, new ArrayList(..));
        return new c(..);
      L_b1:
        i.getLogger();
        r0.b(SentryLevel.ERROR, new c(..), "Unable to attach client report to envelope.", 0);
        return p0;
    }

    public void j(DiscardReason p0, c p1) {
        if (if-nez(p1)) goto L_3;
      L_3:
        i.iterator();
      L_b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1d;
        Iterable.iterator(..).next();
        c.g(p0, Iterator.next(..));
      L_1d:
        return;
      L_1e:
        i.getLogger();
        r0.b(SentryLevel.ERROR, p0, "Unable to record lost envelope.", 0);
        return;
    }

    public c k() {
        e.K();
        e.e();
        if (if-ne(i, v3)) goto L_19;
        Arrays.copyOf(e, i);
        e = Arrays.copyOf(..);
      L_19:
        i = v3;
        d.write(123);
        return this;
    }

    public c m() {
        e.g(125, 3, 5);
        return this;
    }

    public f n(f p0, f0 p1) {
        p0.getClass();
        if (if-eqz(e)) goto L_f;
        e.n(p0, p1);
      L_f:
        if (if-eqz(c.n(..))) goto L_40;
        Intrinsics.c(w, "http");
        if (if-nez(Intrinsics.c(..))) goto L_29;
        Intrinsics.c(B, "http");
        if (if-nez(Intrinsics.c(..))) goto L_29;
      L_29:
        p1.b("sentry:replayNetworkDetails");
        if (if-eqz("sentry:replayNetworkDetails")) goto L_36;
      L_36:
        if (if-eqz(f0.b(..))) goto L_40;
        b.getClass();
        b.put(c.n(..), f0.b(..));
      L_40:
        return c.n(..);
    }

    public void o() {
        i.getOnDiscard();
        return;
    }

    public byte[] p() {
        if (if-nez(e)) goto L_12;
        i.call();
        e = Callable.call(..);
      L_12:
        if (if-eqz(e)) goto L_19;
        return e;
      L_19:
        return 0;
    }

    public c q(String p0) {
        if (if-eqz(p0)) goto L_1c;
        if (if-nez(B)) goto L_18;
        if (if-eqz(i)) goto L_12;
        B = p0;
        return this;
      L_12:
        ra0.p("JsonWriter is closed.");
        return 0;
      L_18:
        l.l();
        return 0;
      L_1c:
        e.getClass();
        jl0.d("name == null");
        return 0;
    }

    public void r(String p0, String p1, Long p2) {
        new c(p0, p1);
        b.a();
        e.a(..).get(new c(..));
        if (if-eqz(Map.get(..))) goto L_22;
        p2.longValue();
        Map.get(..).addAndGet(Long.longValue(..), p1);
      L_22:
        return;
    }

    public void s(b p0) {
        if (if-nez(p0)) goto L_3;
      L_3:
        e.iterator();
      L_9:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1f;
        ArrayList.iterator(..).next();
        c.r(d, e, i);
      L_1f:
        return;
    }

    public void t(String p0) {
        e.getClass();
        if (if-eqz(p0)) goto L_17;
        p0.length();
        if (if-nez(String.length(..))) goto L_10;
      L_10:
        v = p0;
        w = ": ";
        return;
      L_17:
        v = 0;
        w = ":";
        return;
    }

    public String toString() {
        Object.toString();
        return Object.toString(..);
        new StringBuilder("NetworkBody{body=");
        new StringBuilder(..).append(e);
        new StringBuilder(..).append(", warnings=");
        db0.q(new StringBuilder(..), i, 125);
        return db0.q(..);
    }

    public c u(double p0) {
        e.K();
        if (if-nez(A)) goto L_1f;
        Double.isNaN(p0, v4);
        if (if-nez(Double.isNaN(..))) goto L_18;
        Double.isInfinite(p0, v4);
        if (if-nez(Double.isInfinite(..))) goto L_18;
      L_18:
        l.j("Numeric values must be finite, but was ", p0, v4);
        return 0;
      L_1f:
        e.e();
        Double.toString(p0, v4);
        d.append(Double.toString(..));
        return 0;
    }

    public c v(long p0) {
        e.K();
        e.e();
        Long.toString(p0, v3);
        d.write(Long.toString(..));
        return this;
    }

    public c w(r0 p0, Object p1) {
        i.l(this, p0, p1);
        return this;
    }

    public c x(Boolean p0) {
        if (if-nez(p0)) goto L_a;
        e.w();
        return this;
      L_a:
        e.K();
        e.e();
        p0.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_1b;
      L_1b:
      L_1d:
        d.write("false");
        return this;
    }

    public c y(Number p0) {
        if (if-nez(p0)) goto L_a;
        e.w();
        return this;
      L_a:
        e.K();
        p0.toString();
        if (if-nez(A)) goto L_35;
        Object.toString(..).equals("-Infinity");
        if (if-nez(String.equals(..))) goto L_2e;
        Object.toString(..).equals("Infinity");
        if (if-nez(String.equals(..))) goto L_2e;
        Object.toString(..).equals("NaN");
        if (if-nez(String.equals(..))) goto L_2e;
      L_2e:
        z92.f(p0, "Numeric values must be finite, but was ");
        return 0;
      L_35:
        e.e();
        d.append(Object.toString(..));
        return 0;
    }

    public c z(String p0) {
        if (if-nez(p0)) goto L_a;
        e.w();
        return this;
      L_a:
        e.K();
        e.e();
        e.D(p0);
        return this;
    }

}

