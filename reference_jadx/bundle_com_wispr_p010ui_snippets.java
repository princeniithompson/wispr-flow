
// ===== FILE: com/wispr/p010ui/snippets/C2190a.java =====
package com.wispr.p010ui.snippets;

import androidx.compose.material3.C0253g0;
import com.wispr.p010ui.snippets.SnippetsError;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;

/* renamed from: com.wispr.ui.snippets.a */
/* loaded from: classes3.dex */
public final class C2190a implements FlowCollector {

    /* renamed from: d */
    public /* synthetic */ String f14940d;

    /* renamed from: e */
    public /* synthetic */ String f14941e;

    /* renamed from: i */
    public /* synthetic */ String f14942i;

    /* renamed from: v */
    public /* synthetic */ C0253g0 f14943v;

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(SnippetsError snippetsError, nv0 nv0Var) {
        SnippetsScreenKt$SnippetsScreen$2$1$1$emit$1 snippetsScreenKt$SnippetsScreen$2$1$1$emit$1;
        int i;
        String str;
        if (nv0Var instanceof SnippetsScreenKt$SnippetsScreen$2$1$1$emit$1) {
            snippetsScreenKt$SnippetsScreen$2$1$1$emit$1 = (SnippetsScreenKt$SnippetsScreen$2$1$1$emit$1) nv0Var;
            int i2 = snippetsScreenKt$SnippetsScreen$2$1$1$emit$1.f14879i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsScreenKt$SnippetsScreen$2$1$1$emit$1.f14879i = i2 - Integer.MIN_VALUE;
                Object obj = snippetsScreenKt$SnippetsScreen$2$1$1$emit$1.f14877d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsScreenKt$SnippetsScreen$2$1$1$emit$1.f14879i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Objects.checkIndex(0, 4);
                    if (snippetsError != null) {
                        if (snippetsError instanceof SnippetsError.AddFailed) {
                            str = this.f14940d;
                        } else if (snippetsError instanceof SnippetsError.UpdateFailed) {
                            str = this.f14941e;
                        } else if (snippetsError instanceof SnippetsError.DeleteFailed) {
                            str = this.f14942i;
                        }
                        C0253g0 c0253g0 = this.f14943v;
                        snippetsScreenKt$SnippetsScreen$2$1$1$emit$1.f14879i = 1;
                        if (C0253g0.m872b(c0253g0, str, snippetsScreenKt$SnippetsScreen$2$1$1$emit$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    ra0.m18540d();
                    return null;
                }
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                return Unit.f27308a;
            }
        }
        snippetsScreenKt$SnippetsScreen$2$1$1$emit$1 = new SnippetsScreenKt$SnippetsScreen$2$1$1$emit$1(this, nv0Var);
        Object obj2 = snippetsScreenKt$SnippetsScreen$2$1$1$emit$1.f14877d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsScreenKt$SnippetsScreen$2$1$1$emit$1.f14879i;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/C2191b.java =====
package com.wispr.p010ui.snippets;

import com.wispr.p010ui.snippets.SnippetsScreenState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;

/* renamed from: com.wispr.ui.snippets.b */
/* loaded from: classes3.dex */
public final class C2191b implements FlowCollector {

    /* renamed from: d */
    public /* synthetic */ SnippetsViewModel f14944d;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, nv0 nv0Var) {
        SnippetsViewModel snippetsViewModel = this.f14944d;
        if (!((List) obj).isEmpty() && Intrinsics.m14858c(snippetsViewModel._screenState.getValue(), SnippetsScreenState.Error.INSTANCE)) {
            snippetsViewModel._screenState.setValue(SnippetsScreenState.Content.INSTANCE);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/ComposableSingletons$SnippetsScreenKt.java =====
package com.wispr.p010ui.snippets;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.p010ui.C1966R;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.ao0;
import p000.av3;
import p000.bo0;
import p000.do0;
import p000.ek5;
import p000.eo0;
import p000.f95;
import p000.g26;
import p000.gf2;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o95;
import p000.ol0;
import p000.qa7;
import p000.qj2;
import p000.ql0;
import p000.u26;
import p000.u52;
import p000.v52;
import p000.vo0;
import p000.w52;
import p000.wk0;
import p000.x40;
import p000.xe4;
import p000.xu3;
import p000.xz5;
import p000.y13;
import p000.yo0;
import p000.zn0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$SnippetsScreenKt {
    public static final ComposableSingletons$SnippetsScreenKt INSTANCE = new ComposableSingletons$SnippetsScreenKt();
    private static Function2<yo0, Integer, Unit> lambda$1295075731 = new C0303a(false, 1295075731, new do0(26));

    /* renamed from: lambda$-303862845, reason: not valid java name */
    private static v52 f45045lambda$303862845 = new C0303a(false, -303862845, new bo0(3));

    /* renamed from: lambda$-1921771435, reason: not valid java name */
    private static w52 f45044lambda$1921771435 = new C0303a(false, -1921771435, new zn0(3));

    /* renamed from: lambda$-943445910, reason: not valid java name */
    private static u52 f45046lambda$943445910 = new C0303a(false, -943445910, new eo0(13));
    private static Function2<yo0, Integer, Unit> lambda$2110621537 = new C0303a(false, 2110621537, new do0(27));

    /* renamed from: lambda$-1632115240, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45043lambda$1632115240 = new C0303a(false, -1632115240, new do0(28));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1295075731$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qj2.m18300a(u26.m19721z(), xe4.m20884w(gp0Var, C1966R.string.snippet_add), AbstractC0119b.m636o(xu3.f42743d, DpSize.INSTANCE.m22710getLargeD9Ej5fM()), wk0.f41513f, gp0Var, 3072, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2110621537$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.snippet_enter_snippet), null, ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1632115240$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.snippet_enter_expansion), null, ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1921771435$lambda$0(int i, float f, ek5 ek5Var, yo0 yo0Var, int i2) {
        int i3;
        ek5 ek5Var2;
        ek5Var.getClass();
        if ((i2 & 6) == 0) {
            i3 = (((gp0) yo0Var).m11828d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ((gp0) yo0Var).m11826c(f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            ek5Var2 = ek5Var;
            i3 |= ((gp0) yo0Var).m11832f(ek5Var2) ? y13.f42929j : 128;
        } else {
            ek5Var2 = ek5Var;
        }
        int i4 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) != 1170)) {
            av3 m626e = AbstractC0119b.m626e(xu3.f42743d, 1.0f);
            long j = wk0.f41513f;
            ao0 ao0Var = new ao0(i4);
            ao0Var.f6960e = i;
            ao0Var.f6961i = f;
            VarHandle.storeStoreFence();
            xz5.m21081a(m626e, ek5Var2, j, 0L, 0.0f, 0.0f, null, i13.m12497E(1857763760, ao0Var, gp0Var), gp0Var, ((i3 >> 3) & 112) | 12583302, 120);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1921771435$lambda$0$0(int i, float f, yo0 yo0Var, int i2) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            xu3 xu3Var = xu3.f42743d;
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            float listItemHeight = DimenKt.getListItemHeight();
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(AbstractC0119b.m628g(m626e, dpSize.m22706getExtraLargeD9Ej5fM() + listItemHeight), dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41613e, g26.f18686T, gp0Var, 6);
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
            av3 m628g = AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM());
            float f2 = i;
            float f3 = (0.1f * f2) + 0.3f;
            if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            av3 m17278w = nx3.m17278w(AbstractC0119b.m626e(m628g, f3), f95.m10457b(dpSize.m22707getExtraSmallD9Ej5fM()));
            long m20551c = wk0.m20551c(f, ColorKt.getShimmerBaseColor());
            gf2 gf2Var = np3.f32564O;
            x40.m20766a(nx3.m17272q(m17278w, m20551c, gf2Var), gp0Var, 0);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
            float f4 = (f2 * 0.15f) + 0.5f;
            x40.m20766a(nx3.m17272q(nx3.m17278w(AbstractC0119b.m626e(AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM() + dpSize.m22715getSmallD9Ej5fM()), f4 <= 1.0f ? f4 : 1.0f), f95.m10457b(dpSize.m22707getExtraSmallD9Ej5fM())), wk0.m20551c(f * 0.7f, ColorKt.getShimmerBaseColor()), gf2Var), gp0Var, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__303862845$lambda$0(DictionaryWordEntity dictionaryWordEntity, ek5 ek5Var, yo0 yo0Var, int i) {
        dictionaryWordEntity.getClass();
        ek5Var.getClass();
        SnippetsScreenKt.SnippetListItem(dictionaryWordEntity, ek5Var, null, yo0Var, i & 126, 4);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__943445910$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.snippet_cancel), null, ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1632115240$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22877getLambda$1632115240$ui() {
        return f45043lambda$1632115240;
    }

    /* renamed from: getLambda$-1921771435$ui, reason: not valid java name */
    public final w52 m22878getLambda$1921771435$ui() {
        return f45044lambda$1921771435;
    }

    /* renamed from: getLambda$-303862845$ui, reason: not valid java name */
    public final v52 m22879getLambda$303862845$ui() {
        return f45045lambda$303862845;
    }

    /* renamed from: getLambda$-943445910$ui, reason: not valid java name */
    public final u52 m22880getLambda$943445910$ui() {
        return f45046lambda$943445910;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1295075731$ui() {
        return lambda$1295075731;
    }

    public final Function2<yo0, Integer, Unit> getLambda$2110621537$ui() {
        return lambda$2110621537;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsError.java =====
package com.wispr.p010ui.snippets;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/snippets/SnippetsError;", "", "AddFailed", "UpdateFailed", "DeleteFailed", "Lcom/wispr/ui/snippets/SnippetsError$AddFailed;", "Lcom/wispr/ui/snippets/SnippetsError$DeleteFailed;", "Lcom/wispr/ui/snippets/SnippetsError$UpdateFailed;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface SnippetsError {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/snippets/SnippetsError$AddFailed;", "Lcom/wispr/ui/snippets/SnippetsError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class AddFailed implements SnippetsError {
        public static final int $stable = 0;
        public static final AddFailed INSTANCE = new AddFailed();

        private AddFailed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AddFailed);
        }

        public int hashCode() {
            return 1050013676;
        }

        public String toString() {
            return "AddFailed";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/snippets/SnippetsError$DeleteFailed;", "Lcom/wispr/ui/snippets/SnippetsError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class DeleteFailed implements SnippetsError {
        public static final int $stable = 0;
        public static final DeleteFailed INSTANCE = new DeleteFailed();

        private DeleteFailed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DeleteFailed);
        }

        public int hashCode() {
            return 234512218;
        }

        public String toString() {
            return "DeleteFailed";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/snippets/SnippetsError$UpdateFailed;", "Lcom/wispr/ui/snippets/SnippetsError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class UpdateFailed implements SnippetsError {
        public static final int $stable = 0;
        public static final UpdateFailed INSTANCE = new UpdateFailed();

        private UpdateFailed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UpdateFailed);
        }

        public int hashCode() {
            return 54313976;
        }

        public String toString() {
            return "UpdateFailed";
        }
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsScreenKt$AddSnippetDialog$1$1$1$1.java =====
package com.wispr.p010ui.snippets;

import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.data.snippets.SnippetValidationError;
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
import p000.u52;
import p000.uy3;
import p000.v52;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsScreenKt$AddSnippetDialog$1$1$1$1", m19201f = "SnippetsScreen.kt", m19202l = {430, 437, 439}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsScreenKt$AddSnippetDialog$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ u52 f14859A;

    /* renamed from: B */
    public final /* synthetic */ uy3 f14860B;

    /* renamed from: L */
    public final /* synthetic */ uy3 f14861L;

    /* renamed from: M */
    public final /* synthetic */ uy3 f14862M;

    /* renamed from: N */
    public final /* synthetic */ uy3 f14863N;

    /* renamed from: O */
    public final /* synthetic */ uy3 f14864O;

    /* renamed from: d */
    public int f14865d;

    /* renamed from: e */
    public final /* synthetic */ v52 f14866e;

    /* renamed from: i */
    public final /* synthetic */ DictionaryWordEntity f14867i;

    /* renamed from: v */
    public final /* synthetic */ boolean f14868v;

    /* renamed from: w */
    public final /* synthetic */ v52 f14869w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsScreenKt$AddSnippetDialog$1$1$1$1(v52 v52Var, DictionaryWordEntity dictionaryWordEntity, boolean z, v52 v52Var2, u52 u52Var, uy3 uy3Var, uy3 uy3Var2, uy3 uy3Var3, uy3 uy3Var4, uy3 uy3Var5, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14866e = v52Var;
        this.f14867i = dictionaryWordEntity;
        this.f14868v = z;
        this.f14869w = v52Var2;
        this.f14859A = u52Var;
        this.f14860B = uy3Var;
        this.f14861L = uy3Var2;
        this.f14862M = uy3Var3;
        this.f14863N = uy3Var4;
        this.f14864O = uy3Var5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SnippetsScreenKt$AddSnippetDialog$1$1$1$1(this.f14866e, this.f14867i, this.f14868v, this.f14869w, this.f14859A, this.f14860B, this.f14861L, this.f14862M, this.f14863N, this.f14864O, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnippetsScreenKt$AddSnippetDialog$1$1$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        if (r14 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
    
        if (r14 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004a, code lost:
    
        if (r14 == r0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String AddSnippetDialog$lambda$1;
        String AddSnippetDialog$lambda$4;
        String AddSnippetDialog$lambda$12;
        String AddSnippetDialog$lambda$42;
        String AddSnippetDialog$lambda$13;
        String AddSnippetDialog$lambda$43;
        boolean booleanValue;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14865d;
        uy3 uy3Var = this.f14864O;
        DictionaryWordEntity dictionaryWordEntity = this.f14867i;
        uy3 uy3Var2 = this.f14860B;
        uy3 uy3Var3 = this.f14862M;
        uy3 uy3Var4 = this.f14861L;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SnippetsScreenKt.AddSnippetDialog$lambda$11(uy3Var2, true);
            AddSnippetDialog$lambda$1 = SnippetsScreenKt.AddSnippetDialog$lambda$1(uy3Var4);
            AddSnippetDialog$lambda$4 = SnippetsScreenKt.AddSnippetDialog$lambda$4(uy3Var3);
            String id = dictionaryWordEntity != null ? dictionaryWordEntity.getId() : null;
            this.f14865d = 1;
            obj = this.f14866e.invoke(AddSnippetDialog$lambda$1, AddSnippetDialog$lambda$4, id, this);
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    booleanValue = ((Boolean) obj).booleanValue();
                    if (!booleanValue) {
                    }
                    return Unit.f27308a;
                }
                if (i != 3) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                booleanValue = ((Boolean) obj).booleanValue();
                if (!booleanValue) {
                    SnippetsScreenKt.AddSnippetDialog$lambda$14(uy3Var, false);
                }
                return Unit.f27308a;
            }
            AbstractC3244b.m14748b(obj);
        }
        SnippetValidationError snippetValidationError = (SnippetValidationError) obj;
        SnippetsScreenKt.AddSnippetDialog$lambda$11(uy3Var2, false);
        if (snippetValidationError != null) {
            this.f14863N.setValue(snippetValidationError);
            return Unit.f27308a;
        }
        SnippetsScreenKt.AddSnippetDialog$lambda$14(uy3Var, true);
        if (this.f14868v) {
            dictionaryWordEntity.getClass();
            String id2 = dictionaryWordEntity.getId();
            AddSnippetDialog$lambda$13 = SnippetsScreenKt.AddSnippetDialog$lambda$1(uy3Var4);
            AddSnippetDialog$lambda$43 = SnippetsScreenKt.AddSnippetDialog$lambda$4(uy3Var3);
            this.f14865d = 2;
            obj = this.f14869w.invoke(id2, AddSnippetDialog$lambda$13, AddSnippetDialog$lambda$43, this);
        } else {
            AddSnippetDialog$lambda$12 = SnippetsScreenKt.AddSnippetDialog$lambda$1(uy3Var4);
            AddSnippetDialog$lambda$42 = SnippetsScreenKt.AddSnippetDialog$lambda$4(uy3Var3);
            this.f14865d = 3;
            obj = this.f14859A.invoke(AddSnippetDialog$lambda$12, AddSnippetDialog$lambda$42, this);
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsScreenKt$SnippetsScreen$1$1.java =====
package com.wispr.p010ui.snippets;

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
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsScreenKt$SnippetsScreen$1$1", m19201f = "SnippetsScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsScreenKt$SnippetsScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ SnippetsViewModel f14870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsScreenKt$SnippetsScreen$1$1(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
        super(2, nv0Var);
        this.f14870d = snippetsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SnippetsScreenKt$SnippetsScreen$1$1(nv0Var, this.f14870d);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnippetsScreenKt$SnippetsScreen$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14870d.syncSnippets();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsScreenKt$SnippetsScreen$2$1$1$emit$1.java =====
package com.wispr.p010ui.snippets;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsScreenKt$SnippetsScreen$2$1$1", m19201f = "SnippetsScreen.kt", m19202l = {120}, m19203m = "emit", m19204v = 2)
/* loaded from: classes3.dex */
final class SnippetsScreenKt$SnippetsScreen$2$1$1$emit$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f14877d;

    /* renamed from: e */
    public final /* synthetic */ C2190a f14878e;

    /* renamed from: i */
    public int f14879i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsScreenKt$SnippetsScreen$2$1$1$emit$1(C2190a c2190a, nv0 nv0Var) {
        super(nv0Var);
        this.f14878e = c2190a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14877d = obj;
        this.f14879i |= Integer.MIN_VALUE;
        return this.f14878e.emit(null, this);
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsScreenKt$SnippetsScreen$2$1.java =====
package com.wispr.p010ui.snippets;

import androidx.compose.material3.C0253g0;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsScreenKt$SnippetsScreen$2$1", m19201f = "SnippetsScreen.kt", m19202l = {114}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsScreenKt$SnippetsScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ C0253g0 f14871A;

    /* renamed from: d */
    public int f14872d;

    /* renamed from: e */
    public final /* synthetic */ SnippetsViewModel f14873e;

    /* renamed from: i */
    public final /* synthetic */ String f14874i;

    /* renamed from: v */
    public final /* synthetic */ String f14875v;

    /* renamed from: w */
    public final /* synthetic */ String f14876w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsScreenKt$SnippetsScreen$2$1(SnippetsViewModel snippetsViewModel, String str, String str2, String str3, C0253g0 c0253g0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14873e = snippetsViewModel;
        this.f14874i = str;
        this.f14875v = str2;
        this.f14876w = str3;
        this.f14871A = c0253g0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SnippetsScreenKt$SnippetsScreen$2$1(this.f14873e, this.f14874i, this.f14875v, this.f14876w, this.f14871A, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((SnippetsScreenKt$SnippetsScreen$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14872d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<SnippetsError> error = this.f14873e.getError();
            C2190a c2190a = new C2190a();
            c2190a.f14940d = this.f14874i;
            c2190a.f14941e = this.f14875v;
            c2190a.f14942i = this.f14876w;
            c2190a.f14943v = this.f14871A;
            VarHandle.storeStoreFence();
            this.f14872d = 1;
            if (error.collect(c2190a, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/snippets/SnippetsScreenKt$SnippetsScreen$3$1.java =====
package com.wispr.p010ui.snippets;

import androidx.compose.runtime.AbstractC0302h;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1;
import p000.gq5;
import p000.nc1;
import p000.nv0;
import p000.q66;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsScreenKt$SnippetsScreen$3$1", m19201f = "SnippetsScreen.kt", m19202l = {128}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsScreenKt$SnippetsScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14880d;

    /* renamed from: e */
    public final /* synthetic */ q66 f14881e;

    /* renamed from: i */
    public final /* synthetic */ SnippetsViewModel f14882i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsScreenKt$SnippetsScreen$3$1(q66 q66Var, SnippetsViewModel snippetsViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14881e = q66Var;
        this.f14882i = snippetsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SnippetsScreenKt$SnippetsScreen$3$1(this.f14881e, this.f14882i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnippetsScreenKt$SnippetsScreen$3$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14880d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            nc1 nc1Var = new nc1(7);
            nc1Var.f32206e = this.f14881e;
            VarHandle.storeStoreFence();
            Flow m15467j = FlowKt.m15467j(AbstractC0302h.m990l(nc1Var));
            gq5 gq5Var = new gq5(0);
            gq5Var.f19651e = this.f14882i;
            VarHandle.storeStoreFence();
            this.f14880d = 1;
            if (((FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1) m15467j).collect(gq5Var, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/snippets/SnippetsScreenKt$SnippetsScreen$6$3$1.java =====
package com.wispr.p010ui.snippets;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "word", "", "expansion"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsScreenKt$SnippetsScreen$6$3$1", m19201f = "SnippetsScreen.kt", m19202l = {245}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsScreenKt$SnippetsScreen$6$3$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public int f14883d;

    /* renamed from: e */
    public /* synthetic */ String f14884e;

    /* renamed from: i */
    public /* synthetic */ String f14885i;

    /* renamed from: v */
    public final /* synthetic */ SnippetsViewModel f14886v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsScreenKt$SnippetsScreen$6$3$1(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
        super(3, nv0Var);
        this.f14886v = snippetsViewModel;
    }

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SnippetsScreenKt$SnippetsScreen$6$3$1 snippetsScreenKt$SnippetsScreen$6$3$1 = new SnippetsScreenKt$SnippetsScreen$6$3$1((nv0) obj3, this.f14886v);
        snippetsScreenKt$SnippetsScreen$6$3$1.f14884e = (String) obj;
        snippetsScreenKt$SnippetsScreen$6$3$1.f14885i = (String) obj2;
        return snippetsScreenKt$SnippetsScreen$6$3$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = this.f14884e;
        String str2 = this.f14885i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14883d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.f14884e = null;
        this.f14885i = null;
        this.f14883d = 1;
        Object addSnippet = this.f14886v.addSnippet(str, str2, this);
        return addSnippet == coroutineSingletons ? coroutineSingletons : addSnippet;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsScreenKt$SnippetsScreen$6$4$1.java =====
package com.wispr.p010ui.snippets;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.v52;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", DiagnosticsEntry.ID_KEY, "", "word", "expansion"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsScreenKt$SnippetsScreen$6$4$1", m19201f = "SnippetsScreen.kt", m19202l = {246}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsScreenKt$SnippetsScreen$6$4$1 extends SuspendLambda implements v52 {

    /* renamed from: d */
    public int f14887d;

    /* renamed from: e */
    public /* synthetic */ String f14888e;

    /* renamed from: i */
    public /* synthetic */ String f14889i;

    /* renamed from: v */
    public /* synthetic */ String f14890v;

    /* renamed from: w */
    public final /* synthetic */ SnippetsViewModel f14891w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsScreenKt$SnippetsScreen$6$4$1(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
        super(4, nv0Var);
        this.f14891w = snippetsViewModel;
    }

    @Override // p000.v52
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SnippetsScreenKt$SnippetsScreen$6$4$1 snippetsScreenKt$SnippetsScreen$6$4$1 = new SnippetsScreenKt$SnippetsScreen$6$4$1((nv0) obj4, this.f14891w);
        snippetsScreenKt$SnippetsScreen$6$4$1.f14888e = (String) obj;
        snippetsScreenKt$SnippetsScreen$6$4$1.f14889i = (String) obj2;
        snippetsScreenKt$SnippetsScreen$6$4$1.f14890v = (String) obj3;
        return snippetsScreenKt$SnippetsScreen$6$4$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = this.f14888e;
        String str2 = this.f14889i;
        String str3 = this.f14890v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14887d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.f14888e = null;
        this.f14889i = null;
        this.f14890v = null;
        this.f14887d = 1;
        Object updateSnippet = this.f14891w.updateSnippet(str, str2, str3, this);
        return updateSnippet == coroutineSingletons ? coroutineSingletons : updateSnippet;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsScreenKt$SnippetsScreen$6$5$1.java =====
package com.wispr.p010ui.snippets;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.v52;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/snippets/SnippetValidationError;", "word", "", "expansion", "editId"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsScreenKt$SnippetsScreen$6$5$1", m19201f = "SnippetsScreen.kt", m19202l = {247}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsScreenKt$SnippetsScreen$6$5$1 extends SuspendLambda implements v52 {

    /* renamed from: d */
    public int f14892d;

    /* renamed from: e */
    public /* synthetic */ String f14893e;

    /* renamed from: i */
    public /* synthetic */ String f14894i;

    /* renamed from: v */
    public /* synthetic */ String f14895v;

    /* renamed from: w */
    public final /* synthetic */ SnippetsViewModel f14896w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsScreenKt$SnippetsScreen$6$5$1(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
        super(4, nv0Var);
        this.f14896w = snippetsViewModel;
    }

    @Override // p000.v52
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SnippetsScreenKt$SnippetsScreen$6$5$1 snippetsScreenKt$SnippetsScreen$6$5$1 = new SnippetsScreenKt$SnippetsScreen$6$5$1((nv0) obj4, this.f14896w);
        snippetsScreenKt$SnippetsScreen$6$5$1.f14893e = (String) obj;
        snippetsScreenKt$SnippetsScreen$6$5$1.f14894i = (String) obj2;
        snippetsScreenKt$SnippetsScreen$6$5$1.f14895v = (String) obj3;
        return snippetsScreenKt$SnippetsScreen$6$5$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = this.f14893e;
        String str2 = this.f14894i;
        String str3 = this.f14895v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14892d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.f14893e = null;
        this.f14894i = null;
        this.f14895v = null;
        this.f14892d = 1;
        Object validateSnippet = this.f14896w.validateSnippet(str, str2, str3, this);
        return validateSnippet == coroutineSingletons ? coroutineSingletons : validateSnippet;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsScreenKt.java =====
package com.wispr.p010ui.snippets;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.material3.AbstractC0275k;
import androidx.compose.material3.C0253g0;
import androidx.compose.material3.C0287v;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.data.snippets.SnippetFilter;
import com.wispr.data.snippets.SnippetValidationError;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.FilterChipComponentsKt;
import com.wispr.design.components.SearchComponentsKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.accessibility.OwnAppBubblePolicyKt;
import com.wispr.p010ui.composable.ListScreenComponentsKt;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import com.wispr.p010ui.snippets.SnippetsScreenState;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C3220k2;
import p000.C3224k6;
import p000.C3443mq;
import p000.C3460n5;
import p000.C3461n6;
import p000.C3500o6;
import p000.C3763uo;
import p000.C3856x4;
import p000.aq5;
import p000.av3;
import p000.b00;
import p000.b85;
import p000.bq5;
import p000.c86;
import p000.cd4;
import p000.cq5;
import p000.dq5;
import p000.e95;
import p000.ec4;
import p000.ek5;
import p000.eq5;
import p000.f35;
import p000.f95;
import p000.fc1;
import p000.fq5;
import p000.g26;
import p000.gd4;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ib2;
import p000.ig4;
import p000.ja3;
import p000.jc1;
import p000.kc1;
import p000.ls2;
import p000.m46;
import p000.mc1;
import p000.mp6;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o95;
import p000.ol0;
import p000.q66;
import p000.qa3;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.u52;
import p000.uh3;
import p000.uy3;
import p000.v52;
import p000.vb4;
import p000.vo0;
import p000.vw0;
import p000.wj5;
import p000.wk0;
import p000.xe4;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.xz5;
import p000.y13;
import p000.y73;
import p000.yo0;
import p000.zt5;
import p000.zv1;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001aµ\u0001\u0010 \u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00142(\u0010\u001b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00162.\u0010\u001d\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001c22\u0010\u001f\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001cH\u0003¢\u0006\u0004\b \u0010!¨\u00061²\u0006\f\u0010#\u001a\u00020\"8\nX\u008a\u0084\u0002²\u0006\u0012\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0$8\nX\u008a\u0084\u0002²\u0006\f\u0010&\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\f\u0010'\u001a\u00020\u00178\nX\u008a\u0084\u0002²\u0006\f\u0010(\u001a\u00020\u00198\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00000$8\nX\u008a\u0084\u0002²\u0006\u000e\u0010*\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u00020\u00198\nX\u008a\u0084\u0002²\u0006\u000e\u0010,\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010-\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010.\u001a\u0004\u0018\u00010\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010/\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lcom/wispr/data/snippets/SnippetFilter;", "", "labelRes", "(Lcom/wispr/data/snippets/SnippetFilter;)I", "Lav3;", "modifier", "Lcom/wispr/ui/snippets/SnippetsViewModel;", "viewModel", "", "SnippetsScreen", "(Lav3;Lcom/wispr/ui/snippets/SnippetsViewModel;Lyo0;II)V", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "snippet", "Lek5;", "shape", "SnippetListItem", "(Lcom/wispr/data/dictionary/DictionaryWordEntity;Lek5;Lav3;Lyo0;II)V", "SnippetsLoadingState", "(Lyo0;I)V", "editingSnippet", "Lkotlin/Function0;", "onDismiss", "Lkotlin/Function3;", "", "Lnv0;", "", "", "onAdd", "Lkotlin/Function4;", "onUpdate", "Lcom/wispr/data/snippets/SnippetValidationError;", "onValidate", "AddSnippetDialog", "(Lcom/wispr/data/dictionary/DictionaryWordEntity;Lkotlin/jvm/functions/Function0;Lu52;Lv52;Lv52;Lyo0;I)V", "Lcom/wispr/ui/snippets/SnippetsScreenState;", "screenState", "", DashboardContractKt.TAB_SNIPPETS, "selectedFilter", "searchQuery", "showAddDialog", "availableFilters", "pendingDeleteSnippet", "filterTransitioning", "snippetText", "expansionText", "validationError", "isValidating", "isSaving", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SnippetsScreenKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SnippetFilter.values().length];
            try {
                iArr[SnippetFilter.All.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SnippetFilter.Personal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SnippetFilter.SharedWithTeam.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SnippetValidationError.values().length];
            try {
                iArr2[SnippetValidationError.Empty.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SnippetValidationError.TooLong.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SnippetValidationError.AlreadyExists.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SnippetValidationError.ExistsAsDictionaryWord.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SnippetValidationError.ExpansionEmpty.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final void AddSnippetDialog(DictionaryWordEntity dictionaryWordEntity, Function0<Unit> function0, u52 u52Var, v52 v52Var, v52 v52Var2, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        String str;
        String replacement;
        String str2;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1445190371);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11836h(dictionaryWordEntity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? gp0Var2.m11832f(u52Var) : gp0Var2.m11836h(u52Var) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? gp0Var2.m11832f(v52Var) : gp0Var2.m11836h(v52Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? gp0Var2.m11832f(v52Var2) : gp0Var2.m11836h(v52Var2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if (gp0Var2.m11817V(i2 & 1, (i2 & 9363) != 9362)) {
            OwnAppBubblePolicyKt.AllowOwnAppBubble(gp0Var2, 0);
            boolean m11832f = gp0Var2.m11832f(dictionaryWordEntity);
            Object m11815Q = gp0Var2.m11815Q();
            String str3 = "";
            tf6 tf6Var = xo0.f42596a;
            if (m11832f || m11815Q == tf6Var) {
                if (dictionaryWordEntity == null || (str = dictionaryWordEntity.getWord()) == null) {
                    str = "";
                }
                m11815Q = AbstractC0302h.m985g(str);
                gp0Var2.m11851o0(m11815Q);
            }
            uy3 uy3Var = (uy3) m11815Q;
            boolean m11832f2 = gp0Var2.m11832f(dictionaryWordEntity);
            Object m11815Q2 = gp0Var2.m11815Q();
            if (m11832f2 || m11815Q2 == tf6Var) {
                if (dictionaryWordEntity != null && (replacement = dictionaryWordEntity.getReplacement()) != null) {
                    str3 = replacement;
                }
                m11815Q2 = AbstractC0302h.m985g(str3);
                gp0Var2.m11851o0(m11815Q2);
            }
            uy3 uy3Var2 = (uy3) m11815Q2;
            Object m11815Q3 = gp0Var2.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = AbstractC0302h.m985g(null);
                gp0Var2.m11851o0(m11815Q3);
            }
            uy3 uy3Var3 = (uy3) m11815Q3;
            Object m11815Q4 = gp0Var2.m11815Q();
            if (m11815Q4 == tf6Var) {
                m11815Q4 = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var2.m11851o0(m11815Q4);
            }
            uy3 uy3Var4 = (uy3) m11815Q4;
            Object m11815Q5 = gp0Var2.m11815Q();
            if (m11815Q5 == tf6Var) {
                m11815Q5 = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var2.m11851o0(m11815Q5);
            }
            uy3 uy3Var5 = (uy3) m11815Q5;
            boolean z = dictionaryWordEntity != null;
            boolean z2 = (StringsKt.m15169N(AddSnippetDialog$lambda$1(uy3Var)) || StringsKt.m15169N(AddSnippetDialog$lambda$4(uy3Var2)) || AddSnippetDialog$lambda$10(uy3Var4) || AddSnippetDialog$lambda$13(uy3Var5)) ? false : true;
            Object m11815Q6 = gp0Var2.m11815Q();
            if (m11815Q6 == tf6Var) {
                m11815Q6 = tj1.m19495i(EmptyCoroutineContext.f27357d, gp0Var2);
                gp0Var2.m11851o0(m11815Q6);
            }
            CoroutineScope coroutineScope = (CoroutineScope) m11815Q6;
            SnippetValidationError AddSnippetDialog$lambda$7 = AddSnippetDialog$lambda$7(uy3Var3);
            int i3 = AddSnippetDialog$lambda$7 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[AddSnippetDialog$lambda$7.ordinal()];
            if (i3 == -1) {
                gp0Var2.m11831e0(915659450);
                gp0Var2.m11854q(false);
                str2 = null;
            } else if (i3 == 1) {
                gp0Var2.m11831e0(1553541844);
                str2 = xe4.m20884w(gp0Var2, C1966R.string.snippet_validation_empty);
                gp0Var2.m11854q(false);
            } else if (i3 == 2) {
                gp0Var2.m11831e0(1553544791);
                str2 = xe4.m20884w(gp0Var2, C1966R.string.snippet_validation_too_long);
                gp0Var2.m11854q(false);
            } else if (i3 == 3) {
                gp0Var2.m11831e0(1553548021);
                str2 = xe4.m20884w(gp0Var2, C1966R.string.snippet_validation_exists);
                gp0Var2.m11854q(false);
            } else if (i3 == 4) {
                gp0Var2.m11831e0(1553551880);
                str2 = xe4.m20884w(gp0Var2, C1966R.string.snippet_validation_exists_as_dictionary_word);
                gp0Var2.m11854q(false);
            } else {
                if (i3 != 5) {
                    throw xp5.m20986r(1553540298, gp0Var2, false);
                }
                gp0Var2.m11831e0(1553555678);
                str2 = xe4.m20884w(gp0Var2, C1966R.string.snippet_validation_expansion_empty);
                gp0Var2.m11854q(false);
            }
            long j = wk0.f41513f;
            e95 m10457b = f95.m10457b(DpSize.INSTANCE.m22712getMediumD9Ej5fM());
            dq5 dq5Var = new dq5();
            dq5Var.f16229d = coroutineScope;
            dq5Var.f16230e = v52Var2;
            dq5Var.f16231i = uy3Var;
            dq5Var.f16232v = uy3Var2;
            dq5Var.f16233w = dictionaryWordEntity;
            boolean z3 = z;
            dq5Var.f16222A = z3;
            dq5Var.f16223B = v52Var;
            dq5Var.f16224L = u52Var;
            dq5Var.f16225M = z2;
            dq5Var.f16226N = uy3Var4;
            dq5Var.f16227O = uy3Var3;
            dq5Var.f16228P = uy3Var5;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(1969146667, dq5Var, gp0Var2);
            C3856x4 c3856x4 = new C3856x4(5);
            c3856x4.f42049e = function0;
            VarHandle.storeStoreFence();
            C0303a m12497E2 = i13.m12497E(1988687789, c3856x4, gp0Var2);
            fc1 fc1Var = new fc1(2);
            fc1Var.f17958e = z3;
            VarHandle.storeStoreFence();
            C0303a m12497E3 = i13.m12497E(2008228911, fc1Var, gp0Var2);
            b00 b00Var = new b00(6);
            b00Var.f7352i = uy3Var;
            b00Var.f7351e = uy3Var2;
            b00Var.f7353v = str2;
            b00Var.f7354w = uy3Var3;
            VarHandle.storeStoreFence();
            gp0Var = gp0Var2;
            nx3.m17245a(function0, m12497E, null, m12497E2, null, m12497E3, i13.m12497E(2017999472, b00Var, gp0Var2), m10457b, j, 0L, 0L, 0L, null, gp0Var, ((i2 >> 3) & 14) | 102435888, 15892);
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3443mq c3443mq = new C3443mq(8);
            c3443mq.f31449i = dictionaryWordEntity;
            c3443mq.f31450v = function0;
            c3443mq.f31451w = u52Var;
            c3443mq.f31445A = v52Var;
            c3443mq.f31446B = v52Var2;
            c3443mq.f31448e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3443mq;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddSnippetDialog$lambda$1(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }

    private static final boolean AddSnippetDialog$lambda$10(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddSnippetDialog$lambda$11(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final boolean AddSnippetDialog$lambda$13(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddSnippetDialog$lambda$14(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0054, code lost:
    
        if (r9 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AddSnippetDialog$lambda$15(CoroutineScope coroutineScope, v52 v52Var, uy3 uy3Var, uy3 uy3Var2, DictionaryWordEntity dictionaryWordEntity, boolean z, v52 v52Var2, u52 u52Var, boolean z2, uy3 uy3Var3, uy3 uy3Var4, uy3 uy3Var5, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            boolean m11836h = gp0Var.m11836h(coroutineScope) | gp0Var.m11836h(v52Var) | gp0Var.m11832f(uy3Var) | gp0Var.m11832f(uy3Var2) | gp0Var.m11836h(dictionaryWordEntity) | gp0Var.m11834g(z) | gp0Var.m11836h(v52Var2) | gp0Var.m11836h(u52Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            bq5 bq5Var = new bq5();
            bq5Var.f8012d = coroutineScope;
            bq5Var.f8013e = v52Var;
            bq5Var.f8014i = dictionaryWordEntity;
            bq5Var.f8015v = z;
            bq5Var.f8016w = v52Var2;
            bq5Var.f8006A = u52Var;
            bq5Var.f8007B = uy3Var3;
            bq5Var.f8008L = uy3Var;
            bq5Var.f8009M = uy3Var2;
            bq5Var.f8010N = uy3Var4;
            bq5Var.f8011O = uy3Var5;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(bq5Var);
            obj = bq5Var;
            cq5 cq5Var = new cq5();
            cq5Var.f15249d = z;
            cq5Var.f15250e = z2;
            VarHandle.storeStoreFence();
            AbstractC0242b.m855i((Function0) obj, null, z2, null, null, null, i13.m12497E(-962987032, cq5Var, gp0Var), gp0Var, WordLimitSheetLaunch.FLAGS, 506);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddSnippetDialog$lambda$15$0$0(CoroutineScope coroutineScope, v52 v52Var, DictionaryWordEntity dictionaryWordEntity, boolean z, v52 v52Var2, u52 u52Var, uy3 uy3Var, uy3 uy3Var2, uy3 uy3Var3, uy3 uy3Var4, uy3 uy3Var5) {
        BuildersKt.m15240d(coroutineScope, null, null, new SnippetsScreenKt$AddSnippetDialog$1$1$1$1(v52Var, dictionaryWordEntity, z, v52Var2, u52Var, uy3Var, uy3Var2, uy3Var3, uy3Var4, uy3Var5, null), 3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddSnippetDialog$lambda$15$1(boolean z, boolean z2, o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(xe4.m20884w(gp0Var, z ? C1966R.string.snippet_save : C1966R.string.snippet_add_button), null, z2 ? ColorKt.getPrimary800() : ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddSnippetDialog$lambda$16(Function0 function0, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AbstractC0242b.m855i(function0, null, false, null, null, null, ComposableSingletons$SnippetsScreenKt.INSTANCE.m22880getLambda$943445910$ui(), gp0Var, WordLimitSheetLaunch.FLAGS, 510);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddSnippetDialog$lambda$17(boolean z, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(xe4.m20884w(gp0Var, z ? C1966R.string.snippet_edit : C1966R.string.snippet_add), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getTranscriptBodyStyle(), ColorKt.getNeutral900(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddSnippetDialog$lambda$18(uy3 uy3Var, uy3 uy3Var2, String str, uy3 uy3Var3, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3Var);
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
            String AddSnippetDialog$lambda$1 = AddSnippetDialog$lambda$1(uy3Var);
            boolean z = AddSnippetDialog$lambda$7(uy3Var3) == SnippetValidationError.Empty || AddSnippetDialog$lambda$7(uy3Var3) == SnippetValidationError.TooLong || AddSnippetDialog$lambda$7(uy3Var3) == SnippetValidationError.AlreadyExists || AddSnippetDialog$lambda$7(uy3Var3) == SnippetValidationError.ExistsAsDictionaryWord;
            long j = wk0.f41519l;
            m46 m910f = C0287v.m910f(0L, 0L, 0L, j, j, 0L, ColorKt.getPrimary800(), ColorKt.getDeleteActionColor(), null, ColorKt.getPrimary800(), ColorKt.getNeutral300(), 0L, ColorKt.getDeleteActionColor(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var, 2147460303, 4095);
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            boolean m11832f = gp0Var.m11832f(uy3Var);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11832f || m11815Q == tf6Var) {
                jc1 jc1Var = new jc1(4);
                jc1Var.f25657e = uy3Var;
                jc1Var.f25658i = uy3Var3;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(jc1Var);
                obj = jc1Var;
            }
            ComposableSingletons$SnippetsScreenKt composableSingletons$SnippetsScreenKt = ComposableSingletons$SnippetsScreenKt.INSTANCE;
            ig4.m12659c(AddSnippetDialog$lambda$1, (Function1) obj, m626e, false, null, composableSingletons$SnippetsScreenKt.getLambda$2110621537$ui(), null, z, null, null, null, true, 0, 0, null, m910f, gp0Var, 12583296, 12582912, 4054904);
            DpSize dpSize = DpSize.INSTANCE;
            AbstractC2387g.m11501w(dpSize, xu3Var, gp0Var);
            String AddSnippetDialog$lambda$4 = AddSnippetDialog$lambda$4(uy3Var2);
            boolean z2 = AddSnippetDialog$lambda$7(uy3Var3) == SnippetValidationError.ExpansionEmpty;
            m46 m910f2 = C0287v.m910f(0L, 0L, 0L, j, j, 0L, ColorKt.getPrimary800(), ColorKt.getDeleteActionColor(), null, ColorKt.getPrimary800(), ColorKt.getNeutral300(), 0L, ColorKt.getDeleteActionColor(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var, 2147460303, 4095);
            av3 m626e2 = AbstractC0119b.m626e(xu3Var, 1.0f);
            boolean m11832f2 = gp0Var.m11832f(uy3Var2);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11832f2 || m11815Q2 == tf6Var) {
                jc1 jc1Var2 = new jc1(5);
                jc1Var2.f25657e = uy3Var2;
                jc1Var2.f25658i = uy3Var3;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(jc1Var2);
                obj2 = jc1Var2;
            }
            ig4.m12659c(AddSnippetDialog$lambda$4, (Function1) obj2, m626e2, false, null, composableSingletons$SnippetsScreenKt.m22877getLambda$1632115240$ui(), null, z2, null, null, null, false, 4, 0, null, m910f2, gp0Var, 12583296, 113246208, 3792760);
            gp0 gp0Var2 = gp0Var;
            if (str == null) {
                gp0Var2.m11831e0(1878738838);
                gp0Var2.m11854q(false);
            } else {
                gp0Var2.m11831e0(1878738839);
                nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
                h76.m12055d(str, null, ColorKt.getDeleteActionColor(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var2, 0, 0, 131066);
                gp0Var2 = gp0Var2;
                gp0Var2.m11854q(false);
            }
            gp0Var2.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddSnippetDialog$lambda$18$0$0$0(uy3 uy3Var, uy3 uy3Var2, String str) {
        str.getClass();
        uy3Var.setValue(str);
        uy3Var2.setValue(null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddSnippetDialog$lambda$18$0$1$0(uy3 uy3Var, uy3 uy3Var2, String str) {
        str.getClass();
        uy3Var.setValue(str);
        if (AddSnippetDialog$lambda$7(uy3Var2) == SnippetValidationError.ExpansionEmpty) {
            uy3Var2.setValue(null);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddSnippetDialog$lambda$19(DictionaryWordEntity dictionaryWordEntity, Function0 function0, u52 u52Var, v52 v52Var, v52 v52Var2, int i, yo0 yo0Var, int i2) {
        AddSnippetDialog(dictionaryWordEntity, function0, u52Var, v52Var, v52Var2, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddSnippetDialog$lambda$4(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }

    private static final SnippetValidationError AddSnippetDialog$lambda$7(uy3 uy3Var) {
        return (SnippetValidationError) uy3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SnippetListItem(DictionaryWordEntity dictionaryWordEntity, ek5 ek5Var, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        t05 m11860u;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(881204801);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11836h(dictionaryWordEntity) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(ek5Var) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? y13.f42929j : 128;
            int i6 = 1;
            if (gp0Var.m11817V(i3 & 1, (i3 & 147) == 146)) {
                i4 = 1;
                gp0Var.m11820Y();
            } else {
                av3 av3Var3 = i5 != 0 ? xu3.f42743d : av3Var2;
                av3 m626e = AbstractC0119b.m626e(av3Var3, 1.0f);
                av3 av3Var4 = av3Var3;
                long j = wk0.f41513f;
                kc1 kc1Var = new kc1(i6);
                kc1Var.f26905e = dictionaryWordEntity;
                VarHandle.storeStoreFence();
                i4 = 1;
                xz5.m21081a(m626e, ek5Var, j, 0L, 0.0f, 0.0f, null, i13.m12497E(-352236580, kc1Var, gp0Var), gp0Var, (i3 & 112) | 12583296, 120);
                av3Var2 = av3Var4;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                mc1 mc1Var = new mc1(i4);
                mc1Var.f31184e = dictionaryWordEntity;
                mc1Var.f31185i = ek5Var;
                mc1Var.f31186v = av3Var2;
                mc1Var.f31187w = i;
                mc1Var.f31182A = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = mc1Var;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        int i62 = 1;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) == 146)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetListItem$lambda$0(DictionaryWordEntity dictionaryWordEntity, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            av3 m626e = AbstractC0119b.m626e(xu3.f42743d, 1.0f);
            float listItemHeight = DimenKt.getListItemHeight();
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(AbstractC0119b.m628g(m626e, dpSize.m22706getExtraLargeD9Ej5fM() + listItemHeight), dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41613e, g26.f18686T, gp0Var, 6);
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
            h76.m12055d(dictionaryWordEntity.getWord(), null, 0L, null, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var, 0, 24960, 110590);
            String replacement = dictionaryWordEntity.getReplacement();
            String str = (replacement == null || StringsKt.m15169N(replacement)) ? null : replacement;
            if (str == null) {
                gp0Var.m11831e0(2017833196);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(2017833197);
                h76.m12055d(str, null, 0L, null, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, c86.m2902a(TypeKt.getTranscriptBodyStyle(), ColorKt.getNeutral500(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 0, 24960, 110590);
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetListItem$lambda$1(DictionaryWordEntity dictionaryWordEntity, ek5 ek5Var, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        SnippetListItem(dictionaryWordEntity, ek5Var, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void SnippetsLoadingState(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1714424301);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ListScreenComponentsKt.ShimmerLoadingState(0, ComposableSingletons$SnippetsScreenKt.INSTANCE.m22878getLambda$1921771435$ui(), gp0Var, 48, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(i2);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetsLoadingState$lambda$0(int i, yo0 yo0Var, int i2) {
        SnippetsLoadingState(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0195 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SnippetsScreen(av3 av3Var, SnippetsViewModel snippetsViewModel, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        SnippetsViewModel snippetsViewModel2;
        av3 av3Var3;
        SnippetsViewModel snippetsViewModel3;
        uy3 uy3Var;
        boolean z;
        Object m11815Q;
        SnippetsViewModel snippetsViewModel4;
        boolean z2;
        boolean m11832f;
        Object m11815Q2;
        SnippetsViewModel snippetsViewModel5;
        C0253g0 c0253g0;
        boolean m11832f2;
        Object m11815Q3;
        int i4;
        SnippetsViewModel snippetsViewModel6 = snippetsViewModel;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-953298897);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = i | (gp0Var.m11832f(av3Var2) ? 4 : 2);
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                if ((i & 64) == 0 ? gp0Var.m11832f(snippetsViewModel6) : gp0Var.m11836h(snippetsViewModel6)) {
                    i4 = 32;
                    i3 |= i4;
                }
            }
            i4 = 16;
            i3 |= i4;
        }
        int i6 = i3;
        if (gp0Var.m11817V(i6 & 1, (i6 & 19) != 18)) {
            gp0Var.m11823a0();
            if ((i & 1) == 0 || gp0Var.m11801C()) {
                av3 av3Var4 = i5 != 0 ? xu3.f42743d : av3Var2;
                if ((i2 & 2) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    } else {
                        snippetsViewModel6 = (SnippetsViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(SnippetsViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var);
                        i6 &= -113;
                    }
                }
                snippetsViewModel3 = snippetsViewModel6;
                av3Var3 = av3Var4;
            } else {
                gp0Var.m11820Y();
                if ((i2 & 2) != 0) {
                    i6 &= -113;
                }
                snippetsViewModel3 = snippetsViewModel6;
                av3Var3 = av3Var2;
            }
            gp0Var.m11856r();
            uy3 m1665b = AbstractC0498a.m1665b(snippetsViewModel3.getScreenState(), gp0Var, 0);
            uy3 m1665b2 = AbstractC0498a.m1665b(snippetsViewModel3.getSnippets(), gp0Var, 0);
            uy3 m1665b3 = AbstractC0498a.m1665b(snippetsViewModel3.getSelectedFilter(), gp0Var, 0);
            uy3 m1665b4 = AbstractC0498a.m1665b(snippetsViewModel3.getSearchQuery(), gp0Var, 0);
            uy3 m1665b5 = AbstractC0498a.m1665b(snippetsViewModel3.getShowAddDialog(), gp0Var, 0);
            uy3 m1665b6 = AbstractC0498a.m1665b(snippetsViewModel3.getEditingSnippet(), gp0Var, 0);
            uy3 m1665b7 = AbstractC0498a.m1665b(snippetsViewModel3.getAvailableFilters(), gp0Var, 0);
            uy3 m1665b8 = AbstractC0498a.m1665b(snippetsViewModel3.getPendingDeleteSnippet(), gp0Var, 0);
            uy3 m1665b9 = AbstractC0498a.m1665b(snippetsViewModel3.getFilterTransitioning(), gp0Var, 0);
            Object m11815Q4 = gp0Var.m11815Q();
            int i7 = i6;
            Object obj = xo0.f42596a;
            if (m11815Q4 == obj) {
                m11815Q4 = new C0253g0();
                gp0Var.m11851o0(m11815Q4);
            }
            C0253g0 c0253g02 = (C0253g0) m11815Q4;
            q66 m20011E = vb4.m20011E(null, gp0Var, 0, 3);
            Unit unit = Unit.f27308a;
            int i8 = (i7 & 112) ^ 48;
            if (i8 <= 32 || !gp0Var.m11836h(snippetsViewModel3)) {
                uy3Var = m1665b6;
                if ((i7 & 48) != 32) {
                    z = false;
                    m11815Q = gp0Var.m11815Q();
                    if (!z || m11815Q == obj) {
                        m11815Q = new SnippetsScreenKt$SnippetsScreen$1$1(null, snippetsViewModel3);
                        gp0Var.m11851o0(m11815Q);
                    }
                    tj1.m19490d(gp0Var, unit, (Function2) m11815Q);
                    String m20884w = xe4.m20884w(gp0Var, C1966R.string.snippet_add_failed);
                    String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.snippet_update_failed);
                    String m20884w3 = xe4.m20884w(gp0Var, C1966R.string.snippet_delete_failed);
                    if (i8 > 32 || !gp0Var.m11836h(snippetsViewModel3)) {
                        snippetsViewModel4 = snippetsViewModel3;
                        if ((i7 & 48) != 32) {
                            z2 = false;
                            m11832f = z2 | gp0Var.m11832f(m20884w) | gp0Var.m11832f(m20884w2) | gp0Var.m11832f(m20884w3);
                            m11815Q2 = gp0Var.m11815Q();
                            if (!m11832f || m11815Q2 == obj) {
                                m11815Q2 = new SnippetsScreenKt$SnippetsScreen$2$1(snippetsViewModel4, m20884w, m20884w2, m20884w3, c0253g02, null);
                                snippetsViewModel5 = snippetsViewModel4;
                                c0253g0 = c0253g02;
                                gp0Var.m11851o0(m11815Q2);
                            } else {
                                snippetsViewModel5 = snippetsViewModel4;
                                c0253g0 = c0253g02;
                            }
                            tj1.m19490d(gp0Var, unit, (Function2) m11815Q2);
                            m11832f2 = gp0Var.m11832f(m20011E) | ((i8 <= 32 && gp0Var.m11836h(snippetsViewModel5)) || (i7 & 48) == 32);
                            m11815Q3 = gp0Var.m11815Q();
                            if (!m11832f2 || m11815Q3 == obj) {
                                m11815Q3 = new SnippetsScreenKt$SnippetsScreen$3$1(m20011E, snippetsViewModel5, null);
                                gp0Var.m11851o0(m11815Q3);
                            }
                            tj1.m19490d(gp0Var, m20011E, (Function2) m11815Q3);
                            av3 m17272q = nx3.m17272q(av3Var3.then(AbstractC0119b.f2069c), ColorKt.getNeutral100(), np3.f32564O);
                            long neutral100 = ColorKt.getNeutral100();
                            zv1 zv1Var = new zv1(0);
                            C3461n6 c3461n6 = new C3461n6(2);
                            c3461n6.f31934e = c0253g0;
                            VarHandle.storeStoreFence();
                            C0303a m12497E = i13.m12497E(1756315509, c3461n6, gp0Var);
                            C3224k6 c3224k6 = new C3224k6(27);
                            c3224k6.f26696e = snippetsViewModel5;
                            c3224k6.f26697i = m1665b;
                            VarHandle.storeStoreFence();
                            C0303a m12497E2 = i13.m12497E(573297974, c3224k6, gp0Var);
                            C3500o6 c3500o6 = new C3500o6(2);
                            c3500o6.f33039e = snippetsViewModel5;
                            c3500o6.f33040i = m20011E;
                            c3500o6.f33041v = m1665b7;
                            c3500o6.f33042w = m1665b3;
                            c3500o6.f33031A = m1665b;
                            c3500o6.f33032B = m1665b2;
                            c3500o6.f33033L = m1665b9;
                            c3500o6.f33034M = m1665b4;
                            c3500o6.f33035N = m1665b5;
                            c3500o6.f33036O = uy3Var;
                            c3500o6.f33037P = m1665b8;
                            VarHandle.storeStoreFence();
                            snippetsViewModel2 = snippetsViewModel5;
                            ec4.m9965a(m17272q, null, null, m12497E, m12497E2, 2, neutral100, 0L, zv1Var, i13.m12497E(-254846978, c3500o6, gp0Var), gp0Var, 805334016, 134);
                        }
                    } else {
                        snippetsViewModel4 = snippetsViewModel3;
                    }
                    z2 = true;
                    m11832f = z2 | gp0Var.m11832f(m20884w) | gp0Var.m11832f(m20884w2) | gp0Var.m11832f(m20884w3);
                    m11815Q2 = gp0Var.m11815Q();
                    if (m11832f) {
                    }
                    m11815Q2 = new SnippetsScreenKt$SnippetsScreen$2$1(snippetsViewModel4, m20884w, m20884w2, m20884w3, c0253g02, null);
                    snippetsViewModel5 = snippetsViewModel4;
                    c0253g0 = c0253g02;
                    gp0Var.m11851o0(m11815Q2);
                    tj1.m19490d(gp0Var, unit, (Function2) m11815Q2);
                    m11832f2 = gp0Var.m11832f(m20011E) | ((i8 <= 32 && gp0Var.m11836h(snippetsViewModel5)) || (i7 & 48) == 32);
                    m11815Q3 = gp0Var.m11815Q();
                    if (!m11832f2) {
                    }
                    m11815Q3 = new SnippetsScreenKt$SnippetsScreen$3$1(m20011E, snippetsViewModel5, null);
                    gp0Var.m11851o0(m11815Q3);
                    tj1.m19490d(gp0Var, m20011E, (Function2) m11815Q3);
                    av3 m17272q2 = nx3.m17272q(av3Var3.then(AbstractC0119b.f2069c), ColorKt.getNeutral100(), np3.f32564O);
                    long neutral1002 = ColorKt.getNeutral100();
                    zv1 zv1Var2 = new zv1(0);
                    C3461n6 c3461n62 = new C3461n6(2);
                    c3461n62.f31934e = c0253g0;
                    VarHandle.storeStoreFence();
                    C0303a m12497E3 = i13.m12497E(1756315509, c3461n62, gp0Var);
                    C3224k6 c3224k62 = new C3224k6(27);
                    c3224k62.f26696e = snippetsViewModel5;
                    c3224k62.f26697i = m1665b;
                    VarHandle.storeStoreFence();
                    C0303a m12497E22 = i13.m12497E(573297974, c3224k62, gp0Var);
                    C3500o6 c3500o62 = new C3500o6(2);
                    c3500o62.f33039e = snippetsViewModel5;
                    c3500o62.f33040i = m20011E;
                    c3500o62.f33041v = m1665b7;
                    c3500o62.f33042w = m1665b3;
                    c3500o62.f33031A = m1665b;
                    c3500o62.f33032B = m1665b2;
                    c3500o62.f33033L = m1665b9;
                    c3500o62.f33034M = m1665b4;
                    c3500o62.f33035N = m1665b5;
                    c3500o62.f33036O = uy3Var;
                    c3500o62.f33037P = m1665b8;
                    VarHandle.storeStoreFence();
                    snippetsViewModel2 = snippetsViewModel5;
                    ec4.m9965a(m17272q2, null, null, m12497E3, m12497E22, 2, neutral1002, 0L, zv1Var2, i13.m12497E(-254846978, c3500o62, gp0Var), gp0Var, 805334016, 134);
                }
            } else {
                uy3Var = m1665b6;
            }
            z = true;
            m11815Q = gp0Var.m11815Q();
            if (!z) {
            }
            m11815Q = new SnippetsScreenKt$SnippetsScreen$1$1(null, snippetsViewModel3);
            gp0Var.m11851o0(m11815Q);
            tj1.m19490d(gp0Var, unit, (Function2) m11815Q);
            String m20884w4 = xe4.m20884w(gp0Var, C1966R.string.snippet_add_failed);
            String m20884w22 = xe4.m20884w(gp0Var, C1966R.string.snippet_update_failed);
            String m20884w32 = xe4.m20884w(gp0Var, C1966R.string.snippet_delete_failed);
            if (i8 > 32) {
            }
            snippetsViewModel4 = snippetsViewModel3;
            if ((i7 & 48) != 32) {
            }
            z2 = true;
            m11832f = z2 | gp0Var.m11832f(m20884w4) | gp0Var.m11832f(m20884w22) | gp0Var.m11832f(m20884w32);
            m11815Q2 = gp0Var.m11815Q();
            if (m11832f) {
            }
            m11815Q2 = new SnippetsScreenKt$SnippetsScreen$2$1(snippetsViewModel4, m20884w4, m20884w22, m20884w32, c0253g02, null);
            snippetsViewModel5 = snippetsViewModel4;
            c0253g0 = c0253g02;
            gp0Var.m11851o0(m11815Q2);
            tj1.m19490d(gp0Var, unit, (Function2) m11815Q2);
            m11832f2 = gp0Var.m11832f(m20011E) | ((i8 <= 32 && gp0Var.m11836h(snippetsViewModel5)) || (i7 & 48) == 32);
            m11815Q3 = gp0Var.m11815Q();
            if (!m11832f2) {
            }
            m11815Q3 = new SnippetsScreenKt$SnippetsScreen$3$1(m20011E, snippetsViewModel5, null);
            gp0Var.m11851o0(m11815Q3);
            tj1.m19490d(gp0Var, m20011E, (Function2) m11815Q3);
            av3 m17272q22 = nx3.m17272q(av3Var3.then(AbstractC0119b.f2069c), ColorKt.getNeutral100(), np3.f32564O);
            long neutral10022 = ColorKt.getNeutral100();
            zv1 zv1Var22 = new zv1(0);
            C3461n6 c3461n622 = new C3461n6(2);
            c3461n622.f31934e = c0253g0;
            VarHandle.storeStoreFence();
            C0303a m12497E32 = i13.m12497E(1756315509, c3461n622, gp0Var);
            C3224k6 c3224k622 = new C3224k6(27);
            c3224k622.f26696e = snippetsViewModel5;
            c3224k622.f26697i = m1665b;
            VarHandle.storeStoreFence();
            C0303a m12497E222 = i13.m12497E(573297974, c3224k622, gp0Var);
            C3500o6 c3500o622 = new C3500o6(2);
            c3500o622.f33039e = snippetsViewModel5;
            c3500o622.f33040i = m20011E;
            c3500o622.f33041v = m1665b7;
            c3500o622.f33042w = m1665b3;
            c3500o622.f33031A = m1665b;
            c3500o622.f33032B = m1665b2;
            c3500o622.f33033L = m1665b9;
            c3500o622.f33034M = m1665b4;
            c3500o622.f33035N = m1665b5;
            c3500o622.f33036O = uy3Var;
            c3500o622.f33037P = m1665b8;
            VarHandle.storeStoreFence();
            snippetsViewModel2 = snippetsViewModel5;
            ec4.m9965a(m17272q22, null, null, m12497E32, m12497E222, 2, neutral10022, 0L, zv1Var22, i13.m12497E(-254846978, c3500o622, gp0Var), gp0Var, 805334016, 134);
        } else {
            gp0Var.m11820Y();
            snippetsViewModel2 = snippetsViewModel6;
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3460n5 c3460n5 = new C3460n5(11);
            c3460n5.f31914w = av3Var3;
            c3460n5.f31911e = snippetsViewModel2;
            c3460n5.f31912i = i;
            c3460n5.f31913v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3460n5;
        }
    }

    private static final SnippetsScreenState SnippetsScreen$lambda$0(zt5 zt5Var) {
        return (SnippetsScreenState) zt5Var.getValue();
    }

    private static final List<DictionaryWordEntity> SnippetsScreen$lambda$1(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetsScreen$lambda$13(C0253g0 c0253g0, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AbstractC0242b.m853g(c0253g0, null, null, gp0Var, 6, 6);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004a, code lost:
    
        if (r2 == p000.xo0.f42596a) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit SnippetsScreen$lambda$14(SnippetsViewModel snippetsViewModel, zt5 zt5Var, yo0 yo0Var, int i) {
        Object obj;
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        } else if (SnippetsScreen$lambda$0(zt5Var) instanceof SnippetsScreenState.Content) {
            gp0Var.m11831e0(-1964894083);
            av3 m18211U = qa7.m18211U(xu3.f42743d, 0.0f, 0.0f, 0.0f, DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM(), 7);
            long vast = ColorKt.getVast();
            long j = wk0.f41513f;
            e95 e95Var = f95.f17898a;
            boolean m11836h = gp0Var.m11836h(snippetsViewModel);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            eq5 eq5Var = new eq5(i2);
            eq5Var.f17283e = snippetsViewModel;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(eq5Var);
            obj = eq5Var;
            AbstractC0275k.m895a((Function0) obj, m18211U, e95Var, vast, j, null, ComposableSingletons$SnippetsScreenKt.INSTANCE.getLambda$1295075731$ui(), gp0Var, 12607488);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(-1964281492);
            gp0Var.m11854q(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetsScreen$lambda$14$0$0(SnippetsViewModel snippetsViewModel) {
        snippetsViewModel.showAddDialog();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetsScreen$lambda$15(SnippetsViewModel snippetsViewModel, q66 q66Var, zt5 zt5Var, zt5 zt5Var2, zt5 zt5Var3, zt5 zt5Var4, zt5 zt5Var5, zt5 zt5Var6, zt5 zt5Var7, zt5 zt5Var8, zt5 zt5Var9, cd4 cd4Var, yo0 yo0Var, int i) {
        int i2;
        Object obj;
        gp0 gp0Var;
        gp0 gp0Var2;
        String m20884w;
        gp0 gp0Var3;
        cd4Var.getClass();
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i4 = 1;
        int i5 = 0;
        gp0 gp0Var4 = (gp0) yo0Var;
        if (gp0Var4.m11817V(i2 & 1, (i2 & 19) != 18)) {
            av3 m18206P = qa7.m18206P(AbstractC0119b.f2069c, cd4Var);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var4, 0);
            int hashCode = Long.hashCode(gp0Var4.f19555T);
            gj4 m11844l = gp0Var4.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var4, m18206P);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var4.m11839i0();
            if (gp0Var4.f19554S) {
                gp0Var4.m11842k(function0);
            } else {
                gp0Var4.m11857r0();
            }
            ha4.m12129z(gp0Var4, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var4, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var4, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var4, C0370d.f4416k);
            ha4.m12129z(gp0Var4, m1010d, C0370d.f4409d);
            DpSize dpSize = DpSize.INSTANCE;
            float m22712getMediumD9Ej5fM = dpSize.m22712getMediumD9Ej5fM();
            float m22715getSmallD9Ej5fM = dpSize.m22715getSmallD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            SearchComponentsKt.SearchBox(qa7.m18208R(xu3Var, m22712getMediumD9Ej5fM, m22715getSmallD9Ej5fM), q66Var, xe4.m20884w(gp0Var4, C1966R.string.snippet_search_hint), gp0Var4, 0, 0);
            int size = SnippetsScreen$lambda$6(zt5Var).size();
            int i6 = 3;
            Object obj2 = xo0.f42596a;
            if (size > 1) {
                gp0Var4.m11831e0(1386704644);
                av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
                gd4 m18216b = qa7.m18216b(dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
                C3763uo m20583g = AbstractC3839wo.m20583g(dpSize.m22715getSmallD9Ej5fM());
                boolean m11832f = gp0Var4.m11832f(zt5Var) | gp0Var4.m11836h(snippetsViewModel) | gp0Var4.m11832f(zt5Var2);
                Object m11815Q = gp0Var4.m11815Q();
                Object obj3 = m11815Q;
                if (m11832f || m11815Q == obj2) {
                    b85 b85Var = new b85(i6);
                    b85Var.f7518e = zt5Var;
                    b85Var.f7519i = snippetsViewModel;
                    b85Var.f7520v = zt5Var2;
                    VarHandle.storeStoreFence();
                    gp0Var4.m11851o0(b85Var);
                    obj3 = b85Var;
                }
                obj = obj2;
                zx6.m21726d(m626e, null, m18216b, m20583g, null, null, false, null, (Function1) obj3, gp0Var4, 6);
                gp0 gp0Var5 = gp0Var4;
                gp0Var5.m11854q(false);
                gp0Var = gp0Var5;
            } else {
                obj = obj2;
                gp0Var4.m11831e0(1387494586);
                gp0Var4.m11854q(false);
                gp0Var = gp0Var4;
            }
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj4 = m11815Q2;
            if (m11815Q2 == obj) {
                fq5 fq5Var = new fq5(i5);
                fq5Var.f18373e = snippetsViewModel;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(fq5Var);
                obj4 = fq5Var;
            }
            Function1 function1 = (Function1) obj4;
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj5 = m11815Q3;
            if (m11815Q3 == obj) {
                fq5 fq5Var2 = new fq5(i4);
                fq5Var2.f18373e = snippetsViewModel;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(fq5Var2);
                obj5 = fq5Var2;
            }
            Function1 function12 = (Function1) obj5;
            String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.snippet_delete);
            String m20884w3 = xe4.m20884w(gp0Var, C1966R.string.snippet_edit);
            SnippetsScreenState SnippetsScreen$lambda$0 = SnippetsScreen$lambda$0(zt5Var3);
            Objects.checkIndex(0, 4);
            if (SnippetsScreen$lambda$0 != null) {
                if (SnippetsScreen$lambda$0 instanceof SnippetsScreenState.Loading) {
                    gp0Var.m11831e0(-1894884738);
                    SnippetsLoadingState(gp0Var, 0);
                    gp0Var.m11854q(false);
                    gp0Var3 = gp0Var;
                } else if (SnippetsScreen$lambda$0 instanceof SnippetsScreenState.Error) {
                    gp0Var.m11831e0(-1894882254);
                    String m20884w4 = xe4.m20884w(gp0Var, C1966R.string.snippet_error);
                    boolean m11836h = gp0Var.m11836h(snippetsViewModel);
                    Object m11815Q4 = gp0Var.m11815Q();
                    Object obj6 = m11815Q4;
                    if (m11836h || m11815Q4 == obj) {
                        eq5 eq5Var = new eq5(i4);
                        eq5Var.f17283e = snippetsViewModel;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(eq5Var);
                        obj6 = eq5Var;
                    }
                    ListScreenComponentsKt.ListErrorState(m20884w4, (Function0) obj6, xe4.m20884w(gp0Var, C1966R.string.snippet_retry), gp0Var, 0);
                    gp0Var.m11854q(false);
                    gp0Var3 = gp0Var;
                } else if (SnippetsScreen$lambda$0 instanceof SnippetsScreenState.Content) {
                    gp0Var.m11831e0(1388514269);
                    if (SnippetsScreen$lambda$1(zt5Var4).isEmpty() && !SnippetsScreen$lambda$8(zt5Var5) && StringsKt.m15169N(SnippetsScreen$lambda$3(zt5Var6))) {
                        gp0Var.m11831e0(1388602495);
                        if (WhenMappings.$EnumSwitchMapping$0[SnippetsScreen$lambda$2(zt5Var2).ordinal()] == 3) {
                            gp0Var.m11831e0(-1894864973);
                            m20884w = xe4.m20884w(gp0Var, C1966R.string.snippet_empty_team);
                            gp0Var.m11854q(false);
                        } else {
                            gp0Var.m11831e0(-1894862284);
                            m20884w = xe4.m20884w(gp0Var, C1966R.string.snippet_empty_state);
                            gp0Var.m11854q(false);
                        }
                        ListScreenComponentsKt.CenteredMessage(m20884w, gp0Var, 0);
                        gp0Var.m11854q(false);
                        gp0Var2 = gp0Var;
                    } else if (!SnippetsScreen$lambda$1(zt5Var4).isEmpty() || SnippetsScreen$lambda$8(zt5Var5) || StringsKt.m15169N(SnippetsScreen$lambda$3(zt5Var6))) {
                        gp0Var.m11831e0(1389232818);
                        List<DictionaryWordEntity> SnippetsScreen$lambda$1 = SnippetsScreen$lambda$1(zt5Var4);
                        Object m11815Q5 = gp0Var.m11815Q();
                        if (m11815Q5 == obj) {
                            m11815Q5 = new wj5(21);
                            gp0Var.m11851o0(m11815Q5);
                        }
                        gp0 gp0Var6 = gp0Var;
                        ListScreenComponentsKt.SwipeableListContent(SnippetsScreen$lambda$1, (Function1) m11815Q5, "snippet_item", function1, function12, m20884w2, m20884w3, true, ComposableSingletons$SnippetsScreenKt.INSTANCE.m22879getLambda$303862845$ui(), gp0Var6, 113274288, 0);
                        gp0 gp0Var7 = gp0Var6;
                        gp0Var7.m11854q(false);
                        gp0Var2 = gp0Var7;
                    } else {
                        gp0Var.m11831e0(-1894853990);
                        ListScreenComponentsKt.CenteredMessage(xe4.m20884w(gp0Var, C1966R.string.snippet_no_results), gp0Var, 0);
                        gp0Var.m11854q(false);
                        gp0Var2 = gp0Var;
                    }
                    gp0Var2.m11854q(false);
                    gp0Var3 = gp0Var2;
                }
                gp0Var3.m11854q(true);
                if (SnippetsScreen$lambda$4(zt5Var7)) {
                    gp0Var3.m11831e0(1359709048);
                    DictionaryWordEntity SnippetsScreen$lambda$5 = SnippetsScreen$lambda$5(zt5Var8);
                    boolean m11836h2 = gp0Var3.m11836h(snippetsViewModel);
                    Object m11815Q6 = gp0Var3.m11815Q();
                    Object obj7 = m11815Q6;
                    if (m11836h2 || m11815Q6 == obj) {
                        eq5 eq5Var2 = new eq5(2);
                        eq5Var2.f17283e = snippetsViewModel;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(eq5Var2);
                        obj7 = eq5Var2;
                    }
                    Function0 function02 = (Function0) obj7;
                    boolean m11836h3 = gp0Var3.m11836h(snippetsViewModel);
                    Object m11815Q7 = gp0Var3.m11815Q();
                    if (m11836h3 || m11815Q7 == obj) {
                        m11815Q7 = new SnippetsScreenKt$SnippetsScreen$6$3$1(null, snippetsViewModel);
                        gp0Var3.m11851o0(m11815Q7);
                    }
                    u52 u52Var = (u52) m11815Q7;
                    boolean m11836h4 = gp0Var3.m11836h(snippetsViewModel);
                    Object m11815Q8 = gp0Var3.m11815Q();
                    if (m11836h4 || m11815Q8 == obj) {
                        m11815Q8 = new SnippetsScreenKt$SnippetsScreen$6$4$1(null, snippetsViewModel);
                        gp0Var3.m11851o0(m11815Q8);
                    }
                    v52 v52Var = (v52) m11815Q8;
                    boolean m11836h5 = gp0Var3.m11836h(snippetsViewModel);
                    Object m11815Q9 = gp0Var3.m11815Q();
                    if (m11836h5 || m11815Q9 == obj) {
                        m11815Q9 = new SnippetsScreenKt$SnippetsScreen$6$5$1(null, snippetsViewModel);
                        gp0Var3.m11851o0(m11815Q9);
                    }
                    AddSnippetDialog(SnippetsScreen$lambda$5, function02, u52Var, v52Var, (v52) m11815Q9, gp0Var3, 0);
                    gp0Var3.m11854q(false);
                } else {
                    gp0Var3.m11831e0(1360151108);
                    gp0Var3.m11854q(false);
                }
                DictionaryWordEntity SnippetsScreen$lambda$7 = SnippetsScreen$lambda$7(zt5Var9);
                if (SnippetsScreen$lambda$7 == null) {
                    gp0Var3.m11831e0(1360197204);
                    gp0Var3.m11854q(false);
                } else {
                    gp0Var3.m11831e0(1360197205);
                    String m20883v = xe4.m20883v(C1966R.string.snippet_delete_confirm_message, new Object[]{SnippetsScreen$lambda$7.getWord()}, gp0Var3);
                    String m20884w5 = xe4.m20884w(gp0Var3, C1966R.string.snippet_delete_confirm_action);
                    String m20884w6 = xe4.m20884w(gp0Var3, C1966R.string.snippet_cancel);
                    boolean m11836h6 = gp0Var3.m11836h(snippetsViewModel);
                    Object m11815Q10 = gp0Var3.m11815Q();
                    Object obj8 = m11815Q10;
                    if (m11836h6 || m11815Q10 == obj) {
                        eq5 eq5Var3 = new eq5(i6);
                        eq5Var3.f17283e = snippetsViewModel;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(eq5Var3);
                        obj8 = eq5Var3;
                    }
                    Function0 function03 = (Function0) obj8;
                    boolean m11836h7 = gp0Var3.m11836h(snippetsViewModel);
                    Object m11815Q11 = gp0Var3.m11815Q();
                    Object obj9 = m11815Q11;
                    if (m11836h7 || m11815Q11 == obj) {
                        eq5 eq5Var4 = new eq5(i3);
                        eq5Var4.f17283e = snippetsViewModel;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(eq5Var4);
                        obj9 = eq5Var4;
                    }
                    ListScreenComponentsKt.DeleteConfirmDialog(m20883v, m20884w5, m20884w6, function03, (Function0) obj9, gp0Var3, 0);
                    gp0Var3.m11854q(false);
                }
            }
            throw xp5.m20986r(-1894885090, gp0Var, false);
        }
        gp0Var4.m11820Y();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetsScreen$lambda$15$0$0$0(zt5 zt5Var, final SnippetsViewModel snippetsViewModel, final zt5 zt5Var2, qa3 qa3Var) {
        qa3Var.getClass();
        final List<SnippetFilter> SnippetsScreen$lambda$6 = SnippetsScreen$lambda$6(zt5Var);
        final wj5 wj5Var = new wj5(22);
        final C2181xb6bfadd5 c2181xb6bfadd5 = new Function1() { // from class: com.wispr.ui.snippets.SnippetsScreenKt$SnippetsScreen$lambda$15$0$0$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((SnippetFilter) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(SnippetFilter snippetFilter) {
                return null;
            }
        };
        ((ja3) qa3Var).m14137a0(SnippetsScreen$lambda$6.size(), new Function1<Integer, Object>() { // from class: com.wispr.ui.snippets.SnippetsScreenKt$SnippetsScreen$lambda$15$0$0$0$$inlined$items$default$2
            public final Object invoke(int i) {
                return Function1.this.invoke(SnippetsScreen$lambda$6.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new Function1<Integer, Object>() { // from class: com.wispr.ui.snippets.SnippetsScreenKt$SnippetsScreen$lambda$15$0$0$0$$inlined$items$default$3
            public final Object invoke(int i) {
                return Function1.this.invoke(SnippetsScreen$lambda$6.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new C0303a(true, 802480018, new v52() { // from class: com.wispr.ui.snippets.SnippetsScreenKt$SnippetsScreen$lambda$15$0$0$0$$inlined$items$default$4
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
            
                if (r13 == p000.xo0.f42596a) goto L27;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke(y73 y73Var, int i, yo0 yo0Var, int i2) {
                int i3;
                Object obj;
                int labelRes;
                SnippetFilter SnippetsScreen$lambda$2;
                if ((i2 & 6) == 0) {
                    i3 = (((gp0) yo0Var).m11832f(y73Var) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= ((gp0) yo0Var).m11828d(i) ? 32 : 16;
                }
                gp0 gp0Var = (gp0) yo0Var;
                if (!gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
                    gp0Var.m11820Y();
                    return;
                }
                SnippetFilter snippetFilter = (SnippetFilter) SnippetsScreen$lambda$6.get(i);
                gp0Var.m11831e0(-81183908);
                boolean m11828d = gp0Var.m11828d(snippetFilter.ordinal());
                Object m11815Q = gp0Var.m11815Q();
                if (!m11828d) {
                    obj = m11815Q;
                }
                SnippetsViewModel snippetsViewModel2 = snippetsViewModel;
                C3220k2 c3220k2 = new C3220k2(24);
                c3220k2.f26563e = snippetsViewModel2;
                c3220k2.f26564i = snippetFilter;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3220k2);
                obj = c3220k2;
                Function0 function0 = (Function0) obj;
                labelRes = SnippetsScreenKt.labelRes(snippetFilter);
                String m20884w = xe4.m20884w(gp0Var, labelRes);
                SnippetsScreen$lambda$2 = SnippetsScreenKt.SnippetsScreen$lambda$2(zt5Var2);
                FilterChipComponentsKt.FlowFilterChip(null, m20884w, SnippetsScreen$lambda$2 == snippetFilter, function0, gp0Var, 0, 1);
                gp0Var.m11854q(false);
            }

            @Override // p000.v52
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((y73) obj, ((Number) obj2).intValue(), (yo0) obj3, ((Number) obj4).intValue());
                return Unit.f27308a;
            }
        }));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object SnippetsScreen$lambda$15$0$0$0$0(SnippetFilter snippetFilter) {
        snippetFilter.getClass();
        return snippetFilter.name();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetsScreen$lambda$15$0$1$0(SnippetsViewModel snippetsViewModel, DictionaryWordEntity dictionaryWordEntity) {
        dictionaryWordEntity.getClass();
        snippetsViewModel.showEditDialog(dictionaryWordEntity);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetsScreen$lambda$15$0$2$0(SnippetsViewModel snippetsViewModel, DictionaryWordEntity dictionaryWordEntity) {
        dictionaryWordEntity.getClass();
        snippetsViewModel.requestDeleteSnippet(dictionaryWordEntity);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetsScreen$lambda$15$0$3$0(SnippetsViewModel snippetsViewModel) {
        snippetsViewModel.syncSnippets();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object SnippetsScreen$lambda$15$0$4$0(DictionaryWordEntity dictionaryWordEntity) {
        dictionaryWordEntity.getClass();
        return dictionaryWordEntity.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetsScreen$lambda$15$1$0(SnippetsViewModel snippetsViewModel) {
        snippetsViewModel.dismissDialog();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetsScreen$lambda$15$5$0$0(SnippetsViewModel snippetsViewModel) {
        snippetsViewModel.dismissDeleteDialog();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetsScreen$lambda$15$5$1$0(SnippetsViewModel snippetsViewModel) {
        snippetsViewModel.confirmDeleteSnippet();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnippetsScreen$lambda$16(av3 av3Var, SnippetsViewModel snippetsViewModel, int i, int i2, yo0 yo0Var, int i3) {
        SnippetsScreen(av3Var, snippetsViewModel, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SnippetFilter SnippetsScreen$lambda$2(zt5 zt5Var) {
        return (SnippetFilter) zt5Var.getValue();
    }

    private static final String SnippetsScreen$lambda$3(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    private static final boolean SnippetsScreen$lambda$4(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final DictionaryWordEntity SnippetsScreen$lambda$5(zt5 zt5Var) {
        return (DictionaryWordEntity) zt5Var.getValue();
    }

    private static final List<SnippetFilter> SnippetsScreen$lambda$6(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    private static final DictionaryWordEntity SnippetsScreen$lambda$7(zt5 zt5Var) {
        return (DictionaryWordEntity) zt5Var.getValue();
    }

    private static final boolean SnippetsScreen$lambda$8(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int labelRes(SnippetFilter snippetFilter) {
        int i = WhenMappings.$EnumSwitchMapping$0[snippetFilter.ordinal()];
        if (i == 1) {
            return C1966R.string.snippet_filter_all;
        }
        if (i == 2) {
            return C1966R.string.snippet_filter_personal;
        }
        if (i == 3) {
            return C1966R.string.snippet_filter_shared_with_team;
        }
        ra0.m18540d();
        return 0;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsScreenState.java =====
package com.wispr.p010ui.snippets;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/snippets/SnippetsScreenState;", "", "Loading", "Content", "Error", "Lcom/wispr/ui/snippets/SnippetsScreenState$Content;", "Lcom/wispr/ui/snippets/SnippetsScreenState$Error;", "Lcom/wispr/ui/snippets/SnippetsScreenState$Loading;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface SnippetsScreenState {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/snippets/SnippetsScreenState$Content;", "Lcom/wispr/ui/snippets/SnippetsScreenState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Content implements SnippetsScreenState {
        public static final int $stable = 0;
        public static final Content INSTANCE = new Content();

        private Content() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Content);
        }

        public int hashCode() {
            return 1398414628;
        }

        public String toString() {
            return "Content";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/snippets/SnippetsScreenState$Error;", "Lcom/wispr/ui/snippets/SnippetsScreenState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Error implements SnippetsScreenState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Error);
        }

        public int hashCode() {
            return 919595379;
        }

        public String toString() {
            return "Error";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/snippets/SnippetsScreenState$Loading;", "Lcom/wispr/ui/snippets/SnippetsScreenState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Loading implements SnippetsScreenState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return 783534567;
        }

        public String toString() {
            return "Loading";
        }
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel$addSnippet$1.java =====
package com.wispr.p010ui.snippets;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel", m19201f = "SnippetsViewModel.kt", m19202l = {175}, m19203m = "addSnippet", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsViewModel$addSnippet$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f14909d;

    /* renamed from: e */
    public final /* synthetic */ SnippetsViewModel f14910e;

    /* renamed from: i */
    public int f14911i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsViewModel$addSnippet$1(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
        super(nv0Var);
        this.f14910e = snippetsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14909d = obj;
        this.f14911i |= Integer.MIN_VALUE;
        return this.f14910e.addSnippet(null, null, this);
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel$addSnippet$result$1.java =====
package com.wispr.p010ui.snippets;

import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.data.snippets.SnippetsInteractor;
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

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$addSnippet$result$1", m19201f = "SnippetsViewModel.kt", m19202l = {175}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsViewModel$addSnippet$result$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends DictionaryWordEntity>>, Object> {

    /* renamed from: d */
    public int f14912d;

    /* renamed from: e */
    public final /* synthetic */ SnippetsViewModel f14913e;

    /* renamed from: i */
    public final /* synthetic */ String f14914i;

    /* renamed from: v */
    public final /* synthetic */ String f14915v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsViewModel$addSnippet$result$1(SnippetsViewModel snippetsViewModel, String str, String str2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14913e = snippetsViewModel;
        this.f14914i = str;
        this.f14915v = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SnippetsViewModel$addSnippet$result$1(this.f14913e, this.f14914i, this.f14915v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnippetsViewModel$addSnippet$result$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22686addSnippet0E7RQCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14912d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SnippetsInteractor snippetsInteractor = this.f14913e.interactor;
            this.f14912d = 1;
            m22686addSnippet0E7RQCE = snippetsInteractor.m22686addSnippet0E7RQCE(this.f14914i, this.f14915v, this);
            if (m22686addSnippet0E7RQCE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            m22686addSnippet0E7RQCE = ((Result) obj).f27296d;
        }
        return Result.m14742a(m22686addSnippet0E7RQCE);
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel$confirmDeleteSnippet$1.java =====
package com.wispr.p010ui.snippets;

import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.data.snippets.SnippetsInteractor;
import com.wispr.p010ui.snippets.SnippetsError;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$confirmDeleteSnippet$1", m19201f = "SnippetsViewModel.kt", m19202l = {207}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsViewModel$confirmDeleteSnippet$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14916d;

    /* renamed from: e */
    public final /* synthetic */ SnippetsViewModel f14917e;

    /* renamed from: i */
    public final /* synthetic */ DictionaryWordEntity f14918i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsViewModel$confirmDeleteSnippet$1(SnippetsViewModel snippetsViewModel, DictionaryWordEntity dictionaryWordEntity, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14917e = snippetsViewModel;
        this.f14918i = dictionaryWordEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SnippetsViewModel$confirmDeleteSnippet$1(this.f14917e, this.f14918i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnippetsViewModel$confirmDeleteSnippet$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22687deleteSnippetgIAlus;
        MutableSharedFlow mutableSharedFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14916d;
        SnippetsViewModel snippetsViewModel = this.f14917e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SnippetsInteractor snippetsInteractor = snippetsViewModel.interactor;
            String id = this.f14918i.getId();
            this.f14916d = 1;
            m22687deleteSnippetgIAlus = snippetsInteractor.m22687deleteSnippetgIAlus(id, this);
            if (m22687deleteSnippetgIAlus == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            m22687deleteSnippetgIAlus = ((Result) obj).f27296d;
        }
        u55 u55Var = Result.f27295e;
        if (m22687deleteSnippetgIAlus instanceof Result.Failure) {
            mutableSharedFlow = snippetsViewModel._error;
            mutableSharedFlow.mo15489b(SnippetsError.DeleteFailed.INSTANCE);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel$snippets$1.java =====
package com.wispr.p010ui.snippets;

import com.wispr.data.snippets.SnippetFilter;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wispr/data/snippets/SnippetFilter;", "", "filter", "query"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$snippets$1", m19201f = "SnippetsViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsViewModel$snippets$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public /* synthetic */ SnippetFilter f14919d;

    /* renamed from: e */
    public /* synthetic */ String f14920e;

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SnippetsViewModel$snippets$1 snippetsViewModel$snippets$1 = new SnippetsViewModel$snippets$1(3, (nv0) obj3);
        snippetsViewModel$snippets$1.f14919d = (SnippetFilter) obj;
        snippetsViewModel$snippets$1.f14920e = (String) obj2;
        return snippetsViewModel$snippets$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SnippetFilter snippetFilter = this.f14919d;
        String str = this.f14920e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        return new Pair(snippetFilter, str);
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel$snippets$2$2.java =====
package com.wispr.p010ui.snippets;

import com.wispr.data.dictionary.DictionaryWordEntity;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$snippets$2$2", m19201f = "SnippetsViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsViewModel$snippets$2$2 extends SuspendLambda implements Function2<List<? extends DictionaryWordEntity>, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ SnippetsViewModel f14921d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsViewModel$snippets$2$2(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
        super(2, nv0Var);
        this.f14921d = snippetsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SnippetsViewModel$snippets$2$2(nv0Var, this.f14921d);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnippetsViewModel$snippets$2$2) create((List) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        mutableStateFlow = this.f14921d._filterTransitioning;
        mutableStateFlow.setValue(Boolean.FALSE);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel$special$$inlined$flatMapLatest$1.java =====
package com.wispr.p010ui.snippets;

import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.data.snippets.SnippetFilter;
import com.wispr.util.KotlinExtensionKt;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;
import p000.u83;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, m14736d2 = {"R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "<anonymous>"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$special$$inlined$flatMapLatest$1", m19201f = "SnippetsViewModel.kt", m19202l = {189}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements u52 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ SnippetsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsViewModel$special$$inlined$flatMapLatest$1(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
        super(3, nv0Var);
        this.this$0 = snippetsViewModel;
    }

    public final Object invoke(FlowCollector<? super List<? extends DictionaryWordEntity>> flowCollector, Pair<? extends SnippetFilter, ? extends String> pair, nv0<? super Unit> nv0Var) {
        SnippetsViewModel$special$$inlined$flatMapLatest$1 snippetsViewModel$special$$inlined$flatMapLatest$1 = new SnippetsViewModel$special$$inlined$flatMapLatest$1(nv0Var, this.this$0);
        snippetsViewModel$special$$inlined$flatMapLatest$1.L$0 = flowCollector;
        snippetsViewModel$special$$inlined$flatMapLatest$1.L$1 = pair;
        return snippetsViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Pair pair = (Pair) this.L$1;
            FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 m15449A = FlowKt.m15449A(KotlinExtensionKt.deduplicateBy(this.this$0.interactor.observeSnippets((SnippetFilter) pair.f27293d, (String) pair.f27294e), u83.f39290d0), new SnippetsViewModel$snippets$2$2(null, this.this$0));
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.m15473p(flowCollector, m15449A, this) == coroutineSingletons) {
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

    @Override // p000.u52
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((FlowCollector<? super List<? extends DictionaryWordEntity>>) obj, (Pair<? extends SnippetFilter, ? extends String>) obj2, (nv0<? super Unit>) obj3);
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel$syncSnippets$1.java =====
package com.wispr.p010ui.snippets;

import com.wispr.data.snippets.SnippetFilter;
import com.wispr.data.snippets.SnippetsInteractor;
import com.wispr.p010ui.snippets.SnippetsScreenState;
import java.util.Collection;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$syncSnippets$1", m19201f = "SnippetsViewModel.kt", m19202l = {116}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsViewModel$syncSnippets$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14922d;

    /* renamed from: e */
    public final /* synthetic */ SnippetsViewModel f14923e;

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001*\u00020\u0006H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/wispr/data/snippets/SnippetFilter;", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$syncSnippets$1$1", m19201f = "SnippetsViewModel.kt", m19202l = {117, 118}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.snippets.SnippetsViewModel$syncSnippets$1$1 */
    final class C21891 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Pair<? extends List<? extends SnippetFilter>, ? extends Result<? extends Unit>>>, Object> {

        /* renamed from: d */
        public Object f14924d;

        /* renamed from: e */
        public int f14925e;

        /* renamed from: i */
        public final /* synthetic */ SnippetsViewModel f14926i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21891(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
            super(2, nv0Var);
            this.f14926i = snippetsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C21891(nv0Var, this.f14926i);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21891) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SnippetsViewModel snippetsViewModel;
            Object obj2;
            List list;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14925e;
            SnippetsViewModel snippetsViewModel2 = this.f14926i;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                SnippetsInteractor snippetsInteractor = snippetsViewModel2.interactor;
                this.f14924d = snippetsViewModel2;
                this.f14925e = 1;
                obj = snippetsInteractor.isEnterpriseUser(this);
                if (obj != coroutineSingletons) {
                    snippetsViewModel = snippetsViewModel2;
                }
                return coroutineSingletons;
            }
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list = (List) this.f14924d;
                AbstractC3244b.m14748b(obj);
                obj2 = ((Result) obj).f27296d;
                return new Pair(list, Result.m14742a(obj2));
            }
            snippetsViewModel = (SnippetsViewModel) this.f14924d;
            AbstractC3244b.m14748b(obj);
            List filtersForEnterprise = snippetsViewModel.filtersForEnterprise(((Boolean) obj).booleanValue());
            SnippetsInteractor snippetsInteractor2 = snippetsViewModel2.interactor;
            this.f14924d = filtersForEnterprise;
            this.f14925e = 2;
            Object m22688syncFromBackendIoAF18A = snippetsInteractor2.m22688syncFromBackendIoAF18A(this);
            if (m22688syncFromBackendIoAF18A != coroutineSingletons) {
                obj2 = m22688syncFromBackendIoAF18A;
                list = filtersForEnterprise;
                return new Pair(list, Result.m14742a(obj2));
            }
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsViewModel$syncSnippets$1(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
        super(2, nv0Var);
        this.f14923e = snippetsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SnippetsViewModel$syncSnippets$1(nv0Var, this.f14923e);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnippetsViewModel$syncSnippets$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14922d;
        SnippetsViewModel snippetsViewModel = this.f14923e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (!Intrinsics.m14858c(snippetsViewModel._screenState.getValue(), SnippetsScreenState.Content.INSTANCE)) {
                snippetsViewModel._screenState.setValue(SnippetsScreenState.Loading.INSTANCE);
            }
            DefaultScheduler defaultScheduler = Dispatchers.f28594a;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
            C21891 c21891 = new C21891(null, snippetsViewModel);
            this.f14922d = 1;
            obj = BuildersKt.m15243g(defaultIoScheduler, c21891, this);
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
        Pair pair = (Pair) obj;
        List list = (List) pair.f27293d;
        Object obj2 = ((Result) pair.f27294e).f27296d;
        snippetsViewModel._availableFilters.setValue(list);
        snippetsViewModel._syncCompleted.setValue(Boolean.TRUE);
        if (Intrinsics.m14858c(snippetsViewModel._screenState.getValue(), SnippetsScreenState.Loading.INSTANCE)) {
            snippetsViewModel._screenState.setValue(!(obj2 instanceof Result.Failure) ? SnippetsScreenState.Content.INSTANCE : !((Collection) snippetsViewModel.getSnippets().getValue()).isEmpty() ? SnippetsScreenState.Content.INSTANCE : SnippetsScreenState.Error.INSTANCE);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel$updateSnippet$1.java =====
package com.wispr.p010ui.snippets;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel", m19201f = "SnippetsViewModel.kt", m19202l = {185}, m19203m = "updateSnippet", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsViewModel$updateSnippet$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f14927d;

    /* renamed from: e */
    public final /* synthetic */ SnippetsViewModel f14928e;

    /* renamed from: i */
    public int f14929i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsViewModel$updateSnippet$1(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
        super(nv0Var);
        this.f14928e = snippetsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14927d = obj;
        this.f14929i |= Integer.MIN_VALUE;
        return this.f14928e.updateSnippet(null, null, null, this);
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel$updateSnippet$result$1.java =====
package com.wispr.p010ui.snippets;

import com.wispr.data.snippets.SnippetsInteractor;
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

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$updateSnippet$result$1", m19201f = "SnippetsViewModel.kt", m19202l = {185}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsViewModel$updateSnippet$result$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {

    /* renamed from: d */
    public int f14930d;

    /* renamed from: e */
    public final /* synthetic */ SnippetsViewModel f14931e;

    /* renamed from: i */
    public final /* synthetic */ String f14932i;

    /* renamed from: v */
    public final /* synthetic */ String f14933v;

    /* renamed from: w */
    public final /* synthetic */ String f14934w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsViewModel$updateSnippet$result$1(SnippetsViewModel snippetsViewModel, String str, String str2, String str3, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14931e = snippetsViewModel;
        this.f14932i = str;
        this.f14933v = str2;
        this.f14934w = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SnippetsViewModel$updateSnippet$result$1(this.f14931e, this.f14932i, this.f14933v, this.f14934w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnippetsViewModel$updateSnippet$result$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22689updateSnippetBWLJW6A;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14930d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SnippetsInteractor snippetsInteractor = this.f14931e.interactor;
            this.f14930d = 1;
            m22689updateSnippetBWLJW6A = snippetsInteractor.m22689updateSnippetBWLJW6A(this.f14932i, this.f14933v, this.f14934w, this);
            if (m22689updateSnippetBWLJW6A == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            m22689updateSnippetBWLJW6A = ((Result) obj).f27296d;
        }
        return Result.m14742a(m22689updateSnippetBWLJW6A);
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel$validateSnippet$2.java =====
package com.wispr.p010ui.snippets;

import com.wispr.data.snippets.SnippetValidationError;
import com.wispr.data.snippets.SnippetsInteractor;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/snippets/SnippetValidationError;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$validateSnippet$2", m19201f = "SnippetsViewModel.kt", m19202l = {171}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnippetsViewModel$validateSnippet$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super SnippetValidationError>, Object> {

    /* renamed from: d */
    public int f14935d;

    /* renamed from: e */
    public final /* synthetic */ SnippetsViewModel f14936e;

    /* renamed from: i */
    public final /* synthetic */ String f14937i;

    /* renamed from: v */
    public final /* synthetic */ String f14938v;

    /* renamed from: w */
    public final /* synthetic */ String f14939w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnippetsViewModel$validateSnippet$2(SnippetsViewModel snippetsViewModel, String str, String str2, String str3, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14936e = snippetsViewModel;
        this.f14937i = str;
        this.f14938v = str2;
        this.f14939w = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SnippetsViewModel$validateSnippet$2(this.f14936e, this.f14937i, this.f14938v, this.f14939w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnippetsViewModel$validateSnippet$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14935d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        SnippetsInteractor snippetsInteractor = this.f14936e.interactor;
        this.f14935d = 1;
        Object validateSnippet = snippetsInteractor.validateSnippet(this.f14937i, this.f14938v, this.f14939w, this);
        return validateSnippet == coroutineSingletons ? coroutineSingletons : validateSnippet;
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel.java =====
package com.wispr.p010ui.snippets;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.data.snippets.SnippetFilter;
import com.wispr.data.snippets.SnippetValidationError;
import com.wispr.data.snippets.SnippetsInteractor;
import com.wispr.flowapp.navigation.AppNavViewModel;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import com.wispr.p010ui.snippets.SnippetsError;
import com.wispr.p010ui.snippets.SnippetsScreenState;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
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
import p000.dk0;
import p000.dp6;
import p000.fp6;
import p000.gq5;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\bJ\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\bJ.\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0086@¢\u0006\u0004\b!\u0010\u001cJ\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010\u0015J\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\bJ\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\bJ\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0&2\u0006\u0010%\u001a\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020+0.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\t0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010-R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\t0.8\u0006¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u00102R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\r0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010-R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\r0.8\u0006¢\u0006\f\n\u0004\b7\u00100\u001a\u0004\b8\u00102R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u001d0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010-R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001d0.8\u0006¢\u0006\f\n\u0004\b\u0011\u00100\u001a\u0004\b:\u00102R\u001c\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010-R\u001f\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120.8\u0006¢\u0006\f\n\u0004\b<\u00100\u001a\u0004\b=\u00102R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010-R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120.8\u0006¢\u0006\f\n\u0004\b?\u00100\u001a\u0004\b@\u00102R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020B0E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001d0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010-R \u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0&0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010-R#\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0&0.8\u0006¢\u0006\f\n\u0004\bL\u00100\u001a\u0004\bM\u00102R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u001d0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010-R\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001d0.8\u0006¢\u0006\f\n\u0004\bO\u00100\u001a\u0004\bP\u00102R#\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120&0.8\u0006¢\u0006\f\n\u0004\bQ\u00100\u001a\u0004\bR\u00102¨\u0006S"}, m14736d2 = {"Lcom/wispr/ui/snippets/SnippetsViewModel;", "Ldp6;", "Lcom/wispr/data/snippets/SnippetsInteractor;", "interactor", "<init>", "(Lcom/wispr/data/snippets/SnippetsInteractor;)V", "", "syncSnippets", "()V", "Lcom/wispr/data/snippets/SnippetFilter;", "filter", "setFilter", "(Lcom/wispr/data/snippets/SnippetFilter;)V", "", "query", "setSearchQuery", "(Ljava/lang/String;)V", "showAddDialog", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "snippet", "showEditDialog", "(Lcom/wispr/data/dictionary/DictionaryWordEntity;)V", "dismissDialog", "word", "expansion", "editingSnippetId", "Lcom/wispr/data/snippets/SnippetValidationError;", "validateSnippet", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "", "addSnippet", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", DiagnosticsEntry.ID_KEY, "updateSnippet", "requestDeleteSnippet", "dismissDeleteDialog", "confirmDeleteSnippet", "isEnterprise", "", "filtersForEnterprise", "(Z)Ljava/util/List;", "Lcom/wispr/data/snippets/SnippetsInteractor;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/ui/snippets/SnippetsScreenState;", "_screenState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "screenState", "Lkotlinx/coroutines/flow/StateFlow;", "getScreenState", "()Lkotlinx/coroutines/flow/StateFlow;", "_selectedFilter", "selectedFilter", "getSelectedFilter", "_searchQuery", "searchQuery", "getSearchQuery", "_showAddDialog", "getShowAddDialog", "_editingSnippet", "editingSnippet", "getEditingSnippet", "_pendingDeleteSnippet", "pendingDeleteSnippet", "getPendingDeleteSnippet", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/wispr/ui/snippets/SnippetsError;", "_error", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "Lkotlinx/coroutines/flow/SharedFlow;", "getError", "()Lkotlinx/coroutines/flow/SharedFlow;", "_syncCompleted", "_availableFilters", "availableFilters", "getAvailableFilters", "_filterTransitioning", "filterTransitioning", "getFilterTransitioning", DashboardContractKt.TAB_SNIPPETS, "getSnippets", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SnippetsViewModel extends dp6 {
    public static final int $stable = 8;
    private final MutableStateFlow<List<SnippetFilter>> _availableFilters;
    private final MutableStateFlow<DictionaryWordEntity> _editingSnippet;
    private final MutableSharedFlow<SnippetsError> _error;
    private final MutableStateFlow<Boolean> _filterTransitioning;
    private final MutableStateFlow<DictionaryWordEntity> _pendingDeleteSnippet;
    private final MutableStateFlow<SnippetsScreenState> _screenState;
    private final MutableStateFlow<String> _searchQuery;
    private final MutableStateFlow<SnippetFilter> _selectedFilter;
    private final MutableStateFlow<Boolean> _showAddDialog;
    private final MutableStateFlow<Boolean> _syncCompleted;
    private final StateFlow<List<SnippetFilter>> availableFilters;
    private final StateFlow<DictionaryWordEntity> editingSnippet;
    private final SharedFlow<SnippetsError> error;
    private final StateFlow<Boolean> filterTransitioning;
    private final SnippetsInteractor interactor;
    private final StateFlow<DictionaryWordEntity> pendingDeleteSnippet;
    private final StateFlow<SnippetsScreenState> screenState;
    private final StateFlow<String> searchQuery;
    private final StateFlow<SnippetFilter> selectedFilter;
    private final StateFlow<Boolean> showAddDialog;
    private final StateFlow<List<DictionaryWordEntity>> snippets;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$1", m19201f = "SnippetsViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_GUJARATI_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.snippets.SnippetsViewModel$1 */
    public static final class C21851 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14897d;

        /* renamed from: e */
        public final /* synthetic */ SnippetsViewModel f14898e;

        @Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "", "<unused var>", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "synced"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        @sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$1$1", m19201f = "SnippetsViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
        /* renamed from: com.wispr.ui.snippets.SnippetsViewModel$1$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements u52 {

            /* renamed from: d */
            public /* synthetic */ boolean f14899d;

            @Override // p000.u52
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (nv0) obj3);
                anonymousClass1.f14899d = booleanValue;
                return anonymousClass1.invokeSuspend(Unit.f27308a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.f14899d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                AbstractC3244b.m14748b(obj);
                return Boolean.valueOf(z);
            }
        }

        @Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "", "it"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        @sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$1$2", m19201f = "SnippetsViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
        /* renamed from: com.wispr.ui.snippets.SnippetsViewModel$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, nv0<? super Boolean>, Object> {

            /* renamed from: d */
            public /* synthetic */ boolean f14900d;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final nv0 create(Object obj, nv0 nv0Var) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, nv0Var);
                anonymousClass2.f14900d = ((Boolean) obj).booleanValue();
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((AnonymousClass2) create(bool, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.f14900d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                AbstractC3244b.m14748b(obj);
                return Boolean.valueOf(z);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21851(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
            super(2, nv0Var);
            this.f14898e = snippetsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C21851(nv0Var, this.f14898e);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21851) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14897d;
            SnippetsViewModel snippetsViewModel = this.f14898e;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 m15480w = FlowKt.m15480w(snippetsViewModel.getSnippets(), snippetsViewModel._syncCompleted, new AnonymousClass1(3, null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
                this.f14897d = 1;
                if (FlowKt.m15477t(m15480w, anonymousClass2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            if (Intrinsics.m14858c(snippetsViewModel._screenState.getValue(), SnippetsScreenState.Loading.INSTANCE)) {
                snippetsViewModel._screenState.setValue(SnippetsScreenState.Content.INSTANCE);
            }
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$2", m19201f = "SnippetsViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_PASHTO_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.snippets.SnippetsViewModel$2 */
    public static final class C21862 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public MutableStateFlow f14901d;

        /* renamed from: e */
        public SnippetsViewModel f14902e;

        /* renamed from: i */
        public int f14903i;

        /* renamed from: v */
        public final /* synthetic */ SnippetsViewModel f14904v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21862(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
            super(2, nv0Var);
            this.f14904v = snippetsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C21862(nv0Var, this.f14904v);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21862) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SnippetsViewModel snippetsViewModel;
            MutableStateFlow mutableStateFlow;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14903i;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                SnippetsViewModel snippetsViewModel2 = this.f14904v;
                MutableStateFlow mutableStateFlow2 = snippetsViewModel2._availableFilters;
                SnippetsInteractor snippetsInteractor = snippetsViewModel2.interactor;
                this.f14901d = mutableStateFlow2;
                this.f14902e = snippetsViewModel2;
                this.f14903i = 1;
                Object isEnterpriseUser = snippetsInteractor.isEnterpriseUser(this);
                if (isEnterpriseUser == coroutineSingletons) {
                    return coroutineSingletons;
                }
                snippetsViewModel = snippetsViewModel2;
                obj = isEnterpriseUser;
                mutableStateFlow = mutableStateFlow2;
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                snippetsViewModel = this.f14902e;
                mutableStateFlow = this.f14901d;
                AbstractC3244b.m14748b(obj);
            }
            mutableStateFlow.setValue(snippetsViewModel.filtersForEnterprise(((Boolean) obj).booleanValue()));
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$3", m19201f = "SnippetsViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_LUXEMBOURGISH_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.snippets.SnippetsViewModel$3 */
    public static final class C21873 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14905d;

        /* renamed from: e */
        public final /* synthetic */ SnippetsViewModel f14906e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21873(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
            super(2, nv0Var);
            this.f14906e = snippetsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C21873(nv0Var, this.f14906e);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C21873) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14905d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                SnippetsViewModel snippetsViewModel = this.f14906e;
                StateFlow<List<DictionaryWordEntity>> snippets = snippetsViewModel.getSnippets();
                C2191b c2191b = new C2191b();
                c2191b.f14944d = snippetsViewModel;
                VarHandle.storeStoreFence();
                this.f14905d = 1;
                if (snippets.collect(c2191b, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.snippets.SnippetsViewModel$4", m19201f = "SnippetsViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_HAUSA_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.snippets.SnippetsViewModel$4 */
    public static final class C21884 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14907d;

        /* renamed from: e */
        public final /* synthetic */ SnippetsViewModel f14908e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21884(nv0 nv0Var, SnippetsViewModel snippetsViewModel) {
            super(2, nv0Var);
            this.f14908e = snippetsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C21884(nv0Var, this.f14908e);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C21884) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14907d;
            int i2 = 1;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                SnippetsViewModel snippetsViewModel = this.f14908e;
                StateFlow<List<SnippetFilter>> availableFilters = snippetsViewModel.getAvailableFilters();
                gq5 gq5Var = new gq5(i2);
                gq5Var.f19651e = snippetsViewModel;
                VarHandle.storeStoreFence();
                this.f14907d = 1;
                if (availableFilters.collect(gq5Var, this) == coroutineSingletons) {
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

    public SnippetsViewModel(SnippetsInteractor snippetsInteractor) {
        snippetsInteractor.getClass();
        this.interactor = snippetsInteractor;
        MutableStateFlow<SnippetsScreenState> m15518a = StateFlowKt.m15518a(SnippetsScreenState.Loading.INSTANCE);
        this._screenState = m15518a;
        this.screenState = FlowKt.m15459b(m15518a);
        SnippetFilter snippetFilter = SnippetFilter.All;
        MutableStateFlow<SnippetFilter> m15518a2 = StateFlowKt.m15518a(snippetFilter);
        this._selectedFilter = m15518a2;
        this.selectedFilter = FlowKt.m15459b(m15518a2);
        MutableStateFlow<String> m15518a3 = StateFlowKt.m15518a("");
        this._searchQuery = m15518a3;
        this.searchQuery = FlowKt.m15459b(m15518a3);
        Boolean bool = Boolean.FALSE;
        MutableStateFlow<Boolean> m15518a4 = StateFlowKt.m15518a(bool);
        this._showAddDialog = m15518a4;
        this.showAddDialog = FlowKt.m15459b(m15518a4);
        MutableStateFlow<DictionaryWordEntity> m15518a5 = StateFlowKt.m15518a(null);
        this._editingSnippet = m15518a5;
        this.editingSnippet = FlowKt.m15459b(m15518a5);
        MutableStateFlow<DictionaryWordEntity> m15518a6 = StateFlowKt.m15518a(null);
        this._pendingDeleteSnippet = m15518a6;
        this.pendingDeleteSnippet = FlowKt.m15459b(m15518a6);
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 1, null, 5);
        this._error = m15509b;
        this.error = FlowKt.m15458a(m15509b);
        this._syncCompleted = StateFlowKt.m15518a(bool);
        MutableStateFlow<List<SnippetFilter>> m15518a7 = StateFlowKt.m15518a(C3245a.m14794c(snippetFilter));
        this._availableFilters = m15518a7;
        this.availableFilters = FlowKt.m15459b(m15518a7);
        MutableStateFlow<Boolean> m15518a8 = StateFlowKt.m15518a(bool);
        this._filterTransitioning = m15518a8;
        this.filterTransitioning = FlowKt.m15459b(m15518a8);
        this.snippets = FlowKt.m15455G(FlowKt.m15457I(FlowKt.m15480w(m15518a2, m15518a3, new SnippetsViewModel$snippets$1(3, null)), new SnippetsViewModel$special$$inlined$flatMapLatest$1(null, this)), fp6.m11349a(this), SharingStarted.Companion.f29044b, EmptyList.f27311d);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21851(null, this), 3);
        BuildersKt.m15240d(fp6.m11349a(this), DefaultIoScheduler.f29260e, null, new C21862(null, this), 2);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21873(null, this), 3);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21884(null, this), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<SnippetFilter> filtersForEnterprise(boolean isEnterprise) {
        return isEnterprise ? SnippetFilter.getEntries() : C3245a.m14794c(SnippetFilter.All);
    }

    public static /* synthetic */ Object validateSnippet$default(SnippetsViewModel snippetsViewModel, String str, String str2, String str3, nv0 nv0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return snippetsViewModel.validateSnippet(str, str2, str3, nv0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addSnippet(String str, String str2, nv0<? super Boolean> nv0Var) {
        SnippetsViewModel$addSnippet$1 snippetsViewModel$addSnippet$1;
        int i;
        boolean z;
        if (nv0Var instanceof SnippetsViewModel$addSnippet$1) {
            snippetsViewModel$addSnippet$1 = (SnippetsViewModel$addSnippet$1) nv0Var;
            int i2 = snippetsViewModel$addSnippet$1.f14911i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsViewModel$addSnippet$1.f14911i = i2 - Integer.MIN_VALUE;
                Object obj = snippetsViewModel$addSnippet$1.f14909d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsViewModel$addSnippet$1.f14911i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    SnippetsViewModel$addSnippet$result$1 snippetsViewModel$addSnippet$result$1 = new SnippetsViewModel$addSnippet$result$1(this, str, str2, null);
                    snippetsViewModel$addSnippet$1.f14911i = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, snippetsViewModel$addSnippet$result$1, snippetsViewModel$addSnippet$1);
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
                z = ((Result) obj).f27296d instanceof Result.Failure;
                boolean z2 = !z;
                if (z) {
                    this._showAddDialog.setValue(Boolean.FALSE);
                } else {
                    this._error.mo15489b(SnippetsError.AddFailed.INSTANCE);
                }
                return Boolean.valueOf(z2);
            }
        }
        snippetsViewModel$addSnippet$1 = new SnippetsViewModel$addSnippet$1(nv0Var, this);
        Object obj2 = snippetsViewModel$addSnippet$1.f14909d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsViewModel$addSnippet$1.f14911i;
        if (i != 0) {
        }
        z = ((Result) obj2).f27296d instanceof Result.Failure;
        boolean z22 = !z;
        if (z) {
        }
        return Boolean.valueOf(z22);
    }

    public final void confirmDeleteSnippet() {
        DictionaryWordEntity dictionaryWordEntity = (DictionaryWordEntity) this._pendingDeleteSnippet.getValue();
        if (dictionaryWordEntity == null) {
            return;
        }
        this._pendingDeleteSnippet.setValue(null);
        dk0 m11349a = fp6.m11349a(this);
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        BuildersKt.m15240d(m11349a, DefaultIoScheduler.f29260e, null, new SnippetsViewModel$confirmDeleteSnippet$1(this, dictionaryWordEntity, null), 2);
    }

    public final void dismissDeleteDialog() {
        this._pendingDeleteSnippet.setValue(null);
    }

    public final void dismissDialog() {
        this._showAddDialog.setValue(Boolean.FALSE);
        this._editingSnippet.setValue(null);
    }

    public final StateFlow<List<SnippetFilter>> getAvailableFilters() {
        return this.availableFilters;
    }

    public final StateFlow<DictionaryWordEntity> getEditingSnippet() {
        return this.editingSnippet;
    }

    public final SharedFlow<SnippetsError> getError() {
        return this.error;
    }

    public final StateFlow<Boolean> getFilterTransitioning() {
        return this.filterTransitioning;
    }

    public final StateFlow<DictionaryWordEntity> getPendingDeleteSnippet() {
        return this.pendingDeleteSnippet;
    }

    public final StateFlow<SnippetsScreenState> getScreenState() {
        return this.screenState;
    }

    public final StateFlow<String> getSearchQuery() {
        return this.searchQuery;
    }

    public final StateFlow<SnippetFilter> getSelectedFilter() {
        return this.selectedFilter;
    }

    public final StateFlow<Boolean> getShowAddDialog() {
        return this.showAddDialog;
    }

    public final StateFlow<List<DictionaryWordEntity>> getSnippets() {
        return this.snippets;
    }

    public final void requestDeleteSnippet(DictionaryWordEntity snippet) {
        snippet.getClass();
        this._pendingDeleteSnippet.setValue(snippet);
    }

    public final void setFilter(SnippetFilter filter) {
        filter.getClass();
        if (this._selectedFilter.getValue() == filter) {
            return;
        }
        this._filterTransitioning.setValue(Boolean.TRUE);
        this._selectedFilter.setValue(filter);
    }

    public final void setSearchQuery(String query) {
        query.getClass();
        if (Intrinsics.m14858c(this._searchQuery.getValue(), query)) {
            return;
        }
        this._filterTransitioning.setValue(Boolean.TRUE);
        this._searchQuery.setValue(query);
    }

    public final void showAddDialog() {
        this._editingSnippet.setValue(null);
        this._showAddDialog.setValue(Boolean.TRUE);
    }

    public final void showEditDialog(DictionaryWordEntity snippet) {
        snippet.getClass();
        this._editingSnippet.setValue(snippet);
        this._showAddDialog.setValue(Boolean.TRUE);
    }

    public final void syncSnippets() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new SnippetsViewModel$syncSnippets$1(null, this), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateSnippet(String str, String str2, String str3, nv0<? super Boolean> nv0Var) {
        SnippetsViewModel$updateSnippet$1 snippetsViewModel$updateSnippet$1;
        int i;
        SnippetsViewModel snippetsViewModel;
        boolean z;
        if (nv0Var instanceof SnippetsViewModel$updateSnippet$1) {
            snippetsViewModel$updateSnippet$1 = (SnippetsViewModel$updateSnippet$1) nv0Var;
            int i2 = snippetsViewModel$updateSnippet$1.f14929i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snippetsViewModel$updateSnippet$1.f14929i = i2 - Integer.MIN_VALUE;
                Object obj = snippetsViewModel$updateSnippet$1.f14927d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = snippetsViewModel$updateSnippet$1.f14929i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    snippetsViewModel = this;
                    SnippetsViewModel$updateSnippet$result$1 snippetsViewModel$updateSnippet$result$1 = new SnippetsViewModel$updateSnippet$result$1(snippetsViewModel, str, str2, str3, null);
                    snippetsViewModel$updateSnippet$1.f14929i = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, snippetsViewModel$updateSnippet$result$1, snippetsViewModel$updateSnippet$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    snippetsViewModel = this;
                }
                z = ((Result) obj).f27296d instanceof Result.Failure;
                boolean z2 = !z;
                if (z) {
                    snippetsViewModel._showAddDialog.setValue(Boolean.FALSE);
                    snippetsViewModel._editingSnippet.setValue(null);
                } else {
                    snippetsViewModel._error.mo15489b(SnippetsError.UpdateFailed.INSTANCE);
                }
                return Boolean.valueOf(z2);
            }
        }
        snippetsViewModel$updateSnippet$1 = new SnippetsViewModel$updateSnippet$1(nv0Var, this);
        Object obj2 = snippetsViewModel$updateSnippet$1.f14927d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = snippetsViewModel$updateSnippet$1.f14929i;
        if (i != 0) {
        }
        z = ((Result) obj2).f27296d instanceof Result.Failure;
        boolean z22 = !z;
        if (z) {
        }
        return Boolean.valueOf(z22);
    }

    public final Object validateSnippet(String str, String str2, String str3, nv0<? super SnippetValidationError> nv0Var) {
        DictionaryWordEntity dictionaryWordEntity;
        String str4 = null;
        if (str3 != null && (dictionaryWordEntity = (DictionaryWordEntity) this._editingSnippet.getValue()) != null) {
            str4 = dictionaryWordEntity.getWord();
        }
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new SnippetsViewModel$validateSnippet$2(this, str, str2, str4, null), nv0Var);
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel_Factory.java =====
package com.wispr.p010ui.snippets;

import com.wispr.data.snippets.SnippetsInteractor;
import p000.xw4;

/* loaded from: classes3.dex */
public final class SnippetsViewModel_Factory implements xw4 {
    private final xw4 interactorProvider;

    private SnippetsViewModel_Factory(xw4 xw4Var) {
        this.interactorProvider = xw4Var;
    }

    public static SnippetsViewModel_Factory create(xw4 xw4Var) {
        return new SnippetsViewModel_Factory(xw4Var);
    }

    public static SnippetsViewModel newInstance(SnippetsInteractor snippetsInteractor) {
        return new SnippetsViewModel(snippetsInteractor);
    }

    @Override // p000.yw4
    public SnippetsViewModel get() {
        return newInstance((SnippetsInteractor) this.interactorProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel_HiltModules.java =====
package com.wispr.p010ui.snippets;

import p000.dp6;

/* loaded from: classes3.dex */
public final class SnippetsViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(SnippetsViewModel snippetsViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private SnippetsViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.snippets;

/* loaded from: classes3.dex */
public final class SnippetsViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static SnippetsViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.snippets.SnippetsViewModel";
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.snippets;

import com.wispr.p010ui.snippets.SnippetsViewModel_HiltModules;
import p000.hq5;
import p000.xw4;

/* loaded from: classes3.dex */
public final class SnippetsViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static SnippetsViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return hq5.f20775a;
    }

    public static boolean provide() {
        return SnippetsViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/snippets/SnippetsViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.snippets;

/* loaded from: classes3.dex */
public final class SnippetsViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static SnippetsViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.snippets.SnippetsViewModel";
}
