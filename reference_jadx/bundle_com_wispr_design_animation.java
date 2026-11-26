
// ===== FILE: com/wispr/design/animation/SpokedWheelAnimationKt$SpokedWheelAnimation$1$1.java =====
package com.wispr.design.animation;

import androidx.compose.animation.core.C0054a;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import com.wispr.p010ui.bubble.SnoozeConstants;
import flow_api.p014v1.LanguageOuterClass;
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
import p000.te6;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.design.animation.SpokedWheelAnimationKt$SpokedWheelAnimation$1$1", m19201f = "SpokedWheelAnimation.kt", m19202l = {49, 50, LanguageOuterClass.Language.LANGUAGE_MACEDONIAN_VALUE, LanguageOuterClass.Language.LANGUAGE_ICELANDIC_VALUE, LanguageOuterClass.Language.LANGUAGE_ALBANIAN_VALUE, LanguageOuterClass.Language.LANGUAGE_MARATHI_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SpokedWheelAnimationKt$SpokedWheelAnimation$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ C0054a $alphaProgress;
    final /* synthetic */ long $initialDelay;
    final /* synthetic */ Function0<Unit> $onAnimationFinished;
    final /* synthetic */ C0054a $radialProgress;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpokedWheelAnimationKt$SpokedWheelAnimation$1$1(long j, C0054a c0054a, C0054a c0054a2, Function0<Unit> function0, nv0<? super SpokedWheelAnimationKt$SpokedWheelAnimation$1$1> nv0Var) {
        super(2, nv0Var);
        this.$initialDelay = j;
        this.$alphaProgress = c0054a;
        this.$radialProgress = c0054a2;
        this.$onAnimationFinished = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SpokedWheelAnimationKt$SpokedWheelAnimation$1$1(this.$initialDelay, this.$alphaProgress, this.$radialProgress, this.$onAnimationFinished, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SpokedWheelAnimationKt$SpokedWheelAnimation$1$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x009f, code lost:
    
        if (androidx.compose.animation.core.C0054a.m393c(r6, r7, r8, null, r10, 12) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00a1, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0085, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(50, r10) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0079, code lost:
    
        if (androidx.compose.animation.core.C0054a.m393c(r6, r7, r8, null, r10, 12) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(300, r12) != r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r13.m395e(r12, r1) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0041, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(r6, r12) == r0) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SpokedWheelAnimationKt$SpokedWheelAnimation$1$1 spokedWheelAnimationKt$SpokedWheelAnimation$1$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        switch (this.label) {
            case 0:
                AbstractC3244b.m14748b(obj);
                long j = this.$initialDelay;
                if (j > 0) {
                    this.label = 1;
                    break;
                }
                this.label = 3;
                break;
            case 1:
                AbstractC3244b.m14748b(obj);
                C0054a c0054a = this.$alphaProgress;
                Float f = new Float(1.0f);
                this.label = 2;
                break;
            case 2:
                AbstractC3244b.m14748b(obj);
                this.label = 3;
                break;
            case 3:
                AbstractC3244b.m14748b(obj);
                C0054a c0054a2 = this.$radialProgress;
                Float f2 = new Float(1.0f);
                te6 m21727d0 = zx6.m21727d0(WorkOsSessionDelegate.f12623z, 0, null, 6);
                this.label = 4;
                spokedWheelAnimationKt$SpokedWheelAnimation$1$1 = this;
                break;
            case 4:
                AbstractC3244b.m14748b(obj);
                spokedWheelAnimationKt$SpokedWheelAnimation$1$1 = this;
                spokedWheelAnimationKt$SpokedWheelAnimation$1$1.label = 5;
                break;
            case 5:
                AbstractC3244b.m14748b(obj);
                spokedWheelAnimationKt$SpokedWheelAnimation$1$1 = this;
                C0054a c0054a3 = spokedWheelAnimationKt$SpokedWheelAnimation$1$1.$alphaProgress;
                Float f3 = new Float(0.0f);
                te6 m21727d02 = zx6.m21727d0(SnoozeConstants.EXIT_DURATION_MS, 0, null, 6);
                spokedWheelAnimationKt$SpokedWheelAnimation$1$1.label = 6;
                break;
            case 6:
                AbstractC3244b.m14748b(obj);
                spokedWheelAnimationKt$SpokedWheelAnimation$1$1 = this;
                spokedWheelAnimationKt$SpokedWheelAnimation$1$1.$onAnimationFinished.invoke();
                return Unit.f27308a;
            default:
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}

// ===== FILE: com/wispr/design/animation/SpokedWheelAnimationKt.java =====
package com.wispr.design.animation;

import androidx.compose.animation.core.C0054a;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.graphics.AbstractC0329d;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.C1803R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.av3;
import p000.c81;
import p000.ec4;
import p000.f75;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h92;
import p000.ha4;
import p000.ls2;
import p000.mf4;
import p000.nf4;
import p000.o40;
import p000.os5;
import p000.qn3;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.u26;
import p000.vo0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.xx1;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aO\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m14736d2 = {"Lav3;", "modifier", "Lbf1;", "circleDiameter", "innerEmptyRadius", "radialMovement", "", "initialDelay", "Lkotlin/Function0;", "", "onAnimationFinished", "SpokedWheelAnimation-KLGhzwk", "(Lav3;FFFJLkotlin/jvm/functions/Function0;Lyo0;II)V", "SpokedWheelAnimation", "design"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SpokedWheelAnimationKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v16, types: [java.lang.Object, xx1] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r9v3, types: [gp0, yo0] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* renamed from: SpokedWheelAnimation-KLGhzwk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22728SpokedWheelAnimationKLGhzwk(av3 av3Var, float f, float f2, float f3, long j, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        int i3;
        float f4;
        int i4;
        float f5;
        int i5;
        float f6;
        int i6;
        int i7;
        av3 av3Var2;
        long j2;
        gp0 gp0Var;
        t05 m11860u;
        Object spokedWheelAnimationKt$SpokedWheelAnimation$1$1;
        C0054a c0054a;
        long j3;
        float f7;
        C0054a c0054a2;
        av3 av3Var3;
        int i8;
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-1846425639);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var2.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            f4 = f;
            i3 |= gp0Var2.m11826c(f4) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                f5 = f2;
                i3 |= gp0Var2.m11826c(f5) ? y13.f42929j : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    f6 = f3;
                    i3 |= gp0Var2.m11826c(f6) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        i7 = i9;
                        i3 |= gp0Var2.m11830e(j) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                        if ((i & 196608) == 0) {
                            i3 |= gp0Var2.m11836h(function0) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                        }
                        int i11 = i7;
                        if (gp0Var2.m11817V(i3 & 1, (i3 & 74899) != 74898)) {
                            xu3 xu3Var = xu3.f42743d;
                            av3 av3Var4 = i11 != 0 ? xu3Var : av3Var;
                            float f8 = i10 != 0 ? 70.0f : f4;
                            float f9 = i4 != 0 ? 15.0f : f5;
                            float f10 = i5 != 0 ? 15.0f : f6;
                            int i12 = i3;
                            long j4 = i6 != 0 ? 0L : j;
                            c81 c81Var = (c81) gp0Var2.m11840j(AbstractC0421m.f4870h);
                            Object m11815Q = gp0Var2.m11815Q();
                            tf6 tf6Var = xo0.f42596a;
                            if (m11815Q == tf6Var) {
                                m11815Q = ls2.m16219a(0.0f);
                                gp0Var2.m11851o0(m11815Q);
                            }
                            C0054a c0054a3 = (C0054a) m11815Q;
                            Object m11815Q2 = gp0Var2.m11815Q();
                            if (m11815Q2 == tf6Var) {
                                m11815Q2 = ls2.m16219a(j4 <= 0 ? 1.0f : 0.0f);
                                gp0Var2.m11851o0(m11815Q2);
                            }
                            C0054a c0054a4 = (C0054a) m11815Q2;
                            Unit unit = Unit.f27308a;
                            av3 av3Var5 = av3Var4;
                            long j5 = j4;
                            boolean m11836h = ((i12 & 57344) == 16384) | gp0Var2.m11836h(c0054a4) | gp0Var2.m11836h(c0054a3) | ((458752 & i12) == 131072);
                            Object m11815Q3 = gp0Var2.m11815Q();
                            if (m11836h || m11815Q3 == tf6Var) {
                                c0054a = c0054a3;
                                j3 = j5;
                                f7 = f8;
                                c0054a2 = c0054a4;
                                av3Var3 = av3Var5;
                                spokedWheelAnimationKt$SpokedWheelAnimation$1$1 = new SpokedWheelAnimationKt$SpokedWheelAnimation$1$1(j3, c0054a2, c0054a, function0, null);
                                gp0Var2.m11851o0(spokedWheelAnimationKt$SpokedWheelAnimation$1$1);
                            } else {
                                spokedWheelAnimationKt$SpokedWheelAnimation$1$1 = m11815Q3;
                                f7 = f8;
                                c0054a = c0054a3;
                                c0054a2 = c0054a4;
                                av3Var3 = av3Var5;
                                j3 = j5;
                            }
                            tj1.m19490d(gp0Var2, unit, (Function2) spokedWheelAnimationKt$SpokedWheelAnimation$1$1);
                            List m14801j = C3246b.m14801j(Integer.valueOf(C1803R.drawable.ic_star_burst), Integer.valueOf(C1803R.drawable.ic_star_burst2), Integer.valueOf(C1803R.drawable.ic_star_burst3), Integer.valueOf(C1803R.drawable.ic_star_burst4), Integer.valueOf(C1803R.drawable.ic_star_burst), Integer.valueOf(C1803R.drawable.ic_star_burst2), Integer.valueOf(C1803R.drawable.ic_star_burst3), Integer.valueOf(C1803R.drawable.ic_star_burst4));
                            float f11 = ((f7 / 2.0f) + f9) / 2.0f;
                            av3 m636o = AbstractC0119b.m636o(av3Var3, f7);
                            long j6 = j3;
                            qn3 m20769d = x40.m20769d(g26.f18678L, false);
                            float f12 = f7;
                            int hashCode = Long.hashCode(gp0Var2.f19555T);
                            gj4 m11844l = gp0Var2.m11844l();
                            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m636o);
                            vo0.f40536a.getClass();
                            Function0 function02 = C0370d.f4407b;
                            gp0Var2.m11839i0();
                            C0054a c0054a5 = c0054a;
                            if (gp0Var2.f19554S) {
                                gp0Var2.m11842k(function02);
                            } else {
                                gp0Var2.m11857r0();
                            }
                            ha4.m12129z(gp0Var2, m20769d, C0370d.f4412g);
                            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
                            Function2 function2 = C0370d.f4415j;
                            if (gp0Var2.f19554S || !Intrinsics.m14858c(gp0Var2.m11815Q(), Integer.valueOf(hashCode))) {
                                AbstractC2387g.m11497s(hashCode, gp0Var2, hashCode, function2);
                            }
                            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
                            gp0Var2.m11831e0(360907405);
                            int i13 = 0;
                            ?? r9 = gp0Var2;
                            while (i13 < 8) {
                                double radians = Math.toRadians((i13 * 45.0d) + 180.0d);
                                float f13 = f11;
                                double mo571k0 = (c81Var.mo571k0(f10) * ((Number) c0054a5.m394d()).floatValue()) + c81Var.mo571k0(f11);
                                float mo565c0 = c81Var.mo565c0((float) (Math.cos(radians) * mo571k0));
                                float mo565c02 = c81Var.mo565c0((float) (Math.sin(radians) * mo571k0));
                                float floatValue = 1.0f - (((Number) c0054a5.m394d()).floatValue() * 0.5f);
                                mf4 m16963r = nf4.m16963r(((Number) m14801j.get(i13)).intValue(), r9, 0);
                                av3 m19688N = u26.m19688N(xu3Var, mo565c0, mo565c02);
                                boolean m11826c = r9.m11826c(floatValue) | r9.m11836h(c0054a2);
                                ?? m11815Q4 = r9.m11815Q();
                                if (m11826c || m11815Q4 == tf6Var) {
                                    i8 = 2;
                                    m11815Q4 = new xx1(i8);
                                    m11815Q4.f42802e = floatValue;
                                    m11815Q4.f42803i = c0054a2;
                                    VarHandle.storeStoreFence();
                                    r9.m11851o0(m11815Q4);
                                } else {
                                    i8 = 2;
                                }
                                gp0 gp0Var3 = r9;
                                o40.m17399e(m16963r, null, AbstractC0329d.m1095a(m19688N, (Function1) m11815Q4), null, null, 0.0f, null, gp0Var3, 48, 120);
                                r9 = gp0Var3;
                                i13++;
                                f10 = f10;
                                tf6Var = tf6Var;
                                c81Var = c81Var;
                                av3Var3 = av3Var3;
                                xu3Var = xu3Var;
                                f11 = f13;
                            }
                            r9.m11854q(false);
                            r9.m11854q(true);
                            j2 = j6;
                            f6 = f10;
                            f5 = f9;
                            av3Var2 = av3Var3;
                            f4 = f12;
                            gp0Var = r9;
                        } else {
                            gp0Var2.m11820Y();
                            av3Var2 = av3Var;
                            j2 = j;
                            gp0Var = gp0Var2;
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u != null) {
                            os5 os5Var = new os5();
                            os5Var.f33922d = av3Var2;
                            os5Var.f33923e = f4;
                            os5Var.f33924i = f5;
                            os5Var.f33925v = f6;
                            os5Var.f33926w = j2;
                            os5Var.f33919A = function0;
                            os5Var.f33920B = i;
                            os5Var.f33921L = i2;
                            VarHandle.storeStoreFence();
                            m11860u.f38135d = os5Var;
                            return;
                        }
                        return;
                    }
                    i7 = i9;
                    if ((i & 196608) == 0) {
                    }
                    int i112 = i7;
                    if (gp0Var2.m11817V(i3 & 1, (i3 & 74899) != 74898)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u != null) {
                    }
                }
                f6 = f3;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                i7 = i9;
                if ((i & 196608) == 0) {
                }
                int i1122 = i7;
                if (gp0Var2.m11817V(i3 & 1, (i3 & 74899) != 74898)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                }
            }
            f5 = f2;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            f6 = f3;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            i7 = i9;
            if ((i & 196608) == 0) {
            }
            int i11222 = i7;
            if (gp0Var2.m11817V(i3 & 1, (i3 & 74899) != 74898)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        f4 = f;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        f5 = f2;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        f6 = f3;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        i7 = i9;
        if ((i & 196608) == 0) {
        }
        int i112222 = i7;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 74899) != 74898)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpokedWheelAnimation_KLGhzwk$lambda$3$3$0(float f, C0054a c0054a, h92 h92Var) {
        h92Var.getClass();
        f75 f75Var = (f75) h92Var;
        f75Var.m10434s(f);
        f75Var.m10435t(f);
        f75Var.m10427c(((Number) c0054a.m394d()).floatValue());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpokedWheelAnimation_KLGhzwk$lambda$4(av3 av3Var, float f, float f2, float f3, long j, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        m22728SpokedWheelAnimationKLGhzwk(av3Var, f, f2, f3, j, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}
