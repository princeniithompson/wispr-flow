// Package bundle: com.revenuecat.purchases.blockstore (13 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.BlockstoreHelper
// ============================================================
package com.revenuecat.purchases.blockstore;

public final class BlockstoreHelper {
    public static final int BLOCKSTORE_MAX_ENTRIES = 16;
    public static final String BLOCKSTORE_USER_ID_KEY = "com.revenuecat.purchases.app_user_id";
    private static final BlockstoreHelper$Companion Companion;
    private final p30 blockstoreClient;
    private final IdentityManager identityManager;
    private final CoroutineScope ioScope;
    private final CoroutineScope mainScope;

    static <clinit>() {
        new BlockstoreHelper$Companion(0);
        Companion = new BlockstoreHelper$Companion(..);
        return;
    }

    public BlockstoreHelper(Context p0, IdentityManager p1, p30 p2, CoroutineScope p3, CoroutineScope p4) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        new Object();
        identityManager = p1;
        blockstoreClient = p2;
        ioScope = p3;
        mainScope = p4;
        return;
    }

    public BlockstoreHelper(Context p0, IdentityManager p1, p30 p2, CoroutineScope p3, CoroutineScope p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_a;
        BlockstoreHelper.Companion.initializeBlockstoreClient(p0);
      L_a:
        if (if-eqz(BlockstoreHelper$Companion.initializeBlockstoreClient(..))) goto L_26;
        SupervisorKt.b();
        DefaultIoScheduler.e.J0(1);
        e.c(SupervisorKt.b(..), DefaultIoScheduler.J0(..));
        CoroutineScopeKt.a(e.c(..));
      L_26:
        if (if-eqz(e.c(..))) goto L_3d;
        SupervisorKt.b();
        e.c(SupervisorKt.b(..), MainDispatcherLoader.a);
        CoroutineScopeKt.a(e.c(..));
      L_3d:
        new BlockstoreHelper(p0, p1, BlockstoreHelper$Companion.initializeBlockstoreClient(..), CoroutineScopeKt.a(..), CoroutineScopeKt.a(..));
        return;
    }

    public static final void access$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion(BlockstoreHelper p0, Function0 p1) {
        BlockstoreHelper.aliasCurrentAndStoredUserIdsIfNeeded$callCompletion(p0, p1);
        return;
    }

    public static final Object access$getBlockstoreData(BlockstoreHelper p0, nv0 p1) {
        p0.getBlockstoreData(p1);
        return BlockstoreHelper.getBlockstoreData(..);
    }

    public static final IdentityManager access$getIdentityManager$p(BlockstoreHelper p0) {
        return identityManager;
    }

    public static final Object access$storeUserIdIfNeeded(BlockstoreHelper p0, Map p1, String p2, nv0 p3) {
        p0.storeUserIdIfNeeded(p1, p2, p3);
        return BlockstoreHelper.storeUserIdIfNeeded(..);
    }

    private static final void aliasCurrentAndStoredUserIdsIfNeeded$callCompletion(BlockstoreHelper p0, Function0 p1) {
        new BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1(p1, 0);
        BuildersKt.d(mainScope, 0, 0, new BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1(..), 3);
        return;
    }

    private final Object getBlockstoreData(nv0 p0) {
        if (if-nez(blockstoreClient)) goto L_9;
        c.c();
        return c.c(..);
      L_9:
        new ArrayList();
        new q65(new ArrayList(..), 1);
        ms2.b(p0);
        new CancellableContinuationImpl(1, ms2.b(..));
        new CancellableContinuationImpl(..).s();
        new Object();
        d = Object.<init>(..);
        new Object();
        d = new q65(..);
        VarHandle.storeStoreFence();
        c = new Object(..);
        a = 0;
        b = 1668;
        new Object(..).a();
        c.c(..).c(0, an2.a(..));
        new BlockstoreHelper$getBlockstoreData$2$1(new CancellableContinuationImpl(..));
        new BlockstoreHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0(new BlockstoreHelper$getBlockstoreData$2$1(..));
        l07.c(..).addOnSuccessListener(new BlockstoreHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0(..));
        new BlockstoreHelper$getBlockstoreData$2$2(new CancellableContinuationImpl(..));
        Task.addOnSuccessListener(..).addOnFailureListener(new BlockstoreHelper$getBlockstoreData$2$2(..));
        new CancellableContinuationImpl(..).r();
        return CancellableContinuationImpl.r(..);
    }

    private final Object storeUserIdIfNeeded(Map p0, String p1, nv0 p2) {
        if (if-nez(blockstoreClient)) goto L_7;
        return Unit.a;
      L_7:
        p0.get("com.revenuecat.purchases.app_user_id");
        if (if-eqz(Map.get(..))) goto L_30;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_2d;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Block store: Not storing user id since there is one already present.");
      L_2d:
        return Unit.a;
      L_30:
        Map.size();
        if (if-lt(Map.size(..), 16)) goto L_57;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_54;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Block store: Not storing user id since block store is already full.");
      L_54:
        return Unit.a;
      L_57:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_88;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Block store: Storing UserID: ");
        new StringBuilder(..).append(new StringBuilder(..));
        new StringBuilder(..).append(" in Block store.");
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_88:
        new StringBuilder(..).getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        vb4.s("com.revenuecat.purchases.app_user_id", "key cannot be null or empty");
        new iv5(String.getBytes(..), 1, "com.revenuecat.purchases.app_user_id");
        ms2.b("Block store: Not storing user id since block store is already full.");
        new CancellableContinuationImpl(1, ms2.b(..));
        new CancellableContinuationImpl(..).s();
        new Object();
        d = Object.<init>(..);
        new nz6(9);
        e = new iv5(..);
        VarHandle.storeStoreFence();
        c = new nz6(..);
        b = 1645;
        a = 0;
        new Object(..).a();
        Unit.a.c(1, an2.a(..));
        new BlockstoreHelper$storeUserIdIfNeeded$6$1(new CancellableContinuationImpl(..), new StringBuilder(..));
        new BlockstoreHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0(new BlockstoreHelper$storeUserIdIfNeeded$6$1(..));
        l07.c(..).addOnSuccessListener(new BlockstoreHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0(..));
        new BlockstoreHelper$storeUserIdIfNeeded$6$2(new CancellableContinuationImpl(..));
        Task.addOnSuccessListener(..).addOnFailureListener(new BlockstoreHelper$storeUserIdIfNeeded$6$2(..));
        new CancellableContinuationImpl(..).r();
        if (if-ne(CancellableContinuationImpl.r(..), CoroutineSingletons.d)) goto L_f5;
        return CancellableContinuationImpl.r(..);
      L_f5:
        return Unit.a;
    }

    public final void aliasCurrentAndStoredUserIdsIfNeeded(Function0 p0) {
        p0.getClass();
        identityManager.getCurrentAppUserID();
        IdentityManager.Companion.isUserIDAnonymous(IdentityManager.getCurrentAppUserID(..));
        if (if-nez(IdentityManager$Companion.isUserIDAnonymous(..))) goto L_15;
        BlockstoreHelper.aliasCurrentAndStoredUserIdsIfNeeded$callCompletion(this, p0);
        return;
      L_15:
        new BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1(this, IdentityManager.getCurrentAppUserID(..), p0, 0);
        BuildersKt.d(ioScope, 0, 0, new BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1(..), 3);
        return;
    }

    public final void clearUserIdBackupIfNeeded(Function0 p0) {
        p0.getClass();
        if (if-nez(blockstoreClient)) goto L_b;
        p0.invoke();
        return;
      L_b:
        new ArrayList();
        a.c("com.revenuecat.purchases.app_user_id");
        vb4.v(a.c(..), "Keys cannot be set to null");
        new s71(a.c(..), 0);
        new BlockstoreHelper$clearUserIdBackupIfNeeded$1(blockstoreClient, new s71(..), p0, 0);
        BuildersKt.d(ioScope, 0, 0, new BlockstoreHelper$clearUserIdBackupIfNeeded$1(..), 3);
        return;
    }

    public final void storeUserIdIfNeeded(CustomerInfo p0) {
        p0.getClass();
        if (if-nez(blockstoreClient)) goto L_8;
      L_8:
        identityManager.getCurrentAppUserID();
        IdentityManager.Companion.isUserIDAnonymous(IdentityManager.getCurrentAppUserID(..));
        if (if-eqz(IdentityManager$Companion.isUserIDAnonymous(..))) goto L_2d;
        p0.getAllPurchasedProductIds();
        Set.isEmpty();
        if (if-eqz(Set.isEmpty(..))) goto L_21;
      L_21:
        new BlockstoreHelper$storeUserIdIfNeeded$1(this, IdentityManager.getCurrentAppUserID(..), 0);
        BuildersKt.d(ioScope, 0, 0, new BlockstoreHelper$storeUserIdIfNeeded$1(..), 3);
      L_2d:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.AppClass_002 (orig: a)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.blockstore.AppClass_002
package com.revenuecat.purchases.blockstore;

public final class AppClass_002 /* orig: a */ {
    public r52 d;

    public void onFailure(Exception p0) {
        BlockstoreHelper$clearUserIdBackupIfNeeded$1.f(d, p0);
        return;
    }

    public void onSuccess(Object p0) {
        BlockstoreHelper$clearUserIdBackupIfNeeded$1.g(p0, d);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.BlockstoreHelper$Companion
// ============================================================
package com.revenuecat.purchases.blockstore;

final class BlockstoreHelper$Companion {
    private BlockstoreHelper$Companion() {
        new Object();
        return;
    }

    public BlockstoreHelper$Companion(DefaultConstructorMarker p0) {
        new BlockstoreHelper$Companion();
        return;
    }

    public final p30 initializeBlockstoreClient(Context p0) {
        p0.getClass();
        new l07(p0, l07.k, jj.a, r82.b);
        return new l07(..);
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Cannot find Blockstore at runtime. Disabling automatic backups.", new l07(..));
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1
// ============================================================
package com.revenuecat.purchases.blockstore;

final class BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1 extends SuspendLambda {
    final Function0 $callback;
    final String $currentUserId;
    int label;
    final BlockstoreHelper this$0;

    public BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1(BlockstoreHelper p0, String p1, Function0 p2, nv0 p3) {
        this$0 = p0;
        $currentUserId = p1;
        $callback = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1(this$0, $currentUserId, $callback, p1);
        return new BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1.invoke(p0, p1);
        return BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1.create(p0, p1);
        BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1.invokeSuspend(Unit.a);
        return BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_28;
        if (if-eq(label, 1)) goto L_21;
        if (if-ne(label, 2)) goto L_1b;
        b.b(p0);
      L_1b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_21:
        b.b(p0);
      L_28:
        b.b(p0);
        label = 1;
        BlockstoreHelper.access$getBlockstoreData(this$0, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(BlockstoreHelper.access$getBlockstoreData(..), CoroutineSingletons.d)) goto L_36;
      L_36:
        Map.get("com.revenuecat.purchases.app_user_id");
        if (if-eqz(Map.get(..))) goto L_4d;
        if (if-eqz(d)) goto L_4d;
        new String(d, Charsets.UTF_8);
      L_4d:
        if (if-eqz(new String(..))) goto L_dc;
        new String(..).equals($currentUserId);
        if (if-eqz(Object.equals(..))) goto L_59;
      L_59:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_8f;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder("Aliasing Blockstore user ID: ");
        new StringBuilder(..).append(new String(..));
        new StringBuilder(..).append(" with current UserID");
        new StringBuilder(..).toString();
        LogHandler.d(StringBuilder.toString(..), StringBuilder.toString(..));
      L_8f:
        BlockstoreHelper.access$getIdentityManager$p(this$0);
        label = 2;
        IdentityManager.aliasCurrentUserIdTo(new String(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(IdentityManager.aliasCurrentUserIdTo(..), CoroutineSingletons.d)) goto L_9e;
      L_9d:
        return CoroutineSingletons.d;
      L_9e:
        BlockstoreHelper.access$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion(this$0, $callback);
        return Unit.a;
      L_a8:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to alias Block store user ID: ");
        this$0.getMessage();
        new StringBuilder(..).append(PurchasesException.getMessage(..));
        new StringBuilder(..).append(". Underlying error: ");
        this$0.getUnderlyingErrorMessage();
        new StringBuilder(..).append(PurchasesException.getUnderlyingErrorMessage(..));
        new StringBuilder(..).append(". Any purchases on previous anonymous user will not be recovered.");
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), this$0);
        BlockstoreHelper.access$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion(this$0, $callback);
        return Unit.a;
      L_dc:
        BlockstoreHelper.access$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion(this$0, $callback);
        return Unit.a;
      L_e6:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to retrieve Block store data. Will not recover userId. Error: ");
        this$0.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), this$0);
        BlockstoreHelper.access$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion(this$0, $callback);
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1
// ============================================================
package com.revenuecat.purchases.blockstore;

final class BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1 extends SuspendLambda {
    final Function0 $callback;
    int label;

    public BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1(Function0 p0, nv0 p1) {
        $callback = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1($callback, p1);
        return new BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1.invoke(p0, p1);
        return BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1.create(p0, p1);
        BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1.invokeSuspend(Unit.a);
        return BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_11;
        b.b(p0);
        $callback.invoke();
        return Unit.a;
      L_11:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.BlockstoreHelper$clearUserIdBackupIfNeeded$1
// ============================================================
package com.revenuecat.purchases.blockstore;

final class BlockstoreHelper$clearUserIdBackupIfNeeded$1 extends SuspendLambda {
    final p30 $blockstoreClient;
    final Function0 $callback;
    final s71 $request;
    int label;

    public BlockstoreHelper$clearUserIdBackupIfNeeded$1(p30 p0, s71 p1, Function0 p2, nv0 p3) {
        $blockstoreClient = p0;
        $request = p1;
        $callback = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public static void f(Function0 p0, Exception p1) {
        BlockstoreHelper$clearUserIdBackupIfNeeded$1.invokeSuspend$lambda$2(p0, p1);
        return;
    }

    public static void g(Object p0, Function1 p1) {
        BlockstoreHelper$clearUserIdBackupIfNeeded$1.invokeSuspend$lambda$0(p1, p0);
        return;
    }

    private static final void invokeSuspend$lambda$0(Function1 p0, Object p1) {
        p0.invoke(p1);
        return;
    }

    private static final void invokeSuspend$lambda$2(Function0 p0, Exception p1) {
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Tried to clear Block store cached UserID but failed: ");
        p1.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), p1);
        p0.invoke();
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new BlockstoreHelper$clearUserIdBackupIfNeeded$1($blockstoreClient, $request, $callback, p1);
        return new BlockstoreHelper$clearUserIdBackupIfNeeded$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        BlockstoreHelper$clearUserIdBackupIfNeeded$1.invoke(p0, p1);
        return BlockstoreHelper$clearUserIdBackupIfNeeded$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        BlockstoreHelper$clearUserIdBackupIfNeeded$1.create(p0, p1);
        BlockstoreHelper$clearUserIdBackupIfNeeded$1.invokeSuspend(Unit.a);
        return BlockstoreHelper$clearUserIdBackupIfNeeded$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_69;
        b.b(p0);
        $blockstoreClient.getClass();
        vb4.v($request, "DeleteBytesRequest cannot be null");
        new Object();
        d = Object.<init>(..);
        new bn6(10);
        e = $request;
        VarHandle.storeStoreFence();
        c = new bn6(..);
        a = 0;
        b = 1669;
        new Object(..).a();
        $blockstoreClient.c(1, an2.a(..));
        new BlockstoreHelper$clearUserIdBackupIfNeeded$1$1($callback);
        new Object();
        d = new BlockstoreHelper$clearUserIdBackupIfNeeded$1$1(..);
        VarHandle.storeStoreFence();
        l07.c(..).addOnSuccessListener(new Object(..));
        new Object();
        d = $callback;
        VarHandle.storeStoreFence();
        Task.addOnSuccessListener(..).addOnFailureListener(new Object(..));
        return Unit.a;
      L_69:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.BlockstoreHelper$clearUserIdBackupIfNeeded$1$1
// ============================================================
package com.revenuecat.purchases.blockstore;

final class BlockstoreHelper$clearUserIdBackupIfNeeded$1$1 extends Lambda {
    final Function0 $callback;

    public BlockstoreHelper$clearUserIdBackupIfNeeded$1$1(Function0 p0) {
        $callback = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BlockstoreHelper$clearUserIdBackupIfNeeded$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Boolean p0) {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Block store cached UserID cleared if any");
      L_1e:
        $callback.invoke();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.BlockstoreHelper$getBlockstoreData$2$1
// ============================================================
package com.revenuecat.purchases.blockstore;

final class BlockstoreHelper$getBlockstoreData$2$1 extends Lambda {
    final CancellableContinuation $cont;

    public BlockstoreHelper$getBlockstoreData$2$1(CancellableContinuation p0) {
        $cont = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BlockstoreHelper$getBlockstoreData$2$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(s65 p0) {
        Collections.unmodifiableMap(i);
        CancellableContinuationExtensionsKt.safeResume($cont, Collections.unmodifiableMap(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.BlockstoreHelper$getBlockstoreData$2$2
// ============================================================
package com.revenuecat.purchases.blockstore;

final class BlockstoreHelper$getBlockstoreData$2$2 {
    final CancellableContinuation $cont;

    public BlockstoreHelper$getBlockstoreData$2$2(CancellableContinuation p0) {
        $cont = p0;
        new Object();
        return;
    }

    public final void onFailure(Exception p0) {
        p0.getClass();
        CancellableContinuationExtensionsKt.safeResumeWithException($cont, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.BlockstoreHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0
// ============================================================
package com.revenuecat.purchases.blockstore;

final class BlockstoreHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0 {
    private final Function1 function;

    public BlockstoreHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0(Function1 p0) {
        p0.getClass();
        new Object();
        function = p0;
        return;
    }

    public final void onSuccess(Object p0) {
        function.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.BlockstoreHelper$storeUserIdIfNeeded$1
// ============================================================
package com.revenuecat.purchases.blockstore;

final class BlockstoreHelper$storeUserIdIfNeeded$1 extends SuspendLambda {
    final String $currentUserId;
    int label;
    final BlockstoreHelper this$0;

    public BlockstoreHelper$storeUserIdIfNeeded$1(BlockstoreHelper p0, String p1, nv0 p2) {
        this$0 = p0;
        $currentUserId = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new BlockstoreHelper$storeUserIdIfNeeded$1(this$0, $currentUserId, p1);
        return new BlockstoreHelper$storeUserIdIfNeeded$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        BlockstoreHelper$storeUserIdIfNeeded$1.invoke(p0, p1);
        return BlockstoreHelper$storeUserIdIfNeeded$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        BlockstoreHelper$storeUserIdIfNeeded$1.create(p0, p1);
        BlockstoreHelper$storeUserIdIfNeeded$1.invokeSuspend(Unit.a);
        return BlockstoreHelper$storeUserIdIfNeeded$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_21;
        if (if-eq(label, 1)) goto L_1b;
        if (if-ne(label, 2)) goto L_14;
        b.b(p0);
      L_14:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_1b:
        b.b(p0);
      L_21:
        b.b(p0);
        label = 1;
        BlockstoreHelper.access$getBlockstoreData(this$0, 0);
        if (if-ne(BlockstoreHelper.access$getBlockstoreData(..), CoroutineSingletons.d)) goto L_2f;
      L_2f:
        label = 2;
        BlockstoreHelper.access$storeUserIdIfNeeded(this$0, BlockstoreHelper.access$getBlockstoreData(..), $currentUserId, 0);
        if (if-ne(BlockstoreHelper.access$storeUserIdIfNeeded(..), CoroutineSingletons.d)) goto L_57;
      L_3d:
        return CoroutineSingletons.d;
      L_3e:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to store user Id in Block store: ");
        Throwable.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), BlockstoreHelper.access$storeUserIdIfNeeded(..));
      L_57:
        return Unit.a;
      L_5a:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to retrieve Block store data. Will not store userId. Error: ");
        Unit.a.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), Unit.a);
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.BlockstoreHelper$storeUserIdIfNeeded$6$1
// ============================================================
package com.revenuecat.purchases.blockstore;

final class BlockstoreHelper$storeUserIdIfNeeded$6$1 extends Lambda {
    final CancellableContinuation $cont;
    final String $userId;

    public BlockstoreHelper$storeUserIdIfNeeded$6$1(CancellableContinuation p0, String p1) {
        $cont = p0;
        $userId = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BlockstoreHelper$storeUserIdIfNeeded$6$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Integer p0) {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_35;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Block store: User ID: ");
        new StringBuilder(..).append($userId);
        new StringBuilder(..).append(" stored in Block store.");
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_35:
        CancellableContinuationExtensionsKt.safeResume($cont, Unit.a);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.blockstore.BlockstoreHelper$storeUserIdIfNeeded$6$2
// ============================================================
package com.revenuecat.purchases.blockstore;

final class BlockstoreHelper$storeUserIdIfNeeded$6$2 {
    final CancellableContinuation $cont;

    public BlockstoreHelper$storeUserIdIfNeeded$6$2(CancellableContinuation p0) {
        $cont = p0;
        new Object();
        return;
    }

    public final void onFailure(Exception p0) {
        p0.getClass();
        CancellableContinuationExtensionsKt.safeResumeWithException($cont, p0);
        return;
    }

}

