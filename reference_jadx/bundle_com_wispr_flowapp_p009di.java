
// ===== FILE: com/wispr/flowapp/p009di/DatabaseModule.java =====
package com.wispr.flowapp.p009di;

import android.content.Context;
import com.wispr.data.dictionary.DictionaryWordDao;
import com.wispr.data.p007db.TranscriptionDatabase;
import com.wispr.data.snippets.SnippetsDao;
import com.wispr.data.styles.StyleDao;
import com.wispr.data.transcription.TranscriptionHistoryDao;
import com.wispr.util.FlowLoggerKt;
import java.util.Arrays;
import kotlin.Metadata;
import p000.ce4;
import p000.g85;
import p000.h85;
import p000.jz5;
import p000.sx2;
import p000.xt3;

@Metadata(m14735d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\b2\f\b\u0001\u0010\t\u001a\u00020\n:\u0002\b\u000bH\u0007b\u0002\b\fb\u0002\b\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0007b\u0002\b\fb\u0002\b\rJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\bH\u0007b\u0002\b\fb\u0002\b\rJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\bH\u0007b\u0002\b\fb\u0002\b\rJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\bH\u0007b\u0002\b\fb\u0002\b\rR\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006Ê\u0001\u0002\b\u0018Ê\u0001\u0010\b\u0019\u0012\f\b\u001a\u0012\b\b\fJ\u0004\b\t0\u001bÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/flowapp/di/DatabaseModule;", "", "<init>", "()V", "transcriptionDbCallback", "com/wispr/flowapp/di/DatabaseModule$transcriptionDbCallback$1", "Lcom/wispr/flowapp/di/DatabaseModule$transcriptionDbCallback$1;", "provideTranscriptionDatabase", "Lcom/wispr/data/db/TranscriptionDatabase;", "context", "Landroid/content/Context;", "Ldagger/hilt/android/qualifiers/ApplicationContext;", "Ldagger/Provides;", "Ljavax/inject/Singleton;", "provideTranscriptionHistoryDao", "Lcom/wispr/data/transcription/TranscriptionHistoryDao;", "database", "provideDictionaryWordDao", "Lcom/wispr/data/dictionary/DictionaryWordDao;", "provideSnippetsDao", "Lcom/wispr/data/snippets/SnippetsDao;", "provideStyleDao", "Lcom/wispr/data/styles/StyleDao;", "app", "Ldagger/Module;", "Ldagger/hilt/InstallIn;", "value", "Ldagger/hilt/components/SingletonComponent;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DatabaseModule {
    public static final int $stable = 0;
    public static final DatabaseModule INSTANCE = new DatabaseModule();
    private static final DatabaseModule$transcriptionDbCallback$1 transcriptionDbCallback = new h85() { // from class: com.wispr.flowapp.di.DatabaseModule$transcriptionDbCallback$1
        @Override // p000.h85
        public void onDestructiveMigration(jz5 db) {
            db.getClass();
            FlowLoggerKt.loge$default("TranscriptionDatabase", sx2.m19177i(db.getVersion(), "Destructive migration ran: transcription_history dropped and recreated at version ", "; local dictation history and un-uploaded rows were lost."), (Throwable) null, 4, (Object) null);
        }

        @Override // p000.h85
        public void onOpen(jz5 db) {
            db.getClass();
            FlowLoggerKt.logd("TranscriptionDatabase", "Opened at schema version " + db.getVersion());
        }
    };

    private DatabaseModule() {
    }

    public final DictionaryWordDao provideDictionaryWordDao(TranscriptionDatabase database) {
        database.getClass();
        return database.dictionaryWordDao();
    }

    public final SnippetsDao provideSnippetsDao(TranscriptionDatabase database) {
        database.getClass();
        return database.snippetsDao();
    }

    public final StyleDao provideStyleDao(TranscriptionDatabase database) {
        database.getClass();
        return database.styleDao();
    }

    public final TranscriptionDatabase provideTranscriptionDatabase(Context context) {
        context.getClass();
        g85 m3046i = ce4.m3046i(context, TranscriptionDatabase.class, "transcription_database");
        xt3[] all_migrations = TranscriptionDatabase.INSTANCE.getALL_MIGRATIONS();
        m3046i.m11558a((xt3[]) Arrays.copyOf(all_migrations, all_migrations.length));
        m3046i.f18908p = false;
        m3046i.f18909q = true;
        DatabaseModule$transcriptionDbCallback$1 databaseModule$transcriptionDbCallback$1 = transcriptionDbCallback;
        databaseModule$transcriptionDbCallback$1.getClass();
        m3046i.f18896d.add(databaseModule$transcriptionDbCallback$1);
        return (TranscriptionDatabase) m3046i.m11559b();
    }

    public final TranscriptionHistoryDao provideTranscriptionHistoryDao(TranscriptionDatabase database) {
        database.getClass();
        return database.transcriptionHistoryDao();
    }
}

// ===== FILE: com/wispr/flowapp/p009di/DatabaseModule_ProvideDictionaryWordDaoFactory.java =====
package com.wispr.flowapp.p009di;

import com.wispr.data.dictionary.DictionaryWordDao;
import com.wispr.data.p007db.TranscriptionDatabase;
import p000.xw4;
import p000.yd4;

/* loaded from: classes2.dex */
public final class DatabaseModule_ProvideDictionaryWordDaoFactory implements xw4 {
    private final xw4 databaseProvider;

    private DatabaseModule_ProvideDictionaryWordDaoFactory(xw4 xw4Var) {
        this.databaseProvider = xw4Var;
    }

    public static DatabaseModule_ProvideDictionaryWordDaoFactory create(xw4 xw4Var) {
        return new DatabaseModule_ProvideDictionaryWordDaoFactory(xw4Var);
    }

    public static DictionaryWordDao provideDictionaryWordDao(TranscriptionDatabase transcriptionDatabase) {
        DictionaryWordDao provideDictionaryWordDao = DatabaseModule.INSTANCE.provideDictionaryWordDao(transcriptionDatabase);
        yd4.m21231f(provideDictionaryWordDao);
        return provideDictionaryWordDao;
    }

    @Override // p000.yw4
    public DictionaryWordDao get() {
        return provideDictionaryWordDao((TranscriptionDatabase) this.databaseProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/p009di/DatabaseModule_ProvideSnippetsDaoFactory.java =====
package com.wispr.flowapp.p009di;

import com.wispr.data.p007db.TranscriptionDatabase;
import com.wispr.data.snippets.SnippetsDao;
import p000.xw4;
import p000.yd4;

/* loaded from: classes2.dex */
public final class DatabaseModule_ProvideSnippetsDaoFactory implements xw4 {
    private final xw4 databaseProvider;

    private DatabaseModule_ProvideSnippetsDaoFactory(xw4 xw4Var) {
        this.databaseProvider = xw4Var;
    }

    public static DatabaseModule_ProvideSnippetsDaoFactory create(xw4 xw4Var) {
        return new DatabaseModule_ProvideSnippetsDaoFactory(xw4Var);
    }

    public static SnippetsDao provideSnippetsDao(TranscriptionDatabase transcriptionDatabase) {
        SnippetsDao provideSnippetsDao = DatabaseModule.INSTANCE.provideSnippetsDao(transcriptionDatabase);
        yd4.m21231f(provideSnippetsDao);
        return provideSnippetsDao;
    }

    @Override // p000.yw4
    public SnippetsDao get() {
        return provideSnippetsDao((TranscriptionDatabase) this.databaseProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/p009di/DatabaseModule_ProvideStyleDaoFactory.java =====
package com.wispr.flowapp.p009di;

import com.wispr.data.p007db.TranscriptionDatabase;
import com.wispr.data.styles.StyleDao;
import p000.xw4;
import p000.yd4;

/* loaded from: classes2.dex */
public final class DatabaseModule_ProvideStyleDaoFactory implements xw4 {
    private final xw4 databaseProvider;

    private DatabaseModule_ProvideStyleDaoFactory(xw4 xw4Var) {
        this.databaseProvider = xw4Var;
    }

    public static DatabaseModule_ProvideStyleDaoFactory create(xw4 xw4Var) {
        return new DatabaseModule_ProvideStyleDaoFactory(xw4Var);
    }

    public static StyleDao provideStyleDao(TranscriptionDatabase transcriptionDatabase) {
        StyleDao provideStyleDao = DatabaseModule.INSTANCE.provideStyleDao(transcriptionDatabase);
        yd4.m21231f(provideStyleDao);
        return provideStyleDao;
    }

    @Override // p000.yw4
    public StyleDao get() {
        return provideStyleDao((TranscriptionDatabase) this.databaseProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/p009di/DatabaseModule_ProvideTranscriptionDatabaseFactory.java =====
package com.wispr.flowapp.p009di;

import android.content.Context;
import com.wispr.data.p007db.TranscriptionDatabase;
import p000.xw4;
import p000.yd4;

/* loaded from: classes2.dex */
public final class DatabaseModule_ProvideTranscriptionDatabaseFactory implements xw4 {
    private final xw4 contextProvider;

    private DatabaseModule_ProvideTranscriptionDatabaseFactory(xw4 xw4Var) {
        this.contextProvider = xw4Var;
    }

    public static DatabaseModule_ProvideTranscriptionDatabaseFactory create(xw4 xw4Var) {
        return new DatabaseModule_ProvideTranscriptionDatabaseFactory(xw4Var);
    }

    public static TranscriptionDatabase provideTranscriptionDatabase(Context context) {
        TranscriptionDatabase provideTranscriptionDatabase = DatabaseModule.INSTANCE.provideTranscriptionDatabase(context);
        yd4.m21231f(provideTranscriptionDatabase);
        return provideTranscriptionDatabase;
    }

    @Override // p000.yw4
    public TranscriptionDatabase get() {
        return provideTranscriptionDatabase((Context) this.contextProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/p009di/DatabaseModule_ProvideTranscriptionHistoryDaoFactory.java =====
package com.wispr.flowapp.p009di;

import com.wispr.data.p007db.TranscriptionDatabase;
import com.wispr.data.transcription.TranscriptionHistoryDao;
import p000.xw4;
import p000.yd4;

/* loaded from: classes2.dex */
public final class DatabaseModule_ProvideTranscriptionHistoryDaoFactory implements xw4 {
    private final xw4 databaseProvider;

    private DatabaseModule_ProvideTranscriptionHistoryDaoFactory(xw4 xw4Var) {
        this.databaseProvider = xw4Var;
    }

    public static DatabaseModule_ProvideTranscriptionHistoryDaoFactory create(xw4 xw4Var) {
        return new DatabaseModule_ProvideTranscriptionHistoryDaoFactory(xw4Var);
    }

    public static TranscriptionHistoryDao provideTranscriptionHistoryDao(TranscriptionDatabase transcriptionDatabase) {
        TranscriptionHistoryDao provideTranscriptionHistoryDao = DatabaseModule.INSTANCE.provideTranscriptionHistoryDao(transcriptionDatabase);
        yd4.m21231f(provideTranscriptionHistoryDao);
        return provideTranscriptionHistoryDao;
    }

    @Override // p000.yw4
    public TranscriptionHistoryDao get() {
        return provideTranscriptionHistoryDao((TranscriptionDatabase) this.databaseProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/p009di/PlanOverrideModule.java =====
package com.wispr.flowapp.p009di;

import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.wispr.payment.internaltools.InternalPlanOverrideStore;
import com.wispr.payment.internaltools.InternalWeeklyLimitOverrideStore;
import com.wispr.payment.repository.PlanStateOverrideSource;
import com.wispr.payment.wordlimit.WeeklyWordsOverrideSource;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'b\u0002\b\bJ\u0014\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH'b\u0002\b\bÊ\u0001\u0002\b\rÊ\u0001\u0010\b\u000e\u0012\f\b\u000f\u0012\b\b\fJ\u0004\b\t0\u0010Ê\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0000¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flowapp/di/PlanOverrideModule;", "", "<init>", "()V", "bindPlanStateOverrideSource", "Lcom/wispr/payment/repository/PlanStateOverrideSource;", ProductResponseJsonKeys.STORE, "Lcom/wispr/payment/internaltools/InternalPlanOverrideStore;", "Ldagger/Binds;", "bindWeeklyWordsOverrideSource", "Lcom/wispr/payment/wordlimit/WeeklyWordsOverrideSource;", "Lcom/wispr/payment/internaltools/InternalWeeklyLimitOverrideStore;", "app", "Ldagger/Module;", "Ldagger/hilt/InstallIn;", "value", "Ldagger/hilt/components/SingletonComponent;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public abstract class PlanOverrideModule {
    public static final int $stable = 8;

    public abstract PlanStateOverrideSource bindPlanStateOverrideSource(InternalPlanOverrideStore store);

    public abstract WeeklyWordsOverrideSource bindWeeklyWordsOverrideSource(InternalWeeklyLimitOverrideStore store);
}

// ===== FILE: com/wispr/flowapp/p009di/ReviewNudgeModule.java =====
package com.wispr.flowapp.p009di;

import android.content.Context;
import com.wispr.flowapp.notification.ReviewNudgeNotifier;
import com.wispr.review.ReviewNudgeNotificationDismisser;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import p000.m75;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\f\b\u0001\u0010\u0006\u001a\u00020\u0007:\u0002\b\bH\u0007b\u0002\b\tb\u0002\b\nÊ\u0001\u0002\b\fÊ\u0001\u0010\b\r\u0012\f\b\u000e\u0012\b\b\fJ\u0004\b\t0\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flowapp/di/ReviewNudgeModule;", "", "<init>", "()V", "provideReviewNudgeNotificationDismisser", "Lcom/wispr/review/ReviewNudgeNotificationDismisser;", "context", "Landroid/content/Context;", "Ldagger/hilt/android/qualifiers/ApplicationContext;", "Ldagger/Provides;", "Ljavax/inject/Singleton;", "app", "Ldagger/Module;", "Ldagger/hilt/InstallIn;", "value", "Ldagger/hilt/components/SingletonComponent;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ReviewNudgeModule {
    public static final int $stable = 0;
    public static final ReviewNudgeModule INSTANCE = new ReviewNudgeModule();

    private ReviewNudgeModule() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void provideReviewNudgeNotificationDismisser$lambda$0(Context context) {
        ReviewNudgeNotifier.INSTANCE.cancel(context);
    }

    public final ReviewNudgeNotificationDismisser provideReviewNudgeNotificationDismisser(Context context) {
        context.getClass();
        m75 m75Var = new m75();
        m75Var.f31039a = context;
        VarHandle.storeStoreFence();
        return m75Var;
    }
}

// ===== FILE: com/wispr/flowapp/p009di/ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory.java =====
package com.wispr.flowapp.p009di;

import android.content.Context;
import com.wispr.review.ReviewNudgeNotificationDismisser;
import p000.xw4;
import p000.yd4;

/* loaded from: classes2.dex */
public final class ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory implements xw4 {
    private final xw4 contextProvider;

    private ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory(xw4 xw4Var) {
        this.contextProvider = xw4Var;
    }

    public static ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory create(xw4 xw4Var) {
        return new ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory(xw4Var);
    }

    public static ReviewNudgeNotificationDismisser provideReviewNudgeNotificationDismisser(Context context) {
        ReviewNudgeNotificationDismisser provideReviewNudgeNotificationDismisser = ReviewNudgeModule.INSTANCE.provideReviewNudgeNotificationDismisser(context);
        yd4.m21231f(provideReviewNudgeNotificationDismisser);
        return provideReviewNudgeNotificationDismisser;
    }

    @Override // p000.yw4
    public ReviewNudgeNotificationDismisser get() {
        return provideReviewNudgeNotificationDismisser((Context) this.contextProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/p009di/SubscriptionModule.java =====
package com.wispr.flowapp.p009di;

import com.wispr.payment.subscription.RevenueCatSubscriptionsClient;
import com.wispr.payment.subscription.SubscriptionsClient;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'b\u0002\b\bÊ\u0001\u0002\b\nÊ\u0001\u0010\b\u000b\u0012\f\b\f\u0012\b\b\fJ\u0004\b\t0\rÊ\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flowapp/di/SubscriptionModule;", "", "<init>", "()V", "bindSubscriptionsClient", "Lcom/wispr/payment/subscription/SubscriptionsClient;", "revenueCatSubscriptionsClient", "Lcom/wispr/payment/subscription/RevenueCatSubscriptionsClient;", "Ldagger/Binds;", "app", "Ldagger/Module;", "Ldagger/hilt/InstallIn;", "value", "Ldagger/hilt/components/SingletonComponent;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public abstract class SubscriptionModule {
    public static final int $stable = 8;

    public abstract SubscriptionsClient bindSubscriptionsClient(RevenueCatSubscriptionsClient revenueCatSubscriptionsClient);
}
