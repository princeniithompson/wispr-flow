
// ===== FILE: com/wispr/p010ui/dictionary/C2021a.java =====
package com.wispr.p010ui.dictionary;

import androidx.compose.material3.C0253g0;
import com.wispr.p010ui.dictionary.DictionaryError;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;

/* renamed from: com.wispr.ui.dictionary.a */
/* loaded from: classes3.dex */
public final class C2021a implements FlowCollector {

    /* renamed from: d */
    public /* synthetic */ String f14140d;

    /* renamed from: e */
    public /* synthetic */ String f14141e;

    /* renamed from: i */
    public /* synthetic */ String f14142i;

    /* renamed from: v */
    public /* synthetic */ C0253g0 f14143v;

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(DictionaryError dictionaryError, nv0 nv0Var) {
        DictionaryScreenKt$DictionaryScreen$2$1$1$emit$1 dictionaryScreenKt$DictionaryScreen$2$1$1$emit$1;
        int i;
        String str;
        if (nv0Var instanceof DictionaryScreenKt$DictionaryScreen$2$1$1$emit$1) {
            dictionaryScreenKt$DictionaryScreen$2$1$1$emit$1 = (DictionaryScreenKt$DictionaryScreen$2$1$1$emit$1) nv0Var;
            int i2 = dictionaryScreenKt$DictionaryScreen$2$1$1$emit$1.f14086i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryScreenKt$DictionaryScreen$2$1$1$emit$1.f14086i = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryScreenKt$DictionaryScreen$2$1$1$emit$1.f14084d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryScreenKt$DictionaryScreen$2$1$1$emit$1.f14086i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Objects.checkIndex(0, 4);
                    if (dictionaryError != null) {
                        if (dictionaryError instanceof DictionaryError.AddFailed) {
                            str = this.f14140d;
                        } else if (dictionaryError instanceof DictionaryError.UpdateFailed) {
                            str = this.f14141e;
                        } else if (dictionaryError instanceof DictionaryError.DeleteFailed) {
                            str = this.f14142i;
                        }
                        C0253g0 c0253g0 = this.f14143v;
                        dictionaryScreenKt$DictionaryScreen$2$1$1$emit$1.f14086i = 1;
                        if (C0253g0.m872b(c0253g0, str, dictionaryScreenKt$DictionaryScreen$2$1$1$emit$1) == coroutineSingletons) {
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
        dictionaryScreenKt$DictionaryScreen$2$1$1$emit$1 = new DictionaryScreenKt$DictionaryScreen$2$1$1$emit$1(this, nv0Var);
        Object obj2 = dictionaryScreenKt$DictionaryScreen$2$1$1$emit$1.f14084d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryScreenKt$DictionaryScreen$2$1$1$emit$1.f14086i;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/ComposableSingletons$DictionaryScreenKt.java =====
package com.wispr.p010ui.dictionary;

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
import p000.C3582q5;
import p000.ao0;
import p000.av3;
import p000.bo0;
import p000.ek5;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.m95;
import p000.n95;
import p000.np3;
import p000.nx3;
import p000.o95;
import p000.qa7;
import p000.qj2;
import p000.u26;
import p000.u52;
import p000.v52;
import p000.vo0;
import p000.w52;
import p000.wk0;
import p000.x40;
import p000.xe4;
import p000.xn0;
import p000.xu3;
import p000.xz5;
import p000.y13;
import p000.yo0;
import p000.zn0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$DictionaryScreenKt {
    public static final ComposableSingletons$DictionaryScreenKt INSTANCE = new ComposableSingletons$DictionaryScreenKt();
    private static Function2<yo0, Integer, Unit> lambda$581984979 = new C0303a(false, 581984979, new xn0(5));

    /* renamed from: lambda$-722119421, reason: not valid java name */
    private static v52 f45011lambda$722119421 = new C0303a(false, -722119421, new bo0(0));
    private static w52 lambda$326074101 = new C0303a(false, 326074101, new zn0(2));
    private static u52 lambda$760782606 = new C0303a(false, 760782606, new C3582q5(13));
    private static Function2<yo0, Integer, Unit> lambda$432946733 = new C0303a(false, 432946733, new xn0(6));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_326074101$lambda$0(int i, float f, ek5 ek5Var, yo0 yo0Var, int i2) {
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
        int i4 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) != 1170)) {
            av3 m626e = AbstractC0119b.m626e(xu3.f42743d, 1.0f);
            long j = wk0.f41513f;
            ao0 ao0Var = new ao0(i4);
            ao0Var.f6960e = i;
            ao0Var.f6961i = f;
            VarHandle.storeStoreFence();
            xz5.m21081a(m626e, ek5Var2, j, 0L, 0.0f, 0.0f, null, i13.m12497E(519106576, ao0Var, gp0Var), gp0Var, ((i3 >> 3) & 112) | 12583302, 120);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_326074101$lambda$0$0(int i, float f, yo0 yo0Var, int i2) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            xu3 xu3Var = xu3.f42743d;
            av3 m628g = AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var, 1.0f), DimenKt.getListItemHeight());
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(m628g, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var, 48);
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
            ha4.m12129z(gp0Var, m16404a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            float f2 = (i * 0.15f) + 0.5f;
            x40.m20766a(nx3.m17272q(nx3.m17278w(AbstractC0119b.m626e(AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()), f2 <= 1.0f ? f2 : 1.0f), f95.m10457b(dpSize.m22707getExtraSmallD9Ej5fM())), wk0.m20551c(f, ColorKt.getShimmerBaseColor()), np3.f32564O), gp0Var, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_432946733$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.dictionary_enter_word), null, ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_581984979$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qj2.m18300a(u26.m19721z(), xe4.m20884w(gp0Var, C1966R.string.dictionary_add_word), AbstractC0119b.m636o(xu3.f42743d, DpSize.INSTANCE.m22710getLargeD9Ej5fM()), wk0.f41513f, gp0Var, 3072, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_760782606$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.dictionary_cancel), null, ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__722119421$lambda$0(DictionaryWordEntity dictionaryWordEntity, ek5 ek5Var, yo0 yo0Var, int i) {
        dictionaryWordEntity.getClass();
        ek5Var.getClass();
        DictionaryScreenKt.DictionaryWordItem(dictionaryWordEntity, ek5Var, null, yo0Var, i & 126, 4);
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-722119421$ui, reason: not valid java name */
    public final v52 m22832getLambda$722119421$ui() {
        return f45011lambda$722119421;
    }

    public final w52 getLambda$326074101$ui() {
        return lambda$326074101;
    }

    public final Function2<yo0, Integer, Unit> getLambda$432946733$ui() {
        return lambda$432946733;
    }

    public final Function2<yo0, Integer, Unit> getLambda$581984979$ui() {
        return lambda$581984979;
    }

    public final u52 getLambda$760782606$ui() {
        return lambda$760782606;
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryError.java =====
package com.wispr.p010ui.dictionary;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/dictionary/DictionaryError;", "", "AddFailed", "UpdateFailed", "DeleteFailed", "Lcom/wispr/ui/dictionary/DictionaryError$AddFailed;", "Lcom/wispr/ui/dictionary/DictionaryError$DeleteFailed;", "Lcom/wispr/ui/dictionary/DictionaryError$UpdateFailed;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface DictionaryError {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/dictionary/DictionaryError$AddFailed;", "Lcom/wispr/ui/dictionary/DictionaryError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class AddFailed implements DictionaryError {
        public static final int $stable = 0;
        public static final AddFailed INSTANCE = new AddFailed();

        private AddFailed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AddFailed);
        }

        public int hashCode() {
            return -1355794196;
        }

        public String toString() {
            return "AddFailed";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/dictionary/DictionaryError$DeleteFailed;", "Lcom/wispr/ui/dictionary/DictionaryError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class DeleteFailed implements DictionaryError {
        public static final int $stable = 0;
        public static final DeleteFailed INSTANCE = new DeleteFailed();

        private DeleteFailed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DeleteFailed);
        }

        public int hashCode() {
            return -1068534182;
        }

        public String toString() {
            return "DeleteFailed";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/dictionary/DictionaryError$UpdateFailed;", "Lcom/wispr/ui/dictionary/DictionaryError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class UpdateFailed implements DictionaryError {
        public static final int $stable = 0;
        public static final UpdateFailed INSTANCE = new UpdateFailed();

        private UpdateFailed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UpdateFailed);
        }

        public int hashCode() {
            return -1248732424;
        }

        public String toString() {
            return "UpdateFailed";
        }
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryScreenKt$AddWordDialog$1$1$1$1.java =====
package com.wispr.p010ui.dictionary;

import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.data.dictionary.WordValidationError;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryScreenKt$AddWordDialog$1$1$1$1", m19201f = "DictionaryScreen.kt", m19202l = {385, 392, 394}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryScreenKt$AddWordDialog$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ Function2 f14067A;

    /* renamed from: B */
    public final /* synthetic */ uy3 f14068B;

    /* renamed from: L */
    public final /* synthetic */ uy3 f14069L;

    /* renamed from: M */
    public final /* synthetic */ uy3 f14070M;

    /* renamed from: N */
    public final /* synthetic */ uy3 f14071N;

    /* renamed from: d */
    public int f14072d;

    /* renamed from: e */
    public final /* synthetic */ u52 f14073e;

    /* renamed from: i */
    public final /* synthetic */ DictionaryWordEntity f14074i;

    /* renamed from: v */
    public final /* synthetic */ boolean f14075v;

    /* renamed from: w */
    public final /* synthetic */ u52 f14076w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryScreenKt$AddWordDialog$1$1$1$1(u52 u52Var, DictionaryWordEntity dictionaryWordEntity, boolean z, u52 u52Var2, Function2 function2, uy3 uy3Var, uy3 uy3Var2, uy3 uy3Var3, uy3 uy3Var4, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14073e = u52Var;
        this.f14074i = dictionaryWordEntity;
        this.f14075v = z;
        this.f14076w = u52Var2;
        this.f14067A = function2;
        this.f14068B = uy3Var;
        this.f14069L = uy3Var2;
        this.f14070M = uy3Var3;
        this.f14071N = uy3Var4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DictionaryScreenKt$AddWordDialog$1$1$1$1(this.f14073e, this.f14074i, this.f14075v, this.f14076w, this.f14067A, this.f14068B, this.f14069L, this.f14070M, this.f14071N, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DictionaryScreenKt$AddWordDialog$1$1$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r12 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        if (r12 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0043, code lost:
    
        if (r12 == r0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x008e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String AddWordDialog$lambda$1;
        String AddWordDialog$lambda$12;
        String AddWordDialog$lambda$13;
        boolean booleanValue;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14072d;
        uy3 uy3Var = this.f14071N;
        DictionaryWordEntity dictionaryWordEntity = this.f14074i;
        uy3 uy3Var2 = this.f14068B;
        uy3 uy3Var3 = this.f14069L;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            DictionaryScreenKt.AddWordDialog$lambda$8(uy3Var2, true);
            AddWordDialog$lambda$1 = DictionaryScreenKt.AddWordDialog$lambda$1(uy3Var3);
            String id = dictionaryWordEntity != null ? dictionaryWordEntity.getId() : null;
            this.f14072d = 1;
            obj = this.f14073e.invoke(AddWordDialog$lambda$1, id, this);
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
                    DictionaryScreenKt.AddWordDialog$lambda$11(uy3Var, false);
                }
                return Unit.f27308a;
            }
            AbstractC3244b.m14748b(obj);
        }
        WordValidationError wordValidationError = (WordValidationError) obj;
        DictionaryScreenKt.AddWordDialog$lambda$8(uy3Var2, false);
        if (wordValidationError != null) {
            this.f14070M.setValue(wordValidationError);
            return Unit.f27308a;
        }
        DictionaryScreenKt.AddWordDialog$lambda$11(uy3Var, true);
        if (this.f14075v) {
            dictionaryWordEntity.getClass();
            String id2 = dictionaryWordEntity.getId();
            AddWordDialog$lambda$13 = DictionaryScreenKt.AddWordDialog$lambda$1(uy3Var3);
            this.f14072d = 2;
            obj = this.f14076w.invoke(id2, AddWordDialog$lambda$13, this);
        } else {
            AddWordDialog$lambda$12 = DictionaryScreenKt.AddWordDialog$lambda$1(uy3Var3);
            this.f14072d = 3;
            obj = this.f14067A.invoke(AddWordDialog$lambda$12, this);
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryScreenKt$DictionaryScreen$1$1.java =====
package com.wispr.p010ui.dictionary;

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
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryScreenKt$DictionaryScreen$1$1", m19201f = "DictionaryScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryScreenKt$DictionaryScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ DictionaryViewModel f14077d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryScreenKt$DictionaryScreen$1$1(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
        super(2, nv0Var);
        this.f14077d = dictionaryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DictionaryScreenKt$DictionaryScreen$1$1(nv0Var, this.f14077d);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DictionaryScreenKt$DictionaryScreen$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14077d.syncDictionary();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryScreenKt$DictionaryScreen$2$1$1$emit$1.java =====
package com.wispr.p010ui.dictionary;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryScreenKt$DictionaryScreen$2$1$1", m19201f = "DictionaryScreen.kt", m19202l = {124}, m19203m = "emit", m19204v = 2)
/* loaded from: classes3.dex */
final class DictionaryScreenKt$DictionaryScreen$2$1$1$emit$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f14084d;

    /* renamed from: e */
    public final /* synthetic */ C2021a f14085e;

    /* renamed from: i */
    public int f14086i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryScreenKt$DictionaryScreen$2$1$1$emit$1(C2021a c2021a, nv0 nv0Var) {
        super(nv0Var);
        this.f14085e = c2021a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14084d = obj;
        this.f14086i |= Integer.MIN_VALUE;
        return this.f14085e.emit(null, this);
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryScreenKt$DictionaryScreen$2$1.java =====
package com.wispr.p010ui.dictionary;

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
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryScreenKt$DictionaryScreen$2$1", m19201f = "DictionaryScreen.kt", m19202l = {118}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryScreenKt$DictionaryScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ C0253g0 f14078A;

    /* renamed from: d */
    public int f14079d;

    /* renamed from: e */
    public final /* synthetic */ DictionaryViewModel f14080e;

    /* renamed from: i */
    public final /* synthetic */ String f14081i;

    /* renamed from: v */
    public final /* synthetic */ String f14082v;

    /* renamed from: w */
    public final /* synthetic */ String f14083w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryScreenKt$DictionaryScreen$2$1(DictionaryViewModel dictionaryViewModel, String str, String str2, String str3, C0253g0 c0253g0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14080e = dictionaryViewModel;
        this.f14081i = str;
        this.f14082v = str2;
        this.f14083w = str3;
        this.f14078A = c0253g0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DictionaryScreenKt$DictionaryScreen$2$1(this.f14080e, this.f14081i, this.f14082v, this.f14083w, this.f14078A, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((DictionaryScreenKt$DictionaryScreen$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14079d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<DictionaryError> error = this.f14080e.getError();
            C2021a c2021a = new C2021a();
            c2021a.f14140d = this.f14081i;
            c2021a.f14141e = this.f14082v;
            c2021a.f14142i = this.f14083w;
            c2021a.f14143v = this.f14078A;
            VarHandle.storeStoreFence();
            this.f14079d = 1;
            if (error.collect(c2021a, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryScreenKt$DictionaryScreen$3$1.java =====
package com.wispr.p010ui.dictionary;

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
import p000.nc1;
import p000.nv0;
import p000.oc1;
import p000.q66;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryScreenKt$DictionaryScreen$3$1", m19201f = "DictionaryScreen.kt", m19202l = {132}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryScreenKt$DictionaryScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14087d;

    /* renamed from: e */
    public final /* synthetic */ q66 f14088e;

    /* renamed from: i */
    public final /* synthetic */ DictionaryViewModel f14089i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryScreenKt$DictionaryScreen$3$1(q66 q66Var, DictionaryViewModel dictionaryViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14088e = q66Var;
        this.f14089i = dictionaryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DictionaryScreenKt$DictionaryScreen$3$1(this.f14088e, this.f14089i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DictionaryScreenKt$DictionaryScreen$3$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14087d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            nc1 nc1Var = new nc1(0);
            nc1Var.f32206e = this.f14088e;
            VarHandle.storeStoreFence();
            Flow m15467j = FlowKt.m15467j(AbstractC0302h.m990l(nc1Var));
            oc1 oc1Var = new oc1(0);
            oc1Var.f33256e = this.f14089i;
            VarHandle.storeStoreFence();
            this.f14087d = 1;
            if (((FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1) m15467j).collect(oc1Var, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryScreenKt$DictionaryScreen$6$3$1.java =====
package com.wispr.p010ui.dictionary;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "word", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryScreenKt$DictionaryScreen$6$3$1", m19201f = "DictionaryScreen.kt", m19202l = {249}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryScreenKt$DictionaryScreen$6$3$1 extends SuspendLambda implements Function2<String, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    public int f14090d;

    /* renamed from: e */
    public /* synthetic */ Object f14091e;

    /* renamed from: i */
    public final /* synthetic */ DictionaryViewModel f14092i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryScreenKt$DictionaryScreen$6$3$1(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
        super(2, nv0Var);
        this.f14092i = dictionaryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        DictionaryScreenKt$DictionaryScreen$6$3$1 dictionaryScreenKt$DictionaryScreen$6$3$1 = new DictionaryScreenKt$DictionaryScreen$6$3$1(nv0Var, this.f14092i);
        dictionaryScreenKt$DictionaryScreen$6$3$1.f14091e = obj;
        return dictionaryScreenKt$DictionaryScreen$6$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DictionaryScreenKt$DictionaryScreen$6$3$1) create((String) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.f14091e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14090d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.f14091e = null;
        this.f14090d = 1;
        Object addWord = this.f14092i.addWord(str, this);
        return addWord == coroutineSingletons ? coroutineSingletons : addWord;
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryScreenKt$DictionaryScreen$6$4$1.java =====
package com.wispr.p010ui.dictionary;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", DiagnosticsEntry.ID_KEY, "", "word"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryScreenKt$DictionaryScreen$6$4$1", m19201f = "DictionaryScreen.kt", m19202l = {250}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryScreenKt$DictionaryScreen$6$4$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public int f14093d;

    /* renamed from: e */
    public /* synthetic */ String f14094e;

    /* renamed from: i */
    public /* synthetic */ String f14095i;

    /* renamed from: v */
    public final /* synthetic */ DictionaryViewModel f14096v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryScreenKt$DictionaryScreen$6$4$1(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
        super(3, nv0Var);
        this.f14096v = dictionaryViewModel;
    }

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DictionaryScreenKt$DictionaryScreen$6$4$1 dictionaryScreenKt$DictionaryScreen$6$4$1 = new DictionaryScreenKt$DictionaryScreen$6$4$1((nv0) obj3, this.f14096v);
        dictionaryScreenKt$DictionaryScreen$6$4$1.f14094e = (String) obj;
        dictionaryScreenKt$DictionaryScreen$6$4$1.f14095i = (String) obj2;
        return dictionaryScreenKt$DictionaryScreen$6$4$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = this.f14094e;
        String str2 = this.f14095i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14093d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.f14094e = null;
        this.f14095i = null;
        this.f14093d = 1;
        Object updateWord = this.f14096v.updateWord(str, str2, this);
        return updateWord == coroutineSingletons ? coroutineSingletons : updateWord;
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryScreenKt$DictionaryScreen$6$5$1.java =====
package com.wispr.p010ui.dictionary;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/dictionary/WordValidationError;", "word", "", "editId"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryScreenKt$DictionaryScreen$6$5$1", m19201f = "DictionaryScreen.kt", m19202l = {251}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryScreenKt$DictionaryScreen$6$5$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public int f14097d;

    /* renamed from: e */
    public /* synthetic */ String f14098e;

    /* renamed from: i */
    public /* synthetic */ String f14099i;

    /* renamed from: v */
    public final /* synthetic */ DictionaryViewModel f14100v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryScreenKt$DictionaryScreen$6$5$1(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
        super(3, nv0Var);
        this.f14100v = dictionaryViewModel;
    }

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DictionaryScreenKt$DictionaryScreen$6$5$1 dictionaryScreenKt$DictionaryScreen$6$5$1 = new DictionaryScreenKt$DictionaryScreen$6$5$1((nv0) obj3, this.f14100v);
        dictionaryScreenKt$DictionaryScreen$6$5$1.f14098e = (String) obj;
        dictionaryScreenKt$DictionaryScreen$6$5$1.f14099i = (String) obj2;
        return dictionaryScreenKt$DictionaryScreen$6$5$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = this.f14098e;
        String str2 = this.f14099i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14097d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.f14098e = null;
        this.f14099i = null;
        this.f14097d = 1;
        Object validateWord = this.f14100v.validateWord(str, str2, this);
        return validateWord == coroutineSingletons ? coroutineSingletons : validateWord;
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryScreenKt.java =====
package com.wispr.p010ui.dictionary;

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
import com.wispr.data.dictionary.DictionaryFilter;
import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.data.dictionary.WordValidationError;
import com.wispr.data.privacy.AudioSharingTelemetry;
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
import com.wispr.p010ui.dictionary.DictionaryScreenState;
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
import p000.AbstractC3839wo;
import p000.C2441hg;
import p000.C3220k2;
import p000.C3224k6;
import p000.C3385l5;
import p000.C3443mq;
import p000.C3460n5;
import p000.C3461n6;
import p000.C3500o6;
import p000.C3581q4;
import p000.C3763uo;
import p000.C3856x4;
import p000.av3;
import p000.c86;
import p000.cd4;
import p000.e95;
import p000.ec1;
import p000.ec4;
import p000.ek5;
import p000.f35;
import p000.f95;
import p000.fc1;
import p000.g26;
import p000.gc1;
import p000.gd4;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.hc1;
import p000.i13;
import p000.ib2;
import p000.ic1;
import p000.ig4;
import p000.ja3;
import p000.jc1;
import p000.kc1;
import p000.lc1;
import p000.ls2;
import p000.m46;
import p000.m95;
import p000.mc1;
import p000.mp6;
import p000.n95;
import p000.nf4;
import p000.np3;
import p000.nv0;
import p000.nx3;
import p000.o95;
import p000.ol0;
import p000.q66;
import p000.qa3;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qy0;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.u52;
import p000.uh3;
import p000.uy0;
import p000.uy3;
import p000.v52;
import p000.v63;
import p000.vb4;
import p000.vo0;
import p000.vw0;
import p000.w31;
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

@Metadata(m14735d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\f\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a£\u0001\u0010 \u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00142\"\u0010\u001b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00162(\u0010\u001d\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001c2,\u0010\u001f\u001a(\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001cH\u0003¢\u0006\u0004\b \u0010!\u001a\u000f\u0010\"\u001a\u00020\bH\u0003¢\u0006\u0004\b\"\u0010\u0012\u001a\u000f\u0010#\u001a\u00020\bH\u0003¢\u0006\u0004\b#\u0010\u0012\u001a\u000f\u0010$\u001a\u00020\bH\u0003¢\u0006\u0004\b$\u0010\u0012\u001a\u000f\u0010%\u001a\u00020\bH\u0003¢\u0006\u0004\b%\u0010\u0012¨\u00064²\u0006\f\u0010'\u001a\u00020&8\nX\u008a\u0084\u0002²\u0006\u0012\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0(8\nX\u008a\u0084\u0002²\u0006\f\u0010*\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u00020\u00178\nX\u008a\u0084\u0002²\u0006\f\u0010,\u001a\u00020\u00198\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00000(8\nX\u008a\u0084\u0002²\u0006\u000e\u0010.\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010/\u001a\u00020\u00198\nX\u008a\u0084\u0002²\u0006\u000e\u00100\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00101\u001a\u0004\u0018\u00010\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00102\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00103\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lcom/wispr/data/dictionary/DictionaryFilter;", "", "labelRes", "(Lcom/wispr/data/dictionary/DictionaryFilter;)I", "Lav3;", "modifier", "Lcom/wispr/ui/dictionary/DictionaryViewModel;", "viewModel", "", "DictionaryScreen", "(Lav3;Lcom/wispr/ui/dictionary/DictionaryViewModel;Lyo0;II)V", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "word", "Lek5;", "shape", "DictionaryWordItem", "(Lcom/wispr/data/dictionary/DictionaryWordEntity;Lek5;Lav3;Lyo0;II)V", "DictionaryLoadingState", "(Lyo0;I)V", "editingWord", "Lkotlin/Function0;", "onDismiss", "Lkotlin/Function2;", "", "Lnv0;", "", "", "onAdd", "Lkotlin/Function3;", "onUpdate", "Lcom/wispr/data/dictionary/WordValidationError;", "onValidate", "AddWordDialog", "(Lcom/wispr/data/dictionary/DictionaryWordEntity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lu52;Lu52;Lyo0;I)V", "DictionaryEmptyStatePreview", "DictionaryNoResultsStatePreview", "DictionaryErrorStatePreview", "DictionaryLoadingStatePreview", "Lcom/wispr/ui/dictionary/DictionaryScreenState;", "screenState", "", "words", "selectedFilter", "searchQuery", "showAddDialog", "availableFilters", "pendingDeleteWord", "filterTransitioning", AudioSharingTelemetry.Content.TEXT, "validationError", "isValidating", "isSaving", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DictionaryScreenKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DictionaryFilter.values().length];
            try {
                iArr[DictionaryFilter.All.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DictionaryFilter.Personal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DictionaryFilter.SharedWithTeam.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[WordValidationError.values().length];
            try {
                iArr2[WordValidationError.Empty.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[WordValidationError.TooLong.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[WordValidationError.AlreadyExists.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[WordValidationError.ExistsAsSnippet.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final void AddWordDialog(DictionaryWordEntity dictionaryWordEntity, Function0<Unit> function0, Function2<? super String, ? super nv0<? super Boolean>, ? extends Object> function2, u52 u52Var, u52 u52Var2, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        int i3;
        String str;
        int i4;
        String str2;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1794063285);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11836h(dictionaryWordEntity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? gp0Var2.m11832f(function2) : gp0Var2.m11836h(function2) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? gp0Var2.m11832f(u52Var) : gp0Var2.m11836h(u52Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? gp0Var2.m11832f(u52Var2) : gp0Var2.m11836h(u52Var2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if (gp0Var2.m11817V(i2 & 1, (i2 & 9363) != 9362)) {
            OwnAppBubblePolicyKt.AllowOwnAppBubble(gp0Var2, 0);
            boolean m11832f = gp0Var2.m11832f(dictionaryWordEntity);
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11832f || m11815Q == tf6Var) {
                if (dictionaryWordEntity == null || (str = dictionaryWordEntity.getWord()) == null) {
                    str = "";
                }
                m11815Q = AbstractC0302h.m985g(str);
                gp0Var2.m11851o0(m11815Q);
            }
            uy3 uy3Var = (uy3) m11815Q;
            Object m11815Q2 = gp0Var2.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = AbstractC0302h.m985g(null);
                gp0Var2.m11851o0(m11815Q2);
            }
            uy3 uy3Var2 = (uy3) m11815Q2;
            Object m11815Q3 = gp0Var2.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var2.m11851o0(m11815Q3);
            }
            uy3 uy3Var3 = (uy3) m11815Q3;
            Object m11815Q4 = gp0Var2.m11815Q();
            if (m11815Q4 == tf6Var) {
                m11815Q4 = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var2.m11851o0(m11815Q4);
            }
            uy3 uy3Var4 = (uy3) m11815Q4;
            boolean z = dictionaryWordEntity != null;
            Object m11815Q5 = gp0Var2.m11815Q();
            if (m11815Q5 == tf6Var) {
                m11815Q5 = tj1.m19495i(EmptyCoroutineContext.f27357d, gp0Var2);
                gp0Var2.m11851o0(m11815Q5);
            }
            CoroutineScope coroutineScope = (CoroutineScope) m11815Q5;
            WordValidationError AddWordDialog$lambda$4 = AddWordDialog$lambda$4(uy3Var2);
            int i5 = AddWordDialog$lambda$4 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[AddWordDialog$lambda$4.ordinal()];
            if (i5 == -1) {
                i4 = 0;
                gp0Var2.m11831e0(367384328);
                gp0Var2.m11854q(false);
                str2 = null;
            } else if (i5 == 1) {
                i4 = 0;
                gp0Var2.m11831e0(1812954473);
                str2 = xe4.m20884w(gp0Var2, C1966R.string.dictionary_validation_empty);
                gp0Var2.m11854q(false);
            } else if (i5 == 2) {
                i4 = 0;
                gp0Var2.m11831e0(1812957420);
                str2 = xe4.m20884w(gp0Var2, C1966R.string.dictionary_validation_too_long);
                gp0Var2.m11854q(false);
            } else if (i5 == 3) {
                i4 = 0;
                gp0Var2.m11831e0(1812960650);
                str2 = xe4.m20884w(gp0Var2, C1966R.string.dictionary_validation_exists);
                gp0Var2.m11854q(false);
            } else {
                if (i5 != 4) {
                    throw xp5.m20986r(1812952884, gp0Var2, false);
                }
                gp0Var2.m11831e0(1812963893);
                str2 = xe4.m20884w(gp0Var2, C1966R.string.dictionary_validation_exists_as_snippet);
                i4 = 0;
                gp0Var2.m11854q(false);
            }
            long j = wk0.f41513f;
            e95 m10457b = f95.m10457b(DpSize.INSTANCE.m22712getMediumD9Ej5fM());
            ec1 ec1Var = new ec1(i4);
            ec1Var.f16878i = coroutineScope;
            ec1Var.f16879v = u52Var2;
            ec1Var.f16870A = uy3Var;
            ec1Var.f16874N = dictionaryWordEntity;
            boolean z2 = z;
            ec1Var.f16877e = z2;
            ec1Var.f16880w = u52Var;
            ec1Var.f16875O = function2;
            ec1Var.f16871B = uy3Var3;
            ec1Var.f16872L = uy3Var2;
            ec1Var.f16873M = uy3Var4;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(856839277, ec1Var, gp0Var2);
            C3856x4 c3856x4 = new C3856x4(2);
            c3856x4.f42049e = function0;
            VarHandle.storeStoreFence();
            C0303a m12497E2 = i13.m12497E(1462614059, c3856x4, gp0Var2);
            fc1 fc1Var = new fc1(0);
            fc1Var.f17958e = z2;
            VarHandle.storeStoreFence();
            C0303a m12497E3 = i13.m12497E(2068388841, fc1Var, gp0Var2);
            C2441hg c2441hg = new C2441hg(3);
            c2441hg.f20535e = str2;
            c2441hg.f20537v = uy3Var;
            c2441hg.f20536i = uy3Var2;
            VarHandle.storeStoreFence();
            gp0Var = gp0Var2;
            i3 = 2;
            nx3.m17245a(function0, m12497E, null, m12497E2, null, m12497E3, i13.m12497E(-1923691064, c2441hg, gp0Var2), m10457b, j, 0L, 0L, 0L, null, gp0Var, ((i2 >> 3) & 14) | 102435888, 15892);
        } else {
            gp0Var = gp0Var2;
            i3 = 2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3443mq c3443mq = new C3443mq(i3);
            c3443mq.f31449i = dictionaryWordEntity;
            c3443mq.f31450v = function0;
            c3443mq.f31451w = function2;
            c3443mq.f31445A = u52Var;
            c3443mq.f31446B = u52Var2;
            c3443mq.f31448e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3443mq;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddWordDialog$lambda$1(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }

    private static final boolean AddWordDialog$lambda$10(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddWordDialog$lambda$11(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003d, code lost:
    
        if (r0 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AddWordDialog$lambda$12(CoroutineScope coroutineScope, u52 u52Var, uy3 uy3Var, DictionaryWordEntity dictionaryWordEntity, boolean z, u52 u52Var2, Function2 function2, uy3 uy3Var2, uy3 uy3Var3, uy3 uy3Var4, yo0 yo0Var, int i) {
        Object obj;
        boolean z2 = false;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            boolean m11836h = gp0Var.m11836h(coroutineScope) | gp0Var.m11836h(u52Var) | gp0Var.m11832f(uy3Var) | gp0Var.m11836h(dictionaryWordEntity) | gp0Var.m11834g(z) | gp0Var.m11836h(u52Var2) | gp0Var.m11836h(function2);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            hc1 hc1Var = new hc1();
            hc1Var.f20396d = coroutineScope;
            hc1Var.f20397e = u52Var;
            hc1Var.f20398i = dictionaryWordEntity;
            hc1Var.f20399v = z;
            hc1Var.f20400w = u52Var2;
            hc1Var.f20391A = function2;
            hc1Var.f20392B = uy3Var2;
            hc1Var.f20393L = uy3Var;
            hc1Var.f20394M = uy3Var3;
            hc1Var.f20395N = uy3Var4;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(hc1Var);
            obj = hc1Var;
            Function0 function0 = (Function0) obj;
            if (!StringsKt.m15169N(AddWordDialog$lambda$1(uy3Var)) && !AddWordDialog$lambda$7(uy3Var2) && !AddWordDialog$lambda$10(uy3Var4)) {
                z2 = true;
            }
            ic1 ic1Var = new ic1();
            ic1Var.f21436d = z;
            ic1Var.f21437e = uy3Var;
            ic1Var.f21438i = uy3Var2;
            ic1Var.f21439v = uy3Var4;
            VarHandle.storeStoreFence();
            AbstractC0242b.m855i(function0, null, z2, null, null, null, i13.m12497E(155007824, ic1Var, gp0Var), gp0Var, WordLimitSheetLaunch.FLAGS, 506);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddWordDialog$lambda$12$0$0(CoroutineScope coroutineScope, u52 u52Var, DictionaryWordEntity dictionaryWordEntity, boolean z, u52 u52Var2, Function2 function2, uy3 uy3Var, uy3 uy3Var2, uy3 uy3Var3, uy3 uy3Var4) {
        BuildersKt.m15240d(coroutineScope, null, null, new DictionaryScreenKt$AddWordDialog$1$1$1$1(u52Var, dictionaryWordEntity, z, u52Var2, function2, uy3Var, uy3Var2, uy3Var3, uy3Var4, null), 3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddWordDialog$lambda$12$1(boolean z, uy3 uy3Var, uy3 uy3Var2, uy3 uy3Var3, o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(xe4.m20884w(gp0Var, z ? C1966R.string.dictionary_save : C1966R.string.dictionary_add), null, (StringsKt.m15169N(AddWordDialog$lambda$1(uy3Var)) || AddWordDialog$lambda$7(uy3Var2) || AddWordDialog$lambda$10(uy3Var3)) ? ColorKt.getNeutral500() : ColorKt.getPrimary800(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddWordDialog$lambda$13(Function0 function0, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AbstractC0242b.m855i(function0, null, false, null, null, null, ComposableSingletons$DictionaryScreenKt.INSTANCE.getLambda$760782606$ui(), gp0Var, WordLimitSheetLaunch.FLAGS, 510);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddWordDialog$lambda$14(boolean z, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(xe4.m20884w(gp0Var, z ? C1966R.string.dictionary_edit_word : C1966R.string.dictionary_add_word), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getTranscriptBodyStyle(), ColorKt.getNeutral900(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a4, code lost:
    
        if (r7 == p000.xo0.f42596a) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AddWordDialog$lambda$15(String str, uy3 uy3Var, uy3 uy3Var2, yo0 yo0Var, int i) {
        C0303a m12497E;
        Object obj;
        int i2 = 0;
        int i3 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            String AddWordDialog$lambda$1 = AddWordDialog$lambda$1(uy3Var);
            boolean z = AddWordDialog$lambda$4(uy3Var2) != null;
            if (str == null) {
                gp0Var.m11831e0(-931435433);
                gp0Var.m11854q(false);
                m12497E = null;
            } else {
                gp0Var.m11831e0(-931435432);
                C3581q4 c3581q4 = new C3581q4(i3);
                c3581q4.f35182e = str;
                VarHandle.storeStoreFence();
                m12497E = i13.m12497E(-1531686341, c3581q4, gp0Var);
                gp0Var.m11854q(false);
            }
            long j = wk0.f41519l;
            m46 m910f = C0287v.m910f(0L, 0L, 0L, j, j, 0L, ColorKt.getPrimary800(), ColorKt.getDeleteActionColor(), null, ColorKt.getPrimary800(), ColorKt.getNeutral300(), 0L, ColorKt.getDeleteActionColor(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var, 2147460303, 4095);
            av3 m626e = AbstractC0119b.m626e(xu3.f42743d, 1.0f);
            boolean m11832f = gp0Var.m11832f(uy3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            jc1 jc1Var = new jc1(i2);
            jc1Var.f25657e = uy3Var;
            jc1Var.f25658i = uy3Var2;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(jc1Var);
            obj = jc1Var;
            ig4.m12659c(AddWordDialog$lambda$1, (Function1) obj, m626e, false, null, ComposableSingletons$DictionaryScreenKt.INSTANCE.getLambda$432946733$ui(), m12497E, z, null, null, null, true, 0, 0, null, m910f, gp0Var, 12583296, 12582912, 4050808);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddWordDialog$lambda$15$0$0(String str, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(str, null, ColorKt.getDeleteActionColor(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddWordDialog$lambda$15$1$0(uy3 uy3Var, uy3 uy3Var2, String str) {
        str.getClass();
        uy3Var.setValue(str);
        uy3Var2.setValue(null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddWordDialog$lambda$16(DictionaryWordEntity dictionaryWordEntity, Function0 function0, Function2 function2, u52 u52Var, u52 u52Var2, int i, yo0 yo0Var, int i2) {
        AddWordDialog(dictionaryWordEntity, function0, function2, u52Var, u52Var2, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final WordValidationError AddWordDialog$lambda$4(uy3 uy3Var) {
        return (WordValidationError) uy3Var.getValue();
    }

    private static final boolean AddWordDialog$lambda$7(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddWordDialog$lambda$8(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final void DictionaryEmptyStatePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1405508538);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ListScreenComponentsKt.CenteredMessage("Add words to your dictionary\nto improve dictation accuracy", gp0Var, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(8);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryEmptyStatePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DictionaryEmptyStatePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DictionaryErrorStatePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1882978091);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new qy0(18);
                gp0Var.m11851o0(m11815Q);
            }
            ListScreenComponentsKt.ListErrorState("Failed to load dictionary", (Function0) m11815Q, "Retry", gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(7);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryErrorStatePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        DictionaryErrorStatePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DictionaryLoadingState(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1516625549);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ListScreenComponentsKt.ShimmerLoadingState(0, ComposableSingletons$DictionaryScreenKt.INSTANCE.getLambda$326074101$ui(), gp0Var, 48, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(9);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryLoadingState$lambda$0(int i, yo0 yo0Var, int i2) {
        DictionaryLoadingState(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DictionaryLoadingStatePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2041291657);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DictionaryLoadingState(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(10);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryLoadingStatePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DictionaryLoadingStatePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DictionaryNoResultsStatePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-476926050);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ListScreenComponentsKt.CenteredMessage("No results found", gp0Var, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(11);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryNoResultsStatePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DictionaryNoResultsStatePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0195 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DictionaryScreen(av3 av3Var, DictionaryViewModel dictionaryViewModel, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        int i4;
        DictionaryViewModel dictionaryViewModel2;
        av3 av3Var3;
        DictionaryViewModel dictionaryViewModel3;
        uy3 uy3Var;
        boolean z;
        Object m11815Q;
        DictionaryViewModel dictionaryViewModel4;
        boolean z2;
        boolean m11832f;
        Object m11815Q2;
        DictionaryViewModel dictionaryViewModel5;
        C0253g0 c0253g0;
        boolean m11832f2;
        Object m11815Q3;
        int i5;
        DictionaryViewModel dictionaryViewModel6 = dictionaryViewModel;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(209358191);
        int i6 = i2 & 1;
        if (i6 != 0) {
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
                if ((i & 64) == 0 ? gp0Var.m11832f(dictionaryViewModel6) : gp0Var.m11836h(dictionaryViewModel6)) {
                    i5 = 32;
                    i3 |= i5;
                }
            }
            i5 = 16;
            i3 |= i5;
        }
        int i7 = i3;
        if (gp0Var.m11817V(i7 & 1, (i7 & 19) != 18)) {
            gp0Var.m11823a0();
            if ((i & 1) == 0 || gp0Var.m11801C()) {
                av3 av3Var4 = i6 != 0 ? xu3.f42743d : av3Var2;
                if ((i2 & 2) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    } else {
                        dictionaryViewModel6 = (DictionaryViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(DictionaryViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var);
                        i7 &= -113;
                    }
                }
                dictionaryViewModel3 = dictionaryViewModel6;
                av3Var3 = av3Var4;
            } else {
                gp0Var.m11820Y();
                if ((i2 & 2) != 0) {
                    i7 &= -113;
                }
                dictionaryViewModel3 = dictionaryViewModel6;
                av3Var3 = av3Var2;
            }
            gp0Var.m11856r();
            uy3 m1665b = AbstractC0498a.m1665b(dictionaryViewModel3.getScreenState(), gp0Var, 0);
            uy3 m1665b2 = AbstractC0498a.m1665b(dictionaryViewModel3.getWords(), gp0Var, 0);
            uy3 m1665b3 = AbstractC0498a.m1665b(dictionaryViewModel3.getSelectedFilter(), gp0Var, 0);
            uy3 m1665b4 = AbstractC0498a.m1665b(dictionaryViewModel3.getSearchQuery(), gp0Var, 0);
            uy3 m1665b5 = AbstractC0498a.m1665b(dictionaryViewModel3.getShowAddDialog(), gp0Var, 0);
            uy3 m1665b6 = AbstractC0498a.m1665b(dictionaryViewModel3.getEditingWord(), gp0Var, 0);
            uy3 m1665b7 = AbstractC0498a.m1665b(dictionaryViewModel3.getAvailableFilters(), gp0Var, 0);
            uy3 m1665b8 = AbstractC0498a.m1665b(dictionaryViewModel3.getPendingDeleteWord(), gp0Var, 0);
            uy3 m1665b9 = AbstractC0498a.m1665b(dictionaryViewModel3.getFilterTransitioning(), gp0Var, 0);
            Object m11815Q4 = gp0Var.m11815Q();
            int i8 = i7;
            Object obj = xo0.f42596a;
            if (m11815Q4 == obj) {
                m11815Q4 = new C0253g0();
                gp0Var.m11851o0(m11815Q4);
            }
            C0253g0 c0253g02 = (C0253g0) m11815Q4;
            q66 m20011E = vb4.m20011E(null, gp0Var, 0, 3);
            Unit unit = Unit.f27308a;
            int i9 = (i8 & 112) ^ 48;
            if (i9 <= 32 || !gp0Var.m11836h(dictionaryViewModel3)) {
                uy3Var = m1665b6;
                if ((i8 & 48) != 32) {
                    z = false;
                    m11815Q = gp0Var.m11815Q();
                    if (!z || m11815Q == obj) {
                        m11815Q = new DictionaryScreenKt$DictionaryScreen$1$1(null, dictionaryViewModel3);
                        gp0Var.m11851o0(m11815Q);
                    }
                    tj1.m19490d(gp0Var, unit, (Function2) m11815Q);
                    String m20884w = xe4.m20884w(gp0Var, C1966R.string.dictionary_add_word_failed);
                    String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.dictionary_update_word_failed);
                    String m20884w3 = xe4.m20884w(gp0Var, C1966R.string.dictionary_delete_word_failed);
                    if (i9 > 32 || !gp0Var.m11836h(dictionaryViewModel3)) {
                        dictionaryViewModel4 = dictionaryViewModel3;
                        if ((i8 & 48) != 32) {
                            z2 = false;
                            m11832f = z2 | gp0Var.m11832f(m20884w) | gp0Var.m11832f(m20884w2) | gp0Var.m11832f(m20884w3);
                            m11815Q2 = gp0Var.m11815Q();
                            if (!m11832f || m11815Q2 == obj) {
                                m11815Q2 = new DictionaryScreenKt$DictionaryScreen$2$1(dictionaryViewModel4, m20884w, m20884w2, m20884w3, c0253g02, null);
                                dictionaryViewModel5 = dictionaryViewModel4;
                                c0253g0 = c0253g02;
                                gp0Var.m11851o0(m11815Q2);
                            } else {
                                dictionaryViewModel5 = dictionaryViewModel4;
                                c0253g0 = c0253g02;
                            }
                            tj1.m19490d(gp0Var, unit, (Function2) m11815Q2);
                            m11832f2 = gp0Var.m11832f(m20011E) | ((i9 <= 32 && gp0Var.m11836h(dictionaryViewModel5)) || (i8 & 48) == 32);
                            m11815Q3 = gp0Var.m11815Q();
                            if (!m11832f2 || m11815Q3 == obj) {
                                m11815Q3 = new DictionaryScreenKt$DictionaryScreen$3$1(m20011E, dictionaryViewModel5, null);
                                gp0Var.m11851o0(m11815Q3);
                            }
                            tj1.m19490d(gp0Var, m20011E, (Function2) m11815Q3);
                            av3 m17272q = nx3.m17272q(av3Var3.then(AbstractC0119b.f2069c), ColorKt.getNeutral100(), np3.f32564O);
                            long neutral100 = ColorKt.getNeutral100();
                            zv1 zv1Var = new zv1(0);
                            C3461n6 c3461n6 = new C3461n6(1);
                            c3461n6.f31934e = c0253g0;
                            VarHandle.storeStoreFence();
                            C0303a m12497E = i13.m12497E(-741124427, c3461n6, gp0Var);
                            C3224k6 c3224k6 = new C3224k6(15);
                            c3224k6.f26696e = dictionaryViewModel5;
                            c3224k6.f26697i = m1665b;
                            VarHandle.storeStoreFence();
                            C0303a m12497E2 = i13.m12497E(-310207626, c3224k6, gp0Var);
                            C3500o6 c3500o6 = new C3500o6(1);
                            c3500o6.f33039e = dictionaryViewModel5;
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
                            dictionaryViewModel2 = dictionaryViewModel5;
                            i4 = 4;
                            ec4.m9965a(m17272q, null, null, m12497E, m12497E2, 2, neutral100, 0L, zv1Var, i13.m12497E(-17115586, c3500o6, gp0Var), gp0Var, 805334016, 134);
                        }
                    } else {
                        dictionaryViewModel4 = dictionaryViewModel3;
                    }
                    z2 = true;
                    m11832f = z2 | gp0Var.m11832f(m20884w) | gp0Var.m11832f(m20884w2) | gp0Var.m11832f(m20884w3);
                    m11815Q2 = gp0Var.m11815Q();
                    if (m11832f) {
                    }
                    m11815Q2 = new DictionaryScreenKt$DictionaryScreen$2$1(dictionaryViewModel4, m20884w, m20884w2, m20884w3, c0253g02, null);
                    dictionaryViewModel5 = dictionaryViewModel4;
                    c0253g0 = c0253g02;
                    gp0Var.m11851o0(m11815Q2);
                    tj1.m19490d(gp0Var, unit, (Function2) m11815Q2);
                    m11832f2 = gp0Var.m11832f(m20011E) | ((i9 <= 32 && gp0Var.m11836h(dictionaryViewModel5)) || (i8 & 48) == 32);
                    m11815Q3 = gp0Var.m11815Q();
                    if (!m11832f2) {
                    }
                    m11815Q3 = new DictionaryScreenKt$DictionaryScreen$3$1(m20011E, dictionaryViewModel5, null);
                    gp0Var.m11851o0(m11815Q3);
                    tj1.m19490d(gp0Var, m20011E, (Function2) m11815Q3);
                    av3 m17272q2 = nx3.m17272q(av3Var3.then(AbstractC0119b.f2069c), ColorKt.getNeutral100(), np3.f32564O);
                    long neutral1002 = ColorKt.getNeutral100();
                    zv1 zv1Var2 = new zv1(0);
                    C3461n6 c3461n62 = new C3461n6(1);
                    c3461n62.f31934e = c0253g0;
                    VarHandle.storeStoreFence();
                    C0303a m12497E3 = i13.m12497E(-741124427, c3461n62, gp0Var);
                    C3224k6 c3224k62 = new C3224k6(15);
                    c3224k62.f26696e = dictionaryViewModel5;
                    c3224k62.f26697i = m1665b;
                    VarHandle.storeStoreFence();
                    C0303a m12497E22 = i13.m12497E(-310207626, c3224k62, gp0Var);
                    C3500o6 c3500o62 = new C3500o6(1);
                    c3500o62.f33039e = dictionaryViewModel5;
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
                    dictionaryViewModel2 = dictionaryViewModel5;
                    i4 = 4;
                    ec4.m9965a(m17272q2, null, null, m12497E3, m12497E22, 2, neutral1002, 0L, zv1Var2, i13.m12497E(-17115586, c3500o62, gp0Var), gp0Var, 805334016, 134);
                }
            } else {
                uy3Var = m1665b6;
            }
            z = true;
            m11815Q = gp0Var.m11815Q();
            if (!z) {
            }
            m11815Q = new DictionaryScreenKt$DictionaryScreen$1$1(null, dictionaryViewModel3);
            gp0Var.m11851o0(m11815Q);
            tj1.m19490d(gp0Var, unit, (Function2) m11815Q);
            String m20884w4 = xe4.m20884w(gp0Var, C1966R.string.dictionary_add_word_failed);
            String m20884w22 = xe4.m20884w(gp0Var, C1966R.string.dictionary_update_word_failed);
            String m20884w32 = xe4.m20884w(gp0Var, C1966R.string.dictionary_delete_word_failed);
            if (i9 > 32) {
            }
            dictionaryViewModel4 = dictionaryViewModel3;
            if ((i8 & 48) != 32) {
            }
            z2 = true;
            m11832f = z2 | gp0Var.m11832f(m20884w4) | gp0Var.m11832f(m20884w22) | gp0Var.m11832f(m20884w32);
            m11815Q2 = gp0Var.m11815Q();
            if (m11832f) {
            }
            m11815Q2 = new DictionaryScreenKt$DictionaryScreen$2$1(dictionaryViewModel4, m20884w4, m20884w22, m20884w32, c0253g02, null);
            dictionaryViewModel5 = dictionaryViewModel4;
            c0253g0 = c0253g02;
            gp0Var.m11851o0(m11815Q2);
            tj1.m19490d(gp0Var, unit, (Function2) m11815Q2);
            m11832f2 = gp0Var.m11832f(m20011E) | ((i9 <= 32 && gp0Var.m11836h(dictionaryViewModel5)) || (i8 & 48) == 32);
            m11815Q3 = gp0Var.m11815Q();
            if (!m11832f2) {
            }
            m11815Q3 = new DictionaryScreenKt$DictionaryScreen$3$1(m20011E, dictionaryViewModel5, null);
            gp0Var.m11851o0(m11815Q3);
            tj1.m19490d(gp0Var, m20011E, (Function2) m11815Q3);
            av3 m17272q22 = nx3.m17272q(av3Var3.then(AbstractC0119b.f2069c), ColorKt.getNeutral100(), np3.f32564O);
            long neutral10022 = ColorKt.getNeutral100();
            zv1 zv1Var22 = new zv1(0);
            C3461n6 c3461n622 = new C3461n6(1);
            c3461n622.f31934e = c0253g0;
            VarHandle.storeStoreFence();
            C0303a m12497E32 = i13.m12497E(-741124427, c3461n622, gp0Var);
            C3224k6 c3224k622 = new C3224k6(15);
            c3224k622.f26696e = dictionaryViewModel5;
            c3224k622.f26697i = m1665b;
            VarHandle.storeStoreFence();
            C0303a m12497E222 = i13.m12497E(-310207626, c3224k622, gp0Var);
            C3500o6 c3500o622 = new C3500o6(1);
            c3500o622.f33039e = dictionaryViewModel5;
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
            dictionaryViewModel2 = dictionaryViewModel5;
            i4 = 4;
            ec4.m9965a(m17272q22, null, null, m12497E32, m12497E222, 2, neutral10022, 0L, zv1Var22, i13.m12497E(-17115586, c3500o622, gp0Var), gp0Var, 805334016, 134);
        } else {
            i4 = 4;
            gp0Var.m11820Y();
            dictionaryViewModel2 = dictionaryViewModel6;
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3460n5 c3460n5 = new C3460n5(i4);
            c3460n5.f31914w = av3Var3;
            c3460n5.f31911e = dictionaryViewModel2;
            c3460n5.f31912i = i;
            c3460n5.f31913v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3460n5;
        }
    }

    private static final DictionaryScreenState DictionaryScreen$lambda$0(zt5 zt5Var) {
        return (DictionaryScreenState) zt5Var.getValue();
    }

    private static final List<DictionaryWordEntity> DictionaryScreen$lambda$1(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryScreen$lambda$13(C0253g0 c0253g0, yo0 yo0Var, int i) {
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
    public static final Unit DictionaryScreen$lambda$14(DictionaryViewModel dictionaryViewModel, zt5 zt5Var, yo0 yo0Var, int i) {
        Object obj;
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        } else if (DictionaryScreen$lambda$0(zt5Var) instanceof DictionaryScreenState.Content) {
            gp0Var.m11831e0(1374335733);
            av3 m18211U = qa7.m18211U(xu3.f42743d, 0.0f, 0.0f, 0.0f, DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM(), 7);
            long vast = ColorKt.getVast();
            long j = wk0.f41513f;
            e95 e95Var = f95.f17898a;
            boolean m11836h = gp0Var.m11836h(dictionaryViewModel);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            gc1 gc1Var = new gc1(i2);
            gc1Var.f19015e = dictionaryViewModel;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(gc1Var);
            obj = gc1Var;
            AbstractC0275k.m895a((Function0) obj, m18211U, e95Var, vast, j, null, ComposableSingletons$DictionaryScreenKt.INSTANCE.getLambda$581984979$ui(), gp0Var, 12607488);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(1374956012);
            gp0Var.m11854q(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryScreen$lambda$14$0$0(DictionaryViewModel dictionaryViewModel) {
        dictionaryViewModel.showAddDialog();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryScreen$lambda$15(DictionaryViewModel dictionaryViewModel, q66 q66Var, zt5 zt5Var, zt5 zt5Var2, zt5 zt5Var3, zt5 zt5Var4, zt5 zt5Var5, zt5 zt5Var6, zt5 zt5Var7, zt5 zt5Var8, zt5 zt5Var9, cd4 cd4Var, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        gp0 gp0Var2;
        String m20884w;
        gp0 gp0Var3;
        cd4Var.getClass();
        int i3 = 2;
        int i4 = 4;
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i5 = 1;
        int i6 = 0;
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
            SearchComponentsKt.SearchBox(qa7.m18208R(xu3Var, m22712getMediumD9Ej5fM, m22715getSmallD9Ej5fM), q66Var, xe4.m20884w(gp0Var4, C1966R.string.dictionary_search_hint), gp0Var4, 0, 0);
            int size = DictionaryScreen$lambda$6(zt5Var).size();
            Object obj = xo0.f42596a;
            if (size > 1) {
                gp0Var4.m11831e0(-1937932700);
                av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
                gd4 m18216b = qa7.m18216b(dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
                C3763uo m20583g = AbstractC3839wo.m20583g(dpSize.m22715getSmallD9Ej5fM());
                boolean m11832f = gp0Var4.m11832f(zt5Var) | gp0Var4.m11836h(dictionaryViewModel) | gp0Var4.m11832f(zt5Var2);
                Object m11815Q = gp0Var4.m11815Q();
                Object obj2 = m11815Q;
                if (m11832f || m11815Q == obj) {
                    C3385l5 c3385l5 = new C3385l5(11);
                    c3385l5.f29830e = zt5Var;
                    c3385l5.f29831i = dictionaryViewModel;
                    c3385l5.f29832v = zt5Var2;
                    VarHandle.storeStoreFence();
                    gp0Var4.m11851o0(c3385l5);
                    obj2 = c3385l5;
                }
                zx6.m21726d(m626e, null, m18216b, m20583g, null, null, false, null, (Function1) obj2, gp0Var4, 6);
                gp0 gp0Var5 = gp0Var4;
                gp0Var5.m11854q(false);
                gp0Var = gp0Var5;
            } else {
                gp0Var4.m11831e0(-1937142758);
                gp0Var4.m11854q(false);
                gp0Var = gp0Var4;
            }
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj3 = m11815Q2;
            if (m11815Q2 == obj) {
                lc1 lc1Var = new lc1(i6);
                lc1Var.f30096e = dictionaryViewModel;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(lc1Var);
                obj3 = lc1Var;
            }
            Function1 function1 = (Function1) obj3;
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj4 = m11815Q3;
            if (m11815Q3 == obj) {
                lc1 lc1Var2 = new lc1(i5);
                lc1Var2.f30096e = dictionaryViewModel;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(lc1Var2);
                obj4 = lc1Var2;
            }
            Function1 function12 = (Function1) obj4;
            String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.dictionary_delete);
            String m20884w3 = xe4.m20884w(gp0Var, C1966R.string.dictionary_edit);
            DictionaryScreenState DictionaryScreen$lambda$0 = DictionaryScreen$lambda$0(zt5Var3);
            Objects.checkIndex(0, 4);
            if (DictionaryScreen$lambda$0 != null) {
                int i7 = 3;
                if (DictionaryScreen$lambda$0 instanceof DictionaryScreenState.Loading) {
                    gp0Var.m11831e0(76083232);
                    DictionaryLoadingState(gp0Var, 0);
                    gp0Var.m11854q(false);
                    gp0Var3 = gp0Var;
                } else if (DictionaryScreen$lambda$0 instanceof DictionaryScreenState.Error) {
                    gp0Var.m11831e0(76085850);
                    String m20884w4 = xe4.m20884w(gp0Var, C1966R.string.dictionary_error);
                    boolean m11836h = gp0Var.m11836h(dictionaryViewModel);
                    Object m11815Q4 = gp0Var.m11815Q();
                    Object obj5 = m11815Q4;
                    if (m11836h || m11815Q4 == obj) {
                        gc1 gc1Var = new gc1(i5);
                        gc1Var.f19015e = dictionaryViewModel;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(gc1Var);
                        obj5 = gc1Var;
                    }
                    ListScreenComponentsKt.ListErrorState(m20884w4, (Function0) obj5, xe4.m20884w(gp0Var, C1966R.string.dictionary_retry), gp0Var, 0);
                    gp0Var.m11854q(false);
                    gp0Var3 = gp0Var;
                } else if (DictionaryScreen$lambda$0 instanceof DictionaryScreenState.Content) {
                    gp0Var.m11831e0(-1935976042);
                    if (DictionaryScreen$lambda$1(zt5Var4).isEmpty() && !DictionaryScreen$lambda$8(zt5Var5) && StringsKt.m15169N(DictionaryScreen$lambda$3(zt5Var6))) {
                        gp0Var.m11831e0(-1935888746);
                        if (WhenMappings.$EnumSwitchMapping$0[DictionaryScreen$lambda$2(zt5Var2).ordinal()] == 3) {
                            gp0Var.m11831e0(76103446);
                            m20884w = xe4.m20884w(gp0Var, C1966R.string.dictionary_empty_team);
                            gp0Var.m11854q(false);
                        } else {
                            gp0Var.m11831e0(76106231);
                            m20884w = xe4.m20884w(gp0Var, C1966R.string.dictionary_empty_state);
                            gp0Var.m11854q(false);
                        }
                        ListScreenComponentsKt.CenteredMessage(m20884w, gp0Var, 0);
                        gp0Var.m11854q(false);
                        gp0Var2 = gp0Var;
                    } else if (!DictionaryScreen$lambda$1(zt5Var4).isEmpty() || DictionaryScreen$lambda$8(zt5Var5) || StringsKt.m15169N(DictionaryScreen$lambda$3(zt5Var6))) {
                        gp0Var.m11831e0(-1935251727);
                        List<DictionaryWordEntity> DictionaryScreen$lambda$1 = DictionaryScreen$lambda$1(zt5Var4);
                        Object m11815Q5 = gp0Var.m11815Q();
                        if (m11815Q5 == obj) {
                            m11815Q5 = new w31(19);
                            gp0Var.m11851o0(m11815Q5);
                        }
                        gp0 gp0Var6 = gp0Var;
                        ListScreenComponentsKt.SwipeableListContent(DictionaryScreen$lambda$1, (Function1) m11815Q5, "dictionary_word", function1, function12, m20884w2, m20884w3, false, ComposableSingletons$DictionaryScreenKt.INSTANCE.m22832getLambda$722119421$ui(), gp0Var6, 100691376, 128);
                        gp0 gp0Var7 = gp0Var6;
                        gp0Var7.m11854q(false);
                        gp0Var2 = gp0Var7;
                    } else {
                        gp0Var.m11831e0(76114525);
                        ListScreenComponentsKt.CenteredMessage(xe4.m20884w(gp0Var, C1966R.string.dictionary_no_results), gp0Var, 0);
                        gp0Var.m11854q(false);
                        gp0Var2 = gp0Var;
                    }
                    gp0Var2.m11854q(false);
                    gp0Var3 = gp0Var2;
                }
                gp0Var3.m11854q(true);
                if (DictionaryScreen$lambda$4(zt5Var7)) {
                    gp0Var3.m11831e0(1214629644);
                    DictionaryWordEntity DictionaryScreen$lambda$5 = DictionaryScreen$lambda$5(zt5Var8);
                    boolean m11836h2 = gp0Var3.m11836h(dictionaryViewModel);
                    Object m11815Q6 = gp0Var3.m11815Q();
                    Object obj6 = m11815Q6;
                    if (m11836h2 || m11815Q6 == obj) {
                        gc1 gc1Var2 = new gc1(i3);
                        gc1Var2.f19015e = dictionaryViewModel;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(gc1Var2);
                        obj6 = gc1Var2;
                    }
                    Function0 function02 = (Function0) obj6;
                    boolean m11836h3 = gp0Var3.m11836h(dictionaryViewModel);
                    Object m11815Q7 = gp0Var3.m11815Q();
                    if (m11836h3 || m11815Q7 == obj) {
                        m11815Q7 = new DictionaryScreenKt$DictionaryScreen$6$3$1(null, dictionaryViewModel);
                        gp0Var3.m11851o0(m11815Q7);
                    }
                    Function2 function2 = (Function2) m11815Q7;
                    boolean m11836h4 = gp0Var3.m11836h(dictionaryViewModel);
                    Object m11815Q8 = gp0Var3.m11815Q();
                    if (m11836h4 || m11815Q8 == obj) {
                        m11815Q8 = new DictionaryScreenKt$DictionaryScreen$6$4$1(null, dictionaryViewModel);
                        gp0Var3.m11851o0(m11815Q8);
                    }
                    u52 u52Var = (u52) m11815Q8;
                    boolean m11836h5 = gp0Var3.m11836h(dictionaryViewModel);
                    Object m11815Q9 = gp0Var3.m11815Q();
                    if (m11836h5 || m11815Q9 == obj) {
                        m11815Q9 = new DictionaryScreenKt$DictionaryScreen$6$5$1(null, dictionaryViewModel);
                        gp0Var3.m11851o0(m11815Q9);
                    }
                    AddWordDialog(DictionaryScreen$lambda$5, function02, function2, u52Var, (u52) m11815Q9, gp0Var3, 0);
                    gp0Var3.m11854q(false);
                } else {
                    gp0Var3.m11831e0(1214990980);
                    gp0Var3.m11854q(false);
                }
                DictionaryWordEntity DictionaryScreen$lambda$7 = DictionaryScreen$lambda$7(zt5Var9);
                if (DictionaryScreen$lambda$7 == null) {
                    gp0Var3.m11831e0(1215034100);
                    gp0Var3.m11854q(false);
                } else {
                    gp0Var3.m11831e0(1215034101);
                    String m20883v = xe4.m20883v(C1966R.string.dictionary_delete_confirm_message, new Object[]{DictionaryScreen$lambda$7.getWord()}, gp0Var3);
                    String m20884w5 = xe4.m20884w(gp0Var3, C1966R.string.dictionary_delete_confirm_action);
                    String m20884w6 = xe4.m20884w(gp0Var3, C1966R.string.dictionary_cancel);
                    boolean m11836h6 = gp0Var3.m11836h(dictionaryViewModel);
                    Object m11815Q10 = gp0Var3.m11815Q();
                    Object obj7 = m11815Q10;
                    if (m11836h6 || m11815Q10 == obj) {
                        gc1 gc1Var3 = new gc1(i7);
                        gc1Var3.f19015e = dictionaryViewModel;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(gc1Var3);
                        obj7 = gc1Var3;
                    }
                    Function0 function03 = (Function0) obj7;
                    boolean m11836h7 = gp0Var3.m11836h(dictionaryViewModel);
                    Object m11815Q11 = gp0Var3.m11815Q();
                    Object obj8 = m11815Q11;
                    if (m11836h7 || m11815Q11 == obj) {
                        gc1 gc1Var4 = new gc1(i4);
                        gc1Var4.f19015e = dictionaryViewModel;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(gc1Var4);
                        obj8 = gc1Var4;
                    }
                    ListScreenComponentsKt.DeleteConfirmDialog(m20883v, m20884w5, m20884w6, function03, (Function0) obj8, gp0Var3, 0);
                    gp0Var3.m11854q(false);
                }
            }
            throw xp5.m20986r(76082773, gp0Var, false);
        }
        gp0Var4.m11820Y();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryScreen$lambda$15$0$0$0(zt5 zt5Var, final DictionaryViewModel dictionaryViewModel, final zt5 zt5Var2, qa3 qa3Var) {
        qa3Var.getClass();
        final List<DictionaryFilter> DictionaryScreen$lambda$6 = DictionaryScreen$lambda$6(zt5Var);
        final w31 w31Var = new w31(18);
        final C2013xadfacc15 c2013xadfacc15 = new Function1() { // from class: com.wispr.ui.dictionary.DictionaryScreenKt$DictionaryScreen$lambda$15$0$0$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((DictionaryFilter) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(DictionaryFilter dictionaryFilter) {
                return null;
            }
        };
        ((ja3) qa3Var).m14137a0(DictionaryScreen$lambda$6.size(), new Function1<Integer, Object>() { // from class: com.wispr.ui.dictionary.DictionaryScreenKt$DictionaryScreen$lambda$15$0$0$0$$inlined$items$default$2
            public final Object invoke(int i) {
                return Function1.this.invoke(DictionaryScreen$lambda$6.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new Function1<Integer, Object>() { // from class: com.wispr.ui.dictionary.DictionaryScreenKt$DictionaryScreen$lambda$15$0$0$0$$inlined$items$default$3
            public final Object invoke(int i) {
                return Function1.this.invoke(DictionaryScreen$lambda$6.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new C0303a(true, 802480018, new v52() { // from class: com.wispr.ui.dictionary.DictionaryScreenKt$DictionaryScreen$lambda$15$0$0$0$$inlined$items$default$4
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
                DictionaryFilter DictionaryScreen$lambda$2;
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
                DictionaryFilter dictionaryFilter = (DictionaryFilter) DictionaryScreen$lambda$6.get(i);
                gp0Var.m11831e0(1840516491);
                boolean m11828d = gp0Var.m11828d(dictionaryFilter.ordinal());
                Object m11815Q = gp0Var.m11815Q();
                if (!m11828d) {
                    obj = m11815Q;
                }
                DictionaryViewModel dictionaryViewModel2 = dictionaryViewModel;
                C3220k2 c3220k2 = new C3220k2(8);
                c3220k2.f26563e = dictionaryViewModel2;
                c3220k2.f26564i = dictionaryFilter;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3220k2);
                obj = c3220k2;
                Function0 function0 = (Function0) obj;
                labelRes = DictionaryScreenKt.labelRes(dictionaryFilter);
                String m20884w = xe4.m20884w(gp0Var, labelRes);
                DictionaryScreen$lambda$2 = DictionaryScreenKt.DictionaryScreen$lambda$2(zt5Var2);
                FilterChipComponentsKt.FlowFilterChip(null, m20884w, DictionaryScreen$lambda$2 == dictionaryFilter, function0, gp0Var, 0, 1);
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
    public static final Object DictionaryScreen$lambda$15$0$0$0$0(DictionaryFilter dictionaryFilter) {
        dictionaryFilter.getClass();
        return dictionaryFilter.name();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryScreen$lambda$15$0$1$0(DictionaryViewModel dictionaryViewModel, DictionaryWordEntity dictionaryWordEntity) {
        dictionaryWordEntity.getClass();
        dictionaryViewModel.showEditDialog(dictionaryWordEntity);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryScreen$lambda$15$0$2$0(DictionaryViewModel dictionaryViewModel, DictionaryWordEntity dictionaryWordEntity) {
        dictionaryWordEntity.getClass();
        dictionaryViewModel.requestDeleteWord(dictionaryWordEntity);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryScreen$lambda$15$0$3$0(DictionaryViewModel dictionaryViewModel) {
        dictionaryViewModel.syncDictionary();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object DictionaryScreen$lambda$15$0$4$0(DictionaryWordEntity dictionaryWordEntity) {
        dictionaryWordEntity.getClass();
        return dictionaryWordEntity.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryScreen$lambda$15$1$0(DictionaryViewModel dictionaryViewModel) {
        dictionaryViewModel.dismissDialog();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryScreen$lambda$15$5$0$0(DictionaryViewModel dictionaryViewModel) {
        dictionaryViewModel.dismissDeleteDialog();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryScreen$lambda$15$5$1$0(DictionaryViewModel dictionaryViewModel) {
        dictionaryViewModel.confirmDeleteWord();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryScreen$lambda$16(av3 av3Var, DictionaryViewModel dictionaryViewModel, int i, int i2, yo0 yo0Var, int i3) {
        DictionaryScreen(av3Var, dictionaryViewModel, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DictionaryFilter DictionaryScreen$lambda$2(zt5 zt5Var) {
        return (DictionaryFilter) zt5Var.getValue();
    }

    private static final String DictionaryScreen$lambda$3(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    private static final boolean DictionaryScreen$lambda$4(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final DictionaryWordEntity DictionaryScreen$lambda$5(zt5 zt5Var) {
        return (DictionaryWordEntity) zt5Var.getValue();
    }

    private static final List<DictionaryFilter> DictionaryScreen$lambda$6(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    private static final DictionaryWordEntity DictionaryScreen$lambda$7(zt5 zt5Var) {
        return (DictionaryWordEntity) zt5Var.getValue();
    }

    private static final boolean DictionaryScreen$lambda$8(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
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
    public static final void DictionaryWordItem(DictionaryWordEntity dictionaryWordEntity, ek5 ek5Var, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        t05 m11860u;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1376838206);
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
            int i6 = 0;
            if (gp0Var.m11817V(i3 & 1, (i3 & 147) == 146)) {
                i4 = 0;
                gp0Var.m11820Y();
            } else {
                av3 av3Var3 = i5 != 0 ? xu3.f42743d : av3Var2;
                av3 m626e = AbstractC0119b.m626e(av3Var3, 1.0f);
                av3 av3Var4 = av3Var3;
                long j = wk0.f41513f;
                kc1 kc1Var = new kc1(i6);
                kc1Var.f26905e = dictionaryWordEntity;
                VarHandle.storeStoreFence();
                i4 = 0;
                xz5.m21081a(m626e, ek5Var, j, 0L, 0.0f, 0.0f, null, i13.m12497E(1095596999, kc1Var, gp0Var), gp0Var, (i3 & 112) | 12583296, 120);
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
        int i62 = 0;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) == 146)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryWordItem$lambda$0(DictionaryWordEntity dictionaryWordEntity, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            av3 m18209S = qa7.m18209S(AbstractC0119b.m628g(AbstractC0119b.m626e(xu3.f42743d, 1.0f), DimenKt.getListItemHeight()), DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2);
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var, 48);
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
            ha4.m12129z(gp0Var, m16404a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            h76.m12055d(dictionaryWordEntity.getWord(), new v63(1.0f, true), 0L, null, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var, 0, 24960, 110588);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DictionaryWordItem$lambda$1(DictionaryWordEntity dictionaryWordEntity, ek5 ek5Var, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        DictionaryWordItem(dictionaryWordEntity, ek5Var, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int labelRes(DictionaryFilter dictionaryFilter) {
        int i = WhenMappings.$EnumSwitchMapping$0[dictionaryFilter.ordinal()];
        if (i == 1) {
            return C1966R.string.dictionary_filter_all;
        }
        if (i == 2) {
            return C1966R.string.dictionary_filter_personal;
        }
        if (i == 3) {
            return C1966R.string.dictionary_filter_shared_with_team;
        }
        ra0.m18540d();
        return 0;
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryScreenState.java =====
package com.wispr.p010ui.dictionary;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/dictionary/DictionaryScreenState;", "", "Loading", "Content", "Error", "Lcom/wispr/ui/dictionary/DictionaryScreenState$Content;", "Lcom/wispr/ui/dictionary/DictionaryScreenState$Error;", "Lcom/wispr/ui/dictionary/DictionaryScreenState$Loading;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface DictionaryScreenState {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/dictionary/DictionaryScreenState$Content;", "Lcom/wispr/ui/dictionary/DictionaryScreenState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Content implements DictionaryScreenState {
        public static final int $stable = 0;
        public static final Content INSTANCE = new Content();

        private Content() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Content);
        }

        public int hashCode() {
            return -341318108;
        }

        public String toString() {
            return "Content";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/dictionary/DictionaryScreenState$Error;", "Lcom/wispr/ui/dictionary/DictionaryScreenState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Error implements DictionaryScreenState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Error);
        }

        public int hashCode() {
            return -369364365;
        }

        public String toString() {
            return "Error";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/dictionary/DictionaryScreenState$Loading;", "Lcom/wispr/ui/dictionary/DictionaryScreenState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Loading implements DictionaryScreenState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return -956198169;
        }

        public String toString() {
            return "Loading";
        }
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel$addWord$1.java =====
package com.wispr.p010ui.dictionary;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel", m19201f = "DictionaryViewModel.kt", m19202l = {161}, m19203m = "addWord", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryViewModel$addWord$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f14111d;

    /* renamed from: e */
    public final /* synthetic */ DictionaryViewModel f14112e;

    /* renamed from: i */
    public int f14113i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryViewModel$addWord$1(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
        super(nv0Var);
        this.f14112e = dictionaryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14111d = obj;
        this.f14113i |= Integer.MIN_VALUE;
        return this.f14112e.addWord(null, this);
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel$addWord$result$1.java =====
package com.wispr.p010ui.dictionary;

import com.wispr.data.dictionary.DictionaryInteractor;
import com.wispr.data.dictionary.DictionaryWordEntity;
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
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$addWord$result$1", m19201f = "DictionaryViewModel.kt", m19202l = {161}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryViewModel$addWord$result$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends DictionaryWordEntity>>, Object> {

    /* renamed from: d */
    public int f14114d;

    /* renamed from: e */
    public final /* synthetic */ DictionaryViewModel f14115e;

    /* renamed from: i */
    public final /* synthetic */ String f14116i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryViewModel$addWord$result$1(DictionaryViewModel dictionaryViewModel, String str, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14115e = dictionaryViewModel;
        this.f14116i = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DictionaryViewModel$addWord$result$1(this.f14115e, this.f14116i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DictionaryViewModel$addWord$result$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22670addWord0E7RQCE$default;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14114d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            DictionaryInteractor dictionaryInteractor = this.f14115e.interactor;
            this.f14114d = 1;
            m22670addWord0E7RQCE$default = DictionaryInteractor.m22670addWord0E7RQCE$default(dictionaryInteractor, this.f14116i, null, this, 2, null);
            if (m22670addWord0E7RQCE$default == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            m22670addWord0E7RQCE$default = ((Result) obj).f27296d;
        }
        return Result.m14742a(m22670addWord0E7RQCE$default);
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel$confirmDeleteWord$1.java =====
package com.wispr.p010ui.dictionary;

import com.wispr.data.dictionary.DictionaryInteractor;
import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.p010ui.dictionary.DictionaryError;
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
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$confirmDeleteWord$1", m19201f = "DictionaryViewModel.kt", m19202l = {194}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryViewModel$confirmDeleteWord$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14117d;

    /* renamed from: e */
    public final /* synthetic */ DictionaryViewModel f14118e;

    /* renamed from: i */
    public final /* synthetic */ DictionaryWordEntity f14119i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryViewModel$confirmDeleteWord$1(DictionaryViewModel dictionaryViewModel, DictionaryWordEntity dictionaryWordEntity, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14118e = dictionaryViewModel;
        this.f14119i = dictionaryWordEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DictionaryViewModel$confirmDeleteWord$1(this.f14118e, this.f14119i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DictionaryViewModel$confirmDeleteWord$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22673deleteWordgIAlus;
        MutableSharedFlow mutableSharedFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14117d;
        DictionaryViewModel dictionaryViewModel = this.f14118e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            DictionaryInteractor dictionaryInteractor = dictionaryViewModel.interactor;
            String id = this.f14119i.getId();
            this.f14117d = 1;
            m22673deleteWordgIAlus = dictionaryInteractor.m22673deleteWordgIAlus(id, this);
            if (m22673deleteWordgIAlus == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            m22673deleteWordgIAlus = ((Result) obj).f27296d;
        }
        u55 u55Var = Result.f27295e;
        if (m22673deleteWordgIAlus instanceof Result.Failure) {
            mutableSharedFlow = dictionaryViewModel._error;
            mutableSharedFlow.mo15489b(DictionaryError.DeleteFailed.INSTANCE);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel$special$$inlined$flatMapLatest$1.java =====
package com.wispr.p010ui.dictionary;

import com.wispr.data.dictionary.DictionaryFilter;
import com.wispr.data.dictionary.DictionaryWordEntity;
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
import p000.C3595qi;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, m14736d2 = {"R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "<anonymous>"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$special$$inlined$flatMapLatest$1", m19201f = "DictionaryViewModel.kt", m19202l = {189}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements u52 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ DictionaryViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryViewModel$special$$inlined$flatMapLatest$1(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
        super(3, nv0Var);
        this.this$0 = dictionaryViewModel;
    }

    public final Object invoke(FlowCollector<? super List<? extends DictionaryWordEntity>> flowCollector, Pair<? extends DictionaryFilter, ? extends String> pair, nv0<? super Unit> nv0Var) {
        DictionaryViewModel$special$$inlined$flatMapLatest$1 dictionaryViewModel$special$$inlined$flatMapLatest$1 = new DictionaryViewModel$special$$inlined$flatMapLatest$1(nv0Var, this.this$0);
        dictionaryViewModel$special$$inlined$flatMapLatest$1.L$0 = flowCollector;
        dictionaryViewModel$special$$inlined$flatMapLatest$1.L$1 = pair;
        return dictionaryViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Pair pair = (Pair) this.L$1;
            FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 m15449A = FlowKt.m15449A(KotlinExtensionKt.deduplicateBy(this.this$0.interactor.observeWords((DictionaryFilter) pair.f27293d, (String) pair.f27294e), C3595qi.f35576V), new DictionaryViewModel$words$2$2(null, this.this$0));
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
        return invoke((FlowCollector<? super List<? extends DictionaryWordEntity>>) obj, (Pair<? extends DictionaryFilter, ? extends String>) obj2, (nv0<? super Unit>) obj3);
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel$syncDictionary$1.java =====
package com.wispr.p010ui.dictionary;

import com.wispr.data.dictionary.DictionaryFilter;
import com.wispr.data.dictionary.DictionaryInteractor;
import com.wispr.p010ui.dictionary.DictionaryScreenState;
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
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$syncDictionary$1", m19201f = "DictionaryViewModel.kt", m19202l = {108}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryViewModel$syncDictionary$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14120d;

    /* renamed from: e */
    public final /* synthetic */ DictionaryViewModel f14121e;

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001*\u00020\u0006H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/wispr/data/dictionary/DictionaryFilter;", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$syncDictionary$1$1", m19201f = "DictionaryViewModel.kt", m19202l = {109, 110}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.dictionary.DictionaryViewModel$syncDictionary$1$1 */
    final class C20201 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Pair<? extends List<? extends DictionaryFilter>, ? extends Result<? extends Unit>>>, Object> {

        /* renamed from: d */
        public Object f14122d;

        /* renamed from: e */
        public int f14123e;

        /* renamed from: i */
        public final /* synthetic */ DictionaryViewModel f14124i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20201(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
            super(2, nv0Var);
            this.f14124i = dictionaryViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20201(nv0Var, this.f14124i);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20201) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DictionaryViewModel dictionaryViewModel;
            Object obj2;
            List list;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14123e;
            DictionaryViewModel dictionaryViewModel2 = this.f14124i;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                DictionaryInteractor dictionaryInteractor = dictionaryViewModel2.interactor;
                this.f14122d = dictionaryViewModel2;
                this.f14123e = 1;
                obj = dictionaryInteractor.isEnterpriseUser(this);
                if (obj != coroutineSingletons) {
                    dictionaryViewModel = dictionaryViewModel2;
                }
                return coroutineSingletons;
            }
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list = (List) this.f14122d;
                AbstractC3244b.m14748b(obj);
                obj2 = ((Result) obj).f27296d;
                return new Pair(list, Result.m14742a(obj2));
            }
            dictionaryViewModel = (DictionaryViewModel) this.f14122d;
            AbstractC3244b.m14748b(obj);
            List filtersForEnterprise = dictionaryViewModel.filtersForEnterprise(((Boolean) obj).booleanValue());
            DictionaryInteractor dictionaryInteractor2 = dictionaryViewModel2.interactor;
            this.f14122d = filtersForEnterprise;
            this.f14123e = 2;
            Object m22674syncFromBackendIoAF18A = dictionaryInteractor2.m22674syncFromBackendIoAF18A(this);
            if (m22674syncFromBackendIoAF18A != coroutineSingletons) {
                obj2 = m22674syncFromBackendIoAF18A;
                list = filtersForEnterprise;
                return new Pair(list, Result.m14742a(obj2));
            }
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryViewModel$syncDictionary$1(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
        super(2, nv0Var);
        this.f14121e = dictionaryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DictionaryViewModel$syncDictionary$1(nv0Var, this.f14121e);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DictionaryViewModel$syncDictionary$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14120d;
        DictionaryViewModel dictionaryViewModel = this.f14121e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (!Intrinsics.m14858c(dictionaryViewModel._screenState.getValue(), DictionaryScreenState.Content.INSTANCE)) {
                dictionaryViewModel._screenState.setValue(DictionaryScreenState.Loading.INSTANCE);
            }
            DefaultScheduler defaultScheduler = Dispatchers.f28594a;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
            C20201 c20201 = new C20201(null, dictionaryViewModel);
            this.f14120d = 1;
            obj = BuildersKt.m15243g(defaultIoScheduler, c20201, this);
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
        dictionaryViewModel._availableFilters.setValue(list);
        dictionaryViewModel._syncCompleted.setValue(Boolean.TRUE);
        if ((obj2 instanceof Result.Failure) && Intrinsics.m14858c(dictionaryViewModel._screenState.getValue(), DictionaryScreenState.Loading.INSTANCE)) {
            dictionaryViewModel._screenState.setValue(!((Collection) dictionaryViewModel.getWords().getValue()).isEmpty() ? DictionaryScreenState.Content.INSTANCE : DictionaryScreenState.Error.INSTANCE);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel$updateWord$1.java =====
package com.wispr.p010ui.dictionary;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel", m19201f = "DictionaryViewModel.kt", m19202l = {172}, m19203m = "updateWord", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryViewModel$updateWord$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f14125d;

    /* renamed from: e */
    public final /* synthetic */ DictionaryViewModel f14126e;

    /* renamed from: i */
    public int f14127i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryViewModel$updateWord$1(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
        super(nv0Var);
        this.f14126e = dictionaryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14125d = obj;
        this.f14127i |= Integer.MIN_VALUE;
        return this.f14126e.updateWord(null, null, this);
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel$updateWord$result$1.java =====
package com.wispr.p010ui.dictionary;

import com.wispr.data.dictionary.DictionaryInteractor;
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
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$updateWord$result$1", m19201f = "DictionaryViewModel.kt", m19202l = {172}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryViewModel$updateWord$result$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {

    /* renamed from: d */
    public int f14128d;

    /* renamed from: e */
    public final /* synthetic */ DictionaryViewModel f14129e;

    /* renamed from: i */
    public final /* synthetic */ String f14130i;

    /* renamed from: v */
    public final /* synthetic */ String f14131v;

    /* renamed from: w */
    public final /* synthetic */ String f14132w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryViewModel$updateWord$result$1(DictionaryViewModel dictionaryViewModel, String str, String str2, String str3, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14129e = dictionaryViewModel;
        this.f14130i = str;
        this.f14131v = str2;
        this.f14132w = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DictionaryViewModel$updateWord$result$1(this.f14129e, this.f14130i, this.f14131v, this.f14132w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DictionaryViewModel$updateWord$result$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22675updateWordBWLJW6A;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14128d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            DictionaryInteractor dictionaryInteractor = this.f14129e.interactor;
            this.f14128d = 1;
            m22675updateWordBWLJW6A = dictionaryInteractor.m22675updateWordBWLJW6A(this.f14130i, this.f14131v, this.f14132w, this);
            if (m22675updateWordBWLJW6A == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            m22675updateWordBWLJW6A = ((Result) obj).f27296d;
        }
        return Result.m14742a(m22675updateWordBWLJW6A);
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel$validateWord$2.java =====
package com.wispr.p010ui.dictionary;

import com.wispr.data.dictionary.DictionaryInteractor;
import com.wispr.data.dictionary.WordValidationError;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/dictionary/WordValidationError;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$validateWord$2", m19201f = "DictionaryViewModel.kt", m19202l = {157}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryViewModel$validateWord$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super WordValidationError>, Object> {

    /* renamed from: d */
    public int f14133d;

    /* renamed from: e */
    public final /* synthetic */ DictionaryViewModel f14134e;

    /* renamed from: i */
    public final /* synthetic */ String f14135i;

    /* renamed from: v */
    public final /* synthetic */ String f14136v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryViewModel$validateWord$2(DictionaryViewModel dictionaryViewModel, String str, String str2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14134e = dictionaryViewModel;
        this.f14135i = str;
        this.f14136v = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DictionaryViewModel$validateWord$2(this.f14134e, this.f14135i, this.f14136v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DictionaryViewModel$validateWord$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14133d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        DictionaryInteractor dictionaryInteractor = this.f14134e.interactor;
        this.f14133d = 1;
        Object validateWord = dictionaryInteractor.validateWord(this.f14135i, this.f14136v, this);
        return validateWord == coroutineSingletons ? coroutineSingletons : validateWord;
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel$words$1.java =====
package com.wispr.p010ui.dictionary;

import com.wispr.data.dictionary.DictionaryFilter;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wispr/data/dictionary/DictionaryFilter;", "", "filter", "query"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$words$1", m19201f = "DictionaryViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryViewModel$words$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public /* synthetic */ DictionaryFilter f14137d;

    /* renamed from: e */
    public /* synthetic */ String f14138e;

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DictionaryViewModel$words$1 dictionaryViewModel$words$1 = new DictionaryViewModel$words$1(3, (nv0) obj3);
        dictionaryViewModel$words$1.f14137d = (DictionaryFilter) obj;
        dictionaryViewModel$words$1.f14138e = (String) obj2;
        return dictionaryViewModel$words$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DictionaryFilter dictionaryFilter = this.f14137d;
        String str = this.f14138e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        return new Pair(dictionaryFilter, str);
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel$words$2$2.java =====
package com.wispr.p010ui.dictionary;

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
@sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$words$2$2", m19201f = "DictionaryViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictionaryViewModel$words$2$2 extends SuspendLambda implements Function2<List<? extends DictionaryWordEntity>, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ DictionaryViewModel f14139d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryViewModel$words$2$2(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
        super(2, nv0Var);
        this.f14139d = dictionaryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new DictionaryViewModel$words$2$2(nv0Var, this.f14139d);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DictionaryViewModel$words$2$2) create((List) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        mutableStateFlow = this.f14139d._filterTransitioning;
        mutableStateFlow.setValue(Boolean.FALSE);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel.java =====
package com.wispr.p010ui.dictionary;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.dictionary.DictionaryFilter;
import com.wispr.data.dictionary.DictionaryInteractor;
import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.data.dictionary.WordValidationError;
import com.wispr.flowapp.navigation.AppNavViewModel;
import com.wispr.p010ui.dictionary.DictionaryError;
import com.wispr.p010ui.dictionary.DictionaryScreenState;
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
import p000.l61;
import p000.nv0;
import p000.oc1;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\bJ\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\bJ&\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u001f\u0010\u001aJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b \u0010\u0015J\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\bJ\r\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\bJ\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0$2\u0006\u0010#\u001a\u00020\u001bH\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020)0,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\t0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010+R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\t0,8\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00100R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\r0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010+R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\r0,8\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u00100R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u001b0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010+R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001b0,8\u0006¢\u0006\f\n\u0004\b\u0011\u0010.\u001a\u0004\b8\u00100R\u001c\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010+R\u001f\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120,8\u0006¢\u0006\f\n\u0004\b:\u0010.\u001a\u0004\b;\u00100R\u001c\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010+R\u001f\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120,8\u0006¢\u0006\f\n\u0004\b=\u0010.\u001a\u0004\b>\u00100R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020@0C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001b0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010+R \u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0$0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010+R#\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0$0,8\u0006¢\u0006\f\n\u0004\bJ\u0010.\u001a\u0004\bK\u00100R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001b0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010+R\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001b0,8\u0006¢\u0006\f\n\u0004\bM\u0010.\u001a\u0004\bN\u00100R#\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120$0,8\u0006¢\u0006\f\n\u0004\bO\u0010.\u001a\u0004\bP\u00100¨\u0006Q"}, m14736d2 = {"Lcom/wispr/ui/dictionary/DictionaryViewModel;", "Ldp6;", "Lcom/wispr/data/dictionary/DictionaryInteractor;", "interactor", "<init>", "(Lcom/wispr/data/dictionary/DictionaryInteractor;)V", "", "syncDictionary", "()V", "Lcom/wispr/data/dictionary/DictionaryFilter;", "filter", "setFilter", "(Lcom/wispr/data/dictionary/DictionaryFilter;)V", "", "query", "setSearchQuery", "(Ljava/lang/String;)V", "showAddDialog", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "word", "showEditDialog", "(Lcom/wispr/data/dictionary/DictionaryWordEntity;)V", "dismissDialog", "editingWordId", "Lcom/wispr/data/dictionary/WordValidationError;", "validateWord", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "", "addWord", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", DiagnosticsEntry.ID_KEY, "updateWord", "requestDeleteWord", "dismissDeleteDialog", "confirmDeleteWord", "isEnterprise", "", "filtersForEnterprise", "(Z)Ljava/util/List;", "Lcom/wispr/data/dictionary/DictionaryInteractor;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/ui/dictionary/DictionaryScreenState;", "_screenState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "screenState", "Lkotlinx/coroutines/flow/StateFlow;", "getScreenState", "()Lkotlinx/coroutines/flow/StateFlow;", "_selectedFilter", "selectedFilter", "getSelectedFilter", "_searchQuery", "searchQuery", "getSearchQuery", "_showAddDialog", "getShowAddDialog", "_editingWord", "editingWord", "getEditingWord", "_pendingDeleteWord", "pendingDeleteWord", "getPendingDeleteWord", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/wispr/ui/dictionary/DictionaryError;", "_error", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "Lkotlinx/coroutines/flow/SharedFlow;", "getError", "()Lkotlinx/coroutines/flow/SharedFlow;", "_syncCompleted", "_availableFilters", "availableFilters", "getAvailableFilters", "_filterTransitioning", "filterTransitioning", "getFilterTransitioning", "words", "getWords", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DictionaryViewModel extends dp6 {
    public static final int $stable = 8;
    private final MutableStateFlow<List<DictionaryFilter>> _availableFilters;
    private final MutableStateFlow<DictionaryWordEntity> _editingWord;
    private final MutableSharedFlow<DictionaryError> _error;
    private final MutableStateFlow<Boolean> _filterTransitioning;
    private final MutableStateFlow<DictionaryWordEntity> _pendingDeleteWord;
    private final MutableStateFlow<DictionaryScreenState> _screenState;
    private final MutableStateFlow<String> _searchQuery;
    private final MutableStateFlow<DictionaryFilter> _selectedFilter;
    private final MutableStateFlow<Boolean> _showAddDialog;
    private final MutableStateFlow<Boolean> _syncCompleted;
    private final StateFlow<List<DictionaryFilter>> availableFilters;
    private final StateFlow<DictionaryWordEntity> editingWord;
    private final SharedFlow<DictionaryError> error;
    private final StateFlow<Boolean> filterTransitioning;
    private final DictionaryInteractor interactor;
    private final StateFlow<DictionaryWordEntity> pendingDeleteWord;
    private final StateFlow<DictionaryScreenState> screenState;
    private final StateFlow<String> searchQuery;
    private final StateFlow<DictionaryFilter> selectedFilter;
    private final StateFlow<Boolean> showAddDialog;
    private final StateFlow<List<DictionaryWordEntity>> words;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$1", m19201f = "DictionaryViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SINDHI_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.dictionary.DictionaryViewModel$1 */
    public static final class C20171 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14101d;

        /* renamed from: e */
        public final /* synthetic */ DictionaryViewModel f14102e;

        @Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "", "<unused var>", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "synced"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        @sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$1$1", m19201f = "DictionaryViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
        /* renamed from: com.wispr.ui.dictionary.DictionaryViewModel$1$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements u52 {

            /* renamed from: d */
            public /* synthetic */ boolean f14103d;

            @Override // p000.u52
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (nv0) obj3);
                anonymousClass1.f14103d = booleanValue;
                return anonymousClass1.invokeSuspend(Unit.f27308a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.f14103d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                AbstractC3244b.m14748b(obj);
                return Boolean.valueOf(z);
            }
        }

        @Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "", "it"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        @sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$1$2", m19201f = "DictionaryViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
        /* renamed from: com.wispr.ui.dictionary.DictionaryViewModel$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, nv0<? super Boolean>, Object> {

            /* renamed from: d */
            public /* synthetic */ boolean f14104d;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final nv0 create(Object obj, nv0 nv0Var) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, nv0Var);
                anonymousClass2.f14104d = ((Boolean) obj).booleanValue();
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
                boolean z = this.f14104d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                AbstractC3244b.m14748b(obj);
                return Boolean.valueOf(z);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20171(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
            super(2, nv0Var);
            this.f14102e = dictionaryViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20171(nv0Var, this.f14102e);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20171) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14101d;
            DictionaryViewModel dictionaryViewModel = this.f14102e;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 m15480w = FlowKt.m15480w(dictionaryViewModel.getWords(), dictionaryViewModel._syncCompleted, new AnonymousClass1(3, null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
                this.f14101d = 1;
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
            if (Intrinsics.m14858c(dictionaryViewModel._screenState.getValue(), DictionaryScreenState.Loading.INSTANCE)) {
                dictionaryViewModel._screenState.setValue(DictionaryScreenState.Content.INSTANCE);
            }
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$2", m19201f = "DictionaryViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_HAITIAN_CREOLE_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.dictionary.DictionaryViewModel$2 */
    public static final class C20182 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public MutableStateFlow f14105d;

        /* renamed from: e */
        public DictionaryViewModel f14106e;

        /* renamed from: i */
        public int f14107i;

        /* renamed from: v */
        public final /* synthetic */ DictionaryViewModel f14108v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20182(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
            super(2, nv0Var);
            this.f14108v = dictionaryViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20182(nv0Var, this.f14108v);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20182) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DictionaryViewModel dictionaryViewModel;
            MutableStateFlow mutableStateFlow;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14107i;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                DictionaryViewModel dictionaryViewModel2 = this.f14108v;
                MutableStateFlow mutableStateFlow2 = dictionaryViewModel2._availableFilters;
                DictionaryInteractor dictionaryInteractor = dictionaryViewModel2.interactor;
                this.f14105d = mutableStateFlow2;
                this.f14106e = dictionaryViewModel2;
                this.f14107i = 1;
                Object isEnterpriseUser = dictionaryInteractor.isEnterpriseUser(this);
                if (isEnterpriseUser == coroutineSingletons) {
                    return coroutineSingletons;
                }
                dictionaryViewModel = dictionaryViewModel2;
                obj = isEnterpriseUser;
                mutableStateFlow = mutableStateFlow2;
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dictionaryViewModel = this.f14106e;
                mutableStateFlow = this.f14105d;
                AbstractC3244b.m14748b(obj);
            }
            mutableStateFlow.setValue(dictionaryViewModel.filtersForEnterprise(((Boolean) obj).booleanValue()));
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.dictionary.DictionaryViewModel$3", m19201f = "DictionaryViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SANSKRIT_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.dictionary.DictionaryViewModel$3 */
    public static final class C20193 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14109d;

        /* renamed from: e */
        public final /* synthetic */ DictionaryViewModel f14110e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20193(nv0 nv0Var, DictionaryViewModel dictionaryViewModel) {
            super(2, nv0Var);
            this.f14110e = dictionaryViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20193(nv0Var, this.f14110e);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C20193) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14109d;
            int i2 = 1;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                DictionaryViewModel dictionaryViewModel = this.f14110e;
                StateFlow<List<DictionaryFilter>> availableFilters = dictionaryViewModel.getAvailableFilters();
                oc1 oc1Var = new oc1(i2);
                oc1Var.f33256e = dictionaryViewModel;
                VarHandle.storeStoreFence();
                this.f14109d = 1;
                if (availableFilters.collect(oc1Var, this) == coroutineSingletons) {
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

    public DictionaryViewModel(DictionaryInteractor dictionaryInteractor) {
        dictionaryInteractor.getClass();
        this.interactor = dictionaryInteractor;
        MutableStateFlow<DictionaryScreenState> m15518a = StateFlowKt.m15518a(DictionaryScreenState.Loading.INSTANCE);
        this._screenState = m15518a;
        this.screenState = FlowKt.m15459b(m15518a);
        DictionaryFilter dictionaryFilter = DictionaryFilter.All;
        MutableStateFlow<DictionaryFilter> m15518a2 = StateFlowKt.m15518a(dictionaryFilter);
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
        this._editingWord = m15518a5;
        this.editingWord = FlowKt.m15459b(m15518a5);
        MutableStateFlow<DictionaryWordEntity> m15518a6 = StateFlowKt.m15518a(null);
        this._pendingDeleteWord = m15518a6;
        this.pendingDeleteWord = FlowKt.m15459b(m15518a6);
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 1, null, 5);
        this._error = m15509b;
        this.error = FlowKt.m15458a(m15509b);
        this._syncCompleted = StateFlowKt.m15518a(bool);
        MutableStateFlow<List<DictionaryFilter>> m15518a7 = StateFlowKt.m15518a(C3245a.m14794c(dictionaryFilter));
        this._availableFilters = m15518a7;
        this.availableFilters = FlowKt.m15459b(m15518a7);
        MutableStateFlow<Boolean> m15518a8 = StateFlowKt.m15518a(bool);
        this._filterTransitioning = m15518a8;
        this.filterTransitioning = FlowKt.m15459b(m15518a8);
        this.words = FlowKt.m15455G(FlowKt.m15457I(FlowKt.m15480w(m15518a2, m15518a3, new DictionaryViewModel$words$1(3, null)), new DictionaryViewModel$special$$inlined$flatMapLatest$1(null, this)), fp6.m11349a(this), SharingStarted.Companion.f29044b, EmptyList.f27311d);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C20171(null, this), 3);
        BuildersKt.m15240d(fp6.m11349a(this), DefaultIoScheduler.f29260e, null, new C20182(null, this), 2);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C20193(null, this), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DictionaryFilter> filtersForEnterprise(boolean isEnterprise) {
        return isEnterprise ? DictionaryFilter.getEntries() : C3245a.m14794c(DictionaryFilter.All);
    }

    public static /* synthetic */ Object validateWord$default(DictionaryViewModel dictionaryViewModel, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return dictionaryViewModel.validateWord(str, str2, nv0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addWord(String str, nv0<? super Boolean> nv0Var) {
        DictionaryViewModel$addWord$1 dictionaryViewModel$addWord$1;
        int i;
        boolean z;
        if (nv0Var instanceof DictionaryViewModel$addWord$1) {
            dictionaryViewModel$addWord$1 = (DictionaryViewModel$addWord$1) nv0Var;
            int i2 = dictionaryViewModel$addWord$1.f14113i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryViewModel$addWord$1.f14113i = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryViewModel$addWord$1.f14111d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryViewModel$addWord$1.f14113i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    DictionaryViewModel$addWord$result$1 dictionaryViewModel$addWord$result$1 = new DictionaryViewModel$addWord$result$1(this, str, null);
                    dictionaryViewModel$addWord$1.f14113i = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, dictionaryViewModel$addWord$result$1, dictionaryViewModel$addWord$1);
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
                    this._error.mo15489b(DictionaryError.AddFailed.INSTANCE);
                }
                return Boolean.valueOf(z2);
            }
        }
        dictionaryViewModel$addWord$1 = new DictionaryViewModel$addWord$1(nv0Var, this);
        Object obj2 = dictionaryViewModel$addWord$1.f14111d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryViewModel$addWord$1.f14113i;
        if (i != 0) {
        }
        z = ((Result) obj2).f27296d instanceof Result.Failure;
        boolean z22 = !z;
        if (z) {
        }
        return Boolean.valueOf(z22);
    }

    public final void confirmDeleteWord() {
        DictionaryWordEntity dictionaryWordEntity = (DictionaryWordEntity) this._pendingDeleteWord.getValue();
        if (dictionaryWordEntity == null) {
            return;
        }
        this._pendingDeleteWord.setValue(null);
        dk0 m11349a = fp6.m11349a(this);
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        BuildersKt.m15240d(m11349a, DefaultIoScheduler.f29260e, null, new DictionaryViewModel$confirmDeleteWord$1(this, dictionaryWordEntity, null), 2);
    }

    public final void dismissDeleteDialog() {
        this._pendingDeleteWord.setValue(null);
    }

    public final void dismissDialog() {
        this._showAddDialog.setValue(Boolean.FALSE);
        this._editingWord.setValue(null);
    }

    public final StateFlow<List<DictionaryFilter>> getAvailableFilters() {
        return this.availableFilters;
    }

    public final StateFlow<DictionaryWordEntity> getEditingWord() {
        return this.editingWord;
    }

    public final SharedFlow<DictionaryError> getError() {
        return this.error;
    }

    public final StateFlow<Boolean> getFilterTransitioning() {
        return this.filterTransitioning;
    }

    public final StateFlow<DictionaryWordEntity> getPendingDeleteWord() {
        return this.pendingDeleteWord;
    }

    public final StateFlow<DictionaryScreenState> getScreenState() {
        return this.screenState;
    }

    public final StateFlow<String> getSearchQuery() {
        return this.searchQuery;
    }

    public final StateFlow<DictionaryFilter> getSelectedFilter() {
        return this.selectedFilter;
    }

    public final StateFlow<Boolean> getShowAddDialog() {
        return this.showAddDialog;
    }

    public final StateFlow<List<DictionaryWordEntity>> getWords() {
        return this.words;
    }

    public final void requestDeleteWord(DictionaryWordEntity word) {
        word.getClass();
        this._pendingDeleteWord.setValue(word);
    }

    public final void setFilter(DictionaryFilter filter) {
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
        this._editingWord.setValue(null);
        this._showAddDialog.setValue(Boolean.TRUE);
    }

    public final void showEditDialog(DictionaryWordEntity word) {
        word.getClass();
        this._editingWord.setValue(word);
        this._showAddDialog.setValue(Boolean.TRUE);
    }

    public final void syncDictionary() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new DictionaryViewModel$syncDictionary$1(null, this), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateWord(String str, String str2, nv0<? super Boolean> nv0Var) {
        DictionaryViewModel$updateWord$1 dictionaryViewModel$updateWord$1;
        int i;
        DictionaryViewModel dictionaryViewModel;
        boolean z;
        if (nv0Var instanceof DictionaryViewModel$updateWord$1) {
            dictionaryViewModel$updateWord$1 = (DictionaryViewModel$updateWord$1) nv0Var;
            int i2 = dictionaryViewModel$updateWord$1.f14127i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryViewModel$updateWord$1.f14127i = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryViewModel$updateWord$1.f14125d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryViewModel$updateWord$1.f14127i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DictionaryWordEntity dictionaryWordEntity = (DictionaryWordEntity) this._editingWord.getValue();
                    String replacement = dictionaryWordEntity != null ? dictionaryWordEntity.getReplacement() : null;
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    dictionaryViewModel = this;
                    DictionaryViewModel$updateWord$result$1 dictionaryViewModel$updateWord$result$1 = new DictionaryViewModel$updateWord$result$1(dictionaryViewModel, str, str2, replacement, null);
                    dictionaryViewModel$updateWord$1.f14127i = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, dictionaryViewModel$updateWord$result$1, dictionaryViewModel$updateWord$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    dictionaryViewModel = this;
                }
                z = ((Result) obj).f27296d instanceof Result.Failure;
                boolean z2 = !z;
                if (z) {
                    dictionaryViewModel._showAddDialog.setValue(Boolean.FALSE);
                    dictionaryViewModel._editingWord.setValue(null);
                } else {
                    dictionaryViewModel._error.mo15489b(DictionaryError.UpdateFailed.INSTANCE);
                }
                return Boolean.valueOf(z2);
            }
        }
        dictionaryViewModel$updateWord$1 = new DictionaryViewModel$updateWord$1(nv0Var, this);
        Object obj2 = dictionaryViewModel$updateWord$1.f14125d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryViewModel$updateWord$1.f14127i;
        if (i != 0) {
        }
        z = ((Result) obj2).f27296d instanceof Result.Failure;
        boolean z22 = !z;
        if (z) {
        }
        return Boolean.valueOf(z22);
    }

    public final Object validateWord(String str, String str2, nv0<? super WordValidationError> nv0Var) {
        DictionaryWordEntity dictionaryWordEntity;
        String word = (str2 == null || (dictionaryWordEntity = (DictionaryWordEntity) this._editingWord.getValue()) == null) ? null : dictionaryWordEntity.getWord();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new DictionaryViewModel$validateWord$2(this, str, word, null), nv0Var);
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel_Factory.java =====
package com.wispr.p010ui.dictionary;

import com.wispr.data.dictionary.DictionaryInteractor;
import p000.xw4;

/* loaded from: classes3.dex */
public final class DictionaryViewModel_Factory implements xw4 {
    private final xw4 interactorProvider;

    private DictionaryViewModel_Factory(xw4 xw4Var) {
        this.interactorProvider = xw4Var;
    }

    public static DictionaryViewModel_Factory create(xw4 xw4Var) {
        return new DictionaryViewModel_Factory(xw4Var);
    }

    public static DictionaryViewModel newInstance(DictionaryInteractor dictionaryInteractor) {
        return new DictionaryViewModel(dictionaryInteractor);
    }

    @Override // p000.yw4
    public DictionaryViewModel get() {
        return newInstance((DictionaryInteractor) this.interactorProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel_HiltModules.java =====
package com.wispr.p010ui.dictionary;

import p000.dp6;

/* loaded from: classes3.dex */
public final class DictionaryViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(DictionaryViewModel dictionaryViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private DictionaryViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.dictionary;

/* loaded from: classes3.dex */
public final class DictionaryViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static DictionaryViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.dictionary.DictionaryViewModel";
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.dictionary;

import com.wispr.p010ui.dictionary.DictionaryViewModel_HiltModules;
import p000.pc1;
import p000.xw4;

/* loaded from: classes3.dex */
public final class DictionaryViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static DictionaryViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return pc1.f34511a;
    }

    public static boolean provide() {
        return DictionaryViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/dictionary/DictionaryViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.dictionary;

/* loaded from: classes3.dex */
public final class DictionaryViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static DictionaryViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.dictionary.DictionaryViewModel";
}
