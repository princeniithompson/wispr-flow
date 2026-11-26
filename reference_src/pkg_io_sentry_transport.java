// Package bundle: io.sentry.transport (20 classes)

// ============================================================
// CLASS: io.sentry.transport.AppClass_427 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_427
package io.sentry.transport;

public final class AppClass_427 /* orig: a */ {
    public d a;
    public r0 b;

    public final void rejectedExecution(Runnable p0, ThreadPoolExecutor p1) {
        if (if-eqz(v0)) goto L_54;
        a.D(e, d.class);
        if (if-nez(a.D(..))) goto L_19;
        a.p(d, e);
      L_19:
        e.b("sentry:typeCheckHint");
        e.b("sentry:typeCheckHint");
        j.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_33;
        if (if-eqz(f0.b(..))) goto L_33;
        f0.b(..).b(0);
      L_33:
        e.b("sentry:typeCheckHint");
        e.b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_4b;
        if (if-eqz(f0.b(..))) goto L_4b;
        f0.b(..).c(1);
      L_4b:
        b.f(SentryLevel.WARNING, "Envelope rejected", g.class);
      L_54:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_428 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_428
package io.sentry.transport;

public final class AppClass_428 /* orig: b */ {
    public c d;
    public f0 e;
    public d i;
    public r v;
    public c w;

    public static void a(b p0, a p1, j p2) {
        i.getLogger();
        p1.G();
        Boolean.valueOf(a.G(..));
        r0.f(SentryLevel.DEBUG, "Marking envelope submission result: %s", v1);
        p1.G();
        p2.b(a.G(..));
        return;
    }

    public final a b() {
        v = 0;
        i.p(d, e);
        e.b("sentry:typeCheckHint");
        e.b("sentry:typeCheckHint");
        c.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_5e;
        if (if-eqz(f0.b(..))) goto L_5e;
        f0.b(..).f(d);
        if (if-eqz(c.f(..))) goto L_51;
        d.countDown();
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Disk flush envelope fired", v12);
      L_51:
        SentryLevel.DEBUG.getLogger();
        r0.f(SentryLevel.DEBUG, "Not firing envelope flush as there's an ongoing transaction", v12);
      L_5e:
        w.isConnected();
        if (if-eqz(h.isConnected(..))) goto L_119;
        i.getClientReportRecorder();
        e.i(d);
        i.getDateProvider();
        h4.b();
        h4.b(..).e();
        Double.valueOf(g4.e(..), v15);
        Double.valueOf(..).longValue();
        a.w(Double.longValue(..), v15);
        v = a.w(..);
        A.d(e.i(..));
        e.d(..).G();
        if (if-eqz(a.G(..))) goto L_ab;
        i.K(d);
        return e.d(..);
      L_ab:
        new StringBuilder("The transport failed to send the envelope with response code ");
        e.d(..).A();
        new StringBuilder(..).append(a.A(..));
        new StringBuilder(..).toString();
        i.getLogger();
        r0.f(SentryLevel.ERROR, StringBuilder.toString(..), 0);
        e.d(..).A();
        if (if-lt(a.A(..), 400)) goto L_e2;
        i.K(d);
        e.d(..).A();
        if (if-eq(a.A(..), 429)) goto L_e2;
        i.getClientReportRecorder();
        e.j(DiscardReason.NETWORK_ERROR, e.i(..));
      L_e2:
        new IllegalStateException(StringBuilder.toString(..));
        throw new IllegalStateException(..);
      L_e8:
        e.b("sentry:typeCheckHint");
        e.b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_ff;
        if (if-nez(f0.b(..))) goto L_f9;
      L_f9:
        f0.b(..).c(1);
      L_ff:
        if (if-nez(d.p(..))) goto L_111;
        i.getLogger();
        a.I(g.class, f0.b(..), v5.getLogger(..));
        i.getClientReportRecorder();
        e.j(DiscardReason.NETWORK_ERROR, e.i(..));
      L_111:
        new IllegalStateException("Sending the event failed.", new IllegalStateException(..));
        throw new IllegalStateException(..);
      L_119:
        e.b("sentry:typeCheckHint");
        e.b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_12f;
        if (if-eqz(f0.b(..))) goto L_12f;
        f0.b(..).c(1);
        return e.i(..);
      L_12f:
        if (if-nez(d.p(..))) goto L_141;
        i.getLogger();
        a.I(g.class, f0.b(..), v5.getLogger(..));
        i.getClientReportRecorder();
        e.j(DiscardReason.NETWORK_ERROR, d);
      L_141:
        return e.i(..);
    }

    public final void run() {
        B = this;
        b.b();
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Envelope flushed", v8);
        e.b("sentry:typeCheckHint");
        e.b("sentry:typeCheckHint");
        j.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_38;
        if (if-eqz(f0.b(..))) goto L_38;
        b.a(this, b.b(..), f0.b(..));
      L_38:
        B = 0;
        return;
        i.getLogger();
        r0.b(SentryLevel.ERROR, f0.b(..), "Envelope submission failed", e);
        throw f0.b(..);
        e.b(Class.isInstance(..));
        e.b(Class.isInstance(..));
        j.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_68;
        if (if-eqz(f0.b(..))) goto L_68;
        b.a(w, b.b(..), f0.b(..));
      L_68:
        B = 0;
        throw e;
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_429 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_429
package io.sentry.transport;

public final class AppClass_429 /* orig: c */ {
    public e A;
    public b B;
    public n d;
    public d e;
    public v5 i;
    public p v;
    public h w;

    public final void a(boolean p0) {
        p.close();
        d.shutdown();
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Shutting down", v4);
        if (if-nez(p0)) goto L_79;
        i.getFlushTimeoutMillis();
        d.awaitTermination(v5.getFlushTimeoutMillis(..), SentryLevel.DEBUG, TimeUnit.MILLISECONDS);
        if (if-nez(ThreadPoolExecutor.awaitTermination(..))) goto L_79;
        i.getLogger();
        new StringBuilder("Failed to shutdown the async connection async sender  within ");
        new StringBuilder(..).append(v5.getFlushTimeoutMillis(..), SentryLevel.DEBUG);
        new StringBuilder(..).append(" ms. Trying to force it now.");
        new StringBuilder(..).toString();
        r0.f(SentryLevel.WARNING, StringBuilder.toString(..), v5.getFlushTimeoutMillis(..));
        d.shutdownNow();
        if (if-eqz(B)) goto L_79;
        d.getRejectedExecutionHandler();
        RejectedExecutionHandler.rejectedExecution(B, d);
        return;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Thread interrupted while closing the connection.", d);
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
      L_79:
        return;
    }

    public final void b(long p0) {
        TimeUnit.MILLISECONDS.toNanos(p0, v4);
        a.tryAcquireSharedNanos(1, TimeUnit.toNanos(..), v4);
        return;
        i.d(SentryLevel.ERROR, "Failed to wait till idle", TimeUnit.toNanos(..));
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
        return;
    }

    public final void close() {
        c.a(0);
        return;
    }

    public final boolean d() {
        d.getClass();
        System.currentTimeMillis();
        new Date(System.currentTimeMillis(..), v3);
        i.keySet();
        ConcurrentHashMap.keySet(..).iterator();
      L_1a:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_38;
        Set.iterator(..).next();
        i.get(Iterator.next(..));
        if (if-eqz(ConcurrentHashMap.get(..))) goto L_1a;
        new Date(..).after(ConcurrentHashMap.get(..));
        if (if-nez(Date.after(..))) goto L_1a;
      L_38:
      L_39:
        if (if-nez(e)) goto L_41;
      L_3f:
      L_41:
        h4.b();
        h4.b(..).c(e);
        if (if-gez(h4.b(..))) goto L_3f;
      L_53:
        if (if-nez(0)) goto L_58;
        if (if-nez(1)) goto L_58;
        return 1;
      L_58:
        return 0;
    }

    public final p h() {
        return v;
    }

    public final void p0(c p0, f0 p1) {
        a.D(p1, d.class);
        if (if-eqz(a.D(..))) goto L_28;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Captured Envelope is already cached", v11);
      L_28:
      L_2a:
        i.iterator();
      L_33:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_170;
        Iterable.iterator(..).next();
        w.getItemType();
        SentryItemType.getItemType(..).getClass();
        SentryItemType.getItemType(..).hashCode();
      L_51:
        SentryItemType.getItemType(..).equals("transaction");
        if (if-nez(String.equals(..))) goto L_5d;
      L_5d:
        SentryItemType.getItemType(..).equals("session");
        if (if-nez(String.equals(..))) goto L_6a;
      L_6a:
        SentryItemType.getItemType(..).equals("check_in");
        if (if-nez(String.equals(..))) goto L_77;
      L_77:
        SentryItemType.getItemType(..).equals("trace_metric");
        if (if-nez(String.equals(..))) goto L_84;
      L_84:
        SentryItemType.getItemType(..).equals("event");
        if (if-nez(String.equals(..))) goto L_91;
      L_91:
        SentryItemType.getItemType(..).equals("span");
        if (if-nez(String.equals(..))) goto L_9c;
      L_9c:
        SentryItemType.getItemType(..).equals("log");
        if (if-nez(String.equals(..))) goto L_a7;
      L_a7:
        SentryItemType.getItemType(..).equals("feedback");
        if (if-nez(String.equals(..))) goto L_b2;
      L_b2:
        SentryItemType.getItemType(..).equals("profile");
        if (if-nez(String.equals(..))) goto L_bd;
      L_bd:
        SentryItemType.getItemType(..).equals("profile_chunk");
        if (if-nez(String.equals(..))) goto L_c8;
      L_c8:
        SentryItemType.getItemType(..).equals("replay_video");
        if (if-nez(String.equals(..))) goto L_d4;
      L_d4:
        SentryItemType.getItemType(..).equals("attachment");
        if (if-nez(String.equals(..))) goto L_e0;
      L_e0:
      L_e1:
        Collections.singletonList(DataCategory.Unknown);
        Collections.singletonList(DataCategory.Transaction);
        Collections.singletonList(DataCategory.Session);
        Collections.singletonList(DataCategory.Monitor);
        Collections.singletonList(DataCategory.TraceMetric);
        Collections.singletonList(DataCategory.Error);
        Collections.singletonList(DataCategory.Span);
        Collections.singletonList(DataCategory.LogItem);
        Collections.singletonList(DataCategory.Feedback);
        Collections.singletonList(DataCategory.Profile);
        Arrays.asList(v7);
        Collections.singletonList(DataCategory.Replay);
        Collections.singletonList(DataCategory.Attachment);
      L_144:
        Collections.singletonList(..).iterator();
      L_148:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_33;
        List.iterator(..).next();
        p.g(Iterator.next(..));
        if (if-eqz(p.g(..))) goto L_148;
        if (if-nez(0)) goto L_162;
        new ArrayList();
      L_162:
        new ArrayList(..).add(Iterator.next(..));
        e.getClientReportRecorder();
        e.g(DiscardReason.RATELIMIT_BACKOFF, Iterator.next(..));
      L_170:
        if (if-eqz(new ArrayList(..))) goto L_21d;
        e.getLogger();
        new ArrayList(..).size();
        Integer.valueOf(List.size(..));
        r0.f(SentryLevel.WARNING, "%d envelope items will be dropped due rate limiting.", v13);
        new ArrayList();
        i.iterator();
      L_194:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1aa;
        Iterable.iterator(..).next();
        new ArrayList(..).contains(Iterator.next(..));
        if (if-nez(List.contains(..))) goto L_194;
        new ArrayList(..).add(Iterator.next(..));
      L_1aa:
        new ArrayList(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_213;
        e.getLogger();
        r0.f(SentryLevel.WARNING, "Envelope discarded due all items rate limited.", List.contains(..));
        p1.b("sentry:typeCheckHint");
        p1.b("sentry:typeCheckHint");
        j.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_1d4;
        if (if-eqz(f0.b(..))) goto L_1d4;
        f0.b(..).b(0);
      L_1d4:
        p1.b("sentry:typeCheckHint");
        p1.b("sentry:typeCheckHint");
        g.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_1eb;
        if (if-eqz(f0.b(..))) goto L_1eb;
        f0.b(..).c(0);
      L_1eb:
        p1.b("sentry:typeCheckHint");
        p1.b("sentry:typeCheckHint");
        c.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_211;
        if (if-eqz(f0.b(..))) goto L_211;
        d.countDown();
        e.getLogger();
        r0.f(SentryLevel.DEBUG, "Disk flush envelope fired due to rate limit", c.class);
      L_211:
      L_213:
        new c(e, SentryLevel.DEBUG);
      L_21d:
      L_21e:
        if (if-nez(p0)) goto L_226;
        if (if-eqz(0)) goto L_29c;
        e.K(p0);
        return;
      L_226:
        p1.b("sentry:typeCheckHint");
        q6.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_23a;
        i.getClientReportRecorder();
        e.i(p0);
      L_23a:
        new Object();
        w = this;
        new Object();
        a = -1;
        VarHandle.storeStoreFence();
        v = new Object(..);
        a.P(e.i(..), "Envelope is required.");
        d = e.i(..);
        e = p1;
        i = e;
        VarHandle.storeStoreFence();
        d.submit(new Object(..));
        if (if-eqz(n.submit(..))) goto L_274;
        n.submit(..).isCancelled();
        if (if-eqz(Future.isCancelled(..))) goto L_274;
        i.getClientReportRecorder();
        e.j(DiscardReason.QUEUE_OVERFLOW, e.i(..));
        return;
      L_274:
        p1.b("sentry:typeCheckHint");
        p1.b("sentry:typeCheckHint");
        u.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_29c;
        if (if-eqz(f0.b(..))) goto L_29c;
        B.add(A);
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Envelope enqueued", new Object(..));
      L_29c:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_430 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_430
package io.sentry.transport;

public final class AppClass_430 /* orig: d */ {
    public static final d d;

    static <clinit>() {
        new Object();
        d = new Object(..);
        return;
    }

    public final long getCurrentTimeMillis() {
        System.currentTimeMillis();
        return System.currentTimeMillis(..);
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_431 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_431
package io.sentry.transport;

public final class AppClass_431 /* orig: e */ {
    public static final Charset e;
    public Proxy a;
    public c b;
    public v5 c;
    public p d;

    static <clinit>() {
        Charset.forName("UTF-8");
        e = Charset.forName(..);
        return;
    }

    public static void a(HttpURLConnection p0) {
        p0.getInputStream();
        URLConnection.getInputStream(..).close();
        p0.disconnect();
        return;
        p0.disconnect();
        throw URLConnection.getInputStream(..);
        p0.disconnect();
        return;
    }

    public static String b(HttpURLConnection p0) {
        p0.getErrorStream();
        new InputStreamReader(HttpURLConnection.getErrorStream(..), e.e);
        new BufferedReader(new InputStreamReader(..));
        new StringBuilder();
      L_16:
        new BufferedReader(..).readLine();
        if (if-eqz(BufferedReader.readLine(..))) goto L_2b;
        if (if-nez(1)) goto L_26;
        new StringBuilder(..).append("\n");
      L_26:
        new StringBuilder(..).append(BufferedReader.readLine(..));
      L_2b:
        new StringBuilder(..).toString();
        new BufferedReader(..).close();
        if (if-eqz(HttpURLConnection.getErrorStream(..))) goto L_37;
        HttpURLConnection.getErrorStream(..).close();
      L_37:
        return StringBuilder.toString(..);
      L_3a:
        new BufferedReader(..).close();
        StringBuilder.toString(..).addSuppressed(new BufferedReader(..));
      L_42:
        throw StringBuilder.toString(..);
      L_43:
        if (if-eqz(HttpURLConnection.getErrorStream(..))) goto L_4d;
        HttpURLConnection.getErrorStream(..).close();
        new BufferedReader(..).addSuppressed(HttpURLConnection.getErrorStream(..));
      L_4d:
        throw new BufferedReader(..);
        return "Failed to obtain error message while analyzing send failure.";
    }

    public final a c(HttpURLConnection p0) {
        p0.getResponseCode();
        e.e(p0, HttpURLConnection.getResponseCode(..));
        if (if-ne(HttpURLConnection.getResponseCode(..), 200)) goto L_25;
        c.getLogger();
        r0.f(SentryLevel.DEBUG, "Envelope sent successfully.", v4);
        e.a(p0);
        return s.a;
      L_25:
        c.getLogger();
        Integer.valueOf(SentryLevel.DEBUG);
        r0.f(SentryLevel.ERROR, "Request failed, API returned %s", v5);
        c.isDebug();
        if (if-eqz(v5.isDebug(..))) goto L_4f;
        e.b(p0);
        c.getLogger();
        r0.f(SentryLevel.ERROR, "%s", v6);
      L_4f:
        new Object();
        a = SentryLevel.DEBUG;
        VarHandle.storeStoreFence();
        e.a(p0);
        return new Object(..);
      L_5d:
        c.getLogger();
        r0.b(SentryLevel.ERROR, new Object(..), "Error reading and logging the response stream", 0);
        e.a(p0);
        new Object();
        a = -1;
        VarHandle.storeStoreFence();
        return new Object(..);
      L_79:
        e.a(-1);
        throw new Object(..);
    }

    public final a d(c p0) {
        c.getSocketTagger();
        e1.e();
        if (if-nez(a)) goto L_18;
        e.openConnection();
      L_18:
        e.openConnection(URL.openConnection(..));
      L_1c:
        i.entrySet();
        HashMap.entrySet(..).iterator();
      L_2a:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_46;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        URL.openConnection(..).setRequestProperty(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_46:
        URL.openConnection(..).setRequestMethod("POST");
        URL.openConnection(..).setDoOutput(1);
        URL.openConnection(..).setRequestProperty("Content-Encoding", "gzip");
        URL.openConnection(..).setRequestProperty("Content-Type", "application/x-sentry-envelope");
        URL.openConnection(..).setRequestProperty("Accept", "application/json");
        URL.openConnection(..).setRequestProperty("Connection", "close");
        c.getConnectionTimeoutMillis();
        URL.openConnection(..).setConnectTimeout(v5.getConnectionTimeoutMillis(..));
        c.getReadTimeoutMillis();
        URL.openConnection(..).setReadTimeout(v5.getReadTimeoutMillis(..));
        c.getSslSocketFactory();
        if (if-eqz("close")) goto L_89;
        if (if-eqz(v5.getSslSocketFactory(..))) goto L_89;
        URL.openConnection(..).setSSLSocketFactory(v5.getSslSocketFactory(..));
      L_89:
        URL.openConnection(..).connect();
        URL.openConnection(..).getOutputStream();
        new GZIPOutputStream(URLConnection.getOutputStream(..));
        c.getSerializer();
        d1.d(p0, new GZIPOutputStream(..));
        new GZIPOutputStream(..).close();
        if (if-eqz(URLConnection.getOutputStream(..))) goto L_a7;
        URLConnection.getOutputStream(..).close();
      L_a7:
        e.c(URL.openConnection(..));
        c.getSocketTagger();
        e1.a();
        return e.c(..);
        new GZIPOutputStream(..).close();
        Throwable.addSuppressed(new GZIPOutputStream(..));
      L_be:
        throw v5.getSocketTagger(..);
      L_bf:
        if (if-eqz(URLConnection.getOutputStream(..))) goto L_c9;
        URLConnection.getOutputStream(..).close();
        Throwable.addSuppressed(URLConnection.getOutputStream(..));
      L_c9:
        throw v5.getSocketTagger(..);
      L_ca:
        c.getLogger();
        r0.b(SentryLevel.ERROR, v5.getSocketTagger(..), "An exception occurred while submitting the envelope to the Sentry server.", 0);
        e.c(..).c(URL.openConnection(..));
        c.getSocketTagger();
        e1.a();
        throw v5.getSocketTagger(..);
    }

    public final void e(HttpURLConnection p0, int p1) {
        p0.getHeaderField("Retry-After");
        p0.getHeaderField("X-Sentry-Rate-Limits");
        if (if-eqz(URLConnection.getHeaderField(..))) goto L_ee;
        URLConnection.getHeaderField(..).split(",", -1);
      L_27:
        if (if-ge(0, v10)) goto L_115;
        URLConnection.getHeaderField(..).replace(" ", "");
        String.replace(..).split(":", -1);
        if (if-lez(":")) goto L_e4;
        if (if-eqz(":")) goto L_47;
        Double.parseDouble(":");
      L_47:
      L_4a:
        if (if-le(v15, 1)) goto L_e6;
        d.getClass();
        System.currentTimeMillis();
        new Date(60000L, "");
        if (if-eqz(String.split(..))) goto L_de;
        String.split(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_de;
        String.split(..).split(";", -1);
      L_6f:
        if (if-ge(0, 60000L)) goto L_e6;
        if (if-eqz(System.currentTimeMillis(..))) goto L_a1;
        System.currentTimeMillis(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_80;
      L_80:
        j.b.split(System.currentTimeMillis(..), -1);
        new StringBuilder();
      L_8d:
        if (if-ge(0, v8)) goto L_9c;
        j.b(v17);
        new StringBuilder(..).append(j.b(..));
      L_9c:
        new StringBuilder(..).toString();
      L_a1:
      L_a2:
        if (if-eqz(System.currentTimeMillis(..))) goto L_ab;
        DataCategory.valueOf(System.currentTimeMillis(..));
      L_ab:
        e.getLogger();
        r0.f(SentryLevel.ERROR, "Couldn't capitalize: %s", v9);
      L_ba:
      L_bd:
        e.getLogger();
        r0.b(SentryLevel.INFO, DataCategory.valueOf(..), "Unknown category: %s", v11);
      L_cd:
        DataCategory.Unknown.equals(DataCategory.valueOf(..));
        if (if-eqz(Object.equals(..))) goto L_d6;
      L_d6:
        d.e(DataCategory.valueOf(..), new Date(..));
      L_d9:
      L_de:
        d.e(DataCategory.All, new Date(..));
      L_e4:
      L_e6:
      L_ee:
        if (if-ne(p1, 429)) goto L_115;
        if (if-eqz(String.split(..))) goto L_100;
        Double.parseDouble(String.split(..));
      L_100:
      L_103:
        d.getClass();
        System.currentTimeMillis();
        new Date(System.currentTimeMillis(..), d);
        d.e(DataCategory.All, new Date(..));
      L_115:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_432 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_432
package io.sentry.transport;

public abstract class AppClass_432 /* orig: f */ {
    public abstract long getCurrentTimeMillis() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_433 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_433
package io.sentry.transport;

public abstract class AppClass_433 /* orig: g */ {
    public abstract void a(boolean p0) {
        // native or abstract
    }

    public abstract void b(long p0) {
        // native or abstract
    }

    public boolean d() {
        return 1;
    }

    public abstract p h() {
        // native or abstract
    }

    public abstract void p0(c p0, f0 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_434 (orig: h)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_434
package io.sentry.transport;

public abstract class AppClass_434 /* orig: h */ {
    public abstract boolean isConnected() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_435 (orig: i)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_435
package io.sentry.transport;

public final class AppClass_435 /* orig: i */ {
    public static final i d;

    static <clinit>() {
        new Object();
        d = new Object(..);
        return;
    }

    public final void K(c p0) {
        return;
    }

    public final Iterator iterator() {
        Collections.emptyIterator();
        return Collections.emptyIterator(..);
    }

    public final boolean p(c p0, f0 p1) {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_436 (orig: j)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_436
package io.sentry.transport;

public final class AppClass_436 /* orig: j */ {
    public static final j d;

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

    public final void close() {
        return;
    }

    public final p h() {
        return 0;
    }

    public final void p0(c p0, f0 p1) {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_437 (orig: k)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_437
package io.sentry.transport;

public final class AppClass_437 /* orig: k */ {
    public static final k a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final boolean isConnected() {
        return 1;
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_438 (orig: l)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_438
package io.sentry.transport;

public final class AppClass_438 /* orig: l */ extends Authenticator {
    public String a;
    public String b;

    public final PasswordAuthentication getPasswordAuthentication() {
        Authenticator.getRequestorType();
        if (if-ne(Authenticator.getRequestorType(..), Authenticator$RequestorType.PROXY)) goto L_16;
        b.toCharArray();
        new PasswordAuthentication(a, String.toCharArray(..));
        return new PasswordAuthentication(..);
      L_16:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_439 (orig: m)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_439
package io.sentry.transport;

public final class AppClass_439 /* orig: m */ {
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
// CLASS: io.sentry.transport.AppWorker_440 (orig: n)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppWorker_440
package io.sentry.transport;

public final class AppWorker_440 /* orig: n */ extends ThreadPoolExecutor {
    public int d;
    public g4 e;
    public r0 i;
    public h4 v;
    public q w;

    public final void afterExecute(Runnable p0, Throwable p1) {
        ThreadPoolExecutor.afterExecute(p0, p1);
        w.a();
        return;
        w.a();
        throw this;
    }

    public final void close() {
        ForkJoinPool.commonPool();
        if (if-ne(this, ForkJoinPool.commonPool(..))) goto L_7;
      L_7:
        ThreadPoolExecutor.isTerminated();
        if (if-nez(ThreadPoolExecutor.isTerminated(..))) goto L_2c;
        ThreadPoolExecutor.shutdown();
      L_11:
        if (if-nez(ThreadPoolExecutor.isTerminated(..))) goto L_23;
        ThreadPoolExecutor.awaitTermination(1L, v4, TimeUnit.DAYS);
        if (if-nez(0)) goto L_11;
        ThreadPoolExecutor.shutdownNow();
      L_23:
        if (if-eqz(1)) goto L_2c;
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
      L_2c:
        return;
    }

    public final Future submit(Runnable p0) {
        ReusableCountLatch$Sync.a(a);
        if (if-ge(ReusableCountLatch$Sync.a(..), d)) goto L_2f;
        w.c();
        AbstractExecutorService.submit(p0);
        return AbstractExecutorService.submit(..);
        w.a();
        h4.b();
        e = h4.b(..);
        i.d(SentryLevel.WARNING, "Submit rejected by thread pool executor", p0);
        new Object();
        return new Object(..);
      L_2f:
        h4.b();
        e = h4.b(..);
        i.f(SentryLevel.WARNING, "Submit cancelled", 0);
        new Object();
        return new Object(..);
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_441 (orig: o)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_441
package io.sentry.transport;

public abstract class AppClass_441 /* orig: o */ {
    public abstract void D(p p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_442 (orig: p)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_442
package io.sentry.transport;

public final class AppClass_442 /* orig: p */ {
    public AutoClosableReentrantLock A;
    public d d;
    public v5 e;
    public ConcurrentHashMap i;
    public CopyOnWriteArrayList v;
    public Timer w;

    public final void close() {
        A.a();
        if (if-eqz(w)) goto L_13;
        w.cancel();
        w = 0;
      L_13:
        AutoClosableReentrantLock.a(..).close();
        CopyOnWriteArrayList.clear();
        return;
      L_1c:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_24:
        throw v;
    }

    public final void e(DataCategory p0, Date p1) {
        i.get(p0);
        if (if-eqz(ConcurrentHashMap.get(..))) goto L_12;
        p1.after(ConcurrentHashMap.get(..));
        if (if-eqz(Date.after(..))) goto L_11;
      L_11:
        return;
      L_12:
        i.put(p0, p1);
        CopyOnWriteArrayList.iterator();
      L_1b:
        CopyOnWriteArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2b;
        CopyOnWriteArrayList.iterator(..).next();
        Iterator.next(..).D(this);
      L_2b:
        A.a();
        if (if-nez(w)) goto L_40;
        new Timer(1);
        w = new Timer(..);
      L_40:
        new jq4(this, 4);
        w.schedule(new jq4(..), p1);
        AutoClosableReentrantLock.a(..).close();
        return;
      L_4f:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_57:
        throw this;
    }

    public final boolean g(DataCategory p0) {
        d.getClass();
        System.currentTimeMillis();
        new Date(System.currentTimeMillis(..), v2);
        i.get(DataCategory.All);
        if (if-eqz(ConcurrentHashMap.get(..))) goto L_22;
        new Date(..).after(ConcurrentHashMap.get(..));
        if (if-nez(Date.after(..))) goto L_22;
        return 1;
      L_22:
        DataCategory.Unknown.equals(p0);
        if (if-eqz(Object.equals(..))) goto L_2b;
      L_2b:
        i.get(p0);
        if (if-eqz(ConcurrentHashMap.get(..))) goto L_39;
        new Date(..).after(ConcurrentHashMap.get(..));
        return Date.after(..);
      L_39:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_443 (orig: q)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_443
package io.sentry.transport;

public final class AppClass_443 /* orig: q */ {
    public final ReusableCountLatch$Sync a;

    public q() {
        new Object();
        new ReusableCountLatch$Sync();
        a = new ReusableCountLatch$Sync(..);
        return;
    }

    public final void a() {
        a.releaseShared(1);
        return;
    }

    public final int b() {
        ReusableCountLatch$Sync.a(a);
        return ReusableCountLatch$Sync.a(..);
    }

    public final void c() {
        ReusableCountLatch$Sync.b(a);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_444 (orig: r)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_444
package io.sentry.transport;

public final class AppClass_444 /* orig: r */ extends a {
    public int a;

    public final int A() {
        return a;
    }

    public final boolean G() {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.transport.AppClass_445 (orig: s)
// ============================================================
// Original DEX symbol: io.sentry.transport.AppClass_445
package io.sentry.transport;

public final class AppClass_445 /* orig: s */ extends a {
    public static final s a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final int A() {
        return -1;
    }

    public final boolean G() {
        return 1;
    }

}


// ============================================================
// CLASS: io.sentry.transport.ReusableCountLatch$Sync
// ============================================================
package io.sentry.transport;

final class ReusableCountLatch$Sync extends AbstractQueuedSynchronizer {
    public static final int d = 0;
    private static final long serialVersionUID = 5970133580157457018L;

    public ReusableCountLatch$Sync() {
        new AbstractQueuedSynchronizer();
        new AbstractQueuedSynchronizer(..).setState(0);
        return;
    }

    public static int a(ReusableCountLatch$Sync p0) {
        p0.getState();
        return AbstractQueuedSynchronizer.getState(..);
    }

    public static void b(ReusableCountLatch$Sync p0) {
      L_0:
        p0.getState();
        p0.compareAndSetState(AbstractQueuedSynchronizer.getState(..), v1);
        if (if-eqz(AbstractQueuedSynchronizer.compareAndSetState(..))) goto L_0;
        return;
    }

    public final int tryAcquireShared(int p0) {
        AbstractQueuedSynchronizer.getState();
        if (if-nez(AbstractQueuedSynchronizer.getState(..))) goto L_8;
        return 1;
      L_8:
        return -1;
    }

    public final boolean tryReleaseShared(int p0) {
      L_0:
        AbstractQueuedSynchronizer.getState();
        if (if-nez(AbstractQueuedSynchronizer.getState(..))) goto L_8;
        return 0;
      L_8:
        AbstractQueuedSynchronizer.compareAndSetState(AbstractQueuedSynchronizer.getState(..), v1);
        if (if-eqz(AbstractQueuedSynchronizer.compareAndSetState(..))) goto L_0;
        if (if-nez(v1)) goto L_14;
        return 1;
      L_14:
        return 0;
    }

}

