// Package bundle: io.sentry.ndk (5 classes)

// ============================================================
// CLASS: io.sentry.ndk.DebugImage
// ============================================================
package io.sentry.ndk;

public final class DebugImage {
    private String arch;
    private String codeFile;
    private String codeId;
    private String debugFile;
    private String debugId;
    private String imageAddr;
    private Long imageSize;
    private String type;
    private Map unknown;
    private String uuid;

    public DebugImage() {
        new Object();
        return;
    }

    public String getArch() {
        return arch;
    }

    public String getCodeFile() {
        return codeFile;
    }

    public String getCodeId() {
        return codeId;
    }

    public String getDebugFile() {
        return debugFile;
    }

    public String getDebugId() {
        return debugId;
    }

    public String getImageAddr() {
        return imageAddr;
    }

    public Long getImageSize() {
        return imageSize;
    }

    public String getType() {
        return type;
    }

    public String getUuid() {
        return uuid;
    }

    public void setArch(String p0) {
        arch = p0;
        return;
    }

    public void setCodeFile(String p0) {
        codeFile = p0;
        return;
    }

    public void setCodeId(String p0) {
        codeId = p0;
        return;
    }

    public void setDebugFile(String p0) {
        debugFile = p0;
        return;
    }

    public void setDebugId(String p0) {
        debugId = p0;
        return;
    }

    public void setImageAddr(String p0) {
        imageAddr = p0;
        return;
    }

    public void setImageSize(long p0) {
        Long.valueOf(p0, v2);
        imageSize = Long.valueOf(..);
        return;
    }

    public void setImageSize(Long p0) {
        imageSize = p0;
        return;
    }

    public void setType(String p0) {
        type = p0;
        return;
    }

    public void setUuid(String p0) {
        uuid = p0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.ndk.NativeScope
// ============================================================
package io.sentry.ndk;

public final class NativeScope {
    public static void nativeAddBreadcrumb(String p0, String p1, String p2, String p3, String p4, String p5) {
        // native or abstract
    }

    public static void nativeRemoveTag(String p0) {
        // native or abstract
    }

    public static void nativeRemoveUser() {
        // native or abstract
    }

    public static void nativeSetTag(String p0, String p1) {
        // native or abstract
    }

    public static void nativeSetTrace(String p0, String p1) {
        // native or abstract
    }

    public static void nativeSetUser(String p0, String p1, String p2, String p3) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.ndk.NdkHandlerStrategy
// ============================================================
package io.sentry.ndk;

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
// CLASS: io.sentry.ndk.NdkOptions
// ============================================================
package io.sentry.ndk;

public final class NdkOptions {
    private final String dist;
    private final String dsn;
    private final String environment;
    private final boolean isDebug;
    private final int maxBreadcrumbs;
    private NdkHandlerStrategy ndkHandlerStrategy;
    private final String outboxPath;
    private final String release;
    private final String sdkName;
    private float tracesSampleRate;

    public NdkOptions(String p0, boolean p1, String p2, String p3, String p4, String p5, int p6, String p7) {
        new Object();
        ndkHandlerStrategy = NdkHandlerStrategy.SENTRY_HANDLER_STRATEGY_DEFAULT;
        tracesSampleRate = 0;
        dsn = p0;
        isDebug = p1;
        outboxPath = p2;
        release = p3;
        environment = p4;
        dist = p5;
        maxBreadcrumbs = p6;
        sdkName = p7;
        return;
    }

    public String getDist() {
        return dist;
    }

    public String getDsn() {
        return dsn;
    }

    public String getEnvironment() {
        return environment;
    }

    public int getMaxBreadcrumbs() {
        return maxBreadcrumbs;
    }

    public int getNdkHandlerStrategy() {
        ndkHandlerStrategy.getValue();
        return NdkHandlerStrategy.getValue(..);
    }

    public String getOutboxPath() {
        return outboxPath;
    }

    public String getRelease() {
        return release;
    }

    public String getSdkName() {
        return sdkName;
    }

    public float getTracesSampleRate() {
        return tracesSampleRate;
    }

    public boolean isDebug() {
        return isDebug;
    }

    public void setNdkHandlerStrategy(NdkHandlerStrategy p0) {
        ndkHandlerStrategy = p0;
        return;
    }

    public void setTracesSampleRate(float p0) {
        tracesSampleRate = p0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.ndk.SentryNdk
// ============================================================
package io.sentry.ndk;

public final class SentryNdk {
    private static boolean nativeLibrariesLoaded;

    private SentryNdk() {
        new Object();
        return;
    }

    public static void close() {
        SentryNdk.loadNativeLibraries();
        SentryNdk.shutdown();
        return;
    }

    public static void init(NdkOptions p0) {
        SentryNdk.loadNativeLibraries();
        SentryNdk.initSentryNative(p0);
        return;
    }

    private static void initSentryNative(NdkOptions p0) {
        // native or abstract
    }

    public static void loadNativeLibraries() {
        if (if-nez(SentryNdk.nativeLibrariesLoaded)) goto L_1c;
        System.loadLibrary("log");
        System.loadLibrary("sentry");
        System.loadLibrary("sentry-android");
        nativeLibrariesLoaded = 1;
      L_1c:
        return;
      L_1e:
        throw 1;
    }

    private static void shutdown() {
        // native or abstract
    }

}

