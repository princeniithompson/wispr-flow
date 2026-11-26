
// ===== FILE: com/wispr/shared/analytics/AccessibilityGhostTelemetry.java =====
package com.wispr.shared.analytics;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14736d2 = {"Lcom/wispr/shared/analytics/AccessibilityGhostTelemetry;", "", "<init>", "()V", "REASON_GHOST_CONFIRMED", "", "REASON_GHOST_PROBE", "DETECTED_VIA_IN_APP_UPDATE", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilityGhostTelemetry {
    public static final String DETECTED_VIA_IN_APP_UPDATE = "in_app_update";
    public static final AccessibilityGhostTelemetry INSTANCE = new AccessibilityGhostTelemetry();
    public static final String REASON_GHOST_CONFIRMED = "GHOST_CONFIRMED";
    public static final String REASON_GHOST_PROBE = "GHOST_PROBE";

    private AccessibilityGhostTelemetry() {
    }
}

// ===== FILE: com/wispr/shared/analytics/ActivationMethod.java =====
package com.wispr.shared.analytics;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/shared/analytics/ActivationMethod;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PTT", "POPO", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ActivationMethod {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ ActivationMethod[] $VALUES;
    private final String value;
    public static final ActivationMethod PTT = new ActivationMethod("PTT", 0, "ptt");
    public static final ActivationMethod POPO = new ActivationMethod("POPO", 1, "popo");

    private static final /* synthetic */ ActivationMethod[] $values() {
        return new ActivationMethod[]{PTT, POPO};
    }

    static {
        ActivationMethod[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private ActivationMethod(String str, int i, String str2) {
        this.value = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static ActivationMethod valueOf(String str) {
        return (ActivationMethod) Enum.valueOf(ActivationMethod.class, str);
    }

    public static ActivationMethod[] values() {
        return (ActivationMethod[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

// ===== FILE: com/wispr/shared/analytics/AnalyticsEvent.java =====
package com.wispr.shared.analytics;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import com.revenuecat.purchases.p006ui.revenuecatui.components.SensibleDefaults;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.data.onboarding.OnboardingAnswerKeys;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.flowapp.ipc.AccessibilityAnalyticsEventType;
import com.wispr.flowapp.navigation.AppNavViewModel;
import com.wispr.p010ui.bubble.SnoozeConstants;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.p010ui.payment.wordlimit.WordLimitSheetKind;
import flow_api.p014v1.LanguageOuterClass;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C3248c;
import kotlin.collections.builders.MapBuilder;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.bw6;
import p000.db0;
import p000.qm1;

@Metadata(m14735d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000e\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\r\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&¨\u0006'"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent;", "", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "getProperties", "()Ljava/util/Map;", "AppEvent", "OnboardingAnalyticsEvent", "AuthAnalyticsEvent", "EducationAnalyticsEvent", "ReviewAnalyticsEvent", "LanguageAnalyticsEvent", "SettingsAnalyticsEvent", "FlowBubbleAnalyticsEvent", "DiagnosticsEvent", "CustomerIoInAppEvent", "LinkedInAnalyticsEvent", "PersonalizationStylesEvent", "MonetizationEvent", "Property", "Lcom/wispr/shared/analytics/AnalyticsEvent$AppEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class AnalyticsEvent {
    private final String name;
    private final Map<String, Object> properties;

    @Metadata(m14735d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:<\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFB)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001?GHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007f\u0080\u0001\u0081\u0001\u0082\u0001¨\u0006\u0083\u0001"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "OnboardingAttributionPrimary", "OnboardingAttributionSecondary", "OnboardingStart", "LoginCompleteEvent", "ValuePropViewed", "GetStartedTapped", "OnboardingValuePropComplete", "OnboardingLanguageComplete", "OnboardingTIYIntroVideoComplete", "OnboardingTIYIntroComplete", "OnboardingTIYBubbleIntroComplete", "OnboardingTIYTapTextComplete", "OnboardingTIYPOPTapBubbleComplete", "OnboardingTIYNativeMicPermissionComplete", "OnboardingTIYPOPOProcessingComplete", "OnboardingTIYPOPOComplete", "OnboardingTIYPTTIntroComplete", "OnboardingTIYPTTTapBubbleComplete", "OnboardingTIYPTTProcessingComplete", "OnboardingTIYPTTComplete", "OnboardingTIYComplete", "OnboardingTIYTapOutsideComplete", "OnboardingTIYEmailTapComplete", "OnboardingTIYEmailProcessingComplete", "OnboardingTIYEmailComplete", "OnboardingTIYEmailSkipped", "OnboardingTIYNotesTapComplete", "OnboardingTIYNotesProcessingComplete", "OnboardingTIYNotesComplete", "OnboardingTIYNotesSkipped", "OnboardingTIYLatchTimeout", "OnboardingTIYExposureExcluded", "OnboardingCustomizePrivacy", "OnboardingEducationAccessibilityComplete", "OnboardingAllowBubbleComplete", "OnboardingAllowAccessibilityError", "OnboardingAllowAccessibilityIntro", "OnboardingAllowAccessibilityComplete", "OnboardingAllowBackgroundComplete", "OnboardingBatteryMonitorStarted", "OnboardingBatteryMonitorAutoLaunchedDetails", "OnboardingBatteryMonitorGranted", "OnboardingBatteryMonitorStopped", "BatteryScreenVariantAssigned", "OnboardingNotifComplete", "OnboardingAllSetComplete", "OnboardingVideoComplete", "OnboardingComplete", "OnboardingPOPOMicError", "OnboardingPOPOError", "OnboardingPttMicError", "OnboardingPttError", "OnboardingPipLaunched", "OnboardingPipNotShown", "OnboardingPipFallbackLaunched", "OnboardingPipFirstFrameTimeout", "OnboardingPipShown", "OnboardingAttributionComplete", "OnboardingAboutYourselfComplete", "OnboardingWorkEnvironmentComplete", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$BatteryScreenVariantAssigned;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$GetStartedTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$LoginCompleteEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAboutYourselfComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAllSetComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAllowAccessibilityComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAllowAccessibilityError;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAllowAccessibilityIntro;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAllowBackgroundComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAllowBubbleComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAttributionComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAttributionPrimary;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAttributionSecondary;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingBatteryMonitorAutoLaunchedDetails;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingBatteryMonitorGranted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingBatteryMonitorStarted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingBatteryMonitorStopped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingCustomizePrivacy;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingEducationAccessibilityComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingLanguageComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingNotifComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPOPOError;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPOPOMicError;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPipFallbackLaunched;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPipFirstFrameTimeout;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPipLaunched;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPipNotShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPipShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPttError;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPttMicError;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingStart;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYBubbleIntroComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYEmailComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYEmailProcessingComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYEmailSkipped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYEmailTapComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYExposureExcluded;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYIntroComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYIntroVideoComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYLatchTimeout;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYNativeMicPermissionComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYNotesComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYNotesProcessingComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYNotesSkipped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYNotesTapComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPOPOComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPOPOProcessingComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPOPTapBubbleComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPTTComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPTTIntroComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPTTProcessingComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPTTTapBubbleComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYTapOutsideComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYTapTextComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingValuePropComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingVideoComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingWorkEnvironmentComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$ValuePropViewed;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class OnboardingAnalyticsEvent extends AnalyticsEvent {
        private final Map<String, Object> properties;

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$BatteryScreenVariantAssigned;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BatteryScreenVariantAssigned extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BatteryScreenVariantAssigned(Map<String, ? extends Object> map) {
                super("battery_screen_variant_assigned", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BatteryScreenVariantAssigned copy$default(BatteryScreenVariantAssigned batteryScreenVariantAssigned, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = batteryScreenVariantAssigned.properties;
                }
                return batteryScreenVariantAssigned.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final BatteryScreenVariantAssigned copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new BatteryScreenVariantAssigned(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BatteryScreenVariantAssigned) && Intrinsics.m14858c(this.properties, ((BatteryScreenVariantAssigned) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("BatteryScreenVariantAssigned(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$GetStartedTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class GetStartedTapped extends OnboardingAnalyticsEvent {
            public static final GetStartedTapped INSTANCE = new GetStartedTapped();

            /* JADX WARN: Multi-variable type inference failed */
            private GetStartedTapped() {
                super("get_started_tapped", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof GetStartedTapped);
            }

            public int hashCode() {
                return -1840109291;
            }

            public String toString() {
                return "GetStartedTapped";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAboutYourselfComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingAboutYourselfComplete extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingAboutYourselfComplete(Map<String, ? extends Object> map) {
                super("onboarding_about_yourself_complete", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingAboutYourselfComplete copy$default(OnboardingAboutYourselfComplete onboardingAboutYourselfComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingAboutYourselfComplete.properties;
                }
                return onboardingAboutYourselfComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingAboutYourselfComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingAboutYourselfComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingAboutYourselfComplete) && Intrinsics.m14858c(this.properties, ((OnboardingAboutYourselfComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingAboutYourselfComplete(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAllSetComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingAllSetComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingAllSetComplete INSTANCE = new OnboardingAllSetComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingAllSetComplete() {
                super("onboarding_all_set_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingAllSetComplete);
            }

            public int hashCode() {
                return -2039377229;
            }

            public String toString() {
                return "OnboardingAllSetComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAllowAccessibilityComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingAllowAccessibilityComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingAllowAccessibilityComplete INSTANCE = new OnboardingAllowAccessibilityComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingAllowAccessibilityComplete() {
                super("onboarding_allow_accessibility_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingAllowAccessibilityComplete);
            }

            public int hashCode() {
                return 1940447927;
            }

            public String toString() {
                return "OnboardingAllowAccessibilityComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAllowAccessibilityError;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingAllowAccessibilityError extends OnboardingAnalyticsEvent {
            public static final OnboardingAllowAccessibilityError INSTANCE = new OnboardingAllowAccessibilityError();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingAllowAccessibilityError() {
                super("onboarding_accessibility_error", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingAllowAccessibilityError);
            }

            public int hashCode() {
                return -960183990;
            }

            public String toString() {
                return "OnboardingAllowAccessibilityError";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAllowBackgroundComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingAllowBackgroundComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingAllowBackgroundComplete INSTANCE = new OnboardingAllowBackgroundComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingAllowBackgroundComplete() {
                super("onboarding_allow_background_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingAllowBackgroundComplete);
            }

            public int hashCode() {
                return 1487068279;
            }

            public String toString() {
                return "OnboardingAllowBackgroundComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAllowBubbleComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingAllowBubbleComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingAllowBubbleComplete INSTANCE = new OnboardingAllowBubbleComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingAllowBubbleComplete() {
                super("onboarding_allow_bubble_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingAllowBubbleComplete);
            }

            public int hashCode() {
                return 965965269;
            }

            public String toString() {
                return "OnboardingAllowBubbleComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAttributionComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingAttributionComplete extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingAttributionComplete(Map<String, ? extends Object> map) {
                super("onboarding_attribution_completed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingAttributionComplete copy$default(OnboardingAttributionComplete onboardingAttributionComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingAttributionComplete.properties;
                }
                return onboardingAttributionComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingAttributionComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingAttributionComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingAttributionComplete) && Intrinsics.m14858c(this.properties, ((OnboardingAttributionComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingAttributionComplete(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAttributionPrimary;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingAttributionPrimary extends OnboardingAnalyticsEvent {
            public static final OnboardingAttributionPrimary INSTANCE = new OnboardingAttributionPrimary();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingAttributionPrimary() {
                super("onboarding_attribution_primary", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingAttributionPrimary);
            }

            public int hashCode() {
                return -1467730084;
            }

            public String toString() {
                return "OnboardingAttributionPrimary";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAttributionSecondary;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingAttributionSecondary extends OnboardingAnalyticsEvent {
            public static final OnboardingAttributionSecondary INSTANCE = new OnboardingAttributionSecondary();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingAttributionSecondary() {
                super("onboarding_attribution_secondary", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingAttributionSecondary);
            }

            public int hashCode() {
                return -714691506;
            }

            public String toString() {
                return "OnboardingAttributionSecondary";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingBatteryMonitorAutoLaunchedDetails;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingBatteryMonitorAutoLaunchedDetails extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingBatteryMonitorAutoLaunchedDetails(Map<String, ? extends Object> map) {
                super("onboarding_battery_monitor_auto_launched_details", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingBatteryMonitorAutoLaunchedDetails copy$default(OnboardingBatteryMonitorAutoLaunchedDetails onboardingBatteryMonitorAutoLaunchedDetails, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingBatteryMonitorAutoLaunchedDetails.properties;
                }
                return onboardingBatteryMonitorAutoLaunchedDetails.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingBatteryMonitorAutoLaunchedDetails copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingBatteryMonitorAutoLaunchedDetails(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingBatteryMonitorAutoLaunchedDetails) && Intrinsics.m14858c(this.properties, ((OnboardingBatteryMonitorAutoLaunchedDetails) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingBatteryMonitorAutoLaunchedDetails(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingBatteryMonitorGranted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingBatteryMonitorGranted extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingBatteryMonitorGranted(Map<String, ? extends Object> map) {
                super("onboarding_battery_monitor_granted", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingBatteryMonitorGranted copy$default(OnboardingBatteryMonitorGranted onboardingBatteryMonitorGranted, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingBatteryMonitorGranted.properties;
                }
                return onboardingBatteryMonitorGranted.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingBatteryMonitorGranted copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingBatteryMonitorGranted(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingBatteryMonitorGranted) && Intrinsics.m14858c(this.properties, ((OnboardingBatteryMonitorGranted) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingBatteryMonitorGranted(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingBatteryMonitorStarted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingBatteryMonitorStarted extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingBatteryMonitorStarted(Map<String, ? extends Object> map) {
                super("onboarding_battery_monitor_started", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingBatteryMonitorStarted copy$default(OnboardingBatteryMonitorStarted onboardingBatteryMonitorStarted, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingBatteryMonitorStarted.properties;
                }
                return onboardingBatteryMonitorStarted.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingBatteryMonitorStarted copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingBatteryMonitorStarted(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingBatteryMonitorStarted) && Intrinsics.m14858c(this.properties, ((OnboardingBatteryMonitorStarted) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingBatteryMonitorStarted(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingBatteryMonitorStopped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingBatteryMonitorStopped extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingBatteryMonitorStopped(Map<String, ? extends Object> map) {
                super("onboarding_battery_monitor_stopped", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingBatteryMonitorStopped copy$default(OnboardingBatteryMonitorStopped onboardingBatteryMonitorStopped, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingBatteryMonitorStopped.properties;
                }
                return onboardingBatteryMonitorStopped.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingBatteryMonitorStopped copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingBatteryMonitorStopped(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingBatteryMonitorStopped) && Intrinsics.m14858c(this.properties, ((OnboardingBatteryMonitorStopped) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingBatteryMonitorStopped(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0083\u0004J\n\u0010\t\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004¨\u0006\r"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "Lcom/wispr/shared/analytics/MarketingFunnelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingComplete extends OnboardingAnalyticsEvent implements MarketingFunnelEvent {
            public static final OnboardingComplete INSTANCE = new OnboardingComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingComplete() {
                super("onboarding_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingComplete);
            }

            public int hashCode() {
                return -951116974;
            }

            public String toString() {
                return "OnboardingComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingCustomizePrivacy;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingCustomizePrivacy extends OnboardingAnalyticsEvent {
            public static final OnboardingCustomizePrivacy INSTANCE = new OnboardingCustomizePrivacy();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingCustomizePrivacy() {
                super("onboarding_customize_privacy", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingCustomizePrivacy);
            }

            public int hashCode() {
                return -1823265058;
            }

            public String toString() {
                return "OnboardingCustomizePrivacy";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingEducationAccessibilityComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingEducationAccessibilityComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingEducationAccessibilityComplete INSTANCE = new OnboardingEducationAccessibilityComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingEducationAccessibilityComplete() {
                super("onboarding_any_app_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingEducationAccessibilityComplete);
            }

            public int hashCode() {
                return -1122415816;
            }

            public String toString() {
                return "OnboardingEducationAccessibilityComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPOPOError;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingPOPOError extends OnboardingAnalyticsEvent {
            public static final OnboardingPOPOError INSTANCE = new OnboardingPOPOError();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingPOPOError() {
                super("onboarding_popo_error", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingPOPOError);
            }

            public int hashCode() {
                return 1969488273;
            }

            public String toString() {
                return "OnboardingPOPOError";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPOPOMicError;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingPOPOMicError extends OnboardingAnalyticsEvent {
            public static final OnboardingPOPOMicError INSTANCE = new OnboardingPOPOMicError();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingPOPOMicError() {
                super("onboarding_popo_mic_error", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingPOPOMicError);
            }

            public int hashCode() {
                return 668780504;
            }

            public String toString() {
                return "OnboardingPOPOMicError";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPipFallbackLaunched;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingPipFallbackLaunched extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingPipFallbackLaunched(Map<String, ? extends Object> map) {
                super("onboarding_pip_fallback_launched", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingPipFallbackLaunched copy$default(OnboardingPipFallbackLaunched onboardingPipFallbackLaunched, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingPipFallbackLaunched.properties;
                }
                return onboardingPipFallbackLaunched.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingPipFallbackLaunched copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingPipFallbackLaunched(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingPipFallbackLaunched) && Intrinsics.m14858c(this.properties, ((OnboardingPipFallbackLaunched) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingPipFallbackLaunched(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPipFirstFrameTimeout;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingPipFirstFrameTimeout extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingPipFirstFrameTimeout(Map<String, ? extends Object> map) {
                super("onboarding_pip_first_frame_timeout", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingPipFirstFrameTimeout copy$default(OnboardingPipFirstFrameTimeout onboardingPipFirstFrameTimeout, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingPipFirstFrameTimeout.properties;
                }
                return onboardingPipFirstFrameTimeout.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingPipFirstFrameTimeout copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingPipFirstFrameTimeout(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingPipFirstFrameTimeout) && Intrinsics.m14858c(this.properties, ((OnboardingPipFirstFrameTimeout) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingPipFirstFrameTimeout(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPipLaunched;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingPipLaunched extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingPipLaunched(Map<String, ? extends Object> map) {
                super("onboarding_pip_launched", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingPipLaunched copy$default(OnboardingPipLaunched onboardingPipLaunched, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingPipLaunched.properties;
                }
                return onboardingPipLaunched.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingPipLaunched copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingPipLaunched(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingPipLaunched) && Intrinsics.m14858c(this.properties, ((OnboardingPipLaunched) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingPipLaunched(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPipNotShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingPipNotShown extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingPipNotShown(Map<String, ? extends Object> map) {
                super("onboarding_pip_not_shown", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingPipNotShown copy$default(OnboardingPipNotShown onboardingPipNotShown, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingPipNotShown.properties;
                }
                return onboardingPipNotShown.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingPipNotShown copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingPipNotShown(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingPipNotShown) && Intrinsics.m14858c(this.properties, ((OnboardingPipNotShown) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingPipNotShown(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPipShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingPipShown extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingPipShown(Map<String, ? extends Object> map) {
                super("onboarding_pip_shown", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingPipShown copy$default(OnboardingPipShown onboardingPipShown, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingPipShown.properties;
                }
                return onboardingPipShown.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingPipShown copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingPipShown(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingPipShown) && Intrinsics.m14858c(this.properties, ((OnboardingPipShown) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingPipShown(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPttError;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingPttError extends OnboardingAnalyticsEvent {
            public static final OnboardingPttError INSTANCE = new OnboardingPttError();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingPttError() {
                super("onboarding_ptt_error", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingPttError);
            }

            public int hashCode() {
                return 534015761;
            }

            public String toString() {
                return "OnboardingPttError";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingPttMicError;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingPttMicError extends OnboardingAnalyticsEvent {
            public static final OnboardingPttMicError INSTANCE = new OnboardingPttMicError();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingPttMicError() {
                super("onboarding_ptt_mic_error", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingPttMicError);
            }

            public int hashCode() {
                return 1496541784;
            }

            public String toString() {
                return "OnboardingPttMicError";
            }
        }

        @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0083\u0004J\n\u0010\t\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004¨\u0006\r"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingStart;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "Lcom/wispr/shared/analytics/MarketingFunnelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingStart extends OnboardingAnalyticsEvent implements MarketingFunnelEvent {
            public static final OnboardingStart INSTANCE = new OnboardingStart();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingStart() {
                super("onboarding_start", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingStart);
            }

            public int hashCode() {
                return -437667607;
            }

            public String toString() {
                return "OnboardingStart";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYBubbleIntroComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYBubbleIntroComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYBubbleIntroComplete INSTANCE = new OnboardingTIYBubbleIntroComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYBubbleIntroComplete() {
                super("onboarding_bubble_intro_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYBubbleIntroComplete);
            }

            public int hashCode() {
                return -1465140818;
            }

            public String toString() {
                return "OnboardingTIYBubbleIntroComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYComplete INSTANCE = new OnboardingTIYComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYComplete() {
                super("onboarding_tiy_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYComplete);
            }

            public int hashCode() {
                return 1128112452;
            }

            public String toString() {
                return "OnboardingTIYComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYEmailProcessingComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYEmailProcessingComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYEmailProcessingComplete INSTANCE = new OnboardingTIYEmailProcessingComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYEmailProcessingComplete() {
                super("onboarding_tiy_email_processing_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYEmailProcessingComplete);
            }

            public int hashCode() {
                return -1835404611;
            }

            public String toString() {
                return "OnboardingTIYEmailProcessingComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYEmailSkipped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYEmailSkipped extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYEmailSkipped INSTANCE = new OnboardingTIYEmailSkipped();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYEmailSkipped() {
                super("onboarding_tiy_email_skipped", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYEmailSkipped);
            }

            public int hashCode() {
                return -630317441;
            }

            public String toString() {
                return "OnboardingTIYEmailSkipped";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYEmailTapComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYEmailTapComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYEmailTapComplete INSTANCE = new OnboardingTIYEmailTapComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYEmailTapComplete() {
                super("onboarding_tiy_email_tap_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYEmailTapComplete);
            }

            public int hashCode() {
                return 1343846859;
            }

            public String toString() {
                return "OnboardingTIYEmailTapComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYIntroComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYIntroComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYIntroComplete INSTANCE = new OnboardingTIYIntroComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYIntroComplete() {
                super("onboarding_intro_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYIntroComplete);
            }

            public int hashCode() {
                return -238637414;
            }

            public String toString() {
                return "OnboardingTIYIntroComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYLatchTimeout;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYLatchTimeout extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYLatchTimeout INSTANCE = new OnboardingTIYLatchTimeout();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYLatchTimeout() {
                super("onboarding_tiy_latch_timeout", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYLatchTimeout);
            }

            public int hashCode() {
                return 1335181576;
            }

            public String toString() {
                return "OnboardingTIYLatchTimeout";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYNativeMicPermissionComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYNativeMicPermissionComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYNativeMicPermissionComplete INSTANCE = new OnboardingTIYNativeMicPermissionComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYNativeMicPermissionComplete() {
                super("onboarding_tiy_native_mic_permission_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYNativeMicPermissionComplete);
            }

            public int hashCode() {
                return 1059693837;
            }

            public String toString() {
                return "OnboardingTIYNativeMicPermissionComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYNotesProcessingComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYNotesProcessingComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYNotesProcessingComplete INSTANCE = new OnboardingTIYNotesProcessingComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYNotesProcessingComplete() {
                super("onboarding_tiy_notes_processing_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYNotesProcessingComplete);
            }

            public int hashCode() {
                return 736056994;
            }

            public String toString() {
                return "OnboardingTIYNotesProcessingComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYNotesSkipped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYNotesSkipped extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYNotesSkipped INSTANCE = new OnboardingTIYNotesSkipped();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYNotesSkipped() {
                super("onboarding_tiy_notes_skipped", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYNotesSkipped);
            }

            public int hashCode() {
                return -251643974;
            }

            public String toString() {
                return "OnboardingTIYNotesSkipped";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYNotesTapComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYNotesTapComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYNotesTapComplete INSTANCE = new OnboardingTIYNotesTapComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYNotesTapComplete() {
                super("onboarding_tiy_notes_tap_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYNotesTapComplete);
            }

            public int hashCode() {
                return 825654662;
            }

            public String toString() {
                return "OnboardingTIYNotesTapComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPOPOComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYPOPOComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYPOPOComplete INSTANCE = new OnboardingTIYPOPOComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYPOPOComplete() {
                super("onboarding_tiy_popo_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYPOPOComplete);
            }

            public int hashCode() {
                return -1638390270;
            }

            public String toString() {
                return "OnboardingTIYPOPOComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPOPOProcessingComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYPOPOProcessingComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYPOPOProcessingComplete INSTANCE = new OnboardingTIYPOPOProcessingComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYPOPOProcessingComplete() {
                super("onboarding_tiy_popo_processing_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYPOPOProcessingComplete);
            }

            public int hashCode() {
                return 1983991541;
            }

            public String toString() {
                return "OnboardingTIYPOPOProcessingComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPOPTapBubbleComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYPOPTapBubbleComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYPOPTapBubbleComplete INSTANCE = new OnboardingTIYPOPTapBubbleComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYPOPTapBubbleComplete() {
                super("onboarding_tiy_popo_tap_bubble_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYPOPTapBubbleComplete);
            }

            public int hashCode() {
                return 1579386274;
            }

            public String toString() {
                return "OnboardingTIYPOPTapBubbleComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPTTComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYPTTComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYPTTComplete INSTANCE = new OnboardingTIYPTTComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYPTTComplete() {
                super("onboarding_tiy_ptt_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYPTTComplete);
            }

            public int hashCode() {
                return -1682840482;
            }

            public String toString() {
                return "OnboardingTIYPTTComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPTTIntroComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYPTTIntroComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYPTTIntroComplete INSTANCE = new OnboardingTIYPTTIntroComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYPTTIntroComplete() {
                super("onboarding_tiy_ptt_intro_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYPTTIntroComplete);
            }

            public int hashCode() {
                return 1122126784;
            }

            public String toString() {
                return "OnboardingTIYPTTIntroComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPTTProcessingComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYPTTProcessingComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYPTTProcessingComplete INSTANCE = new OnboardingTIYPTTProcessingComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYPTTProcessingComplete() {
                super("onboarding_tiy_ptt_processing_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYPTTProcessingComplete);
            }

            public int hashCode() {
                return -1758082479;
            }

            public String toString() {
                return "OnboardingTIYPTTProcessingComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYPTTTapBubbleComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYPTTTapBubbleComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYPTTTapBubbleComplete INSTANCE = new OnboardingTIYPTTTapBubbleComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYPTTTapBubbleComplete() {
                super("onboarding_tiy_ptt_tap_bubble_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYPTTTapBubbleComplete);
            }

            public int hashCode() {
                return 1958672099;
            }

            public String toString() {
                return "OnboardingTIYPTTTapBubbleComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYTapOutsideComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYTapOutsideComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYTapOutsideComplete INSTANCE = new OnboardingTIYTapOutsideComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYTapOutsideComplete() {
                super("onboarding_tiy_tap_outside_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYTapOutsideComplete);
            }

            public int hashCode() {
                return 841273894;
            }

            public String toString() {
                return "OnboardingTIYTapOutsideComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYTapTextComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYTapTextComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingTIYTapTextComplete INSTANCE = new OnboardingTIYTapTextComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingTIYTapTextComplete() {
                super("onboarding_tiy_tap_text_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingTIYTapTextComplete);
            }

            public int hashCode() {
                return -936209826;
            }

            public String toString() {
                return "OnboardingTIYTapTextComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingValuePropComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingValuePropComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingValuePropComplete INSTANCE = new OnboardingValuePropComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingValuePropComplete() {
                super("onboarding_value_prop_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingValuePropComplete);
            }

            public int hashCode() {
                return -1373778988;
            }

            public String toString() {
                return "OnboardingValuePropComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingVideoComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingVideoComplete extends OnboardingAnalyticsEvent {
            public static final OnboardingVideoComplete INSTANCE = new OnboardingVideoComplete();

            /* JADX WARN: Multi-variable type inference failed */
            private OnboardingVideoComplete() {
                super("onboarding_video_complete", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingVideoComplete);
            }

            public int hashCode() {
                return -677479333;
            }

            public String toString() {
                return "OnboardingVideoComplete";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingWorkEnvironmentComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingWorkEnvironmentComplete extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingWorkEnvironmentComplete(Map<String, ? extends Object> map) {
                super("onboarding_work_environment_complete", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingWorkEnvironmentComplete copy$default(OnboardingWorkEnvironmentComplete onboardingWorkEnvironmentComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingWorkEnvironmentComplete.properties;
                }
                return onboardingWorkEnvironmentComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingWorkEnvironmentComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingWorkEnvironmentComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingWorkEnvironmentComplete) && Intrinsics.m14858c(this.properties, ((OnboardingWorkEnvironmentComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingWorkEnvironmentComplete(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$ValuePropViewed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class ValuePropViewed extends OnboardingAnalyticsEvent {
            public static final ValuePropViewed INSTANCE = new ValuePropViewed();

            /* JADX WARN: Multi-variable type inference failed */
            private ValuePropViewed() {
                super("value_prop_viewed", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ValuePropViewed);
            }

            public int hashCode() {
                return 482279802;
            }

            public String toString() {
                return "ValuePropViewed";
            }
        }

        public /* synthetic */ OnboardingAnalyticsEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map, null);
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingLanguageComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingLanguageComplete extends OnboardingAnalyticsEvent {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingLanguageComplete(Map<String, ? extends Object> map) {
                super("onboarding_language_complete", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingLanguageComplete copy$default(OnboardingLanguageComplete onboardingLanguageComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingLanguageComplete.properties;
                }
                return onboardingLanguageComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingLanguageComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingLanguageComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingLanguageComplete) && Intrinsics.m14858c(this.properties, ((OnboardingLanguageComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingLanguageComplete(properties=", this.properties, ")");
            }

            @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingLanguageComplete$Companion;", "", "<init>", "()V", "of", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingLanguageComplete;", "selectedLanguageCodes", "", "", "suggestedLanguageCodes", "osCountryCode", "suggestionAddedCount", "", "languageSuggestionsArm", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: of */
                public final OnboardingLanguageComplete m6769of(List<String> selectedLanguageCodes, List<String> suggestedLanguageCodes, String osCountryCode, int suggestionAddedCount, String languageSuggestionsArm) {
                    selectedLanguageCodes.getClass();
                    suggestedLanguageCodes.getClass();
                    languageSuggestionsArm.getClass();
                    MapBuilder mapBuilder = new MapBuilder();
                    mapBuilder.put(Property.SELECTED_LANGUAGES.getKey(), selectedLanguageCodes);
                    mapBuilder.put(Property.SUGGESTED_LANGUAGES.getKey(), suggestedLanguageCodes);
                    if (osCountryCode != null) {
                        mapBuilder.put(Property.OS_COUNTRY_CODE.getKey(), osCountryCode);
                    }
                    mapBuilder.put(Property.SUGGESTION_ADDED_COUNT.getKey(), Integer.valueOf(suggestionAddedCount));
                    mapBuilder.put(Property.LANGUAGE_SUGGESTIONS_ARM.getKey(), languageSuggestionsArm);
                    return new OnboardingLanguageComplete(mapBuilder.m14824b());
                }

                private Companion() {
                }
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYIntroVideoComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYIntroVideoComplete extends OnboardingAnalyticsEvent {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Map<String, Object> properties;

            public /* synthetic */ OnboardingTIYIntroVideoComplete(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingTIYIntroVideoComplete copy$default(OnboardingTIYIntroVideoComplete onboardingTIYIntroVideoComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingTIYIntroVideoComplete.properties;
                }
                return onboardingTIYIntroVideoComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingTIYIntroVideoComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingTIYIntroVideoComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingTIYIntroVideoComplete) && Intrinsics.m14858c(this.properties, ((OnboardingTIYIntroVideoComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingTIYIntroVideoComplete(properties=", this.properties, ")");
            }

            @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYIntroVideoComplete$Companion;", "", "<init>", "()V", "of", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYIntroVideoComplete;", "tiyPttRevampVariant", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: of */
                public final OnboardingTIYIntroVideoComplete m6770of(String tiyPttRevampVariant) {
                    MapBuilder mapBuilder = new MapBuilder();
                    if (tiyPttRevampVariant != null) {
                        mapBuilder.put("$feature/" + RemoteConfigKeys.AndroidOnboardingTiyPttRevamp.getKey(), tiyPttRevampVariant);
                    }
                    return new OnboardingTIYIntroVideoComplete(mapBuilder.m14824b());
                }

                private Companion() {
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public OnboardingTIYIntroVideoComplete() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingTIYIntroVideoComplete(Map<String, ? extends Object> map) {
                super("onboarding_tiy_intro_video_complete", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private OnboardingAnalyticsEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$LoginCompleteEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class LoginCompleteEvent extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ LoginCompleteEvent(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LoginCompleteEvent copy$default(LoginCompleteEvent loginCompleteEvent, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = loginCompleteEvent.properties;
                }
                return loginCompleteEvent.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final LoginCompleteEvent copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new LoginCompleteEvent(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LoginCompleteEvent) && Intrinsics.m14858c(this.properties, ((LoginCompleteEvent) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("LoginCompleteEvent(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public LoginCompleteEvent() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoginCompleteEvent(Map<String, ? extends Object> map) {
                super("onboarding_login_complete", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingAllowAccessibilityIntro;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingAllowAccessibilityIntro extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ OnboardingAllowAccessibilityIntro(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingAllowAccessibilityIntro copy$default(OnboardingAllowAccessibilityIntro onboardingAllowAccessibilityIntro, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingAllowAccessibilityIntro.properties;
                }
                return onboardingAllowAccessibilityIntro.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingAllowAccessibilityIntro copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingAllowAccessibilityIntro(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingAllowAccessibilityIntro) && Intrinsics.m14858c(this.properties, ((OnboardingAllowAccessibilityIntro) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingAllowAccessibilityIntro(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public OnboardingAllowAccessibilityIntro() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingAllowAccessibilityIntro(Map<String, ? extends Object> map) {
                super("onboarding_allow_accessibility_intro", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingNotifComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingNotifComplete extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ OnboardingNotifComplete(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingNotifComplete copy$default(OnboardingNotifComplete onboardingNotifComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingNotifComplete.properties;
                }
                return onboardingNotifComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingNotifComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingNotifComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingNotifComplete) && Intrinsics.m14858c(this.properties, ((OnboardingNotifComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingNotifComplete(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public OnboardingNotifComplete() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingNotifComplete(Map<String, ? extends Object> map) {
                super("onboarding_notif_complete", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYEmailComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYEmailComplete extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ OnboardingTIYEmailComplete(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingTIYEmailComplete copy$default(OnboardingTIYEmailComplete onboardingTIYEmailComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingTIYEmailComplete.properties;
                }
                return onboardingTIYEmailComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingTIYEmailComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingTIYEmailComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingTIYEmailComplete) && Intrinsics.m14858c(this.properties, ((OnboardingTIYEmailComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingTIYEmailComplete(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public OnboardingTIYEmailComplete() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingTIYEmailComplete(Map<String, ? extends Object> map) {
                super("onboarding_tiy_email_complete", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYExposureExcluded;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYExposureExcluded extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ OnboardingTIYExposureExcluded(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingTIYExposureExcluded copy$default(OnboardingTIYExposureExcluded onboardingTIYExposureExcluded, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingTIYExposureExcluded.properties;
                }
                return onboardingTIYExposureExcluded.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingTIYExposureExcluded copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingTIYExposureExcluded(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingTIYExposureExcluded) && Intrinsics.m14858c(this.properties, ((OnboardingTIYExposureExcluded) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingTIYExposureExcluded(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public OnboardingTIYExposureExcluded() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingTIYExposureExcluded(Map<String, ? extends Object> map) {
                super("onboarding_tiy_exposure_excluded", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingTIYNotesComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingTIYNotesComplete extends OnboardingAnalyticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ OnboardingTIYNotesComplete(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingTIYNotesComplete copy$default(OnboardingTIYNotesComplete onboardingTIYNotesComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingTIYNotesComplete.properties;
                }
                return onboardingTIYNotesComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingTIYNotesComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingTIYNotesComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingTIYNotesComplete) && Intrinsics.m14858c(this.properties, ((OnboardingTIYNotesComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.OnboardingAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingTIYNotesComplete(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public OnboardingTIYNotesComplete() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingTIYNotesComplete(Map<String, ? extends Object> map) {
                super("onboarding_tiy_notes_complete", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        public /* synthetic */ OnboardingAnalyticsEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0003\bá\u0001\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001j\u0003\b\u0092\u0001j\u0003\b\u0093\u0001j\u0003\b\u0094\u0001j\u0003\b\u0095\u0001j\u0003\b\u0096\u0001j\u0003\b\u0097\u0001j\u0003\b\u0098\u0001j\u0003\b\u0099\u0001j\u0003\b\u009a\u0001j\u0003\b\u009b\u0001j\u0003\b\u009c\u0001j\u0003\b\u009d\u0001j\u0003\b\u009e\u0001j\u0003\b\u009f\u0001j\u0003\b \u0001j\u0003\b¡\u0001j\u0003\b¢\u0001j\u0003\b£\u0001j\u0003\b¤\u0001j\u0003\b¥\u0001j\u0003\b¦\u0001j\u0003\b§\u0001j\u0003\b¨\u0001j\u0003\b©\u0001j\u0003\bª\u0001j\u0003\b«\u0001j\u0003\b¬\u0001j\u0003\b\u00ad\u0001j\u0003\b®\u0001j\u0003\b¯\u0001j\u0003\b°\u0001j\u0003\b±\u0001j\u0003\b²\u0001j\u0003\b³\u0001j\u0003\b´\u0001j\u0003\bµ\u0001j\u0003\b¶\u0001j\u0003\b·\u0001j\u0003\b¸\u0001j\u0003\b¹\u0001j\u0003\bº\u0001j\u0003\b»\u0001j\u0003\b¼\u0001j\u0003\b½\u0001j\u0003\b¾\u0001j\u0003\b¿\u0001j\u0003\bÀ\u0001j\u0003\bÁ\u0001j\u0003\bÂ\u0001j\u0003\bÃ\u0001j\u0003\bÄ\u0001j\u0003\bÅ\u0001j\u0003\bÆ\u0001j\u0003\bÇ\u0001j\u0003\bÈ\u0001j\u0003\bÉ\u0001j\u0003\bÊ\u0001j\u0003\bË\u0001j\u0003\bÌ\u0001j\u0003\bÍ\u0001j\u0003\bÎ\u0001j\u0003\bÏ\u0001j\u0003\bÐ\u0001j\u0003\bÑ\u0001j\u0003\bÒ\u0001j\u0003\bÓ\u0001j\u0003\bÔ\u0001j\u0003\bÕ\u0001j\u0003\bÖ\u0001j\u0003\b×\u0001j\u0003\bØ\u0001j\u0003\bÙ\u0001j\u0003\bÚ\u0001j\u0003\bÛ\u0001j\u0003\bÜ\u0001j\u0003\bÝ\u0001j\u0003\bÞ\u0001j\u0003\bß\u0001j\u0003\bà\u0001j\u0003\bá\u0001j\u0003\bâ\u0001j\u0003\bã\u0001¨\u0006ä\u0001"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$Property;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ADOPTED", "APP_BUNDLE_ID", "APP_NAME", "APP_TYPE", "APP_URL", "APP_VERSION", "APPS", "ARCHITECTURE", "ASR_TEXT", "ATTRIBUTION", "SECONDARY_ATTRIBUTION", "ROLE", "INDUSTRY", "WORK_ENVIRONMENT", "AUDIO_DURATION", "AUDIO_ENCODING", "BASETEN_COMPONENT_TIMES", "BASETEN_ENDPOINT", "BASETEN_NETWORK_METRICS", "CARD", "CATEGORY", "CHARACTER_COUNT", "CONTENT_REPLACE", "CTA", "DETECTED_LANGUAGE", "DURATION", "EMAIL", "ERROR", "EXTENSION_NAME", "FAILURE_REASON", "AUTH_SURFACE", "WORKOS_HOST", "WORKOS_SESSION_ID", "BEARER_AGE_HOURS", "HOURS_PAST_EXPIRY", "INSTALL_AGE_DAYS", "PRIMARY_SESSION", "PRIMARY_VARIANT", "MIGRATE_PRIMARY", "WORKOS_CAPABLE", "FLAGS_READY", "FLAG_WAIT_MS", "ATTEMPT_ID", "OTP_RESUMED", "SEND_INDEX", "SESSION_PROVIDER", "AUTH_METHOD", "FALLBACK_ERROR_MESSAGE", "FALLBACK_LEVEL", "FALLBACK_REASON", "FEATURE_FLAGS", "FULL_ACCESS_GRANTED", "GRANTED", "IS_FIRST_LOGIN", "IS_PRO", "IS_REPLACEMENT", "LANGUAGE", "LANGUAGE_SUGGESTIONS_ARM", "MICROPHONE", "MODAL", "NOTIFICATION_NAME", "NOTIFICATION_STATE", "NOTIFICATIONS", "OFFERING_ID", "ONBOARDING_VERSION", "ORIGINAL_TIMESTAMP", "OS_COUNTRY_CODE", "OUTCOME", "PAGE", "PASTE_TEXT", "PASTE_TEXT_STATUS", "PLAN", "PLAN_TYPE", "PLATFORM", "PROCESSING_DURATION", "PRODUCT_ID", "SELECTED_LANGUAGES", "SELECTION", "SERVER_STATUS", "SHOW_ME_HOW", "SOURCE", "START_TIME", "STATE", "SUCCESS", "SUGGESTED_LANGUAGES", "SUGGESTION_ADDED_COUNT", "TRANSCRIPT_ID", "TRANSCRIPT_ENTITY_ID", "VALUE", "VARIANT", "WORDS_REMAINING", "TIMEZONE_OFFSET", "USED_BACKUP_MODEL", "USER_ID", "WORD_COUNT", "AX_CONTEXT_LENGTH", "CONTENT_TEXT_LENGTH", "AX_CONTEXT_TIME", "ACTIVATION_METHOD", "COMMIT_TEXT_OUTCOME", "COMMIT_TEXT_OUTCOME_BY_ATTEMPT", "COMMIT_TEXT_OUTCOME_AX", "SUCCESS_KIND", "SUCCESS_DEGRADED", "EDITOR_INFO_INPUT_TYPE", "GET_SURROUNDING_TEXT_CALL_DURATIONS_MS", "SURROUNDING_TEXT_PROBE_SOURCE", "KEYBOARD_IS_VISIBLE", "FOCUSED_CLASS_NAME", "INSERTION_ARM", "EXPERIMENT_VARIANT", "FLAGS_LOADED_AT_INSERTION", "INSERTION_ARM_CACHE_COLD", "INSERTION_VERIFY_SOURCE", "INSERTION_STEPS", "INSERTION_SESSION_STATE", "INSERTION_REPLY_CONTEXT", "INSERTION_MUTEX_WAIT_MS", "INSERTION_GATE_WAIT_MS", "INSERTION_SIGNAL_WAIT_MS", "INSERTION_SURROUNDING_READ_MS", "INSERTION_TOTAL_MS", "INSERTION_KEEPALIVE_PROBE_AGE_MS", "INSERTION_KEEPALIVE_TICKS_OK", "INSERTION_KEEPALIVE_TICKS", "INSERTION_KEEPALIVE_ARMED", "INSERTION_KEEPALIVE_NUDGES", "INSERTION_KEEPALIVE_NUDGE_RECOVERED", "NODE_WRITE_DECISION", "NODE_PHANTOM_EVIDENCE", "NODE_CARET_CLASS", "NODE_SPLICED_PREFIX_LEN", "NODE_BYTES_STABLE", "NODE_CARET_END_AT_RISK", "TRANSCRIPT_HINT_OVERLAP", "NODE_FIX_MODE", "NODE_VERIFY_RESCUE", "NODE_REACQUIRE_OUTCOME", "NODE_REFUSAL_EVIDENCE", "NODE_PLACEHOLDER_SOURCE", "PRECOMMIT_PROBE", "VERIFY_MISS_SOURCE", "DEVICE_MANUFACTURER", "APP", "URL", "PASTE_TEXT_AT", "DEATH_REASON", "DEATH_REASON_NAME", "DEATH_IMPORTANCE", "DEATH_DESCRIPTION", "DEATH_TIMESTAMP", "TIME_SINCE_DEATH_MS", "BATTERY_OPT_IGNORED", "CLEAN_SHUTDOWN", "EVENT_TYPE", "UPTIME_MS", "OLD_KEYBOARD_STATE", "NEW_KEYBOARD_STATE", "APP_PACKAGE", "TRANSCRIPTION_ID", "TERMINATED_BY", "TERMINATION_REASON", "TERMINATION_SOURCE", "PERMISSION_CHANGE_REASON", "PERMISSION_CHANGED_BY", "SERVICE_ENABLED", "SERVICE_RUNTIME_MS", "EXIT_RECORD_INDEX", "WAS_SERVING", "DEATH_PSS_KB", "DEATH_RSS_KB", "BRIDGE_PARKING_ENABLED", "EXAMPLE_MATCHED", "TIY_EXPOSURE_EXCLUSION_REASON", "AUTH_PROVIDER", "AUTH_STAGE", "AUTH_ELAPSED_MS", "AUTH_LAUNCH_MODE", "AUTH_HANDLER_PACKAGE", "AUTH_BROWSER_SELECTION", "AUTH_DEFAULT_BROWSER", "AUTH_CHROME_ARM", "AUTH_TAB_ARM", "AUTH_CHROME_ELIGIBLE", "AUTH_TAB_ELIGIBLE", "AUTH_RESUMED_FROM_PROCESS_DEATH", "AUTH_HTTP_CODE", "LIFETIME_SECONDS", "REMAINING_SECONDS", "MIGRATION_TRIGGER", "SAMPLE_RATE_BPS", "RENEWAL_VARIANT", "STYLE", "STAGE", "IS_ONBOARDING", "PERSONAL_STYLE", "WORK_STYLE", "EMAIL_STYLE", "OTHER_STYLE", AccessibilityGhostTelemetry.REASON_GHOST_PROBE, "GHOST_ATTACH_RESULT", "GHOST_SPAWN_COUNT_HOUR", "GHOST_SPAWN_COUNT_EPISODE", "GHOST_RECOVERY_PATH", AccessibilityGhostTelemetry.REASON_GHOST_CONFIRMED, "GHOST_KIND", "GHOST_RETRY_SOURCE", "GHOST_ORIGIN_LOSS_ID", "NOTIFICATION_CHANNEL_IMPORTANCE", "NOTIFICATION_DND_FILTER", "RECOVERY_SURFACE", "DETECTED_VIA", "IN_APP_MESSAGE_ID", "IN_APP_DELIVERY_ID", "IN_APP_ACTION_NAME", "IN_APP_ACTION_VALUE", "PAYMENT_APP_RECENT", "PAYMENT_APP_RECENCY", "PACKAGE_SOURCE", "INSTALLER", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Property {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ Property[] $VALUES;
        private final String key;
        public static final Property ADOPTED = new Property("ADOPTED", 0, bw6.ADOPTED);
        public static final Property APP_BUNDLE_ID = new Property("APP_BUNDLE_ID", 1, "appBundleID");
        public static final Property APP_NAME = new Property("APP_NAME", 2, "appName");
        public static final Property APP_TYPE = new Property("APP_TYPE", 3, "appType");
        public static final Property APP_URL = new Property("APP_URL", 4, "appURL");
        public static final Property APP_VERSION = new Property("APP_VERSION", 5, "app_version");
        public static final Property APPS = new Property("APPS", 6, "apps");
        public static final Property ARCHITECTURE = new Property("ARCHITECTURE", 7, "architecture");
        public static final Property ASR_TEXT = new Property("ASR_TEXT", 8, "asr_text");
        public static final Property ATTRIBUTION = new Property("ATTRIBUTION", 9, "attribution");
        public static final Property SECONDARY_ATTRIBUTION = new Property("SECONDARY_ATTRIBUTION", 10, "secondary_attribution");
        public static final Property ROLE = new Property("ROLE", 11, OnboardingAnswerKeys.ROLE);
        public static final Property INDUSTRY = new Property("INDUSTRY", 12, OnboardingAnswerKeys.INDUSTRY);
        public static final Property WORK_ENVIRONMENT = new Property("WORK_ENVIRONMENT", 13, OnboardingAnswerKeys.WORK_ENVIRONMENT);
        public static final Property AUDIO_DURATION = new Property("AUDIO_DURATION", 14, "audio_duration");
        public static final Property AUDIO_ENCODING = new Property("AUDIO_ENCODING", 15, "audio_encoding");
        public static final Property BASETEN_COMPONENT_TIMES = new Property("BASETEN_COMPONENT_TIMES", 16, "basetenComponentTimes");
        public static final Property BASETEN_ENDPOINT = new Property("BASETEN_ENDPOINT", 17, "baseten_endpoint");
        public static final Property BASETEN_NETWORK_METRICS = new Property("BASETEN_NETWORK_METRICS", 18, "basetenNetworkMetrics");
        public static final Property CARD = new Property("CARD", 19, "card");
        public static final Property CATEGORY = new Property("CATEGORY", 20, "category");
        public static final Property CHARACTER_COUNT = new Property("CHARACTER_COUNT", 21, "num_chars");
        public static final Property CONTENT_REPLACE = new Property("CONTENT_REPLACE", 22, "content_replaced");
        public static final Property CTA = new Property("CTA", 23, WordLimitSheetKind.PROPERTY_CTA);
        public static final Property DETECTED_LANGUAGE = new Property("DETECTED_LANGUAGE", 24, "detected_language");
        public static final Property DURATION = new Property("DURATION", 25, "duration");
        public static final Property EMAIL = new Property("EMAIL", 26, CustomerIoInteractor.TRAIT_EMAIL);
        public static final Property ERROR = new Property("ERROR", 27, AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT);
        public static final Property EXTENSION_NAME = new Property("EXTENSION_NAME", 28, "extension_name");
        public static final Property FAILURE_REASON = new Property("FAILURE_REASON", 29, "failure_reason");
        public static final Property AUTH_SURFACE = new Property("AUTH_SURFACE", 30, "auth_surface");
        public static final Property WORKOS_HOST = new Property("WORKOS_HOST", 31, AuthSignalTelemetry.C1705a.f11510h);
        public static final Property WORKOS_SESSION_ID = new Property("WORKOS_SESSION_ID", 32, "workos_session_id");
        public static final Property BEARER_AGE_HOURS = new Property("BEARER_AGE_HOURS", 33, "bearer_age_hours");
        public static final Property HOURS_PAST_EXPIRY = new Property("HOURS_PAST_EXPIRY", 34, "hours_past_expiry");
        public static final Property INSTALL_AGE_DAYS = new Property("INSTALL_AGE_DAYS", 35, "install_age_days");
        public static final Property PRIMARY_SESSION = new Property("PRIMARY_SESSION", 36, "primary_session");
        public static final Property PRIMARY_VARIANT = new Property("PRIMARY_VARIANT", 37, "primary_variant");
        public static final Property MIGRATE_PRIMARY = new Property("MIGRATE_PRIMARY", 38, "migrate_primary");
        public static final Property WORKOS_CAPABLE = new Property("WORKOS_CAPABLE", 39, "workos_capable");
        public static final Property FLAGS_READY = new Property("FLAGS_READY", 40, "flags_ready");
        public static final Property FLAG_WAIT_MS = new Property("FLAG_WAIT_MS", 41, "flag_wait_ms");
        public static final Property ATTEMPT_ID = new Property("ATTEMPT_ID", 42, "attempt_id");
        public static final Property OTP_RESUMED = new Property("OTP_RESUMED", 43, "otp_resumed");
        public static final Property SEND_INDEX = new Property("SEND_INDEX", 44, "send_index");
        public static final Property SESSION_PROVIDER = new Property("SESSION_PROVIDER", 45, "session_provider");
        public static final Property AUTH_METHOD = new Property("AUTH_METHOD", 46, "auth_method");
        public static final Property FALLBACK_ERROR_MESSAGE = new Property("FALLBACK_ERROR_MESSAGE", 47, "fallback_error_message");
        public static final Property FALLBACK_LEVEL = new Property("FALLBACK_LEVEL", 48, "fallback_level");
        public static final Property FALLBACK_REASON = new Property("FALLBACK_REASON", 49, "fallback_reason");
        public static final Property FEATURE_FLAGS = new Property("FEATURE_FLAGS", 50, "feature_flags");
        public static final Property FULL_ACCESS_GRANTED = new Property("FULL_ACCESS_GRANTED", 51, "fullAccessGranted");
        public static final Property GRANTED = new Property("GRANTED", 52, "granted");
        public static final Property IS_FIRST_LOGIN = new Property("IS_FIRST_LOGIN", 53, "is_first_login");
        public static final Property IS_PRO = new Property("IS_PRO", 54, CustomerIoInteractor.TRAIT_IS_PRO);
        public static final Property IS_REPLACEMENT = new Property("IS_REPLACEMENT", 55, "is_replacement");
        public static final Property LANGUAGE = new Property("LANGUAGE", 56, "language");
        public static final Property LANGUAGE_SUGGESTIONS_ARM = new Property("LANGUAGE_SUGGESTIONS_ARM", 57, "language_suggestions_arm");
        public static final Property MICROPHONE = new Property("MICROPHONE", 58, "microphone");
        public static final Property MODAL = new Property("MODAL", 59, "modal");
        public static final Property NOTIFICATION_NAME = new Property("NOTIFICATION_NAME", 60, "notification_name");
        public static final Property NOTIFICATION_STATE = new Property("NOTIFICATION_STATE", 61, "notification_state");
        public static final Property NOTIFICATIONS = new Property("NOTIFICATIONS", 62, "notifications");
        public static final Property OFFERING_ID = new Property("OFFERING_ID", 63, "offering_id");
        public static final Property ONBOARDING_VERSION = new Property("ONBOARDING_VERSION", 64, "onboarding_version");
        public static final Property ORIGINAL_TIMESTAMP = new Property("ORIGINAL_TIMESTAMP", 65, "originalTimestamp");
        public static final Property OS_COUNTRY_CODE = new Property("OS_COUNTRY_CODE", 66, "os_country_code");
        public static final Property OUTCOME = new Property("OUTCOME", 67, AuthSignalTelemetry.C1705a.f11505c);
        public static final Property PAGE = new Property("PAGE", 68, "page");
        public static final Property PASTE_TEXT = new Property("PASTE_TEXT", 69, AudioSharingTelemetry.Content.TEXT);
        public static final Property PASTE_TEXT_STATUS = new Property("PASTE_TEXT_STATUS", 70, "status");
        public static final Property PLAN = new Property("PLAN", 71, CustomerIoInteractor.TRAIT_PLAN);
        public static final Property PLAN_TYPE = new Property("PLAN_TYPE", 72, "plan_type");
        public static final Property PLATFORM = new Property("PLATFORM", 73, "platform");
        public static final Property PROCESSING_DURATION = new Property("PROCESSING_DURATION", 74, "transcription_processing_time");
        public static final Property PRODUCT_ID = new Property("PRODUCT_ID", 75, DiagnosticsTracker.PRODUCT_ID_KEY);
        public static final Property SELECTED_LANGUAGES = new Property("SELECTED_LANGUAGES", 76, "selected_languages");
        public static final Property SELECTION = new Property("SELECTION", 77, "selection");
        public static final Property SERVER_STATUS = new Property("SERVER_STATUS", 78, "server_status");
        public static final Property SHOW_ME_HOW = new Property("SHOW_ME_HOW", 79, "showMeHow");
        public static final Property SOURCE = new Property("SOURCE", 80, "source");
        public static final Property START_TIME = new Property("START_TIME", 81, "startTime");
        public static final Property STATE = new Property("STATE", 82, "state");
        public static final Property SUCCESS = new Property("SUCCESS", 83, "success");
        public static final Property SUGGESTED_LANGUAGES = new Property("SUGGESTED_LANGUAGES", 84, "suggested_languages");
        public static final Property SUGGESTION_ADDED_COUNT = new Property("SUGGESTION_ADDED_COUNT", 85, "suggestion_added_count");
        public static final Property TRANSCRIPT_ID = new Property("TRANSCRIPT_ID", 86, "transcriptUuid");
        public static final Property TRANSCRIPT_ENTITY_ID = new Property("TRANSCRIPT_ENTITY_ID", 87, "transcriptEntityUUID");
        public static final Property VALUE = new Property("VALUE", 88, "value");
        public static final Property VARIANT = new Property("VARIANT", 89, "variant");
        public static final Property WORDS_REMAINING = new Property("WORDS_REMAINING", 90, "words_remaining");
        public static final Property TIMEZONE_OFFSET = new Property("TIMEZONE_OFFSET", 91, "timezoneOffset");
        public static final Property USED_BACKUP_MODEL = new Property("USED_BACKUP_MODEL", 92, "used_backup_model");
        public static final Property USER_ID = new Property("USER_ID", 93, "user_id");
        public static final Property WORD_COUNT = new Property("WORD_COUNT", 94, "num_words");
        public static final Property AX_CONTEXT_LENGTH = new Property("AX_CONTEXT_LENGTH", 95, "ax_context_length");
        public static final Property CONTENT_TEXT_LENGTH = new Property("CONTENT_TEXT_LENGTH", 96, "content_text_length");
        public static final Property AX_CONTEXT_TIME = new Property("AX_CONTEXT_TIME", 97, "ax_context_time");
        public static final Property ACTIVATION_METHOD = new Property("ACTIVATION_METHOD", 98, "activation_method");
        public static final Property COMMIT_TEXT_OUTCOME = new Property("COMMIT_TEXT_OUTCOME", 99, "commit_text_outcome");
        public static final Property COMMIT_TEXT_OUTCOME_BY_ATTEMPT = new Property("COMMIT_TEXT_OUTCOME_BY_ATTEMPT", 100, "commit_text_outcome_by_attempt");
        public static final Property COMMIT_TEXT_OUTCOME_AX = new Property("COMMIT_TEXT_OUTCOME_AX", LanguageOuterClass.Language.LANGUAGE_JAVANESE_VALUE, "commit_text_outcome_ax");
        public static final Property SUCCESS_KIND = new Property("SUCCESS_KIND", LanguageOuterClass.Language.LANGUAGE_SUNDANESE_VALUE, "success_kind");
        public static final Property SUCCESS_DEGRADED = new Property("SUCCESS_DEGRADED", LanguageOuterClass.Language.LANGUAGE_CANTONESE_VALUE, "success_degraded");
        public static final Property EDITOR_INFO_INPUT_TYPE = new Property("EDITOR_INFO_INPUT_TYPE", LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE, "editor_info_input_type");
        public static final Property GET_SURROUNDING_TEXT_CALL_DURATIONS_MS = new Property("GET_SURROUNDING_TEXT_CALL_DURATIONS_MS", LanguageOuterClass.Language.LANGUAGE_ENGLISH_CA_VALUE, "get_surrounding_text_call_durations_ms");
        public static final Property SURROUNDING_TEXT_PROBE_SOURCE = new Property("SURROUNDING_TEXT_PROBE_SOURCE", LanguageOuterClass.Language.LANGUAGE_UNDETERMINED_VALUE, "surrounding_text_probe_source");
        public static final Property KEYBOARD_IS_VISIBLE = new Property("KEYBOARD_IS_VISIBLE", 107, "keyboard_is_visible");
        public static final Property FOCUSED_CLASS_NAME = new Property("FOCUSED_CLASS_NAME", 108, "focused_class_name");
        public static final Property INSERTION_ARM = new Property("INSERTION_ARM", 109, "insertion_arm");
        public static final Property EXPERIMENT_VARIANT = new Property("EXPERIMENT_VARIANT", 110, "experiment_variant");
        public static final Property FLAGS_LOADED_AT_INSERTION = new Property("FLAGS_LOADED_AT_INSERTION", 111, "flags_loaded_at_insertion");
        public static final Property INSERTION_ARM_CACHE_COLD = new Property("INSERTION_ARM_CACHE_COLD", 112, "insertion_arm_cache_cold");
        public static final Property INSERTION_VERIFY_SOURCE = new Property("INSERTION_VERIFY_SOURCE", 113, "verify_source");
        public static final Property INSERTION_STEPS = new Property("INSERTION_STEPS", 114, "insertion_steps");
        public static final Property INSERTION_SESSION_STATE = new Property("INSERTION_SESSION_STATE", 115, "insertion_session_state");
        public static final Property INSERTION_REPLY_CONTEXT = new Property("INSERTION_REPLY_CONTEXT", 116, "insertion_reply_context");
        public static final Property INSERTION_MUTEX_WAIT_MS = new Property("INSERTION_MUTEX_WAIT_MS", 117, "insertion_mutex_wait_ms");
        public static final Property INSERTION_GATE_WAIT_MS = new Property("INSERTION_GATE_WAIT_MS", 118, "insertion_gate_wait_ms");
        public static final Property INSERTION_SIGNAL_WAIT_MS = new Property("INSERTION_SIGNAL_WAIT_MS", 119, "insertion_signal_wait_ms");
        public static final Property INSERTION_SURROUNDING_READ_MS = new Property("INSERTION_SURROUNDING_READ_MS", 120, "insertion_surrounding_read_ms");
        public static final Property INSERTION_TOTAL_MS = new Property("INSERTION_TOTAL_MS", 121, "insertion_total_ms");
        public static final Property INSERTION_KEEPALIVE_PROBE_AGE_MS = new Property("INSERTION_KEEPALIVE_PROBE_AGE_MS", 122, "insertion_keepalive_probe_age_ms");
        public static final Property INSERTION_KEEPALIVE_TICKS_OK = new Property("INSERTION_KEEPALIVE_TICKS_OK", 123, "insertion_keepalive_ticks_ok");
        public static final Property INSERTION_KEEPALIVE_TICKS = new Property("INSERTION_KEEPALIVE_TICKS", 124, "insertion_keepalive_ticks");
        public static final Property INSERTION_KEEPALIVE_ARMED = new Property("INSERTION_KEEPALIVE_ARMED", 125, "insertion_keepalive_armed");
        public static final Property INSERTION_KEEPALIVE_NUDGES = new Property("INSERTION_KEEPALIVE_NUDGES", 126, "insertion_keepalive_nudges");
        public static final Property INSERTION_KEEPALIVE_NUDGE_RECOVERED = new Property("INSERTION_KEEPALIVE_NUDGE_RECOVERED", 127, "insertion_keepalive_nudge_recovered");
        public static final Property NODE_WRITE_DECISION = new Property("NODE_WRITE_DECISION", 128, "node_write_decision");
        public static final Property NODE_PHANTOM_EVIDENCE = new Property("NODE_PHANTOM_EVIDENCE", 129, "node_phantom_evidence");
        public static final Property NODE_CARET_CLASS = new Property("NODE_CARET_CLASS", 130, "node_caret_class");
        public static final Property NODE_SPLICED_PREFIX_LEN = new Property("NODE_SPLICED_PREFIX_LEN", 131, "node_spliced_prefix_len");
        public static final Property NODE_BYTES_STABLE = new Property("NODE_BYTES_STABLE", 132, "node_bytes_stable");
        public static final Property NODE_CARET_END_AT_RISK = new Property("NODE_CARET_END_AT_RISK", 133, "node_caret_end_at_risk");
        public static final Property TRANSCRIPT_HINT_OVERLAP = new Property("TRANSCRIPT_HINT_OVERLAP", 134, "transcript_hint_overlap");
        public static final Property NODE_FIX_MODE = new Property("NODE_FIX_MODE", 135, "node_fix_mode");
        public static final Property NODE_VERIFY_RESCUE = new Property("NODE_VERIFY_RESCUE", 136, "node_verify_rescue");
        public static final Property NODE_REACQUIRE_OUTCOME = new Property("NODE_REACQUIRE_OUTCOME", 137, "node_reacquire_outcome");
        public static final Property NODE_REFUSAL_EVIDENCE = new Property("NODE_REFUSAL_EVIDENCE", 138, "node_refusal_evidence");
        public static final Property NODE_PLACEHOLDER_SOURCE = new Property("NODE_PLACEHOLDER_SOURCE", 139, "node_placeholder_source");
        public static final Property PRECOMMIT_PROBE = new Property("PRECOMMIT_PROBE", 140, "precommit_probe");
        public static final Property VERIFY_MISS_SOURCE = new Property("VERIFY_MISS_SOURCE", ModuleDescriptor.MODULE_VERSION, "verify_miss_source");
        public static final Property DEVICE_MANUFACTURER = new Property("DEVICE_MANUFACTURER", 142, "device_manufacturer");
        public static final Property APP = new Property("APP", 143, "app");
        public static final Property URL = new Property("URL", 144, "url");
        public static final Property PASTE_TEXT_AT = new Property("PASTE_TEXT_AT", 145, "paste_text_at");
        public static final Property DEATH_REASON = new Property("DEATH_REASON", 146, "death_reason");
        public static final Property DEATH_REASON_NAME = new Property("DEATH_REASON_NAME", 147, "death_reason_name");
        public static final Property DEATH_IMPORTANCE = new Property("DEATH_IMPORTANCE", 148, "death_importance");
        public static final Property DEATH_DESCRIPTION = new Property("DEATH_DESCRIPTION", 149, "death_description");
        public static final Property DEATH_TIMESTAMP = new Property("DEATH_TIMESTAMP", SnoozeConstants.EXIT_DURATION_MS, "death_timestamp");
        public static final Property TIME_SINCE_DEATH_MS = new Property("TIME_SINCE_DEATH_MS", 151, "time_since_death_ms");
        public static final Property BATTERY_OPT_IGNORED = new Property("BATTERY_OPT_IGNORED", 152, "battery_opt_ignored");
        public static final Property CLEAN_SHUTDOWN = new Property("CLEAN_SHUTDOWN", 153, "clean_shutdown");
        public static final Property EVENT_TYPE = new Property("EVENT_TYPE", 154, "event_type");
        public static final Property UPTIME_MS = new Property("UPTIME_MS", 155, "uptime_ms");
        public static final Property OLD_KEYBOARD_STATE = new Property("OLD_KEYBOARD_STATE", 156, "old_keyboard_state");
        public static final Property NEW_KEYBOARD_STATE = new Property("NEW_KEYBOARD_STATE", 157, "new_keyboard_state");
        public static final Property APP_PACKAGE = new Property("APP_PACKAGE", 158, "app_package");
        public static final Property TRANSCRIPTION_ID = new Property("TRANSCRIPTION_ID", 159, "transcription_id");
        public static final Property TERMINATED_BY = new Property("TERMINATED_BY", 160, "terminated_by");
        public static final Property TERMINATION_REASON = new Property("TERMINATION_REASON", 161, "termination_reason");
        public static final Property TERMINATION_SOURCE = new Property("TERMINATION_SOURCE", 162, "termination_source");
        public static final Property PERMISSION_CHANGE_REASON = new Property("PERMISSION_CHANGE_REASON", 163, "permission_change_reason");
        public static final Property PERMISSION_CHANGED_BY = new Property("PERMISSION_CHANGED_BY", 164, "permission_changed_by");
        public static final Property SERVICE_ENABLED = new Property("SERVICE_ENABLED", 165, "service_enabled");
        public static final Property SERVICE_RUNTIME_MS = new Property("SERVICE_RUNTIME_MS", 166, "service_runtime_ms");
        public static final Property EXIT_RECORD_INDEX = new Property("EXIT_RECORD_INDEX", 167, "exit_record_index");
        public static final Property WAS_SERVING = new Property("WAS_SERVING", 168, "was_serving");
        public static final Property DEATH_PSS_KB = new Property("DEATH_PSS_KB", 169, "death_pss_kb");
        public static final Property DEATH_RSS_KB = new Property("DEATH_RSS_KB", 170, "death_rss_kb");
        public static final Property BRIDGE_PARKING_ENABLED = new Property("BRIDGE_PARKING_ENABLED", 171, "bridge_parking_enabled");
        public static final Property EXAMPLE_MATCHED = new Property("EXAMPLE_MATCHED", 172, "example_matched");
        public static final Property TIY_EXPOSURE_EXCLUSION_REASON = new Property("TIY_EXPOSURE_EXCLUSION_REASON", 173, "reason");
        public static final Property AUTH_PROVIDER = new Property("AUTH_PROVIDER", 174, "auth_provider");
        public static final Property AUTH_STAGE = new Property("AUTH_STAGE", 175, "auth_stage");
        public static final Property AUTH_ELAPSED_MS = new Property("AUTH_ELAPSED_MS", 176, "auth_elapsed_ms");
        public static final Property AUTH_LAUNCH_MODE = new Property("AUTH_LAUNCH_MODE", 177, "auth_launch_mode");
        public static final Property AUTH_HANDLER_PACKAGE = new Property("AUTH_HANDLER_PACKAGE", 178, "auth_handler_package");
        public static final Property AUTH_BROWSER_SELECTION = new Property("AUTH_BROWSER_SELECTION", 179, "auth_browser_selection");
        public static final Property AUTH_DEFAULT_BROWSER = new Property("AUTH_DEFAULT_BROWSER", SensibleDefaults.X_OFFSET, "auth_default_browser");
        public static final Property AUTH_CHROME_ARM = new Property("AUTH_CHROME_ARM", 181, "auth_chrome_arm");
        public static final Property AUTH_TAB_ARM = new Property("AUTH_TAB_ARM", 182, "auth_tab_arm");
        public static final Property AUTH_CHROME_ELIGIBLE = new Property("AUTH_CHROME_ELIGIBLE", 183, "auth_chrome_eligible");
        public static final Property AUTH_TAB_ELIGIBLE = new Property("AUTH_TAB_ELIGIBLE", 184, "auth_tab_eligible");
        public static final Property AUTH_RESUMED_FROM_PROCESS_DEATH = new Property("AUTH_RESUMED_FROM_PROCESS_DEATH", 185, "auth_resumed_from_process_death");
        public static final Property AUTH_HTTP_CODE = new Property("AUTH_HTTP_CODE", 186, "auth_http_code");
        public static final Property LIFETIME_SECONDS = new Property("LIFETIME_SECONDS", 187, "lifetime_seconds");
        public static final Property REMAINING_SECONDS = new Property("REMAINING_SECONDS", 188, "remaining_seconds");
        public static final Property MIGRATION_TRIGGER = new Property("MIGRATION_TRIGGER", 189, "trigger");
        public static final Property SAMPLE_RATE_BPS = new Property("SAMPLE_RATE_BPS", 190, "sample_rate_bps");
        public static final Property RENEWAL_VARIANT = new Property("RENEWAL_VARIANT", 191, "renewal_variant");
        public static final Property STYLE = new Property("STYLE", 192, DashboardContractKt.TAB_STYLE);
        public static final Property STAGE = new Property("STAGE", 193, "stage");
        public static final Property IS_ONBOARDING = new Property("IS_ONBOARDING", 194, "is_onboarding");
        public static final Property PERSONAL_STYLE = new Property("PERSONAL_STYLE", 195, "personal_style");
        public static final Property WORK_STYLE = new Property("WORK_STYLE", 196, "work_style");
        public static final Property EMAIL_STYLE = new Property("EMAIL_STYLE", 197, "email_style");
        public static final Property OTHER_STYLE = new Property("OTHER_STYLE", 198, "other_style");
        public static final Property GHOST_PROBE = new Property(AccessibilityGhostTelemetry.REASON_GHOST_PROBE, 199, "probe");
        public static final Property GHOST_ATTACH_RESULT = new Property("GHOST_ATTACH_RESULT", 200, "attach_result");
        public static final Property GHOST_SPAWN_COUNT_HOUR = new Property("GHOST_SPAWN_COUNT_HOUR", RCHTTPStatusCodes.CREATED, "spawn_count_hour");
        public static final Property GHOST_SPAWN_COUNT_EPISODE = new Property("GHOST_SPAWN_COUNT_EPISODE", 202, "spawn_count_episode");
        public static final Property GHOST_RECOVERY_PATH = new Property("GHOST_RECOVERY_PATH", 203, "recovery_path");
        public static final Property GHOST_CONFIRMED = new Property(AccessibilityGhostTelemetry.REASON_GHOST_CONFIRMED, 204, "ghost_confirmed");
        public static final Property GHOST_KIND = new Property("GHOST_KIND", 205, "ghost_kind");
        public static final Property GHOST_RETRY_SOURCE = new Property("GHOST_RETRY_SOURCE", 206, "retry_source");
        public static final Property GHOST_ORIGIN_LOSS_ID = new Property("GHOST_ORIGIN_LOSS_ID", 207, "ghost_origin_loss_id");
        public static final Property NOTIFICATION_CHANNEL_IMPORTANCE = new Property("NOTIFICATION_CHANNEL_IMPORTANCE", 208, "channel_importance");
        public static final Property NOTIFICATION_DND_FILTER = new Property("NOTIFICATION_DND_FILTER", 209, "dnd_filter");
        public static final Property RECOVERY_SURFACE = new Property("RECOVERY_SURFACE", 210, "surface");
        public static final Property DETECTED_VIA = new Property("DETECTED_VIA", 211, "detected_via");
        public static final Property IN_APP_MESSAGE_ID = new Property("IN_APP_MESSAGE_ID", 212, "message_id");
        public static final Property IN_APP_DELIVERY_ID = new Property("IN_APP_DELIVERY_ID", 213, "delivery_id");
        public static final Property IN_APP_ACTION_NAME = new Property("IN_APP_ACTION_NAME", 214, "action_name");
        public static final Property IN_APP_ACTION_VALUE = new Property("IN_APP_ACTION_VALUE", 215, "action_value");
        public static final Property PAYMENT_APP_RECENT = new Property("PAYMENT_APP_RECENT", 216, "payment_app_recent");
        public static final Property PAYMENT_APP_RECENCY = new Property("PAYMENT_APP_RECENCY", 217, "payment_app_recency");
        public static final Property PACKAGE_SOURCE = new Property("PACKAGE_SOURCE", 218, "package_source");
        public static final Property INSTALLER = new Property("INSTALLER", 219, "installer");

        private static final /* synthetic */ Property[] $values() {
            return new Property[]{ADOPTED, APP_BUNDLE_ID, APP_NAME, APP_TYPE, APP_URL, APP_VERSION, APPS, ARCHITECTURE, ASR_TEXT, ATTRIBUTION, SECONDARY_ATTRIBUTION, ROLE, INDUSTRY, WORK_ENVIRONMENT, AUDIO_DURATION, AUDIO_ENCODING, BASETEN_COMPONENT_TIMES, BASETEN_ENDPOINT, BASETEN_NETWORK_METRICS, CARD, CATEGORY, CHARACTER_COUNT, CONTENT_REPLACE, CTA, DETECTED_LANGUAGE, DURATION, EMAIL, ERROR, EXTENSION_NAME, FAILURE_REASON, AUTH_SURFACE, WORKOS_HOST, WORKOS_SESSION_ID, BEARER_AGE_HOURS, HOURS_PAST_EXPIRY, INSTALL_AGE_DAYS, PRIMARY_SESSION, PRIMARY_VARIANT, MIGRATE_PRIMARY, WORKOS_CAPABLE, FLAGS_READY, FLAG_WAIT_MS, ATTEMPT_ID, OTP_RESUMED, SEND_INDEX, SESSION_PROVIDER, AUTH_METHOD, FALLBACK_ERROR_MESSAGE, FALLBACK_LEVEL, FALLBACK_REASON, FEATURE_FLAGS, FULL_ACCESS_GRANTED, GRANTED, IS_FIRST_LOGIN, IS_PRO, IS_REPLACEMENT, LANGUAGE, LANGUAGE_SUGGESTIONS_ARM, MICROPHONE, MODAL, NOTIFICATION_NAME, NOTIFICATION_STATE, NOTIFICATIONS, OFFERING_ID, ONBOARDING_VERSION, ORIGINAL_TIMESTAMP, OS_COUNTRY_CODE, OUTCOME, PAGE, PASTE_TEXT, PASTE_TEXT_STATUS, PLAN, PLAN_TYPE, PLATFORM, PROCESSING_DURATION, PRODUCT_ID, SELECTED_LANGUAGES, SELECTION, SERVER_STATUS, SHOW_ME_HOW, SOURCE, START_TIME, STATE, SUCCESS, SUGGESTED_LANGUAGES, SUGGESTION_ADDED_COUNT, TRANSCRIPT_ID, TRANSCRIPT_ENTITY_ID, VALUE, VARIANT, WORDS_REMAINING, TIMEZONE_OFFSET, USED_BACKUP_MODEL, USER_ID, WORD_COUNT, AX_CONTEXT_LENGTH, CONTENT_TEXT_LENGTH, AX_CONTEXT_TIME, ACTIVATION_METHOD, COMMIT_TEXT_OUTCOME, COMMIT_TEXT_OUTCOME_BY_ATTEMPT, COMMIT_TEXT_OUTCOME_AX, SUCCESS_KIND, SUCCESS_DEGRADED, EDITOR_INFO_INPUT_TYPE, GET_SURROUNDING_TEXT_CALL_DURATIONS_MS, SURROUNDING_TEXT_PROBE_SOURCE, KEYBOARD_IS_VISIBLE, FOCUSED_CLASS_NAME, INSERTION_ARM, EXPERIMENT_VARIANT, FLAGS_LOADED_AT_INSERTION, INSERTION_ARM_CACHE_COLD, INSERTION_VERIFY_SOURCE, INSERTION_STEPS, INSERTION_SESSION_STATE, INSERTION_REPLY_CONTEXT, INSERTION_MUTEX_WAIT_MS, INSERTION_GATE_WAIT_MS, INSERTION_SIGNAL_WAIT_MS, INSERTION_SURROUNDING_READ_MS, INSERTION_TOTAL_MS, INSERTION_KEEPALIVE_PROBE_AGE_MS, INSERTION_KEEPALIVE_TICKS_OK, INSERTION_KEEPALIVE_TICKS, INSERTION_KEEPALIVE_ARMED, INSERTION_KEEPALIVE_NUDGES, INSERTION_KEEPALIVE_NUDGE_RECOVERED, NODE_WRITE_DECISION, NODE_PHANTOM_EVIDENCE, NODE_CARET_CLASS, NODE_SPLICED_PREFIX_LEN, NODE_BYTES_STABLE, NODE_CARET_END_AT_RISK, TRANSCRIPT_HINT_OVERLAP, NODE_FIX_MODE, NODE_VERIFY_RESCUE, NODE_REACQUIRE_OUTCOME, NODE_REFUSAL_EVIDENCE, NODE_PLACEHOLDER_SOURCE, PRECOMMIT_PROBE, VERIFY_MISS_SOURCE, DEVICE_MANUFACTURER, APP, URL, PASTE_TEXT_AT, DEATH_REASON, DEATH_REASON_NAME, DEATH_IMPORTANCE, DEATH_DESCRIPTION, DEATH_TIMESTAMP, TIME_SINCE_DEATH_MS, BATTERY_OPT_IGNORED, CLEAN_SHUTDOWN, EVENT_TYPE, UPTIME_MS, OLD_KEYBOARD_STATE, NEW_KEYBOARD_STATE, APP_PACKAGE, TRANSCRIPTION_ID, TERMINATED_BY, TERMINATION_REASON, TERMINATION_SOURCE, PERMISSION_CHANGE_REASON, PERMISSION_CHANGED_BY, SERVICE_ENABLED, SERVICE_RUNTIME_MS, EXIT_RECORD_INDEX, WAS_SERVING, DEATH_PSS_KB, DEATH_RSS_KB, BRIDGE_PARKING_ENABLED, EXAMPLE_MATCHED, TIY_EXPOSURE_EXCLUSION_REASON, AUTH_PROVIDER, AUTH_STAGE, AUTH_ELAPSED_MS, AUTH_LAUNCH_MODE, AUTH_HANDLER_PACKAGE, AUTH_BROWSER_SELECTION, AUTH_DEFAULT_BROWSER, AUTH_CHROME_ARM, AUTH_TAB_ARM, AUTH_CHROME_ELIGIBLE, AUTH_TAB_ELIGIBLE, AUTH_RESUMED_FROM_PROCESS_DEATH, AUTH_HTTP_CODE, LIFETIME_SECONDS, REMAINING_SECONDS, MIGRATION_TRIGGER, SAMPLE_RATE_BPS, RENEWAL_VARIANT, STYLE, STAGE, IS_ONBOARDING, PERSONAL_STYLE, WORK_STYLE, EMAIL_STYLE, OTHER_STYLE, GHOST_PROBE, GHOST_ATTACH_RESULT, GHOST_SPAWN_COUNT_HOUR, GHOST_SPAWN_COUNT_EPISODE, GHOST_RECOVERY_PATH, GHOST_CONFIRMED, GHOST_KIND, GHOST_RETRY_SOURCE, GHOST_ORIGIN_LOSS_ID, NOTIFICATION_CHANNEL_IMPORTANCE, NOTIFICATION_DND_FILTER, RECOVERY_SURFACE, DETECTED_VIA, IN_APP_MESSAGE_ID, IN_APP_DELIVERY_ID, IN_APP_ACTION_NAME, IN_APP_ACTION_VALUE, PAYMENT_APP_RECENT, PAYMENT_APP_RECENCY, PACKAGE_SOURCE, INSTALLER};
        }

        static {
            Property[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private Property(String str, int i, String str2) {
            this.key = str2;
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static Property valueOf(String str) {
            return (Property) Enum.valueOf(Property.class, str);
        }

        public static Property[] values() {
            return (Property[]) $VALUES.clone();
        }

        public final String getKey() {
            return this.key;
        }
    }

    public /* synthetic */ AnalyticsEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : map, null);
    }

    public String getName() {
        return this.name;
    }

    public Map<String, Object> getProperties() {
        return this.properties;
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000e2\u00020\u0001:\u0004\u000b\f\r\u000eB%\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "Source", "LanguageSelected", "LanguageDeselected", "Companion", "Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$LanguageDeselected;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$LanguageSelected;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class LanguageAnalyticsEvent extends AnalyticsEvent {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Map<String, Object> properties;

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$LanguageDeselected;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class LanguageDeselected extends LanguageAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LanguageDeselected(Map<String, ? extends Object> map) {
                super("language_deselected", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LanguageDeselected copy$default(LanguageDeselected languageDeselected, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = languageDeselected.properties;
                }
                return languageDeselected.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final LanguageDeselected copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new LanguageDeselected(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LanguageDeselected) && Intrinsics.m14858c(this.properties, ((LanguageDeselected) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.LanguageAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("LanguageDeselected(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$LanguageSelected;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class LanguageSelected extends LanguageAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LanguageSelected(Map<String, ? extends Object> map) {
                super("language_selected", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LanguageSelected copy$default(LanguageSelected languageSelected, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = languageSelected.properties;
                }
                return languageSelected.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final LanguageSelected copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new LanguageSelected(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LanguageSelected) && Intrinsics.m14858c(this.properties, ((LanguageSelected) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.LanguageAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("LanguageSelected(properties=", this.properties, ")");
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$Source;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "SETTINGS", "ONBOARDING", "ONBOARDING_SUGGESTION", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final class Source {
            private static final /* synthetic */ qm1 $ENTRIES;
            private static final /* synthetic */ Source[] $VALUES;
            private final String key;
            public static final Source SETTINGS = new Source("SETTINGS", 0, MonetizationViewModel.ENTRY_SETTINGS);
            public static final Source ONBOARDING = new Source("ONBOARDING", 1, MicPermissionSurface.ONBOARDING);
            public static final Source ONBOARDING_SUGGESTION = new Source("ONBOARDING_SUGGESTION", 2, "onboarding_suggestion");

            private static final /* synthetic */ Source[] $values() {
                return new Source[]{SETTINGS, ONBOARDING, ONBOARDING_SUGGESTION};
            }

            static {
                Source[] $values = $values();
                $VALUES = $values;
                $ENTRIES = AbstractC3261a.m14855a($values);
            }

            private Source(String str, int i, String str2) {
                this.key = str2;
            }

            public static qm1 getEntries() {
                return $ENTRIES;
            }

            public static Source valueOf(String str) {
                return (Source) Enum.valueOf(Source.class, str);
            }

            public static Source[] values() {
                return (Source[]) $VALUES.clone();
            }

            public final String getKey() {
                return this.key;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private LanguageAnalyticsEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007J \u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007J.\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0002¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$Companion;", "", "<init>", "()V", "selected", "Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$LanguageSelected;", "languageCode", "", "source", "Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$Source;", "osCountryCode", "deselected", "Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$LanguageDeselected;", DiagnosticsEntry.PROPERTIES_KEY, "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final Map<String, Object> properties(String languageCode, Source source, String osCountryCode) {
                MapBuilder mapBuilder = new MapBuilder();
                mapBuilder.put(Property.LANGUAGE.getKey(), languageCode);
                mapBuilder.put(Property.SOURCE.getKey(), source.getKey());
                if (osCountryCode != null) {
                    mapBuilder.put(Property.OS_COUNTRY_CODE.getKey(), osCountryCode);
                }
                return mapBuilder.m14824b();
            }

            public final LanguageDeselected deselected(String languageCode, Source source, String osCountryCode) {
                languageCode.getClass();
                source.getClass();
                return new LanguageDeselected(properties(languageCode, source, osCountryCode));
            }

            public final LanguageSelected selected(String languageCode, Source source, String osCountryCode) {
                languageCode.getClass();
                source.getClass();
                return new LanguageSelected(properties(languageCode, source, osCountryCode));
            }

            private Companion() {
            }
        }

        public /* synthetic */ LanguageAnalyticsEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u000b\fB)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AppEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "FirstAppLaunch", "AllowAccessibilityAppEvent", "Lcom/wispr/shared/analytics/AnalyticsEvent$AppEvent$AllowAccessibilityAppEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AppEvent$FirstAppLaunch;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class AppEvent extends AnalyticsEvent {
        private final Map<String, Object> properties;

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AppEvent$FirstAppLaunch;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AppEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class FirstAppLaunch extends AppEvent {
            public static final FirstAppLaunch INSTANCE = new FirstAppLaunch();

            /* JADX WARN: Multi-variable type inference failed */
            private FirstAppLaunch() {
                super("first_app_launch", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof FirstAppLaunch);
            }

            public int hashCode() {
                return -304003144;
            }

            public String toString() {
                return "FirstAppLaunch";
            }
        }

        public /* synthetic */ AppEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map, null);
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private AppEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AppEvent$AllowAccessibilityAppEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AppEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AllowAccessibilityAppEvent extends AppEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ AllowAccessibilityAppEvent(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllowAccessibilityAppEvent copy$default(AllowAccessibilityAppEvent allowAccessibilityAppEvent, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = allowAccessibilityAppEvent.properties;
                }
                return allowAccessibilityAppEvent.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AllowAccessibilityAppEvent copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AllowAccessibilityAppEvent(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AllowAccessibilityAppEvent) && Intrinsics.m14858c(this.properties, ((AllowAccessibilityAppEvent) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AppEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AllowAccessibilityAppEvent(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public AllowAccessibilityAppEvent() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllowAccessibilityAppEvent(Map<String, ? extends Object> map) {
                super("app_allow_accessibility_intro", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        public /* synthetic */ AppEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }
    }

    @Metadata(m14735d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000e\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u000e\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&¨\u0006'"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "SignInStarted", "RedirectReceived", "BrowserLaunched", "DeepLinkReceived", "SignInFailed", "SignInAbandoned", "SignInInterrupted", "WorkOsMigrationResult", "WorkOsSessionEnded", "WorkOsPrimaryResult", "AuthAttempt", "OtpVerifyFailed", "OtpResend", "SessionLost", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$AuthAttempt;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$BrowserLaunched;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$DeepLinkReceived;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$OtpResend;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$OtpVerifyFailed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$RedirectReceived;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$SessionLost;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$SignInAbandoned;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$SignInFailed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$SignInInterrupted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$SignInStarted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$WorkOsMigrationResult;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$WorkOsPrimaryResult;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$WorkOsSessionEnded;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class AuthAnalyticsEvent extends AnalyticsEvent {
        private final Map<String, Object> properties;

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$AuthAttempt;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AuthAttempt extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuthAttempt(Map<String, ? extends Object> map) {
                super("auth_attempt", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AuthAttempt copy$default(AuthAttempt authAttempt, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = authAttempt.properties;
                }
                return authAttempt.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AuthAttempt copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AuthAttempt(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AuthAttempt) && Intrinsics.m14858c(this.properties, ((AuthAttempt) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AuthAttempt(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$BrowserLaunched;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BrowserLaunched extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BrowserLaunched(Map<String, ? extends Object> map) {
                super("auth_browser_launched", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BrowserLaunched copy$default(BrowserLaunched browserLaunched, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = browserLaunched.properties;
                }
                return browserLaunched.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final BrowserLaunched copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new BrowserLaunched(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BrowserLaunched) && Intrinsics.m14858c(this.properties, ((BrowserLaunched) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("BrowserLaunched(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$DeepLinkReceived;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class DeepLinkReceived extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeepLinkReceived(Map<String, ? extends Object> map) {
                super("auth_deeplink_received", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DeepLinkReceived copy$default(DeepLinkReceived deepLinkReceived, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = deepLinkReceived.properties;
                }
                return deepLinkReceived.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final DeepLinkReceived copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new DeepLinkReceived(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DeepLinkReceived) && Intrinsics.m14858c(this.properties, ((DeepLinkReceived) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("DeepLinkReceived(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$OtpResend;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OtpResend extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OtpResend(Map<String, ? extends Object> map) {
                super("auth_otp_resend", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OtpResend copy$default(OtpResend otpResend, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = otpResend.properties;
                }
                return otpResend.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OtpResend copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OtpResend(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OtpResend) && Intrinsics.m14858c(this.properties, ((OtpResend) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OtpResend(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$OtpVerifyFailed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OtpVerifyFailed extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OtpVerifyFailed(Map<String, ? extends Object> map) {
                super("auth_otp_verify_failed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OtpVerifyFailed copy$default(OtpVerifyFailed otpVerifyFailed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = otpVerifyFailed.properties;
                }
                return otpVerifyFailed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OtpVerifyFailed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OtpVerifyFailed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OtpVerifyFailed) && Intrinsics.m14858c(this.properties, ((OtpVerifyFailed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OtpVerifyFailed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$RedirectReceived;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class RedirectReceived extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RedirectReceived(Map<String, ? extends Object> map) {
                super("auth_redirect_received", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ RedirectReceived copy$default(RedirectReceived redirectReceived, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = redirectReceived.properties;
                }
                return redirectReceived.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final RedirectReceived copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new RedirectReceived(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RedirectReceived) && Intrinsics.m14858c(this.properties, ((RedirectReceived) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("RedirectReceived(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$SessionLost;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class SessionLost extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SessionLost(Map<String, ? extends Object> map) {
                super("auth_session_lost", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SessionLost copy$default(SessionLost sessionLost, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = sessionLost.properties;
                }
                return sessionLost.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final SessionLost copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new SessionLost(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SessionLost) && Intrinsics.m14858c(this.properties, ((SessionLost) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("SessionLost(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$SignInAbandoned;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class SignInAbandoned extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SignInAbandoned(Map<String, ? extends Object> map) {
                super("auth_abandoned", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SignInAbandoned copy$default(SignInAbandoned signInAbandoned, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = signInAbandoned.properties;
                }
                return signInAbandoned.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final SignInAbandoned copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new SignInAbandoned(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SignInAbandoned) && Intrinsics.m14858c(this.properties, ((SignInAbandoned) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("SignInAbandoned(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$SignInFailed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class SignInFailed extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SignInFailed(Map<String, ? extends Object> map) {
                super("auth_failed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SignInFailed copy$default(SignInFailed signInFailed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = signInFailed.properties;
                }
                return signInFailed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final SignInFailed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new SignInFailed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SignInFailed) && Intrinsics.m14858c(this.properties, ((SignInFailed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("SignInFailed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$SignInInterrupted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class SignInInterrupted extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SignInInterrupted(Map<String, ? extends Object> map) {
                super("auth_interrupted", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SignInInterrupted copy$default(SignInInterrupted signInInterrupted, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = signInInterrupted.properties;
                }
                return signInInterrupted.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final SignInInterrupted copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new SignInInterrupted(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SignInInterrupted) && Intrinsics.m14858c(this.properties, ((SignInInterrupted) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("SignInInterrupted(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$SignInStarted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class SignInStarted extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SignInStarted(Map<String, ? extends Object> map) {
                super("auth_signin_started", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SignInStarted copy$default(SignInStarted signInStarted, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = signInStarted.properties;
                }
                return signInStarted.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final SignInStarted copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new SignInStarted(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SignInStarted) && Intrinsics.m14858c(this.properties, ((SignInStarted) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("SignInStarted(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$WorkOsMigrationResult;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class WorkOsMigrationResult extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WorkOsMigrationResult(Map<String, ? extends Object> map) {
                super("workos_migration_result", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ WorkOsMigrationResult copy$default(WorkOsMigrationResult workOsMigrationResult, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = workOsMigrationResult.properties;
                }
                return workOsMigrationResult.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final WorkOsMigrationResult copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new WorkOsMigrationResult(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WorkOsMigrationResult) && Intrinsics.m14858c(this.properties, ((WorkOsMigrationResult) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("WorkOsMigrationResult(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$WorkOsPrimaryResult;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class WorkOsPrimaryResult extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WorkOsPrimaryResult(Map<String, ? extends Object> map) {
                super("workos_primary_result", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ WorkOsPrimaryResult copy$default(WorkOsPrimaryResult workOsPrimaryResult, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = workOsPrimaryResult.properties;
                }
                return workOsPrimaryResult.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final WorkOsPrimaryResult copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new WorkOsPrimaryResult(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WorkOsPrimaryResult) && Intrinsics.m14858c(this.properties, ((WorkOsPrimaryResult) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("WorkOsPrimaryResult(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent$WorkOsSessionEnded;", "Lcom/wispr/shared/analytics/AnalyticsEvent$AuthAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class WorkOsSessionEnded extends AuthAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WorkOsSessionEnded(Map<String, ? extends Object> map) {
                super("workos_session_ended", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ WorkOsSessionEnded copy$default(WorkOsSessionEnded workOsSessionEnded, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = workOsSessionEnded.properties;
                }
                return workOsSessionEnded.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final WorkOsSessionEnded copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new WorkOsSessionEnded(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WorkOsSessionEnded) && Intrinsics.m14858c(this.properties, ((WorkOsSessionEnded) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.AuthAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("WorkOsSessionEnded(properties=", this.properties, ")");
            }
        }

        public /* synthetic */ AuthAnalyticsEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map, null);
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private AuthAnalyticsEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        public /* synthetic */ AuthAnalyticsEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u000b\f\r\u000eB)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0004\u000f\u0010\u0011\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "Shown", "Dismissed", "ActionTaken", "Error", "Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent$ActionTaken;", "Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent$Dismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent$Error;", "Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent$Shown;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class CustomerIoInAppEvent extends AnalyticsEvent {
        private final Map<String, Object> properties;

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent$ActionTaken;", "Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class ActionTaken extends CustomerIoInAppEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ActionTaken(Map<String, ? extends Object> map) {
                super("customerio_in_app_action", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ActionTaken copy$default(ActionTaken actionTaken, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = actionTaken.properties;
                }
                return actionTaken.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final ActionTaken copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new ActionTaken(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ActionTaken) && Intrinsics.m14858c(this.properties, ((ActionTaken) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.CustomerIoInAppEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("ActionTaken(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent$Dismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Dismissed extends CustomerIoInAppEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Dismissed(Map<String, ? extends Object> map) {
                super("customerio_in_app_dismissed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Dismissed copy$default(Dismissed dismissed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = dismissed.properties;
                }
                return dismissed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final Dismissed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new Dismissed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Dismissed) && Intrinsics.m14858c(this.properties, ((Dismissed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.CustomerIoInAppEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("Dismissed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent$Error;", "Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Error extends CustomerIoInAppEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(Map<String, ? extends Object> map) {
                super("customerio_in_app_error", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = error.properties;
                }
                return error.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final Error copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new Error(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.m14858c(this.properties, ((Error) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.CustomerIoInAppEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("Error(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent$Shown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$CustomerIoInAppEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Shown extends CustomerIoInAppEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Shown(Map<String, ? extends Object> map) {
                super("customerio_in_app_shown", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Shown copy$default(Shown shown, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = shown.properties;
                }
                return shown.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final Shown copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new Shown(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Shown) && Intrinsics.m14858c(this.properties, ((Shown) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.CustomerIoInAppEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("Shown(properties=", this.properties, ")");
            }
        }

        public /* synthetic */ CustomerIoInAppEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map, null);
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private CustomerIoInAppEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        public /* synthetic */ CustomerIoInAppEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }
    }

    @Metadata(m14735d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u001b\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u001b&'()*+,-./0123456789:;<=>?@¨\u0006A"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "ServiceDeathReport", "ServiceLifecycle", "KeyboardStateChange", "AccessibilityServiceTerminated", "AccessibilityPermissionChanged", "AccessibilityBindLost", "AccessibilityRebindAttempt", "AccessibilityRebindSucceeded", "AccessibilityRepairTapped", "AccessibilityPermissionReGranted", "MainServiceRespawnAttempted", "MainServiceRespawnSkipped", "MainServiceRespawnFailed", "BridgeReconnectBackoffCapped", "AccessibilityServiceDestroyedCallback", "RepairBubbleTapped", "RepairBubbleVisibleDuration", "BridgeIpcLatency", "AccessibilityWatchdogStartedDoubleCallSuppressed", "HealthCheckPingFailed", "AccessibilityPostUpdateOutcome", "AccessibilityHealthTransition", "BootServiceStartOutcome", "RecoveryNotificationPosted", "RecoveryCardShown", "ScreenUnlockStartOutcome", "TaskRemovedDrained", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityBindLost;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityHealthTransition;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityPermissionChanged;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityPermissionReGranted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityPostUpdateOutcome;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityRebindAttempt;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityRebindSucceeded;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityRepairTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityServiceDestroyedCallback;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityServiceTerminated;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityWatchdogStartedDoubleCallSuppressed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$BootServiceStartOutcome;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$BridgeIpcLatency;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$BridgeReconnectBackoffCapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$HealthCheckPingFailed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$KeyboardStateChange;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$MainServiceRespawnAttempted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$MainServiceRespawnFailed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$MainServiceRespawnSkipped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$RecoveryCardShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$RecoveryNotificationPosted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$RepairBubbleTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$RepairBubbleVisibleDuration;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$ScreenUnlockStartOutcome;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$ServiceDeathReport;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$ServiceLifecycle;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$TaskRemovedDrained;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class DiagnosticsEvent extends AnalyticsEvent {
        private final Map<String, Object> properties;

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityBindLost;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityBindLost extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccessibilityBindLost(Map<String, ? extends Object> map) {
                super("accessibility_bind_lost", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AccessibilityBindLost copy$default(AccessibilityBindLost accessibilityBindLost, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = accessibilityBindLost.properties;
                }
                return accessibilityBindLost.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AccessibilityBindLost copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AccessibilityBindLost(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AccessibilityBindLost) && Intrinsics.m14858c(this.properties, ((AccessibilityBindLost) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AccessibilityBindLost(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityHealthTransition;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityHealthTransition extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccessibilityHealthTransition(Map<String, ? extends Object> map) {
                super("accessibility_health_transition", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AccessibilityHealthTransition copy$default(AccessibilityHealthTransition accessibilityHealthTransition, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = accessibilityHealthTransition.properties;
                }
                return accessibilityHealthTransition.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AccessibilityHealthTransition copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AccessibilityHealthTransition(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AccessibilityHealthTransition) && Intrinsics.m14858c(this.properties, ((AccessibilityHealthTransition) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AccessibilityHealthTransition(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityPermissionChanged;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityPermissionChanged extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccessibilityPermissionChanged(Map<String, ? extends Object> map) {
                super("accessibility_permission_changed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AccessibilityPermissionChanged copy$default(AccessibilityPermissionChanged accessibilityPermissionChanged, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = accessibilityPermissionChanged.properties;
                }
                return accessibilityPermissionChanged.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AccessibilityPermissionChanged copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AccessibilityPermissionChanged(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AccessibilityPermissionChanged) && Intrinsics.m14858c(this.properties, ((AccessibilityPermissionChanged) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AccessibilityPermissionChanged(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityPermissionReGranted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityPermissionReGranted extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccessibilityPermissionReGranted(Map<String, ? extends Object> map) {
                super("accessibility_permission_regranted", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AccessibilityPermissionReGranted copy$default(AccessibilityPermissionReGranted accessibilityPermissionReGranted, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = accessibilityPermissionReGranted.properties;
                }
                return accessibilityPermissionReGranted.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AccessibilityPermissionReGranted copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AccessibilityPermissionReGranted(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AccessibilityPermissionReGranted) && Intrinsics.m14858c(this.properties, ((AccessibilityPermissionReGranted) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AccessibilityPermissionReGranted(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityPostUpdateOutcome;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityPostUpdateOutcome extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccessibilityPostUpdateOutcome(Map<String, ? extends Object> map) {
                super("accessibility_post_update_outcome", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AccessibilityPostUpdateOutcome copy$default(AccessibilityPostUpdateOutcome accessibilityPostUpdateOutcome, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = accessibilityPostUpdateOutcome.properties;
                }
                return accessibilityPostUpdateOutcome.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AccessibilityPostUpdateOutcome copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AccessibilityPostUpdateOutcome(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AccessibilityPostUpdateOutcome) && Intrinsics.m14858c(this.properties, ((AccessibilityPostUpdateOutcome) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AccessibilityPostUpdateOutcome(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityRebindAttempt;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityRebindAttempt extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccessibilityRebindAttempt(Map<String, ? extends Object> map) {
                super("accessibility_rebind_attempt", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AccessibilityRebindAttempt copy$default(AccessibilityRebindAttempt accessibilityRebindAttempt, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = accessibilityRebindAttempt.properties;
                }
                return accessibilityRebindAttempt.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AccessibilityRebindAttempt copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AccessibilityRebindAttempt(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AccessibilityRebindAttempt) && Intrinsics.m14858c(this.properties, ((AccessibilityRebindAttempt) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AccessibilityRebindAttempt(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityRebindSucceeded;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityRebindSucceeded extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccessibilityRebindSucceeded(Map<String, ? extends Object> map) {
                super("accessibility_rebind_succeeded", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AccessibilityRebindSucceeded copy$default(AccessibilityRebindSucceeded accessibilityRebindSucceeded, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = accessibilityRebindSucceeded.properties;
                }
                return accessibilityRebindSucceeded.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AccessibilityRebindSucceeded copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AccessibilityRebindSucceeded(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AccessibilityRebindSucceeded) && Intrinsics.m14858c(this.properties, ((AccessibilityRebindSucceeded) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AccessibilityRebindSucceeded(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityRepairTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityRepairTapped extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccessibilityRepairTapped(Map<String, ? extends Object> map) {
                super("accessibility_repair_tapped", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AccessibilityRepairTapped copy$default(AccessibilityRepairTapped accessibilityRepairTapped, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = accessibilityRepairTapped.properties;
                }
                return accessibilityRepairTapped.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AccessibilityRepairTapped copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AccessibilityRepairTapped(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AccessibilityRepairTapped) && Intrinsics.m14858c(this.properties, ((AccessibilityRepairTapped) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AccessibilityRepairTapped(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityServiceDestroyedCallback;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityServiceDestroyedCallback extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccessibilityServiceDestroyedCallback(Map<String, ? extends Object> map) {
                super("accessibility_service_destroyed_callback", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AccessibilityServiceDestroyedCallback copy$default(AccessibilityServiceDestroyedCallback accessibilityServiceDestroyedCallback, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = accessibilityServiceDestroyedCallback.properties;
                }
                return accessibilityServiceDestroyedCallback.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AccessibilityServiceDestroyedCallback copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AccessibilityServiceDestroyedCallback(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AccessibilityServiceDestroyedCallback) && Intrinsics.m14858c(this.properties, ((AccessibilityServiceDestroyedCallback) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AccessibilityServiceDestroyedCallback(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityServiceTerminated;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityServiceTerminated extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccessibilityServiceTerminated(Map<String, ? extends Object> map) {
                super("accessibility_service_terminated", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AccessibilityServiceTerminated copy$default(AccessibilityServiceTerminated accessibilityServiceTerminated, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = accessibilityServiceTerminated.properties;
                }
                return accessibilityServiceTerminated.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AccessibilityServiceTerminated copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AccessibilityServiceTerminated(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AccessibilityServiceTerminated) && Intrinsics.m14858c(this.properties, ((AccessibilityServiceTerminated) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AccessibilityServiceTerminated(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$BootServiceStartOutcome;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BootServiceStartOutcome extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BootServiceStartOutcome(Map<String, ? extends Object> map) {
                super("boot_service_start_outcome", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BootServiceStartOutcome copy$default(BootServiceStartOutcome bootServiceStartOutcome, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = bootServiceStartOutcome.properties;
                }
                return bootServiceStartOutcome.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final BootServiceStartOutcome copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new BootServiceStartOutcome(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BootServiceStartOutcome) && Intrinsics.m14858c(this.properties, ((BootServiceStartOutcome) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("BootServiceStartOutcome(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$BridgeIpcLatency;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BridgeIpcLatency extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BridgeIpcLatency(Map<String, ? extends Object> map) {
                super("bridge_ipc_latency", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BridgeIpcLatency copy$default(BridgeIpcLatency bridgeIpcLatency, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = bridgeIpcLatency.properties;
                }
                return bridgeIpcLatency.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final BridgeIpcLatency copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new BridgeIpcLatency(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BridgeIpcLatency) && Intrinsics.m14858c(this.properties, ((BridgeIpcLatency) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("BridgeIpcLatency(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$BridgeReconnectBackoffCapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BridgeReconnectBackoffCapped extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BridgeReconnectBackoffCapped(Map<String, ? extends Object> map) {
                super("bridge_reconnect_backoff_capped", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BridgeReconnectBackoffCapped copy$default(BridgeReconnectBackoffCapped bridgeReconnectBackoffCapped, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = bridgeReconnectBackoffCapped.properties;
                }
                return bridgeReconnectBackoffCapped.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final BridgeReconnectBackoffCapped copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new BridgeReconnectBackoffCapped(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BridgeReconnectBackoffCapped) && Intrinsics.m14858c(this.properties, ((BridgeReconnectBackoffCapped) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("BridgeReconnectBackoffCapped(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$HealthCheckPingFailed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class HealthCheckPingFailed extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public HealthCheckPingFailed(Map<String, ? extends Object> map) {
                super("health_check_ping_failed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ HealthCheckPingFailed copy$default(HealthCheckPingFailed healthCheckPingFailed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = healthCheckPingFailed.properties;
                }
                return healthCheckPingFailed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final HealthCheckPingFailed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new HealthCheckPingFailed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof HealthCheckPingFailed) && Intrinsics.m14858c(this.properties, ((HealthCheckPingFailed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("HealthCheckPingFailed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$KeyboardStateChange;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class KeyboardStateChange extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public KeyboardStateChange(Map<String, ? extends Object> map) {
                super("keyboard_state_change", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ KeyboardStateChange copy$default(KeyboardStateChange keyboardStateChange, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = keyboardStateChange.properties;
                }
                return keyboardStateChange.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final KeyboardStateChange copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new KeyboardStateChange(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof KeyboardStateChange) && Intrinsics.m14858c(this.properties, ((KeyboardStateChange) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("KeyboardStateChange(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$MainServiceRespawnAttempted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class MainServiceRespawnAttempted extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MainServiceRespawnAttempted(Map<String, ? extends Object> map) {
                super("main_service_respawn_attempted", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MainServiceRespawnAttempted copy$default(MainServiceRespawnAttempted mainServiceRespawnAttempted, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = mainServiceRespawnAttempted.properties;
                }
                return mainServiceRespawnAttempted.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final MainServiceRespawnAttempted copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new MainServiceRespawnAttempted(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof MainServiceRespawnAttempted) && Intrinsics.m14858c(this.properties, ((MainServiceRespawnAttempted) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("MainServiceRespawnAttempted(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$MainServiceRespawnFailed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class MainServiceRespawnFailed extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MainServiceRespawnFailed(Map<String, ? extends Object> map) {
                super("main_service_respawn_failed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MainServiceRespawnFailed copy$default(MainServiceRespawnFailed mainServiceRespawnFailed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = mainServiceRespawnFailed.properties;
                }
                return mainServiceRespawnFailed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final MainServiceRespawnFailed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new MainServiceRespawnFailed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof MainServiceRespawnFailed) && Intrinsics.m14858c(this.properties, ((MainServiceRespawnFailed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("MainServiceRespawnFailed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$MainServiceRespawnSkipped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class MainServiceRespawnSkipped extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MainServiceRespawnSkipped(Map<String, ? extends Object> map) {
                super("main_service_respawn_skipped", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MainServiceRespawnSkipped copy$default(MainServiceRespawnSkipped mainServiceRespawnSkipped, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = mainServiceRespawnSkipped.properties;
                }
                return mainServiceRespawnSkipped.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final MainServiceRespawnSkipped copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new MainServiceRespawnSkipped(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof MainServiceRespawnSkipped) && Intrinsics.m14858c(this.properties, ((MainServiceRespawnSkipped) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("MainServiceRespawnSkipped(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$RecoveryCardShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class RecoveryCardShown extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RecoveryCardShown(Map<String, ? extends Object> map) {
                super("recovery_card_shown", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ RecoveryCardShown copy$default(RecoveryCardShown recoveryCardShown, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = recoveryCardShown.properties;
                }
                return recoveryCardShown.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final RecoveryCardShown copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new RecoveryCardShown(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RecoveryCardShown) && Intrinsics.m14858c(this.properties, ((RecoveryCardShown) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("RecoveryCardShown(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$RecoveryNotificationPosted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class RecoveryNotificationPosted extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RecoveryNotificationPosted(Map<String, ? extends Object> map) {
                super("recovery_notification_posted", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ RecoveryNotificationPosted copy$default(RecoveryNotificationPosted recoveryNotificationPosted, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = recoveryNotificationPosted.properties;
                }
                return recoveryNotificationPosted.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final RecoveryNotificationPosted copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new RecoveryNotificationPosted(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RecoveryNotificationPosted) && Intrinsics.m14858c(this.properties, ((RecoveryNotificationPosted) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("RecoveryNotificationPosted(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$RepairBubbleTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class RepairBubbleTapped extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RepairBubbleTapped(Map<String, ? extends Object> map) {
                super("repair_bubble_tapped", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ RepairBubbleTapped copy$default(RepairBubbleTapped repairBubbleTapped, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = repairBubbleTapped.properties;
                }
                return repairBubbleTapped.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final RepairBubbleTapped copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new RepairBubbleTapped(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RepairBubbleTapped) && Intrinsics.m14858c(this.properties, ((RepairBubbleTapped) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("RepairBubbleTapped(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$RepairBubbleVisibleDuration;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class RepairBubbleVisibleDuration extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RepairBubbleVisibleDuration(Map<String, ? extends Object> map) {
                super("repair_bubble_visible_duration", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ RepairBubbleVisibleDuration copy$default(RepairBubbleVisibleDuration repairBubbleVisibleDuration, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = repairBubbleVisibleDuration.properties;
                }
                return repairBubbleVisibleDuration.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final RepairBubbleVisibleDuration copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new RepairBubbleVisibleDuration(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RepairBubbleVisibleDuration) && Intrinsics.m14858c(this.properties, ((RepairBubbleVisibleDuration) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("RepairBubbleVisibleDuration(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$ScreenUnlockStartOutcome;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class ScreenUnlockStartOutcome extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenUnlockStartOutcome(Map<String, ? extends Object> map) {
                super("screen_unlock_start_outcome", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ScreenUnlockStartOutcome copy$default(ScreenUnlockStartOutcome screenUnlockStartOutcome, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = screenUnlockStartOutcome.properties;
                }
                return screenUnlockStartOutcome.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final ScreenUnlockStartOutcome copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new ScreenUnlockStartOutcome(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ScreenUnlockStartOutcome) && Intrinsics.m14858c(this.properties, ((ScreenUnlockStartOutcome) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("ScreenUnlockStartOutcome(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$ServiceDeathReport;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class ServiceDeathReport extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ServiceDeathReport(Map<String, ? extends Object> map) {
                super("service_death_report", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ServiceDeathReport copy$default(ServiceDeathReport serviceDeathReport, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = serviceDeathReport.properties;
                }
                return serviceDeathReport.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final ServiceDeathReport copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new ServiceDeathReport(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ServiceDeathReport) && Intrinsics.m14858c(this.properties, ((ServiceDeathReport) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("ServiceDeathReport(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$ServiceLifecycle;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class ServiceLifecycle extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ServiceLifecycle(Map<String, ? extends Object> map) {
                super("service_lifecycle", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ServiceLifecycle copy$default(ServiceLifecycle serviceLifecycle, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = serviceLifecycle.properties;
                }
                return serviceLifecycle.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final ServiceLifecycle copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new ServiceLifecycle(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ServiceLifecycle) && Intrinsics.m14858c(this.properties, ((ServiceLifecycle) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("ServiceLifecycle(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$TaskRemovedDrained;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class TaskRemovedDrained extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TaskRemovedDrained(Map<String, ? extends Object> map) {
                super("task_removed_drained", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ TaskRemovedDrained copy$default(TaskRemovedDrained taskRemovedDrained, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = taskRemovedDrained.properties;
                }
                return taskRemovedDrained.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final TaskRemovedDrained copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new TaskRemovedDrained(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TaskRemovedDrained) && Intrinsics.m14858c(this.properties, ((TaskRemovedDrained) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("TaskRemovedDrained(properties=", this.properties, ")");
            }
        }

        public /* synthetic */ DiagnosticsEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map, null);
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private DiagnosticsEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent$AccessibilityWatchdogStartedDoubleCallSuppressed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityWatchdogStartedDoubleCallSuppressed extends DiagnosticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ AccessibilityWatchdogStartedDoubleCallSuppressed(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AccessibilityWatchdogStartedDoubleCallSuppressed copy$default(AccessibilityWatchdogStartedDoubleCallSuppressed accessibilityWatchdogStartedDoubleCallSuppressed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = accessibilityWatchdogStartedDoubleCallSuppressed.properties;
                }
                return accessibilityWatchdogStartedDoubleCallSuppressed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final AccessibilityWatchdogStartedDoubleCallSuppressed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new AccessibilityWatchdogStartedDoubleCallSuppressed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AccessibilityWatchdogStartedDoubleCallSuppressed) && Intrinsics.m14858c(this.properties, ((AccessibilityWatchdogStartedDoubleCallSuppressed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.DiagnosticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("AccessibilityWatchdogStartedDoubleCallSuppressed(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public AccessibilityWatchdogStartedDoubleCallSuppressed() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccessibilityWatchdogStartedDoubleCallSuppressed(Map<String, ? extends Object> map) {
                super("accessibility_watchdog_started_double_call_suppressed", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        public /* synthetic */ DiagnosticsEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }
    }

    @Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u000b\f\r\u000e\u000f\u0010B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0006\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "HowItWorksShown", "HowItWorksDismissed", "BubbleSnoozeShown", "BubbleSnoozeDismissed", "BubbleSizeShown", "BubbleSizeDismissed", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent$BubbleSizeDismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent$BubbleSizeShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent$BubbleSnoozeDismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent$BubbleSnoozeShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent$HowItWorksDismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent$HowItWorksShown;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class EducationAnalyticsEvent extends AnalyticsEvent {
        private final Map<String, Object> properties;

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent$BubbleSizeDismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BubbleSizeDismissed extends EducationAnalyticsEvent {
            public static final BubbleSizeDismissed INSTANCE = new BubbleSizeDismissed();

            /* JADX WARN: Multi-variable type inference failed */
            private BubbleSizeDismissed() {
                super("flow_tips_bubble_size_dismissed", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof BubbleSizeDismissed);
            }

            public int hashCode() {
                return 706578441;
            }

            public String toString() {
                return "BubbleSizeDismissed";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent$BubbleSizeShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BubbleSizeShown extends EducationAnalyticsEvent {
            public static final BubbleSizeShown INSTANCE = new BubbleSizeShown();

            /* JADX WARN: Multi-variable type inference failed */
            private BubbleSizeShown() {
                super("flow_tips_bubble_size_shown", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof BubbleSizeShown);
            }

            public int hashCode() {
                return -477464463;
            }

            public String toString() {
                return "BubbleSizeShown";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent$BubbleSnoozeDismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BubbleSnoozeDismissed extends EducationAnalyticsEvent {
            public static final BubbleSnoozeDismissed INSTANCE = new BubbleSnoozeDismissed();

            /* JADX WARN: Multi-variable type inference failed */
            private BubbleSnoozeDismissed() {
                super("flow_tips_bubble_snooze_dismissed", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof BubbleSnoozeDismissed);
            }

            public int hashCode() {
                return 1421711236;
            }

            public String toString() {
                return "BubbleSnoozeDismissed";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent$BubbleSnoozeShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BubbleSnoozeShown extends EducationAnalyticsEvent {
            public static final BubbleSnoozeShown INSTANCE = new BubbleSnoozeShown();

            /* JADX WARN: Multi-variable type inference failed */
            private BubbleSnoozeShown() {
                super("flow_tips_bubble_snooze_shown", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof BubbleSnoozeShown);
            }

            public int hashCode() {
                return -1468301972;
            }

            public String toString() {
                return "BubbleSnoozeShown";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent$HowItWorksDismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class HowItWorksDismissed extends EducationAnalyticsEvent {
            public static final HowItWorksDismissed INSTANCE = new HowItWorksDismissed();

            /* JADX WARN: Multi-variable type inference failed */
            private HowItWorksDismissed() {
                super("flow_tips_how_it_works_dismissed", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof HowItWorksDismissed);
            }

            public int hashCode() {
                return 1783404879;
            }

            public String toString() {
                return "HowItWorksDismissed";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent$HowItWorksShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class HowItWorksShown extends EducationAnalyticsEvent {
            public static final HowItWorksShown INSTANCE = new HowItWorksShown();

            /* JADX WARN: Multi-variable type inference failed */
            private HowItWorksShown() {
                super("flow_tips_how_it_works_shown", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof HowItWorksShown);
            }

            public int hashCode() {
                return -1412358985;
            }

            public String toString() {
                return "HowItWorksShown";
            }
        }

        public /* synthetic */ EducationAnalyticsEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map, null);
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private EducationAnalyticsEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        public /* synthetic */ EducationAnalyticsEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }
    }

    @Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u000b\f\r\u000e\u000fB)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0005\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "FirstExternalDictation", "PasteText", "PasteTextOutcome", "DictationCommitted", "CopyButtonTapped", "Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent$CopyButtonTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent$DictationCommitted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent$FirstExternalDictation;", "Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent$PasteText;", "Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent$PasteTextOutcome;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class FlowBubbleAnalyticsEvent extends AnalyticsEvent {
        private final Map<String, Object> properties;

        @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent$DictationCommitted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent;", "transcriptionEntityUid", "", "<init>", "(Ljava/lang/String;)V", "getTranscriptionEntityUid", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class DictationCommitted extends FlowBubbleAnalyticsEvent {
            private final String transcriptionEntityUid;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public DictationCommitted(String str) {
                super("dictation_committed", r0.m14824b(), null);
                MapBuilder mapBuilder = new MapBuilder();
                mapBuilder.put("platform", "android");
                if (str != null) {
                    mapBuilder.put(Property.TRANSCRIPT_ENTITY_ID.getKey(), str);
                }
                this.transcriptionEntityUid = str;
            }

            public static /* synthetic */ DictationCommitted copy$default(DictationCommitted dictationCommitted, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = dictationCommitted.transcriptionEntityUid;
                }
                return dictationCommitted.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTranscriptionEntityUid() {
                return this.transcriptionEntityUid;
            }

            public final DictationCommitted copy(String transcriptionEntityUid) {
                return new DictationCommitted(transcriptionEntityUid);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DictationCommitted) && Intrinsics.m14858c(this.transcriptionEntityUid, ((DictationCommitted) other).transcriptionEntityUid);
            }

            public final String getTranscriptionEntityUid() {
                return this.transcriptionEntityUid;
            }

            public int hashCode() {
                String str = this.transcriptionEntityUid;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return db0.m9160j("DictationCommitted(transcriptionEntityUid=", this.transcriptionEntityUid, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0083\u0004J\n\u0010\t\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004¨\u0006\r"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent$FirstExternalDictation;", "Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent;", "Lcom/wispr/shared/analytics/MarketingFunnelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class FirstExternalDictation extends FlowBubbleAnalyticsEvent implements MarketingFunnelEvent {
            public static final FirstExternalDictation INSTANCE = new FirstExternalDictation();

            /* JADX WARN: Multi-variable type inference failed */
            private FirstExternalDictation() {
                super("first_external_dictation", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof FirstExternalDictation);
            }

            public int hashCode() {
                return -382281053;
            }

            public String toString() {
                return "FirstExternalDictation";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent$PasteText;", "Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PasteText extends FlowBubbleAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PasteText(Map<String, ? extends Object> map) {
                super("paste_text", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PasteText copy$default(PasteText pasteText, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = pasteText.properties;
                }
                return pasteText.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final PasteText copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new PasteText(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PasteText) && Intrinsics.m14858c(this.properties, ((PasteText) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.FlowBubbleAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("PasteText(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent$PasteTextOutcome;", "Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PasteTextOutcome extends FlowBubbleAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PasteTextOutcome(Map<String, ? extends Object> map) {
                super(AccessibilityAnalyticsEventType.PASTE_TEXT_OUTCOME, map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PasteTextOutcome copy$default(PasteTextOutcome pasteTextOutcome, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = pasteTextOutcome.properties;
                }
                return pasteTextOutcome.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final PasteTextOutcome copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new PasteTextOutcome(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PasteTextOutcome) && Intrinsics.m14858c(this.properties, ((PasteTextOutcome) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.FlowBubbleAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("PasteTextOutcome(properties=", this.properties, ")");
            }
        }

        public /* synthetic */ FlowBubbleAnalyticsEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map, null);
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private FlowBubbleAnalyticsEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        public /* synthetic */ FlowBubbleAnalyticsEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }

        @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent$CopyButtonTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$FlowBubbleAnalyticsEvent;", "copied", "", "transcriptionId", "", "<init>", "(ZLjava/lang/String;)V", "getCopied", "()Z", "getTranscriptionId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class CopyButtonTapped extends FlowBubbleAnalyticsEvent {
            private final boolean copied;
            private final String transcriptionId;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public CopyButtonTapped(boolean z, String str) {
                super("copy_button_tapped", r0.m14824b(), null);
                MapBuilder mapBuilder = new MapBuilder();
                mapBuilder.put("copied", Boolean.valueOf(z));
                mapBuilder.put("platform", "android");
                if (str != null) {
                    mapBuilder.put("transcription_id", str);
                }
                this.copied = z;
                this.transcriptionId = str;
            }

            public static /* synthetic */ CopyButtonTapped copy$default(CopyButtonTapped copyButtonTapped, boolean z, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = copyButtonTapped.copied;
                }
                if ((i & 2) != 0) {
                    str = copyButtonTapped.transcriptionId;
                }
                return copyButtonTapped.copy(z, str);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getCopied() {
                return this.copied;
            }

            /* renamed from: component2, reason: from getter */
            public final String getTranscriptionId() {
                return this.transcriptionId;
            }

            public final CopyButtonTapped copy(boolean copied, String transcriptionId) {
                return new CopyButtonTapped(copied, transcriptionId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CopyButtonTapped)) {
                    return false;
                }
                CopyButtonTapped copyButtonTapped = (CopyButtonTapped) other;
                return this.copied == copyButtonTapped.copied && Intrinsics.m14858c(this.transcriptionId, copyButtonTapped.transcriptionId);
            }

            public final boolean getCopied() {
                return this.copied;
            }

            public final String getTranscriptionId() {
                return this.transcriptionId;
            }

            public int hashCode() {
                int hashCode = Boolean.hashCode(this.copied) * 31;
                String str = this.transcriptionId;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "CopyButtonTapped(copied=" + this.copied + ", transcriptionId=" + this.transcriptionId + ")";
            }

            public /* synthetic */ CopyButtonTapped(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, (i & 2) != 0 ? null : str);
            }
        }
    }

    @Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u000b\f\r\u000e\u000f\u0010B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0006\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "ConnectModalViewed", "ConnectClicked", "ConnectCompleted", "SuccessModalViewed", "SuccessModalCtaClicked", "DisconnectClicked", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent$ConnectClicked;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent$ConnectCompleted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent$ConnectModalViewed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent$DisconnectClicked;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent$SuccessModalCtaClicked;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent$SuccessModalViewed;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class LinkedInAnalyticsEvent extends AnalyticsEvent {
        private final Map<String, Object> properties;

        public /* synthetic */ LinkedInAnalyticsEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map, null);
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private LinkedInAnalyticsEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent$ConnectClicked;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class ConnectClicked extends LinkedInAnalyticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ ConnectClicked(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ConnectClicked copy$default(ConnectClicked connectClicked, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = connectClicked.properties;
                }
                return connectClicked.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final ConnectClicked copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new ConnectClicked(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ConnectClicked) && Intrinsics.m14858c(this.properties, ((ConnectClicked) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.LinkedInAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("ConnectClicked(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public ConnectClicked() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ConnectClicked(Map<String, ? extends Object> map) {
                super("linkedin_connect_clicked", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent$ConnectCompleted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class ConnectCompleted extends LinkedInAnalyticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ ConnectCompleted(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ConnectCompleted copy$default(ConnectCompleted connectCompleted, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = connectCompleted.properties;
                }
                return connectCompleted.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final ConnectCompleted copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new ConnectCompleted(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ConnectCompleted) && Intrinsics.m14858c(this.properties, ((ConnectCompleted) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.LinkedInAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("ConnectCompleted(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public ConnectCompleted() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ConnectCompleted(Map<String, ? extends Object> map) {
                super("linkedin_connect_completed", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent$ConnectModalViewed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class ConnectModalViewed extends LinkedInAnalyticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ ConnectModalViewed(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ConnectModalViewed copy$default(ConnectModalViewed connectModalViewed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = connectModalViewed.properties;
                }
                return connectModalViewed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final ConnectModalViewed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new ConnectModalViewed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ConnectModalViewed) && Intrinsics.m14858c(this.properties, ((ConnectModalViewed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.LinkedInAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("ConnectModalViewed(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public ConnectModalViewed() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ConnectModalViewed(Map<String, ? extends Object> map) {
                super("linkedin_connect_modal_viewed", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent$DisconnectClicked;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class DisconnectClicked extends LinkedInAnalyticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ DisconnectClicked(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DisconnectClicked copy$default(DisconnectClicked disconnectClicked, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = disconnectClicked.properties;
                }
                return disconnectClicked.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final DisconnectClicked copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new DisconnectClicked(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DisconnectClicked) && Intrinsics.m14858c(this.properties, ((DisconnectClicked) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.LinkedInAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("DisconnectClicked(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public DisconnectClicked() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisconnectClicked(Map<String, ? extends Object> map) {
                super("linkedin_disconnect_clicked", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent$SuccessModalCtaClicked;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class SuccessModalCtaClicked extends LinkedInAnalyticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ SuccessModalCtaClicked(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SuccessModalCtaClicked copy$default(SuccessModalCtaClicked successModalCtaClicked, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = successModalCtaClicked.properties;
                }
                return successModalCtaClicked.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final SuccessModalCtaClicked copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new SuccessModalCtaClicked(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SuccessModalCtaClicked) && Intrinsics.m14858c(this.properties, ((SuccessModalCtaClicked) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.LinkedInAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("SuccessModalCtaClicked(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public SuccessModalCtaClicked() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SuccessModalCtaClicked(Map<String, ? extends Object> map) {
                super("linkedin_success_modal_cta_clicked", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent$SuccessModalViewed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LinkedInAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class SuccessModalViewed extends LinkedInAnalyticsEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ SuccessModalViewed(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SuccessModalViewed copy$default(SuccessModalViewed successModalViewed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = successModalViewed.properties;
                }
                return successModalViewed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final SuccessModalViewed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new SuccessModalViewed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SuccessModalViewed) && Intrinsics.m14858c(this.properties, ((SuccessModalViewed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.LinkedInAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("SuccessModalViewed(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public SuccessModalViewed() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SuccessModalViewed(Map<String, ? extends Object> map) {
                super("linkedin_success_modal_viewed", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        public /* synthetic */ LinkedInAnalyticsEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }
    }

    @Metadata(m14735d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0017\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0017\"#$%&'()*+,-./012345678¨\u00069"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "NotificationCardViewed", "BubbleModalViewed", "BubbleModalCtaTapped", "BubbleModalDismissed", "WordLimitPressHeld", "WordLimitHardCapLocked", "WordLimitHardCapUnlocked", "WeeklyWordLimitsEnrollResult", "NotificationCardCtaClicked", "NotificationCardClosed", "HamburgerMenuOpened", "WeeklyWordCountViewed", "UpgradeCtaTapped", "ManagePlanCtaTapped", "CancelPlanCtaTapped", "ResubscribePlanCtaTapped", "PaywallViewed", "PaywallDismissed", "PaywallPurchaseCompleted", "PaywallPurchaseCancelled", "PaywallRestoreStarted", "PaywallRestoreCompleted", "PageView", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$BubbleModalCtaTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$BubbleModalDismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$BubbleModalViewed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$CancelPlanCtaTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$HamburgerMenuOpened;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$ManagePlanCtaTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$NotificationCardClosed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$NotificationCardCtaClicked;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$NotificationCardViewed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PageView;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PaywallDismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PaywallPurchaseCancelled;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PaywallPurchaseCompleted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PaywallRestoreCompleted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PaywallRestoreStarted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PaywallViewed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$ResubscribePlanCtaTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$UpgradeCtaTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$WeeklyWordCountViewed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$WeeklyWordLimitsEnrollResult;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$WordLimitHardCapLocked;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$WordLimitHardCapUnlocked;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$WordLimitPressHeld;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class MonetizationEvent extends AnalyticsEvent {
        private final Map<String, Object> properties;

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$BubbleModalCtaTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BubbleModalCtaTapped extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BubbleModalCtaTapped(Map<String, ? extends Object> map) {
                super("flow_bubble_modal_cta_tapped", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BubbleModalCtaTapped copy$default(BubbleModalCtaTapped bubbleModalCtaTapped, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = bubbleModalCtaTapped.properties;
                }
                return bubbleModalCtaTapped.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final BubbleModalCtaTapped copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new BubbleModalCtaTapped(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BubbleModalCtaTapped) && Intrinsics.m14858c(this.properties, ((BubbleModalCtaTapped) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("BubbleModalCtaTapped(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$BubbleModalDismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BubbleModalDismissed extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BubbleModalDismissed(Map<String, ? extends Object> map) {
                super("flow_bubble_modal_dismissed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BubbleModalDismissed copy$default(BubbleModalDismissed bubbleModalDismissed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = bubbleModalDismissed.properties;
                }
                return bubbleModalDismissed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final BubbleModalDismissed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new BubbleModalDismissed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BubbleModalDismissed) && Intrinsics.m14858c(this.properties, ((BubbleModalDismissed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("BubbleModalDismissed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$BubbleModalViewed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BubbleModalViewed extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BubbleModalViewed(Map<String, ? extends Object> map) {
                super("flow_bubble_modal_viewed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BubbleModalViewed copy$default(BubbleModalViewed bubbleModalViewed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = bubbleModalViewed.properties;
                }
                return bubbleModalViewed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final BubbleModalViewed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new BubbleModalViewed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BubbleModalViewed) && Intrinsics.m14858c(this.properties, ((BubbleModalViewed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("BubbleModalViewed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$CancelPlanCtaTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class CancelPlanCtaTapped extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CancelPlanCtaTapped(Map<String, ? extends Object> map) {
                super("cancel_plan_cta_tapped", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CancelPlanCtaTapped copy$default(CancelPlanCtaTapped cancelPlanCtaTapped, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = cancelPlanCtaTapped.properties;
                }
                return cancelPlanCtaTapped.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final CancelPlanCtaTapped copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new CancelPlanCtaTapped(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CancelPlanCtaTapped) && Intrinsics.m14858c(this.properties, ((CancelPlanCtaTapped) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("CancelPlanCtaTapped(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$HamburgerMenuOpened;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class HamburgerMenuOpened extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public HamburgerMenuOpened(Map<String, ? extends Object> map) {
                super("hamburger_menu_opened", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ HamburgerMenuOpened copy$default(HamburgerMenuOpened hamburgerMenuOpened, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = hamburgerMenuOpened.properties;
                }
                return hamburgerMenuOpened.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final HamburgerMenuOpened copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new HamburgerMenuOpened(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof HamburgerMenuOpened) && Intrinsics.m14858c(this.properties, ((HamburgerMenuOpened) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("HamburgerMenuOpened(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$ManagePlanCtaTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class ManagePlanCtaTapped extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ManagePlanCtaTapped(Map<String, ? extends Object> map) {
                super("manage_plan_cta_tapped", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ManagePlanCtaTapped copy$default(ManagePlanCtaTapped managePlanCtaTapped, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = managePlanCtaTapped.properties;
                }
                return managePlanCtaTapped.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final ManagePlanCtaTapped copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new ManagePlanCtaTapped(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ManagePlanCtaTapped) && Intrinsics.m14858c(this.properties, ((ManagePlanCtaTapped) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("ManagePlanCtaTapped(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$NotificationCardClosed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class NotificationCardClosed extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotificationCardClosed(Map<String, ? extends Object> map) {
                super("notification_card_closed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ NotificationCardClosed copy$default(NotificationCardClosed notificationCardClosed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = notificationCardClosed.properties;
                }
                return notificationCardClosed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final NotificationCardClosed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new NotificationCardClosed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NotificationCardClosed) && Intrinsics.m14858c(this.properties, ((NotificationCardClosed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("NotificationCardClosed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$NotificationCardCtaClicked;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class NotificationCardCtaClicked extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotificationCardCtaClicked(Map<String, ? extends Object> map) {
                super("notification_card_cta_clicked", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ NotificationCardCtaClicked copy$default(NotificationCardCtaClicked notificationCardCtaClicked, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = notificationCardCtaClicked.properties;
                }
                return notificationCardCtaClicked.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final NotificationCardCtaClicked copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new NotificationCardCtaClicked(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NotificationCardCtaClicked) && Intrinsics.m14858c(this.properties, ((NotificationCardCtaClicked) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("NotificationCardCtaClicked(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$NotificationCardViewed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class NotificationCardViewed extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotificationCardViewed(Map<String, ? extends Object> map) {
                super("notification_card_viewed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ NotificationCardViewed copy$default(NotificationCardViewed notificationCardViewed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = notificationCardViewed.properties;
                }
                return notificationCardViewed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final NotificationCardViewed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new NotificationCardViewed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NotificationCardViewed) && Intrinsics.m14858c(this.properties, ((NotificationCardViewed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("NotificationCardViewed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PageView;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PageView extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PageView(Map<String, ? extends Object> map) {
                super("page_view", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PageView copy$default(PageView pageView, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = pageView.properties;
                }
                return pageView.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final PageView copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new PageView(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PageView) && Intrinsics.m14858c(this.properties, ((PageView) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("PageView(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PaywallDismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PaywallDismissed extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PaywallDismissed(Map<String, ? extends Object> map) {
                super("paywall_dismissed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PaywallDismissed copy$default(PaywallDismissed paywallDismissed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = paywallDismissed.properties;
                }
                return paywallDismissed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final PaywallDismissed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new PaywallDismissed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PaywallDismissed) && Intrinsics.m14858c(this.properties, ((PaywallDismissed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("PaywallDismissed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PaywallPurchaseCancelled;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PaywallPurchaseCancelled extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PaywallPurchaseCancelled(Map<String, ? extends Object> map) {
                super("paywall_purchase_cancelled", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PaywallPurchaseCancelled copy$default(PaywallPurchaseCancelled paywallPurchaseCancelled, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = paywallPurchaseCancelled.properties;
                }
                return paywallPurchaseCancelled.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final PaywallPurchaseCancelled copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new PaywallPurchaseCancelled(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PaywallPurchaseCancelled) && Intrinsics.m14858c(this.properties, ((PaywallPurchaseCancelled) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("PaywallPurchaseCancelled(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PaywallPurchaseCompleted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PaywallPurchaseCompleted extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PaywallPurchaseCompleted(Map<String, ? extends Object> map) {
                super("paywall_purchase_completed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PaywallPurchaseCompleted copy$default(PaywallPurchaseCompleted paywallPurchaseCompleted, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = paywallPurchaseCompleted.properties;
                }
                return paywallPurchaseCompleted.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final PaywallPurchaseCompleted copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new PaywallPurchaseCompleted(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PaywallPurchaseCompleted) && Intrinsics.m14858c(this.properties, ((PaywallPurchaseCompleted) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("PaywallPurchaseCompleted(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PaywallRestoreCompleted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PaywallRestoreCompleted extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PaywallRestoreCompleted(Map<String, ? extends Object> map) {
                super("paywall_restore_completed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PaywallRestoreCompleted copy$default(PaywallRestoreCompleted paywallRestoreCompleted, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = paywallRestoreCompleted.properties;
                }
                return paywallRestoreCompleted.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final PaywallRestoreCompleted copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new PaywallRestoreCompleted(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PaywallRestoreCompleted) && Intrinsics.m14858c(this.properties, ((PaywallRestoreCompleted) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("PaywallRestoreCompleted(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PaywallRestoreStarted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PaywallRestoreStarted extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PaywallRestoreStarted(Map<String, ? extends Object> map) {
                super("paywall_restore_started", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PaywallRestoreStarted copy$default(PaywallRestoreStarted paywallRestoreStarted, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = paywallRestoreStarted.properties;
                }
                return paywallRestoreStarted.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final PaywallRestoreStarted copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new PaywallRestoreStarted(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PaywallRestoreStarted) && Intrinsics.m14858c(this.properties, ((PaywallRestoreStarted) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("PaywallRestoreStarted(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$PaywallViewed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PaywallViewed extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PaywallViewed(Map<String, ? extends Object> map) {
                super("paywall_viewed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PaywallViewed copy$default(PaywallViewed paywallViewed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = paywallViewed.properties;
                }
                return paywallViewed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final PaywallViewed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new PaywallViewed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PaywallViewed) && Intrinsics.m14858c(this.properties, ((PaywallViewed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("PaywallViewed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$ResubscribePlanCtaTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class ResubscribePlanCtaTapped extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResubscribePlanCtaTapped(Map<String, ? extends Object> map) {
                super("resubscribe_plan_cta_tapped", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ResubscribePlanCtaTapped copy$default(ResubscribePlanCtaTapped resubscribePlanCtaTapped, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = resubscribePlanCtaTapped.properties;
                }
                return resubscribePlanCtaTapped.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final ResubscribePlanCtaTapped copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new ResubscribePlanCtaTapped(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ResubscribePlanCtaTapped) && Intrinsics.m14858c(this.properties, ((ResubscribePlanCtaTapped) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("ResubscribePlanCtaTapped(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$UpgradeCtaTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class UpgradeCtaTapped extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpgradeCtaTapped(Map<String, ? extends Object> map) {
                super("upgrade_cta_tapped", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UpgradeCtaTapped copy$default(UpgradeCtaTapped upgradeCtaTapped, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = upgradeCtaTapped.properties;
                }
                return upgradeCtaTapped.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final UpgradeCtaTapped copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new UpgradeCtaTapped(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpgradeCtaTapped) && Intrinsics.m14858c(this.properties, ((UpgradeCtaTapped) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("UpgradeCtaTapped(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$WeeklyWordCountViewed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class WeeklyWordCountViewed extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WeeklyWordCountViewed(Map<String, ? extends Object> map) {
                super("weekly_word_count_viewed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ WeeklyWordCountViewed copy$default(WeeklyWordCountViewed weeklyWordCountViewed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = weeklyWordCountViewed.properties;
                }
                return weeklyWordCountViewed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final WeeklyWordCountViewed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new WeeklyWordCountViewed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WeeklyWordCountViewed) && Intrinsics.m14858c(this.properties, ((WeeklyWordCountViewed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("WeeklyWordCountViewed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$WeeklyWordLimitsEnrollResult;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class WeeklyWordLimitsEnrollResult extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WeeklyWordLimitsEnrollResult(Map<String, ? extends Object> map) {
                super("weekly_word_limits_enroll_result", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ WeeklyWordLimitsEnrollResult copy$default(WeeklyWordLimitsEnrollResult weeklyWordLimitsEnrollResult, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = weeklyWordLimitsEnrollResult.properties;
                }
                return weeklyWordLimitsEnrollResult.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final WeeklyWordLimitsEnrollResult copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new WeeklyWordLimitsEnrollResult(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WeeklyWordLimitsEnrollResult) && Intrinsics.m14858c(this.properties, ((WeeklyWordLimitsEnrollResult) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("WeeklyWordLimitsEnrollResult(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$WordLimitHardCapLocked;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class WordLimitHardCapLocked extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WordLimitHardCapLocked(Map<String, ? extends Object> map) {
                super("word_limit_hard_cap_locked", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ WordLimitHardCapLocked copy$default(WordLimitHardCapLocked wordLimitHardCapLocked, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = wordLimitHardCapLocked.properties;
                }
                return wordLimitHardCapLocked.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final WordLimitHardCapLocked copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new WordLimitHardCapLocked(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WordLimitHardCapLocked) && Intrinsics.m14858c(this.properties, ((WordLimitHardCapLocked) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("WordLimitHardCapLocked(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$WordLimitHardCapUnlocked;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class WordLimitHardCapUnlocked extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WordLimitHardCapUnlocked(Map<String, ? extends Object> map) {
                super("word_limit_hard_cap_unlocked", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ WordLimitHardCapUnlocked copy$default(WordLimitHardCapUnlocked wordLimitHardCapUnlocked, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = wordLimitHardCapUnlocked.properties;
                }
                return wordLimitHardCapUnlocked.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final WordLimitHardCapUnlocked copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new WordLimitHardCapUnlocked(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WordLimitHardCapUnlocked) && Intrinsics.m14858c(this.properties, ((WordLimitHardCapUnlocked) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("WordLimitHardCapUnlocked(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent$WordLimitPressHeld;", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class WordLimitPressHeld extends MonetizationEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WordLimitPressHeld(Map<String, ? extends Object> map) {
                super("word_limit_press_held", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ WordLimitPressHeld copy$default(WordLimitPressHeld wordLimitPressHeld, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = wordLimitPressHeld.properties;
                }
                return wordLimitPressHeld.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final WordLimitPressHeld copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new WordLimitPressHeld(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WordLimitPressHeld) && Intrinsics.m14858c(this.properties, ((WordLimitPressHeld) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.MonetizationEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("WordLimitPressHeld(properties=", this.properties, ")");
            }
        }

        public /* synthetic */ MonetizationEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map, null);
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private MonetizationEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        public /* synthetic */ MonetizationEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }
    }

    @Metadata(m14735d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000f\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u000f\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'(¨\u0006)"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "OnboardingStartComplete", "PersonalStyleSet", "WorkStyleSet", "EmailStyleSet", "OtherStyleSet", "OnboardingPersonalComplete", "OnboardingWorkComplete", "OnboardingEmailComplete", "OnboardingOtherComplete", "OnboardingStylesPersonalMessages", "OnboardingStylesWorkMessages", "OnboardingStylesEmail", "OnboardingStylesOther", "OnboardingSkipped", "OnboardingCompleted", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$EmailStyleSet;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingCompleted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingEmailComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingOtherComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingPersonalComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingSkipped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingStartComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingStylesEmail;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingStylesOther;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingStylesPersonalMessages;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingStylesWorkMessages;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingWorkComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OtherStyleSet;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$PersonalStyleSet;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$WorkStyleSet;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class PersonalizationStylesEvent extends AnalyticsEvent {
        private final Map<String, Object> properties;

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$EmailStyleSet;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class EmailStyleSet extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EmailStyleSet(Map<String, ? extends Object> map) {
                super("personalization_email_style_set", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ EmailStyleSet copy$default(EmailStyleSet emailStyleSet, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = emailStyleSet.properties;
                }
                return emailStyleSet.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final EmailStyleSet copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new EmailStyleSet(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof EmailStyleSet) && Intrinsics.m14858c(this.properties, ((EmailStyleSet) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("EmailStyleSet(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingCompleted;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingCompleted extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingCompleted(Map<String, ? extends Object> map) {
                super("personalization_onboarding_completed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingCompleted copy$default(OnboardingCompleted onboardingCompleted, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingCompleted.properties;
                }
                return onboardingCompleted.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingCompleted copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingCompleted(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingCompleted) && Intrinsics.m14858c(this.properties, ((OnboardingCompleted) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingCompleted(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingEmailComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingEmailComplete extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingEmailComplete(Map<String, ? extends Object> map) {
                super("personalization_onboarding_email_complete", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingEmailComplete copy$default(OnboardingEmailComplete onboardingEmailComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingEmailComplete.properties;
                }
                return onboardingEmailComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingEmailComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingEmailComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingEmailComplete) && Intrinsics.m14858c(this.properties, ((OnboardingEmailComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingEmailComplete(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingOtherComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingOtherComplete extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingOtherComplete(Map<String, ? extends Object> map) {
                super("personalization_onboarding_other_complete", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingOtherComplete copy$default(OnboardingOtherComplete onboardingOtherComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingOtherComplete.properties;
                }
                return onboardingOtherComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingOtherComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingOtherComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingOtherComplete) && Intrinsics.m14858c(this.properties, ((OnboardingOtherComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingOtherComplete(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingPersonalComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingPersonalComplete extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingPersonalComplete(Map<String, ? extends Object> map) {
                super("personalization_onboarding_personal_complete", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingPersonalComplete copy$default(OnboardingPersonalComplete onboardingPersonalComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingPersonalComplete.properties;
                }
                return onboardingPersonalComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingPersonalComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingPersonalComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingPersonalComplete) && Intrinsics.m14858c(this.properties, ((OnboardingPersonalComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingPersonalComplete(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingSkipped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingSkipped extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingSkipped(Map<String, ? extends Object> map) {
                super("personalization_onboarding_skipped", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingSkipped copy$default(OnboardingSkipped onboardingSkipped, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingSkipped.properties;
                }
                return onboardingSkipped.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingSkipped copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingSkipped(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingSkipped) && Intrinsics.m14858c(this.properties, ((OnboardingSkipped) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingSkipped(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingStylesEmail;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingStylesEmail extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingStylesEmail(Map<String, ? extends Object> map) {
                super("onboarding_styles_email", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingStylesEmail copy$default(OnboardingStylesEmail onboardingStylesEmail, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingStylesEmail.properties;
                }
                return onboardingStylesEmail.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingStylesEmail copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingStylesEmail(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingStylesEmail) && Intrinsics.m14858c(this.properties, ((OnboardingStylesEmail) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingStylesEmail(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingStylesOther;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingStylesOther extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingStylesOther(Map<String, ? extends Object> map) {
                super("onboarding_styles_other", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingStylesOther copy$default(OnboardingStylesOther onboardingStylesOther, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingStylesOther.properties;
                }
                return onboardingStylesOther.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingStylesOther copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingStylesOther(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingStylesOther) && Intrinsics.m14858c(this.properties, ((OnboardingStylesOther) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingStylesOther(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingStylesPersonalMessages;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingStylesPersonalMessages extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingStylesPersonalMessages(Map<String, ? extends Object> map) {
                super("onboarding_styles_personal_messages", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingStylesPersonalMessages copy$default(OnboardingStylesPersonalMessages onboardingStylesPersonalMessages, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingStylesPersonalMessages.properties;
                }
                return onboardingStylesPersonalMessages.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingStylesPersonalMessages copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingStylesPersonalMessages(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingStylesPersonalMessages) && Intrinsics.m14858c(this.properties, ((OnboardingStylesPersonalMessages) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingStylesPersonalMessages(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingStylesWorkMessages;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingStylesWorkMessages extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingStylesWorkMessages(Map<String, ? extends Object> map) {
                super("onboarding_styles_work_messages", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingStylesWorkMessages copy$default(OnboardingStylesWorkMessages onboardingStylesWorkMessages, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingStylesWorkMessages.properties;
                }
                return onboardingStylesWorkMessages.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingStylesWorkMessages copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingStylesWorkMessages(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingStylesWorkMessages) && Intrinsics.m14858c(this.properties, ((OnboardingStylesWorkMessages) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingStylesWorkMessages(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingWorkComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingWorkComplete extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingWorkComplete(Map<String, ? extends Object> map) {
                super("personalization_onboarding_work_complete", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingWorkComplete copy$default(OnboardingWorkComplete onboardingWorkComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingWorkComplete.properties;
                }
                return onboardingWorkComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingWorkComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingWorkComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingWorkComplete) && Intrinsics.m14858c(this.properties, ((OnboardingWorkComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingWorkComplete(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OtherStyleSet;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OtherStyleSet extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OtherStyleSet(Map<String, ? extends Object> map) {
                super("personalization_other_style_set", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OtherStyleSet copy$default(OtherStyleSet otherStyleSet, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = otherStyleSet.properties;
                }
                return otherStyleSet.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OtherStyleSet copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OtherStyleSet(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OtherStyleSet) && Intrinsics.m14858c(this.properties, ((OtherStyleSet) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OtherStyleSet(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$PersonalStyleSet;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PersonalStyleSet extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PersonalStyleSet(Map<String, ? extends Object> map) {
                super("personalization_personal_style_set", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PersonalStyleSet copy$default(PersonalStyleSet personalStyleSet, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = personalStyleSet.properties;
                }
                return personalStyleSet.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final PersonalStyleSet copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new PersonalStyleSet(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PersonalStyleSet) && Intrinsics.m14858c(this.properties, ((PersonalStyleSet) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("PersonalStyleSet(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$WorkStyleSet;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class WorkStyleSet extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WorkStyleSet(Map<String, ? extends Object> map) {
                super("personalization_work_style_set", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ WorkStyleSet copy$default(WorkStyleSet workStyleSet, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = workStyleSet.properties;
                }
                return workStyleSet.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final WorkStyleSet copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new WorkStyleSet(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WorkStyleSet) && Intrinsics.m14858c(this.properties, ((WorkStyleSet) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("WorkStyleSet(properties=", this.properties, ")");
            }
        }

        public /* synthetic */ PersonalizationStylesEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map, null);
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PersonalizationStylesEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent$OnboardingStartComplete;", "Lcom/wispr/shared/analytics/AnalyticsEvent$PersonalizationStylesEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingStartComplete extends PersonalizationStylesEvent {
            private final Map<String, Object> properties;

            public /* synthetic */ OnboardingStartComplete(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? C3248c.m14835c() : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnboardingStartComplete copy$default(OnboardingStartComplete onboardingStartComplete, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = onboardingStartComplete.properties;
                }
                return onboardingStartComplete.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final OnboardingStartComplete copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new OnboardingStartComplete(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingStartComplete) && Intrinsics.m14858c(this.properties, ((OnboardingStartComplete) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.PersonalizationStylesEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("OnboardingStartComplete(properties=", this.properties, ")");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public OnboardingStartComplete() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingStartComplete(Map<String, ? extends Object> map) {
                super("personalization_onboarding_start_complete", map, null);
                map.getClass();
                this.properties = map;
            }
        }

        public /* synthetic */ PersonalizationStylesEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }
    }

    @Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u000b\f\r\u000e\u000fB)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0005\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "FlowReviewModalShown", "FlowReviewCtaTapped", "AndroidPlayStoreReviewModalShown", "FlowReviewPushNotificationSent", "FlowReviewPushNotificationTapped", "Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent$AndroidPlayStoreReviewModalShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent$FlowReviewCtaTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent$FlowReviewModalShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent$FlowReviewPushNotificationSent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent$FlowReviewPushNotificationTapped;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class ReviewAnalyticsEvent extends AnalyticsEvent {
        private final Map<String, Object> properties;

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent$AndroidPlayStoreReviewModalShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AndroidPlayStoreReviewModalShown extends ReviewAnalyticsEvent {
            public static final AndroidPlayStoreReviewModalShown INSTANCE = new AndroidPlayStoreReviewModalShown();

            /* JADX WARN: Multi-variable type inference failed */
            private AndroidPlayStoreReviewModalShown() {
                super("android_play_store_review_modal_shown", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AndroidPlayStoreReviewModalShown);
            }

            public int hashCode() {
                return -1900849317;
            }

            public String toString() {
                return "AndroidPlayStoreReviewModalShown";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent$FlowReviewCtaTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class FlowReviewCtaTapped extends ReviewAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FlowReviewCtaTapped(Map<String, ? extends Object> map) {
                super("flow_review_cta_tapped", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ FlowReviewCtaTapped copy$default(FlowReviewCtaTapped flowReviewCtaTapped, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = flowReviewCtaTapped.properties;
                }
                return flowReviewCtaTapped.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final FlowReviewCtaTapped copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new FlowReviewCtaTapped(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FlowReviewCtaTapped) && Intrinsics.m14858c(this.properties, ((FlowReviewCtaTapped) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.ReviewAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("FlowReviewCtaTapped(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent$FlowReviewModalShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class FlowReviewModalShown extends ReviewAnalyticsEvent {
            public static final FlowReviewModalShown INSTANCE = new FlowReviewModalShown();

            /* JADX WARN: Multi-variable type inference failed */
            private FlowReviewModalShown() {
                super("flow_review_modal_shown", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof FlowReviewModalShown);
            }

            public int hashCode() {
                return 1766088107;
            }

            public String toString() {
                return "FlowReviewModalShown";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent$FlowReviewPushNotificationSent;", "Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class FlowReviewPushNotificationSent extends ReviewAnalyticsEvent {
            public static final FlowReviewPushNotificationSent INSTANCE = new FlowReviewPushNotificationSent();

            /* JADX WARN: Multi-variable type inference failed */
            private FlowReviewPushNotificationSent() {
                super("flow_review_push_notification_sent", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof FlowReviewPushNotificationSent);
            }

            public int hashCode() {
                return -1754345244;
            }

            public String toString() {
                return "FlowReviewPushNotificationSent";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent$FlowReviewPushNotificationTapped;", "Lcom/wispr/shared/analytics/AnalyticsEvent$ReviewAnalyticsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class FlowReviewPushNotificationTapped extends ReviewAnalyticsEvent {
            public static final FlowReviewPushNotificationTapped INSTANCE = new FlowReviewPushNotificationTapped();

            /* JADX WARN: Multi-variable type inference failed */
            private FlowReviewPushNotificationTapped() {
                super("flow_review_push_notification_tapped", null, 2, 0 == true ? 1 : 0);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof FlowReviewPushNotificationTapped);
            }

            public int hashCode() {
                return 2021361880;
            }

            public String toString() {
                return "FlowReviewPushNotificationTapped";
            }
        }

        public /* synthetic */ ReviewAnalyticsEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map, null);
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private ReviewAnalyticsEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        public /* synthetic */ ReviewAnalyticsEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }
    }

    @Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u000b\f\r\u000e\u000f\u0010\u0011B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0007\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "name", "", DiagnosticsEntry.PROPERTIES_KEY, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "BubbleSizeChanged", "BubbleOpacityChanged", "PrivacyModeChanged", "CloudSyncChanged", "LocalDataPolicyChanged", "NotetakerBannerShown", "NotetakerBannerDismissed", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$BubbleOpacityChanged;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$BubbleSizeChanged;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$CloudSyncChanged;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$LocalDataPolicyChanged;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$NotetakerBannerDismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$NotetakerBannerShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$PrivacyModeChanged;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class SettingsAnalyticsEvent extends AnalyticsEvent {
        private final Map<String, Object> properties;

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$BubbleOpacityChanged;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BubbleOpacityChanged extends SettingsAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BubbleOpacityChanged(Map<String, ? extends Object> map) {
                super("settings_bubble_opacity_changed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BubbleOpacityChanged copy$default(BubbleOpacityChanged bubbleOpacityChanged, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = bubbleOpacityChanged.properties;
                }
                return bubbleOpacityChanged.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final BubbleOpacityChanged copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new BubbleOpacityChanged(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BubbleOpacityChanged) && Intrinsics.m14858c(this.properties, ((BubbleOpacityChanged) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.SettingsAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("BubbleOpacityChanged(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$BubbleSizeChanged;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BubbleSizeChanged extends SettingsAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BubbleSizeChanged(Map<String, ? extends Object> map) {
                super("settings_bubble_size_changed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BubbleSizeChanged copy$default(BubbleSizeChanged bubbleSizeChanged, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = bubbleSizeChanged.properties;
                }
                return bubbleSizeChanged.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final BubbleSizeChanged copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new BubbleSizeChanged(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BubbleSizeChanged) && Intrinsics.m14858c(this.properties, ((BubbleSizeChanged) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.SettingsAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("BubbleSizeChanged(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$CloudSyncChanged;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class CloudSyncChanged extends SettingsAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CloudSyncChanged(Map<String, ? extends Object> map) {
                super("settings_cloud_sync_changed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CloudSyncChanged copy$default(CloudSyncChanged cloudSyncChanged, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = cloudSyncChanged.properties;
                }
                return cloudSyncChanged.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final CloudSyncChanged copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new CloudSyncChanged(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CloudSyncChanged) && Intrinsics.m14858c(this.properties, ((CloudSyncChanged) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.SettingsAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("CloudSyncChanged(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$LocalDataPolicyChanged;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class LocalDataPolicyChanged extends SettingsAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LocalDataPolicyChanged(Map<String, ? extends Object> map) {
                super("settings_local_data_policy_changed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LocalDataPolicyChanged copy$default(LocalDataPolicyChanged localDataPolicyChanged, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = localDataPolicyChanged.properties;
                }
                return localDataPolicyChanged.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final LocalDataPolicyChanged copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new LocalDataPolicyChanged(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LocalDataPolicyChanged) && Intrinsics.m14858c(this.properties, ((LocalDataPolicyChanged) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.SettingsAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("LocalDataPolicyChanged(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$NotetakerBannerDismissed;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class NotetakerBannerDismissed extends SettingsAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotetakerBannerDismissed(Map<String, ? extends Object> map) {
                super("notetaker_settings_banner_dismissed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ NotetakerBannerDismissed copy$default(NotetakerBannerDismissed notetakerBannerDismissed, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = notetakerBannerDismissed.properties;
                }
                return notetakerBannerDismissed.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final NotetakerBannerDismissed copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new NotetakerBannerDismissed(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NotetakerBannerDismissed) && Intrinsics.m14858c(this.properties, ((NotetakerBannerDismissed) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.SettingsAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("NotetakerBannerDismissed(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$NotetakerBannerShown;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class NotetakerBannerShown extends SettingsAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotetakerBannerShown(Map<String, ? extends Object> map) {
                super("notetaker_settings_banner_shown", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ NotetakerBannerShown copy$default(NotetakerBannerShown notetakerBannerShown, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = notetakerBannerShown.properties;
                }
                return notetakerBannerShown.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final NotetakerBannerShown copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new NotetakerBannerShown(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NotetakerBannerShown) && Intrinsics.m14858c(this.properties, ((NotetakerBannerShown) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.SettingsAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("NotetakerBannerShown(properties=", this.properties, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent$PrivacyModeChanged;", "Lcom/wispr/shared/analytics/AnalyticsEvent$SettingsAnalyticsEvent;", DiagnosticsEntry.PROPERTIES_KEY, "", "", "", "<init>", "(Ljava/util/Map;)V", "getProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PrivacyModeChanged extends SettingsAnalyticsEvent {
            private final Map<String, Object> properties;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PrivacyModeChanged(Map<String, ? extends Object> map) {
                super("settings_privacy_mode_changed", map, null);
                map.getClass();
                this.properties = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PrivacyModeChanged copy$default(PrivacyModeChanged privacyModeChanged, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = privacyModeChanged.properties;
                }
                return privacyModeChanged.copy(map);
            }

            public final Map<String, Object> component1() {
                return this.properties;
            }

            public final PrivacyModeChanged copy(Map<String, ? extends Object> properties) {
                properties.getClass();
                return new PrivacyModeChanged(properties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PrivacyModeChanged) && Intrinsics.m14858c(this.properties, ((PrivacyModeChanged) other).properties);
            }

            @Override // com.wispr.shared.analytics.AnalyticsEvent.SettingsAnalyticsEvent, com.wispr.shared.analytics.AnalyticsEvent
            public Map<String, Object> getProperties() {
                return this.properties;
            }

            public int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return AbstractC2387g.m11483e("PrivacyModeChanged(properties=", this.properties, ")");
            }
        }

        public /* synthetic */ SettingsAnalyticsEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map, null);
        }

        @Override // com.wispr.shared.analytics.AnalyticsEvent
        public Map<String, Object> getProperties() {
            return this.properties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private SettingsAnalyticsEvent(String str, Map<String, ? extends Object> map) {
            super(str, null, 2, 0 == true ? 1 : 0);
            this.properties = map;
        }

        public /* synthetic */ SettingsAnalyticsEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map);
        }
    }

    private AnalyticsEvent(String str, Map<String, ? extends Object> map) {
        this.name = str;
        this.properties = map;
    }

    public /* synthetic */ AnalyticsEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map);
    }
}

// ===== FILE: com/wispr/shared/analytics/BasetenNetworkMetrics.java =====
package com.wispr.shared.analytics;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tJ\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/shared/analytics/BasetenNetworkMetrics;", "", BasetenNetworkMetrics.KEY_END_TO_END_TIME, "", "<init>", "(D)V", "getEndToEndTimeMsecs", "()D", "toMap", "", "", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BasetenNetworkMetrics {
    private static final String KEY_END_TO_END_TIME = "endToEndTimeMsecs";
    private final double endToEndTimeMsecs;

    public /* synthetic */ BasetenNetworkMetrics(double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0d : d);
    }

    public static /* synthetic */ BasetenNetworkMetrics copy$default(BasetenNetworkMetrics basetenNetworkMetrics, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = basetenNetworkMetrics.endToEndTimeMsecs;
        }
        return basetenNetworkMetrics.copy(d);
    }

    /* renamed from: component1, reason: from getter */
    public final double getEndToEndTimeMsecs() {
        return this.endToEndTimeMsecs;
    }

    public final BasetenNetworkMetrics copy(double endToEndTimeMsecs) {
        return new BasetenNetworkMetrics(endToEndTimeMsecs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BasetenNetworkMetrics) && Double.compare(this.endToEndTimeMsecs, ((BasetenNetworkMetrics) other).endToEndTimeMsecs) == 0;
    }

    public final double getEndToEndTimeMsecs() {
        return this.endToEndTimeMsecs;
    }

    public int hashCode() {
        return Double.hashCode(this.endToEndTimeMsecs);
    }

    public final Map<String, Object> toMap() {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(KEY_END_TO_END_TIME, Double.valueOf(this.endToEndTimeMsecs));
        return mapBuilder.m14824b();
    }

    public String toString() {
        return "BasetenNetworkMetrics(endToEndTimeMsecs=" + this.endToEndTimeMsecs + ")";
    }

    public BasetenNetworkMetrics(double d) {
        this.endToEndTimeMsecs = d;
    }

    public BasetenNetworkMetrics() {
        this(0.0d, 1, null);
    }
}

// ===== FILE: com/wispr/shared/analytics/GhostAttachResult.java =====
package com.wispr.shared.analytics;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/shared/analytics/GhostAttachResult;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "A11Y_ATTACHED", "HOLD_TIMEOUT", "CONNECT_TIMEOUT", "BIND_FALSE", "BIND_THREW", "KILL_FAILED", "PROCESS_NOT_FOUND", "DEBOUNCED", "CAPPED_HOUR", "CAPPED_EPISODE", "SKIPPED_NOT_INTERACTIVE", "SKIPPED_POWER_SAVE", "USER_LOCKED", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class GhostAttachResult {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ GhostAttachResult[] $VALUES;
    private final String key;
    public static final GhostAttachResult A11Y_ATTACHED = new GhostAttachResult("A11Y_ATTACHED", 0, "a11y_attached");
    public static final GhostAttachResult HOLD_TIMEOUT = new GhostAttachResult("HOLD_TIMEOUT", 1, "hold_timeout");
    public static final GhostAttachResult CONNECT_TIMEOUT = new GhostAttachResult("CONNECT_TIMEOUT", 2, "connect_timeout");
    public static final GhostAttachResult BIND_FALSE = new GhostAttachResult("BIND_FALSE", 3, "bind_false");
    public static final GhostAttachResult BIND_THREW = new GhostAttachResult("BIND_THREW", 4, "bind_threw");
    public static final GhostAttachResult KILL_FAILED = new GhostAttachResult("KILL_FAILED", 5, "kill_failed");
    public static final GhostAttachResult PROCESS_NOT_FOUND = new GhostAttachResult("PROCESS_NOT_FOUND", 6, "process_not_found");
    public static final GhostAttachResult DEBOUNCED = new GhostAttachResult("DEBOUNCED", 7, "debounced");
    public static final GhostAttachResult CAPPED_HOUR = new GhostAttachResult("CAPPED_HOUR", 8, "capped_hour");
    public static final GhostAttachResult CAPPED_EPISODE = new GhostAttachResult("CAPPED_EPISODE", 9, "capped_episode");
    public static final GhostAttachResult SKIPPED_NOT_INTERACTIVE = new GhostAttachResult("SKIPPED_NOT_INTERACTIVE", 10, "skipped_not_interactive");
    public static final GhostAttachResult SKIPPED_POWER_SAVE = new GhostAttachResult("SKIPPED_POWER_SAVE", 11, "skipped_power_save");
    public static final GhostAttachResult USER_LOCKED = new GhostAttachResult("USER_LOCKED", 12, "user_locked");

    private static final /* synthetic */ GhostAttachResult[] $values() {
        return new GhostAttachResult[]{A11Y_ATTACHED, HOLD_TIMEOUT, CONNECT_TIMEOUT, BIND_FALSE, BIND_THREW, KILL_FAILED, PROCESS_NOT_FOUND, DEBOUNCED, CAPPED_HOUR, CAPPED_EPISODE, SKIPPED_NOT_INTERACTIVE, SKIPPED_POWER_SAVE, USER_LOCKED};
    }

    static {
        GhostAttachResult[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private GhostAttachResult(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static GhostAttachResult valueOf(String str) {
        return (GhostAttachResult) Enum.valueOf(GhostAttachResult.class, str);
    }

    public static GhostAttachResult[] values() {
        return (GhostAttachResult[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/shared/analytics/GhostProbeOutcome.java =====
package com.wispr.shared.analytics;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.flowapp.navigation.AppNavViewModel;
import com.wispr.flowapp.sentry.LivenessSessionRecord;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/GhostProbeOutcome;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "BOUND", "ENABLED_NOT_BOUND", "DISABLED", "ERROR", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class GhostProbeOutcome {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ GhostProbeOutcome[] $VALUES;
    private final String key;
    public static final GhostProbeOutcome BOUND = new GhostProbeOutcome("BOUND", 0, LivenessSessionRecord.STATE_BOUND);
    public static final GhostProbeOutcome ENABLED_NOT_BOUND = new GhostProbeOutcome("ENABLED_NOT_BOUND", 1, "enabled_not_bound");
    public static final GhostProbeOutcome DISABLED = new GhostProbeOutcome("DISABLED", 2, "disabled");
    public static final GhostProbeOutcome ERROR = new GhostProbeOutcome("ERROR", 3, AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT);

    private static final /* synthetic */ GhostProbeOutcome[] $values() {
        return new GhostProbeOutcome[]{BOUND, ENABLED_NOT_BOUND, DISABLED, ERROR};
    }

    static {
        GhostProbeOutcome[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private GhostProbeOutcome(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static GhostProbeOutcome valueOf(String str) {
        return (GhostProbeOutcome) Enum.valueOf(GhostProbeOutcome.class, str);
    }

    public static GhostProbeOutcome[] values() {
        return (GhostProbeOutcome[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/shared/analytics/GhostRecoveryPath.java =====
package com.wispr.shared.analytics;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/shared/analytics/GhostRecoveryPath;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "FRESH_ATTACH", "FRAMEWORK_LISTENER", "SCREEN_ON", "USER_PRESENT", "DOZE_EXIT", "APP_FOREGROUND", "SLOW_LOOP", "JOB", "USER_TOGGLE", "USER_TAP", "UNKNOWN", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class GhostRecoveryPath {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ GhostRecoveryPath[] $VALUES;
    private final String key;
    public static final GhostRecoveryPath FRESH_ATTACH = new GhostRecoveryPath("FRESH_ATTACH", 0, "fresh_attach");
    public static final GhostRecoveryPath FRAMEWORK_LISTENER = new GhostRecoveryPath("FRAMEWORK_LISTENER", 1, "framework_listener");
    public static final GhostRecoveryPath SCREEN_ON = new GhostRecoveryPath("SCREEN_ON", 2, "screen_on");
    public static final GhostRecoveryPath USER_PRESENT = new GhostRecoveryPath("USER_PRESENT", 3, "user_present");
    public static final GhostRecoveryPath DOZE_EXIT = new GhostRecoveryPath("DOZE_EXIT", 4, "doze_exit");
    public static final GhostRecoveryPath APP_FOREGROUND = new GhostRecoveryPath("APP_FOREGROUND", 5, "app_foreground");
    public static final GhostRecoveryPath SLOW_LOOP = new GhostRecoveryPath("SLOW_LOOP", 6, "slow_loop");
    public static final GhostRecoveryPath JOB = new GhostRecoveryPath("JOB", 7, "job");
    public static final GhostRecoveryPath USER_TOGGLE = new GhostRecoveryPath("USER_TOGGLE", 8, "user_toggle");
    public static final GhostRecoveryPath USER_TAP = new GhostRecoveryPath("USER_TAP", 9, "user_tap");
    public static final GhostRecoveryPath UNKNOWN = new GhostRecoveryPath("UNKNOWN", 10, "unknown");

    private static final /* synthetic */ GhostRecoveryPath[] $values() {
        return new GhostRecoveryPath[]{FRESH_ATTACH, FRAMEWORK_LISTENER, SCREEN_ON, USER_PRESENT, DOZE_EXIT, APP_FOREGROUND, SLOW_LOOP, JOB, USER_TOGGLE, USER_TAP, UNKNOWN};
    }

    static {
        GhostRecoveryPath[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private GhostRecoveryPath(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static GhostRecoveryPath valueOf(String str) {
        return (GhostRecoveryPath) Enum.valueOf(GhostRecoveryPath.class, str);
    }

    public static GhostRecoveryPath[] values() {
        return (GhostRecoveryPath[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/shared/analytics/MarketingFunnelEvent.java =====
package com.wispr.shared.analytics;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/shared/analytics/MarketingFunnelEvent;", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface MarketingFunnelEvent {
}

// ===== FILE: com/wispr/shared/analytics/MicPermissionSurface.java =====
package com.wispr.shared.analytics;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14736d2 = {"Lcom/wispr/shared/analytics/MicPermissionSurface;", "", "<init>", "()V", "KEY", "", "BUBBLE_TAP", "BUBBLE_LONG_PRESS", "ONBOARDING", "EXTRA_SURFACE", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class MicPermissionSurface {
    public static final String BUBBLE_LONG_PRESS = "bubble_long_press";
    public static final String BUBBLE_TAP = "bubble_tap";
    public static final String EXTRA_SURFACE = "extra_mic_permission_surface";
    public static final MicPermissionSurface INSTANCE = new MicPermissionSurface();
    public static final String KEY = "surface";
    public static final String ONBOARDING = "onboarding";

    private MicPermissionSurface() {
    }
}

// ===== FILE: com/wispr/shared/analytics/PasteTextStatus.java =====
package com.wispr.shared.analytics;

import com.wispr.flowapp.navigation.AppNavViewModel;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.qm1;
import p000.ra0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/analytics/PasteTextStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "FORMATTED", "ERROR", "EMPTY", "RAW_TRANSCRIPT", "AUTH_ERROR", "UNKNOWN", "isSuccess", "", "()Z", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PasteTextStatus {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ PasteTextStatus[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String value;
    public static final PasteTextStatus FORMATTED = new PasteTextStatus("FORMATTED", 0, "formatted");
    public static final PasteTextStatus ERROR = new PasteTextStatus("ERROR", 1, AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT);
    public static final PasteTextStatus EMPTY = new PasteTextStatus("EMPTY", 2, "empty");
    public static final PasteTextStatus RAW_TRANSCRIPT = new PasteTextStatus("RAW_TRANSCRIPT", 3, "raw_transcript");
    public static final PasteTextStatus AUTH_ERROR = new PasteTextStatus("AUTH_ERROR", 4, "auth_error");
    public static final PasteTextStatus UNKNOWN = new PasteTextStatus("UNKNOWN", 5, "unknown");

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PasteTextStatus.values().length];
            try {
                iArr[PasteTextStatus.EMPTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PasteTextStatus.RAW_TRANSCRIPT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PasteTextStatus.FORMATTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PasteTextStatus.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PasteTextStatus.AUTH_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PasteTextStatus.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ PasteTextStatus[] $values() {
        return new PasteTextStatus[]{FORMATTED, ERROR, EMPTY, RAW_TRANSCRIPT, AUTH_ERROR, UNKNOWN};
    }

    static {
        PasteTextStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
    }

    private PasteTextStatus(String str, int i, String str2) {
        this.value = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static PasteTextStatus valueOf(String str) {
        return (PasteTextStatus) Enum.valueOf(PasteTextStatus.class, str);
    }

    public static PasteTextStatus[] values() {
        return (PasteTextStatus[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }

    public final boolean isSuccess() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
            case 3:
                break;
            case 4:
            case 5:
            case 6:
                break;
            default:
                ra0.m18540d();
                break;
        }
        return false;
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/shared/analytics/PasteTextStatus$Companion;", "", "<init>", "()V", "fromValue", "Lcom/wispr/shared/analytics/PasteTextStatus;", "value", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PasteTextStatus fromValue(String value) {
            Object obj;
            value.getClass();
            Iterator<E> it = PasteTextStatus.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.m14858c(((PasteTextStatus) obj).getValue(), value)) {
                    break;
                }
            }
            PasteTextStatus pasteTextStatus = (PasteTextStatus) obj;
            return pasteTextStatus == null ? PasteTextStatus.UNKNOWN : pasteTextStatus;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/shared/analytics/PastedTextFocusNodeInfo.java =====
package com.wispr.shared.analytics;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo;", "", "<init>", "()V", "toAnalyticsString", "", "PastedTextFocusNodeClassFound", "PastedTextFocusNodeNull", "PastedTextFocusNodeClassNull", "PastedTextFindFocusThrewException", "PastedTextFocusNodeNotSampled", "Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo$PastedTextFindFocusThrewException;", "Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo$PastedTextFocusNodeClassFound;", "Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo$PastedTextFocusNodeClassNull;", "Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo$PastedTextFocusNodeNotSampled;", "Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo$PastedTextFocusNodeNull;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class PastedTextFocusNodeInfo {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo$PastedTextFindFocusThrewException;", "Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class PastedTextFindFocusThrewException extends PastedTextFocusNodeInfo {
        public static final PastedTextFindFocusThrewException INSTANCE = new PastedTextFindFocusThrewException();

        private PastedTextFindFocusThrewException() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PastedTextFindFocusThrewException);
        }

        public int hashCode() {
            return 1030363107;
        }

        public String toString() {
            return "PastedTextFindFocusThrewException";
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo$PastedTextFocusNodeClassFound;", "Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo;", "className", "", "<init>", "(Ljava/lang/String;)V", "getClassName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class PastedTextFocusNodeClassFound extends PastedTextFocusNodeInfo {
        private final String className;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PastedTextFocusNodeClassFound(String str) {
            super(null);
            str.getClass();
            this.className = str;
        }

        public static /* synthetic */ PastedTextFocusNodeClassFound copy$default(PastedTextFocusNodeClassFound pastedTextFocusNodeClassFound, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pastedTextFocusNodeClassFound.className;
            }
            return pastedTextFocusNodeClassFound.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getClassName() {
            return this.className;
        }

        public final PastedTextFocusNodeClassFound copy(String className) {
            className.getClass();
            return new PastedTextFocusNodeClassFound(className);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PastedTextFocusNodeClassFound) && Intrinsics.m14858c(this.className, ((PastedTextFocusNodeClassFound) other).className);
        }

        public final String getClassName() {
            return this.className;
        }

        public int hashCode() {
            return this.className.hashCode();
        }

        public String toString() {
            return db0.m9160j("PastedTextFocusNodeClassFound(className=", this.className, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo$PastedTextFocusNodeClassNull;", "Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class PastedTextFocusNodeClassNull extends PastedTextFocusNodeInfo {
        public static final PastedTextFocusNodeClassNull INSTANCE = new PastedTextFocusNodeClassNull();

        private PastedTextFocusNodeClassNull() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PastedTextFocusNodeClassNull);
        }

        public int hashCode() {
            return -1650198720;
        }

        public String toString() {
            return "PastedTextFocusNodeClassNull";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo$PastedTextFocusNodeNotSampled;", "Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class PastedTextFocusNodeNotSampled extends PastedTextFocusNodeInfo {
        public static final PastedTextFocusNodeNotSampled INSTANCE = new PastedTextFocusNodeNotSampled();

        private PastedTextFocusNodeNotSampled() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PastedTextFocusNodeNotSampled);
        }

        public int hashCode() {
            return 1320836518;
        }

        public String toString() {
            return "PastedTextFocusNodeNotSampled";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo$PastedTextFocusNodeNull;", "Lcom/wispr/shared/analytics/PastedTextFocusNodeInfo;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class PastedTextFocusNodeNull extends PastedTextFocusNodeInfo {
        public static final PastedTextFocusNodeNull INSTANCE = new PastedTextFocusNodeNull();

        private PastedTextFocusNodeNull() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PastedTextFocusNodeNull);
        }

        public int hashCode() {
            return 1559618758;
        }

        public String toString() {
            return "PastedTextFocusNodeNull";
        }
    }

    public /* synthetic */ PastedTextFocusNodeInfo(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String toAnalyticsString() {
        if (this instanceof PastedTextFocusNodeClassFound) {
            return ((PastedTextFocusNodeClassFound) this).getClassName();
        }
        if (equals(PastedTextFocusNodeNull.INSTANCE)) {
            return "focus_node_null";
        }
        if (equals(PastedTextFocusNodeClassNull.INSTANCE)) {
            return "focus_node_class_null";
        }
        if (equals(PastedTextFindFocusThrewException.INSTANCE)) {
            return "find_focus_threw_exception";
        }
        if (equals(PastedTextFocusNodeNotSampled.INSTANCE)) {
            return "not_sampled";
        }
        ra0.m18540d();
        return null;
    }

    private PastedTextFocusNodeInfo() {
    }
}

// ===== FILE: com/wispr/shared/analytics/RecoverySurface.java =====
package com.wispr.shared.analytics;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/analytics/RecoverySurface;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "HEADS_UP_CHANNEL", "CARD", "TOAST", "NONE", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class RecoverySurface {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ RecoverySurface[] $VALUES;
    private final String key;
    public static final RecoverySurface HEADS_UP_CHANNEL = new RecoverySurface("HEADS_UP_CHANNEL", 0, "heads_up_channel");
    public static final RecoverySurface CARD = new RecoverySurface("CARD", 1, "card");
    public static final RecoverySurface TOAST = new RecoverySurface("TOAST", 2, "toast");
    public static final RecoverySurface NONE = new RecoverySurface("NONE", 3, "none");

    private static final /* synthetic */ RecoverySurface[] $values() {
        return new RecoverySurface[]{HEADS_UP_CHANNEL, CARD, TOAST, NONE};
    }

    static {
        RecoverySurface[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private RecoverySurface(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static RecoverySurface valueOf(String str) {
        return (RecoverySurface) Enum.valueOf(RecoverySurface.class, str);
    }

    public static RecoverySurface[] values() {
        return (RecoverySurface[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/shared/analytics/RemoteConfigKeys.java =====
package com.wispr.shared.analytics;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\bG\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bI¨\u0006J"}, m14736d2 = {"Lcom/wispr/shared/analytics/RemoteConfigKeys;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "LaunchConfigKey", "IsWisprFlowUser", "AttributionItems", "AndroidAttributionInlineOther", "AndroidOnboardingWorkQuestions", "DisableConnectivityManager", "AndroidContextAwareness", "AndroidOnboardingIntroPreLogin", "AndroidOnboardingTiyPttRevamp", "AndroidFiveMinWarning", "AndroidAudioBackendStorage", "AndroidHistoryTextUpload", "AndroidLocalDataRetention", "AndroidPipAccessibilityDelay", "AndroidDictationReliability", "AndroidSentryLogs", "AndroidAuthStorageSentryTelemetry", "AndroidAudioSharingTelemetry", "AndroidAuthSignalSentryTelemetry", "AndroidMicPermissionSheetTelemetry", "GrpcGeoProbing", "AndroidBubbleVisibilityWatchdog", "AndroidLoginCompleteSignInGate", "AndroidLoginCompleteFirstLoginProperty", "AndroidAccessibilityHealthMonitor", "AndroidAccessibilityColdStartRecovery", "AndroidPostUpdateRecovery", "AndroidAccessibilityRecoverySurfacing", "AndroidDictationJourneySentryTelemetry", "AndroidPasteTextSentryTelemetry", "AndroidBubbleVisibilityDaily", "AndroidTlsHandshakeTelemetry", "AndroidOnboardingBatteryScreen", "AndroidOnboardingLanguageSuggestions", "AndroidProactiveTokenRefresh", "AndroidBackgroundSessionResume", "AndroidDeferBillingInit", "AndroidA11yPaymentAppContext", "AndroidWorkOsEnabled", "AndroidWorkOsRenewal", "AndroidWorkOsPrimary", "AndroidWorkosCapableAuth", "AndroidMicrosoftWorkosPrimary", "AndroidWorkosMigratePrimary", "AndroidWorkosCustomAuthDomain", "AndroidAuthPreferChrome", "AndroidAuthTab", "AndroidTextInsertionV3", "AndroidTextInsertionImeReacquire", "AndroidTickTimeNudgeReadOnly", "AndroidDictationStartLatency", "AndroidDictationInstantStart", "AndroidDictationSignInGate", "IpAllowlistAndroidEnabled", "AndroidBootStartWhenA11yDisabled", "AndroidNotetakerAwarenessBanner", "AndroidLinkedInApps", "AndroidA11yGhostRecovery", "AndroidFlowRecoveryJob", "AndroidA11yGhostInAppUpdate", "AndroidGhostSentryTelemetry", "AndroidA11yBridgeParkUnbound", "AndroidInternalBillingPlansTest", "AndroidWeeklyLimitSimulation", "AndroidWordLimitDictationGate", "AndroidMonetization", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class RemoteConfigKeys {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ RemoteConfigKeys[] $VALUES;
    private final String key;
    public static final RemoteConfigKeys LaunchConfigKey = new RemoteConfigKeys("LaunchConfigKey", 0, "android_launch_remote_config");
    public static final RemoteConfigKeys IsWisprFlowUser = new RemoteConfigKeys("IsWisprFlowUser", 1, "is_wispr_flow_user");
    public static final RemoteConfigKeys AttributionItems = new RemoteConfigKeys("AttributionItems", 2, "attribution-items");
    public static final RemoteConfigKeys AndroidAttributionInlineOther = new RemoteConfigKeys("AndroidAttributionInlineOther", 3, "android-attribution-inline-other");
    public static final RemoteConfigKeys AndroidOnboardingWorkQuestions = new RemoteConfigKeys("AndroidOnboardingWorkQuestions", 4, "android_onboarding_work_questions");
    public static final RemoteConfigKeys DisableConnectivityManager = new RemoteConfigKeys("DisableConnectivityManager", 5, "android_disable_connectivity_manager");
    public static final RemoteConfigKeys AndroidContextAwareness = new RemoteConfigKeys("AndroidContextAwareness", 6, "android_context_awareness");
    public static final RemoteConfigKeys AndroidOnboardingIntroPreLogin = new RemoteConfigKeys("AndroidOnboardingIntroPreLogin", 7, "android_onboarding_intro_pre_login");
    public static final RemoteConfigKeys AndroidOnboardingTiyPttRevamp = new RemoteConfigKeys("AndroidOnboardingTiyPttRevamp", 8, "android_onboarding_tiy_PTT_revamp");
    public static final RemoteConfigKeys AndroidFiveMinWarning = new RemoteConfigKeys("AndroidFiveMinWarning", 9, "android_five_min_warning");
    public static final RemoteConfigKeys AndroidAudioBackendStorage = new RemoteConfigKeys("AndroidAudioBackendStorage", 10, "android_audio_backend_storage");
    public static final RemoteConfigKeys AndroidHistoryTextUpload = new RemoteConfigKeys("AndroidHistoryTextUpload", 11, "android_history_text_upload");
    public static final RemoteConfigKeys AndroidLocalDataRetention = new RemoteConfigKeys("AndroidLocalDataRetention", 12, "android_local_data_retention");
    public static final RemoteConfigKeys AndroidPipAccessibilityDelay = new RemoteConfigKeys("AndroidPipAccessibilityDelay", 13, "android_pip_accessibility_delay");
    public static final RemoteConfigKeys AndroidDictationReliability = new RemoteConfigKeys("AndroidDictationReliability", 14, "android_dictation_reliability");
    public static final RemoteConfigKeys AndroidSentryLogs = new RemoteConfigKeys("AndroidSentryLogs", 15, "android-sentry-logs");
    public static final RemoteConfigKeys AndroidAuthStorageSentryTelemetry = new RemoteConfigKeys("AndroidAuthStorageSentryTelemetry", 16, "android_auth_storage_sentry_telemetry");
    public static final RemoteConfigKeys AndroidAudioSharingTelemetry = new RemoteConfigKeys("AndroidAudioSharingTelemetry", 17, "android_audio_sharing_telemetry");
    public static final RemoteConfigKeys AndroidAuthSignalSentryTelemetry = new RemoteConfigKeys("AndroidAuthSignalSentryTelemetry", 18, "android_auth_signal_sentry_telemetry");
    public static final RemoteConfigKeys AndroidMicPermissionSheetTelemetry = new RemoteConfigKeys("AndroidMicPermissionSheetTelemetry", 19, "android_mic_permission_sheet_sentry_telemetry");
    public static final RemoteConfigKeys GrpcGeoProbing = new RemoteConfigKeys("GrpcGeoProbing", 20, "grpc-geo");
    public static final RemoteConfigKeys AndroidBubbleVisibilityWatchdog = new RemoteConfigKeys("AndroidBubbleVisibilityWatchdog", 21, "android_bubble_visibility_watchdog");
    public static final RemoteConfigKeys AndroidLoginCompleteSignInGate = new RemoteConfigKeys("AndroidLoginCompleteSignInGate", 22, "android_login_complete_sign_in_gate");
    public static final RemoteConfigKeys AndroidLoginCompleteFirstLoginProperty = new RemoteConfigKeys("AndroidLoginCompleteFirstLoginProperty", 23, "android_login_complete_first_login_property");
    public static final RemoteConfigKeys AndroidAccessibilityHealthMonitor = new RemoteConfigKeys("AndroidAccessibilityHealthMonitor", 24, "android_accessibility_health_monitor");
    public static final RemoteConfigKeys AndroidAccessibilityColdStartRecovery = new RemoteConfigKeys("AndroidAccessibilityColdStartRecovery", 25, "android_accessibility_cold_start_recovery");
    public static final RemoteConfigKeys AndroidPostUpdateRecovery = new RemoteConfigKeys("AndroidPostUpdateRecovery", 26, "android_post_update_recovery");
    public static final RemoteConfigKeys AndroidAccessibilityRecoverySurfacing = new RemoteConfigKeys("AndroidAccessibilityRecoverySurfacing", 27, "android_accessibility_recovery_surfacing");
    public static final RemoteConfigKeys AndroidDictationJourneySentryTelemetry = new RemoteConfigKeys("AndroidDictationJourneySentryTelemetry", 28, "android_dictation_journey_sentry_telemetry");
    public static final RemoteConfigKeys AndroidPasteTextSentryTelemetry = new RemoteConfigKeys("AndroidPasteTextSentryTelemetry", 29, "android_paste_text_sentry_telemetry");
    public static final RemoteConfigKeys AndroidBubbleVisibilityDaily = new RemoteConfigKeys("AndroidBubbleVisibilityDaily", 30, "android_bubble_visibility_daily");
    public static final RemoteConfigKeys AndroidTlsHandshakeTelemetry = new RemoteConfigKeys("AndroidTlsHandshakeTelemetry", 31, "android_tls_handshake_telemetry");
    public static final RemoteConfigKeys AndroidOnboardingBatteryScreen = new RemoteConfigKeys("AndroidOnboardingBatteryScreen", 32, "android_onboarding_battery_screen");
    public static final RemoteConfigKeys AndroidOnboardingLanguageSuggestions = new RemoteConfigKeys("AndroidOnboardingLanguageSuggestions", 33, "android_onboarding_language_suggestions");
    public static final RemoteConfigKeys AndroidProactiveTokenRefresh = new RemoteConfigKeys("AndroidProactiveTokenRefresh", 34, "android-proactive-token-refresh");
    public static final RemoteConfigKeys AndroidBackgroundSessionResume = new RemoteConfigKeys("AndroidBackgroundSessionResume", 35, "android_background_session_resume");
    public static final RemoteConfigKeys AndroidDeferBillingInit = new RemoteConfigKeys("AndroidDeferBillingInit", 36, "android_defer_billing_init");
    public static final RemoteConfigKeys AndroidA11yPaymentAppContext = new RemoteConfigKeys("AndroidA11yPaymentAppContext", 37, "android_a11y_payment_app_context");
    public static final RemoteConfigKeys AndroidWorkOsEnabled = new RemoteConfigKeys("AndroidWorkOsEnabled", 38, "android_work_os_enabled");
    public static final RemoteConfigKeys AndroidWorkOsRenewal = new RemoteConfigKeys("AndroidWorkOsRenewal", 39, "android_workos_renewal");
    public static final RemoteConfigKeys AndroidWorkOsPrimary = new RemoteConfigKeys("AndroidWorkOsPrimary", 40, "android_workos_primary");
    public static final RemoteConfigKeys AndroidWorkosCapableAuth = new RemoteConfigKeys("AndroidWorkosCapableAuth", 41, "android_workos_capable_auth");
    public static final RemoteConfigKeys AndroidMicrosoftWorkosPrimary = new RemoteConfigKeys("AndroidMicrosoftWorkosPrimary", 42, "android_microsoft_workos_primary");
    public static final RemoteConfigKeys AndroidWorkosMigratePrimary = new RemoteConfigKeys("AndroidWorkosMigratePrimary", 43, "android_workos_migrate_primary");
    public static final RemoteConfigKeys AndroidWorkosCustomAuthDomain = new RemoteConfigKeys("AndroidWorkosCustomAuthDomain", 44, "android_workos_custom_auth_domain");
    public static final RemoteConfigKeys AndroidAuthPreferChrome = new RemoteConfigKeys("AndroidAuthPreferChrome", 45, "android_auth_prefer_chrome");
    public static final RemoteConfigKeys AndroidAuthTab = new RemoteConfigKeys("AndroidAuthTab", 46, "android_auth_tab");
    public static final RemoteConfigKeys AndroidTextInsertionV3 = new RemoteConfigKeys("AndroidTextInsertionV3", 47, "android_text_insertion_v3");
    public static final RemoteConfigKeys AndroidTextInsertionImeReacquire = new RemoteConfigKeys("AndroidTextInsertionImeReacquire", 48, "android_text_insertion_ime_reacquire");
    public static final RemoteConfigKeys AndroidTickTimeNudgeReadOnly = new RemoteConfigKeys("AndroidTickTimeNudgeReadOnly", 49, "android_tick_time_nudge_read_only");
    public static final RemoteConfigKeys AndroidDictationStartLatency = new RemoteConfigKeys("AndroidDictationStartLatency", 50, "android_dictation_start_latency");
    public static final RemoteConfigKeys AndroidDictationInstantStart = new RemoteConfigKeys("AndroidDictationInstantStart", 51, "android_dictation_instant_start");
    public static final RemoteConfigKeys AndroidDictationSignInGate = new RemoteConfigKeys("AndroidDictationSignInGate", 52, "android_dictation_signin_gate");
    public static final RemoteConfigKeys IpAllowlistAndroidEnabled = new RemoteConfigKeys("IpAllowlistAndroidEnabled", 53, "ip-allowlist-android-enabled");
    public static final RemoteConfigKeys AndroidBootStartWhenA11yDisabled = new RemoteConfigKeys("AndroidBootStartWhenA11yDisabled", 54, "android_boot_start_when_a11y_disabled");
    public static final RemoteConfigKeys AndroidNotetakerAwarenessBanner = new RemoteConfigKeys("AndroidNotetakerAwarenessBanner", 55, "android-notetaker-awareness-settings-banner");
    public static final RemoteConfigKeys AndroidLinkedInApps = new RemoteConfigKeys("AndroidLinkedInApps", 56, "android-linkedin-apps");
    public static final RemoteConfigKeys AndroidA11yGhostRecovery = new RemoteConfigKeys("AndroidA11yGhostRecovery", 57, "android_a11y_ghost_recovery");
    public static final RemoteConfigKeys AndroidFlowRecoveryJob = new RemoteConfigKeys("AndroidFlowRecoveryJob", 58, "android_flow_recovery_job");
    public static final RemoteConfigKeys AndroidA11yGhostInAppUpdate = new RemoteConfigKeys("AndroidA11yGhostInAppUpdate", 59, "android_a11y_ghost_in_app_update");
    public static final RemoteConfigKeys AndroidGhostSentryTelemetry = new RemoteConfigKeys("AndroidGhostSentryTelemetry", 60, "android_ghost_sentry_telemetry");
    public static final RemoteConfigKeys AndroidA11yBridgeParkUnbound = new RemoteConfigKeys("AndroidA11yBridgeParkUnbound", 61, "android_a11y_bridge_park_unbound");
    public static final RemoteConfigKeys AndroidInternalBillingPlansTest = new RemoteConfigKeys("AndroidInternalBillingPlansTest", 62, "android_internal_billing_plans_test");
    public static final RemoteConfigKeys AndroidWeeklyLimitSimulation = new RemoteConfigKeys("AndroidWeeklyLimitSimulation", 63, "android_weekly_limit_simulation");
    public static final RemoteConfigKeys AndroidWordLimitDictationGate = new RemoteConfigKeys("AndroidWordLimitDictationGate", 64, "android_word_limit_dictation_gate");
    public static final RemoteConfigKeys AndroidMonetization = new RemoteConfigKeys("AndroidMonetization", 65, "android_monetization");

    private static final /* synthetic */ RemoteConfigKeys[] $values() {
        return new RemoteConfigKeys[]{LaunchConfigKey, IsWisprFlowUser, AttributionItems, AndroidAttributionInlineOther, AndroidOnboardingWorkQuestions, DisableConnectivityManager, AndroidContextAwareness, AndroidOnboardingIntroPreLogin, AndroidOnboardingTiyPttRevamp, AndroidFiveMinWarning, AndroidAudioBackendStorage, AndroidHistoryTextUpload, AndroidLocalDataRetention, AndroidPipAccessibilityDelay, AndroidDictationReliability, AndroidSentryLogs, AndroidAuthStorageSentryTelemetry, AndroidAudioSharingTelemetry, AndroidAuthSignalSentryTelemetry, AndroidMicPermissionSheetTelemetry, GrpcGeoProbing, AndroidBubbleVisibilityWatchdog, AndroidLoginCompleteSignInGate, AndroidLoginCompleteFirstLoginProperty, AndroidAccessibilityHealthMonitor, AndroidAccessibilityColdStartRecovery, AndroidPostUpdateRecovery, AndroidAccessibilityRecoverySurfacing, AndroidDictationJourneySentryTelemetry, AndroidPasteTextSentryTelemetry, AndroidBubbleVisibilityDaily, AndroidTlsHandshakeTelemetry, AndroidOnboardingBatteryScreen, AndroidOnboardingLanguageSuggestions, AndroidProactiveTokenRefresh, AndroidBackgroundSessionResume, AndroidDeferBillingInit, AndroidA11yPaymentAppContext, AndroidWorkOsEnabled, AndroidWorkOsRenewal, AndroidWorkOsPrimary, AndroidWorkosCapableAuth, AndroidMicrosoftWorkosPrimary, AndroidWorkosMigratePrimary, AndroidWorkosCustomAuthDomain, AndroidAuthPreferChrome, AndroidAuthTab, AndroidTextInsertionV3, AndroidTextInsertionImeReacquire, AndroidTickTimeNudgeReadOnly, AndroidDictationStartLatency, AndroidDictationInstantStart, AndroidDictationSignInGate, IpAllowlistAndroidEnabled, AndroidBootStartWhenA11yDisabled, AndroidNotetakerAwarenessBanner, AndroidLinkedInApps, AndroidA11yGhostRecovery, AndroidFlowRecoveryJob, AndroidA11yGhostInAppUpdate, AndroidGhostSentryTelemetry, AndroidA11yBridgeParkUnbound, AndroidInternalBillingPlansTest, AndroidWeeklyLimitSimulation, AndroidWordLimitDictationGate, AndroidMonetization};
    }

    static {
        RemoteConfigKeys[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private RemoteConfigKeys(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static RemoteConfigKeys valueOf(String str) {
        return (RemoteConfigKeys) Enum.valueOf(RemoteConfigKeys.class, str);
    }

    public static RemoteConfigKeys[] values() {
        return (RemoteConfigKeys[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/shared/analytics/TextVerificationStatus.java =====
package com.wispr.shared.analytics;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/shared/analytics/TextVerificationStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TEXT_FOUND", "TEXT_NOT_FOUND", "UNABLE_TO_RUN", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TextVerificationStatus {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ TextVerificationStatus[] $VALUES;
    public static final TextVerificationStatus TEXT_FOUND = new TextVerificationStatus("TEXT_FOUND", 0, "TEXT_FOUND");
    public static final TextVerificationStatus TEXT_NOT_FOUND = new TextVerificationStatus("TEXT_NOT_FOUND", 1, "TEXT_NOT_FOUND");
    public static final TextVerificationStatus UNABLE_TO_RUN = new TextVerificationStatus("UNABLE_TO_RUN", 2, "UNABLE_TO_RUN");
    private final String value;

    private static final /* synthetic */ TextVerificationStatus[] $values() {
        return new TextVerificationStatus[]{TEXT_FOUND, TEXT_NOT_FOUND, UNABLE_TO_RUN};
    }

    static {
        TextVerificationStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private TextVerificationStatus(String str, int i, String str2) {
        this.value = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static TextVerificationStatus valueOf(String str) {
        return (TextVerificationStatus) Enum.valueOf(TextVerificationStatus.class, str);
    }

    public static TextVerificationStatus[] values() {
        return (TextVerificationStatus[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
