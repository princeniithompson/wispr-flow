// Package bundle: com.wispr.flowapp.di (11 classes)

// ============================================================
// CLASS: com.wispr.flowapp.di.DatabaseModule
// ============================================================
package com.wispr.flowapp.di;

public final class DatabaseModule {
    public static final int $stable;
    public static final DatabaseModule INSTANCE;
    private static final DatabaseModule$transcriptionDbCallback$1 transcriptionDbCallback;

    static <clinit>() {
        new DatabaseModule();
        INSTANCE = new DatabaseModule(..);
        new DatabaseModule$transcriptionDbCallback$1();
        transcriptionDbCallback = new DatabaseModule$transcriptionDbCallback$1(..);
        return;
    }

    private DatabaseModule() {
        new Object();
        return;
    }

    public final DictionaryWordDao provideDictionaryWordDao(TranscriptionDatabase p0) {
        p0.getClass();
        p0.dictionaryWordDao();
        return TranscriptionDatabase.dictionaryWordDao(..);
    }

    public final SnippetsDao provideSnippetsDao(TranscriptionDatabase p0) {
        p0.getClass();
        p0.snippetsDao();
        return TranscriptionDatabase.snippetsDao(..);
    }

    public final StyleDao provideStyleDao(TranscriptionDatabase p0) {
        p0.getClass();
        p0.styleDao();
        return TranscriptionDatabase.styleDao(..);
    }

    public final TranscriptionDatabase provideTranscriptionDatabase(Context p0) {
        p0.getClass();
        ce4.i(p0, TranscriptionDatabase.class, "transcription_database");
        TranscriptionDatabase.Companion.getALL_MIGRATIONS();
        Arrays.copyOf(TranscriptionDatabase$Companion.getALL_MIGRATIONS(..), "transcription_database");
        ce4.i(..).a(Arrays.copyOf(..));
        p = 0;
        q = 1;
        Object.getClass();
        d.add(DatabaseModule.transcriptionDbCallback);
        ce4.i(..).b();
        return g85.b(..);
    }

    public final TranscriptionHistoryDao provideTranscriptionHistoryDao(TranscriptionDatabase p0) {
        p0.getClass();
        p0.transcriptionHistoryDao();
        return TranscriptionDatabase.transcriptionHistoryDao(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.di.DatabaseModule_ProvideDictionaryWordDaoFactory
// ============================================================
package com.wispr.flowapp.di;

public final class DatabaseModule_ProvideDictionaryWordDaoFactory {
    private final xw4 databaseProvider;

    private DatabaseModule_ProvideDictionaryWordDaoFactory(xw4 p0) {
        new Object();
        databaseProvider = p0;
        return;
    }

    public static DatabaseModule_ProvideDictionaryWordDaoFactory create(xw4 p0) {
        new DatabaseModule_ProvideDictionaryWordDaoFactory(p0);
        return new DatabaseModule_ProvideDictionaryWordDaoFactory(..);
    }

    public static DictionaryWordDao provideDictionaryWordDao(TranscriptionDatabase p0) {
        DatabaseModule.INSTANCE.provideDictionaryWordDao(p0);
        yd4.f(DatabaseModule.provideDictionaryWordDao(..));
        return DatabaseModule.provideDictionaryWordDao(..);
    }

    public DictionaryWordDao get() {
        databaseProvider.get();
        DatabaseModule_ProvideDictionaryWordDaoFactory.provideDictionaryWordDao(yw4.get(..));
        return DatabaseModule_ProvideDictionaryWordDaoFactory.provideDictionaryWordDao(..);
    }

    public Object get() {
        DatabaseModule_ProvideDictionaryWordDaoFactory.get();
        return DatabaseModule_ProvideDictionaryWordDaoFactory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.di.DatabaseModule_ProvideSnippetsDaoFactory
// ============================================================
package com.wispr.flowapp.di;

public final class DatabaseModule_ProvideSnippetsDaoFactory {
    private final xw4 databaseProvider;

    private DatabaseModule_ProvideSnippetsDaoFactory(xw4 p0) {
        new Object();
        databaseProvider = p0;
        return;
    }

    public static DatabaseModule_ProvideSnippetsDaoFactory create(xw4 p0) {
        new DatabaseModule_ProvideSnippetsDaoFactory(p0);
        return new DatabaseModule_ProvideSnippetsDaoFactory(..);
    }

    public static SnippetsDao provideSnippetsDao(TranscriptionDatabase p0) {
        DatabaseModule.INSTANCE.provideSnippetsDao(p0);
        yd4.f(DatabaseModule.provideSnippetsDao(..));
        return DatabaseModule.provideSnippetsDao(..);
    }

    public SnippetsDao get() {
        databaseProvider.get();
        DatabaseModule_ProvideSnippetsDaoFactory.provideSnippetsDao(yw4.get(..));
        return DatabaseModule_ProvideSnippetsDaoFactory.provideSnippetsDao(..);
    }

    public Object get() {
        DatabaseModule_ProvideSnippetsDaoFactory.get();
        return DatabaseModule_ProvideSnippetsDaoFactory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.di.DatabaseModule_ProvideStyleDaoFactory
// ============================================================
package com.wispr.flowapp.di;

public final class DatabaseModule_ProvideStyleDaoFactory {
    private final xw4 databaseProvider;

    private DatabaseModule_ProvideStyleDaoFactory(xw4 p0) {
        new Object();
        databaseProvider = p0;
        return;
    }

    public static DatabaseModule_ProvideStyleDaoFactory create(xw4 p0) {
        new DatabaseModule_ProvideStyleDaoFactory(p0);
        return new DatabaseModule_ProvideStyleDaoFactory(..);
    }

    public static StyleDao provideStyleDao(TranscriptionDatabase p0) {
        DatabaseModule.INSTANCE.provideStyleDao(p0);
        yd4.f(DatabaseModule.provideStyleDao(..));
        return DatabaseModule.provideStyleDao(..);
    }

    public StyleDao get() {
        databaseProvider.get();
        DatabaseModule_ProvideStyleDaoFactory.provideStyleDao(yw4.get(..));
        return DatabaseModule_ProvideStyleDaoFactory.provideStyleDao(..);
    }

    public Object get() {
        DatabaseModule_ProvideStyleDaoFactory.get();
        return DatabaseModule_ProvideStyleDaoFactory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.di.DatabaseModule_ProvideTranscriptionDatabaseFactory
// ============================================================
package com.wispr.flowapp.di;

public final class DatabaseModule_ProvideTranscriptionDatabaseFactory {
    private final xw4 contextProvider;

    private DatabaseModule_ProvideTranscriptionDatabaseFactory(xw4 p0) {
        new Object();
        contextProvider = p0;
        return;
    }

    public static DatabaseModule_ProvideTranscriptionDatabaseFactory create(xw4 p0) {
        new DatabaseModule_ProvideTranscriptionDatabaseFactory(p0);
        return new DatabaseModule_ProvideTranscriptionDatabaseFactory(..);
    }

    public static TranscriptionDatabase provideTranscriptionDatabase(Context p0) {
        DatabaseModule.INSTANCE.provideTranscriptionDatabase(p0);
        yd4.f(DatabaseModule.provideTranscriptionDatabase(..));
        return DatabaseModule.provideTranscriptionDatabase(..);
    }

    public TranscriptionDatabase get() {
        contextProvider.get();
        DatabaseModule_ProvideTranscriptionDatabaseFactory.provideTranscriptionDatabase(yw4.get(..));
        return DatabaseModule_ProvideTranscriptionDatabaseFactory.provideTranscriptionDatabase(..);
    }

    public Object get() {
        DatabaseModule_ProvideTranscriptionDatabaseFactory.get();
        return DatabaseModule_ProvideTranscriptionDatabaseFactory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.di.DatabaseModule_ProvideTranscriptionHistoryDaoFactory
// ============================================================
package com.wispr.flowapp.di;

public final class DatabaseModule_ProvideTranscriptionHistoryDaoFactory {
    private final xw4 databaseProvider;

    private DatabaseModule_ProvideTranscriptionHistoryDaoFactory(xw4 p0) {
        new Object();
        databaseProvider = p0;
        return;
    }

    public static DatabaseModule_ProvideTranscriptionHistoryDaoFactory create(xw4 p0) {
        new DatabaseModule_ProvideTranscriptionHistoryDaoFactory(p0);
        return new DatabaseModule_ProvideTranscriptionHistoryDaoFactory(..);
    }

    public static TranscriptionHistoryDao provideTranscriptionHistoryDao(TranscriptionDatabase p0) {
        DatabaseModule.INSTANCE.provideTranscriptionHistoryDao(p0);
        yd4.f(DatabaseModule.provideTranscriptionHistoryDao(..));
        return DatabaseModule.provideTranscriptionHistoryDao(..);
    }

    public TranscriptionHistoryDao get() {
        databaseProvider.get();
        DatabaseModule_ProvideTranscriptionHistoryDaoFactory.provideTranscriptionHistoryDao(yw4.get(..));
        return DatabaseModule_ProvideTranscriptionHistoryDaoFactory.provideTranscriptionHistoryDao(..);
    }

    public Object get() {
        DatabaseModule_ProvideTranscriptionHistoryDaoFactory.get();
        return DatabaseModule_ProvideTranscriptionHistoryDaoFactory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.di.PlanOverrideModule
// ============================================================
package com.wispr.flowapp.di;

public abstract class PlanOverrideModule {
    public static final int $stable = 8;

    public PlanOverrideModule() {
        new Object();
        return;
    }

    public abstract PlanStateOverrideSource bindPlanStateOverrideSource(InternalPlanOverrideStore p0) {
        // native or abstract
    }

    public abstract WeeklyWordsOverrideSource bindWeeklyWordsOverrideSource(InternalWeeklyLimitOverrideStore p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.di.ReviewNudgeModule
// ============================================================
package com.wispr.flowapp.di;

public final class ReviewNudgeModule {
    public static final int $stable;
    public static final ReviewNudgeModule INSTANCE;

    static <clinit>() {
        new ReviewNudgeModule();
        INSTANCE = new ReviewNudgeModule(..);
        return;
    }

    private ReviewNudgeModule() {
        new Object();
        return;
    }

    public static void a(Context p0) {
        ReviewNudgeModule.provideReviewNudgeNotificationDismisser$lambda$0(p0);
        return;
    }

    private static final void provideReviewNudgeNotificationDismisser$lambda$0(Context p0) {
        ReviewNudgeNotifier.Companion.cancel(p0);
        return;
    }

    public final ReviewNudgeNotificationDismisser provideReviewNudgeNotificationDismisser(Context p0) {
        p0.getClass();
        new Object();
        a = p0;
        VarHandle.storeStoreFence();
        return new Object(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.di.ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory
// ============================================================
package com.wispr.flowapp.di;

public final class ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory {
    private final xw4 contextProvider;

    private ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory(xw4 p0) {
        new Object();
        contextProvider = p0;
        return;
    }

    public static ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory create(xw4 p0) {
        new ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory(p0);
        return new ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory(..);
    }

    public static ReviewNudgeNotificationDismisser provideReviewNudgeNotificationDismisser(Context p0) {
        ReviewNudgeModule.INSTANCE.provideReviewNudgeNotificationDismisser(p0);
        yd4.f(ReviewNudgeModule.provideReviewNudgeNotificationDismisser(..));
        return ReviewNudgeModule.provideReviewNudgeNotificationDismisser(..);
    }

    public ReviewNudgeNotificationDismisser get() {
        contextProvider.get();
        ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory.provideReviewNudgeNotificationDismisser(yw4.get(..));
        return ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory.provideReviewNudgeNotificationDismisser(..);
    }

    public Object get() {
        ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory.get();
        return ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.di.SubscriptionModule
// ============================================================
package com.wispr.flowapp.di;

public abstract class SubscriptionModule {
    public static final int $stable = 8;

    public SubscriptionModule() {
        new Object();
        return;
    }

    public abstract SubscriptionsClient bindSubscriptionsClient(RevenueCatSubscriptionsClient p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.di.DatabaseModule$transcriptionDbCallback$1
// ============================================================
package com.wispr.flowapp.di;

public final class DatabaseModule$transcriptionDbCallback$1 extends h85 {
    public DatabaseModule$transcriptionDbCallback$1() {
        new Object();
        return;
    }

    public void onDestructiveMigration(jz5 p0) {
        p0.getClass();
        p0.getVersion();
        sx2.i(jz5.getVersion(..), "Destructive migration ran: transcription_history dropped and recreated at version ", "; local dictation history and un-uploaded rows were lost.");
        FlowLoggerKt.loge$default("TranscriptionDatabase", sx2.i(..), 0, 4, 0);
        return;
    }

    public void onOpen(jz5 p0) {
        p0.getClass();
        p0.getVersion();
        new StringBuilder("Opened at schema version ");
        new StringBuilder(..).append(jz5.getVersion(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.logd("TranscriptionDatabase", StringBuilder.toString(..));
        return;
    }

}

