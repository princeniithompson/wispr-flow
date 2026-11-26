
// ===== FILE: com/wispr/shared/preferences/BubbleOpacity.java =====
package com.wispr.shared.preferences;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/shared/preferences/BubbleOpacity;", "", "<init>", "()V", "DEFAULT", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BubbleOpacity {
    public static final float DEFAULT = 0.8f;
    public static final BubbleOpacity INSTANCE = new BubbleOpacity();

    private BubbleOpacity() {
    }
}

// ===== FILE: com/wispr/shared/preferences/BubbleSize.java =====
package com.wispr.shared.preferences;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/shared/preferences/BubbleSize;", "", "<init>", "()V", "DEFAULT", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BubbleSize {
    public static final float DEFAULT = 0.85f;
    public static final BubbleSize INSTANCE = new BubbleSize();

    private BubbleSize() {
    }
}

// ===== FILE: com/wispr/shared/preferences/CloudSyncDefaults.java =====
package com.wispr.shared.preferences;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/shared/preferences/CloudSyncDefaults;", "", "<init>", "()V", "resolveDefault", "", "privacyModeOn", "(Ljava/lang/Boolean;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class CloudSyncDefaults {
    public static final CloudSyncDefaults INSTANCE = new CloudSyncDefaults();

    private CloudSyncDefaults() {
    }

    public final boolean resolveDefault(Boolean privacyModeOn) {
        return !Intrinsics.m14858c(privacyModeOn, Boolean.TRUE);
    }
}

// ===== FILE: com/wispr/shared/preferences/PrefScope.java =====
package com.wispr.shared.preferences;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.text.C3328d;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\"\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u000bJ\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/shared/preferences/PrefScope;", "", "<init>", "()V", "USER_SCOPE_PREFIX", "", "SEPARATOR", "physicalKey", "userId", "logicalKey", "shouldBackfillLegacyValue", "", "partitionHasKey", "legacyHasKey", "resolvePhysicalKey", SubscriberAttributeKt.JSON_NAME_KEY, "activeUserId", "migrated", "toLogicalKey", "changedKey", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PrefScope {
    public static final PrefScope INSTANCE = new PrefScope();
    private static final String SEPARATOR = ":";
    public static final String USER_SCOPE_PREFIX = "u:";

    private PrefScope() {
    }

    public final String physicalKey(String userId, String logicalKey) {
        userId.getClass();
        logicalKey.getClass();
        return USER_SCOPE_PREFIX + userId + ":" + logicalKey;
    }

    public final String resolvePhysicalKey(String key, String activeUserId, boolean migrated) {
        key.getClass();
        if (PreferenceKeys.INSTANCE.getUSER_SCOPED_KEYS().contains(key)) {
            if (activeUserId != null) {
                return physicalKey(activeUserId, key);
            }
            if (migrated) {
                return null;
            }
        }
        return key;
    }

    public final boolean shouldBackfillLegacyValue(boolean partitionHasKey, boolean legacyHasKey) {
        return !partitionHasKey && legacyHasKey;
    }

    public final String toLogicalKey(String changedKey, String activeUserId) {
        if (changedKey == null) {
            return null;
        }
        if (!C3328d.m15213t(changedKey, USER_SCOPE_PREFIX, false)) {
            return changedKey;
        }
        if (activeUserId == null) {
            return null;
        }
        String m9160j = db0.m9160j(USER_SCOPE_PREFIX, activeUserId, ":");
        if (C3328d.m15213t(changedKey, m9160j, false)) {
            return changedKey.substring(m9160j.length());
        }
        return null;
    }
}

// ===== FILE: com/wispr/shared/preferences/PreferenceKeys.java =====
package com.wispr.shared.preferences;

import java.util.Set;
import kotlin.Metadata;
import p000.C3916yp;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\\\n\u0002\u0010\"\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00050b¢\u0006\b\n\u0000\u001a\u0004\bc\u0010dR\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00050b¢\u0006\b\n\u0000\u001a\u0004\bf\u0010d¨\u0006g"}, m14736d2 = {"Lcom/wispr/shared/preferences/PreferenceKeys;", "", "<init>", "()V", "KEY_IS_ONBOARDING_COMPLETED", "", "KEY_WORD_LIMIT_PREV_WORDS_USED", "KEY_WORD_LIMIT_PREV_WORDS_OBSERVED_AT", "KEY_WORD_LIMIT_WARNING_CARD_DISMISSED_AT", "KEY_WORD_LIMIT_EXHAUSTED_CARD_DISMISSED_AT", "KEY_WORD_LIMIT_WARNING_GATE_SHOWN_AT", "KEY_WORD_LIMIT_SOFT_GATE_SHOWN_AT", "KEY_WORD_LIMIT_HARD_CAP_LOCKED_RESET_AT", "KEY_WORD_LIMIT_PLAN_IS_BASIC", "KEY_WORD_LIMIT_PLAN_OBSERVED_AT", "KEY_WORD_LIMIT_SOFT", "KEY_WORD_LIMIT_HARD", "KEY_WORD_LIMIT_PENDING_SOFT", "KEY_WORD_LIMIT_PENDING_HARD", "KEY_WORD_LIMIT_PENDING_EFFECTIVE_FROM", "KEY_WORD_LIMIT_SOURCE", "KEY_WORD_LIMIT_EXPERIMENT_FLAG", "KEY_WORD_LIMIT_EXPERIMENT_VARIANT", "KEY_WORD_LIMIT_PENDING_SOURCE", "KEY_WORD_LIMIT_PENDING_EXPERIMENT_FLAG", "KEY_WORD_LIMIT_PENDING_EXPERIMENT_VARIANT", "KEY_WORD_LIMIT_LIMITS_OBSERVED_AT", "KEY_WORD_LIMIT_ENROLL_LATCHED", "KEY_WORD_LIMIT_ENROLL_DUE_AT", "KEY_WORD_LIMIT_ENROLL_FIRST_ATTEMPT_AT", "KEY_WORD_LIMIT_ENROLL_LAST_ATTEMPT_AT", "KEY_WORD_LIMIT_ENROLL_ATTEMPTS", "KEY_WORD_LIMIT_PENDING_EXPOSURE_FLAG", "KEY_WORD_LIMIT_PENDING_EXPOSURE_VARIANT", "KEY_PLAN_LABEL_STORE_ACTIVE", "KEY_INTERNAL_PLAN_OVERRIDE", "KEY_INTERNAL_WEEKLY_WORDS_OVERRIDE", "KEY_HELP_US_IMPROVE_ON", "KEY_PRIVACY_MODE_ON", "KEY_CLOUD_SYNC_ON", "KEY_LOCAL_DATA_POLICY", "KEY_LOCAL_DATA_POLICY_SYNC_MARKER", "KEY_PRIVACY_MODE_SYNCED", "KEY_DID_FINISH_FIRST_DICTATION", "KEY_FIRST_EXTERNAL_DICTATION_ACTIVATION_SENT", "KEY_FIRST_EXTERNAL_DICTATION_ACTIVATION_MIGRATED", "KEY_CURRENT_ONBOARDING_STEP", "KEY_CURRENT_ONBOARDING_STEP_ORDER", "KEY_MIC_REQ_COUNT", "KEY_FIRST_APP_LAUNCH_CAPTURED", "KEY_VALUE_PROP_READ", "KEY_EDUCATE_WHAT_IS_FLOW_COMPLETED", "KEY_PREFERRED_LANGUAGES", "KEY_TOTAL_WORD_COUNT", "KEY_BUBBLE_SIZE", "KEY_BUBBLE_OPACITY", "KEY_CONTEXT_AWARENESS_ON", "KEY_REVIEW_NUDGE_DISMISSED", "KEY_REVIEW_NUDGE_LAST_SHOWN_VERSION_CODE", "KEY_REVIEW_NOTIFICATION_SENT_VERSION_CODE", "KEY_EDUCATION_CARDS_DISMISSED", "KEY_DISMISSED_EDUCATION_CARD_IDS", "KEY_SUCCESSFUL_DICTATION_COUNT", "KEY_FAILED_DICTATIONS_TODAY_COUNT", "KEY_FAILED_DICTATIONS_EPOCH_DAY", "KEY_STYLE_PERSONALIZATION_COMPLETED", "KEY_STYLE_PERSONALIZATION_SERVER_CHECKED", "KEY_STYLE_PERSONALIZATION_CARD_DISMISSED", "KEY_STYLES_SYNC_MARKER", "KEY_NOTETAKER_BANNER_DISMISSED", "KEY_SHOW_BUBBLE_WITHOUT_KEYBOARD", "KEY_SHRINK_BUBBLE", "KEY_SHRINK_BUBBLE_TO_DOT", "KEY_SHRINK_BUBBLE_IN_SEARCH", "KEY_TRANSCRIPTION_LAST_USER_ID", "KEY_LOGIN_COMPLETE_STAMPED", "KEY_LAST_RUN_VERSION_CODE", "KEY_PACKAGE_REPLACED_VERSION_CODE", "KEY_IN_APP_UPDATE_VERSION_CODE", "KEY_BOOT_START_OUTCOME", "KEY_BOOT_START_A11Y_OFF_ELIGIBLE", "KEY_SCREEN_UNLOCK_START_OUTCOME", "KEY_PENDING_AUTH_SESSION", "KEY_NATIVE_SIGN_IN_STARTED_AT", "KEY_NATIVE_SIGN_IN_PROVIDER", "KEY_AUTHKIT_SIGN_IN_PENDING", "KEY_TASK_REMOVED_BREADCRUMB", "KEY_SCREEN_UNLOCK_RECOVERY_ENABLED", "KEY_RECOVERY_JOB_SNAPSHOT", "KEY_SELF_KILLED_PIDS", "KEY_GHOST_ALERT_STAMP", "KEY_JOB_START_OUTCOME", "KEY_RECOVERY_JOB_STATE", "INSTALL_PREFS_NAME", "SUPABASE_SESSION_PREFS_NAME", "WORKOS_SESSION_PREFS_NAME", "APPSFLYER_IDENTITY_PREFS_NAME", "INSTALL_SCOPED_KEYS", "", "getINSTALL_SCOPED_KEYS", "()Ljava/util/Set;", "USER_SCOPED_KEYS", "getUSER_SCOPED_KEYS", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PreferenceKeys {
    public static final String APPSFLYER_IDENTITY_PREFS_NAME = "com.wispr.flowapp.appsflyer_identity";
    public static final String INSTALL_PREFS_NAME = "com.wispr.flowapp.install";
    public static final String KEY_AUTHKIT_SIGN_IN_PENDING = "authKitSignInPending";
    public static final String KEY_CURRENT_ONBOARDING_STEP = "currentOnboardingStep";
    public static final String KEY_CURRENT_ONBOARDING_STEP_ORDER = "currentOnboardingStepOrder";
    public static final String KEY_DID_FINISH_FIRST_DICTATION = "didFinishFirstDictation";
    public static final String KEY_EDUCATE_WHAT_IS_FLOW_COMPLETED = "keyEducateWhatIsFlowCompleted";
    public static final String KEY_FAILED_DICTATIONS_EPOCH_DAY = "failedDictationsEpochDay";
    public static final String KEY_FAILED_DICTATIONS_TODAY_COUNT = "failedDictationsTodayCount";
    public static final String KEY_FIRST_EXTERNAL_DICTATION_ACTIVATION_MIGRATED = "firstExternalDictationActivationMigrated";
    public static final String KEY_MIC_REQ_COUNT = "key_mic_req_count";
    public static final String KEY_NATIVE_SIGN_IN_PROVIDER = "nativeSignInProvider";
    public static final String KEY_NATIVE_SIGN_IN_STARTED_AT = "nativeSignInStartedAt";
    public static final String KEY_PENDING_AUTH_SESSION = "pendingAuthSession";
    public static final String KEY_REVIEW_NOTIFICATION_SENT_VERSION_CODE = "reviewNotificationSentVersionCode";
    public static final String KEY_REVIEW_NUDGE_DISMISSED = "reviewNudgeDismissed";
    public static final String KEY_REVIEW_NUDGE_LAST_SHOWN_VERSION_CODE = "reviewNudgeLastShownVersionCode";
    public static final String KEY_SUCCESSFUL_DICTATION_COUNT = "successfulDictationCount";
    public static final String KEY_TOTAL_WORD_COUNT = "totalWordCount";
    public static final String KEY_TRANSCRIPTION_LAST_USER_ID = "transcriptionLastUserId";
    public static final String KEY_VALUE_PROP_READ = "keyValuePropRead";
    public static final String SUPABASE_SESSION_PREFS_NAME = "wispr_supabase_session";
    public static final String WORKOS_SESSION_PREFS_NAME = "wispr_workos_session";
    public static final PreferenceKeys INSTANCE = new PreferenceKeys();
    public static final String KEY_FIRST_APP_LAUNCH_CAPTURED = "keyPrefFirstAppLaunchCaptured";
    public static final String KEY_LAST_RUN_VERSION_CODE = "lastRunVersionCode";
    public static final String KEY_PACKAGE_REPLACED_VERSION_CODE = "packageReplacedVersionCode";
    public static final String KEY_IN_APP_UPDATE_VERSION_CODE = "inAppUpdateVersionCode";
    public static final String KEY_BOOT_START_OUTCOME = "bootStartOutcome";
    public static final String KEY_BOOT_START_A11Y_OFF_ELIGIBLE = "bootStartWhenA11yDisabledEligible";
    public static final String KEY_SCREEN_UNLOCK_START_OUTCOME = "screenUnlockStartOutcome";
    public static final String KEY_SCREEN_UNLOCK_RECOVERY_ENABLED = "screenUnlockRecoveryEnabled";
    public static final String KEY_TASK_REMOVED_BREADCRUMB = "taskRemovedBreadcrumb";
    public static final String KEY_RECOVERY_JOB_SNAPSHOT = "recoveryJobFlagSnapshot";
    public static final String KEY_SELF_KILLED_PIDS = "accessibilitySelfKilledPids";
    public static final String KEY_GHOST_ALERT_STAMP = "accessibilityGhostAlertStampMs";
    public static final String KEY_JOB_START_OUTCOME = "recoveryJobStartOutcome";
    public static final String KEY_RECOVERY_JOB_STATE = "recoveryJobState";
    private static final Set<String> INSTALL_SCOPED_KEYS = C3916yp.m21332P(new String[]{KEY_FIRST_APP_LAUNCH_CAPTURED, KEY_LAST_RUN_VERSION_CODE, KEY_PACKAGE_REPLACED_VERSION_CODE, KEY_IN_APP_UPDATE_VERSION_CODE, KEY_BOOT_START_OUTCOME, KEY_BOOT_START_A11Y_OFF_ELIGIBLE, KEY_SCREEN_UNLOCK_START_OUTCOME, KEY_SCREEN_UNLOCK_RECOVERY_ENABLED, KEY_TASK_REMOVED_BREADCRUMB, KEY_RECOVERY_JOB_SNAPSHOT, KEY_SELF_KILLED_PIDS, KEY_GHOST_ALERT_STAMP, KEY_JOB_START_OUTCOME, KEY_RECOVERY_JOB_STATE});
    public static final String KEY_IS_ONBOARDING_COMPLETED = "isOnboardingCompleted";
    public static final String KEY_FIRST_EXTERNAL_DICTATION_ACTIVATION_SENT = "firstExternalDictationActivationSent";
    public static final String KEY_LOGIN_COMPLETE_STAMPED = "loginCompleteStamped";
    public static final String KEY_PRIVACY_MODE_ON = "isPrivacyModeOn";
    public static final String KEY_CLOUD_SYNC_ON = "isCloudSyncOn";
    public static final String KEY_LOCAL_DATA_POLICY = "localDataPolicy";
    public static final String KEY_LOCAL_DATA_POLICY_SYNC_MARKER = "localDataPolicySyncMarker";
    public static final String KEY_PRIVACY_MODE_SYNCED = "isPrivacyModeSynced";
    public static final String KEY_CONTEXT_AWARENESS_ON = "isContextAwarenessOn";
    public static final String KEY_HELP_US_IMPROVE_ON = "isHelpUsImproveOn";
    public static final String KEY_PREFERRED_LANGUAGES = "keyPreferredLanguages";
    public static final String KEY_BUBBLE_SIZE = "bubbleSize";
    public static final String KEY_BUBBLE_OPACITY = "bubbleOpacity";
    public static final String KEY_SHRINK_BUBBLE = "shrinkBubbleEnabled";
    public static final String KEY_SHRINK_BUBBLE_TO_DOT = "shrinkBubbleToDot";
    public static final String KEY_SHRINK_BUBBLE_IN_SEARCH = "shrinkBubbleInSearch";
    public static final String KEY_SHOW_BUBBLE_WITHOUT_KEYBOARD = "showBubbleWithoutKeyboard";
    public static final String KEY_DISMISSED_EDUCATION_CARD_IDS = "dismissedEducationCardIds";
    public static final String KEY_EDUCATION_CARDS_DISMISSED = "educationCardsDismissed";
    public static final String KEY_STYLE_PERSONALIZATION_COMPLETED = "stylePersonalizationCompleted";
    public static final String KEY_STYLE_PERSONALIZATION_SERVER_CHECKED = "stylePersonalizationServerChecked";
    public static final String KEY_STYLE_PERSONALIZATION_CARD_DISMISSED = "stylePersonalizationCardDismissed";
    public static final String KEY_STYLES_SYNC_MARKER = "stylesSyncMarker";
    public static final String KEY_NOTETAKER_BANNER_DISMISSED = "notetakerAwarenessBannerDismissed";
    public static final String KEY_WORD_LIMIT_PREV_WORDS_USED = "wordLimitPrevWordsUsed";
    public static final String KEY_WORD_LIMIT_PREV_WORDS_OBSERVED_AT = "wordLimitPrevWordsObservedAt";
    public static final String KEY_WORD_LIMIT_WARNING_CARD_DISMISSED_AT = "wordLimitWarningCardDismissedAt";
    public static final String KEY_WORD_LIMIT_EXHAUSTED_CARD_DISMISSED_AT = "wordLimitExhaustedCardDismissedAt";
    public static final String KEY_WORD_LIMIT_WARNING_GATE_SHOWN_AT = "wordLimitWarningGateShownAt";
    public static final String KEY_WORD_LIMIT_SOFT_GATE_SHOWN_AT = "wordLimitSoftGateShownAt";
    public static final String KEY_WORD_LIMIT_HARD_CAP_LOCKED_RESET_AT = "wordLimitHardCapLockedResetAt";
    public static final String KEY_WORD_LIMIT_PLAN_IS_BASIC = "wordLimitPlanIsBasic";
    public static final String KEY_WORD_LIMIT_PLAN_OBSERVED_AT = "wordLimitPlanObservedAt";
    public static final String KEY_WORD_LIMIT_SOFT = "wordLimitSoft";
    public static final String KEY_WORD_LIMIT_HARD = "wordLimitHard";
    public static final String KEY_WORD_LIMIT_PENDING_SOFT = "wordLimitPendingSoft";
    public static final String KEY_WORD_LIMIT_PENDING_HARD = "wordLimitPendingHard";
    public static final String KEY_WORD_LIMIT_PENDING_EFFECTIVE_FROM = "wordLimitPendingEffectiveFrom";
    public static final String KEY_WORD_LIMIT_SOURCE = "wordLimitSource";
    public static final String KEY_WORD_LIMIT_EXPERIMENT_FLAG = "wordLimitExperimentFlag";
    public static final String KEY_WORD_LIMIT_EXPERIMENT_VARIANT = "wordLimitExperimentVariant";
    public static final String KEY_WORD_LIMIT_PENDING_SOURCE = "wordLimitPendingSource";
    public static final String KEY_WORD_LIMIT_PENDING_EXPERIMENT_FLAG = "wordLimitPendingExperimentFlag";
    public static final String KEY_WORD_LIMIT_PENDING_EXPERIMENT_VARIANT = "wordLimitPendingExperimentVariant";
    public static final String KEY_WORD_LIMIT_LIMITS_OBSERVED_AT = "wordLimitLimitsObservedAt";
    public static final String KEY_WORD_LIMIT_ENROLL_LATCHED = "wordLimitEnrollLatched";
    public static final String KEY_WORD_LIMIT_ENROLL_DUE_AT = "wordLimitEnrollDueAt";
    public static final String KEY_WORD_LIMIT_ENROLL_FIRST_ATTEMPT_AT = "wordLimitEnrollFirstAttemptAt";
    public static final String KEY_WORD_LIMIT_ENROLL_LAST_ATTEMPT_AT = "wordLimitEnrollLastAttemptAt";
    public static final String KEY_WORD_LIMIT_ENROLL_ATTEMPTS = "wordLimitEnrollAttempts";
    public static final String KEY_WORD_LIMIT_PENDING_EXPOSURE_FLAG = "wordLimitPendingExposureFlag";
    public static final String KEY_WORD_LIMIT_PENDING_EXPOSURE_VARIANT = "wordLimitPendingExposureVariant";
    public static final String KEY_PLAN_LABEL_STORE_ACTIVE = "planLabelStoreActive";
    public static final String KEY_INTERNAL_PLAN_OVERRIDE = "internalPlanOverride";
    public static final String KEY_INTERNAL_WEEKLY_WORDS_OVERRIDE = "internalWeeklyWordsOverride";
    private static final Set<String> USER_SCOPED_KEYS = C3916yp.m21332P(new String[]{KEY_IS_ONBOARDING_COMPLETED, KEY_FIRST_EXTERNAL_DICTATION_ACTIVATION_SENT, KEY_LOGIN_COMPLETE_STAMPED, KEY_PRIVACY_MODE_ON, KEY_CLOUD_SYNC_ON, KEY_LOCAL_DATA_POLICY, KEY_LOCAL_DATA_POLICY_SYNC_MARKER, KEY_PRIVACY_MODE_SYNCED, KEY_CONTEXT_AWARENESS_ON, KEY_HELP_US_IMPROVE_ON, KEY_PREFERRED_LANGUAGES, KEY_BUBBLE_SIZE, KEY_BUBBLE_OPACITY, KEY_SHRINK_BUBBLE, KEY_SHRINK_BUBBLE_TO_DOT, KEY_SHRINK_BUBBLE_IN_SEARCH, KEY_SHOW_BUBBLE_WITHOUT_KEYBOARD, KEY_DISMISSED_EDUCATION_CARD_IDS, KEY_EDUCATION_CARDS_DISMISSED, KEY_STYLE_PERSONALIZATION_COMPLETED, KEY_STYLE_PERSONALIZATION_SERVER_CHECKED, KEY_STYLE_PERSONALIZATION_CARD_DISMISSED, KEY_STYLES_SYNC_MARKER, KEY_NOTETAKER_BANNER_DISMISSED, KEY_WORD_LIMIT_PREV_WORDS_USED, KEY_WORD_LIMIT_PREV_WORDS_OBSERVED_AT, KEY_WORD_LIMIT_WARNING_CARD_DISMISSED_AT, KEY_WORD_LIMIT_EXHAUSTED_CARD_DISMISSED_AT, KEY_WORD_LIMIT_WARNING_GATE_SHOWN_AT, KEY_WORD_LIMIT_SOFT_GATE_SHOWN_AT, KEY_WORD_LIMIT_HARD_CAP_LOCKED_RESET_AT, KEY_WORD_LIMIT_PLAN_IS_BASIC, KEY_WORD_LIMIT_PLAN_OBSERVED_AT, KEY_WORD_LIMIT_SOFT, KEY_WORD_LIMIT_HARD, KEY_WORD_LIMIT_PENDING_SOFT, KEY_WORD_LIMIT_PENDING_HARD, KEY_WORD_LIMIT_PENDING_EFFECTIVE_FROM, KEY_WORD_LIMIT_SOURCE, KEY_WORD_LIMIT_EXPERIMENT_FLAG, KEY_WORD_LIMIT_EXPERIMENT_VARIANT, KEY_WORD_LIMIT_PENDING_SOURCE, KEY_WORD_LIMIT_PENDING_EXPERIMENT_FLAG, KEY_WORD_LIMIT_PENDING_EXPERIMENT_VARIANT, KEY_WORD_LIMIT_LIMITS_OBSERVED_AT, KEY_WORD_LIMIT_ENROLL_LATCHED, KEY_WORD_LIMIT_ENROLL_DUE_AT, KEY_WORD_LIMIT_ENROLL_FIRST_ATTEMPT_AT, KEY_WORD_LIMIT_ENROLL_LAST_ATTEMPT_AT, KEY_WORD_LIMIT_ENROLL_ATTEMPTS, KEY_WORD_LIMIT_PENDING_EXPOSURE_FLAG, KEY_WORD_LIMIT_PENDING_EXPOSURE_VARIANT, KEY_PLAN_LABEL_STORE_ACTIVE, KEY_INTERNAL_PLAN_OVERRIDE, KEY_INTERNAL_WEEKLY_WORDS_OVERRIDE});

    private PreferenceKeys() {
    }

    public final Set<String> getINSTALL_SCOPED_KEYS() {
        return INSTALL_SCOPED_KEYS;
    }

    public final Set<String> getUSER_SCOPED_KEYS() {
        return USER_SCOPED_KEYS;
    }
}
