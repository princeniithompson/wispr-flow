
// ===== FILE: com/wispr/p010ui/payment/wordlimit/WordLimitActionCardSpec.java =====
package com.wispr.p010ui.payment.wordlimit;

import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.payment.wordlimit.WeeklyWordLimits;
import com.wispr.payment.wordlimit.WordLimitState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.ny4;
import p000.ra0;
import p000.sx2;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013Ê\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001f"}, m14736d2 = {"Lcom/wispr/ui/payment/wordlimit/WordLimitActionCardSpec;", "", "kind", "Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "words", "", "progress", "", "analyticsCard", "", "<init>", "(Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;IFLjava/lang/String;)V", "getKind", "()Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "getWords", "()I", "getProgress", "()F", "getAnalyticsCard", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class WordLimitActionCardSpec {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String analyticsCard;
    private final WordLimitSheetKind kind;
    private final float progress;
    private final int words;

    public WordLimitActionCardSpec(WordLimitSheetKind wordLimitSheetKind, int i, float f, String str) {
        wordLimitSheetKind.getClass();
        str.getClass();
        this.kind = wordLimitSheetKind;
        this.words = i;
        this.progress = f;
        this.analyticsCard = str;
    }

    public static /* synthetic */ WordLimitActionCardSpec copy$default(WordLimitActionCardSpec wordLimitActionCardSpec, WordLimitSheetKind wordLimitSheetKind, int i, float f, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            wordLimitSheetKind = wordLimitActionCardSpec.kind;
        }
        if ((i2 & 2) != 0) {
            i = wordLimitActionCardSpec.words;
        }
        if ((i2 & 4) != 0) {
            f = wordLimitActionCardSpec.progress;
        }
        if ((i2 & 8) != 0) {
            str = wordLimitActionCardSpec.analyticsCard;
        }
        return wordLimitActionCardSpec.copy(wordLimitSheetKind, i, f, str);
    }

    /* renamed from: component1, reason: from getter */
    public final WordLimitSheetKind getKind() {
        return this.kind;
    }

    /* renamed from: component2, reason: from getter */
    public final int getWords() {
        return this.words;
    }

    /* renamed from: component3, reason: from getter */
    public final float getProgress() {
        return this.progress;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAnalyticsCard() {
        return this.analyticsCard;
    }

    public final WordLimitActionCardSpec copy(WordLimitSheetKind kind, int words, float progress, String analyticsCard) {
        kind.getClass();
        analyticsCard.getClass();
        return new WordLimitActionCardSpec(kind, words, progress, analyticsCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordLimitActionCardSpec)) {
            return false;
        }
        WordLimitActionCardSpec wordLimitActionCardSpec = (WordLimitActionCardSpec) other;
        return this.kind == wordLimitActionCardSpec.kind && this.words == wordLimitActionCardSpec.words && Float.compare(this.progress, wordLimitActionCardSpec.progress) == 0 && Intrinsics.m14858c(this.analyticsCard, wordLimitActionCardSpec.analyticsCard);
    }

    public final String getAnalyticsCard() {
        return this.analyticsCard;
    }

    public final WordLimitSheetKind getKind() {
        return this.kind;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final int getWords() {
        return this.words;
    }

    public int hashCode() {
        return this.analyticsCard.hashCode() + db0.m9151a(sx2.m19169a(this.words, this.kind.hashCode() * 31, 31), 31, this.progress);
    }

    public String toString() {
        return "WordLimitActionCardSpec(kind=" + this.kind + ", words=" + this.words + ", progress=" + this.progress + ", analyticsCard=" + this.analyticsCard + ")";
    }

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/ui/payment/wordlimit/WordLimitActionCardSpec$Companion;", "", "<init>", "()V", "from", "Lcom/wispr/ui/payment/wordlimit/WordLimitActionCardSpec;", "state", "Lcom/wispr/payment/wordlimit/WordLimitState;", "limits", "Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WordLimitActionCardSpec from(WordLimitState state, WeeklyWordLimits limits) {
            int wordsUsed;
            state.getClass();
            limits.getClass();
            Pair<WordLimitSheetKind, Integer> copyKind = WordLimitCopyKt.toCopyKind(state);
            if (copyKind == null) {
                return null;
            }
            WordLimitSheetKind wordLimitSheetKind = (WordLimitSheetKind) copyKind.f27293d;
            int intValue = ((Number) copyKind.f27294e).intValue();
            if (state instanceof WordLimitState.Warning) {
                wordsUsed = ((WordLimitState.Warning) state).getWordsUsed();
            } else if (state instanceof WordLimitState.Exhausted) {
                wordsUsed = ((WordLimitState.Exhausted) state).getWordsUsed();
            } else {
                if (!(state instanceof WordLimitState.HardCapped)) {
                    if (!Intrinsics.m14858c(state, WordLimitState.None.INSTANCE) && !Intrinsics.m14858c(state, WordLimitState.Unknown.INSTANCE)) {
                        ra0.m18540d();
                    }
                    return null;
                }
                wordsUsed = ((WordLimitState.HardCapped) state).getWordsUsed();
            }
            return new WordLimitActionCardSpec(wordLimitSheetKind, intValue, ny4.m17293e(wordsUsed / limits.getSoft(), 0.0f, 1.0f), wordLimitSheetKind == WordLimitSheetKind.WARNING ? MonetizationViewModel.CARD_WORDS_LEFT : MonetizationViewModel.CARD_NO_WORDS);
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/p010ui/payment/wordlimit/WordLimitActionCardSpecKt.java =====
package com.wispr.p010ui.payment.wordlimit;

import android.content.res.Resources;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.view.WordLimitActionCard;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.C2443hi;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a<\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006\n"}, m14736d2 = {"toActionCard", "Lcom/wispr/ui/view/WordLimitActionCard;", "Lcom/wispr/ui/payment/wordlimit/WordLimitActionCardSpec;", "resources", "Landroid/content/res/Resources;", "onCtaClick", "Lkotlin/Function0;", "", "onDismiss", "onViewed", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WordLimitActionCardSpecKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WordLimitSheetKind.values().length];
            try {
                iArr[WordLimitSheetKind.WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordLimitSheetKind.SOFT_LIMIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordLimitSheetKind.HARD_CAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final WordLimitActionCard toActionCard(WordLimitActionCardSpec wordLimitActionCardSpec, Resources resources, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        wordLimitActionCardSpec.getClass();
        resources.getClass();
        function0.getClass();
        function02.getClass();
        function03.getClass();
        WordLimitCopy resolveWordLimitCopy = WordLimitCopyKt.resolveWordLimitCopy(resources, wordLimitActionCardSpec.getKind());
        C2443hi c2443hi = new C2443hi(resolveWordLimitCopy.getTitle());
        C2443hi c2443hi2 = new C2443hi(resolveWordLimitCopy.getBody());
        String string = resources.getString(C1966R.string.dismiss_content_description);
        string.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[wordLimitActionCardSpec.getKind().ordinal()];
        if (i == 1) {
            return new WordLimitActionCard.WordsRemainingCard(c2443hi, c2443hi2, resolveWordLimitCopy.getCtaLabel(), function0, wordLimitActionCardSpec.getProgress(), function03, function02, string);
        }
        if (i == 2) {
            return new WordLimitActionCard.NoWordsRemainingCard(c2443hi, c2443hi2, resolveWordLimitCopy.getCtaLabel(), function0, wordLimitActionCardSpec.getProgress(), function03, function02, string);
        }
        if (i == 3) {
            return new WordLimitActionCard.HardCapCard(c2443hi, c2443hi2, resolveWordLimitCopy.getCtaLabel(), function0, wordLimitActionCardSpec.getProgress(), function03, function02, string);
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/payment/wordlimit/WordLimitCopy.java =====
package com.wispr.p010ui.payment.wordlimit;

import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/ui/payment/wordlimit/WordLimitCopy;", "", CustomerIOPushNotificationHandler.TITLE_KEY, "", CustomerIOPushNotificationHandler.BODY_KEY, "ctaLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "getCtaLabel", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class WordLimitCopy {
    public static final int $stable = 0;
    private final String body;
    private final String ctaLabel;
    private final String title;

    public WordLimitCopy(String str, String str2, String str3) {
        xp5.m20991w(str, str2, str3);
        this.title = str;
        this.body = str2;
        this.ctaLabel = str3;
    }

    public static /* synthetic */ WordLimitCopy copy$default(WordLimitCopy wordLimitCopy, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wordLimitCopy.title;
        }
        if ((i & 2) != 0) {
            str2 = wordLimitCopy.body;
        }
        if ((i & 4) != 0) {
            str3 = wordLimitCopy.ctaLabel;
        }
        return wordLimitCopy.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final WordLimitCopy copy(String title, String body, String ctaLabel) {
        title.getClass();
        body.getClass();
        ctaLabel.getClass();
        return new WordLimitCopy(title, body, ctaLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordLimitCopy)) {
            return false;
        }
        WordLimitCopy wordLimitCopy = (WordLimitCopy) other;
        return Intrinsics.m14858c(this.title, wordLimitCopy.title) && Intrinsics.m14858c(this.body, wordLimitCopy.body) && Intrinsics.m14858c(this.ctaLabel, wordLimitCopy.ctaLabel);
    }

    public final String getBody() {
        return this.body;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.ctaLabel.hashCode() + xp5.m20974f(this.title.hashCode() * 31, this.body, 31);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.body;
        return db0.m9165o(AbstractC2387g.m11491m("WordLimitCopy(title=", str, ", body=", str2, ", ctaLabel="), this.ctaLabel, ")");
    }
}

// ===== FILE: com/wispr/p010ui/payment/wordlimit/WordLimitCopyKt.java =====
package com.wispr.p010ui.payment.wordlimit;

import android.content.res.Resources;
import com.wispr.p010ui.C1966R;
import com.wispr.payment.wordlimit.WordLimitState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0018\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007*\u00020\t¨\u0006\n"}, m14736d2 = {"resolveWordLimitCopy", "Lcom/wispr/ui/payment/wordlimit/WordLimitCopy;", "resources", "Landroid/content/res/Resources;", "kind", "Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "toCopyKind", "Lkotlin/Pair;", "", "Lcom/wispr/payment/wordlimit/WordLimitState;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WordLimitCopyKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WordLimitSheetKind.values().length];
            try {
                iArr[WordLimitSheetKind.WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordLimitSheetKind.SOFT_LIMIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordLimitSheetKind.HARD_CAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final WordLimitCopy resolveWordLimitCopy(Resources resources, WordLimitSheetKind wordLimitSheetKind) {
        resources.getClass();
        wordLimitSheetKind.getClass();
        String string = resources.getString(C1966R.string.word_limit_cta_unlimited);
        string.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[wordLimitSheetKind.ordinal()];
        if (i == 1) {
            String string2 = resources.getString(C1966R.string.word_limit_approaching);
            string2.getClass();
            String string3 = resources.getString(C1966R.string.word_limit_warning_body);
            string3.getClass();
            return new WordLimitCopy(string2, string3, string);
        }
        if (i == 2) {
            String string4 = resources.getString(C1966R.string.word_limit_reached);
            string4.getClass();
            String string5 = resources.getString(C1966R.string.word_limit_soft_body);
            string5.getClass();
            return new WordLimitCopy(string4, string5, string);
        }
        if (i != 3) {
            ra0.m18540d();
            return null;
        }
        String string6 = resources.getString(C1966R.string.word_limit_no_words_title);
        string6.getClass();
        String string7 = resources.getString(C1966R.string.word_limit_hard_cap_body);
        string7.getClass();
        return new WordLimitCopy(string6, string7, string);
    }

    public static final Pair<WordLimitSheetKind, Integer> toCopyKind(WordLimitState wordLimitState) {
        wordLimitState.getClass();
        if (wordLimitState instanceof WordLimitState.Warning) {
            return new Pair<>(WordLimitSheetKind.WARNING, Integer.valueOf(((WordLimitState.Warning) wordLimitState).getWordsRemaining()));
        }
        if (wordLimitState instanceof WordLimitState.Exhausted) {
            return new Pair<>(WordLimitSheetKind.SOFT_LIMIT, Integer.valueOf(((WordLimitState.Exhausted) wordLimitState).getWordsUsed()));
        }
        if (wordLimitState instanceof WordLimitState.HardCapped) {
            return new Pair<>(WordLimitSheetKind.HARD_CAP, Integer.valueOf(((WordLimitState.HardCapped) wordLimitState).getWordsUsed()));
        }
        if (!Intrinsics.m14858c(wordLimitState, WordLimitState.None.INSTANCE) && !Intrinsics.m14858c(wordLimitState, WordLimitState.Unknown.INSTANCE)) {
            ra0.m18540d();
        }
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/payment/wordlimit/WordLimitSheetKind.java =====
package com.wispr.p010ui.payment.wordlimit;

import com.wispr.payment.wordlimit.WordLimitState;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.qm1;
import p000.ra0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "", "wireName", "", "analyticsModal", "showsClose", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Z)V", "getWireName", "()Ljava/lang/String;", "getAnalyticsModal", "getShowsClose", "()Z", "WARNING", "SOFT_LIMIT", "HARD_CAP", "stillApplies", "state", "Lcom/wispr/payment/wordlimit/WordLimitState;", "Companion", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WordLimitSheetKind {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ WordLimitSheetKind[] $VALUES;
    public static final String CTA_UPGRADE = "upgrade";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final String PROPERTY_CTA = "cta";
    public static final String PROPERTY_MODAL = "modal";
    private final String analyticsModal;
    private final boolean showsClose;
    private final String wireName;
    public static final WordLimitSheetKind WARNING = new WordLimitSheetKind("WARNING", 0, "warning", "words_remaining", false);
    public static final WordLimitSheetKind SOFT_LIMIT = new WordLimitSheetKind("SOFT_LIMIT", 1, "soft_limit", "no_words_remaining", true);
    public static final WordLimitSheetKind HARD_CAP = new WordLimitSheetKind("HARD_CAP", 2, "hard_cap", "no_words_remaining_hard_limit", true);

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WordLimitSheetKind.values().length];
            try {
                iArr[WordLimitSheetKind.WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordLimitSheetKind.SOFT_LIMIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordLimitSheetKind.HARD_CAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ WordLimitSheetKind[] $values() {
        return new WordLimitSheetKind[]{WARNING, SOFT_LIMIT, HARD_CAP};
    }

    static {
        WordLimitSheetKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
    }

    private WordLimitSheetKind(String str, int i, String str2, String str3, boolean z) {
        this.wireName = str2;
        this.analyticsModal = str3;
        this.showsClose = z;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static WordLimitSheetKind valueOf(String str) {
        return (WordLimitSheetKind) Enum.valueOf(WordLimitSheetKind.class, str);
    }

    public static WordLimitSheetKind[] values() {
        return (WordLimitSheetKind[]) $VALUES.clone();
    }

    public final String getAnalyticsModal() {
        return this.analyticsModal;
    }

    public final boolean getShowsClose() {
        return this.showsClose;
    }

    public final String getWireName() {
        return this.wireName;
    }

    public final boolean stillApplies(WordLimitState state) {
        state.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return state instanceof WordLimitState.Warning;
        }
        if (i == 2) {
            return state instanceof WordLimitState.Exhausted;
        }
        if (i == 3) {
            return state instanceof WordLimitState.HardCapped;
        }
        ra0.m18540d();
        return false;
    }

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind$Companion;", "", "<init>", "()V", "PROPERTY_MODAL", "", "PROPERTY_CTA", "CTA_UPGRADE", "fromWireName", "Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "name", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WordLimitSheetKind fromWireName(String name) {
            Object obj;
            Iterator<E> it = WordLimitSheetKind.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.m14858c(((WordLimitSheetKind) obj).getWireName(), name)) {
                    break;
                }
            }
            return (WordLimitSheetKind) obj;
        }

        private Companion() {
        }
    }
}
