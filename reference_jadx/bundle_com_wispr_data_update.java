
// ===== FILE: com/wispr/data/update/PostUpdateDetector.java =====
package com.wispr.data.update;

import android.content.SharedPreferences;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.update.PostUpdateState;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.util.AuthStorageTelemetry;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import p000.kl4;
import p000.vk0;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ3\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\nH\u0001b\u0002\b\u0016¢\u0006\u0002\b\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u0019¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/data/update/PostUpdateDetector;", "", "sharedPrefsManager", "Lcom/wispr/data/preferences/SharedPrefsManager;", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;)V", "Ljavax/inject/Inject;", "markAndCheckPostUpdate", "Lcom/wispr/data/update/PostUpdateState;", "currentVersionCode", "", "recordInAppUpdateDownloaded", "", "versionCode", "clearInAppUpdateMarker", "recordPackageReplaced", "classify", "current", AuthStorageTelemetry.Outcome.STORED, "packageReplaced", "inAppUpdate", "classify$Flow_App_shared", "Landroidx/annotation/VisibleForTesting;", "Companion", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PostUpdateDetector {
    public static final int ABSENT_VERSION_CODE = -1;
    private final SharedPrefsManager sharedPrefsManager;

    public PostUpdateDetector(SharedPrefsManager sharedPrefsManager) {
        sharedPrefsManager.getClass();
        this.sharedPrefsManager = sharedPrefsManager;
    }

    public static /* synthetic */ PostUpdateState classify$Flow_App_shared$default(PostUpdateDetector postUpdateDetector, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i4 = -1;
        }
        return postUpdateDetector.classify$Flow_App_shared(i, i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clearInAppUpdateMarker$lambda$0(SharedPreferences.Editor editor) {
        editor.getClass();
        editor.remove(PreferenceKeys.KEY_IN_APP_UPDATE_VERSION_CODE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit markAndCheckPostUpdate$lambda$0(int i, SharedPreferences.Editor editor) {
        editor.getClass();
        editor.putInt(PreferenceKeys.KEY_LAST_RUN_VERSION_CODE, i);
        editor.remove(PreferenceKeys.KEY_PACKAGE_REPLACED_VERSION_CODE);
        editor.remove(PreferenceKeys.KEY_IN_APP_UPDATE_VERSION_CODE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recordInAppUpdateDownloaded$lambda$0(int i, SharedPreferences.Editor editor) {
        editor.getClass();
        editor.putInt(PreferenceKeys.KEY_IN_APP_UPDATE_VERSION_CODE, i);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recordPackageReplaced$lambda$0(int i, SharedPreferences.Editor editor) {
        editor.getClass();
        editor.putInt(PreferenceKeys.KEY_PACKAGE_REPLACED_VERSION_CODE, i);
        return Unit.f27308a;
    }

    public final PostUpdateState classify$Flow_App_shared(int current, int stored, int packageReplaced, int inAppUpdate) {
        int i;
        PostUpdateState postUpdateState;
        if (stored == -1 && packageReplaced == current) {
            i = current;
            postUpdateState = new PostUpdateState.Updated(null, i, false, 4, null);
        } else {
            i = current;
            if (stored == -1) {
                postUpdateState = PostUpdateState.FirstInstall.INSTANCE;
            } else if (stored < i) {
                PostUpdateState.Updated updated = new PostUpdateState.Updated(Integer.valueOf(stored), i, false, 4, null);
                i = i;
                postUpdateState = updated;
            } else {
                postUpdateState = PostUpdateState.Unchanged.INSTANCE;
            }
        }
        return ((postUpdateState instanceof PostUpdateState.Updated) && inAppUpdate == i) ? PostUpdateState.Updated.copy$default((PostUpdateState.Updated) postUpdateState, null, 0, true, 3, null) : postUpdateState;
    }

    public final void clearInAppUpdateMarker() {
        this.sharedPrefsManager.editInstallScoped(true, new kl4(3));
    }

    public final synchronized PostUpdateState markAndCheckPostUpdate(int currentVersionCode) {
        PostUpdateState classify$Flow_App_shared;
        classify$Flow_App_shared = classify$Flow_App_shared(currentVersionCode, this.sharedPrefsManager.getInt(PreferenceKeys.KEY_LAST_RUN_VERSION_CODE, -1), this.sharedPrefsManager.getInt(PreferenceKeys.KEY_PACKAGE_REPLACED_VERSION_CODE, -1), this.sharedPrefsManager.getInt(PreferenceKeys.KEY_IN_APP_UPDATE_VERSION_CODE, -1));
        SharedPrefsManager sharedPrefsManager = this.sharedPrefsManager;
        vk0 vk0Var = new vk0(10);
        vk0Var.f40457e = currentVersionCode;
        VarHandle.storeStoreFence();
        sharedPrefsManager.editInstallScoped(true, vk0Var);
        return classify$Flow_App_shared;
    }

    public final void recordInAppUpdateDownloaded(int versionCode) {
        SharedPrefsManager sharedPrefsManager = this.sharedPrefsManager;
        vk0 vk0Var = new vk0(12);
        vk0Var.f40457e = versionCode;
        VarHandle.storeStoreFence();
        sharedPrefsManager.editInstallScoped(true, vk0Var);
    }

    public final void recordPackageReplaced(int currentVersionCode) {
        SharedPrefsManager sharedPrefsManager = this.sharedPrefsManager;
        vk0 vk0Var = new vk0(11);
        vk0Var.f40457e = currentVersionCode;
        VarHandle.storeStoreFence();
        sharedPrefsManager.editInstallScoped(true, vk0Var);
    }
}

// ===== FILE: com/wispr/data/update/PostUpdateDetector_Factory.java =====
package com.wispr.data.update;

import com.wispr.data.preferences.SharedPrefsManager;
import p000.xw4;

/* loaded from: classes2.dex */
public final class PostUpdateDetector_Factory implements xw4 {
    private final xw4 sharedPrefsManagerProvider;

    private PostUpdateDetector_Factory(xw4 xw4Var) {
        this.sharedPrefsManagerProvider = xw4Var;
    }

    public static PostUpdateDetector_Factory create(xw4 xw4Var) {
        return new PostUpdateDetector_Factory(xw4Var);
    }

    public static PostUpdateDetector newInstance(SharedPrefsManager sharedPrefsManager) {
        return new PostUpdateDetector(sharedPrefsManager);
    }

    @Override // p000.yw4
    public PostUpdateDetector get() {
        return newInstance((SharedPrefsManager) this.sharedPrefsManagerProvider.get());
    }
}

// ===== FILE: com/wispr/data/update/PostUpdateState.java =====
package com.wispr.data.update;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/update/PostUpdateState;", "", "FirstInstall", "Unchanged", "Updated", "Lcom/wispr/data/update/PostUpdateState$FirstInstall;", "Lcom/wispr/data/update/PostUpdateState$Unchanged;", "Lcom/wispr/data/update/PostUpdateState$Updated;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface PostUpdateState {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/update/PostUpdateState$FirstInstall;", "Lcom/wispr/data/update/PostUpdateState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class FirstInstall implements PostUpdateState {
        public static final FirstInstall INSTANCE = new FirstInstall();

        private FirstInstall() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FirstInstall);
        }

        public int hashCode() {
            return -1588606102;
        }

        public String toString() {
            return "FirstInstall";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/update/PostUpdateState$Unchanged;", "Lcom/wispr/data/update/PostUpdateState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Unchanged implements PostUpdateState {
        public static final Unchanged INSTANCE = new Unchanged();

        private Unchanged() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unchanged);
        }

        public int hashCode() {
            return -730481732;
        }

        public String toString() {
            return "Unchanged";
        }
    }

    @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J.\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/data/update/PostUpdateState$Updated;", "Lcom/wispr/data/update/PostUpdateState;", "from", "", "to", "viaInAppUpdate", "", "<init>", "(Ljava/lang/Integer;IZ)V", "getFrom", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTo", "()I", "getViaInAppUpdate", "()Z", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;IZ)Lcom/wispr/data/update/PostUpdateState$Updated;", "equals", "other", "", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Updated implements PostUpdateState {
        private final Integer from;
        private final int to;
        private final boolean viaInAppUpdate;

        public Updated(Integer num, int i, boolean z) {
            this.from = num;
            this.to = i;
            this.viaInAppUpdate = z;
        }

        public static /* synthetic */ Updated copy$default(Updated updated, Integer num, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = updated.from;
            }
            if ((i2 & 2) != 0) {
                i = updated.to;
            }
            if ((i2 & 4) != 0) {
                z = updated.viaInAppUpdate;
            }
            return updated.copy(num, i, z);
        }

        /* renamed from: component1, reason: from getter */
        public final Integer getFrom() {
            return this.from;
        }

        /* renamed from: component2, reason: from getter */
        public final int getTo() {
            return this.to;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getViaInAppUpdate() {
            return this.viaInAppUpdate;
        }

        public final Updated copy(Integer from, int to, boolean viaInAppUpdate) {
            return new Updated(from, to, viaInAppUpdate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Updated)) {
                return false;
            }
            Updated updated = (Updated) other;
            return Intrinsics.m14858c(this.from, updated.from) && this.to == updated.to && this.viaInAppUpdate == updated.viaInAppUpdate;
        }

        public final Integer getFrom() {
            return this.from;
        }

        public final int getTo() {
            return this.to;
        }

        public final boolean getViaInAppUpdate() {
            return this.viaInAppUpdate;
        }

        public int hashCode() {
            Integer num = this.from;
            return Boolean.hashCode(this.viaInAppUpdate) + sx2.m19169a(this.to, (num == null ? 0 : num.hashCode()) * 31, 31);
        }

        public String toString() {
            Integer num = this.from;
            int i = this.to;
            boolean z = this.viaInAppUpdate;
            StringBuilder sb = new StringBuilder("Updated(from=");
            sb.append(num);
            sb.append(", to=");
            sb.append(i);
            sb.append(", viaInAppUpdate=");
            return AbstractC2387g.m11489k(sb, z, ")");
        }

        public /* synthetic */ Updated(Integer num, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(num, i, (i2 & 4) != 0 ? false : z);
        }
    }
}
