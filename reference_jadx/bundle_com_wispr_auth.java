
// ===== FILE: com/wispr/auth/AbstractC1719c.java =====
package com.wispr.auth;

import com.wispr.analytics.CustomerIoInteractor;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C3246b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.C3958zu;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \t2\u00020\u0001:\u0006\u0006\n\u000b\f\r\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/auth/c;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "d", "e", "f", "c", "Lcom/wispr/auth/c$a;", "Lcom/wispr/auth/c$c;", "Lcom/wispr/auth/c$d;", "Lcom/wispr/auth/c$e;", "Lcom/wispr/auth/c$f;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.c */
/* loaded from: classes2.dex */
public abstract class AbstractC1719c {

    /* renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    private final String name;

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/c$a;", "Lcom/wispr/auth/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.c$a */
    public static final /* data */ class a extends AbstractC1719c {

        /* renamed from: c */
        public static final a f11902c = new a();

        private a() {
            super(C3958zu.f44747d, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 29083635;
        }

        public String toString() {
            return "Apple";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/c$c;", "Lcom/wispr/auth/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.c$c */
    public static final /* data */ class c extends AbstractC1719c {

        /* renamed from: c */
        public static final c f11903c = new c();

        private c() {
            super(CustomerIoInteractor.TRAIT_EMAIL, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return 32673845;
        }

        public String toString() {
            return "Email";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/c$d;", "Lcom/wispr/auth/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.c$d */
    public static final /* data */ class d extends AbstractC1719c {

        /* renamed from: c */
        public static final d f11904c = new d();

        private d() {
            super(C3958zu.f44745b, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return 1072409792;
        }

        public String toString() {
            return "Google";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/c$e;", "Lcom/wispr/auth/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.c$e */
    public static final /* data */ class e extends AbstractC1719c {

        /* renamed from: c */
        public static final e f11905c = new e();

        private e() {
            super(C3958zu.f44746c, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return 624722183;
        }

        public String toString() {
            return "Microsoft";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/c$f;", "Lcom/wispr/auth/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.c$f */
    public static final /* data */ class f extends AbstractC1719c {

        /* renamed from: c */
        public static final f f11906c = new f();

        private f() {
            super(C3958zu.f44748e, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof f);
        }

        public int hashCode() {
            return 813454568;
        }

        public String toString() {
            return "Sso";
        }
    }

    private AbstractC1719c(String str) {
        this.name = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/auth/c$b;", "", "<init>", "()V", "", "name", "Lcom/wispr/auth/c;", "a", "(Ljava/lang/String;)Lcom/wispr/auth/c;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC1719c m5209a(String name) {
            Object obj;
            name.getClass();
            Iterator it = C3246b.m14801j(a.f11902c, d.f11904c, e.f11905c, f.f11906c, c.f11903c).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.m14858c(((AbstractC1719c) obj).getName(), name)) {
                    break;
                }
            }
            return (AbstractC1719c) obj;
        }

        private Companion() {
        }
    }

    public /* synthetic */ AbstractC1719c(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }
}

// ===== FILE: com/wispr/auth/AbstractC1721e.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/auth/e;", "", "<init>", "()V", "e", "a", "b", "d", "c", "Lcom/wispr/auth/e$a;", "Lcom/wispr/auth/e$b;", "Lcom/wispr/auth/e$c;", "Lcom/wispr/auth/e$d;", "Lcom/wispr/auth/e$e;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.e */
/* loaded from: classes2.dex */
public abstract class AbstractC1721e {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/e$a;", "Lcom/wispr/auth/e;", "", "redirectUrl", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/e$a;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.e$a */
    public static final /* data */ class a extends AbstractC1721e {

        /* renamed from: a, reason: from kotlin metadata */
        private final String redirectUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.redirectUrl = str;
        }

        /* renamed from: c */
        public static /* synthetic */ a m5219c(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.redirectUrl;
            }
            return aVar.m5221b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getRedirectUrl() {
            return this.redirectUrl;
        }

        /* renamed from: b */
        public final a m5221b(String redirectUrl) {
            redirectUrl.getClass();
            return new a(redirectUrl);
        }

        /* renamed from: d */
        public final String m5222d() {
            return this.redirectUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && Intrinsics.m14858c(this.redirectUrl, ((a) other).redirectUrl);
        }

        public int hashCode() {
            return this.redirectUrl.hashCode();
        }

        public String toString() {
            return db0.m9160j("DeviceCodePending(redirectUrl=", this.redirectUrl, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/auth/e$b;", "Lcom/wispr/auth/e;", "", "accessToken", "refreshToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "c", "(Ljava/lang/String;Ljava/lang/String;)Lcom/wispr/auth/e$b;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "f", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.e$b */
    public static final /* data */ class b extends AbstractC1721e {

        /* renamed from: a, reason: from kotlin metadata */
        private final String accessToken;

        /* renamed from: b, reason: from kotlin metadata */
        private final String refreshToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2) {
            super(null);
            str.getClass();
            str2.getClass();
            this.accessToken = str;
            this.refreshToken = str2;
        }

        /* renamed from: d */
        public static /* synthetic */ b m5223d(b bVar, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.accessToken;
            }
            if ((i & 2) != 0) {
                str2 = bVar.refreshToken;
            }
            return bVar.m5226c(str, str2);
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessToken() {
            return this.accessToken;
        }

        /* renamed from: b, reason: from getter */
        public final String getRefreshToken() {
            return this.refreshToken;
        }

        /* renamed from: c */
        public final b m5226c(String accessToken, String refreshToken) {
            accessToken.getClass();
            refreshToken.getClass();
            return new b(accessToken, refreshToken);
        }

        /* renamed from: e */
        public final String m5227e() {
            return this.accessToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.m14858c(this.accessToken, bVar.accessToken) && Intrinsics.m14858c(this.refreshToken, bVar.refreshToken);
        }

        /* renamed from: f */
        public final String m5228f() {
            return this.refreshToken;
        }

        public int hashCode() {
            return this.refreshToken.hashCode() + (this.accessToken.hashCode() * 31);
        }

        public String toString() {
            return db0.m9161k("EmailSignInSuccess(accessToken=", this.accessToken, ", refreshToken=", this.refreshToken, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/e$d;", "Lcom/wispr/auth/e;", "", "pendingAuthenticationToken", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/e$d;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.e$d */
    public static final /* data */ class d extends AbstractC1721e {

        /* renamed from: a, reason: from kotlin metadata */
        private final String pendingAuthenticationToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(null);
            str.getClass();
            this.pendingAuthenticationToken = str;
        }

        /* renamed from: c */
        public static /* synthetic */ d m5239c(d dVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dVar.pendingAuthenticationToken;
            }
            return dVar.m5241b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getPendingAuthenticationToken() {
            return this.pendingAuthenticationToken;
        }

        /* renamed from: b */
        public final d m5241b(String pendingAuthenticationToken) {
            pendingAuthenticationToken.getClass();
            return new d(pendingAuthenticationToken);
        }

        /* renamed from: d */
        public final String m5242d() {
            return this.pendingAuthenticationToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof d) && Intrinsics.m14858c(this.pendingAuthenticationToken, ((d) other).pendingAuthenticationToken);
        }

        public int hashCode() {
            return this.pendingAuthenticationToken.hashCode();
        }

        public String toString() {
            return db0.m9160j("OtpRequired(pendingAuthenticationToken=", this.pendingAuthenticationToken, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/e$e;", "Lcom/wispr/auth/e;", "", "redirectUrl", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/e$e;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.e$e */
    public static final /* data */ class e extends AbstractC1721e {

        /* renamed from: a, reason: from kotlin metadata */
        private final String redirectUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(null);
            str.getClass();
            this.redirectUrl = str;
        }

        /* renamed from: c */
        public static /* synthetic */ e m5243c(e eVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = eVar.redirectUrl;
            }
            return eVar.m5245b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getRedirectUrl() {
            return this.redirectUrl;
        }

        /* renamed from: b */
        public final e m5245b(String redirectUrl) {
            redirectUrl.getClass();
            return new e(redirectUrl);
        }

        /* renamed from: d */
        public final String m5246d() {
            return this.redirectUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof e) && Intrinsics.m14858c(this.redirectUrl, ((e) other).redirectUrl);
        }

        public int hashCode() {
            return this.redirectUrl.hashCode();
        }

        public String toString() {
            return db0.m9160j("Success(redirectUrl=", this.redirectUrl, ")");
        }
    }

    public /* synthetic */ AbstractC1721e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC1721e() {
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u000bB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ<\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\"\u0010\f¨\u0006#"}, m14736d2 = {"Lcom/wispr/auth/e$c;", "Lcom/wispr/auth/e;", "", "message", "Lcom/wispr/auth/c;", "provider", "", "httpCode", "reason", "<init>", "(Ljava/lang/String;Lcom/wispr/auth/c;Ljava/lang/Integer;Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "()Lcom/wispr/auth/c;", "c", "()Ljava/lang/Integer;", "d", "e", "(Ljava/lang/String;Lcom/wispr/auth/c;Ljava/lang/Integer;Ljava/lang/String;)Lcom/wispr/auth/e$c;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "h", "Lcom/wispr/auth/c;", "i", "Ljava/lang/Integer;", "g", "j", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.e$c */
    public static final /* data */ class c extends AbstractC1721e {

        /* renamed from: f */
        public static final String f11923f = "unexpected_otp";

        /* renamed from: a, reason: from kotlin metadata */
        private final String message;

        /* renamed from: b, reason: from kotlin metadata */
        private final AbstractC1719c provider;

        /* renamed from: c, reason: from kotlin metadata */
        private final Integer httpCode;

        /* renamed from: d, reason: from kotlin metadata */
        private final String reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, AbstractC1719c abstractC1719c, Integer num, String str2) {
            super(null);
            str.getClass();
            abstractC1719c.getClass();
            this.message = str;
            this.provider = abstractC1719c;
            this.httpCode = num;
            this.reason = str2;
        }

        /* renamed from: f */
        public static /* synthetic */ c m5229f(c cVar, String str, AbstractC1719c abstractC1719c, Integer num, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cVar.message;
            }
            if ((i & 2) != 0) {
                abstractC1719c = cVar.provider;
            }
            if ((i & 4) != 0) {
                num = cVar.httpCode;
            }
            if ((i & 8) != 0) {
                str2 = cVar.reason;
            }
            return cVar.m5234e(str, abstractC1719c, num, str2);
        }

        /* renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: b, reason: from getter */
        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        /* renamed from: c, reason: from getter */
        public final Integer getHttpCode() {
            return this.httpCode;
        }

        /* renamed from: d, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* renamed from: e */
        public final c m5234e(String message, AbstractC1719c provider, Integer httpCode, String reason) {
            message.getClass();
            provider.getClass();
            return new c(message, provider, httpCode, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof c)) {
                return false;
            }
            c cVar = (c) other;
            return Intrinsics.m14858c(this.message, cVar.message) && Intrinsics.m14858c(this.provider, cVar.provider) && Intrinsics.m14858c(this.httpCode, cVar.httpCode) && Intrinsics.m14858c(this.reason, cVar.reason);
        }

        /* renamed from: g */
        public final Integer m5235g() {
            return this.httpCode;
        }

        /* renamed from: h */
        public final String m5236h() {
            return this.message;
        }

        public int hashCode() {
            int hashCode = (this.provider.hashCode() + (this.message.hashCode() * 31)) * 31;
            Integer num = this.httpCode;
            int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.reason;
            return hashCode2 + (str != null ? str.hashCode() : 0);
        }

        /* renamed from: i */
        public final AbstractC1719c m5237i() {
            return this.provider;
        }

        /* renamed from: j */
        public final String m5238j() {
            return this.reason;
        }

        public String toString() {
            return "Error(message=" + this.message + ", provider=" + this.provider + ", httpCode=" + this.httpCode + ", reason=" + this.reason + ")";
        }

        public /* synthetic */ c(String str, AbstractC1719c abstractC1719c, Integer num, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, abstractC1719c, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str2);
        }
    }
}

// ===== FILE: com/wispr/auth/AbstractC1725i.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/auth/i;", "", "<init>", "()V", "c", "b", "a", "Lcom/wispr/auth/i$a;", "Lcom/wispr/auth/i$b;", "Lcom/wispr/auth/i$c;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.i */
/* loaded from: classes2.dex */
public abstract class AbstractC1725i {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/i$a;", "Lcom/wispr/auth/i;", "", "message", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/i$a;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.i$a */
    public static final /* data */ class a extends AbstractC1725i {

        /* renamed from: a, reason: from kotlin metadata */
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.message = str;
        }

        /* renamed from: c */
        public static /* synthetic */ a m5272c(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.message;
            }
            return aVar.m5274b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: b */
        public final a m5274b(String message) {
            message.getClass();
            return new a(message);
        }

        /* renamed from: d */
        public final String m5275d() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && Intrinsics.m14858c(this.message, ((a) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return db0.m9160j("Error(message=", this.message, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/i$b;", "Lcom/wispr/auth/i;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.i$b */
    public static final /* data */ class b extends AbstractC1725i {

        /* renamed from: a */
        public static final b f11938a = new b();

        private b() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -1452574445;
        }

        public String toString() {
            return "NotVerified";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/i$c;", "Lcom/wispr/auth/i;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.i$c */
    public static final /* data */ class c extends AbstractC1725i {

        /* renamed from: a */
        public static final c f11939a = new c();

        private c() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return 764456816;
        }

        public String toString() {
            return "Verified";
        }
    }

    public /* synthetic */ AbstractC1725i(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC1725i() {
    }
}

// ===== FILE: com/wispr/auth/AbstractC1726j.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/auth/j;", "", "<init>", "()V", "c", "b", "d", "a", "Lcom/wispr/auth/j$a;", "Lcom/wispr/auth/j$b;", "Lcom/wispr/auth/j$c;", "Lcom/wispr/auth/j$d;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.j */
/* loaded from: classes2.dex */
public abstract class AbstractC1726j {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/j$a;", "Lcom/wispr/auth/j;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.j$a */
    public static final /* data */ class a extends AbstractC1726j {

        /* renamed from: a */
        public static final a f11940a = new a();

        private a() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return -1672250260;
        }

        public String toString() {
            return "Failed";
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/auth/j$b;", "Lcom/wispr/auth/j;", "", "retryAfterSeconds", "<init>", "(Ljava/lang/Long;)V", "a", "()Ljava/lang/Long;", "b", "(Ljava/lang/Long;)Lcom/wispr/auth/j$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.j$b */
    public static final /* data */ class b extends AbstractC1726j {

        /* renamed from: a, reason: from kotlin metadata */
        private final Long retryAfterSeconds;

        public b(Long l) {
            super(null);
            this.retryAfterSeconds = l;
        }

        /* renamed from: c */
        public static /* synthetic */ b m5276c(b bVar, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                l = bVar.retryAfterSeconds;
            }
            return bVar.m5278b(l);
        }

        /* renamed from: a, reason: from getter */
        public final Long getRetryAfterSeconds() {
            return this.retryAfterSeconds;
        }

        /* renamed from: b */
        public final b m5278b(Long retryAfterSeconds) {
            return new b(retryAfterSeconds);
        }

        /* renamed from: d */
        public final Long m5279d() {
            return this.retryAfterSeconds;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof b) && Intrinsics.m14858c(this.retryAfterSeconds, ((b) other).retryAfterSeconds);
        }

        public int hashCode() {
            Long l = this.retryAfterSeconds;
            if (l == null) {
                return 0;
            }
            return l.hashCode();
        }

        public String toString() {
            return "RateLimited(retryAfterSeconds=" + this.retryAfterSeconds + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/j$c;", "Lcom/wispr/auth/j;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.j$c */
    public static final /* data */ class c extends AbstractC1726j {

        /* renamed from: a */
        public static final c f11942a = new c();

        private c() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -971180153;
        }

        public String toString() {
            return "Sent";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/j$d;", "Lcom/wispr/auth/j;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.j$d */
    public static final /* data */ class d extends AbstractC1726j {

        /* renamed from: a */
        public static final d f11943a = new d();

        private d() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return -1785872913;
        }

        public String toString() {
            return "SignInAgain";
        }
    }

    public /* synthetic */ AbstractC1726j(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC1726j() {
    }
}

// ===== FILE: com/wispr/auth/AbstractC1727k.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/auth/k;", "", "<init>", "()V", "b", "a", "Lcom/wispr/auth/k$a;", "Lcom/wispr/auth/k$b;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.k */
/* loaded from: classes2.dex */
public abstract class AbstractC1727k {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/k$a;", "Lcom/wispr/auth/k;", "", "message", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/k$a;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.k$a */
    public static final /* data */ class a extends AbstractC1727k {

        /* renamed from: a, reason: from kotlin metadata */
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.message = str;
        }

        /* renamed from: c */
        public static /* synthetic */ a m5280c(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.message;
            }
            return aVar.m5282b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: b */
        public final a m5282b(String message) {
            message.getClass();
            return new a(message);
        }

        /* renamed from: d */
        public final String m5283d() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && Intrinsics.m14858c(this.message, ((a) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return db0.m9160j("Error(message=", this.message, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/k$b;", "Lcom/wispr/auth/k;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.k$b */
    public static final /* data */ class b extends AbstractC1727k {

        /* renamed from: a */
        public static final b f11945a = new b();

        private b() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -1551954602;
        }

        public String toString() {
            return "Success";
        }
    }

    public /* synthetic */ AbstractC1727k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC1727k() {
    }
}

// ===== FILE: com/wispr/auth/AbstractC1728l.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/auth/l;", "", "<init>", "()V", "b", "a", "Lcom/wispr/auth/l$a;", "Lcom/wispr/auth/l$b;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.l */
/* loaded from: classes2.dex */
public abstract class AbstractC1728l {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/l$a;", "Lcom/wispr/auth/l;", "", "message", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/l$a;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.l$a */
    public static final /* data */ class a extends AbstractC1728l {

        /* renamed from: a, reason: from kotlin metadata */
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.message = str;
        }

        /* renamed from: c */
        public static /* synthetic */ a m5284c(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.message;
            }
            return aVar.m5286b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: b */
        public final a m5286b(String message) {
            message.getClass();
            return new a(message);
        }

        /* renamed from: d */
        public final String m5287d() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && Intrinsics.m14858c(this.message, ((a) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return db0.m9160j("Error(message=", this.message, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/l$b;", "Lcom/wispr/auth/l;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.l$b */
    public static final /* data */ class b extends AbstractC1728l {

        /* renamed from: a */
        public static final b f11947a = new b();

        private b() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return 1692241742;
        }

        public String toString() {
            return "Success";
        }
    }

    public /* synthetic */ AbstractC1728l(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC1728l() {
    }
}

// ===== FILE: com/wispr/auth/AbstractC1729m.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/auth/m;", "", "<init>", "()V", "c", "b", "a", "Lcom/wispr/auth/m$a;", "Lcom/wispr/auth/m$b;", "Lcom/wispr/auth/m$c;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.m */
/* loaded from: classes2.dex */
public abstract class AbstractC1729m {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/m$a;", "Lcom/wispr/auth/m;", "", "message", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/m$a;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.m$a */
    public static final /* data */ class a extends AbstractC1729m {

        /* renamed from: a, reason: from kotlin metadata */
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.message = str;
        }

        /* renamed from: c */
        public static /* synthetic */ a m5288c(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.message;
            }
            return aVar.m5290b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: b */
        public final a m5290b(String message) {
            message.getClass();
            return new a(message);
        }

        /* renamed from: d */
        public final String m5291d() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && Intrinsics.m14858c(this.message, ((a) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return db0.m9160j("Error(message=", this.message, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/m$b;", "Lcom/wispr/auth/m;", "", "pendingAuthenticationToken", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/m$b;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.m$b */
    public static final /* data */ class b extends AbstractC1729m {

        /* renamed from: a, reason: from kotlin metadata */
        private final String pendingAuthenticationToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(null);
            str.getClass();
            this.pendingAuthenticationToken = str;
        }

        /* renamed from: c */
        public static /* synthetic */ b m5292c(b bVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.pendingAuthenticationToken;
            }
            return bVar.m5294b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getPendingAuthenticationToken() {
            return this.pendingAuthenticationToken;
        }

        /* renamed from: b */
        public final b m5294b(String pendingAuthenticationToken) {
            pendingAuthenticationToken.getClass();
            return new b(pendingAuthenticationToken);
        }

        /* renamed from: d */
        public final String m5295d() {
            return this.pendingAuthenticationToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof b) && Intrinsics.m14858c(this.pendingAuthenticationToken, ((b) other).pendingAuthenticationToken);
        }

        public int hashCode() {
            return this.pendingAuthenticationToken.hashCode();
        }

        public String toString() {
            return db0.m9160j("OtpRequired(pendingAuthenticationToken=", this.pendingAuthenticationToken, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/m$c;", "Lcom/wispr/auth/m;", "", "userId", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/m$c;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.m$c */
    public static final /* data */ class c extends AbstractC1729m {

        /* renamed from: a, reason: from kotlin metadata */
        private final String userId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(null);
            str.getClass();
            this.userId = str;
        }

        /* renamed from: c */
        public static /* synthetic */ c m5296c(c cVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cVar.userId;
            }
            return cVar.m5298b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }

        /* renamed from: b */
        public final c m5298b(String userId) {
            userId.getClass();
            return new c(userId);
        }

        /* renamed from: d */
        public final String m5299d() {
            return this.userId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof c) && Intrinsics.m14858c(this.userId, ((c) other).userId);
        }

        public int hashCode() {
            return this.userId.hashCode();
        }

        public String toString() {
            return db0.m9160j("Success(userId=", this.userId, ")");
        }
    }

    public /* synthetic */ AbstractC1729m(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC1729m() {
    }
}

// ===== FILE: com/wispr/auth/AbstractC1731o.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/auth/o;", "", "<init>", "()V", "d", "c", "e", "b", "a", "Lcom/wispr/auth/o$a;", "Lcom/wispr/auth/o$b;", "Lcom/wispr/auth/o$c;", "Lcom/wispr/auth/o$d;", "Lcom/wispr/auth/o$e;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.o */
/* loaded from: classes2.dex */
public abstract class AbstractC1731o {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/o$a;", "Lcom/wispr/auth/o;", "", "message", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/o$a;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.o$a */
    public static final /* data */ class a extends AbstractC1731o {

        /* renamed from: a, reason: from kotlin metadata */
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.message = str;
        }

        /* renamed from: c */
        public static /* synthetic */ a m5308c(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.message;
            }
            return aVar.m5310b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: b */
        public final a m5310b(String message) {
            message.getClass();
            return new a(message);
        }

        /* renamed from: d */
        public final String m5311d() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && Intrinsics.m14858c(this.message, ((a) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return db0.m9160j("Error(message=", this.message, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/o$b;", "Lcom/wispr/auth/o;", "", "provider", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/o$b;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.o$b */
    public static final /* data */ class b extends AbstractC1731o {

        /* renamed from: a, reason: from kotlin metadata */
        private final String provider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(null);
            str.getClass();
            this.provider = str;
        }

        /* renamed from: c */
        public static /* synthetic */ b m5312c(b bVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.provider;
            }
            return bVar.m5314b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getProvider() {
            return this.provider;
        }

        /* renamed from: b */
        public final b m5314b(String provider) {
            provider.getClass();
            return new b(provider);
        }

        /* renamed from: d */
        public final String m5315d() {
            return this.provider;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof b) && Intrinsics.m14858c(this.provider, ((b) other).provider);
        }

        public int hashCode() {
            return this.provider.hashCode();
        }

        public String toString() {
            return db0.m9160j("ExistsDifferentProvider(provider=", this.provider, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/o$c;", "Lcom/wispr/auth/o;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.o$c */
    public static final /* data */ class c extends AbstractC1731o {

        /* renamed from: a */
        public static final c f11957a = new c();

        private c() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return 249932387;
        }

        public String toString() {
            return "ExistsUnverified";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/o$d;", "Lcom/wispr/auth/o;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.o$d */
    public static final /* data */ class d extends AbstractC1731o {

        /* renamed from: a */
        public static final d f11958a = new d();

        private d() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return -912073398;
        }

        public String toString() {
            return "ExistsVerified";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/o$e;", "Lcom/wispr/auth/o;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.o$e */
    public static final /* data */ class e extends AbstractC1731o {

        /* renamed from: a */
        public static final e f11959a = new e();

        private e() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return -644500663;
        }

        public String toString() {
            return "NotExists";
        }
    }

    public /* synthetic */ AbstractC1731o(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC1731o() {
    }
}

// ===== FILE: com/wispr/auth/AbstractC1732p.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/auth/p;", "", "<init>", "()V", "b", "a", "Lcom/wispr/auth/p$a;", "Lcom/wispr/auth/p$b;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.p */
/* loaded from: classes2.dex */
public abstract class AbstractC1732p {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/p$a;", "Lcom/wispr/auth/p;", "", "message", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/p$a;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.p$a */
    public static final /* data */ class a extends AbstractC1732p {

        /* renamed from: a, reason: from kotlin metadata */
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            str.getClass();
            this.message = str;
        }

        /* renamed from: c */
        public static /* synthetic */ a m5316c(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.message;
            }
            return aVar.m5318b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: b */
        public final a m5318b(String message) {
            message.getClass();
            return new a(message);
        }

        /* renamed from: d */
        public final String m5319d() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && Intrinsics.m14858c(this.message, ((a) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return db0.m9160j("Error(message=", this.message, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/p$b;", "Lcom/wispr/auth/p;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.p$b */
    public static final /* data */ class b extends AbstractC1732p {

        /* renamed from: a */
        public static final b f11961a = new b();

        private b() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return 753837366;
        }

        public String toString() {
            return "Success";
        }
    }

    public /* synthetic */ AbstractC1732p(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC1732p() {
    }
}

// ===== FILE: com/wispr/auth/ApiErrorResponse.java =====
package com.wispr.auth;

import com.wispr.flowapp.navigation.AppNavViewModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0018\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0018\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0001:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÆ\u0003J=\u0010\u0014\u001a\u00020\u00002\u0018\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00022\u0018\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0001:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R,\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR,\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\f¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/auth/ApiErrorResponse;", "", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "", "Lcom/squareup/moshi/Json;", "name", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getError$annotations", "()V", "getError", "()Ljava/lang/String;", "getDetail$annotations", "getDetail", "()Ljava/lang/Object;", "detailCode", "getDetailCode", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
final /* data */ class ApiErrorResponse {
    private final Object detail;
    private final String error;

    public /* synthetic */ ApiErrorResponse(String str, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : obj);
    }

    public static /* synthetic */ ApiErrorResponse copy$default(ApiErrorResponse apiErrorResponse, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = apiErrorResponse.error;
        }
        if ((i & 2) != 0) {
            obj = apiErrorResponse.detail;
        }
        return apiErrorResponse.copy(str, obj);
    }

    @yu2(name = "detail")
    public static /* synthetic */ void getDetail$annotations() {
    }

    @yu2(name = AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT)
    public static /* synthetic */ void getError$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* renamed from: component2, reason: from getter */
    public final Object getDetail() {
        return this.detail;
    }

    public final ApiErrorResponse copy(@yu2(name = "error") String error, @yu2(name = "detail") Object detail) {
        return new ApiErrorResponse(error, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiErrorResponse)) {
            return false;
        }
        ApiErrorResponse apiErrorResponse = (ApiErrorResponse) other;
        return Intrinsics.m14858c(this.error, apiErrorResponse.error) && Intrinsics.m14858c(this.detail, apiErrorResponse.detail);
    }

    public final Object getDetail() {
        return this.detail;
    }

    public final String getDetailCode() {
        Object obj = this.detail;
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("code") : null;
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return null;
    }

    public final String getError() {
        return this.error;
    }

    public int hashCode() {
        String str = this.error;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.detail;
        return hashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "ApiErrorResponse(error=" + this.error + ", detail=" + this.detail + ")";
    }

    public ApiErrorResponse(@yu2(name = "error") String str, @yu2(name = "detail") Object obj) {
        this.error = str;
        this.detail = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApiErrorResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}

// ===== FILE: com/wispr/auth/AuthLinkFailureReason.java =====
package com.wispr.auth;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/auth/AuthLinkFailureReason;", "", "", "wireValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "a", "i", "v", "w", "A", "B", "L", "M", "N", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AuthLinkFailureReason {

    /* renamed from: O */
    private static final /* synthetic */ AuthLinkFailureReason[] f11449O;

    /* renamed from: P */
    private static final /* synthetic */ qm1 f11450P;

    /* renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* renamed from: d, reason: from kotlin metadata */
    private final String wireValue;

    /* renamed from: i */
    public static final AuthLinkFailureReason f11452i = new AuthLinkFailureReason("ORGANIZATION_SELECTION_REQUIRED", 0, "organization_selection_required");

    /* renamed from: v */
    public static final AuthLinkFailureReason f11453v = new AuthLinkFailureReason("SSO_REQUIRED", 1, "sso_required");

    /* renamed from: w */
    public static final AuthLinkFailureReason f11454w = new AuthLinkFailureReason("SSO_NOT_CONFIGURED", 2, C1720d.f11911g);

    /* renamed from: A */
    public static final AuthLinkFailureReason f11444A = new AuthLinkFailureReason("ACCESS_DENIED", 3, "access_denied");

    /* renamed from: B */
    public static final AuthLinkFailureReason f11445B = new AuthLinkFailureReason("INVALID_GRANT", 4, "invalid_grant");

    /* renamed from: L */
    public static final AuthLinkFailureReason f11446L = new AuthLinkFailureReason("SERVER_ERROR", 5, "server_error");

    /* renamed from: M */
    public static final AuthLinkFailureReason f11447M = new AuthLinkFailureReason("EMAIL_UNVERIFIED", 6, "email_unverified");

    /* renamed from: N */
    public static final AuthLinkFailureReason f11448N = new AuthLinkFailureReason("UNKNOWN", 7, "unknown");

    static {
        AuthLinkFailureReason[] m4996b = m4996b();
        f11449O = m4996b;
        f11450P = AbstractC3261a.m14855a(m4996b);
        INSTANCE = new Companion(null);
    }

    private AuthLinkFailureReason(String str, int i, String str2) {
        this.wireValue = str2;
    }

    /* renamed from: b */
    private static final /* synthetic */ AuthLinkFailureReason[] m4996b() {
        return new AuthLinkFailureReason[]{f11452i, f11453v, f11454w, f11444A, f11445B, f11446L, f11447M, f11448N};
    }

    /* renamed from: c */
    public static qm1 m4997c() {
        return f11450P;
    }

    public static AuthLinkFailureReason valueOf(String str) {
        return (AuthLinkFailureReason) Enum.valueOf(AuthLinkFailureReason.class, str);
    }

    public static AuthLinkFailureReason[] values() {
        return (AuthLinkFailureReason[]) f11449O.clone();
    }

    /* renamed from: d, reason: from getter */
    public final String getWireValue() {
        return this.wireValue;
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/auth/AuthLinkFailureReason$a;", "", "<init>", "()V", "", "raw", "Lcom/wispr/auth/AuthLinkFailureReason;", "a", "(Ljava/lang/String;)Lcom/wispr/auth/AuthLinkFailureReason;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.AuthLinkFailureReason$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AuthLinkFailureReason m4999a(String raw) {
            Object obj;
            Iterator<E> it = AuthLinkFailureReason.m4997c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.m14858c(((AuthLinkFailureReason) obj).getWireValue(), raw)) {
                    break;
                }
            }
            AuthLinkFailureReason authLinkFailureReason = (AuthLinkFailureReason) obj;
            return authLinkFailureReason == null ? AuthLinkFailureReason.f11448N : authLinkFailureReason;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/auth/AuthSignalTelemetry.java =====
package com.wispr.auth;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.wispr.flowapp.sentry.JourneyOutcome;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.C3248c;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.C3916yp;
import p000.bw6;
import p000.qm1;
import p000.u55;
import p000.um3;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0006=>?@1AB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b0\nH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b$\u0010\u001dJ\u0015\u0010%\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b%\u0010\u001dJ\u0015\u0010&\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b&\u0010\u001dJ=\u0010*\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010'\u001a\u0004\u0018\u00010\f2\u0006\u0010(\u001a\u00020\f2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b*\u0010+J-\u0010.\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\f2\u0006\u0010-\u001a\u00020\f¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000eH\u0000¢\u0006\u0004\b0\u0010\u0003R\u0014\u00103\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00105R$\u00106\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\n048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00105R\"\u00109\u001a\u0010\u0012\f\u0012\n 8*\u0004\u0018\u00010707048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00105R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\f0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010;¨\u0006B"}, m14736d2 = {"Lcom/wispr/auth/AuthSignalTelemetry;", "", "<init>", "()V", "Lcom/wispr/auth/AuthSignalTelemetry$Signal;", "signal", "", JourneyOutcome.FAILURE, "", "durationMs", "Lkotlin/Function0;", "", "", "attributes", "", "g", "(Lcom/wispr/auth/AuthSignalTelemetry$Signal;ZLjava/lang/Long;Lkotlin/jvm/functions/Function0;)V", "i", "()Z", "Lcom/wispr/auth/AuthSignalTelemetry$b;", "sink", "isEnabled", "e", "(Lcom/wispr/auth/AuthSignalTelemetry$b;Lkotlin/jvm/functions/Function0;)V", "reason", C1705a.OUTCOME, "l", "(Ljava/lang/String;Ljava/lang/String;JZ)V", "m", "(Ljava/lang/String;)V", "Lcom/wispr/auth/AuthSignalTelemetry$AppsFlyerIdentityOutcome;", "c", "(Lcom/wispr/auth/AuthSignalTelemetry$AppsFlyerIdentityOutcome;)V", "Lcom/wispr/auth/AuthSignalTelemetry$AuthTabOutcome;", "d", "(Lcom/wispr/auth/AuthSignalTelemetry$AuthTabOutcome;)V", "f", "k", "j", "surface", C1705a.ARM, DiagnosticsTracker.HOST_KEY, "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", C1705a.PRIMARY, "primaryArm", "q", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "n", "b", "Ljava/lang/String;", "NONE", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "killSwitch", "Lcom/wispr/auth/AuthSignalTelemetry$Gate;", "kotlin.jvm.PlatformType", "gate", "", "Ljava/util/Set;", "PRIMARY_HEALTHY_OUTCOMES", "Signal", "AppsFlyerIdentityOutcome", "AuthTabOutcome", "a", "Gate", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AuthSignalTelemetry {

    /* renamed from: b, reason: from kotlin metadata */
    private static final String NONE = "none";

    /* renamed from: a */
    public static final AuthSignalTelemetry f11456a = new AuthSignalTelemetry();

    /* renamed from: c, reason: from kotlin metadata */
    private static final AtomicReference<InterfaceC1706b> sink = new AtomicReference<>(null);

    /* renamed from: d, reason: from kotlin metadata */
    private static final AtomicReference<Function0<Boolean>> killSwitch = new AtomicReference<>(null);

    /* renamed from: e, reason: from kotlin metadata */
    private static final AtomicReference<Gate> gate = new AtomicReference<>(Gate.f11487d);

    /* renamed from: f, reason: from kotlin metadata */
    private static final Set<String> PRIMARY_HEALTHY_OUTCOMES = C3916yp.m21332P(new String[]{bw6.ADOPTED, "restored", bw6.RENEWED});

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/auth/AuthSignalTelemetry$Gate;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "i", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Gate {

        /* renamed from: d */
        public static final Gate f11487d = new Gate("UNRESOLVED", 0);

        /* renamed from: e */
        public static final Gate f11488e = new Gate("ON", 1);

        /* renamed from: i */
        public static final Gate f11489i = new Gate("OFF", 2);

        /* renamed from: v */
        private static final /* synthetic */ Gate[] f11490v;

        /* renamed from: w */
        private static final /* synthetic */ qm1 f11491w;

        static {
            Gate[] m5025b = m5025b();
            f11490v = m5025b;
            f11491w = AbstractC3261a.m14855a(m5025b);
        }

        private Gate(String str, int i) {
        }

        /* renamed from: b */
        private static final /* synthetic */ Gate[] m5025b() {
            return new Gate[]{f11487d, f11488e, f11489i};
        }

        /* renamed from: c */
        public static qm1 m5026c() {
            return f11491w;
        }

        public static Gate valueOf(String str) {
            return (Gate) Enum.valueOf(Gate.class, str);
        }

        public static Gate[] values() {
            return (Gate[]) f11490v.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m14736d2 = {"Lcom/wispr/auth/AuthSignalTelemetry$Signal;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "i", "v", "w", "A", "B", "L", "M", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Signal {

        /* renamed from: N */
        private static final /* synthetic */ Signal[] f11496N;

        /* renamed from: O */
        private static final /* synthetic */ qm1 f11497O;

        /* renamed from: d */
        public static final Signal f11498d = new Signal("REQUEST_REFRESH", 0);

        /* renamed from: e */
        public static final Signal f11499e = new Signal("REQUEST_REFRESH_TIMEOUT", 1);

        /* renamed from: i */
        public static final Signal f11500i = new Signal("DEEP_LINK_REFUSED", 2);

        /* renamed from: v */
        public static final Signal f11501v = new Signal("ERROR_LINK_IGNORED", 3);

        /* renamed from: w */
        public static final Signal f11502w = new Signal("ERROR_LINK_ACCEPTED", 4);

        /* renamed from: A */
        public static final Signal f11492A = new Signal("WORKOS_PRIMARY_RESULT", 5);

        /* renamed from: B */
        public static final Signal f11493B = new Signal("WORKOS_SESSION_ENDED", 6);

        /* renamed from: L */
        public static final Signal f11494L = new Signal("APPSFLYER_IDENTITY", 7);

        /* renamed from: M */
        public static final Signal f11495M = new Signal("AUTH_TAB_RESULT", 8);

        static {
            Signal[] m5027b = m5027b();
            f11496N = m5027b;
            f11497O = AbstractC3261a.m14855a(m5027b);
        }

        private Signal(String str, int i) {
        }

        /* renamed from: b */
        private static final /* synthetic */ Signal[] m5027b() {
            return new Signal[]{f11498d, f11499e, f11500i, f11501v, f11502w, f11492A, f11493B, f11494L, f11495M};
        }

        /* renamed from: c */
        public static qm1 m5028c() {
            return f11497O;
        }

        public static Signal valueOf(String str) {
            return (Signal) Enum.valueOf(Signal.class, str);
        }

        public static Signal[] values() {
            return (Signal[]) f11496N.clone();
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/auth/AuthSignalTelemetry$a;", "", "<init>", "()V", "", "b", "Ljava/lang/String;", "REASON", "c", "OUTCOME", "d", "SURFACE", "e", "ARM", "f", "PRIMARY", "g", "PRIMARY_ARM", "h", "WORKOS_HOST", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.AuthSignalTelemetry$a */
    public static final class C1705a {

        /* renamed from: a */
        public static final C1705a f11503a = new C1705a();

        /* renamed from: b, reason: from kotlin metadata */
        public static final String REASON = "reason";

        /* renamed from: c, reason: from kotlin metadata */
        public static final String OUTCOME = "outcome";

        /* renamed from: d, reason: from kotlin metadata */
        public static final String SURFACE = "surface";

        /* renamed from: e, reason: from kotlin metadata */
        public static final String ARM = "arm";

        /* renamed from: f, reason: from kotlin metadata */
        public static final String PRIMARY = "primary";

        /* renamed from: g, reason: from kotlin metadata */
        public static final String PRIMARY_ARM = "primary_arm";

        /* renamed from: h, reason: from kotlin metadata */
        public static final String WORKOS_HOST = "workos_host";

        private C1705a() {
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/auth/AuthSignalTelemetry$b;", "", "Lcom/wispr/auth/AuthSignalTelemetry$Signal;", "signal", "", "", "attributes", "", "durationMs", "", JourneyOutcome.FAILURE, "", "onSignal", "(Lcom/wispr/auth/AuthSignalTelemetry$Signal;Ljava/util/Map;Ljava/lang/Long;Z)V", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.AuthSignalTelemetry$b */
    public interface InterfaceC1706b {
        void onSignal(Signal signal, Map<String, String> attributes, Long durationMs, boolean failure);
    }

    private AuthSignalTelemetry() {
    }

    /* renamed from: g */
    private final void m5002g(Signal signal, boolean failure, Long durationMs, Function0<? extends Map<String, String>> attributes) {
        InterfaceC1706b interfaceC1706b = (InterfaceC1706b) sink.get();
        if (interfaceC1706b != null && m5004i()) {
            try {
                u55 u55Var = Result.f27295e;
                interfaceC1706b.onSignal(signal, (Map) attributes.invoke(), durationMs, failure);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                AbstractC3244b.m14747a(th);
            }
        }
    }

    /* renamed from: h */
    public static /* synthetic */ void m5003h(AuthSignalTelemetry authSignalTelemetry, Signal signal, boolean z, Long l, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            l = null;
        }
        InterfaceC1706b interfaceC1706b = (InterfaceC1706b) sink.get();
        if (interfaceC1706b != null && authSignalTelemetry.m5004i()) {
            try {
                u55 u55Var = Result.f27295e;
                interfaceC1706b.onSignal(signal, (Map) function0.invoke(), l, z);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                AbstractC3244b.m14747a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public final boolean m5004i() {
        Object m14747a;
        Gate gate2 = gate.get();
        if (gate2 == Gate.f11487d) {
            try {
                u55 u55Var = Result.f27295e;
                Function0<Boolean> function0 = killSwitch.get();
                m14747a = function0 != null ? (Boolean) function0.invoke() : null;
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            Boolean bool = (Boolean) (m14747a instanceof Result.Failure ? null : m14747a);
            if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                AtomicReference<Gate> atomicReference = gate;
                atomicReference.compareAndSet(Gate.f11487d, booleanValue ? Gate.f11488e : Gate.f11489i);
                return atomicReference.get() == Gate.f11488e;
            }
        } else if (gate2 != Gate.f11488e) {
            return false;
        }
        return true;
    }

    /* renamed from: p */
    public static /* synthetic */ void m5005p(AuthSignalTelemetry authSignalTelemetry, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 16) != 0) {
            str5 = null;
        }
        authSignalTelemetry.m5015o(str, str2, str3, str4, str5);
    }

    /* renamed from: c */
    public final void m5006c(AppsFlyerIdentityOutcome outcome) {
        outcome.getClass();
        Signal signal = Signal.f11494L;
        boolean failure = outcome.getFailure();
        InterfaceC1706b interfaceC1706b = (InterfaceC1706b) sink.get();
        if (interfaceC1706b != null && m5004i()) {
            try {
                u55 u55Var = Result.f27295e;
                interfaceC1706b.onSignal(signal, um3.m19856b(new Pair(C1705a.OUTCOME, outcome.getWireValue())), null, failure);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                AbstractC3244b.m14747a(th);
            }
        }
    }

    /* renamed from: d */
    public final void m5007d(AuthTabOutcome outcome) {
        outcome.getClass();
        Signal signal = Signal.f11495M;
        boolean failure = outcome.getFailure();
        InterfaceC1706b interfaceC1706b = (InterfaceC1706b) sink.get();
        if (interfaceC1706b != null && m5004i()) {
            try {
                u55 u55Var = Result.f27295e;
                interfaceC1706b.onSignal(signal, um3.m19856b(new Pair(C1705a.OUTCOME, outcome.getWireValue())), null, failure);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                AbstractC3244b.m14747a(th);
            }
        }
    }

    /* renamed from: e */
    public final void m5008e(InterfaceC1706b sink2, Function0<Boolean> isEnabled) {
        sink2.getClass();
        isEnabled.getClass();
        killSwitch.set(isEnabled);
        sink.set(sink2);
    }

    /* renamed from: f */
    public final void m5009f(String reason) {
        reason.getClass();
        Signal signal = Signal.f11500i;
        InterfaceC1706b interfaceC1706b = (InterfaceC1706b) sink.get();
        if (interfaceC1706b != null && m5004i()) {
            try {
                u55 u55Var = Result.f27295e;
                interfaceC1706b.onSignal(signal, um3.m19856b(new Pair("reason", reason)), null, true);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                AbstractC3244b.m14747a(th);
            }
        }
    }

    /* renamed from: j */
    public final void m5010j(String reason) {
        reason.getClass();
        Signal signal = Signal.f11502w;
        InterfaceC1706b interfaceC1706b = (InterfaceC1706b) sink.get();
        if (interfaceC1706b != null && m5004i()) {
            try {
                u55 u55Var = Result.f27295e;
                interfaceC1706b.onSignal(signal, um3.m19856b(new Pair("reason", reason)), null, true);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                AbstractC3244b.m14747a(th);
            }
        }
    }

    /* renamed from: k */
    public final void m5011k(String reason) {
        reason.getClass();
        Signal signal = Signal.f11501v;
        InterfaceC1706b interfaceC1706b = (InterfaceC1706b) sink.get();
        if (interfaceC1706b != null && m5004i()) {
            try {
                u55 u55Var = Result.f27295e;
                interfaceC1706b.onSignal(signal, um3.m19856b(new Pair("reason", reason)), null, true);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                AbstractC3244b.m14747a(th);
            }
        }
    }

    /* renamed from: l */
    public final void m5012l(String reason, String outcome, long durationMs, boolean failure) {
        reason.getClass();
        outcome.getClass();
        Signal signal = Signal.f11498d;
        Long valueOf = Long.valueOf(durationMs);
        InterfaceC1706b interfaceC1706b = (InterfaceC1706b) sink.get();
        if (interfaceC1706b != null && m5004i()) {
            try {
                u55 u55Var = Result.f27295e;
                interfaceC1706b.onSignal(signal, C3248c.m14838f(new Pair("reason", reason), new Pair(C1705a.OUTCOME, outcome)), valueOf, failure);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                AbstractC3244b.m14747a(th);
            }
        }
    }

    /* renamed from: m */
    public final void m5013m(String reason) {
        reason.getClass();
        Signal signal = Signal.f11499e;
        InterfaceC1706b interfaceC1706b = (InterfaceC1706b) sink.get();
        if (interfaceC1706b != null && m5004i()) {
            try {
                u55 u55Var = Result.f27295e;
                interfaceC1706b.onSignal(signal, um3.m19856b(new Pair("reason", reason)), null, true);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                AbstractC3244b.m14747a(th);
            }
        }
    }

    /* renamed from: n */
    public final void m5014n() {
        sink.set(null);
        killSwitch.set(null);
        gate.set(Gate.f11487d);
    }

    /* renamed from: o */
    public final void m5015o(String outcome, String reason, String surface, String arm, String host) {
        outcome.getClass();
        arm.getClass();
        Signal signal = Signal.f11492A;
        boolean z = !PRIMARY_HEALTHY_OUTCOMES.contains(outcome);
        InterfaceC1706b interfaceC1706b = (InterfaceC1706b) sink.get();
        if (interfaceC1706b != null && m5004i()) {
            try {
                u55 u55Var = Result.f27295e;
                Pair pair = new Pair(C1705a.OUTCOME, outcome);
                if (reason == null) {
                    reason = "none";
                }
                Pair pair2 = new Pair("reason", reason);
                if (surface == null) {
                    surface = "none";
                }
                Pair pair3 = new Pair("surface", surface);
                Pair pair4 = new Pair(C1705a.ARM, arm);
                if (host == null) {
                    host = "none";
                }
                interfaceC1706b.onSignal(signal, C3248c.m14838f(pair, pair2, pair3, pair4, new Pair(C1705a.WORKOS_HOST, host)), null, z);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                AbstractC3244b.m14747a(th);
            }
        }
    }

    /* renamed from: q */
    public final void m5016q(String outcome, boolean primary, String arm, String primaryArm) {
        xp5.m20991w(outcome, arm, primaryArm);
        Signal signal = Signal.f11493B;
        boolean z = !outcome.equals(bw6.SIGN_OUT);
        InterfaceC1706b interfaceC1706b = (InterfaceC1706b) sink.get();
        if (interfaceC1706b != null && m5004i()) {
            try {
                u55 u55Var = Result.f27295e;
                interfaceC1706b.onSignal(signal, C3248c.m14838f(new Pair(C1705a.OUTCOME, outcome), new Pair(C1705a.PRIMARY, String.valueOf(primary)), new Pair(C1705a.ARM, arm), new Pair(C1705a.PRIMARY_ARM, primaryArm)), null, z);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                AbstractC3244b.m14747a(th);
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/auth/AuthSignalTelemetry$AppsFlyerIdentityOutcome;", "", "", "wireValue", "", JourneyOutcome.FAILURE, "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "d", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "Z", "()Z", "i", "v", "w", "A", "B", "L", "M", "N", "O", "P", "Q", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class AppsFlyerIdentityOutcome {

        /* renamed from: L */
        public static final AppsFlyerIdentityOutcome f11464L;

        /* renamed from: R */
        private static final /* synthetic */ AppsFlyerIdentityOutcome[] f11470R;

        /* renamed from: S */
        private static final /* synthetic */ qm1 f11471S;

        /* renamed from: w */
        public static final AppsFlyerIdentityOutcome f11474w;

        /* renamed from: d, reason: from kotlin metadata */
        private final String wireValue;

        /* renamed from: e, reason: from kotlin metadata */
        private final boolean failure;

        /* renamed from: i */
        public static final AppsFlyerIdentityOutcome f11472i = new AppsFlyerIdentityOutcome("UID_UNAVAILABLE", 0, "uid_unavailable", false);

        /* renamed from: v */
        public static final AppsFlyerIdentityOutcome f11473v = new AppsFlyerIdentityOutcome("UID_FAILED", 1, "uid_failed", false, 2, null);

        /* renamed from: A */
        public static final AppsFlyerIdentityOutcome f11462A = new AppsFlyerIdentityOutcome("SAVE_ATTEMPTED", 3, "save_attempted", false);

        /* renamed from: B */
        public static final AppsFlyerIdentityOutcome f11463B = new AppsFlyerIdentityOutcome("SAVE_CONFIRMED", 4, "save_confirmed", false);

        /* renamed from: M */
        public static final AppsFlyerIdentityOutcome f11465M = new AppsFlyerIdentityOutcome("SAVE_NETWORK_FAILED", 6, "save_network_failed", false, 2, null);

        /* renamed from: N */
        public static final AppsFlyerIdentityOutcome f11466N = new AppsFlyerIdentityOutcome("SAVE_THROTTLED", 7, "save_throttled", false, 2, null);

        /* renamed from: O */
        public static final AppsFlyerIdentityOutcome f11467O = new AppsFlyerIdentityOutcome("SAVE_SERVER_FAILED", 8, "save_server_failed", false, 2, null);

        /* renamed from: P */
        public static final AppsFlyerIdentityOutcome f11468P = new AppsFlyerIdentityOutcome("SAVE_REJECTED", 9, "save_rejected", false, 2, null);

        /* renamed from: Q */
        public static final AppsFlyerIdentityOutcome f11469Q = new AppsFlyerIdentityOutcome("RETRY_EXHAUSTED", 10, "retry_exhausted", false, 2, null);

        static {
            int i = 2;
            DefaultConstructorMarker defaultConstructorMarker = null;
            boolean z = false;
            f11474w = new AppsFlyerIdentityOutcome("UID_INVALID", 2, "uid_invalid", z, i, defaultConstructorMarker);
            f11464L = new AppsFlyerIdentityOutcome("SAVE_TIMEOUT", 5, "save_timeout", z, i, defaultConstructorMarker);
            AppsFlyerIdentityOutcome[] m5017b = m5017b();
            f11470R = m5017b;
            f11471S = AbstractC3261a.m14855a(m5017b);
        }

        public /* synthetic */ AppsFlyerIdentityOutcome(String str, int i, String str2, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, str2, (i2 & 2) != 0 ? true : z);
        }

        /* renamed from: b */
        private static final /* synthetic */ AppsFlyerIdentityOutcome[] m5017b() {
            return new AppsFlyerIdentityOutcome[]{f11472i, f11473v, f11474w, f11462A, f11463B, f11464L, f11465M, f11466N, f11467O, f11468P, f11469Q};
        }

        /* renamed from: c */
        public static qm1 m5018c() {
            return f11471S;
        }

        public static AppsFlyerIdentityOutcome valueOf(String str) {
            return (AppsFlyerIdentityOutcome) Enum.valueOf(AppsFlyerIdentityOutcome.class, str);
        }

        public static AppsFlyerIdentityOutcome[] values() {
            return (AppsFlyerIdentityOutcome[]) f11470R.clone();
        }

        /* renamed from: d, reason: from getter */
        public final boolean getFailure() {
            return this.failure;
        }

        /* renamed from: e, reason: from getter */
        public final String getWireValue() {
            return this.wireValue;
        }

        private AppsFlyerIdentityOutcome(String str, int i, String str2, boolean z) {
            this.wireValue = str2;
            this.failure = z;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/auth/AuthSignalTelemetry$AuthTabOutcome;", "", "", "wireValue", "", JourneyOutcome.FAILURE, "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "d", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "Z", "()Z", "i", "v", "w", "A", "B", "L", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class AuthTabOutcome {

        /* renamed from: M */
        private static final /* synthetic */ AuthTabOutcome[] f11480M;

        /* renamed from: N */
        private static final /* synthetic */ qm1 f11481N;

        /* renamed from: d, reason: from kotlin metadata */
        private final String wireValue;

        /* renamed from: e, reason: from kotlin metadata */
        private final boolean failure;

        /* renamed from: i */
        public static final AuthTabOutcome f11482i = new AuthTabOutcome("OK", 0, "ok", false);

        /* renamed from: v */
        public static final AuthTabOutcome f11483v = new AuthTabOutcome("OTHER_LINK", 1, "other_link", false);

        /* renamed from: w */
        public static final AuthTabOutcome f11484w = new AuthTabOutcome("CANCELED", 2, "canceled", false);

        /* renamed from: A */
        public static final AuthTabOutcome f11477A = new AuthTabOutcome("VERIFICATION_FAILED", 3, "verification_failed", false, 2, null);

        /* renamed from: B */
        public static final AuthTabOutcome f11478B = new AuthTabOutcome("VERIFICATION_TIMED_OUT", 4, "verification_timed_out", false, 2, null);

        /* renamed from: L */
        public static final AuthTabOutcome f11479L = new AuthTabOutcome("UNKNOWN", 5, "unknown", false, 2, null);

        static {
            AuthTabOutcome[] m5021b = m5021b();
            f11480M = m5021b;
            f11481N = AbstractC3261a.m14855a(m5021b);
        }

        public /* synthetic */ AuthTabOutcome(String str, int i, String str2, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, str2, (i2 & 2) != 0 ? true : z);
        }

        /* renamed from: b */
        private static final /* synthetic */ AuthTabOutcome[] m5021b() {
            return new AuthTabOutcome[]{f11482i, f11483v, f11484w, f11477A, f11478B, f11479L};
        }

        /* renamed from: c */
        public static qm1 m5022c() {
            return f11481N;
        }

        public static AuthTabOutcome valueOf(String str) {
            return (AuthTabOutcome) Enum.valueOf(AuthTabOutcome.class, str);
        }

        public static AuthTabOutcome[] values() {
            return (AuthTabOutcome[]) f11480M.clone();
        }

        /* renamed from: d, reason: from getter */
        public final boolean getFailure() {
            return this.failure;
        }

        /* renamed from: e, reason: from getter */
        public final String getWireValue() {
            return this.wireValue;
        }

        private AuthTabOutcome(String str, int i, String str2, boolean z) {
            this.wireValue = str2;
            this.failure = z;
        }
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$adoptAuthKitTokens$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1022, 1042}, m19203m = "adoptAuthKitTokens", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$adoptAuthKitTokens$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f11578A;

    /* renamed from: B */
    Object f11579B;

    /* renamed from: L */
    /* synthetic */ Object f11580L;

    /* renamed from: M */
    final /* synthetic */ AuthenticatorRepository f11581M;

    /* renamed from: N */
    int f11582N;

    /* renamed from: d */
    Object f11583d;

    /* renamed from: e */
    Object f11584e;

    /* renamed from: i */
    Object f11585i;

    /* renamed from: v */
    Object f11586v;

    /* renamed from: w */
    Object f11587w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$adoptAuthKitTokens$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$adoptAuthKitTokens$1> nv0Var) {
        super(nv0Var);
        this.f11581M = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5032D;
        this.f11580L = obj;
        this.f11582N |= Integer.MIN_VALUE;
        m5032D = this.f11581M.m5032D(null, null, null, this);
        return m5032D;
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$armAuthKitSignIn$2.java =====
package com.wispr.auth;

import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p000.C3210ju;
import p000.C3410lu;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository$armAuthKitSignIn$2", m19201f = "AuthenticatorRepository.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$armAuthKitSignIn$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    int f11588d;

    /* renamed from: e */
    final /* synthetic */ AuthenticatorRepository f11589e;

    /* renamed from: i */
    final /* synthetic */ C3410lu f11590i;

    /* renamed from: v */
    final /* synthetic */ Job f11591v;

    /* renamed from: w */
    final /* synthetic */ int f11592w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$armAuthKitSignIn$2(AuthenticatorRepository authenticatorRepository, C3410lu c3410lu, Job job, int i, nv0<? super AuthenticatorRepository$armAuthKitSignIn$2> nv0Var) {
        super(2, nv0Var);
        this.f11589e = authenticatorRepository;
        this.f11590i = c3410lu;
        this.f11591v = job;
        this.f11592w = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final boolean m5156g(AuthenticatorRepository authenticatorRepository, Job job, int i) {
        boolean m5030A0;
        m5030A0 = authenticatorRepository.m5030A0(job, i);
        return m5030A0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AuthenticatorRepository$armAuthKitSignIn$2(this.f11589e, this.f11590i, this.f11591v, this.f11592w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((AuthenticatorRepository$armAuthKitSignIn$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C3210ju c3210ju;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.f11588d != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        c3210ju = this.f11589e.authKitSignInGate;
        C3410lu c3410lu = this.f11590i;
        AuthenticatorRepository authenticatorRepository = this.f11589e;
        Job job = this.f11591v;
        int i = this.f11592w;
        C1723g c1723g = new C1723g(0);
        c1723g.f11932e = authenticatorRepository;
        c1723g.f11933i = job;
        c1723g.f11934v = i;
        VarHandle.storeStoreFence();
        return Boolean.valueOf(c3210ju.m14387b(c3410lu, c1723g));
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$armNativeSignIn$2.java =====
package com.wispr.auth;

import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p000.nv0;
import p000.ra0;
import p000.rz3;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository$armNativeSignIn$2", m19201f = "AuthenticatorRepository.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$armNativeSignIn$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f11593d;

    /* renamed from: e */
    final /* synthetic */ AuthenticatorRepository f11594e;

    /* renamed from: i */
    final /* synthetic */ AbstractC1719c f11595i;

    /* renamed from: v */
    final /* synthetic */ Job f11596v;

    /* renamed from: w */
    final /* synthetic */ int f11597w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$armNativeSignIn$2(AuthenticatorRepository authenticatorRepository, AbstractC1719c abstractC1719c, Job job, int i, nv0<? super AuthenticatorRepository$armNativeSignIn$2> nv0Var) {
        super(2, nv0Var);
        this.f11594e = authenticatorRepository;
        this.f11595i = abstractC1719c;
        this.f11596v = job;
        this.f11597w = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final boolean m5158g(AuthenticatorRepository authenticatorRepository, Job job, int i) {
        boolean m5030A0;
        m5030A0 = authenticatorRepository.m5030A0(job, i);
        return m5030A0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AuthenticatorRepository$armNativeSignIn$2(this.f11594e, this.f11595i, this.f11596v, this.f11597w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AuthenticatorRepository$armNativeSignIn$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        rz3 rz3Var;
        Function0 function0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.f11593d != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        rz3Var = this.f11594e.nativeSignInGate;
        String name = this.f11595i.getName();
        function0 = this.f11594e.wallClock;
        long longValue = ((Number) function0.invoke()).longValue();
        AuthenticatorRepository authenticatorRepository = this.f11594e;
        Job job = this.f11596v;
        int i = this.f11597w;
        C1723g c1723g = new C1723g(1);
        c1723g.f11932e = authenticatorRepository;
        c1723g.f11933i = job;
        c1723g.f11934v = i;
        VarHandle.storeStoreFence();
        rz3Var.m18843c(name, longValue, c1723g);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$authWithApple$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {633, 636, 643, 645}, m19203m = "authWithApple", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$authWithApple$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f11598A;

    /* renamed from: B */
    Object f11599B;

    /* renamed from: L */
    int f11600L;

    /* renamed from: M */
    /* synthetic */ Object f11601M;

    /* renamed from: N */
    final /* synthetic */ AuthenticatorRepository f11602N;

    /* renamed from: O */
    int f11603O;

    /* renamed from: d */
    Object f11604d;

    /* renamed from: e */
    Object f11605e;

    /* renamed from: i */
    Object f11606i;

    /* renamed from: v */
    Object f11607v;

    /* renamed from: w */
    Object f11608w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$authWithApple$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$authWithApple$1> nv0Var) {
        super(nv0Var);
        this.f11602N = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11601M = obj;
        this.f11603O |= Integer.MIN_VALUE;
        return this.f11602N.m5107J(this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$authWithApple$3$1.java =====
package com.wispr.auth;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC3173iu;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Liu;", "Ln55;", "", "<anonymous>", "(Liu;)Ln55;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository$authWithApple$3$1", m19201f = "AuthenticatorRepository.kt", m19202l = {636}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$authWithApple$3$1 extends SuspendLambda implements Function2<InterfaceC3173iu, nv0<? super n55<Unit>>, Object> {

    /* renamed from: d */
    int f11609d;

    /* renamed from: e */
    private /* synthetic */ Object f11610e;

    public AuthenticatorRepository$authWithApple$3$1(nv0<? super AuthenticatorRepository$authWithApple$3$1> nv0Var) {
        super(2, nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AuthenticatorRepository$authWithApple$3$1 authenticatorRepository$authWithApple$3$1 = new AuthenticatorRepository$authWithApple$3$1(nv0Var);
        authenticatorRepository$authWithApple$3$1.f11610e = obj;
        return authenticatorRepository$authWithApple$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object invoke(InterfaceC3173iu interfaceC3173iu, nv0<? super n55<Unit>> nv0Var) {
        return ((AuthenticatorRepository$authWithApple$3$1) create(interfaceC3173iu, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC3173iu interfaceC3173iu = (InterfaceC3173iu) this.f11610e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f11609d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.f11610e = null;
        this.f11609d = 1;
        Object m13981c = interfaceC3173iu.m13981c("android", this);
        return m13981c == coroutineSingletons ? coroutineSingletons : m13981c;
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$authWithGoogle$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {575, 578, 585, 587}, m19203m = "authWithGoogle", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$authWithGoogle$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f11611A;

    /* renamed from: B */
    Object f11612B;

    /* renamed from: L */
    int f11613L;

    /* renamed from: M */
    /* synthetic */ Object f11614M;

    /* renamed from: N */
    final /* synthetic */ AuthenticatorRepository f11615N;

    /* renamed from: O */
    int f11616O;

    /* renamed from: d */
    Object f11617d;

    /* renamed from: e */
    Object f11618e;

    /* renamed from: i */
    Object f11619i;

    /* renamed from: v */
    Object f11620v;

    /* renamed from: w */
    Object f11621w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$authWithGoogle$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$authWithGoogle$1> nv0Var) {
        super(nv0Var);
        this.f11615N = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11614M = obj;
        this.f11616O |= Integer.MIN_VALUE;
        return this.f11615N.m5108K(this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$authWithGoogle$3$1.java =====
package com.wispr.auth;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC3173iu;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Liu;", "Ln55;", "", "<anonymous>", "(Liu;)Ln55;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository$authWithGoogle$3$1", m19201f = "AuthenticatorRepository.kt", m19202l = {578}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$authWithGoogle$3$1 extends SuspendLambda implements Function2<InterfaceC3173iu, nv0<? super n55<Unit>>, Object> {

    /* renamed from: d */
    int f11622d;

    /* renamed from: e */
    private /* synthetic */ Object f11623e;

    public AuthenticatorRepository$authWithGoogle$3$1(nv0<? super AuthenticatorRepository$authWithGoogle$3$1> nv0Var) {
        super(2, nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AuthenticatorRepository$authWithGoogle$3$1 authenticatorRepository$authWithGoogle$3$1 = new AuthenticatorRepository$authWithGoogle$3$1(nv0Var);
        authenticatorRepository$authWithGoogle$3$1.f11623e = obj;
        return authenticatorRepository$authWithGoogle$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object invoke(InterfaceC3173iu interfaceC3173iu, nv0<? super n55<Unit>> nv0Var) {
        return ((AuthenticatorRepository$authWithGoogle$3$1) create(interfaceC3173iu, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC3173iu interfaceC3173iu = (InterfaceC3173iu) this.f11623e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f11622d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.f11623e = null;
        this.f11622d = 1;
        Object m13980b = interfaceC3173iu.m13980b("android", this);
        return m13980b == coroutineSingletons ? coroutineSingletons : m13980b;
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$authWithMicrosoft$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {602, 609, 616, 618}, m19203m = "authWithMicrosoft", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$authWithMicrosoft$1 extends ContinuationImpl {

    /* renamed from: A */
    int f11624A;

    /* renamed from: B */
    /* synthetic */ Object f11625B;

    /* renamed from: L */
    final /* synthetic */ AuthenticatorRepository f11626L;

    /* renamed from: M */
    int f11627M;

    /* renamed from: d */
    Object f11628d;

    /* renamed from: e */
    Object f11629e;

    /* renamed from: i */
    Object f11630i;

    /* renamed from: v */
    Object f11631v;

    /* renamed from: w */
    Object f11632w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$authWithMicrosoft$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$authWithMicrosoft$1> nv0Var) {
        super(nv0Var);
        this.f11626L = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11625B = obj;
        this.f11627M |= Integer.MIN_VALUE;
        return this.f11626L.m5109L(this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$authWithMicrosoft$3$1.java =====
package com.wispr.auth;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC3173iu;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Liu;", "Ln55;", "", "<anonymous>", "(Liu;)Ln55;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository$authWithMicrosoft$3$1", m19201f = "AuthenticatorRepository.kt", m19202l = {609}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$authWithMicrosoft$3$1 extends SuspendLambda implements Function2<InterfaceC3173iu, nv0<? super n55<Unit>>, Object> {

    /* renamed from: d */
    int f11633d;

    /* renamed from: e */
    private /* synthetic */ Object f11634e;

    public AuthenticatorRepository$authWithMicrosoft$3$1(nv0<? super AuthenticatorRepository$authWithMicrosoft$3$1> nv0Var) {
        super(2, nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AuthenticatorRepository$authWithMicrosoft$3$1 authenticatorRepository$authWithMicrosoft$3$1 = new AuthenticatorRepository$authWithMicrosoft$3$1(nv0Var);
        authenticatorRepository$authWithMicrosoft$3$1.f11634e = obj;
        return authenticatorRepository$authWithMicrosoft$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object invoke(InterfaceC3173iu interfaceC3173iu, nv0<? super n55<Unit>> nv0Var) {
        return ((AuthenticatorRepository$authWithMicrosoft$3$1) create(interfaceC3173iu, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC3173iu interfaceC3173iu = (InterfaceC3173iu) this.f11634e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f11633d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.f11634e = null;
        this.f11633d = 1;
        Object m13979a = interfaceC3173iu.m13979a("android", this);
        return m13979a == coroutineSingletons ? coroutineSingletons : m13979a;
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$authWithSso$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {662, 665, 672, 678}, m19203m = "authWithSso", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$authWithSso$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f11635A;

    /* renamed from: B */
    Object f11636B;

    /* renamed from: L */
    Object f11637L;

    /* renamed from: M */
    int f11638M;

    /* renamed from: N */
    /* synthetic */ Object f11639N;

    /* renamed from: O */
    final /* synthetic */ AuthenticatorRepository f11640O;

    /* renamed from: P */
    int f11641P;

    /* renamed from: d */
    Object f11642d;

    /* renamed from: e */
    Object f11643e;

    /* renamed from: i */
    Object f11644i;

    /* renamed from: v */
    Object f11645v;

    /* renamed from: w */
    Object f11646w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$authWithSso$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$authWithSso$1> nv0Var) {
        super(nv0Var);
        this.f11640O = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11639N = obj;
        this.f11641P |= Integer.MIN_VALUE;
        return this.f11640O.m5110M(null, this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$authWithSso$3$1.java =====
package com.wispr.auth;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC3173iu;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Liu;", "Ln55;", "", "<anonymous>", "(Liu;)Ln55;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository$authWithSso$3$1", m19201f = "AuthenticatorRepository.kt", m19202l = {665}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$authWithSso$3$1 extends SuspendLambda implements Function2<InterfaceC3173iu, nv0<? super n55<Unit>>, Object> {

    /* renamed from: d */
    int f11647d;

    /* renamed from: e */
    private /* synthetic */ Object f11648e;

    /* renamed from: i */
    final /* synthetic */ String f11649i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$authWithSso$3$1(String str, nv0<? super AuthenticatorRepository$authWithSso$3$1> nv0Var) {
        super(2, nv0Var);
        this.f11649i = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AuthenticatorRepository$authWithSso$3$1 authenticatorRepository$authWithSso$3$1 = new AuthenticatorRepository$authWithSso$3$1(this.f11649i, nv0Var);
        authenticatorRepository$authWithSso$3$1.f11648e = obj;
        return authenticatorRepository$authWithSso$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object invoke(InterfaceC3173iu interfaceC3173iu, nv0<? super n55<Unit>> nv0Var) {
        return ((AuthenticatorRepository$authWithSso$3$1) create(interfaceC3173iu, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC3173iu interfaceC3173iu = (InterfaceC3173iu) this.f11648e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f11647d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        String str = this.f11649i;
        this.f11648e = null;
        this.f11647d = 1;
        Object m13983e = interfaceC3173iu.m13983e(str, "android", this);
        return m13983e == coroutineSingletons ? coroutineSingletons : m13983e;
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$beginSignInAttempt$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1168, 1170, 1171, 1180}, m19203m = "beginSignInAttempt", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$beginSignInAttempt$1 extends ContinuationImpl {

    /* renamed from: A */
    boolean f11650A;

    /* renamed from: B */
    /* synthetic */ Object f11651B;

    /* renamed from: L */
    final /* synthetic */ AuthenticatorRepository f11652L;

    /* renamed from: M */
    int f11653M;

    /* renamed from: d */
    Object f11654d;

    /* renamed from: e */
    Object f11655e;

    /* renamed from: i */
    Object f11656i;

    /* renamed from: v */
    Object f11657v;

    /* renamed from: w */
    boolean f11658w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$beginSignInAttempt$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$beginSignInAttempt$1> nv0Var) {
        super(nv0Var);
        this.f11652L = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5044P;
        this.f11651B = obj;
        this.f11653M |= Integer.MIN_VALUE;
        m5044P = this.f11652L.m5044P(null, this);
        return m5044P;
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$beginSignInAttempt$3$1.java =====
package com.wispr.auth;

import com.wispr.auth.workos.WorkOsSessionDelegate;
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
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository$beginSignInAttempt$3$1", m19201f = "AuthenticatorRepository.kt", m19202l = {1180}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$beginSignInAttempt$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f11659d;

    /* renamed from: e */
    final /* synthetic */ AuthenticatorRepository f11660e;

    /* renamed from: i */
    final /* synthetic */ boolean f11661i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$beginSignInAttempt$3$1(AuthenticatorRepository authenticatorRepository, boolean z, nv0<? super AuthenticatorRepository$beginSignInAttempt$3$1> nv0Var) {
        super(2, nv0Var);
        this.f11660e = authenticatorRepository;
        this.f11661i = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AuthenticatorRepository$beginSignInAttempt$3$1(this.f11660e, this.f11661i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AuthenticatorRepository$beginSignInAttempt$3$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x63 x63Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f11659d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            x63Var = this.f11660e.workOsSessionDelegate;
            WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) ((te1) x63Var).get();
            boolean z = this.f11661i;
            this.f11659d = 1;
            if (workOsSessionDelegate.m5669y(z, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/auth/AuthenticatorRepository$beginSignInAttempt$admitted$1.java =====
package com.wispr.auth;

import com.wispr.auth.workos.WorkOsSessionDelegate;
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
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository$beginSignInAttempt$admitted$1", m19201f = "AuthenticatorRepository.kt", m19202l = {1170}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$beginSignInAttempt$admitted$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    int f11662d;

    /* renamed from: e */
    final /* synthetic */ AuthenticatorRepository f11663e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$beginSignInAttempt$admitted$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$beginSignInAttempt$admitted$1> nv0Var) {
        super(2, nv0Var);
        this.f11663e = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AuthenticatorRepository$beginSignInAttempt$admitted$1(this.f11663e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((AuthenticatorRepository$beginSignInAttempt$admitted$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x63 x63Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f11662d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        x63Var = this.f11663e.workOsSessionDelegate;
        WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) ((te1) x63Var).get();
        this.f11662d = 1;
        Object m5652I = workOsSessionDelegate.m5652I(this);
        return m5652I == coroutineSingletons ? coroutineSingletons : m5652I;
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$beginSignInAttempt$workOs$1.java =====
package com.wispr.auth;

import com.wispr.analytics.AnalyticsInteractor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class AuthenticatorRepository$beginSignInAttempt$workOs$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public AuthenticatorRepository$beginSignInAttempt$workOs$1(Object obj) {
        super(0, obj, AnalyticsInteractor.class, "isWorkosCapableAuthEnabled", "isWorkosCapableAuthEnabled()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((AnalyticsInteractor) this.receiver).isWorkosCapableAuthEnabled());
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$beginSignInAttempt$workOs$2.java =====
package com.wispr.auth;

import com.wispr.auth.workos.WorkOsPrimaryArm;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p000.n53;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class AuthenticatorRepository$beginSignInAttempt$workOs$2 extends FunctionReferenceImpl implements Function0<WorkOsPrimaryArm> {
    public AuthenticatorRepository$beginSignInAttempt$workOs$2(Object obj) {
        super(0, obj, n53.class, "active", "active()Lcom/wispr/auth/workos/WorkOsPrimaryArm;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final WorkOsPrimaryArm invoke() {
        return ((n53) this.receiver).m16849a();
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$checkEmailVerificationStatus$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1537}, m19203m = "checkEmailVerificationStatus", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$checkEmailVerificationStatus$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f11667d;

    /* renamed from: e */
    /* synthetic */ Object f11668e;

    /* renamed from: i */
    final /* synthetic */ AuthenticatorRepository f11669i;

    /* renamed from: v */
    int f11670v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$checkEmailVerificationStatus$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$checkEmailVerificationStatus$1> nv0Var) {
        super(nv0Var);
        this.f11669i = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11668e = obj;
        this.f11670v |= Integer.MIN_VALUE;
        return this.f11669i.m5116U(null, this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$checkUserStatus$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1223}, m19203m = "checkUserStatus", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$checkUserStatus$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f11671d;

    /* renamed from: e */
    /* synthetic */ Object f11672e;

    /* renamed from: i */
    final /* synthetic */ AuthenticatorRepository f11673i;

    /* renamed from: v */
    int f11674v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$checkUserStatus$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$checkUserStatus$1> nv0Var) {
        super(nv0Var);
        this.f11673i = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11672e = obj;
        this.f11674v |= Integer.MIN_VALUE;
        return this.f11673i.m5118V(null, this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$getGrpcRequestHeaders$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1112}, m19203m = "getGrpcRequestHeaders", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$getGrpcRequestHeaders$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f11680d;

    /* renamed from: e */
    Object f11681e;

    /* renamed from: i */
    /* synthetic */ Object f11682i;

    /* renamed from: v */
    final /* synthetic */ AuthenticatorRepository f11683v;

    /* renamed from: w */
    int f11684w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$getGrpcRequestHeaders$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$getGrpcRequestHeaders$1> nv0Var) {
        super(nv0Var);
        this.f11683v = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11682i = obj;
        this.f11684w |= Integer.MIN_VALUE;
        return this.f11683v.m5137l0(null, this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$handleAuthResponse$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {691}, m19203m = "handleAuthResponse", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$handleAuthResponse$1 extends ContinuationImpl {

    /* renamed from: A */
    /* synthetic */ Object f11685A;

    /* renamed from: B */
    final /* synthetic */ AuthenticatorRepository f11686B;

    /* renamed from: L */
    int f11687L;

    /* renamed from: d */
    Object f11688d;

    /* renamed from: e */
    Object f11689e;

    /* renamed from: i */
    Object f11690i;

    /* renamed from: v */
    Object f11691v;

    /* renamed from: w */
    int f11692w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$handleAuthResponse$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$handleAuthResponse$1> nv0Var) {
        super(nv0Var);
        this.f11686B = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5094x0;
        this.f11685A = obj;
        this.f11687L |= Integer.MIN_VALUE;
        m5094x0 = this.f11686B.m5094x0(null, null, 0, this);
        return m5094x0;
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$handleAuthSuccess$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {951, 962, 985}, m19203m = "handleAuthSuccess", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$handleAuthSuccess$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f11693A;

    /* renamed from: B */
    Object f11694B;

    /* renamed from: L */
    Object f11695L;

    /* renamed from: M */
    long f11696M;

    /* renamed from: N */
    boolean f11697N;

    /* renamed from: O */
    /* synthetic */ Object f11698O;

    /* renamed from: P */
    final /* synthetic */ AuthenticatorRepository f11699P;

    /* renamed from: Q */
    int f11700Q;

    /* renamed from: d */
    Object f11701d;

    /* renamed from: e */
    Object f11702e;

    /* renamed from: i */
    Object f11703i;

    /* renamed from: v */
    Object f11704v;

    /* renamed from: w */
    Object f11705w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$handleAuthSuccess$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$handleAuthSuccess$1> nv0Var) {
        super(nv0Var);
        this.f11699P = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11698O = obj;
        this.f11700Q |= Integer.MIN_VALUE;
        return this.f11699P.m5148y0(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$handleAuthSuccess$2.java =====
package com.wispr.auth;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.C3210ju;
import p000.C3410lu;
import p000.nv0;
import p000.ra0;
import p000.rz3;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Pair;", "Llu;", "", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lkotlin/Pair;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository$handleAuthSuccess$2", m19201f = "AuthenticatorRepository.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$handleAuthSuccess$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Pair<? extends C3410lu, ? extends Boolean>>, Object> {

    /* renamed from: d */
    int f11706d;

    /* renamed from: e */
    final /* synthetic */ AuthenticatorRepository f11707e;

    /* renamed from: i */
    final /* synthetic */ long f11708i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$handleAuthSuccess$2(AuthenticatorRepository authenticatorRepository, long j, nv0<? super AuthenticatorRepository$handleAuthSuccess$2> nv0Var) {
        super(2, nv0Var);
        this.f11707e = authenticatorRepository;
        this.f11708i = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AuthenticatorRepository$handleAuthSuccess$2(this.f11707e, this.f11708i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Pair<C3410lu, Boolean>> nv0Var) {
        return ((AuthenticatorRepository$handleAuthSuccess$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C3210ju c3210ju;
        rz3 rz3Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.f11706d != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        c3210ju = this.f11707e.authKitSignInGate;
        C3410lu m14388e = c3210ju.m14388e();
        rz3Var = this.f11707e.nativeSignInGate;
        return new Pair(m14388e, Boolean.valueOf(rz3Var.m18844g(this.f11708i)));
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$importDeviceCodeSupabaseSession$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {913}, m19203m = "importDeviceCodeSupabaseSession", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$importDeviceCodeSupabaseSession$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f11709d;

    /* renamed from: e */
    Object f11710e;

    /* renamed from: i */
    /* synthetic */ Object f11711i;

    /* renamed from: v */
    final /* synthetic */ AuthenticatorRepository f11712v;

    /* renamed from: w */
    int f11713w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$importDeviceCodeSupabaseSession$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$importDeviceCodeSupabaseSession$1> nv0Var) {
        super(nv0Var);
        this.f11712v = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5097z0;
        this.f11711i = obj;
        this.f11713w |= Integer.MIN_VALUE;
        m5097z0 = this.f11712v.m5097z0(null, this);
        return m5097z0;
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$pingForIpBlockCheck$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1074}, m19203m = "pingForIpBlockCheck", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$pingForIpBlockCheck$1 extends ContinuationImpl {

    /* renamed from: d */
    /* synthetic */ Object f11714d;

    /* renamed from: e */
    final /* synthetic */ AuthenticatorRepository f11715e;

    /* renamed from: i */
    int f11716i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$pingForIpBlockCheck$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$pingForIpBlockCheck$1> nv0Var) {
        super(nv0Var);
        this.f11715e = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11714d = obj;
        this.f11716i |= Integer.MIN_VALUE;
        return this.f11715e.m5106I0(this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$requestPasswordReset$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1560}, m19203m = "requestPasswordReset", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$requestPasswordReset$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f11717d;

    /* renamed from: e */
    Object f11718e;

    /* renamed from: i */
    /* synthetic */ Object f11719i;

    /* renamed from: v */
    final /* synthetic */ AuthenticatorRepository f11720v;

    /* renamed from: w */
    int f11721w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$requestPasswordReset$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$requestPasswordReset$1> nv0Var) {
        super(nv0Var);
        this.f11720v = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11719i = obj;
        this.f11721w |= Integer.MIN_VALUE;
        return this.f11720v.m5115T0(null, this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$resendEmailOtp$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1632}, m19203m = "resendEmailOtp", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$resendEmailOtp$1 extends ContinuationImpl {

    /* renamed from: A */
    int f11722A;

    /* renamed from: d */
    Object f11723d;

    /* renamed from: e */
    Object f11724e;

    /* renamed from: i */
    Object f11725i;

    /* renamed from: v */
    /* synthetic */ Object f11726v;

    /* renamed from: w */
    final /* synthetic */ AuthenticatorRepository f11727w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$resendEmailOtp$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$resendEmailOtp$1> nv0Var) {
        super(nv0Var);
        this.f11727w = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11726v = obj;
        this.f11722A |= Integer.MIN_VALUE;
        return this.f11727w.m5117U0(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$resendVerificationEmail$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1592, 1595}, m19203m = "resendVerificationEmail", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$resendVerificationEmail$1 extends ContinuationImpl {

    /* renamed from: A */
    /* synthetic */ Object f11728A;

    /* renamed from: B */
    final /* synthetic */ AuthenticatorRepository f11729B;

    /* renamed from: L */
    int f11730L;

    /* renamed from: d */
    Object f11731d;

    /* renamed from: e */
    Object f11732e;

    /* renamed from: i */
    Object f11733i;

    /* renamed from: v */
    Object f11734v;

    /* renamed from: w */
    int f11735w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$resendVerificationEmail$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$resendVerificationEmail$1> nv0Var) {
        super(nv0Var);
        this.f11729B = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11728A = obj;
        this.f11730L |= Integer.MIN_VALUE;
        return this.f11729B.m5120W0(null, this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$signInFlagWait$3.java =====
package com.wispr.auth;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class AuthenticatorRepository$signInFlagWait$3 extends FunctionReferenceImpl implements Function0<Long> {

    /* renamed from: d */
    public static final AuthenticatorRepository$signInFlagWait$3 f11736d = new AuthenticatorRepository$signInFlagWait$3();

    public AuthenticatorRepository$signInFlagWait$3() {
        super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$signInWithEmail$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1262, 1271, 1299, 1320}, m19203m = "signInWithEmail", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$signInWithEmail$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f11737A;

    /* renamed from: B */
    Object f11738B;

    /* renamed from: L */
    Object f11739L;

    /* renamed from: M */
    Object f11740M;

    /* renamed from: N */
    Object f11741N;

    /* renamed from: O */
    Object f11742O;

    /* renamed from: P */
    /* synthetic */ Object f11743P;

    /* renamed from: Q */
    final /* synthetic */ AuthenticatorRepository f11744Q;

    /* renamed from: R */
    int f11745R;

    /* renamed from: d */
    Object f11746d;

    /* renamed from: e */
    Object f11747e;

    /* renamed from: i */
    Object f11748i;

    /* renamed from: v */
    Object f11749v;

    /* renamed from: w */
    Object f11750w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$signInWithEmail$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$signInWithEmail$1> nv0Var) {
        super(nv0Var);
        this.f11744Q = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11743P = obj;
        this.f11745R |= Integer.MIN_VALUE;
        return this.f11744Q.m5127c1(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$signOut$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1094}, m19203m = "signOut", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$signOut$1 extends ContinuationImpl {

    /* renamed from: d */
    boolean f11751d;

    /* renamed from: e */
    /* synthetic */ Object f11752e;

    /* renamed from: i */
    final /* synthetic */ AuthenticatorRepository f11753i;

    /* renamed from: v */
    int f11754v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$signOut$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$signOut$1> nv0Var) {
        super(nv0Var);
        this.f11753i = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11752e = obj;
        this.f11754v |= Integer.MIN_VALUE;
        return this.f11753i.m5129d1(false, this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$signUpWithEmail$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1468, 1477, 1500}, m19203m = "signUpWithEmail", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$signUpWithEmail$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f11755A;

    /* renamed from: B */
    Object f11756B;

    /* renamed from: L */
    Object f11757L;

    /* renamed from: M */
    Object f11758M;

    /* renamed from: N */
    Object f11759N;

    /* renamed from: O */
    int f11760O;

    /* renamed from: P */
    /* synthetic */ Object f11761P;

    /* renamed from: Q */
    final /* synthetic */ AuthenticatorRepository f11762Q;

    /* renamed from: R */
    int f11763R;

    /* renamed from: d */
    Object f11764d;

    /* renamed from: e */
    Object f11765e;

    /* renamed from: i */
    Object f11766i;

    /* renamed from: v */
    Object f11767v;

    /* renamed from: w */
    Object f11768w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$signUpWithEmail$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$signUpWithEmail$1> nv0Var) {
        super(nv0Var);
        this.f11762Q = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11761P = obj;
        this.f11763R |= Integer.MIN_VALUE;
        return this.f11762Q.m5133g1(null, null, null, this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$startAuthKitSignIn$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {744, 756}, m19203m = "startAuthKitSignIn", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$startAuthKitSignIn$1 extends ContinuationImpl {

    /* renamed from: A */
    int f11769A;

    /* renamed from: B */
    /* synthetic */ Object f11770B;

    /* renamed from: L */
    final /* synthetic */ AuthenticatorRepository f11771L;

    /* renamed from: M */
    int f11772M;

    /* renamed from: d */
    Object f11773d;

    /* renamed from: e */
    Object f11774e;

    /* renamed from: i */
    Object f11775i;

    /* renamed from: v */
    Object f11776v;

    /* renamed from: w */
    Object f11777w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$startAuthKitSignIn$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$startAuthKitSignIn$1> nv0Var) {
        super(nv0Var);
        this.f11771L = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5067h1;
        this.f11770B = obj;
        this.f11772M |= Integer.MIN_VALUE;
        m5067h1 = this.f11771L.m5067h1(null, null, null, null, this);
        return m5067h1;
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$startDeviceCodeWorkOsLogin$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {786}, m19203m = "startDeviceCodeWorkOsLogin", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$startDeviceCodeWorkOsLogin$1 extends ContinuationImpl {

    /* renamed from: A */
    /* synthetic */ Object f11778A;

    /* renamed from: B */
    final /* synthetic */ AuthenticatorRepository f11779B;

    /* renamed from: L */
    int f11780L;

    /* renamed from: d */
    Object f11781d;

    /* renamed from: e */
    Object f11782e;

    /* renamed from: i */
    Object f11783i;

    /* renamed from: v */
    Object f11784v;

    /* renamed from: w */
    int f11785w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$startDeviceCodeWorkOsLogin$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$startDeviceCodeWorkOsLogin$1> nv0Var) {
        super(nv0Var);
        this.f11779B = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5070i1;
        this.f11778A = obj;
        this.f11780L |= Integer.MIN_VALUE;
        m5070i1 = this.f11779B.m5070i1(null, null, null, null, this);
        return m5070i1;
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$startDeviceCodeWorkOsLogin$poll$1.java =====
package com.wispr.auth;

import com.wispr.auth.session.SessionCoordinator;
import com.wispr.auth.workos.DeviceCodeAuthClient;
import com.wispr.auth.workos.InterfaceC1771a;
import com.wispr.auth.workos.TokenProvider;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;
import p000.bw6;
import p000.db0;
import p000.dw6;
import p000.jz2;
import p000.nb1;
import p000.nv0;
import p000.pb1;
import p000.ra0;
import p000.sz0;
import p000.xs2;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository$startDeviceCodeWorkOsLogin$poll$1", m19201f = "AuthenticatorRepository.kt", m19202l = {794, 801, 813}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$startDeviceCodeWorkOsLogin$poll$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    int f11786A;

    /* renamed from: B */
    int f11787B;

    /* renamed from: L */
    private /* synthetic */ Object f11788L;

    /* renamed from: M */
    final /* synthetic */ AuthenticatorRepository f11789M;

    /* renamed from: N */
    final /* synthetic */ UUID f11790N;

    /* renamed from: O */
    final /* synthetic */ dw6 f11791O;

    /* renamed from: P */
    final /* synthetic */ String f11792P;

    /* renamed from: d */
    Object f11793d;

    /* renamed from: e */
    Object f11794e;

    /* renamed from: i */
    Object f11795i;

    /* renamed from: v */
    Object f11796v;

    /* renamed from: w */
    int f11797w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$startDeviceCodeWorkOsLogin$poll$1(AuthenticatorRepository authenticatorRepository, UUID uuid, dw6 dw6Var, String str, nv0<? super AuthenticatorRepository$startDeviceCodeWorkOsLogin$poll$1> nv0Var) {
        super(2, nv0Var);
        this.f11789M = authenticatorRepository;
        this.f11790N = uuid;
        this.f11791O = dw6Var;
        this.f11792P = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AuthenticatorRepository$startDeviceCodeWorkOsLogin$poll$1 authenticatorRepository$startDeviceCodeWorkOsLogin$poll$1 = new AuthenticatorRepository$startDeviceCodeWorkOsLogin$poll$1(this.f11789M, this.f11790N, this.f11791O, this.f11792P, nv0Var);
        authenticatorRepository$startDeviceCodeWorkOsLogin$poll$1.f11788L = obj;
        return authenticatorRepository$startDeviceCodeWorkOsLogin$poll$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AuthenticatorRepository$startDeviceCodeWorkOsLogin$poll$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0141, code lost:
    
        if (r0 == r12) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f7  */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.wispr.auth.workos.a$b] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [pb1] */
    /* JADX WARN: Type inference failed for: r2v7, types: [pb1] */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.wispr.auth.workos.a$b] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DeviceCodeAuthClient m5069i0;
        int i;
        xs2 xs2Var;
        Object m5580c;
        Job job;
        InterfaceC1771a interfaceC1771a;
        Object m14480m;
        int i2;
        Object m5097z0;
        Object obj2;
        int i3;
        int i4;
        ?? r13;
        AtomicReference atomicReference;
        String m5693d;
        Object m5033E;
        SessionCoordinator sessionCoordinator;
        MutableSharedFlow mutableSharedFlow;
        String str;
        String str2;
        CoroutineScope coroutineScope = (CoroutineScope) this.f11788L;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i5 = this.f11787B;
        if (i5 == 0) {
            AbstractC3244b.m14748b(obj);
            Job job2 = (Job) coroutineScope.getF29181d().get(Job.Key.f28624d);
            m5069i0 = this.f11789M.m5069i0();
            UUID uuid = this.f11790N;
            uuid.getClass();
            this.f11788L = coroutineScope;
            this.f11793d = job2;
            this.f11787B = 1;
            i = 1;
            xs2Var = null;
            m5580c = DeviceCodeAuthClient.m5580c(m5069i0, uuid, 0L, 0L, 0L, this, 14, null);
            if (m5580c != coroutineSingletons) {
                job = job2;
            }
            return coroutineSingletons;
        }
        if (i5 == 1) {
            Job job3 = (Job) this.f11793d;
            AbstractC3244b.m14748b(obj);
            job = job3;
            i = 1;
            xs2Var = null;
            m5580c = obj;
        } else {
            if (i5 != 2) {
                if (i5 != 3) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                m5033E = obj;
                str2 = null;
                str = str2;
                if (!((Boolean) m5033E).booleanValue()) {
                    m5693d = bw6.ADOPT_FAILED;
                    if (m5693d != null) {
                        mutableSharedFlow = this.f11789M._deviceCodeFailedEvent;
                        mutableSharedFlow.mo15489b(new nb1("We couldn't finish setting up your account. Please try again.", m5693d));
                    }
                    return Unit.f27308a;
                }
                m5693d = str;
                if (m5693d != null) {
                }
                return Unit.f27308a;
            }
            i3 = this.f11797w;
            obj2 = (TokenProvider) this.f11796v;
            interfaceC1771a = (InterfaceC1771a) this.f11794e;
            job = (Job) this.f11793d;
            AbstractC3244b.m14748b(obj);
            i = 1;
            xs2Var = null;
            m5097z0 = obj;
            if (!((Boolean) m5097z0).booleanValue()) {
                i4 = i;
                r13 = xs2Var;
                atomicReference = this.f11789M.deviceCodePoll;
                if (!atomicReference.compareAndSet(job, r13)) {
                    if (i3 != 0) {
                        sessionCoordinator = this.f11789M.com.wispr.supabase.EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY java.lang.String;
                        sessionCoordinator.m5492B0(bw6.ADOPT_FAILED_SUPERSEDED, nb1.f32135d, this.f11791O);
                    }
                    return Unit.f27308a;
                }
                str = r13;
                if (interfaceC1771a instanceof InterfaceC1771a.b) {
                    if (i3 != 0) {
                        AuthenticatorRepository authenticatorRepository = this.f11789M;
                        pb1 m5697d = ((InterfaceC1771a.b) interfaceC1771a).m5697d();
                        dw6 dw6Var = this.f11791O;
                        this.f11788L = r13;
                        this.f11793d = r13;
                        this.f11794e = r13;
                        this.f11795i = r13;
                        this.f11796v = r13;
                        this.f11797w = i3;
                        this.f11786A = i4;
                        this.f11787B = 3;
                        m5033E = authenticatorRepository.m5033E(m5697d, dw6Var, this);
                        str2 = r13;
                    } else {
                        if (i4 == 0) {
                            if (obj2 == null) {
                                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos device-code tokens carry an issuer off the allowlist; refused", (Throwable) r13, 4, (Object) r13);
                                m5693d = "issuer_unknown";
                            } else {
                                m5693d = "import_failed";
                            }
                        }
                        m5693d = str;
                    }
                } else if (Intrinsics.m14858c(interfaceC1771a, InterfaceC1771a.c.f12814a)) {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#workos device-code login timed out (" + this.f11792P + ")");
                    m5693d = "timeout";
                } else {
                    if (!(interfaceC1771a instanceof InterfaceC1771a.a)) {
                        ra0.m18540d();
                        return r13;
                    }
                    InterfaceC1771a.a aVar = (InterfaceC1771a.a) interfaceC1771a;
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), db0.m9159i("#workos device-code login failed reason=", aVar.m5693d()), (Throwable) r13, 4, (Object) r13);
                    m5693d = aVar.m5693d();
                }
                if (m5693d != null) {
                }
                return Unit.f27308a;
            }
            i2 = i3;
            m14480m = obj2;
            obj2 = m14480m;
            i3 = i2;
            i4 = 0;
            r13 = xs2Var;
            atomicReference = this.f11789M.deviceCodePoll;
            if (!atomicReference.compareAndSet(job, r13)) {
            }
        }
        interfaceC1771a = (InterfaceC1771a) m5580c;
        ?? r2 = interfaceC1771a instanceof InterfaceC1771a.b ? (InterfaceC1771a.b) interfaceC1771a : xs2Var;
        ?? m5697d2 = r2 != null ? r2.m5697d() : xs2Var;
        m14480m = m5697d2 != null ? jz2.m14480m(jz2.m14476i(m5697d2.m17932e()), xs2Var, 2, xs2Var) : xs2Var;
        i2 = m14480m == TokenProvider.f12565v ? i : 0;
        if (m5697d2 != null && m14480m == TokenProvider.f12564i) {
            AuthenticatorRepository authenticatorRepository2 = this.f11789M;
            this.f11788L = coroutineScope;
            this.f11793d = job;
            this.f11794e = interfaceC1771a;
            this.f11795i = xs2Var;
            this.f11796v = m14480m;
            this.f11797w = i2;
            this.f11787B = 2;
            m5097z0 = authenticatorRepository2.m5097z0(m5697d2, this);
            if (m5097z0 != coroutineSingletons) {
                obj2 = m14480m;
                i3 = i2;
                xs2Var = xs2Var;
                if (!((Boolean) m5097z0).booleanValue()) {
                }
            }
            return coroutineSingletons;
        }
        obj2 = m14480m;
        i3 = i2;
        i4 = 0;
        r13 = xs2Var;
        atomicReference = this.f11789M.deviceCodePoll;
        if (!atomicReference.compareAndSet(job, r13)) {
        }
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository$verifyEmailOtp$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.AuthenticatorRepository", m19201f = "AuthenticatorRepository.kt", m19202l = {1372, 1389}, m19203m = "verifyEmailOtp", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository$verifyEmailOtp$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f11798A;

    /* renamed from: B */
    /* synthetic */ Object f11799B;

    /* renamed from: L */
    final /* synthetic */ AuthenticatorRepository f11800L;

    /* renamed from: M */
    int f11801M;

    /* renamed from: d */
    Object f11802d;

    /* renamed from: e */
    Object f11803e;

    /* renamed from: i */
    Object f11804i;

    /* renamed from: v */
    Object f11805v;

    /* renamed from: w */
    Object f11806w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository$verifyEmailOtp$1(AuthenticatorRepository authenticatorRepository, nv0<? super AuthenticatorRepository$verifyEmailOtp$1> nv0Var) {
        super(nv0Var);
        this.f11800L = authenticatorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11799B = obj;
        this.f11801M |= Integer.MIN_VALUE;
        return this.f11800L.m5141o1(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/AuthenticatorRepository.java =====
package com.wispr.auth;

import android.content.Context;
import android.os.SystemClock;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.squareup.moshi.JsonAdapter;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.auth.AbstractC1719c;
import com.wispr.auth.AbstractC1721e;
import com.wispr.auth.AbstractC1725i;
import com.wispr.auth.AbstractC1726j;
import com.wispr.auth.AbstractC1727k;
import com.wispr.auth.AbstractC1728l;
import com.wispr.auth.AbstractC1729m;
import com.wispr.auth.AbstractC1731o;
import com.wispr.auth.AbstractC1732p;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.auth.session.SessionCoordinator;
import com.wispr.auth.session.SupabaseProvider;
import com.wispr.auth.workos.DeviceCodeAuthClient;
import com.wispr.auth.workos.SessionEndReason;
import com.wispr.auth.workos.SignInFlagWait;
import com.wispr.auth.workos.TokenProvider;
import com.wispr.auth.workos.WorkOsPrimaryArm;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import com.wispr.flow.openapi.apis.AuthenticationApi;
import com.wispr.flow.openapi.apis.EmailAuthenticationApi;
import com.wispr.flow.openapi.apis.UserManagementApi;
import com.wispr.flow.openapi.infrastructure.ApiClient;
import com.wispr.flow.openapi.infrastructure.Serializer;
import com.wispr.flow.openapi.models.EmailVerificationStatusResponse;
import com.wispr.flow.openapi.models.RequestResetPasswordRequest;
import com.wispr.flow.openapi.models.ResendVerificationEmailRequest;
import com.wispr.flow.openapi.models.SigninWithEmailRequest;
import com.wispr.flow.openapi.models.SigninWithEmailResponse;
import com.wispr.flow.openapi.models.SignupWithEmailRequest;
import com.wispr.flow.openapi.models.UserProfileResponse;
import com.wispr.flow.openapi.models.UserStatusResponse;
import com.wispr.flow.openapi.models.VerifyEmailOtpRequest;
import com.wispr.flowapp.navigation.AppNavViewModel;
import com.wispr.flowapp.sentry.JourneyOutcome;
import com.wispr.flowapp.sentry.LivenessSessionRecord;
import com.wispr.network.EnterpriseIpBlockInterceptor;
import com.wispr.shared.SharedBuildConfig;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.supabase.EncryptedSupabaseSessionManager;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.AbstractC3249a;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.AbstractC2387g;
import p000.C2213cu;
import p000.C2255du;
import p000.C2382fv;
import p000.C2419gv;
import p000.C2456hv;
import p000.C3210ju;
import p000.C3410lu;
import p000.C3958zu;
import p000.InterfaceC3173iu;
import p000.InterfaceC3808vu;
import p000.a05;
import p000.bv6;
import p000.bw6;
import p000.cw6;
import p000.db0;
import p000.dw6;
import p000.ew6;
import p000.f35;
import p000.fo1;
import p000.fw6;
import p000.fy6;
import p000.gj0;
import p000.h45;
import p000.i45;
import p000.jk5;
import p000.jz2;
import p000.mq2;
import p000.n53;
import p000.n55;
import p000.nb1;
import p000.nv0;
import p000.nw1;
import p000.o55;
import p000.ob1;
import p000.oq2;
import p000.pb1;
import p000.qv3;
import p000.r96;
import p000.ra0;
import p000.rz3;
import p000.s55;
import p000.sx2;
import p000.te1;
import p000.ts2;
import p000.u01;
import p000.vi4;
import p000.w65;
import p000.wi4;
import p000.x63;
import p000.xk6;
import p000.xp5;
import p000.xs5;
import p000.y54;
import p000.y63;

@Metadata(m14735d1 = {"\u0000\u009a\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 A2\u00020\u0001:\bß\u0001á\u0001Ý\u0001ã\u0001B\u009b\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\n\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b \u0010!B{\b\u0017\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\n\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b \u0010\"J\u000f\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b$\u0010%J\u0015\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010&¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020(2\u0006\u0010-\u001a\u00020&¢\u0006\u0004\b.\u0010*J\u000f\u0010/\u001a\u0004\u0018\u00010&¢\u0006\u0004\b/\u0010,J\u0015\u00103\u001a\u0002022\u0006\u00101\u001a\u000200¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u0002022\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020(2\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b;\u0010<J\u0015\u0010?\u001a\u0002022\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u000202H\u0000¢\u0006\u0004\bA\u0010BJ\u0010\u0010D\u001a\u00020CH\u0086@¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020CH\u0086@¢\u0006\u0004\bF\u0010EJ\u0010\u0010G\u001a\u00020CH\u0086@¢\u0006\u0004\bG\u0010EJ\u0018\u0010I\u001a\u00020C2\u0006\u0010H\u001a\u00020&H\u0086@¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020(¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020(¢\u0006\u0004\bM\u0010LJ\r\u0010N\u001a\u00020(¢\u0006\u0004\bN\u0010LJ\r\u0010O\u001a\u00020(¢\u0006\u0004\bO\u0010LJ\u0010\u0010P\u001a\u00020(H\u0086@¢\u0006\u0004\bP\u0010EJ \u0010S\u001a\u00020(2\u0006\u0010Q\u001a\u00020&2\u0006\u0010R\u001a\u00020&H\u0086@¢\u0006\u0004\bS\u0010TJ\u0010\u0010U\u001a\u00020(H\u0086@¢\u0006\u0004\bU\u0010EJ\u001a\u0010W\u001a\u00020(2\b\b\u0002\u0010V\u001a\u000202H\u0086@¢\u0006\u0004\bW\u0010XJ&\u0010[\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0Z2\b\b\u0002\u0010Y\u001a\u00020&H\u0086@¢\u0006\u0004\b[\u0010JJ/\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0Z2\b\u0010Q\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010Y\u001a\u00020&H\u0000¢\u0006\u0004\b\\\u0010]J$\u0010b\u001a\u00020a2\b\u0010^\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010`\u001a\u00020_H\u0080@¢\u0006\u0004\bb\u0010cJ\u0012\u0010d\u001a\u0004\u0018\u00010&H\u0080@¢\u0006\u0004\bd\u0010EJ\u0018\u0010f\u001a\u00020e2\u0006\u0010H\u001a\u00020&H\u0086@¢\u0006\u0004\bf\u0010JJ \u0010g\u001a\u00020C2\u0006\u0010H\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0086@¢\u0006\u0004\bg\u0010TJ \u0010k\u001a\u00020j2\u0006\u0010h\u001a\u00020&2\u0006\u0010i\u001a\u00020&H\u0086@¢\u0006\u0004\bk\u0010TJ(\u0010n\u001a\u00020m2\u0006\u0010H\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010l\u001a\u00020&H\u0086@¢\u0006\u0004\bn\u0010oJ\u0018\u0010r\u001a\u00020q2\u0006\u0010p\u001a\u00020&H\u0086@¢\u0006\u0004\br\u0010JJ\u0018\u0010t\u001a\u00020s2\u0006\u0010H\u001a\u00020&H\u0086@¢\u0006\u0004\bt\u0010JJ\u0018\u0010v\u001a\u00020u2\u0006\u0010H\u001a\u00020&H\u0086@¢\u0006\u0004\bv\u0010JJ \u0010x\u001a\u00020w2\u0006\u0010H\u001a\u00020&2\u0006\u0010i\u001a\u00020&H\u0086@¢\u0006\u0004\bx\u0010TJ\u0011\u0010z\u001a\u0004\u0018\u00010yH\u0000¢\u0006\u0004\bz\u0010{J\u000f\u0010|\u001a\u0004\u0018\u00010&¢\u0006\u0004\b|\u0010,J\u0012\u0010}\u001a\u0004\u0018\u00010&H\u0086@¢\u0006\u0004\b}\u0010EJ\r\u0010~\u001a\u000202¢\u0006\u0004\b~\u0010BJ\u0012\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J$\u0010\u0084\u0001\u001a\u0002022\u0007\u0010\u0082\u0001\u001a\u00020&2\u0007\u0010\u0083\u0001\u001a\u00020&H\u0086@¢\u0006\u0005\b\u0084\u0001\u0010TJ\u0011\u0010\u0085\u0001\u001a\u00020#H\u0002¢\u0006\u0005\b\u0085\u0001\u0010%J#\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u0001*\u00030\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J3\u0010\u008f\u0001\u001a\u00020C2\f\u0010\u008c\u0001\u001a\u0007\u0012\u0002\b\u00030\u008b\u00012\u0006\u0010:\u001a\u0002092\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0082@¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J(\u0010\u0091\u0001\u001a\u00020C2\f\u0010\u008c\u0001\u001a\u0007\u0012\u0002\b\u00030\u008b\u00012\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001Jc\u0010\u009b\u0001\u001a\u00020C2\u0006\u0010:\u001a\u0002092\b\u0010\u0094\u0001\u001a\u00030\u0093\u00012\u0007\u0010\u0095\u0001\u001a\u00020&23\u0010\u009a\u0001\u001a.\b\u0001\u0012\u0005\u0012\u00030\u0097\u0001\u0012\u0012\u0012\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020(0\u008b\u00010\u0098\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0096\u0001¢\u0006\u0003\b\u0099\u0001H\u0082@¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J3\u0010¢\u0001\u001a\u00030¡\u00012\u0007\u0010\u009d\u0001\u001a\u00020&2\u0006\u0010:\u001a\u0002092\r\u0010 \u0001\u001a\b0\u009e\u0001j\u0003`\u009f\u0001H\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J;\u0010¦\u0001\u001a\u00020C2\u0006\u0010:\u001a\u0002092\u0007\u0010¤\u0001\u001a\u00020&2\b\u0010\u0094\u0001\u001a\u00030\u0093\u00012\u000b\b\u0002\u0010¥\u0001\u001a\u0004\u0018\u00010&H\u0082@¢\u0006\u0006\b¦\u0001\u0010§\u0001J%\u0010¨\u0001\u001a\u00020(2\u0006\u0010:\u001a\u0002092\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0082@¢\u0006\u0006\b¨\u0001\u0010©\u0001J/\u0010ª\u0001\u001a\u0002022\u0006\u0010:\u001a\u0002092\b\u0010\u0094\u0001\u001a\u00030\u0093\u00012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0082@¢\u0006\u0006\bª\u0001\u0010«\u0001J&\u0010®\u0001\u001a\u0002022\b\u0010\u00ad\u0001\u001a\u00030¬\u00012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0002¢\u0006\u0006\b®\u0001\u0010¯\u0001J'\u0010²\u0001\u001a\u0002022\b\u0010±\u0001\u001a\u00030°\u00012\b\u0010\u0094\u0001\u001a\u00030\u0093\u0001H\u0082@¢\u0006\u0006\b²\u0001\u0010³\u0001J\u001d\u0010´\u0001\u001a\u0002022\b\u0010±\u0001\u001a\u00030°\u0001H\u0082@¢\u0006\u0006\b´\u0001\u0010µ\u0001J9\u0010¸\u0001\u001a\u00020(2\u0007\u0010¶\u0001\u001a\u00020&2\b\u0010:\u001a\u0004\u0018\u0001092\t\u0010>\u001a\u0005\u0018\u00010·\u00012\u0007\u0010\u009d\u0001\u001a\u00020&H\u0002¢\u0006\u0006\b¸\u0001\u0010¹\u0001J.\u0010»\u0001\u001a\u00020(2\u0007\u0010º\u0001\u001a\u00020&2\u0007\u0010¶\u0001\u001a\u00020&2\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0006\b»\u0001\u0010¼\u0001J0\u0010½\u0001\u001a\u00020(2\u0007\u0010\u009d\u0001\u001a\u00020&2\b\u0010:\u001a\u0004\u0018\u0001092\t\u0010>\u001a\u0005\u0018\u00010·\u0001H\u0002¢\u0006\u0006\b½\u0001\u0010¾\u0001J-\u0010¿\u0001\u001a\u0002022\u0006\u0010Q\u001a\u00020&2\u0006\u0010R\u001a\u00020&2\b\u0010\u0094\u0001\u001a\u00030\u0093\u0001H\u0082@¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u001c\u0010Ã\u0001\u001a\u00030Â\u00012\u0007\u0010Á\u0001\u001a\u00020&H\u0082@¢\u0006\u0005\bÃ\u0001\u0010JJ=\u0010Ç\u0001\u001a\u00020(2\b\u0010\u0094\u0001\u001a\u00030Â\u00012\u0007\u0010Ä\u0001\u001a\u00020&2\t\b\u0002\u0010Å\u0001\u001a\u0002022\u000b\b\u0002\u00101\u001a\u0005\u0018\u00010Æ\u0001H\u0002¢\u0006\u0006\bÇ\u0001\u0010È\u0001J5\u0010Ê\u0001\u001a\u00028\u0000\"\b\b\u0000\u0010K*\u00020C*\u00030Â\u00012\u0007\u0010É\u0001\u001a\u00028\u00002\t\b\u0002\u0010Å\u0001\u001a\u000202H\u0002¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J'\u0010Î\u0001\u001a\u0005\u0018\u00010Í\u0001*\u0007\u0012\u0002\b\u00030\u008b\u00012\u0007\u0010Ì\u0001\u001a\u00020&H\u0002¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J#\u0010Ð\u0001\u001a\u00020(2\u0007\u0010¶\u0001\u001a\u00020&2\u0006\u0010-\u001a\u00020&H\u0002¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J2\u0010Õ\u0001\u001a\u00020&2\b\u0010Ò\u0001\u001a\u00030\u008d\u00012\t\u0010Ó\u0001\u001a\u0004\u0018\u00010&2\t\u0010Ô\u0001\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J'\u0010Ø\u0001\u001a\u00020(2\u0007\u0010É\u0001\u001a\u00020w2\n\u0010×\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0002¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J+\u0010Û\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010\u008b\u00012\u0006\u0010H\u001a\u00020&2\u0007\u0010Ú\u0001\u001a\u000202H\u0082@¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0001\u0010ä\u0001R\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010ä\u0001R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ä\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R\u0018\u0010õ\u0001\u001a\u00030ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R\u0018\u0010ù\u0001\u001a\u00030ö\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u0018\u0010ü\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R!\u0010\u0086\u0002\u001a\u00030\u0081\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0082\u0002\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002R!\u0010\u008a\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¬\u00010\u0087\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0089\u0002R\u0018\u0010\u008e\u0002\u001a\u00030\u008b\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R \u0010\u0094\u0002\u001a\u00030\u008f\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0090\u0002\u0010\u0091\u0002\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002R\u0018\u0010\u0096\u0002\u001a\u00030ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0002\u0010ô\u0001R\u0018\u0010\u009a\u0002\u001a\u00030\u0097\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u0018\u0010\u009c\u0002\u001a\u00030\u008f\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u0091\u0002R\u0018\u0010\u009e\u0002\u001a\u00030ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0002\u0010ô\u0001R\u0018\u0010 \u0002\u001a\u00030ö\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0002\u0010ø\u0001R\u0018\u0010¤\u0002\u001a\u00030¡\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0002\u0010£\u0002R\u0018\u0010¨\u0002\u001a\u00030¥\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0002\u0010§\u0002R\u0018\u0010ª\u0002\u001a\u00030ö\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0002\u0010ø\u0001R\u001a\u0010¬\u0002\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bd\u0010«\u0002R!\u0010®\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u00ad\u00020\u0087\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010\u0089\u0002R!\u0010°\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¯\u00020\u0087\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010\u0089\u0002R\u0018\u0010³\u0002\u001a\u00030±\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010²\u0002R\u0017\u0010µ\u0002\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010´\u0002R\u0018\u0010¸\u0002\u001a\u00030¶\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010·\u0002R$\u0010¿\u0002\u001a\n\u0012\u0005\u0012\u00030º\u00020¹\u00028\u0006¢\u0006\u0010\n\u0006\b»\u0002\u0010¼\u0002\u001a\u0006\b½\u0002\u0010¾\u0002R$\u0010Á\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010&0¹\u00028\u0006¢\u0006\u000f\n\u0005\bG\u0010¼\u0002\u001a\u0006\bÀ\u0002\u0010¾\u0002R$\u0010Ã\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u007f0¹\u00028\u0006¢\u0006\u000f\n\u0005\bD\u0010¼\u0002\u001a\u0006\bÂ\u0002\u0010¾\u0002R\"\u0010È\u0002\u001a\t\u0012\u0004\u0012\u00020(0Ä\u00028\u0006¢\u0006\u000f\n\u0005\bF\u0010Å\u0002\u001a\u0006\bÆ\u0002\u0010Ç\u0002R\u001d\u0010Ë\u0002\u001a\t\u0012\u0004\u0012\u00020(0É\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bI\u0010Ê\u0002R\"\u0010Í\u0002\u001a\t\u0012\u0004\u0012\u00020(0Ä\u00028\u0006¢\u0006\u000f\n\u0005\b$\u0010Å\u0002\u001a\u0006\bÌ\u0002\u0010Ç\u0002R\u001e\u0010Ï\u0002\u001a\n\u0012\u0005\u0012\u00030Î\u00020É\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010Ê\u0002R$\u0010Ñ\u0002\u001a\n\u0012\u0005\u0012\u00030Î\u00020Ä\u00028\u0006¢\u0006\u0010\n\u0006\bÃ\u0001\u0010Å\u0002\u001a\u0006\bÐ\u0002\u0010Ç\u0002R \u0010Ô\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001000Ò\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010Ó\u0002R$\u0010Ö\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001000¹\u00028\u0006¢\u0006\u000f\n\u0005\bK\u0010¼\u0002\u001a\u0006\bÕ\u0002\u0010¾\u0002R \u0010×\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001050Ò\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010Ó\u0002R%\u0010Ù\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001050¹\u00028\u0006¢\u0006\u0010\n\u0006\bÐ\u0001\u0010¼\u0002\u001a\u0006\bØ\u0002\u0010¾\u0002R\u001f\u0010Ú\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001090É\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\br\u0010Ê\u0002R$\u0010Ü\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001090Ä\u00028\u0006¢\u0006\u000f\n\u0005\bf\u0010Å\u0002\u001a\u0006\bÛ\u0002\u0010Ç\u0002R\u001b\u0010Þ\u0002\u001a\u0005\u0018\u00010·\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b7\u0010Ý\u0002R\u0017\u0010á\u0002\u001a\u00030ß\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010à\u0002R\u0014\u0010ä\u0002\u001a\u00020\u001e8F¢\u0006\b\u001a\u0006\bâ\u0002\u0010ã\u0002¨\u0006å\u0002"}, m14736d2 = {"Lcom/wispr/auth/AuthenticatorRepository;", "", "Landroid/content/Context;", "context", "Lcom/wispr/auth/session/SupabaseProvider;", "supabaseProvider", "Lts2;", "ipBlockStateRepository", "Lcom/wispr/network/EnterpriseIpBlockInterceptor;", "enterpriseIpBlockInterceptor", "Lx63;", "Lcom/wispr/auth/workos/WorkOsSessionDelegate;", "workOsSessionDelegate", "Ln53;", "workOsPrimaryArm", "Lcom/wispr/auth/workos/WorkOsTokenRotator;", "workOsTokenRotator", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lcom/wispr/transcription/DictationStateManager;", "dictationStateManager", "Lrz3;", "nativeSignInGate", "Lju;", "authKitSignInGate", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineDispatcher;", "io", "Lkotlin/Function0;", "", "wallClock", "<init>", "(Landroid/content/Context;Lcom/wispr/auth/session/SupabaseProvider;Lts2;Lcom/wispr/network/EnterpriseIpBlockInterceptor;Lx63;Ln53;Lx63;Lx63;Lx63;Lrz3;Lju;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/jvm/functions/Function0;)V", "(Landroid/content/Context;Lcom/wispr/auth/session/SupabaseProvider;Lts2;Lcom/wispr/network/EnterpriseIpBlockInterceptor;Lx63;Ln53;Lx63;Lx63;Lx63;Lrz3;Lju;)V", "Ly54;", "N", "()Ly54;", "", C3958zu.f44749f, "", "Z0", "(Ljava/lang/String;)V", "c0", "()Ljava/lang/String;", "token", "X0", "H0", "Lu01;", JourneyOutcome.FAILURE, "", "X", "(Lu01;)Z", "Ldu;", "landing", "W", "(Ldu;)Z", "Lcom/wispr/auth/c;", "provider", "E0", "(Lcom/wispr/auth/c;)V", "Lcu;", CustomerIOPushNotificationHandler.DEEP_LINK_KEY, "F0", "(Lcu;)Z", "Y", "()Z", "Lcom/wispr/auth/e;", "K", "(Lnv0;)Ljava/lang/Object;", "L", "J", CustomerIoInteractor.TRAIT_EMAIL, "M", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "R", "()V", "G0", "C0", "D0", "O", "accessToken", "refreshToken", "y0", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "I0", "clearIpBlock", "d1", "(ZLnv0;)Ljava/lang/Object;", "modelId", "", "l0", "v0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "staleAccessToken", "Lcom/wispr/auth/workos/SessionEndReason;", "endReason", "Lcom/wispr/auth/n;", "Q0", "(Ljava/lang/String;Lcom/wispr/auth/workos/SessionEndReason;Lnv0;)Ljava/lang/Object;", "C", "Lcom/wispr/auth/o;", "V", "c1", "code", "pendingAuthenticationToken", "Lcom/wispr/auth/p;", "o1", "fullName", "Lcom/wispr/auth/m;", "g1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "userId", "Lcom/wispr/auth/i;", "U", "Lcom/wispr/auth/l;", "T0", "Lcom/wispr/auth/k;", "W0", "Lcom/wispr/auth/j;", "U0", "Lxk6;", "u0", "()Lxk6;", "q0", "r0", "B0", "Lcom/wispr/auth/UserMetadata;", "s0", "()Lcom/wispr/auth/UserMetadata;", "firstName", "lastName", "n1", "Z", "Llu;", "nowWallMs", "Lcom/wispr/auth/AuthenticatorRepository$c;", "m1", "(Llu;J)Lcom/wispr/auth/AuthenticatorRepository$c;", "Ln55;", "response", "", "cancelEpoch", "x0", "(Ln55;Lcom/wispr/auth/c;ILnv0;)Ljava/lang/Object;", "P0", "(Ln55;Lcom/wispr/auth/c;)Lcom/wispr/auth/e;", "Ldw6;", "attempt", "failedMessage", "Lkotlin/Function2;", "Liu;", "Lnv0;", "Lrq1;", "request", "h1", "(Lcom/wispr/auth/c;Ldw6;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lnv0;)Ljava/lang/Object;", "message", "Ljava/lang/Exception;", "Lkotlin/Exception;", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "Lcom/wispr/auth/e$c;", "k1", "(Ljava/lang/String;Lcom/wispr/auth/c;Ljava/lang/Exception;)Lcom/wispr/auth/e$c;", "providerHint", "loginHint", "i1", "(Lcom/wispr/auth/c;Ljava/lang/String;Ldw6;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "H", "(Lcom/wispr/auth/c;ILnv0;)Ljava/lang/Object;", "G", "(Lcom/wispr/auth/c;Ldw6;ILnv0;)Ljava/lang/Object;", "Lkotlinx/coroutines/Job;", "job", "A0", "(Lkotlinx/coroutines/Job;I)Z", "Lpb1;", "tokens", "E", "(Lpb1;Ldw6;Lnv0;)Ljava/lang/Object;", "z0", "(Lpb1;Lnv0;)Ljava/lang/Object;", "reason", "Lcom/wispr/auth/AuthenticatorRepository$a;", "S0", "(Ljava/lang/String;Lcom/wispr/auth/c;Lcom/wispr/auth/AuthenticatorRepository$a;Ljava/lang/String;)V", "stage", "Q", "(Ljava/lang/String;Ljava/lang/String;Lcom/wispr/auth/c;)V", "K0", "(Ljava/lang/String;Lcom/wispr/auth/c;Lcom/wispr/auth/AuthenticatorRepository$a;)V", "D", "(Ljava/lang/String;Ljava/lang/String;Ldw6;Lnv0;)Ljava/lang/Object;", "surface", "Lcom/wispr/auth/AuthenticatorRepository$d;", "P", AuthSignalTelemetry.C1705a.OUTCOME, "advertised", "Lcom/wispr/auth/d;", "L0", "(Lcom/wispr/auth/AuthenticatorRepository$d;Ljava/lang/String;ZLcom/wispr/auth/d;)V", "result", "N0", "(Lcom/wispr/auth/AuthenticatorRepository$d;Lcom/wispr/auth/e;Z)Lcom/wispr/auth/e;", "call", "Lcom/wispr/auth/ApiErrorResponse;", "F", "(Ln55;Ljava/lang/String;)Lcom/wispr/auth/ApiErrorResponse;", "T", "(Ljava/lang/String;Ljava/lang/String;)V", "httpCode", "errorDetail", "detailCode", "p0", "(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "sendIndex", "S", "(Lcom/wispr/auth/j;Ljava/lang/Integer;)V", "workosCapable", "J0", "(Ljava/lang/String;ZLnv0;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "b", "Lts2;", "c", "Lcom/wispr/network/EnterpriseIpBlockInterceptor;", "d", "Lx63;", "e", "Ln53;", "f", "g", "h", "i", "Lrz3;", "j", "Lju;", "k", "Lkotlinx/coroutines/CoroutineDispatcher;", "l", "Lkotlin/jvm/functions/Function0;", "Ljk5;", "m", "Ljk5;", "apiClient", "Lcom/wispr/flow/openapi/apis/AuthenticationApi;", "n", "Lcom/wispr/flow/openapi/apis/AuthenticationApi;", "authService", "o", "Liu;", "authKitService", "Lxs5;", "p", "Lxs5;", "ssoSignInService", "Lcom/wispr/auth/workos/DeviceCodeAuthClient;", "q", "Ly63;", "i0", "()Lcom/wispr/auth/workos/DeviceCodeAuthClient;", "deviceCodeAuthClient", "Ljava/util/concurrent/atomic/AtomicReference;", "r", "Ljava/util/concurrent/atomic/AtomicReference;", "deviceCodePoll", "Ljava/util/concurrent/atomic/AtomicInteger;", "s", "Ljava/util/concurrent/atomic/AtomicInteger;", "deviceCodeCancelEpoch", "Loq2;", "t", "Loq2;", "f0", "()Loq2;", "authInterceptor", "u", "authenticatedApiClient", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "v", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "userManagementService", "w", "supabaseBearerInterceptor", "x", "workOsMigrationClient", "y", "workOsAuthService", "Lcom/wispr/flow/openapi/infrastructure/ApiClient;", "z", "Lcom/wispr/flow/openapi/infrastructure/ApiClient;", "emailApiClient", "Lcom/wispr/flow/openapi/apis/EmailAuthenticationApi;", "A", "Lcom/wispr/flow/openapi/apis/EmailAuthenticationApi;", "emailAuthService", "B", "emailWorkOsAuthService", "Ljava/lang/String;", "_pendingVerificationPassword", "Lwi4;", "pendingOtp", "Lvi4;", "pendingLinkVerification", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/wispr/auth/session/SessionCoordinator;", "Lcom/wispr/auth/session/SessionCoordinator;", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "Lkotlinx/coroutines/flow/StateFlow;", "Lvu;", "I", "Lkotlinx/coroutines/flow/StateFlow;", "g0", "()Lkotlinx/coroutines/flow/StateFlow;", "authStatusStateFlow", "b0", "accessTokenStateFlow", "t0", "userMetadataStateFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "o0", "()Lkotlinx/coroutines/flow/SharedFlow;", "sessionExpiredEvent", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_explicitSignOutEvent", "k0", "explicitSignOutEvent", "Lnb1;", "_deviceCodeFailedEvent", "j0", "deviceCodeFailedEvent", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_deepLinkFailure", "h0", "deepLinkFailure", "_authErrorLink", "e0", "authErrorLink", "_authDeepLinkEvent", "d0", "authDeepLinkEvent", "Lcom/wispr/auth/AuthenticatorRepository$a;", "lastAuthDeepLink", "Lcom/wispr/auth/workos/SignInFlagWait;", "Lcom/wispr/auth/workos/SignInFlagWait;", "signInFlagWait", "n0", "()J", "lastAuthDeepLinkElapsedMs", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AuthenticatorRepository {

    /* renamed from: Z */
    private static final int f11512Z = 400;

    /* renamed from: a0 */
    private static final int f11513a0 = 429;

    /* renamed from: b0 */
    private static final String f11514b0 = "Sign-in was interrupted. Please try again.";

    /* renamed from: c0 */
    private static final String f11515c0 = "Failed to sign in. Please try again.";

    /* renamed from: d0 */
    private static final String f11516d0 = "Sign-in took too long. Please try again.";

    /* renamed from: e0 */
    private static final String f11517e0 = "SSO isn't available for this email. Try another sign-in method, or contact your administrator if your company uses SSO.";

    /* renamed from: f0 */
    private static final String f11518f0 = "issuer_unknown";

    /* renamed from: g0 */
    private static final String f11519g0 = "no_pending_attempt";

    /* renamed from: h0 */
    private static final String f11520h0 = "pending_attempt_expired";

    /* renamed from: i0 */
    private static final String f11521i0 = "no_native_sign_in";

    /* renamed from: j0 */
    private static final String f11522j0 = "We couldn't finish setting up your account. Please try again.";

    /* renamed from: k0 */
    private static final String f11523k0 = "android";

    /* renamed from: l0 */
    private static final long f11524l0 = 30;

    /* renamed from: A, reason: from kotlin metadata */
    private final EmailAuthenticationApi emailAuthService;

    /* renamed from: B, reason: from kotlin metadata */
    private final AuthenticationApi emailWorkOsAuthService;

    /* renamed from: C, reason: from kotlin metadata */
    private volatile String _pendingVerificationPassword;

    /* renamed from: D, reason: from kotlin metadata */
    private final AtomicReference<wi4> pendingOtp;

    /* renamed from: E, reason: from kotlin metadata */
    private final AtomicReference<vi4> pendingLinkVerification;

    /* renamed from: F, reason: from kotlin metadata */
    private final CoroutineExceptionHandler coroutineExceptionHandler;

    /* renamed from: G, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* renamed from: H, reason: from kotlin metadata */
    private final SessionCoordinator session;

    /* renamed from: I, reason: from kotlin metadata */
    private final StateFlow<InterfaceC3808vu> authStatusStateFlow;

    /* renamed from: J, reason: from kotlin metadata */
    private final StateFlow<String> accessTokenStateFlow;

    /* renamed from: K, reason: from kotlin metadata */
    private final StateFlow<UserMetadata> userMetadataStateFlow;

    /* renamed from: L, reason: from kotlin metadata */
    private final SharedFlow<Unit> sessionExpiredEvent;

    /* renamed from: M, reason: from kotlin metadata */
    private final MutableSharedFlow<Unit> _explicitSignOutEvent;

    /* renamed from: N, reason: from kotlin metadata */
    private final SharedFlow<Unit> explicitSignOutEvent;

    /* renamed from: O, reason: from kotlin metadata */
    private final MutableSharedFlow<nb1> _deviceCodeFailedEvent;

    /* renamed from: P, reason: from kotlin metadata */
    private final SharedFlow<nb1> deviceCodeFailedEvent;

    /* renamed from: Q, reason: from kotlin metadata */
    private final MutableStateFlow<u01> _deepLinkFailure;

    /* renamed from: R, reason: from kotlin metadata */
    private final StateFlow<u01> deepLinkFailure;

    /* renamed from: S, reason: from kotlin metadata */
    private final MutableStateFlow<C2255du> _authErrorLink;

    /* renamed from: T, reason: from kotlin metadata */
    private final StateFlow<C2255du> authErrorLink;

    /* renamed from: U, reason: from kotlin metadata */
    private final MutableSharedFlow<AbstractC1719c> _authDeepLinkEvent;

    /* renamed from: V, reason: from kotlin metadata */
    private final SharedFlow<AbstractC1719c> authDeepLinkEvent;

    /* renamed from: W, reason: from kotlin metadata */
    private volatile C1708a lastAuthDeepLink;

    /* renamed from: X, reason: from kotlin metadata */
    private final SignInFlagWait signInFlagWait;

    /* renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    private final ts2 ipBlockStateRepository;

    /* renamed from: c, reason: from kotlin metadata */
    private final EnterpriseIpBlockInterceptor enterpriseIpBlockInterceptor;

    /* renamed from: d, reason: from kotlin metadata */
    private final x63 workOsSessionDelegate;

    /* renamed from: e, reason: from kotlin metadata */
    private final n53 workOsPrimaryArm;

    /* renamed from: f, reason: from kotlin metadata */
    private final x63 workOsTokenRotator;

    /* renamed from: g, reason: from kotlin metadata */
    private final x63 analyticsInteractor;

    /* renamed from: h, reason: from kotlin metadata */
    private final x63 dictationStateManager;

    /* renamed from: i, reason: from kotlin metadata */
    private final rz3 nativeSignInGate;

    /* renamed from: j, reason: from kotlin metadata */
    private final C3210ju authKitSignInGate;

    /* renamed from: k, reason: from kotlin metadata */
    private final CoroutineDispatcher io;

    /* renamed from: l, reason: from kotlin metadata */
    private final Function0<Long> wallClock;

    /* renamed from: m, reason: from kotlin metadata */
    private final jk5 apiClient;

    /* renamed from: n, reason: from kotlin metadata */
    private final AuthenticationApi authService;

    /* renamed from: o, reason: from kotlin metadata */
    private final InterfaceC3173iu authKitService;

    /* renamed from: p, reason: from kotlin metadata */
    private final xs5 ssoSignInService;

    /* renamed from: q, reason: from kotlin metadata */
    private final y63 deviceCodeAuthClient;

    /* renamed from: r, reason: from kotlin metadata */
    private final AtomicReference<Job> deviceCodePoll;

    /* renamed from: s, reason: from kotlin metadata */
    private final AtomicInteger deviceCodeCancelEpoch;

    /* renamed from: t, reason: from kotlin metadata */
    private final oq2 authInterceptor;

    /* renamed from: u, reason: from kotlin metadata */
    private final jk5 authenticatedApiClient;

    /* renamed from: v, reason: from kotlin metadata */
    private final UserManagementApi userManagementService;

    /* renamed from: w, reason: from kotlin metadata */
    private final oq2 supabaseBearerInterceptor;

    /* renamed from: x, reason: from kotlin metadata */
    private final jk5 workOsMigrationClient;

    /* renamed from: y, reason: from kotlin metadata */
    private final AuthenticationApi workOsAuthService;

    /* renamed from: z, reason: from kotlin metadata */
    private final ApiClient emailApiClient;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.auth.AuthenticatorRepository$1 */
    public static final /* synthetic */ class C17071 extends FunctionReferenceImpl implements Function0<Long> {

        /* renamed from: d */
        public static final C17071 f11575d = new C17071();

        public C17071() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/auth/AuthenticatorRepository$a;", "", "Lcom/wispr/auth/c;", "provider", "", "elapsedMs", "<init>", "(Lcom/wispr/auth/c;J)V", "a", "()Lcom/wispr/auth/c;", "b", "()J", "c", "(Lcom/wispr/auth/c;J)Lcom/wispr/auth/AuthenticatorRepository$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/wispr/auth/c;", "f", "J", "e", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.AuthenticatorRepository$a */
    public static final /* data */ class C1708a {

        /* renamed from: a, reason: from kotlin metadata */
        private final AbstractC1719c provider;

        /* renamed from: b, reason: from kotlin metadata */
        private final long elapsedMs;

        public C1708a(AbstractC1719c abstractC1719c, long j) {
            this.provider = abstractC1719c;
            this.elapsedMs = j;
        }

        /* renamed from: d */
        public static /* synthetic */ C1708a m5149d(C1708a c1708a, AbstractC1719c abstractC1719c, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                abstractC1719c = c1708a.provider;
            }
            if ((i & 2) != 0) {
                j = c1708a.elapsedMs;
            }
            return c1708a.m5152c(abstractC1719c, j);
        }

        /* renamed from: a, reason: from getter */
        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        /* renamed from: b, reason: from getter */
        public final long getElapsedMs() {
            return this.elapsedMs;
        }

        /* renamed from: c */
        public final C1708a m5152c(AbstractC1719c provider, long elapsedMs) {
            return new C1708a(provider, elapsedMs);
        }

        /* renamed from: e */
        public final long m5153e() {
            return this.elapsedMs;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C1708a)) {
                return false;
            }
            C1708a c1708a = (C1708a) other;
            return Intrinsics.m14858c(this.provider, c1708a.provider) && this.elapsedMs == c1708a.elapsedMs;
        }

        /* renamed from: f */
        public final AbstractC1719c m5154f() {
            return this.provider;
        }

        public int hashCode() {
            AbstractC1719c abstractC1719c = this.provider;
            return Long.hashCode(this.elapsedMs) + ((abstractC1719c == null ? 0 : abstractC1719c.hashCode()) * 31);
        }

        public String toString() {
            return "AuthDeepLinkLanding(provider=" + this.provider + ", elapsedMs=" + this.elapsedMs + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, m14736d2 = {"Lcom/wispr/auth/AuthenticatorRepository$c;", "", "Ldw6;", "attempt", "Lcom/wispr/auth/c;", "provider", "", LivenessSessionRecord.EMITTED_VIA_FRESH, "<init>", "(Ldw6;Lcom/wispr/auth/c;Z)V", "a", "()Ldw6;", "b", "()Lcom/wispr/auth/c;", "c", "()Z", "d", "(Ldw6;Lcom/wispr/auth/c;Z)Lcom/wispr/auth/AuthenticatorRepository$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ldw6;", "f", "Lcom/wispr/auth/c;", "h", "Z", "g", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.AuthenticatorRepository$c */
    public static final /* data */ class C1710c {

        /* renamed from: a, reason: from kotlin metadata */
        private final dw6 attempt;

        /* renamed from: b, reason: from kotlin metadata */
        private final AbstractC1719c provider;

        /* renamed from: c, reason: from kotlin metadata */
        private final boolean fresh;

        public C1710c(dw6 dw6Var, AbstractC1719c abstractC1719c, boolean z) {
            dw6Var.getClass();
            abstractC1719c.getClass();
            this.attempt = dw6Var;
            this.provider = abstractC1719c;
            this.fresh = z;
        }

        /* renamed from: e */
        public static /* synthetic */ C1710c m5164e(C1710c c1710c, dw6 dw6Var, AbstractC1719c abstractC1719c, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                dw6Var = c1710c.attempt;
            }
            if ((i & 2) != 0) {
                abstractC1719c = c1710c.provider;
            }
            if ((i & 4) != 0) {
                z = c1710c.fresh;
            }
            return c1710c.m5168d(dw6Var, abstractC1719c, z);
        }

        /* renamed from: a, reason: from getter */
        public final dw6 getAttempt() {
            return this.attempt;
        }

        /* renamed from: b, reason: from getter */
        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getFresh() {
            return this.fresh;
        }

        /* renamed from: d */
        public final C1710c m5168d(dw6 attempt, AbstractC1719c provider, boolean fresh) {
            attempt.getClass();
            provider.getClass();
            return new C1710c(attempt, provider, fresh);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C1710c)) {
                return false;
            }
            C1710c c1710c = (C1710c) other;
            return Intrinsics.m14858c(this.attempt, c1710c.attempt) && Intrinsics.m14858c(this.provider, c1710c.provider) && this.fresh == c1710c.fresh;
        }

        /* renamed from: f */
        public final dw6 m5169f() {
            return this.attempt;
        }

        /* renamed from: g */
        public final boolean m5170g() {
            return this.fresh;
        }

        /* renamed from: h */
        public final AbstractC1719c m5171h() {
            return this.provider;
        }

        public int hashCode() {
            return Boolean.hashCode(this.fresh) + ((this.provider.hashCode() + (this.attempt.hashCode() * 31)) * 31);
        }

        public String toString() {
            dw6 dw6Var = this.attempt;
            AbstractC1719c abstractC1719c = this.provider;
            boolean z = this.fresh;
            StringBuilder sb = new StringBuilder("PendingAuthKit(attempt=");
            sb.append(dw6Var);
            sb.append(", provider=");
            sb.append(abstractC1719c);
            sb.append(", fresh=");
            return AbstractC2387g.m11489k(sb, z, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\n\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\r¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/AuthenticatorRepository$d;", "", "", "surface", "Ldw6;", "workOs", "Lnw1;", "flagWait", "<init>", "(Ljava/lang/String;Ldw6;Lnw1;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", "Ldw6;", "d", "()Ldw6;", "Lnw1;", "()Lnw1;", DiagnosticsEntry.ID_KEY, "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.AuthenticatorRepository$d */
    public static final class C1711d {

        /* renamed from: a, reason: from kotlin metadata */
        private final String surface;

        /* renamed from: b, reason: from kotlin metadata */
        private final dw6 workOs;

        /* renamed from: c, reason: from kotlin metadata */
        private final nw1 flagWait;

        /* renamed from: d, reason: from kotlin metadata */
        private final String id;

        public C1711d(String str, dw6 dw6Var, nw1 nw1Var) {
            str.getClass();
            nw1Var.getClass();
            this.surface = str;
            this.workOs = dw6Var;
            this.flagWait = nw1Var;
            this.id = db0.m9156f();
        }

        /* renamed from: a, reason: from getter */
        public final nw1 getFlagWait() {
            return this.flagWait;
        }

        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: c, reason: from getter */
        public final String getSurface() {
            return this.surface;
        }

        /* renamed from: d, reason: from getter */
        public final dw6 getWorkOs() {
            return this.workOs;
        }
    }

    @Metadata(m14735d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14736d2 = {"com/wispr/auth/AuthenticatorRepository$e", "Lkotlin/coroutines/a;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.AuthenticatorRepository$e */
    public static final class C1712e extends AbstractC3249a implements CoroutineExceptionHandler {

        /* renamed from: d */
        final /* synthetic */ AuthenticatorRepository f11679d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1712e(CoroutineExceptionHandler.Key key, AuthenticatorRepository authenticatorRepository) {
            super(key);
            this.f11679d = authenticatorRepository;
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this.f11679d), "Uncaught exception in AuthenticatorRepository coroutine scope", exception);
        }
    }

    public AuthenticatorRepository(Context context, SupabaseProvider supabaseProvider, ts2 ts2Var, EnterpriseIpBlockInterceptor enterpriseIpBlockInterceptor, x63 x63Var, n53 n53Var, x63 x63Var2, x63 x63Var3, x63 x63Var4, rz3 rz3Var, C3210ju c3210ju, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Function0<Long> function0) {
        CoroutineScope coroutineScope2;
        context.getClass();
        supabaseProvider.getClass();
        ts2Var.getClass();
        enterpriseIpBlockInterceptor.getClass();
        x63Var.getClass();
        n53Var.getClass();
        x63Var2.getClass();
        x63Var3.getClass();
        x63Var4.getClass();
        rz3Var.getClass();
        c3210ju.getClass();
        coroutineDispatcher.getClass();
        function0.getClass();
        this.context = context;
        this.ipBlockStateRepository = ts2Var;
        this.enterpriseIpBlockInterceptor = enterpriseIpBlockInterceptor;
        this.workOsSessionDelegate = x63Var;
        this.workOsPrimaryArm = n53Var;
        this.workOsTokenRotator = x63Var2;
        this.analyticsInteractor = x63Var3;
        this.dictationStateManager = x63Var4;
        this.nativeSignInGate = rz3Var;
        this.authKitSignInGate = c3210ju;
        this.io = coroutineDispatcher;
        this.wallClock = function0;
        SharedBuildConfig sharedBuildConfig = SharedBuildConfig.INSTANCE;
        qv3 qv3Var = null;
        boolean z = false;
        jk5 jk5Var = new jk5(m5053Z(), qv3Var, z, sharedBuildConfig.getBaseUrl(), 6, null);
        this.apiClient = jk5Var;
        this.authService = (AuthenticationApi) jk5Var.m14250a(AuthenticationApi.class);
        this.authKitService = (InterfaceC3173iu) jk5Var.m14250a(InterfaceC3173iu.class);
        this.ssoSignInService = (xs5) jk5Var.m14250a(xs5.class);
        int i = 0;
        C2419gv c2419gv = new C2419gv(i);
        c2419gv.f19751e = this;
        VarHandle.storeStoreFence();
        this.deviceCodeAuthClient = C3243a.m14746b(c2419gv);
        this.deviceCodePoll = new AtomicReference<>(null);
        this.deviceCodeCancelEpoch = new AtomicInteger(0);
        C2456hv c2456hv = new C2456hv(i);
        c2456hv.f20938b = this;
        VarHandle.storeStoreFence();
        this.authInterceptor = c2456hv;
        String baseUrl = sharedBuildConfig.getBaseUrl();
        y54 m5053Z = m5053Z();
        m5053Z.getClass();
        m5053Z.f43046c.add(c2456hv);
        jk5 jk5Var2 = new jk5(m5053Z, null, false, baseUrl, 6, null);
        this.authenticatedApiClient = jk5Var2;
        UserManagementApi userManagementApi = (UserManagementApi) jk5Var2.m14250a(UserManagementApi.class);
        this.userManagementService = userManagementApi;
        C2456hv c2456hv2 = new C2456hv(1);
        c2456hv2.f20938b = this;
        VarHandle.storeStoreFence();
        this.supabaseBearerInterceptor = c2456hv2;
        String baseUrl2 = sharedBuildConfig.getBaseUrl();
        y54 m5053Z2 = m5053Z();
        m5053Z2.getClass();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        timeUnit.getClass();
        m5053Z2.f43069z = fy6.m11459b(f11524l0, timeUnit);
        m5053Z2.f43046c.add(c2456hv2);
        m5053Z2.m21169a(gj0.m11711b("android"));
        jk5 jk5Var3 = new jk5(m5053Z2, null, false, baseUrl2, 6, null);
        this.workOsMigrationClient = jk5Var3;
        AuthenticationApi authenticationApi = (AuthenticationApi) jk5Var3.m14250a(AuthenticationApi.class);
        this.workOsAuthService = authenticationApi;
        String baseUrl3 = sharedBuildConfig.getBaseUrl();
        y54 y54Var = new y54();
        y54Var.m21169a(bv6.f8203a.m2741c());
        y54Var.f43046c.add(enterpriseIpBlockInterceptor);
        fo1 m18530i = r96.f36213a.m18530i();
        m18530i.getClass();
        y54Var.f43048e = m18530i;
        ApiClient apiClient = new ApiClient(baseUrl3, y54Var, null, null, null, null, 60, null);
        this.emailApiClient = apiClient;
        this.emailAuthService = (EmailAuthenticationApi) apiClient.createService(EmailAuthenticationApi.class);
        this.emailWorkOsAuthService = (AuthenticationApi) apiClient.createService(AuthenticationApi.class);
        this.pendingOtp = new AtomicReference<>(null);
        this.pendingLinkVerification = new AtomicReference<>(null);
        C1712e c1712e = new C1712e(CoroutineExceptionHandler.Key.f28577d, this);
        this.coroutineExceptionHandler = c1712e;
        if (coroutineScope == null) {
            DefaultScheduler defaultScheduler = Dispatchers.f28594a;
            coroutineScope2 = CoroutineScopeKt.m15287a(MainDispatcherLoader.f29212a.plus(SupervisorKt.m15376b()).plus(c1712e));
        } else {
            coroutineScope2 = coroutineScope;
        }
        this.coroutineScope = coroutineScope2;
        SessionCoordinator sessionCoordinator = new SessionCoordinator(context, supabaseProvider, x63Var, n53Var, x63Var2, x63Var3, x63Var4, authenticationApi, userManagementApi, coroutineScope2, coroutineDispatcher);
        this.session = sessionCoordinator;
        this.authStatusStateFlow = sessionCoordinator.m5499W0();
        this.accessTokenStateFlow = sessionCoordinator.m5497U0();
        this.userMetadataStateFlow = sessionCoordinator.m5505b1();
        this.sessionExpiredEvent = sessionCoordinator.m5501X0();
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 1, null, 5);
        this._explicitSignOutEvent = m15509b;
        this.explicitSignOutEvent = FlowKt.m15458a(m15509b);
        SharedFlowImpl m15509b2 = SharedFlowKt.m15509b(0, 1, null, 5);
        this._deviceCodeFailedEvent = m15509b2;
        this.deviceCodeFailedEvent = FlowKt.m15458a(m15509b2);
        MutableStateFlow<u01> m15518a = StateFlowKt.m15518a(null);
        this._deepLinkFailure = m15518a;
        this.deepLinkFailure = FlowKt.m15459b(m15518a);
        MutableStateFlow<C2255du> m15518a2 = StateFlowKt.m15518a(null);
        this._authErrorLink = m15518a2;
        this.authErrorLink = FlowKt.m15459b(m15518a2);
        SharedFlowImpl m15509b3 = SharedFlowKt.m15509b(1, 1, null, 4);
        this._authDeepLinkEvent = m15509b3;
        this.authDeepLinkEvent = FlowKt.m15458a(m15509b3);
        C2419gv c2419gv2 = new C2419gv(1);
        c2419gv2.f19751e = this;
        VarHandle.storeStoreFence();
        C2419gv c2419gv3 = new C2419gv(2);
        c2419gv3.f19751e = this;
        VarHandle.storeStoreFence();
        this.signInFlagWait = new SignInFlagWait(c2419gv2, c2419gv3, AuthenticatorRepository$signInFlagWait$3.f11736d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A0 */
    public final boolean m5030A0(Job job, int cancelEpoch) {
        return job.isActive() && this.deviceCodeCancelEpoch.get() == cancelEpoch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0079  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5032D(String str, String str2, dw6 dw6Var, nv0<? super Boolean> nv0Var) {
        AuthenticatorRepository$adoptAuthKitTokens$1 authenticatorRepository$adoptAuthKitTokens$1;
        int i;
        String str3;
        dw6 dw6Var2;
        String str4;
        InterfaceC3173iu interfaceC3173iu;
        String str5;
        String str6;
        int i2;
        boolean z;
        UserProfileResponse userProfileResponse;
        String str7;
        Object m5516z1;
        String str8 = str;
        try {
            try {
                if (nv0Var instanceof AuthenticatorRepository$adoptAuthKitTokens$1) {
                    authenticatorRepository$adoptAuthKitTokens$1 = (AuthenticatorRepository$adoptAuthKitTokens$1) nv0Var;
                    int i3 = authenticatorRepository$adoptAuthKitTokens$1.f11582N;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        authenticatorRepository$adoptAuthKitTokens$1.f11582N = i3 - Integer.MIN_VALUE;
                        AuthenticatorRepository$adoptAuthKitTokens$1 authenticatorRepository$adoptAuthKitTokens$12 = authenticatorRepository$adoptAuthKitTokens$1;
                        Object obj = authenticatorRepository$adoptAuthKitTokens$12.f11580L;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = authenticatorRepository$adoptAuthKitTokens$12.f11582N;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            str3 = bw6.SURFACE_AUTHKIT;
                            try {
                                interfaceC3173iu = this.authKitService;
                                authenticatorRepository$adoptAuthKitTokens$12.f11583d = str8;
                                authenticatorRepository$adoptAuthKitTokens$12.f11584e = str2;
                                dw6Var2 = dw6Var;
                            } catch (Exception e) {
                                e = e;
                                dw6Var2 = dw6Var;
                            }
                            try {
                                authenticatorRepository$adoptAuthKitTokens$12.f11585i = dw6Var2;
                                authenticatorRepository$adoptAuthKitTokens$12.f11586v = bw6.SURFACE_AUTHKIT;
                                authenticatorRepository$adoptAuthKitTokens$12.f11582N = 1;
                                obj = interfaceC3173iu.m13982d(str8, "android", authenticatorRepository$adoptAuthKitTokens$12);
                                if (obj != coroutineSingletons) {
                                    str4 = bw6.ADOPT_VERIFY_UNAVAILABLE;
                                    str5 = str2;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                str4 = bw6.ADOPT_VERIFY_UNAVAILABLE;
                                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth /authkit token verify failed type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                                this.session.m5492B0(str4, str3, dw6Var2);
                                return Boolean.FALSE;
                            }
                        }
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            AbstractC3244b.m14748b(obj);
                            return obj;
                        }
                        str3 = (String) authenticatorRepository$adoptAuthKitTokens$12.f11586v;
                        dw6 dw6Var3 = (dw6) authenticatorRepository$adoptAuthKitTokens$12.f11585i;
                        String str9 = (String) authenticatorRepository$adoptAuthKitTokens$12.f11584e;
                        String str10 = (String) authenticatorRepository$adoptAuthKitTokens$12.f11583d;
                        try {
                            AbstractC3244b.m14748b(obj);
                            str5 = str9;
                            str8 = str10;
                            str4 = bw6.ADOPT_VERIFY_UNAVAILABLE;
                            dw6Var2 = dw6Var3;
                        } catch (Exception e3) {
                            e = e3;
                            str4 = bw6.ADOPT_VERIFY_UNAVAILABLE;
                            dw6Var2 = dw6Var3;
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth /authkit token verify failed type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                            this.session.m5492B0(str4, str3, dw6Var2);
                            return Boolean.FALSE;
                        }
                        str6 = str3;
                        n55 n55Var = (n55) obj;
                        Object obj2 = n55Var.f31930b;
                        o55 o55Var = n55Var.f31929a;
                        i2 = o55Var.f33015v;
                        z = o55Var.f33011U;
                        userProfileResponse = (UserProfileResponse) obj2;
                        if (userProfileResponse != null || (str7 = userProfileResponse.getUserId()) == null || !z || !jz2.m14473f(str8, str7)) {
                            str7 = null;
                        }
                        if (userProfileResponse != null || str7 == null) {
                            String str11 = (i2 != 401 || i2 == 403) ? bw6.ADOPT_VERIFY_REJECTED : (!z || userProfileResponse == null) ? str4 : "external_id_mismatch";
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth /authkit token verify refused status=" + i2 + " reason=" + str11, (Throwable) null, 4, (Object) null);
                            this.session.m5492B0(str11, str6, dw6Var2);
                            return Boolean.FALSE;
                        }
                        SessionCoordinator sessionCoordinator = this.session;
                        UserMetadata m11447c = fw6.m11447c(userProfileResponse.getEmail(), userProfileResponse.getFirstName(), userProfileResponse.getLastName(), userProfileResponse.getAvatarUrl());
                        authenticatorRepository$adoptAuthKitTokens$12.f11583d = null;
                        authenticatorRepository$adoptAuthKitTokens$12.f11584e = null;
                        authenticatorRepository$adoptAuthKitTokens$12.f11585i = null;
                        authenticatorRepository$adoptAuthKitTokens$12.f11586v = null;
                        authenticatorRepository$adoptAuthKitTokens$12.f11587w = null;
                        authenticatorRepository$adoptAuthKitTokens$12.f11578A = null;
                        authenticatorRepository$adoptAuthKitTokens$12.f11579B = null;
                        authenticatorRepository$adoptAuthKitTokens$12.f11582N = 2;
                        m5516z1 = sessionCoordinator.m5516z1(str8, str5, str7, str6, dw6Var2, m11447c, (r22 & 64) != 0, (r22 & 128) != 0 ? null : null, authenticatorRepository$adoptAuthKitTokens$12);
                        return m5516z1 == coroutineSingletons ? coroutineSingletons : m5516z1;
                    }
                }
                n55 n55Var2 = (n55) obj;
                Object obj22 = n55Var2.f31930b;
                o55 o55Var2 = n55Var2.f31929a;
                i2 = o55Var2.f33015v;
                z = o55Var2.f33011U;
                userProfileResponse = (UserProfileResponse) obj22;
                if (userProfileResponse != null) {
                }
                str7 = null;
                if (userProfileResponse != null) {
                }
                if (i2 != 401) {
                }
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth /authkit token verify refused status=" + i2 + " reason=" + str11, (Throwable) null, 4, (Object) null);
                this.session.m5492B0(str11, str6, dw6Var2);
                return Boolean.FALSE;
            } catch (Exception e4) {
                e = e4;
                str3 = str6;
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth /authkit token verify failed type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                this.session.m5492B0(str4, str3, dw6Var2);
                return Boolean.FALSE;
            }
            if (i != 0) {
            }
            str6 = str3;
        } catch (CancellationException e5) {
            throw e5;
        }
        authenticatorRepository$adoptAuthKitTokens$1 = new AuthenticatorRepository$adoptAuthKitTokens$1(this, nv0Var);
        AuthenticatorRepository$adoptAuthKitTokens$1 authenticatorRepository$adoptAuthKitTokens$122 = authenticatorRepository$adoptAuthKitTokens$1;
        Object obj3 = authenticatorRepository$adoptAuthKitTokens$122.f11580L;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$adoptAuthKitTokens$122.f11582N;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public final Object m5033E(pb1 pb1Var, dw6 dw6Var, nv0<? super Boolean> nv0Var) {
        Object m5516z1;
        m5516z1 = this.session.m5516z1(pb1Var.m17932e(), pb1Var.m17933f(), jz2.m14474g(pb1Var.m17932e()), nb1.f32135d, dw6Var, null, (r22 & 64) != 0, (r22 & 128) != 0 ? null : null, nv0Var);
        return m5516z1;
    }

    /* renamed from: F */
    private final ApiErrorResponse m5034F(n55<?> n55Var, String str) {
        try {
            JsonAdapter m4969a = Serializer.getMoshiBuilder().m18403c().m4969a(ApiErrorResponse.class);
            s55 s55Var = n55Var.f31931c;
            String m18906A = s55Var != null ? s55Var.m18906A() : null;
            return (ApiErrorResponse) (m18906A != null ? m4969a.fromJson(m18906A) : null);
        } catch (Exception e) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(n55Var), sx2.m19184p("#auth: failed to parse ", str, " error response: ", e.getMessage()), (Throwable) null, 4, (Object) null);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public final Object m5035G(AbstractC1719c abstractC1719c, dw6 dw6Var, int i, nv0<? super Boolean> nv0Var) {
        Job m15339e = JobKt.m15339e(nv0Var.getF28564w());
        String name = abstractC1719c.getName();
        WorkOsPrimaryArm m9665d = dw6Var.m9665d();
        return BuildersKt.m15243g(this.io, new AuthenticatorRepository$armAuthKitSignIn$2(this, new C3410lu(name, m9665d != null ? m9665d.getVariant() : null, ((Number) this.wallClock.invoke()).longValue()), m15339e, i, null), nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public final Object m5036H(AbstractC1719c abstractC1719c, int i, nv0<? super Unit> nv0Var) {
        Object m15243g = BuildersKt.m15243g(this.io, new AuthenticatorRepository$armNativeSignIn$2(this, abstractC1719c, JobKt.m15339e(nv0Var.getF28564w()), i, null), nv0Var);
        return m15243g == CoroutineSingletons.f27361d ? m15243g : Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public static final o55 m5037I(AuthenticatorRepository authenticatorRepository, mq2 mq2Var) {
        mq2Var.getClass();
        return authenticatorRepository.session.getAuthInterceptor().intercept(mq2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public final Object m5038J0(String str, boolean z, nv0<? super n55<Object>> nv0Var) {
        return this.emailAuthService.resendVerificationEmail(new ResendVerificationEmailRequest(str, Boolean.valueOf(z)), nv0Var);
    }

    /* renamed from: K0 */
    private final void m5039K0(String message, AbstractC1719c provider, C1708a link) {
        MutableStateFlow<u01> mutableStateFlow = this._deepLinkFailure;
        if (provider == null) {
            provider = link != null ? link.m5154f() : null;
        }
        mutableStateFlow.setValue(new u01(message, provider, link != null ? link.m5153e() : 0L));
    }

    /* renamed from: L0 */
    private final void m5040L0(C1711d attempt, String outcome, boolean advertised, C1720d failure) {
        WorkOsPrimaryArm m9665d;
        if (C1722f.m5254h(attempt.getWorkOs() != null, attempt.getFlagWait().m17210e())) {
            String surface = attempt.getSurface();
            dw6 workOs = attempt.getWorkOs();
            Map<String, Object> m5248b = C1722f.m5248b(surface, advertised, (workOs == null || (m9665d = workOs.m9665d()) == null) ? null : m9665d.getVariant(), attempt.getFlagWait(), outcome, attempt.getId(), failure != null ? failure.m5215f() : null, failure != null ? failure.m5214e() : null);
            Object obj = ((te1) this.analyticsInteractor).get();
            obj.getClass();
            AnalyticsInteractor.capture$default((AnalyticsInteractor) obj, new AnalyticsEvent.AuthAnalyticsEvent.AuthAttempt(m5248b), null, null, null, null, 30, null);
        }
    }

    /* renamed from: M0 */
    public static /* synthetic */ void m5041M0(AuthenticatorRepository authenticatorRepository, C1711d c1711d, String str, boolean z, C1720d c1720d, int i, Object obj) {
        if ((i & 4) != 0) {
            z = ew6.m10302a(c1711d.getWorkOs());
        }
        if ((i & 8) != 0) {
            c1720d = null;
        }
        authenticatorRepository.m5040L0(c1711d, str, z, c1720d);
    }

    /* renamed from: N0 */
    private final <R extends AbstractC1721e> R m5042N0(C1711d c1711d, R r, boolean z) {
        String m5247a = C1722f.m5247a(r);
        AbstractC1721e.c cVar = r instanceof AbstractC1721e.c ? (AbstractC1721e.c) r : null;
        m5040L0(c1711d, m5247a, z, cVar != null ? C1722f.m5251e(cVar) : null);
        return r;
    }

    /* renamed from: O0 */
    public static /* synthetic */ AbstractC1721e m5043O0(AuthenticatorRepository authenticatorRepository, C1711d c1711d, AbstractC1721e abstractC1721e, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = ew6.m10302a(c1711d.getWorkOs());
        }
        return authenticatorRepository.m5042N0(c1711d, abstractC1721e, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0082, code lost:
    
        if (r12 != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006f, code lost:
    
        if (r12.m5495L0(r0) == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5044P(String str, nv0<? super C1711d> nv0Var) {
        AuthenticatorRepository$beginSignInAttempt$1 authenticatorRepository$beginSignInAttempt$1;
        int i;
        String str2;
        boolean z;
        nw1 nw1Var;
        dw6 m10307f;
        Boolean m10306e;
        nw1 nw1Var2;
        String str3;
        dw6 dw6Var;
        if (nv0Var instanceof AuthenticatorRepository$beginSignInAttempt$1) {
            authenticatorRepository$beginSignInAttempt$1 = (AuthenticatorRepository$beginSignInAttempt$1) nv0Var;
            int i2 = authenticatorRepository$beginSignInAttempt$1.f11653M;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$beginSignInAttempt$1.f11653M = i2 - Integer.MIN_VALUE;
                Object obj = authenticatorRepository$beginSignInAttempt$1.f11651B;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = authenticatorRepository$beginSignInAttempt$1.f11653M;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    SessionCoordinator sessionCoordinator = this.session;
                    authenticatorRepository$beginSignInAttempt$1.f11654d = str;
                    authenticatorRepository$beginSignInAttempt$1.f11653M = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            str = (String) authenticatorRepository$beginSignInAttempt$1.f11654d;
                            AbstractC3244b.m14748b(obj);
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            SignInFlagWait signInFlagWait = this.signInFlagWait;
                            long j = booleanValue ? 0L : 2000L;
                            authenticatorRepository$beginSignInAttempt$1.f11654d = str;
                            authenticatorRepository$beginSignInAttempt$1.f11658w = booleanValue;
                            authenticatorRepository$beginSignInAttempt$1.f11653M = 3;
                            Object m5590b = signInFlagWait.m5590b(j, authenticatorRepository$beginSignInAttempt$1);
                            if (m5590b != coroutineSingletons) {
                                str2 = str;
                                z = booleanValue;
                                obj = m5590b;
                                nw1Var = (nw1) obj;
                                Object obj2 = ((te1) this.analyticsInteractor).get();
                                obj2.getClass();
                                m10307f = ew6.m10307f(nw1Var.m17210e(), z, new AuthenticatorRepository$beginSignInAttempt$workOs$1((AnalyticsInteractor) obj2), new AuthenticatorRepository$beginSignInAttempt$workOs$2(this.workOsPrimaryArm));
                                m10306e = ew6.m10306e(nw1Var.m17210e(), m10307f);
                                if (m10306e != null) {
                                }
                                return new C1711d(str2, m10307f, nw1Var);
                            }
                            return coroutineSingletons;
                        }
                        if (i != 3) {
                            if (i != 4) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            dw6Var = (dw6) authenticatorRepository$beginSignInAttempt$1.f11657v;
                            nw1Var2 = (nw1) authenticatorRepository$beginSignInAttempt$1.f11655e;
                            str3 = (String) authenticatorRepository$beginSignInAttempt$1.f11654d;
                            AbstractC3244b.m14748b(obj);
                            m10307f = dw6Var;
                            nw1Var = nw1Var2;
                            str2 = str3;
                            return new C1711d(str2, m10307f, nw1Var);
                        }
                        z = authenticatorRepository$beginSignInAttempt$1.f11658w;
                        str2 = (String) authenticatorRepository$beginSignInAttempt$1.f11654d;
                        AbstractC3244b.m14748b(obj);
                        nw1Var = (nw1) obj;
                        Object obj22 = ((te1) this.analyticsInteractor).get();
                        obj22.getClass();
                        m10307f = ew6.m10307f(nw1Var.m17210e(), z, new AuthenticatorRepository$beginSignInAttempt$workOs$1((AnalyticsInteractor) obj22), new AuthenticatorRepository$beginSignInAttempt$workOs$2(this.workOsPrimaryArm));
                        m10306e = ew6.m10306e(nw1Var.m17210e(), m10307f);
                        if (m10306e != null) {
                            if (m10306e.booleanValue() == z) {
                                m10306e = null;
                            }
                            if (m10306e != null) {
                                boolean booleanValue2 = m10306e.booleanValue();
                                CoroutineDispatcher coroutineDispatcher = this.io;
                                AuthenticatorRepository$beginSignInAttempt$3$1 authenticatorRepository$beginSignInAttempt$3$1 = new AuthenticatorRepository$beginSignInAttempt$3$1(this, booleanValue2, null);
                                authenticatorRepository$beginSignInAttempt$1.f11654d = str2;
                                authenticatorRepository$beginSignInAttempt$1.f11655e = nw1Var;
                                authenticatorRepository$beginSignInAttempt$1.f11656i = null;
                                authenticatorRepository$beginSignInAttempt$1.f11657v = m10307f;
                                authenticatorRepository$beginSignInAttempt$1.f11658w = z;
                                authenticatorRepository$beginSignInAttempt$1.f11650A = booleanValue2;
                                authenticatorRepository$beginSignInAttempt$1.f11653M = 4;
                                if (BuildersKt.m15243g(coroutineDispatcher, authenticatorRepository$beginSignInAttempt$3$1, authenticatorRepository$beginSignInAttempt$1) != coroutineSingletons) {
                                    nw1Var2 = nw1Var;
                                    str3 = str2;
                                    dw6Var = m10307f;
                                    m10307f = dw6Var;
                                    nw1Var = nw1Var2;
                                    str2 = str3;
                                }
                                return coroutineSingletons;
                            }
                        }
                        return new C1711d(str2, m10307f, nw1Var);
                    }
                    str = (String) authenticatorRepository$beginSignInAttempt$1.f11654d;
                    AbstractC3244b.m14748b(obj);
                }
                CoroutineDispatcher coroutineDispatcher2 = this.io;
                AuthenticatorRepository$beginSignInAttempt$admitted$1 authenticatorRepository$beginSignInAttempt$admitted$1 = new AuthenticatorRepository$beginSignInAttempt$admitted$1(this, null);
                authenticatorRepository$beginSignInAttempt$1.f11654d = str;
                authenticatorRepository$beginSignInAttempt$1.f11653M = 2;
                obj = BuildersKt.m15243g(coroutineDispatcher2, authenticatorRepository$beginSignInAttempt$admitted$1, authenticatorRepository$beginSignInAttempt$1);
            }
        }
        authenticatorRepository$beginSignInAttempt$1 = new AuthenticatorRepository$beginSignInAttempt$1(this, nv0Var);
        Object obj3 = authenticatorRepository$beginSignInAttempt$1.f11651B;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$beginSignInAttempt$1.f11653M;
        if (i != 0) {
        }
        CoroutineDispatcher coroutineDispatcher22 = this.io;
        AuthenticatorRepository$beginSignInAttempt$admitted$1 authenticatorRepository$beginSignInAttempt$admitted$12 = new AuthenticatorRepository$beginSignInAttempt$admitted$1(this, null);
        authenticatorRepository$beginSignInAttempt$1.f11654d = str;
        authenticatorRepository$beginSignInAttempt$1.f11653M = 2;
        obj3 = BuildersKt.m15243g(coroutineDispatcher22, authenticatorRepository$beginSignInAttempt$admitted$12, authenticatorRepository$beginSignInAttempt$1);
    }

    /* renamed from: P0 */
    private final AbstractC1721e m5045P0(n55<?> response, AbstractC1719c provider) {
        o55 o55Var = response.f31929a;
        int i = o55Var.f33015v;
        String str = f11515c0;
        if (i == 307) {
            String m20489a = o55Var.f33000A.m20489a("Location");
            if (m20489a == null || StringsKt.m15169N(m20489a)) {
                FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "#auth: Received 307 redirect but Location header was missing or empty.", (Throwable) null, 4, (Object) null);
                return new AbstractC1721e.c(f11515c0, provider, Integer.valueOf(i), C1720d.f11910f);
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: Redirecting to redirect URL");
            return new AbstractC1721e.e(m20489a);
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), xp5.m20978j(i, "#auth: Expected a 307 redirect, but received "), (Throwable) null, 4, (Object) null);
        boolean z = Intrinsics.m14858c(provider, AbstractC1719c.f.f11906c) && response.f31929a.f33011U;
        if (i == f11513a0) {
            str = "Too many sign-in attempts. Please wait a moment and try again.";
        } else if (z) {
            str = f11517e0;
        }
        return new AbstractC1721e.c(str, provider, Integer.valueOf(i), z ? C1720d.f11911g : i < 400 ? C1720d.f11912h : C1720d.INSTANCE.m5218c(i).m5215f());
    }

    /* renamed from: Q */
    private final void m5046Q(String stage, String reason, AbstractC1719c provider) {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AnalyticsEvent.Property.AUTH_STAGE.getKey(), stage);
        mapBuilder.put(AnalyticsEvent.Property.FAILURE_REASON.getKey(), reason);
        if (provider != null) {
            mapBuilder.put(AnalyticsEvent.Property.AUTH_PROVIDER.getKey(), provider.getName());
        }
        MapBuilder m14824b = mapBuilder.m14824b();
        Object obj = ((te1) this.analyticsInteractor).get();
        obj.getClass();
        AnalyticsInteractor.captureWhenReady$default((AnalyticsInteractor) obj, new AnalyticsEvent.AuthAnalyticsEvent.SignInFailed(m14824b), null, null, 6, null);
    }

    /* renamed from: R0 */
    public static /* synthetic */ Object m5047R0(AuthenticatorRepository authenticatorRepository, String str, SessionEndReason sessionEndReason, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            sessionEndReason = SessionEndReason.f12538v;
        }
        return authenticatorRepository.m5113Q0(str, sessionEndReason, nv0Var);
    }

    /* renamed from: S */
    private final void m5048S(AbstractC1726j result, Integer sendIndex) {
        Map m14838f = C3248c.m14838f(new Pair(AnalyticsEvent.Property.OUTCOME.getKey(), C1722f.m5252f(result)), new Pair(AnalyticsEvent.Property.SEND_INDEX.getKey(), C1722f.m5253g(sendIndex)));
        Object obj = ((te1) this.analyticsInteractor).get();
        obj.getClass();
        AnalyticsInteractor.capture$default((AnalyticsInteractor) obj, new AnalyticsEvent.AuthAnalyticsEvent.OtpResend(m14838f), null, null, null, null, 30, null);
    }

    /* renamed from: S0 */
    private final void m5049S0(String reason, AbstractC1719c provider, C1708a link, String message) {
        m5046Q(C3958zu.f44765v, reason, provider);
        AuthSignalTelemetry.f11456a.m5009f(reason);
        m5039K0(message, provider, link);
    }

    /* renamed from: T */
    private final void m5050T(String reason, String token) {
        Map m14838f = C3248c.m14838f(new Pair(AnalyticsEvent.Property.FAILURE_REASON.getKey(), reason), new Pair(AnalyticsEvent.Property.OTP_RESUMED.getKey(), Boolean.valueOf(!Intrinsics.m14858c(this.pendingOtp.get() != null ? r0.m20536h() : null, token))));
        Object obj = ((te1) this.analyticsInteractor).get();
        obj.getClass();
        AnalyticsInteractor.capture$default((AnalyticsInteractor) obj, new AnalyticsEvent.AuthAnalyticsEvent.OtpVerifyFailed(m14838f), null, null, null, null, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static final wi4 m5051V0(String str, wi4 wi4Var) {
        return Intrinsics.m14858c(wi4Var != null ? wi4Var.m20536h() : null, str) ? wi4.m20529e(wi4Var, null, null, wi4Var.m20535g() + 1, 3, null) : wi4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public static final wi4 m5052Y0(String str, wi4 wi4Var) {
        return Intrinsics.m14858c(wi4Var != null ? wi4Var.m20536h() : null, str) ? wi4Var : new wi4(str, null, 0, 4, null);
    }

    /* renamed from: Z */
    private final y54 m5053Z() {
        y54 y54Var = new y54();
        y54Var.f43052i = false;
        y54Var.m21169a(bv6.f8203a.m2741c());
        y54Var.m21169a(this.enterpriseIpBlockInterceptor);
        return y54Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public static final DeviceCodeAuthClient m5055a0(AuthenticatorRepository authenticatorRepository) {
        return new DeviceCodeAuthClient((AuthenticationApi) new jk5(authenticatorRepository.m5053Z(), null, false, SharedBuildConfig.INSTANCE.getBaseUrl(), 2, null).m14250a(AuthenticationApi.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public static final String m5056a1(AuthenticatorRepository authenticatorRepository) {
        return ((AnalyticsInteractor) ((te1) authenticatorRepository.analyticsInteractor).get()).distinctId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public static final Unit m5058b1(AuthenticatorRepository authenticatorRepository) {
        ((AnalyticsInteractor) ((te1) authenticatorRepository.analyticsInteractor).get()).reloadFeatureFlagsForSignIn();
        return Unit.f27308a;
    }

    /* renamed from: e1 */
    public static /* synthetic */ Object m5062e1(AuthenticatorRepository authenticatorRepository, boolean z, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return authenticatorRepository.m5129d1(z, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f1 */
    public static final Unit m5064f1(AuthenticatorRepository authenticatorRepository) {
        authenticatorRepository.pendingOtp.set(null);
        authenticatorRepository.pendingLinkVerification.set(null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(15:0|1|(2:3|(11:5|6|7|8|(1:(1:(4:12|13|14|(2:16|17)(1:19))(2:20|21))(4:22|23|24|25))(4:46|47|48|(2:50|35))|26|27|28|29|30|(1:32)(3:33|(4:36|13|14|(0)(0))|35)))|54|6|7|8|(0)(0)|26|27|28|29|30|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x011b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0068  */
    /* renamed from: h1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5067h1(AbstractC1719c abstractC1719c, dw6 dw6Var, String str, Function2<? super InterfaceC3173iu, ? super nv0<? super n55<Unit>>, ? extends Object> function2, nv0<? super AbstractC1721e> nv0Var) {
        AuthenticatorRepository$startAuthKitSignIn$1 authenticatorRepository$startAuthKitSignIn$1;
        int i;
        int i2;
        Exception e;
        AbstractC1721e m5074k1;
        AbstractC1721e abstractC1721e;
        try {
            if (nv0Var instanceof AuthenticatorRepository$startAuthKitSignIn$1) {
                authenticatorRepository$startAuthKitSignIn$1 = (AuthenticatorRepository$startAuthKitSignIn$1) nv0Var;
                int i3 = authenticatorRepository$startAuthKitSignIn$1.f11772M;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    authenticatorRepository$startAuthKitSignIn$1.f11772M = i3 - Integer.MIN_VALUE;
                    AuthenticatorRepository$startAuthKitSignIn$1 authenticatorRepository$startAuthKitSignIn$12 = authenticatorRepository$startAuthKitSignIn$1;
                    Object obj = authenticatorRepository$startAuthKitSignIn$12.f11770B;
                    Object obj2 = CoroutineSingletons.f27361d;
                    i = authenticatorRepository$startAuthKitSignIn$12.f11772M;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        m5114R();
                        i2 = this.deviceCodeCancelEpoch.get();
                        try {
                            InterfaceC3173iu interfaceC3173iu = this.authKitService;
                            authenticatorRepository$startAuthKitSignIn$12.f11773d = abstractC1719c;
                            authenticatorRepository$startAuthKitSignIn$12.f11774e = dw6Var;
                            authenticatorRepository$startAuthKitSignIn$12.f11775i = str;
                            authenticatorRepository$startAuthKitSignIn$12.f11776v = null;
                            authenticatorRepository$startAuthKitSignIn$12.f11769A = i2;
                            authenticatorRepository$startAuthKitSignIn$12.f11772M = 1;
                            obj = function2.invoke(interfaceC3173iu, authenticatorRepository$startAuthKitSignIn$12);
                        } catch (Exception e2) {
                            e = e2;
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: authkit " + abstractC1719c.getName() + " sign in error type=" + f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName());
                            m5074k1 = m5074k1(str, abstractC1719c, e);
                            if (!(m5074k1 instanceof AbstractC1721e.e)) {
                            }
                        }
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            abstractC1721e = (AbstractC1721e) authenticatorRepository$startAuthKitSignIn$12.f11777w;
                            abstractC1719c = (AbstractC1719c) authenticatorRepository$startAuthKitSignIn$12.f11773d;
                            AbstractC3244b.m14748b(obj);
                            AbstractC1719c abstractC1719c2 = abstractC1719c;
                            if (!((Boolean) obj).booleanValue()) {
                                return abstractC1721e;
                            }
                            return new AbstractC1721e.c(f11514b0, abstractC1719c2, null, C1720d.f11913i, 4, null);
                        }
                        int i4 = authenticatorRepository$startAuthKitSignIn$12.f11769A;
                        str = (String) authenticatorRepository$startAuthKitSignIn$12.f11775i;
                        dw6Var = (dw6) authenticatorRepository$startAuthKitSignIn$12.f11774e;
                        AbstractC1719c abstractC1719c3 = (AbstractC1719c) authenticatorRepository$startAuthKitSignIn$12.f11773d;
                        try {
                            AbstractC3244b.m14748b(obj);
                            i2 = i4;
                            abstractC1719c = abstractC1719c3;
                        } catch (Exception e3) {
                            e = e3;
                            i2 = i4;
                            abstractC1719c = abstractC1719c3;
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: authkit " + abstractC1719c.getName() + " sign in error type=" + f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName());
                            m5074k1 = m5074k1(str, abstractC1719c, e);
                            if (!(m5074k1 instanceof AbstractC1721e.e)) {
                            }
                        }
                    }
                    n55<?> n55Var = (n55) obj;
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: authkit " + abstractC1719c.getName() + " sign in result code=" + n55Var.f31929a.f33015v);
                    m5074k1 = m5045P0(n55Var, abstractC1719c);
                    if (!(m5074k1 instanceof AbstractC1721e.e)) {
                        return m5074k1;
                    }
                    authenticatorRepository$startAuthKitSignIn$12.f11773d = abstractC1719c;
                    authenticatorRepository$startAuthKitSignIn$12.f11774e = null;
                    authenticatorRepository$startAuthKitSignIn$12.f11775i = null;
                    authenticatorRepository$startAuthKitSignIn$12.f11776v = null;
                    authenticatorRepository$startAuthKitSignIn$12.f11777w = m5074k1;
                    authenticatorRepository$startAuthKitSignIn$12.f11769A = i2;
                    authenticatorRepository$startAuthKitSignIn$12.f11772M = 2;
                    obj = m5035G(abstractC1719c, dw6Var, i2, authenticatorRepository$startAuthKitSignIn$12);
                    if (obj != obj2) {
                        abstractC1721e = m5074k1;
                        AbstractC1719c abstractC1719c22 = abstractC1719c;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    }
                    return obj2;
                }
            }
            if (i != 0) {
            }
            n55<?> n55Var2 = (n55) obj;
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: authkit " + abstractC1719c.getName() + " sign in result code=" + n55Var2.f31929a.f33015v);
            m5074k1 = m5045P0(n55Var2, abstractC1719c);
            if (!(m5074k1 instanceof AbstractC1721e.e)) {
            }
        } catch (CancellationException e4) {
            throw e4;
        }
        authenticatorRepository$startAuthKitSignIn$1 = new AuthenticatorRepository$startAuthKitSignIn$1(this, nv0Var);
        AuthenticatorRepository$startAuthKitSignIn$1 authenticatorRepository$startAuthKitSignIn$122 = authenticatorRepository$startAuthKitSignIn$1;
        Object obj3 = authenticatorRepository$startAuthKitSignIn$122.f11770B;
        Object obj22 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$startAuthKitSignIn$122.f11772M;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i0 */
    public final DeviceCodeAuthClient m5069i0() {
        return (DeviceCodeAuthClient) this.deviceCodeAuthClient.getF27288d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: i1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5070i1(AbstractC1719c abstractC1719c, String str, dw6 dw6Var, String str2, nv0<? super AbstractC1721e> nv0Var) {
        AuthenticatorRepository$startDeviceCodeWorkOsLogin$1 authenticatorRepository$startDeviceCodeWorkOsLogin$1;
        int i;
        String str3;
        int i2;
        dw6 dw6Var2;
        String str4;
        AbstractC1719c abstractC1719c2;
        String webBaseUrl;
        Job andSet;
        if (nv0Var instanceof AuthenticatorRepository$startDeviceCodeWorkOsLogin$1) {
            authenticatorRepository$startDeviceCodeWorkOsLogin$1 = (AuthenticatorRepository$startDeviceCodeWorkOsLogin$1) nv0Var;
            int i3 = authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11780L;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11780L = i3 - Integer.MIN_VALUE;
                Object obj = authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11778A;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11780L;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    int i4 = this.deviceCodeCancelEpoch.get();
                    WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) ((te1) this.workOsSessionDelegate).get();
                    authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11781d = abstractC1719c;
                    str3 = str;
                    authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11782e = str3;
                    authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11783i = dw6Var;
                    authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11784v = str2;
                    authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11785w = i4;
                    authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11780L = 1;
                    Object m5653J = workOsSessionDelegate.m5653J(authenticatorRepository$startDeviceCodeWorkOsLogin$1);
                    if (m5653J == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i2 = i4;
                    obj = m5653J;
                    dw6Var2 = dw6Var;
                    str4 = str2;
                    abstractC1719c2 = abstractC1719c;
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11785w;
                    str4 = (String) authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11784v;
                    dw6 dw6Var3 = (dw6) authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11783i;
                    str3 = (String) authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11782e;
                    AbstractC1719c abstractC1719c3 = (AbstractC1719c) authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11781d;
                    AbstractC3244b.m14748b(obj);
                    abstractC1719c2 = abstractC1719c3;
                    dw6Var2 = dw6Var3;
                }
                String str5 = str3;
                boolean z = !((Boolean) obj).booleanValue();
                UUID randomUUID = UUID.randomUUID();
                SharedBuildConfig sharedBuildConfig = SharedBuildConfig.INSTANCE;
                webBaseUrl = sharedBuildConfig.getWebBaseUrl();
                if (StringsKt.m15169N(webBaseUrl)) {
                    webBaseUrl = ob1.m17507c(sharedBuildConfig.getBaseUrl());
                }
                randomUUID.getClass();
                String m17505a = ob1.m17505a(webBaseUrl, randomUUID, str5, str4, z);
                Job m15240d = BuildersKt.m15240d(this.coroutineScope, null, CoroutineStart.f28581e, new AuthenticatorRepository$startDeviceCodeWorkOsLogin$poll$1(this, randomUUID, dw6Var2, str5, null), 1);
                andSet = this.deviceCodePoll.getAndSet(m15240d);
                if (andSet != null) {
                    andSet.mo15328e(null);
                }
                if (this.deviceCodeCancelEpoch.get() != i2) {
                    ((JobSupport) m15240d).start();
                    return new AbstractC1721e.a(m17505a);
                }
                this.deviceCodePoll.compareAndSet(m15240d, null);
                ((JobSupport) m15240d).mo15328e(null);
                return new AbstractC1721e.c(f11514b0, abstractC1719c2, null, C1720d.f11913i, 4, null);
            }
        }
        authenticatorRepository$startDeviceCodeWorkOsLogin$1 = new AuthenticatorRepository$startDeviceCodeWorkOsLogin$1(this, nv0Var);
        Object obj2 = authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11778A;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$startDeviceCodeWorkOsLogin$1.f11780L;
        if (i != 0) {
        }
        String str52 = str3;
        boolean z2 = !((Boolean) obj2).booleanValue();
        UUID randomUUID2 = UUID.randomUUID();
        SharedBuildConfig sharedBuildConfig2 = SharedBuildConfig.INSTANCE;
        webBaseUrl = sharedBuildConfig2.getWebBaseUrl();
        if (StringsKt.m15169N(webBaseUrl)) {
        }
        randomUUID2.getClass();
        String m17505a2 = ob1.m17505a(webBaseUrl, randomUUID2, str52, str4, z2);
        Job m15240d2 = BuildersKt.m15240d(this.coroutineScope, null, CoroutineStart.f28581e, new AuthenticatorRepository$startDeviceCodeWorkOsLogin$poll$1(this, randomUUID2, dw6Var2, str52, null), 1);
        andSet = this.deviceCodePoll.getAndSet(m15240d2);
        if (andSet != null) {
        }
        if (this.deviceCodeCancelEpoch.get() != i2) {
        }
    }

    /* renamed from: j1 */
    public static /* synthetic */ Object m5072j1(AuthenticatorRepository authenticatorRepository, AbstractC1719c abstractC1719c, String str, dw6 dw6Var, String str2, nv0 nv0Var, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        return authenticatorRepository.m5070i1(abstractC1719c, str, dw6Var, str2, nv0Var);
    }

    /* renamed from: k1 */
    private final AbstractC1721e.c m5074k1(String message, AbstractC1719c provider, Exception error) {
        return new AbstractC1721e.c(message, provider, null, C1720d.INSTANCE.m5217b(error).m5215f(), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l1 */
    public static final o55 m5076l1(AuthenticatorRepository authenticatorRepository, mq2 mq2Var) {
        mq2Var.getClass();
        a05 a05Var = (a05) mq2Var;
        h45 m12546b = a05Var.f18e.m12546b();
        String m5510j2 = authenticatorRepository.session.m5510j2();
        if (m5510j2 != null) {
            m12546b.m12011c("Authorization", m5510j2);
        }
        return a05Var.m17b(new i45(m12546b));
    }

    /* renamed from: m0 */
    public static /* synthetic */ Object m5078m0(AuthenticatorRepository authenticatorRepository, String str, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = SharedBuildConfig.INSTANCE.getBasetenModelId();
        }
        return authenticatorRepository.m5137l0(str, nv0Var);
    }

    /* renamed from: m1 */
    private final C1710c m5079m1(C3410lu c3410lu, long j) {
        AbstractC1719c m5209a = AbstractC1719c.INSTANCE.m5209a(c3410lu.m16290h());
        if (m5209a == null) {
            return null;
        }
        return new C1710c(new dw6(cw6.m9013a(c3410lu.m16289g())), m5209a, c3410lu.m16292j(j));
    }

    /* renamed from: p0 */
    private final String m5083p0(int httpCode, String errorDetail, String detailCode) {
        if (C1724h.m5258b(httpCode, detailCode)) {
            return C1724h.f11936b;
        }
        if (httpCode == 400) {
            return Intrinsics.m14858c(errorDetail, "email_alias_not_supported") ? "Email aliases with + are not supported. Please use your original email address." : f11515c0;
        }
        if (httpCode != 401) {
            return httpCode == 409 ? Intrinsics.m14858c(errorDetail, "user_exists") ? "An account with this email already exists. Try signing in instead." : f11515c0 : httpCode == f11513a0 ? "Too many sign-in attempts. Please wait a moment and try again." : (500 > httpCode || httpCode >= 600) ? f11515c0 : "Something went wrong on our end. Please try again later.";
        }
        if (Intrinsics.m14858c(errorDetail, "user_not_verified")) {
            return "Please verify your email first. Check your inbox for a verification link.";
        }
        Intrinsics.m14858c(errorDetail, "invalid_credentials");
        return "Incorrect email or password.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p1 */
    public static final wi4 m5084p1(String str, wi4 wi4Var) {
        if (Intrinsics.m14858c(wi4Var != null ? wi4Var.m20536h() : null, str)) {
            return null;
        }
        return wi4Var;
    }

    /* renamed from: w0 */
    public static /* synthetic */ Map m5092w0(AuthenticatorRepository authenticatorRepository, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = SharedBuildConfig.INSTANCE.getBasetenModelId();
        }
        return authenticatorRepository.m5147v0(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5094x0(n55<?> n55Var, AbstractC1719c abstractC1719c, int i, nv0<? super AbstractC1721e> nv0Var) {
        AuthenticatorRepository$handleAuthResponse$1 authenticatorRepository$handleAuthResponse$1;
        int i2;
        if (nv0Var instanceof AuthenticatorRepository$handleAuthResponse$1) {
            authenticatorRepository$handleAuthResponse$1 = (AuthenticatorRepository$handleAuthResponse$1) nv0Var;
            int i3 = authenticatorRepository$handleAuthResponse$1.f11687L;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$handleAuthResponse$1.f11687L = i3 - Integer.MIN_VALUE;
                Object obj = authenticatorRepository$handleAuthResponse$1.f11685A;
                Object obj2 = CoroutineSingletons.f27361d;
                i2 = authenticatorRepository$handleAuthResponse$1.f11687L;
                if (i2 == 0) {
                    if (i2 != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC1721e abstractC1721e = (AbstractC1721e) authenticatorRepository$handleAuthResponse$1.f11690i;
                    AbstractC3244b.m14748b(obj);
                    return abstractC1721e;
                }
                AbstractC3244b.m14748b(obj);
                AbstractC1721e m5045P0 = m5045P0(n55Var, abstractC1719c);
                if (m5045P0 instanceof AbstractC1721e.e) {
                    authenticatorRepository$handleAuthResponse$1.f11688d = null;
                    authenticatorRepository$handleAuthResponse$1.f11689e = null;
                    authenticatorRepository$handleAuthResponse$1.f11690i = m5045P0;
                    authenticatorRepository$handleAuthResponse$1.f11691v = null;
                    authenticatorRepository$handleAuthResponse$1.f11692w = i;
                    authenticatorRepository$handleAuthResponse$1.f11687L = 1;
                    if (m5036H(abstractC1719c, i, authenticatorRepository$handleAuthResponse$1) == obj2) {
                        return obj2;
                    }
                }
                return m5045P0;
            }
        }
        authenticatorRepository$handleAuthResponse$1 = new AuthenticatorRepository$handleAuthResponse$1(this, nv0Var);
        Object obj3 = authenticatorRepository$handleAuthResponse$1.f11685A;
        Object obj22 = CoroutineSingletons.f27361d;
        i2 = authenticatorRepository$handleAuthResponse$1.f11687L;
        if (i2 == 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5097z0(pb1 pb1Var, nv0<? super Boolean> nv0Var) {
        AuthenticatorRepository$importDeviceCodeSupabaseSession$1 authenticatorRepository$importDeviceCodeSupabaseSession$1;
        int i;
        if (nv0Var instanceof AuthenticatorRepository$importDeviceCodeSupabaseSession$1) {
            authenticatorRepository$importDeviceCodeSupabaseSession$1 = (AuthenticatorRepository$importDeviceCodeSupabaseSession$1) nv0Var;
            int i2 = authenticatorRepository$importDeviceCodeSupabaseSession$1.f11713w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$importDeviceCodeSupabaseSession$1.f11713w = i2 - Integer.MIN_VALUE;
                Object obj = authenticatorRepository$importDeviceCodeSupabaseSession$1.f11711i;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = authenticatorRepository$importDeviceCodeSupabaseSession$1.f11713w;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    String m17933f = pb1Var.m17933f();
                    if (m17933f == null) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth device-code Supabase token missing refresh; cannot adopt", (Throwable) null, 4, (Object) null);
                        return Boolean.FALSE;
                    }
                    SessionCoordinator sessionCoordinator = this.session;
                    String m17932e = pb1Var.m17932e();
                    authenticatorRepository$importDeviceCodeSupabaseSession$1.f11709d = null;
                    authenticatorRepository$importDeviceCodeSupabaseSession$1.f11710e = null;
                    authenticatorRepository$importDeviceCodeSupabaseSession$1.f11713w = 1;
                    if (sessionCoordinator.m5507f1(m17932e, m17933f, authenticatorRepository$importDeviceCodeSupabaseSession$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                return Boolean.TRUE;
            }
        }
        authenticatorRepository$importDeviceCodeSupabaseSession$1 = new AuthenticatorRepository$importDeviceCodeSupabaseSession$1(this, nv0Var);
        Object obj2 = authenticatorRepository$importDeviceCodeSupabaseSession$1.f11711i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$importDeviceCodeSupabaseSession$1.f11713w;
        if (i != 0) {
        }
        return Boolean.TRUE;
    }

    /* renamed from: B0 */
    public final boolean m5098B0() {
        return this.session.m5509g1();
    }

    /* renamed from: C */
    public final Object m5099C(nv0<? super String> nv0Var) {
        return this.session.m5515s0(nv0Var);
    }

    /* renamed from: C0 */
    public final void m5100C0() {
        this.session.m5513n1();
    }

    /* renamed from: D0 */
    public final void m5101D0() {
        this.session.m5514o1();
    }

    /* renamed from: E0 */
    public final void m5102E0(AbstractC1719c provider) {
        this.lastAuthDeepLink = new C1708a(provider, SystemClock.elapsedRealtime());
        this._deepLinkFailure.setValue(null);
        this._authErrorLink.setValue(null);
        this._authDeepLinkEvent.mo15489b(provider);
    }

    /* renamed from: F0 */
    public final boolean m5103F0(C2213cu link) {
        link.getClass();
        long longValue = ((Number) this.wallClock.invoke()).longValue();
        C3410lu m14390g = this.authKitSignInGate.m14390g();
        if (!(m14390g != null ? Intrinsics.m14858c(m14390g.m16290h(), link.m8938e().getName()) && m14390g.m16292j(longValue) : this.nativeSignInGate.m18846i(link.m8938e().getName(), longValue))) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#auth ", link.m8938e().getName(), " error link answered no pending sign-in; ignored"), (Throwable) null, 4, (Object) null);
            AuthSignalTelemetry.f11456a.m5011k(f11519g0);
            return false;
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), sx2.m19184p("#auth ", link.m8938e().getName(), " sign-in failed in the browser reason=", link.m8939f().getWireValue()), (Throwable) null, 4, (Object) null);
        m5114R();
        this._deepLinkFailure.setValue(null);
        m5046Q(C3958zu.f44766w, link.m8939f().getWireValue(), link.m8938e());
        AuthSignalTelemetry.f11456a.m5010j(link.m8939f().getWireValue());
        this._authErrorLink.setValue(new C2255du(link, SystemClock.elapsedRealtime()));
        return true;
    }

    /* renamed from: G0 */
    public final void m5104G0() {
        this.authKitSignInGate.m14389f();
        this.nativeSignInGate.m18845h();
    }

    /* renamed from: H0 */
    public final String m5105H0() {
        wi4 wi4Var = this.pendingOtp.get();
        if (wi4Var != null) {
            return wi4Var.m20536h();
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0028, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        com.wispr.util.FlowLoggerKt.logw$default(com.wispr.util.KotlinExtensionKt.tag(r5), p000.db0.m9159i("#ip-block ping threw: ", r6.getMessage()), (java.lang.Throwable) null, 4, (java.lang.Object) null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* renamed from: I0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5106I0(nv0<? super Unit> nv0Var) {
        AuthenticatorRepository$pingForIpBlockCheck$1 authenticatorRepository$pingForIpBlockCheck$1;
        int i;
        if (nv0Var instanceof AuthenticatorRepository$pingForIpBlockCheck$1) {
            authenticatorRepository$pingForIpBlockCheck$1 = (AuthenticatorRepository$pingForIpBlockCheck$1) nv0Var;
            int i2 = authenticatorRepository$pingForIpBlockCheck$1.f11716i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$pingForIpBlockCheck$1.f11716i = i2 - Integer.MIN_VALUE;
                Object obj = authenticatorRepository$pingForIpBlockCheck$1.f11714d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = authenticatorRepository$pingForIpBlockCheck$1.f11716i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    UserManagementApi userManagementApi = this.userManagementService;
                    authenticatorRepository$pingForIpBlockCheck$1.f11716i = 1;
                    Object userProfile = userManagementApi.getUserProfile(authenticatorRepository$pingForIpBlockCheck$1);
                    this = userProfile;
                    if (userProfile == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    this = this;
                }
                return Unit.f27308a;
            }
        }
        authenticatorRepository$pingForIpBlockCheck$1 = new AuthenticatorRepository$pingForIpBlockCheck$1(this, nv0Var);
        Object obj2 = authenticatorRepository$pingForIpBlockCheck$1.f11714d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$pingForIpBlockCheck$1.f11716i;
        if (i != 0) {
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|1|(2:3|(13:5|6|7|(1:(1:(1:(1:(10:13|14|15|16|17|18|19|20|21|22)(2:31|32))(8:33|34|35|36|37|38|(7:41|17|18|19|20|21|22)|40))(3:49|50|51))(1:52))(1:72)|53|54|(3:56|(1:58)|(3:60|(3:62|50|51)|40))|63|64|65|66|(4:68|37|38|(0))|40))|74|6|7|(0)(0)|53|54|(0)|63|64|65|66|(0)|40|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0179, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x017a, code lost:
    
        r4 = r5;
        r2 = r15;
        r15 = r0;
        r3 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00ba, code lost:
    
        if (r15 == r1) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5107J(nv0<? super AbstractC1721e> nv0Var) {
        AuthenticatorRepository$authWithApple$1 authenticatorRepository$authWithApple$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        String str;
        dw6 workOs;
        AuthenticatorRepository authenticatorRepository;
        String str2;
        C1711d c1711d;
        Exception exc;
        AuthenticatorRepository authenticatorRepository2;
        Object appleSignIn$default;
        AuthenticatorRepository$authWithApple$1 authenticatorRepository$authWithApple$12;
        String str3;
        C1711d c1711d2;
        C1711d c1711d3;
        AuthenticatorRepository authenticatorRepository3;
        AuthenticatorRepository authenticatorRepository4;
        int i2;
        C1711d c1711d4;
        AuthenticatorRepository authenticatorRepository5;
        C1711d c1711d5;
        AuthenticatorRepository authenticatorRepository6;
        AbstractC1721e m5074k1;
        C1711d c1711d6;
        AuthenticatorRepository authenticatorRepository7;
        if (nv0Var instanceof AuthenticatorRepository$authWithApple$1) {
            authenticatorRepository$authWithApple$1 = (AuthenticatorRepository$authWithApple$1) nv0Var;
            int i3 = authenticatorRepository$authWithApple$1.f11603O;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$authWithApple$1.f11603O = i3 - Integer.MIN_VALUE;
                AuthenticatorRepository$authWithApple$1 authenticatorRepository$authWithApple$13 = authenticatorRepository$authWithApple$1;
                Object obj = authenticatorRepository$authWithApple$13.f11601M;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i = authenticatorRepository$authWithApple$13.f11603O;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    str = "Failed to sign in with Apple. Please try again.";
                    authenticatorRepository$authWithApple$13.f11604d = "Failed to sign in with Apple. Please try again.";
                    authenticatorRepository$authWithApple$13.f11603O = 1;
                    obj = m5044P(C3958zu.f44747d, authenticatorRepository$authWithApple$13);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            AuthenticatorRepository authenticatorRepository8 = (AuthenticatorRepository) authenticatorRepository$authWithApple$13.f11608w;
                            C1711d c1711d7 = (C1711d) authenticatorRepository$authWithApple$13.f11607v;
                            AbstractC3244b.m14748b(obj);
                            authenticatorRepository5 = authenticatorRepository8;
                            c1711d4 = c1711d7;
                            return m5043O0(authenticatorRepository5, c1711d4, (AbstractC1721e) obj, false, 2, null);
                        }
                        if (i != 3) {
                            if (i != 4) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            c1711d5 = (C1711d) authenticatorRepository$authWithApple$13.f11599B;
                            authenticatorRepository6 = (AuthenticatorRepository) authenticatorRepository$authWithApple$13.f11598A;
                            c1711d = (C1711d) authenticatorRepository$authWithApple$13.f11608w;
                            authenticatorRepository2 = (AuthenticatorRepository) authenticatorRepository$authWithApple$13.f11607v;
                            str2 = (String) authenticatorRepository$authWithApple$13.f11604d;
                            try {
                                AbstractC3244b.m14748b(obj);
                                authenticatorRepository = this;
                                try {
                                    m5074k1 = (AbstractC1721e) obj;
                                    c1711d6 = c1711d5;
                                    authenticatorRepository7 = authenticatorRepository6;
                                } catch (Exception e) {
                                    exc = e;
                                    AbstractC2387g.m11503y("#auth: apple sign in error ", exc.getMessage(), KotlinExtensionKt.tag(authenticatorRepository));
                                    m5074k1 = authenticatorRepository.m5074k1(str2, AbstractC1719c.a.f11902c, exc);
                                    c1711d6 = c1711d;
                                    authenticatorRepository7 = authenticatorRepository2;
                                    return m5043O0(authenticatorRepository7, c1711d6, m5074k1, false, 2, null);
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                authenticatorRepository = this;
                                AbstractC2387g.m11503y("#auth: apple sign in error ", exc.getMessage(), KotlinExtensionKt.tag(authenticatorRepository));
                                m5074k1 = authenticatorRepository.m5074k1(str2, AbstractC1719c.a.f11902c, exc);
                                c1711d6 = c1711d;
                                authenticatorRepository7 = authenticatorRepository2;
                                return m5043O0(authenticatorRepository7, c1711d6, m5074k1, false, 2, null);
                            }
                            return m5043O0(authenticatorRepository7, c1711d6, m5074k1, false, 2, null);
                        }
                        i2 = authenticatorRepository$authWithApple$13.f11600L;
                        c1711d2 = (C1711d) authenticatorRepository$authWithApple$13.f11598A;
                        authenticatorRepository4 = (AuthenticatorRepository) authenticatorRepository$authWithApple$13.f11608w;
                        c1711d3 = (C1711d) authenticatorRepository$authWithApple$13.f11607v;
                        AuthenticatorRepository authenticatorRepository9 = (AuthenticatorRepository) authenticatorRepository$authWithApple$13.f11606i;
                        str3 = (String) authenticatorRepository$authWithApple$13.f11604d;
                        try {
                            AbstractC3244b.m14748b(obj);
                            authenticatorRepository = this;
                            authenticatorRepository3 = authenticatorRepository9;
                            authenticatorRepository$authWithApple$12 = authenticatorRepository$authWithApple$13;
                        } catch (Exception e3) {
                            exc = e3;
                            authenticatorRepository = this;
                            c1711d = c1711d3;
                            authenticatorRepository2 = authenticatorRepository9;
                            str2 = str3;
                            AbstractC2387g.m11503y("#auth: apple sign in error ", exc.getMessage(), KotlinExtensionKt.tag(authenticatorRepository));
                            m5074k1 = authenticatorRepository.m5074k1(str2, AbstractC1719c.a.f11902c, exc);
                            c1711d6 = c1711d;
                            authenticatorRepository7 = authenticatorRepository2;
                            return m5043O0(authenticatorRepository7, c1711d6, m5074k1, false, 2, null);
                        }
                        try {
                            n55<?> n55Var = (n55) obj;
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(authenticatorRepository), "#auth: apple sign in result code=" + n55Var.f31929a.f33015v);
                            AbstractC1719c.a aVar = AbstractC1719c.a.f11902c;
                            authenticatorRepository$authWithApple$12.f11604d = str3;
                            authenticatorRepository$authWithApple$12.f11605e = null;
                            authenticatorRepository$authWithApple$12.f11606i = null;
                            authenticatorRepository$authWithApple$12.f11607v = authenticatorRepository3;
                            authenticatorRepository$authWithApple$12.f11608w = c1711d3;
                            authenticatorRepository$authWithApple$12.f11598A = authenticatorRepository4;
                            authenticatorRepository$authWithApple$12.f11599B = c1711d2;
                            authenticatorRepository$authWithApple$12.f11600L = i2;
                            authenticatorRepository$authWithApple$12.f11603O = 4;
                            obj = authenticatorRepository.m5094x0(n55Var, aVar, i2, authenticatorRepository$authWithApple$12);
                        } catch (Exception e4) {
                            exc = e4;
                            authenticatorRepository2 = authenticatorRepository3;
                            c1711d = c1711d3;
                            str2 = str3;
                            AbstractC2387g.m11503y("#auth: apple sign in error ", exc.getMessage(), KotlinExtensionKt.tag(authenticatorRepository));
                            m5074k1 = authenticatorRepository.m5074k1(str2, AbstractC1719c.a.f11902c, exc);
                            c1711d6 = c1711d;
                            authenticatorRepository7 = authenticatorRepository2;
                            return m5043O0(authenticatorRepository7, c1711d6, m5074k1, false, 2, null);
                        }
                        if (obj != coroutineSingletons) {
                            c1711d5 = c1711d2;
                            authenticatorRepository6 = authenticatorRepository4;
                            c1711d = c1711d3;
                            str2 = str3;
                            authenticatorRepository2 = authenticatorRepository3;
                            m5074k1 = (AbstractC1721e) obj;
                            c1711d6 = c1711d5;
                            authenticatorRepository7 = authenticatorRepository6;
                            return m5043O0(authenticatorRepository7, c1711d6, m5074k1, false, 2, null);
                        }
                        return coroutineSingletons;
                    }
                    str = (String) authenticatorRepository$authWithApple$13.f11604d;
                    AbstractC3244b.m14748b(obj);
                }
                String str4 = str;
                C1711d c1711d8 = (C1711d) obj;
                workOs = c1711d8.getWorkOs();
                if (workOs != null) {
                    if (!ew6.m10302a(workOs)) {
                        workOs = null;
                    }
                    if (workOs != null) {
                        AbstractC1719c.a aVar2 = AbstractC1719c.a.f11902c;
                        AuthenticatorRepository$authWithApple$3$1 authenticatorRepository$authWithApple$3$1 = new AuthenticatorRepository$authWithApple$3$1(null);
                        authenticatorRepository$authWithApple$13.f11604d = null;
                        authenticatorRepository$authWithApple$13.f11605e = null;
                        authenticatorRepository$authWithApple$13.f11606i = null;
                        authenticatorRepository$authWithApple$13.f11607v = c1711d8;
                        authenticatorRepository$authWithApple$13.f11608w = this;
                        authenticatorRepository$authWithApple$13.f11603O = 2;
                        Object m5067h1 = m5067h1(aVar2, workOs, str4, authenticatorRepository$authWithApple$3$1, authenticatorRepository$authWithApple$13);
                        if (m5067h1 != coroutineSingletons) {
                            c1711d4 = c1711d8;
                            authenticatorRepository5 = this;
                            obj = m5067h1;
                            return m5043O0(authenticatorRepository5, c1711d4, (AbstractC1721e) obj, false, 2, null);
                        }
                        return coroutineSingletons;
                    }
                }
                authenticatorRepository = this;
                authenticatorRepository.m5114R();
                int i4 = authenticatorRepository.deviceCodeCancelEpoch.get();
                AuthenticationApi authenticationApi = authenticatorRepository.authService;
                authenticatorRepository$authWithApple$13.f11604d = str4;
                authenticatorRepository$authWithApple$13.f11605e = null;
                authenticatorRepository$authWithApple$13.f11606i = authenticatorRepository;
                authenticatorRepository$authWithApple$13.f11607v = c1711d8;
                authenticatorRepository$authWithApple$13.f11608w = authenticatorRepository;
                authenticatorRepository$authWithApple$13.f11598A = c1711d8;
                authenticatorRepository$authWithApple$13.f11600L = i4;
                authenticatorRepository$authWithApple$13.f11603O = 3;
                appleSignIn$default = AuthenticationApi.appleSignIn$default(authenticationApi, null, null, "android", authenticatorRepository$authWithApple$13, 3, null);
                authenticatorRepository$authWithApple$12 = authenticatorRepository$authWithApple$13;
                if (appleSignIn$default != coroutineSingletons) {
                    str3 = str4;
                    c1711d2 = c1711d8;
                    c1711d3 = c1711d2;
                    obj = appleSignIn$default;
                    authenticatorRepository3 = authenticatorRepository;
                    authenticatorRepository4 = authenticatorRepository3;
                    i2 = i4;
                    n55<?> n55Var2 = (n55) obj;
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(authenticatorRepository), "#auth: apple sign in result code=" + n55Var2.f31929a.f33015v);
                    AbstractC1719c.a aVar3 = AbstractC1719c.a.f11902c;
                    authenticatorRepository$authWithApple$12.f11604d = str3;
                    authenticatorRepository$authWithApple$12.f11605e = null;
                    authenticatorRepository$authWithApple$12.f11606i = null;
                    authenticatorRepository$authWithApple$12.f11607v = authenticatorRepository3;
                    authenticatorRepository$authWithApple$12.f11608w = c1711d3;
                    authenticatorRepository$authWithApple$12.f11598A = authenticatorRepository4;
                    authenticatorRepository$authWithApple$12.f11599B = c1711d2;
                    authenticatorRepository$authWithApple$12.f11600L = i2;
                    authenticatorRepository$authWithApple$12.f11603O = 4;
                    obj = authenticatorRepository.m5094x0(n55Var2, aVar3, i2, authenticatorRepository$authWithApple$12);
                    if (obj != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
        }
        authenticatorRepository$authWithApple$1 = new AuthenticatorRepository$authWithApple$1(this, nv0Var);
        AuthenticatorRepository$authWithApple$1 authenticatorRepository$authWithApple$132 = authenticatorRepository$authWithApple$1;
        Object obj2 = authenticatorRepository$authWithApple$132.f11601M;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = authenticatorRepository$authWithApple$132.f11603O;
        if (i != 0) {
        }
        String str42 = str;
        C1711d c1711d82 = (C1711d) obj2;
        workOs = c1711d82.getWorkOs();
        if (workOs != null) {
        }
        authenticatorRepository = this;
        authenticatorRepository.m5114R();
        int i42 = authenticatorRepository.deviceCodeCancelEpoch.get();
        AuthenticationApi authenticationApi2 = authenticatorRepository.authService;
        authenticatorRepository$authWithApple$132.f11604d = str42;
        authenticatorRepository$authWithApple$132.f11605e = null;
        authenticatorRepository$authWithApple$132.f11606i = authenticatorRepository;
        authenticatorRepository$authWithApple$132.f11607v = c1711d82;
        authenticatorRepository$authWithApple$132.f11608w = authenticatorRepository;
        authenticatorRepository$authWithApple$132.f11598A = c1711d82;
        authenticatorRepository$authWithApple$132.f11600L = i42;
        authenticatorRepository$authWithApple$132.f11603O = 3;
        appleSignIn$default = AuthenticationApi.appleSignIn$default(authenticationApi2, null, null, "android", authenticatorRepository$authWithApple$132, 3, null);
        authenticatorRepository$authWithApple$12 = authenticatorRepository$authWithApple$132;
        if (appleSignIn$default != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|1|(2:3|(13:5|6|7|(1:(1:(1:(1:(10:13|14|15|16|17|18|19|20|21|22)(2:31|32))(8:33|34|35|36|37|38|(7:41|17|18|19|20|21|22)|40))(3:49|50|51))(1:52))(1:72)|53|54|(3:56|(1:58)|(3:60|(3:62|50|51)|40))|63|64|65|66|(4:68|37|38|(0))|40))|74|6|7|(0)(0)|53|54|(0)|63|64|65|66|(0)|40|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0179, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x017a, code lost:
    
        r4 = r5;
        r2 = r15;
        r15 = r0;
        r3 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00ba, code lost:
    
        if (r15 == r1) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5108K(nv0<? super AbstractC1721e> nv0Var) {
        AuthenticatorRepository$authWithGoogle$1 authenticatorRepository$authWithGoogle$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        String str;
        dw6 workOs;
        AuthenticatorRepository authenticatorRepository;
        String str2;
        C1711d c1711d;
        Exception exc;
        AuthenticatorRepository authenticatorRepository2;
        Object googleSignIn$default;
        AuthenticatorRepository$authWithGoogle$1 authenticatorRepository$authWithGoogle$12;
        String str3;
        C1711d c1711d2;
        C1711d c1711d3;
        AuthenticatorRepository authenticatorRepository3;
        AuthenticatorRepository authenticatorRepository4;
        int i2;
        C1711d c1711d4;
        AuthenticatorRepository authenticatorRepository5;
        C1711d c1711d5;
        AuthenticatorRepository authenticatorRepository6;
        AbstractC1721e m5074k1;
        C1711d c1711d6;
        AuthenticatorRepository authenticatorRepository7;
        if (nv0Var instanceof AuthenticatorRepository$authWithGoogle$1) {
            authenticatorRepository$authWithGoogle$1 = (AuthenticatorRepository$authWithGoogle$1) nv0Var;
            int i3 = authenticatorRepository$authWithGoogle$1.f11616O;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$authWithGoogle$1.f11616O = i3 - Integer.MIN_VALUE;
                AuthenticatorRepository$authWithGoogle$1 authenticatorRepository$authWithGoogle$13 = authenticatorRepository$authWithGoogle$1;
                Object obj = authenticatorRepository$authWithGoogle$13.f11614M;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i = authenticatorRepository$authWithGoogle$13.f11616O;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    str = "Failed to sign in with Google. Please try again.";
                    authenticatorRepository$authWithGoogle$13.f11617d = "Failed to sign in with Google. Please try again.";
                    authenticatorRepository$authWithGoogle$13.f11616O = 1;
                    obj = m5044P(C3958zu.f44745b, authenticatorRepository$authWithGoogle$13);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            AuthenticatorRepository authenticatorRepository8 = (AuthenticatorRepository) authenticatorRepository$authWithGoogle$13.f11621w;
                            C1711d c1711d7 = (C1711d) authenticatorRepository$authWithGoogle$13.f11620v;
                            AbstractC3244b.m14748b(obj);
                            authenticatorRepository5 = authenticatorRepository8;
                            c1711d4 = c1711d7;
                            return m5043O0(authenticatorRepository5, c1711d4, (AbstractC1721e) obj, false, 2, null);
                        }
                        if (i != 3) {
                            if (i != 4) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            c1711d5 = (C1711d) authenticatorRepository$authWithGoogle$13.f11612B;
                            authenticatorRepository6 = (AuthenticatorRepository) authenticatorRepository$authWithGoogle$13.f11611A;
                            c1711d = (C1711d) authenticatorRepository$authWithGoogle$13.f11621w;
                            authenticatorRepository2 = (AuthenticatorRepository) authenticatorRepository$authWithGoogle$13.f11620v;
                            str2 = (String) authenticatorRepository$authWithGoogle$13.f11617d;
                            try {
                                AbstractC3244b.m14748b(obj);
                                authenticatorRepository = this;
                                try {
                                    m5074k1 = (AbstractC1721e) obj;
                                    c1711d6 = c1711d5;
                                    authenticatorRepository7 = authenticatorRepository6;
                                } catch (Exception e) {
                                    exc = e;
                                    AbstractC2387g.m11503y("#auth: google sign in error ", exc.getMessage(), KotlinExtensionKt.tag(authenticatorRepository));
                                    m5074k1 = authenticatorRepository.m5074k1(str2, AbstractC1719c.d.f11904c, exc);
                                    c1711d6 = c1711d;
                                    authenticatorRepository7 = authenticatorRepository2;
                                    return m5043O0(authenticatorRepository7, c1711d6, m5074k1, false, 2, null);
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                authenticatorRepository = this;
                                AbstractC2387g.m11503y("#auth: google sign in error ", exc.getMessage(), KotlinExtensionKt.tag(authenticatorRepository));
                                m5074k1 = authenticatorRepository.m5074k1(str2, AbstractC1719c.d.f11904c, exc);
                                c1711d6 = c1711d;
                                authenticatorRepository7 = authenticatorRepository2;
                                return m5043O0(authenticatorRepository7, c1711d6, m5074k1, false, 2, null);
                            }
                            return m5043O0(authenticatorRepository7, c1711d6, m5074k1, false, 2, null);
                        }
                        i2 = authenticatorRepository$authWithGoogle$13.f11613L;
                        c1711d2 = (C1711d) authenticatorRepository$authWithGoogle$13.f11611A;
                        authenticatorRepository4 = (AuthenticatorRepository) authenticatorRepository$authWithGoogle$13.f11621w;
                        c1711d3 = (C1711d) authenticatorRepository$authWithGoogle$13.f11620v;
                        AuthenticatorRepository authenticatorRepository9 = (AuthenticatorRepository) authenticatorRepository$authWithGoogle$13.f11619i;
                        str3 = (String) authenticatorRepository$authWithGoogle$13.f11617d;
                        try {
                            AbstractC3244b.m14748b(obj);
                            authenticatorRepository = this;
                            authenticatorRepository3 = authenticatorRepository9;
                            authenticatorRepository$authWithGoogle$12 = authenticatorRepository$authWithGoogle$13;
                        } catch (Exception e3) {
                            exc = e3;
                            authenticatorRepository = this;
                            c1711d = c1711d3;
                            authenticatorRepository2 = authenticatorRepository9;
                            str2 = str3;
                            AbstractC2387g.m11503y("#auth: google sign in error ", exc.getMessage(), KotlinExtensionKt.tag(authenticatorRepository));
                            m5074k1 = authenticatorRepository.m5074k1(str2, AbstractC1719c.d.f11904c, exc);
                            c1711d6 = c1711d;
                            authenticatorRepository7 = authenticatorRepository2;
                            return m5043O0(authenticatorRepository7, c1711d6, m5074k1, false, 2, null);
                        }
                        try {
                            n55<?> n55Var = (n55) obj;
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(authenticatorRepository), "#auth: google sign in result code=" + n55Var.f31929a.f33015v);
                            AbstractC1719c.d dVar = AbstractC1719c.d.f11904c;
                            authenticatorRepository$authWithGoogle$12.f11617d = str3;
                            authenticatorRepository$authWithGoogle$12.f11618e = null;
                            authenticatorRepository$authWithGoogle$12.f11619i = null;
                            authenticatorRepository$authWithGoogle$12.f11620v = authenticatorRepository3;
                            authenticatorRepository$authWithGoogle$12.f11621w = c1711d3;
                            authenticatorRepository$authWithGoogle$12.f11611A = authenticatorRepository4;
                            authenticatorRepository$authWithGoogle$12.f11612B = c1711d2;
                            authenticatorRepository$authWithGoogle$12.f11613L = i2;
                            authenticatorRepository$authWithGoogle$12.f11616O = 4;
                            obj = authenticatorRepository.m5094x0(n55Var, dVar, i2, authenticatorRepository$authWithGoogle$12);
                        } catch (Exception e4) {
                            exc = e4;
                            authenticatorRepository2 = authenticatorRepository3;
                            c1711d = c1711d3;
                            str2 = str3;
                            AbstractC2387g.m11503y("#auth: google sign in error ", exc.getMessage(), KotlinExtensionKt.tag(authenticatorRepository));
                            m5074k1 = authenticatorRepository.m5074k1(str2, AbstractC1719c.d.f11904c, exc);
                            c1711d6 = c1711d;
                            authenticatorRepository7 = authenticatorRepository2;
                            return m5043O0(authenticatorRepository7, c1711d6, m5074k1, false, 2, null);
                        }
                        if (obj != coroutineSingletons) {
                            c1711d5 = c1711d2;
                            authenticatorRepository6 = authenticatorRepository4;
                            c1711d = c1711d3;
                            str2 = str3;
                            authenticatorRepository2 = authenticatorRepository3;
                            m5074k1 = (AbstractC1721e) obj;
                            c1711d6 = c1711d5;
                            authenticatorRepository7 = authenticatorRepository6;
                            return m5043O0(authenticatorRepository7, c1711d6, m5074k1, false, 2, null);
                        }
                        return coroutineSingletons;
                    }
                    str = (String) authenticatorRepository$authWithGoogle$13.f11617d;
                    AbstractC3244b.m14748b(obj);
                }
                String str4 = str;
                C1711d c1711d8 = (C1711d) obj;
                workOs = c1711d8.getWorkOs();
                if (workOs != null) {
                    if (!ew6.m10302a(workOs)) {
                        workOs = null;
                    }
                    if (workOs != null) {
                        AbstractC1719c.d dVar2 = AbstractC1719c.d.f11904c;
                        AuthenticatorRepository$authWithGoogle$3$1 authenticatorRepository$authWithGoogle$3$1 = new AuthenticatorRepository$authWithGoogle$3$1(null);
                        authenticatorRepository$authWithGoogle$13.f11617d = null;
                        authenticatorRepository$authWithGoogle$13.f11618e = null;
                        authenticatorRepository$authWithGoogle$13.f11619i = null;
                        authenticatorRepository$authWithGoogle$13.f11620v = c1711d8;
                        authenticatorRepository$authWithGoogle$13.f11621w = this;
                        authenticatorRepository$authWithGoogle$13.f11616O = 2;
                        Object m5067h1 = m5067h1(dVar2, workOs, str4, authenticatorRepository$authWithGoogle$3$1, authenticatorRepository$authWithGoogle$13);
                        if (m5067h1 != coroutineSingletons) {
                            c1711d4 = c1711d8;
                            authenticatorRepository5 = this;
                            obj = m5067h1;
                            return m5043O0(authenticatorRepository5, c1711d4, (AbstractC1721e) obj, false, 2, null);
                        }
                        return coroutineSingletons;
                    }
                }
                authenticatorRepository = this;
                authenticatorRepository.m5114R();
                int i4 = authenticatorRepository.deviceCodeCancelEpoch.get();
                AuthenticationApi authenticationApi = authenticatorRepository.authService;
                authenticatorRepository$authWithGoogle$13.f11617d = str4;
                authenticatorRepository$authWithGoogle$13.f11618e = null;
                authenticatorRepository$authWithGoogle$13.f11619i = authenticatorRepository;
                authenticatorRepository$authWithGoogle$13.f11620v = c1711d8;
                authenticatorRepository$authWithGoogle$13.f11621w = authenticatorRepository;
                authenticatorRepository$authWithGoogle$13.f11611A = c1711d8;
                authenticatorRepository$authWithGoogle$13.f11613L = i4;
                authenticatorRepository$authWithGoogle$13.f11616O = 3;
                googleSignIn$default = AuthenticationApi.googleSignIn$default(authenticationApi, null, null, "android", authenticatorRepository$authWithGoogle$13, 3, null);
                authenticatorRepository$authWithGoogle$12 = authenticatorRepository$authWithGoogle$13;
                if (googleSignIn$default != coroutineSingletons) {
                    str3 = str4;
                    c1711d2 = c1711d8;
                    c1711d3 = c1711d2;
                    obj = googleSignIn$default;
                    authenticatorRepository3 = authenticatorRepository;
                    authenticatorRepository4 = authenticatorRepository3;
                    i2 = i4;
                    n55<?> n55Var2 = (n55) obj;
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(authenticatorRepository), "#auth: google sign in result code=" + n55Var2.f31929a.f33015v);
                    AbstractC1719c.d dVar3 = AbstractC1719c.d.f11904c;
                    authenticatorRepository$authWithGoogle$12.f11617d = str3;
                    authenticatorRepository$authWithGoogle$12.f11618e = null;
                    authenticatorRepository$authWithGoogle$12.f11619i = null;
                    authenticatorRepository$authWithGoogle$12.f11620v = authenticatorRepository3;
                    authenticatorRepository$authWithGoogle$12.f11621w = c1711d3;
                    authenticatorRepository$authWithGoogle$12.f11611A = authenticatorRepository4;
                    authenticatorRepository$authWithGoogle$12.f11612B = c1711d2;
                    authenticatorRepository$authWithGoogle$12.f11613L = i2;
                    authenticatorRepository$authWithGoogle$12.f11616O = 4;
                    obj = authenticatorRepository.m5094x0(n55Var2, dVar3, i2, authenticatorRepository$authWithGoogle$12);
                    if (obj != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
        }
        authenticatorRepository$authWithGoogle$1 = new AuthenticatorRepository$authWithGoogle$1(this, nv0Var);
        AuthenticatorRepository$authWithGoogle$1 authenticatorRepository$authWithGoogle$132 = authenticatorRepository$authWithGoogle$1;
        Object obj2 = authenticatorRepository$authWithGoogle$132.f11614M;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = authenticatorRepository$authWithGoogle$132.f11616O;
        if (i != 0) {
        }
        String str42 = str;
        C1711d c1711d82 = (C1711d) obj2;
        workOs = c1711d82.getWorkOs();
        if (workOs != null) {
        }
        authenticatorRepository = this;
        authenticatorRepository.m5114R();
        int i42 = authenticatorRepository.deviceCodeCancelEpoch.get();
        AuthenticationApi authenticationApi2 = authenticatorRepository.authService;
        authenticatorRepository$authWithGoogle$132.f11617d = str42;
        authenticatorRepository$authWithGoogle$132.f11618e = null;
        authenticatorRepository$authWithGoogle$132.f11619i = authenticatorRepository;
        authenticatorRepository$authWithGoogle$132.f11620v = c1711d82;
        authenticatorRepository$authWithGoogle$132.f11621w = authenticatorRepository;
        authenticatorRepository$authWithGoogle$132.f11611A = c1711d82;
        authenticatorRepository$authWithGoogle$132.f11613L = i42;
        authenticatorRepository$authWithGoogle$132.f11616O = 3;
        googleSignIn$default = AuthenticationApi.googleSignIn$default(authenticationApi2, null, null, "android", authenticatorRepository$authWithGoogle$132, 3, null);
        authenticatorRepository$authWithGoogle$12 = authenticatorRepository$authWithGoogle$132;
        if (googleSignIn$default != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|1|(2:3|(13:5|6|7|(1:(1:(4:(1:(8:13|14|15|16|17|18|19|20)(2:29|30))(8:31|32|33|34|35|36|(5:39|17|18|19|20)|38)|25|19|20)(3:46|47|48))(1:49))(1:71)|50|51|(3:53|(1:61)|(3:58|(3:60|47|48)|38))|62|63|64|65|(4:67|35|36|(0))|38))|73|6|7|(0)(0)|50|51|(0)|62|63|64|65|(0)|38|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0150, code lost:
    
        r2 = r13;
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x009c, code lost:
    
        if (r14 == r1) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5109L(nv0<? super AbstractC1721e> nv0Var) {
        AuthenticatorRepository$authWithMicrosoft$1 authenticatorRepository$authWithMicrosoft$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        String str;
        dw6 workOs;
        AuthenticatorRepository authenticatorRepository;
        String str2;
        String str3;
        C1711d c1711d;
        Object microsoftSignIn$default;
        AuthenticatorRepository$authWithMicrosoft$1 authenticatorRepository$authWithMicrosoft$12;
        C1711d c1711d2;
        int i2;
        C1711d c1711d3;
        AuthenticatorRepository authenticatorRepository2;
        Exception exc;
        AbstractC1721e m5074k1;
        if (nv0Var instanceof AuthenticatorRepository$authWithMicrosoft$1) {
            authenticatorRepository$authWithMicrosoft$1 = (AuthenticatorRepository$authWithMicrosoft$1) nv0Var;
            int i3 = authenticatorRepository$authWithMicrosoft$1.f11627M;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$authWithMicrosoft$1.f11627M = i3 - Integer.MIN_VALUE;
                AuthenticatorRepository$authWithMicrosoft$1 authenticatorRepository$authWithMicrosoft$13 = authenticatorRepository$authWithMicrosoft$1;
                Object obj = authenticatorRepository$authWithMicrosoft$13.f11625B;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i = authenticatorRepository$authWithMicrosoft$13.f11627M;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    str = "Failed to sign in with Microsoft. Please try again.";
                    authenticatorRepository$authWithMicrosoft$13.f11628d = "Failed to sign in with Microsoft. Please try again.";
                    authenticatorRepository$authWithMicrosoft$13.f11627M = 1;
                    obj = m5044P(C3958zu.f44746c, authenticatorRepository$authWithMicrosoft$13);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            AuthenticatorRepository authenticatorRepository3 = (AuthenticatorRepository) authenticatorRepository$authWithMicrosoft$13.f11632w;
                            C1711d c1711d4 = (C1711d) authenticatorRepository$authWithMicrosoft$13.f11631v;
                            AbstractC3244b.m14748b(obj);
                            authenticatorRepository2 = authenticatorRepository3;
                            c1711d3 = c1711d4;
                            return m5043O0(authenticatorRepository2, c1711d3, (AbstractC1721e) obj, false, 2, null);
                        }
                        if (i != 3) {
                            if (i != 4) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            c1711d = (C1711d) authenticatorRepository$authWithMicrosoft$13.f11629e;
                            str3 = (String) authenticatorRepository$authWithMicrosoft$13.f11628d;
                            try {
                                AbstractC3244b.m14748b(obj);
                                authenticatorRepository = this;
                                try {
                                    m5074k1 = (AbstractC1721e) obj;
                                } catch (Exception e) {
                                    e = e;
                                    exc = e;
                                    AbstractC2387g.m11503y("#auth: microsoft sign in error ", exc.getMessage(), KotlinExtensionKt.tag(authenticatorRepository));
                                    m5074k1 = authenticatorRepository.m5074k1(str3, AbstractC1719c.e.f11905c, exc);
                                    return authenticatorRepository.m5042N0(c1711d, m5074k1, false);
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                authenticatorRepository = this;
                            }
                            return authenticatorRepository.m5042N0(c1711d, m5074k1, false);
                        }
                        i2 = authenticatorRepository$authWithMicrosoft$13.f11624A;
                        c1711d2 = (C1711d) authenticatorRepository$authWithMicrosoft$13.f11629e;
                        String str4 = (String) authenticatorRepository$authWithMicrosoft$13.f11628d;
                        try {
                            AbstractC3244b.m14748b(obj);
                            authenticatorRepository = this;
                            str2 = str4;
                            authenticatorRepository$authWithMicrosoft$12 = authenticatorRepository$authWithMicrosoft$13;
                            try {
                                n55<?> n55Var = (n55) obj;
                                FlowLoggerKt.logd(KotlinExtensionKt.tag(authenticatorRepository), "#auth: microsoft sign in result code=" + n55Var.f31929a.f33015v);
                                AbstractC1719c.e eVar = AbstractC1719c.e.f11905c;
                                authenticatorRepository$authWithMicrosoft$12.f11628d = str2;
                                authenticatorRepository$authWithMicrosoft$12.f11629e = c1711d2;
                                authenticatorRepository$authWithMicrosoft$12.f11630i = null;
                                authenticatorRepository$authWithMicrosoft$12.f11624A = i2;
                                authenticatorRepository$authWithMicrosoft$12.f11627M = 4;
                                obj = authenticatorRepository.m5094x0(n55Var, eVar, i2, authenticatorRepository$authWithMicrosoft$12);
                            } catch (Exception e3) {
                                exc = e3;
                                str3 = str2;
                                c1711d = c1711d2;
                            }
                        } catch (Exception e4) {
                            exc = e4;
                            authenticatorRepository = this;
                            c1711d = c1711d2;
                            str3 = str4;
                        }
                        if (obj != coroutineSingletons) {
                            str3 = str2;
                            c1711d = c1711d2;
                            m5074k1 = (AbstractC1721e) obj;
                            return authenticatorRepository.m5042N0(c1711d, m5074k1, false);
                        }
                        return coroutineSingletons;
                        AbstractC2387g.m11503y("#auth: microsoft sign in error ", exc.getMessage(), KotlinExtensionKt.tag(authenticatorRepository));
                        m5074k1 = authenticatorRepository.m5074k1(str3, AbstractC1719c.e.f11905c, exc);
                        return authenticatorRepository.m5042N0(c1711d, m5074k1, false);
                    }
                    str = (String) authenticatorRepository$authWithMicrosoft$13.f11628d;
                    AbstractC3244b.m14748b(obj);
                }
                String str5 = str;
                C1711d c1711d5 = (C1711d) obj;
                workOs = c1711d5.getWorkOs();
                if (workOs != null) {
                    if (!ew6.m10302a(workOs) || !((AnalyticsInteractor) ((te1) this.analyticsInteractor).get()).isMicrosoftWorkosPrimaryEnabled()) {
                        workOs = null;
                    }
                    if (workOs != null) {
                        AbstractC1719c.e eVar2 = AbstractC1719c.e.f11905c;
                        AuthenticatorRepository$authWithMicrosoft$3$1 authenticatorRepository$authWithMicrosoft$3$1 = new AuthenticatorRepository$authWithMicrosoft$3$1(null);
                        authenticatorRepository$authWithMicrosoft$13.f11628d = null;
                        authenticatorRepository$authWithMicrosoft$13.f11629e = null;
                        authenticatorRepository$authWithMicrosoft$13.f11630i = null;
                        authenticatorRepository$authWithMicrosoft$13.f11631v = c1711d5;
                        authenticatorRepository$authWithMicrosoft$13.f11632w = this;
                        authenticatorRepository$authWithMicrosoft$13.f11627M = 2;
                        Object m5067h1 = m5067h1(eVar2, workOs, str5, authenticatorRepository$authWithMicrosoft$3$1, authenticatorRepository$authWithMicrosoft$13);
                        if (m5067h1 != coroutineSingletons) {
                            c1711d3 = c1711d5;
                            authenticatorRepository2 = this;
                            obj = m5067h1;
                            return m5043O0(authenticatorRepository2, c1711d3, (AbstractC1721e) obj, false, 2, null);
                        }
                        return coroutineSingletons;
                    }
                }
                authenticatorRepository = this;
                str2 = str5;
                authenticatorRepository.m5114R();
                int i4 = authenticatorRepository.deviceCodeCancelEpoch.get();
                AuthenticationApi authenticationApi = authenticatorRepository.authService;
                authenticatorRepository$authWithMicrosoft$13.f11628d = str2;
                authenticatorRepository$authWithMicrosoft$13.f11629e = c1711d5;
                authenticatorRepository$authWithMicrosoft$13.f11624A = i4;
                authenticatorRepository$authWithMicrosoft$13.f11627M = 3;
                microsoftSignIn$default = AuthenticationApi.microsoftSignIn$default(authenticationApi, null, null, "android", authenticatorRepository$authWithMicrosoft$13, 3, null);
                authenticatorRepository$authWithMicrosoft$12 = authenticatorRepository$authWithMicrosoft$13;
                if (microsoftSignIn$default != coroutineSingletons) {
                    c1711d2 = c1711d5;
                    obj = microsoftSignIn$default;
                    i2 = i4;
                    n55<?> n55Var2 = (n55) obj;
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(authenticatorRepository), "#auth: microsoft sign in result code=" + n55Var2.f31929a.f33015v);
                    AbstractC1719c.e eVar3 = AbstractC1719c.e.f11905c;
                    authenticatorRepository$authWithMicrosoft$12.f11628d = str2;
                    authenticatorRepository$authWithMicrosoft$12.f11629e = c1711d2;
                    authenticatorRepository$authWithMicrosoft$12.f11630i = null;
                    authenticatorRepository$authWithMicrosoft$12.f11624A = i2;
                    authenticatorRepository$authWithMicrosoft$12.f11627M = 4;
                    obj = authenticatorRepository.m5094x0(n55Var2, eVar3, i2, authenticatorRepository$authWithMicrosoft$12);
                    if (obj != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
        }
        authenticatorRepository$authWithMicrosoft$1 = new AuthenticatorRepository$authWithMicrosoft$1(this, nv0Var);
        AuthenticatorRepository$authWithMicrosoft$1 authenticatorRepository$authWithMicrosoft$132 = authenticatorRepository$authWithMicrosoft$1;
        Object obj2 = authenticatorRepository$authWithMicrosoft$132.f11625B;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = authenticatorRepository$authWithMicrosoft$132.f11627M;
        if (i != 0) {
        }
        String str52 = str;
        C1711d c1711d52 = (C1711d) obj2;
        workOs = c1711d52.getWorkOs();
        if (workOs != null) {
        }
        authenticatorRepository = this;
        str2 = str52;
        authenticatorRepository.m5114R();
        int i42 = authenticatorRepository.deviceCodeCancelEpoch.get();
        AuthenticationApi authenticationApi2 = authenticatorRepository.authService;
        authenticatorRepository$authWithMicrosoft$132.f11628d = str2;
        authenticatorRepository$authWithMicrosoft$132.f11629e = c1711d52;
        authenticatorRepository$authWithMicrosoft$132.f11624A = i42;
        authenticatorRepository$authWithMicrosoft$132.f11627M = 3;
        microsoftSignIn$default = AuthenticationApi.microsoftSignIn$default(authenticationApi2, null, null, "android", authenticatorRepository$authWithMicrosoft$132, 3, null);
        authenticatorRepository$authWithMicrosoft$12 = authenticatorRepository$authWithMicrosoft$132;
        if (microsoftSignIn$default != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|1|(2:3|(11:5|6|7|(1:(1:(1:(1:(8:13|14|15|16|17|18|19|20)(2:26|27))(6:28|29|30|31|(6:34|16|17|18|19|20)|33))(3:38|39|40))(1:41))(1:59)|42|(3:44|(1:46)|(3:48|(3:50|39|40)|33))|51|52|53|(3:55|31|(0))|33))|61|6|7|(0)(0)|42|(0)|51|52|53|(0)|33|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x017a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x017b, code lost:
    
        r11 = r1;
        r7 = r3;
        r4 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00cc, code lost:
    
        if (r9 == r7) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5110M(String str, nv0<? super AbstractC1721e> nv0Var) {
        AuthenticatorRepository$authWithSso$1 authenticatorRepository$authWithSso$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i;
        String str2;
        String str3;
        Object m5044P;
        C1711d c1711d;
        dw6 workOs;
        AuthenticatorRepository authenticatorRepository;
        String str4;
        C1711d c1711d2;
        String str5;
        int i2;
        C1711d c1711d3;
        AuthenticatorRepository authenticatorRepository2;
        C1711d c1711d4;
        C1711d c1711d5;
        AuthenticatorRepository authenticatorRepository3;
        AuthenticatorRepository authenticatorRepository4;
        AbstractC1721e m5074k1;
        C1711d c1711d6;
        AuthenticatorRepository authenticatorRepository5;
        AuthenticatorRepository authenticatorRepository6 = this;
        if (nv0Var instanceof AuthenticatorRepository$authWithSso$1) {
            authenticatorRepository$authWithSso$1 = (AuthenticatorRepository$authWithSso$1) nv0Var;
            int i3 = authenticatorRepository$authWithSso$1.f11641P;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$authWithSso$1.f11641P = i3 - Integer.MIN_VALUE;
                AuthenticatorRepository$authWithSso$1 authenticatorRepository$authWithSso$12 = authenticatorRepository$authWithSso$1;
                obj = authenticatorRepository$authWithSso$12.f11639N;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i = authenticatorRepository$authWithSso$12.f11641P;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    str2 = str;
                    authenticatorRepository$authWithSso$12.f11642d = str2;
                    str3 = "Failed to sign in with SSO. Please try again.";
                    authenticatorRepository$authWithSso$12.f11643e = "Failed to sign in with SSO. Please try again.";
                    authenticatorRepository$authWithSso$12.f11641P = 1;
                    m5044P = authenticatorRepository6.m5044P(C3958zu.f44748e, authenticatorRepository$authWithSso$12);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            authenticatorRepository6 = (AuthenticatorRepository) authenticatorRepository$authWithSso$12.f11635A;
                            c1711d4 = (C1711d) authenticatorRepository$authWithSso$12.f11646w;
                            AbstractC3244b.m14748b(obj);
                            return m5043O0(authenticatorRepository6, c1711d4, (AbstractC1721e) obj, false, 2, null);
                        }
                        if (i != 3) {
                            if (i != 4) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            c1711d5 = (C1711d) authenticatorRepository$authWithSso$12.f11637L;
                            authenticatorRepository3 = (AuthenticatorRepository) authenticatorRepository$authWithSso$12.f11636B;
                            c1711d2 = (C1711d) authenticatorRepository$authWithSso$12.f11635A;
                            authenticatorRepository4 = (AuthenticatorRepository) authenticatorRepository$authWithSso$12.f11646w;
                            str4 = (String) authenticatorRepository$authWithSso$12.f11643e;
                            try {
                                AbstractC3244b.m14748b(obj);
                                m5074k1 = (AbstractC1721e) obj;
                                c1711d6 = c1711d5;
                                authenticatorRepository5 = authenticatorRepository3;
                            } catch (Exception e) {
                                e = e;
                                authenticatorRepository = authenticatorRepository4;
                                AbstractC2387g.m11503y("#auth: sso sign in error ", e.getMessage(), KotlinExtensionKt.tag(authenticatorRepository6));
                                m5074k1 = authenticatorRepository6.m5074k1(str4, AbstractC1719c.f.f11906c, e);
                                c1711d6 = c1711d2;
                                authenticatorRepository5 = authenticatorRepository;
                                return m5043O0(authenticatorRepository5, c1711d6, m5074k1, false, 2, null);
                            }
                            return m5043O0(authenticatorRepository5, c1711d6, m5074k1, false, 2, null);
                        }
                        i2 = authenticatorRepository$authWithSso$12.f11638M;
                        c1711d3 = (C1711d) authenticatorRepository$authWithSso$12.f11636B;
                        authenticatorRepository2 = (AuthenticatorRepository) authenticatorRepository$authWithSso$12.f11635A;
                        c1711d = (C1711d) authenticatorRepository$authWithSso$12.f11646w;
                        authenticatorRepository = (AuthenticatorRepository) authenticatorRepository$authWithSso$12.f11645v;
                        str5 = (String) authenticatorRepository$authWithSso$12.f11643e;
                        try {
                            AbstractC3244b.m14748b(obj);
                            n55<?> n55Var = (n55) obj;
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(authenticatorRepository6), "#auth: sso sign in result code=" + n55Var.f31929a.f33015v);
                            AbstractC1719c.f fVar = AbstractC1719c.f.f11906c;
                            authenticatorRepository$authWithSso$12.f11642d = null;
                            authenticatorRepository$authWithSso$12.f11643e = str5;
                            authenticatorRepository$authWithSso$12.f11644i = null;
                            authenticatorRepository$authWithSso$12.f11645v = null;
                            authenticatorRepository$authWithSso$12.f11646w = authenticatorRepository;
                            authenticatorRepository$authWithSso$12.f11635A = c1711d;
                            authenticatorRepository$authWithSso$12.f11636B = authenticatorRepository2;
                            authenticatorRepository$authWithSso$12.f11637L = c1711d3;
                            authenticatorRepository$authWithSso$12.f11638M = i2;
                            authenticatorRepository$authWithSso$12.f11641P = 4;
                            obj = authenticatorRepository6.m5094x0(n55Var, fVar, i2, authenticatorRepository$authWithSso$12);
                        } catch (Exception e2) {
                            e = e2;
                            c1711d2 = c1711d;
                            str4 = str5;
                            AbstractC2387g.m11503y("#auth: sso sign in error ", e.getMessage(), KotlinExtensionKt.tag(authenticatorRepository6));
                            m5074k1 = authenticatorRepository6.m5074k1(str4, AbstractC1719c.f.f11906c, e);
                            c1711d6 = c1711d2;
                            authenticatorRepository5 = authenticatorRepository;
                            return m5043O0(authenticatorRepository5, c1711d6, m5074k1, false, 2, null);
                        }
                        if (obj != coroutineSingletons) {
                            c1711d5 = c1711d3;
                            authenticatorRepository3 = authenticatorRepository2;
                            c1711d2 = c1711d;
                            authenticatorRepository4 = authenticatorRepository;
                            str4 = str5;
                            m5074k1 = (AbstractC1721e) obj;
                            c1711d6 = c1711d5;
                            authenticatorRepository5 = authenticatorRepository3;
                            return m5043O0(authenticatorRepository5, c1711d6, m5074k1, false, 2, null);
                        }
                        return coroutineSingletons;
                    }
                    str3 = (String) authenticatorRepository$authWithSso$12.f11643e;
                    String str6 = (String) authenticatorRepository$authWithSso$12.f11642d;
                    AbstractC3244b.m14748b(obj);
                    m5044P = obj;
                    str2 = str6;
                }
                c1711d = (C1711d) m5044P;
                workOs = c1711d.getWorkOs();
                if (workOs != null) {
                    if (!ew6.m10302a(workOs)) {
                        workOs = null;
                    }
                    if (workOs != null) {
                        AbstractC1719c.f fVar2 = AbstractC1719c.f.f11906c;
                        AuthenticatorRepository$authWithSso$3$1 authenticatorRepository$authWithSso$3$1 = new AuthenticatorRepository$authWithSso$3$1(str2, null);
                        authenticatorRepository$authWithSso$12.f11642d = null;
                        authenticatorRepository$authWithSso$12.f11643e = null;
                        authenticatorRepository$authWithSso$12.f11644i = null;
                        authenticatorRepository$authWithSso$12.f11645v = null;
                        authenticatorRepository$authWithSso$12.f11646w = c1711d;
                        authenticatorRepository$authWithSso$12.f11635A = authenticatorRepository6;
                        authenticatorRepository$authWithSso$12.f11641P = 2;
                        obj = authenticatorRepository6.m5067h1(fVar2, workOs, str3, authenticatorRepository$authWithSso$3$1, authenticatorRepository$authWithSso$12);
                        if (obj != coroutineSingletons) {
                            c1711d4 = c1711d;
                            return m5043O0(authenticatorRepository6, c1711d4, (AbstractC1721e) obj, false, 2, null);
                        }
                        return coroutineSingletons;
                    }
                }
                authenticatorRepository6.m5114R();
                int i4 = authenticatorRepository6.deviceCodeCancelEpoch.get();
                xs5 xs5Var = authenticatorRepository6.ssoSignInService;
                authenticatorRepository$authWithSso$12.f11642d = null;
                authenticatorRepository$authWithSso$12.f11643e = str3;
                authenticatorRepository$authWithSso$12.f11644i = null;
                authenticatorRepository$authWithSso$12.f11645v = authenticatorRepository6;
                authenticatorRepository$authWithSso$12.f11646w = c1711d;
                authenticatorRepository$authWithSso$12.f11635A = authenticatorRepository6;
                authenticatorRepository$authWithSso$12.f11636B = c1711d;
                authenticatorRepository$authWithSso$12.f11638M = i4;
                authenticatorRepository$authWithSso$12.f11641P = 3;
                obj = xs5Var.m21015a(str2, false, "android", authenticatorRepository$authWithSso$12);
                if (obj != coroutineSingletons) {
                    authenticatorRepository = authenticatorRepository6;
                    str5 = str3;
                    i2 = i4;
                    c1711d3 = c1711d;
                    authenticatorRepository2 = authenticatorRepository;
                    n55<?> n55Var2 = (n55) obj;
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(authenticatorRepository6), "#auth: sso sign in result code=" + n55Var2.f31929a.f33015v);
                    AbstractC1719c.f fVar3 = AbstractC1719c.f.f11906c;
                    authenticatorRepository$authWithSso$12.f11642d = null;
                    authenticatorRepository$authWithSso$12.f11643e = str5;
                    authenticatorRepository$authWithSso$12.f11644i = null;
                    authenticatorRepository$authWithSso$12.f11645v = null;
                    authenticatorRepository$authWithSso$12.f11646w = authenticatorRepository;
                    authenticatorRepository$authWithSso$12.f11635A = c1711d;
                    authenticatorRepository$authWithSso$12.f11636B = authenticatorRepository2;
                    authenticatorRepository$authWithSso$12.f11637L = c1711d3;
                    authenticatorRepository$authWithSso$12.f11638M = i2;
                    authenticatorRepository$authWithSso$12.f11641P = 4;
                    obj = authenticatorRepository6.m5094x0(n55Var2, fVar3, i2, authenticatorRepository$authWithSso$12);
                    if (obj != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
        }
        authenticatorRepository$authWithSso$1 = new AuthenticatorRepository$authWithSso$1(authenticatorRepository6, nv0Var);
        AuthenticatorRepository$authWithSso$1 authenticatorRepository$authWithSso$122 = authenticatorRepository$authWithSso$1;
        obj = authenticatorRepository$authWithSso$122.f11639N;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = authenticatorRepository$authWithSso$122.f11641P;
        if (i != 0) {
        }
        c1711d = (C1711d) m5044P;
        workOs = c1711d.getWorkOs();
        if (workOs != null) {
        }
        authenticatorRepository6.m5114R();
        int i42 = authenticatorRepository6.deviceCodeCancelEpoch.get();
        xs5 xs5Var2 = authenticatorRepository6.ssoSignInService;
        authenticatorRepository$authWithSso$122.f11642d = null;
        authenticatorRepository$authWithSso$122.f11643e = str3;
        authenticatorRepository$authWithSso$122.f11644i = null;
        authenticatorRepository$authWithSso$122.f11645v = authenticatorRepository6;
        authenticatorRepository$authWithSso$122.f11646w = c1711d;
        authenticatorRepository$authWithSso$122.f11635A = authenticatorRepository6;
        authenticatorRepository$authWithSso$122.f11636B = c1711d;
        authenticatorRepository$authWithSso$122.f11638M = i42;
        authenticatorRepository$authWithSso$122.f11641P = 3;
        obj = xs5Var2.m21015a(str2, false, "android", authenticatorRepository$authWithSso$122);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    /* renamed from: N */
    public final y54 m5111N() {
        y54 m5053Z = m5053Z();
        m5053Z.m21169a(this.authInterceptor);
        return m5053Z;
    }

    /* renamed from: O */
    public final Object m5112O(nv0<? super Unit> nv0Var) {
        Object m5491A0 = this.session.m5491A0(nv0Var);
        return m5491A0 == CoroutineSingletons.f27361d ? m5491A0 : Unit.f27308a;
    }

    /* renamed from: Q0 */
    public final Object m5113Q0(String str, SessionEndReason sessionEndReason, nv0<? super InterfaceC1730n> nv0Var) {
        return this.session.m5493D1(str, sessionEndReason, nv0Var);
    }

    /* renamed from: R */
    public final void m5114R() {
        this.deviceCodeCancelEpoch.incrementAndGet();
        Job andSet = this.deviceCodePoll.getAndSet(null);
        if (andSet != null) {
            andSet.mo15328e(null);
        }
        this.authKitSignInGate.m14389f();
        this.nativeSignInGate.m18845h();
        this._authErrorLink.setValue(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005c A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:11:0x0031, B:12:0x0054, B:14:0x005c, B:17:0x0068, B:20:0x0085, B:26:0x0040), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:11:0x0031, B:12:0x0054, B:14:0x005c, B:17:0x0068, B:20:0x0085, B:26:0x0040), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* renamed from: T0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5115T0(String str, nv0<? super AbstractC1728l> nv0Var) {
        AuthenticatorRepository$requestPasswordReset$1 authenticatorRepository$requestPasswordReset$1;
        int i;
        o55 o55Var;
        try {
            if (nv0Var instanceof AuthenticatorRepository$requestPasswordReset$1) {
                authenticatorRepository$requestPasswordReset$1 = (AuthenticatorRepository$requestPasswordReset$1) nv0Var;
                int i2 = authenticatorRepository$requestPasswordReset$1.f11721w;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    authenticatorRepository$requestPasswordReset$1.f11721w = i2 - Integer.MIN_VALUE;
                    Object obj = authenticatorRepository$requestPasswordReset$1.f11719i;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = authenticatorRepository$requestPasswordReset$1.f11721w;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        RequestResetPasswordRequest requestResetPasswordRequest = new RequestResetPasswordRequest(str);
                        EmailAuthenticationApi emailAuthenticationApi = this.emailAuthService;
                        authenticatorRepository$requestPasswordReset$1.f11717d = null;
                        authenticatorRepository$requestPasswordReset$1.f11718e = null;
                        authenticatorRepository$requestPasswordReset$1.f11721w = 1;
                        obj = emailAuthenticationApi.requestResetPassword(requestResetPasswordRequest, authenticatorRepository$requestPasswordReset$1);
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
                    o55Var = ((n55) obj).f31929a;
                    if (!o55Var.f33011U) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: password reset email sent");
                        return AbstractC1728l.b.f11947a;
                    }
                    int i3 = o55Var.f33015v;
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: password reset failed with code " + i3, (Throwable) null, 4, (Object) null);
                    return new AbstractC1728l.a(i3 == f11513a0 ? "Too many reset attempts. Please wait a few minutes and try again." : "Failed to send reset email. Please try again.");
                }
            }
            if (i != 0) {
            }
            o55Var = ((n55) obj).f31929a;
            if (!o55Var.f33011U) {
            }
        } catch (Exception e) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: password reset error ", e.getMessage()), (Throwable) null, 4, (Object) null);
            return new AbstractC1728l.a("Failed to send reset email. Please try again.");
        }
        authenticatorRepository$requestPasswordReset$1 = new AuthenticatorRepository$requestPasswordReset$1(this, nv0Var);
        Object obj2 = authenticatorRepository$requestPasswordReset$1.f11719i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$requestPasswordReset$1.f11721w;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:11:0x002a, B:12:0x0046, B:14:0x004e, B:16:0x0054, B:18:0x005a, B:21:0x005d, B:23:0x0060, B:28:0x0039), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060 A[Catch: Exception -> 0x002e, TRY_LEAVE, TryCatch #0 {Exception -> 0x002e, blocks: (B:11:0x002a, B:12:0x0046, B:14:0x004e, B:16:0x0054, B:18:0x005a, B:21:0x005d, B:23:0x0060, B:28:0x0039), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5116U(String str, nv0<? super AbstractC1725i> nv0Var) {
        AuthenticatorRepository$checkEmailVerificationStatus$1 authenticatorRepository$checkEmailVerificationStatus$1;
        int i;
        n55 n55Var;
        try {
            if (nv0Var instanceof AuthenticatorRepository$checkEmailVerificationStatus$1) {
                authenticatorRepository$checkEmailVerificationStatus$1 = (AuthenticatorRepository$checkEmailVerificationStatus$1) nv0Var;
                int i2 = authenticatorRepository$checkEmailVerificationStatus$1.f11670v;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    authenticatorRepository$checkEmailVerificationStatus$1.f11670v = i2 - Integer.MIN_VALUE;
                    Object obj = authenticatorRepository$checkEmailVerificationStatus$1.f11668e;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = authenticatorRepository$checkEmailVerificationStatus$1.f11670v;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        EmailAuthenticationApi emailAuthenticationApi = this.emailAuthService;
                        authenticatorRepository$checkEmailVerificationStatus$1.f11667d = null;
                        authenticatorRepository$checkEmailVerificationStatus$1.f11670v = 1;
                        obj = emailAuthenticationApi.getEmailVerificationStatus(str, authenticatorRepository$checkEmailVerificationStatus$1);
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
                        return new AbstractC1725i.a("Unable to check verification status.");
                    }
                    EmailVerificationStatusResponse emailVerificationStatusResponse = (EmailVerificationStatusResponse) n55Var.f31930b;
                    return (emailVerificationStatusResponse == null || !emailVerificationStatusResponse.isVerified()) ? AbstractC1725i.b.f11938a : AbstractC1725i.c.f11939a;
                }
            }
            if (i != 0) {
            }
            n55Var = (n55) obj;
            if (n55Var.f31929a.f33011U) {
            }
        } catch (Exception e) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: email verification check error ", e.getMessage()), (Throwable) null, 4, (Object) null);
            return new AbstractC1725i.a("Unable to check verification status.");
        }
        authenticatorRepository$checkEmailVerificationStatus$1 = new AuthenticatorRepository$checkEmailVerificationStatus$1(this, nv0Var);
        Object obj2 = authenticatorRepository$checkEmailVerificationStatus$1.f11668e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$checkEmailVerificationStatus$1.f11670v;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* renamed from: U0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5117U0(String str, String str2, nv0<? super AbstractC1726j> nv0Var) {
        AuthenticatorRepository$resendEmailOtp$1 authenticatorRepository$resendEmailOtp$1;
        int i;
        wi4 wi4Var;
        AbstractC1726j abstractC1726j;
        try {
            if (nv0Var instanceof AuthenticatorRepository$resendEmailOtp$1) {
                authenticatorRepository$resendEmailOtp$1 = (AuthenticatorRepository$resendEmailOtp$1) nv0Var;
                int i2 = authenticatorRepository$resendEmailOtp$1.f11722A;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    authenticatorRepository$resendEmailOtp$1.f11722A = i2 - Integer.MIN_VALUE;
                    Object obj = authenticatorRepository$resendEmailOtp$1.f11726v;
                    Object obj2 = CoroutineSingletons.f27361d;
                    i = authenticatorRepository$resendEmailOtp$1.f11722A;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        AtomicReference<wi4> atomicReference = this.pendingOtp;
                        C2382fv c2382fv = new C2382fv(0);
                        c2382fv.f18504b = str2;
                        VarHandle.storeStoreFence();
                        wi4 updateAndGet = atomicReference.updateAndGet(c2382fv);
                        if (updateAndGet != null) {
                            if (!Intrinsics.m14858c(updateAndGet.m20536h(), str2)) {
                                updateAndGet = null;
                            }
                            if (updateAndGet != null) {
                                try {
                                    boolean m10302a = ew6.m10302a(updateAndGet.m20534f());
                                    authenticatorRepository$resendEmailOtp$1.f11723d = null;
                                    authenticatorRepository$resendEmailOtp$1.f11724e = null;
                                    authenticatorRepository$resendEmailOtp$1.f11725i = updateAndGet;
                                    authenticatorRepository$resendEmailOtp$1.f11722A = 1;
                                    Object m5038J0 = m5038J0(str, m10302a, authenticatorRepository$resendEmailOtp$1);
                                    if (m5038J0 == obj2) {
                                        return obj2;
                                    }
                                    wi4 wi4Var2 = updateAndGet;
                                    obj = m5038J0;
                                    wi4Var = wi4Var2;
                                } catch (Exception e) {
                                    e = e;
                                    wi4Var = updateAndGet;
                                    AbstractC2387g.m11503y("#auth: resend otp failed type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName(), KotlinExtensionKt.tag(this));
                                    abstractC1726j = AbstractC1726j.a.f11940a;
                                    m5048S(abstractC1726j, new Integer(wi4Var.m20535g()));
                                    return abstractC1726j;
                                }
                            }
                        }
                        AbstractC1726j abstractC1726j2 = AbstractC1726j.d.f11943a;
                        m5048S(abstractC1726j2, null);
                        return abstractC1726j2;
                    }
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wi4Var = (wi4) authenticatorRepository$resendEmailOtp$1.f11725i;
                    try {
                        AbstractC3244b.m14748b(obj);
                    } catch (Exception e2) {
                        e = e2;
                        AbstractC2387g.m11503y("#auth: resend otp failed type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName(), KotlinExtensionKt.tag(this));
                        abstractC1726j = AbstractC1726j.a.f11940a;
                        m5048S(abstractC1726j, new Integer(wi4Var.m20535g()));
                        return abstractC1726j;
                    }
                    n55 n55Var = (n55) obj;
                    o55 o55Var = n55Var.f31929a;
                    abstractC1726j = C1724h.m5261e(o55Var.f33015v, w65.m20380a(o55Var.f33000A.m20489a("Retry-After")));
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: resend otp code=" + n55Var.f31929a.f33015v + " result=" + f35.f17688a.getOrCreateKotlinClass(abstractC1726j.getClass()).getSimpleName());
                    m5048S(abstractC1726j, new Integer(wi4Var.m20535g()));
                    return abstractC1726j;
                }
            }
            if (i != 0) {
            }
            n55 n55Var2 = (n55) obj;
            o55 o55Var2 = n55Var2.f31929a;
            abstractC1726j = C1724h.m5261e(o55Var2.f33015v, w65.m20380a(o55Var2.f33000A.m20489a("Retry-After")));
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: resend otp code=" + n55Var2.f31929a.f33015v + " result=" + f35.f17688a.getOrCreateKotlinClass(abstractC1726j.getClass()).getSimpleName());
            m5048S(abstractC1726j, new Integer(wi4Var.m20535g()));
            return abstractC1726j;
        } catch (CancellationException e3) {
            throw e3;
        }
        authenticatorRepository$resendEmailOtp$1 = new AuthenticatorRepository$resendEmailOtp$1(this, nv0Var);
        Object obj3 = authenticatorRepository$resendEmailOtp$1.f11726v;
        Object obj22 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$resendEmailOtp$1.f11722A;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:11:0x002d, B:12:0x004a, B:14:0x0052, B:16:0x0058, B:18:0x0060, B:21:0x0068, B:23:0x006e, B:26:0x0073, B:28:0x007b, B:30:0x0081, B:32:0x0087, B:34:0x008a, B:37:0x008d, B:40:0x00aa, B:46:0x003d), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:11:0x002d, B:12:0x004a, B:14:0x0052, B:16:0x0058, B:18:0x0060, B:21:0x0068, B:23:0x006e, B:26:0x0073, B:28:0x007b, B:30:0x0081, B:32:0x0087, B:34:0x008a, B:37:0x008d, B:40:0x00aa, B:46:0x003d), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5118V(String str, nv0<? super AbstractC1731o> nv0Var) {
        AuthenticatorRepository$checkUserStatus$1 authenticatorRepository$checkUserStatus$1;
        int i;
        o55 o55Var;
        try {
            if (nv0Var instanceof AuthenticatorRepository$checkUserStatus$1) {
                authenticatorRepository$checkUserStatus$1 = (AuthenticatorRepository$checkUserStatus$1) nv0Var;
                int i2 = authenticatorRepository$checkUserStatus$1.f11674v;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    authenticatorRepository$checkUserStatus$1.f11674v = i2 - Integer.MIN_VALUE;
                    Object obj = authenticatorRepository$checkUserStatus$1.f11672e;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = authenticatorRepository$checkUserStatus$1.f11674v;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        EmailAuthenticationApi emailAuthenticationApi = this.emailAuthService;
                        authenticatorRepository$checkUserStatus$1.f11671d = null;
                        authenticatorRepository$checkUserStatus$1.f11674v = 1;
                        obj = emailAuthenticationApi.getUserStatus(str, authenticatorRepository$checkUserStatus$1);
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
                    o55Var = n55Var.f31929a;
                    if (!o55Var.f33011U) {
                        UserStatusResponse userStatusResponse = (UserStatusResponse) n55Var.f31930b;
                        String provider = userStatusResponse != null ? userStatusResponse.getProvider() : null;
                        return userStatusResponse == null ? new AbstractC1731o.a("Unable to check user status.") : !userStatusResponse.getExists() ? AbstractC1731o.e.f11959a : (provider == null || provider.equals(CustomerIoInteractor.TRAIT_EMAIL)) ? userStatusResponse.getVerified() ? AbstractC1731o.d.f11958a : AbstractC1731o.c.f11957a : new AbstractC1731o.b(provider);
                    }
                    int i3 = o55Var.f33015v;
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: user status check failed with code " + i3, (Throwable) null, 4, (Object) null);
                    return new AbstractC1731o.a(i3 == f11513a0 ? "Too many attempts. Please wait a moment and try again." : "Unable to check user status. Please try again.");
                }
            }
            if (i != 0) {
            }
            n55 n55Var2 = (n55) obj;
            o55Var = n55Var2.f31929a;
            if (!o55Var.f33011U) {
            }
        } catch (Exception e) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: user status check error ", e.getMessage()), (Throwable) null, 4, (Object) null);
            return new AbstractC1731o.a("Unable to check user status. Please try again.");
        }
        authenticatorRepository$checkUserStatus$1 = new AuthenticatorRepository$checkUserStatus$1(this, nv0Var);
        Object obj2 = authenticatorRepository$checkUserStatus$1.f11672e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$checkUserStatus$1.f11674v;
    }

    /* renamed from: W */
    public final boolean m5119W(C2255du landing) {
        landing.getClass();
        return this._authErrorLink.mo15491d(landing, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2 A[Catch: Exception -> 0x0062, TRY_LEAVE, TryCatch #2 {Exception -> 0x0062, blocks: (B:31:0x005e, B:32:0x00ba, B:34:0x00c2, B:38:0x00e6, B:41:0x0104), top: B:30:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e6 A[Catch: Exception -> 0x0062, TRY_ENTER, TryCatch #2 {Exception -> 0x0062, blocks: (B:31:0x005e, B:32:0x00ba, B:34:0x00c2, B:38:0x00e6, B:41:0x0104), top: B:30:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* renamed from: W0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5120W0(String str, nv0<? super AbstractC1727k> nv0Var) {
        AuthenticatorRepository$resendVerificationEmail$1 authenticatorRepository$resendVerificationEmail$1;
        int i;
        dw6 m20078f;
        C1711d c1711d;
        int i2;
        C1711d c1711d2;
        o55 o55Var;
        Object aVar;
        C1711d c1711d3;
        if (nv0Var instanceof AuthenticatorRepository$resendVerificationEmail$1) {
            authenticatorRepository$resendVerificationEmail$1 = (AuthenticatorRepository$resendVerificationEmail$1) nv0Var;
            int i3 = authenticatorRepository$resendVerificationEmail$1.f11730L;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$resendVerificationEmail$1.f11730L = i3 - Integer.MIN_VALUE;
                Object obj = authenticatorRepository$resendVerificationEmail$1.f11728A;
                Object obj2 = CoroutineSingletons.f27361d;
                i = authenticatorRepository$resendVerificationEmail$1.f11730L;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    int i4 = this.deviceCodeCancelEpoch.get();
                    vi4 m10304c = ew6.m10304c(this.pendingLinkVerification.get(), str);
                    C1711d c1711d4 = m10304c != null ? new C1711d(C3958zu.f44751h, m10304c.m20078f(), new nw1(m10304c.m20080h(), 0L)) : null;
                    if (m10304c != null) {
                        try {
                            m20078f = m10304c.m20078f();
                        } catch (Exception e) {
                            e = e;
                            c1711d = c1711d4;
                            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: resend verification error ", e.getMessage()), (Throwable) null, 4, (Object) null);
                            aVar = new AbstractC1727k.a("Failed to resend verification email.");
                            c1711d3 = c1711d;
                            if (!(aVar instanceof AbstractC1727k.b)) {
                            }
                            if (c1711d3 != null) {
                            }
                            return aVar;
                        }
                    } else {
                        m20078f = null;
                    }
                    boolean m10302a = ew6.m10302a(m20078f);
                    authenticatorRepository$resendVerificationEmail$1.f11731d = null;
                    authenticatorRepository$resendVerificationEmail$1.f11732e = null;
                    authenticatorRepository$resendVerificationEmail$1.f11733i = c1711d4;
                    authenticatorRepository$resendVerificationEmail$1.f11735w = i4;
                    authenticatorRepository$resendVerificationEmail$1.f11730L = 1;
                    Object m5038J0 = m5038J0(str, m10302a, authenticatorRepository$resendVerificationEmail$1);
                    if (m5038J0 != obj2) {
                        obj = m5038J0;
                        i2 = i4;
                        c1711d2 = c1711d4;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c1711d = (C1711d) authenticatorRepository$resendVerificationEmail$1.f11733i;
                    try {
                        AbstractC3244b.m14748b(obj);
                        aVar = AbstractC1727k.b.f11945a;
                        c1711d2 = c1711d;
                        c1711d3 = c1711d2;
                    } catch (Exception e2) {
                        e = e2;
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: resend verification error ", e.getMessage()), (Throwable) null, 4, (Object) null);
                        aVar = new AbstractC1727k.a("Failed to resend verification email.");
                        c1711d3 = c1711d;
                        if (!(aVar instanceof AbstractC1727k.b)) {
                        }
                        if (c1711d3 != null) {
                        }
                        return aVar;
                    }
                    String str2 = !(aVar instanceof AbstractC1727k.b) ? C3958zu.f44755l : "failed";
                    if (c1711d3 != null) {
                        m5041M0(this, c1711d3, str2, false, null, 12, null);
                    }
                    return aVar;
                }
                i2 = authenticatorRepository$resendVerificationEmail$1.f11735w;
                c1711d2 = (C1711d) authenticatorRepository$resendVerificationEmail$1.f11733i;
                try {
                    AbstractC3244b.m14748b(obj);
                } catch (Exception e3) {
                    e = e3;
                    c1711d = c1711d2;
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: resend verification error ", e.getMessage()), (Throwable) null, 4, (Object) null);
                    aVar = new AbstractC1727k.a("Failed to resend verification email.");
                    c1711d3 = c1711d;
                    if (!(aVar instanceof AbstractC1727k.b)) {
                    }
                    if (c1711d3 != null) {
                    }
                    return aVar;
                }
                o55Var = ((n55) obj).f31929a;
                if (o55Var.f33011U) {
                    int i5 = o55Var.f33015v;
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: resend verification failed with code " + i5, (Throwable) null, 4, (Object) null);
                    aVar = new AbstractC1727k.a(i5 == f11513a0 ? "Too many attempts. Please wait a moment and try again." : "Failed to resend verification email.");
                    c1711d3 = c1711d2;
                    if (!(aVar instanceof AbstractC1727k.b)) {
                    }
                    if (c1711d3 != null) {
                    }
                    return aVar;
                }
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: verification email resent");
                AbstractC1719c abstractC1719c = AbstractC1719c.c.f11903c;
                authenticatorRepository$resendVerificationEmail$1.f11731d = null;
                authenticatorRepository$resendVerificationEmail$1.f11732e = null;
                authenticatorRepository$resendVerificationEmail$1.f11733i = c1711d2;
                authenticatorRepository$resendVerificationEmail$1.f11734v = null;
                authenticatorRepository$resendVerificationEmail$1.f11735w = i2;
                authenticatorRepository$resendVerificationEmail$1.f11730L = 2;
                if (m5036H(abstractC1719c, i2, authenticatorRepository$resendVerificationEmail$1) != obj2) {
                    c1711d = c1711d2;
                    aVar = AbstractC1727k.b.f11945a;
                    c1711d2 = c1711d;
                    c1711d3 = c1711d2;
                    if (!(aVar instanceof AbstractC1727k.b)) {
                    }
                    if (c1711d3 != null) {
                    }
                    return aVar;
                }
                return obj2;
            }
        }
        authenticatorRepository$resendVerificationEmail$1 = new AuthenticatorRepository$resendVerificationEmail$1(this, nv0Var);
        Object obj3 = authenticatorRepository$resendVerificationEmail$1.f11728A;
        Object obj22 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$resendVerificationEmail$1.f11730L;
        if (i != 0) {
        }
        o55Var = ((n55) obj3).f31929a;
        if (o55Var.f33011U) {
        }
    }

    /* renamed from: X */
    public final boolean m5121X(u01 failure) {
        failure.getClass();
        return this._deepLinkFailure.mo15491d(failure, null);
    }

    /* renamed from: X0 */
    public final void m5122X0(String token) {
        token.getClass();
        AtomicReference<wi4> atomicReference = this.pendingOtp;
        C2382fv c2382fv = new C2382fv(1);
        c2382fv.f18504b = token;
        VarHandle.storeStoreFence();
        atomicReference.getAndUpdate(c2382fv);
    }

    /* renamed from: Y */
    public final boolean m5123Y() {
        return this.session.m5494I0();
    }

    /* renamed from: Z0 */
    public final void m5124Z0(String password) {
        password.getClass();
        this._pendingVerificationPassword = password;
    }

    /* renamed from: b0 */
    public final StateFlow<String> m5125b0() {
        return this.accessTokenStateFlow;
    }

    /* renamed from: c0 */
    public final String m5126c0() {
        String str = this._pendingVerificationPassword;
        this._pendingVerificationPassword = null;
        return str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(10:5|6|7|(1:(8:(2:145|(1:(12:148|149|150|87|88|89|32|33|(1:35)(1:40)|36|37|38)(2:151|152))(13:153|154|155|112|113|(5:115|116|(1:118)|(1:120)|121)(2:124|125)|122|32|33|(0)(0)|36|37|38))(13:11|12|13|14|15|(9:49|50|(4:(1:56)(1:136)|(1:58)(1:135)|59|(5:(1:64)(1:134)|65|67|(5:106|107|108|109|(5:111|112|113|(0)(0)|122))(5:69|(1:71)(1:105)|(1:73)(1:104)|74|(3:100|101|102)(8:77|78|79|80|81|82|83|(4:86|87|88|89)))|85)(1:62))(1:54)|32|33|(0)(0)|36|37|38)(10:17|18|19|(1:21)(1:45)|(1:23)(1:44)|24|(1:26)(1:43)|(1:28)(1:42)|29|30)|31|32|33|(0)(0)|36|37|38)|144|48|33|(0)(0)|36|37|38)(1:157))(3:167|(1:169)|85)|158|159|160|161|(11:163|14|15|(0)(0)|31|32|33|(0)(0)|36|37|38)|85))|170|6|7|(0)(0)|158|159|160|161|(0)|85|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x035f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0360, code lost:
    
        r13 = 4;
        r3 = 0;
        r6 = r5;
        r5 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x022a A[Catch: Exception -> 0x0240, TRY_LEAVE, TryCatch #0 {Exception -> 0x0240, blocks: (B:113:0x0222, B:115:0x022a, B:121:0x0238, B:124:0x0246), top: B:112:0x0222 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0246 A[Catch: Exception -> 0x0240, TRY_LEAVE, TryCatch #0 {Exception -> 0x0240, blocks: (B:113:0x0222, B:115:0x022a, B:121:0x0238, B:124:0x0246), top: B:112:0x0222 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v58, types: [kotlin.jvm.internal.Ref$BooleanRef] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [com.wispr.auth.AuthenticatorRepository$d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlin.jvm.internal.Ref$BooleanRef] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* renamed from: c1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5127c1(String str, String str2, nv0<? super AbstractC1721e> nv0Var) {
        AuthenticatorRepository$signInWithEmail$1 authenticatorRepository$signInWithEmail$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        ?? r5;
        String str3;
        String str4;
        String str5;
        int i;
        ?? r3;
        Object obj2;
        C1711d c1711d;
        String str6;
        Object obj3;
        AuthenticatorRepository authenticatorRepository;
        String str7;
        String str8;
        boolean z;
        AbstractC1721e cVar;
        String str9;
        AuthenticatorRepository authenticatorRepository2;
        String str10;
        C1711d c1711d2;
        Ref$BooleanRef ref$BooleanRef;
        Object obj4;
        Object obj5;
        n55 n55Var;
        o55 o55Var;
        Object obj6;
        Object obj7;
        AbstractC1721e cVar2;
        SessionCoordinator sessionCoordinator;
        String error;
        if (nv0Var instanceof AuthenticatorRepository$signInWithEmail$1) {
            authenticatorRepository$signInWithEmail$1 = (AuthenticatorRepository$signInWithEmail$1) nv0Var;
            int i2 = authenticatorRepository$signInWithEmail$1.f11745R;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$signInWithEmail$1.f11745R = i2 - Integer.MIN_VALUE;
                AuthenticatorRepository$signInWithEmail$1 authenticatorRepository$signInWithEmail$12 = authenticatorRepository$signInWithEmail$1;
                obj = authenticatorRepository$signInWithEmail$12.f11743P;
                coroutineSingletons = CoroutineSingletons.f27361d;
                r5 = authenticatorRepository$signInWithEmail$12.f11745R;
                ?? r6 = 3;
                ?? r62 = 3;
                if (r5 != 0) {
                    AbstractC3244b.m14748b(obj);
                    m5114R();
                    authenticatorRepository$signInWithEmail$12.f11746d = str;
                    str3 = str2;
                    authenticatorRepository$signInWithEmail$12.f11747e = str3;
                    authenticatorRepository$signInWithEmail$12.f11745R = 1;
                    Object m5044P = m5044P(C3958zu.f44749f, authenticatorRepository$signInWithEmail$12);
                    if (m5044P != coroutineSingletons) {
                        str4 = str;
                        obj = m5044P;
                    }
                    return coroutineSingletons;
                }
                if (r5 != 1) {
                    if (r5 != 2) {
                        try {
                        } catch (Exception e) {
                            e = e;
                        }
                        if (r5 != 3) {
                            if (r5 != 4) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            str10 = (String) authenticatorRepository$signInWithEmail$12.f11742O;
                            String str11 = (String) authenticatorRepository$signInWithEmail$12.f11741N;
                            authenticatorRepository2 = (AuthenticatorRepository) authenticatorRepository$signInWithEmail$12.f11739L;
                            Ref$BooleanRef ref$BooleanRef2 = (Ref$BooleanRef) authenticatorRepository$signInWithEmail$12.f11749v;
                            C1711d c1711d3 = (C1711d) authenticatorRepository$signInWithEmail$12.f11748i;
                            AbstractC3244b.m14748b(obj);
                            str9 = str11;
                            r3 = 0;
                            i = 4;
                            r5 = ref$BooleanRef2;
                            r62 = c1711d3;
                            try {
                                authenticatorRepository2._pendingVerificationPassword = r3;
                                cVar = new AbstractC1721e.b(str9, str10);
                                obj2 = r62;
                                c1711d2 = obj2;
                                ref$BooleanRef = r5;
                            } catch (Exception e2) {
                                e = e2;
                            }
                            m5041M0(this, c1711d2, !ref$BooleanRef.f27384d ? C3958zu.f44752i : C1722f.m5247a(cVar), false, null, 12, null);
                            return cVar;
                        }
                        str8 = (String) authenticatorRepository$signInWithEmail$12.f11742O;
                        String str12 = (String) authenticatorRepository$signInWithEmail$12.f11741N;
                        authenticatorRepository = (AuthenticatorRepository) authenticatorRepository$signInWithEmail$12.f11739L;
                        Ref$BooleanRef ref$BooleanRef3 = (Ref$BooleanRef) authenticatorRepository$signInWithEmail$12.f11749v;
                        C1711d c1711d4 = (C1711d) authenticatorRepository$signInWithEmail$12.f11748i;
                        AbstractC3244b.m14748b(obj);
                        obj2 = ref$BooleanRef3;
                        obj3 = obj;
                        z = true;
                        c1711d = c1711d4;
                        str6 = str12;
                        str7 = null;
                        try {
                            if (((Boolean) obj3).booleanValue()) {
                                r5 = obj2;
                                obj2 = c1711d;
                                cVar = new AbstractC1721e.c(f11522j0, AbstractC1719c.c.f11903c, null, null, 12, null);
                            } else {
                                obj2.f27384d = z;
                                authenticatorRepository._pendingVerificationPassword = str7;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                if (str8 == null) {
                                    str8 = "";
                                }
                                cVar = new AbstractC1721e.b(str6, str8);
                                r5 = obj2;
                                obj2 = c1711d;
                            }
                            c1711d2 = obj2;
                            ref$BooleanRef = r5;
                        } catch (Exception e3) {
                            e = e3;
                            r5 = obj2;
                            r62 = c1711d;
                            r3 = str7;
                            i = 4;
                            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: email sign in error ", e.getMessage()), (Throwable) r3, i, (Object) r3);
                            c1711d2 = r62;
                            cVar = new AbstractC1721e.c(f11515c0, AbstractC1719c.c.f11903c, null, null, 12, null);
                            ref$BooleanRef = r5;
                            m5041M0(this, c1711d2, !ref$BooleanRef.f27384d ? C3958zu.f44752i : C1722f.m5247a(cVar), false, null, 12, null);
                            return cVar;
                        }
                        m5041M0(this, c1711d2, !ref$BooleanRef.f27384d ? C3958zu.f44752i : C1722f.m5247a(cVar), false, null, 12, null);
                        return cVar;
                    }
                    r5 = (Ref$BooleanRef) authenticatorRepository$signInWithEmail$12.f11749v;
                    C1711d c1711d5 = (C1711d) authenticatorRepository$signInWithEmail$12.f11748i;
                    try {
                        AbstractC3244b.m14748b(obj);
                        r5 = r5;
                        obj2 = c1711d5;
                        try {
                            n55Var = (n55) obj;
                            o55Var = n55Var.f31929a;
                        } catch (Exception e4) {
                            e = e4;
                            obj4 = r5;
                            obj5 = obj2;
                            i = 4;
                            r3 = 0;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        r62 = c1711d5;
                    }
                    if (!o55Var.f33011U) {
                        try {
                            SigninWithEmailResponse signinWithEmailResponse = (SigninWithEmailResponse) n55Var.f31930b;
                            if (signinWithEmailResponse == null || (error = signinWithEmailResponse.getError()) == null) {
                                String pendingAuthenticationToken = signinWithEmailResponse != null ? signinWithEmailResponse.getPendingAuthenticationToken() : null;
                                if ((signinWithEmailResponse != null ? signinWithEmailResponse.getVerificationMethod() : null) != SigninWithEmailResponse.VerificationMethod.EmailOtp || pendingAuthenticationToken == null) {
                                    SigninWithEmailResponse.Provider provider = signinWithEmailResponse != null ? signinWithEmailResponse.getProvider() : null;
                                    SigninWithEmailResponse.Provider provider2 = SigninWithEmailResponse.Provider.Workos;
                                    try {
                                        if (provider == provider2) {
                                            try {
                                                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: email sign in issued a WorkOS-primary session");
                                                String accessToken = signinWithEmailResponse.getAccessToken();
                                                String refreshToken = signinWithEmailResponse.getRefreshToken();
                                                SessionCoordinator sessionCoordinator2 = this.session;
                                                String userId = signinWithEmailResponse.getUserId();
                                                dw6 workOs = obj2.getWorkOs();
                                                UserMetadata m11447c = fw6.m11447c(signinWithEmailResponse.getEmail(), signinWithEmailResponse.getFirstName(), signinWithEmailResponse.getLastName(), signinWithEmailResponse.getAvatarUrl());
                                                authenticatorRepository$signInWithEmail$12.f11746d = null;
                                                authenticatorRepository$signInWithEmail$12.f11747e = null;
                                                authenticatorRepository$signInWithEmail$12.f11748i = obj2;
                                                authenticatorRepository$signInWithEmail$12.f11749v = r5;
                                                authenticatorRepository$signInWithEmail$12.f11750w = null;
                                                authenticatorRepository$signInWithEmail$12.f11737A = null;
                                                authenticatorRepository$signInWithEmail$12.f11738B = null;
                                                authenticatorRepository$signInWithEmail$12.f11739L = this;
                                                authenticatorRepository$signInWithEmail$12.f11740M = null;
                                                authenticatorRepository$signInWithEmail$12.f11741N = accessToken;
                                                authenticatorRepository$signInWithEmail$12.f11742O = refreshToken;
                                                authenticatorRepository$signInWithEmail$12.f11745R = 3;
                                                str6 = accessToken;
                                                C1711d c1711d6 = obj2;
                                                str7 = null;
                                                Object obj8 = r5;
                                                z = true;
                                                obj3 = sessionCoordinator2.m5516z1(str6, refreshToken, userId, C3958zu.f44749f, workOs, m11447c, (r22 & 64) != 0, (r22 & 128) != 0 ? null : null, authenticatorRepository$signInWithEmail$12);
                                                if (obj3 != coroutineSingletons) {
                                                    authenticatorRepository = this;
                                                    c1711d = c1711d6;
                                                    str8 = refreshToken;
                                                    obj2 = obj8;
                                                    if (((Boolean) obj3).booleanValue()) {
                                                    }
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                r3 = 0;
                                                r62 = obj2;
                                                r5 = r5;
                                                i = 4;
                                                FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: email sign in error ", e.getMessage()), (Throwable) r3, i, (Object) r3);
                                                c1711d2 = r62;
                                                cVar = new AbstractC1721e.c(f11515c0, AbstractC1719c.c.f11903c, null, null, 12, null);
                                                ref$BooleanRef = r5;
                                                m5041M0(this, c1711d2, !ref$BooleanRef.f27384d ? C3958zu.f44752i : C1722f.m5247a(cVar), false, null, 12, null);
                                                return cVar;
                                            }
                                        } else {
                                            Object obj9 = r5;
                                            obj6 = obj2;
                                            Object obj10 = null;
                                            str9 = signinWithEmailResponse != null ? signinWithEmailResponse.getAccessToken() : null;
                                            String refreshToken2 = signinWithEmailResponse != null ? signinWithEmailResponse.getRefreshToken() : null;
                                            try {
                                                if (str9 == null || refreshToken2 == null) {
                                                    obj7 = obj9;
                                                    cVar2 = new AbstractC1721e.c(f11515c0, AbstractC1719c.c.f11903c, null, null, 12, null);
                                                    obj2 = obj6;
                                                } else {
                                                    try {
                                                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: email sign in success");
                                                        sessionCoordinator = this.session;
                                                        authenticatorRepository$signInWithEmail$12.f11746d = null;
                                                        authenticatorRepository$signInWithEmail$12.f11747e = null;
                                                        authenticatorRepository$signInWithEmail$12.f11748i = obj6;
                                                        r6 = obj9;
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        r6 = obj9;
                                                    }
                                                    try {
                                                        authenticatorRepository$signInWithEmail$12.f11749v = r6;
                                                        authenticatorRepository$signInWithEmail$12.f11750w = null;
                                                        authenticatorRepository$signInWithEmail$12.f11737A = null;
                                                        authenticatorRepository$signInWithEmail$12.f11738B = null;
                                                        authenticatorRepository$signInWithEmail$12.f11739L = this;
                                                        authenticatorRepository$signInWithEmail$12.f11740M = null;
                                                        authenticatorRepository$signInWithEmail$12.f11741N = str9;
                                                        authenticatorRepository$signInWithEmail$12.f11742O = refreshToken2;
                                                        i = 4;
                                                        authenticatorRepository$signInWithEmail$12.f11745R = 4;
                                                        if (sessionCoordinator.m5507f1(str9, refreshToken2, authenticatorRepository$signInWithEmail$12) != coroutineSingletons) {
                                                            authenticatorRepository2 = this;
                                                            r5 = r6;
                                                            r62 = obj6;
                                                            str10 = refreshToken2;
                                                            r3 = obj10;
                                                            authenticatorRepository2._pendingVerificationPassword = r3;
                                                            cVar = new AbstractC1721e.b(str9, str10);
                                                            obj2 = r62;
                                                        }
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        i = 4;
                                                        r5 = r6;
                                                        r3 = obj10;
                                                        r62 = obj6;
                                                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: email sign in error ", e.getMessage()), (Throwable) r3, i, (Object) r3);
                                                        c1711d2 = r62;
                                                        cVar = new AbstractC1721e.c(f11515c0, AbstractC1719c.c.f11903c, null, null, 12, null);
                                                        ref$BooleanRef = r5;
                                                        m5041M0(this, c1711d2, !ref$BooleanRef.f27384d ? C3958zu.f44752i : C1722f.m5247a(cVar), false, null, 12, null);
                                                        return cVar;
                                                    }
                                                }
                                            } catch (Exception e9) {
                                                e = e9;
                                            }
                                        }
                                        return coroutineSingletons;
                                    } catch (Exception e10) {
                                        e = e10;
                                        r62 = provider;
                                        r5 = str5;
                                        r3 = provider2;
                                    }
                                } else {
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: email sign in requires WorkOS OTP verification");
                                    this.pendingOtp.set(new wi4(pendingAuthenticationToken, obj2.getWorkOs(), 0, 4, null));
                                    cVar = new AbstractC1721e.d(pendingAuthenticationToken);
                                }
                            } else {
                                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: email sign in returned error: " + signinWithEmailResponse.getError(), (Throwable) null, 4, (Object) null);
                                cVar = new AbstractC1721e.c(error, AbstractC1719c.c.f11903c, null, null, 12, null);
                            }
                            c1711d2 = obj2;
                            ref$BooleanRef = r5;
                        } catch (Exception e11) {
                            e = e11;
                            obj6 = obj2;
                            i = 4;
                            r3 = 0;
                            r5 = r5;
                        }
                        m5041M0(this, c1711d2, !ref$BooleanRef.f27384d ? C3958zu.f44752i : C1722f.m5247a(cVar), false, null, 12, null);
                        return cVar;
                    }
                    obj4 = r5;
                    obj5 = obj2;
                    i = 4;
                    r3 = 0;
                    try {
                        int i3 = o55Var.f33015v;
                        ApiErrorResponse m5034F = m5034F(n55Var, "sign-in");
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: email sign in failed code=" + i3 + " error=" + (m5034F != null ? m5034F.getError() : null) + " detail=" + (m5034F != null ? m5034F.getDetailCode() : null), (Throwable) null, 4, (Object) null);
                        cVar2 = new AbstractC1721e.c(m5083p0(i3, m5034F != null ? m5034F.getError() : null, m5034F != null ? m5034F.getDetailCode() : null), AbstractC1719c.c.f11903c, new Integer(i3), null, 8, null);
                        obj2 = obj5;
                        obj7 = obj4;
                    } catch (Exception e12) {
                        e = e12;
                        Object obj11 = obj4;
                        r62 = obj5;
                        r5 = obj11;
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: email sign in error ", e.getMessage()), (Throwable) r3, i, (Object) r3);
                        c1711d2 = r62;
                        cVar = new AbstractC1721e.c(f11515c0, AbstractC1719c.c.f11903c, null, null, 12, null);
                        ref$BooleanRef = r5;
                        m5041M0(this, c1711d2, !ref$BooleanRef.f27384d ? C3958zu.f44752i : C1722f.m5247a(cVar), false, null, 12, null);
                        return cVar;
                    }
                    r5 = obj7;
                    cVar = cVar2;
                    c1711d2 = obj2;
                    ref$BooleanRef = r5;
                    m5041M0(this, c1711d2, !ref$BooleanRef.f27384d ? C3958zu.f44752i : C1722f.m5247a(cVar), false, null, 12, null);
                    return cVar;
                    i = 4;
                    r3 = 0;
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: email sign in error ", e.getMessage()), (Throwable) r3, i, (Object) r3);
                    c1711d2 = r62;
                    cVar = new AbstractC1721e.c(f11515c0, AbstractC1719c.c.f11903c, null, null, 12, null);
                    ref$BooleanRef = r5;
                    m5041M0(this, c1711d2, !ref$BooleanRef.f27384d ? C3958zu.f44752i : C1722f.m5247a(cVar), false, null, 12, null);
                    return cVar;
                }
                str3 = (String) authenticatorRepository$signInWithEmail$12.f11747e;
                String str13 = (String) authenticatorRepository$signInWithEmail$12.f11746d;
                AbstractC3244b.m14748b(obj);
                str4 = str13;
                str5 = str3;
                C1711d c1711d7 = (C1711d) obj;
                Ref$BooleanRef ref$BooleanRef4 = new Ref$BooleanRef();
                SigninWithEmailRequest signinWithEmailRequest = new SigninWithEmailRequest(str4, str5, Boolean.FALSE, Boolean.valueOf(ew6.m10302a(c1711d7.getWorkOs())), null, null, 48, null);
                EmailAuthenticationApi emailAuthenticationApi = this.emailAuthService;
                authenticatorRepository$signInWithEmail$12.f11746d = null;
                authenticatorRepository$signInWithEmail$12.f11747e = null;
                authenticatorRepository$signInWithEmail$12.f11748i = c1711d7;
                authenticatorRepository$signInWithEmail$12.f11749v = ref$BooleanRef4;
                authenticatorRepository$signInWithEmail$12.f11750w = null;
                authenticatorRepository$signInWithEmail$12.f11745R = 2;
                obj = emailAuthenticationApi.signInWithEmail(signinWithEmailRequest, authenticatorRepository$signInWithEmail$12);
                if (obj != coroutineSingletons) {
                    obj2 = c1711d7;
                    r5 = ref$BooleanRef4;
                    n55Var = (n55) obj;
                    o55Var = n55Var.f31929a;
                    if (!o55Var.f33011U) {
                    }
                    r5 = obj7;
                    cVar = cVar2;
                    c1711d2 = obj2;
                    ref$BooleanRef = r5;
                    m5041M0(this, c1711d2, !ref$BooleanRef.f27384d ? C3958zu.f44752i : C1722f.m5247a(cVar), false, null, 12, null);
                    return cVar;
                }
                return coroutineSingletons;
            }
        }
        authenticatorRepository$signInWithEmail$1 = new AuthenticatorRepository$signInWithEmail$1(this, nv0Var);
        AuthenticatorRepository$signInWithEmail$1 authenticatorRepository$signInWithEmail$122 = authenticatorRepository$signInWithEmail$1;
        obj = authenticatorRepository$signInWithEmail$122.f11743P;
        coroutineSingletons = CoroutineSingletons.f27361d;
        r5 = authenticatorRepository$signInWithEmail$122.f11745R;
        ?? r63 = 3;
        ?? r622 = 3;
        if (r5 != 0) {
        }
        str5 = str3;
        C1711d c1711d72 = (C1711d) obj;
        Ref$BooleanRef ref$BooleanRef42 = new Ref$BooleanRef();
        SigninWithEmailRequest signinWithEmailRequest2 = new SigninWithEmailRequest(str4, str5, Boolean.FALSE, Boolean.valueOf(ew6.m10302a(c1711d72.getWorkOs())), null, null, 48, null);
        EmailAuthenticationApi emailAuthenticationApi2 = this.emailAuthService;
        authenticatorRepository$signInWithEmail$122.f11746d = null;
        authenticatorRepository$signInWithEmail$122.f11747e = null;
        authenticatorRepository$signInWithEmail$122.f11748i = c1711d72;
        authenticatorRepository$signInWithEmail$122.f11749v = ref$BooleanRef42;
        authenticatorRepository$signInWithEmail$122.f11750w = null;
        authenticatorRepository$signInWithEmail$122.f11745R = 2;
        obj = emailAuthenticationApi2.signInWithEmail(signinWithEmailRequest2, authenticatorRepository$signInWithEmail$122);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    /* renamed from: d0 */
    public final SharedFlow<AbstractC1719c> m5128d0() {
        return this.authDeepLinkEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: d1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5129d1(boolean z, nv0<? super Unit> nv0Var) {
        AuthenticatorRepository$signOut$1 authenticatorRepository$signOut$1;
        int i;
        if (nv0Var instanceof AuthenticatorRepository$signOut$1) {
            authenticatorRepository$signOut$1 = (AuthenticatorRepository$signOut$1) nv0Var;
            int i2 = authenticatorRepository$signOut$1.f11754v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$signOut$1.f11754v = i2 - Integer.MIN_VALUE;
                Object obj = authenticatorRepository$signOut$1.f11752e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = authenticatorRepository$signOut$1.f11754v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    m5114R();
                    SessionCoordinator sessionCoordinator = this.session;
                    C2419gv c2419gv = new C2419gv(3);
                    c2419gv.f19751e = this;
                    VarHandle.storeStoreFence();
                    authenticatorRepository$signOut$1.f11751d = z;
                    authenticatorRepository$signOut$1.f11754v = 1;
                    if (sessionCoordinator.m5508f2(z, c2419gv, authenticatorRepository$signOut$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = authenticatorRepository$signOut$1.f11751d;
                    AbstractC3244b.m14748b(obj);
                }
                if (z) {
                    this.ipBlockStateRepository.m19562a();
                }
                if (z) {
                    this._explicitSignOutEvent.mo15489b(Unit.f27308a);
                }
                return Unit.f27308a;
            }
        }
        authenticatorRepository$signOut$1 = new AuthenticatorRepository$signOut$1(this, nv0Var);
        Object obj2 = authenticatorRepository$signOut$1.f11752e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$signOut$1.f11754v;
        if (i != 0) {
        }
        if (z) {
        }
        if (z) {
        }
        return Unit.f27308a;
    }

    /* renamed from: e0 */
    public final StateFlow<C2255du> m5130e0() {
        return this.authErrorLink;
    }

    /* renamed from: f0, reason: from getter */
    public final oq2 getAuthInterceptor() {
        return this.authInterceptor;
    }

    /* renamed from: g0 */
    public final StateFlow<InterfaceC3808vu> m5132g0() {
        return this.authStatusStateFlow;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(9:5|6|(1:(1:(1:(9:11|12|13|14|15|16|17|18|19)(2:24|25))(10:26|27|28|29|30|(5:32|(1:34)(1:57)|(1:36)(1:56)|(1:38)(3:(1:41)(1:55)|42|(2:(1:47)(1:54)|(3:49|(3:52|14|15)|51)(1:53))(1:45))|39)(6:58|(1:60)(1:70)|61|(1:63)(2:66|(1:68)(1:69))|64|65)|16|17|18|19))(1:73))(3:83|(1:85)|51)|74|75|76|77|(7:79|30|(0)(0)|16|17|18|19)|51))|86|6|(0)(0)|74|75|76|77|(0)|51|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0235, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0236, code lost:
    
        r3 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010a A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:28:0x0083, B:30:0x0102, B:32:0x010a, B:34:0x0110, B:36:0x0118, B:38:0x0120, B:41:0x0145, B:42:0x014b, B:45:0x0151, B:47:0x0175, B:49:0x017d, B:53:0x01d2, B:58:0x01e9, B:60:0x01f3, B:61:0x01f9, B:64:0x022b, B:66:0x0221), top: B:27:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e9 A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:28:0x0083, B:30:0x0102, B:32:0x010a, B:34:0x0110, B:36:0x0118, B:38:0x0120, B:41:0x0145, B:42:0x014b, B:45:0x0151, B:47:0x0175, B:49:0x017d, B:53:0x01d2, B:58:0x01e9, B:60:0x01f3, B:61:0x01f9, B:64:0x022b, B:66:0x0221), top: B:27:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* renamed from: g1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5133g1(String str, String str2, String str3, nv0<? super AbstractC1729m> nv0Var) {
        AuthenticatorRepository$signUpWithEmail$1 authenticatorRepository$signUpWithEmail$1;
        Object obj;
        Object obj2;
        int i;
        String str4;
        String str5;
        String str6;
        int i2;
        C1711d c1711d;
        C1711d c1711d2;
        o55 o55Var;
        AbstractC1729m aVar;
        String userId;
        C1720d c1720d;
        String str7;
        C1711d c1711d3;
        if (nv0Var instanceof AuthenticatorRepository$signUpWithEmail$1) {
            authenticatorRepository$signUpWithEmail$1 = (AuthenticatorRepository$signUpWithEmail$1) nv0Var;
            int i3 = authenticatorRepository$signUpWithEmail$1.f11763R;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$signUpWithEmail$1.f11763R = i3 - Integer.MIN_VALUE;
                obj = authenticatorRepository$signUpWithEmail$1.f11761P;
                obj2 = CoroutineSingletons.f27361d;
                i = authenticatorRepository$signUpWithEmail$1.f11763R;
                C1720d c1720d2 = null;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    m5114R();
                    int i4 = this.deviceCodeCancelEpoch.get();
                    authenticatorRepository$signUpWithEmail$1.f11764d = str;
                    str4 = str2;
                    authenticatorRepository$signUpWithEmail$1.f11765e = str4;
                    authenticatorRepository$signUpWithEmail$1.f11766i = str3;
                    authenticatorRepository$signUpWithEmail$1.f11760O = i4;
                    authenticatorRepository$signUpWithEmail$1.f11763R = 1;
                    Object m5044P = m5044P(C3958zu.f44750g, authenticatorRepository$signUpWithEmail$1);
                    if (m5044P != obj2) {
                        str5 = str3;
                        str6 = str;
                        i2 = i4;
                        obj = m5044P;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        userId = (String) authenticatorRepository$signUpWithEmail$1.f11759N;
                        c1711d = (C1711d) authenticatorRepository$signUpWithEmail$1.f11767v;
                        str7 = (String) authenticatorRepository$signUpWithEmail$1.f11764d;
                        try {
                            AbstractC3244b.m14748b(obj);
                            this._pendingVerificationPassword = null;
                            this.pendingLinkVerification.set(new vi4(StringsKt.m15189h0(str7).toString(), c1711d.getWorkOs(), c1711d.getFlagWait().m17210e()));
                            aVar = new AbstractC1729m.c(userId);
                            c1711d2 = c1711d;
                            c1711d3 = c1711d2;
                        } catch (Exception e) {
                            e = e;
                            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: email sign up error ", e.getMessage()), (Throwable) null, 4, (Object) null);
                            c1720d2 = C1720d.INSTANCE.m5216a(e);
                            aVar = new AbstractC1729m.a("Sign up failed. Please try again.");
                            c1711d3 = c1711d;
                            m5041M0(this, c1711d3, C1722f.m5255i(aVar), false, c1720d2, 4, null);
                            return aVar;
                        }
                        m5041M0(this, c1711d3, C1722f.m5255i(aVar), false, c1720d2, 4, null);
                        return aVar;
                    }
                    i2 = authenticatorRepository$signUpWithEmail$1.f11760O;
                    c1711d2 = (C1711d) authenticatorRepository$signUpWithEmail$1.f11767v;
                    String str8 = (String) authenticatorRepository$signUpWithEmail$1.f11764d;
                    try {
                        AbstractC3244b.m14748b(obj);
                        str6 = str8;
                        n55<?> n55Var = (n55) obj;
                        o55Var = n55Var.f31929a;
                        if (o55Var.f33011U) {
                            int i5 = o55Var.f33015v;
                            ApiErrorResponse m5034F = m5034F(n55Var, "sign-up");
                            String detailCode = m5034F != null ? m5034F.getDetailCode() : null;
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: email sign up failed with code " + i5 + ", detail=" + detailCode, (Throwable) null, 4, (Object) null);
                            c1720d2 = C1720d.INSTANCE.m5218c(i5);
                            aVar = new AbstractC1729m.a(i5 == f11513a0 ? "Too many sign-up attempts. Please wait a moment and try again." : C1724h.m5258b(i5, detailCode) ? C1724h.f11936b : "Sign up failed. Please try again.");
                        } else {
                            SigninWithEmailResponse signinWithEmailResponse = (SigninWithEmailResponse) n55Var.f31930b;
                            String error = signinWithEmailResponse != null ? signinWithEmailResponse.getError() : null;
                            String pendingAuthenticationToken = signinWithEmailResponse != null ? signinWithEmailResponse.getPendingAuthenticationToken() : null;
                            if (error != null) {
                                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: email sign up returned error: ".concat(error), (Throwable) null, 4, (Object) null);
                                c1720d = new C1720d(C1720d.f11908d, new Integer(n55Var.f31929a.f33015v));
                                aVar = new AbstractC1729m.a(error);
                            } else {
                                if ((signinWithEmailResponse != null ? signinWithEmailResponse.getVerificationMethod() : null) != SigninWithEmailResponse.VerificationMethod.EmailOtp || pendingAuthenticationToken == null) {
                                    userId = signinWithEmailResponse != null ? signinWithEmailResponse.getUserId() : null;
                                    if (userId != null) {
                                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: email sign up success, userId=".concat(userId));
                                        AbstractC1719c abstractC1719c = AbstractC1719c.c.f11903c;
                                        authenticatorRepository$signUpWithEmail$1.f11764d = str6;
                                        authenticatorRepository$signUpWithEmail$1.f11765e = null;
                                        authenticatorRepository$signUpWithEmail$1.f11766i = null;
                                        authenticatorRepository$signUpWithEmail$1.f11767v = c1711d2;
                                        authenticatorRepository$signUpWithEmail$1.f11768w = null;
                                        authenticatorRepository$signUpWithEmail$1.f11755A = null;
                                        authenticatorRepository$signUpWithEmail$1.f11756B = null;
                                        authenticatorRepository$signUpWithEmail$1.f11757L = null;
                                        authenticatorRepository$signUpWithEmail$1.f11758M = null;
                                        authenticatorRepository$signUpWithEmail$1.f11759N = userId;
                                        authenticatorRepository$signUpWithEmail$1.f11760O = i2;
                                        authenticatorRepository$signUpWithEmail$1.f11763R = 3;
                                        if (m5036H(abstractC1719c, i2, authenticatorRepository$signUpWithEmail$1) != obj2) {
                                            c1711d = c1711d2;
                                            str7 = str6;
                                            this._pendingVerificationPassword = null;
                                            this.pendingLinkVerification.set(new vi4(StringsKt.m15189h0(str7).toString(), c1711d.getWorkOs(), c1711d.getFlagWait().m17210e()));
                                            aVar = new AbstractC1729m.c(userId);
                                            c1711d2 = c1711d;
                                        }
                                        return obj2;
                                    }
                                    c1720d = new C1720d(C1720d.f11909e, new Integer(n55Var.f31929a.f33015v));
                                    aVar = new AbstractC1729m.a("Sign up failed. Please try again.");
                                } else {
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: email sign up requires WorkOS OTP verification");
                                    String str9 = pendingAuthenticationToken;
                                    this.pendingOtp.set(new wi4(str9, c1711d2.getWorkOs(), 0, 4, null));
                                    aVar = new AbstractC1729m.b(str9);
                                }
                            }
                            c1720d2 = c1720d;
                        }
                        c1711d3 = c1711d2;
                    } catch (Exception e2) {
                        e = e2;
                        c1711d = c1711d2;
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: email sign up error ", e.getMessage()), (Throwable) null, 4, (Object) null);
                        c1720d2 = C1720d.INSTANCE.m5216a(e);
                        aVar = new AbstractC1729m.a("Sign up failed. Please try again.");
                        c1711d3 = c1711d;
                        m5041M0(this, c1711d3, C1722f.m5255i(aVar), false, c1720d2, 4, null);
                        return aVar;
                    }
                    m5041M0(this, c1711d3, C1722f.m5255i(aVar), false, c1720d2, 4, null);
                    return aVar;
                }
                i2 = authenticatorRepository$signUpWithEmail$1.f11760O;
                String str10 = (String) authenticatorRepository$signUpWithEmail$1.f11766i;
                str4 = (String) authenticatorRepository$signUpWithEmail$1.f11765e;
                str6 = (String) authenticatorRepository$signUpWithEmail$1.f11764d;
                AbstractC3244b.m14748b(obj);
                str5 = str10;
                C1711d c1711d4 = (C1711d) obj;
                SignupWithEmailRequest signupWithEmailRequest = new SignupWithEmailRequest(str6, str4, str5, null, Boolean.valueOf(ew6.m10302a(c1711d4.getWorkOs())), 8, null);
                EmailAuthenticationApi emailAuthenticationApi = this.emailAuthService;
                authenticatorRepository$signUpWithEmail$1.f11764d = str6;
                authenticatorRepository$signUpWithEmail$1.f11765e = null;
                authenticatorRepository$signUpWithEmail$1.f11766i = null;
                authenticatorRepository$signUpWithEmail$1.f11767v = c1711d4;
                authenticatorRepository$signUpWithEmail$1.f11768w = null;
                authenticatorRepository$signUpWithEmail$1.f11760O = i2;
                authenticatorRepository$signUpWithEmail$1.f11763R = 2;
                obj = emailAuthenticationApi.signUpWithEmail(signupWithEmailRequest, authenticatorRepository$signUpWithEmail$1);
                if (obj != obj2) {
                    c1711d2 = c1711d4;
                    n55<?> n55Var2 = (n55) obj;
                    o55Var = n55Var2.f31929a;
                    if (o55Var.f33011U) {
                    }
                    c1711d3 = c1711d2;
                    m5041M0(this, c1711d3, C1722f.m5255i(aVar), false, c1720d2, 4, null);
                    return aVar;
                }
                return obj2;
            }
        }
        authenticatorRepository$signUpWithEmail$1 = new AuthenticatorRepository$signUpWithEmail$1(this, nv0Var);
        obj = authenticatorRepository$signUpWithEmail$1.f11761P;
        obj2 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$signUpWithEmail$1.f11763R;
        C1720d c1720d22 = null;
        if (i != 0) {
        }
        C1711d c1711d42 = (C1711d) obj;
        SignupWithEmailRequest signupWithEmailRequest2 = new SignupWithEmailRequest(str6, str4, str5, null, Boolean.valueOf(ew6.m10302a(c1711d42.getWorkOs())), 8, null);
        EmailAuthenticationApi emailAuthenticationApi2 = this.emailAuthService;
        authenticatorRepository$signUpWithEmail$1.f11764d = str6;
        authenticatorRepository$signUpWithEmail$1.f11765e = null;
        authenticatorRepository$signUpWithEmail$1.f11766i = null;
        authenticatorRepository$signUpWithEmail$1.f11767v = c1711d42;
        authenticatorRepository$signUpWithEmail$1.f11768w = null;
        authenticatorRepository$signUpWithEmail$1.f11760O = i2;
        authenticatorRepository$signUpWithEmail$1.f11763R = 2;
        obj = emailAuthenticationApi2.signUpWithEmail(signupWithEmailRequest2, authenticatorRepository$signUpWithEmail$1);
        if (obj != obj2) {
        }
        return obj2;
    }

    /* renamed from: h0 */
    public final StateFlow<u01> m5134h0() {
        return this.deepLinkFailure;
    }

    /* renamed from: j0 */
    public final SharedFlow<nb1> m5135j0() {
        return this.deviceCodeFailedEvent;
    }

    /* renamed from: k0 */
    public final SharedFlow<Unit> m5136k0() {
        return this.explicitSignOutEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5137l0(String str, nv0<? super Map<String, String>> nv0Var) {
        AuthenticatorRepository$getGrpcRequestHeaders$1 authenticatorRepository$getGrpcRequestHeaders$1;
        int i;
        if (nv0Var instanceof AuthenticatorRepository$getGrpcRequestHeaders$1) {
            authenticatorRepository$getGrpcRequestHeaders$1 = (AuthenticatorRepository$getGrpcRequestHeaders$1) nv0Var;
            int i2 = authenticatorRepository$getGrpcRequestHeaders$1.f11684w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$getGrpcRequestHeaders$1.f11684w = i2 - Integer.MIN_VALUE;
                Object obj = authenticatorRepository$getGrpcRequestHeaders$1.f11682i;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = authenticatorRepository$getGrpcRequestHeaders$1.f11684w;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    SessionCoordinator sessionCoordinator = this.session;
                    authenticatorRepository$getGrpcRequestHeaders$1.f11680d = str;
                    authenticatorRepository$getGrpcRequestHeaders$1.f11681e = this;
                    authenticatorRepository$getGrpcRequestHeaders$1.f11684w = 1;
                    obj = sessionCoordinator.m5515s0(authenticatorRepository$getGrpcRequestHeaders$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = (AuthenticatorRepository) authenticatorRepository$getGrpcRequestHeaders$1.f11681e;
                    str = (String) authenticatorRepository$getGrpcRequestHeaders$1.f11680d;
                    AbstractC3244b.m14748b(obj);
                }
                return this.m5147v0((String) obj, str);
            }
        }
        authenticatorRepository$getGrpcRequestHeaders$1 = new AuthenticatorRepository$getGrpcRequestHeaders$1(this, nv0Var);
        Object obj2 = authenticatorRepository$getGrpcRequestHeaders$1.f11682i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$getGrpcRequestHeaders$1.f11684w;
        if (i != 0) {
        }
        return this.m5147v0((String) obj2, str);
    }

    /* renamed from: n0 */
    public final long m5138n0() {
        C1708a c1708a = this.lastAuthDeepLink;
        if (c1708a != null) {
            return c1708a.m5153e();
        }
        return 0L;
    }

    /* renamed from: n1 */
    public final Object m5139n1(String str, String str2, nv0<? super Boolean> nv0Var) {
        return this.session.m5512l2(str, str2, nv0Var);
    }

    /* renamed from: o0 */
    public final SharedFlow<Unit> m5140o0() {
        return this.sessionExpiredEvent;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0094, code lost:
    
        if (r0 == r4) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a5, code lost:
    
        if (r5 == r4) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a7, code lost:
    
        return r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0 A[Catch: Exception -> 0x006d, CancellationException -> 0x01ff, TRY_ENTER, TryCatch #0 {CancellationException -> 0x01ff, blocks: (B:14:0x004a, B:16:0x01a8, B:18:0x01b0, B:21:0x01c7, B:32:0x0069, B:34:0x0098, B:36:0x009a, B:38:0x00a0, B:40:0x00ae, B:42:0x00b6, B:43:0x00bc, B:45:0x00dd, B:47:0x00e5, B:48:0x00eb, B:54:0x0100, B:56:0x0106, B:58:0x010c, B:60:0x0130, B:62:0x0140, B:64:0x0148, B:66:0x0150, B:69:0x015a, B:71:0x0162, B:73:0x016a, B:75:0x0174, B:76:0x017a, B:79:0x01a1, B:99:0x0075, B:102:0x0081, B:103:0x0084, B:105:0x008a), top: B:8:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100 A[Catch: Exception -> 0x01cf, CancellationException -> 0x01ff, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x01ff, blocks: (B:14:0x004a, B:16:0x01a8, B:18:0x01b0, B:21:0x01c7, B:32:0x0069, B:34:0x0098, B:36:0x009a, B:38:0x00a0, B:40:0x00ae, B:42:0x00b6, B:43:0x00bc, B:45:0x00dd, B:47:0x00e5, B:48:0x00eb, B:54:0x0100, B:56:0x0106, B:58:0x010c, B:60:0x0130, B:62:0x0140, B:64:0x0148, B:66:0x0150, B:69:0x015a, B:71:0x0162, B:73:0x016a, B:75:0x0174, B:76:0x017a, B:79:0x01a1, B:99:0x0075, B:102:0x0081, B:103:0x0084, B:105:0x008a), top: B:8:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x006f  */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, java.lang.String] */
    /* renamed from: o1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5141o1(String str, String str2, nv0<? super AbstractC1732p> nv0Var) {
        AuthenticatorRepository$verifyEmailOtp$1 authenticatorRepository$verifyEmailOtp$1;
        String str3;
        String str4;
        Throwable th;
        String str5;
        Throwable th2;
        o55 o55Var;
        int i;
        Object m5516z1;
        String error;
        String str6;
        try {
            try {
                try {
                    try {
                        if (nv0Var instanceof AuthenticatorRepository$verifyEmailOtp$1) {
                            authenticatorRepository$verifyEmailOtp$1 = (AuthenticatorRepository$verifyEmailOtp$1) nv0Var;
                            int i2 = authenticatorRepository$verifyEmailOtp$1.f11801M;
                            if ((i2 & Integer.MIN_VALUE) != 0) {
                                authenticatorRepository$verifyEmailOtp$1.f11801M = i2 - Integer.MIN_VALUE;
                                AuthenticatorRepository$verifyEmailOtp$1 authenticatorRepository$verifyEmailOtp$12 = authenticatorRepository$verifyEmailOtp$1;
                                Object obj = authenticatorRepository$verifyEmailOtp$12.f11799B;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                                str3 = authenticatorRepository$verifyEmailOtp$12.f11801M;
                                if (str3 != 0) {
                                    AbstractC3244b.m14748b(obj);
                                    m5114R();
                                    try {
                                        try {
                                            VerifyEmailOtpRequest verifyEmailOtpRequest = new VerifyEmailOtpRequest(str, str2, null, 4, null);
                                            AuthenticationApi authenticationApi = this.emailWorkOsAuthService;
                                            authenticatorRepository$verifyEmailOtp$12.f11802d = null;
                                            String str7 = str2;
                                            authenticatorRepository$verifyEmailOtp$12.f11803e = str7;
                                            authenticatorRepository$verifyEmailOtp$12.f11804i = null;
                                            authenticatorRepository$verifyEmailOtp$12.f11801M = 1;
                                            obj = authenticationApi.verifyEmailOtp(verifyEmailOtpRequest, authenticatorRepository$verifyEmailOtp$12);
                                            str3 = str7;
                                        } catch (Exception e) {
                                            e = e;
                                            th = null;
                                            str4 = str2;
                                            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: verify-email-otp error ", e.getMessage()), th, 4, (Object) th);
                                            m5050T(C3958zu.f44764u, str4);
                                            return new AbstractC1732p.a("Failed to verify the code. Please try again.");
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        str3 = str2;
                                        th = null;
                                        str4 = str3;
                                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: verify-email-otp error ", e.getMessage()), th, 4, (Object) th);
                                        m5050T(C3958zu.f44764u, str4);
                                        return new AbstractC1732p.a("Failed to verify the code. Please try again.");
                                    }
                                } else {
                                    if (str3 != 1) {
                                        if (str3 != 2) {
                                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        str5 = (String) authenticatorRepository$verifyEmailOtp$12.f11803e;
                                        try {
                                            AbstractC3244b.m14748b(obj);
                                            m5516z1 = obj;
                                            i = 2;
                                            str6 = 0;
                                            if (!((Boolean) m5516z1).booleanValue()) {
                                                return new AbstractC1732p.a(f11522j0);
                                            }
                                            this._pendingVerificationPassword = str6;
                                            AtomicReference<wi4> atomicReference = this.pendingOtp;
                                            C2382fv c2382fv = new C2382fv(i);
                                            c2382fv.f18504b = str5;
                                            VarHandle.storeStoreFence();
                                            atomicReference.getAndUpdate(c2382fv);
                                            return AbstractC1732p.b.f11961a;
                                        } catch (Exception e3) {
                                            e = e3;
                                            str3 = str5;
                                            th = null;
                                            str4 = str3;
                                            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: verify-email-otp error ", e.getMessage()), th, 4, (Object) th);
                                            m5050T(C3958zu.f44764u, str4);
                                            return new AbstractC1732p.a("Failed to verify the code. Please try again.");
                                        }
                                    }
                                    String str8 = (String) authenticatorRepository$verifyEmailOtp$12.f11803e;
                                    AbstractC3244b.m14748b(obj);
                                    str3 = str8;
                                }
                                n55 n55Var = (n55) obj;
                                o55Var = n55Var.f31929a;
                                if (o55Var.f33011U) {
                                    int i3 = o55Var.f33015v;
                                    ApiErrorResponse m5034F = m5034F(n55Var, "verify-otp");
                                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: verify-otp failed code=" + i3 + " error=" + (m5034F != null ? m5034F.getError() : null) + " detail=" + (m5034F != null ? m5034F.getDetailCode() : null), (Throwable) null, 4, (Object) null);
                                    VerifyOtpFailure m5266j = C1724h.m5266j(i3, m5034F != null ? m5034F.getError() : null, m5034F != null ? m5034F.getDetailCode() : null);
                                    m5050T(C1722f.m5256j(m5266j), str3);
                                    return new AbstractC1732p.a(m5266j.getMessage());
                                }
                                SigninWithEmailResponse signinWithEmailResponse = (SigninWithEmailResponse) n55Var.f31930b;
                                if (signinWithEmailResponse != null && (error = signinWithEmailResponse.getError()) != null) {
                                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: verify-email-otp returned error: ".concat(error), (Throwable) null, 4, (Object) null);
                                    VerifyOtpFailure m5267k = C1724h.m5267k(n55Var.f31929a.f33015v, error, null, 4, null);
                                    m5050T(C1722f.m5256j(m5267k), str3);
                                    return new AbstractC1732p.a(m5267k.getMessage());
                                }
                                dw6 m10303b = ew6.m10303b(this.pendingOtp.get(), str3);
                                SessionCoordinator sessionCoordinator = this.session;
                                String accessToken = signinWithEmailResponse != null ? signinWithEmailResponse.getAccessToken() : null;
                                String refreshToken = signinWithEmailResponse != null ? signinWithEmailResponse.getRefreshToken() : null;
                                String userId = signinWithEmailResponse != null ? signinWithEmailResponse.getUserId() : null;
                                UserMetadata m11447c = fw6.m11447c(signinWithEmailResponse != null ? signinWithEmailResponse.getEmail() : null, signinWithEmailResponse != null ? signinWithEmailResponse.getFirstName() : null, signinWithEmailResponse != null ? signinWithEmailResponse.getLastName() : null, signinWithEmailResponse != null ? signinWithEmailResponse.getAvatarUrl() : null);
                                authenticatorRepository$verifyEmailOtp$12.f11802d = null;
                                authenticatorRepository$verifyEmailOtp$12.f11803e = str3;
                                authenticatorRepository$verifyEmailOtp$12.f11804i = null;
                                authenticatorRepository$verifyEmailOtp$12.f11805v = null;
                                authenticatorRepository$verifyEmailOtp$12.f11806w = null;
                                authenticatorRepository$verifyEmailOtp$12.f11798A = null;
                                authenticatorRepository$verifyEmailOtp$12.f11801M = 2;
                                i = 2;
                                String str9 = accessToken;
                                str5 = str3;
                                th2 = null;
                                try {
                                    m5516z1 = sessionCoordinator.m5516z1(str9, refreshToken, userId, "otp", m10303b, m11447c, (r22 & 64) != 0, (r22 & 128) != 0 ? null : null, authenticatorRepository$verifyEmailOtp$12);
                                    str6 = th2;
                                } catch (Exception e4) {
                                    e = e4;
                                    str4 = str5;
                                    th = th2;
                                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: verify-email-otp error ", e.getMessage()), th, 4, (Object) th);
                                    m5050T(C3958zu.f44764u, str4);
                                    return new AbstractC1732p.a("Failed to verify the code. Please try again.");
                                }
                            }
                        }
                        o55Var = n55Var.f31929a;
                        if (o55Var.f33011U) {
                        }
                    } catch (Exception e5) {
                        e = e5;
                        str5 = str3;
                        th2 = null;
                    }
                    n55 n55Var2 = (n55) obj;
                } catch (Exception e6) {
                    e = e6;
                    th = null;
                    str4 = str3;
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: verify-email-otp error ", e.getMessage()), th, 4, (Object) th);
                    m5050T(C3958zu.f44764u, str4);
                    return new AbstractC1732p.a("Failed to verify the code. Please try again.");
                }
                if (str3 != 0) {
                }
            } catch (CancellationException e7) {
                throw e7;
            }
        } catch (Exception e8) {
            e = e8;
        }
        authenticatorRepository$verifyEmailOtp$1 = new AuthenticatorRepository$verifyEmailOtp$1(this, nv0Var);
        AuthenticatorRepository$verifyEmailOtp$1 authenticatorRepository$verifyEmailOtp$122 = authenticatorRepository$verifyEmailOtp$1;
        Object obj2 = authenticatorRepository$verifyEmailOtp$122.f11799B;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        str3 = authenticatorRepository$verifyEmailOtp$122.f11801M;
    }

    /* renamed from: q0 */
    public final String m5142q0() {
        return this.session.m5502Y0();
    }

    /* renamed from: r0 */
    public final Object m5143r0(nv0<? super String> nv0Var) {
        return this.session.m5503Z0(nv0Var);
    }

    /* renamed from: s0 */
    public final UserMetadata m5144s0() {
        return this.session.m5504a1();
    }

    /* renamed from: t0 */
    public final StateFlow<UserMetadata> m5145t0() {
        return this.userMetadataStateFlow;
    }

    /* renamed from: u0 */
    public final xk6 m5146u0() {
        return this.session.m5506c1();
    }

    /* renamed from: v0 */
    public final Map<String, String> m5147v0(String accessToken, String modelId) {
        modelId.getClass();
        if (accessToken == null) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#gRPC no supabase access token");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (accessToken != null) {
            linkedHashMap.put("authorization", "Bearer ".concat(accessToken));
        }
        linkedHashMap.put("baseten-model-id", "model-" + modelId);
        linkedHashMap.put(bv6.GRPC_KEY, bv6.f8203a.m2742d());
        return linkedHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ae, code lost:
    
        if (r0.m5507f1(r12, r13, r2) == r3) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5148y0(String str, String str2, nv0<? super Unit> nv0Var) {
        AuthenticatorRepository$handleAuthSuccess$1 authenticatorRepository$handleAuthSuccess$1;
        int i;
        long longValue;
        String str3;
        String str4;
        C1708a c1708a;
        C1710c m5079m1;
        TokenProvider m14480m;
        TokenProvider tokenProvider;
        C1710c c1710c;
        if (nv0Var instanceof AuthenticatorRepository$handleAuthSuccess$1) {
            authenticatorRepository$handleAuthSuccess$1 = (AuthenticatorRepository$handleAuthSuccess$1) nv0Var;
            int i2 = authenticatorRepository$handleAuthSuccess$1.f11700Q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                authenticatorRepository$handleAuthSuccess$1.f11700Q = i2 - Integer.MIN_VALUE;
                Object obj = authenticatorRepository$handleAuthSuccess$1.f11698O;
                Object obj2 = CoroutineSingletons.f27361d;
                i = authenticatorRepository$handleAuthSuccess$1.f11700Q;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    C1708a c1708a2 = this.lastAuthDeepLink;
                    longValue = ((Number) this.wallClock.invoke()).longValue();
                    CoroutineDispatcher coroutineDispatcher = this.io;
                    AuthenticatorRepository$handleAuthSuccess$2 authenticatorRepository$handleAuthSuccess$2 = new AuthenticatorRepository$handleAuthSuccess$2(this, longValue, null);
                    str3 = str;
                    authenticatorRepository$handleAuthSuccess$1.f11701d = str3;
                    str4 = str2;
                    authenticatorRepository$handleAuthSuccess$1.f11702e = str4;
                    authenticatorRepository$handleAuthSuccess$1.f11703i = c1708a2;
                    authenticatorRepository$handleAuthSuccess$1.f11696M = longValue;
                    authenticatorRepository$handleAuthSuccess$1.f11700Q = 1;
                    Object m15243g = BuildersKt.m15243g(coroutineDispatcher, authenticatorRepository$handleAuthSuccess$2, authenticatorRepository$handleAuthSuccess$1);
                    if (m15243g != obj2) {
                        c1708a = c1708a2;
                        obj = m15243g;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i == 2) {
                        c1710c = (C1710c) authenticatorRepository$handleAuthSuccess$1.f11694B;
                        c1708a = (C1708a) authenticatorRepository$handleAuthSuccess$1.f11703i;
                        AbstractC3244b.m14748b(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            m5039K0(f11522j0, c1710c.m5171h(), c1708a);
                        }
                        return Unit.f27308a;
                    }
                    if (i != 3) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                longValue = authenticatorRepository$handleAuthSuccess$1.f11696M;
                c1708a = (C1708a) authenticatorRepository$handleAuthSuccess$1.f11703i;
                String str5 = (String) authenticatorRepository$handleAuthSuccess$1.f11702e;
                String str6 = (String) authenticatorRepository$handleAuthSuccess$1.f11701d;
                AbstractC3244b.m14748b(obj);
                str4 = str5;
                str3 = str6;
                Pair pair = (Pair) obj;
                C3410lu c3410lu = (C3410lu) pair.f27293d;
                boolean booleanValue = ((Boolean) pair.f27294e).booleanValue();
                m5114R();
                m5079m1 = c3410lu == null ? m5079m1(c3410lu, longValue) : null;
                C1710c c1710c2 = (m5079m1 != null || m5079m1.m5170g()) ? null : m5079m1;
                if (m5079m1 != null || !m5079m1.m5170g()) {
                    m5079m1 = null;
                }
                m14480m = jz2.m14480m(jz2.m14476i(str3), null, 2, null);
                tokenProvider = TokenProvider.f12565v;
                if (m14480m == tokenProvider || m5079m1 == null) {
                    if (m14480m == TokenProvider.f12564i && c1710c2 != null) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth deep-link tokens arrived after their /authkit sign-in expired; refused", (Throwable) null, 4, (Object) null);
                        m5049S0(f11520h0, c1710c2.m5171h(), c1708a, f11516d0);
                    } else if (m14480m != tokenProvider) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth WorkOS deep-link tokens with no /authkit sign-in pending; refused", (Throwable) null, 4, (Object) null);
                        m5049S0(f11519g0, null, c1708a, f11514b0);
                    } else if (m14480m == null && m5079m1 != null) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth /authkit deep-link tokens carry an issuer off the allowlist; refused", (Throwable) null, 4, (Object) null);
                        m5049S0(f11518f0, m5079m1.m5171h(), c1708a, f11515c0);
                    } else if (booleanValue) {
                        SessionCoordinator sessionCoordinator = this.session;
                        authenticatorRepository$handleAuthSuccess$1.f11701d = null;
                        authenticatorRepository$handleAuthSuccess$1.f11702e = null;
                        authenticatorRepository$handleAuthSuccess$1.f11703i = null;
                        authenticatorRepository$handleAuthSuccess$1.f11704v = null;
                        authenticatorRepository$handleAuthSuccess$1.f11705w = null;
                        authenticatorRepository$handleAuthSuccess$1.f11693A = null;
                        authenticatorRepository$handleAuthSuccess$1.f11694B = null;
                        authenticatorRepository$handleAuthSuccess$1.f11695L = null;
                        authenticatorRepository$handleAuthSuccess$1.f11696M = longValue;
                        authenticatorRepository$handleAuthSuccess$1.f11697N = booleanValue;
                        authenticatorRepository$handleAuthSuccess$1.f11700Q = 3;
                    } else {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth deep-link tokens with no native sign-in pending; refused", (Throwable) null, 4, (Object) null);
                        m5049S0(f11521i0, null, c1708a, f11514b0);
                    }
                    return Unit.f27308a;
                }
                dw6 m5169f = m5079m1.m5169f();
                authenticatorRepository$handleAuthSuccess$1.f11701d = null;
                authenticatorRepository$handleAuthSuccess$1.f11702e = null;
                authenticatorRepository$handleAuthSuccess$1.f11703i = c1708a;
                authenticatorRepository$handleAuthSuccess$1.f11704v = null;
                authenticatorRepository$handleAuthSuccess$1.f11705w = null;
                authenticatorRepository$handleAuthSuccess$1.f11693A = null;
                authenticatorRepository$handleAuthSuccess$1.f11694B = m5079m1;
                authenticatorRepository$handleAuthSuccess$1.f11695L = null;
                authenticatorRepository$handleAuthSuccess$1.f11696M = longValue;
                authenticatorRepository$handleAuthSuccess$1.f11697N = booleanValue;
                authenticatorRepository$handleAuthSuccess$1.f11700Q = 2;
                obj = m5032D(str3, str4, m5169f, authenticatorRepository$handleAuthSuccess$1);
                if (obj != obj2) {
                    c1710c = m5079m1;
                    if (!((Boolean) obj).booleanValue()) {
                    }
                    return Unit.f27308a;
                }
                return obj2;
            }
        }
        authenticatorRepository$handleAuthSuccess$1 = new AuthenticatorRepository$handleAuthSuccess$1(this, nv0Var);
        Object obj3 = authenticatorRepository$handleAuthSuccess$1.f11698O;
        Object obj22 = CoroutineSingletons.f27361d;
        i = authenticatorRepository$handleAuthSuccess$1.f11700Q;
        if (i != 0) {
        }
        Pair pair2 = (Pair) obj3;
        C3410lu c3410lu2 = (C3410lu) pair2.f27293d;
        boolean booleanValue2 = ((Boolean) pair2.f27294e).booleanValue();
        m5114R();
        if (c3410lu2 == null) {
        }
        if (m5079m1 != null) {
        }
        if (m5079m1 != null) {
        }
        m5079m1 = null;
        m14480m = jz2.m14480m(jz2.m14476i(str3), null, 2, null);
        tokenProvider = TokenProvider.f12565v;
        if (m14480m == tokenProvider) {
        }
        if (m14480m == TokenProvider.f12564i) {
        }
        if (m14480m != tokenProvider) {
        }
        return Unit.f27308a;
    }

    public /* synthetic */ AuthenticatorRepository(Context context, SupabaseProvider supabaseProvider, ts2 ts2Var, EnterpriseIpBlockInterceptor enterpriseIpBlockInterceptor, x63 x63Var, n53 n53Var, x63 x63Var2, x63 x63Var3, x63 x63Var4, rz3 rz3Var, C3210ju c3210ju, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, supabaseProvider, ts2Var, enterpriseIpBlockInterceptor, x63Var, n53Var, x63Var2, x63Var3, x63Var4, rz3Var, c3210ju, coroutineScope, coroutineDispatcher, (i & 8192) != 0 ? C17071.f11575d : function0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthenticatorRepository(Context context, SupabaseProvider supabaseProvider, ts2 ts2Var, EnterpriseIpBlockInterceptor enterpriseIpBlockInterceptor, x63 x63Var, n53 n53Var, x63 x63Var2, x63 x63Var3, x63 x63Var4, rz3 rz3Var, C3210ju c3210ju) {
        this(context, supabaseProvider, ts2Var, enterpriseIpBlockInterceptor, x63Var, n53Var, x63Var2, x63Var3, x63Var4, rz3Var, c3210ju, null, DefaultIoScheduler.f29260e, null, 8192, null);
        context.getClass();
        supabaseProvider.getClass();
        ts2Var.getClass();
        enterpriseIpBlockInterceptor.getClass();
        x63Var.getClass();
        n53Var.getClass();
        x63Var2.getClass();
        x63Var3.getClass();
        x63Var4.getClass();
        rz3Var.getClass();
        c3210ju.getClass();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
    }
}

// ===== FILE: com/wispr/auth/BearerRefresher.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/auth/BearerRefresher;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BearerRefresher {

    /* renamed from: d */
    public static final BearerRefresher f11807d = new BearerRefresher("WORKOS_PRIMARY", 0);

    /* renamed from: e */
    public static final BearerRefresher f11808e = new BearerRefresher("SUPABASE", 1);

    /* renamed from: i */
    private static final /* synthetic */ BearerRefresher[] f11809i;

    /* renamed from: v */
    private static final /* synthetic */ qm1 f11810v;

    static {
        BearerRefresher[] m5176b = m5176b();
        f11809i = m5176b;
        f11810v = AbstractC3261a.m14855a(m5176b);
    }

    private BearerRefresher(String str, int i) {
    }

    /* renamed from: b */
    private static final /* synthetic */ BearerRefresher[] m5176b() {
        return new BearerRefresher[]{f11807d, f11808e};
    }

    /* renamed from: c */
    public static qm1 m5177c() {
        return f11810v;
    }

    public static BearerRefresher valueOf(String str) {
        return (BearerRefresher) Enum.valueOf(BearerRefresher.class, str);
    }

    public static BearerRefresher[] values() {
        return (BearerRefresher[]) f11809i.clone();
    }
}

// ===== FILE: com/wispr/auth/C1717a.java =====
package com.wispr.auth;

import com.wispr.auth.AbstractC1719c;
import com.wispr.auth.InterfaceC1718b;
import com.wispr.auth.workos.WorkOsAuthClient;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p000.C2213cu;
import p000.C3916yp;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a5\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n\"\u0014\u0010\u0010\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m14736d2 = {"", "", "pathSegments", "", "queryParameterNames", "reason", "Lcom/wispr/auth/b;", "a", "(Ljava/util/List;Ljava/util/Set;Ljava/lang/String;)Lcom/wispr/auth/b;", "Lcom/wispr/auth/c;", "Ljava/util/Set;", "BROWSER_SIGN_IN_PROVIDERS", "b", "TOKEN_PARAMETERS", "c", "Ljava/lang/String;", "ERROR_SEGMENT", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.a */
/* loaded from: classes2.dex */
public final class C1717a {

    /* renamed from: a */
    private static final Set<AbstractC1719c> f11887a = C3916yp.m21332P(new AbstractC1719c[]{AbstractC1719c.d.f11904c, AbstractC1719c.a.f11902c, AbstractC1719c.e.f11905c, AbstractC1719c.f.f11906c});

    /* renamed from: b */
    private static final Set<String> f11888b = C3916yp.m21332P(new String[]{"access_token", WorkOsAuthClient.f12577i});

    /* renamed from: c */
    private static final String f11889c = "error";

    /* renamed from: a */
    public static final InterfaceC1718b m5199a(List<String> list, Set<String> set, String str) {
        list.getClass();
        set.getClass();
        if (!Intrinsics.m14858c(CollectionsKt.m14759P(1, list), "error")) {
            return null;
        }
        if (list.size() != 2) {
            return new InterfaceC1718b.b("unexpected_path");
        }
        AbstractC1719c m5209a = AbstractC1719c.INSTANCE.m5209a(list.get(0));
        if (m5209a != null) {
            AbstractC1719c abstractC1719c = f11887a.contains(m5209a) ? m5209a : null;
            if (abstractC1719c != null) {
                Set<String> set2 = set;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    Iterator<T> it = set2.iterator();
                    while (it.hasNext()) {
                        if (f11888b.contains((String) it.next())) {
                            return new InterfaceC1718b.b("carries_tokens");
                        }
                    }
                }
                return new InterfaceC1718b.c(new C2213cu(abstractC1719c, AuthLinkFailureReason.INSTANCE.m4999a(str)));
            }
        }
        return new InterfaceC1718b.b("unknown_provider");
    }
}

// ===== FILE: com/wispr/auth/C1720d.java =====
package com.wispr.auth;

import com.squareup.moshi.JsonEncodingException;
import com.wispr.flowapp.navigation.AppNavViewModel;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.C3958zu;
import p000.o35;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u0000 \f2\u00020\u0001:\u0001\bB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/auth/d;", "", "", "reason", "", "httpCode", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "a", "()Ljava/lang/String;", "b", "()Ljava/lang/Integer;", "c", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/wispr/auth/d;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "Ljava/lang/Integer;", "e", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.d */
/* loaded from: classes2.dex */
public final /* data */ class C1720d {

    /* renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final String f11908d = "error_body";

    /* renamed from: e */
    public static final String f11909e = "empty_body";

    /* renamed from: f */
    public static final String f11910f = "missing_location";

    /* renamed from: g */
    public static final String f11911g = "sso_not_configured";

    /* renamed from: h */
    public static final String f11912h = "unexpected_status";

    /* renamed from: i */
    public static final String f11913i = "interrupted";

    /* renamed from: j */
    public static final String f11914j = "cancelled";

    /* renamed from: k */
    private static final int f11915k = 429;

    /* renamed from: l */
    private static final int f11916l = 500;

    /* renamed from: a, reason: from kotlin metadata */
    private final String reason;

    /* renamed from: b, reason: from kotlin metadata */
    private final Integer httpCode;

    public C1720d(String str, Integer num) {
        str.getClass();
        this.reason = str;
        this.httpCode = num;
    }

    /* renamed from: d */
    public static /* synthetic */ C1720d m5210d(C1720d c1720d, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c1720d.reason;
        }
        if ((i & 2) != 0) {
            num = c1720d.httpCode;
        }
        return c1720d.m5213c(str, num);
    }

    /* renamed from: a, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getHttpCode() {
        return this.httpCode;
    }

    /* renamed from: c */
    public final C1720d m5213c(String reason, Integer httpCode) {
        reason.getClass();
        return new C1720d(reason, httpCode);
    }

    /* renamed from: e */
    public final Integer m5214e() {
        return this.httpCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C1720d)) {
            return false;
        }
        C1720d c1720d = (C1720d) other;
        return Intrinsics.m14858c(this.reason, c1720d.reason) && Intrinsics.m14858c(this.httpCode, c1720d.httpCode);
    }

    /* renamed from: f */
    public final String m5215f() {
        return this.reason;
    }

    public int hashCode() {
        int hashCode = this.reason.hashCode() * 31;
        Integer num = this.httpCode;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "AuthRequestFailure(reason=" + this.reason + ", httpCode=" + this.httpCode + ")";
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/auth/d$a;", "", "<init>", "()V", "", "code", "Lcom/wispr/auth/d;", "c", "(I)Lcom/wispr/auth/d;", "", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "a", "(Ljava/lang/Throwable;)Lcom/wispr/auth/d;", "b", "", "ERROR_BODY", "Ljava/lang/String;", "EMPTY_BODY", "MISSING_LOCATION", "SSO_NOT_CONFIGURED", "UNEXPECTED_STATUS", "INTERRUPTED", "CANCELLED", "HTTP_TOO_MANY_REQUESTS", "I", "HTTP_SERVER_ERROR", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final C1720d m5216a(Throwable error) {
            error.getClass();
            return new C1720d((!o35.m17373e(error) || (error instanceof JsonEncodingException)) ? "exception" : C3958zu.f44764u, null, 2, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public final C1720d m5217b(Throwable error) {
            error.getClass();
            if (!(error instanceof CancellationException)) {
                return m5216a(error);
            }
            return new C1720d("cancelled", null, 2, 0 == true ? 1 : 0);
        }

        /* renamed from: c */
        public final C1720d m5218c(int code) {
            return new C1720d(code == C1720d.f11915k ? "rate_limited" : code >= 500 ? "server_error" : "rejected", Integer.valueOf(code));
        }

        private Companion() {
        }
    }

    public /* synthetic */ C1720d(String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num);
    }
}

// ===== FILE: com/wispr/auth/C1722f.java =====
package com.wispr.auth;

import com.wispr.auth.AbstractC1721e;
import com.wispr.auth.AbstractC1726j;
import com.wispr.auth.AbstractC1729m;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.flowapp.sentry.JourneyOutcome;
import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import p000.C3958zu;
import p000.nw1;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\\\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001ae\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010(\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020'H\u0000¢\u0006\u0004\b(\u0010)\u001a\u0019\u0010+\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b+\u0010,¨\u0006-"}, m14736d2 = {"", "capabilityOn", "flagsReady", "h", "(ZZ)Z", "", "waitMs", "", "d", "(J)Ljava/lang/String;", "Lcom/wispr/auth/e;", "result", "a", "(Lcom/wispr/auth/e;)Ljava/lang/String;", "Lcom/wispr/auth/m;", "i", "(Lcom/wispr/auth/m;)Ljava/lang/String;", "Lcom/wispr/auth/e$c;", "Lcom/wispr/auth/d;", "e", "(Lcom/wispr/auth/e$c;)Lcom/wispr/auth/d;", "surface", "workosCapable", "variant", "Lnw1;", "flagWait", AuthSignalTelemetry.C1705a.OUTCOME, "attemptId", "failureReason", "", "httpCode", "", "", "b", "(Ljava/lang/String;ZLjava/lang/String;Lnw1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Ljava/util/Map;", "Lcom/wispr/auth/VerifyOtpFailure;", JourneyOutcome.FAILURE, "j", "(Lcom/wispr/auth/VerifyOtpFailure;)Ljava/lang/String;", "Lcom/wispr/auth/j;", "f", "(Lcom/wispr/auth/j;)Ljava/lang/String;", "sendIndex", "g", "(Ljava/lang/Integer;)Ljava/lang/String;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.f */
/* loaded from: classes2.dex */
public final class C1722f {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.auth.f$a */
    public static final /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f11930a;

        static {
            int[] iArr = new int[VerifyOtpFailure.values().length];
            try {
                iArr[VerifyOtpFailure.f11882e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VerifyOtpFailure.f11883i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VerifyOtpFailure.f11884v.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VerifyOtpFailure.f11885w.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VerifyOtpFailure.f11876A.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VerifyOtpFailure.f11877B.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VerifyOtpFailure.f11878L.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[VerifyOtpFailure.f11879M.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f11930a = iArr;
        }
    }

    /* renamed from: a */
    public static final String m5247a(AbstractC1721e abstractC1721e) {
        abstractC1721e.getClass();
        Objects.checkIndex(0, 6);
        if (abstractC1721e != null) {
            if (abstractC1721e instanceof AbstractC1721e.a) {
                return C3958zu.f44756m;
            }
            if (abstractC1721e instanceof AbstractC1721e.e) {
                return C3958zu.f44757n;
            }
            if (abstractC1721e instanceof AbstractC1721e.d) {
                return C3958zu.f44754k;
            }
            if (abstractC1721e instanceof AbstractC1721e.b) {
                return C3958zu.f44753j;
            }
            if (abstractC1721e instanceof AbstractC1721e.c) {
                return "failed";
            }
        }
        ra0.m18540d();
        return null;
    }

    /* renamed from: b */
    public static final Map<String, Object> m5248b(String str, boolean z, String str2, nw1 nw1Var, String str3, String str4, String str5, Integer num) {
        str.getClass();
        nw1Var.getClass();
        str3.getClass();
        str4.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AnalyticsEvent.Property.AUTH_SURFACE.getKey(), str);
        mapBuilder.put(AnalyticsEvent.Property.WORKOS_CAPABLE.getKey(), Boolean.valueOf(z));
        String key = AnalyticsEvent.Property.VARIANT.getKey();
        if (str2 == null) {
            str2 = "unknown";
        }
        mapBuilder.put(key, str2);
        mapBuilder.put(AnalyticsEvent.Property.FLAGS_READY.getKey(), Boolean.valueOf(nw1Var.m17210e()));
        mapBuilder.put(AnalyticsEvent.Property.FLAG_WAIT_MS.getKey(), m5250d(nw1Var.m17211f()));
        mapBuilder.put(AnalyticsEvent.Property.OUTCOME.getKey(), str3);
        mapBuilder.put(AnalyticsEvent.Property.ATTEMPT_ID.getKey(), str4);
        if (str5 != null) {
            mapBuilder.put(AnalyticsEvent.Property.FAILURE_REASON.getKey(), str5);
        }
        if (num != null) {
            mapBuilder.put(AnalyticsEvent.Property.AUTH_HTTP_CODE.getKey(), Integer.valueOf(num.intValue()));
        }
        return mapBuilder.m14824b();
    }

    /* renamed from: c */
    public static /* synthetic */ Map m5249c(String str, boolean z, String str2, nw1 nw1Var, String str3, String str4, String str5, Integer num, int i, Object obj) {
        if ((i & 64) != 0) {
            str5 = null;
        }
        if ((i & 128) != 0) {
            num = null;
        }
        return m5248b(str, z, str2, nw1Var, str3, str4, str5, num);
    }

    /* renamed from: d */
    public static final String m5250d(long j) {
        return j <= 0 ? "0" : j < 500 ? "lt_500" : j < 1000 ? "lt_1000" : j < 2000 ? "lt_2000" : "2000_plus";
    }

    /* renamed from: e */
    public static final C1720d m5251e(AbstractC1721e.c cVar) {
        cVar.getClass();
        String m5238j = cVar.m5238j();
        if (m5238j != null) {
            return new C1720d(m5238j, cVar.m5235g());
        }
        return null;
    }

    /* renamed from: f */
    public static final String m5252f(AbstractC1726j abstractC1726j) {
        abstractC1726j.getClass();
        if (Intrinsics.m14858c(abstractC1726j, AbstractC1726j.c.f11942a)) {
            return "sent";
        }
        if (abstractC1726j instanceof AbstractC1726j.b) {
            return "rate_limited";
        }
        if (Intrinsics.m14858c(abstractC1726j, AbstractC1726j.d.f11943a)) {
            return "sign_in_again";
        }
        if (Intrinsics.m14858c(abstractC1726j, AbstractC1726j.a.f11940a)) {
            return "failed";
        }
        ra0.m18540d();
        return null;
    }

    /* renamed from: g */
    public static final String m5253g(Integer num) {
        if (num == null) {
            return "unknown";
        }
        if (num.intValue() >= 4) {
            return "4+";
        }
        int intValue = num.intValue();
        if (intValue < 1) {
            intValue = 1;
        }
        return String.valueOf(intValue);
    }

    /* renamed from: h */
    public static final boolean m5254h(boolean z, boolean z2) {
        return z || !z2;
    }

    /* renamed from: i */
    public static final String m5255i(AbstractC1729m abstractC1729m) {
        abstractC1729m.getClass();
        Objects.checkIndex(0, 4);
        if (abstractC1729m != null) {
            if (abstractC1729m instanceof AbstractC1729m.b) {
                return C3958zu.f44754k;
            }
            if (abstractC1729m instanceof AbstractC1729m.c) {
                return C3958zu.f44755l;
            }
            if (abstractC1729m instanceof AbstractC1729m.a) {
                return "failed";
            }
        }
        ra0.m18540d();
        return null;
    }

    /* renamed from: j */
    public static final String m5256j(VerifyOtpFailure verifyOtpFailure) {
        verifyOtpFailure.getClass();
        switch (a.f11930a[verifyOtpFailure.ordinal()]) {
            case 1:
                return "code_rejected";
            case 2:
                return "rate_limited";
            case 3:
                return "unavailable";
            case 4:
                return "sign_in_again";
            case 5:
                return "deletion_in_progress";
            case 6:
                return C1724h.f11935a;
            case 7:
                return "server_error";
            case 8:
                return "unknown";
            default:
                ra0.m18540d();
                return null;
        }
    }
}

// ===== FILE: com/wispr/auth/C1723g.java =====
package com.wispr.auth;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.Job;

/* renamed from: com.wispr.auth.g */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1723g implements Function0 {

    /* renamed from: d */
    public final /* synthetic */ int f11931d;

    /* renamed from: e */
    public /* synthetic */ AuthenticatorRepository f11932e;

    /* renamed from: i */
    public /* synthetic */ Job f11933i;

    /* renamed from: v */
    public /* synthetic */ int f11934v;

    public /* synthetic */ C1723g(int i) {
        this.f11931d = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean m5156g;
        switch (this.f11931d) {
            case 0:
                m5156g = AuthenticatorRepository$armAuthKitSignIn$2.m5156g(this.f11932e, this.f11933i, this.f11934v);
                break;
            default:
                m5156g = AuthenticatorRepository$armNativeSignIn$2.m5158g(this.f11932e, this.f11933i, this.f11934v);
                break;
        }
        return Boolean.valueOf(m5156g);
    }
}

// ===== FILE: com/wispr/auth/C1724h.java =====
package com.wispr.auth;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.auth.AbstractC1726j;
import com.wispr.auth.InterfaceC1730n;
import com.wispr.auth.workos.TokenProvider;
import com.wispr.auth.workos.WorkOsPrimaryArm;
import com.wispr.extension.StringExtensionsKt;
import com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.AbstractC3362b;
import kotlinx.serialization.json.C3363c;
import p000.cw6;
import p000.jz2;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\f\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0016\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0015\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0016\u0010\t\u001a3\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a?\u0010!\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b!\u0010\"\u001a#\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b%\u0010&\u001a-\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b,\u0010-\u001a!\u0010.\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b.\u0010/\u001a!\u00102\u001a\u0002012\u0006\u0010(\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b2\u00103\u001a!\u00104\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b4\u00105\u001a\u0013\u00108\u001a\u000207*\u000206H\u0000¢\u0006\u0004\b8\u00109\"\u0014\u0010;\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001b\u0010:\"\u0014\u0010<\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b4\u0010:¨\u0006="}, m14736d2 = {"", "staleAccessToken", "sessionToken", "i", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "publishedToken", "", "adoptedTokenIsStale", "g", "(Ljava/lang/String;Z)Z", "primaryUserId", "token", "c", "(Ljava/lang/String;Ljava/lang/String;)Z", "anchorUserId", "supabaseUserId", "deliberateSignIn", "Lcom/wispr/auth/PrimaryOnSupabaseAuth;", "d", "(Ljava/lang/String;Ljava/lang/String;Z)Lcom/wispr/auth/PrimaryOnSupabaseAuth;", "rawVariant", "flagsFreshForOwner", "m", "ownerUserId", "distinctId", "Lkotlin/Function1;", "isFresh", "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Z", "", "nowEpochMs", "renewalSkewMs", "expiresAtEpochMs", "n", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/Long;)Z", "rotatedToken", "Lcom/wispr/auth/n;", "f", "(Ljava/lang/String;Ljava/lang/String;)Lcom/wispr/auth/n;", "", "httpCode", "errorCode", "detailCode", "Lcom/wispr/auth/VerifyOtpFailure;", "j", "(ILjava/lang/String;Ljava/lang/String;)Lcom/wispr/auth/VerifyOtpFailure;", "l", "(ILjava/lang/String;)Lcom/wispr/auth/VerifyOtpFailure;", "retryAfterSeconds", "Lcom/wispr/auth/j;", "e", "(ILjava/lang/Long;)Lcom/wispr/auth/j;", "b", "(ILjava/lang/String;)Z", "Lkotlinx/serialization/json/c;", "Lcom/wispr/auth/UserMetadata;", "h", "(Lkotlinx/serialization/json/c;)Lcom/wispr/auth/UserMetadata;", "Ljava/lang/String;", "MOBILE_SIGNIN_DISABLED_CODE", "MOBILE_SIGNIN_DISABLED_MESSAGE", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.h */
/* loaded from: classes2.dex */
public final class C1724h {

    /* renamed from: a */
    public static final String f11935a = "mobile_signin_disabled";

    /* renamed from: b */
    public static final String f11936b = "Your organization has turned off sign-in on the Wispr Flow mobile app. Contact your administrator.";

    /* renamed from: a */
    public static final boolean m5257a(String str, String str2, Function1<? super String, Boolean> function1) {
        str.getClass();
        str2.getClass();
        function1.getClass();
        return Intrinsics.m14858c(str2, str) && ((Boolean) function1.invoke(str2)).booleanValue();
    }

    /* renamed from: b */
    public static final boolean m5258b(int i, String str) {
        return i == 403 && Intrinsics.m14858c(str, f11935a);
    }

    /* renamed from: c */
    public static final boolean m5259c(String str, String str2) {
        return str != null && jz2.m14480m(jz2.m14476i(str2), null, 2, null) == TokenProvider.f12565v;
    }

    /* renamed from: d */
    public static final PrimaryOnSupabaseAuth m5260d(String str, String str2, boolean z) {
        return str == null ? PrimaryOnSupabaseAuth.f11818d : Intrinsics.m14858c(str2, str) ? PrimaryOnSupabaseAuth.f11819e : (str2 == null || !z) ? PrimaryOnSupabaseAuth.f11821v : PrimaryOnSupabaseAuth.f11820i;
    }

    /* renamed from: e */
    public static final AbstractC1726j m5261e(int i, Long l) {
        if (200 <= i && i < 300) {
            return AbstractC1726j.c.f11942a;
        }
        if (i != 429) {
            return (i == 404 || i == 409) ? AbstractC1726j.d.f11943a : AbstractC1726j.a.f11940a;
        }
        if (l == null || l.longValue() <= 0) {
            l = null;
        }
        return new AbstractC1726j.b(l);
    }

    /* renamed from: f */
    public static final InterfaceC1730n m5262f(String str, String str2) {
        return str == null ? InterfaceC1730n.b.f11952a : !str.equals(str2) ? new InterfaceC1730n.c(str) : InterfaceC1730n.d.f11954a;
    }

    /* renamed from: g */
    public static final boolean m5263g(String str, boolean z) {
        return str != null && z && jz2.m14480m(jz2.m14476i(str), null, 2, null) == TokenProvider.f12565v;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x006c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.m14858c(r6, com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter.PROBE_NULL) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x004c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.m14858c(r0, com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter.PROBE_NULL) == false) goto L10;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final UserMetadata m5264h(C3363c c3363c) {
        String str;
        String str2;
        c3363c.getClass();
        String removeQuotes = StringExtensionsKt.removeQuotes(String.valueOf(c3363c.get(CustomerIoInteractor.TRAIT_EMAIL)));
        String removeQuotes2 = StringExtensionsKt.removeQuotes(String.valueOf(c3363c.get("full_name")));
        String removeQuotes3 = StringExtensionsKt.removeQuotes(String.valueOf(c3363c.get("name")));
        AbstractC3362b abstractC3362b = (AbstractC3362b) c3363c.get("avatar_url");
        String str3 = null;
        if (abstractC3362b != null) {
            str = StringExtensionsKt.removeQuotes(abstractC3362b.toString());
            if (str.length() > 0) {
            }
        }
        str = null;
        AbstractC3362b abstractC3362b2 = (AbstractC3362b) c3363c.get("first_name");
        if (abstractC3362b2 != null) {
            str2 = StringExtensionsKt.removeQuotes(abstractC3362b2.toString());
            if (str2.length() > 0) {
            }
        }
        str2 = null;
        AbstractC3362b abstractC3362b3 = (AbstractC3362b) c3363c.get("last_name");
        if (abstractC3362b3 != null) {
            String removeQuotes4 = StringExtensionsKt.removeQuotes(abstractC3362b3.toString());
            if (removeQuotes4.length() > 0 && !Intrinsics.m14858c(removeQuotes4, KeepAliveFirstTextInserter.PROBE_NULL)) {
                str3 = removeQuotes4;
            }
        }
        return new UserMetadata(removeQuotes, removeQuotes2, removeQuotes3, str, str2, str3);
    }

    /* renamed from: i */
    public static final String m5265i(String str, String str2) {
        if (str2 == null || str2.equals(str)) {
            return null;
        }
        return str2;
    }

    /* renamed from: j */
    public static final VerifyOtpFailure m5266j(int i, String str, String str2) {
        return m5258b(i, str2) ? VerifyOtpFailure.f11877B : m5268l(i, str);
    }

    /* renamed from: k */
    public static /* synthetic */ VerifyOtpFailure m5267k(int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        return m5266j(i, str, str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r2.equals("sign_in_to_continue") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        return com.wispr.auth.VerifyOtpFailure.f11885w;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
    
        if (r2.equals("identity_conflict") == false) goto L34;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final VerifyOtpFailure m5268l(int i, String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1625724613:
                    if (str.equals("rate_limited")) {
                        return VerifyOtpFailure.f11883i;
                    }
                    break;
                case -1417905176:
                    if (str.equals("account_deletion_in_progress")) {
                        return VerifyOtpFailure.f11876A;
                    }
                    break;
                case -1075191245:
                    break;
                case -85992702:
                    if (str.equals("provider_unavailable")) {
                        return VerifyOtpFailure.f11884v;
                    }
                    break;
                case -15596397:
                    break;
                case 1310963425:
                    if (str.equals("verification_failed")) {
                        return VerifyOtpFailure.f11882e;
                    }
                    break;
            }
        }
        return (i == 400 || i == 401) ? VerifyOtpFailure.f11882e : i == 429 ? VerifyOtpFailure.f11883i : i == 503 ? VerifyOtpFailure.f11884v : i == 409 ? VerifyOtpFailure.f11885w : (500 > i || i >= 600) ? VerifyOtpFailure.f11879M : VerifyOtpFailure.f11878L;
    }

    /* renamed from: m */
    public static final boolean m5269m(String str, boolean z) {
        return z && cw6.m9013a(str) == WorkOsPrimaryArm.f12605e;
    }

    /* renamed from: n */
    public static final boolean m5270n(String str, String str2, long j, long j2, Long l) {
        return m5259c(str, str2) && l != null && l.longValue() - j <= j2;
    }

    /* renamed from: o */
    public static /* synthetic */ boolean m5271o(String str, String str2, long j, long j2, Long l, int i, Object obj) {
        if ((i & 16) != 0) {
            l = jz2.m14471d(str2);
        }
        return m5270n(str, str2, j, j2, l);
    }
}

// ===== FILE: com/wispr/auth/EnterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.EnterpriseIpSignOutTrigger", m19201f = "EnterpriseIpSignOutTrigger.kt", m19202l = {39}, m19203m = "forceSignOutDueToIpBlock$suspendImpl", m19204v = 2)
/* loaded from: classes2.dex */
public final class EnterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f11813d;

    /* renamed from: e */
    /* synthetic */ Object f11814e;

    /* renamed from: i */
    final /* synthetic */ EnterpriseIpSignOutTrigger f11815i;

    /* renamed from: v */
    int f11816v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1(EnterpriseIpSignOutTrigger enterpriseIpSignOutTrigger, nv0<? super EnterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1> nv0Var) {
        super(nv0Var);
        this.f11815i = enterpriseIpSignOutTrigger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11814e = obj;
        this.f11816v |= Integer.MIN_VALUE;
        return EnterpriseIpSignOutTrigger.m5178b(this.f11815i, this);
    }
}

// ===== FILE: com/wispr/auth/EnterpriseIpSignOutTrigger.java =====
package com.wispr.auth;

import com.wispr.analytics.AnalyticsInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import p000.nv0;
import p000.ra0;
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/EnterpriseIpSignOutTrigger;", "", "Lx63;", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "<init>", "(Lx63;Lcom/wispr/analytics/AnalyticsInteractor;)V", "", "a", "(Lnv0;)Ljava/lang/Object;", "Lx63;", "b", "Lcom/wispr/analytics/AnalyticsInteractor;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public class EnterpriseIpSignOutTrigger {

    /* renamed from: a, reason: from kotlin metadata */
    private final x63 authenticatorRepository;

    /* renamed from: b, reason: from kotlin metadata */
    private final AnalyticsInteractor analyticsInteractor;

    public EnterpriseIpSignOutTrigger(x63 x63Var, AnalyticsInteractor analyticsInteractor) {
        x63Var.getClass();
        analyticsInteractor.getClass();
        this.authenticatorRepository = x63Var;
        this.analyticsInteractor = analyticsInteractor;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m5178b(EnterpriseIpSignOutTrigger enterpriseIpSignOutTrigger, nv0<? super Unit> nv0Var) {
        EnterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1 enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1;
        int i;
        if (nv0Var instanceof EnterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1) {
            enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1 = (EnterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1) nv0Var;
            int i2 = enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1.f11816v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1.f11816v = i2 - Integer.MIN_VALUE;
                Object obj = enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1.f11814e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1.f11816v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    AuthenticatorRepository authenticatorRepository = (AuthenticatorRepository) ((te1) enterpriseIpSignOutTrigger.authenticatorRepository).get();
                    enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1.f11813d = enterpriseIpSignOutTrigger;
                    enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1.f11816v = 1;
                    if (authenticatorRepository.m5129d1(false, enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    enterpriseIpSignOutTrigger = (EnterpriseIpSignOutTrigger) enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1.f11813d;
                    AbstractC3244b.m14748b(obj);
                }
                enterpriseIpSignOutTrigger.analyticsInteractor.reset();
                return Unit.f27308a;
            }
        }
        enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1 = new EnterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1(enterpriseIpSignOutTrigger, nv0Var);
        Object obj2 = enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1.f11814e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = enterpriseIpSignOutTrigger$forceSignOutDueToIpBlock$1.f11816v;
        if (i != 0) {
        }
        enterpriseIpSignOutTrigger.analyticsInteractor.reset();
        return Unit.f27308a;
    }

    /* renamed from: a */
    public Object m5179a(nv0<? super Unit> nv0Var) {
        return m5178b(this, nv0Var);
    }
}

// ===== FILE: com/wispr/auth/GeneratedJsonAdapter.java =====
package com.wispr.auth;

import com.squareup.moshi.C1694g;
import com.squareup.moshi.JsonAdapter;
import com.wispr.analytics.CustomerIoInteractor;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import p000.fl6;
import p000.jl0;
import p000.ox2;
import p000.uw2;
import p000.vw2;

@Metadata(m14735d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/auth/UserMetadataJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/wispr/auth/UserMetadata;", "Lcom/squareup/moshi/g;", "moshi", "<init>", "(Lcom/squareup/moshi/g;)V", "", "toString", "()Ljava/lang/String;", "Lvw2;", "reader", "fromJson", "(Lvw2;)Lcom/wispr/auth/UserMetadata;", "Lox2;", "writer", "value_", "", "toJson", "(Lox2;Lcom/wispr/auth/UserMetadata;)V", "Luw2;", "options", "Luw2;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "nullableStringAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.UserMetadataJsonAdapter, reason: from toString */
/* loaded from: classes2.dex */
public final class GeneratedJsonAdapter extends JsonAdapter<UserMetadata> {
    private volatile Constructor<UserMetadata> constructorRef;
    private final JsonAdapter<String> nullableStringAdapter;
    private final uw2 options;
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(C1694g c1694g) {
        c1694g.getClass();
        this.options = uw2.m19895a(CustomerIoInteractor.TRAIT_EMAIL, "full_name", "name", "avatar_url", "first_name", "last_name");
        EmptySet emptySet = EmptySet.f27313d;
        this.stringAdapter = c1694g.m4971c(String.class, emptySet, CustomerIoInteractor.TRAIT_EMAIL);
        this.nullableStringAdapter = c1694g.m4971c(String.class, emptySet, "avatarUrl");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    public UserMetadata fromJson(vw2 reader) {
        reader.getClass();
        reader.mo14452g();
        int i = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        while (reader.mo14427D()) {
            switch (reader.mo14429H0(this.options)) {
                case -1:
                    reader.mo14431J0();
                    reader.mo14433K0();
                    break;
                case 0:
                    str = this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        throw fl6.m10583m(CustomerIoInteractor.TRAIT_EMAIL, CustomerIoInteractor.TRAIT_EMAIL, reader);
                    }
                    break;
                case 1:
                    str2 = this.stringAdapter.fromJson(reader);
                    if (str2 == null) {
                        throw fl6.m10583m("fullName", "full_name", reader);
                    }
                    break;
                case 2:
                    str3 = this.stringAdapter.fromJson(reader);
                    if (str3 == null) {
                        throw fl6.m10583m("name", "name", reader);
                    }
                    break;
                case 3:
                    str4 = this.nullableStringAdapter.fromJson(reader);
                    i &= -9;
                    break;
                case 4:
                    str5 = this.nullableStringAdapter.fromJson(reader);
                    i &= -17;
                    break;
                case 5:
                    str6 = this.nullableStringAdapter.fromJson(reader);
                    i &= -33;
                    break;
            }
        }
        reader.mo14455w();
        if (i == -57) {
            String str7 = str6;
            String str8 = str5;
            String str9 = str4;
            String str10 = str3;
            String str11 = str2;
            String str12 = str;
            if (str12 == null) {
                throw fl6.m10577g(CustomerIoInteractor.TRAIT_EMAIL, CustomerIoInteractor.TRAIT_EMAIL, reader);
            }
            if (str11 == null) {
                throw fl6.m10577g("fullName", "full_name", reader);
            }
            if (str10 != null) {
                return new UserMetadata(str12, str11, str10, str9, str8, str7);
            }
            throw fl6.m10577g("name", "name", reader);
        }
        String str13 = str6;
        String str14 = str5;
        String str15 = str4;
        String str16 = str3;
        String str17 = str2;
        String str18 = str;
        Constructor<UserMetadata> constructor = this.constructorRef;
        if (constructor == null) {
            constructor = UserMetadata.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, String.class, Integer.TYPE, fl6.f18212c);
            this.constructorRef = constructor;
            constructor.getClass();
        }
        Constructor<UserMetadata> constructor2 = constructor;
        if (str18 == null) {
            throw fl6.m10577g(CustomerIoInteractor.TRAIT_EMAIL, CustomerIoInteractor.TRAIT_EMAIL, reader);
        }
        if (str17 == null) {
            throw fl6.m10577g("fullName", "full_name", reader);
        }
        if (str16 == null) {
            throw fl6.m10577g("name", "name", reader);
        }
        UserMetadata newInstance = constructor2.newInstance(str18, str17, str16, str15, str14, str13, Integer.valueOf(i), null);
        newInstance.getClass();
        return newInstance;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(ox2 writer, UserMetadata value_) {
        writer.getClass();
        if (value_ == null) {
            jl0.m14282d("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        writer.mo4965g();
        writer.mo4960K(CustomerIoInteractor.TRAIT_EMAIL);
        this.stringAdapter.toJson(writer, (ox2) value_.getEmail());
        writer.mo4960K("full_name");
        this.stringAdapter.toJson(writer, (ox2) value_.getFullName());
        writer.mo4960K("name");
        this.stringAdapter.toJson(writer, (ox2) value_.getName());
        writer.mo4960K("avatar_url");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getAvatarUrl());
        writer.mo4960K("first_name");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getFirstName());
        writer.mo4960K("last_name");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getLastName());
        writer.mo4956A();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(34);
        sb.append("GeneratedJsonAdapter(UserMetadata)");
        return sb.toString();
    }
}

// ===== FILE: com/wispr/auth/InterfaceC1718b.java =====
package com.wispr.auth;

import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.C2213cu;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/auth/b;", "", "a", "c", "b", "Lcom/wispr/auth/b$b;", "Lcom/wispr/auth/b$c;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.b */
/* loaded from: classes2.dex */
public interface InterfaceC1718b {

    /* renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f11894a;

    /* renamed from: b */
    public static final String f11891b = "unexpected_path";

    /* renamed from: c */
    public static final String f11892c = "unknown_provider";

    /* renamed from: d */
    public static final String f11893d = "carries_tokens";

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\f"}, m14736d2 = {"Lcom/wispr/auth/b$a;", "", "<init>", "()V", "", "b", "Ljava/lang/String;", "REFUSED_PATH", "c", "REFUSED_PROVIDER", "d", "REFUSED_TOKENS", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.b$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        static final /* synthetic */ Companion f11894a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        public static final String REFUSED_PATH = "unexpected_path";

        /* renamed from: c, reason: from kotlin metadata */
        public static final String REFUSED_PROVIDER = "unknown_provider";

        /* renamed from: d, reason: from kotlin metadata */
        public static final String REFUSED_TOKENS = "carries_tokens";

        private Companion() {
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/auth/b$b;", "Lcom/wispr/auth/b;", "", "label", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/b$b;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.b$b */
    public static final /* data */ class b implements InterfaceC1718b {

        /* renamed from: e, reason: from kotlin metadata */
        private final String label;

        public b(String str) {
            str.getClass();
            this.label = str;
        }

        /* renamed from: c */
        public static /* synthetic */ b m5200c(b bVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.label;
            }
            return bVar.m5202b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: b */
        public final b m5202b(String label) {
            label.getClass();
            return new b(label);
        }

        /* renamed from: d */
        public final String m5203d() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof b) && Intrinsics.m14858c(this.label, ((b) other).label);
        }

        public int hashCode() {
            return this.label.hashCode();
        }

        public String toString() {
            return db0.m9160j("Refused(label=", this.label, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/auth/b$c;", "Lcom/wispr/auth/b;", "Lcu;", CustomerIOPushNotificationHandler.DEEP_LINK_KEY, "<init>", "(Lcu;)V", "a", "()Lcu;", "b", "(Lcu;)Lcom/wispr/auth/b$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lcu;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.b$c */
    public static final /* data */ class c implements InterfaceC1718b {

        /* renamed from: e, reason: from kotlin metadata */
        private final C2213cu link;

        public c(C2213cu c2213cu) {
            c2213cu.getClass();
            this.link = c2213cu;
        }

        /* renamed from: c */
        public static /* synthetic */ c m5204c(c cVar, C2213cu c2213cu, int i, Object obj) {
            if ((i & 1) != 0) {
                c2213cu = cVar.link;
            }
            return cVar.m5206b(c2213cu);
        }

        /* renamed from: a, reason: from getter */
        public final C2213cu getLink() {
            return this.link;
        }

        /* renamed from: b */
        public final c m5206b(C2213cu link) {
            link.getClass();
            return new c(link);
        }

        /* renamed from: d */
        public final C2213cu m5207d() {
            return this.link;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof c) && Intrinsics.m14858c(this.link, ((c) other).link);
        }

        public int hashCode() {
            return this.link.hashCode();
        }

        public String toString() {
            return "Valid(link=" + this.link + ")";
        }
    }
}

// ===== FILE: com/wispr/auth/InterfaceC1730n.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.bw6;
import p000.db0;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0003\f\r\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0004\u000e\u000f\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/auth/n;", "", "", "a", "()Ljava/lang/String;", "token", "getLabel", "label", "", "b", "()Z", "rotationCompleted", "c", "d", "Lcom/wispr/auth/n$a;", "Lcom/wispr/auth/n$b;", "Lcom/wispr/auth/n$c;", "Lcom/wispr/auth/n$d;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.n */
/* loaded from: classes2.dex */
public interface InterfaceC1730n {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0019\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/auth/n$a;", "Lcom/wispr/auth/n;", "", "token", "<init>", "(Ljava/lang/String;)V", "c", "()Ljava/lang/String;", "d", "(Ljava/lang/String;)Lcom/wispr/auth/n$a;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getLabel", "label", "b", "()Z", "rotationCompleted", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.n$a */
    public static final /* data */ class a implements InterfaceC1730n {

        /* renamed from: a, reason: from kotlin metadata */
        private final String token;

        public a(String str) {
            str.getClass();
            this.token = str;
        }

        /* renamed from: e */
        public static /* synthetic */ a m5302e(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.token;
            }
            return aVar.m5304d(str);
        }

        @Override // com.wispr.auth.InterfaceC1730n
        /* renamed from: a, reason: from getter */
        public String getToken() {
            return this.token;
        }

        @Override // com.wispr.auth.InterfaceC1730n
        /* renamed from: b */
        public boolean mo5301b() {
            return false;
        }

        /* renamed from: c */
        public final String m5303c() {
            return this.token;
        }

        /* renamed from: d */
        public final a m5304d(String token) {
            token.getClass();
            return new a(token);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && Intrinsics.m14858c(this.token, ((a) other).token);
        }

        @Override // com.wispr.auth.InterfaceC1730n
        public String getLabel() {
            return bw6.ADOPTED;
        }

        public int hashCode() {
            return this.token.hashCode();
        }

        public String toString() {
            return db0.m9160j("Adopted(token=", this.token, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/auth/n$b;", "Lcom/wispr/auth/n;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "token", "getLabel", "label", "b", "()Z", "rotationCompleted", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.n$b */
    public static final /* data */ class b implements InterfaceC1730n {

        /* renamed from: a */
        public static final b f11952a = new b();

        private b() {
        }

        @Override // com.wispr.auth.InterfaceC1730n
        /* renamed from: a */
        public String getToken() {
            return null;
        }

        @Override // com.wispr.auth.InterfaceC1730n
        /* renamed from: b */
        public boolean mo5301b() {
            return false;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        @Override // com.wispr.auth.InterfaceC1730n
        public String getLabel() {
            return "failed";
        }

        public int hashCode() {
            return 2045342519;
        }

        public String toString() {
            return "RefreshFailed";
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0019\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/auth/n$c;", "Lcom/wispr/auth/n;", "", "token", "<init>", "(Ljava/lang/String;)V", "c", "()Ljava/lang/String;", "d", "(Ljava/lang/String;)Lcom/wispr/auth/n$c;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getLabel", "label", "b", "()Z", "rotationCompleted", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.n$c */
    public static final /* data */ class c implements InterfaceC1730n {

        /* renamed from: a, reason: from kotlin metadata */
        private final String token;

        public c(String str) {
            str.getClass();
            this.token = str;
        }

        /* renamed from: e */
        public static /* synthetic */ c m5305e(c cVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cVar.token;
            }
            return cVar.m5307d(str);
        }

        @Override // com.wispr.auth.InterfaceC1730n
        /* renamed from: a, reason: from getter */
        public String getToken() {
            return this.token;
        }

        @Override // com.wispr.auth.InterfaceC1730n
        /* renamed from: b */
        public boolean mo5301b() {
            return true;
        }

        /* renamed from: c */
        public final String m5306c() {
            return this.token;
        }

        /* renamed from: d */
        public final c m5307d(String token) {
            token.getClass();
            return new c(token);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof c) && Intrinsics.m14858c(this.token, ((c) other).token);
        }

        @Override // com.wispr.auth.InterfaceC1730n
        public String getLabel() {
            return "rotated";
        }

        public int hashCode() {
            return this.token.hashCode();
        }

        public String toString() {
            return db0.m9160j("Rotated(token=", this.token, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/auth/n$d;", "Lcom/wispr/auth/n;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "token", "getLabel", "label", "b", "()Z", "rotationCompleted", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.n$d */
    public static final /* data */ class d implements InterfaceC1730n {

        /* renamed from: a */
        public static final d f11954a = new d();

        private d() {
        }

        @Override // com.wispr.auth.InterfaceC1730n
        /* renamed from: a */
        public String getToken() {
            return null;
        }

        @Override // com.wispr.auth.InterfaceC1730n
        /* renamed from: b */
        public boolean mo5301b() {
            return true;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        @Override // com.wispr.auth.InterfaceC1730n
        public String getLabel() {
            return "unchanged";
        }

        public int hashCode() {
            return 1861717434;
        }

        public String toString() {
            return "Unchanged";
        }
    }

    /* renamed from: a */
    String getToken();

    /* renamed from: b */
    boolean mo5301b();

    String getLabel();
}

// ===== FILE: com/wispr/auth/PrimaryOnSupabaseAuth.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/auth/PrimaryOnSupabaseAuth;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "i", "v", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PrimaryOnSupabaseAuth {

    /* renamed from: A */
    private static final /* synthetic */ qm1 f11817A;

    /* renamed from: d */
    public static final PrimaryOnSupabaseAuth f11818d = new PrimaryOnSupabaseAuth("NO_PRIMARY", 0);

    /* renamed from: e */
    public static final PrimaryOnSupabaseAuth f11819e = new PrimaryOnSupabaseAuth("KEEP", 1);

    /* renamed from: i */
    public static final PrimaryOnSupabaseAuth f11820i = new PrimaryOnSupabaseAuth("ACCOUNT_SWITCH", 2);

    /* renamed from: v */
    public static final PrimaryOnSupabaseAuth f11821v = new PrimaryOnSupabaseAuth("IGNORE", 3);

    /* renamed from: w */
    private static final /* synthetic */ PrimaryOnSupabaseAuth[] f11822w;

    static {
        PrimaryOnSupabaseAuth[] m5180b = m5180b();
        f11822w = m5180b;
        f11817A = AbstractC3261a.m14855a(m5180b);
    }

    private PrimaryOnSupabaseAuth(String str, int i) {
    }

    /* renamed from: b */
    private static final /* synthetic */ PrimaryOnSupabaseAuth[] m5180b() {
        return new PrimaryOnSupabaseAuth[]{f11818d, f11819e, f11820i, f11821v};
    }

    /* renamed from: c */
    public static qm1 m5181c() {
        return f11817A;
    }

    public static PrimaryOnSupabaseAuth valueOf(String str) {
        return (PrimaryOnSupabaseAuth) Enum.valueOf(PrimaryOnSupabaseAuth.class, str);
    }

    public static PrimaryOnSupabaseAuth[] values() {
        return (PrimaryOnSupabaseAuth[]) f11822w.clone();
    }
}

// ===== FILE: com/wispr/auth/RefreshCause.java =====
package com.wispr.auth;

import com.wispr.auth.session.SessionCoordinator;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.C3958zu;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/auth/RefreshCause;", "", "", "label", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "i", "v", "w", "A", "B", "L", "M", "N", "O", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class RefreshCause {

    /* renamed from: P */
    private static final /* synthetic */ RefreshCause[] f11829P;

    /* renamed from: Q */
    private static final /* synthetic */ qm1 f11830Q;

    /* renamed from: d, reason: from kotlin metadata */
    private final String label;

    /* renamed from: e */
    public static final RefreshCause f11831e = new RefreshCause("NETWORK", 0, C3958zu.f44764u);

    /* renamed from: i */
    public static final RefreshCause f11832i = new RefreshCause("SERVER_5XX", 1, "server_5xx");

    /* renamed from: v */
    public static final RefreshCause f11833v = new RefreshCause("RATE_LIMITED_429", 2, "rate_limited_429");

    /* renamed from: w */
    public static final RefreshCause f11834w = new RefreshCause("INVALID_GRANT", 3, "invalid_grant");

    /* renamed from: A */
    public static final RefreshCause f11823A = new RefreshCause("NO_SESSION", 4, SessionCoordinator.f12020S);

    /* renamed from: B */
    public static final RefreshCause f11824B = new RefreshCause("PROVIDER_MISMATCH", 5, "provider_mismatch");

    /* renamed from: L */
    public static final RefreshCause f11825L = new RefreshCause("INVALID_CLIENT", 6, "invalid_client");

    /* renamed from: M */
    public static final RefreshCause f11826M = new RefreshCause("UNAUTHORIZED_CLIENT", 7, "unauthorized_client");

    /* renamed from: N */
    public static final RefreshCause f11827N = new RefreshCause("INVALID_REQUEST", 8, "invalid_request");

    /* renamed from: O */
    public static final RefreshCause f11828O = new RefreshCause("OTHER", 9, "other");

    static {
        RefreshCause[] m5182b = m5182b();
        f11829P = m5182b;
        f11830Q = AbstractC3261a.m14855a(m5182b);
    }

    private RefreshCause(String str, int i, String str2) {
        this.label = str2;
    }

    /* renamed from: b */
    private static final /* synthetic */ RefreshCause[] m5182b() {
        return new RefreshCause[]{f11831e, f11832i, f11833v, f11834w, f11823A, f11824B, f11825L, f11826M, f11827N, f11828O};
    }

    /* renamed from: c */
    public static qm1 m5183c() {
        return f11830Q;
    }

    public static RefreshCause valueOf(String str) {
        return (RefreshCause) Enum.valueOf(RefreshCause.class, str);
    }

    public static RefreshCause[] values() {
        return (RefreshCause[]) f11829P.clone();
    }

    /* renamed from: d, reason: from getter */
    public final String getLabel() {
        return this.label;
    }
}

// ===== FILE: com/wispr/auth/RequestRefreshReason.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/auth/RequestRefreshReason;", "", "", "label", "Lcom/wispr/auth/BearerRefresher;", "refresher", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/wispr/auth/BearerRefresher;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "Lcom/wispr/auth/BearerRefresher;", "()Lcom/wispr/auth/BearerRefresher;", "i", "v", "w", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class RequestRefreshReason {

    /* renamed from: A */
    private static final /* synthetic */ RequestRefreshReason[] f11836A;

    /* renamed from: B */
    private static final /* synthetic */ qm1 f11837B;

    /* renamed from: i */
    public static final RequestRefreshReason f11838i;

    /* renamed from: v */
    public static final RequestRefreshReason f11839v;

    /* renamed from: w */
    public static final RequestRefreshReason f11840w;

    /* renamed from: d, reason: from kotlin metadata */
    private final String label;

    /* renamed from: e, reason: from kotlin metadata */
    private final BearerRefresher refresher;

    static {
        BearerRefresher bearerRefresher = BearerRefresher.f11808e;
        f11838i = new RequestRefreshReason("WORKOS_SPENT", 0, "workos_spent", bearerRefresher);
        f11839v = new RequestRefreshReason("WORKOS_PRIMARY_EXPIRING", 1, "workos_primary_expiring", BearerRefresher.f11807d);
        f11840w = new RequestRefreshReason("SUPABASE_EXPIRING", 2, "supabase_expiring", bearerRefresher);
        RequestRefreshReason[] m5185b = m5185b();
        f11836A = m5185b;
        f11837B = AbstractC3261a.m14855a(m5185b);
    }

    private RequestRefreshReason(String str, int i, String str2, BearerRefresher bearerRefresher) {
        this.label = str2;
        this.refresher = bearerRefresher;
    }

    /* renamed from: b */
    private static final /* synthetic */ RequestRefreshReason[] m5185b() {
        return new RequestRefreshReason[]{f11838i, f11839v, f11840w};
    }

    /* renamed from: c */
    public static qm1 m5186c() {
        return f11837B;
    }

    public static RequestRefreshReason valueOf(String str) {
        return (RequestRefreshReason) Enum.valueOf(RequestRefreshReason.class, str);
    }

    public static RequestRefreshReason[] values() {
        return (RequestRefreshReason[]) f11836A.clone();
    }

    /* renamed from: d, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: e, reason: from getter */
    public final BearerRefresher getRefresher() {
        return this.refresher;
    }
}

// ===== FILE: com/wispr/auth/SharedRequestRefresh$await$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.SharedRequestRefresh", m19201f = "RequestBearerFreshness.kt", m19202l = {115}, m19203m = "await", m19204v = 2)
/* loaded from: classes2.dex */
public final class SharedRequestRefresh$await$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f11855d;

    /* renamed from: e */
    Object f11856e;

    /* renamed from: i */
    /* synthetic */ Object f11857i;

    /* renamed from: v */
    final /* synthetic */ SharedRequestRefresh f11858v;

    /* renamed from: w */
    int f11859w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedRequestRefresh$await$1(SharedRequestRefresh sharedRequestRefresh, nv0<? super SharedRequestRefresh$await$1> nv0Var) {
        super(nv0Var);
        this.f11858v = sharedRequestRefresh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11857i = obj;
        this.f11859w |= Integer.MIN_VALUE;
        return this.f11858v.m5193c(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/SharedRequestRefresh$await$result$1.java =====
package com.wispr.auth;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/wispr/auth/n;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/wispr/auth/n;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.SharedRequestRefresh$await$result$1", m19201f = "RequestBearerFreshness.kt", m19202l = {115}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SharedRequestRefresh$await$result$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super InterfaceC1730n>, Object> {

    /* renamed from: d */
    int f11860d;

    /* renamed from: e */
    final /* synthetic */ SharedRequestRefresh f11861e;

    /* renamed from: i */
    final /* synthetic */ String f11862i;

    /* renamed from: v */
    final /* synthetic */ RequestRefreshReason f11863v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedRequestRefresh$await$result$1(SharedRequestRefresh sharedRequestRefresh, String str, RequestRefreshReason requestRefreshReason, nv0<? super SharedRequestRefresh$await$result$1> nv0Var) {
        super(2, nv0Var);
        this.f11861e = sharedRequestRefresh;
        this.f11862i = str;
        this.f11863v = requestRefreshReason;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SharedRequestRefresh$await$result$1(this.f11861e, this.f11862i, this.f11863v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super InterfaceC1730n> nv0Var) {
        return ((SharedRequestRefresh$await$result$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred m5191d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f11860d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        m5191d = this.f11861e.m5191d(this.f11862i, this.f11863v);
        this.f11860d = 1;
        Object mo15278q0 = m5191d.mo15278q0(this);
        return mo15278q0 == coroutineSingletons ? coroutineSingletons : mo15278q0;
    }
}

// ===== FILE: com/wispr/auth/SharedRequestRefresh$refreshFor$1$result$1.java =====
package com.wispr.auth;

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

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/wispr/auth/n;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/wispr/auth/n;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.SharedRequestRefresh$refreshFor$1$result$1", m19201f = "RequestBearerFreshness.kt", m19202l = {126}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SharedRequestRefresh$refreshFor$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super InterfaceC1730n>, Object> {

    /* renamed from: d */
    int f11866d;

    /* renamed from: e */
    final /* synthetic */ SharedRequestRefresh f11867e;

    /* renamed from: i */
    final /* synthetic */ String f11868i;

    /* renamed from: v */
    final /* synthetic */ RequestRefreshReason f11869v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedRequestRefresh$refreshFor$1$result$1(SharedRequestRefresh sharedRequestRefresh, String str, RequestRefreshReason requestRefreshReason, nv0<? super SharedRequestRefresh$refreshFor$1$result$1> nv0Var) {
        super(2, nv0Var);
        this.f11867e = sharedRequestRefresh;
        this.f11868i = str;
        this.f11869v = requestRefreshReason;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SharedRequestRefresh$refreshFor$1$result$1(this.f11867e, this.f11868i, this.f11869v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super InterfaceC1730n> nv0Var) {
        return ((SharedRequestRefresh$refreshFor$1$result$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5192e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f11866d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        SharedRequestRefresh sharedRequestRefresh = this.f11867e;
        String str = this.f11868i;
        RequestRefreshReason requestRefreshReason = this.f11869v;
        this.f11866d = 1;
        m5192e = sharedRequestRefresh.m5192e(str, requestRefreshReason, this);
        return m5192e == coroutineSingletons ? coroutineSingletons : m5192e;
    }
}

// ===== FILE: com/wispr/auth/SharedRequestRefresh$run$1.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.SharedRequestRefresh", m19201f = "RequestBearerFreshness.kt", m19202l = {135}, m19203m = "run", m19204v = 2)
/* loaded from: classes2.dex */
public final class SharedRequestRefresh$run$1 extends ContinuationImpl {

    /* renamed from: A */
    int f11870A;

    /* renamed from: d */
    Object f11871d;

    /* renamed from: e */
    Object f11872e;

    /* renamed from: i */
    long f11873i;

    /* renamed from: v */
    /* synthetic */ Object f11874v;

    /* renamed from: w */
    final /* synthetic */ SharedRequestRefresh f11875w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedRequestRefresh$run$1(SharedRequestRefresh sharedRequestRefresh, nv0<? super SharedRequestRefresh$run$1> nv0Var) {
        super(nv0Var);
        this.f11875w = sharedRequestRefresh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5192e;
        this.f11874v = obj;
        this.f11870A |= Integer.MIN_VALUE;
        m5192e = this.f11875w.m5192e(null, null, this);
        return m5192e;
    }
}

// ===== FILE: com/wispr/auth/SharedRequestRefresh.java =====
package com.wispr.auth;

import android.os.SystemClock;
import com.wispr.auth.InterfaceC1730n;
import com.wispr.util.FlowLoggerKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.AbstractC2387g;
import p000.db0;
import p000.f35;
import p000.nv0;
import p000.ra0;
import p000.u52;
import p000.v45;

@Metadata(m14735d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 +2\u00020\u0001:\u0002\u001e\u001cBk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012(\u0010\u0011\u001a$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010!R6\u0010\u0011\u001a$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, m14736d2 = {"Lcom/wispr/auth/SharedRequestRefresh;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lv45;", "cooldown", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Lkotlin/Function0;", "", "nowEpochMs", "nowElapsedMs", "Lkotlin/Function3;", "", "Lcom/wispr/auth/RequestRefreshReason;", "Lnv0;", "Lcom/wispr/auth/n;", "refresh", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lv45;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lu52;)V", "published", "reason", "Lkotlinx/coroutines/Deferred;", "d", "(Ljava/lang/String;Lcom/wispr/auth/RequestRefreshReason;)Lkotlinx/coroutines/Deferred;", "e", "(Ljava/lang/String;Lcom/wispr/auth/RequestRefreshReason;Lnv0;)Ljava/lang/Object;", "c", "a", "Lkotlinx/coroutines/CoroutineScope;", "b", "Lv45;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlin/jvm/functions/Function0;", "f", "Lu52;", "g", "Ljava/lang/Object;", "lock", "Lcom/wispr/auth/SharedRequestRefresh$b;", "h", "Lcom/wispr/auth/SharedRequestRefresh$b;", "inFlight", "i", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SharedRequestRefresh {

    /* renamed from: i */
    private static final C1715a f11843i = new C1715a(null);

    /* renamed from: j */
    @Deprecated
    public static final String f11844j = "AuthenticatorRepository";

    /* renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* renamed from: b, reason: from kotlin metadata */
    private final v45 cooldown;

    /* renamed from: c, reason: from kotlin metadata */
    private final CoroutineDispatcher dispatcher;

    /* renamed from: d, reason: from kotlin metadata */
    private final Function0<Long> nowEpochMs;

    /* renamed from: e, reason: from kotlin metadata */
    private final Function0<Long> nowElapsedMs;

    /* renamed from: f, reason: from kotlin metadata */
    private final u52 refresh;

    /* renamed from: g, reason: from kotlin metadata */
    private final Object lock;

    /* renamed from: h, reason: from kotlin metadata */
    private C1716b inFlight;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.auth.SharedRequestRefresh$1 */
    public static final /* synthetic */ class C17131 extends FunctionReferenceImpl implements Function0<Long> {

        /* renamed from: d */
        public static final C17131 f11853d = new C17131();

        public C17131() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.auth.SharedRequestRefresh$2 */
    public static final /* synthetic */ class C17142 extends FunctionReferenceImpl implements Function0<Long> {

        /* renamed from: d */
        public static final C17142 f11854d = new C17142();

        public C17142() {
            super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/SharedRequestRefresh$b;", "", "", "staleToken", "Lkotlinx/coroutines/Deferred;", "Lcom/wispr/auth/n;", "result", "<init>", "(Ljava/lang/String;Lkotlinx/coroutines/Deferred;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lkotlinx/coroutines/Deferred;", "()Lkotlinx/coroutines/Deferred;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.SharedRequestRefresh$b */
    public static final class C1716b {

        /* renamed from: a, reason: from kotlin metadata */
        private final String staleToken;

        /* renamed from: b, reason: from kotlin metadata */
        private final Deferred<InterfaceC1730n> result;

        /* JADX WARN: Multi-variable type inference failed */
        public C1716b(String str, Deferred<? extends InterfaceC1730n> deferred) {
            str.getClass();
            deferred.getClass();
            this.staleToken = str;
            this.result = deferred;
        }

        /* renamed from: a */
        public final Deferred<InterfaceC1730n> m5194a() {
            return this.result;
        }

        /* renamed from: b, reason: from getter */
        public final String getStaleToken() {
            return this.staleToken;
        }
    }

    public SharedRequestRefresh(CoroutineScope coroutineScope, v45 v45Var, CoroutineDispatcher coroutineDispatcher, Function0<Long> function0, Function0<Long> function02, u52 u52Var) {
        coroutineScope.getClass();
        v45Var.getClass();
        coroutineDispatcher.getClass();
        function0.getClass();
        function02.getClass();
        u52Var.getClass();
        this.scope = coroutineScope;
        this.cooldown = v45Var;
        this.dispatcher = coroutineDispatcher;
        this.nowEpochMs = function0;
        this.nowElapsedMs = function02;
        this.refresh = u52Var;
        this.lock = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final Deferred<InterfaceC1730n> m5191d(String published, RequestRefreshReason reason) {
        synchronized (this.lock) {
            try {
                C1716b c1716b = this.inFlight;
                if (c1716b != null) {
                    if (!Intrinsics.m14858c(c1716b.getStaleToken(), published) || !c1716b.m5194a().isActive()) {
                        c1716b = null;
                    }
                    if (c1716b != null) {
                        return c1716b.m5194a();
                    }
                }
                Deferred<InterfaceC1730n> m15238b = BuildersKt.m15238b(this.scope, this.dispatcher, new SharedRequestRefresh$refreshFor$1$result$1(this, published, reason, null), 2);
                this.inFlight = new C1716b(published, m15238b);
                return m15238b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5192e(String str, RequestRefreshReason requestRefreshReason, nv0<? super InterfaceC1730n> nv0Var) {
        SharedRequestRefresh$run$1 sharedRequestRefresh$run$1;
        int i;
        long j;
        InterfaceC1730n interfaceC1730n;
        RequestRefreshReason requestRefreshReason2 = requestRefreshReason;
        try {
            if (nv0Var instanceof SharedRequestRefresh$run$1) {
                sharedRequestRefresh$run$1 = (SharedRequestRefresh$run$1) nv0Var;
                int i2 = sharedRequestRefresh$run$1.f11870A;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    sharedRequestRefresh$run$1.f11870A = i2 - Integer.MIN_VALUE;
                    Object obj = sharedRequestRefresh$run$1.f11874v;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = sharedRequestRefresh$run$1.f11870A;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        long longValue = ((Number) this.nowElapsedMs.invoke()).longValue();
                        try {
                            u52 u52Var = this.refresh;
                            sharedRequestRefresh$run$1.f11871d = null;
                            sharedRequestRefresh$run$1.f11872e = requestRefreshReason2;
                            sharedRequestRefresh$run$1.f11873i = longValue;
                            sharedRequestRefresh$run$1.f11870A = 1;
                            obj = u52Var.invoke(str, requestRefreshReason2, sharedRequestRefresh$run$1);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            j = longValue;
                        } catch (Exception e) {
                            e = e;
                            j = longValue;
                            FlowLoggerKt.logw$default(f11844j, db0.m9159i("#auth pre-request refresh threw type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                            interfaceC1730n = InterfaceC1730n.b.f11952a;
                            this.cooldown.m19978b(interfaceC1730n.getToken() == null, ((Number) this.nowEpochMs.invoke()).longValue());
                            long longValue2 = ((Number) this.nowElapsedMs.invoke()).longValue() - j;
                            StringBuilder m11491m = AbstractC2387g.m11491m("#auth pre-request refresh reason=", requestRefreshReason2.getLabel(), " outcome=", interfaceC1730n.getLabel(), " ms=");
                            m11491m.append(longValue2);
                            String sb = m11491m.toString();
                            if (interfaceC1730n.getToken() == null) {
                            }
                            AuthSignalTelemetry.f11456a.m5012l(requestRefreshReason2.getLabel(), interfaceC1730n.getLabel(), longValue2, interfaceC1730n.getToken() != null);
                            return interfaceC1730n;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j = sharedRequestRefresh$run$1.f11873i;
                        requestRefreshReason2 = (RequestRefreshReason) sharedRequestRefresh$run$1.f11872e;
                        try {
                            AbstractC3244b.m14748b(obj);
                        } catch (Exception e2) {
                            e = e2;
                            FlowLoggerKt.logw$default(f11844j, db0.m9159i("#auth pre-request refresh threw type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                            interfaceC1730n = InterfaceC1730n.b.f11952a;
                            this.cooldown.m19978b(interfaceC1730n.getToken() == null, ((Number) this.nowEpochMs.invoke()).longValue());
                            long longValue22 = ((Number) this.nowElapsedMs.invoke()).longValue() - j;
                            StringBuilder m11491m2 = AbstractC2387g.m11491m("#auth pre-request refresh reason=", requestRefreshReason2.getLabel(), " outcome=", interfaceC1730n.getLabel(), " ms=");
                            m11491m2.append(longValue22);
                            String sb2 = m11491m2.toString();
                            if (interfaceC1730n.getToken() == null) {
                            }
                            AuthSignalTelemetry.f11456a.m5012l(requestRefreshReason2.getLabel(), interfaceC1730n.getLabel(), longValue22, interfaceC1730n.getToken() != null);
                            return interfaceC1730n;
                        }
                    }
                    interfaceC1730n = (InterfaceC1730n) obj;
                    this.cooldown.m19978b(interfaceC1730n.getToken() == null, ((Number) this.nowEpochMs.invoke()).longValue());
                    long longValue222 = ((Number) this.nowElapsedMs.invoke()).longValue() - j;
                    StringBuilder m11491m22 = AbstractC2387g.m11491m("#auth pre-request refresh reason=", requestRefreshReason2.getLabel(), " outcome=", interfaceC1730n.getLabel(), " ms=");
                    m11491m22.append(longValue222);
                    String sb22 = m11491m22.toString();
                    if (interfaceC1730n.getToken() == null) {
                        FlowLoggerKt.logi(f11844j, sb22);
                    } else {
                        FlowLoggerKt.logw$default(f11844j, sb22, (Throwable) null, 4, (Object) null);
                    }
                    AuthSignalTelemetry.f11456a.m5012l(requestRefreshReason2.getLabel(), interfaceC1730n.getLabel(), longValue222, interfaceC1730n.getToken() != null);
                    return interfaceC1730n;
                }
            }
            if (i != 0) {
            }
            interfaceC1730n = (InterfaceC1730n) obj;
            this.cooldown.m19978b(interfaceC1730n.getToken() == null, ((Number) this.nowEpochMs.invoke()).longValue());
            long longValue2222 = ((Number) this.nowElapsedMs.invoke()).longValue() - j;
            StringBuilder m11491m222 = AbstractC2387g.m11491m("#auth pre-request refresh reason=", requestRefreshReason2.getLabel(), " outcome=", interfaceC1730n.getLabel(), " ms=");
            m11491m222.append(longValue2222);
            String sb222 = m11491m222.toString();
            if (interfaceC1730n.getToken() == null) {
            }
            AuthSignalTelemetry.f11456a.m5012l(requestRefreshReason2.getLabel(), interfaceC1730n.getLabel(), longValue2222, interfaceC1730n.getToken() != null);
            return interfaceC1730n;
        } catch (CancellationException e3) {
            throw e3;
        }
        sharedRequestRefresh$run$1 = new SharedRequestRefresh$run$1(this, nv0Var);
        Object obj2 = sharedRequestRefresh$run$1.f11874v;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sharedRequestRefresh$run$1.f11870A;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5193c(String str, RequestRefreshReason requestRefreshReason, nv0<? super String> nv0Var) {
        SharedRequestRefresh$await$1 sharedRequestRefresh$await$1;
        int i;
        InterfaceC1730n interfaceC1730n;
        String token;
        if (nv0Var instanceof SharedRequestRefresh$await$1) {
            sharedRequestRefresh$await$1 = (SharedRequestRefresh$await$1) nv0Var;
            int i2 = sharedRequestRefresh$await$1.f11859w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sharedRequestRefresh$await$1.f11859w = i2 - Integer.MIN_VALUE;
                Object obj = sharedRequestRefresh$await$1.f11857i;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = sharedRequestRefresh$await$1.f11859w;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    SharedRequestRefresh$await$result$1 sharedRequestRefresh$await$result$1 = new SharedRequestRefresh$await$result$1(this, str, requestRefreshReason, null);
                    sharedRequestRefresh$await$1.f11855d = str;
                    sharedRequestRefresh$await$1.f11856e = requestRefreshReason;
                    sharedRequestRefresh$await$1.f11859w = 1;
                    obj = TimeoutKt.m15383c(2000L, sharedRequestRefresh$await$result$1, sharedRequestRefresh$await$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    requestRefreshReason = (RequestRefreshReason) sharedRequestRefresh$await$1.f11856e;
                    str = (String) sharedRequestRefresh$await$1.f11855d;
                    AbstractC3244b.m14748b(obj);
                }
                interfaceC1730n = (InterfaceC1730n) obj;
                if (interfaceC1730n == null) {
                    FlowLoggerKt.logw$default(f11844j, db0.m9160j("#auth pre-request refresh reason=", requestRefreshReason.getLabel(), " outcome=budget_timeout"), (Throwable) null, 4, (Object) null);
                    AuthSignalTelemetry.f11456a.m5013m(requestRefreshReason.getLabel());
                }
                return (interfaceC1730n != null || (token = interfaceC1730n.getToken()) == null) ? str : token;
            }
        }
        sharedRequestRefresh$await$1 = new SharedRequestRefresh$await$1(this, nv0Var);
        Object obj2 = sharedRequestRefresh$await$1.f11857i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sharedRequestRefresh$await$1.f11859w;
        if (i != 0) {
        }
        interfaceC1730n = (InterfaceC1730n) obj2;
        if (interfaceC1730n == null) {
        }
        if (interfaceC1730n != null) {
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/auth/SharedRequestRefresh$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.SharedRequestRefresh$a */
    public static final class C1715a {
        public /* synthetic */ C1715a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1715a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SharedRequestRefresh(CoroutineScope coroutineScope, v45 v45Var, CoroutineDispatcher coroutineDispatcher, Function0 function0, Function0 function02, u52 u52Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, v45Var, coroutineDispatcher, (i & 8) != 0 ? C17131.f11853d : function0, (i & 16) != 0 ? C17142.f11854d : function02, u52Var);
        if ((i & 4) != 0) {
            DefaultScheduler defaultScheduler = Dispatchers.f28594a;
            coroutineDispatcher = DefaultIoScheduler.f29260e;
        }
    }
}

// ===== FILE: com/wispr/auth/UserMetadata.java =====
package com.wispr.auth;

import com.revenuecat.purchases.p006ui.revenuecatui.activity.PaywallActivityArgsKt;
import com.wispr.analytics.CustomerIoInteractor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.hv2;
import p000.xp5;
import p000.yu2;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R%\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u0005\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR%\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u0005\u0012\u0004\b\b(\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR%\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u0005\u0012\u0004\b\b(\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR'\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u0005\u0012\u0004\b\b(\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR'\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u0005\u0012\u0004\b\b(\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR'\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u0005\u0012\u0004\b\b(\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\fÊ\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0007\u0010\u0002¨\u0006$"}, m14736d2 = {"Lcom/wispr/auth/UserMetadata;", "", CustomerIoInteractor.TRAIT_EMAIL, "", "fullName", "name", "avatarUrl", "firstName", "lastName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "Lcom/squareup/moshi/Json;", "getFullName", "full_name", "getName", "getAvatarUrl", "avatar_url", "getFirstName", "first_name", "getLastName", "last_name", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared", "Lcom/squareup/moshi/JsonClass;", "generateAdapter"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
@hv2(generateAdapter = PaywallActivityArgsKt.DEFAULT_DISPLAY_DISMISS_BUTTON)
/* loaded from: classes2.dex */
public final /* data */ class UserMetadata {

    @yu2(name = "avatar_url")
    private final String avatarUrl;

    @yu2(name = CustomerIoInteractor.TRAIT_EMAIL)
    private final String email;

    @yu2(name = "first_name")
    private final String firstName;

    @yu2(name = "full_name")
    private final String fullName;

    @yu2(name = "last_name")
    private final String lastName;

    @yu2(name = "name")
    private final String name;

    public /* synthetic */ UserMetadata(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }

    public static /* synthetic */ UserMetadata copy$default(UserMetadata userMetadata, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userMetadata.email;
        }
        if ((i & 2) != 0) {
            str2 = userMetadata.fullName;
        }
        if ((i & 4) != 0) {
            str3 = userMetadata.name;
        }
        if ((i & 8) != 0) {
            str4 = userMetadata.avatarUrl;
        }
        if ((i & 16) != 0) {
            str5 = userMetadata.firstName;
        }
        if ((i & 32) != 0) {
            str6 = userMetadata.lastName;
        }
        String str7 = str5;
        String str8 = str6;
        return userMetadata.copy(str, str2, str3, str4, str7, str8);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFullName() {
        return this.fullName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    /* renamed from: component5, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    public final UserMetadata copy(String email, String fullName, String name, String avatarUrl, String firstName, String lastName) {
        email.getClass();
        fullName.getClass();
        name.getClass();
        return new UserMetadata(email, fullName, name, avatarUrl, firstName, lastName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserMetadata)) {
            return false;
        }
        UserMetadata userMetadata = (UserMetadata) other;
        return Intrinsics.m14858c(this.email, userMetadata.email) && Intrinsics.m14858c(this.fullName, userMetadata.fullName) && Intrinsics.m14858c(this.name, userMetadata.name) && Intrinsics.m14858c(this.avatarUrl, userMetadata.avatarUrl) && Intrinsics.m14858c(this.firstName, userMetadata.firstName) && Intrinsics.m14858c(this.lastName, userMetadata.lastName);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int m20974f = xp5.m20974f(xp5.m20974f(this.email.hashCode() * 31, this.fullName, 31), this.name, 31);
        String str = this.avatarUrl;
        int hashCode = (m20974f + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.firstName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastName;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.email;
        String str2 = this.fullName;
        String str3 = this.name;
        String str4 = this.avatarUrl;
        String str5 = this.firstName;
        String str6 = this.lastName;
        StringBuilder m11491m = AbstractC2387g.m11491m("UserMetadata(email=", str, ", fullName=", str2, ", name=");
        xp5.m20992x(m11491m, str3, ", avatarUrl=", str4, ", firstName=");
        return db0.m9166p(m11491m, str5, ", lastName=", str6, ")");
    }

    public UserMetadata(String str, String str2, String str3, String str4, String str5, String str6) {
        xp5.m20991w(str, str2, str3);
        this.email = str;
        this.fullName = str2;
        this.name = str3;
        this.avatarUrl = str4;
        this.firstName = str5;
        this.lastName = str6;
    }
}

// ===== FILE: com/wispr/auth/VerifyOtpFailure.java =====
package com.wispr.auth;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/auth/VerifyOtpFailure;", "", "", "message", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "i", "v", "w", "A", "B", "L", "M", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class VerifyOtpFailure {

    /* renamed from: N */
    private static final /* synthetic */ VerifyOtpFailure[] f11880N;

    /* renamed from: O */
    private static final /* synthetic */ qm1 f11881O;

    /* renamed from: d, reason: from kotlin metadata */
    private final String message;

    /* renamed from: e */
    public static final VerifyOtpFailure f11882e = new VerifyOtpFailure("CODE_REJECTED", 0, "That code is incorrect or has expired. Please try again or request a new one.");

    /* renamed from: i */
    public static final VerifyOtpFailure f11883i = new VerifyOtpFailure("RATE_LIMITED", 1, "Too many attempts. Please wait a moment and try again.");

    /* renamed from: v */
    public static final VerifyOtpFailure f11884v = new VerifyOtpFailure("UNAVAILABLE", 2, "Verification is temporarily unavailable. Please try again in a few minutes.");

    /* renamed from: w */
    public static final VerifyOtpFailure f11885w = new VerifyOtpFailure("SIGN_IN_AGAIN", 3, "We couldn't finish signing you in. Please go back and sign in again.");

    /* renamed from: A */
    public static final VerifyOtpFailure f11876A = new VerifyOtpFailure("DELETION_IN_PROGRESS", 4, "Your previous account is still being deleted. Please try again in a few minutes.");

    /* renamed from: B */
    public static final VerifyOtpFailure f11877B = new VerifyOtpFailure("MOBILE_SIGNIN_DISABLED", 5, C1724h.f11936b);

    /* renamed from: L */
    public static final VerifyOtpFailure f11878L = new VerifyOtpFailure("SERVER_ERROR", 6, "Something went wrong on our end. Please try again later.");

    /* renamed from: M */
    public static final VerifyOtpFailure f11879M = new VerifyOtpFailure("UNKNOWN", 7, "Couldn't verify the code. Please try again.");

    static {
        VerifyOtpFailure[] m5196b = m5196b();
        f11880N = m5196b;
        f11881O = AbstractC3261a.m14855a(m5196b);
    }

    private VerifyOtpFailure(String str, int i, String str2) {
        this.message = str2;
    }

    /* renamed from: b */
    private static final /* synthetic */ VerifyOtpFailure[] m5196b() {
        return new VerifyOtpFailure[]{f11882e, f11883i, f11884v, f11885w, f11876A, f11877B, f11878L, f11879M};
    }

    /* renamed from: c */
    public static qm1 m5197c() {
        return f11881O;
    }

    public static VerifyOtpFailure valueOf(String str) {
        return (VerifyOtpFailure) Enum.valueOf(VerifyOtpFailure.class, str);
    }

    public static VerifyOtpFailure[] values() {
        return (VerifyOtpFailure[]) f11880N.clone();
    }

    /* renamed from: d, reason: from getter */
    public final String getMessage() {
        return this.message;
    }
}
