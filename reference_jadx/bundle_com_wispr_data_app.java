
// ===== FILE: com/wispr/data/app/AppInfo.java =====
package com.wispr.data.app;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import p000.db0;
import p000.ra0;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nB\u0017\b\u0012\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0004\b\u0006\u0010\rJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0000J\u0014\u0010\u0015\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0016\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J'\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\n\u0010\u001b\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/data/app/AppInfo;", "", "majorVersion", "", "minorVersion", "patchVersion", "<init>", "(III)V", "versionString", "", "(Ljava/lang/String;)V", "parts", "", "(Ljava/util/List;)V", "getMajorVersion", "()I", "getMinorVersion", "getPatchVersion", "isGreaterThan", "", "other", "equals", "hashCode", "component1", "component2", "component3", "copy", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class AppInfo {
    private final int majorVersion;
    private final int minorVersion;
    private final int patchVersion;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AppInfo(List<String> list) {
        this(r0, r2, r6.intValue());
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        String str = (String) CollectionsKt.m14759P(0, list);
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            ra0.m18545j("Invalid version format or non-integer major version.");
            throw null;
        }
        int intValue = intOrNull.intValue();
        String str2 = (String) CollectionsKt.m14759P(1, list);
        if (str2 == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null) {
            ra0.m18545j("Invalid version format or non-integer minor version.");
            throw null;
        }
        int intValue2 = intOrNull2.intValue();
        String str3 = (String) CollectionsKt.m14759P(2, list);
        if (str3 != null) {
            str3 = list.size() != 3 ? null : str3;
            if (str3 != null && (intOrNull3 = StringsKt.toIntOrNull(str3)) != null) {
                return;
            }
        }
        ra0.m18545j("Invalid version format or non-integer patch version.");
        throw null;
    }

    public static /* synthetic */ AppInfo copy$default(AppInfo appInfo, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = appInfo.majorVersion;
        }
        if ((i4 & 2) != 0) {
            i2 = appInfo.minorVersion;
        }
        if ((i4 & 4) != 0) {
            i3 = appInfo.patchVersion;
        }
        return appInfo.copy(i, i2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getMajorVersion() {
        return this.majorVersion;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMinorVersion() {
        return this.minorVersion;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPatchVersion() {
        return this.patchVersion;
    }

    public final AppInfo copy(int majorVersion, int minorVersion, int patchVersion) {
        return new AppInfo(majorVersion, minorVersion, patchVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AppInfo.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        other.getClass();
        AppInfo appInfo = (AppInfo) other;
        return this.majorVersion == appInfo.majorVersion && this.minorVersion == appInfo.minorVersion && this.patchVersion == appInfo.patchVersion;
    }

    public final int getMajorVersion() {
        return this.majorVersion;
    }

    public final int getMinorVersion() {
        return this.minorVersion;
    }

    public final int getPatchVersion() {
        return this.patchVersion;
    }

    public int hashCode() {
        return (((this.majorVersion * 31) + this.minorVersion) * 31) + this.patchVersion;
    }

    public final boolean isGreaterThan(AppInfo other) {
        other.getClass();
        int i = this.majorVersion;
        int i2 = other.majorVersion;
        if (i != i2) {
            return i > i2;
        }
        int i3 = this.minorVersion;
        int i4 = other.minorVersion;
        return i3 != i4 ? i3 > i4 : this.patchVersion > other.patchVersion;
    }

    public String toString() {
        int i = this.majorVersion;
        int i2 = this.minorVersion;
        return db0.m9163m(sx2.m19192x("AppInfo(majorVersion=", i, i2, ", minorVersion=", ", patchVersion="), this.patchVersion, ")");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppInfo(String str) {
        this((List<String>) StringsKt.m15176U(str, new char[]{'.'}, 6));
        str.getClass();
    }

    public AppInfo(int i, int i2, int i3) {
        this.majorVersion = i;
        this.minorVersion = i2;
        this.patchVersion = i3;
    }
}

// ===== FILE: com/wispr/data/app/AppRepo.java =====
package com.wispr.data.app;

import com.wispr.extension.StringExtensionsKt;
import com.wispr.shared.SharedBuildConfig;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\b\u0007\u001a\u0002\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bÊ\u0001\u0002\b\n¨\u0006\t"}, m14736d2 = {"Lcom/wispr/data/app/AppRepo;", "", "<init>", "()V", "Ljavax/inject/Inject;", "currentVersion", "Lcom/wispr/data/app/AppInfo;", "getCurrentVersion", "()Lcom/wispr/data/app/AppInfo;", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AppRepo {
    private final AppInfo currentVersion;

    public AppRepo() {
        SharedBuildConfig sharedBuildConfig = SharedBuildConfig.INSTANCE;
        this.currentVersion = new AppInfo(StringExtensionsKt.majorVersion(sharedBuildConfig.getVersionName()), StringExtensionsKt.minorVersion(sharedBuildConfig.getVersionName()), StringExtensionsKt.patchVersion(sharedBuildConfig.getVersionName()));
    }

    public final AppInfo getCurrentVersion() {
        return this.currentVersion;
    }
}

// ===== FILE: com/wispr/data/app/AppRepo_Factory.java =====
package com.wispr.data.app;

import p000.xw4;

/* loaded from: classes2.dex */
public final class AppRepo_Factory implements xw4 {

    public static final class InstanceHolder {
        static final AppRepo_Factory INSTANCE = new AppRepo_Factory();

        private InstanceHolder() {
        }
    }

    public static AppRepo_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppRepo newInstance() {
        return new AppRepo();
    }

    @Override // p000.yw4
    public AppRepo get() {
        return newInstance();
    }
}
