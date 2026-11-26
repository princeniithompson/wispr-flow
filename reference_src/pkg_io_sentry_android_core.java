// Package bundle: io.sentry.android.core (81 classes)

// ============================================================
// CLASS: io.sentry.android.core.ActivityBreadcrumbsIntegration
// ============================================================
package io.sentry.android.core;

public final class ActivityBreadcrumbsIntegration {
    public Application d;
    public s3 e;
    public boolean i;
    public AutoClosableReentrantLock v;

    public final void K(v5 p0) {
        if (if-eqz(v0)) goto L_8;
      L_8:
      L_9:
        a.P(0, "SentryAndroidOptions is required");
        e = s3.a;
        0.isEnableActivityLifecycleBreadcrumbs();
        i = SentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs(..);
        p0.getLogger();
        Boolean.valueOf(i);
        r0.f(SentryLevel.DEBUG, "ActivityBreadcrumbsIntegration enabled: %s", v2);
        if (if-eqz(i)) goto L_47;
        d.registerActivityLifecycleCallbacks(this);
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "ActivityBreadcrumbIntegration installed.", 0);
        a.a("ActivityBreadcrumbs");
      L_47:
        return;
    }

    public final void close() {
        if (if-eqz(i)) goto L_1f;
        d.unregisterActivityLifecycleCallbacks(this);
        if (if-eqz(e)) goto L_1f;
        e.m();
        s3.m(..).getLogger();
        r0.f(SentryLevel.DEBUG, "ActivityBreadcrumbsIntegration removed.", 0);
      L_1f:
        return;
    }

    public final void e(Activity p0, String p1) {
        if (if-nez(e)) goto L_5;
        return;
      L_5:
        new f();
        w = "navigation";
        new f(..).d(p1, "state");
        p0.getClass();
        Object.getClass(..).getSimpleName();
        new f(..).d(Class.getSimpleName(..), "screen");
        B = "ui.lifecycle";
        M = SentryLevel.INFO;
        new f0();
        new f0(..).d(p0, "android:activity");
        e.j(new f(..), new f0(..));
        return;
    }

    public final void onActivityCreated(Activity p0, Bundle p1) {
        AutoClosableReentrantLock.a();
        ActivityBreadcrumbsIntegration.e(p0, "created");
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(p0);
      L_18:
        throw this;
    }

    public final void onActivityDestroyed(Activity p0) {
        AutoClosableReentrantLock.a();
        ActivityBreadcrumbsIntegration.e(p0, "destroyed");
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(p0);
      L_18:
        throw this;
    }

    public final void onActivityPaused(Activity p0) {
        AutoClosableReentrantLock.a();
        ActivityBreadcrumbsIntegration.e(p0, "paused");
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(p0);
      L_18:
        throw this;
    }

    public final void onActivityResumed(Activity p0) {
        AutoClosableReentrantLock.a();
        ActivityBreadcrumbsIntegration.e(p0, "resumed");
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(p0);
      L_18:
        throw this;
    }

    public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        AutoClosableReentrantLock.a();
        ActivityBreadcrumbsIntegration.e(p0, "saveInstanceState");
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(p0);
      L_18:
        throw this;
    }

    public final void onActivityStarted(Activity p0) {
        AutoClosableReentrantLock.a();
        ActivityBreadcrumbsIntegration.e(p0, "started");
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(p0);
      L_18:
        throw this;
    }

    public final void onActivityStopped(Activity p0) {
        AutoClosableReentrantLock.a();
        ActivityBreadcrumbsIntegration.e(p0, "stopped");
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(p0);
      L_18:
        throw this;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.ActivityLifecycleIntegration
// ============================================================
package io.sentry.android.core;

public final class ActivityLifecycleIntegration {
    public boolean A;
    public boolean B;
    public boolean L;
    public e0 M;
    public f1 N;
    public WeakHashMap O;
    public WeakHashMap P;
    public WeakHashMap Q;
    public g4 R;
    public Future S;
    public WeakHashMap T;
    public c U;
    public AutoClosableReentrantLock V;
    public AutoClosableReentrantLock W;
    public Application d;
    public h0 e;
    public s3 i;
    public SentryAndroidOptions v;
    public boolean w;

    public static void g(f1 p0, f1 p1) {
        if (if-eqz(p0)) goto L_42;
        p0.c();
        if (if-eqz(f1.c(..))) goto L_9;
      L_9:
        p0.getDescription();
        if (if-eqz(f1.getDescription(..))) goto L_18;
        f1.getDescription(..).endsWith(" - Deadline Exceeded");
        if (if-eqz(String.endsWith(..))) goto L_18;
      L_18:
        new StringBuilder();
        p0.getDescription();
        new StringBuilder(..).append(f1.getDescription(..));
        new StringBuilder(..).append(" - Deadline Exceeded");
        new StringBuilder(..).toString();
      L_2b:
        p0.f(StringBuilder.toString(..));
        if (if-eqz(p1)) goto L_35;
        p1.w();
      L_35:
      L_36:
        if (if-eqz(0)) goto L_39;
      L_39:
        p0.z();
      L_3d:
        ActivityLifecycleIntegration.p(p0, f1.z(..), SpanStatus.DEADLINE_EXCEEDED);
      L_42:
        return;
    }

    public static void p(f1 p0, g4 p1, SpanStatus p2) {
        if (if-eqz(p0)) goto L_1b;
        p0.c();
        if (if-nez(f1.c(..))) goto L_1b;
        if (if-eqz(p2)) goto L_b;
      L_b:
        p0.getStatus();
        if (if-eqz(f1.getStatus(..))) goto L_16;
        p0.getStatus();
      L_16:
      L_18:
        p0.x(SpanStatus.OK, p1);
      L_1b:
        return;
    }

    public final void A(f1 p0, f1 p1) {
        d.b();
        i.c();
        if (if-eqz(e.c(..))) goto L_1c;
        if (if-nez(e.c(..))) goto L_1c;
        SystemClock.uptimeMillis();
        v = SystemClock.uptimeMillis(..);
      L_1c:
        e.c();
        if (if-eqz(e.c(..))) goto L_2e;
        if (if-nez(v)) goto L_2e;
        SystemClock.uptimeMillis();
        v = SystemClock.uptimeMillis(..);
      L_2e:
        ActivityLifecycleIntegration.e();
        W.a();
        if (if-eqz(v)) goto L_63;
        if (if-eqz(p1)) goto L_63;
        v5.getDateProvider();
        h4.b();
        p1.z();
        h4.b(..).c(f1.z(..));
        Long.valueOf(g4.c(..), e.c(..));
        p1.j("time_to_initial_display", Long.valueOf(..), MeasurementUnit$Duration.MILLISECOND);
        ActivityLifecycleIntegration.p(p1, h4.b(..), 0);
      L_63:
        if (if-eqz(p1)) goto L_6e;
        p1.c();
        if (if-nez(f1.c(..))) goto L_6e;
        p1.e();
      L_6e:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_72:
        AutoClosableReentrantLock.a(..).close();
        f1.c(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_7a:
        throw f1.c(..);
    }

    public final void D(Activity p0) {
        new WeakReference(p0);
        if (if-eqz(i)) goto L_1d7;
        T.containsKey(p0);
        if (if-nez(WeakHashMap.containsKey(..))) goto L_1d7;
        if (if-nez(w)) goto L_37;
        T.put(p0, t2.a);
        SentryAndroidOptions.isEnableAutoTraceIdGeneration();
        if (if-eqz(SentryAndroidOptions.isEnableAutoTraceIdGeneration(..))) goto L_1d7;
        new l(24);
        i.r(new l(..));
        return;
      L_37:
        T.entrySet();
        WeakHashMap.entrySet(..).iterator();
      L_3f:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_69;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        Iterator.next(..).getKey();
        O.get(Map$Entry.getKey(..));
        Iterator.next(..).getKey();
        i.get(Map$Entry.getKey(..));
        new l(..).w(Map$Entry.getValue(..), WeakHashMap.get(..), WeakHashMap.get(..));
      L_69:
        24.getClass();
        Object.getClass(..).getSimpleName();
        d.b();
        d.b(..).a(v);
        j0.h();
        if (if-eqz(j0.h(..))) goto L_b0;
        d.a(..).c();
        if (if-eqz(e.c(..))) goto L_b0;
        d.a(..).c();
        if (if-eqz(e.c(..))) goto L_9c;
        new c5(e, v13);
      L_9c:
      L_9d:
        d.b();
        if (if-ne(d, AppStartMetrics$AppStartType.COLD)) goto L_a9;
      L_a9:
      L_aa:
        Boolean.valueOf(0);
      L_b0:
      L_b2:
        new p6();
        v5.getDeadlineTimeout();
        if (if-gtz(1000000L)) goto L_c5;
      L_c5:
        Long.valueOf(0, v13);
      L_c9:
        i = Long.valueOf(..);
        SentryAndroidOptions.isEnableActivityLifecycleTracingAutoFinish();
        if (if-eqz(SentryAndroidOptions.isEnableActivityLifecycleTracingAutoFinish(..))) goto L_dd;
        v5.getIdleTimeout();
        h = v5.getIdleTimeout(..);
        b = 1;
      L_dd:
        g = 1;
        new Object();
        d = new l(..);
        e = new WeakReference(..);
        i = Class.getSimpleName(..);
        VarHandle.storeStoreFence();
        j = new Object(..);
        if (if-nez(L)) goto L_106;
        if (if-eqz(0)) goto L_106;
        if (if-eqz(0)) goto L_106;
        d.b();
        d.b();
        N = 0;
      L_106:
      L_108:
        c = R;
        if (if-eqz(N)) goto L_10d;
      L_10d:
        f = 1;
        e = "auto.ui.activity";
        new o6(Class.getSimpleName(..), TransactionNameSource.COMPONENT, "ui.load", N);
        i.getClass();
        y3.o(new o6(..), new p6(..));
        new n51();
        e = "auto.ui.activity";
        if (if-nez(L)) goto L_162;
        if (if-eqz(0)) goto L_162;
        if (if-eqz(0)) goto L_162;
        0.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_13e;
      L_13c:
      L_13e:
      L_141:
        0.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_14d;
      L_149:
      L_14d:
      L_150:
        y3.o(..).g("app.start.cold", "Cold Start", 0, Instrumenter.SENTRY, new n51(..));
        N = f1.g(..);
        new l(..).e();
      L_162:
      L_164:
        Class.getSimpleName(..).concat(" initial display");
        y3.o(..).g("ui.load.initial_display", String.concat(..), R, Instrumenter.SENTRY, new n51(..));
        O.put(24, f1.g(..));
        if (if-eqz(A)) goto L_1c1;
        if (if-eqz(M)) goto L_1c1;
        if (if-eqz(v)) goto L_1c1;
        Class.getSimpleName(..).concat(" full display");
        y3.o(..).g("ui.load.full_display", String.concat(..), R, Instrumenter.SENTRY, new n51(..));
        i.put(24, f1.g(..));
        v5.getExecutorService();
        new d(2);
        e = new l(..);
        i = f1.g(..);
        v = f1.g(..);
        VarHandle.storeStoreFence();
        b1.k(new d(..), 25000L, "app.start.warm");
        S = b1.k(..);
        v5.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?", b1.k(..));
      L_1c1:
      L_1c3:
        new b6(2);
        i = new l(..);
        e = y3.o(..);
        VarHandle.storeStoreFence();
        i.r(new b6(..));
        T.put(24, y3.o(..));
      L_1d7:
        return;
    }

    public final void K(v5 p0) {
        if (if-eqz(v0)) goto L_7;
      L_7:
      L_8:
        a.P(0, "SentryAndroidOptions is required");
        v = 0;
        i = s3.a;
        0.isTracingEnabled();
        if (if-eqz(v5.isTracingEnabled(..))) goto L_22;
        0.isEnableAutoActivityLifecycleTracing();
        if (if-eqz(SentryAndroidOptions.isEnableAutoActivityLifecycleTracing(..))) goto L_22;
      L_22:
      L_23:
        w = 0;
        v5.getFullyDisplayedReporter();
        M = v5.getFullyDisplayedReporter(..);
        v5.isEnableTimeToFullDisplayTracing();
        A = v5.isEnableTimeToFullDisplayTracing(..);
        d.registerActivityLifecycleCallbacks(this);
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "ActivityLifecycleIntegration installed.", 0);
        a.a("ActivityLifecycle");
        return;
    }

    public final void close() {
        d.unregisterActivityLifecycleCallbacks(this);
        if (if-eqz(v)) goto L_17;
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "ActivityLifecycleIntegration removed.", 0);
      L_17:
        f.a();
        U.c();
        if (if-eqz(c.c(..))) goto L_4a;
        new a(3);
        e = U;
        VarHandle.storeStoreFence();
        U.d(new a(..), "FrameMetricsAggregator.stop");
        a.a();
        b = 9;
      L_4a:
        c.clear();
        AutoClosableReentrantLock.a(..).close();
        return;
      L_53:
        AutoClosableReentrantLock.a(..).close();
        c.addSuppressed(AutoClosableReentrantLock.a(..));
      L_5b:
        throw c;
    }

    public final void e() {
        d.b();
        d.b(..).a(v);
        if (if-eqz(v)) goto L_2a;
        d.a(..).c();
        if (if-eqz(e.c(..))) goto L_22;
        d.a(..).b();
      L_22:
        new c5(e, v4);
      L_2a:
      L_2b:
        if (if-eqz(w)) goto L_36;
        if (if-eqz(0)) goto L_36;
        ActivityLifecycleIntegration.p(N, 0, 0);
      L_36:
        return;
    }

    public final void onActivityCreated(Activity p0, Bundle p1) {
        if (if-nez(B)) goto L_7;
        ActivityLifecycleIntegration.onActivityPreCreated(p0, p1);
      L_7:
        V.a();
        if (if-eqz(i)) goto L_32;
        if (if-eqz(v)) goto L_32;
        v5.isEnableScreenTracking();
        if (if-eqz(v5.isEnableScreenTracking(..))) goto L_32;
        a.u(p0);
        new j6(1);
        e = a.u(..);
        VarHandle.storeStoreFence();
        i.r(new j6(..));
      L_32:
        ActivityLifecycleIntegration.D(p0);
        O.get(p0);
        P.get(p0);
        L = 1;
        if (if-eqz(w)) goto L_5f;
        if (if-eqz(WeakHashMap.get(..))) goto L_5f;
        if (if-eqz(WeakHashMap.get(..))) goto L_5f;
        if (if-eqz(M)) goto L_5f;
        new l(9);
        a.add(new l(..));
      L_5f:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_63:
        AutoClosableReentrantLock.a(..).close();
        a.addSuppressed(new l(..));
      L_6b:
        throw a;
    }

    public final void onActivityDestroyed(Activity p0) {
        V.a();
        Q.remove(p0);
        if (if-eqz(WeakHashMap.remove(..))) goto L_3d;
        if (if-eqz(d)) goto L_28;
        d.c();
        if (if-nez(f1.c(..))) goto L_28;
        d.o(SpanStatus.CANCELLED);
      L_28:
        d = 0;
        if (if-eqz(e)) goto L_3b;
        e.c();
        if (if-nez(f1.c(..))) goto L_3b;
        e.o(SpanStatus.CANCELLED);
      L_3b:
        e = 0;
      L_3d:
        if (if-eqz(w)) goto L_8e;
        if (if-eqz(N)) goto L_51;
        N.c();
        if (if-nez(f1.c(..))) goto L_51;
        N.o(SpanStatus.CANCELLED);
      L_51:
        O.get(p0);
        P.get(p0);
        if (if-eqz(WeakHashMap.get(..))) goto L_6a;
        WeakHashMap.get(..).c();
        if (if-nez(f1.c(..))) goto L_6a;
        WeakHashMap.get(..).o(SpanStatus.DEADLINE_EXCEEDED);
      L_6a:
        ActivityLifecycleIntegration.g(WeakHashMap.get(..), WeakHashMap.get(..));
        if (if-eqz(S)) goto L_76;
        S.cancel(0);
        S = 0;
      L_76:
        if (if-eqz(w)) goto L_83;
        T.get(p0);
        ActivityLifecycleIntegration.w(WeakHashMap.get(..), 0, 0);
      L_83:
        N = 0;
        O.remove(p0);
        P.remove(p0);
      L_8e:
        T.remove(p0);
        T.isEmpty();
        if (if-eqz(WeakHashMap.isEmpty(..))) goto L_b0;
        p0.isChangingConfigurations();
        if (if-nez(Activity.isChangingConfigurations(..))) goto L_b0;
        L = 0;
        new Date(0L, 0);
        new f5(new Date(..), 0L, 0);
        R = new f5(..);
        Q.clear();
      L_b0:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_b4:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(new f5(..));
      L_bc:
        throw this;
    }

    public final void onActivityPaused(Activity p0) {
        V.a();
        if (if-nez(B)) goto L_10;
        ActivityLifecycleIntegration.onActivityPrePaused(p0);
      L_10:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_14:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(p0);
      L_1c:
        throw this;
    }

    public final void onActivityPostCreated(Activity p0, Bundle p1) {
        Q.get(p0);
        if (if-eqz(WeakHashMap.get(..))) goto L_31;
        if (if-eqz(N)) goto L_f;
      L_f:
        T.get(p0);
      L_18:
        if (if-eqz(b)) goto L_31;
        if (if-eqz(WeakHashMap.get(..))) goto L_31;
        a.concat(".onCreate");
        a.a(WeakHashMap.get(..), String.concat(..), b);
        d = a.a(..);
        a.a(..).e();
      L_31:
        return;
    }

    public final void onActivityPostResumed(Activity p0) {
        return;
    }

    public final void onActivityPostStarted(Activity p0) {
        Q.get(p0);
        if (if-eqz(WeakHashMap.get(..))) goto L_df;
        if (if-eqz(N)) goto L_13;
      L_13:
        T.get(p0);
      L_1c:
        if (if-eqz(c)) goto L_35;
        if (if-eqz(WeakHashMap.get(..))) goto L_35;
        a.concat(".onStart");
        a.a(WeakHashMap.get(..), String.concat(..), c);
        e = a.a(..);
        a.a(..).e();
      L_35:
        if (if-eqz(d)) goto L_df;
        if (if-nez(e)) goto L_3f;
      L_3f:
        d.w();
        e.w();
        if (if-eqz(f1.w(..))) goto L_df;
        if (if-nez(f1.w(..))) goto L_4f;
      L_4f:
        SystemClock.uptimeMillis();
        j.a.getClass();
        new f5();
        d.z();
        new f5(..).c(f1.z(..));
        new f5(..).c(f1.w(..));
        e.z();
        new f5(..).c(f1.z(..));
        new f5(..).c(f1.w(..));
        new Object();
        new Object();
        d = new Object(..);
        new Object();
        e = new Object(..);
        VarHandle.storeStoreFence();
        d.getDescription();
        d.z();
        f1.z(..).e();
        d = f1.getDescription(..);
        e = f5.c(..);
        i = f5.c(..);
        v = f1.z(..);
        e.getDescription();
        e.z();
        f1.z(..).e();
        d = f1.getDescription(..);
        e = g4.e(..);
        i = f5.c(..);
        v = SystemClock.uptimeMillis(..);
        d.b();
        B.add(new Object(..));
      L_df:
        return;
    }

    public final void onActivityPreCreated(Activity p0, Bundle p1) {
        p0.getClass();
        Object.getClass(..).getName();
        new Object();
        b = 0;
        c = 0;
        d = 0;
        e = 0;
        a = Class.getName(..);
        VarHandle.storeStoreFence();
        Q.put(p0, new Object(..));
        if (if-eqz(L)) goto L_25;
        return;
      L_25:
        if (if-eqz(i)) goto L_36;
        i.m();
        s3.m(..).getDateProvider();
        h4.b();
      L_36:
        j.a.getClass();
        new f5();
      L_40:
        R = new f5(..);
        b = new f5(..);
        return;
    }

    public final void onActivityPrePaused(Activity p0) {
        L = 1;
        if (if-eqz(i)) goto L_14;
        i.m();
        s3.m(..).getDateProvider();
        h4.b();
      L_14:
        j.a.getClass();
        new f5();
      L_1e:
        R = new f5(..);
        return;
    }

    public final void onActivityPreStarted(Activity p0) {
        Q.get(p0);
        if (if-eqz(WeakHashMap.get(..))) goto L_23;
        if (if-eqz(v)) goto L_17;
        v5.getDateProvider();
        h4.b();
      L_17:
        j.a.getClass();
        new f5();
      L_21:
        c = new f5(..);
      L_23:
        return;
    }

    public final void onActivityResumed(Activity p0) {
        V.a();
        if (if-nez(B)) goto L_10;
        ActivityLifecycleIntegration.onActivityPostStarted(p0);
      L_10:
        if (if-eqz(w)) goto L_5a;
        O.get(p0);
        P.get(p0);
        p0.getWindow();
        if (if-eqz(Activity.getWindow(..))) goto L_3f;
        new d(0);
        e = this;
        i = WeakHashMap.get(..);
        v = WeakHashMap.get(..);
        VarHandle.storeStoreFence();
        g.a(p0, new d(..), e);
      L_3f:
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new d(1);
        e = e;
        i = WeakHashMap.get(..);
        v = WeakHashMap.get(..);
        VarHandle.storeStoreFence();
        new Handler(..).post(new d(..));
      L_5a:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_5e:
        AutoClosableReentrantLock.a(..).close();
        e.addSuppressed(new Handler(..));
      L_66:
        throw e;
    }

    public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        return;
    }

    public final void onActivityStarted(Activity p0) {
        V.a();
        if (if-nez(B)) goto L_14;
        ActivityLifecycleIntegration.onActivityPostCreated(p0, 0);
        ActivityLifecycleIntegration.onActivityPreStarted(p0);
      L_14:
        if (if-eqz(w)) goto L_1d;
        U.a(p0);
      L_1d:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_21:
        AutoClosableReentrantLock.a(..).close();
        U.addSuppressed(p0);
      L_29:
        throw U;
    }

    public final void onActivityStopped(Activity p0) {
        return;
    }

    public final void w(h1 p0, f1 p1, f1 p2) {
        if (if-eqz(p0)) goto L_40;
        p0.c();
        if (if-eqz(f1.c(..))) goto L_9;
      L_9:
        if (if-eqz(p1)) goto L_16;
        p1.c();
        if (if-nez(f1.c(..))) goto L_16;
        p1.o(SpanStatus.DEADLINE_EXCEEDED);
      L_16:
        ActivityLifecycleIntegration.g(p2, p1);
        if (if-eqz(S)) goto L_24;
        S.cancel(0);
        S = 0;
      L_24:
        p0.getStatus();
        if (if-nez(f1.getStatus(..))) goto L_2c;
      L_2c:
        p0.o(SpanStatus.OK);
        if (if-eqz(i)) goto L_40;
        new e(0);
        e = p0;
        VarHandle.storeStoreFence();
        i.r(new e(..));
      L_40:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AnrV2Integration
// ============================================================
package io.sentry.android.core;

public class AnrV2Integration {
    public Context d;
    public d e;
    public SentryAndroidOptions i;

    public final void K(v5 p0) {
        if (if-eqz(v0)) goto L_8;
      L_8:
      L_9:
        a.P(0, "SentryAndroidOptions is required");
        i = 0;
        0.getLogger();
        i.isAnrEnabled();
        Boolean.valueOf(SentryAndroidOptions.isAnrEnabled(..));
        r0.f(SentryLevel.DEBUG, "AnrIntegration enabled: %s", v2);
        i.getCacheDirPath();
        if (if-nez(v5.getCacheDirPath(..))) goto L_42;
        i.getLogger();
        r0.f(SentryLevel.INFO, "Cache dir is not set, unable to process ANRs", i);
        return;
      L_42:
        i.isAnrEnabled();
        if (if-eqz(SentryAndroidOptions.isAnrEnabled(..))) goto L_83;
        SentryLevel.INFO.getExecutorService();
        new z(0);
        b = i;
        VarHandle.storeStoreFence();
        new g0(d, i, e, new z(..));
        b1.submit(new g0(..));
        SentryLevel.INFO.getLogger();
        r0.d(SentryLevel.DEBUG, "Failed to start ANR processor.", e);
      L_71:
        SentryLevel.INFO.getLogger();
        r0.f(SentryLevel.DEBUG, "AnrV2Integration installed.", SentryLevel.DEBUG);
        a.a("AnrV2");
      L_83:
        return;
    }

    public final void close() {
        if (if-eqz(i)) goto L_12;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "AnrV2Integration removed.", 0);
      L_12:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppComponentsBreadcrumbsIntegration
// ============================================================
package io.sentry.android.core;

public final class AppComponentsBreadcrumbsIntegration {
    public static final f0 w;
    public Context d;
    public s3 e;
    public SentryAndroidOptions i;
    public hg1 v;

    static <clinit>() {
        new f0();
        w = new f0(..);
        return;
    }

    public final void K(v5 p0) {
        e = s3.a;
        if (if-eqz(s3.a)) goto L_c;
      L_c:
      L_d:
        a.P(0, "SentryAndroidOptions is required");
        i = 0;
        0.getLogger();
        i.isEnableAppComponentBreadcrumbs();
        Boolean.valueOf(SentryAndroidOptions.isEnableAppComponentBreadcrumbs(..));
        r0.f(SentryLevel.DEBUG, "AppComponentsBreadcrumbsIntegration enabled: %s", v2);
        i.isEnableAppComponentBreadcrumbs();
        if (if-eqz(SentryAndroidOptions.isEnableAppComponentBreadcrumbs(..))) goto L_5f;
        d.registerComponentCallbacks(this);
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "AppComponentsBreadcrumbsIntegration installed.", v4);
        a.a("AppComponentsBreadcrumbs");
        return;
        i.setEnableAppComponentBreadcrumbs(0);
        p0.getLogger();
        r0.b(SentryLevel.INFO, "AppComponentsBreadcrumbs", "ComponentCallbacks2 is not available.", 0);
      L_5f:
        return;
    }

    public final void close() {
        d.unregisterComponentCallbacks(this);
        if (if-eqz(i)) goto L_19;
        i.getLogger();
        r0.b(SentryLevel.DEBUG, d, "It was not possible to unregisterComponentCallbacks", v5);
      L_19:
        if (if-eqz(i)) goto L_2a;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "AppComponentsBreadcrumbsIntegration removed.", 0);
      L_2a:
        return;
    }

    public final void e(Runnable p0) {
        if (if-eqz(i)) goto L_1d;
        i.getExecutorService();
        b1.submit(p0);
        return;
        i.getLogger();
        r0.b(SentryLevel.ERROR, p0, "Failed to submit app components breadcrumb task", 0);
      L_1d:
        return;
    }

    public final void onConfigurationChanged(Configuration p0) {
        System.currentTimeMillis();
        new gr4(1);
        i = this;
        e = System.currentTimeMillis(..);
        v = p0;
        VarHandle.storeStoreFence();
        AppComponentsBreadcrumbsIntegration.e(new gr4(..));
        return;
    }

    public final void onLowMemory() {
        return;
    }

    public final void onTrimMemory(int p0) {
        if (if-ge(p0, 40)) goto L_5;
      L_5:
        hg1.a();
        if (if-eqz(hg1.a(..))) goto L_e;
      L_d:
        return;
      L_e:
        System.currentTimeMillis();
        new uy(1);
        v = this;
        e = System.currentTimeMillis(..);
        i = p0;
        VarHandle.storeStoreFence();
        AppComponentsBreadcrumbsIntegration.e(new uy(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppLifecycleIntegration
// ============================================================
package io.sentry.android.core;

public final class AppLifecycleIntegration {
    public AutoClosableReentrantLock d;
    public t0 e;
    public SentryAndroidOptions i;

    public final void K(v5 p0) {
        if (if-eqz(v0)) goto L_8;
      L_8:
      L_9:
        a.P(0, "SentryAndroidOptions is required");
        i = 0;
        0.getLogger();
        i.isEnableAutoSessionTracking();
        Boolean.valueOf(v5.isEnableAutoSessionTracking(..));
        r0.f(SentryLevel.DEBUG, "enableSessionTracking enabled: %s", v2);
        i.getLogger();
        i.isEnableAppLifecycleBreadcrumbs();
        Boolean.valueOf(SentryAndroidOptions.isEnableAppLifecycleBreadcrumbs(..));
        r0.f(SentryLevel.DEBUG, "enableAppLifecycleBreadcrumbs enabled: %s", v2);
        i.isEnableAutoSessionTracking();
        if (if-nez(v5.isEnableAutoSessionTracking(..))) goto L_54;
        i.isEnableAppLifecycleBreadcrumbs();
        if (if-eqz(SentryAndroidOptions.isEnableAppLifecycleBreadcrumbs(..))) goto L_53;
      L_53:
        return;
      L_54:
        d.a();
        if (if-eqz(e)) goto L_62;
        AutoClosableReentrantLock.a(..).close();
        return;
      L_62:
        i.getSessionTrackingIntervalMillis();
        i.isEnableAutoSessionTracking();
        i.isEnableAppLifecycleBreadcrumbs();
        new t0(v5.getSessionTrackingIntervalMillis(..), v4, v5.isEnableAutoSessionTracking(..), SentryAndroidOptions.isEnableAppLifecycleBreadcrumbs(..));
        e = new t0(..);
        d0.w.e(e);
        AutoClosableReentrantLock.a(..).close();
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "AppLifecycleIntegration installed.", 0);
        a.a("AppLifecycle");
        return;
        "AppLifecycleIntegration installed.".close();
        "AppLifecycle".addSuppressed(0);
      L_a0:
        throw "AppLifecycle";
    }

    public final void close() {
        d.a();
        e = 0;
        AutoClosableReentrantLock.a(..).close();
        if (if-eqz(e)) goto L_27;
        d0.w.w(e);
        if (if-eqz(i)) goto L_27;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "AppLifecycleIntegration removed.", 0);
      L_27:
        d0.w.A();
        return;
        SentryLevel.DEBUG.close();
        d0.w.addSuppressed(SentryLevel.DEBUG);
      L_36:
        throw d0.w;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.ApplicationNotResponding
// ============================================================
package io.sentry.android.core;

final class ApplicationNotResponding extends RuntimeException {
    private static final long serialVersionUID = 252541144579117016L;

}


// ============================================================
// CLASS: io.sentry.android.core.EnvelopeFileObserverIntegration
// ============================================================
package io.sentry.android.core;

public abstract class EnvelopeFileObserverIntegration {
    public q0 d;
    public r0 e;
    public boolean i;
    public AutoClosableReentrantLock v;

    public final void K(v5 p0) {
        p0.getLogger();
        e = v5.getLogger(..);
        p0.getOutboxPath();
        if (if-nez(v5.getOutboxPath(..))) goto L_1b;
        e.f(SentryLevel.WARNING, "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.", 0);
        return;
      L_1b:
        e.f(SentryLevel.DEBUG, "Registering EnvelopeFileObserverIntegration for path: %s", r0.f(..));
        0.getExecutorService();
        new q(1);
        e = SentryLevel.WARNING;
        i = "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.";
        v = 0;
        w = v5.getOutboxPath(..);
        VarHandle.storeStoreFence();
        b1.submit(new q(..));
        return;
        e.d(SentryLevel.DEBUG, "Failed to start EnvelopeFileObserverIntegration on executor thread.", 0);
        return;
    }

    public final void close() {
        AutoClosableReentrantLock.a();
        i = 1;
        AutoClosableReentrantLock.a(..).close();
        if (if-eqz(d)) goto L_21;
        d.stopWatching();
        if (if-eqz(e)) goto L_21;
        e.f(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration removed.", 0);
      L_21:
        return;
        SentryLevel.DEBUG.close();
        e.addSuppressed(SentryLevel.DEBUG);
      L_2b:
        throw e;
    }

    public final void e(s3 p0, v5 p1, String p2) {
        p1.getEnvelopeReader();
        p1.getSerializer();
        p1.getLogger();
        p1.getFlushTimeoutMillis();
        p1.getMaxQueueSize();
        new x2(p0, v5.getEnvelopeReader(..), v5.getSerializer(..), v5.getLogger(..), v5.getFlushTimeoutMillis(..), v6, v5.getMaxQueueSize(..));
        p1.getLogger();
        p1.getFlushTimeoutMillis();
        new FileObserver(p2);
        a = p2;
        b = new x2(..);
        a.P(v5.getLogger(..), "Logger is required.");
        c = v5.getLogger(..);
        d = v5.getFlushTimeoutMillis(..);
        VarHandle.storeStoreFence();
        d = new FileObserver(..);
        new FileObserver(..).startWatching();
        p1.getLogger();
        r0.f(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration installed.", 0);
        a.a("EnvelopeFileObserver");
        return;
        p1.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to initialize EnvelopeFileObserverIntegration.", 0);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.NdkHandlerStrategy
// ============================================================
package io.sentry.android.core;

public final class NdkHandlerStrategy extends Enum {
    private static final NdkHandlerStrategy[] $VALUES;
    public static final NdkHandlerStrategy SENTRY_HANDLER_STRATEGY_CHAIN_AT_START;
    public static final NdkHandlerStrategy SENTRY_HANDLER_STRATEGY_DEFAULT;
    private final int value;

    private static NdkHandlerStrategy[] $values() {
        return v0;
    }

    static <clinit>() {
        new NdkHandlerStrategy("SENTRY_HANDLER_STRATEGY_DEFAULT", 0, 0);
        SENTRY_HANDLER_STRATEGY_DEFAULT = new NdkHandlerStrategy(..);
        new NdkHandlerStrategy("SENTRY_HANDLER_STRATEGY_CHAIN_AT_START", 1, 1);
        SENTRY_HANDLER_STRATEGY_CHAIN_AT_START = new NdkHandlerStrategy(..);
        NdkHandlerStrategy.$values();
        $VALUES = NdkHandlerStrategy.$values(..);
        return;
    }

    private NdkHandlerStrategy(String p0, int p1, int p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static NdkHandlerStrategy valueOf(String p0) {
        Enum.valueOf(NdkHandlerStrategy.class, p0);
        return Enum.valueOf(..);
    }

    public static NdkHandlerStrategy[] values() {
        NdkHandlerStrategy.$VALUES.clone();
        return NdkHandlerStrategy[].clone(..);
    }

    public int getValue() {
        return value;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.NdkIntegration
// ============================================================
package io.sentry.android.core;

public final class NdkIntegration {
    public Class d;
    public SentryAndroidOptions e;

    public static void e(SentryAndroidOptions p0) {
        p0.setEnableNdk(0);
        p0.setEnableScopeSync(0);
        return;
    }

    public final void K(v5 p0) {
        if (if-eqz(v1)) goto L_a;
      L_a:
      L_b:
        a.P(0, "SentryAndroidOptions is required");
        e = 0;
        0.isEnableNdk();
        e.getLogger();
        Boolean.valueOf(SentryAndroidOptions.isEnableNdk(..));
        r0.f(SentryLevel.DEBUG, "NdkIntegration enabled: %s", v4);
        if (if-eqz(SentryAndroidOptions.isEnableNdk(..))) goto L_9f;
        if (if-eqz(d)) goto L_9f;
        e.getCacheDirPath();
        if (if-nez(v5.getCacheDirPath(..))) goto L_4d;
        e.getLogger();
        r0.f(SentryLevel.ERROR, "No cache dir path is defined in options.", 0);
        NdkIntegration.e(e);
        return;
      L_4d:
        SentryLevel.ERROR.getMethod("init", NdkIntegration.e(..));
        Class.getMethod(..).invoke("No cache dir path is defined in options.", v0);
        e.getLogger();
        r0.f(SentryLevel.DEBUG, "NdkIntegration installed.", 0);
        a.a("Ndk");
        return;
      L_79:
        NdkIntegration.e(e);
        e.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to initialize SentryNdk.", "Ndk");
      L_8c:
        NdkIntegration.e(e);
        e.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to invoke the SentryNdk.init method.", "Ndk");
      L_9e:
        return;
      L_9f:
        NdkIntegration.e(e);
        return;
    }

    public final void close() {
        if (if-eqz(e)) goto L_5b;
        e.isEnableNdk();
        if (if-eqz(SentryAndroidOptions.isEnableNdk(..))) goto L_5b;
        if (if-eqz(d)) goto L_5b;
        d.getMethod("close", 0);
        Class.getMethod(..).invoke(0, 0);
        e.getLogger();
        r0.f(SentryLevel.DEBUG, "NdkIntegration removed.", 0);
        NdkIntegration.e(e);
        return;
      L_32:
        e.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to close SentryNdk.", v5.getLogger(..));
      L_3f:
        NdkIntegration.e(e);
      L_47:
        e.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to invoke the SentryNdk.close method.", v5.getLogger(..));
      L_55:
        NdkIntegration.e(e);
        throw v5.getLogger(..);
      L_5b:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.NetworkBreadcrumbsIntegration
// ============================================================
package io.sentry.android.core;

public final class NetworkBreadcrumbsIntegration {
    public Context d;
    public h0 e;
    public AutoClosableReentrantLock i;
    public v0 v;

    public final void K(v5 p0) {
        if (if-eqz(v1)) goto L_b;
      L_b:
      L_c:
        a.P(0, "SentryAndroidOptions is required");
        p0.getLogger();
        0.isEnableNetworkEventBreadcrumbs();
        Boolean.valueOf(SentryAndroidOptions.isEnableNetworkEventBreadcrumbs(..));
        r0.f(SentryLevel.DEBUG, "NetworkBreadcrumbsIntegration enabled: %s", v5);
        0.isEnableNetworkEventBreadcrumbs();
        if (if-eqz(SentryAndroidOptions.isEnableNetworkEventBreadcrumbs(..))) goto L_9b;
        e.getClass();
        i.a();
        p0.getDateProvider();
        new ConnectivityManager$NetworkCallback();
        c = 0;
        d = 0L;
        a = s3.a;
        a.P(e, "BuildInfoProvider is required");
        b = e;
        a.P(v5.getDateProvider(..), "SentryDateProvider is required");
        e = v5.getDateProvider(..);
        VarHandle.storeStoreFence();
        v = new ConnectivityManager$NetworkCallback(..);
        p0.getLogger();
        b.e(d, v5.getLogger(..), e, v);
        if (if-eqz(b.e(..))) goto L_83;
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "NetworkBreadcrumbsIntegration installed.", 0);
        a.a("NetworkBreadcrumbs");
      L_83:
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "NetworkBreadcrumbsIntegration not installed.", 0);
      L_8e:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_92:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed("NetworkBreadcrumbsIntegration not installed.");
      L_9a:
        throw v5.getLogger(..);
      L_9b:
        return;
    }

    public final void close() {
        i.a();
        v = 0;
        AutoClosableReentrantLock.a(..).close();
        if (if-eqz(v)) goto L_29;
        b.R.a();
        b.S.remove(v);
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        b.S.addSuppressed(AutoClosableReentrantLock.a(..));
      L_28:
        throw b.S;
      L_29:
        return;
        b.S.close();
        AutoClosableReentrantLock.a(..).addSuppressed(b.S);
      L_33:
        throw AutoClosableReentrantLock.a(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.ScreenshotEventProcessor
// ============================================================
package io.sentry.android.core;

public final class ScreenshotEventProcessor {
    public SentryAndroidOptions d;
    public h0 e;
    public hg1 i;

    public final c0 A(c0 p0, f0 p1) {
        return p0;
    }

    public final q4 w(q4 p0, f0 p1) {
        p0.f();
        if (if-nez(q4.f(..))) goto L_a;
      L_a:
        d.isAttachScreenshot();
        if (if-nez(SentryAndroidOptions.isAttachScreenshot(..))) goto L_1f;
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "attachScreenshot is disabled.", SentryAndroidOptions.isAttachScreenshot(..));
        return p0;
      L_1f:
        if (if-eqz(a)) goto L_2f;
        a.get();
      L_2f:
      L_30:
        if (if-eqz(0)) goto L_160;
        a.E(SentryLevel.DEBUG);
        if (if-eqz(a.E(..))) goto L_3a;
      L_3a:
        i.a();
        "attachScreenshot is disabled.".getBeforeScreenshotCaptureCallback();
        if (if-eqz(SentryAndroidOptions.getBeforeScreenshotCaptureCallback(..))) goto L_4e;
        ApplicationExtensionsKt.f(p0, SentryLevel.DEBUG, hg1.a(..));
        if (if-nez(ApplicationExtensionsKt.f(..))) goto L_52;
      L_4e:
        if (if-eqz(ApplicationExtensionsKt.f(..))) goto L_52;
      L_52:
        "attachScreenshot is disabled.".getThreadChecker();
        "attachScreenshot is disabled.".getLogger();
        0.isFinishing();
        if (if-nez(Activity.isFinishing(..))) goto L_124;
        0.isDestroyed();
        if (if-nez(Activity.isDestroyed(..))) goto L_124;
        0.getWindow();
        if (if-nez(Activity.getWindow(..))) goto L_79;
        r0.f(SentryLevel.DEBUG, "Activity window is null, not taking screenshot.", 0);
      L_76:
      L_79:
        Window.peekDecorView();
        if (if-nez(Window.peekDecorView(..))) goto L_89;
        r0.f(SentryLevel.DEBUG, "DecorView is null, not taking screenshot.", 0);
      L_89:
        Window.peekDecorView(..).getRootView();
        if (if-nez(View.getRootView(..))) goto L_99;
        r0.f(SentryLevel.DEBUG, "Root view is null, not taking screenshot.", 0);
      L_99:
        View.getRootView(..).getWidth();
        if (if-lez(View.getWidth(..))) goto L_119;
        View.getRootView(..).getHeight();
        if (if-gtz(View.getHeight(..))) goto L_a7;
      L_a7:
        View.getRootView(..).getWidth();
        View.getRootView(..).getHeight();
        Bitmap.createBitmap(View.getWidth(..), View.getHeight(..), Bitmap$Config.ARGB_8888);
        new CountDownLatch(1);
        SentryLevel.DEBUG.getClass();
        new HandlerThread("SentryScreenshot");
        new HandlerThread(..).start();
        new HandlerThread(..).getLooper();
        new Handler(HandlerThread.getLooper(..));
        new AtomicBoolean(0);
        new i(0);
        b = new AtomicBoolean(..);
        c = new CountDownLatch(..);
        VarHandle.storeStoreFence();
        PixelCopy.request("Root view is null, not taking screenshot.", Bitmap.createBitmap(..), new i(..), new Handler(..));
        new CountDownLatch(..).await(1000L, v12, TimeUnit.MILLISECONDS);
        if (if-eqz(CountDownLatch.await(..))) goto L_f9;
        new AtomicBoolean(..).get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_f9;
      L_f9:
        new HandlerThread(..).quit();
      L_ff:
        r0.d(SentryLevel.ERROR, "Taking screenshot using PixelCopy failed.", AtomicBoolean.get(..));
      L_107:
        if (if-nez(1)) goto L_12f;
        new HandlerThread(..).quit();
        throw 1;
      L_110:
        r0.d(SentryLevel.ERROR, "Taking screenshot failed.", 1);
      L_119:
        r0.f(SentryLevel.DEBUG, "View's width and height is zeroed, not taking screenshot.", 1);
      L_124:
        r0.f(SentryLevel.DEBUG, "Activity isn't valid, not taking screenshot.", 1);
      L_12f:
        if (if-nez(Bitmap.createBitmap(..))) goto L_132;
      L_132:
        new j4(6);
        e = v5.getLogger(..);
        i = Bitmap.createBitmap(..);
        VarHandle.storeStoreFence();
        new Object();
        a = 0;
        b = 0;
        c = new j4(..);
        d = "screenshot.png";
        e = "image/png";
        f = "event.attachment";
        VarHandle.storeStoreFence();
        d = new Object(..);
        SentryLevel.DEBUG.d(0, "android:activity");
      L_160:
        return p0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.SendCachedEnvelopeIntegration
// ============================================================
package io.sentry.android.core;

final class SendCachedEnvelopeIntegration {
    public SentryAndroidOptions A;
    public t3 B;
    public final AtomicBoolean L;
    public final AtomicBoolean M;
    public final AutoClosableReentrantLock N;
    public final u3 d;
    public final e e;
    public final AtomicBoolean i;
    public m0 v;
    public s3 w;

    public SendCachedEnvelopeIntegration(u3 p0, e p1) {
        new Object();
        new AtomicBoolean(0);
        i = new AtomicBoolean(..);
        new AtomicBoolean(0);
        L = new AtomicBoolean(..);
        new AtomicBoolean(0);
        M = new AtomicBoolean(..);
        new ReentrantLock();
        N = new ReentrantLock(..);
        d = p0;
        e = p1;
        return;
    }

    public final void K(v5 p0) {
        w = s3.a;
        if (if-eqz(v1)) goto L_c;
      L_c:
      L_d:
        a.P(0, "SentryAndroidOptions is required");
        A = 0;
        p0.getCacheDirPath();
        p0.getLogger();
        d.getClass();
        u3.b(v5.getLogger(..), v5.getCacheDirPath(..));
        if (if-nez(u3.b(..))) goto L_36;
        p0.getLogger();
        r0.f(SentryLevel.ERROR, "No cache dir path is defined in options.", 0);
        return;
      L_36:
        a.a("SendCachedEnvelope");
        SendCachedEnvelopeIntegration.e(0, A);
        return;
    }

    public final void close() {
        M.set(1);
        if (if-eqz(v)) goto L_d;
        m0.t0(this);
      L_d:
        return;
    }

    public final void e(s3 p0, SentryAndroidOptions p1) {
        N.a();
        p1.getExecutorService();
        new x0(0);
        e = this;
        i = p1;
        v = p0;
        VarHandle.storeStoreFence();
        b1.submit(new x0(..));
        e.a();
        e.a(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_5a;
        i.compareAndSet(0, 1);
        if (if-eqz(AtomicBoolean.compareAndSet(..))) goto L_5a;
        p1.getLogger();
        r0.f(SentryLevel.DEBUG, "Startup Crash marker exists, blocking flush.", v4);
        p1.getStartupCrashFlushTimeoutMillis();
        b1.submit(..).get(SentryAndroidOptions.getStartupCrashFlushTimeoutMillis(..), "Startup Crash marker exists, blocking flush.", TimeUnit.MILLISECONDS);
        p1.getLogger();
        r0.f(SentryLevel.DEBUG, "Synchronous send timed out, continuing in the background.", "Startup Crash marker exists, blocking flush.");
      L_5a:
        p1.getLogger();
        r0.f(SentryLevel.DEBUG, "SendCachedEnvelopeIntegration installed.", "Startup Crash marker exists, blocking flush.");
        AutoClosableReentrantLock.a(..).close();
      L_6f:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(SentryLevel.DEBUG);
      L_77:
        throw v5.getLogger(..);
      L_78:
        p1.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent", v5.getLogger(..));
      L_84:
        SentryLevel.ERROR.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent. Did you call Sentry.close()?", v5.getLogger(..));
      L_8f:
        return;
    }

    public final void g(IConnectionStatusProvider$ConnectionStatus p0) {
        if (if-eqz(w)) goto L_f;
        if (if-eqz(A)) goto L_f;
        if (if-eq(p0, IConnectionStatusProvider$ConnectionStatus.DISCONNECTED)) goto L_f;
        SendCachedEnvelopeIntegration.e(w, A);
      L_f:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.SentryAndroidOptions
// ============================================================
package io.sentry.android.core;

public final class SentryAndroidOptions extends v5 {
    private boolean anrEnabled;
    private boolean anrReportInDebug;
    private long anrTimeoutIntervalMillis;
    private boolean attachAnrThreadDump;
    private boolean attachScreenshot;
    private boolean attachViewHierarchy;
    private a1 beforeScreenshotCaptureCallback;
    private a1 beforeViewHierarchyCaptureCallback;
    private boolean collectAdditionalContext;
    private boolean collectExternalStorageContext;
    private r0 debugImagesLoader;
    private boolean enableActivityLifecycleBreadcrumbs;
    private boolean enableActivityLifecycleTracingAutoFinish;
    private boolean enableAppComponentBreadcrumbs;
    private boolean enableAppLifecycleBreadcrumbs;
    private boolean enableAutoActivityLifecycleTracing;
    private boolean enableAutoTraceIdGeneration;
    private boolean enableFramesTracking;
    private boolean enableNdk;
    private boolean enableNetworkEventBreadcrumbs;
    private boolean enablePerformanceV2;
    private boolean enableRootCheck;
    private boolean enableScopeSync;
    private boolean enableSystemEventBreadcrumbs;
    private boolean enableSystemEventBreadcrumbsExtras;
    private boolean enableTombstone;
    private n frameMetricsCollector;
    private String nativeSdkName;
    private NdkHandlerStrategy ndkHandlerStrategy;
    private boolean reportHistoricalAnrs;
    private boolean reportHistoricalTombstones;
    private final long startupCrashDurationThresholdMillis;
    private long startupCrashFlushTimeoutMillis;

    public SentryAndroidOptions() {
        new v5(0);
        anrEnabled = 1;
        anrTimeoutIntervalMillis = 5000L;
        anrReportInDebug = 0;
        enableActivityLifecycleBreadcrumbs = 1;
        enableAppLifecycleBreadcrumbs = 1;
        enableSystemEventBreadcrumbs = 1;
        enableAppComponentBreadcrumbs = 1;
        enableNetworkEventBreadcrumbs = 1;
        enableAutoActivityLifecycleTracing = 1;
        enableActivityLifecycleTracingAutoFinish = 1;
        debugImagesLoader = v.i;
        collectAdditionalContext = 1;
        collectExternalStorageContext = 0;
        startupCrashFlushTimeoutMillis = 5000L;
        startupCrashDurationThresholdMillis = 2000L;
        enableFramesTracking = 1;
        nativeSdkName = 0;
        enableRootCheck = 1;
        enableNdk = 1;
        ndkHandlerStrategy = NdkHandlerStrategy.SENTRY_HANDLER_STRATEGY_DEFAULT;
        enableScopeSync = 1;
        enableAutoTraceIdGeneration = 1;
        enableSystemEventBreadcrumbsExtras = 0;
        reportHistoricalAnrs = 0;
        reportHistoricalTombstones = 0;
        attachAnrThreadDump = 0;
        enablePerformanceV2 = 1;
        enableTombstone = 0;
        new v5(..).setSentryClientName("sentry.java.android/8.30.0");
        new v5(..).createSdkVersion();
        new v5(..).setSdkVersion(SentryAndroidOptions.createSdkVersion(..));
        new v5(..).setAttachServerName(0);
        return;
    }

    private s createSdkVersion() {
        v5.getSdkVersion();
        if (if-nez(v5.getSdkVersion(..))) goto L_10;
        new s("sentry.java.android", "8.30.0");
      L_10:
        d = "sentry.java.android";
        e = "8.30.0";
      L_14:
        x4.d();
        x4.d(..).b("maven:io.sentry:sentry-android-core", "8.30.0");
        return new s(..);
    }

    public void enableAllAutoBreadcrumbs(boolean p0) {
        enableActivityLifecycleBreadcrumbs = p0;
        enableAppComponentBreadcrumbs = p0;
        enableSystemEventBreadcrumbs = p0;
        enableAppLifecycleBreadcrumbs = p0;
        enableNetworkEventBreadcrumbs = p0;
        v5.setEnableUserInteractionBreadcrumbs(p0);
        return;
    }

    public long getAnrTimeoutIntervalMillis() {
        return anrTimeoutIntervalMillis;
    }

    public a1 getBeforeScreenshotCaptureCallback() {
        return beforeScreenshotCaptureCallback;
    }

    public a1 getBeforeViewHierarchyCaptureCallback() {
        return beforeViewHierarchyCaptureCallback;
    }

    public r0 getDebugImagesLoader() {
        return debugImagesLoader;
    }

    public n getFrameMetricsCollector() {
        return frameMetricsCollector;
    }

    public String getNativeSdkName() {
        return nativeSdkName;
    }

    public int getNdkHandlerStrategy() {
        ndkHandlerStrategy.getValue();
        return NdkHandlerStrategy.getValue(..);
    }

    public long getStartupCrashDurationThresholdMillis() {
        return 2000L;
    }

    public long getStartupCrashFlushTimeoutMillis() {
        return startupCrashFlushTimeoutMillis;
    }

    public boolean isAnrEnabled() {
        return anrEnabled;
    }

    public boolean isAnrReportInDebug() {
        return anrReportInDebug;
    }

    public boolean isAttachAnrThreadDump() {
        return attachAnrThreadDump;
    }

    public boolean isAttachScreenshot() {
        return attachScreenshot;
    }

    public boolean isAttachViewHierarchy() {
        return attachViewHierarchy;
    }

    public boolean isCollectAdditionalContext() {
        return collectAdditionalContext;
    }

    public boolean isCollectExternalStorageContext() {
        return collectExternalStorageContext;
    }

    public boolean isEnableActivityLifecycleBreadcrumbs() {
        return enableActivityLifecycleBreadcrumbs;
    }

    public boolean isEnableActivityLifecycleTracingAutoFinish() {
        return enableActivityLifecycleTracingAutoFinish;
    }

    public boolean isEnableAppComponentBreadcrumbs() {
        return enableAppComponentBreadcrumbs;
    }

    public boolean isEnableAppLifecycleBreadcrumbs() {
        return enableAppLifecycleBreadcrumbs;
    }

    public boolean isEnableAutoActivityLifecycleTracing() {
        return enableAutoActivityLifecycleTracing;
    }

    public boolean isEnableAutoTraceIdGeneration() {
        return enableAutoTraceIdGeneration;
    }

    public boolean isEnableFramesTracking() {
        return enableFramesTracking;
    }

    public boolean isEnableNdk() {
        return enableNdk;
    }

    public boolean isEnableNetworkEventBreadcrumbs() {
        return enableNetworkEventBreadcrumbs;
    }

    public boolean isEnablePerformanceV2() {
        return enablePerformanceV2;
    }

    public boolean isEnableRootCheck() {
        return enableRootCheck;
    }

    public boolean isEnableScopeSync() {
        return enableScopeSync;
    }

    public boolean isEnableSystemEventBreadcrumbs() {
        return enableSystemEventBreadcrumbs;
    }

    public boolean isEnableSystemEventBreadcrumbsExtras() {
        return enableSystemEventBreadcrumbsExtras;
    }

    public boolean isReportHistoricalAnrs() {
        return reportHistoricalAnrs;
    }

    public boolean isReportHistoricalTombstones() {
        return reportHistoricalTombstones;
    }

    public boolean isTombstoneEnabled() {
        return enableTombstone;
    }

    public void setAnrEnabled(boolean p0) {
        anrEnabled = p0;
        return;
    }

    public void setAnrReportInDebug(boolean p0) {
        anrReportInDebug = p0;
        return;
    }

    public void setAnrTimeoutIntervalMillis(long p0) {
        anrTimeoutIntervalMillis = p0;
        return;
    }

    public void setAttachAnrThreadDump(boolean p0) {
        attachAnrThreadDump = p0;
        return;
    }

    public void setAttachScreenshot(boolean p0) {
        attachScreenshot = p0;
        return;
    }

    public void setAttachViewHierarchy(boolean p0) {
        attachViewHierarchy = p0;
        return;
    }

    public void setBeforeScreenshotCaptureCallback(a1 p0) {
        beforeScreenshotCaptureCallback = p0;
        return;
    }

    public void setBeforeViewHierarchyCaptureCallback(a1 p0) {
        beforeViewHierarchyCaptureCallback = p0;
        return;
    }

    public void setCollectAdditionalContext(boolean p0) {
        collectAdditionalContext = p0;
        return;
    }

    public void setCollectExternalStorageContext(boolean p0) {
        collectExternalStorageContext = p0;
        return;
    }

    public void setDebugImagesLoader(r0 p0) {
        if (if-eqz(p0)) goto L_3;
      L_3:
      L_5:
        debugImagesLoader = v.i;
        return;
    }

    public void setEnableActivityLifecycleBreadcrumbs(boolean p0) {
        enableActivityLifecycleBreadcrumbs = p0;
        return;
    }

    public void setEnableActivityLifecycleTracingAutoFinish(boolean p0) {
        enableActivityLifecycleTracingAutoFinish = p0;
        return;
    }

    public void setEnableAppComponentBreadcrumbs(boolean p0) {
        enableAppComponentBreadcrumbs = p0;
        return;
    }

    public void setEnableAppLifecycleBreadcrumbs(boolean p0) {
        enableAppLifecycleBreadcrumbs = p0;
        return;
    }

    public void setEnableAutoActivityLifecycleTracing(boolean p0) {
        enableAutoActivityLifecycleTracing = p0;
        return;
    }

    public void setEnableAutoTraceIdGeneration(boolean p0) {
        enableAutoTraceIdGeneration = p0;
        return;
    }

    public void setEnableFramesTracking(boolean p0) {
        enableFramesTracking = p0;
        return;
    }

    public void setEnableNdk(boolean p0) {
        enableNdk = p0;
        return;
    }

    public void setEnableNetworkEventBreadcrumbs(boolean p0) {
        enableNetworkEventBreadcrumbs = p0;
        return;
    }

    public void setEnablePerformanceV2(boolean p0) {
        enablePerformanceV2 = p0;
        return;
    }

    public void setEnableRootCheck(boolean p0) {
        enableRootCheck = p0;
        return;
    }

    public void setEnableScopeSync(boolean p0) {
        enableScopeSync = p0;
        return;
    }

    public void setEnableSystemEventBreadcrumbs(boolean p0) {
        enableSystemEventBreadcrumbs = p0;
        return;
    }

    public void setEnableSystemEventBreadcrumbsExtras(boolean p0) {
        enableSystemEventBreadcrumbsExtras = p0;
        return;
    }

    public void setFrameMetricsCollector(n p0) {
        frameMetricsCollector = p0;
        return;
    }

    public void setNativeHandlerStrategy(NdkHandlerStrategy p0) {
        ndkHandlerStrategy = p0;
        return;
    }

    public void setNativeSdkName(String p0) {
        nativeSdkName = p0;
        return;
    }

    public void setReportHistoricalAnrs(boolean p0) {
        reportHistoricalAnrs = p0;
        return;
    }

    public void setReportHistoricalTombstones(boolean p0) {
        reportHistoricalTombstones = p0;
        return;
    }

    public void setStartupCrashFlushTimeoutMillis(long p0) {
        startupCrashFlushTimeoutMillis = p0;
        return;
    }

    public void setTombstoneEnabled(boolean p0) {
        enableTombstone = p0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.SentryInitProvider
// ============================================================
package io.sentry.android.core;

public final class SentryInitProvider extends o0 {
    public SentryInitProvider() {
        new o0();
        return;
    }

    public final void attachInfo(Context p0, ProviderInfo p1) {
        SentryInitProvider.class.getName();
        Class.getName(..).equals(authority);
        if (if-nez(String.equals(..))) goto L_12;
        ContentProvider.attachInfo(p0, p1);
        return;
      L_12:
        ra0.p("An applicationId is required to fulfill the manifest placeholder.");
        return;
    }

    public final String getType(Uri p0) {
        return 0;
    }

    public final boolean onCreate() {
        d.d(this);
        new v(3);
        ContentProvider.getContext();
        if (if-nez(ContentProvider.getContext(..))) goto L_1d;
        new v(..).f(SentryLevel.FATAL, "App. Context from ContentProvider is null", v4);
        d.e(this);
        return 0;
      L_1d:
        j0.c.b(SentryLevel.FATAL);
        if (if-eqz(b92.b(..))) goto L_2b;
      L_2b:
      L_2c:
        if (if-eqz(0)) goto L_37;
        j0.i(0, new v(..), "io.sentry.auto-init", 1);
      L_37:
      L_39:
        new v(..).d(SentryLevel.ERROR, "Failed to read auto-init from android manifest metadata.", 1);
      L_41:
        if (if-eqz(1)) goto L_99;
        SentryLevel.FATAL.getPackageName();
        Context.getPackageName(..).endsWith(".test");
        if (if-eqz(String.endsWith(..))) goto L_84;
        SentryLevel.FATAL.getSystemService("activity");
        Context.getSystemService(..).getAppTasks();
        ActivityManager.getAppTasks(..).iterator();
      L_5f:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_84;
        List.iterator(..).next();
        Iterator.next(..).getTaskInfo();
        baseIntent.getComponent();
        if (if-eqz(Intent.getComponent(..))) goto L_5f;
        Intent.getComponent(..).getClassName();
        ComponentName.getClassName(..).equals("androidx.compose.ui.tooling.PreviewActivity");
        if (if-eqz(String.equals(..))) goto L_5f;
      L_84:
        if (if-nez(1)) goto L_99;
        new l(15);
        y0.b(SentryLevel.FATAL, new v(..), new l(..));
        x4.d();
        x4.d(..).a("AutoInit");
      L_99:
        d.e(this);
        return 1;
    }

    public final void shutdown() {
        y3.d();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.SentryPerformanceProvider
// ============================================================
package io.sentry.android.core;

public final class SentryPerformanceProvider extends o0 {
    public static final long w;
    public Application e;
    public final r0 i;
    public final h0 v;

    static <clinit>() {
        SystemClock.uptimeMillis();
        w = SystemClock.uptimeMillis(..);
        return;
    }

    public SentryPerformanceProvider() {
        new o0();
        new ReentrantLock();
        new v(3);
        i = new v(..);
        new h0(new v(..));
        v = new h0(..);
        return;
    }

    public SentryPerformanceProvider(r0 p0, h0 p1) {
        new o0();
        new ReentrantLock();
        i = p0;
        v = p1;
        return;
    }

    public final void a(Context p0, z3 p1, d p2) {
        if (if-nez(M)) goto L_11;
        i.f(SentryLevel.DEBUG, "App start profiling was not sampled. It will not start.", p1);
        return;
      L_11:
        Context.getApplicationContext();
        new n(Context.getApplicationContext(..), i, v);
        new t4();
        new h(v, new n(..), i, w, L, new t4(..));
        L = 0;
        M = new h(..);
        i.f(SentryLevel.DEBUG, "App start continuous profiling started.", p2);
        v5.empty();
        if (if-eqz(M)) goto L_47;
      L_47:
      L_49:
        Double.valueOf(0L, 0);
        v5.setProfileSessionSampleRate(Double.valueOf(..));
        new m6(v5.empty(..));
        new h(..).b(P, new m6(..));
        return;
    }

    public final void attachInfo(Context p0, ProviderInfo p1) {
        SentryPerformanceProvider.class.getName();
        Class.getName(..).equals(authority);
        if (if-nez(String.equals(..))) goto L_12;
        ContentProvider.attachInfo(p0, p1);
        return;
      L_12:
        ra0.p("An applicationId is required to fulfill the manifest placeholder.");
        return;
    }

    public final void b(Context p0, z3 p1, d p2) {
        Boolean.valueOf(i);
        Boolean.valueOf(d);
        new n6(Boolean.valueOf(..), v, 0, Boolean.valueOf(..), e);
        N = new n6(..);
        d.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_5d;
        if (if-nez(i)) goto L_2c;
      L_2c:
        new n(p0, i, v);
        new t4();
        new w(p0, v, new n(..), i, w, A, L, new t4(..));
        M = 0;
        L = new w(..);
        i.f(SentryLevel.DEBUG, "App start profiling started.", p2);
        new w(..).start();
        return;
      L_5d:
        i.f(SentryLevel.DEBUG, "App start profiling was not sampled. It will not start.", p2);
        return;
    }

    public final String getType(Uri p0) {
        return 0;
    }

    public final boolean onCreate() {
        d.d(this);
        d.b();
        ContentProvider.getContext();
        e.d(SentryPerformanceProvider.w, v4);
        Object.getClass();
        Process.getStartUptimeMillis();
        i.d(Process.getStartUptimeMillis(..), v4);
        if (if-eqz(i)) goto L_28;
        e = ContentProvider.getContext(..);
      L_28:
        if (if-nez(e)) goto L_2d;
      L_2d:
        d.b(..).g(e);
      L_30:
        ContentProvider.getContext();
        if (if-nez(ContentProvider.getContext(..))) goto L_44;
        i.f(SentryLevel.FATAL, "App. Context from ContentProvider is null", 0);
      L_44:
        StrictMode.getThreadPolicy();
        StrictMode.getVmPolicy();
        StrictMode.setThreadPolicy(StrictMode$ThreadPolicy.LAX);
        StrictMode.setVmPolicy(StrictMode$VmPolicy.LAX);
        Context.getCacheDir();
        new File(Context.getCacheDir(..), "sentry");
        StrictMode.setThreadPolicy(StrictMode.getThreadPolicy(..));
        StrictMode.setVmPolicy(StrictMode.getVmPolicy(..));
        new File(new File(..), "app_start_profiling_config");
        new File(..).exists();
        if (if-eqz(File.exists(..))) goto L_eb;
        new File(..).canRead();
        if (if-nez(File.canRead(..))) goto L_7c;
      L_7c:
        new FileInputStream(new File(..));
        new InputStreamReader(new FileInputStream(..));
        new BufferedReader(new InputStreamReader(..));
        v5.empty();
        new z1(v5.empty(..));
        new z1(..).e(new BufferedReader(..), z3.class);
        if (if-nez(z1.e(..))) goto L_b1;
        i.f(SentryLevel.WARNING, "Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start.", 0);
      L_a7:
        new BufferedReader(..).close();
      L_b1:
        if (if-eqz(B)) goto L_bd;
        if (if-eqz(O)) goto L_bd;
        SentryPerformanceProvider.a("Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start.", z1.e(..), SentryLevel.WARNING);
      L_bd:
        if (if-nez(A)) goto L_cb;
        i.f(SentryLevel.INFO, "Profiling is not enabled. App start profiling will not start.", 0);
      L_cb:
        if (if-eqz(N)) goto L_a7;
        SentryPerformanceProvider.b("Profiling is not enabled. App start profiling will not start.", z1.e(..), SentryLevel.INFO);
      L_d3:
        new BufferedReader(..).close();
        SentryLevel.INFO.addSuppressed("Profiling is not enabled. App start profiling will not start.");
      L_db:
        throw SentryLevel.INFO;
      L_dc:
        i.d(SentryLevel.ERROR, "Error reading app start profiling config file. ", SentryLevel.INFO);
      L_e4:
        i.d(SentryLevel.ERROR, "App start profiling config file not found. ", SentryLevel.INFO);
      L_eb:
        d.e(this);
        return 1;
        StrictMode.setThreadPolicy(z1.e(..));
        StrictMode.setVmPolicy(new BufferedReader(..));
        throw 1;
    }

    public final void shutdown() {
        d.U.a();
        d.b();
        if (if-eqz(L)) goto L_14;
        L.close();
      L_14:
        d.b();
        if (if-eqz(M)) goto L_20;
        M.a(1);
      L_20:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_24:
        AutoClosableReentrantLock.a(..).close();
        M.addSuppressed(AutoClosableReentrantLock.a(..));
      L_2c:
        throw M;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.SystemEventsBreadcrumbsIntegration
// ============================================================
package io.sentry.android.core;

public final class SystemEventsBreadcrumbsIntegration {
    public boolean A;
    public boolean B;
    public IntentFilter L;
    public HandlerThread M;
    public AtomicBoolean N;
    public AutoClosableReentrantLock O;
    public e1 P;
    public Context d;
    public f1 e;
    public SentryAndroidOptions i;
    public s3 v;
    public String[] w;

    public final void A() {
        O.a();
        B = 1;
        e = 0;
        AutoClosableReentrantLock.a(..).close();
        if (if-eqz(e)) goto L_18;
        d.unregisterReceiver(e);
      L_18:
        return;
        AutoClosableReentrantLock.a(..).close();
        d.addSuppressed(AutoClosableReentrantLock.a(..));
      L_22:
        throw d;
    }

    public final void K(v5 p0) {
        if (if-eqz(v0)) goto L_7;
      L_7:
      L_8:
        a.P(0, "SentryAndroidOptions is required");
        i = 0;
        v = s3.a;
        0.getLogger();
        i.isEnableSystemEventBreadcrumbs();
        Boolean.valueOf(SentryAndroidOptions.isEnableSystemEventBreadcrumbs(..));
        r0.f(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration enabled: %s", v1);
        i.isEnableSystemEventBreadcrumbs();
        if (if-eqz(SentryAndroidOptions.isEnableSystemEventBreadcrumbs(..))) goto L_46;
        d0.w.e(this);
        j0.h();
        if (if-eqz(j0.h(..))) goto L_46;
        SystemEventsBreadcrumbsIntegration.e(v, i);
      L_46:
        return;
    }

    public final void close() {
        O.a();
        A = 1;
        L = 0;
        if (if-eqz(M)) goto L_18;
        M.quit();
      L_18:
        M = 0;
        AutoClosableReentrantLock.a(..).close();
        d0.w.w(this);
        SystemEventsBreadcrumbsIntegration.w();
        if (if-eqz(i)) goto L_37;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration removed.", 0);
      L_37:
        return;
      L_38:
        SentryLevel.DEBUG.close();
        Throwable.addSuppressed(SentryLevel.DEBUG);
      L_40:
        throw v5.getLogger(..);
    }

    public final void e(s3 p0, SentryAndroidOptions p1) {
        p1.isEnableSystemEventBreadcrumbs();
        if (if-nez(SentryAndroidOptions.isEnableSystemEventBreadcrumbs(..))) goto L_7;
      L_7:
        if (if-nez(A)) goto L_39;
        if (if-nez(B)) goto L_39;
        if (if-eqz(e)) goto L_14;
      L_14:
        p1.getExecutorService();
        new x0(3);
        e = this;
        v = p0;
        i = p1;
        VarHandle.storeStoreFence();
        b1.submit(new x0(..));
        return;
        p1.getLogger();
        r0.f(SentryLevel.WARNING, "Failed to start SystemEventsBreadcrumbsIntegration on executor thread.", 0);
      L_39:
        return;
    }

    public final void g() {
        if (if-eqz(v)) goto L_13;
        if (if-nez(i)) goto L_9;
      L_9:
        B = 0;
        SystemEventsBreadcrumbsIntegration.e(v, i);
      L_13:
        return;
    }

    public final void p() {
        SystemEventsBreadcrumbsIntegration.w();
        return;
    }

    public final void w() {
        if (if-nez(i)) goto L_5;
        return;
      L_5:
        i.getExecutorService();
        new a(7);
        e = this;
        VarHandle.storeStoreFence();
        b1.submit(new a(..));
        return;
        SystemEventsBreadcrumbsIntegration.A();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.TombstoneIntegration
// ============================================================
package io.sentry.android.core;

public class TombstoneIntegration {
    public Context d;
    public d e;
    public SentryAndroidOptions i;

    public final void K(v5 p0) {
        if (if-eqz(v0)) goto L_8;
      L_8:
      L_9:
        a.P(0, "SentryAndroidOptions is required");
        i = 0;
        0.getLogger();
        i.isTombstoneEnabled();
        Boolean.valueOf(SentryAndroidOptions.isTombstoneEnabled(..));
        r0.f(SentryLevel.DEBUG, "TombstoneIntegration enabled: %s", v2);
        i.isTombstoneEnabled();
        if (if-eqz(SentryAndroidOptions.isTombstoneEnabled(..))) goto L_86;
        i.getCacheDirPath();
        if (if-nez(v5.getCacheDirPath(..))) goto L_4a;
        i.getLogger();
        r0.f(SentryLevel.INFO, "Cache dir is not set, unable to process Tombstones", 0);
        return;
      L_4a:
        SentryLevel.INFO.getExecutorService();
        new z(1);
        b = i;
        VarHandle.storeStoreFence();
        new g0(d, i, e, new z(..));
        b1.submit(new g0(..));
        SentryLevel.INFO.getLogger();
        r0.d(SentryLevel.DEBUG, "Failed to start tombstone processor.", e);
      L_74:
        SentryLevel.INFO.getLogger();
        r0.f(SentryLevel.DEBUG, "TombstoneIntegration installed.", 0);
        a.a("Tombstone");
      L_86:
        return;
    }

    public final void close() {
        if (if-eqz(i)) goto L_12;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "TombstoneIntegration removed.", 0);
      L_12:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.UserInteractionIntegration
// ============================================================
package io.sentry.android.core;

public final class UserInteractionIntegration {
    public Application d;
    public s3 e;
    public SentryAndroidOptions i;
    public boolean v;
    public boolean w;

    public final void K(v5 p0) {
        if (if-eqz(v0)) goto L_9;
      L_9:
      L_a:
        a.P(0, "SentryAndroidOptions is required");
        i = 0;
        e = s3.a;
        0.isEnableUserInteractionBreadcrumbs();
        if (if-nez(v5.isEnableUserInteractionBreadcrumbs(..))) goto L_27;
        i.isEnableUserInteractionTracing();
        if (if-eqz(v5.isEnableUserInteractionTracing(..))) goto L_25;
      L_25:
      L_27:
      L_28:
        i.getLogger();
        Boolean.valueOf(1);
        r0.f(SentryLevel.DEBUG, "UserInteractionIntegration enabled: %s", v5);
        if (if-eqz(1)) goto L_91;
        if (if-eqz(v)) goto L_84;
        d.registerActivityLifecycleCallbacks(this);
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "UserInteractionIntegration installed.", 0);
        a.a("UserInteraction");
        if (if-eqz(w)) goto L_91;
        if (if-eqz(a)) goto L_6d;
        a.get();
      L_6d:
        if (if-eqz(Reference.get(..))) goto L_91;
        Reference.get(..).getLifecycle();
        ec3.getLifecycle(..).getCurrentState();
        if (if-ne(Lifecycle.getCurrentState(..), Lifecycle$State.w)) goto L_91;
        UserInteractionIntegration.e(Reference.get(..));
        return;
      L_84:
        Lifecycle.getCurrentState(..).getLogger();
        r0.f(SentryLevel.INFO, "androidx.core is not available, UserInteractionIntegration won't be installed", Reference.get(..));
      L_91:
        return;
    }

    public final void close() {
        d.unregisterActivityLifecycleCallbacks(this);
        if (if-eqz(i)) goto L_17;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "UserInteractionIntegration removed.", 0);
      L_17:
        return;
    }

    public final void e(Activity p0) {
        p0.getWindow();
        if (if-nez(Activity.getWindow(..))) goto L_19;
        if (if-eqz(i)) goto L_64;
        i.getLogger();
        r0.f(SentryLevel.INFO, "Window was null in startTracking", 0);
        return;
      L_19:
        if (if-eqz(e)) goto L_64;
        if (if-eqz(i)) goto L_64;
        0.getCallback();
        if (if-nez(Window.getCallback(..))) goto L_2c;
        new Object();
      L_2c:
        if (if-eqz(v2)) goto L_31;
      L_31:
        new e(SentryLevel.INFO, e, i);
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new GestureDetectorCompat(SentryLevel.INFO, new e(..), new Handler(..));
        new Object();
        new h(new Object(..));
        e = new Object(..);
        i = new e(..);
        w = i;
        v = new GestureDetectorCompat(..);
        A = new Object(..);
        VarHandle.storeStoreFence();
        0.setCallback(new h(..));
      L_64:
        return;
    }

    public final void onActivityCreated(Activity p0, Bundle p1) {
        return;
    }

    public final void onActivityDestroyed(Activity p0) {
        return;
    }

    public final void onActivityPaused(Activity p0) {
        p0.getWindow();
        if (if-nez(Activity.getWindow(..))) goto L_19;
        if (if-eqz(i)) goto L_38;
        i.getLogger();
        r0.f(SentryLevel.INFO, "Window was null in stopTracking", 0);
        return;
      L_19:
        SentryLevel.INFO.getCallback();
        if (if-eqz(0)) goto L_38;
        i.d(SpanStatus.CANCELLED);
        if (if-eqz(i)) goto L_35;
        SentryLevel.INFO.setCallback(0);
        return;
      L_35:
        SentryLevel.INFO.setCallback(0);
      L_38:
        return;
    }

    public final void onActivityResumed(Activity p0) {
        UserInteractionIntegration.e(p0);
        return;
    }

    public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        return;
    }

    public final void onActivityStarted(Activity p0) {
        return;
    }

    public final void onActivityStopped(Activity p0) {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.ViewHierarchyEventProcessor
// ============================================================
package io.sentry.android.core;

public final class ViewHierarchyEventProcessor {
    public SentryAndroidOptions d;
    public hg1 e;

    public static void a(View p0, h0 p1, List p2) {
        if (if-nez(v0)) goto L_5;
      L_5:
        p2.iterator();
      L_9:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_51;
        List.iterator(..).next();
        Iterator.next(..).getClass();
        if (if-nez(v2)) goto L_1d;
      L_1d:
        if (if-nez(b)) goto L_42;
        c.a();
        if (if-nez(b)) goto L_37;
        new a(a);
        b = new a(..);
      L_37:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
      L_3c:
        throw p0;
        vy4.l(AutoClosableReentrantLock.a(..), p0);
        throw p1;
      L_42:
        p0.getRoot();
        b.getClass();
        ComposeViewHierarchyExporter.a(b, p1, Owner.getRoot(..));
        return;
      L_51:
        Owner.getRoot(..).getChildCount();
        if (if-nez(ViewGroup.getChildCount(..))) goto L_5a;
      L_59:
        return;
      L_5a:
        new ArrayList(ViewGroup.getChildCount(..));
      L_60:
        if (if-ge(0, ViewGroup.getChildCount(..))) goto L_75;
        Owner.getRoot(..).getChildAt(0);
        if (if-eqz(ViewGroup.getChildAt(..))) goto L_72;
        ViewHierarchyEventProcessor.b(ViewGroup.getChildAt(..));
        new ArrayList(..).add(ViewHierarchyEventProcessor.b(..));
        ViewHierarchyEventProcessor.a(ViewGroup.getChildAt(..), ViewHierarchyEventProcessor.b(..), b);
      L_72:
      L_75:
        O = new ArrayList(..);
        return;
    }

    public static h0 b(View p0) {
        new Object();
        a.u(p0);
        e = a.u(..);
        g.b(p0);
        i = g.b(..);
        p0.getX();
        Double.valueOf(View.getX(..), v2);
        B = Double.valueOf(..);
        p0.getY();
        Double.valueOf(View.getY(..), v2);
        L = Double.valueOf(..);
        p0.getWidth();
        Double.valueOf(View.getWidth(..), v2);
        w = Double.valueOf(..);
        p0.getHeight();
        Double.valueOf(View.getHeight(..), v2);
        A = Double.valueOf(..);
        p0.getAlpha();
        Double.valueOf(View.getAlpha(..), v2);
        N = Double.valueOf(..);
        p0.getVisibility();
        if (if-eqz(View.getVisibility(..))) goto L_60;
        if (if-eq(View.getVisibility(..), 4)) goto L_5b;
        if (if-eq(View.getVisibility(..), 8)) goto L_56;
      L_56:
        M = "gone";
      L_5b:
        M = "invisible";
      L_60:
        M = "visible";
      L_64:
        return new Object(..);
    }

    public final c0 A(c0 p0, f0 p1) {
        return p0;
    }

    public final q4 w(q4 p0, f0 p1) {
        p0.f();
        if (if-nez(q4.f(..))) goto L_a;
      L_a:
        d.isAttachViewHierarchy();
        if (if-nez(SentryAndroidOptions.isAttachViewHierarchy(..))) goto L_1f;
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "attachViewHierarchy is disabled.", SentryAndroidOptions.isAttachViewHierarchy(..));
        return p0;
      L_1f:
        a.E(SentryLevel.DEBUG);
        if (if-eqz(a.E(..))) goto L_27;
      L_27:
        e.a();
        "attachViewHierarchy is disabled.".getBeforeViewHierarchyCaptureCallback();
        if (if-eqz(SentryAndroidOptions.getBeforeViewHierarchyCaptureCallback(..))) goto L_3b;
        ApplicationExtensionsKt.f(p0, SentryLevel.DEBUG, hg1.a(..));
        if (if-nez(ApplicationExtensionsKt.f(..))) goto L_3f;
      L_3b:
        if (if-eqz(ApplicationExtensionsKt.f(..))) goto L_3f;
      L_3f:
        if (if-eqz(a)) goto L_4f;
        a.get();
      L_4f:
      L_50:
        "attachViewHierarchy is disabled.".getViewHierarchyExporters();
        "attachViewHierarchy is disabled.".getThreadChecker();
        "attachViewHierarchy is disabled.".getLogger();
        if (if-nez(0)) goto L_6a;
        r0.f(SentryLevel.INFO, "Missing activity for view hierarchy snapshot.", 0);
      L_67:
      L_6a:
        SentryLevel.INFO.getWindow();
        if (if-nez(Activity.getWindow(..))) goto L_7a;
        r0.f(SentryLevel.INFO, "Missing window for view hierarchy snapshot.", 0);
      L_7a:
        Activity.getWindow(..).peekDecorView();
        if (if-nez(Window.peekDecorView(..))) goto L_8a;
        r0.f(SentryLevel.INFO, "Missing decor view for view hierarchy snapshot.", 0);
      L_8a:
        a.a();
        if (if-eqz(a.a(..))) goto L_a8;
        new ArrayList(1);
        new g0("android_view_system", new ArrayList(..));
        ViewHierarchyEventProcessor.b(Window.peekDecorView(..));
        new ArrayList(..).add(ViewHierarchyEventProcessor.b(..));
        ViewHierarchyEventProcessor.a(Window.peekDecorView(..), ViewHierarchyEventProcessor.b(..), "Missing decor view for view hierarchy snapshot.");
      L_a8:
        new CountDownLatch(ViewHierarchyEventProcessor.b(..));
        new AtomicReference(0);
        new x00(4);
        e = new AtomicReference(..);
        i = Window.peekDecorView(..);
        v = "Missing decor view for view hierarchy snapshot.";
        w = new CountDownLatch(..);
        A = v5.getLogger(..);
        VarHandle.storeStoreFence();
        new ArrayList(..).runOnUiThread(new x00(..));
        new CountDownLatch(..).await(1000L, new x00(..), TimeUnit.MILLISECONDS);
        if (if-eqz(CountDownLatch.await(..))) goto L_67;
        new AtomicReference(..).get();
        r0.d(SentryLevel.ERROR, "Failed to process view hierarchy.", AtomicReference.get(..));
      L_e3:
        if (if-eqz(SentryLevel.ERROR)) goto L_101;
        new Object();
        a = 0;
        b = SentryLevel.ERROR;
        c = 0;
        d = "view-hierarchy.json";
        e = "application/json";
        f = "event.view_hierarchy";
        VarHandle.storeStoreFence();
        e = new Object(..);
      L_101:
        return p0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_466 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_466
package io.sentry.android.core;

public final class AppClass_466 /* orig: a */ {
    public final int d;
    public c e;
    public Activity i;

    public a(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        a.a();
        c.iterator();
      L_1b:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_30;
        ArrayList.iterator(..).next();
        Iterator.next(..).get();
        if (if-ne(Reference.get(..), i)) goto L_1b;
        c.remove(Iterator.next(..));
      L_30:
        i.getWindow();
        Activity.getWindow(..).removeOnFrameMetricsAvailableListener(d);
        return;
        a.a();
        a.getClass();
        if (if-nez(tt3.f)) goto L_6a;
        new HandlerThread("FrameMetricsAggregator");
        f = new HandlerThread(..);
        new HandlerThread(..).start();
        tt3.f.getLooper();
        new Handler(HandlerThread.getLooper(..));
        g = new Handler(..);
      L_6a:
      L_6b:
        if (if-gt(0, 8)) goto L_88;
        if (if-nez(Iterator.next(..))) goto L_85;
        if (if-eqz(a)) goto L_85;
        new SparseIntArray();
      L_85:
      L_88:
        i.getWindow();
        Activity.getWindow(..).addOnFrameMetricsAvailableListener(d, tt3.g);
        new WeakReference(i);
        c.add(new WeakReference(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_467 (orig: a0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_467
package io.sentry.android.core;

public final class AppClass_467 /* orig: a0 */ {
    public AnrV2Integration$ParseResult$Type a;
    public byte[] b;
    public ArrayList c;
    public ArrayList d;

    public a0(AnrV2Integration$ParseResult$Type p0) {
        new Object();
        a = p0;
        b = 0;
        c = 0;
        d = 0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_468 (orig: a1)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_468
package io.sentry.android.core;

public abstract class AppClass_468 /* orig: a1 */ {
}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_469 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_469
package io.sentry.android.core;

public final class AppClass_469 /* orig: b */ {
    public final int a;
    public final int b;
    public final int c;

    public b(int p0, int p1, int p2) {
        new Object();
        a = p0;
        b = p1;
        c = p2;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_470 (orig: b0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_470
package io.sentry.android.core;

public abstract class AppClass_470 /* orig: b0 */ {
    public abstract void g() {
        // native or abstract
    }

    public abstract void p() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_471 (orig: b1)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_471
package io.sentry.android.core;

public final class AppClass_471 /* orig: b1 */ {
    public final int d;

    public b1(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p0.lastModified();
        p1.lastModified();
        Long.compare(File.lastModified(..), p0, File.lastModified(..), v1);
        return Long.compare(..);
        if (if-ne(p0, p1)) goto L_1e;
      L_1e:
        p0.z();
        p1.z();
        f1.z(..).b(f1.z(..));
        if (if-eqz(g4.b(..))) goto L_2d;
      L_2d:
        p0.v();
        e.toString();
        p1.v();
        e.toString();
        k6.toString(..).compareTo(k6.toString(..));
      L_45:
        return String.compareTo(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_472 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_472
package io.sentry.android.core;

public final class AppClass_472 /* orig: c */ {
    public e a;
    public SentryAndroidOptions b;
    public ConcurrentHashMap c;
    public WeakHashMap d;
    public k0 e;
    public AutoClosableReentrantLock f;
    public e g;

    public final void a(Activity p0) {
        f.a();
        c.c();
        if (if-nez(c.c(..))) goto L_10;
        AutoClosableReentrantLock.a(..).close();
        return;
      L_10:
        new a(0);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        c.d(new a(..), "FrameMetricsAggregator.add");
        c.b();
        if (if-eqz(c.b(..))) goto L_2d;
        d.put(p0, c.b(..));
      L_2d:
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        d.addSuppressed(p0);
      L_3a:
        throw d;
    }

    public final b b() {
        c.c();
        if (if-nez(c.c(..))) goto L_7;
      L_7:
        g.a();
        e.a(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_17;
      L_15:
        return 0;
      L_17:
        a.a();
        if (if-eqz(b)) goto L_51;
        if (if-lez(v1)) goto L_51;
        if (if-eqz(b)) goto L_51;
      L_32:
        b.size();
        if (if-ge(0, SparseIntArray.size(..))) goto L_4f;
        b.keyAt(0);
        b.valueAt(0);
        if (if-le(SparseIntArray.keyAt(..), 700)) goto L_47;
      L_47:
        if (if-le(SparseIntArray.keyAt(..), 16)) goto L_4c;
      L_4c:
      L_4f:
      L_51:
      L_53:
        new b(0, 0, 0);
        return new b(..);
    }

    public final boolean c() {
        g.a();
        e.a(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_1e;
        b.isEnableFramesTracking();
        if (if-eqz(SentryAndroidOptions.isEnableFramesTracking(..))) goto L_1e;
        b.isEnablePerformanceV2();
        if (if-nez(SentryAndroidOptions.isEnablePerformanceV2(..))) goto L_1e;
        return 1;
      L_1e:
        return 0;
    }

    public final void d(Runnable p0, String p1) {
        d.a.a();
        if (if-eqz(d.a(..))) goto L_c;
        p0.run();
        return;
      L_c:
        new x0(1);
        e = this;
        i = p0;
        v = p1;
        VarHandle.storeStoreFence();
        a.post(new x0(..));
        return;
        if (if-eqz(p1)) goto L_3b;
        b.getLogger();
        "Failed to execute ".concat(p1);
        r0.f(SentryLevel.WARNING, String.concat(..), 0);
      L_3b:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_473 (orig: c0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_473
package io.sentry.android.core;

public final class AppClass_473 /* orig: c0 */ {
    public List d;
    public d0 e;

    public final void onStart(ec3 p0) {
        v = Boolean.FALSE;
        d.iterator();
      L_e:
        CopyOnWriteArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1e;
        CopyOnWriteArrayList.iterator(..).next();
        Iterator.next(..).g();
      L_1e:
        return;
    }

    public final void onStop(ec3 p0) {
        v = Boolean.TRUE;
        d.iterator();
      L_e:
        CopyOnWriteArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1e;
        CopyOnWriteArrayList.iterator(..).next();
        Iterator.next(..).p();
      L_1e:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_474 (orig: c1)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_474
package io.sentry.android.core;

public final class AppClass_474 /* orig: c1 */ {
    public final boolean A;
    public final long B;
    public final long d;
    public final long e;
    public final long i;
    public final long v;
    public final boolean w;

    public c1(long p0) {
        new c1(p0, v2, p0, v4, 0L, v6, 0L, v8, 0, 0, 0L, v12);
        return;
    }

    public c1(long p0, long p1, long p2, long p3, boolean p4, boolean p5, long p6) {
        new Object();
        d = p0;
        e = p1;
        i = p2;
        v = p3;
        w = p4;
        A = p5;
        B = p6;
        return;
    }

    public final int compareTo(Object p0) {
        Long.compare(e, v1, e, p0);
        return Long.compare(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_475 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_475
package io.sentry.android.core;

public final class AppClass_475 /* orig: d */ {
    public final int d;
    public ActivityLifecycleIntegration e;
    public f1 i;
    public f1 v;

    public d(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        e.getClass();
        ActivityLifecycleIntegration.g(i, v);
        return;
        e.A(i, v);
        return;
        e.A(i, v);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_476 (orig: d0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_476
package io.sentry.android.core;

public final class AppClass_476 /* orig: d0 */ {
    public static final d0 w;
    public AutoClosableReentrantLock d;
    public c0 e;
    public k0 i;
    public Boolean v;

    static <clinit>() {
        new Object();
        new ReentrantLock();
        d = new ReentrantLock(..);
        new k0();
        i = new k0(..);
        v = 0;
        VarHandle.storeStoreFence();
        w = new Object(..);
        return;
    }

    public final void A() {
        if (if-nez(e)) goto L_5;
      L_5:
        d.a();
        d.clear();
        e = 0;
        AutoClosableReentrantLock.a(..).close();
        d.a.a();
        if (if-eqz(d.a(..))) goto L_2e;
        if (if-eqz(e)) goto L_2d;
        A.removeObserver(e);
      L_2d:
        return;
      L_2e:
        new a(6);
        e = e;
        VarHandle.storeStoreFence();
        a.post(new a(..));
        return;
        new a(..).close();
        a.addSuppressed(new a(..));
      L_4c:
        throw a;
    }

    public final void close() {
        d0.A();
        return;
    }

    public final void e(b0 p0) {
        d.a();
        d0.p(i2.d);
        if (if-eqz(e)) goto L_1b;
        d.add(p0);
      L_1b:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_1f:
        AutoClosableReentrantLock.a(..).close();
        d.addSuppressed(p0);
      L_27:
        throw d;
    }

    public final void g(r0 p0) {
        if (if-eqz(e)) goto L_17;
        A.addObserver(e);
        return;
        e = 0;
        p0.d(SentryLevel.ERROR, "AppState failed to get Lifecycle and could not install lifecycle observer.", e);
      L_17:
        return;
    }

    public final void p(r0 p0) {
        if (if-eqz(e)) goto L_5;
      L_5:
        new Object();
        e = this;
        new AppState$LifecycleObserver$1(new Object(..));
        d = new AppState$LifecycleObserver$1(..);
        VarHandle.storeStoreFence();
        e = new Object(..);
        d.a.a();
        if (if-eqz(d.a(..))) goto L_28;
        d0.g(p0);
        return;
      L_28:
        new q3(3);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        a.post(new q3(..));
        return;
      L_3f:
        p0.d(SentryLevel.ERROR, "AppState could not register lifecycle observer", a);
        p0.f(SentryLevel.WARNING, "androidx.lifecycle is not available, some features might not be properly working,e.g. Session Tracking, Network and System Events breadcrumbs, etc.", 0);
      L_51:
        return;
    }

    public final void w(b0 p0) {
        d.a();
        if (if-eqz(e)) goto L_16;
        d.remove(p0);
      L_16:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_1a:
        AutoClosableReentrantLock.a(..).close();
        d.addSuppressed(p0);
      L_22:
        throw d;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_477 (orig: d1)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_477
package io.sentry.android.core;

public final class AppClass_477 /* orig: d1 */ {
    public static final f5 h;
    public boolean a;
    public AutoClosableReentrantLock b;
    public n c;
    public String d;
    public TreeSet e;
    public ConcurrentSkipListSet f;
    public long g;

    static <clinit>() {
        new Date(0L, v3);
        new f5(new Date(..), 0L, v3);
        h = new f5(..);
        return;
    }

    public static long g(g4 p0) {
        if (if-eqz(v0)) goto L_b;
        p0.c(d1.h);
        return g4.c(..);
      L_b:
        System.currentTimeMillis();
        p0.e();
        System.nanoTime();
        return System.nanoTime(..);
    }

    public final void c(long p0, long p1, long p2, long p3, boolean p4, boolean p5, float p6) {
        f.size();
        if (if-le(ConcurrentSkipListSet.size(..), 3600)) goto L_d;
      L_d:
        g = Color(0x41CDCD65);
        if (if-nez(p4)) goto L_1f;
        if (if-eqz(p5)) goto L_1e;
      L_1e:
        return;
      L_1f:
        new c1(p0, v6, p1, v8, p2, v10, p3, v12, p4, p5, Color(0x41CDCD65), v16);
        f.add(new c1(..));
        return;
    }

    public final void d() {
        b.a();
        if (if-eqz(d)) goto L_17;
        c.a(d);
        d = 0;
      L_17:
        f.clear();
        e.clear();
        AutoClosableReentrantLock.a(..).close();
        return;
      L_25:
        AutoClosableReentrantLock.a(..).close();
        e.addSuppressed(AutoClosableReentrantLock.a(..));
      L_2d:
        throw e;
    }

    public final void e(f1 p0) {
        if (if-nez(a)) goto L_f;
        return;
      L_f:
        if (if-eqz(a)) goto L_14;
        return;
      L_14:
        if (if-eqz(a)) goto L_19;
        return;
      L_19:
        b.a();
        e.contains(p0);
        if (if-nez(TreeSet.contains(..))) goto L_27;
        AutoClosableReentrantLock.a(..).close();
        return;
      L_27:
        AutoClosableReentrantLock.a(..).close();
        b.a();
        e.remove(p0);
        if (if-nez(TreeSet.remove(..))) goto L_3d;
      L_34:
        AutoClosableReentrantLock.a(..).close();
      L_3d:
        p0.w();
        if (if-nez(f1.w(..))) goto L_44;
      L_44:
        p0.z();
        d1.g(f1.z(..));
        d1.g(f1.w(..));
        if (if-gtz(f1.w(..))) goto L_59;
      L_59:
        f.isEmpty();
        if (if-nez(ConcurrentSkipListSet.isEmpty(..))) goto L_13e;
        new c1(d1.g(..), v8);
        f.tailSet(new c1(..));
        ConcurrentSkipListSet.tailSet(..).iterator();
      L_7f:
        NavigableSet.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_138;
        NavigableSet.iterator(..).next();
        if (if-lez(v16)) goto L_a7;
      L_a3:
      L_a7:
        if (if-ltz(g)) goto L_cf;
        if (if-gtz(g)) goto L_cf;
        if (if-eqz(A)) goto L_be;
      L_be:
        if (if-eqz(w)) goto L_c4;
      L_c4:
      L_cf:
        if (if-lez(w)) goto L_d7;
        if (if-ltz(w)) goto L_df;
      L_d7:
        if (if-lez(w)) goto L_c4;
        if (if-gez(w)) goto L_c4;
      L_df:
        Math.max(0L, NavigableSet.iterator(..), w, A);
        Math.max(0L, NavigableSet.iterator(..), Math.max(..), A);
        Math.min(0L, NavigableSet.iterator(..), v11, v12);
        Math.max(d1.g(..), v8, d, A);
        Math.min(d1.g(..), v10, i, e);
        if (if-lez(Math.max(..))) goto L_109;
      L_109:
      L_10b:
        if (if-lez(A)) goto L_112;
      L_112:
      L_114:
        if (if-eqz(0)) goto L_11d;
      L_11d:
        if (if-eqz(0)) goto L_128;
      L_125:
      L_128:
      L_138:
      L_13e:
      L_14e:
        if (if-eqz(N)) goto L_169;
        if (if-eqz(O)) goto L_169;
        O.get(N);
        if (if-eqz(Field.get(..))) goto L_169;
        Field.get(..).longValue();
      L_169:
      L_16a:
        if (if-eqz(-1L)) goto L_1b7;
        Math.max(0L, -1L, d1.g(..), v10);
        if (if-lez(-1L)) goto L_17c;
      L_17c:
      L_17e:
        if (if-eqz(0)) goto L_19f;
        if (if-lez(0)) goto L_187;
      L_187:
      L_189:
        Math.max(0L, v10, 0L, -1L);
        if (if-eqz(0)) goto L_19a;
      L_19a:
      L_19f:
      L_1a1:
        if (if-lez(0)) goto L_1b5;
        Math.ceil(0, Math.max(..));
      L_1b5:
      L_1b7:
        Integer.valueOf(b);
        f1.r(Integer.valueOf(..), "frames.total");
        Integer.valueOf(0);
        f1.r(Integer.valueOf(..), "frames.slow");
        Integer.valueOf(0);
        f1.r(Integer.valueOf(..), "frames.frozen");
        Double.valueOf(Math.ceil(..), Math.max(..));
        f1.r(Double.valueOf(..), "frames.delay");
        if (if-eqz("frames.delay")) goto L_20c;
        Integer.valueOf(b);
        f1.m(Integer.valueOf(..), "frames_total");
        Integer.valueOf(0);
        f1.m(Integer.valueOf(..), "frames_slow");
        Integer.valueOf(0);
        f1.m(Integer.valueOf(..), "frames_frozen");
        Double.valueOf(Math.ceil(..), Math.max(..));
        f1.m(Double.valueOf(..), "frames_delay");
      L_20c:
        AutoClosableReentrantLock.a(..).close();
      L_20f:
        b.a();
        e.isEmpty();
        if (if-eqz(TreeSet.isEmpty(..))) goto L_220;
        d1.d();
      L_220:
        e.first();
        TreeSet.first(..).z();
        d1.g(f1.z(..));
        new c1(d1.g(..), Math.max(..));
        ConcurrentSkipListSet.headSet(new c1(..));
        ConcurrentSkipListSet.headSet(..).clear();
      L_23a:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_23e:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(ConcurrentSkipListSet.headSet(..));
      L_246:
        throw this;
      L_247:
        AutoClosableReentrantLock.a(..).close();
        AutoClosableReentrantLock.a(..).addSuppressed(ConcurrentSkipListSet.headSet(..));
      L_24f:
        throw AutoClosableReentrantLock.a(..);
        Math.max(..).close();
        ConcurrentSkipListSet.headSet(..).addSuppressed(ConcurrentSkipListSet.headSet(..));
      L_25a:
        throw ConcurrentSkipListSet.headSet(..);
    }

    public final void f(f1 p0) {
        if (if-nez(a)) goto L_5;
      L_5:
        if (if-eqz(a)) goto L_a;
      L_a:
        if (if-eqz(a)) goto L_f;
      L_e:
        return;
      L_f:
        b.a();
        e.add(p0);
        if (if-nez(d)) goto L_38;
        if (if-nez(B)) goto L_26;
      L_26:
        a.t();
        A.put(a.t(..), this);
        0.b();
      L_33:
        d = a.t(..);
      L_38:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_3c:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(a.t(..));
      L_44:
        throw this;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_478 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_478
package io.sentry.android.core;

public final class AppClass_478 /* orig: e */ {
    public final int d;
    public Object e;

    public e(int p0) {
        d = p0;
        new Object();
        return;
    }

    public void a(k p0) {
        new k(1);
        e.D(new k(..));
        return;
    }

    public Object c() {
        i.f(e, "androidx.core.app.FrameMetricsAggregator");
        Boolean.valueOf(i.f(..));
        return Boolean.valueOf(..);
        a.b(a, ".scope-cache");
        if (if-nez(a.b(..))) goto L_34;
        a.getLogger();
        r0.f(SentryLevel.INFO, "Cache dir is not set, cannot store in scope cache", 0);
        new Object();
      L_34:
        new File(0, "breadcrumbs.json");
        new q47(new File(..));
        SentryLevel.INFO.getMaxBreadcrumbs();
        e = v5.getMaxBreadcrumbs(..);
        new q47(..).a();
        new File(..).delete();
        new q47(new File(..));
        q47.a(..).getMaxBreadcrumbs();
        e = v5.getMaxBreadcrumbs(..);
        new q47(..).a();
      L_5d:
        new d(5);
        b = new Object(..);
        VarHandle.storeStoreFence();
        new Object();
        new ByteArrayOutputStream();
        e = new ByteArrayOutputStream(..);
        d = q47.a(..);
        i = new d(..);
        VarHandle.storeStoreFence();
        q47.a(..).getLogger();
        r0.d(SentryLevel.ERROR, "Failed to create breadcrumbs queue", new Object(..));
        new Object();
      L_8d:
        return new Object(..);
        d.getSerializer();
        return v5.getSerializer(..);
    }

    public void f(w0 p0) {
        p0.getClass();
        e.d();
        p0.q(b.d(..));
        p0.v();
        if (if-eqz(w0.v(..))) goto L_21;
        StringsKt.b0(46, w0.v(..), w0.v(..));
      L_21:
      L_22:
        l.setValue(e, b.q, 0);
        return;
        0.getClass();
        e.d();
        0.q(b.d(..));
        return;
        0.getClass();
        b.d(..).getClass();
        Object.getClass(..).getCanonicalName();
        if (if-nez(Class.getCanonicalName(..))) goto L_51;
        b.d(..).getClass();
        Object.getClass(..).getSimpleName();
      L_51:
        0.G(Class.getSimpleName(..));
        return;
        new b6(4);
        i = Object.getClass(..);
        e = 0;
        VarHandle.storeStoreFence();
        0.K(new b6(..));
        return;
        0.C();
        if (if-eqz(w0.C(..))) goto L_79;
        w0.C(..).c();
        if (if-eqz(f6.c(..))) goto L_79;
        Object.getClass(..).set(4);
      L_79:
        return;
        d.get();
        if (if-nez(AtomicLong.get(..))) goto L_9f;
        f6.c(..).C();
        if (if-eqz(w0.C(..))) goto L_9f;
        w0.C(..).c();
        if (if-eqz(f6.c(..))) goto L_9f;
        w0.C(..).c();
        f6.c(..).getTime();
        d.set(Date.getTime(..), 4);
      L_9f:
        return;
        new b6(4);
        i = d;
        e = f6.c(..);
        VarHandle.storeStoreFence();
        f6.c(..).K(new b6(..));
        return;
    }

    public Object run() {
        s0.a(a);
        return s0.a(..);
        s0.a(d);
        return s0.a(..);
        s0.a(d);
        return s0.a(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_479 (orig: e0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_479
package io.sentry.android.core;

public final class AppClass_479 /* orig: e0 */ {
    public f0 a;

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_480 (orig: e1)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_480
package io.sentry.android.core;

public final class AppClass_480 /* orig: e1 */ {
    public Integer a;
    public Boolean b;

    public final boolean equals(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        a.q(a, a);
        if (if-eqz(a.q(..))) goto L_1e;
        a.q(b, b);
        if (if-eqz(a.q(..))) goto L_1e;
        return 1;
      L_1e:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v1);
        return Arrays.hashCode(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_481 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_481
package io.sentry.android.core;

public final class AppClass_481 /* orig: f */ {
    public Object d;
    public Object e;
    public Object i;

    public void c(h1 p0) {
        if (if-nez(p0)) goto L_12;
        e.w(i);
        return;
      L_12:
        if (if-eqz(v)) goto L_29;
        v5.getLogger();
        i.getName();
        r0.f(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", v2);
      L_29:
        return;
    }

    public void d(v5 p0) {
        i.h(p0, "timber.log.Timber");
        i.h(p0, "androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks");
        if (if-eqz(i.h(..))) goto L_2c;
        i.h(p0, "io.sentry.android.fragment.FragmentLifecycleIntegration");
        if (if-eqz(i.h(..))) goto L_2c;
      L_2c:
      L_2d:
        if (if-eqz(i.h(..))) goto L_39;
        i.h(p0, "io.sentry.android.timber.SentryTimberIntegration");
        if (if-eqz(i.h(..))) goto L_39;
      L_39:
      L_3a:
        i.h(p0, "io.sentry.android.replay.ReplayIntegration");
        i.h(p0, "io.sentry.android.distribution.DistributionIntegration");
        new h0(d);
        new Object();
        new k0();
        new Object();
        new ConcurrentHashMap();
        c = new ConcurrentHashMap(..);
        new WeakHashMap();
        d = new WeakHashMap(..);
        new ReentrantLock();
        f = new ReentrantLock(..);
        p0.getLogger();
        new e(12);
        e = v5.getLogger(..);
        VarHandle.storeStoreFence();
        new e(new e(..));
        g = new e(..);
        new l(8);
        new e(new l(..));
        a = new e(..);
        b = p0;
        e = new k0(..);
        VarHandle.storeStoreFence();
        a.P(e, "The context is required.");
        e.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_a7;
      L_a7:
      L_a8:
        p0.setLogger(d);
        new v(2);
        VarHandle.storeStoreFence();
        p0.setFatalLogger(new v(..));
        p0.setDefaultScopeType(ScopeType.CURRENT);
        p0.setOpenTelemetryMode(SentryOpenTelemetryMode.OFF);
        new z0();
        p0.setDateProvider(new z0(..));
        new Object();
        p0.setRuntimeManager(new Object(..));
        p0.getLogs();
        new v(4);
        c = new v(..);
        p0.getMetrics();
        new v(5);
        b = new v(..);
        p0.setFlushTimeoutMillis(4000L, new v(..));
        new n(e, d, new h0(..));
        p0.setFrameMetricsCollector(new n(..));
        j0.c(e, p0, new h0(..));
        p0.getRuntimeManager();
        new p(0);
        e = e;
        VarHandle.storeStoreFence();
        b.b(new p(..));
        p0.setCacheDirPath(b.b(..));
        j0.a.b(e);
        if (if-eqz(b92.b(..))) goto L_15d;
        p0.getRelease();
        if (if-nez(v5.getRelease(..))) goto L_14e;
        b92.b(..).getLongVersionCode();
        Long.toString(PackageInfo.getLongVersionCode(..), 0);
        new StringBuilder();
        new StringBuilder(..).append(packageName);
        new StringBuilder(..).append("@");
        new StringBuilder(..).append(versionName);
        new StringBuilder(..).append("+");
        new StringBuilder(..).append(Long.toString(..));
        new StringBuilder(..).toString();
        p0.setRelease(StringBuilder.toString(..));
      L_14e:
        if (if-eqz(packageName)) goto L_15d;
        packageName.startsWith("android.");
        if (if-nez(String.startsWith(..))) goto L_15d;
        p0.addInAppInclude(packageName);
      L_15d:
        p0.getDistinctId();
        if (if-nez(v5.getDistinctId(..))) goto L_188;
        p0.getRuntimeManager();
        new p(1);
        e = e;
        VarHandle.storeStoreFence();
        b.b(new p(..));
        p0.setDistinctId(b.b(..));
        p0.getLogger();
        r0.d(SentryLevel.ERROR, "Could not generate distinct Id.", b.b(..));
      L_188:
        if (if-eqz(e)) goto L_18f;
      L_18f:
        d.a();
        p0.getLogger();
        d0.w.p(v5.getLogger(..));
        AutoClosableReentrantLock.a(..).close();
      L_19f:
        r.a(e, p0, new h0(..), new Object(..), new Object(..), 0, 0, i.h(..), i.h(..));
        i.d(p0);
        p0.getLogger();
        r0.d(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", d0.w);
      L_1b5:
        d.b();
        p0.isEnablePerformanceV2();
        if (if-eqz(SentryAndroidOptions.isEnablePerformanceV2(..))) goto L_1d0;
        if (if-nez("Error in the 'OptionsConfiguration.configure' callback.")) goto L_1d0;
        Process.getStartUptimeMillis();
        i.d(Process.getStartUptimeMillis(..), "+");
      L_1d0:
        e.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_1e1;
        e.getApplicationContext();
        d.b(..).g(Context.getApplicationContext(..));
      L_1e1:
        if (if-nez(Context.getApplicationContext(..))) goto L_1ee;
        e.d(y0.a, "+");
      L_1ee:
        p0.getCacheDirPath();
        if (if-eqz(v5.getCacheDirPath(..))) goto L_218;
        p0.getEnvelopeDiskCache();
        if (if-eqz(v5.getEnvelopeDiskCache(..))) goto L_218;
        p0.getCacheDirPath();
        a.P(v5.getCacheDirPath(..), "cacheDirPath must not be null");
        p0.getMaxCacheItems();
        new c(p0, v5.getCacheDirPath(..), v5.getMaxCacheItems(..));
        N = c.d;
        VarHandle.storeStoreFence();
        p0.setEnvelopeDiskCache(new c(..));
      L_218:
        p0.getConnectionStatusProvider();
        if (if-eqz(v5.getConnectionStatusProvider(..))) goto L_26f;
        new Object();
        new ReentrantLock();
        A = new ReentrantLock(..);
        N = 0L;
        new AtomicBoolean(0);
        O = new AtomicBoolean(..);
        e.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_23d;
      L_23d:
      L_23e:
        d = e;
        e = p0;
        i = new h0(..);
        v = c.d;
        new ArrayList();
        w = new ArrayList(..);
        new a(1);
        e = new Object(..);
        VarHandle.storeStoreFence();
        new Object(..).N(new a(..));
        d0.w.e(new Object(..));
        VarHandle.storeStoreFence();
        p0.setConnectionStatusProvider(new Object(..));
      L_26f:
        p0.getCacheDirPath();
        if (if-eqz(v5.getCacheDirPath(..))) goto L_2a2;
        new Object();
        new e(11);
        e = new Object(..);
        VarHandle.storeStoreFence();
        new e(new e(..));
        b = new e(..);
        a = p0;
        VarHandle.storeStoreFence();
        p0.addScopeObserver(new Object(..));
        new Object();
        a = p0;
        VarHandle.storeStoreFence();
        p0.addOptionsObserver(new Object(..));
      L_2a2:
        new m(0);
        new HashMap();
        Collections.synchronizedMap(new HashMap(..));
        e = Collections.synchronizedMap(..);
        i = p0;
        VarHandle.storeStoreFence();
        p0.addEventProcessor(new m(..));
        new Object();
        new l(13);
        new e(new l(..));
        w = new e(..);
        e.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_2d5;
      L_2d5:
      L_2d6:
        d = e;
        e = new h0(..);
        i = p0;
        Executors.newSingleThreadExecutor();
        new j4(5);
        e = new Object(..);
        i = p0;
        VarHandle.storeStoreFence();
        ExecutorService.submit(new j4(..));
        p0.getLogger();
        r0.d(SentryLevel.WARNING, "Device info caching task rejected.", ExecutorService.submit(..));
      L_300:
        v = 0;
        ExecutorService.shutdown();
        VarHandle.storeStoreFence();
        p0.addEventProcessor(new Object(..));
        new Object();
        new ReentrantLock();
        i = new ReentrantLock(..);
        e = p0;
        d = new Object(..);
        VarHandle.storeStoreFence();
        p0.addEventProcessor(new Object(..));
        new Object();
        d = p0;
        e = new h0(..);
        new hg1(2000L, new Object(..), 3);
        i = new hg1(..);
        p0.isAttachScreenshot();
        if (if-eqz(SentryAndroidOptions.isAttachScreenshot(..))) goto L_33f;
        a.a("Screenshot");
      L_33f:
        VarHandle.storeStoreFence();
        p0.addEventProcessor(new Object(..));
        new Object();
        d = p0;
        new hg1(2000L, new Object(..), 3);
        e = new hg1(..);
        p0.isAttachViewHierarchy();
        if (if-eqz(SentryAndroidOptions.isAttachViewHierarchy(..))) goto L_35e;
        a.a("ViewHierarchy");
      L_35e:
        VarHandle.storeStoreFence();
        p0.addEventProcessor(new Object(..));
        new Object();
        new Object();
        a = new Object(..);
        VarHandle.storeStoreFence();
        Collections.singletonList(new Object(..));
        A = Collections.singletonList(..);
        e.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_380;
      L_380:
      L_381:
        d = e;
        e = p0;
        i = new h0(..);
        p0.findPersistingScopeObserver();
        w = v5.findPersistingScopeObserver(..);
        new s(p0);
        new r4(new s(..));
        v = new r4(..);
        VarHandle.storeStoreFence();
        p0.addEventProcessor(new Object(..));
        p0.getTransportGate();
        if (if-eqz(v5.getTransportGate(..))) goto L_3b4;
        new Object();
        a = p0;
        VarHandle.storeStoreFence();
        p0.setTransportGate(new Object(..));
      L_3b4:
        d.b();
        p0.getModulesLoader();
        if (if-eqz(v5.getModulesLoader(..))) goto L_3ee;
        p0.getLogger();
        new f(v5.getLogger(..), 1);
        e.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_3d1;
      L_3d1:
      L_3d2:
        f = e;
        new a(8);
        e = new f(..);
        VarHandle.storeStoreFence();
        new Thread(new a(..));
        new Thread(..).start();
        VarHandle.storeStoreFence();
        p0.setModulesLoader(new f(..));
      L_3ee:
        p0.getDebugMetaLoader();
        if (if-eqz(v5.getDebugMetaLoader(..))) goto L_412;
        p0.getLogger();
        new c(7);
        e.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_407;
      L_407:
      L_408:
        i = e;
        e = v5.getLogger(..);
        VarHandle.storeStoreFence();
        p0.setDebugMetaLoader(new c(..));
      L_412:
        p0.getVersionDetector();
        if (if-eqz(v5.getVersionDetector(..))) goto L_428;
        new s(0);
        b = p0;
        VarHandle.storeStoreFence();
        p0.setVersionDetector(new s(..));
      L_428:
        new g5(3);
        e = p0;
        VarHandle.storeStoreFence();
        new e(new g5(..));
        i.h(p0, "androidx.compose.ui.node.Owner");
        p0.getGestureTargetLocators();
        List.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_473;
        new ArrayList(2);
        new Object();
        a = new e(..);
        VarHandle.storeStoreFence();
        new ArrayList(..).add(new Object(..));
        if (if-eqz(i.h(..))) goto L_470;
        i.h(p0, "io.sentry.compose.gestures.ComposeGestureTargetLocator");
        if (if-eqz(i.h(..))) goto L_470;
        p0.getLogger();
        new ComposeGestureTargetLocator(v5.getLogger(..));
        new ArrayList(..).add(new ComposeGestureTargetLocator(..));
      L_470:
        p0.setGestureTargetLocators(new ArrayList(..));
      L_473:
        p0.getViewHierarchyExporters();
        List.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_49c;
        if (if-eqz(i.h(..))) goto L_49c;
        i.h(p0, "io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter");
        if (if-eqz(i.h(..))) goto L_49c;
        new ArrayList(1);
        p0.getLogger();
        new ComposeViewHierarchyExporter(v5.getLogger(..));
        new ArrayList(..).add(new ComposeViewHierarchyExporter(..));
        p0.setViewHierarchyExporters(new ArrayList(..));
      L_49c:
        p0.getThreadChecker();
        if (if-eqz(v5.getThreadChecker(..))) goto L_4a9;
        p0.setThreadChecker(d.a);
      L_4a9:
        p0.getSocketTagger();
        if (if-eqz(v5.getSocketTagger(..))) goto L_4b6;
        p0.setSocketTagger(v.e);
      L_4b6:
        p0.getPerformanceCollectors();
        List.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_550;
        new Object();
        p0.addPerformanceCollector(new Object(..));
        p0.getLogger();
        new Object();
        a = 0L;
        b = 0L;
        c = 1L;
        d = 1L;
        e = Color(0x41CDCD65);
        new File("/proc/self/stat");
        f = new File(..);
        h = 0;
        Pattern.compile("[\n\t\r ]");
        i = Pattern.compile(..);
        a.P(v5.getLogger(..), "Logger is required.");
        g = v5.getLogger(..);
        VarHandle.storeStoreFence();
        p0.addPerformanceCollector(new Object(..));
        p0.isEnablePerformanceV2();
        if (if-eqz(SentryAndroidOptions.isEnablePerformanceV2(..))) goto L_550;
        p0.getFrameMetricsCollector();
        a.P(SentryAndroidOptions.getFrameMetricsCollector(..), "options.getFrameMetricsCollector is required");
        new Object();
        new ReentrantLock();
        b = new ReentrantLock(..);
        new b1(0);
        new TreeSet(new b1(..));
        e = new TreeSet(..);
        new ConcurrentSkipListSet();
        f = new ConcurrentSkipListSet(..);
        g = 16666666L;
        c = SentryAndroidOptions.getFrameMetricsCollector(..);
        p0.isEnablePerformanceV2();
        if (if-eqz(SentryAndroidOptions.isEnablePerformanceV2(..))) goto L_547;
        p0.isEnableFramesTracking();
        if (if-eqz(SentryAndroidOptions.isEnableFramesTracking(..))) goto L_547;
      L_547:
      L_548:
        a = 0;
        VarHandle.storeStoreFence();
        p0.addPerformanceCollector(new Object(..));
      L_550:
        p0.getCompositePerformanceCollector();
        if (if-eqz(v5.getCompositePerformanceCollector(..))) goto L_5cc;
        new Object();
        new ReentrantLock();
        a = new ReentrantLock(..);
        b = 0;
        new ConcurrentHashMap();
        c = new ConcurrentHashMap(..);
        new AtomicBoolean(0);
        h = new AtomicBoolean(..);
        i = 0L;
        g = p0;
        new ArrayList();
        d = new ArrayList(..);
        new ArrayList();
        e = new ArrayList(..);
        p0.getPerformanceCollectors();
        List.iterator();
      L_58f:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5b3;
        List.iterator(..).next();
        if (if-eqz(0L)) goto L_5a7;
        d.add(Iterator.next(..));
      L_5a7:
        if (if-eqz(d)) goto L_58f;
        e.add(Iterator.next(..));
      L_5b3:
        d.isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_5c4;
        e.isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_5c4;
      L_5c4:
        f = 1;
        VarHandle.storeStoreFence();
        p0.setCompositePerformanceCollector(new Object(..));
      L_5cc:
        if (if-eqz(i.h(..))) goto L_609;
        p0.getReplayController();
        g3.N();
        if (if-eqz(g3.N(..))) goto L_609;
        p0.getReplayController();
        new Object();
        new LinkedHashMap();
        Collections.synchronizedMap(new LinkedHashMap(..));
        b = Collections.synchronizedMap(..);
        p0.getBeforeBreadcrumb();
        new c(8);
        i = new Object(..);
        e = v5.getBeforeBreadcrumb(..);
        VarHandle.storeStoreFence();
        p0.setBeforeBreadcrumb(new c(..));
        VarHandle.storeStoreFence();
        g3.w(new Object(..));
      L_609:
        d.U.a();
        L = 0;
        M = 0;
        AutoClosableReentrantLock.a(..).close();
        p0.getCompositePerformanceCollector();
        p0.isProfilingEnabled();
        if (if-nez(v5.isProfilingEnabled(..))) goto L_673;
        p0.getProfilesSampleRate();
        if (if-eqz(v5.getProfilesSampleRate(..))) goto L_62b;
      L_62b:
        p0.setTransactionProfiler(f2.v);
        if (if-eqz(L)) goto L_635;
        L.close();
      L_635:
        if (if-eqz(M)) goto L_650;
        p0.setContinuousProfiler(M);
        if (if-eqz(M)) goto L_6a9;
        S.equals(u.e);
        if (if-nez(u.equals(..))) goto L_6a9;
        S.toString();
        l.f(u.toString(..));
      L_650:
        p0.getFrameMetricsCollector();
        a.P(SentryAndroidOptions.getFrameMetricsCollector(..), "options.getFrameMetricsCollector is required");
        p0.getLogger();
        p0.getProfilingTracesDirPath();
        p0.getProfilingTracesHz();
        p0.getExecutorService();
        new h(new h0(..), SentryAndroidOptions.getFrameMetricsCollector(..), v5.getLogger(..), v5.getProfilingTracesDirPath(..), v5.getProfilingTracesHz(..), v5.getExecutorService(..));
        p0.setContinuousProfiler(new h(..));
      L_673:
        p0.setContinuousProfiler(e2.d);
        if (if-eqz(M)) goto L_67e;
        M.a(1);
      L_67e:
        if (if-eqz(L)) goto L_684;
        p0.setTransactionProfiler(L);
      L_684:
        p0.getFrameMetricsCollector();
        a.P(SentryAndroidOptions.getFrameMetricsCollector(..), "options.getFrameMetricsCollector is required");
        p0.getLogger();
        p0.getProfilingTracesDirPath();
        p0.isProfilingEnabled();
        p0.getProfilingTracesHz();
        p0.getExecutorService();
        new w(u.equals(..), new h0(..), SentryAndroidOptions.getFrameMetricsCollector(..), v5.getLogger(..), v5.getProfilingTracesDirPath(..), v5.isProfilingEnabled(..), v5.getProfilingTracesHz(..), v5.getExecutorService(..));
        p0.setTransactionProfiler(new w(..));
      L_6a9:
        y0.a(p0, 0, 0);
        return;
        u.equals(..).close();
        e2.d.addSuppressed(e2.d);
      L_6b7:
        throw e2.d;
        e2.d.close();
        e2.d.addSuppressed(e2.d);
      L_6c2:
        throw e2.d;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_482 (orig: f0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_482
package io.sentry.android.core;

public final class AppClass_482 /* orig: f0 */ {
    public List A;
    public Context d;
    public SentryAndroidOptions e;
    public h0 i;
    public r4 v;
    public f w;

    public final c0 A(c0 p0, f0 p1) {
        return p0;
    }

    public final String a() {
        e.getRuntimeManager();
        new e(1);
        e = this;
        VarHandle.storeStoreFence();
        b.b(new e(..));
        return b.b(..);
        e.getLogger();
        r0.d(SentryLevel.ERROR, "Error getting installationId.", b.b(..));
        return 0;
    }

    public final Object b(v5 p0, String p1, Class p2) {
        if (if-nez(w)) goto L_6;
        return 0;
      L_6:
        0.b(p0, p1, p2);
        return f.b(..);
    }

    public final q4 w(q4 p0, f0 p1) {
        p1.b("sentry:typeCheckHint");
        if (if-nez(p1)) goto L_25;
        e.getLogger();
        r0.f(SentryLevel.WARNING, "The event is not Backfillable, but has been passed to BackfillingEventProcessor, skipping.", d);
        return p0;
      L_25:
        A.iterator();
      L_2e:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_42;
        List.iterator(..).next();
        Iterator.next(..).getClass();
        if (if-eqz(v11)) goto L_2e;
      L_42:
      L_43:
        if (if-eqz(0)) goto L_f8;
        if (if-eqz(v5.getLogger(..))) goto L_57;
        a.e();
        "anr_background".equals(a.e(..));
      L_57:
      L_58:
        if (if-nez(L)) goto L_62;
        L = "java";
      L_62:
        p0.d();
        if (if-eqz(q4.d(..))) goto L_6a;
      L_6a:
        new Object();
        b.a();
        if (if-nez(b.a(..))) goto L_7a;
        d = "HistoricalAppExitInfo";
      L_7a:
        d = "AppExitInfo";
      L_7e:
        if (if-eqz(0)) goto L_83;
      L_83:
      L_85:
        Thread.currentThread();
        new RuntimeException("ANR");
        a.P(Thread.currentThread(..), "Thread must be provided.");
        Thread.currentThread(..).getStackTrace();
        new RuntimeException(..).setStackTrace(Thread.getStackTrace(..));
        if (if-eqz(W)) goto L_a1;
      L_a1:
      L_a2:
        if (if-eqz(0)) goto L_c1;
        0.iterator();
      L_a8:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c1;
        ArrayList.iterator(..).next();
        if (if-eqz(i)) goto L_a8;
        i.equals("main");
        if (if-eqz(String.equals(..))) goto L_a8;
      L_c1:
      L_c2:
        if (if-nez(0)) goto L_d0;
        new Object();
        new Object();
        M = new Object(..);
      L_d0:
        Object.getClass();
        if (if-nez(M)) goto L_df;
        new ArrayList(0);
      L_df:
        new ArrayList(1);
        r4.c(new RuntimeException(..), new Object(..), d, d, 1);
        new ArrayList(..).add(r4.c(..));
      L_f1:
        new w1(new ArrayList(..));
        X = new w1(..);
      L_f8:
        e.g();
        n0.c(d, e);
        e.r(g);
        if (if-eqz(c.g(..))) goto L_131;
        if (if-eqz(d)) goto L_12c;
        d.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_12c;
        new StringBuilder("os_");
        d.trim();
        String.trim(..).toLowerCase(Locale.ROOT);
        new StringBuilder(..).append(String.toLowerCase(..));
        new StringBuilder(..).toString();
      L_12c:
      L_12e:
        e.k(c.g(..), "os_1");
      L_131:
        e.e();
        if (if-nez(c.e(..))) goto L_1dd;
        new Object();
        e = Build.MANUFACTURER;
        i = Build.BRAND;
        e.getLogger();
        j0.f(v5.getLogger(..));
        v = j0.f(..);
        w = Build.MODEL;
        A = Build.ID;
        B = Build.SUPPORTED_ABIS;
        e.getLogger();
        j0.g(d, v5.getLogger(..));
        if (if-eqz(j0.g(..))) goto L_16c;
        Long.valueOf(totalMem, Locale.ROOT);
        Q = Long.valueOf(..);
      L_16c:
        h0.a();
        P = h0.a(..);
        e.getLogger();
        d.getResources();
        Context.getResources(..).getDisplayMetrics();
        r0.d(SentryLevel.ERROR, "Error getting DisplayMetrics.", Resources.getDisplayMetrics(..));
      L_188:
        if (if-eqz(0)) goto L_1aa;
        Integer.valueOf(widthPixels);
        Y = Integer.valueOf(..);
        Integer.valueOf(heightPixels);
        Z = Integer.valueOf(..);
        Float.valueOf(density);
        a0 = Float.valueOf(..);
        Integer.valueOf(densityDpi);
        b0 = Integer.valueOf(..);
      L_1aa:
        if (if-nez(e0)) goto L_1b4;
        SentryLevel.WARNING.a();
        e0 = f0.a(..);
      L_1b4:
        e.c.a();
        e.a(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_1da;
        Collections.max(e.a(..));
        Collections.max(..).doubleValue();
        Double.valueOf(Integer.doubleValue(..), SentryLevel.ERROR);
        j0 = Double.valueOf(..);
        e.a(..).size();
        Integer.valueOf(ArrayList.size(..));
        i0 = Integer.valueOf(..);
      L_1da:
        e.o(new Object(..));
      L_1dd:
        b.a();
        if (if-nez(b.a(..))) goto L_1f1;
        e.getLogger();
        r0.f(SentryLevel.DEBUG, "The event is Backfillable, but should not be enriched, skipping.", d);
        return p0;
      L_1f1:
        if (if-nez(v)) goto L_201;
        SentryLevel.DEBUG.b(e, "request.json", o.class);
        v = f0.b(..);
      L_201:
        if (if-nez(M)) goto L_211;
        SentryLevel.DEBUG.b(e, "user.json", f0.class);
        M = f0.b(..);
      L_211:
        SentryLevel.DEBUG.b(e, "tags.json", Map.class);
        if (if-nez(f0.b(..))) goto L_21e;
      L_21e:
        if (if-nez(w)) goto L_22f;
        new HashMap(f0.b(..));
        new HashMap(new HashMap(..));
        w = new HashMap(..);
      L_22f:
        new HashMap(..).entrySet();
        Map.entrySet(..).iterator();
      L_237:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_25f;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        w.containsKey(Map$Entry.getKey(..));
        if (if-nez(Map.containsKey(..))) goto L_237;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        p0.c(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_25f:
        SentryLevel.DEBUG.b(e, "breadcrumbs.json", List.class);
        if (if-nez(f0.b(..))) goto L_26c;
      L_26c:
        if (if-nez(Q)) goto L_278;
        new ArrayList(f0.b(..));
        Q = new ArrayList(..);
      L_278:
        new ArrayList(..).addAll(f0.b(..));
      L_27b:
        SentryLevel.DEBUG.b(e, "extras.json", Map.class);
        if (if-nez(f0.b(..))) goto L_286;
      L_286:
        if (if-nez(S)) goto L_297;
        new HashMap(f0.b(..));
        new HashMap(new HashMap(..));
        S = new HashMap(..);
      L_297:
        new HashMap(..).entrySet();
        Map.entrySet(..).iterator();
      L_29f:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2c8;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        S.containsKey(Map$Entry.getKey(..));
        if (if-nez(Map.containsKey(..))) goto L_2c6;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        S.put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_2c6:
      L_2c8:
        SentryLevel.DEBUG.b(e, "contexts.json", c.class);
        if (if-nez(f0.b(..))) goto L_2d5;
      L_2d5:
        new c(f0.b(..));
        d.entrySet();
        ConcurrentHashMap.entrySet(..).iterator();
      L_2e4:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_31d;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        Iterator.next(..).getKey();
        "trace".equals(Map$Entry.getKey(..));
        if (if-eqz(String.equals(..))) goto L_309;
        if (if-eqz(String.equals(..))) goto L_309;
      L_306:
      L_309:
        Iterator.next(..).getKey();
        e.a(Map$Entry.getKey(..));
        if (if-nez(c.a(..))) goto L_306;
        Iterator.next(..).getKey();
        e.k(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_31d:
        SentryLevel.DEBUG.b(e, "transaction.json", String.class);
        if (if-nez(Z)) goto L_32d;
        Z = f0.b(..);
      L_32d:
        SentryLevel.DEBUG.b(e, "fingerprint.json", List.class);
        if (if-nez(a0)) goto L_33c;
        p0.g(f0.b(..));
      L_33c:
        SentryLevel.DEBUG.b(e, "level.json", SentryLevel.class);
        if (if-nez(Y)) goto L_34c;
        Y = f0.b(..);
      L_34c:
        SentryLevel.DEBUG.b(e, "trace.json", h6.class);
        e.i();
        if (if-nez(c.i(..))) goto L_361;
        if (if-eqz(f0.b(..))) goto L_361;
        e.v(f0.b(..));
      L_361:
        SentryLevel.DEBUG.b(e, "replay.json", String.class);
        e.getCacheDirPath();
        if (if-nez(v5.getCacheDirPath(..))) goto L_377;
      L_377:
        db0.i("replay_", f0.b(..));
        new File(v5.getCacheDirPath(..), db0.i(..));
        new File(..).exists();
        if (if-nez(File.exists(..))) goto L_425;
        a.c(e, ".options-cache", "replay-error-sample-rate.json", String.class);
        if (if-nez(a.c(..))) goto L_398;
      L_398:
        Double.parseDouble(a.c(..));
        h.a();
        h.a(..).c();
        if (if-gez(h.a(..))) goto L_3bd;
        e.getLogger();
        r0.f(SentryLevel.DEBUG, "Not capturing replay for ANR %s due to not being sampled.", v9);
      L_3bd:
        new File(v5.getCacheDirPath(..));
        new File(..).listFiles();
        if (if-eqz(File.listFiles(..))) goto L_417;
      L_3cf:
        if (if-ge(0, v9)) goto L_425;
        Random.c(..).isDirectory();
        if (if-eqz(File.isDirectory(..))) goto L_410;
        Random.c(..).getName();
        File.getName(..).startsWith("Not capturing replay for ANR %s due to not being sampled.");
        if (if-eqz(String.startsWith(..))) goto L_412;
        Random.c(..).lastModified();
        if (if-lez(String.startsWith(..))) goto L_412;
        Random.c(..).lastModified();
        T.clone();
        Date.clone(..).getTime();
        if (if-gtz(Date.clone(..))) goto L_412;
        Random.c(..).lastModified();
        Random.c(..).getName();
        File.getName(..).substring(7);
      L_410:
      L_412:
      L_417:
      L_419:
        e.getLogger();
        r0.d(SentryLevel.ERROR, "Error parsing replay sample rate.", v5.getLogger(..));
      L_425:
        if (if-nez(0)) goto L_428;
      L_428:
        a.d(e, 0, ".scope-cache", v5.getLogger(..));
        e.k(0, "replay_id");
      L_434:
        if (if-nez(A)) goto L_442;
        a.c(e, ".options-cache", "release.json", String.class);
        A = a.c(..);
      L_442:
        if (if-nez(B)) goto L_457;
        a.c(e, ".options-cache", "environment.json", String.class);
        if (if-eqz(a.c(..))) goto L_451;
      L_451:
        e.getEnvironment();
      L_455:
        B = v5.getEnvironment(..);
      L_457:
        if (if-nez(P)) goto L_465;
        a.c(e, ".options-cache", "dist.json", String.class);
        P = a.c(..);
      L_465:
        if (if-nez(P)) goto L_491;
        a.c(e, ".options-cache", "release.json", String.class);
        if (if-eqz(a.c(..))) goto L_491;
        a.c(..).indexOf(43);
        a.c(..).substring(String.indexOf(..));
        P = String.substring(..);
        e.getLogger();
        r0.f(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", v0);
      L_491:
        if (if-nez(R)) goto L_49a;
        new Object();
      L_49a:
        if (if-nez(e)) goto L_4aa;
        new ArrayList();
        new ArrayList(new ArrayList(..));
        e = new ArrayList(..);
      L_4aa:
        if (if-eqz(e)) goto L_4d0;
        a.c(e, ".options-cache", "proguard-uuid.json", String.class);
        if (if-eqz(a.c(..))) goto L_4cb;
        new DebugImage();
        new DebugImage(..).setType("proguard");
        new DebugImage(..).setUuid(a.c(..));
        e.add(new DebugImage(..));
      L_4cb:
      L_4cd:
        R = new Object(..);
      L_4d0:
      L_4d2:
        if (if-nez(i)) goto L_4e2;
        a.c(e, ".options-cache", "sdk-version.json", s.class);
        i = a.c(..);
      L_4e2:
        e.d();
        if (if-nez(c.d(..))) goto L_4ed;
        new Object();
      L_4ed:
        j0.b.b(d);
        w = b92.b(..);
        Object.getClass();
        j0.a.b(d);
        if (if-eqz(b92.b(..))) goto L_509;
        d = packageName;
      L_509:
        if (if-eqz(A)) goto L_50e;
      L_50e:
        a.c(e, ".options-cache", "release.json", String.class);
      L_514:
        if (if-eqz(a.c(..))) goto L_546;
        a.c(..).indexOf(64);
        a.c(..).indexOf(43);
        a.c(..).substring(String.indexOf(..), String.indexOf(..));
        a.c(..).indexOf(43);
        a.c(..).substring(String.indexOf(..));
        A = String.substring(..);
        B = String.substring(..);
        e.getLogger();
        r0.f(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", v0);
      L_546:
        n0.c(d, e);
        if (if-eqz(f)) goto L_56f;
        Boolean.valueOf(a);
        P = Boolean.valueOf(..);
        if (if-eqz(b)) goto L_56f;
        Arrays.asList(b);
        Q = Arrays.asList(..);
        e.getLogger();
        r0.d(SentryLevel.ERROR, "Error getting split apks info.", Arrays.asList(..));
      L_56f:
        e.m(new Object(..));
        a.c(e, ".options-cache", "tags.json", Map.class);
        if (if-nez(a.c(..))) goto L_57b;
      L_57b:
        if (if-nez(w)) goto L_58c;
        new HashMap(a.c(..));
        new HashMap(new HashMap(..));
        w = new HashMap(..);
      L_58c:
        new HashMap(..).entrySet();
        Map.entrySet(..).iterator();
      L_594:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5bc;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        w.containsKey(Map$Entry.getKey(..));
        if (if-nez(Map.containsKey(..))) goto L_594;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        p0.c(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_5bc:
        if (if-nez(M)) goto L_5c7;
        new Object();
        M = new Object(..);
      L_5c7:
        if (if-nez(e)) goto L_5d1;
        f0.a();
        e = f0.a(..);
      L_5d1:
        if (if-nez(v)) goto L_5df;
        e.isSendDefaultPii();
        if (if-eqz(v5.isSendDefaultPii(..))) goto L_5df;
        v = "{{auto}}";
      L_5df:
        n0.c(d, e);
        if (if-eqz(e)) goto L_632;
        new HashMap();
        String.valueOf(a);
        new HashMap(..).put("isSideLoaded", String.valueOf(..));
        if (if-eqz(b)) goto L_602;
        new HashMap(..).put("installerStore", b);
      L_602:
        new HashMap(..).entrySet();
        HashMap.entrySet(..).iterator();
      L_60a:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_632;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        p0.c(Map$Entry.getKey(..), Map$Entry.getValue(..));
        e.getLogger();
        r0.d(SentryLevel.ERROR, "Error getting side loaded info.", Set.iterator(..));
      L_632:
        if (if-eqz(0)) goto L_678;
        if (if-eqz(Set.iterator(..))) goto L_645;
        a.e();
        "proguard".equals(a.e(..));
      L_645:
      L_646:
        e.d();
        if (if-nez(c.d(..))) goto L_656;
        new Object();
        e.m(new Object(..));
      L_656:
        if (if-nez(O)) goto L_660;
        Boolean.valueOf(a.e(..));
        O = Boolean.valueOf(..);
      L_660:
        if (if-nez(a0)) goto L_678;
        if (if-eqz(0)) goto L_669;
      L_669:
      L_66b:
        Arrays.asList(v0);
        p0.g(Arrays.asList(..));
      L_678:
        return p0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppReceiver_483 (orig: f1)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppReceiver_483
package io.sentry.android.core;

public final class AppReceiver_483 /* orig: f1 */ extends BroadcastReceiver {
    public final y0 a;
    public final SentryAndroidOptions b;
    public final hg1 c;
    public final char[] d;
    public final SystemEventsBreadcrumbsIntegration e;

    public f1(SystemEventsBreadcrumbsIntegration p0, y0 p1, SentryAndroidOptions p2) {
        e = p0;
        new BroadcastReceiver();
        new hg1(60000L, v1, 0);
        c = new hg1(..);
        d = 64;
        a = p1;
        b = p2;
        return;
    }

    public final void onReceive(Context p0, Intent p1) {
        p1.getAction();
        String.equals(Intent.getAction(..));
        if (if-eqz(String.equals(..))) goto L_46;
        c.a();
        if (if-eqz(hg1.a(..))) goto L_18;
      L_18:
        n0.b(p1, b);
        if (if-eqz(n0.b(..))) goto L_27;
        n0.b(..).intValue();
        Integer.valueOf(Float.intValue(..));
      L_27:
      L_28:
        n0.d(p1, b);
        new Object();
        a = 0;
        b = n0.d(..);
        VarHandle.storeStoreFence();
        new Object(..).equals(P);
        if (if-eqz(e1.equals(..))) goto L_43;
      L_42:
        return;
      L_43:
        P = new Object(..);
      L_46:
      L_47:
        System.currentTimeMillis();
        new f(System.currentTimeMillis(..), v6);
        w = "system";
        B = "device.event";
        if (if-nez(Intent.getAction(..))) goto L_5b;
      L_5b:
        Intent.getAction(..).length();
      L_64:
        if (if-ltz(String.length(..))) goto L_96;
        Intent.getAction(..).charAt(String.length(..));
        if (if-ne(String.charAt(..), 46)) goto L_76;
        new String(d, System.currentTimeMillis(..), String.charAt(..));
      L_76:
        if (if-nez(System.currentTimeMillis(..))) goto L_8f;
        Intent.getAction(..).lastIndexOf(".");
        if (if-ltz(String.lastIndexOf(..))) goto L_96;
        Intent.getAction(..).length();
        if (if-le(String.length(..), String.lastIndexOf(..))) goto L_96;
        Intent.getAction(..).substring(String.lastIndexOf(..));
      L_8f:
      L_96:
      L_97:
        if (if-eqz(Intent.getAction(..))) goto L_9e;
        new f(..).d(Intent.getAction(..), "action");
      L_9e:
        if (if-eqz(0)) goto L_b3;
        if (if-eqz(a)) goto L_a9;
        new f(..).d(a, "level");
      L_a9:
        if (if-eqz(b)) goto L_106;
        new f(..).d(b, "charging");
      L_b3:
        "charging".isEnableSystemEventBreadcrumbsExtras();
        if (if-eqz(SentryAndroidOptions.isEnableSystemEventBreadcrumbsExtras(..))) goto L_106;
        p1.getExtras();
        if (if-eqz(Intent.getExtras(..))) goto L_106;
        Intent.getExtras(..).isEmpty();
        if (if-nez(BaseBundle.isEmpty(..))) goto L_106;
        Intent.getExtras(..).size();
        new HashMap(BaseBundle.size(..));
        Intent.getExtras(..).keySet();
        BaseBundle.keySet(..).iterator();
      L_d6:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_101;
        Set.iterator(..).next();
        Intent.getExtras(..).get(Iterator.next(..));
        if (if-eqz(BaseBundle.get(..))) goto L_d6;
        BaseBundle.get(..).toString();
        new HashMap(..).put(Iterator.next(..), Object.toString(..));
        "charging".getLogger();
        r0.b(SentryLevel.ERROR, Object.toString(..), "%s key of the %s action threw an error.", v5);
      L_101:
        new f(..).d(new HashMap(..), "extras");
      L_106:
        M = SentryLevel.INFO;
        new f0();
        new f0(..).d(p1, "android:intent");
        a.j(new f(..), new f0(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_484 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_484
package io.sentry.android.core;

public abstract class AppClass_484 /* orig: g */ {
    public static final int[] a;

    static <clinit>() {
        ProfileLifecycle.values();
        a = ProfileLifecycle.values(..);
        ProfileLifecycle.TRACE.ordinal();
        ProfileLifecycle.MANUAL.ordinal();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_485 (orig: g0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_485
package io.sentry.android.core;

public final class AppClass_485 /* orig: g0 */ {
    public final Context d;
    public final s3 e;
    public final SentryAndroidOptions i;
    public final z v;
    public final long w;

    public g0(Context p0, SentryAndroidOptions p1, d p2, z p3) {
        new Object();
        p0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_a;
      L_a:
        d = Context.getApplicationContext(..);
        e = s3.a;
        i = p1;
        v = p3;
        p2.getClass();
        System.currentTimeMillis();
        w = System.currentTimeMillis(..);
        return;
    }

    public final void a(ApplicationExitInfo p0, boolean p1) {
        p0.getTraceInputStream();
        if (if-nez(ApplicationExitInfo.getTraceInputStream(..))) goto L_36;
        b.getLogger();
        p0.getTimestamp();
        Instant.ofEpochMilli(ApplicationExitInfo.getTimestamp(..), v9);
        DateTimeFormatter.ISO_INSTANT.format(Instant.ofEpochMilli(..));
        r0.f(SentryLevel.WARNING, "No tombstone InputStream available for ApplicationExitInfo from %s", v7);
      L_36:
        new a(v5.getLogger(..));
        new a(..).e();
        new a(..).close();
        p0.getTimestamp();
        a.w(ApplicationExitInfo.getTimestamp(..), Instant.ofEpochMilli(..));
        T = a.w(..);
        b.getFlushTimeoutMillis();
        b.getLogger();
        new c(v5.getFlushTimeoutMillis(..), v10, v5.getLogger(..));
        v = ApplicationExitInfo.getTimestamp(..);
        w = SentryLevel.WARNING;
        VarHandle.storeStoreFence();
        a.l(new c(..));
        new k(a.e(..), a.l(..), new c(..), "No tombstone InputStream available for ApplicationExitInfo from %s");
        ApplicationExitInfo.getTimestamp(..).close();
        a.e(..).addSuppressed(a.e(..));
      L_76:
        throw a.e(..);
      L_77:
        new k(..).getLogger();
        p0.getTimestamp();
        Instant.ofEpochMilli(ApplicationExitInfo.getTimestamp(..), Instant.ofEpochMilli(..));
        DateTimeFormatter.ISO_INSTANT.format(Instant.ofEpochMilli(..));
        a.e(..).getMessage();
        r0.f(SentryLevel.WARNING, "Failed to parse tombstone from %s: %s", v0);
        p0.getTimestamp();
        p0.getImportance();
        if (if-eq(ApplicationExitInfo.getImportance(..), 100)) goto L_ac;
      L_ac:
      L_ad:
        p0.getTraceInputStream();
        if (if-nez(ApplicationExitInfo.getTraceInputStream(..))) goto L_c8;
        new a0(AnrV2Integration$ParseResult$Type.NO_DUMP);
        if (if-eqz(ApplicationExitInfo.getTraceInputStream(..))) goto L_1c6;
        InputStream.close();
      L_c8:
        new ByteArrayOutputStream();
      L_d1:
        InputStream.read(v13, new a0(..), 1024);
        if (if-eq(InputStream.read(..), -1)) goto L_e0;
        new ByteArrayOutputStream(..).write(v13, new a0(..), InputStream.read(..));
      L_e0:
        new ByteArrayOutputStream(..).toByteArray();
        new ByteArrayOutputStream(..).close();
        InputStream.close();
        new ByteArrayInputStream(ByteArrayOutputStream.toByteArray(..));
        new InputStreamReader(new ByteArrayInputStream(..));
        new BufferedReader(new InputStreamReader(..));
        new ArrayList();
      L_fe:
        new BufferedReader(..).readLine();
        if (if-eqz(BufferedReader.readLine(..))) goto L_10f;
        new Object();
        a = BufferedReader.readLine(..);
        new ArrayList(..).add(new Object(..));
      L_10f:
        new Object();
        a = new ArrayList(..);
        new ArrayList(..).size();
        b = ArrayList.size(..);
        VarHandle.storeStoreFence();
        new Object();
        a = b;
        b = 0;
        new s(b);
        c = new s(..);
        new HashMap();
        d = new HashMap(..);
        new ArrayList();
        e = new ArrayList(..);
        VarHandle.storeStoreFence();
        new Object(..).d(new Object(..));
        new HashMap(..).values();
        new ArrayList(HashMap.values(..));
        new ArrayList(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_162;
        new a0(AnrV2Integration$ParseResult$Type.NO_DUMP);
        new BufferedReader(..).close();
      L_162:
        new Object();
        a = AnrV2Integration$ParseResult$Type.DUMP;
        b = ByteArrayOutputStream.toByteArray(..);
        c = new ArrayList(..);
        d = new a0(..);
        VarHandle.storeStoreFence();
        new BufferedReader(..).close();
      L_179:
        new BufferedReader(..).close();
        new Object(..).addSuppressed(new Object(..));
      L_181:
        throw new Object(..);
      L_182:
        b.getLogger();
        r0.d(SentryLevel.WARNING, "Failed to parse ANR thread dump", new Object(..));
        new Object();
        a = AnrV2Integration$ParseResult$Type.ERROR;
        b = ByteArrayOutputStream.toByteArray(..);
        c = new k(..);
        d = new k(..);
        VarHandle.storeStoreFence();
      L_1a0:
        SentryLevel.WARNING.close();
        Throwable.addSuppressed(new Object(..));
      L_1a8:
        throw ByteArrayOutputStream.toByteArray(..);
      L_1a9:
        if (if-eqz(AnrV2Integration$ParseResult$Type.ERROR)) goto L_1b3;
        InputStream.close();
        Throwable.addSuppressed(new Object(..));
      L_1b3:
        throw ByteArrayOutputStream.toByteArray(..);
      L_1b4:
        b.getLogger();
        r0.d(SentryLevel.WARNING, "Failed to read ANR thread dump", new Object(..));
        new a0(AnrV2Integration$ParseResult$Type.NO_DUMP);
      L_1c6:
        if (if-ne(a, AnrV2Integration$ParseResult$Type.NO_DUMP)) goto L_1e1;
        b.getLogger();
        p0.toString();
        r0.f(SentryLevel.WARNING, "Not reporting ANR event as there was no thread dump for the ANR %s", v4);
      L_1e1:
        v5.getFlushTimeoutMillis();
        v5.getLogger();
        new c(v5.getFlushTimeoutMillis(..), "Failed to parse ANR thread dump", v5.getLogger(..));
        v = ApplicationExitInfo.getTimestamp(..);
        w = SentryLevel.WARNING;
        A = 0;
        VarHandle.storeStoreFence();
        a.l(new c(..));
        new q4();
        if (if-ne(a, AnrV2Integration$ParseResult$Type.ERROR)) goto L_210;
        new Object();
        d = "Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub.";
        U = new Object(..);
      L_210:
        if (if-ne(new Object(..), AnrV2Integration$ParseResult$Type.DUMP)) goto L_22f;
        new w1(c);
        W = new w1(..);
        if (if-eqz(d)) goto L_22f;
        new Object();
        new ArrayList(d);
        e = new ArrayList(..);
        R = new Object(..);
      L_22f:
        Y = SentryLevel.FATAL;
        a.w(ApplicationExitInfo.getTimestamp(..), Instant.ofEpochMilli(..));
        T = a.w(..);
        SentryAndroidOptions.isAttachAnrThreadDump();
        if (if-eqz(SentryAndroidOptions.isAttachAnrThreadDump(..))) goto L_25c;
        if (if-eqz(b)) goto L_25c;
        new Object();
        a = b;
        b = new k(..);
        c = new k(..);
        d = "thread-dump.txt";
        e = "text/plain";
        f = "event.attachment";
        f = new Object(..);
      L_25c:
        new k(new q4(..), a.l(..), new c(..), v4);
      L_261:
        if (if-nez(new k(..))) goto L_264;
      L_264:
        e.v(b, c);
        s3.v(..).equals(u.e);
        if (if-nez(u.equals(..))) goto L_29b;
        d.d();
        if (if-nez(c.d(..))) goto L_29b;
        i.getLogger();
        z.a();
        r0.f(SentryLevel.WARNING, "Timed out waiting to flush %s event to disk. Event: %s", v0);
      L_29b:
        return;
    }

    public final void run() {
        d.getSystemService("activity");
        if (if-nez(Context.getSystemService(..))) goto L_1d;
        i.getLogger();
        r0.f(SentryLevel.ERROR, "Failed to retrieve ActivityManager.", 0);
        return;
      L_1d:
        SentryLevel.ERROR.getHistoricalProcessExitReasons(0, 0, 0);
        List.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_36;
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "No records in historical exit reasons.", 0);
        return;
      L_36:
        v5.getEnvelopeDiskCache();
        if (if-eqz(v5)) goto L_5e;
        v5.isEnableAutoSessionTracking();
        if (if-eqz(v5.isEnableAutoSessionTracking(..))) goto L_5e;
        c.h();
        if (if-nez(c.h(..))) goto L_5e;
        v5.getLogger();
        r0.f(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file.", v8);
        w.countDown();
      L_5e:
        new ArrayList(SentryLevel.DEBUG);
        b.j(b, "last_tombstone_report", "Tombstone");
        b.j(b, "last_anr_report", "ANR");
      L_7f:
        new ArrayList(..).iterator();
      L_83:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9d;
        ArrayList.iterator(..).next();
        Iterator.next(..).getReason();
        z.b();
        if (if-ne(ApplicationExitInfo.getReason(..), z.b(..))) goto L_83;
        ArrayList.iterator(..).remove();
      L_9d:
        if (if-nez(Iterator.next(..))) goto L_b3;
        v5.getLogger();
        z.a();
        r0.f(SentryLevel.DEBUG, "No %ss have been found in the historical exit reasons list.", v0);
        return;
      L_b3:
        Iterator.next(..).getTimestamp();
        if (if-gez(ApplicationExitInfo.getTimestamp(..))) goto L_d1;
        v5.getLogger();
        z.a();
        r0.f(SentryLevel.DEBUG, "Latest %s happened too long ago, returning early.", v0);
        return;
      L_d1:
        if (if-eqz(b.j(..))) goto L_f3;
        Iterator.next(..).getTimestamp();
        b.j(..).longValue();
        if (if-gtz(ApplicationExitInfo.getTimestamp(..))) goto L_f3;
        v5.getLogger();
        z.a();
        r0.f(SentryLevel.DEBUG, "Latest %s has already been reported, returning early.", v0);
        return;
      L_f3:
        b.isReportHistoricalTombstones();
        b.isReportHistoricalAnrs();
      L_105:
        if (if-eqz(SentryAndroidOptions.isReportHistoricalAnrs(..))) goto L_166;
        Collections.reverse(new ArrayList(..));
        new ArrayList(..).iterator();
      L_10e:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_166;
        ArrayList.iterator(..).next();
        Iterator.next(..).getReason();
        z.b();
        if (if-ne(ApplicationExitInfo.getReason(..), z.b(..))) goto L_10e;
        Iterator.next(..).getTimestamp();
        if (if-gez(ApplicationExitInfo.getReason(..))) goto L_140;
        v5.getLogger();
        z.a();
        r0.f(SentryLevel.DEBUG, "%s happened too long ago %s.", v6);
      L_140:
        if (if-eqz(b.j(..))) goto L_162;
        ApplicationExitInfo.getTimestamp();
        b.j(..).longValue();
        if (if-gtz(v5.getLogger(..))) goto L_162;
        v5.getLogger();
        z.a();
        r0.f(SentryLevel.DEBUG, "%s has already been reported %s.", v6);
      L_162:
        g0.a(v6, SentryLevel.DEBUG);
      L_166:
        g0.a(Iterator.next(..), 1);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_486 (orig: g1)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_486
package io.sentry.android.core;

public final class AppClass_486 /* orig: g1 */ extends c {
    public long v;
    public boolean w;

    public final boolean a() {
        return w;
    }

    public final boolean f(u p0) {
        return 1;
    }

    public final void g(u p0) {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_487 (orig: h)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_487
package io.sentry.android.core;

public final class AppClass_487 /* orig: h */ {
    public boolean A;
    public final n B;
    public u L;
    public boolean M;
    public y0 N;
    public Future O;
    public l P;
    public final ArrayList Q;
    public u R;
    public u S;
    public final AtomicBoolean T;
    public g4 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public int Y;
    public final AutoClosableReentrantLock Z;
    public final AutoClosableReentrantLock a0;
    public final r0 d;
    public final String e;
    public final int i;
    public final b1 v;
    public final h0 w;

    public h(h0 p0, n p1, r0 p2, String p3, int p4, b1 p5) {
        new Object();
        A = 0;
        L = 0;
        M = 0;
        new ArrayList();
        Q = new ArrayList(..);
        R = u.e;
        S = u.e;
        new AtomicBoolean(0);
        T = new AtomicBoolean(..);
        new f5();
        U = new f5(..);
        V = 1;
        W = 0;
        X = 0;
        Y = 0;
        new ReentrantLock();
        Z = new ReentrantLock(..);
        new ReentrantLock();
        a0 = new ReentrantLock(..);
        d = p2;
        B = p1;
        w = p0;
        e = p3;
        i = p4;
        v = p5;
        return;
    }

    public final void D(p p0) {
        p0.g(DataCategory.All);
        if (if-nez(p.g(..))) goto L_12;
        p0.g(DataCategory.ProfileChunkUi);
        if (if-eqz(p.g(..))) goto L_11;
      L_11:
        return;
      L_12:
        d.f(SentryLevel.WARNING, "SDK is rate limited. Stopping profiler.", v2);
        h.h(0);
        return;
    }

    public final void a(boolean p0) {
        Z.a();
        Y = 0;
        W = 1;
        if (if-eqz(p0)) goto L_19;
        h.h(0);
        T.set(1);
      L_19:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_1d:
        AutoClosableReentrantLock.a(..).close();
        T.addSuppressed(p0);
      L_25:
        throw T;
    }

    public final void b(ProfileLifecycle p0, m6 p1) {
        Z.a();
        if (if-eqz(V)) goto L_2e;
        h.a();
        h.a(..).c();
        a.getProfileSessionSampleRate();
        if (if-eqz(v5.getProfileSessionSampleRate(..))) goto L_26;
        Double.doubleValue();
        if (if-ltz(v5.getProfileSessionSampleRate(..))) goto L_26;
      L_26:
      L_27:
        X = 0;
        V = 0;
      L_2e:
        if (if-nez(X)) goto L_41;
        d.f(SentryLevel.DEBUG, "Profiler was not started due to sampling decision.", h.a(..));
        AutoClosableReentrantLock.a(..).close();
        return;
      L_41:
        SentryLevel.DEBUG.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_62;
        if (if-eq(Enum.ordinal(..), 2)) goto L_4f;
      L_4f:
        if (if-eqz(M)) goto L_6d;
        d.f(SentryLevel.DEBUG, "Profiler is already running.", h.a(..));
        AutoClosableReentrantLock.a(..).close();
        return;
      L_62:
        if (if-gez(Y)) goto L_68;
        Y = 0;
      L_68:
        Y = Y;
      L_6d:
        if (if-nez(M)) goto L_7f;
        d.f(SentryLevel.DEBUG, "Started Profiler.", 1);
        d.g();
      L_7f:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_83:
        AutoClosableReentrantLock.a(..).close();
        d.addSuppressed(d);
      L_8b:
        throw d;
    }

    public final void c() {
        V = 1;
        return;
    }

    public final void d(ProfileLifecycle p0) {
        Z.a();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1a;
        if (if-eq(Enum.ordinal(..), 2)) goto L_15;
      L_15:
        W = 1;
      L_1a:
        Y = Y;
        if (if-lez(Y)) goto L_25;
        AutoClosableReentrantLock.a(..).close();
        return;
      L_25:
        if (if-gez(Y)) goto L_2a;
        Y = 0;
      L_2a:
        W = 1;
      L_2c:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_30:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(0);
      L_38:
        throw this;
    }

    public final u e() {
        return R;
    }

    public final void f() {
        if (if-eqz(N)) goto L_8;
        if (if-ne(N, l2.b)) goto L_31;
      L_8:
        y3.e();
        if (if-eq(y3.e(..), l2.b)) goto L_31;
        y3.e();
        N = y3.e(..);
        y3.e();
        y3.e(..).m();
        y0.m(..).getCompositePerformanceCollector();
        P = v5.getCompositePerformanceCollector(..);
        N.h();
        if (if-eqz(y0.h(..))) goto L_31;
        CopyOnWriteArrayList.add(this);
      L_31:
        return;
    }

    public final void g() {
        h.f();
        w.getClass();
        if (if-eqz(A)) goto L_f;
      L_f:
        A = 1;
        if (if-nez(e)) goto L_21;
        d.f(SentryLevel.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", e);
      L_21:
        if (if-gtz(i)) goto L_35;
        Integer.valueOf(i);
        d.f(SentryLevel.WARNING, "Disabling profiling because trace rate is set to %d", v0);
      L_35:
        new u("Disabling profiling because trace rate is set to %d", 1000000, B, 0, d);
        L = new u(..);
      L_43:
        if (if-nez(L)) goto L_48;
      L_48:
        if (if-eqz(N)) goto L_a1;
        N.h();
        if (if-eqz(y0.h(..))) goto L_71;
        y0.h(..).g(DataCategory.All);
        if (if-nez(p.g(..))) goto L_64;
        y0.h(..).g(DataCategory.ProfileChunkUi);
        if (if-eqz(p.g(..))) goto L_71;
      L_64:
        d.f(SentryLevel.WARNING, "SDK is rate limited. Stopping profiler.", DataCategory.ProfileChunkUi);
        h.h(0);
        return;
      L_71:
        N.m();
        y0.m(..).getConnectionStatusProvider();
        m0.I();
        if (if-ne(m0.I(..), IConnectionStatusProvider$ConnectionStatus.DISCONNECTED)) goto L_90;
        d.f(SentryLevel.WARNING, "Device is offline. Stopping profiler.", IConnectionStatusProvider$ConnectionStatus.DISCONNECTED);
        h.h(0);
        return;
      L_90:
        N.m();
        y0.m(..).getDateProvider();
        h4.b();
        U = h4.b(..);
      L_a1:
        new f5();
        U = new f5(..);
      L_a8:
        L.c();
        if (if-nez(u.c(..))) goto L_b1;
      L_b0:
        return;
      L_b1:
        M = "Device is offline. Stopping profiler.";
        R.equals(u.e);
        if (if-eqz(u.equals(..))) goto L_c4;
        new u();
        R = new u(..);
      L_c4:
        S.equals(u.e);
        if (if-eqz(u.equals(..))) goto L_d3;
        new u();
        S = new u(..);
      L_d3:
        if (if-eqz(P)) goto L_e0;
        S.toString();
        P.f(u.toString(..));
      L_e0:
        new a(4);
        e = this;
        VarHandle.storeStoreFence();
        b1.k(new a(..), 60000L, 1000000);
        O = b1.k(..);
        return;
        d.d(SentryLevel.ERROR, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?", b1.k(..));
        W = "Device is offline. Stopping profiler.";
        return;
    }

    public final void h(boolean p0) {
        h.f();
        Z.a();
        if (if-eqz(O)) goto L_15;
        O.cancel(1);
      L_15:
        if (if-eqz(L)) goto L_ea;
        if (if-nez(M)) goto L_1f;
      L_1f:
        w.getClass();
        if (if-eqz(P)) goto L_33;
        S.toString();
        P.b(u.toString(..));
      L_33:
      L_34:
        L.a(0, 0);
        if (if-nez(u.a(..))) goto L_49;
        d.f(SentryLevel.ERROR, "An error occurred while collecting a profile chunk, and it won't be sent.", v5);
      L_49:
        a0.a();
        new Object();
        a = R;
        b = S;
        new ConcurrentHashMap(w);
        c = new ConcurrentHashMap(..);
        d = v;
        U.e();
        e = g4.e(..);
        f = "android";
        VarHandle.storeStoreFence();
        Q.add(new Object(..));
        AutoClosableReentrantLock.a(..).close();
      L_8b:
        M = 0;
        S = u.e;
        if (if-eqz(N)) goto L_bc;
        N.m();
        y0.m(..).getExecutorService();
        new x0(2);
        e = this;
        i = y0.m(..);
        v = N;
        VarHandle.storeStoreFence();
        b1.submit(new x0(..));
        y0.m(..).getLogger();
        r0.d(SentryLevel.DEBUG, "Failed to send profile chunks.", N);
      L_bc:
        if (if-eqz(p0)) goto L_cf;
        if (if-nez(W)) goto L_cf;
        d.f(SentryLevel.DEBUG, "Profile chunk finished. Starting a new one.", 0);
        h.g();
      L_cf:
        R = u.e;
        d.f(SentryLevel.DEBUG, "Profile chunk finished.", "Profile chunk finished. Starting a new one.");
      L_dc:
        AutoClosableReentrantLock.a(..).close();
        return;
        q.close();
        SentryLevel.DEBUG.addSuppressed("Profile chunk finished.");
      L_e9:
        throw SentryLevel.DEBUG;
      L_ea:
        R = u.e;
        S = u.e;
        AutoClosableReentrantLock.a(..).close();
        return;
      L_f4:
        AutoClosableReentrantLock.a(..).close();
        SentryLevel.DEBUG.addSuppressed(u.e);
      L_fc:
        throw SentryLevel.DEBUG;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_488 (orig: h0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_488
package io.sentry.android.core;

public final class AppClass_488 /* orig: h0 */ {
    public final r0 a;

    public h0(r0 p0) {
        new Object();
        a.P(p0, "The ILogger object is required.");
        a = p0;
        return;
    }

    public final Boolean a() {
        Build.BRAND.startsWith("generic");
        if (if-eqz(String.startsWith(..))) goto L_18;
        Build.DEVICE.startsWith("generic");
        if (if-nez(String.startsWith(..))) goto L_97;
      L_18:
        Build.FINGERPRINT.startsWith("generic");
        if (if-nez(String.startsWith(..))) goto L_97;
        Build.FINGERPRINT.startsWith("unknown");
        if (if-nez(String.startsWith(..))) goto L_97;
        Build.HARDWARE.contains("goldfish");
        if (if-nez(String.contains(..))) goto L_97;
        Build.HARDWARE.contains("ranchu");
        if (if-nez(String.contains(..))) goto L_97;
        Build.MODEL.contains("google_sdk");
        if (if-nez(String.contains(..))) goto L_97;
        Build.MODEL.contains("Emulator");
        if (if-nez(String.contains(..))) goto L_97;
        Build.MODEL.contains("Android SDK built for x86");
        if (if-nez(String.contains(..))) goto L_97;
        Build.MANUFACTURER.contains("Genymotion");
        if (if-nez(String.contains(..))) goto L_97;
        Build.PRODUCT.contains("sdk_google");
        if (if-nez(String.contains(..))) goto L_97;
        Build.PRODUCT.contains("google_sdk");
        if (if-nez(String.contains(..))) goto L_97;
        Build.PRODUCT.contains("sdk");
        if (if-nez(String.contains(..))) goto L_97;
        Build.PRODUCT.contains("sdk_x86");
        if (if-nez(String.contains(..))) goto L_97;
        Build.PRODUCT.contains("vbox86p");
        if (if-nez(String.contains(..))) goto L_97;
        Build.PRODUCT.contains("emulator");
        if (if-nez(String.contains(..))) goto L_97;
        Build.PRODUCT.contains("simulator");
        if (if-eqz(String.contains(..))) goto L_95;
      L_95:
      L_97:
      L_98:
        Boolean.valueOf(1);
        return Boolean.valueOf(..);
      L_9d:
        a.d(SentryLevel.ERROR, "Error checking whether application is running in an emulator.", 1);
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_489 (orig: i)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_489
package io.sentry.android.core;

public final class AppClass_489 /* orig: i */ {
    public long a;
    public long b;
    public long c;
    public long d;
    public double e;
    public File f;
    public r0 g;
    public boolean h;
    public Pattern i;

    public final void a() {
        h = 1;
        Os.sysconf(OsConstants._SC_CLK_TCK);
        c = Os.sysconf(..);
        Os.sysconf(OsConstants._SC_NPROCESSORS_CONF);
        d = Os.sysconf(..);
        e = Color(0x41CDCD65);
        i.c();
        b = i.c(..);
        return;
    }

    public final void b(y2 p0) {
        if (if-nez(h)) goto L_5;
        return;
      L_5:
        SystemClock.elapsedRealtimeNanos();
        a = SystemClock.elapsedRealtimeNanos(..);
        i.c();
        b = i.c(..);
        Double.valueOf(i.c(..), v1);
        a = Double.valueOf(..);
        return;
    }

    public final long c() {
        a.O(f);
        h = 0;
        g.d(SentryLevel.WARNING, "Unable to read /proc/self/stat file. Disabling cpu collection.", a.O(..));
      L_15:
        if (if-eqz(0)) goto L_54;
        0.trim();
        i.split(String.trim(..));
        Long.parseLong(13);
        Long.parseLong(14);
        Long.parseLong(15);
        Long.parseLong(Pattern.split(..));
        return e;
        e.d(SentryLevel.ERROR, "Error parsing /proc/self/stat file.", this);
      L_54:
        return 0L;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_490 (orig: i0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_490
package io.sentry.android.core;

public final class AppClass_490 /* orig: i0 */ {
    public boolean a;
    public Object b;

    public int a(int p0) {
        b.f(p0);
        gn3.b(yw3.f(..));
        return gn3.b(..);
    }

    public float b(int p0, int p1) {
        b.e(p1, 1);
        if (if-nez(a)) goto L_18;
        i0.d();
        if (if-ne(i0.d(..), 1)) goto L_18;
        b.f(p0);
      L_18:
        return k76.e(..);
    }

    public int c(int p0) {
        b.h(p0);
        return k76.h(..);
    }

    public int d() {
        return f;
    }

    public Integer e() {
        return 0;
    }

    public int f(int p0) {
        b.c(p0, 1);
        return yw3.c(..);
    }

    public int g(int p0) {
        b.l(p0);
        return k76.l(..);
    }

    public int h(int p0) {
        b.b(p0);
        gn3.b(yw3.b(..));
        return gn3.b(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_491 (orig: j)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_491
package io.sentry.android.core;

public abstract class AppClass_491 /* orig: j */ {
    public static final z0 a;

    static <clinit>() {
        new z0();
        a = new z0(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_492 (orig: j0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_492
package io.sentry.android.core;

public abstract class AppClass_492 /* orig: j0 */ {
    public static final b92 a;
    public static final b92 b;
    public static final b92 c;

    static <clinit>() {
        new l(10);
        new b92(new l(..));
        a = new b92(..);
        new l(11);
        new b92(new l(..));
        b = new b92(..);
        new l(12);
        new b92(new l(..));
        c = new b92(..);
        return;
    }

    public static void a(String p0, SentryLevel p1, String p2, Throwable p3) {
        new f();
        B = "Logcat";
        v = p2;
        M = p1;
        if (if-eqz(p0)) goto L_14;
        new f(..).d(p0, "tag");
      L_14:
        if (if-eqz(p3)) goto L_25;
        p3.getMessage();
        if (if-eqz(Throwable.getMessage(..))) goto L_25;
        p3.getMessage();
        new f(..).d(Throwable.getMessage(..), "throwable");
      L_25:
        y3.a(new f(..));
        return;
    }

    public static void b(SentryLogLevel p0, String p1, Throwable p2) {
        y3.e();
        y3.e(..).m();
        y0.m(..).getLogs();
        if (if-nez(a)) goto L_11;
        return;
      L_11:
        if (if-eqz(p2)) goto L_18;
        p2.getMessage();
      L_18:
      L_19:
        new g();
        b = "auto.log.logcat";
        if (if-eqz(p2)) goto L_3e;
        if (if-nez(0)) goto L_28;
      L_28:
        y3.e();
        y3.e(..).s();
        if (if-eqz(p1)) goto L_38;
        g.d(p1, "\n", 0);
      L_38:
        y0.s(..).e(p0, new g(..), g.d(..), p1);
        return;
      L_3e:
        y3.e();
        y3.e(..).s();
        y0.s(..).e(p0, new g(..), p1, g.d(..));
        return;
    }

    public static void c(Context p0, SentryAndroidOptions p1, h0 p2) {
        a.P(p1, "The options object is required.");
        p1.getLogger();
        j0.c.b(p0);
        if (if-eqz(b92.b(..))) goto L_1a;
      L_1a:
      L_1b:
        p1.getLogger();
        if (if-eqz(0)) goto L_67a;
        p1.isDebug();
        j0.i(0, v5.getLogger(..), "io.sentry.debug", v5.isDebug(..));
        p1.setDebug(j0.i(..));
        p1.isDebug();
        if (if-eqz(v5.isDebug(..))) goto L_5a;
        p1.getDiagnosticLevel();
        Enum.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        j0.m(0, v5.getLogger(..), "io.sentry.debug.level", String.toLowerCase(..));
        if (if-eqz(j0.m(..))) goto L_5a;
        j0.m(..).toUpperCase(Locale.ROOT);
        SentryLevel.valueOf(String.toUpperCase(..));
        p1.setDiagnosticLevel(SentryLevel.valueOf(..));
      L_5a:
        p1.isAnrEnabled();
        j0.i(0, v5.getLogger(..), "io.sentry.anr.enable", SentryAndroidOptions.isAnrEnabled(..));
        p1.setAnrEnabled(j0.i(..));
        p1.isEnableAutoSessionTracking();
        j0.i(0, v5.getLogger(..), "io.sentry.auto-session-tracking.enable", v5.isEnableAutoSessionTracking(..));
        p1.setEnableAutoSessionTracking(j0.i(..));
        p1.getSampleRate();
        if (if-nez(v5.getSampleRate(..))) goto L_8d;
        j0.j(0, v5.getLogger(..), "io.sentry.sample-rate");
        if (if-eqz("io.sentry.sample-rate")) goto L_8d;
        Double.valueOf(j0.j(..), v8);
        p1.setSampleRate(Double.valueOf(..));
      L_8d:
        p1.isAnrReportInDebug();
        j0.i(0, v5.getLogger(..), "io.sentry.anr.report-debug", SentryAndroidOptions.isAnrReportInDebug(..));
        p1.setAnrReportInDebug(j0.i(..));
        p1.getAnrTimeoutIntervalMillis();
        j0.l(0, v5.getLogger(..), "io.sentry.anr.timeout-interval-millis", SentryAndroidOptions.getAnrTimeoutIntervalMillis(..), v8);
        p1.setAnrTimeoutIntervalMillis(j0.l(..), v8);
        p1.isAttachAnrThreadDump();
        j0.i(0, v5.getLogger(..), "io.sentry.anr.attach-thread-dumps", SentryAndroidOptions.isAttachAnrThreadDump(..));
        p1.setAttachAnrThreadDump(j0.i(..));
        p1.getDsn();
        j0.m(0, v5.getLogger(..), "io.sentry.dsn", v5.getDsn(..));
        p1.isEnabled();
        j0.i(0, v5.getLogger(..), "io.sentry.enabled", v5.isEnabled(..));
        if (if-eqz(j0.i(..))) goto L_e3;
        if (if-eqz(j0.m(..))) goto L_d3;
        j0.m(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_d3;
      L_d3:
        if (if-nez(j0.m(..))) goto L_f0;
        p1.getLogger();
        r0.f(SentryLevel.FATAL, "DSN is required. Use empty string to disable SDK.", v11);
      L_e3:
        p1.getLogger();
        r0.f(SentryLevel.DEBUG, "Sentry enabled flag set to false or DSN is empty: disabling sentry-android", v11);
      L_f0:
        p1.setEnabled(j0.i(..));
        p1.setDsn(j0.m(..));
        p1.isEnableNdk();
        j0.i(0, v5.getLogger(..), "io.sentry.ndk.enable", SentryAndroidOptions.isEnableNdk(..));
        p1.setEnableNdk(j0.i(..));
        p1.isEnableScopeSync();
        j0.i(0, v5.getLogger(..), "io.sentry.ndk.scope-sync.enable", SentryAndroidOptions.isEnableScopeSync(..));
        p1.setEnableScopeSync(j0.i(..));
        p1.getRelease();
        j0.m(0, v5.getLogger(..), "io.sentry.release", v5.getRelease(..));
        p1.setRelease(j0.m(..));
        p1.getEnvironment();
        j0.m(0, v5.getLogger(..), "io.sentry.environment", v5.getEnvironment(..));
        p1.setEnvironment(j0.m(..));
        p1.getSessionTrackingIntervalMillis();
        j0.l(0, v5.getLogger(..), "io.sentry.session-tracking.timeout-interval-millis", v5.getSessionTrackingIntervalMillis(..), v5.getLogger(..));
        p1.setSessionTrackingIntervalMillis(j0.l(..), v5.getLogger(..));
        p1.getMaxBreadcrumbs();
        j0.l(0, v5.getLogger(..), "io.sentry.max-breadcrumbs", v5.getMaxBreadcrumbs(..), v5.getLogger(..));
        p1.setMaxBreadcrumbs("io.sentry.max-breadcrumbs");
        p1.isEnableActivityLifecycleBreadcrumbs();
        j0.i(0, v5.getLogger(..), "io.sentry.breadcrumbs.activity-lifecycle", SentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs(..));
        p1.setEnableActivityLifecycleBreadcrumbs(j0.i(..));
        p1.isEnableAppLifecycleBreadcrumbs();
        j0.i(0, v5.getLogger(..), "io.sentry.breadcrumbs.app-lifecycle", SentryAndroidOptions.isEnableAppLifecycleBreadcrumbs(..));
        p1.setEnableAppLifecycleBreadcrumbs(j0.i(..));
        p1.isEnableSystemEventBreadcrumbs();
        j0.i(0, v5.getLogger(..), "io.sentry.breadcrumbs.system-events", SentryAndroidOptions.isEnableSystemEventBreadcrumbs(..));
        p1.setEnableSystemEventBreadcrumbs(j0.i(..));
        p1.isEnableAppComponentBreadcrumbs();
        j0.i(0, v5.getLogger(..), "io.sentry.breadcrumbs.app-components", SentryAndroidOptions.isEnableAppComponentBreadcrumbs(..));
        p1.setEnableAppComponentBreadcrumbs(j0.i(..));
        p1.isEnableUserInteractionBreadcrumbs();
        j0.i(0, v5.getLogger(..), "io.sentry.breadcrumbs.user-interaction", v5.isEnableUserInteractionBreadcrumbs(..));
        p1.setEnableUserInteractionBreadcrumbs(j0.i(..));
        p1.isEnableNetworkEventBreadcrumbs();
        j0.i(0, v5.getLogger(..), "io.sentry.breadcrumbs.network-events", SentryAndroidOptions.isEnableNetworkEventBreadcrumbs(..));
        p1.setEnableNetworkEventBreadcrumbs(j0.i(..));
        p1.isEnableUncaughtExceptionHandler();
        j0.i(0, v5.getLogger(..), "io.sentry.uncaught-exception-handler.enable", v5.isEnableUncaughtExceptionHandler(..));
        p1.setEnableUncaughtExceptionHandler(j0.i(..));
        p1.isAttachThreads();
        j0.i(0, v5.getLogger(..), "io.sentry.attach-threads", v5.isAttachThreads(..));
        p1.setAttachThreads(j0.i(..));
        p1.isAttachScreenshot();
        j0.i(0, v5.getLogger(..), "io.sentry.attach-screenshot", SentryAndroidOptions.isAttachScreenshot(..));
        p1.setAttachScreenshot(j0.i(..));
        p1.isAttachViewHierarchy();
        j0.i(0, v5.getLogger(..), "io.sentry.attach-view-hierarchy", SentryAndroidOptions.isAttachViewHierarchy(..));
        p1.setAttachViewHierarchy(j0.i(..));
        p1.isSendClientReports();
        j0.i(0, v5.getLogger(..), "io.sentry.send-client-reports", v5.isSendClientReports(..));
        p1.setSendClientReports(j0.i(..));
        j0.i(0, v5.getLogger(..), "io.sentry.auto-init", 1);
        if (if-eqz(j0.i(..))) goto L_1e3;
        p1.setInitPriority(InitPriority.LOW);
      L_1e3:
        p1.isForceInit();
        j0.i(0, v5.getLogger(..), "io.sentry.force-init", v5.isForceInit(..));
        p1.setForceInit(j0.i(..));
        p1.isCollectAdditionalContext();
        j0.i(0, v5.getLogger(..), "io.sentry.additional-context", SentryAndroidOptions.isCollectAdditionalContext(..));
        p1.setCollectAdditionalContext(j0.i(..));
        p1.isCollectExternalStorageContext();
        j0.i(0, v5.getLogger(..), "io.sentry.external-storage-context", SentryAndroidOptions.isCollectExternalStorageContext(..));
        p1.setCollectExternalStorageContext(j0.i(..));
        p1.getTracesSampleRate();
        if (if-nez(v5.getTracesSampleRate(..))) goto L_221;
        j0.j(0, v5.getLogger(..), "io.sentry.traces.sample-rate");
        if (if-eqz("io.sentry.traces.sample-rate")) goto L_221;
        Double.valueOf(j0.j(..), SentryLevel.DEBUG);
        p1.setTracesSampleRate(Double.valueOf(..));
      L_221:
        p1.isTraceSampling();
        j0.i(0, v5.getLogger(..), "io.sentry.traces.trace-sampling", v5.isTraceSampling(..));
        p1.setTraceSampling(j0.i(..));
        p1.isEnableAutoActivityLifecycleTracing();
        j0.i(0, v5.getLogger(..), "io.sentry.traces.activity.enable", SentryAndroidOptions.isEnableAutoActivityLifecycleTracing(..));
        p1.setEnableAutoActivityLifecycleTracing(j0.i(..));
        p1.isEnableActivityLifecycleTracingAutoFinish();
        j0.i(0, v5.getLogger(..), "io.sentry.traces.activity.auto-finish.enable", SentryAndroidOptions.isEnableActivityLifecycleTracingAutoFinish(..));
        p1.setEnableActivityLifecycleTracingAutoFinish(j0.i(..));
        p1.getProfilesSampleRate();
        if (if-nez(v5.getProfilesSampleRate(..))) goto L_25f;
        j0.j(0, v5.getLogger(..), "io.sentry.traces.profiling.sample-rate");
        if (if-eqz("io.sentry.traces.profiling.sample-rate")) goto L_25f;
        Double.valueOf(j0.j(..), SentryLevel.DEBUG);
        p1.setProfilesSampleRate(Double.valueOf(..));
      L_25f:
        p1.getProfileSessionSampleRate();
        if (if-nez(v5.getProfileSessionSampleRate(..))) goto L_276;
        j0.j(0, v5.getLogger(..), "io.sentry.traces.profiling.session-sample-rate");
        if (if-eqz("io.sentry.traces.profiling.session-sample-rate")) goto L_276;
        Double.valueOf(j0.j(..), SentryLevel.DEBUG);
        p1.setProfileSessionSampleRate(Double.valueOf(..));
      L_276:
        p1.getProfileLifecycle();
        Enum.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        j0.m(0, v5.getLogger(..), "io.sentry.traces.profiling.lifecycle", String.toLowerCase(..));
        if (if-eqz(j0.m(..))) goto L_297;
        j0.m(..).toUpperCase(Locale.ROOT);
        ProfileLifecycle.valueOf(String.toUpperCase(..));
        p1.setProfileLifecycle(ProfileLifecycle.valueOf(..));
      L_297:
        p1.isStartProfilerOnAppStart();
        j0.i(0, v5.getLogger(..), "io.sentry.traces.profiling.start-on-app-start", v5.isStartProfilerOnAppStart(..));
        p1.setStartProfilerOnAppStart(j0.i(..));
        p1.isEnableUserInteractionTracing();
        j0.i(0, v5.getLogger(..), "io.sentry.traces.user-interaction.enable", v5.isEnableUserInteractionTracing(..));
        p1.setEnableUserInteractionTracing(j0.i(..));
        p1.isEnableTimeToFullDisplayTracing();
        j0.i(0, v5.getLogger(..), "io.sentry.traces.time-to-full-display.enable", v5.isEnableTimeToFullDisplayTracing(..));
        p1.setEnableTimeToFullDisplayTracing(j0.i(..));
        j0.l(0, v5.getLogger(..), "io.sentry.traces.idle-timeout", -1L, Locale.ROOT);
        if (if-eqz("io.sentry.traces.idle-timeout")) goto L_2d1;
        Long.valueOf(j0.l(..), v11);
        p1.setIdleTimeout(Long.valueOf(..));
      L_2d1:
        j0.k(0, v5.getLogger(..), "io.sentry.traces.trace-propagation-targets");
        0.containsKey("io.sentry.traces.trace-propagation-targets");
        if (if-eqz(BaseBundle.containsKey(..))) goto L_2e3;
        if (if-nez(j0.k(..))) goto L_2e3;
        p1.setTracePropagationTargets(Collections.EMPTY_LIST);
      L_2e3:
        if (if-eqz(j0.k(..))) goto L_2e8;
        p1.setTracePropagationTargets(j0.k(..));
      L_2e8:
        j0.i(0, v5.getLogger(..), "io.sentry.traces.frames-tracking", 1);
        p1.setEnableFramesTracking(j0.i(..));
        p1.getProguardUuid();
        j0.m(0, v5.getLogger(..), "io.sentry.proguard-uuid", v5.getProguardUuid(..));
        p1.setProguardUuid(j0.m(..));
        p1.getSdkVersion();
        if (if-nez(v5.getSdkVersion(..))) goto L_309;
        new s("", "");
      L_309:
        new s(..).a();
        j0.n(0, v5.getLogger(..), "io.sentry.sdk.name", s.a(..));
        a.P(j0.n(..), "name is required.");
        d = j0.n(..);
        new s(..).b();
        j0.n(0, v5.getLogger(..), "io.sentry.sdk.version", s.b(..));
        a.P(j0.n(..), "version is required.");
        e = j0.n(..);
        p1.setSdkVersion(new s(..));
        p1.isSendDefaultPii();
        j0.i(0, v5.getLogger(..), "io.sentry.send-default-pii", v5.isSendDefaultPii(..));
        p1.setSendDefaultPii(j0.i(..));
        j0.k(0, v5.getLogger(..), "io.sentry.gradle-plugin-integrations");
        if (if-eqz(j0.k(..))) goto L_35b;
        j0.k(..).iterator();
      L_347:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_35b;
        List.iterator(..).next();
        x4.d();
        x4.d(..).a(Iterator.next(..));
      L_35b:
        p1.isEnableRootCheck();
        j0.i(0, v5.getLogger(..), "io.sentry.enable-root-check", SentryAndroidOptions.isEnableRootCheck(..));
        p1.setEnableRootCheck(j0.i(..));
        p1.isSendModules();
        j0.i(0, v5.getLogger(..), "io.sentry.send-modules", v5.isSendModules(..));
        p1.setSendModules(j0.i(..));
        p1.isEnablePerformanceV2();
        j0.i(0, v5.getLogger(..), "io.sentry.performance-v2.enable", SentryAndroidOptions.isEnablePerformanceV2(..));
        p1.setEnablePerformanceV2(j0.i(..));
        p1.isEnableAppStartProfiling();
        j0.i(0, v5.getLogger(..), "io.sentry.profiling.enable-app-start", v5.isEnableAppStartProfiling(..));
        p1.setEnableAppStartProfiling(j0.i(..));
        p1.isEnableScopePersistence();
        j0.i(0, v5.getLogger(..), "io.sentry.enable-scope-persistence", v5.isEnableScopePersistence(..));
        p1.setEnableScopePersistence(j0.i(..));
        p1.isEnableAutoTraceIdGeneration();
        j0.i(0, v5.getLogger(..), "io.sentry.traces.enable-auto-id-generation", SentryAndroidOptions.isEnableAutoTraceIdGeneration(..));
        p1.setEnableAutoTraceIdGeneration(j0.i(..));
        p1.getDeadlineTimeout();
        j0.l(0, v5.getLogger(..), "io.sentry.traces.deadline-timeout", v5.getDeadlineTimeout(..), Locale.ROOT);
        p1.setDeadlineTimeout(j0.l(..), Locale.ROOT);
        p1.getSessionReplay();
        x5.f();
        if (if-nez(x5.f(..))) goto L_3d5;
        j0.j(0, v5.getLogger(..), "io.sentry.session-replay.session-sample-rate");
        if (if-eqz("io.sentry.session-replay.session-sample-rate")) goto L_3d5;
        p1.getSessionReplay();
        Double.valueOf(j0.j(..), Locale.ROOT);
        x5.o(Double.valueOf(..));
      L_3d5:
        p1.getSessionReplay();
        x5.e();
        if (if-nez(x5.e(..))) goto L_3f4;
        j0.j(0, v5.getLogger(..), "io.sentry.session-replay.on-error-sample-rate");
        if (if-eqz("io.sentry.session-replay.on-error-sample-rate")) goto L_3f4;
        p1.getSessionReplay();
        Double.valueOf(j0.j(..), Locale.ROOT);
        x5.n(Double.valueOf(..));
      L_3f4:
        p1.getSessionReplay();
        j0.i(0, v5.getLogger(..), "io.sentry.session-replay.mask-all-text", 1);
        if (if-eqz(j0.i(..))) goto L_40d;
        c.add("android.widget.TextView");
        d.remove("android.widget.TextView");
      L_40d:
        d.add("android.widget.TextView");
        c.remove("android.widget.TextView");
      L_413:
        p1.getSessionReplay();
        j0.i(0, v5.getLogger(..), "io.sentry.session-replay.mask-all-images", 1);
        if (if-eqz(j0.i(..))) goto L_42c;
        c.add("android.widget.ImageView");
        d.remove("android.widget.ImageView");
      L_42c:
        d.add("android.widget.ImageView");
        c.remove("android.widget.ImageView");
      L_432:
        p1.getSessionReplay();
        j0.i(0, v5.getLogger(..), "io.sentry.session-replay.debug", 0);
        x5.h(j0.i(..));
        j0.m(0, v5.getLogger(..), "io.sentry.session-replay.screenshot-strategy", 0);
        if (if-eqz(j0.m(..))) goto L_466;
        j0.m(..).toLowerCase(Locale.ROOT);
        "canvas".equals(String.toLowerCase(..));
        if (if-eqz(String.equals(..))) goto L_45e;
        p1.getSessionReplay();
        m = ScreenshotStrategyType.CANVAS;
      L_45e:
        p1.getSessionReplay();
        m = ScreenshotStrategyType.PIXEL_COPY;
      L_466:
        p1.getSessionReplay();
        x5.a();
        x5.a(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_4b2;
        j0.k(0, v5.getLogger(..), "io.sentry.session-replay.network-detail-allow-urls");
        if (if-eqz(j0.k(..))) goto L_4b2;
        j0.k(..).isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_4b2;
        new ArrayList();
        j0.k(..).iterator();
      L_48b:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4a5;
        List.iterator(..).next();
        Iterator.next(..).trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_48b;
        new ArrayList(..).add(String.trim(..));
      L_4a5:
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_4b2;
        p1.getSessionReplay();
        x5.j(new ArrayList(..));
      L_4b2:
        p1.getSessionReplay();
        x5.b();
        x5.b(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_4fe;
        j0.k(0, v5.getLogger(..), "io.sentry.session-replay.network-detail-deny-urls");
        if (if-eqz(j0.k(..))) goto L_4fe;
        j0.k(..).isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_4fe;
        new ArrayList();
        j0.k(..).iterator();
      L_4d7:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4f1;
        List.iterator(..).next();
        Iterator.next(..).trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_4d7;
        new ArrayList(..).add(String.trim(..));
      L_4f1:
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_4fe;
        p1.getSessionReplay();
        x5.k(new ArrayList(..));
      L_4fe:
        p1.getSessionReplay();
        p1.getSessionReplay();
        x5.g();
        j0.i(0, v5.getLogger(..), "io.sentry.session-replay.network-capture-bodies", x5.g(..));
        x5.i(j0.i(..));
        p1.getSessionReplay();
        x5.c();
        x5.c(..).size();
        x5.s.size();
        if (if-ne(List.size(..), List.size(..))) goto L_55f;
        j0.k(0, v5.getLogger(..), "io.sentry.session-replay.network-request-headers");
        if (if-eqz(j0.k(..))) goto L_55f;
        new ArrayList();
        j0.k(..).iterator();
      L_538:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_552;
        List.iterator(..).next();
        Iterator.next(..).trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_538;
        new ArrayList(..).add(String.trim(..));
      L_552:
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_55f;
        p1.getSessionReplay();
        x5.l(new ArrayList(..));
      L_55f:
        p1.getSessionReplay();
        x5.d();
        x5.d(..).size();
        x5.s.size();
        if (if-ne(List.size(..), List.size(..))) goto L_5b1;
        j0.k(0, v5.getLogger(..), "io.sentry.session-replay.network-response-headers");
        if (if-eqz(j0.k(..))) goto L_5b1;
        j0.k(..).isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_5b1;
        new ArrayList();
        j0.k(..).iterator();
      L_58a:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5a4;
        List.iterator(..).next();
        Iterator.next(..).trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_58a;
        new ArrayList(..).add(String.trim(..));
      L_5a4:
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_5b1;
        p1.getSessionReplay();
        x5.m(new ArrayList(..));
      L_5b1:
        j0.k(0, v5.getLogger(..), "io.sentry.ignored-errors");
        p1.setIgnoredErrors(j0.k(..));
        j0.k(0, v5.getLogger(..), "io.sentry.in-app-includes");
        if (if-eqz(j0.k(..))) goto L_5dc;
        j0.k(..).isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_5dc;
        j0.k(..).iterator();
      L_5cc:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5dc;
        List.iterator(..).next();
        p1.addInAppInclude(Iterator.next(..));
      L_5dc:
        j0.k(0, v5.getLogger(..), "io.sentry.in-app-excludes");
        if (if-eqz(j0.k(..))) goto L_5fe;
        j0.k(..).isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_5fe;
        j0.k(..).iterator();
      L_5ee:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5fe;
        List.iterator(..).next();
        p1.addInAppExclude(Iterator.next(..));
      L_5fe:
        p1.getLogs();
        p1.getLogs();
        o5.a();
        j0.i(0, v5.getLogger(..), "io.sentry.logs.enabled", o5.a(..));
        o5.b(j0.i(..));
        p1.getMetrics();
        p1.getMetrics();
        p5.a();
        j0.i(0, v5.getLogger(..), "io.sentry.metrics.enabled", p5.a(..));
        p5.b(j0.i(..));
        p1.getFeedbackOptions();
        u4.b();
        j0.i(0, v5.getLogger(..), "io.sentry.feedback.is-name-required", u4.b(..));
        u4.h(j0.i(..));
        u4.e();
        j0.i(0, v5.getLogger(..), "io.sentry.feedback.show-name", u4.e(..));
        u4.k(j0.i(..));
        u4.a();
        j0.i(0, v5.getLogger(..), "io.sentry.feedback.is-email-required", u4.a(..));
        u4.g(j0.i(..));
        u4.d();
        j0.i(0, v5.getLogger(..), "io.sentry.feedback.show-email", u4.d(..));
        u4.j(j0.i(..));
        u4.f();
        j0.i(0, v5.getLogger(..), "io.sentry.feedback.use-sentry-user", u4.f(..));
        u4.l(j0.i(..));
        u4.c();
        j0.i(0, v5.getLogger(..), "io.sentry.feedback.show-branding", u4.c(..));
        u4.i(j0.i(..));
      L_67a:
        p1.getLogger();
        r0.f(SentryLevel.INFO, "Retrieving configuration from AndroidManifest.xml", u4.c(..));
        return;
      L_688:
        p1.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to read configuration from android manifest metadata.", v5.getLogger(..));
        return;
    }

    public static int d(String p0, String p1) {
        j0.a(p0, SentryLevel.ERROR, p1, 0);
        j0.b(SentryLogLevel.ERROR, p1, 0);
        Log.e(p0, p1);
        return Log.e(..);
    }

    public static int e(String p0, String p1, Throwable p2) {
        j0.a(p0, SentryLevel.ERROR, p1, p2);
        j0.b(SentryLogLevel.ERROR, p1, p2);
        Log.e(p0, p1, p2);
        return Log.e(..);
    }

    public static String f(r0 p0) {
        Build.MODEL.split(" ", -1);
        return p0;
        p0.d(SentryLevel.ERROR, "Error getting device family.", String.split(..));
        return 0;
    }

    public static ActivityManager$MemoryInfo g(Context p0, r0 p1) {
        p0.getSystemService("activity");
        new ActivityManager$MemoryInfo();
        if (if-eqz(Context.getSystemService(..))) goto L_18;
        Context.getSystemService(..).getMemoryInfo(new ActivityManager$MemoryInfo(..));
        return new ActivityManager$MemoryInfo(..);
      L_18:
        p1.f(SentryLevel.INFO, "Error getting MemoryInfo.", 0);
        return 0;
      L_21:
        p1.d(SentryLevel.ERROR, "Error getting MemoryInfo.", SentryLevel.INFO);
        return 0;
    }

    public static boolean h() {
        new ActivityManager$RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(new ActivityManager$RunningAppProcessInfo(..));
        if (if-ne(importance, 100)) goto L_10;
      L_10:
        return 1;
    }

    public static boolean i(Bundle p0, r0 p1, String p2, boolean p3) {
        p0.getBoolean(p2, p3);
        new StringBuilder();
        new StringBuilder(..).append(p2);
        new StringBuilder(..).append(" read: ");
        new StringBuilder(..).append(BaseBundle.getBoolean(..));
        new StringBuilder(..).toString();
        p1.f(SentryLevel.DEBUG, StringBuilder.toString(..), 0);
        return BaseBundle.getBoolean(..);
    }

    public static double j(Bundle p0, r0 p1, String p2) {
        p0.getFloat(p2, -1.0f);
        Float.valueOf(Bundle.getFloat(..));
        Float.valueOf(..).doubleValue();
        if (if-nez(Color(0xBFF00000))) goto L_21;
        p0.getInt(p2, -1);
        Integer.valueOf(BaseBundle.getInt(..));
        Integer.valueOf(..).doubleValue();
      L_21:
        new StringBuilder();
        new StringBuilder(..).append(p2);
        new StringBuilder(..).append(" read: ");
        new StringBuilder(..).append(Integer.doubleValue(..), v1);
        new StringBuilder(..).toString();
        p1.f(SentryLevel.DEBUG, StringBuilder.toString(..), 0);
        return Integer.doubleValue(..);
    }

    public static List k(Bundle p0, r0 p1, String p2) {
        p0.getString(p2);
        g.d(p2, " read: ", BaseBundle.getString(..));
        p1.f(SentryLevel.DEBUG, g.d(..), 0);
        if (if-eqz(BaseBundle.getString(..))) goto L_20;
        BaseBundle.getString(..).split(",", -1);
        Arrays.asList(String.split(..));
        return Arrays.asList(..);
      L_20:
        return 0;
    }

    public static long l(Bundle p0, r0 p1, String p2, long p3) {
        p0.getInt(p2, p3);
        new StringBuilder();
        new StringBuilder(..).append(p2);
        new StringBuilder(..).append(" read: ");
        new StringBuilder(..).append(p3, v5);
        new StringBuilder(..).toString();
        p1.f(SentryLevel.DEBUG, StringBuilder.toString(..), 0);
        return p3;
    }

    public static String m(Bundle p0, r0 p1, String p2, String p3) {
        p0.getString(p2, p3);
        g.d(p2, " read: ", BaseBundle.getString(..));
        p1.f(SentryLevel.DEBUG, g.d(..), 0);
        return BaseBundle.getString(..);
    }

    public static String n(Bundle p0, r0 p1, String p2, String p3) {
        p0.getString(p2, p3);
        g.d(p2, " read: ", BaseBundle.getString(..));
        p1.f(SentryLevel.DEBUG, g.d(..), 0);
        return BaseBundle.getString(..);
    }

    public static int o(String p0, String p1) {
        j0.a(p0, SentryLevel.WARNING, p1, 0);
        j0.b(SentryLogLevel.WARN, p1, 0);
        Log.w(p0, p1);
        return Log.w(..);
    }

    public static void p(String p0, String p1, Throwable p2) {
        j0.a(p0, SentryLevel.WARNING, p1, p2);
        j0.b(SentryLogLevel.WARN, p1, p2);
        return;
    }

    public static void q(String p0, String p1, Throwable p2) {
        j0.a(p0, SentryLevel.ERROR, p1, p2);
        j0.b(SentryLogLevel.FATAL, p1, p2);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_493 (orig: k)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_493
package io.sentry.android.core;

public abstract class AppClass_493 /* orig: k */ {
    public static final int[] a;

    static <clinit>() {
        SentryLevel.values();
        a = SentryLevel.values(..);
        SentryLevel.INFO.ordinal();
        SentryLevel.WARNING.ordinal();
        SentryLevel.ERROR.ordinal();
        SentryLevel.FATAL.ordinal();
        SentryLevel.DEBUG.ordinal();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_494 (orig: k0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_494
package io.sentry.android.core;

public final class AppClass_494 /* orig: k0 */ {
    public static final k0 b;
    public Object a;

    static <clinit>() {
        new Object();
        b = new Object(..);
        return;
    }

    public k0() {
        Looper.getMainLooper();
        new Object();
        new Handler(Looper.getMainLooper(..));
        a = new Handler(..);
        return;
    }

    public void a(Activity p0) {
        if (if-eqz(a)) goto L_d;
        a.get();
        if (if-ne(Reference.get(..), p0)) goto L_d;
        return;
      L_d:
        new WeakReference(p0);
        a = new WeakReference(..);
        return;
    }

    public boolean isConnected() {
        a.getConnectionStatusProvider();
        m0.I();
        m0.I(..).ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1f;
        if (if-eq(Enum.ordinal(..), 2)) goto L_1f;
        if (if-eq(Enum.ordinal(..), 3)) goto L_1f;
        return 0;
      L_1f:
        return 1;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_495 (orig: l)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_495
package io.sentry.android.core;

public final class AppClass_495 /* orig: l */ {
    public final int d;
    public b0 e;

    public l(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        e.b(5000L, v1);
        return;
        e.b(5000L, v1);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_496 (orig: l0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_496
package io.sentry.android.core;

public final class AppClass_496 /* orig: l0 */ {
    public Context d;
    public h0 e;
    public SentryAndroidOptions i;
    public Future v;
    public e w;

    public final c0 A(c0 p0, f0 p1) {
        l0.c(p0, p1);
        if (if-eqz(l0.c(..))) goto L_9;
        l0.a(p0, p1);
      L_9:
        l0.b(p0, 0, l0.c(..));
        return p0;
    }

    public final void a(d4 p0, f0 p1) {
        e.d();
        if (if-nez(c.d(..))) goto L_d;
        new Object();
      L_d:
        j0.b.b(d);
        w = b92.b(..);
        d.b();
        d.b(..).a(i);
        d.a(..).c();
        if (if-eqz(e.c(..))) goto L_58;
        d.a(..).c();
        if (if-eqz(e.c(..))) goto L_3c;
        new c5(e, v5);
      L_3c:
      L_3d:
        if (if-nez(0)) goto L_41;
      L_41:
        Double.valueOf(d, 0);
        Double.valueOf(..).longValue();
        a.w(Double.longValue(..), 0);
      L_56:
        e = a.w(..);
      L_58:
        a.E(p1);
        if (if-nez(a.E(..))) goto L_74;
        if (if-nez(O)) goto L_74;
        if (if-eqz(v)) goto L_74;
        Boolean.booleanValue();
        Boolean.valueOf(Boolean.booleanValue(..));
        O = Boolean.valueOf(..);
      L_74:
        i.getLogger();
        e.getClass();
        d.getPackageManager();
        d.getPackageName();
        PackageManager$PackageInfoFlags.of(4096L, v7);
        Context.getPackageManager(..).getPackageInfo(Context.getPackageName(..), PackageManager$PackageInfoFlags.of(..));
        r0.d(SentryLevel.ERROR, "Error getting package info.", PackageManager.getPackageInfo(..));
      L_9d:
        if (if-eqz(0)) goto L_138;
        e.getClass();
        0.getLongVersionCode();
        Long.toString(PackageInfo.getLongVersionCode(..), SentryLevel.ERROR);
        if (if-nez(P)) goto L_b0;
        P = Long.toString(..);
      L_b0:
        if (if-eqz(v)) goto L_ca;
        Future.get();
        i.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to retrieve device info", Future.get(..));
      L_ca:
        v5.getLogger();
        r0.f(SentryLevel.ERROR, "Failed to retrieve device info", SentryLevel.ERROR);
      L_d5:
        d = packageName;
        A = versionName;
        0.getLongVersionCode();
        Long.toString(PackageInfo.getLongVersionCode(..), SentryLevel.ERROR);
        B = Long.toString(..);
        new HashMap();
        if (if-eqz(requestedPermissions)) goto L_11c;
        if (if-lez(PackageInfo.getLongVersionCode(..))) goto L_11c;
        if (if-eqz(requestedPermissionsFlags)) goto L_11c;
        if (if-lez(PackageInfo.getLongVersionCode(..))) goto L_11c;
      L_fa:
        if (if-ge(0, PackageInfo.getLongVersionCode(..))) goto L_11c;
        PackageInfo.getLongVersionCode(..).lastIndexOf(46);
        PackageInfo.getLongVersionCode(..).substring(String.lastIndexOf(..));
        if (if-ne(String.lastIndexOf(..), 2)) goto L_114;
      L_114:
      L_116:
        new HashMap(..).put(String.substring(..), "not_granted");
      L_11c:
        L = new HashMap(..);
        if (if-eqz(Future.get(..))) goto L_138;
        if (if-eqz(f)) goto L_138;
        Boolean.valueOf(a);
        P = Boolean.valueOf(..);
        if (if-eqz(b)) goto L_138;
        Arrays.asList(b);
        Q = Arrays.asList(..);
      L_138:
        e.m(new Object(..));
        return;
    }

    public final void b(d4 p0, boolean p1, boolean p2) {
        if (if-nez(M)) goto L_f;
        new Object();
        M = new Object(..);
      L_f:
        if (if-nez(e)) goto L_2a;
        i.getRuntimeManager();
        new e(2);
        e = this;
        VarHandle.storeStoreFence();
        b.b(new e(..));
        e = b.b(..);
      L_2a:
        if (if-nez(v)) goto L_38;
        i.isSendDefaultPii();
        if (if-eqz(v5.isSendDefaultPii(..))) goto L_38;
        v = "{{auto}}";
      L_38:
        e.e();
        if (if-nez(c.e(..))) goto L_bd;
        if (if-eqz(v)) goto L_5e;
        Future.get();
        Future.get(..).a(p1, p2);
        e.o(n0.a(..));
        i.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to retrieve device info", n0.a(..));
      L_5e:
        i.getLogger();
        r0.f(SentryLevel.ERROR, "Failed to retrieve device info", SentryLevel.ERROR);
      L_69:
        e.g();
        if (if-eqz(v)) goto L_88;
        Future.get();
        e.r(g);
        i.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to retrieve os system", g);
      L_88:
        i.getLogger();
        r0.f(SentryLevel.ERROR, "Failed to retrieve device info", SentryLevel.ERROR);
      L_93:
        if (if-eqz(c.g(..))) goto L_bd;
        if (if-eqz(d)) goto L_b8;
        d.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_b8;
        new StringBuilder("os_");
        d.trim();
        String.trim(..).toLowerCase(Locale.ROOT);
        new StringBuilder(..).append(String.toLowerCase(..));
        new StringBuilder(..).toString();
      L_b8:
      L_ba:
        e.k(c.g(..), "os_1");
      L_bd:
        if (if-eqz(v)) goto L_115;
        Future.get();
        if (if-eqz(e)) goto L_120;
        new HashMap();
        String.valueOf(a);
        new HashMap(..).put("isSideLoaded", String.valueOf(..));
        if (if-eqz(b)) goto L_e4;
        new HashMap(..).put("installerStore", b);
      L_e4:
        new HashMap(..).entrySet();
        HashMap.entrySet(..).iterator();
      L_ec:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_120;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        p0.c(Map$Entry.getKey(..), Map$Entry.getValue(..));
        i.getLogger();
        r0.d(SentryLevel.ERROR, "Error getting side loaded info.", Set.iterator(..));
      L_115:
        i.getLogger();
        r0.f(SentryLevel.ERROR, "Failed to retrieve device info", SentryLevel.ERROR);
      L_120:
        return;
    }

    public final boolean c(d4 p0, f0 p1) {
        a.R(p1);
        if (if-eqz(a.R(..))) goto L_8;
        return 1;
      L_8:
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", v2);
        return 0;
    }

    public final w5 e(w5 p0, f0 p1) {
        l0.c(p0, p1);
        if (if-eqz(l0.c(..))) goto L_9;
        l0.a(p0, p1);
      L_9:
        l0.b(p0, 0, l0.c(..));
        return p0;
    }

    public final d5 g(d5 p0) {
        new a5(SentryAttributeType.STRING, Build.BRAND);
        p0.a("device.brand", new a5(..));
        SentryAttributeType.STRING.apiName();
        new a5(SentryAttributeType.apiName(..), Build.MODEL);
        p0.a("device.model", new a5(..));
        w.a();
        SentryAttributeType.STRING.apiName();
        new a5(SentryAttributeType.apiName(..), e.a(..));
        p0.a("device.family", new a5(..));
        i.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to retrieve device info", e.a(..));
      L_41:
        new a5(SentryAttributeType.STRING, "Android");
        p0.a("os.name", new a5(..));
        SentryAttributeType.STRING.apiName();
        new a5(SentryAttributeType.apiName(..), Build$VERSION.RELEASE);
        p0.a("os.version", new a5(..));
        i.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to retrieve os system", "os.version");
      L_6c:
        return p0;
    }

    public final z4 p(z4 p0) {
        new a5(SentryAttributeType.STRING, Build.BRAND);
        p0.a("device.brand", new a5(..));
        SentryAttributeType.STRING.apiName();
        new a5(SentryAttributeType.apiName(..), Build.MODEL);
        p0.a("device.model", new a5(..));
        w.a();
        SentryAttributeType.STRING.apiName();
        new a5(SentryAttributeType.apiName(..), e.a(..));
        p0.a("device.family", new a5(..));
        i.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to retrieve device info", e.a(..));
      L_41:
        new a5(SentryAttributeType.STRING, "Android");
        p0.a("os.name", new a5(..));
        SentryAttributeType.STRING.apiName();
        new a5(SentryAttributeType.apiName(..), Build$VERSION.RELEASE);
        p0.a("os.version", new a5(..));
        i.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to retrieve os system", "os.version");
      L_6c:
        return p0;
    }

    public final q4 w(q4 p0, f0 p1) {
        l0.c(p0, p1);
        if (if-eqz(l0.c(..))) goto L_66;
        l0.a(p0, p1);
        if (if-eqz(W)) goto L_12;
      L_12:
      L_13:
        if (if-eqz(0)) goto L_66;
        a.E(p1);
        if (if-eqz(W)) goto L_1f;
      L_1f:
        a.iterator();
      L_23:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_66;
        ArrayList.iterator(..).next();
        d.a.getClass();
        if (if-eqz(d)) goto L_4e;
        d.longValue();
        Looper.getMainLooper();
        Looper.getMainLooper(..).getThread();
        Looper.getThread(..).getId();
        if (if-nez(Long.longValue(..))) goto L_4e;
      L_4e:
      L_4f:
        if (if-nez(A)) goto L_59;
        Boolean.valueOf(0);
        A = Boolean.valueOf(..);
      L_59:
        if (if-nez(a.E(..))) goto L_23;
        if (if-nez(L)) goto L_23;
        Boolean.valueOf(0);
        L = Boolean.valueOf(..);
      L_66:
        l0.b(p0, 1, l0.c(..));
        p0.d();
        if (if-eqz(q4.d(..))) goto L_aa;
        q4.d(..).size();
        if (if-le(ArrayList.size(..), 1)) goto L_aa;
        db0.e(1, q4.d(..));
        "java.lang".equals(i);
        if (if-eqz(String.equals(..))) goto L_aa;
        if (if-eqz(w)) goto L_aa;
        if (if-eqz(d)) goto L_aa;
        d.iterator();
      L_91:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_aa;
        List.iterator(..).next();
        String.equals(A);
        if (if-eqz(String.equals(..))) goto L_91;
        Collections.reverse(q4.d(..));
      L_aa:
        return p0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_497 (orig: m)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_497
package io.sentry.android.core;

public final class AppClass_497 /* orig: m */ extends e {
    public final void a(boolean p0) {
        d0.w.w(this);
        e.a(p0);
        return;
    }

    public final void g() {
        return;
    }

    public final void p() {
        d.getExecutorService();
        new l(0);
        e = this;
        VarHandle.storeStoreFence();
        b1.submit(new l(..));
        return;
        d.getLogger();
        r0.b(SentryLevel.ERROR, this, "Failed to submit log flush in onBackground()", 0);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_498 (orig: m0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_498
package io.sentry.android.core;

public abstract class AppClass_498 /* orig: m0 */ {
    public static final int[] a;

    static <clinit>() {
        IConnectionStatusProvider$ConnectionStatus.values();
        a = IConnectionStatusProvider$ConnectionStatus.values(..);
        Enum.ordinal();
        Enum.ordinal();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_499 (orig: n)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_499
package io.sentry.android.core;

public final class AppClass_499 /* orig: n */ {
    public final void a() {
        return;
    }

    public final void b(y2 p0) {
        Runtime.getRuntime();
        Runtime.getRuntime(..).totalMemory();
        Runtime.getRuntime();
        Runtime.getRuntime(..).freeMemory();
        Debug.getNativeHeapSize();
        Debug.getNativeHeapFreeSize();
        Long.valueOf(Runtime.totalMemory(..), v1);
        b = Long.valueOf(..);
        Long.valueOf(Debug.getNativeHeapSize(..), v3);
        c = Long.valueOf(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_500 (orig: n0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_500
package io.sentry.android.core;

public final class AppClass_500 /* orig: n0 */ {
    public static n0 i;
    public static final AutoClosableReentrantLock j;
    public final Context a;
    public final SentryAndroidOptions b;
    public final h0 c;
    public final Boolean d;
    public final i0 e;
    public final i0 f;
    public final n g;
    public final Long h;

    static <clinit>() {
        new ReentrantLock();
        j = new ReentrantLock(..);
        return;
    }

    public n0(Context p0, SentryAndroidOptions p1) {
        new Object();
        a = p0;
        b = p1;
        p1.getLogger();
        new h0(v5.getLogger(..));
        c = new h0(..);
        e.c.a();
        new Object();
        d = "Android";
        e = Build$VERSION.RELEASE;
        v = Build.DISPLAY;
        p1.getLogger();
        System.getProperty("os.version");
        new File("/proc/version");
        new File(..).canRead();
        if (if-nez(File.canRead(..))) goto L_48;
      L_48:
        new FileReader(new File(..));
        new BufferedReader(new FileReader(..));
        new BufferedReader(..).readLine();
        new BufferedReader(..).close();
        new BufferedReader(..).close();
        BufferedReader.readLine(..).addSuppressed(BufferedReader.readLine(..));
      L_67:
        throw BufferedReader.readLine(..);
      L_68:
        r0.d(SentryLevel.ERROR, "Exception while attempting to read kernel information", BufferedReader.readLine(..));
      L_6f:
        if (if-eqz(BufferedReader.readLine(..))) goto L_73;
        w = BufferedReader.readLine(..);
      L_73:
        p1.isEnableRootCheck();
        if (if-eqz(SentryAndroidOptions.isEnableRootCheck(..))) goto L_192;
        p1.getLogger();
        Runtime.getRuntime();
        new Object();
        a = a;
        a.P(c, "The BuildInfoProvider is required.");
        a.P(v5.getLogger(..), "The Logger is required.");
        b = v13;
        a.P(Runtime.getRuntime(..), "The Runtime is required.");
        c = Runtime.getRuntime(..);
        VarHandle.storeStoreFence();
        if (if-eqz(Build.TAGS)) goto L_df;
        Build.TAGS.contains("test-keys");
        if (if-eqz(String.contains(..))) goto L_df;
      L_df:
      L_e0:
        if (if-ge(0, 12)) goto L_102;
        new File(v13);
        new File(..).exists();
        if (if-eqz(File.exists(..))) goto L_ff;
        r0.b(SentryLevel.ERROR, File.exists(..), "Error when trying to check if root file %s exists.", v13);
      L_ff:
      L_102:
        c.exec(r0.b(..));
        Runtime.exec(..).getInputStream();
        new InputStreamReader(Process.getInputStream(..), h.d);
        new BufferedReader(new InputStreamReader(..));
        new BufferedReader(..).readLine();
        if (if-eqz(BufferedReader.readLine(..))) goto L_128;
      L_128:
      L_129:
        new BufferedReader(..).close();
        Runtime.exec(..).destroy();
        new BufferedReader(..).close();
        0.addSuppressed(0);
      L_13c:
        throw 0;
      L_142:
        r0.d(SentryLevel.DEBUG, "Error when trying to check if SU exists.", 0);
        if (if-eqz(0)) goto L_15d;
      L_14b:
        0.destroy();
      L_151:
        r0.f(SentryLevel.DEBUG, "SU isn't found on this Device.", "Error when trying to check if SU exists.");
        if (if-eqz(0)) goto L_15d;
      L_15d:
      L_15e:
        if (if-nez(0)) goto L_184;
        a.getPackageManager();
        if (if-eqz(Context.getPackageManager(..))) goto L_17e;
      L_16c:
        if (if-ge(0, 0)) goto L_17e;
        PackageManager$PackageInfoFlags.of(0L, h.d);
        Context.getPackageManager(..).getPackageInfo("SU isn't found on this Device.", PackageManager$PackageInfoFlags.of(..));
      L_17e:
      L_17f:
        if (if-eqz(0)) goto L_182;
      L_182:
      L_184:
      L_185:
        Boolean.valueOf(1);
        A = Boolean.valueOf(..);
      L_18c:
        if (if-eqz(0)) goto L_191;
        0.destroy();
      L_191:
        throw Boolean.valueOf(..);
      L_192:
        g = new Object(..);
        c.a();
        d = h0.a(..);
        p1.getLogger();
        c.getClass();
        j0.a.b(p0);
        p0.getPackageManager();
        if (if-eqz(b92.b(..))) goto L_1d6;
        if (if-eqz(Context.getPackageManager(..))) goto L_1d6;
        Context.getPackageManager(..).getInstallerPackageName(packageName);
        if (if-nez(PackageManager.getInstallerPackageName(..))) goto L_1be;
      L_1be:
      L_1bf:
        new Object();
        a = 0;
        b = PackageManager.getInstallerPackageName(..);
        VarHandle.storeStoreFence();
        r0.f(SentryLevel.DEBUG, "%s package isn't installed.", VarHandle.storeStoreFence(..));
      L_1d6:
      L_1d7:
        e = 0;
        c.getClass();
        j0.c.b(p0);
        j0.a.b(p0);
        if (if-eqz(b92.b(..))) goto L_209;
        if (if-eqz(b92.b(..))) goto L_1fc;
        if (if-eqz(metaData)) goto L_1fc;
        metaData.getBoolean("com.android.vending.splits.required");
      L_1fc:
        new Object();
        a = BaseBundle.getBoolean(..);
        b = splitNames;
        VarHandle.storeStoreFence();
      L_209:
      L_20a:
        f = 0;
        p1.getLogger();
        j0.g(p0, v5.getLogger(..));
        if (if-eqz(j0.g(..))) goto L_21f;
        Long.valueOf(totalMem, splitNames);
        h = Long.valueOf(..);
      L_21f:
        h = 0;
      L_221:
        return;
    }

    public static Float b(Intent p0, v5 p1) {
        p0.getIntExtra("level", -1);
        p0.getIntExtra("scale", -1);
        if (if-eq(Intent.getIntExtra(..), -1)) goto L_20;
        if (if-ne(Intent.getIntExtra(..), -1)) goto L_13;
      L_13:
        Float.valueOf(Intent.getIntExtra(..));
        return Float.valueOf(..);
      L_20:
        return 0;
      L_21:
        p1.getLogger();
        r0.d(SentryLevel.ERROR, "Error getting device battery level.", Float.valueOf(..));
        return 0;
    }

    public static n0 c(Context p0, SentryAndroidOptions p1) {
        if (if-nez(n0.i)) goto L_2c;
        n0.j.a();
        if (if-nez(n0.i)) goto L_1f;
        p0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_17;
      L_17:
        new n0(Context.getApplicationContext(..), p1);
        i = new n0(..);
      L_1f:
        AutoClosableReentrantLock.a(..).close();
      L_23:
        AutoClosableReentrantLock.a(..).close();
        Context.getApplicationContext(..).addSuppressed(p1);
      L_2b:
        throw Context.getApplicationContext(..);
      L_2c:
        return n0.i;
    }

    public static Boolean d(Intent p0, v5 p1) {
        p0.getIntExtra("plugged", -1);
        if (if-eq(Intent.getIntExtra(..), 1)) goto L_f;
        if (if-ne(Intent.getIntExtra(..), 2)) goto L_e;
      L_e:
      L_f:
        Boolean.valueOf(0);
        return Boolean.valueOf(..);
        p1.getLogger();
        r0.d(SentryLevel.ERROR, "Error getting device charging state.", Boolean.valueOf(..));
        return 0;
    }

    public final e a(boolean p0, boolean p1) {
        new Object();
        e = Build.MANUFACTURER;
        i = Build.BRAND;
        b.getLogger();
        j0.f(v5.getLogger(..));
        v = j0.f(..);
        w = Build.MODEL;
        A = Build.ID;
        B = Build.SUPPORTED_ABIS;
        c.getClass();
        new StringBuilder();
        new StringBuilder(..).append(Build.SOC_MANUFACTURER);
        new StringBuilder(..).append(" ");
        new StringBuilder(..).append(Build.SOC_MODEL);
        new StringBuilder(..).toString();
        l0 = StringBuilder.toString(..);
        a.getResources();
        Context.getResources(..).getConfiguration();
        if (if-eq(orientation, 1)) goto L_5e;
        if (if-eq(orientation, 2)) goto L_5a;
      L_5a:
      L_5c:
      L_5e:
      L_61:
        if (if-nez(Device$DeviceOrientation.LANDSCAPE)) goto L_83;
        b.getLogger();
        r0.f(SentryLevel.INFO, "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)", v6);
      L_74:
      L_78:
        b.getLogger();
        r0.d(SentryLevel.ERROR, "Error getting device orientation.", v5.getLogger(..));
      L_83:
        O = 0;
        if (if-eqz(d)) goto L_8b;
        P = d;
      L_8b:
        b.getLogger();
        a.getResources();
        Context.getResources(..).getDisplayMetrics();
        r0.d(SentryLevel.ERROR, "Error getting DisplayMetrics.", Resources.getDisplayMetrics(..));
      L_a1:
        if (if-eqz(0)) goto L_c3;
        Integer.valueOf(widthPixels);
        Y = Integer.valueOf(..);
        Integer.valueOf(heightPixels);
        Z = Integer.valueOf(..);
        Float.valueOf(density);
        a0 = Float.valueOf(..);
        Integer.valueOf(densityDpi);
        b0 = Integer.valueOf(..);
      L_c3:
        System.currentTimeMillis();
        SystemClock.elapsedRealtime();
        a.w(System.currentTimeMillis(..), SentryLevel.ERROR);
        b.getLogger();
        r0.b(SentryLevel.ERROR, a.w(..), "Error getting the device's boot time.", "Error getting device orientation.");
      L_e0:
        c0 = 0;
        a.getResources();
        Context.getResources(..).getConfiguration();
        Resources.getConfiguration(..).getLocales();
        Configuration.getLocales(..).isEmpty();
        if (if-nez(LocaleList.isEmpty(..))) goto L_101;
        Configuration.getLocales(..).get(0);
        Calendar.getInstance(LocaleList.get(..));
        Calendar.getInstance(..).getTimeZone();
      L_101:
        Calendar.getInstance();
        Calendar.getInstance(..).getTimeZone();
      L_109:
        d0 = Calendar.getTimeZone(..);
        if (if-nez(e0)) goto L_134;
        b.getRuntimeManager();
        new e(3);
        e = this;
        VarHandle.storeStoreFence();
        b.b(new e(..));
        b.getLogger();
        r0.d(SentryLevel.ERROR, "Error getting installationId.", b.b(..));
      L_132:
        e0 = 0;
      L_134:
        Locale.getDefault();
        if (if-nez(f0)) goto L_142;
        Locale.getDefault(..).toString();
        f0 = Locale.toString(..);
      L_142:
        e.c.a();
        e.a(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_168;
        Collections.max(e.a(..));
        Collections.max(..).doubleValue();
        Double.valueOf(Integer.doubleValue(..), SentryLevel.ERROR);
        j0 = Double.valueOf(..);
        e.a(..).size();
        Integer.valueOf(ArrayList.size(..));
        i0 = Integer.valueOf(..);
      L_168:
        Q = h;
        if (if-eqz(p0)) goto L_211;
        b.isCollectAdditionalContext();
        if (if-eqz(SentryAndroidOptions.isCollectAdditionalContext(..))) goto L_211;
        b.isCollectExternalStorageContext();
        new IntentFilter("android.intent.action.BATTERY_CHANGED");
        a.registerReceiver(0, new IntentFilter(..), 0, 0, 4);
        if (if-eqz(Context.registerReceiver(..))) goto L_1b6;
        n0.b(Context.registerReceiver(..), b);
        L = n0.b(..);
        n0.d(Context.registerReceiver(..), b);
        M = n0.d(..);
        Context.registerReceiver(..).getIntExtra("temperature", -1);
        if (if-eq(Intent.getIntExtra(..), -1)) goto L_1b3;
        Float.valueOf(Intent.getIntExtra(..));
        b.getLogger();
        r0.d(SentryLevel.ERROR, "Error getting battery temperature.", Float.valueOf(..));
      L_1b3:
      L_1b4:
        h0 = 0;
      L_1b6:
        b.getConnectionStatusProvider();
        m0.I();
        m0.I(..).ordinal();
        if (if-eq(m0.a, 1)) goto L_1ce;
        if (if-eq(m0.a, 2)) goto L_1cb;
      L_1cb:
      L_1ce:
      L_1d0:
        N = Boolean.FALSE;
        b.getLogger();
        j0.g(a, v5.getLogger(..));
        if (if-eqz(j0.g(..))) goto L_1ee;
        if (if-eqz(p1)) goto L_1ee;
        Long.valueOf(availMem, Enum.ordinal(..));
        R = Long.valueOf(..);
        Boolean.valueOf(lowMemory);
        T = Boolean.valueOf(..);
      L_1ee:
        b.getRuntimeManager();
        new pk3(2);
        i = this;
        v = new Object(..);
        e = SentryAndroidOptions.isCollectExternalStorageContext(..);
        VarHandle.storeStoreFence();
        b.d(new pk3(..));
        if (if-nez(g0)) goto L_211;
        b.getConnectionStatusProvider();
        m0.u();
        g0 = m0.u(..);
      L_211:
        return new Object(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_501 (orig: o)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_501
package io.sentry.android.core;

public final class AppClass_501 /* orig: o */ extends d {
    public final void a(boolean p0) {
        d0.w.w(this);
        d.a(p0);
        return;
    }

    public final void g() {
        return;
    }

    public final void p() {
        d.getExecutorService();
        new l(1);
        e = this;
        VarHandle.storeStoreFence();
        b1.submit(new l(..));
        return;
        d.getLogger();
        r0.b(SentryLevel.ERROR, this, "Failed to submit metrics flush in onBackground()", 0);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_502 (orig: o0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_502
package io.sentry.android.core;

public abstract class AppClass_502 /* orig: o0 */ extends ContentProvider {
    public final c d;

    public o0() {
        new ContentProvider();
        new h0(i2.d);
        new Object();
        VarHandle.storeStoreFence();
        d = new Object(..);
        return;
    }

    public final int delete(Uri p0, String p1, String[] p2) {
        d.getClass();
        return 0;
    }

    public final Uri insert(Uri p0, ContentValues p1) {
        d.getClass();
        return 0;
    }

    public final Cursor query(Uri p0, String[] p1, String p2, String[] p3, String p4) {
        d.getClass();
        return 0;
    }

    public final int update(Uri p0, ContentValues p1, String p2, String[] p3) {
        d.getClass();
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_503 (orig: p)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_503
package io.sentry.android.core;

public final class AppClass_503 /* orig: p */ {
    public final int d;
    public Context e;

    public p(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final Object run() {
        s0.a(e);
        return s0.a(..);
        s0.a(..).getCacheDir();
        new File(Context.getCacheDir(..), "sentry");
        new File(..).getAbsolutePath();
        return File.getAbsolutePath(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_504 (orig: p0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_504
package io.sentry.android.core;

public final class AppClass_504 /* orig: p0 */ {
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
// CLASS: io.sentry.android.core.AppClass_505 (orig: q)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_505
package io.sentry.android.core;

public final class AppClass_505 /* orig: q */ {
    public SentryAndroidOptions d;

    public Object c() {
        d.getOutboxPath();
        if (if-nez(v5.getOutboxPath(..))) goto L_19;
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Outbox path is null, the startup crash marker file does not exist", v3);
      L_19:
        new File(SentryLevel.DEBUG, "startup_crash");
        v5.getRuntimeManager();
        new w3(3);
        e = new File(..);
        VarHandle.storeStoreFence();
        b.b(new w3(..));
        b.b(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_69;
        v5.getRuntimeManager();
        new w3(4);
        e = new File(..);
        VarHandle.storeStoreFence();
        b.b(new w3(..));
        b.b(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_69;
        v5.getLogger();
        new File(..).getAbsolutePath();
        r0.f(SentryLevel.ERROR, "Failed to delete the startup crash marker file. %s.", v2);
      L_69:
        v5.getLogger();
        r0.d(SentryLevel.ERROR, "Error reading/deleting the startup crash marker file on the disk", Boolean.booleanValue(..));
      L_77:
        Boolean.valueOf(Boolean.booleanValue(..));
        return Boolean.valueOf(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_506 (orig: q0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_506
package io.sentry.android.core;

public final class AppClass_506 /* orig: q0 */ extends FileObserver {
    public String a;
    public x2 b;
    public r0 c;
    public long d;

    public final void onEvent(int p0, String p1) {
        if (if-eqz(p1)) goto L_56;
        if (if-eq(p0, 8)) goto L_b;
      L_b:
        Integer.valueOf(p0);
        c.f(SentryLevel.DEBUG, "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s.", v7);
        new Object();
        new CountDownLatch(1);
        i = new CountDownLatch(..);
        d = 0;
        e = 0;
        v = d;
        w = c;
        VarHandle.storeStoreFence();
        a.l(new Object(..));
        sx2.w(a);
        sx2.w(..).append(File.separator);
        sx2.w(..).append(p1);
        sx2.w(..).toString();
        b.getClass();
        new File(StringBuilder.toString(..));
        b.b(new File(..), a.l(..));
      L_56:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_507 (orig: r)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_507
package io.sentry.android.core;

public abstract class AppClass_507 /* orig: r */ {
    public static void a(Context p0, SentryAndroidOptions p1, h0 p2, i p3, c p4, boolean p5, boolean p6, boolean p7, boolean p8) {
        new Object();
        d = p1;
        VarHandle.storeStoreFence();
        new e(new Object(..));
        new Object();
        d = p1;
        VarHandle.storeStoreFence();
        new u3(0);
        b = new Object(..);
        VarHandle.storeStoreFence();
        new SendCachedEnvelopeIntegration(new u3(..), new e(..));
        p1.addIntegration(new SendCachedEnvelopeIntegration(..));
        p1.getLogger();
        i.k(v5.getLogger(..), "io.sentry.android.ndk.SentryNdk");
        new Object();
        d = i.k(..);
        VarHandle.storeStoreFence();
        p1.addIntegration(new Object(..));
        new Object();
        p0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_57;
      L_57:
      L_58:
        d = p0;
        e = d.d;
        VarHandle.storeStoreFence();
        p1.addIntegration(new Object(..));
        new Object();
        i = 0;
        new ReentrantLock();
        v = new ReentrantLock(..);
        p1.addIntegration(new Object(..));
        new Object();
        d = p1;
        VarHandle.storeStoreFence();
        new u3(1);
        b = new Object(..);
        VarHandle.storeStoreFence();
        new SendCachedEnvelopeIntegration(new u3(..), new e(..));
        p1.addIntegration(new SendCachedEnvelopeIntegration(..));
        new Object();
        new ReentrantLock();
        d = new ReentrantLock(..);
        VarHandle.storeStoreFence();
        p1.addIntegration(new Object(..));
        new Object();
        p0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_ae;
      L_ae:
      L_af:
        d = p0;
        e = d.d;
        VarHandle.storeStoreFence();
        p1.addIntegration(new Object(..));
        if (if-eqz(new Object(..))) goto L_158;
        new Object();
        w = 0;
        A = 0;
        L = 0;
        M = 0;
        new WeakHashMap();
        O = new WeakHashMap(..);
        new WeakHashMap();
        P = new WeakHashMap(..);
        new WeakHashMap();
        Q = new WeakHashMap(..);
        new Date(0L, v11);
        new f5(new Date(..), 0L, v11);
        R = new f5(..);
        S = 0;
        new WeakHashMap();
        T = new WeakHashMap(..);
        new ReentrantLock();
        V = new ReentrantLock(..);
        new ReentrantLock();
        W = new ReentrantLock(..);
        d = p0;
        e = p2;
        U = p4;
        B = 1;
        VarHandle.storeStoreFence();
        p1.addIntegration(new Object(..));
        new Object();
        new ReentrantLock();
        v = new ReentrantLock(..);
        d = p0;
        VarHandle.storeStoreFence();
        p1.addIntegration(new Object(..));
        new Object();
        d = p0;
        i.h(i, "androidx.core.view.GestureDetectorCompat");
        v = i.h(..);
        i.h(i, "androidx.lifecycle.Lifecycle");
        w = i.h(..);
        VarHandle.storeStoreFence();
        p1.addIntegration(new Object(..));
        if (if-eqz(p5)) goto L_165;
        new FragmentLifecycleIntegration(p0, 1, 1);
        p1.addIntegration(new FragmentLifecycleIntegration(..));
      L_158:
        p1.getLogger();
        r0.f(SentryLevel.WARNING, "ActivityLifecycle, FragmentLifecycle and UserInteraction Integrations need an Application class to be installed.", i);
      L_165:
        if (if-eqz(p6)) goto L_16f;
        new SentryTimberIntegration();
        p1.addIntegration(new SentryTimberIntegration(..));
      L_16f:
        new Object();
        new hg1(60000L, 1, 0);
        v = new hg1(..);
        p0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_185;
      L_185:
      L_186:
        d = p0;
        VarHandle.storeStoreFence();
        p1.addIntegration(new Object(..));
        new Object();
        A = 0;
        B = 0;
        L = 0;
        M = 0;
        new AtomicBoolean(0);
        N = new AtomicBoolean(..);
        new ReentrantLock();
        O = new ReentrantLock(..);
        p0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_1da;
      L_1da:
      L_1db:
        d = p0;
        w = v5.addIntegration(..);
        VarHandle.storeStoreFence();
        p1.addIntegration(new Object(..));
        new Object();
        new ReentrantLock();
        i = new ReentrantLock(..);
        p0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_1f8;
      L_1f8:
      L_1f9:
        d = p0;
        e = p2;
        VarHandle.storeStoreFence();
        p1.addIntegration(new Object(..));
        if (if-eqz(p7)) goto L_210;
        new ReplayIntegration(p0);
        p1.addIntegration(new ReplayIntegration(..));
        p1.setReplayController(new ReplayIntegration(..));
      L_210:
        if (if-eqz(p8)) goto L_21d;
        new DistributionIntegration(p0);
        p1.setDistributionController(new DistributionIntegration(..));
        p1.addIntegration(new DistributionIntegration(..));
      L_21d:
        p1.getFeedbackOptions();
        Object.getClass();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_508 (orig: r0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_508
package io.sentry.android.core;

public abstract class AppClass_508 /* orig: r0 */ {
}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_509 (orig: s)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_509
package io.sentry.android.core;

public final class AppClass_509 /* orig: s */ {
    public float a;
    public u b;

    public final void c(long p0, long p1, long p2, long p3, boolean p4, boolean p5, float p6) {
        a.v();
        System.nanoTime();
        a.v(..).getTime();
        System.nanoTime();
        SystemClock.elapsedRealtimeNanos();
        if (if-gez(v6)) goto L_25;
      L_25:
        if (if-eqz(p5)) goto L_3a;
        Long.valueOf(SystemClock.elapsedRealtimeNanos(..), v10);
        Long.valueOf(p2, v8);
        new b(Long.valueOf(..), Long.valueOf(..), Date.getTime(..), v4);
        j.addLast(new b(..));
      L_3a:
        if (if-eqz(new b(..))) goto L_4e;
        Long.valueOf(SystemClock.elapsedRealtimeNanos(..), v10);
        Long.valueOf(Long.valueOf(..), v8);
        new b(Long.valueOf(..), Long.valueOf(..), Date.getTime(..), v4);
        i.addLast(new b(..));
      L_4e:
        if (if-eqz(a)) goto L_68;
        a = p6;
        Long.valueOf(SystemClock.elapsedRealtimeNanos(..), v10);
        Float.valueOf(p6);
        new b(Long.valueOf(..), Float.valueOf(..), Date.getTime(..), v4);
        h.addLast(new b(..));
      L_68:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_510 (orig: s0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_510
package io.sentry.android.core;

public abstract class AppClass_510 /* orig: s0 */ {
    public static String a;
    public static final Charset b;
    public static final AutoClosableReentrantLock c;

    static <clinit>() {
        Charset.forName("UTF-8");
        b = Charset.forName(..);
        new ReentrantLock();
        c = new ReentrantLock(..);
        return;
    }

    public static String a(Context p0) {
        s0.c.a();
        if (if-nez(s0.a)) goto L_73;
        p0.getFilesDir();
        new File(Context.getFilesDir(..), "INSTALLATION");
        new File(..).exists();
        if (if-nez(File.exists(..))) goto L_45;
        new FileOutputStream(new File(..));
        a.t();
        a.t(..).getBytes(s0.b);
        new FileOutputStream(..).write(String.getBytes(..));
        new FileOutputStream(..).flush();
        new FileOutputStream(..).close();
        a = a.t(..);
        AutoClosableReentrantLock.a(..).close();
        return a.t(..);
        new FileOutputStream(..).close();
        a.t(..).addSuppressed(new FileOutputStream(..));
      L_44:
        throw a.t(..);
      L_45:
        new RandomAccessFile(a.t(..), "r");
        new RandomAccessFile(..).length();
        new RandomAccessFile(..).readFully(a.t(..));
        new String(a.t(..), String.getBytes(..));
        new RandomAccessFile(..).close();
        a = new String(..);
        new RandomAccessFile(..).close();
        a.t(..).addSuppressed(new RandomAccessFile(..));
      L_6a:
        throw a.t(..);
      L_6b:
        new RuntimeException(new RandomAccessFile(..));
        throw new RuntimeException(..);
      L_73:
        AutoClosableReentrantLock.a(..).close();
        return s0.a;
      L_79:
        AutoClosableReentrantLock.a(..).close();
        s0.a.addSuppressed(AutoClosableReentrantLock.a(..));
      L_81:
        throw s0.a;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_511 (orig: t)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_511
package io.sentry.android.core;

public final class AppClass_511 /* orig: t */ {
    public long a;
    public long b;
    public Date c;

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_512 (orig: t0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_512
package io.sentry.android.core;

public final class AppClass_512 /* orig: t0 */ {
    public final s3 A;
    public final boolean B;
    public final boolean L;
    public final d M;
    public final AtomicLong d;
    public final long e;
    public jq4 i;
    public final e v;
    public final AutoClosableReentrantLock w;

    public t0(long p0, boolean p1, boolean p2) {
        new Object();
        new AtomicLong(0L, v2);
        d = new AtomicLong(..);
        new l(14);
        new e(new l(..));
        v = new e(..);
        new ReentrantLock();
        w = new ReentrantLock(..);
        e = p0;
        B = p1;
        L = p2;
        A = s3.a;
        M = d.d;
        return;
    }

    public final void a(String p0) {
        if (if-eqz(L)) goto L_1f;
        new f();
        w = "navigation";
        new f(..).d(p0, "state");
        B = "app.lifecycle";
        M = SentryLevel.INFO;
        A.o(new f(..));
      L_1f:
        return;
    }

    public final void b() {
        w.a();
        if (if-eqz(i)) goto L_13;
        i.cancel();
        i = 0;
      L_13:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_17:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_1f:
        throw this;
    }

    public final void g() {
        t0.b();
        M.getClass();
        System.currentTimeMillis();
        new e(4);
        e = this;
        VarHandle.storeStoreFence();
        A.r(new e(..));
        d.get();
        if (if-eqz(0L)) goto L_2f;
        if (if-gtz(AtomicLong.get(..))) goto L_41;
      L_2f:
        if (if-eqz(B)) goto L_36;
        A.i();
      L_36:
        A.m();
        s3.m(..).getReplayController();
        g3.L();
      L_41:
        A.m();
        s3.m(..).getReplayController();
        g3.e();
        d.set(System.currentTimeMillis(..), v1);
        t0.a("foreground");
        return;
    }

    public final void p() {
        M.getClass();
        System.currentTimeMillis();
        d.set(System.currentTimeMillis(..), v1);
        A.m();
        s3.m(..).getReplayController();
        g3.pause();
        w.a();
        t0.b();
        new jq4(this, 3);
        i = new jq4(..);
        e.a();
        e.a(..).schedule(i, e, v4);
        AutoClosableReentrantLock.a(..).close();
        t0.a("background");
        return;
        "background".close();
        Throwable.addSuppressed("background");
      L_4d:
        throw this;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_513 (orig: u)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_513
package io.sentry.android.core;

public final class AppClass_513 /* orig: u */ {
    public long a;
    public final File b;
    public final int c;
    public Future d;
    public File e;
    public String f;
    public final n g;
    public final ArrayDeque h;
    public final ArrayDeque i;
    public final ArrayDeque j;
    public final HashMap k;
    public final b1 l;
    public final r0 m;
    public boolean n;
    public final AutoClosableReentrantLock o;

    public u(String p0, int p1, n p2, b1 p3, r0 p4) {
        new Object();
        a = 0L;
        d = 0;
        e = 0;
        new ArrayDeque();
        h = new ArrayDeque(..);
        new ArrayDeque();
        i = new ArrayDeque(..);
        new ArrayDeque();
        j = new ArrayDeque(..);
        new HashMap();
        k = new HashMap(..);
        n = 0;
        new ReentrantLock();
        o = new ReentrantLock(..);
        a.P(p0, "TracesFilesDirPath is required");
        new File(p0);
        b = new File(..);
        c = p1;
        a.P(p4, "Logger is required");
        m = p4;
        l = p3;
        a.P(p2, "SentryFrameMetricsCollector is required");
        g = p2;
        return;
    }

    public final gt5 a(List p0, boolean p1) {
        o.a();
        if (if-nez(n)) goto L_1e;
        m.f(SentryLevel.WARNING, "Profiler not running", n);
        AutoClosableReentrantLock.a(..).close();
        return 0;
      L_1e:
        Debug.stopMethodTracing();
      L_21:
        n = 0;
        m.d(SentryLevel.ERROR, "Error while stopping profiling: ", n);
      L_2f:
        g.a(f);
        SystemClock.elapsedRealtimeNanos();
        Process.getElapsedCpuTime();
        if (if-nez(e)) goto L_51;
        m.f(SentryLevel.ERROR, "Trace file does not exists", e);
        AutoClosableReentrantLock.a(..).close();
        return 0;
      L_51:
        i.isEmpty();
        if (if-nez(ArrayDeque.isEmpty(..))) goto L_69;
        new a("nanosecond", i);
        k.put("slow_frame_renders", new a(..));
      L_69:
        j.isEmpty();
        if (if-nez(ArrayDeque.isEmpty(..))) goto L_7f;
        new a("nanosecond", j);
        k.put("frozen_frame_renders", new a(..));
      L_7f:
        h.isEmpty();
        if (if-nez(ArrayDeque.isEmpty(..))) goto L_97;
        new a("hz", h);
        k.put("screen_frame_rates", new a(..));
      L_97:
        m.b(SentryLevel.ERROR);
        if (if-eqz(d)) goto L_a4;
        d.cancel(1);
        d = 0;
      L_a4:
        new Object();
        d = SystemClock.elapsedRealtimeNanos(..);
        v = e;
        e = Process.getElapsedCpuTime(..);
        w = k;
        i = "Trace file does not exists";
        VarHandle.storeStoreFence();
        AutoClosableReentrantLock.a(..).close();
        return new Object(..);
        n = "screen_frame_rates";
        throw new Object(..);
      L_c2:
        AutoClosableReentrantLock.a(..).close();
        k.addSuppressed(new Object(..));
      L_ca:
        throw k;
    }

    public final void b(List p0) {
        SystemClock.elapsedRealtimeNanos();
        System.currentTimeMillis();
        TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis(..), v5);
        if (if-eqz(p0)) goto L_ba;
        p0.size();
        new ArrayDeque(List.size(..));
        p0.size();
        new ArrayDeque(List.size(..));
        p0.size();
        new ArrayDeque(List.size(..));
        p0.iterator();
      L_36:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7a;
        List.iterator(..).next();
        if (if-eqz(a)) goto L_5d;
        Long.valueOf(v10, v11);
        new b(Long.valueOf(..), a, d, v9);
        new ArrayDeque(..).add(new b(..));
      L_5d:
        if (if-eqz(b)) goto L_6b;
        Long.valueOf(v10, v11);
        new b(Long.valueOf(..), b, d, v9);
        new ArrayDeque(..).add(new b(..));
      L_6b:
        if (if-eqz(c)) goto L_36;
        Long.valueOf(v10, v11);
        new b(Long.valueOf(..), c, d, v9);
        new ArrayDeque(..).add(new b(..));
      L_7a:
        new ArrayDeque(..).isEmpty();
        if (if-nez(ArrayDeque.isEmpty(..))) goto L_8f;
        new a("percent", new ArrayDeque(..));
        k.put("cpu_usage", new a(..));
      L_8f:
        new ArrayDeque(..).isEmpty();
        if (if-nez(ArrayDeque.isEmpty(..))) goto L_a3;
        new a("byte", new ArrayDeque(..));
        k.put("memory_footprint", new a(..));
      L_a3:
        new ArrayDeque(..).isEmpty();
        if (if-nez(ArrayDeque.isEmpty(..))) goto L_ba;
        new a("byte", new ArrayDeque(..));
        k.put("memory_native_footprint", new a(..));
        return;
      L_b8:
        throw k;
      L_ba:
        return;
    }

    public final t c() {
        o.a();
        if (if-nez(c)) goto L_25;
        Integer.valueOf(c);
        m.f(SentryLevel.WARNING, "Disabling profiling because intervaUs is set to %d", v2);
        AutoClosableReentrantLock.a(..).close();
        return 0;
      L_25:
        if (if-eqz(n)) goto L_39;
        m.f(SentryLevel.WARNING, "Profiling has already started...", 0);
        AutoClosableReentrantLock.a(..).close();
        return 0;
      L_39:
        a.t();
        a.t(..).concat(SentryLevel.WARNING);
        new File(b, String.concat(..));
        e = new File(..);
        k.clear();
        h.clear();
        i.clear();
        j.clear();
        new Object();
        b = m;
        a = 0;
        VarHandle.storeStoreFence();
        if (if-nez(B)) goto L_73;
      L_73:
        a.t();
        A.put(a.t(..), new Object(..));
        g.b();
      L_7f:
        f = a.t(..);
        if (if-eqz(l)) goto L_a3;
        new a(5);
        e = m;
        VarHandle.storeStoreFence();
        l.k(new a(..), 30000L, A);
        d = b1.k(..);
        m.d(SentryLevel.ERROR, "Failed to call the executor. Profiling will not be automatically finished. Did you call Sentry.close()?", b1.k(..));
      L_a3:
        SystemClock.elapsedRealtimeNanos();
        a = SystemClock.elapsedRealtimeNanos(..);
        a.v();
        Process.getElapsedCpuTime();
        e.getPath();
        Debug.startMethodTracingSampling(File.getPath(..), 3000000, c);
        n = 1;
        new Object();
        a = a;
        b = Process.getElapsedCpuTime(..);
        c = a.v(..);
        VarHandle.storeStoreFence();
        AutoClosableReentrantLock.a(..).close();
        return new Object(..);
        m.a(0, 0);
        m.d(SentryLevel.ERROR, "Unable to start a profile: ", a.v(..));
        n = 0;
        AutoClosableReentrantLock.a(..).close();
        return 0;
      L_e9:
        AutoClosableReentrantLock.a(..).close();
        m.addSuppressed(a.v(..));
      L_f1:
        throw m;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_514 (orig: u0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_514
package io.sentry.android.core;

public final class AppClass_514 /* orig: u0 */ {
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final boolean e;
    public final String f;

    public u0(NetworkCapabilities p0, h0 p1, long p2) {
        new Object();
        a.P(p0, "NetworkCapabilities is required");
        a.P(p1, "BuildInfoProvider is required");
        p0.getLinkDownstreamBandwidthKbps();
        a = NetworkCapabilities.getLinkDownstreamBandwidthKbps(..);
        p0.getLinkUpstreamBandwidthKbps();
        b = NetworkCapabilities.getLinkUpstreamBandwidthKbps(..);
        p0.getSignalStrength();
        if (if-le(NetworkCapabilities.getSignalStrength(..), -100)) goto L_22;
      L_22:
      L_23:
        c = 0;
        p0.hasTransport(4);
        e = NetworkCapabilities.hasTransport(..);
        b.D(p0);
        if (if-eqz(b.D(..))) goto L_33;
      L_33:
      L_35:
        f = "";
        d = p2;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_515 (orig: v)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_515
package io.sentry.android.core;

public final class AppClass_515 /* orig: v */ {
    public static final v e;
    public static final v i;
    public final int d;

    static <clinit>() {
        new v(0);
        e = new v(..);
        new v(1);
        i = new v(..);
        return;
    }

    public v(int p0) {
        d = p0;
        new Object();
        return;
    }

    private final void g(SentryLevel p0, String p1, Throwable p2) {
        return;
    }

    public void a() {
        TrafficStats.clearThreadStatsTag();
        return;
    }

    public void b(SentryLevel p0, Throwable p1, String p2, Object[] p3) {
        if (if-nez(d)) goto L_c;
        v.d(p0, p2, p1);
      L_c:
        String.format(p2, p3);
        v.d(p0, String.format(..), p1);
      L_13:
        return;
        if (if-nez(this)) goto L_18;
      L_18:
        String.format(String.format(..), p3);
      L_1b:
        return;
    }

    public b c(v5 p0, le4 p1) {
        new e(p0, p1);
        d0.w.e(new e(..));
        return new e(..);
    }

    public b c(v5 p0, le4 p1) {
        new d(p0, p1);
        d0.w.e(new d(..));
        return new d(..);
    }

    public void d(SentryLevel p0, String p1, Throwable p2) {
        p0.ordinal();
        return;
    }

    public void e() {
        TrafficStats.setThreadStatsTag(61441);
        return;
    }

    public void f(SentryLevel p0, String p1, Object[] p2) {
        if (if-nez(d)) goto L_27;
        p0.ordinal();
        if (if-eq(k.a, 1)) goto L_22;
        if (if-eq(k.a, 2)) goto L_20;
        if (if-eq(k.a, 4)) goto L_23;
      L_20:
      L_22:
      L_23:
        Log.println(4, "Sentry", p1);
      L_27:
        Enum.ordinal(..).ordinal();
        if (if-eq(k.a, 1)) goto L_39;
        if (if-eq(k.a, 2)) goto L_37;
        if (if-eq(k.a, 4)) goto L_3a;
      L_37:
      L_39:
      L_3a:
        String.format(p1, p2);
        Log.println(4, "Sentry", String.format(..));
      L_41:
        return;
        if (if-nez(String.format(..))) goto L_49;
        Log.println(4, "Sentry", p1);
      L_49:
        String.format(p1, p2);
        Log.println(4, "Sentry", String.format(..));
      L_50:
        return;
    }

    public boolean h(SentryLevel p0) {
        return 1;
        return 1;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_516 (orig: v0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_516
package io.sentry.android.core;

public final class AppClass_516 /* orig: v0 */ extends ConnectivityManager$NetworkCallback {
    public s3 a;
    public h0 b;
    public NetworkCapabilities c;
    public long d;
    public h4 e;

    public static f a(String p0) {
        new f();
        w = "system";
        B = "network.event";
        new f(..).d(p0, "action");
        M = SentryLevel.INFO;
        return new f(..);
    }

    public final void onAvailable(Network p0) {
        v0.a("NETWORK_AVAILABLE");
        a.o(v0.a(..));
        c = 0;
        return;
    }

    public final void onCapabilitiesChanged(Network p0, NetworkCapabilities p1) {
        e.b();
        h4.b(..).e();
        if (if-nez(c)) goto L_1d;
        new u0(p1, b, g4.e(..), v3);
      L_1d:
        a.P(b, "BuildInfoProvider is required");
        new u0(..).getLinkDownstreamBandwidthKbps();
        new u0(..).getLinkUpstreamBandwidthKbps();
        new u0(..).getSignalStrength();
        if (if-le(NetworkCapabilities.getSignalStrength(..), -100)) goto L_33;
      L_33:
      L_34:
        new u0(..).hasTransport(4);
        b.D(new u0(..));
        if (if-eqz(b.D(..))) goto L_40;
      L_40:
      L_42:
        new u0(p1, b, g4.e(..), v3);
        Math.abs(0);
        Math.abs(a);
        Math.abs(b);
        Math.abs(d, v6);
        if (if-gez(Math.abs(..))) goto L_79;
      L_79:
      L_7a:
        if (if-nez(0)) goto L_82;
        if (if-gt(Math.abs(..), 5)) goto L_80;
      L_80:
      L_82:
      L_83:
        if (if-nez(0)) goto L_a6;
        Math.abs(NetworkCapabilities.getLinkDownstreamBandwidthKbps(..));
        Math.max(Color(0x408F4000), 1, Math.abs(..), NetworkCapabilities.getLinkUpstreamBandwidthKbps(..));
        if (if-gtz(Math.max(..))) goto L_a4;
      L_a4:
      L_a6:
      L_a9:
      L_aa:
        if (if-nez(0)) goto L_c0;
        Math.abs(NetworkCapabilities.getLinkUpstreamBandwidthKbps(..));
        Math.max(Color(0x408F4000), 1, NetworkCapabilities.getLinkUpstreamBandwidthKbps(..), NetworkCapabilities.getLinkUpstreamBandwidthKbps(..));
        if (if-gtz(Math.max(..))) goto L_bc;
      L_bc:
      L_bd:
      L_c0:
      L_c2:
        if (if-ne(NetworkCapabilities.hasTransport(..), e)) goto L_d6;
        "".equals(f);
        if (if-eqz(String.equals(..))) goto L_d6;
        if (if-eqz(1)) goto L_d6;
        if (if-eqz(1)) goto L_d6;
        if (if-eqz(1)) goto L_d6;
      L_d6:
      L_d7:
        if (if-nez(new u0(..))) goto L_da;
        return;
      L_da:
        c = p1;
        d = g4.e(..);
        v0.a("NETWORK_CAPABILITIES_CHANGED");
        Integer.valueOf(a);
        f.d(Integer.valueOf(..), "download_bandwidth");
        Integer.valueOf(b);
        f.d(Integer.valueOf(..), "upload_bandwidth");
        Boolean.valueOf(e);
        f.d(Boolean.valueOf(..), "vpn_active");
        f.d(f, "network_type");
        if (if-eqz(c)) goto L_119;
        Integer.valueOf(c);
        f.d(Integer.valueOf(..), "signal_strength");
      L_119:
        new f0();
        new f0(..).d(new u0(..), "android:networkCapabilities");
        a.j(v0.a(..), new f0(..));
        return;
    }

    public final void onLost(Network p0) {
        v0.a("NETWORK_LOST");
        a.o(v0.a(..));
        c = 0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_517 (orig: w)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_517
package io.sentry.android.core;

public final class AppClass_517 /* orig: w */ {
    public final b1 A;
    public final h0 B;
    public boolean L;
    public final AtomicBoolean M;
    public final n N;
    public e3 O;
    public u P;
    public long Q;
    public long R;
    public Date S;
    public final AutoClosableReentrantLock T;
    public final Context d;
    public final r0 e;
    public final String i;
    public final boolean v;
    public final int w;

    public w(Context p0, h0 p1, n p2, r0 p3, String p4, boolean p5, int p6, b1 p7) {
        new Object();
        L = 0;
        new AtomicBoolean(0);
        M = new AtomicBoolean(..);
        P = 0;
        new ReentrantLock();
        T = new ReentrantLock(..);
        p0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_1e;
      L_1e:
        d = Context.getApplicationContext(..);
        a.P(p3, "ILogger is required");
        e = p3;
        N = p2;
        a.P(p1, "The BuildInfoProvider is required.");
        B = p1;
        i = p4;
        v = p5;
        w = p6;
        a.P(p7, "The ISentryExecutorService is required.");
        A = p7;
        a.v();
        S = a.v(..);
        return;
    }

    public final void a(h1 p0) {
        M.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_41;
        if (if-nez(O)) goto L_41;
        T.a();
        M.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_34;
        if (if-nez(O)) goto L_34;
        Long.valueOf(Q, v3);
        Long.valueOf(R, v4);
        new e3(p0, Long.valueOf(..), Long.valueOf(..));
        O = new e3(..);
      L_34:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_38:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(p0);
      L_40:
        throw this;
      L_41:
        return;
    }

    public final d3 b(String p0, String p1, String p2, boolean p3, List p4, v5 p5) {
        B.getClass();
        if (if-nez(P)) goto L_15;
      L_15:
        T.a();
        if (if-eqz(O)) goto L_29;
        d.equals(p1);
        if (if-nez(String.equals(..))) goto L_2d;
      L_29:
      L_2d:
        O = 0;
        AutoClosableReentrantLock.a(..).close();
        e.f(SentryLevel.DEBUG, "Transaction %s (%s) finished.", q.close(..));
        P.a(0, 0);
        M.set(0);
        if (if-nez(u.a(..))) goto L_50;
      L_4f:
        return 0;
      L_50:
        new ArrayList(1);
        new ArrayList(..).add(O);
        if (if-nez(w)) goto L_a0;
        Long.valueOf(w, p0);
        w = Long.valueOf(..);
        Long.longValue();
        Long.valueOf(Long.longValue(..), p0);
        v = Long.valueOf(..);
        Long.valueOf(e, d);
        B = Long.valueOf(..);
        A.longValue();
        Long.valueOf(Long.longValue(..), p0);
        A = Long.valueOf(..);
      L_a0:
        if (if-eqz(Long.valueOf(..))) goto L_b0;
        n0.c(d, p5);
      L_b0:
      L_b2:
        if (if-eqz(0)) goto L_bd;
        0.longValue();
        Long.toString(Long.longValue(..), p5);
      L_bd:
      L_bf:
        Long.toString(d, q.close(..));
        B.getClass();
        if (if-eqz(Build.SUPPORTED_ABIS)) goto L_dc;
        if (if-lez(B)) goto L_dc;
      L_d9:
      L_dc:
      L_df:
        new g0(3);
        B.getClass();
        B.getClass();
        B.getClass();
        B.a();
        p5.getProguardUuid();
        p5.getRelease();
        p5.getEnvironment();
        if (if-nez(i)) goto L_11a;
        if (if-eqz(p3)) goto L_115;
      L_115:
      L_117:
      L_11a:
      L_11d:
        new d3(v, S, new ArrayList(..), p0, p1, p2, Long.toString(..), Build$VERSION.SDK_INT, "", new g0(..), Build.MANUFACTURER, Build.MODEL, Build$VERSION.RELEASE, h0.a(..), "0");
        return new d3(..);
      L_135:
        e.f(SentryLevel.INFO, "Transaction %s (%s) finished, but was not currently being profiled. Skipping", d3.<init>(..));
        S.close();
        return 0;
      L_146:
        S.close();
        SentryLevel.INFO.addSuppressed(e);
      L_14e:
        throw SentryLevel.INFO;
    }

    public final void close() {
        if (if-eqz(O)) goto L_19;
        y3.e();
        y3.e(..).m();
        w.b(i, d, e, 1, 0, y0.m(..));
      L_19:
      L_1a:
        M.set(0);
        if (if-eqz(P)) goto L_4f;
        o.a();
        if (if-eqz(d)) goto L_3b;
        d.cancel(1);
        d = 0;
      L_3b:
        if (if-eqz(n)) goto L_42;
        d.a(0, 1);
      L_42:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_46:
        AutoClosableReentrantLock.a(..).close();
        d.addSuppressed(n);
      L_4e:
        throw d;
      L_4f:
        return;
    }

    public final d3 i(e6 p0, List p1, v5 p2) {
        a.toString();
        d.toString();
        w.b(e, u.toString(..), u.toString(..), 0, p1, p2);
        return w.b(..);
    }

    public final boolean isRunning() {
        M.get();
        return AtomicBoolean.get(..);
    }

    public final void start() {
        B.getClass();
        M.getAndSet(1);
        if (if-nez(AtomicBoolean.getAndSet(..))) goto L_b5;
        if (if-eqz(L)) goto L_14;
      L_14:
        L = 1;
        if (if-nez(v)) goto L_26;
        e.f(SentryLevel.INFO, "Profiling is disabled in options.", v4);
      L_26:
        if (if-nez(i)) goto L_36;
        e.f(SentryLevel.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", v4);
      L_36:
        if (if-gtz(w)) goto L_4c;
        Integer.valueOf(w);
        e.f(SentryLevel.WARNING, "Disabling profiling because trace rate is set to %d", v0);
      L_4c:
        new u(i, v7, N, A, e);
        P = new u(..);
      L_5e:
        if (if-nez(P)) goto L_63;
      L_63:
        P.c();
        if (if-nez(u.c(..))) goto L_9e;
      L_6b:
        if (if-eqz(P)) goto L_81;
        if (if-eqz(n)) goto L_81;
        e.f(SentryLevel.WARNING, "A profile is already running. This profile will be ignored.", 0);
        return;
      L_81:
        T.a();
        O = 0;
        AutoClosableReentrantLock.a(..).close();
        M.set(0);
        return;
        AutoClosableReentrantLock.a(..).close();
        0.addSuppressed(0);
      L_9d:
        throw 0;
      L_9e:
        Q = a;
        R = b;
        S = c;
        e.f(SentryLevel.DEBUG, "Profiler started.", 0);
      L_b5:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_518 (orig: w0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_518
package io.sentry.android.core;

public final class AppClass_518 /* orig: w0 */ {
    public c d;
    public SentryAndroidOptions e;
    public AutoClosableReentrantLock i;

    public static void a(d p0, c0 p1) {
        if (if-eq(d, AppStartMetrics$AppStartType.COLD)) goto L_7;
      L_7:
        e.i();
        if (if-nez(c.i(..))) goto L_12;
      L_11:
        return;
      L_12:
        W.iterator();
      L_18:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_31;
        ArrayList.iterator(..).next();
        A.contentEquals("app.start.cold");
        if (if-eqz(String.contentEquals(..))) goto L_18;
      L_31:
      L_32:
        new Object();
        d = "Process Initialization";
        e = e;
        i = i;
        v = d.S;
        new Object(..).c();
        if (if-eqz(e.c(..))) goto L_66;
        new Object(..).b();
        Math.abs(e.b(..), e);
        if (if-gtz(Math.abs(..))) goto L_66;
        w0.d(new Object(..), 0, d, "process.load");
        W.add(w0.d(..));
      L_66:
        A.values();
        new ArrayList(HashMap.values(..));
        Collections.sort(new ArrayList(..));
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_94;
        new ArrayList(..).iterator();
      L_7e:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_94;
        ArrayList.iterator(..).next();
        w0.d(Iterator.next(..), 0, d, "contentprovider.load");
        W.add(w0.d(..));
      L_94:
        if (if-eqz(v)) goto L_a7;
        w0.d(w, 0, d, "application.load");
        W.add(w0.d(..));
      L_a7:
        return;
    }

    public static boolean b(c0 p0) {
        W.iterator();
      L_6:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_27;
        ArrayList.iterator(..).next();
        A.contentEquals("app.start.cold");
        if (if-nez(String.contentEquals(..))) goto L_3f;
        A.contentEquals("app.start.warm");
        if (if-eqz(String.contentEquals(..))) goto L_6;
      L_27:
        e.i();
        if (if-eqz(c.i(..))) goto L_41;
        w.equals(String.contentEquals(..));
        if (if-nez(String.equals(..))) goto L_3f;
        w.equals("app.start.warm");
        if (if-eqz(String.equals(..))) goto L_41;
      L_3f:
        return 1;
      L_41:
        return 0;
    }

    public static void c(c0 p0) {
        W.iterator();
      L_8:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2f;
        ArrayList.iterator(..).next();
        "ui.load.initial_display".equals(A);
        if (if-eqz(String.equals(..))) goto L_20;
      L_20:
        "ui.load.full_display".equals(A);
        if (if-eqz(String.equals(..))) goto L_2b;
      L_2b:
        if (if-eqz(Iterator.next(..))) goto L_8;
        if (if-eqz(Iterator.next(..))) goto L_8;
      L_2f:
        if (if-nez(Iterator.next(..))) goto L_35;
        if (if-nez(Iterator.next(..))) goto L_35;
      L_35:
        W.iterator();
      L_39:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c7;
        ArrayList.iterator(..).next();
        if (if-eq(Iterator.next(..), Iterator.next(..))) goto L_39;
        if (if-ne(Iterator.next(..), Iterator.next(..))) goto L_4a;
      L_4a:
        if (if-eqz(O)) goto L_65;
        O.get("thread.name");
        if (if-eqz(Map.get(..))) goto L_65;
        "main".equals(Map.get(..));
        if (if-eqz(String.equals(..))) goto L_63;
      L_63:
      L_65:
      L_66:
        if (if-eqz(Iterator.next(..))) goto L_86;
        d.doubleValue();
        d.doubleValue();
        if (if-ltz(Double.doubleValue(..))) goto L_86;
        if (if-eqz(e)) goto L_82;
        e.doubleValue();
        if (if-gtz(Double.doubleValue(..))) goto L_86;
      L_82:
        if (if-eqz(1)) goto L_86;
      L_86:
      L_87:
        if (if-eqz(Iterator.next(..))) goto L_a4;
        d.doubleValue();
        d.doubleValue();
        if (if-ltz(d)) goto L_a4;
        if (if-eqz(e)) goto L_a3;
        e.doubleValue();
        if (if-gtz(e)) goto L_a4;
      L_a3:
      L_a4:
        if (if-nez(0)) goto L_a8;
        if (if-eqz(1)) goto L_39;
      L_a8:
        if (if-nez(O)) goto L_b3;
        new ConcurrentHashMap();
        O = new ConcurrentHashMap(..);
      L_b3:
        if (if-eqz(0)) goto L_bc;
        new ConcurrentHashMap(..).put("ui.contributes_to_ttid", Boolean.TRUE);
      L_bc:
        if (if-eqz(1)) goto L_39;
        new ConcurrentHashMap(..).put("ui.contributes_to_ttfd", Boolean.TRUE);
      L_c7:
        return;
    }

    public static x d(e p0, k6 p1, u p2, String p3) {
        new HashMap(2);
        Long.valueOf(d.b, v1);
        new HashMap(..).put("thread.id", Long.valueOf(..));
        new HashMap(..).put("thread.name", "main");
        new HashMap(..).put("ui.contributes_to_ttid", Boolean.TRUE);
        new HashMap(..).put("ui.contributes_to_ttfd", Boolean.TRUE);
        Double.valueOf(e, v2);
        p0.c();
        if (if-eqz(e.c(..))) goto L_41;
        p0.b();
      L_41:
      L_43:
        Double.valueOf(e, v6);
        new k6();
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        new x(Double.valueOf(..), Double.valueOf(..), p2, new k6(..), p1, p3, d, SpanStatus.OK, "auto.ui", new ConcurrentHashMap(..), new ConcurrentHashMap(..), new HashMap(..));
        return new x(..);
    }

    public final c0 A(c0 p0, f0 p1) {
        i.a();
        e.isTracingEnabled();
        if (if-nez(v5.isTracingEnabled(..))) goto L_12;
        AutoClosableReentrantLock.a(..).close();
        return p0;
      L_12:
        d.b();
        w0.b(p0);
        if (if-eqz(w0.b(..))) goto L_82;
        if (if-eqz(P)) goto L_67;
        if (if-eqz(e)) goto L_67;
        d.b(..).a(e);
        d.a(..).b();
        if (if-eqz(d.a(..))) goto L_67;
        Float.valueOf(e);
        MeasurementUnit$Duration.MILLISECOND.apiName();
        new k(Float.valueOf(..), MeasurementUnit$Duration.apiName(..));
        if (if-ne(d, AppStartMetrics$AppStartType.COLD)) goto L_52;
      L_52:
      L_54:
        X.put("app_start_warm", new k(..));
        w0.a(d.b(..), p0);
        P = 0;
        A.clear();
        B.clear();
      L_67:
        e.d();
        if (if-nez(c.d(..))) goto L_75;
        new Object();
        e.m(new Object(..));
      L_75:
        if (if-ne(d, AppStartMetrics$AppStartType.COLD)) goto L_7e;
      L_7e:
      L_80:
        N = "warm";
      L_82:
        w0.c(p0);
        e.i();
        if (if-eqz(d)) goto L_ca;
        if (if-eqz(c.i(..))) goto L_ca;
        w.contentEquals("ui.load");
        if (if-eqz(String.contentEquals(..))) goto L_ca;
        f.a();
        d.c();
        if (if-nez(c.c(..))) goto L_ae;
        AutoClosableReentrantLock.a(..).close();
      L_ae:
        c.get(d);
        c.remove(d);
        AutoClosableReentrantLock.a(..).close();
      L_ba:
        if (if-eqz(ConcurrentHashMap.get(..))) goto L_ca;
        X.putAll(ConcurrentHashMap.get(..));
        AutoClosableReentrantLock.a(..).close();
        ConcurrentHashMap.get(..).addSuppressed(p0);
      L_c9:
        throw ConcurrentHashMap.get(..);
      L_ca:
        AutoClosableReentrantLock.a(..).close();
        return p0;
      L_ce:
        AutoClosableReentrantLock.a(..).close();
        ConcurrentHashMap.get(..).addSuppressed(p0);
      L_d6:
        throw ConcurrentHashMap.get(..);
    }

    public final q4 w(q4 p0, f0 p1) {
        return p0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_519 (orig: x)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_519
package io.sentry.android.core;

public abstract class AppClass_519 /* orig: x */ {
    public static final int[] a;

    static <clinit>() {
        IConnectionStatusProvider$ConnectionStatus.values();
        a = IConnectionStatusProvider$ConnectionStatus.values(..);
        Enum.ordinal();
        Enum.ordinal();
        Enum.ordinal();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_520 (orig: x0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_520
package io.sentry.android.core;

public final class AppClass_520 /* orig: x0 */ {
    public final int d;
    public Object e;
    public Object i;
    public Object v;

    public x0(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        O.a();
        if (if-nez(A)) goto L_a9;
        if (if-nez(B)) goto L_a9;
        if (if-eqz(e)) goto L_27;
      L_27:
        new f1(e, v, i);
        e = new f1(..);
        if (if-nez(L)) goto L_4c;
        new IntentFilter();
        L = new IntentFilter(..);
      L_3d:
        if (if-ge(0, new f1(..))) goto L_4c;
        L.addAction(v7);
      L_4c:
        if (if-nez(M)) goto L_60;
        new HandlerThread("SystemEventsReceiver", 10);
        M = new HandlerThread(..);
        M.start();
      L_60:
        M.getLooper();
        new Handler(HandlerThread.getLooper(..));
        e.getLogger();
        a.P(v5.getLogger(..), "The ILogger object is required.");
        d.registerReceiver(e, L, 0, new Handler(..), 4);
        N.getAndSet(1);
        if (if-nez(AtomicBoolean.getAndSet(..))) goto L_a9;
        e.getLogger();
        r0.f(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration installed.", d);
        a.a("SystemEventsBreadcrumbs");
        e.setEnableSystemEventBreadcrumbs(0);
        e.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to initialize SystemEventsBreadcrumbsIntegration.", "SystemEventsBreadcrumbs");
      L_a9:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_ad:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed("SystemEventsBreadcrumbs");
      L_b5:
        throw v5.getLogger(..);
        T.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_ce;
      L_ce:
        Q.size();
        new ArrayList(ArrayList.size(..));
        a0.a();
        Q.iterator();
      L_e1:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_111;
        ArrayList.iterator(..).next();
        Double.valueOf(e, v13);
        new b3(a, b, d, c, Double.valueOf(..), f, i);
        new ArrayList(..).add(new b3(..));
      L_111:
        Q.clear();
        AutoClosableReentrantLock.a(..).close();
        new ArrayList(..).iterator();
      L_11b:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_12b;
        ArrayList.iterator(..).next();
        ArrayList.iterator(..).p(Iterator.next(..));
      L_12b:
        return;
      L_12c:
        AutoClosableReentrantLock.a(..).close();
        ArrayList.iterator(..).addSuppressed(ArrayList.iterator(..));
      L_134:
        throw ArrayList.iterator(..);
        e.getClass();
        i.run();
        if (if-eqz(v)) goto L_15d;
        b.getLogger();
        "Failed to execute ".concat(v);
        r0.f(SentryLevel.WARNING, String.concat(..), new b3(..));
      L_15d:
        return;
        e.getClass();
        M.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_187;
        i.getLogger();
        r0.f(SentryLevel.INFO, "SendCachedEnvelopeIntegration, not trying to send after closing.", new b3(..));
      L_187:
        L.getAndSet("SendCachedEnvelopeIntegration, not trying to send after closing.");
        if (if-nez(AtomicBoolean.getAndSet(..))) goto L_1a0;
        i.getConnectionStatusProvider();
        v = v5.getConnectionStatusProvider(..);
        m0.o0(SentryLevel.INFO);
        d.a(SentryLevel.INFO, i);
        B = u3.a(..);
      L_1a0:
        if (if-eqz(v)) goto L_1ba;
        m0.I();
        if (if-ne(m0.I(..), IConnectionStatusProvider$ConnectionStatus.DISCONNECTED)) goto L_1ba;
        i.getLogger();
        r0.f(SentryLevel.INFO, "SendCachedEnvelopeIntegration, no connection.", new b3(..));
      L_1ba:
        y0.h();
        if (if-eqz(y0.h(..))) goto L_1d6;
        y0.h(..).g(DataCategory.All);
        if (if-eqz(p.g(..))) goto L_1d6;
        i.getLogger();
        r0.f(SentryLevel.INFO, "SendCachedEnvelopeIntegration, rate limiting active.", new b3(..));
      L_1d6:
        if (if-nez(B)) goto L_1e8;
        i.getLogger();
        r0.f(SentryLevel.ERROR, "SendCachedEnvelopeIntegration factory is null.", new b3(..));
      L_1e8:
        t3.a();
      L_1ec:
        i.getLogger();
        r0.d(SentryLevel.ERROR, "Failed trying to send cached events.", v5.getLogger(..));
      L_1f7:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_521 (orig: y)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_521
package io.sentry.android.core;

public final class AppClass_521 /* orig: y */ extends c {
    public boolean A;
    public long v;
    public boolean w;

    public final boolean a() {
        return w;
    }

    public final Long b() {
        Long.valueOf(v, v1);
        return Long.valueOf(..);
    }

    public final boolean c() {
        return 0;
    }

    public final String e() {
        if (if-eqz(A)) goto L_7;
        return "anr_background";
      L_7:
        return "anr_foreground";
    }

    public final boolean f(u p0) {
        return 1;
    }

    public final void g(u p0) {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_522 (orig: y0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_522
package io.sentry.android.core;

public abstract class AppClass_522 /* orig: y0 */ {
    public static final long a;
    public static final AutoClosableReentrantLock b;

    static <clinit>() {
        SystemClock.uptimeMillis();
        a = SystemClock.uptimeMillis(..);
        new ReentrantLock();
        b = new ReentrantLock(..);
        return;
    }

    public static void a(v5 p0, boolean p1, boolean p2) {
        new ArrayList();
        new ArrayList();
        new ArrayList();
        p0.getIntegrations();
        List.iterator();
      L_17:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        List.iterator(..).next();
        if (if-eqz(p1)) goto L_2c;
        if (if-eqz(v5)) goto L_2c;
        new ArrayList(..).add(Iterator.next(..));
      L_2c:
        if (if-eqz(p2)) goto L_35;
        if (if-eqz(v5)) goto L_35;
        new ArrayList(..).add(Iterator.next(..));
      L_35:
        if (if-eqz(v5)) goto L_17;
        new ArrayList(..).add(Iterator.next(..));
      L_3d:
        new ArrayList(..).size();
        if (if-le(ArrayList.size(..), 1)) goto L_5d;
      L_46:
        new ArrayList(..).size();
        if (if-ge(0, ArrayList.size(..))) goto L_5d;
        new ArrayList(..).get(0);
        p0.getIntegrations();
        List.remove(ArrayList.get(..));
      L_5d:
        new ArrayList(..).size();
        if (if-le(ArrayList.size(..), 1)) goto L_7b;
      L_64:
        new ArrayList(..).size();
        if (if-ge(0, ArrayList.size(..))) goto L_7b;
        new ArrayList(..).get(0);
        p0.getIntegrations();
        List.remove(ArrayList.get(..));
      L_7b:
        new ArrayList(..).size();
        if (if-le(ArrayList.size(..), 1)) goto L_98;
      L_81:
        new ArrayList(..).size();
        if (if-ge(0, ArrayList.size(..))) goto L_98;
        new ArrayList(..).get(0);
        p0.getIntegrations();
        List.remove(ArrayList.get(..));
      L_98:
        return;
    }

    public static void b(Context p0, v p1, x3 p2) {
        y0.b.a();
        new d(2);
        b = SentryAndroidOptions.class;
        VarHandle.storeStoreFence();
        new Object();
        d = p1;
        e = p0;
        i = p2;
        VarHandle.storeStoreFence();
        y3.g(new d(..), new Object(..));
        y3.e();
        j0.h();
        if (if-eqz(j0.h(..))) goto L_67;
        y3.e(..).m();
        y0.m(..).isEnableAutoSessionTracking();
        if (if-eqz(v5.isEnableAutoSessionTracking(..))) goto L_5c;
        new AtomicBoolean(0);
        new e(5);
        e = new AtomicBoolean(..);
        VarHandle.storeStoreFence();
        y3.e(..).r(new e(..));
        new AtomicBoolean(..).get();
        if (if-nez(AtomicBoolean.get(..))) goto L_5c;
        y3.e(..).i();
      L_5c:
        y3.e(..).m();
        y0.m(..).getReplayController();
        g3.L();
      L_67:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_73:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AtomicBoolean.get(..));
      L_7b:
        throw v5.getReplayController(..);
      L_7c:
        p1.d(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", v5.getReplayController(..));
        jl0.f("Failed to initialize Sentry's SDK", v5.getReplayController(..));
        return;
      L_85:
        p1.d(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", v5.getReplayController(..));
        jl0.f("Failed to initialize Sentry's SDK", v5.getReplayController(..));
        return;
      L_8e:
        p1.d(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", v5.getReplayController(..));
        jl0.f("Failed to initialize Sentry's SDK", v5.getReplayController(..));
        return;
      L_97:
        p1.d(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", v5.getReplayController(..));
        jl0.f("Failed to initialize Sentry's SDK", v5.getReplayController(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_523 (orig: z)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_523
package io.sentry.android.core;

public final class AppClass_523 /* orig: z */ {
    public final int a;
    public SentryAndroidOptions b;

    public z(int p0) {
        a = p0;
        new Object();
        return;
    }

    public final String a() {
        return "Tombstone";
        return "ANR";
    }

    public final int b() {
        return 5;
        return 6;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppClass_524 (orig: z0)
// ============================================================
// Original DEX symbol: io.sentry.android.core.AppClass_524
package io.sentry.android.core;

public final class AppClass_524 /* orig: z0 */ {
    public z0() {
        new Object();
        return;
    }

    public final g4 b() {
        new f5();
        return new f5(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AnrV2Integration$ParseResult$Type
// ============================================================
package io.sentry.android.core;

final class AnrV2Integration$ParseResult$Type extends Enum {
    private static final AnrV2Integration$ParseResult$Type[] $VALUES;
    public static final AnrV2Integration$ParseResult$Type DUMP;
    public static final AnrV2Integration$ParseResult$Type ERROR;
    public static final AnrV2Integration$ParseResult$Type NO_DUMP;

    private static AnrV2Integration$ParseResult$Type[] $values() {
        return v0;
    }

    static <clinit>() {
        new AnrV2Integration$ParseResult$Type("DUMP", 0);
        DUMP = new AnrV2Integration$ParseResult$Type(..);
        new AnrV2Integration$ParseResult$Type("NO_DUMP", 1);
        NO_DUMP = new AnrV2Integration$ParseResult$Type(..);
        new AnrV2Integration$ParseResult$Type("ERROR", 2);
        ERROR = new AnrV2Integration$ParseResult$Type(..);
        AnrV2Integration$ParseResult$Type.$values();
        $VALUES = AnrV2Integration$ParseResult$Type.$values(..);
        return;
    }

    private AnrV2Integration$ParseResult$Type(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static AnrV2Integration$ParseResult$Type valueOf(String p0) {
        Enum.valueOf(AnrV2Integration$ParseResult$Type.class, p0);
        return Enum.valueOf(..);
    }

    public static AnrV2Integration$ParseResult$Type[] values() {
        AnrV2Integration$ParseResult$Type[].clone();
        return AnrV2Integration$ParseResult$Type[].clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.AppState$LifecycleObserver$1
// ============================================================
package io.sentry.android.core;

class AppState$LifecycleObserver$1 extends CopyOnWriteArrayList {
    public final c0 d;

    public AppState$LifecycleObserver$1(c0 p0) {
        d = p0;
        new CopyOnWriteArrayList();
        return;
    }

    public final boolean add(Object p0) {
        CopyOnWriteArrayList.add(p0);
        Boolean.FALSE.equals(v);
        if (if-eqz(Boolean.equals(..))) goto L_18;
        p0.g();
        return CopyOnWriteArrayList.add(..);
      L_18:
        Boolean.TRUE.equals(v);
        if (if-eqz(Boolean.equals(..))) goto L_29;
        p0.p();
      L_29:
        return CopyOnWriteArrayList.add(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.EnvelopeFileObserverIntegration$OutboxEnvelopeFileObserverIntegration
// ============================================================
package io.sentry.android.core;

final class EnvelopeFileObserverIntegration$OutboxEnvelopeFileObserverIntegration extends EnvelopeFileObserverIntegration {
}

