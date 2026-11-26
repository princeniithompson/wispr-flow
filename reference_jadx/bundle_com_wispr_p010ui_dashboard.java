
// ===== FILE: com/wispr/p010ui/dashboard/C2011xf9277c23.java =====
package com.wispr.p010ui.dashboard;

import androidx.compose.material3.C0252g;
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
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$drawerEntryClickHandlers$1$1$1$1", m19201f = "DashboardScreen.kt", m19202l = {248}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$drawerEntryClickHandlers$1$1$1$1 */
/* loaded from: classes3.dex */
public final class C2011xf9277c23 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ zt5 f14048A;

    /* renamed from: B */
    public final /* synthetic */ zt5 f14049B;

    /* renamed from: d */
    public int f14050d;

    /* renamed from: e */
    public final /* synthetic */ DrawerEntry f14051e;

    /* renamed from: i */
    public final /* synthetic */ C0252g f14052i;

    /* renamed from: v */
    public final /* synthetic */ zt5 f14053v;

    /* renamed from: w */
    public final /* synthetic */ zt5 f14054w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2011xf9277c23(DrawerEntry drawerEntry, C0252g c0252g, zt5 zt5Var, zt5 zt5Var2, zt5 zt5Var3, zt5 zt5Var4, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14051e = drawerEntry;
        this.f14052i = c0252g;
        this.f14053v = zt5Var;
        this.f14054w = zt5Var2;
        this.f14048A = zt5Var3;
        this.f14049B = zt5Var4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2011xf9277c23(this.f14051e, this.f14052i, this.f14053v, this.f14054w, this.f14048A, this.f14049B, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2011xf9277c23) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0 DashboardScreen$lambda$18;
        Function0 DashboardScreen$lambda$19;
        Function0 DashboardScreen$lambda$20;
        Function0 DashboardScreen$lambda$17;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14050d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            DashboardScreen$lambda$18 = DashboardScreenKt.DashboardScreen$lambda$18(this.f14053v);
            DashboardScreen$lambda$19 = DashboardScreenKt.DashboardScreen$lambda$19(this.f14054w);
            DashboardScreen$lambda$20 = DashboardScreenKt.DashboardScreen$lambda$20(this.f14048A);
            DashboardScreen$lambda$17 = DashboardScreenKt.DashboardScreen$lambda$17(this.f14049B);
            DashboardScreenKt.handleDrawerEntryClick(this.f14051e, DashboardScreen$lambda$18, DashboardScreen$lambda$19, DashboardScreen$lambda$20, DashboardScreen$lambda$17);
            this.f14050d = 1;
            if (this.f14052i.m870b(this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/dashboard/ComposableSingletons$DashboardScreenKt.java =====
package com.wispr.p010ui.dashboard;

import android.graphics.BlendModeColorFilter;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.dashboard.DashboardTabRoute;
import com.wispr.p010ui.dictionary.DictionaryScreenKt;
import com.wispr.p010ui.snippets.SnippetsScreenKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3582q5;
import p000.dd0;
import p000.e30;
import p000.g26;
import p000.gp0;
import p000.ku0;
import p000.mf4;
import p000.nf4;
import p000.o40;
import p000.qj2;
import p000.u52;
import p000.v27;
import p000.wk0;
import p000.xn0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$DashboardScreenKt {
    public static final ComposableSingletons$DashboardScreenKt INSTANCE = new ComposableSingletons$DashboardScreenKt();

    /* renamed from: lambda$-1107221285, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45008lambda$1107221285 = new C0303a(false, -1107221285, new xn0(3));
    private static Function2<yo0, Integer, Unit> lambda$1132777531 = new C0303a(false, 1132777531, new xn0(4));

    /* renamed from: lambda$-2011221584, reason: not valid java name */
    private static u52 f45009lambda$2011221584 = new C0303a(false, -2011221584, new C3582q5(11));

    /* renamed from: lambda$-958752209, reason: not valid java name */
    private static u52 f45010lambda$958752209 = new C0303a(false, -958752209, new C3582q5(12));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1132777531$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qj2.m18301b(nf4.m16963r(C1966R.drawable.ic_menu, gp0Var, 0), "Open drawer", null, ColorKt.getNeutral900(), gp0Var, 56, 4);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1107221285$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            mf4 m16963r = nf4.m16963r(C1966R.drawable.ic_wispr_logo_text, gp0Var, 0);
            long j = wk0.f41509b;
            BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(dd0.m9314i0(j), v27.m19943X(5));
            e30 e30Var = new e30();
            e30Var.f43479a = blendModeColorFilter;
            e30Var.f16547b = j;
            e30Var.f16548c = 5;
            VarHandle.storeStoreFence();
            ku0.f29498a.getClass();
            o40.m17399e(m16963r, "Wispr Flow", null, null, g26.f18699f0, 0.0f, e30Var, gp0Var, 1597496, 44);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2011221584$lambda$0(DashboardTabRoute.DictionaryRoute dictionaryRoute, yo0 yo0Var, int i) {
        dictionaryRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            DictionaryScreenKt.DictionaryScreen(AbstractC0119b.f2069c, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__958752209$lambda$0(DashboardTabRoute.SnippetsRoute snippetsRoute, yo0 yo0Var, int i) {
        snippetsRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            SnippetsScreenKt.SnippetsScreen(AbstractC0119b.f2069c, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1107221285$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22829getLambda$1107221285$ui() {
        return f45008lambda$1107221285;
    }

    /* renamed from: getLambda$-2011221584$ui, reason: not valid java name */
    public final u52 m22830getLambda$2011221584$ui() {
        return f45009lambda$2011221584;
    }

    /* renamed from: getLambda$-958752209$ui, reason: not valid java name */
    public final u52 m22831getLambda$958752209$ui() {
        return f45010lambda$958752209;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1132777531$ui() {
        return lambda$1132777531;
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/DashboardContractKt.java =====
package com.wispr.p010ui.dashboard;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, m14736d2 = {"TAB_DICTIONARY", "", "TAB_STYLE", "TAB_SNIPPETS", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DashboardContractKt {
    public static final String TAB_DICTIONARY = "dictionary";
    public static final String TAB_SNIPPETS = "snippets";
    public static final String TAB_STYLE = "style";
}

// ===== FILE: com/wispr/p010ui/dashboard/DashboardNavEntry.java =====
package com.wispr.p010ui.dashboard;

import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.dashboard.DashboardTabRoute;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C3248c;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.ok0;
import p000.qm1;
import p000.um3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B+\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/ui/dashboard/DashboardNavEntry;", "", "label", "", "icon", "", "selectedIcon", "route", "Lcom/wispr/ui/dashboard/DashboardTabRoute;", "<init>", "(Ljava/lang/String;ILjava/lang/String;IILcom/wispr/ui/dashboard/DashboardTabRoute;)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()I", "getSelectedIcon", "getRoute", "()Lcom/wispr/ui/dashboard/DashboardTabRoute;", "Home", "Dictionary", "Style", "Snippets", "Companion", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DashboardNavEntry {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ DashboardNavEntry[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final Map<DashboardTabRoute, DashboardNavEntry> routeMap;
    private final int icon;
    private final String label;
    private final DashboardTabRoute route;
    private final int selectedIcon;
    public static final DashboardNavEntry Home = new DashboardNavEntry("Home", 0, "Home", C1966R.drawable.ic_nav_home, C1966R.drawable.ic_nav_home_selected, DashboardTabRoute.HomeRoute.INSTANCE);
    public static final DashboardNavEntry Dictionary = new DashboardNavEntry("Dictionary", 1, "Dictionary", C1966R.drawable.ic_nav_dict, C1966R.drawable.ic_nav_dict_selected, DashboardTabRoute.DictionaryRoute.INSTANCE);
    public static final DashboardNavEntry Style = new DashboardNavEntry("Style", 2, "Style", C1966R.drawable.ic_nav_style, 0, DashboardTabRoute.StyleRoute.INSTANCE, 4, null);
    public static final DashboardNavEntry Snippets = new DashboardNavEntry("Snippets", 3, "Snippets", C1966R.drawable.ic_nav_snippets, 0, DashboardTabRoute.SnippetsRoute.INSTANCE, 4, null);

    private static final /* synthetic */ DashboardNavEntry[] $values() {
        return new DashboardNavEntry[]{Home, Dictionary, Style, Snippets};
    }

    static {
        DashboardNavEntry[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
        qm1 entries = getEntries();
        int m19855a = um3.m19855a(ok0.m17613p(entries, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(m19855a < 16 ? 16 : m19855a);
        for (Object obj : entries) {
            linkedHashMap.put(((DashboardNavEntry) obj).route, obj);
        }
        routeMap = linkedHashMap;
    }

    private DashboardNavEntry(String str, int i, String str2, int i2, int i3, DashboardTabRoute dashboardTabRoute) {
        this.label = str2;
        this.icon = i2;
        this.selectedIcon = i3;
        this.route = dashboardTabRoute;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static DashboardNavEntry valueOf(String str) {
        return (DashboardNavEntry) Enum.valueOf(DashboardNavEntry.class, str);
    }

    public static DashboardNavEntry[] values() {
        return (DashboardNavEntry[]) $VALUES.clone();
    }

    public final int getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final DashboardTabRoute getRoute() {
        return this.route;
    }

    public final int getSelectedIcon() {
        return this.selectedIcon;
    }

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m14736d2 = {"Lcom/wispr/ui/dashboard/DashboardNavEntry$Companion;", "", "<init>", "()V", "routeMap", "", "Lcom/wispr/ui/dashboard/DashboardTabRoute;", "Lcom/wispr/ui/dashboard/DashboardNavEntry;", "fromRoute", "route", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DashboardNavEntry fromRoute(DashboardTabRoute route) {
            route.getClass();
            return (DashboardNavEntry) C3248c.m14836d(DashboardNavEntry.routeMap, route);
        }

        private Companion() {
        }
    }

    public /* synthetic */ DashboardNavEntry(String str, int i, String str2, int i2, int i3, DashboardTabRoute dashboardTabRoute, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, i2, (i4 & 4) != 0 ? i2 : i3, dashboardTabRoute);
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/DashboardScreenKt$DashboardBackAndKeyboardEffects$1$1.java =====
package com.wispr.p010ui.dashboard;

import androidx.compose.material3.C0252g;
import androidx.compose.material3.DrawerValue;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nq5;
import p000.nv0;
import p000.q71;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dashboard.DashboardScreenKt$DashboardBackAndKeyboardEffects$1$1", m19201f = "DashboardScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DashboardScreenKt$DashboardBackAndKeyboardEffects$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ C0252g f14039d;

    /* renamed from: e */
    public final /* synthetic */ nq5 f14040e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashboardScreenKt$DashboardBackAndKeyboardEffects$1$1(C0252g c0252g, nq5 nq5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14039d = c0252g;
        this.f14040e = nq5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DashboardScreenKt$DashboardBackAndKeyboardEffects$1$1(this.f14039d, this.f14040e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashboardScreenKt$DashboardBackAndKeyboardEffects$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        nq5 nq5Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        if (((DrawerValue) this.f14039d.f3346b.f1876i.getValue()) == DrawerValue.f3135e && (nq5Var = this.f14040e) != null) {
            ((q71) nq5Var).m18153a();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/DashboardScreenKt$DashboardScreen$15$1.java =====
package com.wispr.p010ui.dashboard;

import androidx.compose.material3.C0252g;
import androidx.compose.runtime.AbstractC0302h;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1;
import p000.nv0;
import p000.oy0;
import p000.ra0;
import p000.sz0;
import p000.zy0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$15$1", m19201f = "DashboardScreen.kt", m19202l = {177}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DashboardScreenKt$DashboardScreen$15$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14041d;

    /* renamed from: e */
    public final /* synthetic */ C0252g f14042e;

    /* renamed from: i */
    public final /* synthetic */ MonetizationViewModel f14043i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashboardScreenKt$DashboardScreen$15$1(C0252g c0252g, MonetizationViewModel monetizationViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14042e = c0252g;
        this.f14043i = monetizationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DashboardScreenKt$DashboardScreen$15$1(this.f14042e, this.f14043i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashboardScreenKt$DashboardScreen$15$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14041d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            oy0 oy0Var = new oy0(1);
            oy0Var.f34086e = this.f14042e;
            VarHandle.storeStoreFence();
            FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 m15471n = FlowKt.m15471n(AbstractC0302h.m990l(oy0Var), 1);
            zy0 zy0Var = new zy0(0);
            zy0Var.f44876e = this.f14043i;
            VarHandle.storeStoreFence();
            this.f14041d = 1;
            if (m15471n.collect(zy0Var, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/dashboard/DashboardScreenKt$DashboardScreen$16$1.java =====
package com.wispr.p010ui.dashboard;

import androidx.compose.material3.C0252g;
import androidx.compose.material3.DrawerValue;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$16$1", m19201f = "DashboardScreen.kt", m19202l = {182}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DashboardScreenKt$DashboardScreen$16$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14044d;

    /* renamed from: e */
    public final /* synthetic */ boolean f14045e;

    /* renamed from: i */
    public final /* synthetic */ C0252g f14046i;

    /* renamed from: v */
    public final /* synthetic */ Function0 f14047v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashboardScreenKt$DashboardScreen$16$1(boolean z, C0252g c0252g, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14045e = z;
        this.f14046i = c0252g;
        this.f14047v = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DashboardScreenKt$DashboardScreen$16$1(this.f14045e, this.f14046i, this.f14047v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashboardScreenKt$DashboardScreen$16$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = CoroutineSingletons.f27361d;
        int i = this.f14044d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (this.f14045e) {
                this.f14044d = 1;
                C0252g c0252g = this.f14046i;
                c0252g.getClass();
                Object m869a = C0252g.m869a(c0252g, DrawerValue.f3135e, c0252g.f3348d, this);
                if (m869a != obj2) {
                    m869a = Unit.f27308a;
                }
                if (m869a == obj2) {
                    return obj2;
                }
            }
            return Unit.f27308a;
        }
        if (i != 1) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.f14047v.invoke();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/DashboardScreenKt$DashboardScreen$onCloseDrawer$1$1$1.java =====
package com.wispr.p010ui.dashboard;

import androidx.compose.material3.C0252g;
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
@sz0(m19200c = "com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$onCloseDrawer$1$1$1", m19201f = "DashboardScreen.kt", m19202l = {299}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DashboardScreenKt$DashboardScreen$onCloseDrawer$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14055d;

    /* renamed from: e */
    public final /* synthetic */ C0252g f14056e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashboardScreenKt$DashboardScreen$onCloseDrawer$1$1$1(C0252g c0252g, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14056e = c0252g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DashboardScreenKt$DashboardScreen$onCloseDrawer$1$1$1(this.f14056e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashboardScreenKt$DashboardScreen$onCloseDrawer$1$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14055d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14055d = 1;
            if (this.f14056e.m870b(this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/dashboard/DashboardScreenKt$DashboardScreen$onDrawerUpgradeClick$1$1$1.java =====
package com.wispr.p010ui.dashboard;

import androidx.compose.material3.C0252g;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$onDrawerUpgradeClick$1$1$1", m19201f = "DashboardScreen.kt", m19202l = {272}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DashboardScreenKt$DashboardScreen$onDrawerUpgradeClick$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14057d;

    /* renamed from: e */
    public final /* synthetic */ C0252g f14058e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14059i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashboardScreenKt$DashboardScreen$onDrawerUpgradeClick$1$1$1(C0252g c0252g, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14058e = c0252g;
        this.f14059i = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DashboardScreenKt$DashboardScreen$onDrawerUpgradeClick$1$1$1(this.f14058e, this.f14059i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashboardScreenKt$DashboardScreen$onDrawerUpgradeClick$1$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 DashboardScreen$lambda$28;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14057d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            DashboardScreen$lambda$28 = DashboardScreenKt.DashboardScreen$lambda$28(this.f14059i);
            DashboardScreen$lambda$28.invoke(MonetizationViewModel.ENTRY_DRAWER);
            this.f14057d = 1;
            if (this.f14058e.m870b(this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/dashboard/DashboardScreenKt$DashboardScreen$onOpenDrawerClick$1$1$1.java =====
package com.wispr.p010ui.dashboard;

import androidx.compose.material3.C0252g;
import androidx.compose.material3.DrawerValue;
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
@sz0(m19200c = "com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$onOpenDrawerClick$1$1$1", m19201f = "DashboardScreen.kt", m19202l = {227}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DashboardScreenKt$DashboardScreen$onOpenDrawerClick$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14060d;

    /* renamed from: e */
    public final /* synthetic */ C0252g f14061e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashboardScreenKt$DashboardScreen$onOpenDrawerClick$1$1$1(C0252g c0252g, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14061e = c0252g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DashboardScreenKt$DashboardScreen$onOpenDrawerClick$1$1$1(this.f14061e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashboardScreenKt$DashboardScreen$onOpenDrawerClick$1$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = CoroutineSingletons.f27361d;
        int i = this.f14060d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14060d = 1;
            C0252g c0252g = this.f14061e;
            c0252g.getClass();
            Object m869a = C0252g.m869a(c0252g, DrawerValue.f3135e, c0252g.f3348d, this);
            if (m869a != obj2) {
                m869a = Unit.f27308a;
            }
            if (m869a == obj2) {
                return obj2;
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

// ===== FILE: com/wispr/p010ui/dashboard/DashboardScreenKt$DashboardScreen$onProfileCardClick$1$1$1.java =====
package com.wispr.p010ui.dashboard;

import androidx.compose.material3.C0252g;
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
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$onProfileCardClick$1$1$1", m19201f = "DashboardScreen.kt", m19202l = {221}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DashboardScreenKt$DashboardScreen$onProfileCardClick$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14062d;

    /* renamed from: e */
    public final /* synthetic */ C0252g f14063e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14064i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashboardScreenKt$DashboardScreen$onProfileCardClick$1$1$1(C0252g c0252g, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14063e = c0252g;
        this.f14064i = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DashboardScreenKt$DashboardScreen$onProfileCardClick$1$1$1(this.f14063e, this.f14064i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashboardScreenKt$DashboardScreen$onProfileCardClick$1$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0 DashboardScreen$lambda$17;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14062d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            DashboardScreen$lambda$17 = DashboardScreenKt.DashboardScreen$lambda$17(this.f14064i);
            DashboardScreen$lambda$17.invoke();
            this.f14062d = 1;
            if (this.f14063e.m870b(this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/dashboard/DashboardScreenKt.java =====
package com.wispr.p010ui.dashboard;

import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.AbstractC0239a;
import androidx.compose.material3.C0252g;
import androidx.compose.material3.DrawerValue;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import androidx.navigation3.p003ui.AbstractC0525a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.AccentButtonKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.components.UserAvatarKt;
import com.wispr.p010ui.composable.AccountPlanLabelComposableKt;
import com.wispr.p010ui.composable.PlanLabelVisibility;
import com.wispr.p010ui.dashboard.DashboardTabRoute;
import com.wispr.p010ui.home.HomeScreenKt;
import com.wispr.p010ui.payment.monetization.DrawerPlanSectionKt;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.p010ui.styles.StylesScreenKt;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import p000.AbstractC3839wo;
import p000.C0629b0;
import p000.C0634b5;
import p000.C2231d5;
import p000.C2392g4;
import p000.C2441hg;
import p000.C2477ig;
import p000.C3186j6;
import p000.C3198ji;
import p000.C3224k6;
import p000.C3460n5;
import p000.C3600qn;
import p000.C3829we;
import p000.C3856x4;
import p000.C3882xt;
import p000.C3889y;
import p000.C3914yn;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.ba4;
import p000.bc3;
import p000.bl5;
import p000.bw0;
import p000.c04;
import p000.c86;
import p000.cd4;
import p000.db0;
import p000.e14;
import p000.ec4;
import p000.f04;
import p000.f35;
import p000.f95;
import p000.fc3;
import p000.fl0;
import p000.fo0;
import p000.g26;
import p000.g35;
import p000.gc3;
import p000.gj4;
import p000.gl0;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.hu6;
import p000.i13;
import p000.i60;
import p000.ib2;
import p000.j60;
import p000.ky0;
import p000.lm1;
import p000.ls2;
import p000.ly0;
import p000.ma4;
import p000.mp6;
import p000.my0;
import p000.nf4;
import p000.np3;
import p000.nq5;
import p000.nx3;
import p000.ny0;
import p000.o04;
import p000.ok0;
import p000.ol0;
import p000.ow2;
import p000.oy0;
import p000.py0;
import p000.q71;
import p000.qa7;
import p000.qc4;
import p000.qj2;
import p000.ql0;
import p000.qm1;
import p000.qn3;
import p000.qy0;
import p000.ra0;
import p000.ra7;
import p000.rl0;
import p000.ry0;
import p000.sy0;
import p000.t05;
import p000.ta6;
import p000.tf6;
import p000.tj1;
import p000.ty0;
import p000.u26;
import p000.ua6;
import p000.uh3;
import p000.um3;
import p000.uy0;
import p000.uy3;
import p000.vg6;
import p000.vo0;
import p000.vw0;
import p000.vy0;
import p000.vz3;
import p000.wk0;
import p000.wy0;
import p000.x40;
import p000.xe4;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.xy0;
import p000.y13;
import p000.yo0;
import p000.yy0;
import p000.zt5;
import p000.zv1;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¯\u0002\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00062\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u0011H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a;\u0010\"\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\"\u0010#\u001aU\u0010+\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u00022\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00022\u0006\u0010*\u001a\u00020)H\u0003¢\u0006\u0004\b+\u0010,\u001a5\u00102\u001a\u0002012\u0006\u0010-\u001a\u00020\u00022\b\b\u0002\u0010.\u001a\u00020\u00062\b\b\u0002\u0010/\u001a\u00020\u00062\b\b\u0002\u00100\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103\u001a!\u00104\u001a\u00020\t2\u0006\u0010*\u001a\u00020)2\b\b\u0002\u0010$\u001a\u00020\u0002H\u0003¢\u0006\u0004\b4\u00105\u001a\u000f\u00106\u001a\u00020\tH\u0003¢\u0006\u0004\b6\u00107\u001a\u000f\u00108\u001a\u00020\tH\u0003¢\u0006\u0004\b8\u00107\u001a\u000f\u00109\u001a\u00020\tH\u0003¢\u0006\u0004\b9\u00107\u001a\u000f\u0010:\u001a\u00020\tH\u0003¢\u0006\u0004\b:\u00107\u001a\u000f\u0010;\u001a\u00020\tH\u0003¢\u0006\u0004\b;\u00107\u001a\u000f\u0010<\u001a\u00020\tH\u0003¢\u0006\u0004\b<\u00107\u001a\u000f\u0010=\u001a\u00020\tH\u0003¢\u0006\u0004\b=\u00107\u001a\u000f\u0010>\u001a\u00020\tH\u0003¢\u0006\u0004\b>\u00107\u001a\u000f\u0010?\u001a\u00020\tH\u0003¢\u0006\u0004\b?\u00107\u001a\u000f\u0010@\u001a\u00020\tH\u0003¢\u0006\u0004\b@\u00107\u001a%\u0010C\u001a\u00020\t2\u0006\u0010B\u001a\u00020A2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\bC\u0010D\u001a+\u0010H\u001a\u00020\t2\u0006\u0010F\u001a\u00020E2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\t0\u0011H\u0003¢\u0006\u0004\bH\u0010I\u001a\u000f\u0010J\u001a\u00020\tH\u0003¢\u0006\u0004\bJ\u00107\u001a\u000f\u0010K\u001a\u00020\tH\u0003¢\u0006\u0004\bK\u00107\u001a\u000f\u0010L\u001a\u00020\tH\u0003¢\u0006\u0004\bL\u00107\u001a\u000f\u0010M\u001a\u00020\tH\u0003¢\u0006\u0004\bM\u00107\u001a%\u0010P\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\bP\u0010Q\u001aO\u0010R\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\bR\u0010S\"\u0014\u0010U\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V\"\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y\"\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\\"\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010\\\"\u0014\u0010^\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010\\\"\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020N0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010a\"\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020N0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010a\"\u0014\u0010c\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010V¨\u0006u²\u0006\u0012\u0010d\u001a\b\u0012\u0004\u0012\u00020\t0\b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010e\u001a\b\u0012\u0004\u0012\u00020\t0\b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010g\u001a\b\u0012\u0004\u0012\u00020\t0\b8\nX\u008a\u0084\u0002²\u0006\u0018\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u00118\nX\u008a\u0084\u0002²\u0006\u0012\u0010i\u001a\b\u0012\u0004\u0012\u00020\t0\b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010j\u001a\b\u0012\u0004\u0012\u00020\t0\b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010k\u001a\b\u0012\u0004\u0012\u00020\t0\b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010l\u001a\b\u0012\u0004\u0012\u00020\t0\b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010m\u001a\b\u0012\u0004\u0012\u00020\t0\b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\nX\u008a\u0084\u0002²\u0006\u0018\u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010p\u001a\u00020E8\nX\u008a\u0084\u0002²\u0006\f\u0010r\u001a\u00020q8\nX\u008a\u0084\u0002²\u0006\f\u0010s\u001a\u00020)8\nX\u008a\u0084\u0002²\u0006\f\u0010t\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "", "initialTab", "Lcom/wispr/ui/dashboard/DashboardViewModel;", "dashboardViewModel", "", "shouldOpenDrawer", "Lkotlin/Function0;", "", "onDrawerOpened", "Lkotlinx/coroutines/flow/Flow;", "reviewNotificationEvent", "onReportIssueClicked", "onShareFeedbackClicked", "onSettingsClicked", "onAccountClicked", "Lkotlin/Function1;", "onReportTranscriptionClicked", "onGoToAccessibilitySettingsClick", "onRestartAccessibilityClick", "onFixAccessibilityInSettingsClick", "onOpenAutostartSettingsClick", "ghostUpdateAvailable", "onUpdateAppClick", "onStylePersonalizationClicked", "onPlanPageClicked", "DashboardScreen", "(Lav3;Ljava/lang/String;Lcom/wispr/ui/dashboard/DashboardViewModel;ZLkotlin/jvm/functions/Function0;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lyo0;III)V", "Landroidx/compose/material3/g;", "drawerState", "isHomeTab", "onCloseDrawer", "onSelectHomeTab", "DashboardBackAndKeyboardEffects", "(Landroidx/compose/material3/g;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "userName", "userEmail", "userInitials", "onClick", "avatarUrl", "Lcom/wispr/payment/repository/PlanState;", "planState", "ProfileCard", "(Lav3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lcom/wispr/payment/repository/PlanState;Lyo0;II)V", "label", "isEnterprise", "isPaid", "isBasic", "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "previewPlan", "(Ljava/lang/String;ZZZ)Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "ProfileCardPreview", "(Lcom/wispr/payment/repository/PlanState;Ljava/lang/String;Lyo0;II)V", "ProfileCardFreePreview", "(Lyo0;I)V", "ProfileCardProPreview", "ProfileCardProTrialPreview", "ProfileCardStudentPreview", "ProfileCardGrowthPreview", "ProfileCardEnterprisePreview", "ProfileCardLoadingPreview", "ProfileCardErrorPreview", "ProfileCardSignedOutPreview", "ProfileCardLongNameLargeFontPreview", "Lcom/wispr/ui/payment/monetization/MonetizationViewModel;", "viewModel", "DrawerUpgradeButton", "(Lcom/wispr/ui/payment/monetization/MonetizationViewModel;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "Lcom/wispr/ui/dashboard/DashboardNavEntry;", "selectedEntry", "onEntryClick", "DashboardBottomBar", "(Lcom/wispr/ui/dashboard/DashboardNavEntry;Lkotlin/jvm/functions/Function1;Lyo0;I)V", "DashboardBottomBarHomePreview", "DashboardBottomBarDictionaryPreview", "DashboardBottomBarStylePreview", "DashboardBottomBarSnippetsPreview", "Lcom/wispr/ui/dashboard/DrawerEntry;", "entry", "DrawerEntryItem", "(Lcom/wispr/ui/dashboard/DrawerEntry;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "handleDrawerEntryClick", "(Lcom/wispr/ui/dashboard/DrawerEntry;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lwk0;", "AvatarBackgroundColor", "J", "Lbf1;", "AvatarSize", "F", "Lc86;", "AvatarTextStyle", "Lc86;", "ProfileNameTextStyle", "profileEmailTextStyle", "", "supportDrawerEntries", "Ljava/util/List;", "generalDrawerEntries", "DrawerDividerColor", "currentOnAccountClicked", "currentOnReportIssueClicked", "currentOnShareFeedbackClicked", "currentOnSettingsClicked", "currentOnReportTranscriptionClicked", "currentOnGoToAccessibilitySettingsClick", "currentOnRestartAccessibilityClick", "currentOnFixAccessibilityInSettingsClick", "currentOnOpenAutostartSettingsClick", "currentOnUpdateAppClick", "currentOnStylePersonalizationClicked", "currentOnPlanPageClicked", "currentSelectedNavEntry", "Lcom/wispr/ui/dashboard/UserProfile;", "userProfile", "planLabelState", "eligible", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DashboardScreenKt {
    private static final long AvatarBackgroundColor = ColorKt.getWVividPurple();
    private static final float AvatarSize = 80.0f;
    private static final c86 AvatarTextStyle = c86.m2902a(TypeKt.getH1MobileStyle(), wk0.f41513f, ba4.m2356o(28.0f, 4294967296L), null, null, 0, 0, null, 16777212);
    private static final long DrawerDividerColor;
    private static final List<DrawerEntry> generalDrawerEntries;
    private static final List<DrawerEntry> supportDrawerEntries;
    private static final c86 ProfileNameTextStyle = c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral900(), ba4.m2351j(28), b22.f7394N, null, 0, ba4.m2351j(34), null, 16646136);
    private static final c86 profileEmailTextStyle = c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral500(), ba4.m2351j(15), null, null, 0, ba4.m2351j(20), null, 16646140);

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DrawerEntry.values().length];
            try {
                iArr[DrawerEntry.ReportIssue.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DrawerEntry.ShareFeedback.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DrawerEntry.Settings.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DrawerEntry.Account.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        qm1 entries = DrawerEntry.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (((DrawerEntry) obj).getSection() == DrawerSection.Support) {
                arrayList.add(obj);
            }
        }
        supportDrawerEntries = arrayList;
        qm1 entries2 = DrawerEntry.getEntries();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : entries2) {
            if (((DrawerEntry) obj2).getSection() == DrawerSection.General) {
                arrayList2.add(obj2);
            }
        }
        generalDrawerEntries = arrayList2;
        DrawerDividerColor = wk0.m20551c(0.3f, ColorKt.getM3Gray());
    }

    private static final void DashboardBackAndKeyboardEffects(C0252g c0252g, boolean z, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2041099029);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11832f(c0252g) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11834g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var.m11836h(function02) ? 2048 : 1024;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 1171) != 1170)) {
            nq5 nq5Var = (nq5) gp0Var.m11840j(AbstractC0421m.f4878p);
            WeakHashMap weakHashMap = hu6.f20914w;
            boolean booleanValue = ((Boolean) vg6.m20060f(gp0Var).f20917c.f8728d.getValue()).booleanValue();
            DrawerValue drawerValue = (DrawerValue) c0252g.f3346b.f1876i.getValue();
            boolean m11832f = ((i2 & 14) == 4) | gp0Var.m11832f(nq5Var);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11832f || m11815Q == tf6Var) {
                m11815Q = new DashboardScreenKt$DashboardBackAndKeyboardEffects$1$1(c0252g, nq5Var, null);
                gp0Var.m11851o0(m11815Q);
            }
            tj1.m19490d(gp0Var, drawerValue, (Function2) m11815Q);
            boolean z2 = c0252g.m871c() || ((DrawerValue) c0252g.f3346b.f1876i.getValue()) == DrawerValue.f3135e;
            boolean z3 = z2 || !z;
            boolean m11834g = ((i2 & 7168) == 2048) | ((i2 & 896) == 256) | gp0Var.m11834g(z2) | gp0Var.m11834g(booleanValue) | gp0Var.m11832f(nq5Var);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj = m11815Q2;
            if (m11834g || m11815Q2 == tf6Var) {
                vy0 vy0Var = new vy0();
                vy0Var.f40808e = z2;
                vy0Var.f40810v = function0;
                vy0Var.f40809i = booleanValue;
                vy0Var.f40806A = nq5Var;
                vy0Var.f40811w = function02;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(vy0Var);
                obj = vy0Var;
            }
            u26.m19698a(z3, 0, (Function0) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2231d5 c2231d5 = new C2231d5(1);
            c2231d5.f15635A = c0252g;
            c2231d5.f15637e = z;
            c2231d5.f15638i = function0;
            c2231d5.f15639v = function02;
            c2231d5.f15640w = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2231d5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBackAndKeyboardEffects$lambda$1$0(boolean z, Function0 function0, boolean z2, nq5 nq5Var, Function0 function02) {
        if (z) {
            function0.invoke();
        } else if (!z2) {
            function02.invoke();
        } else if (nq5Var != null) {
            ((q71) nq5Var).m18153a();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBackAndKeyboardEffects$lambda$2(C0252g c0252g, boolean z, Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        DashboardBackAndKeyboardEffects(c0252g, z, function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DashboardBottomBar(DashboardNavEntry dashboardNavEntry, Function1<? super DashboardNavEntry, Unit> function1, yo0 yo0Var, int i) {
        int i2;
        long j;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2094208008);
        int i3 = (i & 6) == 0 ? (gp0Var.m11828d(dashboardNavEntry.ordinal()) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11836h(function1) ? 32 : 16;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            long m3Gray = ColorKt.getM3Gray();
            long neutral900 = ColorKt.getNeutral900();
            long m3Gray2 = ColorKt.getM3Gray();
            long neutral500 = ColorKt.getNeutral500();
            long pageNavigationBarBackground = ColorKt.getPageNavigationBarBackground();
            long m20551c = wk0.m20551c(0.38f, m3Gray2);
            long m20551c2 = wk0.m20551c(0.38f, neutral500);
            fl0 fl0Var = (fl0) gp0Var.m11840j(gl0.f19464a);
            e14 e14Var = fl0Var.f18173f0;
            if (e14Var == null) {
                long m11724e = gl0.m11724e(fl0Var, f04.f17557c);
                long m11724e2 = gl0.m11724e(fl0Var, f04.f17561g);
                long m11724e3 = gl0.m11724e(fl0Var, f04.f17558d);
                ColorSchemeKeyTokens colorSchemeKeyTokens = f04.f17562h;
                long m11724e4 = gl0.m11724e(fl0Var, colorSchemeKeyTokens);
                ColorSchemeKeyTokens colorSchemeKeyTokens2 = f04.f17563i;
                i2 = i3;
                j = neutral500;
                e14Var = new e14(m11724e, m11724e2, m11724e3, m11724e4, gl0.m11724e(fl0Var, colorSchemeKeyTokens2), wk0.m20551c(0.38f, gl0.m11724e(fl0Var, colorSchemeKeyTokens)), wk0.m20551c(0.38f, gl0.m11724e(fl0Var, colorSchemeKeyTokens2)));
                fl0Var.f18173f0 = e14Var;
            } else {
                i2 = i3;
                j = neutral500;
            }
            long j2 = m3Gray != 16 ? m3Gray : e14Var.f16506a;
            if (neutral900 == 16) {
                neutral900 = e14Var.f16507b;
            }
            long j3 = neutral900;
            long j4 = pageNavigationBarBackground != 16 ? pageNavigationBarBackground : e14Var.f16508c;
            if (m3Gray2 == 16) {
                m3Gray2 = e14Var.f16509d;
            }
            e14 e14Var2 = new e14(j2, j3, j4, m3Gray2, j != 16 ? j : e14Var.f16510e, m20551c != 16 ? m20551c : e14Var.f16511f, m20551c2 != 16 ? m20551c2 : e14Var.f16512g);
            boolean z = (i2 & 112) == 32;
            Object m11815Q = gp0Var.m11815Q();
            if (z || m11815Q == xo0.f42596a) {
                qm1 entries = DashboardNavEntry.getEntries();
                int m19855a = um3.m19855a(ok0.m17613p(entries, 10));
                if (m19855a < 16) {
                    m19855a = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m19855a);
                for (Object obj : entries) {
                    C2392g4 c2392g4 = new C2392g4(21);
                    c2392g4.f18749e = function1;
                    c2392g4.f18750i = (DashboardNavEntry) obj;
                    VarHandle.storeStoreFence();
                    linkedHashMap.put(obj, c2392g4);
                }
                gp0Var.m11851o0(linkedHashMap);
                m11815Q = linkedHashMap;
            }
            long bottomNavBarBackground = ColorKt.getBottomNavBarBackground();
            C2441hg c2441hg = new C2441hg(2);
            c2441hg.f20535e = dashboardNavEntry;
            c2441hg.f20537v = (Map) m11815Q;
            c2441hg.f20536i = e14Var2;
            VarHandle.storeStoreFence();
            bl5.m2580a(null, bottomNavBarBackground, 0L, null, i13.m12497E(-1347317501, c2441hg, gp0Var), gp0Var, 196608);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3198ji c3198ji = new C3198ji(7);
            c3198ji.f25784i = dashboardNavEntry;
            c3198ji.f25785v = function1;
            c3198ji.f25783e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3198ji;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBar$lambda$0$0$0(Function1 function1, DashboardNavEntry dashboardNavEntry) {
        function1.invoke(dashboardNavEntry);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBar$lambda$1(DashboardNavEntry dashboardNavEntry, Map map, e14 e14Var, yo0 yo0Var, int i) {
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            for (DashboardNavEntry dashboardNavEntry2 : DashboardNavEntry.getEntries()) {
                boolean z = dashboardNavEntry2 == dashboardNavEntry;
                Function0 function0 = (Function0) C3248c.m14836d(map, dashboardNavEntry2);
                bw0 bw0Var = new bw0(i2);
                bw0Var.f8212e = z;
                bw0Var.f8213i = dashboardNavEntry2;
                VarHandle.storeStoreFence();
                C0303a m12497E = i13.m12497E(1394728818, bw0Var, gp0Var);
                C3829we c3829we = new C3829we(7);
                c3829we.f41383e = dashboardNavEntry2;
                VarHandle.storeStoreFence();
                bl5.m2581b(z, function0, m12497E, i13.m12497E(426767889, c3829we, gp0Var), null, false, e14Var, gp0Var, 3456);
            }
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBar$lambda$1$0$0(boolean z, DashboardNavEntry dashboardNavEntry, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qj2.m18301b(nf4.m16963r(z ? dashboardNavEntry.getSelectedIcon() : dashboardNavEntry.getIcon(), gp0Var, 0), null, null, 0L, gp0Var, 56, 12);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBar$lambda$1$0$1(DashboardNavEntry dashboardNavEntry, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(dashboardNavEntry.getLabel(), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getNavBarLabelStyle(), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBar$lambda$2(DashboardNavEntry dashboardNavEntry, Function1 function1, int i, yo0 yo0Var, int i2) {
        DashboardBottomBar(dashboardNavEntry, function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DashboardBottomBarDictionaryPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(2037667174);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DashboardNavEntry dashboardNavEntry = DashboardNavEntry.Dictionary;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new i60(24);
                gp0Var.m11851o0(m11815Q);
            }
            DashboardBottomBar(dashboardNavEntry, (Function1) m11815Q, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            j60 j60Var = new j60(23);
            j60Var.f25431e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = j60Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBarDictionaryPreview$lambda$0$0(DashboardNavEntry dashboardNavEntry) {
        dashboardNavEntry.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBarDictionaryPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        DashboardBottomBarDictionaryPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DashboardBottomBarHomePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1029020463);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DashboardNavEntry dashboardNavEntry = DashboardNavEntry.Home;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new i60(28);
                gp0Var.m11851o0(m11815Q);
            }
            DashboardBottomBar(dashboardNavEntry, (Function1) m11815Q, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(4);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBarHomePreview$lambda$0$0(DashboardNavEntry dashboardNavEntry) {
        dashboardNavEntry.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBarHomePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        DashboardBottomBarHomePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DashboardBottomBarSnippetsPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(815714374);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DashboardNavEntry dashboardNavEntry = DashboardNavEntry.Snippets;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new i60(25);
                gp0Var.m11851o0(m11815Q);
            }
            DashboardBottomBar(dashboardNavEntry, (Function1) m11815Q, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            j60 j60Var = new j60(24);
            j60Var.f25431e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = j60Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBarSnippetsPreview$lambda$0$0(DashboardNavEntry dashboardNavEntry) {
        dashboardNavEntry.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBarSnippetsPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        DashboardBottomBarSnippetsPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DashboardBottomBarStylePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1814881219);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DashboardNavEntry dashboardNavEntry = DashboardNavEntry.Style;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new i60(29);
                gp0Var.m11851o0(m11815Q);
            }
            DashboardBottomBar(dashboardNavEntry, (Function1) m11815Q, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(6);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBarStylePreview$lambda$0$0(DashboardNavEntry dashboardNavEntry) {
        dashboardNavEntry.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardBottomBarStylePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        DashboardBottomBarStylePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0997  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x096e  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DashboardScreen(av3 av3Var, String str, DashboardViewModel dashboardViewModel, boolean z, Function0<Unit> function0, Flow<Unit> flow, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function1<? super String, Unit> function1, Function0<Unit> function06, Function0<Unit> function07, Function0<Unit> function08, Function0<Unit> function09, boolean z2, Function0<Unit> function010, Function0<Unit> function011, Function1<? super String, Unit> function12, yo0 yo0Var, int i, int i2, int i3) {
        av3 av3Var2;
        int i4;
        String str2;
        int i5;
        boolean z3;
        int i6;
        Function0<Unit> function012;
        int i7;
        Function0<Unit> function013;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        DashboardViewModel dashboardViewModel2;
        Flow<Unit> flow2;
        Function0<Unit> function014;
        Function0<Unit> function015;
        Function0<Unit> function016;
        Function0<Unit> function017;
        Function0<Unit> function018;
        Function0<Unit> function019;
        Function0<Unit> function020;
        boolean z4;
        Function0<Unit> function021;
        Function0<Unit> function022;
        Function1<? super String, Unit> function13;
        gp0 gp0Var;
        Function0<Unit> function023;
        av3 av3Var3;
        Function1<? super String, Unit> function14;
        t05 m11860u;
        av3 av3Var4;
        DashboardViewModel dashboardViewModel3;
        Flow<Unit> flow3;
        Function0<Unit> function024;
        Function0<Unit> function025;
        Function0<Unit> function026;
        Function0<Unit> function027;
        Function1<? super String, Unit> function15;
        Function1<? super String, Unit> function16;
        Function0<Unit> function028;
        Function0<Unit> function029;
        Function0<Unit> function030;
        Function0<Unit> function031;
        Function0<Unit> function032;
        Function0<Unit> function033;
        Function0<Unit> function034;
        String str3;
        Function0<Unit> function035;
        Function0<Unit> function036;
        Function0<Unit> function037;
        av3 av3Var5;
        Function0<Unit> function038;
        Function0<Unit> function039;
        Function0<Unit> function040;
        Function0<Unit> function041;
        Function0<Unit> function042;
        Function0<Unit> function043;
        Function1<? super String, Unit> function17;
        Flow<Unit> flow4;
        int i30;
        Function0<Unit> function044;
        boolean z5;
        Function0<Unit> function045;
        Function1<? super String, Unit> function18;
        Function0<Unit> function046;
        Object obj;
        uy3 uy3Var;
        CoroutineScope coroutineScope;
        Object obj2;
        uy3 uy3Var2;
        Object obj3;
        Function0 function047;
        Object obj4;
        uy3 uy3Var3;
        uy3 uy3Var4;
        Object obj5;
        uy3 uy3Var5;
        Object obj6;
        Function0 function048;
        vz3 vz3Var;
        Object obj7;
        Function1 function19;
        Object obj8;
        int i31;
        int i32;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-655111038);
        int i33 = i3 & 1;
        if (i33 != 0) {
            i4 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i4 = (gp0Var2.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i4 = i;
        }
        int i34 = i3 & 2;
        if (i34 != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            str2 = str;
            i4 |= gp0Var2.m11832f(str2) ? 32 : 16;
            if ((i & 384) == 0) {
                if ((i3 & 4) == 0) {
                    if ((i & 512) == 0 ? gp0Var2.m11832f(dashboardViewModel) : gp0Var2.m11836h(dashboardViewModel)) {
                        i32 = y13.f42929j;
                        i4 |= i32;
                    }
                }
                i32 = 128;
                i4 |= i32;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i & 3072) == 0) {
                z3 = z;
                i4 |= gp0Var2.m11834g(z3) ? 2048 : 1024;
                i6 = i3 & 16;
                if (i6 != 0) {
                    i4 |= 24576;
                } else if ((i & 24576) == 0) {
                    function012 = function0;
                    i4 |= gp0Var2.m11836h(function012) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                    if ((i & 196608) == 0) {
                        if ((i3 & 32) == 0) {
                            if ((i & ETagPayloadStore.WRITE_BUFFER_BYTES) == 0 ? gp0Var2.m11832f(flow) : gp0Var2.m11836h(flow)) {
                                i31 = 131072;
                                i4 |= i31;
                            }
                        }
                        i31 = 65536;
                        i4 |= i31;
                    }
                    i7 = i3 & 64;
                    if (i7 == 0) {
                        i4 |= 1572864;
                        function013 = function02;
                    } else {
                        function013 = function02;
                        if ((i & 1572864) == 0) {
                            i4 |= gp0Var2.m11836h(function013) ? 1048576 : 524288;
                        }
                    }
                    i8 = i3 & 128;
                    if (i8 == 0) {
                        i4 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i9 = i4 | (gp0Var2.m11836h(function03) ? 8388608 : 4194304);
                        i10 = i3 & y13.f42929j;
                        if (i10 != 0) {
                            i9 |= 100663296;
                        } else if ((i & 100663296) == 0) {
                            i11 = i10;
                            i9 |= gp0Var2.m11836h(function04) ? 67108864 : 33554432;
                            i12 = i3 & 512;
                            if (i12 == 0) {
                                i9 |= WordLimitSheetLaunch.FLAGS;
                                i13 = i12;
                            } else if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
                                i13 = i12;
                                i9 |= gp0Var2.m11836h(function05) ? 536870912 : BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
                            } else {
                                i13 = i12;
                            }
                            i14 = i9;
                            i15 = i3 & 1024;
                            if (i15 == 0) {
                                i17 = i2 | 6;
                                i16 = i15;
                            } else if ((i2 & 6) == 0) {
                                i16 = i15;
                                i17 = i2 | (gp0Var2.m11836h(function1) ? 4 : 2);
                            } else {
                                i16 = i15;
                                i17 = i2;
                            }
                            i18 = i3 & 2048;
                            if (i18 == 0) {
                                i17 |= 48;
                                i19 = i18;
                            } else if ((i2 & 48) == 0) {
                                i19 = i18;
                                i17 |= gp0Var2.m11836h(function06) ? 32 : 16;
                            } else {
                                i19 = i18;
                            }
                            int i35 = i17;
                            i20 = i3 & 4096;
                            if (i20 == 0) {
                                i21 = i35 | 384;
                            } else if ((i2 & 384) == 0) {
                                i21 = i35 | (gp0Var2.m11836h(function07) ? y13.f42929j : 128);
                            } else {
                                i21 = i35;
                            }
                            i22 = i3 & 8192;
                            if (i22 == 0) {
                                i23 = i21 | 3072;
                            } else {
                                int i36 = i21;
                                if ((i2 & 3072) == 0) {
                                    i23 = i36 | (gp0Var2.m11836h(function08) ? 2048 : 1024);
                                } else {
                                    i23 = i36;
                                }
                            }
                            i24 = i3 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                            if (i24 == 0) {
                                i25 = i23 | 24576;
                            } else {
                                i25 = i23;
                                if ((i2 & 24576) == 0) {
                                    i25 |= gp0Var2.m11836h(function09) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                                    i26 = i3 & 32768;
                                    if (i26 != 0) {
                                        i25 |= 196608;
                                    } else if ((i2 & 196608) == 0) {
                                        i25 |= gp0Var2.m11834g(z2) ? 131072 : 65536;
                                    }
                                    i27 = i3 & ETagPayloadStore.CHUNK_CHARS;
                                    if (i27 != 0) {
                                        i25 |= 1572864;
                                    } else if ((i2 & 1572864) == 0) {
                                        i25 |= gp0Var2.m11836h(function010) ? 1048576 : 524288;
                                    }
                                    i28 = i3 & 131072;
                                    if (i28 != 0) {
                                        i25 |= 12582912;
                                    } else if ((i2 & 12582912) == 0) {
                                        i25 |= gp0Var2.m11836h(function011) ? 8388608 : 4194304;
                                    }
                                    i29 = i3 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                                    if (i29 != 0) {
                                        i25 |= 100663296;
                                    } else if ((i2 & 100663296) == 0) {
                                        i25 |= gp0Var2.m11836h(function12) ? 67108864 : 33554432;
                                    }
                                    if (gp0Var2.m11817V(i14 & 1, (i14 & 306783379) == 306783378 || (i25 & 38347923) != 38347922)) {
                                        gp0Var2.m11823a0();
                                        int i37 = i & 1;
                                        Object obj9 = xo0.f42596a;
                                        if (i37 == 0 || gp0Var2.m11801C()) {
                                            av3 av3Var6 = i33 != 0 ? xu3.f42743d : av3Var2;
                                            String str4 = i34 != 0 ? null : str2;
                                            if ((i3 & 4) != 0) {
                                                mp6 m19815a = uh3.m19815a(gp0Var2);
                                                if (m19815a == null) {
                                                    ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                                    return;
                                                } else {
                                                    av3Var4 = av3Var6;
                                                    dashboardViewModel3 = (DashboardViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(DashboardViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var2), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var2);
                                                    i14 &= -897;
                                                }
                                            } else {
                                                av3Var4 = av3Var6;
                                                dashboardViewModel3 = dashboardViewModel;
                                            }
                                            if (i5 != 0) {
                                                z3 = false;
                                            }
                                            int i38 = 26;
                                            if (i6 != 0) {
                                                Object m11815Q = gp0Var2.m11815Q();
                                                if (m11815Q == obj9) {
                                                    m11815Q = new fo0(i38);
                                                    gp0Var2.m11851o0(m11815Q);
                                                }
                                                function012 = (Function0) m11815Q;
                                            }
                                            if ((i3 & 32) != 0) {
                                                flow3 = FlowKt.m15474q();
                                                i14 &= -458753;
                                            } else {
                                                flow3 = flow;
                                            }
                                            if (i7 != 0) {
                                                Object m11815Q2 = gp0Var2.m11815Q();
                                                if (m11815Q2 == obj9) {
                                                    m11815Q2 = new fo0(29);
                                                    gp0Var2.m11851o0(m11815Q2);
                                                }
                                                function013 = (Function0) m11815Q2;
                                            }
                                            if (i8 != 0) {
                                                Object m11815Q3 = gp0Var2.m11815Q();
                                                if (m11815Q3 == obj9) {
                                                    m11815Q3 = new qy0(0);
                                                    gp0Var2.m11851o0(m11815Q3);
                                                }
                                                function024 = (Function0) m11815Q3;
                                            } else {
                                                function024 = function03;
                                            }
                                            if (i11 != 0) {
                                                Object m11815Q4 = gp0Var2.m11815Q();
                                                if (m11815Q4 == obj9) {
                                                    m11815Q4 = new qy0(1);
                                                    gp0Var2.m11851o0(m11815Q4);
                                                }
                                                function025 = (Function0) m11815Q4;
                                            } else {
                                                function025 = function04;
                                            }
                                            if (i13 != 0) {
                                                Object m11815Q5 = gp0Var2.m11815Q();
                                                if (m11815Q5 == obj9) {
                                                    m11815Q5 = new qy0(2);
                                                    gp0Var2.m11851o0(m11815Q5);
                                                }
                                                function026 = (Function0) m11815Q5;
                                            } else {
                                                function026 = function05;
                                            }
                                            if (i16 != 0) {
                                                Object m11815Q6 = gp0Var2.m11815Q();
                                                if (m11815Q6 == obj9) {
                                                    function027 = function026;
                                                    m11815Q6 = new i60(27);
                                                    gp0Var2.m11851o0(m11815Q6);
                                                } else {
                                                    function027 = function026;
                                                }
                                                function15 = (Function1) m11815Q6;
                                            } else {
                                                function027 = function026;
                                                function15 = function1;
                                            }
                                            if (i19 != 0) {
                                                Object m11815Q7 = gp0Var2.m11815Q();
                                                if (m11815Q7 == obj9) {
                                                    function16 = function15;
                                                    m11815Q7 = new qy0(3);
                                                    gp0Var2.m11851o0(m11815Q7);
                                                } else {
                                                    function16 = function15;
                                                }
                                                function028 = (Function0) m11815Q7;
                                            } else {
                                                function16 = function15;
                                                function028 = function06;
                                            }
                                            if (i20 != 0) {
                                                Object m11815Q8 = gp0Var2.m11815Q();
                                                if (m11815Q8 == obj9) {
                                                    function029 = function028;
                                                    m11815Q8 = new qy0(4);
                                                    gp0Var2.m11851o0(m11815Q8);
                                                } else {
                                                    function029 = function028;
                                                }
                                                function030 = (Function0) m11815Q8;
                                            } else {
                                                function029 = function028;
                                                function030 = function07;
                                            }
                                            if (i22 != 0) {
                                                Object m11815Q9 = gp0Var2.m11815Q();
                                                if (m11815Q9 == obj9) {
                                                    function031 = function030;
                                                    m11815Q9 = new qy0(5);
                                                    gp0Var2.m11851o0(m11815Q9);
                                                } else {
                                                    function031 = function030;
                                                }
                                                function032 = (Function0) m11815Q9;
                                            } else {
                                                function031 = function030;
                                                function032 = function08;
                                            }
                                            if (i24 != 0) {
                                                Object m11815Q10 = gp0Var2.m11815Q();
                                                if (m11815Q10 == obj9) {
                                                    function033 = function032;
                                                    m11815Q10 = new qy0(6);
                                                    gp0Var2.m11851o0(m11815Q10);
                                                } else {
                                                    function033 = function032;
                                                }
                                                function034 = (Function0) m11815Q10;
                                            } else {
                                                function033 = function032;
                                                function034 = function09;
                                            }
                                            boolean z6 = i26 != 0 ? false : z2;
                                            Function0<Unit> function049 = function034;
                                            if (i27 != 0) {
                                                Object m11815Q11 = gp0Var2.m11815Q();
                                                if (m11815Q11 == obj9) {
                                                    str3 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner";
                                                    m11815Q11 = new fo0(27);
                                                    gp0Var2.m11851o0(m11815Q11);
                                                } else {
                                                    str3 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner";
                                                }
                                                function035 = (Function0) m11815Q11;
                                            } else {
                                                str3 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner";
                                                function035 = function010;
                                            }
                                            if (i28 != 0) {
                                                Object m11815Q12 = gp0Var2.m11815Q();
                                                if (m11815Q12 == obj9) {
                                                    function036 = function035;
                                                    m11815Q12 = new fo0(28);
                                                    gp0Var2.m11851o0(m11815Q12);
                                                } else {
                                                    function036 = function035;
                                                }
                                                function037 = (Function0) m11815Q12;
                                            } else {
                                                function036 = function035;
                                                function037 = function011;
                                            }
                                            if (i29 != 0) {
                                                Object m11815Q13 = gp0Var2.m11815Q();
                                                if (m11815Q13 == obj9) {
                                                    function046 = function037;
                                                    m11815Q13 = new i60(26);
                                                    gp0Var2.m11851o0(m11815Q13);
                                                } else {
                                                    function046 = function037;
                                                }
                                                av3Var5 = av3Var4;
                                                function038 = function036;
                                                function039 = function029;
                                                function040 = function031;
                                                function041 = function033;
                                                function043 = function046;
                                                function17 = (Function1) m11815Q13;
                                                flow4 = flow3;
                                                i30 = i14;
                                                function044 = function025;
                                                z5 = z6;
                                                str2 = str4;
                                                function045 = function027;
                                                function18 = function16;
                                                function042 = function049;
                                            } else {
                                                Function0<Unit> function050 = function037;
                                                av3Var5 = av3Var4;
                                                function038 = function036;
                                                function039 = function029;
                                                function040 = function031;
                                                function041 = function033;
                                                function042 = function049;
                                                function043 = function050;
                                                function17 = function12;
                                                flow4 = flow3;
                                                i30 = i14;
                                                function044 = function025;
                                                z5 = z6;
                                                str2 = str4;
                                                function045 = function027;
                                                function18 = function16;
                                            }
                                        } else {
                                            gp0Var2.m11820Y();
                                            if ((i3 & 4) != 0) {
                                                i14 &= -897;
                                            }
                                            if ((i3 & 32) != 0) {
                                                i14 &= -458753;
                                            }
                                            dashboardViewModel3 = dashboardViewModel;
                                            flow4 = flow;
                                            function024 = function03;
                                            function18 = function1;
                                            function039 = function06;
                                            function040 = function07;
                                            function041 = function08;
                                            function042 = function09;
                                            z5 = z2;
                                            function038 = function010;
                                            function043 = function011;
                                            function17 = function12;
                                            str3 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner";
                                            av3Var5 = av3Var2;
                                            i30 = i14;
                                            function044 = function04;
                                            function045 = function05;
                                        }
                                        gp0Var2.m11856r();
                                        DrawerValue drawerValue = DrawerValue.f3134d;
                                        Function0<Unit> function051 = function042;
                                        C0252g m17349f = o04.m17349f(gp0Var2);
                                        Function0<Unit> function052 = function041;
                                        Object m11815Q14 = gp0Var2.m11815Q();
                                        if (m11815Q14 == obj9) {
                                            m11815Q14 = tj1.m19495i(EmptyCoroutineContext.f27357d, gp0Var2);
                                            gp0Var2.m11851o0(m11815Q14);
                                        }
                                        CoroutineScope coroutineScope2 = (CoroutineScope) m11815Q14;
                                        Unit unit = Unit.f27308a;
                                        Function0<Unit> function053 = function040;
                                        Function0<Unit> function054 = function039;
                                        boolean z7 = (((i30 & 896) ^ 384) > 256 && gp0Var2.m11836h(dashboardViewModel3)) || (i30 & 384) == 256;
                                        Object m11815Q15 = gp0Var2.m11815Q();
                                        Object obj10 = m11815Q15;
                                        if (z7 || m11815Q15 == obj9) {
                                            C0629b0 c0629b0 = new C0629b0(17);
                                            c0629b0.f7349e = dashboardViewModel3;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(c0629b0);
                                            obj10 = c0629b0;
                                        }
                                        DashboardViewModel dashboardViewModel4 = dashboardViewModel3;
                                        bc3.m2418a(unit, null, (Function1) obj10, gp0Var2, 6);
                                        mp6 m19815a2 = uh3.m19815a(gp0Var2);
                                        if (m19815a2 == null) {
                                            ra0.m18551p(str3);
                                            return;
                                        }
                                        MonetizationViewModel monetizationViewModel = (MonetizationViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(MonetizationViewModel.class), m19815a2, null, ls2.m16230n(m19815a2, gp0Var2), m19815a2 instanceof ib2 ? ((ib2) m19815a2).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var2);
                                        boolean m11832f = gp0Var2.m11832f(m17349f) | gp0Var2.m11836h(monetizationViewModel);
                                        Object m11815Q16 = gp0Var2.m11815Q();
                                        if (m11832f || m11815Q16 == obj9) {
                                            m11815Q16 = new DashboardScreenKt$DashboardScreen$15$1(m17349f, monetizationViewModel, null);
                                            gp0Var2.m11851o0(m11815Q16);
                                        }
                                        tj1.m19490d(gp0Var2, m17349f, (Function2) m11815Q16);
                                        Boolean valueOf = Boolean.valueOf(z3);
                                        boolean m11832f2 = ((i30 & 7168) == 2048) | gp0Var2.m11832f(m17349f) | ((57344 & i30) == 16384);
                                        Object m11815Q17 = gp0Var2.m11815Q();
                                        if (m11832f2 || m11815Q17 == obj9) {
                                            m11815Q17 = new DashboardScreenKt$DashboardScreen$16$1(z3, m17349f, function012, null);
                                            gp0Var2.m11851o0(m11815Q17);
                                        }
                                        tj1.m19490d(gp0Var2, valueOf, (Function2) m11815Q17);
                                        boolean z8 = (i30 & 112) == 32;
                                        Object m11815Q18 = gp0Var2.m11815Q();
                                        if (z8 || m11815Q18 == obj9) {
                                            if (str2 != null) {
                                                int hashCode = str2.hashCode();
                                                if (hashCode != 109780401) {
                                                    if (hashCode != 447049878) {
                                                        if (hashCode == 513815286 && str2.equals(DashboardContractKt.TAB_SNIPPETS)) {
                                                            obj = DashboardTabRoute.SnippetsRoute.INSTANCE;
                                                            m11815Q18 = obj;
                                                            gp0Var2.m11851o0(m11815Q18);
                                                        }
                                                    } else if (str2.equals(DashboardContractKt.TAB_DICTIONARY)) {
                                                        obj = DashboardTabRoute.DictionaryRoute.INSTANCE;
                                                        m11815Q18 = obj;
                                                        gp0Var2.m11851o0(m11815Q18);
                                                    }
                                                } else if (str2.equals(DashboardContractKt.TAB_STYLE)) {
                                                    obj = DashboardTabRoute.StyleRoute.INSTANCE;
                                                    m11815Q18 = obj;
                                                    gp0Var2.m11851o0(m11815Q18);
                                                }
                                            }
                                            obj = DashboardTabRoute.HomeRoute.INSTANCE;
                                            m11815Q18 = obj;
                                            gp0Var2.m11851o0(m11815Q18);
                                        }
                                        vz3 m16428s = ma4.m16428s(new c04[]{(DashboardTabRoute) m11815Q18}, gp0Var2);
                                        Object m14764U = CollectionsKt.m14764U(m16428s);
                                        m14764U.getClass();
                                        DashboardTabRoute dashboardTabRoute = (DashboardTabRoute) m14764U;
                                        DashboardNavEntry fromRoute = DashboardNavEntry.INSTANCE.fromRoute(dashboardTabRoute);
                                        float f = ua6.f39355a;
                                        ta6 m19769c = ua6.m19769c(ColorKt.getNeutral100(), 0L, 0L, 0L, 0L, 0L, gp0Var2, 62);
                                        String str5 = str2;
                                        uy3 m989k = AbstractC0302h.m989k(function045, gp0Var2);
                                        Function0<Unit> function055 = function045;
                                        uy3 m989k2 = AbstractC0302h.m989k(function013, gp0Var2);
                                        Function0<Unit> function056 = function013;
                                        uy3 m989k3 = AbstractC0302h.m989k(function024, gp0Var2);
                                        Function0<Unit> function057 = function024;
                                        uy3 m989k4 = AbstractC0302h.m989k(function044, gp0Var2);
                                        Function0<Unit> function058 = function044;
                                        uy3 m989k5 = AbstractC0302h.m989k(function18, gp0Var2);
                                        Function0<Unit> function059 = function012;
                                        boolean z9 = z3;
                                        uy3 m989k6 = AbstractC0302h.m989k(function054, gp0Var2);
                                        Function1<? super String, Unit> function110 = function18;
                                        uy3 m989k7 = AbstractC0302h.m989k(function053, gp0Var2);
                                        uy3 m989k8 = AbstractC0302h.m989k(function052, gp0Var2);
                                        uy3 m989k9 = AbstractC0302h.m989k(function051, gp0Var2);
                                        uy3 m989k10 = AbstractC0302h.m989k(function038, gp0Var2);
                                        Function0<Unit> function060 = function043;
                                        uy3 m989k11 = AbstractC0302h.m989k(function060, gp0Var2);
                                        Function1<? super String, Unit> function111 = function17;
                                        uy3 m989k12 = AbstractC0302h.m989k(function111, gp0Var2);
                                        Object m11815Q19 = gp0Var2.m11815Q();
                                        if (m11815Q19 == obj9) {
                                            uy3Var = m989k12;
                                            my0 my0Var = new my0(0);
                                            coroutineScope = coroutineScope2;
                                            my0Var.f31726e = coroutineScope;
                                            my0Var.f31727i = m17349f;
                                            my0Var.f31728v = m989k;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(my0Var);
                                            obj2 = my0Var;
                                        } else {
                                            uy3Var = m989k12;
                                            coroutineScope = coroutineScope2;
                                            obj2 = m11815Q19;
                                        }
                                        Function0 function061 = (Function0) obj2;
                                        Object m11815Q20 = gp0Var2.m11815Q();
                                        if (m11815Q20 == obj9) {
                                            uy3Var2 = m989k11;
                                            ny0 ny0Var = new ny0(0);
                                            ny0Var.f32791e = coroutineScope;
                                            ny0Var.f32792i = m17349f;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(ny0Var);
                                            obj3 = ny0Var;
                                        } else {
                                            uy3Var2 = m989k11;
                                            obj3 = m11815Q20;
                                        }
                                        Function0 function062 = (Function0) obj3;
                                        boolean m11832f3 = gp0Var2.m11832f(m17349f);
                                        Object m11815Q21 = gp0Var2.m11815Q();
                                        if (m11832f3 || m11815Q21 == obj9) {
                                            function047 = function062;
                                            oy0 oy0Var = new oy0(0);
                                            oy0Var.f34086e = m17349f;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(oy0Var);
                                            obj4 = oy0Var;
                                        } else {
                                            function047 = function062;
                                            obj4 = m11815Q21;
                                        }
                                        Function0 function063 = (Function0) obj4;
                                        Object m11815Q22 = gp0Var2.m11815Q();
                                        if (m11815Q22 == obj9) {
                                            ArrayList m14769Z = CollectionsKt.m14769Z(generalDrawerEntries, supportDrawerEntries);
                                            uy3Var3 = m989k10;
                                            int m19855a = um3.m19855a(ok0.m17613p(m14769Z, 10));
                                            if (m19855a < 16) {
                                                m19855a = 16;
                                            }
                                            LinkedHashMap linkedHashMap = new LinkedHashMap(m19855a);
                                            Iterator it = m14769Z.iterator();
                                            while (it.hasNext()) {
                                                Object next = it.next();
                                                uy3 uy3Var6 = m989k9;
                                                py0 py0Var = new py0();
                                                py0Var.f35051d = coroutineScope;
                                                py0Var.f35052e = (DrawerEntry) next;
                                                py0Var.f35053i = m17349f;
                                                py0Var.f35054v = m989k2;
                                                py0Var.f35055w = m989k3;
                                                py0Var.f35049A = m989k4;
                                                py0Var.f35050B = m989k;
                                                VarHandle.storeStoreFence();
                                                linkedHashMap.put(next, py0Var);
                                                it = it;
                                                m989k9 = uy3Var6;
                                            }
                                            uy3Var4 = m989k9;
                                            gp0Var2.m11851o0(linkedHashMap);
                                            obj5 = linkedHashMap;
                                        } else {
                                            uy3Var3 = m989k10;
                                            uy3Var4 = m989k9;
                                            obj5 = m11815Q22;
                                        }
                                        Map map = (Map) obj5;
                                        Object m11815Q23 = gp0Var2.m11815Q();
                                        Object obj11 = m11815Q23;
                                        if (m11815Q23 == obj9) {
                                            C2477ig c2477ig = new C2477ig(6);
                                            c2477ig.f21557e = m989k5;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(c2477ig);
                                            obj11 = c2477ig;
                                        }
                                        Function1 function112 = (Function1) obj11;
                                        Object m11815Q24 = gp0Var2.m11815Q();
                                        Object obj12 = m11815Q24;
                                        if (m11815Q24 == obj9) {
                                            C3186j6 c3186j6 = new C3186j6(9);
                                            c3186j6.f25429e = m989k6;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(c3186j6);
                                            obj12 = c3186j6;
                                        }
                                        Function0 function064 = (Function0) obj12;
                                        Object m11815Q25 = gp0Var2.m11815Q();
                                        Object obj13 = m11815Q25;
                                        if (m11815Q25 == obj9) {
                                            C3186j6 c3186j62 = new C3186j6(10);
                                            c3186j62.f25429e = m989k7;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(c3186j62);
                                            obj13 = c3186j62;
                                        }
                                        Function0 function065 = (Function0) obj13;
                                        Object m11815Q26 = gp0Var2.m11815Q();
                                        Object obj14 = m11815Q26;
                                        if (m11815Q26 == obj9) {
                                            C3186j6 c3186j63 = new C3186j6(11);
                                            c3186j63.f25429e = m989k8;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(c3186j63);
                                            obj14 = c3186j63;
                                        }
                                        Function0 function066 = (Function0) obj14;
                                        Object m11815Q27 = gp0Var2.m11815Q();
                                        Object obj15 = m11815Q27;
                                        if (m11815Q27 == obj9) {
                                            C3186j6 c3186j64 = new C3186j6(12);
                                            c3186j64.f25429e = uy3Var4;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(c3186j64);
                                            obj15 = c3186j64;
                                        }
                                        Function0 function067 = (Function0) obj15;
                                        Object m11815Q28 = gp0Var2.m11815Q();
                                        Object obj16 = m11815Q28;
                                        if (m11815Q28 == obj9) {
                                            C3186j6 c3186j65 = new C3186j6(13);
                                            c3186j65.f25429e = uy3Var3;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(c3186j65);
                                            obj16 = c3186j65;
                                        }
                                        Function0 function068 = (Function0) obj16;
                                        Object m11815Q29 = gp0Var2.m11815Q();
                                        int i39 = 14;
                                        Object obj17 = m11815Q29;
                                        if (m11815Q29 == obj9) {
                                            C3186j6 c3186j66 = new C3186j6(i39);
                                            c3186j66.f25429e = uy3Var2;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(c3186j66);
                                            obj17 = c3186j66;
                                        }
                                        Function0 function069 = (Function0) obj17;
                                        Object m11815Q30 = gp0Var2.m11815Q();
                                        if (m11815Q30 == obj9) {
                                            C3186j6 c3186j67 = new C3186j6(15);
                                            uy3Var5 = uy3Var;
                                            c3186j67.f25429e = uy3Var5;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(c3186j67);
                                            obj6 = c3186j67;
                                        } else {
                                            uy3Var5 = uy3Var;
                                            obj6 = m11815Q30;
                                        }
                                        Function0 function070 = (Function0) obj6;
                                        Object m11815Q31 = gp0Var2.m11815Q();
                                        Object obj18 = m11815Q31;
                                        if (m11815Q31 == obj9) {
                                            my0 my0Var2 = new my0(1);
                                            my0Var2.f31726e = coroutineScope;
                                            my0Var2.f31727i = m17349f;
                                            my0Var2.f31728v = uy3Var5;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(my0Var2);
                                            obj18 = my0Var2;
                                        }
                                        Function0 function071 = (Function0) obj18;
                                        uy3 m989k13 = AbstractC0302h.m989k(fromRoute, gp0Var2);
                                        Object m11815Q32 = gp0Var2.m11815Q();
                                        if (m11815Q32 == obj9) {
                                            function048 = function069;
                                            C3889y c3889y = new C3889y(14);
                                            vz3Var = m16428s;
                                            c3889y.f42851e = vz3Var;
                                            c3889y.f42852i = m989k13;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(c3889y);
                                            obj7 = c3889y;
                                        } else {
                                            function048 = function069;
                                            vz3Var = m16428s;
                                            obj7 = m11815Q32;
                                        }
                                        Function1 function113 = (Function1) obj7;
                                        Object m11815Q33 = gp0Var2.m11815Q();
                                        if (m11815Q33 == obj9) {
                                            function19 = function112;
                                            C3914yn c3914yn = new C3914yn(6);
                                            c3914yn.f43542e = vz3Var;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(c3914yn);
                                            obj8 = c3914yn;
                                        } else {
                                            function19 = function112;
                                            obj8 = m11815Q33;
                                        }
                                        Function0 function072 = (Function0) obj8;
                                        Object m11815Q34 = gp0Var2.m11815Q();
                                        Object obj19 = m11815Q34;
                                        if (m11815Q34 == obj9) {
                                            ny0 ny0Var2 = new ny0(1);
                                            ny0Var2.f32791e = coroutineScope;
                                            ny0Var2.f32792i = m17349f;
                                            VarHandle.storeStoreFence();
                                            gp0Var2.m11851o0(ny0Var2);
                                            obj19 = ny0Var2;
                                        }
                                        ry0 ry0Var = new ry0(0);
                                        ry0Var.f36991w = dashboardViewModel4;
                                        ry0Var.f36988e = function061;
                                        ry0Var.f36989i = function071;
                                        ry0Var.f36990v = function063;
                                        ry0Var.f36985A = monetizationViewModel;
                                        ry0Var.f36986B = map;
                                        VarHandle.storeStoreFence();
                                        C0303a m12497E = i13.m12497E(-1970844151, ry0Var, gp0Var2);
                                        sy0 sy0Var = new sy0();
                                        av3Var3 = av3Var5;
                                        sy0Var.f38039d = av3Var3;
                                        sy0Var.f38040e = m19769c;
                                        sy0Var.f38041i = function047;
                                        sy0Var.f38042v = fromRoute;
                                        sy0Var.f38043w = function113;
                                        sy0Var.f38024A = m17349f;
                                        sy0Var.f38025B = dashboardTabRoute;
                                        sy0Var.f38026L = (Function0) obj19;
                                        sy0Var.f38027M = function072;
                                        sy0Var.f38028N = vz3Var;
                                        flow2 = flow4;
                                        sy0Var.f38029O = flow2;
                                        sy0Var.f38030P = function064;
                                        sy0Var.f38031Q = function065;
                                        sy0Var.f38032R = function066;
                                        sy0Var.f38033S = function067;
                                        boolean z10 = z5;
                                        sy0Var.f38034T = z10;
                                        sy0Var.f38035U = function068;
                                        sy0Var.f38036V = function19;
                                        sy0Var.f38037W = function048;
                                        sy0Var.f38038X = function070;
                                        VarHandle.storeStoreFence();
                                        o04.m17346c(m12497E, null, m17349f, false, 0L, i13.m12497E(-35863900, sy0Var, gp0Var2), gp0Var2, 196614);
                                        gp0Var = gp0Var2;
                                        str2 = str5;
                                        z3 = z9;
                                        function018 = function053;
                                        function016 = function055;
                                        function013 = function056;
                                        function021 = function038;
                                        dashboardViewModel2 = dashboardViewModel4;
                                        function014 = function057;
                                        function019 = function052;
                                        function14 = function110;
                                        function017 = function054;
                                        function015 = function058;
                                        function023 = function059;
                                        function022 = function060;
                                        function13 = function111;
                                        z4 = z10;
                                        function020 = function051;
                                    } else {
                                        gp0Var2.m11820Y();
                                        dashboardViewModel2 = dashboardViewModel;
                                        flow2 = flow;
                                        function014 = function03;
                                        function015 = function04;
                                        function016 = function05;
                                        function017 = function06;
                                        function018 = function07;
                                        function019 = function08;
                                        function020 = function09;
                                        z4 = z2;
                                        function021 = function010;
                                        function022 = function011;
                                        function13 = function12;
                                        gp0Var = gp0Var2;
                                        function023 = function012;
                                        av3Var3 = av3Var2;
                                        function14 = function1;
                                    }
                                    m11860u = gp0Var.m11860u();
                                    if (m11860u != null) {
                                        ty0 ty0Var = new ty0();
                                        ty0Var.f38998d = av3Var3;
                                        ty0Var.f38999e = str2;
                                        ty0Var.f39000i = dashboardViewModel2;
                                        ty0Var.f39001v = z3;
                                        ty0Var.f39002w = function023;
                                        ty0Var.f38981A = flow2;
                                        ty0Var.f38982B = function013;
                                        ty0Var.f38983L = function014;
                                        ty0Var.f38984M = function015;
                                        ty0Var.f38985N = function016;
                                        ty0Var.f38986O = function14;
                                        ty0Var.f38987P = function017;
                                        ty0Var.f38988Q = function018;
                                        ty0Var.f38989R = function019;
                                        ty0Var.f38990S = function020;
                                        ty0Var.f38991T = z4;
                                        ty0Var.f38992U = function021;
                                        ty0Var.f38993V = function022;
                                        ty0Var.f38994W = function13;
                                        ty0Var.f38995X = i;
                                        ty0Var.f38996Y = i2;
                                        ty0Var.f38997Z = i3;
                                        VarHandle.storeStoreFence();
                                        m11860u.f38135d = ty0Var;
                                        return;
                                    }
                                    return;
                                }
                            }
                            i26 = i3 & 32768;
                            if (i26 != 0) {
                            }
                            i27 = i3 & ETagPayloadStore.CHUNK_CHARS;
                            if (i27 != 0) {
                            }
                            i28 = i3 & 131072;
                            if (i28 != 0) {
                            }
                            i29 = i3 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                            if (i29 != 0) {
                            }
                            if (gp0Var2.m11817V(i14 & 1, (i14 & 306783379) == 306783378 || (i25 & 38347923) != 38347922)) {
                            }
                            m11860u = gp0Var.m11860u();
                            if (m11860u != null) {
                            }
                        }
                        i11 = i10;
                        i12 = i3 & 512;
                        if (i12 == 0) {
                        }
                        i14 = i9;
                        i15 = i3 & 1024;
                        if (i15 == 0) {
                        }
                        i18 = i3 & 2048;
                        if (i18 == 0) {
                        }
                        int i352 = i17;
                        i20 = i3 & 4096;
                        if (i20 == 0) {
                        }
                        i22 = i3 & 8192;
                        if (i22 == 0) {
                        }
                        i24 = i3 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                        if (i24 == 0) {
                        }
                        i26 = i3 & 32768;
                        if (i26 != 0) {
                        }
                        i27 = i3 & ETagPayloadStore.CHUNK_CHARS;
                        if (i27 != 0) {
                        }
                        i28 = i3 & 131072;
                        if (i28 != 0) {
                        }
                        i29 = i3 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                        if (i29 != 0) {
                        }
                        if (gp0Var2.m11817V(i14 & 1, (i14 & 306783379) == 306783378 || (i25 & 38347923) != 38347922)) {
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u != null) {
                        }
                    }
                    i9 = i4;
                    i10 = i3 & y13.f42929j;
                    if (i10 != 0) {
                    }
                    i11 = i10;
                    i12 = i3 & 512;
                    if (i12 == 0) {
                    }
                    i14 = i9;
                    i15 = i3 & 1024;
                    if (i15 == 0) {
                    }
                    i18 = i3 & 2048;
                    if (i18 == 0) {
                    }
                    int i3522 = i17;
                    i20 = i3 & 4096;
                    if (i20 == 0) {
                    }
                    i22 = i3 & 8192;
                    if (i22 == 0) {
                    }
                    i24 = i3 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                    if (i24 == 0) {
                    }
                    i26 = i3 & 32768;
                    if (i26 != 0) {
                    }
                    i27 = i3 & ETagPayloadStore.CHUNK_CHARS;
                    if (i27 != 0) {
                    }
                    i28 = i3 & 131072;
                    if (i28 != 0) {
                    }
                    i29 = i3 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                    if (i29 != 0) {
                    }
                    if (gp0Var2.m11817V(i14 & 1, (i14 & 306783379) == 306783378 || (i25 & 38347923) != 38347922)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u != null) {
                    }
                }
                function012 = function0;
                if ((i & 196608) == 0) {
                }
                i7 = i3 & 64;
                if (i7 == 0) {
                }
                i8 = i3 & 128;
                if (i8 == 0) {
                }
                i9 = i4;
                i10 = i3 & y13.f42929j;
                if (i10 != 0) {
                }
                i11 = i10;
                i12 = i3 & 512;
                if (i12 == 0) {
                }
                i14 = i9;
                i15 = i3 & 1024;
                if (i15 == 0) {
                }
                i18 = i3 & 2048;
                if (i18 == 0) {
                }
                int i35222 = i17;
                i20 = i3 & 4096;
                if (i20 == 0) {
                }
                i22 = i3 & 8192;
                if (i22 == 0) {
                }
                i24 = i3 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                if (i24 == 0) {
                }
                i26 = i3 & 32768;
                if (i26 != 0) {
                }
                i27 = i3 & ETagPayloadStore.CHUNK_CHARS;
                if (i27 != 0) {
                }
                i28 = i3 & 131072;
                if (i28 != 0) {
                }
                i29 = i3 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                if (i29 != 0) {
                }
                if (gp0Var2.m11817V(i14 & 1, (i14 & 306783379) == 306783378 || (i25 & 38347923) != 38347922)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                }
            }
            z3 = z;
            i6 = i3 & 16;
            if (i6 != 0) {
            }
            function012 = function0;
            if ((i & 196608) == 0) {
            }
            i7 = i3 & 64;
            if (i7 == 0) {
            }
            i8 = i3 & 128;
            if (i8 == 0) {
            }
            i9 = i4;
            i10 = i3 & y13.f42929j;
            if (i10 != 0) {
            }
            i11 = i10;
            i12 = i3 & 512;
            if (i12 == 0) {
            }
            i14 = i9;
            i15 = i3 & 1024;
            if (i15 == 0) {
            }
            i18 = i3 & 2048;
            if (i18 == 0) {
            }
            int i352222 = i17;
            i20 = i3 & 4096;
            if (i20 == 0) {
            }
            i22 = i3 & 8192;
            if (i22 == 0) {
            }
            i24 = i3 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
            if (i24 == 0) {
            }
            i26 = i3 & 32768;
            if (i26 != 0) {
            }
            i27 = i3 & ETagPayloadStore.CHUNK_CHARS;
            if (i27 != 0) {
            }
            i28 = i3 & 131072;
            if (i28 != 0) {
            }
            i29 = i3 & ETagPayloadStore.WRITE_BUFFER_BYTES;
            if (i29 != 0) {
            }
            if (gp0Var2.m11817V(i14 & 1, (i14 & 306783379) == 306783378 || (i25 & 38347923) != 38347922)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        str2 = str;
        if ((i & 384) == 0) {
        }
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        z3 = z;
        i6 = i3 & 16;
        if (i6 != 0) {
        }
        function012 = function0;
        if ((i & 196608) == 0) {
        }
        i7 = i3 & 64;
        if (i7 == 0) {
        }
        i8 = i3 & 128;
        if (i8 == 0) {
        }
        i9 = i4;
        i10 = i3 & y13.f42929j;
        if (i10 != 0) {
        }
        i11 = i10;
        i12 = i3 & 512;
        if (i12 == 0) {
        }
        i14 = i9;
        i15 = i3 & 1024;
        if (i15 == 0) {
        }
        i18 = i3 & 2048;
        if (i18 == 0) {
        }
        int i3522222 = i17;
        i20 = i3 & 4096;
        if (i20 == 0) {
        }
        i22 = i3 & 8192;
        if (i22 == 0) {
        }
        i24 = i3 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
        if (i24 == 0) {
        }
        i26 = i3 & 32768;
        if (i26 != 0) {
        }
        i27 = i3 & ETagPayloadStore.CHUNK_CHARS;
        if (i27 != 0) {
        }
        i28 = i3 & 131072;
        if (i28 != 0) {
        }
        i29 = i3 & ETagPayloadStore.WRITE_BUFFER_BYTES;
        if (i29 != 0) {
        }
        if (gp0Var2.m11817V(i14 & 1, (i14 & 306783379) == 306783378 || (i25 & 38347923) != 38347922)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$12$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fc3 DashboardScreen$lambda$13$0(DashboardViewModel dashboardViewModel, final gc3 gc3Var) {
        gc3Var.getClass();
        dashboardViewModel.reloadFeatureFlagsOnOpen();
        return new fc3() { // from class: com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$lambda$13$0$$inlined$onPauseOrDispose$1
            @Override // p000.fc3
            public void runPauseOrOnDisposeEffect() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> DashboardScreen$lambda$17(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> DashboardScreen$lambda$18(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> DashboardScreen$lambda$19(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> DashboardScreen$lambda$20(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final Function1<String, Unit> DashboardScreen$lambda$21(zt5 zt5Var) {
        return (Function1) zt5Var.getValue();
    }

    private static final Function0<Unit> DashboardScreen$lambda$22(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final Function0<Unit> DashboardScreen$lambda$23(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final Function0<Unit> DashboardScreen$lambda$24(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final Function0<Unit> DashboardScreen$lambda$25(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final Function0<Unit> DashboardScreen$lambda$26(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final Function0<Unit> DashboardScreen$lambda$27(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<String, Unit> DashboardScreen$lambda$28(zt5 zt5Var) {
        return (Function1) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$29$0(CoroutineScope coroutineScope, C0252g c0252g, zt5 zt5Var) {
        BuildersKt.m15240d(coroutineScope, null, null, new DashboardScreenKt$DashboardScreen$onProfileCardClick$1$1$1(c0252g, zt5Var, null), 3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$30$0(CoroutineScope coroutineScope, C0252g c0252g) {
        BuildersKt.m15240d(coroutineScope, null, null, new DashboardScreenKt$DashboardScreen$onOpenDrawerClick$1$1$1(c0252g, null), 3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DashboardScreen$lambda$31$0(C0252g c0252g) {
        return c0252g.m871c() || ((DrawerValue) c0252g.f3346b.f1876i.getValue()) == DrawerValue.f3135e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$32$0$0(CoroutineScope coroutineScope, DrawerEntry drawerEntry, C0252g c0252g, zt5 zt5Var, zt5 zt5Var2, zt5 zt5Var3, zt5 zt5Var4) {
        BuildersKt.m15240d(coroutineScope, null, null, new C2011xf9277c23(drawerEntry, c0252g, zt5Var, zt5Var2, zt5Var3, zt5Var4, null), 3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$33$0(zt5 zt5Var, String str) {
        str.getClass();
        DashboardScreen$lambda$21(zt5Var).invoke(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$34$0(zt5 zt5Var) {
        DashboardScreen$lambda$22(zt5Var).invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$35$0(zt5 zt5Var) {
        DashboardScreen$lambda$23(zt5Var).invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$36$0(zt5 zt5Var) {
        DashboardScreen$lambda$24(zt5Var).invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$37$0(zt5 zt5Var) {
        DashboardScreen$lambda$25(zt5Var).invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$38$0(zt5 zt5Var) {
        DashboardScreen$lambda$26(zt5Var).invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$39$0(zt5 zt5Var) {
        DashboardScreen$lambda$27(zt5Var).invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$40$0(zt5 zt5Var) {
        DashboardScreen$lambda$28(zt5Var).invoke(MonetizationViewModel.ENTRY_HOME_CARD);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$41$0(CoroutineScope coroutineScope, C0252g c0252g, zt5 zt5Var) {
        BuildersKt.m15240d(coroutineScope, null, null, new DashboardScreenKt$DashboardScreen$onDrawerUpgradeClick$1$1$1(c0252g, zt5Var, null), 3);
        return Unit.f27308a;
    }

    private static final DashboardNavEntry DashboardScreen$lambda$42(zt5 zt5Var) {
        return (DashboardNavEntry) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$43$0(vz3 vz3Var, zt5 zt5Var, DashboardNavEntry dashboardNavEntry) {
        dashboardNavEntry.getClass();
        if (dashboardNavEntry != DashboardScreen$lambda$42(zt5Var)) {
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$44$0(vz3 vz3Var) {
        Object m14764U = CollectionsKt.m14764U(vz3Var);
        DashboardTabRoute.HomeRoute homeRoute = DashboardTabRoute.HomeRoute.INSTANCE;
        if (!Intrinsics.m14858c(m14764U, homeRoute)) {
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$45$0(CoroutineScope coroutineScope, C0252g c0252g) {
        BuildersKt.m15240d(coroutineScope, null, null, new DashboardScreenKt$DashboardScreen$onCloseDrawer$1$1$1(c0252g, null), 3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$46(DashboardViewModel dashboardViewModel, Function0 function0, Function0 function02, Function0 function03, MonetizationViewModel monetizationViewModel, Map map, yo0 yo0Var, int i) {
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            av3 m626e = AbstractC0119b.m626e(xu3.f42743d, 0.8f);
            long j = wk0.f41513f;
            C3600qn c3600qn = new C3600qn(i2);
            c3600qn.f35672e = dashboardViewModel;
            c3600qn.f35673i = function0;
            c3600qn.f35674v = function02;
            c3600qn.f35675w = function03;
            c3600qn.f35669A = monetizationViewModel;
            c3600qn.f35670B = map;
            VarHandle.storeStoreFence();
            o04.m17345b(m626e, null, j, 0L, null, i13.m12497E(1151775717, c3600qn, gp0Var), gp0Var, 1573254);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$46$0(DashboardViewModel dashboardViewModel, Function0 function0, Function0 function02, Function0 function03, MonetizationViewModel monetizationViewModel, Map map, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            uy3 m1665b = AbstractC0498a.m1665b(dashboardViewModel.getUserProfile(), gp0Var, 0);
            uy3 m1665b2 = AbstractC0498a.m1665b(dashboardViewModel.getPlanLabelStateFlow(), gp0Var, 0);
            xu3 xu3Var = xu3.f42743d;
            av3 m18207Q = qa7.m18207Q(AbstractC0119b.m624c(xu3Var, 1.0f), DpSize.INSTANCE.m22712getMediumD9Ej5fM());
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
            vo0.f40536a.getClass();
            Function0 function04 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function04);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            ProfileCard(null, DashboardScreen$lambda$46$0$0(m1665b).getName(), DashboardScreen$lambda$46$0$0(m1665b).getEmail(), DashboardScreen$lambda$46$0$0(m1665b).getInitials(), function0, DashboardScreen$lambda$46$0$0(m1665b).getAvatarUrl(), DashboardScreen$lambda$46$0$1(m1665b2), gp0Var, 24576, 1);
            DrawerPlanSectionKt.DrawerPlanSection(function02, function03, null, gp0Var, 6, 4);
            nf4.m16947b(gp0Var, ColumnScopeInstance.f2043a.m621c(xu3Var, 1.0f, true));
            gp0Var.m11831e0(-551664701);
            for (DrawerEntry drawerEntry : supportDrawerEntries) {
                gp0Var.m11827c0(2099423192, drawerEntry);
                DrawerEntryItem(drawerEntry, (Function0) C3248c.m14836d(map, drawerEntry), gp0Var, 0);
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(false);
            zx6.m21720a(qa7.m18209S(xu3Var, 0.0f, DpSize.INSTANCE.m22715getSmallD9Ej5fM(), 1), 0.0f, DrawerDividerColor, gp0Var, 384, 2);
            gp0Var.m11831e0(-551643965);
            for (DrawerEntry drawerEntry2 : generalDrawerEntries) {
                gp0Var.m11827c0(-51485759, drawerEntry2);
                DrawerEntryItem(drawerEntry2, (Function0) C3248c.m14836d(map, drawerEntry2), gp0Var, 0);
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(false);
            DrawerUpgradeButton(monetizationViewModel, function02, gp0Var, MonetizationViewModel.$stable | 48);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    private static final UserProfile DashboardScreen$lambda$46$0$0(zt5 zt5Var) {
        return (UserProfile) zt5Var.getValue();
    }

    private static final PlanState DashboardScreen$lambda$46$0$1(zt5 zt5Var) {
        return (PlanState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$47(av3 av3Var, ta6 ta6Var, Function0 function0, DashboardNavEntry dashboardNavEntry, Function1 function1, C0252g c0252g, DashboardTabRoute dashboardTabRoute, Function0 function02, Function0 function03, vz3 vz3Var, Flow flow, Function0 function04, Function0 function05, Function0 function06, Function0 function07, boolean z, Function0 function08, Function1 function12, Function0 function09, Function0 function010, yo0 yo0Var, int i) {
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            long neutral100 = ColorKt.getNeutral100();
            zv1 zv1Var = new zv1(0);
            C3224k6 c3224k6 = new C3224k6(8);
            c3224k6.f26696e = ta6Var;
            c3224k6.f26697i = function0;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-1471290528, c3224k6, gp0Var);
            C3224k6 c3224k62 = new C3224k6(9);
            c3224k62.f26696e = dashboardNavEntry;
            c3224k62.f26697i = function1;
            VarHandle.storeStoreFence();
            C0303a m12497E2 = i13.m12497E(1903898815, c3224k62, gp0Var);
            yy0 yy0Var = new yy0(i2);
            yy0Var.f43895v = c0252g;
            yy0Var.f43896w = dashboardTabRoute;
            yy0Var.f43894i = function02;
            yy0Var.f43881A = function03;
            yy0Var.f43889R = vz3Var;
            yy0Var.f43890S = flow;
            yy0Var.f43882B = function04;
            yy0Var.f43883L = function05;
            yy0Var.f43884M = function06;
            yy0Var.f43885N = function07;
            yy0Var.f43893e = z;
            yy0Var.f43886O = function08;
            yy0Var.f43891T = function12;
            yy0Var.f43887P = function09;
            yy0Var.f43888Q = function010;
            VarHandle.storeStoreFence();
            ec4.m9965a(av3Var, m12497E, m12497E2, null, null, 0, neutral100, 0L, zv1Var, i13.m12497E(48773557, yy0Var, gp0Var), gp0Var, 805306800, 184);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$47$0(ta6 ta6Var, Function0 function0, yo0 yo0Var, int i) {
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Function2<yo0, Integer, Unit> m22829getLambda$1107221285$ui = ComposableSingletons$DashboardScreenKt.INSTANCE.m22829getLambda$1107221285$ui();
            C3856x4 c3856x4 = new C3856x4(i2);
            c3856x4.f42049e = function0;
            VarHandle.storeStoreFence();
            AbstractC0239a.m834a(m22829getLambda$1107221285$ui, null, i13.m12497E(1805938073, c3856x4, gp0Var), null, 0.0f, null, ta6Var, gp0Var, 390, 186);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$47$0$0(Function0 function0, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            ra7.m18587c(function0, null, false, null, null, ComposableSingletons$DashboardScreenKt.INSTANCE.getLambda$1132777531$ui(), gp0Var, 1572870, 62);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$47$1(DashboardNavEntry dashboardNavEntry, Function1 function1, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            DashboardBottomBar(dashboardNavEntry, function1, gp0Var, 48);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$47$2(C0252g c0252g, DashboardTabRoute dashboardTabRoute, Function0 function0, Function0 function02, vz3 vz3Var, Flow flow, Function0 function03, Function0 function04, Function0 function05, Function0 function06, boolean z, Function0 function07, Function1 function1, Function0 function08, Function0 function09, cd4 cd4Var, yo0 yo0Var, int i) {
        int i2;
        cd4Var.getClass();
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            boolean z2 = (i2 & 14) == 4;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (z2 || m11815Q == tf6Var) {
                m11815Q = qa7.m18206P(xu3.f42743d, cd4Var);
                gp0Var.m11851o0(m11815Q);
            }
            DashboardBackAndKeyboardEffects(c0252g, dashboardTabRoute instanceof DashboardTabRoute.HomeRoute, function0, function02, gp0Var, 3456);
            av3 then = ((av3) m11815Q).then(AbstractC0119b.f2069c);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, then);
            vo0.f40536a.getClass();
            Function0 function010 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function010);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qy0(7);
                gp0Var.m11851o0(m11815Q2);
            }
            gp0Var.m11831e0(1434742442);
            lm1 lm1Var = new lm1(new Function1() { // from class: com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$lambda$47$2$1$$inlined$entryProvider$default$1
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(c04 c04Var) {
                    throw new IllegalStateException(db0.m9158h(c04Var, "Unknown screen "));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((c04) obj);
                }
            });
            wy0 wy0Var = new wy0();
            wy0Var.f41900d = flow;
            wy0Var.f41901e = function03;
            wy0Var.f41902i = function04;
            wy0Var.f41903v = function05;
            wy0Var.f41904w = function06;
            wy0Var.f41895A = z;
            wy0Var.f41896B = function07;
            wy0Var.f41897L = function1;
            wy0Var.f41898M = function08;
            wy0Var.f41899N = function09;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(823154384, wy0Var, gp0Var);
            C2007x816ab69a c2007x816ab69a = new Function1<DashboardTabRoute.HomeRoute, Object>() { // from class: com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$lambda$47$2$1$1$$inlined$entry$default$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(DashboardTabRoute.HomeRoute homeRoute) {
                    return homeRoute.toString();
                }
            };
            Map m14835c = C3248c.m14835c();
            g35 g35Var = f35.f17688a;
            lm1Var.m16140a(g35Var.getOrCreateKotlinClass(DashboardTabRoute.HomeRoute.class), c2007x816ab69a, m14835c, m12497E);
            ComposableSingletons$DashboardScreenKt composableSingletons$DashboardScreenKt = ComposableSingletons$DashboardScreenKt.INSTANCE;
            lm1Var.m16140a(g35Var.getOrCreateKotlinClass(DashboardTabRoute.DictionaryRoute.class), new Function1<DashboardTabRoute.DictionaryRoute, Object>() { // from class: com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$lambda$47$2$1$1$$inlined$entry$default$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(DashboardTabRoute.DictionaryRoute dictionaryRoute) {
                    return dictionaryRoute.toString();
                }
            }, C3248c.m14835c(), composableSingletons$DashboardScreenKt.m22830getLambda$2011221584$ui());
            lm1Var.m16140a(g35Var.getOrCreateKotlinClass(DashboardTabRoute.SnippetsRoute.class), new Function1<DashboardTabRoute.SnippetsRoute, Object>() { // from class: com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$lambda$47$2$1$1$$inlined$entry$default$3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(DashboardTabRoute.SnippetsRoute snippetsRoute) {
                    return snippetsRoute.toString();
                }
            }, C3248c.m14835c(), composableSingletons$DashboardScreenKt.m22831getLambda$958752209$ui());
            C0634b5 c0634b5 = new C0634b5(i3);
            c0634b5.f7458e = function08;
            VarHandle.storeStoreFence();
            lm1Var.m16140a(g35Var.getOrCreateKotlinClass(DashboardTabRoute.StyleRoute.class), new Function1<DashboardTabRoute.StyleRoute, Object>() { // from class: com.wispr.ui.dashboard.DashboardScreenKt$DashboardScreen$lambda$47$2$1$1$$inlined$entry$default$4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(DashboardTabRoute.StyleRoute styleRoute) {
                    return styleRoute.toString();
                }
            }, C3248c.m14835c(), i13.m12497E(299984819, c0634b5, gp0Var));
            C0629b0 c0629b0 = new C0629b0(24);
            c0629b0.f7349e = lm1Var;
            VarHandle.storeStoreFence();
            gp0Var.m11854q(false);
            AbstractC0525a.m1727c(vz3Var, null, null, (Function0) m11815Q2, null, null, null, null, null, c0629b0, gp0Var, 3072, 1014);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$47$2$1$1$0(Flow flow, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z, Function0 function05, Function1 function1, Function0 function06, Function0 function07, DashboardTabRoute.HomeRoute homeRoute, yo0 yo0Var, int i) {
        homeRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            HomeScreenKt.HomeScreen(AbstractC0119b.f2069c, null, flow, function0, function02, function03, function04, z, function05, function1, function06, function07, gp0Var, 907766790, 54, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$47$2$1$1$1(Function0 function0, DashboardTabRoute.StyleRoute styleRoute, yo0 yo0Var, int i) {
        styleRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            StylesScreenKt.StylesScreen(function0, AbstractC0119b.f2069c, null, gp0Var, 54, 4);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$48(av3 av3Var, String str, DashboardViewModel dashboardViewModel, boolean z, Function0 function0, Flow flow, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function1 function1, Function0 function06, Function0 function07, Function0 function08, Function0 function09, boolean z2, Function0 function010, Function0 function011, Function1 function12, int i, int i2, int i3, yo0 yo0Var, int i4) {
        DashboardScreen(av3Var, str, dashboardViewModel, z, function0, flow, function02, function03, function04, function05, function1, function06, function07, function08, function09, z2, function010, function011, function12, yo0Var, ec4.m9957S(i | 1), ec4.m9957S(i2), i3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$5$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    private static final void DrawerEntryItem(DrawerEntry drawerEntry, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function02;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1276431975);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11828d(drawerEntry.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        int i3 = 0;
        int i4 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            xy0 xy0Var = new xy0(i3);
            xy0Var.f42817e = drawerEntry;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(794396350, xy0Var, gp0Var);
            xy0 xy0Var2 = new xy0(i4);
            xy0Var2.f42817e = drawerEntry;
            VarHandle.storeStoreFence();
            function02 = function0;
            o04.m17347d(m12497E, function02, i13.m12497E(-618796862, xy0Var2, gp0Var), null, null, gp0Var, ((i2 << 3) & 896) | 27702);
        } else {
            function02 = function0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3198ji c3198ji = new C3198ji(8);
            c3198ji.f25784i = drawerEntry;
            c3198ji.f25785v = function02;
            c3198ji.f25783e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3198ji;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerEntryItem$lambda$0(DrawerEntry drawerEntry, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(drawerEntry.getLabel(), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getMenuItemTitleStyle(), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerEntryItem$lambda$1(DrawerEntry drawerEntry, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qj2.m18301b(nf4.m16963r(drawerEntry.getIcon(), gp0Var, 0), drawerEntry.getLabel(), null, ColorKt.getNeutral500(), gp0Var, 8, 4);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerEntryItem$lambda$2(DrawerEntry drawerEntry, Function0 function0, int i, yo0 yo0Var, int i2) {
        DrawerEntryItem(drawerEntry, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x009b, code lost:
    
        if (r4 == p000.xo0.f42596a) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void DrawerUpgradeButton(MonetizationViewModel monetizationViewModel, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        t05 m11860u;
        ky0 ky0Var;
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1045668836);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var.m11832f(monetizationViewModel) : gp0Var.m11836h(monetizationViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        int i3 = 0;
        int i4 = 1;
        if (!gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            gp0Var.m11820Y();
        } else {
            if (!DrawerUpgradeButton$lambda$0(AbstractC0498a.m1665b(monetizationViewModel.getUpsellEligible(), gp0Var, 0))) {
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    ky0Var = new ky0(i3);
                    ky0Var.f29585e = monetizationViewModel;
                    ky0Var.f29586i = function0;
                    ky0Var.f29587v = i;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = ky0Var;
                }
                return;
            }
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.drawer_unlimited_cta);
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4 || ((i2 & 8) != 0 && gp0Var.m11836h(monetizationViewModel)));
            Object m11815Q = gp0Var.m11815Q();
            if (!z) {
                obj = m11815Q;
            }
            ly0 ly0Var = new ly0(i3);
            ly0Var.f30652e = monetizationViewModel;
            ly0Var.f30653i = function0;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(ly0Var);
            obj = ly0Var;
            DpSize dpSize = DpSize.INSTANCE;
            AccentButtonKt.AccentButton(m20884w, (Function0) obj, qa7.m18211U(xu3.f42743d, dpSize.m22712getMediumD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM(), 0.0f, 0.0f, 12), null, false, null, gp0Var, 0, 56);
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ky0Var = new ky0(i4);
            ky0Var.f29585e = monetizationViewModel;
            ky0Var.f29586i = function0;
            ky0Var.f29587v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ky0Var;
        }
    }

    private static final boolean DrawerUpgradeButton$lambda$0(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerUpgradeButton$lambda$1(MonetizationViewModel monetizationViewModel, Function0 function0, int i, yo0 yo0Var, int i2) {
        DrawerUpgradeButton(monetizationViewModel, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerUpgradeButton$lambda$2$0(MonetizationViewModel monetizationViewModel, Function0 function0) {
        monetizationViewModel.onUpgradeEntryTapped(MonetizationViewModel.CTA_GET_UNLIMITED_WORDS, MonetizationViewModel.ENTRY_DRAWER);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerUpgradeButton$lambda$3(MonetizationViewModel monetizationViewModel, Function0 function0, int i, yo0 yo0Var, int i2) {
        DrawerUpgradeButton(monetizationViewModel, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void ProfileCard(av3 av3Var, String str, String str2, String str3, Function0<Unit> function0, String str4, PlanState planState, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function02;
        int i4;
        String str5;
        int i5;
        String str6;
        t05 m11860u;
        Function0<Unit> function03;
        PlanState planState2 = planState;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1738395506);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11832f(str2) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var.m11832f(str3) ? 2048 : 1024;
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            function02 = function0;
            i3 |= gp0Var.m11836h(function02) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= 196608;
            } else if ((196608 & i) == 0) {
                str5 = str4;
                i3 |= gp0Var.m11832f(str5) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                if ((1572864 & i) == 0) {
                    i3 |= gp0Var.m11836h(planState2) ? 1048576 : 524288;
                }
                i5 = i3;
                if (gp0Var.m11817V(i5 & 1, (i5 & 599187) != 599186)) {
                    xu3 xu3Var = xu3.f42743d;
                    av3 av3Var3 = i6 != 0 ? xu3Var : av3Var2;
                    if (i7 != 0) {
                        Object m11815Q = gp0Var.m11815Q();
                        if (m11815Q == xo0.f42596a) {
                            m11815Q = new qy0(8);
                            gp0Var.m11851o0(m11815Q);
                        }
                        function03 = (Function0) m11815Q;
                    } else {
                        function03 = function02;
                    }
                    if (i4 != 0) {
                        str5 = null;
                    }
                    av3 m626e = AbstractC0119b.m626e(av3Var3, 1.0f);
                    DpSize dpSize = DpSize.INSTANCE;
                    Function0<Unit> function04 = function03;
                    av3 m18207Q = qa7.m18207Q(AbstractC0074e.m482d(nx3.m17272q(nx3.m17278w(m626e, f95.m10457b(dpSize.m22712getMediumD9Ej5fM())), ColorKt.getProfileCardBackground(), np3.f32564O), false, null, null, function03, 15), dpSize.m22710getLargeD9Ej5fM());
                    ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
                    av3 av3Var4 = av3Var3;
                    int hashCode = Long.hashCode(gp0Var.f19555T);
                    gj4 m11844l = gp0Var.m11844l();
                    av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
                    vo0.f40536a.getClass();
                    Function0 function05 = C0370d.f4407b;
                    gp0Var.m11839i0();
                    if (gp0Var.f19554S) {
                        gp0Var.m11842k(function05);
                    } else {
                        gp0Var.m11857r0();
                    }
                    ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
                    ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                    ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                    ha4.m12126w(gp0Var, C0370d.f4416k);
                    ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                    int i8 = i5 >> 6;
                    String str7 = str5;
                    UserAvatarKt.m22820UserAvatar1WOgKVk(str7, str3, AvatarSize, AvatarBackgroundColor, AvatarTextStyle, null, gp0Var, ((i5 >> 15) & 14) | 28032 | (i8 & 112), 32);
                    xp5.m20989u(dpSize, xu3Var, gp0Var);
                    c86 c86Var = ProfileNameTextStyle;
                    h76.m12055d(str, null, 0L, ow2.m17766b0(c86Var.f8530a.f25029b), 0L, null, 0L, a36.m68a(3), 0L, 2, false, 1, 0, null, c86Var, gp0Var, (i5 >> 3) & 14, 12607872, 109558);
                    nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
                    c86 c86Var2 = profileEmailTextStyle;
                    h76.m12055d(str2, null, 0L, ow2.m17766b0(c86Var2.f8530a.f25029b), 0L, null, 0L, null, 0L, 2, false, 1, 0, null, c86Var2, gp0Var, i8 & 14, 12607872, 110582);
                    str6 = str2;
                    gp0Var = gp0Var;
                    planState2 = planState;
                    if (PlanLabelVisibility.INSTANCE.shows(planState2)) {
                        gp0Var.m11831e0(-189079841);
                        nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
                        AccountPlanLabelComposableKt.AccountPlanLabelComposable(planState2, null, null, gp0Var, (i5 >> 18) & 14, 6);
                        gp0Var.m11854q(false);
                    } else {
                        gp0Var.m11831e0(-188950106);
                        gp0Var.m11854q(false);
                    }
                    gp0Var.m11854q(true);
                    function02 = function04;
                    av3Var2 = av3Var4;
                    str5 = str7;
                } else {
                    str6 = str2;
                    gp0Var.m11820Y();
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    C3882xt c3882xt = new C3882xt(2);
                    c3882xt.f42697e = av3Var2;
                    c3882xt.f42698i = str;
                    c3882xt.f42699v = str6;
                    c3882xt.f42691A = str3;
                    c3882xt.f42700w = function02;
                    c3882xt.f42692B = str5;
                    c3882xt.f42695N = planState2;
                    c3882xt.f42693L = i;
                    c3882xt.f42694M = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c3882xt;
                    return;
                }
                return;
            }
            str5 = str4;
            if ((1572864 & i) == 0) {
            }
            i5 = i3;
            if (gp0Var.m11817V(i5 & 1, (i5 & 599187) != 599186)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        function02 = function0;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        str5 = str4;
        if ((1572864 & i) == 0) {
        }
        i5 = i3;
        if (gp0Var.m11817V(i5 & 1, (i5 & 599187) != 599186)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCard$lambda$2(av3 av3Var, String str, String str2, String str3, Function0 function0, String str4, PlanState planState, int i, int i2, yo0 yo0Var, int i3) {
        ProfileCard(av3Var, str, str2, str3, function0, str4, planState, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void ProfileCardEnterprisePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-762571526);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ProfileCardPreview(previewPlan$default(PaymentRepository.DISPLAY_NAME_ENTERPRISE, true, false, false, 12, null), null, gp0Var, 0, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            j60 j60Var = new j60(28);
            j60Var.f25431e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = j60Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCardEnterprisePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ProfileCardEnterprisePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ProfileCardErrorPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(59451947);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ProfileCardPreview(new PlanState.PlanError("No plan info"), null, gp0Var, 0, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(i2);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCardErrorPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ProfileCardErrorPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ProfileCardFreePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1776208827);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ProfileCardPreview(previewPlan$default(PaymentRepository.DISPLAY_NAME_FREE, false, false, true, 2, null), null, gp0Var, 0, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(3);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCardFreePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ProfileCardFreePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ProfileCardGrowthPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(728363232);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ProfileCardPreview(previewPlan$default(PaymentRepository.DISPLAY_NAME_GROWTH, true, false, false, 12, null), null, gp0Var, 0, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            j60 j60Var = new j60(25);
            j60Var.f25431e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = j60Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCardGrowthPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ProfileCardGrowthPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ProfileCardLoadingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1697216543);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ProfileCardPreview(PlanState.PlanLoading.INSTANCE, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            j60 j60Var = new j60(26);
            j60Var.f25431e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = j60Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCardLoadingPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ProfileCardLoadingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ProfileCardLongNameLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-997772442);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ProfileCard(null, "Bartholomew Featherstonehaugh", "bartholomew.featherstonehaugh@example.com", "BF", null, null, previewPlan$default(PaymentRepository.DISPLAY_NAME_ENTERPRISE, true, false, false, 12, null), gp0Var, 3504, 49);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            j60 j60Var = new j60(29);
            j60Var.f25431e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = j60Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCardLongNameLargeFontPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ProfileCardLongNameLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ProfileCardPreview(PlanState planState, String str, yo0 yo0Var, int i, int i2) {
        int i3;
        PlanState planState2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1396716082);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11836h(planState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(str) ? 32 : 16;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                str = "Zorro Parrot";
            }
            String str2 = str;
            planState2 = planState;
            ProfileCard(null, str2, "zorrop678@gmail.com", "ZP", null, null, planState2, gp0Var, (i3 & 112) | 3456 | ((i3 << 18) & 3670016), 49);
            str = str2;
        } else {
            planState2 = planState;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3460n5 c3460n5 = new C3460n5(3);
            c3460n5.f31914w = planState2;
            c3460n5.f31911e = str;
            c3460n5.f31912i = i;
            c3460n5.f31913v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3460n5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCardPreview$lambda$0(PlanState planState, String str, int i, int i2, yo0 yo0Var, int i3) {
        ProfileCardPreview(planState, str, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void ProfileCardProPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-647900144);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ProfileCardPreview(previewPlan$default("Pro", false, false, false, 14, null), null, gp0Var, 0, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            j60 j60Var = new j60(27);
            j60Var.f25431e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = j60Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCardProPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ProfileCardProPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ProfileCardProTrialPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1468336322);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ProfileCardPreview(previewPlan$default(PaymentRepository.DISPLAY_NAME_PRO_TRIAL, false, false, false, 14, null), null, gp0Var, 0, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(5);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCardProTrialPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ProfileCardProTrialPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ProfileCardSignedOutPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(326776885);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ProfileCardPreview(PlanState.PlanHidden.INSTANCE, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(i2);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCardSignedOutPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ProfileCardSignedOutPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ProfileCardStudentPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(365928734);
        int i2 = 2;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ProfileCardPreview(previewPlan$default(PaymentRepository.DISPLAY_NAME_STUDENT, false, false, false, 14, null), null, gp0Var, 0, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(i2);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCardStudentPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ProfileCardStudentPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDrawerEntryClick(DrawerEntry drawerEntry, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04) {
        int i = WhenMappings.$EnumSwitchMapping$0[drawerEntry.ordinal()];
        if (i == 1) {
            function0.invoke();
            return;
        }
        if (i == 2) {
            function02.invoke();
            return;
        }
        if (i == 3) {
            function03.invoke();
        } else if (i == 4) {
            function04.invoke();
        } else {
            ra0.m18540d();
        }
    }

    private static final PlanState.PlanLoaded previewPlan(String str, boolean z, boolean z2, boolean z3) {
        return new PlanState.PlanLoaded(str, z, z2 && !z, z2, z3, null, null, null, null, false, false, null, null, null, 16352, null);
    }

    public static /* synthetic */ PlanState.PlanLoaded previewPlan$default(String str, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        return previewPlan(str, z, z2, z3);
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/DashboardTabRoute.java =====
package com.wispr.p010ui.dashboard;

import java.lang.annotation.Annotation;
import kotlin.C3243a;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import p000.c04;
import p000.f35;
import p000.g35;
import p000.hh5;
import p000.ke5;
import p000.nz2;
import p000.qy0;
import p000.wm1;
import p000.y63;

@hh5
@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/dashboard/DashboardTabRoute;", "Lc04;", "Companion", "HomeRoute", "DictionaryRoute", "SnippetsRoute", "StyleRoute", "Lcom/wispr/ui/dashboard/DashboardTabRoute$DictionaryRoute;", "Lcom/wispr/ui/dashboard/DashboardTabRoute$HomeRoute;", "Lcom/wispr/ui/dashboard/DashboardTabRoute$SnippetsRoute;", "Lcom/wispr/ui/dashboard/DashboardTabRoute$StyleRoute;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface DashboardTabRoute extends c04 {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/ui/dashboard/DashboardTabRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/ui/dashboard/DashboardTabRoute;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer serializer() {
            g35 g35Var = f35.f17688a;
            return new ke5("com.wispr.ui.dashboard.DashboardTabRoute", g35Var.getOrCreateKotlinClass(DashboardTabRoute.class), new nz2[]{g35Var.getOrCreateKotlinClass(DictionaryRoute.class), g35Var.getOrCreateKotlinClass(HomeRoute.class), g35Var.getOrCreateKotlinClass(SnippetsRoute.class), g35Var.getOrCreateKotlinClass(StyleRoute.class)}, new KSerializer[]{new wm1("com.wispr.ui.dashboard.DashboardTabRoute.DictionaryRoute", DictionaryRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.ui.dashboard.DashboardTabRoute.HomeRoute", HomeRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.ui.dashboard.DashboardTabRoute.SnippetsRoute", SnippetsRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.ui.dashboard.DashboardTabRoute.StyleRoute", StyleRoute.INSTANCE, new Annotation[0])}, new Annotation[0]);
        }
    }

    @hh5
    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/ui/dashboard/DashboardTabRoute$DictionaryRoute;", "Lcom/wispr/ui/dashboard/DashboardTabRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "ui", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class DictionaryRoute implements DashboardTabRoute {
        public static final int $stable = 0;
        public static final DictionaryRoute INSTANCE = new DictionaryRoute();
        private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new qy0(9));

        private DictionaryRoute() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new wm1("com.wispr.ui.dashboard.DashboardTabRoute.DictionaryRoute", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getF27288d();
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DictionaryRoute);
        }

        public int hashCode() {
            return -1227937711;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "DictionaryRoute";
        }
    }

    @hh5
    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/ui/dashboard/DashboardTabRoute$HomeRoute;", "Lcom/wispr/ui/dashboard/DashboardTabRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "ui", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class HomeRoute implements DashboardTabRoute {
        public static final int $stable = 0;
        public static final HomeRoute INSTANCE = new HomeRoute();
        private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new qy0(10));

        private HomeRoute() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new wm1("com.wispr.ui.dashboard.DashboardTabRoute.HomeRoute", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getF27288d();
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof HomeRoute);
        }

        public int hashCode() {
            return 1221722152;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "HomeRoute";
        }
    }

    @hh5
    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/ui/dashboard/DashboardTabRoute$SnippetsRoute;", "Lcom/wispr/ui/dashboard/DashboardTabRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "ui", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class SnippetsRoute implements DashboardTabRoute {
        public static final int $stable = 0;
        public static final SnippetsRoute INSTANCE = new SnippetsRoute();
        private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new qy0(11));

        private SnippetsRoute() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new wm1("com.wispr.ui.dashboard.DashboardTabRoute.SnippetsRoute", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getF27288d();
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SnippetsRoute);
        }

        public int hashCode() {
            return 256969073;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "SnippetsRoute";
        }
    }

    @hh5
    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/ui/dashboard/DashboardTabRoute$StyleRoute;", "Lcom/wispr/ui/dashboard/DashboardTabRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "ui", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class StyleRoute implements DashboardTabRoute {
        public static final int $stable = 0;
        public static final StyleRoute INSTANCE = new StyleRoute();
        private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new qy0(12));

        private StyleRoute() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new wm1("com.wispr.ui.dashboard.DashboardTabRoute.StyleRoute", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getF27288d();
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof StyleRoute);
        }

        public int hashCode() {
            return -1516864678;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "StyleRoute";
        }
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/DashboardViewModel.java =====
package com.wispr.p010ui.dashboard;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.auth.UserMetadata;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.C3821w6;
import p000.dp6;
import p000.fp6;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001a8\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001e¨\u0006\""}, m14736d2 = {"Lcom/wispr/ui/dashboard/DashboardViewModel;", "Ldp6;", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/payment/repository/PaymentRepository;", "paymentRepository", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/payment/repository/PaymentRepository;)V", "", "fullName", "deriveInitials", "(Ljava/lang/String;)Ljava/lang/String;", "", "isWisprFlowUser", "()Z", "", "reloadFeatureFlagsOnOpen", "()V", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/ui/dashboard/UserProfile;", "_userProfile", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "userProfile", "Lkotlinx/coroutines/flow/StateFlow;", "getUserProfile", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wispr/payment/repository/PlanState;", "planLabelStateFlow", "getPlanLabelStateFlow", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DashboardViewModel extends dp6 {
    public static final int $stable = 8;
    private final MutableStateFlow<UserProfile> _userProfile;
    private final AnalyticsInteractor analyticsInteractor;
    private final AuthenticatorRepository authenticatorRepository;
    private final StateFlow<PlanState> planLabelStateFlow;
    private final StateFlow<UserProfile> userProfile;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.dashboard.DashboardViewModel$1", m19201f = "DashboardViewModel.kt", m19202l = {39}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.dashboard.DashboardViewModel$1 */
    public static final class C20121 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14065d;

        public C20121(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return DashboardViewModel.this.new C20121(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C20121) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14065d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                DashboardViewModel dashboardViewModel = DashboardViewModel.this;
                StateFlow<UserMetadata> m5145t0 = dashboardViewModel.authenticatorRepository.m5145t0();
                C3821w6 c3821w6 = new C3821w6(6);
                c3821w6.f41010e = dashboardViewModel;
                VarHandle.storeStoreFence();
                this.f14065d = 1;
                if (m5145t0.collect(c3821w6, this) == coroutineSingletons) {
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

    public DashboardViewModel(AnalyticsInteractor analyticsInteractor, AuthenticatorRepository authenticatorRepository, PaymentRepository paymentRepository) {
        analyticsInteractor.getClass();
        authenticatorRepository.getClass();
        paymentRepository.getClass();
        this.analyticsInteractor = analyticsInteractor;
        this.authenticatorRepository = authenticatorRepository;
        MutableStateFlow<UserProfile> m15518a = StateFlowKt.m15518a(new UserProfile(null, null, null, null, 15, null));
        this._userProfile = m15518a;
        this.userProfile = FlowKt.m15459b(m15518a);
        this.planLabelStateFlow = paymentRepository.getPlanLabelStateFlow();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C20121(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0002, code lost:
    
        r6 = kotlin.text.StringsKt__StringsKt.split$default(r7, new java.lang.String[]{" "}, false, 0, 6, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String deriveInitials(String fullName) {
        List<String> split$default;
        if (fullName == null || split$default == null) {
            return "W";
        }
        ArrayList arrayList = new ArrayList();
        for (String str : split$default) {
            str.getClass();
            Character valueOf = str.length() == 0 ? null : Character.valueOf(str.charAt(0));
            String valueOf2 = valueOf != null ? String.valueOf(Character.toUpperCase(valueOf.charValue())) : null;
            if (valueOf2 != null) {
                arrayList.add(valueOf2);
            }
        }
        List m14779j0 = CollectionsKt.m14779j0(arrayList, 2);
        return m14779j0 != null ? CollectionsKt.m14762S(m14779j0, "", null, null, null, 62) : "W";
    }

    public final StateFlow<PlanState> getPlanLabelStateFlow() {
        return this.planLabelStateFlow;
    }

    public final StateFlow<UserProfile> getUserProfile() {
        return this.userProfile;
    }

    public final boolean isWisprFlowUser() {
        return this.analyticsInteractor.isWisprFlowUser();
    }

    public final void reloadFeatureFlagsOnOpen() {
        this.analyticsInteractor.reloadFeatureFlagsThrottled();
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/DashboardViewModel_Factory.java =====
package com.wispr.p010ui.dashboard;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.payment.repository.PaymentRepository;
import p000.xw4;

/* loaded from: classes3.dex */
public final class DashboardViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 paymentRepositoryProvider;

    private DashboardViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        this.analyticsInteractorProvider = xw4Var;
        this.authenticatorRepositoryProvider = xw4Var2;
        this.paymentRepositoryProvider = xw4Var3;
    }

    public static DashboardViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        return new DashboardViewModel_Factory(xw4Var, xw4Var2, xw4Var3);
    }

    public static DashboardViewModel newInstance(AnalyticsInteractor analyticsInteractor, AuthenticatorRepository authenticatorRepository, PaymentRepository paymentRepository) {
        return new DashboardViewModel(analyticsInteractor, authenticatorRepository, paymentRepository);
    }

    @Override // p000.yw4
    public DashboardViewModel get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (PaymentRepository) this.paymentRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/DashboardViewModel_HiltModules.java =====
package com.wispr.p010ui.dashboard;

import p000.dp6;

/* loaded from: classes3.dex */
public final class DashboardViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(DashboardViewModel dashboardViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private DashboardViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/DashboardViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.dashboard;

/* loaded from: classes3.dex */
public final class DashboardViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static DashboardViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.dashboard.DashboardViewModel";
}

// ===== FILE: com/wispr/p010ui/dashboard/DashboardViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.dashboard;

import com.wispr.p010ui.dashboard.DashboardViewModel_HiltModules;
import p000.az0;
import p000.xw4;

/* loaded from: classes3.dex */
public final class DashboardViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static DashboardViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return az0.f7314a;
    }

    public static boolean provide() {
        return DashboardViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/DashboardViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.dashboard;

/* loaded from: classes3.dex */
public final class DashboardViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static DashboardViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.dashboard.DashboardViewModel";
}

// ===== FILE: com/wispr/p010ui/dashboard/DrawerEntry.java =====
package com.wispr.p010ui.dashboard;

import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/ui/dashboard/DrawerEntry;", "", "label", "", "icon", "", "section", "Lcom/wispr/ui/dashboard/DrawerSection;", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILcom/wispr/ui/dashboard/DrawerSection;)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()I", "getSection", "()Lcom/wispr/ui/dashboard/DrawerSection;", "ReportIssue", "ShareFeedback", "Settings", "Account", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DrawerEntry {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ DrawerEntry[] $VALUES;
    public static final DrawerEntry Account;
    public static final DrawerEntry ReportIssue;
    public static final DrawerEntry Settings;
    public static final DrawerEntry ShareFeedback;
    private final int icon;
    private final String label;
    private final DrawerSection section;

    private static final /* synthetic */ DrawerEntry[] $values() {
        return new DrawerEntry[]{ReportIssue, ShareFeedback, Settings, Account};
    }

    static {
        int i = C1966R.drawable.ic_sb_report;
        DrawerSection drawerSection = DrawerSection.Support;
        ReportIssue = new DrawerEntry("ReportIssue", 0, "Report an issue", i, drawerSection);
        ShareFeedback = new DrawerEntry("ShareFeedback", 1, "Share feedback", C1966R.drawable.ic_sb_feedback, drawerSection);
        int i2 = C1966R.drawable.ic_sb_settings;
        DrawerSection drawerSection2 = DrawerSection.General;
        Settings = new DrawerEntry("Settings", 2, "Settings", i2, drawerSection2);
        Account = new DrawerEntry("Account", 3, "Account", C1966R.drawable.ic_sb_account, drawerSection2);
        DrawerEntry[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private DrawerEntry(String str, int i, String str2, int i2, DrawerSection drawerSection) {
        this.label = str2;
        this.icon = i2;
        this.section = drawerSection;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static DrawerEntry valueOf(String str) {
        return (DrawerEntry) Enum.valueOf(DrawerEntry.class, str);
    }

    public static DrawerEntry[] values() {
        return (DrawerEntry[]) $VALUES.clone();
    }

    public final int getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final DrawerSection getSection() {
        return this.section;
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/DrawerSection.java =====
package com.wispr.p010ui.dashboard;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/ui/dashboard/DrawerSection;", "", "<init>", "(Ljava/lang/String;I)V", "Support", "General", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DrawerSection {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ DrawerSection[] $VALUES;
    public static final DrawerSection Support = new DrawerSection("Support", 0);
    public static final DrawerSection General = new DrawerSection("General", 1);

    private static final /* synthetic */ DrawerSection[] $values() {
        return new DrawerSection[]{Support, General};
    }

    static {
        DrawerSection[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private DrawerSection(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static DrawerSection valueOf(String str) {
        return (DrawerSection) Enum.valueOf(DrawerSection.class, str);
    }

    public static DrawerSection[] values() {
        return (DrawerSection[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/PlaceholderScreenKt.java =====
package com.wispr.p010ui.dashboard;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.design.ColorKt;
import com.wispr.design.TypeKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.a36;
import p000.al4;
import p000.av3;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.np3;
import p000.nx3;
import p000.qn3;
import p000.t05;
import p000.vo0;
import p000.x40;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"", AudioSharingTelemetry.Content.TEXT, "Lav3;", "modifier", "", "PlaceholderScreen", "(Ljava/lang/String;Lav3;Lyo0;II)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlaceholderScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PlaceholderScreen(String str, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        t05 m11860u;
        str.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-999450358);
        if ((i & 6) == 0) {
            i3 = i | (gp0Var.m11832f(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? 32 : 16;
            if (gp0Var.m11817V(i3 & 1, (i3 & 19) == 18)) {
                gp0Var.m11820Y();
            } else {
                av3 av3Var3 = i4 != 0 ? xu3.f42743d : av3Var2;
                av3 m17272q = nx3.m17272q(av3Var3.then(AbstractC0119b.f2069c), ColorKt.getNeutral100(), np3.f32564O);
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
                h76.m12055d(str, null, ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getWordCountNumberStyle(), gp0Var, i3 & 14, 0, 130042);
                gp0Var = gp0Var;
                gp0Var.m11854q(true);
                av3Var2 = av3Var3;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                al4 al4Var = new al4(0);
                al4Var.f605e = str;
                al4Var.f606i = av3Var2;
                al4Var.f607v = i;
                al4Var.f608w = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = al4Var;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) == 18)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlaceholderScreen$lambda$1(String str, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        PlaceholderScreen(str, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/dashboard/UserProfile.java =====
package com.wispr.p010ui.dashboard;

import com.wispr.analytics.CustomerIoInteractor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/ui/dashboard/UserProfile;", "", "name", "", CustomerIoInteractor.TRAIT_EMAIL, "initials", "avatarUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getEmail", "getInitials", "getAvatarUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UserProfile {
    public static final int $stable = 0;
    private final String avatarUrl;
    private final String email;
    private final String initials;
    private final String name;

    public /* synthetic */ UserProfile(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ UserProfile copy$default(UserProfile userProfile, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userProfile.name;
        }
        if ((i & 2) != 0) {
            str2 = userProfile.email;
        }
        if ((i & 4) != 0) {
            str3 = userProfile.initials;
        }
        if ((i & 8) != 0) {
            str4 = userProfile.avatarUrl;
        }
        return userProfile.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: component3, reason: from getter */
    public final String getInitials() {
        return this.initials;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final UserProfile copy(String name, String email, String initials, String avatarUrl) {
        name.getClass();
        email.getClass();
        initials.getClass();
        return new UserProfile(name, email, initials, avatarUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserProfile)) {
            return false;
        }
        UserProfile userProfile = (UserProfile) other;
        return Intrinsics.m14858c(this.name, userProfile.name) && Intrinsics.m14858c(this.email, userProfile.email) && Intrinsics.m14858c(this.initials, userProfile.initials) && Intrinsics.m14858c(this.avatarUrl, userProfile.avatarUrl);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getInitials() {
        return this.initials;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int m20974f = xp5.m20974f(xp5.m20974f(this.name.hashCode() * 31, this.email, 31), this.initials, 31);
        String str = this.avatarUrl;
        return m20974f + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.name;
        String str2 = this.email;
        return db0.m9166p(AbstractC2387g.m11491m("UserProfile(name=", str, ", email=", str2, ", initials="), this.initials, ", avatarUrl=", this.avatarUrl, ")");
    }

    public UserProfile(String str, String str2, String str3, String str4) {
        xp5.m20991w(str, str2, str3);
        this.name = str;
        this.email = str2;
        this.initials = str3;
        this.avatarUrl = str4;
    }

    public UserProfile() {
        this(null, null, null, null, 15, null);
    }
}
