
// ===== FILE: com/wispr/data/snippets/SnippetFilter.java =====
package com.wispr.data.snippets;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/data/snippets/SnippetFilter;", "", "<init>", "(Ljava/lang/String;I)V", "All", "Personal", "SharedWithTeam", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SnippetFilter {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ SnippetFilter[] $VALUES;
    public static final SnippetFilter All = new SnippetFilter("All", 0);
    public static final SnippetFilter Personal = new SnippetFilter("Personal", 1);
    public static final SnippetFilter SharedWithTeam = new SnippetFilter("SharedWithTeam", 2);

    private static final /* synthetic */ SnippetFilter[] $values() {
        return new SnippetFilter[]{All, Personal, SharedWithTeam};
    }

    static {
        SnippetFilter[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private SnippetFilter(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static SnippetFilter valueOf(String str) {
        return (SnippetFilter) Enum.valueOf(SnippetFilter.class, str);
    }

    public static SnippetFilter[] values() {
        return (SnippetFilter[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetSyncException.java =====
package com.wispr.data.snippets;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/data/snippets/SnippetSyncException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SnippetSyncException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetSyncException(String str) {
        super(str);
        str.getClass();
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetValidationError.java =====
package com.wispr.data.snippets;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/data/snippets/SnippetValidationError;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "TooLong", "AlreadyExists", "ExistsAsDictionaryWord", "ExpansionEmpty", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SnippetValidationError {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ SnippetValidationError[] $VALUES;
    public static final SnippetValidationError Empty = new SnippetValidationError("Empty", 0);
    public static final SnippetValidationError TooLong = new SnippetValidationError("TooLong", 1);
    public static final SnippetValidationError AlreadyExists = new SnippetValidationError("AlreadyExists", 2);
    public static final SnippetValidationError ExistsAsDictionaryWord = new SnippetValidationError("ExistsAsDictionaryWord", 3);
    public static final SnippetValidationError ExpansionEmpty = new SnippetValidationError("ExpansionEmpty", 4);

    private static final /* synthetic */ SnippetValidationError[] $values() {
        return new SnippetValidationError[]{Empty, TooLong, AlreadyExists, ExistsAsDictionaryWord, ExpansionEmpty};
    }

    static {
        SnippetValidationError[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private SnippetValidationError(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static SnippetValidationError valueOf(String str) {
        return (SnippetValidationError) Enum.valueOf(SnippetValidationError.class, str);
    }

    public static SnippetValidationError[] values() {
        return (SnippetValidationError[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsDao$replaceAllSnippets$1.java =====
package com.wispr.data.snippets;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsDao", m19201f = "SnippetsDao.kt", m19202l = {164, 165, 166}, m19203m = "replaceAllSnippets$suspendImpl", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsDao$replaceAllSnippets$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsDao this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsDao$replaceAllSnippets$1(SnippetsDao snippetsDao, nv0<? super SnippetsDao$replaceAllSnippets$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsDao;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SnippetsDao.replaceAllSnippets$suspendImpl(this.this$0, null, this);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsDao.java =====
package com.wispr.data.snippets;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.dictionary.DictionaryWordEntity;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.Flow;
import p000.nv0;
import p000.ra0;
import p000.ts3;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\nJ#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\f\u001a\u00020\u0007H'¢\u0006\u0004\b\r\u0010\nJ-\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0010\u0010\u000fJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0016\u0010\u0012J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0019\u0010\u0012J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004H§@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001f\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0004\b\u001f\u0010 J\"\u0010#\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\"\u001a\u00020!H§@¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0007H§@¢\u0006\u0004\b%\u0010\u0012J2\u0010(\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010'\u001a\u00020!H§@¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u001bH§@¢\u0006\u0004\b*\u0010\u0014J\u0010\u0010,\u001a\u00020+H§@¢\u0006\u0004\b,\u0010\u0014J\u001e\u0010-\u001a\u00020+2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0097@¢\u0006\u0004\b-\u0010 ¨\u0006.À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/snippets/SnippetsDao;", "", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "observeAll", "()Lkotlinx/coroutines/flow/Flow;", "", "emptyUuid", "observePersonal", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "observeTeam", "query", "searchAll", "searchPersonal", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "searchTeam", "getTeamSnippets", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "getAllSnippetsWithReplacement", "(Lnv0;)Ljava/lang/Object;", DiagnosticsEntry.ID_KEY, "getById", "word", "", "existsByWord", "entity", "", "insert", "(Lcom/wispr/data/dictionary/DictionaryWordEntity;Lnv0;)Ljava/lang/Object;", "entities", "insertAllSafe", "(Ljava/util/List;Lnv0;)Ljava/lang/Object;", "", "now", "markDeleted", "(Ljava/lang/String;JLnv0;)Ljava/lang/Object;", "deleteById", "replacement", "modifiedAt", "updateSnippet", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLnv0;)Ljava/lang/Object;", "deleteAllSnippets", "", "countAllIncludingDeleted", "replaceAllSnippets", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface SnippetsDao {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        public static Object replaceAllSnippets(SnippetsDao snippetsDao, List<DictionaryWordEntity> list, nv0<? super Integer> nv0Var) {
            return SnippetsDao.super.replaceAllSnippets(list, nv0Var);
        }
    }

    static /* synthetic */ Object getTeamSnippets$default(SnippetsDao snippetsDao, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getTeamSnippets");
            return null;
        }
        if ((i & 1) != 0) {
            str = DictionaryWordEntity.EMPTY_UUID;
        }
        return snippetsDao.getTeamSnippets(str, nv0Var);
    }

    static /* synthetic */ Object markDeleted$default(SnippetsDao snippetsDao, String str, long j, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: markDeleted");
            return null;
        }
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return snippetsDao.markDeleted(str, j, nv0Var);
    }

    static /* synthetic */ Flow observePersonal$default(SnippetsDao snippetsDao, String str, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: observePersonal");
            return null;
        }
        if ((i & 1) != 0) {
            str = DictionaryWordEntity.EMPTY_UUID;
        }
        return snippetsDao.observePersonal(str);
    }

    static /* synthetic */ Flow observeTeam$default(SnippetsDao snippetsDao, String str, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: observeTeam");
            return null;
        }
        if ((i & 1) != 0) {
            str = DictionaryWordEntity.EMPTY_UUID;
        }
        return snippetsDao.observeTeam(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
    
        if (r10 != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
    
        if (r8.deleteAllSnippets(r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Object replaceAllSnippets$suspendImpl(SnippetsDao snippetsDao, List<DictionaryWordEntity> list, nv0<? super Integer> nv0Var) {
        SnippetsDao$replaceAllSnippets$1 snippetsDao$replaceAllSnippets$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        SnippetsDao snippetsDao2;
        List<DictionaryWordEntity> list2;
        if (nv0Var instanceof SnippetsDao$replaceAllSnippets$1) {
            snippetsDao$replaceAllSnippets$1 = (SnippetsDao$replaceAllSnippets$1) nv0Var;
            int i2 = snippetsDao$replaceAllSnippets$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsDao$replaceAllSnippets$1.label = i2 - Integer.MIN_VALUE;
                Object obj = snippetsDao$replaceAllSnippets$1.result;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsDao$replaceAllSnippets$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    snippetsDao$replaceAllSnippets$1.L$0 = snippetsDao;
                    snippetsDao$replaceAllSnippets$1.L$1 = list;
                    snippetsDao$replaceAllSnippets$1.label = 1;
                } else if (i == 1) {
                    list = (List) snippetsDao$replaceAllSnippets$1.L$1;
                    snippetsDao = (SnippetsDao) snippetsDao$replaceAllSnippets$1.L$0;
                    AbstractC3244b.m14748b(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        list2 = (List) snippetsDao$replaceAllSnippets$1.L$1;
                        AbstractC3244b.m14748b(obj);
                        return new Integer(list2.size() - ((Number) obj).intValue());
                    }
                    list2 = (List) snippetsDao$replaceAllSnippets$1.L$1;
                    snippetsDao2 = (SnippetsDao) snippetsDao$replaceAllSnippets$1.L$0;
                    AbstractC3244b.m14748b(obj);
                    snippetsDao$replaceAllSnippets$1.L$0 = null;
                    snippetsDao$replaceAllSnippets$1.L$1 = list2;
                    snippetsDao$replaceAllSnippets$1.label = 3;
                    obj = snippetsDao2.countAllIncludingDeleted(snippetsDao$replaceAllSnippets$1);
                }
                snippetsDao$replaceAllSnippets$1.L$0 = snippetsDao;
                snippetsDao$replaceAllSnippets$1.L$1 = list;
                snippetsDao$replaceAllSnippets$1.label = 2;
                if (snippetsDao.insertAllSafe(list, snippetsDao$replaceAllSnippets$1) != coroutineSingletons) {
                    List<DictionaryWordEntity> list3 = list;
                    snippetsDao2 = snippetsDao;
                    list2 = list3;
                    snippetsDao$replaceAllSnippets$1.L$0 = null;
                    snippetsDao$replaceAllSnippets$1.L$1 = list2;
                    snippetsDao$replaceAllSnippets$1.label = 3;
                    obj = snippetsDao2.countAllIncludingDeleted(snippetsDao$replaceAllSnippets$1);
                }
                return coroutineSingletons;
            }
        }
        snippetsDao$replaceAllSnippets$1 = new SnippetsDao$replaceAllSnippets$1(snippetsDao, nv0Var);
        Object obj2 = snippetsDao$replaceAllSnippets$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = snippetsDao$replaceAllSnippets$1.label;
        if (i != 0) {
        }
        snippetsDao$replaceAllSnippets$1.L$0 = snippetsDao;
        snippetsDao$replaceAllSnippets$1.L$1 = list;
        snippetsDao$replaceAllSnippets$1.label = 2;
        if (snippetsDao.insertAllSafe(list, snippetsDao$replaceAllSnippets$1) != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    static /* synthetic */ Flow searchPersonal$default(SnippetsDao snippetsDao, String str, String str2, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: searchPersonal");
            return null;
        }
        if ((i & 2) != 0) {
            str2 = DictionaryWordEntity.EMPTY_UUID;
        }
        return snippetsDao.searchPersonal(str, str2);
    }

    static /* synthetic */ Flow searchTeam$default(SnippetsDao snippetsDao, String str, String str2, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: searchTeam");
            return null;
        }
        if ((i & 2) != 0) {
            str2 = DictionaryWordEntity.EMPTY_UUID;
        }
        return snippetsDao.searchTeam(str, str2);
    }

    Object countAllIncludingDeleted(nv0<? super Integer> nv0Var);

    Object deleteAllSnippets(nv0<? super Unit> nv0Var);

    Object deleteById(String str, nv0<? super Unit> nv0Var);

    Object existsByWord(String str, nv0<? super Boolean> nv0Var);

    Object getAllSnippetsWithReplacement(nv0<? super List<DictionaryWordEntity>> nv0Var);

    Object getById(String str, nv0<? super DictionaryWordEntity> nv0Var);

    Object getTeamSnippets(String str, nv0<? super List<DictionaryWordEntity>> nv0Var);

    Object insert(DictionaryWordEntity dictionaryWordEntity, nv0<? super Unit> nv0Var);

    Object insertAllSafe(List<DictionaryWordEntity> list, nv0<? super Unit> nv0Var);

    Object markDeleted(String str, long j, nv0<? super Unit> nv0Var);

    Flow<List<DictionaryWordEntity>> observeAll();

    Flow<List<DictionaryWordEntity>> observePersonal(String emptyUuid);

    Flow<List<DictionaryWordEntity>> observeTeam(String emptyUuid);

    default Object replaceAllSnippets(List<DictionaryWordEntity> list, nv0<? super Integer> nv0Var) {
        return replaceAllSnippets$suspendImpl(this, list, nv0Var);
    }

    Flow<List<DictionaryWordEntity>> searchAll(String query);

    Flow<List<DictionaryWordEntity>> searchPersonal(String query, String emptyUuid);

    Flow<List<DictionaryWordEntity>> searchTeam(String query, String emptyUuid);

    Object updateSnippet(String str, String str2, String str3, long j, nv0<? super Unit> nv0Var);
}

// ===== FILE: com/wispr/data/snippets/SnippetsDao_Impl$replaceAllSnippets$2.java =====
package com.wispr.data.snippets;

import com.wispr.data.dictionary.DictionaryWordEntity;
import flow_api.p014v1.LanguageOuterClass;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsDao_Impl$replaceAllSnippets$2", m19201f = "SnippetsDao_Impl.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_TURKMEN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsDao_Impl$replaceAllSnippets$2 extends SuspendLambda implements Function1<nv0<? super Integer>, Object> {
    final /* synthetic */ List<DictionaryWordEntity> $entities;
    int label;
    final /* synthetic */ SnippetsDao_Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsDao_Impl$replaceAllSnippets$2(SnippetsDao_Impl snippetsDao_Impl, List<DictionaryWordEntity> list, nv0<? super SnippetsDao_Impl$replaceAllSnippets$2> nv0Var) {
        super(1, nv0Var);
        this.this$0 = snippetsDao_Impl;
        this.$entities = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new SnippetsDao_Impl$replaceAllSnippets$2(this.this$0, this.$entities, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Integer> nv0Var) {
        return ((SnippetsDao_Impl$replaceAllSnippets$2) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object replaceAllSnippets;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        SnippetsDao_Impl snippetsDao_Impl = this.this$0;
        List<DictionaryWordEntity> list = this.$entities;
        this.label = 1;
        replaceAllSnippets = super/*com.wispr.data.snippets.SnippetsDao*/.replaceAllSnippets(list, this);
        return replaceAllSnippets == coroutineSingletons ? coroutineSingletons : replaceAllSnippets;
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsDao_Impl.java =====
package com.wispr.data.snippets;

import androidx.room.RoomDatabase;
import androidx.room.util.AbstractC0598a;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.dictionary.DictionaryWordEntity;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.flow.Flow;
import p000.db7;
import p000.ea5;
import p000.im1;
import p000.nf4;
import p000.nv0;
import p000.nz2;
import p000.qc1;
import p000.rc1;
import p000.ri5;
import p000.sc1;
import p000.v95;
import p000.vd3;
import p000.wj5;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 62\u00020\u0001:\u00016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@¢\u0006\u0004\b\u0010\u0010\u000eJ\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J#\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u00112\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J+\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u00112\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u00112\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b#\u0010\u001fJ\u0018\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b&\u0010\u001fJ\u0010\u0010'\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b'\u0010!J \u0010*\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010)\u001a\u00020(H\u0096@¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b,\u0010\u001fJ2\u0010/\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00142\b\u0010-\u001a\u0004\u0018\u00010\u00142\u0006\u0010.\u001a\u00020(H\u0096@¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\bH\u0096@¢\u0006\u0004\b1\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0006038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, m14736d2 = {"Lcom/wispr/data/snippets/SnippetsDao_Impl;", "Lcom/wispr/data/snippets/SnippetsDao;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "entity", "", "insert", "(Lcom/wispr/data/dictionary/DictionaryWordEntity;Lnv0;)Ljava/lang/Object;", "", "entities", "insertAllSafe", "(Ljava/util/List;Lnv0;)Ljava/lang/Object;", "", "replaceAllSnippets", "Lkotlinx/coroutines/flow/Flow;", "observeAll", "()Lkotlinx/coroutines/flow/Flow;", "", "emptyUuid", "observePersonal", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "observeTeam", "query", "searchAll", "searchPersonal", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "searchTeam", "getTeamSnippets", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "getAllSnippetsWithReplacement", "(Lnv0;)Ljava/lang/Object;", DiagnosticsEntry.ID_KEY, "getById", "word", "", "existsByWord", "countAllIncludingDeleted", "", "now", "markDeleted", "(Ljava/lang/String;JLnv0;)Ljava/lang/Object;", "deleteById", "replacement", "modifiedAt", "updateSnippet", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLnv0;)Ljava/lang/Object;", "deleteAllSnippets", "Landroidx/room/RoomDatabase;", "Lim1;", "__insertAdapterOfDictionaryWordEntity", "Lim1;", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SnippetsDao_Impl implements SnippetsDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final RoomDatabase __db;
    private final im1 __insertAdapterOfDictionaryWordEntity;

    public SnippetsDao_Impl(RoomDatabase roomDatabase) {
        roomDatabase.getClass();
        this.__db = roomDatabase;
        this.__insertAdapterOfDictionaryWordEntity = new im1() { // from class: com.wispr.data.snippets.SnippetsDao_Impl.1
            @Override // p000.im1
            public void bind(ea5 statement, DictionaryWordEntity entity) {
                statement.getClass();
                entity.getClass();
                statement.mo9929y(1, entity.getId());
                statement.mo9929y(2, entity.getWord());
                String replacement = entity.getReplacement();
                if (replacement == null) {
                    statement.mo9927m(3);
                } else {
                    statement.mo9929y(3, replacement);
                }
                statement.mo9929y(4, entity.getTeamDictionaryId());
                statement.mo9925k(5, entity.isManual() ? 1L : 0L);
                String source = entity.getSource();
                if (source == null) {
                    statement.mo9927m(6);
                } else {
                    statement.mo9929y(6, source);
                }
                statement.mo9925k(7, entity.isDeleted() ? 1L : 0L);
                statement.mo9925k(8, entity.isSnippet() ? 1L : 0L);
                statement.mo9925k(9, entity.getCreatedAt());
                statement.mo9925k(10, entity.getModifiedAt());
                Long lastUsed = entity.getLastUsed();
                if (lastUsed == null) {
                    statement.mo9927m(11);
                } else {
                    statement.mo9925k(11, lastUsed.longValue());
                }
                statement.mo9925k(12, entity.getFrequencyUsed());
            }

            @Override // p000.im1
            public String createQuery() {
                return "INSERT OR IGNORE INTO `dictionary_words` (`id`,`word`,`replacement`,`teamDictionaryId`,`isManual`,`source`,`isDeleted`,`isSnippet`,`createdAt`,`modifiedAt`,`lastUsed`,`frequencyUsed`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int countAllIncludingDeleted$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            return mo12482D0.mo9923A0() ? (int) mo12482D0.getLong(0) : 0;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteAllSnippets$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteById$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean existsByWord$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            boolean z = false;
            if (mo12482D0.mo9923A0()) {
                z = ((int) mo12482D0.getLong(0)) != 0;
            }
            return z;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAllSnippetsWithReplacement$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                String mo9928n0 = mo12482D0.mo9928n0(m16958m);
                String mo9928n02 = mo12482D0.mo9928n0(m16958m2);
                int i = m16958m2;
                int i2 = m16958m3;
                int i3 = m16958m4;
                arrayList.add(new DictionaryWordEntity(mo9928n0, mo9928n02, mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m3 = i2;
                m16958m4 = i3;
                m16958m2 = i;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DictionaryWordEntity getById$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            DictionaryWordEntity dictionaryWordEntity = null;
            if (mo12482D0.mo9923A0()) {
                dictionaryWordEntity = new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12));
            }
            return dictionaryWordEntity;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getTeamSnippets$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i = m16958m;
                int i2 = m16958m2;
                int i3 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m = i;
                m16958m2 = i2;
                m16958m3 = i3;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$0(SnippetsDao_Impl snippetsDao_Impl, DictionaryWordEntity dictionaryWordEntity, v95 v95Var) {
        v95Var.getClass();
        snippetsDao_Impl.__insertAdapterOfDictionaryWordEntity.insert(v95Var, dictionaryWordEntity);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertAllSafe$lambda$0(SnippetsDao_Impl snippetsDao_Impl, List list, v95 v95Var) {
        v95Var.getClass();
        snippetsDao_Impl.__insertAdapterOfDictionaryWordEntity.insert(v95Var, (Iterable<Object>) list);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit markDeleted$lambda$0(String str, long j, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9925k(1, j);
            mo12482D0.mo9929y(2, str2);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List observeAll$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                String mo9928n0 = mo12482D0.mo9928n0(m16958m);
                String mo9928n02 = mo12482D0.mo9928n0(m16958m2);
                int i = m16958m2;
                int i2 = m16958m3;
                int i3 = m16958m4;
                arrayList.add(new DictionaryWordEntity(mo9928n0, mo9928n02, mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m3 = i2;
                m16958m4 = i3;
                m16958m2 = i;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List observePersonal$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i = m16958m;
                int i2 = m16958m2;
                int i3 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m = i;
                m16958m2 = i2;
                m16958m3 = i3;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List observeTeam$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i = m16958m;
                int i2 = m16958m2;
                int i3 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m = i;
                m16958m2 = i2;
                m16958m3 = i3;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List searchAll$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            mo12482D0.mo9929y(2, str2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i = m16958m2;
                int i2 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m2 = i;
                m16958m3 = i2;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List searchPersonal$lambda$0(String str, String str2, String str3, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            mo12482D0.mo9929y(2, str3);
            mo12482D0.mo9929y(3, str3);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i = m16958m2;
                int i2 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m2 = i;
                m16958m3 = i2;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List searchTeam$lambda$0(String str, String str2, String str3, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            mo12482D0.mo9929y(2, str3);
            mo12482D0.mo9929y(3, str3);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i = m16958m2;
                int i2 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m2 = i;
                m16958m3 = i2;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateSnippet$lambda$0(String str, String str2, String str3, long j, String str4, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            if (str3 == null) {
                mo12482D0.mo9927m(2);
            } else {
                mo12482D0.mo9929y(2, str3);
            }
            mo12482D0.mo9925k(3, j);
            mo12482D0.mo9929y(4, str4);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Object countAllIncludingDeleted(nv0<? super Integer> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        wj5 wj5Var = new wj5(17);
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, wj5Var, true, false);
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Object deleteAllSnippets(nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        wj5 wj5Var = new wj5(20);
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, wj5Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Object deleteById(String str, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        ri5 ri5Var = new ri5(7);
        ri5Var.f36535e = str;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, ri5Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Object existsByWord(String str, nv0<? super Boolean> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        ri5 ri5Var = new ri5(4);
        ri5Var.f36535e = str;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, ri5Var, true, false);
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Object getAllSnippetsWithReplacement(nv0<? super List<DictionaryWordEntity>> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        wj5 wj5Var = new wj5(18);
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, wj5Var, true, false);
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Object getById(String str, nv0<? super DictionaryWordEntity> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        ri5 ri5Var = new ri5(5);
        ri5Var.f36535e = str;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, ri5Var, true, false);
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Object getTeamSnippets(String str, nv0<? super List<DictionaryWordEntity>> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        ri5 ri5Var = new ri5(1);
        ri5Var.f36535e = str;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, ri5Var, true, false);
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Object insert(DictionaryWordEntity dictionaryWordEntity, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        vd3 vd3Var = new vd3(25);
        vd3Var.f40299e = this;
        vd3Var.f40300i = dictionaryWordEntity;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, vd3Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Object insertAllSafe(List<DictionaryWordEntity> list, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        vd3 vd3Var = new vd3(24);
        vd3Var.f40299e = this;
        vd3Var.f40300i = list;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, vd3Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Object markDeleted(String str, long j, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        rc1 rc1Var = new rc1(2);
        rc1Var.f36330e = j;
        rc1Var.f36331i = str;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, rc1Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Flow<List<DictionaryWordEntity>> observeAll() {
        wj5 wj5Var = new wj5(19);
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"dictionary_words"}, wj5Var);
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Flow<List<DictionaryWordEntity>> observePersonal(String emptyUuid) {
        emptyUuid.getClass();
        ri5 ri5Var = new ri5(3);
        ri5Var.f36535e = emptyUuid;
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"dictionary_words"}, ri5Var);
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Flow<List<DictionaryWordEntity>> observeTeam(String emptyUuid) {
        emptyUuid.getClass();
        ri5 ri5Var = new ri5(2);
        ri5Var.f36535e = emptyUuid;
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"dictionary_words"}, ri5Var);
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Object replaceAllSnippets(List<DictionaryWordEntity> list, nv0<? super Integer> nv0Var) {
        return AbstractC0598a.m1999d(nv0Var, this.__db, new SnippetsDao_Impl$replaceAllSnippets$2(this, list, null));
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Flow<List<DictionaryWordEntity>> searchAll(String query) {
        query.getClass();
        ri5 ri5Var = new ri5(6);
        ri5Var.f36535e = query;
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"dictionary_words"}, ri5Var);
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Flow<List<DictionaryWordEntity>> searchPersonal(String query, String emptyUuid) {
        query.getClass();
        emptyUuid.getClass();
        qc1 qc1Var = new qc1(2);
        qc1Var.f35412e = emptyUuid;
        qc1Var.f35413i = query;
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"dictionary_words"}, qc1Var);
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Flow<List<DictionaryWordEntity>> searchTeam(String query, String emptyUuid) {
        query.getClass();
        emptyUuid.getClass();
        qc1 qc1Var = new qc1(3);
        qc1Var.f35412e = emptyUuid;
        qc1Var.f35413i = query;
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"dictionary_words"}, qc1Var);
    }

    @Override // com.wispr.data.snippets.SnippetsDao
    public Object updateSnippet(String str, String str2, String str3, long j, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        sc1 sc1Var = new sc1(1);
        sc1Var.f37445e = str2;
        sc1Var.f37446i = str3;
        sc1Var.f37447v = j;
        sc1Var.f37448w = str;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, sc1Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/snippets/SnippetsDao_Impl$Companion;", "", "<init>", "()V", "", "Lnz2;", "getRequiredConverters", "()Ljava/util/List;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<nz2> getRequiredConverters() {
            return EmptyList.f27311d;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsInteractor$addSnippet$1.java =====
package com.wispr.data.snippets;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsInteractor", m19201f = "SnippetsInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_ALBANIAN_VALUE}, m19203m = "addSnippet-0E7RQCE", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsInteractor$addSnippet$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsInteractor$addSnippet$1(SnippetsInteractor snippetsInteractor, nv0<? super SnippetsInteractor$addSnippet$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22686addSnippet0E7RQCE = this.this$0.m22686addSnippet0E7RQCE(null, null, this);
        return m22686addSnippet0E7RQCE == CoroutineSingletons.f27361d ? m22686addSnippet0E7RQCE : Result.m14742a(m22686addSnippet0E7RQCE);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsInteractor$deleteSnippet$1.java =====
package com.wispr.data.snippets;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsInteractor", m19201f = "SnippetsInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SINHALA_VALUE}, m19203m = "deleteSnippet-gIAlu-s", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsInteractor$deleteSnippet$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsInteractor$deleteSnippet$1(SnippetsInteractor snippetsInteractor, nv0<? super SnippetsInteractor$deleteSnippet$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22687deleteSnippetgIAlus = this.this$0.m22687deleteSnippetgIAlus(null, this);
        return m22687deleteSnippetgIAlus == CoroutineSingletons.f27361d ? m22687deleteSnippetgIAlus : Result.m14742a(m22687deleteSnippetgIAlus);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsInteractor$syncFromBackend$1.java =====
package com.wispr.data.snippets;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsInteractor", m19201f = "SnippetsInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MONGOLIAN_VALUE}, m19203m = "syncFromBackend-IoAF18A", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsInteractor$syncFromBackend$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsInteractor$syncFromBackend$1(SnippetsInteractor snippetsInteractor, nv0<? super SnippetsInteractor$syncFromBackend$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22688syncFromBackendIoAF18A = this.this$0.m22688syncFromBackendIoAF18A(this);
        return m22688syncFromBackendIoAF18A == CoroutineSingletons.f27361d ? m22688syncFromBackendIoAF18A : Result.m14742a(m22688syncFromBackendIoAF18A);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsInteractor$updateSnippet$1.java =====
package com.wispr.data.snippets;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsInteractor", m19201f = "SnippetsInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MARATHI_VALUE}, m19203m = "updateSnippet-BWLJW6A", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsInteractor$updateSnippet$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsInteractor$updateSnippet$1(SnippetsInteractor snippetsInteractor, nv0<? super SnippetsInteractor$updateSnippet$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22689updateSnippetBWLJW6A = this.this$0.m22689updateSnippetBWLJW6A(null, null, null, this);
        return m22689updateSnippetBWLJW6A == CoroutineSingletons.f27361d ? m22689updateSnippetBWLJW6A : Result.m14742a(m22689updateSnippetBWLJW6A);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsInteractor$validateSnippet$1.java =====
package com.wispr.data.snippets;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsInteractor", m19201f = "SnippetsInteractor.kt", m19202l = {48, LanguageOuterClass.Language.LANGUAGE_KANNADA_VALUE}, m19203m = "validateSnippet", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsInteractor$validateSnippet$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsInteractor$validateSnippet$1(SnippetsInteractor snippetsInteractor, nv0<? super SnippetsInteractor$validateSnippet$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.validateSnippet(null, null, null, this);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsInteractor.java =====
package com.wispr.data.snippets;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.dictionary.DictionaryRepository;
import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.payment.interactor.PaymentInteractor;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J.\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0086@¢\u0006\u0004\b\u001e\u0010\u001bJ&\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0086@¢\u0006\u0004\b \u0010!J.\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010#\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0086@¢\u0006\u0004\b$\u0010\u0018J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010#\u001a\u00020\fH\u0086@¢\u0006\u0004\b&\u0010'J\u0018\u0010)\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\fH\u0086@¢\u0006\u0004\b)\u0010'J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086@¢\u0006\u0004\b*\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-¨\u0006."}, m14736d2 = {"Lcom/wispr/data/snippets/SnippetsInteractor;", "", "Lcom/wispr/data/snippets/SnippetsRepository;", "repository", "Lcom/wispr/data/dictionary/DictionaryRepository;", "dictionaryRepository", "Lcom/wispr/payment/interactor/PaymentInteractor;", "paymentInteractor", "<init>", "(Lcom/wispr/data/snippets/SnippetsRepository;Lcom/wispr/data/dictionary/DictionaryRepository;Lcom/wispr/payment/interactor/PaymentInteractor;)V", "Lcom/wispr/data/snippets/SnippetFilter;", "filter", "", "query", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "observeSnippets", "(Lcom/wispr/data/snippets/SnippetFilter;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "word", "expansion", "currentWord", "Lcom/wispr/data/snippets/SnippetValidationError;", "validateSnippet", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "", "isEnterpriseUser", "(Lnv0;)Ljava/lang/Object;", "Lkotlin/Result;", "", "syncFromBackend-IoAF18A", "syncFromBackend", "addSnippet-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "addSnippet", DiagnosticsEntry.ID_KEY, "updateSnippet-BWLJW6A", "updateSnippet", "deleteSnippet-gIAlu-s", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "deleteSnippet", "existsByWord", "getSnippetsForDictation", "Lcom/wispr/data/snippets/SnippetsRepository;", "Lcom/wispr/data/dictionary/DictionaryRepository;", "Lcom/wispr/payment/interactor/PaymentInteractor;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SnippetsInteractor {
    private final DictionaryRepository dictionaryRepository;
    private final PaymentInteractor paymentInteractor;
    private final SnippetsRepository repository;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SnippetFilter.values().length];
            try {
                iArr[SnippetFilter.All.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SnippetFilter.Personal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SnippetFilter.SharedWithTeam.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SnippetsInteractor(SnippetsRepository snippetsRepository, DictionaryRepository dictionaryRepository, PaymentInteractor paymentInteractor) {
        snippetsRepository.getClass();
        dictionaryRepository.getClass();
        paymentInteractor.getClass();
        this.repository = snippetsRepository;
        this.dictionaryRepository = dictionaryRepository;
        this.paymentInteractor = paymentInteractor;
    }

    public static /* synthetic */ Flow observeSnippets$default(SnippetsInteractor snippetsInteractor, SnippetFilter snippetFilter, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return snippetsInteractor.observeSnippets(snippetFilter, str);
    }

    public static /* synthetic */ Object validateSnippet$default(SnippetsInteractor snippetsInteractor, String str, String str2, String str3, nv0 nv0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return snippetsInteractor.validateSnippet(str, str2, str3, nv0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: addSnippet-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22686addSnippet0E7RQCE(String str, String str2, nv0<? super Result<DictionaryWordEntity>> nv0Var) {
        SnippetsInteractor$addSnippet$1 snippetsInteractor$addSnippet$1;
        int i;
        if (nv0Var instanceof SnippetsInteractor$addSnippet$1) {
            snippetsInteractor$addSnippet$1 = (SnippetsInteractor$addSnippet$1) nv0Var;
            int i2 = snippetsInteractor$addSnippet$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsInteractor$addSnippet$1.label = i2 - Integer.MIN_VALUE;
                Object obj = snippetsInteractor$addSnippet$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsInteractor$addSnippet$1.label;
                if (i == 0) {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return ((Result) obj).f27296d;
                }
                AbstractC3244b.m14748b(obj);
                SnippetsRepository snippetsRepository = this.repository;
                snippetsInteractor$addSnippet$1.L$0 = null;
                snippetsInteractor$addSnippet$1.L$1 = null;
                snippetsInteractor$addSnippet$1.label = 1;
                Object m22692addSnippet0E7RQCE = snippetsRepository.m22692addSnippet0E7RQCE(str, str2, snippetsInteractor$addSnippet$1);
                return m22692addSnippet0E7RQCE == coroutineSingletons ? coroutineSingletons : m22692addSnippet0E7RQCE;
            }
        }
        snippetsInteractor$addSnippet$1 = new SnippetsInteractor$addSnippet$1(this, nv0Var);
        Object obj2 = snippetsInteractor$addSnippet$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsInteractor$addSnippet$1.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: deleteSnippet-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22687deleteSnippetgIAlus(String str, nv0<? super Result<Unit>> nv0Var) {
        SnippetsInteractor$deleteSnippet$1 snippetsInteractor$deleteSnippet$1;
        int i;
        if (nv0Var instanceof SnippetsInteractor$deleteSnippet$1) {
            snippetsInteractor$deleteSnippet$1 = (SnippetsInteractor$deleteSnippet$1) nv0Var;
            int i2 = snippetsInteractor$deleteSnippet$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsInteractor$deleteSnippet$1.label = i2 - Integer.MIN_VALUE;
                Object obj = snippetsInteractor$deleteSnippet$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsInteractor$deleteSnippet$1.label;
                if (i == 0) {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return ((Result) obj).f27296d;
                }
                AbstractC3244b.m14748b(obj);
                SnippetsRepository snippetsRepository = this.repository;
                snippetsInteractor$deleteSnippet$1.L$0 = null;
                snippetsInteractor$deleteSnippet$1.label = 1;
                Object m22693deleteSnippetgIAlus = snippetsRepository.m22693deleteSnippetgIAlus(str, snippetsInteractor$deleteSnippet$1);
                return m22693deleteSnippetgIAlus == coroutineSingletons ? coroutineSingletons : m22693deleteSnippetgIAlus;
            }
        }
        snippetsInteractor$deleteSnippet$1 = new SnippetsInteractor$deleteSnippet$1(this, nv0Var);
        Object obj2 = snippetsInteractor$deleteSnippet$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsInteractor$deleteSnippet$1.label;
        if (i == 0) {
        }
    }

    public final Object existsByWord(String str, nv0<? super Boolean> nv0Var) {
        return this.repository.existsByWord(str, nv0Var);
    }

    public final Object getSnippetsForDictation(nv0<? super List<DictionaryWordEntity>> nv0Var) {
        return this.repository.getSnippetsForDictation(nv0Var);
    }

    public final Object isEnterpriseUser(nv0<? super Boolean> nv0Var) {
        return this.paymentInteractor.isEnterpriseUser(nv0Var);
    }

    public final Flow<List<DictionaryWordEntity>> observeSnippets(SnippetFilter filter, String query) {
        filter.getClass();
        query.getClass();
        String obj = StringsKt.m15189h0(query).toString();
        if (StringsKt.m15169N(obj)) {
            int i = WhenMappings.$EnumSwitchMapping$0[filter.ordinal()];
            if (i == 1) {
                return this.repository.observeAll();
            }
            if (i == 2) {
                return this.repository.observePersonal();
            }
            if (i == 3) {
                return this.repository.observeTeam();
            }
            ra0.m18540d();
            return null;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[filter.ordinal()];
        if (i2 == 1) {
            return this.repository.searchAll(obj);
        }
        if (i2 == 2) {
            return this.repository.searchPersonal(obj);
        }
        if (i2 == 3) {
            return this.repository.searchTeam(obj);
        }
        ra0.m18540d();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: syncFromBackend-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22688syncFromBackendIoAF18A(nv0<? super Result<Unit>> nv0Var) {
        SnippetsInteractor$syncFromBackend$1 snippetsInteractor$syncFromBackend$1;
        int i;
        if (nv0Var instanceof SnippetsInteractor$syncFromBackend$1) {
            snippetsInteractor$syncFromBackend$1 = (SnippetsInteractor$syncFromBackend$1) nv0Var;
            int i2 = snippetsInteractor$syncFromBackend$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsInteractor$syncFromBackend$1.label = i2 - Integer.MIN_VALUE;
                Object obj = snippetsInteractor$syncFromBackend$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsInteractor$syncFromBackend$1.label;
                if (i == 0) {
                    if (i == 1) {
                        AbstractC3244b.m14748b(obj);
                        return ((Result) obj).f27296d;
                    }
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                SnippetsRepository snippetsRepository = this.repository;
                snippetsInteractor$syncFromBackend$1.label = 1;
                Object m22694syncFromBackendIoAF18A = snippetsRepository.m22694syncFromBackendIoAF18A(snippetsInteractor$syncFromBackend$1);
                return m22694syncFromBackendIoAF18A == coroutineSingletons ? coroutineSingletons : m22694syncFromBackendIoAF18A;
            }
        }
        snippetsInteractor$syncFromBackend$1 = new SnippetsInteractor$syncFromBackend$1(this, nv0Var);
        Object obj2 = snippetsInteractor$syncFromBackend$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsInteractor$syncFromBackend$1.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: updateSnippet-BWLJW6A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22689updateSnippetBWLJW6A(String str, String str2, String str3, nv0<? super Result<Unit>> nv0Var) {
        SnippetsInteractor$updateSnippet$1 snippetsInteractor$updateSnippet$1;
        int i;
        if (nv0Var instanceof SnippetsInteractor$updateSnippet$1) {
            snippetsInteractor$updateSnippet$1 = (SnippetsInteractor$updateSnippet$1) nv0Var;
            int i2 = snippetsInteractor$updateSnippet$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsInteractor$updateSnippet$1.label = i2 - Integer.MIN_VALUE;
                Object obj = snippetsInteractor$updateSnippet$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsInteractor$updateSnippet$1.label;
                if (i == 0) {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return ((Result) obj).f27296d;
                }
                AbstractC3244b.m14748b(obj);
                SnippetsRepository snippetsRepository = this.repository;
                snippetsInteractor$updateSnippet$1.L$0 = null;
                snippetsInteractor$updateSnippet$1.L$1 = null;
                snippetsInteractor$updateSnippet$1.L$2 = null;
                snippetsInteractor$updateSnippet$1.label = 1;
                Object m22695updateSnippetBWLJW6A = snippetsRepository.m22695updateSnippetBWLJW6A(str, str2, str3, snippetsInteractor$updateSnippet$1);
                return m22695updateSnippetBWLJW6A == coroutineSingletons ? coroutineSingletons : m22695updateSnippetBWLJW6A;
            }
        }
        snippetsInteractor$updateSnippet$1 = new SnippetsInteractor$updateSnippet$1(this, nv0Var);
        Object obj2 = snippetsInteractor$updateSnippet$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsInteractor$updateSnippet$1.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00da, code lost:
    
        if (r11 == r1) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object validateSnippet(String str, String str2, String str3, nv0<? super SnippetValidationError> nv0Var) {
        SnippetsInteractor$validateSnippet$1 snippetsInteractor$validateSnippet$1;
        Object obj;
        int i;
        String obj2;
        int i2;
        String str4;
        int i3;
        if (nv0Var instanceof SnippetsInteractor$validateSnippet$1) {
            snippetsInteractor$validateSnippet$1 = (SnippetsInteractor$validateSnippet$1) nv0Var;
            int i4 = snippetsInteractor$validateSnippet$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                snippetsInteractor$validateSnippet$1.label = i4 - Integer.MIN_VALUE;
                obj = snippetsInteractor$validateSnippet$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsInteractor$validateSnippet$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    obj2 = StringsKt.m15189h0(str).toString();
                    String obj3 = StringsKt.m15189h0(str2).toString();
                    if (StringsKt.m15169N(obj2)) {
                        return SnippetValidationError.Empty;
                    }
                    if (obj2.length() > 60) {
                        return SnippetValidationError.TooLong;
                    }
                    if (StringsKt.m15169N(obj3)) {
                        return SnippetValidationError.ExpansionEmpty;
                    }
                    i2 = 0;
                    if (str3 != null && str3.equalsIgnoreCase(obj2)) {
                        i2 = 1;
                    }
                    if (i2 == 0) {
                        SnippetsRepository snippetsRepository = this.repository;
                        snippetsInteractor$validateSnippet$1.L$0 = null;
                        snippetsInteractor$validateSnippet$1.L$1 = null;
                        snippetsInteractor$validateSnippet$1.L$2 = null;
                        snippetsInteractor$validateSnippet$1.L$3 = obj2;
                        snippetsInteractor$validateSnippet$1.L$4 = null;
                        snippetsInteractor$validateSnippet$1.I$0 = i2;
                        snippetsInteractor$validateSnippet$1.label = 1;
                        obj = snippetsRepository.existsByWord(obj2, snippetsInteractor$validateSnippet$1);
                        if (obj != coroutineSingletons) {
                            int i5 = i2;
                            str4 = obj2;
                            i3 = i5;
                        }
                        return coroutineSingletons;
                    }
                    if (i2 == 0) {
                        DictionaryRepository dictionaryRepository = this.dictionaryRepository;
                        snippetsInteractor$validateSnippet$1.L$0 = null;
                        snippetsInteractor$validateSnippet$1.L$1 = null;
                        snippetsInteractor$validateSnippet$1.L$2 = null;
                        snippetsInteractor$validateSnippet$1.L$3 = null;
                        snippetsInteractor$validateSnippet$1.L$4 = null;
                        snippetsInteractor$validateSnippet$1.I$0 = i2;
                        snippetsInteractor$validateSnippet$1.label = 2;
                        obj = dictionaryRepository.existsByWord(obj2, snippetsInteractor$validateSnippet$1);
                    }
                    return null;
                }
                if (i != 1) {
                    if (i != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    if (((Boolean) obj).booleanValue()) {
                        return SnippetValidationError.ExistsAsDictionaryWord;
                    }
                    return null;
                }
                i3 = snippetsInteractor$validateSnippet$1.I$0;
                str4 = (String) snippetsInteractor$validateSnippet$1.L$3;
                AbstractC3244b.m14748b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    return SnippetValidationError.AlreadyExists;
                }
                String str5 = str4;
                i2 = i3;
                obj2 = str5;
                if (i2 == 0) {
                }
                return null;
            }
        }
        snippetsInteractor$validateSnippet$1 = new SnippetsInteractor$validateSnippet$1(this, nv0Var);
        obj = snippetsInteractor$validateSnippet$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsInteractor$validateSnippet$1.label;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsInteractor_Factory.java =====
package com.wispr.data.snippets;

import com.wispr.data.dictionary.DictionaryRepository;
import com.wispr.payment.interactor.PaymentInteractor;
import p000.xw4;

/* loaded from: classes2.dex */
public final class SnippetsInteractor_Factory implements xw4 {
    private final xw4 dictionaryRepositoryProvider;
    private final xw4 paymentInteractorProvider;
    private final xw4 repositoryProvider;

    private SnippetsInteractor_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        this.repositoryProvider = xw4Var;
        this.dictionaryRepositoryProvider = xw4Var2;
        this.paymentInteractorProvider = xw4Var3;
    }

    public static SnippetsInteractor_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        return new SnippetsInteractor_Factory(xw4Var, xw4Var2, xw4Var3);
    }

    public static SnippetsInteractor newInstance(SnippetsRepository snippetsRepository, DictionaryRepository dictionaryRepository, PaymentInteractor paymentInteractor) {
        return new SnippetsInteractor(snippetsRepository, dictionaryRepository, paymentInteractor);
    }

    @Override // p000.yw4
    public SnippetsInteractor get() {
        return newInstance((SnippetsRepository) this.repositoryProvider.get(), (DictionaryRepository) this.dictionaryRepositoryProvider.get(), (PaymentInteractor) this.paymentInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$1$1$emit$1.java =====
package com.wispr.data.snippets;

import com.wispr.data.snippets.SnippetsRepository;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository$1$1", m19201f = "SnippetsRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_BELARUSIAN_VALUE, LanguageOuterClass.Language.LANGUAGE_LAO_VALUE, LanguageOuterClass.Language.LANGUAGE_MALTESE_VALUE}, m19203m = "emit", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$1$1$emit$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsRepository.C17971.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SnippetsRepository$1$1$emit$1(SnippetsRepository.C17971.AnonymousClass1<? super T> anonymousClass1, nv0<? super SnippetsRepository$1$1$emit$1> nv0Var) {
        super(nv0Var);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((InterfaceC3808vu) null, (nv0<? super Unit>) this);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$addSnippet$1.java =====
package com.wispr.data.snippets;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository", m19201f = "SnippetsRepository.kt", m19202l = {222}, m19203m = "addSnippet-0E7RQCE", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$addSnippet$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$addSnippet$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$addSnippet$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22692addSnippet0E7RQCE = this.this$0.m22692addSnippet0E7RQCE(null, null, this);
        return m22692addSnippet0E7RQCE == CoroutineSingletons.f27361d ? m22692addSnippet0E7RQCE : Result.m14742a(m22692addSnippet0E7RQCE);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$addSnippet$2.java =====
package com.wispr.data.snippets;

import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.flow.openapi.apis.DictionaryApi;
import com.wispr.flow.openapi.models.DictionaryItem;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;
import p000.y13;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository$addSnippet$2", m19201f = "SnippetsRepository.kt", m19202l = {251, y13.f42929j, 383}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$addSnippet$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends DictionaryWordEntity>>, Object> {
    final /* synthetic */ String $expansion;
    final /* synthetic */ String $word;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$addSnippet$2(String str, String str2, SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$addSnippet$2> nv0Var) {
        super(2, nv0Var);
        this.$word = str;
        this.$expansion = str2;
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SnippetsRepository$addSnippet$2 snippetsRepository$addSnippet$2 = new SnippetsRepository$addSnippet$2(this.$word, this.$expansion, this.this$0, nv0Var);
        snippetsRepository$addSnippet$2.L$0 = obj;
        return snippetsRepository$addSnippet$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<DictionaryWordEntity>> nv0Var) {
        return ((SnippetsRepository$addSnippet$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0167 A[Catch: all -> 0x018d, TryCatch #2 {all -> 0x018d, blocks: (B:10:0x0161, B:12:0x0167, B:15:0x018f, B:16:0x0195, B:23:0x016e, B:24:0x0172, B:26:0x0178), top: B:9:0x0161 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0138 A[Catch: all -> 0x01d6, CancellationException -> 0x01e2, TryCatch #3 {CancellationException -> 0x01e2, all -> 0x01d6, blocks: (B:8:0x0034, B:17:0x0198, B:18:0x01a1, B:35:0x019d, B:36:0x01a0, B:40:0x0055, B:41:0x0132, B:43:0x0138, B:45:0x013e, B:50:0x006c, B:52:0x010b, B:54:0x0113, B:58:0x01c0, B:59:0x01d5, B:61:0x007e), top: B:2:0x0010 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Result.Failure failure;
        SnippetsRepository snippetsRepository;
        DictionaryWordEntity dictionaryWordEntity;
        long j;
        DictionaryApi dictionaryApi;
        Object updatePersonalDictionary;
        DictionaryWordEntity dictionaryWordEntity2;
        long j2;
        SnippetsRepository snippetsRepository2;
        String replacement;
        Mutex mutex;
        DictionaryWordEntity dictionaryWordEntity3;
        SnippetsRepository snippetsRepository3;
        Mutex mutex2;
        DictionaryWordEntity dictionaryWordEntity4;
        List list;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var = Result.f27295e;
            failure = AbstractC3244b.m14747a(th);
        }
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            String str = this.$word;
            String str2 = this.$expansion;
            snippetsRepository = this.this$0;
            u55 u55Var2 = Result.f27295e;
            UUID randomUUID = UUID.randomUUID();
            long currentTimeMillis = System.currentTimeMillis();
            String uuid = randomUUID.toString();
            uuid.getClass();
            dictionaryWordEntity = new DictionaryWordEntity(uuid, StringsKt.m15189h0(str).toString(), StringsKt.m15189h0(str2).toString(), null, true, DictionaryWordEntity.SOURCE_MANUAL, false, true, currentTimeMillis, currentTimeMillis, null, 0, 3144, null);
            UUID fromString = UUID.fromString(DictionaryWordEntity.EMPTY_UUID);
            fromString.getClass();
            j = currentTimeMillis;
            DictionaryItem dictionaryItem = new DictionaryItem(randomUUID, dictionaryWordEntity.getWord(), true, KotlinExtensionKt.toIsoTimestamp(currentTimeMillis), KotlinExtensionKt.toIsoTimestamp(currentTimeMillis), false, 0, true, fromString, dictionaryWordEntity.getReplacement(), null, null, DictionaryWordEntity.SOURCE_MANUAL, null, 11264, null);
            dictionaryApi = snippetsRepository.dictionaryApi;
            List<DictionaryItem> m14794c = C3245a.m14794c(dictionaryItem);
            this.L$0 = coroutineScope;
            this.L$1 = snippetsRepository;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = dictionaryWordEntity;
            this.J$0 = j;
            this.label = 1;
            updatePersonalDictionary = dictionaryApi.updatePersonalDictionary(m14794c, this);
            if (updatePersonalDictionary == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutex2 = (Mutex) this.L$6;
                    dictionaryWordEntity3 = (DictionaryWordEntity) this.L$4;
                    snippetsRepository3 = (SnippetsRepository) this.L$1;
                    AbstractC3244b.m14748b(obj);
                    try {
                        list = snippetsRepository3.snippetsCache;
                        if (list == null) {
                            if (!list.isEmpty()) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    if (Intrinsics.m14858c(((DictionaryWordEntity) it.next()).getId(), dictionaryWordEntity3.getId())) {
                                        break;
                                    }
                                }
                            }
                            list = CollectionsKt.m14771b0(list, dictionaryWordEntity3);
                        } else {
                            list = null;
                        }
                        snippetsRepository3.snippetsCache = list;
                        mutex2.mo15605p(null);
                        dictionaryWordEntity4 = dictionaryWordEntity3;
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Added snippet: " + dictionaryWordEntity4.getWord());
                        u55 u55Var3 = Result.f27295e;
                        failure = dictionaryWordEntity4;
                        return Result.m14742a(failure);
                    } catch (Throwable th2) {
                        mutex2.mo15605p(null);
                        throw th2;
                    }
                }
                j2 = this.J$0;
                DictionaryWordEntity dictionaryWordEntity5 = (DictionaryWordEntity) this.L$4;
                snippetsRepository2 = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                dictionaryWordEntity2 = dictionaryWordEntity5;
                replacement = dictionaryWordEntity2.getReplacement();
                dictionaryWordEntity4 = dictionaryWordEntity2;
                if (replacement != null) {
                    dictionaryWordEntity4 = dictionaryWordEntity2;
                    if (replacement.length() > 0) {
                        mutex = snippetsRepository2.snippetsCacheMutex;
                        this.L$0 = coroutineScope;
                        this.L$1 = snippetsRepository2;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = dictionaryWordEntity2;
                        this.L$5 = null;
                        this.L$6 = mutex;
                        this.L$7 = null;
                        this.J$0 = j2;
                        this.label = 3;
                        if (mutex.mo15604g(this) != coroutineSingletons) {
                            dictionaryWordEntity3 = dictionaryWordEntity2;
                            snippetsRepository3 = snippetsRepository2;
                            mutex2 = mutex;
                            list = snippetsRepository3.snippetsCache;
                            if (list == null) {
                            }
                            snippetsRepository3.snippetsCache = list;
                            mutex2.mo15605p(null);
                            dictionaryWordEntity4 = dictionaryWordEntity3;
                        }
                        return coroutineSingletons;
                    }
                }
                FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Added snippet: " + dictionaryWordEntity4.getWord());
                u55 u55Var32 = Result.f27295e;
                failure = dictionaryWordEntity4;
                return Result.m14742a(failure);
            }
            long j3 = this.J$0;
            dictionaryWordEntity = (DictionaryWordEntity) this.L$4;
            SnippetsRepository snippetsRepository4 = (SnippetsRepository) this.L$1;
            AbstractC3244b.m14748b(obj);
            j = j3;
            snippetsRepository = snippetsRepository4;
            updatePersonalDictionary = obj;
        }
        n55 n55Var = (n55) updatePersonalDictionary;
        if (!n55Var.f31929a.f33011U) {
            throw new SnippetSyncException("Failed to add snippet: " + n55Var.f31929a.f33015v);
        }
        SnippetsDao snippetsDao = snippetsRepository.snippetsDao;
        this.L$0 = coroutineScope;
        this.L$1 = snippetsRepository;
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = dictionaryWordEntity;
        this.L$5 = null;
        this.J$0 = j;
        this.label = 2;
        if (snippetsDao.insert(dictionaryWordEntity, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        dictionaryWordEntity2 = dictionaryWordEntity;
        j2 = j;
        snippetsRepository2 = snippetsRepository;
        replacement = dictionaryWordEntity2.getReplacement();
        dictionaryWordEntity4 = dictionaryWordEntity2;
        if (replacement != null) {
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Added snippet: " + dictionaryWordEntity4.getWord());
        u55 u55Var322 = Result.f27295e;
        failure = dictionaryWordEntity4;
        return Result.m14742a(failure);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$deleteSnippet$1.java =====
package com.wispr.data.snippets;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository", m19201f = "SnippetsRepository.kt", m19202l = {344}, m19203m = "deleteSnippet-gIAlu-s", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$deleteSnippet$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$deleteSnippet$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$deleteSnippet$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22693deleteSnippetgIAlus = this.this$0.m22693deleteSnippetgIAlus(null, this);
        return m22693deleteSnippetgIAlus == CoroutineSingletons.f27361d ? m22693deleteSnippetgIAlus : Result.m14742a(m22693deleteSnippetgIAlus);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$deleteSnippet$2.java =====
package com.wispr.data.snippets;

import com.revenuecat.purchases.p006ui.revenuecatui.components.WorkflowTransitionState;
import com.wispr.data.dictionary.DictionaryItemMapperKt;
import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.flow.openapi.apis.DictionaryApi;
import com.wispr.flow.openapi.models.DictionaryItem;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository$deleteSnippet$2", m19201f = "SnippetsRepository.kt", m19202l = {346, WorkflowTransitionState.SLIDE_DURATION_MS, 354, 357, 363, 383}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$deleteSnippet$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ String $id;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$deleteSnippet$2(SnippetsRepository snippetsRepository, String str, nv0<? super SnippetsRepository$deleteSnippet$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = snippetsRepository;
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SnippetsRepository$deleteSnippet$2 snippetsRepository$deleteSnippet$2 = new SnippetsRepository$deleteSnippet$2(this.this$0, this.$id, nv0Var);
        snippetsRepository$deleteSnippet$2.L$0 = obj;
        return snippetsRepository$deleteSnippet$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<Unit>> nv0Var) {
        return ((SnippetsRepository$deleteSnippet$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0183, code lost:
    
        if (r1.mo15604g(r15) != r8) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0150 A[Catch: all -> 0x0206, CancellationException -> 0x0212, TryCatch #3 {CancellationException -> 0x0212, all -> 0x0206, blocks: (B:8:0x002d, B:24:0x01b6, B:31:0x01da, B:32:0x01dd, B:34:0x006c, B:36:0x016c, B:40:0x0051, B:43:0x0148, B:45:0x0150, B:49:0x01de, B:50:0x01f3, B:53:0x007d, B:55:0x00dc, B:57:0x00e4, B:61:0x0108, B:62:0x011d, B:64:0x008d, B:66:0x00b1, B:68:0x00b5, B:70:0x00bb, B:74:0x011e, B:78:0x01f4, B:79:0x0205, B:81:0x009a), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01de A[Catch: all -> 0x0206, CancellationException -> 0x0212, TryCatch #3 {CancellationException -> 0x0212, all -> 0x0206, blocks: (B:8:0x002d, B:24:0x01b6, B:31:0x01da, B:32:0x01dd, B:34:0x006c, B:36:0x016c, B:40:0x0051, B:43:0x0148, B:45:0x0150, B:49:0x01de, B:50:0x01f3, B:53:0x007d, B:55:0x00dc, B:57:0x00e4, B:61:0x0108, B:62:0x011d, B:64:0x008d, B:66:0x00b1, B:68:0x00b5, B:70:0x00bb, B:74:0x011e, B:78:0x01f4, B:79:0x0205, B:81:0x009a), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4 A[Catch: all -> 0x0206, CancellationException -> 0x0212, TryCatch #3 {CancellationException -> 0x0212, all -> 0x0206, blocks: (B:8:0x002d, B:24:0x01b6, B:31:0x01da, B:32:0x01dd, B:34:0x006c, B:36:0x016c, B:40:0x0051, B:43:0x0148, B:45:0x0150, B:49:0x01de, B:50:0x01f3, B:53:0x007d, B:55:0x00dc, B:57:0x00e4, B:61:0x0108, B:62:0x011d, B:64:0x008d, B:66:0x00b1, B:68:0x00b5, B:70:0x00bb, B:74:0x011e, B:78:0x01f4, B:79:0x0205, B:81:0x009a), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0108 A[Catch: all -> 0x0206, CancellationException -> 0x0212, TryCatch #3 {CancellationException -> 0x0212, all -> 0x0206, blocks: (B:8:0x002d, B:24:0x01b6, B:31:0x01da, B:32:0x01dd, B:34:0x006c, B:36:0x016c, B:40:0x0051, B:43:0x0148, B:45:0x0150, B:49:0x01de, B:50:0x01f3, B:53:0x007d, B:55:0x00dc, B:57:0x00e4, B:61:0x0108, B:62:0x011d, B:64:0x008d, B:66:0x00b1, B:68:0x00b5, B:70:0x00bb, B:74:0x011e, B:78:0x01f4, B:79:0x0205, B:81:0x009a), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5 A[Catch: all -> 0x0206, CancellationException -> 0x0212, TryCatch #3 {CancellationException -> 0x0212, all -> 0x0206, blocks: (B:8:0x002d, B:24:0x01b6, B:31:0x01da, B:32:0x01dd, B:34:0x006c, B:36:0x016c, B:40:0x0051, B:43:0x0148, B:45:0x0150, B:49:0x01de, B:50:0x01f3, B:53:0x007d, B:55:0x00dc, B:57:0x00e4, B:61:0x0108, B:62:0x011d, B:64:0x008d, B:66:0x00b1, B:68:0x00b5, B:70:0x00bb, B:74:0x011e, B:78:0x01f4, B:79:0x0205, B:81:0x009a), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f4 A[Catch: all -> 0x0206, CancellationException -> 0x0212, TryCatch #3 {CancellationException -> 0x0212, all -> 0x0206, blocks: (B:8:0x002d, B:24:0x01b6, B:31:0x01da, B:32:0x01dd, B:34:0x006c, B:36:0x016c, B:40:0x0051, B:43:0x0148, B:45:0x0150, B:49:0x01de, B:50:0x01f3, B:53:0x007d, B:55:0x00dc, B:57:0x00e4, B:61:0x0108, B:62:0x011d, B:64:0x008d, B:66:0x00b1, B:68:0x00b5, B:70:0x00bb, B:74:0x011e, B:78:0x01f4, B:79:0x0205, B:81:0x009a), top: B:2:0x0010 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        SnippetsRepository snippetsRepository;
        String str;
        Object byId;
        DictionaryWordEntity dictionaryWordEntity;
        DictionaryApi dictionaryApi;
        Object updatePersonalDictionary;
        long j;
        String str2;
        SnippetsRepository snippetsRepository2;
        DictionaryWordEntity dictionaryWordEntity2;
        DictionaryApi dictionaryApi2;
        Object deleteTeamDictionaryItem;
        String str3;
        SnippetsRepository snippetsRepository3;
        DictionaryWordEntity dictionaryWordEntity3;
        n55 n55Var;
        DictionaryWordEntity dictionaryWordEntity4;
        n55 n55Var2;
        SnippetsRepository snippetsRepository4;
        String str4;
        Mutex mutex;
        List list;
        ArrayList arrayList;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        switch (this.label) {
            case 0:
                AbstractC3244b.m14748b(obj);
                snippetsRepository = this.this$0;
                str = this.$id;
                u55 u55Var2 = Result.f27295e;
                SnippetsDao snippetsDao = snippetsRepository.snippetsDao;
                this.L$0 = coroutineScope;
                this.L$1 = snippetsRepository;
                this.L$2 = str;
                this.label = 1;
                byId = snippetsDao.getById(str, this);
                if (byId == coroutineSingletons) {
                    return coroutineSingletons;
                }
                dictionaryWordEntity = (DictionaryWordEntity) byId;
                if (dictionaryWordEntity != null) {
                    throw new SnippetSyncException("Snippet not found: " + str);
                }
                if (dictionaryWordEntity.isTeamWord()) {
                    dictionaryApi2 = snippetsRepository.dictionaryApi;
                    UUID fromString = UUID.fromString(str);
                    fromString.getClass();
                    this.L$0 = coroutineScope;
                    this.L$1 = snippetsRepository;
                    this.L$2 = str;
                    this.L$3 = dictionaryWordEntity;
                    this.label = 2;
                    deleteTeamDictionaryItem = dictionaryApi2.deleteTeamDictionaryItem(fromString, this);
                    if (deleteTeamDictionaryItem != coroutineSingletons) {
                        str3 = str;
                        snippetsRepository3 = snippetsRepository;
                        dictionaryWordEntity3 = dictionaryWordEntity;
                        n55Var = (n55) deleteTeamDictionaryItem;
                        if (n55Var.f31929a.f33011U) {
                            throw new SnippetSyncException("Failed to delete team snippet: " + n55Var.f31929a.f33015v);
                        }
                        SnippetsDao snippetsDao2 = snippetsRepository3.snippetsDao;
                        this.L$0 = coroutineScope;
                        this.L$1 = snippetsRepository3;
                        this.L$2 = str3;
                        this.L$3 = null;
                        this.L$4 = dictionaryWordEntity3;
                        this.label = 3;
                        str2 = str3;
                        if (SnippetsDao.markDeleted$default(snippetsDao2, str2, 0L, this, 2, null) != coroutineSingletons) {
                            dictionaryWordEntity4 = dictionaryWordEntity3;
                            snippetsRepository2 = snippetsRepository3;
                            snippetsRepository4 = snippetsRepository2;
                            str4 = str2;
                            mutex = snippetsRepository4.snippetsCacheMutex;
                            this.L$0 = coroutineScope;
                            this.L$1 = snippetsRepository4;
                            this.L$2 = str4;
                            this.L$3 = mutex;
                            this.L$4 = dictionaryWordEntity4;
                            this.L$5 = null;
                            this.label = 6;
                            break;
                        }
                    }
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    dictionaryApi = snippetsRepository.dictionaryApi;
                    List<DictionaryItem> m14794c = C3245a.m14794c(DictionaryItemMapperKt.toTombstoneApiItem(dictionaryWordEntity, currentTimeMillis));
                    this.L$0 = coroutineScope;
                    this.L$1 = snippetsRepository;
                    this.L$2 = str;
                    this.L$3 = dictionaryWordEntity;
                    this.J$0 = currentTimeMillis;
                    this.label = 4;
                    updatePersonalDictionary = dictionaryApi.updatePersonalDictionary(m14794c, this);
                    if (updatePersonalDictionary != coroutineSingletons) {
                        j = currentTimeMillis;
                        str2 = str;
                        snippetsRepository2 = snippetsRepository;
                        dictionaryWordEntity2 = dictionaryWordEntity;
                        long j2 = j;
                        n55Var2 = (n55) updatePersonalDictionary;
                        if (n55Var2.f31929a.f33011U) {
                            throw new SnippetSyncException("Failed to delete snippet: " + n55Var2.f31929a.f33015v);
                        }
                        SnippetsDao snippetsDao3 = snippetsRepository2.snippetsDao;
                        this.L$0 = coroutineScope;
                        this.L$1 = snippetsRepository2;
                        this.L$2 = str2;
                        this.L$3 = dictionaryWordEntity2;
                        this.L$4 = null;
                        this.J$0 = j2;
                        this.label = 5;
                        if (snippetsDao3.deleteById(str2, this) != coroutineSingletons) {
                            dictionaryWordEntity4 = dictionaryWordEntity2;
                            snippetsRepository4 = snippetsRepository2;
                            str4 = str2;
                            mutex = snippetsRepository4.snippetsCacheMutex;
                            this.L$0 = coroutineScope;
                            this.L$1 = snippetsRepository4;
                            this.L$2 = str4;
                            this.L$3 = mutex;
                            this.L$4 = dictionaryWordEntity4;
                            this.L$5 = null;
                            this.label = 6;
                        }
                    }
                }
                return coroutineSingletons;
            case 1:
                str = (String) this.L$2;
                snippetsRepository = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                byId = obj;
                dictionaryWordEntity = (DictionaryWordEntity) byId;
                if (dictionaryWordEntity != null) {
                }
                break;
            case 2:
                DictionaryWordEntity dictionaryWordEntity5 = (DictionaryWordEntity) this.L$3;
                str3 = (String) this.L$2;
                SnippetsRepository snippetsRepository5 = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                dictionaryWordEntity3 = dictionaryWordEntity5;
                snippetsRepository3 = snippetsRepository5;
                deleteTeamDictionaryItem = obj;
                n55Var = (n55) deleteTeamDictionaryItem;
                if (n55Var.f31929a.f33011U) {
                }
                break;
            case 3:
                dictionaryWordEntity4 = (DictionaryWordEntity) this.L$4;
                str2 = (String) this.L$2;
                snippetsRepository2 = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                snippetsRepository4 = snippetsRepository2;
                str4 = str2;
                mutex = snippetsRepository4.snippetsCacheMutex;
                this.L$0 = coroutineScope;
                this.L$1 = snippetsRepository4;
                this.L$2 = str4;
                this.L$3 = mutex;
                this.L$4 = dictionaryWordEntity4;
                this.L$5 = null;
                this.label = 6;
                break;
            case 4:
                long j3 = this.J$0;
                dictionaryWordEntity2 = (DictionaryWordEntity) this.L$3;
                String str5 = (String) this.L$2;
                SnippetsRepository snippetsRepository6 = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                updatePersonalDictionary = obj;
                j = j3;
                str2 = str5;
                snippetsRepository2 = snippetsRepository6;
                long j22 = j;
                n55Var2 = (n55) updatePersonalDictionary;
                if (n55Var2.f31929a.f33011U) {
                }
                break;
            case 5:
                dictionaryWordEntity4 = (DictionaryWordEntity) this.L$3;
                str2 = (String) this.L$2;
                snippetsRepository2 = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                snippetsRepository4 = snippetsRepository2;
                str4 = str2;
                mutex = snippetsRepository4.snippetsCacheMutex;
                this.L$0 = coroutineScope;
                this.L$1 = snippetsRepository4;
                this.L$2 = str4;
                this.L$3 = mutex;
                this.L$4 = dictionaryWordEntity4;
                this.L$5 = null;
                this.label = 6;
                break;
            case 6:
                dictionaryWordEntity4 = (DictionaryWordEntity) this.L$4;
                mutex = (Mutex) this.L$3;
                str4 = (String) this.L$2;
                snippetsRepository4 = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                try {
                    list = snippetsRepository4.snippetsCache;
                    if (list != null) {
                        arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            if (!Intrinsics.m14858c(((DictionaryWordEntity) obj2).getId(), str4)) {
                                arrayList.add(obj2);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    snippetsRepository4.snippetsCache = arrayList;
                    mutex.mo15605p(null);
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Deleted snippet: " + dictionaryWordEntity4.getWord());
                    m14747a = Unit.f27308a;
                    u55 u55Var3 = Result.f27295e;
                    return Result.m14742a(m14747a);
                } catch (Throwable th2) {
                    mutex.mo15605p(null);
                    throw th2;
                }
            default:
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$existsByWord$2.java =====
package com.wispr.data.snippets;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository$existsByWord$2", m19201f = "SnippetsRepository.kt", m19202l = {114}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$existsByWord$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {
    final /* synthetic */ String $word;
    int label;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$existsByWord$2(SnippetsRepository snippetsRepository, String str, nv0<? super SnippetsRepository$existsByWord$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = snippetsRepository;
        this.$word = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SnippetsRepository$existsByWord$2(this.this$0, this.$word, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((SnippetsRepository$existsByWord$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        SnippetsDao snippetsDao = this.this$0.snippetsDao;
        String obj2 = StringsKt.m15189h0(this.$word).toString();
        this.label = 1;
        Object existsByWord = snippetsDao.existsByWord(obj2, this);
        return existsByWord == coroutineSingletons ? coroutineSingletons : existsByWord;
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$fetchPersonalSnippets$1.java =====
package com.wispr.data.snippets;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository", m19201f = "SnippetsRepository.kt", m19202l = {195}, m19203m = "fetchPersonalSnippets", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$fetchPersonalSnippets$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$fetchPersonalSnippets$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$fetchPersonalSnippets$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchPersonalSnippets;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchPersonalSnippets = this.this$0.fetchPersonalSnippets(this);
        return fetchPersonalSnippets;
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$fetchTeamSnippets$1.java =====
package com.wispr.data.snippets;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository", m19201f = "SnippetsRepository.kt", m19202l = {206}, m19203m = "fetchTeamSnippets-IoAF18A", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$fetchTeamSnippets$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$fetchTeamSnippets$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$fetchTeamSnippets$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22691fetchTeamSnippetsIoAF18A;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        m22691fetchTeamSnippetsIoAF18A = this.this$0.m22691fetchTeamSnippetsIoAF18A(this);
        return m22691fetchTeamSnippetsIoAF18A == CoroutineSingletons.f27361d ? m22691fetchTeamSnippetsIoAF18A : Result.m14742a(m22691fetchTeamSnippetsIoAF18A);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$getSnippetsForDictation$1.java =====
package com.wispr.data.snippets;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository", m19201f = "SnippetsRepository.kt", m19202l = {382, 126}, m19203m = "getSnippetsForDictation", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$getSnippetsForDictation$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$getSnippetsForDictation$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$getSnippetsForDictation$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getSnippetsForDictation(this);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$getSnippetsForDictation$3$1.java =====
package com.wispr.data.snippets;

import com.wispr.data.dictionary.DictionaryWordEntity;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository$getSnippetsForDictation$3$1", m19201f = "SnippetsRepository.kt", m19202l = {127}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$getSnippetsForDictation$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super List<? extends DictionaryWordEntity>>, Object> {
    int label;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$getSnippetsForDictation$3$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$getSnippetsForDictation$3$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SnippetsRepository$getSnippetsForDictation$3$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super List<DictionaryWordEntity>> nv0Var) {
        return ((SnippetsRepository$getSnippetsForDictation$3$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SnippetsDao snippetsDao = this.this$0.snippetsDao;
            this.label = 1;
            obj = snippetsDao.getAllSnippetsWithReplacement(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        this.this$0.snippetsCache = (List) obj;
        return obj;
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$refreshSnippetsCache$1.java =====
package com.wispr.data.snippets;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository", m19201f = "SnippetsRepository.kt", m19202l = {381, 138}, m19203m = "refreshSnippetsCache", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$refreshSnippetsCache$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$refreshSnippetsCache$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$refreshSnippetsCache$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object refreshSnippetsCache;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        refreshSnippetsCache = this.this$0.refreshSnippetsCache(this);
        return refreshSnippetsCache;
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$refreshSnippetsCache$2$1.java =====
package com.wispr.data.snippets;

import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository$refreshSnippetsCache$2$1", m19201f = "SnippetsRepository.kt", m19202l = {139}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$refreshSnippetsCache$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$refreshSnippetsCache$2$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$refreshSnippetsCache$2$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SnippetsRepository$refreshSnippetsCache$2$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SnippetsRepository$refreshSnippetsCache$2$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SnippetsRepository snippetsRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SnippetsRepository snippetsRepository2 = this.this$0;
            SnippetsDao snippetsDao = snippetsRepository2.snippetsDao;
            this.L$0 = snippetsRepository2;
            this.label = 1;
            Object allSnippetsWithReplacement = snippetsDao.getAllSnippetsWithReplacement(this);
            if (allSnippetsWithReplacement == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = allSnippetsWithReplacement;
            snippetsRepository = snippetsRepository2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            snippetsRepository = (SnippetsRepository) this.L$0;
            AbstractC3244b.m14748b(obj);
        }
        snippetsRepository.snippetsCache = (List) obj;
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$syncFromBackend$1.java =====
package com.wispr.data.snippets;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository", m19201f = "SnippetsRepository.kt", m19202l = {149}, m19203m = "syncFromBackend-IoAF18A", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$syncFromBackend$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$syncFromBackend$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$syncFromBackend$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22694syncFromBackendIoAF18A = this.this$0.m22694syncFromBackendIoAF18A(this);
        return m22694syncFromBackendIoAF18A == CoroutineSingletons.f27361d ? m22694syncFromBackendIoAF18A : Result.m14742a(m22694syncFromBackendIoAF18A);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$syncFromBackend$2$1$1$personalDeferred$1.java =====
package com.wispr.data.snippets;

import com.wispr.data.dictionary.DictionaryWordEntity;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository$syncFromBackend$2$1$1$personalDeferred$1", m19201f = "SnippetsRepository.kt", m19202l = {160}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$syncFromBackend$2$1$1$personalDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super List<? extends DictionaryWordEntity>>, Object> {
    int label;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$syncFromBackend$2$1$1$personalDeferred$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$syncFromBackend$2$1$1$personalDeferred$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SnippetsRepository$syncFromBackend$2$1$1$personalDeferred$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super List<DictionaryWordEntity>> nv0Var) {
        return ((SnippetsRepository$syncFromBackend$2$1$1$personalDeferred$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchPersonalSnippets;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        SnippetsRepository snippetsRepository = this.this$0;
        this.label = 1;
        fetchPersonalSnippets = snippetsRepository.fetchPersonalSnippets(this);
        return fetchPersonalSnippets == coroutineSingletons ? coroutineSingletons : fetchPersonalSnippets;
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$syncFromBackend$2$1$1$teamDeferred$1.java =====
package com.wispr.data.snippets;

import com.wispr.data.dictionary.DictionaryWordEntity;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository$syncFromBackend$2$1$1$teamDeferred$1", m19201f = "SnippetsRepository.kt", m19202l = {161}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$syncFromBackend$2$1$1$teamDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends List<? extends DictionaryWordEntity>>>, Object> {
    int label;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$syncFromBackend$2$1$1$teamDeferred$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$syncFromBackend$2$1$1$teamDeferred$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SnippetsRepository$syncFromBackend$2$1$1$teamDeferred$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<? extends List<DictionaryWordEntity>>> nv0Var) {
        return ((SnippetsRepository$syncFromBackend$2$1$1$teamDeferred$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22691fetchTeamSnippetsIoAF18A;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SnippetsRepository snippetsRepository = this.this$0;
            this.label = 1;
            m22691fetchTeamSnippetsIoAF18A = snippetsRepository.m22691fetchTeamSnippetsIoAF18A(this);
            if (m22691fetchTeamSnippetsIoAF18A == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            m22691fetchTeamSnippetsIoAF18A = ((Result) obj).f27296d;
        }
        return Result.m14742a(m22691fetchTeamSnippetsIoAF18A);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$syncFromBackend$2$1$1.java =====
package com.wispr.data.snippets;

import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import p000.nv0;
import p000.ra0;
import p000.sx2;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository$syncFromBackend$2$1$1", m19201f = "SnippetsRepository.kt", m19202l = {163, 164, 172, 181, 185}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$syncFromBackend$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$syncFromBackend$2$1$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$syncFromBackend$2$1$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SnippetsRepository$syncFromBackend$2$1$1 snippetsRepository$syncFromBackend$2$1$1 = new SnippetsRepository$syncFromBackend$2$1$1(this.this$0, nv0Var);
        snippetsRepository$syncFromBackend$2$1$1.L$0 = obj;
        return snippetsRepository$syncFromBackend$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SnippetsRepository$syncFromBackend$2$1$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0107, code lost:
    
        if (r15 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b0, code lost:
    
        if (r15 == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8  */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred m15238b;
        List list;
        Object obj2;
        Throwable m14743b;
        Iterator it;
        Object replaceAllSnippets;
        List list2;
        List list3;
        ArrayList arrayList;
        int intValue;
        Object refreshSnippetsCache;
        List list4;
        List list5;
        List list6;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Deferred m15238b2 = BuildersKt.m15238b(coroutineScope, null, new SnippetsRepository$syncFromBackend$2$1$1$personalDeferred$1(this.this$0, null), 3);
            m15238b = BuildersKt.m15238b(coroutineScope, null, new SnippetsRepository$syncFromBackend$2$1$1$teamDeferred$1(this.this$0, null), 3);
            this.L$0 = coroutineScope;
            this.L$1 = null;
            this.L$2 = m15238b;
            this.label = 1;
            obj = m15238b2.mo15278q0(this);
        } else {
            if (i != 1) {
                if (i == 2) {
                    list = (List) this.L$3;
                    AbstractC3244b.m14748b(obj);
                    obj2 = ((Result) obj).f27296d;
                    SnippetsRepository snippetsRepository = this.this$0;
                    m14743b = Result.m14743b(obj2);
                    if (m14743b != null) {
                        FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Team snippets fetch failed, preserving cached team snippets: " + m14743b.getMessage(), m14743b);
                        SnippetsDao snippetsDao = snippetsRepository.snippetsDao;
                        this.L$0 = coroutineScope;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = list;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 3;
                        obj = SnippetsDao.getTeamSnippets$default(snippetsDao, null, this, 1, null);
                    }
                    List list7 = (List) obj2;
                    ArrayList arrayList2 = new ArrayList();
                    while (r2.hasNext()) {
                    }
                    ArrayList m14769Z = CollectionsKt.m14769Z(arrayList2, list7);
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    it = m14769Z.iterator();
                    while (it.hasNext()) {
                    }
                    SnippetsDao snippetsDao2 = this.this$0.snippetsDao;
                    this.L$0 = coroutineScope;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = list7;
                    this.L$6 = arrayList2;
                    this.L$7 = arrayList3;
                    this.label = 4;
                    replaceAllSnippets = snippetsDao2.replaceAllSnippets(arrayList3, this);
                    if (replaceAllSnippets != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i == 3) {
                    list = (List) this.L$3;
                    AbstractC3244b.m14748b(obj);
                    obj2 = (List) obj;
                    List list72 = (List) obj2;
                    ArrayList arrayList22 = new ArrayList();
                    for (Object obj3 : list) {
                        if (!((DictionaryWordEntity) obj3).isTeamWord()) {
                            arrayList22.add(obj3);
                        }
                    }
                    ArrayList m14769Z2 = CollectionsKt.m14769Z(arrayList22, list72);
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList32 = new ArrayList();
                    it = m14769Z2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (hashSet2.add(((DictionaryWordEntity) next).getId())) {
                            arrayList32.add(next);
                        }
                    }
                    SnippetsDao snippetsDao22 = this.this$0.snippetsDao;
                    this.L$0 = coroutineScope;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = list72;
                    this.L$6 = arrayList22;
                    this.L$7 = arrayList32;
                    this.label = 4;
                    replaceAllSnippets = snippetsDao22.replaceAllSnippets(arrayList32, this);
                    if (replaceAllSnippets != coroutineSingletons) {
                        list2 = list72;
                        obj = replaceAllSnippets;
                        list3 = arrayList32;
                        arrayList = arrayList22;
                        intValue = ((Number) obj).intValue();
                        if (intValue > 0) {
                        }
                        SnippetsRepository snippetsRepository2 = this.this$0;
                        this.L$0 = coroutineScope;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = list2;
                        this.L$6 = arrayList;
                        this.L$7 = list3;
                        this.I$0 = intValue;
                        this.label = 5;
                        refreshSnippetsCache = snippetsRepository2.refreshSnippetsCache(this);
                        if (refreshSnippetsCache != coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i != 4) {
                    if (i != 5) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    list4 = (List) this.L$7;
                    list5 = (List) this.L$6;
                    list6 = (List) this.L$5;
                    AbstractC3244b.m14748b(obj);
                    String tag = KotlinExtensionKt.tag(coroutineScope);
                    int size = list4.size();
                    int size2 = list5.size();
                    int size3 = list6.size();
                    StringBuilder m19192x = sx2.m19192x("Synced ", size, size2, " snippets (", " personal + ");
                    m19192x.append(size3);
                    m19192x.append(" team)");
                    FlowLoggerKt.logd(tag, m19192x.toString());
                    return Unit.f27308a;
                }
                list3 = (List) this.L$7;
                ?? r4 = (List) this.L$6;
                list2 = (List) this.L$5;
                AbstractC3244b.m14748b(obj);
                arrayList = r4;
                intValue = ((Number) obj).intValue();
                if (intValue > 0) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), sx2.m19177i(intValue, "Snippet sync dropped ", " entries that conflicted with existing dictionary word IDs — backend may be returning dict words with is_snippet flag"), (Throwable) null, 4, (Object) null);
                }
                SnippetsRepository snippetsRepository22 = this.this$0;
                this.L$0 = coroutineScope;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = list2;
                this.L$6 = arrayList;
                this.L$7 = list3;
                this.I$0 = intValue;
                this.label = 5;
                refreshSnippetsCache = snippetsRepository22.refreshSnippetsCache(this);
                if (refreshSnippetsCache != coroutineSingletons) {
                    list4 = list3;
                    list5 = arrayList;
                    list6 = list2;
                    String tag2 = KotlinExtensionKt.tag(coroutineScope);
                    int size4 = list4.size();
                    int size22 = list5.size();
                    int size32 = list6.size();
                    StringBuilder m19192x2 = sx2.m19192x("Synced ", size4, size22, " snippets (", " personal + ");
                    m19192x2.append(size32);
                    m19192x2.append(" team)");
                    FlowLoggerKt.logd(tag2, m19192x2.toString());
                    return Unit.f27308a;
                }
                return coroutineSingletons;
            }
            m15238b = (Deferred) this.L$2;
            AbstractC3244b.m14748b(obj);
        }
        List list8 = (List) obj;
        this.L$0 = coroutineScope;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = list8;
        this.label = 2;
        Object mo15278q0 = m15238b.mo15278q0(this);
        if (mo15278q0 != coroutineSingletons) {
            list = list8;
            obj = mo15278q0;
            obj2 = ((Result) obj).f27296d;
            SnippetsRepository snippetsRepository3 = this.this$0;
            m14743b = Result.m14743b(obj2);
            if (m14743b != null) {
            }
            List list722 = (List) obj2;
            ArrayList arrayList222 = new ArrayList();
            while (r2.hasNext()) {
            }
            ArrayList m14769Z22 = CollectionsKt.m14769Z(arrayList222, list722);
            HashSet hashSet22 = new HashSet();
            ArrayList arrayList322 = new ArrayList();
            it = m14769Z22.iterator();
            while (it.hasNext()) {
            }
            SnippetsDao snippetsDao222 = this.this$0.snippetsDao;
            this.L$0 = coroutineScope;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = list722;
            this.L$6 = arrayList222;
            this.L$7 = arrayList322;
            this.label = 4;
            replaceAllSnippets = snippetsDao222.replaceAllSnippets(arrayList322, this);
            if (replaceAllSnippets != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$syncFromBackend$2.java =====
package com.wispr.data.snippets;

import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository$syncFromBackend$2", m19201f = "SnippetsRepository.kt", m19202l = {156}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$syncFromBackend$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$syncFromBackend$2(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$syncFromBackend$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SnippetsRepository$syncFromBackend$2 snippetsRepository$syncFromBackend$2 = new SnippetsRepository$syncFromBackend$2(this.this$0, nv0Var);
        snippetsRepository$syncFromBackend$2.L$0 = obj;
        return snippetsRepository$syncFromBackend$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<Unit>> nv0Var) {
        return ((SnippetsRepository$syncFromBackend$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        Mutex mutex;
        Mutex mutex2;
        Mutex mutex3;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    AbstractC3244b.m14748b(obj);
                    mutex3 = this.this$0.syncMutex;
                    if (!mutex3.tryLock()) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Sync already in progress, skipping");
                        u55 u55Var = Result.f27295e;
                        return Result.m14742a(Unit.f27308a);
                    }
                    SnippetsRepository snippetsRepository = this.this$0;
                    u55 u55Var2 = Result.f27295e;
                    SnippetsRepository$syncFromBackend$2$1$1 snippetsRepository$syncFromBackend$2$1$1 = new SnippetsRepository$syncFromBackend$2$1$1(snippetsRepository, null);
                    this.L$0 = null;
                    this.label = 1;
                    if (CoroutineScopeKt.m15289c(snippetsRepository$syncFromBackend$2$1$1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                m14747a = Unit.f27308a;
                u55 u55Var3 = Result.f27295e;
            } catch (CancellationException e) {
                throw e;
            } catch (Throwable th) {
                u55 u55Var4 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            mutex2 = this.this$0.syncMutex;
            mutex2.mo15605p(null);
            return Result.m14742a(m14747a);
        } catch (Throwable th2) {
            mutex = this.this$0.syncMutex;
            mutex.mo15605p(null);
            throw th2;
        }
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$updateSnippet$1.java =====
package com.wispr.data.snippets;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository", m19201f = "SnippetsRepository.kt", m19202l = {273}, m19203m = "updateSnippet-BWLJW6A", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$updateSnippet$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$updateSnippet$1(SnippetsRepository snippetsRepository, nv0<? super SnippetsRepository$updateSnippet$1> nv0Var) {
        super(nv0Var);
        this.this$0 = snippetsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22695updateSnippetBWLJW6A = this.this$0.m22695updateSnippetBWLJW6A(null, null, null, this);
        return m22695updateSnippetBWLJW6A == CoroutineSingletons.f27361d ? m22695updateSnippetBWLJW6A : Result.m14742a(m22695updateSnippetBWLJW6A);
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository$updateSnippet$2.java =====
package com.wispr.data.snippets;

import com.wispr.data.dictionary.DictionaryItemMapperKt;
import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.flow.openapi.apis.DictionaryApi;
import com.wispr.flow.openapi.models.DictionaryItem;
import com.wispr.flow.openapi.models.UpdateTeamDictionaryItem;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;
import p000.y13;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository$updateSnippet$2", m19201f = "SnippetsRepository.kt", m19202l = {275, 289, 294, 312, 317, 383}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SnippetsRepository$updateSnippet$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ String $expansion;
    final /* synthetic */ String $id;
    final /* synthetic */ String $word;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ SnippetsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsRepository$updateSnippet$2(SnippetsRepository snippetsRepository, String str, String str2, String str3, nv0<? super SnippetsRepository$updateSnippet$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = snippetsRepository;
        this.$id = str;
        this.$word = str2;
        this.$expansion = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SnippetsRepository$updateSnippet$2 snippetsRepository$updateSnippet$2 = new SnippetsRepository$updateSnippet$2(this.this$0, this.$id, this.$word, this.$expansion, nv0Var);
        snippetsRepository$updateSnippet$2.L$0 = obj;
        return snippetsRepository$updateSnippet$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<Unit>> nv0Var) {
        return ((SnippetsRepository$updateSnippet$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x024c A[Catch: all -> 0x0270, TryCatch #0 {all -> 0x0270, blocks: (B:11:0x0246, B:13:0x024c, B:14:0x0255, B:16:0x025b, B:19:0x026c, B:24:0x0272, B:26:0x0278, B:27:0x0297), top: B:10:0x0246 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0200 A[Catch: all -> 0x02e6, CancellationException -> 0x02f2, TryCatch #3 {CancellationException -> 0x02f2, all -> 0x02e6, blocks: (B:8:0x0039, B:28:0x029a, B:35:0x02ba, B:36:0x02bd, B:38:0x00a9, B:40:0x0221, B:45:0x007c, B:48:0x01f8, B:50:0x0200, B:54:0x02be, B:55:0x02d3, B:58:0x00c8, B:60:0x017c, B:62:0x0184, B:65:0x01b6, B:66:0x01cb, B:68:0x00ec, B:70:0x0121, B:72:0x0125, B:74:0x013f, B:78:0x01cc, B:82:0x02d4, B:83:0x02e5, B:85:0x0100), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02be A[Catch: all -> 0x02e6, CancellationException -> 0x02f2, TryCatch #3 {CancellationException -> 0x02f2, all -> 0x02e6, blocks: (B:8:0x0039, B:28:0x029a, B:35:0x02ba, B:36:0x02bd, B:38:0x00a9, B:40:0x0221, B:45:0x007c, B:48:0x01f8, B:50:0x0200, B:54:0x02be, B:55:0x02d3, B:58:0x00c8, B:60:0x017c, B:62:0x0184, B:65:0x01b6, B:66:0x01cb, B:68:0x00ec, B:70:0x0121, B:72:0x0125, B:74:0x013f, B:78:0x01cc, B:82:0x02d4, B:83:0x02e5, B:85:0x0100), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0184 A[Catch: all -> 0x02e6, CancellationException -> 0x02f2, TryCatch #3 {CancellationException -> 0x02f2, all -> 0x02e6, blocks: (B:8:0x0039, B:28:0x029a, B:35:0x02ba, B:36:0x02bd, B:38:0x00a9, B:40:0x0221, B:45:0x007c, B:48:0x01f8, B:50:0x0200, B:54:0x02be, B:55:0x02d3, B:58:0x00c8, B:60:0x017c, B:62:0x0184, B:65:0x01b6, B:66:0x01cb, B:68:0x00ec, B:70:0x0121, B:72:0x0125, B:74:0x013f, B:78:0x01cc, B:82:0x02d4, B:83:0x02e5, B:85:0x0100), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b6 A[Catch: all -> 0x02e6, CancellationException -> 0x02f2, TryCatch #3 {CancellationException -> 0x02f2, all -> 0x02e6, blocks: (B:8:0x0039, B:28:0x029a, B:35:0x02ba, B:36:0x02bd, B:38:0x00a9, B:40:0x0221, B:45:0x007c, B:48:0x01f8, B:50:0x0200, B:54:0x02be, B:55:0x02d3, B:58:0x00c8, B:60:0x017c, B:62:0x0184, B:65:0x01b6, B:66:0x01cb, B:68:0x00ec, B:70:0x0121, B:72:0x0125, B:74:0x013f, B:78:0x01cc, B:82:0x02d4, B:83:0x02e5, B:85:0x0100), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0125 A[Catch: all -> 0x02e6, CancellationException -> 0x02f2, TryCatch #3 {CancellationException -> 0x02f2, all -> 0x02e6, blocks: (B:8:0x0039, B:28:0x029a, B:35:0x02ba, B:36:0x02bd, B:38:0x00a9, B:40:0x0221, B:45:0x007c, B:48:0x01f8, B:50:0x0200, B:54:0x02be, B:55:0x02d3, B:58:0x00c8, B:60:0x017c, B:62:0x0184, B:65:0x01b6, B:66:0x01cb, B:68:0x00ec, B:70:0x0121, B:72:0x0125, B:74:0x013f, B:78:0x01cc, B:82:0x02d4, B:83:0x02e5, B:85:0x0100), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02d4 A[Catch: all -> 0x02e6, CancellationException -> 0x02f2, TryCatch #3 {CancellationException -> 0x02f2, all -> 0x02e6, blocks: (B:8:0x0039, B:28:0x029a, B:35:0x02ba, B:36:0x02bd, B:38:0x00a9, B:40:0x0221, B:45:0x007c, B:48:0x01f8, B:50:0x0200, B:54:0x02be, B:55:0x02d3, B:58:0x00c8, B:60:0x017c, B:62:0x0184, B:65:0x01b6, B:66:0x01cb, B:68:0x00ec, B:70:0x0121, B:72:0x0125, B:74:0x013f, B:78:0x01cc, B:82:0x02d4, B:83:0x02e5, B:85:0x0100), top: B:2:0x0012 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        String str;
        Object byId;
        String str2;
        String str3;
        SnippetsRepository snippetsRepository;
        DictionaryWordEntity dictionaryWordEntity;
        DictionaryApi dictionaryApi;
        Object updatePersonalDictionary;
        String str4;
        SnippetsRepository snippetsRepository2;
        long j;
        String str5;
        String str6;
        DictionaryApi dictionaryApi2;
        Object updateTeamDictionaryItem;
        String str7;
        String str8;
        long j2;
        n55 n55Var;
        long j3;
        String str9;
        DictionaryWordEntity dictionaryWordEntity2;
        String str10;
        String str11;
        n55 n55Var2;
        String str12;
        String str13;
        DictionaryWordEntity dictionaryWordEntity3;
        Mutex mutex;
        String str14;
        SnippetsRepository snippetsRepository3;
        Mutex mutex2;
        String str15;
        List list;
        ArrayList arrayList;
        DictionaryWordEntity copy;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        switch (this.label) {
            case 0:
                AbstractC3244b.m14748b(obj);
                SnippetsRepository snippetsRepository4 = this.this$0;
                String str16 = this.$id;
                str = this.$word;
                String str17 = this.$expansion;
                u55 u55Var2 = Result.f27295e;
                SnippetsDao snippetsDao = snippetsRepository4.snippetsDao;
                this.L$0 = coroutineScope;
                this.L$1 = snippetsRepository4;
                this.L$2 = str16;
                this.L$3 = str;
                this.L$4 = str17;
                this.label = 1;
                byId = snippetsDao.getById(str16, this);
                if (byId == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str2 = str16;
                str3 = str17;
                snippetsRepository = snippetsRepository4;
                dictionaryWordEntity = (DictionaryWordEntity) byId;
                if (dictionaryWordEntity != null) {
                    throw new SnippetSyncException("Snippet not found: " + str2);
                }
                String obj2 = StringsKt.m15189h0(str).toString();
                String obj3 = StringsKt.m15189h0(str3).toString();
                long currentTimeMillis = System.currentTimeMillis();
                if (dictionaryWordEntity.isTeamWord()) {
                    UUID fromString = UUID.fromString(str2);
                    fromString.getClass();
                    UpdateTeamDictionaryItem updateTeamDictionaryItem2 = new UpdateTeamDictionaryItem(fromString, obj2, true, obj3, null, 16, null);
                    dictionaryApi2 = snippetsRepository.dictionaryApi;
                    this.L$0 = coroutineScope;
                    this.L$1 = snippetsRepository;
                    this.L$2 = str2;
                    this.L$3 = obj2;
                    this.L$4 = dictionaryWordEntity;
                    this.L$5 = obj3;
                    this.L$6 = null;
                    this.J$0 = currentTimeMillis;
                    this.label = 2;
                    updateTeamDictionaryItem = dictionaryApi2.updateTeamDictionaryItem(updateTeamDictionaryItem2, this);
                    if (updateTeamDictionaryItem != coroutineSingletons) {
                        str7 = "Failed to update team snippet: ";
                        str8 = str2;
                        snippetsRepository2 = snippetsRepository;
                        str5 = obj3;
                        j2 = currentTimeMillis;
                        str6 = obj2;
                        n55Var = (n55) updateTeamDictionaryItem;
                        if (n55Var.f31929a.f33011U) {
                            throw new SnippetSyncException(str7 + n55Var.f31929a.f33015v);
                        }
                        SnippetsDao snippetsDao2 = snippetsRepository2.snippetsDao;
                        this.L$0 = coroutineScope;
                        this.L$1 = snippetsRepository2;
                        this.L$2 = str8;
                        this.L$3 = str6;
                        this.L$4 = dictionaryWordEntity;
                        this.L$5 = str5;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.J$0 = j2;
                        this.label = 3;
                        if (snippetsDao2.updateSnippet(str8, str6, str5, j2, this) == coroutineSingletons) {
                        }
                        str11 = str8;
                        j3 = j2;
                        str10 = str6;
                        str9 = str5;
                        dictionaryWordEntity2 = dictionaryWordEntity;
                        DictionaryWordEntity dictionaryWordEntity4 = dictionaryWordEntity2;
                        str12 = str9;
                        String str18 = str11;
                        str13 = str10;
                        dictionaryWordEntity3 = dictionaryWordEntity4;
                        mutex = snippetsRepository2.snippetsCacheMutex;
                        this.L$0 = coroutineScope;
                        this.L$1 = snippetsRepository2;
                        this.L$2 = str18;
                        this.L$3 = str13;
                        this.L$4 = dictionaryWordEntity3;
                        this.L$5 = str12;
                        this.L$6 = mutex;
                        this.L$7 = null;
                        this.J$0 = j3;
                        this.label = 6;
                        if (mutex.mo15604g(this) != coroutineSingletons) {
                            str14 = str18;
                            snippetsRepository3 = snippetsRepository2;
                            mutex2 = mutex;
                            long j4 = j3;
                            String str19 = str12;
                            DictionaryWordEntity dictionaryWordEntity5 = dictionaryWordEntity3;
                            str15 = str13;
                            try {
                                list = snippetsRepository3.snippetsCache;
                                if (list == null) {
                                    arrayList = new ArrayList();
                                    for (Object obj4 : list) {
                                        if (!Intrinsics.m14858c(((DictionaryWordEntity) obj4).getId(), str14)) {
                                            arrayList.add(obj4);
                                        }
                                    }
                                    if (str19.length() > 0) {
                                        copy = dictionaryWordEntity5.copy((r29 & 1) != 0 ? dictionaryWordEntity5.id : null, (r29 & 2) != 0 ? dictionaryWordEntity5.word : str15, (r29 & 4) != 0 ? dictionaryWordEntity5.replacement : str19, (r29 & 8) != 0 ? dictionaryWordEntity5.teamDictionaryId : null, (r29 & 16) != 0 ? dictionaryWordEntity5.isManual : false, (r29 & 32) != 0 ? dictionaryWordEntity5.source : null, (r29 & 64) != 0 ? dictionaryWordEntity5.isDeleted : false, (r29 & 128) != 0 ? dictionaryWordEntity5.isSnippet : false, (r29 & y13.f42929j) != 0 ? dictionaryWordEntity5.createdAt : 0L, (r29 & 512) != 0 ? dictionaryWordEntity5.modifiedAt : j4, (r29 & 1024) != 0 ? dictionaryWordEntity5.lastUsed : null, (r29 & 2048) != 0 ? dictionaryWordEntity5.frequencyUsed : 0);
                                        arrayList = CollectionsKt.m14771b0(arrayList, copy);
                                    }
                                } else {
                                    arrayList = null;
                                }
                                snippetsRepository3.snippetsCache = arrayList;
                                mutex2.mo15605p(null);
                                FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Updated snippet: " + str15);
                                m14747a = Unit.f27308a;
                                u55 u55Var3 = Result.f27295e;
                                return Result.m14742a(m14747a);
                            } catch (Throwable th2) {
                                mutex2.mo15605p(null);
                                throw th2;
                            }
                        }
                    }
                } else {
                    List<DictionaryItem> buildPersonalUpdatePayload = DictionaryItemMapperKt.buildPersonalUpdatePayload(dictionaryWordEntity, obj2, obj3, currentTimeMillis);
                    dictionaryApi = snippetsRepository.dictionaryApi;
                    this.L$0 = coroutineScope;
                    this.L$1 = snippetsRepository;
                    this.L$2 = str2;
                    this.L$3 = obj2;
                    this.L$4 = dictionaryWordEntity;
                    this.L$5 = obj3;
                    this.L$6 = null;
                    this.J$0 = currentTimeMillis;
                    this.label = 4;
                    updatePersonalDictionary = dictionaryApi.updatePersonalDictionary(buildPersonalUpdatePayload, this);
                    if (updatePersonalDictionary != coroutineSingletons) {
                        str4 = str2;
                        snippetsRepository2 = snippetsRepository;
                        j = currentTimeMillis;
                        str5 = obj3;
                        str6 = obj2;
                        j2 = j;
                        n55Var2 = (n55) updatePersonalDictionary;
                        if (n55Var2.f31929a.f33011U) {
                            throw new SnippetSyncException("Failed to update snippet: " + n55Var2.f31929a.f33015v);
                        }
                        SnippetsDao snippetsDao3 = snippetsRepository2.snippetsDao;
                        this.L$0 = coroutineScope;
                        this.L$1 = snippetsRepository2;
                        this.L$2 = str4;
                        this.L$3 = str6;
                        this.L$4 = dictionaryWordEntity;
                        this.L$5 = str5;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.J$0 = j2;
                        this.label = 5;
                        str8 = str4;
                        if (snippetsDao3.updateSnippet(str8, str6, str5, j2, this) == coroutineSingletons) {
                        }
                        str11 = str8;
                        j3 = j2;
                        str10 = str6;
                        str9 = str5;
                        dictionaryWordEntity2 = dictionaryWordEntity;
                        DictionaryWordEntity dictionaryWordEntity42 = dictionaryWordEntity2;
                        str12 = str9;
                        String str182 = str11;
                        str13 = str10;
                        dictionaryWordEntity3 = dictionaryWordEntity42;
                        mutex = snippetsRepository2.snippetsCacheMutex;
                        this.L$0 = coroutineScope;
                        this.L$1 = snippetsRepository2;
                        this.L$2 = str182;
                        this.L$3 = str13;
                        this.L$4 = dictionaryWordEntity3;
                        this.L$5 = str12;
                        this.L$6 = mutex;
                        this.L$7 = null;
                        this.J$0 = j3;
                        this.label = 6;
                        if (mutex.mo15604g(this) != coroutineSingletons) {
                        }
                    }
                }
                return coroutineSingletons;
            case 1:
                str3 = (String) this.L$4;
                str = (String) this.L$3;
                String str20 = (String) this.L$2;
                SnippetsRepository snippetsRepository5 = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                str2 = str20;
                snippetsRepository = snippetsRepository5;
                byId = obj;
                dictionaryWordEntity = (DictionaryWordEntity) byId;
                if (dictionaryWordEntity != null) {
                }
                break;
            case 2:
                long j5 = this.J$0;
                String str21 = (String) this.L$5;
                DictionaryWordEntity dictionaryWordEntity6 = (DictionaryWordEntity) this.L$4;
                String str22 = (String) this.L$3;
                String str23 = (String) this.L$2;
                SnippetsRepository snippetsRepository6 = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                str7 = "Failed to update team snippet: ";
                str8 = str23;
                snippetsRepository2 = snippetsRepository6;
                dictionaryWordEntity = dictionaryWordEntity6;
                updateTeamDictionaryItem = obj;
                str5 = str21;
                str6 = str22;
                j2 = j5;
                n55Var = (n55) updateTeamDictionaryItem;
                if (n55Var.f31929a.f33011U) {
                }
                break;
            case 3:
                j3 = this.J$0;
                str9 = (String) this.L$5;
                dictionaryWordEntity2 = (DictionaryWordEntity) this.L$4;
                str10 = (String) this.L$3;
                str11 = (String) this.L$2;
                snippetsRepository2 = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                DictionaryWordEntity dictionaryWordEntity422 = dictionaryWordEntity2;
                str12 = str9;
                String str1822 = str11;
                str13 = str10;
                dictionaryWordEntity3 = dictionaryWordEntity422;
                mutex = snippetsRepository2.snippetsCacheMutex;
                this.L$0 = coroutineScope;
                this.L$1 = snippetsRepository2;
                this.L$2 = str1822;
                this.L$3 = str13;
                this.L$4 = dictionaryWordEntity3;
                this.L$5 = str12;
                this.L$6 = mutex;
                this.L$7 = null;
                this.J$0 = j3;
                this.label = 6;
                if (mutex.mo15604g(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            case 4:
                long j6 = this.J$0;
                str5 = (String) this.L$5;
                DictionaryWordEntity dictionaryWordEntity7 = (DictionaryWordEntity) this.L$4;
                String str24 = (String) this.L$3;
                String str25 = (String) this.L$2;
                SnippetsRepository snippetsRepository7 = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                str4 = str25;
                snippetsRepository2 = snippetsRepository7;
                dictionaryWordEntity = dictionaryWordEntity7;
                j = j6;
                updatePersonalDictionary = obj;
                str6 = str24;
                j2 = j;
                n55Var2 = (n55) updatePersonalDictionary;
                if (n55Var2.f31929a.f33011U) {
                }
                break;
            case 5:
                j3 = this.J$0;
                str9 = (String) this.L$5;
                dictionaryWordEntity2 = (DictionaryWordEntity) this.L$4;
                str10 = (String) this.L$3;
                str11 = (String) this.L$2;
                snippetsRepository2 = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                DictionaryWordEntity dictionaryWordEntity4222 = dictionaryWordEntity2;
                str12 = str9;
                String str18222 = str11;
                str13 = str10;
                dictionaryWordEntity3 = dictionaryWordEntity4222;
                mutex = snippetsRepository2.snippetsCacheMutex;
                this.L$0 = coroutineScope;
                this.L$1 = snippetsRepository2;
                this.L$2 = str18222;
                this.L$3 = str13;
                this.L$4 = dictionaryWordEntity3;
                this.L$5 = str12;
                this.L$6 = mutex;
                this.L$7 = null;
                this.J$0 = j3;
                this.label = 6;
                if (mutex.mo15604g(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            case 6:
                j3 = this.J$0;
                mutex2 = (Mutex) this.L$6;
                str12 = (String) this.L$5;
                dictionaryWordEntity3 = (DictionaryWordEntity) this.L$4;
                str13 = (String) this.L$3;
                str14 = (String) this.L$2;
                snippetsRepository3 = (SnippetsRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                long j42 = j3;
                String str192 = str12;
                DictionaryWordEntity dictionaryWordEntity52 = dictionaryWordEntity3;
                str15 = str13;
                list = snippetsRepository3.snippetsCache;
                if (list == null) {
                }
                snippetsRepository3.snippetsCache = arrayList;
                mutex2.mo15605p(null);
                FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Updated snippet: " + str15);
                m14747a = Unit.f27308a;
                u55 u55Var32 = Result.f27295e;
                return Result.m14742a(m14747a);
            default:
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository.java =====
package com.wispr.data.snippets;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.squareup.moshi.JsonAdapter;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.dictionary.DictionaryAdapters;
import com.wispr.data.dictionary.DictionaryApiProvider;
import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.data.dictionary.PersonalDictionaryResponse;
import com.wispr.data.dictionary.TeamDictionaryResponse;
import com.wispr.flow.openapi.apis.DictionaryApi;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.InterfaceC3808vu;
import p000.db0;
import p000.l61;
import p000.n55;
import p000.nv0;
import p000.ok0;
import p000.ra0;
import p000.sz0;
import p000.u55;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\u0004\b\u0013\u0010\u0011J!\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J!\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0 H\u0086@¢\u0006\u0004\b!\u0010\u001fJ&\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0 2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b$\u0010%J.\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0 2\u0006\u0010'\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b(\u0010)J\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0 2\u0006\u0010'\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b+\u0010\u001dJ\u0010\u0010-\u001a\u00020\nH\u0082@¢\u0006\u0004\b-\u0010\u001fJ\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0082@¢\u0006\u0004\b.\u0010\u001fJ\u001c\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0 H\u0082@¢\u0006\u0004\b/\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010C\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u00108RP\u0010I\u001a>\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020E F*\n\u0012\u0004\u0012\u00020E\u0018\u00010\u000e0\u000e F*\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020E F*\n\u0012\u0004\u0012\u00020E\u0018\u00010\u000e0\u000e\u0018\u00010D0D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HRP\u0010L\u001a>\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020J F*\n\u0012\u0004\u0012\u00020J\u0018\u00010\u000e0\u000e F*\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020J F*\n\u0012\u0004\u0012\u00020J\u0018\u00010\u000e0\u000e\u0018\u00010D0D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bK\u0010H¨\u0006M"}, m14736d2 = {"Lcom/wispr/data/snippets/SnippetsRepository;", "", "Lcom/wispr/data/snippets/SnippetsDao;", "snippetsDao", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/data/dictionary/DictionaryApiProvider;", "dictionaryApiProvider", "<init>", "(Lcom/wispr/data/snippets/SnippetsDao;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/data/dictionary/DictionaryApiProvider;)V", "", "cleanup", "()V", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "observeAll", "()Lkotlinx/coroutines/flow/Flow;", "observePersonal", "observeTeam", "", "query", "searchAll", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "searchPersonal", "searchTeam", "word", "", "existsByWord", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "getSnippetsForDictation", "(Lnv0;)Ljava/lang/Object;", "Lkotlin/Result;", "syncFromBackend-IoAF18A", "syncFromBackend", "expansion", "addSnippet-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "addSnippet", DiagnosticsEntry.ID_KEY, "updateSnippet-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "updateSnippet", "deleteSnippet-gIAlu-s", "deleteSnippet", "refreshSnippetsCache", "fetchPersonalSnippets", "fetchTeamSnippets-IoAF18A", "fetchTeamSnippets", "Lcom/wispr/data/snippets/SnippetsDao;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/sync/Mutex;", "syncMutex", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/Job;", "authListenerJob", "Lkotlinx/coroutines/Job;", "lastAuthenticatedUserId", "Ljava/lang/String;", "Lcom/wispr/flow/openapi/apis/DictionaryApi;", "dictionaryApi", "Lcom/wispr/flow/openapi/apis/DictionaryApi;", "snippetsCache", "Ljava/util/List;", "snippetsCacheMutex", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/wispr/data/dictionary/PersonalDictionaryResponse;", "kotlin.jvm.PlatformType", "getListAdapter", "()Lcom/squareup/moshi/JsonAdapter;", "listAdapter", "Lcom/wispr/data/dictionary/TeamDictionaryResponse;", "getTeamListAdapter", "teamListAdapter", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SnippetsRepository {
    private Job authListenerJob;
    private final AuthenticatorRepository authenticatorRepository;
    private final CoroutineScope coroutineScope;
    private final DictionaryApi dictionaryApi;
    private String lastAuthenticatedUserId;
    private volatile List<DictionaryWordEntity> snippetsCache;
    private final Mutex snippetsCacheMutex;
    private final SnippetsDao snippetsDao;
    private final Mutex syncMutex;

    public SnippetsRepository(SnippetsDao snippetsDao, AuthenticatorRepository authenticatorRepository, DictionaryApiProvider dictionaryApiProvider) {
        snippetsDao.getClass();
        authenticatorRepository.getClass();
        dictionaryApiProvider.getClass();
        this.snippetsDao = snippetsDao;
        this.authenticatorRepository = authenticatorRepository;
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        ContextScope m15287a = CoroutineScopeKt.m15287a(DefaultIoScheduler.f29260e.plus(SupervisorKt.m15376b()));
        this.coroutineScope = m15287a;
        this.syncMutex = new MutexImpl();
        this.dictionaryApi = dictionaryApiProvider.getApi();
        this.snippetsCacheMutex = new MutexImpl();
        this.authListenerJob = BuildersKt.m15240d(m15287a, null, null, new C17971(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPersonalSnippets(nv0<? super List<DictionaryWordEntity>> nv0Var) {
        SnippetsRepository$fetchPersonalSnippets$1 snippetsRepository$fetchPersonalSnippets$1;
        int i;
        n55 n55Var;
        if (nv0Var instanceof SnippetsRepository$fetchPersonalSnippets$1) {
            snippetsRepository$fetchPersonalSnippets$1 = (SnippetsRepository$fetchPersonalSnippets$1) nv0Var;
            int i2 = snippetsRepository$fetchPersonalSnippets$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsRepository$fetchPersonalSnippets$1.label = i2 - Integer.MIN_VALUE;
                Object obj = snippetsRepository$fetchPersonalSnippets$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsRepository$fetchPersonalSnippets$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DictionaryApi dictionaryApi = this.dictionaryApi;
                    snippetsRepository$fetchPersonalSnippets$1.label = 1;
                    obj = dictionaryApi.getPersonalDictionary(snippetsRepository$fetchPersonalSnippets$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                n55Var = (n55) obj;
                if (n55Var.f31929a.f33011U) {
                    throw new SnippetSyncException(xp5.m20978j(n55Var.f31929a.f33015v, "Failed to fetch personal snippets: "));
                }
                Object obj2 = n55Var.f31930b;
                if (obj2 == null) {
                    throw new SnippetSyncException("Empty response body");
                }
                List<PersonalDictionaryResponse> fromJsonValue = getListAdapter().fromJsonValue(obj2);
                if (fromJsonValue == null) {
                    fromJsonValue = EmptyList.f27311d;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : fromJsonValue) {
                    if (((PersonalDictionaryResponse) obj3).isSnippet()) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(ok0.m17613p(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((PersonalDictionaryResponse) it.next()).toEntity());
                }
                return arrayList2;
            }
        }
        snippetsRepository$fetchPersonalSnippets$1 = new SnippetsRepository$fetchPersonalSnippets$1(this, nv0Var);
        Object obj4 = snippetsRepository$fetchPersonalSnippets$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsRepository$fetchPersonalSnippets$1.label;
        if (i != 0) {
        }
        n55Var = (n55) obj4;
        if (n55Var.f31929a.f33011U) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046 A[Catch: Exception -> 0x00c8, CancellationException -> 0x00d0, TryCatch #2 {CancellationException -> 0x00d0, Exception -> 0x00c8, blocks: (B:10:0x0025, B:11:0x003e, B:13:0x0046, B:16:0x0062, B:18:0x0066, B:20:0x0074, B:22:0x0080, B:23:0x0082, B:24:0x008d, B:26:0x0093, B:29:0x00a0, B:34:0x00a4, B:35:0x00b3, B:37:0x00b9, B:43:0x0033), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062 A[Catch: Exception -> 0x00c8, CancellationException -> 0x00d0, TryCatch #2 {CancellationException -> 0x00d0, Exception -> 0x00c8, blocks: (B:10:0x0025, B:11:0x003e, B:13:0x0046, B:16:0x0062, B:18:0x0066, B:20:0x0074, B:22:0x0080, B:23:0x0082, B:24:0x008d, B:26:0x0093, B:29:0x00a0, B:34:0x00a4, B:35:0x00b3, B:37:0x00b9, B:43:0x0033), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: fetchTeamSnippets-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22691fetchTeamSnippetsIoAF18A(nv0<? super Result<? extends List<DictionaryWordEntity>>> nv0Var) {
        SnippetsRepository$fetchTeamSnippets$1 snippetsRepository$fetchTeamSnippets$1;
        int i;
        n55 n55Var;
        try {
            if (nv0Var instanceof SnippetsRepository$fetchTeamSnippets$1) {
                snippetsRepository$fetchTeamSnippets$1 = (SnippetsRepository$fetchTeamSnippets$1) nv0Var;
                int i2 = snippetsRepository$fetchTeamSnippets$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    snippetsRepository$fetchTeamSnippets$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = snippetsRepository$fetchTeamSnippets$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = snippetsRepository$fetchTeamSnippets$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        DictionaryApi dictionaryApi = this.dictionaryApi;
                        snippetsRepository$fetchTeamSnippets$1.label = 1;
                        obj = dictionaryApi.getTeamDictionary(snippetsRepository$fetchTeamSnippets$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                    }
                    n55Var = (n55) obj;
                    if (n55Var.f31929a.f33011U) {
                        u55 u55Var = Result.f27295e;
                        return AbstractC3244b.m14747a(new SnippetSyncException("Failed to fetch team snippets: " + n55Var.f31929a.f33015v));
                    }
                    Object obj2 = n55Var.f31930b;
                    if (obj2 == null) {
                        u55 u55Var2 = Result.f27295e;
                        return AbstractC3244b.m14747a(new SnippetSyncException("Empty team snippets response body"));
                    }
                    List<TeamDictionaryResponse> fromJsonValue = getTeamListAdapter().fromJsonValue(obj2);
                    if (fromJsonValue == null) {
                        fromJsonValue = EmptyList.f27311d;
                    }
                    u55 u55Var3 = Result.f27295e;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : fromJsonValue) {
                        if (((TeamDictionaryResponse) obj3).isSnippet()) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(ok0.m17613p(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((TeamDictionaryResponse) it.next()).toEntity());
                    }
                    return arrayList2;
                }
            }
            if (i != 0) {
            }
            n55Var = (n55) obj;
            if (n55Var.f31929a.f33011U) {
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            u55 u55Var4 = Result.f27295e;
            return AbstractC3244b.m14747a(e2);
        }
        snippetsRepository$fetchTeamSnippets$1 = new SnippetsRepository$fetchTeamSnippets$1(this, nv0Var);
        Object obj4 = snippetsRepository$fetchTeamSnippets$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsRepository$fetchTeamSnippets$1.label;
    }

    private final JsonAdapter<List<PersonalDictionaryResponse>> getListAdapter() {
        return DictionaryAdapters.INSTANCE.getPersonalListAdapter();
    }

    private final JsonAdapter<List<TeamDictionaryResponse>> getTeamListAdapter() {
        return DictionaryAdapters.INSTANCE.getTeamListAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004d, code lost:
    
        if (r8.mo15604g(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshSnippetsCache(nv0<? super Unit> nv0Var) {
        SnippetsRepository$refreshSnippetsCache$1 snippetsRepository$refreshSnippetsCache$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        DefaultIoScheduler defaultIoScheduler;
        SnippetsRepository$refreshSnippetsCache$2$1 snippetsRepository$refreshSnippetsCache$2$1;
        try {
            if (nv0Var instanceof SnippetsRepository$refreshSnippetsCache$1) {
                snippetsRepository$refreshSnippetsCache$1 = (SnippetsRepository$refreshSnippetsCache$1) nv0Var;
                int i2 = snippetsRepository$refreshSnippetsCache$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    snippetsRepository$refreshSnippetsCache$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = snippetsRepository$refreshSnippetsCache$1.result;
                    coroutineSingletons = CoroutineSingletons.f27361d;
                    i = snippetsRepository$refreshSnippetsCache$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.snippetsCacheMutex;
                        snippetsRepository$refreshSnippetsCache$1.L$0 = mutex;
                        snippetsRepository$refreshSnippetsCache$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) snippetsRepository$refreshSnippetsCache$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                mutex2.mo15605p(null);
                                return Unit.f27308a;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        Mutex mutex3 = (Mutex) snippetsRepository$refreshSnippetsCache$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex3;
                    }
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    defaultIoScheduler = DefaultIoScheduler.f29260e;
                    snippetsRepository$refreshSnippetsCache$2$1 = new SnippetsRepository$refreshSnippetsCache$2$1(this, null);
                    snippetsRepository$refreshSnippetsCache$1.L$0 = mutex;
                    snippetsRepository$refreshSnippetsCache$1.label = 2;
                    if (BuildersKt.m15243g(defaultIoScheduler, snippetsRepository$refreshSnippetsCache$2$1, snippetsRepository$refreshSnippetsCache$1) != coroutineSingletons) {
                        mutex2 = mutex;
                        mutex2.mo15605p(null);
                        return Unit.f27308a;
                    }
                    return coroutineSingletons;
                }
            }
            DefaultScheduler defaultScheduler2 = Dispatchers.f28594a;
            defaultIoScheduler = DefaultIoScheduler.f29260e;
            snippetsRepository$refreshSnippetsCache$2$1 = new SnippetsRepository$refreshSnippetsCache$2$1(this, null);
            snippetsRepository$refreshSnippetsCache$1.L$0 = mutex;
            snippetsRepository$refreshSnippetsCache$1.label = 2;
            if (BuildersKt.m15243g(defaultIoScheduler, snippetsRepository$refreshSnippetsCache$2$1, snippetsRepository$refreshSnippetsCache$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.mo15605p(null);
            throw th;
        }
        snippetsRepository$refreshSnippetsCache$1 = new SnippetsRepository$refreshSnippetsCache$1(this, nv0Var);
        Object obj2 = snippetsRepository$refreshSnippetsCache$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = snippetsRepository$refreshSnippetsCache$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: addSnippet-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22692addSnippet0E7RQCE(String str, String str2, nv0<? super Result<DictionaryWordEntity>> nv0Var) {
        SnippetsRepository$addSnippet$1 snippetsRepository$addSnippet$1;
        int i;
        if (nv0Var instanceof SnippetsRepository$addSnippet$1) {
            snippetsRepository$addSnippet$1 = (SnippetsRepository$addSnippet$1) nv0Var;
            int i2 = snippetsRepository$addSnippet$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsRepository$addSnippet$1.label = i2 - Integer.MIN_VALUE;
                Object obj = snippetsRepository$addSnippet$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsRepository$addSnippet$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    SnippetsRepository$addSnippet$2 snippetsRepository$addSnippet$2 = new SnippetsRepository$addSnippet$2(str, str2, this, null);
                    snippetsRepository$addSnippet$1.L$0 = null;
                    snippetsRepository$addSnippet$1.L$1 = null;
                    snippetsRepository$addSnippet$1.label = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, snippetsRepository$addSnippet$2, snippetsRepository$addSnippet$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                return ((Result) obj).f27296d;
            }
        }
        snippetsRepository$addSnippet$1 = new SnippetsRepository$addSnippet$1(this, nv0Var);
        Object obj2 = snippetsRepository$addSnippet$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsRepository$addSnippet$1.label;
        if (i != 0) {
        }
        return ((Result) obj2).f27296d;
    }

    public final void cleanup() {
        CoroutineScopeKt.m15288b(this.coroutineScope, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: deleteSnippet-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22693deleteSnippetgIAlus(String str, nv0<? super Result<Unit>> nv0Var) {
        SnippetsRepository$deleteSnippet$1 snippetsRepository$deleteSnippet$1;
        int i;
        if (nv0Var instanceof SnippetsRepository$deleteSnippet$1) {
            snippetsRepository$deleteSnippet$1 = (SnippetsRepository$deleteSnippet$1) nv0Var;
            int i2 = snippetsRepository$deleteSnippet$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsRepository$deleteSnippet$1.label = i2 - Integer.MIN_VALUE;
                Object obj = snippetsRepository$deleteSnippet$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsRepository$deleteSnippet$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    SnippetsRepository$deleteSnippet$2 snippetsRepository$deleteSnippet$2 = new SnippetsRepository$deleteSnippet$2(this, str, null);
                    snippetsRepository$deleteSnippet$1.L$0 = null;
                    snippetsRepository$deleteSnippet$1.label = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, snippetsRepository$deleteSnippet$2, snippetsRepository$deleteSnippet$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                return ((Result) obj).f27296d;
            }
        }
        snippetsRepository$deleteSnippet$1 = new SnippetsRepository$deleteSnippet$1(this, nv0Var);
        Object obj2 = snippetsRepository$deleteSnippet$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsRepository$deleteSnippet$1.label;
        if (i != 0) {
        }
        return ((Result) obj2).f27296d;
    }

    public final Object existsByWord(String str, nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new SnippetsRepository$existsByWord$2(this, str, null), nv0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0052, code lost:
    
        if (r8.mo15604g(r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #0 {all -> 0x0075, blocks: (B:26:0x0055, B:28:0x0059), top: B:25:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getSnippetsForDictation(nv0<? super List<DictionaryWordEntity>> nv0Var) {
        SnippetsRepository$getSnippetsForDictation$1 snippetsRepository$getSnippetsForDictation$1;
        int i;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        List<DictionaryWordEntity> list;
        try {
            if (nv0Var instanceof SnippetsRepository$getSnippetsForDictation$1) {
                snippetsRepository$getSnippetsForDictation$1 = (SnippetsRepository$getSnippetsForDictation$1) nv0Var;
                int i2 = snippetsRepository$getSnippetsForDictation$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    snippetsRepository$getSnippetsForDictation$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = snippetsRepository$getSnippetsForDictation$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = snippetsRepository$getSnippetsForDictation$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        List<DictionaryWordEntity> list2 = this.snippetsCache;
                        if (list2 != null) {
                            return list2;
                        }
                        mutex = this.snippetsCacheMutex;
                        snippetsRepository$getSnippetsForDictation$1.L$0 = mutex;
                        snippetsRepository$getSnippetsForDictation$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) snippetsRepository$getSnippetsForDictation$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                list = (List) obj;
                                mutex = mutex2;
                                mutex.mo15605p(null);
                                return list;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        Mutex mutex3 = (Mutex) snippetsRepository$getSnippetsForDictation$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex3;
                    }
                    list = this.snippetsCache;
                    if (list == null) {
                        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                        SnippetsRepository$getSnippetsForDictation$3$1 snippetsRepository$getSnippetsForDictation$3$1 = new SnippetsRepository$getSnippetsForDictation$3$1(this, null);
                        snippetsRepository$getSnippetsForDictation$1.L$0 = mutex;
                        snippetsRepository$getSnippetsForDictation$1.label = 2;
                        Object m15243g = BuildersKt.m15243g(defaultIoScheduler, snippetsRepository$getSnippetsForDictation$3$1, snippetsRepository$getSnippetsForDictation$1);
                        if (m15243g != coroutineSingletons) {
                            Mutex mutex4 = mutex;
                            obj = m15243g;
                            mutex2 = mutex4;
                            list = (List) obj;
                            mutex = mutex2;
                        }
                        return coroutineSingletons;
                    }
                    mutex.mo15605p(null);
                    return list;
                }
            }
            list = this.snippetsCache;
            if (list == null) {
            }
            mutex.mo15605p(null);
            return list;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.mo15605p(null);
            throw th;
        }
        snippetsRepository$getSnippetsForDictation$1 = new SnippetsRepository$getSnippetsForDictation$1(this, nv0Var);
        Object obj2 = snippetsRepository$getSnippetsForDictation$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsRepository$getSnippetsForDictation$1.label;
        if (i != 0) {
        }
    }

    public final Flow<List<DictionaryWordEntity>> observeAll() {
        return this.snippetsDao.observeAll();
    }

    public final Flow<List<DictionaryWordEntity>> observePersonal() {
        return SnippetsDao.observePersonal$default(this.snippetsDao, null, 1, null);
    }

    public final Flow<List<DictionaryWordEntity>> observeTeam() {
        return SnippetsDao.observeTeam$default(this.snippetsDao, null, 1, null);
    }

    public final Flow<List<DictionaryWordEntity>> searchAll(String query) {
        query.getClass();
        return this.snippetsDao.searchAll(query);
    }

    public final Flow<List<DictionaryWordEntity>> searchPersonal(String query) {
        query.getClass();
        return SnippetsDao.searchPersonal$default(this.snippetsDao, query, null, 2, null);
    }

    public final Flow<List<DictionaryWordEntity>> searchTeam(String query) {
        query.getClass();
        return SnippetsDao.searchTeam$default(this.snippetsDao, query, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: syncFromBackend-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22694syncFromBackendIoAF18A(nv0<? super Result<Unit>> nv0Var) {
        SnippetsRepository$syncFromBackend$1 snippetsRepository$syncFromBackend$1;
        int i;
        if (nv0Var instanceof SnippetsRepository$syncFromBackend$1) {
            snippetsRepository$syncFromBackend$1 = (SnippetsRepository$syncFromBackend$1) nv0Var;
            int i2 = snippetsRepository$syncFromBackend$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsRepository$syncFromBackend$1.label = i2 - Integer.MIN_VALUE;
                Object obj = snippetsRepository$syncFromBackend$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsRepository$syncFromBackend$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    SnippetsRepository$syncFromBackend$2 snippetsRepository$syncFromBackend$2 = new SnippetsRepository$syncFromBackend$2(this, null);
                    snippetsRepository$syncFromBackend$1.label = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, snippetsRepository$syncFromBackend$2, snippetsRepository$syncFromBackend$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                return ((Result) obj).f27296d;
            }
        }
        snippetsRepository$syncFromBackend$1 = new SnippetsRepository$syncFromBackend$1(this, nv0Var);
        Object obj2 = snippetsRepository$syncFromBackend$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsRepository$syncFromBackend$1.label;
        if (i != 0) {
        }
        return ((Result) obj2).f27296d;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: updateSnippet-BWLJW6A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22695updateSnippetBWLJW6A(String str, String str2, String str3, nv0<? super Result<Unit>> nv0Var) {
        SnippetsRepository$updateSnippet$1 snippetsRepository$updateSnippet$1;
        int i;
        if (nv0Var instanceof SnippetsRepository$updateSnippet$1) {
            snippetsRepository$updateSnippet$1 = (SnippetsRepository$updateSnippet$1) nv0Var;
            int i2 = snippetsRepository$updateSnippet$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsRepository$updateSnippet$1.label = i2 - Integer.MIN_VALUE;
                Object obj = snippetsRepository$updateSnippet$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsRepository$updateSnippet$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    SnippetsRepository$updateSnippet$2 snippetsRepository$updateSnippet$2 = new SnippetsRepository$updateSnippet$2(this, str, str2, str3, null);
                    snippetsRepository$updateSnippet$1.L$0 = null;
                    snippetsRepository$updateSnippet$1.L$1 = null;
                    snippetsRepository$updateSnippet$1.L$2 = null;
                    snippetsRepository$updateSnippet$1.label = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, snippetsRepository$updateSnippet$2, snippetsRepository$updateSnippet$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                return ((Result) obj).f27296d;
            }
        }
        snippetsRepository$updateSnippet$1 = new SnippetsRepository$updateSnippet$1(this, nv0Var);
        Object obj2 = snippetsRepository$updateSnippet$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsRepository$updateSnippet$1.label;
        if (i != 0) {
        }
        return ((Result) obj2).f27296d;
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.data.snippets.SnippetsRepository$1", m19201f = "SnippetsRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_KHMER_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.data.snippets.SnippetsRepository$1 */
    public static final class C17971 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C17971(nv0<? super C17971> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C17971 c17971 = SnippetsRepository.this.new C17971(nv0Var);
            c17971.L$0 = obj;
            return c17971;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17971) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<InterfaceC3808vu> m5132g0 = SnippetsRepository.this.authenticatorRepository.m5132g0();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(SnippetsRepository.this, coroutineScope);
                this.L$0 = null;
                this.label = 1;
                if (m5132g0.collect(anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            l61.m15835b();
            return null;
        }

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        /* renamed from: com.wispr.data.snippets.SnippetsRepository$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements FlowCollector {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ SnippetsRepository this$0;

            public AnonymousClass1(SnippetsRepository snippetsRepository, CoroutineScope coroutineScope) {
                this.this$0 = snippetsRepository;
                this.$$this$launch = coroutineScope;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(5:5|6|7|(1:(1:(1:(8:12|13|14|15|(1:17)|18|19|20)(2:23|24))(6:25|26|(1:28)|29|19|20))(9:30|31|32|33|34|(1:36)|37|(1:39)|40))(4:47|(3:49|(4:51|(1:55)|56|(4:58|59|60|(7:62|33|34|(0)|37|(0)|40))(1:66))(2:67|(2:69|70)(1:72))|43)|74|75)|41))|78|6|7|(0)(0)|41|(1:(0))) */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x00fa, code lost:
            
                if (r9 == r1) goto L67;
             */
            /* JADX WARN: Code restructure failed: missing block: B:71:0x0136, code lost:
            
                if (r9.deleteAllSnippets(r0) == r1) goto L67;
             */
            /* JADX WARN: Code restructure failed: missing block: B:73:0x015b, code lost:
            
                if ((r9 instanceof p000.InterfaceC3808vu.c) != false) goto L77;
             */
            /* JADX WARN: Code restructure failed: missing block: B:76:0x0037, code lost:
            
                r9 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:77:0x013e, code lost:
            
                r10 = kotlin.Result.f27295e;
                r9 = kotlin.AbstractC3244b.m14747a(r9);
             */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00d9  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0065  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                SnippetsRepository$1$1$emit$1 snippetsRepository$1$1$emit$1;
                int i;
                int i2;
                String str;
                int i3;
                SnippetsDao snippetsDao;
                Object m14747a;
                Object m22694syncFromBackendIoAF18A;
                Throwable m14743b;
                if (nv0Var instanceof SnippetsRepository$1$1$emit$1) {
                    snippetsRepository$1$1$emit$1 = (SnippetsRepository$1$1$emit$1) nv0Var;
                    int i4 = snippetsRepository$1$1$emit$1.label;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        snippetsRepository$1$1$emit$1.label = i4 - Integer.MIN_VALUE;
                        Object obj = snippetsRepository$1$1$emit$1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = snippetsRepository$1$1$emit$1.label;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            i2 = 0;
                            Objects.checkIndex(0, 4);
                            if (interfaceC3808vu != null) {
                                if (interfaceC3808vu instanceof InterfaceC3808vu.a) {
                                    String m5142q0 = this.this$0.authenticatorRepository.m5142q0();
                                    if (this.this$0.lastAuthenticatedUserId != null && !Intrinsics.m14858c(m5142q0, this.this$0.lastAuthenticatedUserId)) {
                                        i2 = 1;
                                    }
                                    SnippetsRepository snippetsRepository = this.this$0;
                                    if (i2 != 0) {
                                        snippetsRepository.snippetsCache = null;
                                        SnippetsRepository snippetsRepository2 = this.this$0;
                                        try {
                                            u55 u55Var = Result.f27295e;
                                            snippetsDao = snippetsRepository2.snippetsDao;
                                            snippetsRepository$1$1$emit$1.L$0 = null;
                                            snippetsRepository$1$1$emit$1.L$1 = m5142q0;
                                            snippetsRepository$1$1$emit$1.L$2 = null;
                                            snippetsRepository$1$1$emit$1.I$0 = i2;
                                            snippetsRepository$1$1$emit$1.label = 1;
                                        } catch (Throwable th) {
                                            th = th;
                                            int i5 = i2;
                                            str = m5142q0;
                                            i3 = i5;
                                            u55 u55Var2 = Result.f27295e;
                                            m14747a = AbstractC3244b.m14747a(th);
                                            SnippetsRepository snippetsRepository3 = this.this$0;
                                            if (!(m14747a instanceof Result.Failure)) {
                                            }
                                            CoroutineScope coroutineScope = this.$$this$launch;
                                            m14743b = Result.m14743b(m14747a);
                                            if (m14743b != null) {
                                            }
                                            Result.m14742a(m14747a);
                                            i2 = i3;
                                            SnippetsRepository snippetsRepository4 = this.this$0;
                                            snippetsRepository$1$1$emit$1.L$0 = null;
                                            snippetsRepository$1$1$emit$1.L$1 = null;
                                            snippetsRepository$1$1$emit$1.L$2 = null;
                                            snippetsRepository$1$1$emit$1.I$0 = i2;
                                            snippetsRepository$1$1$emit$1.label = 2;
                                            m22694syncFromBackendIoAF18A = snippetsRepository4.m22694syncFromBackendIoAF18A(snippetsRepository$1$1$emit$1);
                                        }
                                        if (snippetsDao.deleteAllSnippets(snippetsRepository$1$1$emit$1) != coroutineSingletons) {
                                            int i6 = i2;
                                            str = m5142q0;
                                            i3 = i6;
                                            m14747a = Unit.f27308a;
                                            u55 u55Var3 = Result.f27295e;
                                            SnippetsRepository snippetsRepository32 = this.this$0;
                                            if (!(m14747a instanceof Result.Failure)) {
                                            }
                                            CoroutineScope coroutineScope2 = this.$$this$launch;
                                            m14743b = Result.m14743b(m14747a);
                                            if (m14743b != null) {
                                            }
                                            Result.m14742a(m14747a);
                                            i2 = i3;
                                        }
                                    } else {
                                        snippetsRepository.lastAuthenticatedUserId = m5142q0;
                                    }
                                } else if (interfaceC3808vu instanceof InterfaceC3808vu.b) {
                                    this.this$0.lastAuthenticatedUserId = null;
                                    this.this$0.snippetsCache = null;
                                    SnippetsRepository snippetsRepository5 = this.this$0;
                                    u55 u55Var4 = Result.f27295e;
                                    SnippetsDao snippetsDao2 = snippetsRepository5.snippetsDao;
                                    snippetsRepository$1$1$emit$1.L$0 = null;
                                    snippetsRepository$1$1$emit$1.L$1 = null;
                                    snippetsRepository$1$1$emit$1.label = 3;
                                }
                                return coroutineSingletons;
                            }
                            ra0.m18540d();
                            return null;
                        }
                        if (i != 1) {
                            if (i == 2) {
                                AbstractC3244b.m14748b(obj);
                                m22694syncFromBackendIoAF18A = ((Result) obj).f27296d;
                                CoroutineScope coroutineScope3 = this.$$this$launch;
                                Throwable m14743b2 = Result.m14743b(m22694syncFromBackendIoAF18A);
                                if (m14743b2 != null) {
                                    db0.m9175y("Failed to sync snippets after auth update: ", m14743b2.getMessage(), KotlinExtensionKt.tag(coroutineScope3), m14743b2);
                                }
                                Result.m14742a(m22694syncFromBackendIoAF18A);
                                return Unit.f27308a;
                            }
                            if (i != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            AbstractC3244b.m14748b(obj);
                            Object m14747a2 = Unit.f27308a;
                            u55 u55Var5 = Result.f27295e;
                            CoroutineScope coroutineScope4 = this.$$this$launch;
                            Throwable m14743b3 = Result.m14743b(m14747a2);
                            if (m14743b3 != null) {
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope4), "Failed to clear snippets on sign out", m14743b3);
                            }
                            Result.m14742a(m14747a2);
                            return Unit.f27308a;
                        }
                        i3 = snippetsRepository$1$1$emit$1.I$0;
                        str = (String) snippetsRepository$1$1$emit$1.L$1;
                        try {
                            AbstractC3244b.m14748b(obj);
                            m14747a = Unit.f27308a;
                            u55 u55Var32 = Result.f27295e;
                        } catch (Throwable th2) {
                            th = th2;
                            u55 u55Var22 = Result.f27295e;
                            m14747a = AbstractC3244b.m14747a(th);
                            SnippetsRepository snippetsRepository322 = this.this$0;
                            if (!(m14747a instanceof Result.Failure)) {
                            }
                            CoroutineScope coroutineScope22 = this.$$this$launch;
                            m14743b = Result.m14743b(m14747a);
                            if (m14743b != null) {
                            }
                            Result.m14742a(m14747a);
                            i2 = i3;
                            SnippetsRepository snippetsRepository42 = this.this$0;
                            snippetsRepository$1$1$emit$1.L$0 = null;
                            snippetsRepository$1$1$emit$1.L$1 = null;
                            snippetsRepository$1$1$emit$1.L$2 = null;
                            snippetsRepository$1$1$emit$1.I$0 = i2;
                            snippetsRepository$1$1$emit$1.label = 2;
                            m22694syncFromBackendIoAF18A = snippetsRepository42.m22694syncFromBackendIoAF18A(snippetsRepository$1$1$emit$1);
                        }
                        SnippetsRepository snippetsRepository3222 = this.this$0;
                        if (!(m14747a instanceof Result.Failure)) {
                            snippetsRepository3222.lastAuthenticatedUserId = str;
                        }
                        CoroutineScope coroutineScope222 = this.$$this$launch;
                        m14743b = Result.m14743b(m14747a);
                        if (m14743b != null) {
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope222), "Failed to clear snippets on user change", m14743b);
                        }
                        Result.m14742a(m14747a);
                        i2 = i3;
                        SnippetsRepository snippetsRepository422 = this.this$0;
                        snippetsRepository$1$1$emit$1.L$0 = null;
                        snippetsRepository$1$1$emit$1.L$1 = null;
                        snippetsRepository$1$1$emit$1.L$2 = null;
                        snippetsRepository$1$1$emit$1.I$0 = i2;
                        snippetsRepository$1$1$emit$1.label = 2;
                        m22694syncFromBackendIoAF18A = snippetsRepository422.m22694syncFromBackendIoAF18A(snippetsRepository$1$1$emit$1);
                    }
                }
                snippetsRepository$1$1$emit$1 = new SnippetsRepository$1$1$emit$1(this, nv0Var);
                Object obj2 = snippetsRepository$1$1$emit$1.result;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
                i = snippetsRepository$1$1$emit$1.label;
                if (i != 0) {
                }
                SnippetsRepository snippetsRepository4222 = this.this$0;
                snippetsRepository$1$1$emit$1.L$0 = null;
                snippetsRepository$1$1$emit$1.L$1 = null;
                snippetsRepository$1$1$emit$1.L$2 = null;
                snippetsRepository$1$1$emit$1.I$0 = i2;
                snippetsRepository$1$1$emit$1.label = 2;
                m22694syncFromBackendIoAF18A = snippetsRepository4222.m22694syncFromBackendIoAF18A(snippetsRepository$1$1$emit$1);
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, nv0 nv0Var) {
                return emit((InterfaceC3808vu) obj, (nv0<? super Unit>) nv0Var);
            }
        }
    }
}

// ===== FILE: com/wispr/data/snippets/SnippetsRepository_Factory.java =====
package com.wispr.data.snippets;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.dictionary.DictionaryApiProvider;
import p000.xw4;

/* loaded from: classes2.dex */
public final class SnippetsRepository_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 dictionaryApiProvider;
    private final xw4 snippetsDaoProvider;

    private SnippetsRepository_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        this.snippetsDaoProvider = xw4Var;
        this.authenticatorRepositoryProvider = xw4Var2;
        this.dictionaryApiProvider = xw4Var3;
    }

    public static SnippetsRepository_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        return new SnippetsRepository_Factory(xw4Var, xw4Var2, xw4Var3);
    }

    public static SnippetsRepository newInstance(SnippetsDao snippetsDao, AuthenticatorRepository authenticatorRepository, DictionaryApiProvider dictionaryApiProvider) {
        return new SnippetsRepository(snippetsDao, authenticatorRepository, dictionaryApiProvider);
    }

    @Override // p000.yw4
    public SnippetsRepository get() {
        return newInstance((SnippetsDao) this.snippetsDaoProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (DictionaryApiProvider) this.dictionaryApiProvider.get());
    }
}
