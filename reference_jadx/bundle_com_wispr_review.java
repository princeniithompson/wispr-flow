
// ===== FILE: com/wispr/review/ReviewNudgeModalSlot.java =====
package com.wispr.review;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import p000.sx2;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0011B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/review/ReviewNudgeModalSlot;", "", "repository", "Lcom/wispr/review/ReviewNudgeRepository;", "isInAppMessageVisible", "Lkotlin/Function0;", "", "<init>", "(Lcom/wispr/review/ReviewNudgeRepository;Lkotlin/jvm/functions/Function0;)V", "lock", "claim", "Lcom/wispr/review/ReviewNudgeModalSlot$Claim;", "versionCode", "", "release", "", "settle", "Claim", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ReviewNudgeModalSlot {
    private Claim claim;
    private final Function0<Boolean> isInAppMessageVisible;
    private final Object lock;
    private final ReviewNudgeRepository repository;

    @Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/review/ReviewNudgeModalSlot$Claim;", "", "versionCode", "", "previousVersionCode", "<init>", "(II)V", "getVersionCode", "()I", "getPreviousVersionCode", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Claim {
        private final int previousVersionCode;
        private final int versionCode;

        public Claim(int i, int i2) {
            this.versionCode = i;
            this.previousVersionCode = i2;
        }

        public static /* synthetic */ Claim copy$default(Claim claim, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = claim.versionCode;
            }
            if ((i3 & 2) != 0) {
                i2 = claim.previousVersionCode;
            }
            return claim.copy(i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getVersionCode() {
            return this.versionCode;
        }

        /* renamed from: component2, reason: from getter */
        public final int getPreviousVersionCode() {
            return this.previousVersionCode;
        }

        public final Claim copy(int versionCode, int previousVersionCode) {
            return new Claim(versionCode, previousVersionCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Claim)) {
                return false;
            }
            Claim claim = (Claim) other;
            return this.versionCode == claim.versionCode && this.previousVersionCode == claim.previousVersionCode;
        }

        public final int getPreviousVersionCode() {
            return this.previousVersionCode;
        }

        public final int getVersionCode() {
            return this.versionCode;
        }

        public int hashCode() {
            return Integer.hashCode(this.previousVersionCode) + (Integer.hashCode(this.versionCode) * 31);
        }

        public String toString() {
            return sx2.m19183o("Claim(versionCode=", this.versionCode, this.previousVersionCode, ", previousVersionCode=", ")");
        }
    }

    public ReviewNudgeModalSlot(ReviewNudgeRepository reviewNudgeRepository, Function0<Boolean> function0) {
        reviewNudgeRepository.getClass();
        function0.getClass();
        this.repository = reviewNudgeRepository;
        this.isInAppMessageVisible = function0;
        this.lock = new Object();
    }

    public final boolean claim(int versionCode) {
        synchronized (this.lock) {
            if (((Boolean) this.isInAppMessageVisible.invoke()).booleanValue()) {
                return false;
            }
            int markModalShown = this.repository.markModalShown(versionCode);
            if (this.claim == null) {
                this.claim = new Claim(versionCode, markModalShown);
            }
            return true;
        }
    }

    public final void release() {
        synchronized (this.lock) {
            Claim claim = this.claim;
            if (claim == null) {
                return;
            }
            this.claim = null;
            this.repository.releaseModalSlot(claim.getVersionCode(), claim.getPreviousVersionCode());
        }
    }

    public final void settle() {
        synchronized (this.lock) {
            this.claim = null;
        }
    }
}

// ===== FILE: com/wispr/review/ReviewNudgeNotificationDismisser.java =====
package com.wispr.review;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/review/ReviewNudgeNotificationDismisser;", "", "dismiss", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface ReviewNudgeNotificationDismisser {
    void dismiss();
}

// ===== FILE: com/wispr/review/ReviewNudgeRepository.java =====
package com.wispr.review;

import android.content.SharedPreferences;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.transcription.TranscribeRepository;
import java.lang.invoke.VarHandle;
import java.time.Clock;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.Unit;
import p000.n75;

@Metadata(m14735d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0016J\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0016J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0016J\u000e\u0010!\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0016J\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u0016J\u0006\u0010#\u001a\u00020\u001fJ\u0006\u0010$\u001a\u00020\u001fJ\u0006\u0010%\u001a\u00020\u001fJ\u0010\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020*H\u0002J\u001d\u0010+\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0016H\u0000¢\u0006\u0002\b,R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\t\u001a\u00020\n8\u0000@\u0000X\u0081\u000er\u0002\b\u0011¢\u0006\u0014\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018Ê\u0001\u0002\b/¨\u0006."}, m14736d2 = {"Lcom/wispr/review/ReviewNudgeRepository;", "", "sharedPrefsManager", "Lcom/wispr/data/preferences/SharedPrefsManager;", "transcribeRepository", "Lcom/wispr/transcription/TranscribeRepository;", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/transcription/TranscribeRepository;)V", "Ljavax/inject/Inject;", "clock", "Ljava/time/Clock;", "getClock$Flow_App_shared$annotations", "()V", "getClock$Flow_App_shared", "()Ljava/time/Clock;", "setClock$Flow_App_shared", "(Ljava/time/Clock;)V", "Landroidx/annotation/VisibleForTesting;", "isDismissed", "", "()Z", PreferenceKeys.KEY_SUCCESSFUL_DICTATION_COUNT, "", "getSuccessfulDictationCount", "()I", "failedDictationsToday", "getFailedDictationsToday", "isModalEligible", "currentVersionCode", "markModalShown", "releaseModalSlot", "", "previousVersionCode", "isNotificationEligible", "markNotificationSent", "persistDismissal", "recordSuccessfulDictation", "recordFailedDictation", "lastShownVersionCode", SubscriberAttributeKt.JSON_NAME_KEY, "", "currentEpochDay", "", "isEligible", "isEligible$Flow_App_shared", "Companion", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ReviewNudgeRepository {
    public static final int FEEDBACK_MAX_LENGTH = 2000;
    public static final int REVIEW_SUCCESSFUL_DICTATION_MINIMUM = 3;
    public static final int REVIEW_WORD_COUNT_MINIMUM = 500;
    private volatile Clock clock;
    private final SharedPrefsManager sharedPrefsManager;
    private final TranscribeRepository transcribeRepository;

    public ReviewNudgeRepository(SharedPrefsManager sharedPrefsManager, TranscribeRepository transcribeRepository) {
        sharedPrefsManager.getClass();
        transcribeRepository.getClass();
        this.sharedPrefsManager = sharedPrefsManager;
        this.transcribeRepository = transcribeRepository;
        Clock systemDefaultZone = Clock.systemDefaultZone();
        systemDefaultZone.getClass();
        this.clock = systemDefaultZone;
    }

    private final long currentEpochDay() {
        return LocalDate.now(this.clock).toEpochDay();
    }

    public static /* synthetic */ void getClock$Flow_App_shared$annotations() {
    }

    private final int lastShownVersionCode(String key) {
        return this.sharedPrefsManager.getInt(key, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recordFailedDictation$lambda$0(int i, long j, SharedPreferences.Editor editor) {
        editor.getClass();
        editor.putInt(PreferenceKeys.KEY_FAILED_DICTATIONS_TODAY_COUNT, i);
        editor.putLong(PreferenceKeys.KEY_FAILED_DICTATIONS_EPOCH_DAY, j);
        return Unit.f27308a;
    }

    /* renamed from: getClock$Flow_App_shared, reason: from getter */
    public final Clock getClock() {
        return this.clock;
    }

    public final int getFailedDictationsToday() {
        if (this.sharedPrefsManager.getLong(PreferenceKeys.KEY_FAILED_DICTATIONS_EPOCH_DAY, Long.MIN_VALUE) != currentEpochDay()) {
            return 0;
        }
        return this.sharedPrefsManager.getInt(PreferenceKeys.KEY_FAILED_DICTATIONS_TODAY_COUNT, 0);
    }

    public final int getSuccessfulDictationCount() {
        return this.sharedPrefsManager.getInt(PreferenceKeys.KEY_SUCCESSFUL_DICTATION_COUNT, 0);
    }

    public final boolean isDismissed() {
        return this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_REVIEW_NUDGE_DISMISSED, false);
    }

    public final boolean isEligible$Flow_App_shared(int currentVersionCode, int lastShownVersionCode) {
        return !isDismissed() && ((Number) this.transcribeRepository.getTotalWordCountFlow().getValue()).intValue() >= 500 && getSuccessfulDictationCount() >= 3 && getFailedDictationsToday() <= 0 && lastShownVersionCode != currentVersionCode;
    }

    public final synchronized boolean isModalEligible(int currentVersionCode) {
        return isEligible$Flow_App_shared(currentVersionCode, lastShownVersionCode(PreferenceKeys.KEY_REVIEW_NUDGE_LAST_SHOWN_VERSION_CODE));
    }

    public final synchronized boolean isNotificationEligible(int currentVersionCode) {
        return isEligible$Flow_App_shared(currentVersionCode, lastShownVersionCode(PreferenceKeys.KEY_REVIEW_NOTIFICATION_SENT_VERSION_CODE));
    }

    public final synchronized int markModalShown(int currentVersionCode) {
        int lastShownVersionCode;
        lastShownVersionCode = lastShownVersionCode(PreferenceKeys.KEY_REVIEW_NUDGE_LAST_SHOWN_VERSION_CODE);
        this.sharedPrefsManager.putInt(PreferenceKeys.KEY_REVIEW_NUDGE_LAST_SHOWN_VERSION_CODE, currentVersionCode);
        return lastShownVersionCode;
    }

    public final synchronized void markNotificationSent(int currentVersionCode) {
        this.sharedPrefsManager.putInt(PreferenceKeys.KEY_REVIEW_NOTIFICATION_SENT_VERSION_CODE, currentVersionCode);
    }

    public final synchronized void persistDismissal() {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_REVIEW_NUDGE_DISMISSED, true, false, 4, null);
    }

    public final synchronized void recordFailedDictation() {
        try {
            long currentEpochDay = currentEpochDay();
            int i = this.sharedPrefsManager.getLong(PreferenceKeys.KEY_FAILED_DICTATIONS_EPOCH_DAY, Long.MIN_VALUE) == currentEpochDay ? this.sharedPrefsManager.getInt(PreferenceKeys.KEY_FAILED_DICTATIONS_TODAY_COUNT, 0) + 1 : 1;
            SharedPrefsManager sharedPrefsManager = this.sharedPrefsManager;
            n75 n75Var = new n75();
            n75Var.f31981d = i;
            n75Var.f31982e = currentEpochDay;
            VarHandle.storeStoreFence();
            SharedPrefsManager.edit$default(sharedPrefsManager, false, n75Var, 1, null);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void recordSuccessfulDictation() {
        this.sharedPrefsManager.putInt(PreferenceKeys.KEY_SUCCESSFUL_DICTATION_COUNT, getSuccessfulDictationCount() + 1);
    }

    public final synchronized void releaseModalSlot(int currentVersionCode, int previousVersionCode) {
        if (lastShownVersionCode(PreferenceKeys.KEY_REVIEW_NUDGE_LAST_SHOWN_VERSION_CODE) != currentVersionCode) {
            return;
        }
        this.sharedPrefsManager.putInt(PreferenceKeys.KEY_REVIEW_NUDGE_LAST_SHOWN_VERSION_CODE, previousVersionCode);
    }

    public final void setClock$Flow_App_shared(Clock clock) {
        clock.getClass();
        this.clock = clock;
    }
}

// ===== FILE: com/wispr/review/ReviewNudgeRepository_Factory.java =====
package com.wispr.review;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.transcription.TranscribeRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class ReviewNudgeRepository_Factory implements xw4 {
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 transcribeRepositoryProvider;

    private ReviewNudgeRepository_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.sharedPrefsManagerProvider = xw4Var;
        this.transcribeRepositoryProvider = xw4Var2;
    }

    public static ReviewNudgeRepository_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new ReviewNudgeRepository_Factory(xw4Var, xw4Var2);
    }

    public static ReviewNudgeRepository newInstance(SharedPrefsManager sharedPrefsManager, TranscribeRepository transcribeRepository) {
        return new ReviewNudgeRepository(sharedPrefsManager, transcribeRepository);
    }

    @Override // p000.yw4
    public ReviewNudgeRepository get() {
        return newInstance((SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (TranscribeRepository) this.transcribeRepositoryProvider.get());
    }
}
