// Package bundle: com.revenuecat.purchases.storage (20 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileCache
// ============================================================
package com.revenuecat.purchases.storage;

public final class DefaultFileCache {
    private static final int BUFFER_SIZE = 262144;
    public static final DefaultFileCache$Companion Companion = null;
    public static final String DEFAULT_SUBDIR = "rc_files";
    private final y63 cacheDir$delegate;
    private final Context context;
    private final String subDir;

    static <clinit>() {
        new DefaultFileCache$Companion(0);
        Companion = new DefaultFileCache$Companion(..);
        return;
    }

    public DefaultFileCache(Context p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        context = p0;
        subDir = p1;
        new DefaultFileCache$cacheDir$2(new Object(..));
        a.b(new DefaultFileCache$cacheDir$2(..));
        cacheDir$delegate = a.b(..);
        return;
    }

    public DefaultFileCache(Context p0, String p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        new DefaultFileCache(p0, "rc_files");
        return;
    }

    public static final Context access$getContext$p(DefaultFileCache p0) {
        return context;
    }

    public static final String access$getSubDir$p(DefaultFileCache p0) {
        return subDir;
    }

    private final File getCacheDir() {
        cacheDir$delegate.getValue();
        return y63.getValue(..);
    }

    private final boolean isFalse(boolean p0) {
        return this;
    }

    private final void streamToFile(InputStream p0, File p1) {
        new FileOutputStream(p1);
        a.j(new FileOutputStream(..), p1);
        ra7.r(p0, a.j(..), 0x40000);
        a.j(..).close();
        return;
        throw p0;
        ra7.n(a.j(..), p0);
        throw 0x40000;
    }

    private final boolean streamToFileAndCompareChecksum(InputStream p0, File p1, Checksum p2) {
        p2.getAlgorithm();
        Checksum.getAlgorithm(..).getAlgorithmName();
        MessageDigest.getInstance(Checksum$Algorithm.getAlgorithmName(..));
        new FileOutputStream(p1);
        a.j(new FileOutputStream(..), p1);
      L_19:
        p0.read(0x40000);
        if (if-eq(InputStream.read(..), -1)) goto L_2a;
        MessageDigest.getInstance(..).update(0x40000, 0, InputStream.read(..));
        a.j(..).write(0x40000, 0, InputStream.read(..));
      L_2a:
        a.j(..).flush();
        a.j(..).close();
        MessageDigest.getInstance(..).digest();
        p2.getAlgorithm();
        MessageDigest.digest(..).getClass();
        ChecksumKt.toHexString(MessageDigest.digest(..));
        new Checksum(Checksum.getAlgorithm(..), ChecksumKt.toHexString(..));
        p2.equals(new Checksum(..));
        return Checksum.equals(..);
      L_49:
        throw Checksum.equals(..);
        ra7.n(Checksum.getAlgorithm(..), Checksum.equals(..));
        throw new Checksum(..);
    }

    public boolean cachedContentExists(URI p0) {
        p0.getClass();
        new File(p0);
        new File(..).exists();
        return File.exists(..);
    }

    public URI generateLocalFilesystemURI(URL p0, Checksum p1) {
        p0.getClass();
        p0.toString();
        URL.toString(..).getClass();
        URL.toString(..).getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        UtilsKt.md5Hex(String.getBytes(..));
        new StringBuilder();
        new File(UtilsKt.md5Hex(..));
        new File(..).getName();
        new StringBuilder(..).append(File.getName(..));
        if (if-eqz(p1)) goto L_32;
        p1.getValue();
        if (if-nez(Checksum.getValue(..))) goto L_33;
      L_32:
      L_33:
        new StringBuilder(..).append("");
        new StringBuilder(..).toString();
        StringBuilder.toString(..).length();
        if (if-nez(CharSequence.length(..))) goto L_42;
        return 0;
      L_42:
        p0.getPath();
        URL.getPath(..).getClass();
        StringsKt.b0(46, URL.getPath(..), "");
        sx2.h(46, StringBuilder.toString(..), StringsKt.b0(..));
        0.getCacheDir();
        new File(DefaultFileCache.getCacheDir(..), sx2.h(..));
        new File(..).toURI();
        return File.toURI(..);
    }

    public void saveData(InputStream p0, URI p1, Checksum p2) {
        p0.getClass();
        p1.getClass();
        new File(p1);
        new File(..).getParentFile();
        File.createTempFile("rc_download_", ".tmp", File.getParentFile(..));
        if (if-eqz(p2)) goto L_30;
        File.createTempFile(..).getClass();
        DefaultFileCache.streamToFileAndCompareChecksum(p0, File.createTempFile(..), p2);
        DefaultFileCache.isFalse(DefaultFileCache.streamToFileAndCompareChecksum(..));
        if (if-eqz(DefaultFileCache.isFalse(..))) goto L_36;
        File.createTempFile(..).delete();
        return;
      L_30:
        File.createTempFile(..).getClass();
        DefaultFileCache.isFalse(..).streamToFile(DefaultFileCache.streamToFileAndCompareChecksum(..), File.createTempFile(..));
      L_36:
        File.createTempFile(..).renameTo(new File(..));
        if (if-nez(File.renameTo(..))) goto L_79;
        vu1.e(File.createTempFile(..), new File(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_76;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder("Failed to copy temp file to final file: ");
        File.renameTo(..).getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), StringBuilder.toString(..));
      L_76:
        new File(..).delete();
      L_79:
        File.createTempFile(..).delete();
        return;
      L_7d:
        File.createTempFile(..).delete();
        throw StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileRepository
// ============================================================
package com.revenuecat.purchases.storage;

public final class DefaultFileRepository {
    private final LocalFileCache fileCacheManager;
    private final CoroutineScope ioScope;
    private final LogHandler logHandler;
    private final KeyedDeferredValueStore store;
    private final UrlConnectionFactory urlConnectionFactory;

    public DefaultFileRepository(Context p0, String p1) {
        p0.getClass();
        p1.getClass();
        new DefaultFileCache(p0, p1);
        new DefaultFileRepository(0, new DefaultFileCache(..), 0, 0, 0, 29, 0);
        return;
    }

    public DefaultFileRepository(Context p0, String p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        new DefaultFileRepository(p0, "rc_files");
        return;
    }

    public DefaultFileRepository(KeyedDeferredValueStore p0, LocalFileCache p1, CoroutineScope p2, LogHandler p3, UrlConnectionFactory p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Object();
        store = p0;
        fileCacheManager = p1;
        ioScope = p2;
        logHandler = p3;
        urlConnectionFactory = p4;
        return;
    }

    public DefaultFileRepository(KeyedDeferredValueStore p0, LocalFileCache p1, CoroutineScope p2, LogHandler p3, UrlConnectionFactory p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_b;
        new KeyedDeferredValueStore(0, 1, 0);
      L_b:
        if (if-eqz(new KeyedDeferredValueStore(..))) goto L_1e;
        DefaultIoScheduler.e.plus(NonCancellable.d);
        CoroutineScopeKt.a(a.plus(..));
      L_1e:
        if (if-eqz(a.plus(..))) goto L_27;
        LogWrapperKt.getCurrentLogHandler();
      L_27:
        if (if-eqz(a.plus(..))) goto L_31;
        new DefaultUrlConnectionFactory();
      L_31:
        new DefaultFileRepository(new KeyedDeferredValueStore(..), p1, CoroutineScopeKt.a(..), LogWrapperKt.getCurrentLogHandler(..), new DefaultUrlConnectionFactory(..));
        return;
    }

    public static final UrlConnection access$downloadFile(DefaultFileRepository p0, URL p1) {
        p0.downloadFile(p1);
        return DefaultFileRepository.downloadFile(..);
    }

    public static final LocalFileCache access$getFileCacheManager$p(DefaultFileRepository p0) {
        return fileCacheManager;
    }

    public static final CoroutineScope access$getIoScope$p(DefaultFileRepository p0) {
        return ioScope;
    }

    public static final LogHandler access$getLogHandler$p(DefaultFileRepository p0) {
        return logHandler;
    }

    public static final void access$saveCachedFile(DefaultFileRepository p0, URI p1, UrlConnection p2, Checksum p3) {
        p0.saveCachedFile(p1, p2, p3);
        return;
    }

    private final UrlConnection downloadFile(URL p0) {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_3a;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder("Downloading remote file from ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), StringBuilder.toString(..));
      L_3a:
        p0.toString();
        URL.toString(..).getClass();
        UrlConnectionFactory.createConnection$default(urlConnectionFactory, URL.toString(..), 5000, 5000, 0, 8, 0);
        UrlConnection.getResponseCode();
        if (if-ne(UrlConnection.getResponseCode(..), 200)) goto L_58;
        return UrlConnectionFactory.createConnection$default(..);
      L_58:
        UrlConnection.disconnect();
        new StringBuilder("HTTP ");
        UrlConnection.getResponseCode();
        new StringBuilder(..).append(UrlConnection.getResponseCode(..));
        new StringBuilder(..).append(" when downloading file at: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new IOException(StringBuilder.toString(..));
        throw new IOException(..);
      L_79:
        new StringBuilder("Failed to fetch file from remote source: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(". Error: ");
        StringBuilder.toString(..).getLocalizedMessage();
        new StringBuilder(..).append(Throwable.getLocalizedMessage(..));
        new StringBuilder(..).toString();
        logHandler.e("FileRepository", StringBuilder.toString(..), StringBuilder.toString(..));
        new DefaultFileRepository$Error$FailedToFetchFileFromRemoteSource(StringBuilder.toString(..));
        throw new DefaultFileRepository$Error$FailedToFetchFileFromRemoteSource(..);
    }

    private final void saveCachedFile(URI p0, UrlConnection p1, Checksum p2) {
        p1.getInputStream();
        fileCacheManager.saveData(UrlConnection.getInputStream(..), p0, p2);
        ra7.n(UrlConnection.getInputStream(..), 0);
        p1.disconnect();
        return;
        throw 0;
        ra7.n(UrlConnection.getInputStream(..), 0);
        throw fileCacheManager;
      L_24:
        new StringBuilder("Failed to save cached file: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(". Error: ");
        0.getLocalizedMessage();
        new StringBuilder(..).append(Throwable.getLocalizedMessage(..));
        new StringBuilder(..).toString();
        logHandler.e("FileRepository", StringBuilder.toString(..), 0);
        new DefaultFileRepository$Error$FailedToSaveCachedFile(StringBuilder.toString(..));
        throw new DefaultFileRepository$Error$FailedToSaveCachedFile(..);
      L_47:
        new StringBuilder(new StringBuilder(..));
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append(": ");
        0.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        logHandler.e("FileRepository", StringBuilder.toString(..), 0);
        new DefaultFileRepository$Error$ChecksumValidationFailed(StringBuilder.toString(..));
        throw new DefaultFileRepository$Error$ChecksumValidationFailed(..);
      L_6a:
        p1.disconnect();
        throw new DefaultFileRepository$Error$ChecksumValidationFailed(..);
    }

    public Object generateOrGetCachedFileURL(URL p0, Checksum p1, nv0 p2) {
        new DefaultFileRepository$CacheKey(p0, p1);
        new DefaultFileRepository$generateOrGetCachedFileURL$2(this, p0, p1);
        store.getOrPut(new DefaultFileRepository$CacheKey(..), new DefaultFileRepository$generateOrGetCachedFileURL$2(..));
        KeyedDeferredValueStore.getOrPut(..).q0(p2);
        return Deferred.q0(..);
    }

    public URI getFile(URL p0, Checksum p1) {
        p0.getClass();
        fileCacheManager.generateLocalFilesystemURI(p0, p1);
        if (if-eqz(LocalFileCache.generateLocalFilesystemURI(..))) goto L_15;
        fileCacheManager.cachedContentExists(LocalFileCache.generateLocalFilesystemURI(..));
        if (if-eqz(LocalFileCache.cachedContentExists(..))) goto L_15;
        return LocalFileCache.generateLocalFilesystemURI(..);
      L_15:
        return 0;
    }

    public final KeyedDeferredValueStore getStore$purchases_defaultsRelease() {
        return store;
    }

    public void prefetch(List p0) {
        p0.getClass();
        new DefaultFileRepository$prefetch$1(p0, this, 0);
        BuildersKt.d(ioScope, 0, 0, new DefaultFileRepository$prefetch$1(..), 3);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.FileRepository
// ============================================================
package com.revenuecat.purchases.storage;

public abstract class FileRepository {
    public static Object generateOrGetCachedFileURL$default(FileRepository p0, URL p1, Checksum p2, nv0 p3, int p4, Object p5) {
        if (if-nez(p5)) goto L_c;
        if (if-eqz(p4)) goto L_7;
      L_7:
        p0.generateOrGetCachedFileURL(p1, 0, p3);
        return FileRepository.generateOrGetCachedFileURL(..);
      L_c:
        ts3.m("Super calls with default arguments not supported in this target, function: generateOrGetCachedFileURL");
        return 0;
    }

    public static URI getFile$default(FileRepository p0, URL p1, Checksum p2, int p3, Object p4) {
        if (if-nez(p4)) goto L_c;
        if (if-eqz(p3)) goto L_7;
      L_7:
        p0.getFile(p1, 0);
        return FileRepository.getFile(..);
      L_c:
        ts3.m("Super calls with default arguments not supported in this target, function: getFile");
        return 0;
    }

    public abstract Object generateOrGetCachedFileURL(URL p0, Checksum p1, nv0 p2) {
        // native or abstract
    }

    public abstract URI getFile(URL p0, Checksum p1) {
        // native or abstract
    }

    public abstract void prefetch(List p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.KeyedDeferredValueStore
// ============================================================
package com.revenuecat.purchases.storage;

public final class KeyedDeferredValueStore {
    private final Map deferred;
    private final Object lock;

    public KeyedDeferredValueStore() {
        new KeyedDeferredValueStore(0, 1, 0);
        return;
    }

    public KeyedDeferredValueStore(Object p0) {
        p0.getClass();
        new Object();
        lock = p0;
        new LinkedHashMap();
        deferred = new LinkedHashMap(..);
        return;
    }

    public KeyedDeferredValueStore(Object p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_9;
        new KeyedDeferredValueStore$1();
      L_9:
        new KeyedDeferredValueStore(new KeyedDeferredValueStore$1(..));
        return;
    }

    public static final Object access$getLock$p(KeyedDeferredValueStore p0) {
        return lock;
    }

    private final Deferred forgettingFailure(Object p0, Function0 p1) {
        p1.invoke();
        new KeyedDeferredValueStore$forgettingFailure$1$1(this, p0);
        Function0.invoke(..).K(new KeyedDeferredValueStore$forgettingFailure$1$1(..));
        return Function0.invoke(..);
    }

    public final Map getDeferred() {
        return deferred;
    }

    public final Deferred getOrPut(Object p0, Function0 p1) {
        p1.getClass();
        deferred.get(p0);
        if (if-nez(Map.get(..))) goto L_1c;
        KeyedDeferredValueStore.forgettingFailure(p0, p1);
        deferred.put(p0, KeyedDeferredValueStore.forgettingFailure(..));
      L_1c:
        return KeyedDeferredValueStore.forgettingFailure(..);
      L_1e:
        throw deferred;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.LocalFileCache
// ============================================================
package com.revenuecat.purchases.storage;

public abstract class LocalFileCache {
    public static URI generateLocalFilesystemURI$default(LocalFileCache p0, URL p1, Checksum p2, int p3, Object p4) {
        if (if-nez(p4)) goto L_c;
        if (if-eqz(p3)) goto L_7;
      L_7:
        p0.generateLocalFilesystemURI(p1, 0);
        return LocalFileCache.generateLocalFilesystemURI(..);
      L_c:
        ts3.m("Super calls with default arguments not supported in this target, function: generateLocalFilesystemURI");
        return 0;
    }

    public static void saveData$default(LocalFileCache p0, InputStream p1, URI p2, Checksum p3, int p4, Object p5) {
        if (if-nez(p5)) goto L_b;
        if (if-eqz(p4)) goto L_7;
      L_7:
        p0.saveData(p1, p2, 0);
        return;
      L_b:
        ts3.m("Super calls with default arguments not supported in this target, function: saveData");
        return;
    }

    public abstract boolean cachedContentExists(URI p0) {
        // native or abstract
    }

    public abstract URI generateLocalFilesystemURI(URL p0, Checksum p1) {
        // native or abstract
    }

    public abstract void saveData(InputStream p0, URI p1, Checksum p2) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileCache$Companion
// ============================================================
package com.revenuecat.purchases.storage;

public final class DefaultFileCache$Companion {
    private DefaultFileCache$Companion() {
        new Object();
        return;
    }

    public DefaultFileCache$Companion(DefaultConstructorMarker p0) {
        new DefaultFileCache$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileCache$cacheDir$2
// ============================================================
package com.revenuecat.purchases.storage;

final class DefaultFileCache$cacheDir$2 extends Lambda {
    final DefaultFileCache this$0;

    public DefaultFileCache$cacheDir$2(DefaultFileCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final File invoke() {
        DefaultFileCache.access$getContext$p(this$0);
        Context.getCacheDir();
        DefaultFileCache.access$getSubDir$p(this$0);
        new File(Context.getCacheDir(..), DefaultFileCache.access$getSubDir$p(..));
        new File(..).exists();
        if (if-nez(File.exists(..))) goto L_1e;
        new File(..).mkdirs();
      L_1e:
        return new File(..);
    }

    public Object invoke() {
        DefaultFileCache$cacheDir$2.invoke();
        return DefaultFileCache$cacheDir$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileRepository$CacheKey
// ============================================================
package com.revenuecat.purchases.storage;

public final class DefaultFileRepository$CacheKey {
    private final Checksum checksum;
    private final URL url;

    public DefaultFileRepository$CacheKey(URL p0, Checksum p1) {
        p0.getClass();
        new Object();
        url = p0;
        checksum = p1;
        return;
    }

    public static DefaultFileRepository$CacheKey copy$default(DefaultFileRepository$CacheKey p0, URL p1, Checksum p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(url, checksum);
        return DefaultFileRepository$CacheKey.copy(..);
    }

    public final URL component1() {
        return url;
    }

    public final Checksum component2() {
        return checksum;
    }

    public final DefaultFileRepository$CacheKey copy(URL p0, Checksum p1) {
        p0.getClass();
        new DefaultFileRepository$CacheKey(p0, p1);
        return new DefaultFileRepository$CacheKey(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(url, url);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(checksum, checksum);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Checksum getChecksum() {
        return checksum;
    }

    public final URL getUrl() {
        return url;
    }

    public int hashCode() {
        url.hashCode();
        if (if-nez(checksum)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return URL.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CacheKey(url=");
        new StringBuilder(..).append(url);
        new StringBuilder(..).append(", checksum=");
        new StringBuilder(..).append(checksum);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileRepository$Error
// ============================================================
package com.revenuecat.purchases.storage;

public abstract class DefaultFileRepository$Error extends IOException {
    private DefaultFileRepository$Error(String p0) {
        new IOException(p0);
        return;
    }

    public DefaultFileRepository$Error(String p0, DefaultConstructorMarker p1) {
        new DefaultFileRepository$Error(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileRepository$Error$ChecksumValidationFailed
// ============================================================
package com.revenuecat.purchases.storage;

public final class DefaultFileRepository$Error$ChecksumValidationFailed extends DefaultFileRepository$Error {
    public DefaultFileRepository$Error$ChecksumValidationFailed(String p0) {
        p0.getClass();
        new DefaultFileRepository$Error(p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileRepository$Error$FailedToCreateCacheDirectory
// ============================================================
package com.revenuecat.purchases.storage;

public final class DefaultFileRepository$Error$FailedToCreateCacheDirectory extends DefaultFileRepository$Error {
    public DefaultFileRepository$Error$FailedToCreateCacheDirectory(String p0) {
        p0.getClass();
        new StringBuilder("Failed to create cache directory for ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new DefaultFileRepository$Error(StringBuilder.toString(..), 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileRepository$Error$FailedToFetchFileFromRemoteSource
// ============================================================
package com.revenuecat.purchases.storage;

public final class DefaultFileRepository$Error$FailedToFetchFileFromRemoteSource extends DefaultFileRepository$Error {
    public DefaultFileRepository$Error$FailedToFetchFileFromRemoteSource(String p0) {
        p0.getClass();
        new DefaultFileRepository$Error(p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileRepository$Error$FailedToSaveCachedFile
// ============================================================
package com.revenuecat.purchases.storage;

public final class DefaultFileRepository$Error$FailedToSaveCachedFile extends DefaultFileRepository$Error {
    public DefaultFileRepository$Error$FailedToSaveCachedFile(String p0) {
        p0.getClass();
        new DefaultFileRepository$Error(p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileRepository$generateOrGetCachedFileURL$2
// ============================================================
package com.revenuecat.purchases.storage;

final class DefaultFileRepository$generateOrGetCachedFileURL$2 extends Lambda {
    final Checksum $checksum;
    final URL $url;
    final DefaultFileRepository this$0;

    public DefaultFileRepository$generateOrGetCachedFileURL$2(DefaultFileRepository p0, URL p1, Checksum p2) {
        this$0 = p0;
        $url = p1;
        $checksum = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DefaultFileRepository$generateOrGetCachedFileURL$2.invoke();
        return DefaultFileRepository$generateOrGetCachedFileURL$2.invoke(..);
    }

    public final Deferred invoke() {
        DefaultFileRepository.access$getIoScope$p(this$0);
        new DefaultFileRepository$generateOrGetCachedFileURL$2$1(this$0, $url, $checksum, 0);
        BuildersKt.b(DefaultFileRepository.access$getIoScope$p(..), 0, new DefaultFileRepository$generateOrGetCachedFileURL$2$1(..), 3);
        return BuildersKt.b(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileRepository$generateOrGetCachedFileURL$2$1
// ============================================================
package com.revenuecat.purchases.storage;

final class DefaultFileRepository$generateOrGetCachedFileURL$2$1 extends SuspendLambda {
    final Checksum $checksum;
    final URL $url;
    int label;
    final DefaultFileRepository this$0;

    public DefaultFileRepository$generateOrGetCachedFileURL$2$1(DefaultFileRepository p0, URL p1, Checksum p2, nv0 p3) {
        this$0 = p0;
        $url = p1;
        $checksum = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new DefaultFileRepository$generateOrGetCachedFileURL$2$1(this$0, $url, $checksum, p1);
        return new DefaultFileRepository$generateOrGetCachedFileURL$2$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        DefaultFileRepository$generateOrGetCachedFileURL$2$1.invoke(p0, p1);
        return DefaultFileRepository$generateOrGetCachedFileURL$2$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        DefaultFileRepository$generateOrGetCachedFileURL$2$1.create(p0, p1);
        DefaultFileRepository$generateOrGetCachedFileURL$2$1.invokeSuspend(Unit.a);
        return DefaultFileRepository$generateOrGetCachedFileURL$2$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_60;
        b.b(p0);
        DefaultFileRepository.access$getFileCacheManager$p(this$0);
        LocalFileCache.generateLocalFilesystemURI($url, $checksum);
        if (if-eqz(LocalFileCache.generateLocalFilesystemURI(..))) goto L_36;
        DefaultFileRepository.access$getFileCacheManager$p(this$0);
        LocalFileCache.cachedContentExists(LocalFileCache.generateLocalFilesystemURI(..));
        if (if-eqz(LocalFileCache.cachedContentExists(..))) goto L_26;
        return LocalFileCache.generateLocalFilesystemURI(..);
      L_26:
        DefaultFileRepository.access$downloadFile(this$0, $url);
        DefaultFileRepository.access$saveCachedFile(this$0, LocalFileCache.generateLocalFilesystemURI(..), DefaultFileRepository.access$downloadFile(..), $checksum);
        return LocalFileCache.generateLocalFilesystemURI(..);
      L_36:
        $url.toString();
        URL.toString(..).getClass();
        new DefaultFileRepository$Error$FailedToCreateCacheDirectory(URL.toString(..));
        DefaultFileRepository.access$getLogHandler$p(this$0);
        new StringBuilder("Failed to create cache directory for ");
        new StringBuilder(..).append($url);
        new StringBuilder(..).toString();
        LogHandler.e("FileRepository", StringBuilder.toString(..), new DefaultFileRepository$Error$FailedToCreateCacheDirectory(..));
        throw new DefaultFileRepository$Error$FailedToCreateCacheDirectory(..);
      L_60:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.DefaultFileRepository$prefetch$1
// ============================================================
package com.revenuecat.purchases.storage;

final class DefaultFileRepository$prefetch$1 extends SuspendLambda {
    final List $urls;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final DefaultFileRepository this$0;

    public DefaultFileRepository$prefetch$1(List p0, DefaultFileRepository p1, nv0 p2) {
        $urls = p0;
        this$0 = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new DefaultFileRepository$prefetch$1($urls, this$0, p1);
        return new DefaultFileRepository$prefetch$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        DefaultFileRepository$prefetch$1.invoke(p0, p1);
        return DefaultFileRepository$prefetch$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        DefaultFileRepository$prefetch$1.create(p0, p1);
        DefaultFileRepository$prefetch$1.invokeSuspend(Unit.a);
        return DefaultFileRepository$prefetch$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_22;
        if (if-ne(label, 1)) goto L_1b;
        b.b(p0);
      L_1b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_22:
        b.b(p0);
        $urls.iterator();
      L_2f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_72;
        Iterable.iterator(..).next();
        L$0 = this$0;
        L$1 = Iterable.iterator(..);
        L$2 = d;
        label = 1;
        this$0.generateOrGetCachedFileURL(d, e, 0);
        if (if-ne(DefaultFileRepository.generateOrGetCachedFileURL(..), CoroutineSingletons.d)) goto L_2f;
        return CoroutineSingletons.d;
      L_52:
        DefaultFileRepository.access$getLogHandler$p(this$0);
        new StringBuilder("Prefetch failed for ");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(": ");
        new StringBuilder(..).append(DefaultFileRepository.generateOrGetCachedFileURL(..));
        new StringBuilder(..).toString();
        LogHandler.e("FileRepository", StringBuilder.toString(..), DefaultFileRepository.generateOrGetCachedFileURL(..));
      L_72:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.FileRepository$DefaultImpls
// ============================================================
package com.revenuecat.purchases.storage;

public final class FileRepository$DefaultImpls {
    public static Object generateOrGetCachedFileURL$default(FileRepository p0, URL p1, Checksum p2, nv0 p3, int p4, Object p5) {
        FileRepository.generateOrGetCachedFileURL$default(p0, p1, p2, p3, p4, p5);
        return FileRepository.generateOrGetCachedFileURL$default(..);
    }

    public static URI getFile$default(FileRepository p0, URL p1, Checksum p2, int p3, Object p4) {
        FileRepository.getFile$default(p0, p1, p2, p3, p4);
        return FileRepository.getFile$default(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.KeyedDeferredValueStore$1
// ============================================================
package com.revenuecat.purchases.storage;

public final class KeyedDeferredValueStore$1 {
    public KeyedDeferredValueStore$1() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.KeyedDeferredValueStore$forgettingFailure$1$1
// ============================================================
package com.revenuecat.purchases.storage;

final class KeyedDeferredValueStore$forgettingFailure$1$1 extends Lambda {
    final Object $key;
    final KeyedDeferredValueStore this$0;

    public KeyedDeferredValueStore$forgettingFailure$1$1(KeyedDeferredValueStore p0, Object p1) {
        this$0 = p0;
        $key = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        KeyedDeferredValueStore$forgettingFailure$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Throwable p0) {
        if (if-eqz(p0)) goto L_17;
        KeyedDeferredValueStore.access$getLock$p(this$0);
        this$0.getDeferred();
        Map.remove($key);
        return;
        throw $key;
      L_17:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.storage.LocalFileCache$DefaultImpls
// ============================================================
package com.revenuecat.purchases.storage;

public final class LocalFileCache$DefaultImpls {
    public static URI generateLocalFilesystemURI$default(LocalFileCache p0, URL p1, Checksum p2, int p3, Object p4) {
        LocalFileCache.generateLocalFilesystemURI$default(p0, p1, p2, p3, p4);
        return LocalFileCache.generateLocalFilesystemURI$default(..);
    }

    public static void saveData$default(LocalFileCache p0, InputStream p1, URI p2, Checksum p3, int p4, Object p5) {
        LocalFileCache.saveData$default(p0, p1, p2, p3, p4, p5);
        return;
    }

}

