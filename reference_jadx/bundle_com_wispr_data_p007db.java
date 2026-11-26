
// ===== FILE: com/wispr/data/p007db/TranscriptionDatabase.java =====
package com.wispr.data.p007db;

import androidx.room.RoomDatabase;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.dictionary.DictionaryWordDao;
import com.wispr.data.p007db.TranscriptionDatabase;
import com.wispr.data.snippets.SnippetsDao;
import com.wispr.data.styles.StyleDao;
import com.wispr.data.transcription.TranscriptionHistoryDao;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.jz5;
import p000.xt3;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&Ê\u00010\b\u000e\u0012\u0018\b\u000f\u0012\u0014\b\fJ\u0004\b\t0\u0010J\u0004\b\t0\u0011J\u0004\b\t0\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u000e\u0012\b\b\u0014\u0012\u0004\b\u0007\u0010\u0002¨\u0006\r"}, m14736d2 = {"Lcom/wispr/data/db/TranscriptionDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "transcriptionHistoryDao", "Lcom/wispr/data/transcription/TranscriptionHistoryDao;", "dictionaryWordDao", "Lcom/wispr/data/dictionary/DictionaryWordDao;", "snippetsDao", "Lcom/wispr/data/snippets/SnippetsDao;", "styleDao", "Lcom/wispr/data/styles/StyleDao;", "Companion", "Flow App:shared", "Landroidx/room/Database;", "entities", "Lcom/wispr/data/transcription/TranscriptionHistoryEntity;", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "Lcom/wispr/data/styles/StyleEntity;", DiagnosticsEntry.VERSION_KEY, "exportSchema"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public abstract class TranscriptionDatabase extends RoomDatabase {
    private static final xt3[] ALL_MIGRATIONS;
    private static final xt3 MIGRATION_1_2;
    private static final xt3 MIGRATION_1_4;
    private static final xt3 MIGRATION_1_5;
    private static final xt3 MIGRATION_1_6;
    private static final xt3 MIGRATION_2_3;
    private static final xt3 MIGRATION_2_4;
    private static final xt3 MIGRATION_2_5;
    private static final xt3 MIGRATION_2_6;
    private static final xt3 MIGRATION_3_4;
    private static final xt3 MIGRATION_3_5;
    private static final xt3 MIGRATION_3_6;
    private static final xt3 MIGRATION_4_5;
    private static final xt3 MIGRATION_4_6;
    private static final xt3 MIGRATION_5_6;
    private static final xt3 MIGRATION_6_7;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String CREATE_DICTIONARY_WORDS_TABLE = "CREATE TABLE IF NOT EXISTS dictionary_words (\n    id TEXT NOT NULL PRIMARY KEY,\n    word TEXT NOT NULL,\n    replacement TEXT,\n    teamDictionaryId TEXT NOT NULL DEFAULT '00000000-0000-0000-0000-000000000000',\n    isManual INTEGER NOT NULL DEFAULT 1,\n    source TEXT,\n    isDeleted INTEGER NOT NULL DEFAULT 0,\n    isSnippet INTEGER NOT NULL DEFAULT 0,\n    createdAt INTEGER NOT NULL DEFAULT 0,\n    modifiedAt INTEGER NOT NULL DEFAULT 0,\n    lastUsed INTEGER,\n    frequencyUsed INTEGER NOT NULL DEFAULT 0\n)";
    private static final String CREATE_DICTIONARY_WORDS_INDEX = "CREATE INDEX IF NOT EXISTS index_dictionary_words_teamDictionaryId ON dictionary_words (teamDictionaryId)";

    static {
        xt3 xt3Var = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_1_2$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.INSTANCE.migrateV1toV2(db);
            }
        };
        MIGRATION_1_2 = xt3Var;
        xt3 xt3Var2 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_2_3$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.INSTANCE.migrateV2toV3(db);
            }
        };
        MIGRATION_2_3 = xt3Var2;
        xt3 xt3Var3 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_3_4$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.INSTANCE.createDictionaryWordsTable(db);
            }
        };
        MIGRATION_3_4 = xt3Var3;
        xt3 xt3Var4 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_4_5$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.INSTANCE.createPersonalizationStylesTableV5(db);
            }
        };
        MIGRATION_4_5 = xt3Var4;
        xt3 xt3Var5 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_1_4$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.Companion companion = TranscriptionDatabase.INSTANCE;
                companion.migrateV1toV2(db);
                companion.migrateV2toV3(db);
                companion.recreateDictionaryWordsTable(db);
            }
        };
        MIGRATION_1_4 = xt3Var5;
        xt3 xt3Var6 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_2_4$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.Companion companion = TranscriptionDatabase.INSTANCE;
                companion.migrateV2toV3(db);
                companion.recreateDictionaryWordsTable(db);
            }
        };
        MIGRATION_2_4 = xt3Var6;
        xt3 xt3Var7 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_1_5$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.Companion companion = TranscriptionDatabase.INSTANCE;
                companion.migrateV1toV2(db);
                companion.migrateV2toV3(db);
                companion.recreateDictionaryWordsTable(db);
                companion.createPersonalizationStylesTableV5(db);
            }
        };
        MIGRATION_1_5 = xt3Var7;
        xt3 xt3Var8 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_2_5$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.Companion companion = TranscriptionDatabase.INSTANCE;
                companion.migrateV2toV3(db);
                companion.recreateDictionaryWordsTable(db);
                companion.createPersonalizationStylesTableV5(db);
            }
        };
        MIGRATION_2_5 = xt3Var8;
        xt3 xt3Var9 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_3_5$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.Companion companion = TranscriptionDatabase.INSTANCE;
                companion.recreateDictionaryWordsTable(db);
                companion.createPersonalizationStylesTableV5(db);
            }
        };
        MIGRATION_3_5 = xt3Var9;
        xt3 xt3Var10 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_5_6$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.INSTANCE.migrateV5toV6(db);
            }
        };
        MIGRATION_5_6 = xt3Var10;
        xt3 xt3Var11 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_1_6$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.Companion companion = TranscriptionDatabase.INSTANCE;
                companion.migrateV1toV2(db);
                companion.migrateV2toV3(db);
                companion.recreateDictionaryWordsTable(db);
                companion.createPersonalizationStylesTableV6(db);
            }
        };
        MIGRATION_1_6 = xt3Var11;
        xt3 xt3Var12 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_2_6$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.Companion companion = TranscriptionDatabase.INSTANCE;
                companion.migrateV2toV3(db);
                companion.recreateDictionaryWordsTable(db);
                companion.createPersonalizationStylesTableV6(db);
            }
        };
        MIGRATION_2_6 = xt3Var12;
        xt3 xt3Var13 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_3_6$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.Companion companion = TranscriptionDatabase.INSTANCE;
                companion.recreateDictionaryWordsTable(db);
                companion.createPersonalizationStylesTableV6(db);
            }
        };
        MIGRATION_3_6 = xt3Var13;
        xt3 xt3Var14 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_4_6$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.INSTANCE.createPersonalizationStylesTableV6(db);
            }
        };
        MIGRATION_4_6 = xt3Var14;
        xt3 xt3Var15 = new xt3() { // from class: com.wispr.data.db.TranscriptionDatabase$Companion$MIGRATION_6_7$1
            @Override // p000.xt3
            public void migrate(jz5 db) {
                db.getClass();
                TranscriptionDatabase.INSTANCE.migrateV6toV7(db);
            }
        };
        MIGRATION_6_7 = xt3Var15;
        ALL_MIGRATIONS = new xt3[]{xt3Var, xt3Var2, xt3Var3, xt3Var4, xt3Var5, xt3Var6, xt3Var7, xt3Var8, xt3Var9, xt3Var10, xt3Var11, xt3Var12, xt3Var13, xt3Var14, xt3Var15};
    }

    public abstract DictionaryWordDao dictionaryWordDao();

    public abstract SnippetsDao snippetsDao();

    public abstract StyleDao styleDao();

    public abstract TranscriptionHistoryDao transcriptionHistoryDao();

    @Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\u001d\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u001f\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0014R\u0017\u0010!\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\u0014R\u0017\u0010#\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b#\u0010\u0012\u001a\u0004\b$\u0010\u0014R\u0017\u0010%\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b%\u0010\u0012\u001a\u0004\b&\u0010\u0014R\u0017\u0010'\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b'\u0010\u0012\u001a\u0004\b(\u0010\u0014R\u0017\u0010)\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b)\u0010\u0012\u001a\u0004\b*\u0010\u0014R\u0017\u0010+\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b+\u0010\u0012\u001a\u0004\b,\u0010\u0014R\u0017\u0010-\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b-\u0010\u0012\u001a\u0004\b.\u0010\u0014R\u0017\u0010/\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b/\u0010\u0012\u001a\u0004\b0\u0010\u0014R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u0010018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u00109\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u00108¨\u0006:"}, m14736d2 = {"Lcom/wispr/data/db/TranscriptionDatabase$Companion;", "", "<init>", "()V", "Ljz5;", "db", "", "migrateV1toV2", "(Ljz5;)V", "migrateV2toV3", "createDictionaryWordsTable", "recreateDictionaryWordsTable", "createPersonalizationStylesTableV5", "createPersonalizationStylesTableV6", "migrateV5toV6", "migrateV6toV7", "Lxt3;", "MIGRATION_1_2", "Lxt3;", "getMIGRATION_1_2", "()Lxt3;", "MIGRATION_2_3", "getMIGRATION_2_3", "MIGRATION_3_4", "getMIGRATION_3_4", "MIGRATION_4_5", "getMIGRATION_4_5", "MIGRATION_1_4", "getMIGRATION_1_4", "MIGRATION_2_4", "getMIGRATION_2_4", "MIGRATION_1_5", "getMIGRATION_1_5", "MIGRATION_2_5", "getMIGRATION_2_5", "MIGRATION_3_5", "getMIGRATION_3_5", "MIGRATION_5_6", "getMIGRATION_5_6", "MIGRATION_1_6", "getMIGRATION_1_6", "MIGRATION_2_6", "getMIGRATION_2_6", "MIGRATION_3_6", "getMIGRATION_3_6", "MIGRATION_4_6", "getMIGRATION_4_6", "MIGRATION_6_7", "getMIGRATION_6_7", "", "ALL_MIGRATIONS", "[Lxt3;", "getALL_MIGRATIONS", "()[Lxt3;", "", "CREATE_DICTIONARY_WORDS_TABLE", "Ljava/lang/String;", "CREATE_DICTIONARY_WORDS_INDEX", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void createDictionaryWordsTable(jz5 db) {
            db.mo13298r(TranscriptionDatabase.CREATE_DICTIONARY_WORDS_TABLE);
            db.mo13298r(TranscriptionDatabase.CREATE_DICTIONARY_WORDS_INDEX);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void createPersonalizationStylesTableV5(jz5 db) {
            db.mo13298r("CREATE TABLE IF NOT EXISTS personalization_styles (\n    category TEXT NOT NULL PRIMARY KEY,\n    style TEXT NOT NULL,\n    modifiedAt INTEGER NOT NULL DEFAULT 0\n)");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void createPersonalizationStylesTableV6(jz5 db) {
            db.mo13298r("CREATE TABLE IF NOT EXISTS personalization_styles (\n    category TEXT NOT NULL PRIMARY KEY,\n    style TEXT NOT NULL,\n    modifiedAt INTEGER NOT NULL DEFAULT 0,\n    pendingSync INTEGER NOT NULL DEFAULT 1\n)");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void migrateV1toV2(jz5 db) {
            db.mo13298r("ALTER TABLE transcription_history ADD COLUMN needsUploading INTEGER NOT NULL DEFAULT 1");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void migrateV2toV3(jz5 db) {
            db.mo13298r("ALTER TABLE transcription_history ADD COLUMN uploadAttempts INTEGER NOT NULL DEFAULT 0");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void migrateV5toV6(jz5 db) {
            db.mo13298r("ALTER TABLE personalization_styles ADD COLUMN pendingSync INTEGER NOT NULL DEFAULT 1");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void migrateV6toV7(jz5 db) {
            db.mo13298r("ALTER TABLE transcription_history ADD COLUMN serverFinalizedText TEXT");
            db.mo13298r("ALTER TABLE transcription_history ADD COLUMN transcriptOrigin TEXT");
            db.mo13298r("ALTER TABLE transcription_history ADD COLUMN calledExternalAsr INTEGER");
            db.mo13298r("ALTER TABLE transcription_history ADD COLUMN numWordsCorrected INTEGER");
            db.mo13298r("ALTER TABLE transcription_history ADD COLUMN numDictionaryReplacements INTEGER");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void recreateDictionaryWordsTable(jz5 db) {
            db.mo13298r("DROP TABLE IF EXISTS dictionary_words");
            db.mo13298r(TranscriptionDatabase.CREATE_DICTIONARY_WORDS_TABLE);
            db.mo13298r(TranscriptionDatabase.CREATE_DICTIONARY_WORDS_INDEX);
        }

        public final xt3[] getALL_MIGRATIONS() {
            return TranscriptionDatabase.ALL_MIGRATIONS;
        }

        public final xt3 getMIGRATION_1_2() {
            return TranscriptionDatabase.MIGRATION_1_2;
        }

        public final xt3 getMIGRATION_1_4() {
            return TranscriptionDatabase.MIGRATION_1_4;
        }

        public final xt3 getMIGRATION_1_5() {
            return TranscriptionDatabase.MIGRATION_1_5;
        }

        public final xt3 getMIGRATION_1_6() {
            return TranscriptionDatabase.MIGRATION_1_6;
        }

        public final xt3 getMIGRATION_2_3() {
            return TranscriptionDatabase.MIGRATION_2_3;
        }

        public final xt3 getMIGRATION_2_4() {
            return TranscriptionDatabase.MIGRATION_2_4;
        }

        public final xt3 getMIGRATION_2_5() {
            return TranscriptionDatabase.MIGRATION_2_5;
        }

        public final xt3 getMIGRATION_2_6() {
            return TranscriptionDatabase.MIGRATION_2_6;
        }

        public final xt3 getMIGRATION_3_4() {
            return TranscriptionDatabase.MIGRATION_3_4;
        }

        public final xt3 getMIGRATION_3_5() {
            return TranscriptionDatabase.MIGRATION_3_5;
        }

        public final xt3 getMIGRATION_3_6() {
            return TranscriptionDatabase.MIGRATION_3_6;
        }

        public final xt3 getMIGRATION_4_5() {
            return TranscriptionDatabase.MIGRATION_4_5;
        }

        public final xt3 getMIGRATION_4_6() {
            return TranscriptionDatabase.MIGRATION_4_6;
        }

        public final xt3 getMIGRATION_5_6() {
            return TranscriptionDatabase.MIGRATION_5_6;
        }

        public final xt3 getMIGRATION_6_7() {
            return TranscriptionDatabase.MIGRATION_6_7;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/p007db/TranscriptionDatabaseKt.java =====
package com.wispr.data.p007db;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0002"}, m14736d2 = {"TRANSCRIPTION_DB_VERSION", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TranscriptionDatabaseKt {
    public static final int TRANSCRIPTION_DB_VERSION = 7;
}

// ===== FILE: com/wispr/data/p007db/TranscriptionDatabase_Impl.java =====
package com.wispr.data.p007db;

import androidx.room.C0575a;
import androidx.room.util.AbstractC0598a;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.dictionary.DictionaryWordDao;
import com.wispr.data.dictionary.DictionaryWordDao_Impl;
import com.wispr.data.snippets.SnippetsDao;
import com.wispr.data.snippets.SnippetsDao_Impl;
import com.wispr.data.styles.StyleDao;
import com.wispr.data.styles.StyleDao_Impl;
import com.wispr.data.transcription.TranscriptionHistoryDao;
import com.wispr.data.transcription.TranscriptionHistoryDao_Impl;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.collections.C3245a;
import p000.b26;
import p000.d26;
import p000.e26;
import p000.f35;
import p000.g35;
import p000.j85;
import p000.k85;
import p000.kc6;
import p000.nz2;
import p000.v95;
import p000.vb4;
import p000.xe4;
import p000.xt3;
import p000.y63;

@Metadata(m14735d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001c0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'¨\u0006+"}, m14736d2 = {"Lcom/wispr/data/db/TranscriptionDatabase_Impl;", "Lcom/wispr/data/db/TranscriptionDatabase;", "<init>", "()V", "Lk85;", "createOpenDelegate", "()Lk85;", "Landroidx/room/a;", "createInvalidationTracker", "()Landroidx/room/a;", "", "clearAllTables", "", "Lnz2;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Lxt3;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/wispr/data/transcription/TranscriptionHistoryDao;", "transcriptionHistoryDao", "()Lcom/wispr/data/transcription/TranscriptionHistoryDao;", "Lcom/wispr/data/dictionary/DictionaryWordDao;", "dictionaryWordDao", "()Lcom/wispr/data/dictionary/DictionaryWordDao;", "Lcom/wispr/data/snippets/SnippetsDao;", "snippetsDao", "()Lcom/wispr/data/snippets/SnippetsDao;", "Lcom/wispr/data/styles/StyleDao;", "styleDao", "()Lcom/wispr/data/styles/StyleDao;", "Ly63;", "_transcriptionHistoryDao", "Ly63;", "_dictionaryWordDao", "_snippetsDao", "_styleDao", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TranscriptionDatabase_Impl extends TranscriptionDatabase {
    private final y63 _dictionaryWordDao;
    private final y63 _snippetsDao;
    private final y63 _styleDao;
    private final y63 _transcriptionHistoryDao;

    public TranscriptionDatabase_Impl() {
        kc6 kc6Var = new kc6(0);
        kc6Var.f26941e = this;
        VarHandle.storeStoreFence();
        this._transcriptionHistoryDao = C3243a.m14746b(kc6Var);
        kc6 kc6Var2 = new kc6(1);
        kc6Var2.f26941e = this;
        VarHandle.storeStoreFence();
        this._dictionaryWordDao = C3243a.m14746b(kc6Var2);
        kc6 kc6Var3 = new kc6(2);
        kc6Var3.f26941e = this;
        VarHandle.storeStoreFence();
        this._snippetsDao = C3243a.m14746b(kc6Var3);
        kc6 kc6Var4 = new kc6(3);
        kc6Var4.f26941e = this;
        VarHandle.storeStoreFence();
        this._styleDao = C3243a.m14746b(kc6Var4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DictionaryWordDao_Impl _dictionaryWordDao$lambda$0(TranscriptionDatabase_Impl transcriptionDatabase_Impl) {
        return new DictionaryWordDao_Impl(transcriptionDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SnippetsDao_Impl _snippetsDao$lambda$0(TranscriptionDatabase_Impl transcriptionDatabase_Impl) {
        return new SnippetsDao_Impl(transcriptionDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StyleDao_Impl _styleDao$lambda$0(TranscriptionDatabase_Impl transcriptionDatabase_Impl) {
        return new StyleDao_Impl(transcriptionDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TranscriptionHistoryDao_Impl _transcriptionHistoryDao$lambda$0(TranscriptionDatabase_Impl transcriptionDatabase_Impl) {
        return new TranscriptionHistoryDao_Impl(transcriptionDatabase_Impl);
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        performClear(false, "transcription_history", "dictionary_words", "personalization_styles");
    }

    @Override // androidx.room.RoomDatabase
    public List<xt3> createAutoMigrations(Map<nz2, Object> autoMigrationSpecs) {
        autoMigrationSpecs.getClass();
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    public C0575a createInvalidationTracker() {
        return new C0575a(this, new LinkedHashMap(), new LinkedHashMap(), "transcription_history", "dictionary_words", "personalization_styles");
    }

    @Override // androidx.room.RoomDatabase
    public k85 createOpenDelegate() {
        return new k85() { // from class: com.wispr.data.db.TranscriptionDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(7, "7d72f682b71dc0eb4966c124248a2c5d", "afc2f5c54a41e54fc6781aa9088b7bdd");
            }

            @Override // p000.k85
            public void createAllTables(v95 connection) {
                connection.getClass();
                xe4.m20870i("CREATE TABLE IF NOT EXISTS `transcription_history` (`id` TEXT NOT NULL, `startDate` INTEGER NOT NULL, `endDate` INTEGER, `audioDurationSeconds` REAL, `asrText` TEXT, `llmText` TEXT, `transcriptionText` TEXT, `detectedLanguage` TEXT, `audioFileName` TEXT, `appBundleId` TEXT, `status` TEXT, `errorMessage` TEXT, `fallbackReason` TEXT, `fallbackErrorMessage` TEXT, `createdAt` INTEGER NOT NULL, `needsUploading` INTEGER NOT NULL, `uploadAttempts` INTEGER NOT NULL, `serverFinalizedText` TEXT, `transcriptOrigin` TEXT, `calledExternalAsr` INTEGER, `numWordsCorrected` INTEGER, `numDictionaryReplacements` INTEGER, PRIMARY KEY(`id`))", connection);
                xe4.m20870i("CREATE TABLE IF NOT EXISTS `dictionary_words` (`id` TEXT NOT NULL, `word` TEXT NOT NULL, `replacement` TEXT, `teamDictionaryId` TEXT NOT NULL, `isManual` INTEGER NOT NULL, `source` TEXT, `isDeleted` INTEGER NOT NULL, `isSnippet` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `modifiedAt` INTEGER NOT NULL, `lastUsed` INTEGER, `frequencyUsed` INTEGER NOT NULL, PRIMARY KEY(`id`))", connection);
                xe4.m20870i("CREATE INDEX IF NOT EXISTS `index_dictionary_words_teamDictionaryId` ON `dictionary_words` (`teamDictionaryId`)", connection);
                xe4.m20870i("CREATE TABLE IF NOT EXISTS `personalization_styles` (`category` TEXT NOT NULL, `style` TEXT NOT NULL, `modifiedAt` INTEGER NOT NULL, `pendingSync` INTEGER NOT NULL DEFAULT 1, PRIMARY KEY(`category`))", connection);
                xe4.m20870i("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
                xe4.m20870i("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d72f682b71dc0eb4966c124248a2c5d')", connection);
            }

            @Override // p000.k85
            public void dropAllTables(v95 connection) {
                connection.getClass();
                xe4.m20870i("DROP TABLE IF EXISTS `transcription_history`", connection);
                xe4.m20870i("DROP TABLE IF EXISTS `dictionary_words`", connection);
                xe4.m20870i("DROP TABLE IF EXISTS `personalization_styles`", connection);
            }

            @Override // p000.k85
            public void onCreate(v95 connection) {
                connection.getClass();
            }

            @Override // p000.k85
            public void onOpen(v95 connection) {
                connection.getClass();
                TranscriptionDatabase_Impl.this.internalInitInvalidationTracker(connection);
            }

            @Override // p000.k85
            public void onPostMigrate(v95 connection) {
                connection.getClass();
            }

            @Override // p000.k85
            public void onPreMigrate(v95 connection) {
                connection.getClass();
                AbstractC0598a.m1996a(connection);
            }

            @Override // p000.k85
            public j85 onValidateSchema(v95 connection) {
                connection.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(DiagnosticsEntry.ID_KEY, new b26(DiagnosticsEntry.ID_KEY, "TEXT", true, 1, null, 1));
                linkedHashMap.put("startDate", new b26("startDate", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("endDate", new b26("endDate", "INTEGER", false, 0, null, 1));
                linkedHashMap.put("audioDurationSeconds", new b26("audioDurationSeconds", "REAL", false, 0, null, 1));
                linkedHashMap.put("asrText", new b26("asrText", "TEXT", false, 0, null, 1));
                linkedHashMap.put("llmText", new b26("llmText", "TEXT", false, 0, null, 1));
                linkedHashMap.put("transcriptionText", new b26("transcriptionText", "TEXT", false, 0, null, 1));
                linkedHashMap.put("detectedLanguage", new b26("detectedLanguage", "TEXT", false, 0, null, 1));
                linkedHashMap.put("audioFileName", new b26("audioFileName", "TEXT", false, 0, null, 1));
                linkedHashMap.put("appBundleId", new b26("appBundleId", "TEXT", false, 0, null, 1));
                linkedHashMap.put("status", new b26("status", "TEXT", false, 0, null, 1));
                linkedHashMap.put("errorMessage", new b26("errorMessage", "TEXT", false, 0, null, 1));
                linkedHashMap.put("fallbackReason", new b26("fallbackReason", "TEXT", false, 0, null, 1));
                linkedHashMap.put("fallbackErrorMessage", new b26("fallbackErrorMessage", "TEXT", false, 0, null, 1));
                linkedHashMap.put("createdAt", new b26("createdAt", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("needsUploading", new b26("needsUploading", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("uploadAttempts", new b26("uploadAttempts", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("serverFinalizedText", new b26("serverFinalizedText", "TEXT", false, 0, null, 1));
                linkedHashMap.put("transcriptOrigin", new b26("transcriptOrigin", "TEXT", false, 0, null, 1));
                linkedHashMap.put("calledExternalAsr", new b26("calledExternalAsr", "INTEGER", false, 0, null, 1));
                linkedHashMap.put("numWordsCorrected", new b26("numWordsCorrected", "INTEGER", false, 0, null, 1));
                linkedHashMap.put("numDictionaryReplacements", new b26("numDictionaryReplacements", "INTEGER", false, 0, null, 1));
                e26 e26Var = new e26("transcription_history", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                e26 m20010D = vb4.m20010D("transcription_history", connection);
                if (!e26Var.equals(m20010D)) {
                    return new j85(false, "transcription_history(com.wispr.data.transcription.TranscriptionHistoryEntity).\n Expected:\n" + e26Var + "\n Found:\n" + m20010D);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put(DiagnosticsEntry.ID_KEY, new b26(DiagnosticsEntry.ID_KEY, "TEXT", true, 1, null, 1));
                linkedHashMap2.put("word", new b26("word", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("replacement", new b26("replacement", "TEXT", false, 0, null, 1));
                linkedHashMap2.put("teamDictionaryId", new b26("teamDictionaryId", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("isManual", new b26("isManual", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("source", new b26("source", "TEXT", false, 0, null, 1));
                linkedHashMap2.put("isDeleted", new b26("isDeleted", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("isSnippet", new b26("isSnippet", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("createdAt", new b26("createdAt", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("modifiedAt", new b26("modifiedAt", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("lastUsed", new b26("lastUsed", "INTEGER", false, 0, null, 1));
                linkedHashMap2.put("frequencyUsed", new b26("frequencyUsed", "INTEGER", true, 0, null, 1));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new d26("index_dictionary_words_teamDictionaryId", false, C3245a.m14794c("teamDictionaryId"), C3245a.m14794c("ASC")));
                e26 e26Var2 = new e26("dictionary_words", linkedHashMap2, linkedHashSet, linkedHashSet2);
                e26 m20010D2 = vb4.m20010D("dictionary_words", connection);
                if (!e26Var2.equals(m20010D2)) {
                    return new j85(false, "dictionary_words(com.wispr.data.dictionary.DictionaryWordEntity).\n Expected:\n" + e26Var2 + "\n Found:\n" + m20010D2);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("category", new b26("category", "TEXT", true, 1, null, 1));
                linkedHashMap3.put(DashboardContractKt.TAB_STYLE, new b26(DashboardContractKt.TAB_STYLE, "TEXT", true, 0, null, 1));
                linkedHashMap3.put("modifiedAt", new b26("modifiedAt", "INTEGER", true, 0, null, 1));
                linkedHashMap3.put("pendingSync", new b26("pendingSync", "INTEGER", true, 0, "1", 1));
                e26 e26Var3 = new e26("personalization_styles", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
                e26 m20010D3 = vb4.m20010D("personalization_styles", connection);
                if (e26Var3.equals(m20010D3)) {
                    return new j85(true, null);
                }
                return new j85(false, "personalization_styles(com.wispr.data.styles.StyleEntity).\n Expected:\n" + e26Var3 + "\n Found:\n" + m20010D3);
            }
        };
    }

    @Override // com.wispr.data.p007db.TranscriptionDatabase
    public DictionaryWordDao dictionaryWordDao() {
        return (DictionaryWordDao) this._dictionaryWordDao.getF27288d();
    }

    @Override // androidx.room.RoomDatabase
    public Set<nz2> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.RoomDatabase
    public Map<nz2, List<nz2>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g35 g35Var = f35.f17688a;
        linkedHashMap.put(g35Var.getOrCreateKotlinClass(TranscriptionHistoryDao.class), TranscriptionHistoryDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(g35Var.getOrCreateKotlinClass(DictionaryWordDao.class), DictionaryWordDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(g35Var.getOrCreateKotlinClass(SnippetsDao.class), SnippetsDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(g35Var.getOrCreateKotlinClass(StyleDao.class), StyleDao_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }

    @Override // com.wispr.data.p007db.TranscriptionDatabase
    public SnippetsDao snippetsDao() {
        return (SnippetsDao) this._snippetsDao.getF27288d();
    }

    @Override // com.wispr.data.p007db.TranscriptionDatabase
    public StyleDao styleDao() {
        return (StyleDao) this._styleDao.getF27288d();
    }

    @Override // com.wispr.data.p007db.TranscriptionDatabase
    public TranscriptionHistoryDao transcriptionHistoryDao() {
        return (TranscriptionHistoryDao) this._transcriptionHistoryDao.getF27288d();
    }
}
