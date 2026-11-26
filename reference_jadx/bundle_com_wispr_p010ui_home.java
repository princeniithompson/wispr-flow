
// ===== FILE: com/wispr/p010ui/home/C2062a.java =====
package com.wispr.p010ui.home;

import androidx.compose.foundation.lazy.C0125c;
import kotlin.AbstractC3244b;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;

/* renamed from: com.wispr.ui.home.a */
/* loaded from: classes3.dex */
public final class C2062a implements FlowCollector {

    /* renamed from: d */
    public /* synthetic */ Ref$BooleanRef f14321d;

    /* renamed from: e */
    public /* synthetic */ int f14322e;

    /* renamed from: i */
    public /* synthetic */ C0125c f14323i;

    /* renamed from: v */
    public /* synthetic */ Ref$IntRef f14324v;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m7504a(int i, nv0 nv0Var) {
        HomeScreenKt$HomeScreen$22$1$1$2$emit$1 homeScreenKt$HomeScreen$22$1$1$2$emit$1;
        int i2;
        Ref$BooleanRef ref$BooleanRef = this.f14321d;
        if (nv0Var instanceof HomeScreenKt$HomeScreen$22$1$1$2$emit$1) {
            homeScreenKt$HomeScreen$22$1$1$2$emit$1 = (HomeScreenKt$HomeScreen$22$1$1$2$emit$1) nv0Var;
            int i3 = homeScreenKt$HomeScreen$22$1$1$2$emit$1.f14240v;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                homeScreenKt$HomeScreen$22$1$1$2$emit$1.f14240v = i3 - Integer.MIN_VALUE;
                Object obj = homeScreenKt$HomeScreen$22$1$1$2$emit$1.f14238e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i2 = homeScreenKt$HomeScreen$22$1$1$2$emit$1.f14240v;
                if (i2 != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (!ref$BooleanRef.f27384d && i > this.f14322e && i > 0) {
                        C0125c c0125c = this.f14323i;
                        homeScreenKt$HomeScreen$22$1$1$2$emit$1.f14237d = i;
                        homeScreenKt$HomeScreen$22$1$1$2$emit$1.f14240v = 1;
                        if (C0125c.m656f(c0125c, homeScreenKt$HomeScreen$22$1$1$2$emit$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    this.f14324v.f27386d = i;
                    return Unit.f27308a;
                }
                if (i2 != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = homeScreenKt$HomeScreen$22$1$1$2$emit$1.f14237d;
                AbstractC3244b.m14748b(obj);
                ref$BooleanRef.f27384d = true;
                this.f14324v.f27386d = i;
                return Unit.f27308a;
            }
        }
        homeScreenKt$HomeScreen$22$1$1$2$emit$1 = new HomeScreenKt$HomeScreen$22$1$1$2$emit$1(this, nv0Var);
        Object obj2 = homeScreenKt$HomeScreen$22$1$1$2$emit$1.f14238e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i2 = homeScreenKt$HomeScreen$22$1$1$2$emit$1.f14240v;
        if (i2 != 0) {
        }
        ref$BooleanRef.f27384d = true;
        this.f14324v.f27386d = i;
        return Unit.f27308a;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* bridge */ /* synthetic */ Object emit(Object obj, nv0 nv0Var) {
        return m7504a(((Number) obj).intValue(), nv0Var);
    }
}

// ===== FILE: com/wispr/p010ui/home/C2063b.java =====
package com.wispr.p010ui.home;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;

/* renamed from: com.wispr.ui.home.b */
/* loaded from: classes3.dex */
public final class C2063b implements FlowCollector {

    /* renamed from: d */
    public /* synthetic */ HomeViewModel f14325d;

    /* renamed from: e */
    public /* synthetic */ Context f14326e;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, nv0 nv0Var) {
        Object m7497f = HomeScreenKt$HomeScreen$9$1.m7497f(this.f14325d, this.f14326e, nv0Var);
        return m7497f == CoroutineSingletons.f27361d ? m7497f : Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/ComposableSingletons$HomeScreenKt.java =====
package com.wispr.p010ui.home;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import kotlin.Metadata;
import kotlin.Unit;
import p000.C3582q5;
import p000.a36;
import p000.gp0;
import p000.h76;
import p000.nf4;
import p000.qa7;
import p000.u52;
import p000.xu3;
import p000.y73;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$HomeScreenKt {
    public static final ComposableSingletons$HomeScreenKt INSTANCE = new ComposableSingletons$HomeScreenKt();

    /* renamed from: lambda$-433553796, reason: not valid java name */
    private static u52 f45014lambda$433553796 = new C0303a(false, -433553796, new C3582q5(18));
    private static u52 lambda$426623640 = new C0303a(false, 426623640, new C3582q5(19));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_426623640$lambda$0(y73 y73Var, yo0 yo0Var, int i) {
        y73Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3.f42743d, DpSize.INSTANCE.m22710getLargeD9Ej5fM()));
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__433553796$lambda$0(y73 y73Var, yo0 yo0Var, int i) {
        y73Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d("It's quiet here", qa7.m18211U(AbstractC0119b.m626e(xu3.f42743d, 1.0f), 0.0f, DpSize.INSTANCE.m22718getXxxLargeD9Ej5fM(), 0.0f, 0.0f, 13), ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getWordCountNumberStyle(), gp0Var, 6, 0, 130040);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-433553796$ui, reason: not valid java name */
    public final u52 m22839getLambda$433553796$ui() {
        return f45014lambda$433553796;
    }

    public final u52 getLambda$426623640$ui() {
        return lambda$426623640;
    }
}

// ===== FILE: com/wispr/p010ui/home/EducationCardContent.java =====
package com.wispr.p010ui.home;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\b\u0001\u0010\u0004\u001a\u00020\u0005:\u0002\b\u0006\u0012\f\b\u0001\u0010\u0007\u001a\u00020\u0005:\u0002\b\u0006\u0012\u000e\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005:\u0002\b\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005:\u0002\b\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J`\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0003\u0010\u0004\u001a\u00020\u0005:\u0002\b\u00062\f\b\u0003\u0010\u0007\u001a\u00020\u0005:\u0002\b\u00062\u000e\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005:\u0002\b\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005:\u0002\b\fHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015Ê\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002¨\u0006&"}, m14736d2 = {"Lcom/wispr/ui/home/EducationCardContent;", "", DiagnosticsEntry.ID_KEY, "", "titleResId", "", "Landroidx/annotation/StringRes;", "subtitleResId", "videoResId", "Landroidx/annotation/RawRes;", "videoUrl", "thumbnailResId", "Landroidx/annotation/DrawableRes;", "<init>", "(Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "getTitleResId", "()I", "getSubtitleResId", "getVideoResId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVideoUrl", "getThumbnailResId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lcom/wispr/ui/home/EducationCardContent;", "equals", "", "other", "hashCode", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EducationCardContent {
    public static final int $stable = 0;
    private final String id;
    private final int subtitleResId;
    private final Integer thumbnailResId;
    private final int titleResId;
    private final Integer videoResId;
    private final String videoUrl;

    public /* synthetic */ EducationCardContent(String str, int i, int i2, Integer num, String str2, Integer num2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, (i3 & 8) != 0 ? null : num, (i3 & 16) != 0 ? null : str2, (i3 & 32) != 0 ? null : num2);
    }

    public static /* synthetic */ EducationCardContent copy$default(EducationCardContent educationCardContent, String str, int i, int i2, Integer num, String str2, Integer num2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = educationCardContent.id;
        }
        if ((i3 & 2) != 0) {
            i = educationCardContent.titleResId;
        }
        if ((i3 & 4) != 0) {
            i2 = educationCardContent.subtitleResId;
        }
        if ((i3 & 8) != 0) {
            num = educationCardContent.videoResId;
        }
        if ((i3 & 16) != 0) {
            str2 = educationCardContent.videoUrl;
        }
        if ((i3 & 32) != 0) {
            num2 = educationCardContent.thumbnailResId;
        }
        String str3 = str2;
        Integer num3 = num2;
        return educationCardContent.copy(str, i, i2, num, str3, num3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTitleResId() {
        return this.titleResId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSubtitleResId() {
        return this.subtitleResId;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getVideoResId() {
        return this.videoResId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getThumbnailResId() {
        return this.thumbnailResId;
    }

    public final EducationCardContent copy(String id, int titleResId, int subtitleResId, Integer videoResId, String videoUrl, Integer thumbnailResId) {
        id.getClass();
        return new EducationCardContent(id, titleResId, subtitleResId, videoResId, videoUrl, thumbnailResId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EducationCardContent)) {
            return false;
        }
        EducationCardContent educationCardContent = (EducationCardContent) other;
        return Intrinsics.m14858c(this.id, educationCardContent.id) && this.titleResId == educationCardContent.titleResId && this.subtitleResId == educationCardContent.subtitleResId && Intrinsics.m14858c(this.videoResId, educationCardContent.videoResId) && Intrinsics.m14858c(this.videoUrl, educationCardContent.videoUrl) && Intrinsics.m14858c(this.thumbnailResId, educationCardContent.thumbnailResId);
    }

    public final String getId() {
        return this.id;
    }

    public final int getSubtitleResId() {
        return this.subtitleResId;
    }

    public final Integer getThumbnailResId() {
        return this.thumbnailResId;
    }

    public final int getTitleResId() {
        return this.titleResId;
    }

    public final Integer getVideoResId() {
        return this.videoResId;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        int m19169a = sx2.m19169a(this.subtitleResId, sx2.m19169a(this.titleResId, this.id.hashCode() * 31, 31), 31);
        Integer num = this.videoResId;
        int hashCode = (m19169a + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.videoUrl;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.thumbnailResId;
        return hashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        int i = this.titleResId;
        int i2 = this.subtitleResId;
        Integer num = this.videoResId;
        String str2 = this.videoUrl;
        Integer num2 = this.thumbnailResId;
        StringBuilder m19190v = sx2.m19190v(i, "EducationCardContent(id=", str, ", titleResId=", ", subtitleResId=");
        m19190v.append(i2);
        m19190v.append(", videoResId=");
        m19190v.append(num);
        m19190v.append(", videoUrl=");
        m19190v.append(str2);
        m19190v.append(", thumbnailResId=");
        m19190v.append(num2);
        m19190v.append(")");
        return m19190v.toString();
    }

    public EducationCardContent(String str, int i, int i2, Integer num, String str2, Integer num2) {
        str.getClass();
        this.id = str;
        this.titleResId = i;
        this.subtitleResId = i2;
        this.videoResId = num;
        this.videoUrl = str2;
        this.thumbnailResId = num2;
    }
}

// ===== FILE: com/wispr/p010ui/home/HistoryRetryDecision.java =====
package com.wispr.p010ui.home;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/home/HistoryRetryDecision;", "", "Write", "Fail", "Lcom/wispr/ui/home/HistoryRetryDecision$Fail;", "Lcom/wispr/ui/home/HistoryRetryDecision$Write;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface HistoryRetryDecision {

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/home/HistoryRetryDecision$Fail;", "Lcom/wispr/ui/home/HistoryRetryDecision;", "message", "Lcom/wispr/ui/home/RetryFailureMessage;", "<init>", "(Lcom/wispr/ui/home/RetryFailureMessage;)V", "getMessage", "()Lcom/wispr/ui/home/RetryFailureMessage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Fail implements HistoryRetryDecision {
        public static final int $stable = 0;
        private final RetryFailureMessage message;

        public Fail(RetryFailureMessage retryFailureMessage) {
            retryFailureMessage.getClass();
            this.message = retryFailureMessage;
        }

        public static /* synthetic */ Fail copy$default(Fail fail, RetryFailureMessage retryFailureMessage, int i, Object obj) {
            if ((i & 1) != 0) {
                retryFailureMessage = fail.message;
            }
            return fail.copy(retryFailureMessage);
        }

        /* renamed from: component1, reason: from getter */
        public final RetryFailureMessage getMessage() {
            return this.message;
        }

        public final Fail copy(RetryFailureMessage message) {
            message.getClass();
            return new Fail(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Fail) && this.message == ((Fail) other).message;
        }

        public final RetryFailureMessage getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "Fail(message=" + this.message + ")";
        }
    }

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/home/HistoryRetryDecision$Write;", "Lcom/wispr/ui/home/HistoryRetryDecision;", "update", "Lcom/wispr/ui/home/RetryRowUpdate;", "<init>", "(Lcom/wispr/ui/home/RetryRowUpdate;)V", "getUpdate", "()Lcom/wispr/ui/home/RetryRowUpdate;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Write implements HistoryRetryDecision {
        public static final int $stable = 8;
        private final RetryRowUpdate update;

        public Write(RetryRowUpdate retryRowUpdate) {
            retryRowUpdate.getClass();
            this.update = retryRowUpdate;
        }

        public static /* synthetic */ Write copy$default(Write write, RetryRowUpdate retryRowUpdate, int i, Object obj) {
            if ((i & 1) != 0) {
                retryRowUpdate = write.update;
            }
            return write.copy(retryRowUpdate);
        }

        /* renamed from: component1, reason: from getter */
        public final RetryRowUpdate getUpdate() {
            return this.update;
        }

        public final Write copy(RetryRowUpdate update) {
            update.getClass();
            return new Write(update);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Write) && Intrinsics.m14858c(this.update, ((Write) other).update);
        }

        public final RetryRowUpdate getUpdate() {
            return this.update;
        }

        public int hashCode() {
            return this.update.hashCode();
        }

        public String toString() {
            return "Write(update=" + this.update + ")";
        }
    }
}

// ===== FILE: com/wispr/p010ui/home/HistoryRetryKt.java =====
package com.wispr.p010ui.home;

import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.data.transcription.TranscribeResult;
import com.wispr.data.transcription.TranscriptionContractKt;
import com.wispr.p010ui.home.HistoryRetryDecision;
import com.wispr.shared.analytics.PasteTextStatus;
import com.wispr.transcription.TranscribeInteractor;
import com.wispr.transcription.TranscribeRepository;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, m14736d2 = {"historyRetryDecision", "Lcom/wispr/ui/home/HistoryRetryDecision;", AuthSignalTelemetry.C1705a.OUTCOME, "Lcom/wispr/transcription/TranscribeInteractor$FileTranscribeOutcome;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class HistoryRetryKt {
    public static final HistoryRetryDecision historyRetryDecision(TranscribeInteractor.FileTranscribeOutcome fileTranscribeOutcome) {
        fileTranscribeOutcome.getClass();
        Objects.checkIndex(0, 3);
        if (fileTranscribeOutcome != null) {
            if (fileTranscribeOutcome instanceof TranscribeInteractor.FileTranscribeOutcome.Success) {
                TranscribeResult result = ((TranscribeInteractor.FileTranscribeOutcome.Success) fileTranscribeOutcome).getResult();
                String plainText = result.getPlainText();
                String str = (plainText == null || StringsKt.m15169N(plainText)) ? null : plainText;
                return new HistoryRetryDecision.Write(str == null ? new RetryRowUpdate(null, null, null, TranscribeRepository.EMPTY_TRANSCRIPTION_STATUS, result.getDetectedLanguage(), Double.valueOf(TranscriptionContractKt.getToAudioDurationSecondsDouble(result)), null, null) : new RetryRowUpdate(str, str, result.getLlmText(), PasteTextStatus.FORMATTED.getValue(), result.getDetectedLanguage(), Double.valueOf(TranscriptionContractKt.getToAudioDurationSecondsDouble(result)), str, result.getServerStats()));
            }
            if (fileTranscribeOutcome instanceof TranscribeInteractor.FileTranscribeOutcome.Failure) {
                return new HistoryRetryDecision.Fail(((TranscribeInteractor.FileTranscribeOutcome.Failure) fileTranscribeOutcome).getKind() == TranscribeInteractor.HttpFallbackFailure.FILE_TOO_LARGE ? RetryFailureMessage.TOO_LONG : RetryFailureMessage.GENERIC);
            }
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeListItem.java =====
package com.wispr.p010ui.home;

import com.wispr.data.transcription.TranscriptionHistoryEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007Ê\u0001\f\b\t\u0012\b\b\n\u0012\u0004\b\u0003\u0010\u0000¨\u0006\b"}, m14736d2 = {"Lcom/wispr/ui/home/HomeListItem;", "", "<init>", "()V", "DayHeader", "Transcript", "Lcom/wispr/ui/home/HomeListItem$DayHeader;", "Lcom/wispr/ui/home/HomeListItem$Transcript;", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class HomeListItem {
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/ui/home/HomeListItem$DayHeader;", "Lcom/wispr/ui/home/HomeListItem;", "label", "", "dateKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getDateKey", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class DayHeader extends HomeListItem {
        public static final int $stable = 0;
        private final String dateKey;
        private final String label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DayHeader(String str, String str2) {
            super(null);
            str.getClass();
            str2.getClass();
            this.label = str;
            this.dateKey = str2;
        }

        public static /* synthetic */ DayHeader copy$default(DayHeader dayHeader, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dayHeader.label;
            }
            if ((i & 2) != 0) {
                str2 = dayHeader.dateKey;
            }
            return dayHeader.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDateKey() {
            return this.dateKey;
        }

        public final DayHeader copy(String label, String dateKey) {
            label.getClass();
            dateKey.getClass();
            return new DayHeader(label, dateKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DayHeader)) {
                return false;
            }
            DayHeader dayHeader = (DayHeader) other;
            return Intrinsics.m14858c(this.label, dayHeader.label) && Intrinsics.m14858c(this.dateKey, dayHeader.dateKey);
        }

        public final String getDateKey() {
            return this.dateKey;
        }

        public final String getLabel() {
            return this.label;
        }

        public int hashCode() {
            return this.dateKey.hashCode() + (this.label.hashCode() * 31);
        }

        public String toString() {
            return db0.m9161k("DayHeader(label=", this.label, ", dateKey=", this.dateKey, ")");
        }
    }

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/home/HomeListItem$Transcript;", "Lcom/wispr/ui/home/HomeListItem;", "entity", "Lcom/wispr/data/transcription/TranscriptionHistoryEntity;", "<init>", "(Lcom/wispr/data/transcription/TranscriptionHistoryEntity;)V", "getEntity", "()Lcom/wispr/data/transcription/TranscriptionHistoryEntity;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Transcript extends HomeListItem {
        public static final int $stable = 8;
        private final TranscriptionHistoryEntity entity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Transcript(TranscriptionHistoryEntity transcriptionHistoryEntity) {
            super(null);
            transcriptionHistoryEntity.getClass();
            this.entity = transcriptionHistoryEntity;
        }

        public static /* synthetic */ Transcript copy$default(Transcript transcript, TranscriptionHistoryEntity transcriptionHistoryEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                transcriptionHistoryEntity = transcript.entity;
            }
            return transcript.copy(transcriptionHistoryEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final TranscriptionHistoryEntity getEntity() {
            return this.entity;
        }

        public final Transcript copy(TranscriptionHistoryEntity entity) {
            entity.getClass();
            return new Transcript(entity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Transcript) && Intrinsics.m14858c(this.entity, ((Transcript) other).entity);
        }

        public final TranscriptionHistoryEntity getEntity() {
            return this.entity;
        }

        public int hashCode() {
            return this.entity.hashCode();
        }

        public String toString() {
            return "Transcript(entity=" + this.entity + ")";
        }
    }

    public /* synthetic */ HomeListItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private HomeListItem() {
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$10$1.java =====
package com.wispr.p010ui.home;

import com.wispr.p010ui.view.ErrorCard;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$10$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$10$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ HomeViewModel f14189d;

    /* renamed from: e */
    public final /* synthetic */ ErrorCard.MicPermissionErrorMissingCard f14190e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14191i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$10$1(HomeViewModel homeViewModel, ErrorCard.MicPermissionErrorMissingCard micPermissionErrorMissingCard, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14189d = homeViewModel;
        this.f14190e = micPermissionErrorMissingCard;
        this.f14191i = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$10$1(this.f14189d, this.f14190e, this.f14191i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$10$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        HomeViewModel homeViewModel = this.f14189d;
        ErrorCard.MicPermissionErrorMissingCard micPermissionErrorMissingCard = this.f14190e;
        homeViewModel.removeActionCard(micPermissionErrorMissingCard);
        if (!((Boolean) this.f14191i.getValue()).booleanValue()) {
            homeViewModel.addActionCard(micPermissionErrorMissingCard);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$11$1.java =====
package com.wispr.p010ui.home;

import com.wispr.p010ui.view.ErrorCard;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$11$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$11$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ HomeViewModel f14192d;

    /* renamed from: e */
    public final /* synthetic */ ErrorCard.OnScreenPermissionMissingErrorCard f14193e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14194i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$11$1(HomeViewModel homeViewModel, ErrorCard.OnScreenPermissionMissingErrorCard onScreenPermissionMissingErrorCard, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14192d = homeViewModel;
        this.f14193e = onScreenPermissionMissingErrorCard;
        this.f14194i = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$11$1(this.f14192d, this.f14193e, this.f14194i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$11$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        HomeViewModel homeViewModel = this.f14192d;
        ErrorCard.OnScreenPermissionMissingErrorCard onScreenPermissionMissingErrorCard = this.f14193e;
        homeViewModel.removeActionCard(onScreenPermissionMissingErrorCard);
        if (!((Boolean) this.f14194i.getValue()).booleanValue()) {
            homeViewModel.addActionCard(onScreenPermissionMissingErrorCard);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$12$1.java =====
package com.wispr.p010ui.home;

import com.wispr.p010ui.view.ErrorCard;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$12$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$12$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ HomeViewModel f14195d;

    /* renamed from: e */
    public final /* synthetic */ ErrorCard.AccessibilityPermissionMissingErrorCard f14196e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14197i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$12$1(HomeViewModel homeViewModel, ErrorCard.AccessibilityPermissionMissingErrorCard accessibilityPermissionMissingErrorCard, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14195d = homeViewModel;
        this.f14196e = accessibilityPermissionMissingErrorCard;
        this.f14197i = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$12$1(this.f14195d, this.f14196e, this.f14197i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$12$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        HomeViewModel homeViewModel = this.f14195d;
        ErrorCard.AccessibilityPermissionMissingErrorCard accessibilityPermissionMissingErrorCard = this.f14196e;
        homeViewModel.removeActionCard(accessibilityPermissionMissingErrorCard);
        if (!((Boolean) this.f14197i.getValue()).booleanValue()) {
            homeViewModel.addActionCard(accessibilityPermissionMissingErrorCard);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$13$1.java =====
package com.wispr.p010ui.home;

import com.wispr.data.flowbar.AccessibilityHealth;
import com.wispr.p010ui.view.WarningCard;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$13$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$13$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ HomeViewModel f14198d;

    /* renamed from: e */
    public final /* synthetic */ WarningCard.AccessibilityServiceUnresponsiveWarningCard f14199e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14200i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$13$1(HomeViewModel homeViewModel, WarningCard.AccessibilityServiceUnresponsiveWarningCard accessibilityServiceUnresponsiveWarningCard, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14198d = homeViewModel;
        this.f14199e = accessibilityServiceUnresponsiveWarningCard;
        this.f14200i = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$13$1(this.f14198d, this.f14199e, this.f14200i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$13$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        HomeViewModel homeViewModel = this.f14198d;
        WarningCard.AccessibilityServiceUnresponsiveWarningCard accessibilityServiceUnresponsiveWarningCard = this.f14199e;
        homeViewModel.removeActionCard(accessibilityServiceUnresponsiveWarningCard);
        boolean z = this.f14200i.getValue() == AccessibilityHealth.ServiceUnresponsive && homeViewModel.isAccessibilityRecoverySurfacingEnabled();
        if (z) {
            homeViewModel.addActionCard(accessibilityServiceUnresponsiveWarningCard);
        }
        homeViewModel.onRecoveryCardState(z);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$14$1.java =====
package com.wispr.p010ui.home;

import com.wispr.data.flowbar.AccessibilityHealth;
import com.wispr.data.flowbar.GhostKind;
import com.wispr.p010ui.view.WarningCard;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.f35;
import p000.nv0;
import p000.nz2;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$14$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$14$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ HomeViewModel f14201d;

    /* renamed from: e */
    public final /* synthetic */ zt5 f14202e;

    /* renamed from: i */
    public final /* synthetic */ WarningCard.AccessibilityServiceUnresponsiveWarningCard f14203i;

    /* renamed from: v */
    public final /* synthetic */ WarningCard.AccessibilityGhostWarningCard f14204v;

    /* renamed from: w */
    public final /* synthetic */ zt5 f14205w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$14$1(HomeViewModel homeViewModel, zt5 zt5Var, WarningCard.AccessibilityServiceUnresponsiveWarningCard accessibilityServiceUnresponsiveWarningCard, WarningCard.AccessibilityGhostWarningCard accessibilityGhostWarningCard, zt5 zt5Var2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14201d = homeViewModel;
        this.f14202e = zt5Var;
        this.f14203i = accessibilityServiceUnresponsiveWarningCard;
        this.f14204v = accessibilityGhostWarningCard;
        this.f14205w = zt5Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$14$1(this.f14201d, this.f14202e, this.f14203i, this.f14204v, this.f14205w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$14$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GhostKind HomeScreen$lambda$32;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        nz2 orCreateKotlinClass = f35.f17688a.getOrCreateKotlinClass(WarningCard.AccessibilityGhostWarningCard.class);
        HomeViewModel homeViewModel = this.f14201d;
        homeViewModel.removeActionCardsByClass(orCreateKotlinClass);
        HomeScreen$lambda$32 = HomeScreenKt.HomeScreen$lambda$32(this.f14205w);
        GhostKind ghostKind = GhostKind.None;
        WarningCard.AccessibilityServiceUnresponsiveWarningCard accessibilityServiceUnresponsiveWarningCard = this.f14203i;
        zt5 zt5Var = this.f14202e;
        if (HomeScreen$lambda$32 != ghostKind && zt5Var.getValue() != AccessibilityHealth.Healthy) {
            homeViewModel.removeActionCard(accessibilityServiceUnresponsiveWarningCard);
            homeViewModel.addActionCard(this.f14204v);
        } else if (zt5Var.getValue() == AccessibilityHealth.ServiceUnresponsive && homeViewModel.isAccessibilityRecoverySurfacingEnabled()) {
            homeViewModel.addActionCard(accessibilityServiceUnresponsiveWarningCard);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$15$1.java =====
package com.wispr.p010ui.home;

import com.wispr.p010ui.view.WarningCard;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$15$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$15$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ HomeViewModel f14206d;

    /* renamed from: e */
    public final /* synthetic */ WarningCard.BatteryOptimizationWarningCard f14207e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14208i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$15$1(HomeViewModel homeViewModel, WarningCard.BatteryOptimizationWarningCard batteryOptimizationWarningCard, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14206d = homeViewModel;
        this.f14207e = batteryOptimizationWarningCard;
        this.f14208i = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$15$1(this.f14206d, this.f14207e, this.f14208i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$15$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        HomeViewModel homeViewModel = this.f14206d;
        WarningCard.BatteryOptimizationWarningCard batteryOptimizationWarningCard = this.f14207e;
        homeViewModel.removeActionCard(batteryOptimizationWarningCard);
        if (!((Boolean) this.f14208i.getValue()).booleanValue()) {
            homeViewModel.addActionCard(batteryOptimizationWarningCard);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$16$1.java =====
package com.wispr.p010ui.home;

import com.wispr.p010ui.view.WarningCard;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$16$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$16$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ HomeViewModel f14209d;

    /* renamed from: e */
    public final /* synthetic */ WarningCard.SnoozeActiveCard f14210e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14211i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$16$1(HomeViewModel homeViewModel, WarningCard.SnoozeActiveCard snoozeActiveCard, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14209d = homeViewModel;
        this.f14210e = snoozeActiveCard;
        this.f14211i = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$16$1(this.f14209d, this.f14210e, this.f14211i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$16$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        HomeViewModel homeViewModel = this.f14209d;
        WarningCard.SnoozeActiveCard snoozeActiveCard = this.f14210e;
        homeViewModel.removeActionCard(snoozeActiveCard);
        if (((Boolean) this.f14211i.getValue()).booleanValue()) {
            homeViewModel.addActionCard(snoozeActiveCard);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$17$1.java =====
package com.wispr.p010ui.home;

import com.wispr.p010ui.view.WarningCard;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$17$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$17$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ HomeViewModel f14212d;

    /* renamed from: e */
    public final /* synthetic */ WarningCard.ServiceNotRunningWarningCard f14213e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14214i;

    /* renamed from: v */
    public final /* synthetic */ zt5 f14215v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$17$1(HomeViewModel homeViewModel, WarningCard.ServiceNotRunningWarningCard serviceNotRunningWarningCard, zt5 zt5Var, zt5 zt5Var2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14212d = homeViewModel;
        this.f14213e = serviceNotRunningWarningCard;
        this.f14214i = zt5Var;
        this.f14215v = zt5Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$17$1(this.f14212d, this.f14213e, this.f14214i, this.f14215v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$17$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean HomeScreen$lambda$41;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        HomeViewModel homeViewModel = this.f14212d;
        WarningCard.ServiceNotRunningWarningCard serviceNotRunningWarningCard = this.f14213e;
        homeViewModel.removeActionCard(serviceNotRunningWarningCard);
        if (!((Boolean) this.f14214i.getValue()).booleanValue()) {
            HomeScreen$lambda$41 = HomeScreenKt.HomeScreen$lambda$41(this.f14215v);
            if (HomeScreen$lambda$41) {
                homeViewModel.addActionCard(serviceNotRunningWarningCard);
            }
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$18$1.java =====
package com.wispr.p010ui.home;

import com.wispr.p010ui.view.PersonalizationCard;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$18$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$18$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ HomeViewModel f14216d;

    /* renamed from: e */
    public final /* synthetic */ PersonalizationCard.StylePersonalizationCard f14217e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14218i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$18$1(HomeViewModel homeViewModel, PersonalizationCard.StylePersonalizationCard stylePersonalizationCard, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14216d = homeViewModel;
        this.f14217e = stylePersonalizationCard;
        this.f14218i = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$18$1(this.f14216d, this.f14217e, this.f14218i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$18$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean HomeScreen$lambda$12;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        HomeViewModel homeViewModel = this.f14216d;
        PersonalizationCard.StylePersonalizationCard stylePersonalizationCard = this.f14217e;
        homeViewModel.removeActionCard(stylePersonalizationCard);
        HomeScreen$lambda$12 = HomeScreenKt.HomeScreen$lambda$12(this.f14218i);
        if (HomeScreen$lambda$12) {
            homeViewModel.addActionCard(stylePersonalizationCard);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$19$1.java =====
package com.wispr.p010ui.home;

import com.wispr.p010ui.view.WordLimitActionCard;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.f35;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$19$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$19$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ HomeViewModel f14219d;

    /* renamed from: e */
    public final /* synthetic */ WordLimitActionCard f14220e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$19$1(HomeViewModel homeViewModel, WordLimitActionCard wordLimitActionCard, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14219d = homeViewModel;
        this.f14220e = wordLimitActionCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$19$1(this.f14219d, this.f14220e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$19$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14219d.upsertActionCard(f35.f17688a.getOrCreateKotlinClass(WordLimitActionCard.class), this.f14220e);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$20$1.java =====
package com.wispr.p010ui.home;

import android.content.Context;
import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import com.wispr.data.flowbar.ServiceStateHolder;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import p000.C0622au;
import p000.ec3;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$20$1", m19201f = "HomeScreen.kt", m19202l = {582}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$20$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14221d;

    /* renamed from: e */
    public final /* synthetic */ ec3 f14222e;

    /* renamed from: i */
    public final /* synthetic */ Context f14223i;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$20$1$1", m19201f = "HomeScreen.kt", m19202l = {584}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeScreenKt$HomeScreen$20$1$1 */
    final class C20291 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14224d;

        /* renamed from: e */
        public final /* synthetic */ Context f14225e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20291(Context context, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14225e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20291(this.f14225e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C20291) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14224d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                ServiceStateHolder serviceStateHolder = ServiceStateHolder.INSTANCE;
                ref$BooleanRef.f27384d = ((Boolean) serviceStateHolder.isRunning().getValue()).booleanValue();
                StateFlow<Boolean> isRunning = serviceStateHolder.isRunning();
                C0622au c0622au = new C0622au(2);
                c0622au.f7167e = ref$BooleanRef;
                c0622au.f7168i = this.f14225e;
                VarHandle.storeStoreFence();
                this.f14224d = 1;
                if (isRunning.collect(c0622au, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$20$1(ec3 ec3Var, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14222e = ec3Var;
        this.f14223i = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$20$1(this.f14222e, this.f14223i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$20$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14221d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Lifecycle.State state = Lifecycle.State.f5618w;
            C20291 c20291 = new C20291(this.f14223i, null);
            this.f14221d = 1;
            if (AbstractC0517u.m1680a(this.f14222e, state, c20291, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$21$1.java =====
package com.wispr.p010ui.home;

import android.content.Context;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C0659bu;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$21$1", m19201f = "HomeScreen.kt", m19202l = {599}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$21$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14226d;

    /* renamed from: e */
    public final /* synthetic */ HomeViewModel f14227e;

    /* renamed from: i */
    public final /* synthetic */ Context f14228i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$21$1(HomeViewModel homeViewModel, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14227e = homeViewModel;
        this.f14228i = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$21$1(this.f14227e, this.f14228i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((HomeScreenKt$HomeScreen$21$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14226d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<String> userMessage = this.f14227e.getUserMessage();
            C0659bu c0659bu = new C0659bu(2);
            c0659bu.f8176e = this.f14228i;
            VarHandle.storeStoreFence();
            this.f14226d = 1;
            if (userMessage.collect(c0659bu, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$22$1$1$2$emit$1.java =====
package com.wispr.p010ui.home;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$22$1$1$2", m19201f = "HomeScreen.kt", m19202l = {619}, m19203m = "emit", m19204v = 2)
/* loaded from: classes3.dex */
final class HomeScreenKt$HomeScreen$22$1$1$2$emit$1 extends ContinuationImpl {

    /* renamed from: d */
    public int f14237d;

    /* renamed from: e */
    public /* synthetic */ Object f14238e;

    /* renamed from: i */
    public final /* synthetic */ C2062a f14239i;

    /* renamed from: v */
    public int f14240v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$22$1$1$2$emit$1(C2062a c2062a, nv0 nv0Var) {
        super(nv0Var);
        this.f14239i = c2062a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14238e = obj;
        this.f14240v |= Integer.MIN_VALUE;
        return this.f14239i.m7504a(0, this);
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$22$1.java =====
package com.wispr.p010ui.home;

import androidx.compose.foundation.lazy.C0125c;
import androidx.compose.runtime.AbstractC0302h;
import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.AbstractFlow;
import kotlinx.coroutines.flow.Flow;
import p000.ec3;
import p000.nv0;
import p000.ra0;
import p000.se2;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$22$1", m19201f = "HomeScreen.kt", m19202l = {614}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$22$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14229d;

    /* renamed from: e */
    public final /* synthetic */ ec3 f14230e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14231i;

    /* renamed from: v */
    public final /* synthetic */ C0125c f14232v;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$22$1$1", m19201f = "HomeScreen.kt", m19202l = {617}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeScreenKt$HomeScreen$22$1$1 */
    final class C20301 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14233d;

        /* renamed from: e */
        public final /* synthetic */ Ref$IntRef f14234e;

        /* renamed from: i */
        public final /* synthetic */ zt5 f14235i;

        /* renamed from: v */
        public final /* synthetic */ C0125c f14236v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20301(Ref$IntRef ref$IntRef, zt5 zt5Var, C0125c c0125c, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14234e = ref$IntRef;
            this.f14235i = zt5Var;
            this.f14236v = c0125c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20301(this.f14234e, this.f14235i, this.f14236v, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20301) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14233d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                Ref$IntRef ref$IntRef = this.f14234e;
                int i2 = ref$IntRef.f27386d;
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                se2 se2Var = new se2(0);
                se2Var.f37497e = this.f14235i;
                VarHandle.storeStoreFence();
                Flow m990l = AbstractC0302h.m990l(se2Var);
                C2062a c2062a = new C2062a();
                c2062a.f14321d = ref$BooleanRef;
                c2062a.f14322e = i2;
                c2062a.f14323i = this.f14236v;
                c2062a.f14324v = ref$IntRef;
                VarHandle.storeStoreFence();
                this.f14233d = 1;
                if (((AbstractFlow) m990l).collect(c2062a, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$22$1(ec3 ec3Var, zt5 zt5Var, C0125c c0125c, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14230e = ec3Var;
        this.f14231i = zt5Var;
        this.f14232v = c0125c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$22$1(this.f14230e, this.f14231i, this.f14232v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$22$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14229d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            Lifecycle.State state = Lifecycle.State.f5617v;
            C20301 c20301 = new C20301(ref$IntRef, this.f14231i, this.f14232v, null);
            this.f14229d = 1;
            if (AbstractC0517u.m1680a(this.f14230e, state, c20301, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$8$1.java =====
package com.wispr.p010ui.home;

import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te2;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$8$1", m19201f = "HomeScreen.kt", m19202l = {153}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$8$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14241d;

    /* renamed from: e */
    public final /* synthetic */ Flow f14242e;

    /* renamed from: i */
    public final /* synthetic */ HomeViewModel f14243i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$8$1(Flow flow, HomeViewModel homeViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14242e = flow;
        this.f14243i = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$8$1(this.f14242e, this.f14243i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$8$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14241d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            te2 te2Var = new te2(0);
            te2Var.f38516e = this.f14243i;
            VarHandle.storeStoreFence();
            this.f14241d = 1;
            if (this.f14242e.collect(te2Var, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1.java =====
package com.wispr.p010ui.home;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.en0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$9$1", m19201f = "HomeScreen.kt", m19202l = {219}, m19203m = "invokeSuspend$runPlayReviewFlow", m19204v = 2)
/* loaded from: classes3.dex */
final class HomeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1 extends ContinuationImpl {

    /* renamed from: d */
    public HomeViewModel f14247d;

    /* renamed from: e */
    public en0 f14248e;

    /* renamed from: i */
    public /* synthetic */ Object f14249i;

    /* renamed from: v */
    public int f14250v;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14249i = obj;
        this.f14250v |= Integer.MIN_VALUE;
        return HomeScreenKt$HomeScreen$9$1.m7497f(null, null, this);
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$9$1.java =====
package com.wispr.p010ui.home;

import android.app.Activity;
import android.content.Context;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.p010ui.extension.PlayStoreInAppReviewKt;
import com.wispr.p010ui.extension.ReviewSuppressionHint;
import com.wispr.util.FlowLoggerKt;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import p000.en0;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uc0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$HomeScreen$9$1", m19201f = "HomeScreen.kt", m19202l = {235, 237}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$HomeScreen$9$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14244d;

    /* renamed from: e */
    public final /* synthetic */ HomeViewModel f14245e;

    /* renamed from: i */
    public final /* synthetic */ Context f14246i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$9$1(HomeViewModel homeViewModel, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14245e = homeViewModel;
        this.f14246i = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m7497f(HomeViewModel homeViewModel, Context context, nv0 nv0Var) {
        HomeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1 homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1;
        int i;
        HomeViewModel homeViewModel2;
        en0 en0Var;
        if (nv0Var instanceof HomeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1) {
            homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1 = (HomeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1) nv0Var;
            int i2 = homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1.f14250v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1.f14250v = i2 - Integer.MIN_VALUE;
                HomeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1 homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$12 = homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1;
                Object obj = homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$12.f14249i;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$12.f14250v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    homeViewModel.markPlayReviewPending$ui();
                    Activity findActivity = ContextExtensionKt.findActivity(context);
                    en0 en0Var2 = findActivity instanceof en0 ? (en0) findActivity : null;
                    if (en0Var2 == null) {
                        FlowLoggerKt.loge$default("HomeScreen", "Play review flow requested but no ComponentActivity in context chain", (Throwable) null, 4, (Object) null);
                        homeViewModel.recordPlayReviewOutcome$ui(false, false, ReviewSuppressionHint.NO_ACTIVITY);
                        homeViewModel.clearPlayReviewPending$ui();
                        return Unit.f27308a;
                    }
                    homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$12.f14247d = homeViewModel;
                    homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$12.f14248e = en0Var2;
                    homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$12.f14250v = 1;
                    if (ContextExtensionKt.awaitWindowFocus$default(en0Var2, 0L, homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$12, 1, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    homeViewModel2 = homeViewModel;
                    en0Var = en0Var2;
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    en0Var = homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$12.f14248e;
                    homeViewModel2 = homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$12.f14247d;
                    AbstractC3244b.m14748b(obj);
                }
                uc0 uc0Var = new uc0(5);
                uc0Var.f39393e = homeViewModel2;
                VarHandle.storeStoreFence();
                PlayStoreInAppReviewKt.launchPlayStoreInAppReview(en0Var, uc0Var);
                return Unit.f27308a;
            }
        }
        homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1 = new HomeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1(nv0Var);
        HomeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1 homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$122 = homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$1;
        Object obj2 = homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$122.f14249i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = homeScreenKt$HomeScreen$9$1$runPlayReviewFlow$122.f14250v;
        if (i != 0) {
        }
        uc0 uc0Var2 = new uc0(5);
        uc0Var2.f39393e = homeViewModel2;
        VarHandle.storeStoreFence();
        PlayStoreInAppReviewKt.launchPlayStoreInAppReview(en0Var, uc0Var2);
        return Unit.f27308a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeScreenKt$HomeScreen$9$1(this.f14245e, this.f14246i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$HomeScreen$9$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
    
        if (r7.collect(r1, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        if (m7497f(r5, r2, r6) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14244d;
        Context context = this.f14246i;
        HomeViewModel homeViewModel = this.f14245e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (((Boolean) homeViewModel.getPendingPlayReview$ui().getValue()).booleanValue()) {
                this.f14244d = 1;
            }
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
        Flow<Unit> playReviewFlowRequests$ui = homeViewModel.getPlayReviewFlowRequests$ui();
        C2063b c2063b = new C2063b();
        c2063b.f14325d = homeViewModel;
        c2063b.f14326e = context;
        VarHandle.storeStoreFence();
        this.f14244d = 2;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$HomeScreen$stylePersonalizationCard$1$3.java =====
package com.wispr.p010ui.home;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class HomeScreenKt$HomeScreen$stylePersonalizationCard$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public HomeScreenKt$HomeScreen$stylePersonalizationCard$1$3(HomeViewModel homeViewModel) {
        super(0, homeViewModel, HomeViewModel.class, "dismissStylePersonalizationCard", "dismissStylePersonalizationCard()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((HomeViewModel) this.receiver).dismissStylePersonalizationCard();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$rememberAccessibilityHealth$1$1.java =====
package com.wispr.p010ui.home;

import android.content.Context;
import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import com.wispr.data.flowbar.AccessibilityHealth;
import com.wispr.data.flowbar.AccessibilityHealthState;
import com.wispr.p010ui.extension.ContextExtensionKt;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import p000.ec3;
import p000.l61;
import p000.nv0;
import p000.oy1;
import p000.ra0;
import p000.rt4;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Lrt4;", "Lcom/wispr/data/flowbar/AccessibilityHealth;", "", "<anonymous>", "(Lrt4;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$rememberAccessibilityHealth$1$1", m19201f = "HomeScreen.kt", m19202l = {889}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$rememberAccessibilityHealth$1$1 extends SuspendLambda implements Function2<rt4, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14251d;

    /* renamed from: e */
    public /* synthetic */ Object f14252e;

    /* renamed from: i */
    public final /* synthetic */ ec3 f14253i;

    /* renamed from: v */
    public final /* synthetic */ Context f14254v;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$rememberAccessibilityHealth$1$1$1", m19201f = "HomeScreen.kt", m19202l = {891}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeScreenKt$rememberAccessibilityHealth$1$1$1 */
    final class C20311 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14255d;

        /* renamed from: e */
        public final /* synthetic */ Context f14256e;

        /* renamed from: i */
        public final /* synthetic */ rt4 f14257i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20311(nv0 nv0Var, rt4 rt4Var, Context context) {
            super(2, nv0Var);
            this.f14256e = context;
            this.f14257i = rt4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20311(nv0Var, this.f14257i, this.f14256e);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C20311) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14255d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                AccessibilityHealthState accessibilityHealthState = AccessibilityHealthState.INSTANCE;
                accessibilityHealthState.updatePermission(ContextExtensionKt.isAccessibilityServiceEnabled(this.f14256e));
                StateFlow<AccessibilityHealth> health = accessibilityHealthState.getHealth();
                oy1 oy1Var = new oy1(2);
                oy1Var.f34088e = this.f14257i;
                VarHandle.storeStoreFence();
                this.f14255d = 1;
                if (health.collect(oy1Var, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$rememberAccessibilityHealth$1$1(ec3 ec3Var, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14253i = ec3Var;
        this.f14254v = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        HomeScreenKt$rememberAccessibilityHealth$1$1 homeScreenKt$rememberAccessibilityHealth$1$1 = new HomeScreenKt$rememberAccessibilityHealth$1$1(this.f14253i, this.f14254v, nv0Var);
        homeScreenKt$rememberAccessibilityHealth$1$1.f14252e = obj;
        return homeScreenKt$rememberAccessibilityHealth$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$rememberAccessibilityHealth$1$1) create((rt4) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        rt4 rt4Var = (rt4) this.f14252e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14251d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Lifecycle.State state = Lifecycle.State.f5618w;
            C20311 c20311 = new C20311(null, rt4Var, this.f14254v);
            this.f14252e = null;
            this.f14251d = 1;
            if (AbstractC0517u.m1680a(this.f14253i, state, c20311, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$rememberAccessibilityPermissionState$1$1.java =====
package com.wispr.p010ui.home;

import android.content.Context;
import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import com.wispr.p010ui.extension.ContextExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.ec3;
import p000.nv0;
import p000.ra0;
import p000.rt4;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Lrt4;", "", "", "<anonymous>", "(Lrt4;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$rememberAccessibilityPermissionState$1$1", m19201f = "HomeScreen.kt", m19202l = {868}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$rememberAccessibilityPermissionState$1$1 extends SuspendLambda implements Function2<rt4, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14258d;

    /* renamed from: e */
    public /* synthetic */ Object f14259e;

    /* renamed from: i */
    public final /* synthetic */ ec3 f14260i;

    /* renamed from: v */
    public final /* synthetic */ Context f14261v;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$rememberAccessibilityPermissionState$1$1$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeScreenKt$rememberAccessibilityPermissionState$1$1$1 */
    final class C20321 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ rt4 f14262d;

        /* renamed from: e */
        public final /* synthetic */ Context f14263e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20321(nv0 nv0Var, rt4 rt4Var, Context context) {
            super(2, nv0Var);
            this.f14262d = rt4Var;
            this.f14263e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20321(nv0Var, this.f14262d, this.f14263e);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20321) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            this.f14262d.setValue(Boolean.valueOf(ContextExtensionKt.isAccessibilityServiceEnabled(this.f14263e)));
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$rememberAccessibilityPermissionState$1$1(ec3 ec3Var, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14260i = ec3Var;
        this.f14261v = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        HomeScreenKt$rememberAccessibilityPermissionState$1$1 homeScreenKt$rememberAccessibilityPermissionState$1$1 = new HomeScreenKt$rememberAccessibilityPermissionState$1$1(this.f14260i, this.f14261v, nv0Var);
        homeScreenKt$rememberAccessibilityPermissionState$1$1.f14259e = obj;
        return homeScreenKt$rememberAccessibilityPermissionState$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$rememberAccessibilityPermissionState$1$1) create((rt4) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        rt4 rt4Var = (rt4) this.f14259e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14258d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Lifecycle.State state = Lifecycle.State.f5618w;
            C20321 c20321 = new C20321(null, rt4Var, this.f14261v);
            this.f14259e = null;
            this.f14258d = 1;
            if (AbstractC0517u.m1680a(this.f14260i, state, c20321, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$rememberAudioPermissionState$2$1.java =====
package com.wispr.p010ui.home;

import android.content.Context;
import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import com.wispr.p010ui.extension.ContextExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.ec3;
import p000.nv0;
import p000.ra0;
import p000.rt4;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Lrt4;", "", "", "<anonymous>", "(Lrt4;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$rememberAudioPermissionState$2$1", m19201f = "HomeScreen.kt", m19202l = {909}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$rememberAudioPermissionState$2$1 extends SuspendLambda implements Function2<rt4, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14264d;

    /* renamed from: e */
    public /* synthetic */ Object f14265e;

    /* renamed from: i */
    public final /* synthetic */ ec3 f14266i;

    /* renamed from: v */
    public final /* synthetic */ Context f14267v;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$rememberAudioPermissionState$2$1$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeScreenKt$rememberAudioPermissionState$2$1$1 */
    final class C20331 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ rt4 f14268d;

        /* renamed from: e */
        public final /* synthetic */ Context f14269e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20331(nv0 nv0Var, rt4 rt4Var, Context context) {
            super(2, nv0Var);
            this.f14268d = rt4Var;
            this.f14269e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20331(nv0Var, this.f14268d, this.f14269e);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20331) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            this.f14268d.setValue(Boolean.valueOf(ContextExtensionKt.hasMicPermission(this.f14269e)));
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$rememberAudioPermissionState$2$1(ec3 ec3Var, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14266i = ec3Var;
        this.f14267v = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        HomeScreenKt$rememberAudioPermissionState$2$1 homeScreenKt$rememberAudioPermissionState$2$1 = new HomeScreenKt$rememberAudioPermissionState$2$1(this.f14266i, this.f14267v, nv0Var);
        homeScreenKt$rememberAudioPermissionState$2$1.f14265e = obj;
        return homeScreenKt$rememberAudioPermissionState$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$rememberAudioPermissionState$2$1) create((rt4) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        rt4 rt4Var = (rt4) this.f14265e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14264d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Lifecycle.State state = Lifecycle.State.f5618w;
            C20331 c20331 = new C20331(null, rt4Var, this.f14267v);
            this.f14265e = null;
            this.f14264d = 1;
            if (AbstractC0517u.m1680a(this.f14266i, state, c20331, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$rememberOverlayPermissionState$1$1.java =====
package com.wispr.p010ui.home;

import android.content.Context;
import android.provider.Settings;
import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.ec3;
import p000.nv0;
import p000.ra0;
import p000.rt4;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Lrt4;", "", "", "<anonymous>", "(Lrt4;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$rememberOverlayPermissionState$1$1", m19201f = "HomeScreen.kt", m19202l = {854}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$rememberOverlayPermissionState$1$1 extends SuspendLambda implements Function2<rt4, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14270d;

    /* renamed from: e */
    public /* synthetic */ Object f14271e;

    /* renamed from: i */
    public final /* synthetic */ ec3 f14272i;

    /* renamed from: v */
    public final /* synthetic */ Context f14273v;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$rememberOverlayPermissionState$1$1$1", m19201f = "HomeScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeScreenKt$rememberOverlayPermissionState$1$1$1 */
    final class C20341 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ rt4 f14274d;

        /* renamed from: e */
        public final /* synthetic */ Context f14275e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20341(nv0 nv0Var, rt4 rt4Var, Context context) {
            super(2, nv0Var);
            this.f14274d = rt4Var;
            this.f14275e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20341(nv0Var, this.f14274d, this.f14275e);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20341) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            this.f14274d.setValue(Boolean.valueOf(Settings.canDrawOverlays(this.f14275e)));
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$rememberOverlayPermissionState$1$1(ec3 ec3Var, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14272i = ec3Var;
        this.f14273v = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        HomeScreenKt$rememberOverlayPermissionState$1$1 homeScreenKt$rememberOverlayPermissionState$1$1 = new HomeScreenKt$rememberOverlayPermissionState$1$1(this.f14272i, this.f14273v, nv0Var);
        homeScreenKt$rememberOverlayPermissionState$1$1.f14271e = obj;
        return homeScreenKt$rememberOverlayPermissionState$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$rememberOverlayPermissionState$1$1) create((rt4) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        rt4 rt4Var = (rt4) this.f14271e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14270d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Lifecycle.State state = Lifecycle.State.f5618w;
            C20341 c20341 = new C20341(null, rt4Var, this.f14273v);
            this.f14271e = null;
            this.f14270d = 1;
            if (AbstractC0517u.m1680a(this.f14272i, state, c20341, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$rememberServiceRunningState$1$1.java =====
package com.wispr.p010ui.home;

import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import com.wispr.data.flowbar.ServiceStateHolder;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import p000.ec3;
import p000.l61;
import p000.nv0;
import p000.oy1;
import p000.ra0;
import p000.rt4;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Lrt4;", "", "", "<anonymous>", "(Lrt4;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$rememberServiceRunningState$1$1", m19201f = "HomeScreen.kt", m19202l = {956}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$rememberServiceRunningState$1$1 extends SuspendLambda implements Function2<rt4, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14276d;

    /* renamed from: e */
    public /* synthetic */ Object f14277e;

    /* renamed from: i */
    public final /* synthetic */ ec3 f14278i;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$rememberServiceRunningState$1$1$1", m19201f = "HomeScreen.kt", m19202l = {957}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeScreenKt$rememberServiceRunningState$1$1$1 */
    final class C20351 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14279d;

        /* renamed from: e */
        public final /* synthetic */ rt4 f14280e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20351(rt4 rt4Var, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14280e = rt4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20351(this.f14280e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C20351) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14279d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<Boolean> isRunning = ServiceStateHolder.INSTANCE.isRunning();
                oy1 oy1Var = new oy1(3);
                oy1Var.f34088e = this.f14280e;
                VarHandle.storeStoreFence();
                this.f14279d = 1;
                if (isRunning.collect(oy1Var, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$rememberServiceRunningState$1$1(ec3 ec3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14278i = ec3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        HomeScreenKt$rememberServiceRunningState$1$1 homeScreenKt$rememberServiceRunningState$1$1 = new HomeScreenKt$rememberServiceRunningState$1$1(this.f14278i, nv0Var);
        homeScreenKt$rememberServiceRunningState$1$1.f14277e = obj;
        return homeScreenKt$rememberServiceRunningState$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$rememberServiceRunningState$1$1) create((rt4) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        rt4 rt4Var = (rt4) this.f14277e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14276d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Lifecycle.State state = Lifecycle.State.f5618w;
            C20351 c20351 = new C20351(rt4Var, null);
            this.f14277e = null;
            this.f14276d = 1;
            if (AbstractC0517u.m1680a(this.f14278i, state, c20351, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt$rememberSnoozeState$1$1.java =====
package com.wispr.p010ui.home;

import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import com.wispr.p010ui.bubble.SnoozeStateHolder;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import p000.ec3;
import p000.l61;
import p000.nv0;
import p000.oy1;
import p000.ra0;
import p000.rt4;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Lrt4;", "", "", "<anonymous>", "(Lrt4;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$rememberSnoozeState$1$1", m19201f = "HomeScreen.kt", m19202l = {971}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeScreenKt$rememberSnoozeState$1$1 extends SuspendLambda implements Function2<rt4, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14281d;

    /* renamed from: e */
    public /* synthetic */ Object f14282e;

    /* renamed from: i */
    public final /* synthetic */ ec3 f14283i;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeScreenKt$rememberSnoozeState$1$1$1", m19201f = "HomeScreen.kt", m19202l = {972}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeScreenKt$rememberSnoozeState$1$1$1 */
    final class C20361 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14284d;

        /* renamed from: e */
        public final /* synthetic */ rt4 f14285e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20361(rt4 rt4Var, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14285e = rt4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20361(this.f14285e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C20361) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14284d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<Boolean> isSnoozed = SnoozeStateHolder.INSTANCE.isSnoozed();
                oy1 oy1Var = new oy1(4);
                oy1Var.f34088e = this.f14285e;
                VarHandle.storeStoreFence();
                this.f14284d = 1;
                if (isSnoozed.collect(oy1Var, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$rememberSnoozeState$1$1(ec3 ec3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14283i = ec3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        HomeScreenKt$rememberSnoozeState$1$1 homeScreenKt$rememberSnoozeState$1$1 = new HomeScreenKt$rememberSnoozeState$1$1(this.f14283i, nv0Var);
        homeScreenKt$rememberSnoozeState$1$1.f14282e = obj;
        return homeScreenKt$rememberSnoozeState$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeScreenKt$rememberSnoozeState$1$1) create((rt4) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        rt4 rt4Var = (rt4) this.f14282e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14281d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Lifecycle.State state = Lifecycle.State.f5618w;
            C20361 c20361 = new C20361(rt4Var, null);
            this.f14282e = null;
            this.f14281d = 1;
            if (AbstractC0517u.m1680a(this.f14283i, state, c20361, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/home/HomeScreenKt.java =====
package com.wispr.p010ui.home;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import android.widget.Toast;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.lazy.C0125c;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import androidx.paging.C0551h;
import androidx.paging.compose.AbstractC0545a;
import androidx.paging.compose.AbstractC0546b;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.data.flowbar.AccessibilityHealthState;
import com.wispr.data.flowbar.GhostKind;
import com.wispr.data.flowbar.ServiceStateHolder;
import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.LoaderComponentsKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.bubble.SnoozeStateHolder;
import com.wispr.p010ui.extension.BatteryOptimizationStateKt;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.p010ui.extension.PermissionPollingKt;
import com.wispr.p010ui.extension.WindowGuardsKt;
import com.wispr.p010ui.home.HomeListItem;
import com.wispr.p010ui.home.HomeScreenKt;
import com.wispr.p010ui.home.HomeViewModel;
import com.wispr.p010ui.home.InsightPagerItem;
import com.wispr.p010ui.home.composable.EducationCardPagerKt;
import com.wispr.p010ui.home.composable.InsightsCardPagerKt;
import com.wispr.p010ui.home.composable.LeaveFeedbackDialogKt;
import com.wispr.p010ui.home.composable.PlayStoreReviewNudgeKt;
import com.wispr.p010ui.home.composable.TranscriptLogCardKt;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.p010ui.payment.wordlimit.WordLimitActionCardSpec;
import com.wispr.p010ui.payment.wordlimit.WordLimitActionCardSpecKt;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.p010ui.protection.DeviceProtectionManager;
import com.wispr.p010ui.view.ActionCard;
import com.wispr.p010ui.view.ActionCardsPagerComposableKt;
import com.wispr.p010ui.view.ErrorCard;
import com.wispr.p010ui.view.PersonalizationCard;
import com.wispr.p010ui.view.WarningCard;
import com.wispr.p010ui.view.WordLimitActionCard;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.payment.wordlimit.WordLimitState;
import com.wispr.shared.permission.MicPermissionGate;
import com.wispr.util.FlowLoggerKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.AbstractC2387g;
import p000.AbstractC3388l8;
import p000.AbstractC3839wo;
import p000.C2280ei;
import p000.C2303f4;
import p000.C2443hi;
import p000.C3186j6;
import p000.C3204jo;
import p000.C3226k8;
import p000.C3665s4;
import p000.C3724tn;
import p000.a36;
import p000.av3;
import p000.db0;
import p000.dp6;
import p000.ec3;
import p000.ec4;
import p000.ek5;
import p000.f20;
import p000.f35;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.hn1;
import p000.i13;
import p000.ib2;
import p000.in1;
import p000.ja3;
import p000.je2;
import p000.le2;
import p000.ls2;
import p000.mp6;
import p000.ne2;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.oe2;
import p000.oh3;
import p000.ol0;
import p000.p02;
import p000.qa3;
import p000.qa7;
import p000.qc4;
import p000.qe2;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.re2;
import p000.rg3;
import p000.ry0;
import p000.sa3;
import p000.sg3;
import p000.sx2;
import p000.t05;
import p000.t81;
import p000.tf6;
import p000.tg3;
import p000.tj1;
import p000.ts3;
import p000.uc0;
import p000.ud4;
import p000.uh3;
import p000.uy3;
import p000.vl0;
import p000.vo0;
import p000.vw0;
import p000.vy0;
import p000.vy4;
import p000.wa3;
import p000.wg4;
import p000.wk0;
import p000.x40;
import p000.xa3;
import p000.xe4;
import p000.xk3;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.xz5;
import p000.y13;
import p000.y73;
import p000.yo0;
import p000.ys2;
import p000.zt5;
import p000.zx1;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\u001aÁ\u0001\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0016H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0016H\u0003¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016H\u0003¢\u0006\u0004\b\u001b\u0010\u0018\u001a\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u0016H\u0003¢\u0006\u0004\b\u001c\u0010\u0018\u001a\u000f\u0010\u001d\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u0016H\u0003¢\u0006\u0004\b\u001f\u0010\u0018\u001a\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u0016H\u0003¢\u0006\u0004\b \u0010\u0018\u001a'\u0010$\u001a\u00020\u0005\"\u0004\b\u0000\u0010!*\b\u0012\u0004\u0012\u00028\u00000\"2\u0006\u0010#\u001a\u00028\u0000H\u0002¢\u0006\u0004\b$\u0010%¨\u0006E²\u0006\f\u0010'\u001a\u00020&8\nX\u008a\u0084\u0002²\u0006\u0012\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\nX\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\f\u0010,\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u0012\u0010.\u001a\b\u0012\u0004\u0012\u00020-0(8\nX\u008a\u0084\u0002²\u0006\f\u0010/\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u0018\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f008\nX\u008a\u0084\u0002²\u0006\u0012\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\nX\u008a\u0084\u0002²\u0006\u0012\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\nX\u008a\u0084\u0002²\u0006\u0012\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\nX\u008a\u0084\u0002²\u0006\u0012\u00105\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\nX\u008a\u0084\u0002²\u0006\u0012\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\nX\u008a\u0084\u0002²\u0006\u0018\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000f8\nX\u008a\u0084\u0002²\u0006\f\u00109\u001a\u0002088\nX\u008a\u0084\u0002²\u0006\f\u0010:\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\f\u0010<\u001a\u00020;8\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020=8\nX\u008a\u0084\u0002²\u0006\u0012\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010@\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u0012\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00100B8\nX\u008a\u0084\u0002²\u0006\f\u0010D\u001a\u00020\f8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/ui/home/HomeViewModel;", "homeViewModel", "Lkotlinx/coroutines/flow/Flow;", "", "reviewNotificationEvent", "Lkotlin/Function0;", "onGoToAccessibilitySettingsClick", "onRestartAccessibilityClick", "onFixAccessibilityInSettingsClick", "onOpenAutostartSettingsClick", "", "ghostUpdateAvailable", "onUpdateAppClick", "Lkotlin/Function1;", "", "onReportTranscriptionClicked", "onStylePersonalizationClicked", "onUpgradeClicked", "HomeScreen", "(Lav3;Lcom/wispr/ui/home/HomeViewModel;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;III)V", "Lzt5;", "rememberOverlayPermissionState", "(Lyo0;I)Lzt5;", "rememberAccessibilityPermissionState", "Lcom/wispr/data/flowbar/AccessibilityHealth;", "rememberAccessibilityHealth", "rememberAudioPermissionState", "HomeScreenEmptyStatePreview", "(Lyo0;I)V", "rememberServiceRunningState", "rememberSnoozeState", "I", "Ll8;", "input", "safeLaunch", "(Ll8;Ljava/lang/Object;)V", "Lcom/wispr/ui/home/HomeSummaryState;", "summaryState", "", "Lcom/wispr/ui/view/ActionCard;", "errorCards", "showReviewNudge", "showEducationCards", "Lcom/wispr/ui/home/EducationCardContent;", "visibleEducationCards", "showStylePersonalizationCard", "Lxk3;", "currentAudioLauncher", "currentOnGoToAccessibilitySettingsClick", "currentOnRestartAccessibilityClick", "currentOnFixAccessibilityInSettingsClick", "currentOnOpenAutostartSettingsClick", "currentOnUpdateAppClick", "currentOnReportTranscriptionClicked", "Lcom/wispr/data/flowbar/GhostKind;", "ghostKind", "allPermissionsGranted", "Lcom/wispr/payment/wordlimit/WordLimitState;", "wordLimitCardState", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "weeklyWordLimits", "currentOnUpgradeClicked", "showFeedbackDialog", "isSendingFeedback", "", "retryingTranscriptionIds", "isRetrying", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class HomeScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:104:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x07f0  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x09ec  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0aa4  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0abe  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0b8c  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0ca1  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0e7c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0e90  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0ea9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0eba  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0ed6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0ee6  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0eff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0f12  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0f2f  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0f5d  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x1070  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x1098 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x1105  */
    /* JADX WARN: Removed duplicated region for block: B:406:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0f43  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0f20  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0ef8  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0ecc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0ea2  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0e75  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x10e5  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0be4 A[LOOP:14: B:455:0x0be2->B:456:0x0be4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0c25 A[LOOP:15: B:459:0x0c23->B:460:0x0c25, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0b90  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0842 A[LOOP:16: B:492:0x0840->B:493:0x0842, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:497:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0892 A[LOOP:17: B:499:0x0890->B:500:0x0892, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:504:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x10e9  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HomeScreen(av3 av3Var, HomeViewModel homeViewModel, Flow<Unit> flow, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, boolean z, Function0<Unit> function05, Function1<? super String, Unit> function1, Function0<Unit> function06, Function0<Unit> function07, yo0 yo0Var, int i, int i2, int i3) {
        av3 av3Var2;
        int i4;
        int i5;
        Function0<Unit> function08;
        int i6;
        Function0<Unit> function09;
        int i7;
        boolean z2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        char c;
        boolean z3;
        HomeViewModel homeViewModel2;
        Function0<Unit> function010;
        Function1<? super String, Unit> function12;
        Function0<Unit> function011;
        Flow<Unit> flow2;
        av3 av3Var3;
        gp0 gp0Var;
        Function0<Unit> function012;
        boolean z4;
        Function0<Unit> function013;
        Function0<Unit> function014;
        Function0<Unit> function015;
        t05 m11860u;
        av3 av3Var4;
        Object obj;
        int i16;
        int i17;
        final HomeViewModel homeViewModel3;
        Function0<Unit> function016;
        Function0<Unit> function017;
        Function0<Unit> function018;
        Function0<Unit> function019;
        Function1<? super String, Unit> function13;
        Function0<Unit> function020;
        Function0<Unit> function021;
        Function0<Unit> function022;
        Flow<Unit> flow3;
        int i18;
        Function0<Unit> function023;
        boolean z5;
        Function0<Unit> function024;
        Function0<Unit> function025;
        boolean z6;
        boolean z7;
        boolean z8;
        Object m11815Q;
        boolean m11836h;
        Object m11815Q2;
        zt5 rememberOverlayPermissionState;
        zt5 rememberAudioPermissionState;
        Object m11815Q3;
        Object m11815Q4;
        zt5 zt5Var;
        boolean m11836h2;
        Object m11815Q5;
        Object m11815Q6;
        uy3 uy3Var;
        Function0<Unit> function026;
        Function0<Unit> function027;
        uy3 uy3Var2;
        Function0<Unit> function028;
        Function1<? super String, Unit> function14;
        boolean m11836h3;
        Object m11815Q7;
        Object m11815Q8;
        boolean m11836h4;
        Object m11815Q9;
        Object m11815Q10;
        zt5 zt5Var2;
        boolean m11836h5;
        Object m11815Q11;
        Object m11815Q12;
        boolean m11836h6;
        Object m11815Q13;
        DeviceProtectionManager.Manufacturer manufacturer;
        uy3 m1665b;
        Object m11815Q14;
        boolean booleanValue;
        boolean m11828d;
        Object m11815Q15;
        int size;
        zt5 zt5Var3;
        int i19;
        int size2;
        zt5 zt5Var4;
        int i20;
        boolean m11832f;
        Object m11815Q16;
        zt5 rememberBatteryOptimizationExemptState;
        Object m11815Q17;
        boolean m11836h7;
        Object m11815Q18;
        Object m11815Q19;
        boolean m11836h8;
        Object m11815Q20;
        Object m11815Q21;
        Object m11815Q22;
        boolean m11836h9;
        Object m11815Q23;
        boolean m11832f2;
        Object m11815Q24;
        int size3;
        int i21;
        int size4;
        int i22;
        Function0<Unit> function029;
        boolean m11836h10;
        Object m11815Q25;
        mp6 m19815a;
        WordLimitActionCard wordLimitActionCard;
        Function1 function15;
        boolean z9;
        Object m11815Q26;
        C0125c c0125c;
        boolean z10;
        Object m11815Q27;
        uy3 uy3Var3;
        boolean z11;
        Object m11815Q28;
        Function0<Unit> function030;
        boolean z12;
        Object m11815Q29;
        boolean z13;
        uy3 uy3Var4;
        boolean z14;
        Object m11815Q30;
        av3 m17272q;
        boolean m11832f3;
        Object m11815Q31;
        final HomeViewModel homeViewModel4;
        av3 m17272q2;
        int i23;
        int i24;
        Flow<Unit> flow4 = flow;
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(675326244);
        int i25 = i3 & 1;
        if (i25 != 0) {
            i4 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i4 = (gp0Var2.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i4 = i;
        }
        if ((i & 48) == 0) {
            if ((i3 & 2) == 0) {
                if ((i & 64) == 0 ? gp0Var2.m11832f(homeViewModel) : gp0Var2.m11836h(homeViewModel)) {
                    i24 = 32;
                    i4 |= i24;
                }
            }
            i24 = 16;
            i4 |= i24;
        }
        if ((i & 384) == 0) {
            if ((i3 & 4) == 0) {
                if ((i & 512) == 0 ? gp0Var2.m11832f(flow4) : gp0Var2.m11836h(flow4)) {
                    i23 = y13.f42929j;
                    i4 |= i23;
                }
            }
            i23 = 128;
            i4 |= i23;
        }
        if ((i & 3072) == 0) {
            i4 |= gp0Var2.m11836h(function0) ? 2048 : 1024;
        }
        int i26 = i3 & 16;
        if (i26 != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            i4 |= gp0Var2.m11836h(function02) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            i5 = i3 & 32;
            if (i5 == 0) {
                i4 |= 196608;
            } else if ((196608 & i) == 0) {
                function08 = function03;
                i4 |= gp0Var2.m11836h(function08) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                i6 = i3 & 64;
                if (i6 != 0) {
                    i4 |= 1572864;
                    function09 = function04;
                } else {
                    function09 = function04;
                    if ((i & 1572864) == 0) {
                        i4 |= gp0Var2.m11836h(function09) ? 1048576 : 524288;
                    }
                }
                i7 = i3 & 128;
                if (i7 != 0) {
                    i4 |= 12582912;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i & 12582912) == 0) {
                        i4 |= gp0Var2.m11834g(z2) ? 8388608 : 4194304;
                    }
                }
                i8 = i3 & y13.f42929j;
                if (i8 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    i4 |= gp0Var2.m11836h(function05) ? 67108864 : 33554432;
                }
                i9 = i3 & 512;
                if (i9 != 0) {
                    i11 = i4 | WordLimitSheetLaunch.FLAGS;
                    i10 = i9;
                } else {
                    if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
                        i10 = i9;
                        i4 |= gp0Var2.m11836h(function1) ? 536870912 : BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
                    } else {
                        i10 = i9;
                    }
                    i11 = i4;
                }
                i12 = i3 & 1024;
                if (i12 != 0) {
                    i13 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    i13 = i2 | (gp0Var2.m11836h(function06) ? 4 : 2);
                } else {
                    i13 = i2;
                }
                i14 = i3 & 2048;
                if (i14 != 0) {
                    i13 |= 48;
                } else if ((i2 & 48) == 0) {
                    i15 = i14;
                    i13 |= gp0Var2.m11836h(function07) ? 32 : 16;
                    if ((i11 & 306783379) != 306783378) {
                        c = 18;
                        if ((i13 & 19) == 18) {
                            z3 = false;
                            if (gp0Var2.m11817V(i11 & 1, z3)) {
                                gp0Var2.m11823a0();
                                int i27 = i & 1;
                                Object obj2 = xo0.f42596a;
                                if (i27 == 0 || gp0Var2.m11801C()) {
                                    av3 av3Var5 = i25 != 0 ? xu3.f42743d : av3Var2;
                                    if ((i3 & 2) != 0) {
                                        mp6 m19815a2 = uh3.m19815a(gp0Var2);
                                        if (m19815a2 == null) {
                                            ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                            return;
                                        }
                                        av3Var4 = av3Var5;
                                        i16 = i15;
                                        i17 = i12;
                                        obj = obj2;
                                        dp6 m18243A = qc4.m18243A(f35.m10384a(HomeViewModel.class), m19815a2, null, ls2.m16230n(m19815a2, gp0Var2), m19815a2 instanceof ib2 ? ((ib2) m19815a2).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var2);
                                        gp0Var2 = gp0Var2;
                                        homeViewModel3 = (HomeViewModel) m18243A;
                                        i11 &= -113;
                                    } else {
                                        av3Var4 = av3Var5;
                                        obj = obj2;
                                        i16 = i15;
                                        i17 = i12;
                                        homeViewModel3 = homeViewModel;
                                    }
                                    int i28 = i11;
                                    if ((i3 & 4) != 0) {
                                        flow4 = FlowKt.m15474q();
                                        i28 &= -897;
                                    }
                                    if (i26 != 0) {
                                        Object m11815Q32 = gp0Var2.m11815Q();
                                        if (m11815Q32 == obj) {
                                            m11815Q32 = new zx1(21);
                                            gp0Var2.m11851o0(m11815Q32);
                                        }
                                        function016 = (Function0) m11815Q32;
                                    } else {
                                        function016 = function02;
                                    }
                                    if (i5 != 0) {
                                        Object m11815Q33 = gp0Var2.m11815Q();
                                        if (m11815Q33 == obj) {
                                            m11815Q33 = new zx1(16);
                                            gp0Var2.m11851o0(m11815Q33);
                                        }
                                        function017 = (Function0) m11815Q33;
                                    } else {
                                        function017 = function03;
                                    }
                                    if (i6 != 0) {
                                        Object m11815Q34 = gp0Var2.m11815Q();
                                        if (m11815Q34 == obj) {
                                            m11815Q34 = new zx1(17);
                                            gp0Var2.m11851o0(m11815Q34);
                                        }
                                        function018 = (Function0) m11815Q34;
                                    } else {
                                        function018 = function09;
                                    }
                                    if (i7 != 0) {
                                        z2 = false;
                                    }
                                    if (i8 != 0) {
                                        Object m11815Q35 = gp0Var2.m11815Q();
                                        if (m11815Q35 == obj) {
                                            m11815Q35 = new zx1(18);
                                            gp0Var2.m11851o0(m11815Q35);
                                        }
                                        function019 = (Function0) m11815Q35;
                                    } else {
                                        function019 = function05;
                                    }
                                    if (i10 != 0) {
                                        Object m11815Q36 = gp0Var2.m11815Q();
                                        if (m11815Q36 == obj) {
                                            m11815Q36 = new in1(26);
                                            gp0Var2.m11851o0(m11815Q36);
                                        }
                                        function13 = (Function1) m11815Q36;
                                    } else {
                                        function13 = function1;
                                    }
                                    if (i17 != 0) {
                                        Object m11815Q37 = gp0Var2.m11815Q();
                                        if (m11815Q37 == obj) {
                                            m11815Q37 = new zx1(19);
                                            gp0Var2.m11851o0(m11815Q37);
                                        }
                                        function020 = (Function0) m11815Q37;
                                    } else {
                                        function020 = function06;
                                    }
                                    if (i16 != 0) {
                                        Object m11815Q38 = gp0Var2.m11815Q();
                                        if (m11815Q38 == obj) {
                                            function025 = function020;
                                            m11815Q38 = new zx1(20);
                                            gp0Var2.m11851o0(m11815Q38);
                                        } else {
                                            function025 = function020;
                                        }
                                        Function0<Unit> function031 = (Function0) m11815Q38;
                                        boolean z15 = z2;
                                        function024 = function031;
                                        function022 = function019;
                                        flow3 = flow4;
                                        i18 = i28;
                                        function023 = function017;
                                        z5 = z15;
                                        function021 = function025;
                                    } else {
                                        function021 = function020;
                                        function022 = function019;
                                        flow3 = flow4;
                                        i18 = i28;
                                        function023 = function017;
                                        z5 = z2;
                                        function024 = function07;
                                    }
                                } else {
                                    gp0Var2.m11820Y();
                                    if ((i3 & 2) != 0) {
                                        i11 &= -113;
                                    }
                                    int i29 = i11;
                                    if ((i3 & 4) != 0) {
                                        i29 &= -897;
                                    }
                                    function021 = function06;
                                    flow3 = flow4;
                                    av3Var4 = av3Var2;
                                    obj = obj2;
                                    function023 = function08;
                                    function018 = function09;
                                    z5 = z2;
                                    homeViewModel3 = homeViewModel;
                                    function016 = function02;
                                    function13 = function1;
                                    function024 = function07;
                                    i18 = i29;
                                    function022 = function05;
                                }
                                gp0Var2.m11856r();
                                boolean z16 = z5;
                                WindowGuardsKt.SecureWindow(gp0Var2, 0);
                                final xa3 m1734a = AbstractC0546b.m1734a(homeViewModel3.getPagedTranscripts(), gp0Var2);
                                Function0<Unit> function032 = function021;
                                final uy3 m1665b2 = AbstractC0498a.m1665b(homeViewModel3.getSummaryState(), gp0Var2, 0);
                                final uy3 m1665b3 = AbstractC0498a.m1665b(homeViewModel3.getActionCards(), gp0Var2, 0);
                                uy3 m1665b4 = AbstractC0498a.m1665b(homeViewModel3.getShowReviewNudge(), gp0Var2, 0);
                                final uy3 m1665b5 = AbstractC0498a.m1665b(homeViewModel3.getShowEducationCards(), gp0Var2, 0);
                                final uy3 m1665b6 = AbstractC0498a.m1665b(homeViewModel3.getVisibleEducationCards(), gp0Var2, 0);
                                uy3 m1665b7 = AbstractC0498a.m1665b(homeViewModel3.getShowStylePersonalizationCard(), gp0Var2, 0);
                                final Context context = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
                                ec3 ec3Var = (ec3) gp0Var2.m11840j(oh3.f33445a);
                                boolean z17 = (((i18 & 896) ^ 384) > 256 && gp0Var2.m11836h(flow3)) || (i18 & 384) == 256;
                                int i30 = (i18 & 112) ^ 48;
                                int i31 = i18;
                                if (i30 <= 32 || !gp0Var2.m11836h(homeViewModel3)) {
                                    z6 = z17;
                                    if ((i31 & 48) != 32) {
                                        z7 = false;
                                        z8 = z6 | z7;
                                        m11815Q = gp0Var2.m11815Q();
                                        if (!z8 || m11815Q == obj) {
                                            m11815Q = new HomeScreenKt$HomeScreen$8$1(flow3, homeViewModel3, null);
                                            gp0Var2.m11851o0(m11815Q);
                                        }
                                        tj1.m19490d(gp0Var2, flow3, (Function2) m11815Q);
                                        m11836h = ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(context);
                                        m11815Q2 = gp0Var2.m11815Q();
                                        if (!m11836h || m11815Q2 == obj) {
                                            m11815Q2 = new HomeScreenKt$HomeScreen$9$1(homeViewModel3, context, null);
                                            gp0Var2.m11851o0(m11815Q2);
                                        }
                                        tj1.m19490d(gp0Var2, context, (Function2) m11815Q2);
                                        rememberOverlayPermissionState = rememberOverlayPermissionState(gp0Var2, 0);
                                        Flow<Unit> flow5 = flow3;
                                        zt5 rememberAccessibilityPermissionState = rememberAccessibilityPermissionState(gp0Var2, 0);
                                        Function0<Unit> function033 = function024;
                                        rememberAudioPermissionState = rememberAudioPermissionState(gp0Var2, 0);
                                        m11815Q3 = gp0Var2.m11815Q();
                                        if (m11815Q3 == obj) {
                                            m11815Q3 = tj1.m19495i(EmptyCoroutineContext.f27357d, gp0Var2);
                                            gp0Var2.m11851o0(m11815Q3);
                                        }
                                        CoroutineScope coroutineScope = (CoroutineScope) m11815Q3;
                                        m11815Q4 = gp0Var2.m11815Q();
                                        if (m11815Q4 != obj) {
                                            zt5Var = rememberAccessibilityPermissionState;
                                            Job[] jobArr = {null};
                                            gp0Var2.m11851o0(jobArr);
                                            m11815Q4 = jobArr;
                                        } else {
                                            zt5Var = rememberAccessibilityPermissionState;
                                        }
                                        Job[] jobArr2 = (Job[]) m11815Q4;
                                        C3226k8 c3226k8 = new C3226k8(2);
                                        m11836h2 = gp0Var2.m11836h(context);
                                        m11815Q5 = gp0Var2.m11815Q();
                                        if (!m11836h2 || m11815Q5 == obj) {
                                            m11815Q5 = new C3204jo(context);
                                            gp0Var2.m11851o0(m11815Q5);
                                        }
                                        uy3 m989k = AbstractC0302h.m989k(vy4.m20327y(c3226k8, (Function1) m11815Q5, gp0Var2, 0), gp0Var2);
                                        uy3 m989k2 = AbstractC0302h.m989k(function0, gp0Var2);
                                        uy3 m989k3 = AbstractC0302h.m989k(function016, gp0Var2);
                                        uy3 m989k4 = AbstractC0302h.m989k(function023, gp0Var2);
                                        uy3 m989k5 = AbstractC0302h.m989k(function018, gp0Var2);
                                        uy3 m989k6 = AbstractC0302h.m989k(function022, gp0Var2);
                                        Function0<Unit> function034 = function022;
                                        uy3 m989k7 = AbstractC0302h.m989k(function13, gp0Var2);
                                        m11815Q6 = gp0Var2.m11815Q();
                                        if (m11815Q6 != obj) {
                                            function026 = function023;
                                            StringBuilder sb = new StringBuilder(16);
                                            ArrayList m11493o = AbstractC2387g.m11493o();
                                            function027 = function016;
                                            String m9164n = db0.m9164n(sb, "We can't hear you");
                                            function028 = function018;
                                            function14 = function13;
                                            ArrayList arrayList = new ArrayList(m11493o.size());
                                            uy3Var = m989k7;
                                            int i32 = 0;
                                            for (int size5 = m11493o.size(); i32 < size5; size5 = size5) {
                                                i32 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i32), arrayList, i32, 1);
                                                m11493o = m11493o;
                                            }
                                            C2443hi c2443hi = new C2443hi(m9164n, arrayList);
                                            StringBuilder sb2 = new StringBuilder(16);
                                            ArrayList m11493o2 = AbstractC2387g.m11493o();
                                            String m9164n2 = db0.m9164n(sb2, "To use Flow, allow the app to use Microphone");
                                            ArrayList arrayList2 = new ArrayList(m11493o2.size());
                                            uy3Var2 = m989k3;
                                            int i33 = 0;
                                            for (int size6 = m11493o2.size(); i33 < size6; size6 = size6) {
                                                i33 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i33), arrayList2, i33, 1);
                                                m11493o2 = m11493o2;
                                            }
                                            ErrorCard.MicPermissionErrorMissingCard micPermissionErrorMissingCard = new ErrorCard.MicPermissionErrorMissingCard(c2443hi, new C2443hi(m9164n2, arrayList2), "Allow Microphone", new C3186j6(m989k, 21));
                                            gp0Var2.m11851o0(micPermissionErrorMissingCard);
                                            m11815Q6 = micPermissionErrorMissingCard;
                                        } else {
                                            uy3Var = m989k7;
                                            function026 = function023;
                                            function027 = function016;
                                            uy3Var2 = m989k3;
                                            function028 = function018;
                                            function14 = function13;
                                        }
                                        ErrorCard.MicPermissionErrorMissingCard micPermissionErrorMissingCard2 = (ErrorCard.MicPermissionErrorMissingCard) m11815Q6;
                                        Object value = rememberAudioPermissionState.getValue();
                                        m11836h3 = gp0Var2.m11836h(micPermissionErrorMissingCard2) | ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11832f(rememberAudioPermissionState);
                                        m11815Q7 = gp0Var2.m11815Q();
                                        if (!m11836h3 || m11815Q7 == obj) {
                                            m11815Q7 = new HomeScreenKt$HomeScreen$10$1(homeViewModel3, micPermissionErrorMissingCard2, rememberAudioPermissionState, null);
                                            gp0Var2.m11851o0(m11815Q7);
                                        }
                                        tj1.m19490d(gp0Var2, value, (Function2) m11815Q7);
                                        m11815Q8 = gp0Var2.m11815Q();
                                        if (m11815Q8 == obj) {
                                            StringBuilder sb3 = new StringBuilder(16);
                                            ArrayList m11493o3 = AbstractC2387g.m11493o();
                                            String m9164n3 = db0.m9164n(sb3, "Enable Flow bubble on screen");
                                            ArrayList arrayList3 = new ArrayList(m11493o3.size());
                                            int size7 = m11493o3.size();
                                            int i34 = 0;
                                            while (i34 < size7) {
                                                i34 = AbstractC2387g.m11479a(sb3, (C2280ei) m11493o3.get(i34), arrayList3, i34, 1);
                                                m11493o3 = m11493o3;
                                            }
                                            C2443hi c2443hi2 = new C2443hi(m9164n3, arrayList3);
                                            StringBuilder sb4 = new StringBuilder(16);
                                            ArrayList m11493o4 = AbstractC2387g.m11493o();
                                            String m9164n4 = db0.m9164n(sb4, "To use Flow in any app, allow \"Display over other apps\" via Settings");
                                            ArrayList arrayList4 = new ArrayList(m11493o4.size());
                                            int i35 = 0;
                                            for (int size8 = m11493o4.size(); i35 < size8; size8 = size8) {
                                                i35 = AbstractC2387g.m11479a(sb4, (C2280ei) m11493o4.get(i35), arrayList4, i35, 1);
                                                m11493o4 = m11493o4;
                                            }
                                            ErrorCard.OnScreenPermissionMissingErrorCard onScreenPermissionMissingErrorCard = new ErrorCard.OnScreenPermissionMissingErrorCard(c2443hi2, new C2443hi(m9164n4, arrayList4), "Go to Settings", new C2303f4(context, jobArr2, coroutineScope));
                                            gp0Var2.m11851o0(onScreenPermissionMissingErrorCard);
                                            m11815Q8 = onScreenPermissionMissingErrorCard;
                                        }
                                        ErrorCard.OnScreenPermissionMissingErrorCard onScreenPermissionMissingErrorCard2 = (ErrorCard.OnScreenPermissionMissingErrorCard) m11815Q8;
                                        Object value2 = rememberOverlayPermissionState.getValue();
                                        m11836h4 = gp0Var2.m11836h(onScreenPermissionMissingErrorCard2) | ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11832f(rememberOverlayPermissionState);
                                        m11815Q9 = gp0Var2.m11815Q();
                                        if (!m11836h4 || m11815Q9 == obj) {
                                            m11815Q9 = new HomeScreenKt$HomeScreen$11$1(homeViewModel3, onScreenPermissionMissingErrorCard2, rememberOverlayPermissionState, null);
                                            gp0Var2.m11851o0(m11815Q9);
                                        }
                                        tj1.m19490d(gp0Var2, value2, (Function2) m11815Q9);
                                        m11815Q10 = gp0Var2.m11815Q();
                                        if (m11815Q10 == obj) {
                                            StringBuilder sb5 = new StringBuilder(16);
                                            ArrayList m11493o5 = AbstractC2387g.m11493o();
                                            String m9164n5 = db0.m9164n(sb5, "Flow can't insert text");
                                            ArrayList arrayList5 = new ArrayList(m11493o5.size());
                                            int size9 = m11493o5.size();
                                            int i36 = 0;
                                            while (i36 < size9) {
                                                i36 = AbstractC2387g.m11479a(sb5, (C2280ei) m11493o5.get(i36), arrayList5, i36, 1);
                                                m11493o5 = m11493o5;
                                            }
                                            C2443hi c2443hi3 = new C2443hi(m9164n5, arrayList5);
                                            StringBuilder sb6 = new StringBuilder(16);
                                            ArrayList m11493o6 = AbstractC2387g.m11493o();
                                            String m9164n6 = db0.m9164n(sb6, "Turn on accessibility for Flow in Settings so that Flow can insert the transcribed text");
                                            ArrayList arrayList6 = new ArrayList(m11493o6.size());
                                            int i37 = 0;
                                            for (int size10 = m11493o6.size(); i37 < size10; size10 = size10) {
                                                i37 = AbstractC2387g.m11479a(sb6, (C2280ei) m11493o6.get(i37), arrayList6, i37, 1);
                                                m11493o6 = m11493o6;
                                            }
                                            ErrorCard.AccessibilityPermissionMissingErrorCard accessibilityPermissionMissingErrorCard = new ErrorCard.AccessibilityPermissionMissingErrorCard(c2443hi3, new C2443hi(m9164n6, arrayList6), "Go to Settings", new C3186j6(m989k2, 22));
                                            gp0Var2.m11851o0(accessibilityPermissionMissingErrorCard);
                                            m11815Q10 = accessibilityPermissionMissingErrorCard;
                                        }
                                        ErrorCard.AccessibilityPermissionMissingErrorCard accessibilityPermissionMissingErrorCard2 = (ErrorCard.AccessibilityPermissionMissingErrorCard) m11815Q10;
                                        Object value3 = zt5Var.getValue();
                                        zt5Var2 = zt5Var;
                                        m11836h5 = ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(accessibilityPermissionMissingErrorCard2) | gp0Var2.m11832f(zt5Var2);
                                        m11815Q11 = gp0Var2.m11815Q();
                                        if (!m11836h5 || m11815Q11 == obj) {
                                            m11815Q11 = new HomeScreenKt$HomeScreen$12$1(homeViewModel3, accessibilityPermissionMissingErrorCard2, zt5Var2, null);
                                            gp0Var2.m11851o0(m11815Q11);
                                        }
                                        tj1.m19490d(gp0Var2, value3, (Function2) m11815Q11);
                                        zt5 rememberAccessibilityHealth = rememberAccessibilityHealth(gp0Var2, 0);
                                        m11815Q12 = gp0Var2.m11815Q();
                                        if (m11815Q12 == obj) {
                                            StringBuilder sb7 = new StringBuilder(16);
                                            ArrayList m11493o7 = AbstractC2387g.m11493o();
                                            String m9164n7 = db0.m9164n(sb7, "Flow isn't responding");
                                            ArrayList arrayList7 = new ArrayList(m11493o7.size());
                                            int size11 = m11493o7.size();
                                            int i38 = 0;
                                            while (i38 < size11) {
                                                i38 = AbstractC2387g.m11479a(sb7, (C2280ei) m11493o7.get(i38), arrayList7, i38, 1);
                                                m11493o7 = m11493o7;
                                            }
                                            C2443hi c2443hi4 = new C2443hi(m9164n7, arrayList7);
                                            StringBuilder sb8 = new StringBuilder(16);
                                            ArrayList m11493o8 = AbstractC2387g.m11493o();
                                            String m9164n8 = db0.m9164n(sb8, "Wispr Flow's accessibility service stopped. Restart it so Flow can keep inserting text.");
                                            ArrayList arrayList8 = new ArrayList(m11493o8.size());
                                            int i39 = 0;
                                            for (int size12 = m11493o8.size(); i39 < size12; size12 = size12) {
                                                i39 = AbstractC2387g.m11479a(sb8, (C2280ei) m11493o8.get(i39), arrayList8, i39, 1);
                                                m11493o8 = m11493o8;
                                            }
                                            WarningCard.AccessibilityServiceUnresponsiveWarningCard accessibilityServiceUnresponsiveWarningCard = new WarningCard.AccessibilityServiceUnresponsiveWarningCard(c2443hi4, new C2443hi(m9164n8, arrayList8), "Restart Flow", new C3186j6(uy3Var2, 20));
                                            gp0Var2.m11851o0(accessibilityServiceUnresponsiveWarningCard);
                                            m11815Q12 = accessibilityServiceUnresponsiveWarningCard;
                                        }
                                        WarningCard.AccessibilityServiceUnresponsiveWarningCard accessibilityServiceUnresponsiveWarningCard2 = (WarningCard.AccessibilityServiceUnresponsiveWarningCard) m11815Q12;
                                        Object value4 = rememberAccessibilityHealth.getValue();
                                        m11836h6 = ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(accessibilityServiceUnresponsiveWarningCard2) | gp0Var2.m11832f(rememberAccessibilityHealth);
                                        m11815Q13 = gp0Var2.m11815Q();
                                        if (!m11836h6 || m11815Q13 == obj) {
                                            manufacturer = null;
                                            m11815Q13 = new HomeScreenKt$HomeScreen$13$1(homeViewModel3, accessibilityServiceUnresponsiveWarningCard2, rememberAccessibilityHealth, null);
                                            gp0Var2.m11851o0(m11815Q13);
                                        } else {
                                            manufacturer = null;
                                        }
                                        tj1.m19490d(gp0Var2, value4, (Function2) m11815Q13);
                                        m1665b = AbstractC0498a.m1665b(AccessibilityHealthState.INSTANCE.getSurfacedGhostKind(), gp0Var2, 0);
                                        m11815Q14 = gp0Var2.m11815Q();
                                        if (m11815Q14 == obj) {
                                            m11815Q14 = Boolean.valueOf(DeviceProtectionManager.requiresAutostartForGhostRecovery$default(DeviceProtectionManager.INSTANCE, manufacturer, 1, manufacturer));
                                            gp0Var2.m11851o0(m11815Q14);
                                        }
                                        booleanValue = ((Boolean) m11815Q14).booleanValue();
                                        String m20884w = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_title);
                                        String m20884w2 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_body);
                                        String m20884w3 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_body_autostart);
                                        String m20884w4 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_action_fix);
                                        String m20884w5 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_action_autostart);
                                        String m20884w6 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_body_update);
                                        String m20884w7 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_action_update);
                                        m11828d = gp0Var2.m11828d(HomeScreen$lambda$32(m1665b).ordinal()) | ((i31 & 29360128) != 8388608);
                                        m11815Q15 = gp0Var2.m11815Q();
                                        if (!m11828d || m11815Q15 == obj) {
                                            boolean z18 = HomeScreen$lambda$32(m1665b) != GhostKind.UserLocked && booleanValue;
                                            boolean z19 = z18;
                                            boolean z20 = z18 && z16;
                                            StringBuilder sb9 = new StringBuilder(16);
                                            ArrayList m11493o9 = AbstractC2387g.m11493o();
                                            String m9164n9 = db0.m9164n(sb9, m20884w);
                                            ArrayList arrayList9 = new ArrayList(m11493o9.size());
                                            size = m11493o9.size();
                                            zt5Var3 = zt5Var2;
                                            i19 = 0;
                                            while (i19 < size) {
                                                i19 = AbstractC2387g.m11479a(sb9, (C2280ei) m11493o9.get(i19), arrayList9, i19, 1);
                                                size = size;
                                                m11493o9 = m11493o9;
                                            }
                                            C2443hi c2443hi5 = new C2443hi(m9164n9, arrayList9);
                                            StringBuilder sb10 = new StringBuilder(16);
                                            ArrayList m11493o10 = AbstractC2387g.m11493o();
                                            new ArrayList();
                                            sb10.append(!z19 ? m20884w3 : z20 ? m20884w6 : m20884w2);
                                            String sb11 = sb10.toString();
                                            ArrayList arrayList10 = new ArrayList(m11493o10.size());
                                            zt5Var4 = rememberOverlayPermissionState;
                                            i20 = 0;
                                            for (size2 = m11493o10.size(); i20 < size2; size2 = size2) {
                                                i20 = AbstractC2387g.m11479a(sb10, (C2280ei) m11493o10.get(i20), arrayList10, i20, 1);
                                                m11493o10 = m11493o10;
                                            }
                                            m11815Q15 = new WarningCard.AccessibilityGhostWarningCard(c2443hi5, new C2443hi(sb11, arrayList10), !z19 ? m20884w5 : z20 ? m20884w7 : m20884w4, new vy0(z19, z20, m989k5, m989k6, m989k4));
                                            gp0Var2.m11851o0(m11815Q15);
                                        } else {
                                            zt5Var3 = zt5Var2;
                                            zt5Var4 = rememberOverlayPermissionState;
                                        }
                                        WarningCard.AccessibilityGhostWarningCard accessibilityGhostWarningCard = (WarningCard.AccessibilityGhostWarningCard) m11815Q15;
                                        Object value5 = rememberAccessibilityHealth.getValue();
                                        GhostKind HomeScreen$lambda$32 = HomeScreen$lambda$32(m1665b);
                                        Boolean valueOf = Boolean.valueOf(z16);
                                        m11832f = ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11832f(m1665b) | gp0Var2.m11832f(rememberAccessibilityHealth) | gp0Var2.m11836h(accessibilityServiceUnresponsiveWarningCard2) | gp0Var2.m11836h(accessibilityGhostWarningCard);
                                        m11815Q16 = gp0Var2.m11815Q();
                                        if (!m11832f || m11815Q16 == obj) {
                                            m11815Q16 = new HomeScreenKt$HomeScreen$14$1(homeViewModel3, rememberAccessibilityHealth, accessibilityServiceUnresponsiveWarningCard2, accessibilityGhostWarningCard, m1665b, null);
                                            gp0Var2.m11851o0(m11815Q16);
                                        }
                                        tj1.m19491e(value5, HomeScreen$lambda$32, valueOf, (Function2) m11815Q16, gp0Var2);
                                        rememberBatteryOptimizationExemptState = BatteryOptimizationStateKt.rememberBatteryOptimizationExemptState(gp0Var2, 0);
                                        m11815Q17 = gp0Var2.m11815Q();
                                        if (m11815Q17 == obj) {
                                            StringBuilder sb12 = new StringBuilder(16);
                                            ArrayList m11493o11 = AbstractC2387g.m11493o();
                                            String m9164n10 = db0.m9164n(sb12, "Keep Wispr Flow running");
                                            ArrayList arrayList11 = new ArrayList(m11493o11.size());
                                            int size13 = m11493o11.size();
                                            for (int i40 = 0; i40 < size13; i40 = AbstractC2387g.m11479a(sb12, (C2280ei) m11493o11.get(i40), arrayList11, i40, 1)) {
                                            }
                                            C2443hi c2443hi6 = new C2443hi(m9164n10, arrayList11);
                                            StringBuilder sb13 = new StringBuilder(16);
                                            ArrayList m11493o12 = AbstractC2387g.m11493o();
                                            String m9164n11 = db0.m9164n(sb13, "This helps Wispr Flow stay ready when you need it. You can change this anytime.");
                                            ArrayList arrayList12 = new ArrayList(m11493o12.size());
                                            int size14 = m11493o12.size();
                                            for (int i41 = 0; i41 < size14; i41 = AbstractC2387g.m11479a(sb13, (C2280ei) m11493o12.get(i41), arrayList12, i41, 1)) {
                                            }
                                            WarningCard.BatteryOptimizationWarningCard batteryOptimizationWarningCard = new WarningCard.BatteryOptimizationWarningCard(c2443hi6, new C2443hi(m9164n11, arrayList12), "Allow", new je2(rememberBatteryOptimizationExemptState, context));
                                            gp0Var2.m11851o0(batteryOptimizationWarningCard);
                                            m11815Q17 = batteryOptimizationWarningCard;
                                        }
                                        WarningCard.BatteryOptimizationWarningCard batteryOptimizationWarningCard2 = (WarningCard.BatteryOptimizationWarningCard) m11815Q17;
                                        Object value6 = rememberBatteryOptimizationExemptState.getValue();
                                        m11836h7 = gp0Var2.m11836h(batteryOptimizationWarningCard2) | ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11832f(rememberBatteryOptimizationExemptState);
                                        m11815Q18 = gp0Var2.m11815Q();
                                        if (!m11836h7 || m11815Q18 == obj) {
                                            m11815Q18 = new HomeScreenKt$HomeScreen$15$1(homeViewModel3, batteryOptimizationWarningCard2, rememberBatteryOptimizationExemptState, null);
                                            gp0Var2.m11851o0(m11815Q18);
                                        }
                                        tj1.m19490d(gp0Var2, value6, (Function2) m11815Q18);
                                        zt5 rememberSnoozeState = rememberSnoozeState(gp0Var2, 0);
                                        m11815Q19 = gp0Var2.m11815Q();
                                        if (m11815Q19 == obj) {
                                            StringBuilder sb14 = new StringBuilder(16);
                                            ArrayList m11493o13 = AbstractC2387g.m11493o();
                                            String m9164n12 = db0.m9164n(sb14, "Bubble is snoozed");
                                            ArrayList arrayList13 = new ArrayList(m11493o13.size());
                                            int size15 = m11493o13.size();
                                            for (int i42 = 0; i42 < size15; i42 = AbstractC2387g.m11479a(sb14, (C2280ei) m11493o13.get(i42), arrayList13, i42, 1)) {
                                            }
                                            C2443hi c2443hi7 = new C2443hi(m9164n12, arrayList13);
                                            StringBuilder sb15 = new StringBuilder(16);
                                            ArrayList m11493o14 = AbstractC2387g.m11493o();
                                            String m9164n13 = db0.m9164n(sb15, "To bring it back shake your phone when you are inside a text box.");
                                            ArrayList arrayList14 = new ArrayList(m11493o14.size());
                                            int size16 = m11493o14.size();
                                            for (int i43 = 0; i43 < size16; i43 = AbstractC2387g.m11479a(sb15, (C2280ei) m11493o14.get(i43), arrayList14, i43, 1)) {
                                            }
                                            WarningCard.SnoozeActiveCard snoozeActiveCard = new WarningCard.SnoozeActiveCard(c2443hi7, new C2443hi(m9164n13, arrayList14), "End snooze now", new C3665s4(context, 8));
                                            gp0Var2.m11851o0(snoozeActiveCard);
                                            m11815Q19 = snoozeActiveCard;
                                        }
                                        WarningCard.SnoozeActiveCard snoozeActiveCard2 = (WarningCard.SnoozeActiveCard) m11815Q19;
                                        Object value7 = rememberSnoozeState.getValue();
                                        m11836h8 = gp0Var2.m11836h(snoozeActiveCard2) | ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11832f(rememberSnoozeState);
                                        m11815Q20 = gp0Var2.m11815Q();
                                        if (!m11836h8 || m11815Q20 == obj) {
                                            m11815Q20 = new HomeScreenKt$HomeScreen$16$1(homeViewModel3, snoozeActiveCard2, rememberSnoozeState, null);
                                            gp0Var2.m11851o0(m11815Q20);
                                        }
                                        tj1.m19490d(gp0Var2, value7, (Function2) m11815Q20);
                                        zt5 rememberServiceRunningState = rememberServiceRunningState(gp0Var2, 0);
                                        m11815Q21 = gp0Var2.m11815Q();
                                        if (m11815Q21 == obj) {
                                            m11815Q21 = AbstractC0302h.m983e(new C2303f4(zt5Var4, zt5Var3, rememberAudioPermissionState, 17));
                                            gp0Var2.m11851o0(m11815Q21);
                                        }
                                        zt5 zt5Var5 = (zt5) m11815Q21;
                                        m11815Q22 = gp0Var2.m11815Q();
                                        if (m11815Q22 == obj) {
                                            StringBuilder sb16 = new StringBuilder(16);
                                            ArrayList m11493o15 = AbstractC2387g.m11493o();
                                            String m9164n14 = db0.m9164n(sb16, "Flow Bubble Disabled");
                                            ArrayList arrayList15 = new ArrayList(m11493o15.size());
                                            int size17 = m11493o15.size();
                                            for (int i44 = 0; i44 < size17; i44 = AbstractC2387g.m11479a(sb16, (C2280ei) m11493o15.get(i44), arrayList15, i44, 1)) {
                                            }
                                            C2443hi c2443hi8 = new C2443hi(m9164n14, arrayList15);
                                            StringBuilder sb17 = new StringBuilder(16);
                                            ArrayList m11493o16 = AbstractC2387g.m11493o();
                                            String m9164n15 = db0.m9164n(sb17, "The Flow Bubble was turned off.");
                                            ArrayList arrayList16 = new ArrayList(m11493o16.size());
                                            int size18 = m11493o16.size();
                                            for (int i45 = 0; i45 < size18; i45 = AbstractC2387g.m11479a(sb17, (C2280ei) m11493o16.get(i45), arrayList16, i45, 1)) {
                                            }
                                            WarningCard.ServiceNotRunningWarningCard serviceNotRunningWarningCard = new WarningCard.ServiceNotRunningWarningCard(c2443hi8, new C2443hi(m9164n15, arrayList16), "Turn Back On", new C3665s4(context, 9));
                                            gp0Var2.m11851o0(serviceNotRunningWarningCard);
                                            m11815Q22 = serviceNotRunningWarningCard;
                                        }
                                        WarningCard.ServiceNotRunningWarningCard serviceNotRunningWarningCard2 = (WarningCard.ServiceNotRunningWarningCard) m11815Q22;
                                        Object value8 = rememberServiceRunningState.getValue();
                                        Boolean valueOf2 = Boolean.valueOf(HomeScreen$lambda$41(zt5Var5));
                                        m11836h9 = ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(serviceNotRunningWarningCard2) | gp0Var2.m11832f(rememberServiceRunningState);
                                        m11815Q23 = gp0Var2.m11815Q();
                                        if (!m11836h9 || m11815Q23 == obj) {
                                            m11815Q23 = new HomeScreenKt$HomeScreen$17$1(homeViewModel3, serviceNotRunningWarningCard2, rememberServiceRunningState, zt5Var5, null);
                                            gp0Var2.m11851o0(m11815Q23);
                                        }
                                        tj1.m19492f(value8, valueOf2, (Function2) m11815Q23, gp0Var2);
                                        String m20884w8 = xe4.m20884w(gp0Var2, C1966R.string.dismiss_content_description);
                                        m11832f2 = ((i30 <= 32 && gp0Var2.m11832f(homeViewModel3)) || (i31 & 48) == 32) | ((i13 & 14) != 4) | gp0Var2.m11832f(m20884w8);
                                        m11815Q24 = gp0Var2.m11815Q();
                                        if (!m11832f2 || m11815Q24 == obj) {
                                            StringBuilder sb18 = new StringBuilder(16);
                                            ArrayList m11493o17 = AbstractC2387g.m11493o();
                                            new ArrayList();
                                            String string = context.getString(C1966R.string.make_flow_sound_like_you_title);
                                            string.getClass();
                                            sb18.append(string);
                                            String sb19 = sb18.toString();
                                            ArrayList arrayList17 = new ArrayList(m11493o17.size());
                                            size3 = m11493o17.size();
                                            for (i21 = 0; i21 < size3; i21 = AbstractC2387g.m11479a(sb18, (C2280ei) m11493o17.get(i21), arrayList17, i21, 1)) {
                                            }
                                            C2443hi c2443hi9 = new C2443hi(sb19, arrayList17);
                                            StringBuilder sb20 = new StringBuilder(16);
                                            ArrayList m11493o18 = AbstractC2387g.m11493o();
                                            new ArrayList();
                                            String string2 = context.getString(C1966R.string.make_flow_sound_like_you_description);
                                            string2.getClass();
                                            sb20.append(string2);
                                            String sb21 = sb20.toString();
                                            ArrayList arrayList18 = new ArrayList(m11493o18.size());
                                            size4 = m11493o18.size();
                                            for (i22 = 0; i22 < size4; i22 = AbstractC2387g.m11479a(sb20, (C2280ei) m11493o18.get(i22), arrayList18, i22, 1)) {
                                            }
                                            C2443hi c2443hi10 = new C2443hi(sb21, arrayList18);
                                            String string3 = context.getString(C1966R.string.make_flow_sound_like_you_button);
                                            string3.getClass();
                                            m11815Q24 = new PersonalizationCard.StylePersonalizationCard(c2443hi9, c2443hi10, string3, function032, new HomeScreenKt$HomeScreen$stylePersonalizationCard$1$3(homeViewModel3), m20884w8);
                                            function029 = function032;
                                            gp0Var2.m11851o0(m11815Q24);
                                        } else {
                                            function029 = function032;
                                        }
                                        PersonalizationCard.StylePersonalizationCard stylePersonalizationCard = (PersonalizationCard.StylePersonalizationCard) m11815Q24;
                                        Boolean valueOf3 = Boolean.valueOf(HomeScreen$lambda$12(m1665b7));
                                        m11836h10 = gp0Var2.m11836h(stylePersonalizationCard) | ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11832f(m1665b7);
                                        m11815Q25 = gp0Var2.m11815Q();
                                        if (!m11836h10 || m11815Q25 == obj) {
                                            m11815Q25 = new HomeScreenKt$HomeScreen$18$1(homeViewModel3, stylePersonalizationCard, m1665b7, null);
                                            gp0Var2.m11851o0(m11815Q25);
                                        }
                                        tj1.m19490d(gp0Var2, valueOf3, (Function2) m11815Q25);
                                        m19815a = uh3.m19815a(gp0Var2);
                                        if (m19815a != null) {
                                            ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                            return;
                                        }
                                        final MonetizationViewModel monetizationViewModel = (MonetizationViewModel) qc4.m18243A(f35.m10384a(MonetizationViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var2), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var2);
                                        uy3 m1665b8 = AbstractC0498a.m1665b(monetizationViewModel.getVisibleWordLimitCard(), gp0Var2, 0);
                                        uy3 m1665b9 = AbstractC0498a.m1665b(monetizationViewModel.getWeeklyWordLimits(), gp0Var2, 0);
                                        boolean m11832f4 = gp0Var2.m11832f(HomeScreen$lambda$46(m1665b8)) | gp0Var2.m11832f(HomeScreen$lambda$47(m1665b9).getLimits());
                                        Object m11815Q39 = gp0Var2.m11815Q();
                                        if (m11832f4 || m11815Q39 == obj) {
                                            m11815Q39 = WordLimitActionCardSpec.INSTANCE.from(HomeScreen$lambda$46(m1665b8), HomeScreen$lambda$47(m1665b9).getLimits());
                                            gp0Var2.m11851o0(m11815Q39);
                                        }
                                        final WordLimitActionCardSpec wordLimitActionCardSpec = (WordLimitActionCardSpec) m11815Q39;
                                        uy3 m989k8 = AbstractC0302h.m989k(function033, gp0Var2);
                                        boolean m11832f5 = gp0Var2.m11832f(wordLimitActionCardSpec);
                                        Object m11815Q40 = gp0Var2.m11815Q();
                                        if (m11832f5 || m11815Q40 == obj) {
                                            if (wordLimitActionCardSpec != null) {
                                                Resources resources = context.getResources();
                                                resources.getClass();
                                                final int i46 = 0;
                                                final int i47 = 1;
                                                wordLimitActionCard = WordLimitActionCardSpecKt.toActionCard(wordLimitActionCardSpec, resources, new C2303f4(monetizationViewModel, wordLimitActionCardSpec, m989k8, 18), new Function0() { // from class: ke2
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        Unit HomeScreen$lambda$50$1;
                                                        Unit HomeScreen$lambda$50$2;
                                                        int i48 = i46;
                                                        WordLimitActionCardSpec wordLimitActionCardSpec2 = wordLimitActionCardSpec;
                                                        MonetizationViewModel monetizationViewModel2 = monetizationViewModel;
                                                        switch (i48) {
                                                            case 0:
                                                                HomeScreen$lambda$50$1 = HomeScreenKt.HomeScreen$lambda$50$1(monetizationViewModel2, wordLimitActionCardSpec2);
                                                                return HomeScreen$lambda$50$1;
                                                            default:
                                                                HomeScreen$lambda$50$2 = HomeScreenKt.HomeScreen$lambda$50$2(monetizationViewModel2, wordLimitActionCardSpec2);
                                                                return HomeScreen$lambda$50$2;
                                                        }
                                                    }
                                                }, new Function0() { // from class: ke2
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        Unit HomeScreen$lambda$50$1;
                                                        Unit HomeScreen$lambda$50$2;
                                                        int i48 = i47;
                                                        WordLimitActionCardSpec wordLimitActionCardSpec2 = wordLimitActionCardSpec;
                                                        MonetizationViewModel monetizationViewModel2 = monetizationViewModel;
                                                        switch (i48) {
                                                            case 0:
                                                                HomeScreen$lambda$50$1 = HomeScreenKt.HomeScreen$lambda$50$1(monetizationViewModel2, wordLimitActionCardSpec2);
                                                                return HomeScreen$lambda$50$1;
                                                            default:
                                                                HomeScreen$lambda$50$2 = HomeScreenKt.HomeScreen$lambda$50$2(monetizationViewModel2, wordLimitActionCardSpec2);
                                                                return HomeScreen$lambda$50$2;
                                                        }
                                                    }
                                                });
                                            } else {
                                                wordLimitActionCard = null;
                                            }
                                            gp0Var2.m11851o0(wordLimitActionCard);
                                            m11815Q40 = wordLimitActionCard;
                                        }
                                        WordLimitActionCard wordLimitActionCard2 = (WordLimitActionCard) m11815Q40;
                                        boolean m11836h11 = gp0Var2.m11836h(wordLimitActionCard2) | ((i30 > 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32);
                                        Object m11815Q41 = gp0Var2.m11815Q();
                                        if (m11836h11 || m11815Q41 == obj) {
                                            m11815Q41 = new HomeScreenKt$HomeScreen$19$1(homeViewModel3, wordLimitActionCard2, null);
                                            gp0Var2.m11851o0(m11815Q41);
                                        }
                                        tj1.m19490d(gp0Var2, wordLimitActionCard2, (Function2) m11815Q41);
                                        boolean m11836h12 = gp0Var2.m11836h(ec3Var) | gp0Var2.m11836h(context);
                                        Object m11815Q42 = gp0Var2.m11815Q();
                                        if (m11836h12 || m11815Q42 == obj) {
                                            m11815Q42 = new HomeScreenKt$HomeScreen$20$1(ec3Var, context, null);
                                            gp0Var2.m11851o0(m11815Q42);
                                        }
                                        tj1.m19490d(gp0Var2, ec3Var, (Function2) m11815Q42);
                                        Unit unit = Unit.f27308a;
                                        boolean m11836h13 = gp0Var2.m11836h(context) | ((i30 > 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32);
                                        Object m11815Q43 = gp0Var2.m11815Q();
                                        if (m11836h13 || m11815Q43 == obj) {
                                            m11815Q43 = new HomeScreenKt$HomeScreen$21$1(homeViewModel3, context, null);
                                            gp0Var2.m11851o0(m11815Q43);
                                        }
                                        tj1.m19490d(gp0Var2, unit, (Function2) m11815Q43);
                                        Object m11815Q44 = gp0Var2.m11815Q();
                                        if (m11815Q44 == obj) {
                                            final int i48 = 0;
                                            m11815Q44 = new Function1() { // from class: me2
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj3) {
                                                    Unit HomeScreen$lambda$54$0;
                                                    Unit HomeScreen$lambda$55$0;
                                                    Unit HomeScreen$lambda$64$0;
                                                    int i49 = i48;
                                                    HomeViewModel homeViewModel5 = homeViewModel3;
                                                    String str = (String) obj3;
                                                    switch (i49) {
                                                        case 0:
                                                            HomeScreen$lambda$54$0 = HomeScreenKt.HomeScreen$lambda$54$0(homeViewModel5, str);
                                                            return HomeScreen$lambda$54$0;
                                                        case 1:
                                                            HomeScreen$lambda$55$0 = HomeScreenKt.HomeScreen$lambda$55$0(homeViewModel5, str);
                                                            return HomeScreen$lambda$55$0;
                                                        default:
                                                            HomeScreen$lambda$64$0 = HomeScreenKt.HomeScreen$lambda$64$0(homeViewModel5, str);
                                                            return HomeScreen$lambda$64$0;
                                                    }
                                                }
                                            };
                                            gp0Var2.m11851o0(m11815Q44);
                                        }
                                        Function1 function16 = (Function1) m11815Q44;
                                        Object m11815Q45 = gp0Var2.m11815Q();
                                        if (m11815Q45 == obj) {
                                            final int i49 = 1;
                                            m11815Q45 = new Function1() { // from class: me2
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj3) {
                                                    Unit HomeScreen$lambda$54$0;
                                                    Unit HomeScreen$lambda$55$0;
                                                    Unit HomeScreen$lambda$64$0;
                                                    int i492 = i49;
                                                    HomeViewModel homeViewModel5 = homeViewModel3;
                                                    String str = (String) obj3;
                                                    switch (i492) {
                                                        case 0:
                                                            HomeScreen$lambda$54$0 = HomeScreenKt.HomeScreen$lambda$54$0(homeViewModel5, str);
                                                            return HomeScreen$lambda$54$0;
                                                        case 1:
                                                            HomeScreen$lambda$55$0 = HomeScreenKt.HomeScreen$lambda$55$0(homeViewModel5, str);
                                                            return HomeScreen$lambda$55$0;
                                                        default:
                                                            HomeScreen$lambda$64$0 = HomeScreenKt.HomeScreen$lambda$64$0(homeViewModel5, str);
                                                            return HomeScreen$lambda$64$0;
                                                    }
                                                }
                                            };
                                            gp0Var2.m11851o0(m11815Q45);
                                        }
                                        final Function1 function17 = (Function1) m11815Q45;
                                        float m22712getMediumD9Ej5fM = DpSize.INSTANCE.m22712getMediumD9Ej5fM();
                                        Function0<Unit> function035 = function026;
                                        C0125c m18994a = sa3.m18994a(gp0Var2);
                                        boolean m11836h14 = gp0Var2.m11836h(ec3Var) | gp0Var2.m11832f(m1665b3) | gp0Var2.m11832f(m18994a);
                                        Object m11815Q46 = gp0Var2.m11815Q();
                                        if (m11836h14 || m11815Q46 == obj) {
                                            m11815Q46 = new HomeScreenKt$HomeScreen$22$1(ec3Var, m1665b3, m18994a, null);
                                            gp0Var2.m11851o0(m11815Q46);
                                        }
                                        tj1.m19490d(gp0Var2, ec3Var, (Function2) m11815Q46);
                                        uy3 m1665b10 = AbstractC0498a.m1665b(homeViewModel3.getShowFeedbackDialog(), gp0Var2, 0);
                                        uy3 m1665b11 = AbstractC0498a.m1665b(homeViewModel3.isSendingFeedback(), gp0Var2, 0);
                                        final uy3 m1665b12 = AbstractC0498a.m1665b(homeViewModel3.getRetryingTranscriptionIds(), gp0Var2, 0);
                                        if (i30 <= 32 || !gp0Var2.m11832f(homeViewModel3)) {
                                            function15 = function16;
                                            if ((i31 & 48) != 32) {
                                                z9 = false;
                                                m11815Q26 = gp0Var2.m11815Q();
                                                if (!z9 || m11815Q26 == obj) {
                                                    m11815Q26 = new ne2(homeViewModel3, 0);
                                                    gp0Var2.m11851o0(m11815Q26);
                                                }
                                                Function0 function036 = (Function0) m11815Q26;
                                                if (i30 > 32 || !gp0Var2.m11832f(homeViewModel3)) {
                                                    c0125c = m18994a;
                                                    if ((i31 & 48) != 32) {
                                                        z10 = false;
                                                        m11815Q27 = gp0Var2.m11815Q();
                                                        if (!z10 || m11815Q27 == obj) {
                                                            m11815Q27 = new ne2(homeViewModel3, 1);
                                                            gp0Var2.m11851o0(m11815Q27);
                                                        }
                                                        Function0 function037 = (Function0) m11815Q27;
                                                        if (i30 > 32 || !gp0Var2.m11832f(homeViewModel3)) {
                                                            uy3Var3 = m1665b10;
                                                            if ((i31 & 48) != 32) {
                                                                z11 = false;
                                                                m11815Q28 = gp0Var2.m11815Q();
                                                                if (!z11 || m11815Q28 == obj) {
                                                                    m11815Q28 = new ne2(homeViewModel3, 2);
                                                                    gp0Var2.m11851o0(m11815Q28);
                                                                }
                                                                Function0 function038 = (Function0) m11815Q28;
                                                                if (i30 > 32 || !gp0Var2.m11832f(homeViewModel3)) {
                                                                    function030 = function035;
                                                                    if ((i31 & 48) != 32) {
                                                                        z12 = false;
                                                                        m11815Q29 = gp0Var2.m11815Q();
                                                                        z13 = z12;
                                                                        int i50 = 3;
                                                                        if (!z13 || m11815Q29 == obj) {
                                                                            m11815Q29 = new ne2(homeViewModel3, i50);
                                                                            gp0Var2.m11851o0(m11815Q29);
                                                                        }
                                                                        Function0 function039 = (Function0) m11815Q29;
                                                                        if (i30 > 32 || !gp0Var2.m11832f(homeViewModel3)) {
                                                                            uy3Var4 = m1665b11;
                                                                            if ((i31 & 48) != 32) {
                                                                                z14 = false;
                                                                                m11815Q30 = gp0Var2.m11815Q();
                                                                                if (!z14 || m11815Q30 == obj) {
                                                                                    final int i51 = 2;
                                                                                    m11815Q30 = new Function1() { // from class: me2
                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                        public final Object invoke(Object obj3) {
                                                                                            Unit HomeScreen$lambda$54$0;
                                                                                            Unit HomeScreen$lambda$55$0;
                                                                                            Unit HomeScreen$lambda$64$0;
                                                                                            int i492 = i51;
                                                                                            HomeViewModel homeViewModel5 = homeViewModel3;
                                                                                            String str = (String) obj3;
                                                                                            switch (i492) {
                                                                                                case 0:
                                                                                                    HomeScreen$lambda$54$0 = HomeScreenKt.HomeScreen$lambda$54$0(homeViewModel5, str);
                                                                                                    return HomeScreen$lambda$54$0;
                                                                                                case 1:
                                                                                                    HomeScreen$lambda$55$0 = HomeScreenKt.HomeScreen$lambda$55$0(homeViewModel5, str);
                                                                                                    return HomeScreen$lambda$55$0;
                                                                                                default:
                                                                                                    HomeScreen$lambda$64$0 = HomeScreenKt.HomeScreen$lambda$64$0(homeViewModel5, str);
                                                                                                    return HomeScreen$lambda$64$0;
                                                                                            }
                                                                                        }
                                                                                    };
                                                                                    gp0Var2.m11851o0(m11815Q30);
                                                                                }
                                                                                Function1 function18 = (Function1) m11815Q30;
                                                                                if (HomeScreen$lambda$9(m1665b4)) {
                                                                                    gp0Var2.m11831e0(1047154942);
                                                                                    gp0Var2.m11859t();
                                                                                } else {
                                                                                    gp0Var2.m11831e0(1046981962);
                                                                                    PlayStoreReviewNudgeKt.PlayStoreReviewNudge(function036, function037, function038, gp0Var2, 0);
                                                                                    gp0Var2.m11859t();
                                                                                }
                                                                                if (HomeScreen$lambda$57(uy3Var3)) {
                                                                                    gp0Var2.m11831e0(1047357310);
                                                                                    gp0Var2.m11859t();
                                                                                } else {
                                                                                    gp0Var2.m11831e0(1047190096);
                                                                                    LeaveFeedbackDialogKt.LeaveFeedbackDialog(HomeScreen$lambda$58(uy3Var4), function039, function18, gp0Var2, 0);
                                                                                    gp0Var2.m11859t();
                                                                                }
                                                                                if (!(((vl0) m1734a.f42203e.getValue()).m20083a() instanceof sg3) && ((ys2) m1734a.f42202d.getValue()).mo2251a() == 0) {
                                                                                    gp0Var2.m11831e0(1047463919);
                                                                                    m17272q2 = nx3.m17272q(AbstractC0119b.m625d(av3Var4), ColorKt.getNeutral100(), np3.f32564O);
                                                                                    av3 m644w = AbstractC0119b.m644w(m17272q2, null, 3);
                                                                                    qn3 m20769d = x40.m20769d(g26.f18716v, false);
                                                                                    int hashCode = Long.hashCode(np3.m17093G(gp0Var2));
                                                                                    gj4 m11799A = gp0Var2.m11799A();
                                                                                    av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m644w);
                                                                                    vo0.f40536a.getClass();
                                                                                    Function0 m1269b = C0370d.m1269b();
                                                                                    gp0Var2.m11839i0();
                                                                                    if (gp0Var2.m11803E()) {
                                                                                        gp0Var2.m11842k(m1269b);
                                                                                    } else {
                                                                                        gp0Var2.m11857r0();
                                                                                    }
                                                                                    ha4.m12129z(gp0Var2, m20769d, C0370d.m1271d());
                                                                                    ha4.m12129z(gp0Var2, m11799A, C0370d.m1273f());
                                                                                    ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.m1270c());
                                                                                    ha4.m12126w(gp0Var2, C0370d.m1268a());
                                                                                    ha4.m12129z(gp0Var2, m1010d, C0370d.m1272e());
                                                                                    LoaderComponentsKt.m22746DefaultCircularLoaderd_3_b6Q(0L, 0L, 0.0f, gp0Var2, 0, 7);
                                                                                    gp0Var2.m11858s();
                                                                                    gp0Var2.m11859t();
                                                                                    t05 m11860u2 = gp0Var2.m11860u();
                                                                                    if (m11860u2 != null) {
                                                                                        m11860u2.m19243e(new oe2(av3Var4, homeViewModel3, flow5, function0, function027, function030, function028, z16, function034, function14, function029, function033, i, i2, i3, 0));
                                                                                        return;
                                                                                    }
                                                                                    return;
                                                                                }
                                                                                av3 av3Var6 = av3Var4;
                                                                                Function0<Unit> function040 = function030;
                                                                                Function0<Unit> function041 = function029;
                                                                                Function0<Unit> function042 = function027;
                                                                                Function0<Unit> function043 = function028;
                                                                                Function1<? super String, Unit> function19 = function14;
                                                                                gp0Var2.m11831e0(1047693598);
                                                                                gp0Var2.m11859t();
                                                                                m17272q = nx3.m17272q(AbstractC0119b.m625d(av3Var6), ColorKt.getNeutral100(), np3.f32564O);
                                                                                av3 m18209S = qa7.m18209S(m17272q, m22712getMediumD9Ej5fM, 0.0f, 2);
                                                                                boolean m11832f6 = gp0Var2.m11832f(m1665b3) | gp0Var2.m11832f(m1665b5) | gp0Var2.m11832f(m1665b6) | gp0Var2.m11832f(m1665b2) | ((i30 > 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(m1734a) | gp0Var2.m11836h(context);
                                                                                final uy3 uy3Var5 = uy3Var;
                                                                                m11832f3 = m11832f6 | gp0Var2.m11832f(uy3Var5) | gp0Var2.m11832f(m1665b12);
                                                                                m11815Q31 = gp0Var2.m11815Q();
                                                                                if (!m11832f3 || m11815Q31 == obj) {
                                                                                    final Function1 function110 = function15;
                                                                                    homeViewModel4 = homeViewModel3;
                                                                                    m11815Q31 = new Function1() { // from class: pe2
                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                        public final Object invoke(Object obj3) {
                                                                                            Unit HomeScreen$lambda$67$0;
                                                                                            HomeScreen$lambda$67$0 = HomeScreenKt.HomeScreen$lambda$67$0(xa3.this, m1665b3, m1665b5, function110, function17, m1665b6, homeViewModel4, m1665b2, context, uy3Var5, m1665b12, (qa3) obj3);
                                                                                            return HomeScreen$lambda$67$0;
                                                                                        }
                                                                                    };
                                                                                    gp0Var2.m11851o0(m11815Q31);
                                                                                } else {
                                                                                    homeViewModel4 = homeViewModel3;
                                                                                }
                                                                                zx6.m21722b(m18209S, c0125c, null, null, null, null, false, null, (Function1) m11815Q31, gp0Var2, 0, 508);
                                                                                gp0Var = gp0Var2;
                                                                                function013 = function042;
                                                                                function010 = function040;
                                                                                function012 = function043;
                                                                                function014 = function034;
                                                                                function12 = function19;
                                                                                z4 = z16;
                                                                                flow2 = flow5;
                                                                                function015 = function041;
                                                                                function011 = function033;
                                                                                av3Var3 = av3Var6;
                                                                                homeViewModel2 = homeViewModel4;
                                                                            }
                                                                        } else {
                                                                            uy3Var4 = m1665b11;
                                                                        }
                                                                        z14 = true;
                                                                        m11815Q30 = gp0Var2.m11815Q();
                                                                        if (!z14) {
                                                                        }
                                                                        final int i512 = 2;
                                                                        m11815Q30 = new Function1() { // from class: me2
                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj3) {
                                                                                Unit HomeScreen$lambda$54$0;
                                                                                Unit HomeScreen$lambda$55$0;
                                                                                Unit HomeScreen$lambda$64$0;
                                                                                int i492 = i512;
                                                                                HomeViewModel homeViewModel5 = homeViewModel3;
                                                                                String str = (String) obj3;
                                                                                switch (i492) {
                                                                                    case 0:
                                                                                        HomeScreen$lambda$54$0 = HomeScreenKt.HomeScreen$lambda$54$0(homeViewModel5, str);
                                                                                        return HomeScreen$lambda$54$0;
                                                                                    case 1:
                                                                                        HomeScreen$lambda$55$0 = HomeScreenKt.HomeScreen$lambda$55$0(homeViewModel5, str);
                                                                                        return HomeScreen$lambda$55$0;
                                                                                    default:
                                                                                        HomeScreen$lambda$64$0 = HomeScreenKt.HomeScreen$lambda$64$0(homeViewModel5, str);
                                                                                        return HomeScreen$lambda$64$0;
                                                                                }
                                                                            }
                                                                        };
                                                                        gp0Var2.m11851o0(m11815Q30);
                                                                        Function1 function182 = (Function1) m11815Q30;
                                                                        if (HomeScreen$lambda$9(m1665b4)) {
                                                                        }
                                                                        if (HomeScreen$lambda$57(uy3Var3)) {
                                                                        }
                                                                        if (!(((vl0) m1734a.f42203e.getValue()).m20083a() instanceof sg3)) {
                                                                        }
                                                                        av3 av3Var62 = av3Var4;
                                                                        Function0<Unit> function0402 = function030;
                                                                        Function0<Unit> function0412 = function029;
                                                                        Function0<Unit> function0422 = function027;
                                                                        Function0<Unit> function0432 = function028;
                                                                        Function1<? super String, Unit> function192 = function14;
                                                                        gp0Var2.m11831e0(1047693598);
                                                                        gp0Var2.m11859t();
                                                                        m17272q = nx3.m17272q(AbstractC0119b.m625d(av3Var62), ColorKt.getNeutral100(), np3.f32564O);
                                                                        av3 m18209S2 = qa7.m18209S(m17272q, m22712getMediumD9Ej5fM, 0.0f, 2);
                                                                        if (i30 > 32) {
                                                                            boolean m11832f62 = gp0Var2.m11832f(m1665b3) | gp0Var2.m11832f(m1665b5) | gp0Var2.m11832f(m1665b6) | gp0Var2.m11832f(m1665b2) | ((i30 > 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(m1734a) | gp0Var2.m11836h(context);
                                                                            final uy3 uy3Var52 = uy3Var;
                                                                            m11832f3 = m11832f62 | gp0Var2.m11832f(uy3Var52) | gp0Var2.m11832f(m1665b12);
                                                                            m11815Q31 = gp0Var2.m11815Q();
                                                                            if (m11832f3) {
                                                                            }
                                                                            final Function1 function1102 = function15;
                                                                            homeViewModel4 = homeViewModel3;
                                                                            m11815Q31 = new Function1() { // from class: pe2
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj3) {
                                                                                    Unit HomeScreen$lambda$67$0;
                                                                                    HomeScreen$lambda$67$0 = HomeScreenKt.HomeScreen$lambda$67$0(xa3.this, m1665b3, m1665b5, function1102, function17, m1665b6, homeViewModel4, m1665b2, context, uy3Var52, m1665b12, (qa3) obj3);
                                                                                    return HomeScreen$lambda$67$0;
                                                                                }
                                                                            };
                                                                            gp0Var2.m11851o0(m11815Q31);
                                                                            zx6.m21722b(m18209S2, c0125c, null, null, null, null, false, null, (Function1) m11815Q31, gp0Var2, 0, 508);
                                                                            gp0Var = gp0Var2;
                                                                            function013 = function0422;
                                                                            function010 = function0402;
                                                                            function012 = function0432;
                                                                            function014 = function034;
                                                                            function12 = function192;
                                                                            z4 = z16;
                                                                            flow2 = flow5;
                                                                            function015 = function0412;
                                                                            function011 = function033;
                                                                            av3Var3 = av3Var62;
                                                                            homeViewModel2 = homeViewModel4;
                                                                        }
                                                                        boolean m11832f622 = gp0Var2.m11832f(m1665b3) | gp0Var2.m11832f(m1665b5) | gp0Var2.m11832f(m1665b6) | gp0Var2.m11832f(m1665b2) | ((i30 > 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(m1734a) | gp0Var2.m11836h(context);
                                                                        final uy3 uy3Var522 = uy3Var;
                                                                        m11832f3 = m11832f622 | gp0Var2.m11832f(uy3Var522) | gp0Var2.m11832f(m1665b12);
                                                                        m11815Q31 = gp0Var2.m11815Q();
                                                                        if (m11832f3) {
                                                                        }
                                                                        final Function1 function11022 = function15;
                                                                        homeViewModel4 = homeViewModel3;
                                                                        m11815Q31 = new Function1() { // from class: pe2
                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj3) {
                                                                                Unit HomeScreen$lambda$67$0;
                                                                                HomeScreen$lambda$67$0 = HomeScreenKt.HomeScreen$lambda$67$0(xa3.this, m1665b3, m1665b5, function11022, function17, m1665b6, homeViewModel4, m1665b2, context, uy3Var522, m1665b12, (qa3) obj3);
                                                                                return HomeScreen$lambda$67$0;
                                                                            }
                                                                        };
                                                                        gp0Var2.m11851o0(m11815Q31);
                                                                        zx6.m21722b(m18209S2, c0125c, null, null, null, null, false, null, (Function1) m11815Q31, gp0Var2, 0, 508);
                                                                        gp0Var = gp0Var2;
                                                                        function013 = function0422;
                                                                        function010 = function0402;
                                                                        function012 = function0432;
                                                                        function014 = function034;
                                                                        function12 = function192;
                                                                        z4 = z16;
                                                                        flow2 = flow5;
                                                                        function015 = function0412;
                                                                        function011 = function033;
                                                                        av3Var3 = av3Var62;
                                                                        homeViewModel2 = homeViewModel4;
                                                                    }
                                                                } else {
                                                                    function030 = function035;
                                                                }
                                                                z12 = true;
                                                                m11815Q29 = gp0Var2.m11815Q();
                                                                z13 = z12;
                                                                int i502 = 3;
                                                                if (!z13) {
                                                                }
                                                                m11815Q29 = new ne2(homeViewModel3, i502);
                                                                gp0Var2.m11851o0(m11815Q29);
                                                                Function0 function0392 = (Function0) m11815Q29;
                                                                if (i30 > 32) {
                                                                }
                                                                uy3Var4 = m1665b11;
                                                                if ((i31 & 48) != 32) {
                                                                }
                                                                z14 = true;
                                                                m11815Q30 = gp0Var2.m11815Q();
                                                                if (!z14) {
                                                                }
                                                                final int i5122 = 2;
                                                                m11815Q30 = new Function1() { // from class: me2
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj3) {
                                                                        Unit HomeScreen$lambda$54$0;
                                                                        Unit HomeScreen$lambda$55$0;
                                                                        Unit HomeScreen$lambda$64$0;
                                                                        int i492 = i5122;
                                                                        HomeViewModel homeViewModel5 = homeViewModel3;
                                                                        String str = (String) obj3;
                                                                        switch (i492) {
                                                                            case 0:
                                                                                HomeScreen$lambda$54$0 = HomeScreenKt.HomeScreen$lambda$54$0(homeViewModel5, str);
                                                                                return HomeScreen$lambda$54$0;
                                                                            case 1:
                                                                                HomeScreen$lambda$55$0 = HomeScreenKt.HomeScreen$lambda$55$0(homeViewModel5, str);
                                                                                return HomeScreen$lambda$55$0;
                                                                            default:
                                                                                HomeScreen$lambda$64$0 = HomeScreenKt.HomeScreen$lambda$64$0(homeViewModel5, str);
                                                                                return HomeScreen$lambda$64$0;
                                                                        }
                                                                    }
                                                                };
                                                                gp0Var2.m11851o0(m11815Q30);
                                                                Function1 function1822 = (Function1) m11815Q30;
                                                                if (HomeScreen$lambda$9(m1665b4)) {
                                                                }
                                                                if (HomeScreen$lambda$57(uy3Var3)) {
                                                                }
                                                                if (!(((vl0) m1734a.f42203e.getValue()).m20083a() instanceof sg3)) {
                                                                }
                                                                av3 av3Var622 = av3Var4;
                                                                Function0<Unit> function04022 = function030;
                                                                Function0<Unit> function04122 = function029;
                                                                Function0<Unit> function04222 = function027;
                                                                Function0<Unit> function04322 = function028;
                                                                Function1<? super String, Unit> function1922 = function14;
                                                                gp0Var2.m11831e0(1047693598);
                                                                gp0Var2.m11859t();
                                                                m17272q = nx3.m17272q(AbstractC0119b.m625d(av3Var622), ColorKt.getNeutral100(), np3.f32564O);
                                                                av3 m18209S22 = qa7.m18209S(m17272q, m22712getMediumD9Ej5fM, 0.0f, 2);
                                                                boolean m11832f6222 = gp0Var2.m11832f(m1665b3) | gp0Var2.m11832f(m1665b5) | gp0Var2.m11832f(m1665b6) | gp0Var2.m11832f(m1665b2) | ((i30 > 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(m1734a) | gp0Var2.m11836h(context);
                                                                final uy3 uy3Var5222 = uy3Var;
                                                                m11832f3 = m11832f6222 | gp0Var2.m11832f(uy3Var5222) | gp0Var2.m11832f(m1665b12);
                                                                m11815Q31 = gp0Var2.m11815Q();
                                                                if (m11832f3) {
                                                                }
                                                                final Function1 function110222 = function15;
                                                                homeViewModel4 = homeViewModel3;
                                                                m11815Q31 = new Function1() { // from class: pe2
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj3) {
                                                                        Unit HomeScreen$lambda$67$0;
                                                                        HomeScreen$lambda$67$0 = HomeScreenKt.HomeScreen$lambda$67$0(xa3.this, m1665b3, m1665b5, function110222, function17, m1665b6, homeViewModel4, m1665b2, context, uy3Var5222, m1665b12, (qa3) obj3);
                                                                        return HomeScreen$lambda$67$0;
                                                                    }
                                                                };
                                                                gp0Var2.m11851o0(m11815Q31);
                                                                zx6.m21722b(m18209S22, c0125c, null, null, null, null, false, null, (Function1) m11815Q31, gp0Var2, 0, 508);
                                                                gp0Var = gp0Var2;
                                                                function013 = function04222;
                                                                function010 = function04022;
                                                                function012 = function04322;
                                                                function014 = function034;
                                                                function12 = function1922;
                                                                z4 = z16;
                                                                flow2 = flow5;
                                                                function015 = function04122;
                                                                function011 = function033;
                                                                av3Var3 = av3Var622;
                                                                homeViewModel2 = homeViewModel4;
                                                            }
                                                        } else {
                                                            uy3Var3 = m1665b10;
                                                        }
                                                        z11 = true;
                                                        m11815Q28 = gp0Var2.m11815Q();
                                                        if (!z11) {
                                                        }
                                                        m11815Q28 = new ne2(homeViewModel3, 2);
                                                        gp0Var2.m11851o0(m11815Q28);
                                                        Function0 function0382 = (Function0) m11815Q28;
                                                        if (i30 > 32) {
                                                        }
                                                        function030 = function035;
                                                        if ((i31 & 48) != 32) {
                                                        }
                                                        z12 = true;
                                                        m11815Q29 = gp0Var2.m11815Q();
                                                        z13 = z12;
                                                        int i5022 = 3;
                                                        if (!z13) {
                                                        }
                                                        m11815Q29 = new ne2(homeViewModel3, i5022);
                                                        gp0Var2.m11851o0(m11815Q29);
                                                        Function0 function03922 = (Function0) m11815Q29;
                                                        if (i30 > 32) {
                                                        }
                                                        uy3Var4 = m1665b11;
                                                        if ((i31 & 48) != 32) {
                                                        }
                                                        z14 = true;
                                                        m11815Q30 = gp0Var2.m11815Q();
                                                        if (!z14) {
                                                        }
                                                        final int i51222 = 2;
                                                        m11815Q30 = new Function1() { // from class: me2
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj3) {
                                                                Unit HomeScreen$lambda$54$0;
                                                                Unit HomeScreen$lambda$55$0;
                                                                Unit HomeScreen$lambda$64$0;
                                                                int i492 = i51222;
                                                                HomeViewModel homeViewModel5 = homeViewModel3;
                                                                String str = (String) obj3;
                                                                switch (i492) {
                                                                    case 0:
                                                                        HomeScreen$lambda$54$0 = HomeScreenKt.HomeScreen$lambda$54$0(homeViewModel5, str);
                                                                        return HomeScreen$lambda$54$0;
                                                                    case 1:
                                                                        HomeScreen$lambda$55$0 = HomeScreenKt.HomeScreen$lambda$55$0(homeViewModel5, str);
                                                                        return HomeScreen$lambda$55$0;
                                                                    default:
                                                                        HomeScreen$lambda$64$0 = HomeScreenKt.HomeScreen$lambda$64$0(homeViewModel5, str);
                                                                        return HomeScreen$lambda$64$0;
                                                                }
                                                            }
                                                        };
                                                        gp0Var2.m11851o0(m11815Q30);
                                                        Function1 function18222 = (Function1) m11815Q30;
                                                        if (HomeScreen$lambda$9(m1665b4)) {
                                                        }
                                                        if (HomeScreen$lambda$57(uy3Var3)) {
                                                        }
                                                        if (!(((vl0) m1734a.f42203e.getValue()).m20083a() instanceof sg3)) {
                                                        }
                                                        av3 av3Var6222 = av3Var4;
                                                        Function0<Unit> function040222 = function030;
                                                        Function0<Unit> function041222 = function029;
                                                        Function0<Unit> function042222 = function027;
                                                        Function0<Unit> function043222 = function028;
                                                        Function1<? super String, Unit> function19222 = function14;
                                                        gp0Var2.m11831e0(1047693598);
                                                        gp0Var2.m11859t();
                                                        m17272q = nx3.m17272q(AbstractC0119b.m625d(av3Var6222), ColorKt.getNeutral100(), np3.f32564O);
                                                        av3 m18209S222 = qa7.m18209S(m17272q, m22712getMediumD9Ej5fM, 0.0f, 2);
                                                        boolean m11832f62222 = gp0Var2.m11832f(m1665b3) | gp0Var2.m11832f(m1665b5) | gp0Var2.m11832f(m1665b6) | gp0Var2.m11832f(m1665b2) | ((i30 > 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(m1734a) | gp0Var2.m11836h(context);
                                                        final uy3 uy3Var52222 = uy3Var;
                                                        m11832f3 = m11832f62222 | gp0Var2.m11832f(uy3Var52222) | gp0Var2.m11832f(m1665b12);
                                                        m11815Q31 = gp0Var2.m11815Q();
                                                        if (m11832f3) {
                                                        }
                                                        final Function1 function1102222 = function15;
                                                        homeViewModel4 = homeViewModel3;
                                                        m11815Q31 = new Function1() { // from class: pe2
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj3) {
                                                                Unit HomeScreen$lambda$67$0;
                                                                HomeScreen$lambda$67$0 = HomeScreenKt.HomeScreen$lambda$67$0(xa3.this, m1665b3, m1665b5, function1102222, function17, m1665b6, homeViewModel4, m1665b2, context, uy3Var52222, m1665b12, (qa3) obj3);
                                                                return HomeScreen$lambda$67$0;
                                                            }
                                                        };
                                                        gp0Var2.m11851o0(m11815Q31);
                                                        zx6.m21722b(m18209S222, c0125c, null, null, null, null, false, null, (Function1) m11815Q31, gp0Var2, 0, 508);
                                                        gp0Var = gp0Var2;
                                                        function013 = function042222;
                                                        function010 = function040222;
                                                        function012 = function043222;
                                                        function014 = function034;
                                                        function12 = function19222;
                                                        z4 = z16;
                                                        flow2 = flow5;
                                                        function015 = function041222;
                                                        function011 = function033;
                                                        av3Var3 = av3Var6222;
                                                        homeViewModel2 = homeViewModel4;
                                                    }
                                                } else {
                                                    c0125c = m18994a;
                                                }
                                                z10 = true;
                                                m11815Q27 = gp0Var2.m11815Q();
                                                if (!z10) {
                                                }
                                                m11815Q27 = new ne2(homeViewModel3, 1);
                                                gp0Var2.m11851o0(m11815Q27);
                                                Function0 function0372 = (Function0) m11815Q27;
                                                if (i30 > 32) {
                                                }
                                                uy3Var3 = m1665b10;
                                                if ((i31 & 48) != 32) {
                                                }
                                                z11 = true;
                                                m11815Q28 = gp0Var2.m11815Q();
                                                if (!z11) {
                                                }
                                                m11815Q28 = new ne2(homeViewModel3, 2);
                                                gp0Var2.m11851o0(m11815Q28);
                                                Function0 function03822 = (Function0) m11815Q28;
                                                if (i30 > 32) {
                                                }
                                                function030 = function035;
                                                if ((i31 & 48) != 32) {
                                                }
                                                z12 = true;
                                                m11815Q29 = gp0Var2.m11815Q();
                                                z13 = z12;
                                                int i50222 = 3;
                                                if (!z13) {
                                                }
                                                m11815Q29 = new ne2(homeViewModel3, i50222);
                                                gp0Var2.m11851o0(m11815Q29);
                                                Function0 function039222 = (Function0) m11815Q29;
                                                if (i30 > 32) {
                                                }
                                                uy3Var4 = m1665b11;
                                                if ((i31 & 48) != 32) {
                                                }
                                                z14 = true;
                                                m11815Q30 = gp0Var2.m11815Q();
                                                if (!z14) {
                                                }
                                                final int i512222 = 2;
                                                m11815Q30 = new Function1() { // from class: me2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj3) {
                                                        Unit HomeScreen$lambda$54$0;
                                                        Unit HomeScreen$lambda$55$0;
                                                        Unit HomeScreen$lambda$64$0;
                                                        int i492 = i512222;
                                                        HomeViewModel homeViewModel5 = homeViewModel3;
                                                        String str = (String) obj3;
                                                        switch (i492) {
                                                            case 0:
                                                                HomeScreen$lambda$54$0 = HomeScreenKt.HomeScreen$lambda$54$0(homeViewModel5, str);
                                                                return HomeScreen$lambda$54$0;
                                                            case 1:
                                                                HomeScreen$lambda$55$0 = HomeScreenKt.HomeScreen$lambda$55$0(homeViewModel5, str);
                                                                return HomeScreen$lambda$55$0;
                                                            default:
                                                                HomeScreen$lambda$64$0 = HomeScreenKt.HomeScreen$lambda$64$0(homeViewModel5, str);
                                                                return HomeScreen$lambda$64$0;
                                                        }
                                                    }
                                                };
                                                gp0Var2.m11851o0(m11815Q30);
                                                Function1 function182222 = (Function1) m11815Q30;
                                                if (HomeScreen$lambda$9(m1665b4)) {
                                                }
                                                if (HomeScreen$lambda$57(uy3Var3)) {
                                                }
                                                if (!(((vl0) m1734a.f42203e.getValue()).m20083a() instanceof sg3)) {
                                                }
                                                av3 av3Var62222 = av3Var4;
                                                Function0<Unit> function0402222 = function030;
                                                Function0<Unit> function0412222 = function029;
                                                Function0<Unit> function0422222 = function027;
                                                Function0<Unit> function0432222 = function028;
                                                Function1<? super String, Unit> function192222 = function14;
                                                gp0Var2.m11831e0(1047693598);
                                                gp0Var2.m11859t();
                                                m17272q = nx3.m17272q(AbstractC0119b.m625d(av3Var62222), ColorKt.getNeutral100(), np3.f32564O);
                                                av3 m18209S2222 = qa7.m18209S(m17272q, m22712getMediumD9Ej5fM, 0.0f, 2);
                                                boolean m11832f622222 = gp0Var2.m11832f(m1665b3) | gp0Var2.m11832f(m1665b5) | gp0Var2.m11832f(m1665b6) | gp0Var2.m11832f(m1665b2) | ((i30 > 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(m1734a) | gp0Var2.m11836h(context);
                                                final uy3 uy3Var522222 = uy3Var;
                                                m11832f3 = m11832f622222 | gp0Var2.m11832f(uy3Var522222) | gp0Var2.m11832f(m1665b12);
                                                m11815Q31 = gp0Var2.m11815Q();
                                                if (m11832f3) {
                                                }
                                                final Function1 function11022222 = function15;
                                                homeViewModel4 = homeViewModel3;
                                                m11815Q31 = new Function1() { // from class: pe2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj3) {
                                                        Unit HomeScreen$lambda$67$0;
                                                        HomeScreen$lambda$67$0 = HomeScreenKt.HomeScreen$lambda$67$0(xa3.this, m1665b3, m1665b5, function11022222, function17, m1665b6, homeViewModel4, m1665b2, context, uy3Var522222, m1665b12, (qa3) obj3);
                                                        return HomeScreen$lambda$67$0;
                                                    }
                                                };
                                                gp0Var2.m11851o0(m11815Q31);
                                                zx6.m21722b(m18209S2222, c0125c, null, null, null, null, false, null, (Function1) m11815Q31, gp0Var2, 0, 508);
                                                gp0Var = gp0Var2;
                                                function013 = function0422222;
                                                function010 = function0402222;
                                                function012 = function0432222;
                                                function014 = function034;
                                                function12 = function192222;
                                                z4 = z16;
                                                flow2 = flow5;
                                                function015 = function0412222;
                                                function011 = function033;
                                                av3Var3 = av3Var62222;
                                                homeViewModel2 = homeViewModel4;
                                            }
                                        } else {
                                            function15 = function16;
                                        }
                                        z9 = true;
                                        m11815Q26 = gp0Var2.m11815Q();
                                        if (!z9) {
                                        }
                                        m11815Q26 = new ne2(homeViewModel3, 0);
                                        gp0Var2.m11851o0(m11815Q26);
                                        Function0 function0362 = (Function0) m11815Q26;
                                        if (i30 > 32) {
                                        }
                                        c0125c = m18994a;
                                        if ((i31 & 48) != 32) {
                                        }
                                        z10 = true;
                                        m11815Q27 = gp0Var2.m11815Q();
                                        if (!z10) {
                                        }
                                        m11815Q27 = new ne2(homeViewModel3, 1);
                                        gp0Var2.m11851o0(m11815Q27);
                                        Function0 function03722 = (Function0) m11815Q27;
                                        if (i30 > 32) {
                                        }
                                        uy3Var3 = m1665b10;
                                        if ((i31 & 48) != 32) {
                                        }
                                        z11 = true;
                                        m11815Q28 = gp0Var2.m11815Q();
                                        if (!z11) {
                                        }
                                        m11815Q28 = new ne2(homeViewModel3, 2);
                                        gp0Var2.m11851o0(m11815Q28);
                                        Function0 function038222 = (Function0) m11815Q28;
                                        if (i30 > 32) {
                                        }
                                        function030 = function035;
                                        if ((i31 & 48) != 32) {
                                        }
                                        z12 = true;
                                        m11815Q29 = gp0Var2.m11815Q();
                                        z13 = z12;
                                        int i502222 = 3;
                                        if (!z13) {
                                        }
                                        m11815Q29 = new ne2(homeViewModel3, i502222);
                                        gp0Var2.m11851o0(m11815Q29);
                                        Function0 function0392222 = (Function0) m11815Q29;
                                        if (i30 > 32) {
                                        }
                                        uy3Var4 = m1665b11;
                                        if ((i31 & 48) != 32) {
                                        }
                                        z14 = true;
                                        m11815Q30 = gp0Var2.m11815Q();
                                        if (!z14) {
                                        }
                                        final int i5122222 = 2;
                                        m11815Q30 = new Function1() { // from class: me2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) {
                                                Unit HomeScreen$lambda$54$0;
                                                Unit HomeScreen$lambda$55$0;
                                                Unit HomeScreen$lambda$64$0;
                                                int i492 = i5122222;
                                                HomeViewModel homeViewModel5 = homeViewModel3;
                                                String str = (String) obj3;
                                                switch (i492) {
                                                    case 0:
                                                        HomeScreen$lambda$54$0 = HomeScreenKt.HomeScreen$lambda$54$0(homeViewModel5, str);
                                                        return HomeScreen$lambda$54$0;
                                                    case 1:
                                                        HomeScreen$lambda$55$0 = HomeScreenKt.HomeScreen$lambda$55$0(homeViewModel5, str);
                                                        return HomeScreen$lambda$55$0;
                                                    default:
                                                        HomeScreen$lambda$64$0 = HomeScreenKt.HomeScreen$lambda$64$0(homeViewModel5, str);
                                                        return HomeScreen$lambda$64$0;
                                                }
                                            }
                                        };
                                        gp0Var2.m11851o0(m11815Q30);
                                        Function1 function1822222 = (Function1) m11815Q30;
                                        if (HomeScreen$lambda$9(m1665b4)) {
                                        }
                                        if (HomeScreen$lambda$57(uy3Var3)) {
                                        }
                                        if (!(((vl0) m1734a.f42203e.getValue()).m20083a() instanceof sg3)) {
                                        }
                                        av3 av3Var622222 = av3Var4;
                                        Function0<Unit> function04022222 = function030;
                                        Function0<Unit> function04122222 = function029;
                                        Function0<Unit> function04222222 = function027;
                                        Function0<Unit> function04322222 = function028;
                                        Function1<? super String, Unit> function1922222 = function14;
                                        gp0Var2.m11831e0(1047693598);
                                        gp0Var2.m11859t();
                                        m17272q = nx3.m17272q(AbstractC0119b.m625d(av3Var622222), ColorKt.getNeutral100(), np3.f32564O);
                                        av3 m18209S22222 = qa7.m18209S(m17272q, m22712getMediumD9Ej5fM, 0.0f, 2);
                                        boolean m11832f6222222 = gp0Var2.m11832f(m1665b3) | gp0Var2.m11832f(m1665b5) | gp0Var2.m11832f(m1665b6) | gp0Var2.m11832f(m1665b2) | ((i30 > 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(m1734a) | gp0Var2.m11836h(context);
                                        final uy3 uy3Var5222222 = uy3Var;
                                        m11832f3 = m11832f6222222 | gp0Var2.m11832f(uy3Var5222222) | gp0Var2.m11832f(m1665b12);
                                        m11815Q31 = gp0Var2.m11815Q();
                                        if (m11832f3) {
                                        }
                                        final Function1 function110222222 = function15;
                                        homeViewModel4 = homeViewModel3;
                                        m11815Q31 = new Function1() { // from class: pe2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) {
                                                Unit HomeScreen$lambda$67$0;
                                                HomeScreen$lambda$67$0 = HomeScreenKt.HomeScreen$lambda$67$0(xa3.this, m1665b3, m1665b5, function110222222, function17, m1665b6, homeViewModel4, m1665b2, context, uy3Var5222222, m1665b12, (qa3) obj3);
                                                return HomeScreen$lambda$67$0;
                                            }
                                        };
                                        gp0Var2.m11851o0(m11815Q31);
                                        zx6.m21722b(m18209S22222, c0125c, null, null, null, null, false, null, (Function1) m11815Q31, gp0Var2, 0, 508);
                                        gp0Var = gp0Var2;
                                        function013 = function04222222;
                                        function010 = function04022222;
                                        function012 = function04322222;
                                        function014 = function034;
                                        function12 = function1922222;
                                        z4 = z16;
                                        flow2 = flow5;
                                        function015 = function04122222;
                                        function011 = function033;
                                        av3Var3 = av3Var622222;
                                        homeViewModel2 = homeViewModel4;
                                    }
                                } else {
                                    z6 = z17;
                                }
                                z7 = true;
                                z8 = z6 | z7;
                                m11815Q = gp0Var2.m11815Q();
                                if (!z8) {
                                }
                                m11815Q = new HomeScreenKt$HomeScreen$8$1(flow3, homeViewModel3, null);
                                gp0Var2.m11851o0(m11815Q);
                                tj1.m19490d(gp0Var2, flow3, (Function2) m11815Q);
                                m11836h = ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(context);
                                m11815Q2 = gp0Var2.m11815Q();
                                if (!m11836h) {
                                }
                                m11815Q2 = new HomeScreenKt$HomeScreen$9$1(homeViewModel3, context, null);
                                gp0Var2.m11851o0(m11815Q2);
                                tj1.m19490d(gp0Var2, context, (Function2) m11815Q2);
                                rememberOverlayPermissionState = rememberOverlayPermissionState(gp0Var2, 0);
                                Flow<Unit> flow52 = flow3;
                                zt5 rememberAccessibilityPermissionState2 = rememberAccessibilityPermissionState(gp0Var2, 0);
                                Function0<Unit> function0332 = function024;
                                rememberAudioPermissionState = rememberAudioPermissionState(gp0Var2, 0);
                                m11815Q3 = gp0Var2.m11815Q();
                                if (m11815Q3 == obj) {
                                }
                                CoroutineScope coroutineScope2 = (CoroutineScope) m11815Q3;
                                m11815Q4 = gp0Var2.m11815Q();
                                if (m11815Q4 != obj) {
                                }
                                Job[] jobArr22 = (Job[]) m11815Q4;
                                C3226k8 c3226k82 = new C3226k8(2);
                                m11836h2 = gp0Var2.m11836h(context);
                                m11815Q5 = gp0Var2.m11815Q();
                                if (!m11836h2) {
                                }
                                m11815Q5 = new C3204jo(context);
                                gp0Var2.m11851o0(m11815Q5);
                                uy3 m989k9 = AbstractC0302h.m989k(vy4.m20327y(c3226k82, (Function1) m11815Q5, gp0Var2, 0), gp0Var2);
                                uy3 m989k22 = AbstractC0302h.m989k(function0, gp0Var2);
                                uy3 m989k32 = AbstractC0302h.m989k(function016, gp0Var2);
                                uy3 m989k42 = AbstractC0302h.m989k(function023, gp0Var2);
                                uy3 m989k52 = AbstractC0302h.m989k(function018, gp0Var2);
                                uy3 m989k62 = AbstractC0302h.m989k(function022, gp0Var2);
                                Function0<Unit> function0342 = function022;
                                uy3 m989k72 = AbstractC0302h.m989k(function13, gp0Var2);
                                m11815Q6 = gp0Var2.m11815Q();
                                if (m11815Q6 != obj) {
                                }
                                ErrorCard.MicPermissionErrorMissingCard micPermissionErrorMissingCard22 = (ErrorCard.MicPermissionErrorMissingCard) m11815Q6;
                                Object value9 = rememberAudioPermissionState.getValue();
                                m11836h3 = gp0Var2.m11836h(micPermissionErrorMissingCard22) | ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11832f(rememberAudioPermissionState);
                                m11815Q7 = gp0Var2.m11815Q();
                                if (!m11836h3) {
                                }
                                m11815Q7 = new HomeScreenKt$HomeScreen$10$1(homeViewModel3, micPermissionErrorMissingCard22, rememberAudioPermissionState, null);
                                gp0Var2.m11851o0(m11815Q7);
                                tj1.m19490d(gp0Var2, value9, (Function2) m11815Q7);
                                m11815Q8 = gp0Var2.m11815Q();
                                if (m11815Q8 == obj) {
                                }
                                ErrorCard.OnScreenPermissionMissingErrorCard onScreenPermissionMissingErrorCard22 = (ErrorCard.OnScreenPermissionMissingErrorCard) m11815Q8;
                                Object value22 = rememberOverlayPermissionState.getValue();
                                m11836h4 = gp0Var2.m11836h(onScreenPermissionMissingErrorCard22) | ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11832f(rememberOverlayPermissionState);
                                m11815Q9 = gp0Var2.m11815Q();
                                if (!m11836h4) {
                                }
                                m11815Q9 = new HomeScreenKt$HomeScreen$11$1(homeViewModel3, onScreenPermissionMissingErrorCard22, rememberOverlayPermissionState, null);
                                gp0Var2.m11851o0(m11815Q9);
                                tj1.m19490d(gp0Var2, value22, (Function2) m11815Q9);
                                m11815Q10 = gp0Var2.m11815Q();
                                if (m11815Q10 == obj) {
                                }
                                ErrorCard.AccessibilityPermissionMissingErrorCard accessibilityPermissionMissingErrorCard22 = (ErrorCard.AccessibilityPermissionMissingErrorCard) m11815Q10;
                                Object value32 = zt5Var.getValue();
                                zt5Var2 = zt5Var;
                                m11836h5 = ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(accessibilityPermissionMissingErrorCard22) | gp0Var2.m11832f(zt5Var2);
                                m11815Q11 = gp0Var2.m11815Q();
                                if (!m11836h5) {
                                }
                                m11815Q11 = new HomeScreenKt$HomeScreen$12$1(homeViewModel3, accessibilityPermissionMissingErrorCard22, zt5Var2, null);
                                gp0Var2.m11851o0(m11815Q11);
                                tj1.m19490d(gp0Var2, value32, (Function2) m11815Q11);
                                zt5 rememberAccessibilityHealth2 = rememberAccessibilityHealth(gp0Var2, 0);
                                m11815Q12 = gp0Var2.m11815Q();
                                if (m11815Q12 == obj) {
                                }
                                WarningCard.AccessibilityServiceUnresponsiveWarningCard accessibilityServiceUnresponsiveWarningCard22 = (WarningCard.AccessibilityServiceUnresponsiveWarningCard) m11815Q12;
                                Object value42 = rememberAccessibilityHealth2.getValue();
                                m11836h6 = ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(accessibilityServiceUnresponsiveWarningCard22) | gp0Var2.m11832f(rememberAccessibilityHealth2);
                                m11815Q13 = gp0Var2.m11815Q();
                                if (m11836h6) {
                                }
                                manufacturer = null;
                                m11815Q13 = new HomeScreenKt$HomeScreen$13$1(homeViewModel3, accessibilityServiceUnresponsiveWarningCard22, rememberAccessibilityHealth2, null);
                                gp0Var2.m11851o0(m11815Q13);
                                tj1.m19490d(gp0Var2, value42, (Function2) m11815Q13);
                                m1665b = AbstractC0498a.m1665b(AccessibilityHealthState.INSTANCE.getSurfacedGhostKind(), gp0Var2, 0);
                                m11815Q14 = gp0Var2.m11815Q();
                                if (m11815Q14 == obj) {
                                }
                                booleanValue = ((Boolean) m11815Q14).booleanValue();
                                String m20884w9 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_title);
                                String m20884w22 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_body);
                                String m20884w32 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_body_autostart);
                                String m20884w42 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_action_fix);
                                String m20884w52 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_action_autostart);
                                String m20884w62 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_body_update);
                                String m20884w72 = xe4.m20884w(gp0Var2, C1966R.string.accessibility_ghost_card_action_update);
                                m11828d = gp0Var2.m11828d(HomeScreen$lambda$32(m1665b).ordinal()) | ((i31 & 29360128) != 8388608);
                                m11815Q15 = gp0Var2.m11815Q();
                                if (m11828d) {
                                }
                                if (HomeScreen$lambda$32(m1665b) != GhostKind.UserLocked) {
                                }
                                boolean z192 = z18;
                                boolean z202 = z18 && z16;
                                StringBuilder sb92 = new StringBuilder(16);
                                ArrayList m11493o92 = AbstractC2387g.m11493o();
                                String m9164n92 = db0.m9164n(sb92, m20884w9);
                                ArrayList arrayList92 = new ArrayList(m11493o92.size());
                                size = m11493o92.size();
                                zt5Var3 = zt5Var2;
                                i19 = 0;
                                while (i19 < size) {
                                }
                                C2443hi c2443hi52 = new C2443hi(m9164n92, arrayList92);
                                StringBuilder sb102 = new StringBuilder(16);
                                ArrayList m11493o102 = AbstractC2387g.m11493o();
                                new ArrayList();
                                sb102.append(!z192 ? m20884w32 : z202 ? m20884w62 : m20884w22);
                                String sb112 = sb102.toString();
                                ArrayList arrayList102 = new ArrayList(m11493o102.size());
                                zt5Var4 = rememberOverlayPermissionState;
                                i20 = 0;
                                while (i20 < size2) {
                                }
                                m11815Q15 = new WarningCard.AccessibilityGhostWarningCard(c2443hi52, new C2443hi(sb112, arrayList102), !z192 ? m20884w52 : z202 ? m20884w72 : m20884w42, new vy0(z192, z202, m989k52, m989k62, m989k42));
                                gp0Var2.m11851o0(m11815Q15);
                                WarningCard.AccessibilityGhostWarningCard accessibilityGhostWarningCard2 = (WarningCard.AccessibilityGhostWarningCard) m11815Q15;
                                Object value52 = rememberAccessibilityHealth2.getValue();
                                GhostKind HomeScreen$lambda$322 = HomeScreen$lambda$32(m1665b);
                                Boolean valueOf4 = Boolean.valueOf(z16);
                                m11832f = ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11832f(m1665b) | gp0Var2.m11832f(rememberAccessibilityHealth2) | gp0Var2.m11836h(accessibilityServiceUnresponsiveWarningCard22) | gp0Var2.m11836h(accessibilityGhostWarningCard2);
                                m11815Q16 = gp0Var2.m11815Q();
                                if (!m11832f) {
                                }
                                m11815Q16 = new HomeScreenKt$HomeScreen$14$1(homeViewModel3, rememberAccessibilityHealth2, accessibilityServiceUnresponsiveWarningCard22, accessibilityGhostWarningCard2, m1665b, null);
                                gp0Var2.m11851o0(m11815Q16);
                                tj1.m19491e(value52, HomeScreen$lambda$322, valueOf4, (Function2) m11815Q16, gp0Var2);
                                rememberBatteryOptimizationExemptState = BatteryOptimizationStateKt.rememberBatteryOptimizationExemptState(gp0Var2, 0);
                                m11815Q17 = gp0Var2.m11815Q();
                                if (m11815Q17 == obj) {
                                }
                                WarningCard.BatteryOptimizationWarningCard batteryOptimizationWarningCard22 = (WarningCard.BatteryOptimizationWarningCard) m11815Q17;
                                Object value62 = rememberBatteryOptimizationExemptState.getValue();
                                m11836h7 = gp0Var2.m11836h(batteryOptimizationWarningCard22) | ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11832f(rememberBatteryOptimizationExemptState);
                                m11815Q18 = gp0Var2.m11815Q();
                                if (!m11836h7) {
                                }
                                m11815Q18 = new HomeScreenKt$HomeScreen$15$1(homeViewModel3, batteryOptimizationWarningCard22, rememberBatteryOptimizationExemptState, null);
                                gp0Var2.m11851o0(m11815Q18);
                                tj1.m19490d(gp0Var2, value62, (Function2) m11815Q18);
                                zt5 rememberSnoozeState2 = rememberSnoozeState(gp0Var2, 0);
                                m11815Q19 = gp0Var2.m11815Q();
                                if (m11815Q19 == obj) {
                                }
                                WarningCard.SnoozeActiveCard snoozeActiveCard22 = (WarningCard.SnoozeActiveCard) m11815Q19;
                                Object value72 = rememberSnoozeState2.getValue();
                                m11836h8 = gp0Var2.m11836h(snoozeActiveCard22) | ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11832f(rememberSnoozeState2);
                                m11815Q20 = gp0Var2.m11815Q();
                                if (!m11836h8) {
                                }
                                m11815Q20 = new HomeScreenKt$HomeScreen$16$1(homeViewModel3, snoozeActiveCard22, rememberSnoozeState2, null);
                                gp0Var2.m11851o0(m11815Q20);
                                tj1.m19490d(gp0Var2, value72, (Function2) m11815Q20);
                                zt5 rememberServiceRunningState2 = rememberServiceRunningState(gp0Var2, 0);
                                m11815Q21 = gp0Var2.m11815Q();
                                if (m11815Q21 == obj) {
                                }
                                zt5 zt5Var52 = (zt5) m11815Q21;
                                m11815Q22 = gp0Var2.m11815Q();
                                if (m11815Q22 == obj) {
                                }
                                WarningCard.ServiceNotRunningWarningCard serviceNotRunningWarningCard22 = (WarningCard.ServiceNotRunningWarningCard) m11815Q22;
                                Object value82 = rememberServiceRunningState2.getValue();
                                Boolean valueOf22 = Boolean.valueOf(HomeScreen$lambda$41(zt5Var52));
                                m11836h9 = ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11836h(serviceNotRunningWarningCard22) | gp0Var2.m11832f(rememberServiceRunningState2);
                                m11815Q23 = gp0Var2.m11815Q();
                                if (!m11836h9) {
                                }
                                m11815Q23 = new HomeScreenKt$HomeScreen$17$1(homeViewModel3, serviceNotRunningWarningCard22, rememberServiceRunningState2, zt5Var52, null);
                                gp0Var2.m11851o0(m11815Q23);
                                tj1.m19492f(value82, valueOf22, (Function2) m11815Q23, gp0Var2);
                                String m20884w82 = xe4.m20884w(gp0Var2, C1966R.string.dismiss_content_description);
                                m11832f2 = ((i30 <= 32 && gp0Var2.m11832f(homeViewModel3)) || (i31 & 48) == 32) | ((i13 & 14) != 4) | gp0Var2.m11832f(m20884w82);
                                m11815Q24 = gp0Var2.m11815Q();
                                if (m11832f2) {
                                }
                                StringBuilder sb182 = new StringBuilder(16);
                                ArrayList m11493o172 = AbstractC2387g.m11493o();
                                new ArrayList();
                                String string4 = context.getString(C1966R.string.make_flow_sound_like_you_title);
                                string4.getClass();
                                sb182.append(string4);
                                String sb192 = sb182.toString();
                                ArrayList arrayList172 = new ArrayList(m11493o172.size());
                                size3 = m11493o172.size();
                                while (i21 < size3) {
                                }
                                C2443hi c2443hi92 = new C2443hi(sb192, arrayList172);
                                StringBuilder sb202 = new StringBuilder(16);
                                ArrayList m11493o182 = AbstractC2387g.m11493o();
                                new ArrayList();
                                String string22 = context.getString(C1966R.string.make_flow_sound_like_you_description);
                                string22.getClass();
                                sb202.append(string22);
                                String sb212 = sb202.toString();
                                ArrayList arrayList182 = new ArrayList(m11493o182.size());
                                size4 = m11493o182.size();
                                while (i22 < size4) {
                                }
                                C2443hi c2443hi102 = new C2443hi(sb212, arrayList182);
                                String string32 = context.getString(C1966R.string.make_flow_sound_like_you_button);
                                string32.getClass();
                                m11815Q24 = new PersonalizationCard.StylePersonalizationCard(c2443hi92, c2443hi102, string32, function032, new HomeScreenKt$HomeScreen$stylePersonalizationCard$1$3(homeViewModel3), m20884w82);
                                function029 = function032;
                                gp0Var2.m11851o0(m11815Q24);
                                PersonalizationCard.StylePersonalizationCard stylePersonalizationCard2 = (PersonalizationCard.StylePersonalizationCard) m11815Q24;
                                Boolean valueOf32 = Boolean.valueOf(HomeScreen$lambda$12(m1665b7));
                                m11836h10 = gp0Var2.m11836h(stylePersonalizationCard2) | ((i30 <= 32 && gp0Var2.m11836h(homeViewModel3)) || (i31 & 48) == 32) | gp0Var2.m11832f(m1665b7);
                                m11815Q25 = gp0Var2.m11815Q();
                                if (!m11836h10) {
                                }
                                m11815Q25 = new HomeScreenKt$HomeScreen$18$1(homeViewModel3, stylePersonalizationCard2, m1665b7, null);
                                gp0Var2.m11851o0(m11815Q25);
                                tj1.m19490d(gp0Var2, valueOf32, (Function2) m11815Q25);
                                m19815a = uh3.m19815a(gp0Var2);
                                if (m19815a != null) {
                                }
                            } else {
                                gp0Var2.m11820Y();
                                homeViewModel2 = homeViewModel;
                                function010 = function03;
                                function12 = function1;
                                function011 = function07;
                                flow2 = flow4;
                                av3Var3 = av3Var2;
                                gp0Var = gp0Var2;
                                function012 = function09;
                                z4 = z2;
                                function013 = function02;
                                function014 = function05;
                                function015 = function06;
                            }
                            m11860u = gp0Var.m11860u();
                            if (m11860u != null) {
                                m11860u.m19243e(new oe2(av3Var3, homeViewModel2, flow2, function0, function013, function010, function012, z4, function014, function12, function015, function011, i, i2, i3, 1));
                                return;
                            }
                            return;
                        }
                    } else {
                        c = 18;
                    }
                    z3 = true;
                    if (gp0Var2.m11817V(i11 & 1, z3)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u != null) {
                    }
                }
                i15 = i14;
                if ((i11 & 306783379) != 306783378) {
                }
                z3 = true;
                if (gp0Var2.m11817V(i11 & 1, z3)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                }
            }
            function08 = function03;
            i6 = i3 & 64;
            if (i6 != 0) {
            }
            i7 = i3 & 128;
            if (i7 != 0) {
            }
            i8 = i3 & y13.f42929j;
            if (i8 != 0) {
            }
            i9 = i3 & 512;
            if (i9 != 0) {
            }
            i12 = i3 & 1024;
            if (i12 != 0) {
            }
            i14 = i3 & 2048;
            if (i14 != 0) {
            }
            i15 = i14;
            if ((i11 & 306783379) != 306783378) {
            }
            z3 = true;
            if (gp0Var2.m11817V(i11 & 1, z3)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        function08 = function03;
        i6 = i3 & 64;
        if (i6 != 0) {
        }
        i7 = i3 & 128;
        if (i7 != 0) {
        }
        i8 = i3 & y13.f42929j;
        if (i8 != 0) {
        }
        i9 = i3 & 512;
        if (i9 != 0) {
        }
        i12 = i3 & 1024;
        if (i12 != 0) {
        }
        i14 = i3 & 2048;
        if (i14 != 0) {
        }
        i15 = i14;
        if ((i11 & 306783379) != 306783378) {
        }
        z3 = true;
        if (gp0Var2.m11817V(i11 & 1, z3)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    private static final boolean HomeScreen$lambda$10(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final List<EducationCardContent> HomeScreen$lambda$11(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean HomeScreen$lambda$12(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$16$0(Context context, boolean z) {
        if (!z) {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null || MicPermissionGate.isUnpromptableAfterDenial$default(MicPermissionGate.INSTANCE, activity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO"), 0L, 2, null)) {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.parse("package:" + context.getPackageName()));
                intent.addFlags(BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK);
                context.startActivity(intent);
            }
        }
        return Unit.f27308a;
    }

    private static final xk3 HomeScreen$lambda$17(zt5 zt5Var) {
        return (xk3) zt5Var.getValue();
    }

    private static final Function0<Unit> HomeScreen$lambda$18(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final Function0<Unit> HomeScreen$lambda$19(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final Function0<Unit> HomeScreen$lambda$20(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final Function0<Unit> HomeScreen$lambda$21(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final Function0<Unit> HomeScreen$lambda$22(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final Function1<String, Unit> HomeScreen$lambda$23(zt5 zt5Var) {
        return (Function1) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$24$2(zt5 zt5Var) {
        safeLaunch(HomeScreen$lambda$17(zt5Var), "android.permission.RECORD_AUDIO");
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$26$2(Context context, Job[] jobArr, CoroutineScope coroutineScope) {
        context.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName())));
        Job job = jobArr[0];
        if (job != null) {
            job.mo15328e(null);
        }
        C3665s4 c3665s4 = new C3665s4(10);
        c3665s4.f37142e = context;
        VarHandle.storeStoreFence();
        jobArr[0] = PermissionPollingKt.m22836pollAndBringBackOnGrantck1zr5g$default(context, coroutineScope, 0L, 0L, c3665s4, 12, null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$28$2(zt5 zt5Var) {
        HomeScreen$lambda$18(zt5Var).invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$30$2(zt5 zt5Var) {
        HomeScreen$lambda$19(zt5Var).invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GhostKind HomeScreen$lambda$32(zt5 zt5Var) {
        return (GhostKind) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$34$2(boolean z, boolean z2, zt5 zt5Var, zt5 zt5Var2, zt5 zt5Var3) {
        if (z) {
            HomeScreen$lambda$21(zt5Var).invoke();
        } else if (z2) {
            HomeScreen$lambda$22(zt5Var2).invoke();
        } else {
            HomeScreen$lambda$20(zt5Var3).invoke();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$36$2(zt5 zt5Var, Context context) {
        if (!((Boolean) zt5Var.getValue()).booleanValue() && !BatteryPermissionCoordinator.launchBatteryOptimizationRequest$default(BatteryPermissionCoordinator.INSTANCE, context, null, 2, null)) {
            Toast.makeText(context, "Something went wrong. Please try again.", 1).show();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$38$2(Context context) {
        if (SnoozeStateHolder.INSTANCE.endSnooze()) {
            Toast.makeText(context, "Flow Bubble is back and will appear next time you are in a text box.", 1).show();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$4$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean HomeScreen$lambda$40$0(zt5 zt5Var, zt5 zt5Var2, zt5 zt5Var3) {
        return ((Boolean) zt5Var.getValue()).booleanValue() && ((Boolean) zt5Var2.getValue()).booleanValue() && ((Boolean) zt5Var3.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean HomeScreen$lambda$41(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$42$2(Context context) {
        ContextExtensionKt.startFlowServiceIfPermitted$default(context, ServiceStateHolder.SOURCE_SERVICE_NOT_RUNNING_CTA, null, 2, null);
        return Unit.f27308a;
    }

    private static final WordLimitState HomeScreen$lambda$46(zt5 zt5Var) {
        return (WordLimitState) zt5Var.getValue();
    }

    private static final WeeklyWordLimitsSnapshot HomeScreen$lambda$47(zt5 zt5Var) {
        return (WeeklyWordLimitsSnapshot) zt5Var.getValue();
    }

    private static final Function0<Unit> HomeScreen$lambda$49(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$50$0(MonetizationViewModel monetizationViewModel, WordLimitActionCardSpec wordLimitActionCardSpec, zt5 zt5Var) {
        monetizationViewModel.onCardCtaClicked(wordLimitActionCardSpec.getAnalyticsCard(), MonetizationViewModel.CTA_GET_UNLIMITED_WORDS);
        HomeScreen$lambda$49(zt5Var).invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$50$1(MonetizationViewModel monetizationViewModel, WordLimitActionCardSpec wordLimitActionCardSpec) {
        monetizationViewModel.onCardClosed(wordLimitActionCardSpec.getAnalyticsCard());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$50$2(MonetizationViewModel monetizationViewModel, WordLimitActionCardSpec wordLimitActionCardSpec) {
        monetizationViewModel.onCardViewed(wordLimitActionCardSpec.getAnalyticsCard());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$54$0(HomeViewModel homeViewModel, String str) {
        str.getClass();
        homeViewModel.dismissEducationCard(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$55$0(HomeViewModel homeViewModel, String str) {
        str.getClass();
        homeViewModel.trackEducationCardShown(str);
        return Unit.f27308a;
    }

    private static final boolean HomeScreen$lambda$57(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final boolean HomeScreen$lambda$58(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final Set<String> HomeScreen$lambda$59(zt5 zt5Var) {
        return (Set) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$60$0(HomeViewModel homeViewModel) {
        homeViewModel.onRate5StarsTapped();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$61$0(HomeViewModel homeViewModel) {
        homeViewModel.onLeaveFeedbackTapped();
        homeViewModel.onShowFeedbackDialog();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$62$0(HomeViewModel homeViewModel) {
        homeViewModel.dismissReviewNudge();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$63$0(HomeViewModel homeViewModel) {
        homeViewModel.onDismissFeedbackDialog();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$64$0(HomeViewModel homeViewModel, String str) {
        str.getClass();
        homeViewModel.onSubmitFeedback(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$66(av3 av3Var, HomeViewModel homeViewModel, Flow flow, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z, Function0 function05, Function1 function1, Function0 function06, Function0 function07, int i, int i2, int i3, yo0 yo0Var, int i4) {
        HomeScreen(av3Var, homeViewModel, flow, function0, function02, function03, function04, z, function05, function1, function06, function07, yo0Var, ec4.m9957S(i | 1), ec4.m9957S(i2), i3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$67$0(xa3 xa3Var, zt5 zt5Var, zt5 zt5Var2, Function1 function1, Function1 function12, zt5 zt5Var3, HomeViewModel homeViewModel, zt5 zt5Var4, Context context, zt5 zt5Var5, zt5 zt5Var6, qa3 qa3Var) {
        qa3Var.getClass();
        if (!HomeScreen$lambda$8(zt5Var).isEmpty()) {
            uc0 uc0Var = new uc0(4);
            uc0Var.f39393e = zt5Var;
            VarHandle.storeStoreFence();
            ((ja3) qa3Var).m14136Z("error_cards", "error_cards", new C0303a(true, -1369273868, uc0Var));
        }
        if (HomeScreen$lambda$10(zt5Var2)) {
            f20 f20Var = new f20(2);
            f20Var.f17640e = function1;
            f20Var.f17641i = function12;
            f20Var.f17642v = zt5Var3;
            VarHandle.storeStoreFence();
            ((ja3) qa3Var).m14136Z("education_cards", "education_cards", new C0303a(true, -315917027, f20Var));
        }
        C3724tn c3724tn = new C3724tn(6);
        c3724tn.f38727e = homeViewModel;
        c3724tn.f38728i = zt5Var4;
        VarHandle.storeStoreFence();
        ja3 ja3Var = (ja3) qa3Var;
        ja3Var.m14136Z("insights_pager", "insights_pager", new C0303a(true, 1272836655, c3724tn));
        wg4 wg4Var = xa3Var.f42203e;
        wg4 wg4Var2 = xa3Var.f42202d;
        if ((((vl0) wg4Var.getValue()).f40480a instanceof rg3) || (((ys2) wg4Var2.getValue()).mo2251a() == 0 && (((vl0) xa3Var.f42203e.getValue()).f40480a instanceof tg3))) {
            ja3Var.m14136Z("empty_state", "empty_state", ComposableSingletons$HomeScreenKt.INSTANCE.m22839getLambda$433553796$ui());
        }
        int mo2251a = ((ys2) wg4Var2.getValue()).mo2251a();
        Function1 m1733b = AbstractC0545a.m1733b(new in1(27), xa3Var);
        Function1 m1732a = AbstractC0545a.m1732a(new in1(28), xa3Var);
        re2 re2Var = new re2();
        re2Var.f36437d = xa3Var;
        re2Var.f36438e = homeViewModel;
        re2Var.f36439i = context;
        re2Var.f36440v = zt5Var5;
        re2Var.f36441w = zt5Var6;
        VarHandle.storeStoreFence();
        ja3Var.m14137a0(mo2251a, m1733b, m1732a, new C0303a(true, -963046842, re2Var));
        ja3Var.m14136Z("bottom_spacer", "spacer", ComposableSingletons$HomeScreenKt.INSTANCE.getLambda$426623640$ui());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$67$0$0(zt5 zt5Var, y73 y73Var, yo0 yo0Var, int i) {
        y73Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            xp5.m20989u(DpSize.INSTANCE, xu3.f42743d, gp0Var);
            ActionCardsPagerComposableKt.ActionCardsPagerComposable(null, HomeScreen$lambda$8(zt5Var), gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$67$0$1(Function1 function1, Function1 function12, zt5 zt5Var, y73 y73Var, yo0 yo0Var, int i) {
        y73Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3.f42743d, DpSize.INSTANCE.m22710getLargeD9Ej5fM()));
            EducationCardPagerKt.EducationCardPager(HomeScreen$lambda$11(zt5Var), function1, function12, null, gp0Var, 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$67$0$2(HomeViewModel homeViewModel, zt5 zt5Var, y73 y73Var, yo0 yo0Var, int i) {
        y73Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            DpSize dpSize = DpSize.INSTANCE;
            float m22710getLargeD9Ej5fM = dpSize.m22710getLargeD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, m22710getLargeD9Ej5fM));
            InsightsCardPagerKt.InsightsCardPager(null, HomeScreen$lambda$7(zt5Var), homeViewModel.getInsightsPagerItems(), gp0Var, HomeSummaryState.$stable << 3, 1);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object HomeScreen$lambda$67$0$3(HomeListItem homeListItem) {
        homeListItem.getClass();
        Objects.checkIndex(0, 3);
        if (homeListItem != null) {
            if (homeListItem instanceof HomeListItem.DayHeader) {
                return db0.m9159i("header_", ((HomeListItem.DayHeader) homeListItem).getDateKey());
            }
            if (homeListItem instanceof HomeListItem.Transcript) {
                return ((HomeListItem.Transcript) homeListItem).getEntity().getId();
            }
        }
        ra0.m18540d();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object HomeScreen$lambda$67$0$4(HomeListItem homeListItem) {
        homeListItem.getClass();
        Objects.checkIndex(0, 3);
        if (homeListItem != null) {
            if (homeListItem instanceof HomeListItem.DayHeader) {
                return "header";
            }
            if (homeListItem instanceof HomeListItem.Transcript) {
                return "transcript";
            }
        }
        ra0.m18540d();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0186 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01df A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0202 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0232 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0265 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023a  */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit HomeScreen$lambda$67$0$5(xa3 xa3Var, HomeViewModel homeViewModel, Context context, zt5 zt5Var, zt5 zt5Var2, y73 y73Var, int i, yo0 yo0Var, int i2) {
        int i3;
        boolean z;
        boolean z2;
        TranscriptionHistoryEntity entity;
        boolean m11832f;
        boolean m11832f2;
        boolean m11832f3;
        boolean m11832f4;
        Object m11815Q;
        String audioFileName;
        le2 le2Var;
        boolean m11832f5;
        gp0 gp0Var;
        boolean z3;
        xu3 xu3Var = xu3.f42743d;
        tf6 tf6Var = xo0.f42596a;
        y73Var.getClass();
        if ((i2 & 6) == 0) {
            i3 = i2 | (((gp0) yo0Var).m11832f(y73Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ((gp0) yo0Var).m11828d(i) ? 32 : 16;
        }
        int i4 = 1;
        boolean z4 = false;
        gp0 gp0Var2 = (gp0) yo0Var;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 147) != 146)) {
            wa3 wa3Var = xa3Var.f42201c;
            MutableStateFlow mutableStateFlow = wa3Var.f6248j;
            while (true) {
                Object value = mutableStateFlow.getValue();
                ((Boolean) value).getClass();
                if (mutableStateFlow.mo15491d(value, Boolean.TRUE)) {
                    break;
                }
                z4 = z4 ? 1 : 0;
            }
            wa3Var.f6246h = true;
            wa3Var.f6247i = i;
            if (Build.ID != null) {
                Log.isLoggable("Paging", 2);
            }
            C0551h c0551h = wa3Var.f6240b;
            if (c0551h != null) {
                c0551h.m1738a(wa3Var.f6242d.m19788a(i));
            }
            ud4 ud4Var = wa3Var.f6242d;
            if (i < 0) {
                ud4Var.getClass();
            } else if (i < ud4Var.m19792e()) {
                int i5 = i - ud4Var.f39435c;
                if (i5 >= 0 && i5 < ud4Var.f39434b) {
                    ud4Var.m19789b(i5);
                }
                MutableStateFlow mutableStateFlow2 = wa3Var.f6248j;
                boolean z5 = z4;
                while (true) {
                    Object value2 = mutableStateFlow2.getValue();
                    ((Boolean) value2).getClass();
                    if (mutableStateFlow2.mo15491d(value2, Boolean.FALSE)) {
                        break;
                    }
                    z5 = z5;
                }
                HomeListItem homeListItem = (HomeListItem) ((ys2) xa3Var.f42202d.getValue()).get(i);
                if (homeListItem == null) {
                    return Unit.f27308a;
                }
                Objects.checkIndex((int) z5, 3);
                if (homeListItem instanceof HomeListItem.DayHeader) {
                    gp0Var2.m11831e0(253224089);
                    if (i > 0) {
                        gp0Var2.m11831e0(253249788);
                        nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22710getLargeD9Ej5fM()));
                        gp0Var2.m11854q(z5);
                    } else {
                        gp0Var2.m11831e0(253342044);
                        gp0Var2.m11854q(z5);
                    }
                    h76.m12055d(((HomeListItem.DayHeader) homeListItem).getLabel(), y73.m21176a(y73Var, qa7.m18209S(xu3Var, 0.0f, DpSize.INSTANCE.m22715getSmallD9Ej5fM(), 1), null, 7), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getHomeDateSectionHeaderStyle(), gp0Var2, 0, 0, 131068);
                    gp0Var2.m11854q(z5);
                } else {
                    if (!(homeListItem instanceof HomeListItem.Transcript)) {
                        throw xp5.m20986r(-2070039712, gp0Var2, z5);
                    }
                    gp0Var2.m11831e0(253814174);
                    if (i != 0) {
                        if (!(((ys2) xa3Var.f42202d.getValue()).get(i - 1) instanceof HomeListItem.DayHeader)) {
                            z = z5;
                            if (i < ((ys2) xa3Var.f42202d.getValue()).mo2251a() - 1) {
                                HomeListItem homeListItem2 = (HomeListItem) ((ys2) xa3Var.f42202d.getValue()).get(i + 1);
                                if (homeListItem2 != null && !(homeListItem2 instanceof HomeListItem.DayHeader)) {
                                    z2 = z5;
                                    ek5 topRoundedShape = (z || !z2) ? z ? ThemeKt.getTopRoundedShape() : z2 ? ThemeKt.getBottomRoundedShape() : np3.f32564O : ThemeKt.getDefaultLargeRoundedCornerShape();
                                    entity = ((HomeListItem.Transcript) homeListItem).getEntity();
                                    m11832f = gp0Var2.m11832f(entity.getId()) | gp0Var2.m11832f(entity.getTranscriptionText());
                                    Object m11815Q2 = gp0Var2.m11815Q();
                                    Object obj = m11815Q2;
                                    if (!m11832f || m11815Q2 == tf6Var) {
                                        le2 le2Var2 = new le2(z5);
                                        le2Var2.f30159v = entity;
                                        le2Var2.f30158i = homeViewModel;
                                        le2Var2.f30157e = context;
                                        VarHandle.storeStoreFence();
                                        gp0Var2.m11851o0(le2Var2);
                                        obj = le2Var2;
                                    }
                                    Function0 function0 = (Function0) obj;
                                    m11832f2 = gp0Var2.m11832f(entity.getId());
                                    Object m11815Q3 = gp0Var2.m11815Q();
                                    Object obj2 = m11815Q3;
                                    if (!m11832f2 || m11815Q3 == tf6Var) {
                                        qe2 qe2Var = new qe2(z5);
                                        qe2Var.f35455e = entity;
                                        qe2Var.f35456i = zt5Var;
                                        VarHandle.storeStoreFence();
                                        gp0Var2.m11851o0(qe2Var);
                                        obj2 = qe2Var;
                                    }
                                    Function0 function02 = (Function0) obj2;
                                    m11832f3 = gp0Var2.m11832f(entity.getId());
                                    Object m11815Q4 = gp0Var2.m11815Q();
                                    Object obj3 = m11815Q4;
                                    if (!m11832f3 || m11815Q4 == tf6Var) {
                                        qe2 qe2Var2 = new qe2(i4);
                                        qe2Var2.f35455e = entity;
                                        qe2Var2.f35456i = zt5Var2;
                                        VarHandle.storeStoreFence();
                                        t81 m983e = AbstractC0302h.m983e(qe2Var2);
                                        gp0Var2.m11851o0(m983e);
                                        obj3 = m983e;
                                    }
                                    zt5 zt5Var3 = (zt5) obj3;
                                    m11832f4 = gp0Var2.m11832f(entity.getId()) | gp0Var2.m11832f(entity.getAudioFileName());
                                    m11815Q = gp0Var2.m11815Q();
                                    if (!m11832f4 || m11815Q == tf6Var) {
                                        audioFileName = entity.getAudioFileName();
                                        if (audioFileName != null || StringsKt.m15169N(audioFileName)) {
                                            le2Var = null;
                                        } else {
                                            le2Var = new le2(i4);
                                            le2Var.f30157e = context;
                                            le2Var.f30158i = homeViewModel;
                                            le2Var.f30159v = entity;
                                            VarHandle.storeStoreFence();
                                        }
                                        gp0Var2.m11851o0(le2Var);
                                        m11815Q = le2Var;
                                    }
                                    Function0 function03 = (Function0) m11815Q;
                                    m11832f5 = gp0Var2.m11832f(entity.getId());
                                    Object m11815Q5 = gp0Var2.m11815Q();
                                    Object obj4 = m11815Q5;
                                    if (!m11832f5 || m11815Q5 == tf6Var) {
                                        p02 p02Var = new p02(i4);
                                        p02Var.f34144e = homeViewModel;
                                        p02Var.f34145i = entity;
                                        VarHandle.storeStoreFence();
                                        gp0Var2.m11851o0(p02Var);
                                        obj4 = p02Var;
                                    }
                                    av3 m21176a = y73.m21176a(y73Var, AbstractC0119b.m626e(xu3Var, 1.0f), null, 7);
                                    long j = wk0.f41513f;
                                    ry0 ry0Var = new ry0(i4);
                                    ry0Var.f36991w = entity;
                                    ry0Var.f36988e = function0;
                                    ry0Var.f36989i = function02;
                                    ry0Var.f36990v = (Function0) obj4;
                                    ry0Var.f36985A = function03;
                                    ry0Var.f36986B = zt5Var3;
                                    VarHandle.storeStoreFence();
                                    xz5.m21081a(m21176a, topRoundedShape, j, 0L, 0.0f, 0.0f, null, i13.m12497E(-182695414, ry0Var, gp0Var2), gp0Var2, 12583296, 120);
                                    if (z2) {
                                        gp0Var = gp0Var2;
                                        z3 = false;
                                        gp0Var.m11831e0(257177116);
                                        gp0Var.m11854q(false);
                                    } else {
                                        gp0Var2.m11831e0(257102437);
                                        zx6.m21720a(null, 1.0f, ColorKt.getNeutral300(), gp0Var2, 48, 1);
                                        gp0Var = gp0Var2;
                                        z3 = false;
                                        gp0Var.m11854q(false);
                                    }
                                    gp0Var.m11854q(z3);
                                }
                            }
                            z2 = true;
                            ek5 topRoundedShape2 = (z || !z2) ? z ? ThemeKt.getTopRoundedShape() : z2 ? ThemeKt.getBottomRoundedShape() : np3.f32564O : ThemeKt.getDefaultLargeRoundedCornerShape();
                            entity = ((HomeListItem.Transcript) homeListItem).getEntity();
                            m11832f = gp0Var2.m11832f(entity.getId()) | gp0Var2.m11832f(entity.getTranscriptionText());
                            Object m11815Q22 = gp0Var2.m11815Q();
                            Object obj5 = m11815Q22;
                            if (!m11832f) {
                            }
                            le2 le2Var22 = new le2(z5);
                            le2Var22.f30159v = entity;
                            le2Var22.f30158i = homeViewModel;
                            le2Var22.f30157e = context;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(le2Var22);
                            obj5 = le2Var22;
                            Function0 function04 = (Function0) obj5;
                            m11832f2 = gp0Var2.m11832f(entity.getId());
                            Object m11815Q32 = gp0Var2.m11815Q();
                            Object obj22 = m11815Q32;
                            if (!m11832f2) {
                            }
                            qe2 qe2Var3 = new qe2(z5);
                            qe2Var3.f35455e = entity;
                            qe2Var3.f35456i = zt5Var;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(qe2Var3);
                            obj22 = qe2Var3;
                            Function0 function022 = (Function0) obj22;
                            m11832f3 = gp0Var2.m11832f(entity.getId());
                            Object m11815Q42 = gp0Var2.m11815Q();
                            Object obj32 = m11815Q42;
                            if (!m11832f3) {
                            }
                            qe2 qe2Var22 = new qe2(i4);
                            qe2Var22.f35455e = entity;
                            qe2Var22.f35456i = zt5Var2;
                            VarHandle.storeStoreFence();
                            t81 m983e2 = AbstractC0302h.m983e(qe2Var22);
                            gp0Var2.m11851o0(m983e2);
                            obj32 = m983e2;
                            zt5 zt5Var32 = (zt5) obj32;
                            m11832f4 = gp0Var2.m11832f(entity.getId()) | gp0Var2.m11832f(entity.getAudioFileName());
                            m11815Q = gp0Var2.m11815Q();
                            if (!m11832f4) {
                            }
                            audioFileName = entity.getAudioFileName();
                            if (audioFileName != null) {
                            }
                            le2Var = null;
                            gp0Var2.m11851o0(le2Var);
                            m11815Q = le2Var;
                            Function0 function032 = (Function0) m11815Q;
                            m11832f5 = gp0Var2.m11832f(entity.getId());
                            Object m11815Q52 = gp0Var2.m11815Q();
                            Object obj42 = m11815Q52;
                            if (!m11832f5) {
                            }
                            p02 p02Var2 = new p02(i4);
                            p02Var2.f34144e = homeViewModel;
                            p02Var2.f34145i = entity;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(p02Var2);
                            obj42 = p02Var2;
                            av3 m21176a2 = y73.m21176a(y73Var, AbstractC0119b.m626e(xu3Var, 1.0f), null, 7);
                            long j2 = wk0.f41513f;
                            ry0 ry0Var2 = new ry0(i4);
                            ry0Var2.f36991w = entity;
                            ry0Var2.f36988e = function04;
                            ry0Var2.f36989i = function022;
                            ry0Var2.f36990v = (Function0) obj42;
                            ry0Var2.f36985A = function032;
                            ry0Var2.f36986B = zt5Var32;
                            VarHandle.storeStoreFence();
                            xz5.m21081a(m21176a2, topRoundedShape2, j2, 0L, 0.0f, 0.0f, null, i13.m12497E(-182695414, ry0Var2, gp0Var2), gp0Var2, 12583296, 120);
                            if (z2) {
                            }
                            gp0Var.m11854q(z3);
                        }
                    }
                    z = true;
                    if (i < ((ys2) xa3Var.f42202d.getValue()).mo2251a() - 1) {
                    }
                    z2 = true;
                    ek5 topRoundedShape22 = (z || !z2) ? z ? ThemeKt.getTopRoundedShape() : z2 ? ThemeKt.getBottomRoundedShape() : np3.f32564O : ThemeKt.getDefaultLargeRoundedCornerShape();
                    entity = ((HomeListItem.Transcript) homeListItem).getEntity();
                    m11832f = gp0Var2.m11832f(entity.getId()) | gp0Var2.m11832f(entity.getTranscriptionText());
                    Object m11815Q222 = gp0Var2.m11815Q();
                    Object obj52 = m11815Q222;
                    if (!m11832f) {
                    }
                    le2 le2Var222 = new le2(z5);
                    le2Var222.f30159v = entity;
                    le2Var222.f30158i = homeViewModel;
                    le2Var222.f30157e = context;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(le2Var222);
                    obj52 = le2Var222;
                    Function0 function042 = (Function0) obj52;
                    m11832f2 = gp0Var2.m11832f(entity.getId());
                    Object m11815Q322 = gp0Var2.m11815Q();
                    Object obj222 = m11815Q322;
                    if (!m11832f2) {
                    }
                    qe2 qe2Var32 = new qe2(z5);
                    qe2Var32.f35455e = entity;
                    qe2Var32.f35456i = zt5Var;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(qe2Var32);
                    obj222 = qe2Var32;
                    Function0 function0222 = (Function0) obj222;
                    m11832f3 = gp0Var2.m11832f(entity.getId());
                    Object m11815Q422 = gp0Var2.m11815Q();
                    Object obj322 = m11815Q422;
                    if (!m11832f3) {
                    }
                    qe2 qe2Var222 = new qe2(i4);
                    qe2Var222.f35455e = entity;
                    qe2Var222.f35456i = zt5Var2;
                    VarHandle.storeStoreFence();
                    t81 m983e22 = AbstractC0302h.m983e(qe2Var222);
                    gp0Var2.m11851o0(m983e22);
                    obj322 = m983e22;
                    zt5 zt5Var322 = (zt5) obj322;
                    m11832f4 = gp0Var2.m11832f(entity.getId()) | gp0Var2.m11832f(entity.getAudioFileName());
                    m11815Q = gp0Var2.m11815Q();
                    if (!m11832f4) {
                    }
                    audioFileName = entity.getAudioFileName();
                    if (audioFileName != null) {
                    }
                    le2Var = null;
                    gp0Var2.m11851o0(le2Var);
                    m11815Q = le2Var;
                    Function0 function0322 = (Function0) m11815Q;
                    m11832f5 = gp0Var2.m11832f(entity.getId());
                    Object m11815Q522 = gp0Var2.m11815Q();
                    Object obj422 = m11815Q522;
                    if (!m11832f5) {
                    }
                    p02 p02Var22 = new p02(i4);
                    p02Var22.f34144e = homeViewModel;
                    p02Var22.f34145i = entity;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(p02Var22);
                    obj422 = p02Var22;
                    av3 m21176a22 = y73.m21176a(y73Var, AbstractC0119b.m626e(xu3Var, 1.0f), null, 7);
                    long j22 = wk0.f41513f;
                    ry0 ry0Var22 = new ry0(i4);
                    ry0Var22.f36991w = entity;
                    ry0Var22.f36988e = function042;
                    ry0Var22.f36989i = function0222;
                    ry0Var22.f36990v = (Function0) obj422;
                    ry0Var22.f36985A = function0322;
                    ry0Var22.f36986B = zt5Var322;
                    VarHandle.storeStoreFence();
                    xz5.m21081a(m21176a22, topRoundedShape22, j22, 0L, 0.0f, 0.0f, null, i13.m12497E(-182695414, ry0Var22, gp0Var2), gp0Var2, 12583296, 120);
                    if (z2) {
                    }
                    gp0Var.m11854q(z3);
                }
            }
            ts3.m19568i(ud4Var.m19792e(), sx2.m19189u(i, "Index: ", ", Size: "));
            return null;
        }
        gp0Var2.m11820Y();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$67$0$5$1$0(TranscriptionHistoryEntity transcriptionHistoryEntity, HomeViewModel homeViewModel, Context context) {
        String transcriptionText = transcriptionHistoryEntity.getTranscriptionText();
        if (transcriptionText != null) {
            homeViewModel.copyTranscriptText(transcriptionText, context);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$67$0$5$2$0(TranscriptionHistoryEntity transcriptionHistoryEntity, zt5 zt5Var) {
        HomeScreen$lambda$23(zt5Var).invoke(transcriptionHistoryEntity.getId());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean HomeScreen$lambda$67$0$5$3$0(TranscriptionHistoryEntity transcriptionHistoryEntity, zt5 zt5Var) {
        return HomeScreen$lambda$59(zt5Var).contains(transcriptionHistoryEntity.getId());
    }

    private static final boolean HomeScreen$lambda$67$0$5$4(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$67$0$5$5$0(Context context, HomeViewModel homeViewModel, TranscriptionHistoryEntity transcriptionHistoryEntity) {
        Toast.makeText(context, "Retrying transcript…", 0).show();
        homeViewModel.retryTranscription(transcriptionHistoryEntity);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$67$0$5$6$0(HomeViewModel homeViewModel, TranscriptionHistoryEntity transcriptionHistoryEntity) {
        homeViewModel.deleteTranscription(transcriptionHistoryEntity.getId());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$67$0$5$7(TranscriptionHistoryEntity transcriptionHistoryEntity, Function0 function0, Function0 function02, Function0 function03, Function0 function04, zt5 zt5Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            TranscriptLogCardKt.TranscriptLogCard(null, transcriptionHistoryEntity, function0, function02, function03, function04, HomeScreen$lambda$67$0$5$4(zt5Var), gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$68(av3 av3Var, HomeViewModel homeViewModel, Flow flow, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z, Function0 function05, Function1 function1, Function0 function06, Function0 function07, int i, int i2, int i3, yo0 yo0Var, int i4) {
        HomeScreen(av3Var, homeViewModel, flow, function0, function02, function03, function04, z, function05, function1, function06, function07, yo0Var, ec4.m9957S(i | 1), ec4.m9957S(i2), i3);
        return Unit.f27308a;
    }

    private static final HomeSummaryState HomeScreen$lambda$7(zt5 zt5Var) {
        return (HomeSummaryState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ActionCard> HomeScreen$lambda$8(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    private static final boolean HomeScreen$lambda$9(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    public static final void HomeScreenEmptyStatePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1252051017);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            av3 m17272q = nx3.m17272q(AbstractC0119b.f2069c, ColorKt.getNeutral100(), np3.f32564O);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(m17272q, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18209S);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            float m22710getLargeD9Ej5fM = dpSize.m22710getLargeD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, m22710getLargeD9Ej5fM));
            InsightsCardPagerKt.InsightsCardPager(null, new HomeSummaryState(0, null, 0, null, 0, null, 0, null, false, false, 767, null), C3246b.m14801j(InsightPagerItem.TotalProgress.INSTANCE, InsightPagerItem.Weeks.INSTANCE, InsightPagerItem.Apps.INSTANCE, InsightPagerItem.WPM.INSTANCE), gp0Var, (InsightPagerItem.$stable << 6) | (HomeSummaryState.$stable << 3) | 384, 1);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
            h76.m12055d("It's quiet here", qa7.m18211U(AbstractC0119b.m626e(xu3Var, 1.0f), 0.0f, dpSize.m22718getXxxLargeD9Ej5fM(), 0.0f, 0.0f, 13), ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getWordCountNumberStyle(), gp0Var, 6, 0, 130040);
            gp0Var = gp0Var;
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(25);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreenEmptyStatePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        HomeScreenEmptyStatePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final zt5 rememberAccessibilityHealth(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
        ec3 ec3Var = (ec3) gp0Var.m11840j(oh3.f33445a);
        Object value = AccessibilityHealthState.INSTANCE.getHealth().getValue();
        boolean m11836h = gp0Var.m11836h(ec3Var) | gp0Var.m11836h(context);
        Object m11815Q = gp0Var.m11815Q();
        if (m11836h || m11815Q == xo0.f42596a) {
            m11815Q = new HomeScreenKt$rememberAccessibilityHealth$1$1(ec3Var, context, null);
            gp0Var.m11851o0(m11815Q);
        }
        return AbstractC0302h.m987i(value, ec3Var, (Function2) m11815Q, gp0Var, 0);
    }

    private static final zt5 rememberAccessibilityPermissionState(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
        ec3 ec3Var = (ec3) gp0Var.m11840j(oh3.f33445a);
        Boolean valueOf = Boolean.valueOf(ContextExtensionKt.isAccessibilityServiceEnabled(context));
        boolean m11836h = gp0Var.m11836h(ec3Var) | gp0Var.m11836h(context);
        Object m11815Q = gp0Var.m11815Q();
        if (m11836h || m11815Q == xo0.f42596a) {
            m11815Q = new HomeScreenKt$rememberAccessibilityPermissionState$1$1(ec3Var, context, null);
            gp0Var.m11851o0(m11815Q);
        }
        return AbstractC0302h.m987i(valueOf, ec3Var, (Function2) m11815Q, gp0Var, 0);
    }

    private static final zt5 rememberAudioPermissionState(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11831e0(776325808);
        Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
        ec3 ec3Var = (ec3) gp0Var.m11840j(oh3.f33445a);
        gp0Var.m11831e0(-876487886);
        gp0Var.m11854q(false);
        Boolean valueOf = Boolean.valueOf(ContextExtensionKt.hasMicPermission(context));
        boolean m11836h = gp0Var.m11836h(ec3Var) | gp0Var.m11836h(context);
        Object m11815Q = gp0Var.m11815Q();
        if (m11836h || m11815Q == xo0.f42596a) {
            m11815Q = new HomeScreenKt$rememberAudioPermissionState$2$1(ec3Var, context, null);
            gp0Var.m11851o0(m11815Q);
        }
        uy3 m987i = AbstractC0302h.m987i(valueOf, ec3Var, (Function2) m11815Q, gp0Var, 0);
        gp0Var.m11854q(false);
        return m987i;
    }

    private static final zt5 rememberOverlayPermissionState(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
        ec3 ec3Var = (ec3) gp0Var.m11840j(oh3.f33445a);
        Boolean valueOf = Boolean.valueOf(Settings.canDrawOverlays(context));
        boolean m11836h = gp0Var.m11836h(ec3Var) | gp0Var.m11836h(context);
        Object m11815Q = gp0Var.m11815Q();
        if (m11836h || m11815Q == xo0.f42596a) {
            m11815Q = new HomeScreenKt$rememberOverlayPermissionState$1$1(ec3Var, context, null);
            gp0Var.m11851o0(m11815Q);
        }
        return AbstractC0302h.m987i(valueOf, ec3Var, (Function2) m11815Q, gp0Var, 0);
    }

    private static final zt5 rememberServiceRunningState(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        ec3 ec3Var = (ec3) gp0Var.m11840j(oh3.f33445a);
        Object value = ServiceStateHolder.INSTANCE.isRunning().getValue();
        boolean m11836h = gp0Var.m11836h(ec3Var);
        Object m11815Q = gp0Var.m11815Q();
        if (m11836h || m11815Q == xo0.f42596a) {
            m11815Q = new HomeScreenKt$rememberServiceRunningState$1$1(ec3Var, null);
            gp0Var.m11851o0(m11815Q);
        }
        return AbstractC0302h.m987i(value, ec3Var, (Function2) m11815Q, gp0Var, 0);
    }

    private static final zt5 rememberSnoozeState(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        ec3 ec3Var = (ec3) gp0Var.m11840j(oh3.f33445a);
        Object value = SnoozeStateHolder.INSTANCE.isSnoozed().getValue();
        boolean m11836h = gp0Var.m11836h(ec3Var);
        Object m11815Q = gp0Var.m11815Q();
        if (m11836h || m11815Q == xo0.f42596a) {
            m11815Q = new HomeScreenKt$rememberSnoozeState$1$1(ec3Var, null);
            gp0Var.m11851o0(m11815Q);
        }
        return AbstractC0302h.m987i(value, ec3Var, (Function2) m11815Q, gp0Var, 0);
    }

    private static final <I> void safeLaunch(AbstractC3388l8 abstractC3388l8, I i) {
        try {
            abstractC3388l8.mo11991a(i);
        } catch (IllegalStateException e) {
            FlowLoggerKt.loge("HomeScreen", "ActivityResultLauncher.launch() failed – lifecycle not active", (Throwable) e);
        }
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeSummaryState.java =====
package com.wispr.p010ui.home;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.sx2;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003Jm\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0014\u0010'\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001bÊ\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0002¨\u0006+"}, m14736d2 = {"Lcom/wispr/ui/home/HomeSummaryState;", "", "totalWords", "", "milestoneText", "", "weekStreak", "weeksTagline", "appCount", "appsTagline", "wordsPerMinute", "wpmTagline", "isLoading", "", "isError", "<init>", "(ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;ZZ)V", "getTotalWords", "()I", "getMilestoneText", "()Ljava/lang/String;", "getWeekStreak", "getWeeksTagline", "getAppCount", "getAppsTagline", "getWordsPerMinute", "getWpmTagline", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class HomeSummaryState {
    public static final int $stable = 0;
    private final int appCount;
    private final String appsTagline;
    private final boolean isError;
    private final boolean isLoading;
    private final String milestoneText;
    private final int totalWords;
    private final int weekStreak;
    private final String weeksTagline;
    private final int wordsPerMinute;
    private final String wpmTagline;

    public /* synthetic */ HomeSummaryState(int i, String str, int i2, String str2, int i3, String str3, int i4, String str4, boolean z, boolean z2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? "Start dictating to track your progress." : str, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? "" : str2, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? "" : str3, (i5 & 64) != 0 ? 0 : i4, (i5 & 128) != 0 ? "" : str4, (i5 & y13.f42929j) != 0 ? true : z, (i5 & 512) != 0 ? false : z2);
    }

    public static /* synthetic */ HomeSummaryState copy$default(HomeSummaryState homeSummaryState, int i, String str, int i2, String str2, int i3, String str3, int i4, String str4, boolean z, boolean z2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = homeSummaryState.totalWords;
        }
        if ((i5 & 2) != 0) {
            str = homeSummaryState.milestoneText;
        }
        if ((i5 & 4) != 0) {
            i2 = homeSummaryState.weekStreak;
        }
        if ((i5 & 8) != 0) {
            str2 = homeSummaryState.weeksTagline;
        }
        if ((i5 & 16) != 0) {
            i3 = homeSummaryState.appCount;
        }
        if ((i5 & 32) != 0) {
            str3 = homeSummaryState.appsTagline;
        }
        if ((i5 & 64) != 0) {
            i4 = homeSummaryState.wordsPerMinute;
        }
        if ((i5 & 128) != 0) {
            str4 = homeSummaryState.wpmTagline;
        }
        if ((i5 & y13.f42929j) != 0) {
            z = homeSummaryState.isLoading;
        }
        if ((i5 & 512) != 0) {
            z2 = homeSummaryState.isError;
        }
        boolean z3 = z;
        boolean z4 = z2;
        int i6 = i4;
        String str5 = str4;
        int i7 = i3;
        String str6 = str3;
        return homeSummaryState.copy(i, str, i2, str2, i7, str6, i6, str5, z3, z4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotalWords() {
        return this.totalWords;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMilestoneText() {
        return this.milestoneText;
    }

    /* renamed from: component3, reason: from getter */
    public final int getWeekStreak() {
        return this.weekStreak;
    }

    /* renamed from: component4, reason: from getter */
    public final String getWeeksTagline() {
        return this.weeksTagline;
    }

    /* renamed from: component5, reason: from getter */
    public final int getAppCount() {
        return this.appCount;
    }

    /* renamed from: component6, reason: from getter */
    public final String getAppsTagline() {
        return this.appsTagline;
    }

    /* renamed from: component7, reason: from getter */
    public final int getWordsPerMinute() {
        return this.wordsPerMinute;
    }

    /* renamed from: component8, reason: from getter */
    public final String getWpmTagline() {
        return this.wpmTagline;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public final HomeSummaryState copy(int totalWords, String milestoneText, int weekStreak, String weeksTagline, int appCount, String appsTagline, int wordsPerMinute, String wpmTagline, boolean isLoading, boolean isError) {
        milestoneText.getClass();
        weeksTagline.getClass();
        appsTagline.getClass();
        wpmTagline.getClass();
        return new HomeSummaryState(totalWords, milestoneText, weekStreak, weeksTagline, appCount, appsTagline, wordsPerMinute, wpmTagline, isLoading, isError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeSummaryState)) {
            return false;
        }
        HomeSummaryState homeSummaryState = (HomeSummaryState) other;
        return this.totalWords == homeSummaryState.totalWords && Intrinsics.m14858c(this.milestoneText, homeSummaryState.milestoneText) && this.weekStreak == homeSummaryState.weekStreak && Intrinsics.m14858c(this.weeksTagline, homeSummaryState.weeksTagline) && this.appCount == homeSummaryState.appCount && Intrinsics.m14858c(this.appsTagline, homeSummaryState.appsTagline) && this.wordsPerMinute == homeSummaryState.wordsPerMinute && Intrinsics.m14858c(this.wpmTagline, homeSummaryState.wpmTagline) && this.isLoading == homeSummaryState.isLoading && this.isError == homeSummaryState.isError;
    }

    public final int getAppCount() {
        return this.appCount;
    }

    public final String getAppsTagline() {
        return this.appsTagline;
    }

    public final String getMilestoneText() {
        return this.milestoneText;
    }

    public final int getTotalWords() {
        return this.totalWords;
    }

    public final int getWeekStreak() {
        return this.weekStreak;
    }

    public final String getWeeksTagline() {
        return this.weeksTagline;
    }

    public final int getWordsPerMinute() {
        return this.wordsPerMinute;
    }

    public final String getWpmTagline() {
        return this.wpmTagline;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isError) + xp5.m20973e(xp5.m20974f(sx2.m19169a(this.wordsPerMinute, xp5.m20974f(sx2.m19169a(this.appCount, xp5.m20974f(sx2.m19169a(this.weekStreak, xp5.m20974f(Integer.hashCode(this.totalWords) * 31, this.milestoneText, 31), 31), this.weeksTagline, 31), 31), this.appsTagline, 31), 31), this.wpmTagline, 31), 31, this.isLoading);
    }

    public final boolean isError() {
        return this.isError;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        int i = this.totalWords;
        String str = this.milestoneText;
        int i2 = this.weekStreak;
        String str2 = this.weeksTagline;
        int i3 = this.appCount;
        String str3 = this.appsTagline;
        int i4 = this.wordsPerMinute;
        String str4 = this.wpmTagline;
        boolean z = this.isLoading;
        boolean z2 = this.isError;
        StringBuilder sb = new StringBuilder("HomeSummaryState(totalWords=");
        sb.append(i);
        sb.append(", milestoneText=");
        sb.append(str);
        sb.append(", weekStreak=");
        sx2.m19165A(i2, ", weeksTagline=", str2, ", appCount=", sb);
        sx2.m19165A(i3, ", appsTagline=", str3, ", wordsPerMinute=", sb);
        sx2.m19165A(i4, ", wpmTagline=", str4, ", isLoading=", sb);
        sb.append(z);
        sb.append(", isError=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    public HomeSummaryState(int i, String str, int i2, String str2, int i3, String str3, int i4, String str4, boolean z, boolean z2) {
        AbstractC2387g.m11504z(str, str2, str3, str4);
        this.totalWords = i;
        this.milestoneText = str;
        this.weekStreak = i2;
        this.weeksTagline = str2;
        this.appCount = i3;
        this.appsTagline = str3;
        this.wordsPerMinute = i4;
        this.wpmTagline = str4;
        this.isLoading = z;
        this.isError = z2;
    }

    public HomeSummaryState() {
        this(0, null, 0, null, 0, null, 0, null, false, false, 1023, null);
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$2$invokeSuspend$$inlined$filter$1.java =====
package com.wispr.p010ui.home;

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
public final class HomeViewModel$2$invokeSuspend$$inlined$filter$1 implements Flow<Boolean> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$2$invokeSuspend$$inlined$filter$1", m19201f = "HomeViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$2$invokeSuspend$$inlined$filter$1$1 */
    public static final class C20371 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20371(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel$2$invokeSuspend$$inlined$filter$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.home.HomeViewModel$2$invokeSuspend$$inlined$filter$1$2 */
    public static final class C20382<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$2$invokeSuspend$$inlined$filter$1$2", m19201f = "HomeViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.home.HomeViewModel$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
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
                return C20382.this.emit(null, this);
            }
        }

        public C20382(FlowCollector flowCollector) {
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
                        if (((Boolean) obj).booleanValue()) {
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

    public HomeViewModel$2$invokeSuspend$$inlined$filter$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C20371 c20371;
        int i;
        if (nv0Var instanceof C20371) {
            c20371 = (C20371) nv0Var;
            int i2 = c20371.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20371.label = i2 - Integer.MIN_VALUE;
                Object obj = c20371.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c20371.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C20382 c20382 = new C20382(flowCollector);
                    c20371.L$0 = null;
                    c20371.L$1 = null;
                    c20371.L$2 = null;
                    c20371.label = 1;
                    if (flow.collect(c20382, c20371) == coroutineSingletons) {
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
        c20371 = new C20371(nv0Var);
        Object obj2 = c20371.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c20371.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$2$invokeSuspend$$inlined$map$1.java =====
package com.wispr.p010ui.home;

import java.util.Set;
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
public final class HomeViewModel$2$invokeSuspend$$inlined$map$1 implements Flow<Boolean> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$2$invokeSuspend$$inlined$map$1", m19201f = "HomeViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$2$invokeSuspend$$inlined$map$1$1 */
    public static final class C20391 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20391(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel$2$invokeSuspend$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.home.HomeViewModel$2$invokeSuspend$$inlined$map$1$2 */
    public static final class C20402<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$2$invokeSuspend$$inlined$map$1$2", m19201f = "HomeViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.home.HomeViewModel$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                return C20402.this.emit(null, this);
            }
        }

        public C20402(FlowCollector flowCollector) {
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
                        Boolean valueOf = Boolean.valueOf(!((Set) obj).isEmpty());
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(valueOf, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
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

    public HomeViewModel$2$invokeSuspend$$inlined$map$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C20391 c20391;
        int i;
        if (nv0Var instanceof C20391) {
            c20391 = (C20391) nv0Var;
            int i2 = c20391.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20391.label = i2 - Integer.MIN_VALUE;
                Object obj = c20391.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c20391.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C20402 c20402 = new C20402(flowCollector);
                    c20391.L$0 = null;
                    c20391.L$1 = null;
                    c20391.L$2 = null;
                    c20391.label = 1;
                    if (flow.collect(c20402, c20391) == coroutineSingletons) {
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
        c20391 = new C20391(nv0Var);
        Object obj2 = c20391.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c20391.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$3$invokeSuspend$$inlined$filter$1.java =====
package com.wispr.p010ui.home;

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
public final class HomeViewModel$3$invokeSuspend$$inlined$filter$1 implements Flow<Boolean> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$3$invokeSuspend$$inlined$filter$1", m19201f = "HomeViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$3$invokeSuspend$$inlined$filter$1$1 */
    public static final class C20411 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20411(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel$3$invokeSuspend$$inlined$filter$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.home.HomeViewModel$3$invokeSuspend$$inlined$filter$1$2 */
    public static final class C20422<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$3$invokeSuspend$$inlined$filter$1$2", m19201f = "HomeViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.home.HomeViewModel$3$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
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
                return C20422.this.emit(null, this);
            }
        }

        public C20422(FlowCollector flowCollector) {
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
                        if (((Boolean) obj).booleanValue()) {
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

    public HomeViewModel$3$invokeSuspend$$inlined$filter$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C20411 c20411;
        int i;
        if (nv0Var instanceof C20411) {
            c20411 = (C20411) nv0Var;
            int i2 = c20411.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20411.label = i2 - Integer.MIN_VALUE;
                Object obj = c20411.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c20411.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C20422 c20422 = new C20422(flowCollector);
                    c20411.L$0 = null;
                    c20411.L$1 = null;
                    c20411.L$2 = null;
                    c20411.label = 1;
                    if (flow.collect(c20422, c20411) == coroutineSingletons) {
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
        c20411 = new C20411(nv0Var);
        Object obj2 = c20411.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c20411.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$4$invokeSuspend$$inlined$filter$1.java =====
package com.wispr.p010ui.home;

import com.wispr.data.flowbar.AccessibilityHealth;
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
public final class HomeViewModel$4$invokeSuspend$$inlined$filter$1 implements Flow<AccessibilityHealth> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$4$invokeSuspend$$inlined$filter$1", m19201f = "HomeViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$4$invokeSuspend$$inlined$filter$1$1 */
    public static final class C20431 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20431(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel$4$invokeSuspend$$inlined$filter$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.home.HomeViewModel$4$invokeSuspend$$inlined$filter$1$2 */
    public static final class C20442<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$4$invokeSuspend$$inlined$filter$1$2", m19201f = "HomeViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.home.HomeViewModel$4$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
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
                return C20442.this.emit(null, this);
            }
        }

        public C20442(FlowCollector flowCollector) {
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
                        if (((AccessibilityHealth) obj) != AccessibilityHealth.ServiceUnresponsive) {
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

    public HomeViewModel$4$invokeSuspend$$inlined$filter$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C20431 c20431;
        int i;
        if (nv0Var instanceof C20431) {
            c20431 = (C20431) nv0Var;
            int i2 = c20431.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20431.label = i2 - Integer.MIN_VALUE;
                Object obj = c20431.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c20431.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C20442 c20442 = new C20442(flowCollector);
                    c20431.L$0 = null;
                    c20431.L$1 = null;
                    c20431.L$2 = null;
                    c20431.label = 1;
                    if (flow.collect(c20442, c20431) == coroutineSingletons) {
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
        c20431 = new C20431(nv0Var);
        Object obj2 = c20431.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c20431.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$5$invokeSuspend$$inlined$filter$1.java =====
package com.wispr.p010ui.home;

import com.wispr.payment.wordlimit.WordLimitState;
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
public final class HomeViewModel$5$invokeSuspend$$inlined$filter$1 implements Flow<WordLimitState> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$5$invokeSuspend$$inlined$filter$1", m19201f = "HomeViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$5$invokeSuspend$$inlined$filter$1$1 */
    public static final class C20451 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20451(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel$5$invokeSuspend$$inlined$filter$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.home.HomeViewModel$5$invokeSuspend$$inlined$filter$1$2 */
    public static final class C20462<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$5$invokeSuspend$$inlined$filter$1$2", m19201f = "HomeViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.home.HomeViewModel$5$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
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
                return C20462.this.emit(null, this);
            }
        }

        public C20462(FlowCollector flowCollector) {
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
                        WordLimitState wordLimitState = (WordLimitState) obj;
                        if ((wordLimitState instanceof WordLimitState.None) || (wordLimitState instanceof WordLimitState.Unknown)) {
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

    public HomeViewModel$5$invokeSuspend$$inlined$filter$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C20451 c20451;
        int i;
        if (nv0Var instanceof C20451) {
            c20451 = (C20451) nv0Var;
            int i2 = c20451.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20451.label = i2 - Integer.MIN_VALUE;
                Object obj = c20451.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c20451.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C20462 c20462 = new C20462(flowCollector);
                    c20451.L$0 = null;
                    c20451.L$1 = null;
                    c20451.L$2 = null;
                    c20451.label = 1;
                    if (flow.collect(c20462, c20451) == coroutineSingletons) {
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
        c20451 = new C20451(nv0Var);
        Object obj2 = c20451.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c20451.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$deleteTranscription$1.java =====
package com.wispr.p010ui.home;

import com.wispr.transcription.TranscribeRepository;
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
@sz0(m19200c = "com.wispr.ui.home.HomeViewModel$deleteTranscription$1", m19201f = "HomeViewModel.kt", m19202l = {725}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeViewModel$deleteTranscription$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14296d;

    /* renamed from: e */
    public final /* synthetic */ HomeViewModel f14297e;

    /* renamed from: i */
    public final /* synthetic */ String f14298i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$deleteTranscription$1(HomeViewModel homeViewModel, String str, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14297e = homeViewModel;
        this.f14298i = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HomeViewModel$deleteTranscription$1(this.f14297e, this.f14298i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeViewModel$deleteTranscription$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14296d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            TranscribeRepository transcribeRepository = this.f14297e.transcribeRepository;
            this.f14296d = 1;
            if (transcribeRepository.deleteTranscription(this.f14298i, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$onSubmitFeedback$1.java =====
package com.wispr.p010ui.home;

import com.wispr.shared.SharedBuildConfig;
import com.wispr.support.repository.SupportRepository;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeViewModel$onSubmitFeedback$1", m19201f = "HomeViewModel.kt", m19202l = {427}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeViewModel$onSubmitFeedback$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14299d;

    /* renamed from: e */
    public /* synthetic */ Object f14300e;

    /* renamed from: i */
    public final /* synthetic */ HomeViewModel f14301i;

    /* renamed from: v */
    public final /* synthetic */ String f14302v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$onSubmitFeedback$1(HomeViewModel homeViewModel, String str, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14301i = homeViewModel;
        this.f14302v = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        HomeViewModel$onSubmitFeedback$1 homeViewModel$onSubmitFeedback$1 = new HomeViewModel$onSubmitFeedback$1(this.f14301i, this.f14302v, nv0Var);
        homeViewModel$onSubmitFeedback$1.f14300e = obj;
        return homeViewModel$onSubmitFeedback$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeViewModel$onSubmitFeedback$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow mutableSharedFlow;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        SupportRepository supportRepository;
        Object reportIssue$default;
        MutableSharedFlow mutableSharedFlow2;
        CoroutineScope coroutineScope = (CoroutineScope) this.f14300e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14299d;
        HomeViewModel homeViewModel = this.f14301i;
        try {
            try {
                if (i == 0) {
                    AbstractC3244b.m14748b(obj);
                    mutableStateFlow2 = homeViewModel._isSendingFeedback;
                    mutableStateFlow2.setValue(Boolean.TRUE);
                    supportRepository = homeViewModel.supportRepository;
                    String str = this.f14302v;
                    String versionName = SharedBuildConfig.INSTANCE.getVersionName();
                    this.f14300e = coroutineScope;
                    this.f14299d = 1;
                    reportIssue$default = SupportRepository.reportIssue$default(supportRepository, "Review Nudge Feedback", str, null, null, versionName, this, 12, null);
                    if (reportIssue$default == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    reportIssue$default = obj;
                }
                boolean booleanValue = ((Boolean) reportIssue$default).booleanValue();
                mutableSharedFlow2 = homeViewModel._userMessage;
                mutableSharedFlow2.mo15489b(booleanValue ? "Feedback sent. Thank you!" : "Failed to send feedback. Please try again.");
                if (booleanValue) {
                    homeViewModel.dismissReviewNudge();
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Failed to submit review feedback", (Throwable) e2);
                mutableSharedFlow = homeViewModel._userMessage;
                mutableSharedFlow.mo15489b("Failed to send feedback. Please try again.");
            }
            return Unit.f27308a;
        } finally {
            mutableStateFlow = homeViewModel._isSendingFeedback;
            mutableStateFlow.setValue(Boolean.FALSE);
        }
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$pagedTranscripts$2$1.java =====
package com.wispr.p010ui.home;

import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.p010ui.home.HomeListItem;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/ui/home/HomeListItem;", "entity", "Lcom/wispr/data/transcription/TranscriptionHistoryEntity;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeViewModel$pagedTranscripts$2$1", m19201f = "HomeViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeViewModel$pagedTranscripts$2$1 extends SuspendLambda implements Function2<TranscriptionHistoryEntity, nv0<? super HomeListItem>, Object> {

    /* renamed from: d */
    public /* synthetic */ Object f14303d;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        HomeViewModel$pagedTranscripts$2$1 homeViewModel$pagedTranscripts$2$1 = new HomeViewModel$pagedTranscripts$2$1(2, nv0Var);
        homeViewModel$pagedTranscripts$2$1.f14303d = obj;
        return homeViewModel$pagedTranscripts$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeViewModel$pagedTranscripts$2$1) create((TranscriptionHistoryEntity) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TranscriptionHistoryEntity transcriptionHistoryEntity = (TranscriptionHistoryEntity) this.f14303d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        return new HomeListItem.Transcript(transcriptionHistoryEntity);
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$pagedTranscripts$3$1.java =====
package com.wispr.p010ui.home;

import com.wispr.p010ui.home.HomeListItem;
import java.time.LocalDate;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/ui/home/HomeListItem;", "before", "after"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeViewModel$pagedTranscripts$3$1", m19201f = "HomeViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeViewModel$pagedTranscripts$3$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public /* synthetic */ HomeListItem f14304d;

    /* renamed from: e */
    public /* synthetic */ HomeListItem f14305e;

    /* renamed from: i */
    public final /* synthetic */ HomeViewModel f14306i;

    /* renamed from: v */
    public final /* synthetic */ LocalDate f14307v;

    /* renamed from: w */
    public final /* synthetic */ LocalDate f14308w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$pagedTranscripts$3$1(HomeViewModel homeViewModel, LocalDate localDate, LocalDate localDate2, nv0 nv0Var) {
        super(3, nv0Var);
        this.f14306i = homeViewModel;
        this.f14307v = localDate;
        this.f14308w = localDate2;
    }

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LocalDate localDate = this.f14307v;
        LocalDate localDate2 = this.f14308w;
        HomeViewModel$pagedTranscripts$3$1 homeViewModel$pagedTranscripts$3$1 = new HomeViewModel$pagedTranscripts$3$1(this.f14306i, localDate, localDate2, (nv0) obj3);
        homeViewModel$pagedTranscripts$3$1.f14304d = (HomeListItem) obj;
        homeViewModel$pagedTranscripts$3$1.f14305e = (HomeListItem) obj2;
        return homeViewModel$pagedTranscripts$3$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String labelForDate;
        HomeListItem homeListItem = this.f14304d;
        HomeListItem homeListItem2 = this.f14305e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        HomeListItem.Transcript transcript = homeListItem2 instanceof HomeListItem.Transcript ? (HomeListItem.Transcript) homeListItem2 : null;
        HomeViewModel homeViewModel = this.f14306i;
        LocalDate dateForEntity = transcript != null ? homeViewModel.dateForEntity(transcript.getEntity()) : null;
        HomeListItem.Transcript transcript2 = homeListItem instanceof HomeListItem.Transcript ? (HomeListItem.Transcript) homeListItem : null;
        LocalDate dateForEntity2 = transcript2 != null ? homeViewModel.dateForEntity(transcript2.getEntity()) : null;
        if (dateForEntity == null || dateForEntity.equals(dateForEntity2)) {
            return null;
        }
        LocalDate localDate = this.f14308w;
        localDate.getClass();
        labelForDate = homeViewModel.labelForDate(dateForEntity, this.f14307v, localDate);
        String localDate2 = dateForEntity.toString();
        localDate2.getClass();
        return new HomeListItem.DayHeader(labelForDate, localDate2);
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$retryTranscription$1.java =====
package com.wispr.p010ui.home;

import com.wispr.data.transcription.ServerTranscriptionStats;
import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.p010ui.home.HistoryRetryDecision;
import com.wispr.transcription.FileTranscribeTelemetry;
import com.wispr.transcription.TranscribeInteractor;
import com.wispr.transcription.TranscribeRepository;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.io.File;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import p000.f35;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeViewModel$retryTranscription$1", m19201f = "HomeViewModel.kt", m19202l = {689, 696}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeViewModel$retryTranscription$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14309d;

    /* renamed from: e */
    public /* synthetic */ Object f14310e;

    /* renamed from: i */
    public final /* synthetic */ TranscriptionHistoryEntity f14311i;

    /* renamed from: v */
    public final /* synthetic */ HomeViewModel f14312v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$retryTranscription$1(TranscriptionHistoryEntity transcriptionHistoryEntity, HomeViewModel homeViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14311i = transcriptionHistoryEntity;
        this.f14312v = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        HomeViewModel$retryTranscription$1 homeViewModel$retryTranscription$1 = new HomeViewModel$retryTranscription$1(this.f14311i, this.f14312v, nv0Var);
        homeViewModel$retryTranscription$1.f14310e = obj;
        return homeViewModel$retryTranscription$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeViewModel$retryTranscription$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x015e, code lost:
    
        if (r0.updateTranscriptionResult(r1, r2, r3, r4, r7, r6, r7, r8, r9, r20) == r12) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r11v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        InFlightRetries inFlightRetries;
        Object obj2;
        MutableSharedFlow mutableSharedFlow;
        MutableSharedFlow mutableSharedFlow2;
        Unit unit;
        TranscribeInteractor transcribeInteractor;
        String str2;
        Object transcribeFile$default;
        MutableSharedFlow mutableSharedFlow3;
        MutableSharedFlow mutableSharedFlow4;
        ?? r11 = (CoroutineScope) this.f14310e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14309d;
        HomeViewModel homeViewModel = this.f14312v;
        TranscriptionHistoryEntity transcriptionHistoryEntity = this.f14311i;
        try {
            try {
                try {
                } finally {
                    inFlightRetries = homeViewModel.inFlightRetries;
                    inFlightRetries.release(transcriptionHistoryEntity.getId());
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            str = "Retry failed for ";
        }
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            String audioFileName = transcriptionHistoryEntity.getAudioFileName();
            if (audioFileName == null || StringsKt.m15169N(audioFileName)) {
                FlowLoggerKt.loge$default(KotlinExtensionKt.tag(r11), "Cannot retry " + transcriptionHistoryEntity.getId() + ": no audio file", (Throwable) null, 4, (Object) null);
                mutableSharedFlow2 = homeViewModel._userMessage;
                mutableSharedFlow2.mo15489b("Retry failed. Audio file missing.");
                unit = Unit.f27308a;
            } else {
                try {
                    File file = new File(audioFileName);
                    if (file.exists()) {
                        transcribeInteractor = homeViewModel.transcribeInteractor;
                        Long l = new Long(TranscribeInteractor.RETRY_HTTP_BUDGET_MS);
                        this.f14310e = r11;
                        this.f14309d = 1;
                        str2 = "Retry failed for ";
                        try {
                            transcribeFile$default = TranscribeInteractor.transcribeFile$default(transcribeInteractor, file, FileTranscribeTelemetry.Surface.HISTORY_RETRY, null, l, this, 4, null);
                            if (transcribeFile$default == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            str = str2;
                            obj2 = r11;
                            r11 = 0;
                            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(obj2), str + transcriptionHistoryEntity.getId() + " type=" + f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName(), (Throwable) r11, 4, (Object) r11);
                            mutableSharedFlow = homeViewModel._userMessage;
                            mutableSharedFlow.mo15489b(RetryFailureMessage.GENERIC.getText());
                            return Unit.f27308a;
                        }
                    } else {
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(r11), "Cannot retry " + transcriptionHistoryEntity.getId() + ": file not found", (Throwable) null, 4, (Object) null);
                        mutableSharedFlow3 = homeViewModel._userMessage;
                        mutableSharedFlow3.mo15489b("Retry failed. Audio file not found.");
                        unit = Unit.f27308a;
                    }
                } catch (Exception e4) {
                    e = e4;
                    str = "Retry failed for ";
                }
            }
            return unit;
        }
        if (i != 1) {
            if (i == 2) {
                AbstractC3244b.m14748b(obj);
                return Unit.f27308a;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        transcribeFile$default = obj;
        str2 = "Retry failed for ";
        TranscribeInteractor.FileTranscribeOutcome fileTranscribeOutcome = (TranscribeInteractor.FileTranscribeOutcome) transcribeFile$default;
        HistoryRetryDecision historyRetryDecision = HistoryRetryKt.historyRetryDecision(fileTranscribeOutcome);
        char c = 0;
        Objects.checkIndex(0, 3);
        if (historyRetryDecision == null) {
            c = 65535;
        } else if (!(historyRetryDecision instanceof HistoryRetryDecision.Write)) {
            c = historyRetryDecision instanceof HistoryRetryDecision.Fail ? (char) 1 : (char) 65534;
        }
        if (c == 0) {
            RetryRowUpdate update = ((HistoryRetryDecision.Write) historyRetryDecision).getUpdate();
            TranscribeRepository transcribeRepository = homeViewModel.transcribeRepository;
            String id = transcriptionHistoryEntity.getId();
            String text = update.getText();
            String asrText = update.getAsrText();
            String llmText = update.getLlmText();
            String status = update.getStatus();
            String detectedLanguage = update.getDetectedLanguage();
            Double audioDuration = update.getAudioDuration();
            String str3 = str2;
            try {
                String serverFinalizedText = update.getServerFinalizedText();
                ServerTranscriptionStats serverStats = update.getServerStats();
                this.f14310e = r11;
                try {
                    this.f14309d = 2;
                } catch (Exception e5) {
                    e = e5;
                    obj2 = r11;
                    str = str3;
                    r11 = 0;
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(obj2), str + transcriptionHistoryEntity.getId() + " type=" + f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName(), (Throwable) r11, 4, (Object) r11);
                    mutableSharedFlow = homeViewModel._userMessage;
                    mutableSharedFlow.mo15489b(RetryFailureMessage.GENERIC.getText());
                    return Unit.f27308a;
                }
            } catch (Exception e6) {
                e = e6;
                obj2 = r11;
                str = str3;
                r11 = 0;
                FlowLoggerKt.loge$default(KotlinExtensionKt.tag(obj2), str + transcriptionHistoryEntity.getId() + " type=" + f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName(), (Throwable) r11, 4, (Object) r11);
                mutableSharedFlow = homeViewModel._userMessage;
                mutableSharedFlow.mo15489b(RetryFailureMessage.GENERIC.getText());
                return Unit.f27308a;
            }
        } else {
            if (c != 1) {
                throw new NoWhenBranchMatchedException();
            }
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(r11), str2 + transcriptionHistoryEntity.getId() + " result=" + fileTranscribeOutcome.getMetricResult(), (Throwable) null, 4, (Object) null);
            mutableSharedFlow4 = homeViewModel._userMessage;
            mutableSharedFlow4.mo15489b(((HistoryRetryDecision.Fail) historyRetryDecision).getMessage().getText());
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$special$$inlined$map$1.java =====
package com.wispr.p010ui.home;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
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
public final class HomeViewModel$special$$inlined$map$1 implements Flow<List<? extends EducationCardContent>> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$special$$inlined$map$1", m19201f = "HomeViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$1$1 */
    public static final class C20471 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20471(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel$special$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$1$2 */
    public static final class C20482<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$special$$inlined$map$1$2", m19201f = "HomeViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
                return C20482.this.emit(null, this);
            }
        }

        public C20482(FlowCollector flowCollector) {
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
                        Set set = (Set) obj;
                        List list = HomeViewModel.allEducationCards;
                        ArrayList arrayList = new ArrayList();
                        for (T t : list) {
                            if (!set.contains(((EducationCardContent) t).getId())) {
                                arrayList.add(t);
                            }
                        }
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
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

    public HomeViewModel$special$$inlined$map$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C20471 c20471;
        int i;
        if (nv0Var instanceof C20471) {
            c20471 = (C20471) nv0Var;
            int i2 = c20471.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20471.label = i2 - Integer.MIN_VALUE;
                Object obj = c20471.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c20471.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C20482 c20482 = new C20482(flowCollector);
                    c20471.L$0 = null;
                    c20471.L$1 = null;
                    c20471.L$2 = null;
                    c20471.label = 1;
                    if (flow.collect(c20482, c20471) == coroutineSingletons) {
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
        c20471 = new C20471(nv0Var);
        Object obj2 = c20471.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c20471.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$special$$inlined$map$2.java =====
package com.wispr.p010ui.home;

import java.util.List;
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
public final class HomeViewModel$special$$inlined$map$2 implements Flow<Boolean> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$special$$inlined$map$2", m19201f = "HomeViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$2$1 */
    public static final class C20491 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20491(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel$special$$inlined$map$2.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$2$2 */
    public static final class C20502<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$special$$inlined$map$2$2", m19201f = "HomeViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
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
                return C20502.this.emit(null, this);
            }
        }

        public C20502(FlowCollector flowCollector) {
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
                        Boolean valueOf = Boolean.valueOf(!((List) obj).isEmpty());
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(valueOf, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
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

    public HomeViewModel$special$$inlined$map$2(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C20491 c20491;
        int i;
        if (nv0Var instanceof C20491) {
            c20491 = (C20491) nv0Var;
            int i2 = c20491.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20491.label = i2 - Integer.MIN_VALUE;
                Object obj = c20491.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c20491.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C20502 c20502 = new C20502(flowCollector);
                    c20491.L$0 = null;
                    c20491.L$1 = null;
                    c20491.L$2 = null;
                    c20491.label = 1;
                    if (flow.collect(c20502, c20491) == coroutineSingletons) {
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
        c20491 = new C20491(nv0Var);
        Object obj2 = c20491.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c20491.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$special$$inlined$map$3.java =====
package com.wispr.p010ui.home;

import com.wispr.data.styles.StylePersonalizationSnapshot;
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
public final class HomeViewModel$special$$inlined$map$3 implements Flow<Boolean> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$special$$inlined$map$3", m19201f = "HomeViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$3$1 */
    public static final class C20511 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20511(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel$special$$inlined$map$3.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$3$2 */
    public static final class C20522<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$special$$inlined$map$3$2", m19201f = "HomeViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$3$2$1, reason: invalid class name */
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
                return C20522.this.emit(null, this);
            }
        }

        public C20522(FlowCollector flowCollector) {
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
                        Boolean valueOf = Boolean.valueOf(((StylePersonalizationSnapshot) obj).isHomeCardEligible());
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(valueOf, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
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

    public HomeViewModel$special$$inlined$map$3(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C20511 c20511;
        int i;
        if (nv0Var instanceof C20511) {
            c20511 = (C20511) nv0Var;
            int i2 = c20511.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20511.label = i2 - Integer.MIN_VALUE;
                Object obj = c20511.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c20511.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C20522 c20522 = new C20522(flowCollector);
                    c20511.L$0 = null;
                    c20511.L$1 = null;
                    c20511.L$2 = null;
                    c20511.label = 1;
                    if (flow.collect(c20522, c20511) == coroutineSingletons) {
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
        c20511 = new C20511(nv0Var);
        Object obj2 = c20511.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c20511.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$special$$inlined$map$4.java =====
package com.wispr.p010ui.home;

import androidx.paging.C0555l;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.om3;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lnv0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class HomeViewModel$special$$inlined$map$4 implements Flow<C0555l> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$special$$inlined$map$4", m19201f = "HomeViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$4$1 */
    public static final class C20531 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20531(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel$special$$inlined$map$4.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$4$2 */
    public static final class C20542<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$special$$inlined$map$4$2", m19201f = "HomeViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$4$2$1, reason: invalid class name */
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
                return C20542.this.emit(null, this);
            }
        }

        public C20542(FlowCollector flowCollector) {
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
                        C0555l c0555l = (C0555l) obj;
                        HomeViewModel$pagedTranscripts$2$1 homeViewModel$pagedTranscripts$2$1 = new HomeViewModel$pagedTranscripts$2$1(2, null);
                        c0555l.getClass();
                        Flow flow = c0555l.f6235a;
                        om3 om3Var = new om3(2);
                        om3Var.f33637e = flow;
                        om3Var.f33638i = homeViewModel$pagedTranscripts$2$1;
                        VarHandle.storeStoreFence();
                        C0555l c0555l2 = new C0555l(om3Var, c0555l.f6236b, c0555l.f6237c);
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(c0555l2, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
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

    public HomeViewModel$special$$inlined$map$4(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C20531 c20531;
        int i;
        if (nv0Var instanceof C20531) {
            c20531 = (C20531) nv0Var;
            int i2 = c20531.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20531.label = i2 - Integer.MIN_VALUE;
                Object obj = c20531.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c20531.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C20542 c20542 = new C20542(flowCollector);
                    c20531.L$0 = null;
                    c20531.L$1 = null;
                    c20531.L$2 = null;
                    c20531.label = 1;
                    if (flow.collect(c20542, c20531) == coroutineSingletons) {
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
        c20531 = new C20531(nv0Var);
        Object obj2 = c20531.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c20531.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$special$$inlined$map$5.java =====
package com.wispr.p010ui.home;

import androidx.paging.AbstractC0557n;
import androidx.paging.C0555l;
import java.time.LocalDate;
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
public final class HomeViewModel$special$$inlined$map$5 implements Flow<C0555l> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;
    final /* synthetic */ HomeViewModel this$0;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$special$$inlined$map$5", m19201f = "HomeViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$5$1 */
    public static final class C20551 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20551(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel$special$$inlined$map$5.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$5$2 */
    public static final class C20562<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;
        final /* synthetic */ HomeViewModel this$0;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$special$$inlined$map$5$2", m19201f = "HomeViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.home.HomeViewModel$special$$inlined$map$5$2$1, reason: invalid class name */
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
                return C20562.this.emit(null, this);
            }
        }

        public C20562(FlowCollector flowCollector, HomeViewModel homeViewModel) {
            this.$this_unsafeFlow = flowCollector;
            this.this$0 = homeViewModel;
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
                        LocalDate now = LocalDate.now();
                        C0555l m1758c = AbstractC0557n.m1758c((C0555l) obj, new HomeViewModel$pagedTranscripts$3$1(this.this$0, now, now.minusDays(1L), null));
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(m1758c, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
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

    public HomeViewModel$special$$inlined$map$5(Flow flow, HomeViewModel homeViewModel) {
        this.$this_unsafeTransform$inlined = flow;
        this.this$0 = homeViewModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C20551 c20551;
        int i;
        if (nv0Var instanceof C20551) {
            c20551 = (C20551) nv0Var;
            int i2 = c20551.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20551.label = i2 - Integer.MIN_VALUE;
                Object obj = c20551.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c20551.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C20562 c20562 = new C20562(flowCollector, this.this$0);
                    c20551.L$0 = null;
                    c20551.L$1 = null;
                    c20551.L$2 = null;
                    c20551.label = 1;
                    if (flow.collect(c20562, c20551) == coroutineSingletons) {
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
        c20551 = new C20551(nv0Var);
        Object obj2 = c20551.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c20551.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$summaryState$1.java =====
package com.wispr.p010ui.home;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Pair;", "", "l", "e"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeViewModel$summaryState$1", m19201f = "HomeViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeViewModel$summaryState$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public /* synthetic */ boolean f14313d;

    /* renamed from: e */
    public /* synthetic */ boolean f14314e;

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        HomeViewModel$summaryState$1 homeViewModel$summaryState$1 = new HomeViewModel$summaryState$1(3, (nv0) obj3);
        homeViewModel$summaryState$1.f14313d = booleanValue;
        homeViewModel$summaryState$1.f14314e = booleanValue2;
        return homeViewModel$summaryState$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.f14313d;
        boolean z2 = this.f14314e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        return new Pair(Boolean.valueOf(z), Boolean.valueOf(z2));
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel$summaryState$2.java =====
package com.wispr.p010ui.home;

import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.gn3;
import p000.nv0;
import p000.sz0;
import p000.x52;

@Metadata(m14735d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bH\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/ui/home/HomeSummaryState;", "totalWords", "", "weekStreak", "wpm", "", "apps", "", "", "<destruct>", "Lkotlin/Pair;", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.HomeViewModel$summaryState$2", m19201f = "HomeViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HomeViewModel$summaryState$2 extends SuspendLambda implements x52 {

    /* renamed from: A */
    public final /* synthetic */ HomeViewModel f14315A;

    /* renamed from: d */
    public /* synthetic */ int f14316d;

    /* renamed from: e */
    public /* synthetic */ int f14317e;

    /* renamed from: i */
    public /* synthetic */ float f14318i;

    /* renamed from: v */
    public /* synthetic */ List f14319v;

    /* renamed from: w */
    public /* synthetic */ Pair f14320w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$summaryState$2(HomeViewModel homeViewModel, nv0 nv0Var) {
        super(6, nv0Var);
        this.f14315A = homeViewModel;
    }

    @Override // p000.x52
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int intValue = ((Number) obj).intValue();
        int intValue2 = ((Number) obj2).intValue();
        float floatValue = ((Number) obj3).floatValue();
        HomeViewModel$summaryState$2 homeViewModel$summaryState$2 = new HomeViewModel$summaryState$2(this.f14315A, (nv0) obj6);
        homeViewModel$summaryState$2.f14316d = intValue;
        homeViewModel$summaryState$2.f14317e = intValue2;
        homeViewModel$summaryState$2.f14318i = floatValue;
        homeViewModel$summaryState$2.f14319v = (List) obj4;
        homeViewModel$summaryState$2.f14320w = (Pair) obj5;
        return homeViewModel$summaryState$2.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String milestoneForWordCount;
        String weeksTaglineFor;
        String appsTaglineFor;
        String wpmTaglineFor;
        int i = this.f14316d;
        int i2 = this.f14317e;
        float f = this.f14318i;
        List list = this.f14319v;
        Pair pair = this.f14320w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        boolean booleanValue = ((Boolean) pair.f27293d).booleanValue();
        boolean booleanValue2 = ((Boolean) pair.f27294e).booleanValue();
        int size = list.size();
        int m11743b = gn3.m11743b(f);
        HomeViewModel homeViewModel = this.f14315A;
        milestoneForWordCount = homeViewModel.milestoneForWordCount(i);
        weeksTaglineFor = homeViewModel.weeksTaglineFor(i2);
        appsTaglineFor = homeViewModel.appsTaglineFor(size);
        wpmTaglineFor = homeViewModel.wpmTaglineFor(m11743b);
        return new HomeSummaryState(i, milestoneForWordCount, i2, weeksTaglineFor, size, appsTaglineFor, m11743b, wpmTaglineFor, booleanValue, booleanValue2);
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel.java =====
package com.wispr.p010ui.home;

import android.content.ClipboardManager;
import android.content.Context;
import androidx.paging.AbstractC0542c;
import androidx.paging.AbstractC0558o;
import androidx.paging.C0551h;
import androidx.paging.C0555l;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.p006ui.revenuecatui.components.WorkflowTransitionState;
import com.revenuecat.purchases.p006ui.revenuecatui.helpers.ColorExtractionConstants;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.customerio.CustomerIoInAppPresence;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import com.wispr.data.flowbar.AccessibilityHealthState;
import com.wispr.data.flowbar.ServiceStateHolder;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.data.retention.LocalDataRetentionRepository;
import com.wispr.data.styles.StylePersonalizationSnapshot;
import com.wispr.data.styles.StylesInteractor;
import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.home.InsightPagerItem;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.p010ui.view.ActionCard;
import com.wispr.payment.wordlimit.WordLimitEngine;
import com.wispr.review.ReviewNudgeModalSlot;
import com.wispr.review.ReviewNudgeNotificationDismisser;
import com.wispr.review.ReviewNudgeRepository;
import com.wispr.shared.SharedBuildConfig;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.support.repository.SupportRepository;
import com.wispr.transcription.TranscribeInteractor;
import com.wispr.transcription.TranscribeRepository;
import com.wispr.transcription.TranscriptionHistoryLimitProvider;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import com.wispr.util.SensitiveClipKt;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.a82;
import p000.ag5;
import p000.db0;
import p000.dk0;
import p000.dp6;
import p000.f35;
import p000.fp6;
import p000.ne2;
import p000.nv0;
import p000.nz2;
import p000.oj5;
import p000.ok0;
import p000.pw5;
import p000.ra0;
import p000.sz0;
import p000.te2;
import p000.ue2;
import p000.ve2;
import p000.we2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 ¿\u00012\u00020\u0001:\u0004À\u0001¿\u0001Ba\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u001c¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\"\u0010!J\u000f\u0010%\u001a\u00020\u001cH\u0000¢\u0006\u0004\b$\u0010!J\r\u0010&\u001a\u00020\u001c¢\u0006\u0004\b&\u0010!J\r\u0010'\u001a\u00020\u001c¢\u0006\u0004\b'\u0010!J\r\u0010(\u001a\u00020\u001c¢\u0006\u0004\b(\u0010!J\r\u0010)\u001a\u00020\u001c¢\u0006\u0004\b)\u0010!J\r\u0010*\u001a\u00020\u001c¢\u0006\u0004\b*\u0010!J'\u00101\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020\u001aH\u0000¢\u0006\u0004\b/\u00100J\r\u00102\u001a\u00020\u001c¢\u0006\u0004\b2\u0010!J\u0015\u00104\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001a¢\u0006\u0004\b4\u0010\u001eJ\r\u00105\u001a\u00020+¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\u001c2\u0006\u00107\u001a\u00020+¢\u0006\u0004\b8\u00109J\u0015\u0010<\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b>\u0010=J\u001d\u0010A\u001a\u00020\u001c2\u000e\u0010@\u001a\n\u0012\u0006\b\u0001\u0012\u00020:0?¢\u0006\u0004\bA\u0010BJ'\u0010E\u001a\u00020\u001c2\u000e\u0010C\u001a\n\u0012\u0006\b\u0001\u0012\u00020:0?2\b\u0010D\u001a\u0004\u0018\u00010:¢\u0006\u0004\bE\u0010FJ\u0015\u0010I\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u00020\u001c2\u0006\u0010K\u001a\u00020\u001a¢\u0006\u0004\bL\u0010\u001eJ\u001d\u0010P\u001a\u00020\u001c2\u0006\u0010M\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u001cH\u0014¢\u0006\u0004\bR\u0010!J\u0019\u0010T\u001a\u0004\u0018\u00010S2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bT\u0010UJ\u0019\u0010V\u001a\u0004\u0018\u00010S2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bV\u0010UJ\u000f\u0010W\u001a\u00020\u001cH\u0002¢\u0006\u0004\bW\u0010!J\u0017\u0010Z\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020XH\u0003¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020\\2\u0006\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\b]\u0010^J'\u0010b\u001a\u00020\u001a2\u0006\u0010_\u001a\u00020\\2\u0006\u0010`\u001a\u00020\\2\u0006\u0010a\u001a\u00020\\H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u001a2\u0006\u0010d\u001a\u00020XH\u0002¢\u0006\u0004\be\u0010[J\u0017\u0010f\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020XH\u0002¢\u0006\u0004\bf\u0010[J\u0017\u0010h\u001a\u00020\u001a2\u0006\u0010g\u001a\u00020XH\u0002¢\u0006\u0004\bh\u0010[J\u000f\u0010i\u001a\u00020XH\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u001cH\u0002¢\u0006\u0004\bk\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010lR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010mR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010nR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010oR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010pR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010qR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010rR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010sR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010tR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010uR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010vR \u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0x0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR%\u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020}0|0{8\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R!\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020+0{8\u0006¢\u0006\u000f\n\u0005\b\u0082\u0001\u0010\u007f\u001a\u0006\b\u0083\u0001\u0010\u0081\u0001R!\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020+0{8\u0006¢\u0006\u000f\n\u0005\b\u0084\u0001\u0010\u007f\u001a\u0006\b\u0085\u0001\u0010\u0081\u0001R#\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010|8\u0006¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020+0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010zR!\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020+0{8\u0006¢\u0006\u000f\n\u0005\b\u008c\u0001\u0010\u007f\u001a\u0006\b\u008d\u0001\u0010\u0081\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001e\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R&\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0094\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001c\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020+0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010zR$\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020+0{8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u009a\u0001\u0010\u007f\u001a\u0006\b\u009b\u0001\u0010\u0081\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001c\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020+0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010zR!\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020+0{8\u0006¢\u0006\u000f\n\u0005\b \u0001\u0010\u007f\u001a\u0006\b \u0001\u0010\u0081\u0001R\u001c\u0010¡\u0001\u001a\b\u0012\u0004\u0012\u00020+0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¡\u0001\u0010zR!\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020+0{8\u0006¢\u0006\u000f\n\u0005\b¢\u0001\u0010\u007f\u001a\u0006\b£\u0001\u0010\u0081\u0001R+\u0010¦\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030¥\u00010¤\u00010\u0094\u00018\u0006¢\u0006\u0010\n\u0006\b¦\u0001\u0010\u0096\u0001\u001a\u0006\b§\u0001\u0010\u0098\u0001R\u001c\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020+0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¨\u0001\u0010zR\u001c\u0010©\u0001\u001a\b\u0012\u0004\u0012\u00020+0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b©\u0001\u0010zR\"\u0010«\u0001\u001a\t\u0012\u0005\u0012\u00030ª\u00010{8\u0006¢\u0006\u000f\n\u0005\b«\u0001\u0010\u007f\u001a\u0006\b¬\u0001\u0010\u0081\u0001R\u001e\u0010®\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R#\u0010±\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0°\u00018\u0006¢\u0006\u0010\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001R\u0018\u0010¶\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R'\u0010¸\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0x0{8\u0006¢\u0006\u000f\n\u0005\b¸\u0001\u0010\u007f\u001a\u0006\b¹\u0001\u0010\u0081\u0001R\"\u0010º\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0|0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bº\u0001\u0010zR'\u0010»\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0|0{8\u0006¢\u0006\u000f\n\u0005\b»\u0001\u0010\u007f\u001a\u0006\b¼\u0001\u0010\u0081\u0001R\u0019\u0010½\u0001\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001¨\u0006Á\u0001"}, m14736d2 = {"Lcom/wispr/ui/home/HomeViewModel;", "Ldp6;", "Lcom/wispr/transcription/TranscribeRepository;", "transcribeRepository", "Lcom/wispr/data/retention/LocalDataRetentionRepository;", "localDataRetentionRepository", "Lcom/wispr/transcription/TranscribeInteractor;", "transcribeInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/review/ReviewNudgeRepository;", "reviewNudgeRepository", "Lcom/wispr/review/ReviewNudgeNotificationDismisser;", "reviewNudgeNotificationDismisser", "Lcom/wispr/support/repository/SupportRepository;", "supportRepository", "Lcom/wispr/data/styles/StylesInteractor;", "stylesInteractor", "Lcom/wispr/payment/wordlimit/WordLimitEngine;", "wordLimitEngine", "Lcom/wispr/analytics/customerio/CustomerIoInAppPresence;", "customerIoInAppPresence", "<init>", "(Lcom/wispr/transcription/TranscribeRepository;Lcom/wispr/data/retention/LocalDataRetentionRepository;Lcom/wispr/transcription/TranscribeInteractor;Lcom/wispr/analytics/AnalyticsInteractor;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/review/ReviewNudgeRepository;Lcom/wispr/review/ReviewNudgeNotificationDismisser;Lcom/wispr/support/repository/SupportRepository;Lcom/wispr/data/styles/StylesInteractor;Lcom/wispr/payment/wordlimit/WordLimitEngine;Lcom/wispr/analytics/customerio/CustomerIoInAppPresence;)V", "", "cardId", "", "dismissEducationCard", "(Ljava/lang/String;)V", "trackEducationCardShown", "dismissStylePersonalizationCard", "()V", "markPlayReviewPending$ui", "markPlayReviewPending", "clearPlayReviewPending$ui", "clearPlayReviewPending", "onShowFeedbackDialog", "onDismissFeedbackDialog", "dismissReviewNudge", "triggerReviewNudgeFromNotification", "onRate5StarsTapped", "", "shown", "success", "suppressionHint", "recordPlayReviewOutcome$ui", "(ZZLjava/lang/String;)V", "recordPlayReviewOutcome", "onLeaveFeedbackTapped", "feedback", "onSubmitFeedback", "isAccessibilityRecoverySurfacingEnabled", "()Z", "surfaced", "onRecoveryCardState", "(Z)V", "Lcom/wispr/ui/view/ActionCard;", "actionCard", "addActionCard", "(Lcom/wispr/ui/view/ActionCard;)V", "removeActionCard", "Lnz2;", "kClass", "removeActionCardsByClass", "(Lnz2;)V", "family", "card", "upsertActionCard", "(Lnz2;Lcom/wispr/ui/view/ActionCard;)V", "Lcom/wispr/data/transcription/TranscriptionHistoryEntity;", "entity", "retryTranscription", "(Lcom/wispr/data/transcription/TranscriptionHistoryEntity;)V", DiagnosticsEntry.ID_KEY, "deleteTranscription", AudioSharingTelemetry.Content.TEXT, "Landroid/content/Context;", "context", "copyTranscriptText", "(Ljava/lang/String;Landroid/content/Context;)V", "onCleared", "Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent;", "educationCardShownEvent", "(Ljava/lang/String;)Lcom/wispr/shared/analytics/AnalyticsEvent$EducationAnalyticsEvent;", "educationCardDismissedEvent", "hideReviewNudgeForInAppMessage", "", "count", "milestoneForWordCount", "(I)Ljava/lang/String;", "Ljava/time/LocalDate;", "dateForEntity", "(Lcom/wispr/data/transcription/TranscriptionHistoryEntity;)Ljava/time/LocalDate;", "date", "today", "yesterday", "labelForDate", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/lang/String;", "weeks", "weeksTaglineFor", "appsTaglineFor", "wpm", "wpmTaglineFor", "currentVersionCode", "()I", "checkReviewNudgeEligibility", "Lcom/wispr/transcription/TranscribeRepository;", "Lcom/wispr/data/retention/LocalDataRetentionRepository;", "Lcom/wispr/transcription/TranscribeInteractor;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/review/ReviewNudgeRepository;", "Lcom/wispr/review/ReviewNudgeNotificationDismisser;", "Lcom/wispr/support/repository/SupportRepository;", "Lcom/wispr/data/styles/StylesInteractor;", "Lcom/wispr/payment/wordlimit/WordLimitEngine;", "Lcom/wispr/analytics/customerio/CustomerIoInAppPresence;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_dismissedEducationCardIds", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/wispr/ui/home/EducationCardContent;", "visibleEducationCards", "Lkotlinx/coroutines/flow/StateFlow;", "getVisibleEducationCards", "()Lkotlinx/coroutines/flow/StateFlow;", "showEducationCards", "getShowEducationCards", "showStylePersonalizationCard", "getShowStylePersonalizationCard", "Lcom/wispr/ui/home/InsightPagerItem;", "insightsPagerItems", "Ljava/util/List;", "getInsightsPagerItems", "()Ljava/util/List;", "_showReviewNudge", "showReviewNudge", "getShowReviewNudge", "Lcom/wispr/review/ReviewNudgeModalSlot;", "reviewNudgeSlot", "Lcom/wispr/review/ReviewNudgeModalSlot;", "Lkotlinx/coroutines/channels/Channel;", "_playReviewFlowRequests", "Lkotlinx/coroutines/channels/Channel;", "Lkotlinx/coroutines/flow/Flow;", "playReviewFlowRequests", "Lkotlinx/coroutines/flow/Flow;", "getPlayReviewFlowRequests$ui", "()Lkotlinx/coroutines/flow/Flow;", "_pendingPlayReview", "pendingPlayReview", "getPendingPlayReview$ui", "Ljava/util/concurrent/atomic/AtomicBoolean;", "playReviewOutcomeReported", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isSendingFeedback", "isSendingFeedback", "_showFeedbackDialog", "showFeedbackDialog", "getShowFeedbackDialog", "Landroidx/paging/l;", "Lcom/wispr/ui/home/HomeListItem;", "pagedTranscripts", "getPagedTranscripts", "_statsLoading", "_statsError", "Lcom/wispr/ui/home/HomeSummaryState;", "summaryState", "getSummaryState", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_userMessage", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "userMessage", "Lkotlinx/coroutines/flow/SharedFlow;", "getUserMessage", "()Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/wispr/ui/home/InFlightRetries;", "inFlightRetries", "Lcom/wispr/ui/home/InFlightRetries;", "retryingTranscriptionIds", "getRetryingTranscriptionIds", "_actionCards", "actionCards", "getActionCards", "recoveryCardImpressionLatched", "Z", "Companion", "we2", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class HomeViewModel extends dp6 {
    private static final List<we2> MILESTONE_BINS;
    private static final NumberFormat NUMBER_FORMAT;
    private final MutableStateFlow<List<ActionCard>> _actionCards;
    private final MutableStateFlow<Set<String>> _dismissedEducationCardIds;
    private final MutableStateFlow<Boolean> _isSendingFeedback;
    private final MutableStateFlow<Boolean> _pendingPlayReview;
    private final Channel<Unit> _playReviewFlowRequests;
    private final MutableStateFlow<Boolean> _showFeedbackDialog;
    private final MutableStateFlow<Boolean> _showReviewNudge;
    private final MutableStateFlow<Boolean> _statsError;
    private final MutableStateFlow<Boolean> _statsLoading;
    private final MutableSharedFlow<String> _userMessage;
    private final StateFlow<List<ActionCard>> actionCards;
    private final AnalyticsInteractor analyticsInteractor;
    private final CustomerIoInAppPresence customerIoInAppPresence;
    private final InFlightRetries inFlightRetries;
    private final List<InsightPagerItem> insightsPagerItems;
    private final StateFlow<Boolean> isSendingFeedback;
    private final LocalDataRetentionRepository localDataRetentionRepository;
    private final Flow<C0555l> pagedTranscripts;
    private final StateFlow<Boolean> pendingPlayReview;
    private final Flow<Unit> playReviewFlowRequests;
    private final AtomicBoolean playReviewOutcomeReported;
    private boolean recoveryCardImpressionLatched;
    private final StateFlow<Set<String>> retryingTranscriptionIds;
    private final ReviewNudgeNotificationDismisser reviewNudgeNotificationDismisser;
    private final ReviewNudgeRepository reviewNudgeRepository;
    private final ReviewNudgeModalSlot reviewNudgeSlot;
    private final SharedPrefsManager sharedPrefsManager;
    private final StateFlow<Boolean> showEducationCards;
    private final StateFlow<Boolean> showFeedbackDialog;
    private final StateFlow<Boolean> showReviewNudge;
    private final StateFlow<Boolean> showStylePersonalizationCard;
    private final StylesInteractor stylesInteractor;
    private final StateFlow<HomeSummaryState> summaryState;
    private final SupportRepository supportRepository;
    private final TranscribeInteractor transcribeInteractor;
    private final TranscribeRepository transcribeRepository;
    private final SharedFlow<String> userMessage;
    private final StateFlow<List<EducationCardContent>> visibleEducationCards;
    private final WordLimitEngine wordLimitEngine;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String EDUCATION_CARD_1_VIDEO_URL = "https://customer-ccg1kh0vweuwc0m4.cloudflarestream.com/3f5399eea4931682b0cbe1f1cfee49d6/manifest/video.m3u8";
    private static final String EDUCATION_CARD_2_VIDEO_URL = "https://customer-ccg1kh0vweuwc0m4.cloudflarestream.com/5fba2129b14abb8efa37d3fe80c7e802/manifest/video.m3u8";
    private static final String EDUCATION_CARD_3_VIDEO_URL = "https://customer-ccg1kh0vweuwc0m4.cloudflarestream.com/bd64b7c8fe4178decc18e9acd5d35e45/manifest/video.m3u8";
    private static final List<EducationCardContent> allEducationCards = C3246b.m14801j(new EducationCardContent("start_dictating", C1966R.string.education_card_title_start_dictating, C1966R.string.education_card_subtitle_start_dictating, null, EDUCATION_CARD_1_VIDEO_URL, Integer.valueOf(C1966R.drawable.education_card_start_dictating_thumbnail), 8, null), new EducationCardContent("resize_bubble", C1966R.string.education_card_title_resize_bubble, C1966R.string.education_card_subtitle_resize_bubble, null, EDUCATION_CARD_2_VIDEO_URL, Integer.valueOf(C1966R.drawable.education_card_resize_bubble_thumbnail), 8, null), new EducationCardContent("snooze_bubble", C1966R.string.education_card_title_snooze_bubble, C1966R.string.education_card_subtitle_snooze_bubble, null, EDUCATION_CARD_3_VIDEO_URL, Integer.valueOf(C1966R.drawable.education_card_snooze_bubble_thumbnail), 8, null));
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MMM d, yyyy");
    private static final DateTimeFormatter DATE_FORMATTER_CURRENT_YEAR = DateTimeFormatter.ofPattern("MMM d");

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$1", m19201f = "HomeViewModel.kt", m19202l = {513, 518, 519, 520}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$1 */
    public static final class C20571 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14286d;

        public C20571(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return HomeViewModel.this.new C20571(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20571) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005f, code lost:
        
            if (r8 == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
        
            if (r8.syncMobileWordsThisWeek(r7) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
        
            if (r8.enforceForCurrentAccount(r7) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0038, code lost:
        
            if (r8.uploadPendingHistory(r7) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14286d;
            HomeViewModel homeViewModel = HomeViewModel.this;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                TranscribeRepository transcribeRepository = homeViewModel.transcribeRepository;
                this.f14286d = 1;
            } else if (i == 1) {
                AbstractC3244b.m14748b(obj);
            } else if (i == 2) {
                AbstractC3244b.m14748b(obj);
                TranscribeRepository transcribeRepository2 = homeViewModel.transcribeRepository;
                this.f14286d = 3;
            } else {
                if (i != 3) {
                    if (i != 4) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    boolean booleanValue = ((Boolean) obj).booleanValue();
                    homeViewModel._statsLoading.setValue(Boolean.FALSE);
                    homeViewModel._statsError.setValue(Boolean.valueOf(!booleanValue));
                    homeViewModel.checkReviewNudgeEligibility();
                    return Unit.f27308a;
                }
                AbstractC3244b.m14748b(obj);
                TranscribeRepository transcribeRepository3 = homeViewModel.transcribeRepository;
                this.f14286d = 4;
                obj = transcribeRepository3.ensureStatsFetched(this);
            }
            LocalDataRetentionRepository localDataRetentionRepository = homeViewModel.localDataRetentionRepository;
            this.f14286d = 2;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$2", m19201f = "HomeViewModel.kt", m19202l = {531}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$2 */
    public static final class C20582 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14288d;

        public C20582(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return HomeViewModel.this.new C20582(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20582) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14288d;
            int i2 = 1;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                HomeViewModel homeViewModel = HomeViewModel.this;
                HomeViewModel$2$invokeSuspend$$inlined$filter$1 homeViewModel$2$invokeSuspend$$inlined$filter$1 = new HomeViewModel$2$invokeSuspend$$inlined$filter$1(FlowKt.m15468k(new HomeViewModel$2$invokeSuspend$$inlined$map$1(homeViewModel.customerIoInAppPresence.getVisibleMessageKeys())));
                te2 te2Var = new te2(i2);
                te2Var.f38516e = homeViewModel;
                VarHandle.storeStoreFence();
                this.f14288d = 1;
                if (homeViewModel$2$invokeSuspend$$inlined$filter$1.collect(te2Var, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$3", m19201f = "HomeViewModel.kt", m19202l = {552}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$3 */
    public static final class C20593 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14290d;

        public C20593(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return HomeViewModel.this.new C20593(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20593) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14290d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                HomeViewModel$3$invokeSuspend$$inlined$filter$1 homeViewModel$3$invokeSuspend$$inlined$filter$1 = new HomeViewModel$3$invokeSuspend$$inlined$filter$1(ServiceStateHolder.INSTANCE.isRunning());
                ue2 ue2Var = new ue2();
                ue2Var.f39454d = HomeViewModel.this;
                VarHandle.storeStoreFence();
                this.f14290d = 1;
                if (homeViewModel$3$invokeSuspend$$inlined$filter$1.collect(ue2Var, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$4", m19201f = "HomeViewModel.kt", m19202l = {565}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$4 */
    public static final class C20604 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14292d;

        public C20604(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return HomeViewModel.this.new C20604(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20604) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14292d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                HomeViewModel$4$invokeSuspend$$inlined$filter$1 homeViewModel$4$invokeSuspend$$inlined$filter$1 = new HomeViewModel$4$invokeSuspend$$inlined$filter$1(AccessibilityHealthState.INSTANCE.getHealth());
                ve2 ve2Var = new ve2();
                ve2Var.f40320d = HomeViewModel.this;
                VarHandle.storeStoreFence();
                this.f14292d = 1;
                if (homeViewModel$4$invokeSuspend$$inlined$filter$1.collect(ve2Var, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.home.HomeViewModel$5", m19201f = "HomeViewModel.kt", m19202l = {575}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.home.HomeViewModel$5 */
    public static final class C20615 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14294d;

        public C20615(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return HomeViewModel.this.new C20615(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20615) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14294d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                HomeViewModel homeViewModel = HomeViewModel.this;
                HomeViewModel$5$invokeSuspend$$inlined$filter$1 homeViewModel$5$invokeSuspend$$inlined$filter$1 = new HomeViewModel$5$invokeSuspend$$inlined$filter$1(homeViewModel.wordLimitEngine.getWordLimitStateFlow());
                te2 te2Var = new te2(2);
                te2Var.f38516e = homeViewModel;
                VarHandle.storeStoreFence();
                this.f14294d = 1;
                if (homeViewModel$5$invokeSuspend$$inlined$filter$1.collect(te2Var, this) == coroutineSingletons) {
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

    static {
        NumberFormat numberInstance = NumberFormat.getNumberInstance();
        numberInstance.getClass();
        NUMBER_FORMAT = numberInstance;
        MILESTONE_BINS = C3246b.m14801j(new we2(50, "brand tagline", 5), new we2(100, "meme caption", 10), new we2(200, "brand tagline", 10), new we2(WorkflowTransitionState.SLIDE_DURATION_MS, "meme caption", 14), new we2(WorkOsSessionDelegate.f12623z, "postcard", 50), new we2(ReviewNudgeRepository.FEEDBACK_MAX_LENGTH, "elevator pitch", 100), new we2(3000, "wedding vow", 200), new we2(5000, "tweet", 300), new we2(6000, "yelp review", 500), new we2(7000, "cover letter", ColorExtractionConstants.MAXIMUM_BRIGHTNESS_THRESHOLD), new we2(ColorExtractionConstants.MAX_PIXEL_SAMPLES, "email newsletter", 900), new we2(15000, "instruction manual", 7500), new we2(20000, "Dr. Seuss book", 9000), new we2(30000, "college essay", ColorExtractionConstants.MAX_PIXEL_SAMPLES), new we2(TranscriptionHistoryLimitProvider.MEDIUM_LIMIT, "legal contract", 4300), new we2(70000, "book chapter", 35000), new we2(100000, "podcast season", 35000), new we2(Integer.MAX_VALUE, "complete book", 100000));
    }

    public HomeViewModel(TranscribeRepository transcribeRepository, LocalDataRetentionRepository localDataRetentionRepository, TranscribeInteractor transcribeInteractor, AnalyticsInteractor analyticsInteractor, SharedPrefsManager sharedPrefsManager, ReviewNudgeRepository reviewNudgeRepository, ReviewNudgeNotificationDismisser reviewNudgeNotificationDismisser, SupportRepository supportRepository, StylesInteractor stylesInteractor, WordLimitEngine wordLimitEngine, CustomerIoInAppPresence customerIoInAppPresence) {
        Set<String> m14786q0;
        transcribeRepository.getClass();
        localDataRetentionRepository.getClass();
        transcribeInteractor.getClass();
        analyticsInteractor.getClass();
        sharedPrefsManager.getClass();
        reviewNudgeRepository.getClass();
        reviewNudgeNotificationDismisser.getClass();
        supportRepository.getClass();
        stylesInteractor.getClass();
        wordLimitEngine.getClass();
        customerIoInAppPresence.getClass();
        this.transcribeRepository = transcribeRepository;
        this.localDataRetentionRepository = localDataRetentionRepository;
        this.transcribeInteractor = transcribeInteractor;
        this.analyticsInteractor = analyticsInteractor;
        this.sharedPrefsManager = sharedPrefsManager;
        this.reviewNudgeRepository = reviewNudgeRepository;
        this.reviewNudgeNotificationDismisser = reviewNudgeNotificationDismisser;
        this.supportRepository = supportRepository;
        this.stylesInteractor = stylesInteractor;
        this.wordLimitEngine = wordLimitEngine;
        this.customerIoInAppPresence = customerIoInAppPresence;
        if (SharedPrefsManager.getBoolean$default(sharedPrefsManager, PreferenceKeys.KEY_EDUCATION_CARDS_DISMISSED, false, 2, null)) {
            List<EducationCardContent> list = allEducationCards;
            ArrayList arrayList = new ArrayList(ok0.m17613p(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((EducationCardContent) it.next()).getId());
            }
            m14786q0 = CollectionsKt.m14786q0(arrayList);
            this.sharedPrefsManager.putStringSet(PreferenceKeys.KEY_DISMISSED_EDUCATION_CARD_IDS, m14786q0);
            SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_EDUCATION_CARDS_DISMISSED, false, false, 4, null);
        } else {
            m14786q0 = CollectionsKt.m14786q0(SharedPrefsManager.getStringSet$default(sharedPrefsManager, PreferenceKeys.KEY_DISMISSED_EDUCATION_CARD_IDS, null, 2, null));
        }
        MutableStateFlow<Set<String>> m15518a = StateFlowKt.m15518a(m14786q0);
        this._dismissedEducationCardIds = m15518a;
        HomeViewModel$special$$inlined$map$1 homeViewModel$special$$inlined$map$1 = new HomeViewModel$special$$inlined$map$1(m15518a);
        dk0 m11349a = fp6.m11349a(this);
        List<EducationCardContent> list2 = allEducationCards;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            if (!((Set) this._dismissedEducationCardIds.getValue()).contains(((EducationCardContent) obj).getId())) {
                arrayList2.add(obj);
            }
        }
        SharingStarted sharingStarted = SharingStarted.Companion.f29043a;
        StateFlow<List<EducationCardContent>> m15455G = FlowKt.m15455G(homeViewModel$special$$inlined$map$1, m11349a, sharingStarted, arrayList2);
        this.visibleEducationCards = m15455G;
        this.showEducationCards = FlowKt.m15455G(new HomeViewModel$special$$inlined$map$2(m15455G), fp6.m11349a(this), sharingStarted, Boolean.valueOf(!((Collection) m15455G.getValue()).isEmpty()));
        this.showStylePersonalizationCard = FlowKt.m15455G(FlowKt.m15468k(new HomeViewModel$special$$inlined$map$3(this.stylesInteractor.getPersonalizationSnapshot())), fp6.m11349a(this), SharingStarted.Companion.m15515a(2), Boolean.valueOf(((StylePersonalizationSnapshot) this.stylesInteractor.getPersonalizationSnapshot().getValue()).isHomeCardEligible()));
        this.insightsPagerItems = C3246b.m14801j(InsightPagerItem.TotalProgress.INSTANCE, InsightPagerItem.Weeks.INSTANCE, InsightPagerItem.Apps.INSTANCE, InsightPagerItem.WPM.INSTANCE);
        Boolean bool = Boolean.FALSE;
        MutableStateFlow<Boolean> m15518a2 = StateFlowKt.m15518a(bool);
        this._showReviewNudge = m15518a2;
        this.showReviewNudge = FlowKt.m15459b(m15518a2);
        ReviewNudgeRepository reviewNudgeRepository2 = this.reviewNudgeRepository;
        ne2 ne2Var = new ne2(4);
        ne2Var.f32275e = this;
        VarHandle.storeStoreFence();
        this.reviewNudgeSlot = new ReviewNudgeModalSlot(reviewNudgeRepository2, ne2Var);
        BufferedChannel m15428a = ChannelKt.m15428a(1, 4, BufferOverflow.f28680e);
        this._playReviewFlowRequests = m15428a;
        this.playReviewFlowRequests = FlowKt.m15452D(m15428a);
        MutableStateFlow<Boolean> m15518a3 = StateFlowKt.m15518a(bool);
        this._pendingPlayReview = m15518a3;
        this.pendingPlayReview = FlowKt.m15459b(m15518a3);
        this.playReviewOutcomeReported = new AtomicBoolean(false);
        MutableStateFlow<Boolean> m15518a4 = StateFlowKt.m15518a(bool);
        this._isSendingFeedback = m15518a4;
        this.isSendingFeedback = FlowKt.m15459b(m15518a4);
        MutableStateFlow<Boolean> m15518a5 = StateFlowKt.m15518a(bool);
        this._showFeedbackDialog = m15518a5;
        this.showFeedbackDialog = FlowKt.m15459b(m15518a5);
        a82 a82Var = new a82(27);
        VarHandle.storeStoreFence();
        ne2 ne2Var2 = new ne2(5);
        ne2Var2.f32275e = this;
        VarHandle.storeStoreFence();
        this.pagedTranscripts = AbstractC0542c.m1731a(new HomeViewModel$special$$inlined$map$5(new HomeViewModel$special$$inlined$map$4((Flow) new C0551h(a82Var, ne2Var2).f6217a), this), fp6.m11349a(this));
        MutableStateFlow<Boolean> m15518a6 = StateFlowKt.m15518a(Boolean.TRUE);
        this._statsLoading = m15518a6;
        MutableStateFlow<Boolean> m15518a7 = StateFlowKt.m15518a(bool);
        this._statsError = m15518a7;
        StateFlow<Integer> totalWordCountFlow = this.transcribeRepository.getTotalWordCountFlow();
        StateFlow<Integer> weekStreakFlow = this.transcribeRepository.getWeekStreakFlow();
        StateFlow<Float> wordsPerMinuteFlow = this.transcribeRepository.getWordsPerMinuteFlow();
        StateFlow<List<String>> totalAppsFlow = this.transcribeRepository.getTotalAppsFlow();
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 m15480w = FlowKt.m15480w(m15518a6, m15518a7, new HomeViewModel$summaryState$1(3, null));
        HomeViewModel$summaryState$2 homeViewModel$summaryState$2 = new HomeViewModel$summaryState$2(this, null);
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3 = new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3();
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3.f28996d = new Flow[]{totalWordCountFlow, weekStreakFlow, wordsPerMinuteFlow, totalAppsFlow, m15480w};
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3.f28997e = homeViewModel$summaryState$2;
        VarHandle.storeStoreFence();
        this.summaryState = FlowKt.m15455G(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3, fp6.m11349a(this), SharingStarted.Companion.m15515a(2), new HomeSummaryState(0, null, 0, null, 0, null, 0, null, false, false, 1023, null));
        BuildersKt.m15240d(fp6.m11349a(this), DefaultIoScheduler.f29260e, null, new C20571(null), 2);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C20582(null), 3);
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 1, null, 5);
        this._userMessage = m15509b;
        this.userMessage = FlowKt.m15458a(m15509b);
        InFlightRetries inFlightRetries = new InFlightRetries();
        this.inFlightRetries = inFlightRetries;
        this.retryingTranscriptionIds = inFlightRetries.getIds();
        MutableStateFlow<List<ActionCard>> m15518a8 = StateFlowKt.m15518a(EmptyList.f27311d);
        this._actionCards = m15518a8;
        this.actionCards = FlowKt.m15459b(m15518a8);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C20593(null), 3);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C20604(null), 3);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C20615(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String appsTaglineFor(int count) {
        return count <= 1 ? "Try Flow in Slack, Docs, or Notion!" : count <= 5 ? "Full Flow is just a few apps away" : count <= 10 ? "You are almost at flow mastery!" : count <= 25 ? "You're flowing nearly everywhere!" : "You are always in flow state!";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkReviewNudgeEligibility() {
        int currentVersionCode = currentVersionCode();
        if (this.reviewNudgeRepository.isModalEligible(currentVersionCode) && this.reviewNudgeSlot.claim(currentVersionCode) && this._showReviewNudge.mo15491d(Boolean.FALSE, Boolean.TRUE)) {
            if (this.customerIoInAppPresence.isMessageVisible()) {
                hideReviewNudgeForInAppMessage();
            } else {
                this.reviewNudgeNotificationDismisser.dismiss();
                AnalyticsInteractor.capture$default(this.analyticsInteractor, AnalyticsEvent.ReviewAnalyticsEvent.FlowReviewModalShown.INSTANCE, null, null, null, null, 30, null);
            }
        }
    }

    private final int currentVersionCode() {
        Integer intOrNull = StringsKt.toIntOrNull(SharedBuildConfig.INSTANCE.getVersionCode());
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalDate dateForEntity(TranscriptionHistoryEntity entity) {
        LocalDate localDate = Instant.ofEpochMilli(entity.getCreatedAt()).atZone(ZoneId.systemDefault()).toLocalDate();
        localDate.getClass();
        return localDate;
    }

    private final AnalyticsEvent.EducationAnalyticsEvent educationCardDismissedEvent(String cardId) {
        int hashCode = cardId.hashCode();
        if (hashCode == -504376059) {
            if (cardId.equals("snooze_bubble")) {
                return AnalyticsEvent.EducationAnalyticsEvent.BubbleSnoozeDismissed.INSTANCE;
            }
            return null;
        }
        if (hashCode == 1208492663) {
            if (cardId.equals("resize_bubble")) {
                return AnalyticsEvent.EducationAnalyticsEvent.BubbleSizeDismissed.INSTANCE;
            }
            return null;
        }
        if (hashCode == 1750220092 && cardId.equals("start_dictating")) {
            return AnalyticsEvent.EducationAnalyticsEvent.HowItWorksDismissed.INSTANCE;
        }
        return null;
    }

    private final AnalyticsEvent.EducationAnalyticsEvent educationCardShownEvent(String cardId) {
        int hashCode = cardId.hashCode();
        if (hashCode == -504376059) {
            if (cardId.equals("snooze_bubble")) {
                return AnalyticsEvent.EducationAnalyticsEvent.BubbleSnoozeShown.INSTANCE;
            }
            return null;
        }
        if (hashCode == 1208492663) {
            if (cardId.equals("resize_bubble")) {
                return AnalyticsEvent.EducationAnalyticsEvent.BubbleSizeShown.INSTANCE;
            }
            return null;
        }
        if (hashCode == 1750220092 && cardId.equals("start_dictating")) {
            return AnalyticsEvent.EducationAnalyticsEvent.HowItWorksShown.INSTANCE;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideReviewNudgeForInAppMessage() {
        if (!((Boolean) this._showFeedbackDialog.getValue()).booleanValue() && this._showReviewNudge.mo15491d(Boolean.TRUE, Boolean.FALSE)) {
            this.reviewNudgeSlot.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String labelForDate(LocalDate date, LocalDate today, LocalDate yesterday) {
        if (Intrinsics.m14858c(date, today)) {
            return "Today";
        }
        if (Intrinsics.m14858c(date, yesterday)) {
            return "Yesterday";
        }
        String format = date.format(date.getYear() == today.getYear() ? DATE_FORMATTER_CURRENT_YEAR : DATE_FORMATTER);
        format.getClass();
        return format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String milestoneForWordCount(int count) {
        if (count <= 0) {
            return "Start dictating to track your progress.";
        }
        for (we2 we2Var : MILESTONE_BINS) {
            if (count <= we2Var.f41389a) {
                int i = count / we2Var.f41390b;
                String str = we2Var.f41391c;
                if (i != 1) {
                    str = str.concat("s");
                }
                return db0.m9161k("You've written ", NUMBER_FORMAT.format(Integer.valueOf(i)), " ", str, "!");
            }
        }
        ag5.m249m("Collection contains no element matching the predicate.");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC0558o pagedTranscripts$lambda$0(HomeViewModel homeViewModel) {
        return homeViewModel.transcribeRepository.transcriptionPagingSource();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean reviewNudgeSlot$lambda$0(HomeViewModel homeViewModel) {
        return homeViewModel.customerIoInAppPresence.isMessageVisible();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String weeksTaglineFor(int weeks) {
        switch (weeks) {
            case 0:
                return "Welcome!";
            case 1:
                return "You are off to a great start!";
            case 2:
                return "Two weeks down, many more ahead";
            case 3:
                return "Three weeks in, getting stronger.";
            case 4:
                return "One month straight? Amazing.";
            case 5:
                return "We see a good habit taking shape!";
            case 6:
                return "Consistency is your superpower.";
            case 7:
                return "You are truly on fire.";
            case 8:
                return "You are unstoppable.";
            case 9:
                return "Becoming a living legend.";
            case 10:
                return "Double digits, going strong.";
            case 11:
                return "Habits forming, results showing.";
            case 12:
                return "Three months of solid productivity.";
            case 13:
                return "You are a Flow master.";
            case 14:
                return "Time to get your friends in on this.";
            case 15:
                return "15 is Flow's favorite number.";
            case 16:
                return "Four months? A true Flow god.";
            default:
                return "You are a Flow legend.";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String wpmTaglineFor(int wpm) {
        return wpm < 40 ? "Use Flow more to see your WPM improve" : wpm < 75 ? "Faster than 90% of typers" : wpm < 85 ? "Faster than 95% of typers" : wpm < 95 ? "Faster than 97% of typers" : wpm < 105 ? "Top 5% of all Flow users" : wpm < 125 ? "Top 3% of all Flow users" : wpm < 135 ? "Top 2% of all Flow users" : "Top 1% of all Flow users";
    }

    public final void addActionCard(ActionCard actionCard) {
        Object value;
        List list;
        actionCard.getClass();
        MutableStateFlow<List<ActionCard>> mutableStateFlow = this._actionCards;
        do {
            value = mutableStateFlow.getValue();
            list = (List) value;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((ActionCard) it.next()).getClass() == actionCard.getClass()) {
                        break;
                    }
                }
            }
            list = CollectionsKt.m14778i0(CollectionsKt.m14771b0(list, actionCard), new Comparator() { // from class: com.wispr.ui.home.HomeViewModel$addActionCard$lambda$0$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return Integer.valueOf(((ActionCard) t).getDisplayOrder()).compareTo(Integer.valueOf(((ActionCard) t2).getDisplayOrder()));
                }
            });
        } while (!mutableStateFlow.mo15491d(value, list));
    }

    public final void clearPlayReviewPending$ui() {
        this._pendingPlayReview.setValue(Boolean.FALSE);
    }

    public final void copyTranscriptText(String text, Context context) {
        text.getClass();
        context.getClass();
        Object systemService = context.getSystemService("clipboard");
        systemService.getClass();
        ((ClipboardManager) systemService).setPrimaryClip(SensitiveClipKt.sensitivePlainTextClip("Transcript", text));
    }

    public final void deleteTranscription(String id) {
        id.getClass();
        dk0 m11349a = fp6.m11349a(this);
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        BuildersKt.m15240d(m11349a, DefaultIoScheduler.f29260e, null, new HomeViewModel$deleteTranscription$1(this, id, null), 2);
    }

    public final void dismissEducationCard(String cardId) {
        Object value;
        cardId.getClass();
        MutableStateFlow<Set<String>> mutableStateFlow = this._dismissedEducationCardIds;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, oj5.m17602g(cardId, (Set) value)));
        this.sharedPrefsManager.putStringSet(PreferenceKeys.KEY_DISMISSED_EDUCATION_CARD_IDS, (Set) this._dismissedEducationCardIds.getValue());
        AnalyticsEvent.EducationAnalyticsEvent educationCardDismissedEvent = educationCardDismissedEvent(cardId);
        if (educationCardDismissedEvent != null) {
            AnalyticsInteractor.capture$default(this.analyticsInteractor, educationCardDismissedEvent, null, null, null, null, 30, null);
        }
    }

    public final void dismissReviewNudge() {
        this.reviewNudgeSlot.settle();
        MutableStateFlow<Boolean> mutableStateFlow = this._showReviewNudge;
        Boolean bool = Boolean.FALSE;
        mutableStateFlow.setValue(bool);
        this._showFeedbackDialog.setValue(bool);
        this.reviewNudgeRepository.persistDismissal();
        this.reviewNudgeNotificationDismisser.dismiss();
    }

    public final void dismissStylePersonalizationCard() {
        this.stylesInteractor.dismissHomeCard();
    }

    public final StateFlow<List<ActionCard>> getActionCards() {
        return this.actionCards;
    }

    public final List<InsightPagerItem> getInsightsPagerItems() {
        return this.insightsPagerItems;
    }

    public final Flow<C0555l> getPagedTranscripts() {
        return this.pagedTranscripts;
    }

    public final StateFlow<Boolean> getPendingPlayReview$ui() {
        return this.pendingPlayReview;
    }

    public final Flow<Unit> getPlayReviewFlowRequests$ui() {
        return this.playReviewFlowRequests;
    }

    public final StateFlow<Set<String>> getRetryingTranscriptionIds() {
        return this.retryingTranscriptionIds;
    }

    public final StateFlow<Boolean> getShowEducationCards() {
        return this.showEducationCards;
    }

    public final StateFlow<Boolean> getShowFeedbackDialog() {
        return this.showFeedbackDialog;
    }

    public final StateFlow<Boolean> getShowReviewNudge() {
        return this.showReviewNudge;
    }

    public final StateFlow<Boolean> getShowStylePersonalizationCard() {
        return this.showStylePersonalizationCard;
    }

    public final StateFlow<HomeSummaryState> getSummaryState() {
        return this.summaryState;
    }

    public final SharedFlow<String> getUserMessage() {
        return this.userMessage;
    }

    public final StateFlow<List<EducationCardContent>> getVisibleEducationCards() {
        return this.visibleEducationCards;
    }

    public final boolean isAccessibilityRecoverySurfacingEnabled() {
        return this.analyticsInteractor.isAccessibilityRecoverySurfacingEnabled();
    }

    public final StateFlow<Boolean> isSendingFeedback() {
        return this.isSendingFeedback;
    }

    public final void markPlayReviewPending$ui() {
        this._pendingPlayReview.setValue(Boolean.TRUE);
    }

    @Override // p000.dp6
    public void onCleared() {
        super.onCleared();
        this.transcribeInteractor.cleanup();
        this._playReviewFlowRequests.mo12713k(null);
    }

    public final void onDismissFeedbackDialog() {
        this._showFeedbackDialog.setValue(Boolean.FALSE);
        if (this.customerIoInAppPresence.isMessageVisible()) {
            hideReviewNudgeForInAppMessage();
        }
    }

    public final void onLeaveFeedbackTapped() {
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.ReviewAnalyticsEvent.FlowReviewCtaTapped(xp5.m20985q(AnalyticsEvent.Property.CTA.getKey(), "leave_feedback")), null, null, null, null, 30, null);
    }

    public final void onRate5StarsTapped() {
        this.reviewNudgeSlot.settle();
        MutableStateFlow<Boolean> mutableStateFlow = this._showReviewNudge;
        Boolean bool = Boolean.FALSE;
        mutableStateFlow.setValue(bool);
        this._showFeedbackDialog.setValue(bool);
        this.reviewNudgeRepository.persistDismissal();
        this._playReviewFlowRequests.mo12711d(Unit.f27308a);
        this.reviewNudgeNotificationDismisser.dismiss();
    }

    public final void onRecoveryCardState(boolean surfaced) {
        if (!surfaced || this.recoveryCardImpressionLatched) {
            return;
        }
        this.recoveryCardImpressionLatched = true;
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.DiagnosticsEvent.RecoveryCardShown(C3248c.m14838f(new Pair("kind", "service_unresponsive"), new Pair("surface", MonetizationViewModel.ENTRY_HOME_CARD))), null, null, null, null, 30, null);
    }

    public final void onShowFeedbackDialog() {
        this._showFeedbackDialog.setValue(Boolean.TRUE);
    }

    public final void onSubmitFeedback(String feedback) {
        feedback.getClass();
        String m18068D = pw5.m18068D(ReviewNudgeRepository.FEEDBACK_MAX_LENGTH, feedback);
        dk0 m11349a = fp6.m11349a(this);
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        BuildersKt.m15240d(m11349a, DefaultIoScheduler.f29260e, null, new HomeViewModel$onSubmitFeedback$1(this, m18068D, null), 2);
    }

    public final void recordPlayReviewOutcome$ui(boolean shown, boolean success, String suppressionHint) {
        suppressionHint.getClass();
        if (this.playReviewOutcomeReported.compareAndSet(false, true)) {
            if (shown) {
                AnalyticsInteractor.capture$default(this.analyticsInteractor, AnalyticsEvent.ReviewAnalyticsEvent.AndroidPlayStoreReviewModalShown.INSTANCE, null, null, null, null, 30, null);
            }
            AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.ReviewAnalyticsEvent.FlowReviewCtaTapped(C3248c.m14838f(new Pair(AnalyticsEvent.Property.CTA.getKey(), "rate"), new Pair(AnalyticsEvent.Property.EVENT_TYPE.getKey(), (shown && success) ? "completed" : "failed"), new Pair("shown", Boolean.valueOf(shown)), new Pair("success", Boolean.valueOf(success)), new Pair("suppression_hint", suppressionHint))), null, null, null, null, 30, null);
            return;
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "recordPlayReviewOutcome called twice; ignoring (shown=" + shown + ", success=" + success + ")", (Throwable) null, 4, (Object) null);
    }

    public final void removeActionCard(ActionCard actionCard) {
        Object value;
        ArrayList arrayList;
        actionCard.getClass();
        MutableStateFlow<List<ActionCard>> mutableStateFlow = this._actionCards;
        do {
            value = mutableStateFlow.getValue();
            arrayList = new ArrayList();
            for (Object obj : (List) value) {
                if (((ActionCard) obj).getClass() != actionCard.getClass()) {
                    arrayList.add(obj);
                }
            }
        } while (!mutableStateFlow.mo15491d(value, arrayList));
    }

    public final void removeActionCardsByClass(nz2 kClass) {
        Object value;
        List list;
        kClass.getClass();
        MutableStateFlow<List<ActionCard>> mutableStateFlow = this._actionCards;
        do {
            value = mutableStateFlow.getValue();
            list = (List) value;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.m14858c(f35.f17688a.getOrCreateKotlinClass(((ActionCard) it.next()).getClass()), kClass)) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (!Intrinsics.m14858c(f35.f17688a.getOrCreateKotlinClass(((ActionCard) obj).getClass()), kClass)) {
                                arrayList.add(obj);
                            }
                        }
                        list = arrayList;
                    }
                }
            }
        } while (!mutableStateFlow.mo15491d(value, list));
    }

    public final void retryTranscription(TranscriptionHistoryEntity entity) {
        entity.getClass();
        if (this.inFlightRetries.claim(entity.getId())) {
            dk0 m11349a = fp6.m11349a(this);
            DefaultScheduler defaultScheduler = Dispatchers.f28594a;
            BuildersKt.m15240d(m11349a, DefaultIoScheduler.f29260e, null, new HomeViewModel$retryTranscription$1(entity, this, null), 2);
        }
    }

    public final void trackEducationCardShown(String cardId) {
        cardId.getClass();
        AnalyticsEvent.EducationAnalyticsEvent educationCardShownEvent = educationCardShownEvent(cardId);
        if (educationCardShownEvent != null) {
            AnalyticsInteractor.capture$default(this.analyticsInteractor, educationCardShownEvent, null, null, null, null, 30, null);
        }
    }

    public final void triggerReviewNudgeFromNotification() {
        AnalyticsInteractor.capture$default(this.analyticsInteractor, AnalyticsEvent.ReviewAnalyticsEvent.FlowReviewPushNotificationTapped.INSTANCE, null, null, null, null, 30, null);
        if (this.reviewNudgeRepository.isDismissed()) {
            return;
        }
        MutableStateFlow<Boolean> mutableStateFlow = this._showReviewNudge;
        Boolean bool = Boolean.FALSE;
        if (mutableStateFlow.mo15491d(bool, Boolean.TRUE)) {
            if (!this.reviewNudgeSlot.claim(currentVersionCode())) {
                this._showReviewNudge.setValue(bool);
            } else if (this.customerIoInAppPresence.isMessageVisible()) {
                hideReviewNudgeForInAppMessage();
            } else {
                AnalyticsInteractor.capture$default(this.analyticsInteractor, AnalyticsEvent.ReviewAnalyticsEvent.FlowReviewModalShown.INSTANCE, null, null, null, null, 30, null);
            }
        }
    }

    public final void upsertActionCard(nz2 family, ActionCard card) {
        Object value;
        List list;
        family.getClass();
        MutableStateFlow<List<ActionCard>> mutableStateFlow = this._actionCards;
        do {
            value = mutableStateFlow.getValue();
            list = (List) value;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!family.isInstance((ActionCard) obj)) {
                    arrayList.add(obj);
                }
            }
            if (card != null || arrayList.size() != list.size()) {
                list = card == null ? arrayList : CollectionsKt.m14778i0(CollectionsKt.m14771b0(arrayList, card), new Comparator() { // from class: com.wispr.ui.home.HomeViewModel$upsertActionCard$lambda$0$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return Integer.valueOf(((ActionCard) t).getDisplayOrder()).compareTo(Integer.valueOf(((ActionCard) t2).getDisplayOrder()));
                    }
                });
            }
        } while (!mutableStateFlow.mo15491d(value, list));
    }

    @Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u001c\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/ui/home/HomeViewModel$Companion;", "", "<init>", "()V", "", "Lcom/wispr/ui/home/EducationCardContent;", "allEducationCards", "Ljava/util/List;", "getAllEducationCards", "()Ljava/util/List;", "", "EDUCATION_CARD_1_VIDEO_URL", "Ljava/lang/String;", "EDUCATION_CARD_2_VIDEO_URL", "EDUCATION_CARD_3_VIDEO_URL", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "DATE_FORMATTER", "Ljava/time/format/DateTimeFormatter;", "DATE_FORMATTER_CURRENT_YEAR", "Ljava/text/NumberFormat;", "NUMBER_FORMAT", "Ljava/text/NumberFormat;", "Lwe2;", "MILESTONE_BINS", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<EducationCardContent> getAllEducationCards() {
            return HomeViewModel.allEducationCards;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel_Factory.java =====
package com.wispr.p010ui.home;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.customerio.CustomerIoInAppPresence;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.retention.LocalDataRetentionRepository;
import com.wispr.data.styles.StylesInteractor;
import com.wispr.payment.wordlimit.WordLimitEngine;
import com.wispr.review.ReviewNudgeNotificationDismisser;
import com.wispr.review.ReviewNudgeRepository;
import com.wispr.support.repository.SupportRepository;
import com.wispr.transcription.TranscribeInteractor;
import com.wispr.transcription.TranscribeRepository;
import p000.xw4;

/* loaded from: classes3.dex */
public final class HomeViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 customerIoInAppPresenceProvider;
    private final xw4 localDataRetentionRepositoryProvider;
    private final xw4 reviewNudgeNotificationDismisserProvider;
    private final xw4 reviewNudgeRepositoryProvider;
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 stylesInteractorProvider;
    private final xw4 supportRepositoryProvider;
    private final xw4 transcribeInteractorProvider;
    private final xw4 transcribeRepositoryProvider;
    private final xw4 wordLimitEngineProvider;

    private HomeViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8, xw4 xw4Var9, xw4 xw4Var10, xw4 xw4Var11) {
        this.transcribeRepositoryProvider = xw4Var;
        this.localDataRetentionRepositoryProvider = xw4Var2;
        this.transcribeInteractorProvider = xw4Var3;
        this.analyticsInteractorProvider = xw4Var4;
        this.sharedPrefsManagerProvider = xw4Var5;
        this.reviewNudgeRepositoryProvider = xw4Var6;
        this.reviewNudgeNotificationDismisserProvider = xw4Var7;
        this.supportRepositoryProvider = xw4Var8;
        this.stylesInteractorProvider = xw4Var9;
        this.wordLimitEngineProvider = xw4Var10;
        this.customerIoInAppPresenceProvider = xw4Var11;
    }

    public static HomeViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8, xw4 xw4Var9, xw4 xw4Var10, xw4 xw4Var11) {
        return new HomeViewModel_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6, xw4Var7, xw4Var8, xw4Var9, xw4Var10, xw4Var11);
    }

    public static HomeViewModel newInstance(TranscribeRepository transcribeRepository, LocalDataRetentionRepository localDataRetentionRepository, TranscribeInteractor transcribeInteractor, AnalyticsInteractor analyticsInteractor, SharedPrefsManager sharedPrefsManager, ReviewNudgeRepository reviewNudgeRepository, ReviewNudgeNotificationDismisser reviewNudgeNotificationDismisser, SupportRepository supportRepository, StylesInteractor stylesInteractor, WordLimitEngine wordLimitEngine, CustomerIoInAppPresence customerIoInAppPresence) {
        return new HomeViewModel(transcribeRepository, localDataRetentionRepository, transcribeInteractor, analyticsInteractor, sharedPrefsManager, reviewNudgeRepository, reviewNudgeNotificationDismisser, supportRepository, stylesInteractor, wordLimitEngine, customerIoInAppPresence);
    }

    @Override // p000.yw4
    public HomeViewModel get() {
        return newInstance((TranscribeRepository) this.transcribeRepositoryProvider.get(), (LocalDataRetentionRepository) this.localDataRetentionRepositoryProvider.get(), (TranscribeInteractor) this.transcribeInteractorProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (ReviewNudgeRepository) this.reviewNudgeRepositoryProvider.get(), (ReviewNudgeNotificationDismisser) this.reviewNudgeNotificationDismisserProvider.get(), (SupportRepository) this.supportRepositoryProvider.get(), (StylesInteractor) this.stylesInteractorProvider.get(), (WordLimitEngine) this.wordLimitEngineProvider.get(), (CustomerIoInAppPresence) this.customerIoInAppPresenceProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel_HiltModules.java =====
package com.wispr.p010ui.home;

import p000.dp6;

/* loaded from: classes3.dex */
public final class HomeViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(HomeViewModel homeViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private HomeViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.home;

/* loaded from: classes3.dex */
public final class HomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static HomeViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.home.HomeViewModel";
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.home;

import com.wispr.p010ui.home.HomeViewModel_HiltModules;
import p000.xe2;
import p000.xw4;

/* loaded from: classes3.dex */
public final class HomeViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static HomeViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return xe2.f42295a;
    }

    public static boolean provide() {
        return HomeViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/home/HomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.home;

/* loaded from: classes3.dex */
public final class HomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static HomeViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.home.HomeViewModel";
}

// ===== FILE: com/wispr/p010ui/home/InFlightRetries.java =====
package com.wispr.p010ui.home;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.oj5;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0007R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/home/InFlightRetries;", "", "<init>", "()V", "_ids", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "ids", "Lkotlinx/coroutines/flow/StateFlow;", "getIds", "()Lkotlinx/coroutines/flow/StateFlow;", "claim", "", DiagnosticsEntry.ID_KEY, "release", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class InFlightRetries {
    public static final int $stable = 0;
    private final MutableStateFlow<Set<String>> _ids;
    private final StateFlow<Set<String>> ids;

    public InFlightRetries() {
        MutableStateFlow<Set<String>> m15518a = StateFlowKt.m15518a(EmptySet.f27313d);
        this._ids = m15518a;
        this.ids = FlowKt.m15459b(m15518a);
    }

    public final boolean claim(String id) {
        Set set;
        id.getClass();
        do {
            set = (Set) this._ids.getValue();
            if (set.contains(id)) {
                return false;
            }
        } while (!this._ids.mo15491d(set, oj5.m17602g(id, set)));
        return true;
    }

    public final StateFlow<Set<String>> getIds() {
        return this.ids;
    }

    public final void release(String id) {
        Object value;
        id.getClass();
        MutableStateFlow<Set<String>> mutableStateFlow = this._ids;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, oj5.m17600e(id, (Set) value)));
    }
}

// ===== FILE: com/wispr/p010ui/home/InsightPagerItem.java =====
package com.wispr.p010ui.home;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000bÊ\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/home/InsightPagerItem;", "", "<init>", "()V", "TotalProgress", "Weeks", "Apps", "WPM", "Lcom/wispr/ui/home/InsightPagerItem$Apps;", "Lcom/wispr/ui/home/InsightPagerItem$TotalProgress;", "Lcom/wispr/ui/home/InsightPagerItem$WPM;", "Lcom/wispr/ui/home/InsightPagerItem$Weeks;", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class InsightPagerItem {
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/home/InsightPagerItem$Apps;", "Lcom/wispr/ui/home/InsightPagerItem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Apps extends InsightPagerItem {
        public static final int $stable = 0;
        public static final Apps INSTANCE = new Apps();

        private Apps() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Apps);
        }

        public int hashCode() {
            return -624721803;
        }

        public String toString() {
            return "Apps";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/home/InsightPagerItem$TotalProgress;", "Lcom/wispr/ui/home/InsightPagerItem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class TotalProgress extends InsightPagerItem {
        public static final int $stable = 0;
        public static final TotalProgress INSTANCE = new TotalProgress();

        private TotalProgress() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof TotalProgress);
        }

        public int hashCode() {
            return 373021422;
        }

        public String toString() {
            return "TotalProgress";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/home/InsightPagerItem$WPM;", "Lcom/wispr/ui/home/InsightPagerItem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class WPM extends InsightPagerItem {
        public static final int $stable = 0;
        public static final WPM INSTANCE = new WPM();

        private WPM() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof WPM);
        }

        public int hashCode() {
            return 2058077777;
        }

        public String toString() {
            return "WPM";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/home/InsightPagerItem$Weeks;", "Lcom/wispr/ui/home/InsightPagerItem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Weeks extends InsightPagerItem {
        public static final int $stable = 0;
        public static final Weeks INSTANCE = new Weeks();

        private Weeks() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Weeks);
        }

        public int hashCode() {
            return 2128439644;
        }

        public String toString() {
            return "Weeks";
        }
    }

    public /* synthetic */ InsightPagerItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private InsightPagerItem() {
    }
}

// ===== FILE: com/wispr/p010ui/home/InvisibleSettingComposableKt.java =====
package com.wispr.p010ui.home;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.p010ui.composable.SettingItemComposableKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000.AbstractC3839wo;
import p000.C3819w4;
import p000.a60;
import p000.av3;
import p000.ch2;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.nf4;
import p000.nx3;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.sj2;
import p000.t05;
import p000.vo0;
import p000.xo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a+\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"", "isChecked", "Lkotlin/Function1;", "", "onCheckChanged", "InvisibleSettingComposable", "(ZLkotlin/jvm/functions/Function1;Lyo0;I)V", "InvisibleSettingPreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class InvisibleSettingComposableKt {
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0103, code lost:
    
        if (r3 == p000.xo0.f42596a) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InvisibleSettingComposable(boolean z, Function1<? super Boolean, Unit> function1, yo0 yo0Var, int i) {
        int i2;
        int i3;
        Object obj;
        function1.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1164785394);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11834g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function1) ? 32 : 16;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            float wideFontTextWidth = DimenKt.getWideFontTextWidth();
            xu3 xu3Var = xu3.f42743d;
            av3 m628g = AbstractC0119b.m628g(AbstractC0119b.m640s(xu3Var, wideFontTextWidth), 100.0f);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m17272q = nx3.m17272q(qa7.m18207Q(m628g, dpSize.m22707getExtraSmallD9Ej5fM()), ColorKt.getPrimary300(), f95.m10457b(22.0f));
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 54);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m17272q);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            h76.m12055d("Idle state icon will be:", AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 260.0f, 11), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 54, 0, 262140);
            boolean z2 = (i2 & 112) == 32;
            Object m11815Q = gp0Var.m11815Q();
            int i4 = 3;
            if (!z2) {
                obj = m11815Q;
            }
            a60 a60Var = new a60(i4);
            a60Var.f162e = function1;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(a60Var);
            obj = a60Var;
            i3 = 2;
            SettingItemComposableKt.SettingItemComposable(null, z, "INVISIBLE", null, (Function1) obj, gp0Var, ((i2 << 3) & 112) | 384, 9);
            gp0Var.m11854q(true);
        } else {
            i3 = 2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3819w4 c3819w4 = new C3819w4(i3);
            c3819w4.f40969e = z;
            c3819w4.f40970i = function1;
            c3819w4.f40971v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3819w4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvisibleSettingComposable$lambda$0$0$0(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(z));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvisibleSettingComposable$lambda$1(boolean z, Function1 function1, int i, yo0 yo0Var, int i2) {
        InvisibleSettingComposable(z, function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void InvisibleSettingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1490819352);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new ch2(11);
                gp0Var.m11851o0(m11815Q);
            }
            InvisibleSettingComposable(true, (Function1) m11815Q, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(7);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvisibleSettingPreview$lambda$0$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvisibleSettingPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        InvisibleSettingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/RetryFailureMessage.java =====
package com.wispr.p010ui.home;

import com.wispr.data.privacy.AudioSharingTelemetry;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/ui/home/RetryFailureMessage;", "", AudioSharingTelemetry.Content.TEXT, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getText", "()Ljava/lang/String;", "TOO_LONG", "GENERIC", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class RetryFailureMessage {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ RetryFailureMessage[] $VALUES;
    private final String text;
    public static final RetryFailureMessage TOO_LONG = new RetryFailureMessage("TOO_LONG", 0, "Retry failed. This recording is too long to transcribe again.");
    public static final RetryFailureMessage GENERIC = new RetryFailureMessage("GENERIC", 1, "Retry failed. Please try again.");

    private static final /* synthetic */ RetryFailureMessage[] $values() {
        return new RetryFailureMessage[]{TOO_LONG, GENERIC};
    }

    static {
        RetryFailureMessage[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private RetryFailureMessage(String str, int i, String str2) {
        this.text = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static RetryFailureMessage valueOf(String str) {
        return (RetryFailureMessage) Enum.valueOf(RetryFailureMessage.class, str);
    }

    public static RetryFailureMessage[] values() {
        return (RetryFailureMessage[]) $VALUES.clone();
    }

    public final String getText() {
        return this.text;
    }
}

// ===== FILE: com/wispr/p010ui/home/RetryRowUpdate.java =====
package com.wispr.p010ui.home;

import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.data.transcription.ServerTranscriptionStats;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003Jl\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010$J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aÊ\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0000¨\u0006+"}, m14736d2 = {"Lcom/wispr/ui/home/RetryRowUpdate;", "", AudioSharingTelemetry.Content.TEXT, "", "asrText", "llmText", "status", "detectedLanguage", "audioDuration", "", "serverFinalizedText", "serverStats", "Lcom/wispr/data/transcription/ServerTranscriptionStats;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lcom/wispr/data/transcription/ServerTranscriptionStats;)V", "getText", "()Ljava/lang/String;", "getAsrText", "getLlmText", "getStatus", "getDetectedLanguage", "getAudioDuration", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getServerFinalizedText", "getServerStats", "()Lcom/wispr/data/transcription/ServerTranscriptionStats;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lcom/wispr/data/transcription/ServerTranscriptionStats;)Lcom/wispr/ui/home/RetryRowUpdate;", "equals", "", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RetryRowUpdate {
    public static final int $stable = 8;
    private final String asrText;
    private final Double audioDuration;
    private final String detectedLanguage;
    private final String llmText;
    private final String serverFinalizedText;
    private final ServerTranscriptionStats serverStats;
    private final String status;
    private final String text;

    public RetryRowUpdate(String str, String str2, String str3, String str4, String str5, Double d, String str6, ServerTranscriptionStats serverTranscriptionStats) {
        str4.getClass();
        this.text = str;
        this.asrText = str2;
        this.llmText = str3;
        this.status = str4;
        this.detectedLanguage = str5;
        this.audioDuration = d;
        this.serverFinalizedText = str6;
        this.serverStats = serverTranscriptionStats;
    }

    public static /* synthetic */ RetryRowUpdate copy$default(RetryRowUpdate retryRowUpdate, String str, String str2, String str3, String str4, String str5, Double d, String str6, ServerTranscriptionStats serverTranscriptionStats, int i, Object obj) {
        if ((i & 1) != 0) {
            str = retryRowUpdate.text;
        }
        if ((i & 2) != 0) {
            str2 = retryRowUpdate.asrText;
        }
        if ((i & 4) != 0) {
            str3 = retryRowUpdate.llmText;
        }
        if ((i & 8) != 0) {
            str4 = retryRowUpdate.status;
        }
        if ((i & 16) != 0) {
            str5 = retryRowUpdate.detectedLanguage;
        }
        if ((i & 32) != 0) {
            d = retryRowUpdate.audioDuration;
        }
        if ((i & 64) != 0) {
            str6 = retryRowUpdate.serverFinalizedText;
        }
        if ((i & 128) != 0) {
            serverTranscriptionStats = retryRowUpdate.serverStats;
        }
        String str7 = str6;
        ServerTranscriptionStats serverTranscriptionStats2 = serverTranscriptionStats;
        String str8 = str5;
        Double d2 = d;
        return retryRowUpdate.copy(str, str2, str3, str4, str8, d2, str7, serverTranscriptionStats2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAsrText() {
        return this.asrText;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLlmText() {
        return this.llmText;
    }

    /* renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDetectedLanguage() {
        return this.detectedLanguage;
    }

    /* renamed from: component6, reason: from getter */
    public final Double getAudioDuration() {
        return this.audioDuration;
    }

    /* renamed from: component7, reason: from getter */
    public final String getServerFinalizedText() {
        return this.serverFinalizedText;
    }

    /* renamed from: component8, reason: from getter */
    public final ServerTranscriptionStats getServerStats() {
        return this.serverStats;
    }

    public final RetryRowUpdate copy(String text, String asrText, String llmText, String status, String detectedLanguage, Double audioDuration, String serverFinalizedText, ServerTranscriptionStats serverStats) {
        status.getClass();
        return new RetryRowUpdate(text, asrText, llmText, status, detectedLanguage, audioDuration, serverFinalizedText, serverStats);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetryRowUpdate)) {
            return false;
        }
        RetryRowUpdate retryRowUpdate = (RetryRowUpdate) other;
        return Intrinsics.m14858c(this.text, retryRowUpdate.text) && Intrinsics.m14858c(this.asrText, retryRowUpdate.asrText) && Intrinsics.m14858c(this.llmText, retryRowUpdate.llmText) && Intrinsics.m14858c(this.status, retryRowUpdate.status) && Intrinsics.m14858c(this.detectedLanguage, retryRowUpdate.detectedLanguage) && Intrinsics.m14858c(this.audioDuration, retryRowUpdate.audioDuration) && Intrinsics.m14858c(this.serverFinalizedText, retryRowUpdate.serverFinalizedText) && Intrinsics.m14858c(this.serverStats, retryRowUpdate.serverStats);
    }

    public final String getAsrText() {
        return this.asrText;
    }

    public final Double getAudioDuration() {
        return this.audioDuration;
    }

    public final String getDetectedLanguage() {
        return this.detectedLanguage;
    }

    public final String getLlmText() {
        return this.llmText;
    }

    public final String getServerFinalizedText() {
        return this.serverFinalizedText;
    }

    public final ServerTranscriptionStats getServerStats() {
        return this.serverStats;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.asrText;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.llmText;
        int m20974f = xp5.m20974f((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, this.status, 31);
        String str4 = this.detectedLanguage;
        int hashCode3 = (m20974f + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.audioDuration;
        int hashCode4 = (hashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        String str5 = this.serverFinalizedText;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ServerTranscriptionStats serverTranscriptionStats = this.serverStats;
        return hashCode5 + (serverTranscriptionStats != null ? serverTranscriptionStats.hashCode() : 0);
    }

    public String toString() {
        String str = this.text;
        String str2 = this.asrText;
        String str3 = this.llmText;
        String str4 = this.status;
        String str5 = this.detectedLanguage;
        Double d = this.audioDuration;
        String str6 = this.serverFinalizedText;
        ServerTranscriptionStats serverTranscriptionStats = this.serverStats;
        StringBuilder m11491m = AbstractC2387g.m11491m("RetryRowUpdate(text=", str, ", asrText=", str2, ", llmText=");
        xp5.m20992x(m11491m, str3, ", status=", str4, ", detectedLanguage=");
        m11491m.append(str5);
        m11491m.append(", audioDuration=");
        m11491m.append(d);
        m11491m.append(", serverFinalizedText=");
        m11491m.append(str6);
        m11491m.append(", serverStats=");
        m11491m.append(serverTranscriptionStats);
        m11491m.append(")");
        return m11491m.toString();
    }
}
