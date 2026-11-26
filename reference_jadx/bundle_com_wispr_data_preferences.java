
// ===== FILE: com/wispr/data/preferences/C1788a.java =====
package com.wispr.data.preferences;

import kotlin.jvm.functions.Function0;

/* renamed from: com.wispr.data.preferences.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1788a implements Function0 {

    /* renamed from: d */
    public /* synthetic */ UserPreferencesRepository f12974d;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String invokeSuspend$lambda$0$0;
        invokeSuspend$lambda$0$0 = UserPreferencesRepository$syncLocalDataPolicyIfChanged$2.invokeSuspend$lambda$0$0(this.f12974d);
        return invokeSuspend$lambda$0$0;
    }
}

// ===== FILE: com/wispr/data/preferences/C1789b.java =====
package com.wispr.data.preferences;

import com.wispr.data.retention.LocalDataPolicy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: com.wispr.data.preferences.b */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1789b implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ int f12975d;

    /* renamed from: e */
    public /* synthetic */ UserPreferencesRepository f12976e;

    public /* synthetic */ C1789b(int i) {
        this.f12975d = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit invokeSuspend$lambda$0$0;
        Unit invokeSuspend$lambda$0$1;
        int i = this.f12975d;
        UserPreferencesRepository userPreferencesRepository = this.f12976e;
        switch (i) {
            case 0:
                invokeSuspend$lambda$0$0 = UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4.invokeSuspend$lambda$0$0(userPreferencesRepository, (String) obj);
                return invokeSuspend$lambda$0$0;
            default:
                invokeSuspend$lambda$0$1 = UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4.invokeSuspend$lambda$0$1(userPreferencesRepository, (LocalDataPolicy) obj);
                return invokeSuspend$lambda$0$1;
        }
    }
}

// ===== FILE: com/wispr/data/preferences/LocalDataPolicyCommit.java =====
package com.wispr.data.preferences;

import com.wispr.data.retention.LocalDataPolicy;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/preferences/LocalDataPolicyCommit;", "", "Discard", "AdvanceMarkerOnly", "Adopt", "Lcom/wispr/data/preferences/LocalDataPolicyCommit$Adopt;", "Lcom/wispr/data/preferences/LocalDataPolicyCommit$AdvanceMarkerOnly;", "Lcom/wispr/data/preferences/LocalDataPolicyCommit$Discard;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface LocalDataPolicyCommit {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/data/preferences/LocalDataPolicyCommit$Adopt;", "Lcom/wispr/data/preferences/LocalDataPolicyCommit;", "policy", "Lcom/wispr/data/retention/LocalDataPolicy;", "<init>", "(Lcom/wispr/data/retention/LocalDataPolicy;)V", "getPolicy", "()Lcom/wispr/data/retention/LocalDataPolicy;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Adopt implements LocalDataPolicyCommit {
        private final LocalDataPolicy policy;

        public Adopt(LocalDataPolicy localDataPolicy) {
            localDataPolicy.getClass();
            this.policy = localDataPolicy;
        }

        public static /* synthetic */ Adopt copy$default(Adopt adopt, LocalDataPolicy localDataPolicy, int i, Object obj) {
            if ((i & 1) != 0) {
                localDataPolicy = adopt.policy;
            }
            return adopt.copy(localDataPolicy);
        }

        /* renamed from: component1, reason: from getter */
        public final LocalDataPolicy getPolicy() {
            return this.policy;
        }

        public final Adopt copy(LocalDataPolicy policy) {
            policy.getClass();
            return new Adopt(policy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Adopt) && this.policy == ((Adopt) other).policy;
        }

        public final LocalDataPolicy getPolicy() {
            return this.policy;
        }

        public int hashCode() {
            return this.policy.hashCode();
        }

        public String toString() {
            return "Adopt(policy=" + this.policy + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/preferences/LocalDataPolicyCommit$AdvanceMarkerOnly;", "Lcom/wispr/data/preferences/LocalDataPolicyCommit;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class AdvanceMarkerOnly implements LocalDataPolicyCommit {
        public static final AdvanceMarkerOnly INSTANCE = new AdvanceMarkerOnly();

        private AdvanceMarkerOnly() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AdvanceMarkerOnly);
        }

        public int hashCode() {
            return -980552426;
        }

        public String toString() {
            return "AdvanceMarkerOnly";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/preferences/LocalDataPolicyCommit$Discard;", "Lcom/wispr/data/preferences/LocalDataPolicyCommit;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Discard implements LocalDataPolicyCommit {
        public static final Discard INSTANCE = new Discard();

        private Discard() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Discard);
        }

        public int hashCode() {
            return -1200379380;
        }

        public String toString() {
            return "Discard";
        }
    }
}

// ===== FILE: com/wispr/data/preferences/PreferenceState.java =====
package com.wispr.data.preferences;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/data/preferences/PreferenceState;", "", "privacyMode", "", "cloudSync", "<init>", "(ZZ)V", "getPrivacyMode", "()Z", "getCloudSync", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class PreferenceState {
    private final boolean cloudSync;
    private final boolean privacyMode;

    public PreferenceState(boolean z, boolean z2) {
        this.privacyMode = z;
        this.cloudSync = z2;
    }

    public static /* synthetic */ PreferenceState copy$default(PreferenceState preferenceState, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = preferenceState.privacyMode;
        }
        if ((i & 2) != 0) {
            z2 = preferenceState.cloudSync;
        }
        return preferenceState.copy(z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getPrivacyMode() {
        return this.privacyMode;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getCloudSync() {
        return this.cloudSync;
    }

    public final PreferenceState copy(boolean privacyMode, boolean cloudSync) {
        return new PreferenceState(privacyMode, cloudSync);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceState)) {
            return false;
        }
        PreferenceState preferenceState = (PreferenceState) other;
        return this.privacyMode == preferenceState.privacyMode && this.cloudSync == preferenceState.cloudSync;
    }

    public final boolean getCloudSync() {
        return this.cloudSync;
    }

    public final boolean getPrivacyMode() {
        return this.privacyMode;
    }

    public int hashCode() {
        return Boolean.hashCode(this.cloudSync) + (Boolean.hashCode(this.privacyMode) * 31);
    }

    public String toString() {
        return "PreferenceState(privacyMode=" + this.privacyMode + ", cloudSync=" + this.cloudSync + ")";
    }
}

// ===== FILE: com/wispr/data/preferences/ServerPreferences.java =====
package com.wispr.data.preferences;

import com.wispr.data.retention.LocalDataPolicy;
import com.wispr.shared.preferences.PreferenceKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/data/preferences/ServerPreferences;", "", "privacyMode", "", "cloudSync", PreferenceKeys.KEY_LOCAL_DATA_POLICY, "Lcom/wispr/data/retention/LocalDataPolicy;", "shareData", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/wispr/data/retention/LocalDataPolicy;Ljava/lang/Boolean;)V", "getPrivacyMode", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCloudSync", "getLocalDataPolicy", "()Lcom/wispr/data/retention/LocalDataPolicy;", "getShareData", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/wispr/data/retention/LocalDataPolicy;Ljava/lang/Boolean;)Lcom/wispr/data/preferences/ServerPreferences;", "equals", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ServerPreferences {
    private final Boolean cloudSync;
    private final LocalDataPolicy localDataPolicy;
    private final Boolean privacyMode;
    private final Boolean shareData;

    public /* synthetic */ ServerPreferences(Boolean bool, Boolean bool2, LocalDataPolicy localDataPolicy, Boolean bool3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, bool2, (i & 4) != 0 ? null : localDataPolicy, (i & 8) != 0 ? null : bool3);
    }

    public static /* synthetic */ ServerPreferences copy$default(ServerPreferences serverPreferences, Boolean bool, Boolean bool2, LocalDataPolicy localDataPolicy, Boolean bool3, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = serverPreferences.privacyMode;
        }
        if ((i & 2) != 0) {
            bool2 = serverPreferences.cloudSync;
        }
        if ((i & 4) != 0) {
            localDataPolicy = serverPreferences.localDataPolicy;
        }
        if ((i & 8) != 0) {
            bool3 = serverPreferences.shareData;
        }
        return serverPreferences.copy(bool, bool2, localDataPolicy, bool3);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getPrivacyMode() {
        return this.privacyMode;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getCloudSync() {
        return this.cloudSync;
    }

    /* renamed from: component3, reason: from getter */
    public final LocalDataPolicy getLocalDataPolicy() {
        return this.localDataPolicy;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getShareData() {
        return this.shareData;
    }

    public final ServerPreferences copy(Boolean privacyMode, Boolean cloudSync, LocalDataPolicy localDataPolicy, Boolean shareData) {
        return new ServerPreferences(privacyMode, cloudSync, localDataPolicy, shareData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerPreferences)) {
            return false;
        }
        ServerPreferences serverPreferences = (ServerPreferences) other;
        return Intrinsics.m14858c(this.privacyMode, serverPreferences.privacyMode) && Intrinsics.m14858c(this.cloudSync, serverPreferences.cloudSync) && this.localDataPolicy == serverPreferences.localDataPolicy && Intrinsics.m14858c(this.shareData, serverPreferences.shareData);
    }

    public final Boolean getCloudSync() {
        return this.cloudSync;
    }

    public final LocalDataPolicy getLocalDataPolicy() {
        return this.localDataPolicy;
    }

    public final Boolean getPrivacyMode() {
        return this.privacyMode;
    }

    public final Boolean getShareData() {
        return this.shareData;
    }

    public int hashCode() {
        Boolean bool = this.privacyMode;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.cloudSync;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        LocalDataPolicy localDataPolicy = this.localDataPolicy;
        int hashCode3 = (hashCode2 + (localDataPolicy == null ? 0 : localDataPolicy.hashCode())) * 31;
        Boolean bool3 = this.shareData;
        return hashCode3 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public String toString() {
        return "ServerPreferences(privacyMode=" + this.privacyMode + ", cloudSync=" + this.cloudSync + ", localDataPolicy=" + this.localDataPolicy + ", shareData=" + this.shareData + ")";
    }

    public ServerPreferences(Boolean bool, Boolean bool2, LocalDataPolicy localDataPolicy, Boolean bool3) {
        this.privacyMode = bool;
        this.cloudSync = bool2;
        this.localDataPolicy = localDataPolicy;
        this.shareData = bool3;
    }
}

// ===== FILE: com/wispr/data/preferences/ServerShareData.java =====
package com.wispr.data.preferences;

import kotlin.Metadata;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/preferences/ServerShareData;", "", "Unavailable", "NoOpinion", "Stored", "Lcom/wispr/data/preferences/ServerShareData$NoOpinion;", "Lcom/wispr/data/preferences/ServerShareData$Stored;", "Lcom/wispr/data/preferences/ServerShareData$Unavailable;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface ServerShareData {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/preferences/ServerShareData$NoOpinion;", "Lcom/wispr/data/preferences/ServerShareData;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class NoOpinion implements ServerShareData {
        public static final NoOpinion INSTANCE = new NoOpinion();

        private NoOpinion() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NoOpinion);
        }

        public int hashCode() {
            return 1106832823;
        }

        public String toString() {
            return "NoOpinion";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/data/preferences/ServerShareData$Stored;", "Lcom/wispr/data/preferences/ServerShareData;", "shareData", "", "<init>", "(Z)V", "getShareData", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Stored implements ServerShareData {
        private final boolean shareData;

        public Stored(boolean z) {
            this.shareData = z;
        }

        public static /* synthetic */ Stored copy$default(Stored stored, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = stored.shareData;
            }
            return stored.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShareData() {
            return this.shareData;
        }

        public final Stored copy(boolean shareData) {
            return new Stored(shareData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Stored) && this.shareData == ((Stored) other).shareData;
        }

        public final boolean getShareData() {
            return this.shareData;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shareData);
        }

        public String toString() {
            return sx2.m19185q("Stored(shareData=", ")", this.shareData);
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/preferences/ServerShareData$Unavailable;", "Lcom/wispr/data/preferences/ServerShareData;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Unavailable implements ServerShareData {
        public static final Unavailable INSTANCE = new Unavailable();

        private Unavailable() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unavailable);
        }

        public int hashCode() {
            return -236167674;
        }

        public String toString() {
            return "Unavailable";
        }
    }
}

// ===== FILE: com/wispr/data/preferences/SharedPrefsManager.java =====
package com.wispr.data.preferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter;
import com.wispr.shared.preferences.PrefScope;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p000.C3581q4;
import p000.C3829we;
import p000.db0;
import p000.fc1;
import p000.le5;
import p000.lk2;
import p000.mk5;
import p000.ra0;
import p000.tj5;

@Metadata(m14735d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 w2\u00020\u0001:\u0002xwB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0006J\u0015\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0003J0\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00042\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0002\b\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ0\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00042\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0002\b\u0019¢\u0006\u0004\b\u001d\u0010\u001cJ)\u0010 \u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J#\u0010#\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0%¢\u0006\u0004\b'\u0010(J+\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0%2\u0006\u0010\u001e\u001a\u00020\f2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0%¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020+¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020+2\u0006\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020+¢\u0006\u0004\b.\u0010/J'\u00100\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b2\u00103J'\u00104\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b6\u00107J/\u00108\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b8\u00109J'\u0010;\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020:2\b\b\u0002\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020:2\u0006\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020:¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\bA\u0010@J\u001f\u0010B\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\t¢\u0006\u0004\bD\u0010\u0003J\u0015\u0010G\u001a\u00020\t2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ\u0015\u0010I\u001a\u00020\t2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bI\u0010HJ\r\u0010J\u001a\u00020\t¢\u0006\u0004\bJ\u0010\u0003J\u0019\u0010K\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0018H\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020O2\u0006\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020O2\u0006\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\bR\u0010QJ\u0017\u0010S\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\bS\u0010TJ\u001b\u0010V\u001a\u0004\u0018\u00010\f2\b\u0010U\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\bV\u0010LJ\u000f\u0010W\u001a\u00020\tH\u0002¢\u0006\u0004\bW\u0010\u0003J1\u0010Z\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\f2\u0018\u0010Y\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0XH\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\tH\u0002¢\u0006\u0004\b\\\u0010\u0003J\u0017\u0010]\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b]\u0010@R\u0014\u0010^\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010b\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bb\u0010_R\u0016\u0010c\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010aR\u0018\u0010d\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010_R\u0016\u0010e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010g\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010i\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010hRT\u0010l\u001aB\u0012\u0004\u0012\u00020\f\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0X0jj \u0012\u0004\u0012\u00020\f\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0X`k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010o\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR \u0010r\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020E0q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010v\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010u¨\u0006y"}, m14736d2 = {"Lcom/wispr/data/preferences/SharedPrefsManager;", "", "<init>", "()V", "", "isUserBound", "()Z", "Landroid/content/Context;", "context", "", "init", "(Landroid/content/Context;)V", "", "userId", "bindUser", "(Ljava/lang/String;)V", "unbindUser", "hasDurableSignedInIdentity", "signedIn", "setDurableSignedInIdentity", "(Z)V", "migrateInstallScopedKeysIfNeeded", "synchronous", "Lkotlin/Function1;", "Landroid/content/SharedPreferences$Editor;", "Lrq1;", "block", "edit", "(ZLkotlin/jvm/functions/Function1;)V", "editInstallScoped", SubscriberAttributeKt.JSON_NAME_KEY, "value", "putString", "(Ljava/lang/String;Ljava/lang/String;Z)V", "defaultValue", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "values", "putStringSet", "(Ljava/lang/String;Ljava/util/Set;)V", "getStringSet", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "", "putInt", "(Ljava/lang/String;I)V", "getInt", "(Ljava/lang/String;I)I", "putBoolean", "(Ljava/lang/String;ZZ)V", "getBoolean", "(Ljava/lang/String;Z)Z", "getBooleanForUser", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "getBooleanForUserOrNull", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;", "putBooleanForUser", "(Ljava/lang/String;Ljava/lang/String;ZZ)Z", "", "putLong", "(Ljava/lang/String;JZ)V", "getLong", "(Ljava/lang/String;J)J", "contains", "(Ljava/lang/String;)Z", "removeCommitted", "remove", "(Ljava/lang/String;Z)V", "clear", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "listener", "registerOnSharedPreferenceChangeListener", "(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V", "unregisterOnSharedPreferenceChangeListener", "backfillStylePersonalizationIfNeeded", "resolveKey", "(Ljava/lang/String;)Ljava/lang/String;", "editor", "()Landroid/content/SharedPreferences$Editor;", "Landroid/content/SharedPreferences;", "readPrefsFor", "(Ljava/lang/String;)Landroid/content/SharedPreferences;", "writePrefsFor", "editorFor", "(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;", "changedKey", "toLogicalKey", "dispatchUserScopedKeysChanged", "Lkotlin/Function2;", "write", "bufferOrApplyDroppedScopedWrite", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "flushPendingScopedWritesLocked", "migrateLegacyKeysToUser", "PREFS_NAME", "Ljava/lang/String;", "sharedPreferences", "Landroid/content/SharedPreferences;", "INSTALL_PREFS_NAME", "installPreferences", "activeUserId", "migrated", "Z", "bindLock", "Ljava/lang/Object;", "pendingScopedWritesLock", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "pendingScopedWrites", "Ljava/util/LinkedHashMap;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Ljava/util/concurrent/ConcurrentHashMap;", "listenerWrappers", "Ljava/util/concurrent/ConcurrentHashMap;", "didFinishFirstEverDictation", "Ljava/lang/Boolean;", "didCaptureFirstAppLaunch", "Companion", "InstallScopedEditorRecorder", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SharedPrefsManager {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String KEY_HAS_DURABLE_IDENTITY = "msp_hasDurableSignedInIdentity";

    @Deprecated
    public static final String KEY_INSTALL_PREFS_MIGRATED = "msp_installPrefsMigrated";

    @Deprecated
    public static final String KEY_LAST_BOUND_USER_ID = "msp_lastBoundUserId";

    @Deprecated
    public static final String KEY_LAST_SESSION_SIGNED_OUT = "msp_lastSessionSignedOut";

    @Deprecated
    public static final String KEY_MULTI_USER_MIGRATED = "msp_multiUserMigrated";

    @Deprecated
    public static final String KEY_STYLE_PERSONALIZATION_BACKFILLED = "msp_stylePersonalizationBackfilled";
    private volatile String activeUserId;
    private volatile Boolean didCaptureFirstAppLaunch;
    private volatile Boolean didFinishFirstEverDictation;
    private SharedPreferences installPreferences;
    private volatile boolean migrated;
    private SharedPreferences sharedPreferences;
    private final String PREFS_NAME = "com.wispr.flowapp.prefs";
    private final String INSTALL_PREFS_NAME = PreferenceKeys.INSTALL_PREFS_NAME;
    private final Object bindLock = new Object();
    private final Object pendingScopedWritesLock = new Object();
    private final LinkedHashMap<String, Function2<SharedPreferences.Editor, String, Unit>> pendingScopedWrites = new LinkedHashMap<>();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final ConcurrentHashMap<SharedPreferences.OnSharedPreferenceChangeListener, SharedPreferences.OnSharedPreferenceChangeListener> listenerWrappers = new ConcurrentHashMap<>();

    @Metadata(m14735d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\f\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u000e\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\u0010\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tH\u0016J\u001a\u0010\u0012\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0001H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u001e"}, m14736d2 = {"Lcom/wispr/data/preferences/SharedPrefsManager$InstallScopedEditorRecorder;", "Landroid/content/SharedPreferences$Editor;", "delegate", "<init>", "(Landroid/content/SharedPreferences$Editor;)V", "_removed", "", "", "removedInstallScopedKeys", "", "getRemovedInstallScopedKeys", "()Ljava/util/Set;", "remove", SubscriberAttributeKt.JSON_NAME_KEY, "putString", "value", "putStringSet", "values", "putInt", "", "putLong", "", "putFloat", "", "putBoolean", "", "clear", KeepAliveFirstTextInserter.STEP_COMMIT, "apply", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class InstallScopedEditorRecorder implements SharedPreferences.Editor {
        private final Set<String> _removed;
        private final SharedPreferences.Editor delegate;

        public InstallScopedEditorRecorder(SharedPreferences.Editor editor) {
            editor.getClass();
            this.delegate = editor;
            this._removed = new LinkedHashSet();
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.delegate.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            throw new IllegalStateException("clear() not supported on editInstallScoped — would need explicit legacy-file mirror");
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.delegate.commit();
        }

        public final Set<String> getRemovedInstallScopedKeys() {
            return this._removed;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String key, boolean value) {
            this.delegate.putBoolean(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String key, float value) {
            this.delegate.putFloat(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String key, int value) {
            this.delegate.putInt(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String key, long value) {
            this.delegate.putLong(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String key, String value) {
            this.delegate.putString(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String key, Set<String> values) {
            this.delegate.putStringSet(key, values);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String key) {
            if (key != null && PreferenceKeys.INSTANCE.getINSTALL_SCOPED_KEYS().contains(key)) {
                this._removed.add(key);
            }
            this.delegate.remove(key);
            return this;
        }
    }

    private final void bufferOrApplyDroppedScopedWrite(String key, Function2<? super SharedPreferences.Editor, ? super String, Unit> write) {
        if (PreferenceKeys.INSTANCE.getUSER_SCOPED_KEYS().contains(key)) {
            synchronized (this.pendingScopedWritesLock) {
                try {
                    String str = this.activeUserId;
                    if (str != null) {
                        SharedPreferences.Editor editor = editor();
                        write.invoke(editor, PrefScope.INSTANCE.physicalKey(str, key));
                        editor.apply();
                    } else if (this.migrated) {
                        this.pendingScopedWrites.put(key, write);
                    } else {
                        SharedPreferences.Editor editor2 = editor();
                        write.invoke(editor2, key);
                        editor2.apply();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final void dispatchUserScopedKeysChanged() {
        if (this.sharedPreferences == null || this.listenerWrappers.isEmpty()) {
            return;
        }
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            Intrinsics.m14864i("sharedPreferences");
            throw null;
        }
        Set<SharedPreferences.OnSharedPreferenceChangeListener> keySet = this.listenerWrappers.keySet();
        keySet.getClass();
        List m14783n0 = CollectionsKt.m14783n0(keySet);
        Handler handler = this.mainHandler;
        lk2 lk2Var = new lk2(9);
        lk2Var.f30305e = m14783n0;
        lk2Var.f30306i = sharedPreferences;
        VarHandle.storeStoreFence();
        handler.post(lk2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchUserScopedKeysChanged$lambda$0(List list, SharedPreferences sharedPreferences) {
        for (Object obj : list) {
            obj.getClass();
            SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) obj;
            Iterator<String> it = PreferenceKeys.INSTANCE.getUSER_SCOPED_KEYS().iterator();
            while (it.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferences, it.next());
            }
        }
    }

    public static /* synthetic */ void edit$default(SharedPrefsManager sharedPrefsManager, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        sharedPrefsManager.edit(z, function1);
    }

    public static /* synthetic */ void editInstallScoped$default(SharedPrefsManager sharedPrefsManager, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        sharedPrefsManager.editInstallScoped(z, function1);
    }

    private final SharedPreferences.Editor editor() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            Intrinsics.m14864i("sharedPreferences");
            throw null;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.getClass();
        return edit;
    }

    private final SharedPreferences.Editor editorFor(String key) {
        SharedPreferences.Editor edit = writePrefsFor(key).edit();
        edit.getClass();
        return edit;
    }

    private final void flushPendingScopedWritesLocked() {
        String str = this.activeUserId;
        if (str == null) {
            return;
        }
        synchronized (this.pendingScopedWritesLock) {
            try {
                if (this.pendingScopedWrites.isEmpty()) {
                    return;
                }
                SharedPreferences.Editor editor = editor();
                for (Map.Entry<String, Function2<SharedPreferences.Editor, String, Unit>> entry : this.pendingScopedWrites.entrySet()) {
                    entry.getValue().invoke(editor, PrefScope.INSTANCE.physicalKey(str, entry.getKey()));
                }
                editor.apply();
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Flushed " + this.pendingScopedWrites.size() + " pre-login scoped write(s) into user partition");
                this.pendingScopedWrites.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ boolean getBoolean$default(SharedPrefsManager sharedPrefsManager, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return sharedPrefsManager.getBoolean(str, z);
    }

    public static /* synthetic */ boolean getBooleanForUser$default(SharedPrefsManager sharedPrefsManager, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return sharedPrefsManager.getBooleanForUser(str, str2, z);
    }

    public static /* synthetic */ int getInt$default(SharedPrefsManager sharedPrefsManager, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return sharedPrefsManager.getInt(str, i);
    }

    public static /* synthetic */ long getLong$default(SharedPrefsManager sharedPrefsManager, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return sharedPrefsManager.getLong(str, j);
    }

    public static /* synthetic */ String getString$default(SharedPrefsManager sharedPrefsManager, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return sharedPrefsManager.getString(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Set getStringSet$default(SharedPrefsManager sharedPrefsManager, String str, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            set = EmptySet.f27313d;
        }
        return sharedPrefsManager.getStringSet(str, set);
    }

    private final boolean migrateLegacyKeysToUser(String userId) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            Intrinsics.m14864i("sharedPreferences");
            throw null;
        }
        Map<String, ?> all = sharedPreferences.getAll();
        SharedPreferences sharedPreferences2 = this.sharedPreferences;
        if (sharedPreferences2 == null) {
            Intrinsics.m14864i("sharedPreferences");
            throw null;
        }
        SharedPreferences.Editor edit = sharedPreferences2.edit();
        int i = 0;
        for (String str : PreferenceKeys.INSTANCE.getUSER_SCOPED_KEYS()) {
            if (all.containsKey(str)) {
                String physicalKey = PrefScope.INSTANCE.physicalKey(userId, str);
                Object obj = all.get(str);
                Objects.checkIndex(0, 7);
                if (obj != null) {
                    if (obj instanceof Boolean) {
                        edit.putBoolean(physicalKey, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof String) {
                        edit.putString(physicalKey, (String) obj);
                    } else if (obj instanceof Integer) {
                        edit.putInt(physicalKey, ((Number) obj).intValue());
                    } else if (obj instanceof Long) {
                        edit.putLong(physicalKey, ((Number) obj).longValue());
                    } else if (obj instanceof Float) {
                        edit.putFloat(physicalKey, ((Number) obj).floatValue());
                    } else if (obj instanceof Set) {
                        obj.getClass();
                        edit.putStringSet(physicalKey, (Set) obj);
                    }
                }
                i++;
            }
        }
        edit.putBoolean(KEY_MULTI_USER_MIGRATED, true);
        edit.putBoolean(KEY_STYLE_PERSONALIZATION_BACKFILLED, true);
        if (!edit.commit()) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Multi-user prefs migration commit() returned false; will retry on next launch", (Throwable) null, 4, (Object) null);
            return false;
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Multi-user prefs migration: copied " + i + " legacy key(s) into user partition");
        return true;
    }

    public static /* synthetic */ void putBoolean$default(SharedPrefsManager sharedPrefsManager, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        sharedPrefsManager.putBoolean(str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit putBoolean$lambda$0(boolean z, SharedPreferences.Editor editor, String str) {
        editor.getClass();
        str.getClass();
        editor.putBoolean(str, z);
        return Unit.f27308a;
    }

    public static /* synthetic */ boolean putBooleanForUser$default(SharedPrefsManager sharedPrefsManager, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        return sharedPrefsManager.putBooleanForUser(str, str2, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit putInt$lambda$0(int i, SharedPreferences.Editor editor, String str) {
        editor.getClass();
        str.getClass();
        editor.putInt(str, i);
        return Unit.f27308a;
    }

    public static /* synthetic */ void putLong$default(SharedPrefsManager sharedPrefsManager, String str, long j, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        sharedPrefsManager.putLong(str, j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit putLong$lambda$0(long j, SharedPreferences.Editor editor, String str) {
        editor.getClass();
        str.getClass();
        editor.putLong(str, j);
        return Unit.f27308a;
    }

    public static /* synthetic */ void putString$default(SharedPrefsManager sharedPrefsManager, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        sharedPrefsManager.putString(str, str2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit putString$lambda$0(String str, SharedPreferences.Editor editor, String str2) {
        editor.getClass();
        str2.getClass();
        editor.putString(str2, str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit putStringSet$lambda$0(Set set, SharedPreferences.Editor editor, String str) {
        editor.getClass();
        str.getClass();
        editor.putStringSet(str, set);
        return Unit.f27308a;
    }

    private final SharedPreferences readPrefsFor(String key) {
        if (!PreferenceKeys.INSTANCE.getINSTALL_SCOPED_KEYS().contains(key)) {
            SharedPreferences sharedPreferences = this.sharedPreferences;
            if (sharedPreferences != null) {
                return sharedPreferences;
            }
            Intrinsics.m14864i("sharedPreferences");
            throw null;
        }
        SharedPreferences sharedPreferences2 = this.installPreferences;
        if (sharedPreferences2 == null) {
            Intrinsics.m14864i("installPreferences");
            throw null;
        }
        if (sharedPreferences2.contains(key)) {
            SharedPreferences sharedPreferences3 = this.installPreferences;
            if (sharedPreferences3 != null) {
                return sharedPreferences3;
            }
            Intrinsics.m14864i("installPreferences");
            throw null;
        }
        SharedPreferences sharedPreferences4 = this.sharedPreferences;
        if (sharedPreferences4 != null) {
            return sharedPreferences4;
        }
        Intrinsics.m14864i("sharedPreferences");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerOnSharedPreferenceChangeListener$lambda$0(SharedPrefsManager sharedPrefsManager, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener, SharedPreferences sharedPreferences, String str) {
        String logicalKey = sharedPrefsManager.toLogicalKey(str);
        if (logicalKey != null) {
            onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferences, logicalKey);
        }
    }

    public static /* synthetic */ void remove$default(SharedPrefsManager sharedPrefsManager, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        sharedPrefsManager.remove(str, z);
    }

    private final String resolveKey(String key) {
        return PrefScope.INSTANCE.resolvePhysicalKey(key, this.activeUserId, this.migrated);
    }

    private final String toLogicalKey(String changedKey) {
        return PrefScope.INSTANCE.toLogicalKey(changedKey, this.activeUserId);
    }

    private final SharedPreferences writePrefsFor(String key) {
        if (PreferenceKeys.INSTANCE.getINSTALL_SCOPED_KEYS().contains(key)) {
            SharedPreferences sharedPreferences = this.installPreferences;
            if (sharedPreferences != null) {
                return sharedPreferences;
            }
            Intrinsics.m14864i("installPreferences");
            throw null;
        }
        SharedPreferences sharedPreferences2 = this.sharedPreferences;
        if (sharedPreferences2 != null) {
            return sharedPreferences2;
        }
        Intrinsics.m14864i("sharedPreferences");
        throw null;
    }

    public final void backfillStylePersonalizationIfNeeded() {
        if (this.sharedPreferences == null) {
            return;
        }
        synchronized (this.bindLock) {
            try {
                if (this.migrated) {
                    String str = this.activeUserId;
                    if (str == null) {
                        return;
                    }
                    SharedPreferences sharedPreferences = this.sharedPreferences;
                    if (sharedPreferences == null) {
                        Intrinsics.m14864i("sharedPreferences");
                        throw null;
                    }
                    if (sharedPreferences.getBoolean(KEY_STYLE_PERSONALIZATION_BACKFILLED, false)) {
                        return;
                    }
                    PrefScope prefScope = PrefScope.INSTANCE;
                    String physicalKey = prefScope.physicalKey(str, PreferenceKeys.KEY_STYLE_PERSONALIZATION_COMPLETED);
                    SharedPreferences sharedPreferences2 = this.sharedPreferences;
                    if (sharedPreferences2 == null) {
                        Intrinsics.m14864i("sharedPreferences");
                        throw null;
                    }
                    SharedPreferences.Editor edit = sharedPreferences2.edit();
                    SharedPreferences sharedPreferences3 = this.sharedPreferences;
                    if (sharedPreferences3 == null) {
                        Intrinsics.m14864i("sharedPreferences");
                        throw null;
                    }
                    boolean contains = sharedPreferences3.contains(physicalKey);
                    SharedPreferences sharedPreferences4 = this.sharedPreferences;
                    if (sharedPreferences4 == null) {
                        Intrinsics.m14864i("sharedPreferences");
                        throw null;
                    }
                    if (prefScope.shouldBackfillLegacyValue(contains, sharedPreferences4.contains(PreferenceKeys.KEY_STYLE_PERSONALIZATION_COMPLETED))) {
                        SharedPreferences sharedPreferences5 = this.sharedPreferences;
                        if (sharedPreferences5 == null) {
                            Intrinsics.m14864i("sharedPreferences");
                            throw null;
                        }
                        edit.putBoolean(physicalKey, sharedPreferences5.getBoolean(PreferenceKeys.KEY_STYLE_PERSONALIZATION_COMPLETED, false));
                    }
                    edit.putBoolean(KEY_STYLE_PERSONALIZATION_BACKFILLED, true);
                    edit.apply();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void bindUser(String userId) {
        userId.getClass();
        if (userId.length() == 0 || this.sharedPreferences == null) {
            return;
        }
        synchronized (this.bindLock) {
            if (Intrinsics.m14858c(this.activeUserId, userId) && this.migrated) {
                return;
            }
            if (this.migrated || migrateLegacyKeysToUser(userId)) {
                this.activeUserId = userId;
                this.migrated = true;
                SharedPreferences sharedPreferences = this.sharedPreferences;
                if (sharedPreferences == null) {
                    Intrinsics.m14864i("sharedPreferences");
                    throw null;
                }
                sharedPreferences.edit().putString(KEY_LAST_BOUND_USER_ID, userId).putBoolean(KEY_LAST_SESSION_SIGNED_OUT, false).apply();
                flushPendingScopedWritesLocked();
                dispatchUserScopedKeysChanged();
            }
        }
    }

    public final void clear() {
        synchronized (this.bindLock) {
            editor().clear().apply();
            SharedPreferences sharedPreferences = this.installPreferences;
            if (sharedPreferences == null) {
                Intrinsics.m14864i("installPreferences");
                throw null;
            }
            sharedPreferences.edit().clear().apply();
            this.activeUserId = null;
            this.migrated = false;
            this.didFinishFirstEverDictation = null;
            this.didCaptureFirstAppLaunch = null;
            synchronized (this.pendingScopedWritesLock) {
                this.pendingScopedWrites.clear();
            }
        }
    }

    public final boolean contains(String key) {
        key.getClass();
        String resolveKey = resolveKey(key);
        if (resolveKey == null) {
            return false;
        }
        return readPrefsFor(key).contains(resolveKey);
    }

    public final void edit(boolean synchronous, Function1<? super SharedPreferences.Editor, Unit> block) {
        block.getClass();
        SharedPreferences.Editor editor = editor();
        block.invoke(editor);
        if (!synchronous) {
            editor.apply();
        } else {
            if (editor.commit()) {
                return;
            }
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "SharedPrefsManager.edit(synchronous=true) commit() returned false", (Throwable) null, 4, (Object) null);
        }
    }

    public final void editInstallScoped(boolean synchronous, Function1<? super SharedPreferences.Editor, Unit> block) {
        boolean z;
        SharedPreferences sharedPreferences;
        block.getClass();
        SharedPreferences sharedPreferences2 = this.installPreferences;
        if (sharedPreferences2 == null) {
            Intrinsics.m14864i("installPreferences");
            throw null;
        }
        SharedPreferences.Editor edit = sharedPreferences2.edit();
        edit.getClass();
        InstallScopedEditorRecorder installScopedEditorRecorder = new InstallScopedEditorRecorder(edit);
        block.invoke(installScopedEditorRecorder);
        if (synchronous) {
            z = edit.commit();
            if (!z) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "SharedPrefsManager.editInstallScoped(synchronous=true) commit() returned false", (Throwable) null, 4, (Object) null);
            }
        } else {
            edit.apply();
            z = true;
        }
        Set<String> removedInstallScopedKeys = installScopedEditorRecorder.getRemovedInstallScopedKeys();
        if (!z || removedInstallScopedKeys.isEmpty() || (sharedPreferences = this.sharedPreferences) == null) {
            return;
        }
        if (sharedPreferences == null) {
            Intrinsics.m14864i("sharedPreferences");
            throw null;
        }
        SharedPreferences.Editor edit2 = sharedPreferences.edit();
        Iterator<T> it = removedInstallScopedKeys.iterator();
        while (it.hasNext()) {
            edit2.remove((String) it.next());
        }
        if (!synchronous) {
            edit2.apply();
        } else {
            if (edit2.commit()) {
                return;
            }
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "SharedPrefsManager.editInstallScoped(synchronous=true) legacy commit() returned false", (Throwable) null, 4, (Object) null);
        }
    }

    public final boolean getBoolean(String key, boolean defaultValue) {
        key.getClass();
        if (Intrinsics.m14858c(key, PreferenceKeys.KEY_DID_FINISH_FIRST_DICTATION) && this.didFinishFirstEverDictation != null) {
            return Intrinsics.m14858c(this.didFinishFirstEverDictation, Boolean.TRUE);
        }
        if (Intrinsics.m14858c(key, PreferenceKeys.KEY_FIRST_APP_LAUNCH_CAPTURED) && this.didCaptureFirstAppLaunch != null) {
            return Intrinsics.m14858c(this.didCaptureFirstAppLaunch, Boolean.TRUE);
        }
        String resolveKey = resolveKey(key);
        return resolveKey == null ? defaultValue : readPrefsFor(key).getBoolean(resolveKey, defaultValue);
    }

    public final boolean getBooleanForUser(String userId, String key, boolean defaultValue) {
        String resolvePhysicalKey;
        userId.getClass();
        key.getClass();
        if (this.sharedPreferences == null || (resolvePhysicalKey = PrefScope.INSTANCE.resolvePhysicalKey(key, userId, this.migrated)) == null) {
            return defaultValue;
        }
        if (!this.migrated && !resolvePhysicalKey.equals(key)) {
            SharedPreferences sharedPreferences = this.sharedPreferences;
            if (sharedPreferences == null) {
                Intrinsics.m14864i("sharedPreferences");
                throw null;
            }
            if (!sharedPreferences.contains(resolvePhysicalKey)) {
                SharedPreferences sharedPreferences2 = this.sharedPreferences;
                if (sharedPreferences2 == null) {
                    Intrinsics.m14864i("sharedPreferences");
                    throw null;
                }
                if (sharedPreferences2.contains(key)) {
                    SharedPreferences sharedPreferences3 = this.sharedPreferences;
                    if (sharedPreferences3 != null) {
                        return sharedPreferences3.getBoolean(key, defaultValue);
                    }
                    Intrinsics.m14864i("sharedPreferences");
                    throw null;
                }
            }
        }
        SharedPreferences sharedPreferences4 = this.sharedPreferences;
        if (sharedPreferences4 != null) {
            return sharedPreferences4.getBoolean(resolvePhysicalKey, defaultValue);
        }
        Intrinsics.m14864i("sharedPreferences");
        throw null;
    }

    public final Boolean getBooleanForUserOrNull(String userId, String key) {
        userId.getClass();
        key.getClass();
        if (StringsKt.m15169N(userId) || this.sharedPreferences == null) {
            return null;
        }
        return Boolean.valueOf(getBooleanForUser$default(this, userId, key, false, 4, null));
    }

    public final int getInt(String key, int defaultValue) {
        key.getClass();
        String resolveKey = resolveKey(key);
        return resolveKey == null ? defaultValue : readPrefsFor(key).getInt(resolveKey, defaultValue);
    }

    public final long getLong(String key, long defaultValue) {
        key.getClass();
        String resolveKey = resolveKey(key);
        return resolveKey == null ? defaultValue : readPrefsFor(key).getLong(resolveKey, defaultValue);
    }

    public final String getString(String key, String defaultValue) {
        key.getClass();
        String resolveKey = resolveKey(key);
        return resolveKey == null ? defaultValue : readPrefsFor(key).getString(resolveKey, defaultValue);
    }

    public final Set<String> getStringSet(String key, Set<String> defaultValue) {
        Set<String> stringSet;
        key.getClass();
        defaultValue.getClass();
        String resolveKey = resolveKey(key);
        return (resolveKey == null || (stringSet = readPrefsFor(key).getStringSet(resolveKey, defaultValue)) == null) ? defaultValue : stringSet;
    }

    public final boolean hasDurableSignedInIdentity() {
        return isUserBound() || getBoolean(KEY_HAS_DURABLE_IDENTITY, false);
    }

    public final void init(Context context) {
        String string;
        context.getClass();
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(this.PREFS_NAME, 0);
        sharedPreferences.getClass();
        this.sharedPreferences = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getApplicationContext().getSharedPreferences(this.INSTALL_PREFS_NAME, 0);
        sharedPreferences2.getClass();
        this.installPreferences = sharedPreferences2;
        SharedPreferences sharedPreferences3 = this.sharedPreferences;
        if (sharedPreferences3 == null) {
            Intrinsics.m14864i("sharedPreferences");
            throw null;
        }
        this.migrated = sharedPreferences3.getBoolean(KEY_MULTI_USER_MIGRATED, false);
        SharedPreferences sharedPreferences4 = this.sharedPreferences;
        if (sharedPreferences4 == null) {
            Intrinsics.m14864i("sharedPreferences");
            throw null;
        }
        if (sharedPreferences4.getBoolean(KEY_LAST_SESSION_SIGNED_OUT, false)) {
            string = null;
        } else {
            SharedPreferences sharedPreferences5 = this.sharedPreferences;
            if (sharedPreferences5 == null) {
                Intrinsics.m14864i("sharedPreferences");
                throw null;
            }
            string = sharedPreferences5.getString(KEY_LAST_BOUND_USER_ID, null);
        }
        this.activeUserId = string;
        SharedPreferences sharedPreferences6 = this.sharedPreferences;
        if (sharedPreferences6 == null) {
            Intrinsics.m14864i("sharedPreferences");
            throw null;
        }
        this.didFinishFirstEverDictation = Boolean.valueOf(sharedPreferences6.getBoolean(PreferenceKeys.KEY_DID_FINISH_FIRST_DICTATION, false));
        this.didCaptureFirstAppLaunch = Boolean.valueOf(readPrefsFor(PreferenceKeys.KEY_FIRST_APP_LAUNCH_CAPTURED).getBoolean(PreferenceKeys.KEY_FIRST_APP_LAUNCH_CAPTURED, false));
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Loaded prefs in memory cache:\ndidFinisFirstEverDictation? " + this.didFinishFirstEverDictation + "\nmultiUserMigrated? " + this.migrated + " activeUser? " + (this.activeUserId != null));
    }

    public final boolean isUserBound() {
        return this.activeUserId != null;
    }

    public final void migrateInstallScopedKeysIfNeeded() {
        if (this.sharedPreferences == null || this.installPreferences == null) {
            return;
        }
        synchronized (this.bindLock) {
            try {
                SharedPreferences sharedPreferences = this.installPreferences;
                if (sharedPreferences == null) {
                    Intrinsics.m14864i("installPreferences");
                    throw null;
                }
                if (sharedPreferences.getBoolean(KEY_INSTALL_PREFS_MIGRATED, false)) {
                    return;
                }
                SharedPreferences sharedPreferences2 = this.sharedPreferences;
                if (sharedPreferences2 == null) {
                    Intrinsics.m14864i("sharedPreferences");
                    throw null;
                }
                Map<String, ?> all = sharedPreferences2.getAll();
                SharedPreferences sharedPreferences3 = this.installPreferences;
                if (sharedPreferences3 == null) {
                    Intrinsics.m14864i("installPreferences");
                    throw null;
                }
                SharedPreferences.Editor edit = sharedPreferences3.edit();
                SharedPreferences sharedPreferences4 = this.sharedPreferences;
                if (sharedPreferences4 == null) {
                    Intrinsics.m14864i("sharedPreferences");
                    throw null;
                }
                SharedPreferences.Editor edit2 = sharedPreferences4.edit();
                int i = 0;
                for (String str : PreferenceKeys.INSTANCE.getINSTALL_SCOPED_KEYS()) {
                    if (all.containsKey(str)) {
                        Object obj = all.get(str);
                        Objects.checkIndex(0, 6);
                        char c = obj == null ? (char) 65535 : obj instanceof Boolean ? (char) 0 : obj instanceof String ? (char) 1 : obj instanceof Integer ? (char) 2 : obj instanceof Long ? (char) 3 : obj instanceof Float ? (char) 4 : (char) 65534;
                        if (c == 0) {
                            edit.putBoolean(str, ((Boolean) obj).booleanValue());
                        } else if (c == 1) {
                            edit.putString(str, (String) obj);
                        } else if (c == 2) {
                            edit.putInt(str, ((Number) obj).intValue());
                        } else if (c == 3) {
                            edit.putLong(str, ((Number) obj).longValue());
                        } else if (c == 4) {
                            edit.putFloat(str, ((Number) obj).floatValue());
                        }
                        edit2.remove(str);
                        i++;
                    }
                }
                edit.putBoolean(KEY_INSTALL_PREFS_MIGRATED, true);
                if (!edit.commit()) {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Install-scoped prefs migration commit() failed; retrying next launch", (Throwable) null, 4, (Object) null);
                    return;
                }
                edit2.apply();
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Install-scoped prefs migration: moved " + i + " key(s) out of backup scope");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void putBoolean(String key, boolean value, boolean synchronous) {
        key.getClass();
        if (PreferenceKeys.KEY_DID_FINISH_FIRST_DICTATION.equals(key)) {
            if (!getBoolean$default(this, PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, false, 2, null)) {
                return;
            } else {
                this.didFinishFirstEverDictation = Boolean.valueOf(value);
            }
        }
        if (PreferenceKeys.KEY_FIRST_APP_LAUNCH_CAPTURED.equals(key)) {
            this.didCaptureFirstAppLaunch = Boolean.valueOf(value);
        }
        String resolveKey = resolveKey(key);
        if (resolveKey == null) {
            fc1 fc1Var = new fc1(1);
            fc1Var.f17958e = value;
            VarHandle.storeStoreFence();
            bufferOrApplyDroppedScopedWrite(key, fc1Var);
            return;
        }
        if (!synchronous) {
            editorFor(key).putBoolean(resolveKey, value).apply();
        } else {
            if (editorFor(key).putBoolean(resolveKey, value).commit()) {
                return;
            }
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("SharedPrefsManager.putBoolean(synchronous=true) commit() returned false — key=", key), (Throwable) null, 4, (Object) null);
        }
    }

    public final boolean putBooleanForUser(String userId, String key, boolean value, boolean synchronous) {
        String resolvePhysicalKey;
        userId.getClass();
        key.getClass();
        if (StringsKt.m15169N(userId) || this.sharedPreferences == null || (resolvePhysicalKey = PrefScope.INSTANCE.resolvePhysicalKey(key, userId, this.migrated)) == null) {
            return false;
        }
        if (!synchronous) {
            editor().putBoolean(resolvePhysicalKey, value).apply();
            return true;
        }
        if (editor().putBoolean(resolvePhysicalKey, value).commit()) {
            return true;
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("SharedPrefsManager.putBooleanForUser(synchronous=true) commit() returned false — key=", key), (Throwable) null, 4, (Object) null);
        return true;
    }

    public final void putInt(String key, int value) {
        key.getClass();
        String resolveKey = resolveKey(key);
        if (resolveKey != null) {
            editorFor(key).putInt(resolveKey, value).apply();
            return;
        }
        tj5 tj5Var = new tj5(27);
        tj5Var.f38652e = value;
        VarHandle.storeStoreFence();
        bufferOrApplyDroppedScopedWrite(key, tj5Var);
    }

    public final void putLong(String key, long value, boolean synchronous) {
        key.getClass();
        String resolveKey = resolveKey(key);
        if (resolveKey == null) {
            le5 le5Var = new le5(2);
            le5Var.f30167e = value;
            VarHandle.storeStoreFence();
            bufferOrApplyDroppedScopedWrite(key, le5Var);
            return;
        }
        if (!synchronous) {
            editorFor(key).putLong(resolveKey, value).apply();
        } else {
            if (editorFor(key).putLong(resolveKey, value).commit()) {
                return;
            }
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("SharedPrefsManager.putLong(synchronous=true) commit() returned false — key=", key), (Throwable) null, 4, (Object) null);
        }
    }

    public final void putString(String key, String value, boolean synchronous) {
        key.getClass();
        String resolveKey = resolveKey(key);
        if (resolveKey == null) {
            C3581q4 c3581q4 = new C3581q4(8);
            c3581q4.f35182e = value;
            VarHandle.storeStoreFence();
            bufferOrApplyDroppedScopedWrite(key, c3581q4);
            return;
        }
        if (!synchronous) {
            editorFor(key).putString(resolveKey, value).apply();
        } else {
            if (editorFor(key).putString(resolveKey, value).commit()) {
                return;
            }
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("SharedPrefsManager.putString(synchronous=true) commit() returned false — key=", key), (Throwable) null, 4, (Object) null);
        }
    }

    public final void putStringSet(String key, Set<String> values) {
        key.getClass();
        values.getClass();
        String resolveKey = resolveKey(key);
        if (resolveKey != null) {
            editorFor(key).putStringSet(resolveKey, values).apply();
            return;
        }
        C3829we c3829we = new C3829we(22);
        c3829we.f41383e = values;
        VarHandle.storeStoreFence();
        bufferOrApplyDroppedScopedWrite(key, c3829we);
    }

    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        listener.getClass();
        mk5 mk5Var = new mk5();
        mk5Var.f31357a = this;
        mk5Var.f31358b = listener;
        VarHandle.storeStoreFence();
        SharedPreferences.OnSharedPreferenceChangeListener put = this.listenerWrappers.put(listener, mk5Var);
        if (put != null) {
            SharedPreferences sharedPreferences = this.sharedPreferences;
            if (sharedPreferences == null) {
                Intrinsics.m14864i("sharedPreferences");
                throw null;
            }
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(put);
        }
        SharedPreferences sharedPreferences2 = this.sharedPreferences;
        if (sharedPreferences2 != null) {
            sharedPreferences2.registerOnSharedPreferenceChangeListener(mk5Var);
        } else {
            Intrinsics.m14864i("sharedPreferences");
            throw null;
        }
    }

    public final void remove(String key, boolean synchronous) {
        SharedPreferences sharedPreferences;
        key.getClass();
        String resolveKey = resolveKey(key);
        if (resolveKey == null) {
            return;
        }
        SharedPreferences.Editor remove = editorFor(key).remove(resolveKey);
        if (!synchronous) {
            remove.apply();
        } else if (!remove.commit()) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("SharedPrefsManager.remove(synchronous=true) commit() returned false — key=", key), (Throwable) null, 4, (Object) null);
        }
        if (!PreferenceKeys.INSTANCE.getINSTALL_SCOPED_KEYS().contains(key) || (sharedPreferences = this.sharedPreferences) == null) {
            return;
        }
        if (sharedPreferences == null) {
            Intrinsics.m14864i("sharedPreferences");
            throw null;
        }
        SharedPreferences.Editor remove2 = sharedPreferences.edit().remove(resolveKey);
        if (!synchronous) {
            remove2.apply();
        } else {
            if (remove2.commit()) {
                return;
            }
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("SharedPrefsManager.remove(synchronous=true) legacy commit() returned false — key=", key), (Throwable) null, 4, (Object) null);
        }
    }

    public final boolean removeCommitted(String key) {
        key.getClass();
        if (PreferenceKeys.INSTANCE.getINSTALL_SCOPED_KEYS().contains(key)) {
            ra0.m18545j("install-scoped keys need remove()'s legacy mirror");
            return false;
        }
        String resolveKey = resolveKey(key);
        if (resolveKey == null) {
            return false;
        }
        return editorFor(key).remove(resolveKey).commit();
    }

    public final void setDurableSignedInIdentity(boolean signedIn) {
        if (this.sharedPreferences == null || getBoolean(KEY_HAS_DURABLE_IDENTITY, false) == signedIn) {
            return;
        }
        putBoolean$default(this, KEY_HAS_DURABLE_IDENTITY, signedIn, false, 4, null);
    }

    public final void unbindUser() {
        boolean z;
        synchronized (this.bindLock) {
            if (this.activeUserId == null) {
                z = false;
            } else {
                this.activeUserId = null;
                SharedPreferences sharedPreferences = this.sharedPreferences;
                if (sharedPreferences == null) {
                    Intrinsics.m14864i("sharedPreferences");
                    throw null;
                }
                sharedPreferences.edit().putBoolean(KEY_LAST_SESSION_SIGNED_OUT, true).apply();
                z = true;
            }
        }
        if (z) {
            dispatchUserScopedKeysChanged();
        }
    }

    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        listener.getClass();
        SharedPreferences.OnSharedPreferenceChangeListener remove = this.listenerWrappers.remove(listener);
        if (remove == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(remove);
        } else {
            Intrinsics.m14864i("sharedPreferences");
            throw null;
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/data/preferences/SharedPrefsManager$Companion;", "", "<init>", "()V", "KEY_LAST_BOUND_USER_ID", "", "KEY_MULTI_USER_MIGRATED", "KEY_LAST_SESSION_SIGNED_OUT", "KEY_HAS_DURABLE_IDENTITY", "KEY_STYLE_PERSONALIZATION_BACKFILLED", "KEY_INSTALL_PREFS_MIGRATED", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/preferences/SharedPrefsManager_Factory.java =====
package com.wispr.data.preferences;

import p000.xw4;

/* loaded from: classes2.dex */
public final class SharedPrefsManager_Factory implements xw4 {

    public static final class InstanceHolder {
        static final SharedPrefsManager_Factory INSTANCE = new SharedPrefsManager_Factory();

        private InstanceHolder() {
        }
    }

    public static SharedPrefsManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SharedPrefsManager newInstance() {
        return new SharedPrefsManager();
    }

    @Override // p000.yw4
    public SharedPrefsManager get() {
        return newInstance();
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$fetchServerPreferences$1.java =====
package com.wispr.data.preferences;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository", m19201f = "UserPreferencesRepository.kt", m19202l = {441}, m19203m = "fetchServerPreferences", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$fetchServerPreferences$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$fetchServerPreferences$1(UserPreferencesRepository userPreferencesRepository, nv0<? super UserPreferencesRepository$fetchServerPreferences$1> nv0Var) {
        super(nv0Var);
        this.this$0 = userPreferencesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchServerPreferences;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchServerPreferences = this.this$0.fetchServerPreferences(this);
        return fetchServerPreferences;
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$fetchServerPrivacyMode$1.java =====
package com.wispr.data.preferences;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository", m19201f = "UserPreferencesRepository.kt", m19202l = {RCHTTPStatusCodes.NOT_FOUND}, m19203m = "fetchServerPrivacyMode", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$fetchServerPrivacyMode$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$fetchServerPrivacyMode$1(UserPreferencesRepository userPreferencesRepository, nv0<? super UserPreferencesRepository$fetchServerPrivacyMode$1> nv0Var) {
        super(nv0Var);
        this.this$0 = userPreferencesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.fetchServerPrivacyMode(this);
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$hydrateFromServer$1.java =====
package com.wispr.data.preferences;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository", m19201f = "UserPreferencesRepository.kt", m19202l = {388}, m19203m = "hydrateFromServer", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$hydrateFromServer$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$hydrateFromServer$1(UserPreferencesRepository userPreferencesRepository, nv0<? super UserPreferencesRepository$hydrateFromServer$1> nv0Var) {
        super(nv0Var);
        this.this$0 = userPreferencesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object hydrateFromServer;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        hydrateFromServer = this.this$0.hydrateFromServer(this);
        return hydrateFromServer;
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$postCurrentPreferences$1.java =====
package com.wispr.data.preferences;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository", m19201f = "UserPreferencesRepository.kt", m19202l = {728, 367, 377}, m19203m = "postCurrentPreferences", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$postCurrentPreferences$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$postCurrentPreferences$1(UserPreferencesRepository userPreferencesRepository, nv0<? super UserPreferencesRepository$postCurrentPreferences$1> nv0Var) {
        super(nv0Var);
        this.this$0 = userPreferencesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object postCurrentPreferences;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        postCurrentPreferences = this.this$0.postCurrentPreferences(this);
        return postCurrentPreferences;
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$resolveServerShareData$1.java =====
package com.wispr.data.preferences;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository", m19201f = "UserPreferencesRepository.kt", m19202l = {420}, m19203m = "resolveServerShareData", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$resolveServerShareData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$resolveServerShareData$1(UserPreferencesRepository userPreferencesRepository, nv0<? super UserPreferencesRepository$resolveServerShareData$1> nv0Var) {
        super(nv0Var);
        this.this$0 = userPreferencesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.resolveServerShareData(this);
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$setLocalDataPolicy$1.java =====
package com.wispr.data.preferences;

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
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository$setLocalDataPolicy$1", m19201f = "UserPreferencesRepository.kt", m19202l = {203}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$setLocalDataPolicy$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$setLocalDataPolicy$1(UserPreferencesRepository userPreferencesRepository, nv0<? super UserPreferencesRepository$setLocalDataPolicy$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = userPreferencesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        UserPreferencesRepository$setLocalDataPolicy$1 userPreferencesRepository$setLocalDataPolicy$1 = new UserPreferencesRepository$setLocalDataPolicy$1(this.this$0, nv0Var);
        userPreferencesRepository$setLocalDataPolicy$1.L$0 = obj;
        return userPreferencesRepository$setLocalDataPolicy$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((UserPreferencesRepository$setLocalDataPolicy$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        Object postCurrentPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                UserPreferencesRepository userPreferencesRepository = this.this$0;
                u55 u55Var = Result.f27295e;
                this.L$0 = coroutineScope;
                this.label = 1;
                postCurrentPreferences = userPreferencesRepository.postCurrentPreferences(this);
                if (postCurrentPreferences == coroutineSingletons) {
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
            u55 u55Var2 = Result.f27295e;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var3 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Error syncing local data policy to backend", m14743b);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$setPreference$1.java =====
package com.wispr.data.preferences;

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
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository$setPreference$1", m19201f = "UserPreferencesRepository.kt", m19202l = {226}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$setPreference$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$setPreference$1(UserPreferencesRepository userPreferencesRepository, nv0<? super UserPreferencesRepository$setPreference$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = userPreferencesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        UserPreferencesRepository$setPreference$1 userPreferencesRepository$setPreference$1 = new UserPreferencesRepository$setPreference$1(this.this$0, nv0Var);
        userPreferencesRepository$setPreference$1.L$0 = obj;
        return userPreferencesRepository$setPreference$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((UserPreferencesRepository$setPreference$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        Object postCurrentPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                UserPreferencesRepository userPreferencesRepository = this.this$0;
                u55 u55Var = Result.f27295e;
                this.L$0 = coroutineScope;
                this.label = 1;
                postCurrentPreferences = userPreferencesRepository.postCurrentPreferences(this);
                if (postCurrentPreferences == coroutineSingletons) {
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
            u55 u55Var2 = Result.f27295e;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var3 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Error syncing preference to backend", m14743b);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$1.java =====
package com.wispr.data.preferences;

import com.wispr.data.sync.SyncResources;
import com.wispr.flow.openapi.apis.SyncApi;
import com.wispr.flow.openapi.models.SyncCheckResponse;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$1", m19201f = "UserPreferencesRepository.kt", m19202l = {483}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$1 extends SuspendLambda implements Function1<nv0<? super String>, Object> {
    int label;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$1(UserPreferencesRepository userPreferencesRepository, nv0<? super UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$1> nv0Var) {
        super(1, nv0Var);
        this.this$0 = userPreferencesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super String> nv0Var) {
        return ((UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$1) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SyncApi syncApi;
        SyncCheckResponse syncCheckResponse;
        Map<String, String> timestamps;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            syncApi = this.this$0.syncApi;
            this.label = 1;
            obj = syncApi.checkSync(this);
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
        n55 n55Var = (n55) obj;
        if (!n55Var.f31929a.f33011U || (syncCheckResponse = (SyncCheckResponse) n55Var.f31930b) == null || (timestamps = syncCheckResponse.getTimestamps()) == null) {
            return null;
        }
        return timestamps.get(SyncResources.PREFERENCES);
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$3.java =====
package com.wispr.data.preferences;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/preferences/ServerPreferences;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$3", m19201f = "UserPreferencesRepository.kt", m19202l = {491}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$3 extends SuspendLambda implements Function1<nv0<? super ServerPreferences>, Object> {
    int label;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$3(UserPreferencesRepository userPreferencesRepository, nv0<? super UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$3> nv0Var) {
        super(1, nv0Var);
        this.this$0 = userPreferencesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$3(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super ServerPreferences> nv0Var) {
        return ((UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$3) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchServerPreferences;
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
        UserPreferencesRepository userPreferencesRepository = this.this$0;
        this.label = 1;
        fetchServerPreferences = userPreferencesRepository.fetchServerPreferences(this);
        return fetchServerPreferences == coroutineSingletons ? coroutineSingletons : fetchServerPreferences;
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4.java =====
package com.wispr.data.preferences;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.retention.LocalDataPolicy;
import com.wispr.shared.preferences.PreferenceKeys;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, m14736d2 = {"<anonymous>", "", "serverMarker", "", "prefs", "Lcom/wispr/data/preferences/ServerPreferences;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4", m19201f = "UserPreferencesRepository.kt", m19202l = {498}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4 extends SuspendLambda implements u52 {
    final /* synthetic */ String $accountAtStart;
    final /* synthetic */ LocalDataPolicy $policyAtStart;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4(UserPreferencesRepository userPreferencesRepository, String str, LocalDataPolicy localDataPolicy, nv0<? super UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4> nv0Var) {
        super(3, nv0Var);
        this.this$0 = userPreferencesRepository;
        this.$accountAtStart = str;
        this.$policyAtStart = localDataPolicy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0$0(UserPreferencesRepository userPreferencesRepository, String str) {
        SharedPrefsManager sharedPrefsManager;
        sharedPrefsManager = userPreferencesRepository.sharedPrefsManager;
        SharedPrefsManager.putString$default(sharedPrefsManager, PreferenceKeys.KEY_LOCAL_DATA_POLICY_SYNC_MARKER, str, false, 4, null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0$1(UserPreferencesRepository userPreferencesRepository, LocalDataPolicy localDataPolicy) {
        userPreferencesRepository.writeLocalDataPolicy(localDataPolicy);
        return Unit.f27308a;
    }

    @Override // p000.u52
    public final Object invoke(String str, ServerPreferences serverPreferences, nv0<? super Boolean> nv0Var) {
        UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4 userPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4 = new UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4(this.this$0, this.$accountAtStart, this.$policyAtStart, nv0Var);
        userPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4.L$0 = str;
        userPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4.L$1 = serverPreferences;
        return userPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean valueOf;
        String str = (String) this.L$0;
        ServerPreferences serverPreferences = (ServerPreferences) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            AuthenticatorRepository authenticatorRepository = this.this$0.authenticatorRepository;
            this.L$0 = str;
            this.L$1 = serverPreferences;
            this.label = 1;
            obj = authenticatorRepository.m5143r0(this);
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
        String str2 = (String) obj;
        Object obj2 = this.this$0.localDataPolicyCommitLock;
        String str3 = this.$accountAtStart;
        UserPreferencesRepository userPreferencesRepository = this.this$0;
        LocalDataPolicy localDataPolicy = this.$policyAtStart;
        synchronized (obj2) {
            boolean isLocalDataPolicyCommittable = UserPreferencesRepositoryKt.isLocalDataPolicyCommittable(str3, userPreferencesRepository.authenticatorRepository.m5142q0(), str2, userPreferencesRepository.authenticatorRepository.m5098B0(), localDataPolicy, (LocalDataPolicy) userPreferencesRepository._localDataPolicy.getValue());
            LocalDataPolicy localDataPolicy2 = serverPreferences.getLocalDataPolicy();
            LocalDataPolicy localDataPolicy3 = (LocalDataPolicy) userPreferencesRepository._localDataPolicy.getValue();
            C1789b c1789b = new C1789b(0);
            c1789b.f12976e = userPreferencesRepository;
            VarHandle.storeStoreFence();
            C1789b c1789b2 = new C1789b(i2);
            c1789b2.f12976e = userPreferencesRepository;
            VarHandle.storeStoreFence();
            valueOf = Boolean.valueOf(UserPreferencesRepositoryKt.commitLocalDataPolicy(isLocalDataPolicyCommittable, str, localDataPolicy2, localDataPolicy3, c1789b, c1789b2));
        }
        return valueOf;
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$syncLocalDataPolicyIfChanged$2.java =====
package com.wispr.data.preferences;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.retention.LocalDataPolicy;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.db0;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository$syncLocalDataPolicyIfChanged$2", m19201f = "UserPreferencesRepository.kt", m19202l = {478, 481}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$syncLocalDataPolicyIfChanged$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$syncLocalDataPolicyIfChanged$2(UserPreferencesRepository userPreferencesRepository, nv0<? super UserPreferencesRepository$syncLocalDataPolicyIfChanged$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = userPreferencesRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invokeSuspend$lambda$0$0(UserPreferencesRepository userPreferencesRepository) {
        SharedPrefsManager sharedPrefsManager;
        sharedPrefsManager = userPreferencesRepository.sharedPrefsManager;
        return sharedPrefsManager.getString(PreferenceKeys.KEY_LOCAL_DATA_POLICY_SYNC_MARKER, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        UserPreferencesRepository$syncLocalDataPolicyIfChanged$2 userPreferencesRepository$syncLocalDataPolicyIfChanged$2 = new UserPreferencesRepository$syncLocalDataPolicyIfChanged$2(this.this$0, nv0Var);
        userPreferencesRepository$syncLocalDataPolicyIfChanged$2.L$0 = obj;
        return userPreferencesRepository$syncLocalDataPolicyIfChanged$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((UserPreferencesRepository$syncLocalDataPolicyIfChanged$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
    
        if (r11 == r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003a, code lost:
    
        if (r11 == r1) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            AuthenticatorRepository authenticatorRepository = this.this$0.authenticatorRepository;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = authenticatorRepository.m5143r0(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                m14747a = (Boolean) obj;
                m14747a.getClass();
                u55 u55Var2 = Result.f27295e;
                Throwable m14743b = Result.m14743b(m14747a);
                if (m14743b == null) {
                    return m14747a;
                }
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), db0.m9159i("Post-dictation local_data_policy sync failed: ", m14743b.getMessage()), (Throwable) null, 4, (Object) null);
                return Boolean.FALSE;
            }
            AbstractC3244b.m14748b(obj);
        }
        String str = (String) obj;
        LocalDataPolicy localDataPolicy = (LocalDataPolicy) this.this$0._localDataPolicy.getValue();
        UserPreferencesRepository userPreferencesRepository = this.this$0;
        u55 u55Var3 = Result.f27295e;
        UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$1 userPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$1 = new UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$1(userPreferencesRepository, null);
        C1788a c1788a = new C1788a();
        c1788a.f12974d = userPreferencesRepository;
        VarHandle.storeStoreFence();
        UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$3 userPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$3 = new UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$3(userPreferencesRepository, null);
        UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4 userPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4 = new UserPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4(userPreferencesRepository, str, localDataPolicy, null);
        this.L$0 = coroutineScope;
        this.L$1 = null;
        this.L$2 = null;
        this.label = 2;
        obj = UserPreferencesRepositoryKt.syncLocalDataPolicyDecision(userPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$1, c1788a, userPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$3, userPreferencesRepository$syncLocalDataPolicyIfChanged$2$1$4, this);
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$syncOnOpen$1.java =====
package com.wispr.data.preferences;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository", m19201f = "UserPreferencesRepository.kt", m19202l = {241}, m19203m = "syncOnOpen-IoAF18A", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$syncOnOpen$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$syncOnOpen$1(UserPreferencesRepository userPreferencesRepository, nv0<? super UserPreferencesRepository$syncOnOpen$1> nv0Var) {
        super(nv0Var);
        this.this$0 = userPreferencesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22685syncOnOpenIoAF18A = this.this$0.m22685syncOnOpenIoAF18A(this);
        return m22685syncOnOpenIoAF18A == CoroutineSingletons.f27361d ? m22685syncOnOpenIoAF18A : Result.m14742a(m22685syncOnOpenIoAF18A);
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository$syncOnOpen$2.java =====
package com.wispr.data.preferences;

import com.wispr.data.retention.LocalDataPolicy;
import com.wispr.shared.preferences.CloudSyncDefaults;
import com.wispr.shared.preferences.PreferenceKeys;
import java.util.concurrent.CancellationException;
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
import p000.u55;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository$syncOnOpen$2", m19201f = "UserPreferencesRepository.kt", m19202l = {250, 310}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository$syncOnOpen$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    int I$8;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    boolean Z$3;
    boolean Z$4;
    boolean Z$5;
    int label;
    final /* synthetic */ UserPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPreferencesRepository$syncOnOpen$2(UserPreferencesRepository userPreferencesRepository, nv0<? super UserPreferencesRepository$syncOnOpen$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = userPreferencesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new UserPreferencesRepository$syncOnOpen$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<Unit>> nv0Var) {
        return ((UserPreferencesRepository$syncOnOpen$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012b A[Catch: all -> 0x0228, CancellationException -> 0x0234, TryCatch #3 {CancellationException -> 0x0234, all -> 0x0228, blocks: (B:7:0x0031, B:10:0x0214, B:11:0x0221, B:18:0x004c, B:20:0x0092, B:23:0x0098, B:25:0x00a4, B:27:0x00aa, B:29:0x00bf, B:30:0x00b0, B:31:0x00d8, B:37:0x00f0, B:40:0x0102, B:45:0x012f, B:48:0x013e, B:49:0x0142, B:58:0x0177, B:59:0x0178, B:61:0x017e, B:62:0x0184, B:64:0x018a, B:65:0x0191, B:67:0x0197, B:70:0x019f, B:74:0x01af, B:85:0x01cf, B:100:0x0226, B:101:0x0227, B:102:0x0135, B:106:0x012b, B:107:0x0123, B:113:0x005b, B:115:0x0070, B:116:0x007a, B:52:0x0145, B:54:0x0153, B:57:0x0170, B:97:0x015d), top: B:2:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0123 A[Catch: all -> 0x0228, CancellationException -> 0x0234, TryCatch #3 {CancellationException -> 0x0234, all -> 0x0228, blocks: (B:7:0x0031, B:10:0x0214, B:11:0x0221, B:18:0x004c, B:20:0x0092, B:23:0x0098, B:25:0x00a4, B:27:0x00aa, B:29:0x00bf, B:30:0x00b0, B:31:0x00d8, B:37:0x00f0, B:40:0x0102, B:45:0x012f, B:48:0x013e, B:49:0x0142, B:58:0x0177, B:59:0x0178, B:61:0x017e, B:62:0x0184, B:64:0x018a, B:65:0x0191, B:67:0x0197, B:70:0x019f, B:74:0x01af, B:85:0x01cf, B:100:0x0226, B:101:0x0227, B:102:0x0135, B:106:0x012b, B:107:0x0123, B:113:0x005b, B:115:0x0070, B:116:0x007a, B:52:0x0145, B:54:0x0153, B:57:0x0170, B:97:0x015d), top: B:2:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0214 A[Catch: all -> 0x0228, CancellationException -> 0x0234, TryCatch #3 {CancellationException -> 0x0234, all -> 0x0228, blocks: (B:7:0x0031, B:10:0x0214, B:11:0x0221, B:18:0x004c, B:20:0x0092, B:23:0x0098, B:25:0x00a4, B:27:0x00aa, B:29:0x00bf, B:30:0x00b0, B:31:0x00d8, B:37:0x00f0, B:40:0x0102, B:45:0x012f, B:48:0x013e, B:49:0x0142, B:58:0x0177, B:59:0x0178, B:61:0x017e, B:62:0x0184, B:64:0x018a, B:65:0x0191, B:67:0x0197, B:70:0x019f, B:74:0x01af, B:85:0x01cf, B:100:0x0226, B:101:0x0227, B:102:0x0135, B:106:0x012b, B:107:0x0123, B:113:0x005b, B:115:0x0070, B:116:0x007a, B:52:0x0145, B:54:0x0153, B:57:0x0170, B:97:0x015d), top: B:2:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01af A[Catch: all -> 0x0228, CancellationException -> 0x0234, TryCatch #3 {CancellationException -> 0x0234, all -> 0x0228, blocks: (B:7:0x0031, B:10:0x0214, B:11:0x0221, B:18:0x004c, B:20:0x0092, B:23:0x0098, B:25:0x00a4, B:27:0x00aa, B:29:0x00bf, B:30:0x00b0, B:31:0x00d8, B:37:0x00f0, B:40:0x0102, B:45:0x012f, B:48:0x013e, B:49:0x0142, B:58:0x0177, B:59:0x0178, B:61:0x017e, B:62:0x0184, B:64:0x018a, B:65:0x0191, B:67:0x0197, B:70:0x019f, B:74:0x01af, B:85:0x01cf, B:100:0x0226, B:101:0x0227, B:102:0x0135, B:106:0x012b, B:107:0x0123, B:113:0x005b, B:115:0x0070, B:116:0x007a, B:52:0x0145, B:54:0x0153, B:57:0x0170, B:97:0x015d), top: B:2:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ba  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        UserPreferencesRepository userPreferencesRepository;
        SharedPrefsManager sharedPrefsManager;
        boolean contains;
        boolean readPrivacy;
        Boolean bool;
        LocalDataPolicy readLocalDataPolicy;
        Object fetchServerPreferences;
        boolean readCloud;
        SharedPrefsManager sharedPrefsManager2;
        boolean readPrivacy2;
        boolean readCloud2;
        LocalDataPolicy readLocalDataPolicy2;
        int i;
        int i2;
        SharedPrefsManager sharedPrefsManager3;
        LocalDataPolicy localDataPolicy;
        SharedPrefsManager sharedPrefsManager4;
        SharedPrefsManager sharedPrefsManager5;
        boolean z;
        int i3;
        int i4;
        int i5;
        Object postCurrentPreferences;
        UserPreferencesRepository userPreferencesRepository2;
        int i6;
        int i7;
        boolean readPrivacy3;
        boolean resolveDefault;
        SharedPrefsManager sharedPrefsManager6;
        SharedPrefsManager sharedPrefsManager7;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i8 = this.label;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (i8 == 0) {
            AbstractC3244b.m14748b(obj);
            userPreferencesRepository = this.this$0;
            u55 u55Var2 = Result.f27295e;
            userPreferencesRepository.refreshFromLocal();
            sharedPrefsManager = userPreferencesRepository.sharedPrefsManager;
            contains = sharedPrefsManager.contains(PreferenceKeys.KEY_CLOUD_SYNC_ON);
            readPrivacy = userPreferencesRepository.readPrivacy();
            if (contains) {
                readCloud = userPreferencesRepository.readCloud();
                bool = Boolean.valueOf(readCloud);
            } else {
                bool = null;
            }
            readLocalDataPolicy = userPreferencesRepository.readLocalDataPolicy();
            this.L$0 = userPreferencesRepository;
            this.L$1 = bool;
            this.L$2 = readLocalDataPolicy;
            this.Z$0 = contains;
            this.Z$1 = readPrivacy;
            this.label = 1;
            fetchServerPreferences = userPreferencesRepository.fetchServerPreferences(this);
            if (fetchServerPreferences == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6 = this.I$6;
                userPreferencesRepository2 = (UserPreferencesRepository) this.L$0;
                AbstractC3244b.m14748b(obj);
                userPreferencesRepository = userPreferencesRepository2;
                i7 = i6;
                if (i7 == 0) {
                    sharedPrefsManager7 = userPreferencesRepository.sharedPrefsManager;
                    SharedPrefsManager.putBoolean$default(sharedPrefsManager7, PreferenceKeys.KEY_PRIVACY_MODE_SYNCED, true, false, 4, null);
                }
                m14747a = Unit.f27308a;
                u55 u55Var3 = Result.f27295e;
                return Result.m14742a(m14747a);
            }
            boolean z2 = this.Z$1;
            contains = this.Z$0;
            LocalDataPolicy localDataPolicy2 = (LocalDataPolicy) this.L$2;
            bool = (Boolean) this.L$1;
            UserPreferencesRepository userPreferencesRepository3 = (UserPreferencesRepository) this.L$0;
            AbstractC3244b.m14748b(obj);
            readPrivacy = z2;
            userPreferencesRepository = userPreferencesRepository3;
            readLocalDataPolicy = localDataPolicy2;
            fetchServerPreferences = obj;
        }
        ServerPreferences serverPreferences = (ServerPreferences) fetchServerPreferences;
        if (serverPreferences == null) {
            m14747a = Unit.f27308a;
            u55 u55Var32 = Result.f27295e;
            return Result.m14742a(m14747a);
        }
        sharedPrefsManager2 = userPreferencesRepository.sharedPrefsManager;
        if (!sharedPrefsManager2.contains(PreferenceKeys.KEY_CLOUD_SYNC_ON)) {
            Boolean cloudSync = serverPreferences.getCloudSync();
            if (cloudSync != null) {
                resolveDefault = cloudSync.booleanValue();
            } else {
                CloudSyncDefaults cloudSyncDefaults = CloudSyncDefaults.INSTANCE;
                readPrivacy3 = userPreferencesRepository.readPrivacy();
                resolveDefault = cloudSyncDefaults.resolveDefault(Boolean.valueOf(readPrivacy3));
            }
            boolean z3 = resolveDefault;
            sharedPrefsManager6 = userPreferencesRepository.sharedPrefsManager;
            SharedPrefsManager.putBoolean$default(sharedPrefsManager6, PreferenceKeys.KEY_CLOUD_SYNC_ON, z3, false, 4, null);
            userPreferencesRepository._cloudSync.setValue(Boolean.valueOf(z3));
        }
        readPrivacy2 = userPreferencesRepository.readPrivacy();
        readCloud2 = userPreferencesRepository.readCloud();
        readLocalDataPolicy2 = userPreferencesRepository.readLocalDataPolicy();
        int i9 = readLocalDataPolicy2 != readLocalDataPolicy ? 1 : 0;
        int i10 = readPrivacy2 != readPrivacy ? 1 : 0;
        if (bool != null) {
            i = 1;
            if (!Boolean.valueOf(readCloud2).equals(bool)) {
                i2 = 1;
                sharedPrefsManager3 = userPreferencesRepository.sharedPrefsManager;
                boolean z4 = !sharedPrefsManager3.contains(PreferenceKeys.KEY_PRIVACY_MODE_SYNCED);
                PreferenceState reconcilePreferences = UserPreferencesRepositoryKt.reconcilePreferences(new PreferenceState(readPrivacy2, readCloud2), serverPreferences.getPrivacyMode(), serverPreferences.getCloudSync(), z4);
                boolean privacyMode = i10 == 0 ? readPrivacy2 : reconcilePreferences.getPrivacyMode();
                boolean cloudSync2 = i2 == 0 ? readCloud2 : reconcilePreferences.getCloudSync();
                userPreferencesRepository.persistLocal(privacyMode, cloudSync2);
                if (i9 == 0 && (localDataPolicy = serverPreferences.getLocalDataPolicy()) != null) {
                    readLocalDataPolicy2 = localDataPolicy;
                }
                synchronized (userPreferencesRepository.localDataPolicyCommitLock) {
                    try {
                        sharedPrefsManager4 = userPreferencesRepository.sharedPrefsManager;
                        if (!sharedPrefsManager4.contains(PreferenceKeys.KEY_LOCAL_DATA_POLICY)) {
                            if (serverPreferences.getLocalDataPolicy() != null) {
                            }
                            userPreferencesRepository._localDataPolicy.setValue(readLocalDataPolicy2);
                        }
                        sharedPrefsManager5 = userPreferencesRepository.sharedPrefsManager;
                        SharedPrefsManager.putString$default(sharedPrefsManager5, PreferenceKeys.KEY_LOCAL_DATA_POLICY, readLocalDataPolicy2.getWireValue(), false, 4, null);
                        userPreferencesRepository._localDataPolicy.setValue(readLocalDataPolicy2);
                    } finally {
                    }
                }
                Boolean privacyMode2 = serverPreferences.getPrivacyMode();
                ?? booleanValue = privacyMode2 != null ? privacyMode2.booleanValue() : 0;
                Boolean cloudSync3 = serverPreferences.getCloudSync();
                ?? booleanValue2 = cloudSync3 != null ? cloudSync3.booleanValue() : i;
                LocalDataPolicy localDataPolicy3 = serverPreferences.getLocalDataPolicy();
                if (localDataPolicy3 == null) {
                    localDataPolicy3 = LocalDataPolicy.StoreNormally;
                }
                LocalDataPolicy localDataPolicy4 = localDataPolicy3;
                if (i10 == 0) {
                    z = cloudSync2;
                    if (reconcilePreferences.getPrivacyMode() != booleanValue) {
                        i3 = i;
                        if (i2 != 0) {
                            i4 = i3;
                            if (reconcilePreferences.getCloudSync() != booleanValue2) {
                                i5 = i;
                                int i11 = (i9 == 0 || readLocalDataPolicy2 == localDataPolicy4) ? 0 : i;
                                if (i4 == 0 && i5 == 0 && i11 == 0) {
                                    i7 = i4;
                                    if (i7 == 0) {
                                    }
                                    m14747a = Unit.f27308a;
                                    u55 u55Var322 = Result.f27295e;
                                    return Result.m14742a(m14747a);
                                }
                                this.L$0 = userPreferencesRepository;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.Z$0 = contains;
                                this.Z$1 = readPrivacy;
                                this.Z$2 = readPrivacy2;
                                this.Z$3 = readCloud2;
                                this.I$0 = i9;
                                this.I$1 = i10;
                                this.I$2 = i2;
                                this.I$3 = z4 ? 1 : 0;
                                this.Z$4 = privacyMode;
                                this.Z$5 = z;
                                this.I$4 = booleanValue;
                                this.I$5 = booleanValue2;
                                int i12 = i4;
                                this.I$6 = i12;
                                this.I$7 = i5;
                                this.I$8 = i11;
                                this.label = 2;
                                postCurrentPreferences = userPreferencesRepository.postCurrentPreferences(this);
                                coroutineSingletons = coroutineSingletons;
                                if (postCurrentPreferences != coroutineSingletons) {
                                    userPreferencesRepository2 = userPreferencesRepository;
                                    i6 = i12;
                                    userPreferencesRepository = userPreferencesRepository2;
                                    i7 = i6;
                                    if (i7 == 0) {
                                    }
                                    m14747a = Unit.f27308a;
                                    u55 u55Var3222 = Result.f27295e;
                                    return Result.m14742a(m14747a);
                                }
                                return coroutineSingletons;
                            }
                        } else {
                            i4 = i3;
                        }
                        i5 = 0;
                        if (i9 == 0) {
                        }
                        if (i4 == 0) {
                            i7 = i4;
                            if (i7 == 0) {
                            }
                            m14747a = Unit.f27308a;
                            u55 u55Var32222 = Result.f27295e;
                            return Result.m14742a(m14747a);
                        }
                        this.L$0 = userPreferencesRepository;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.Z$0 = contains;
                        this.Z$1 = readPrivacy;
                        this.Z$2 = readPrivacy2;
                        this.Z$3 = readCloud2;
                        this.I$0 = i9;
                        this.I$1 = i10;
                        this.I$2 = i2;
                        this.I$3 = z4 ? 1 : 0;
                        this.Z$4 = privacyMode;
                        this.Z$5 = z;
                        this.I$4 = booleanValue;
                        this.I$5 = booleanValue2;
                        int i122 = i4;
                        this.I$6 = i122;
                        this.I$7 = i5;
                        this.I$8 = i11;
                        this.label = 2;
                        postCurrentPreferences = userPreferencesRepository.postCurrentPreferences(this);
                        coroutineSingletons = coroutineSingletons;
                        if (postCurrentPreferences != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                } else {
                    z = cloudSync2;
                }
                i3 = 0;
                if (i2 != 0) {
                }
                i5 = 0;
                if (i9 == 0) {
                }
                if (i4 == 0) {
                }
                this.L$0 = userPreferencesRepository;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = null;
                this.L$6 = null;
                this.L$7 = null;
                this.Z$0 = contains;
                this.Z$1 = readPrivacy;
                this.Z$2 = readPrivacy2;
                this.Z$3 = readCloud2;
                this.I$0 = i9;
                this.I$1 = i10;
                this.I$2 = i2;
                this.I$3 = z4 ? 1 : 0;
                this.Z$4 = privacyMode;
                this.Z$5 = z;
                this.I$4 = booleanValue;
                this.I$5 = booleanValue2;
                int i1222 = i4;
                this.I$6 = i1222;
                this.I$7 = i5;
                this.I$8 = i11;
                this.label = 2;
                postCurrentPreferences = userPreferencesRepository.postCurrentPreferences(this);
                coroutineSingletons = coroutineSingletons;
                if (postCurrentPreferences != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
        } else {
            i = 1;
        }
        i2 = 0;
        sharedPrefsManager3 = userPreferencesRepository.sharedPrefsManager;
        boolean z42 = !sharedPrefsManager3.contains(PreferenceKeys.KEY_PRIVACY_MODE_SYNCED);
        PreferenceState reconcilePreferences2 = UserPreferencesRepositoryKt.reconcilePreferences(new PreferenceState(readPrivacy2, readCloud2), serverPreferences.getPrivacyMode(), serverPreferences.getCloudSync(), z42);
        if (i10 == 0) {
        }
        if (i2 == 0) {
        }
        userPreferencesRepository.persistLocal(privacyMode, cloudSync2);
        if (i9 == 0) {
            readLocalDataPolicy2 = localDataPolicy;
        }
        synchronized (userPreferencesRepository.localDataPolicyCommitLock) {
        }
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository.java =====
package com.wispr.data.preferences;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.preferences.ServerShareData;
import com.wispr.data.retention.LocalDataPolicy;
import com.wispr.flow.openapi.apis.SyncApi;
import com.wispr.flow.openapi.apis.UserManagementApi;
import com.wispr.flow.openapi.models.UserPreference;
import com.wispr.flow.openapi.models.UserPreferencesUpdate;
import com.wispr.shared.preferences.CloudSyncDefaults;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.C3916yp;
import p000.InterfaceC3808vu;
import p000.db0;
import p000.jk5;
import p000.l61;
import p000.n55;
import p000.nv0;
import p000.o55;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 U2\u00020\u0001:\u0001UB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u001b\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u0011J-\u0010$\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\"2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\n2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\nH\u0082@¢\u0006\u0004\b1\u0010\u0014J\u0010\u00102\u001a\u00020\nH\u0082@¢\u0006\u0004\b2\u0010\u0014J\u0012\u00104\u001a\u0004\u0018\u000103H\u0082@¢\u0006\u0004\b4\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010AR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010F\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\b0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020\b0J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\b0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010IR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\b0J8\u0006¢\u0006\f\n\u0004\bP\u0010L\u001a\u0004\bQ\u0010NR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000e0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010IR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000e0J8\u0006¢\u0006\f\n\u0004\bS\u0010L\u001a\u0004\bT\u0010N¨\u0006V"}, m14736d2 = {"Lcom/wispr/data/preferences/UserPreferencesRepository;", "", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/auth/AuthenticatorRepository;)V", "", "enabled", "", "setPrivacyMode", "(Z)V", "setCloudSync", "Lcom/wispr/data/retention/LocalDataPolicy;", "policy", "setLocalDataPolicy", "(Lcom/wispr/data/retention/LocalDataPolicy;)V", "Lkotlin/Result;", "syncOnOpen-IoAF18A", "(Lnv0;)Ljava/lang/Object;", "syncOnOpen", "fetchServerPrivacyMode", "Lcom/wispr/data/preferences/ServerShareData;", "resolveServerShareData", "localPrivacyModeEnabled", "()Ljava/lang/Boolean;", "syncLocalDataPolicyIfChanged", "Lkotlinx/coroutines/CoroutineScope;", "newPostScope", "()Lkotlinx/coroutines/CoroutineScope;", "writeLocalDataPolicy", "", SubscriberAttributeKt.JSON_NAME_KEY, "Lkotlinx/coroutines/flow/MutableStateFlow;", "flow", "setPreference", "(Ljava/lang/String;Lkotlinx/coroutines/flow/MutableStateFlow;Z)V", "refreshFromLocal", "()V", "privacy", "cloud", "persistLocal", "(ZZ)V", "readPrivacy", "()Z", "readCloud", "readLocalDataPolicy", "()Lcom/wispr/data/retention/LocalDataPolicy;", "postCurrentPreferences", "hydrateFromServer", "Lcom/wispr/data/preferences/ServerPreferences;", "fetchServerPreferences", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/auth/AuthenticatorRepository;", "Ljk5;", "apiClient", "Ljk5;", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "userManagementApi", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "Lcom/wispr/flow/openapi/apis/SyncApi;", "syncApi", "Lcom/wispr/flow/openapi/apis/SyncApi;", "observerScope", "Lkotlinx/coroutines/CoroutineScope;", "postScope", "Lkotlinx/coroutines/sync/Mutex;", "postMutex", "Lkotlinx/coroutines/sync/Mutex;", "localDataPolicyCommitLock", "Ljava/lang/Object;", "_privacyMode", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "privacyMode", "Lkotlinx/coroutines/flow/StateFlow;", "getPrivacyMode", "()Lkotlinx/coroutines/flow/StateFlow;", "_cloudSync", "cloudSync", "getCloudSync", "_localDataPolicy", PreferenceKeys.KEY_LOCAL_DATA_POLICY, "getLocalDataPolicy", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class UserPreferencesRepository {
    private static final Companion Companion = new Companion(null);
    private static final Set<Integer> TERMINAL_REJECTION_CODES = C3916yp.m21332P(new Integer[]{Integer.valueOf(RCHTTPStatusCodes.BAD_REQUEST), Integer.valueOf(RCHTTPStatusCodes.FORBIDDEN), 409, 422});
    private final MutableStateFlow<Boolean> _cloudSync;
    private final MutableStateFlow<LocalDataPolicy> _localDataPolicy;
    private final MutableStateFlow<Boolean> _privacyMode;
    private final jk5 apiClient;
    private final AuthenticatorRepository authenticatorRepository;
    private final StateFlow<Boolean> cloudSync;
    private final StateFlow<LocalDataPolicy> localDataPolicy;
    private final Object localDataPolicyCommitLock;
    private final CoroutineScope observerScope;
    private final Mutex postMutex;
    private volatile CoroutineScope postScope;
    private final StateFlow<Boolean> privacyMode;
    private final SharedPrefsManager sharedPrefsManager;
    private final SyncApi syncApi;
    private final UserManagementApi userManagementApi;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository$1", m19201f = "UserPreferencesRepository.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.data.preferences.UserPreferencesRepository$1 */
    public static final class C17841 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C17841(nv0<? super C17841> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C17841 c17841 = UserPreferencesRepository.this.new C17841(nv0Var);
            c17841.L$0 = obj;
            return c17841;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17841) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object m14747a;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.label != 0) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            UserPreferencesRepository userPreferencesRepository = UserPreferencesRepository.this;
            try {
                u55 u55Var = Result.f27295e;
                userPreferencesRepository.refreshFromLocal();
                m14747a = Unit.f27308a;
            } catch (CancellationException e) {
                throw e;
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            Throwable m14743b = Result.m14743b(m14747a);
            if (m14743b != null) {
                FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Failed initial preferences hydration", m14743b);
            }
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepository$2", m19201f = "UserPreferencesRepository.kt", m19202l = {156}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.data.preferences.UserPreferencesRepository$2 */
    public static final class C17852 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C17852(nv0<? super C17852> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C17852 c17852 = UserPreferencesRepository.this.new C17852(nv0Var);
            c17852.L$0 = obj;
            return c17852;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17852) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<InterfaceC3808vu> m5132g0 = UserPreferencesRepository.this.authenticatorRepository.m5132g0();
                final UserPreferencesRepository userPreferencesRepository = UserPreferencesRepository.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.data.preferences.UserPreferencesRepository.2.1
                    public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                        Object m14747a;
                        Objects.checkIndex(0, 3);
                        if (interfaceC3808vu != null) {
                            if (interfaceC3808vu instanceof InterfaceC3808vu.b) {
                                CoroutineScope coroutineScope2 = UserPreferencesRepository.this.postScope;
                                UserPreferencesRepository userPreferencesRepository2 = UserPreferencesRepository.this;
                                userPreferencesRepository2.postScope = userPreferencesRepository2.newPostScope();
                                CoroutineScopeKt.m15288b(coroutineScope2, null);
                                UserPreferencesRepository.this._privacyMode.setValue(Boolean.FALSE);
                                UserPreferencesRepository.this._cloudSync.setValue(Boolean.TRUE);
                                Object obj2 = UserPreferencesRepository.this.localDataPolicyCommitLock;
                                UserPreferencesRepository userPreferencesRepository3 = UserPreferencesRepository.this;
                                synchronized (obj2) {
                                    userPreferencesRepository3._localDataPolicy.setValue(LocalDataPolicy.StoreNormally);
                                }
                            } else if (interfaceC3808vu instanceof InterfaceC3808vu.a) {
                                UserPreferencesRepository userPreferencesRepository4 = UserPreferencesRepository.this;
                                try {
                                    u55 u55Var = Result.f27295e;
                                    userPreferencesRepository4.refreshFromLocal();
                                    m14747a = Unit.f27308a;
                                } catch (CancellationException e) {
                                    throw e;
                                } catch (Throwable th) {
                                    u55 u55Var2 = Result.f27295e;
                                    m14747a = AbstractC3244b.m14747a(th);
                                }
                                CoroutineScope coroutineScope3 = coroutineScope;
                                Throwable m14743b = Result.m14743b(m14747a);
                                if (m14743b != null) {
                                    FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope3), "Failed to re-hydrate preferences on re-auth", m14743b);
                                }
                            }
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((InterfaceC3808vu) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.L$0 = null;
                this.label = 1;
                if (m5132g0.collect(flowCollector, this) == coroutineSingletons) {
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
    }

    public UserPreferencesRepository(SharedPrefsManager sharedPrefsManager, AuthenticatorRepository authenticatorRepository) {
        sharedPrefsManager.getClass();
        authenticatorRepository.getClass();
        this.sharedPrefsManager = sharedPrefsManager;
        this.authenticatorRepository = authenticatorRepository;
        jk5 jk5Var = new jk5(authenticatorRepository.m5111N(), null, false, null, 14, null);
        this.apiClient = jk5Var;
        this.userManagementApi = (UserManagementApi) jk5Var.m14250a(UserManagementApi.class);
        this.syncApi = (SyncApi) jk5Var.m14250a(SyncApi.class);
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        ContextScope m15287a = CoroutineScopeKt.m15287a(DefaultIoScheduler.f29260e.plus(SupervisorKt.m15376b()));
        this.observerScope = m15287a;
        this.postScope = newPostScope();
        this.postMutex = new MutexImpl();
        this.localDataPolicyCommitLock = new Object();
        MutableStateFlow<Boolean> m15518a = StateFlowKt.m15518a(Boolean.FALSE);
        this._privacyMode = m15518a;
        this.privacyMode = FlowKt.m15459b(m15518a);
        MutableStateFlow<Boolean> m15518a2 = StateFlowKt.m15518a(Boolean.TRUE);
        this._cloudSync = m15518a2;
        this.cloudSync = FlowKt.m15459b(m15518a2);
        MutableStateFlow<LocalDataPolicy> m15518a3 = StateFlowKt.m15518a(LocalDataPolicy.StoreNormally);
        this._localDataPolicy = m15518a3;
        this.localDataPolicy = FlowKt.m15459b(m15518a3);
        BuildersKt.m15240d(m15287a, null, null, new C17841(null), 3);
        BuildersKt.m15240d(m15287a, null, null, new C17852(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048 A[Catch: Exception -> 0x002a, CancellationException -> 0x0075, TryCatch #2 {CancellationException -> 0x0075, Exception -> 0x002a, blocks: (B:10:0x0026, B:11:0x0040, B:13:0x0048, B:16:0x0060, B:21:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060 A[Catch: Exception -> 0x002a, CancellationException -> 0x0075, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0075, Exception -> 0x002a, blocks: (B:10:0x0026, B:11:0x0040, B:13:0x0048, B:16:0x0060, B:21:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchServerPreferences(nv0<? super ServerPreferences> nv0Var) {
        UserPreferencesRepository$fetchServerPreferences$1 userPreferencesRepository$fetchServerPreferences$1;
        int i;
        n55 n55Var;
        try {
            if (nv0Var instanceof UserPreferencesRepository$fetchServerPreferences$1) {
                userPreferencesRepository$fetchServerPreferences$1 = (UserPreferencesRepository$fetchServerPreferences$1) nv0Var;
                int i2 = userPreferencesRepository$fetchServerPreferences$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    userPreferencesRepository$fetchServerPreferences$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = userPreferencesRepository$fetchServerPreferences$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = userPreferencesRepository$fetchServerPreferences$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        UserManagementApi userManagementApi = this.userManagementApi;
                        userPreferencesRepository$fetchServerPreferences$1.label = 1;
                        obj = userManagementApi.getUserPreference(userPreferencesRepository$fetchServerPreferences$1);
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
                    if (!n55Var.f31929a.f33011U) {
                        return UserPreferencesRepositoryKt.parseServerPreferences(n55Var.f31930b);
                    }
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "getUserPreference returned " + n55Var.f31929a.f33015v);
                    return null;
                }
            }
            if (i != 0) {
            }
            n55Var = (n55) obj;
            if (!n55Var.f31929a.f33011U) {
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Failed to fetch user preferences: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
            return null;
        }
        userPreferencesRepository$fetchServerPreferences$1 = new UserPreferencesRepository$fetchServerPreferences$1(this, nv0Var);
        Object obj2 = userPreferencesRepository$fetchServerPreferences$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = userPreferencesRepository$fetchServerPreferences$1.label;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object hydrateFromServer(nv0<? super Unit> nv0Var) {
        UserPreferencesRepository$hydrateFromServer$1 userPreferencesRepository$hydrateFromServer$1;
        int i;
        ServerPreferences serverPreferences;
        if (nv0Var instanceof UserPreferencesRepository$hydrateFromServer$1) {
            userPreferencesRepository$hydrateFromServer$1 = (UserPreferencesRepository$hydrateFromServer$1) nv0Var;
            int i2 = userPreferencesRepository$hydrateFromServer$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                userPreferencesRepository$hydrateFromServer$1.label = i2 - Integer.MIN_VALUE;
                Object obj = userPreferencesRepository$hydrateFromServer$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = userPreferencesRepository$hydrateFromServer$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    userPreferencesRepository$hydrateFromServer$1.label = 1;
                    obj = fetchServerPreferences(userPreferencesRepository$hydrateFromServer$1);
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
                serverPreferences = (ServerPreferences) obj;
                if (serverPreferences != null) {
                    return Unit.f27308a;
                }
                Boolean privacyMode = serverPreferences.getPrivacyMode();
                boolean booleanValue = privacyMode != null ? privacyMode.booleanValue() : readPrivacy();
                Boolean cloudSync = serverPreferences.getCloudSync();
                persistLocal(booleanValue, cloudSync != null ? cloudSync.booleanValue() : readCloud());
                LocalDataPolicy localDataPolicy = serverPreferences.getLocalDataPolicy();
                if (localDataPolicy != null) {
                    writeLocalDataPolicy(localDataPolicy);
                }
                return Unit.f27308a;
            }
        }
        userPreferencesRepository$hydrateFromServer$1 = new UserPreferencesRepository$hydrateFromServer$1(this, nv0Var);
        Object obj3 = userPreferencesRepository$hydrateFromServer$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = userPreferencesRepository$hydrateFromServer$1.label;
        if (i != 0) {
        }
        serverPreferences = (ServerPreferences) obj3;
        if (serverPreferences != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutineScope newPostScope() {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return CoroutineScopeKt.m15287a(DefaultIoScheduler.f29260e.plus(SupervisorKt.m15376b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persistLocal(boolean privacy, boolean cloud) {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_PRIVACY_MODE_ON, privacy, false, 4, null);
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_CLOUD_SYNC_ON, cloud, false, 4, null);
        this._privacyMode.setValue(Boolean.valueOf(privacy));
        this._cloudSync.setValue(Boolean.valueOf(cloud));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0082, code lost:
    
        if (r12.mo15604g(r2) == r3) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:30:0x00ea, B:32:0x00f4, B:33:0x00fe, B:35:0x010e, B:39:0x013d, B:45:0x0086, B:47:0x0094, B:48:0x00a6, B:50:0x00b0, B:51:0x00ba, B:53:0x00c4, B:54:0x00ca), top: B:44:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fe A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:30:0x00ea, B:32:0x00f4, B:33:0x00fe, B:35:0x010e, B:39:0x013d, B:45:0x0086, B:47:0x0094, B:48:0x00a6, B:50:0x00b0, B:51:0x00ba, B:53:0x00c4, B:54:0x00ca), top: B:44:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:30:0x00ea, B:32:0x00f4, B:33:0x00fe, B:35:0x010e, B:39:0x013d, B:45:0x0086, B:47:0x0094, B:48:0x00a6, B:50:0x00b0, B:51:0x00ba, B:53:0x00c4, B:54:0x00ca), top: B:44:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a6 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:30:0x00ea, B:32:0x00f4, B:33:0x00fe, B:35:0x010e, B:39:0x013d, B:45:0x0086, B:47:0x0094, B:48:0x00a6, B:50:0x00b0, B:51:0x00ba, B:53:0x00c4, B:54:0x00ca), top: B:44:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object postCurrentPreferences(nv0<? super Unit> nv0Var) {
        UserPreferencesRepository$postCurrentPreferences$1 userPreferencesRepository$postCurrentPreferences$1;
        int i;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        Object updateUserPreference;
        o55 o55Var;
        try {
            if (nv0Var instanceof UserPreferencesRepository$postCurrentPreferences$1) {
                userPreferencesRepository$postCurrentPreferences$1 = (UserPreferencesRepository$postCurrentPreferences$1) nv0Var;
                int i2 = userPreferencesRepository$postCurrentPreferences$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    userPreferencesRepository$postCurrentPreferences$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = userPreferencesRepository$postCurrentPreferences$1.result;
                    Object obj2 = CoroutineSingletons.f27361d;
                    i = userPreferencesRepository$postCurrentPreferences$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.postMutex;
                        userPreferencesRepository$postCurrentPreferences$1.L$0 = mutex;
                        userPreferencesRepository$postCurrentPreferences$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                mutex2 = (Mutex) userPreferencesRepository$postCurrentPreferences$1.L$0;
                                try {
                                    AbstractC3244b.m14748b(obj);
                                    mutex = mutex2;
                                    mutex2 = mutex;
                                    Unit unit = Unit.f27308a;
                                    mutex2.mo15605p(null);
                                    return unit;
                                } catch (Throwable th2) {
                                    th = th2;
                                    mutex2.mo15605p(null);
                                    throw th;
                                }
                            }
                            Mutex mutex3 = (Mutex) userPreferencesRepository$postCurrentPreferences$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                updateUserPreference = obj;
                                mutex = mutex3;
                                o55Var = ((n55) updateUserPreference).f31929a;
                                int i3 = o55Var.f33015v;
                                if (o55Var.f33011U) {
                                    if (TERMINAL_REJECTION_CODES.contains(new Integer(o55Var.f33015v))) {
                                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Preferences POST rejected (" + i3 + "); reconciling to server", (Throwable) null, 4, (Object) null);
                                        userPreferencesRepository$postCurrentPreferences$1.L$0 = mutex;
                                        userPreferencesRepository$postCurrentPreferences$1.L$1 = null;
                                        userPreferencesRepository$postCurrentPreferences$1.L$2 = null;
                                        userPreferencesRepository$postCurrentPreferences$1.L$3 = null;
                                        userPreferencesRepository$postCurrentPreferences$1.L$4 = null;
                                        userPreferencesRepository$postCurrentPreferences$1.label = 3;
                                        if (hydrateFromServer(userPreferencesRepository$postCurrentPreferences$1) != obj2) {
                                            mutex2 = mutex;
                                            mutex = mutex2;
                                        }
                                        return obj2;
                                    }
                                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Preferences POST failed transiently (" + i3 + ")", (Throwable) null, 4, (Object) null);
                                } else {
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Synced user preferences");
                                }
                                mutex2 = mutex;
                                Unit unit2 = Unit.f27308a;
                                mutex2.mo15605p(null);
                                return unit2;
                            } catch (Throwable th3) {
                                th = th3;
                                mutex2 = mutex3;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        Mutex mutex4 = (Mutex) userPreferencesRepository$postCurrentPreferences$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex4;
                    }
                    if (this.authenticatorRepository.m5132g0().getValue() instanceof InterfaceC3808vu.a) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Skipping preferences POST — not authenticated");
                        mutex2 = mutex;
                        Unit unit22 = Unit.f27308a;
                        mutex2.mo15605p(null);
                        return unit22;
                    }
                    UserPreferencesUpdate buildPreferencesUpdate = UserPreferencesRepositoryKt.buildPreferencesUpdate(readPrivacy(), this.sharedPrefsManager.contains(PreferenceKeys.KEY_CLOUD_SYNC_ON) ? Boolean.valueOf(readCloud()) : null, this.sharedPrefsManager.contains(PreferenceKeys.KEY_LOCAL_DATA_POLICY) ? readLocalDataPolicy() : null);
                    UserManagementApi userManagementApi = this.userManagementApi;
                    UserPreference userPreference = new UserPreference(buildPreferencesUpdate, null, 2, null);
                    userPreferencesRepository$postCurrentPreferences$1.L$0 = mutex;
                    userPreferencesRepository$postCurrentPreferences$1.L$1 = null;
                    userPreferencesRepository$postCurrentPreferences$1.L$2 = null;
                    userPreferencesRepository$postCurrentPreferences$1.L$3 = null;
                    userPreferencesRepository$postCurrentPreferences$1.label = 2;
                    updateUserPreference = userManagementApi.updateUserPreference(userPreference, userPreferencesRepository$postCurrentPreferences$1);
                    if (updateUserPreference == obj2) {
                        return obj2;
                    }
                    o55Var = ((n55) updateUserPreference).f31929a;
                    int i32 = o55Var.f33015v;
                    if (o55Var.f33011U) {
                    }
                    mutex2 = mutex;
                    Unit unit222 = Unit.f27308a;
                    mutex2.mo15605p(null);
                    return unit222;
                }
            }
            if (this.authenticatorRepository.m5132g0().getValue() instanceof InterfaceC3808vu.a) {
            }
        } catch (Throwable th4) {
            Mutex mutex5 = mutex;
            th = th4;
            mutex2 = mutex5;
            mutex2.mo15605p(null);
            throw th;
        }
        userPreferencesRepository$postCurrentPreferences$1 = new UserPreferencesRepository$postCurrentPreferences$1(this, nv0Var);
        Object obj3 = userPreferencesRepository$postCurrentPreferences$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = userPreferencesRepository$postCurrentPreferences$1.label;
        if (i != 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean readCloud() {
        return this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_CLOUD_SYNC_ON, CloudSyncDefaults.INSTANCE.resolveDefault(Boolean.valueOf(readPrivacy())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalDataPolicy readLocalDataPolicy() {
        return LocalDataPolicy.INSTANCE.fromWire(this.sharedPrefsManager.getString(PreferenceKeys.KEY_LOCAL_DATA_POLICY, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean readPrivacy() {
        return this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_PRIVACY_MODE_ON, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshFromLocal() {
        this._privacyMode.setValue(Boolean.valueOf(readPrivacy()));
        this._cloudSync.setValue(Boolean.valueOf(readCloud()));
        synchronized (this.localDataPolicyCommitLock) {
            this._localDataPolicy.setValue(readLocalDataPolicy());
        }
    }

    private final void setPreference(String key, MutableStateFlow<Boolean> flow, boolean enabled) {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, key, enabled, false, 4, null);
        flow.setValue(Boolean.valueOf(enabled));
        BuildersKt.m15240d(this.postScope, null, null, new UserPreferencesRepository$setPreference$1(this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeLocalDataPolicy(LocalDataPolicy policy) {
        synchronized (this.localDataPolicyCommitLock) {
            SharedPrefsManager.putString$default(this.sharedPrefsManager, PreferenceKeys.KEY_LOCAL_DATA_POLICY, policy.getWireValue(), false, 4, null);
            this._localDataPolicy.setValue(policy);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchServerPrivacyMode(nv0<? super Boolean> nv0Var) {
        UserPreferencesRepository$fetchServerPrivacyMode$1 userPreferencesRepository$fetchServerPrivacyMode$1;
        int i;
        ServerPreferences serverPreferences;
        if (nv0Var instanceof UserPreferencesRepository$fetchServerPrivacyMode$1) {
            userPreferencesRepository$fetchServerPrivacyMode$1 = (UserPreferencesRepository$fetchServerPrivacyMode$1) nv0Var;
            int i2 = userPreferencesRepository$fetchServerPrivacyMode$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                userPreferencesRepository$fetchServerPrivacyMode$1.label = i2 - Integer.MIN_VALUE;
                Object obj = userPreferencesRepository$fetchServerPrivacyMode$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = userPreferencesRepository$fetchServerPrivacyMode$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    userPreferencesRepository$fetchServerPrivacyMode$1.label = 1;
                    obj = fetchServerPreferences(userPreferencesRepository$fetchServerPrivacyMode$1);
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
                serverPreferences = (ServerPreferences) obj;
                if (serverPreferences == null) {
                    return serverPreferences.getPrivacyMode();
                }
                return null;
            }
        }
        userPreferencesRepository$fetchServerPrivacyMode$1 = new UserPreferencesRepository$fetchServerPrivacyMode$1(this, nv0Var);
        Object obj3 = userPreferencesRepository$fetchServerPrivacyMode$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = userPreferencesRepository$fetchServerPrivacyMode$1.label;
        if (i != 0) {
        }
        serverPreferences = (ServerPreferences) obj3;
        if (serverPreferences == null) {
        }
    }

    public final StateFlow<Boolean> getCloudSync() {
        return this.cloudSync;
    }

    public final StateFlow<LocalDataPolicy> getLocalDataPolicy() {
        return this.localDataPolicy;
    }

    public final StateFlow<Boolean> getPrivacyMode() {
        return this.privacyMode;
    }

    public final Boolean localPrivacyModeEnabled() {
        String m5142q0 = this.authenticatorRepository.m5142q0();
        if (m5142q0 == null) {
            return null;
        }
        return this.sharedPrefsManager.getBooleanForUserOrNull(m5142q0, PreferenceKeys.KEY_PRIVACY_MODE_ON);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object resolveServerShareData(nv0<? super ServerShareData> nv0Var) {
        UserPreferencesRepository$resolveServerShareData$1 userPreferencesRepository$resolveServerShareData$1;
        int i;
        ServerPreferences serverPreferences;
        if (nv0Var instanceof UserPreferencesRepository$resolveServerShareData$1) {
            userPreferencesRepository$resolveServerShareData$1 = (UserPreferencesRepository$resolveServerShareData$1) nv0Var;
            int i2 = userPreferencesRepository$resolveServerShareData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                userPreferencesRepository$resolveServerShareData$1.label = i2 - Integer.MIN_VALUE;
                Object obj = userPreferencesRepository$resolveServerShareData$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = userPreferencesRepository$resolveServerShareData$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    userPreferencesRepository$resolveServerShareData$1.label = 1;
                    obj = fetchServerPreferences(userPreferencesRepository$resolveServerShareData$1);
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
                serverPreferences = (ServerPreferences) obj;
                if (serverPreferences != null) {
                    return ServerShareData.Unavailable.INSTANCE;
                }
                Boolean shareData = serverPreferences.getShareData();
                if (shareData != null) {
                    return new ServerShareData.Stored(shareData.booleanValue());
                }
                return serverPreferences.getPrivacyMode() != null ? new ServerShareData.Stored(!r4.booleanValue()) : ServerShareData.NoOpinion.INSTANCE;
            }
        }
        userPreferencesRepository$resolveServerShareData$1 = new UserPreferencesRepository$resolveServerShareData$1(this, nv0Var);
        Object obj3 = userPreferencesRepository$resolveServerShareData$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = userPreferencesRepository$resolveServerShareData$1.label;
        if (i != 0) {
        }
        serverPreferences = (ServerPreferences) obj3;
        if (serverPreferences != null) {
        }
    }

    public final void setCloudSync(boolean enabled) {
        setPreference(PreferenceKeys.KEY_CLOUD_SYNC_ON, this._cloudSync, enabled);
    }

    public final void setLocalDataPolicy(LocalDataPolicy policy) {
        policy.getClass();
        writeLocalDataPolicy(policy);
        BuildersKt.m15240d(this.postScope, null, null, new UserPreferencesRepository$setLocalDataPolicy$1(this, null), 3);
    }

    public final void setPrivacyMode(boolean enabled) {
        setPreference(PreferenceKeys.KEY_PRIVACY_MODE_ON, this._privacyMode, enabled);
    }

    public final Object syncLocalDataPolicyIfChanged(nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new UserPreferencesRepository$syncLocalDataPolicyIfChanged$2(this, null), nv0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: syncOnOpen-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22685syncOnOpenIoAF18A(nv0<? super Result<Unit>> nv0Var) {
        UserPreferencesRepository$syncOnOpen$1 userPreferencesRepository$syncOnOpen$1;
        int i;
        if (nv0Var instanceof UserPreferencesRepository$syncOnOpen$1) {
            userPreferencesRepository$syncOnOpen$1 = (UserPreferencesRepository$syncOnOpen$1) nv0Var;
            int i2 = userPreferencesRepository$syncOnOpen$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                userPreferencesRepository$syncOnOpen$1.label = i2 - Integer.MIN_VALUE;
                Object obj = userPreferencesRepository$syncOnOpen$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = userPreferencesRepository$syncOnOpen$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    UserPreferencesRepository$syncOnOpen$2 userPreferencesRepository$syncOnOpen$2 = new UserPreferencesRepository$syncOnOpen$2(this, null);
                    userPreferencesRepository$syncOnOpen$1.label = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, userPreferencesRepository$syncOnOpen$2, userPreferencesRepository$syncOnOpen$1);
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
        userPreferencesRepository$syncOnOpen$1 = new UserPreferencesRepository$syncOnOpen$1(this, nv0Var);
        Object obj2 = userPreferencesRepository$syncOnOpen$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = userPreferencesRepository$syncOnOpen$1.label;
        if (i != 0) {
        }
        return ((Result) obj2).f27296d;
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/data/preferences/UserPreferencesRepository$Companion;", "", "<init>", "()V", "TERMINAL_REJECTION_CODES", "", "", "getTERMINAL_REJECTION_CODES", "()Ljava/util/Set;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<Integer> getTERMINAL_REJECTION_CODES() {
            return UserPreferencesRepository.TERMINAL_REJECTION_CODES;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.java =====
package com.wispr.data.preferences;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.preferences.UserPreferencesRepositoryKt", m19201f = "UserPreferencesRepository.kt", m19202l = {639, 641, 642}, m19203m = "syncLocalDataPolicyDecision", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserPreferencesRepositoryKt$syncLocalDataPolicyDecision$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;

    public UserPreferencesRepositoryKt$syncLocalDataPolicyDecision$1(nv0<? super UserPreferencesRepositoryKt$syncLocalDataPolicyDecision$1> nv0Var) {
        super(nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UserPreferencesRepositoryKt.syncLocalDataPolicyDecision(null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepositoryKt.java =====
package com.wispr.data.preferences;

import com.wispr.data.preferences.LocalDataPolicyCommit;
import com.wispr.data.retention.LocalDataPolicy;
import com.wispr.data.sync.SyncResources;
import com.wispr.flow.openapi.models.UserPreferencesUpdate;
import com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter;
import com.wispr.shared.preferences.PreferenceKeys;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p000.nv0;
import p000.ra0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a3\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u008a\u0001\u0010 \u001a\u00020\u00022\u001e\u0010\u001a\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00172\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001b2\u001e\u0010\u001d\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00172(\u0010\u001f\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u001eH\u0080@¢\u0006\u0004\b \u0010!\u001a)\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010$\u001a\u00020\nH\u0000¢\u0006\u0004\b&\u0010'\u001aE\u0010-\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\u00192\b\u0010)\u001a\u0004\u0018\u00010\u00192\b\u0010*\u001a\u0004\u0018\u00010\u00192\u0006\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0000¢\u0006\u0004\b-\u0010.\u001aY\u00103\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010$\u001a\u00020\n2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u0002000\u00172\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002000\u0017H\u0000¢\u0006\u0004\b3\u00104¨\u00065"}, m14736d2 = {"Lcom/wispr/data/preferences/PreferenceState;", "local", "", "serverPrivacy", "serverCloud", "isFirstSync", "reconcilePreferences", "(Lcom/wispr/data/preferences/PreferenceState;Ljava/lang/Boolean;Ljava/lang/Boolean;Z)Lcom/wispr/data/preferences/PreferenceState;", "privacyMode", "cloudSync", "Lcom/wispr/data/retention/LocalDataPolicy;", PreferenceKeys.KEY_LOCAL_DATA_POLICY, "Lcom/wispr/flow/openapi/models/UserPreferencesUpdate;", "buildPreferencesUpdate", "(ZLjava/lang/Boolean;Lcom/wispr/data/retention/LocalDataPolicy;)Lcom/wispr/flow/openapi/models/UserPreferencesUpdate;", "Lcom/wispr/flow/openapi/models/UserPreferencesUpdate$LocalDataPolicy;", "toUpdateEnum", "(Lcom/wispr/data/retention/LocalDataPolicy;)Lcom/wispr/flow/openapi/models/UserPreferencesUpdate$LocalDataPolicy;", "", CustomerIOPushNotificationHandler.BODY_KEY, "Lcom/wispr/data/preferences/ServerPreferences;", "parseServerPreferences", "(Ljava/lang/Object;)Lcom/wispr/data/preferences/ServerPreferences;", "Lkotlin/Function1;", "Lnv0;", "", "readServerMarker", "Lkotlin/Function0;", "readStoredMarker", "fetchServerPrefs", "Lkotlin/Function3;", KeepAliveFirstTextInserter.STEP_COMMIT, "syncLocalDataPolicyDecision", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lu52;Lnv0;)Ljava/lang/Object;", "committable", "fetchedPolicy", "currentPolicy", "Lcom/wispr/data/preferences/LocalDataPolicyCommit;", "resolveLocalDataPolicyCommit", "(ZLcom/wispr/data/retention/LocalDataPolicy;Lcom/wispr/data/retention/LocalDataPolicy;)Lcom/wispr/data/preferences/LocalDataPolicyCommit;", "accountAtStart", "liveAccount", "suspendedAccount", "stillSuspended", "policyAtStart", "isLocalDataPolicyCommittable", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/wispr/data/retention/LocalDataPolicy;Lcom/wispr/data/retention/LocalDataPolicy;)Z", "serverMarker", "", "writeMarker", "adopt", "commitLocalDataPolicy", "(ZLjava/lang/String;Lcom/wispr/data/retention/LocalDataPolicy;Lcom/wispr/data/retention/LocalDataPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class UserPreferencesRepositoryKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LocalDataPolicy.values().length];
            try {
                iArr[LocalDataPolicy.StoreNormally.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocalDataPolicy.DeleteAfter24h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LocalDataPolicy.NeverStore.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final UserPreferencesUpdate buildPreferencesUpdate(boolean z, Boolean bool, LocalDataPolicy localDataPolicy) {
        return new UserPreferencesUpdate(Boolean.valueOf(z), null, bool, null, null, null, null, null, null, null, null, null, localDataPolicy != null ? toUpdateEnum(localDataPolicy) : null, null, null, null, null, null, 258042, null);
    }

    public static /* synthetic */ UserPreferencesUpdate buildPreferencesUpdate$default(boolean z, Boolean bool, LocalDataPolicy localDataPolicy, int i, Object obj) {
        if ((i & 4) != 0) {
            localDataPolicy = null;
        }
        return buildPreferencesUpdate(z, bool, localDataPolicy);
    }

    public static final boolean commitLocalDataPolicy(boolean z, String str, LocalDataPolicy localDataPolicy, LocalDataPolicy localDataPolicy2, Function1<? super String, Unit> function1, Function1<? super LocalDataPolicy, Unit> function12) {
        str.getClass();
        localDataPolicy2.getClass();
        function1.getClass();
        function12.getClass();
        LocalDataPolicyCommit resolveLocalDataPolicyCommit = resolveLocalDataPolicyCommit(z, localDataPolicy, localDataPolicy2);
        if (Intrinsics.m14858c(resolveLocalDataPolicyCommit, LocalDataPolicyCommit.Discard.INSTANCE)) {
            return false;
        }
        if (Intrinsics.m14858c(resolveLocalDataPolicyCommit, LocalDataPolicyCommit.AdvanceMarkerOnly.INSTANCE)) {
            function1.invoke(str);
            return false;
        }
        if (!(resolveLocalDataPolicyCommit instanceof LocalDataPolicyCommit.Adopt)) {
            ra0.m18540d();
            return false;
        }
        function1.invoke(str);
        function12.invoke(((LocalDataPolicyCommit.Adopt) resolveLocalDataPolicyCommit).getPolicy());
        return true;
    }

    public static final boolean isLocalDataPolicyCommittable(String str, String str2, String str3, boolean z, LocalDataPolicy localDataPolicy, LocalDataPolicy localDataPolicy2) {
        localDataPolicy.getClass();
        localDataPolicy2.getClass();
        if (str2 == null) {
            str2 = z ? str3 : null;
        }
        return str != null && str.equals(str2) && localDataPolicy2 == localDataPolicy;
    }

    public static final ServerPreferences parseServerPreferences(Object obj) {
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get(SyncResources.PREFERENCES) : null;
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 == null) {
            return null;
        }
        Object obj3 = map2.get("privacy_mode");
        Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
        Object obj4 = map2.get("cloud_sync");
        Boolean bool2 = obj4 instanceof Boolean ? (Boolean) obj4 : null;
        Object obj5 = map2.get("local_data_policy");
        String str = obj5 instanceof String ? (String) obj5 : null;
        LocalDataPolicy fromWire = str != null ? LocalDataPolicy.INSTANCE.fromWire(str) : null;
        Object obj6 = map2.get("share_data");
        return new ServerPreferences(bool, bool2, fromWire, obj6 instanceof Boolean ? (Boolean) obj6 : null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if ((r1 != null ? r1.booleanValue() : false) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final PreferenceState reconcilePreferences(PreferenceState preferenceState, Boolean bool, Boolean bool2, boolean z) {
        boolean booleanValue;
        preferenceState.getClass();
        if (z) {
            if (!preferenceState.getPrivacyMode()) {
                booleanValue = false;
            }
            booleanValue = true;
        } else {
            booleanValue = bool != null ? bool.booleanValue() : preferenceState.getPrivacyMode();
        }
        return new PreferenceState(booleanValue, bool2 != null ? bool2.booleanValue() : preferenceState.getCloudSync());
    }

    public static final LocalDataPolicyCommit resolveLocalDataPolicyCommit(boolean z, LocalDataPolicy localDataPolicy, LocalDataPolicy localDataPolicy2) {
        localDataPolicy2.getClass();
        return !z ? LocalDataPolicyCommit.Discard.INSTANCE : (localDataPolicy == null || localDataPolicy == localDataPolicy2) ? LocalDataPolicyCommit.AdvanceMarkerOnly.INSTANCE : new LocalDataPolicyCommit.Adopt(localDataPolicy);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008c, code lost:
    
        if (r11 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object syncLocalDataPolicyDecision(Function1<? super nv0<? super String>, ? extends Object> function1, Function0<String> function0, Function1<? super nv0<? super ServerPreferences>, ? extends Object> function12, u52 u52Var, nv0<? super Boolean> nv0Var) {
        UserPreferencesRepositoryKt$syncLocalDataPolicyDecision$1 userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i;
        String str;
        u52 u52Var2;
        ServerPreferences serverPreferences;
        if (nv0Var instanceof UserPreferencesRepositoryKt$syncLocalDataPolicyDecision$1) {
            userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1 = (UserPreferencesRepositoryKt$syncLocalDataPolicyDecision$1) nv0Var;
            int i2 = userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.label = i2 - Integer.MIN_VALUE;
                obj = userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.result;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i = userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$0 = null;
                    userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$1 = function0;
                    userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$2 = function12;
                    userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$3 = u52Var;
                    userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.label = 1;
                    obj = function1.invoke(userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            AbstractC3244b.m14748b(obj);
                            return obj;
                        }
                        str = (String) userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$4;
                        u52Var2 = (u52) userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$3;
                        AbstractC3244b.m14748b(obj);
                        serverPreferences = (ServerPreferences) obj;
                        if (serverPreferences != null) {
                            return Boolean.FALSE;
                        }
                        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$0 = null;
                        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$1 = null;
                        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$2 = null;
                        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$3 = null;
                        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$4 = null;
                        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$5 = null;
                        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.label = 3;
                        Object invoke = u52Var2.invoke(str, serverPreferences, userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1);
                        return invoke == coroutineSingletons ? coroutineSingletons : invoke;
                    }
                    u52Var = (u52) userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$3;
                    function12 = (Function1) userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$2;
                    function0 = (Function0) userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$1;
                    AbstractC3244b.m14748b(obj);
                }
                str = (String) obj;
                if (str == null && !str.equals(function0.invoke())) {
                    userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$0 = null;
                    userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$1 = null;
                    userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$2 = null;
                    userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$3 = u52Var;
                    userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$4 = str;
                    userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.label = 2;
                    obj = function12.invoke(userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1);
                    if (obj != coroutineSingletons) {
                        u52Var2 = u52Var;
                        serverPreferences = (ServerPreferences) obj;
                        if (serverPreferences != null) {
                        }
                    }
                }
                return Boolean.FALSE;
            }
        }
        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1 = new UserPreferencesRepositoryKt$syncLocalDataPolicyDecision$1(nv0Var);
        obj = userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.label;
        if (i != 0) {
        }
        str = (String) obj;
        if (str == null) {
            return Boolean.FALSE;
        }
        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$0 = null;
        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$1 = null;
        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$2 = null;
        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$3 = u52Var;
        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.L$4 = str;
        userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1.label = 2;
        obj = function12.invoke(userPreferencesRepositoryKt$syncLocalDataPolicyDecision$1);
        if (obj != coroutineSingletons) {
        }
    }

    private static final UserPreferencesUpdate.LocalDataPolicy toUpdateEnum(LocalDataPolicy localDataPolicy) {
        int i = WhenMappings.$EnumSwitchMapping$0[localDataPolicy.ordinal()];
        if (i == 1) {
            return UserPreferencesUpdate.LocalDataPolicy.StoreNormally;
        }
        if (i == 2) {
            return UserPreferencesUpdate.LocalDataPolicy.DeleteAfter24h;
        }
        if (i == 3) {
            return UserPreferencesUpdate.LocalDataPolicy.NeverStore;
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/data/preferences/UserPreferencesRepository_Factory.java =====
package com.wispr.data.preferences;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class UserPreferencesRepository_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 sharedPrefsManagerProvider;

    private UserPreferencesRepository_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.sharedPrefsManagerProvider = xw4Var;
        this.authenticatorRepositoryProvider = xw4Var2;
    }

    public static UserPreferencesRepository_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new UserPreferencesRepository_Factory(xw4Var, xw4Var2);
    }

    public static UserPreferencesRepository newInstance(SharedPrefsManager sharedPrefsManager, AuthenticatorRepository authenticatorRepository) {
        return new UserPreferencesRepository(sharedPrefsManager, authenticatorRepository);
    }

    @Override // p000.yw4
    public UserPreferencesRepository get() {
        return newInstance((SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/data/preferences/UserScopedPreferencesCoordinator$start$1.java =====
package com.wispr.data.preferences;

import com.wispr.auth.AuthenticatorRepository;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import p000.InterfaceC3808vu;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.preferences.UserScopedPreferencesCoordinator$start$1", m19201f = "UserScopedPreferencesCoordinator.kt", m19202l = {48, 49}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserScopedPreferencesCoordinator$start$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ UserScopedPreferencesCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserScopedPreferencesCoordinator$start$1(UserScopedPreferencesCoordinator userScopedPreferencesCoordinator, nv0<? super UserScopedPreferencesCoordinator$start$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = userScopedPreferencesCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new UserScopedPreferencesCoordinator$start$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((UserScopedPreferencesCoordinator$start$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        if (r6.collect(r1, r5) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        if (r6.m5112O(r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AuthenticatorRepository authenticatorRepository;
        AuthenticatorRepository authenticatorRepository2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            authenticatorRepository = this.this$0.authenticatorRepository;
            this.label = 1;
        } else {
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                l61.m15835b();
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        authenticatorRepository2 = this.this$0.authenticatorRepository;
        StateFlow<InterfaceC3808vu> m5132g0 = authenticatorRepository2.m5132g0();
        final UserScopedPreferencesCoordinator userScopedPreferencesCoordinator = this.this$0;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.data.preferences.UserScopedPreferencesCoordinator$start$1.1
            public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                UserScopedPreferencesCoordinator.this.onAuthStatus$Flow_App_shared(interfaceC3808vu);
                return Unit.f27308a;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                return emit((InterfaceC3808vu) obj2, (nv0<? super Unit>) nv0Var);
            }
        };
        this.label = 2;
    }
}

// ===== FILE: com/wispr/data/preferences/UserScopedPreferencesCoordinator$start$2.java =====
package com.wispr.data.preferences;

import com.wispr.auth.AuthenticatorRepository;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.preferences.UserScopedPreferencesCoordinator$start$2", m19201f = "UserScopedPreferencesCoordinator.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_ARMENIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class UserScopedPreferencesCoordinator$start$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ UserScopedPreferencesCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserScopedPreferencesCoordinator$start$2(UserScopedPreferencesCoordinator userScopedPreferencesCoordinator, nv0<? super UserScopedPreferencesCoordinator$start$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = userScopedPreferencesCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new UserScopedPreferencesCoordinator$start$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((UserScopedPreferencesCoordinator$start$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthenticatorRepository authenticatorRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            authenticatorRepository = this.this$0.authenticatorRepository;
            SharedFlow<Unit> m5136k0 = authenticatorRepository.m5136k0();
            final UserScopedPreferencesCoordinator userScopedPreferencesCoordinator = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.data.preferences.UserScopedPreferencesCoordinator$start$2.1
                public final Object emit(Unit unit, nv0<? super Unit> nv0Var) {
                    UserScopedPreferencesCoordinator.this.onExplicitSignOut$Flow_App_shared();
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit((Unit) obj2, (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (m5136k0.collect(flowCollector, this) == coroutineSingletons) {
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
}

// ===== FILE: com/wispr/data/preferences/UserScopedPreferencesCoordinator.java =====
package com.wispr.data.preferences;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.flowbar.BubbleEligibilityGate;
import com.wispr.data.styles.StylePersonalizationPrefsKt;
import com.wispr.data.styles.StylePersonalizationSnapshot;
import com.wispr.data.styles.StylePersonalizationState;
import com.wispr.shared.preferences.PreferenceKeys;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.AbstractC3253e;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import p000.InterfaceC3808vu;
import p000.ra0;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0010\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/data/preferences/UserScopedPreferencesCoordinator;", "", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/auth/AuthenticatorRepository;)V", "", "start", "()V", "Lvu;", "status", "onAuthStatus$Flow_App_shared", "(Lvu;)V", "onAuthStatus", "onExplicitSignOut$Flow_App_shared", "onExplicitSignOut", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class UserScopedPreferencesCoordinator {
    private final AuthenticatorRepository authenticatorRepository;
    private final CoroutineScope scope;
    private final SharedPrefsManager sharedPrefsManager;
    private final AtomicBoolean started;

    public UserScopedPreferencesCoordinator(SharedPrefsManager sharedPrefsManager, AuthenticatorRepository authenticatorRepository) {
        sharedPrefsManager.getClass();
        authenticatorRepository.getClass();
        this.sharedPrefsManager = sharedPrefsManager;
        this.authenticatorRepository = authenticatorRepository;
        this.scope = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) SupervisorKt.m15376b(), Dispatchers.f28594a));
        this.started = new AtomicBoolean(false);
    }

    public final void onAuthStatus$Flow_App_shared(InterfaceC3808vu status) {
        status.getClass();
        Objects.checkIndex(0, 4);
        if (status != null) {
            if (status instanceof InterfaceC3808vu.a) {
                String m5142q0 = this.authenticatorRepository.m5142q0();
                if (m5142q0 != null) {
                    this.sharedPrefsManager.bindUser(m5142q0);
                    this.sharedPrefsManager.setDurableSignedInIdentity(true);
                    BubbleEligibilityGate.INSTANCE.seedOnboardingComplete(this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, false));
                    StylePersonalizationState.INSTANCE.seed(StylePersonalizationPrefsKt.readStylePersonalizationSnapshot(this.sharedPrefsManager, m5142q0));
                    return;
                }
                return;
            }
            if (status instanceof InterfaceC3808vu.b) {
                this.sharedPrefsManager.unbindUser();
                StylePersonalizationState.INSTANCE.seed(StylePersonalizationSnapshot.INSTANCE.getSIGNED_OUT());
                return;
            } else if (status instanceof InterfaceC3808vu.c) {
                return;
            }
        }
        ra0.m18540d();
    }

    public final void onExplicitSignOut$Flow_App_shared() {
        this.sharedPrefsManager.setDurableSignedInIdentity(false);
    }

    public final void start() {
        if (this.started.compareAndSet(false, true)) {
            BuildersKt.m15240d(this.scope, null, null, new UserScopedPreferencesCoordinator$start$1(this, null), 3);
            BuildersKt.m15240d(this.scope, null, null, new UserScopedPreferencesCoordinator$start$2(this, null), 3);
        }
    }
}

// ===== FILE: com/wispr/data/preferences/UserScopedPreferencesCoordinator_Factory.java =====
package com.wispr.data.preferences;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class UserScopedPreferencesCoordinator_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 sharedPrefsManagerProvider;

    private UserScopedPreferencesCoordinator_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.sharedPrefsManagerProvider = xw4Var;
        this.authenticatorRepositoryProvider = xw4Var2;
    }

    public static UserScopedPreferencesCoordinator_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new UserScopedPreferencesCoordinator_Factory(xw4Var, xw4Var2);
    }

    public static UserScopedPreferencesCoordinator newInstance(SharedPrefsManager sharedPrefsManager, AuthenticatorRepository authenticatorRepository) {
        return new UserScopedPreferencesCoordinator(sharedPrefsManager, authenticatorRepository);
    }

    @Override // p000.yw4
    public UserScopedPreferencesCoordinator get() {
        return newInstance((SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}
