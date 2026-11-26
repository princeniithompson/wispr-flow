// Package bundle: com.revenuecat.purchases.common.security (10 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.security.EncryptedItemStorage
// ============================================================
package com.revenuecat.purchases.common.security;

public final class EncryptedItemStorage {
    private static final String CIPHER_TRANSFORMATION = "AES/GCM/NoPadding";
    public static final EncryptedItemStorage$Companion Companion = null;
    private static final String DEFAULT_SALT = "revenuecat";
    private static final String DEFAULT_STORAGE_NAME = "rc_secure";
    private static final int GCM_IV_LENGTH = 12;
    private static final int GCM_TAG_LENGTH_BITS = 128;
    private static final String KEY_ALGORITHM = "AES";
    private static final int KEY_LENGTH_BITS = 256;
    private static final String PBKDF2_ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final int PBKDF2_ITERATIONS = 100000;
    private final EncryptedItemStorage$Partition backup;
    private final CoroutineDispatcher computationDispatcher;
    private final CoroutineDispatcher ioDispatcher;
    private final SecretKey key;
    private final EncryptedItemStorage$Partition noBackup;

    static <clinit>() {
        new EncryptedItemStorage$Companion(0);
        Companion = new EncryptedItemStorage$Companion(..);
        return;
    }

    private EncryptedItemStorage(EncryptedItemStorage$Partition p0, EncryptedItemStorage$Partition p1, SecretKey p2, CoroutineDispatcher p3, CoroutineDispatcher p4) {
        new Object();
        backup = p0;
        noBackup = p1;
        key = p2;
        computationDispatcher = p3;
        ioDispatcher = p4;
        return;
    }

    public EncryptedItemStorage(EncryptedItemStorage$Partition p0, EncryptedItemStorage$Partition p1, SecretKey p2, CoroutineDispatcher p3, CoroutineDispatcher p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(Dispatchers.a)) goto L_f;
      L_f:
        new EncryptedItemStorage(p0, p1, p2, Dispatchers.a, DefaultIoScheduler.e);
        return;
    }

    public EncryptedItemStorage(EncryptedItemStorage$Partition p0, EncryptedItemStorage$Partition p1, SecretKey p2, CoroutineDispatcher p3, CoroutineDispatcher p4, DefaultConstructorMarker p5) {
        new EncryptedItemStorage(p0, p1, p2, p3, p4);
        return;
    }

    public EncryptedItemStorage(File p0, File p1, SecretKey p2, CoroutineDispatcher p3, CoroutineDispatcher p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        EncryptedItemStorage.Companion.loadStore$purchases_defaultsRelease(p0);
        new EncryptedItemStorage$Partition(p0, EncryptedItemStorage$Companion.loadStore$purchases_defaultsRelease(..));
        EncryptedItemStorage.Companion.loadStore$purchases_defaultsRelease(p1);
        new EncryptedItemStorage$Partition(p1, EncryptedItemStorage$Companion.loadStore$purchases_defaultsRelease(..));
        new EncryptedItemStorage(new EncryptedItemStorage$Partition(..), new EncryptedItemStorage$Partition(..), p2, p3, p4);
        return;
    }

    public EncryptedItemStorage(File p0, File p1, SecretKey p2, CoroutineDispatcher p3, CoroutineDispatcher p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(Dispatchers.a)) goto L_f;
      L_f:
        new EncryptedItemStorage(p0, p1, p2, Dispatchers.a, DefaultIoScheduler.e);
        return;
    }

    private final byte[] decrypt(byte[] p0, String p1) {
        vp.k(p0, 0, 12);
        vp.k(p0, 12, v2);
        Cipher.getInstance("AES/GCM/NoPadding");
        new GCMParameterSpec(128, vp.k(..));
        Cipher.getInstance(..).init(2, key, new GCMParameterSpec(..));
        p1.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        Cipher.getInstance(..).updateAAD(String.getBytes(..));
        Cipher.getInstance(..).doFinal(vp.k(..));
        Cipher.doFinal(..).getClass();
        return Cipher.doFinal(..);
    }

    private final byte[] encrypt(byte[] p0, String p1) {
        Cipher.getInstance("AES/GCM/NoPadding");
        Cipher.getInstance(..).init(1, key);
        p1.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        Cipher.getInstance(..).updateAAD(String.getBytes(..));
        Cipher.getInstance(..).doFinal(p0);
        Cipher.getInstance(..).getIV();
        Cipher.getIV(..).getClass();
        Cipher.doFinal(..).getClass();
        vp.p(Cipher.getIV(..), Cipher.doFinal(..));
        return vp.p(..);
    }

    private final void saveContents(File p0, Map p1) {
        new JSONObject();
        p1.entrySet();
        Map.entrySet(..).iterator();
      L_d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_29;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new JSONObject(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_29:
        p0.getParentFile();
        if (if-eqz(File.getParentFile(..))) goto L_32;
        File.getParentFile(..).mkdirs();
      L_32:
        new AtomicFile(p0);
        new AtomicFile(..).startWrite();
        new JSONObject(..).toString();
        JSONObject.toString(..).getClass();
        JSONObject.toString(..).getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        AtomicFile.startWrite(..).write(String.getBytes(..));
        new AtomicFile(..).finishWrite(AtomicFile.startWrite(..));
        return;
        new AtomicFile(..).failWrite(AtomicFile.startWrite(..));
        p0.getName();
        new StringBuilder("Failed to write secure store to ");
        new StringBuilder(..).append(File.getName(..));
        new StringBuilder(..).toString();
        new SecureStorageException(StringBuilder.toString(..), String.getBytes(..));
        throw new SecureStorageException(..);
    }

    public List allItemIdentifiers() {
        backup.getContents();
        Map.keySet();
        noBackup.getContents();
        Map.keySet();
        oj5.h(Map.keySet(..), Map.keySet(..));
        CollectionsKt.n0(oj5.h(..));
        return CollectionsKt.n0(..);
        throw CollectionsKt.n0(..);
    }

    public boolean containsItem(String p0) {
        p0.getClass();
        backup.getContents();
        Map.containsKey(p0);
        if (if-nez(Map.containsKey(..))) goto L_21;
        noBackup.getContents();
        Map.containsKey(p0);
        if (if-eqz(Map.containsKey(..))) goto L_1d;
      L_1d:
      L_21:
      L_22:
        return 1;
      L_24:
        throw 1;
    }

    public void deleteItem(String p0) {
        p0.getClass();
        backup.getContents();
        Map.containsKey(p0);
        noBackup.getContents();
        Map.containsKey(p0);
        if (if-eqz(Map.containsKey(..))) goto L_3b;
        backup.getFile();
        backup.getContents();
        Object.getClass();
        new LinkedHashMap(EncryptedItemStorage$Partition.getContents(..));
        new LinkedHashMap(..).remove(p0);
        c.i(new LinkedHashMap(..));
        EncryptedItemStorage.saveContents(EncryptedItemStorage$Partition.getFile(..), c.i(..));
      L_3b:
        if (if-eqz(Map.containsKey(..))) goto L_5b;
        noBackup.getFile();
        noBackup.getContents();
        Object.getClass();
        new LinkedHashMap(EncryptedItemStorage$Partition.getContents(..));
        new LinkedHashMap(..).remove(p0);
        c.i(new LinkedHashMap(..));
        EncryptedItemStorage.saveContents(EncryptedItemStorage$Partition.getFile(..), c.i(..));
      L_5b:
        if (if-eqz(Map.containsKey(..))) goto L_66;
        backup.getContents();
        Map.remove(p0);
      L_66:
        if (if-eqz(Map.containsKey(..))) goto L_71;
        noBackup.getContents();
        Map.remove(p0);
      L_71:
        return;
      L_73:
        throw p0;
    }

    public byte[] readItem(String p0) {
        p0.getClass();
        backup.getContents();
        Map.get(p0);
        if (if-nez(Map.get(..))) goto L_21;
        noBackup.getContents();
        Map.get(p0);
      L_21:
        if (if-nez(Map.get(..))) goto L_26;
        return 0;
      L_26:
        Base64.decode(Map.get(..), 2);
        Base64.decode(..).getClass();
        0.decrypt(Base64.decode(..), p0);
        return EncryptedItemStorage.decrypt(..);
        xp5.i(39, "Failed to read item '", p0);
        new SecureStorageException(xp5.i(..), EncryptedItemStorage.decrypt(..));
        throw new SecureStorageException(..);
      L_42:
        throw xp5.i(..);
    }

    public void saveItem(String p0, byte[] p1, SecureItemAttributes p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        EncryptedItemStorage.encrypt(p1, p0);
        Base64.encodeToString(EncryptedItemStorage.encrypt(..), 2);
        p2.getIncludedInBackup();
        if (if-eqz(SecureItemAttributes.getIncludedInBackup(..))) goto L_1b;
      L_1b:
      L_1d:
        p2.getIncludedInBackup();
        if (if-eqz(SecureItemAttributes.getIncludedInBackup(..))) goto L_26;
      L_26:
      L_28:
        backup.getContents();
        Map.containsKey(p0);
        if (if-eqz(Map.containsKey(..))) goto L_50;
        backup.getFile();
        backup.getContents();
        Object.getClass();
        new LinkedHashMap(EncryptedItemStorage$Partition.getContents(..));
        new LinkedHashMap(..).remove(p0);
        c.i(new LinkedHashMap(..));
        EncryptedItemStorage.saveContents(EncryptedItemStorage$Partition.getFile(..), c.i(..));
      L_50:
        noBackup.getFile();
        noBackup.getContents();
        new Pair(p0, Base64.encodeToString(..));
        c.k(new Pair(..), EncryptedItemStorage$Partition.getContents(..));
        EncryptedItemStorage.saveContents(EncryptedItemStorage$Partition.getFile(..), c.k(..));
        if (if-eqz(Map.containsKey(..))) goto L_6d;
        backup.getContents();
        Map.remove(p0);
      L_6d:
        noBackup.getContents();
        Base64.encodeToString(..).getClass();
        Map.put(p0, Base64.encodeToString(..));
        return;
      L_79:
        throw p0;
        xp5.i(39, "Failed to save item '", p0);
        new SecureStorageException(xp5.i(..), this);
        throw new SecureStorageException(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.security.SecureItemAttributes
// ============================================================
package com.revenuecat.purchases.common.security;

public final class SecureItemAttributes {
    private final boolean includedInBackup;

    public SecureItemAttributes() {
        new SecureItemAttributes(0, 1, 0);
        return;
    }

    public SecureItemAttributes(boolean p0) {
        new Object();
        includedInBackup = p0;
        return;
    }

    public SecureItemAttributes(boolean p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new SecureItemAttributes(1);
        return;
    }

    public static SecureItemAttributes copy$default(SecureItemAttributes p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(includedInBackup);
        return SecureItemAttributes.copy(..);
    }

    public final boolean component1() {
        return includedInBackup;
    }

    public final SecureItemAttributes copy(boolean p0) {
        new SecureItemAttributes(p0);
        return new SecureItemAttributes(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(includedInBackup, includedInBackup)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public final boolean getIncludedInBackup() {
        return includedInBackup;
    }

    public int hashCode() {
        Boolean.hashCode(includedInBackup);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("SecureItemAttributes(includedInBackup=");
        sx2.s(new StringBuilder(..), includedInBackup, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.security.SecureItemStorage
// ============================================================
package com.revenuecat.purchases.common.security;

public abstract class SecureItemStorage {
    public static boolean access$containsItem$jd(SecureItemStorage p0, String p1) {
        p0.containsItem(p1);
        return SecureItemStorage.containsItem(..);
    }

    public static void access$modifyItem$jd(SecureItemStorage p0, String p1, byte[] p2, SecureItemAttributes p3) {
        p0.modifyItem(p1, p2, p3);
        return;
    }

    public static void modifyItem$default(SecureItemStorage p0, String p1, byte[] p2, SecureItemAttributes p3, int p4, Object p5) {
        if (if-nez(p5)) goto L_12;
        if (if-eqz(p4)) goto L_e;
        new SecureItemAttributes(0, 1, 0);
      L_e:
        p0.modifyItem(p1, p2, new SecureItemAttributes(..));
        return;
      L_12:
        ts3.m("Super calls with default arguments not supported in this target, function: modifyItem");
        return;
    }

    public static void saveItem$default(SecureItemStorage p0, String p1, byte[] p2, SecureItemAttributes p3, int p4, Object p5) {
        if (if-nez(p5)) goto L_12;
        if (if-eqz(p4)) goto L_e;
        new SecureItemAttributes(0, 1, 0);
      L_e:
        p0.saveItem(p1, p2, new SecureItemAttributes(..));
        return;
      L_12:
        ts3.m("Super calls with default arguments not supported in this target, function: saveItem");
        return;
    }

    public abstract List allItemIdentifiers() {
        // native or abstract
    }

    public boolean containsItem(String p0) {
        p0.getClass();
        SecureItemStorage.allItemIdentifiers();
        List.contains(p0);
        return List.contains(..);
    }

    public abstract void deleteItem(String p0) {
        // native or abstract
    }

    public void modifyItem(String p0, byte[] p1, SecureItemAttributes p2) {
        p0.getClass();
        p2.getClass();
        if (if-eqz(p1)) goto L_c;
        SecureItemStorage.saveItem(p0, p1, p2);
        return;
      L_c:
        SecureItemStorage.deleteItem(p0);
        return;
    }

    public abstract byte[] readItem(String p0) {
        // native or abstract
    }

    public abstract void saveItem(String p0, byte[] p1, SecureItemAttributes p2) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.security.SecureStorageException
// ============================================================
package com.revenuecat.purchases.common.security;

public final class SecureStorageException extends Exception {
    public SecureStorageException(String p0, Throwable p1) {
        p0.getClass();
        new Exception(p0, p1);
        return;
    }

    public SecureStorageException(String p0, Throwable p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new SecureStorageException(p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.security.EncryptedItemStorage$Companion
// ============================================================
package com.revenuecat.purchases.common.security;

public final class EncryptedItemStorage$Companion {
    private EncryptedItemStorage$Companion() {
        new Object();
        return;
    }

    public EncryptedItemStorage$Companion(DefaultConstructorMarker p0) {
        new EncryptedItemStorage$Companion();
        return;
    }

    public static Object create$default(EncryptedItemStorage$Companion p0, Context p1, char[] p2, String p3, CoroutineDispatcher p4, CoroutineDispatcher p5, nv0 p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz("revenuecat")) goto L_d;
      L_d:
        if (if-eqz("revenuecat")) goto L_16;
      L_16:
        p0.create(p1, p2, "revenuecat", Dispatchers.a, DefaultIoScheduler.e, p6);
        return EncryptedItemStorage$Companion.create(..);
    }

    public final Object create(Context p0, char[] p1, String p2, CoroutineDispatcher p3, CoroutineDispatcher p4, nv0 p5) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new EncryptedItemStorage$Companion$create$1(this, p5);
      L_18:
        if (if-eqz(label)) goto L_52;
        if (if-eq(label, 1)) goto L_40;
        if (if-ne(label, 2)) goto L_3a;
        b.b(result);
      L_3a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_40:
        b.b("call to 'resume' before 'invoke' with coroutine");
      L_52:
        b.b("call to 'resume' before 'invoke' with coroutine");
        new EncryptedItemStorage$Companion$create$key$1(L$0, L$1, 0);
        L$0 = L$0;
        L$1 = L$1;
        L$2 = L$2;
        label = L$0;
        BuildersKt.g(L$1, new EncryptedItemStorage$Companion$create$key$1(..), new EncryptedItemStorage$Companion$create$1(..));
        if (if-ne(BuildersKt.g(..), CoroutineSingletons.d)) goto L_69;
      L_69:
        L$0.getFilesDir();
        new File(Context.getFilesDir(..), "rc_secure_backup.json");
        L$0.getNoBackupFilesDir();
        new File(Context.getNoBackupFilesDir(..), "rc_secure_no_backup.json");
        new EncryptedItemStorage$Companion$create$2(new File(..), new File(..), 0);
        L$0 = L$1;
        L$1 = L$2;
        L$2 = BuildersKt.g(..);
        label = L$2;
        BuildersKt.g(L$2, new EncryptedItemStorage$Companion$create$2(..), new EncryptedItemStorage$Companion$create$1(..));
        if (if-ne(BuildersKt.g(..), CoroutineSingletons.d)) goto L_95;
      L_94:
        return CoroutineSingletons.d;
      L_95:
      L_99:
        new EncryptedItemStorage(d, e, BuildersKt.g(..), L$1, L$2, 0);
        return new EncryptedItemStorage(..);
    }

    public final Map loadStore$purchases_defaultsRelease(File p0) {
        p0.getClass();
        p0.exists();
        if (if-nez(File.exists(..))) goto L_f;
        new LinkedHashMap();
        return new LinkedHashMap(..);
      L_f:
        new AtomicFile(p0);
        new AtomicFile(..).readFully();
        AtomicFile.readFully(..).getClass();
        new String(AtomicFile.readFully(..), Charsets.UTF_8);
        new JSONObject(new String(..));
        JSONObjectExtensionsKt.toMap$default(new JSONObject(..), 0, 1, 0);
        c.r(JSONObjectExtensionsKt.toMap$default(..));
        return c.r(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6e;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Failed to load secure store from ");
        p0.getName();
        new StringBuilder(..).append(File.getName(..));
        new StringBuilder(..).append(", starting empty: ");
        new StringBuilder(..).append(c.r(..));
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_6e:
        new LinkedHashMap();
        return new LinkedHashMap(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.security.EncryptedItemStorage$Companion$create$1
// ============================================================
package com.revenuecat.purchases.common.security;

final class EncryptedItemStorage$Companion$create$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final EncryptedItemStorage$Companion this$0;

    public EncryptedItemStorage$Companion$create$1(EncryptedItemStorage$Companion p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.create(0, 0, 0, 0, 0, this);
        return EncryptedItemStorage$Companion.create(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.security.EncryptedItemStorage$Companion$create$2
// ============================================================
package com.revenuecat.purchases.common.security;

final class EncryptedItemStorage$Companion$create$2 extends SuspendLambda {
    final File $backupFile;
    final File $noBackupFile;
    int label;

    public EncryptedItemStorage$Companion$create$2(File p0, File p1, nv0 p2) {
        $backupFile = p0;
        $noBackupFile = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new EncryptedItemStorage$Companion$create$2($backupFile, $noBackupFile, p1);
        return new EncryptedItemStorage$Companion$create$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        EncryptedItemStorage$Companion$create$2.invoke(p0, p1);
        return EncryptedItemStorage$Companion$create$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        EncryptedItemStorage$Companion$create$2.create(p0, p1);
        EncryptedItemStorage$Companion$create$2.invokeSuspend(Unit.a);
        return EncryptedItemStorage$Companion$create$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_27;
        b.b(p0);
        EncryptedItemStorage.Companion.loadStore$purchases_defaultsRelease($backupFile);
        new EncryptedItemStorage$Partition($backupFile, EncryptedItemStorage$Companion.loadStore$purchases_defaultsRelease(..));
        EncryptedItemStorage.Companion.loadStore$purchases_defaultsRelease($noBackupFile);
        new EncryptedItemStorage$Partition($noBackupFile, EncryptedItemStorage$Companion.loadStore$purchases_defaultsRelease(..));
        new Pair(new EncryptedItemStorage$Partition(..), new EncryptedItemStorage$Partition(..));
        return new Pair(..);
      L_27:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.security.EncryptedItemStorage$Companion$create$key$1
// ============================================================
package com.revenuecat.purchases.common.security;

final class EncryptedItemStorage$Companion$create$key$1 extends SuspendLambda {
    final char[] $password;
    final String $salt;
    int label;

    public EncryptedItemStorage$Companion$create$key$1(String p0, char[] p1, nv0 p2) {
        $salt = p0;
        $password = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new EncryptedItemStorage$Companion$create$key$1($salt, $password, p1);
        return new EncryptedItemStorage$Companion$create$key$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        EncryptedItemStorage$Companion$create$key$1.invoke(p0, p1);
        return EncryptedItemStorage$Companion$create$key$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        EncryptedItemStorage$Companion$create$key$1.create(p0, p1);
        EncryptedItemStorage$Companion$create$key$1.invokeSuspend(Unit.a);
        return EncryptedItemStorage$Companion$create$key$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_36;
        b.b(p0);
        $salt.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        new PBEKeySpec($password, String.getBytes(..), 100000, 256);
        SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        SecretKeyFactory.getInstance(..).generateSecret(new PBEKeySpec(..));
        SecretKeyFactory.generateSecret(..).getEncoded();
        new SecretKeySpec(Key.getEncoded(..), "AES");
        return new SecretKeySpec(..);
      L_36:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.security.EncryptedItemStorage$Partition
// ============================================================
package com.revenuecat.purchases.common.security;

final class EncryptedItemStorage$Partition {
    private final Map contents;
    private final File file;

    public EncryptedItemStorage$Partition(File p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        file = p0;
        contents = p1;
        return;
    }

    public static EncryptedItemStorage$Partition copy$default(EncryptedItemStorage$Partition p0, File p1, Map p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(file, contents);
        return EncryptedItemStorage$Partition.copy(..);
    }

    public final File component1() {
        return file;
    }

    public final Map component2() {
        return contents;
    }

    public final EncryptedItemStorage$Partition copy(File p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new EncryptedItemStorage$Partition(p0, p1);
        return new EncryptedItemStorage$Partition(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(file, file);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(contents, contents);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Map getContents() {
        return contents;
    }

    public final File getFile() {
        return file;
    }

    public int hashCode() {
        file.hashCode();
        contents.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Partition(file=");
        new StringBuilder(..).append(file);
        new StringBuilder(..).append(", contents=");
        xp5.o(new StringBuilder(..), contents, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.security.SecureItemStorage$DefaultImpls
// ============================================================
package com.revenuecat.purchases.common.security;

public final class SecureItemStorage$DefaultImpls {
    public static boolean containsItem(SecureItemStorage p0, String p1) {
        p1.getClass();
        SecureItemStorage.access$containsItem$jd(p0, p1);
        return SecureItemStorage.access$containsItem$jd(..);
    }

    public static void modifyItem(SecureItemStorage p0, String p1, byte[] p2, SecureItemAttributes p3) {
        p1.getClass();
        p3.getClass();
        SecureItemStorage.access$modifyItem$jd(p0, p1, p2, p3);
        return;
    }

    public static void modifyItem$default(SecureItemStorage p0, String p1, byte[] p2, SecureItemAttributes p3, int p4, Object p5) {
        SecureItemStorage.modifyItem$default(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static void saveItem$default(SecureItemStorage p0, String p1, byte[] p2, SecureItemAttributes p3, int p4, Object p5) {
        SecureItemStorage.saveItem$default(p0, p1, p2, p3, p4, p5);
        return;
    }

}

