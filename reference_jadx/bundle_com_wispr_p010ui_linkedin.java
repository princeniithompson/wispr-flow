
// ===== FILE: com/wispr/p010ui/linkedin/C2071x1448da25.java =====
package com.wispr.p010ui.linkedin;

/* renamed from: com.wispr.ui.linkedin.LinkedInConnectViewModel_HiltModules_BindsModule_Binds_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2071x1448da25 {
    static LinkedInConnectViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.linkedin.LinkedInConnectViewModel";
}

// ===== FILE: com/wispr/p010ui/linkedin/C2072x735210d1.java =====
package com.wispr.p010ui.linkedin;

/* renamed from: com.wispr.ui.linkedin.LinkedInConnectViewModel_HiltModules_KeyModule_Provide_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2072x735210d1 {
    static LinkedInConnectViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.linkedin.LinkedInConnectViewModel";
}

// ===== FILE: com/wispr/p010ui/linkedin/C2073x10e4fe8d.java =====
package com.wispr.p010ui.linkedin;

/* renamed from: com.wispr.ui.linkedin.LinkedInOutcomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2073x10e4fe8d {
    static LinkedInOutcomeViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.linkedin.LinkedInOutcomeViewModel";
}

// ===== FILE: com/wispr/p010ui/linkedin/C2074x6fee3539.java =====
package com.wispr.p010ui.linkedin;

/* renamed from: com.wispr.ui.linkedin.LinkedInOutcomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2074x6fee3539 {
    static LinkedInOutcomeViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.linkedin.LinkedInOutcomeViewModel";
}

// ===== FILE: com/wispr/p010ui/linkedin/ComposableSingletons$LinkedInCardArtworkKt.java =====
package com.wispr.p010ui.linkedin;

import androidx.compose.runtime.internal.C0303a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.gp0;
import p000.xn0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$LinkedInCardArtworkKt {
    public static final ComposableSingletons$LinkedInCardArtworkKt INSTANCE = new ComposableSingletons$LinkedInCardArtworkKt();
    private static Function2<yo0, Integer, Unit> lambda$1286445303 = new C0303a(false, 1286445303, new xn0(22));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1286445303$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            LinkedInCardArtworkKt.LinkedInCardArtworkFallback(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1286445303$ui() {
        return lambda$1286445303;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInCardArtworkKt$LinkedInCardArtwork$2$1.java =====
package com.wispr.p010ui.linkedin;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.linkedin.LinkedInCardArtworkKt$LinkedInCardArtwork$2$1", m19201f = "LinkedInCardArtwork.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_TAJIK_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class LinkedInCardArtworkKt$LinkedInCardArtwork$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14341d;

    /* renamed from: e */
    public final /* synthetic */ uy3 f14342e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInCardArtworkKt$LinkedInCardArtwork$2$1(uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14342e = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new LinkedInCardArtworkKt$LinkedInCardArtwork$2$1(this.f14342e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LinkedInCardArtworkKt$LinkedInCardArtwork$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean LinkedInCardArtwork$lambda$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14341d;
        uy3 uy3Var = this.f14342e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            LinkedInCardArtwork$lambda$1 = LinkedInCardArtworkKt.LinkedInCardArtwork$lambda$1(uy3Var);
            if (LinkedInCardArtwork$lambda$1) {
                return Unit.f27308a;
            }
            this.f14341d = 1;
            if (DelayKt.m15300b(150L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        LinkedInCardArtworkKt.LinkedInCardArtwork$lambda$2(uy3Var, true);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInCardArtworkKt.java =====
package com.wispr.p010ui.linkedin;

import androidx.compose.animation.core.AbstractC0055b;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.graphics.AbstractC0329d;
import androidx.compose.runtime.AbstractC0302h;
import androidx.lifecycle.Lifecycle;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.extension.ComposableExtensionKt;
import com.wispr.p010ui.view.VideoPlayerKt;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.C3223k5;
import p000.C3570pu;
import p000.ae1;
import p000.av3;
import p000.be1;
import p000.ec3;
import p000.ec4;
import p000.f75;
import p000.g26;
import p000.gp0;
import p000.h92;
import p000.ku0;
import p000.mf4;
import p000.nf4;
import p000.o40;
import p000.oh3;
import p000.q41;
import p000.sj2;
import p000.t05;
import p000.ti1;
import p000.tj1;
import p000.uy3;
import p000.vd3;
import p000.xo0;
import p000.xu3;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\u0006\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\"\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\n¨\u0006\u0013²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "", "LinkedInCardArtwork", "(Lav3;Lyo0;II)V", "LinkedInCardArtworkFallback", "(Lyo0;I)V", "LinkedInCardArtworkFallbackPreview", "", "LINKEDIN_CARD_VIDEO", "I", "", "WARM_UP_MS", "J", "FADE_IN_MS", "", "isVisible", "", "animatedAlpha", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LinkedInCardArtworkKt {
    private static final int FADE_IN_MS = 750;
    private static final int LINKEDIN_CARD_VIDEO = C1966R.raw.vid_linkedin_integration;
    private static final long WARM_UP_MS = 150;

    public static final void LinkedInCardArtwork(av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        gp0 gp0Var;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(769774985);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var2.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = 0;
        int i6 = 1;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                av3Var = xu3.f42743d;
            }
            Object obj = (ec3) gp0Var2.m11840j(oh3.f33445a);
            Object m11815Q = gp0Var2.m11815Q();
            Object obj2 = xo0.f42596a;
            if (m11815Q == obj2) {
                m11815Q = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var2.m11851o0(m11815Q);
            }
            uy3 uy3Var = (uy3) m11815Q;
            zt5 m398b = AbstractC0055b.m398b(LinkedInCardArtwork$lambda$1(uy3Var) ? 1.0f : 0.0f, zx6.m21727d0(FADE_IN_MS, 0, ti1.f38613a, 2), "linkedInCardArtworkVisibility", gp0Var2, 3072, 20);
            boolean m11836h = gp0Var2.m11836h(obj);
            Object m11815Q2 = gp0Var2.m11815Q();
            Object obj3 = m11815Q2;
            if (m11836h || m11815Q2 == obj2) {
                vd3 vd3Var = new vd3(i5);
                vd3Var.f40299e = obj;
                vd3Var.f40300i = uy3Var;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(vd3Var);
                obj3 = vd3Var;
            }
            tj1.m19488b(obj, (Function1) obj3, gp0Var2);
            Boolean valueOf = Boolean.valueOf(LinkedInCardArtwork$lambda$1(uy3Var));
            Object m11815Q3 = gp0Var2.m11815Q();
            if (m11815Q3 == obj2) {
                m11815Q3 = new LinkedInCardArtworkKt$LinkedInCardArtwork$2$1(uy3Var, null);
                gp0Var2.m11851o0(m11815Q3);
            }
            tj1.m19490d(gp0Var2, valueOf, (Function2) m11815Q3);
            boolean m11832f = gp0Var2.m11832f(m398b);
            Object m11815Q4 = gp0Var2.m11815Q();
            Object obj4 = m11815Q4;
            if (m11832f || m11815Q4 == obj2) {
                q41 q41Var = new q41(i6);
                q41Var.f35184e = m398b;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(q41Var);
                obj4 = q41Var;
            }
            VideoPlayerKt.VideoPlayer(AbstractC0329d.m1095a(av3Var, (Function1) obj4), LINKEDIN_CARD_VIDEO, false, ComposableSingletons$LinkedInCardArtworkKt.INSTANCE.getLambda$1286445303$ui(), gp0Var2, 3120, 4);
            gp0Var = gp0Var2;
        } else {
            gp0Var2.m11820Y();
            gp0Var = gp0Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3223k5 c3223k5 = new C3223k5(3);
            c3223k5.f26662e = av3Var;
            c3223k5.f26663i = i;
            c3223k5.f26664v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3223k5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LinkedInCardArtwork$lambda$1(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LinkedInCardArtwork$lambda$2(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final float LinkedInCardArtwork$lambda$3(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 LinkedInCardArtwork$lambda$4$0(final ec3 ec3Var, uy3 uy3Var, be1 be1Var) {
        be1Var.getClass();
        final C3570pu c3570pu = new C3570pu(2);
        c3570pu.f34932e = uy3Var;
        VarHandle.storeStoreFence();
        ec3Var.getLifecycle().addObserver(c3570pu);
        return new ae1() { // from class: com.wispr.ui.linkedin.LinkedInCardArtworkKt$LinkedInCardArtwork$lambda$4$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                ec3.this.getLifecycle().removeObserver(c3570pu);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LinkedInCardArtwork$lambda$4$0$0(uy3 uy3Var, ec3 ec3Var, Lifecycle.Event event) {
        ec3Var.getClass();
        event.getClass();
        if (event == Lifecycle.Event.ON_STOP) {
            LinkedInCardArtwork$lambda$2(uy3Var, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInCardArtwork$lambda$6$0(zt5 zt5Var, h92 h92Var) {
        h92Var.getClass();
        ((f75) h92Var).m10427c(LinkedInCardArtwork$lambda$3(zt5Var));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInCardArtwork$lambda$7(av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        LinkedInCardArtwork(av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LinkedInCardArtworkFallback(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-821172510);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            av3 m636o = AbstractC0119b.m636o(xu3.f42743d, ComposableExtensionKt.onboardingVideoSize(gp0Var, 0));
            mf4 m16963r = nf4.m16963r(C1966R.drawable.bg_placeholder_onboarding, gp0Var, 0);
            ku0.f29498a.getClass();
            o40.m17399e(m16963r, null, m636o, null, g26.f18699f0, 0.0f, null, gp0Var, 24632, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(24);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInCardArtworkFallback$lambda$0(int i, yo0 yo0Var, int i2) {
        LinkedInCardArtworkFallback(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LinkedInCardArtworkFallbackPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(538903190);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LinkedInCardArtworkFallback(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(23);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInCardArtworkFallbackPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        LinkedInCardArtworkFallbackPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectAccess.java =====
package com.wispr.p010ui.linkedin;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/ui/linkedin/LinkedInConnectAccess;", "", "<init>", "(Ljava/lang/String;I)V", "RESOLVING", "ALLOWED", "DENIED", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LinkedInConnectAccess {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ LinkedInConnectAccess[] $VALUES;
    public static final LinkedInConnectAccess RESOLVING = new LinkedInConnectAccess("RESOLVING", 0);
    public static final LinkedInConnectAccess ALLOWED = new LinkedInConnectAccess("ALLOWED", 1);
    public static final LinkedInConnectAccess DENIED = new LinkedInConnectAccess("DENIED", 2);

    private static final /* synthetic */ LinkedInConnectAccess[] $values() {
        return new LinkedInConnectAccess[]{RESOLVING, ALLOWED, DENIED};
    }

    static {
        LinkedInConnectAccess[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private LinkedInConnectAccess(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static LinkedInConnectAccess valueOf(String str) {
        return (LinkedInConnectAccess) Enum.valueOf(LinkedInConnectAccess.class, str);
    }

    public static LinkedInConnectAccess[] values() {
        return (LinkedInConnectAccess[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectScreenKt$LinkedInConnectContent$2$1.java =====
package com.wispr.p010ui.linkedin;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.linkedin.LinkedInConnectScreenKt$LinkedInConnectContent$2$1", m19201f = "LinkedInConnectScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class LinkedInConnectScreenKt$LinkedInConnectContent$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ boolean f14343d;

    /* renamed from: e */
    public final /* synthetic */ Function0 f14344e;

    /* renamed from: i */
    public final /* synthetic */ uy3 f14345i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInConnectScreenKt$LinkedInConnectContent$2$1(boolean z, Function0 function0, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14343d = z;
        this.f14344e = function0;
        this.f14345i = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new LinkedInConnectScreenKt$LinkedInConnectContent$2$1(this.f14343d, this.f14344e, this.f14345i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LinkedInConnectScreenKt$LinkedInConnectContent$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean LinkedInConnectContent$lambda$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        if (this.f14343d) {
            uy3 uy3Var = this.f14345i;
            LinkedInConnectContent$lambda$2 = LinkedInConnectScreenKt.LinkedInConnectContent$lambda$2(uy3Var);
            if (!LinkedInConnectContent$lambda$2) {
                LinkedInConnectScreenKt.LinkedInConnectContent$lambda$3(uy3Var, true);
                this.f14344e.invoke();
            }
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectScreenKt$LinkedInConnectScreen$1$1.java =====
package com.wispr.p010ui.linkedin;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uy3;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.linkedin.LinkedInConnectScreenKt$LinkedInConnectScreen$1$1", m19201f = "LinkedInConnectScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class LinkedInConnectScreenKt$LinkedInConnectScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ LinkedInConnectViewModel f14346d;

    /* renamed from: e */
    public final /* synthetic */ Function0 f14347e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14348i;

    /* renamed from: v */
    public final /* synthetic */ uy3 f14349v;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LinkedInConnectAccess.values().length];
            try {
                iArr[LinkedInConnectAccess.RESOLVING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LinkedInConnectAccess.DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LinkedInConnectAccess.ALLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInConnectScreenKt$LinkedInConnectScreen$1$1(LinkedInConnectViewModel linkedInConnectViewModel, Function0 function0, zt5 zt5Var, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14346d = linkedInConnectViewModel;
        this.f14347e = function0;
        this.f14348i = zt5Var;
        this.f14349v = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new LinkedInConnectScreenKt$LinkedInConnectScreen$1$1(this.f14346d, this.f14347e, this.f14348i, this.f14349v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LinkedInConnectScreenKt$LinkedInConnectScreen$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinkedInConnectAccess LinkedInConnectScreen$lambda$2;
        boolean LinkedInConnectScreen$lambda$4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        LinkedInConnectScreen$lambda$2 = LinkedInConnectScreenKt.LinkedInConnectScreen$lambda$2(this.f14348i);
        int i = WhenMappings.$EnumSwitchMapping$0[LinkedInConnectScreen$lambda$2.ordinal()];
        if (i != 1) {
            LinkedInConnectViewModel linkedInConnectViewModel = this.f14346d;
            if (i == 2) {
                linkedInConnectViewModel.onExposed();
                this.f14347e.invoke();
            } else {
                if (i != 3) {
                    ra0.m18540d();
                    return null;
                }
                linkedInConnectViewModel.onExposed();
                uy3 uy3Var = this.f14349v;
                LinkedInConnectScreen$lambda$4 = LinkedInConnectScreenKt.LinkedInConnectScreen$lambda$4(uy3Var);
                if (!LinkedInConnectScreen$lambda$4) {
                    LinkedInConnectScreenKt.LinkedInConnectScreen$lambda$5(uy3Var, true);
                    linkedInConnectViewModel.onScreenViewed();
                }
            }
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectScreenKt$LinkedInConnectScreen$2$1.java =====
package com.wispr.p010ui.linkedin;

import android.app.Activity;
import android.content.Context;
import com.wispr.linkedin.PendingLinkedInLaunch;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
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
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.linkedin.LinkedInConnectScreenKt$LinkedInConnectScreen$2$1", m19201f = "LinkedInConnectScreen.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_JAVANESE_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class LinkedInConnectScreenKt$LinkedInConnectScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14350d;

    /* renamed from: e */
    public /* synthetic */ Object f14351e;

    /* renamed from: i */
    public final /* synthetic */ LinkedInConnectViewModel f14352i;

    /* renamed from: v */
    public final /* synthetic */ Context f14353v;

    /* renamed from: w */
    public final /* synthetic */ zt5 f14354w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInConnectScreenKt$LinkedInConnectScreen$2$1(LinkedInConnectViewModel linkedInConnectViewModel, Context context, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14352i = linkedInConnectViewModel;
        this.f14353v = context;
        this.f14354w = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        LinkedInConnectScreenKt$LinkedInConnectScreen$2$1 linkedInConnectScreenKt$LinkedInConnectScreen$2$1 = new LinkedInConnectScreenKt$LinkedInConnectScreen$2$1(this.f14352i, this.f14353v, this.f14354w, nv0Var);
        linkedInConnectScreenKt$LinkedInConnectScreen$2$1.f14351e = obj;
        return linkedInConnectScreenKt$LinkedInConnectScreen$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LinkedInConnectScreenKt$LinkedInConnectScreen$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PendingLinkedInLaunch LinkedInConnectScreen$lambda$1;
        CoroutineScope coroutineScope = (CoroutineScope) this.f14351e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14350d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            LinkedInConnectScreen$lambda$1 = LinkedInConnectScreenKt.LinkedInConnectScreen$lambda$1(this.f14354w);
            if (LinkedInConnectScreen$lambda$1 == null) {
                return Unit.f27308a;
            }
            long id = LinkedInConnectScreen$lambda$1.getId();
            LinkedInConnectViewModel linkedInConnectViewModel = this.f14352i;
            if (!linkedInConnectViewModel.claimLaunch(id)) {
                return Unit.f27308a;
            }
            Activity findActivity = ContextExtensionKt.findActivity(this.f14353v);
            if (findActivity == null) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#linkedin: no host activity for the consent launch", (Throwable) null, 4, (Object) null);
                linkedInConnectViewModel.onLaunchFailed();
                return Unit.f27308a;
            }
            this.f14351e = null;
            this.f14350d = 1;
            if (linkedInConnectViewModel.launchInBrowser(findActivity, LinkedInConnectScreen$lambda$1, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectScreenKt$LinkedInConnectScreen$4$1.java =====
package com.wispr.p010ui.linkedin;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class LinkedInConnectScreenKt$LinkedInConnectScreen$4$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((LinkedInConnectViewModel) this.receiver).onSuccessViewed();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectScreenKt.java =====
package com.wispr.p010ui.linkedin;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.TakeoverScaffoldKt;
import com.wispr.linkedin.LinkedInConnectSource;
import com.wispr.linkedin.PendingLinkedInLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.extension.SafeUriHandlerKt;
import com.wispr.p010ui.linkedin.LinkedInConnectUiState;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p000.C2431h6;
import p000.C3620r6;
import p000.C3819w4;
import p000.a36;
import p000.av3;
import p000.c86;
import p000.ck6;
import p000.ec4;
import p000.f35;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ib2;
import p000.ku4;
import p000.ls2;
import p000.mp6;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.p02;
import p000.q93;
import p000.qa4;
import p000.qa7;
import p000.qc4;
import p000.qn3;
import p000.ra0;
import p000.rl0;
import p000.sj2;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.uc0;
import p000.uh3;
import p000.uy3;
import p000.vc2;
import p000.vo0;
import p000.vw0;
import p000.vz2;
import p000.wd3;
import p000.wk0;
import p000.x40;
import p000.xd3;
import p000.xe4;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aQ\u0010\u000e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0017\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u0019\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0019\u0010\u0011\u001a\u000f\u0010\u001a\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001a\u0010\u0011\u001a\u000f\u0010\u001b\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001b\u0010\u0011\u001a\u000f\u0010\u001c\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001c\u0010\u0011\"\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006&²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010!\u001a\u0004\u0018\u00010 8\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\"8\nX\u008a\u0084\u0002²\u0006\u000e\u0010$\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInConnectSource;", "source", "Lkotlin/Function0;", "", "onDismiss", "Lcom/wispr/ui/linkedin/LinkedInConnectViewModel;", "viewModel", "LinkedInConnectScreen", "(Lcom/wispr/linkedin/LinkedInConnectSource;Lkotlin/jvm/functions/Function0;Lcom/wispr/ui/linkedin/LinkedInConnectViewModel;Lyo0;II)V", "Lcom/wispr/ui/linkedin/LinkedInConnectUiState;", "uiState", "onConnect", "onViewProfile", "onSuccessShown", "LinkedInConnectContent", "(Lcom/wispr/ui/linkedin/LinkedInConnectUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "LinkedInResolvingPlaceholder", "(Lyo0;I)V", "", "isConnecting", "ConnectActions", "(ZLkotlin/jvm/functions/Function0;Lyo0;I)V", "onDone", "SuccessActions", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "LinkedInConnectIntroPreview", "LinkedInConnectConnectingPreview", "LinkedInConnectSuccessPreview", "LinkedInConnectSuccessTopUserPreview", "", "LINKEDIN_PROFILE_URL", "Ljava/lang/String;", "Lcom/wispr/linkedin/PendingLinkedInLaunch;", "pendingLaunch", "Lcom/wispr/ui/linkedin/LinkedInConnectAccess;", "access", "screenViewedReported", "successReported", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LinkedInConnectScreenKt {
    private static final String LINKEDIN_PROFILE_URL = "https://www.linkedin.com/in/me/";

    private static final void ConnectActions(boolean z, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1225838097);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var.m11834g(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.linkedin_connect_footnote), qa7.m18209S(m626e, dpSize.m22715getSmallD9Ej5fM(), 0.0f, 2), 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral500(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 0, 0, 130044);
            gp0Var = gp0Var;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            ButtonComponentsKt.m22735LoadingPrimaryButtonOzO55k(AbstractC0119b.m626e(xu3Var, 1.0f), xe4.m20884w(gp0Var, C1966R.string.linkedin_connect_cta), xe4.m20884w(gp0Var, C1966R.string.linkedin_connecting_cta), z, false, 0L, null, null, null, ColorKt.getNeutral50(), function0, gp0Var, ((i2 << 9) & 7168) | 6, (i2 >> 3) & 14, 496);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3819w4 c3819w4 = new C3819w4(1);
            c3819w4.f40969e = z;
            c3819w4.f40970i = function0;
            c3819w4.f40971v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3819w4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectActions$lambda$0(boolean z, Function0 function0, int i, yo0 yo0Var, int i2) {
        ConnectActions(z, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LinkedInConnectConnectingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(867776616);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LinkedInConnectUiState.Connecting connecting = LinkedInConnectUiState.Connecting.INSTANCE;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new wd3(10);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new wd3(11);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new wd3(12);
                gp0Var.m11851o0(m11815Q3);
            }
            LinkedInConnectContent(connecting, function0, function02, (Function0) m11815Q3, null, gp0Var, 3510, 16);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(29);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInConnectConnectingPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        LinkedInConnectConnectingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LinkedInConnectContent(LinkedInConnectUiState linkedInConnectUiState, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, yo0 yo0Var, int i, int i2) {
        int i3;
        Function0<Unit> function05;
        int i4;
        t05 m11860u;
        Function0<Unit> function06;
        String m20884w;
        String m20884w2;
        linkedInConnectUiState.getClass();
        function0.getClass();
        function02.getClass();
        function03.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(719835632);
        int i5 = 2;
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? gp0Var.m11832f(linkedInConnectUiState) : gp0Var.m11836h(linkedInConnectUiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11836h(function02) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var.m11836h(function03) ? 2048 : 1024;
        }
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            function05 = function04;
            i3 |= gp0Var.m11836h(function05) ? 16384 : 8192;
            int i7 = 1;
            if (gp0Var.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
                i4 = 1;
                gp0Var.m11820Y();
            } else {
                tf6 tf6Var = xo0.f42596a;
                if (i6 != 0) {
                    Object m11815Q = gp0Var.m11815Q();
                    if (m11815Q == tf6Var) {
                        m11815Q = new wd3(i7);
                        gp0Var.m11851o0(m11815Q);
                    }
                    function06 = (Function0) m11815Q;
                } else {
                    function06 = function05;
                }
                boolean z = linkedInConnectUiState instanceof LinkedInConnectUiState.Success;
                Object[] objArr = new Object[0];
                Object m11815Q2 = gp0Var.m11815Q();
                if (m11815Q2 == tf6Var) {
                    m11815Q2 = new wd3(i5);
                    gp0Var.m11851o0(m11815Q2);
                }
                uy3 uy3Var = (uy3) qa4.m18191v(objArr, (Function0) m11815Q2, gp0Var);
                Boolean valueOf = Boolean.valueOf(z);
                boolean m11834g = gp0Var.m11834g(z) | gp0Var.m11832f(uy3Var) | ((i3 & 57344) == 16384);
                Object m11815Q3 = gp0Var.m11815Q();
                if (m11834g || m11815Q3 == tf6Var) {
                    m11815Q3 = new LinkedInConnectScreenKt$LinkedInConnectContent$2$1(z, function06, uy3Var, null);
                    gp0Var.m11851o0(m11815Q3);
                }
                tj1.m19490d(gp0Var, valueOf, (Function2) m11815Q3);
                LinkedInConnectUiState.Intro intro = LinkedInConnectUiState.Intro.INSTANCE;
                if (linkedInConnectUiState.equals(intro)) {
                    gp0Var.m11831e0(272331999);
                    m20884w = xe4.m20884w(gp0Var, C1966R.string.linkedin_connect_title);
                    gp0Var.m11854q(false);
                } else if (linkedInConnectUiState.equals(LinkedInConnectUiState.Connecting.INSTANCE)) {
                    gp0Var.m11831e0(272334978);
                    m20884w = xe4.m20884w(gp0Var, C1966R.string.linkedin_connecting_title);
                    gp0Var.m11854q(false);
                } else {
                    if (!z) {
                        throw xp5.m20986r(272330427, gp0Var, false);
                    }
                    gp0Var.m11831e0(272338047);
                    m20884w = xe4.m20884w(gp0Var, C1966R.string.linkedin_success_title);
                    gp0Var.m11854q(false);
                }
                if (linkedInConnectUiState.equals(intro)) {
                    gp0Var.m11831e0(272342210);
                    m20884w2 = xe4.m20884w(gp0Var, C1966R.string.linkedin_connect_subtitle);
                    gp0Var.m11854q(false);
                } else if (linkedInConnectUiState.equals(LinkedInConnectUiState.Connecting.INSTANCE)) {
                    gp0Var.m11831e0(272345285);
                    m20884w2 = xe4.m20884w(gp0Var, C1966R.string.linkedin_connecting_subtitle);
                    gp0Var.m11854q(false);
                } else {
                    if (!z) {
                        throw xp5.m20986r(272340644, gp0Var, false);
                    }
                    gp0Var.m11831e0(272348450);
                    m20884w2 = xe4.m20884w(gp0Var, C1966R.string.linkedin_success_subtitle);
                    gp0Var.m11854q(false);
                }
                String m20884w3 = xe4.m20884w(gp0Var, C1966R.string.linkedin_close_content_description);
                uc0 uc0Var = new uc0(7);
                uc0Var.f39393e = linkedInConnectUiState;
                VarHandle.storeStoreFence();
                C0303a m12497E = i13.m12497E(1203978716, uc0Var, gp0Var);
                q93 q93Var = new q93(i5);
                q93Var.f35326e = linkedInConnectUiState;
                q93Var.f35327i = function02;
                q93Var.f35328v = function03;
                q93Var.f35329w = function0;
                VarHandle.storeStoreFence();
                i4 = 1;
                TakeoverScaffoldKt.m22755TakeoverScaffold1YH7lEI(m20884w, m20884w3, function03, null, m20884w2, 0L, m12497E, i13.m12497E(788651899, q93Var, gp0Var), gp0Var, ((i3 >> 3) & 896) | 14155776, 40);
                function05 = function06;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C2431h6 c2431h6 = new C2431h6(i4);
                c2431h6.f20193B = linkedInConnectUiState;
                c2431h6.f20196e = function0;
                c2431h6.f20197i = function02;
                c2431h6.f20198v = function03;
                c2431h6.f20194L = function05;
                c2431h6.f20199w = i;
                c2431h6.f20192A = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c2431h6;
                return;
            }
            return;
        }
        function05 = function04;
        int i72 = 1;
        if (gp0Var.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 LinkedInConnectContent$lambda$1$0() {
        return AbstractC0302h.m985g(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LinkedInConnectContent$lambda$2(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LinkedInConnectContent$lambda$3(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInConnectContent$lambda$5(LinkedInConnectUiState linkedInConnectUiState, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            gp0Var.m11820Y();
        } else if (Intrinsics.m14858c(linkedInConnectUiState, LinkedInConnectUiState.Connecting.INSTANCE)) {
            gp0Var.m11831e0(1677346167);
            ku4.m15726a(null, 0L, 0.0f, 0L, 0, 0.0f, gp0Var, 0, 63);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(1677352913);
            LinkedInCardArtworkKt.LinkedInCardArtwork(null, gp0Var, 0, 1);
            gp0Var.m11854q(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInConnectContent$lambda$6(LinkedInConnectUiState linkedInConnectUiState, Function0 function0, Function0 function02, Function0 function03, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            gp0Var.m11820Y();
        } else if (linkedInConnectUiState instanceof LinkedInConnectUiState.Success) {
            gp0Var.m11831e0(1980233655);
            SuccessActions(function0, function02, gp0Var, 0);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(1980238488);
            ConnectActions(linkedInConnectUiState instanceof LinkedInConnectUiState.Connecting, function03, gp0Var, 0);
            gp0Var.m11854q(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInConnectContent$lambda$7(LinkedInConnectUiState linkedInConnectUiState, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i, int i2, yo0 yo0Var, int i3) {
        LinkedInConnectContent(linkedInConnectUiState, function0, function02, function03, function04, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void LinkedInConnectIntroPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1675306672);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LinkedInConnectUiState.Intro intro = LinkedInConnectUiState.Intro.INSTANCE;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new wd3(3);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new wd3(4);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new wd3(5);
                gp0Var.m11851o0(m11815Q3);
            }
            LinkedInConnectContent(intro, function0, function02, (Function0) m11815Q3, null, gp0Var, 3510, 16);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(26);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInConnectIntroPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        LinkedInConnectIntroPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0147 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x020b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026f  */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v56 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LinkedInConnectScreen(LinkedInConnectSource linkedInConnectSource, Function0<Unit> function0, LinkedInConnectViewModel linkedInConnectViewModel, yo0 yo0Var, int i, int i2) {
        int i3;
        int i4;
        int i5;
        gp0 gp0Var;
        int i6;
        gp0 gp0Var2;
        int i7;
        LinkedInConnectViewModel linkedInConnectViewModel2;
        Object m11815Q;
        Object obj;
        int i8;
        LinkedInConnectViewModel linkedInConnectViewModel3;
        boolean z;
        boolean m11832f;
        Object linkedInConnectScreenKt$LinkedInConnectScreen$1$1;
        int i9;
        uy3 uy3Var;
        LinkedInConnectAccess linkedInConnectAccess;
        uy3 uy3Var2;
        LinkedInConnectViewModel linkedInConnectViewModel4;
        Function0<Unit> function02;
        boolean m11832f2;
        Object m11815Q2;
        boolean z2;
        boolean m11832f3;
        LinkedInConnectViewModel linkedInConnectViewModel5;
        ?? r1;
        int i10;
        Function0<Unit> function03 = function0;
        LinkedInConnectViewModel linkedInConnectViewModel6 = linkedInConnectViewModel;
        linkedInConnectSource.getClass();
        function03.getClass();
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(-1525080145);
        if ((i & 6) == 0) {
            i3 = (gp0Var3.m11828d(linkedInConnectSource.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var3.m11836h(function03) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                if ((i & 512) == 0 ? gp0Var3.m11832f(linkedInConnectViewModel6) : gp0Var3.m11836h(linkedInConnectViewModel6)) {
                    i10 = y13.f42929j;
                    i3 |= i10;
                }
            }
            i10 = 128;
            i3 |= i10;
        }
        if (gp0Var3.m11817V(i3 & 1, (i3 & 147) != 146)) {
            gp0Var3.m11823a0();
            if ((i & 1) != 0 && !gp0Var3.m11801C()) {
                gp0Var3.m11820Y();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                mp6 m19815a = uh3.m19815a(gp0Var3);
                if (m19815a == null) {
                    ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                vc2 m16230n = ls2.m16230n(m19815a, gp0Var3);
                i6 = 0;
                gp0Var2 = gp0Var3;
                linkedInConnectViewModel6 = (LinkedInConnectViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(LinkedInConnectViewModel.class), m19815a, null, m16230n, m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var3);
                i3 &= -897;
                i7 = i3;
                linkedInConnectViewModel2 = linkedInConnectViewModel6;
                gp0Var2.m11856r();
                uy3 m1665b = AbstractC0498a.m1665b(linkedInConnectViewModel2.getUiState(), gp0Var2, i6);
                uy3 m1665b2 = AbstractC0498a.m1665b(linkedInConnectViewModel2.getPendingLaunch(), gp0Var2, i6);
                uy3 m1665b3 = AbstractC0498a.m1665b(linkedInConnectViewModel2.getAccess(), gp0Var2, i6);
                Context context = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
                ck6 rememberSafeUriHandler = SafeUriHandlerKt.rememberSafeUriHandler(gp0Var2, i6);
                Object[] objArr = new Object[i6];
                m11815Q = gp0Var2.m11815Q();
                int i11 = 6;
                obj = xo0.f42596a;
                if (m11815Q == obj) {
                    m11815Q = new wd3(i11);
                    gp0Var2.m11851o0(m11815Q);
                }
                uy3 uy3Var3 = (uy3) qa4.m18191v(objArr, (Function0) m11815Q, gp0Var2);
                LinkedInConnectAccess LinkedInConnectScreen$lambda$2 = LinkedInConnectScreen$lambda$2(m1665b3);
                boolean m11832f4 = gp0Var2.m11832f(m1665b3);
                i8 = (i7 & 896) ^ 384;
                if (i8 > 256 || !gp0Var2.m11836h(linkedInConnectViewModel2)) {
                    linkedInConnectViewModel3 = linkedInConnectViewModel2;
                    if ((i7 & 384) != 256) {
                        z = false;
                        m11832f = m11832f4 | z | ((i7 & 112) == 32) | gp0Var2.m11832f(uy3Var3);
                        Object m11815Q3 = gp0Var2.m11815Q();
                        if (!m11832f || m11815Q3 == obj) {
                            i9 = i8;
                            uy3Var = m1665b;
                            linkedInConnectAccess = LinkedInConnectScreen$lambda$2;
                            uy3Var2 = m1665b3;
                            LinkedInConnectViewModel linkedInConnectViewModel7 = linkedInConnectViewModel3;
                            linkedInConnectScreenKt$LinkedInConnectScreen$1$1 = new LinkedInConnectScreenKt$LinkedInConnectScreen$1$1(linkedInConnectViewModel7, function03, uy3Var2, uy3Var3, null);
                            linkedInConnectViewModel4 = linkedInConnectViewModel7;
                            function02 = function03;
                            gp0Var2.m11851o0(linkedInConnectScreenKt$LinkedInConnectScreen$1$1);
                        } else {
                            linkedInConnectScreenKt$LinkedInConnectScreen$1$1 = m11815Q3;
                            function02 = function03;
                            i9 = i8;
                            uy3Var = m1665b;
                            uy3Var2 = m1665b3;
                            linkedInConnectViewModel4 = linkedInConnectViewModel3;
                            linkedInConnectAccess = LinkedInConnectScreen$lambda$2;
                        }
                        tj1.m19490d(gp0Var2, linkedInConnectAccess, (Function2) linkedInConnectScreenKt$LinkedInConnectScreen$1$1);
                        PendingLinkedInLaunch LinkedInConnectScreen$lambda$1 = LinkedInConnectScreen$lambda$1(m1665b2);
                        Long valueOf = LinkedInConnectScreen$lambda$1 != null ? Long.valueOf(LinkedInConnectScreen$lambda$1.getId()) : null;
                        m11832f2 = gp0Var2.m11832f(m1665b2) | ((i9 <= 256 && gp0Var2.m11836h(linkedInConnectViewModel4)) || (i7 & 384) == 256) | gp0Var2.m11836h(context);
                        m11815Q2 = gp0Var2.m11815Q();
                        if (!m11832f2 || m11815Q2 == obj) {
                            m11815Q2 = new LinkedInConnectScreenKt$LinkedInConnectScreen$2$1(linkedInConnectViewModel4, context, m1665b2, null);
                            gp0Var2.m11851o0(m11815Q2);
                        }
                        tj1.m19490d(gp0Var2, valueOf, (Function2) m11815Q2);
                        z2 = ((i9 <= 256 && gp0Var2.m11832f(linkedInConnectViewModel4)) || (i7 & 384) == 256) | ((i7 & 14) == 4);
                        Object m11815Q4 = gp0Var2.m11815Q();
                        Object obj2 = m11815Q4;
                        if (!z2 || m11815Q4 == obj) {
                            p02 p02Var = new p02(12);
                            p02Var.f34144e = linkedInConnectViewModel4;
                            p02Var.f34145i = linkedInConnectSource;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(p02Var);
                            obj2 = p02Var;
                        }
                        Function0 function04 = (Function0) obj2;
                        m11832f3 = ((i9 <= 256 && gp0Var2.m11832f(linkedInConnectViewModel4)) || (i7 & 384) == 256) | gp0Var2.m11832f(rememberSafeUriHandler);
                        Object m11815Q5 = gp0Var2.m11815Q();
                        Object obj3 = m11815Q5;
                        if (!m11832f3 || m11815Q5 == obj) {
                            p02 p02Var2 = new p02(13);
                            p02Var2.f34144e = linkedInConnectViewModel4;
                            p02Var2.f34145i = rememberSafeUriHandler;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(p02Var2);
                            obj3 = p02Var2;
                        }
                        Function0 function05 = (Function0) obj3;
                        if (LinkedInConnectScreen$lambda$2(uy3Var2) != LinkedInConnectAccess.ALLOWED) {
                            gp0Var2.m11831e0(-1495713049);
                            if (LinkedInConnectScreen$lambda$2(uy3Var2) == LinkedInConnectAccess.RESOLVING) {
                                gp0Var2.m11831e0(-1018078387);
                                r1 = 0;
                                LinkedInResolvingPlaceholder(gp0Var2, 0);
                            } else {
                                r1 = 0;
                                gp0Var2.m11831e0(-1495630093);
                            }
                            gp0Var2.m11854q(r1);
                            gp0Var2.m11854q(r1);
                            t05 m11860u = gp0Var2.m11860u();
                            if (m11860u != null) {
                                xd3 xd3Var = new xd3(r1);
                                xd3Var.f42269e = linkedInConnectSource;
                                xd3Var.f42270i = function02;
                                xd3Var.f42271v = linkedInConnectViewModel4;
                                xd3Var.f42272w = i;
                                xd3Var.f42267A = i2;
                                VarHandle.storeStoreFence();
                                m11860u.f38135d = xd3Var;
                                return;
                            }
                            return;
                        }
                        i5 = i;
                        i4 = i2;
                        gp0Var2.m11831e0(-1495609261);
                        gp0Var2.m11854q(false);
                        LinkedInConnectUiState LinkedInConnectScreen$lambda$0 = LinkedInConnectScreen$lambda$0(uy3Var);
                        boolean z3 = (i9 > 256 && gp0Var2.m11836h(linkedInConnectViewModel4)) || (i7 & 384) == 256;
                        Object m11815Q6 = gp0Var2.m11815Q();
                        if (z3 || m11815Q6 == obj) {
                            LinkedInConnectScreenKt$LinkedInConnectScreen$4$1 linkedInConnectScreenKt$LinkedInConnectScreen$4$1 = new LinkedInConnectScreenKt$LinkedInConnectScreen$4$1(0, linkedInConnectViewModel4, LinkedInConnectViewModel.class, "onSuccessViewed", "onSuccessViewed()V", 0);
                            linkedInConnectViewModel5 = linkedInConnectViewModel4;
                            gp0Var2.m11851o0(linkedInConnectScreenKt$LinkedInConnectScreen$4$1);
                            m11815Q6 = linkedInConnectScreenKt$LinkedInConnectScreen$4$1;
                        } else {
                            linkedInConnectViewModel5 = linkedInConnectViewModel4;
                        }
                        LinkedInConnectContent(LinkedInConnectScreen$lambda$0, function04, function05, function0, (Function0) ((vz2) m11815Q6), gp0Var2, (i7 << 6) & 7168, 0);
                        function03 = function0;
                        linkedInConnectViewModel6 = linkedInConnectViewModel5;
                        gp0Var = gp0Var2;
                    }
                } else {
                    linkedInConnectViewModel3 = linkedInConnectViewModel2;
                }
                z = true;
                m11832f = m11832f4 | z | ((i7 & 112) == 32) | gp0Var2.m11832f(uy3Var3);
                Object m11815Q32 = gp0Var2.m11815Q();
                if (m11832f) {
                }
                i9 = i8;
                uy3Var = m1665b;
                linkedInConnectAccess = LinkedInConnectScreen$lambda$2;
                uy3Var2 = m1665b3;
                LinkedInConnectViewModel linkedInConnectViewModel72 = linkedInConnectViewModel3;
                linkedInConnectScreenKt$LinkedInConnectScreen$1$1 = new LinkedInConnectScreenKt$LinkedInConnectScreen$1$1(linkedInConnectViewModel72, function03, uy3Var2, uy3Var3, null);
                linkedInConnectViewModel4 = linkedInConnectViewModel72;
                function02 = function03;
                gp0Var2.m11851o0(linkedInConnectScreenKt$LinkedInConnectScreen$1$1);
                tj1.m19490d(gp0Var2, linkedInConnectAccess, (Function2) linkedInConnectScreenKt$LinkedInConnectScreen$1$1);
                PendingLinkedInLaunch LinkedInConnectScreen$lambda$12 = LinkedInConnectScreen$lambda$1(m1665b2);
                if (LinkedInConnectScreen$lambda$12 != null) {
                }
                m11832f2 = gp0Var2.m11832f(m1665b2) | ((i9 <= 256 && gp0Var2.m11836h(linkedInConnectViewModel4)) || (i7 & 384) == 256) | gp0Var2.m11836h(context);
                m11815Q2 = gp0Var2.m11815Q();
                if (!m11832f2) {
                }
                m11815Q2 = new LinkedInConnectScreenKt$LinkedInConnectScreen$2$1(linkedInConnectViewModel4, context, m1665b2, null);
                gp0Var2.m11851o0(m11815Q2);
                tj1.m19490d(gp0Var2, valueOf, (Function2) m11815Q2);
                z2 = ((i9 <= 256 && gp0Var2.m11832f(linkedInConnectViewModel4)) || (i7 & 384) == 256) | ((i7 & 14) == 4);
                Object m11815Q42 = gp0Var2.m11815Q();
                Object obj22 = m11815Q42;
                if (!z2) {
                }
                p02 p02Var3 = new p02(12);
                p02Var3.f34144e = linkedInConnectViewModel4;
                p02Var3.f34145i = linkedInConnectSource;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(p02Var3);
                obj22 = p02Var3;
                Function0 function042 = (Function0) obj22;
                m11832f3 = ((i9 <= 256 && gp0Var2.m11832f(linkedInConnectViewModel4)) || (i7 & 384) == 256) | gp0Var2.m11832f(rememberSafeUriHandler);
                Object m11815Q52 = gp0Var2.m11815Q();
                Object obj32 = m11815Q52;
                if (!m11832f3) {
                }
                p02 p02Var22 = new p02(13);
                p02Var22.f34144e = linkedInConnectViewModel4;
                p02Var22.f34145i = rememberSafeUriHandler;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(p02Var22);
                obj32 = p02Var22;
                Function0 function052 = (Function0) obj32;
                if (LinkedInConnectScreen$lambda$2(uy3Var2) != LinkedInConnectAccess.ALLOWED) {
                }
            }
            gp0Var2 = gp0Var3;
            i6 = 0;
            i7 = i3;
            linkedInConnectViewModel2 = linkedInConnectViewModel6;
            gp0Var2.m11856r();
            uy3 m1665b4 = AbstractC0498a.m1665b(linkedInConnectViewModel2.getUiState(), gp0Var2, i6);
            uy3 m1665b22 = AbstractC0498a.m1665b(linkedInConnectViewModel2.getPendingLaunch(), gp0Var2, i6);
            uy3 m1665b32 = AbstractC0498a.m1665b(linkedInConnectViewModel2.getAccess(), gp0Var2, i6);
            Context context2 = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
            ck6 rememberSafeUriHandler2 = SafeUriHandlerKt.rememberSafeUriHandler(gp0Var2, i6);
            Object[] objArr2 = new Object[i6];
            m11815Q = gp0Var2.m11815Q();
            int i112 = 6;
            obj = xo0.f42596a;
            if (m11815Q == obj) {
            }
            uy3 uy3Var32 = (uy3) qa4.m18191v(objArr2, (Function0) m11815Q, gp0Var2);
            LinkedInConnectAccess LinkedInConnectScreen$lambda$22 = LinkedInConnectScreen$lambda$2(m1665b32);
            boolean m11832f42 = gp0Var2.m11832f(m1665b32);
            i8 = (i7 & 896) ^ 384;
            if (i8 > 256) {
            }
            linkedInConnectViewModel3 = linkedInConnectViewModel2;
            if ((i7 & 384) != 256) {
            }
            z = true;
            m11832f = m11832f42 | z | ((i7 & 112) == 32) | gp0Var2.m11832f(uy3Var32);
            Object m11815Q322 = gp0Var2.m11815Q();
            if (m11832f) {
            }
            i9 = i8;
            uy3Var = m1665b4;
            linkedInConnectAccess = LinkedInConnectScreen$lambda$22;
            uy3Var2 = m1665b32;
            LinkedInConnectViewModel linkedInConnectViewModel722 = linkedInConnectViewModel3;
            linkedInConnectScreenKt$LinkedInConnectScreen$1$1 = new LinkedInConnectScreenKt$LinkedInConnectScreen$1$1(linkedInConnectViewModel722, function03, uy3Var2, uy3Var32, null);
            linkedInConnectViewModel4 = linkedInConnectViewModel722;
            function02 = function03;
            gp0Var2.m11851o0(linkedInConnectScreenKt$LinkedInConnectScreen$1$1);
            tj1.m19490d(gp0Var2, linkedInConnectAccess, (Function2) linkedInConnectScreenKt$LinkedInConnectScreen$1$1);
            PendingLinkedInLaunch LinkedInConnectScreen$lambda$122 = LinkedInConnectScreen$lambda$1(m1665b22);
            if (LinkedInConnectScreen$lambda$122 != null) {
            }
            m11832f2 = gp0Var2.m11832f(m1665b22) | ((i9 <= 256 && gp0Var2.m11836h(linkedInConnectViewModel4)) || (i7 & 384) == 256) | gp0Var2.m11836h(context2);
            m11815Q2 = gp0Var2.m11815Q();
            if (!m11832f2) {
            }
            m11815Q2 = new LinkedInConnectScreenKt$LinkedInConnectScreen$2$1(linkedInConnectViewModel4, context2, m1665b22, null);
            gp0Var2.m11851o0(m11815Q2);
            tj1.m19490d(gp0Var2, valueOf, (Function2) m11815Q2);
            z2 = ((i9 <= 256 && gp0Var2.m11832f(linkedInConnectViewModel4)) || (i7 & 384) == 256) | ((i7 & 14) == 4);
            Object m11815Q422 = gp0Var2.m11815Q();
            Object obj222 = m11815Q422;
            if (!z2) {
            }
            p02 p02Var32 = new p02(12);
            p02Var32.f34144e = linkedInConnectViewModel4;
            p02Var32.f34145i = linkedInConnectSource;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(p02Var32);
            obj222 = p02Var32;
            Function0 function0422 = (Function0) obj222;
            m11832f3 = ((i9 <= 256 && gp0Var2.m11832f(linkedInConnectViewModel4)) || (i7 & 384) == 256) | gp0Var2.m11832f(rememberSafeUriHandler2);
            Object m11815Q522 = gp0Var2.m11815Q();
            Object obj322 = m11815Q522;
            if (!m11832f3) {
            }
            p02 p02Var222 = new p02(13);
            p02Var222.f34144e = linkedInConnectViewModel4;
            p02Var222.f34145i = rememberSafeUriHandler2;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(p02Var222);
            obj322 = p02Var222;
            Function0 function0522 = (Function0) obj322;
            if (LinkedInConnectScreen$lambda$2(uy3Var2) != LinkedInConnectAccess.ALLOWED) {
            }
        } else {
            i4 = i2;
            gp0 gp0Var4 = gp0Var3;
            i5 = i;
            gp0Var4.m11820Y();
            gp0Var = gp0Var4;
        }
        t05 m11860u2 = gp0Var.m11860u();
        if (m11860u2 != null) {
            xd3 xd3Var2 = new xd3(1);
            xd3Var2.f42269e = linkedInConnectSource;
            xd3Var2.f42270i = function03;
            xd3Var2.f42271v = linkedInConnectViewModel6;
            xd3Var2.f42272w = i5;
            xd3Var2.f42267A = i4;
            VarHandle.storeStoreFence();
            m11860u2.f38135d = xd3Var2;
        }
    }

    private static final LinkedInConnectUiState LinkedInConnectScreen$lambda$0(zt5 zt5Var) {
        return (LinkedInConnectUiState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingLinkedInLaunch LinkedInConnectScreen$lambda$1(zt5 zt5Var) {
        return (PendingLinkedInLaunch) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInConnectScreen$lambda$10(LinkedInConnectSource linkedInConnectSource, Function0 function0, LinkedInConnectViewModel linkedInConnectViewModel, int i, int i2, yo0 yo0Var, int i3) {
        LinkedInConnectScreen(linkedInConnectSource, function0, linkedInConnectViewModel, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInConnectScreen$lambda$12(LinkedInConnectSource linkedInConnectSource, Function0 function0, LinkedInConnectViewModel linkedInConnectViewModel, int i, int i2, yo0 yo0Var, int i3) {
        LinkedInConnectScreen(linkedInConnectSource, function0, linkedInConnectViewModel, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinkedInConnectAccess LinkedInConnectScreen$lambda$2(zt5 zt5Var) {
        return (LinkedInConnectAccess) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 LinkedInConnectScreen$lambda$3$0() {
        return AbstractC0302h.m985g(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LinkedInConnectScreen$lambda$4(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LinkedInConnectScreen$lambda$5(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInConnectScreen$lambda$8$0(LinkedInConnectViewModel linkedInConnectViewModel, LinkedInConnectSource linkedInConnectSource) {
        linkedInConnectViewModel.onConnectClicked(linkedInConnectSource);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInConnectScreen$lambda$9$0(LinkedInConnectViewModel linkedInConnectViewModel, ck6 ck6Var) {
        linkedInConnectViewModel.onViewOnLinkedInClicked();
        ck6Var.openUri(LINKEDIN_PROFILE_URL);
        return Unit.f27308a;
    }

    private static final void LinkedInConnectSuccessPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1627741177);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LinkedInConnectUiState.Success success = new LinkedInConnectUiState.Success(false);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new wd3(7);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new wd3(8);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new wd3(9);
                gp0Var.m11851o0(m11815Q3);
            }
            LinkedInConnectContent(success, function0, function02, (Function0) m11815Q3, null, gp0Var, LinkedInConnectUiState.Success.$stable | 3504, 16);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(28);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInConnectSuccessPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        LinkedInConnectSuccessPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LinkedInConnectSuccessTopUserPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(193346563);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LinkedInConnectUiState.Success success = new LinkedInConnectUiState.Success(true);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new wd3(13);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new wd3(14);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new wd3(15);
                gp0Var.m11851o0(m11815Q3);
            }
            LinkedInConnectContent(success, function0, function02, (Function0) m11815Q3, null, gp0Var, LinkedInConnectUiState.Success.$stable | 3504, 16);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(25);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInConnectSuccessTopUserPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        LinkedInConnectSuccessTopUserPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LinkedInResolvingPlaceholder(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1784953012);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            av3 m17272q = nx3.m17272q(AbstractC0119b.f2069c, wk0.f41513f, np3.f32564O);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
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
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            ku4.m15726a(null, 0L, 0.0f, 0L, 0, 0.0f, gp0Var, 0, 63);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(27);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInResolvingPlaceholder$lambda$1(int i, yo0 yo0Var, int i2) {
        LinkedInResolvingPlaceholder(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SuccessActions(Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        Function0<Unit> function03 = function02;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1610910522);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11836h(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11836h(function03) ? 32 : 16;
        }
        int i3 = i2;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            gp0Var = gp0Var2;
            ButtonComponentsKt.m22736PrimaryButtontSWGlSI(AbstractC0119b.m626e(xu3Var, 1.0f), false, xe4.m20884w(gp0Var2, C1966R.string.linkedin_success_cta), 0L, null, null, null, ColorKt.getNeutral50(), function0, gp0Var, ((i3 << 24) & 234881024) | 6, 122);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22715getSmallD9Ej5fM()));
            ButtonComponentsKt.m22737SecondaryButtonKgUXRuw(AbstractC0119b.m626e(xu3Var, 1.0f), false, xe4.m20884w(gp0Var, C1966R.string.linkedin_success_done), 0L, null, function02, gp0Var, ((i3 << 12) & 458752) | 6, 26);
            function03 = function02;
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3620r6 c3620r6 = new C3620r6(2);
            c3620r6.f36140e = function0;
            c3620r6.f36141i = function03;
            c3620r6.f36142v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3620r6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuccessActions$lambda$0(Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        SuccessActions(function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectUiState.java =====
package com.wispr.p010ui.linkedin;

import kotlin.Metadata;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/linkedin/LinkedInConnectUiState;", "", "Intro", "Connecting", "Success", "Lcom/wispr/ui/linkedin/LinkedInConnectUiState$Connecting;", "Lcom/wispr/ui/linkedin/LinkedInConnectUiState$Intro;", "Lcom/wispr/ui/linkedin/LinkedInConnectUiState$Success;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface LinkedInConnectUiState {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/linkedin/LinkedInConnectUiState$Connecting;", "Lcom/wispr/ui/linkedin/LinkedInConnectUiState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Connecting implements LinkedInConnectUiState {
        public static final int $stable = 0;
        public static final Connecting INSTANCE = new Connecting();

        private Connecting() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Connecting);
        }

        public int hashCode() {
            return 448692135;
        }

        public String toString() {
            return "Connecting";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/linkedin/LinkedInConnectUiState$Intro;", "Lcom/wispr/ui/linkedin/LinkedInConnectUiState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Intro implements LinkedInConnectUiState {
        public static final int $stable = 0;
        public static final Intro INSTANCE = new Intro();

        private Intro() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Intro);
        }

        public int hashCode() {
            return -1634579427;
        }

        public String toString() {
            return "Intro";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006Ê\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/ui/linkedin/LinkedInConnectUiState$Success;", "Lcom/wispr/ui/linkedin/LinkedInConnectUiState;", "isTopUser", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Success implements LinkedInConnectUiState {
        public static final int $stable = 0;
        private final boolean isTopUser;

        public Success(boolean z) {
            this.isTopUser = z;
        }

        public static /* synthetic */ Success copy$default(Success success, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = success.isTopUser;
            }
            return success.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsTopUser() {
            return this.isTopUser;
        }

        public final Success copy(boolean isTopUser) {
            return new Success(isTopUser);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && this.isTopUser == ((Success) other).isTopUser;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isTopUser);
        }

        public final boolean isTopUser() {
            return this.isTopUser;
        }

        public String toString() {
            return sx2.m19185q("Success(isTopUser=", ")", this.isTopUser);
        }
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectViewModel$1$arm$1.java =====
package com.wispr.p010ui.linkedin;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.linkedin.LinkedInConnectViewModel$1$arm$1", m19201f = "LinkedInConnectViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
final class LinkedInConnectViewModel$1$arm$1 extends SuspendLambda implements Function2<String, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    public /* synthetic */ Object f14359d;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        LinkedInConnectViewModel$1$arm$1 linkedInConnectViewModel$1$arm$1 = new LinkedInConnectViewModel$1$arm$1(2, nv0Var);
        linkedInConnectViewModel$1$arm$1.f14359d = obj;
        return linkedInConnectViewModel$1$arm$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LinkedInConnectViewModel$1$arm$1) create((String) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.f14359d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        return Boolean.valueOf(str != null);
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectViewModel$1$budget$1.java =====
package com.wispr.p010ui.linkedin;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.linkedin.LinkedInConnectViewModel$1$budget$1", m19201f = "LinkedInConnectViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_UZBEK_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
final class LinkedInConnectViewModel$1$budget$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14360d;

    /* renamed from: e */
    public final /* synthetic */ LinkedInConnectViewModel f14361e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInConnectViewModel$1$budget$1(LinkedInConnectViewModel linkedInConnectViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14361e = linkedInConnectViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new LinkedInConnectViewModel$1$budget$1(this.f14361e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LinkedInConnectViewModel$1$budget$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14360d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14360d = 1;
            if (DelayKt.m15300b(3000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        this.f14361e._access.mo15491d(LinkedInConnectAccess.RESOLVING, LinkedInConnectAccess.DENIED);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectViewModel$launchInBrowser$2.java =====
package com.wispr.p010ui.linkedin;

import android.app.Activity;
import com.wispr.linkedin.LinkedInConnectManager;
import com.wispr.linkedin.PendingLinkedInLaunch;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import p000.fi0;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.linkedin.LinkedInConnectViewModel$launchInBrowser$2", m19201f = "LinkedInConnectViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class LinkedInConnectViewModel$launchInBrowser$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public /* synthetic */ Object f14362d;

    /* renamed from: e */
    public final /* synthetic */ Activity f14363e;

    /* renamed from: i */
    public final /* synthetic */ PendingLinkedInLaunch f14364i;

    /* renamed from: v */
    public final /* synthetic */ LinkedInConnectViewModel f14365v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInConnectViewModel$launchInBrowser$2(Activity activity, PendingLinkedInLaunch pendingLinkedInLaunch, LinkedInConnectViewModel linkedInConnectViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14363e = activity;
        this.f14364i = pendingLinkedInLaunch;
        this.f14365v = linkedInConnectViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        LinkedInConnectViewModel$launchInBrowser$2 linkedInConnectViewModel$launchInBrowser$2 = new LinkedInConnectViewModel$launchInBrowser$2(this.f14363e, this.f14364i, this.f14365v, nv0Var);
        linkedInConnectViewModel$launchInBrowser$2.f14362d = obj;
        return linkedInConnectViewModel$launchInBrowser$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LinkedInConnectViewModel$launchInBrowser$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinkedInConnectManager linkedInConnectManager;
        LinkedInConnectManager linkedInConnectManager2;
        CoroutineScope coroutineScope = (CoroutineScope) this.f14362d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Activity activity = this.f14363e;
        boolean z = activity.isFinishing() || activity.isDestroyed();
        ref$BooleanRef.f27384d = z;
        if (!z) {
            String url = this.f14364i.getUrl();
            fi0 fi0Var = new fi0(1);
            fi0Var.f18087e = ref$BooleanRef;
            VarHandle.storeStoreFence();
            ContextExtensionKt.openInBrowser(activity, url, fi0Var);
        }
        boolean z2 = ref$BooleanRef.f27384d;
        LinkedInConnectViewModel linkedInConnectViewModel = this.f14365v;
        if (z2) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#linkedin: could not open a browser for consent", (Throwable) null, 4, (Object) null);
            linkedInConnectManager2 = linkedInConnectViewModel.connectManager;
            linkedInConnectManager2.onLaunchFailed();
        } else {
            linkedInConnectManager = linkedInConnectViewModel.connectManager;
            linkedInConnectManager.onLaunchHandled();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectViewModel$special$$inlined$map$1.java =====
package com.wispr.p010ui.linkedin;

import com.wispr.linkedin.LinkedInConnectionState;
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
public final class LinkedInConnectViewModel$special$$inlined$map$1 implements Flow<LinkedInConnectUiState> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;
    final /* synthetic */ LinkedInConnectViewModel this$0;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.linkedin.LinkedInConnectViewModel$special$$inlined$map$1", m19201f = "LinkedInConnectViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.linkedin.LinkedInConnectViewModel$special$$inlined$map$1$1 */
    public static final class C20681 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20681(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LinkedInConnectViewModel$special$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.linkedin.LinkedInConnectViewModel$special$$inlined$map$1$2 */
    public static final class C20692<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;
        final /* synthetic */ LinkedInConnectViewModel this$0;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.linkedin.LinkedInConnectViewModel$special$$inlined$map$1$2", m19201f = "LinkedInConnectViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.linkedin.LinkedInConnectViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
                return C20692.this.emit(null, this);
            }
        }

        public C20692(FlowCollector flowCollector, LinkedInConnectViewModel linkedInConnectViewModel) {
            this.$this_unsafeFlow = flowCollector;
            this.this$0 = linkedInConnectViewModel;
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
            LinkedInConnectUiState uiState;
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
                        uiState = this.this$0.toUiState((LinkedInConnectionState) obj);
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(uiState, anonymousClass1) == coroutineSingletons) {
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

    public LinkedInConnectViewModel$special$$inlined$map$1(Flow flow, LinkedInConnectViewModel linkedInConnectViewModel) {
        this.$this_unsafeTransform$inlined = flow;
        this.this$0 = linkedInConnectViewModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C20681 c20681;
        int i;
        if (nv0Var instanceof C20681) {
            c20681 = (C20681) nv0Var;
            int i2 = c20681.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20681.label = i2 - Integer.MIN_VALUE;
                Object obj = c20681.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c20681.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C20692 c20692 = new C20692(flowCollector, this.this$0);
                    c20681.L$0 = null;
                    c20681.L$1 = null;
                    c20681.L$2 = null;
                    c20681.label = 1;
                    if (flow.collect(c20692, c20681) == coroutineSingletons) {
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
        c20681 = new C20681(nv0Var);
        Object obj2 = c20681.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c20681.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectViewModel.java =====
package com.wispr.p010ui.linkedin;

import android.app.Activity;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.linkedin.LinkedInAnalytics;
import com.wispr.linkedin.LinkedInConnectManager;
import com.wispr.linkedin.LinkedInConnectSource;
import com.wispr.linkedin.LinkedInConnectionState;
import com.wispr.linkedin.LinkedInFeatureGate;
import com.wispr.linkedin.PendingLinkedInLaunch;
import com.wispr.p010ui.linkedin.LinkedInConnectUiState;
import com.wispr.shared.analytics.RemoteConfigKeys;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.dp6;
import p000.fp6;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.yd3;

@Metadata(m14735d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0012J\u0015\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0012J\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010$\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0086@¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020+0.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0016\u00103\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\r0.8\u0006¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00102R\u001f\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0.8\u0006¢\u0006\f\n\u0004\b7\u00100\u001a\u0004\b8\u00102¨\u0006;"}, m14736d2 = {"Lcom/wispr/ui/linkedin/LinkedInConnectViewModel;", "Ldp6;", "Lcom/wispr/linkedin/LinkedInConnectManager;", "connectManager", "Lcom/wispr/linkedin/LinkedInAnalytics;", "analytics", "Lcom/wispr/linkedin/LinkedInFeatureGate;", "featureGate", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "<init>", "(Lcom/wispr/linkedin/LinkedInConnectManager;Lcom/wispr/linkedin/LinkedInAnalytics;Lcom/wispr/linkedin/LinkedInFeatureGate;Lcom/wispr/analytics/AnalyticsInteractor;)V", "Lcom/wispr/linkedin/LinkedInConnectionState;", "Lcom/wispr/ui/linkedin/LinkedInConnectUiState;", "toUiState", "(Lcom/wispr/linkedin/LinkedInConnectionState;)Lcom/wispr/ui/linkedin/LinkedInConnectUiState;", "", "onExposed", "()V", "onScreenViewed", "onSuccessViewed", "onViewOnLinkedInClicked", "Lcom/wispr/linkedin/LinkedInConnectSource;", "source", "onConnectClicked", "(Lcom/wispr/linkedin/LinkedInConnectSource;)V", "onLaunchFailed", "", "launchId", "", "claimLaunch", "(J)Z", "Landroid/app/Activity;", "activity", "Lcom/wispr/linkedin/PendingLinkedInLaunch;", "launch", "launchInBrowser", "(Landroid/app/Activity;Lcom/wispr/linkedin/PendingLinkedInLaunch;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/linkedin/LinkedInConnectManager;", "Lcom/wispr/linkedin/LinkedInAnalytics;", "Lcom/wispr/linkedin/LinkedInFeatureGate;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/ui/linkedin/LinkedInConnectAccess;", "_access", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "access", "Lkotlinx/coroutines/flow/StateFlow;", "getAccess", "()Lkotlinx/coroutines/flow/StateFlow;", "connectStartedHere", "Z", "uiState", "getUiState", "pendingLaunch", "getPendingLaunch", "Companion", "yd3", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LinkedInConnectViewModel extends dp6 {
    public static final int $stable = 8;
    private static final yd3 Companion = new yd3();

    @Deprecated
    public static final long FLAG_RESOLVE_TIMEOUT_MS = 3000;

    @Deprecated
    public static final long STOP_TIMEOUT_MS = 5000;
    private final MutableStateFlow<LinkedInConnectAccess> _access;
    private final StateFlow<LinkedInConnectAccess> access;
    private final LinkedInAnalytics analytics;
    private final AnalyticsInteractor analyticsInteractor;
    private final LinkedInConnectManager connectManager;
    private boolean connectStartedHere;
    private final LinkedInFeatureGate featureGate;
    private final StateFlow<PendingLinkedInLaunch> pendingLaunch;
    private final StateFlow<LinkedInConnectUiState> uiState;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.linkedin.LinkedInConnectViewModel$1", m19201f = "LinkedInConnectViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_NYNORSK_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.linkedin.LinkedInConnectViewModel$1 */
    public static final class C20701 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public Object f14355d;

        /* renamed from: e */
        public int f14356e;

        /* renamed from: i */
        public /* synthetic */ Object f14357i;

        public C20701(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            C20701 c20701 = LinkedInConnectViewModel.this.new C20701(nv0Var);
            c20701.f14357i = obj;
            return c20701;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20701) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Job job;
            CoroutineScope coroutineScope = (CoroutineScope) this.f14357i;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14356e;
            LinkedInConnectViewModel linkedInConnectViewModel = LinkedInConnectViewModel.this;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                Job m15240d = BuildersKt.m15240d(coroutineScope, null, null, new LinkedInConnectViewModel$1$budget$1(linkedInConnectViewModel, null), 3);
                StateFlow<String> exposureVariantFlow = linkedInConnectViewModel.featureGate.getExposureVariantFlow();
                LinkedInConnectViewModel$1$arm$1 linkedInConnectViewModel$1$arm$1 = new LinkedInConnectViewModel$1$arm$1(2, null);
                this.f14357i = null;
                this.f14355d = m15240d;
                this.f14356e = 1;
                Object m15477t = FlowKt.m15477t(exposureVariantFlow, linkedInConnectViewModel$1$arm$1, this);
                if (m15477t == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = m15477t;
                job = m15240d;
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                job = (Job) this.f14355d;
                AbstractC3244b.m14748b(obj);
            }
            job.mo15328e(null);
            linkedInConnectViewModel._access.setValue(linkedInConnectViewModel.featureGate.rendersFeature((String) obj) ? LinkedInConnectAccess.ALLOWED : LinkedInConnectAccess.DENIED);
            return Unit.f27308a;
        }
    }

    public LinkedInConnectViewModel(LinkedInConnectManager linkedInConnectManager, LinkedInAnalytics linkedInAnalytics, LinkedInFeatureGate linkedInFeatureGate, AnalyticsInteractor analyticsInteractor) {
        linkedInConnectManager.getClass();
        linkedInAnalytics.getClass();
        linkedInFeatureGate.getClass();
        analyticsInteractor.getClass();
        this.connectManager = linkedInConnectManager;
        this.analytics = linkedInAnalytics;
        this.featureGate = linkedInFeatureGate;
        this.analyticsInteractor = analyticsInteractor;
        MutableStateFlow<LinkedInConnectAccess> m15518a = StateFlowKt.m15518a(((Boolean) linkedInFeatureGate.isEnabledFlow().getValue()).booleanValue() ? LinkedInConnectAccess.ALLOWED : LinkedInConnectAccess.RESOLVING);
        this._access = m15518a;
        this.access = FlowKt.m15459b(m15518a);
        if (m15518a.getValue() == LinkedInConnectAccess.RESOLVING) {
            BuildersKt.m15240d(fp6.m11349a(this), null, null, new C20701(null), 3);
        }
        this.uiState = FlowKt.m15455G(new LinkedInConnectViewModel$special$$inlined$map$1(linkedInConnectManager.getConnectionState(), this), fp6.m11349a(this), SharingStarted.Companion.m15515a(2), toUiState((LinkedInConnectionState) linkedInConnectManager.getConnectionState().getValue()));
        this.pendingLaunch = linkedInConnectManager.getPendingLaunch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinkedInConnectUiState toUiState(LinkedInConnectionState linkedInConnectionState) {
        if (linkedInConnectionState instanceof LinkedInConnectionState.Connecting) {
            return LinkedInConnectUiState.Connecting.INSTANCE;
        }
        if (linkedInConnectionState instanceof LinkedInConnectionState.Connected) {
            return this.connectStartedHere ? new LinkedInConnectUiState.Success(((LinkedInConnectionState.Connected) linkedInConnectionState).isTopUser()) : LinkedInConnectUiState.Intro.INSTANCE;
        }
        if (Intrinsics.m14858c(linkedInConnectionState, LinkedInConnectionState.Unknown.INSTANCE) || Intrinsics.m14858c(linkedInConnectionState, LinkedInConnectionState.NotConnected.INSTANCE) || Intrinsics.m14858c(linkedInConnectionState, LinkedInConnectionState.Failed.INSTANCE)) {
            return LinkedInConnectUiState.Intro.INSTANCE;
        }
        ra0.m18540d();
        return null;
    }

    public final boolean claimLaunch(long launchId) {
        return this.connectManager.claimLaunch(launchId);
    }

    public final StateFlow<LinkedInConnectAccess> getAccess() {
        return this.access;
    }

    public final StateFlow<PendingLinkedInLaunch> getPendingLaunch() {
        return this.pendingLaunch;
    }

    public final StateFlow<LinkedInConnectUiState> getUiState() {
        return this.uiState;
    }

    public final Object launchInBrowser(Activity activity, PendingLinkedInLaunch pendingLinkedInLaunch, nv0<? super Unit> nv0Var) {
        Object m15243g = BuildersKt.m15243g(NonCancellable.f28653d, new LinkedInConnectViewModel$launchInBrowser$2(activity, pendingLinkedInLaunch, this, null), nv0Var);
        return m15243g == CoroutineSingletons.f27361d ? m15243g : Unit.f27308a;
    }

    public final void onConnectClicked(LinkedInConnectSource source) {
        source.getClass();
        this.connectStartedHere = true;
        this.connectManager.startConnect(source);
    }

    public final void onExposed() {
        String claimExposure = this.featureGate.claimExposure();
        if (claimExposure == null) {
            return;
        }
        this.analyticsInteractor.captureFeatureFlagExposure(RemoteConfigKeys.AndroidLinkedInApps.getKey(), claimExposure);
    }

    public final void onLaunchFailed() {
        this.connectManager.onLaunchFailed();
    }

    public final void onScreenViewed() {
        this.analytics.connectScreenViewed();
    }

    public final void onSuccessViewed() {
        this.analytics.successViewed();
    }

    public final void onViewOnLinkedInClicked() {
        this.analytics.successCtaClicked();
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectViewModel_Factory.java =====
package com.wispr.p010ui.linkedin;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.linkedin.LinkedInAnalytics;
import com.wispr.linkedin.LinkedInConnectManager;
import com.wispr.linkedin.LinkedInFeatureGate;
import p000.xw4;

/* loaded from: classes3.dex */
public final class LinkedInConnectViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 analyticsProvider;
    private final xw4 connectManagerProvider;
    private final xw4 featureGateProvider;

    private LinkedInConnectViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4) {
        this.connectManagerProvider = xw4Var;
        this.analyticsProvider = xw4Var2;
        this.featureGateProvider = xw4Var3;
        this.analyticsInteractorProvider = xw4Var4;
    }

    public static LinkedInConnectViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4) {
        return new LinkedInConnectViewModel_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4);
    }

    public static LinkedInConnectViewModel newInstance(LinkedInConnectManager linkedInConnectManager, LinkedInAnalytics linkedInAnalytics, LinkedInFeatureGate linkedInFeatureGate, AnalyticsInteractor analyticsInteractor) {
        return new LinkedInConnectViewModel(linkedInConnectManager, linkedInAnalytics, linkedInFeatureGate, analyticsInteractor);
    }

    @Override // p000.yw4
    public LinkedInConnectViewModel get() {
        return newInstance((LinkedInConnectManager) this.connectManagerProvider.get(), (LinkedInAnalytics) this.analyticsProvider.get(), (LinkedInFeatureGate) this.featureGateProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectViewModel_HiltModules.java =====
package com.wispr.p010ui.linkedin;

import p000.dp6;

/* loaded from: classes3.dex */
public final class LinkedInConnectViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(LinkedInConnectViewModel linkedInConnectViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private LinkedInConnectViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInConnectViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.linkedin;

import com.wispr.p010ui.linkedin.LinkedInConnectViewModel_HiltModules;
import p000.xw4;
import p000.zd3;

/* loaded from: classes3.dex */
public final class LinkedInConnectViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static LinkedInConnectViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return zd3.f44397a;
    }

    public static boolean provide() {
        return LinkedInConnectViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInOutcomeHostKt$LinkedInOutcomeHost$1$1.java =====
package com.wispr.p010ui.linkedin;

import android.content.Context;
import android.widget.Toast;
import com.wispr.linkedin.PendingLinkedInOutcome;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.linkedin.LinkedInOutcomeHostKt$LinkedInOutcomeHost$1$1", m19201f = "LinkedInOutcomeHost.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class LinkedInOutcomeHostKt$LinkedInOutcomeHost$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ PendingLinkedInOutcome f14366d;

    /* renamed from: e */
    public final /* synthetic */ LinkedInOutcomeViewModel f14367e;

    /* renamed from: i */
    public final /* synthetic */ Context f14368i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInOutcomeHostKt$LinkedInOutcomeHost$1$1(PendingLinkedInOutcome pendingLinkedInOutcome, LinkedInOutcomeViewModel linkedInOutcomeViewModel, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14366d = pendingLinkedInOutcome;
        this.f14367e = linkedInOutcomeViewModel;
        this.f14368i = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new LinkedInOutcomeHostKt$LinkedInOutcomeHost$1$1(this.f14366d, this.f14367e, this.f14368i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LinkedInOutcomeHostKt$LinkedInOutcomeHost$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int messageRes;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        PendingLinkedInOutcome pendingLinkedInOutcome = this.f14366d;
        if (pendingLinkedInOutcome == null) {
            return Unit.f27308a;
        }
        this.f14367e.consume(pendingLinkedInOutcome.getSequence());
        messageRes = LinkedInOutcomeHostKt.messageRes(pendingLinkedInOutcome.getOutcome());
        Context context = this.f14368i;
        Toast.makeText(context, context.getString(messageRes), 0).show();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInOutcomeHostKt.java =====
package com.wispr.p010ui.linkedin;

import android.content.Context;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.linkedin.LinkedInOutcome;
import com.wispr.linkedin.PendingLinkedInOutcome;
import com.wispr.p010ui.C1966R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p000.ae3;
import p000.ec4;
import p000.f35;
import p000.gp0;
import p000.ib2;
import p000.ls2;
import p000.mp6;
import p000.qc4;
import p000.ra0;
import p000.t05;
import p000.tj1;
import p000.uh3;
import p000.vw0;
import p000.xo0;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\f²\u0006\u0012\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lcom/wispr/ui/linkedin/LinkedInOutcomeViewModel;", "viewModel", "", "LinkedInOutcomeHost", "(Lcom/wispr/ui/linkedin/LinkedInOutcomeViewModel;Lyo0;II)V", "Lcom/wispr/linkedin/LinkedInOutcome;", "", "messageRes", "(Lcom/wispr/linkedin/LinkedInOutcome;)I", "", "Lcom/wispr/linkedin/PendingLinkedInOutcome;", "pendingOutcomes", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LinkedInOutcomeHostKt {
    public static final void LinkedInOutcomeHost(LinkedInOutcomeViewModel linkedInOutcomeViewModel, yo0 yo0Var, int i, int i2) {
        int i3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1649051536);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && gp0Var.m11836h(linkedInOutcomeViewModel)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = 0;
        if (gp0Var.m11817V(i3 & 1, (i3 & 3) != 2)) {
            gp0Var.m11823a0();
            if ((i & 1) != 0 && !gp0Var.m11801C()) {
                gp0Var.m11820Y();
                int i5 = i2 & 1;
            } else if ((i2 & 1) != 0) {
                mp6 m19815a = uh3.m19815a(gp0Var);
                if (m19815a == null) {
                    ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                linkedInOutcomeViewModel = (LinkedInOutcomeViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(LinkedInOutcomeViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var);
            }
            gp0Var.m11856r();
            Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
            PendingLinkedInOutcome pendingLinkedInOutcome = (PendingLinkedInOutcome) CollectionsKt.firstOrNull(LinkedInOutcomeHost$lambda$0(AbstractC0498a.m1665b(linkedInOutcomeViewModel.getPendingOutcomes(), gp0Var, 0)));
            Long valueOf = pendingLinkedInOutcome != null ? Long.valueOf(pendingLinkedInOutcome.getSequence()) : null;
            boolean m11836h = gp0Var.m11836h(pendingLinkedInOutcome) | gp0Var.m11836h(linkedInOutcomeViewModel) | gp0Var.m11836h(context);
            Object m11815Q = gp0Var.m11815Q();
            if (m11836h || m11815Q == xo0.f42596a) {
                m11815Q = new LinkedInOutcomeHostKt$LinkedInOutcomeHost$1$1(pendingLinkedInOutcome, linkedInOutcomeViewModel, context, null);
                gp0Var.m11851o0(m11815Q);
            }
            tj1.m19490d(gp0Var, valueOf, (Function2) m11815Q);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ae3 ae3Var = new ae3(i4);
            ae3Var.f424v = linkedInOutcomeViewModel;
            ae3Var.f422e = i;
            ae3Var.f423i = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ae3Var;
        }
    }

    private static final List<PendingLinkedInOutcome> LinkedInOutcomeHost$lambda$0(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInOutcomeHost$lambda$2(LinkedInOutcomeViewModel linkedInOutcomeViewModel, int i, int i2, yo0 yo0Var, int i3) {
        LinkedInOutcomeHost(linkedInOutcomeViewModel, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int messageRes(LinkedInOutcome linkedInOutcome) {
        if (Intrinsics.m14858c(linkedInOutcome, LinkedInOutcome.ConnectCancelled.INSTANCE)) {
            return C1966R.string.linkedin_toast_connect_cancelled;
        }
        if (Intrinsics.m14858c(linkedInOutcome, LinkedInOutcome.ConnectFailed.INSTANCE)) {
            return C1966R.string.linkedin_toast_connect_failed;
        }
        if (Intrinsics.m14858c(linkedInOutcome, LinkedInOutcome.Disconnected.INSTANCE)) {
            return C1966R.string.linkedin_toast_disconnected;
        }
        if (Intrinsics.m14858c(linkedInOutcome, LinkedInOutcome.DisconnectFailed.INSTANCE)) {
            return C1966R.string.linkedin_toast_disconnect_failed;
        }
        ra0.m18540d();
        return 0;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInOutcomeViewModel.java =====
package com.wispr.p010ui.linkedin;

import com.wispr.linkedin.LinkedInConnectManager;
import com.wispr.linkedin.PendingLinkedInOutcome;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import p000.dp6;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR#\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/ui/linkedin/LinkedInOutcomeViewModel;", "Ldp6;", "Lcom/wispr/linkedin/LinkedInConnectManager;", "connectManager", "<init>", "(Lcom/wispr/linkedin/LinkedInConnectManager;)V", "", "sequence", "", "consume", "(J)V", "Lcom/wispr/linkedin/LinkedInConnectManager;", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/wispr/linkedin/PendingLinkedInOutcome;", "pendingOutcomes", "Lkotlinx/coroutines/flow/StateFlow;", "getPendingOutcomes", "()Lkotlinx/coroutines/flow/StateFlow;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LinkedInOutcomeViewModel extends dp6 {
    public static final int $stable = 8;
    private final LinkedInConnectManager connectManager;
    private final StateFlow<List<PendingLinkedInOutcome>> pendingOutcomes;

    public LinkedInOutcomeViewModel(LinkedInConnectManager linkedInConnectManager) {
        linkedInConnectManager.getClass();
        this.connectManager = linkedInConnectManager;
        this.pendingOutcomes = linkedInConnectManager.getPendingOutcomes();
    }

    public final void consume(long sequence) {
        this.connectManager.consumeOutcome(sequence);
    }

    public final StateFlow<List<PendingLinkedInOutcome>> getPendingOutcomes() {
        return this.pendingOutcomes;
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInOutcomeViewModel_Factory.java =====
package com.wispr.p010ui.linkedin;

import com.wispr.linkedin.LinkedInConnectManager;
import p000.xw4;

/* loaded from: classes3.dex */
public final class LinkedInOutcomeViewModel_Factory implements xw4 {
    private final xw4 connectManagerProvider;

    private LinkedInOutcomeViewModel_Factory(xw4 xw4Var) {
        this.connectManagerProvider = xw4Var;
    }

    public static LinkedInOutcomeViewModel_Factory create(xw4 xw4Var) {
        return new LinkedInOutcomeViewModel_Factory(xw4Var);
    }

    public static LinkedInOutcomeViewModel newInstance(LinkedInConnectManager linkedInConnectManager) {
        return new LinkedInOutcomeViewModel(linkedInConnectManager);
    }

    @Override // p000.yw4
    public LinkedInOutcomeViewModel get() {
        return newInstance((LinkedInConnectManager) this.connectManagerProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInOutcomeViewModel_HiltModules.java =====
package com.wispr.p010ui.linkedin;

import p000.dp6;

/* loaded from: classes3.dex */
public final class LinkedInOutcomeViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(LinkedInOutcomeViewModel linkedInOutcomeViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private LinkedInOutcomeViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/linkedin/LinkedInOutcomeViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.linkedin;

import com.wispr.p010ui.linkedin.LinkedInOutcomeViewModel_HiltModules;
import p000.be3;
import p000.xw4;

/* loaded from: classes3.dex */
public final class LinkedInOutcomeViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static LinkedInOutcomeViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return be3.f7649a;
    }

    public static boolean provide() {
        return LinkedInOutcomeViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
