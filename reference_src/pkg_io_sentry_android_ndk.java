// Package bundle: io.sentry.android.ndk (4 classes)

// ============================================================
// CLASS: io.sentry.android.ndk.SentryNdk
// ============================================================
package io.sentry.android.ndk;

public final class SentryNdk {
    private static final CountDownLatch loadLibraryLatch;

    static <clinit>() {
        new CountDownLatch(1);
        loadLibraryLatch = new CountDownLatch(..);
        new p(3);
        new Thread(new p(..), "SentryNdkLoadLibs");
        new Thread(..).start();
        return;
    }

    private SentryNdk() {
        new Object();
        return;
    }

    public static void a() {
        SentryNdk.lambda$static$0();
        return;
    }

    public static void close() {
        SentryNdk.loadLibraryLatch.await(2000L, v3, TimeUnit.MILLISECONDS);
        if (if-eqz(CountDownLatch.await(..))) goto L_10;
        SentryNdk.close();
        return;
      L_10:
        new IllegalStateException("Timeout waiting for Sentry NDK library to load");
        throw new IllegalStateException(..);
        new IllegalStateException("Thread interrupted while waiting for NDK libs to be loaded", new IllegalStateException(..));
        throw new IllegalStateException(..);
    }

    public static void init(SentryAndroidOptions p0) {
        p0.getSdkVersion();
        if (if-nez(v5.getSdkVersion(..))) goto L_9;
      L_9:
        x4.d();
        x4.d(..).b("maven:io.sentry:sentry-android-ndk", "8.30.0");
      L_14:
        SentryNdk.loadLibraryLatch.await(2000L, v3, TimeUnit.MILLISECONDS);
        if (if-eqz(CountDownLatch.await(..))) goto L_a6;
        p0.getDsn();
        a.P(v5.getDsn(..), "DSN is required for sentry-ndk");
        p0.isDebug();
        p0.getOutboxPath();
        a.P(v5.getOutboxPath(..), "outbox path is required for sentry-ndk");
        p0.getRelease();
        p0.getEnvironment();
        p0.getDist();
        p0.getMaxBreadcrumbs();
        p0.getNativeSdkName();
        new NdkOptions(v5.getDsn(..), v5.isDebug(..), v5.getOutboxPath(..), v5.getRelease(..), v5.getEnvironment(..), v5.getDist(..), v5.getMaxBreadcrumbs(..), SentryAndroidOptions.getNativeSdkName(..));
        p0.getNdkHandlerStrategy();
        NdkHandlerStrategy.getValue();
        if (if-ne(SentryAndroidOptions.getNdkHandlerStrategy(..), NdkHandlerStrategy.getValue(..))) goto L_61;
        new NdkOptions(..).setNdkHandlerStrategy(NdkHandlerStrategy.SENTRY_HANDLER_STRATEGY_DEFAULT);
      L_61:
        NdkHandlerStrategy.getValue();
        if (if-ne(NdkHandlerStrategy.SENTRY_HANDLER_STRATEGY_DEFAULT, NdkHandlerStrategy.getValue(..))) goto L_6e;
        new NdkOptions(..).setNdkHandlerStrategy(NdkHandlerStrategy.SENTRY_HANDLER_STRATEGY_CHAIN_AT_START);
      L_6e:
        p0.getTracesSampleRate();
        if (if-nez(v5.getTracesSampleRate(..))) goto L_79;
        new NdkOptions(..).setTracesSampleRate(0);
      L_79:
        0.floatValue();
        new NdkOptions(..).setTracesSampleRate(Double.floatValue(..));
      L_80:
        SentryNdk.init(new NdkOptions(..));
        p0.isEnableScopeSync();
        if (if-eqz(SentryAndroidOptions.isEnableScopeSync(..))) goto L_9d;
        new Object();
        new Object();
        a = p0;
        b = new Object(..);
        VarHandle.storeStoreFence();
        p0.addScopeObserver(new Object(..));
      L_9d:
        new Object();
        p0.setDebugImagesLoader(new Object(..));
        return;
      L_a6:
        new IllegalStateException("Timeout waiting for Sentry NDK library to load");
        throw new IllegalStateException(..);
        new IllegalStateException("Thread interrupted while waiting for NDK libs to be loaded", "Timeout waiting for Sentry NDK library to load");
        throw new IllegalStateException(..);
    }

    private static void lambda$static$0() {
        SentryNdk.loadNativeLibraries();
        SentryNdk.loadLibraryLatch.countDown();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.ndk.AppClass_234 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.ndk.AppClass_234
package io.sentry.android.ndk;

public final class AppClass_234 /* orig: a */ {
    static <clinit>() {
        new ReentrantLock();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.ndk.AppClass_235 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.ndk.AppClass_235
package io.sentry.android.ndk;

public final class AppClass_235 /* orig: b */ extends p3 {
    public SentryAndroidOptions a;
    public NativeScope b;

    public final void e(f0 p0) {
        a.getExecutorService();
        new q3(7);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        b1.submit(new q3(..));
        return;
        a.getLogger();
        r0.b(SentryLevel.ERROR, this, "Scope sync setUser has an error.", 0);
        return;
    }

    public final void f(String p0, String p1) {
        a.getExecutorService();
        new p3(24);
        e = this;
        i = p0;
        v = p1;
        VarHandle.storeStoreFence();
        b1.submit(new p3(..));
        return;
        a.getLogger();
        r0.b(SentryLevel.ERROR, this, "Scope sync setTag(%s) has an error.", v5);
        return;
    }

    public final void o(f p0) {
        a.getExecutorService();
        new q3(5);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        b1.submit(new q3(..));
        return;
        a.getLogger();
        r0.b(SentryLevel.ERROR, this, "Scope sync addBreadcrumb has an error.", 0);
        return;
    }

    public final void r(h6 p0, n3 p1) {
        if (if-nez(p0)) goto L_5;
        return;
      L_5:
        a.getExecutorService();
        new q3(8);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        b1.submit(new q3(..));
        return;
        a.getLogger();
        r0.b(SentryLevel.ERROR, this, "Scope sync setTrace failed.", 0);
        return;
    }

    public final void t(String p0) {
        a.getExecutorService();
        new q3(6);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        b1.submit(new q3(..));
        return;
        a.getLogger();
        r0.b(SentryLevel.ERROR, this, "Scope sync removeTag(%s) has an error.", v5);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.ndk.AppClass_236 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.ndk.AppClass_236
package io.sentry.android.ndk;

public abstract class AppClass_236 /* orig: c */ {
    public static final int a;

    static <clinit>() {
        x4.d();
        x4.d(..).b("maven:io.sentry:sentry-android-ndk", "8.30.0");
        return;
    }

}

