// Package bundle: io.sentry.logger (7 classes)

// ============================================================
// CLASS: io.sentry.logger.AppClass_358 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.logger.AppClass_358
package io.sentry.logger;

public abstract class AppClass_358 /* orig: a */ {
    public abstract void e(SentryLogLevel p0, g p1, String p2, Object[] p3) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.logger.AppClass_359 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.logger.AppClass_359
package io.sentry.logger;

public abstract class AppClass_359 /* orig: b */ {
    public abstract void a(boolean p0) {
        // native or abstract
    }

    public abstract void b(long p0) {
        // native or abstract
    }

    public abstract void d(z4 p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.logger.AppClass_360 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.logger.AppClass_360
package io.sentry.logger;

public abstract class AppClass_360 /* orig: c */ {
    public abstract b c(v5 p0, le4 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.logger.AppClass_361 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.logger.AppClass_361
package io.sentry.logger;

public final class AppClass_361 /* orig: d */ {
    public r3 d;

    public void a(f p0, String p1, String p2, Double p3) {
        d.m();
        d.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_21;
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'metrics' call is a no-op.", r3.isEnabled(..));
        return;
      L_21:
        r3.m(..).getMetrics();
        if (if-nez(a)) goto L_37;
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Sentry Metrics is disabled and this 'metrics' call is a no-op.", a);
        return;
      L_37:
        if (if-nez("Sentry Metrics is disabled and this 'metrics' call is a no-op.")) goto L_3a;
        return;
      L_3a:
        SentryLevel.WARNING.getClass();
        r3.m(..).getDateProvider();
        h4.b();
        e.F();
        e.c();
        if (if-nez(k.c(..))) goto L_52;
        a.J(e, r3.m(..));
      L_52:
        if (if-nez(k.c(..))) goto L_5a;
      L_58:
      L_5a:
        k.c(..).v();
      L_61:
        if (if-nez(k.c(..))) goto L_68;
      L_68:
        k.c(..).v();
      L_6e:
        h4.b(..).e();
        Double.valueOf(g4.e(..), d);
        new d5(b, Double.valueOf(..), "Sentry Metrics is disabled and this 'metrics' call is a no-op.", p2, p3);
        e = e;
        w = 0;
        d.c(SentryLevel.WARNING);
        L = d.c(..);
        e.getClient();
        k.getClient(..).f(new d5(..), e);
        return;
      L_99:
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error while capturing metrics event", k.getClient(..));
        return;
    }

    public HashMap b(g p0, String p1, k6 p2, Object[] p3) {
        new HashMap();
        "manual".equalsIgnoreCase(b);
        if (if-nez(String.equalsIgnoreCase(..))) goto L_1f;
        new a5(SentryAttributeType.STRING, b);
        new HashMap(..).put("sentry.origin", new a5(..));
      L_1f:
        if (if-eqz(a)) goto L_4c;
        a.values();
        ConcurrentHashMap.values(..).iterator();
      L_2d:
        Collection.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4c;
        Collection.iterator(..).next();
        if (if-nez(b)) goto L_41;
      L_41:
        new a5(SentryAttributeType.STRING, c);
        new HashMap(..).put(a, new a5(..));
      L_4c:
      L_4f:
        if (if-ge(0, Collection.iterator(..))) goto L_7d;
        if (if-eqz(new a5(..))) goto L_5a;
      L_5a:
        if (if-eqz(SentryAttributeType.BOOLEAN)) goto L_61;
      L_61:
        if (if-eqz(SentryAttributeType.INTEGER)) goto L_68;
      L_68:
      L_6a:
        xp5.j(0, "sentry.message.parameter.");
        new a5(SentryAttributeType.STRING, SentryAttributeType.STRING);
        new HashMap(..).put(xp5.j(..), new a5(..));
      L_7d:
        if (if-lez(0)) goto L_91;
        new HashMap(..).get("sentry.message.template");
        if (if-nez(HashMap.get(..))) goto L_91;
        new a5(SentryAttributeType.STRING, p1);
        new HashMap(..).put("sentry.message.template", new a5(..));
      L_91:
        d.m();
        r3.m(..).getSdkVersion();
        if (if-eqz(v5.getSdkVersion(..))) goto L_b9;
        new a5(SentryAttributeType.STRING, d);
        new HashMap(..).put("sentry.sdk.name", new a5(..));
        SentryAttributeType.STRING.apiName();
        new a5(SentryAttributeType.apiName(..), e);
        new HashMap(..).put("sentry.sdk.version", new a5(..));
      L_b9:
        d.m();
        r3.m(..).getEnvironment();
        if (if-eqz(v5.getEnvironment(..))) goto L_cf;
        new a5(SentryAttributeType.STRING, v5.getEnvironment(..));
        new HashMap(..).put("sentry.environment", new a5(..));
      L_cf:
        e.p();
        u.e.equals(k.p(..));
        if (if-nez(u.equals(..))) goto L_ec;
        k.p(..).toString();
        new a5(SentryAttributeType.STRING, u.toString(..));
        new HashMap(..).put("sentry.replay_id", new a5(..));
      L_ec:
        d.m();
        r3.m(..).getReplayController();
        g3.p();
        new a5(..).equals(g3.p(..));
        if (if-nez(u.equals(..))) goto L_11a;
        g3.p(..).toString();
        new a5(SentryAttributeType.STRING, u.toString(..));
        new HashMap(..).put("sentry.replay_id", new a5(..));
        new a5(SentryAttributeType.BOOLEAN, Boolean.TRUE);
        new HashMap(..).put("sentry._internal.replay_is_buffering", new a5(..));
      L_11a:
        d.m();
        r3.m(..).getRelease();
        if (if-eqz(v5.getRelease(..))) goto L_130;
        new a5(SentryAttributeType.STRING, v5.getRelease(..));
        new HashMap(..).put("sentry.release", new a5(..));
      L_130:
        new a5(SentryAttributeType.STRING, p2);
        new HashMap(..).put("sentry.trace.parent_span_id", new a5(..));
        if (if-nez(g.a)) goto L_175;
        d.m();
        r3.m(..).getServerName();
        if (if-eqz(v5.getServerName(..))) goto L_159;
        SentryAttributeType.STRING.apiName();
        new a5(SentryAttributeType.apiName(..), v5.getServerName(..));
        new HashMap(..).put("server.address", new a5(..));
      L_159:
        new a5(..).isAttachServerName();
        if (if-eqz(v5.isAttachServerName(..))) goto L_175;
        i0.b();
        i0.b(..).a();
        if (if-eqz(i0.a(..))) goto L_175;
        SentryAttributeType.STRING.apiName();
        new a5(SentryAttributeType.apiName(..), i0.a(..));
        new HashMap(..).put("server.address", new a5(..));
      L_175:
        e.getUser();
        if (if-nez(k.getUser(..))) goto L_194;
        d.m();
        r3.m(..).getDistinctId();
        if (if-eqz(v5.getDistinctId(..))) goto L_1c8;
        SentryAttributeType.STRING.apiName();
        new a5(SentryAttributeType.apiName(..), v5.getDistinctId(..));
        new HashMap(..).put("user.id", new a5(..));
        return new HashMap(..);
      L_194:
        if (if-eqz(e)) goto L_1a4;
        SentryAttributeType.apiName(..).apiName();
        new a5(SentryAttributeType.apiName(..), e);
        new HashMap(..).put("user.id", new a5(..));
      L_1a4:
        if (if-eqz(i)) goto L_1b6;
        SentryAttributeType.apiName(..).apiName();
        new a5(SentryAttributeType.apiName(..), i);
        new HashMap(..).put("user.name", new a5(..));
      L_1b6:
        if (if-eqz(d)) goto L_1c8;
        SentryAttributeType.apiName(..).apiName();
        new a5(SentryAttributeType.apiName(..), d);
        new HashMap(..).put("user.email", new a5(..));
      L_1c8:
        return new HashMap(..);
    }

    public HashMap c(f p0) {
        new HashMap();
        p0.getClass();
        if (if-eqz(a)) goto L_39;
        a.values();
        ConcurrentHashMap.values(..).iterator();
      L_1a:
        Collection.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_39;
        Collection.iterator(..).next();
        if (if-nez(b)) goto L_2e;
      L_2e:
        new a5(SentryAttributeType.STRING, c);
        new HashMap(..).put(a, new a5(..));
      L_39:
        d.m();
        r3.m(..).getSdkVersion();
        if (if-eqz(v5.getSdkVersion(..))) goto L_61;
        new a5(SentryAttributeType.STRING, d);
        new HashMap(..).put("sentry.sdk.name", new a5(..));
        SentryAttributeType.STRING.apiName();
        new a5(SentryAttributeType.apiName(..), e);
        new HashMap(..).put("sentry.sdk.version", new a5(..));
      L_61:
        d.m();
        r3.m(..).getEnvironment();
        if (if-eqz(v5.getEnvironment(..))) goto L_77;
        new a5(SentryAttributeType.STRING, v5.getEnvironment(..));
        new HashMap(..).put("sentry.environment", new a5(..));
      L_77:
        e.p();
        u.e.equals(k.p(..));
        if (if-nez(u.equals(..))) goto L_94;
        k.p(..).toString();
        new a5(SentryAttributeType.STRING, u.toString(..));
        new HashMap(..).put("sentry.replay_id", new a5(..));
      L_94:
        d.m();
        r3.m(..).getReplayController();
        g3.p();
        new a5(..).equals(g3.p(..));
        if (if-nez(u.equals(..))) goto L_c2;
        g3.p(..).toString();
        new a5(SentryAttributeType.STRING, u.toString(..));
        new HashMap(..).put("sentry.replay_id", new a5(..));
        new a5(SentryAttributeType.BOOLEAN, Boolean.TRUE);
        new HashMap(..).put("sentry._internal.replay_is_buffering", new a5(..));
      L_c2:
        d.m();
        r3.m(..).getRelease();
        if (if-eqz(v5.getRelease(..))) goto L_d8;
        new a5(SentryAttributeType.STRING, v5.getRelease(..));
        new HashMap(..).put("sentry.release", new a5(..));
      L_d8:
        if (if-nez(g.a)) goto L_10d;
        d.m();
        r3.m(..).getServerName();
        if (if-eqz(v5.getServerName(..))) goto L_f3;
        new a5(SentryAttributeType.STRING, v5.getServerName(..));
        new HashMap(..).put("server.address", new a5(..));
      L_f3:
        new a5(..).isAttachServerName();
        if (if-eqz(v5.isAttachServerName(..))) goto L_10d;
        i0.b();
        i0.b(..).a();
        if (if-eqz(i0.a(..))) goto L_10d;
        new a5(SentryAttributeType.STRING, i0.a(..));
        new HashMap(..).put("server.address", new a5(..));
      L_10d:
        d.m();
        r3.m(..).isSendDefaultPii();
        if (if-eqz(v5.isSendDefaultPii(..))) goto L_162;
        e.getUser();
        if (if-nez(k.getUser(..))) goto L_134;
        d.m();
        r3.m(..).getDistinctId();
        if (if-eqz(v5.getDistinctId(..))) goto L_162;
        new a5(SentryAttributeType.STRING, v5.getDistinctId(..));
        new HashMap(..).put("user.id", new a5(..));
        return new HashMap(..);
      L_134:
        if (if-eqz(e)) goto L_142;
        new a5(SentryAttributeType.STRING, e);
        new HashMap(..).put("user.id", new a5(..));
      L_142:
        if (if-eqz(i)) goto L_152;
        new a5(SentryAttributeType.STRING, i);
        new HashMap(..).put("user.name", new a5(..));
      L_152:
        if (if-eqz(d)) goto L_162;
        new a5(SentryAttributeType.STRING, d);
        new HashMap(..).put("user.email", new a5(..));
      L_162:
        return new HashMap(..);
    }

    public void d(String p0, f p1) {
        Double.valueOf(Color(0x3FF00000), v1);
        d.a(p1, p0, "counter", Double.valueOf(..));
        return;
    }

    public void e(SentryLogLevel p0, g p1, String p2, Object[] p3) {
        d.m();
        d.isEnabled();
        if (if-nez(r3.isEnabled(..))) goto L_20;
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Instance is disabled and this 'logger' call is a no-op.", p2);
        return;
      L_20:
        r3.m(..).getLogs();
        if (if-nez(a)) goto L_36;
        r3.m(..).getLogger();
        r0.f(SentryLevel.WARNING, "Sentry Log is disabled and this 'logger' call is a no-op.", p2);
        return;
      L_36:
        if (if-nez(p2)) goto L_3a;
      L_3a:
        Object.getClass();
        r3.m(..).getDateProvider();
        h4.b();
        if (if-nez(0)) goto L_4a;
      L_48:
      L_4a:
        String.format(p2, p3);
        String.format(..).m();
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error while running log through String.format", 0);
      L_60:
        e.F();
        e.c();
        if (if-nez(k.c(..))) goto L_6d;
        a.J(e, r3.m(..));
      L_6d:
        if (if-nez(k.c(..))) goto L_74;
      L_74:
        k.c(..).v();
      L_7a:
        if (if-nez(k.c(..))) goto L_81;
      L_81:
        k.c(..).v();
      L_87:
        h4.b(..).e();
        Double.valueOf(g4.e(..), v8);
        new z4(d, Double.valueOf(..), v5.getLogger(..), SentryLevel.WARNING);
        d.b("Sentry Log is disabled and this 'logger' call is a no-op.", p2, e, p3);
        A = d.b(..);
        SentryLevel.WARNING.getSeverityNumber();
        Integer.valueOf(SentryLogLevel.getSeverityNumber(..));
        w = Integer.valueOf(..);
        e.getClient();
        k.getClient(..).e(new z4(..), e);
      L_b3:
        r3.m(..).getLogger();
        r0.d(SentryLevel.ERROR, "Error while capturing log event", k.getClient(..));
      L_be:
        return;
    }

    public void f(String p0, Double p1, f p2) {
        d.a(p2, p0, "distribution", p1);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.logger.AppClass_362 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.logger.AppClass_362
package io.sentry.logger;

public class AppClass_362 /* orig: e */ {
    public final AutoClosableReentrantLock A;
    public boolean B;
    public final q L;
    public final v5 d;
    public final le4 e;
    public final ConcurrentLinkedQueue i;
    public final t4 v;
    public Future w;

    public e(v5 p0, le4 p1) {
        new Object();
        new ReentrantLock();
        A = new ReentrantLock(..);
        B = 0;
        new q();
        L = new q(..);
        d = p0;
        e = p1;
        new ConcurrentLinkedQueue();
        i = new ConcurrentLinkedQueue(..);
        new t4(p0);
        v = new t4(..);
        return;
    }

    public void a(boolean p0) {
        if (if-eqz(p0)) goto L_18;
        e.e(1, 1);
        new a(11);
        e = this;
        VarHandle.storeStoreFence();
        t4.submit(new a(..));
        return;
      L_18:
        d.getShutdownTimeoutMillis();
        t4.c(v5.getShutdownTimeoutMillis(..), v2);
      L_21:
        i.isEmpty();
        if (if-nez(ConcurrentLinkedQueue.isEmpty(..))) goto L_2d;
        e.c();
      L_2d:
        return;
    }

    public final void b(long p0) {
        e.e(1, 1);
        TimeUnit.MILLISECONDS.toNanos(p0, v5);
        a.tryAcquireSharedNanos(1, TimeUnit.toNanos(..), v5);
        return;
        d.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to flush log events", TimeUnit.toNanos(..));
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
        return;
    }

    public final void c() {
        new ArrayList(100);
      L_7:
        i.poll();
        if (if-eqz(ConcurrentLinkedQueue.poll(..))) goto L_14;
        new ArrayList(..).add(ConcurrentLinkedQueue.poll(..));
      L_14:
        i.isEmpty();
        if (if-nez(ConcurrentLinkedQueue.isEmpty(..))) goto L_20;
        new ArrayList(..).size();
        if (if-lt(ArrayList.size(..), 100)) goto L_7;
      L_20:
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_5a;
        new b5(new ArrayList(..));
        e.getClass();
        e.o(new b5(..));
        e.B(le4.o(..), 0);
        e.getLogger();
        r0.b(SentryLevel.WARNING, le4.o(..), "Capturing logs failed.", v6);
      L_4c:
        new ArrayList(..).size();
        if (if-ge(0, ArrayList.size(..))) goto L_5a;
        L.a();
      L_5a:
        return;
    }

    public final void d(z4 p0) {
        L.b();
        if (if-lt(q.b(..), 1000)) goto L_2d;
        d.getClientReportRecorder();
        e.a(DiscardReason.QUEUE_OVERFLOW, DataCategory.LogItem);
        d.getSerializer();
        d.getLogger();
        c.a(v5.getSerializer(..), v5.getLogger(..), p0);
        d.getClientReportRecorder();
        e.c(DiscardReason.QUEUE_OVERFLOW, DataCategory.LogByte, c.a(..), v3);
        return;
      L_2d:
        q.c();
        i.offer(DataCategory.LogByte);
        e.e(0, 0);
        return;
    }

    public final void e(boolean p0, boolean p1) {
        if (if-eqz(B)) goto L_7;
        if (if-nez(p0)) goto L_7;
        return;
      L_7:
        A.a();
        if (if-nez(p0)) goto L_22;
        if (if-eqz(w)) goto L_22;
        w.isDone();
        if (if-nez(Future.isDone(..))) goto L_22;
        w.isCancelled();
        if (if-eqz(Future.isCancelled(..))) goto L_51;
      L_22:
        B = 1;
        if (if-eqz(p1)) goto L_2a;
      L_2a:
      L_2c:
        new b2(7);
        e = this;
        VarHandle.storeStoreFence();
        t4.k(new b2(..), 7, v4);
        w = t4.k(..);
        B = 0;
        d.getLogger();
        r0.d(SentryLevel.WARNING, "Logs batch processor flush task rejected", t4.k(..));
      L_51:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_55:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(SentryLevel.WARNING);
      L_5d:
        throw v5.getLogger(..);
    }

}


// ============================================================
// CLASS: io.sentry.logger.AppClass_363 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.logger.AppClass_363
package io.sentry.logger;

public final class AppClass_363 /* orig: f */ {
    public static final f d;
    public static final f e;

    static <clinit>() {
        new Object();
        d = new Object(..);
        new Object();
        e = new Object(..);
        return;
    }

    public void a(boolean p0) {
        return;
    }

    public void b(long p0) {
        return;
    }

    public b c(v5 p0, le4 p1) {
        new e(p0, p1);
        return new e(..);
    }

    public void d(z4 p0) {
        return;
    }

    public void e(SentryLogLevel p0, g p1, String p2, Object[] p3) {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.logger.AppClass_364 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.logger.AppClass_364
package io.sentry.logger;

public final class AppClass_364 /* orig: g */ {
    public b4 a;
    public String b;

    public g() {
        new Object();
        b = "manual";
        return;
    }

    public static g a(b4 p0) {
        new g();
        a = p0;
        return new g(..);
    }

}

