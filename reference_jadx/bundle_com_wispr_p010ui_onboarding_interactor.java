
// ===== FILE: com/wispr/p010ui/onboarding/interactor/LanguageStepResult.java =====
package com.wispr.p010ui.onboarding.interactor;

import com.wispr.analytics.MultivariateArm;
import com.wispr.analytics.MultivariateArmResolverKt;
import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0016\u001a\u00020\u0017J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JI\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015Ê\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0002¨\u0006#"}, m14736d2 = {"Lcom/wispr/ui/onboarding/interactor/LanguageStepResult;", "", "selectedLanguageCodes", "", "", "suggestedLanguageCodes", "osCountryCode", "suggestionAddedCount", "", "languageSuggestionsArm", "Lcom/wispr/analytics/MultivariateArm;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;ILcom/wispr/analytics/MultivariateArm;)V", "getSelectedLanguageCodes", "()Ljava/util/List;", "getSuggestedLanguageCodes", "getOsCountryCode", "()Ljava/lang/String;", "getSuggestionAddedCount", "()I", "getLanguageSuggestionsArm", "()Lcom/wispr/analytics/MultivariateArm;", "toEvent", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingLanguageComplete;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LanguageStepResult {
    public static final int $stable = 0;
    private final MultivariateArm languageSuggestionsArm;
    private final String osCountryCode;
    private final List<String> selectedLanguageCodes;
    private final List<String> suggestedLanguageCodes;
    private final int suggestionAddedCount;

    public LanguageStepResult(List<String> list, List<String> list2, String str, int i, MultivariateArm multivariateArm) {
        list.getClass();
        list2.getClass();
        multivariateArm.getClass();
        this.selectedLanguageCodes = list;
        this.suggestedLanguageCodes = list2;
        this.osCountryCode = str;
        this.suggestionAddedCount = i;
        this.languageSuggestionsArm = multivariateArm;
    }

    public static /* synthetic */ LanguageStepResult copy$default(LanguageStepResult languageStepResult, List list, List list2, String str, int i, MultivariateArm multivariateArm, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = languageStepResult.selectedLanguageCodes;
        }
        if ((i2 & 2) != 0) {
            list2 = languageStepResult.suggestedLanguageCodes;
        }
        if ((i2 & 4) != 0) {
            str = languageStepResult.osCountryCode;
        }
        if ((i2 & 8) != 0) {
            i = languageStepResult.suggestionAddedCount;
        }
        if ((i2 & 16) != 0) {
            multivariateArm = languageStepResult.languageSuggestionsArm;
        }
        MultivariateArm multivariateArm2 = multivariateArm;
        String str2 = str;
        return languageStepResult.copy(list, list2, str2, i, multivariateArm2);
    }

    public final List<String> component1() {
        return this.selectedLanguageCodes;
    }

    public final List<String> component2() {
        return this.suggestedLanguageCodes;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOsCountryCode() {
        return this.osCountryCode;
    }

    /* renamed from: component4, reason: from getter */
    public final int getSuggestionAddedCount() {
        return this.suggestionAddedCount;
    }

    /* renamed from: component5, reason: from getter */
    public final MultivariateArm getLanguageSuggestionsArm() {
        return this.languageSuggestionsArm;
    }

    public final LanguageStepResult copy(List<String> selectedLanguageCodes, List<String> suggestedLanguageCodes, String osCountryCode, int suggestionAddedCount, MultivariateArm languageSuggestionsArm) {
        selectedLanguageCodes.getClass();
        suggestedLanguageCodes.getClass();
        languageSuggestionsArm.getClass();
        return new LanguageStepResult(selectedLanguageCodes, suggestedLanguageCodes, osCountryCode, suggestionAddedCount, languageSuggestionsArm);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanguageStepResult)) {
            return false;
        }
        LanguageStepResult languageStepResult = (LanguageStepResult) other;
        return Intrinsics.m14858c(this.selectedLanguageCodes, languageStepResult.selectedLanguageCodes) && Intrinsics.m14858c(this.suggestedLanguageCodes, languageStepResult.suggestedLanguageCodes) && Intrinsics.m14858c(this.osCountryCode, languageStepResult.osCountryCode) && this.suggestionAddedCount == languageStepResult.suggestionAddedCount && this.languageSuggestionsArm == languageStepResult.languageSuggestionsArm;
    }

    public final MultivariateArm getLanguageSuggestionsArm() {
        return this.languageSuggestionsArm;
    }

    public final String getOsCountryCode() {
        return this.osCountryCode;
    }

    public final List<String> getSelectedLanguageCodes() {
        return this.selectedLanguageCodes;
    }

    public final List<String> getSuggestedLanguageCodes() {
        return this.suggestedLanguageCodes;
    }

    public final int getSuggestionAddedCount() {
        return this.suggestionAddedCount;
    }

    public int hashCode() {
        int m20972d = xp5.m20972d(this.selectedLanguageCodes.hashCode() * 31, 31, this.suggestedLanguageCodes);
        String str = this.osCountryCode;
        return this.languageSuggestionsArm.hashCode() + sx2.m19169a(this.suggestionAddedCount, (m20972d + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingLanguageComplete toEvent() {
        return AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingLanguageComplete.INSTANCE.m6769of(this.selectedLanguageCodes, this.suggestedLanguageCodes, this.osCountryCode, this.suggestionAddedCount, MultivariateArmResolverKt.getArmTag(this.languageSuggestionsArm));
    }

    public String toString() {
        List<String> list = this.selectedLanguageCodes;
        List<String> list2 = this.suggestedLanguageCodes;
        String str = this.osCountryCode;
        int i = this.suggestionAddedCount;
        MultivariateArm multivariateArm = this.languageSuggestionsArm;
        StringBuilder sb = new StringBuilder("LanguageStepResult(selectedLanguageCodes=");
        sb.append(list);
        sb.append(", suggestedLanguageCodes=");
        sb.append(list2);
        sb.append(", osCountryCode=");
        xp5.m20987s(i, str, ", suggestionAddedCount=", ", languageSuggestionsArm=", sb);
        sb.append(multivariateArm);
        sb.append(")");
        return sb.toString();
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/LanguageStepSubmission.java =====
package com.wispr.p010ui.onboarding.interactor;

import com.wispr.shared.language.Language;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.xp5;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/ui/onboarding/interactor/LanguageStepSubmission;", "", "selectedLanguages", "", "Lcom/wispr/shared/language/Language;", "suggestedLanguageCodes", "", "suggestionAddedCount", "", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "getSelectedLanguages", "()Ljava/util/List;", "getSuggestedLanguageCodes", "getSuggestionAddedCount", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LanguageStepSubmission {
    public static final int $stable = 0;
    private final List<Language> selectedLanguages;
    private final List<String> suggestedLanguageCodes;
    private final int suggestionAddedCount;

    public LanguageStepSubmission(List<Language> list, List<String> list2, int i) {
        list.getClass();
        list2.getClass();
        this.selectedLanguages = list;
        this.suggestedLanguageCodes = list2;
        this.suggestionAddedCount = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LanguageStepSubmission copy$default(LanguageStepSubmission languageStepSubmission, List list, List list2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = languageStepSubmission.selectedLanguages;
        }
        if ((i2 & 2) != 0) {
            list2 = languageStepSubmission.suggestedLanguageCodes;
        }
        if ((i2 & 4) != 0) {
            i = languageStepSubmission.suggestionAddedCount;
        }
        return languageStepSubmission.copy(list, list2, i);
    }

    public final List<Language> component1() {
        return this.selectedLanguages;
    }

    public final List<String> component2() {
        return this.suggestedLanguageCodes;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSuggestionAddedCount() {
        return this.suggestionAddedCount;
    }

    public final LanguageStepSubmission copy(List<Language> selectedLanguages, List<String> suggestedLanguageCodes, int suggestionAddedCount) {
        selectedLanguages.getClass();
        suggestedLanguageCodes.getClass();
        return new LanguageStepSubmission(selectedLanguages, suggestedLanguageCodes, suggestionAddedCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanguageStepSubmission)) {
            return false;
        }
        LanguageStepSubmission languageStepSubmission = (LanguageStepSubmission) other;
        return Intrinsics.m14858c(this.selectedLanguages, languageStepSubmission.selectedLanguages) && Intrinsics.m14858c(this.suggestedLanguageCodes, languageStepSubmission.suggestedLanguageCodes) && this.suggestionAddedCount == languageStepSubmission.suggestionAddedCount;
    }

    public final List<Language> getSelectedLanguages() {
        return this.selectedLanguages;
    }

    public final List<String> getSuggestedLanguageCodes() {
        return this.suggestedLanguageCodes;
    }

    public final int getSuggestionAddedCount() {
        return this.suggestionAddedCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.suggestionAddedCount) + xp5.m20972d(this.selectedLanguages.hashCode() * 31, 31, this.suggestedLanguageCodes);
    }

    public String toString() {
        List<Language> list = this.selectedLanguages;
        List<String> list2 = this.suggestedLanguageCodes;
        int i = this.suggestionAddedCount;
        StringBuilder sb = new StringBuilder("LanguageStepSubmission(selectedLanguages=");
        sb.append(list);
        sb.append(", suggestedLanguageCodes=");
        sb.append(list2);
        sb.append(", suggestionAddedCount=");
        return db0.m9163m(sb, i, ")");
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$TiyExposureResolution$Excluded.java =====
package com.wispr.p010ui.onboarding.interactor;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.n74;

@Metadata(m14735d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\u0007J\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, m14736d2 = {"com/wispr/ui/onboarding/interactor/OnboardingInteractor$TiyExposureResolution$Excluded", "Ln74;", "", "reason", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "Lcom/wispr/ui/onboarding/interactor/OnboardingInteractor$TiyExposureResolution$Excluded;", "copy", "(Ljava/lang/String;)Lcom/wispr/ui/onboarding/interactor/OnboardingInteractor$TiyExposureResolution$Excluded;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getReason", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class OnboardingInteractor$TiyExposureResolution$Excluded implements n74 {
    public static final int $stable = 0;
    private final String reason;

    public OnboardingInteractor$TiyExposureResolution$Excluded(String str) {
        str.getClass();
        this.reason = str;
    }

    public static /* synthetic */ OnboardingInteractor$TiyExposureResolution$Excluded copy$default(OnboardingInteractor$TiyExposureResolution$Excluded onboardingInteractor$TiyExposureResolution$Excluded, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onboardingInteractor$TiyExposureResolution$Excluded.reason;
        }
        return onboardingInteractor$TiyExposureResolution$Excluded.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final OnboardingInteractor$TiyExposureResolution$Excluded copy(String reason) {
        reason.getClass();
        return new OnboardingInteractor$TiyExposureResolution$Excluded(reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OnboardingInteractor$TiyExposureResolution$Excluded) && Intrinsics.m14858c(this.reason, ((OnboardingInteractor$TiyExposureResolution$Excluded) other).reason);
    }

    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        return this.reason.hashCode();
    }

    public String toString() {
        return db0.m9160j("Excluded(reason=", this.reason, ")");
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$TiyExposureResolution$Exposed.java =====
package com.wispr.p010ui.onboarding.interactor;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.n74;

@Metadata(m14735d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\u0007J\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, m14736d2 = {"com/wispr/ui/onboarding/interactor/OnboardingInteractor$TiyExposureResolution$Exposed", "Ln74;", "", "variant", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "Lcom/wispr/ui/onboarding/interactor/OnboardingInteractor$TiyExposureResolution$Exposed;", "copy", "(Ljava/lang/String;)Lcom/wispr/ui/onboarding/interactor/OnboardingInteractor$TiyExposureResolution$Exposed;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVariant", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class OnboardingInteractor$TiyExposureResolution$Exposed implements n74 {
    public static final int $stable = 0;
    private final String variant;

    public OnboardingInteractor$TiyExposureResolution$Exposed(String str) {
        str.getClass();
        this.variant = str;
    }

    public static /* synthetic */ OnboardingInteractor$TiyExposureResolution$Exposed copy$default(OnboardingInteractor$TiyExposureResolution$Exposed onboardingInteractor$TiyExposureResolution$Exposed, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onboardingInteractor$TiyExposureResolution$Exposed.variant;
        }
        return onboardingInteractor$TiyExposureResolution$Exposed.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    public final OnboardingInteractor$TiyExposureResolution$Exposed copy(String variant) {
        variant.getClass();
        return new OnboardingInteractor$TiyExposureResolution$Exposed(variant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OnboardingInteractor$TiyExposureResolution$Exposed) && Intrinsics.m14858c(this.variant, ((OnboardingInteractor$TiyExposureResolution$Exposed) other).variant);
    }

    public final String getVariant() {
        return this.variant;
    }

    public int hashCode() {
        return this.variant.hashCode();
    }

    public String toString() {
        return db0.m9160j("Exposed(variant=", this.variant, ")");
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$awaitFreshFlags$1.java =====
package com.wispr.p010ui.onboarding.interactor;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor", m19201f = "OnboardingInteractor.kt", m19202l = {114}, m19203m = "awaitFreshFlags", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingInteractor$awaitFreshFlags$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f14592d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingInteractor f14593e;

    /* renamed from: i */
    public int f14594i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingInteractor$awaitFreshFlags$1(OnboardingInteractor onboardingInteractor, nv0 nv0Var) {
        super(nv0Var);
        this.f14593e = onboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object awaitFreshFlags;
        this.f14592d = obj;
        this.f14594i |= Integer.MIN_VALUE;
        awaitFreshFlags = this.f14593e.awaitFreshFlags(this);
        return awaitFreshFlags;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$awaitFreshFlags$2.java =====
package com.wispr.p010ui.onboarding.interactor;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.FeatureFlagsState;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor$awaitFreshFlags$2", m19201f = "OnboardingInteractor.kt", m19202l = {115}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingInteractor$awaitFreshFlags$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Integer>, Object> {

    /* renamed from: d */
    public int f14595d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingInteractor f14596e;

    @Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor$awaitFreshFlags$2$1", m19201f = "OnboardingInteractor.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.interactor.OnboardingInteractor$awaitFreshFlags$2$1 */
    final class C21461 extends SuspendLambda implements Function2<Integer, nv0<? super Boolean>, Object> {

        /* renamed from: d */
        public final /* synthetic */ OnboardingInteractor f14597d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21461(OnboardingInteractor onboardingInteractor, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14597d = onboardingInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C21461(this.f14597d, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21461) create(Integer.valueOf(((Number) obj).intValue()), (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AnalyticsInteractor analyticsInteractor;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            FeatureFlagsState featureFlagsState = FeatureFlagsState.INSTANCE;
            analyticsInteractor = this.f14597d.analyticsInteractor;
            return Boolean.valueOf(featureFlagsState.isFresh(analyticsInteractor.distinctId()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingInteractor$awaitFreshFlags$2(OnboardingInteractor onboardingInteractor, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14596e = onboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingInteractor$awaitFreshFlags$2(this.f14596e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingInteractor$awaitFreshFlags$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14595d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        StateFlow<Integer> loadSignal = FeatureFlagsState.INSTANCE.getLoadSignal();
        C21461 c21461 = new C21461(this.f14596e, null);
        this.f14595d = 1;
        Object m15477t = FlowKt.m15477t(loadSignal, c21461, this);
        return m15477t == coroutineSingletons ? coroutineSingletons : m15477t;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$awaitLanguageSuggestionsArm$1.java =====
package com.wispr.p010ui.onboarding.interactor;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor", m19201f = "OnboardingInteractor.kt", m19202l = {514}, m19203m = "awaitLanguageSuggestionsArm", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingInteractor$awaitLanguageSuggestionsArm$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f14598d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingInteractor f14599e;

    /* renamed from: i */
    public int f14600i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingInteractor$awaitLanguageSuggestionsArm$1(OnboardingInteractor onboardingInteractor, nv0 nv0Var) {
        super(nv0Var);
        this.f14599e = onboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14598d = obj;
        this.f14600i |= Integer.MIN_VALUE;
        return this.f14599e.awaitLanguageSuggestionsArm(this);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$awaitSavedWorkAnswers$1.java =====
package com.wispr.p010ui.onboarding.interactor;

import com.wispr.p010ui.onboarding.OnboardingStep;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor", m19201f = "OnboardingInteractor.kt", m19202l = {322}, m19203m = "awaitSavedWorkAnswers", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingInteractor$awaitSavedWorkAnswers$1 extends ContinuationImpl {

    /* renamed from: d */
    public OnboardingStep f14601d;

    /* renamed from: e */
    public /* synthetic */ Object f14602e;

    /* renamed from: i */
    public final /* synthetic */ OnboardingInteractor f14603i;

    /* renamed from: v */
    public int f14604v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingInteractor$awaitSavedWorkAnswers$1(OnboardingInteractor onboardingInteractor, nv0 nv0Var) {
        super(nv0Var);
        this.f14603i = onboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object awaitSavedWorkAnswers;
        this.f14602e = obj;
        this.f14604v |= Integer.MIN_VALUE;
        awaitSavedWorkAnswers = this.f14603i.awaitSavedWorkAnswers(null, this);
        return awaitSavedWorkAnswers;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$awaitSavedWorkAnswers$2.java =====
package com.wispr.p010ui.onboarding.interactor;

import com.wispr.data.onboarding.OnboardingAnswersRepository;
import java.util.Map;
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

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor$awaitSavedWorkAnswers$2", m19201f = "OnboardingInteractor.kt", m19202l = {322}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingInteractor$awaitSavedWorkAnswers$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Map<String, ? extends String>>, Object> {

    /* renamed from: d */
    public int f14605d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingInteractor f14606e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingInteractor$awaitSavedWorkAnswers$2(OnboardingInteractor onboardingInteractor, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14606e = onboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingInteractor$awaitSavedWorkAnswers$2(this.f14606e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingInteractor$awaitSavedWorkAnswers$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OnboardingAnswersRepository onboardingAnswersRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14605d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        onboardingAnswersRepository = this.f14606e.onboardingAnswersRepository;
        this.f14605d = 1;
        Object fetchSavedAnswers = onboardingAnswersRepository.fetchSavedAnswers(this);
        return fetchSavedAnswers == coroutineSingletons ? coroutineSingletons : fetchSavedAnswers;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$nextStep$1.java =====
package com.wispr.p010ui.onboarding.interactor;

import com.wispr.p010ui.onboarding.OnboardingStep;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor", m19201f = "OnboardingInteractor.kt", m19202l = {250, 264}, m19203m = "nextStep", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingInteractor$nextStep$1 extends ContinuationImpl {

    /* renamed from: A */
    public final /* synthetic */ OnboardingInteractor f14607A;

    /* renamed from: B */
    public int f14608B;

    /* renamed from: d */
    public List f14609d;

    /* renamed from: e */
    public Boolean f14610e;

    /* renamed from: i */
    public LanguageStepResult f14611i;

    /* renamed from: v */
    public OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep f14612v;

    /* renamed from: w */
    public /* synthetic */ Object f14613w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingInteractor$nextStep$1(OnboardingInteractor onboardingInteractor, nv0 nv0Var) {
        super(nv0Var);
        this.f14607A = onboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14613w = obj;
        this.f14608B |= Integer.MIN_VALUE;
        return this.f14607A.nextStep(null, null, null, this);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$onOnboardingEntered$1.java =====
package com.wispr.p010ui.onboarding.interactor;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor", m19201f = "OnboardingInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_JAVANESE_VALUE}, m19203m = "onOnboardingEntered", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingInteractor$onOnboardingEntered$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f14614d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingInteractor f14615e;

    /* renamed from: i */
    public int f14616i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingInteractor$onOnboardingEntered$1(OnboardingInteractor onboardingInteractor, nv0 nv0Var) {
        super(nv0Var);
        this.f14615e = onboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14614d = obj;
        this.f14616i |= Integer.MIN_VALUE;
        return this.f14615e.onOnboardingEntered(this);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$performStepTransition$1.java =====
package com.wispr.p010ui.onboarding.interactor;

import com.wispr.p010ui.onboarding.OnboardingStep;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor", m19201f = "OnboardingInteractor.kt", m19202l = {420}, m19203m = "performStepTransition", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingInteractor$performStepTransition$1 extends ContinuationImpl {

    /* renamed from: A */
    public /* synthetic */ Object f14617A;

    /* renamed from: B */
    public final /* synthetic */ OnboardingInteractor f14618B;

    /* renamed from: L */
    public int f14619L;

    /* renamed from: d */
    public OnboardingStep f14620d;

    /* renamed from: e */
    public List f14621e;

    /* renamed from: i */
    public LanguageStepResult f14622i;

    /* renamed from: v */
    public OnboardingStep f14623v;

    /* renamed from: w */
    public boolean f14624w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingInteractor$performStepTransition$1(OnboardingInteractor onboardingInteractor, nv0 nv0Var) {
        super(nv0Var);
        this.f14618B = onboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object performStepTransition;
        this.f14617A = obj;
        this.f14619L |= Integer.MIN_VALUE;
        performStepTransition = this.f14618B.performStepTransition(null, null, false, null, this);
        return performStepTransition;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$prefetchSavedWorkAnswers$1.java =====
package com.wispr.p010ui.onboarding.interactor;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor", m19201f = "OnboardingInteractor.kt", m19202l = {346, 348}, m19203m = "prefetchSavedWorkAnswers", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingInteractor$prefetchSavedWorkAnswers$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f14625d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingInteractor f14626e;

    /* renamed from: i */
    public int f14627i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingInteractor$prefetchSavedWorkAnswers$1(OnboardingInteractor onboardingInteractor, nv0 nv0Var) {
        super(nv0Var);
        this.f14626e = onboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14625d = obj;
        this.f14627i |= Integer.MIN_VALUE;
        return this.f14626e.prefetchSavedWorkAnswers(this);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$special$$inlined$filter$1.java =====
package com.wispr.p010ui.onboarding.interactor;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lnv0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingInteractor$special$$inlined$filter$1 implements Flow<InterfaceC3808vu> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor$special$$inlined$filter$1", m19201f = "OnboardingInteractor.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.interactor.OnboardingInteractor$special$$inlined$filter$1$1 */
    public static final class C21421 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C21421(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardingInteractor$special$$inlined$filter$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.onboarding.interactor.OnboardingInteractor$special$$inlined$filter$1$2 */
    public static final class C21432<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor$special$$inlined$filter$1$2", m19201f = "OnboardingInteractor.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.onboarding.interactor.OnboardingInteractor$special$$inlined$filter$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(nv0 nv0Var) {
                super(nv0Var);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return C21432.this.emit(null, this);
            }
        }

        public C21432(FlowCollector flowCollector) {
            this.$this_unsafeFlow = flowCollector;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, nv0 nv0Var) {
            AnonymousClass1 anonymousClass1;
            int i;
            if (nv0Var instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) nv0Var;
                int i2 = anonymousClass1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = anonymousClass1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = anonymousClass1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (((InterfaceC3808vu) obj) instanceof InterfaceC3808vu.a) {
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj2);
                    }
                    return Unit.f27308a;
                }
            }
            anonymousClass1 = new AnonymousClass1(nv0Var);
            Object obj22 = anonymousClass1.result;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
            i = anonymousClass1.label;
            if (i != 0) {
            }
            return Unit.f27308a;
        }
    }

    public OnboardingInteractor$special$$inlined$filter$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C21421 c21421;
        int i;
        if (nv0Var instanceof C21421) {
            c21421 = (C21421) nv0Var;
            int i2 = c21421.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c21421.label = i2 - Integer.MIN_VALUE;
                Object obj = c21421.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c21421.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C21432 c21432 = new C21432(flowCollector);
                    c21421.L$0 = null;
                    c21421.L$1 = null;
                    c21421.L$2 = null;
                    c21421.label = 1;
                    if (flow.collect(c21432, c21421) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                return Unit.f27308a;
            }
        }
        c21421 = new C21421(nv0Var);
        Object obj2 = c21421.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c21421.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor$special$$inlined$mapNotNull$1.java =====
package com.wispr.p010ui.onboarding.interactor;

import com.wispr.auth.AuthenticatorRepository;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lnv0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingInteractor$special$$inlined$mapNotNull$1 implements Flow<String> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;
    final /* synthetic */ OnboardingInteractor this$0;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor$special$$inlined$mapNotNull$1", m19201f = "OnboardingInteractor.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.interactor.OnboardingInteractor$special$$inlined$mapNotNull$1$1 */
    public static final class C21441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C21441(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardingInteractor$special$$inlined$mapNotNull$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.onboarding.interactor.OnboardingInteractor$special$$inlined$mapNotNull$1$2 */
    public static final class C21452<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;
        final /* synthetic */ OnboardingInteractor this$0;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.onboarding.interactor.OnboardingInteractor$special$$inlined$mapNotNull$1$2", m19201f = "OnboardingInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_ESTONIAN_VALUE}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.onboarding.interactor.OnboardingInteractor$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(nv0 nv0Var) {
                super(nv0Var);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return C21452.this.emit(null, this);
            }
        }

        public C21452(FlowCollector flowCollector, OnboardingInteractor onboardingInteractor) {
            this.$this_unsafeFlow = flowCollector;
            this.this$0 = onboardingInteractor;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, nv0 nv0Var) {
            AnonymousClass1 anonymousClass1;
            int i;
            AuthenticatorRepository authenticatorRepository;
            if (nv0Var instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) nv0Var;
                int i2 = anonymousClass1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = anonymousClass1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = anonymousClass1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        authenticatorRepository = this.this$0.authenticatorRepository;
                        String m5142q0 = authenticatorRepository.m5142q0();
                        if (m5142q0 != null) {
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(m5142q0, anonymousClass1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj2);
                    }
                    return Unit.f27308a;
                }
            }
            anonymousClass1 = new AnonymousClass1(nv0Var);
            Object obj22 = anonymousClass1.result;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
            i = anonymousClass1.label;
            if (i != 0) {
            }
            return Unit.f27308a;
        }
    }

    public OnboardingInteractor$special$$inlined$mapNotNull$1(Flow flow, OnboardingInteractor onboardingInteractor) {
        this.$this_unsafeTransform$inlined = flow;
        this.this$0 = onboardingInteractor;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C21441 c21441;
        int i;
        if (nv0Var instanceof C21441) {
            c21441 = (C21441) nv0Var;
            int i2 = c21441.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c21441.label = i2 - Integer.MIN_VALUE;
                Object obj = c21441.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c21441.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C21452 c21452 = new C21452(flowCollector, this.this$0);
                    c21441.L$0 = null;
                    c21441.L$1 = null;
                    c21441.L$2 = null;
                    c21441.label = 1;
                    if (flow.collect(c21452, c21441) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                return Unit.f27308a;
            }
        }
        c21441 = new C21441(nv0Var);
        Object obj2 = c21441.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c21441.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor.java =====
package com.wispr.p010ui.onboarding.interactor;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.FeatureFlagsState;
import com.wispr.analytics.MultivariateArm;
import com.wispr.analytics.MultivariateArmResolver;
import com.wispr.analytics.MultivariateArmResolverKt;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.attribution.AttributionItem;
import com.wispr.data.onboarding.OnboardingAnswersRepository;
import com.wispr.data.preferences.UserPreferencesRepository;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.order.LatchingOnboardingStepOrder;
import com.wispr.p010ui.onboarding.order.OnboardingStepContext;
import com.wispr.p010ui.onboarding.order.OnboardingTiyPttRevampStepOrder;
import com.wispr.p010ui.onboarding.repository.OnboardingRepository;
import com.wispr.p010ui.onboarding.work.PendingWorkQuestions;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.analytics.RemoteConfigKeys;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.transcription.TranscribeRepository;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.collections.C3248c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000.AbstractC2387g;
import p000.b44;
import p000.f35;
import p000.m74;
import p000.n74;
import p000.nv0;
import p000.ra0;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u009f\u00012\u00020\u0001:\u0005h \u0001¡\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ:\u0010$\u001a\u00020\u00152\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0086@¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b&\u0010\u0017J\u001b\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010'¢\u0006\u0004\b(\u0010)J$\u0010+\u001a\u00020\u00122\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0'H\u0086@¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\u00152\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00010'¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u00152\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00010'¢\u0006\u0004\b0\u0010/J\r\u00101\u001a\u00020\u0015¢\u0006\u0004\b1\u00102J4\u00104\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\b\b\u0002\u00103\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b4\u00105J\u001d\u00108\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u0012¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0015¢\u0006\u0004\b:\u00102J!\u0010;\u001a\u00020\u00152\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00010'¢\u0006\u0004\b;\u0010/J\u0015\u0010=\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010\u001e¢\u0006\u0004\b=\u0010>J\r\u0010@\u001a\u00020?¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\u00152\u0006\u0010B\u001a\u00020?¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010\u001e¢\u0006\u0004\bE\u0010>J\u0015\u0010G\u001a\u00020\u00152\u0006\u0010F\u001a\u00020\u001f¢\u0006\u0004\bG\u0010HJ\u001d\u0010J\u001a\u00020\u00152\u0006\u0010F\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020\u001f¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020?¢\u0006\u0004\bL\u0010AJ\u0010\u0010M\u001a\u00020?H\u0086@¢\u0006\u0004\bM\u0010\u0017J\u0015\u0010N\u001a\u00020\u00152\u0006\u0010B\u001a\u00020?¢\u0006\u0004\bN\u0010DJ\r\u0010O\u001a\u00020\u0015¢\u0006\u0004\bO\u00102J/\u0010U\u001a\u00020\u00152\u0006\u0010P\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020\u00122\u0006\u0010S\u001a\u00020R2\b\u0010T\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bW\u0010XJ\u0015\u0010Z\u001a\u00020\u00152\u0006\u0010Y\u001a\u00020\u001f¢\u0006\u0004\bZ\u0010HJ%\u0010\\\u001a\u00020\u00152\u0006\u0010Y\u001a\u00020\u001f2\u0006\u0010F\u001a\u00020\u001f2\u0006\u0010[\u001a\u00020\u001f¢\u0006\u0004\b\\\u0010]J\u0010\u0010^\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b^\u0010\u0017J\u0017\u0010a\u001a\u00020\u00152\u0006\u0010`\u001a\u00020_H\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u0015H\u0002¢\u0006\u0004\bc\u00102J\u0017\u0010e\u001a\u00020\u00152\u0006\u0010d\u001a\u00020\u001fH\u0002¢\u0006\u0004\be\u0010HJ\u0017\u0010f\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bf\u0010gJ\u000f\u0010i\u001a\u00020hH\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020hH\u0002¢\u0006\u0004\bk\u0010jJ#\u0010o\u001a\u00020n2\u0006\u0010l\u001a\u00020\u00182\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010r\u001a\u00020qH\u0002¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020qH\u0002¢\u0006\u0004\bt\u0010sJ\u0018\u0010v\u001a\u00020\u00122\u0006\u0010u\u001a\u00020\u0018H\u0082@¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020?H\u0002¢\u0006\u0004\bx\u0010AJ@\u0010y\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00182\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\b\b\u0002\u00103\u001a\u00020\u00122\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0082@¢\u0006\u0004\by\u0010zJ\u0017\u0010{\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b{\u0010gR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010|R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010}R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010~R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u007fR\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0080\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0081\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0088\u0001R\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0085\u0001R \u0010\u008e\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010q0\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001b\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0017\u0010\u0092\u0001\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001b\u0010\u0094\u0001\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0088\u0001R\u001b\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0097\u00018F¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001b\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0\u009b\u00018F¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006¢\u0001"}, m14736d2 = {"Lcom/wispr/ui/onboarding/interactor/OnboardingInteractor;", "", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lcom/wispr/ui/onboarding/repository/OnboardingRepository;", "onboardingRepository", "Lcom/wispr/ui/onboarding/order/LatchingOnboardingStepOrder;", "onboardingStepOrder", "Lcom/wispr/data/preferences/UserPreferencesRepository;", "userPreferencesRepository", "Lcom/wispr/transcription/TranscribeRepository;", "transcribeRepository", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/data/onboarding/OnboardingAnswersRepository;", "onboardingAnswersRepository", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;Lcom/wispr/ui/onboarding/repository/OnboardingRepository;Lcom/wispr/ui/onboarding/order/LatchingOnboardingStepOrder;Lcom/wispr/data/preferences/UserPreferencesRepository;Lcom/wispr/transcription/TranscribeRepository;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/data/onboarding/OnboardingAnswersRepository;)V", "", "isTiyPttRevampArm", "()Z", "", "onOnboardingEntered", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "step", "", WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, "getProgressForStep", "(Lcom/wispr/ui/onboarding/OnboardingStep;F)F", "", "", "recordedNotificationCTAs", "hasAttributionItems", "Lcom/wispr/ui/onboarding/interactor/LanguageStepResult;", "languageSelection", "nextStep", "(Ljava/util/List;Ljava/lang/Boolean;Lcom/wispr/ui/onboarding/interactor/LanguageStepResult;Lnv0;)Ljava/lang/Object;", "prefetchSavedWorkAnswers", "", "savedWorkAnswers", "()Ljava/util/Map;", "answers", "submitWorkAnswers", "(Ljava/util/Map;Lnv0;)Ljava/lang/Object;", DiagnosticsEntry.PROPERTIES_KEY, "captureAboutYourselfComplete", "(Ljava/util/Map;)V", "captureWorkEnvironmentComplete", "resetWorkQuestions", "()V", "emitPrevStepEvent", "goToStep", "(Lcom/wispr/ui/onboarding/OnboardingStep;Ljava/util/List;ZLnv0;)Ljava/lang/Object;", PreferenceKeys.KEY_HELP_US_IMPROVE_ON, PreferenceKeys.KEY_PRIVACY_MODE_ON, "setPrivacyPreferences", "(ZZ)V", "trackAccessibilityShortcutError", "captureAttributionComplete", "Lcom/wispr/data/attribution/AttributionItem;", "getAttributionItems", "()Ljava/util/List;", "Lcom/wispr/analytics/MultivariateArm;", "attributionInlineOtherArm", "()Lcom/wispr/analytics/MultivariateArm;", AuthSignalTelemetry.C1705a.ARM, "exposeAttributionInlineOther", "(Lcom/wispr/analytics/MultivariateArm;)V", "getInlineAttributionItems", "manufacturer", "captureBatteryMonitorStarted", "(Ljava/lang/String;)V", "reason", "captureBatteryMonitorStopped", "(Ljava/lang/String;Ljava/lang/String;)V", "languageSuggestionsArmForRender", "awaitLanguageSuggestionsArm", "exposeLanguageSuggestionsArm", "resetLanguageSuggestionsExposure", "languageCode", "isSelected", "Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$Source;", "source", "osCountryCode", "captureLanguageSelectionChanged", "(Ljava/lang/String;ZLcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$Source;Ljava/lang/String;)V", "batteryScreenVariantForRender", "()Ljava/lang/String;", "variant", "exposeBatteryScreenVariant", "brand", "captureBatteryScreenVariantAssigned", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "awaitFreshFlags", "Lcom/wispr/ui/onboarding/interactor/OnboardingInteractor$LatchTrigger;", "trigger", "latchAndMaybeReseed", "(Lcom/wispr/ui/onboarding/interactor/OnboardingInteractor$LatchTrigger;)V", "forceLatchOnFirstTransition", "triggerLabel", "onArmLatched", "maybeCaptureTiyExposure", "(Lcom/wispr/ui/onboarding/OnboardingStep;)V", "Ln74;", "resolveTiyExposure", "()Ln74;", "computeTiyExposure", "currentStep", "hasAttributionItemsOverride", "Lcom/wispr/ui/onboarding/order/OnboardingStepContext;", "buildStepContext", "(Lcom/wispr/ui/onboarding/OnboardingStep;Ljava/lang/Boolean;)Lcom/wispr/ui/onboarding/order/OnboardingStepContext;", "Lcom/wispr/ui/onboarding/work/PendingWorkQuestions;", "undecidedWorkQuestions", "()Lcom/wispr/ui/onboarding/work/PendingWorkQuestions;", "pendingWorkQuestions", "from", "awaitSavedWorkAnswers", "(Lcom/wispr/ui/onboarding/OnboardingStep;Lnv0;)Ljava/lang/Object;", "resolveWorkQuestionsArm", "performStepTransition", "(Lcom/wispr/ui/onboarding/OnboardingStep;Ljava/util/List;ZLcom/wispr/ui/onboarding/interactor/LanguageStepResult;Lnv0;)Ljava/lang/Object;", "syncTiyDictationLanguageDefault", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lcom/wispr/ui/onboarding/repository/OnboardingRepository;", "Lcom/wispr/ui/onboarding/order/LatchingOnboardingStepOrder;", "Lcom/wispr/data/preferences/UserPreferencesRepository;", "Lcom/wispr/transcription/TranscribeRepository;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lcom/wispr/data/onboarding/OnboardingAnswersRepository;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasCapturedTiyExposure", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/wispr/analytics/MultivariateArmResolver;", "languageSuggestionsResolver", "Lcom/wispr/analytics/MultivariateArmResolver;", "workQuestionsResolver", "workQuestionsArm", "Lcom/wispr/analytics/MultivariateArm;", "awaitingSavedWorkAnswers", "Ljava/util/concurrent/atomic/AtomicReference;", "workQuestionsDecision", "Ljava/util/concurrent/atomic/AtomicReference;", "latchedTiyVariantRaw", "Ljava/lang/String;", "tiyExposureLock", "Ljava/lang/Object;", "tiyExposureResolution", "Ln74;", "attributionInlineOtherResolver", "Lkotlinx/coroutines/flow/StateFlow;", "getOnboardingStepStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "onboardingStepStateFlow", "Lkotlinx/coroutines/flow/Flow;", "getSignedInAccounts", "()Lkotlinx/coroutines/flow/Flow;", "signedInAccounts", "Companion", "LatchTrigger", "m74", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingInteractor {
    public static final int $stable = 8;

    @Deprecated
    public static final String EXCLUSION_ARM_DISAGREEMENT = "arm_disagreement";

    @Deprecated
    public static final String EXCLUSION_NULL_LATCH_READ = "null_latch_read";

    @Deprecated
    public static final long FLAGS_LOAD_LATCH_TIMEOUT_MS = 10000;

    @Deprecated
    public static final long SAVED_ANSWERS_WAIT_MS = 2000;

    @Deprecated
    public static final String VARIANT_CONTROL = "control";

    @Deprecated
    public static final String VARIANT_TEST = "test";
    private final AnalyticsInteractor analyticsInteractor;
    private final MultivariateArmResolver attributionInlineOtherResolver;
    private final AuthenticatorRepository authenticatorRepository;
    private final AtomicBoolean awaitingSavedWorkAnswers;
    private final AtomicBoolean hasCapturedTiyExposure;
    private final MultivariateArmResolver languageSuggestionsResolver;
    private volatile String latchedTiyVariantRaw;
    private final OnboardingAnswersRepository onboardingAnswersRepository;
    private final OnboardingRepository onboardingRepository;
    private final LatchingOnboardingStepOrder onboardingStepOrder;
    private final Object tiyExposureLock;
    private n74 tiyExposureResolution;
    private final TranscribeRepository transcribeRepository;
    private final UserPreferencesRepository userPreferencesRepository;
    private volatile MultivariateArm workQuestionsArm;
    private final AtomicReference<PendingWorkQuestions> workQuestionsDecision;
    private final MultivariateArmResolver workQuestionsResolver;
    private static final m74 Companion = new m74();
    private static final List<String> TIY_DICTATION_DEFAULT_LANGUAGE_CODES = C3245a.m14794c("en");

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, m14736d2 = {"Lcom/wispr/ui/onboarding/interactor/OnboardingInteractor$LatchTrigger;", "", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class LatchTrigger {

        /* renamed from: e */
        public static final LatchTrigger f14587e;

        /* renamed from: i */
        public static final LatchTrigger f14588i;

        /* renamed from: v */
        public static final LatchTrigger f14589v;

        /* renamed from: w */
        public static final /* synthetic */ LatchTrigger[] f14590w;

        /* renamed from: d */
        public final String f14591d;

        static {
            LatchTrigger latchTrigger = new LatchTrigger("ENTRY_FRESH", 0, "entry-fresh");
            f14587e = latchTrigger;
            LatchTrigger latchTrigger2 = new LatchTrigger("FLAGS_LOAD", 1, "flags-load");
            f14588i = latchTrigger2;
            LatchTrigger latchTrigger3 = new LatchTrigger("TIMEOUT", 2, "timeout");
            f14589v = latchTrigger3;
            LatchTrigger[] latchTriggerArr = {latchTrigger, latchTrigger2, latchTrigger3};
            f14590w = latchTriggerArr;
            AbstractC3261a.m14855a(latchTriggerArr);
        }

        public LatchTrigger(String str, int i, String str2) {
            this.f14591d = str2;
        }

        public static LatchTrigger valueOf(String str) {
            return (LatchTrigger) Enum.valueOf(LatchTrigger.class, str);
        }

        public static LatchTrigger[] values() {
            return (LatchTrigger[]) f14590w.clone();
        }
    }

    public OnboardingInteractor(AnalyticsInteractor analyticsInteractor, OnboardingRepository onboardingRepository, LatchingOnboardingStepOrder latchingOnboardingStepOrder, UserPreferencesRepository userPreferencesRepository, TranscribeRepository transcribeRepository, AuthenticatorRepository authenticatorRepository, OnboardingAnswersRepository onboardingAnswersRepository) {
        analyticsInteractor.getClass();
        onboardingRepository.getClass();
        latchingOnboardingStepOrder.getClass();
        userPreferencesRepository.getClass();
        transcribeRepository.getClass();
        authenticatorRepository.getClass();
        onboardingAnswersRepository.getClass();
        this.analyticsInteractor = analyticsInteractor;
        this.onboardingRepository = onboardingRepository;
        this.onboardingStepOrder = latchingOnboardingStepOrder;
        this.userPreferencesRepository = userPreferencesRepository;
        this.transcribeRepository = transcribeRepository;
        this.authenticatorRepository = authenticatorRepository;
        this.onboardingAnswersRepository = onboardingAnswersRepository;
        this.hasCapturedTiyExposure = new AtomicBoolean(false);
        int i = 12;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Function0 function0 = null;
        Function1 function1 = null;
        this.languageSuggestionsResolver = new MultivariateArmResolver(RemoteConfigKeys.AndroidOnboardingLanguageSuggestions.getKey(), analyticsInteractor, function0, function1, i, defaultConstructorMarker);
        this.workQuestionsResolver = new MultivariateArmResolver(RemoteConfigKeys.AndroidOnboardingWorkQuestions.getKey(), analyticsInteractor, function0, function1, i, defaultConstructorMarker);
        this.awaitingSavedWorkAnswers = new AtomicBoolean(false);
        this.workQuestionsDecision = new AtomicReference<>(null);
        this.tiyExposureLock = new Object();
        this.attributionInlineOtherResolver = new MultivariateArmResolver(RemoteConfigKeys.AndroidAttributionInlineOther.getKey(), analyticsInteractor, function0, function1, i, defaultConstructorMarker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object awaitFreshFlags(nv0<? super Boolean> nv0Var) {
        OnboardingInteractor$awaitFreshFlags$1 onboardingInteractor$awaitFreshFlags$1;
        int i;
        if (nv0Var instanceof OnboardingInteractor$awaitFreshFlags$1) {
            onboardingInteractor$awaitFreshFlags$1 = (OnboardingInteractor$awaitFreshFlags$1) nv0Var;
            int i2 = onboardingInteractor$awaitFreshFlags$1.f14594i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onboardingInteractor$awaitFreshFlags$1.f14594i = i2 - Integer.MIN_VALUE;
                Object obj = onboardingInteractor$awaitFreshFlags$1.f14592d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = onboardingInteractor$awaitFreshFlags$1.f14594i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (FeatureFlagsState.INSTANCE.isFresh(this.analyticsInteractor.distinctId())) {
                        return Boolean.TRUE;
                    }
                    OnboardingInteractor$awaitFreshFlags$2 onboardingInteractor$awaitFreshFlags$2 = new OnboardingInteractor$awaitFreshFlags$2(this, null);
                    onboardingInteractor$awaitFreshFlags$1.f14594i = 1;
                    obj = TimeoutKt.m15383c(10000L, onboardingInteractor$awaitFreshFlags$2, onboardingInteractor$awaitFreshFlags$1);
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
                return Boolean.valueOf(obj != null);
            }
        }
        onboardingInteractor$awaitFreshFlags$1 = new OnboardingInteractor$awaitFreshFlags$1(this, nv0Var);
        Object obj2 = onboardingInteractor$awaitFreshFlags$1.f14592d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = onboardingInteractor$awaitFreshFlags$1.f14594i;
        if (i != 0) {
        }
        return Boolean.valueOf(obj2 != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object awaitSavedWorkAnswers(OnboardingStep onboardingStep, nv0<? super Boolean> nv0Var) {
        OnboardingInteractor$awaitSavedWorkAnswers$1 onboardingInteractor$awaitSavedWorkAnswers$1;
        int i;
        try {
            if (nv0Var instanceof OnboardingInteractor$awaitSavedWorkAnswers$1) {
                onboardingInteractor$awaitSavedWorkAnswers$1 = (OnboardingInteractor$awaitSavedWorkAnswers$1) nv0Var;
                int i2 = onboardingInteractor$awaitSavedWorkAnswers$1.f14604v;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    onboardingInteractor$awaitSavedWorkAnswers$1.f14604v = i2 - Integer.MIN_VALUE;
                    Object obj = onboardingInteractor$awaitSavedWorkAnswers$1.f14602e;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = onboardingInteractor$awaitSavedWorkAnswers$1.f14604v;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        if (!resolveWorkQuestionsArm().isTest() || this.onboardingAnswersRepository.cachedAnswers() != null) {
                            return Boolean.TRUE;
                        }
                        if (!this.awaitingSavedWorkAnswers.compareAndSet(false, true)) {
                            return Boolean.FALSE;
                        }
                        OnboardingInteractor$awaitSavedWorkAnswers$2 onboardingInteractor$awaitSavedWorkAnswers$2 = new OnboardingInteractor$awaitSavedWorkAnswers$2(this, null);
                        onboardingInteractor$awaitSavedWorkAnswers$1.f14601d = onboardingStep;
                        onboardingInteractor$awaitSavedWorkAnswers$1.f14604v = 1;
                        obj = TimeoutKt.m15383c(2000L, onboardingInteractor$awaitSavedWorkAnswers$2, onboardingInteractor$awaitSavedWorkAnswers$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        onboardingStep = onboardingInteractor$awaitSavedWorkAnswers$1.f14601d;
                        AbstractC3244b.m14748b(obj);
                    }
                    this.awaitingSavedWorkAnswers.set(false);
                    return Boolean.valueOf(Intrinsics.m14858c(getOnboardingStepStateFlow().getValue(), onboardingStep));
                }
            }
            if (i != 0) {
            }
            this.awaitingSavedWorkAnswers.set(false);
            return Boolean.valueOf(Intrinsics.m14858c(getOnboardingStepStateFlow().getValue(), onboardingStep));
        } catch (Throwable th) {
            this.awaitingSavedWorkAnswers.set(false);
            throw th;
        }
        onboardingInteractor$awaitSavedWorkAnswers$1 = new OnboardingInteractor$awaitSavedWorkAnswers$1(this, nv0Var);
        Object obj2 = onboardingInteractor$awaitSavedWorkAnswers$1.f14602e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = onboardingInteractor$awaitSavedWorkAnswers$1.f14604v;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final OnboardingStepContext buildStepContext(OnboardingStep currentStep, Boolean hasAttributionItemsOverride) {
        boolean z;
        PendingWorkQuestions none;
        boolean z2 = currentStep instanceof OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep;
        if (z2 || Intrinsics.m14858c(currentStep, OnboardingStep.OnboardingWrapUpStep.AboutYourselfStep.INSTANCE) || Intrinsics.m14858c(currentStep, OnboardingStep.OnboardingWrapUpStep.WorkEnvironmentStep.INSTANCE)) {
            if (hasAttributionItemsOverride != null) {
                z = hasAttributionItemsOverride.booleanValue();
            } else {
                List<AttributionItem> attributionItems = getAttributionItems();
                if (attributionItems != null && !attributionItems.isEmpty()) {
                    z = true;
                }
            }
            if (!z2) {
                none = pendingWorkQuestions();
                this.workQuestionsDecision.set(none);
            } else if (Intrinsics.m14858c(currentStep, OnboardingStep.OnboardingWrapUpStep.AboutYourselfStep.INSTANCE)) {
                PendingWorkQuestions pendingWorkQuestions = this.workQuestionsDecision.get();
                if (pendingWorkQuestions == null) {
                    pendingWorkQuestions = undecidedWorkQuestions();
                }
                none = PendingWorkQuestions.copy$default(pendingWorkQuestions, false, false, 2, null);
            } else {
                none = PendingWorkQuestions.INSTANCE.getNONE();
            }
            return new OnboardingStepContext(z, none);
        }
        z = false;
        if (!z2) {
        }
        return new OnboardingStepContext(z, none);
    }

    public static /* synthetic */ OnboardingStepContext buildStepContext$default(OnboardingInteractor onboardingInteractor, OnboardingStep onboardingStep, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        return onboardingInteractor.buildStepContext(onboardingStep, bool);
    }

    private final n74 computeTiyExposure() {
        if (this.latchedTiyVariantRaw == null) {
            return new OnboardingInteractor$TiyExposureResolution$Excluded(EXCLUSION_NULL_LATCH_READ);
        }
        String onboardingTiyPttRevampVariantRaw = this.analyticsInteractor.onboardingTiyPttRevampVariantRaw();
        boolean isTiyPttRevampArm = isTiyPttRevampArm();
        return (Intrinsics.m14858c(onboardingTiyPttRevampVariantRaw, "test") && isTiyPttRevampArm) ? new OnboardingInteractor$TiyExposureResolution$Exposed("test") : (!Intrinsics.m14858c(onboardingTiyPttRevampVariantRaw, "control") || isTiyPttRevampArm) ? new OnboardingInteractor$TiyExposureResolution$Excluded(EXCLUSION_ARM_DISAGREEMENT) : new OnboardingInteractor$TiyExposureResolution$Exposed("control");
    }

    private final void forceLatchOnFirstTransition() {
        if (this.onboardingStepOrder.latchArm()) {
            onArmLatched("first-transition");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object goToStep$default(OnboardingInteractor onboardingInteractor, OnboardingStep onboardingStep, List list, boolean z, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return onboardingInteractor.goToStep(onboardingStep, list, z, nv0Var);
    }

    private final void latchAndMaybeReseed(LatchTrigger trigger) {
        if (this.onboardingStepOrder.latchArm()) {
            onArmLatched(trigger.f14591d);
            if (trigger == LatchTrigger.f14589v) {
                this.analyticsInteractor.captureOnboardingTiyLatchTimeout();
            }
            if (!this.onboardingRepository.getHasUserAdvancedStep()) {
                this.onboardingRepository.reseedForActiveOrder();
            }
            maybeCaptureTiyExposure((OnboardingStep) getOnboardingStepStateFlow().getValue());
        }
    }

    private final void maybeCaptureTiyExposure(OnboardingStep step) {
        if ((step instanceof OnboardingStep.TIYOnboardingStep) && this.hasCapturedTiyExposure.compareAndSet(false, true)) {
            n74 resolveTiyExposure = resolveTiyExposure();
            OnboardingInteractor$TiyExposureResolution$Exposed onboardingInteractor$TiyExposureResolution$Exposed = resolveTiyExposure instanceof OnboardingInteractor$TiyExposureResolution$Exposed ? (OnboardingInteractor$TiyExposureResolution$Exposed) resolveTiyExposure : null;
            if (onboardingInteractor$TiyExposureResolution$Exposed == null) {
                return;
            }
            AbstractC2387g.m11503y("#analytics #onboarding tiy_ptt_revamp exposure variant=", onboardingInteractor$TiyExposureResolution$Exposed.getVariant(), KotlinExtensionKt.tag(this));
            this.analyticsInteractor.captureOnboardingTiyPttRevampExposure(onboardingInteractor$TiyExposureResolution$Exposed.getVariant());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object nextStep$default(OnboardingInteractor onboardingInteractor, List list, Boolean bool, LanguageStepResult languageStepResult, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            languageStepResult = null;
        }
        return onboardingInteractor.nextStep(list, bool, languageStepResult, nv0Var);
    }

    private final void onArmLatched(String triggerLabel) {
        synchronized (this.tiyExposureLock) {
            this.tiyExposureResolution = null;
        }
        this.hasCapturedTiyExposure.set(false);
        this.latchedTiyVariantRaw = this.analyticsInteractor.onboardingTiyPttRevampVariantRaw();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#onboarding arm latched order=" + this.onboardingStepOrder.getIdentity() + " trigger=" + triggerLabel);
    }

    private final PendingWorkQuestions pendingWorkQuestions() {
        return !resolveWorkQuestionsArm().isTest() ? PendingWorkQuestions.INSTANCE.getNONE() : PendingWorkQuestions.INSTANCE.from(this.onboardingAnswersRepository.cachedAnswers());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object performStepTransition(OnboardingStep onboardingStep, List<String> list, boolean z, LanguageStepResult languageStepResult, nv0<? super Unit> nv0Var) {
        OnboardingInteractor$performStepTransition$1 onboardingInteractor$performStepTransition$1;
        Object obj;
        int i;
        OnboardingStep onboardingStep2;
        OnboardingStep onboardingStep3;
        if (nv0Var instanceof OnboardingInteractor$performStepTransition$1) {
            onboardingInteractor$performStepTransition$1 = (OnboardingInteractor$performStepTransition$1) nv0Var;
            int i2 = onboardingInteractor$performStepTransition$1.f14619L;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onboardingInteractor$performStepTransition$1.f14619L = i2 - Integer.MIN_VALUE;
                obj = onboardingInteractor$performStepTransition$1.f14617A;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = onboardingInteractor$performStepTransition$1.f14619L;
                String str = null;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    OnboardingStep onboardingStep4 = (OnboardingStep) this.onboardingRepository.getOnboardingStepStateFlow().getValue();
                    OnboardingRepository onboardingRepository = this.onboardingRepository;
                    onboardingInteractor$performStepTransition$1.f14620d = onboardingStep;
                    onboardingInteractor$performStepTransition$1.f14621e = list;
                    onboardingInteractor$performStepTransition$1.f14622i = languageStepResult;
                    onboardingInteractor$performStepTransition$1.f14623v = onboardingStep4;
                    onboardingInteractor$performStepTransition$1.f14624w = z;
                    onboardingInteractor$performStepTransition$1.f14619L = 1;
                    Object nextStep = onboardingRepository.nextStep(onboardingStep, onboardingInteractor$performStepTransition$1);
                    if (nextStep == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    onboardingStep2 = onboardingStep;
                    onboardingStep3 = onboardingStep4;
                    obj = nextStep;
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = onboardingInteractor$performStepTransition$1.f14624w;
                    onboardingStep3 = onboardingInteractor$performStepTransition$1.f14623v;
                    languageStepResult = onboardingInteractor$performStepTransition$1.f14622i;
                    list = onboardingInteractor$performStepTransition$1.f14621e;
                    onboardingStep2 = onboardingInteractor$performStepTransition$1.f14620d;
                    AbstractC3244b.m14748b(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    if (z) {
                        if (Intrinsics.m14858c(onboardingStep3, OnboardingStep.OnboardingIntroStep.EducateWhatIsFlowStep.INSTANCE)) {
                            n74 resolveTiyExposure = resolveTiyExposure();
                            OnboardingInteractor$TiyExposureResolution$Exposed onboardingInteractor$TiyExposureResolution$Exposed = resolveTiyExposure instanceof OnboardingInteractor$TiyExposureResolution$Exposed ? (OnboardingInteractor$TiyExposureResolution$Exposed) resolveTiyExposure : null;
                            if (onboardingInteractor$TiyExposureResolution$Exposed != null) {
                                str = onboardingInteractor$TiyExposureResolution$Exposed.getVariant();
                            }
                        }
                        b44 b44Var = new b44(2);
                        b44Var.f7449e = this;
                        VarHandle.storeStoreFence();
                        OnboardingInteractorKt.toAnalyticsEvent(onboardingStep3, list, languageStepResult, str, b44Var);
                    }
                    maybeCaptureTiyExposure(onboardingStep2);
                    syncTiyDictationLanguageDefault(onboardingStep2);
                }
                return Unit.f27308a;
            }
        }
        onboardingInteractor$performStepTransition$1 = new OnboardingInteractor$performStepTransition$1(this, nv0Var);
        obj = onboardingInteractor$performStepTransition$1.f14617A;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = onboardingInteractor$performStepTransition$1.f14619L;
        String str2 = null;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object performStepTransition$default(OnboardingInteractor onboardingInteractor, OnboardingStep onboardingStep, List list, boolean z, LanguageStepResult languageStepResult, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            languageStepResult = null;
        }
        return onboardingInteractor.performStepTransition(onboardingStep, list, z, languageStepResult, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit performStepTransition$lambda$0(OnboardingInteractor onboardingInteractor, AnalyticsEvent.OnboardingAnalyticsEvent onboardingAnalyticsEvent) {
        if (onboardingAnalyticsEvent != null) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(onboardingInteractor), "#analytics #onboarding capturing " + onboardingAnalyticsEvent);
            AnalyticsInteractor.capture$default(onboardingInteractor.analyticsInteractor, onboardingAnalyticsEvent, null, null, null, null, 30, null);
        }
        return Unit.f27308a;
    }

    private final n74 resolveTiyExposure() {
        n74 n74Var;
        synchronized (this.tiyExposureLock) {
            n74Var = this.tiyExposureResolution;
            if (n74Var == null) {
                n74Var = computeTiyExposure();
                this.tiyExposureResolution = n74Var;
                if (n74Var instanceof OnboardingInteractor$TiyExposureResolution$Excluded) {
                    this.analyticsInteractor.captureOnboardingTiyExposureExcluded(((OnboardingInteractor$TiyExposureResolution$Excluded) n74Var).getReason());
                }
            }
        }
        return n74Var;
    }

    private final MultivariateArm resolveWorkQuestionsArm() {
        MultivariateArm multivariateArm = this.workQuestionsArm;
        if (multivariateArm == null) {
            multivariateArm = this.workQuestionsResolver.resolve();
            if (multivariateArm != MultivariateArm.Unresolved) {
                this.workQuestionsArm = multivariateArm;
            }
            AbstractC2387g.m11503y("#onboarding work questions arm=", MultivariateArmResolverKt.getArmTag(multivariateArm), KotlinExtensionKt.tag(this));
        }
        return multivariateArm;
    }

    private final void syncTiyDictationLanguageDefault(OnboardingStep step) {
        if (isTiyPttRevampArm()) {
            boolean isBeforeLanguageSetup = OnboardingTiyPttRevampStepOrder.INSTANCE.isBeforeLanguageSetup(step);
            TranscribeRepository transcribeRepository = this.transcribeRepository;
            if (isBeforeLanguageSetup) {
                transcribeRepository.setSessionLanguageOverride(TIY_DICTATION_DEFAULT_LANGUAGE_CODES);
            } else {
                transcribeRepository.clearSessionLanguageOverride();
            }
        }
    }

    private final PendingWorkQuestions undecidedWorkQuestions() {
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#onboarding role step left without a work-questions decision; using saved answers", (Throwable) null, 4, (Object) null);
        return pendingWorkQuestions();
    }

    public final MultivariateArm attributionInlineOtherArm() {
        return this.attributionInlineOtherResolver.peek();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object awaitLanguageSuggestionsArm(nv0<? super MultivariateArm> nv0Var) {
        OnboardingInteractor$awaitLanguageSuggestionsArm$1 onboardingInteractor$awaitLanguageSuggestionsArm$1;
        int i;
        if (nv0Var instanceof OnboardingInteractor$awaitLanguageSuggestionsArm$1) {
            onboardingInteractor$awaitLanguageSuggestionsArm$1 = (OnboardingInteractor$awaitLanguageSuggestionsArm$1) nv0Var;
            int i2 = onboardingInteractor$awaitLanguageSuggestionsArm$1.f14600i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onboardingInteractor$awaitLanguageSuggestionsArm$1.f14600i = i2 - Integer.MIN_VALUE;
                Object obj = onboardingInteractor$awaitLanguageSuggestionsArm$1.f14598d;
                Object obj2 = CoroutineSingletons.f27361d;
                i = onboardingInteractor$awaitLanguageSuggestionsArm$1.f14600i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    onboardingInteractor$awaitLanguageSuggestionsArm$1.f14600i = 1;
                    if (awaitFreshFlags(onboardingInteractor$awaitLanguageSuggestionsArm$1) == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                return this.languageSuggestionsResolver.peek();
            }
        }
        onboardingInteractor$awaitLanguageSuggestionsArm$1 = new OnboardingInteractor$awaitLanguageSuggestionsArm$1(this, nv0Var);
        Object obj3 = onboardingInteractor$awaitLanguageSuggestionsArm$1.f14598d;
        Object obj22 = CoroutineSingletons.f27361d;
        i = onboardingInteractor$awaitLanguageSuggestionsArm$1.f14600i;
        if (i != 0) {
        }
        return this.languageSuggestionsResolver.peek();
    }

    public final String batteryScreenVariantForRender() {
        return this.analyticsInteractor.batteryScreenVariantForRender();
    }

    public final void captureAboutYourselfComplete(Map<String, ? extends Object> properties) {
        properties.getClass();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#analytics #onboarding capturing OnboardingAboutYourselfComplete");
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingAboutYourselfComplete(properties), null, null, null, null, 30, null);
    }

    public final void captureAttributionComplete(Map<String, ? extends Object> properties) {
        properties.getClass();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#analytics #onboarding capturing OnboardingAttributionComplete");
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingAttributionComplete(properties), null, null, null, null, 30, null);
    }

    public final void captureBatteryMonitorStarted(String manufacturer) {
        manufacturer.getClass();
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingBatteryMonitorStarted(xp5.m20985q("manufacturer", manufacturer)), null, null, null, null, 30, null);
    }

    public final void captureBatteryMonitorStopped(String manufacturer, String reason) {
        manufacturer.getClass();
        reason.getClass();
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingBatteryMonitorStopped(C3248c.m14838f(new Pair("manufacturer", manufacturer), new Pair("reason", reason))), null, null, null, null, 30, null);
    }

    public final void captureBatteryScreenVariantAssigned(String variant, String manufacturer, String brand) {
        variant.getClass();
        manufacturer.getClass();
        brand.getClass();
        String tag = KotlinExtensionKt.tag(this);
        StringBuilder m11491m = AbstractC2387g.m11491m("#analytics #onboarding battery_screen variant=", variant, " manufacturer=", manufacturer, " brand=");
        m11491m.append(brand);
        FlowLoggerKt.logd(tag, m11491m.toString());
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.OnboardingAnalyticsEvent.BatteryScreenVariantAssigned(C3248c.m14838f(new Pair("variant", variant), new Pair("manufacturer", manufacturer), new Pair("brand", brand))), null, null, null, null, 30, null);
    }

    public final void captureLanguageSelectionChanged(String languageCode, boolean isSelected, AnalyticsEvent.LanguageAnalyticsEvent.Source source, String osCountryCode) {
        languageCode.getClass();
        source.getClass();
        AnalyticsInteractor.capture$default(this.analyticsInteractor, isSelected ? AnalyticsEvent.LanguageAnalyticsEvent.INSTANCE.selected(languageCode, source, osCountryCode) : AnalyticsEvent.LanguageAnalyticsEvent.INSTANCE.deselected(languageCode, source, osCountryCode), null, null, null, null, 30, null);
    }

    public final void captureWorkEnvironmentComplete(Map<String, ? extends Object> properties) {
        properties.getClass();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#analytics #onboarding capturing OnboardingWorkEnvironmentComplete");
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingWorkEnvironmentComplete(properties), null, null, null, null, 30, null);
    }

    public final void exposeAttributionInlineOther(MultivariateArm arm) {
        arm.getClass();
        this.attributionInlineOtherResolver.expose(arm);
    }

    public final void exposeBatteryScreenVariant(String variant) {
        variant.getClass();
        this.analyticsInteractor.exposeBatteryScreenVariant(variant);
    }

    public final void exposeLanguageSuggestionsArm(MultivariateArm arm) {
        arm.getClass();
        this.languageSuggestionsResolver.expose(arm);
    }

    public final List<AttributionItem> getAttributionItems() {
        return this.analyticsInteractor.getAttributionItems();
    }

    public final List<AttributionItem> getInlineAttributionItems() {
        return this.analyticsInteractor.getInlineAttributionItems();
    }

    public final StateFlow<OnboardingStep> getOnboardingStepStateFlow() {
        return this.onboardingRepository.getOnboardingStepStateFlow();
    }

    public final float getProgressForStep(OnboardingStep step, float fallback) {
        step.getClass();
        return this.onboardingStepOrder.getProgress(step, fallback);
    }

    public final Flow<String> getSignedInAccounts() {
        return FlowKt.m15468k(new OnboardingInteractor$special$$inlined$mapNotNull$1(new OnboardingInteractor$special$$inlined$filter$1(this.authenticatorRepository.m5132g0()), this));
    }

    public final Object goToStep(OnboardingStep onboardingStep, List<String> list, boolean z, nv0<? super Unit> nv0Var) {
        forceLatchOnFirstTransition();
        Object performStepTransition$default = performStepTransition$default(this, onboardingStep, list, z, null, nv0Var, 8, null);
        return performStepTransition$default == CoroutineSingletons.f27361d ? performStepTransition$default : Unit.f27308a;
    }

    public final boolean isTiyPttRevampArm() {
        return Intrinsics.m14858c(this.onboardingStepOrder.getIdentity(), OnboardingTiyPttRevampStepOrder.IDENTITY);
    }

    public final MultivariateArm languageSuggestionsArmForRender() {
        return this.languageSuggestionsResolver.peek();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c3, code lost:
    
        if (performStepTransition$default(r10, r11, r3, false, r5, r6, 4, null) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c5, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:
    
        if (r1 == r0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object nextStep(List<String> list, Boolean bool, LanguageStepResult languageStepResult, nv0<? super Unit> nv0Var) {
        OnboardingInteractor$nextStep$1 onboardingInteractor$nextStep$1;
        int i;
        OnboardingStep onboardingStep;
        Object awaitSavedWorkAnswers;
        OnboardingStep nextStep;
        if (nv0Var instanceof OnboardingInteractor$nextStep$1) {
            onboardingInteractor$nextStep$1 = (OnboardingInteractor$nextStep$1) nv0Var;
            int i2 = onboardingInteractor$nextStep$1.f14608B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onboardingInteractor$nextStep$1.f14608B = i2 - Integer.MIN_VALUE;
                OnboardingInteractor$nextStep$1 onboardingInteractor$nextStep$12 = onboardingInteractor$nextStep$1;
                Object obj = onboardingInteractor$nextStep$12.f14613w;
                Object obj2 = CoroutineSingletons.f27361d;
                i = onboardingInteractor$nextStep$12.f14608B;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    forceLatchOnFirstTransition();
                    onboardingStep = (OnboardingStep) getOnboardingStepStateFlow().getValue();
                    if (onboardingStep instanceof OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep) {
                        onboardingInteractor$nextStep$12.f14609d = list;
                        onboardingInteractor$nextStep$12.f14610e = bool;
                        onboardingInteractor$nextStep$12.f14611i = languageStepResult;
                        onboardingInteractor$nextStep$12.f14612v = (OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep) onboardingStep;
                        onboardingInteractor$nextStep$12.f14608B = 1;
                        awaitSavedWorkAnswers = awaitSavedWorkAnswers(onboardingStep, onboardingInteractor$nextStep$12);
                    }
                    List<String> list2 = list;
                    LanguageStepResult languageStepResult2 = languageStepResult;
                    nextStep = this.onboardingStepOrder.getNextStep(onboardingStep, buildStepContext(onboardingStep, bool));
                    if (nextStep == null) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#onboarding nextStep() has no defined transition for " + f35.f17688a.getOrCreateKotlinClass(onboardingStep.getClass()).getSimpleName() + "; use goToStep() for sub-flow transitions");
                        return Unit.f27308a;
                    }
                    onboardingInteractor$nextStep$12.f14609d = null;
                    onboardingInteractor$nextStep$12.f14610e = null;
                    onboardingInteractor$nextStep$12.f14611i = null;
                    onboardingInteractor$nextStep$12.f14612v = null;
                    onboardingInteractor$nextStep$12.f14608B = 2;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            AbstractC3244b.m14748b(obj);
                            return Unit.f27308a;
                        }
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    OnboardingStep onboardingStep2 = onboardingInteractor$nextStep$12.f14612v;
                    languageStepResult = onboardingInteractor$nextStep$12.f14611i;
                    bool = onboardingInteractor$nextStep$12.f14610e;
                    List<String> list3 = onboardingInteractor$nextStep$12.f14609d;
                    AbstractC3244b.m14748b(obj);
                    onboardingStep = onboardingStep2;
                    list = list3;
                    awaitSavedWorkAnswers = obj;
                }
                if (!((Boolean) awaitSavedWorkAnswers).booleanValue()) {
                    return Unit.f27308a;
                }
                List<String> list22 = list;
                LanguageStepResult languageStepResult22 = languageStepResult;
                nextStep = this.onboardingStepOrder.getNextStep(onboardingStep, buildStepContext(onboardingStep, bool));
                if (nextStep == null) {
                }
            }
        }
        onboardingInteractor$nextStep$1 = new OnboardingInteractor$nextStep$1(this, nv0Var);
        OnboardingInteractor$nextStep$1 onboardingInteractor$nextStep$122 = onboardingInteractor$nextStep$1;
        Object obj3 = onboardingInteractor$nextStep$122.f14613w;
        Object obj22 = CoroutineSingletons.f27361d;
        i = onboardingInteractor$nextStep$122.f14608B;
        if (i != 0) {
        }
        if (!((Boolean) awaitSavedWorkAnswers).booleanValue()) {
        }
        List<String> list222 = list;
        LanguageStepResult languageStepResult222 = languageStepResult;
        nextStep = this.onboardingStepOrder.getNextStep(onboardingStep, buildStepContext(onboardingStep, bool));
        if (nextStep == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onOnboardingEntered(nv0<? super Unit> nv0Var) {
        OnboardingInteractor$onOnboardingEntered$1 onboardingInteractor$onOnboardingEntered$1;
        int i;
        LatchTrigger latchTrigger;
        if (nv0Var instanceof OnboardingInteractor$onOnboardingEntered$1) {
            onboardingInteractor$onOnboardingEntered$1 = (OnboardingInteractor$onOnboardingEntered$1) nv0Var;
            int i2 = onboardingInteractor$onOnboardingEntered$1.f14616i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onboardingInteractor$onOnboardingEntered$1.f14616i = i2 - Integer.MIN_VALUE;
                Object obj = onboardingInteractor$onOnboardingEntered$1.f14614d;
                Object obj2 = CoroutineSingletons.f27361d;
                i = onboardingInteractor$onOnboardingEntered$1.f14616i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (FeatureFlagsState.INSTANCE.isFresh(this.analyticsInteractor.distinctId())) {
                        latchTrigger = LatchTrigger.f14587e;
                        latchAndMaybeReseed(latchTrigger);
                        syncTiyDictationLanguageDefault((OnboardingStep) getOnboardingStepStateFlow().getValue());
                        return Unit.f27308a;
                    }
                    onboardingInteractor$onOnboardingEntered$1.f14616i = 1;
                    obj = awaitFreshFlags(onboardingInteractor$onOnboardingEntered$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                latchTrigger = !((Boolean) obj).booleanValue() ? LatchTrigger.f14588i : LatchTrigger.f14589v;
                latchAndMaybeReseed(latchTrigger);
                syncTiyDictationLanguageDefault((OnboardingStep) getOnboardingStepStateFlow().getValue());
                return Unit.f27308a;
            }
        }
        onboardingInteractor$onOnboardingEntered$1 = new OnboardingInteractor$onOnboardingEntered$1(this, nv0Var);
        Object obj3 = onboardingInteractor$onOnboardingEntered$1.f14614d;
        Object obj22 = CoroutineSingletons.f27361d;
        i = onboardingInteractor$onOnboardingEntered$1.f14616i;
        if (i != 0) {
        }
        if (!((Boolean) obj3).booleanValue()) {
        }
        latchAndMaybeReseed(latchTrigger);
        syncTiyDictationLanguageDefault((OnboardingStep) getOnboardingStepStateFlow().getValue());
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r5.fetchSavedAnswers(r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003e, code lost:
    
        if (awaitFreshFlags(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object prefetchSavedWorkAnswers(nv0<? super Unit> nv0Var) {
        OnboardingInteractor$prefetchSavedWorkAnswers$1 onboardingInteractor$prefetchSavedWorkAnswers$1;
        int i;
        if (nv0Var instanceof OnboardingInteractor$prefetchSavedWorkAnswers$1) {
            onboardingInteractor$prefetchSavedWorkAnswers$1 = (OnboardingInteractor$prefetchSavedWorkAnswers$1) nv0Var;
            int i2 = onboardingInteractor$prefetchSavedWorkAnswers$1.f14627i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onboardingInteractor$prefetchSavedWorkAnswers$1.f14627i = i2 - Integer.MIN_VALUE;
                Object obj = onboardingInteractor$prefetchSavedWorkAnswers$1.f14625d;
                Object obj2 = CoroutineSingletons.f27361d;
                i = onboardingInteractor$prefetchSavedWorkAnswers$1.f14627i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    onboardingInteractor$prefetchSavedWorkAnswers$1.f14627i = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            AbstractC3244b.m14748b(obj);
                            return Unit.f27308a;
                        }
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                if (this.workQuestionsResolver.peek().isTest()) {
                    return Unit.f27308a;
                }
                OnboardingAnswersRepository onboardingAnswersRepository = this.onboardingAnswersRepository;
                onboardingInteractor$prefetchSavedWorkAnswers$1.f14627i = 2;
            }
        }
        onboardingInteractor$prefetchSavedWorkAnswers$1 = new OnboardingInteractor$prefetchSavedWorkAnswers$1(this, nv0Var);
        Object obj3 = onboardingInteractor$prefetchSavedWorkAnswers$1.f14625d;
        Object obj22 = CoroutineSingletons.f27361d;
        i = onboardingInteractor$prefetchSavedWorkAnswers$1.f14627i;
        if (i != 0) {
        }
        if (this.workQuestionsResolver.peek().isTest()) {
        }
    }

    public final void resetLanguageSuggestionsExposure() {
        this.languageSuggestionsResolver.invalidate();
    }

    public final void resetWorkQuestions() {
        this.workQuestionsArm = null;
        this.workQuestionsDecision.set(null);
        this.workQuestionsResolver.invalidate();
        this.onboardingAnswersRepository.invalidate();
    }

    public final Map<String, String> savedWorkAnswers() {
        return this.onboardingAnswersRepository.cachedAnswers();
    }

    public final void setPrivacyPreferences(boolean isHelpUsImproveOn, boolean isPrivacyModeOn) {
        this.onboardingRepository.setHelpUsImproveOn(isHelpUsImproveOn);
        this.userPreferencesRepository.setPrivacyMode(isPrivacyModeOn);
    }

    public final Object submitWorkAnswers(Map<String, String> map, nv0<? super Boolean> nv0Var) {
        return this.onboardingAnswersRepository.submit(map, nv0Var);
    }

    public final void trackAccessibilityShortcutError() {
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#analytics #onboarding capturing OnboardingAllowAccessibilityError");
        AnalyticsInteractor.capture$default(this.analyticsInteractor, AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingAllowAccessibilityError.INSTANCE, null, null, null, null, 30, null);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractorKt.java =====
package com.wispr.p010ui.onboarding.interactor;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p000.ra0;
import p000.um3;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aQ\u0010\u000b\u001a\u00020\t*\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep;", "", "", "recordedNotificationCTAs", "Lcom/wispr/ui/onboarding/interactor/LanguageStepResult;", "languageSelection", "tiyPttRevampVariant", "Lkotlin/Function1;", "Lcom/wispr/shared/analytics/AnalyticsEvent$OnboardingAnalyticsEvent;", "", "eventToCapture", "toAnalyticsEvent", "(Lcom/wispr/ui/onboarding/OnboardingStep;Ljava/util/List;Lcom/wispr/ui/onboarding/interactor/LanguageStepResult;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingInteractorKt {
    public static final void toAnalyticsEvent(OnboardingStep onboardingStep, List<String> list, LanguageStepResult languageStepResult, String str, Function1<? super AnalyticsEvent.OnboardingAnalyticsEvent, Unit> function1) {
        Object obj;
        Map m14835c;
        Object onboardingNotifComplete;
        Map m14835c2;
        onboardingStep.getClass();
        function1.getClass();
        if (Intrinsics.m14858c(onboardingStep, OnboardingStep.OnboardingIntroStep.EducateVisibilityStep.INSTANCE)) {
            obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYIntroComplete.INSTANCE;
        } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.OnboardingIntroStep.EducateBubbleIntroStep.INSTANCE)) {
            obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYBubbleIntroComplete.INSTANCE;
        } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.OnboardingIntroStep.EducateWhatIsFlowStep.INSTANCE)) {
            obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYIntroVideoComplete.INSTANCE.m6770of(str);
        } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.LanguageSetupStep.INSTANCE)) {
            if (languageStepResult == null || (obj = languageStepResult.toEvent()) == null) {
                obj = new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingLanguageComplete(C3248c.m14835c());
            }
        } else if (onboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep) {
            obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYTapTextComplete.INSTANCE;
        } else if (onboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialFlowBarReadyStep) {
            obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYPOPTapBubbleComplete.INSTANCE;
        } else {
            if (!(onboardingStep instanceof OnboardingStep.TutorialOnboardingStep.RequestMicPermissionStep)) {
                if (Intrinsics.m14858c(onboardingStep, OnboardingStep.TutorialOnboardingStep.MicRequestDeniedStep.INSTANCE)) {
                    obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingPOPOMicError.INSTANCE;
                } else if (onboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialFlowBarRecordingStep) {
                    obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYNativeMicPermissionComplete.INSTANCE;
                } else if (onboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialFlowBarProcessingStep) {
                    obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYPOPOProcessingComplete.INSTANCE;
                } else if (onboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialTranscribeFailedStep) {
                    obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingPOPOError.INSTANCE;
                } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep.INSTANCE)) {
                    obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYPOPOComplete.INSTANCE;
                } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.PushToTalkTutorialStep.PrePushToTalkTutorialNoticeStep.INSTANCE)) {
                    obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYPTTIntroComplete.INSTANCE;
                } else if (onboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkBarReadyStep) {
                    obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYPTTTapBubbleComplete.INSTANCE;
                } else if (!(onboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkRecordingStep) && !(onboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkErrorStep) && !Intrinsics.m14858c(onboardingStep, OnboardingStep.PushToTalkTutorialStep.PushToTalkProcessingFailedStep.INSTANCE)) {
                    if (Intrinsics.m14858c(onboardingStep, OnboardingStep.PushToTalkTutorialStep.PushToTalkProcessingStep.INSTANCE)) {
                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYPTTProcessingComplete.INSTANCE;
                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep.INSTANCE)) {
                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYPTTComplete.INSTANCE;
                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep.INSTANCE)) {
                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYComplete.INSTANCE;
                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.TutorialOnboardingStep.TiyTapOutsideStep.INSTANCE)) {
                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYTapOutsideComplete.INSTANCE;
                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.TutorialOnboardingStep.TiyPopoDisappearsStep.INSTANCE)) {
                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYPOPOComplete.INSTANCE;
                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.TiyValueRepStep.EmailTapStep.INSTANCE)) {
                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYEmailTapComplete.INSTANCE;
                    } else if (!Intrinsics.m14858c(onboardingStep, OnboardingStep.TiyValueRepStep.EmailRecordingStep.INSTANCE)) {
                        if (Intrinsics.m14858c(onboardingStep, OnboardingStep.TiyValueRepStep.EmailProcessingStep.INSTANCE)) {
                            obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYEmailProcessingComplete.INSTANCE;
                        } else if (!Intrinsics.m14858c(onboardingStep, OnboardingStep.TiyValueRepStep.EmailFailedStep.INSTANCE)) {
                            if (onboardingStep instanceof OnboardingStep.TiyValueRepStep.EmailCompletedStep) {
                                onboardingNotifComplete = new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYEmailComplete(um3.m19856b(new Pair(AnalyticsEvent.Property.EXAMPLE_MATCHED.getKey(), Boolean.valueOf(((OnboardingStep.TiyValueRepStep.EmailCompletedStep) onboardingStep).getMatched()))));
                            } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.TiyValueRepStep.EmailSkippedStep.INSTANCE)) {
                                obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYEmailSkipped.INSTANCE;
                            } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.TiyValueRepStep.NotesTapStep.INSTANCE)) {
                                obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYNotesTapComplete.INSTANCE;
                            } else if (!Intrinsics.m14858c(onboardingStep, OnboardingStep.TiyValueRepStep.NotesRecordingStep.INSTANCE)) {
                                if (Intrinsics.m14858c(onboardingStep, OnboardingStep.TiyValueRepStep.NotesProcessingStep.INSTANCE)) {
                                    obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYNotesProcessingComplete.INSTANCE;
                                } else if (!Intrinsics.m14858c(onboardingStep, OnboardingStep.TiyValueRepStep.NotesFailedStep.INSTANCE)) {
                                    if (onboardingStep instanceof OnboardingStep.TiyValueRepStep.NotesCompletedStep) {
                                        onboardingNotifComplete = new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYNotesComplete(um3.m19856b(new Pair(AnalyticsEvent.Property.EXAMPLE_MATCHED.getKey(), Boolean.valueOf(((OnboardingStep.TiyValueRepStep.NotesCompletedStep) onboardingStep).getMatched()))));
                                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.TiyValueRepStep.NotesSkippedStep.INSTANCE)) {
                                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYNotesSkipped.INSTANCE;
                                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.TiyAllSetStep.INSTANCE)) {
                                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYComplete.INSTANCE;
                                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.EducateAboutPermissionsStep.INSTANCE)) {
                                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingEducationAccessibilityComplete.INSTANCE;
                                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.RequestDisplayOnScreenPermissionStep.RequestOnScreenPermissionStep.INSTANCE)) {
                                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingAllowBubbleComplete.INSTANCE;
                                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.LegalAccessibilityNoticeStep.INSTANCE)) {
                                        if (list == null || (m14835c2 = um3.m19856b(new Pair(AnalyticsEvent.Property.CTA.getKey(), list))) == null) {
                                            m14835c2 = C3248c.m14835c();
                                        }
                                        onboardingNotifComplete = new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingAllowAccessibilityIntro(m14835c2);
                                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.INSTANCE)) {
                                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingAllowAccessibilityComplete.INSTANCE;
                                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.PreRequestPrivacyNoticeStep.INSTANCE)) {
                                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingCustomizePrivacy.INSTANCE;
                                    } else if (Intrinsics.m14858c(onboardingStep, OnboardingStep.RequestBackgroundExecutionStep.RequestBackgroundExecutionPermissionStep.INSTANCE)) {
                                        obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingAllowBackgroundComplete.INSTANCE;
                                    } else if (onboardingStep instanceof OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep) {
                                        if (list == null || (m14835c = um3.m19856b(new Pair(AnalyticsEvent.Property.CTA.getKey(), list))) == null) {
                                            m14835c = C3248c.m14835c();
                                        }
                                        onboardingNotifComplete = new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingNotifComplete(m14835c);
                                    } else if (!Intrinsics.m14858c(onboardingStep, OnboardingStep.OnboardingWrapUpStep.AboutYourselfStep.INSTANCE) && !Intrinsics.m14858c(onboardingStep, OnboardingStep.OnboardingWrapUpStep.WorkEnvironmentStep.INSTANCE)) {
                                        if (onboardingStep instanceof OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionPrimaryStep) {
                                            obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingAttributionPrimary.INSTANCE;
                                        } else if (onboardingStep instanceof OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionSecondaryStep) {
                                            obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingAttributionSecondary.INSTANCE;
                                        } else {
                                            if (!Intrinsics.m14858c(onboardingStep, OnboardingStep.OnboardingWrapUpStep.OnboardingCompletedNotice.INSTANCE)) {
                                                ra0.m18540d();
                                                return;
                                            }
                                            obj = AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingAllSetComplete.INSTANCE;
                                        }
                                    }
                                }
                            }
                            obj = onboardingNotifComplete;
                        }
                    }
                }
            }
            obj = null;
        }
        function1.invoke(obj);
    }

    public static /* synthetic */ void toAnalyticsEvent$default(OnboardingStep onboardingStep, List list, LanguageStepResult languageStepResult, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            languageStepResult = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        toAnalyticsEvent(onboardingStep, list, languageStepResult, str, function1);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/interactor/OnboardingInteractor_Factory.java =====
package com.wispr.p010ui.onboarding.interactor;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.onboarding.OnboardingAnswersRepository;
import com.wispr.data.preferences.UserPreferencesRepository;
import com.wispr.p010ui.onboarding.order.LatchingOnboardingStepOrder;
import com.wispr.p010ui.onboarding.repository.OnboardingRepository;
import com.wispr.transcription.TranscribeRepository;
import p000.xw4;

/* loaded from: classes3.dex */
public final class OnboardingInteractor_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 onboardingAnswersRepositoryProvider;
    private final xw4 onboardingRepositoryProvider;
    private final xw4 onboardingStepOrderProvider;
    private final xw4 transcribeRepositoryProvider;
    private final xw4 userPreferencesRepositoryProvider;

    private OnboardingInteractor_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7) {
        this.analyticsInteractorProvider = xw4Var;
        this.onboardingRepositoryProvider = xw4Var2;
        this.onboardingStepOrderProvider = xw4Var3;
        this.userPreferencesRepositoryProvider = xw4Var4;
        this.transcribeRepositoryProvider = xw4Var5;
        this.authenticatorRepositoryProvider = xw4Var6;
        this.onboardingAnswersRepositoryProvider = xw4Var7;
    }

    public static OnboardingInteractor_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7) {
        return new OnboardingInteractor_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6, xw4Var7);
    }

    public static OnboardingInteractor newInstance(AnalyticsInteractor analyticsInteractor, OnboardingRepository onboardingRepository, LatchingOnboardingStepOrder latchingOnboardingStepOrder, UserPreferencesRepository userPreferencesRepository, TranscribeRepository transcribeRepository, AuthenticatorRepository authenticatorRepository, OnboardingAnswersRepository onboardingAnswersRepository) {
        return new OnboardingInteractor(analyticsInteractor, onboardingRepository, latchingOnboardingStepOrder, userPreferencesRepository, transcribeRepository, authenticatorRepository, onboardingAnswersRepository);
    }

    @Override // p000.yw4
    public OnboardingInteractor get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get(), (OnboardingRepository) this.onboardingRepositoryProvider.get(), (LatchingOnboardingStepOrder) this.onboardingStepOrderProvider.get(), (UserPreferencesRepository) this.userPreferencesRepositoryProvider.get(), (TranscribeRepository) this.transcribeRepositoryProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (OnboardingAnswersRepository) this.onboardingAnswersRepositoryProvider.get());
    }
}
